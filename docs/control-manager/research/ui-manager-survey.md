# Khảo sát giao diện client và hiệu năng / UX của Control Manager (2026-11-02)

Tài liệu đầu vào cho đợt thiết kế lại. Repo: `nro-mod` tại commit `2155eac`. Đây chỉ là khảo sát, không sửa file nào
trong repo (chỉ chạy `./gradlew -q build -x test`). Mọi dẫn chứng ghi theo dạng `đường/dẫn:dòng`; dòng tính theo bản
đang có trên đĩa lúc khảo sát.

Các tài liệu đã đọc trước, không làm lại: `docs/control-manager/DESIGN.md`, `docs/control-manager/ui-redesign.md`,
`docs/control-manager/enhance-plan.md`.

- Phần A: giao diện client gốc (J2ME 2.5.2).
- Phần B: hiệu năng và UX của Control Manager, gồm số đo offline.

# Phần A. Giao diện client gốc (J2ME 2.5.2)

Đường dẫn tính từ `src/dragonboy252/java/nro/`, trừ khi ghi rõ gốc khác. Một frame = `TaiptMod.gameSpeedDelay`, mặc định
40 ms, tức khoảng 25 fps (`mod/TaiptMod.java:35`, `TCanvas.java:33-38`). "N frame" nghĩa là N × 40 ms.

## A1. Màn hình và vòng đời

- Lớp nền `screen/mScreen.java`:
  - nút lệnh `cmdW=68`, `cmdH=26` (17 khi h ≤ 160) (`mScreen.java:11-12`, `GameCanvas.java:1075-1078`);
  - `switchToMe()` gán `GameCanvas.currentScreen`, bật toàn màn hình và gọi `System.gc()` (`mScreen.java:128-134`);
  - `updateKey()`: phím 5/12/13 hoặc chạm thanh lệnh đáy gọi lệnh trái/giữa/phải (`mScreen.java:19-55`, vùng chạm `:77-119`);
  - `mScreen.ITEM_HEIGHT = 22`. `mFont.getWidth()` không tham số thực ra trả chiều cao glyph (`GameCanvas.java:1057`, `gfx/mFont.java:92-94`).
- Chuyển màn chỉ bằng `X.switchToMe()`: không có ngăn xếp màn, không có hiệu ứng chuyển.
  - `SplashScr` chạy đủ 150 frame (khoảng 6 s) rồi sang `serverScreen` (`screen/SplashScr.java:87-97`).
  - `ServerListScreen` → `loginScr` / `serverScr` (`screen/ServerListScreen.java:524`, `:560`, `:643`), rồi `ChooseCharScr`,
    `SelectCharScr`, `GameScr`.
  - `GameScr.switchToMe` gửi `finishLoadMap` (`screen/GameScr.java:3847-3870`).
  - `ChooseCharScr` có khung cố định 300 × 200 quanh tâm (`ChooseCharScr.java:19-23`).
- Vòng frame `GameCanvas.update` (`GameCanvas.java:2294-`):
  - `ManagerHook.tick()` chạy đầu frame (`:2295`);
  - đúng một tầng nhận input, theo thứ tự `serverChatPopUp` → `currChatPopup` → `currentDialog` → `menu` → `panel` (`:2382-2393`);
  - `currentScreen.update()` luôn chạy (`:2433`).
- Thứ tự vẽ `GameCanvas.paint` (`GameCanvas.java:2051-2289`): `shouldPaint` → màn → panel → InfoDlg → dialog/menu →
  info, popUpYesNo, chat → Hint → serverChat → màn chờ đen → bộ đếm FPS ở (0,0).

## A2. `ui/Panel.java` (9 044 dòng)

| Thông số | Giá trị | Dòng |
|---|---|---|
| `WIDTH_PANEL` | khai báo 240, bị ghi đè thành **176** (bằng w nếu w < 176) | `Panel.java:105`, `GameCanvas.java:1131-1134` |
| Kích thước | 176 × h, bám mép trái hoặc phải | `Panel.java:6744-6766` |
| Header | `yScroll = 80`; tiêu đề ở y=59, vạch ở y=78 | `Panel.java:6752`, `:7600-7640` |
| Vùng list | `wScroll = 172`, `hScroll = H-96`; dòng `ITEM_HEIGHT = 24` | `Panel.java:6748-6754` |
| Tab | `TAB_W = W/5-1 = 34` | `Panel.java:6768-6772` |
| Nút đóng | toạ độ cứng `x=156, y=3`, chỉ đúng khi panel rộng 176 | `Panel.java:750-751` |
| Lưới túi (mod) | `invCols = max(4, wScroll/38)` = 4 cột, ô 43 px | `Panel.java:2357-2363` |

- Có khoảng 20 type panel: 0 chính (Nhiệm vụ / Hành trang / Kỹ năng / Bang / Chức năng, `Panel.java:952`), 1 shop
  (`:569`), 2 rương (`:5928`), 3 danh sách khu (`:7772`), 4 bản đồ (`:6850`, toạ độ cứng theo hành tinh `:93-100`),
  12 nâng cấp (`:3767`), 13 giao dịch (`:790`), 19 tuỳ chọn (`:7876`), 21 đệ tử (`:1937`)…
- Danh sách "Chức năng" (`gfx/SoundMn.java:93-149`): "Đổi khu" nằm hàng 5, hoặc hàng 6 khi có đệ.
- Hoạt ảnh:
  - panel trượt mỗi frame khoảng nửa quãng còn lại (`Panel.java:5222-5231`);
  - `timeShow = 20` frame (800 ms) sau `show()`, trong lúc đó `hide()` bị bỏ qua (`Panel.java:760`, `:5198-5199`);
  - đổi khu chỉ gửi `requestChangeZone` **sau khi panel trượt đóng xong** (`Panel.java:5711-5716`, `:5235-5246`).

| Thao tác (chạm) | Số chạm | Dòng |
|---|---|---|
| Mở hành trang | 2 (1 nếu tab được nhớ) | `GameScr.java:2838`, `:5381-5389`; `Panel.java:6779-6781` |
| Dùng một vật phẩm | 4, cộng 10 frame chờ | `Panel.java:2635-2660`; `Menu.java:427` |
| Đổi khu | 4, cộng chờ server và chờ panel đóng | `Panel.java:1025-1027`, `:5711`, `:5241-5246` |
| Gán skill vào phím | 3-4 | `GameScr.java:1578-1596` |

## A3. HUD trong GameScr

- Khung nhân vật (`paintImageBar`, `GameScr.java:5446-5494`): ảnh 155 × 41 ở (0,0), HP ở (83,5) rộng 66, MP ở (83,20)
  rộng 59 (`:1522-1525`). **Mọi toạ độ đều cứng**, không tính theo w/h.
- Thanh kinh nghiệm cao 2 px sát đáy (`GameScr.java:1059-1071`).
- Thanh skill (`GameScr.java:2701-2760`): ô 30 px khi w ≤ 320, 40 px khi lớn hơn; bản chạm `ySkill = h-40`. Căn giữa
  thì tính theo w, khoảng đệm là hằng số.
- Nút chạm (`loadCamera`, `GameScr.java:1637-1749`): vùng 34 × 34 cho chat/mục tiêu, 40 × 40 cho đánh/HP.
- GamePad (`ui/GamePad.java:179-215`): nhỏ / vừa / lớn theo w < 300 / ≤ 380 / > 380.
- HUD **không có minimap**: bản đồ chỉ có trong panel type 4.
- `ModInfoOverlay.paintModInfo` vẽ chữ từ y=80, dòng cách 10 px, x=5 (khối đệ tử ở x=120)
  (`mod/ModInfoOverlay.java:104-170`, `GameScr.java:1055-1058`).

## A4. Dialog

| Lớp | Đặc điểm | Dòng |
|---|---|---|
| `MsgDlg` | cao 80 px; chữ `tahoma_7b_dark` cách dòng 14 px | `ui/MsgDlg.java:32-84`; `GameCanvas.java:2764-2795` |
| Lọc dialog | `startOKDlg` nuốt một số thông báo theo chuỗi tiếng Việt cứng | `GameCanvas.java:2783-2795` |
| `InputDlg` | TField cao 24, khung cao 69 | `ui/InputDlg.java:10-51` |
| `PopUpYesNo` | cao 29, tự đóng sau `max(15, len/3)` s | `ui/PopUpYesNo.java:42-84` |
| `Menu` | ô 60 × 60 xếp ngang, cuộn ngang; chạm phải chờ `waitToPerform = 10` frame (400 ms), phím 2 frame | `ui/Menu.java:151-211`, `:313`, `:320`, `:427` |
| `ChatPopup` | rộng `min(320, w-30)`, cao tối đa `h-80`, chờ 10 frame sau khi mở | `ui/ChatPopup.java:148-182`, `:657-658` |
| `Info` | hiện ít nhất 70 frame (2,8 s) | `ui/Info.java:88-100` |
| `Command` | 68 × 26, loại rộng 160 | `ui/Command.java:25-26`, `:63` |

## A5. Font

- `gfx/mFont.java` là font bitmap: glyph PNG giải XOR từ `/x1/myfont/`, metrics ở `/myfont/tahoma_7|tahoma_7b|tahoma_8b|number`
  (`mFont.java:13-37`, `:138-158`). Bộ ký tự là một chuỗi tiếng Việt cố định (`mFont.java:12`).

| Font | Glyph | Cao | Rộng |
|---|---|---|---|
| `tahoma_7` | 224 | 11 px | 2-10 px |
| `tahoma_7b` | 224 | 11 px | 2-12 px |
| `tahoma_8b` | 224 | 14 px | 3-14 px |
| `number` | 13 | 8 px | 1-5 px |

- Mỗi màu là một PNG riêng. "Small" và "bigNumber" chỉ là tên khác, **không có cỡ lớn thật** (`mFont.java:38-52`).
- Đổ bóng vẽ glyph 3 lần; `lowGraphic` bỏ bóng (`mFont.java:64-90`).
- `mGraphics.zoomLevel` nhân cả toạ độ nguồn lẫn đích, nhưng metrics font không đổi theo zoom.

## A6. Ảnh và atlas

- `mSystem.load` → `XorImageLoader.loadImage`: đường dẫn `"/x"+zoom+path`, khoá XOR `{-22,2,12,4,5,2,-10}`
  (`util/mSystem.java:196-212`, `gfx/XorImageLoader.java:8-47`).
- Chỉ có `resources/x1/`, không có x2/x3/x4. `TCanvas` ép `zoomLevel = 1` ở cả 4 nhánh độ phân giải (`TCanvas.java:91-99`).
- Tuỳ chọn "Màn hình lớn/nhỏ" ghi `levelScreenKN` nhưng không chỗ nào đọc lại: code chết (`Panel.java:69-74`, `:5333-5341`).
- `SmallImage`: atlas `Big0..3` cộng bảng `NR_image` (`gfx/SmallImage.java:97-119`, `:248-251`). Icon lẻ lấy theo thứ tự
  resource → kho của manager → RMS → hỏi server (`:121-161`). Hàng chờ tải rút 1 icon mỗi 2 frame (`GameCanvas.java:2305-2320`).

## A7. Input

- Chạm: `TCanvas.pointer*` chia toạ độ cho zoom rồi gọi `GameCanvas.onPress/onDrag/onRelease` (`TCanvas.java:11-15`,
  `:62-84`; `GameCanvas.java:1010-1025`, `:1901-1915`). Kéo quá 10 px thì không còn là click.
- Hit-test là polling mỗi frame (`isPointerHoldIn`), không có hệ sự kiện (`GameCanvas.java:2760-2762`).
- `isTouchControl` khi w ≥ 240; `isTouchControlSmallScreen` khi w < 320 (`GameCanvas.java:1063-1072`).
- Phím: keycode J2ME ánh xạ vào `keyPressed[]`/`keyHold[]` (`GameCanvas.java:792-960`).
- `Panel`, `Menu`, `ChatPopup` mỗi lớp tự viết `updateKey()` cho cả phím lẫn chạm.

## A8. Kích thước màn hình và scaling trong emulator

- Game đọc `w`, `h` **một lần** trong constructor `GameCanvas` (`GameCanvas.java:1054-1062`); `sizeChanged` để trống (`:2291-2292`).
- Emulator (`src/taipt-emulator/java/org/microemu/app/`):
  - `device/resizable/device.xml`: display resizable, khung 240 × 320, font hệ thống SansSerif 10/12/14;
  - **độ phân giải game do kích thước khung slot quyết định lúc khởi động MIDlet** (`ui/swing/EmulatorSlotPanel.java:939-951`);
  - resize ở chế độ nhiều slot chỉ `repaint` (`MainComponentResizeListener.java:44-52`);
  - `SwingDisplayComponent` co ảnh giữ tỉ lệ, nội suy **NEAREST_NEIGHBOR** (`ui/swing/SwingDisplayComponent.java:50-68`);
  - cửa sổ mặc định 1024 × 700 (`Main.java:795-801`); lưới slot `cols = ceil(sqrt(n × 1.6))` (`ui/swing/MultiScreenPanel.java:187`, `:565-566`);
  - menu Swing: File; Options → "Scaled display" x2/x3/x4 mở frame riêng (`Main.java:606-616`); TaiPT.DEV (Proxy, tự ngủ,
    quản lý bộ nhớ, kiểu Lưới/Tab, đồng bộ) (`Main.java:581-790`); thanh trạng thái CPU/RAM (`Main.java:555-556`).

## A9. Vòng frame và FPS

- `TCanvas.run`: `update()` → `repaint()` → `serviceRepaints()` → ngủ `gameSpeedDelay - thời gian frame`, tối thiểu 2 ms
  (`TCanvas.java:17-42`). **Logic và vẽ chung một nhịp**: đổi FPS là đổi tốc độ game.
- Key `tg` (0-100) đặt `gameSpeedDelay = 100 - tg` (`src/dragonboy252/manager/nro/hook/control/ModFlags.java:92-100`).
  Mặc định 60, tức 40 ms; "trong cơ chế" khi ≤ 60 (`src/manager/java/dev/taipt/manager/mod/ModCatalog.java:113`).
- Bộ đếm FPS vẽ ở (0,0) (`GameCanvas.java:2280-2288`), đè lên khung nhân vật và vùng chạm menu (0,0,60,50).

## A10. Overlay và hook vẽ của mod

| Điểm | Dòng |
|---|---|
| `ManagerHook.shouldPaint()` đầu `paint` | `GameCanvas.java:2052` |
| `ManagerHook.tick()` đầu `update` | `GameCanvas.java:2295` |
| `ModInfoOverlay.paintModInfo` sau `paintInfoBar` (map/khu, giờ, FarmStats, sư phụ/đệ, boss, người trong map) | `GameScr.java:1055-1058`; `mod/ModInfoOverlay.java:104-200` |
| Cờ `view1..6` lưu RMS | `ModFlags.java:34-58`, `:128-139` |
| `HideObjects`, `ReduceGraphics` trong vòng vẽ map | `GameScr.java:633`, `:682`, `:752`, `:799`, `:851-891` |
| `CustomBackground` | `GameCanvas.java:518-523` |

`BlackScreenCanvas` đã bị xoá ở commit `b46b479`. `docs/research/gameplay.md:1687` và `docs/research/mod-features.md:584`,
`:785` vẫn nhắc tới nó, nên các đoạn đó đã cũ.

## A11. Điểm đau UX thấy trong code

1. **Chữ nhỏ.** Glyph cao 11 px và 14 px, không có cỡ lớn. Slot to hơn độ phân giải lúc khởi động thì ảnh bị phóng
   nearest-neighbor nên vỡ hạt (`SwingDisplayComponent.java:61-64`).
2. **Bố cục thời 176 px.** Panel rộng cố định 176, nút đóng ở x=156, khung HP cứng, header 80 px. Màn rộng 800 px vẫn
   chỉ dùng 176 px cho panel.
3. **Độ phân giải khoá lúc khởi động**, không đổi theo resize.
4. **Menu sâu.** Đổi khu và dùng đồ đều 4 chạm; "Đổi khu" nằm hàng 5-6 của danh sách 9-11 hàng.
5. **Trễ cố định theo frame.**

   | Trễ | Frame | Thời gian | Dòng |
   |---|---|---|---|
   | Menu khi chạm | 10 | 400 ms | `Menu.java:427` |
   | ChatPopup | 10 | 400 ms | `ChatPopup.java:150` |
   | Panel `timeShow` | 20 | 800 ms | `Panel.java:760` |
   | Panel trượt | khoảng 6-8 mỗi chiều | 240-320 ms | `Panel.java:5222-5231` |
   | Splash | 150 | 6 s | `SplashScr.java:87` |
   | Tải icon | 1 icon mỗi 2 frame | 80 ms/icon | `GameCanvas.java:2305` |

6. **Bộ đếm FPS** đè khung nhân vật và vùng chạm menu.
7. **Overlay mod** chỉ là chữ 11 px, không nền, đè cột trái từ y=80 và có thể đụng nút menu (0,50).
8. **Chuỗi tiếng Việt cứng:** bộ lọc `startOKDlg` (`GameCanvas.java:2785-2790`), nhãn overlay
   (`ModInfoOverlay.java:105`, `:118`, `:143`), menu emulator (`Main.java:625`, `:650-660`). Phần còn lại nằm gọn trong
   `mResources.loadLanguague` (`util/mResources.java:394`, `:530-545`).
9. **Không có minimap trên HUD.**

## A12. Thay đổi an toàn phía client (chỉ đồ hoạ, không đổi giao thức)

- **Panel:** tính `WIDTH_PANEL` theo w, ví dụ `max(176, w/3)` (`GameCanvas.java:1131`); nút đóng theo `W-20`
  (`Panel.java:750`); tăng `invCols` (`Panel.java:2357`).
- **Cỡ chữ:** vẽ một font bitmap lớn theo đúng định dạng (224 glyph, mỗi glyph 4 short `x,y,w,h`, `mFont.java:147-158`),
  hoặc dùng `Graphics.setFont/drawString` của MIDP (SansSerif 10/12/14 trong device.xml).
- **Zoom 2× toàn cục:** cần đủ bộ asset x2 (font, HUD, atlas, SmallImage) và bỏ ép zoom ở `TCanvas.java:91-99`. Tốn công
  làm asset.
- **HUD:** dời hoặc ẩn bộ đếm FPS; thêm nền mờ cho overlay; đặt overlay theo chiều cao `imgPanel` (41 px) và `cmdMenu.y`.
- **Rút trễ thuần hiển thị:** `Menu.waitToPerform`, `Panel.timeShow`, hệ số trượt, gửi `requestChangeZone` ngay trong
  `doFireZone`. Gói tin vẫn là gói gốc, chỉ đổi thời điểm gửi. Cần benchmark trước khi chốt (CLAUDE.md nguyên tắc 5).
- **Emulator** (Java 8, Swing tự do): khởi động slot ở độ phân giải đặt trước, hoặc khởi động lại MIDlet khi resize; đổi
  nội suy sang bilinear (`SwingDisplayComponent.java:63`); dùng back buffer để EDT không chờ khoá của luồng game (xem B3).

## A13. Ràng buộc

- Code game và hook build ở class version 49 (`src/dragonboy252/build.gradle:24-38`): không lambda, dùng `Vector`/`Hashtable`.
- Chỉ có API MIDP 2.0 / CLDC 1.1 qua MicroEmulator (manifest khai MIDP-2.1 / CLDC-1.1).
- **Không có menu mod trong game.** Mọi tuỳ chọn mới (cỡ chữ, độ rộng panel…) phải là key trong `ModCatalog` cộng hook
  `ModControl`/`ModFlags`, lưu RMS (CLAUDE.md nguyên tắc 6).
- Logic gắn với frame: đổi `gameSpeedDelay` hay số frame chờ là đổi tốc độ game, phải giữ `tg` ≤ 60.
- Một số logic chạy trong `paint` (captcha, đóng băng TDHS, gói đánh cuối animation, `ManagerHook.java:338-342`), nên
  không được bỏ hẳn `paint` khi tối ưu.


---

# Phần B. Control Manager: hiệu năng và UX

## B0. Mô hình chạy

Manager, emulator và mọi slot game cùng chạy trong một JVM:

- `Launcher.main` gọi `org.microemu.app.Main.main`, rồi dựng manager (`src/manager/java/dev/taipt/manager/Launcher.java:43-78`).
- Mỗi slot có một `MIDletClassLoader` riêng, tạo mới mỗi lần nạp game
  (`src/taipt-emulator/java/org/microemu/app/ui/swing/EmulatorSlotPanel.java:927-929`).
- Mọi class game được đọc lại từ jar và đi qua `ClassPreprocessor.instrument`
  (`src/taipt-emulator/java/org/microemu/app/classloader/MIDletClassLoader.java:67-68`, `:110`).
- `loadClass` của classloader này là `synchronized` (`MIDletClassLoader.java:152`). Vì vậy `GameLink` ghi rõ: không gọi
  từ luồng Swing (`src/manager/java/dev/taipt/manager/slot/GameLink.java:14`).

Manager nói chuyện với game của từng slot qua `GameLink`, bằng reflection tới `nro.ManagerHook`:

- Các `Method` được cache theo classloader và bind lại khi slot nạp game mới (`GameLink.java:117-148`).
- Mọi lời gọi đều `synchronized` trên đối tượng `GameLink` của slot đó (`GameLink.java:27`, `:47`, `:60`, `:72`, `:85`, `:97`, `:108`).
- Kiểu dữ liệu qua lại chỉ là `String`, `String[]`, `Hashtable`, `byte[]` (DESIGN.md mục 3.1).

## B1. Đường snapshot (game → manager)

### Phía game

- `ManagerHook.tick()` được gọi ở đầu `GameCanvas.update`, trên luồng game của slot (`src/dragonboy252/java/nro/GameCanvas.java:2295`).
- Mỗi tick, khi đang trong game, hook chạy khoảng 20 bộ máy mod: HomeHeal, goto, BuffScheduler, PetKeeper, TargetKeeper,
  SkillKeeper, ItemCatalog, BeanKeeper, TdltKeeper, DropQueue, StashTrip, ModControl, Bench, ZoneKeeper, FarmEngine,
  EventHunter (`src/dragonboy252/manager/nro/ManagerHook.java:213-272`).
- Snapshot được dựng lại mỗi `SNAPSHOT_MS = 400` ms, tính theo đồng hồ thật (`ManagerHook.java:52`, `:274-282`). Sau
  mỗi lệnh chạy xong, `lastSnapshotAt = 0` để snapshot kế được dựng ngay ở tick sau (`ManagerHook.java:204-208`).
- `buildSnapshot()` tạo một `Hashtable` mới (`ManagerHook.java:704-819`):
  - Khoảng 10 khoá chung: `screen`, `connected`, `key`, `dials`, `keyMs`, `server`, `modResult`, `error`, `seq`,
    `pending`, `data`, `percent`; thêm `servers` và `dialog` khi có.
  - Khi đang trong game, thêm:
    - 82 khoá `mod.<k>` (đếm từ các mảng `KEYS` mà `ModControl.KEYS` ghép lại, `hook/control/ModControl.java:20-22`).
      Mỗi `ModControl.get` dò tuần tự tối đa 11 mảng `KEYS` (`ModControl.java:32-45`).
    - Các `report(h)` của 11 bộ máy, `stats` của sư phụ và đệ tử (mỗi người 8 khoá, `ManagerHook.java:313-320`).
    - Danh sách người chơi, boss và icon đầu boss: duyệt toàn bộ `GameScr.vCharInMap` (`ManagerHook.java:787-807`).
    - Các chuỗi lớn:
      - `items`: mọi template item, khoảng 1 700 dòng. Có cache theo kích thước bảng (`hook/item/ItemCatalog.java:26-49`),
        nên chỉ truyền tham chiếu.
      - `maps`: cache theo bảng tên map (`ManagerHook.java:408-...`).
      - `picks`: dựng lại mỗi 400 ms từ tối đa 100 dòng (`hook/item/PickLog.java:27-34`).
      - `bag`: dựng lại mỗi lần (`ItemCatalog.java:66-79`).
      - `icons`: chuỗi chẩn đoán dựng lại mỗi lần (`ManagerHook.java:759-761`).
  - Ước lượng: khoảng 170-200 cặp khoá/giá trị cho mỗi slot trong game, dựng 2,5 lần mỗi giây trên luồng game.
- `snapshot` là trường `volatile` (`ManagerHook.java:56`). Manager đọc bằng `snapshot()` (`:165`), không có khoá.

### Phía manager

- Một luồng duy nhất `manager-poll` (`ScheduledExecutorService` một luồng) chạy `poll()` với `scheduleWithFixedDelay(...,
  0, 1, SECONDS)` (`src/manager/java/dev/taipt/manager/slot/SlotController.java:169-173`, `:192`). Chu kỳ thật là 1 s
  cộng thời gian của chính `poll`.
- Mỗi lượt `poll()` (`SlotController.java:529-590`) làm các việc sau:
  1. `SwingUtilities.invokeAndWait` để đọc danh sách slot, trạng thái, classloader và `isShowing()` (`:531-536`).
     Luồng poll bị chặn tới khi EDT rảnh.
  2. Với mỗi slot `RUNNING`:
     - `GameLink.snapshot` chép `Hashtable` sang `HashMap` mới bằng `String.valueOf` cho từng cặp (`GameLink.java:36-39`);
     - `shareIcons` gọi `takeFreshIcons` (`SlotController.java:546`);
     - `setVisible` khi slot đổi trạng thái hiện/ẩn (`:548-553`).
  3. `new SlotInfo(...)` phân tích khoảng 70 trường (`slot/SlotInfo.java:95-178`). `SlotInfo.equals` so `summary()`,
     là một chuỗi dựng lại mỗi lần gọi (`SlotInfo.java:203-205`). Kết quả được so với lần trước để in ra stdout
     (`SlotController.java:556-559`).
  4. Bảy lời gọi `learn` / `see`: `SkillNames`, `MapNames`, `MobNames`, `ItemNames.learn/seeBag/seeGround`,
     `BossNames` (`SlotController.java:560-566`).
     - `ItemNames.learn` thoát sớm nhờ `list.equals(lastLearned)`. Chuỗi là cùng một tham chiếu nên so sánh tốn O(1)
       (`store/ItemNames.java:135-139`).
     - `seeBag` thì `split` toàn bộ túi mỗi giây (`ItemNames.java:174-184`).
     - `seeGround` ghi file khi có id mới (`ItemNames.java:63-80`).
  5. `fetchIcons()`; `advance()` từng phiên (máy trạng thái đăng nhập, mod, cảnh báo); auto login; `shareOwners`;
     `bossScan`.
  6. `publish()` dựng `Map<String, AccountSession>` mới, rồi `invokeLater` gọi mọi listener trên EDT
     (`SlotController.java:1236-1249`).
- Phía UI: listener của `ManagerWindow` gán `slotInfos` và `sessions`, rồi gọi `refresh()` mỗi giây, kể cả khi không có
  gì đổi (`ui/ManagerWindow.java:121-125`, `:874-909`). Mỗi lần `refresh()`:
  - `groupsPanel.refreshMembers()`: `members.fireTableDataChanged()`, `groups.repaint()` và `updateButtons()`
    (`ui/ModGroupsPanel.java:272-276`);
  - `model.fireTableRowsUpdated(0, accounts.size()-1)`: vẽ lại toàn bộ bảng tài khoản (10 cột, `ManagerWindow.java:1015-1016`);
  - `slotModel.fireTableDataChanged()`: dựng lại toàn bộ bảng slot (`ManagerWindow.java:908`). Lựa chọn hàng trong bảng
    slot có nguy cơ bị xoá mỗi giây.
- Lệch nhịp: game dựng snapshot mỗi 400 ms, manager đọc mỗi khoảng 1 s. Khoảng 60 % lần `buildSnapshot` không ai đọc.
  Với 10 slot, đó là khoảng 15 lần dựng `Hashtable` 200 khoá mỗi giây bị bỏ đi.

### Rủi ro đã thấy

- `poll` dùng `invokeAndWait` (`SlotController.java:531`). Khi EDT bận (ví dụ `FeatureCards.rebuild`, mở hộp thoại lớn,
  hoặc nhập 16 000 icon), cả vòng điều khiển dừng theo: máy trạng thái đăng nhập, Go back, Rà boss, auto login.
- Hàng đợi lệnh của hook chỉ chạy `queue.elementAt(0)` (`ManagerHook.java:194-210`). Lệnh `mod` trả `false` khi game không
  ở trong game (`ManagerHook.java:551-554`), nên nó nằm ở đầu hàng và chặn mọi lệnh sau (head-of-line blocking).
  Hiện được gỡ nhờ `cancel()` trước khi đăng nhập lại (`SlotController.java:1152`, `:1214`). Tuy vậy, một lệnh `act` /
  `goto` gửi khi slot vừa rớt mạng vẫn có thể bị kẹt cho tới lúc đó.
- `scheduleRetry` chứa `Thread.sleep(300)` trên luồng poll (`SlotController.java:1155`). Mọi slot khác chậm thêm 300 ms ở
  lượt đó.

## B2. Đường cài đặt (bấm Lưu và áp dụng → `ModControl.set` trong từng slot)

1. **Chỉnh giá trị trong thẻ:** `FeatureCards.set` (`ui/FeatureCards.java:659-670`) ghi vào map `values` dùng chung, rồi
   gọi `onChange`.
   - `onChange` là `setDirty(true)` (`ModGroupsPanel.java:77`), và `setDirty(true)` gọi `host.saveDraft(...)`
     (`ModGroupsPanel.java:396-399`): **mỗi bước spinner, mỗi ký tự, mỗi công tắc là một lần ghi file nháp trên EDT**
     (`ManagerWindow.java:831-837` → `ManagerStore.saveDraft`).
   - Nếu thay đổi là "cấu trúc" (công tắc BOOL, khoá chính, vượt ngưỡng cơ chế) thì `invokeLater(this::rebuild)`
     (`FeatureCards.java:668-670`). `rebuild()` gọi `removeAll()` rồi dựng lại mọi thẻ của danh mục đang lọc
     (`FeatureCards.java:94-113`).
2. **Bấm "Lưu" / "Lưu và áp dụng":** `ModGroupsPanel.save(apply)` chạy trên EDT (`ModGroupsPanel.java:342-394`):
   - Duyệt `ModCatalog.all()` hai lần để tìm giá trị ngoài cơ chế và tính năng tiêu tài nguyên. Có thể hiện tới 2
     `JOptionPane` xác nhận.
   - `host.saveProfiles` rồi `host.saveAccounts`: hai lần ghi file properties đồng bộ trên EDT
     (`ManagerWindow.java:798-808`, `:850-861`). Sau mỗi lần ghi là `fireTableDataChanged` và `refresh()`.
   - Với `apply`: gom id tài khoản đang trong game, rồi `host.applyMods(ids)` → `SlotController.applyMods`
     (`ManagerWindow.java:818-820`, `ModGroupsPanel.java:386-393`).
3. **`SlotController.applyMods`** (`SlotController.java:204-215`) đẩy một tác vụ vào **cùng executor một luồng với
   `poll`** (`worker.execute`). Tác vụ phải chờ lượt poll đang chạy xong, kể cả khi lượt đó đang kẹt ở `invokeAndWait`.
   Với mỗi tài khoản trong game, tác vụ gọi lần lượt `sendMods`, `sendTravel`, `goToGoal`, rồi `publish()`.
4. **`sendMods`** (`SlotController.java:860-886`):
   - `modValues.apply(id)` đọc map giá trị của nhóm (`ManagerWindow.modValuesFor`);
   - `ModCatalog.applyArgs` dựng danh sách `key, value, ...`;
   - `GameLink.post(loader, ["mod", k1, v1, ...])` bằng reflection, chỉ thêm vào `Vector` (`ManagerHook.java:99-104`).
   - Không tuần tự hoá gì: mảng `String[]` được truyền nguyên.
   - Không gom lô giữa các slot, cũng không có `sleep`.
5. **Trong game:** ở tick kế tiếp, `runCommand` gặp `"mod"`. Nếu đang trong game, mỗi cặp được áp bằng
   `ModControl.set(k, v)` (`ManagerHook.java:551-575`). Một số setter ghi RMS ngay trên luồng game, mỗi khoá một file
   (`hook/control/ModFlags.java:59`, `:92`, `:100`, `:103`, `:108`, `:111`, `:116-117`). Kết quả gộp vào `modResult`,
   `seq++`, và snapshot kế được dựng ngay.
6. **Xác nhận:** lượt `poll` kế tiếp thấy `seq` tăng, `updateMods` gọi `ModStatus.compute(desired, slot.mod, modResult,
   ...)` (`SlotController.java:887-906`). Chip "Mod" trong bảng tài khoản đổi màu ở `refresh()` kế tiếp
   (`ManagerWindow.java:995-997`).

Độ trễ xấu nhất từ lúc bấm tới lúc chip báo OK, suy từ code (chưa đo):

| Đoạn | Thời gian |
|---|---|
| Chờ lượt poll đang chạy | ≤ 1 s |
| Chờ tick game kế tiếp | 1 khung hình, khoảng 40-100 ms tuỳ tốc game |
| Snapshot | dựng ngay sau lệnh (`lastSnapshotAt = 0`) |
| Lượt poll kế tiếp | ≤ 1 s |
| Tổng | khoảng 1-2,5 s, cộng thời gian ghi file trên EDT trước đó |

## B3. Việc nặng trên EDT và các timer

### Việc nặng hoặc chặn trên EDT

| Ở đâu | Việc | Mức |
|---|---|---|
| `ModGroupsPanel.setDirty` → `ManagerStore.saveDraft` (`ModGroupsPanel.java:396-399`) | ghi file nháp mỗi lần chỉnh | trung bình, xảy ra rất nhiều |
| `ModGroupsPanel.save` → `saveProfiles` + `saveAccounts` (`ModGroupsPanel.java:382`) | 2 lần ghi file | thấp |
| `FeatureCards.rebuild` (`FeatureCards.java:94-113`) | `removeAll` rồi dựng lại mọi thẻ; chạy khi đổi danh mục, gõ ô tìm (mỗi ký tự, `ModGroupsPanel.java:161-163`), bật/tắt công tắc, chọn item, và **mỗi lô icon tải xong** (`FeatureCards.java:67-75`) | cao: tốn nhiều nhất khi xem "Tất cả" |
| `ManagerWindow.refresh` mỗi giây (`ManagerWindow.java:874-909`) | 3 lần `fire*` toàn bảng, kể cả khi không đổi | thấp mỗi lần, tăng theo số tài khoản |
| `ItemIcons.get` (`store/ItemIcons.java:51-60`) | `ImageIO.read` từ đĩa trong hàm `synchronized`, gọi từ cell renderer (`ui/ItemPickerDialog.java:207`) | cao khi lần đầu mở danh sách 1 700 item; tranh khoá với luồng poll (`ItemIcons.put`) |
| `SettingsDialog` → `ItemIcons.importFolder` (`ui/SettingsDialog.java:82`, `ItemIcons.java:101-111`) | chép tới 16 063 file trên EDT | rất cao, đơ cửa sổ hàng giây tới hàng chục giây |
| `ManagerWindow` → `Backup.export` (`ManagerWindow.java:560`) | đọc mọi file cấu hình rồi dựng JSON | thấp-trung bình |
| `QuickViewDialog.refresh`, Swing `Timer` 1 000 ms (`ui/QuickViewDialog.java:165`, `:198-245`) | mỗi 5 s đọc lại **toàn bộ** `picks.csv` (`PickHistory.read`), file chỉ lớn dần; mỗi giây `split` túi khi túi đổi | tăng theo độ dài lịch sử nhặt |
| `JvmGuide.show` (`ui/JvmGuide.java:23`) | `System.gc()` trên EDT, dừng mọi slot | thỉnh thoảng |
| `SwingDisplayComponent.paintComponent` (`src/taipt-emulator/java/org/microemu/app/ui/swing/SwingDisplayComponent.java:50-68`) | vẽ ảnh game có co giãn trong `synchronized (displayImage)`. Luồng game giữ cùng khoá này suốt lúc vẽ cả khung hình (`:257-279`), nên **EDT có thể chờ trọn thời gian vẽ một khung của từng slot đang hiện** | cao khi nhiều slot hiện dạng lưới |

### Timer và luồng định kỳ

| Timer / luồng | Chu kỳ | Ở đâu |
|---|---|---|
| `manager-poll` | 1 s + thời gian poll (fixed delay) | `SlotController.java:192` |
| `ManagerHook` dựng snapshot (luồng game, mỗi slot) | 400 ms | `ManagerHook.java:52` |
| Slot ẩn: chỉ vẽ khi cần | 1 000 ms khi rảnh, 100 ms khi đang Tàn sát hoặc săn sự kiện, 0 khi đang ra chiêu | `ManagerHook.java:343-358` |
| `QuickViewDialog` (Swing Timer) | 1 000 ms; đọc `picks.csv` mỗi 5 000 ms | `QuickViewDialog.java:165`, `:227` |
| `LoginOrchestrator.await` | `sleep(300)` | `slot/LoginOrchestrator.java:37`, `:88` |
| Đăng nhập tất cả: giãn cách | `loginGapSec` = 10 s (mặc định) | `Settings.java:7`, `LoginOrchestrator.java:55` |
| Emulator `autoSleepTimer` (Swing Timer) | 1 000 ms, vào chế độ ngủ sau 300 s không thao tác | `src/taipt-emulator/java/org/microemu/app/Main.java:1143-1151` |
| Emulator `MemoryMonitorThread` | 1 000 ms. Nếu bật auto clean: `System.gc()` 2 lần + `runFinalization` khi vượt 150 MB hoặc mỗi 60 s. Mặc định tắt; nếu bật thì với nhiều slot sẽ full GC liên tục | `src/taipt-emulator/java/org/microemu/app/util/MemoryManager.java:12-14`, `:56-72`, `:176-190` |
| `icon-harvest` | chạy một lần lúc khởi động: duyệt sâu 6 cấp thư mục emulator, cắt ảnh gộp Big0-3 | `store/IconHarvest.java:36-50` |

## B4. Chi phí khởi động mỗi slot (suy từ code)

- `EmulatorSlotPanel.loadGame` chạy trên một luồng mới (`EmulatorSlotPanel.java:884-985`):
  1. mở jar, đọc manifest;
  2. tạo `MIDletClassLoader` mới;
  3. tạo `FileRecordStoreManager`;
  4. `DeviceImpl.create` với `org/microemu/device/resizable/device.xml`, phân tích lại cho mỗi slot (`:940-942`);
  5. nạp lớp MIDlet và `startApp`.
- Mọi class game (220 class trong `game.jar` 1,7 MB) được nạp lại và instrument riêng cho từng slot, tốn CPU (ASM) và
  metaspace.
- Phía manager (`SlotController`, DESIGN.md mục 3.4):
  1. xoá dữ liệu đăng nhập cũ;
  2. gán proxy;
  3. `loadGame`;
  4. chờ `SERVER_LIST` (tối đa 60 s, `SlotController.java:59`);
  5. lần đầu: lệnh `download` tải dữ liệu game;
  6. lệnh `login`: chọn server, chờ trao khoá, giữ kết nối ổn định `CONNECTED_MS = 1000` ms (`ManagerHook.java:54`),
     bấm "Chơi TK".
- Mặc định: `dialMs = 1500`, `keyWaitMs = 3000`, tối đa 2 slot quay số cùng lúc (`SlotController.java:178-180`,
  `Settings.java:7`).
- Đăng nhập tất cả giãn cách 10 s mỗi tài khoản: 10 tài khoản mất ít nhất khoảng 100 s chỉ vì giãn cách.
- Chưa đo được thời gian `loadGame → RUNNING → SERVER_LIST` mà không kết nối server. Lý do: client gốc tự quay số tới
  server ngay ở màn chọn server, nên lần chạy offline không nạp game vào slot.

## B5. Bộ nhớ mỗi slot (gợi ý, chưa đo)

- Mỗi slot có một bản riêng của:
  - toàn bộ class game và static: `Rms`, `Char`, `GameScr`, `Panel`... (classloader riêng, DESIGN.md mục 2);
  - `J2SEMutableImage` màn hình (`SwingDisplayComponent.java:256-259`);
  - cache ảnh `SmallImage` của game;
  - bảng template item / map / quái server gửi về;
  - RMS cache.
- Manager giữ cho mỗi slot:
  - `SlotInfo` mới mỗi giây, dữ liệu cũ bị thu gom;
  - snapshot `HashMap` khoảng 200 khoá;
  - các chuỗi lớn dùng chung tham chiếu: `items` khoảng 60 KB, `maps`.
- Các chuỗi dựng lại mỗi 400 ms (`picks` tối đa khoảng 4 KB, `bag`, `icons`, `players`) tạo rác đều đặn.
- `JvmGuide` ước lượng bộ nhớ mỗi slot bằng heap sau GC chia cho số slot, có tính cả manager (`JvmGuide.java:22-39`).
  Chưa có số đo nào được ghi trong `docs/`.
- Cách đo đề xuất, chạy với 0, 1, 2 và 4 slot:
  - `jcmd <pid> GC.heap_info` sau `GC.run`;
  - `jcmd <pid> VM.metaspace`;
  - `jcmd <pid> VM.classloader_stats`: số class và byte theo từng `MIDletClassLoader`;
  - RSS của tiến trình.

## B6. Số đo offline (đã chạy, 2026-11-02)

Cách chạy (script nháp đã xoá sau khi lấy số):

```
java -Duser.home=<thư mục tạm> \
  -XX:StartFlightRecording=duration=60s,settings=profile -Xlog:gc:file=gc.log \
  -jar build/libs/manager.jar build/libs/game.jar
```

- Thư mục home tạm, không có tài khoản, không đăng nhập, không nạp game vào slot nào.
- Chạy 60 s rồi `jcmd GC.run`, `GC.heap_info`, `VM.metaspace`.
- Thư mục home tạm đã xoá sau khi chạy.
- Máy: macOS 15 (Darwin 24.0.0), Corretto 21.0.8.

| Chỉ số | Giá trị | Ghi chú |
|---|---|---|
| Từ lúc chạy `java` tới dòng log đầu của manager ("Mở Control Manager") | **3,18 s** | gồm khởi động JVM, emulator `Main.main`, FlatLaf, dựng `ManagerWindow` |
| Mẫu JFR của EDT (20 ms một mẫu) | 9 mẫu, tất cả trong khoảng 0,1-6,5 s đầu (vẽ Marlin, `FlatTabbedPaneUI`, `Formatter`); sau đó không còn mẫu nào trong 54 s | lúc rảnh với 0 slot, EDT gần như không làm gì |
| CPU của JVM lúc rảnh (trung bình 54 mẫu `jdk.CPULoad` sau giây thứ 4) | **0,13 % user + 0,10 % system** | `refresh()` 1 Hz với 0 tài khoản và 1 slot trống không đáng kể |
| Mẫu JFR của `manager-poll` | 0 mẫu đang chạy; 1 lần chờ | poll với 0 slot rất rẻ |
| Heap đang dùng ở giây thứ 10 | 15,1 MB / 56 MB đã cấp | G1 |
| Heap sau full GC ở giây thứ 58 | **10,1 MB** (full GC mất 62,6 ms) | mức sàn của manager + emulator |
| Metaspace | 21,6 MB (class space 2,5 MB) | chưa có class game nào |
| RSS tiến trình | 123 MB → 151 MB | AppKit / Java2D chiếm phần lớn |
| Lỗi khởi động | `UnsupportedOperationException: The Security Manager is deprecated` ở `org.microemu.app.Main.main(Main.java:937)` | vô hại trên Java 21 nhưng in lỗi ra stdout mỗi lần chạy |

Kết luận: **chi phí cố định của manager khi rảnh rất nhỏ**. Chi phí thật nằm ở phần nhân theo số slot, và lần chạy này
không đo phần đó:

- `buildSnapshot` 2,5 lần/s mỗi slot;
- chép snapshot và phân tích `SlotInfo` mỗi giây mỗi slot;
- EDT vẽ ảnh của từng slot, có tranh khoá với luồng game;
- `refresh()` dựng lại các bảng;
- metaspace và heap cho mỗi slot.

Muốn đo phần đó cần nạp game vào slot. Việc này kéo theo kết nối tới server, nên phải làm trong một phiên có cho phép
dùng tài khoản test (không làm trong khảo sát này).

## B7. Điểm đo đề xuất (baseline bằng `System.nanoTime`)

Ghi ra stdout theo dạng `[perf] <tên> <µs>`, gộp trung bình và p95 mỗi 10 s để không làm ngập log.

| # | Vị trí | Đo gì |
|---|---|---|
| 1 | `ManagerHook.tick`, quanh `buildSnapshot()` (`ManagerHook.java:275-282`) | µs mỗi lần dựng, số khoá và tổng số ký tự của snapshot |
| 2 | `ManagerHook.tick`, cả hàm (`:169-283`) | µs mỗi tick trên luồng game: phần hook ăn vào khung hình |
| 3 | `SlotController.poll` (`SlotController.java:529-590`) | tổng µs; riêng phần `invokeAndWait` (`:531-536`, cho thấy EDT trễ bao lâu); riêng `GameLink.snapshot` + `new SlotInfo` cho mỗi slot; riêng `publish` |
| 4 | `SlotController.applyMods` (`:204-215`) | thời gian chờ trong hàng executor (đóng dấu lúc `execute` và lúc bắt đầu chạy) |
| 5 | `ManagerHook.runCommand("mod")` (`:551-575`) | µs áp toàn bộ cặp khoá, kể cả ghi RMS |
| 6 | Từ lúc bấm "Lưu và áp dụng" tới lúc `ModStatus` thành OK | độ trễ đầu-cuối mà người dùng thấy |
| 7 | `ManagerWindow.refresh` (`ManagerWindow.java:874-909`) | µs trên EDT mỗi giây, theo số tài khoản |
| 8 | `FeatureCards.rebuild` (`FeatureCards.java:94-113`) | µs và số thẻ, tách theo lý do gọi (lọc, công tắc, icon) |
| 9 | `ModGroupsPanel.setDirty` / `save` (`ModGroupsPanel.java:342-406`) | µs ghi file trên EDT |
| 10 | `EmulatorSlotPanel.loadGame` (`EmulatorSlotPanel.java:888-985`) | từ đầu tới `RUNNING`; riêng `DeviceImpl.create` và `loadClass(MIDlet)` |
| 11 | `SwingDisplayComponent.paintComponent` (`SwingDisplayComponent.java:50-68`) | thời gian chờ khoá `displayImage` trên EDT |
| 12 | Theo dõi EDT nói chung | một `EventQueue` bọc ngoài, ghi mọi sự kiện chạy quá 50 ms kèm stack |

Bổ sung bằng JFR, không cần sửa code:

```
-XX:StartFlightRecording=settings=profile
jfr print --events jdk.ExecutionSample <file> | grep -A8 'AWT-EventQueue-0\|manager-poll\|Thread-'
```

Chạy với 1, 4 và 10 slot.

## B8. Cấu trúc giao diện hiện tại

- **Menu emulator:** `Launcher` thêm menu "Control Manager" → "Mở Control Manager" vào thanh menu của cửa sổ emulator
  (`Launcher.java:62-71`). Đóng cửa sổ manager chỉ ẩn nó (`HIDE_ON_CLOSE`, `ManagerWindow.java:103`).
- **`ManagerWindow`** (1 173 dòng):
  - banner (`ui/Banner.java`) và dòng tiêu đề số liệu (`header`, `ManagerWindow.java:893-894`);
  - `JTabbedPane` kiểu underlined có 2 tab (`ManagerWindow.java:310-314`).
- **Tab "Tài khoản"** (`ManagerWindow.java:131-309`):
  - Thanh công cụ: Thêm, Sửa, Xoá | Đăng nhập, Thoát, Thoát đã chọn | Đăng nhập tất cả (nút chính), Dừng hàng đợi |
    Gán nhóm…, Áp dụng mod, Đi tới map…, Thao tác ▾, Xem nhanh | menu dữ liệu (xuất/nhập), Cài đặt, nút sáng/tối.
  - Ô tìm trên bảng; bảng tài khoản 10 cột: ✓, Tên gợi nhớ, Tài khoản, Server, Slot, Proxy, Nhóm mod, Trạng thái, Mod,
    Chi tiết (`ManagerWindow.java:1015-1016`).
  - Bên phải là split dọc: bảng slot 3 cột (`:1116-1117`) và `LogTabs` (tab "Tất cả" + một tab mỗi tài khoản,
    `ui/LogTabs.java`). Thanh tiến trình đăng nhập tất cả.
- **Tab "Nhóm mod"** (`ui/ModGroupsPanel.java`, 471 dòng):
  - Bên trái: danh sách nhóm (kèm số tài khoản) và bảng thành viên.
  - Giữa: hàng chip 13 danh mục, ô tìm, ô "chỉ tính năng đang quản lý", và `FeatureCards` (806 dòng). Mỗi thẻ một dòng:
    mũi tên, Quản lý, tên, nhãn, Bật; mở ra thì thấy tuỳ chọn.
  - Dưới: "Lưu" và "Lưu và áp dụng" (nút chính), nhãn ● khi có thay đổi chưa lưu, dòng gợi ý ở đáy
    (`ModGroupsPanel.java:198-229`).
- **Hộp thoại:** `AccountDialog` (thêm/sửa tài khoản), `SettingsDialog` (cài đặt chung, "Heap và JVM…", "Nhập thư mục
  icon…"), `QuickViewDialog` (sư phụ / đệ / hành trang / lịch sử nhặt / săn sự kiện), `ItemPickerDialog`,
  `ItemUseDialog`, `MapPickerDialog`, `JvmGuide`, cùng các `JOptionPane` xác nhận.
- **Theme:** FlatLaf 3.5.4 sáng/tối, token màu và khoảng cách trong `ui/Theme.java`, icon vẽ tay trong `ui/Icons.java`
  (425 dòng). Xem ui-redesign.md mục 4.

## B9. Điểm đau UX (từ code và tài liệu, ngoài những gì ui-redesign.md lượt 1 đã sửa)

1. **Phản hồi sau "Lưu và áp dụng" mơ hồ.** Không có trạng thái "đang gửi / đã gửi n/m slot". Người dùng chỉ thấy chip
   "Mod" đổi màu sau 1-2,5 s. Slot không ở trong game thì bị bỏ qua mà không báo gì (`SlotController.java:207-212`):
   mod chỉ áp khi tài khoản vào game.
2. **Thay đổi chưa lưu bị kẹt.** `reload()` không làm gì khi đang có thay đổi chưa lưu (`ModGroupsPanel.java:254-257`).
   Nhập cấu hình hoặc đổi tài khoản trong lúc đó thì giao diện không cập nhật, và không có thông báo.
3. **Ô tìm gây giật.** Mỗi ký tự trong ô tìm của tab Nhóm mod dựng lại toàn bộ thẻ (`ModGroupsPanel.java:161-163` →
   `FeatureCards.filter`). Mỗi lô icon tải xong cũng dựng lại toàn bộ thẻ và có thể làm mất focus hoặc vị trí cuộn.
4. **Bảng nháy và mất chọn.** Bảng slot và bảng thành viên dùng `fireTableDataChanged` mỗi giây
   (`ManagerWindow.java:908`, `ModGroupsPanel.java:273`), nên hàng đang chọn hoặc đang sửa có thể bị bỏ chọn.
5. **Nhiều xác nhận chặn.** "Lưu" có thể hiện liền 2 `JOptionPane` (tiêu tài nguyên, ngoài cơ chế), đổi nhóm khi có thay
   đổi chưa lưu hiện thêm 1 (`ModGroupsPanel.java:357-368`, `:286-293`). Không có cách xác nhận một lần cho cả phiên.
6. **Thao tác dài làm đơ cửa sổ.** Nhập thư mục icon chép 16 063 file trên EDT, không có thanh tiến trình
   (`SettingsDialog.java:82`). "Heap và JVM…" gọi `System.gc()` trên EDT.
7. **Thanh công cụ tab Tài khoản vẫn dài.** Khoảng 15 nút; nhiều việc theo từng tài khoản (Xem nhanh, Đi tới map, Gán
   nhóm) chưa có menu chuột phải hay hành động ngay trên dòng.
8. **Nhật ký và trạng thái tách rời.** Lỗi mod hiện ở log tab và trong chip "Mod". Chi tiết lỗi (`ModStatus.details`)
   chỉ nằm trong log, không có tooltip trên chip.
9. **Không có màn tổng quan dạng "bot fleet".** Mục 2 của ui-redesign.md đề xuất lưới trạng thái theo kiểu RPA dashboard
   (chạy / rảnh / lỗi, cảnh báo). Hiện vẫn là bảng 10 cột cộng bảng slot 3 cột. Số liệu Tàn sát (`farm.*`, `stat.*`) chỉ
   xem được qua "Chi tiết" hoặc Xem nhanh.
10. **Cửa sổ emulator và manager là hai khung riêng.** Muốn thấy game phải chuyển cửa sổ. Captcha tự chuyển slot hiện
    hành (`SlotController.java:917-921`) nhưng không đưa cửa sổ emulator lên trước.
11. **Còn việc của ui-redesign.md lượt 1 chưa xong:** chưa có ảnh chụp trước/sau trong `docs/`; chưa có empty state cho
    hộp thoại Xem nhanh khi tài khoản không ở trong game (hiện ghi "Chưa có dữ liệu", `QuickViewDialog.java:185`).

## B10. Đề xuất ưu tiên (để thiết kế lại cân nhắc, chưa làm)

1. Đưa mọi I/O ra khỏi EDT:
   - ghi nháp có debounce 500 ms trên một luồng ghi riêng;
   - lưu nhóm / tài khoản không chặn EDT;
   - `importFolder` và `Backup.export` chạy bằng `SwingWorker` có tiến trình;
   - `ItemIcons.get` trả placeholder rồi giải mã PNG trên luồng nền.
2. Bỏ `invokeAndWait` trong `poll`: đọc danh sách slot từ một bản chụp do EDT cập nhật khi slot đổi trạng thái (listener
   của `EmulatorSlotPanel.setState`). Cho `applyMods` một executor riêng, hoặc ưu tiên nó trước poll.
3. Chỉ `fire` khi có thay đổi: so `SlotInfo.summary()` hoặc trạng thái phiên với lần trước, rồi `fireTableRowsUpdated`
   đúng các hàng đổi; giữ lựa chọn hàng.
4. `FeatureCards`: debounce ô tìm 150 ms. Lọc bằng `setVisible` trên các thẻ đã dựng sẵn thay vì `removeAll`. Lô icon
   chỉ `repaint` nhãn icon.
5. Snapshot: đặt nhịp dựng bằng nhịp poll (1 s), hoặc chỉ dựng khi manager vừa đọc (cờ `consumed`). Tách phần chậm đổi
   (`items`, `maps`, `skillset`, `mobtypes`, `mod.*`) thành snapshot "tĩnh" chỉ gửi khi đổi phiên bản.
6. Khoá vẽ màn hình emulator: vẽ game vào ảnh sau (back buffer) rồi đổi tham chiếu, để EDT không phải chờ luồng game
   vẽ xong.
