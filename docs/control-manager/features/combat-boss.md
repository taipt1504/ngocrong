# Best practice: combat, skills, boss, survival (F17–F21, F35–F39, F44, F45, F71, F72)

Status: research and design. Not implemented. Builds on `MODS.md` §2.9 (game-mechanics policy) and §5 (catalog), and reuses the Tàn sát v2 engine (`TANSAT.md` §5.7). It does not redo that engine.

Paths are relative to `src/dragonboy252/java/nro/` unless noted. "HM" = `TaiptMod.java`.

Tags:
- **[SRC]**: read in client source.
- **[DATA]**: `docs/research/data/*.tsv`.
- **[PRIV]**: private-server source, `github.com/leekyoung9x/NroKimKan` (HEAD read on 2026-10-22). It may differ from the official server.
- **[COMM]**: community web page.
- **[GUESS]**: inference.

## Corrections to existing docs (found here)

- **`f01-f22.md` F20:** KeepTarget re-focuses only when `charFocus != target`, every 10 frames (`KeepTarget.java:76-79`). It does not do so unconditionally.
- **`mod-features.md:403`:** "Ông già" and "Tuần lộc" are painted red as bosses by the mod (`ModInfoOverlay.java:51`). They are event bosses, not NPCs.
- **`gameplay.md` §5.6:** the boss announcement over cmd 93 is now confirmed [PRIV] (`Boss.java:356`, `ServerNotify.java:50-55`).
- **Revive (new facts):**
  - [PRIV] revive needs ≥ 2 blue gems;
  - extra `-16` packets are ignored once alive;
  - the stock "Tự động hồi sinh" entry is dead UI in both the J2ME and the Unity client.
- **Flag change (new fact):** [PRIV] there is a 60 s cooldown on flag changes.
- **Sticky auto-attack (new fact):** the stock client has a sticky auto-attack (`GameScr.auto`), with no TDLT needed.
- **`MODS.md` §5 (proposed change):** re-admit F18–F20 and F72. Their targets can now come from managed accounts' charIDs/names, so no in-game pointing is needed.

## 0. Shared findings that every spec below uses

### 0.1 Game-mechanics predicates the hook can evaluate

| Name | Definition (runtime fields) | Evidence |
|---|---|---|
| `TDLT` | `GameScr.canAutoPlay && hasItemTime(4387)` | `-116` sets `canAutoPlay` (`Controller2.java:403-404`). The ItemTime icon 4387 is the TDLT timer (`tansat-tdlt-drops.md` §1). [PRIV] expiry does not clear `canAutoPlay`, so also require the icon. |
| `AUTO_OK` | `TDLT && !GameScr.isAutoPlaySuspended && statusMe ∉ {5,14} && !isCharge && !isFlyAndCharge` | Same gate as the stock auto-play loop (`GameScr.java:4657-4664`). |
| `STICKY_FIRE` | always available | The stock client has a sticky auto-attack. Double-press fire (< 800 ms) sets `GameScr.auto = 10` (`GameScr.java:2962-2980`), and double-tapping an object does the same (`:5640`). `auto` only counts down while `> 1` (`:3009-3011`), so it stays at 1. While `auto > 0` and not walking, it re-runs `doFire` every 5 frames on `mobFocus`, or on `charFocus` if `isMeCanAttackOtherPlayer` (`:2991-3007`). A move key (`:2957-2959`), a second fire press (`:2983`) or `doSelectSkill` (`:5239,5246`) resets it to 0. |
| `CAN_PK(c)` | `Char.myCharz().isMeCanAttackOtherPlayer(c)` | The client's own PvP rule (`Char.java:1698-1718`). Its inputs are flags, `cTypePk`, test/kill ids and status 5/14. |
| `ON_BAR(s)` | `s ∈ GameScr.keySkill` (non-touch) or `∈ onScreenSkill` (touch) | Stock auto-play only uses bar skills (`GameScr.java:4715-4770`). |
| `STOCK_EXCL` | template ∈ {7, 10, 11, 14, 23}, or type 4 on touch | Never used by stock auto-play (`GameScr.java:4720-4727, 4754-4758`). |

**"Within game mechanics"** means the stock client, or a game item/NPC, does the same thing under the same predicate. **"Outside"** means only the mod does it. The manager shows the predicate result live.

### 0.2 Stock packet paths to mimic (all [SRC])

- **Attack:** `doSelectSkill(skill)` sends cmd 34 and returns if the skill changed (`GameScr.java:5231-5240`). The next call goes to `doFire`, then `useSelectedSkill`, `setSkillPaint`, and the cooldown check.
  - On success it deducts KI and 1 stamina (`Char.java:1436-1450`).
  - The packet (`54` mob, `-60` char) is sent at the last animation frame (`tansat-combat.md` §2).
  - One target per packet.
- **Use-alone skill (type 3, e.g. TTNL 8):**
  - The first press selects (cmd 34).
  - The second press calls `doUseSkillNotFocus`, which sends `selectSkill` and then `useSelectedSkill` (`GameScr.java:5250-5253, 5519-5531`).
  - TTNL then sends `-45` status 1 to start and 3 to stop (`Char.java:1477-1487`).
- **Buff to player (type 2, e.g. Trị thương 7):** needs `charFocus`, otherwise `setSkillPaint` returns (`Char.java:1432`). The target cannot be yourself, because the stock focus never selects `myCharz`.
- **Revive:** the dead menu 11038 offers "Chờ / Về nhà / Hồi sinh ngay (1 ngọc)" (`GameScr.java:1753-1758`, `mResources.java:547`).
  - 110382 sends `-15 ME_BACK`; 110383 sends `-16 ME_LIVE` (`GameScr.java:1898-1903`, `Service.java:833-845,1819-1831`).
  - The server answers `-16`, which runs `liveFromDead` (`Controller.java:5277-5286`).
- **Zone change:** `requestChangeZone(z)` sends `ZONE_CHANGE` (`Service.java:1126-1135`).
  - **The stock client itself flees PK under TDLT.** If a player hits me while `isAutoPlay && canAutoPlay`, it sends `requestChangeZone(-1)` once and suspends auto-play (`Controller.java:3316-3321`). The next map load clears the suspension (`:652`).
- **Flag:** the stock flow is "open list" `getFlag(0,-1)` (`Panel.java:968,1039`) and then `getFlag(1, index)` (`Panel.java:5581`).
- **Go to player:** friend list, then "Dịch chuyển tới", then `gotoPlayer(charId)` (`REQUEST_PLAYERS`) (`Panel.java:8317, 5319-5320`).

### 0.3 Defects common to the current mod code

1. **Raw attack packets.**
   - `ats`, `ak`, `akn` and `ahsnm` call `Service.sendPlayerAttack` directly (`AutoSkillExecutor.java:170-178`, `AutoAttack.java:117-133`, `AutoSwitchTarget.java:70`, `AutoHealNamek.java:53-60`).
   - That skips the animation, the KI and stamina deduction, and the range walk.
   - The `type` argument is inconsistent (-1 / 1 / 2) but harmless, because `sendPlayerAttack` only branches on it when both vectors are non-empty (`Service.java:1025-1080`).
2. **Wrong thread.** All of these run on `AutoThread`, a separate 100 ms thread (`AutoThread.java:22-83`). The game thread mutates focus, `vCharInMap` and skills at the same time. Exceptions are swallowed.
3. **Stuck flag.**
   - `markSkillUsed` sets `paintCanNotUseSkill = true` (`AutoTanSat.java:527-530`). Only the skill-bar painter clears it (`GameScr.java:2102-2112`), and only for skills on the bar.
   - `ak`, `akn` and stock TDLT skip a skill while the flag is set (`AutoAttack.java:17`, `AutoSwitchTarget.java:43`, `GameScr.java:4720`).
   - With the black screen (F60 swaps the Display to `BlackScreenCanvas`, `BlackScreenCanvas.java:34-38`), the game canvas is probably not painted. The flag then never clears and these features stall [GUESS].
   - Fix: compute readiness from `lastTimeUseThisSkill + coolDown`. Never rely on the paint flag.
4. **Several actors fight over `charFocus`/`mobFocus` and `myskill`:** `ak`, `ats`, `ttnl`, `akn`, KeepTarget, `fb`, `akb`, `gsm` and `ts` (`f01-f22.md` F17-F20).

### 0.4 Architecture: one combat actor

Build a `CombatCore` in `src/dragonboy252/manager/nro/`, on the game thread, called from ManagerHook each frame. It is the only code that selects skills, sets focus and fires. It reuses FarmEngine's fire path (`TANSAT.md` §5.7: `doSelectSkill` one tick ahead, then `doFire` only when in range).

Features in this file become **policies** that feed it. Each tick, the highest-priority active request wins:

1. **Survival:** revive (F44), Namek heal (F45), TTNL (F21), flee (F39, PK flee).
2. **Boss:** attack (F37) with focus (F38).
3. **Farm:** `farm` (TANSAT) or the old `ts`.
4. **Manual-assist:** ak (F18), keep target (F20), switch target (F19), lock player (F72).
5. **Skill rotation** (F17) is the skill-choice policy used by levels 2–4. It is not an actor.

When the manager owns a slot, it sets the mod's own flags (`AutoSkillExecutor.isAutoSkill`, `isAutoTtnl`, `AutoAttack.*`, `AutoSwitchTarget.enabled`, `AutoHealNamek.isEnabled`, `AutoFlag.isEnabled`, `AvoidBoss.isEnabled`, `BossZoneScanner.isEnabled`, `LockPlayer.enabled`, `TaiptMod.autoRevive`) to false. The managed copy runs instead. Each catalog key maps to a CombatCore policy, not to the mod field.

Exception: users who want "the mod as is" (`MODS.md` §5 keys `ats`, `ttnl`, `view1`, `sb`, `akb`, `fb`, `nb`) keep the old field setters. Mark those "legacy".

---

## F17 Auto skill list (`ats`, `listSkillsAuto`)

**1. Game mechanics.**
- Without TDLT, the stock client fires only the currently selected skill. Switching is a manual key press (`doSelectSkill`).
- With TDLT, the stock loop re-chooses a skill every 20 frames (`GameScr.java:4652`, 4705-4770):
  - only skills on the bar, outside `STOCK_EXCL`, with enough KI and not flagged;
  - it takes the **longest `coolDown`**;
  - it fires through `doSelectSkill` + `doDoubleClickToObj`, so each fire is a stock fire.
- Buff skills of type 3 (TTNL 8, TDHS 6, Khỉ 13, Khiên 19, Huýt sáo 21, Đẻ trứng 12) are **not** excluded, so stock TDLT uses them too [SRC inference].
- Skill ids by class [DATA `skill_templates.tsv`]:
  - Trái Đất: 0, 1, 6, 9, 10, 20, 22, 24, 19.
  - Namek: 2, 3, 7, 11, 12, 17, 18, 26, 19.
  - Xayda: 4, 5, 8, 13, 14, 21, 23, 25, 19.
  - Ids are unique per class except 19, so an id list implies a class.

**2. Within-mechanics predicate.**
```
within(F17) = AUTO_OK && ∀s ∈ list: ON_BAR(s) && s ∉ STOCK_EXCL
```
- Rotation outside TDLT is **outside**: there is no stock automatic skill switching.
- A list skill in `STOCK_EXCL` (Trị thương, QCKK, Makankosappo, Tự nổ, Trói, tuyệt kỹ on touch) is outside even under TDLT.
- The order also matters. Stock uses longest-cooldown-first. A user priority that differs is "outside-lite": same packets, different choice. Flag it as outside to stay precise.

**3. Current implementation and defects** (`AutoSkillExecutor.updateAutoSkill`, `:78-193`):
- The raw attack packet (0.3.1) has no animation or KI bookkeeping. After the skill switch it waits a fixed 250 ms (`:166`).
- A 1 s lock when switching skill (`:123`).
- The range test is Euclidean `≤ dx + 48` (`:147-149`), so it fires out of the stock range box (`|Δx| ≤ dx && |Δy| ≤ dy`).
- It does not pick targets. It relies on someone else's focus.
- Buff skills: it calls `selectSkill` twice and then restores the old skill after a fixed 3 s (`:125-141`, `:53-60`). That sends an extra cmd 34 even when it was not needed.
- The list is per slot RMS `vjlistSkillsAuto` (`AutoTanSat.java:505-525`). It is shared with `ts` and gets the wrong class when accounts change slot (`MODS.md` §2.6-2.7).
- It turns itself off when the list is empty (`:106-110`).

**4. Best-practice design.**
- **Data model.** The manager stores `skills: [templateId…]` **per account** (MODS §4.3 b). Group profiles store a **per-class** default:
  - `skills.td = [9,0,1]`, `skills.nm = [17,2,3]`, `skills.xd = [4,5]`;
  - the hook picks by `Char.myCharz().cgender`.
- **Rotation policy (pure function, unit-testable).** Each decision returns the first skill that is ready:
  - **Ready** means:
    - `now - lastTimeUseThisSkill ≥ coolDown + 100 ms` (the pk9r margin, `external.md:257`);
    - KI is enough (`hasEnoughMana`);
    - `point > 0`;
    - not blocked by status (stone, hold, blind, sleep, charge).
  - **Ordering:**
    - mode `stock` (default): longest cooldown first, exactly like stock TDLT;
    - mode `priority`: the user's list order;
    - mode `dps` (farm only): damage%/max(cd, cast) (`TANSAT.md` §5.2).
  - Kaioken (9) only when `cHP > cHPFull × 10 % + margin` (`tansat-combat.md` §2).
  - Buff skills (type 3) are used with `doSelectSkill` twice, one tick apart. That is exactly two key presses.
  - After the buff, restore the main skill **when needed**, not after a fixed 3 s.
- **Packets:** only through the stock path (0.2). Switch skill one tick before the fire. Never send a raw `54`/`-60`.
- **Mode guard:** `stock` mode with all skills `ON_BAR` and outside `STOCK_EXCL` → within (under TDLT). Any other mode → shows "Ngoài cơ chế".
- **Failure handling:**
  - A skill missing from `vSkill` (class change or not learned): skip it and report `need:skill <id>`.
  - Empty effective list: the status is `need:skills`. **Do not** self-disable silently.
- **Interactions:**
  - With `farm`, F17 is FarmEngine's skill policy (one actor).
  - With `ak` (F18), F17 chooses the skill and F18 decides when to fire.
  - Under TDLT, CombatCore sets `GameScr.isAutoPlay = false` each frame while it runs, as TANSAT §6 does. Only one loop chooses skills.
- **Manager UI:**
  - Per-account skill list, with class auto-detected from the snapshot.
  - Group default per class.
  - A warning when a list skill is not on the bar ("ngoài cơ chế: skill không có trên thanh").

**5. Data and hook API.**
- Snapshot:
  - `char.gender`;
  - `skills.learned` (id:level:cd:dx:dy:manaUse:type);
  - `skills.bar` (bar ids);
  - `skills.list`, `skills.mode`;
  - `combat.within.F17`.
- set `skills.list=<ids>`, `skills.mode=stock|priority|dps`.
- Legacy: write `AutoTanSat.autoSkills` by template id and call `saveAutoSkills` (`f01-f22.md` F17.4).

**6. Value / effort.** High: every auto-combat feature depends on it. **M** (policy + per-class store + UI).

---

## F18 Auto attack (`ak`)

**1. Game mechanics.** `STICKY_FIRE` (0.1) **is** a stock auto-attack. After a double fire press or a double tap on the focus, the client re-fires the current skill on the current focus every 5 frames (~200 ms) until the player moves or switches skill. The focus can be a mob, or a player when `CAN_PK`. Range walking, cooldown, KI and stamina are all stock. [SRC `GameScr.java:2962-3011, 5609-5645`]

**Where the sticky loop runs.** It lives in `GameScr.updateKey` (`GameScr.java:2751`). That method is called only when no panel is open and no server chat popup is showing (`GameCanvas.java:2378-2380`). Its body is also gated on `!Controller.isStopReadMessage && !isTeleport && !isSkillSpecial && !InfoDlg.isLock` (`GameScr.java:2752-2754`). So an open panel or popup pauses stock auto-attack, in the stock client too.

**2. Predicate.**
```
within(F18) = fired via STICKY_FIRE (GameScr.auto>0 path) on the current focus, no teleport
```
- When `GameCanvas.panel.isShow` or `ChatPopup.serverChatPopUp != null`, the status is `wait:ui`. CombatCore does not fire around the UI.
- This holds without TDLT.
- Re-arming `auto` after something reset it is outside, but only mildly: it is a human double-tap.
- Raw packets are outside.
- Attacking a player is within only when `CAN_PK(charFocus)`.

**3. Current implementation and defects** (`AutoAttack.updateAutoAttack`, `:9-40`, AutoThread):
- Raw packet. The cadence is `max(cd × 1.2, 406 ms)`, or `cd + 500` for 7/18/22/23/29 (`:114-121`). That is slower than stock for 330–400 ms skills.
- `lastSkillUseTimes` is indexed by bar slot (`getCurrentSkillSlot`), so a skill not on the bar never fires (`:20, 43-55`).
- The range test checks x only, `< dx × 1.5` (`:22,30`). It ignores dy, so it can attack at the wrong height.
- It stalls on `paintCanNotUseSkill` (0.3.3).
- It attacks `charFocus` whenever `CAN_PK` is true (`:30-36`), including a player the user only clicked.

**4. Best-practice design.**
- **Behaviour.** While `ak` is on and CombatCore has no higher-priority owner:
  - if focus is valid and `auto == 0`, set `GameScr.gI().auto = 10` once;
  - the stock loop then fires at stock cadence.
  - Re-arm at most once per 2 s after a reset (debounce, like a human).
  - Never call `sendPlayerAttack`.
- **Target scope parameter `ak.targets`:**
  - `mob` (default);
  - `mob+boss`;
  - `any` (players when `CAN_PK`; shows "PK").
- **Skill:** the current skill, or the F17 policy if `ats` is on (`doSelectSkill` resets `auto`, so re-arm after the switch).
- **Failure:**
  - Captcha (`GameScr.mobCapcha != null`) or stamina 0: stop and report `need:captcha` / `need:stamina`.
  - Dead: pause.
- **Interactions:**
  - Disabled while `farm`/`ts` own combat (they fire themselves).
  - It is the fire mechanism for F19, F20, F37 and F72.

**5. Data / API.** Snapshot: `ak.on`, `ak.targets`, `focus.kind/id/name`, `GameScr.auto`. Set: `ak=on|off`, `ak.targets=…`.

**6. Value / effort.** Medium: it replaces holding fire per window, which matters with many slots. **S**.

---

## F19 Switch target (`akn`, `apk`) / F20 Keep target (`KeepTarget.target`)

**1. Game mechanics.**
- The stock client attacks a player only if `CAN_PK` (flags, PK modes, thách đấu/luyện tập, cừu sát; `gameplay.md` §7.4).
- Focus is manual (`focusManualTo`) or `searchFocus`, the nearest within the skill box (`Char.java:5143`).
- The stock client has no "keep this target across focus changes" and no "round-robin targets" feature.
- After you engage a PK target (e.g. thách đấu), the stock client auto-focuses them (`Controller.java:1732-1777`).

**2. Predicate.**
- F20 = within when the target is chosen once (manual-equivalent) and fired via STICKY_FIRE: holding a focus is what a player does.
  - Re-focusing every 10 frames after the game cleared it is outside-lite.
- F19 rotation = **outside** (no stock analogue). Each hit is still legal only if `CAN_PK(target)`.
  - Hitting a non-PK target is impossible: the server rejects it, and the client predicate already blocks it.

**3. Current defects.**
- `AutoSwitchTarget` (`:37-75`):
  - raw `-60` (0.3.1);
  - mode 0 sets `attackDelay` = remaining cooldown, which can be negative, so it can try every 100 ms tick (`:48-50`);
  - `targets` holds `Char` objects across map loads, and `targetCount` is a separate counter (desync, `f01-f22.md` F19);
  - it disables the base game's focus logic (`Char.java:1814,1998,4686,5144`), so the stock client cannot focus mobs while it is on.
- `KeepTarget.update` (`:23-81`):
  - it overwrites focus every 10 frames **only when focus drifted** (`:76-79`). This corrects `f01-f22.md`, which says every 10 frames unconditionally.
  - It wipes `mobFocus` too (`clearMyFocus`, `:83-88`), which breaks farming.
  - Identity `equals` loses the target on re-add after a zone change.

**4. Best-practice design.**
- **Target source.** The manager can resolve targets by **charID or name** of:
  - another **managed account** (the manager knows each account's in-game name/charID from its snapshot), or
  - a typed name.
  - This removes the "needs a pointed target" blocker in `MODS.md` §5.
- **F20 keep target.**
  - Resolve by `charID` each tick (`GameScr.findCharInMap`, `GameScr.java:2232-2241`), not by object identity.
  - When present and alive: set `charFocus` (and only clear `mobFocus` if the user chose "player only").
  - Fire via F18 STICKY_FIRE if `CAN_PK`; otherwise just hold focus (useful for buffs and Trị thương).
  - Target leaves the map: status `wait:absent`. Keep the id; resume when it re-appears. Optional: follow via F72 Goto.
- **F19 switch target.**
  - A list of charIDs. Advance to the next target only after a **fired** attack (a stock fire happened: `lastTimeUseThisSkill` changed), and only to targets that are present, alive and `CAN_PK`.
  - Minimum dwell = the skill cooldown + 100 ms.
  - Never at a tick rate.
- **Safety default.** `ak.targets=any` is required to fire at players. The group setting shows "PK người chơi" and asks once (MODS §2.9).
- **Interactions:**
  - Priority 4, below survival, boss and farm.
  - Do not disable stock focus globally. Set focus only in CombatCore's tick.

**5. Data / API.**
- Snapshot:
  - `chars[]` (`charID`, `name`, `cTypePk`, `cFlag`, `hp`, `canPk`) for the map, capped at 20;
  - `keep.id`, `keep.state`, `switch.ids`, `switch.idx`.
- Set: `keep=<charId|name|off>`, `switch=<ids>|off`.

**6. Value / effort.**
- F20: medium (bodyguard or Namek-heal a partner; PvP).
- F19: low (niche PvP).
- **S** each, once CombatCore exists.

---

## F21 Auto TTNL (`ttnl`)

**1. Game mechanics.**
- Tái tạo năng lượng (template 8) is **Xayda only** [DATA: class 2]:
  - cooldown 55 s at level 1, falling to 25 s at level 7;
  - no KI cost;
  - regenerates 4–10 % HP and KI per second [DATA `skills.tsv` rows 56-62].
- Stock use: press the TTNL key twice (select, then use), or once if already selected. That sends `-45` status 1 and sets `isCharge` (`Char.java:1477-1484`).
- Every 1 s the client adds HP/KI and sends status 2 (`Char.java:4516-4541`).
- Moving or jumping stops it with status 3 (`Char.java:1597-1601, 2957-2961`).
- The stock client never stops TTNL on its own when full (`gameplay.md:357`).
- [PRIV] the server `startCharge` handles the effect (`SkillService` `TAI_TAO_NANG_LUONG`).
- Under TDLT, stock auto-play would pick TTNL itself:
  - it is on the bar, not excluded, costs 0 KI, and has the longest cooldown;
  - and auto-play pauses while `isCharge` (`GameScr.java:4657-4663`) [SRC inference].

**2. Predicate.**
```
within(F21) = AUTO_OK && ON_BAR(skill 8)
```
- Without TDLT: outside (no stock automatic use).
- Stopping TTNL when full is outside-lite, but harmless: it is equivalent to a key press.

**3. Current defects** (`AutoSkillExecutor.updateAutoTtnl`, `:195-239`):
- It scans only `GameScr.onScreenSkill` (`:202`). Non-touch layouts use `keySkill`, so it may never find skill 8.
- Mode 0 fires whenever the cooldown is ready, even at full HP/KI. If already charging, that use **stops** the charge (`Char.java:1485-1487` toggles).
- It restores the previous skill 3 s later **while charging**:
  - `doSelectSkill` is not blocked by `isCharge` (`GameScr.java:5169-5175` does not include `isCharge`);
  - so it sends cmd 34 mid-charge.
  - The client HP tick uses `this.myskill.damage` (`Char.java:4526-4527`), so after the restore the client predicts the punch skill's damage% as the regen rate. This is wrong client display; the server decides the real value [GUESS].
- It is off while `ts` is on (`:198`), but `ts` does not use TTNL either.

**4. Best-practice design.**
- **Trigger:**
  - `cHP ≤ hp%` or `cMP ≤ ki%` (defaults 50 % / 30 %);
  - and skill 8 is ready;
  - and no attacker is near: no `-9`/hit to me in 3 s, and no live aggressive mob within 100 px [PRIV mobs attack the nearest player within 100 px every 2 s, `tansat-combat.md` §4].
  - Being hit cancels the charge anyway.
- **Action:** stock double-select of 8 (one tick apart). Then stand still: CombatCore suspends movement and firing while `isCharge`.
- **Stop:**
  - when HP and KI are both ≥ 99 %, press again (status 3);
  - or when a higher priority needs to move (boss flee, PK flee).
  - Restore the main skill **after** the charge ends, not on a timer.
- **Combined with farm:** FarmEngine yields when TTNL triggers. The expected gain is a bean saved per cycle.
- **Failure:**
  - not Xayda → `need:class`;
  - skill 8 not learned → `need:skill 8`;
  - not on bar → the feature still works but is flagged outside.

**5. Data / API.**
- Snapshot: `ttnl.on`, `ttnl.state` (`idle | charging | cd:<s>`), `isCharge`, `hp%`, `ki%`.
- Set: `ttnl=on|off`, `ttnl.hp=50`, `ttnl.ki=30`.
- Legacy: write `Setup_AutoSkill` (4 fields; the Namek fields share it, `f23-f47.md` F45).

**6. Value / effort.** Medium for Xayda farmers: fewer beans, less downtime. **S**.

---

## Boss detection (shared by F35–F39)

**Server facts:**
- **[PRIV]** A boss is a `Player` subclass with a **negative id** (`BossFactory` constants such as `BROLY = -1`, `SO1 = -31`, `TIEU_DOI_TRUONG = -32`, about 140 ids).
  - It joins as `typePk = NON_PK` (`Boss.java:120-131`) and becomes `PK_ALL` (5) when it starts attacking (`Boss.java:305, 738-739`).
  - Its appearance is announced server-wide by `ServerNotify`, which sends cmd **93** with `"Boss <name> vừa xuất hiện tại <mapName>"` (`Boss.java:356`, `ServerNotify.java:50-55`).
  - This confirms `gameplay.md` §5.6, which had marked it as a guess.
- **[SRC]** Client signals:
  - CHAT_VIP 93 reaches `GameScr.chatVip`, which the mod hooks at `GameScr.java:549` (`BossNotify.onServerChat`).
  - Char bosses arrive via `PLAYER_ADD`. `clanID == -100` means Mabu (`Controller.java:5513-5520`); `clanID == -2` means a copy/clone (`isCopy`, `:5526`).
  - Mob-type bosses are in `vMob`:
    - `Mob.isBoss` (NewBoss), from MAP_INFO;
    - template 70/71/72 (BigBoss / BachTuoc / BigBoss2) (`Controller.java:938-964`);
    - `levelBoss > 0` means a super mob, not a boss (`gameplay.md:1025-1029`).
  - Pets: the raw name starts with `$`, and `isPet` is set **only when the name is painted** (`Char.java:1030-1033`). [PRIV] pet id = −owner id.
- **The mod's heuristic** `BossInfo.isBossChar` (`BossInfo.java:8-18`) is: capitalised first letter, not pet, not `#`/`$`, not "Trọng tài".
  - **False positives:** any capitalised name. The mod's own overlay paints `cTypePk == 5` **or** "Ông già…"/"Tuần lộc" red (`ModInfoOverlay.java:51`). Those are therefore event bosses, not NPCs; this corrects `mod-features.md:403`.
  - **False negatives:** mob-type bosses are ignored, because it scans `vCharInMap` only.
  - **Case bug:** `isWatchedBoss` lowercases the name but not the token, and an empty token matches all (`BossInfo.java:20-30`).

**Proposed `BossDetector` (hook, pure scoring, unit-testable):**

```
charBossScore(c):
  +3  c.charID < 0 && c.charID > -1000          // [PRIV] boss ids are small negatives; pets are -ownerId (large) [GUESS on official]
  +3  name ∈ knownBossNames                      // learned from cmd 93 announcements (any slot) + seed list
  +2  c.cTypePk == 5 && !isPlayerLike(c)         // PK_ALL after aggro
  +2  c.clanID == -100                           // Mabu
  -10 raw name starts "$"/"#", c.isPet, c.isMiniPet, c.isCopy, name == "Trọng tài"
  -10 c.charID == -(id of any char in map)       // pet of a present player
  boss if score ≥ 3
mobBoss(m) = m.isBoss || m.templateId ∈ {70,71,72}     // super mob (levelBoss>0) is a separate class
```

- `knownBossNames`:
  - a manager-level set fed by **every** managed slot's cmd 93 parse (zero extra packets);
  - persisted in `manager/bosses.properties`;
  - seeded from [PRIV] `BossData` names and community lists.
- `isPlayerLike(c)` = `charID > 0`.
- Announcement parsing: regex `^Boss (.+) vừa xuất hiện tại (.+)$` (VI); keep the mod's `appear at` / `muncul di` variants.
  - Map id = exact match in `TileMap.mapNames`, falling back to the longest substring.
  - The mod uses the first substring (`BossNotify.java:145-160`), which mis-maps short names.
- Output: `boss.inMap[]` (id, name, hp, maxHp, x, y, kind char|mob, attackable = `CAN_PK` for chars / `isMeCanAttackMob` for mobs).

---

## F35 Boss notice (`view1`)

**1. Game mechanics.** The server announces bosses to everyone in a scrolling line (cmd 93, [PRIV] text above). It is display only.

**2. Predicate.** Always within. It only reads received packets.

**3. Current defects** (`BossNotify.java`):
- It keeps only the last 5 entries (`:21-25`).
- Elapsed-time formatting uses `% 3660` (`:36`, a bug: minutes are wrong after 1 h).
- `addBossNotice` / `addBossFromMessage` are dead code.
- The filter reuses the case bug.
- Tapping a row starts Xmap (`:121-143`). That is fine for a user, but out of manager scope.

**4. Best practice.**
- The manager aggregates announcements from all slots into one **Boss board**: name, map, time, count, and "last seen dead/alive" from in-map observation.
- Optional sound or notification on a watched name.
- Deduplicate: same name and map within 60 s.
- Keep the in-game overlay as is (`view1` field + RMS `PaintBoss`, `f23-f47.md` F35).
- Track "killed" from the char disappearing with HP 0 or `-8 PLAYER_DIE` while in the same map. Later a respawn estimate can use [COMM] intervals (~30 min, Fide 15 min, `external.md:194-195`); label it "ước tính".

**5. Data / API.** Hook pushes `boss.events[]` (name, mapName, mapId, t, zone if in map). Set `view1=on|off`.

**6. Value / effort.** High for the user: a cross-account boss radar costs nothing. **S**.

---

## F36 Boss zone scan (`sb`)

**1. Game mechanics.**
- A player can open the zone list (`openUIZone`) and change zone (`ZONE_CHANGE`) manually. The server limits it (the zone may be full).
- The zone panel shows player counts (`rankName2`).
- The stock client has no automatic zone scanning.
- Note: the mod already sends `openUIZone` every 20 ticks unconditionally (HM:917-919). That is itself non-stock spam (~1.25/s). Flag it in the infra report.

**2. Predicate.**
- Outside: automated zone hopping.
- A single hop to the announced map/zone chosen by the user is within (manual-equivalent).

**3. Current defects** (`BossZoneScanner.java:24-147`):
- Fixed 12 s per zone. A boss that is announced but not yet in this zone is found only by luck.
- `findTargetBoss` requires the capitalised-name heuristic + `CAN_PK` + watched name (`:138-147`). A boss still in `NON_PK` (talk phase) is **not** detected, so it hops away from a boss that just arrived [PRIV boss timeline].
- It turns itself off on detection (`:120-125`).
- It does not handle being in the wrong map.

**4. Best practice.**
- **Trigger** by announcement: when cmd 93 names a watched boss in map M:
  1. The account Xmaps to M (walk mode; F01 is outside this file).
  2. It scans zones in order: the zone list is fetched **once on arrival** (`openUIZone`), then fewest-players first. Boss hunters cluster, so this is configurable.
  3. Dwell per zone = map load + 3 s. A boss is visible right after `PLAYER_ADD`; use `BossDetector`, **not** `CAN_PK`.
  4. Stop on found.
  5. Give up after N zones (default: all) or T minutes (default 5).
- **Multi-account split** (manager): with k accounts in a "Săn boss" group, give zone subsets `z ≡ i (mod k)`. The first to find it reports to the manager, which can send the others to that zone (one `requestChangeZone(z)` each).
- Hop pacing: at least 3 s between hops plus a random 0–1 s. Never during combat or while dead.
- **Interactions:** suspended by survival. Mutually exclusive with F39. Hands off to F37/F38 when found.

**5. Data / API.**
- Snapshot: `scan.state` (`idle | travel:<map> | zone:<z>/<n> | found:<z> | gaveup`), `zone.id`, `zone.count`.
- Set: `scan=on|off`, `scan.bosses=<names>`, `scan.maxMin=5`.

**6. Value / effort.** High for boss hunters. **M** (needs Xmap integration and manager coordination).

---

## F37 Attack boss (`akb`) / F38 Focus boss (`fb`)

**1. Game mechanics.**
- Char bosses: the player focuses the boss and fires. `CAN_PK` is true once the boss is `PK_ALL` (`cTypePk == 5` satisfies `isMeCanAttackOtherPlayer`) [SRC + PRIV].
- Mob bosses: `isMeCanAttackMob`.
- Under TDLT, stock auto-play attacks **mobs** only, the first live one in `vMob` order. That includes mob-type bosses, but **never Char bosses** (`GameScr.java:4691-4702`).
- No teleport except the TDLT mob teleport.

**2. Predicate.**
- Focus (F38) + STICKY_FIRE on a boss the player could attack = within; it is the same as clicking the boss.
- Teleport to a Char boss = outside (stock teleports only to mobs, and only under TDLT).
- Teleport to a mob boss under `AUTO_OK` = within (one `charMove`).
- Walking (`doFire` walks to `dx - 20`, or `-50` for BigBoss, `GameScr.java:4159-4177`) = within.

**3. Current defects.**
- `updateAttackBoss` (`AutoAttack.java:57-112`, AutoThread):
  - heuristic detection (above);
  - raw `-60`;
  - **3-packet teleport every ≥ 500 ms** (`TaiptMod.teleportTo`, `HM:974-984`);
  - fires only when within 40×40 px (`:98-100`), regardless of skill range;
  - `bossHpLimit` is an int, default 1, so mode 1 never attacks (`f23-f47.md` F37);
  - `KeepTarget.clearMyFocus()` every pass (`:94-95`).
- `fb` (`KeepTarget.java:24-64`): picks the boss by list order, then distance.
  - It clears a boss target when off (`:62-64`).
  - It ignores mob bosses.

**4. Best practice.**
- **Target:** `BossDetector` bosses that match the watch list (lowercased tokens; an empty list means "watched list required", **not** "all").
  - Priority: list order, then whether it is attackable now, then distance.
  - Optional filters: `maxHp` as a **long** ("only bosses with HP ≤ X"), `minPlayers` / avoid when the zone is crowded.
- **Approach:**
  - walk (stock `doFire` auto-walk, or A* walk at stock speed);
  - teleport only for mob bosses under `AUTO_OK`, as one `charMove`;
  - teleport to a Char boss only if the user enables `boss.teleport` (outside), and then as **one** `charMove`, at most 1 per 3 s.
- **Fire:** F17 skill policy + STICKY_FIRE. Respect boss mechanics:
  - do not attack while it is NON_PK (talk phase);
  - stop on `-8`/disappear;
  - keep distance ≥ skill dx for ranged classes (kite) [GUESS benefit].
- **Last hit matters for some rewards** ([COMM] Super Broly pet needs the last hit, `external.md:155-156`). Optional "finisher" mode: hold a high-damage skill (e.g. Kamejoko) until boss HP ≤ predicted hit. Mark it [GUESS] value.
- **Survival link:** below HP X %, eat a bean (stock `doUseHP`) or retreat. On death, F44 policy.
- **Interactions:** priority 2. Pauses `farm` while a watched boss is in the map. Mutually exclusive with F39 per account; the manager refuses a group with both.

**5. Data / API.**
- Snapshot: `boss.inMap[]`, `boss.target`, `boss.state` (`approach | fight | wait:nonpk | lost`).
- Set: `akb=on|off`, `fb=on|off`, `boss.names`, `boss.maxHp`, `boss.teleport=off|mob|all`.
- Legacy: write `Setup_AttackBoss` lowercased (`f23-f47.md` §5).

**6. Value / effort.** High: boss drops and the pet. **M**.

---

## F39 Avoid boss (`nb`)

**1. Game mechanics.**
- A player may change zone at will.
- The stock client already **auto-flees under TDLT** when hit by a player: it sends `requestChangeZone(-1)` (`Controller.java:3316-3321`). Zone `-1` is probably "server picks" [GUESS].
- Stock has no boss-flee.

**2. Predicate.**
- Fleeing on being hit by a boss/player under `AUTO_OK` with `requestChangeZone(-1)` once = within (identical to stock).
- Pre-emptive flee on sight = outside (mild).

**3. Current defects** (`AvoidBoss.java:9-58`):
- It fires on the heuristic, and only when `CAN_PK` (a boss in NON_PK is ignored).
- The target zone is `zoneID - 1` or `zoneID + 5`, which may not exist (`:17-20`).
- It re-checks every 1 s and can re-send during the map load.
- It flees from capitalised event chars.

**4. Best practice.**
- **Trigger** (configurable):
  - `hit`: I took damage from a boss/player (default; within under TDLT);
  - `sight`: a `BossDetector` boss within R px (default 400) or any boss in the zone.
- **Action:**
  - `requestChangeZone(-1)` when `TDLT`, matching stock;
  - otherwise the least-populated existing zone from the last zone list.
  - One request; wait for the map load or 5 s; at most 3 tries per minute.
- After a flee, `farm` resumes in the new zone (TANSAT keeps the mob filters).
- **Interactions:** priority 1 (survival). Mutually exclusive with F36/F37.

**5. Data / API.** Snapshot: `flee.last` (`t, reason, from→to`). Set: `nb=off|hit|sight`, `nb.radius`.

**6. Value / effort.** Medium for farm accounts in boss maps. **S**.

---

## F44 Revive with gems (`ahs`)

**1. Game mechanics.**
- Dead menu: "Hồi sinh ngay (1 ngọc)" sends `-16` (`GameScr.java:1757,1901-1902`).
- [PRIV] `PlayerService` hồi sinh:
  - requires `inventory.gem > 1` (that is **≥ 2 gems**), then takes 1;
  - black-ball war and Mabu war maps charge gold instead (`COST_GOLD_HOI_SINH`);
  - otherwise it sends "Bạn không đủ ngọc xanh để hồi sinh".
  - Only blue gems count [PRIV `inventory.gem`]. Client `checkLuong() = luong + luongKhoa` (`Char.java:2702-2704`), where `luongKhoa` is most likely the locked/ruby gems [GUESS].
- The stock client lists **"Tự động hồi sinh"** under "Chức năng auto", visible only when `canAutoPlay` (`Panel.java:31, 4271-4287, 4705-4713, 7862`).
  - **This client has no select handler for panel type 22.** The `doFire` dispatch skips 22 (`Panel.java:3505-3560`), so it is dead UI here.
  - The Unity client is the same: `strAuto = { mResources.useGem }` and `doFireAuto()` has an empty body (pk9r/Dragonboy `Panel.cs:190, 6439-6469`, https://github.com/pk9r/Dragonboy).
  - So the only evidence that the game intends auto-revive (with gems) as a TDLT feature is the menu label [GUESS].
- The alternative "Về nhà" (`-15`) is free.

**2. Predicate.**
```
within(F44) = TDLT    // [GUESS] rests on the label only: "Tự động hồi sinh"/"useGem" shown with TDLT, handler empty in both clients
```
- Each revive is still exactly the stock `-16` packet.
- The manager shows "Trong cơ chế (suy luận)" for this predicate, not a plain "Trong cơ chế".
- Without TDLT: outside (automating the manual menu).
- Always a gem spend.

**3. Current defects** (`HM:945-947`, `:263-271`):
- It resends `-16` every 20 frames (~0.8 s) while dead, so several packets are in flight before the `-16` reply.
  - [PRIV] `hoiSinh` starts with `if (player.isDie() && …)` (`PlayerService.java:226-227`), so the extra packets are ignored and cost no gems.
  - The waste is packet spam, plus "không đủ ngọc" spam when gems are short.
  - The official server is unknown [GUESS].
- The gate counts locked gems (`checkLuong`), while the server needs ≥ 2 blue gems.
- No cap, no spend counter.
- It races `gb` (`returnTownFromDead` every 5 s, `GoBack.java:16-27`) and `gsm` (`returnTownFromDead` every 1 s, `LockPlayer.java:36-40`, which runs outside `canRun`, `AutoThread.java:70`).

**4. Best practice.**
- **One request in flight.**
  - On `ME_DIE` (`Controller.java:5264-5273`) start a revive decision after a human delay (default 1.5 s + rand 0–1 s).
  - Send one `-16`.
  - Wait for the `ME_LIVE` / `liveFromDead` reply, or 5 s.
  - Retry at most twice per death.
- **Gate:**
  - `luong ≥ 2` (blue gems only);
  - not in a gold-revive map unless `ahs.gold=on`;
  - session cap (`ahs.limit`, default 3, MODS §5.1);
  - per-hour cap (default 6).
  - At the cap: switch to the **fallback**.
- **Fallback policy** `ahs.fallback`:
  - `home` (default): `-15`, then `gb` takes the account back;
  - `wait`: for a Namek ally revive (F45);
  - `none`.
- **Revive only where useful:**
  - `ahs.when = always | boss | farmMap`;
  - default `boss`: revive only when a watched boss is alive in the map or the account is in its farm map, else go home.
  - Avoid revive loops: if killed again within 10 s of a revive, take the fallback.
- **Spend accounting:** count `luong` before/after (`-16` / money update) into `spend.ahs`.
- **Arbitration:** CombatCore owns the death response. `gb` and `gsm` death handling are disabled while `ahs` is managed.

**5. Data / API.**
- Snapshot:
  - `dead` (bool, since);
  - `gems.blue` (`luong`), `gems.locked` (`luongKhoa`);
  - `ahs.state` (`idle | wait | sent | done | need:gem | need:limit`);
  - `spend.ahs`.
- Set: `ahs=on|off`, `ahs.limit`, `ahs.hourLimit`, `ahs.when`, `ahs.fallback`.

**6. Value / effort.** High for boss fights and far farm maps. **S–M**. Gem spend: limits mandatory.

---

## F45 Namek heal / revive (`ahsnm`)

**1. Game mechanics.**
- Trị thương (template 7) is Namek only, type 2 "Phục hồi #% HP và KI cho đồng đội" [DATA]:
  - cooldown 30–44 s;
  - KI 40→10 % (manaUseType 1);
  - range 100–130 px;
  - heals 50–80 %.
- Stock use: focus another player (`charFocus`), select 7, fire. Without `charFocus` it is refused (`Char.java:1432`).
- Stock TDLT auto-play excludes 7 (`GameScr.java:4725`).
- [PRIV] `SkillService.useSkillBuffToPlayer` `TRI_THUONG`:
  - heals the target and every non-boss player within 300 px that `canHsPlayer` allows (not PK_ALL/PVP, flag rules);
  - **revives dead targets** (`hsChar`);
  - and the caster gains `hp × %` of its current HP.

**2. Predicate.**
```
within(F45) = target = charFocus ≠ me, target present, !CAN_PK-hostile, fired via doSelectSkill(7)+doFire
```
- Self-target (`-60` with my own charID) = **outside**: the stock client cannot focus itself.

**3. Current defects** (`AutoHealNamek.java:24-60`):
- It sends `selectSkill(7)`, a raw `-60` on **self**, and `selectSkill(old)` in the same tick (`:34-36, 44-46`). That is three packets with no animation or KI bookkeeping.
- Mode 1 ignores the cooldown (only `setDelay(1000)`, `:38-47`), so it retries every 1 s while low.
- NPE when skill 7 is missing (swallowed).
- The name "auto hồi sinh" is misleading: it only self-heals.

**4. Best practice.**
- **Two policies:**
  - **Party heal (within).** The Namek account keeps a list of partner charIDs: managed accounts in the same group/zone, and own pets.
  - When a partner is **dead** (`statusMe == 14` / `cHP == 0`) or below `heal.hp%` (default 40 %), within 100–130 px (skill dx/dy), and 7 is ready:
    1. walk into range (stock walk);
    2. `charFocus = partner`;
    3. `doSelectSkill(7)`;
    4. next tick `doFire`;
    5. restore the main skill after the animation.
  - Self-heal comes for free [PRIV].
  - **Self heal (outside, opt-in):** the old behaviour, but through the cooldown gate (`cd + 100 ms`) and one packet sequence per cast.
- **Manager coordination (high value):**
  - when an account in group G dies, the manager tells the dead account "wait" (F44 fallback `wait`) if a G Namek is in the same map/zone and 7 is ready within 10 s;
  - else it uses `ahs` or home.
  - This replaces gem revives with a free in-game mechanic.
- **Failure:** `need:class`, `need:skill 7`, `need:ki` (KI below the cost), `wait:range`.

**5. Data / API.**
- Snapshot: `heal.ready_in`, `heal.last` (target, t), `party[]` (charID, hp%, dead, dist).
- Set: `heal=on|off`, `heal.party=<ids|group>`, `heal.hp=40`, `heal.self=off|on`.
- Legacy fields: `AutoHealNamek.isEnabled`, `TaiptMod.namekReviveMode`/`Pct` (`Setup_AutoSkill`, shared with TTNL).

**6. Value / effort.** High in multi-account groups: free revives and fewer beans. **M** (party coordination).

---

## F71 Anti-PK flag (`cflag`)

**1. Game mechanics.**
- Flags 0–11 via the flag panel (`getFlag(0,-1)` to open, `getFlag(1,i)` to choose) [SRC].
- [PRIV] `Service.chooseFlag`:
  - **60 s cooldown** between changes ("Không thể đổi cờ lúc này! Vui lòng đợi …");
  - no change in black-ball/Mabu war maps or while holding a black ball (`Service.java:1401-1415`).
- PvP rule (`Char.java:1712-1714`): with flag 8 I can hit any flagged player and any flagged player can hit me; two different non-zero flags can hit each other; flag 0 cannot be hit through flags.
- Benefit: flags add potential (+5 %, flag 8 +10 %) [PRIV via `external.md:99`].

**2. Predicate.**
- Within: each change is the stock panel action and respects the 60 s cooldown.
- Outside:
  - skipping the list-open packet (minor);
  - changes faster than the cooldown (they are refused anyway, but leave a log trail [GUESS]).

**3. Current defects** (`AutoFlag.java:9-43`):
- It sends `getFlag(1,8)` / `getFlag(1,0)` every 1 s while the condition holds (`:32-40`). With a 60 s cooldown that is up to 60 refused requests per change.
- **Safety hole:** a hostile who raises a flag right after I raised mine can hit me for up to 60 s, because I cannot drop it.
- Detection excludes names containing "đệ" and `charID ≤ 0`. Bosses and pets are excluded, which is fine. Real players named with "đệ" are missed.
- It is broken by `annguoi` (F54 clears `vCharInMap`).
- It skips while the pet is called.

**4. Best practice.**
- **State machine** with `lastFlagChange` (local), synced from `-103` sub 1 for my charID.
  - **Raise 8** when:
    - no other real player (`charID > 0`, not pet) in the zone has `cFlag ≠ 0`;
    - **and** the zone has been "quiet" for Q s (default 20 s);
    - **and** `now - lastFlagChange ≥ 60 s + 2 s`;
    - **and** not in an excluded map.
  - **Drop to 0** when any player with `cFlag ≠ 0` appears, and the cooldown allows.
  - If the cooldown blocks the drop, escalate to **flee**: F39 action `requestChangeZone`, the least-populated zone.
- Packets: send `getFlag(0,-1)` then `getFlag(1,i)` 0.5–1 s later, as the panel does. One attempt per decision. Then wait for the `-103` echo (≤ 3 s).
- Option: raise flag 8 only while farming (for the TN bonus), never in boss maps.

**5. Data / API.**
- Snapshot: `flag.me`, `flag.cdLeft`, `flag.hostiles` (count of flagged players), `flag.state`.
- Set: `cflag=on|off`, `cflag.quiet=20`, `cflag.flee=on`.

**6. Value / effort.** Medium (TN bonus + PK safety). **S**.

---

## F72 Lock player / reduce power (`gsm`)

**1. Game mechanics.**
- Death costs power: `ME_DIE` carries the new `cPower` (`Controller.java:5264-5272`). [PRIV] `Player.setDie` subtracts `power/10000` when power ≥ 1 M (0.01 % per death).
- **Purpose of `gsm`** [SRC inference]: stay next to a locked (PK) player so they keep killing me, return home, go back. Players do this to lower power, e.g. for a task or event bracket.
- Stock "go to player": friend list, then "Dịch chuyển tới", then `gotoPlayer(id)` (`Panel.java:8317, 5320`). [COMM] it needs the Yardrat outfit (`LockPlayer` checks the body slot 5 name, `:152-153`) [GUESS on the exact server rule].
- Equipping is the stock `getItem(4, idx)` (bag → body).
- The killer must be able to hit me: `CAN_PK` from their side (flags, cừu sát).

**2. Predicate.**
- Within:
  - target is in my **friend list** (`vFriend`), I wear Yardrat, `gotoPlayer` goes through the friend-panel path;
  - and "Về nhà" (`-15`) after death, one per death.
- Outside:
  - goto a non-friend id;
  - the teleport-to-mob dodge (`LockPlayer.java:51-74`, 3-packet `teleportTo`).

**3. Current defects** (`LockPlayer.java:30-170`):
- It runs **every AutoThread pass outside `canRun`**, so also on login screens and while dead (`AutoThread.java:70`).
- When dead: `returnTownFromDead` every 1 s (`:36-40`). It races `ahs`/`gb`.
- With other players present it teleports to the nearest mob with 3 packets, every ≥ 2 s (`:51-74`).
- `gotoPlayer` every 3 s while absent (`:166-168`).
- Self-disables without Yardrat.
- The lock needs a manual focus.

**4. Best practice.**
- **Pairing in the manager:** "account A loses power, killed by managed account B".
  - The manager supplies `lockedCharId` = B's charID.
  - It checks B is in A's friend list (snapshot `friends[]`). If not, it flags outside.
- Loop on A:
  1. if absent, goto B (friend-panel path, ≤ 1 per 10 s);
  2. stand next to B (walk);
  3. on death, wait 1–2 s, `-15` once;
  4. after the home load, goto again.
- B: `keep=A` (F20) + F18 with `ak.targets=any`. That requires `CAN_PK` (B flag 8 and A any flag, or cừu sát), set via F71 manual flags. The manager shows "PK" warnings.
- **Stop conditions:**
  - target power reached (`gsm.untilPower`, a long);
  - or N deaths;
  - or T minutes.
  - Report progress (`cPower` from `ME_DIE`).
- Disable `ahs` for A while `gsm` runs (gems would be wasted).
- Strangers present: pause (stand still) rather than teleport-dodge.

**5. Data / API.**
- Snapshot: `power` (`cPower`), `gsm.state`, `gsm.deaths`, `friends[]` (id, name), `yardrat` (bool).
- Set: `gsm=off|<charId>`, `gsm.untilPower`, `gsm.maxDeaths`.

**6. Value / effort.** Low–medium (niche, but painful by hand). **M** (two-account choreography).

---

## Summary

| key | feature | within-mechanics predicate | best-practice summary | effort |
|---|---|---|---|---|
| `skills`/`ats` | F17 auto skill list | `AUTO_OK` (TDLT) && list ⊆ bar && ∉{7,10,11,14,23} && mode `stock` (longest cd first) | Per-account list by template id, per-class group defaults. Readiness = cd+100 ms, KI, status. Fire only via `doSelectSkill`(tick ahead) + `doFire`. Buff = two stock presses. Skill policy of the single CombatCore. | M |
| `ak` | F18 auto attack | fire via stock sticky `GameScr.auto` on the current focus (no TDLT needed; paused while a panel or popup is open); players only if `CAN_PK` | Arm `auto=10` like a double-tap. Stock loop fires every 5 frames at stock cadence. No raw packets. Stop on captcha/stamina. | S |
| `keep` | F20 keep target | target picked once and held + sticky fire | Resolve by charID each tick (managed partner or name). Don't wipe mobFocus. Wait when absent. | S |
| `switch` | F19 switch target | none (rotation is outside); each hit legal only if `CAN_PK` | Advance only after a real fire, dwell ≥ cd+100 ms. Targets by charID. PK confirmation. | S |
| `ttnl` | F21 auto TTNL (Xayda) | `AUTO_OK` && skill 8 on bar | Start at HP≤50/KI≤30 % when no attacker near. Stand still. Stop when full. Restore skill after the charge. Scan keySkill+onScreenSkill. | S |
| — | Boss detection | read-only | Score: small negative charID [PRIV], name ∈ announced set (cmd 93, all slots), cTypePk 5, Mabu clan -100. Exclude `$`/`#`/pet/copy/−ownerId. Mob bosses `isBoss`/70-72. | S |
| `view1` | F35 boss notice | always (passive) | Manager-wide boss board from every slot's cmd 93. Dedupe. Fix map parse and time bug. | S |
| `sb` | F36 boss zone scan | outside (auto hopping); single user hop within | Announcement-triggered: travel, then scan zones fewest-players first. Dwell = load+3 s. Detector ignores NON_PK. Zone split across group accounts. | M |
| `akb`/`fb` | F37/F38 attack/focus boss | focus + sticky fire = within; teleport within only for mob bosses under `AUTO_OK` | Watch-list (lowercase, empty≠all), long `maxHp`. Walk (one `charMove` teleport opt-in). Wait out NON_PK. Optional finisher. Pause farm. | M |
| `nb` | F39 avoid boss | flee-on-hit with `requestChangeZone(-1)` under `AUTO_OK` = stock | Modes hit/sight. One request, wait for load, ≤3/min. Valid zone only. | S |
| `ahs` | F44 revive with gems | `TDLT` [GUESS: only a menu label; handler empty in J2ME and Unity clients]. Otherwise outside | One `-16` per death after 1.5–2.5 s, wait for ME_LIVE. Blue gems ≥ 2. Session/hour caps. `when=boss` default, fallback home/wait. Owns the death response (no gb/gsm race). Count spend. | S–M |
| `heal` | F45 Namek heal/revive | charFocus ≠ me + stock fire of skill 7 | Heal/revive managed partners and pets in range (free revive [PRIV]). Manager makes the dead wait for the Namek. Self-heal opt-in (outside). | M |
| `cflag` | F71 anti-PK flag | stock panel flow, ≥ 60 s between changes [PRIV] | State machine with cooldown sync from -103. Raise 8 after 20 s quiet. Drop when a flagged player appears. Flee if the cooldown blocks. List-open + choose packets. | S |
| `gsm` | F72 lock player / reduce power | target in friend list + Yardrat + friend-panel `gotoPlayer`, `-15` once per death | Manager pairs victim A with managed killer B (keep+ak+flags). Goto ≤ 1/10 s. Stop at power/deaths/time. No teleport dodge. ahs off. | M |
