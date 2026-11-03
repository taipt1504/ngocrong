# Client game: thiết kế lại giao diện, UX và kiến trúc phía client (2026-11-02)

Trạng thái (2026-11-03): **giai đoạn 0–3 đã làm, giai đoạn 4 làm một phần**, ghi ở mục 7. Phần thiết kế bên
dưới giữ nguyên như lúc viết. Repo tại commit `916e4bc`. Dòng code được dẫn
theo dạng `đường/dẫn:dòng`, đã đối chiếu lại trên bản đang có ở `916e4bc`. Đường dẫn tính từ
`src/dragonboy252/java/nro/`, trừ khi ghi rõ gốc khác.

Đầu vào đã đọc, không làm lại:

- [`../control-manager/research/ui-manager-survey.md`](../control-manager/research/ui-manager-survey.md) Phần A (bản đồ
  giao diện client) và Phần B (hiệu năng manager, số đo offline).
- Nguyên tắc mod: `CLAUDE.md` và [`../control-manager/MODS.md`](../control-manager/MODS.md) mục 0.
- Cơ sở tri thức server: [`../research/README.md`](../research/README.md) mục "Cơ sở tri thức server".
- Quy tắc UX chung của skill `ui-ux-pro-max` (độ tương phản, vùng chạm, thứ bậc thông tin, phản hồi, chuyển động), áp
  sang đồ hoạ J2ME (`mGraphics` trên MicroEmulator) và Swing (cửa sổ emulator).

Thiết kế Control Manager là một tài liệu riêng. Ở đây chỉ định nghĩa giao diện giữa emulator và manager (mục 3.5).

## 1. Mục tiêu và ràng buộc

### 1.1. Mục tiêu

1. **Đọc được.** Chữ và thanh chỉ số phải nét ở mọi cỡ khung slot, từ ô nhỏ trong lưới tới một slot toàn màn hình.
   Hiện ảnh bị phóng nearest-neighbor và glyph chỉ cao 11-14 px.
2. **Dùng được chỗ trống.** Panel và HUD bố trí theo kích thước màn hình thật, không theo khuôn 176 px của điện thoại.
3. **Bớt thao tác.** Rút các luồng hay dùng (đổi khu, dùng vật phẩm, menu NPC). Bỏ chờ cố định thuần hiển thị. Thêm
   phím tắt cho chơi bằng bàn phím và chuột trên desktop.
4. **Thấy đúng thông tin cần.** HUD có HP/KI/% kinh nghiệm kèm số, thời gian buff, hồi chiêu, mục tiêu, bản đồ nhỏ và
   thông báo boss / đồ rơi. Mọi thứ lấy từ dữ liệu client đã nhận.
5. **Rẻ khi chạy nhiều slot.** Mọi thay đổi có ngân sách CPU và bộ nhớ cho từng slot (mục 3.1.5).
6. **Build lại được.** Code decompile vẫn tái tạo được bằng `tools/decompile`. Phần sửa phải nhỏ và có kiểm tra tự
   động (mục 4.6).

### 1.2. Ràng buộc bắt buộc

| # | Ràng buộc | Nguồn |
|---|---|---|
| R1 | Không đổi giao thức. Một thao tác của người chơi phải gửi **đúng chuỗi gói** mà client gốc gửi cho cùng thao tác đó, cùng thứ tự. Chỉ được đổi thời điểm khi khoảng chờ là thuần hiển thị phía client. | `docs/research/README.md`, mục "Cơ sở tri thức server"; MODS.md 0.1 |
| R2 | HUD không thêm request nào. Không dùng polling `openUIZone` / `petInfo` để lấp chỗ trống trên HUD. Kiểu polling đó từng chiếm 56 % số gói client gửi. | `docs/research/README.md`, "Những điều quan trọng nhất" 2 |
| R3 | `mGraphics.zoomLevel`, `GameCanvas.w`, `GameCanvas.h` đi lên server trong `CLIENT_INFO`. Không đổi chúng giữa phiên. Mọi phóng to là việc của emulator. | `net/Service.java:628-632`, `net/Controller.java:326-330` |
| R4 | Không có menu mod trong game. Tuỳ chọn trong game là key trong `ModCatalog` cộng hook `ModControl`; tuỳ chọn của emulator do manager giữ và gửi qua `SlotView` (mục 3.5.3). Cả hai chỉ chỉnh từ Control Manager. | CLAUDE.md nguyên tắc 6; MODS.md 0.6 |
| R5 | Chiến lược tối ưu (bỏ chờ, rút luồng) là hành vi mặc định, không thành setting. Chỉ những gì người chơi thật sự chọn mới thành setting. | CLAUDE.md nguyên tắc 2 |
| R6 | Code hook và code game build ở class version 49: không lambda, dùng `Vector` / `Hashtable`. Code game chỉ thấy API MIDP 2.0 / CLDC 1.1. | `src/dragonboy252/build.gradle:24-38` |
| R7 | Logic gắn với frame. `gameSpeedDelay` vừa là nhịp vẽ vừa là nhịp game, giữ `tg` ≤ 60. | `TCanvas.java:17-42`; `ModCatalog.java:113` |
| R8 | Một số logic chạy trong `paint`: gói đánh cuối animation, xoá quái captcha, hẹn giờ đóng băng TDHS. Không được bỏ qua, đổi thứ tự hay cắt `Char.paintCharWithSkill` và phần vẽ thanh skill. | `src/dragonboy252/manager/nro/ManagerHook.java:338-358` |
| R9 | Manager, emulator và mọi slot chạy chung một JVM. Mỗi slot có `MIDletClassLoader` riêng, nên static của game nhân theo số slot. Class emulator thì dùng chung. | survey B0, B5 |
| R10 | Asset đến từ jar (`resources/x1/`) và cache RMS do server gửi. Không tự vẽ lại sprite của game. | survey A6 |

### 1.3. Ngoài phạm vi

- Mọi thay đổi giao thức: gói mới, field mới, đổi thứ tự gói, gửi thêm gói "cho tiện".
- Menu mod, nút mod, lệnh chat mod trong game. Overlay mod chỉ đọc, không nhận chạm (mục 3.6).
- Đổi `zoomLevel` lên 2 để lấy asset x2 từ server (mục 3.1.2 giải thích lý do; ghi ở Câu hỏi mở).
- Thiết kế lại Control Manager. Chỉ định nghĩa giao diện emulator ↔ manager.
- Vẽ lại art của game (sprite, nền, icon item).

## 2. Đánh giá hiện trạng

Xếp theo mức ảnh hưởng tới người chơi, nhân với số lần gặp. "Phần" chỉ mục thiết kế xử lý.

| # | Điểm đau | Bằng chứng | Mức | Phần |
|---|---|---|---|---|
| P1 | **Chữ vỡ hạt và nhỏ.** Font bitmap chỉ có glyph 11 px và 14 px, không có cỡ lớn thật. Ảnh slot được phóng nearest-neighbor tới cỡ khung. | `gfx/mFont.java:13-52`; `src/taipt-emulator/java/org/microemu/app/ui/swing/SwingDisplayComponent.java:63-64` | cao | 3.1 |
| P2 | **Độ phân giải khoá lúc khởi động.** `w`, `h` chỉ đọc trong constructor `GameCanvas`; `sizeChanged` để trống. Khung slot lúc nạp MIDlet quyết định độ phân giải. | `GameCanvas.java:1054-1062`; survey A8 (`EmulatorSlotPanel.java:939-951`) | cao | 3.1 |
| P3 | **Bố cục 176 px.** `WIDTH_PANEL` bị ép về 176. Nút đóng nằm ở toạ độ cứng `x=156, y=3`. Header 80 px. Lưới túi chỉ 4 cột. | `GameCanvas.java:1131-1134`; `ui/Panel.java:750-751`, `:2357-2363` | cao | 3.3 |
| P4 | **Đổi khu 4 chạm.** Gói `requestChangeZone` chỉ được gửi **sau khi panel trượt đóng xong**. | `ui/Panel.java:1025-1027`, `:5236-5246`, `:5711-5716` | cao | 3.3.2 |
| P5 | **Dùng vật phẩm 4 chạm**, cộng 10 frame chờ menu. | `ui/Panel.java:2635-2660`; `ui/Menu.java:427` | cao | 3.3.2 |
| P6 | **Chờ cố định thuần hiển thị:** menu 400 ms, ChatPopup 400 ms, panel khoá đóng 800 ms, panel trượt 240-320 ms. | `ui/Menu.java:427`; `ui/ChatPopup.java:150`; `ui/Panel.java:760`, `:5222-5231` | trung bình | 3.3.3 |
| P7 | **Bộ đếm FPS ở (0,0)** đè khung nhân vật và vùng chạm menu (0,0,60,50). Nó luôn được vẽ. | `GameCanvas.java:2280-2288` | trung bình | 3.2, 3.6 |
| P8 | **Overlay mod không nền, 11 px, toạ độ cứng** ở cột trái từ y=80. Mỗi frame dựng chuỗi mới bằng phép nối. | `mod/ModInfoOverlay.java:104-170`; `screen/GameScr.java:1055-1058` | trung bình | 3.6 |
| P9 | **HUD toạ độ cứng, ít thông tin.** Khung 155 × 41 ở (0,0). Thanh HP rộng 66, MP rộng 59. Thanh kinh nghiệm chỉ cao 2 px. Không có minimap. HP/KI không có số. | `screen/GameScr.java:1518-1525`, `:5446-5494`, `:1059-1071` | trung bình | 3.2 |
| P10 | **Emulator tranh khoá vẽ.** EDT chờ khoá `displayImage` trong lúc luồng game vẽ cả khung. | `SwingDisplayComponent.java:57`, `:257-279` | trung bình (tăng theo số slot) | 3.5, 4.5 |
| P11 | **Luồng cũ của bản mod:** mỗi slot có thêm một `AutoThread` chạy 100 ms, đụng trạng thái game mà không đồng bộ. Còn nhánh chết `autoRevive`: không chỗ nào gán `true`. | `mod/TaiptMod.java:92-98`, `:189`; `mod/AutoThread.java:39-80` | trung bình (đúng đắn, CPU) | 4.4 |
| P12 | **Patch decompile đã lệch.** `game.patch` sửa lần cuối ở `a268b31`. Sửa tay sau đó, ví dụ `freezeMobs` ở `model/Mob.java:187`, không có trong `game.patch` lẫn `tools/manager/apply_hooks.py`. Mới quan sát bằng grep, chưa kiểm bằng regen. | `tools/decompile/patches/game.patch`; `tools/manager/apply_hooks.py` | cao (rủi ro mất code) | 4.6 |
| P13 | **Code chết của tuỳ chọn màn hình:** "Màn hình lớn/nhỏ" ghi `levelScreenKN` nhưng không chỗ nào đọc lại. | `ui/Panel.java:69-74`, `:5333-5341` | thấp | 4.4 |
| P14 | **Chuỗi tiếng Việt cứng** trong bộ lọc dialog, nhãn overlay và menu emulator. | `GameCanvas.java:2785-2790`; `mod/ModInfoOverlay.java:105`, `:118`; survey A11.8 | thấp | 3.4.2 |

Hai phát hiện mới so với survey, quan trọng cho thiết kế:

- **Zoom và độ phân giải là dữ liệu gửi đi.** `CLIENT_INFO` ghi `zoomLevel`, `w`, `h` (`net/Service.java:628-632`, bản
  trùng ở `net/Controller.java:326-330`).
- **Cache RMS tách theo zoom.** Các khoá có dạng `"x" + zoom + tên`, `zoom + "Small" + id`, `zoom + "bgItem" + id`
  (`net/Controller.java:3184`, `:3250`, `:1191`). Gói `SET_CLIENTTYPE` lưu `rmsLastZoomLevel` (`:2626`). Mọi slot hiện
  chạy zoom 1 (`TCanvas.java:91-99`), nên cache chỉ có bản x1.
  - Đổi zoom sẽ làm hai việc cùng lúc: client khai với server một cấu hình khác, và mọi slot phải tải lại toàn bộ dữ
    liệu ảnh.
  - Vì vậy **không có asset x2 nào trong cache để tận dụng**.

## 3. Thiết kế

### 3.1. Kết xuất và co giãn

#### 3.1.1. Quyết định: tách "render scale" khỏi `zoomLevel`

Có ba lớp kích thước:

| Lớp | Là gì | Ai giữ | Đổi khi nào |
|---|---|---|---|
| Độ phân giải logic `w × h` | toạ độ game dùng để layout và hit-test | `GameCanvas.w/h`, gửi trong `CLIENT_INFO` | chỉ khi nạp MIDlet (trước khi kết nối) |
| `zoomLevel` | hệ số asset của client gốc | `mGraphics.zoomLevel`, gửi trong `CLIENT_INFO` | **không bao giờ**, luôn là 1 |
| Render scale `s` | số pixel thật trên một pixel logic | emulator (`J2SEDisplayGraphics` và ảnh màn hình của slot) | mỗi lần resize khung slot, ngay lúc đó |

Cách làm:

- Ảnh màn hình của slot có kích thước `(w·s) × (h·s)`. `J2SEDisplayGraphics` gắn `Graphics2D.scale(s, s)` trước khi
  game vẽ. Game vẫn thấy `w × h` và vẫn vẽ bằng toạ độ logic.
  - Sprite và tile được Java2D phóng theo `s`, nội suy nearest-neighbor. Pixel art giữ cạnh sắc như hiện nay, nhưng
    phóng một lần ở đúng hệ số nguyên thay vì phóng lại ảnh đã ghép.
  - Chữ vẽ qua MIDP `Font` → `J2SEDisplayGraphics.drawString` (`src/taipt-emulator/java/org/microemu/device/j2se/J2SEDisplayGraphics.java:107-126`)
    được AWT dựng bằng font vector ở đúng `s`, nên nét ở mọi cỡ (mục 3.1.3).
- `s` là số nguyên: `s = max(1, floor(min(khungW / w, khungH / h)))`. Phần dư để viền (letterbox) bằng màu nền khung.
- Khung nhỏ hơn `w × h` (ô thu nhỏ trong lưới nhiều slot) dùng `s = 1`. `SwingDisplayComponent` co ảnh xuống bằng
  bilinear. Co nhỏ bằng nearest-neighbor làm mất nét chữ, còn bilinear chỉ làm mềm.
- Chế độ "mịn" tuỳ chọn (mặc định tắt) cho phép `s` lẻ với bilinear, cho người thích lấp kín khung. Đây là lựa chọn
  thẩm mỹ thật của người chơi, nên được làm setting (R5). Nó là setting của emulator: manager giữ giá trị và gửi bằng
  `SlotView.setDisplay` (mục 3.5.3), không qua `ModCatalog`.
- Bỏ menu "Scaled display x2/x3/x4" mở frame riêng (`Main.java:606-616`): render scale đã thay nó.

Vì sao không dùng zoom 2 của client gốc:

- Nó đổi `CLIENT_INFO` (R3).
- Nó bắt mỗi slot tải lại toàn bộ dữ liệu ảnh x2 từ server: thêm băng thông, thêm thời gian vào game, thêm dung lượng
  RMS.
- Font của game không đổi theo zoom (survey A5), nên chữ vẫn nhỏ.
- `TCanvas` đã ép zoom 1 ở cả bốn nhánh (`TCanvas.java:91-99`). Giữ nguyên.

#### 3.1.2. Độ phân giải logic cố định theo phiên

- Hiện khung slot lúc nạp MIDlet quyết định `w × h`. Kết quả là những cặp số lẻ, khác nhau giữa các slot, được gửi lên
  server, và layout khó đoán.
- Thiết kế: emulator chọn `w × h` từ một bộ preset trước khi nạp MIDlet:

| Preset | `w × h` | Dùng khi |
|---|---|---|
| Gọn | 320 × 240 | lưới nhiều slot, máy yếu |
| Chuẩn (mặc định) | 480 × 320 | một hoặc vài slot |
| Rộng | 640 × 360 | một slot lớn, nhiều panel |

- Chỉ chọn trong các cỡ màn hình điện thoại phổ biến. Không lấy kích thước khung tuỳ ý. Đây là một setting của người
  chơi, chỉnh từ manager.
  - Nó **không** là key `ModCatalog`: lệnh `mod` của hook chỉ được áp khi slot đã vào game (survey B1, B2), còn preset
    phải có trước khi nạp MIDlet.
  - Manager giữ preset theo tài khoản và gửi bằng `SlotView.setPreset` (mục 3.5.3) trước `loadGame`.
  - Đổi preset chỉ có hiệu lực ở lần nạp game kế tiếp. Manager đã có luồng đăng xuất và đăng nhập lại.
- Resize cửa sổ trong phiên chỉ đổi `s` (mục 3.1.1), không đổi `w × h`. Vì vậy `GameCanvas.sizeChanged` vẫn để trống.
- Client gốc rẽ nhánh layout theo `w` ở nhiều chỗ. Mỗi preset rơi vào một tổ hợp nhánh, và layout phải kiểm trên cả ba:

| Nhánh | Ngưỡng | Gọn (320) | Chuẩn (480) | Rộng (640) |
|---|---|---|---|---|
| Kiểu chạm (`GameCanvas.java:1063-1072`) | `isTouchControlSmallScreen` khi `w < 320` | màn lớn | màn lớn | màn lớn |
| Thanh skill (`GameScr.java:2701-2712`) | ô 30 px, căn giữa khi `w ≤ 320`; ô 40 px, bám trái khi lớn hơn | 30 px | 40 px | 40 px |
| GamePad (`ui/GamePad.java:179-190`) | nhỏ `w < 300`, vừa `300-380`, lớn `> 380` | vừa | lớn | lớn |

#### 3.1.3. Chữ: dịch vụ font `UiText`

Hai đường vẽ chữ, chọn theo `s`:

| Đường | Khi nào | Cách | Chi phí |
|---|---|---|---|
| Bitmap gốc | `s = 1`, hoặc màn trước khi vào game | `mFont` như hiện nay | như hiện nay |
| Vector qua MIDP `Font` | `s ≥ 2` | `Graphics.setFont(Font.getFont(face, style, size))` rồi `drawString`. Emulator ánh xạ sang font TrueType AWT. AWT dựng glyph ở `s` nhờ phép scale của Graphics2D. | glyph cache của Java2D dùng chung cho mọi slot (class emulator dùng chung, R9). Không có atlas riêng cho từng slot. |

- `UiText` có ba cỡ ngữ nghĩa: `SMALL` (nhãn phụ, số trên thanh), `BODY` (chữ panel, dòng menu), `TITLE` (tiêu đề panel,
  toast). Mỗi cỡ ánh xạ sang một cỡ MIDP (`SIZE_SMALL/MEDIUM/LARGE`). Emulator đặt cỡ point thật theo `device.xml`
  (survey A8: SansSerif 10/12/14).
  - Đề xuất nâng lên 11/13/16 và dùng một font có đủ dấu tiếng Việt.
  - Font được đóng gói trong `taipt-emulator`. Không dựa vào font hệ thống, để mọi máy giống nhau.
- Đổ bóng: vẽ hai lần (bóng lệch 1 px logic, rồi chữ), thay vì ba lần như `mFont.java:64-90`. Khi `lowGraphic` thì
  không vẽ bóng.
- Đo chữ: `UiText.width(str, size)` cache theo `(size, str)` trong một `Hashtable` giới hạn 256 mục cho mỗi slot. Hầu
  hết nhãn HUD lặp lại.
- Chỗ gọi: chỉ phần UI mới (HUD, panel đã làm lại, toast, overlay) dùng `UiText`. Hàng trăm lời gọi `mFont.*.drawString`
  cũ trong `Panel` / `GameScr` được chuyển dần, theo từng màn (mục 5). Không thay hàng loạt.
- **Phương án dự phòng: atlas TrueType sinh lúc khởi động.** Dùng nếu đo thấy `drawString` của AWT quá đắt khi nhiều slot
  cùng hiện.
  - Emulator dựng một lần, cho mỗi cặp (cỡ, `s`), một atlas glyph theo đúng định dạng của `mFont`: 224 glyph, mỗi glyph
    4 `short` `x, y, w, h`, cùng bộ ký tự (`mFont.java:12`, `:147-158`).
  - Atlas giao cho game dưới dạng `Image` dùng chung giữa các slot.
  - Game vẽ bằng `drawRegion` như font bitmap hiện tại.
  - Chỉ làm nếu benchmark ở giai đoạn 1 cho thấy cần (CLAUDE.md nguyên tắc 5).

#### 3.1.4. Bố cục độc lập độ phân giải: neo thay vì toạ độ cứng

Lớp `UiLayout` (mục 4.1) cung cấp:

- **Vùng an toàn**: các hình chữ nhật đã có chủ, đăng ký mỗi khi layout tính lại:
  - khung nhân vật;
  - nút menu (0,50);
  - thanh lệnh đáy (`cmdW=68`, `cmdH=26`, `mScreen.java:11-12`);
  - GamePad;
  - thanh skill (`ySkill = h-40`);
  - nút chạm 34-40 px (`GameScr.java:1637-1749`);
  - panel đang mở.
- **Neo**: một phần tử khai báo `(neo, lề, kích thước)`, ví dụ `TOP_RIGHT, 4, 4, 96×96` cho minimap. `UiLayout.place`
  trả về hình chữ nhật theo `w × h` hiện tại. Nó báo lỗi (trong log debug) nếu phần tử đè lên vùng an toàn có nhận chạm.
- **Thang khoảng cách** theo đơn vị logic: 2, 4, 8, 12, 16. Không dùng số lẻ rải rác.
- Layout tính lại khi đổi màn hoặc khi mở / đóng panel, **không tính mỗi frame**.

Áp vào panel:

- `WIDTH_PANEL = clamp(w / 3, 176, 260)`, thay cho 176 cố định (`GameCanvas.java:1131`).
- Nút đóng theo `W - 20` (`ui/Panel.java:750`).
- Header theo cỡ chữ `TITLE` cộng lề, không cố định 80.
- `invCols = max(4, wScroll / 40)` (`ui/Panel.java:2357-2363`).
- Panel bản đồ (type 4) có toạ độ cứng theo hành tinh (`ui/Panel.java:93-100`). Giữ ảnh gốc, chỉ căn giữa trong panel
  rộng hơn.

#### 3.1.5. Ngân sách hiệu năng cho mỗi slot

Một frame là 40 ms ở `tg = 60`. Ngân sách tính cho máy kiểu MacBook đời gần đây. Chỉ chốt sau khi có baseline của
giai đoạn 0.

| Hạng mục | Slot đang xem (`s = 2`) | Slot thu nhỏ (`s = 1`) | Slot ẩn |
|---|---|---|---|
| `GameCanvas.paint` (luồng game) | ≤ 8 ms p95 | ≤ 4 ms p95 | theo cổng `shouldPaint` (1 s rảnh, 100 ms khi farm, mỗi frame khi đang ra chiêu), không đổi |
| Phần UI mới (HUD, toast, overlay) trong `paint` | ≤ 1 ms p95 | ≤ 0,5 ms | 0 |
| Rác tạo ra mỗi frame bởi UI mới | 0 chuỗi mới khi giá trị không đổi | như trên | 0 |
| EDT vẽ ảnh slot lên khung | ≤ 2 ms p95, không chờ khoá | ≤ 1 ms | 0 |
| Bộ nhớ thêm mỗi slot | theo bảng dưới (chỉ một slot phóng to tại một lúc) | ảnh sau: + `w·h·4` (0,3-0,9 MB) | như slot thu nhỏ |

Bộ nhớ ảnh màn hình, tính cả ảnh sau của mục 4.5 (hai ảnh `(w·s) × (h·s) × 4` byte):

| Preset | `s = 1` | `s = 2` | `s = 3` |
|---|---|---|---|
| Gọn 320 × 240 | 0,6 MB | 2,5 MB | 5,5 MB |
| Chuẩn 480 × 320 | 1,2 MB | 4,9 MB | 11,1 MB |
| Rộng 640 × 360 | 1,8 MB | 7,4 MB | 16,6 MB |

Hệ quả cho thiết kế:

- **Chỉ một slot phóng to tại một lúc** có `s ≥ 2`. Mọi slot khác chạy `s = 1`.
- So với hiện nay, mỗi slot `s = 1` chỉ thêm một ảnh sau (0,3-0,9 MB tuỳ preset). Slot phóng to thêm tối đa 16,6 MB, và
  chỉ có một slot như vậy.
- `s` bị chặn ở 3. Slot rời chế độ phóng to thì giải phóng ảnh lớn ngay.
- HUD vẽ tĩnh vào ảnh đệm riêng (khung, nhãn), chỉ vẽ lại khi giá trị đổi. Mỗi frame chỉ `drawImage` ảnh đệm, rồi vẽ
  phần động (vòng hồi chiêu, thanh đang chạy).
- Slot ẩn: UI mới không vẽ gì ngoài những gì `paint` gốc vẫn phải vẽ (R8).

### 3.2. HUD

Nguyên tắc chung:

- HUD chỉ hiển thị. Mọi số liệu lấy từ trạng thái client đang có. Không gửi gói nào (R2).
- Giữ nguyên các vùng chạm gốc (nút đánh, HP, chat, mục tiêu, menu, skill). HUD mới không nhận chạm, trừ khi nó thay
  đúng vùng chạm gốc ở đúng chỗ (khung nhân vật vẫn là vùng chạm mở panel như hiện nay).
- Có key `hud` (Gốc / Mới), mặc định Gốc ở giai đoạn 2, Mới khi đã ổn. Đây là **công tắc triển khai**, không phải
  setting lâu dài: theo nguyên tắc 6 (tính năng cũ có bản thay thì xoá), key và đường vẽ HUD gốc bị bỏ ở giai đoạn 5 nếu
  không có lý do giữ. Nếu người dùng muốn giữ HUD gốc như một lựa chọn thật, ghi lại lý do (Câu hỏi mở 5).

#### 3.2.1. Thanh trên (thay `paintImageBar`)

```
+--------------------------------------------------------------------------------------------+
| [đầu] Lv 42  ████████████████░░░░  HP 1,2Tr/1,5Tr   [buff][buff][buff]          [minimap] |
|       45,32% ███████████░░░░░░░░░  KI 820K/1,1Tr     3:12  0:45  12:00          [ 96x64 ] |
|       ▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔ exp (dày 3 px, theo bề rộng khung)          K5 Map 12 |
+--------------------------------------------------------------------------------------------+
```

| Phần tử | Nguồn dữ liệu (đã có ở client) | Ghi chú |
|---|---|---|
| HP, KI kèm số | `Char.cHP / cHPFull`, `cMP / cMPFull`; dải trễ `dHP` / `dMP` như gốc (`GameScr.java:5446-5460`) | số rút gọn theo `NinjaUtil.getMoneys`; thanh dài theo bề rộng khung, không cố định 66/59 |
| % kinh nghiệm | trường % cấp mà thanh 2 px đang dùng (`GameScr.java:1059-1071`) | hiện 2 chữ số thập phân; thanh dày 3 px dưới khung |
| Buff | `Char.vItemTime` (`GameScr.java:1150-1223`) | **đã có ở client gốc**; chỉ dời vào thanh trên, icon 16 px kèm thời gian còn lại; nhấp nháy ở 10 s cuối |
| Đầu nhân vật, cấp | như khung gốc | |

#### 3.2.2. Thanh skill và vòng hồi chiêu

- Ô skill giữ vị trí và vùng chạm gốc (`GameScr.java:2701-2760`).
- Vòng hồi chiêu: cung tròn tô đè lên ô. Phần còn lại là `1 - (now - lastTimeUseThisSkill) / coolDown`, đọc từ
  `model/Skill.java:10-12`. Số giây còn lại hiện ở giữa khi ≥ 1 s.
- Khi không đủ KI: ô tối đi 50 %, theo cờ client gốc đang dùng (`paintCanNotUseSkill`).
- Đây chỉ là cách vẽ. Phần vẽ thanh skill gốc vẫn chạy và vẫn xoá cờ như cũ (R8).

#### 3.2.3. Minimap và thông tin khu

- Góc trên phải, 96 × 64 logic (co theo preset).
- Vẽ từ `TileMap` (ô đặc / rỗng, thu nhỏ một lần mỗi map, cache ảnh), waypoint, chấm quái (`GameScr.vMob`), chấm người
  (`vCharInMap`), boss (màu riêng), mình (trắng, viền).
- Dưới minimap: tên map, `[id]`, khu. Lấy từ `TileMap.mapName`, `mapID`, `zoneID`, những thứ overlay hiện vẫn hiện.
- Không hiện số người trong khu, vì số đó cần `openUIZone`. Chỉ khi người chơi tự mở danh sách khu thì mới có số liệu
  (R2).
- Đếm ngược "đổi khu được sau N s": tính từ lần cuối **chính client này** gửi `requestChangeZone`.
  - Mốc 10 s lấy từ KB (rule 6). Đó là số của server lậu; giá trị của server chính thức chưa biết, nên đếm ngược chỉ là
    ước lượng và hiện kèm dấu "~".
  - Chỉ để báo, không chặn hay tự gửi gì.

#### 3.2.4. Thông tin mục tiêu

Khi có `charFocus` / `mobFocus` / `npcFocus`, hiện một khung nhỏ dưới thanh trên, giữa màn:

```
            +-----------------------------------+
            | Khủng long  Lv 30   [boss]         |
            | ██████████████░░░░  62% 1,9Tr      |
            +-----------------------------------+
```

- Nguồn: HP do server phát realtime (`cHP`, `cHPShow`, `perCentMp` như nhánh "người khác" của `paintImageBar`) và tên
  template.
- Không thêm vùng chạm. Chạm vào nhân vật / quái để chọn mục tiêu vẫn như gốc.

#### 3.2.5. Toast thông báo

- Hàng toast ở giữa, dưới khung mục tiêu, tối đa 3 dòng, mỗi dòng 3 s, trượt vào 150 ms.
- Nguồn:
  - Thông báo boss từ chat server mà client đã nhận. Điều khiển bằng `view1` (enum, xem FEATURES.md).
  - Đồ rơi của mình: item map mới trong `GameScr.vItemMap`, lọc theo danh sách quan tâm mà manager gửi (`pickids`).
  - Cảnh báo cục bộ: HP thấp, mất kết nối.
- Không thay `Info` / `MsgDlg` gốc. Thông báo server vẫn đi qua đường gốc. Toast chỉ là bản tóm tắt, và chỉ cho các loại
  ở trên.

#### 3.2.6. Bộ đếm FPS

- Bỏ khỏi (0,0) (`GameCanvas.java:2280-2288`).
- Chỉ hiện khi manager bật chế độ chẩn đoán (key `uidebug`), ở góc dưới phải, trong vùng an toàn.
- Mặc định không vẽ, nên không tốn chi phí mỗi frame.

### 3.3. Panel và luồng thao tác

#### 3.3.1. Panel

| Panel | Hiện trạng | Thiết kế |
|---|---|---|
| Chính (type 0: Nhiệm vụ / Hành trang / Kỹ năng / Bang / Chức năng) | 176 px, tab rộng 34, "Đổi khu" ở hàng 5-6 (`gfx/SoundMn.java:93-149`) | rộng theo 3.1.4. Tab có nhãn đủ chữ. "Đổi khu" lên hàng đầu của "Chức năng". Thứ tự còn lại giữ nguyên. Chỉ đổi chỗ hiển thị, lệnh gốc giữ nguyên. |
| Hành trang | lưới 4 cột, ô 43 px | 5-6 cột theo bề rộng. Ô ≥ 40 logic. Số lượng góc dưới phải. Viền màu theo loại item (màu đã có ở client). Chi tiết item ở cột phải khi panel ≥ 240. |
| Shop (type 1) | danh sách dọc, phân trang bằng kéo quá mép (gửi `kigui`, `ui/Panel.java:5201-5216`) | lưới như hành trang. **Giữ nguyên cách sang trang bằng kéo**, vì mỗi lần sang trang là một gói `kigui`. Không nạp trước trang. |
| Kỹ năng | danh sách, gán phím 3-4 chạm (`GameScr.java:1578-1596`) | ô skill kéo-thả vào thanh skill. Thả là đúng lệnh gán phím gốc. Thanh skill ở cuối panel. |
| Danh sách khu (type 3) | danh sách dọc | lưới số khu, màu theo độ đầy (dữ liệu `openUIZone` mà server vừa trả). Khu hiện tại có viền. |
| Rương, nâng cấp, giao dịch, đệ tử | 176 px | chỉ hưởng bề rộng, chữ và nút đóng mới. Không đổi luồng. |

Chung:

- Vùng chạm ≥ 24 logic (ở `s = 2` là 48 px thật).
- Khoảng cách giữa các mục ≥ 4.
- Chọn có phản hồi ngay: viền sáng trong frame bấm, không chờ.

#### 3.3.2. Luồng rút gọn: cùng chuỗi gói, ít bước hơn

Quy tắc: chỉ bỏ **bước điều hướng** (mở panel, tìm tab, cuộn tìm dòng) và **chờ thuần hiển thị**. Mỗi gói mà người chơi
gốc gửi vẫn được gửi, cùng thứ tự. Không gửi gói nào thay người chơi khi họ chưa bấm.

| Luồng | Chuỗi gói client gốc | Chuỗi gói sau thiết kế | Thao tác gốc → mới | Chờ giữ lại |
|---|---|---|---|---|
| Đổi khu | `openUIZone` (khi bấm "Đổi khu", `ui/Panel.java:1025`) → người chơi chọn khu → `requestChangeZone(khu)` (sau khi panel trượt đóng, `:5236-5246`) | `openUIZone` → chọn khu → `requestChangeZone(khu)` gửi **ngay trong `doFireZone`**, panel trượt đóng song song | 4 chạm → 2 (phím tắt hoặc mục đầu "Chức năng", rồi chọn khu) | chờ server trả danh sách khu (`InfoDlg.showWait`); giới hạn khoảng 10 s/lần của server (số của server lậu, server chính thức chưa biết): client gốc không chặn, thiết kế cũng không chặn, chỉ hiện đếm ngược |
| Dùng vật phẩm | chọn ô → `doFireInventory` mở menu (`ui/Panel.java:2635-2660`) → chọn "Dùng" (chờ 10 frame, `ui/Menu.java:427`) → gói dùng item | như gốc: chọn ô → "Dùng" → gói dùng item | 4 chạm (cộng 400 ms) → 2 (nhấp đúp ô = chọn + "Dùng"; chuột phải = mở menu ngay) | vật phẩm cần xác nhận của server (popup Yes/No) vẫn hiện như gốc |
| Menu NPC | chạm NPC → `ChatPopup` (chờ 10 frame, `ui/ChatPopup.java:150`) → menu ô 60 × 60 ngang (chờ 10 frame khi chạm) → gói chọn menu | như gốc | giữ số bước, bỏ 2 × 400 ms. Menu NPC xếp **dọc**, có phím số 1-9 | chờ server trả nội dung menu |
| Mở hành trang | chạm khung nhân vật → panel (tab nhớ) | như gốc | 1-2 chạm → 1 phím (`I`) | không có |
| Gán skill vào phím | 3-4 chạm | kéo skill thả vào ô | 3-4 → 1 kéo | không có (gói gán như gốc) |

Giữ nguyên các điều kiện gốc, không chỉ giữ gói:

- **Gửi ngay trong `doFireZone`** dời nguyên khối gửi của `moveCamera` (`ui/Panel.java:5236-5246`) sang `doFireZone`, kể
  cả điều kiện của nó:
  - không gửi khi `cHP ≤ 0` hoặc `statusMe == 14`;
  - gọi `InfoDlg.showWait()`;
  - `type == 3` gửi `requestChangeZone`, `type == 14` gửi `requestMapSelect`.
  Cờ `isChangeZone` được xoá để `moveCamera` không gửi lần hai.
  - Gói vẫn đi qua `Service.requestChangeZone`, nơi FEATURES.md (E14, P0.5) giữ mốc thời gian và cổng ≥ 10 s giữa hai gói
    `21`. Phím tắt và mục dời lên đầu cũng đi qua đúng hàm đó, nên luồng ngắn hơn không làm đổi khu dày hơn.
- **Phím tắt và mục "Đổi khu" dời lên đầu** gọi đúng handler mà dòng trên màn hình gọi. Với đổi khu, đó là nhánh
  `case 4` của "Chức năng" (`ui/Panel.java:1019-1027`): kiểm `statusMe == 14` trước, rồi mới `openUIZone`. Phím tắt không
  bao giờ gọi `Service` trực tiếp. Nếu gọi thẳng, một nhân vật đã chết sẽ gửi thứ client gốc không bao giờ gửi.
- **Nhấp đúp để dùng** chỉ áp cho ô túi trong panel type 0. Ở type 12 (nâng cấp) và 13 (giao dịch), lệnh đầu của menu là
  "dùng để nâng cấp" / "dùng để giao dịch" (`ui/Panel.java:2649-2652`), nên nhấp đúp chỉ mở menu như chạm thường.

Kiểm chứng đúng chuỗi gói (mục 5): `Service.session` là một `ISession` (`net/Service.java:28`). Test thay nó bằng một
session ghi lại, chạy luồng gốc và luồng mới, rồi so dãy `cmd`. Test phải bằng nhau từng gói, trừ khác biệt thời điểm
đã ghi trong bảng.

#### 3.3.3. Các khoảng chờ: bỏ hay giữ

| Khoảng chờ | Dòng | Loại | Quyết định |
|---|---|---|---|
| `Menu.waitToPerform = 10` khi chạm | `ui/Menu.java:427` | thuần hiển thị (phím chỉ 2 frame) | còn 2 frame, bằng phím. Giữ 2 frame để thấy ô được chọn và chặn chạm xuyên. |
| `ChatPopup.performDelay = 10` | `ui/ChatPopup.java:150` | thuần hiển thị, chống chạm xuyên | còn 4 frame (160 ms) |
| `Panel.timeShow = 20`: không cho đóng 800 ms sau khi mở | `ui/Panel.java:760`, `:5198-5199` | thuần hiển thị | còn 4 frame |
| Panel trượt (hệ số `>> 3`) | `ui/Panel.java:5222-5231` | thuần hiển thị | trượt 3 frame (120 ms), ease-out |
| Gửi `requestChangeZone` sau khi trượt đóng | `ui/Panel.java:5236-5246` | thứ tự hiển thị, không phải chờ server | gửi ngay (bảng 3.3.2) |
| `Info` hiện ít nhất 70 frame | `ui/Info.java:88-100` | hiển thị thông báo server | giữ thời lượng; cho chạm để đóng sớm |
| `PopUpYesNo` tự đóng sau `max(15, len/3)` s | `ui/PopUpYesNo.java:42-84` | hiển thị | giữ |
| Hàng chờ tải icon: 1 `requestIcon` mỗi 2 frame | `GameCanvas.java:2316-2320` | **nhịp gửi gói lên server** | **giữ nguyên**. Survey A11.5 xếp nó vào nhóm trễ hiển thị, nhưng nó đặt nhịp gói. |
| `InfoDlg.showWait()` (chờ server trả lời) | nhiều chỗ, ví dụ `ui/Panel.java:5244` | chờ server | giữ |
| Splash 150 frame | `screen/SplashScr.java:87-97` | **nhịp mạng**: lúc kết thúc quyết định đi màn chọn server hay `onDisconnected` | giữ. Manager đã điều phối đăng nhập, bỏ ở đây lợi ít. |
| `loadMapStep` / `loadMapStepTime` | `GameCanvas.java:2305-2314` | nhịp nạp map theo dữ liệu server | giữ |

Bỏ chờ là hành vi mặc định, không phải setting (R5). Theo CLAUDE.md nguyên tắc 5, có số đo trước và sau: thời gian từ
lần bấm đầu tới lúc gói cuối của luồng rời client, đo bằng session ghi lại.

#### 3.3.4. Phím tắt cho desktop (emulator)

Phím tắt chỉ gọi **đúng handler gốc** mà nút trên màn hình gọi, kèm mọi điều kiện của handler đó (mục 3.3.2). Chúng
không phải tính năng mod.

- Phím được xử lý **trong game**: hook đọc `GameCanvas.keyPressed[]` trong tick, chỉ khi không có tầng input nào khác
  đang giữ phím (ô chat, dialog, menu).
- Vì vậy bật / tắt cả bộ là một key `ModCatalog` thường, `uikeys` (mặc định bật), áp qua `ModControl` như mọi key trong
  game.
- Emulator chỉ việc chuyển phím AWT thành keycode J2ME như hiện nay (`GameCanvas.java:792-960`). Phím chữ chưa có mã
  J2ME được emulator ánh xạ vào mã riêng mà hook nhận ra.

| Phím | Lệnh gốc | Ghi chú |
|---|---|---|
| `I` | mở panel chính, tab Hành trang | |
| `K` | panel chính, tab Kỹ năng | |
| `Z` | mục "Đổi khu" (gửi `openUIZone` như gốc) | sau đó phím số chọn khu |
| `M` | panel bản đồ (type 4) | |
| `1`-`5` | ô skill 1-5 | client gốc đã ánh xạ phím số cho skill; giữ |
| `Esc` | lệnh phải / đóng panel / đóng menu | |
| `Enter` | lệnh giữa / mở ô chat | |
| Chuột phải trên ô item | mở menu item ngay | |
| Bánh xe | cuộn danh sách panel | `SlotMouseWheelListener` đã có |

- Phím chỉ có hiệu lực khi slot đang focus và ô chat không mở.
- Không có phím nào gọi tính năng mod. Các phím mod cũ (C/B/Z/J/K/L/G/S/X) đã bị xoá theo MODS.md 0.6.
- `Z` trùng chữ với phím mod cũ nhưng nghĩa là lệnh gốc. Ghi vào Câu hỏi mở để người dùng chốt.

### 3.4. Phong cách hình ảnh

#### 3.4.1. Bảng màu

Dựa trên tông của NRO: nền trời xanh, khung panel nâu-vàng, chữ vàng / trắng có viền. Không đổi art, chỉ đặt token cho
phần UI mới. Token nằm trong `UiTheme` (mục 4.1). Không viết mã màu rải rác.

| Token | Màu | Dùng cho |
|---|---|---|
| `surface` | `#1B1F2A`, alpha 80 % | nền HUD, toast, overlay |
| `surfaceRaised` | `#262B38`, alpha 90 % | panel mới, ô đang chọn |
| `border` | `#C9A44C` | viền panel, gợi khung vàng gốc |
| `text` | `#F5F1E6` | chữ chính |
| `textDim` | `#A8A190` | nhãn phụ |
| `accent` | `#FFC83D` | tiêu đề, số quan trọng |
| `hp` | `#E5484D`, nền `#5A1E22` | thanh HP |
| `ki` | `#3E8EF7`, nền `#1C3460` | thanh KI |
| `exp` | `#F2D04B` | thanh kinh nghiệm |
| `ok` / `warn` / `danger` | `#46A758` / `#F5A524` / `#E5484D` | toast, huy hiệu trạng thái |
| `boss` | `#B65CFF` | chấm boss trên minimap, toast boss |

- Độ tương phản chữ trên `surface` ≥ 4,5 : 1 (cả `text` lẫn `accent`).
- Không dùng màu làm tín hiệu duy nhất: toast boss có icon, khu đầy có số.
- MIDP không có alpha khi `fillRect`. Nền bán trong suốt dùng một ảnh 1 × 1 ARGB phóng ra (`Image.createRGBImage`, như
  `net/Controller.java:3245`), tạo một lần cho mỗi token.

#### 3.4.2. Chữ

- Ba cỡ ngữ nghĩa (`SMALL` / `BODY` / `TITLE`) của `UiText`. Không chọn cỡ px trực tiếp ở chỗ gọi.
- Số trên thanh dùng chữ số đều bề rộng nếu font có, để số không nhảy khi đổi.
- Chuỗi mới đi qua một bảng chuỗi (`UiStrings`, cạnh `mResources.loadLanguague`, `util/mResources.java:394`). Không viết
  cứng trong code vẽ.
  - Chuỗi cứng hiện có (P14) được dời vào bảng khi màn chứa nó được làm lại.
  - Riêng bộ lọc `startOKDlg` (`GameCanvas.java:2785-2790`) so khớp với chữ server gửi, nên giữ nguyên.

#### 3.4.3. Icon

- Dùng lại icon item và skill có sẵn (`SmallImage`).
- Icon UI mới (đóng, khoá, boss, buff, cảnh báo) vẽ bằng đường nét đơn giản từ `fillRect` / `drawLine` / `fillArc`, hoặc
  một atlas nhỏ đóng trong jar. Cùng nét 1 px logic, cùng ô 12 / 16 logic.
- Không dùng emoji.

#### 3.4.4. Chuyển động

| Loại | Thời lượng | Cách |
|---|---|---|
| Phản hồi bấm | ngay trong frame bấm | đổi viền / nền |
| Panel mở / đóng | 3 frame (120 ms) | ease-out |
| Toast vào / ra | 150 ms / 200 ms | trượt 8 logic cộng mờ dần |
| Buff sắp hết, cảnh báo HP | nhấp nháy 2 Hz | chỉ đổi màu, không đổi kích thước |

- Mọi chuyển động tính theo frame và dừng khi slot ẩn (theo `shouldPaint`).
- `lowGraphic` thì bỏ chuyển động, đổi trạng thái ngay.

#### 3.4.5. Wireframe tổng thể (preset Chuẩn 480 × 320)

```
+------------------------------------------------------------------------------------------------+
|[đầu] Lv42 ██████████████░░ HP 1,2Tr/1,5Tr  [b][b][b]                       +-------------+    |
|      45%  ███████████░░░░░ KI 820K/1,1Tr   3:12 0:45                        |  minimap    |    |
|      ▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔▔                                             |  . o  x  .  |    |
|[menu]               +--------------------------------+                      +-------------+    |
|                     | Khủng long Lv30  ████████░ 62% |                      Map 12  K5  (8s)   |
|                     +--------------------------------+                                         |
|                     [Boss Fide xuất hiện - Khu 3     ]                     +---------------+   |
|                     [Nhặt: Ngọc rồng 4 sao           ]                     | Tàn sát  ●    |   |
|                                                                            | 132 quái/ph   |   |
|                                                                            +---------------+   |
|                                (vùng chơi)                                                     |
|                                                                                                |
|  ( GamePad )                                                                   [đánh]  [HP]    |
|                         [ s1 ][ s2 ][ s3 ][ s4 ][ s5 ]                                         |
|[lệnh trái]                         [lệnh giữa]                                  [lệnh phải]   |
+------------------------------------------------------------------------------------------------+
```

- Khối "Tàn sát ●" là overlay mod chỉ đọc (mục 3.6).
- `(8s)` là đếm ngược đổi khu.

Panel chính, rộng 260 logic, bám phải:

```
                                                    +--------------------------------------+
                                                    | Hành trang                       [x] |
                                                    | [Nhiệm vụ][Hành trang][Kỹ năng][...] |
                                                    +--------------------------------------+
                                                    | [##][##][##][##][##][##] |  Áo giáp   |
                                                    | [##][##][##][##][##][##] |  +12% HP   |
                                                    | [##][##][##][##][##][##] |  Hạn: 3 ng |
                                                    | [##][##][  ][  ][  ][  ] |            |
                                                    |                          | [Dùng]     |
                                                    +--------------------------------------+
                                                    | Vàng 12,3Tr   Ngọc 450   Ô 22/40     |
                                                    +--------------------------------------+
```

### 3.5. Khung cửa sổ emulator và xem nhiều slot

#### 3.5.1. Lưới slot

- Lưới hiện tại: `cols = ceil(sqrt(n × 1.6))` (`ui/swing/MultiScreenPanel.java:187`, `:565-566`), ô co giãn tự do.
- Thiết kế:
  - Ô giữ đúng tỉ lệ preset của slot. Ảnh trong ô co bằng bilinear ở `s = 1` (mục 3.1.1).
  - **Nhấp vào ô**: slot đó nhận focus (viền `accent` 2 px). Bàn phím và chuột đi vào slot đó.
  - **Nhấp đúp hoặc `F`**: phóng slot lên vùng lớn, render scale nguyên lớn nhất. Các slot khác thành dải thu nhỏ ở cạnh.
    `Esc` để trở về lưới.
  - Slot không nằm trong khung nhìn báo `setVisible(false)` cho hook như hiện nay (`ManagerHook.java:333-336`), để cổng
    `shouldPaint` tiết kiệm CPU.

#### 3.5.2. Huy hiệu trạng thái trên mỗi ô

Huy hiệu vẽ bằng Swing, đè lên góc trên ô, **ngoài ảnh game**. Nó không chiếm vùng chạm game, vì nằm trong lề
letterbox hoặc một dải 18 px trên ô.

```
+-----------------------------------------+
| ● Tên gợi nhớ    Map 12 K5   HP 82%  ⚠ |   <- dải trạng thái (Swing)
+-----------------------------------------+
|                                         |
|              ảnh game slot              |
|                                         |
+-----------------------------------------+
```

- Chấm trạng thái: trong game / đang đăng nhập / mất kết nối / lỗi, theo màu `ok` / `warn` / `danger`, kèm chữ tooltip.
- ⚠: captcha, HP thấp, người lạ. Captcha thì ô nhấp nháy viền và cửa sổ emulator được đưa lên trước. Hiện manager chỉ
  đổi slot hiện hành (survey B9.10).
- Không hiện tên tài khoản hay tên nhân vật. Chỉ hiện "tên gợi nhớ" do người dùng đặt trong manager.

#### 3.5.3. Giao diện emulator ↔ manager (để tài liệu manager dùng)

Tất cả kiểu dữ liệu là Java 8 thường, phía emulator / manager. Code game không thấy giao diện này.

| Hướng | Lời gọi | Ý nghĩa |
|---|---|---|
| manager → emulator | `SlotView.setBadge(int slot, SlotBadge b)` | `SlotBadge { State state; String alias; String place; int hpPct; int alerts; }`. Gọi khi đổi, không gọi theo nhịp. |
| manager → emulator | `SlotView.requestFocus(int slot, boolean bringToFront)` | captcha, người dùng chọn trong bảng manager |
| manager → emulator | `SlotView.setPreset(int slot, Preset p)` | độ phân giải logic, áp ở lần nạp game kế (mục 3.1.2) |
| manager → emulator | `SlotView.setDisplay(boolean smooth)` | chế độ "mịn" (mục 3.1.1), áp ngay cho mọi slot |
| emulator → manager | `SlotViewListener.onFocus(int slot)` | người dùng nhấp ô: manager chọn dòng tương ứng |
| emulator → manager | `SlotViewListener.onVisibility(int slot, boolean shown)` | thay việc manager tự gọi `isShowing()` trong `poll` bằng `invokeAndWait` (survey B1, B10.2) |
| emulator → manager | `SlotViewListener.onZoom(int slot, boolean zoomed)` | để manager biết slot nào đang xem lớn |

Quy tắc luồng:

- `setBadge` và `requestFocus` có thể gọi từ bất kỳ luồng nào. Emulator tự chuyển lên EDT.
- Listener được gọi trên EDT và phải trả về ngay.

#### 3.5.4. Khung cửa sổ

- Thanh menu Swing gọn lại còn: File; Xem (Lưới / Phóng to / Preset); TaiPT.DEV (Proxy, tự ngủ, bộ nhớ).
  - Bỏ "Scaled display x2/x3/x4" (thay bằng render scale).
  - Thanh trạng thái CPU / RAM giữ ở đáy.
- Chuỗi menu đi qua bảng chuỗi (P14).
- Lỗi `Security Manager is deprecated` ở `Main.java:937` (survey B6): bọc bằng kiểm tra phiên bản Java, để không in
  stack trace mỗi lần chạy.

### 3.6. Overlay trạng thái mod

- **Chỉ đọc, không nhận chạm.** Overlay không đăng ký vùng chạm. Chạm vào chỗ overlay đi thẳng xuống game như khi không
  có overlay.
- **Vị trí**: một khối neo `TOP_RIGHT` dưới minimap (wireframe 3.4.5). `UiLayout` kiểm để khối không đè vùng an toàn có
  nhận chạm. Không còn cột trái từ y=80 như `ModInfoOverlay` (`mod/ModInfoOverlay.java:104-170`), vì cột đó đè nút menu
  (0,50).
- **Nội dung**: 1-4 dòng, mỗi dòng một bộ máy đang chạy: Tàn sát, săn sự kiện, về nhà hồi máu, đổi khu…
  - Mỗi dòng gồm tên, chấm trạng thái và một số liệu chính (quái/phút, tiềm năng/giờ).
  - Lấy từ `report(h)` mà các bộ máy đã có cho snapshot (survey B1). Không tính thêm.
- **Bật / tắt từ manager**: dùng các key bảng thông tin sẵn có `view2..view7` và thông báo boss `view1` (enum 0 tắt, 1 mọi
  boss, 2 chỉ boss trong `bossnames`) đúng như catalog trong [`FEATURES.md`](../control-manager/FEATURES.md) (nguồn sự thật cho
  key). HUD mới chỉ đổi cách vẽ, không đổi key; thông báo boss hiển thị thành toast (mục 3.2.5).
- **Không đổi chuỗi theo frame.** Overlay dựng chuỗi khi số liệu đổi (tối đa 2 lần/s), không nối chuỗi trong mỗi
  `paint` như hiện nay.
- Nền `surface` 80 %, bo 2 logic, chữ `SMALL`. Ẩn hẳn khi panel bên phải đang mở.

## 4. Kiến trúc client

### 4.1. Lớp UI mới, đặt ngoài code decompile

Code mới nằm trong source set `src/dragonboy252/manager/`, gói `nro.hook.ui`. Source set này không bị regen xoá
(`src/dragonboy252/build.gradle`: `srcDirs += 'manager'`). Code decompile chỉ có **điểm gọi**.

| Lớp | Việc |
|---|---|
| `UiTheme` | token màu, thang khoảng cách, ảnh nền ARGB 1 × 1 tạo sẵn |
| `UiKeys` | phím tắt desktop (mục 3.3.4), gọi handler gốc |
| `UiText` | dịch vụ font (mục 3.1.3), cache bề rộng |
| `UiLayout` | neo, vùng an toàn, đăng ký vùng chạm, tính lại khi đổi màn / panel |
| `UiStrings` | bảng chuỗi UI mới |
| `Hud`, `HudTopBar`, `HudSkillRing`, `HudTarget`, `HudMinimap` | widget HUD, có ảnh đệm phần tĩnh |
| `Toasts` | hàng toast |
| `ModStrip` | overlay trạng thái mod |
| `UiEvents` | sự kiện cho HUD và các bộ máy mod (mục 4.3) |

- Tất cả theo R6: `Vector` / `Hashtable`, lớp lồng thay cho lambda, không generic nếu không cần.
- Phía emulator (Java 8, Swing tự do) có: render scale trong `SwingDisplayComponent` / `J2SEDisplayGraphics`, font
  đóng gói, atlas dự phòng, `SlotView`.
- Kênh setting:
  - key trong game (`hud`, `uidebug`, `uikeys` mới; `view1..view7` giữ theo FEATURES.md) đi theo `ModCatalog` → lệnh `mod` → `ModControl`;
  - setting của emulator (preset, "mịn") do manager giữ và gửi qua `SlotView`.

### 4.2. Điểm gọi trong code decompile

Đặt bằng `tools/manager/apply_hooks.py`, cùng cách đang làm với `ManagerHook.tick` và `shouldPaint`. Mỗi điểm gọi là
một thay thế chuỗi nhỏ, chạy lại an toàn:

| Chỗ | Thay bằng |
|---|---|
| `GameScr.paintImageBar` (đầu hàm) | `if (Hud.paintTopBar(g, isLeft, c)) return;` (trả `false` khi `hud = Gốc`). Hàm này chỉ vẽ: dải trễ `dHP` / `dMP` được giảm dần trong `GameScr.update` (`:5076-5101`), không trong `paint`, nên trả về sớm không làm mất trạng thái. Hàm được gọi cho mình (`:1412`), cho đối thủ thách đấu (`:1366`, `findCharVS1`) và cho nhân vật đang chọn (`:1373`), đều với `isLeft = true`. `Hud.paintTopBar` chỉ nhận khi `c` là mình; hai trường hợp kia trả `false` để khung gốc vẽ, hoặc được thay bằng khung mục tiêu ở giai đoạn 2. |
| `GameCanvas.paint`, khối bộ đếm FPS | `Hud.paintDebug(g)` |
| `GameScr` sau `paintInfoBar` (`:1055-1058`) | `ModStrip.paint(g)` thay `ModInfoOverlay.paintModInfo` |
| `GameCanvas` khởi tạo `WIDTH_PANEL` (`:1131-1134`) | `Panel.WIDTH_PANEL = UiLayout.panelWidth(w);` |
| `Panel.show` (`:750-751`) | `this.left.x = UiLayout.closeX(this);` |
| `Menu` (`:427`), `ChatPopup` (`:150`), `Panel.show` (`:760`) | hằng số chờ mới (mục 3.3.3) |
| `Panel.doFireZone` (`:5711-5716`) | dời nguyên khối gửi của `moveCamera` (`:5236-5246`): kiểm chết, `showWait`, `requestChangeZone` hoặc `requestMapSelect` theo type; xoá cờ `isChangeZone` để `moveCamera` không gửi lần hai |
| `Controller`: thông báo server, item map mới | `UiEvents.fire...` (mục 4.3) |

Thay đổi lớn hơn một điểm gọi (lưới hành trang, panel khu, menu NPC dọc) được viết lại thành hàm mới trong `nro.hook.ui`.
Code decompile chỉ còn lời gọi tới hàm đó. Bản gốc giữ nguyên trong file, để `hud = Gốc` còn chạy được.

### 4.3. Sự kiện cho mod: `UiEvents`

- Hiện các bộ máy hook dò trạng thái mỗi tick, và có một hook chat (`ManagerHook.onChat`, đặt ở `Char.addInfo`).
- Thêm một bộ phát sự kiện tối giản, đồng bộ trên luồng game:
  - `onServerNotice(String)`;
  - `onItemMapAdded(ItemMap)`;
  - `onMapLoaded()`;
  - `onZoneListReceived()`;
  - `onFocusChanged()`.
- Người nghe đăng ký bằng `Vector` các đối tượng cài interface `UiListener`, không lambda.
- HUD (toast, minimap) và các bộ máy (DropQueue, ZoneKeeper…) dùng chung, thay vì mỗi nơi tự dò.
- Sự kiện chỉ được bắn từ chỗ client **đã nhận** dữ liệu. Không có sự kiện nào kéo theo gửi gói.

### 4.4. Vòng frame và dọn code cũ

- **Giữ logic và vẽ chung nhịp** (R7). Tách nhịp sẽ đổi tốc độ game và là thay đổi rủi ro cao, không có lợi cho UI.
- **`AutoThread` về luồng game.** Luồng 100 ms riêng (`mod/AutoThread.java:39-80`) gọi `AutoChat`, `PetHelper`,
  `AutoFlag`, `AvoidBoss`, `BossZoneScanner`, `AutoSkillExecutor`, `AutoHealNamek`, `AutoAttack`, `LockPlayer`, và gán
  `cspeed` mỗi vòng.
  - Đối chiếu với hook: các lớp này vẫn được `ModControl` / `ModOptions` / `ModFlags` / bộ máy hook dùng, nên chưa chết.
  - Thiết kế: gọi chúng từ `ManagerHook.tick` với cùng chu kỳ 100 ms, đo theo đồng hồ thật. Bỏ `new AutoThread().start()`
    ở `mod/TaiptMod.java:97`.
  - Làm vậy bớt một luồng mỗi slot và hết đua dữ liệu với luồng game.
  - **Chủ sở hữu:** việc này làm ở [`FEATURES.md`](../control-manager/FEATURES.md) P0.1 (cùng với các luồng thứ hai khác gửi
    gói). Giai đoạn 5 ở đây chỉ dọn phần còn lại sau P0.1.
  - Cần benchmark Tàn sát trước và sau, vì đổi luồng có thể đổi nhịp ra đòn (CLAUDE.md nguyên tắc 5).
- **Nhánh chết:**
  - `TaiptMod.autoRevive` không chỗ nào gán `true` (`mod/TaiptMod.java:46`, `:189`);
  - `levelScreenKN` (P13);
  - `ModInfoOverlay` sau khi `ModStrip` thay xong.
  - Xoá theo MODS.md 0.6, mỗi thứ một commit.
- **`TaiptMod.update` mỗi frame** (`mod/TaiptMod.java:142-191`): các nhánh `XMap`, `AutoMove`, `KeepTarget`,
  `AutoUseBuffItems`, `AutoPick`, `GoBack`, `HideObjects` vẫn được hook dùng (`Travel`, `TargetKeeper`, `BuffScheduler`,
  `FarmEngine`…). Không xoá ở đợt này, chỉ ghi lại.
- **HUD không tạo rác:** ảnh đệm phần tĩnh, chuỗi dựng khi đổi giá trị, đo chữ có cache (mục 3.1.5).

### 4.5. Emulator: ảnh sau và render scale

- Luồng game vẽ vào ảnh sau. Xong khung thì đổi tham chiếu dưới một khoá ngắn. `SwingDisplayComponent.paintComponent` vẽ
  ảnh trước, không chờ cả khung. Hiện nó giữ `synchronized (displayImage)` trong khi luồng game giữ cùng khoá suốt lúc vẽ
  (`SwingDisplayComponent.java:57`, `:257-279`; survey B10.6).
- Hai ảnh `(w·s)·(h·s)` chỉ cho slot đang xem lớn. Slot `s = 1` dùng hai ảnh nhỏ.
- `J2SEDisplayGraphics` nhận `s` lúc tạo, gắn `scale(s, s)`, và đặt rendering hint (nội suy ảnh nearest-neighbor, chữ
  antialias).
- Cần kiểm các đường vẽ pixel: `drawRGB`, `copyArea`, `getRGB` của ảnh mutable. Chúng phải làm việc theo toạ độ logic
  dưới phép scale. `copyArea` (`J2SEDisplayGraphics.java:196`) cần chú ý nhất.
- Chuột: `SwingDisplayComponentMouseListener` chia toạ độ cho `s` và trừ lề letterbox trước khi gọi `pointer*`. Hiện chia
  cho zoom ở `TCanvas.java:11-15`.

### 4.6. Giữ code decompile build lại được

Hiện trạng (P12):

- `regen_dragonboy.sh` xoá `src/dragonboy252/java` rồi dựng lại từ jar gốc. Sau đó nó chạy `apply_hooks.py` và áp
  `game.patch`.
- `save_patches.sh` viết lại patch từ hiệu giữa regen sạch và source đã commit.
- Patch chưa được làm mới sau nhiều sửa tay (quan sát bằng grep, chưa chạy regen).

Quy tắc cho đợt này:

1. **Cổng giai đoạn 0:**
   - Chạy `save_patches.sh` trên cây sạch, trong một worktree riêng. Script xoá và checkout `src/*/java`, nên không chạy
     trên cây đang làm việc.
   - Commit patch mới.
   - Thêm một bước kiểm tra: regen vào thư mục tạm (`WORK`), áp hook và patch, rồi `diff -r` với `src/dragonboy252/java`.
     Kết quả phải rỗng. Chạy bước này trước mỗi lần release.
   - Nếu `regen_dragonboy.sh` bắt buộc ghi đè `src/dragonboy252/java` tại chỗ, thì chỉ chạy nó trong worktree tạm.
2. **Sửa code decompile tối thiểu.** Mọi logic UI mới nằm trong `nro.hook.ui` (mục 4.1). Điểm gọi đặt bằng
   `apply_hooks.py` (mục 4.2), nên khi regen chúng tự được đặt lại.
3. Sửa không biểu diễn được bằng thay thế chuỗi (ví dụ đổi hằng số trong biểu thức dài) đi vào `game.patch` qua
   `save_patches.sh`, cùng commit với thay đổi.
4. Mỗi giai đoạn kết thúc bằng: build sạch, test, kiểm regen-diff rỗng.

| Rủi ro | Mức | Giảm thiểu |
|---|---|---|
| Regen làm mất sửa tay đã có (P12) | cao | cổng giai đoạn 0 trước mọi việc khác |
| Điểm gọi `apply_hooks.py` không khớp sau khi đổi mapping tên | trung bình | script báo lỗi khi không tìm thấy chuỗi gốc; regen-diff bắt được |
| Render scale làm sai đường vẽ pixel (`copyArea`, `drawRGB`) | trung bình | test render với fixture (mục 5); giữ `s = 1` làm đường lui |
| Đổi thời điểm gửi gói làm lộ client mod | thấp-trung bình | chỉ đổi thời điểm khi chờ thuần hiển thị; test so chuỗi gói; không bao giờ gửi nhanh hơn người thật bấm |
| `AutoThread` về luồng game làm đổi nhịp Tàn sát | trung bình | benchmark xen kẽ cùng khu trước khi chốt |
| HUD mới tốn CPU khi nhiều slot | trung bình | ngân sách 3.1.5; ảnh đệm; slot ẩn không vẽ UI mới |

## 5. Lộ trình triển khai

Công sức: S ≤ 2 ngày, M 3-6 ngày, L > 1 tuần.

Kiểm chứng chung cho mọi giai đoạn:

- Chạy với home riêng: `java -Duser.home=<thư mục tạm> -jar build/libs/manager.jar build/libs/game.jar`. Không có tài
  khoản, không đăng nhập. Xoá thư mục sau khi chạy.
- Lần chạy offline chỉ tới màn chọn server: client tự quay số ở đó (survey B4, B6), nên **không thấy HUD hay panel trong
  game**. Phần trong game được kiểm bằng **khung render offline**: một test JUnit dựng `J2SEMutableImage`, gắn
  `J2SEDisplayGraphics` với `s` = 1, 2, 3, vẽ widget `nro.hook.ui` với dữ liệu giả, rồi ghi PNG vào `build/ui-shots/`.
  Không commit ảnh có dữ liệu thật.
- Đúng chuỗi gói: test thay `Service.session` bằng session ghi lại (mục 3.3.2).
- Hiệu năng: đo `[perf]` (survey B7, điểm 2 và 11) và JFR, với 1, 4, 10 slot.
  - Ở offline, slot dừng ở màn chọn server, nên số đo chỉ là cận dưới.
  - Số đo trong game cần một phiên tài khoản test do người dùng cho phép (Câu hỏi mở 1).

| Giai đoạn | Nội dung | Công sức | Rủi ro | Kiểm chứng / tiêu chí xong |
|---|---|---|---|---|
| **0. Nền** | làm mới `game.patch` trong worktree riêng; thêm kiểm regen-diff; probe `[perf]` cho `paint` và EDT; khung render offline; session ghi gói cho test; baseline FPS/CPU 1-4-10 slot (offline) | S | thấp | regen-diff rỗng; test session ghi gói chạy luồng đổi khu gốc ra đúng `openUIZone` → `requestChangeZone`; baseline ghi vào `docs/design/` |
| **1. Đọc được, bớt chờ** | render scale nguyên trong emulator, letterbox, bilinear khi co nhỏ; ảnh sau; preset độ phân giải (qua `SlotView.setPreset`); `UiText` (đường vector) cho phần UI mới; bỏ FPS khỏi (0,0) (`uidebug`); `ModStrip` thay `ModInfoOverlay`, đặt trong vùng an toàn; `WIDTH_PANEL` theo w, nút đóng theo W; rút các chờ thuần hiển thị (3.3.3); đổi khu gửi ngay trong `doFireZone`; "Đổi khu" lên đầu "Chức năng" | M | trung bình | ảnh chụp màn chọn server và khung emulator ở `s` = 1/2/3 (offline); PNG khung render cho overlay và panel; test chuỗi gói cho đổi khu và dùng item bằng nhau; thời gian luồng giảm như bảng 3.3.2; `paint` p95 trong ngân sách 3.1.5 |
| **2. HUD mới** | thanh trên (HP/KI/exp có số, buff dời từ `vItemTime`), vòng hồi chiêu, khung mục tiêu, minimap và đếm ngược khu, toast; key `hud` (mới), `view1..view7` (giữ); `UiEvents` | M | trung bình | PNG khung render ở cả ba preset; kiểm `UiLayout` không đè vùng chạm; 0 gói mới (session ghi gói khi mở / đóng HUD: dãy rỗng); rác mỗi frame bằng 0 khi giá trị đứng yên (JFR allocation) |
| **3. Panel và phím tắt** | lưới hành trang và shop, chi tiết item cột phải, kéo-thả skill, lưới khu, menu NPC dọc có phím số; phím tắt (`UiKeys`, key `uikeys`); nhấp đúp dùng item | L | trung bình-cao (`Panel.java` 9 044 dòng) | test chuỗi gói cho từng luồng trong bảng 3.3.2; PNG từng panel; phân trang shop vẫn gửi đúng `kigui` |
| **4. Nhiều slot** | lưới giữ tỉ lệ, focus, phóng to, huy hiệu trạng thái; giao diện `SlotView` / `SlotViewListener` cho manager; bỏ "Scaled display"; dọn menu Swing | M | thấp-trung bình | ảnh chụp lưới 4 slot offline; EDT không có sự kiện > 50 ms khi 10 slot; manager bỏ được `invokeAndWait` trong `poll` |
| **5. Dọn dẹp** | (`AutoThread` đã làm ở FEATURES P0.1); xoá `autoRevive`, `levelScreenKN`, `ModInfoOverlay` (nội dung chuyển sang `ModStrip`, key `view*` giữ nguyên); dời chuỗi cứng còn lại vào bảng chuỗi; `hud` mặc định Mới | S-M | trung bình (nhịp Tàn sát) | benchmark Tàn sát xen kẽ cùng khu trước / sau (`farm-strategy.md`); regen-diff rỗng; số luồng mỗi slot giảm 1 |

**Phạm vi giai đoạn 1 (đề xuất làm trước):** giai đoạn 0 cộng giai đoạn 1 ở trên.

- Đây là phần có lợi lớn nhất (P1, P2, P3, P4, P6, P7, P8) với ít code decompile phải động nhất: vài điểm gọi trong
  `apply_hooks.py`, phần còn lại ở emulator và `nro.hook.ui`.
- Nó không cần HUD mới, nên `hud = Gốc` vẫn là trải nghiệm hiện tại cộng chữ nét và panel rộng.

## 6. Câu hỏi mở

1. **Kiểm chứng trong game.** Offline không vào được `GameScr`. Có cho phép một phiên tài khoản test (theo
   `docs/account.md`, do người dùng tự chạy) để chụp HUD / panel thật và đo FPS/CPU trong game không? Hay chỉ dựa vào
   khung render offline?
2. **Preset độ phân giải.** Có nên khoá `w × h` vào ba preset (mục 3.1.2)? Việc này đổi `w`, `h` trong `CLIENT_INFO` so
   với bây giờ (hiện là kích thước khung tuỳ ý), nhưng về lại các cỡ của điện thoại thật. Chưa biết server chính thức
   có dùng `w`, `h` vào việc gì không.
3. **Asset x2.** Có muốn thử một slot zoom 2 trên tài khoản phụ, để xem server gửi bộ x2 nào và nặng bao nhiêu không?
   Thiết kế hiện tại không cần nó, vì chữ nét đã đến từ đường vector.
4. **Phím tắt.** `Z` (đổi khu), `I`, `K`, `M`: có trùng thói quen hay phím mod cũ người dùng muốn tránh không? Có cần
   cho đổi bản đồ phím trong manager không, hay một bộ cố định là đủ?
   Đã làm (mục 7.1): `B` thay `I` (i là ô skill 8 dưới qwerty), còn chờ người dùng chốt. Số 1-9 trên menu: đã chốt
   (2026-11-03) chỉ chạy trên menu không tiêu tiền, không dịch chuyển; menu NPC và menu có dòng mua, bán, nâng, ép,
   đổi, dịch chuyển, đi tới hay ghi giá giữ 2/4/6/8/5 như gốc.
5. **Mặc định HUD.** Giai đoạn 2 để `hud = Gốc` mặc định. Khi nào chuyển mặc định sang Mới: sau giai đoạn 3 hay ngay khi
   HUD ổn? Ở giai đoạn 5, xoá hẳn HUD gốc và key `hud` (nguyên tắc 6), hay giữ HUD gốc như một lựa chọn thật?
6. **Đổi khu gửi ngay.** Gói `requestChangeZone` sẽ rời client sớm hơn khoảng 240-320 ms so với client gốc. Người chơi
   gốc cũng có thể bấm nhanh như vậy nếu panel không chặn, nên đây vẫn trong phạm vi người thật. Người dùng có đồng ý
   coi đây là thuần hiển thị không?
7. **Font.** Dùng font nào cho đường vector: một font mở có đủ dấu tiếng Việt và chữ số đều bề rộng, đóng trong
   `taipt-emulator`? Cần chốt giấy phép trước khi đóng gói.
   Đã chốt (2026-11-03): Be Vietnam Pro, OFL 1.1, mục 7.1.
8. **Atlas dự phòng.** Ngưỡng nào thì chuyển từ `drawString` AWT sang atlas sinh lúc khởi động? Đề xuất: khi phần chữ
   chiếm quá 2 ms mỗi frame ở 4 slot đang hiện.

## 7. Trạng thái triển khai (2026-11-03)

Giai đoạn 0–2: xem lịch sử commit (khung render offline, render scale và ảnh sau, `UiText`, `UiWaits`, `UiZone`,
`UiMenus`, HUD mới sau `hud = Mới`).

### 7.1. Giai đoạn 3: panel và phím tắt

| Phần | Ở đâu | Kiểm |
|---|---|---|
| Phím tắt `B` / `K` / `Z` / `M`; số 1-9 trên menu an toàn; 0-9 trên danh sách khu; key `uikeys` (mặc định bật, thẻ Bảng thông tin) | `nro.hook.ui.UiKeys`, `UiFlags`, điểm gọi đầu `GameCanvas.keyPressed` và sau `ManagerHook.tick` | `UiKeysTest` |
| Nhấp đúp ô túi để dùng (panel type 0, tab Hành trang) | `UiBag`; điểm gọi ở lần chạm của `Panel`, sau `menu.startAt` của `doFireInventory`, và trong `Menu.updateMenuKey` | `UiBagTest`, `ApplyHooksTest` |
| Danh sách khu thành lưới (với `hud = Mới`); lên / xuống một hàng, trái / phải một ô | `UiZoneGrid`; `Panel.paintZoneGrid`, `listIndexAt`, `setTabZone`, `updateKeyScrollView` | `UiZoneGridTest` |
| Lưới hành trang và rương | đã có trước đợt này (`c61a1b0`, `fcc968b`) | |
| Cửa hàng NPC thành lưới (với `hud = Mới`) | `UiShopGrid` (hình học của `UiZoneGrid`); `Panel.shopGrid`, `paintShopGrid`, `listIndexAt`, `setTabShop`, chỗ đặt menu mua | `UiShopGridTest` |
| Chi tiết dòng đang chọn thành cột bên phải panel (với `hud = Mới`) | `UiDetail`; điểm gọi trong `Panel.popUpDetailInit` | `UiDetailTest` |
| Menu xếp dọc, có số dòng khi phím số chạy được (với `hud = Mới`) | `UiMenuV`; điểm gọi cuối `Menu.startAt`, sau `startAt(items, x, y)`, đầu `paintMenu` và `updateMenuKey` | `UiMenuVTest`, PNG `menu*.png` trong `UiRenderTest` |
| Kéo skill từ tab Kỹ năng thả vào ô thanh skill | `UiSkillDrag`; điểm gọi trong `Panel.updateKey` (tab 2) và sau khi vẽ panel trong `GameCanvas.paint` | `UiSkillDragTest` |
| Chuột phải lên vật phẩm mở menu ngay | emulator `SwingDisplayComponentMouseListener.rightClickCode`; `UiKeys.rightClick` | `UiKeysTest`, `RightClickTest` |
| Font Be Vietnam Pro cho chữ của UI mới | emulator `BundledFont`, `J2SESystemFont`, mặt proportional trong hai `device.xml` | `BundledFontTest`, PNG `hud-*.png` |

Làm khác thiết kế:

- **`B` thay `I` cho hành trang.** `TField.isQwerty` bật ngay khi người chơi gõ một chữ vào ô nhập bất kỳ (tên đăng
  nhập), nên trên emulator nó luôn bật. Khi đó `GameScr.updateKey` dành q, w, e, r, t, y, u, i, o, p cho 10 ô skill:
  `i` là ô 8. Giữ phím gốc, dùng `B`. Mọi chữ khác (gồm `K`, `Z`, `M`) game gốc dùng để mở ô chat; khi `uikeys` bật,
  bốn chữ này thành phím tắt, tắt key thì trở lại như gốc (câu hỏi mở 4 vẫn mở cho người dùng chốt bộ phím).
- **Phím được lấy ở `GameCanvas.keyPressed`, không đọc `keyPressed[]` trong tick.** Phím tới trên luồng Swing; tới lượt
  tick thì `GameScr` đã biến `keyAsciiPress` thành ô chat. `UiKeys.latch` giữ phím (trước khi code gốc thấy nó) và
  `UiKeys.run` chạy handler trên luồng game ngay sau `ManagerHook.tick`. Không lấy phím khi có hộp thoại, ô chat, chat
  popup, captcha quái hoặc màn khác `GameScr`.
- **Bảng phím 3.3.4 so với game gốc:** "1-5 ô skill" không đúng với qwerty (ô skill là q…p); không đổi gì ở đó. `Esc`
  / `Enter` giữ ánh xạ sẵn có của emulator (nút mềm huỷ / chọn), không thêm gì.
- Handler đúng như nút: `B` / `K` = lệnh 11000 (`setTypeMain`, `show`) với tab đã chọn; `Z` = `doFireTool` trên dòng
  đầu "Chức năng" (Đổi khu, kiểm chết rồi `openUIZone`); `M` = tab Nhiệm vụ rồi `setTypeMap`; số = đường phím chọn của
  `Menu` (`waitToPerform = 2`). `UiKeys` không có chữ `Service`.
- **Số 1-9 chỉ chạy trên menu an toàn** (người dùng chốt 2026-11-03). `UiKeys.digitSafe` loại menu có lệnh của NPC hay
  server (`GameScr.createMenu` 11057, `OPEN_UI_NEWMENU` 88817, `OPEN_MENU_ID` 88819, `OPEN_UI_MENU` 88820 / 88822,
  menu con NPC 88821, cây đậu 888392) và menu có dòng chứa từ rủi ro (mua, bán, cửa hàng, nâng, ép, đổi, dịch chuyển,
  đi tới, tới, đến, về, dùng, bỏ, xoá, nạp, giao dịch, ký gửi, quay, học, giá, vàng, ngọc, xu, tiền, hồi sinh…, có và
  không dấu) hay giá ("500k", "5 tr"). Trên menu đó phím số về game gốc: 2/4/6/8 dời dòng sáng, 5 chạy dòng đang sáng.
  Menu được xét lại trên luồng game trước khi chạy dòng, vì server có thể mở menu khác giữa lúc bấm và lúc chạy. Menu
  dùng được số: chọn ô skill (`Vào ô thứ n`, `Vào phím Q`), Gán phím, chết (`Kiệt sức`, `Chờ`; dòng `Về nhà` / `1 ngọc`
  làm cả menu chết bị loại). Khớp chuỗi con nên vài dòng vô hại cũng bị loại ("phép", "bạn"): chỉ làm số về gốc.
- **0-9 trên danh sách khu** chọn khu có số đó (số hiện trên ô, không phải dòng thứ n), qua phím chọn của panel
  (`cmdSelect` hoặc `waitToPerform = 2`, rồi `doFireZone`). Khu không có trong danh sách: phím về game gốc. "Chức năng"
  không nhận số: đó là danh sách của panel, không phải `Menu`; `Z` đã mở dòng đầu của nó.
- Nhấp đúp có hai đường: lần chạm thứ hai tới khi panel còn chờ 10 frame của nó (menu mở ra là chọn luôn "Dùng"), hoặc
  khi menu vật phẩm đã mở (chạm lên ô thay vì đóng menu thì chạy "Dùng"). Cả hai qua đường chạm của menu.
- Điểm gọi `UiBag.opened` nằm thẳng trong `Panel.java` (đi vào `game.patch`): dòng neo của nó là dòng của lưới hành
  trang, regen thường không có. Tương tự cho lưới cửa hàng và trái / phải của lưới khu.
- **Kéo-thả skill gửi đúng gói gốc.** Luồng gốc: chạm dòng skill → menu "Gán phím" (9003) → menu ô
  (`doSetOnScreenSkill` 11120 khi touch, `doSetKeySkill` 11121 khi phím) → `changeOnKeyScr` một lần. Thả là chạy đúng
  lệnh của dòng ô đó (`{skill, "slot"}`, `Command.performAction`); hai menu giữa không gửi gì. Giữ điều kiện gốc: chết
  thì báo như dòng skill, chỉ skill đã học (menu gốc chỉ có "Gán phím" khi đó), chỉ ô menu gốc liệt kê (10 khi touch, 5
  khi phím, không quá độ dài thanh). Kéo chỉ bắt đầu khi rê ngang ra khỏi mép phải panel; rê dọc vẫn là cuộn. Ô đích
  là ô chạm gốc của thanh skill (`GameScr.updateKeyTouchControl`).
- **Menu dọc** thay hình, không thay luồng: dòng vẫn là danh sách `Command` gốc, dòng chạy trong `Menu.updateMenu` gốc
  (`waitToPerform` rồi `performAction`); phím, chạm ngoài để đóng, chạm lần hai của túi và chờ 2 frame giống
  `updateMenuKey` gốc, đổi trục ngang thành dọc (dùng lại `cmx` / `cmtoX` / `cmxLim` làm độ cuộn dọc). Cao tối đa nửa
  màn hình: chat popup của NPC đặt ngay trên menu (`ChatPopup`: `cy = menu.menuY - ch`, không chặn mép trên). Popup cao
  hơn chỗ còn lại thì menu bỏ bớt hàng từ trên xuống (còn ít nhất 2, phần còn lại cuộn) để dòng đầu của popup ở y ≥ 10
  (`UiMenuV.popupTop`, điểm gọi trong `ChatPopup` và chỗ gốc của popup chi tiết). Menu vật phẩm vẫn mở cạnh dòng được
  chạm (`startAt(items, x, y)`), chỉ được kéo vào trong màn hình.
- **Cửa hàng dạng lưới chỉ cho cửa hàng NPC.** Ký gửi (`typeShop == 2`) sang trang bằng gói `kigui` khi kéo quá mép
  hoặc bấm phím quá đầu / cuối danh sách: giữ danh sách gốc để không đổi lúc gói đó đi. Ô có icon, cấp và giá mà dòng
  gốc hiện đầu tiên (tiền đặc biệt, vàng, rồi ngọc; không có giá khi có yêu cầu sức mạnh, như dòng gốc); tên và chỉ số
  ở chi tiết khi chạm. Ô là chỉ số dòng gốc, nên chạm mở đúng menu mua cũ; menu đặt dưới ô.
- **Cột chi tiết** không chia đôi panel (panel 260 chia đôi không còn 4 ô mỗi hàng): popup chi tiết gốc dời sang phải
  panel khi màn hình đủ chỗ (từ khoảng 370 px rộng, panel chính một mình ở bên trái), đặt sát trên. Không còn che danh
  sách và không đẩy menu xuống. Màn hẹp, hai panel, hay `hud = Gốc`: chỗ gốc.
- **Chuột phải** không còn là một lần chạm. Emulator gửi nó thành một mã phím mang toạ độ
  (`-0x10000000 - (x << 12 | y)`), không gửi `pointerPressed`; `UiKeys` nuốt mã đó dù `uikeys` bật hay tắt. Khi bật:
  trên một dòng của hành trang, cửa hàng, rương, nâng cấp hay giao dịch, chọn dòng đó và chạy đường bắn của panel như
  lần chạm (`waitToPerform`, 1 frame thay vì 10), nên mở đúng menu vật phẩm gốc. Không đi qua `UiBag.tap`: hai lần
  chuột phải nhanh không thành nhấp đúp "Dùng". Chuột phải ngoài vật phẩm (trên bản đồ) không làm gì, trước đây nó di
  chuyển nhân vật như một lần chạm.
- **Font:** Be Vietnam Pro Regular và Bold, OFL 1.1, nguyên bản (không cắt tập ký tự) từ
  `github.com/google/fonts` commit `c13390277dfb1fcc7415d84ef7ef9cfc1e52f8c1` (`ofl/bevietnampro`), đặt ở
  `src/taipt-emulator/resources/org/microemu/fonts/` cùng `OFL.txt`. SHA-256: Regular
  `cd1ef6e9d7db28ad5cdb88a65ccbe693870e60d340b791f349d248342b4fe4c3`, Bold
  `7f738fe5c43c8872807b20e2d30d42163618de8a4daf7f48a939adac32c16847` (cộng 273 KB vào `emulator.jar`). Chỉ mặt
  proportional dùng nó (`UiText`); game gốc vẽ chữ bitmap nên không đổi. Đọc file lỗi thì về SansSerif hệ thống. Đo và
  vẽ chữ bằng advance phân số: khoảng trắng hẹp của font gần như mất ở 10 px. Ô buff rộng 30 (trước 24) để "12:00" vừa
  dưới icon, nên ở 320 × 240 một hàng còn 3 buff thay vì 4. Ở `s = 1` chữ 10 px vẫn sít hơn SansSerif; từ `s = 2` nét.

Hoãn lại hoặc bỏ:

- Lưới khu chỉ vẽ ở `type == 3`: `paintZone` chỉ được gọi từ nhánh `case 3` của panel (chọn map `type 14` không qua
  nó; `UiZoneGridTest` khoá việc này).
- Ảnh PNG của panel (lưới cửa hàng, cột chi tiết) chưa có trong `UiRenderTest`: `Panel`, `Item`, `SmallImage` không
  dựng được trong JUnit; bố cục được kiểm bằng hàm thuần. Menu dọc có PNG vì phần vẽ là hàm thuần.
- Test chuỗi gói bằng session ghi lại: `Panel` / `Menu` không dựng được trong JUnit, nên test kiểm trên mã nguồn
  (handler gốc, không `Service`) như `UiZoneTest`.
- Tất cả phần trên chưa được chạy trong game thật (không có phiên tài khoản trong đợt này): kéo-thả skill, menu dọc,
  lưới cửa hàng và chuột phải cần một lần thử tay.
- Preset độ phân giải: không làm (đổi `w`, `h` trong `CLIENT_INFO`, để người dùng chốt; câu hỏi mở 2).

### 7.2. Giai đoạn 4: nhiều slot

| Phần | Ở đâu |
|---|---|
| `SlotView` (manager → emulator: `setBadge`, `requestFocus`, `setDisplay`, `setZoom`, `setMotion`), `MultiScreenPanel` cài | `app/ui/swing/SlotView.java` |
| `SlotViewListener extends SlotStateListener` (`onFocus`, `onZoom`) | `app/ui/swing/SlotViewListener.java` |
| `SlotBadge`, dải trạng thái `SlotBadgeStrip` thay tiêu đề ô khi có huy hiệu | `app/ui/swing/` |
| Viền focus 2 px `accent`; captcha nhấp nháy viền đỏ 1 Hz (đứng yên khi tắt chuyển động) | `EmulatorSlotPanel`, `MultiScreenPanel.updateBlink` |
| Phóng to: nhấp đúp dải trên của ô hoặc Xem → Phóng to; các ô khác thành dải bên phải | `MultiScreenPanel.zoom` |
| Menu Xem (kiểu hiển thị Tab, Phóng to, Hiển thị mịn); bỏ "Scaled display" và 6 lớp listener của nó | `app/Main.java` |
| "Mịn": bilinear ở mọi cỡ | `SwingDisplayComponent.smooth` |
| Kiểm | `SlotBadgeTest` (vẽ lưới 2 × 2 dải vào `build/slot-shots`) |

Làm khác thiết kế:

- Phóng to bằng **nhấp đúp dải trên** và menu, không bằng nhấp đúp ảnh game hay phím `F` / `Esc`: nhấp đúp ảnh là chạm
  của game (cả nhấp đúp dùng item), mọi phím đều được chuyển vào slot đang chọn, và `Esc` là nút huỷ của game.
- `onFocus` chỉ bắn khi người dùng nhấp ô, không khi manager gọi `requestFocus`: chọn hai chiều không lặp.
- Không có `setPreset`: preset độ phân giải đổi `w`, `h` gửi trong `CLIENT_INFO` (câu hỏi mở 2 chưa chốt). Giữ cỡ khung
  tự do như bây giờ.
- Lưới không ép tỉ lệ ô; ảnh trong ô đã giữ tỉ lệ bằng letterbox từ giai đoạn 1.

Hoãn lại: dải ô nhỏ khi phóng to chưa đổi số cột theo số slot; ảnh chụp lưới 4 slot thật (`MultiScreenPanel` cần
`DropTarget`, không dựng được ở chế độ headless của test) — mới có ảnh dải trạng thái trên lưới dựng tay; số đo EDT
10 slot của giai đoạn này chưa chạy.

