import re, sys, statistics
from collections import defaultdict
cmd_java, tsv = sys.argv[1], sys.argv[2]
names = defaultdict(list)
for m in re.finditer(r'byte (\w+) = \(?(-?\d+)\)?;', open(cmd_java).read()):
    names[int(m.group(2))].append(m.group(1))
rows = [l.rstrip('\n').split('\t') for l in open(tsv) if not l.startswith('#')]
rows = [r for r in rows if r[1] in ('C>S', 'S>C')]
t_login = next(int(r[0]) for r in rows if r[1] == 'C>S' and r[3] == '-29' and r[4] == '0')
t_end = int(rows[-1][0])
agg = defaultdict(lambda: [0, 0, []])
for r in rows:
    k = (r[1], int(r[3]), r[4])
    a = agg[k]; a[0] += 1; a[1] += int(r[5]); a[2].append(int(r[0]))
print(f'login at {t_login/1000:.1f}s, end {t_end/1000:.1f}s, in-game {(t_end-t_login)/1000:.0f}s, messages {len(rows)}')
print('| hướng | cmd | sub | tên (Cmd.java) | số lần | tổng byte | chu kỳ trung vị (ms) |')
print('|---|---|---|---|---|---|---|')
for (d, c, s), (n, b, ts) in sorted(agg.items(), key=lambda x: (x[0][0], -x[1][0])):
    gaps = [y - x for x, y in zip(ts, ts[1:])]
    med = int(statistics.median(gaps)) if len(gaps) >= 5 else ''
    print(f'| {d} | {c} | {s} | {"/".join(names.get(c, ["?"]))} | {n} | {b} | {med} |')
