# Insert casts where decompiled code relies on generic types the obfuscator stripped:
#   "incompatible types: Object cannot be converted to X"  ->  (X) (expr)   [ (Iterable<X>) (Object) (expr) in for-each ]
# Usage: python3 autocast.py <classpath> <files.txt> <outdir>   (repeats until javac reports none)
import re, subprocess, sys

cp, files, out = sys.argv[1:4]
BOX = {'boolean': 'Boolean', 'long': 'Long', 'int': 'Integer', 'short': 'Short', 'byte': 'Byte', 'char': 'Character',
       'float': 'Float', 'double': 'Double'}


def expr_start(line, caret):
    """Start of the primary expression containing caret (javac points at the last call/selector)."""
    i = caret
    while i > 0:
        c = line[i - 1]
        if c.isalnum() or c in '_$.':
            i -= 1
        elif c in ')]':
            depth = 0
            j = i - 1
            while j >= 0:
                if line[j] in ')]':
                    depth += 1
                elif line[j] in '([':
                    depth -= 1
                    if depth == 0:
                        break
                j -= 1
            i = j
        else:
            break
    return i


def expr_end(line, start):
    """End index of the expression starting at start: stops at ';', or ',' / ')' that closes an outer paren."""
    depth = 0
    i = start
    while i < len(line):
        c = line[i]
        if c == '"':
            i += 1
            while line[i] != '"':
                i += 2 if line[i] == '\\' else 1
        elif c in '([{':
            depth += 1
        elif c in ')]}':
            if depth == 0:
                return i
            depth -= 1
        elif c in ';,' and depth == 0:
            return i
        i += 1
    return len(line)


for it in range(20):
    args = ['javac', '-nowarn', '-Xmaxerrs', '100000', '--release', '8', '-encoding', 'UTF-8', '-d', out, '@' + files]
    if cp:
        args[1:1] = ['-cp', cp]
    r = subprocess.run(args, capture_output=True, text=True)
    errs = re.findall(r'^(.*?\.java):(\d+): error: incompatible types: Object(\[\])? cannot be converted to ([\w.<>\[\]]+)\n(.*)\n( *)\^', r.stderr, re.M)
    print(f'iter {it}: casts={len(errs)}')
    if not errs:
        break
    # Apply right-to-left per line so earlier columns stay valid.
    by_line = {}
    for f, ln, arr, typ, src, caret in errs:
        by_line.setdefault((f, int(ln)), []).append((len(caret), typ, src))
    for (f, ln), items in by_line.items():
        L = open(f).read().split('\n')
        line = L[ln - 1]
        for col, typ, src in sorted(set(items), reverse=True):
            if line != src:
                continue  # line already changed this round; next iteration handles it
            start, end = expr_start(line, col), expr_end(line, col)
            e = line[start:end]
            col = start
            if re.search(r'\bfor \(', line[:col]) and ' : ' in line[:col]:
                cast = f'(Iterable<{BOX.get(typ, typ)}>) (Object) ({e})'
            else:
                cast = f'({BOX.get(typ, typ)}) ({e})'
            line = line[:col] + cast + line[end:]
        L[ln - 1] = line
        open(f, 'w').write('\n'.join(L))
