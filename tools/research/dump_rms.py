# Decode NRO data tables cached in MicroEmulator RMS (.rs) into TSV.
import struct, sys, os
D, OUT = sys.argv[1], sys.argv[2]
class R:
    def __init__(s, b): s.b, s.p = b, 0
    def take(s, n): v = s.b[s.p:s.p+n]; s.p += n; return v
    def i8(s): return struct.unpack('>b', s.take(1))[0]
    def u8(s): return s.take(1)[0]
    def i16(s): return struct.unpack('>h', s.take(2))[0]
    def i32(s): return struct.unpack('>i', s.take(4))[0]
    def i64(s): return struct.unpack('>q', s.take(8))[0]
    def bool(s): return s.u8() != 0
    def utf(s): n = struct.unpack('>H', s.take(2))[0]; return s.take(n).decode('utf-8', 'replace')
    def left(s): return len(s.b) - s.p
def record(name):
    r = R(open(os.path.join(D, 'vj' + name + '.rs'), 'rb').read())
    r.utf(); r.i32(); r.i64(); r.i32()
    r.i32(); n = r.i32(); return r.take(n)
def w(fn, header, rows):
    with open(os.path.join(OUT, fn), 'w') as f:
        f.write('\t'.join(header) + '\n')
        for row in rows: f.write('\t'.join(str(x).replace('\t', ' ').replace('\n', '\\n') for x in row) + '\n')
    print(fn, len(rows))
# maps, npcs, mobs
r = R(record('NRmap')); ver = r.i8()
maps = [r.utf() for _ in range(r.i16())]
w('maps.tsv', ['id', 'name'], list(enumerate(maps)))
npcs = []
for i in range(r.i8() & 255):
    name = r.utf(); h, b, l = r.i16(), r.i16(), r.i16()
    menu = [[r.utf() for _ in range(r.i8())] for _ in range(r.i8())]
    npcs.append((i, name, h, b, l, ' | '.join('/'.join(m) for m in menu)))
w('npcs.tsv', ['id', 'name', 'head', 'body', 'leg', 'menu'], npcs)
mobs = []
for i in range(r.i16()):
    mobs.append((i, r.i8(), r.utf(), r.i64(), r.i8(), r.i8(), r.i8()))
w('mobs.tsv', ['id', 'type', 'name', 'hp', 'rangeMove', 'speed', 'dartType'], mobs)
print('map left', r.left())
# skills
r = R(record('NRskill')); r.i8()
opts = [r.utf() for _ in range(r.i8())]
w('skill_options.tsv', ['id', 'name'], list(enumerate(opts)))
tpl, lv = [], []
for c in range(r.i8()):
    cname = r.utf()
    for _ in range(r.i8()):
        sid, name, maxp, mut, typ, icon, dam, desc = r.i8(), r.utf(), r.i8(), r.i8(), r.i8(), r.i16(), r.utf(), r.utf()
        tpl.append((c, cname, sid, name, maxp, mut, typ, icon, dam, desc))
        for _ in range(r.i8()):
            skid, pt, pow_, mana, cd, dx, dy, x1, dmg, x2, more = r.i16(), r.i8(), r.i64(), r.i16(), r.i32(), r.i16(), r.i16(), r.i8(), r.i16(), r.i16(), r.utf()
            lv.append((c, sid, name, skid, pt, pow_, mana, cd, dx, dy, x1, dmg, x2, more))
w('skill_templates.tsv', ['class', 'className', 'templateId', 'name', 'maxPoint', 'manaUseType', 'type', 'iconId', 'damInfo', 'description'], tpl)
w('skills.tsv', ['class', 'templateId', 'name', 'skillId', 'point', 'powRequire', 'manaUse', 'coolDownMs', 'dx', 'dy', 'unkByte', 'damage', 'unkShort', 'moreInfo'], lv)
print('skill left', r.left())
# items
r = R(record('NRitem0')); r.i8(); r.i8()
io = [(i, r.utf(), r.i8()) for i in range(r.i16())]
types = {}
try:
    for _ in range(r.i16()): k = r.i16(); types[k] = r.u8()
except Exception: pass
w('item_options.tsv', ['id', 'name', 'byte', 'type'], [(a, b, c, types.get(a, '')) for a, b, c in io])
r = R(record('NRitem1')); r.i8(); r.i8()
items = [(k, r.i8(), r.i8(), r.utf(), r.utf(), r.i8(), r.i32(), r.i16(), r.i16(), r.bool()) for k in range(r.i16())]
w('items.tsv', ['id', 'type', 'gender', 'name', 'description', 'level', 'powerRequire', 'iconId', 'partId', 'isUpToUp'], items)
print('item left', r.left())
