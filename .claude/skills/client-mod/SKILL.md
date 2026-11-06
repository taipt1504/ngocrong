---
name: client-mod
description: Build, change or audit a game mod in this repo (Tàn sát/farm, auto login, freeze, any Control Manager feature) - the mod principles, where code goes (client source, hook, manager), how to trace and benchmark it live on a test account. Use when asked to add or improve a mod, review mod settings, or measure a mod.
---

# Client mod

## Principles (docs/control-manager/MODS.md section 0)

Modding a game means changing and optimizing the client's algorithms and implementation so the player gets more done
with fewer actions and progresses faster.

1. Changing the client game source (`src/dragonboy252/java/nro`) is allowed and preferred when it changes a game
   default for the better. Never: crafted packets the stock client never sends, sending data to third parties,
   breaking the user's account limits (no trading, selling, dropping, gem or gold spending unless asked).
2. Settings are only player choices. Strategies that make the mod best (speed, timing, positioning) are built in.
3. Detect the situation instead of asking (e.g. TDLT active → teleport and quick attacks; none → walk and fire like the
   stock client).
4. One job, one setting.
5. Measure the player's outcome (Tàn sát: kills and tiềm năng per minute, share of respawns hit) with interleaved
   live benchmarks before keeping a change.
6. No in-game mod menu, hotkeys or chat commands: every feature is a manager key (`ModCatalog` + hook `ModControl`) or
   a manager action (`act`, `nro.hook.control.Actions`). When a hook engine replaces an old mod feature, delete the
   old class, its fields and its manager key instead of keeping both.
7. Tàn sát core (user, 2026-10-26): kill the mob before changing target (never "touch once and move on"); cut every
   client delay between deciding a hit and the server accepting the attack packet; drop a dead mob at once (no
   attack packet at it); stand where the next target is quickest to reach.

## Workflow (docs/control-manager/workflow.md, mandatory)

DoD sentence first; reuse before writing (SkillBook/SkillPick for skills, Body/GoBackTask.tripAllowed for the body,
Travel/MoveCore/ZoneCore, ItemCore, Values); decisions as pure functions with unit tests; CatalogIntegrationTest
must stay green; one E2E scenario per card in tools/bench/e2e/scenarios (python3 -I tools/bench/e2e/e2e.py ...);
patches regenerated after client edits (check_regen.sh); release only on the user's yes.

## Where code goes

| Layer | Path | Notes |
|---|---|---|
| Client game | `src/dragonboy252/java/nro` | decompiled J2ME; network `net/` (Session_ME, Controller, Service), mobs `model/Mob.java`, screens `screen/` |
| In-game hook | `src/dragonboy252/manager/nro/hook` | class version 49, no lambdas, Vector/Hashtable; keys via `ModControl` |
| Manager | `src/manager/java` | Java 8; settings catalog `mod/ModCatalog.java` must list the same keys as the hook |
| Emulator | `src/taipt-emulator/java` | MIDP runtime (sockets, proxy) |

Build `./gradlew -q build`, test `./gradlew -q test`.

## Live benchmark (tools/bench)

1. Copy `build/libs/*.jar` to `WORK/libs` (WORK = scratch folder).
2. `python3 tools/bench/mkbench.py WORK homeN stepN "Vũ trụ 15" --group A farm=1,tdlt=1,tg=100 --group B ... --order goto=94 A:150 B:150 B:150 A:150`
3. `caffeinate -i tools/bench/runbench.sh WORK homeN stepN 2` (account block 2 of `docs/account.md`; retries login
   until in game; deletes cred and home after). Run in the background; never print account data.
4. Analyse `WORK/stepN.log` (`-Dnro.farmtrace=true` traces: LIVE, DIE, HP, FIRE, SENT, EXP, TELE, STATE, NOPICK):
   - `segrace.py LOG`: per segment respawns hit (exp booked to the mob), fired, why not fired;
   - `seg.py LOG`: tiềm năng per minute per arm; `verify.py LOG`: hit share, ceiling, cast and round trip;
   - `budget.py LOG...`, `simtag.py H LEAD LOG...`: latency budget and scheduling simulation on real traces.
5. Interleave arms in the same zone; one pair proves nothing (zones swing 20-60 points within minutes). Write results
   to `docs/control-manager/research/farm-strategy.md`.

Rules: test accounts only, safe group values (see mkbench), fresh home per run, keep the Mac awake (`caffeinate -i`,
lid open), no push without the user.
