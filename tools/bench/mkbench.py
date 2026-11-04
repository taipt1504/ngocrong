"""Writes a benchmark home (mod groups) and a Driver step file.

python3 tools/bench/mkbench.py WORK HOME STEP SERVER --group NAME k=v,k=v ... --order NAME:SEC ...

WORK: scratch folder (holds HOME/, the step file in WORK/driver/, and the cred file WORK/cred). Every group gets the
safe values below (no dropping, no auto item use). An --order entry variant=NAME switches the A/B variant
(CombatCore.variant, bench runs only) for the entries after it, e.g. --order variant=base Farm:300 variant=b Farm:300. A group "Bench idle" (farm off) is
added and used before login and at the end.
"""
import os, sys

SAFE = {'drop': '0', 'itemusems': '', 'petx2': '0', 'petbean': '0', 'mapcs193': '0', 'flagoff': '0', 'flagon': '0'}


def main(argv):
    work, home, step, server = argv[:4]
    groups, order, mode = [('gi', 'Bench idle', dict(SAFE, farm='0', tg='60'))], [], None
    for a in argv[4:]:
        if a in ('--group', '--order'):
            mode = a
        elif mode == '--group' and '=' not in a:
            groups.append(('g%d' % len(groups), a, dict(SAFE)))
        elif mode == '--group':
            for kv in a.split(','):
                k, v = kv.split('=', 1)
                groups[-1][2][k] = v
        elif mode == '--order':
            name, sec = a.split(':') if ':' in a else (a, '150')
            order.append((name, sec))
    m = os.path.join(work, home, '.microemulator', 'manager')
    os.makedirs(m, exist_ok=True)
    os.chmod(m, 0o700)
    lines = ['count=%d' % len(groups)]
    for k, (gid, name, values) in enumerate(groups):
        lines += ['profile.%d.id=%s' % (k, gid), 'profile.%d.name=%s' % (k, name)]
        lines += ['profile.%d.value.%s=%s' % (k, a, b) for a, b in values.items()]
    open(os.path.join(m, 'profiles.properties'), 'w').write('\n'.join(lines) + '\n')
    steps = ['wait|3', 'addfile|Acc|%s/cred|%s' % (work, server), 'assign|Acc|Bench idle', 'login|Acc',
             'waitgame|Acc|14400', 'bench|15|5']
    for name, sec in order:
        if name.startswith('variant='):  # the A/B variant from here on (needs -Dnro.bench=true, runbench.sh sets it)
            steps += ['act|Acc|variant|' + name[8:]]
        elif name.startswith('goto='):
            steps += ['goto|Acc|' + name[5:], 'bench|20|10']
        else:
            steps += ['assign|Acc|' + name, 'bench|%s|10' % sec]
    steps += ['assign|Acc|Bench idle', 'bench|15|5', 'logout|Acc', 'wait|8']
    os.makedirs(os.path.join(work, 'driver'), exist_ok=True)
    open(os.path.join(work, 'driver', step + '.txt'), 'w').write('\n'.join(steps) + '\n')


if __name__ == '__main__':
    main(sys.argv[1:])
