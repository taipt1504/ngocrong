#!/usr/bin/env bash
# Regenerate src/taipt-emulator/java from docs/source/HERO-Emulator-V2.jar.
# Needs: JDK 17+, python3, openssl, and in $TOOLS (default: tools/decompile/lib):
#   vineflower-1.12.0.jar, asm-9.11.1.jar, asm-tree-9.11.1.jar, asm-commons-9.11.1.jar  (Maven Central)
# Names come from mappings/emulator.tsv. Writes $WORK/mapped.jar.names.tsv (input for translate_names.py).
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
HERE="$ROOT/tools/decompile"
TOOLS="${TOOLS:-$HERE/lib}"
WORK="${WORK:?set WORK to an empty working dir}"
ASM="$TOOLS/asm-9.11.1.jar:$TOOLS/asm-tree-9.11.1.jar:$TOOLS/asm-commons-9.11.1.jar"
STUBS="$ROOT/src/taipt-emulator/stubs"

mkdir -p "$WORK/bin" "$WORK/src" "$WORK/classes"
# 1. The shipped jar is a loader (loader.Bootstrap) around data.bin: AES/CBC/PKCS5 with the key/IV hard-coded in
#    Bootstrap. Decrypting yields the real emulator jar (MicroEmulator 2.0.4 + HERO additions in package emu).
KEY=3dd51155d73176473c58e3cef3c12d57
IV=59c880dcce7ace2f8e6bdde0ad04c45f
unzip -p "$ROOT/docs/source/HERO-Emulator-V2.jar" data.bin | openssl enc -d -aes-128-cbc -K "$KEY" -iv "$IV" -out "$WORK/payload.jar"
# 2. Fold the cK968.K constant table and opaque predicates, decrypt per-class mS() strings, drop the decryptors.
javac -nowarn -cp "$ASM" -d "$WORK/bin" "$HERE/Deobf.java" "$HERE/MapApply.java"
java -cp "$ASM:$WORK/bin" Deobf "$WORK/payload.jar" "$WORK/deobf.jar"
java -cp "$ASM:$WORK/bin" MapApply "$WORK/deobf.jar" "$WORK/mapped.jar" "$ROOT/mappings/emulator.tsv" - emu/ 2> "$WORK/mapapply.log"
tail -1 "$WORK/mapapply.log"
# 3. Decompile, then hand fixes, then casts for stripped generic signatures until javac is clean.
java -jar "$TOOLS/vineflower-1.12.0.jar" --variable-renaming=jad "$WORK/mapped.jar" "$WORK/src" > "$WORK/vineflower.log"
find "$WORK/src" -type f ! -name '*.java' -delete
python3 "$HERE/fixups_emulator.py" "$WORK/src"
find "$WORK/src" -name '*.java' > "$WORK/files.txt"
python3 "$HERE/fixdupvars.py" "$STUBS" "$WORK/files.txt" "$WORK/classes"
python3 "$HERE/name_leftovers.py" "$WORK/src"
python3 "$HERE/autocast.py" "$STUBS" "$WORK/files.txt" "$WORK/classes"
# 4. Widen byte/short locals the decompiler invented (they wrap and hang loops), checked against mapped.jar bytecode.
python3 "$HERE/widen_locals.py" "$STUBS" "$WORK/files.txt" "$WORK/classes" "$WORK/mapped.jar"

rm -rf "$ROOT/src/taipt-emulator/java" && mkdir -p "$ROOT/src/taipt-emulator/java"
cp -R "$WORK/src/." "$ROOT/src/taipt-emulator/java/"
# Hand edits kept as a patch (security fixes, TaiPT.DEV labels); PATCHES=0 skips it (tools/decompile/save_patches.sh).
if [ "${PATCHES:-1}" = 1 ]; then git -C "$ROOT" apply tools/decompile/patches/emulator.patch; fi
echo "regenerated $ROOT/src/taipt-emulator/java"
