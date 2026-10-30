# Tàn sát (F13): combat facts that bound a faster algorithm

All source paths are relative to `src/dragonboy252/java/nro/` unless they start with `docs/`.

Tags:
- **[SRC]**: verified in client source.
- **[DATA]**: from `docs/research/data/*.tsv`.
- **[CAP]**: from the live capture (`docs/research/capture.md`).
- **[PRIV]**: from private-server source (via `docs/research/external.md`).
- **[OFF]**: signals about the official server.
- **[GUESS]**: inference, not verified.

Tick time: one frame is `TaiptMod.gameSpeedDelay` ms (default 40, so about 25 FPS) (TaiptMod.java:10, TCanvas.java:31-36). `BlackScreenCanvas` raises it to 100 (gameplay.md 9.2). The stock client's frame time is unknown, because the mod owns this value [GUESS].

---

## 1. The current AutoTanSat algorithm, end to end

### Scheduling
- `TaiptMod.update` runs once per frame (GameScr.java:4647).
- It calls `AutoTanSat.update()` only when `GameCanvas.gameTick % 20 == 0`, and only when Xmap, GoBack and AutoSellItems are all off (TaiptMod.java:891-894).
- So one decision happens every 20 frames: **800 ms** at the default 40 ms, or 2000 ms under BlackScreen.
- **This is the hard ceiling: at most one attack per 800 ms.** Melee cooldowns are lower: Dragon 500, Demon 400, Galick 500, Liên hoàn 330-350, Kaioken 500 ms [DATA skills.tsv].
- `AutoSkillExecutor.updateAutoSkill` (AutoThread, every 100 ms) is switched off while ts is on (AutoSkillExecutor.java:82-84). It cannot fill the gaps.

### Guards (AutoTanSat.java:269-298)
- Applies pending skill slots.
- Turns ts off if every `autoSkills` slot is null (:272-283).
- Returns early on any of:
  - `AutoSkillExecutor` delay running;
  - charge states (`isStandAndCharge`, `isCharge`, `isFlyAndCharge`, `isUseChargeSkill`);
  - **`AutoPick.isPicking`**;
  - `isAutoPlaySuspended`;
  - dead (`cHP <= 0`, `statusMe == 14`);
  - `statusMe` 2, 4 or 10 (running, jumping or similar states).
- **The `statusMe == 2` (running) guard means no attack is decided while walking.** A walking character only attacks on an update that lands after it has stopped.

### "Lag" zone switch (F16a, `changeZoneLagMode == 0`, :300-318)
- If `mobFocus` keeps the same id and its HP has not dropped for more than 5 s, call `changeZoneFromList(lagZoneList)`.
- Inefficiency: the timer runs while the character is still walking to a far mob, so long walks can trigger a false zone hop.

### Gate (:320)
- `nextActionTime`: +200 ms after a teleport or an A* step (:346, :355, :364, :371).
- +2500 ms after a zone change (:104).

### Target pick: `findNearestMob()` (:127-198)
- Candidates: `status ∉ {0,1}` (not dead or vanished), `hp > 0`, `!isMobMe`.
- If F15 `tanSatRange != -1`: accept any mob whose `xFirst/yFirst` is within `tanSatRange` of `(tanSatCenterX, tanSatCenterY)`. **This bypasses the mode, list and super-mob filters** (:135-138).
- Otherwise filter by `tanSatMode` (default 5) (AutoTanSatSetupForm.java:119-127):
  - 0: normal mobs only, `!checkIsBoss()`.
  - 1: super mobs only.
  - 2: `mobId` in `listMobId`.
  - 3: template name in `listMobName`.
  - 4: `hp` inside `mobHpRange` "min-max".
  - 5: all mobs.
- Modes 2, 3 and 4 also drop super mobs when `avoidSuperMobMode == 0` ("Bật").
- Super mob means `isBoss || levelBoss > 0` (Mob.java:1159-1161).
- Choice: smallest **Euclidean distance from the character to the mob's spawn point `xFirst/yFirst`** (`distanceToMob`, :121-125).
- What it ignores:
  - mob HP and time to kill;
  - who else is hitting the mob;
  - path length;
  - clustering;
  - whether the mob is reachable.
- The search re-runs on every update, so the target changes as the character moves (no stickiness). A half-damaged mob can be abandoned when another mob becomes nearer.

### No mob (:325-337)
- Sets `mobFocus = null`.
- If `changeZoneNoMobMode == 0` and more than 1 s has passed since a mob was last seen, it changes zone (round-robin list; `-1` means random zone) via `AutoJoinZone.toggle` (:56-113).
- **A 1 s timeout is shorter than any respawn.** Private-server respawn is 2 s (external.md:84). The mod can hop zones while the mobs are about to come back, then pays 2.5 s plus a map load.

### Movement (:340-372). Target point = (`xFirst`, `yFirst`); `l = findGroundY(xFirst)`
- **A\* (type 2):** `AutoMove.moveToMob` → `PathFinder.findPath`. Then `AutoMove.update` steps 48 px every 150 ms (about 320 px/s) and sends `charMove` on each step (AutoMove.java:34-53). Next action is +200 ms.
- **Flying mob** (`template.type == 4`):
  - If `|Δx| > 48`: walk to `(x, groundY)` (type 0), or teleport there (type 1).
  - Else if `|Δy| > 40`: **teleport to `(x, yFirst)` even in walk mode** (:361-366).
- **Ground mob, walk (0):** `currentMovePoint = (xFirst, yFirst)` on every update (:367-368).
  - **It walks to the mob centre even with a ranged skill** (Kamejoko dx 160-220).
  - The stock client stops at `skill.dx - 20` (GameScr.java:4168).
- **Teleport (1):** `TaiptMod.teleportTo(x, groundY)`. This sends **3 `charMove`** packets: y, y+1, y (TaiptMod.java:974-985).
- `findGroundY(x)` scans from y = 74 downward and returns the **first** T_TOP tile (TaiptMod.java:632-648). On maps with platforms at several heights this can be the wrong platform.
- Wall auto-climb (F07) runs while ts walks: it snaps the character over a wall and sends `charMove` (TaiptMod.java:869-889).
- Run speed: `AutoThread` forces `cspeed = TaiptMod.charSpeed` (default **8**) every 100 ms (AutoThread.java:28, TaiptMod.java:9).
  - The stock default is 4 (Char.java:110).
  - The server sets the real value in ME_LOAD_POINT (Controller.java:4008).
  - So "walk" mode already moves at 2× stock speed.

### Skill choice (:374-418)
- Round-robin over `autoSkills` (10 slots), starting at `lastSkillIndex + 1`.
- The first slot that passes all of these is used:
  - skill is on the key or touch bar;
  - `now - lastTimeUseThisSkill >= coolDown + 65`;
  - enough KI, using `manaUseType` (0 = absolute, 1 = %, 2 = needs 1);
  - **switch lock:** a different template is allowed only 1000 ms after the last switch (`skillSwitchTime`, :410).
- Not considered: damage per second, range versus the distance to the mob, and AoE.
- If `autoSkills` is empty and loaded, slot 0 becomes `keySkill[0]` (:376-382).

### Attack (:419-444)
- When the skill changes: `GameScr.selectSkill`, which sends cmd 34 `SKILL_SELECT` (GameScr.java:5231-5238). The attack packet follows in the **same frame**, with no animation gap.
- Template 7 (Trị thương): `sendPlayerAttack([], [me], 2)`, which heals self.
- `template.type == 1` and `distanceToMob(mobFocus) <= skill.dx + 48`:
  - sends `sendPlayerAttack([mobFocus], [], -1)`, i.e. cmd 54 with one mobId;
  - then `markSkillUsed` sets `lastTimeUseThisSkill` (:527-530).
  - **No cast animation, no client KI or stamina deduction, no `setSkillPaint`.** KI is corrected later by the server.
- `type == 3`: `useSkillNotFocus` plus a 1000 ms `AutoSkillExecutor` delay.
- **`type == 4` (tuyệt kỹ) and type 2 are never cast.** A chosen type-4 skill does nothing, but it still advances `lastSkillIndex` and wastes the update.
- When out of range: nothing is sent. The update was spent only on moving.
- Range test: Euclidean distance to `xFirst/yFirst`, with +48 slack. The stock test is a box: `|Δx| <= dx` and `|Δy| <= dy`, against the live `getX()/getY()` (GameScr.java:4159-4162).

### Death handling
- `-12` calls `startDie()`: `hp = 0`, `status = 1` at once (Mob.java:301-309, Controller.java:5311-5323).
- The next update skips the mob. **ts does not wait for the death animation.** Retarget latency equals the update cadence, up to 800 ms.
- Before `-12` arrives, ts can still send attacks at a mob that is already dying (overkill). The client cannot predict this, because damage is computed by the server.

### Inefficiency summary
1. 800 ms decision cadence. This is the main limit.
2. No attacks while walking.
3. Walks to the mob centre instead of to range.
4. Nearest-spawn greedy choice with constant retargeting.
5. 1 s switch lock between skill templates.
6. Type-4 skills are ignored, and AoE is never used deliberately.
7. Zone hop after 1 s with no mob.
8. Picking blocks attacks (section 6).
9. False "lag" hop while walking.
10. Teleport and A* spam `charMove` packets.

---

## 2. Attack mechanics in the client

### Packet (`Service.sendPlayerAttack`, Service.java:1025-1082) [SRC]
- Mobs only: cmd **54** `PLAYER_ATTACK_NPC`.
  - Each mob is written as `byte mobId`. A pet mob (`isMobMe`) is written as `byte -1, int id`.
  - **There is no count field.** The server reads mob ids until the trailing `byte cdir`.
- Characters only: cmd **-60**, `int charId…`, then `cdir`.
- Both: cmd **-4** (type 1) or **67** (type 2): `byte nMob`, mob ids, char ids, `cdir`.
- `type == 0` sends nothing.
- The format allows several mobs in one packet. **The stock client always sends exactly 1 target.**
  - `Char.setAttack` builds `vMob` from `mobFocus` only (Char.java:5789-5835).
  - One packet per cast (`hasSendAttack`).
- Captured server echoes (S>C cmd 54): 139/139 had one target [CAP capture.md:100]. No splash was seen from other players' normal skills.
- The S>C 54 handler can parse up to 10 mob indices (Controller.java:4868-4914). So the server can echo multi-target hits; when it does is unknown.

### Stock target choice
- `Char.searchFocus` (Char.java:5143) picks the nearest object by Chebyshev distance.
- Search box: `cx ± (dx+10)`, and from `cy - dy - b0 - 20` to `min(cy+dy+20, cy+30)` (gameplay.md 2.4).
- After a cast, focus is held for 200 frames (Char.java:5145-5148).

### Stock fire path
1. `doSelectSkill` (GameScr.java:5231). If the skill changed, it sends cmd 34 and returns. It does not fire on the same call.
2. `doFire` runs only when `Char.skillPaint == null`, meaning the previous cast animation has finished (GameScr.java:~4085).
   - If `|Δx| > dx` or `|Δy| > dy`, it walks to `mob.x ± (dx - 20)` (−50 for BigBoss) and fires on arrival (action 8002) (GameScr.java:4159-4177).
   - If within 20 px (60 px when `dx > 100`), it nudges the character beside the mob (:4179-4262).
3. `useSelectedSkill` calls `setSkillPaint`.
   - Cooldown check: `now - lastTimeUseThisSkill < coolDown` blocks the cast.
   - On success: sets `lastTimeUseThisSkill`, deducts KI and 1 `cStamina` (Char.java:1436-1450).
4. The packet is sent at the **last frame of the skill animation**, `indexSkill == skillInfoPaint().length - 1` (Char.java:2335). For darts and arrows it is sent on impact (PlayerDart.java:127, Arrow.java:22).
   - `indexSkill++` runs once per frame (Char.java:6548).
   - Frame counts come from the server's SkillPaint data in RMS `NR_skill` (GameScr.java:2488-2500). **Cast time = frames × frame time. The frame counts were not extracted.** [GUESS: a few hundred ms]
5. Stock auto (`GameScr.auto`) re-tries `doFire` every **5 frames** (about 200 ms) while not moving (GameScr.java:2991-3007).
   - So a stock attack rate is about max(cooldown, cast animation, 200 ms).
   - For melee this is about 400-500 ms. That is roughly 2× what ts achieves now.
6. Server-enabled autoplay (`canAutoPlay`, -116), every 20 frames (GameScr.java:4652-4770):
   - **teleports to the first live mob** (`cx = mob.x`, `charMove`);
   - picks the skill with the longest cooldown that has enough KI;
   - excludes templates 10, 11, 14, 23, 7 and type 4.
   - So the stock client itself teleports when the server allows autoplay.

### Cooldown and KI
- Cooldown is `Skill.coolDown` in ms. The server re-syncs it with -94 (gameplay.md 2.3).
- KI cost:
  - `manaUseType` 0: `manaUse`.
  - 1: `manaUse% × cMPFull`.
  - 2: all KI.
- Stamina: −1 per cast on the client. The private server takes 1 per 5 hits; with 0 stamina, attacking is blocked (external.md:86).

### Single target vs multi-target skills
- Every spammable damage skill is **type 1, single focus**. This matches the client and the capture.

| Planet (class) | Skill (template) | cd ms | dx×dy per level 1→7 [DATA] |
|---|---|---|---|
| Trái Đất (0) | Đấm Dragon (0) | 500 | 32→44 × 18 |
| | Kamejoko (1) | 2000→5000 | 160→220 × same |
| | Kaioken (9) | 500 | 32 × 32 (needs HP > 10%) |
| Namek (1) | Đấm Demon (2) | 400 | 24→36 × 18 |
| | Masenko (3) | 800→700 | 140→200 × same |
| | Liên hoàn (17) | 350→330 | 30→60 × same |
| Xayda (2) | Đấm Galick (4) | 500 | 36→42 × 18 |
| | Antomic (5) | 1000→2200 | 150→210 × same |

Class-to-planet mapping: gameplay.md 1.1.

- **Skills whose effect reaches several targets.** The server picks the targets. The client only sends a trigger:

| Planet | Template | Client action | Client evidence of several targets | cd | dx×dy |
|---|---|---|---|---|---|
| TĐ | 6 Thái Dương Hạ San (type 3) | -45 status 0 | the server freeze reply loops over mobs and chars (Controller.java:3724-3760). Stun, no damage | 60→30 s | 150→330 |
| TĐ | 10 Quả cầu kênh khí (charge) | -45 status 4 (Char.java:1459-1461) | none on the client. [PRIV] damage = zone HP/10 + dame×10 (external.md:60) | 360→300 s | 300→900 |
| Namek | 11 Makankosappo (charge, uses all KI) | -45 status 4 | none on the client | 360→300 s | 20000 |
| Xayda | 14 Tự phát nổ (suicide) | -45 status 7 | none on the client | 120 s | 200→900 |
| Namek | 12 Đẻ trứng (type 3) | -45 status 8 | spawns `mobMe`, which attacks mobs via cmd 83 | 360→540 s | 200 |
| all | 24 / 25 / 26 tuyệt kỹ (type 4) | -45 sub 20 with a target point (Service.java:1167-1180) | the server's sub 21 lists the targets hit (Controller.java:3660-3700) | 170→80 s | 24: 190→350 × 25→70; 25: 83→188; 26: 120→210 |

- Conclusion: every true AoE has a cooldown of **80 s or more**. AoE can be at most an occasional burst on a cluster. Sustained kill rate depends only on single-target throughput. [GUESS] AoE geometry (circle, box or line) is unknown, because it is computed on the server.

---

## 3. Range and geometry

- Units are pixels.
  - Tile size is 24 px (TileMap.java:10).
  - `dx` and `dy` are pixel half-extents. The stock test is a box `|Δx| <= dx && |Δy| <= dy` on live `mob.getX()/getY()` (GameScr.java:4159-4162).
  - The mod's test is Euclidean `<= dx + 48` against the spawn point.
  - Melee `dy` is only 18 px for Dragon, Demon and Galick: the character must be on the mob's level.
- **Mob movement is client-side animation only.**
  - Walk types 1/2/3 move `x` by `speed` px per frame inside `xFirst ± rangeMove` (Mob.java:183-205).
  - In the data, `rangeMove` is 33 for 94 of 97 templates and 0 for 3 [DATA mobs.tsv].
  - Flying types 4/5 track the target's y at 1/20 per frame (Mob.java:105-107).
  - `-13` resets the mob to `xFirst/yFirst` (Controller.java:5300-5301).
  - The server-side mob position is probably fixed at spawn [GUESS; the private-server Mob has a fixed location]. Aiming at `xFirst/yFirst` is therefore correct, with ±33 px of visual drift.
- Hitbox: `Mob.w/h` comes from the template image data (`data.width/height`, Mob.java:340-341). No server hitbox is known. ItemMap is 20×20 (gameplay.md 3.7).
- Ground:
  - Tile flag 2 (T_TOP) is standable; 4 and 8 are walls (gameplay.md 4.1).
  - `PathFinder.isSolidAt` = T_TOP, T_LEFT or T_RIGHT (PathFinder.java:172-174).
  - Characters can also fly or hover, so they are not bound to the ground (`startFly`, Char.java:4146-4147).
- A* (`PathFinder.findPath`, PathFinder.java:78-170):
  - Grid of 24 px tiles, 8-neighbour, cost 1 or 1.414, Euclidean heuristic.
  - A tile is walkable if it and the tile above have no solid point at x+6/12/18, so it is free-space movement and effectively flight.
  - If the goal tile is blocked, it searches up to 5 rings for a free tile.
  - Expansion is capped at 1500 nodes.
  - Path nodes are at tile centres; the last node is replaced by the exact target.
  - `AutoMove.moveTo` drops a middle node when there is line of sight (Bresenham over walkable tiles) (AutoMove.java:76-88).
- The client knows every mob in the zone at once: `GameScr.vMob`, from MAP_INFO with `x, y, hp, maxHp, status, levelBoss, isBoss` (gameplay.md 5.2). It has all the data needed for global planning.

---

## 4. Server-side constraints

### Private-server source [PRIV] (external.md:221-236)
- **Movement (-7):** coordinates are trusted. No speed check.
  - NDLong1601 silently ignores jumps of more than 500 px, and only in the Ngọc rồng sao đen map.
- **Range:**
  - NroKimKan: melee more than 50 px is a miss (damage 0, no punishment); ranged skills are not checked.
  - Other forks: melee 100, ranged 300.
- **Cooldown:** accepted if `now - last >= coolDown - 50`. Early hits are dropped silently.
- **Number of targets in a cmd 54:** not documented in external.md. Unknown.
- **Rate limit:** none. **KI:** checked. **Stamina:** 1 per 5 hits.
- **Mob attacks:** every 2 s, the nearest player within 100 px.
- **Respawn:** 2 s in normal maps, 10 s in Doanh trại; Con đường rắn độc has no respawn.

### Official server [OFF/GUESS] (external.md:238-264)
- Unknown validation.
- **Captcha** (-85 MOB_CAPCHA) appears after long mob grinding and blocks attacks. The mod should stop when it arrives.
- **CHECK_MOVE (-78):** every 100 `charMove` packets, the client reports the real seconds elapsed (GameScr.java:4855-4863).
  - Teleport (3 packets per call), A* (one packet per 150 ms) and speed 8 all raise packet density or distance per second.
- A gold cap over time is likely, and so is an IP limit.
- Safe envelope:
  - cooldown + 100 ms;
  - melee within 50 px; ranged within dx (≤ 200 is suggested);
  - stock speed and stock packet rhythm;
  - single target per packet;
  - pk9r's ts loop runs every 500 ms (external.md:262).

---

## 5. Respawn and HP updates

- **`-12 NPC_DIE`** (Controller.java:5311-5351):
  - payload: `ubyte idx, long dame, bool crit, byte nDrop, nDrop × (short itemMapId, short tmpl, short x, short y, int playerId)`;
  - `nDrop` is absent when nothing drops [CAP capture.md:48];
  - the client calls `startDie()` (`hp = 0`, `status = 1`) and adds the drops to `vItemMap`.
- **`-13 NPC_LIVE`** (Controller.java:5288-5310):
  - payload: `ubyte idx, byte sys, byte levelBoss, long hp`;
  - effect: `x,y = xFirst,yFirst`, `status = 5`, `maxHp = hp`.
  - **`levelBoss` tells whether the mob respawns as a super mob.**
- **`-9 MOB_HP`** (Controller.java:5418-5464):
  - payload: `ubyte idx, long hp, long dame, bool crit, byte effId`;
  - `dame == 0` means miss.
- **`54` from other players** shows who is hitting which mob. A contested mob may die early or yield a drop owned by someone else.
- Respawn interval:
  - Not measured. The capture had 125 `-12` and 124 `-13` in 226 s, but no per-mob interval was extracted [CAP].
  - Private servers use 2 s [PRIV]. The official value is unknown.
  - **Can be measured live:** per `mobId`, the time from `-12` to `-13`.
- Planning:
  - after `-12`, the mob's next appearance is about `t_die + respawn` at `xFirst/yFirst`;
  - `hp/maxHp` from `-9`, combined with the damage seen in the last `-9`, predicts how many hits remain. This allows choosing the next target before the current one dies.

---

## 6. Drops as seen by the client

- Ownership:
  - Drops carry `playerId` (from `-12`, `68`, `NPC_CHANGE`) (gameplay.md 3.7).
  - The client does not filter by owner. [PRIV] only the owner or `-1` may pick (external.md:126).
  - **No ownership timeout field reaches the client.** [GUESS] The server frees items after a timeout.
- Stock pick: only when `|Δx| <= 40 && |Δy| < 40`, with no time delay (GameScr.java:432-462). [PRIV] the server does not check distance (external.md:229).
- AutoPick (AutoPick.java):
  - runs every 10 frames (TaiptMod.java:900-902);
  - collects own or `-1` items within `autoPickDistance` (default 150; TaiptMod.java:29), filtered by mode;
  - sorts them, then for the farthest-first tail:
    - if more than 5 px away, moves (walk, teleport or A*);
    - sends `pickItem` **immediately, even while far away**;
    - repeats every 10 frames, up to **50 tries per item** (about 20 s);
  - sets `isPicking`, which **blocks AutoTanSat completely** (AutoTanSat.java:287);
  - when not in ts, returns to the start point (:104-112).
- So picking costs attack time: one round trip per item and per pick cycle (400 ms), plus travel.
  - A drop under the character costs about 400 ms per item.
  - A failed pick (wrong owner, full bag) can stall ts for up to 20 s per item.

---

## 7. Optimisation levers within the stock-client envelope

Envelope assumed throughout:
- stock run speed 4 (or the server's `cspeed`);
- no teleport;
- one attack packet per cast, one target;
- stock cooldowns;
- stock range checks.

| # | Lever | Data needed | Client has it? |
|---|---|---|---|
| 1 | **Decide every frame, or every 100 ms, instead of every 800 ms**: fire as soon as `cooldown + margin` passes, the target is in range and not walking. This is the largest gain: about 1.6-2.4× for melee. | `Skill.lastTimeUseThisSkill`, `coolDown`, -94 sync | yes |
| 2 | **Respect cast time like the stock client:** send at most one cast per `max(cd, animation)`. Optionally drive the stock path (`doSelectSkill` + `doFire`) so the animation, KI and stamina match stock. | SkillPaint frame count (`skillInfoPaint().length`) | yes (RMS `NR_skill`) |
| 3 | **Stop at range, not at the centre:** stand at `xFirst ± (dx - 20)` on the mob's level (`|Δy| <= dy`, melee dy is 18). With a ranged skill (dx 140-220) one standing point covers many spawns. | `dx/dy` per learned skill level, `xFirst/yFirst`, ground tiles | yes |
| 4 | **Choose the standing point that covers the most live spawn points** inside the dx×dy box of the skill in use. Kill the mobs there, then move. Count only the box; this is not AoE. | `vMob` spawn points, `TileMap.types` | yes |
| 5 | **Order targets by travel time + kill time.** Travel = path length / (cspeed × FPS). Kill time ≈ ceil(hp / dmgPerHit) × cadence. dmgPerHit is learned from `-9 dame`. Use a TSP or greedy-with-lookahead over spawn points, not nearest-spawn. | `-9` dame history, A* path length, `hp` | yes |
| 6 | **Sticky target:** never abandon a damaged mob while it is reachable. Pre-select the next target when the current one's predicted remaining hits is 1 or less, and start turning or walking to it on `-12`. | `hp`, last dame | yes |
| 7 | **Do not over-hit:** if the predicted remaining HP is at most the last hit, switch target immediately after sending, without waiting for `-12`. | same | yes, with a [GUESS] on damage variance (±5% plus crit, external.md:56-57) |
| 8 | **Skill rotation by DPS:** remove the 1000 ms switch lock. Compute `damage%` / cd per skill. Interleave a ranged skill (Kame/Masenko/Antomic) while walking into melee range. Use `selectSkill` (cmd 34) one tick before it is needed. | `Skill.damage`, cd, KI, `manaUseType` | yes |
| 9 | **Kaioken (9):** cd 500, dmg 160-220%, but costs HP. Gate it on HP > 10% plus a margin. | `cHP` | yes |
| 10 | **Long-cooldown AoE as an opener on clusters** (tuyệt kỹ 24/25/26, Quả cầu 10, Tự phát nổ 14). Fire it only when at least N live mobs are within its dx/dy. | the shape and target cap of the server AoE | **no**; must be tested live |
| 11 | **Respawn-aware loop:** measure `-12`→`-13` per mobId, then route so the character arrives as mobs respawn. Replace the 1 s no-mob zone hop with "wait if the next respawn is soon, hop only if the wait is longer than the hop cost (2.5 s plus load)". | `-12/-13` timestamps | yes (needs runtime measurement) |
| 12 | **Avoid contested mobs:** skip a mob that other players hit recently (S>C `54`). Their kills give no owned drop and waste our travel. | cmd 54 echoes | yes |
| 13 | **Pick inline:** pick only owned or `-1` drops within the 40 px box while already standing there. Cap retries at 2-3. Do not let `isPicking` block attacks when the item is far away; collect it on the route. | `ItemMap.playerId`, x/y | yes (owner timeout: no) |
| 14 | **Packet hygiene:** walk with the stock `cspeed` and stock `charMove` triggers. No teleport, no 3-packet bursts, no 150 ms A* steps. This keeps CHECK_MOVE plausible. | — | yes |
| 15 | **Stop on captcha** (-85) and on stamina 0 (-68/-69). | cmds | yes |
| 16 | **Super mobs:** `-13 levelBoss` gives advance notice. Skip or prioritise them per user setting. | `levelBoss` | yes |
| 17 | **Fix `findGroundY`:** pick the T_TOP tile nearest to the mob's y, not the first one from the top. | `TileMap` | yes |

### Unknown (needs live, cautious testing)
- Official respawn time.
- Official range and cooldown tolerance.
- Whether the official server honours several mobs in one cmd 54. Do not use it; it is outside the stock envelope anyway.
- AoE shape and target cap.
- Drop ownership timeout.
- Official cast-rate validation.
