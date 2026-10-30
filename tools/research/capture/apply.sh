#!/usr/bin/env bash
# Build a capture copy of the game: message log (decrypted, login payloads redacted), screenshots and scripted input.
# Never apply this to the repo's own src/: it works on a separate git worktree.
#
#   tools/research/capture/apply.sh <worktree> <capture-dir>
#   printf '%s\n%s\n' "$USER_NAME" "$PASSWORD" > <capture-dir>/cred && chmod 600 <capture-dir>/cred   # only for "login"
#   java -Duser.home=<capture-dir>/home -jar build/libs/emulator.jar <worktree>/build/libs/game.jar
#
# Commands: append one line to <capture-dir>/cmd.txt (send.sh waits until the game has read it):
#   servers | state | shot <name> | key <code> | tap <x> <y> | login <server index>
# Log: <capture-dir>/msgs.tsv = time ms, C>S|S>C|NOTE, session, cmd, sub (-28/-29/-30), length, hex.
set -euo pipefail
WT="$(cd "$1" && pwd)"; CAP="$(mkdir -p "$2" && cd "$2" && pwd)"
HERE="$(cd "$(dirname "$0")" && pwd)"
N="$WT/src/dragonboy252/java/nro"
sed "s|@CAP_DIR@|$CAP|" "$HERE/Trace.java" > "$N/Trace.java"
python3 - "$N" <<'EOF'
import sys
n = sys.argv[1]
def sub(f, pairs):
    p = f'{n}/{f}'; s = open(p).read()
    for a, b in pairs:
        assert s.count(a) == 1, (f, a)
        s = s.replace(a, b)
    open(p, 'w').write(s)
sub('MessageCollector.java', [
    ('               message = new Message(b0, abyte1);', '               Trace.log("S>C", this.session, b0, abyte1);\n               message = new Message(b0, abyte1);'),
    ('               message = new Message(b0, abyte);', '               Trace.log("S>C", this.session, b0, abyte);\n               message = new Message(b0, abyte);')])
sub('Session_ME.java', [('      byte[] abyte = msg.getData();\n', '      byte[] abyte = msg.getData();\n      Trace.log("C>S", this, msg.command, abyte);\n')])
sub('GameCanvas.java', [('      this.g.cachedTextures = gx;\n', '      Trace.onPaint(this);\n      this.g.cachedTextures = gx;\n'),
                        ('   public final void update() {\n', '   public final void update() {\n      Trace.tick(this);\n')])
# the stock client prints the password to stdout
sub('Service.java', [('Res.outz("Login " + username + " " + pass + " " + version);', 'Res.outz("Login <redacted>");')])
sub('LoginScr.java', [('Res.outz("user = " + s + " pass= " + s1);', 'Res.outz("user = <redacted>");')])
EOF
cat > "$CAP/send.sh" <<'EOF'
#!/bin/bash
# usage: send.sh "<command>" [seconds to wait afterwards]
C=$(dirname "$0")
for i in $(seq 1 100); do [ -e "$C/cmd.txt" ] || break; sleep 0.2; done
echo "$1" > "$C/cmd.txt"
for i in $(seq 1 100); do [ -e "$C/cmd.txt" ] || break; sleep 0.2; done
sleep "${2:-1}"
EOF
chmod +x "$CAP/send.sh"
(cd "$WT" && ./gradlew -q :game:build)
echo "capture build: $WT/build/libs/game.jar, log dir: $CAP"
