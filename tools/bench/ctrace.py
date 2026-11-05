"""Summarises a bench log with CombatTrace lines (runbench.sh runs with -Dnro.combattrace=true -Dnro.bench=true).

python3 tools/bench/ctrace.py WORK/STEP.log [more logs...]

Reads only "[ctrace] ..." lines (H, A, EXP, RESPAWN, VARIANT, BUDGET; format in CombatTrace.java), "[bench] ..." rows
(columns by the header's names) and "[ftrace] t MEHP a->b/full" lines (our own HP, FarmEngine's farm trace). Prints
aggregates only, never an input line: the bench "others" column and any "char" field (player names) are dropped when
read and never printed.

Output, per log: outcome classes (count, %) overall and by variant, owner, target HP %, competitors, distance, skill,
and by our own HP at the send (MEHP lines; run V1: packets sent with HP held at 1 landed 1 %);
exp by -3 type (0 power, 1 potential, 2 both: the stat that rises, not who caused it) count and sum, and own vs
other by the coincidence rule (own: the exp of LANDED packets, an exp with an HP drop of the target within 100 ms;
other: the rest); rtt median/p90 (send to the coinciding exp of LANDED packets); time budget % per bucket by owner and variant (BUDGET lines);
respawn delay per spawn point, and per zone the delay and the respawn time of day mod 1000 ms; landed / pkt.54 and A lines / pkt.54; TN per
alive-mob-minute by variant (bench rows while Tàn sát runs); landed hits per minute, TN and landed hits per
alive-mob-minute and TN per landed hit by variant, by map and by map:zone (bench rows while Tàn sát runs, an interval
whose two rows differ in map or zone left out: compare runs by landed hits per minute, not raw TN, since the exp a hit
gives is the server's and the character's, R1 of bench-2026-11-02.md); exp per landed hit (mean, median) of the
LANDED A lines overall and by variant; char targets (bosses, event creatures) per variant: deaths
seen, our last hits (killExp of a c line), per hour of the event hunter (its BUDGET time) and hits per kill, and the
hunter's own event.* counters (kills, lastHits, drops, zones, found) per variant from the bench rows.
"""
import bisect
import collections
import re
import sys

DROP = ('others', 'char')  # player names: never kept
CLASSES = ('LANDED', 'DEAD_BEFORE', 'STOLEN', 'NO_EXP_OTHER')


def q(v, p):
    v = sorted(v)
    return v[min(len(v) - 1, int(len(v) * p))] if v else None


def num(s, default=None):
    try:
        return int(s)
    except (TypeError, ValueError):
        try:
            return float(s)
        except (TypeError, ValueError):
            return default


EXP_T = []  # the time of every EXP line, in log order (old_rule)


def read(fn):
    attacks, respawns, budgets, marks, bench, exps = [], [], [], [], [], []
    head, bhead = None, None
    for line in open(fn, encoding='utf-8', errors='replace'):
        line = line.rstrip('\n')
        if line.startswith('[ctrace] '):
            f = line[9:].split(',')
            k = f[0]
            if k == 'H':
                head = f[1:]
            elif k == 'A' and head and len(f) - 1 == len(head):
                attacks.append(dict(zip(head, f[1:])))
            elif k == 'EXP' and len(f) >= 4:
                exps.append((num(f[2], -1), num(f[3], 0)))
                EXP_T.append(num(f[1], 0))
            elif k == 'RESPAWN' and len(f) >= 9:
                respawns.append(dict(zip(('t', 'map', 'zone', 'mob', 'tpl', 'x', 'y', 'delay', 'phase'), f[1:10])))
            elif k == 'VARIANT' and len(f) >= 3:
                marks.append((num(f[1], 0), f[2]))
            elif k == 'BUDGET' and len(f) >= 3:
                b = dict(kv.split('=', 1) for kv in f[3:] if '=' in kv)
                budgets.append((num(f[1], 0), f[2], dict((a, num(v, 0)) for a, v in b.items())))
        elif line.startswith('[bench] '):
            f = line[8:].split(',')
            if f[0] == 'time':
                bhead = f
            elif bhead and len(f) == len(bhead):
                bench.append(dict((a, v) for a, v in zip(bhead, f) if a not in DROP and not a.startswith('char')))
    return attacks, respawns, budgets, marks, bench, exps


def variant_at(marks, t):
    v = 'base'
    for mt, name in marks:
        if mt <= t:
            v = name
    return v


def table(title, rows, key):
    groups = collections.OrderedDict()
    for r in rows:
        groups.setdefault(key(r), []).append(r['class'])
    print('  %s:' % title)
    for k in sorted(groups, key=lambda x: [int(t) if t.isdigit() else t for t in re.split(r'(\d+)', str(x))]):
        c = collections.Counter(groups[k])
        n = len(groups[k])
        print('    %-14s n=%-6d %s' % (k, n, '  '.join('%s %.0f%%' % (cl, 100.0 * c[cl] / n) for cl in CLASSES)))


def hp_bucket(r):
    p = num(r.get('hpPct'), -1)
    return 'hp?' if p < 0 else 'hp%d-%d' % (min(p // 25, 3) * 25, min(p // 25, 3) * 25 + 25)


def comp_bucket(r):
    c = num(r.get('comp'), 0)
    return 'comp%s' % (c if c < 3 else '3+')


def dist_bucket(r):
    d = max(abs(num(r.get('dx'), 0)), abs(num(r.get('dy'), 0)))
    for lim in (20, 40, 80, 160):
        if d <= lim:
            return 'd<=%d' % lim
    return 'd>160'


def exp_report(exps, attacks):
    own = sum(num(a.get('exp'), 0) for a in attacks if a.get('class') == 'LANDED')
    if not exps:
        # a log from before the EXP lines: only what the A lines carry
        other = sum(num(a.get('otherExp'), 0) for a in attacks)
        print('  own exp %d, other exp beside it %d (no EXP lines)' % (own, other))
        return
    by = collections.defaultdict(lambda: [0, 0])
    for t, amount in exps:
        by[t][0] += 1
        by[t][1] += amount
    total = sum(v[1] for v in by.values())
    print('  exp by -3 type (stat, not who): %s' % '  '.join(
        'type %s n=%d sum=%d' % (t, by[t][0], by[t][1]) for t in sorted(by)))
    print('  own exp (with an HP drop of the target) %d, other exp %d' % (own, total - own))


def outcomes(attacks, exps):
    n = len(attacks)
    print('outcomes: %d attack packets traced' % n)
    if not n:
        return
    c = collections.Counter(a['class'] for a in attacks)
    for cl in CLASSES:
        print('  %-13s %6d  %5.1f%%' % (cl, c[cl], 100.0 * c[cl] / n))
    capped = sum(1 for a in attacks if a.get('capped') == '1')
    if capped:
        print('  (LANDED by HP drop only, capped: %d)' % capped)
    exp_report(exps, attacks)
    table('by variant', attacks, lambda r: r.get('variant', '?'))
    table('by owner', attacks, lambda r: r.get('owner', '?'))
    table('by target HP at send', attacks, hp_bucket)
    table('by competitors near the target', attacks, comp_bucket)
    table('by distance (max |dx|,|dy|)', attacks, dist_bucket)
    table('by skill:level', attacks, lambda r: '%s:%s' % (r.get('skill'), r.get('lvl')))
    rtt = [num(a['expMs']) for a in attacks if a['class'] == 'LANDED' and num(a.get('expMs'), -1) >= 0]
    if attacks and 'by' in attacks[0]:
        who = {'0': 'none shown', '1': 'our pet', '2': 'other player', '3': 'other pet'}
        lost = [a for a in attacks if a['class'] in ('STOLEN', 'DEAD_BEFORE') and num(a.get('diedMs'), -1) >= 0]
        table('STOLEN/DEAD_BEFORE (died in the window) by who was shown hitting it last', lost,
              lambda r: who.get(r.get('by'), '?'))
        table('by shown hits of our pet on the target', attacks,
              lambda r: 'pet0' if num(r.get('petAtk'), 0) == 0 else 'pet1+')
        table('by shown hits of other chars on the target', attacks,
              lambda r: 'oth%s' % (min(num(r.get('othAtk'), 0), 3) if num(r.get('othAtk'), 0) < 3 else '3+'))
    if attacks and 'sup' in attacks[0]:
        table('by siêu quái (levelBoss)', attacks, lambda r: 'sup%s' % ('0' if r.get('sup') == '0' else '1+'))
        table('by |dx| from where the server has us (cxSend)', attacks,
              lambda r: 'p<=40' if abs(num(r.get('pdx'), 0)) <= 40 else 'p<=80' if abs(num(r.get('pdx'), 0)) <= 80
              else 'p<=120' if abs(num(r.get('pdx'), 0)) <= 120 else 'p>120')
        table('by |dx| to the spawn point', attacks,
              lambda r: 's<=40' if abs(num(r.get('sdx'), 0)) <= 40 else 's<=80' if abs(num(r.get('sdx'), 0)) <= 80
              else 's<=120' if abs(num(r.get('sdx'), 0)) <= 120 else 's>120')
    noexp = [a for a in attacks if a['class'] == 'NO_EXP_OTHER']
    if noexp:
        table('NO_EXP_OTHER by what the client saw', noexp, noexp_kind)
    old_rule(attacks)
    print('  rtt (send -> coinciding exp, LANDED): n=%d median %s p90 %s ms' % (len(rtt), q(rtt, .5), q(rtt, .9)))
    exp_per_hit(attacks)


def noexp_kind(r):
    if r.get('cdsync') == '1':
        return 'refused early (cdsync)'
    if num(r.get('hpMs'), -1) >= 0:
        return 'target lost HP, no exp'
    if num(r.get('diedMs'), -1) >= 0:
        return 'died later, no HP drop'
    return 'nothing seen'


def old_rule(attacks, window=800):
    """The rule of farm-strategy.md s91-s96: a packet got exp when any -3 came within window ms after it (each -3 to
    the oldest such packet without one), whatever the target did."""
    if not attacks or not EXP_T:
        return
    sent = sorted(num(a['sent'], 0) for a in attacks)
    exps = sorted(EXP_T)
    got, j = 0, 0
    for t in sent:
        while j < len(exps) and exps[j] < t:
            j += 1
        if j < len(exps) and exps[j] - t <= window:
            got += 1
            j += 1
    print('  old rule (any -3 within %d ms after the send, one each): %d / %d = %.1f%%'
          % (window, got, len(sent), 100.0 * got / len(sent)))


def exp_stats(v):
    """'n=.. mean .. median ..' of a list of exp amounts."""
    return 'n=%d mean %.0f median %s' % (len(v), sum(v) / float(len(v)), q(v, .5)) if v else 'n=0'


def exp_per_hit(attacks):
    """Exp of each LANDED packet that got one (a capped or char LANDED has none): overall and by variant."""
    hits = [a for a in attacks if a.get('class') == 'LANDED' and num(a.get('exp'), 0) > 0]
    print('  exp per landed hit: %s' % exp_stats([num(a['exp']) for a in hits]))
    by = collections.defaultdict(list)
    for a in hits:
        by[a.get('variant', '?')].append(num(a['exp']))
    for v in sorted(by):
        print('    %-14s %s' % (v, exp_stats(by[v])))


def budget(budgets, marks):
    # cumulative per owner since it started: deltas between lines (a drop = a restart), each booked to the variant at
    # the start of its interval (the owners print a line when the variant changes)
    last, acc = {}, collections.defaultdict(lambda: collections.Counter())
    for t, owner, b in budgets:
        p = last.get(owner)
        restart = p is None or any(b[k] < p[1].get(k, 0) for k in b)
        d = b if restart else dict((k, b[k] - p[1].get(k, 0)) for k in b)
        acc[(owner, variant_at(marks, t if restart else p[0]))].update(d)
        last[owner] = (t, b)
    print('time budget:')
    if not acc:
        print('  no BUDGET lines')
    for (owner, v), c in sorted(acc.items()):
        tot = sum(c.values()) or 1
        print('  %s/%s %.0f s: %s' % (owner, v, tot / 1000.0, '  '.join(
            '%s %.1f%%' % (k, 100.0 * c[k] / tot) for k in sorted(c, key=lambda k: -c[k]) if c[k])))


def respawn(respawns):
    print('respawn: %d lines' % len(respawns))
    pts = collections.defaultdict(list)
    phase = collections.defaultdict(list)
    clock = collections.defaultdict(list)
    for r in respawns:
        pts[(r['map'], r['tpl'], r['x'], r['y'])].append(num(r['delay'], 0))
        phase[(r['map'], r['zone'])].append(num(r.get('phase'), num(r['delay'], 0) % 1000))
        clock[(r['map'], r['zone'])].append(num(r['t'], 0) % 1000)
    for (m, tpl, x, y), d in sorted(pts.items()):
        print('  map %s tpl %s at %s,%s: n=%d median %s min %s max %s ms' % (m, tpl, x, y, len(d), q(d, .5), min(d), max(d)))
    for (m, z), ph in sorted(phase.items()):
        hist = collections.Counter(p // 100 for p in ph)
        print('  map %s zone %s delay mod 1000 ms (100 ms bins): %s' % (m, z, ' '.join(
            '%d:%d' % (b * 100, hist[b]) for b in range(10) if hist[b])))
        # a ~1 s server loop puts the respawn moments themselves on one grid: the time of day mod 1000 clusters
        hist = collections.Counter(p // 100 for p in clock[(m, z)])
        print('  map %s zone %s respawn time mod 1000 ms (100 ms bins): %s' % (m, z, ' '.join(
            '%d:%d' % (b * 100, hist[b]) for b in range(10) if hist[b])))


def bench_stats(bench, attacks):
    rows = [r for r in bench if r.get('farm.state') not in (None, '', 'None', 'null')]
    print('bench: %d rows, %d while Tàn sát runs' % (len(bench), len(rows)))
    by_slot = collections.defaultdict(list)
    for r in bench:
        by_slot[r.get('slot')].append(r)
    pkt = 0
    for rs in by_slot.values():
        v = [num(r.get('pkt.54')) for r in rs if num(r.get('pkt.54')) is not None]
        if v:
            pkt += max(v) - min(v)
    # pkt.54 is the mob attack only (a boss hit is -60): count kind m lines
    mobs = [a for a in attacks if a.get('kind') == 'm']
    landed = sum(1 for a in mobs if a['class'] == 'LANDED')
    if pkt:
        print('  landed / pkt.54 = %d / %d = %.2f   mob A lines / pkt.54 = %d / %d = %.2f' % (
            landed, pkt, landed / float(pkt), len(mobs), pkt, len(mobs) / float(pkt)))
    else:
        print('  no pkt.54 counter in the bench rows')
    # TN per alive-mob-minute: tnGain delta over sum(alive mobs x minutes), consecutive rows of one slot while farming
    tn, am = collections.Counter(), collections.Counter()
    for rs in by_slot.values():
        for a, b in zip(rs, rs[1:]):
            if a.get('farm.state') in (None, '', 'None', 'null') or b.get('farm.state') in (None, '', 'None', 'null'):
                continue
            dt = num(b.get('sec'), 0) - num(a.get('sec'), 0)
            g = num(b.get('tnGain'), 0) - num(a.get('tnGain'), 0)
            m = re.match(r'(\d+)/', a.get('mobs', '') or '')
            if dt <= 0 or g < 0 or not m:
                continue
            v = b.get('combat.variant', 'base') or 'base'
            tn[v] += g
            am[v] += int(m.group(1)) * dt / 60.0
    for v in sorted(tn):
        print('  TN per alive-mob-minute (%s): %.0f (TN %d over %.1f alive-mob-minutes)' % (
            v, tn[v] / am[v] if am[v] else 0, tn[v], am[v]))
    per_place(by_slot)


def farming(r):
    return r.get('farm.state') not in (None, '', 'None', 'null')


def place_rows(by_slot):
    """(variant, map, zone, seconds, TN, landed hits, alive-mob-minutes) per interval of two consecutive rows of one
    slot while Tàn sát runs in the same map and zone; a counter that went down (a restart) leaves the interval out."""
    out = []
    for rs in by_slot.values():
        for a, b in zip(rs, rs[1:]):
            if not farming(a) or not farming(b):
                continue
            if a.get('mapId') != b.get('mapId') or a.get('zone') != b.get('zone'):
                continue  # a map or zone change inside: whose TN and hits are they
            dt = num(b.get('sec'), 0) - num(a.get('sec'), 0)
            g = num(b.get('tnGain'), 0) - num(a.get('tnGain'), 0)
            la, lb = num(a.get('farm.landed')), num(b.get('farm.landed'))
            m = re.match(r'(\d+)/', a.get('mobs', '') or '')
            if dt <= 0 or g < 0 or la is None or lb is None or lb < la or not m:
                continue
            out.append((b.get('combat.variant', 'base') or 'base', b.get('mapId'), b.get('zone'), dt, g, lb - la,
                        int(m.group(1)) * dt / 60.0))
    return out


def per_place(by_slot):
    rows = place_rows(by_slot)
    if not rows:
        print('  no farm.landed intervals in one map and zone')
        return
    for title, key in (('by variant', lambda r: r[0]), ('by map', lambda r: 'map %s' % r[1]),
                       ('by map:zone', lambda r: 'map %s:%s' % (r[1], r[2]))):
        acc = collections.OrderedDict()
        for r in rows:
            c = acc.setdefault(key(r), [0, 0, 0, 0.0])
            c[0] += r[3]
            c[1] += r[4]
            c[2] += r[5]
            c[3] += r[6]
        print('  landed hits and TN %s:' % title)
        for k in sorted(acc, key=lambda x: [int(t) if t.isdigit() else t for t in re.split(r'(\d+)', str(x))]):
            sec, tn, hits, am = acc[k]
            mins = sec / 60.0
            print('    %-14s %.1f min: landed/min %.1f  landed per alive-mob-min %s  TN/min %.0f  '
                  'TN per alive-mob-min %s  TN per landed hit %s' % (
                      k, mins, hits / mins, '%.2f' % (hits / am) if am else '-', tn / mins,
                      '%.0f' % (tn / am) if am else '-', '%.0f' % (tn / float(hits)) if hits else '-'))


def owner_ms(budgets, marks, owner):
    """Ms per variant the owner ran (its BUDGET lines, as budget() books them)."""
    last, ms = None, collections.Counter()
    for t, o, b in budgets:
        if o != owner:
            continue
        restart = last is None or any(b[k] < last[1].get(k, 0) for k in b)
        d = b if restart else dict((k, b[k] - last[1].get(k, 0)) for k in b)
        ms[variant_at(marks, t if restart else last[0])] += sum(d.values())
        last = (t, b)
    return ms


def kills_of(s):
    """event.kills "Zombie:3;Bí ma:1" (the creature names, not players) -> 4."""
    n = 0
    for part in re.split(r'[;,]', s or ''):
        m = re.search(r':(\d+)$', part)
        if m:
            n += int(m.group(1))
    return n


def boss_stats(attacks, bench, budgets, marks):
    """Char targets (bosses, event creatures) per variant: deaths seen, our last hits, per hour, hits per kill."""
    chars = [a for a in attacks if a.get('kind') == 'c']
    print('bosses: %d char attack packets traced' % len(chars))
    if chars:
        ms = owner_ms(budgets, marks, 'evhunt')
        by = collections.defaultdict(lambda: [0, 0, set()])  # landed, last hits, death times
        for a in chars:
            v = a.get('variant', '?')
            by[v][0] += a['class'] == 'LANDED'
            died = num(a.get('diedMs'), -1)
            if died >= 0:
                by[v][2].add((num(a['sent'], 0) + died) // 200)  # one death seen by every pending packet
                by[v][1] += a.get('killExp') == '1'
        for v in sorted(by):
            landed, last, deaths = by[v][0], by[v][1], len(by[v][2])
            h = ms.get(v, 0) / 3600000.0
            print('  %-10s hits %d LANDED %d  deaths %d  our last hits %d%s  hits/kill %s' % (
                v, sum(1 for a in chars if a.get('variant') == v), landed, deaths, last,
                ('  per hour (evhunt %.2f h): deaths %.1f, last hits %.1f' % (h, deaths / h, last / h)) if h else '',
                '%.1f' % (landed / float(deaths)) if deaths else '-'))
    # the event hunter's own counters (bench rows with event.* columns), deltas per variant
    acc = collections.defaultdict(lambda: collections.Counter())
    by_slot = collections.defaultdict(list)
    for r in bench:
        if 'event.lastHits' in r:
            by_slot[r.get('slot')].append(r)
    for rs in by_slot.values():
        for a, b in zip(rs, rs[1:]):
            if b.get('event.state') in (None, '', 'None', 'null', 'off'):
                continue
            v = b.get('combat.variant', 'base') or 'base'
            c = acc[v]
            c['sec'] += max(0, num(b.get('sec'), 0) - num(a.get('sec'), 0))
            c['kills'] += max(0, kills_of(b.get('event.kills')) - kills_of(a.get('event.kills')))
            for k in ('lastHits', 'drops', 'zones', 'found'):
                c[k] += max(0, num(b.get('event.' + k), 0) - num(a.get('event.' + k), 0))
    if not acc:
        print('  no event.* columns in the bench rows')
    for v in sorted(acc):
        c = acc[v]
        h = c['sec'] / 3600.0 or 1.0
        print('  event %-10s %.2f h: kills %d (%.1f/h)  last hits %d (%.1f/h)  drops %d  zones %d  found %d' % (
            v, c['sec'] / 3600.0, c['kills'], c['kills'] / h, c['lastHits'], c['lastHits'] / h, c['drops'],
            c['zones'], c['found']))


def read_mehp(fn):
    """(t, hp, full) of each "[ftrace] t MEHP a->b/full" line (FarmEngine, -Dnro.farmtrace=true), in time order."""
    out = []
    for line in open(fn, encoding='utf-8', errors='replace'):
        if line.startswith('[ftrace] ') and ' MEHP ' in line:
            f = line.split()
            m = re.match(r'-?\d+->(-?\d+)/(\d+)$', f[3]) if len(f) > 3 else None
            if m and num(f[1]) is not None:
                out.append((num(f[1]), int(m.group(1)), int(m.group(2))))
    out.sort()
    return out


def own_hp_bucket(mehp, times):
    """Our HP % at a send time from the MEHP lines: me<5%, me5-20%, me20+%, or me? before any line."""
    def at(t):
        j = bisect.bisect_right(times, t) - 1
        if j < 0 or mehp[j][2] <= 0:
            return 'me?'
        p = mehp[j][1] * 100.0 / mehp[j][2]
        return 'me<5%' if p < 5 else ('me5-20%' if p < 20 else 'me20+%')
    return at


def own_hp(attacks, mehp):
    """Outcome classes by our own HP at the send (run V1: HP held at 1 among the mobs, 1-2 % of those packets landed)."""
    if not mehp or not attacks:
        return
    at = own_hp_bucket(mehp, [m[0] for m in mehp])
    table('by own HP at send (MEHP lines)', attacks, lambda r: at(num(r.get('sent'), 0)))


def main(argv):
    for fn in argv:
        attacks, respawns, budgets, marks, bench, exps = read(fn)
        print('== %s' % fn)
        outcomes(attacks, exps)
        own_hp(attacks, read_mehp(fn))
        budget(budgets, marks)
        respawn(respawns)
        bench_stats(bench, attacks)
        boss_stats(attacks, bench, budgets, marks)


if __name__ == '__main__':
    main(sys.argv[1:])
