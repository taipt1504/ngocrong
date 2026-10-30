# Control Manager: thiết kế

Trạng thái: **đã implement** bản đầu (mục 8, các bước 1–4). Cách chạy và dùng: [`README.md`](README.md).

## 1. Mục tiêu

Control Manager là bảng điều khiển để quản lý nhiều tài khoản game chạy trên HERO Emulator. Phạm vi bản đầu chỉ gồm:

- **Quản lý tài khoản:** thêm, sửa, xoá; mỗi tài khoản gồm tên gợi nhớ, tài khoản, mật khẩu, server, slot ưu tiên, proxy, ghi chú.
- **Đăng nhập một tài khoản** bằng một click.
- **Đăng nhập tất cả** (hoặc các tài khoản đang chọn): xếp hàng, giãn cách, có thể dừng giữa chừng.
- **Theo dõi trạng thái** từng slot: trống, đang tải, sẵn sàng, đang đăng nhập, trong game, lỗi, mất kết nối.

Các tính năng sau (bật mod cho nhiều slot, cảnh báo, lịch boss…) cắm vào cùng khung này, không nằm trong bản đầu.

## 2. Những gì emulator đã có sẵn

Đọc từ source `src/taipt-emulator`:

| Có sẵn | Ở đâu | Dùng cho manager |
|---|---|---|
| Tối đa 10 game trong một JVM, dạng lưới hoặc tab | `MultiScreenPanel.TOTAL_SLOTS = 10`, `getAllSlots()`, `addNewTab()` | mỗi tài khoản chạy trong một slot |
| Mỗi slot một classloader riêng | `EmulatorSlotPanel.slotClassLoader` (`MIDletClassLoader`) | static của game (`Rms`, `ServerListScreen`, `Char`) tách riêng từng slot |
| Mỗi slot một RMS riêng | `FileRecordStoreManager`, thư mục `Config.getConfigPath()/slot_N` | tài khoản đã lưu trong RMS không lẫn giữa các slot |
| Proxy theo slot | `ProxyManager.assignProxy("slot_" + id, proxyId)`, `SocketConnection` | gán proxy của tài khoản cho slot trước khi đăng nhập |
| Nạp game vào slot | `EmulatorSlotPanel.loadGame(File)`, `MultiScreenPanel.loadGameToActiveOrFirstEmpty` | bước "mở game" |
| Trạng thái slot | `EmulatorSlotPanel.State` = `EMPTY`, `LOADING`, `RUNNING`, `ERROR` | trạng thái mức emulator |
| `Main.instance`, `Main.multiScreenPanel` (public) | `Main.java:116`, `:163` | `Launcher` gắn menu và tìm slot mà không sửa `Main` |

Classloader của game chuyển cho classloader cha mọi class bắt đầu bằng `java.`, `javax.`, `org.microemu.`, `emu.` (`MIDletClassLoader.java:238–247`). Vì vậy một interface đặt trong package `org.microemu.…` được game và emulator dùng chung một bản.

## 3. Kiến trúc

**Chọn: manager chạy trong cùng tiến trình với emulator**, là một cửa sổ Swing mở từ menu `HERO`.

Phương án bị loại: app riêng (web/Electron/Java khác) điều khiển emulator qua IPC. Lý do:
- emulator đã gom mọi slot vào một JVM, nên trong tiến trình gọi thẳng được slot, proxy, RMS;
- app riêng cần một cổng IPC (socket localhost hoặc file lệnh), tức thêm một bề mặt tấn công và một giao thức phải giữ đồng bộ;
- không có lợi ích nào bù lại ở bản đầu. Khi cần điều khiển từ xa, thêm một lớp API mỏng trên cùng các service ở dưới.

```
┌──────────────────────── JVM emulator ─────────────────────────┐
│  Launcher (main của manager.jar)                              │
│    gọi org.microemu.app.Main.main(args), rồi thêm menu        │
│    "Control Manager" vào thanh menu của Main.instance         │
│                                                               │
│  ManagerWindow (Swing)          ← chỉ là một client của core  │
│     │                                                         │
│  ┌──▼───────────── core (không phụ thuộc Swing) ───────────┐  │
│  │ AccountStore      LoginOrchestrator      SlotController │  │
│  │ (đọc/ghi file)    (hàng đợi, giãn cách)  (slot ↔ game)  │  │
│  └─────────────────────────────────────────────┬───────────┘  │
│                                                │ reflection   │
│  EmulatorSlotPanel × N ──── slotClassLoader ───┤ (chỉ kiểu    │
│        │                                       │  java.*)     │
│  ┌─────▼─────── game (mỗi slot một bản) ───────▼────────────┐ │
│  │ nro.ManagerHook: tick() ở đầu GameCanvas.update           │ │
│  │   chạy lệnh trong hàng đợi, dựng snapshot trên luồng game │ │
│  └───────────────────────────────────────────────────────────┘ │
└───────────────────────────────────────────────────────────────┘
```

### 3.1 Các thành phần

| Thành phần | Việc | Phụ thuộc |
|---|---|---|
| `Launcher` | điểm vào của `manager.jar`: chạy emulator như cũ rồi gắn menu. Không sửa source emulator. | emulator |
| `nro.ManagerHook` (phía game) | hàng đợi lệnh + snapshot trạng thái. `tick()` chạy **trên luồng game**. API chỉ dùng kiểu `java.*`. | class game |
| `GameLink` | bọc reflection tới `nro.ManagerHook` của một slot; cache theo classloader, đổi khi slot nạp lại game | emulator |
| `AccountStore` | đọc/ghi danh sách tài khoản và cấu hình manager | file |
| `SlotController` | gán tài khoản ↔ slot, dọn dữ liệu đăng nhập cũ của slot, nạp game, gán proxy, gửi lệnh đăng nhập, gộp trạng thái emulator + game | emulator, `GameLink` |
| `LoginOrchestrator` | hàng đợi "đăng nhập tất cả": giãn cách, số slot rảnh, dừng, không tự thử lại | `SlotController` (qua interface, test được không cần Swing) |
| `ManagerWindow` | giao diện; chỉ gọi core và nghe sự kiện trạng thái | core |

Tính năng sau này là **hành động áp lên các slot đang chọn** (ví dụ "bật auto nhặt cho slot 2, 3"): thêm một lệnh phía `ManagerHook` và một nút phía UI. Không làm hệ plugin.

**Khác bản thiết kế đầu (đã đổi khi implement):**
- Bỏ interface dùng chung `GameBridge`. Manager gọi `nro.ManagerHook` bằng reflection, tham số và kết quả chỉ là `String`, `String[]`, `Hashtable`. Lý do: game và emulator build riêng, không cần phụ thuộc biên dịch, không lo hai bản class khác classloader.
- Không sửa `Main.java`. `Launcher` gắn menu sau khi `Main.main` trả về (`Main.instance`, `multiScreenPanel` đều public). Lý do: regen emulator không xoá được phần này.
- Lệnh chạy trên luồng game là bắt buộc, không chỉ cho gọn: RMS của slot gắn với luồng (`MIDletBridge.threadRms` là `InheritableThreadLocal`), gọi `Rms` từ luồng khác sẽ ghi nhầm chỗ.

### 3.2 Hợp đồng `nro.ManagerHook`

```java
public static void tick();                           // gọi ở đầu GameCanvas.update
public static Hashtable snapshot();                  // bản dựng sẵn bởi tick(), null nếu game chưa chạy tick nào
public static void post(String[] cmd);               // xếp hàng, chạy ở tick() kế tiếp
public static void cancel();                         // bỏ mọi lệnh đang chờ ở tick() kế tiếp
```

Khoá của snapshot: `screen` (`SPLASH`, `SERVER_LIST`, `LOGIN`, `SELECT_CHAR`, `IN_GAME`, `OTHER`), `connected`, `server`, `char`, `map`, `dialog` (nội dung hộp thoại đang hiện), `servers` (tên server thật, ngăn bởi `\n`), `error` (lỗi của lệnh gần nhất), `seq` (số lệnh đã chạy).

Lệnh `{"download"}`: slot mới chưa có dữ liệu game (màn "Vui lòng tải dữ liệu để chơi"). Hook bấm "Tải dữ liệu" một lần (`ServerListScreen.perform(2)`), như người chơi làm lần đầu cài game. Mỗi slot là một bản cài riêng nên mỗi slot tải một lần.

Lệnh `{"login", user, pass, serverName}` làm đúng các bước người chơi làm trên màn chọn server, mỗi bước một tick:
1. Chờ tới khi `GameCanvas.currentScreen == GameCanvas.serverScreen`, có `nameServer` và dữ liệu đã tải (`ServerListScreen.loadScreen`).
2. Tìm `serverName` trong `nameServer` hiện tại. Không thấy thì báo `error`, **không** đăng nhập vào server khác.
3. Chọn server như bảng chọn server (`ServerScr.java:484–491`): lưu `acc`/`pass` vào RMS, `ServerListScreen.setIpSelect(idx, true)`, `serverScreen.selectServer()`.
4. Chờ kết nối mới tới server đó xong bước trao khoá (`Session_ME.getKeyComplete`) và giữ ổn định 25 tick (khoảng 1 s).
5. Bấm "Chơi TK" (`serverScreen.perform(3)` = `loginSelectedServer`).

Bản đầu dùng cờ `ServerListScreen.waitToLogin` như bộ bắt gói. Test thật cho thấy cách đó không đăng nhập: `update` tắt cờ ở tick 50 nên nhánh `doLogin` ở tick 100 không bao giờ chạy (`ServerListScreen.java:104–118`). Lần bắt gói trước đăng nhập được là nhờ cú chạm "Chơi TK".

Server lưu theo **tên** (ví dụ "Vũ trụ 4"), không theo chỉ số: danh sách cứng trong client (`ServerListScreen.javaVN`, 14 mục) khác danh sách server gửi về (22 mục).

### 3.3 Dữ liệu đăng nhập cũ trong slot

RMS gắn với slot, không gắn với tài khoản. Slot đã dùng cho tài khoản A còn giữ `vjacc.rs`, `vjpass.rs`, `vjuserAo<N>.rs` trong `Config.getConfigPath()/slot_N/suite-*/`. Khi kết nối, game có thể tự đăng nhập bằng dữ liệu này (`Controller.java:785–814`); nếu trống thì có nhánh đăng nhập tài khoản ảo (`ServerListScreen.loginSelectedServer`, `login2`).

Vì vậy `SlotController` xoá ba loại file trên khi slot ở trạng thái `EMPTY`: trước khi nạp game và sau khi đóng slot. Trạng thái slot sau khi xoá giống một bản cài mới (bộ bắt gói đã chạy từ trạng thái này và không thấy đăng nhập tự động). Mật khẩu của tài khoản này cũng không nằm lại ở slot mà tài khoản khác dùng sau.

### 3.4 Máy trạng thái của một slot

```
EMPTY ─nạp game─► LOADING ─thấy SERVER_LIST─► READY ─Login─► LOGGING_IN ─thấy IN_GAME─► IN_GAME
                     │                                          │                        │
                     └──quá 60 s──► FAILED ◄──lỗi / quá 45 s────┘        mất kết nối ──► DISCONNECTED
```

- Trạng thái lấy từ `EmulatorSlotPanel.State` (mức emulator) và `snapshot().screen` (mức game), đọc mỗi 1 s. Đọc trạng thái không gửi gói nào ra server.
- `FAILED` và `DISCONNECTED` không tự đăng nhập lại, trừ tài khoản bật "Tự đăng nhập lại": khi đó chuyển sang
  `WAITING` và thử lại theo `features/auto-login.md`.
- Khi chuyển `FAILED` mà slot còn mở, manager gọi `ManagerHook.cancel()`: game bỏ lệnh còn trong hàng đợi, kể cả lệnh đăng nhập đã chọn server và đang chờ kết nối. Không có bước này, hết 45 s hoặc gặp hộp thoại lỗi trước khi kết nối xong thì game vẫn có thể bấm "Chơi TK" sau đó.

## 4. Dữ liệu

```
Account
  id            UUID
  label         tên gợi nhớ, hiện trong bảng và tiêu đề slot
  username
  password      (xem mục 6, câu hỏi 1)
  server        tên server, ví dụ "Vũ trụ 4"
  preferredSlot 1..10 hoặc trống = slot rảnh đầu tiên
  proxyId       id trong ProxyManager hoặc trống
  note
  order         thứ tự trong bảng = thứ tự "đăng nhập tất cả"

ManagerSettings
  gameJar       đường dẫn game.jar sẽ nạp vào slot
  loginGapSec   giãn cách giữa hai lần đăng nhập (mặc định 10)
  stopOnError   dừng hàng đợi khi một tài khoản lỗi (mặc định bật)
```

File: `Config.getConfigPath()/manager/accounts.properties` và `settings.properties`, quyền `0600`. Dùng `java.util.Properties` vì emulator không có thư viện JSON. Nằm ngoài repo.

## 5. Luồng chính

**Thêm tài khoản:** nút Thêm → hộp thoại (tên gợi nhớ, tài khoản, mật khẩu, server, slot, proxy, ghi chú) → lưu. Server chọn từ danh sách server lần cuối nhận được; chưa có thì từ danh sách cứng.

**Đăng nhập một tài khoản:**
1. Chọn slot: slot ưu tiên nếu đang trống; không thì slot trống đầu tiên; không còn slot trống và tổng số slot < 10 thì mở thêm tab (`MultiScreenPanel.addNewTab`). Đủ 10 slot đều bận thì báo lỗi, không tự đóng slot khác.
2. Xoá dữ liệu đăng nhập cũ của slot (mục 3.3).
3. Gán proxy của tài khoản cho slot (`ProxyManager`), hoặc bỏ gán nếu tài khoản không dùng proxy.
4. Nạp `gameJar`; chờ `READY` (màn chọn server, đã có danh sách server).
5. Gửi lệnh `login`; chờ `IN_GAME` hoặc lỗi.

**Đăng nhập tất cả:** hiện hộp xác nhận (số tài khoản, giãn cách, cảnh báo IP) → mỗi lần một tài khoản → chờ tài khoản trước vào game hoặc lỗi → chờ `loginGapSec` → tài khoản kế. Có nút Dừng. Tài khoản đã trong game thì bỏ qua.

**Thoát:** đóng slot (như nút `×` của slot), rồi xoá dữ liệu đăng nhập của slot.

## 6. Quyết định

Bạn duyệt prototype và cho build; các điểm còn mở được chốt theo đề xuất:

1. **Mật khẩu:** (a) văn bản rõ trong file quyền `0600`, thư mục `0700`, ngoài repo. Ngang với hiện tại: game đã lưu mật khẩu rõ trong RMS mỗi slot. Thêm (b) mã hoá bằng mật khẩu chủ sau này là một lớp bọc quanh `AccountStore`, không phải viết lại.
2. **Cửa sổ riêng**, mở từ menu "Control Manager".
3. **Giới hạn IP:** chỉ cảnh báo khi số tài khoản không proxy vượt ngưỡng trong Cài đặt (mặc định 2). Không tự chặn.
4. **Tối đa 10 slot.** Tài khoản không có slot thì báo lỗi.

## 7. Rủi ro và giới hạn

- **Regen ghi đè `src/*/java`.** Code manager nằm ở `src/manager` (`:manager`); `ManagerHook.java` nằm ở `src/dragonboy252/manager/`, được thêm vào source set của `:game`. Regen không xoá hai thư mục này. Phần duy nhất chạm vào code sinh ra là một dòng `ManagerHook.tick();` ở đầu `GameCanvas.update`; `tools/manager/apply_hooks.py` chèn lại dòng này sau regen.
- **LOGINFAIL tự đăng nhập lại.** `Controller2.java:546–551`: khi server gửi `-102` với byte 1, client tự gửi lại `login` bằng tài khoản trong RMS. Manager không đổi hành vi này ở bản đầu.
- **`AutoReconnect` của mod** (mặc định tắt, `AutoReconnect.java:8`) tự đăng nhập lại khi mất kết nối. Manager không bật nó.
- **Phát hiện "sai mật khẩu":** snapshot ghi nội dung hộp thoại đang hiện; khi đang đăng nhập mà game quay lại màn chọn server hoặc hiện hộp thoại báo lỗi thì chuyển `FAILED`. Dự phòng: quá 45 s.
- **Bộ nhớ:** 10 bản game trong một JVM; cần đo heap thực tế khi test.

## 8. Kế hoạch implement

Mỗi bước có điểm kiểm; qua điểm kiểm mới commit và sang bước sau.

1. `ManagerHook` + `apply_hooks.py` + subproject `:manager` với `Launcher` và `GameLink`. Kiểm: build xanh; chạy `manager.jar`, có menu; nạp game vào slot 1, snapshot báo `SERVER_LIST` và danh sách server. Không đăng nhập.
2. `AccountStore` + test (đọc/ghi lại đủ trường, quyền file `0600`/thư mục `0700`, ghi qua file tạm). `ManagerWindow`: bảng, thêm/sửa/xoá, cài đặt. Kiểm: test xanh; thêm/sửa/xoá trên UI, khởi động lại vẫn còn.
3. `SlotController` + đăng nhập một tài khoản. Kiểm: tài khoản test vào Vũ trụ 4, trạng thái `LOADING → READY → LOGGING_IN → IN_GAME`; Thoát trả slot và xoá dữ liệu đăng nhập.
4. `LoginOrchestrator` + test với slot giả (giãn cách, dừng khi lỗi, không thử lại, bỏ qua tài khoản đã trong game, mở thêm slot tới 10). Kiểm thật: tài khoản test + một tên tài khoản **không tồn tại** (không dùng tài khoản thật với mật khẩu sai, tránh bị khoá).
