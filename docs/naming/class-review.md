# Round 2 class-name review

## Changes (game package `nro`)

- AutoUseItem -> AutoUseBuffItems: it auto-uses timed buff items (Cuồng Nộ, Bổ Huyết, Bổ Khí, Giáp Xên, Ẩn Danh, Khẩu Trang, Máy Dò), the user list `itemId-itemTimeId`, grapes and Porata. "AutoUseItem" hid the difference from AutoUseItem2.
- AutoUseItem2 -> AutoDropFilteredItems: it drops every bag item on the filter list. It sends `useItem((byte)1, ...)`, and type 1 is the "remove item" (discard) action: Panel action 2003 logs "remove item", while 0 means use. AutoThread runs it only when `filterItemAction == 1`, which is "Vứt Đồ" in FilterItemSetupForm. It is the drop counterpart of AutoSellItems.
- AutoUseHP -> AutoMasterBean: it eats a bean (`GameScr.useHP`) for the master by HP/KI threshold or by timer (`masterBeanMode`). "UseHP" suggests an HP potion. The new name pairs with AutoPetBean.
- AutoExitPetPower -> AutoExitOnPetPower: it exits the game when the pet's power reaches `petPowerExitLimit` (UI "Thoát Khi Đủ SM"). The old name read as "exit pet power".
- CrackBallAnimTask -> AutoCrackBallTask: it is not an animation. It runs the auto-crack loop while `CrackBallScr.isAutoCrack`: select 7 balls, crack, repeat.
- AutoPlaySettingForm -> AutoTanSatSetupForm: it holds the AutoTanSat settings (mob kill mode, avoid super mob, zone change on lag or no mobs). The TaiptMod field is `tanSatSettings`. This also fixes the suffix style.
- AutoKaiokenSettingForm -> AutoKaiokenSetupForm: suffix style. The family has 10 `*SetupForm` classes, 5 `*SettingForm` and 1 `*SettingsForm`; all are `Form("Thiết Lập")` + RMS `Setup_*` + Lưu/Hủy.
- AutoPorataSettingForm -> AutoPorataSetupForm: suffix style.
- BackgroundSettingForm -> BackgroundSetupForm: suffix style.
- RemoteControlSettingForm -> RemoteControlSetupForm: suffix style.
- AutoPickSettingsForm -> AutoPickSetupForm: suffix style.
- AutoChangeFocusSetupForm -> AutoSwitchTargetSetupForm: it configures the AutoSwitchTarget feature (`switchTargetSettings`, `switchTargetDelay`, UI "Đánh Chuyển Mục Tiêu"). The new name pairs the form with its feature class.

## Checked and kept, game

- Mod core: TaiptMod, TaiptMenu, AutoThread (main 100 ms mod loop), ModInfoOverlay, FarmStats, ModNotice (fetches a notice from a URL hidden in icon.png), FirebaseRemoteControl, ModSettingInput, ChatCommandMenu, ChatCommandItem.
- Auto features: AutoAttack, AutoMove, AutoKaioken (the mod's own feature name, RMS `Setup_AutoKaioken`), AutoSwitchTarget, KeepTarget, AutoHealNamek, AutoUpPotential, AvoidBoss, AutoPick, AutoSkillExecutor, AutoTanSat, AutoTDLT, AutoChat, AutoFlag, AutoJoinZone, AutoReconnect, AutoOnOff, AutoSellItems, AutoPetBean.
- AutoPean: kept. It harvests the magic tree and requests or donates peas in the clan. The reference client uses the same community name for the same feature.
- Other mod classes: LockPlayer, LagChecker ("Check lag" in the UI; it relogs when potential stalls for 60 s), GoBack (the reference uses Goback), PetHelper, HideObjects, ReduceGraphics, CustomBackground, BlackScreenCanvas, BossNotify, BossInfo, BossZoneScanner.
- Xmap: XMap, XmapStep, PathFinder (A* on tiles), PathNode, XmapSetupForm.
- Other setup forms: AttackBossSetupForm, AutoChatSetupForm, AutoOnOffSetupForm, AutoSkillSetupForm, AutoTDLTSetupForm, BuffDauSetupForm (uses the UI label "Buff Đậu"), FilterItemSetupForm, ProxySetupForm. AddServerForm is a different kind of form.
- Infra: XorCipher, XorImageLoader, StringDecoder, SaveServerIpThread, ConnectTimeoutTask, TextBoxListener, ListScroller, SelectCharScr (a char-preview screen; it differs from ChooseCharScr), Part.
- Matched against the reference client by structure: MobCapcha, FireWorkEff, MessageCollector, NetworkInit, ServerEffect2, IMessageHandler, EffectTemplate, T3, TaskOrder, ServerScr.

## Checked and kept, emu

- No changes in emu. The ~140 AI names follow the `<UpstreamOuter><Purpose><Kind>` scheme and match the bodies I checked:
  - Main*Listener/Task/Thread.
  - Display*Runnable/Task, DisplayKeyEvent, DisplayAlertTimeout.
  - FileSystemFileConnection*Action, FileRecordStoreManager*Action, MIDletClassLoader*Action, ImplFactory*.
  - Swing*Listener, SwingDeviceComponentMouseRepeatedTimerTask, J2SEInputMethodKeyReleasedDelayTask.
  - The SampledAudio* family, AppletMain*, AppletProducer*, DeviceEntry*, Headless*, RecordStoreManagerDialog*, ResizeDeviceDisplayDialog*.
  - CommonAutoTestsThread, GameCanvasKeyAccessImpl, SystemTimeBase, ProtocolConnectionFactory, SslConnectionTrustAllManager, AutoSleepCanvas.
- MainCountTimerTask is the abstract base with a `counter` field. It matches upstream `Main.CountTimerTask`, so I kept it.
- I checked J2SEImmutableImageWidthObserver and J2SEImmutableImageHeightObserver: each notifies on the matching ImageObserver flag, so the names are correct.
- DisplayDisplayAccessor looks odd but is upstream `Display$DisplayAccessor`, so I kept it.
- The lowercase emu names (menu*, scaledDisplayFrame*, logTable, cK968, mouseWheelListener) were not AI-proposed, so they are outside this review.
