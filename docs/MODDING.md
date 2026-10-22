# Bản đồ source cho dev mod

Tên class, field, method trong `src/` được sinh từ `mappings/*.tsv` (xem mục cuối). Mọi identifier đều đã có tên;
field chỉ khai báo/ghi mà không đọc mang tiền tố `unused`. Tên member game đã đối chiếu với client C# (pk9r/Dragonboy):
khi so khớp thân hàm cho kết quả rõ ràng thì dùng tên C#. Mọi tham số và biến local đều có tên (biến local đặt theo kiểu
dữ liệu, ví dụ `b0`, `mgraphicsx`). Phần lớn tên field/method, khoảng 85 class của game
và hầu hết class từng nằm trong package `emu` do AI đặt từ việc đọc code, chưa được kiểm tra hết — gặp tên sai thì sửa mapping.

## Game — `src/dragonboy250/java/nro`

| Package | Nội dung |
|---|---|
| `nro` | `TaiptMidlet` (MIDlet), `GameCanvas`, `TCanvas`; `ManagerHook` của Control Manager (ở `src/dragonboy250/manager`) |
| `nro.net` | Socket, phiên, `Message`, `Service` (gửi), `Controller`/`Controller2` (nhận), `Cmd` |
| `nro.screen` | Các màn hình `mScreen`: `GameScr`, `LoginScr`, `ServerListScreen`, `SplashScr`, ... |
| `nro.ui` | `Panel`, `Menu`, `Command`, hộp thoại, chat, ô nhập, cuộn |
| `nro.gfx` | `mGraphics`, `mFont`, ảnh và ảnh nhỏ, âm thanh, `Point`/`Line` |
| `nro.effect` | Hiệu ứng, đạn, vẽ skill |
| `nro.model` | Dữ liệu game: `Char`, `Mob`, `Npc`, `Item*`, `Skill*`, bang, boss |
| `nro.map` | `TileMap`, waypoint, teleport, nền map |
| `nro.util` | `Res`, `Rms`, `mResources`, `mSystem`, `MyVector`, ... |
| `nro.mod` | Mod: `TaiptMod`, `TaiptMenu`, `AutoThread`, overlay, lệnh chat, Firebase |
| `nro.mod.auto` | Từng tính năng auto/tiện ích |
| `nro.mod.xmap` | `XMap`, `XmapStep`, `PathFinder`, `AutoMove` |
| `nro.mod.form` | Form cài đặt `*SetupForm`, proxy, server tuỳ chọn |

### Khởi động và cấu hình kết nối

| Ở đâu | Nội dung |
|---|---|
| `TaiptMidlet` | MIDlet chính (`MIDlet-1` trong manifest; tên gốc `hero69`). `IP = "112.213.94.23"`, `PORT = 14445`, `VERSION = 248`, `IP2`/`PORT2` cho kết nối thứ hai |
| `ServerListScreen` | Danh sách server cứng (`smartPhoneVN`, ... — `dragonN.teamobi.com`, `dragon.indonaga.com`), chọn server rồi ghi đè `TaiptMidlet.IP`/`PORT` |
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

### Mod (bản gốc "Hùng Hero" trong Dragonboy250 v3.5, nhãn nay đổi thành TaiPT.DEV)

| Ở đâu | Nội dung |
|---|---|
| `TaiptMod` | Trung tâm mod: toàn bộ cấu hình mod (field static), `handleChatCommand` (lệnh chat: `xmap`, `gb`, `tdlt`, ...), `update()` gọi mỗi frame từ `GameScr` |
| `TaiptMenu` | Menu "MENU TaiPT.DEV" (bản gốc: "MENU HÙNG HERO") và `perform(int, Object)` xử lý lựa chọn |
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
- `FirebaseRemoteControl` mặc định tắt (`TaiptMod.remoteControlMode = 1`). Khi bật trong `RemoteControlSetupForm`, nó
  5 giây một lần gửi chỉ số nhân vật lên `<firebaseUrl>/users/<userId>/chars/<tên>.json`, rồi đọc `chat_cmd.json` và
  chạy nội dung như một lệnh chat. Ai ghi được vào database đó sẽ điều khiển được nhân vật. URL mặc định:
  `https://nro-controller-default-rtdb.firebaseio.com`.

## Emulator — `src/taipt-emulator/java`

| Ở đâu | Nội dung |
|---|---|
| `org.microemu.app.Main` | Cửa sổ chính, menu, tham số dòng lệnh (`Common`) |
| `org.microemu.app.ui.swing.MultiScreenPanel`, `EmulatorSlotPanel` | Nhiều tab game; mỗi slot có device, RMS, display riêng |
| `org.microemu.app.ui.swing.ProxyDialog`, `MemoryDialog` | Proxy theo slot, quản lý bộ nhớ |
| `org.microemu.app.classloader.MIDletClassLoader`, `ClassPreprocessor` | Nạp và instrument class MIDlet (dùng ASM trong `org.microemu.asm`) |
| `org.microemu.app.Main*Listener`, `Menu*Listener`, ... | Listener của menu/cửa sổ (inner class bị obfuscator tách ra, nay nằm cạnh class gốc) |
| `org.microemu.app.AutoSleepCanvas`, `MainAutoSleepListener` | Chế độ ngủ (phím 92) |
| `org.microemu.asm.ClassReader`, `ClassWriter`, `MethodWriter`, ... | ASM được nhúng |
| `org.microemu.midp.media.audio.MidiAudioPlayer`, `SampledAudioPlayer` | Âm thanh |

## Đổi tên

- Trước khi sửa code: thêm/sửa dòng trong `mappings/game.tsv` hoặc `mappings/emulator.tsv` rồi chạy
  `tools/decompile/regen_*.sh`. Giá trị có package (`nro/model/Char`) chuyển class sang package đó.
- Sửa code tay trong `src/*/java` được giữ dưới dạng patch: commit, chạy `tools/decompile/save_patches.sh`, commit
  `tools/decompile/patches/`. Regen áp lại patch nên không làm mất sửa tay.
- Đề xuất đổi tên viết theo tên hiện tại trong `src` có thể chuyển sang khoá mapping bằng
  `tools/decompile/translate_names.py <WORK>/mapped.jar.names.tsv <proposals.tsv>`.
