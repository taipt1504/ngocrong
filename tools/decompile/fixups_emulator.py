# Hand fixes for Vineflower output of the HERO emulator payload where bytecode types do not map to valid Java.
# Files are located by content and locals matched by pattern, so the fixes survive renames (mappings, variable
# renaming).  Usage: python3 fixups_emulator.py <java-src-root>
import os, re, sys

root = sys.argv[1]
files = [os.path.join(d, f) for d, _, fs in os.walk(root) for f in fs if f.endswith('.java')]


def edit(anchor, fn, optional=False):
    hits = [p for p in files if re.search(anchor, open(p).read())]
    if optional and not hits:
        return
    assert len(hits) == 1, f'fixup anchor {anchor!r} matched {len(hits)} files'
    s = open(hits[0]).read()
    t = fn(s)
    assert t != s, 'fixup did not apply: ' + hits[0]
    open(hits[0], 'w').write(t)


# ASM ClassReader: annotation offsets typed as byte by the decompiler; they hold int offsets.
OFFSET = r'(\n\s+)byte (\w+);(\n\s+if \(\(\2 = \w+ == 0 \? \w+ : \w+\) != 0\) \{)'
edit(OFFSET, lambda s: re.sub(OFFSET, r'\1int \2;\3', s))

# ButtonName: Field[] from getDeclaredFields() was typed Object.
FIELDS = r'Object (\w+) = null;(\s+try \{\s+\1 = [\s\S]{0,400}?\.getDeclaredFields\(\);)'


def fix_fields(s):
    v = re.search(FIELDS, s).group(1)
    s = re.sub(FIELDS, r'Field[] \1 = null;\2', s, count=1)
    return s.replace(f'((Object[]){v})', v)


edit(FIELDS, fix_fields)

# J2SESoftButton: javac 1.4 class-literal helper was renamed to a(String) by the obfuscator; as a static method it clashes
# with the inherited instance method a(String) in source. Restore its javac name (only while the clash exists).
SOFT = r'class J2SESoftButton [\s\S]*public static Class a\(String \w+\) throws Throwable'
edit(SOFT,
     lambda s: re.sub(r'public static Class a\(String (\w+)\) throws Throwable \{', r'public static Class class$(String \1) throws Throwable {',
                      re.sub(r'\(([\w$]+) = a\("', r'(\1 = class$("', s), count=1),
     optional=True)

# EmulatorSlotPanel: the anonymous Runnable must read the captured copy of the error message, not the outer variable.
CAPTURE = r'(final String (\w+) = (\w+)\.getMessage\(\) != null \? \3\.getMessage\(\) : \3\.toString\(\);[\s\S]{0,600}?<br>" \+ )(?!\2\b)\w+( \+ "</center></html>")'
edit(CAPTURE, lambda s: re.sub(CAPTURE, r'\1\2\4', s, count=1), optional=True)
