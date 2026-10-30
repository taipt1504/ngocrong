# Kiểm kê tính năng mod — Dragonboy250 v3.5 (mod "Hùng Hero")

Phạm vi: `src/dragonboy252/java/nro/` (đường dẫn file:line bên dưới tương đối với thư mục này). Chỉ đọc code tĩnh, không chạy game.
Các payload đã gỡ theo `docs/security/AUDIT.md` (ModNotice, URL ẩn trong `icon.png`, Firebase mặc định của tác giả) **không** được liệt kê như tính năng.

## Quy ước

- **Đơn vị đếm:** mỗi mục `Fxx` là một hành vi bật/tắt hoặc kích hoạt được độc lập. Nếu một mục có nhiều công tắc con (ví dụ 7 loại item buff), mục đó ghi rõ số công tắc con.
- **Tổng:** 73 mục (F01–F73). Tính cả công tắc con: 73 + 6 (F41) + 2 (F47) + 2 (F54) + 3 (F55) = 86 công tắc/hành vi. Auto vòng quay (cuối mục 11) không đánh số vì chưa rõ là mod hay code gốc.
- **Hai vòng lặp chính:**
  - **AutoThread:** luồng riêng, tick khoảng 100 ms (`AutoThread.java:22-83`). Chỉ chạy khi không ở màn server/login và nhân vật còn sống (`canRun`, `:8-13`). Riêng `LockPlayer.update()` chạy cả khi chết (`:70`).
  - **TaiptMod.update():** gọi mỗi frame từ `GameScr.java:4647` (`TaiptMod.java:863-972`). Tính năng dùng `GameCanvas.gameTick % N`, nên chu kỳ phụ thuộc tốc độ frame (`gameSpeedDelay` mặc định 40 ms, `TCanvas.java:31`). Lệnh `td` vì vậy làm đổi chu kỳ của mọi tính năng thuộc vòng này.
- **Menu:** "MENU HÙNG HERO" mở bằng phím `m` (không cần bật hotkey nhưng cần bàn phím QWERTY, `GameScr.java:3192-3196`) hoặc nút menu nổi (`TaiptMenu.java:873-878`).
  - Đường dẫn menu ghi dạng `Menu > Chức năng > ...`.
  - Mọi lựa chọn đều qua `TaiptMenu.perform` (`TaiptMenu.java:143-521`). Phần lớn chỉ gọi lại `handleChatCommand`.
- **Lệnh chat:** `Service.chat` gọi `TaiptMod.handleChatCommand` trước (`Service.java:632-634`). Lệnh khớp thì bị "nuốt", không gửi lên server.
  - Lệnh có tham số số đi qua `handleValueCommand` (`TaiptMod.java:651-788`). Hàm này lấy các chữ cái đứng trước chữ số đầu tiên (bỏ khoảng trắng, hạ chữ thường) và số liền sau.
- **Phím tắt:** chỉ có tác dụng khi bật `hotkey` (RMS `HotKey`, mặc định tắt) và bàn phím QWERTY (`GameScr.java:3110-3190`). Khi bật hotkey thì có thêm nút cảm ứng C/B/Z/J/K/L/G/S/X (`TaiptMenu.java:879-932`).
- **ChoiceGroup "Bật/Tắt"** trong các form: chỉ số 0 = Bật, 1 = Tắt. Ví dụ `changeZoneLagMode = 1` nghĩa là tắt.
- **Lưu cấu hình:**
  - Cột RMS ghi "không lưu" nghĩa là chỉ nằm trong bộ nhớ, mất khi khởi động lại.
  - Các key được lưu: key RMS rời trong `loadSettings` (`TaiptMod.java:805-849`), `HideObjects` (`HideObjects.java:4-10`), `ModInfoOverlay` (`ModInfoOverlay.java:8-13`), `HotKey`, `reduceGraphic`, `listSkillsAuto`, và các RecordStore `Setup_*` của form.
- **Dịch chuyển:** `TaiptMod.teleportTo` (`TaiptMod.java:974-984`) gửi liên tiếp 3 gói `PLAYER_MOVE` (y, y+1, y), không delay.
  - Đây là cơ chế "Dịch Chuyển" của mọi tính năng.
  - Lựa chọn "A*" dùng `AutoMove`/`PathFinder`: bước 48 px mỗi 150 ms, mỗi bước gửi một `charMove` (`AutoMove.java:27-60`).

---

## 1. Di chuyển / map

**F01. Xmap — "Di chuyển" (`XMap`, `XmapStep`)**
- **Mô tả:**
  - Tự đi tới map đích qua chuỗi waypoint, kể cả NPC chuyển map (bảng liên kết cứng ở `XMap.java:42-82,438-473`).
  - Chọn qua menu Hành tinh rồi Bản đồ (`XMap.java:146-195,532-546`).
  - Tự dùng capsule (id 193/194) nếu đường đi dài hơn 3 map (`XMap.java:98-130`).
  - Có đường riêng cho map Tương lai (`:398-414`).
- **Kích hoạt:**
  - `Menu > Di chuyển`, lệnh chat `xmap`, phím `x`, nút X.
  - Dừng bằng nút đỏ "Dừng Xmap" trên màn hình (`TaiptMenu.java:41-47,702-712`).
  - Cài đặt ở `Menu > Cài đặt > Xmap` (kiểu đi: Chạy Bộ / Dịch Chuyển / A*; Dùng Capsule Nhanh) và `Menu > Tiện ích > Tùy Chỉnh > Delay Xmap`.
  - Mặc định: tắt. `xmapMoveType = 0` (chạy bộ), capsule nhanh tắt (`quickCapsuleMode = 1`), `xmapDelay = 1000` ms.
- **RMS:** `Setup_Xmap`, `DelayXmap`.
- **Cơ chế:**
  - `TaiptMod.update` gọi `XMap.update()` mỗi frame (`TaiptMod.java:865`), mỗi bước cách nhau `xmapDelay` (`XMap.java:395-396`).
  - Gửi `MAP_CHANGE` / `MAP_OFFLINE`, hoặc `OPEN_UI_MENU` + `OPEN_UI_CONFIRM` (`XmapStep.java:106-138`), `USE_ITEM` (capsule), `MAP_TRASPORT` (`XMap.java:122`).
  - Kiểu "Chạy Bộ" dùng `waypoint.popup.doClick`. Kiểu "Dịch Chuyển" dùng `goThroughWaypoint` (`XmapStep.java:144-173`).
- **Rủi ro/hạn chế:**
  - Chặn map theo `taskMaint.taskId` (`XMap.java:379-386`).
  - Thông báo "khu vực này" làm Xmap dừng (`InfoMe.java:61-63`).
  - Tìm đường bằng DFS đệ quy, sinh mọi đường đi (`XMap.java:300-353`), tốn CPU trên đồ thị lớn.
  - Chọn map trong capsule bằng `indexOf` tên map, có thể khớp nhầm (`XMap.java:118-125`).
  - `findPathSimple` và `showAllPlanetMenu` không ai gọi (code chết, `:197,245`).

**F02. Qua map trái/giữa/phải (`XmapStep.goLeft/goCenter/goRight`)**
- **Mô tả:** dịch chuyển tới waypoint bên trái/giữa/phải, rồi xin đổi map (`XmapStep.java:22-56,181-220`).
- **Kích hoạt:** phím `j` / `k` / `l`, nút J/K/L (cần hotkey).
- **RMS:** không có.
- **Cơ chế:** `teleportTo` rồi `requestChangeMap` (`MAP_CHANGE`), hoặc `getMapOffline` ở map 0/7/14.
- **Rủi ro:** dịch chuyển tức thời qua cả map, dễ bị server phát hiện.

**F03. Dịch chuyển tới mục tiêu (`g`)**
- **Mô tả:** teleport tới NPC/người/quái/item đang trỏ (`TaiptMod.java:272-297`).
- **Kích hoạt:** lệnh chat `g`, phím `g`, nút G.
- **Cơ chế:** `teleportTo`.
- **Rủi ro:**
  - Nếu trỏ nhiều loại cùng lúc thì teleport nhiều lần liên tiếp.
  - Với NPC chỉ đổi x, giữ y hiện tại (`:278`).

**F04. SmartMove A* (`sm x y` / `mv x y`)**
- **Mô tả:** tìm đường A* trên lưới tile (`PathFinder.java:78-170`) rồi đi từng bước (`AutoMove.java:68-108`).
- **Kích hoạt:** lệnh `sm x y` hoặc `mv x y` (`TaiptMod.java:193-209`). Không có trong `ReadMe.txt`.
- **Cơ chế:** `AutoMove.update` gọi mỗi frame (`TaiptMod.java:864`), gửi `charMove` mỗi 150 ms.
- **Rủi ro:**
  - Mọi câu chat bắt đầu bằng "sm"/"mv" (ví dụ "smile") đều bị nuốt và báo "Sai định dạng".
  - A* giới hạn 1500 vòng (`PathFinder.java:123`). Open-list là `Vector` quét tuyến tính.

**F05. Xem toạ độ (`xy`)**
- **Mô tả:** in `cx`/`cy` (`TaiptMod.java:246-249`).
- **Kích hoạt:** lệnh `xy`. Không có trong ReadMe.

**F06. Tốc độ chạy (`sX`, Tùy chỉnh > Tốc Chạy)**
- **Mô tả:** ghi đè `Char.cspeed` mỗi 100 ms (`AutoThread.java:28`).
- **Kích hoạt:**
  - Lệnh `sX` (`TaiptMod.java:718-723`).
  - `Menu > Tiện ích > Tùy Chỉnh > Tốc Chạy` (`ModSettingInput.java:145-152`).
  - **Mặc định: BẬT, `charSpeed = 8`** (gốc là 4) (`TaiptMod.java:9`).
- **RMS:** `SpeedChar`.
- **Rủi ro:**
  - Bật sẵn nên dễ bị khoá tài khoản (AUDIT G3).
  - Gõ `s` không kèm số thì đặt tốc độ 0 và lưu luôn.
  - Đè cả giá trị server gửi xuống.

**F07. Tự leo tường (luôn bật khi đang tàn sát/Xmap/Kaioken)**
- **Mô tả:**
  - Khi đang di chuyển mà phía trước bị tường chặn, mod đặt nhân vật lên mặt đất cột bên cạnh và gửi `charMove` (`TaiptMod.java:869-889`).
  - Chỉ chạy khi `ts`, Xmap hoặc `kok` đang bật.
- **Kích hoạt:** tự động, không có công tắc riêng.
- **Rủi ro:** dịch chuyển dọc tức thời.

**F08. Auto vào khu (`kX`, nút "Auto" trong bảng khu)**
- **Mô tả:** cứ 20 tick gửi `ZONE_CHANGE` tới khu X, tối đa 15 giây hoặc tới khi vào được (`AutoJoinZone.java:9-37`).
- **Kích hoạt:**
  - Lệnh `kX` (`TaiptMod.java:739-742`).
  - Bấm vùng "Auto" bên phải danh sách khu (`Panel.java:376-381` để bắt sự kiện, `Panel.java:4821-4826` để vẽ).
- **Cơ chế:** `TaiptMod.update` (`:866`).
- **Rủi ro:** gõ `k` không kèm số sẽ vào khu 0.

**F09. Chuyển khu nhanh**
- **Mô tả:** mở bảng khu (`openUIZone` + `setTypeZone`) (`TaiptMenu.java:171-175`).
- **Kích hoạt:** `Menu > Chuyển khu`, phím `z`, nút Z.

**F10. Goback (`gb`)**
- **Mô tả:**
  - Nhớ map/khu đang đứng.
  - Khi chết thì về nhà (`ME_BACK`) và Xmap quay lại, rồi đổi đúng khu (`GoBack.java:16-70`).
  - Phối hợp với bán đồ (F25) và TDLT (F46).
- **Kích hoạt:** lệnh `gb`, `Menu > Chức năng > Goback`.
- **Mặc định:** tắt. **RMS:** không lưu.
- **Cơ chế:** `TaiptMod.update` mỗi 30 tick (`TaiptMod.java:905-907`). Khi bật Goback thì Tàn sát/Kaioken/Nhặt tạm dừng (`:891`).
- **Rủi ro:**
  - Dùng `returnTownFromDead` mỗi 5 giây khi chết, không hỏi người dùng.
  - Mọi thao tác chuyển khu thủ công ở map đã lưu đều cập nhật `savedZoneId`.

**F11. Về lại khu cũ (`sz`)**
- **Mô tả:** khi ở đúng map đã lưu mà khác khu thì gửi `requestChangeZone` (`AutoThread.java:47-49`, `TaiptMod.java:453-460`).
- **Kích hoạt:**
  - Lệnh `sz`.
  - `Menu > Chức năng > Auto Login > Vào Lại Khu`.
- **RMS:** không lưu.
- **Rủi ro:**
  - Gửi `ZONE_CHANGE` mỗi 100 ms, không backoff.
  - Chỉ lưu map/khu lúc bật lệnh. `updateLastZone` không được gọi lại ở đâu khác.

**F12. Khoá vị trí (`kvt`)**
- **Mô tả:** cứ 600 ms kéo nhân vật về toạ độ đã khoá trên map đã khoá (`PetHelper.java:90-104`).
- **Kích hoạt:**
  - Lệnh `kvt` (`TaiptMod.java:595-608`).
  - `Menu > Chức năng > Chức Năng Đệ Tử > Khoá Vị Trí`.
- **Cơ chế:** AutoThread (`AutoThread.java:37`) gửi `charMove`.
- **Rủi ro:** set `cx`/`cy` trực tiếp, kiểu teleport.

## 2. Đánh quái & skill

**F13. Tàn sát (`ts`) — `AutoTanSat`**
- **Mô tả:**
  - Tự chọn quái gần nhất theo chế độ, di chuyển tới và đánh bằng danh sách skill auto (`AutoTanSat.java:267-447`).
  - Skill đặc biệt: id 7 (hồi sinh Namek) tự buff bản thân, `type == 3` gọi `useSkillNotFocus`.
- **Chế độ** (form `Menu > Cài đặt > Đánh quái`, `AutoTanSatSetupForm.java:35-57`):
  - Chỉ quái thường / chỉ siêu quái / theo vị trí / theo tên / theo HP min-max / tất cả.
  - Kiểu đi: Chạy Bộ / Dịch Chuyển / A*.
  - Né siêu quái.
- **Kích hoạt:** lệnh `ts`, `Menu > Tàn Sát: Bật/Tắt`.
- **Mặc định:** tắt. `tanSatMode = 5` (tất cả), đi bộ, né siêu quái tắt, `mobHpRange = "100-200"` (`AutoTanSatSetupForm.java:119-127`).
- **RMS:** `Setup_AutoPlay` cho phần cài đặt. Bật/tắt thì không lưu.
- **Cơ chế:**
  - `TaiptMod.update` mỗi 20 tick (`TaiptMod.java:892-894`).
  - Gửi `PLAYER_ATTACK_N_P`, `SKILL_SELECT`, `PLAYER_MOVE`.
  - Hồi chiêu = `coolDown + 65 ms` (`:399`). Đổi skill cách nhau ít nhất 1 giây (`:410`).
- **Rủi ro:**
  - Tự tắt nếu danh sách skill rỗng (`:279-283`).
  - Nếu đặt `kts` (F15) thì bỏ qua chế độ tàn sát và né siêu quái (`:135-139`).
  - `findNearestMobSimple` là code chết (`:28-54`).
  - Ở kiểu "Dịch Chuyển", mỗi 200 ms teleport một lần.

**F14. Danh sách quái tàn sát (`add`, `addd`, `rsvt`)**
- **Mô tả:**
  - `add`: thêm/xoá vị trí (`mobId`) của quái đang trỏ.
  - `addd`: thêm/xoá theo tên quái.
  - `rsvt`: xoá cả hai danh sách.
  - Code: `AutoTanSat.java:449-457,491-499`, `TaiptMod.java:474-496`.
- **RMS:** không lưu, mất khi thoát game.

**F15. Khoảng cách tàn sát (`ktsX`, Tùy chỉnh > KC Tàn Sát)**
- **Mô tả:** chỉ đánh quái trong bán kính X quanh vị trí lúc đặt. Có vẽ vòng tròn đỏ (`ModInfoOverlay.java:244-255`).
- **Kích hoạt:** `kts` không kèm số = không giới hạn (-1) (`TaiptMod.java:685-701`).
- **RMS:** `RangeTanSat`.
- **Rủi ro:** tâm vòng tròn không được lưu RMS. Sau khi khởi động lại, tâm là (0,0) nhưng bán kính vẫn giữ.

**F16. Chuyển khu khi lag quái / khi hết quái (trong form Tàn sát)**
- **Mô tả:**
  - **Khi lag quái:** quái đang trỏ không mất HP sau 5 giây thì chuyển khu theo danh sách (`AutoTanSat.java:300-318`).
  - **Khi hết quái:** không còn quái hợp lệ thì chuyển khu (`:331-334`).
  - Danh sách "-1" nghĩa là khu ngẫu nhiên (`:56-113`).
  - Thực hiện qua `AutoJoinZone`.
- **Mặc định:** cả hai tắt (`changeZoneLagMode = 1`, `changeZoneNoMobMode = 1`).
- **RMS:** `Setup_AutoPlay`.

**F17. Auto skill (`ats`) và danh sách skill ưu tiên**
- **Mô tả:**
  - Xoay vòng 10 slot skill (`AutoSkillExecutor.updateAutoSkill`, `AutoSkillExecutor.java:78-193`).
  - Skill buff (`type == 3`) được dùng rồi sau 3 giây chọn lại skill cũ.
  - Skill đánh chỉ dùng khi mục tiêu ở trong tầm `dx + 48`.
- **Kích hoạt:**
  - Lệnh `ats` (`TaiptMod.java:315-319`).
  - Đặt slot bằng `skillX Y` / `skillX` (`TaiptMod.java:107-191`).
  - Hoặc trong bảng Skill: "Thêm vào/Xoá khỏi danh sách auto", rồi nhập thứ tự 1–10 (`Panel.java:2678-2683,5205-5220`, `ModSettingInput.java:70-99`).
- **RMS:** `listSkillsAuto` cho danh sách. Bật/tắt thì không lưu.
- **Cơ chế:** AutoThread (`AutoThread.java:41`), gửi `SKILL_SELECT` và `PLAYER_ATTACK_N_P`.
- **Rủi ro:**
  - Không chạy khi `ts` đang bật (`:84`).
  - `AutoTanSat.toggleAutoSkill` là code chết (`AutoTanSat.java:200-247`).

**F18. Tự đánh (`ak`) — `AutoAttack.updateAutoAttack`**
- **Mô tả:** đánh `mobFocus` hoặc `charFocus` bằng skill đang chọn khi hết hồi chiêu (`AutoAttack.java:9-40`).
  - Delay = `coolDown * 1.2`, tối thiểu 406 ms.
  - Riêng một số skill dùng `coolDown + 500` (`:114-121`).
- **Kích hoạt:** lệnh `ak` (chỉ có lệnh chat). **Mặc định:** tắt, không lưu.
- **Cơ chế:** AutoThread (`AutoThread.java:42`), gửi `PLAYER_ATTACK_N_P`.
- **Rủi ro:** tự đánh cả người chơi đang trỏ nếu được phép PK (`:30-36`).

**F19. Đánh chuyển mục tiêu (`akn`, `apk`)**
- **Mô tả:** luân phiên đổi `charFocus` qua danh sách người chơi rồi đánh (`AutoSwitchTarget.java:13-75`).
  - Chu kỳ theo hồi chiêu, hoặc theo X ms tuỳ chỉnh.
  - `apk` thêm/xoá người đang trỏ khỏi danh sách.
- **Kích hoạt:** lệnh `akn`, `apk`. Form `Menu > Cài đặt > Đánh Chuyển Mục Tiêu`.
- **Mặc định:** theo hồi chiêu, 1000 ms.
- **RMS:** `Setup_AutoChangeFocus`. Danh sách người không lưu.
- **Cơ chế:** AutoThread (`:43`).
- **Rủi ro:**
  - Khi bật, game gốc bỏ qua logic tự đổi focus (`Char.java:1814,1998,4686,5144`).
  - Ở chế độ "theo hồi chiêu", delay có thể âm, nên đánh mỗi tick.

**F20. Khoá mục tiêu (Tiện ích > Khoá Mục Tiêu) — `KeepTarget.target`**
- **Mô tả:**
  - Chọn một người trong map, rồi cứ 10 frame đặt lại `charFocus` (`KeepTarget.java:23-81`).
  - Vẽ đường vàng tới mục tiêu (`ModInfoOverlay.java:214-216`).
  - Tự huỷ khi người đó rời map.
- **Kích hoạt:** `Menu > Tiện ích > Khoá Mục Tiêu` / `Huỷ Khoá Mục Tiêu` (`TaiptMenu.java:107-111,263-274,617-644`).
- **RMS:** không lưu.

**F21. Auto tái tạo năng lượng (`ttnl`)**
- **Mô tả:** tự dùng skill id 8 (TTNL).
  - Chế độ 0: dùng ngay khi hết hồi chiêu.
  - Chế độ 1: dùng khi HP hoặc MP ≤ X% (`AutoSkillExecutor.java:195-239`).
  - Sau 3 giây chọn lại skill cũ.
- **Kích hoạt:** lệnh `ttnl`. Form `Menu > Cài đặt > Auto Skill` (`AutoSkillSetupForm.java:37-39`).
- **Mặc định:** theo hồi chiêu, 50%.
- **RMS:** `Setup_AutoSkill`. Bật/tắt thì không lưu.
- **Cơ chế:** AutoThread (`:40`).
- **Rủi ro:**
  - Chỉ dò `GameScr.onScreenSkill` (`:202`), nên có thể không chạy trên bàn phím non-touch.
  - Không chạy khi `ts` đang bật.

**F22. Cộng tiềm năng tự động (Tiện ích > Cộng Tiềm Năng)**
- **Mô tả:** chọn HP/KI/Sức đánh/Giáp, rồi luồng riêng cứ 500 ms gửi `upPotential` với số lần cộng 1/10/100 tính theo công thức (`AutoUpPotential.java:20-95`).
  - Dừng khi thiếu tiềm năng hoặc server báo "tối đa" / "bạn chỉ có" / "bạn cần thêm" (`:8-18`, hook ở `GameCanvas.java:2725`).
- **Kích hoạt:** `Menu > Tiện ích > Cộng Tiềm Năng > HP|KI|Sức Đánh|Giáp` (`TaiptMenu.java:237-262`).
- **Cơ chế:** `SUB_COMMAND` (upPotential).
- **Rủi ro:**
  - Mỗi lần chọn lại tạo thêm một thread mới mà không kiểm tra thread cũ còn chạy (`TaiptMenu.java:258-262`).
  - `upCount` có thể giữ giá trị cũ khi không nhánh nào khớp.

## 3. Nhặt / bán / vứt đồ

**F23. Auto nhặt (`anhat`)**
- **Mô tả:** gom item trong bán kính `autoPickDistance`, rồi nhặt lần lượt từ gần tới xa (`AutoPick.java:38-114`).
  - Mỗi item thử tối đa 50 lần. Nhặt xong thì quay về chỗ cũ (nếu không tàn sát).
  - Chế độ: "Tất Cả" (trừ danh sách không nhặt), hoặc "ID Item" (chỉ danh sách nhặt, giới hạn dưới 99 cái).
  - Chỉ nhặt item của mình hoặc item vô chủ.
  - Vẽ vòng tròn xanh bán kính nhặt (`ModInfoOverlay.java:231-242`).
- **Kích hoạt:**
  - Lệnh `anhat`, `Menu > Chức năng > Auto Nhặt`.
  - Form `Menu > Cài đặt > Nhặt Đồ` (`AutoPickSetupForm.java:61-66`).
  - Khoảng cách đặt bằng `xX` hoặc `Tùy Chỉnh > KC Nhặt`.
- **Mặc định:** tắt. Đi bộ, chế độ "Tất Cả", nhặt `76;188;189;190`, không nhặt `342;343;344;345`, khoảng cách 150 (`AutoPickSetupForm.java:30-34`, `TaiptMod.java:29`).
- **RMS:** `Setup_PickItem`, `DistanceAutoPick`. Bật/tắt thì không lưu.
- **Cơ chế:**
  - `TaiptMod.update` mỗi 10 tick, trừ ở nhà (`TaiptMod.java:900-902`).
  - Gửi `ITEMMAP_MYPICK` mỗi lần update, không chờ phản hồi.
- **Rủi ro:**
  - Gõ `x` không kèm số đặt khoảng cách -1, nên tắt nhặt mà không báo (`TaiptMod.java:702-716`). `x` cũng không có trong ReadMe.
  - Mảng được sắp xa trước (`:26-36`), rồi lấy phần tử cuối (`:77`), nên thực tế nhặt món gần nhất trước.

**F24. Danh sách nhặt / không nhặt từ menu item**
- **Mô tả:** trong menu của một item có thêm 4 lệnh "Thêm vào/Xoá khỏi danh sách nhặt/không nhặt" (`Panel.java:2515-2527,5193-5204`, `Item.java:78-235`).
- **RMS:** lưu ngay vào `Setup_PickItem` (`AutoPickSetupForm.save`).

**F25. Lọc đồ — Bán (`locdo`, action "Bán Đồ") — `AutoSellItems`**
- **Mô tả:**
  - Khi túi đầy (hoặc còn đúng N ô trống), Xmap về nhà (map `gender*7`), dịch chuyển tới NPC shop, rồi bán các ID trong danh sách (bỏ qua đồ có sao/đồ set) (`AutoSellItems.java:11-56`).
  - Bán bằng `ITEM_SALE` x2, mỗi món cách 250+500 ms.
- **Kích hoạt:** lệnh `locdo`, `Menu > Chức năng > Lọc Đồ`. Form `Menu > Cài đặt > Lọc Đồ` (`FilterItemSetupForm.java:31-36`).
- **Mặc định:** tắt. Action Bán, danh sách `"225"`, bán khi đầy, N = 6 (`:48-52`).
- **RMS:** `Setup_FilterItem`. Bật/tắt thì không lưu.
- **Cơ chế:** `TaiptMod.update` mỗi 40 tick (`TaiptMod.java:913-915`). Phần bán chạy trên thread riêng.
- **Rủi ro:**
  - Điều kiện thiếu ngoặc (`:31-32`), nên ở chế độ "còn N ô" tác vụ khởi động lại liên tục.
  - `isActive` chỉ được reset trong GoBack (`GoBack.java:57-58`). **Nếu không bật `gb`, sau lần bán đầu tiên thì Tàn sát/Kaioken/Nhặt bị chặn vĩnh viễn** (`TaiptMod.java:891`).
  - Không có delay trước khi mở shop.

**F26. Lọc đồ — Vứt (`locdo`, action "Vứt Đồ") — `AutoDropFilteredItems`**
- **Mô tả:** vứt các item thuộc danh sách (trừ đồ sao/set) (`AutoDropFilteredItems.java:4-17`).
  - Đồng thời mọi lần vứt đồ thủ công được tự xác nhận, không hỏi Có/Không (`Panel.java:4742-4746`).
- **Kích hoạt:** như F25 nhưng chọn "Vứt Đồ".
- **Cơ chế:** AutoThread (`AutoThread.java:66-68`), gửi `USE_ITEM` type 1.
- **Rủi ro:**
  - **Sleep 500 ms cho mỗi ô túi ngay trong AutoThread**, nên mọi tính năng AutoThread bị treo vài chục giây mỗi vòng.
  - Đồ có sao bị vứt thủ công mà không hỏi (AUDIT G4).

**F27. Auto mở capsule kì bí (`cskb`)**
- **Mô tả:** cứ 300 ms dùng item 380 tới khi hết (`AutoThread.java:51-60`).
- **Kích hoạt:** lệnh `cskb`. Không lưu.

**F28. Tự nhặt ở nhà (luôn bật)**
- **Mô tả:** ở map nhà (`gender + 21`), cứ 10 tick gửi `pickItem(-1)` (`TaiptMod.java:921-923`).
- **Rủi ro:** không có công tắc tắt (AUDIT G3).

## 4. Đệ tử

**F29. Đánh khi đệ kêu**
- **Mô tả:** khi nhận chat bắt đầu bằng "sao sư phụ" (`Char.java:6047-6049`), mod tấn công ngay một mục tiêu theo chế độ (`PetHelper.java:39-68`):
  - Đánh quái gần nhất.
  - Treo cờ 8 rồi đánh chính mình.
  - Treo cờ 8 rồi đánh đệ (`charID = -myID`).
- **Kích hoạt:** `Menu > Chức năng > Chức Năng Đệ Tử > Đánh Khi Đệ Kêu > ...` (`TaiptMenu.java:331-352,550-570`). Chỉ có trong menu.
- **RMS:** không lưu.
- **Cơ chế:** AutoThread (`:32`), gửi `CHANGE_FLAG` và `PLAYER_ATTACK_N_P`.
- **Rủi ro:** mode 0 không kiểm tra `findNearestMob()` có null hay không.

**F30. Thoát khi đệ đủ sức mạnh (`out`)**
- **Mô tả:** sức mạnh đệ ≥ ngưỡng thì gọi `TaiptMidlet.instance.exit()` (`AutoExitOnPetPower.java:9-21`).
- **Kích hoạt:**
  - Lệnh `out`.
  - `Menu > ... > Chức Năng Đệ Tử > Thoát Khi Đủ SM` (nhập ngưỡng trước, `TaiptMenu.java:357-364`, `ModSettingInput.java:186-193`).
- **RMS:** `PowerPet`. Bật/tắt thì không lưu.
- **Rủi ro:**
  - **Gõ `out` khi chưa đặt ngưỡng (0) thì thoát game ngay.**
  - Lệnh này có thể bị kích hoạt từ xa (F64).

**F31. Up đệ Kaioken (`kok`, `move`, `mkX`)**
- **Mô tả:** ép đệ sang trạng thái 1 ("Bảo Vệ"), rồi tuỳ chế độ (`AutoKaioken.java:8-47`):
  - Nhảy lên/xuống ±40 px mỗi giây.
  - Hoặc di chuyển tới quái gần nhất / quái chỉ định (lệnh `move` thêm/xoá quái đang trỏ, `:72-80`).
- **Kích hoạt:**
  - Lệnh `kok`, `Menu > ... > Chức Năng Đệ Tử > Auto Kaioken`.
  - Form `Menu > Cài đặt > Auto Kaioken` (`AutoKaiokenSetupForm.java:92-97`).
  - `mkX` (0 chạy, 1 dịch chuyển, 2 A*) đổi kiểu đi nhưng không lưu (`TaiptMod.java:725-737`).
- **RMS:** `Setup_AutoKaioken`. Danh sách quái và bật/tắt không lưu.
- **Cơ chế:** `TaiptMod.update` mỗi 20 tick (`:896-898`), gửi `PET_STATUS` và `PLAYER_MOVE`.
- **Rủi ro:**
  - Chỉ có jitter ±5 px (`:38`), đây cũng là chỗ "giống người" duy nhất trong toàn mod.
  - Xung đột với F33: Kaioken ép đệ trạng thái 1, còn Porata ép trạng thái đã cấu hình mỗi 10 tick. Bật cả hai với trạng thái khác nhau thì hai bên giành nhau gửi `PET_STATUS`.

**F32. Buff đậu đệ tử — `AutoPetBean`**
- **Mô tả:** HP/KI đệ ≤ ngưỡng, hoặc thể lực ≤ X%, thì gọi `GameScr.useHP()` (ăn đậu), delay 500 ms (`AutoPetBean.java:23-40`).
- **Kích hoạt:** form `Menu > Cài đặt > Buff Đậu`.
- **Mặc định:** **tắt** (`petBeanMode = 1`), ngưỡng 1000/1000/1%.
- **RMS:** `Setup_Char`.
- **Cơ chế:** AutoThread (`:39`).
- **Rủi ro:** ngưỡng là số tuyệt đối (int), không phải %.

**F33. Auto Porata (`abt`) và trạng thái đệ sau khi tách**
- **Mô tả:**
  - Dùng bông tai (454/921) khi HP/MP ≤ X%, hoặc định kỳ X ms (`AutoUseBuffItems.java:141-169`).
  - Cứ 10 tick ép đệ về trạng thái đã chọn: Đi Theo / Bảo Vệ / Tấn Công / Về Nhà (`TaiptMod.java:949-971`).
- **Kích hoạt:** lệnh `abt`. Form `Menu > Cài đặt > Porata` (`AutoPorataSetupForm.java:97-102`).
- **Mặc định:** theo %HP/MP 50%, delay 15000 ms, đệ "Bảo Vệ".
- **RMS:** `Setup_AutoPorata`. Bật/tắt thì không lưu.
- **Cơ chế:** `TaiptMod.update` qua `AutoUseBuffItems.update` (`TaiptMod.java:868`), gửi `USE_ITEM` (`where = -1`, theo template).
- **Rủi ro:**
  - Ở chế độ "theo thời gian", bông tai bị dùng lặp lại kể cả khi đang hợp thể.
  - Xung đột `PET_STATUS` với F31 (xem F31).

**F34. Bảng đệ tử hai cột**
- **Mô tả:** khi màn hình rộng, mở bảng đệ kèm bảng trang bị (`PetHelper.java:70-82`, hook ở `Panel.java:1036`).
- **Kích hoạt:** tự động khi mở tab đệ tử.

## 5. Boss

**F35. Thông báo boss (`view1`)**
- **Mô tả:** bắt chat server "Boss ... vừa xuất hiện tại ..." (`GameScr.java:549`, `BossNotify.java:6-18,91-107`), rồi:
  - Hiện 5 boss gần nhất kèm thời gian trôi qua. Map hiện tại tô đỏ.
  - Bấm vào dòng thì Xmap tới map boss (`:121-143`).
  - Vẽ đường đỏ tới các nhân vật `cTypePk == 5` (`:82-88`).
- **Kích hoạt:**
  - Lệnh `view1`, `Menu > Tiện ích > Hiển Thị > Thông Báo Boss`.
  - "Lọc Thông Báo Boss" trong form `Menu > Cài đặt > Săn Boss`: Bật = chỉ boss trong danh sách tên.
- **Mặc định:** tắt hiển thị, lọc tắt (`filterBossNoticeMode = 1`).
- **RMS:** `PaintBoss`, `Setup_AttackBoss`.
- **Rủi ro:**
  - `formatElapsed` dùng `% 3660` thay vì `% 3600` (`:36`).
  - Tìm map theo `indexOf` tên nên có thể khớp nhầm (`:145-160`).
  - `addBossNotice` / `addBossFromMessage` là code chết.

**F36. Dò khu tìm boss (`sb`) — `BossZoneScanner`**
- **Mô tả:** đứng mỗi khu 12 giây. Không thấy boss có tên trong danh sách thì chuyển khu (thứ tự lên/xuống/ngẫu nhiên). Thấy boss thì tự tắt (`BossZoneScanner.java:24-128`).
- **Kích hoạt:** lệnh `sb` (không có trong ReadMe). "Chuyển Khu Tìm Boss" trong form Săn Boss.
- **Mặc định:** tắt, thứ tự "Từ Trên Xuống".
- **RMS:** `Setup_AttackBoss`. Bật/tắt thì không lưu.
- **Cơ chế:** AutoThread (`:36`), gửi `ZONE_CHANGE`. Dùng `rankName2.length` làm số khu, nên phụ thuộc vào `openUIZone` định kỳ (F69).

**F37. Tấn công boss (`akb`) — `AutoAttack.updateAttackBoss`**
- **Mô tả:**
  - Chọn boss gần nhất: "Tất Cả", hoặc "Theo Tên và HP" (tên trong danh sách và HP ≤ `bossHpLimit`).
  - Cách quá 40 px thì teleport tới (tối đa mỗi 500 ms), ngược lại thì đánh (`AutoAttack.java:57-112`).
- **Kích hoạt:** lệnh `akb` (không có trong ReadMe). Form Săn Boss.
- **Mặc định:** "Tất Cả", tên `"super broly"`, HP = 1.
- **RMS:** `Setup_AttackBoss`.
- **Cơ chế:** AutoThread (`:45`).
- **Rủi ro:**
  - Nhận diện boss bằng heuristic "tên viết hoa chữ đầu, không phải pet, không bắt đầu bằng #/$" (`BossInfo.java:8-18`), kèm điều kiện `isMeCanAttackOtherPlayer`.
    - Heuristic chỉ đúng nếu tên người chơi luôn viết thường. Client không kiểm tra điều này (`CreateCharScr` không có ràng buộc chữ hoa), nên quy tắc nằm ở phía server.
    - Nhân vật đặc biệt viết hoa mà không phải boss vẫn bị tính là boss, ví dụ "Ông già", "Tuần lộc" (`ModInfoOverlay.java:51` có loại trừ riêng hai tên này, nhưng `isBossChar` thì không).
  - `bossHpLimit` là `int` (HP là `long`), mặc định 1, nên chế độ theo tên gần như không bao giờ đánh.

**F38. Focus boss (`fb`) — `KeepTarget.autoTargetByName`**
- **Mô tả:** giữ `charFocus` vào boss có tên trong danh sách, ưu tiên theo thứ tự tên rồi theo khoảng cách (`KeepTarget.java:23-64`).
- **Kích hoạt:** lệnh `fb`. Không lưu.
- **Cơ chế:** `TaiptMod.update` (`:867`).

**F39. Né boss (`nb`) — `AvoidBoss`**
- **Mô tả:** thấy boss (theo heuristic F37) thì chuyển sang khu `zoneID - 1`, hoặc `zoneID + 5` nếu ở khu 0. Kiểm tra mỗi giây (`AvoidBoss.java:9-29`).
- **Kích hoạt:**
  - Lệnh `nb`.
  - `Menu > Chức năng > Chức Năng Đệ Tử > Né Boss`.
- **RMS:** không lưu.
- **Rủi ro:**
  - Khu đích có thể không tồn tại.
  - Dùng chung heuristic boss với F37, nên nhân vật đặc biệt viết hoa cũng kích hoạt né.

**Ghi chú chung cho nhóm boss:**
- `isWatchedBoss` (`BossInfo.java:20-30`) không hạ chữ thường token cấu hình. Gõ "Super Broly" sẽ không khớp, trong khi `KeepTarget` lại có hạ chữ.
- Nếu danh sách tên rỗng hoặc có `;;`, token rỗng khớp với mọi tên (`NinjaUtil.split`, `NinjaUtil.java:168-184`).

## 6. Buff / đậu thần / hồi phục

**F40. Buff đậu sư phụ — `AutoMasterBean`**
- **Mô tả:**
  - Chế độ "Theo Chỉ Số": ăn đậu khi HP hoặc KI ≤ ngưỡng (delay 500 ms).
  - Chế độ "Theo Thời Gian": ăn mỗi X ms (`AutoMasterBean.java:17-36`).
- **Kích hoạt:** form `Menu > Cài đặt > Buff Đậu` (`BuffDauSetupForm.java:111-115`).
- **Mặc định:** **Tắt**, ngưỡng 1000/1000, 1000 ms.
- **RMS:** `Setup_Char`.
- **Cơ chế:** AutoThread (`:38`), gọi `GameScr.useHP()`.
- **Rủi ro:** form gọi `parseInt` ngoài `try`. Nhập sai thì không lưu được và ném lỗi (`:37-43`).

**F41. Auto dùng item buff — 7 công tắc: `acn`, `abh`, `abk`, `agx`, `aad`, `akt`, `amd`**
- **Mô tả:** dùng item khi hiệu ứng tương ứng không còn trong `ItemTime`. Kiểm tra mỗi 100 tick (`AutoUseBuffItems.java:41-88`).

  | Lệnh | Item | Item id | ItemTime |
  |---|---|---|---|
  | `acn` | Cuồng nộ | 381 | 2754 |
  | `abh` | Bổ huyết | 382 | 2755 |
  | `abk` | Bổ khí | 383 | 2756 |
  | `agx` | Giáp xên | 384 | 2757 |
  | `aad` | Ẩn danh | 385 | 2760 |
  | `akt` | Khẩu trang | 764 | 7149 |
  | `amd` | Máy dò | 379 | 2758 |

- **Kích hoạt:**
  - Lệnh chat như bảng trên (`TaiptMod.java:374-436`), chỉ bật được khi có item trong túi.
  - `Menu > Chức năng > Auto Item > ...` (`TaiptMenu.java:523-548`).
- **RMS:** không lưu.
- **Cơ chế:** `TaiptMod.update`, gửi `USE_ITEM`.

**F42. Danh sách item tuỳ chỉnh (`itemId-effectId;...`)**
- **Mô tả:** tổng quát hoá F41 cho bất kỳ cặp item/hiệu ứng nào (`AutoUseBuffItems.java:97-118`).
- **Kích hoạt:** `Menu > Chức năng > Auto Item > List Item` (`TaiptMenu.java:481-483`, `ModSettingInput.java:194-198`).
- **RMS:** `ItemConfig`.
- **Rủi ro:** không kiểm tra định dạng, sai thì bị bỏ qua trong im lặng.

**F43. Auto nho (`anho`)**
- **Mô tả:** thể lực ≤ 10% thì dùng nho (211/212) (`AutoUseBuffItems.java:126-139`).
- **Kích hoạt:** lệnh `anho`. Không lưu.

**F44. Auto hồi sinh bằng ngọc (`ahs`)**
- **Mô tả:** chết mà còn ít nhất 1 ngọc thì cứ 20 tick gửi `ME_LIVE` (`TaiptMod.java:945-947`).
- **Kích hoạt:** lệnh `ahs` (`:263-271`). Không lưu.
- **Rủi ro:** tốn ngọc. Có thể kích hoạt từ xa (F64).

**F45. Auto hồi sinh Namek (`ahsnm`)**
- **Mô tả:** dùng skill 7 lên bản thân. Chế độ 0 dùng ngay khi hết hồi chiêu, chế độ 1 dùng theo %HP/MP (`AutoHealNamek.java:24-60`).
- **Kích hoạt:** lệnh `ahsnm` (chỉ cho Namek). Form `Menu > Cài đặt > Auto Skill` (`AutoSkillSetupForm.java:40-42`).
- **RMS:** `Setup_AutoSkill`.
- **Cơ chế:** AutoThread (`:44`), gửi `SKILL_SELECT`.
- **Rủi ro:** chọn lại skill bằng `myskill` sau khi đã đổi sang skill 7. Chuỗi gói gửi đi không có delay.

**F46. Auto TDLT (`tdlt`) — Tự Động Luyện Tập**
- **Mô tả:**
  - Theo dõi thời gian còn lại của item 521 (ItemTime 4387).
  - Khi ≤ X phút: Xmap về map 5, mở NPC 39, mua `min(ngọc, tdltTimes)` lần item 521 bằng `ITEM_BUY`, rồi dùng/tắt-bật lại (`AutoTDLT.java:17-161`).
  - Tự bật `GameScr.isAutoPlay` khi ở map đã lưu.
- **Kích hoạt:** lệnh `tdlt` (bắt buộc đã bật `gb`, `TaiptMod.java:210-221`). Form `Menu > Cài đặt > Tự Động Luyện Tập`.
- **Mặc định:** 60 phút, 1 lần.
- **RMS:** `Setup_AutoTDLT`. Bật/tắt thì không lưu.
- **Cơ chế:** `TaiptMod.update` mỗi 30 tick (`:909-911`), mua hàng trên thread riêng.
- **Rủi ro:**
  - Tiêu ngọc tự động.
  - `getOption1Param` là code chết.

**F47. Xin đậu / Cho đậu / Thu đậu — 3 công tắc: `xindau`, `chodau`, `thudau`**
- **Xin đậu:** gửi `CLAN_MESSAGE` xin đậu mỗi 301 giây (`AutoPean.java:72-80`).
- **Cho đậu:** cho đậu vào yêu cầu đầu tiên trong bang chưa đủ (`CLAN_DONATE`) mỗi 20 tick (`:82-90`).
  - Lỗi so sánh tên bằng `!=` thay vì `equals`, nên có thể chọn cả yêu cầu của chính mình.
- **Thu đậu:** chỉ chạy ở map nhà 21–23 (`:9-70`).
  - Mở rương. Nếu rương có dưới 30 đậu thì cất đậu từ túi vào (`GET_ITEM`).
  - Túi dưới 20 đậu thì thu hoạch cây đậu: `OPEN_UI_MENU`, `MENU`, `OPEN_UI_CONFIRM`.
- **Kích hoạt:** lệnh chat như trên, `Menu > Chức năng > Auto Đậu > ...` (`TaiptMenu.java:993-1013`).
- **RMS:** không lưu.
- **Cơ chế:** `TaiptMod.update` (`:933-943`).

## 7. Nhiệm vụ

- **Không có tính năng tự làm nhiệm vụ.**
- Mod chỉ đọc `Char.myCharz().taskMaint.taskId` trong XMap: chặn map chưa mở (`XMap.java:379-386`) và tránh map Cold (`:344`). Đây là ràng buộc của F01, không tính là mục riêng.

## 8. UI / hiển thị

**F48. Overlay thông tin map (luôn bật)**
- **Mô tả:**
  - Tên map, id, khu, giờ GMT+7 (`ModInfoOverlay.java:126-129`).
  - Nhấp nháy "Tàn sát" khi đang bật (`:131-143`).
  - Hook ở `GameScr.java:979`.

**F49. Người & boss trong map (`view2`)**
- **Mô tả:**
  - Liệt kê người chơi: HP, hành tinh, hướng. Người PK (`cTypePk == 5`) và người đang trỏ tô đỏ (`ModInfoOverlay.java:36-88`).
  - **Bấm vào tên thì teleport tới người đó** (`:94-124`, `TaiptMenu.java:694-696`).
- **Kích hoạt:** lệnh `view2`, `Menu > Tiện ích > Hiển Thị > Người Trong Map`.
- **RMS:** `PaintChar`.

**F50. Thông tin sư phụ (`view3`)**
- **Mô tả:** SM, TN, HP%, KI%, SĐ, TL (`ModInfoOverlay.java:152-177`).
- **RMS:** `InfoChar`.

**F51. Thông tin đệ tử (`view4`)**
- **Mô tả:** như F50 cho đệ (`:179-204`).
- **RMS:** `InfoPet`.

**F52. Thông tin up (`view5`) — `FarmStats`**
- **Mô tả:** thời gian treo, SM sư phụ/đệ và vàng tăng thêm kèm trung bình mỗi giờ (`FarmStats.java:30-77`). Bật lại thì reset số liệu.
- **RMS:** `InfoUp`.
- **Rủi ro:** "Vàng nhặt" thực chất là chênh lệch `xu`, gồm cả vàng tiêu/bán.

**F53. Check thông tin (`view6`)**
- **Mô tả:**
  - Thông tin mục tiêu đang trỏ: khiên, khỉ, huýt sáo, thôi miên, choáng, TDHS, trói (`ModInfoOverlay.java:382-421,345-376`).
  - Cảnh báo ai đang trói ai và Xayda đang bom trong/ngoài tầm (`:305-339`).
- **RMS:** `CheckInfo`.
- **Rủi ro:** dòng HP quái hiển thị `mob.holdEffID` làm HP tối đa (`:349`), và TDHS hiển thị `handPointY` (`:413`). Có thể do mapping đặt tên sai field, cũng có thể là bug hiển thị.

**F54. Ẩn người / quái / item — 3 công tắc: `annguoi`, `anquai`, `anitem`**
- **Mô tả:**
  - **Ẩn người:** xoá hẳn người khác khỏi `vCharInMap` mỗi 5 tick (`HideObjects.java:24-31`, `TaiptMod.java:929-931`).
  - **Ẩn quái / ẩn item:** chỉ bỏ qua bước vẽ (`GameScr.java:674,721`).
- **Kích hoạt:** lệnh chat như trên, `Menu > Tiện ích > Ẩn/Hiện`.
- **RMS:** `RemoveChar`, `RemoveMob`, `RemoveItem`.
- **Rủi ro:**
  - Ẩn người xoá phần tử khi đang lặp nên bỏ sót phần tử kế tiếp.
  - Vì xoá dữ liệu, các tính năng cần `vCharInMap` bị ảnh hưởng: AutoFlag, LockPlayer, đánh chuyển mục tiêu, Khoá mục tiêu, view2.
  - `clearItemMap` / `clearMobs` là code chết.

**F55. Xoá hiệu ứng — 4 công tắc: Hào Quang, Bom & QCKK, Hợp Thể, Thái Dương Hạ San**
- **Mô tả:** bỏ vẽ các hiệu ứng tương ứng (`Char.java:955,1109,2097,5731`, `GameScr.java:555,604,1120,5175`).
- **Kích hoạt:** `Menu > Tiện ích > Xóa Hiệu Ứng > ...` (`TaiptMenu.java:222-236,429-433`). Chỉ có trong menu.
- **RMS:** `SuperEff`, `BombQCKK`, `Fusion`, `TDHS`.

**F56. Xoá đồ hoạ (`xdh`) — `ReduceGraphics`**
- **Mô tả:** tắt nền, hiệu ứng, tile trang trí, chỉ vẽ viền tile rắn (`ReduceGraphics.java:6-28`, `TileMap.java:348-349`, `GameCanvas.java:466`).
- **Kích hoạt:** lệnh `xdh`.
- **RMS:** `reduceGraphic`.
- **Rủi ro:** `enabled = reduceGraphic || lowGraphic` (`:4`). Nếu đã bật "giảm đồ hoạ" gốc của game thì `xdh` tắt không giữ được qua lần khởi động sau.

**F57. Màu nền (Tùy chỉnh > Màu Nền)**
- **Mô tả:** tô nền một màu RGB. Giá trị -1 nghĩa là tắt (`ReduceGraphics.java:30-39`, `ModSettingInput.java:174-185`).
- **RMS:** `ColorBG`.

**F58. Ảnh nền tuỳ chỉnh**
- **Mô tả:** nạp ảnh từ `file://` (có sửa đường dẫn `storage/emulated/0`) và vẽ giữa màn hình (`CustomBackground.java:10-56`, `GameCanvas.java:464-465`).
- **Kích hoạt:** form `Menu > Cài đặt > Ảnh Nền`.
- **Mặc định:** tắt (`backgroundMode = 1`).
- **RMS:** `BG_Image`.
- **Rủi ro:** đọc được bất kỳ đường dẫn file nào (AUDIT G8). Có in log `System.out`.

**F59. Tốc độ game (`tdX`, Tùy chỉnh > Tốc Game)**
- **Mô tả:** `gameSpeedDelay = 100 - X` là thời gian ngủ của mỗi frame (`TCanvas.java:31`, `TaiptMod.java:776-786`).
- **Mặc định:** 40 ms (tương đương "60").
- **RMS:** `SpeedGame`.
- **Rủi ro:**
  - Gõ `td` không kèm số đặt delay 100 (chậm nhất).
  - Kéo theo đổi chu kỳ mọi tính năng `gameTick % N`.

**F60. Màn hình đen tiết kiệm (phím `s`, nút S)**
- **Mô tả:** chuyển sang `BlackScreenCanvas`, đặt `gameSpeedDelay = 100`. Nhấn phím bất kỳ để trở lại (`BlackScreenCanvas.java:12-39`).
- **Kích hoạt:** cần hotkey.

**F61. Menu mod, nút nổi và bật/tắt phím tắt (`hotkey`)**
- **Mô tả:**
  - Menu "MENU HÙNG HERO" và cây menu con (`TaiptMenu.java:935-966`).
  - Nút ảnh nổi, nút phím tắt cảm ứng (`:40-90,872-933`).
  - Lệnh `hotkey` bật/tắt phím c/b/z/j/k/l/g/s/x (`TaiptMod.java:251-255`).
  - Nút **Capsule** (dùng 193/194) và **Bông tai** (454/921), phím `c`/`b` (`TaiptMenu.java:149-170`, `GameScr.java:3111-3145`).
- **RMS:** `HotKey` (mặc định tắt).
- **Rủi ro:** `showTitleMenu` (`TaiptMenu.java:22-38`) không ai gọi, và các id 810/820 của nó không có handler (code chết).

**F62. Bảng lệnh chat (`hd`) và Hướng dẫn**
- **Mô tả:**
  - Nạp `ReadMe.txt` thành danh sách lệnh. Điều hướng bằng phím 2/8, chọn bằng 5/OK, thoát bằng 0. Lệnh chứa "X" bị từ chối (`ChatCommandMenu.java:145-228`, hook ở `GameCanvas.java:740`).
  - `Menu > Hướng dẫn` hiện cùng nội dung (`TaiptMenu.java:791-831`).
- **Rủi ro:** ReadMe ghi lệnh `nsq` ("up đệ né siêu quái") nhưng **không có handler**. Gõ `nsq` sẽ gửi thành chat công khai.

**F63. Ẩn thông báo lỗi chuyển khu**
- **Mô tả:**
  - Không hiện hộp thoại "Không thể đổi khu vực..." (`GameCanvas.java:2726-2735`).
  - Bỏ info "Chưa thể chuyển" (`InfoMe.java:60`).
  - Thông báo có "khu vực này" thì dừng Xmap (`:61-63`).
  - Đi kèm `AutoOnOff.checkMaintenanceNotice` (F67), hàm này còn in một con số debug lên màn hình (`AutoOnOff.java:58`).
- **Kích hoạt:** luôn bật.

**F73. Hiện ID item và số sao trong danh sách đồ**
- **Mô tả:** mỗi dòng item trong các bảng đồ hiện `[id] tên` màu xanh và "N sao" màu đỏ (`Item.java:150-161`). Gọi từ `Panel.java:2200,3971,6688`.
- **Công dụng:** người dùng lấy ID ở đây để điền danh sách nhặt/không nhặt/lọc đồ (F23–F26).
- **Kích hoạt:** luôn bật.

## 9. Điều khiển từ xa

**F64. Điều khiển từ xa qua Firebase (`FirebaseRemoteControl`)**
- **Mô tả:**
  - Cứ 5 giây PATCH chỉ số nhân vật lên `<url>/users/<id>/chars/<tên>.json`.
  - Đọc `chat_cmd.json`, chạy nội dung như lệnh chat mod, rồi xoá (`FirebaseRemoteControl.java:96-176`).
- **Kích hoạt:** form `Menu > Cài đặt > Điều Khiển Từ Xa`. Phải tự nhập URL `https://` và UserID (`:92-94`).
- **Mặc định:** tắt (`remoteControlMode = 1`), URL rỗng.
- **RMS:** `Setup_Controller`.
- **Cơ chế:**
  - `AutoThread` gọi `startIfDue` (`AutoThread.java:29`) để khởi động một thread vĩnh viễn.
  - Dùng `HttpConnection` với POST + `X-HTTP-Method-Override`.
- **Rủi ro:**
  - Không xác thực. Tên nhân vật không được URL-encode.
  - Lệnh từ xa có thể là `out`, `ahs`, `locdo`, `tdlt`, `s100`...
  - User-Agent giả Chrome.
  - Xem AUDIT G2.

## 10. Mạng / kết nối

**F65. Tự kết nối lại (`alogin`)**
- **Mô tả:** ở màn chọn server, đếm `waitCount` tới `delayLogin / 20` rồi gọi `serverScreen.perform(3, null)` để đăng nhập (`AutoOnOff.java:70-100`, `ServerListScreen.java:100-102`).
- **Kích hoạt:**
  - Lệnh `alogin`, `Menu > Chức năng > Auto Login > Tự Kết Nối`.
  - Delay đặt ở `Tùy Chỉnh > Delay Login`.
- **Mặc định:** tắt, 30000 ms.
- **RMS:** `DelayLogin`. Bật/tắt thì không lưu.
- **Rủi ro:**
  - Đếm theo frame, không theo ms, nên với 40 ms/frame thì delay thực khoảng gấp đôi.
  - `AutoReconnect.relogin()` là code chết.

**F66. Check lag (`checklag`) — `LagChecker`**
- **Mô tả:** nếu tiềm năng không tăng trong 60 giây thì `resetToLogin()`, ngắt kết nối và về màn login (`LagChecker.java:9-23`).
- **Kích hoạt:** lệnh `checklag` (không có trong ReadMe). Không lưu.
- **Cơ chế:** AutoThread (`:62-64`).
- **Rủi ro:** tên gây hiểu nhầm. Bật lúc không farm thì cứ mỗi phút bị đá ra. Chỉ hợp lý khi kết hợp F65.

**F67. Auto On-Off theo giờ / theo thông báo bảo trì**
- **Mô tả:**
  - **Theo thời gian:** trong khung giờ off (GMT+7) thì `resetToLogin`, và không đăng nhập lại cho tới giờ on.
  - **Theo bảo trì:** đọc info "bảo trì ... X phút". Logout ngay nếu X ≤ 10, ngược lại hẹn logout sau X−10 phút (`AutoOnOff.java:6-68`).
  - Hook ở `InfoMe.java:65`.
- **Kích hoạt:** form `Menu > Cài đặt > Auto On-Off`. Cần bật `alogin`.
- **Mặc định:** tắt (`autoOnOffMode = 1`), off 03:00, on 03:30.
- **RMS:** `Setup_AutoOnOff`.
- **Cơ chế:** AutoThread (`:30`).

**F68. Proxy và server tuỳ chọn (form tồn tại nhưng không dùng tới)**
- **Mô tả:** có form Proxy HTTP/SOCKS5 (`ProxySetupForm.java:32-37`, RMS `Setup_Proxy`) và form thêm server (`AddServerForm`, `SaveServerIpThread.java:18-39`, RMS `List_Server`).
- **Thực tế:**
  - Không có lệnh `.show()` nào trỏ tới hai form này.
  - Không đoạn code nào ngoài các form đọc `proxyHost`/`proxyType`/`serverListData`.
  - Nên đây là **tính năng chết** (AUDIT G10). Proxy thực tế nằm ở emulator.

**F69. Request định kỳ ẩn (luôn bật)**
- **Mô tả:**
  - `openUIZone` mỗi 20 tick (`TaiptMod.java:917-919`).
  - `petInfo` mỗi 20 tick khi có đệ (`:925-927`).
  - `nudgeCharMove` sau mỗi lần load map (`Controller.java:1224`, `PetHelper.java:31-37`).
  - Load map lỗi thì tự `reloadCurrentMap` (`Controller.java:1219`).
- **Rủi ro:** tạo lưu lượng kiểu bot, không tắt được (AUDIT G3).

## 11. Khác

**F70. Auto chat (`atc`)**
- **Mô tả:** lần lượt chat từng đoạn trong nội dung (cách nhau bằng `;`) mỗi X ms (`AutoChat.java:16-39`).
- **Kích hoạt:** lệnh `atc`. Form `Menu > Cài đặt > Auto Chat` (`AutoChatSetupForm.java:71-74`).
- **Mặc định:** tắt, "Chat Công Cộng", nội dung `"Mod by Hùng Hero"` (quảng cáo), 6000 ms.
- **RMS:** `Setup_AutoChat`.
- **Cơ chế:** AutoThread (`:31`).
- **Rủi ro:**
  - Chế độ "Chat Thế Giới" chỉ thêm điều kiện còn ≥ 5 ngọc, nhưng vẫn gọi `Service.chat` (`CHAT_MAP`), không phải `chatGlobal` (`:27-29`).
  - Nội dung trùng tên lệnh mod sẽ chạy lệnh thay vì gửi chat.

**F71. Treo cờ chống PK (`cflag`)**
- **Mô tả:** map không có ai treo cờ thì tự treo cờ 8. Có người treo cờ thì gỡ cờ về 0. Delay 1 giây (`AutoFlag.java:26-43`).
- **Kích hoạt:**
  - Lệnh `cflag`.
  - `Menu > Chức năng > Chức Năng Đệ Tử > Treo Cờ Chống PK`.
- **RMS:** không lưu.
- **Cơ chế:** AutoThread (`:33`), gửi `CHANGE_FLAG`.
- **Rủi ro:** bị vô hiệu khi bật Ẩn người (F54).

**F72. Giảm sức mạnh / bám người (`gsm`) — `LockPlayer`**
- **Mô tả:** khoá ID của người đang trỏ, rồi (`LockPlayer.java:30-170`):
  - Khi trong map có người khác: chạy tới một quái và đứng đó.
  - Khi không có ai: nếu người bị khoá không ở trong map thì tự mặc Yardrat (`GET_ITEM` 4) và `gotoPlayer` (`REQUEST_PLAYERS`), ngược lại thì trỏ vào người đó.
  - Chết thì tự về nhà.
- **Kích hoạt:** lệnh `gsm`. Không lưu.
- **Cơ chế:** AutoThread, chạy cả khi chết (`AutoThread.java:70`).
- **Rủi ro:** tự thay trang bị. Teleport liên tục.

**(Không đánh số, chưa xác định nguồn). Auto vòng quay may mắn — `AutoCrackBallTask`**
- **Mô tả:** nút giữa trong màn `CrackBallScr` bật luồng tự chọn 7 bóng rồi quay lặp lại (`CrackBallScr.java:458-464`, `AutoCrackBallTask.java:14-54`).
- **Lưu ý:** không xác nhận được đây là code mod hay code gốc, vì không có hook nào trong `TaiptMod`/`TaiptMenu`.
- **Rủi ro:** tiêu vé/ngọc liên tục.

**Không phải tính năng mod:**
- `MobCapcha` chỉ vẽ captcha do server gửi, không tự giải (`Controller.java:2738-2753`, `MobCapcha.java:22-84`). Không có code tự điền `keyInput`.
- `PetFollow` là phần vẽ pet đi theo của game gốc (`Controller2.java:675-683`).


---

## Bảng tổng hợp

Mặc định chỉ trạng thái lúc khởi động khi chưa có RMS.

| Nhóm | Tính năng | Class | Kích hoạt | Mặc định |
|---|---|---|---|---|
| Di chuyển/map | F01 Xmap | `XMap`, `XmapStep`, `XmapSetupForm` | Menu > Di chuyển; `xmap`; phím x | tắt |
| Di chuyển/map | F02 Qua map trái/giữa/phải | `XmapStep` | phím j/k/l | — |
| Di chuyển/map | F03 Dịch chuyển tới mục tiêu | `TaiptMod` | `g`; phím g | — |
| Di chuyển/map | F04 SmartMove A* | `AutoMove`, `PathFinder` | `sm x y` / `mv x y` | — |
| Di chuyển/map | F05 Xem toạ độ | `TaiptMod` | `xy` | — |
| Di chuyển/map | F06 Tốc độ chạy | `TaiptMod`, `AutoThread` | `sX`; Tùy chỉnh > Tốc Chạy | **BẬT (8)** |
| Di chuyển/map | F07 Tự leo tường | `TaiptMod.update` | tự động khi ts/xmap/kok | bật kèm |
| Di chuyển/map | F08 Auto vào khu | `AutoJoinZone` | `kX`; nút Auto ở bảng khu | tắt |
| Di chuyển/map | F09 Chuyển khu nhanh | `TaiptMenu` | Menu > Chuyển khu; phím z | — |
| Di chuyển/map | F10 Goback | `GoBack` | `gb`; Menu > Chức năng | tắt |
| Di chuyển/map | F11 Về lại khu cũ | `AutoReconnect`, `AutoThread` | `sz`; Auto Login > Vào Lại Khu | tắt |
| Di chuyển/map | F12 Khoá vị trí | `PetHelper` | `kvt`; Chức Năng Đệ Tử | tắt |
| Đánh quái & skill | F13 Tàn sát | `AutoTanSat`, `AutoTanSatSetupForm` | `ts`; Menu > Tàn Sát | tắt |
| Đánh quái & skill | F14 Danh sách quái tàn sát | `AutoTanSat` | `add`/`addd`/`rsvt` | rỗng |
| Đánh quái & skill | F15 Khoảng cách tàn sát | `TaiptMod` | `ktsX`; Tùy chỉnh | -1 (không giới hạn) |
| Đánh quái & skill | F16 Chuyển khu khi lag/hết quái | `AutoTanSat` | form Đánh quái | tắt |
| Đánh quái & skill | F17 Auto skill | `AutoSkillExecutor` | `ats`; `skillX Y`; bảng Skill | tắt |
| Đánh quái & skill | F18 Tự đánh | `AutoAttack` | `ak` | tắt |
| Đánh quái & skill | F19 Đánh chuyển mục tiêu | `AutoSwitchTarget` | `akn`, `apk`; form | tắt |
| Đánh quái & skill | F20 Khoá mục tiêu | `KeepTarget` | Tiện ích > Khoá Mục Tiêu | tắt |
| Đánh quái & skill | F21 Auto TTNL | `AutoSkillExecutor` | `ttnl`; form Auto Skill | tắt |
| Đánh quái & skill | F22 Cộng tiềm năng | `AutoUpPotential` | Tiện ích > Cộng Tiềm Năng | — |
| Nhặt/bán/vứt đồ | F23 Auto nhặt | `AutoPick`, `AutoPickSetupForm` | `anhat`; `xX`; menu; form | tắt |
| Nhặt/bán/vứt đồ | F24 DS nhặt/không nhặt | `Panel`, `Item` | menu item | có sẵn |
| Nhặt/bán/vứt đồ | F25 Lọc đồ – bán | `AutoSellItems` | `locdo`; form Lọc Đồ | tắt |
| Nhặt/bán/vứt đồ | F26 Lọc đồ – vứt | `AutoDropFilteredItems`, `Panel` | `locdo` + action Vứt | tắt |
| Nhặt/bán/vứt đồ | F27 Mở capsule kì bí | `AutoThread` | `cskb` | tắt |
| Nhặt/bán/vứt đồ | F28 Tự nhặt ở nhà | `TaiptMod.update` | luôn bật | **BẬT** |
| Đệ tử | F29 Đánh khi đệ kêu | `PetHelper` | Chức Năng Đệ Tử | tắt |
| Đệ tử | F30 Thoát khi đệ đủ SM | `AutoExitOnPetPower` | `out`; menu | tắt |
| Đệ tử | F31 Up đệ Kaioken | `AutoKaioken` | `kok`, `move`, `mkX`; form | tắt |
| Đệ tử | F32 Buff đậu đệ | `AutoPetBean` | form Buff Đậu | tắt |
| Đệ tử | F33 Auto Porata + trạng thái đệ | `AutoUseBuffItems`, `TaiptMod` | `abt`; form Porata | tắt |
| Đệ tử | F34 Bảng đệ hai cột | `PetHelper` | tự động | bật |
| Boss | F35 Thông báo boss | `BossNotify` | `view1`; form Săn Boss | tắt |
| Boss | F36 Dò khu tìm boss | `BossZoneScanner` | `sb` | tắt |
| Boss | F37 Tấn công boss | `AutoAttack` | `akb` | tắt |
| Boss | F38 Focus boss | `KeepTarget` | `fb` | tắt |
| Boss | F39 Né boss | `AvoidBoss` | `nb`; menu | tắt |
| Buff/đậu thần/hồi phục | F40 Buff đậu sư phụ | `AutoMasterBean` | form Buff Đậu | tắt |
| Buff/đậu thần/hồi phục | F41 Item buff (7 công tắc) | `AutoUseBuffItems` | `acn`/`abh`/`abk`/`agx`/`aad`/`akt`/`amd`; Auto Item | tắt |
| Buff/đậu thần/hồi phục | F42 List item tuỳ chỉnh | `AutoUseBuffItems` | Auto Item > List Item | rỗng |
| Buff/đậu thần/hồi phục | F43 Auto nho | `AutoUseBuffItems` | `anho` | tắt |
| Buff/đậu thần/hồi phục | F44 Hồi sinh bằng ngọc | `TaiptMod` | `ahs` | tắt |
| Buff/đậu thần/hồi phục | F45 Hồi sinh Namek | `AutoHealNamek` | `ahsnm`; form Auto Skill | tắt |
| Buff/đậu thần/hồi phục | F46 Auto TDLT | `AutoTDLT` | `tdlt` (cần `gb`); form | tắt |
| Buff/đậu thần/hồi phục | F47 Xin/Cho/Thu đậu (3 công tắc) | `AutoPean` | `xindau`/`chodau`/`thudau`; Auto Đậu | tắt |
| Nhiệm vụ | (không có; chỉ chặn map theo taskId trong F01) | `XMap` | — | — |
| UI/hiển thị | F48 Overlay map/khu/giờ | `ModInfoOverlay` | luôn bật | **BẬT** |
| UI/hiển thị | F49 Người trong map + tap teleport | `ModInfoOverlay` | `view2` | tắt |
| UI/hiển thị | F50 Thông tin sư phụ | `ModInfoOverlay` | `view3` | tắt |
| UI/hiển thị | F51 Thông tin đệ tử | `ModInfoOverlay` | `view4` | tắt |
| UI/hiển thị | F52 Thông tin up | `FarmStats` | `view5` | tắt |
| UI/hiển thị | F53 Check thông tin | `ModInfoOverlay` | `view6` | tắt |
| UI/hiển thị | F54 Ẩn người/quái/item (3 công tắc) | `HideObjects` | `annguoi`/`anquai`/`anitem` | tắt |
| UI/hiển thị | F55 Xoá hiệu ứng (4 công tắc) | `HideObjects` | Tiện ích > Xóa Hiệu Ứng | tắt |
| UI/hiển thị | F56 Xoá đồ hoạ | `ReduceGraphics` | `xdh` | tắt (hoặc theo lowGraphic) |
| UI/hiển thị | F57 Màu nền | `ReduceGraphics` | Tùy chỉnh > Màu Nền | -1 (tắt) |
| UI/hiển thị | F58 Ảnh nền tuỳ chỉnh | `CustomBackground`, `BackgroundSetupForm` | form Ảnh Nền | tắt |
| UI/hiển thị | F59 Tốc độ game | `TaiptMod`, `TCanvas` | `tdX`; Tùy chỉnh | 40 ms |
| UI/hiển thị | F60 Màn hình đen | `BlackScreenCanvas` | phím s | — |
| UI/hiển thị | F61 Menu, nút nổi, hotkey, Capsule/Bông tai | `TaiptMenu`, `GameScr` | phím m; `hotkey`; c/b | menu bật, hotkey tắt |
| UI/hiển thị | F62 Bảng lệnh chat + Hướng dẫn | `ChatCommandMenu` | `hd`; Menu > Hướng dẫn | — |
| UI/hiển thị | F63 Ẩn lỗi chuyển khu | `GameCanvas`, `InfoMe` | luôn bật | **BẬT** |
| UI/hiển thị | F73 Hiện ID item + số sao | `Item`, `Panel` | luôn bật | **BẬT** |
| Mạng/kết nối | F65 Tự kết nối lại | `AutoReconnect`, `AutoOnOff` | `alogin`; Auto Login | tắt |
| Mạng/kết nối | F66 Check lag | `LagChecker` | `checklag` | tắt |
| Mạng/kết nối | F67 Auto On-Off | `AutoOnOff`, `AutoOnOffSetupForm` | form Auto On-Off | tắt |
| Mạng/kết nối | F68 Proxy/Server tuỳ chọn (chết) | `ProxySetupForm`, `AddServerForm` | không truy cập được | — |
| Mạng/kết nối | F69 Request định kỳ ẩn | `TaiptMod`, `PetHelper` | luôn bật | **BẬT** |
| Điều khiển từ xa | F64 Firebase | `FirebaseRemoteControl`, `RemoteControlSetupForm` | form Điều Khiển Từ Xa | tắt |
| Khác | F70 Auto chat | `AutoChat` | `atc`; form | tắt |
| Khác | F71 Treo cờ chống PK | `AutoFlag` | `cflag`; menu | tắt |
| Khác | F72 Giảm sức mạnh / bám người | `LockPlayer` | `gsm` | tắt |
| Khác | (không số) Auto vòng quay — chưa rõ mod hay gốc | `AutoCrackBallTask` | nút trong `CrackBallScr` | tắt |

---

## Khoảng trống

### A. Tính năng phổ biến ở các mod NRO khác mà bản này chưa có

Chỉ liệt kê những gì đã kiểm chứng bằng grep thô (`/usr/bin/grep`, không qua hook rút gọn) trên toàn bộ `*.java`, cộng với đọc trọn các class mod.

- **Tự làm nhiệm vụ** (auto quest): trong code mod, `taskMaint` chỉ xuất hiện ở `XMap` để chặn map.
- **Tự giải captcha:** `keyInput` chỉ được ghi bởi code khởi tạo (`Controller.java:2740`) và hai đường nhập tay của người dùng (`GameScr.java:2386-2391` chạm, `:3717-3723` phím). Không có code tự giải.
- **Tự đi doanh trại / bản đồ kho báu / khí gas, tự mua/dùng bùa, tự nâng cấp/ép sao/pha lê hoá, tự giao dịch:** các chuỗi này chỉ có trong code gốc (`mResources`, `ServerScr`, handler UI), không có trong class mod.
- **Âm thanh/cảnh báo khi boss xuất hiện hoặc bị tấn công:** không class mod nào gọi `SoundMn` / `playSound` / `vibrate`. Chỉ hiện chữ.
- **Né/thoát khi có người chơi lạ vào map:** kết luận dựa trên đọc trọn các class mod. `AvoidBoss` chỉ né "boss", `AutoFlag` chỉ đổi cờ, `LockPlayer` chỉ né sang đứng cạnh quái.
- **Proxy và server tuỳ chọn hoạt động thật:** form có nhưng không truy cập được và không dùng giá trị (F68).
- **Lưu trạng thái bật/tắt các auto:** gần như mọi công tắc auto (`ts`, `ak`, `anhat`, `gb`, `locdo`, `alogin`, buff...) mất sau khi khởi động lại.
- **`nsq` (up đệ né siêu quái):** có trong `ReadMe.txt` nhưng chưa cài đặt.

### B. Tính năng có nhưng còn yếu hoặc lỗi

- **Chống phát hiện gần như không có:**
  - Tốc chạy 8 bật sẵn (F06).
  - `teleportTo` gửi 3 gói liền nhau.
  - Leo tường tức thời (F07).
  - Request định kỳ không tắt được (F28, F69).
  - Chỉ có jitter ±5 px ở Kaioken.
- **AutoThread bị treo:** `AutoDropFilteredItems` sleep 500 ms mỗi ô túi trong AutoThread (F26).
- **Bán đồ khoá cứng các auto khác:** `AutoSellItems.isActive` không được reset khi tắt Goback, nên Tàn sát/Nhặt/Kaioken bị chặn vĩnh viễn. Điều kiện thiếu ngoặc (F25).
- **Nhận diện boss thô:** dựa vào tên viết hoa chữ đầu (`BossInfo.isBossChar`).
  - Đúng chỉ khi server bắt tên người chơi viết thường.
  - Nhân vật đặc biệt viết hoa ("Ông già", "Tuần lộc") vẫn bị `akb`/`nb`/`sb` coi là boss.
  - `isWatchedBoss` phân biệt hoa thường. Danh sách rỗng thì khớp mọi tên.
  - `bossHpLimit` là `int` và mặc định 1.
- **`handleValueCommand` nuốt chat và gán sai khi thiếu số:**
  - `s` thì tốc 0. `td` thì delay 100. `k` thì khu 0. `x` thì tắt nhặt.
  - Chat bắt đầu bằng `sm`/`mv` bị nuốt.
- **`out` khi chưa đặt ngưỡng:** thoát game ngay (F30).
- **Ẩn người phá dữ liệu:** xoá `vCharInMap` khi đang lặp, làm hỏng các tính năng phụ thuộc (F54).
- **`sz` spam đổi khu:** gửi `ZONE_CHANGE` mỗi 100 ms (F11).
- **Auto chat "Thế Giới":** thực ra vẫn chat map (F70).
- **Lỗi nhỏ khác:**
  - `formatElapsed` dùng `3660` (F35).
  - Delay login tính theo frame (F65).
  - Hiển thị HP tối đa của quái sai field (F53).
  - `AutoPean.autoDonate` so sánh chuỗi bằng `!=`.
  - `AutoUpPotential` có thể chạy nhiều thread chồng nhau.
- **Form cài đặt:** `Integer.parseInt` ngoài `try` (Buff Đậu, Săn Boss, Auto On-Off, ...). Nhập sai thì không lưu.
- **`LagChecker`:** thực chất là "tiềm năng không đổi trong 60 giây thì logout", không đo lag.
- **Code chết:**
  - `TaiptMenu.showTitleMenu`
  - `XMap.findPathSimple`, `XMap.showAllPlanetMenu`
  - `AutoTanSat.findNearestMobSimple`, `AutoTanSat.toggleAutoSkill`
  - `BossNotify.addBossNotice`
  - `AutoReconnect.relogin`
  - `HideObjects.clearItemMap`, `HideObjects.clearMobs`
  - `AutoTDLT.getOption1Param`
  - `ProxySetupForm`, `AddServerForm`, `SaveServerIpThread` (không truy cập được)

---

## Danh sách lệnh chat đầy đủ

Xử lý trong `TaiptMod.handleChatCommand` (`TaiptMod.java:106-630`) và `handleValueCommand` (`:651-788`).
- Cột "ReadMe" cho biết lệnh có trong `resources/ReadMe.txt` hay không.
- X, Y là số. Lệnh dạng `chữX` cho phép có khoảng trắng (ví dụ `view 1`).

| Lệnh | Tác dụng | file:line | ReadMe |
|---|---|---|---|
| `skillX Y` / `skill X Y` | Đặt skill ở ô X vào slot auto Y (1–10) | `TaiptMod.java:107-191` | có |
| `skillX` / `skill X` | Xoá skill ô X khỏi danh sách auto | `:164-181` | có |
| `sm x y` / `mv x y` | SmartMove A* tới (x, y) | `:193-209` | không |
| `tdlt` | Bật/tắt auto TDLT (cần `gb`) | `:210-221` | có |
| `hd` | Mở bảng lệnh chat | `:223-227` | có |
| `gsm` | Bật/tắt giảm sức mạnh (khoá người đang trỏ) | `:229-238` | có |
| `sb` | Bật/tắt dò khu tìm boss | `:240-244` | không |
| `xy` | In toạ độ | `:246-249` | không |
| `hotkey` | Bật/tắt phím tắt (lưu `HotKey`) | `:251-255` | có |
| `checklag` | Bật/tắt check lag | `:257-261` | không |
| `ahs` | Bật/tắt hồi sinh bằng ngọc | `:263-271` | có |
| `g` | Dịch chuyển tới mục tiêu đang trỏ | `:272-297` | có |
| `akb` | Bật/tắt tấn công boss | `:299-303` | không |
| `ahsnm` | Bật/tắt tự hồi sinh Namek | `:305-313` | có |
| `ats` | Bật/tắt auto skill | `:315-319` | có |
| `apk` | Thêm/xoá người đang trỏ khỏi danh sách đánh chuyển | `:321-328` | có |
| `akn` | Bật/tắt đánh chuyển mục tiêu | `:330-334` | có |
| `ak` | Bật/tắt tự đánh | `:336-340` | có |
| `move` | Thêm/xoá quái đang trỏ khỏi danh sách di chuyển Kaioken | `:342-349` | có |
| `anhat` | Bật/tắt auto nhặt | `:350-360` | có |
| `atc` | Bật/tắt auto chat | `:362-366` | có |
| `locdo` | Bật/tắt lọc đồ (bán/vứt) | `:368-372` | có |
| `acn` | Auto Cuồng nộ (381) | `:374-382` | có |
| `abh` | Auto Bổ huyết (382) | `:383-391` | có |
| `abk` | Auto Bổ khí (383) | `:392-400` | có |
| `agx` | Auto Giáp xên (384) | `:401-409` | có |
| `aad` | Auto Ẩn danh (385) | `:410-418` | có |
| `akt` | Auto Khẩu trang (764) | `:419-427` | có |
| `amd` | Auto Máy dò (379) | `:428-436` | có |
| `cskb` | Auto mở capsule kì bí (380) | `:437-445` | có |
| `alogin` | Bật/tắt tự kết nối lại | `:447-451` | có |
| `sz` | Bật/tắt về lại khu cũ | `:453-460` | có |
| `xdh` | Bật/tắt xoá đồ hoạ (lưu `reduceGraphic`) | `:462-466` | có |
| `ts` | Bật/tắt tàn sát | `:468-472` | có |
| `add` | Thêm/xoá vị trí quái đang trỏ | `:474-481` | có |
| `addd` | Thêm/xoá tên quái đang trỏ | `:482-489` | có |
| `rsvt` | Xoá danh sách vị trí và tên quái | `:491-496` | có |
| `xmap` | Mở menu Xmap | `:498-501` | có |
| `gb` | Bật/tắt Goback | `:503-514` | có |
| `annguoi` | Ẩn người (lưu `RemoveChar`) | `:516-520` | có |
| `anquai` | Ẩn quái (lưu `RemoveMob`) | `:522-526` | có |
| `anitem` | Ẩn item (lưu `RemoveItem`) | `:528-532` | có |
| `anho` | Auto nho | `:534-538` | có |
| `abt` | Auto Porata | `:540-544` | có |
| `xindau` | Auto xin đậu | `:546-550` | có |
| `chodau` | Auto cho đậu | `:552-556` | có |
| `thudau` | Auto thu đậu | `:558-562` | có |
| `cflag` | Treo cờ chống PK | `:564-568` | có |
| `out` | Thoát khi đệ đủ sức mạnh | `:570-581` | có |
| `kok` | Bật/tắt up đệ Kaioken | `:583-587` | có |
| `nb` | Bật/tắt né boss | `:589-593` | có |
| `kvt` | Bật/tắt khoá vị trí | `:595-608` | có |
| `ttnl` | Bật/tắt auto TTNL | `:609-612` | có |
| `fb` | Bật/tắt focus boss | `:613-616` | có |
| `ktsX` / `kts` | Bán kính tàn sát X quanh vị trí hiện tại; không số = -1 (lưu `RangeTanSat`) | `:685-701` | có |
| `xX` / `x` | Khoảng cách nhặt X; không số = -1, tức tắt nhặt (lưu `DistanceAutoPick`) | `:702-716` | không |
| `sX` | Tốc độ chạy X; không số = 0 (lưu `SpeedChar`) | `:718-723` | có |
| `mkX` | Kiểu di chuyển Kaioken: 0 chạy, 1 dịch chuyển, 2 A* (không lưu) | `:725-737` | không |
| `tdX` | Tốc game X (0–100); không số = 0 (lưu `SpeedGame`) | `:776-786` | có |
| `kX` | Auto vào khu X; không số = khu 0 | `:739-742` | có |
| `view1` | Thông báo boss (`PaintBoss`) | `:746-749` | có |
| `view2` | Người & boss trong map (`PaintChar`) | `:750-753` | có |
| `view3` | Thông tin sư phụ (`InfoChar`) | `:754-757` | có |
| `view4` | Thông tin đệ tử (`InfoPet`) | `:758-761` | có |
| `view5` | Thông tin up (`InfoUp`), reset `FarmStats` | `:762-766` | có |
| `view6` | Check thông tin (`CheckInfo`) | `:767-770` | có |
| `nsq` | **Không có handler.** Gõ vào sẽ gửi thành chat công khai | — | có (lỗi) |

**Phím tắt** (`GameScr.java:3110-3196`). Mọi phím đều cần bàn phím QWERTY (`TField.isQwerty`). Trừ `m`, các phím còn lại cần bật thêm `hotkey`:

| Phím | Tác dụng |
|---|---|
| `c` | Capsule |
| `b` | Bông tai |
| `z` | Bảng khu |
| `j` / `k` / `l` | Qua map trái / giữa / phải |
| `g` | Dịch chuyển tới mục tiêu |
| `s` | Màn hình đen |
| `x` | Xmap |
| `m` | Menu mod (không cần `hotkey`) |
