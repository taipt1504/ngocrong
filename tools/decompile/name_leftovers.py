# Give remaining "varN" method parameters a name derived from their type (ActionEvent -> event, Main -> main).
# Only parameters of method/constructor declarations are renamed, inside that declaration and its body; a name is
# only used if the word does not occur anywhere in the file yet, so it cannot shadow or capture anything.
#
#   python3 name_leftovers.py <java-src-root>
import os, re, sys

SPECIAL = {'ActionEvent': 'event', 'MouseEvent': 'event', 'KeyEvent': 'event', 'MouseWheelEvent': 'event',
           'WindowEvent': 'event', 'ComponentEvent': 'event', 'FocusEvent': 'event', 'ItemEvent': 'event',
           'ChangeEvent': 'event', 'ListSelectionEvent': 'event', 'PropertyChangeEvent': 'event', 'TreeSelectionEvent': 'event',
           'DocumentEvent': 'event', 'Graphics': 'g', 'Object': 'obj', 'String': 'str', 'int': 'value', 'long': 'value',
           'boolean': 'flag', 'byte': 'value', 'short': 'value', 'char': 'ch', 'float': 'value', 'double': 'value'}
KW = set('abstract assert boolean break byte case catch char class const continue default do double else enum extends final '
         'finally float for goto if implements import instanceof int interface long native new package private protected '
         'public return short static strictfp super switch synchronized this throw throws transient try void volatile while '
         'true false null var yield record'.split())
# one-line method or constructor declaration
DECL = re.compile(r'^[ \t]+(?:(?:public|private|protected|static|final|synchronized|abstract|native)[ \t]+)*'
                  r'(?:[\w$<>\[\],.]+[ \t]+)?([\w$]+)\(([^()\n]*)\)[ \t]*(?:throws [\w., ]+)?[ \t]*([{;])[ \t]*$', re.M)
PARAM = re.compile(r'([\w$<>\[\].]+)\s+(var\d+)\b')
STATEMENT = {'if', 'for', 'while', 'switch', 'catch', 'synchronized', 'return', 'new', 'else'}


def base_name(ty):
    arr = ty.endswith('[]')
    t = re.sub(r'<.*>', '', ty).replace('[]', '').split('.')[-1].split('$')[-1]
    n = SPECIAL.get(t) or (t[0].lower() + t[1:])
    return n + ('s' if arr and not n.endswith('s') else '')


def body_end(s, i):
    depth = 0
    while i < len(s):
        c = s[i]
        if c == '"' or c == "'":
            j = i + 1
            while j < len(s) and s[j] != c:
                j += 2 if s[j] == '\\' else 1
            i = j + 1
            continue
        if c == '{': depth += 1
        elif c == '}':
            depth -= 1
            if depth == 0: return i + 1
        i += 1
    return len(s)


total = 0
for d, _, fs in os.walk(sys.argv[1]):
    for f in fs:
        if not f.endswith('.java'): continue
        p = os.path.join(d, f)
        s = open(p).read()
        if not re.search(r'\bvar\d+\b', s): continue
        decls = [m for m in DECL.finditer(s) if m.group(1) not in STATEMENT and PARAM.search(m.group(2))]
        words = set(re.findall(r'\b\w+\b', s))
        for m in reversed(decls):   # bottom-up keeps earlier offsets valid
            end = body_end(s, m.end(3) - 1) if m.group(3) == '{' else m.end()
            seg = s[m.start():end]
            for pm in PARAM.finditer(m.group(2)):
                old = pm.group(2)
                n0 = base_name(pm.group(1))
                n, k = n0, 2
                while n in KW or n in words:
                    n, k = f'{n0}{k}', k + 1
                words.add(n)
                seg = re.sub(r'(?<![\w.])' + old + r'\b', n, seg)
                total += 1
            s = s[:m.start()] + seg + s[end:]
        open(p, 'w').write(s)
print(f'named leftover parameters: {total}', file=sys.stderr)
