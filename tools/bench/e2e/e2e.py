#!/usr/bin/env python3
"""Real E2E runs of the mod cards (docs/control-manager/workflow.md, audit-2026-11-07.md 4.3).

    python3 -I tools/bench/e2e/e2e.py SCENARIO [SCENARIO...] [--block N] [--keep]

A scenario (tools/bench/e2e/scenarios/<card>.e2e) is a Driver step file with directives:

    #card hoisinh                 the ModCatalog component it covers
    #block 0                      the account: block N of docs/account.md (the --block option overrides it)
    #group Name k=v,k=v           a mod group written into the run's home (every group gets the safe values below)
    #expect REGEX                 the log must match REGEX: the DoD's signal
    #expect[card] REGEX           a signal of one card of a scenario that covers several (credited to that card only)
    #expectn N REGEX              the log must match REGEX at least N times
    #forbid REGEX                 the log must never match REGEX
    login steps ...               Driver steps; {cred} is the run's credential file, {server} the block's server

The run uses a fresh home under $TMPDIR (nothing of the user's own Control Manager is touched), builds the jars
(./gradlew -q build -x test), runs the Driver, prints PASS/FAIL per directive, appends one line per scenario to
build/e2e/results.tsv (no account name, no character name) and deletes the credential file, the home and, unless
--keep, the log. Credentials are read from docs/account.md and written only to a 0600 file; they are never printed.
"""
import os
import re
import shutil
import subprocess
import sys
import tempfile
import time

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), '..', '..', '..'))
# Every E2E run is on Vũ trụ 15 (user 2026-11-07: all test accounts there); E2E_SERVER= (empty) uses the block's.
SERVER = 'Vũ trụ 15'
SAFE = {'drop': '0', 'itemusems': '', 'petx2': '0', 'petbean': '0', 'mapcs193': '0', 'flagoff': '0', 'flagon': '0', 'ak': '0'}  # ak: an attacker group stops hitting


def account(block):
    """(user, password, server) of block N of docs/account.md; never printed."""
    blocks = [b for b in open(os.path.join(ROOT, 'docs', 'account.md'), encoding='utf-8').read().split('\n\n') if b.strip()]
    d = dict((k.strip().lower(), v.strip()) for k, v in (l.split(':', 1) for l in blocks[block].splitlines() if ':' in l))
    user = next(v for k, v in d.items() if k not in ('password', 'server'))
    server = d.get('server', '')
    server = server[:1].upper() + server[1:]  # "vũ trụ 4" -> "Vũ trụ 4", as the game lists it
    server = os.environ.get('E2E_SERVER', SERVER) or server
    return user, d['password'], server


def parse(path):
    sc = {'card': os.path.basename(path).rsplit('.', 1)[0], 'block': 1, 'groups': [], 'expect': [], 'forbid': [],
          'steps': []}
    for line in open(path, encoding='utf-8').read().splitlines():
        if line.startswith('#card '):
            sc['card'] = line[6:].strip()
        elif line.startswith('#block2 '):
            sc['block2'] = int(line[8:].strip())  # a second account of the run: {cred2}
        elif line.startswith('#block '):
            sc['block'] = int(line[7:].strip())
        elif line.startswith('#group '):
            parts = line[7:].strip().split(' ', 1)
            values = dict(SAFE)
            if len(parts) > 1 and parts[1].strip():
                for kv in re.split(r',(?=[a-z0-9]+=)', parts[1]):  # a value may hold commas (bossnames)
                    k, v = kv.split('=', 1)
                    values[k.strip()] = v.strip()
            sc['groups'].append((parts[0], values))
        elif re.match(r'#(expectn|expect|forbid)(\[[a-z0-9]+\])? ', line):
            m = re.match(r'#(expectn|expect|forbid)(?:\[([a-z0-9]+)\])? (.*)$', line)
            kind, card, rest = m.group(1), m.group(2), m.group(3).strip()
            if kind == 'expectn':
                n, rx = rest.split(' ', 1)
                sc['expect'].append((rx, int(n), card))
            elif kind == 'expect':
                sc['expect'].append((rest, 1, card))
            else:
                sc['forbid'].append((rest, card))
        elif line.startswith('#') or not line.strip():
            continue
        else:
            sc['steps'].append(line)
    return sc


def write_home(home, groups):
    m = os.path.join(home, '.microemulator', 'manager')
    os.makedirs(m, mode=0o700, exist_ok=True)
    groups = [('Bench idle', dict(SAFE, farm='0', tg='60'))] + groups
    lines = ['count=%d' % len(groups)]
    for i, (name, values) in enumerate(groups):
        lines += ['profile.%d.id=g%d' % (i, i), 'profile.%d.name=%s' % (i, name)]
        lines += ['profile.%d.value.%s=%s' % (i, k, v) for k, v in values.items()]
    open(os.path.join(m, 'profiles.properties'), 'w', encoding='utf-8').write('\n'.join(lines) + '\n')
    open(os.path.join(m, 'settings.properties'), 'w', encoding='utf-8').write('statsOn=true\n')


def verdict(sc, log):
    """(status, text, card) per signal; card None applies to every card of the scenario."""
    rows = []
    for rx, n, card in sc['expect']:
        c = len(re.findall(rx, log, re.M))
        rows.append(('PASS' if c >= n else 'FAIL', 'expect %s >= %d (seen %d)' % (rx, n, c), card))
    for rx, card in sc['forbid']:
        c = len(re.findall(rx, log, re.M))
        rows.append(('PASS' if c == 0 else 'FAIL', 'forbid %s (seen %d)' % (rx, c), card))
    if 'exit=0' not in log or '[driver] FAIL' in log:
        rows.append(('FAIL', 'the Driver did not finish its steps', None))
    return rows


def inconclusive(log):
    """The account never got into the game (a crowded server, maintenance): no verdict on the feature."""
    return '[driver] in game' not in log


def run(path, block=None, keep=False):
    sc = parse(path)
    if block is not None:
        sc['block'] = block
    work = tempfile.mkdtemp(prefix='nro-e2e-')
    home, cred, libs = os.path.join(work, 'home'), os.path.join(work, 'cred'), os.path.join(ROOT, 'build', 'libs')
    user, password, server = account(sc['block'])
    old = os.umask(0o077)
    try:
        open(cred, 'w', encoding='utf-8').write(user + '\n' + password + '\n')
    finally:
        os.umask(old)
    cred2 = os.path.join(work, 'cred2')
    if 'block2' in sc:
        user2, password2, _ = account(sc['block2'])
        old = os.umask(0o077)
        try:
            open(cred2, 'w', encoding='utf-8').write(user2 + '\n' + password2 + '\n')
        finally:
            os.umask(old)
    write_home(home, sc['groups'])
    steps = os.path.join(work, 'steps.txt')
    open(steps, 'w', encoding='utf-8').write('\n'.join(s.replace('{cred2}', cred2).replace('{cred}', cred).replace('{server}', server)
                                                      for s in sc['steps']) + '\n')
    drv = os.path.join(work, 'driver')
    os.makedirs(drv)
    cp = os.pathsep.join([os.path.join(libs, 'manager.jar'), os.path.join(libs, 'emulator.jar')])
    subprocess.check_call(['javac', '-nowarn', '-d', drv, '-cp', cp, os.path.join(ROOT, 'tools', 'bench', 'Driver.java')],
                          stderr=subprocess.DEVNULL)
    logf = os.path.join(work, 'run.log')
    t0 = time.time()
    with open(logf, 'w', encoding='utf-8') as out:
        rc = subprocess.call(['java', '-Dnro.farmtrace=true', '-Dnro.combattrace=true', '-Dnro.nettrace=true', '-Duser.home=' + home, '-cp',
                              drv + os.pathsep + cp, 'Driver', steps, os.path.join(work, 'shots'),
                              os.path.join(libs, 'game.jar')], stdout=out, stderr=subprocess.STDOUT, cwd=drv)
        out.write('exit=%d\n' % rc)
    log = open(logf, encoding='utf-8', errors='replace').read()
    rows = verdict(sc, log)
    ok = all(r[0] == 'PASS' for r in rows)
    status = 'INCONCLUSIVE' if inconclusive(log) else 'PASS' if ok else 'FAIL'
    print('%s %s (block %d, %d s)' % (status, sc['card'], sc['block'], time.time() - t0))
    for r in rows:
        print('  %s %s%s' % (r[0], r[1], ' [' + r[2] + ']' if r[2] else ''))
    res = os.path.join(ROOT, 'build', 'e2e')
    os.makedirs(res, exist_ok=True)
    with open(os.path.join(res, 'results.tsv'), 'a', encoding='utf-8') as f:
        for card in sc['card'].split():
            mine = [r for r in rows if r[2] in (None, card)]
            st = 'INCONCLUSIVE' if status == 'INCONCLUSIVE' else 'PASS' if all(r[0] == 'PASS' for r in mine) else 'FAIL'
            f.write('%s\t%s\t%d\t%s\t%s\n' % (time.strftime('%Y-%m-%d %H:%M'), card, sc['block'], st,
                                             '; '.join(r[1] for r in mine if r[0] == 'FAIL')))
    os.remove(cred)
    if os.path.exists(cred2):
        os.remove(cred2)
    if keep:
        kept = os.path.join(res, sc['card'] + '.log')
        shutil.copy(logf, kept)
        print('  log kept: %s (has character names: delete after reading)' % kept)
    shutil.rmtree(work, ignore_errors=True)
    return ok


def main(argv):
    block, keep, paths = None, False, []
    i = 0
    while i < len(argv):
        if argv[i] == '--block':
            block = int(argv[i + 1])
            i += 1
        elif argv[i] == '--keep':
            keep = True
        else:
            paths.append(argv[i])
        i += 1
    subprocess.check_call([os.path.join(ROOT, 'gradlew'), '-q', 'build', '-x', 'test'], cwd=ROOT,
                          stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
    results = []
    last = None
    for p in paths:
        b = block if block is not None else parse(p)['block']
        if last is not None and b == last:
            time.sleep(120)  # the server still holds the account's last session a while: a login now kicks both
        results.append(run(p, block, keep))
        last = b
    sys.exit(0 if all(results) else 1)


if __name__ == '__main__':
    main(sys.argv[1:])
