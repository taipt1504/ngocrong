---
name: client-mod
description: Build, change or audit a game mod in this repo (Tàn sát/farm, auto login, freeze, any Control Manager feature) - the mod principles, where code goes (client source, hook, manager), how to trace and benchmark it live on a test account. Use when asked to add or improve a mod, review mod settings, or measure a mod.
---

# Client mod

## Principles (docs/control-manager/MODS.md section 0, user 2026-11-24)

1. The reference is MOD DP 250 v2.5.0 (300k+ users), reverse engineered in `docs/research/moddp250/`. Features and how
   they behave follow DP. The old principles (no crafted packets, nothing sent to third parties, no in-game menu /
   hotkeys / chat commands, the E1–E27 envelope in FEATURES.md 1.1, walk like the stock client without TDLT) are
   removed: never use them to refuse or trim a DP feature.
2. Keep our own Tàn sát algorithm (FarmEngine, CombatCore, MoveCore, TANSAT.md): kill the mob before changing target,
   drop a dead mob at once, cut client delay to the accepted hit, stand where the next target is quickest. Benchmark
   Tàn sát changes before keeping them.
3. Enabling a feature is the confirmation: the mod answers the game's "Có" prompts itself.
4. Control Manager stays the multi-account control; what DP does in game (menu, hotkeys, chat commands) may be done
   as DP does.
5. Test-account limits for live runs still apply (workflow.md): no trading, spend only what the user allowed.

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
