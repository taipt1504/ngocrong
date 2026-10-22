#!/usr/bin/env python3
"""Re-insert the Control Manager hook call into regenerated game source.

Run after tools/decompile/regen_dragonboy.sh. ManagerHook.java itself lives in src/dragonboy250/manager/ (not touched
by regen); only the call at the top of GameCanvas.update has to be put back. Safe to run twice.
"""
import pathlib
import sys

ROOT = pathlib.Path(__file__).resolve().parents[2]
CANVAS = ROOT / 'src/dragonboy250/java/nro/GameCanvas.java'
ANCHOR = '   public final void update() {\n'
CALL = '      ManagerHook.tick();\n'

s = CANVAS.read_text(encoding='utf-8')
if ANCHOR + CALL in s:
    print('hook already present')
    sys.exit(0)
if s.count(ANCHOR) != 1:
    sys.exit(f'expected exactly one GameCanvas.update in {CANVAS}, found {s.count(ANCHOR)}')
CANVAS.write_text(s.replace(ANCHOR, ANCHOR + CALL), encoding='utf-8')
print('hook inserted')
