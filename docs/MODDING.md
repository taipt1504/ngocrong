# Bản đồ source cho dev mod

Tên class, field, method trong `src/` được sinh từ `mappings/*.tsv` (xem mục cuối). Mọi identifier đều đã có tên;
field chỉ khai báo/ghi mà không đọc mang tiền tố `unused`. Tên member game đã đối chiếu với client C# (pk9r/Dragonboy):
khi so khớp thân hàm cho kết quả rõ ràng thì dùng tên C#. Mọi tham số và biến local đều có tên (biến local đặt theo kiểu
dữ liệu, ví dụ `b0`, `mgraphicsx`). Phần lớn tên field/method, khoảng 85 class của game
và hầu hết class trong `emu` do AI đặt từ việc đọc code, chưa được kiểm tra hết — gặp tên sai thì sửa mapping.

## Game — `src/dragonboy250/java/nro`

### Khởi động và cấu hình kết nối

| Ở đâu | Nội dung |
|---|---|
| `hero69` | MIDlet chính (`MIDlet-1` trong manifest — giữ nguyên tên). `IP = "112.213.94.23"`, `PORT = 14445`, `VERSION = 248`, `IP2`/`PORT2` cho kết nối thứ hai |
| `ServerListScreen` | Danh sách server cứng (`smartPhoneVN`, ... — `dragonN.teamobi.com`, `dragon.indonaga.com`), chọn server rồi ghi đè `hero69.IP`/`PORT` |
| `LoginScr`, `Controller2`, `ServerListScreen`, `RegisterScreen` | Chuỗi phiên bản client `"2.5.0"` gửi khi login/đăng ký; `Controller` gửi `microedition.platform + "|2.5.0"` |
| `mResources` | Chuỗi giao diện theo ngôn ngữ; `T3` là bộ chuỗi tiếng Indonesia |
| `Rms` | Lưu RMS: `acc`, `pass`, `check`, `ResVersion`, ... |
| `XorImageLoader` | Ảnh trong `/x<zoom>` được XOR; giải mã thất bại thì đọc ảnh thường |

### Mạng

| Ở đâu | Nội dung |
|---|---|
| `mSocket`, `Session_ME` | Socket TCP và mã hoá XOR phiên (`readKey`/`writeKey`) |
| `Service` | Gửi message lên server (`login`, `chat`, `useItem`, `requestChangeMap`, `setClientType`, ...) |
| `Controller.onMessage(Message)` | Bộ phân luồng message nhận về theo `cmd`; `Controller2` chứa các handler phụ |
| `Cmd` | Hằng số id lệnh mạng (tên theo client C#). Id chính và id lệnh con (`messageNotLogin`/`messageNotMap`/`messageSubCommand`) đã thay số bằng hằng; id trùng giá trị vẫn là số |
| `MessageCollector` | Luồng đọc message, trao đổi key (cmd -27) và cờ kết nối thứ hai |

### Lõi game

`GameCanvas` (vòng lặp vẽ/cập nhật), `GameScr` (màn chơi), `Panel` (mọi bảng UI: túi đồ, shop, bang, ...),
`Char` (nhân vật), `Mob`, `Npc`, `Item`/`ItemTemplate`, `TileMap`, `Skill`, `Effect*`, `mGraphics`, `mFont`.

### Mod "Hùng Hero" (Dragonboy250 v3.5)

| Ở đâu | Nội dung |
|---|---|
| `HeroMod` | Trung tâm mod: toàn bộ cấu hình mod (field static), `handleChatCommand` (lệnh chat: `xmap`, `gb`, `tdlt`, ...), `update()` gọi mỗi frame từ `GameScr` |
| `HeroMenu` | Menu "MENU HÙNG HERO" và `perform(int, Object)` xử lý lựa chọn |
| `AutoThread` | Luồng tick ~100 ms gọi mọi tính năng auto |
| `Auto*`, `XMap`/`XmapStep`, `PathFinder`/`AutoMove`, `BossNotify`, `BossZoneScanner`, `AvoidBoss`, `GoBack`, `AutoReconnect`, `FarmStats`, `HideObjects`, `ReduceGraphics`, `CustomBackground` | Từng tính năng auto/tiện ích |
| `*SetupForm`, `ModSettingInput` | Form cài đặt (LCDUI), mỗi form lưu một RMS store `Setup_*` |
| `ProxySetupForm`, `AddServerForm`, `SaveServerIpThread` | Proxy (HTTP/SOCKS5) và server tuỳ chọn (RMS `Setup_Proxy`, `List_Server`) |
| `ModNotice` | Tải thông báo/phiên bản mới; URL giấu trong bit thấp của `/icon.png` (`SplashScr.decodeTextFromImageLsb`) |
| `FirebaseRemoteControl`, `RemoteControlSetupForm` | Điều khiển từ xa qua Firebase (xem cảnh báo dưới) |

### Kết nối ra ngoài cần biết

- Server game: `112.213.94.23:14445` và các server trong `ServerListScreen`.
- Khi khởi động, `ModNotice` gọi URL giấu trong `/icon.png`. Lúc chạy thử, URL này là
  `https://hunghero.id.vn/Manager/NRO/notify.php`.
- `FirebaseRemoteControl` mặc định tắt (`HeroMod.remoteControlMode = 1`). Khi bật trong `RemoteControlSetupForm`, nó
  5 giây một lần gửi chỉ số nhân vật lên `<firebaseUrl>/users/<userId>/chars/<tên>.json`, rồi đọc `chat_cmd.json` và
  chạy nội dung như một lệnh chat. Ai ghi được vào database đó sẽ điều khiển được nhân vật. URL mặc định:
  `https://nro-controller-default-rtdb.firebaseio.com`.

## Emulator — `src/hero-emulator/java`

| Ở đâu | Nội dung |
|---|---|
| `org.microemu.app.Main` | Cửa sổ chính, menu, tham số dòng lệnh (`Common`) |
| `org.microemu.app.ui.swing.MultiScreenPanel`, `EmulatorSlotPanel` | Nhiều tab game; mỗi slot có device, RMS, display riêng |
| `org.microemu.app.ui.swing.ProxyDialog`, `MemoryDialog` | Proxy theo slot, quản lý bộ nhớ |
| `org.microemu.app.classloader.MIDletClassLoader`, `ClassPreprocessor` | Nạp và instrument class MIDlet (dùng ASM trong `emu`) |
| `emu.*Listener`, `emu.Main*`, `emu.menu*` | Listener của menu/cửa sổ được tách ra từ class gốc |
| `emu.AutoSleepCanvas`, `MainAutoSleepListener` | Chế độ ngủ (phím 92) |
| `emu.ClassReader`, `ClassWriter`, `MethodWriter`, ... | ASM được nhúng |
| `emu.MidiAudioPlayer`, `SampledAudioPlayer` | Âm thanh |

## Đổi tên

- Trước khi sửa code: thêm/sửa dòng trong `mappings/game.tsv` hoặc `mappings/emulator.tsv` rồi chạy
  `tools/decompile/regen_*.sh`. Lệnh này ghi đè `src/*/java`.
- Sau khi đã sửa code tay: đổi tên bằng refactor của IDE (Shift+F6 trong IntelliJ), không chạy regen nữa.
- Đề xuất đổi tên viết theo tên hiện tại trong `src` có thể chuyển sang khoá mapping bằng
  `tools/decompile/translate_names.py <WORK>/mapped.jar.names.tsv <proposals.tsv>`.
