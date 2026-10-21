# Drop rename proposals whose new name would collide with a name that stays in the same class
# (fields: same name; methods: same name and parameter types). Reads current names from names.tsv.
#
#   python3 drop_collisions.py <mapped.jar.names.tsv> <proposals.tsv> > filtered.tsv
import sys
from collections import defaultdict

cls = {}
fields = defaultdict(dict)    # class simple -> {current name: key}
methods = defaultdict(dict)   # class simple -> {(current name, args): key}
rows = [l.rstrip('\n').split('\t') for l in open(sys.argv[1]) if l.strip()]
for t in rows:
    if t[0] == 'c': cls[t[1]] = t[2]
for t in rows:
    if t[0] == 'f': fields[cls[t[1]]][t[4]] = t
    elif t[0] == 'm': methods[cls[t[1]]][(t[4], t[3][:t[3].index(')') + 1])] = t

props = [l.rstrip('\n').split('\t') for l in open(sys.argv[2]) if l.strip()]
renamed = defaultdict(set)
for k, c, cur, new in props: renamed[(k, c)].add(cur)
taken = defaultdict(set)
kept, dropped = [], 0
for k, c, cur, new in props:
    if k == 'f':
        clash = (new in fields[c] and new not in renamed[(k, c)]) or new in taken[(k, c)]
        taken_key = new
    else:
        args = next((a for (n, a) in methods[c] if n == cur), None)
        clash = args is None or ((new, args) in methods[c] and new not in renamed[(k, c)]) or (new, args) in taken[(k, c)]
        taken_key = (new, args)
    if clash:
        dropped += 1
        continue
    taken[(k, c)].add(taken_key)
    kept.append('\t'.join([k, c, cur, new]))
print('\n'.join(kept))
print(f'kept {len(kept)}, dropped {dropped} (collisions)', file=sys.stderr)
