# Fix "variable X is already defined" errors left by the decompiler's variable renamer: the redeclaration and
# its uses up to the end of the enclosing block become X2 (X3, ...). Repeats until javac reports none.
#
#   python3 fixdupvars.py <classpath|-> <files.txt> <outdir>
import re, subprocess, sys

cp, files, out = sys.argv[1:4]
for it in range(30):
    args = ['javac', '-nowarn', '-Xmaxerrs', '100000', '--release', '8', '-encoding', 'UTF-8', '-implicit:none', '-d', out, '@' + files]
    if cp != '-':
        args[1:1] = ['-cp', cp]
    r = subprocess.run(args, capture_output=True, text=True)
    errs = re.findall(r'^(.*?\.java):(\d+): error: variable (\w+) is already defined', r.stderr, re.M)
    print(f'iter {it}: duplicate variables={len(errs)}')
    if not errs:
        break
    done = set()
    for f, ln, name in errs:
        if f in done:
            continue   # one fix per file per round: offsets change
        done.add(f)
        s = open(f).read()
        lines = s.split('\n')
        pos = sum(len(l) + 1 for l in lines[:int(ln) - 1])
        m = re.compile(r'\b' + re.escape(name) + r'\b').search(s, pos)
        if not m:
            continue
        depth, i = 0, m.start()
        while i < len(s):
            if s[i] == '{': depth += 1
            elif s[i] == '}':
                depth -= 1
                if depth < 0: break
            i += 1
        k = 2
        while re.search(r'\b' + re.escape(f'{name}{k}') + r'\b', s): k += 1
        ren = lambda t: re.sub(r'(?<![\w.])' + re.escape(name) + r'\b', f'{name}{k}', t)
        if re.match(r'\s*=(?!=)', s[m.end():]):
            # "T x = <init>;": the initializer still sees the outer variable
            semi = s.index(';', m.end())
            seg = f'{name}{k}' + s[m.end():semi + 1] + ren(s[semi + 1:i])
        else:
            seg = ren(s[m.start():i])
        open(f, 'w').write(s[:m.start()] + seg + s[i:])
