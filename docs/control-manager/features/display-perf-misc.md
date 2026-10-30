# Best practice: display, performance, safety & misc (F48–F63, F69/F28, F70 + manager needs)

Scope: F48–F53 overlays, F54 hide, F55 effects, F56 reduce graphics, F57/F58 backgrounds, F60 black screen, F61 hotkeys, F63 hidden zone errors, F69 + F28 hidden requests, F70 auto chat; plus manager-level (a) multi-slot performance, (b) alerts, (c) CLIENT_INFO.

Paths: game = `src/dragonboy252/java/nro/` (no prefix), hook = `src/dragonboy252/manager/nro/ManagerHook.java`, emulator = `src/taipt-emulator/java/`. Read from source only; nothing run. **[guess]** = inference, not verified. Policy reference: `docs/control-manager/MODS.md` §2.9 (support fully per game mechanics, flag "outside" as the user's responsibility, never block).

"Within game mechanics" (WGM) below means: the stock client would produce the same packets, in the same rhythm, from the same state. Client-only display changes that send nothing are WGM by definition (the server cannot see paint).

## 0. Cross-cutting findings (new or corrected)

1. **F55 "TDHS" is not paint-only.** `GameScr.isCharging()` returns `... || Char.myCharz().isFreez && !HideObjects.hideTdhs` (`GameScr.java:5169-5176`). `isCharging` gates skill touch (`:2900`), the touch/command path (`:3272`) and `doSelectSkill` (`:5232`, which sends `Service.selectSkill`). With `hideTdhs` on, a character frozen by Thái Dương Hạ San can select skills and press buttons that the stock client blocks. Outside mechanics while frozen. The charge skill itself is still blocked (`Char.java:1934`). The other three effect switches are paint-only.
2. **F60 black screen stops all game painting (verified, closes f48 §F60 "[unverified]").** `Display.repaint` queues a paint only when `current == d` (emulator `javax/microedition/lcdui/Display.java:32-38`); `EventDispatcher.serviceRepaints` returns at once when nothing is scheduled (`org/microemu/device/ui/EventDispatcher.java:61-74`). `TCanvas.run` keeps calling `update()` (`TCanvas.java:22-39`). So the game logic runs, GameCanvas paint does not.
3. **Game state is mutated inside paint.** `MobCapcha.paint` clears `GameScr.mobCapcha` on explode (`MobCapcha.java:55-58`); `GameScr.paint` advances `tFreeze` and resets `isUseFreez` (`GameScr.java:555-565`). Any "skip paint" design must keep painting at some rate, or captcha state never clears.
4. **Paint cost is paid per slot even when hidden.** The game thread calls `repaint(); serviceRepaints()` each frame (`TCanvas.java:24-26`); the event thread then runs `SwingDisplayComponent.repaintRequest` → `J2SEDeviceDisplay.paintDisplayable` → full MIDlet `paint` into an offscreen image (`SwingDisplayComponent.java:242-289`, `J2SEDeviceDisplay.java:55-85`), whether the tab is visible or not. Only the final Swing blit (`paintComponent`, `:53-72`) is skipped for hidden tabs.
5. **`EventDispatcher.maxFps` is a JVM-global static** (`EventDispatcher.java:7,84-88`, class in `org.microemu`, shared by all slot classloaders, `MIDletClassLoader.java:238-247` per DESIGN §2). Because `serviceRepaints` blocks until the paint runs, capping it also slows `update()` and every `gameTick % N` timer of every slot. Not a per-slot knob.
6. **Captcha is ignored by all mod autos.** Stock input checks `mobCapcha == null` in many places (`GameScr.java:2823,2841,2897,3092,3198,...`); `AutoThread.canRun` (`AutoThread.java:8-13`) and `TaiptMod.update` (`TaiptMod.java:863-955`) never do. Autos keep attacking/moving during a captcha.
7. **CLIENT_INFO sends no INFO blob.** Captured 3 × `-29/2` = 105 B (`docs/research/capture.md` table) = 35 B each = sub(1) + type(1) + zoom(1) + bool(1) + w(4) + h(4) + qwerty(1) + touch(1) + UTF(2+19 "MicroEmulator|2.5.0"). No blob. Resource lookup `getResourceAsStream("res\\info")` (`Service.java:616-622`) resolves relative to package `nro` → null **[guess on resolution, consistent with byte count]**. The jar does ship `info` (RAR, `info_1.txt`) and `info.txt` (RAR, `info_4.txt`) (`src/dragonboy252/resources/`).
8. **Map-load failure path sets `ServerListScreen.waitToLogin = true`** and calls `XMap.reloadCurrentMap` (`Controller.java:1214-1219`). `waitToLogin` is the auto-login trigger the manager deliberately avoids (DESIGN §3.2). Whether this is stock or mod is unknown **[guess: `resetToLoginScr`+`waitToLogin` stock, `XMap.reloadCurrentMap` mod]**. The manager must treat "returned to server list after map-load error" as `DISCONNECTED`, and the hook should clear `waitToLogin` on manager slots.

---

## F48 Map info overlay (always on)

1. **Stock:** none. Mod draws map name/id/zone, GMT+7 time, blinking "Tàn sát", pick/range lines (`ModInfoOverlay.java:126-230`), called when `isPaintRada==1 && !panel.isShow` (`GameScr.java:977-980`).
2. **WGM:** always (paint only, reads local state).
3. **Defects:** cannot be turned off; time is not zero-padded (`:128`).
4. **Design:** not a profile key. Manager reads the same data via snapshot (`map`, `mapId`, `zone`) and shows it in the account table; overlay stays for whoever watches the slot.
5. **Data:** snapshot `mapId=TileMap.mapID`, `zone=TileMap.zoneID` (hook already has `map`, `ManagerHook.java:172`).
6. Value: medium (table columns). Effort: S.

## F49 Players & bosses in map (`view2`)

1. **Stock:** no list. Stock client shows names above characters only. Data is pushed by server anyway (`-5` PLAYER_ADD `Controller.java:5514-5555`, `-6` remove).
2. **WGM:** list = yes (paint only). **Tap-to-teleport is outside:** `updateCharListTouch` → `TaiptMod.teleportTo` sends 3 `charMove` with a jump (`ModInfoOverlay.java:111-118`, `TaiptMod.java:957-967`); stock never jumps (see TANSAT.md for the TDLT exception).
3. **Defects:** list is wrong when `annguoi` is on (entries deleted, F54); mod list includes other manager accounts as "players".
4. **Design:** key `view2` bool, default off for unattended slots. Manager-side "people in map" column is the better tool (see alerts §b2): count of strangers, names on hover, siblings marked. In-game tap-teleport: leave as is, flagged "ngoài cơ chế" in catalog notes; manager never triggers it.
5. **Data/hook:** set = assign `ModInfoOverlay.showCharsInMap` + `Rms.saveRMSInt("PaintChar")` (f48 §F49). Snapshot `players` (see §b2).
6. Value: low as overlay, high as manager column. Effort: S.

## F50 / F51 / F53 Master info, pet info, check info (`view3`, `view4`, `view6`)

1. **Stock:** stats visible in panels (Panel tabs); pet stats only after opening the pet tab, which sends `petInfo` (`Panel.java:1032-1036`).
2. **WGM:** F50/F53 always (paint, local data). F51 is WGM as paint, **but its freshness depends on F69 `petInfo` polling** (outside). Without polling the numbers freeze at the last PET_INFO.
3. **Defects:** F53 mob HP line shows `holdEffID` as max HP and TDHS seconds = `handPointY` (`mod-features.md` F53, `ModInfoOverlay.java:349,413`) **[guess: field misnaming]**. F51 stamina % divides by `cMaxStamina` (0 before first PET_INFO → ArithmeticException caught? not caught in paint) **[guess]**.
4. **Design:** keys `view3`,`view4`,`view6` bool, default off on manager slots (nobody watches; saves paint). Manager shows master stats from snapshot instead. Pet stats: on demand, see F69 design (refresh ≤ 1/30 s only when a consumer needs it).
5. **Data:** snapshot `hp,hpMax,ki,kiMax,stamina,staminaMax,power,tn,gold,gem` from `Char.myCharz()`; `pet.power,pet.stamina,pet.staminaMax,pet.age` (age = ms since last PET_INFO). Set: assign flag + `saveRMSInt("InfoChar"/"InfoPet"/"CheckInfo")`.
6. Value: medium. Effort: S.

## F52 Farm stats (`view5`, FarmStats)

1. **Stock:** none.
2. **WGM:** always (local arithmetic).
3. **Defects:** "gold gained" = `xu` delta incl. spending/selling (`FarmStats.java:19,44-46`); resets when toggled either way (`TaiptMod.java:762-766`); pet power needs PET_INFO polling.
4. **Design:** do the stats in the **manager**, not the overlay: per account, sample `power`, `tn`, `gold`, `pet.power` each poll; show /h rates over a sliding 10-min and session window; reset on login. Overlay key `view5` optional, default off.
5. **Data:** same snapshot fields as F50; no hook command.
6. Value: high (multi-account income view). Effort: S–M.

## F54 Hide players / mobs / items (`annguoi`, `anquai`, `anitem`)

1. **Stock:** none (no hide option).
2. **WGM:** hiding by not painting = yes. Deleting from `vCharInMap` = changes client state (auto-flag, target lock, overlay, `findCharInMap` for `-5` re-add) — not seen by server, but it **breaks game logic**: e.g. stock code that looks up chars for attacks/effects finds nothing **[guess on consequences beyond mod features]**.
3. **Defects:** `clearOtherChars` deletes while iterating, skipping the next element (`HideObjects.java:24-31`), every 5 ticks (`TaiptMod.java:929-931`); keeps bosses (`cTypePk==5`). Breaks F49, F71, F72, KeepTarget. `clearItemMap`/`clearMobs` dead. Mobs/items are paint-skip only (`GameScr.java:674,721`).
4. **Design:** `anquai`, `anitem` as is (paint skip), bool, default off; for performance prefer F56. `annguoi`: reimplement as **paint skip** — add `!HideObjects.hideChar || c.me || c.cTypePk==5` guard at the char paint loop in `GameScr.paint` (via `apply_hooks.py`, regen-safe) and stop calling `clearOtherChars` on manager slots (hook forces `hideChar=false` until the paint-skip patch exists). Then `annguoi` joins the catalog.
5. **Data/hook:** assign `HideObjects.hideMob/hideItem` + `saveRMSInt("RemoveMob"/"RemoveItem")`. Snapshot `mod.anquai`, `mod.anitem`.
6. Value: low–medium (perf). Effort: S (mob/item), M (player paint-skip patch).

## F55 Remove effects (aura, bomb/QCKK, fusion, TDHS)

1. **Stock:** effects drawn; native `lowGraphic` already drops some (`Char.java:1126,1200`, `GameScr.java:1122`).
2. **WGM:** aura, bomb/QCKK, fusion = yes (paint, `Char.java:955,1109,2097,5731`, `GameScr.java:604,1120`). Bomb/QCKK also removes screen shake (`GameScr.java:604-607`) — paint. **TDHS = outside while frozen** (finding 0.1): it also lifts the input lock.
3. **Defects:** menu-only (no chat command, `TaiptMenu.java:222-236,429-433`); TDHS input side effect.
4. **Design:** catalog key `fx` = {aura, bombQckk, fusion} → WGM. Separate key `fxTdhs` with label "Ngoài cơ chế khi bị TDHS: bỏ khoá thao tác". Better: patch `GameScr.java:5175` to keep `isFreez` in `isCharging` and apply `hideTdhs` only to the white flash at `:555` (regen via `apply_hooks.py`); after that `fxTdhs` is WGM. Default all off; on for "low-CPU" profiles.
5. **Hook:** assign `HideObjects.hideAura/hideBombQckk/hideFusion/hideTdhs` + `saveRMSInt("SuperEff"/"BombQCKK"/"Fusion"/"TDHS")`. Snapshot `mod.fx*`.
6. Value: medium (perf in crowded maps). Effort: S; TDHS patch S.

## F56 Reduce graphics (`xdh`)

1. **Stock:** native option `lowGraphic` (settings, needs restart: `SoundMn.java:153-160`, `LoginScr.java:541-547`, read at `GameCanvas.java:1069-1070`).
2. **WGM:** always (paint only). Native `lowGraphic` is literally a stock setting.
3. **Defects:** `enabled = reduceGraphic || lowGraphic` (`ReduceGraphics.java:4`) → "off" does not persist if native low is on (f48 §F56).
4. **Design:** key `xdh` bool, **default ON for manager slots** (largest paint saving: background, effects, decorative tiles, `GameScr.java:773-813`, `BackgroudEffect.java:59,258,...`, `GameCanvas.java:466`). Also write native `lowGraphic=1` in the slot RMS before load when the profile asks for "low-CPU" (stock path, takes effect at start). Per-slot. Manager shows a "Nhẹ máy" badge.
5. **Hook:** assign `ReduceGraphics.enabled` + `saveRMSInt("reduceGraphic")`; for off also `lowGraphic=0`. Pre-launch: write `vjlowGraphic` with slot EMPTY (DESIGN §3.3 pattern).
6. Value: high. Effort: S.

## F57 Background color / F58 Custom background image

1. **Stock:** map background art.
2. **WGM:** yes (paint). F58 also reads an arbitrary `file://` path (`CustomBackground.java:20-56`) — local security issue, not mechanics.
3. **Defects:** precedence image > xdh > color (`GameCanvas.java:464-469`); F58 form text fields stale (f48 B3).
4. **Design:** not in manager catalog. F57 harmless (key `bgColor` int -1..0xFFFFFF possible later, low value). F58: force `backgroundMode=1` on manager slots and exclude `BG_Image` from per-account RMS sync (MODS §4.3 already lists `BG_Image`; recommend dropping it from the allowlist).
5. **Hook:** F57 assign `HM.backgroundColor` + `saveRMSString("ColorBG")`.
6. Value: low. Effort: S.

## F60 Black screen (key `s`)

1. **Stock:** none. Closest stock behaviour: a phone with a slow CPU.
2. **WGM:** not painting = yes. Forcing frame period to 100 ms (`BlackScreenCanvas.java:34-39`) = game runs at 10 fps → movement and mod timers 2.5× slower; this is "slow device", WGM for frame period ≥ the stock period **[guess: stock J2ME period ≈ 40 ms; mod default 40]**.
3. **Defects:** fights F59 ownership (`keyPressed` restores `savedDelay`, `:12-17`); captcha cannot clear while shown (finding 0.3); any SetupForm save calls `setCurrent(GameCanvas)` and leaves delay at 100 (f48 B3); ManagerHook ticks become 100 ms (hook already moving to wall-clock, MODS §2.8).
4. **Design:** do **not** expose F60. Replace with manager "hidden-slot render mode" (§a). Hook forces `BlackScreenCanvas.isShowing=false` path off: hotkeys off (F61) prevents `s`.
5. **Hook:** none beyond forcing hotkeys off.
6. Value: superseded. Effort: —.

## F61 Mod menu, floating buttons, hotkeys (`hotkey`)

1. **Stock:** stock keys only; `m` opens the mod menu always (`GameScr.java:3192-3196`).
2. **WGM:** keys c (capsule 193/194), b (Bông tai 454/921), z (zone panel) = stock actions faster (WGM). j/k/l (XmapStep), g (teleport, outside), s (F60), x (xmap) — depends on the target feature.
3. **Defects:** emulator "sync key" (`EmulatorSlotPanel.isSyncKeyEnabled`, `:590`) can broadcast one keypress to all slots → `g`/`s` on every account at once **[guess on sync scope]**.
4. **Design:** key `hotkey` bool, **force off on manager slots** (default). Manager offers its own explicit actions instead (later "lệnh nhanh"). Per-slot.
5. **Hook:** assign `HM.hotkeyEnabled=false` + `saveRMSInt("HotKey",0)`.
6. Value: low. Effort: S.

## F63 Hidden zone-change errors (always on)

1. **Stock:** shows dialog "Không thể đổi khu vực..." and info "Chưa thể chuyển".
2. **WGM:** yes (suppresses display; server sees nothing).
3. **Defects:** `InfoMe.addInfo` stops XMap on any info containing "khu vực này" (`InfoMe.java:61-63`); prints maintenance number as debug info (`AutoOnOff.java:58`); `startOKDlg` also feeds `AutoUpPotential.checkStopMessage` (`GameCanvas.java:2726`). Swallowed errors hide why zone autos (F08, F36) fail.
4. **Design:** keep suppression (it prevents modal dialogs from blocking an unattended slot), but **record** them: hook keeps a ring buffer of the last 20 suppressed messages + count; manager shows them in account details and in the alert log as "info". Maintenance notices ("bảo trì … phút") become a manager alert (high, all slots, deduped) — the manager, not F67, decides to log out.
5. **Hook:** needs an `apply_hooks.py` line in `startOKDlg` / `addInfo` filter branches calling `ManagerHook.note(kind, text)`. Snapshot `notes.seq`, `notes` (last N).
6. Value: medium. Effort: S.

## F69 Hidden periodic requests + F28 home auto-pick

1. **Stock:** `openUIZone` only when the zone panel opens (`Panel.java:977,1048`, `GameScr.java:3148`, `GameCanvas.java:381`); `petInfo` only on pet tab (`Panel.java:1034`); `pickItem` only with a real `itemMapID` or `npc.idItem` (`GameScr.java:446,1770`). Mod: `openUIZone` every 20 ticks, `pickItem(-1)` every 10 ticks at home, `petInfo` every 20 ticks (`TaiptMod.java:917-927`), `nudgeCharMove` (1-px `charMove`) after each map load (`Controller.java:1224`, `PetHelper.java:31-37`), `reloadCurrentMap` on load error (`Controller.java:1219`, `XMap.java:368-372`).
2. **WGM:** none of the periodic ones. Captured: 506/909 C>S (56 %) of an idle session (`capture.md` "Phát hiện" 1). `pickItem(-1)` is a value the stock client never sends; server effect unknown **[guess]**. `nudgeCharMove` is a 1-px move the stock client does not send.
   - **WGM replacement predicate:** a request is WGM when it follows a user-equivalent action (opening the zone panel / pet tab) at human rate. Proposal: ≤ 1 per 30 s per consumer, and only while the consumer is active **[guess on "human rate"]**.
3. **Consumers that break if removed:** `rankName2.length` (F36 `BossZoneScanner.java:88`); pet stats (`myPetz()`): F32 `AutoPetBean`, F30 `AutoExitOnPetPower`, F52 `FarmStats`, F51 overlay, F31 `AutoKaioken`.
4. **Design:**
   - Patch (`apply_hooks.py`) the three lines in `TaiptMod.update` to call `ManagerHook.allowZonePoll()` / `allowPetPoll()` / `allowHomePick()`; on manager slots these return true only when due.
   - `openUIZone`: only when F36 `sb` is on and the scanner is about to choose a zone (once per zone change); or user clicks "Xem khu" in manager (one request, then show zone table from `-29`'s response). Default otherwise: never.
   - `petInfo`: when a pet consumer is enabled, once per `petPollSec` (default 60, min 30, jitter ±20 %); never when none is enabled.
   - `pickItem(-1)`: off (default) on manager slots; flagged "ngoài cơ chế, hiệu ứng server chưa rõ". Home pickup of real items is covered by `anhat` with real ids.
   - `nudgeCharMove`: off on manager slots (bool `nudge`, default off) **[guess: it exists to refresh position for others; no evidence it is needed]**.
   - Failure handling: if a consumer finds data older than 2 × period, it pauses itself with `need:data` rather than polling harder.
   - Manager shows per-slot "Gói/phút" (C>S count from hook counter) to make polling visible.
5. **Hook:** counters `net.c2s` (wrap `Session_ME.sendMessage` count — requires a hook line) **[optional]**; keys `poll.zone`, `poll.pet` (sec, 0=off), `homePick`, `nudge`.
6. Value: high (largest traffic anomaly). Effort: S–M (needs regen-safe patch).

## F70 Auto chat (`atc`)

1. **Stock:** user chats manually; map chat `CHAT_MAP` via `Service.chat` (`Service.java:632-646`), world chat `chatGlobal` → `CHAT_THEGIOI_CLIENT` from the chat panel (`Service.java:983-994`, `Panel.java:2014`). World chat costs gems (mod checks ≥ 5, `AutoChat.java:27`) **[guess: cost is server-side]**.
2. **WGM:** a message the user wrote, sent through the stock path, at a human interval. Repeating text on a timer is client-legal but is the typical spam/bot pattern; frequency is the user's responsibility. Outside: "world" mode actually sends map chat (`AutoChat.java:23-29`); content that equals a mod command runs the command (`Service.chat` → `handleChatCommand`).
3. **Defects:** default content is an advert "Mod by Hùng Hero" (`AutoChatSetupForm.java:80-98`); `chatIndex` out of bounds after content change silently stops (`AutoChat.java:37`); splits on every pass.
4. **Design:** key `atc` bool + `chatText` (list of lines) + `chatMode` (map|world) + `chatEverySec` (default 60, min 10) + random jitter 0–30 %. Hook sends map chat **directly** (`new Message(CHAT_MAP)`, bypass `handleChatCommand`) and world chat via `chatGlobal`. Empty content = off (no default text). Reset `chatIndex=0` on change. Manager staggers accounts in the same group (offset = index × interval/N). Reject lines matching a mod command. Per-account content (not group) recommended.
5. **Hook:** `AutoChat.isEnabled`, `HM.autoChatType/Content/Delay` + write `Setup_AutoChat` (f48 B1). Better: own `ChatScheduler` in hook. Snapshot `chat.sent`, `chat.next`.
6. Value: low. Effort: S.

---

## (a) Multi-slot performance

**Mechanics:** per slot, one game thread loops `update → repaint → serviceRepaints → sleep(gameSpeedDelay − elapsed, min 2 ms)` (`TCanvas.java:22-39`); one event thread runs the full MIDlet paint into an offscreen `J2SEMutableImage` (finding 0.4); plus AutoThread at ~100 ms (`AutoThread.java`), Firebase thread idle forever (f48 §0.3), timers in `Display` (`Display.java` constructor schedules ticker/gauge tasks at `Ticker.PAINT_TIMEOUT`). Every slot has its own classloader → own copy of game classes and image caches (DESIGN §2) **[guess: images dominate heap]**.

| Lever | Saves | WGM? | Recommendation |
|---|---|---|---|
| F56 `xdh` on | most paint work (bg layers, effects, tiles) | yes | default on for manager slots |
| native `lowGraphic=1` (RMS before load) | further stock paint branches, dust/clouds | yes (stock setting) | on in "low-CPU" profile |
| F55 aura/bomb/fusion, F54 mob/item paint-skip | paint in crowded maps | yes | optional |
| Overlays F49–F53 off | text paint + `vCharInMap` scans each frame | yes | default off |
| **Hidden-slot paint throttle** (new) | most remaining paint for slots not on screen | yes (server never sees paint) | see below |
| Frame period `td` > 40 ms | update + paint CPU | yes as "slow device", but slows movement, autos, timers | not default; never < 40 (outside, `CHECK_MOVE` `GameScr.java:4855-4863`) |
| `EventDispatcher.maxFps` | paint rate | global, also slows `update` (finding 0.5) | do not use |
| F60 black screen | all paint | paint yes, forced 100 ms no | do not use (F60) |
| Remove F69 polling | network + response processing (~66 KB/226 s, `capture.md`) | brings closer to stock | yes (F69) |
| Kill Firebase thread (`FirebaseRemoteControl.running=false`) | one idle thread/slot | n/a | yes, on slot start |

**Hidden-slot render mode (design):**
- Hook flag `render` = `full` | `low` set by manager per slot. In `low`, `GameCanvas.paint` (via one `apply_hooks.py` line at its top) returns early unless `now − lastPaint ≥ lowPaintMs` (default 1000 ms → ~1 fps). Paint still runs, so in-paint state (captcha clear, TDHS timer) progresses, only later.
- The emulator-side alternative (skip `repaintRequest` for hidden slots) is equivalent but must still call the MIDlet paint occasionally for the same reason; prefer the game-side line (per slot, no global static).
- Manager sets `low` when the slot is not visible (tabbed mode: not the selected tab; grid: user option "giảm vẽ ô nhỏ") and `full` when shown, when the user clicks into it, or on any alert ≥ high.
- `gameSpeedDelay` stays owned by the manager at 40 ms; update rate unchanged, so autos behave the same.
- Snapshot `fps` (`GameCanvas.fps`, `GameCanvas.java:1998-2003`) and `frameMs` (update+paint time) per slot; manager shows a per-slot CPU proxy and JVM heap (`Runtime`) in the status bar.
- Failure: if `fps` in `full` drops < 10 for 30 s, manager warns "máy quá tải" and suggests `xdh`/fewer slots; never changes frame period itself.

Value: high (10 slots). Effort: M (hook line + manager visibility tracking).

## (b) Alerts

**Mechanics / sources:**

| Alert | Source cmd / state | Evidence |
|---|---|---|
| Captcha | `-85 MOB_CAPCHA`: type 0 image + keys → `GameScr.mobCapcha = new Mob()`; type 1 `isAttack`; type 2 `explode` → cleared in paint | `Controller.java:2732-2753`, `MobCapcha.java:55-58`; anti-bot: wrong 5× → temporary lock (`external.md` §2.2 item 1) |
| Stranger enters map | `-5 PLAYER_ADD` → `vCharInMap.addElement` | `Controller.java:5514-5555` (the `:2052` case is only an info-text fallback) |
| Boss in map | `Char.cTypePk == 5` in `vCharInMap` | `BossNotify.java:84`, `ModInfoOverlay.java:51` |
| Boss appears (world) | `93 CHAT_VIP` → `GameScr.chatVip` → `BossNotify.onServerChat` (text starts "boss") | `Controller2.java:774-777`, `GameScr.java:536-549`; channel inferred (`gameplay.md` §5.6). `-75 NPC_BOSS` is mob elite level, not a world boss (`Controller.java:5228-5246`) |
| Low HP | `-30/14` & `ME_LOAD_HP` → `Char.myCharz().cHP/cHPFull` | `Controller.java:1519-1522`, `capture.md` |
| Stamina 0 | `-68 STAMINA`, `-69 MAXSTAMINA` | `Controller.java:3137-3141`; at 0 server refuses attacks (`external.md` line 86) |
| Dead | `TaiptMod.isMeDead()` / ME_DIE | `Controller.java:5264` |
| Disconnect | `Controller.onDisconnected` → `mSystem.onDisconnected` → dialog + `resetToLoginScrz` | `Controller.java:1227-1238`, `mSystem.java:88-107`; snapshot `connected` (`ManagerHook.java:168`) |
| Maintenance | info text "bảo trì … phút" | `AutoOnOff.java:55-58` |

**WGM:** all alerts only read data the server already sent → WGM. Reactions: pausing autos is always WGM. Auto-solving captcha is outside and is the clearest anti-bot trigger (`proposals.md` §4) → not offered.

**Defects now:** nothing alerts; autos ignore captcha (finding 0.6); boss list max 5, stale, `formatElapsed` uses `% 3660` (`BossNotify.java:36`).

**Design:**
- **Hook latches events** (manager polls 1 s; events are transient): counters `ev.captcha` (+ `captcha=1` while `mobCapcha != null`), `ev.playerAdd` with last names, `ev.boss` with last text, `ev.disc`. Hook lines: one in `-85` handler, one after `vCharInMap.addElement` (`Controller.java:5555`), one in `chatVip`. State fields read each snapshot: `hp%`, `stamina`, `dead`, `connected`, `bossInMap`.
- **Captcha (critical):** hook immediately sets a global `ManagerHook.paused=true`; pause gate needs `apply_hooks.py` lines: `if (ManagerHook.paused) return;` at the top of `AutoThread` body (inside `canRun`) and `TaiptMod.update`. No per-feature flag flipping, so profile state stays intact. Manager: sound + OS notification (`java.awt.SystemTray`/`Toolkit.beep`), raise window, select slot (`MultiScreenPanel.setActiveSlot`), set render `full`. Resume: auto when `mobCapcha == null` and `MobCapcha.explode` passed, plus 3–10 s random wait; option "chờ người dùng bấm Tiếp tục" (default on). Wrong-answer count shown (type 0 again after input).
- **Stranger (high, optional pause):** stranger = not self/pet/mini-pet/boss/NPC-like names (same filter as `ModInfoOverlay.java:41-47`) **and not a character of another manager account** (manager knows all `char` names from snapshots). Per-profile action: notify | pause autos | pause + change zone (zone change sends `requestChangeZone`, WGM at human rate). Debounce 5 s; one alert per name per map.
- **Low HP (medium):** `hp% ≤ hpAlert` (default 20) for 2 polls; dead → high.
- **Stamina 0 (medium):** `stamina == 0` → pause attack autos (server refuses anyway; continuing spams futile attacks); resume when > 0.
- **Disconnect (high):** `connected=false` or screen back to SERVER_LIST from IN_GAME → `DISCONNECTED` (DESIGN §3.4). No auto relogin by default.
- **Boss (info/high):** dedupe across slots by (normalized text, 60 s) since every slot gets the same `CHAT_VIP`; one global "Lịch boss" list; high only if boss is in a slot's current map.
- **Surfacing across 10 slots:** one alert queue (severity, account, slot, time, text, ack); account table column "Cảnh báo" with the highest open severity; tab title badge per slot; sound only for critical/high, rate-limited to 1 per 10 s globally; per-type mute; log to `manager/alerts.log`.

Value: high (captcha, disconnect). Effort: M.

## (c) CLIENT_INFO identification

**Mechanics:** after the key exchange the client sends `-29/2`: `byte clientType, byte zoom, bool false, int w, int h, bool qwerty, bool touch, UTF platform+"|2.5.0"`, optionally `ushort len + INFO blob` (`Service.java:601-623`; duplicated for session 2 at `Controller.java:242-259`). This build sends `clientType=1, zoom=1, w=989, h=524, qwerty=0, touch=1, "MicroEmulator|2.5.0"`, no blob (`capture.md`; finding 0.7). The platform string comes from the emulator: `SlotMicroEmulator.getAppProperty("microedition.platform") = "MicroEmulator"` (`org/microemu/app/util/SlotMicroEmulator.java:31-33`; also `Common.java:123`, `MIDletSystemProperties.java:105`) — settable per slot in emulator code. `w/h` = slot canvas size at start (`TCanvas` constructor) **[guess: depends on emulator device/slot size]**.
- Reference PC client (third-party headless, DataNRO): `typeClient=4, zoom=1, 0, w=720, h=320, qwerty=true, touch=true, "Pc platform xxx|2.5.0"`, then `uint16` length + RAR `INFO` blob (https://github.com/ElectroHeavenVN/DataNRO, `HeadlessClient/EHVN.DragonBoyOnline.TeaMobiMsgHandler/TeaMobiMsgSender.cs`, `SetClientType`). The jar's `info.txt` is a RAR containing `info_4.txt`, matching the name in that blob **[guess: same bytes; not compared]**.
- What the server does with it is unknown (`external.md` §2.2 item 7 [SUY LUẬN]). Private-server source only stores it (`Session.setClientType`, `external.md` line 296).

**WGM predicate:** sending whatever this J2ME client sends on this host is "the game client as installed" (WGM for the J2ME build). Changing the identity fields is **outside** (it misreports the client) and is the user's decision.

**Risks if the user chooses "present as stock PC":**
- `clientType` is used client-side too: `mSystem.clientType != 1` enables clouds/fog (`BackgroudEffect.java:233,247,830,840`), `!=3 && !=5` in `GameScr.java:1122`; server may send PC-specific data or expect PC behaviour (other packets, resolution, assets) **[guess]**. A J2ME client claiming PC while behaving like J2ME is a more distinctive fingerprint than an honest emulator string.
- Blob: sending the shipped blob byte-exact requires fixing the decompiled read; wrong length/bytes would be an anomaly.
- Even unchanged, 10 slots from one IP with identical `MicroEmulator|2.5.0` + 989×524 cluster together; IP limits exist (`external.md` §2.2 item 3). Changing CLIENT_INFO does not address the IP limit, the polling signature (F69) or `CHECK_MOVE`.
- Not checkable offline: needs a baseline capture of a stock client (`proposals.md` §5.1).

**Design (manager offers, user decides):** setting `clientIdentity` per account: `asIs` (default, WGM) | `custom` (fields: platform string, clientType, w×h, qwerty/touch, blob on/off) with a one-time confirmation "Ngoài cơ chế: khai sai loại client — trách nhiệm người dùng". Implementation: emulator per-slot app property for platform; hook command applied before connect for the other fields (the hook already runs on SERVER_LIST, `ManagerHook` login steps). Manager shows the identity in account details. Recommend first fixing F69 (removes the largest known signal) and capturing a stock baseline before anyone changes identity.

Value: unknown (no evidence the server uses it). Effort: M (emulator + hook + blob fix).

---

## Summary table

| key | feature | within-mechanics predicate | best-practice summary | effort |
|---|---|---|---|---|
| (none) | F48 map overlay | always (paint) | keep; manager table shows map/zone from snapshot | S |
| `view2` | F49 players in map | list: always; tap-teleport: never (3-jump `charMove`) | default off; manager "people in map" column instead | S |
| `view3` `view4` `view6` | F50/F51/F53 info | always as paint; F51 freshness needs pet poll (outside unless on-demand) | default off; manager shows stats from snapshot | S |
| `view5` | F52 farm stats | always | compute rates in manager per account; overlay optional | S–M |
| `anquai` `anitem` | F54 hide mobs/items | always (paint skip) | as is, default off | S |
| `annguoi` | F54 hide players | only as paint-skip; current list deletion breaks game logic | force off until paint-skip patch; then include | M |
| `fx` | F55 aura/bomb/fusion | always (paint) | include, default off | S |
| `fxTdhs` | F55 TDHS | outside while frozen (lifts input lock, `GameScr.java:5175`) | patch to paint-only, then WGM; until then flag | S |
| `xdh` (+`lowGraphic`) | F56 reduce graphics | always; `lowGraphic` is a stock setting | default ON for manager slots | S |
| `bgColor` | F57 bg color | always | optional, low value | S |
| — | F58 bg image | paint yes, arbitrary file read | force off; drop `BG_Image` from RMS sync | S |
| — | F60 black screen | no paint = yes; forced 100 ms frame = slow device | not exposed; replaced by hidden-slot render mode | — |
| `hotkey` | F61 hotkeys | c/b/z yes; g/x/s per target feature | force off on manager slots | S |
| (always) | F63 hidden zone errors | always (display only) | keep suppression, log to manager, maintenance → alert | S |
| `poll.zone` `poll.pet` `homePick` `nudge` | F69 + F28 | only on user-equivalent action at human rate; `pickItem(-1)` and 1-px nudge never | remove periodic sends; on-demand per consumer (≥ 30–60 s, jitter); home pick and nudge off | S–M |
| `atc` | F70 auto chat | user text via stock path at human interval; command-like text and fake "world" mode outside | own scheduler, real `chatGlobal`, bypass command parser, no default text, stagger | S |
| `render` | (a) hidden-slot paint | always (paint invisible to server); frame period < 40 ms outside | paint ~1 fps when slot hidden, full on view/alert; frame period fixed 40 ms; `xdh` default on; kill Firebase thread; no `maxFps` | M |
| `alerts.*` | (b) alerts | reading always WGM; pausing WGM; auto-solving captcha outside | hook latches events; captcha → global pause + bring slot forward; strangers exclude own accounts; dedupe boss across slots; one queue | M |
| `clientIdentity` | (c) CLIENT_INFO | as-installed = WGM; changing fields = outside | default as-is; optional custom identity with confirmation; capture stock baseline and fix F69 first | M |
