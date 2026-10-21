# Mapping "p" entries (parameter names) for the emulator from the debug info of upstream MicroEmulator classes.
#
#   python3 upstream_params.py <upstream-classes-dir-or-jar> <mapped.jar.names.tsv> > params.tsv
#
# A target method gets the upstream parameter names when its class has the same name upstream and exactly one
# upstream method has the same final name and the same descriptor shape (primitives/JDK types equal, project types
# compared by simple name).
import re, subprocess, sys
from collections import defaultdict

up, names_tsv = sys.argv[1:3]
rows = [l.rstrip('\n').split('\t') for l in open(names_tsv) if l.strip()]
final_cls = {t[1]: t[1].rsplit('/', 1)[0] + '/' + t[2] if '/' in t[1] else t[2] for t in rows if t[0] == 'c'}


def shape(desc, rename):
    def one(m):
        n = m.group(1)
        return 'L' + rename(n).split('/')[-1].split('$')[-1] + ';'
    return re.sub(r'L([\w/$]+);', one, desc)


targets = defaultdict(list)   # final class -> [(obf owner, obf name, obf desc, final name)]
for t in rows:
    if t[0] == 'm' and not t[2].startswith('<'):
        targets[final_cls[t[1]]].append(t)

classes = sorted(c for c in targets if c.startswith(('org/', 'javax/')))
upm = defaultdict(list)       # class -> [(name, desc, [param names])]
for i in range(0, len(classes), 60):
    chunk = classes[i:i + 60]
    r = subprocess.run(['javap', '-p', '-l', '-s', '-cp', up] + [c.replace('/', '.') for c in chunk], capture_output=True, text=True)
    cur = meth = None
    lvt = False
    for line in r.stdout.splitlines():
        m = re.match(r'^(?:[\w ]* )?(?:class|interface) ([\w.$]+)', line)
        if m and not line.startswith(' '):
            cur = m.group(1).replace('.', '/'); meth = None; continue
        if line.startswith('  ') and not line.startswith('   ') and '(' in line:
            nm = re.search(r'([\w$<>]+)\(', line)
            meth = [nm.group(1) if nm else None, None, {}, ' static ' in ' ' + line + ' ']
            upm[cur].append(meth); lvt = False; continue
        dm = re.match(r'^\s+descriptor: (\S+)', line)
        if dm and meth and meth[1] is None: meth[1] = dm.group(1); continue
        if 'LocalVariableTable:' in line: lvt = True; continue
        if lvt and meth:
            lm = re.match(r'^\s+(\d+)\s+\d+\s+(\d+)\s+(\S+)\s+\S+', line)
            if lm and lm.group(1) == '0': meth[2][int(lm.group(2))] = lm.group(3)
            elif not lm and not line.strip().startswith('Start'): lvt = False

out = 0
for c in classes:
    ups = upm.get(c, [])
    for t in targets[c]:
        obf_owner, obf_name, obf_desc, fin = t[1], t[2], t[3], t[4]
        sh = shape(obf_desc, lambda n: final_cls.get(n, n))
        cands = [m for m in ups if m[0] == fin and m[1] and shape(m[1], lambda n: n) == sh]
        if len(cands) != 1: continue
        m = cands[0]
        slot = 0 if m[3] else 1
        argdesc = obf_desc[1:obf_desc.index(')')]
        idx = 0
        for a in re.findall(r'\[*(?:L[^;]+;|[BCDFIJSZ])', argdesc):
            n = m[2].get(slot)
            if n: print(f'p\t{obf_owner}\t{obf_name}\t{obf_desc}\t{idx}\t{n}'); out += 1
            slot += 2 if a in ('J', 'D') else 1
            idx += 1
print(f'parameter names: {out}', file=sys.stderr)
