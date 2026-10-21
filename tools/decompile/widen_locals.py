# Undo byte/short locals the decompiler invented. Vineflower types an int local as byte/short when its constants fit,
# so "for (byte b = 10; b <= n; b += 10)" wraps at 127 and never ends. A method whose compiled code has more
# i2b/i2s narrowings than the same method in <orig.jar> gets, inside its body:
#   - byte/short locals updated with += -= ++ -- widened to int;
#   - byte/short locals assigned an explicit (byte)/(short) cast widened to int, the cast dropped;
#   - "int x = (byte)y" / "(short)y" casts dropped;
# then it recompiles; a "possible lossy conversion" on a byte/short local declaration widens that local too.
# Repeats until no method has extra narrowings. Run after the sources compile cleanly.
#
#   python3 widen_locals.py <classpath|-> <files.txt> <outdir> <orig.jar>
import re, subprocess, sys, zipfile
from collections import Counter

cp, files, out, orig = sys.argv[1:5]
sources = open(files).read().split()


def compile_():
    args = ['javac', '-nowarn', '-Xmaxerrs', '100000', '--release', '8', '-encoding', 'UTF-8', '-implicit:none', '-d', out, '@' + files]
    if cp != '-':
        args[1:1] = ['-cp', cp]
    return subprocess.run(args, capture_output=True, text=True).stderr


def narrowings(classpath, classes):
    res = {}
    for i in range(0, len(classes), 60):
        r = subprocess.run(['javap', '-c', '-p', '-cp', classpath] + classes[i:i + 60], capture_output=True, text=True)
        cls = meth = None
        for line in r.stdout.splitlines():
            m = re.match(r'^(?:[\w ]* )?(?:class|interface|enum) ([\w.$]+)', line)
            if m and not line.startswith(' '):
                cls = m.group(1); continue
            if line.startswith('  ') and not line.startswith('   ') and '(' in line:
                meth = (cls, re.sub(r'\s+throws .*', '', line.strip().rstrip(';'))); res.setdefault(meth, Counter()); continue
            m = re.search(r'\b(i2b|i2s)\b', line)
            if m and meth:
                res[meth][m.group(1)] += 1
    return res


def bodies(s, name):
    """(start, end) of the bodies of methods/constructors called name."""
    for m in re.finditer(r'\n[ \t]+[\w<>\[\], .$]*\b' + re.escape(name) + r'\([^;{]*\{', s):
        i = m.end() - 1; d = 0; e = i
        while True:
            if s[e] == '{': d += 1
            elif s[e] == '}':
                d -= 1
                if d == 0: break
            e += 1
        yield i, e + 1


def widen(body, v):
    body = re.sub(r'\b(?:byte|short) ' + v + r'\b', 'int ' + v, body)
    return re.sub(r'\b(' + v + r' = )\((?:byte|short)\)', r'\1', body)


def fix_body(body):
    for v in sorted(set(re.findall(r'\b(?:byte|short) (\w+)\b', body))):
        if re.search(r'\b' + v + r'\s*(?:\+=|-=|\+\+|--)|(?:\+\+|--)' + v + r'\b|\b' + v + r' = \((?:byte|short)\)', body):
            body = widen(body, v)
    return re.sub(r'\b(int \w+ = )\((?:byte|short)\)(?=\w)', r'\1', body)


classes = sorted(n[:-6].replace('/', '.') for n in zipfile.ZipFile(orig).namelist() if n.endswith('.class'))
base = narrowings(orig, classes)
for it in range(10):
    now = narrowings(out, classes)
    bad = sorted({m for m, c in now.items() if any(c[k] > base.get(m, Counter())[k] for k in ('i2b', 'i2s'))})
    print(f'iter {it}: methods with extra narrowings={len(bad)}')
    if not bad:
        break
    changed = set()
    for cls, sig in bad:
        f = next((p for p in sources if p.endswith('/' + cls.split('$')[0].replace('.', '/') + '.java')), None)
        name = sig.split('(')[0].split()[-1].rsplit('.', 1)[-1]
        if not f:
            continue
        s = open(f).read(); t = s
        for i, e in sorted(bodies(s, name), reverse=True):
            t = t[:i] + fix_body(t[i:e]) + t[e:]
        if t != s:
            open(f, 'w').write(t); changed.add(f)
    for _ in range(10):
        err = compile_()
        lossy = re.findall(r'^(.*?\.java):(\d+): error: incompatible types: possible lossy conversion from \w+ to (?:byte|short)', err, re.M)
        if not lossy:
            break
        for f, ln in set(lossy):
            lines = open(f).read().split('\n'); n = int(ln) - 1
            lines[n] = re.sub(r'\b(?:byte|short) (\w+ = )', r'int \1', lines[n])
            open(f, 'w').write('\n'.join(lines))
    if re.search(r'error:', err):
        sys.exit(err)
    if not changed:
        for m in bad:
            print('  left as is (no += or cast to undo; check by hand):', *m)
        break
