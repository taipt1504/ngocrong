# Hand fixes for Vineflower output of Dragonboy250 where bytecode types do not map to valid Java.
# Files are located by content and locals matched by pattern, so the fixes survive renames (mappings, variable
# renaming).  Usage: python3 fixups_dragonboy.py <java-src-root>
import os, re, sys

root = sys.argv[1]
files = [os.path.join(d, f) for d, _, fs in os.walk(root) for f in fs if f.endswith('.java')]


def edit(anchor, fn):
    hits = [p for p in files if re.search(anchor, open(p).read())]
    assert len(hits) == 1, f'fixup anchor {anchor!r} matched {len(hits)} files'
    s = open(hits[0]).read()
    t = fn(s)
    assert t != s, 'fixup did not apply: ' + hits[0]
    open(hits[0], 'w').write(t)


# Menu key handling: one local slot holds a boolean flag and, later, an int delta. Split it into
# <v> (boolean) and <v>Delta (int).
FLAG = r'(\n(\s+))int (\w+) = 0;\n((?:(?!\n\s+(?:public|private|protected) )[\s\S])*?)\3 = \(boolean\)1;'


def fix_flag(s):
    m = re.search(FLAG, s)
    v = m.group(3)
    start = m.start()
    end_int = re.search(r'if \(\(' + v + r' = [\w.]+ - this\.\w+\[0\]\) != 0', s[start:])
    a, b = start, start + end_int.start()
    flag = s[a:b]
    flag = flag.replace(f'int {v} = 0;\n', f'boolean {v} = false;\n{m.group(2)}int {v}Delta;\n', 1)
    flag = re.sub(rf'\b{v} = 1;', f'{v} = true;', flag)
    flag = flag.replace(f'{v} = (boolean)1;', f'{v} = true;').replace(f'{v} = (boolean)0;', f'{v} = false;')
    rest = s[b:]
    end = re.search(r'if \([\w.]+\(' + v + r'\) < 20', rest).end()
    rest = re.sub(rf'\b{v}\b', v + 'Delta', rest[:end]) + rest[end:]
    return s[:a] + flag + rest


edit(FLAG, fix_flag)

# Array index typed as byte by the decompiler; arithmetic result is int.
BYTE_IDX = r'(\n\s+)byte (\w+);(\n\s+if \((\w+) > 15 && \4 <= 345\) \{)'
edit(BYTE_IDX, lambda s: re.sub(BYTE_IDX, r'\1int \2;\3', s, count=1))

# <clinit> builds three arrays that are never stored (leftover of removed fields): dead code.
DEAD = r'\n\s+int\[\] (\w+) = new byte\[\]\{[^}]*\};\n\s+\1 = new int\[\]\{[^}]*\};\n\s+\1 = new int\[\]\{[^}]*\};'
edit(DEAD, lambda s: re.sub(DEAD, '', s, count=1))
