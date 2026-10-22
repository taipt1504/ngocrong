#!/usr/bin/env bash
# Regenerate src/dragonboy250/java from docs/source/Dragonboy250 v3.5.jar.
# Needs: JDK 17+, python3, and these jars in $TOOLS (default: tools/decompile/lib):
#   vineflower-1.12.0.jar, asm-9.11.1.jar, asm-tree-9.11.1.jar, asm-commons-9.11.1.jar  (Maven Central)
# Names come from mappings/game.tsv; the remaining obfuscated ones become class_N / field_N / method_N.
# Writes $WORK/mapped.jar.names.tsv: every identifier with its final name (input for translate_names.py).
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
HERE="$ROOT/tools/decompile"
TOOLS="${TOOLS:-$HERE/lib}"
WORK="${WORK:?set WORK to an empty working dir}"
API="$ROOT/lib/midpapi20-2.0.4.jar:$ROOT/lib/cldcapi11-2.0.4.jar"
ASM="$TOOLS/asm-9.11.1.jar:$TOOLS/asm-tree-9.11.1.jar:$TOOLS/asm-commons-9.11.1.jar"

mkdir -p "$WORK/bin" "$WORK/src" "$WORK/classes"
# 1. Fold constant tables, x^k^k pairs and XOR-encrypted strings (key "hunghero", decryptor nro/Y.b).
javac -nowarn -cp "$ASM" -d "$WORK/bin" "$HERE/Deobf.java" "$HERE/MapApply.java"
java -cp "$ASM:$WORK/bin" Deobf "$ROOT/docs/source/Dragonboy250 v3.5.jar" "$WORK/deobf.jar" nro/Y.b hunghero
# 2. Apply names; unique fallbacks for ProGuard-overloaded / case-colliding identifiers. Then decompile.
java -cp "$ASM:$WORK/bin" MapApply "$WORK/deobf.jar" "$WORK/mapped.jar" "$ROOT/mappings/game.tsv" "$API" nro/ 2> "$WORK/mapapply.log"
tail -1 "$WORK/mapapply.log"
java -jar "$TOOLS/vineflower-1.12.0.jar" --variable-renaming=jad -e="$ROOT/lib/midpapi20-2.0.4.jar" -e="$ROOT/lib/cldcapi11-2.0.4.jar" \
  "$WORK/mapped.jar" "$WORK/src" > "$WORK/vineflower.log"
# 3. Hand fixes, network command ids -> Cmd constants, then restore stripped "throws" clauses until javac is clean.
python3 "$HERE/fixups_dragonboy.py" "$WORK/src"
python3 "$HERE/cmd_constants.py" "$ROOT/mappings/cmd.tsv" "$WORK/src"
find "$WORK/src" -name '*.java' > "$WORK/files.txt"
python3 "$HERE/fixdupvars.py" "$API" "$WORK/files.txt" "$WORK/classes"
python3 "$HERE/name_leftovers.py" "$WORK/src"
python3 "$HERE/addthrows.py" "$API" "$WORK/files.txt" "$WORK/classes"
# 4. Widen byte/short locals the decompiler invented (they wrap and hang loops), checked against mapped.jar bytecode.
python3 "$HERE/widen_locals.py" "$API" "$WORK/files.txt" "$WORK/classes" "$WORK/mapped.jar"

rm -rf "$ROOT/src/dragonboy250/java" && mkdir -p "$ROOT/src/dragonboy250/java"
cp -R "$WORK/src/nro" "$ROOT/src/dragonboy250/java/"
# Control Manager hook call (ManagerHook.java itself is in src/dragonboy250/manager/).
python3 "$ROOT/tools/manager/apply_hooks.py"
# Hand edits kept as a patch (security fixes, TaiPT.DEV labels); PATCHES=0 skips it (tools/decompile/save_patches.sh).
if [ "${PATCHES:-1}" = 1 ]; then git -C "$ROOT" apply tools/decompile/patches/game.patch; fi
echo "regenerated $ROOT/src/dragonboy250/java"
