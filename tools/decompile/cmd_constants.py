# Bind network command ids to named constants in the decompiled game sources.
#
#   python3 cmd_constants.py <mappings/cmd.tsv> <java-src-root>
#
# Writes nro/net/Cmd.java with every constant of the C# client's Cmd class, then rewrites
#   new Message((byte)N)                      -> new Message(Cmd.NAME)
#   case N:  inside  switch (<x>.command) {   -> case Cmd.NAME:
# Main command ids come from the C# Cmd block CLAN_* and LOCK_INVENTORY onward. Sub-command ids are bound per group:
#   messageNotLogin((byte)N) and the switch in Controller.messageNotLogin(Message)     -> LOGIN .. MESSAGE_TIME
#   messageNotMap((byte)N)   and the switch in Controller.messageNotMap(Message)       -> LOGOUT .. UPDATE_TYPE_PK, CLIENT_OK .. GET_IMG_BY_NAME
#   messageSubCommand((byte)N) and the switch in Controller.messageSubCommand(Message) -> ME_LOAD_ALL .. USE_BOOK_SKILL
# Ids that are ambiguous inside their group are left as numbers.
import os, re, sys

cs_path, root = sys.argv[1:3]
consts = [tuple(l.rstrip('\n').split('\t')) for l in open(cs_path) if l.strip() and not l.startswith('#')]
names = [n for n, _ in consts]
# main ids: the CLAN_* block (PLAYER_ATTACK_PLAYER .. CLAN_CREATE_INFO) and everything from LOCK_INVENTORY on
clan = names.index('PLAYER_ATTACK_PLAYER')
by_value = {}
for n, v in consts[clan:names.index('CLAN_CREATE_INFO') + 1] + consts[names.index('LOCK_INVENTORY'):]:
    by_value.setdefault(int(v), []).append(n)
unique = {v: ns[0] for v, ns in by_value.items() if len(ns) == 1}


def group(*ranges):
    vals = {}
    for a, b in ranges:
        for n, v in consts[names.index(a):names.index(b) + 1]:
            vals.setdefault(int(v), []).append(n)
    return {v: ns[0] for v, ns in vals.items() if len(ns) == 1}


SUB = {
    'messageNotLogin': group(('LOGIN', 'MESSAGE_TIME')),
    'messageNotMap': group(('LOGOUT', 'UPDATE_TYPE_PK'), ('CLIENT_OK', 'GET_IMG_BY_NAME')),
    'messageSubCommand': group(('ME_LOAD_ALL', 'USE_BOOK_SKILL')),
}

pkg = os.path.join(root, 'nro', 'net')
with open(os.path.join(pkg, 'Cmd.java'), 'w') as f:
    f.write('package nro.net;\n\n/** Network command ids, names from the C# NRO client (Cmd.cs). Sub-command ids share values with main ids. */\n')
    f.write('public final class Cmd {\n')
    for n, v in consts:
        f.write(f'   public static final byte {n} = {v};\n')
    f.write('}\n')

def bind_cases(body, ids):
    """Replace "case N:" at nesting level 0 of the switch body that starts at body[0]; returns the whole rest."""
    res, d, pos = [], 0, 0
    for cm in re.finditer(r'[{}]|\bcase (-?\d+):', body):
        if cm.group(0) == '{': d += 1
        elif cm.group(0) == '}':
            d -= 1
            if d < 0: break
        elif d == 0 and int(cm.group(1)) in ids:
            res.append(body[pos:cm.start()] + f'case Cmd.{ids[int(cm.group(1))]}:')
            pos = cm.end()
    res.append(body[pos:])
    return ''.join(res)


NEWMSG = re.compile(r'new Message\(\(byte\)(-?\d+)\)')
SWITCH = re.compile(r'switch \([\w.()]+\.command\) \{')
def add_import(t, name):
    """Insert "import <name>;" in sorted place among the imports, unless the file is in the same package."""
    if re.search(r'^package ' + re.escape(name.rsplit('.', 1)[0]) + ';', t, re.M):
        return t
    line = f'import {name};\n'
    imports = list(re.finditer(r'^import [\w.]+;\n', t, re.M))
    for m in imports:
        if m.group(0) > line:
            return t[:m.start()] + line + t[m.start():]
    if imports:
        return t[:imports[-1].end()] + line + t[imports[-1].end():]
    m = re.search(r'^package [\w.]+;\n', t, re.M)
    return t[:m.end()] + '\n' + line + t[m.end():]


changed = 0
files = [os.path.join(d, f) for d, _, fs in os.walk(os.path.join(root, 'nro')) for f in fs if f.endswith('.java')]
for p in sorted(files):
    if p == os.path.join(pkg, 'Cmd.java'):
        continue
    s = open(p).read()
    t = NEWMSG.sub(lambda m: f'new Message(Cmd.{unique[int(m.group(1))]})' if int(m.group(1)) in unique else m.group(0), s)
    for helper, ids in SUB.items():
        t = re.sub(helper + r'\(\(byte\)(-?\d+)\)', lambda m: f'{helper}(Cmd.{ids[int(m.group(1))]})' if int(m.group(1)) in ids else m.group(0), t)
        # first switch inside the handler "void <helper>(Message ...)"
        hm = re.search(r'void ' + helper + r'\(Message \w+\) [^{]*\{', t)
        if hm:
            sm = re.compile(r'switch \([^)]*\) \{').search(t, hm.end())
            if sm:
                t = t[:sm.end()] + bind_cases(t[sm.end():], ids)
    # case labels of switches over a message command, at the switch's own nesting level only
    out, i = [], 0
    for m in SWITCH.finditer(t):
        if m.start() < i:
            continue
        out.append(t[i:m.end()])
        depth, j = 1, m.end()
        k = j
        while depth and k < len(t):
            if t[k] == '{': depth += 1
            elif t[k] == '}': depth -= 1
            k += 1
        body = t[j:k]
        # replace "case N:" only where the brace depth relative to the switch is 0
        res, d, pos = [], 0, 0
        for cm in re.finditer(r'[{}]|\bcase (-?\d+):', body):
            if cm.group(0) == '{': d += 1
            elif cm.group(0) == '}': d -= 1
            elif d == 0 and int(cm.group(1)) in unique:
                res.append(body[pos:cm.start()] + f'case Cmd.{unique[int(cm.group(1))]}:')
                pos = cm.end()
        res.append(body[pos:])
        out.append(''.join(res))
        i = k
    out.append(t[i:])
    t = ''.join(out)
    if t != s:
        t = add_import(t, 'nro.net.Cmd')
        open(p, 'w').write(t)
        changed += 1
print(f'Cmd.java: {len(consts)} constants; bound {len(unique)} main ids; files changed {changed}', file=sys.stderr)
