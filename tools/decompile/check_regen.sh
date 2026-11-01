#!/usr/bin/env bash
# Regen-diff check (docs/design/client-ui.md 4.6): regenerate both source trees from the original jars, with
# apply_hooks.py and the patches, in a temporary worktree at HEAD, and compare with the committed trees. Prints
# nothing but "regen reproduces HEAD" when they are identical; otherwise lists the files that differ and fails.
# Never touches the working tree. Run before a release and after save_patches.sh.
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
SRC="src/dragonboy252/java src/taipt-emulator/java"
TMP="$(mktemp -d)"
TREE="$TMP/tree"
cleanup() {
  git -C "$ROOT" worktree remove --force "$TREE" >/dev/null 2>&1 || true
  rm -rf "$TMP"
}
trap cleanup EXIT

git -C "$ROOT" worktree add --detach -q "$TREE" HEAD
PATCHES=1 WORK="$TMP/game" bash "$TREE/tools/decompile/regen_dragonboy.sh" > "$TMP/game.log"
PATCHES=1 WORK="$TMP/emulator" bash "$TREE/tools/decompile/regen_emulator.sh" > "$TMP/emulator.log"
DIFF="$(git -C "$TREE" status --porcelain -- $SRC)"
if [ -n "$DIFF" ]; then
  echo "regen differs from HEAD:" >&2
  echo "$DIFF" >&2
  git -C "$TREE" diff --stat -- $SRC >&2 || true
  exit 1
fi
echo "regen reproduces HEAD"
