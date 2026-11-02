# Movement & location: best-practice specs (F01, F02, F04, F06, F08, F10, F11, F12, F59, move types, F03)

Status: research for the Control Manager (`docs/control-manager/MODS.md` §2.9, §5). Read-only study, nothing implemented.

Paths are relative to `src/dragonboy252/java/nro/` unless prefixed. Builds on `docs/control-manager/research/f01-f22.md` (F01–F12), `f48-f73-infra.md` (F59), `docs/research/gameplay.md` §4.4–4.7, §9.8–9.9, `external.md` §2, `proposals.md` §0, and `TANSAT.md` (reused, not redone).

Tags:
- **[client]**: read in source.
- **[priv]**: private-server source on GitHub. It may differ from the official server.
- **[guess]**: inference, not verified.

## 0. Shared facts and shared components

### 0.1 Evidence caveat: there is no stock binary in the repo

- `docs/source/Dragonboy250 v3.5.jar` is **the mod, not the stock client**. Its `ReadMe.txt` is the mod's command help (`xmap`, `gb`, `td`, `sz`, `kvt`, ...). Its frame loop (`nro/bs.run`) sleeps on a static `E.N`, which is the mod's `gameSpeedDelay`.
  - `proposals.md` §5.1 calls this jar "jar gốc". That is wrong and should be corrected.
- So every "stock client" statement below means **game code inside the modded build**: `GameScr`, `Char`, `Service`, `Controller`, `Panel`, `Waypoint`. That code is assumed unmodified where no `TaiptMod` call is involved.
- The stock frame period is unknown. The 40 ms baseline is the mod default (`TaiptMod.java:10`) **[guess: equals stock]**.

### 0.2 Stock movement primitives (what the game itself sends)

| Primitive | Stock trigger | Packets, cadence | Evidence |
|---|---|---|---|
| Walk/run/fly to a point | Player taps the map or a waypoint popup. Sets `Char.currentMovePoint`; `Char.update` moves `cspeed` px per frame, jumps or flies over steps (`statusMe` 10, `cvy=-5`), and stops at walls. | `charMove` (-7) **only on events**: moved ≥70 px (`Char.java:4123-4127`), fly threshold 96/24, stop, end of MovePoint (`:4135-4149`). At cspeed 4 and 40 ms that is about 100 px/s and ~1 packet per 0.7 s. | [client] `Char.java:4134-4240`, `gameplay.md` §9.8 |
| Change map via edge waypoint | Walking into the waypoint rectangle (`Char.isInWaypoint`). | `charMove` + `requestChangeMap` (no payload). Sets `ischangingMap`. | [client] `Char.java:1658-1670, 4106-4120`. [priv] the server picks the waypoint from the last **reported location** (`ChangeMapService.changeMapWaypoint`, ahwuoc/GameNro `src_java/services/func/ChangeMapService.java:503-560`). |
| "Enter" waypoint (door) | Tap the popup. Walks to the centre (`endMovePointCommand`), then `charMove` + `requestChangeMap`, or `getMapOffline` for a home door. | Same as above. | [client] `Waypoint.java:26-49` |
| Waypoint popup tap | `PopUp.doClick` sets `timeDelay=10`. 10 frames later it runs `Waypoint.perform(1|2)`: a MovePoint to the centre. | none until arrival | [client] `PopUp.java:50-53, 265-267`, `Waypoint.java:12-25` |
| Capsule flight | HUD button: uses 194 first, then 193 (`useItem(0,1,bagIndex,-1)`, **index form**). Server sends `MAP_TRASPORT -91` with a list. Player picks a row; the panel closes and sends `requestMapSelect(i)`. | 1 `USE_ITEM` + 1 `MAP_TRASPORT` select | [client] `GameScr.java:2854-2891`, `Controller.java:2542-2555`, `Panel.java:5100-5110` |
| NPC transport | Tap the NPC. Walks until `|dx|<60` (snaps `cy` to within 40). Then `charMove` + `openMenu(npcId)` and `tMenuDelay=50` frames. Server answers `OPEN_UI_CONFIRM` (text + options) → `GameScr.createMenu`. Player picks an option → `confirmMenu(npcId, idx)`. | 1 `charMove`, 1 `OPEN_UI_MENU`, 1 `OPEN_UI_CONFIRM` per menu level, then a human pause | [client] `GameScr.java:4287-4314`, `Controller.java:4680-4720`, `Service.java:130-138, 1111-1117` |
| Change zone | Zone panel: `openUIZone` (29) → list (`zones/numPlayer/maxPlayer`) → pick → panel close sends `requestChangeZone(z)` (21) once. Only if `cHP>0 && statusMe!=14`. | 1 × 29, 1 × 21 | [client] `Panel.java:5103-5108`, `gameplay.md` §4.4 |
| Auto zone dodge | Hit by a player while `isAutoPlay && canAutoPlay` → `requestChangeZone(-1)` once; then `isAutoPlaySuspended`. | 1 × 21 (-1 = server picks) | [client] `Controller.java:3316-3321` |
| Autoplay teleport (TDLT) | Every 20 frames, if `isAutoPlay && canAutoPlay && !isAutoPlaySuspended`, status not 14/5, not charging, **and `mobFocus==null`**: set `cx,cy = mob.x, mob.y` of the **first** live mob, then send one `charMove`. | **1** `charMove` per new target | [client] `GameScr.java:4652-4700`. `-116 AUTOPLAY` sets `canAutoPlay` (`Controller2.java:403-404`). |
| Teleport skill (Dịch chuyển tức thời, skill ids 128–134 effect) | Server-driven. The client sets `cx,cy` to the focus and `telePortSkill=true`, which blocks `charMove`. | none from the client (server moves you) | [client] `Char.java:1530-1547`, `Service.java:746-753` |
| Friend teleport ("Dịch chuyển tới") | Friend list menu → `gotoPlayer(charId)` = cmd 18 `REQUEST_PLAYERS`, int. Server decides, can be cross-map. | 1 × 18 | [client] `Panel.java:5319-5320, 8317`, `Service.java:1337-1345`. Server conditions unknown **[guess: Yardrat set/skill]** (`external.md:291`). |
| Death | Death dialog: "Về nhà" `ME_BACK` (-15) or revive with gems `ME_LIVE` (-16). | 1 packet | [client] `Service.java:833-843, 1819-1829` |
| CHECK_MOVE | After every 100 sent `charMove`, sends `checkMMove(seconds elapsed)` (-78). | 1 per 100 moves | [client] `GameScr.java:4855-4864`, `Service.java:775` |

**Not movement:** Bông tai 454/921 is Porata fusion (mod keys `c`/`b` just share a hotkey block, `GameScr.java:3110-3140`). It has no role here. Items 193 "Gói 10 viên Capsule / Tàu Vận Chuyển" and 194 "Viên Capsule đặc biệt / dùng không giới hạn số lần" (`docs/research/data/items.tsv:195-196`, client data).

### 0.3 Server facts that shape cadence [priv]

- **Zone change cooldown 5–10 s.** Early requests get "Chưa thể chuyển khu vực lúc này vui lòng chờ N giây nữa"; full zones get "Khu vực này đã đầy". Sources:
  - ahwuoc/GameNro `ChangeMapService.java:193-235` (5 s, full check `numPlayers >= maxPlayer`);
  - DucHuy-Nro/xinnguoi `src/nro/models/map/service/ChangeMapService.java` (10 s);
  - duanngohuu/NRO `src/server/Service.java` (10 s);
  - thekids1002/NroServer `src/main/java/nro/main/Controller.java` (`tSwapZone`).
  - The zone change also fails on offline, phó bản and Mabu maps.
  - The mod **hides** messages starting with "Chưa thể chuyển" (`InfoMe.java:59`). That is circumstantial evidence that its retry spam hits this cooldown.
- **Capsule** (ahwuoc/GameNro):
  - 193 is consumed per use, even if the list is cancelled; 194 is never consumed (`UseItem.java:470-476`).
  - The list is a fixed hub set: "Về chỗ cũ" (row 0, when set), home 21+gender, 47, 45, 0, 7, 14, 5, 20, 13, 24+gender, 27, 19, 79, 84, 154 (`MapService.getMapCapsule:388-413`). The home row is labelled "Về nhà", not the map name (`ChangeMapService.java:83-90`).
  - Selecting a zone with >25 players, or Doanh trại/Mabu/Hủy diệt, gets "Hiện tại không thể vào được khu!" (`UseItem.choseMapCapsule:2262-2287`).
- **Movement:** private servers trust client coordinates, with no speed check. Only Ngọc rồng sao đen drops steps >500 px (`external.md` §2.1). The official server is unknown; `CHECK_MOVE` is the only client-side speed signal (`external.md:249`).
- **Waypoint map change** is validated against the last reported location ([priv] `changeMapWaypoint`). Otherwise the reply is "Bạn chưa thể đến khu vực này".

### 0.4 Mechanics predicates (shared, evaluated by the hook)

Fields the hook needs (new where noted):

| Field | Source |
|---|---|
| `serverSpeed` (**new**) | Copy of `Char.myCharz().cspeed` at `Controller.java:4008` (ME_LOAD_POINT). Needs a one-line capture there, because `AutoThread.java:28` overwrites `cspeed` every 100 ms. |
| `charSpeed` | `TaiptMod.charSpeed` |
| `frameMs` | `TaiptMod.gameSpeedDelay` |
| `tdlt` | `GameScr.canAutoPlay && !GameScr.isAutoPlaySuspended` |
| `lastZoneReqMs` (**new**) | set by ZoneKeeper (0.6) |

Predicates:

- **P_SPEED** (in mechanics): `charSpeed <= serverSpeed && frameMs >= 40`.
  - Effective px/s = `charSpeed × 1000 / frameMs`. Stock ≈ `serverSpeed × 25`.
  - F06 and F59 both feed this. Slower than stock is always in mechanics (it looks like a slow device).
- **P_TELE_MOB** (in mechanics) — all must hold:
  - `tdlt`;
  - target is a mob with `status ∉ {0,1}`, `hp>0`, `!isMobMe`;
  - destination = `(mob.x, mob.y)`;
  - exactly **one** `charMove`;
  - at most one teleport per new target, and ≥ 20 frames since the last teleport;
  - `statusMe ∉ {5,14}`.
  - Stock also requires `isAutoPlay`. Tàn sát v2 keeps `canAutoPlay` but forces `isAutoPlay=false` (`TANSAT.md` §6), so the hook tests `canAutoPlay` only. This matches the TANSAT reading. Server behaviour is unknown.
  - **Teleport to a waypoint, NPC, item, char or arbitrary point is outside mechanics, even with TDLT.** No stock path does it.
- **P_ZONE** (in mechanics) — all must hold:
  - one `ZONE_CHANGE` preceded by `OPEN_UI_ZONE` in the last 30 s;
  - ≥ 10 s since the previous `ZONE_CHANGE` (covers the 5–10 s [priv] cooldown);
  - target not full in the last list;
  - `cHP>0 && statusMe!=14`.
  - Repeated sends inside the cooldown are outside: no stock path retries.
- **P_WAYPOINT**: the map change is sent only after the char reached the waypoint rectangle by stock walking under P_SPEED. That is in mechanics.

**Correction to `MODS.md` §5:**
- The `speed` row says speed is in mechanics "khi TDLT hiệu lực". The evidence supports only `≤ serverSpeed` (`TANSAT.md` §4 table).
- The `move` row ("dịch chuyển trong cơ chế khi TDLT hiệu lực") should read "dịch chuyển **tới quái** trong cơ chế khi TDLT hiệu lực".

### 0.5 MoveExec: one executor for every move type

The mod has three move types, chosen per feature: `xmapMoveType`, `tanSatMoveType`, `autoPickMoveType`, `kaiokenMoveType` (`XmapStep.java:110-121`, `AutoTanSat.java:344-370`, `AutoPick.java:89-110`, `AutoKaioken.java:37-42`).

| Type | Mod implementation | Defects |
|---|---|---|
| 0 walk | `currentMovePoint = new MovePoint(x,y)`, or the waypoint popup `doClick(1)` | Stock-identical. Speed = `cspeed` (so F06 decides). Xmap re-clicks every `xmapDelay` (harmless). |
| 1 teleport | `TaiptMod.teleportTo`: **3 `charMove`** (y, y+1, y) in one frame (`TaiptMod.java:974-984`) | 3× the packets of stock. Any distance. Used for waypoints, NPCs, items, chars (`AutoSellItems.java:42`, `AutoTDLT.java:24`, `LockPlayer.java:63,151`, `ModInfoOverlay.java:114`). The y+1 jitter has no stock analogue **[guess: forces a server position refresh]**. |
| 2 A* | `PathFinder.findPath` + `AutoMove.update` moves **48 px every 150 ms** and sends a `charMove` each step (`AutoMove.java:34-53`) | ≈320 px/s (3.2× stock at cspeed 4) and ≈6.7 packets/s. 100 moves in 15 s; CHECK_MOVE reports 15 s where stock walking reports ~70 s. Free-space 8-neighbour grid ignores gravity. No closed set; 1500-iteration cap fails on big maps (`PathFinder.java:78-170`). |

Wall-climb F07 (`TaiptMod.java:869-889`) runs whenever `XMap.isRunning`, `AutoTanSat.isEnabled` or `kok`, and `!AutoMove.isMoving`. It snaps `cx,cy` vertically with one `charMove`, **even in walk mode**. That is an in-map teleport, outside mechanics.

**Design: `nro.MoveExec`** (manager dir, game thread). It has three modes.

1. **WALK** (default; in mechanics under P_SPEED):
   - Set `Char.currentMovePoint`, or for waypoints call `waypoint.popup.doClick(1)`, exactly as a tap.
   - The stock `Char.update` moves and emits `charMove`.
2. **PATH** (in mechanics under P_SPEED):
   - A* plans only. Replace `PathFinder` with a closed-set A* on the 24 px grid, cost = walk time. Ground run costs 1 per tile; jump/fly up costs more **[guess: weights tuned by test]**.
   - Execute each corner point as a MovePoint. The stock `MovePoint` follower already jumps, flies up and stops at walls (`Char.java:4150-4240`).
   - Advance when within 16 px of the corner (stock end test `:4135`).
   - No packets of its own.
3. **TELEPORT**: one `charMove` (not 3).
   - In mechanics only for mob targets under P_TELE_MOB. For any other target the hook flags `outside`.
   - Optional user cap: ≤ 500 px per jump (only known server threshold); longer jumps split across frames ≥ 20 frames apart.

Shared rules:
- **Stuck:** no progress > 8 px in 2 s → replan once → after 3 replans report `stuck` and stop.
- **Suppress F07** wall-climb whenever MoveExec owns movement. Add `&& !MoveExec.active` to `TaiptMod.java:869`, or set a flag the guard reads.
- **Single owner (move arbiter).** Priority: captcha/death pause > Goback > Xmap (manager command) > Tàn sát v2 / pick / Kaioken > kvt. Each feature requests MoveExec with its id; lower priority is refused while a higher one is active.
- **Snapshot:** `move.owner`, `move.mode`, `move.target`, `move.state` (`walking|waiting|stuck|done`), `move.pxps` (measured), `move.checkMoveSec` (last CHECK_MOVE value, read at `GameScr.java:4862`), `mech.move` (`in|out:<reason>`).

### 0.6 ZoneKeeper: one owner for every zone request

Today F08 (every 20 frames), F11 (every ~100 ms, `AutoThread.java:47-49`), GoBack (every 1 s, `GoBack.java:52-54`), AvoidBoss, BossZoneScanner and ts F16 all send `requestChangeZone` independently.

**Design: `nro.ZoneKeeper`**, with a target `(mapId, zoneId | "least crowded" | -1)` and a reason. Cycle:

1. If `TileMap.mapID != target.map`, wait. Xmap or Goback moves maps.
2. If ≥ 10 s since the last list: `openUIZone()` (stock panel order). Wait ≤ 3 s for `GameScr.zones`.
3. Choose the zone. Skip it if `numPlayer >= maxPlayer`. With no fixed target, pick the least crowded zone `pts==0`.
4. Send one `requestChangeZone(z)`. Record `lastZoneReqMs`.
5. Wait ≤ 8 s for MAP_INFO (`TileMap.zoneID` changes). **No zone change within 8 s is the main failure signal**: retry after ≥ 10 s.
   - Text refinement only **[guess: delivery path — `addInfo` or NPC tutorial popup]**: on "chờ N giây", retry at `N+1+rand(0..2)` s; on "đầy", re-list after 10 s.
6. Give up after 6 attempts or 120 s → `need:zone <z> unavailable`.

The ≥ 10 s spacing and list-before-change satisfy P_ZONE.

### 0.7 Patch points (regen safety)

New classes (MoveExec, ZoneKeeper, XmapRoute) live in `src/dragonboy252/manager/nro/`, which regen does not touch.

Edits to game or mod files are wiped by `tools/decompile/regen_dragonboy.sh`. That script re-runs only `tools/manager/apply_hooks.py` (`regen_dragonboy.sh:38`), which today inserts just `ManagerHook.tick()`. So each edit either goes into `apply_hooks.py` as an anchor-based insert, or uses a no-patch fallback.

| Need | Patch | Regen-safe fallback |
|---|---|---|
| `serverSpeed` | `Controller.java:4008`: after the `cspeed` read, add `ManagerHook.onServerSpeed(cspeed)` (anchor insert) | In the hook tick, treat `cspeed != TaiptMod.charSpeed` as a fresh server write and record it. **Racy**: AutoThread rewrites it about every 100 ms. Prefer the patch. |
| Suppress F07 wall-climb | `TaiptMod.java:869`: add `&& !MoveExec.active` | While MoveExec owns movement, set `AutoMove.isMoving = true` with an empty path. `TaiptMod.java:869` is the only other reader of `isMoving` (grep). `AutoMove.update` does nothing with empty `vMovePoints`, and `clearPath` runs only when `startPath` is non-empty (`AutoMove.java:30-34`). |
| Mod zone/position spammers (F08, F11, kvt, GoBack zone retry) | none | Keep their own flags off (`AutoJoinZone.isActive`, `AutoReconnect.isReturnZone`, `PetHelper.isLockPosition`, `GoBack.isEnabled`). ZoneKeeper and MoveExec do the work. |
| Rejection texts | a hook in `InfoMe.addInfo` before the `"Chưa thể chuyển"` filter (`InfoMe.java:59`) | Not needed: ZoneKeeper and Xmap use "no MAP_INFO / no map change before the timeout" as the main failure signal. Text only refines the retry delay. |
| CHECK_MOVE metric | none | Read `GameScr.tickMove` and `Service`'s start time each tick. |

## F01. Xmap (travel between maps)

**1. Game mechanics**
- The stock client has **no map graph**. A player walks waypoint by waypoint (taps the popup), uses NPC menus (Dr. Brief/Cargo/Cui stations 24–26, Ca Lích 38, Thượng Đế 19, Quy Lão 13, Jaco 63, ...), or uses a capsule. See 0.2 for exactly what each sends. All three are in mechanics when executed as stock does.
- Map gating by task is server-side. The mod mirrors it client-side (`XMap.java:379-386`).
- Capsule needs 193 (consumed) or 194.
- Cadence of a human: one waypoint hop per map. A hop is about map width / 100 px/s, roughly 5–20 s **[guess: map widths 700–2000 px]**, plus load time.

**2. Within-mechanics predicate**
- `in` iff `MoveExec.mode ∈ {WALK, PATH} && P_SPEED && every map change is P_WAYPOINT / stock NPC flow / stock capsule flow`.
- `out` if `xmapMoveType==1` (teleport to waypoint), if wall-climb fires, or if speed > server.

**3. Mod implementation and defects** (`XMap.java`, `XmapStep.java`)
- **Routing:**
  - Exhaustive DFS without memo, recomputed every step (`XMap.java:94, 300-353`).
  - Shortest by hop count, not time. Cold maps are excluded by task (`:344`).
  - The graph is hand data (`:42-82, 438-473`). Link 84 is injected per call (`:85-93`).
- **Unreachable target:** the info line is printed, but `isRunning` stays true and keeps the `TaiptMod.java:891` lock (ts/kok/pick) forever (`f01-f22.md` F01).
- **Teleport mode** (`goThroughWaypoint`, `XmapStep.java:144-173`): 3+3 `charMove`, then `requestChangeMap`. Outside mechanics.
- **A* mode:** see 0.5. It teleports through the waypoint at <60 px (`XmapStep.java:118-119`).
- **NPC hop** (`XmapStep.java:123-137`):
  - `openMenu` is sent from anywhere on the map; it never walks to the NPC.
  - `confirmMenu` follows in the same call and then every 500 ms, without waiting for `OPEN_UI_CONFIRM`.
  - It uses a hard-coded option index (it breaks when the server menu changes).
  - `menuIndex` is never reset by `XMap.finish()`, so the next trip starts mid-sequence.
  - It prints "Select menu" spam.
- **Capsule** (`XMap.java:98-130`):
  - Template-form `useItem(0,1,-1,id)`; the stock HUD uses the index form.
  - It keeps the last 193 (`quantity > 1`, so a single 193 is never used).
  - It hangs forever if `-91` never arrives (`:113` returns every step).
  - Matching is substring `indexOf(mapName)` against server labels, so it misses "Về nhà" and "Về chỗ cũ: …".
  - Only one capsule per trip (`usedCapsule` until finish). The capsule panel stays open if nothing matched.
- **Stop:** any info line containing "khu vực này" calls `XMap.finish()` (`InfoMe.java:60-62`). That is a blunt catch-all. It would also match "Khu vực này đã đầy" from zone changes, if that text is delivered via `addInfo`. [priv] sends it with `NpcService.createTutorial` **[guess: a popup, not addInfo]**.
- **Future special case:** when Ca Lích (NPC 38) is absent from 27/28/29, the mod shuttles between those maps (`XMap.java:398-414`). It can loop indefinitely.
- **Timing:** `xmapDelay` 1000 ms (`TaiptMod.java:11`) is measured in wall time but steps only when `!Char.ischangingMap` (`:139`). There is no post-load pause.

**4. Best-practice design**
- **Route planner** (`XmapRoute`, pure logic, unit-testable):
  - Dijkstra on the mod graph + capsule hub edges.
  - Edge costs:
    - waypoint hop = estimated walk time (distance from entry to waypoint / P_SPEED px/s; default 12 s when unknown) + load 3 s;
    - NPC hop = walk + 6 s;
    - capsule = 8 s + item cost (193 weight = configurable "spend capsule if it saves ≥ N s", default 60 s; 194 = free).
  - Compute once at start and on any unexpected map change.
  - Keep the task gating and cold-map rule.
- **Hop executor** (state machine, one step per frame, wall-clock):
  - `WALK_WP`: MoveExec WALK via `popup.doClick(1)` (stock tap), or PATH if the direct MovePoint stalls.
    - The stock client sends `charMove` + `requestChangeMap` itself on entering the rectangle (`Char.java:4106-4120`). For "enter" doors the `perform(2)` path does it.
    - The executor never sends `requestChangeMap` itself.
  - `WAIT_MAP`: `Char.ischangingMap` → next `TileMap.mapID`. Timeout 20 s, then retry the hop once, then replan without that edge.
    A wait of 20 s with no map loading and the character alive is cleared as `Menu.closeAll` does (`MapChange.guard`,
    called by `Travel.to`, the event hunter and Tàn sát every frame they drive the character).
  - `SETTLE`: after load, pause `rand(600..1500)` ms before the next action. A human reads the new screen; this replaces `xmapDelay` as a floor.
  - `NPC`:
    1. MoveExec WALK until `|dx|<60`, like stock.
    2. Send `charMove` + `openMenu(npcTemplateId)`.
    3. Wait ≤ 5 s for the menu (`OPEN_UI_CONFIRM`/`createMenu`).
    4. Pick the option by **label text** (table: destination map → label substring, e.g. "Trái Đất"/"Namếc"/"Xayda", "Siêu thị", "tương lai"). Fall back to the old index.
       - **[guess]** The labels come from the server and appear nowhere in the repo.
       - On the first runs, log the `OPEN_UI_CONFIRM` options next to the mod's hard-coded index, then fill the table from that log.
    5. Wait `rand(400..900)` ms, then `confirmMenu`. Repeat for nested menus.
    6. No menu or no matching label → retry once after 3 s → mark the edge failed.
    7. Honour `tMenuDelay` (50 frames) between opens.
  - `CAPSULE`:
    1. Use the index form `useItem(0,1,bagIndex,-1)`, 194 first, 193 only if the user allows.
    2. Wait ≤ 5 s for `GameCanvas.panel.mapNames`.
    3. Choose the row whose label equals `TileMap.mapNames[m]` (exact, trimmed) for the furthest `m` on the route. Map "Về nhà" ↔ home `21+gender`.
    4. Send `requestMapSelect(i)` after `rand(500..1200)` ms, as the stock panel close does (`Panel.java:5109`).
    5. No row fits → close the panel, mark the capsule edge unusable for this trip, replan.
    6. `-91` never arrives → time out and replan (193 may already be spent: count it in `spend.capsule193`).
  - **Error texts:** "Bạn chưa thể đến khu vực này", "Không thể thực hiện" or "Hiện tại không thể vào được khu" → mark the edge failed and replan. Do not rely on the "khu vực này" substring.
- **Zone on arrival:** optional `zone` param handed to ZoneKeeper.
- **Interactions:**
  - Goback pauses while a manager Xmap runs. The manager either updates the Goback anchor to the destination or restores Goback after arrival (option, default: anchor = destination).
  - Tàn sát/pick/kok stay locked during travel (existing `TaiptMod.java:891` lock, now always released by `finish`).
  - AutoSellItems/AutoTDLT trips go through the same API.
- **Death mid-trip:** pause. If Goback is on, Goback handles it; else wait for revive, then replan.
- **Captcha (-85):** pause all.
- **Manager shows:** target, route (map names), hop i/n, current state, ETA, mode, `mech`, last error, capsules spent.

**5. Data and hook**
- Snapshot: `xmap.state` (`idle|walk|npc|capsule|wait|done|fail:<why>`), `xmap.target`, `xmap.route` (ids), `xmap.hop`, `xmap.eta`, `spend.capsule193`.
- Commands: `{"xmap", mapId, [zone], [mode], [capsule:none|194|any]}`, `{"xmap","stop"}`.
- Get/set on the existing statics stays possible (`XMap.start/finish`), but the manager uses the new executor. Keep the mod graph as data plus a label table for NPC options.

**6. Value / effort:** high (needed by Goback, TDLT refill, selling, boss calls, quests). **L**: planner, executor, NPC label table, tests.

## F02. Go left / centre / right

**1. Mechanics:** a stock player walks to the edge waypoint (tap popup). The packets are those of 0.2: walk, then the client's own `charMove` + `requestChangeMap`.

**2. Predicate:** `in` iff executed as WALK/PATH under P_SPEED. The mod's version is always `out`.

**3. Mod:** `XmapStep.changeMapByDir` (`XmapStep.java:26-56`):
- 3-packet teleport to the waypoint (or a guessed x=60/pxw-60) **plus** a blind `requestChangeMap`/`getMapOffline`. The offline branch is keyed on maps 0/7/14, which is wrong for door type.
- No wait, no check. A guessed x outside any waypoint gives "Bạn chưa thể đến khu vực này" [priv].
- Only hotkeys j/k/l and actions 1000–1002; no chat.

**4. Design:**
- One-hop Xmap: choose the waypoint by side (`maxX<60`, `minX>pxw-60`, otherwise centre). Run the F01 hop executor with `WALK_WP`.
- No waypoint on that side → `fail:no waypoint`.

**5. Hook:** command `{"go","left|center|right"}`; reuse `xmap.*` snapshot.

**6. Value / effort:** low–medium. **S** once F01 exists.

## F03. Teleport to target (`g`), mechanics only

- **Stock analogues:**
  1. TDLT autoplay teleport to a live mob (P_TELE_MOB, `GameScr.java:4691-4700`), 1 `charMove`.
  2. Teleport skill (Yardrat-type, sp 128–134): server-moved, the client sends no move (`Char.java:1530-1547`).
  3. Friend "Dịch chuyển tới" → cmd 18 `REQUEST_PLAYERS` (`Panel.java:5320`). Server-validated and cross-map **[guess: needs Yardrat skill/set]**.
- **Mod `g`** (`TaiptMod.java:272-297`): 3-packet teleport to each non-null focus (npc x-only, char, mob, item).
  - In mechanics only when the focus is a live mob and P_TELE_MOB holds, and only if it sent one packet. As implemented (3 packets, any target) it is always `out`.
- **Manager:** stays excluded (needs a pointed target, `MODS.md` §5).
- **Possible later stock-legal relative:** "go to own account" via the friend teleport between the manager's accounts. Server-side conditions must be confirmed first.

## F04. SmartMove A* (`sm x y`)

**1. Mechanics:** stock tap-to-move = one MovePoint; the client follows terrain itself (jump, fly up, stop at walls, `Char.java:4150-4240`). Multi-segment paths are simply several taps.

**2. Predicate:** `in` iff MoveExec PATH (MovePoint segments) && P_SPEED. The mod's 48 px/150 ms stepper is `out`: speed ≈ 320 px/s and the packet rate is ~6.7/s.

**3. Mod:** `AutoMove.moveTo/update` (`AutoMove.java:27-108`) and `PathFinder` (0.5).
- On failure it sets a single MovePoint and prints an error. Callers spam it, because `moveTo` re-plans when the target changes (ts/pick/kok).
- `AutoMove.moveToWaypoint` (`:11-25`) feeds Xmap A*.

**4. Design:**
- MoveExec PATH. Planner = closed-set A* with a binary heap; nodes = standable or flyable tiles; cost = time.
- Smooth with line-of-sight (keep the existing idea).
- Re-plan only when the target moves > 48 px or on stuck.
- Arrival tolerance 16 px.
- Params: none for the user beyond the target. Internal: stuck 2 s, replans 3.

**5. Hook:** command `{"moveto", x, y}` (current map only); snapshot `move.*`.

**6. Value / effort:** medium (the base of everything else). **M**.

## F06. Run speed (`sN`)

**1. Mechanics:**
- The server sends `cspeed` in ME_LOAD_POINT (`Controller.java:4008`) and `PLAYER_SPEED` 8 for others (`:1607`). The stock value is 4 (`Char.java:110`, `proposals.md` 0.2) **[guess: some items or forms raise it server-side]**.
- Movement per frame = `cspeed`, so px/s also scales with the frame period (F59).

**2. Predicate:** P_SPEED (`charSpeed <= serverSpeed && frameMs >= 40`). TDLT does **not** make higher speed legal: the stock autoplay teleports, it does not run faster.

**3. Mod:**
- Default 8 (`TaiptMod.java:9`). Forced every 100 ms over the server value (`AutoThread.java:28`), so the server value is lost.
- RMS `SpeedChar` follows the slot.
- Bare `s` sets 0 (`TaiptMod.java:718-723`).

**4. Design:**
- Capture `serverSpeed` at ME_LOAD_POINT.
- Manager value `speed` = `"server"` (default) or a number 1–8.
- Hook: when `"server"`, set `TaiptMod.charSpeed = serverSpeed` on every ME_LOAD_POINT, so AutoThread writes the right value.
- Persist via RMS only through the account-synced store (`MODS.md` §4.3).
- Show `move.pxps` and `mech.speed`.

**5. Hook:** `get speed` → `charSpeed`, `serverSpeed`; `set speed`. One-line capture hook in `Controller` (or read `cspeed` in ManagerHook at login before AutoThread runs; that is racy, so prefer the capture).

**6. Value / effort:** medium (safety). **S**.

## F08. Auto join zone (`kN`)

**1. Mechanics:** zone panel → one `ZONE_CHANGE` after `OPEN_UI_ZONE` (0.2). The server enforces a 5–10 s cooldown and the full check (0.3). A human retries by reopening the panel.

**2. Predicate:** P_ZONE.

**3. Mod:** `AutoJoinZone` (`AutoJoinZone.java:22-37`):
- Sends `requestChangeZone` every 20 frames (~0.8 s) for 15 s → ~19 requests, most rejected by the cooldown (and the rejection text is hidden, `InfoMe.java:59`).
- No `openUIZone` first (the mod polls it every 20 ticks elsewhere, `TaiptMod.java:917-919`, `proposals.md` 0.1).
- Gives up at 15 s, which is less than 2 cooldown windows on 10 s servers.
- Bare `k` = zone 0.

**4. Design:**
- ZoneKeeper (0.6) with target `(currentMap, z)`.
- Default timeout 120 s, 6 attempts.
- Option "least crowded zone" (`proposals.md` 3.2).
- Stop the mod's unconditional `openUIZone` polling (`proposals.md` 0.1).
- Manager shows: target, attempts, next retry in N s, last reason (`full`, `cooldown N s`, `refused`).

**5. Hook:** `{"zone", z | "least", [map]}`, `{"zone","stop"}`; snapshot `zone.state`, `zone.target`, `zone.attempt`, `zone.nextMs`, `zone.lastReason`, plus the current `TileMap.zoneID`.

**6. Value / effort:** medium–high (boss hunting, crowding). **S–M** (ZoneKeeper is shared).

## F10. Goback (`gb`)

**1. Mechanics:**
- Death dialog "Về nhà" = `ME_BACK` (stock).
- Travelling back is F01. Re-entering a zone is F08.
- All in mechanics when done the stock way. Reviving with gems (`ME_LIVE`) is in mechanics but spends gems (resource tier, `ahs`).

**2. Predicate:** `in` iff return travel satisfies the F01 predicate and the zone return satisfies P_ZONE.

**3. Mod** (`GoBack.java`):
- `ME_BACK` every 5 s while dead (`:17-27`), with no human delay.
- `XMap.start(savedMapId)` whenever off the saved map, every 5 s (`:28-37`). This fights any other travel.
- Zone retry every 1 s (`:52-54`), against a 5–10 s cooldown.
- The saved zone follows the current zone while on the saved map (`:45-47`), so a forced zone dodge becomes the new anchor.
- Disable does not clear `isGoingBack`, so the `TaiptMod.java:891` lock leaks.
- `AutoSellItems.isActive` is released only here (`proposals.md` 0.4).
- No return to the saved x,y.

**4. Design:**
- **Anchor:** `(map, zone, x, y)` set explicitly by the manager ("here" at apply time, or values). It does not follow zone drift unless the option "follow zone changes" is on (default off).
- **Dead:** wait `rand(2..5)` s (a human reads the dialog). Then `ME_BACK`, or `ME_LIVE` if the resource-tier `ahs` is on and within its limit. Resend at most every 10 s.
- **Alive and away:** F01 to the anchor map (WALK/PATH), then ZoneKeeper to the anchor zone, then MoveExec to the anchor x,y.
- **Arbitration:**
  - Goback outranks farming but yields to a manager Xmap command (0.5).
  - It hands back to Tàn sát v2 on arrival. Tàn sát uses the anchor as its radius centre (`kts`).
- **Disable:** clear the anchor and `isGoingBack`, and release the sell/TDLT locks (fix the leak).
- **Failure:** route unreachable or zone unavailable → `need:<reason>`. Stay put; do not loop Xmap.
- **Manager shows:** anchor, state (`ok|dead|returning|zoning|fail`), deaths and returns this session.

**5. Hook:** `{"gb", on|off, [map, zone, x, y]}`; snapshot `gb.on`, `gb.anchor`, `gb.state`, `gb.deaths`.

**6. Value / effort:** high (unattended farming). **M** (reuses F01, ZoneKeeper).

## F11. Return to old zone (`sz`)

**1. Mechanics:** same as F08. The typical case is being pushed out of the zone: a stock zone dodge, a server reset, or a relogin.

**2. Predicate:** P_ZONE.

**3. Mod** (`AutoThread.java:47-49`, `AutoReconnect.java:27-35`, `TaiptMod.java:453-460`):
- `requestChangeZone` every ~100 ms while on the same map in a different zone. With a 5–10 s server cooldown that is 50–100 rejected requests per success. The worst cadence in this group.
- Fights F08, F16 and the stock zone dodge.

**4. Design:**
- Merge into ZoneKeeper as a persistent "hold zone" target on a map. It reuses the same cycle, so it never sends more than one request per ≥ 10 s.
- **Option:** after a stock zone dodge (`isAutoPlaySuspended` set by `Controller.java:3320`), wait a configurable hold-off (default 60 s) before returning, so the dodge is not undone immediately.
- If Goback is on, F11 is redundant: Goback's anchor zone covers it. The manager shows them as one setting when both are set.

**5. Hook:** `{"holdzone", on|off, [map, zone]}`; snapshot as F08 (`zone.reason = hold`).

**6. Value / effort:** medium. **S** with ZoneKeeper.

## F12. Lock position (`kvt`)

**1. Mechanics:** the stock client has no position lock. The legit equivalent is the player walking back to the spot (MovePoint).

**2. Predicate:**
- `in` iff the return uses MoveExec WALK/PATH under P_SPEED.
- Snapping (`cx,cy = lock` + `charMove`) is `out`, unless P_TELE_MOB holds and the spot is a live mob position, which is rare.

**3. Mod:**
- `PetHelper.updateLockPosition` (`PetHelper.java:90-104`) snaps to the lock every 600 ms from AutoThread.
- It sends only when displaced, because `charMove` sends only on change (`Service.java:746-753`).
- It fights every mover except AutoPick.
- `lockMapId` only; the zone is ignored.

**4. Design:**
- Tolerance radius (default 24 px).
- When displaced beyond it and no higher-priority owner is active, walk back via MoveExec.
- Check every 600 ms (no packets unless moving).
- Optional "snap" mode is flagged `out`.
- Paused during pick, Tàn sát, Goback and Xmap (arbiter priority lowest).
- Interacts with Tàn sát v2: if both are on, `kvt` becomes the Tàn sát stand point and radius 0 (stand-and-fight). The manager shows the conflict instead of both moving the char.

**5. Hook:** `{"kvt", on|off, [x, y]}` (default: current position at apply); snapshot `kvt.on`, `kvt.pos`, `kvt.dist`.

**6. Value / effort:** low–medium (AFK at a spot, pet training). **S**.

## F59. Game speed (`tdN`)

**1. Mechanics:**
- The frame period drives everything: movement px/s (cspeed per frame), autoplay every 20 frames, popups, `tMenuDelay`.
- The stock client has a fixed period **[guess: 40 ms, the mod default]**. A slower device runs slower, so a longer period is normal; a shorter one is not.

**2. Predicate:** `frameMs >= 40` → in. `< 40` → out. It is measurable by `CHECK_MOVE` (seconds per 100 moves) and by the server's view of attack and move rates.

**3. Mod:**
- `td N` → `gameSpeedDelay = 100 - N` (`TaiptMod.java:776-786`), RMS `SpeedGame` (per slot).
- Bare `td` = 100 ms.
- F60 black screen overrides and restores it (`BlackScreenCanvas.java:14, 34-39`).
- All mod periods are counted in ticks, so they scale with it (`f48-f73-infra.md` §0.4).

**4. Design:**
- The manager owns it: value `frameMs`, default 40.
- Allowed 40–100 is in mechanics (100 = power saving for many slots; it slows walking to 40 % and autoplay to 2.5 s cycles, so warn).
- Below 40 is out and needs confirmation.
- Use F56 (`xdh`) for CPU first.
- Force F60 off on managed slots.
- All new components (MoveExec, ZoneKeeper, Xmap) use wall-clock, not ticks.

**5. Hook:** `get/set frameMs` (write `gameSpeedDelay` + RMS via account store); snapshot `fps` (`GameCanvas.fps`), `frameMs`.

**6. Value / effort:** low (risky upward, useful downward for CPU). **S**.

## Mod move types used by Tàn sát / pick / Kaioken (summary)

- **Tàn sát v2:** follow `TANSAT.md` §4/§5.7. Walk by `charMove` as stock; teleport only under P_TELE_MOB with one packet. MoveExec is the shared implementation.
- **Pick** (`AutoPick.java:89-110`): MoveExec WALK/PATH to the item.
  - Teleport to items is always `out`; no stock path teleports to items.
  - The stock pick range is `|dx|≤40, |dy|<40` (`GameScr.java:432-458`). Walk to within it, then `pickItem` (`TANSAT.md` §5.5).
  - It also returns to the start spot (`returnX/Y`) by walking.
- **Kaioken pet training** (`AutoKaioken.java:37-42`): walk or path to the mob.
  - Teleport is `in` only under P_TELE_MOB, because the target is a mob.
- **Replace every `TaiptMod.teleportTo`** (3 packets) with a MoveExec call. Callers: `AutoSellItems.java:42`, `AutoTDLT.java:24` (walk to the NPC like stock, `|dx|<60`), `LockPlayer.java:63,151`, `ModInfoOverlay.java:114`.

## Summary

| Key | Feature | Within-mechanics predicate (hook-evaluable) | Best-practice summary | Effort |
|---|---|---|---|---|
| `xmap` | F01 Xmap | Move mode WALK/PATH && P_SPEED && map changes only via stock waypoint entry / NPC menu after walking within 60 px / capsule 193-194 index-form use | Dijkstra by time (+capsule edges), hop state machine (walk→wait map→settle 0.6–1.5 s), NPC by label after the menu arrives, capsule exact-label pick with timeout, replan on failure, never stuck `isRunning`, F07 suppressed | L |
| `go` | F02 Left/centre/right | as F01, one hop | One-hop F01 by side, walking via popup tap | S |
| — | F03 Teleport to target | P_TELE_MOB: `canAutoPlay && !isAutoPlaySuspended`, target live mob, 1 `charMove` to `(mob.x,mob.y)`, ≥20 frames apart; otherwise out | Not in manager. Stock analogues: TDLT mob teleport, teleport skill, friend teleport (cmd 18, server-checked) | — |
| `moveto` | F04 SmartMove A* | MoveExec PATH (MovePoint segments) && P_SPEED | Closed-set A* plans; stock MovePoint executes; stuck 2 s → replan ×3 | M |
| `speed` | F06 Run speed | `charSpeed <= serverSpeed && gameSpeedDelay >= 40` (TDLT does not change this) | Capture `serverSpeed` at ME_LOAD_POINT; default "server"; show px/s and CHECK_MOVE | S |
| `zone` | F08 Auto join zone | P_ZONE: `OPEN_UI_ZONE` before, 1 `ZONE_CHANGE` per ≥10 s, target not full, alive | ZoneKeeper: list → choose → 1 request → wait MAP_INFO / parse "chờ N giây" → retry ≥10 s, max 6 / 120 s | S–M |
| `gb` | F10 Goback | death: `ME_BACK` (or `ME_LIVE` resource tier); travel = F01 predicate; zone = P_ZONE | Explicit anchor (map, zone, x, y); human delay 2–5 s on death; F01 + ZoneKeeper + walk to x,y; yields to manager Xmap; fixes lock leaks | M |
| `holdzone` | F11 Return to old zone | P_ZONE | ZoneKeeper "hold" target; 60 s hold-off after a stock zone dodge; merged with Goback when both are on | S |
| `kvt` | F12 Lock position | return by WALK/PATH && P_SPEED; snap = out | Walk back when displaced > 24 px, lowest move priority; becomes the Tàn sát stand point when both are on | S |
| `td` | F59 Game speed | `gameSpeedDelay >= 40` (40 ms baseline [guess]) | Manager-owned, default 40; 40–100 allowed (CPU saving), <40 confirm; F60 forced off; wall-clock timers | S |
| `move` | Move types (Xmap/ts/pick/kok) | WALK/PATH: P_SPEED. TELEPORT: P_TELE_MOB only (mob targets) | One MoveExec + arbiter (`move.owner`); teleport = 1 packet, never 3; F07 off under MoveExec; `MODS.md` §5 `speed`/`move` rows to correct | M |
