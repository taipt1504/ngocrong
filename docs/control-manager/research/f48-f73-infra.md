# Mod control: F48–F73 and infrastructure

Paths are relative to `src/dragonboy250/java/nro/` unless stated otherwise. "HM" means `TaiptMod`. "hcc(x)" means `TaiptMod.getInstance().handleChatCommand(x)`. Everything was read from source; nothing was run. Items marked **[unverified]** are inferences.

## 0. Design-critical findings (read first)

1. **`exit()` kills the hook.** `AutoExitOnPetPower.update` calls `TaiptMidlet.instance.exit()` (`AutoExitOnPetPower.java:16`). That sets `TCanvas.bRun=false` (`TaiptMidlet.java:41`), which ends the game loop (`TCanvas.java:23`), so `ManagerHook.tick` never runs again.
   - `out` with `petPowerExitLimit=0` (the default when RMS `PowerPet` is absent) exits on the next AutoThread pass.
   - The manager must force `AutoExitOnPetPower.isEnabled=false`.
2. **`resetToLogin` collides with manager login.** `AutoReconnect.resetToLogin()` (`AutoReconnect.java:11-25`) closes the session and sets `ServerListScreen.waitToLogin=false`, `LoginScr.isContinueToLogin=false` and `LoginScr.timeLogin=0`. Three features call it:
   - LagChecker (`LagChecker.java:14`);
   - AutoOnOff (`AutoOnOff.java:13,29`);
   - nothing else in mod code.

   Separately, `AutoOnOff.updateAutoOn` presses `serverScreen.perform(3)` from `ServerListScreen.update` when `isAutoReconnect` is set (`ServerListScreen.java:100-102`, `AutoOnOff.java:92-96`). That is the same action as the manager's login step 2 (`ManagerHook.java:147`).
   - The manager must force `AutoReconnect.isAutoReconnect=false` and `LagChecker.enabled=false`.
3. **Firebase runs chat commands off the game thread.** `FirebaseRemoteControl.run` calls `handleChatCommand` on its own thread (`FirebaseRemoteControl.java:50`).
   - That thread is started unconditionally by AutoThread (`AutoThread.java:29` → `FirebaseRemoteControl.java:12-18`). It loops forever and only acts when `remoteControlMode==0` and a URL is configured (`:99`).
   - It can send `alogin` or `out`, and it races game statics.
   - The setting persists in RMS `Setup_Controller`. The manager must force `HM.remoteControlMode=1` after every slot start.
4. **`gameSpeedDelay` is the frame period** (`TCanvas.java:31`). `td`/F59 therefore changes how often `ManagerHook.tick` runs. That shifts `CONNECTED_TICKS=25` (which assumes about 40 ms frames, `ManagerHook.java:25`) and `SNAPSHOT_EVERY`. F60 black screen sets the delay to 100.
   - Either own `gameSpeedDelay` or make manager timing use milliseconds.
5. **Use direct assignment, not toggles.** Almost every UI path is a blind `x = !x` with no "set to" form. Recommended pattern, run in `tick()` on the game thread:
   - assign the static;
   - replicate the side effects (RMS write, `FarmStats.reset()`, and so on).

   Calling the toggle command only when `current != desired` is acceptable only for flags nothing else writes.
   - Flags AutoThread writes asynchronously, at about 100 ms: `LockPlayer.enabled` (`LockPlayer.java:161`) and `HM.autoOpenMysteryCapsule` (`AutoThread.java:54`).
   - For these, read-then-toggle is racy, so assign directly.
6. **RMS is per slot, not per account.** Non-persisted statics survive a relogin in the same process: `alogin`, `sz`, `checklag`, `atc` on/off, `cflag`, `gsm`, `out`.
   - Apply the full profile after every successful login. Treat RMS-persisted values as slot state, and overwrite them per account.

## Part A — F48–F73

### F48 Map info overlay (always on)
- **State:** none. `ModInfoOverlay.paintModInfo` is called unconditionally when `isPaintRada==1 && !panel.isShow` (`GameScr.java:977-980`, `ModInfoOverlay.java:126-129`).
- **Set:** not applicable. **Persisted:** no. **Remote fit:** n/a (always on).

### F49 Players and bosses in map (`view2`)
- **State:** `ModInfoOverlay.showCharsInMap` (static boolean). Initialized as `loadRmsBool("PaintChar")` (`ModInfoOverlay.java:11`), so default false.
- **Read:** `ModInfoOverlay.showCharsInMap`.
- **Set:**
  - chat `view2`: `handleValueCommand` → `Rms.saveRMSInt("PaintChar", (showCharsInMap = !showCharsInMap) ? 1 : 0)` plus info (`TaiptMod.java:750-753`);
  - menu `perform(12)` → hcc("view2") followed by `showDisplayMenu()`, which opens a panel (`TaiptMenu.java:192-195`).
- **Side effects:**
  - while on, `TaiptMenu.update` calls `updateCharListTouch` (`TaiptMenu.java:694-696`);
  - a tap on a name teleports there (`ModInfoOverlay.java:111-118`).
- **Idempotent:** `showCharsInMap = v; Rms.saveRMSInt("PaintChar", v ? 1 : 0)`.
- **Persisted:** yes, `vjPaintChar`, 1 byte, loaded at `ModInfoOverlay` class init (lazy, first touch).
- **Remote fit:** yes. Display only; harmless.

### F50 Master info (`view3`)
- **State:** `ModInfoOverlay.showMasterInfo`, RMS `InfoChar` (`ModInfoOverlay.java:8`).
- **Set:** chat `view3` (`TaiptMod.java:754-757`); menu `perform(13)` (`TaiptMenu.java:196-199`).
- **Idempotent:** assign the field and `saveRMSInt("InfoChar")`.
- **Persisted:** yes (lazy class init). **Remote fit:** yes.

### F51 Pet info (`view4`)
- **State:** `ModInfoOverlay.showPetInfo`, RMS `InfoPet` (`:9`).
- **Set:** chat `view4` (`TaiptMod.java:758-761`); menu `perform(14)`.
- **Idempotent:** assign the field and `saveRMSInt("InfoPet")`. **Remote fit:** yes.

### F52 Farm stats (`view5`, FarmStats)
- **State:** `ModInfoOverlay.showUpInfo`, RMS `InfoUp` (`:13`). Counters `FarmStats.startPower/startPetPower/startGold/startTime` (static long, -1, `FarmStats.java:4-7`).
- **Set:** chat `view5` toggles the flag, saves, and calls `FarmStats.reset()` in **both** directions (`TaiptMod.java:762-766`). Menu `perform(78)` (`TaiptMenu.java:461-464`).
- **Side effect:** `reset()` is a no-op unless `Char.myCharz().cPower > 0` (`FarmStats.java:17`), so in game only. `paint` re-resets if power drops (`:39-40`).
- **Idempotent:** assign the field, `saveRMSInt("InfoUp")`, then `FarmStats.reset()` if a counter reset is wanted.
- **Remote fit:** yes. The manager can read the counters for its own stats.

### F53 Check info (`view6`)
- **State:** `ModInfoOverlay.showCheckInfo`, RMS `CheckInfo` (`:12`).
- **Set:** chat `view6` (`TaiptMod.java:767-769`); menu `perform(80)`.
- **Idempotent:** assign the field and `saveRMSInt("CheckInfo")`. **Remote fit:** yes (display).

### F54 Hide players, mobs, items (`annguoi`, `anquai`, `anitem`)
- **State:** `HideObjects.hideChar/hideMob/hideItem`, RMS `RemoveChar/RemoveMob/RemoveItem` (`HideObjects.java:4-6`).
- **Set:**
  - chat (`TaiptMod.java:516-532`), for example `Rms.saveRMSInt("RemoveChar", (HideObjects.hideChar = !HideObjects.hideChar) ? 1 : 0)`;
  - menu `perform(16/17/18)`, which also opens a panel (`TaiptMenu.java:207-218`).
- **Side effect:** with `hideChar` on, `TaiptMod.update` calls `clearOtherChars` every 5 ticks (`TaiptMod.java:929-931`). That deletes entries from `GameScr.vCharInMap` and breaks F49, F71, F72 and target lock.
- **Idempotent:** assign the field and save the RMS key.
- **Persisted:** yes. Loaded at HideObjects class init (lazy).
- **Remote fit:**
  - `anquai`/`anitem`: yes;
  - `annguoi`: partial. It is destructive to game state and conflicts with F71/F72.

### F55 Remove effects: aura, bomb/QCKK, fusion, TDHS
- **State:** `HideObjects.hideAura/hideBombQckk/hideFusion/hideTdhs`, RMS `SuperEff/BombQCKK/Fusion/TDHS` (`HideObjects.java:7-10`).
- **Set:** menu only, `TaiptMenu.perform(20/21/22/68)` (`TaiptMenu.java:222-236,429-433`). Each one toggles, saves, adds info and calls `showEffectMenu()` (panel). There is no chat command.
- **Idempotent:** replicate the menu without the panel: `HideObjects.hideAura = v; Rms.saveRMSInt("SuperEff", v ? 1 : 0)`, and the same for the other three.
- **Persisted:** yes (lazy). **Remote fit:** yes.

### F56 Remove graphics (`xdh`)
- **State:** `ReduceGraphics.enabled`, initialized as `loadRmsBool("reduceGraphic") || loadRmsBool("lowGraphic")` (`ReduceGraphics.java:4`).
- **Set:** chat `xdh`: `Rms.saveRMSInt("reduceGraphic", (ReduceGraphics.enabled = !ReduceGraphics.enabled) ? 1 : 0)` (`TaiptMod.java:462-466`).
- **Idempotent:** assign the field and save `reduceGraphic`.
- **Caveat:** if game-native RMS `lowGraphic==1`, "off" does not survive a restart.
  - `lowGraphic` is written by `SoundMn.java:156-159` and `LoginScr.java:541-545`.
  - To persist "off", also write `lowGraphic=0`. Doing so also changes native `GameCanvas.lowGraphic` on the next start (`GameCanvas.java:1069-1070`).
- **Remote fit:** yes. Useful for CPU with many slots.

### F57 Background color
- **State:** `HM.backgroundColor` (int, -1 means off, `TaiptMod.java:8`). RMS `ColorBG` (string).
- **Set:** UI only. Menu `perform(70)` → `ModSettingInput.openInput(strColorBg, ...)` (`TaiptMenu.java:437-438`). Text submit → `ModSettingInput.handleInput` sets the value when it is in -1..16777215 and calls `saveRMSString("ColorBG")` (`ModSettingInput.java:174-185`).
  - `handleInput` depends on `ChatTextField.gI().strChat` and resets the chat field (`:50,202`), so do not call it.
- **Idempotent:** `HM.backgroundColor = v; Rms.saveRMSString("ColorBG", String.valueOf(v))`.
- **Precedence** (`GameCanvas.java:464-469`): custom image (F58) wins, then `ReduceGraphics.enabled`, then color.
- **Persisted:** yes. Loaded in `HM.loadSettings` (`TaiptMod.java:826-828`). **Remote fit:** yes.

### F58 Custom background image
- **State:** `HM.backgroundMode` (byte, 0 = on, 1 = off, default 1) and `HM.backgroundImagePath` (String, ""). The image is `CustomBackground.bgImage`.
- **Set:** form `HM.backgroundSettings` (BackgroundSetupForm, menu `perform(79)`, `TaiptMenu.java:465-466`).
  - Save is `commandAction(cmdSave)`: it reads `cgOnOff` and `tfImagePath`, writes record `BG_Image`, calls `Display.setCurrent(GameCanvas.instance)` and `CustomBackground.loadImage()`, and adds info (`BackgroundSetupForm.java:42-70`).
- **Idempotent:**
  1. Assign both statics.
  2. Write `BG_Image` as `writeByte(mode)`, `writeUTF(path)`.
  3. Call `CustomBackground.loadImage()`.
- **Side effect:** `loadImage` opens any `file://` path (`CustomBackground.java:20-56`).
  - CustomBackground class init also loads the image. That happens lazily, only when `backgroundMode==0`, because of the short-circuit at `GameCanvas.java:464`.
- **Persisted:** yes. Loaded in the form static block at TaiptMod class init.
- **Remote fit:** partial. It is cosmetic and is an arbitrary local-file read, so keep it off.

### F59 Game speed (`tdX`)
- **State:** `HM.gameSpeedDelay` (long, default 40, `TaiptMod.java:10`). This is the frame period in ms (`TCanvas.java:31`). The UI value is X = 100 − delay.
- **Set:**
  - chat `td<N>` or `td <N>`: `handleValueCommand`; when 0 ≤ N ≤ 100, `gameSpeedDelay = 100 - N` and `saveRMSString("SpeedGame", delay)` (`TaiptMod.java:776-786`);
  - bare `td` gives N=0, so delay 100 (slowest);
  - menu `perform(72)` → ModSettingInput (`ModSettingInput.java:161-173`).
- **Idempotent:** the command sets a value, so it is already idempotent. Or assign directly and save `SpeedGame`. RMS stores the **delay**, not X.
- **Side effects:** every `gameTick % N` period in `HM.update` scales with it, and so does the ManagerHook tick (see §0.4).
  - If F60 is showing, `BlackScreenCanvas.keyPressed` restores `savedDelay` and overwrites the new value (`BlackScreenCanvas.java:14`).
- **Persisted:** yes, in `loadSettings` (`TaiptMod.java:822-824`).
- **Remote fit:** partial. The manager should own it.

### F60 Black screen (key `s`, button S)
- **State:** `BlackScreenCanvas.isShowing` (static) and `HM.keyPressHint.savedDelay` (instance field on a static singleton, `TaiptMod.java:7`).
- **Set:**
  - on: `HM.keyPressHint.show()` saves the delay, sets it to 100 and calls `Display.setCurrent(blackCanvas)` (`BlackScreenCanvas.java:34-39`). Reached from the hotkey `s` (needs `hotkeyEnabled` and QWERTY, `GameScr.java:3178-3181`) or `TaiptMenu.perform(1004)`;
  - off: any keypress, `keyPressed(int)` (`:12-17`).
- **Idempotent:** `if (!isShowing) show()`; to turn off, `if (isShowing) keyPressHint.keyPressed(0)`.
- **Assumption [unverified]:** the game thread keeps ticking while another Displayable is current. `TCanvas.run` is its own thread.
- **Persisted:** no.
- **Remote fit:** no. It fights F59 ownership; use F56 for CPU instead.

### F61 Mod menu, floating buttons, hotkeys (`hotkey`)
- **State:** `HM.hotkeyEnabled`, initialized as `loadRmsBool("HotKey")` at TaiptMod class init (`TaiptMod.java:6`). Buttons are `TaiptMenu` instance fields `cmd*` (`TaiptMenu.java:10-20`), built by `initButtons()` (`:872-933`).
- **Set:** chat `hotkey`: `Rms.saveRMSInt("HotKey", (hotkeyEnabled = !hotkeyEnabled) ? 1 : 0)` (`TaiptMod.java:251-255`).
- **Idempotent:** assign the field and save `HotKey`. The menu button itself is always on.
- **Persisted:** yes. **Remote fit:** yes. Irrelevant for unattended slots; default off.

### F62 Chat command list (`hd`) and guide
- **State:** `ChatCommandMenu.isShow`, `selectedIndex`, `vCommands` (static, `ChatCommandMenu.java:6-10`).
- **Set:**
  - chat `hd`: `resetSelection(); isShow = true` (`TaiptMod.java:223-227`);
  - guide: menu `perform(1010)` → `showGuide()` (panel).
- **Persisted:** no. **Remote fit:** no (UI only).

### F63 Hide zone-change errors (always on)
- **State:** none. The filters are hardcoded (`GameCanvas.java:2726-2735`, `InfoMe.java:60-63`).
- **Side effect:** every info line also goes through `AutoOnOff.checkMaintenanceNotice` (`InfoMe.java:65`), which prints the extracted number (`AutoOnOff.java:58`).
- **Remote fit:** n/a.

### F64 Firebase remote control — **flag: conflicts with the manager**
- **State:**
  - `HM.remoteControlMode` (byte, 0 = on, 1 = off, default 1);
  - `HM.firebaseUrl` and `HM.firebaseUserId` (String, ""), all set in `RemoteControlSetupForm.java:34-53`;
  - runtime: `FirebaseRemoteControl.running` and `lastStartTime`.
- **Set:** form `HM.remoteControlSettings`, menu `perform(75)`. Save is `commandAction(cmdSave)`: it writes `Setup_Controller` as `writeByte(mode)`, `writeUTF(url)`, `writeUTF(uid)` (`:65-94`).
- **Runtime behavior:** an active poll needs mode 0 and an `https://` URL plus a user id (`FirebaseRemoteControl.java:92-94,99`). Once started, the thread never stops (`:96-115`); it only idles.
- **Idempotent:** `HM.remoteControlMode = 1` and rewrite `Setup_Controller` with mode 1. Clearing the URL also disables it.
- **Persisted:** yes. Loaded in the form static block at TaiptMod class init.
- **Remote fit:** **no.** The manager replaces it. Force it off (§0.3).

### F65 Auto reconnect (`alogin`) — **flag: conflicts with manager login**
- **State:**
  - `AutoReconnect.isAutoReconnect` (static boolean, false);
  - `AutoReconnect.delayLogin` (int, 30000, RMS `DelayLogin` string);
  - `AutoReconnect.waitCount`.
- **Set:**
  - chat `alogin` toggles (`TaiptMod.java:447-451`);
  - menu `perform(30)` (`TaiptMenu.java:281-284`);
  - delay: `perform(74)` → ModSettingInput `DelayLogin` (`ModSettingInput.java:137-144`).
- **Effect:** in `ServerListScreen.update`, `updateAutoOn` counts frames up to `delayLogin/20`, then calls `serverScreen.perform(3, null)` (`AutoOnOff.java:70-100`). The count is in frames, not ms.
- **Idempotent:** `AutoReconnect.isAutoReconnect = false`, always. `AutoReconnect.relogin()` is dead code (`AutoReconnect.java:37-44`).
- **Persisted:** the toggle is not persisted; `DelayLogin` is (`TaiptMod.java:838-840`).
- **Remote fit:** **no.** The manager owns login. Related: `sz` (F11) uses `isReturnZone`, `lastMapId` and `lastZoneId`, which AutoThread reads (`AutoThread.java:46-48`). That is harmless to login, but setting `sz` calls `updateLastZone()`, so it is in-game only.

### F66 Lag check (`checklag`) — **flag: conflicts**
- **State:** `LagChecker.enabled`, `lastCheckTime`, `lastTiemNang`, `curTiemNang` (static, `LagChecker.java:4-7`).
- **Set:** chat `checklag` toggles (`TaiptMod.java:257-261`). Not in any menu.
- **Effect:** AutoThread, when `canRun()` (`AutoThread.java:62-64`): if `cTiemNang` is unchanged for 60 s, it calls `resetToLogin()`.
- **Bug:** re-enabling with a stale `lastCheckTime` and an unchanged TN kicks immediately. If ever enabled, reset `lastCheckTime = now` and `lastTiemNang = cTiemNang` first.
- **Idempotent:** `LagChecker.enabled = false`.
- **Persisted:** no.
- **Remote fit:** **no.** Reimplement the stall detection in the manager, which then does its own relogin.

### F67 Auto on-off by schedule or maintenance notice — **flag: conflicts**
- **State:**
  - `HM.autoOnOffMode` (byte, 0 = on, 1 = off, default 1);
  - `HM.offMode` (0 = by time, 1 = by maintenance notice);
  - `HM.offHour/offMinute/onHour/onMinute` (int; 3, 0, 3, 30);
  - `HM.maintenanceReconnectAt` (long, -1).
  - Defaults and load: `AutoOnOffSetupForm.java:94-118`.
- **Set:** form `HM.autoOnOffSettings`, menu `perform(76)`. Save writes `Setup_AutoOnOff` as `byte mode, byte offMode, int offH, int offM, int onH, int onM` (`:52-92`).
- **Effect:**
  - `updateAutoOff` (AutoThread, `AutoThread.java:30`) acts only when `autoOnOffMode != 1 && isAutoReconnect` (`AutoOnOff.java:7`);
  - `updateAutoOn` acts only when `isAutoReconnect` (`ServerListScreen.java:100`);
  - so with `isAutoReconnect=false`, F67 is fully inert, except that `checkMaintenanceNotice` still sets `maintenanceReconnectAt` (`AutoOnOff.java:59-66`).
- **Idempotent:** set `autoOnOffMode = 1` and rewrite the record, or simply keep `alogin` off.
- **Persisted:** yes. **Remote fit:** **no.** Schedule in the manager.

### F68 Proxy and custom server (dead)
- **State:**
  - `HM.proxyType/proxyHost/proxyPort/proxyUser/proxyPassword`, RMS `Setup_Proxy` (`ProxySetupForm.java:87-103`);
  - `HM.serverListData`, RMS `List_Server` (`AddServerForm.java:33-47`, `SaveServerIpThread.java:18-39`).
- No `.show()` call reaches either form, and nothing reads these values.
- `SaveServerIpThread` writes RMS from a non-game thread, then calls `GameCanvas.startExitDlg`.
- **Remote fit:** **no** (dead). Proxying is done by the emulator.

### F69 Hidden periodic requests (always on)
- `openUIZone` every 20 ticks (`TaiptMod.java:917-919`), `petInfo` every 20 ticks (`:925-927`), and `nudgeCharMove`/`reloadCurrentMap` after a map load (`Controller.java:1219,1224`).
- No state; cannot be switched off. **Remote fit:** n/a.

### F70 Auto chat (`atc`)
- **State:**
  - `AutoChat.isEnabled` (static, false), `chatIndex`, `isWaiting`, `lastChatTime`, `chatDelay`;
  - config: `HM.autoChatType` (byte, 0 = public, 1 = "world"), `HM.autoChatContent` (String, "Mod by Hùng Hero"), `HM.autoChatDelay` (int, 6000), loaded at `AutoChatSetupForm.java:80-98`.
- **Set:**
  - toggle: chat `atc` (`TaiptMod.java:362-366`);
  - config: form `HM.autoChatSettings`, menu `perform(57)`. Save writes `Setup_AutoChat` as `byte type, UTF content, int delay` (`AutoChatSetupForm.java:29-58`).
- **Effect:**
  - AutoThread (`AutoThread.java:31`) calls `Service.gI().chat(part)` (`AutoChat.java:24,28`). That goes through `handleChatCommand`, so a part equal to a mod command **runs it** instead of chatting.
  - Type 1 still uses CHAT_MAP; it only requires 5 or more gems.
- **Bug:** if new content has fewer `;` parts than `chatIndex`, the out-of-bounds error is swallowed (`:37`) and chat stops forever. Set `AutoChat.chatIndex = 0` whenever the content changes.
- **Idempotent:**
  - toggle: `AutoChat.isEnabled = v`;
  - config: assign the 3 statics and write the record.
- **Persisted:** config yes, toggle no.
- **Remote fit:** partial. It is useful per account, but the content must be validated against the command list.

### F71 Anti-PK flag (`cflag`)
- **State:** `AutoFlag.isEnabled` (static, false), plus `isDelaying`, `delayStartTime`, `delayMs` (`AutoFlag.java:4-7`).
- **Set:** chat `cflag` toggles (`TaiptMod.java:564-568`); menu `perform(46)` plus a panel (`TaiptMenu.java:353-356`).
- **Effect:** AutoThread (`AutoThread.java:33`), skipped while `PetHelper.isPetCalled`. Sends `getFlag(1, 8)` or `getFlag(1, 0)` (`AutoFlag.java:28-40`).
- **Idempotent:** `AutoFlag.isEnabled = v`.
- **Persisted:** no; re-apply after login. **Remote fit:** yes, but it is broken by `annguoi` (F54).

### F72 Lock player / reduce power (`gsm`, LockPlayer)
- **State:** `LockPlayer.enabled` (static, false), `lockedCharId` (-1), `targetMobId`, `lastMapId`, plus delay fields (`LockPlayer.java:4-10`).
- **Set:** chat `gsm`:
  - if off, `lockFocusedChar()`: needs `Char.myCharz().charFocus`, sets `lockedCharId = focus.charID` and `enabled = true` (`LockPlayer.java:140-149`);
  - if on, `enabled = false; lockedCharId = -1` (`TaiptMod.java:229-238`).
- **Effect:** `LockPlayer.update()` runs every AutoThread pass, **outside** `canRun()`, so also on login screens and while dead (`AutoThread.java:70`).
  - It teleports, auto-equips Yardrat (`GET_ITEM 4`) and sends `gotoPlayer`.
  - It self-disables when there is no Yardrat (`:160-163`).
- **Idempotent:** set `LockPlayer.lockedCharId = id; LockPlayer.enabled = true` directly. No focus is needed, and this is equivalent to `lockFocusedChar` minus the info line. Off: `enabled = false; lockedCharId = -1`.
- **Persisted:** no.
- **Remote fit:** partial. It needs a target char id per account. `enabled` is written by AutoThread, so assign it rather than toggle.

### F73 Item id and stars in lists (always on)
- Hardcoded in `Item.java:150-161`, called from `Panel.java:2200,3971,6688`. No state. **Remote fit:** n/a.

## Part B — infrastructure

### B1. RMS records

**Two encodings.**
- `Rms.*` helpers open store `"vj" + name` (`Rms.java:45,114`).
  - `saveRMSInt` stores **1 signed byte** (`:17-21`). `loadRMSInt` returns `byte[0]`, or -1 when missing (`:37-40`). `HM.loadRmsBool(k)` is `loadRMSInt(k) == 1` (`TaiptMod.java:855-857`).
  - `saveRMSString` stores raw UTF-8 bytes with no length prefix (`Rms.java:53-59`). `loadRMSString` decodes UTF-8 (`:24-35`).
- Forms open `RecordStore.openRecordStore("<name>", true)` directly, with **no "vj" prefix**. They use record 1 and `DataOutputStream` (`writeByte`, `writeUTF`, `writeInt`, `writeLong`).

**Mod records.**

| Store name (file stem) | Writer | Reader / load time | Payload |
|---|---|---|---|
| vjHotKey | `TaiptMod.java:252` | `TaiptMod.java:6`, HM class init | byte 0/1 |
| vjreduceGraphic (+ native vjlowGraphic) | `TaiptMod.java:463` | `ReduceGraphics.java:4`, lazy class init | byte |
| vjRemoveChar / vjRemoveMob / vjRemoveItem | `TaiptMod.java:517,523,529` | `HideObjects.java:4-6`, lazy | byte |
| vjSuperEff / vjBombQCKK / vjFusion / vjTDHS | `TaiptMenu.java:223,228,233,430` | `HideObjects.java:7-10`, lazy | byte |
| vjPaintBoss / vjPaintChar / vjInfoChar / vjInfoPet / vjInfoUp / vjCheckInfo | `TaiptMod.java:747-768` | `ModInfoOverlay.java:8-13`, lazy | byte |
| vjRangeTanSat | `TaiptMod.java:700`, `ModSettingInput.java:133` | `TaiptMod.java:809-812` (loadSettings) | UTF-8 int text |
| vjDistanceAutoPick | `TaiptMod.java:715`, `ModSettingInput.java:112` | `:814-816` | int text |
| vjSpeedChar | `TaiptMod.java:721`, `ModSettingInput.java:149` | `:818-820` | int text |
| vjSpeedGame | `TaiptMod.java:780`, `ModSettingInput.java:167` | `:822-824` | long text (the delay) |
| vjColorBG | `ModSettingInput.java:179` | `:826-828` | int text |
| vjPowerPet | `ModSettingInput.java:189` | `:830-832` | long text |
| vjDelayXmap | `ModSettingInput.java:157` | `:834-836` | long text |
| vjDelayLogin | `ModSettingInput.java:141` | `:838-840` | int text |
| vjItemConfig | `ModSettingInput.java:197` | `:842-844` | `"itemId-effectId;..."` |
| vjlistSkillsAuto | `AutoTanSat.java:521` | `AutoTanSat.java:459-488` via `TaiptMod.java:846` | 10 × `"skillTemplateId;"` (-1 = empty) |
| Setup_AutoChat | `AutoChatSetupForm.java:37-50` | static `:80-98` | byte type, UTF content, int delay |
| Setup_AutoOnOff | `AutoOnOffSetupForm.java:63-79` | `:94-118` | byte mode, byte offMode, int×4 |
| Setup_Controller | `RemoteControlSetupForm.java:73-86` | `:34-53` | byte mode, UTF url, UTF uid |
| BG_Image | `BackgroundSetupForm.java:49-61` | `:77-93` | byte mode, UTF path |
| Setup_AttackBoss | `AttackBossSetupForm.java:72-80` | `:38-54` | byte, byte, byte, UTF, int |
| Setup_AutoKaioken | `AutoKaiokenSetupForm.java:36-42` | `:71-83` | byte×3 |
| Setup_PickItem | `AutoPickSetupForm.java:91-98` | `:30-44` | byte, byte, UTF, UTF |
| Setup_AutoPorata | `AutoPorataSetupForm.java:67-74` | `:30-44` | byte, int, int, byte |
| Setup_AutoSkill | `AutoSkillSetupForm.java:57-64` | `:86-100` | byte, int, byte, int |
| Setup_AutoChangeFocus | `AutoSwitchTargetSetupForm.java:67-72` | `:42-52` | byte, long |
| Setup_AutoTDLT | `AutoTDLTSetupForm.java:33-38` | `:73-83` | int minutes, then **byte** times written but **readInt** read |
| Setup_AutoPlay | `AutoTanSatSetupForm.java:86-96` | `:119-145` | byte×3, UTF, byte, UTF, byte, UTF (the two UTFs are optional on read) |
| Setup_Char | `BuffDauSetupForm.java:47-58` | `:80-102` | byte, int×3, byte, int×3 |
| Setup_FilterItem | `FilterItemSetupForm.java:79-86` | `:48-62` | byte, UTF, byte, int |
| Setup_Xmap | `XmapSetupForm.java:44-49` | `:71-81` | byte, byte |
| Setup_Proxy (dead) | `ProxySetupForm.java:58-66` | `:87-103` | byte, UTF, int, UTF, UTF |
| List_Server (dead) | `SaveServerIpThread.java:22-31` | `AddServerForm.java:33-47` | UTF |

**Bug in Setup_AutoTDLT.** The write is 5 bytes; the read needs 8. `readInt` throws EOF after `tdltMinutes` is assigned, so `tdltTimes` always stays at the default 1 after a restart.

**Load timing.** There is no single load-all method, and nothing reloads after startup.
1. `TaiptMidlet.startApp` (MIDlet thread) runs `new GameCanvas()` (`TaiptMidlet.java:28`). The constructor calls `TaiptMod.getInstance()` (`GameCanvas.java:1093`).
2. TaiptMod class init runs field initializers in order. `new XxxSetupForm()` (`TaiptMod.java:4-28`) triggers each form's static block, which loads all `Setup_*`, `BG_Image` and `List_Server` records, and also `HotKey`.
   - Fields with initializers declared after the forms (`tanSatRange`, `backgroundColor`, `charSpeed`, `gameSpeedDelay`, `xmapDelay`, `autoPickDistance`) are re-set to their defaults here. Form-loaded fields have no initializer, so they keep the loaded values.
3. `getInstance()` then calls `TaiptMenu.gI().initButtons()`, `loadSettings()` (vj string keys plus `listSkillsAuto`, `TaiptMod.java:805-849`) and `new AutoThread().start()` (`:790-799`).
4. HideObjects, ModInfoOverlay, ReduceGraphics and CustomBackground load lazily on first class access, during the first GameScr update or paint. That is still before any manager in-game command.

**Pre-writing a profile before launch** works for every persisted value, because all of them are read only once at startup.
- **On-disk location** (emulator): `Config.getConfigPath()/slot_N/suite-<suiteName>/<storeName>.rs` (`src/taipt-emulator/java/org/microemu/app/util/FileRecordStoreManager.java:215-231`).
  - The file name escapes ``: * ? = | / \ "`` (`:51-60,99-114`). The mod names use none of those.
- **File layout** (`org/microemu/util/RecordStoreImpl.java:260-273,331-347`):
  1. `writeUTF(storeName)`;
  2. `int version`;
  3. `long lastModified`;
  4. `int nextRecordID`;
  5. then for each record: `int id`, `int len`, then the bytes. Use id 1 and `nextRecordID` 2.
- **[unverified]:**
  - the suite folder name and the expected `version` value (copy both from an existing file);
  - whether `openRecordStore` caches. It reloads from disk at `:169-174`, so it appears not to cache.
- **Covered:** F49–F53 (view flags), F54–F57, F58, F59, F61 and the F64/F67 config, plus every `Setup_*` feature outside this range.
- **Not covered:** every non-persisted toggle: `alogin`, `sz`, `checklag`, `atc` on/off, `cflag`, `gsm`, `out`, and most auto toggles in F01–F47.
- **Simpler alternative:** call `Rms.saveRMS*` or the form-style `RecordStore` writes from `tick()`.
  - `Rms` is bound to the slot via `MIDletBridge.threadRms`, an `InheritableThreadLocal` (`src/taipt-emulator/java/org/microemu/MIDletBridge.java:21,95,109`).
  - This also updates the live statics in the same step.

**Thread note.** AutoThread is spawned from the MIDlet thread, so it inherits `threadRms`. RMS writes from AutoThread, Firebase or `SaveServerIpThread` therefore probably hit the right slot **[unverified]**.

### B2. `handleChatCommand` and `handleValueCommand`
- **Signatures:** `public boolean handleChatCommand(String text)` (`TaiptMod.java:106`) and `public boolean handleValueCommand(String text)` (`:651`). Both are instance methods. Use `TaiptMod.getInstance()`, which is already created at GameCanvas construction.
- **Return value:** true when handled. Anything unmatched falls to `return this.handleValueCommand(text)` (`:618`), which returns false when nothing matched (`:774`).
- **Unhandled text:** only `Service.chat` sends it. `if (!handleChatCommand(text)) { ... new Message(Cmd.CHAT_MAP).writeUTF(text) ... }` (`Service.java:632-646`).
  - `Service.chat` callers: `GameScr.onChatFromMe` (`GameScr.java:1221`, after `ModSettingInput.handleInput`, `:1201`) and AutoChat.
  - Calling hcc directly **never** sends chat. The manager must not use `Service.gI().chat` for commands.
  - FirebaseRemoteControl and ChatCommandMenu ignore the return value.
- **Matching rules:**
  - `handleChatCommand` uses exact, case-sensitive `equals` or `startsWith` (`skill`, `sm`, `mv`).
  - `handleValueCommand` drops spaces and splits letters from the first digit run. Letters are lowercased.
  - Edge cases:
    - `view<n>` with n outside 1–6 returns true and does nothing;
    - `td` with no digits sets delay 100;
    - `kts` or `x` with no number sets -1;
    - `s<N>` sets `charSpeed`;
    - `k<N>` calls `AutoJoinZone.toggle`;
    - `mk<N>` sets `kaiokenMoveType` and does not persist it;
    - a `skill…` parse failure is swallowed (`:189`) and falls through to `handleValueCommand`, which returns false.
- **Calling from the game thread** (`ManagerHook.tick`): no UI is needed for plain toggles; the side effects are field writes, RMS writes and `GameScr.info1.addInfo` (static, `GameScr.java:76`).
  - **These need UI or a focus:**
    - `hd` opens the command list;
    - `xmap` → `XMap.gI().showPlanetMenu()` (panel);
    - `g`, `gsm`, `apk`, `move`, `add` and `addd` need a focus target.
  - **These throw NPE before login:** `acn/abh/abk/agx/aad/akt/amd/cskb` read `Char.myCharz().arrItemBag` (`Item.java:241`), which is null pre-login **[unverified null]**.
    - hcc does not catch, so the exception reaches `ManagerHook.tick`'s catch, which **clears the whole queue** (`ManagerHook.java:66-70`).
    - Wrap each mod call in its own try, and gate on in-game state (`currentScreen == GameScr`).
  - **Not safe from other threads:** they mutate Vectors and statics used by the game thread. Firebase does exactly this.

### B3. TaiptMenu and SetupForms
- **TaiptMenu** is a singleton (`TaiptMenu.gI()`, `TaiptMenu.java:9,92`). `perform(idAction, p)` (`:143-520`) is a switch.
  - Toggle ids call hcc(...) **and then** re-open a panel (`showXxxMenu` → `GameCanvas.panel.show()`).
  - Do not call `perform` from the manager. Call hcc or assign the statics.
  - Menu-only toggles: F55 ids 20/21/22/68, and ids 44/45 (pet-call attack: `PetHelper.petCallAttackMode`, `isAttackOnPetCall`).
- **Number inputs** go through `ModSettingInput.openInput` → chat text field → `handleInput` (`ModSettingInput.java:34-204`). `handleInput` keys off `ChatTextField.gI().strChat`. Replicate the body instead: assign the value plus `Rms.saveRMSString(key, String.valueOf(v))`.
- **SetupForms** are singletons in HM statics (`TaiptMod.java:4-28`).
  - Values reach the statics only in `commandAction(cmdSave, d)`, which reads the widgets: ChoiceGroups are **public static**, TextFields and `cmdSave` are **public instance** fields.
  - Each save then writes its record, calls `Display.getDisplay(TaiptMidlet.instance).setCurrent(GameCanvas.instance)`, adds the info "Lưu cài đặt thành công", and for BackgroundSetupForm also calls `loadImage`.
- **Calling a save without showing the form** is possible from package `nro`. Example: `f.tfContent.setString(..); AutoChatSetupForm.choiceChatType.setSelectedIndex(0, true); f.commandAction(f.cmdSave, null)`.
  - Side effect: `setCurrent(GameCanvas)` ends F60 black screen without restoring the delay.
  - **Recommended instead:** assign the HM statics and write the record yourself with the exact byte layout from the B1 table.
- **Stale text fields.** `show()` refreshes only ChoiceGroups (for example `AutoChatSetupForm.java:65-68`). TextFields keep the value from construction time. If the manager changes statics directly and a user later opens the form and presses Save, the old text overwrites them.
  - Mitigation: when setting directly, also `setString` the form's TextFields.

### B4. Scheduling and gates
- **Game thread:** `TCanvas.run` (thread started in `TaiptMidlet.java:29`). Each loop runs `update()`, `repaint()` and `serviceRepaints()`, then sleeps `gameSpeedDelay - elapsed` (minimum 2 ms) (`TCanvas.java:15-39`). At the default 40 ms that is about 25 fps.
- **On the game thread:**
  - `GameCanvas.update` runs `ManagerHook.tick()` first (`GameCanvas.java:2236-2237`), then `currentScreen.update()` (`:2375`);
  - `GameScr.update` runs `HM.update()` (`GameScr.java:4646-4647`), but only while GameScr is current;
  - `TaiptMenu.gI().update()` runs at `GameScr.java:2753`.
  - `HM.update` periods are counted in `gameTick % N`.
- **AutoThread:** a daemon-less `Thread`, one pass about every 100 ms (`AutoThread.java:23-80`).
  - It is started from `getInstance()` as `new AutoThread()`. That instance is not stored, so `AutoThread.instance` stays null; only the static `running` can stop it.
  - The body runs only when `canRun()`: screen not serverScr, serverScreen or loginScr, and `!isMeDead()` (`:8-13`).
  - `LockPlayer.update()` is outside that gate (`:70`).
  - Exceptions show the info "Lỗi Auto: ...".
- **Gates (`isPaused` does not exist):**
  - `!XMap.isRunning && !GoBack.isGoingBack && !AutoSellItems.isActive` gates TanSat, Kaioken and Pick in `HM.update` (`TaiptMod.java:891`);
  - `!AutoMove.isMoving` gates the wall-hop (`:869`);
  - `PetHelper.isPetCalled` gates AutoFlag (`AutoFlag.java:28`);
  - GoBack also checks `AutoSellItems.isActive` and `AutoTDLT.isRefilling` (`GoBack.java:31-40`).
  - None of them block writing state. They only delay its effect.

### B5. Instance versus static state
All F48–F73 feature state is static and reachable from package `nro`. The exceptions:
- `TaiptMod.instance` has no instance fields; the hcc and handleValueCommand methods are instance methods only.
- TaiptMenu `cmd*` buttons are instance fields of `TaiptMenu.instance` (`TaiptMenu.java:10-20`), reachable via `gI()`.
- `BlackScreenCanvas.message` and `savedDelay` are instance fields of `HM.keyPressHint`.
- SetupForm `form`, `tf*`, `cmdSave` and `cmdCancel` are instance fields of the `HM.*Settings` singletons.
- `AutoThread.thread`: the running AutoThread object is unreachable (not stored).
- The FirebaseRemoteControl thread object is unreachable. Only the static `running` flag stops it.

## Summary table (Part A)

| id | name | state field(s) | set path | idempotent strategy | persisted | remote-fit |
|---|---|---|---|---|---|---|
| F48 | Map info overlay | none | always on | n/a | no | n/a |
| F49 | Players in map + tap teleport | `ModInfoOverlay.showCharsInMap` | `view2`; menu 12 | assign + `saveRMSInt("PaintChar")` | vjPaintChar | yes |
| F50 | Master info | `ModInfoOverlay.showMasterInfo` | `view3`; menu 13 | assign + save `InfoChar` | vjInfoChar | yes |
| F51 | Pet info | `ModInfoOverlay.showPetInfo` | `view4`; menu 14 | assign + save `InfoPet` | vjInfoPet | yes |
| F52 | Farm stats | `ModInfoOverlay.showUpInfo`, `FarmStats.start*` | `view5`; menu 78 | assign + save `InfoUp` + `FarmStats.reset()` | vjInfoUp | yes |
| F53 | Check info | `ModInfoOverlay.showCheckInfo` | `view6`; menu 80 | assign + save `CheckInfo` | vjCheckInfo | yes |
| F54 | Hide player/mob/item | `HideObjects.hideChar/hideMob/hideItem` | `annguoi`/`anquai`/`anitem`; menu 16–18 | assign + save `RemoveChar/Mob/Item` | yes | mob/item yes; player partial |
| F55 | Remove effects | `HideObjects.hideAura/hideBombQckk/hideFusion/hideTdhs` | menu 20/21/22/68 only | assign + save `SuperEff/BombQCKK/Fusion/TDHS` | yes | yes |
| F56 | Remove graphics | `ReduceGraphics.enabled` | `xdh` | assign + save `reduceGraphic` (and `lowGraphic=0` to persist off) | vjreduceGraphic | yes |
| F57 | Background color | `HM.backgroundColor` | menu 70 → ModSettingInput | assign + `saveRMSString("ColorBG")` | vjColorBG | yes |
| F58 | Custom bg image | `HM.backgroundMode`, `HM.backgroundImagePath` | form `backgroundSettings` | assign + write `BG_Image` + `CustomBackground.loadImage()` | BG_Image | partial (file read; keep off) |
| F59 | Game speed | `HM.gameSpeedDelay` | `td<N>`; menu 72 | `td<N>` (value set) or assign + save `SpeedGame` (= delay) | vjSpeedGame | partial (manager should own; affects tick rate) |
| F60 | Black screen | `BlackScreenCanvas.isShowing`, `keyPressHint.savedDelay` | hotkey `s`; menu 1004 | `if (!isShowing) show()` / `keyPressed(0)` | no | no |
| F61 | Hotkeys / menu | `HM.hotkeyEnabled` | `hotkey` | assign + save `HotKey` | vjHotKey | yes (keep off) |
| F62 | Command list / guide | `ChatCommandMenu.isShow` | `hd`; menu 1010 | n/a (UI) | no | no |
| F63 | Hide zone-change errors | none | always on | n/a | no | n/a |
| F64 | Firebase remote | `HM.remoteControlMode`, `firebaseUrl`, `firebaseUserId` | form `remoteControlSettings` | force mode=1 + rewrite `Setup_Controller` | Setup_Controller | **no — disable; races and can send alogin/out** |
| F65 | Auto reconnect | `AutoReconnect.isAutoReconnect`, `delayLogin` | `alogin`; menu 30/74 | force `isAutoReconnect=false` | delay only | **no — manager owns login** |
| F66 | Lag check | `LagChecker.enabled` (+ `lastCheckTime`, `lastTiemNang`) | `checklag` | force `false` | no | **no — calls resetToLogin** |
| F67 | Auto on-off | `HM.autoOnOffMode`, `offMode`, `off/onHour/Minute`, `maintenanceReconnectAt` | form `autoOnOffSettings` | `autoOnOffMode=1` + rewrite record (inert while alogin is off) | Setup_AutoOnOff | **no — schedule in manager** |
| F68 | Proxy / custom server | `HM.proxy*`, `HM.serverListData` | unreachable forms | n/a | Setup_Proxy, List_Server | no (dead) |
| F69 | Hidden periodic requests | none | always on | n/a | no | n/a |
| F70 | Auto chat | `AutoChat.isEnabled`, `chatIndex`; `HM.autoChatType/Content/Delay` | `atc`; form `autoChatSettings` | assign `isEnabled`; config: assign + write `Setup_AutoChat` + `chatIndex=0` | config only | partial (content may trigger mod commands) |
| F71 | Anti-PK flag | `AutoFlag.isEnabled` | `cflag`; menu 46 | assign | no | yes (breaks with `annguoi`) |
| F72 | Lock player | `LockPlayer.enabled`, `lockedCharId` | `gsm` (needs focus) | assign `lockedCharId=id; enabled=true` / `enabled=false; lockedCharId=-1` | no | partial (needs target id; AutoThread clears `enabled`) |
| F73 | Item id + stars | none | always on | n/a | no | n/a |

Also force off, outside this range: **F30 `out`** (`AutoExitOnPetPower.isEnabled=false`, §0.1). **F11 `sz`** does not conflict with login, but it auto-requests a zone change on every AutoThread pass.
