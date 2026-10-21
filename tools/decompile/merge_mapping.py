# Merge translated entries (output of translate_names.py) into a mapping file; an entry replaces the line with the
# same key, new keys are appended. Comments and order are kept.
#
#   python3 merge_mapping.py <mappings/x.tsv> <entries.tsv>...
import sys

path = sys.argv[1]
lines = open(path).read().splitlines()
new = {}
for p in sys.argv[2:]:
    for l in open(p):
        t = l.rstrip('\n').split('\t')
        if len(t) >= 3:
            new[tuple(t[:-1])] = t[-1]
out, replaced = [], 0
for l in lines:
    t = l.split('\t')
    k = tuple(t[:-1])
    if not l.startswith('#') and k in new:
        out.append('\t'.join(list(k) + [new.pop(k)]))
        replaced += 1
    else:
        out.append(l)
out += ['\t'.join(list(k) + [v]) for k, v in new.items()]
open(path, 'w').write('\n'.join(out) + '\n')
print(f'{path}: replaced {replaced}, added {len(new)}', file=sys.stderr)
