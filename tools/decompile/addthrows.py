# Add "throws X" to methods javac reports as having unreported checked exceptions. Repeat until fixpoint.
import re, subprocess, sys
cp, files = sys.argv[1], sys.argv[2]
for it in range(50):
    r = subprocess.run(['javac','-nowarn','-Xmaxerrs','100000','--release','8','-encoding','UTF-8','-cp',cp,'-d',sys.argv[3],'@'+files],capture_output=True,text=True)
    errs = re.findall(r'^(.*?\.java):(\d+): error: unreported exception (\w+); must be caught', r.stderr, re.M)
    other = [l for l in r.stderr.splitlines() if ': error:' in l and 'unreported exception' not in l]
    print(f'iter {it}: unreported={len(errs)} other={len(other)}')
    if not errs:
        print('\n'.join(other[:20])); break
    done = set()
    for f, ln, exc in errs:
        L = open(f).read().split('\n'); i = int(ln) - 1
        while i >= 0 and not re.match(r'^   (?! )[^=;]*\b[\w$]+\([^)]*\)( throws [\w, .]+)? \{$', L[i]) and not re.match(r'^   (?! )static \{$', L[i]): i -= 1
        if (f, i, exc) in done: continue
        if i < 0 or L[i].strip() == 'static {': print('cannot place throws:', f, ln, exc); continue
        done.add((f, i, exc))
        m = re.search(r' throws ([\w, .]+) \{$', L[i])
        if m:
            ex = [e.strip() for e in m.group(1).split(',')]
            if exc not in ex: L[i] = L[i][:m.start()] + ' throws ' + ', '.join(ex + [exc]) + ' {'
        else:
            L[i] = L[i][:-2] + ' throws ' + exc + ' {'
        s = '\n'.join(L)
        if exc == 'IOException' and 'import java.io.IOException;' not in s and 'import java.io.*;' not in s:
            s = re.sub(r'^(package [\w.]+;\n)', r'\1\nimport java.io.IOException;', s, count=1, flags=re.M)
        if exc == 'RecordStoreException' and 'import javax.microedition.rms.RecordStoreException;' not in s:
            s = re.sub(r'^(package [\w.]+;\n)', r'\1\nimport javax.microedition.rms.RecordStoreException;', s, count=1, flags=re.M)
        open(f, 'w').write(s)
