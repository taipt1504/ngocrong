#!/usr/bin/env python3
"""Re-insert the Control Manager hook calls into regenerated game source.

Run after tools/decompile/regen_dragonboy.sh. ManagerHook.java itself lives in src/dragonboy250/manager/ (not touched
by regen); only these edits to generated files have to be put back. Safe to run twice.
"""
import pathlib
import sys

ROOT = pathlib.Path(__file__).resolve().parents[2]
NRO = ROOT / 'src/dragonboy250/java/nro'

PATCHES = [
    # the hook's tick, top of GameCanvas.update
    ('GameCanvas.java',
     '   public final void update() {\n',
     '   public final void update() {\n      ManagerHook.tick();\n'),
    # hidden slots paint about once a second (features/display-perf-misc.md (a))
    ('GameCanvas.java',
     '   public final void paint(Graphics gx) {\n',
     '   public final void paint(Graphics gx) {\n      if (!ManagerHook.shouldPaint()) {\n         return;\n      }\n\n'),
    # chat bubbles, so the hook can tell our own pet's call from anyone else's
    ('model/Char.java',
     '   public final void addInfo(String info) {\n',
     '   public final void addInfo(String info) {\n      nro.ManagerHook.onChat(this, info);\n'),
    # the mod's unconditional zone / pet / home-pick polling, replaced by on-demand requests
    ('mod/TaiptMod.java',
     '''      if (GameCanvas.gameTick % 20 == 0) {
         Service.gI().openUIZone();
      }

      if (TileMap.mapID == Char.myCharz().cgender + 21 && GameCanvas.gameTick % 10 == 0) {
         Service.gI().pickItem(-1);
      }

      if (Char.myCharz().havePet && GameCanvas.gameTick % 20 == 0) {
         Service.gI().petInfo();
      }
''',
     '      nro.ManagerHook.periodicRequests();\n'),
]

for name, old, new in PATCHES:
    path = NRO / name
    s = path.read_text(encoding='utf-8')
    if new in s:
        print(f'{name}: already patched')
        continue
    if s.count(old) != 1:
        sys.exit(f'{name}: expected the original code exactly once, found {s.count(old)}')
    path.write_text(s.replace(old, new), encoding='utf-8')
    print(f'{name}: patched')
