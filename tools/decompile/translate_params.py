# Translate parameter-name proposals made against the generated sources into mapping "p" entries.
#
#   python3 translate_params.py <mapped.jar.names.tsv> <worklist.txt> <proposals.tsv>... > entries.tsv
#
# worklist.txt: "<file>:<line>\t<method>(<parameter list as in the source>)"
# proposals:    "<file>:<line>\t<index>\t<name>"
# A work item is resolved to the method with that name (or constructor) in the file's class or its nested classes
# whose parameter types, written with final simple class names, equal the source parameter types.
import re, sys

rows = [l.rstrip('\n').split('\t') for l in open(sys.argv[1]) if l.strip()]
final = {t[1]: t[2] for t in rows if t[0] == 'c'}
JP = {'B': 'byte', 'S': 'short', 'I': 'int', 'J': 'long', 'Z': 'boolean', 'F': 'float', 'D': 'double', 'C': 'char'}


def types(desc):
    out, i = [], 1
    while desc[i] != ')':
        dims = 0
        while desc[i] == '[': dims += 1; i += 1
        if desc[i] == 'L':
            j = desc.index(';', i); n = desc[i + 1:j]
            base = final.get(n, n.split('/')[-1]).split('$')[-1]; i = j + 1
        else:
            base = JP[desc[i]]; i += 1
        out.append(base + '[]' * dims)
    return out


methods = {}   # (outer simple, method or <init>) -> [(obf owner, obf name, desc, types)]
for t in rows:
    if t[0] == 'm':
        outer = final[t[1]].split('$')[0]
        name = t[4] if not t[2].startswith('<') else t[2]
        methods.setdefault((outer, name), []).append((t[1], t[2], t[3], types(t[3]), final[t[1]]))

work, last = {}, None
for l in open(sys.argv[2]):
    l = l.rstrip('\n')
    if '\t' in l and re.match(r'^\S+\.java:\d+\t', l):
        last, sig = l.split('\t', 1)
        work[last] = sig
    elif last:   # a signature wrapped over several source lines
        work[last] += ' ' + l.strip()
props = {}
for p in sys.argv[3:]:
    for l in open(p):
        t = l.rstrip('\n').split('\t')
        if len(t) == 3: props.setdefault(t[0], []).append((int(t[1]), t[2].strip()))

ok = bad = 0
for loc, ps in props.items():
    sig = work.get(loc)
    if not sig:
        print(f'unknown location {loc}', file=sys.stderr); bad += 1; continue
    cls = loc.split(':')[0].rsplit('/', 1)[-1][:-5]
    m = re.match(r'([\w$]+)\((.*)\)$', ' '.join(sig.split()))
    name, plist = m.group(1), m.group(2)
    ptypes = []
    for p in [x.strip() for x in re.split(r',(?![^<]*>)', plist) if x.strip()]:
        ty = re.sub(r'<.*>', '', ' '.join(p.replace('final ', '').split()[:-1])).replace(' ', '')
        ptypes.append(ty.split('.')[-1])
    key = (cls, '<init>' if name == cls or name.split('$')[-1] == cls else name)
    cands = [c for c in methods.get(key, []) if c[3] == ptypes]
    if len(cands) != 1:
        print(f'{loc}: {len(cands)} matches for {sig}', file=sys.stderr); bad += 1; continue
    o, n, d, _, _ = cands[0]
    for idx, nm in ps:
        print(f'p\t{o}\t{n}\t{d}\t{idx}\t{nm}'); ok += 1
print(f'parameters translated {ok}, unresolved items {bad}', file=sys.stderr)
