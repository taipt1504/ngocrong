#!/usr/bin/env bash
# Offline bench of the Control Manager (docs/design/control-manager.md 1.4). Runs manager.jar against the stub game
# (build/libs/perfstub.jar: no real game, no socket to any server) in a new throw-away home per run, with fake
# accounts "TK 1".."TK N" written by perf.PerfRun, then deletes the home. Prints the probe tables and appends them to
# $OUT (default build/perf/bench-<date>.txt).
#
#   tools/perf/run.sh                 1, 4 and 10 slots, stub API 2
#   SLOTS="4" API=1 tools/perf/run.sh 4 slots, stub behaving like a game.jar before API 2
#   MANAGER=/tmp/old/manager.jar tools/perf/run.sh   another manager build (before/after)
#   JAVA=~/.sdkman/candidates/java/8.0.472-amzn/bin/java tools/perf/run.sh
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
cd "$ROOT"
JAVA="${JAVA:-java}"
SLOTS="${SLOTS:-1 4 10}"
API="${API:-2}"
JAR="${STUB:-build/libs/perfstub.jar}"
MANAGER="${MANAGER:-build/libs/manager.jar}"
LIMIT="${LIMIT:-600}"
mkdir -p build/perf
OUT="${OUT:-$ROOT/build/perf/bench-$(date +%Y%m%d-%H%M%S).txt}"

if [ "${BUILD:-1}" = 1 ]; then
  ./gradlew -q :manager:jar :perfstub:jar
fi

for n in $SLOTS; do
  HOME_TMP="$(mktemp -d "${TMPDIR:-/tmp}/nro-perf.XXXXXX")"
  echo "== $n slot(s), api $API, home $HOME_TMP"
  "$JAVA" -Duser.home="$HOME_TMP" -Dnro.perf=true -Dnro.perf.run="$n" -Dnro.perf.api="$API" \
    -Dnro.perf.out="$OUT" ${PERF_OPTS:-} -jar "$MANAGER" "$ROOT/$JAR" > "$HOME_TMP.log" 2>&1 &
  pid=$!
  ( sleep "$LIMIT"; kill "$pid" 2>/dev/null ) &
  watchdog=$!
  wait "$pid" || echo "run exited with $?"
  kill "$watchdog" 2>/dev/null || true
  grep -E '^\[perf\] (edt.slow|startup)' "$HOME_TMP.log" | head -20 || true
  rm -rf "$HOME_TMP" "$HOME_TMP.log"
done
echo "results: $OUT"
cat "$OUT"
