# Best practice: pet, beans, TDLT purchase (F29–F32, F40, F46, F47, pet mode)

Scope: Control Manager group "pet & beans & TDLT". Policy from `docs/control-manager/MODS.md` §2.9: support each feature as fully as the game's own mechanics allow, and label it at runtime as **within** or **outside** game mechanics. Outside is allowed, but the user takes responsibility for it.

Paths without a directory are in `src/dragonboy250/java/nro/`. HM = `TaiptMod.java`.

Evidence tags:
- **[SRC]**: this client.
- **[DATA]**: `docs/research/data/*.tsv`, which is server-sent item/NPC data from the official game.
- **[PRIV-N]**: private server https://github.com/NDLong1601/nro-server at commit `0fc368bf8ebf08c920043e6c982519492779bc5d`. Files: `src/nro/models/player/Pet.java`, `services/SkillService.java`, `services/ClanService.java`, `services_func/UseItem.java`, `npc/MagicTree.java`.
- **[PRIV-A]**: duanngohuu/NRO, as quoted in `research/tansat-tdlt-drops.md`.
- **[GUESS]**: inference.

No official server source exists. Private-server behaviour is a plausible model only.

---

## 0. Cross-cutting facts (they apply to every spec below)

### 0.1 Pet data reaches the client only through `PET_INFO(-107)`
- These fields are written only in the `PET_INFO` detail handler (Controller.java:2142-2193): `Char.myPetz().cHP/cMP/cPower/petStatus/cStamina`. The only other writer is the local `petStatus` write at Panel.java:3557.
- **Stock client:** sends `petInfo()` only when the player opens the pet panel (Panel.java:1033-1036).
- **The mod:** sends `petInfo()` every 20 ticks (about 0.8 s, about 75 per minute) whenever `havePet`, unconditionally (HM:925-927). This polling is **outside** stock cadence.
- F30, F31, F32 and the pet-mode key all depend on this data today.
- **The in-map pet** is a normal map `Char` with id `-myCharId` (PetHelper.java:62). Its `cHP/cHPFull` are updated by the ordinary map-char packets, for example `PLAYER_LOAD_LEVEL` (Controller.java:1609-1617). So **pet HP% is available with no polling**. MP, stamina and power are not.
- **Design rule (hook):**
  - The manager slot replaces the mod's 0.8 s poll with a throttled poll. Send `petInfo()` once after entering the game. After that, send it every 60 s ± 10 s, only while some pet key is managed (`petgoal`, `kok`, `petbean`, `petmode`).
  - An immediate poll is allowed after the hook itself sends `petStatus`.
  - Guard: when the slot is manager-owned, skip HM:925-927. Either patch it out or add a flag.
  - Snapshot the age of the last `PET_INFO` as `pet.age`.
  - A 60 s poll is equivalent to a player glancing at the pet panel. **[GUESS]** that the server does not rate-limit it.

### 0.2 Bean eating is capped by the client at 1 per 10 s
- `GameScr.useHP()` → `doUseHP()` (GameScr.java:1918-1920, 1393-1407). It refuses while the character is stoned, blind or held, and while `now - lastUsePotion < 10000`. Then `useBeanFromBag()` sends `useItem(0,1,-1,beanTemplateId)` for the first type-6 bean (Char.java:4637-4648).
- Consequences:
  - The mod's 500 ms delays (AutoPetBean.java:36, AutoMasterBean.java:27) and a small `masterBeanDelay` do **not** eat faster than 1 bean per 10 s.
  - Worst case for F40 mode 2 is about **360 beans/h**, not unbounded. This corrects the "drains" wording in `research/f23-f47.md` F40.
- [PRIV-N] `UseItem.eatPea` (lines 2373-2417):
  - The server cooldown is 1 s.
  - One bean heals the master by the bean's value, **and** heals the pet by the same HP/KI plus `100 × beanLevel` stamina, if the pet is alive and in the same zone. The pet then says "Cám ơn sư phụ".
  - So **one master bean = one pet bean**. There is no separate "feed pet" action in the protocol.
- Stock manual eating: the space key calls `doUseHP` (GameScr.java:3104-3108). Stock automatic eating happens only in TDLT auto-play: HP or MP ≤ 20% (GameScr.java:4687-4689).

### 0.3 TDLT (item 521) is the in-game licence for automation
- [DATA] `items.tsv:523` describes 521 as: "Tự động luyện tập, ăn đậu, **thu hoạch đậu**, và sử dụng các kĩ năng…". So the game itself sells automatic training, bean eating and **bean harvesting**.
- Stock client:
  - `-116` sets `GameScr.canAutoPlay` (Controller2.java:403-404).
  - The auto loop (GameScr.java:4652-4788) eats at ≤ 20% and sends `requestPean()` when the bag has no bean, effectively every 300 ticks (GameScr.java:4675-4686).
  - It does **not** harvest. Harvest is promised by the item text but not implemented in this client.
- **Common predicate `TDLT_ON`:** `GameScr.canAutoPlay && ItemTime.getItemById(4387) != null` (AutoTDLT.java:12-15). Use both conditions: [PRIV-A] may leave `canAutoPlay` true after expiry.

### 0.4 Pet needs its master to attack (an official mechanic)
- [DATA] `items.tsv:524`, item 522 "Bùa Đệ Tử": "Đệ tử bạn sẽ tự đánh quái **không cần sư phụ**…". This confirms the official rule: without the charm, the pet stops attacking when the master does not attack.
- [PRIV-N] model:
  - `Pet.masterDoesNotAttack()` (Pet.java:293-301) sets `master.doesNotAttack = true` every random 30–60 min, except in offline maps.
  - `Pet.canAttack()` (Pet.java:1069+) then refuses. Every 10 s it chats only to the master: "Sao sư phụ không đánh đi?".
  - Any successful master skill use clears the flag (SkillService.java:898).
  - The charm `tdDeTu` bypasses the check.
  - The pet's Kaioken skill path (`useSkill3`, Pet.java:620-651) does **not** call `canAttack()`. [PRIV-N only]
- Pet bean request [PRIV-N] `Pet.askPea` (Pet.java:566-586): when the pet lacks MP it chats "Sư phụ ơi cho con đậu thần" (at most every 10 s), **and the server immediately calls `eatPea(master)`**. On that fork the server feeds the pet from the master's bag by itself. external.md:167 [PRIV-K] instead says this needs the Mabu-pet charm. Behaviour differs per server.

### 0.5 Pet chat reaches the mod through `CHAT_MAP` from **any** char
- `CHAT_MAP` (Controller.java:5665-5680) calls `c.addInfo(text)` for whoever spoke.
- `Char.addInfo` (Char.java:6046-6049) sets `PetHelper.isPetCalled` on any text that starts with "sao sư phụ". It does not check the speaker.
- **Defect (confirmed [SRC]):** any player typing "sao sư phụ…" in map chat triggers F29.
- **Rule:** the hook must match `speakerId == -Char.myCharz().charID`.

---

## 1. Pet mode (`petmode`): stock pet panel status, set per account

**1. Mechanics [SRC].**
- Pet panel (`setTypePetMain`, Panel.java:1889-1906), tab 1, offers these values (Panel.java:1897-1904, `gameplay.md` §7.1):
  - 0 Đi theo (follow)
  - 1 Bảo vệ (defend)
  - 2 Tấn công (attack)
  - 3 Về nhà (go home)
  - 4 Hợp thể (fusion)
  - 5 Hợp thể vĩnh viễn (permanent fusion): Namek only, behind a yes/no dialog (GameScr.java:1907-1908)
- Selecting a value sends `PET_STATUS(-108)` `byte status` once (Panel.java:3555; Service.java:955). The client stores it locally only if `< 4` (Panel.java:3556-3557).
- The stock cadence is one packet per user selection, after opening the panel, which itself sends `petInfo()` (Panel.java:1034).
- [PRIV-N] (Pet.java:26-30, 343-437):
  - FOLLOW keeps the pet near the master.
  - PROTECT and ATTACK fight mobs within about 300 px of the pet. ATTACK also targets enemy players.
  - GOHOME removes the pet from the map.

**2. Within-mechanics predicate.**
- `value ∈ {0,1,2,3}`, sent once per change, and only when the last `PET_INFO.petStatus != value` → **within**. It is the same packet as the panel.
- Fusion (4/5) is never offered. 5 is irreversible. Fusion through the earring is F33 and out of scope.
- Re-sending more often than about once per minute is **outside** (stock cadence).

**3. Current mod.**
- There is no direct key. Status is forced as a side effect:
  - `kok` sends `petStatus(1)` each 20-tick pass while `petStatus != 1` (AutoKaioken.java:16-18).
  - F33 sends its configured status every 10 ticks (HM:949-971).
- Two owners can ping-pong (`research/f23-f47.md` F31/F33).
- The local field updates only through the 0.8 s `PET_INFO` poll. So the mod re-sends until the reply arrives, typically 1–2 duplicates.

**4. Best practice.**
- Key `petmode`, choice: `unmanaged | follow | defend | attack | home`.
- **Single owner:** if `kok` is managed and on, it owns the status (forces `defend`), and `petmode` is greyed out. F33 is outside this group. If both are present, the manager warns and lets `petmode` win by writing `TaiptMod.petStatusAfterFusion` to the same value.
- **Algorithm (hook):**
  - Wait for the first `PET_INFO` after login (§0.1).
  - If `!havePet`, report `need:no pet`.
  - If the status differs, call `Service.petStatus(v)`, set `myPetz().petStatus = v` locally (as Panel does), and request `petInfo()` after 2 s to verify.
  - If it is still different after 3 attempts, 10 s apart, report `need:server refused`.
  - Re-check on every throttled poll. Re-send at most once per 60 s if the server or game changed the status, for example after fusion ends.
- **Interactions:**
  - `home` makes F29, F31 and F32 meaningless; the manager shows "pet at home".
  - Tàn sát v2 does not care.
  - Boss/avoid logic could switch to `home` later (proposals). Not in this version.
- **Show:** the current status from `PET_INFO`, its age, pet HP%, and stamina.

**5. Data / hook.**
- Snapshot: `pet.has`, `pet.status`, `pet.hp`, `pet.hpFull`, `pet.mp`, `pet.mpFull`, `pet.stamina`, `pet.staminaMax`, `pet.power`, `pet.age`.
- `get`: `pet.status`.
- `set`: the algorithm above.
- No RMS.

**6. Value / effort:** medium value (pet training needs `attack`/`defend`), **S**.

---

## 2. F29 Attack when the pet calls (`petcall`)

**1. Mechanics.**
- §0.4: official rule, item 522 [DATA]. The pet idles until the master attacks.
- The legit answer is that **the master attacks something once**, through the normal attack path:
  - Select the skill: `doSelectSkill` sends `SKILL_SELECT(34)` only on change.
  - Attack: `doDoubleClickToObj(mob)` → `doFire` → one `PLAYER_ATTACK_N_P(54)` with one target. The client walks into range itself (GameScr.java:4159-4177, `TANSAT.md` §5.7).
- The charm 522 removes the need. It is bought from an NPC [GUESS: Bà Hạt Mít shop, like other charms].

**2. Predicate.**
- **Within:**
  - The call came from **my** pet (`speakerId == -myId`).
  - The master hits **one mob** through `doSelectSkill` + `doDoubleClickToObj`.
  - At most one hit per call.
  - Calls arrive at most every 10 s [PRIV-N].
- **Outside:**
  - Mode 0 as implemented: a raw `sendPlayerAttack` with no range, MP or animation bookkeeping.
  - Modes 1 and 2:
    - They change the PK flag to 8 (`getFlag(1,8)`).
    - They hit the master's own char or the pet. A stock client cannot target itself.
    - Flag 8 **persists**, which exposes the account to PvP [GUESS: flag 8 = all-vs-all].

**3. Current mod (PetHelper.java:39-68, AutoThread.java:32).**
- The trigger matches any speaker (§0.5).
- Mode 0 calls `findNearestMob()` without a null check; the exception is swallowed (PetHelper.java:45-47, 66).
- `sendPlayerAttack` bypasses `setSkillPaint`, so the client does no MP or stamina bookkeeping.
- The menu-only setter re-opens a menu (TaiptMenu.java:334-352).
- Runs on AutoThread, not the game thread.
- Modes 1/2 never restore the flag.

**4. Best practice.**
- Key `petcall`, choice: `off | mob` (default `mob`). An `outside: self/pet (flag 8)` option is kept for parity, with the outside label and a confirmation.
- **Mode `mob` (within):**
  - On a call from my pet, or on the proactive timer below, run this on the game thread:
    1. Skip the call if Tàn sát v2, TDLT auto-play or `kok`+farm attacked a mob in the last 10 s. The flag is already cleared by those attacks.
    2. Pick the nearest live non-boss mob ≤ 300 px away. If there is none, walk toward the nearest mob, using the `move` setting from MODS §5.
    3. Choose the cheapest available skill on the shortcut bar (skill 1/basic).
    4. `doSelectSkill(skill, true)` → next decision tick `doDoubleClickToObj(mob)`.
    5. Mark "answered".
  - **Proactive keep-alive** (default on): if the master has not attacked for `idleMin` (default 20 min, jitter ±5 min, always below the 30 min [PRIV-N] lower bound), do the same single hit. This avoids the pet idling until it complains.
  - Pause while dead, while `isAutoPlaySuspended`, or during a map load.
- **Mode `self/pet` (outside):** keep the mod's behaviour, but restore the previous flag (`getFlag(1, prev)`) 3 s after the hit.
- **Interactions:**
  - With Tàn sát v2 or TDLT running, the master already attacks constantly. F29 is a no-op there; show "covered by farm".
  - With `kok` in jump mode (the master never attacks), F29 is **required**. The manager auto-suggests it.
  - Mutually exclusive with `cflag` (AutoFlag) only in outside mode.
- **Show:** last call time, last answer time, and the count per session.

**5. Data / hook.**
- New hook listener: store the last `CHAT_MAP` from `-myId` (text + time). Use a small patch at Controller.java:5665-5680, or read `myPetz`/the in-map pet `chatInfo`.
- Snapshot: `pet.callAt`, `pet.answerAt`, `master.lastAttackAt` (set whenever the hook observes a `doFire` or the mod attacks).
- `set`: write `PetHelper.isAttackOnPetCall=false` (disable the mod path) and run the hook implementation. Or, minimally, write `petCallAttackMode` + `isAttackOnPetCall` (`research/f23-f47.md` F29).

**6. Value / effort:** high for pet training, **S**.

---

## 3. F30 Exit when the pet reaches a power goal (`petgoal`, manager-implemented)

**1. Mechanics.**
- Pet power is server-computed and visible only through `PET_INFO.cPower` (Controller.java:2190).
- Logging out is a plain player action (closing the app).
- There is no stock "notify at power".

**2. Predicate.** Always **within**: it reads data the panel shows and then logs out. The only outside part is the mod's 0.8 s poll (§0.1), which this design replaces.

**3. Current mod.**
- `AutoExitOnPetPower.update` (AutoExitOnPetPower.java:9-21) calls `TaiptMidlet.instance.exit()` once `myPetz().cPower >= petPowerExitLimit`.
- **Defects:**
  - A limit of 0, the default with no initializer (HM:32, load HM:830-832), exits at once. So does no pet, because `myPetz()` is a dummy with `cPower=0` (Char.java:6574-6580).
  - `exit()` stops the game loop (`TaiptMidlet.java:41-45`), so the manager hook dies (MODS §2.5).
  - The limit lives in slot RMS `PowerPet`, so the next account in the slot inherits it.
  - There is no freshness check: a stale `cPower` from the previous account in the same JVM is possible only within the same MIDlet, and each login is a fresh classloader (MODS §2.1), so this risk is low.

**4. Best practice (manager owns it; the mod's `out` is always forced off).**
- Per-**account** setting, not per group: `petGoal` (long; 0 = off). A group can carry a default that the account overrides.
- **Hook:** report `pet.power` and `pet.age` (§0.1 throttled poll, 60 s).
- **Manager algorithm (in the SlotController poll):**
  1. Act only if `IN_GAME`, `pet.has`, `pet.age < 120 s`, and `petGoal > 0`.
  2. Require **two consecutive fresh readings** with `pet.power ≥ petGoal`. This guards against a stale or partial packet.
  3. Send `{"mod", farm,0, ts,0, kok,0, tdlt,0}` to stop the spenders, wait for a snapshot, then wait 2 s.
  4. Close the slot through the existing "Thoát" path (DESIGN.md:159). That path also wipes login data.
  5. Persist `account.<i>.petGoalReachedAt` and power. Show "Đệ đủ SM", and **skip the account** in "Đăng nhập tất cả" until the user raises the goal or clears the flag.
- **Options:**
  - `petGoalAction`: `close` (default) or `stopFeatures` (stay online, all farm keys off).
  - The power ETA shown in the manager = (power − power 1 h ago)/h, computed manager-side from snapshots.
- **Failure handling:**
  - No `PET_INFO` reply for over 3 min → status `need:pet info`. Do not exit.
  - No pet → `need:no pet`, and the feature is idle.
- **Interactions:** none in game. The manager must not auto-relogin this account (AutoReconnect is off under the manager).
- **Show:** the power bar (power/goal), ETA and reached-at.

**5. Data / hook.**
- Snapshot: `pet.has`, `pet.power`, `pet.age`.
- Manager: `AccountStore` fields `petGoal`, `petGoalReachedAt`.
- Hook guard: `AutoExitOnPetPower.isEnabled=false` every tick on manager slots (MODS §4 guard).

**6. Value / effort:** high (unattended pet training), **S–M** (the manager side plus the account flag).

---

## 4. F31 Pet Kaioken training (`kok`, mob list, move type)

**1. Mechanics.**
- Community practice is "up đệ": the master stands where the pet can fight strong mobs (`external.md:169`, https://nubagame.com/bai-viet/huong-dan-up-suc-manh-de-tu/).
- [PRIV-N]:
  - The pet in PROTECT or ATTACK fights the **nearest mob within about 300 px of the pet** (`findMobAttack`, Pet.java:920-934).
  - When idle, it moves next to the master every 5–8 s (`moveIdle`, Pet.java:279-291).
  - A pet whose skill 3 is Kaioken uses it on that mob, dashing to it (Pet.java:620-651). Kaioken is a skill-3 roll at 1.5 billion power (external.md, Pet `updatePower`).
- The master's legit actions are walking (`charMove`) and choosing the pet status (§1).
- Teleport is a stock behaviour only under TDLT (`TANSAT.md` §3–4).

**2. Predicate.**
- **Within:**
  - Pet status set via §1.
  - The master **walks** (`charMove` at server `cspeed`) to a spot near the chosen mobs and stays there.
  - Teleport only while `TDLT_ON`, one `charMove` per move.
- **Outside:**
  - The mod's jump mode: ±40 px vertical `charMove` every 1 s forever (AutoKaioken.java:20-33). No stock behaviour emits a periodic 1 Hz vertical jitter; [GUESS] it exists only to keep the master "moving".
  - `teleportTo` sends 2–3 `charMove` per move (HM:974-982).
  - Teleport without TDLT.
  - A* (`AutoMove`) only if it moves faster than `cspeed`. [GUESS: AutoMove walks]

**3. Current mod (AutoKaioken.java:8-80; HM:583-587, 342-349, 725-737).**
- Re-sends `petStatus(1)` while the polled status differs (§1).
- **Mode 0 (jump)** never attacks. Under the official rule (§0.4) the pet stops fighting after 30–60 min unless F29 is on, except, on [PRIV-N] only, through Kaioken's `canAttack` bypass.
- **Mode 1** chases the nearest (listed) mob **every 20 ticks**. The pet already finds mobs within 300 px, so chasing each mob is unnecessary movement.
- The mob list stores **slot indices** (`mobId`), which are valid only for one map, are lost on map change, and are not saved (`research/f23-f47.md` F31).
- Gated by HM:891 (pauses during Xmap/GoBack/sell) and by `!AutoPick.isPicking`.
- Stops when `isAutoPlaySuspended`.

**4. Best practice: "pet training spot".**
- Key `kok` (on/off), plus these parameters:
  - `kokMobs`: mob **template ids**, from `mobs.tsv`. Empty = any non-boss.
  - `kokMove`: `walk` (default) | `teleport (within only under TDLT)` | `jump (outside)`.
  - `kokRadius`: default 200 px, always < 300 (the pet's search radius [PRIV-N]).
  - `kokStatus`: `defend` (default) | `attack`.
- **Algorithm (hook, game thread, a decision every 500 ms, acting only on events):**
  1. Set the pet status per §1. `kok` owns it.
  2. Choose an **anchor**: the ground point that maximises the number of live listed mobs within `kokRadius`. Use the same scoring as Tàn sát v2 §5.3. Tie-break: nearest to the current position.
  3. If the distance to the anchor exceeds `kokRadius/2`, move with `kokMove` (walk = a stock `charMove` stream at `cspeed`). Otherwise stand still.
  4. Re-anchor only when no listed mob is alive within `kokRadius` for 5 s, or when respawns shift the cluster. Hysteresis: the new anchor must have ≥ 2 more mobs.
  5. The master does not attack, so the pet gets the kills and the power. F29 `mob` mode with keep-alive (§2) keeps the pet attacking. The manager enables it automatically with `kok` and shows that.
  6. Pause when the master is dead, or on captcha (`-85`), a map load, or `isAutoPlaySuspended`.
  7. If the pet is dead (in-map pet char absent or HP 0), wait; [PRIV-N] the pet revives after 120 s. Show "pet dead".
- **Mob list persistence:** template ids + map id, stored per account (MODS §4.3 RMS sync, or the manager profile). The hook translates template ids to the live `vMob` each map load.
- **Interactions:**
  - **Mutually exclusive with Tàn sát v2 / `ts`.** The master farming steals kills from the pet. The manager refuses to enable both, or shows "conflict".
  - Pick may run (the pet's drops belong to the master [GUESS]).
  - Beans: F40/F32 (§5) keep the master and pet alive. One master bean also feeds the pet (§0.2).
  - TDLT is not needed. If `TDLT_ON`, the stock auto-play would make the master attack. With `kok` on, set `GameScr.isAutoPlay=false` (the same as the player pressing a move key, GameScr.java:2957-2959) → within.
- **Show:** anchor (x, mob count), pet status, pet HP%, pet power and the power/h (from §3).

**5. Data / hook.**
- Snapshot: `kok.anchor`, `kok.mobs`, `pet.*`.
- `get/set`:
  - `AutoKaioken.autoKaioken` stays **off**; the hook runs its own loop.
  - Alternatively, for minimal effort, use the mod: write `kaiokenMode=1`, `kaiokenTargetMode`, `kaiokenMoveType`, and fill `targetMobIds` with slot ids computed from template ids at each map load.

**6. Value / effort:** medium; the "pet training" groups need it. **M** for the hook loop, **S** for the mod-backed minimal version.

---

## 5. F32 Pet bean buff (`petbean`) and F40 Master bean buff (`masterbean`)

These are one design, because one bean heals both the master and the pet (§0.2).

**1. Mechanics.**
- Manual eating: space key or HUD → `doUseHP`, 10 s client cooldown (§0.2).
- Stock automatic eating: only under TDLT, at master HP or MP ≤ 20% (GameScr.java:4687-4689).
- The pet asks for a bean by chat "Sư phụ ơi cho con đậu thần" when out of MP or stamina [PRIV-N Pet.java:566-586, PRIV-K external.md:167]:
  - On [PRIV-N] the **server itself** eats a master bean.
  - On [PRIV-K] only with a charm. Otherwise the player answers by eating a bean manually.

**2. Predicate.**
- **Within:**
  - (a) `TDLT_ON` **and** the master is at HP or MP ≤ 20% (exactly the stock rule), through `doUseHP`.
  - (b) The pet's bean request chat from `-myId` within the last 10 s → one `doUseHP`. This answers the game's own request, like a player pressing space.
  - (c) Manual-equivalent single use on a manager command.
- **Outside:**
  - Eating on other thresholds without TDLT.
  - Time-based eating (F40 mode 2).
  - Eating on pet stamina % without a request.
- These are packet-identical but not stock-triggered. The client's 10 s cap still applies, so the cadence never exceeds stock.

**3. Current mod.**
- **F40 `AutoMasterBean`** (AutoMasterBean.java:17-36):
  - Mode 1: absolute HP/KI thresholds (`masterBeanHp/Ki`, default 1000).
  - Mode 2: eats every `masterBeanDelay` ms with no condition. It is effectively 1 per 10 s because of `doUseHP` (§0.2), about 360/h.
- **F32 `AutoPetBean`** (AutoPetBean.java:23-40):
  - Absolute HP/KI thresholds on `myPetz()`, which is stale between polls (§0.1).
  - Stamina % divides by `cMaxStamina`, which is 0 before the first `PET_INFO`. The exception is swallowed.
  - Inverted flag: `petBeanMode` 0 = on.
- Both run on AutoThread (AutoThread.java:38-39), off the game thread. `doUseHP` touches `lastUsePotion` and UI effects.
- Settings in slot RMS `Setup_Char`, 8 fields (`research/f23-f47.md` F32/F40). The form `parseInt`s outside its try block (BuffDauSetupForm.java:37-43).
- Absolute thresholds do not transfer between accounts of different power.

**4. Best practice: a single `BeanKeeper` in the hook.** The mod flags stay off: `masterBeanMode=0`, `petBeanMode=1`.
- **Parameters** (per group, as percentages):
  - `masterHpPct`: default 20, the stock value.
  - `masterMpPct`: default 20.
  - `petHpPct`: default 0 = off. Uses the in-map pet `cHP/cHPFull`, so no poll is needed.
  - `petOnRequest`: default on.
  - `reserve`: default 5. Never eat the last N beans, so they stay for emergencies and for donation (§7).
  - `maxBeansPerHour`: default 60.
  - `mode2Interval`: off by default; exposed only as "outside".
- **Algorithm (game thread, every 500 ms):**
  - `trigger = (masterHP% ≤ masterHpPct || masterMP% ≤ masterMpPct) || (petOnRequest && petAskedWithin10s) || (petHpPct>0 && inMapPet.hp% ≤ petHpPct)`.
  - Then, if beans in the bag > `reserve`, the hourly budget is not exhausted, and the master is alive and not stoned, blind or held, call `GameScr.gI().doUseHP()`. It enforces the 10 s cooldown itself.
  - Under Tàn sát v2 or TDLT, **BeanKeeper is the only bean eater**. Tàn sát v2 §5.7 "ăn đậu" calls BeanKeeper. The stock auto-play bean step runs only when the stock loop runs, which Tàn sát v2 disables (TANSAT §6). So nothing double-eats.
  - **On [PRIV-N]-like servers:** if the hook sees a "Cám ơn sư phụ" reply or a bean count drop within 1 s after the pet's request with no hook action, the server auto-feeds. Then auto-disable `petOnRequest` for the session and show "server feeds pet" [GUESS heuristic].
- **Out of beans:**
  - Under `TDLT_ON`, send `requestPean()` every 12 s like stock (GameScr.java:4675-4686). Within.
  - Also trigger F47 request/harvest (§7) if those keys are managed.
  - Report `need:beans`.
- **Mimicry:** the stock `doUseHP` path (effects, sound, 10 s cooldown). No direct `useItem`.
- **Limits:** beans are a consumable that is easy to replace (tree). The `reserve` and per-hour cap stand in for the MODS §5.1 "per-session cap" (count in `spend.bean`).
- **Show:** beans in bag/box, beans eaten per hour, last trigger reason, and `within`/`outside` per the predicate.

**5. Data / hook.**
- Snapshot: `bean.bag`, `bean.box` (from `arrItemBox` when known), `spend.bean`, `bean.lastReason`, `pet.askAt`.
- `set`: write the mod fields off; BeanKeeper parameters live in the hook (they are not mod RMS, so there is no `Setup_Char` staleness).
- Minimal alternative (mod-backed): write all 8 `Setup_Char` fields + TextFields (`research/f23-f47.md` F32). It keeps the absolute-threshold and stale-pet-data defects.

**6. Value / effort:** high (survival for every farm group), **S** (BeanKeeper about 80 lines).

---

## 6. F46 Auto TDLT purchase (`tdlt`)

**1. Mechanics.**
- Item 521, icon 4387 [DATA items.tsv:523]. Using it toggles the effect [PRIV-A, `tansat-tdlt-drops.md` §1]:
  - On takes `min(option1, 533)` minutes from **the used item**.
  - Off returns the remainder to the item.
- Sold by NPC 39 Santa [DATA npcs.tsv:41] on map 5.
- **Stock purchase sequence [SRC]:**
  1. Walk to the NPC.
  2. Tap the NPC → `openMenu(39)`.
  3. Server `OPEN_UI_CONFIRM` sends the option strings → `GameScr.createMenu` (Controller.java:4680-4697).
  4. The player picks the shop option → `confirmMenu(39, idx)`.
  5. Server `SHOP(-44)` fills `Char.myCharz().arrItemShop[tab][i]` with `buyCoin/buyGold` (Controller.java:3880-3935).
  6. Tap the item → the "Ngọc" button → `buyItem(1, 521, 0)` with a "please wait" dialog (Panel.java:5409-5412).
  7. Server `ITEM_BUY(6)` sends `xu, luong, luongKhoa` and closes the dialog (Controller.java:4593-4600).
  8. **One buy per server reply.**
- Price and minutes per item are server data. The client learns them only from `SHOP`. No public price was found (`tansat-tdlt-drops.md` §1).

**2. Predicate.**
- **Within:**
  - Using 521 from the bag. One `useItem` when the effect is absent, as a player does.
  - Each single purchase is a stock action.
- **Outside:**
  - **Automated purchasing** (no stock automation exists; it spends gems without a human).
  - Teleporting to Santa or across maps when not `TDLT_ON`.
  - Blind buys without the shop open.
- The design below keeps every packet stock-shaped. It is flagged outside because it is automation that spends gems.

**3. Current mod (AutoTDLT.java:17-161; HM:210-221, 909-911; `tansat-tdlt-drops.md` §2).**
- Requires `gb`. Runs every 30 ticks outside the HM:891 gate.
- **Buys on a separate thread:** `Service` calls and `Thread.sleep` off the game thread (AutoTDLT.java:17-61).
- Sends `openMenu(39)` + `confirmMenu(39,0)` **blind**: option index 0 is assumed to be the shop. Then it waits 1 s and fires `buyItem` × `min(gems, tdltTimes)` every 300 ms, without waiting for `SHOP` or `ITEM_BUY` (AutoTDLT.java:31-40).
  - The count is capped by the **gem count, not gems ÷ price**.
  - It counts `luong + luongKhoa` (Char.java:2702-2704), and it is unknown which one the shop accepts.
- `teleportTo` to Santa sends 2–3 `charMove` (AutoTDLT.java:24, HM:974-982).
- The refill loop repeats until `minutesLeft > tdltMinutes`. With `tdltMinutes ≥ 533` that never holds, so it buys until gems run out.
- Off→on toggle steps 1–3 (AutoTDLT.java:122-158) assume the time pools. [PRIV-A] time is per item, so toggling with a **different** bag slot may not add the new item's minutes [GUESS].
- Effect expired in the farm map with no 521 → it never refills; the account idles (:79-85).
- The refill also starts outside the farm map whenever the effect is absent (`i == -1 ≤ tdltMinutes`).
- Disabling leaves `isRefilling` stuck, which freezes GoBack (GoBack.java:32,40).
- `Setup_AutoTDLT` byte/int bug: `tdltTimes` reverts to 1 (AutoTDLTSetupForm.java:33-34 vs 82-83).
- Forces `GameScr.isAutoPlay` on and off by map (:67-77). This fights Tàn sát (`tansat-tdlt-drops.md` §3).

**4. Best practice: `TdltKeeper` in the hook.** The mod `tdlt` is always off on manager slots, and `gb` is not required.
- **Model: "use from stock, refill stock".** It mirrors a player who keeps a few 521 in the bag and uses one when the old one expires. No off/on toggling.
- **Parameters:**
  - `tdltUse`: on/off. Auto-use 521 when the effect is absent → within.
  - `tdltBuy`: on/off. Buying → outside, requires the §5.1 confirmation.
  - `minStock`: default 1. The target count of 521 in the bag.
  - `refillAtMin`: default 30. Refill when the bag stock is below `minStock` and the effect has ≤ this many minutes left. Clamped to 1–500, so it can never exceed the 533 cap.
  - `maxBuysPerSession`: default 2.
  - `maxGemsPerSession`: default 0 = "price × maxBuys, after the price is known".
- **Use step (within):**
  - In the farm map, when the effect is absent and the bag has 521, call `useItem` on it once.
  - Wait up to 10 s for `ITEM_TIME` icon 4387.
  - After 3 failures, report `need:server refused`.
- **Buy state machine (game thread, one action per state, each state with a timeout; on timeout retry once, then abort to `need:<state>`):**

| State | Action | Exit condition |
|---|---|---|
| `TRAVEL` | `XMap.start(5)` (Xmap uses waypoints/NPC transport like a player) | map 5 loaded |
| `WALK` | walk to Santa (`charMove` stream at `cspeed`; teleport only if `TDLT_ON`, one packet) | within 40 px of NPC 39 |
| `OPEN` | `npcFocus = santa; openMenu(39)` | `OPEN_UI_CONFIRM` menu shown (≤ 5 s) |
| `PICK` | find the option whose caption contains "Cửa hàng" (case/diacritic-insensitive) in `GameCanvas.menu`; `confirmMenu(39, idx)`. No match → abort `need:santa menu` | `SHOP(-44)` received (≤ 5 s) |
| `VERIFY` | find 521 in `arrItemShop`, typeShop 0, `buyGold > 0`; record `price`. Not found → abort `need:521 not sold` | — |
| `BUY` | if `luong ≥ price` (unlocked gems; `luongKhoa` only after one observed purchase proves the server accepts it) and caps allow: one `buyItem(1,521,0)` | `ITEM_BUY` reply **and** bag count of 521 +1 (≤ 5 s); gems dropped by `price` → `spend.tdlt += price`. Reply with no change → abort `need:server refused` |
| `NEXT` | wait 0.8–1.5 s (human re-tap); loop to `BUY` while `bag521 < minStock` | stock met / cap hit |
| `CLOSE` | `Menu.closeAll`/close panel | — |
| `RETURN` | Xmap back to the saved farm map + zone (manager farm spot, not `GoBack.savedMapId`) | farm map loaded |

- **Triggers:**
  - Buy when `tdltBuy && bag521 < minStock && (effect absent || minutesLeft ≤ refillAtMin)`.
  - Also buy on the first apply if the effect is absent and the bag is empty. This fixes the "idle in farm map" bug.
  - Never buy while the price is unknown **and** `maxGemsPerSession` is 0. On the first run, buy only 1, then show the price to the user.
- **Limits (MODS §5.1):**
  - Confirm on save/apply.
  - Per-session caps on buys and on gems.
  - Hitting a cap disables `tdltBuy`, reports `need:limit`, and lets `tdltUse` continue.
  - Log every purchase.
- **Interactions:**
  - Tàn sát v2 pauses during `TRAVEL..RETURN` and resumes after (TANSAT §6).
  - The stock auto-play is kept off while Tàn sát v2 runs. Without Tàn sát v2, `tdltUse` alone gives the stock TDLT experience: set `GameScr.isAutoPlay=true` once in the farm map, as a click on a mob does (GameScr.java:4102) → within.
  - BeanKeeper (§5) owns beans.
  - `ahs`: none.
  - **No `gb` dependency.** The farm spot is owned by the manager/TANSAT.
- **Account switch:** all state is in the hook's per-MIDlet statics (MODS §2.1), so it resets with the new MIDlet. The session caps reset at login.
- **Show:** minutes left, bag stock, price, gems before and after, buys this session out of the cap, the state-machine state, and the last `need:`.

**5. Data / hook.**
- Snapshot: `tdlt.min` (ItemTime 4387 minute, -1 if absent), `tdlt.stock`, `tdlt.price`, `tdlt.state`, `spend.tdlt` (gems), `tdlt.buys`, `gems.luong`, `gems.luongKhoa`.
- Guard: `AutoTDLT.isEnabled=false; isRefilling=false; refillDone=false; step=0` on manager slots.
- Commands: `{"tdlt.buyNow", n}` for a one-off manual purchase through the same machine, still under the caps.

**6. Value / effort:** medium (TDLT enables within-mechanics teleport for Tàn sát v2, TANSAT §3) but it spends gems. **M** (state machine + menu/shop readers).

---

## 7. F47 Bean request / donate / harvest (`xindau`, `chodau`, `thudau`)

**1. Mechanics.**
- **Request (xin đậu):**
  - Clan panel button → `clanMessage(1, null, -1)` → `CLAN_MESSAGE(-51)` (Panel.java:3153-3154).
  - The server posts a type-1 clan message `recieve/maxCap` (Controller.java:115-171).
  - [PRIV-N] `ClanService.askForPea` (ClanService.java:468-488): once per **5 min** per member ("Vui lòng chờ … nữa"), `maxDonate = 5`.
- **Request (auto-play):** `REQUEST_PEAN(-114)` from the stock auto-play (§0.3). [PRIV-N] treats it as a no-op (`WorldCombatCommandHandler`, `case -114`). The official server's behaviour is unknown.
- **Donate (cho đậu):**
  - Tap a clan request whose `playerId != me` and `recieve < maxCap` → `clanDonate(msgId)` (`CLAN_DONATE(-54)`) (Panel.java:3256-3258, 5449).
  - [PRIV-N] `ClanService.clanDonate` (ClanService.java:183-223): the bean is taken from the **donor's box (rương)**, not the bag. The receiver must be online. No self-check exists server-side; the stock client prevents self-donation.
- **Harvest (thu đậu):**
  - Tap the tree (NPC 4, `MagicTree`) → `magicTree(1)` (MagicTree.java:74-77; Service.java:174).
  - Server `-34` type 1 sends the menu strings → `Command 888392` → `menu(4, selectedIndex, 0)` (Controller.java:4237-4249; GameCanvas.java:432-433).
  - Type 2 confirms the harvest (Controller.java:4251-4257).
  - [PRIV-N] menu (MagicTree.java:135-160):
    - Not upgrading: `[0]"Thu\nhoạch"`, `[1]` upgrade (gold), `[2]"Kết hạt nhanh N ngọc"` (when not full).
    - **Upgrading: `[0]"Nâng cấp nhanh N ngọc"`**, `[1]` cancel upgrade.
  - Harvest overflow goes to the box (`addPeaHarvest`, MagicTree.java:316-327).
- The tree is in the home map, `gender + 21` (21–23).
- TDLT's description includes "thu hoạch đậu" (§0.3).

**2. Predicate.**
- **Request:**
  - `requestPean()` under `TDLT_ON` with no bean in the bag, at most every 12 s → **within** (stock).
  - Clan request automation → **outside** (no stock automation). It is packet-identical and kept at ≥ 300 s.
- **Donate:** automation → **outside**. Each donation is a stock action, but there is no stock automation, and beans are given away.
- **Harvest:**
  - Under `TDLT_ON`, via the stock `magicTree(1)` → menu path → **within** (the item text promises harvesting).
  - Otherwise outside, packet-identical.
  - The mod's blind 3-packet path is outside in all cases.

**3. Current mod (AutoPean.java; HM:933-943).**
- **Request:** `clanMessage(1)` every 301 s unconditionally (:72-80). It runs even without a clan, even with a full bag, and even while its own request is still open.
- **Donate:**
  - Every 20 ticks (about 0.8 s) donates to the first request with `recieve != maxCap` (:82-90).
  - Uses `playerName != cName`, a **reference** comparison that is always true, so it donates to its own request. Stock uses `playerId != charID`.
  - Does not wait for the reply, so up to about 6 donations can go out before the count updates.
  - Has no box check (the server needs beans in the **box** [PRIV-N]).
  - Has no cap.
- **Harvest (:9-70), only in maps 21–23:**
  - Opens the chest NPC by name ("rương") each 100 ticks until `arrItemBox` is set.
  - Moves bag beans into the box until the box has ≥ 30 (`getItem(1, j)` = `BAG_BOX`, gameplay.md §3.4). Note: this is what makes donating work.
  - With bag < 20 and `currPeas > 0`, sends **`openMenu(4)` + `menu(4,0,0)` + `confirmMenu(4,0)` in the same tick**. This is not the stock `magicTree(1)` path. Index 0 is assumed to be "Thu hoạch".
  - It does not check `MagicTree.isUpdate`. **[PRIV-N] while upgrading, index 0 is "Nâng cấp nhanh N ngọc" → it can spend gems.** The blind `confirmMenu(4,0)` can also confirm any pending tree dialog ("OK" is index 0 of the upgrade confirm, MagicTree.java:190-198) → gold [PRIV-N; GUESS whether it reaches that state].

**4. Best practice.**
- **`xindau` (outside):**
  - Send only if `clan != null` and bag beans < `askBelow` (default 10).
  - Do not send while my newest type-1 message has `recieve < maxCap` and is younger than 5 min.
  - Interval: 300 s + jitter 0–120 s.
  - If the server replies "Vui lòng chờ", parse the wait and back off.
  - Under `TDLT_ON`, BeanKeeper's stock `requestPean` (within) runs as well.
- **`chodau` (outside, gives away beans):**
  - Donate only to requests with `playerId != Char.myCharz().charID`.
  - Option `onlyManagedAccounts` (default **on**): the request's `playerId` belongs to an account in the manager. This needs the manager to pass the charIds it knows.
  - Box beans must be > `boxReserve` (default 10).
  - One donation per request at a time; wait for the `recieve` increment (≤ 5 s) or for removal.
  - At most 1 donation per 2–4 s.
  - `maxDonatePerSession`: default 20, counted in `spend.donate`.
- **`thudau`:**
  - Act only in the home map (`gender+21`), when `!magicTree.isUpdate`, `currPeas > 0` (or `== maxPeas` if the option "only when full" is set), and the bag has room.
  - Stock path:
    1. Walk to the tree.
    2. `npcFocus = tree; magicTree(1)`.
    3. Wait for the `-34` type 1 menu.
    4. Pick the index whose caption normalises to "thu hoạch".
    5. `menu(4, idx, 0)`.
    6. Wait for type 2.
  - **Never** select an option containing "ngọc", "nâng cấp" or "kết hạt". Never send `confirmMenu` for the tree.
  - Box top-up for donating (bag → box) is optional (`boxTarget`, default 0 = off), uses the stock box panel action, one `getItem(BAG_BOX, i)` per 1–2 s, and runs only when the box is already open from a user action or the hook opened the chest NPC.
  - The account is not normally in the home map while farming. Options: `harvestOnVisit` (default; harvest whenever the account passes home, for example after death, since GoBack returns via home) or `harvestTrip` (Xmap home every N hours when the tree is full, then return; outside, M effort).
- **Interactions:**
  - BeanKeeper (§5) consumes beans. `xindau`/`thudau` supply them.
  - Donating competes with the pet/master supply. The `reserve` values protect it.
  - Tàn sát v2 pauses during a harvest trip.
- **Show:** bag/box beans, tree `currPeas/maxPeas` and countdown (from the last `-34` type 0 data, `gameplay.md` §6.5), last request plus its `recieve/maxCap`, and donations this session.

**5. Data / hook.**
- Snapshot: `bean.bag`, `bean.box`, `tree.peas`, `tree.max`, `tree.sec`, `tree.upgrading`, `clan.id`, `bean.reqAt`, `bean.reqRecv`, `spend.donate`.
- Guard: `AutoPean.isAutoRequest/isAutoDonate/isAutoHarvest=false` on manager slots; the hook implementation replaces them.
- Minimal mod-backed alternative: `xindau` only (read the field, toggle if different). Do **not** use the mod's `thudau` or `chodau` (gem/gold risk, self-donation).

**6. Value / effort:**
- `xindau`: medium value, S.
- `thudau`: medium value, S for `harvestOnVisit`, M for `harvestTrip`.
- `chodau`: low–medium value (multi-account clan bean sharing), S.

---

## 8. Open questions / to verify in game (test account)
1. Santa menu captions and the shop tab with 521. Record the `SHOP(-44)` payload: price, whether `luongKhoa` is accepted, and minutes per item.
2. Whether `-114 REQUEST_PEAN` does anything on the official server (watch the bag after it is sent).
3. Whether the official server auto-feeds the pet on its bean request (as [PRIV-N] does) or waits for the master.
4. The official `doesNotAttack` interval, and whether any master attack, including a raw `sendPlayerAttack`, clears it.
5. Tree menu captions on the official server while upgrading. This confirms the gem risk in the mod's `thudau`.
6. Whether 521 minutes pool across items on the toggle (decides whether "stock" vs "toggle-merge" matters).

---

## Summary

| key | feature | within-mechanics predicate | best-practice summary | effort |
|---|---|---|---|---|
| `petmode` | Pet status (follow/defend/attack/home) | value 0–3, one `PET_STATUS` per change, only if `PET_INFO.petStatus` differs; never 4/5 | single owner (`kok` > `petmode`); verify via the next `PET_INFO`; re-send at most once per 60 s; throttled `petInfo` poll at 60 s replaces the mod's 0.8 s poll | S |
| `petcall` (F29) | Attack when the pet calls | call from **my** pet (`-myId`); one stock attack on one mob (`doSelectSkill`+`doDoubleClickToObj`); modes self/pet (flag 8) = outside | answer with one stock hit; proactive keep-alive hit every 20±5 min; no-op while farming; fix the any-speaker trigger | S |
| `petgoal` (F30) | Stop at pet power | always within (reads `PET_INFO`, logs out) | manager-owned per-account goal; 2 fresh readings ≥ goal → stop features → close slot via "Thoát"; mark account, skip in log in all; mod `out` forced off | S–M |
| `kok` (F31) | Pet Kaioken training | pet status via §1; master **walks** to an anchor ≤ 200 px from listed mobs; teleport only under `TDLT_ON`; jump mode / 3-packet teleport = outside | anchor that maximises listed mobs (template ids), hold position, re-anchor with hysteresis; F29 keep-alive auto-on; exclusive with Tàn sát | M (S mod-backed) |
| `petbean` + `masterbean` (F32/F40) | Bean buff | `TDLT_ON` and master HP/MP ≤ 20%, or answering my pet's bean request; always via `doUseHP` (10 s cap); timer or other thresholds = outside | one BeanKeeper (percentages, in-map pet HP, on-request, reserve, beans/h cap); the only bean eater under Tàn sát v2/TDLT; `requestPean` when empty under TDLT | S |
| `tdlt` (F46) | Auto TDLT use/purchase | using 521 when the effect is absent = within; automated buying = outside (spends gems) | "use from stock, refill stock"; game-thread state machine TRAVEL→WALK→OPEN→PICK("Cửa hàng")→VERIFY(521, price)→BUY one per `ITEM_BUY` reply→RETURN; caps on buys and gems; no `gb`; fixes the infinite-buy, idle and stuck-lock bugs | M |
| `xindau` (F47) | Clan bean request | `requestPean` under `TDLT_ON` (stock) = within; clan request automation = outside | only in a clan, when beans < 10 and no open request; ≥ 300 s + jitter; honour the server wait | S |
| `chodau` (F47) | Clan bean donate | outside (gives beans, no stock automation) | `playerId != me`, optionally only managed accounts, box reserve, wait for the `recieve` increment, session cap | S |
| `thudau` (F47) | Tree harvest | under `TDLT_ON` via the stock `magicTree(1)` → menu path = within (item 521 text); otherwise outside; mod blind path = outside and can spend gems | stock path, pick by caption "Thu hoạch", skip if upgrading, never `confirmMenu`; harvest on visit to home; optional harvest trip | S / M |
