#!/bin/zsh
# runbench.sh WORK HOME STEP BLOCK: runs the Driver on WORK/driver/STEP.txt with the jars in WORK/libs, logging to
# WORK/STEP.log, restarting it until it reaches the game (a farm trace appears). BLOCK is the account block of
# docs/account.md (0-based). The cred file and HOME are deleted afterwards. Run under `caffeinate -i`.
W=$1; H=$2; ST=$3; B=$4
REPO=${0:A:h:h:h}
cd $REPO
# one run per work folder: two drivers on one account log each other out
[ -f $W/$H/.microemulator/manager/profiles.properties ] || { echo "no mod groups in $W/$H: run mkbench.py first"; exit 1; }
mkdir $W/.lock 2>/dev/null || { echo "already running in $W (remove $W/.lock if not)"; exit 1; }
trap 'rm -rf $W/.lock' EXIT
mkdir -p $W/driver
cp tools/bench/Driver.java $W/driver/ && (cd $W/driver && javac -nowarn -cp $W/libs/manager.jar:$W/libs/emulator.jar Driver.java) || exit 1
for i in $(seq 1 60); do
  rm -rf $W/$H/.microemulator/manager/accounts $W/$H/.microemulator/manager/accounts.properties
  (umask 077; python3 -c "
import sys
blocks=[b for b in open('docs/account.md').read().split('\n\n') if b.strip()]
d=dict((k.strip(),v.strip()) for k,v in (l.split(':',1) for l in blocks[int(sys.argv[2])].splitlines() if ':' in l))
open(sys.argv[1],'w').write(d['username']+'\n'+d['password']+'\n')" $W/cred $B)
  (cd $W/driver; java -Dnro.farmtrace=true -Dnro.combattrace=true -Dnro.nettrace=true -Dnro.bench=true -Duser.home=$W/$H -cp .:$W/libs/manager.jar:$W/libs/emulator.jar Driver $ST.txt $W/shots-$ST $W/libs/game.jar > $W/$ST.log 2>&1; echo exit=$? >> $W/$ST.log)
  rm -f $W/cred
  if /usr/bin/grep -q ftrace $W/$ST.log; then rm -rf $W/$H $W/shots-$ST; echo "done after $i starts"; exit 0; fi
  cp $W/$ST.log $W/$ST-try$i.log
  # the Driver met a dialog it must not answer (a spending confirmation...): fix the group file, do not retry
  if /usr/bin/grep -q '^\[driver\] FAIL' $W/$ST.log; then echo "driver stopped, see $ST-try$i.log"; break; fi
  # in game but no farm trace: the driver itself failed (not a busy server); another login would not help
  if /usr/bin/grep -q 'vào game' $W/$ST.log; then echo "driver failed in game, see $ST-try$i.log"; break; fi
  sleep 30
done
rm -rf $W/$H $W/shots-$ST
echo "gave up"
