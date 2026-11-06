# Control Manager: thiết kế lại đường dữ liệu và giao diện (2026-11-02)

Trạng thái: **giai đoạn 0, 1, 2 và phần giao diện của giai đoạn 3 đã implement (2026-11-02), giai đoạn 4–5 chưa.**
Thêm 2026-11-04: mục **Thống kê** trên thanh trái (giữa Nhật ký và Cài đặt, ⌘/Ctrl+5; Cài đặt thành ⌘/Ctrl+6) và
setting "Ghi thống kê chơi" (Cài đặt → Thống kê, mặc định tắt); thiết kế và trạng thái ở
[`stats-dashboard.md`](stats-dashboard.md), ghi chú ở mục 7.8.
Những chỗ làm khác thiết kế, phần hoãn lại và phần cần kiểm trong game: mục 7 (giai đoạn 2–3: mục 7.5). Số đo: [`control-manager-bench.md`](control-manager-bench.md). Phần còn
lại của tài liệu giữ nguyên bản thiết kế, viết khi repo ở commit `0c7f086`. Dòng code được dẫn theo
dạng `đường/dẫn:dòng`. Đường dẫn manager tính từ `src/manager/java/dev/taipt/manager/`, đường dẫn hook tính từ
`src/dragonboy252/manager/nro/`, đường dẫn emulator tính từ `src/taipt-emulator/java/org/microemu/`, trừ khi ghi rõ gốc
khác.

Đầu vào đã đọc, không làm lại:

- [`../control-manager/research/ui-manager-survey.md`](../control-manager/research/ui-manager-survey.md) Phần B (viết tắt
  **survey**): mô hình một JVM, đường snapshot, đường cài đặt, việc nặng trên EDT, số đo offline B6, 12 điểm đo B7, 6 đề
  xuất B10.
- [`../control-manager/FEATURES.md`](../control-manager/FEATURES.md): nguồn sự thật cho danh mục mod (41 thẻ, 90 key, 14
  nhóm, bậc, lộ trình P0–P3, việc của manager ở P1.8 và P1.10, chuyển đổi cấu hình mục 2.16, key giao diện `hud`,
  `uidebug`, `uikeys` theo kế hoạch).
- [`client-ui.md`](client-ui.md): giao diện emulator ↔ manager (`SlotView`, mục 3.5.3), ảnh sau của emulator (mục 4.5),
  lộ trình 6 giai đoạn (mục 5).
- Tài liệu manager hiện có: [`../control-manager/DESIGN.md`](../control-manager/DESIGN.md),
  [`../control-manager/ui-redesign.md`](../control-manager/ui-redesign.md),
  [`../control-manager/enhance-plan.md`](../control-manager/enhance-plan.md),
  [`../control-manager/README.md`](../control-manager/README.md), hướng dẫn người dùng
  [`../release/HUONG-DAN.md`](../release/HUONG-DAN.md).
- Nguyên tắc: `CLAUDE.md` mục 1–7 và [`../control-manager/MODS.md`](../control-manager/MODS.md) mục 0 (mọi setting mod chỉ
  chỉnh trong manager), mục 2.9 (ngoài cơ chế là lựa chọn của người dùng, hỏi một lần cho nhóm), mục 5.1 (bậc tiêu tài
  nguyên phải xác nhận, không bao giờ tự bật).
- Skill `ui-ux-pro-max`: design system cho "automation fleet ops dashboard" với độ dày 8/10 và chuyển động 2/10; quy tắc
  UX `ux` (không dùng màu làm tín hiệu duy nhất, empty state, phản hồi thành công, toast tự tắt 3–5 s, xác nhận hành động
  phá huỷ); stack desktop gần Swing nhất là `javafx` (bảng dày cho dữ liệu doanh nghiệp, việc nặng không chạy trên luồng
  UI, tiến trình gắn với tác vụ nền, phím tắt đăng ký ở cấp cửa sổ, menu, thanh công cụ và phím tắt dùng chung một mô hình
  lệnh). Không có stack Swing, nên quy tắc được áp sang Swing ở mục 3.

Phạm vi: phần manager (`:manager`, Java 8), hợp đồng giữa manager và hook (`nro.ManagerHook`, class version 49), và những
chỗ nhỏ ở emulator mà manager cần. Phần giao diện trong game và phần vẽ của emulator thuộc `client-ui.md`; tài liệu này chỉ
tham chiếu.

## 1. Mục tiêu đo được

### 1.1. Vì sao hiện tại có trễ

Survey B1–B3 cho thấy trễ không đến từ việc tính toán mà đến từ cách các luồng chờ nhau:

- Manager đọc snapshot theo nhịp 1 s cộng thời gian của chính lượt đọc (`slot/SlotController.java:192`). Game dựng
  snapshot mỗi 400 ms (`ManagerHook.java:52`), nên khoảng 60 % lần dựng bị bỏ đi.
- Mỗi lượt đọc gọi `SwingUtilities.invokeAndWait` để lấy danh sách slot (`slot/SlotController.java:531`). EDT bận thì cả
  vòng điều khiển dừng theo: máy trạng thái đăng nhập, Go back, Rà boss, auto login.
- "Lưu và áp dụng" đẩy việc vào cùng executor một luồng với lượt đọc (`slot/SlotController.java:204-215`). Lệnh `mod` vào
  hàng FIFO của hook và chặn đầu hàng khi game chưa vào trong game (`ManagerHook.java:551-554`).
- Kết quả áp chỉ được thấy ở lượt đọc kế tiếp, rồi bảng mới đổi màu ở lượt `refresh()` kế tiếp. Tổng là khoảng 1–2,5 s
  (survey B2, bảng cuối), chưa kể việc ghi file trên EDT trước đó.
- EDT làm việc nặng: ghi file nháp mỗi lần chỉnh (`ui/ModGroupsPanel.java:396-399`), dựng lại mọi thẻ mỗi ký tự
  (`ui/FeatureCards.java:94-113`), `fireTableDataChanged` mỗi giây làm mất hàng đang chọn (`ui/ManagerWindow.java:908`),
  `ImageIO.read` trong cell renderer (`store/ItemIcons.java:51-60`), chép 16 063 file icon (`ui/SettingsDialog.java:82`).
  EDT còn chờ khoá `displayImage` trong lúc luồng game vẽ cả khung (`app/ui/swing/SwingDisplayComponent.java:50-68`,
  `:257-279`).

Mục tiêu của tài liệu này là bỏ các chỗ chờ đó. Không cần làm phần nào chạy nhanh hơn về tính toán.

### 1.2. Ngân sách

Các con số dưới đây là **tạm**, giống cách `client-ui.md` mục 3.1.5 làm. Chúng chỉ được chốt sau khi giai đoạn 0 (mục 5) có
baseline. Mỗi ngân sách được tách làm hai phần:

- **Phần manager và biên reflection**: kiểm được offline bằng bộ đo ở mục 1.4.
- **Phần trong game** (chờ tick, `ModControl.set`, ghi RMS): chỉ kiểm được trong game thật, trên tài khoản test, khi người
  dùng cho phép.

Không bao giờ báo số offline như thể đó là số "Lưu → đã áp" thật.

Sau giai đoạn 0–1 (mục 7.3): phần offline của M1, M2, M3, M5, M6, M8, M10 đạt ngân sách với game giả ở 1, 4 và 10
slot, nên các con số dưới đây được giữ. M3 đạt **sau khi cửa sổ đã mở**: dựng cửa sổ và lần vẽ đầu vẫn chặn EDT 0,4–0,8 s
(có từ trước, thuộc giai đoạn 2). Riêng M8 và M10 được tách ra: luồng `manager-*` (đạt) và EDT (dùng chung với
emulator, đo riêng). Phần trong game của M1, M2, M4, M5, M9, M10 vẫn là ngân sách chưa đo.

| # | Chỉ số | Mục tiêu (tạm) | Hiện tại | Phần offline | Phần trong game |
|---|---|---|---|---|---|
| M1 | Bấm "Lưu và áp dụng" → mọi slot đang trong game báo đã áp (ack về tới UI) | p95 < 200 ms, xấu nhất < 300 ms | khoảng 1–2,5 s (suy từ code) | từ lúc bấm tới lúc ghi xong thanh ghi lệnh của mọi slot ≤ 10 ms; từ lúc hook báo ack tới lúc UI vẽ ≤ 50 ms | chờ tick ≤ 1 khung (40 ms ở `tg = 60`, tới 100 ms khi game chậm); áp phần chênh ≤ 10 ms |
| M2 | Độ tươi của bảng slot / tổng quan: tuổi dữ liệu lúc hiện lên màn | ≤ 500 ms; sự kiện quan trọng (captcha, mất kết nối, ack, dừng) ≤ 150 ms | 1–2 s | gom và vẽ ≤ 50 ms | dựng snapshot nhanh ≤ 4 lần/s (250 ms), dựng ngay khi có sự kiện quan trọng |
| M3 | EDT bị chặn bởi code manager | không tác vụ nào > 16 ms ở p99; không sự kiện EDT nào > 50 ms (điểm đo 12) | có tác vụ hàng giây (nhập icon) | đo được hết | — |
| M4 | EDT chờ khoá ảnh màn hình | ≤ 2 ms p95 (ngân sách của `client-ui.md` mục 3.1.5) | trọn thời gian vẽ một khung của mỗi slot | — | đo khi có slot chạy game |
| M5 | Bấm "Dừng tất cả" → mọi slot báo đã dừng | p95 < 150 ms, kể cả slot đang đăng nhập | chưa có tính năng | ghi cờ dừng ≤ 1 ms mỗi slot | ≤ 1 tick |
| M6 | Gõ vào ô tìm (Nhóm mod, Tài khoản, bảng lệnh) → kết quả lọc | ≤ 150 ms (giãn 120 ms + lọc ≤ 16 ms) | dựng lại toàn bộ thẻ mỗi ký tự | đo được hết | — |
| M7 | Khởi động: từ lúc chạy `java` tới khi cửa sổ manager dùng được | ≤ 3,2 s (không chậm hơn B6: 3,18 s); mở lại cửa sổ manager đã dựng ≤ 100 ms | 3,18 s | đo được hết | — |
| M8 | CPU phía manager cho mỗi slot rảnh | ≤ 0,2 % một lõi mỗi slot; 0 % khi không slot nào đổi | chưa đo theo slot | đo với hook giả | — |
| M9 | Chi phí hook cho snapshot mỗi slot (luồng game) | ≤ 0,5 ms mỗi lần dựng phần nhanh; ≤ 1 ms/s tổng; không dựng khi không đổi | 170–200 khoá, 2,5 lần/s (chưa đo µs) | — | điểm đo 1 |
| M10 | Rác do đường snapshot tạo ra mỗi slot | ≤ 20 KB/s mỗi slot khi đứng yên | chép `Hashtable` sang `HashMap` và phân tích 70 trường mỗi giây | đo với hook giả (JFR allocation) | đo khi có game |

Giải thích con số M1. Hook chạy ở đầu `GameCanvas.update`, tức mỗi khung một lần. Ở `tg = 60` một khung là 40 ms; khi game
chậm, một khung có thể tới 100 ms (survey B2). Phần manager phải nhỏ hơn nhiều so với một khung:

| Đoạn | Ngân sách |
|---|---|
| EDT nhận lần bấm, kiểm tra, xác nhận bậc tiêu tài nguyên nếu cần (không tính thời gian người dùng đọc hộp xác nhận) | ≤ 5 ms |
| Luồng lệnh ghi thanh ghi "trạng thái mong muốn" của mọi slot qua reflection | ≤ 1 ms mỗi slot, ≤ 10 ms cho 10 slot |
| Chờ tick kế tiếp của game | 0–40 ms (`tg = 60`), xấu nhất 100 ms |
| Hook áp phần chênh và ghi RMS cho các key đổi | ≤ 10 ms |
| Hook dựng phần nhanh của snapshot, báo cho manager | ≤ 1 ms |
| Luồng nhận đọc ack, cập nhật mô hình | ≤ 2 ms |
| Ack đi thẳng lên EDT, không qua bộ gom 33 ms (mục 2.6) | ≤ 16 ms |
| **Tổng** | khoảng 75 ms điển hình, 145 ms xấu nhất |

Bộ gom cập nhật UI không được nằm trên đường ack. Nếu ack phải chờ một bộ hẹn giờ 4 Hz, riêng nó đã thêm tới 250 ms và
vượt ngân sách. Vì vậy ack, kết quả dừng và cảnh báo đi đường riêng (mục 2.6).

Slot chưa vào trong game không tính vào M1. Nó hiện "chờ vào game" và được áp ở tick đầu tiên trong game (mục 2.4).

### 1.3. Điểm đo

Dùng lại 12 điểm đo của survey B7 (ghi `[perf] <tên> <µs>`, gộp trung bình và p95 mỗi 10 s). Thêm các điểm sau cho đường
mới:

| # | Vị trí | Đo gì |
|---|---|---|
| 13 | Bấm "Lưu và áp dụng" → ack của từng slot | `System.nanoTime()` lúc bấm đi cùng phiên bản lệnh tới hook và quay lại trong ack. Cùng một JVM nên hiệu hai mốc là độ trễ đầu-cuối chính xác, không cần đồng bộ đồng hồ. |
| 14 | Hook áp phần chênh (thay điểm 5 của survey) | µs, số key đổi, số file RMS ghi |
| 15 | Hook báo tin cho manager (`Runnable` được tiêm, mục 2.3) | µs trên luồng game. Phải ≤ 50 µs, vì nó chỉ thêm một phần tử vào hàng đợi. |
| 16 | Luồng nhận: từ lúc được báo tới lúc mô hình cập nhật xong | µs mỗi slot; số trường đổi |
| 17 | Bộ gom UI | độ trễ từ lúc mô hình đổi tới lúc `fireTableRowsUpdated`; số hàng vẽ lại mỗi lần |
| 18 | Hàng ghi file | độ dài hàng, thời gian ghi, số lần ghi bị gộp |
| 19 | Dừng tất cả | từ lúc bấm tới khi slot cuối báo đã dừng |

Lớp `perf.Perf` (manager) và `nro.hook.core.Perf` (hook, class 49) giữ bộ đếm. Mặc định tắt. Bật bằng
`-Dnro.perf=true`, để bản phát hành không tốn gì.

### 1.4. Bộ đo offline lặp lại được

Ràng buộc từ survey B4 và B6: nạp `game.jar` thật vào slot thì client tự quay số tới server ngay ở màn chọn server. Lệnh
`mod` cũng chỉ chạy khi đã vào trong game. Vì vậy **bộ đo offline không nạp game thật**. Nó dùng một MIDlet giả:

- Một subproject nhỏ `:perfstub` (thư mục `tools/perf/stub/`) build ra `build/libs/perfstub.jar`. Nó dùng cùng bước
  viết lại class version 49 của `src/dragonboy252/build.gradle:24-38`, vì class bản 50 trở lên hỏng verify sau khi
  instrument.
- Jar này có một MIDlet rỗng và một lớp `nro.ManagerHook` giả, giữ **đúng hợp đồng reflection** của bản thật (mục 2.3):
  `snapshot()`, `post(String[])`, `cancel()`, `setVisible(boolean)`, cùng các hàm mới `api()`, `setDesired(...)`,
  `requestStop(...)`, `setNotifier(Runnable)`, `slow()`.
- MIDlet giả chạy một luồng "game" tick mỗi 40 ms (đổi được bằng thuộc tính hệ thống). Mỗi tick nó gọi hook giả. Hook giả
  sinh snapshot tổng hợp khoảng 200 khoá với giá trị đổi theo kịch bản (HP, toạ độ, bộ đếm Tàn sát, thỉnh thoảng một
  captcha giả), và mô phỏng chi phí áp mỗi key (mặc định 0,5 ms). Nó không mở socket nào.
- Chạy:

```
java -Duser.home=<thư mục tạm> -Dnro.perf=true \
  -XX:StartFlightRecording=duration=120s,settings=profile \
  -jar build/libs/manager.jar build/libs/perfstub.jar
```

- Thư mục home tạm có một file cấu hình sinh sẵn: 1, 4 hoặc 10 tài khoản giả với tên gợi nhớ "TK 1"…"TK 10", tài khoản và
  mật khẩu là chuỗi giả, server "Giả lập". Không bao giờ có tài khoản thật. Lệnh `login` tới hook giả chỉ chuyển màn sang
  `IN_GAME` sau 1 s.
- Một kịch bản điều khiển (`tools/perf/run.sh`, gọi các hành động manager qua một cổng chỉ có khi `-Dnro.perf=true`) làm
  lần lượt: đăng nhập tất cả, 50 lần "Lưu và áp dụng" với thay đổi ngẫu nhiên, 20 lần "Dừng tất cả" rồi "Tiếp tục", gõ ô
  tìm, nhập 2 000 icon giả. Sau đó nó in bảng p50/p95 cho M1 phần offline, M2, M3, M5, M6, M8, M10.
- Xoá thư mục home tạm sau mỗi lần chạy. Kết quả (chỉ số, không có tên hay dữ liệu thật) ghi vào
  `docs/design/control-manager-bench.md` ở giai đoạn 0.

Khởi động (M7) đo bằng cách của survey B6: không slot nào, home tạm.

### 1.5. Đo trong game

- Chỉ phần trong game của M1, M2, M4, M5, M9, M10 cần game thật. Đo bằng điểm 1, 2, 11, 13, 14 khi chạy với
  `-Dnro.perf=true`.
- Chỉ trên tài khoản test, chỉ khi người dùng cho phép và tự chạy (câu hỏi mở 1). Không đọc `docs/account*.md` trong lúc
  thiết kế hay đo; người dùng tự nhập tài khoản vào manager.
- Không có bước đo nào gửi thêm gói tin. Đường mới chỉ đổi cách manager và hook trao đổi trong cùng JVM.

## 2. Kiến trúc dữ liệu và luồng

### 2.1. Tổng quan

Vẫn giữ quyết định của DESIGN.md mục 3: một JVM, manager gọi hook bằng reflection, kiểu dữ liệu qua biên chỉ là `java.*`.
Thay đổi nằm ở hướng và nhịp của dữ liệu:

- **Đẩy thay cho kéo.** Hook dựng snapshot khi có đổi (tối đa 4 lần/s cho phần nhanh, ngay lập tức cho sự kiện quan trọng),
  rồi báo cho manager qua một `Runnable` do manager tiêm vào. Manager không đọc theo nhịp nữa.
- **Thanh ghi trạng thái mong muốn thay cho lệnh FIFO.** Cài đặt mod là một bản "mong muốn" có phiên bản. Hook so với bản
  đã áp và chỉ áp phần chênh, ở tick kế tiếp trong game. Ack mang phiên bản quay lại trong snapshot.
- **Không vòng điều khiển nào phụ thuộc EDT.** Danh sách slot do emulator đẩy sang khi đổi. Máy trạng thái đăng nhập, auto
  login, Go back, Rà boss chạy trên một luồng lõi riêng.
- **EDT chỉ vẽ.** Mọi I/O, giải mã ảnh, reflection đều ra khỏi EDT. Cập nhật UI được gom bằng một bộ hẹn giờ Swing chỉ chạy
  khi có thay đổi.

```
┌──────────────────────────── JVM ─────────────────────────────────────────────────────────────┐
│                                                                                              │
│  EDT (chỉ vẽ)                     manager-core (1 luồng)            manager-cmd (1 luồng)     │
│  ┌──────────────────┐   lệnh UI   ┌──────────────────────────┐      ┌──────────────────────┐  │
│  │ AppShell, bảng,  │ ──────────► │ SlotRegistry (bản chụp)  │      │ CommandChannel       │  │
│  │ thẻ, bảng lệnh   │             │ Ingest: đọc snapshot,    │      │  setDesired / stop   │  │
│  │ UiPump (gom 33ms)│ ◄────────── │  SlotInfo, diff, ack     │      │  cho từng slot       │  │
│  └──────────────────┘  delta/ack  │ Sessions: máy trạng thái │      └──────────┬───────────┘  │
│          ▲                        │  đăng nhập, auto login,  │                 │              │
│          │ listener (EDT)         │  Go back, Rà boss        │                 │ reflection   │
│  ┌───────┴──────────┐             └────────────▲─────────────┘                 │ (HookAdapter)│
│  │ Emulator         │ SlotStateListener        │ Runnable.run() → offer(id)    │              │
│  │ EmulatorSlotPanel│ ─────────────────────────┤                               ▼              │
│  └──────────────────┘                          │        ┌────────────────────────────────────┐│
│                                                └─────── │ nro.ManagerHook (mỗi slot, luồng   ││
│  manager-io (ghi file, giãn 500 ms)                     │ game): áp phần chênh, dừng, dựng   ││
│  manager-icons (giải mã, nhập icon)                     │ snapshot nhanh / chậm, báo tin     ││
│                                                         └────────────────────────────────────┘│
└──────────────────────────────────────────────────────────────────────────────────────────────┘
```

### 2.2. Danh sách slot không cần EDT

Hiện `poll()` lấy danh sách slot, trạng thái emulator, classloader và `isShowing()` bằng `invokeAndWait`
(`slot/SlotController.java:531-536`). Thay bằng:

- Emulator thêm một interface tối thiểu `app.ui.swing.SlotStateListener` với hai hàm `onState(int slot, State state,
  ClassLoader loader)` và `onVisibility(int slot, boolean shown)`. `EmulatorSlotPanel` gọi `onState` khi đổi trạng thái
  hoặc tạo classloader mới (`app/ui/swing/EmulatorSlotPanel.java:927-929`). `MultiScreenPanel` gọi `onVisibility` khi ô
  được hiện, ẩn hoặc đổi tab.
- Listener chạy trên EDT và phải trả về ngay. Bản cài của manager chỉ dựng một `SlotTable` bất biến mới (mảng
  `SlotEntry {id, state, loader, shown}`), gán vào trường `volatile`, rồi báo cho luồng lõi.
- Đây là phần đầu của `SlotViewListener` trong `client-ui.md` mục 3.5.3. Giai đoạn 4 của client-ui mở rộng chính interface
  này (thêm `onFocus`, `onZoom`) thay vì làm một interface thứ hai. Manager cần nó sớm hơn (giai đoạn 1 của tài liệu này),
  nên nó được làm ở đây.
- Luồng lõi chỉ đọc `SlotTable`. Không còn `invokeAndWait` nào trong manager.

### 2.3. Biên reflection: một adapter, hợp đồng có phiên bản

**`link.HookAdapter`** thay `slot/GameLink.java`. Mỗi classloader của slot có đúng một adapter.

- Bind một lần khi `SlotStateListener.onState` báo classloader mới. Việc bind chạy trên luồng lõi, không bao giờ trên EDT,
  vì `MIDletClassLoader.loadClass` là `synchronized` (`app/classloader/MIDletClassLoader.java:152`). Adapter cache mọi
  `Method`. Sau khi bind, mọi lời gọi chỉ là `Method.invoke` trên handle đã cache, không còn `loadClass`.
- Hook có thêm `public static int api()`. Bản hiện tại không có hàm này, nên adapter coi là API 1 và dùng đường cũ
  (`snapshot`, `post`, lệnh `mod` trong hàng FIFO, đọc theo nhịp 1 s). API 2 là hợp đồng dưới đây. Nhờ vậy manager mới vẫn
  chạy được với `game.jar` cũ. Một release sau thì bỏ đường API 1 (câu hỏi mở 6).
- Lỗi reflection (`ReflectiveOperationException`, `LinkageError`, `IllegalAccessError`) không bị nuốt thành `false` như
  hiện nay (`slot/GameLink.java:41-43`). Adapter chuyển slot sang trạng thái "liên kết hỏng" có lý do, và UI hiện trạng thái
  lỗi (mục 3.7). Đây chính là kiểu lỗi của sự cố beta-2: manager không gửi được nhóm mod mà không ai thấy.
- Ở bản dev (`-Dnro.perf=true`), adapter kiểm `SwingUtilities.isEventDispatchThread()` và ghi cảnh báo kèm stack nếu bị gọi
  từ EDT.

Hợp đồng API 2 của `nro.ManagerHook` (mọi kiểu là `java.*`, không lambda, không generic):

| Hàm | Ai gọi, luồng nào | Việc |
|---|---|---|
| `int api()` | manager, luồng lõi | trả `2` |
| `void setNotifier(Runnable r)` | manager, khi bind | hook giữ `r` trong trường `volatile`. Sau mỗi lần công bố snapshot, hook gọi `r.run()` trên luồng game, trong `try/catch Throwable`. |
| `Hashtable snapshot()` | manager, luồng lõi | phần **nhanh**: khoảng 30–40 khoá đổi thường xuyên (mục 2.5), cùng `slowVer`, `modVer`, `modAck`, `modAckNanos`, `stopId` |
| `Hashtable slow()` | manager, chỉ khi `slowVer` đổi | phần **chậm**: `items`, `maps`, `skillset`, `mobtypes`, `mod.*` hiện tại, `bag`, `bossIcons`, `modKeys` |
| `void setDesired(long ver, String[] kv, long nanos)` | manager, luồng lệnh | ghi thanh ghi mong muốn (mục 2.4). Không xếp hàng. |
| `void requestStop(long id)` | manager, luồng lệnh | ghi cờ dừng (mục 2.4). Không xếp hàng. |
| `void post(String[] cmd)`, `void cancel()`, `void setVisible(boolean)` | giữ nguyên | các lệnh còn lại (`login`, `download`, `offline`, `goto`, `act ...`, `stash`, `travel`, `owners`) vẫn đi hàng FIFO |
| `icon`, `setIconDir`, `takeFreshIcons` | giữ nguyên | đường icon |

Quy tắc của `Runnable` được tiêm:

- `Runnable` là `java.lang.Runnable`, nạp bởi classloader cha. Game chỉ thấy interface này, không thấy lớp `dev.taipt.*`
  cài nó, nên không có hai bản class khác classloader.
- Bản cài của manager **không bao giờ chặn**: nó chỉ gọi `ConcurrentLinkedQueue.offer(slotId)` rồi
  `LockSupport.unpark(luồng lõi)` (hoặc `offer` vào một hàng đợi không giới hạn). Không khoá, không I/O, không Swing.
  Điểm đo 15 giữ ngưỡng 50 µs.
- Hook gọi nó tối đa một lần mỗi lần công bố, tức tối đa 4 lần/s cộng các lần công bố ngay vì sự kiện.

Vòng đời adapter: một `Method` đã cache giữ tham chiếu tới `MIDletClassLoader` của nó, và mỗi classloader mang toàn bộ
class, static và metaspace của một bản game (survey B5). Vì vậy adapter và mọi handle của nó bị bỏ ngay khi
`SlotStateListener.onState` báo slot về `EMPTY` hoặc báo một classloader mới. Notifier được tiêm mang theo classloader mà nó
được bind; luồng lõi bỏ qua tin báo từ một classloader cũ (luồng game cũ có thể còn tick vài khung trước khi dừng hẳn).

Quy tắc classloader (bài học của sự cố beta-2, commit `d3b9823`):

- Giữ nguyên các tiền tố nạp từ cha trong `MIDletClassLoader.classLoadByParent`
  (`app/classloader/MIDletClassLoader.java:232-247`): `java.`, `sun.reflect.`, `jdk.internal.`, `javax.`, `org.microemu.`,
  `emu.`. Mọi thay đổi ở hàm này phải đi kèm test dưới đây.
- Thêm `ReflectionBoundaryTest` (manager test): dựng một `MIDletClassLoader` trên `perfstub.jar`, bind adapter, rồi gọi mỗi
  hàm của hợp đồng 200 lần. Chạy với `-Dsun.reflect.noInflation=true` để ép JDK sinh accessor ngay từ lần gọi đầu (đường
  đã gây `IllegalAccessError` trên Java 9–17). Chạy trên Java 8, 11, 17 và 21 bằng Gradle toolchain nếu máy có các JDK đó.
  Thiếu JDK nào thì test báo bỏ qua, không báo xanh giả.
- `java.lang.invoke.MethodHandle` có từ Java 8 và có thể tránh đường accessor sinh ra. Đây chỉ là **phương án cần kiểm** bằng
  chính test trên, không phải cách sửa chắc chắn. Chỉ đổi sang `MethodHandle` nếu test cho thấy lợi ích (tốc độ hoặc độ ổn
  định) trên cả bốn phiên bản Java.

### 2.4. Kênh lệnh: trạng thái mong muốn có phiên bản

**Thanh ghi mong muốn (cài đặt mod).** Thay lệnh `{"mod", k1, v1, ...}` trong hàng FIFO.

- Manager giữ cho mỗi tài khoản một bản mong muốn: toàn bộ key mà nhóm của tài khoản đang quản lý, cùng một phiên bản `ver`
  lấy từ một `AtomicLong` chung của manager (tăng dần, không lặp lại trong một lần chạy).
- `setDesired(ver, kv, nanos)` gán một mảng `Object[] {Long ver, String[] kv, Long nanos}` vào trường `volatile desired`
  của hook. Không khoá, không xếp hàng. Ghi đè bản cũ nếu hook chưa kịp áp: chỉ bản mới nhất có nghĩa.
- Ở mỗi tick, nếu `desired.ver != appliedVer` và game đang trong game (`ManagerHook.inGame()`):
  1. So từng cặp trong `kv` với giá trị **đang có trong game**, đọc bằng `ModControl.get(key)` (hàm này trả đúng dạng mà
     `set` nhận, `hook/control/ModControl.java:31-45`). Chỉ gọi `ModControl.set` cho key có giá trị khác. Lý do: `ModFlags`
     ghi một file RMS cho mỗi key (`hook/control/ModFlags.java:59`, `:92`, `:100-117`), nên áp lại toàn bộ 90 key là ghi
     gần trăm file mỗi lần bấm. So với giá trị thật thay vì với một bảng "đã áp" vì ba lẽ: sau khi dừng khẩn cấp, sau khi một
     bộ máy tự tắt (`ModStatus` "Đã tự tắt") hoặc khi một key bị đổi trong game, giá trị thật đã khác bản mong muốn, nên lần
     áp kế tiếp đặt lại đúng như `sendMods` hiện nay (gửi mọi key mỗi lần áp). Không cần trạng thái thêm nào. Chi phí: 90 lần
     `get`, mỗi lần dò tối đa 11 mảng `KEYS`, ước dưới 1 ms; điểm đo 14 kiểm lại.
  2. Ghi kết quả từng key (`ok`, `need:<lý do>`, `err:<lý do>`, như `ModControl.set` trả về) vào `modAck`, đặt
     `appliedVer = ver`, `modAckNanos = nanos`.
  3. Công bố phần nhanh của snapshot ngay trong tick đó và gọi notifier.
- Lặp lại (idempotent): gửi lại cùng `ver` không làm gì. Gửi `ver` mới với cùng giá trị thì phần chênh rỗng; hook vẫn ack
  ngay, nên manager luôn nhận được xác nhận.
- Game chưa vào trong game thì thanh ghi chỉ nằm đó. Nó không chặn lệnh nào khác, khác với lệnh `mod` hiện tại. Ở tick
  đầu tiên trong game, hook áp và ack. Classloader mới (đăng nhập lại là một bản game mới, MODS.md mục 2.1) bắt đầu với
  `appliedVer = 0`, nên lần áp đầu luôn chạy. Điều này giữ đúng hành vi hiện nay "áp lại sau mỗi lần đăng nhập".
- Key chỉ của manager (`mapgoal`, `mapcs194`, `mapcs193`, `bossscan`, `autologin`, `pickhist`) không xuống hook. Luồng
  lõi áp chúng và ack ngay trong manager.
- Gom lô: một lần bấm tạo một `ApplyBatch` gồm danh sách tài khoản và phiên bản tương ứng. Luồng lệnh ghi thanh ghi của mọi
  slot trong một vòng lặp, không `sleep`, không chờ slot nào.
- `ApplyTracker` (manager) giữ `{batchId, t0Nanos, ver theo tài khoản, trạng thái theo tài khoản}`. Trạng thái của mỗi tài
  khoản: `đang gửi` → `chờ vào game` hoặc `đã áp` / `đã áp có cảnh báo` (có `need:`) / `lỗi` (có `err:`) / `chưa xác nhận`
  (đang trong game mà quá 3 s chưa có ack). UI hiện "Đã áp n/m slot" từ đây (mục 3.4).

**Dừng khẩn cấp (FEATURES C24, P1.10).** Ngoài băng, theo mẫu `ManagerHook.setVisible` (không xếp hàng,
`ManagerHook.java:333-336`).

- `requestStop(id)` gán `volatile long stopId`. Ở đầu tick, trước mọi việc khác (kể cả hàng lệnh), nếu `stopId != stoppedId`
  thì hook dừng theo FEATURES mục 2.15: nhả mọi chủ của Body (khi chưa có Body thì tắt `FarmEngine`, `EventHunter`, Go
  back đang chạy, TripLock), tắt mọi key bật/tắt **trong phiên** mà không ghi đè nhóm và không ghi RMS, rồi đặt
  `stoppedId = id` và công bố ngay.
- Dừng không chờ lệnh đăng nhập, không chờ luồng lõi, không chờ EDT. Nó ack cả khi slot chưa vào trong game (ở đó không có
  gì để dừng, ack ngay). Manager đồng thời gọi `cancel()` cho slot đang đăng nhập nếu người dùng chọn "Dừng cả đăng nhập".
- Không có phím tắt trong game (nguyên tắc 6). Phím tắt chỉ có trong cửa sổ manager (mục 3.3).
- **Manager giữ trạng thái dừng**, không chỉ hook. Auto login bật sẵn, nên sau "Dừng tất cả", một lần rớt mạng dẫn tới đăng
  nhập lại, tức một classloader mới và một lần áp nhóm: Tàn sát sẽ chạy lại mà người dùng không đồng ý. Vì vậy luồng lõi giữ
  cờ `stopped` cho từng tài khoản. Khi cờ đang bật:
  - đăng nhập lại (bằng tay hay auto login) không đẩy nhóm xuống slot; thanh ghi mong muốn chỉ chứa key bật/tắt ở trạng
    thái tắt;
  - Go back, Rà boss, `mapgoal` không gửi lệnh cho tài khoản đó;
  - "Lưu và áp dụng" vẫn lưu nhóm, nhưng với tài khoản đang dừng thì không áp mà hiện "Đang dừng · bấm Tiếp tục để áp".
- Chỉ "Tiếp tục" xoá cờ `stopped`. Nó tạo một phiên bản mong muốn mới cho các tài khoản đó và hook áp như bình thường. Bước
  này đi qua cùng kiểm tra bậc tiêu tài nguyên như "Lưu và áp dụng".

**Lệnh khác** (`login`, `goto`, `act ...`, `stash`, `travel`) vẫn đi hàng FIFO của hook, giữ đúng thứ tự người dùng gửi.
Chặn đầu hàng chính hiện nay là lệnh `mod` (survey B1, "Rủi ro đã thấy"); lệnh này ra khỏi hàng ở API 2. Mỗi lần đăng nhập
lại cũng là một hàng mới (static của classloader mới). Vì vậy không đổi thứ tự hàng FIFO. Chỉ với manager hoặc game API 1,
lệnh `mod` cũ vẫn chặn như hiện nay và vẫn được gỡ bằng `cancel()` trước khi đăng nhập lại
(`slot/SlotController.java:1152`, `:1214`).

### 2.5. Snapshot: nhanh, chậm, đẩy

Phía hook (class version 49):

- **Phần nhanh** gồm khoá chung (`screen`, `connected`, `server`, `seq`, `pending`, `error`, `dialog`, `percent`) và trạng
  thái trong game đổi thường xuyên: map, khu, toạ độ, HP/KI, captcha, thể lực, `report(h)` của các bộ máy đang chạy
  (`farm.*`, `event.*`), `stats` của sư phụ và đệ, `spend.*`, cảnh báo, các khoá ack (`modVer`, `modAck`, `modAckNanos`,
  `stopId`). Khoảng 30–40 khoá.
- **Phần chậm** gồm các chuỗi lớn và ít đổi (survey B1): `items`, `maps`, `skillset`, `mobtypes`, `bossIcons`, `mod.*`,
  `modKeys`, `bag`, `picks`. Mỗi phần có cờ "bẩn" hoặc so kích thước như cache hiện có (`hook/item/ItemCatalog.java:26-49`).
  Khi có phần đổi, hook dựng `Hashtable` chậm mới và tăng `slowVer`.
- **Khi nào dựng phần nhanh.** Mỗi tick, hook tính một chữ ký rẻ từ vài số nguyên (màn hình, map, khu, HP, KI, `seq`, các bộ
  đếm của bộ máy đang chạy, số cảnh báo). Chữ ký đổi và đã qua 250 ms từ lần công bố trước thì dựng và công bố. Các trường
  hợp sau công bố **ngay** trong tick: ack mod, ack dừng, đổi màn hình, mất kết nối, captcha, lệnh FIFO vừa xong (giữ
  `lastSnapshotAt = 0` như `ManagerHook.java:204-208`). Không đổi gì thì không dựng: slot rảnh tốn gần 0.
- Khi FEATURES P1.1 (EventBus) có, chữ ký được thay bằng cờ do sự kiện đặt. Trước đó, chữ ký là đủ và không phụ thuộc P1.1.
- Mỗi `Hashtable` sau khi gán vào trường `volatile` thì **không bao giờ bị sửa** nữa. Manager đọc không cần khoá.
- `players` và `bosses` (duyệt `GameScr.vCharInMap`, `ManagerHook.java:787-807`) nằm ở phần nhanh nhưng chỉ dựng lại khi số
  người hoặc danh sách id đổi.

Phía manager (luồng lõi, `link.Ingest`):

- Luồng lõi chờ trên hàng đợi id slot do notifier đẩy vào, cộng một hẹn giờ 1 s cho các việc theo thời gian (hết hạn đăng
  nhập 45 s, thử lại auto login, Rà boss 15 s).
- Mỗi id: đọc `snapshot()`. Nếu `slowVer` khác lần trước thì đọc thêm `slow()`. Không chép `Hashtable` sang `HashMap` bằng
  `String.valueOf` từng cặp như hiện nay (`slot/GameLink.java:36-39`): giá trị đã là `String`, nên `SlotInfo` đọc thẳng từ
  bảng bất biến.
- Dựng `SlotInfo` mới (bất biến) và so từng trường với bản trước để ra `SlotDelta` (tập trường đổi). Bỏ `summary()` dựng
  chuỗi mỗi lần so (`slot/SlotInfo.java:203-205`).
- Các lời gọi `learn` / `see` (`SkillNames`, `MapNames`, `MobNames`, `ItemNames`, `BossNames`) chỉ chạy khi phần chậm đổi.
  Riêng `ItemNames.seeGround` có ghi file: nó đẩy việc ghi sang `manager-io`.
- Máy trạng thái phiên (`advance`), auto login, Go back, Rà boss, `shareOwners` chạy ngay sau đó trên cùng luồng lõi, với
  dữ liệu mới. `scheduleRetry` bỏ `Thread.sleep(300)` (`slot/SlotController.java:1155`) và thay bằng một việc hẹn giờ.
- Nếu `modVer` đổi: cập nhật `ApplyTracker` và `ModStatus.compute`, rồi đẩy ack lên EDT ngay (mục 2.6).

Với hook API 1 (game cũ), luồng lõi đọc theo nhịp 1 s như hiện tại, nhưng vẫn không có `invokeAndWait`.

### 2.6. Cập nhật UI: gom bằng một bộ hẹn giờ, ack đi thẳng

- `ui.UiPump` giữ một `ConcurrentHashMap<Integer, SlotDelta>` (delta mới nhất mỗi slot, gộp các trường đổi) và một
  `AtomicBoolean scheduled`.
- Khi luồng lõi có delta: gộp vào map. Nếu `scheduled` đang `false` thì đặt `true` và khởi động một `javax.swing.Timer`
  **một lần** với trễ 33 ms. Timer không lặp: không có thay đổi thì không có sự kiện EDT nào. Tối đa khoảng 30 lần vẽ mỗi
  giây khi mọi slot cùng đổi.
- Khi timer chạy (trên EDT): lấy hết delta, cập nhật mô hình bảng và thẻ, rồi gọi `fireTableRowsUpdated(r, r)` cho đúng các
  hàng đổi. Chỉ khi thêm hoặc bớt hàng mới dùng `fireTableRowsInserted` / `Deleted`. Không còn `fireTableDataChanged` theo
  nhịp, nên lựa chọn hàng và ô đang sửa được giữ (survey B9.4).
- **Đường gấp**: ack mod, kết quả dừng, captcha, mất kết nối, lỗi liên kết. Luồng lõi gọi `SwingUtilities.invokeLater`
  ngay, không qua timer 33 ms. Việc trên EDT cho một ack chỉ là cập nhật một ô và một nhãn trạng thái.
- Mô hình bảng chỉ đọc dữ liệu đã chuẩn bị sẵn (chuỗi hiển thị dựng trên luồng lõi). Renderer không tính, không đọc file,
  không gọi reflection.
- Huy hiệu ở emulator (`SlotView.setBadge`, `client-ui.md` mục 3.5.3) được gọi từ luồng lõi khi các trường của huy hiệu đổi,
  không theo nhịp.

### 2.7. Bố trí luồng

| Luồng | Loại | Việc | Không được làm |
|---|---|---|---|
| EDT | Swing | vẽ, nhận thao tác, áp delta | I/O, reflection, giải mã ảnh, `System.gc()`, chờ bất kỳ luồng nào |
| `manager-core` | `ScheduledExecutorService` 1 luồng | bind adapter, nhận snapshot, `SlotInfo`, phiên, auto login, Go back, Rà boss, hẹn giờ | `sleep`, I/O file (đẩy sang `manager-io`), chờ EDT |
| `manager-cmd` | 1 luồng | `setDesired`, `requestStop`, `post`, `cancel` qua adapter | việc dài; nó phải luôn rảnh để lệnh của người dùng đi ngay |
| `manager-io` | 1 luồng | ghi file (nháp, nhóm, tài khoản, lịch sử nhặt, tên đã học), sao lưu | đụng mô hình UI (chỉ nhận bản chụp bất biến) |
| `manager-icons` | 1–2 luồng, hàng có giới hạn | giải mã PNG, nhập thư mục icon, `IconHarvest` | đụng Swing trực tiếp |
| Luồng game mỗi slot | của emulator | hook: áp mong muốn, dừng, dựng snapshot, gọi notifier | gọi gì có thể chặn trong notifier |
| `loadGame` | của emulator (đã có) | nạp game vào slot | — |

Lý do tách `manager-cmd` khỏi `manager-core`: lệnh của người dùng không bao giờ phải chờ một lượt xử lý của luồng lõi, kể cả
khi luồng lõi đang bind một classloader mới. Hai luồng không chia sẻ trạng thái có thể sửa: `manager-cmd` chỉ đọc
`SlotTable` và bản đồ adapter (cả hai bất biến hoặc đồng thời an toàn), còn `ApplyTracker` là lớp có khoá riêng.

`LoginOrchestrator` giữ thiết kế hiện có (giãn cách, dừng khi lỗi), nhưng `await` (`slot/LoginOrchestrator.java:37`,
`:88`) đổi từ `sleep(300)` sang chờ sự kiện "phiên đổi trạng thái" từ luồng lõi.

### 2.8. Ghi file ngoài EDT

`store.StoreWriter` là luồng ghi duy nhất (`manager-io`):

- Mỗi file có một ô "bản mới nhất". Gửi một bản chụp mới thì ghi đè bản đang chờ của file đó (ghi sau thắng).
- File nháp của nhóm mod giãn 500 ms: chỉnh liên tục chỉ tạo một lần ghi sau khi ngừng 500 ms. Lưu nhóm, lưu tài khoản và
  cài đặt ghi ngay (không giãn), nhưng vẫn trên `manager-io`.
- Giữ nguyên các đảm bảo hiện có của `ManagerStore`: ghi vào file tạm rồi đổi tên (nguyên tử), quyền `0600`, thư mục `0700`
  (DESIGN.md mục 4 và 6).
- Đóng cửa sổ hoặc thoát: `StoreWriter.flush()` chờ tối đa 2 s cho mọi bản đang chờ (gọi từ `WindowListener` và một
  shutdown hook).
- Lỗi ghi: hiện băng lỗi "Không lưu được …" có nút "Thử lại" (mục 3.7). Mô hình trong bộ nhớ vẫn đúng.
- Thứ tự với áp mod: khi bấm "Lưu và áp dụng", lệnh ghi nhóm được gửi tới `manager-io` **trước**, lệnh áp gửi tới
  `manager-cmd` ngay sau, không chờ nhau. Nếu ứng dụng sập giữa lúc đã áp mà chưa ghi xong (cửa sổ vài ms), game đang chạy
  có giá trị mới còn file vẫn là giá trị cũ. Lần đăng nhập sau, manager áp lại giá trị trong file. Manager luôn là nguồn sự
  thật; trạng thái trong slot không bao giờ được đọc ngược về để ghi đè nhóm. Người dùng mất tối đa một lần chỉnh, không có
  trạng thái lẫn lộn kéo dài.
- `ModGroupsPanel.reload()` hiện không làm gì khi có thay đổi chưa lưu (`ui/ModGroupsPanel.java:254-257`). Bản mới hiện băng
  "Dữ liệu nhóm vừa đổi từ nơi khác" với hai nút "Giữ bản đang sửa" và "Tải bản mới" (survey B9.2).

### 2.9. Icon và ảnh ngoài EDT

- `ui.IconCache` thay việc renderer gọi `ItemIcons.get` (`ui/ItemPickerDialog.java:207`, `store/ItemIcons.java:51-60`).
  Renderer chỉ hỏi cache. Chưa có thì trả placeholder vẽ sẵn và xếp việc giải mã cho `manager-icons`.
- Giải mã xong thì cache giữ ảnh (LRU khoảng 2 000 ảnh, vài MB) và chỉ `repaint` đúng ô hoặc nhãn cần ảnh đó. Không dựng lại
  thẻ (survey B3, "mỗi lô icon tải xong").
- `ItemIcons` bỏ `synchronized` toàn hàm: đọc từ `ConcurrentHashMap`, ghi file icon mới trên `manager-icons`.
- "Nhập thư mục icon…" (`ui/SettingsDialog.java:82`) chạy bằng `SwingWorker` trên `manager-icons`, có thanh tiến trình, nút
  Huỷ, và báo số file đã chép khi xong.
- "Heap và JVM…" bỏ `System.gc()` trên EDT (`ui/JvmGuide.java:23`). Số đo heap lấy từ `MemoryMXBean` trên luồng nền, không
  ép GC (ép GC dừng mọi slot).

### 2.10. Khoá vẽ màn hình emulator

Việc này thuộc `client-ui.md` mục 4.5 (ảnh sau, đổi tham chiếu dưới khoá ngắn) và giai đoạn 1 của tài liệu đó. Tài liệu này
không thiết kế lại. Manager chỉ phụ thuộc vào kết quả: chỉ số M4 (EDT chờ khoá ≤ 2 ms p95) được đo bằng điểm 11 và nằm trong
tiêu chí xong của giai đoạn 4 dưới đây. Nếu client-ui giai đoạn 1 chưa xong khi manager tới giai đoạn 4, M4 được ghi là "chờ
client-ui", không chặn các phần khác.

### 2.11. Sơ đồ tuần tự

**Lưu và áp dụng → đã áp ở mọi slot**

```mermaid
sequenceDiagram
    autonumber
    actor U as Người dùng
    participant EDT as EDT (Nhóm mod)
    participant IO as manager-io
    participant CMD as manager-cmd
    participant H as ManagerHook (luồng game, mỗi slot)
    participant CORE as manager-core
    U->>EDT: Bấm Lưu và áp dụng
    EDT->>EDT: Kiểm tra giá trị, bậc tiêu tài nguyên (hỏi nếu có key SPENDS mới bật)
    EDT->>IO: Ghi nhóm (bản chụp bất biến)
    EDT->>CMD: ApplyBatch(tài khoản, ver, t0 nanoTime)
    EDT-->>U: Nút chuyển sang Đang áp 0 trên m
    loop mỗi slot đang chạy
        CMD->>H: setDesired(ver, kv, t0) qua HookAdapter
    end
    Note over H: Tick kế tiếp, 0 tới 40 ms ở tg 60
    H->>H: So kv với ModControl.get, gọi ModControl.set cho key đổi
    H->>H: appliedVer bằng ver, dựng phần nhanh của snapshot
    H->>CORE: notifier.run() chỉ đẩy id slot vào hàng đợi
    CORE->>H: snapshot()
    CORE->>CORE: ApplyTracker và ModStatus theo modAck
    CORE->>EDT: invokeLater ack (đường gấp, không qua bộ gom)
    EDT-->>U: Đã áp n trên m slot, kèm thời gian từ t0
```

**Snapshot → bảng**

```mermaid
sequenceDiagram
    autonumber
    participant H as ManagerHook (luồng game)
    participant CORE as manager-core
    participant PUMP as UiPump
    participant EDT as EDT (bảng, thẻ)
    participant EMU as SlotView (emulator)
    H->>H: Chữ ký đổi và đã qua 250 ms, hoặc có sự kiện gấp
    H->>H: Dựng Hashtable nhanh mới, gán vào trường volatile
    H->>CORE: notifier.run()
    CORE->>H: snapshot(), thêm slow() nếu slowVer đổi
    CORE->>CORE: SlotInfo mới, so trường ra SlotDelta, chạy máy trạng thái phiên
    alt sự kiện gấp (captcha, mất kết nối, ack)
        CORE->>EDT: invokeLater ngay
    else thay đổi thường
        CORE->>PUMP: gộp delta, khởi động timer 33 ms nếu chưa chạy
        PUMP->>EDT: timer chạy một lần
    end
    EDT->>EDT: fireTableRowsUpdated đúng các hàng đổi, giữ lựa chọn
    CORE->>EMU: setBadge(slot, huy hiệu) khi trường huy hiệu đổi
```

**Dừng tất cả**

```mermaid
sequenceDiagram
    autonumber
    actor U as Người dùng
    participant EDT as EDT
    participant CMD as manager-cmd
    participant H as ManagerHook (mỗi slot)
    participant CORE as manager-core
    U->>EDT: Bấm Dừng tất cả hoặc phím tắt trong cửa sổ manager
    EDT->>CMD: StopAll(id, t0)
    loop mỗi slot đang chạy
        CMD->>H: requestStop(id)
    end
    Note over H: Đầu tick kế tiếp, trước hàng lệnh
    H->>H: Nhả chủ giữ thân, tắt key bật tắt trong phiên, không ghi RMS
    H->>CORE: notifier.run()
    CORE->>EDT: invokeLater kết quả dừng
    EDT-->>U: Đã dừng n trên m slot, nút Tiếp tục
```

## 3. Thiết kế giao diện và trải nghiệm

### 3.1. Kiến trúc thông tin

Hiện manager có hai tab (Tài khoản, Nhóm mod) và nhiều hộp thoại (survey B8). Thiết kế mới là một khung ứng dụng có thanh
điều hướng dọc bên trái với năm mục, một thanh trên cố định và một thanh trạng thái dưới:

| Mục | Phím | Nội dung | Thay cho |
|---|---|---|---|
| **Tổng quan** (màn đầu) | ⌘/Ctrl+1 | dải chỉ số, lưới hoặc bảng trạng thái mọi tài khoản đang mở, cảnh báo chưa xử lý, ngăn chi tiết bên phải | bảng slot 3 cột, "Chi tiết", `QuickViewDialog`, bảng tổng hợp nhóm (FEATURES C30) |
| **Tài khoản** | ⌘/Ctrl+2 | bảng tài khoản dày, thao tác hàng loạt, hàng đợi đăng nhập | tab Tài khoản |
| **Nhóm mod** | ⌘/Ctrl+3 | danh sách nhóm, 14 nhóm tính năng và 41 thẻ của FEATURES.md, ô tìm, bảng thay đổi trước khi lưu, mẫu, trợ giúp từng thẻ | tab Nhóm mod |
| **Nhật ký** | ⌘/Ctrl+4 | dòng sự kiện hợp nhất có lọc (tài khoản, mức, loại), cảnh báo ghim | `LogTabs` |
| **Cài đặt** | ⌘/Ctrl+5 | chung, hiển thị, emulator, dữ liệu, hiệu năng | `SettingsDialog`, `JvmGuide` |

Thanh trên (luôn thấy): tên ứng dụng, ô "Tìm hoặc gõ lệnh" (mở bảng lệnh, ⌘/Ctrl+K), chỉ báo áp dụng gần nhất, nút **Dừng
tất cả** màu đỏ, nút chế độ riêng tư (FEATURES C26), nút sáng/tối.

Thanh trạng thái dưới: số slot trong game trên tổng, số đang đăng nhập, số lỗi, heap đang dùng, kết quả thao tác gần nhất
("Đã áp 8/8 slot · 120 ms").

Quy tắc thứ bậc (skill: "Real-Time / Operations"): trạng thái và ngoại lệ lên trên, cấu hình đi sau. Người dùng mở manager
chủ yếu để biết "có gì hỏng không"; chỉ thỉnh thoảng mới sửa nhóm mod.

### 3.2. Khung dây

Các khung dưới đây dùng tên giả ("TK 1", "Tên gợi nhớ"). Không bao giờ hiện tên tài khoản hay tên nhân vật thật trong tài
liệu hoặc ảnh chụp.

**Khung ứng dụng và Tổng quan (1 280 × 760)**

```
┌──────────────────────────────────────────────────────────────────────────────────────────────┐
│ nro-mod Control Manager   [ Tìm hoặc gõ lệnh…  ⌘K ]      Đã áp 8/8 · 120 ms   [■ Dừng tất cả] ◐ ☼│
├────┬─────────────────────────────────────────────────────────────────────┬───────────────────┤
│ ▣  │ Trong game 7/8   Đang đăng nhập 1   Lỗi 0   Cảnh báo 1   TN/giờ 1,2T  │ TK 3              │
│Tổng│─────────────────────────────────────────────────────────────────────│ ● Trong game      │
│quan│ ⚠ TK 3: captcha  [Mở slot]                              [Đã xem]    │ Map 12 · Khu 5    │
│    │─────────────────────────────────────────────────────────────────────│ HP 82 %  KI 64 %  │
│ ☰  │ [Lưới | Bảng]   Lọc: [Tất cả ▾] [Nhóm ▾]                            │───────────────────│
│Tài │ ┌───────────────┐ ┌───────────────┐ ┌───────────────┐ ┌────────────┐ │ Tổng quan │ Sư phụ│
│khoản│ │● TK 1  Slot 1 │ │● TK 2  Slot 2 │ │⚠ TK 3  Slot 3 │ │◌ TK 4      │ │ Đệ │ Túi │ Nhặt  │
│    │ │Map 5 · K2     │ │Map 12 · K5    │ │Map 12 · K5    │ │Đang đăng   │ │───────────────────│
│ ◫  │ │Tàn sát 41/ph  │ │Săn sự kiện    │ │Captcha        │ │nhập 2/3    │ │ Tàn sát           │
│Nhóm│ │Mod ✓ Khớp     │ │Mod ✓ Khớp     │ │Mod ! Thiếu ĐK │ │Mod chờ     │ │  41 quái/phút     │
│ mod│ └───────────────┘ └───────────────┘ └───────────────┘ └────────────┘ │  1,1T TN/giờ      │
│    │ ┌───────────────┐ ┌───────────────┐ ┌───────────────┐ ┌────────────┐ │ Mod: Thiếu điều   │
│ ≡  │ │…              │ │…              │ │…              │ │…           │ │  kiện: tdlt hết   │
│Nhật│ └───────────────┘ └───────────────┘ └───────────────┘ └────────────┘ │  item             │
│ ký │                                                                      │ [Mở slot] [Dừng]  │
│ ⚙  │                                                                      │ [Thoát] [Nhóm ▾]  │
├────┴──────────────────────────────────────────────────────────────────────┴───────────────────┤
│ 7/8 trong game · 1 đang đăng nhập · 0 lỗi · Heap 1,1/2,0 GB · Đã áp 8/8 slot lúc 14:02:11     │
└──────────────────────────────────────────────────────────────────────────────────────────────┘
```

- Mỗi thẻ tài khoản: chấm trạng thái kèm chữ, tên gợi nhớ, slot, nơi đứng, bộ máy đang chạy với một số liệu chính, chip Mod
  (`ModStatus`) có icon và chữ. Thẻ cao cố định (khoảng 88 px), lưới tự xuống dòng.
- Chế độ **Bảng** là FEATURES C30: một hàng mỗi tài khoản, các cột TN/giờ, vàng/giờ, sức mạnh đệ, quái/phút, trạng thái mod,
  sắp xếp được. Cùng dữ liệu với lưới.
- Nhấp một thẻ: mở ngăn chi tiết bên phải (thay `QuickViewDialog`, có các tab Tổng quan, Sư phụ, Đệ, Hành trang, Lịch sử
  nhặt, Nhật ký của tài khoản). Nhấp đúp hoặc Enter: đưa slot đó lên trong cửa sổ emulator (`SlotView.requestFocus`).
- Dải cảnh báo chỉ hiện khi có cảnh báo chưa xử lý (captcha, người lạ, boss, thể lực, mất kết nối, bị người chơi đánh theo
  FEATURES C21). Mỗi cảnh báo có hành động chính và nút "Đã xem".

**Tài khoản**

```
┌──────────────────────────────────────────────────────────────────────────────────────────────┐
│ Tài khoản (12)   [ Tìm tài khoản… ⌘F ]                 [+ Thêm]  [▶ Đăng nhập tất cả]  [Dừng hàng]│
├──────────────────────────────────────────────────────────────────────────────────────────────┤
│ ☐ │ Tên gợi nhớ │ Server     │ Nhóm mod   │ Trạng thái        │ Mod          │ Slot │ Proxy  │
│ ☑ │ TK 1        │ Server A   │ Farm chính │ ● Trong game      │ ✓ Khớp       │ 1    │ —      │
│ ☑ │ TK 2        │ Server A   │ Farm chính │ ● Trong game      │ ✓ Khớp       │ 2    │ P1     │
│ ☐ │ TK 3        │ Server B   │ Up đệ      │ ◌ Đang đăng nhập  │ … chờ vào game│ 3    │ —      │
│ ☐ │ TK 4        │ Server B   │ —          │ ○ Chưa đăng nhập  │              │      │ —      │
├──────────────────────────────────────────────────────────────────────────────────────────────┤
│ Đã chọn 2:  [Đăng nhập] [Thoát] [Gán nhóm ▾] [Áp mod] [Đi tới map…] [Dừng]        [Bỏ chọn]  │
└──────────────────────────────────────────────────────────────────────────────────────────────┘
```

- Thanh công cụ chỉ còn ba nút: Thêm, **Đăng nhập tất cả** (nút chính), Dừng hàng đợi. Các việc theo tài khoản nằm ở thanh
  thao tác hàng loạt (hiện khi chọn ít nhất một hàng), menu chuột phải và bảng lệnh (survey B9.7).
- Cột "Tài khoản" (tên đăng nhập) ẩn mặc định và luôn ẩn khi bật chế độ riêng tư.
- Hàng cao 28 px ở chế độ Gọn, 34 px ở chế độ Thoáng (Cài đặt → Hiển thị).
- Tooltip trên chip Mod hiện `ModStatus.details` (survey B9.8).

**Nhóm mod**

```
┌──────────────────────────────────────────────────────────────────────────────────────────────┐
│ Nhóm mod                                                                                     │
├───────────────┬──────────────────────┬───────────────────────────────────┬───────────────────┤
│ Nhóm          │ [ Tìm tính năng… ]   │ Auto luyện tập                    │ Thay đổi (3)      │
│ ▸ Farm chính 5│ ☐ Chỉ đang quản lý   │ ┌───────────────────────────────┐ │ Tàn sát           │
│   Up đệ     2 │──────────────────────│ │▾ ☑ Tàn sát   [Bật ●]   ?      │ │   tắt → bật       │
│   Sự kiện   1 │ Auto luyện tập  3/9  │ │   Ngưỡng HP quái: [0] – [0]    │ │ Ngưỡng HP quái    │
│ [+ Nhóm mới]  │ Auto skill      1/2  │ │   Mod tự làm: chọn quái, chỗ   │ │   0 → 5 000       │
│───────────────│ Auto map        0/3  │ │   đứng, đổi mục tiêu.          │ │ Item auto bỏ      │
│ Thành viên (5)│ Auto boss       0/4  │ └───────────────────────────────┘ │   tắt → bật       │
│ TK 1 ● Khớp   │ Auto nhặt       2/4  │ ┌───────────────────────────────┐ │   [tiêu tài nguyên]│
│ TK 2 ● Khớp   │ Auto đậu thần   1/1  │ │▸ ☑ Tự đánh            [Bật ○] │ │───────────────────│
│ …             │ Cấu hình đồ hoạ 2/2  │ └───────────────────────────────┘ │ [Hoàn tác ⌘Z]     │
│               │ Cấu hình hiển thị 1/2│ ┌───────────────────────────────┐ │ [Lưu ⌘S]          │
│ Mẫu ▾         │ Auto item       0/2  │ │▸ ☐ Đổi khu khi hết quái  ─    │ │ [Lưu và áp dụng ⌘↵]│
│               │ Auto up đệ      2/7  │ └───────────────────────────────┘ │ Đã áp 5/5 · 98 ms │
│               │ … (14 nhóm)          │                                   │                   │
└───────────────┴──────────────────────┴───────────────────────────────────┴───────────────────┘
```

- Cột 1: danh sách nhóm kèm số thành viên, bảng thành viên với chip Mod của từng tài khoản, menu "Mẫu".
- Cột 2: ô tìm, lọc "chỉ đang quản lý", danh sách dọc 14 nhóm tính năng theo đúng thứ tự `ModCatalog.CATEGORIES`
  (`mod/ModCatalog.java:314-316`), mỗi nhóm kèm số thẻ đang bật trên số thẻ. Danh sách dọc thay hàng chip, nên không còn tràn
  dòng (ui-redesign.md mục 1).
- Cột 3: thẻ của nhóm đang chọn (hoặc mọi thẻ khớp ô tìm). Thẻ giữ bố cục một dòng của ui-redesign.md lượt 1 (mũi tên, Quản
  lý, tên, nhãn bậc, Bật, nút "?"). Mở ra thì thấy tuỳ chọn và phần "Mod tự làm".
- Cột 4: **bảng thay đổi** trước khi lưu (mục 3.4), Hoàn tác, Lưu, Lưu và áp dụng, kết quả áp gần nhất.
- Màn hẹp hơn 1 100 px: cột 4 thu thành một thanh dưới cùng ("3 thay đổi · Xem"), cột 1 thu thành menu thả.

### 3.3. Mẫu tương tác

**Phím tắt.** Đăng ký ở cấp cửa sổ (`JRootPane` `InputMap` `WHEN_IN_FOCUSED_WINDOW`), dùng
`Toolkit.getDefaultToolkit().getMenuShortcutKeyMask()` để ra ⌘ trên macOS và Ctrl trên Windows/Linux (Java 8 không có bản
`...MaskEx`). Mọi phím tắt gắn với cùng một `Action` của nút và mục menu tương ứng, nên trạng thái bật/tắt luôn khớp (quy tắc
"role-aware navigation" của stack desktop).

| Phím | Việc |
|---|---|
| ⌘/Ctrl+K | bảng lệnh |
| ⌘/Ctrl+1…5 | chuyển mục |
| ⌘/Ctrl+F | tìm trong mục đang mở |
| ⌘/Ctrl+N | thêm tài khoản (Tài khoản), thêm nhóm (Nhóm mod) |
| Enter / Space | mở chi tiết / bật tắt thẻ đang chọn |
| ⌘/Ctrl+S | lưu nhóm |
| ⌘/Ctrl+Enter | lưu và áp dụng |
| ⌘/Ctrl+Z, ⌘/Ctrl+Shift+Z | hoàn tác, làm lại trong nhóm đang sửa |
| ⌘/Ctrl+L | đăng nhập các tài khoản đang chọn |
| ⌘/Ctrl+Shift+. | **Dừng tất cả** (chỉ trong cửa sổ manager, không có trong game) |
| Delete | xoá mục đang chọn (có hoàn tác) |
| Esc | đóng ngăn chi tiết, bảng lệnh, hộp thoại |

Bảng phím tắt hiện được bằng ⌘/Ctrl+/ và in trong HUONG-DAN.md.

**Bảng lệnh.** Một `JWindow` không viền ở giữa cửa sổ: ô nhập và danh sách kết quả. Nguồn lệnh là `ui.shell.CommandRegistry`,
chung với nút và menu. Tìm không dấu: chuẩn hoá NFD, bỏ dấu, đổi "đ" thành "d", nên "dang nhap tk 2" khớp "Đăng nhập TK 2".
Kết quả gồm lệnh ("Áp mod cho nhóm Farm chính"), tài khoản (mở chi tiết), thẻ tính năng (nhảy tới thẻ trong Nhóm mod), mục
cài đặt. Lệnh có bậc tiêu tài nguyên vẫn qua hộp xác nhận như mọi đường khác.

**Thao tác hàng loạt.** Chọn nhiều hàng (Shift, ⌘/Ctrl, ô ☑) trong Tài khoản hoặc nhiều thẻ trong Tổng quan → thanh thao
tác hiện ở đáy. Mỗi thao tác báo kết quả theo dạng "n/m" (mục 3.4).

**Hoàn tác.**

- Trong nhóm đang sửa: ngăn xếp hoàn tác cho mọi chỉnh sửa kể từ lần lưu gần nhất. Mỗi dòng trong bảng thay đổi có nút trả
  về giá trị cũ của riêng dòng đó.
- Sau khi lưu: manager giữ 10 bản đã lưu gần nhất của mỗi nhóm (file lịch sử trong thư mục manager). "Khôi phục bản trước"
  mở bảng thay đổi giữa bản hiện tại và bản đã chọn, rồi lưu và áp như bình thường.
- Xoá tài khoản hoặc nhóm: không hỏi trước. Mục biến mất ngay, một toast "Đã xoá TK 4 · Hoàn tác" hiện 8 s. Hết 8 s mới ghi
  file. Thoát ứng dụng trong 8 s đó thì việc xoá được ghi khi flush.
- Mọi đường khôi phục có thể bật lại key bậc tiêu tài nguyên, nên đều qua hộp xác nhận ở dưới.

**Kiểm tra tại chỗ.** Giá trị ngoài miền của `ModCatalog` hiện lỗi ngay dưới ô (chữ đỏ kèm icon), không đợi bấm Lưu. Nút Lưu
mờ và ghi "2 lỗi" khi còn lỗi. Bảng thay đổi đánh dấu các dòng lỗi.

**Xác nhận chỉ khi cần.**

- **Bậc tiêu tài nguyên (`SPENDS`)**: từ 2026-11-06 không còn key nào (MODS.md mục 0.7: bật là đã xác nhận; `drop`,
  `chodau`, `hoisinh` là `CONSUMES`), nên hộp dưới đây không còn hiện; hàm kiểm tra vẫn giữ cho phần ngoài cơ chế. Trước
  đó có `drop`/`dropids` (Item auto bỏ trong hành trang) và `chodau` (FEATURES mục 2.0). Khi một lần lưu **chuyển** một trong các key này từ tắt sang bật, hoặc gán một tài khoản vào nhóm đang bật chúng, một
  hộp xác nhận liệt kê tính năng và các tài khoản bị ảnh hưởng (MODS.md mục 5.1). Mọi đường đều qua cùng một hàm kiểm tra:
  Lưu, Lưu và áp dụng, Tiếp tục sau khi dừng, áp mẫu, khôi phục bản trước, hoàn tác, thao tác hàng loạt, bảng lệnh, nhập cấu
  hình, chuyển đổi cấu hình cũ (FEATURES mục 2.16). Manager không bao giờ tự bật một key bậc này; chuyển đổi cấu hình giữ
  nguyên giá trị người dùng đã có, không thêm.
- **Bậc tiêu item (`CONSUMES`)**: chỉ có nhãn trên thẻ, không hỏi.
- **Ngoài cơ chế** (MODS.md mục 2.9, người dùng đã chốt): giữ nguyên quyết định "hỏi xác nhận một lần cho nhóm". Thay đổi
  duy nhất là gộp vào **một** hộp với phần tiêu tài nguyên: một lần lưu hiện tối đa một hộp, chia hai mục, thay vì hai
  `JOptionPane` liên tiếp như hiện nay (`ui/ModGroupsPanel.java:357-368`, survey B9.5). Nhóm đã xác nhận một giá trị ngoài cơ
  chế thì không hỏi lại giá trị đó.
- Đổi nhóm khi có thay đổi chưa lưu: không hỏi. Bản nháp của nhóm cũ được giữ (đã ghi nháp có giãn), quay lại thì còn nguyên,
  danh sách nhóm hiện dấu ● ở nhóm có nháp.
- "Đăng nhập tất cả": giữ hộp xác nhận hiện có (số tài khoản, giãn cách, cảnh báo IP; DESIGN.md mục 5), vì đó là quyết định
  của người dùng về giới hạn IP.

**Dừng khẩn cấp.** Nút đỏ "Dừng tất cả" luôn ở thanh trên. Một lần bấm, không hỏi (dừng là an toàn và đảo ngược được). Sau khi
bấm: nút đổi thành "Đã dừng 8/8 · Tiếp tục". Menu chuột phải của thẻ, hàng và nhóm có "Dừng" cho một slot hoặc cả nhóm.

**Phản hồi.** Toast cho việc không quan trọng, tự tắt sau 4 s. Băng (banner) cố định cho lỗi cần xử lý. Không có hộp thoại
chặn cho thông báo thành công. Thao tác dài (nhập icon, sao lưu, đăng nhập tất cả) có thanh tiến trình gắn với tác vụ và nút
Huỷ.

### 3.4. Phản hồi áp dụng

Đây là phản hồi quan trọng nhất của manager (survey B9.1). Trạng thái lấy từ `ApplyTracker` (mục 2.4):

| Trạng thái | Hiện ở nút và thanh trạng thái | Hiện ở hàng / thẻ tài khoản |
|---|---|---|
| Đang gửi | "Đang áp… 3/8" kèm vòng xoay nhỏ | chip Mod "… đang áp" |
| Xong hết | "Đã áp 8/8 slot · 120 ms" (xanh, icon ✓), tự mờ sau 6 s | chip "✓ Khớp" |
| Có slot chưa vào game | "Đã áp 6/8 · 2 chờ vào game" | chip "… chờ vào game", tự thành "✓" khi vào game |
| Có cảnh báo (`need:`) | "Đã áp 8/8 · 1 thiếu điều kiện" (hổ phách, icon !) | chip "! Thiếu điều kiện", tooltip ghi key và lý do |
| Có lỗi (`err:`) | "7/8 · 1 lỗi · Xem" (đỏ, icon ✕) | chip "✕ Lỗi", nhấp mở chi tiết |
| Chưa xác nhận sau 3 s | "1 slot chưa xác nhận · Thử lại" | chip "? Chưa xác nhận" |
| Liên kết hỏng | băng đỏ "Không gửi được tới slot 3 (liên kết hỏng)" | chip "✕ Liên kết" |

Nhấp vào dòng kết quả mở danh sách từng tài khoản và từng key. Thời gian hiện ra là số đo thật của điểm 13, không phải ước
lượng.

### 3.5. Hệ thống hình ảnh

**Look and feel.** Giữ FlatLaf. Bản 3.5.4 đã đóng gói trong `manager.jar` (`src/manager/build.gradle`, Apache 2.0), chạy
được trên Java 8, có trên Maven Central (`com.formdev:flatlaf`). Không cần đổi thư viện. Việc cần làm:

- Đặt token trong hai lớp look and feel riêng `ui.theme.NroLight extends FlatLightLaf` và `ui.theme.NroDark extends
  FlatDarkLaf`, mỗi lớp có file `NroLight.properties` / `NroDark.properties` cùng tên, cùng gói. FlatLaf tự nạp file
  properties trùng tên lớp look and feel (cũng là cách `FlatLaf.registerCustomDefaultsSource` tìm file, vốn theo tên lớp
  như `FlatLightLaf.properties`). Màu viết trong `ui/Theme.java` chuyển vào các file này; `Theme` chỉ còn đọc `UIManager`.
- Nâng FlatLaf lên dòng 3.6 / 3.7 là tuỳ chọn, chỉ làm sau khi kiểm build Java 8 và chạy thử trên Java 21 (câu hỏi mở 2).
- `flatlaf-extras` (`FlatSVGIcon`) cần thư viện JSVG. Chưa kiểm phiên bản Java tối thiểu của JSVG so với ràng buộc Java 8
  của manager. Cho tới khi kiểm xong, giữ icon vẽ bằng Java2D trong `ui/Icons.java` (đã đổi màu theo theme, nét ở HiDPI) và
  mở rộng bộ icon ở đó.

**Token màu.** Lấy từ design system của skill (dark ops: chạy xanh lá, lỗi đỏ, chờ hổ phách) và giữ nút chính màu cam đã có
(ui-redesign.md mục 4). Mọi cặp chữ/nền phải đạt ≥ 4,5:1, kiểm bằng `ThemeContrastTest` tính tỉ lệ WCAG cho từng cặp ở cả hai
chế độ. Các giá trị dưới đây là đề xuất; test quyết định.

| Token | Sáng | Tối | Dùng cho |
|---|---|---|---|
| `bg` | `#F8FAFC` | `#0F172A` | nền cửa sổ |
| `surface` | `#FFFFFF` | `#1E293B` | thẻ, bảng, ngăn |
| `surfaceRaised` | `#F1F5F9` | `#273449` | hàng đang chọn, thanh trên |
| `border` | `#E2E8F0` | `#334155` | đường kẻ |
| `text` | `#0F172A` | `#F1F5F9` | chữ chính |
| `textMuted` | `#475569` | `#94A3B8` | chữ phụ |
| `accent` | `#C2410C` | `#FB923C` | nút chính, focus, liên kết |
| `onAccent` | `#FFFFFF` | `#0F172A` | chữ trên nút chính |
| `ok` | `#15803D` | `#4ADE80` | trong game, đã áp |
| `warn` | `#B45309` | `#FBBF24` | chờ, thiếu điều kiện, tiêu item |
| `danger` | `#B91C1C` | `#F87171` | lỗi, mất kết nối, tiêu tài nguyên, nút Dừng |
| `info` | `#1D4ED8` | `#60A5FA` | đang làm (đăng nhập, đang áp) |

Màu trạng thái không bao giờ đứng một mình: luôn có icon hình khác nhau (● ✓ ! ✕ … ?) và chữ.

**Chữ.**

- Cỡ nền 13 px cho giao diện dày trên desktop (chuẩn của ứng dụng desktop macOS/Windows; quy tắc 16 px của skill dành cho
  web và điện thoại). Thang: 11 (chú thích), 12 (phụ, nhãn bảng), 13 (thân), 15 (tiêu đề mục), 18 (tiêu đề màn), 22 (số
  KPI). Cỡ chữ nhân theo `flatlaf.uiScale` ở Cài đặt → Hiển thị (90 %, 100 %, 115 %, 130 %).
- Font: mặc định font hệ thống qua FlatLaf (San Francisco trên macOS, Segoe UI trên Windows), cả hai đủ dấu tiếng Việt. Trên
  Linux, font hệ thống không chắc đủ dấu. Phương án: đóng gói Inter (giấy phép OFL, có artifact `flatlaf-fonts-inter`) và
  JetBrains Mono cho cột số. Chốt cùng câu hỏi mở 7 của `client-ui.md` để emulator và manager dùng chung một lựa chọn (câu
  hỏi mở 3).
- `FontCoverageTest`: với font được chọn, `Font.canDisplayUpTo` trên chuỗi có dấu chồng ("Đặng ặ ỗ ữ ỹ Ỷ ậ ẫ") phải trả
  `-1`. Chạy cho mọi font đóng gói và font hệ thống của máy chạy test.
- Số liệu trong bảng căn phải, dùng font chữ số đều bề rộng để cột không nhảy khi giá trị đổi.

**Icon.** Một bộ icon nét (stroke 1,5 px ở 16 px) vẽ trong `ui/Icons.java`, đổi màu theo token. Bỏ các ký tự đang dùng làm
icon (☾/☀ ở nút sáng/tối, ● ở dấu chưa lưu) vì chúng phụ thuộc font. Mọi nút chỉ có icon phải có tooltip và tên truy cập.

**Mật độ và chuyển động.** Khoảng cách theo thang 4/8/12/16 đã có. Chuyển động tối thiểu: ô có giá trị vừa đổi nhạt dần nền
`surfaceRaised` trong 300 ms; viền ô captcha nhấp nháy 1 Hz. Cài đặt "Giảm chuyển động" tắt cả hai (Swing không đọc được cài
đặt hệ điều hành).

### 3.6. Làm quen lần đầu

- **Trình hướng dẫn lần đầu** khi chưa có tài khoản nào, ba bước, bỏ qua được, mở lại được từ bảng lệnh ("Hướng dẫn bắt đầu"):
  1. **Thêm tài khoản**: tên gợi nhớ, tài khoản, mật khẩu, server (danh sách server lần cuối nhận được, chưa có thì danh sách
     cứng; DESIGN.md mục 5), proxy tuỳ chọn. Một dòng giải thích nơi lưu (file `0600` ngoài repo).
  2. **Chọn nhóm mod**: tạo nhóm từ mẫu "Bắt đầu an toàn" (chỉ thẻ bậc an toàn với mặc định của catalog; không thẻ tiêu item
     hay tiêu tài nguyên nào bật) hoặc bỏ qua.
  3. **Đăng nhập**: nút đăng nhập và một hình nhỏ chỉ cửa sổ emulator, nơi slot sẽ hiện.
- Sau trình hướng dẫn, Tổng quan có một thẻ "Bắt đầu" với ba mục đánh dấu, tự ẩn khi đủ ba.
- Mỗi thẻ tính năng có nút "?" mở bóng trợ giúp: "Bạn chọn" (phần thành setting), "Mod tự làm" (chiến lược), bậc và nhãn
  ngoài cơ chế nếu có. Nội dung lấy từ mô tả trong `ModCatalog`, viết theo FEATURES.md. Thẻ chưa làm hiện mờ với nhãn "chưa
  làm", không có công tắc (enhance-plan.md mục 1).
- Mẫu ("Bắt đầu an toàn", "Up đệ", "Săn sự kiện") chỉ là nhóm dựng sẵn. Áp mẫu vào nhóm luôn qua bảng thay đổi, không bật key
  tiêu tài nguyên nào.

### 3.7. Trạng thái trống và trạng thái lỗi

| Nơi | Trạng thái trống |
|---|---|
| Tổng quan, chưa có tài khoản | "Chưa có tài khoản nào" và nút "Thêm tài khoản" mở trình hướng dẫn |
| Tổng quan, có tài khoản nhưng chưa mở slot nào | "Chưa tài khoản nào đang chạy" và nút "Đăng nhập tất cả" |
| Ngăn chi tiết, tài khoản không ở trong game | "TK 4 chưa vào game. Chỉ số, đệ và hành trang hiện khi vào game." kèm nút "Đăng nhập" (survey B9.11) |
| Nhóm mod, chưa có nhóm | "Nhóm mod gom cài đặt cho nhiều tài khoản" và nút "Tạo nhóm từ mẫu" |
| Nhóm mod, ô tìm không khớp | "Không có tính năng nào khớp …" và nút "Xoá tìm kiếm" |
| Nhật ký trống | "Chưa có sự kiện. Đăng nhập, áp mod, cảnh báo sẽ hiện ở đây." |

| Lỗi | Cách hiện | Hành động |
|---|---|---|
| Liên kết hỏng (reflection) | chip đỏ trên tài khoản, băng đỏ có lý do kỹ thuật thu gọn | "Nạp lại slot", "Sao chép chi tiết lỗi" |
| `game.jar` cũ (hook API 1) | băng hổ phách "Game bản cũ: cập nhật chậm hơn" | "Mở hướng dẫn cập nhật" |
| Không lưu được file | băng đỏ "Không lưu được nhóm Farm chính: …" | "Thử lại", "Mở thư mục" |
| Đăng nhập lỗi (sai mật khẩu, server đầy, quá 45 s) | chip đỏ kèm lý do trong hàng, dòng nhật ký | "Thử lại", "Sửa tài khoản" |
| Captcha | cảnh báo ghim, ô slot ở emulator nhấp nháy, cửa sổ emulator lên trước | "Mở slot" |
| Mất kết nối | chip đỏ, đếm ngược lần thử lại nếu bật Auto login | "Đăng nhập ngay", "Huỷ thử lại" |
| Ack quá 3 s | chip "? Chưa xác nhận" | "Gửi lại" (phiên bản mới, cùng giá trị) |

Mọi thông báo lỗi nói điều gì xảy ra, ở tài khoản nào, và làm gì tiếp. Chi tiết kỹ thuật (stack, tên lớp) nằm sau nút "Chi
tiết", không ở dòng chính.

### 3.8. Khả năng truy cập

- Tương phản ≥ 4,5:1 cho chữ thường, ≥ 3:1 cho viền điều khiển và icon trạng thái (`ThemeContrastTest`).
- Không dùng màu làm tín hiệu duy nhất (mục 3.5).
- Mọi thao tác làm được bằng bàn phím. Thứ tự Tab theo bố cục trái sang phải, trên xuống dưới. Vòng focus của FlatLaf luôn
  thấy (`Component.focusWidth` ≥ 2), không tắt ở bất kỳ điều khiển nào.
- Nút chỉ có icon có `getAccessibleContext().setAccessibleName(...)` và tooltip. Chip trạng thái có tên truy cập là chữ đầy
  đủ ("Mod: thiếu điều kiện, tdlt hết item").
- Cỡ chữ chỉnh được (mục 3.5). Không nhấp nháy nhanh hơn 3 lần/s.
- Hỗ trợ đọc màn hình của Swing trên macOS còn hạn chế (Java Access Bridge chỉ có trên Windows). Đây là giới hạn đã biết, ghi
  trong HUONG-DAN.md.

### 3.9. Gắn với cửa sổ emulator

Dùng giao diện `SlotView` / `SlotViewListener` của `client-ui.md` mục 3.5.3:

- Luồng lõi gọi `SlotView.setBadge(slot, badge)` khi trạng thái, nơi đứng, HP hoặc số cảnh báo đổi. `badge.alias` là tên gợi
  nhớ. Chế độ riêng tư bật thì alias thành "Slot n".
- Chọn tài khoản trong manager (Tổng quan, Tài khoản, Nhật ký) → `SlotView.requestFocus(slot, false)`. Nhấp đúp →
  `requestFocus(slot, true)` đưa cửa sổ emulator lên trước.
- Nhấp ô slot trong emulator → `onFocus(slot)` → manager chọn đúng hàng và thẻ, mở ngăn chi tiết nếu đang mở.
- Captcha → `requestFocus(slot, true)` và cảnh báo ghim (survey B9.10).
- `onVisibility` thay việc manager tự đọc `isShowing()` (đã có từ giai đoạn 1 qua `SlotStateListener`, mục 2.2).
- Preset độ phân giải và chế độ "mịn" nằm ở Cài đặt → Emulator, gửi qua `SlotView.setPreset` / `setDisplay`.
- Hai cửa sổ vẫn riêng. Lệnh "Xếp cạnh nhau" (bảng lệnh và menu Xem) đặt manager và emulator chia đôi màn hình. Vị trí và kích
  thước cửa sổ được nhớ trong `ui.properties`.

## 4. Thay đổi code theo module

Ràng buộc: manager build `options.release = 8` (`build.gradle:16`). Được dùng lambda; không dùng `List.of`, `var`,
`java.util.concurrent.Flow`, `...MaskEx`. Hook và `:perfstub` là class version 49: không lambda, không generic, dùng
`Vector` / `Hashtable`, lớp lồng thay lambda.

### 4.1. Hook (`src/dragonboy252/manager/nro/`, class version 49)

| File | Việc |
|---|---|
| `ManagerHook.java` | thêm `api()`, `setNotifier(Runnable)`, `setDesired(long, String[], long)`, `requestStop(long)`, `slow()`. Đầu `tick()`: kiểm dừng trước mọi việc. Sau hàng lệnh: áp mong muốn. Tách `buildSnapshot` thành phần nhanh và chậm, chữ ký rẻ, công bố có điều kiện, gọi notifier. Hàng FIFO giữ nguyên thứ tự. Giữ lệnh `mod` một release để tương thích manager cũ. |
| `hook/control/ModApplier.java` (mới) | so mong muốn với `ModControl.get`, áp phần chênh qua `ModControl.set`, dựng chuỗi `modAck` |
| `hook/control/StopSwitch.java` (mới) | tắt key bật/tắt trong phiên không ghi RMS; gọi Body khi P1.2 có |
| `hook/core/Perf.java` (mới) | bộ đếm `[perf]`, tắt mặc định |
| `src/dragonboy252/manager-test/` | `ModApplierTest` (phần chênh so với giá trị thật, idempotent, ack khi chênh rỗng, sau dừng thì áp lại đặt lại key đã tắt), `StopSwitchTest`, `SnapshotSignatureTest` |

### 4.2. Emulator (`src/taipt-emulator/java/org/microemu/`)

| File | Việc |
|---|---|
| `app/ui/swing/SlotStateListener.java` (mới) | `onState`, `onVisibility` (mục 2.2); `client-ui.md` giai đoạn 4 mở rộng thành `SlotViewListener` |
| `app/ui/swing/EmulatorSlotPanel.java` | gọi `onState` khi đổi trạng thái và khi tạo classloader |
| `app/ui/swing/MultiScreenPanel.java` | đăng ký listener, gọi `onVisibility` khi đổi tab hoặc lưới |
| `app/classloader/MIDletClassLoader.java` | không đổi; bị khoá bởi `ReflectionBoundaryTest` |
| `app/ui/swing/SwingDisplayComponent.java` | ảnh sau theo `client-ui.md` mục 4.5 (việc của tài liệu đó) |

### 4.3. Manager (`src/manager/java/dev/taipt/manager/`)

| Gói / file | Việc |
|---|---|
| `link/HookAdapter.java` (mới) | thay `slot/GameLink.java` (xoá): bind một lần, cache `Method`, API 1/2, lỗi thành trạng thái "liên kết hỏng" |
| `link/SlotRegistry.java` (mới) | cài `SlotStateListener`, giữ `SlotTable` bất biến |
| `link/Ingest.java` (mới) | đọc snapshot khi được báo, `SlotInfo`, `SlotDelta`, phần chậm theo `slowVer` |
| `link/CommandChannel.java` (mới) | luồng `manager-cmd`: `setDesired`, `requestStop`, `post`, `cancel` |
| `link/ApplyTracker.java` (mới) | lô áp, phiên bản theo tài khoản, trạng thái, số đo điểm 13 |
| `slot/SlotController.java` | tách: vòng `poll` bỏ; phần phiên, auto login, Go back, Rà boss chạy trên `manager-core` theo sự kiện và hẹn giờ; bỏ `invokeAndWait`, `Thread.sleep(300)`; `applyMods` dùng `CommandChannel` |
| `slot/SlotInfo.java` | đọc thẳng từ `Hashtable` bất biến; bỏ `summary()` khi so; thêm hàm so trường ra `SlotDelta` |
| `slot/LoginOrchestrator.java` | `await` chờ sự kiện thay `sleep(300)` |
| `store/StoreWriter.java` (mới) | luồng `manager-io`, giãn, ghi nguyên tử, flush khi thoát |
| `store/ManagerStore.java` | mọi `save*` đi qua `StoreWriter`; thêm lịch sử 10 bản mỗi nhóm |
| `store/ItemIcons.java`, `store/ItemNames.java` | bỏ khoá toàn hàm; ghi file qua `manager-io` / `manager-icons` |
| `perf/Perf.java` (mới) | bộ đếm, cổng điều khiển cho bộ đo khi `-Dnro.perf=true` |
| `ui/shell/AppShell.java`, `NavRail.java`, `TopBar.java`, `StatusBar.java` (mới) | khung ứng dụng; thay phần khung của `ui/ManagerWindow.java` và `ui/Banner.java` |
| `ui/shell/CommandRegistry.java`, `CommandPalette.java`, `Shortcuts.java` (mới) | lệnh chung cho nút, menu, phím tắt, bảng lệnh |
| `ui/shell/Toasts.java`, `Banners.java` (mới) | phản hồi |
| `ui/UiPump.java` (mới) | bộ gom delta và đường gấp |
| `ui/fleet/FleetPanel.java`, `FleetCard.java`, `FleetTable.java`, `DetailDrawer.java` (mới) | Tổng quan; `DetailDrawer` thay `ui/QuickViewDialog.java` (xoá sau khi chuyển xong) |
| `ui/accounts/AccountsPanel.java`, `BulkBar.java` (mới) | tách bảng tài khoản ra khỏi `ManagerWindow` |
| `ui/groups/` (`ModGroupsPanel`, `FeatureCards` chuyển vào) | thẻ dựng một lần, lọc bằng `setVisible`, ô tìm giãn 120 ms, icon chỉ `repaint`; thêm `DiffPanel.java`, `UndoStack.java`, `Presets.java`, `ConfirmSheet.java` (một hộp cho tiêu tài nguyên và ngoài cơ chế) |
| `ui/events/EventsPanel.java` (mới) | thay `ui/LogTabs.java` (xoá); `ManagerLog` thêm loại sự kiện và mức |
| `ui/settings/SettingsPanel.java` (mới) | thay `ui/SettingsDialog.java` và `ui/JvmGuide.java` (xoá) |
| `ui/onboarding/FirstRunWizard.java` (mới) | mục 3.6 |
| `ui/IconCache.java` (mới) | mục 2.9 |
| `ui/Theme.java`, `ui/theme/NroLight.java`, `ui/theme/NroDark.java` (mới) | lớp look and feel kế thừa `FlatLightLaf` / `FlatDarkLaf` với file properties cùng tên (mục 3.5); `Theme` đọc token từ `UIManager` |
| `ui/Icons.java` | thêm icon cho thanh điều hướng, trạng thái, dừng, sáng/tối; bỏ ký tự làm icon |
| `ui/ManagerWindow.java` | còn lại phần nối dữ liệu; mục tiêu dưới 300 dòng |
| `mod/ModCatalog.java` | thay đổi của FEATURES P1.8 (gộp thẻ, tách TDLT, `view1` enum, bỏ `bossnotice`, `gb` 3 → 1, kẹp `atcdelay`, `speed` 0); thêm chuỗi trợ giúp "Bạn chọn" / "Mod tự làm" cho từng thẻ; danh sách key `SPENDS` dùng cho `ConfirmSheet` |

Test mới trong `src/manager/test/dev/taipt/manager/`: `link/ReflectionBoundaryTest`, `link/ApplyTrackerTest` (đủ các trạng
thái của mục 3.4, đồng hồ giả), `link/IngestTest` (delta đúng trường, phần chậm chỉ đọc khi đổi), `store/StoreWriterTest`
(giãn, ghi sau thắng, nguyên tử, quyền file, flush), `ui/UiPumpTest` (timer một lần, đường gấp), `ui/ThemeContrastTest`,
`ui/FontCoverageTest`, `ui/shell/CommandPaletteTest` (tìm không dấu), `link/StopStateTest` (dừng, rồi giả lập đăng nhập lại bằng auto login: không
có lần đẩy nhóm nào; Lưu và áp dụng không áp cho tài khoản đang dừng; chỉ Tiếp tục xoá cờ), `ui/groups/ConfirmSheetTest` (mọi đường bật key
`SPENDS` đều hỏi; chuyển đổi cấu hình không bật thêm), `ui/groups/UndoStackTest`.

### 4.4. Công cụ

| File | Việc |
|---|---|
| `tools/perf/stub/` + `:perfstub` trong `settings.gradle` | MIDlet giả và hook giả (mục 1.4) |
| `tools/perf/run.sh` | tạo home tạm, cấu hình giả, chạy kịch bản, in p50/p95, xoá home tạm |
| `docs/design/control-manager-bench.md` (mới ở giai đoạn 0) | bảng số trước/sau theo 1, 4, 10 slot |

## 5. Lộ trình

Công sức theo thang của FEATURES.md mục 5: **S** vài giờ, **M** 1–2 ngày, **L** lâu hơn. Rủi ro là khả năng làm hỏng tính
năng đang chạy (đăng nhập, áp mod, auto login).

Kiểm chung cho mọi giai đoạn:

- `./gradlew -q build` và `./gradlew -q test`.
- Bộ đo offline (mục 1.4) với 1, 4 và 10 slot giả, so với baseline giai đoạn 0. Kết quả ghi vào
  `docs/design/control-manager-bench.md`.
- Ảnh chụp từ một lần chạy offline với home tạm và `perfstub.jar` (tài khoản giả "TK n"). Ảnh chỉ dùng để xem trong phiên làm
  việc rồi **xoá**, không commit. Không đăng nhập tài khoản thật nào.
- Phần trong game (M1, M5 thật) chỉ đo trên tài khoản test khi người dùng cho phép (câu hỏi mở 1).

| Giai đoạn | Nội dung | Công sức | Rủi ro | Kiểm / tiêu chí xong |
|---|---|---|---|---|
| **0. Đo** | `perf.Perf` và `nro.hook.core.Perf`, điểm đo 1–19; `:perfstub` và `tools/perf/run.sh`; `ReflectionBoundaryTest`; baseline. Làm cùng lúc với giai đoạn 0 của `client-ui.md` (cùng probe EDT và điểm 11). | S–M | thấp | bảng baseline có đủ M1 (phần offline), M2, M3, M5–M8, M10 với 1/4/10 slot; test reflection xanh trên các JDK có trên máy; con số mục 1.2 được chốt hoặc chỉnh |
| **1. Đường dữ liệu không trễ** | `SlotStateListener` (bỏ `invokeAndWait`); `HookAdapter` có API 2; `manager-core` theo sự kiện, `manager-cmd`; thanh ghi mong muốn có phiên bản và ack; dừng ngoài băng (phần manager và hook của FEATURES C24 / P1.10) với nút "Dừng tất cả"; snapshot nhanh/chậm và notifier; `UiPump` và `fireTableRowsUpdated` theo hàng; `StoreWriter` (giãn nháp 500 ms); `IconCache`, nhập icon bằng `SwingWorker`; ô tìm giãn 120 ms và lọc bằng `setVisible`; phản hồi "Đã áp n/m" trên giao diện hiện tại | L | vừa (đụng vòng đăng nhập và auto login) | `LoginOrchestratorTest`, `AutoLoginTest` vẫn xanh; test mới của mục 4.3 và 4.1; bộ đo offline: M1 phần offline ≤ 60 ms cộng tick giả, M3 không sự kiện EDT > 50 ms khi 10 slot, M2 ≤ 500 ms, M5 p95 < 150 ms, M8 ≤ 0,2 %/slot; `grep invokeAndWait` trong manager rỗng; chạy được với `game.jar` cũ (API 1) |
| **2. Khung giao diện mới** | `AppShell`, thanh điều hướng, thanh trên, thanh trạng thái; Tổng quan (lưới và bảng C30, ngăn chi tiết thay Xem nhanh); Tài khoản gọn và thanh thao tác hàng loạt; Nhật ký hợp nhất; Cài đặt dạng trang; bảng lệnh và phím tắt; token theme, `ThemeContrastTest`, bộ icon | M–L | thấp–vừa (bố cục mới, người dùng phải học lại) | ảnh chụp offline sáng/tối của năm mục (xoá sau khi xem); test tương phản và font xanh; mọi thao tác cũ có đường mới (bảng đối chiếu trong PR); M3, M6 giữ như giai đoạn 1 |
| **3. Nhóm mod mới** | thay đổi catalog của FEATURES P1.8 và chuyển đổi cấu hình mục 2.16 (làm cùng lúc, chung `ModCatalogTest`); bố cục bốn cột; bảng thay đổi; hoàn tác và lịch sử 10 bản; mẫu; trợ giúp từng thẻ; `ConfirmSheet` một hộp | M | vừa (đụng dữ liệu nhóm đã lưu) | test round-trip nhóm cũ → mới (P1.8); `ConfirmSheetTest` phủ mọi đường bật `SPENDS`; ảnh chụp offline; tìm và lọc ≤ 150 ms ở "Tất cả" |
| **4. Gắn với emulator** | `SlotView` / `SlotViewListener` theo `client-ui.md` giai đoạn 4 (mở rộng từ `SlotStateListener`); huy hiệu, đồng bộ chọn hai chiều, captcha đưa cửa sổ lên trước, preset và "mịn" trong Cài đặt, "Xếp cạnh nhau" | S–M | thấp | ảnh chụp lưới 4 slot giả; M4 ≤ 2 ms p95 khi `client-ui.md` giai đoạn 1 (ảnh sau) đã xong, nếu chưa thì ghi "chờ client-ui" |
| **5. Làm quen và hoàn thiện** | trình hướng dẫn lần đầu, trạng thái trống và lỗi (mục 3.7), chế độ riêng tư (C26, FEATURES P2.6), mật độ Gọn/Thoáng, giảm chuyển động; bỏ đường hook API 1 và lệnh `mod` (nếu người dùng đồng ý, câu hỏi mở 6); cập nhật `README.md` và `HUONG-DAN.md` | S–M | thấp | chạy trình hướng dẫn trên home tạm tới bước đăng nhập (với `perfstub.jar`); ảnh chụp các trạng thái trống và lỗi; HUONG-DAN.md có bảng phím tắt |

**Phạm vi giai đoạn 1 (đề xuất làm trước):** giai đoạn 0 cộng giai đoạn 1. Đây là phần trả lời trực tiếp yêu cầu "không trễ":
bỏ mọi chỗ chờ EDT và chờ nhịp, cho người dùng thấy "đã áp n/m slot" bằng số đo thật, và có nút dừng khẩn cấp. Nó không đổi
bố cục, nên người dùng không phải học lại gì. Giao diện mới (giai đoạn 2–3) dựng trên đường dữ liệu này, nên làm sau.

Liên hệ với các lộ trình khác:

- FEATURES P1.1 (EventBus) không chặn giai đoạn 1. Khi có, hook thay chữ ký snapshot bằng cờ sự kiện (mục 2.5).
- FEATURES P1.2 (Body) không chặn dừng khẩn cấp. Trước P1.2, `StopSwitch` tắt từng bộ máy; sau P1.2 nó gọi `Body`.
- FEATURES P1.8 đi cùng giai đoạn 3. P1.10 (C24) đi cùng giai đoạn 1.
- `client-ui.md` giai đoạn 0 chia sẻ probe với giai đoạn 0 ở đây. Giai đoạn 1 của client-ui (ảnh sau) cho M4. Giai đoạn 4 của
  client-ui và giai đoạn 4 ở đây là một việc chung, chia theo ranh giới emulator / manager.

| Rủi ro | Mức | Giảm thiểu |
|---|---|---|
| Đổi vòng điều khiển làm hỏng đăng nhập hoặc auto login | vừa | giữ máy trạng thái hiện có, chỉ đổi nơi chạy và cách kích hoạt; test hiện có phải xanh; chạy song song đường API 1 trong một release |
| Notifier chạy trên luồng game làm chậm khung hình | thấp | chỉ `offer` vào hàng đợi; điểm đo 15 ≤ 50 µs; bắt mọi `Throwable` |
| Lỗi reflection lặp lại sự cố beta-2 | thấp–vừa | `ReflectionBoundaryTest` với `noInflation` trên nhiều JDK; lỗi hiện thành trạng thái "liên kết hỏng" thay vì im lặng |
| Bộ máy tự tắt hoặc key bị đổi trong game sau khi áp | thấp | hook so với giá trị thật (`ModControl.get`), nên lần áp kế đặt lại đúng; `ModStatus` vẫn hiện "Đã tự tắt" / "Đổi trong game" như hiện nay (`mod/ModStatus.java:14-19`); manager không tự áp lại khi chưa có lần áp hay đăng nhập mới (MODS.md mục 2.4) |
| Sau "Dừng tất cả", auto login đăng nhập lại và mod chạy lại | vừa | cờ `stopped` do manager giữ (mục 2.4); `StopStateTest` |
| Ghi file trễ làm mất thay đổi khi sập | thấp | giãn chỉ áp cho nháp; lưu ghi ngay; flush khi thoát; xem mục 2.8 |
| Người dùng quen bố cục cũ | thấp–vừa | giai đoạn 1 không đổi bố cục; giai đoạn 2 có bảng lệnh và bảng đối chiếu thao tác trong HUONG-DAN.md |

## 6. Câu hỏi mở

1. **Đo trong game.** Có cho phép một phiên tài khoản test (người dùng tự nhập và tự chạy) để đo phần trong game của M1, M5,
   M9 và M10 không? Không có phiên này, các con số đó chỉ là ngân sách suy từ code và từ bộ đo offline.
2. **FlatLaf.** Giữ 3.5.4 hay nâng lên 3.6/3.7? Có muốn dùng `flatlaf-extras` (`FlatSVGIcon`) không? Việc này cần kiểm phiên
   bản Java tối thiểu của JSVG. HUONG-DAN.md đã yêu cầu người dùng chạy Java 21; nếu người dùng đồng ý nâng mức build của
   manager từ Java 8 lên 11 hoặc 17, thì JSVG và nhiều API mới dùng được. Có giữ ràng buộc Java 8 không?
3. **Font.** Đóng gói Inter và JetBrains Mono (OFL) cho manager, hay dựa vào font hệ thống? Nên chốt chung với câu hỏi mở 7
   của `client-ui.md` để emulator và manager dùng một lựa chọn.
4. **Hộp ngoài cơ chế.** Thiết kế giữ "hỏi một lần cho nhóm" theo MODS.md mục 2.9 và chỉ gộp với hộp tiêu tài nguyên. Người dùng
   có muốn đổi thành chỉ cảnh báo tại chỗ (không hỏi) không?
5. **Dừng khẩn cấp.** "Dừng tất cả" có nên dừng cả các lần đăng nhập đang chạy và hàng đợi "Đăng nhập tất cả" không, hay chỉ
   dừng mod trong game? Thiết kế đề xuất: chỉ dừng mod; dừng đăng nhập là tuỳ chọn trong menu của nút.
6. **Tương thích ngược.** Giữ đường hook API 1 (lệnh `mod` trong hàng FIFO, đọc theo nhịp 1 s) bao lâu? Đề xuất: một release,
   vì `game.jar` và `manager.jar` luôn phát hành cùng nhau trong `releaseZip`.
7. **Xoá có hoàn tác.** Đồng ý thay hộp xác nhận khi xoá tài khoản bằng toast "Hoàn tác" 8 s không? Nếu muốn giữ xác nhận cho
   việc xoá tài khoản (vì mất mật khẩu đã nhập), thiết kế đổi lại dễ dàng.
8. **Mẫu dựng sẵn.** Ba mẫu "Bắt đầu an toàn", "Up đệ", "Săn sự kiện" có đúng nhu cầu không? Nội dung từng mẫu cần người dùng
   duyệt, vì chúng chọn sẵn giá trị (nguyên tắc 2).
9. **Nhịp phần nhanh.** 4 lần/s cho phần nhanh của snapshot có đủ không, hay 2 lần/s là đủ cho mắt người và tiết kiệm hơn khi
   10 slot? Baseline giai đoạn 0 sẽ cho số để quyết.
10. **Một cửa sổ hay hai.** Có muốn ghép manager và emulator vào một cửa sổ (manager là ngăn bên cạnh lưới slot) không? Thiết
    kế này giữ hai cửa sổ và thêm "Xếp cạnh nhau", vì ghép cửa sổ đụng nhiều vào emulator.
11. **Chế độ ngủ của emulator.** Theo code, chế độ ngủ sau 300 s chỉ phủ một lớp kính lên cửa sổ và chặn phím
    (`app/Main.java:464-480`, `:1143-1151`); chưa thấy nó dừng luồng game. Cần kiểm trong bộ đo rằng hook vẫn tick và ack vẫn
    về khi emulator đang ngủ. Nếu không, manager phải đánh thức emulator trước khi áp.

## 7. Ghi chú triển khai giai đoạn 0–1 (2026-11-02)

### 7.1. Làm khác thiết kế

- **Áp mọi key ở mỗi phiên bản mới, không so với `ModControl.get`** (mục 2.4 bước 1). Các commit P0.x sau bản thiết kế
  dựa vào việc `set` chạy lại mỗi lần áp: TDLT, trạng thái đệ, bộ đếm item dùng tự động "thử lại từ đầu khi áp lại nhóm"
  (FEATURES.md X21–X23, `SupplyResetTest`, `PetModeResetTest`, `BuffTimerTest`). Kết quả của `akb` còn phụ thuộc
  `bossnames`. Bỏ qua key không đổi sẽ làm mất các hành vi đó, nên `hook/control/ModApplier` gọi `set` cho mọi key
  như lệnh `mod` cũ; `ModApplierTest` khoá việc áp lại vẫn đặt lại bộ đếm. Chỉ thêm phần so sánh (giới hạn ở các key
  hiển thị của `ModFlags` ghi RMS, không phụ thuộc key khác) nếu điểm đo 14 trong game thật vượt 10 ms.
- `SlotStateListener` có thêm hàm thứ ba `onRemoved(int slot)`: chỉ `onState` thì không báo được tab bị xoá.
  Visibility lấy từ một `HierarchyListener` (`SHOWING_CHANGED`) trên mỗi `EmulatorSlotPanel`, bắt cả đổi tab, lưới, thu
  nhỏ cửa sổ.
- Phần nhanh của snapshot được dựng khi chữ ký rẻ đổi (tối đa 4 lần/s), ngay khi có ack, dừng, đổi màn hình, mất kết nối
  hoặc captcha, và **thêm một lần dựng rồi so mỗi 1 s** cho các trường không nằm trong chữ ký (báo cáo của bộ máy). Chỉ
  công bố và gọi notifier khi nội dung đổi. Các khoá chỉ chạy theo đồng hồ (`nanos`, `bench.sec`, `bench.fps`, `icons`)
  không tính là đổi. Phần chậm được dựng lại và so mỗi 1 s (hoặc ngay sau áp, dừng, đổi màn hình).
- `snapshot()` của hook API 2 chỉ trả phần nhanh. **Manager cũ với `game.jar` mới không được hỗ trợ** (hai jar luôn phát
  hành cùng nhau trong `releaseZip`); manager mới với `game.jar` cũ (API 1) vẫn chạy: đọc theo nhịp 1 s và lệnh `mod`.
- Với game API 1, "Dừng tất cả" gửi lệnh `mod` tắt các key dừng qua hàng FIFO (chỉ chạy khi trong game, không có ack);
  thanh ghi dừng ngoài băng chỉ có ở API 2.
- Phạm vi "Dừng tất cả" (câu hỏi mở 5, chọn theo đề xuất): dừng mod của mọi tài khoản đang có phiên (đang đăng nhập, chờ
  auto login, trong game) và các tài khoản còn trong hàng "Đăng nhập tất cả"; không huỷ đăng nhập. Danh sách key dừng là
  `ModCatalog.STOP_KEYS` = `StopSwitch.KEYS` (19 key bộ máy: Tàn sát, săn sự kiện, tự đánh, đánh boss, tự nhặt, kaioken,
  chat, TDLT, đậu, bỏ đồ, gọi đệ, chống đứng yên, tự dùng skill, item tự dùng); key hiển thị giữ nguyên. Hook còn dừng
  Đi tới map, Go back đang đi, claim chuyến đi `goto` của Body (trước là TripLock). StashTrip chưa có điểm dừng, chuyến cất đồ đang chạy tự kết thúc.
- `ui.UiPump` gom bằng một bộ hẹn giờ một lần như thiết kế, nhưng không giữ `SlotDelta` theo trường: khi bộ gom chạy,
  `ManagerWindow` so giá trị hiển thị của từng hàng với lần trước và chỉ gọi `fireTableRowsUpdated` cho hàng đổi.
- `manager-cmd` là một executor một luồng trong `SlotController` (không tách lớp `CommandChannel`); nó chỉ đọc bảng
  `targets` bất biến do luồng lõi công bố. Ghi file đi qua `store.StoreWriter` (`manager-io`), icon qua `manager-icons`
  trong `store.ItemIcons`.
- Bộ đo không mở cổng điều khiển: `perf.PerfRun` chạy kịch bản ngay trong JVM khi có `-Dnro.perf=true -Dnro.perf.run=N`,
  và chỉ chịu chạy với `perfstub.jar` trong một home tạm trống.

### 7.2. Hoãn lại

- Tuỳ chọn "Dừng cả đăng nhập" trong menu của nút dừng; phím tắt đã có (⌘/Ctrl+Shift+.).
- `link.Ingest` và `SlotDelta` tách riêng, `IngestTest`, `UiPumpTest`, `SnapshotSignatureTest` (hook): logic nằm trong
  `SlotController` và `ManagerHook`; được kiểm bằng bộ đo (kể cả bước "dừng giữ qua đăng nhập lại" của `PerfRun`).
- `StoreWriter` chưa có băng lỗi "Thử lại" (lỗi ghi hiện hộp thoại và dòng nhật ký); lịch sử 10 bản mỗi nhóm thuộc giai
  đoạn 3. `ModGroupsPanel.reload()` khi có thay đổi chưa lưu vẫn bỏ qua như cũ (băng "Dữ liệu nhóm vừa đổi" chưa làm).
- `QuickViewDialog` vẫn đọc `picks.csv` trên EDT mỗi 5 s; `sendTravel` vẫn đọc file capsule nhỏ trên luồng lõi.
- M4 (khoá ảnh màn hình emulator) chờ `client-ui.md` giai đoạn 1; điểm đo 10 và 11 (trong emulator) chưa thêm; điểm
  18 chưa ghi độ dài hàng ghi (chỉ thời gian ghi và số lần gộp).
- Liên kết hỏng chỉ hiện ở dòng nhật ký và "liên kết hỏng" trong kết quả áp; chưa có chip trên hàng (phiên chỉ hết hạn
  khi nạp). Chip Mod của tài khoản đang dừng hiện trạng thái của lần ghi dừng (thường "Khớp"), chưa phải "Đang dừng".
  Với game API 1, "Dừng tất cả" được tính là đã dừng ngay khi gửi lệnh.

### 7.3. Số đo trước / sau

Bảng đầy đủ ở [`control-manager-bench.md`](control-manager-bench.md). Tóm tắt (game giả, 10 slot, p95):

| Chỉ số | Baseline | Sau giai đoạn 1 | Mục tiêu |
|---|---|---|---|
| M1 offline: bấm → ack trên UI | 773 ms | 53 ms (gồm tick giả 40 ms) | ≤ 60 ms + tick |
| M2 tuổi dữ liệu trên bảng | 420 ms | 43 ms | ≤ 500 ms |
| M3 sự kiện EDT > 50 ms sau khi mở cửa sổ | 16 | 0 | 0 |
| M5 dừng tất cả → mọi slot báo đã dừng | chưa có | 47 ms | < 150 ms |
| M6 gõ ô tìm → lọc xong | 18 ms sau mỗi phím (dựng lại thẻ mỗi phím) | 131 ms sau phím cuối (giãn 120 theo thiết kế + lọc 1,2) | ≤ 150 ms |
| M8 CPU `manager-*` mỗi slot đứng yên thật | — (baseline không có pha này) | 0,010 % | ≤ 0,2 % |
| M10 rác `manager-*` mỗi slot đứng yên thật | — | 2,7 KB/s | ≤ 20 KB/s |
| CPU `manager-*` + EDT mỗi slot, game giả đang chạy | 0,24 % | 0,17 % | — |
| Rác `manager-*` + EDT mỗi slot, game giả đang chạy | 116 KB/s | 150 KB/s (tăng: đọc 2–4 lần/s thay vì 1, dữ liệu tươi hơn 10 lần) | — |
| EDT bị chặn khi nhập 2 000 icon | 673 ms | 2 ms | — |

`grep invokeAndWait src/manager` chỉ còn một chú thích; `PerfRun` (luồng của bộ đo) dùng `invokeLater` với
`FutureTask`.

### 7.4. Cần kiểm trong game thật (tài khoản test, khi người dùng cho phép)

- Phần trong game của M1 và M5 (chờ tick, `ModApplier`, ghi RMS), điểm đo 14 (`hook.apply`) và 15 (`hook.notify`), M9
  (`hook.snapshot`, `hook.tick`), M10 khi có game.
- Slot đứng yên trong game thật có thật sự không công bố gì không: lần dựng-rồi-so 1 s có thể vẫn thấy đổi ở một báo cáo
  bộ máy chưa biết; nếu có, thêm khoá đó vào `CLOCK_KEYS`.
- Hook vẫn tick và ack vẫn về khi emulator ở chế độ ngủ (câu hỏi mở 11). Luồng lõi đọc lại slot API 2 nào im quá 5 s.
- Đăng nhập, auto login, Go back, Rà boss trên luồng lõi mới (không còn `invokeAndWait`; đếm "mất màn game" chỉ theo nhịp
  1 s như trước).
- Chuỗi "Dừng tất cả" → rớt mạng → auto login → Tàn sát không chạy lại → "Tiếp tục".

### 7.5. Giai đoạn 2 và 3 (giao diện, 2026-11-02)

Đã làm (mọi thao tác cũ có đường mới; bảng đối chiếu cho người dùng ở `HUONG-DAN.md` mục 3):

| Phần | Ở đâu |
|---|---|
| Token màu `NroLight` / `NroDark` (lớp kế thừa `FlatLightLaf` / `FlatDarkLaf`, file properties cùng tên), `Theme` đọc `Nro.*` | `ui/theme/`, `resources/.../ui/theme/*.properties` |
| `ThemeContrastTest`: chữ, chữ phụ, icon, 4 màu trạng thái trên `bg`, `surface`, `surfaceRaised`, `selected`, `managed`, chữ trên chip (màu trạng thái pha lên nền), chữ trên nút chính / nút Dừng / nút Tiếp tục, ≥ 4,5:1 ở cả hai chế độ | `test/.../ui/ThemeContrastTest.java` |
| Font: `Fonts.vietnamese` đổi sang font có dấu khi font hệ thống thiếu; `ThemeLafTest` kiểm token nạp được và font giao diện hiện được "Đặng ặ ỗ ữ ỹ Ỷ ậ ẫ" | `ui/theme/Fonts.java` |
| `AppShell`: thanh điều hướng 5 mục (⌘/Ctrl+1…5, nhớ mục đang mở), thanh trên (ô bảng lệnh, "Đã áp n/m", Dừng tất cả / Tiếp tục, sáng/tối, phím tắt), thanh trạng thái (trong game, đang đăng nhập, lỗi, slot, hàng "Đăng nhập tất cả" có tiến trình và Dừng hàng, heap, kết quả gần nhất), băng lỗi, toast | `ui/shell/` |
| `CommandRegistry` một nguồn cho nút, menu, phím tắt và bảng lệnh; bảng lệnh tìm không dấu (`Fold`: NFD, bỏ dấu, đ/Đ → d), có lệnh cố định, từng tài khoản, nhóm, thẻ tính năng, mục cài đặt; `KeyHelp` (⌘/Ctrl+/) | `ui/shell/` |
| Tổng quan: dải chỉ số, cảnh báo (captcha, mất kết nối, đăng nhập lỗi) có "Chi tiết" / "Đã xem", lưới thẻ hoặc bảng C30 (quái/giờ, TN/giờ, sức mạnh đệ, sắp xếp được), lọc theo trạng thái và nhóm, trạng thái trống; bảng slot của emulator gập ở cuối mục | `ui/fleet/` |
| Ngăn chi tiết thay "Xem nhanh": thao tác của tài khoản và các tab Tổng quan, Sư phụ, Đệ tử, Hành trang, Lịch sử nhặt, Săn boss, Nhật ký; chỉ làm mới khi đang hiện, đọc `picks.csv` ngoài EDT (bỏ một mục của 7.2) | `ui/DetailDrawer.java`, `ui/QuickView.java` |
| Tài khoản: ba nút (Thêm, Đăng nhập tất cả, Dừng hàng), chọn nhiều dòng, thanh "Đã chọn n", menu chuột phải đủ thao tác, cột "Tài khoản" ẩn mặc định, tìm không dấu | `ui/ManagerWindow.java`, `ui/accounts/BulkBar.java` |
| Nhật ký hợp nhất: 2 000 dòng, lọc tài khoản / mức / chữ không dấu, theo cuối danh sách; thanh điều hướng đếm cảnh báo chưa xem | `ui/events/` |
| Cài đặt dạng trang: Chung, Đăng nhập, Server đông, Hiển thị, Dữ liệu (nhập icon, xuất / nhập cấu hình), Hiệu năng (heap đo ngoài EDT, không ép GC) | `ui/SettingsPanel.java` |
| Lỗi ghi file hiện băng đỏ có "Thử lại" và "Mở thư mục" thay hộp thoại chặn (bỏ một mục của 7.2) | `ManagerWindow.saveFailed` |
| Nhóm mod bốn cột: nhóm và thành viên, 14 nhóm tính năng kèm số thẻ bật / số thẻ, thẻ (nút "?" Bạn chọn / Mod tự làm, mô tả xuống dòng), bảng thay đổi có nút trả từng dòng, Hoàn tác / Làm lại (⌘/Ctrl+Z, ⌘/Ctrl+Shift+Z), 10 bản đã lưu mỗi nhóm | `ui/ModGroupsPanel.java`, `ui/groups/`, `store/ManagerStore.addVersion` |
| `SpendCheck` + `ConfirmSheet`: một hộp, chỉ khi một key `SPENDS` chuyển tắt → bật, khi thêm tài khoản vào nhóm đang bật, hoặc khi giá trị ngoài cơ chế mới; dùng cho Lưu, Lưu và áp dụng, Gán nhóm, Tiếp tục, khôi phục bản trước / hoàn tác (qua Lưu), Nhập cấu hình (liệt kê trong hộp nhập) | `ui/groups/` |
| Thẻ tính năng `uidebug` ("Chế độ chẩn đoán (FPS)", Cấu hình hiển thị, thẻ Bảng thông tin, mặc định tắt) cho cờ của giao diện trong game (`nro.hook.ui.UiFlags`, nay trong `ModControl.KEYS`) | `mod/ModCatalog.java` |
| `PerfShots`: `-Dnro.perf.shots=<thư mục>` cùng `-Dnro.perf.run=N` vẽ riêng cửa sổ manager (root pane vào ảnh) cho 10 cảnh × sáng / tối, cùng rào chắn của bộ đo (game giả, home tạm trống) | `perf/PerfShots.java` |

Test mới: `ThemeContrastTest`, `ThemeLafTest`, `shell/CommandPaletteTest`, `shell/NavStateTest`, `fleet/FleetRowTest`,
`events/EventLogTest` (thay `LogTabsTest`), `groups/GroupDiffTest`, `groups/UndoStackTest`, `groups/ConfirmSheetTest`,
`ManagerStoreTest` (lịch sử 10 bản).

Làm khác thiết kế:

- Bảng lệnh và bảng phím tắt là lớp phủ trong `JLayeredPane` của cửa sổ, không phải `JWindow`: không có lỗi focus của cửa
  sổ không chủ, và hiện trong ảnh chụp của cửa sổ.
- Panel nằm trong gói con khi là logic hoặc khung (`ui.shell`, `ui.fleet`, `ui.events`, `ui.groups`, `ui.theme`,
  `ui.accounts`); `DetailDrawer`, `QuickView`, `SettingsPanel`, `ModGroupsPanel`, `FeatureCards` ở lại gói `ui` vì dùng
  các lớp package-private của gói đó. `Theme`, `Icons`, `WrapLayout` thành `public`. Bảng tài khoản chưa tách khỏi
  `ManagerWindow` (còn khoảng 1 850 dòng, mục tiêu dưới 300 dòng của 4.3 chưa đạt).
- Hai lớp look and feel chỉ đặt `@background`, `@foreground`, `@accentColor` toàn cục (cửa sổ emulator dùng chung look and
  feel); bề mặt và màu trạng thái của manager vẽ từ `Nro.*`. Màu đề xuất của 3.5 được chỉnh theo test: sáng `ok #157236`,
  `warn #A14A08`; tối `danger #FCA5A5`, `info #93C5FD`; nút Dừng dùng `dangerFill` (sáng `#B91C1C`, tối `#DC2626`) với chữ
  trắng; thẻ đang quản lý dùng `managed` thay `selected`.
- Thanh điều hướng, nút Dừng tất cả và ô bảng lệnh không nhận focus: nút Dừng không bao giờ là focus đầu của cửa sổ (phím
  Space sẽ dừng hết), mọi mục vẫn tới được bằng phím tắt.
- Ô tìm của Nhóm mod tìm trong mọi nhóm tính năng (không chỉ nhóm đang chọn ở cột hai).
- Thẻ trợ giúp "Bạn chọn" / "Mod tự làm" dựng từ dữ liệu có sẵn của `ModCatalog` (nhãn, bậc, giới hạn cơ chế của từng
  key; mô tả của thẻ), chưa có chuỗi viết riêng cho từng thẻ.
- Vàng/giờ của bảng C30 chưa có: hook không báo vàng nhận được (`bench.*` chỉ có tiềm năng và sức mạnh).

Hoãn lại:

- Giai đoạn 4–5 như lộ trình: đã làm ở mục 7.6 và 7.7; phần còn lại ghi ở 7.7.
- Xoá có hoàn tác 8 s (câu hỏi mở 7): xoá tài khoản và nhóm vẫn hỏi như cũ.
- Mẫu nhóm dựng sẵn (câu hỏi mở 8: nội dung cần người dùng duyệt).
- Nháp riêng cho từng nhóm và đổi nhóm không hỏi: vẫn một file nháp, đổi nhóm khi có thay đổi chưa lưu vẫn hỏi "Bỏ thay
  đổi?". Băng "Dữ liệu nhóm vừa đổi từ nơi khác" chưa làm.
- Kiểm tra tại chỗ: giá trị ngoài miền được đánh đỏ trong bảng thay đổi và chặn Lưu ("n lỗi"), chưa hiện lỗi ngay dưới ô
  nhập.
- Màn hẹp hơn 1 100 px chưa thu cột 4 / cột 1 (cửa sổ tối thiểu 960 px).
- ~~Chip "Liên kết hỏng" và "Đang dừng" chưa có ở cột Mod của bảng Tài khoản~~: làm ở mục 7.6.
- Hộp ngoài cơ chế giữ "hỏi một lần cho nhóm" (câu hỏi mở 4), gộp với phần tiêu tài nguyên trong một hộp.

Số đo (`control-manager-bench.md`, mục "Sau giai đoạn 2–3"; máy đang tải nặng): M1 offline p95 51–54 ms, M2 p95 44 ms,
M5 p95 45–52 ms, M6 125–137 ms (lọc ≤ 6 ms) giữ như giai đoạn 1. **M3 chưa đạt**: còn 0–3 lượt vẽ 50–98 ms mỗi lần chạy
(chuyển sang Nhóm mod lần đầu, vẽ lại vùng lớn khi ack về), p99 pha áp / tìm ở 10 slot 18–24 ms so với 9–15 ms của bản
`81d276a` đo xen kẽ cùng tải. Probe `edt.paint` / `edt.layout` cho thấy thời gian nằm ở vẽ, không ở bố cục.

Tiếp theo (commit `403860d`, mục "Sau khi thu nhỏ vùng vẽ" của file số đo):
- Thẻ Tổng quan chỉ vẽ lại phần đổi: vùng vẽ khi ack về p95 537 → 262 kpx.
- Nút Dừng không đổi kiểu theo "Đã áp".
- Mô tả thẻ là `WrapText` thay `JTextArea`: hết nhảy cuộn sau khi dựng lại, và lần dựng lại giữ nguyên vị trí cuộn.
- Nhóm mod được vẽ trước, ngoài màn hình, thành từng mảnh ≤ 7 ms: lần chuyển đầu còn 19–21 ms.
- Ba lần chạy 10 slot ở load 5–6 không có sự kiện EDT > 50 ms sau khi cửa sổ mở. p99 pha áp 16–17 ms, vẫn quanh ngưỡng.
- Việc tiếp: đo trên máy rảnh. ~~Tìm vì sao `ui.groups.save` trên EDT tới 232 ms khi đĩa chậm~~: đúng là stdout,
  sửa ở mục 7.7.

Ảnh chụp: 20 ảnh (10 cảnh × sáng / tối) từ một lần chạy `PerfShots` với 6 tài khoản giả, xem trong phiên rồi xoá, không
commit.

### 7.6. Giai đoạn 4 và 5 (gắn với emulator, làm quen, 2026-11-03)

Đã làm:

| Phần | Ở đâu |
|---|---|
| Huy hiệu trên mỗi ô emulator, gửi khi đổi (luồng lõi, không theo nhịp): trạng thái, tên gợi nhớ (hoặc "Slot n"), map và khu, HP, captcha / HP thấp | `link/Badges`, `SlotController.badges` → `SlotView.setBadge` |
| Chọn hai chiều: chọn ở Tổng quan, Tài khoản, ngăn chi tiết → `requestFocus(slot, false)`; nhấp ô emulator → chọn hàng, thẻ, ngăn chi tiết đi theo nếu đang mở | `SlotController.focusSlot`, `onSlotFocus`, `link/SlotRegistry` (nay là `SlotViewListener`), `ManagerWindow.selectFromEmulator` |
| "Mở slot trong emulator" (menu chuột phải, bảng lệnh) và captcha → `requestFocus(slot, true)` đưa cửa sổ emulator lên trước | `ManagerWindow`, `SlotController.alerts` |
| "Xếp cạnh nhau": manager nửa trái, emulator nửa phải màn hình đang dùng | lệnh `window.tile` |
| Cài đặt → Hiển thị: chế độ riêng tư, mật độ Gọn / Thoáng, giảm chuyển động, emulator "mịn"; áp ngay, nhớ trong `ui.properties` | `SettingsPanel`, `ManagerWindow.applyViewPrefs` |
| Chế độ riêng tư (C26, FEATURES P2.6): nút con mắt trên thanh trên, bảng lệnh; "TK n" thay tên, "•••" thay tên đăng nhập và tên nhân vật ở bảng Tài khoản, thẻ và bảng Tổng quan, ngăn chi tiết, thành viên nhóm, nhật ký, dải ô emulator và tiêu đề tab | `ui/Privacy`, `PrivacyTest` |
| Chip cột Mod của bảng Tài khoản như Tổng quan: Đang dừng, Liên kết hỏng, Lỗi, Đang áp, Chờ vào game, Chưa xác nhận | `ManagerWindow.modStatus` |
| Trình hướng dẫn lần đầu (3 bước, bỏ qua được, mở lại bằng "Hướng dẫn bắt đầu"); nút "Thêm tài khoản" của Tổng quan trống mở nó | `ui/shell/FirstRunWizard`, `FirstRunWizardTest` |
| Băng đỏ "liên kết hỏng" (Sao chép chi tiết lỗi, Mở slot), băng hổ phách "game bản cũ" (API 1) | `SlotController.brokenLinks`, `oldApiSlots`, `ManagerWindow.linkBands` |
| "Xoá tìm kiếm" ở dòng không khớp của Nhóm mod | `FeatureCards` |
| `PerfShots`: thêm cảnh `wizard`, `privacy`, `bands` | `perf/PerfShots` |

Làm khác thiết kế:

- Huy hiệu chỉ hiện tên gợi nhớ khi người dùng đặt riêng: `Account.label` tự lấy tên đăng nhập khi để trống, nên nhãn
  bằng tên đăng nhập cũng thành "Slot n". Tiêu đề tab emulator theo cùng quy tắc.
- Chế độ riêng tư đổi cả tên gợi nhớ thành "TK n" (theo thứ tự danh sách), không chỉ tên đăng nhập và tên nhân vật: tên
  gợi nhớ thường chứa tên nhân vật. Nhật ký được che lúc vẽ (dữ liệu giữ nguyên), nên bật / tắt có tác dụng cả với dòng
  cũ.
- Trình hướng dẫn là lớp phủ trong cửa sổ (như bảng lệnh), nằm trong `ui.shell` vì dùng `Overlay`; bước 2 mở hộp
  "Thêm nhóm" có sẵn thay vì tạo nhóm từ mẫu "Bắt đầu an toàn" (nội dung mẫu chờ người dùng duyệt, câu hỏi mở 8).
- ~~"Nạp lại slot" của băng liên kết hỏng chưa có nút riêng~~: có ở mục 7.7.
- ~~Chế độ riêng tư chưa che hộp xác nhận và toast~~: che ở mục 7.7. Còn chưa che: dòng nhật ký do chính người dùng gõ
  tên; tiêu đề cửa sổ emulator lấy tên MIDlet, không có tên tài khoản. Tiêu đề tab emulator đổi ngay khi bật / tắt.
- Giảm chuyển động hiện chỉ có tác dụng ở viền captcha của emulator: manager chưa có hiệu ứng mờ dần nào.

Hoãn lại:

- ~~Thẻ "Bắt đầu"; cỡ chữ theo `flatlaf.uiScale`~~: làm ở mục 7.7. Mẫu nhóm dựng sẵn vẫn chờ (câu hỏi mở 8).
- ~~Nhớ vị trí và kích thước cửa sổ manager~~: làm ở mục 7.7 (emulator nhớ cửa sổ của nó khi thoát).
- Preset độ phân giải trong Cài đặt → Emulator (`client-ui.md` câu hỏi mở 2).
- M4 (EDT chờ khoá ảnh ≤ 2 ms p95) và EDT 10 slot với huy hiệu: chưa đo lại. Bỏ đường hook API 1 và lệnh `mod` (câu hỏi
  mở 6) chưa làm.

Ảnh chụp: một lần chạy `PerfShots` (13 cảnh × sáng / tối, 4 tài khoản giả "TK n", game giả, home tạm đã xoá); đã xem
các cảnh mới (wizard, privacy, bands, settings tối) và ảnh `SlotBadgeTest` (lưới 2 × 2 dải trạng thái), rồi xoá, không
commit.

Cần kiểm trong game thật: dải ô emulator đổi đúng khi đăng nhập, rớt mạng, captcha (cửa sổ lên trước, viền nhấp nháy);
chọn hai chiều với nhiều slot; "Xếp cạnh nhau" trên màn hình có thanh dock / taskbar; chế độ riêng tư trên mọi màn
trong game thật (tên nhân vật trong nhật ký).

### 7.7. Hoàn thiện (2026-11-03)

Đã làm:

| Phần | Ở đâu |
|---|---|
| Thẻ "Bắt đầu" đầu Tổng quan (3.6), từ lúc trình hướng dẫn được mở: ba việc (có tài khoản, có tài khoản trong một nhóm mod, đã vào game một lần, nhớ trong `ui.properties`) với nút làm ngay; ẩn hẳn khi đủ ba hoặc bấm × | `ui/fleet/StartCard`, `ManagerWindow.updateStartCard` |
| Cỡ chữ 90 / 100 / 115 / 130 % ở Cài đặt → Hiển thị (3.5): lưu `ui.scale`, thành `flatlaf.uiScale` lúc mở lại (`-Dflatlaf.uiScale` trên dòng lệnh thắng); thang chữ, chiều cao hàng, cột Nhóm mod, thẻ Tổng quan, ngăn chi tiết, thanh điều hướng và cỡ cửa sổ mặc định nhân theo (`Theme.pt`, `Theme.px`) | `Theme.useScale`, `SettingsPanel`, `UiScaleTest` |
| Nhớ vị trí, cỡ và trạng thái phóng to của cửa sổ manager (3.9), ghi 500 ms sau lần di chuyển / đổi cỡ cuối, nên "Xếp cạnh nhau" cũng được nhớ; chỗ cũ không còn màn hình nào hiện thì mở giữa màn hình | `ui/shell/WindowBounds`, `Launcher`, `WindowBoundsTest` |
| Nút "Nạp lại slot" trên băng liên kết hỏng (3.7): hỏi một lần, thoát mọi tài khoản ở slot hỏng, đăng nhập lại khi phiên về rảnh (không chờ trên EDT, bỏ sau 30 s) | `ui/accounts/SlotReload`, `ManagerWindow.reloadBrokenSlots`, `SlotReloadTest` |
| Chế độ riêng tư che cả hộp xác nhận (Xoá, Thoát, Đăng nhập tất cả, Gán nhóm, Tiếp tục, Toạ độ, Nạp lại slot), `ConfirmSheet`, toast, danh sách lọc tài khoản của Nhật ký | `Toasts`, `ConfirmSheet`, `EventsPanel.Choice`, `ToastsTest` |
| Cảnh báo `zone.attackedby` (C21: bị người chơi đánh, đã rời khu; tên người đánh chỉ khi tắt riêng tư, che trong nhật ký khi bật) và `zone.dodged` (C7: rời khu vì boss lạ, hoặc ở lại khi đã rời 3 lần / 10 phút): toast cảnh báo và dòng nhật ký khi mốc thời gian đổi; báo cáo đầu tiên của mỗi tài khoản coi là cũ | `ui/events/ZoneAlerts`, `ManagerWindow.zoneAlerts`, `ZoneAlertsTest` |
| Menu chuột phải của nút Dừng tất cả: "Dừng tất cả và dừng hàng đăng nhập" (mục 7.2, câu hỏi mở 5), cũng có trong bảng lệnh | `ManagerWindow.stopAllAndQueue` |
| M3: không còn ghi stdout trên EDT hay luồng lõi (`ManagerLog.stdout`, luồng `manager-log`); `ui.properties` ghi trên `manager-io` | `ManagerLog`, `perf/Perf`, `Theme.remember` |
| `PerfShots`: thêm cảnh `start`, `alert`, `settings-view` | `perf/PerfShots` |

Ngoài phần của mình (ghi lại vì thuộc gói của người khác): `slot/SlotInfo` thêm `zoneInfo` (các khoá `zone.*`, chỉ thêm
trường); `slot/SlotController` in dòng tóm tắt snapshot qua `ManagerLog.stdout` (một dòng).

Làm khác thiết kế:

- Cỡ chữ cần mở lại manager: FlatLaf đọc `flatlaf.uiScale` một lần. Vì emulator và manager dùng chung look and feel trong
  một JVM, menu và hộp thoại của cửa sổ emulator cũng phóng theo (ảnh game không đổi). Icon vẽ bằng Java2D giữ cỡ 14–16 px.
- Thẻ "Bắt đầu" hiện từ lúc trình hướng dẫn được mở (lần đầu, hoặc bảng lệnh "Hướng dẫn bắt đầu"), kể cả khi người dùng
  bỏ qua nó: người dùng đã có tài khoản từ bản trước không thấy thẻ khi nâng cấp.
- Cảnh báo bị đánh / né boss nằm ở phía giao diện (`ManagerWindow.refresh` trên EDT), không ở `SlotController.alerts`
  (gói `slot/` do phiên khác giữ); không bíp, không đưa cửa sổ emulator lên trước (khác captcha), vì mod đã tự rời khu.

Số đo (`control-manager-bench.md`, mục "Sau khi tách stdout khỏi EDT"): với stdout nối vào ống không ai đọc, bản trước
treo, bản mới chạy hết kịch bản; `ui.groups.save` max 293 ms (load 18) → 42 ms (load 28). Lần nhẹ nhất (load 11) p99
pha áp 15,6 ms, pha dừng 14,7 ms. Máy bận suốt buổi (load 11–46), nên M3 p99 ≤ 16 ms **vẫn chưa kiểm được trên máy
rảnh**; pha tìm p99 22–29 ms ở cả hai bản (lượt vẽ khi lọc thẻ). Ở cùng lần nhẹ, bản trước (B4, load 20) cũng có p99
pha áp 14,5 ms, pha dừng 16,4 ms: con số dưới 16 ms không phải nhờ lần sửa này. Lần chạy bản trước đầu buổi (load
khoảng 5) còn có bốn lượt `SlotController` → `refresh` trên EDT 58, 88, 174, 225 ms trong lúc "Đăng nhập tất cả" (sau
khi cửa sổ đã mở, ngoài các pha của bảng): chưa tìm nguyên nhân (đăng nhập 10 slot cùng huy hiệu emulator).

Ảnh chụp: `PerfShots` 32 cảnh sáng / tối ở 100 % và 30 cảnh ở 130 % (`-Dflatlaf.uiScale=1.3`), 6 tài khoản giả, game
giả, home tạm đã xoá; đã xem thẻ Bắt đầu (sáng, tối), toast bị đánh, băng liên kết hỏng có "Nạp lại slot", Cài đặt →
Hiển thị, Nhóm mod / Tài khoản / Tổng quan ở 130 %; rồi xoá, không commit.

Còn lại và lý do:

- M3 p99 ≤ 16 ms trên máy rảnh: chưa có máy rảnh trong buổi làm.
- Xoá có hoàn tác 8 s, mẫu nhóm dựng sẵn, hộp ngoài cơ chế: chờ người dùng (câu hỏi mở 7, 8, 4).
- Preset độ phân giải emulator và M4: thuộc `client-ui.md`.
- Bỏ đường hook API 1 và lệnh `mod` (câu hỏi mở 6): giữ theo yêu cầu; đo lại sau 7.7 với game giả API 1 và hook không
  có `api()`, 4 slot: `apply.e2e` p50 / p95 605 / 771 và 619 / 766 ms, dừng giữ qua đăng nhập lại PASS (như trước).
- Màn hẹp hơn 1 100 px chưa thu cột; kiểm tra tại chỗ dưới ô nhập; nháp riêng từng nhóm và băng "Dữ liệu nhóm vừa đổi";
  `ManagerWindow` vẫn khoảng 2 200 dòng (mục tiêu 300 của 4.3).
- Cần kiểm trong game thật: toast bị đánh / né boss khi hook báo thật; "Nạp lại slot" với một slot hỏng thật; cửa sổ
  nhớ chỗ trên nhiều màn hình; cỡ chữ 130 % với cửa sổ emulator.

### 7.8. Thống kê chơi (2026-11-04)

Thiết kế đầy đủ ở [`stats-dashboard.md`](stats-dashboard.md). Chỗ chạm vào khung của tài liệu này:

- Thanh điều hướng có sáu mục (`NavState.PAGES`, icon `Icons.CHART`); bảng 3.1 thêm **Thống kê** (⌘/Ctrl+5), Cài đặt
  thành ⌘/Ctrl+6. Bảng lệnh và bảng phím tắt lấy theo `NavState` nên tự đổi.
- Luồng: bộ ghi chạy trên `manager-core` trong nhánh hẹn giờ 1 s của `SlotController.afterIngest`; ghi file trên
  `manager-io` (`StoreWriter.execute`, giữ thứ tự); đọc và cộng dồn trên luồng mới `manager-stats` (bảng 2.7). EDT chỉ
  vẽ. Đóng cửa sổ ghi phút đang mở trước `StoreWriter.flush`.
- `Settings` thêm `statsOn` (mặc định `false`) và `statsDays` (30); `ManagerStore`, `Backup` (xuất / nhập) mang theo.
  Còn thư mục `accounts/<id>/stats/` thì không vào file xuất và không bị nhập cấu hình xoá (`Backup.stats`).
- Màu biểu đồ không dùng token trạng thái; bảng màu phân loại và dải xanh nằm trong `ui/stats/Viz` (kiểm bằng
  validator của skill `dataviz` trên `surface` sáng / tối của mục 3.5).
- Bộ đo offline bật setting trong home tạm; `PerfShots` có cảnh `stats` (nạp 35 ngày giả bằng `perf.StatsFixture`).

Ảnh chụp: `StatsPanelShotTest` (14 ảnh: 960 / 1 600 px, sáng / tối, Hôm nay / 7 ngày / 30 ngày, có và không có băng
"chưa bật"; thêm một lượt ở 130 %) và `PerfShots` 4 tài khoản giả (cảnh `stats` sáng / tối); đã xem rồi xoá, không commit.
Lỗi thấy qua ảnh và đã sửa: trục phần trăm lên 150 %, dải nhiệt nền tối ngược chiều, cột bảng chật ở 960 px, ở 130 % /
cửa sổ hẹp hàng ô số và lưới biểu đồ đo chiều cao theo bề rộng cũ (mất một hàng ô và ba thẻ).
