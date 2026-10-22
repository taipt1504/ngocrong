# TDLT, Tàn sát and drops: research for a farming optimiser

Paths are relative to `src/dragonboy250/java/nro/` unless stated. "HM" = `TaiptMod.java`.
Tags: **[SRC]** verified in this client. **[PRIV-A]** private server https://github.com/duanngohuu/NRO (files `UseItem.java`, `Mob.java`, `ItemMap.java`, read via GitHub; line numbers refer to that repo, default branch, 2026-10). **[PRIV-K]** NroKimKan, as quoted in `docs/research/external.md`. **[GUESS]** inference.
Private servers are not the official server. Treat their numbers as plausible models only.

## 1. What TDLT is

### Item
- 521 "Tự động luyện tập", type 27, icon 4387 (`docs/research/data/items.tsv:523`).
- Description: "auto train, eat beans, harvest beans, and use the shortcut-bar skills from the longest cooldown to the shortest".
- Variants 1523 and 1524 ("Tự động luyện tập 2/3") use the same icon (`items.tsv:1525-1526`). They exist only in some private forks [PRIV].
- Item option 1 is "Thời gian sử dụng # phút" (`item_options.tsv`). The item stores its remaining minutes in this option.
- The mod has an unused reader for it: `AutoTDLT.getOption1Param` (`AutoTDLT.java:163-171`).

### Purchase
- Sold by NPC 39 "Santa" (`npcs.tsv`) on map 5 "Đảo Kamê".
- The mod's buy path:
  - `openMenu(39)`
  - `confirmMenu(39,0)`
  - `buyItem(1, 521, 0)` (`AutoTDLT.java:31-38`)
- `buyItem` type 1 is the "Ngọc" (gem) button of a typeShop-0 shop (`docs/research/gameplay.md` §3.8, Panel 3001).
- The wire packet is `ITEM_BUY(6)`: `byte type, short id`. The quantity is ignored (`Service.java:377-383`).
- **Price in gems and minutes per purchase are NOT in the client.** The shop list comes from the server (`SHOP -44`).
- Web search found no public price. Community mod pages only confirm that "TĐLT costs gems": https://nrovs3.blogspot.com/2022/05/nro-mod-ay-la-ban-mod-hoan-toan-mien.html and https://ai-hay.vn/cac-lenh-cua-ngoc-rong-online-pN1UmIwm86i.
- To get the price, open the Santa shop once and read `buyGold` for 521 from the `SHOP(-44)` payload.

### Mechanism: a server-granted, client-side auto-play
- **Server side [PRIV-A]** (`UseItem.useTDLT`, `UseItem.java:844-875`). Using 521 **toggles** the effect:
  - **Off → on:**
    - Sends `-116 AUTOPLAY` with byte 1.
    - Takes `min(option1, 533)` minutes out of the item.
    - Adds ItemTime icon 4387 for that many seconds. The client receives this as `ITEM_TIME(-106)`.
  - **On → off:**
    - Sends `-116` with byte 0.
    - Puts the remaining time back into option 1.
    - Removes the icon.
  - At login, the server re-sends `-116` 1 if 4387 is still active (`ext` `src/server/Controller.java`, GitHub search hit).
  - In this fork, expiry does not send `-116` 0. `canAutoPlay` would stay true until relog [PRIV-A, GUESS for official].
- **The 533-minute cap fits the wire format [SRC].** `ITEM_TIME` seconds is a signed short (`Controller2.java:454-463`), so the maximum is 32767 s ≈ 546 min.
- **Client side [SRC]:**
  - `-116` sets `GameScr.canAutoPlay` (`Controller2.java:403-404`).
  - `canAutoPlay` also adds "Chức năng auto" to the account menu (`Panel.java:4271-4287`). That panel only contains auto-revive (`Panel.java:31,4705`).
- **All attacking is done by the client** (`GameScr.java:4652-4788`). It runs every 20 ticks (about 0.8 s at about 25 fps; `gameplay.md:1685`) when `isAutoPlay && canAutoPlay && !isAutoPlaySuspended`, and the character is not charging and has `statusMe` other than 14 or 5. Each run:
  - If the bag has no bean (type 6), it sends `requestPean()` (-114). This happens only when `tick%150==0` inside the `%20` block, so effectively every 300 ticks (about 12 s).
  - If HP or MP ≤ 20%, it calls `doUseHP()` (client bean cooldown 10 s, `GameScr.java:1393-1407`).
  - If there is no `mobFocus`, it **teleports**: it sets `cx/cy` to the position of the **first** live mob in `vMob` order (not the nearest), then sends `charMove()`.
  - It picks the shortcut skill with the largest `coolDown` that it can afford in MP.
    - Excluded: templates 10, 11, 14, 23 and 7, and `isSkillSpec` on touch.
    - Then it calls `doSelectSkill` and `doDoubleClickToObj`.
    - That path sets `auto=10` and calls `doFire`, so the normal attack path runs with the client cooldown, MP and stamina bookkeeping (`Char.java:1436-1450`).
  - **It does not pick up items.** The only pick help is the stock `searchFocus`, which skips non-gold items when `auto!=0` and the bag is full (`Char.java:5250-5268`).
- **How `isAutoPlay` changes:**
  - Set to true by a click or fire on a mob (`GameScr.java:4102`).
  - Set to false by any move key or tap-to-move (`GameScr.java:2957-2959, 3424-3610, 3952`).
  - Cleared on `UPDATE_VERSION` (`Controller.java:277-278`).
  - **When a player attacks you while auto-play is on:** the client sends `requestChangeZone(-1)` and sets `isAutoPlaySuspended=true` (`Controller.java:3316-3321`). The suspension is cleared by the next `loadCurrMap` (`Controller.java:652`).
- **Answers:**
  - It is not offline training. It is not server-side combat. [PRIV-A + SRC]
  - It does keep attacking, but only while the client runs and auto-play is on.
  - The client must send the movement (teleport `charMove`) and the attacks.
  - Drops and exp are normal kill and damage rewards. There is no special TDLT reward [GUESS: no TDLT bonus found in PRIV-A `Mob.java`].
  - The stamina, MP and bean limits all still apply.
- **Duration:** whatever minutes the item holds. Each activation is capped at 533 min [PRIV-A]. The client shows minutes left as `ItemTime(4387).minute` (`AutoTDLT.java:12-15`).

## 2. The mod's Auto TDLT (F46, chat `tdlt`)

### Enabling and timing
- Gate: `GoBack.isEnabled` must be on (HM:210-221). On/off is not persisted.
- Ticked every 30 game ticks (HM:909-911). It runs **outside** the `!XMap.isRunning && !GoBack.isGoingBack && !AutoSellItems.isActive` gate that pauses Tàn sát (HM:891).

### `update()` (`AutoTDLT.java:64-161`)
- `i` = minutes left on icon 4387, or -1 when the icon is absent. `flag = i != -1`.
- **Auto-play control:**
  - Forces `GameScr.isAutoPlay=false` while refilling (:67-69) or when outside `GoBack.savedMapId` (:71-74).
  - Forces `isAutoPlay=true` in the saved map when TDLT is active (:75-77).
  - So with `tdlt` on, the mod keeps the **game's** auto-play running.
- **Re-activation:** if the effect is absent, there is no refill, and the account is in the saved map, it uses 521 from the bag every 50 ticks (:79-85).
- **Refill trigger** (:87-99): `!isRefilling && i <= tdltMinutes && checkLuong() > 0`.
  - `checkLuong` = `luong + luongKhoa` (`Char.java:2702-2704`).
  - On trigger it sets `isRefilling`, stops `auto` and auto-play, saves the map if unset, and calls `XMap.start(5)`.
- **In map 5** (:101-158), with a 5 s gap between actions:
  - **step 0:**
    - If `i > tdltMinutes`, set `isRefilling=false` and `refillDone=true`, then stop.
    - Otherwise `startBuyThread()`, which is debounced at 2 s and blocked while `isBuying`.
  - **Buy thread** (:17-54): it teleports to Santa, opens the menu, confirms option 0, and waits 1 s. Then it sends `buyItem(1,521,0)` × `min(checkLuong(), tdltTimes)` with 300 ms between buys, then sets step = 1.
    - The count is capped by the **gem count**, not by price ÷ gems.
  - **steps 1 to 3:** use 521 to turn the effect off, which returns the time to the item [PRIV-A]. Use it again to turn it on with the new total. Then go back to step 0.
- **The loop repeats until `i > tdltMinutes`**, so each refill buys `tdltTimes` items per round until that holds.
- **Return to the farm:** `GoBack` waits while `isRefilling` (`GoBack.java:32,40`). It Xmaps back when `refillDone` is set (`GoBack.java:39-67`).

### Bugs and hazards
- **`Setup_AutoTDLT` byte/int bug.** Save writes `writeInt(minutes); writeByte(times)` (`AutoTDLTSetupForm.java:33-34`). Load reads `readInt(); readInt()` (:82-83). The EOF exception is swallowed, so `tdltTimes` is 1 after every restart. Minutes do load.
- **Infinite buy risk [GUESS from PRIV-A cap].** If `tdltMinutes ≥ ~533`, then `i > tdltMinutes` can never hold. The mod keeps buying until gems run out.
- **Starts with an empty bag.** The default is 60 minutes, so a refill happens as soon as fewer than 60 minutes are left. If the effect expires **while in the saved map** and no 521 is in the bag, branch :79 only tries to use the item. It never refills, so the account sits idle [SRC logic].
- **Nothing clears the refill state.** Disabling does not reset `isRefilling`. A stuck true value freezes GoBack and forces auto-play off (see `docs/control-manager/research/f23-f47.md` F46).

### Cost per hour
- Formula: `60 / minutesPerItem × gemPrice`, **both unknown** (server shop data).
- With default settings, a top-up happens once the time left drops to 60 minutes or less. One activation lasts at most about 533 minutes, so the effect is never "saved" beyond about 8.9 h.

## 3. How TDLT and Tàn sát interact today

### Scheduling [SRC]
- HM `update()` runs **at the start of** `GameScr.update` (`GameScr.java:4647`). The native auto-play block follows at :4652.
- Tàn sát (`AutoTanSat.update`, HM:891-893) and native auto-play both run on `gameTick % 20 == 0`, so **both run in the same frame**. Tàn sát runs first.

### Neither blocks the other, but they fight
- **Tàn sát** sets `mobFocus` to the nearest mob matching its filters (`AutoTanSat.java:324-340`).
  - It moves or teleports to it.
  - It sends the attack directly with `Service.sendPlayerAttack` (`:429-443`). This bypasses `setSkillPaint`, so the client does no MP or stamina deduction. The server still applies them and sends -68.
- **Native auto-play**, in the same frame, sees a non-null `mobFocus` and keeps it. It does not teleport. It then `doSelectSkill`s the **largest-cooldown** skill and fires through `doFire`.
- **Result:**
  - Two attack streams on one target.
  - Skill selection ping-pongs: Tàn sát re-selects its own skill whenever `skill2 != myskill` (`:425-427`).
  - Each switch sends `Service.selectSkill` and resets `auto=0` (`GameScr.java:5231-5238`).
  - There are extra `SKILL_SELECT` packets, and the native auto loses `auto` re-fires.
  - Cooldowns are shared per `Skill` object, so they do not stack beyond the server cooldown [GUESS: the server enforces its own cooldown].
- **Movement:**
  - With Tàn sát on, native auto-play almost never moves, because `mobFocus` is set. Tàn sát's movement is the real one.
  - Native auto-play's teleport to the "first mob in `vMob`" is worse than Tàn sát's nearest-mob choice plus its zone, range and stuck logic.
  - So Tàn sát movement is **not redundant**. It is the better targeting.
- **Blocking paths:**
  - `isAutoPlaySuspended` (being PK'd while auto-play is on) also stops Tàn sát (`AutoTanSat.java:288`) until the next map load.
  - TDLT refill calls XMap, which pauses Tàn sát, KOK and pick (HM:891).
  - Auto-pick pauses Tàn sát while `isPicking` (`AutoTanSat.java:287`).
  - Move keys or taps clear `isAutoPlay`. AutoTDLT turns it back on within 30 ticks.

### Does TDLT add anything when Tàn sát runs?
- What TDLT adds is the native skill rotation, auto `requestPean`, and bean use at 20% HP or MP.
- Tàn sát already attacks without TDLT. Its attacks are client packets, and the server does not need `canAutoPlay` [SRC: no `canAutoPlay` check in AutoTanSat].
- **Recommendation [GUESS]:**
  - For the most damage, run **either** Tàn sát with its own skill list plus the mod's bean and stamina helpers, **or** TDLT.
  - Running both adds skill-switch churn. Its only benefit is the bean and pea handling.
  - If both run, put the longest-cooldown skill first in the Tàn sát list. Both pickers then agree and the churn stops.
  - The alternative is to stop forcing `isAutoPlay` while `AutoTanSat.isEnabled`.

## 4. Drops (client view and server models)

### Wire [SRC]
- **`NPC_DIE(-12)`** (`Controller.java:5310-5347`):
  - `ubyte mobIdx, long dmg, bool crit, byte n`.
  - Then n × (`short itemMapId, short tmpl, short toX, short toY, int ownerId`).
  - The `n` byte is omitted when there is no drop (`protocol.md:1833`).
- **`NPC_CHANGE(74)`** drops one item, with no owner field (`Controller.java:5700-5716`).
- **`ITEMMAP_ADD(68)`** and **`MAP_INFO`** list items with an owner.
- **Removal:** `ITEMMAP_REMOVE(-21)` removes an item. `ITEMMAP_PLAYERPICK(-19)` reports another player's pick.
- **Own pick:** `ITEMMAP_MYPICK(-20)` (C→S `short id`). The reply is `short id, UTF msg, short qty` [+ short gold/gem amount for types 9, 10 and 34] (`Controller.java:4398-4454`).

### Ownership
- The client stores `ItemMap.playerId` but does not filter by it (`gameplay.md` §3.7).
- The mod's AutoPick only picks `playerId == me || == -1` (`AutoPick.java:47,51`).
- **Owner = the killer, the player whose hit killed the mob** [PRIV-A `Mob.injured` → `roiItem(pl, msg)`; ItemMap built with `pl.id`, `Mob.java:305-309,795-805`].
  - **Damage share does not matter for drops.** The last hit decides the owner and the roll. External.md says the same: owner-only pick [PRIV-K].
  - TN is credited per hit (see §5). Damage share matters for exp only.
- **Timeouts [PRIV-A `ItemMap.java:49-53`]:**
  - Owner-only for 30 s, then `playerId=-1` (public).
  - Removed after 60 s (type 22: 52 min).
  - The client is not told when an item turns public. Its `playerId` stays the old owner, so the mod's filter never picks other players' expired drops [GUESS].

### Pick range
- Stock pick: `|dx| ≤ 40 && |dy| < 40` before it sends; otherwise it walks (`GameScr.java:432-462`).
- Stock auto-focus: ±48 px (`Char.java:5250-5268`).
- Mod: `autoPickDistance` defaults to 150, and -1 means the whole map (HM:29,704-711).
  - It moves or teleports to within 5 px, then sends the pick. It gives up after 50 attempts per item (`AutoPick.java:78-98`).
- Server range check: not visible [PRIV-A not checked].
- Bùa Thu Hút (219) auto-pulls your own drops (`items.tsv` description).

### What drops depend on (all server-side; the client has no formula, `gameplay.md:11,1056`)
- **[PRIV-K]** `RewardService.getRewardItems`:
  - One random entry from the DB table `MOB_REWARDS` per kill, filtered by map and planet, then a `ratio/typeRatio` roll.
  - Gear can roll star-crystal slots.
  - Normal gold drops are commented out in that fork (`external.md:119-127`).
- **[PRIV-A]** `Mob.get_item_drop` (`Mob.java:520-700`):
  - Each candidate is rolled independently, with a fixed % each:
    - Stones 220-224: 0.2%.
    - Dragon balls 17/18/19/20: 0.3, 2, 3 and 4% (plus another 0.04% roll for 18/19/20).
    - Star crystals 441-447: 1% each, plus another 0.2% each with option 110.
  - **Gear** of mob level (`get_do(gender, template.level)`): `5/level`%.
  - **Gold:** 5%. Amount = `rand(mobHP/20, mobHP/10)` × (1 + option 100 %), capped at 32767. The item id depends on the amount (76/188/189/190).
  - **The drop depends on mob template level/HP and map, not on the character's power.** Exception: level-0 mobs drop nothing.
  - Exp does depend on character level.
- **Máy dò Capsule kì bí (379) → capsule 380:**
  - Item 379 type 29: "used to find mysterious capsules in the future" (`items.tsv`).
  - [PRIV-A]: if ItemTime icon 2758 is active and the map is Tương lai (`isMapTL`), there is a 10% chance per kill for 380 (`Mob.java:666-668`). [PRIV-K]: 5% (`external.md:127`).
  - Community: capsules come from Tương lai and need Máy dò (`external.md:332`).
  - The mod already has `isAutoMayDo`: it uses 379 every 100 ticks when icon 2758 is absent (`AutoUseBuffItems.java:83-88`). The icon 2758 equals the item's iconId (`items.tsv`).
  - Tương lai maps also cut TN ÷5 [PRIV-K], so this is an item-versus-exp trade-off.
- **Official rates:** no public table found. The forum says gold from mobs is capped over time ("chống auto cày vàng", `external.md:241`).

## 5. Exp versus damage: a metric

### Client wire [SRC]
- `PLAYER_UP_EXP(-3)`: `byte type` (0 = power, 1 = TN, 2 = both), `int amount`. Sent per hit (`Controller.java:5593-5625`).
- Sum these for TN/h. `FarmStats` already shows power and gold deltas (`FarmStats.java`, painted at `ModInfoOverlay.java:147`).

### [PRIV-K] (`external.md:90-102`)
- Per hit: `TN = dmg/HPmax × maxTiemNang`.
- `maxTiemNang = HPmax × (pTiemNang±2)/100`, so TN ∝ HP removed.
- Level gap: −15% per level above the mob (compounded); +10% per level below.
- Map divisors: Tương lai /5, Cold /7, Fide /7, and others.
- Power-milestone penalties apply.

### [PRIV-A] (`Mob.java:376-437`)
- `TN = dmg×10/100 × min(charLevel≤13, mobLevel)` × (1 + bonuses: Trí tuệ 213 +100%, cờ +5/10%, options 101 and 88, and so on) × server rate.
- Clan mates within 500 px also get a share.

### Clamping (both models)
- Damage counts only up to the mob's remaining HP; overkill earns nothing.
- [PRIV-A] **A mob at full HP cannot die in one hit.** The damage is clamped to `hp-1` (`Mob.java:263-267`; also PRIV-K `external.md:101`). The minimum is 2 hits per kill.

### Metric proposal
- **Items/h** = kills/h (last hits by me) × Σ p_drop(map, mob level).
  - kills/h ≤ min(my hit rate ÷ hits-per-kill, live mobs × 3600 ÷ (respawn + travel)).
  - Respawn: 2 s on a normal map, 10 s in Doanh trại [PRIV-K, `external.md:84`].
- **TN/h** = HP removed/h × TN-per-HP(map, level gap, buffs). Use real `-3` sums.
- **Choosing mobs:**
  - For items, prefer many low-HP mobs that die in 2 hits. Drop chances do not scale with mob HP, except gold amount and gear level.
  - For TN, prefer mobs at or above your level whose HP is ≥ 2 hits of damage, so no damage is lost to overkill.
- **Measure on the client:**
  - Kills: count `NPC_DIE` where any drop has `ownerId == me`. A kill that drops nothing is not detectable as "mine" from -12 [GUESS].
  - Picks: count `-20` picks by template.
  - Exp: sum `-3`.
  - Divide by gems spent: TDLT, Nho, revives.

## 6. Limits on farming speed

- **Stamina (thể lực):**
  - Server [PRIV-K]: −1 per 5 hits, +1 per 60 s. At 0 you cannot attack. Bùa Dẻo Dai 218 stops the drain (`external.md:86`).
  - The client predicts −1 per skill use via `setSkillPaint` (`Char.java:1450,5055`); Tàn sát skips this.
  - Real value: `STAMINA(-68)`, `MAXSTAMINA(-69)` (`Controller.java:3137-3141`).
  - Mod: `isAutoNho` eats grapes 211/212 at ≤10% stamina (`AutoUseBuffItems.java:126-138`). The overlay shows TL% (`ModInfoOverlay.java:175`).
- **MP:**
  - Both pickers skip skills they cannot afford (`AutoTanSat.java:399-411`, `GameScr.java:4720-4745`).
  - Native auto-play eats a bean at ≤20% HP or MP. The client bean cooldown is 10 s.
  - Tàn sát has no bean logic of its own. Use the mod's bean or KI helpers, or TDLT.
- **Beans:** native auto-play asks for beans (`-114`) about every 12 s when out (`GameScr.java:4675-4685`). Mod helpers: `xindau`, `thudau` (`AutoPean`, HM:546-562).
- **Attack cadence:**
  - Tàn sát evaluates every 20 ticks (about 0.8 s) and fires at most one skill per pass.
  - It respects `coolDown + 65 ms` and a 1 s gap between skill switches (`AutoTanSat.java:399-423`).
  - Movement adds a 200 ms `nextActionTime`.
  - So the cap is about 1.25 attacks/s, whatever the skill cooldown.
- **Pauses:**
  - Auto-pick (`isPicking`), XMap, GoBack, auto-sell, `AutoSkillExecutor` delays (`AutoTanSat.java:285`), charging states, `statusMe` 2/4/10/14, and PK suspension.
  - Bag full: drops become unpickable. The stock focus skips non-gold items (`Char.java:5259`), and F25 auto-sell needs a town trip.
- **Server [PRIV-K]:**
  - Mobs hit the nearest player within 100 px every 2 s.
  - The power limit stops TN gain (`external.md:117`).
  - The gold cap over time [community].
