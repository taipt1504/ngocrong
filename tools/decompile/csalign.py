# Propose C# names for Java game members by comparing method bodies with the named C# (Unity) NRO client.
#
#   python3 csalign.py <cs-dir> <deobf.jar> <mapped.jar.names.tsv> <out-prefix>
#
# 1. Classes are paired by name (current Java name == C# class name).
# 2. Methods are paired inside a class pair when the signatures are compatible and either the names are already
#    equal, or the string constants agree (Jaccard >= 0.6), or the signature is unique on both sides.
# 3. For every method pair, the sequences of field/method references in the two bodies are aligned (LCS); each
#    aligned pair votes for "Java member X is C# member Y". A vote winner is proposed only when it has >= 2 votes,
#    >= 75% of the member's votes, and the C# member exists in the C# class of the Java owner with a compatible type.
# Writes <out-prefix>.tsv (translate_names.py proposal format: kind, class, current name, new name),
# <out-prefix>.report.tsv (proposal, votes, total votes, evidence) and <out-prefix>.params.tsv (mapping "p" entries:
# C# parameter names for every paired method).
import os, re, subprocess, sys
from collections import defaultdict, Counter

cs_dir, deobf_jar, names_tsv, out = sys.argv[1:5]

cls_cur, fld_cur, mth_cur = {}, {}, {}
for l in open(names_tsv):
    t = l.rstrip('\n').split('\t')
    if t[0] == 'c': cls_cur[t[1]] = t[2]
    elif t[0] == 'f': fld_cur[(t[1], t[2], t[3])] = t[4]
    elif t[0] == 'm': mth_cur[(t[1], t[2], t[3])] = t[4]

JPRIM = {'B': 'byte', 'S': 'short', 'I': 'int', 'J': 'long', 'Z': 'bool', 'F': 'float', 'D': 'double', 'C': 'char', 'V': 'void'}
PRIMS = set(JPRIM.values()) | {'String'}


def jtype(desc, i=0):
    dims = 0
    while desc[i] == '[': dims += 1; i += 1
    if desc[i] == 'L':
        j = desc.index(';', i)
        n = desc[i + 1:j]
        base = cls_cur.get(n, n.split('/')[-1]); i = j + 1
    else:
        base = JPRIM[desc[i]]; i += 1
    return base + '[]' * dims, i


def jsig(desc):
    ps, i = [], 1
    while desc[i] != ')':
        t, i = jtype(desc, i); ps.append(t)
    return ps, jtype(desc, i + 1)[0]


def tcompat(j, c):
    if j == c: return True
    if j.count('[]') != c.count('[]'): return False
    jb, cb = j.replace('[]', ''), c.replace('[]', '')
    if jb == 'String' and cb in ('String',): return True
    return jb not in PRIMS and cb not in PRIMS   # unknown object types: compatible


# ---------------------------------------------------------------- java bodies (javap -c on the deobfuscated jar)
classes = sorted(k for k in cls_cur if k.startswith('nro/'))
jm = defaultdict(list)            # class -> [(obfName, desc, static, strings, refs)]
jf = defaultdict(dict)            # class -> {obfName+desc: static}
for i in range(0, len(classes), 50):
    chunk = classes[i:i + 50]
    r = subprocess.run(['javap', '-p', '-c', '-s', '-cp', deobf_jar] + [c.replace('/', '.') for c in chunk], capture_output=True, text=True)
    cur = meth = None
    for line in r.stdout.splitlines():
        m = re.match(r'^(?:[\w ]* )?(?:class|interface) ([\w.$]+)', line)
        if m and not line.startswith(' '):
            cur = m.group(1).replace('.', '/'); meth = None; continue
        if cur is None: continue
        if line.startswith('  ') and not line.startswith('   ') and line.strip().endswith(';'):
            sig = line.strip()
            meth = ('pending', sig)
            continue
        dm = re.match(r'^\s+descriptor: (\S+)', line)
        if dm and meth and meth[0] == 'pending':
            sig = meth[1]
            static = ' static ' in ' ' + sig + ' '
            if '(' in sig and not sig.startswith('static {}'):
                name = re.search(r'([\w$<>]+)\(', sig).group(1)
                meth = [name, dm.group(1), static, set(), []]
                jm[cur].append(meth)
            else:
                if '(' not in sig: jf[cur][sig.rstrip(';').split()[-1] + ':' + dm.group(1)] = static
                meth = None
            continue
        if isinstance(meth, list):
            sm = re.search(r'// String (.+)$', line)
            if sm: meth[3].add(sm.group(1)); continue
            fm = re.search(r'(getfield|putfield|getstatic|putstatic) .*// Field (?:([\w/$]+)\.)?([\w$]+):(\S+)', line)
            if fm:
                owner = fm.group(2) or cur
                if owner in cls_cur:
                    meth[4].append(('F', owner, fm.group(3), fm.group(4)))
                continue
            mm = re.search(r'invoke\w+ .*// (?:Interface)?Method (?:([\w/$]+)\.)?([\w$<>]+):(\S+)', line)
            if mm:
                owner = mm.group(1) or cur
                if owner in cls_cur and not mm.group(2).startswith('<'):
                    meth[4].append(('M', owner, mm.group(2), mm.group(3)))


def cur_field(owner, name, desc):
    # resolve to the declaring class along project superclasses (names.tsv lists declarations only)
    seen = 0
    while owner and seen < 20:
        n = fld_cur.get((owner, name, desc))
        if n: return owner, n
        owner = supers.get(owner); seen += 1
    return None


def cur_method(owner, name, desc):
    seen = 0
    while owner and seen < 20:
        n = mth_cur.get((owner, name, desc))
        if n: return owner, n
        owner = supers.get(owner); seen += 1
    return None


supers = {}
for i in range(0, len(classes), 80):
    chunk = classes[i:i + 80]
    r = subprocess.run(['javap', '-p', '-cp', deobf_jar] + [c.replace('/', '.') for c in chunk], capture_output=True, text=True)
    for line in r.stdout.splitlines():
        m = re.match(r'^(?:[\w ]* )?class ([\w.$]+) extends ([\w.$]+)', line)
        if m: supers[m.group(1).replace('.', '/')] = m.group(2).replace('.', '/')

# ---------------------------------------------------------------- c# classes
CSPRIM = {'sbyte': 'byte', 'byte': 'byte', 'short': 'short', 'ushort': 'short', 'int': 'int', 'uint': 'int', 'long': 'long',
          'bool': 'bool', 'float': 'float', 'double': 'double', 'char': 'char', 'string': 'String', 'void': 'void'}
MOD = r'(?:(?:public|private|protected|internal|static|readonly|override|virtual|abstract|new|sealed|unsafe|extern|volatile|const)\s+)*'


def cstype(t):
    t = t.strip().replace(' ', '')
    dims = t.count('[]')
    base = re.sub(r'<.*>', '', t.replace('[]', ''))
    return CSPRIM.get(base, base) + '[]' * dims


cs = {}   # class -> {'fields': {name: (type, static)}, 'methods': [(name, ptypes, ret, static, strings, body)]}


def parse_cs(name, path):
    src = open(path, encoding='utf-8', errors='replace').read()
    m = re.search(r'\b(?:class|interface|struct)\s+' + re.escape(name) + r'\b[^{]*\{', src)
    if not m: return None
    fields, methods = {}, []
    i, depth, buf, cur, bstart = m.end(), 1, '', None, 0
    while i < len(src) and depth > 0:
        ch = src[i]
        if ch == '"' or (ch == "'" and depth >= 2):
            q = ch; j = i + 1
            while j < len(src) and src[j] != q:
                j += 2 if src[j] == '\\' else 1
            if depth >= 2 and cur is not None and q == '"': cur[4].add(src[i + 1:j])
            if depth == 1: buf += src[i:j + 1]
            i = j + 1; continue
        if ch == '{':
            if depth == 1:
                head = ' '.join(buf.split())
                mm = re.match(MOD + r'([\w.<>\[\], ]+?)\s+(\w+)\s*\((.*)\)\s*(?::.*)?$', head)
                cur = None
                if mm and mm.group(2) not in ('if', 'for', 'while', 'switch', 'catch', 'using', 'lock'):
                    params = [p.strip() for p in mm.group(3).split(',') if p.strip()]
                    pts = [cstype(' '.join(p.replace('ref ', '').replace('out ', '').replace('params ', '').split()[:-1])) for p in params]
                    pnames = [p.split()[-1].split('=')[0].strip() for p in params]
                    cur = [mm.group(2), pts, cstype(mm.group(1)), ' static ' in ' ' + head + ' ', set(), '', pnames]
                    methods.append(cur)
                    bstart = i + 1
                buf = ''
            depth += 1
        elif ch == '}':
            depth -= 1
            if depth == 1:
                if cur is not None: cur[5] = src[bstart:i]
                cur = None; buf = ''
        elif ch == ';' and depth == 1:
            st = ' '.join(buf.split())
            fm = re.match(MOD + r'([\w.<>\[\], ]+?)\s+(\w+)\s*(=.*)?$', st)
            if fm and '(' not in st.split('=')[0] and not st.startswith('using '):
                fields[fm.group(2)] = (cstype(fm.group(1)), ' static ' in ' ' + st + ' ' or ' const ' in ' ' + st + ' ')
            buf = ''
        elif depth == 1:
            buf += ch
        i += 1
    return {'fields': fields, 'methods': methods}


for f in os.listdir(cs_dir):
    if f.endswith('.cs'):
        r = parse_cs(f[:-3], os.path.join(cs_dir, f))
        if r: cs[f[:-3]] = r
field_owners = defaultdict(set)
method_owners = defaultdict(set)
for c, d in cs.items():
    for n in d['fields']: field_owners[n].add(c)
    for m in d['methods']: method_owners[m[0]].add(c)

KEYWORDS = set('if for while switch catch return new this base null true false using lock foreach typeof sizeof is as in out ref'.split())


def cs_refs(cls, body):
    """Ordered (kind, owner|None, name) references in a C# method body."""
    refs = []
    for m in re.finditer(r'(?:(\w+)\s*\.\s*)?\b([A-Za-z_]\w*)\b(\s*\()?', body):
        q, n, call = m.group(1), m.group(2), m.group(3)
        if n in KEYWORDS or n in CSPRIM: continue
        if call:
            if n in method_owners:
                owner = cls if q in (None, 'this', 'base') and n in {x[0] for x in cs[cls]['methods']} else (q if q in cs else None)
                refs.append(('M', owner, n))
        elif n in field_owners:
            if q in (None, 'this', 'base') and n in cs[cls]['fields']: owner = cls
            elif q in cs: owner = q
            else: owner = None
            refs.append(('F', owner, n))
    return refs


# ---------------------------------------------------------------- method pairing
def sig_ok(jdesc, jstatic, cm):
    ps, ret = jsig(jdesc)
    return len(ps) == len(cm[1]) and jstatic == cm[3] and all(tcompat(a, b) for a, b in zip(ps + [ret], list(cm[1]) + [cm[2]]))


def jacc(a, b):
    return len(a & b) / len(a | b) if a and b else 0.0


pairs = []
for c in classes:
    name = cls_cur[c]
    if name not in cs: continue
    cms = cs[name]['methods']
    for m in jm[c]:
        cur = mth_cur.get((c, m[0], m[1]))
        if not cur: continue
        cands = [k for k in cms if sig_ok(m[1], m[2], k)]
        exact = [k for k in cands if k[0] == cur]
        if exact:
            pairs.append((c, m, exact[0], 'name')); continue
        scored = sorted(((jacc(m[3], k[4]), k) for k in cands), key=lambda x: -x[0])
        if scored and scored[0][0] >= 0.6 and (len(scored) == 1 or scored[0][0] - scored[1][0] >= 0.2):
            pairs.append((c, m, scored[0][1], 'strings')); continue
        if len(cands) == 1:
            k = cands[0]
            back = [x for x in jm[c] if mth_cur.get((c, x[0], x[1])) and sig_ok(x[1], x[2], k)]
            if len(back) == 1 and len(k[1]) > 0:
                pairs.append((c, m, k, 'unique-signature'))

# ---------------------------------------------------------------- vote via body alignment
votes = defaultdict(Counter)
evidence = defaultdict(set)
for c, m, k, why in pairs:
    name = cls_cur[c]
    # method itself
    votes[('m', c, m[0], m[1])][k[0]] += 3 if why != 'name' else 1
    evidence[('m', c, m[0], m[1])].add(why)
    jt = []
    for kind, owner, n, d in m[4]:
        r = cur_field(owner, n, d) if kind == 'F' else cur_method(owner, n, d)
        if r: jt.append((kind, r[0], n, d, r[1]))
    ct = cs_refs(name, k[5])
    if len(jt) * len(ct) > 250000: continue

    def ok(a, b):
        if a[0] != b[0]: return 0
        jo = cls_cur[a[1]]
        if b[1] is not None and b[1] != jo: return 0
        if a[0] == 'F':
            owners = [b[1]] if b[1] else [o for o in field_owners[b[2]]]
            if not any(o == jo or o not in cs for o in owners): return 0
            if b[2] in cs.get(jo, {}).get('fields', {}) and not tcompat(jtype(a[3])[0], cs[jo]['fields'][b[2]][0]): return 0
        return 3 if a[4] == b[2] else 1
    n_, m_ = len(jt), len(ct)
    dp = [[0] * (m_ + 1) for _ in range(n_ + 1)]
    for a in range(n_ - 1, -1, -1):
        for b in range(m_ - 1, -1, -1):
            s = ok(jt[a], ct[b])
            dp[a][b] = max(dp[a + 1][b], dp[a][b + 1], dp[a + 1][b + 1] + s if s else 0)
    a = b = 0
    while a < n_ and b < m_:
        s = ok(jt[a], ct[b])
        if s and dp[a][b] == dp[a + 1][b + 1] + s:
            x, y = jt[a], ct[b]
            key = ('f' if x[0] == 'F' else 'm', x[1], x[2], x[3])
            votes[key][y[2]] += 1
            evidence[key].add(f'{cls_cur[c]}.{mth_cur.get((c, m[0], m[1]))}')
            a += 1; b += 1
        elif dp[a + 1][b] >= dp[a][b + 1]: a += 1
        else: b += 1

with open(out + '.params.tsv', 'w') as f:
    for c, m, k, why in pairs:
        for i, n in enumerate(k[6]):
            f.write(f'p\t{c}\t{m[0]}\t{m[1]}\t{i}\t{n}\n')

proposals, report = [], []
for key, cnt in votes.items():
    kind, owner, n, d = key
    curname = (fld_cur if kind == 'f' else mth_cur).get((owner, n, d))
    if not curname: continue
    best, bv = cnt.most_common(1)[0]
    total = sum(cnt.values())
    jo = cls_cur[owner]
    exists = jo in cs and ((best in cs[jo]['fields']) if kind == 'f' else any(x[0] == best for x in cs[jo]['methods']))
    if kind == 'f' and exists and not tcompat(jtype(d)[0], cs[jo]['fields'][best][0]): exists = False
    accepted = exists and bv >= 2 and bv >= 0.75 * total and best != curname
    report.append((kind, jo, curname, best, str(bv), str(total), 'yes' if accepted else 'no', ' '.join(sorted(evidence[key]))[:200]))
    if accepted: proposals.append((kind, jo, curname, best))

with open(out + '.tsv', 'w') as f:
    for p in proposals: f.write('\t'.join(p) + '\n')
with open(out + '.report.tsv', 'w') as f:
    for r in sorted(report): f.write('\t'.join(r) + '\n')
same = sum(1 for r in report if r[2] == r[3])
print(f'method pairs {len(pairs)}, voted members {len(report)}, agreeing with current name {same}, proposals {len(proposals)}', file=sys.stderr)
