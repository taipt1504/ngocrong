# Audit bảo mật: Dragonboy250 v3.5 (mod "Hùng Hero") và HERO Emulator

Ngày: 2026-10-21. Phạm vi: `src/dragonboy252/java`, `src/taipt-emulator/java`, resource, loader gốc
(`decompiled/hero-emulator/sources/loader`). Phân tích tĩnh: không chạy game, không kết nối tới endpoint nào.

Phương pháp: skill `malware-audit` (scanner theo mẫu + truy vết thủ công từng hướng dữ liệu), Semgrep 1.181.0 (10 bộ
luật, chế độ important-only: 729 cảnh báo, 88% là cảnh báo "obfuscation" do code decompile, đã sàng lọc), so sánh với
MicroEmulator 2.0.4 gốc bằng `javap`, giải mã offline ảnh `icon.png`. Đường dẫn dưới đây tương đối với
`src/dragonboy252/java/nro/` (game) hoặc `src/taipt-emulator/java/` (emulator).

## Đã xử lý (2026-10-21)

Phạm vi xử lý theo mục tiêu của bản mod: các tính năng cheat/tự động (G3–G5, G9) là chủ đích của mod nên giữ nguyên.
Chỉ xử lý những gì có thể dùng làm trojan, theo dõi hoặc lấy cắp tài khoản, và các liên kết lạ.

| Mục | Thay đổi |
|---|---|
| G1 | Xoá `ModNotice` cùng các lời gọi trong `AutoThread` và `TaiptMod`; xoá `SplashScr.decodeTextFromImageLsb`; xoá bit ẩn trong `resources/icon.png` (giải mã lại ra chuỗi rỗng). Không còn `hunghero.id.vn` / `xtgem.com`. |
| G2 | Xoá hẳn `FirebaseRemoteControl`, `RemoteControlSetupForm`, mục menu "Điều Khiển Từ Xa", lời gọi trong `AutoThread` và các field `firebaseUrl`/`firebaseUserId`/`remoteControlMode`. Store cũ `Setup_Controller` bị manager xoá khỏi slot (`ModRms`). |
| I3 | Xoá `XorCipher` và `StringDecoder` (helper làm rối không được dùng). |
| E3 | Thêm `org.microemu.app.util.ProxyAuthenticator`: chỉ trả credential cho đúng host/port của proxy. |
| E5 | `platformRequest` chỉ mở `http`/`https` và phải được người dùng xác nhận. |

Liên kết còn lại trong source đều là chính thức hoặc vô hại: server và website TeaMobi (`*.teamobi.com`,
`ngocrongonline.com`, IP server game), Indonaga (`dragonball.indonaga.com`), `http://www.google.com` (nút Test proxy),
`127.0.0.1` (IPC). Jar gốc trong `docs/source/` vẫn chứa payload cũ: chỉ dùng jar build từ `src/`.

## Kết luận

**Không phát hiện trojan, keylogger hay đánh cắp tài khoản.**
- Tài khoản và mật khẩu chỉ được gửi tới server game chính thức qua `Service.login` / `requestRegister`.
- Không có `Runtime.exec`, code native, nạp class từ mạng, hook bàn phím ở mức hệ điều hành hay chụp màn hình.
- Text người dùng gõ không bị lưu hoặc chuyển đi đâu.

**Có hành vi ẩn và nhiều cấu hình mặc định nguy hiểm:**
- URL giấu trong ảnh, gọi về máy chủ của tác giả mod mỗi lần khởi động.
- Kênh điều khiển từ xa qua Firebase không xác thực (mặc định tắt).
- Tăng tốc độ nhân vật bật sẵn, có nguy cơ bị khoá tài khoản.
- Emulator: lộ mật khẩu proxy, proxy có lỗ hổng làm lộ IP thật, MIDlet chạy không sandbox.

| Mức | Game | Emulator |
|---|---|---|
| Critical | 0 | 0 |
| High | 0 | 0 |
| Medium | 5 | 5 |
| Low | 5 | 4 |
| Info | nhiều | nhiều |

## Game (Dragonboy250 v3.5)

### G1. URL ẩn trong `icon.png`, tự gọi về máy chủ tác giả mỗi lần chạy (medium, hidden-payload, đã xác nhận)
- **Bằng chứng:**
  - `ModNotice.java:10` lấy URL bằng `SplashScr.decodeTextFromImageLsb("/icon.png")`. Hàm giải mã ở `SplashScr.java:34-79`, đọc bit thấp kênh blue của từng pixel.
  - Giải mã offline `resources/icon.png` ra `https://hunghero.id.vn/Manager/NRO/notify.php`.
  - URL dự phòng `http://hung0410.xtgem.com/NRO/TeaMobi.txt` được ghép từ mảng ký tự (`ModNotice.java:11-57`).
  - Request được gửi ở `ModNotice.java:78-83` với User-Agent giả Chrome. `AutoThread.java:83` gọi nó, kể cả khi đang ở màn hình đăng nhập.
- **Hành vi:**
  - Mỗi phiên gửi 1 GET, không kèm dữ liệu game. Luôn bật, không có tuỳ chọn tắt, không thông báo cho người dùng.
  - Server biết được IP và thời điểm chạy, tức là đóng vai trò beacon đếm người dùng.
  - Nội dung trả về được hiện trong popup giả giao diện NPC (`ModNotice.checkShowNotice`) và trên dải chữ chạy cứ 180 giây (`AutoThread.java:47-55`). Nội dung này không tới được `Service`, lệnh mod hay `platformRequest`.
- **Tác động:** tác giả, hoặc bất kỳ ai kiểm soát 2 domain, hoặc kẻ MITM trên kênh HTTP dự phòng, có thể hiện nội dung tuỳ ý để lừa đảo. Nếu phản hồi có ít hơn 9 trường thì `elementAt(8)` ném lỗi ngay trong vòng update và game bị treo (G6).
- **Khuyến nghị:** gỡ `ModNotice`, hoặc chuyển sang opt-in với URL công khai, chỉ dùng HTTPS và kiểm tra số trường.

### G2. Điều khiển từ xa qua Firebase không xác thực (medium; nếu bật thì coi như high; remote-control, đã xác nhận)
- **Bằng chứng:**
  - `RemoteControlSetupForm.java:34-37`: mặc định `remoteControlMode = 1` (tắt), URL mặc định `https://nro-controller-default-rtdb.firebaseio.com`, `firebaseUserId` rỗng.
  - `FirebaseRemoteControl.java:21-66,94-99,112-171`.
  - Kết quả được đưa thẳng vào `TaiptMod.handleChatCommand` (`:50`).
- **Hành vi khi bật:**
  - Cứ 5 giây PATCH chỉ số nhân vật (sức mạnh, tiềm năng, HP, MP, sát thương, map, khu) lên `<url>/users/<userId>/chars/<tên>.json`.
  - Đọc `chat_cmd.json` về và chạy như một lệnh chat của mod.
  - Không có token xác thực, đường dẫn không được encode.
- **Lệnh từ xa chạy được:**
  - Không có lệnh giao dịch, cho vàng/đồ, đổi mật khẩu hay chat tự do.
  - Nhưng có các lệnh gây mất tài sản: `locdo` (vứt đồ trong danh sách), `tdlt` (mua item 521), `gb` + bán đồ, `chodau` (cho đậu), `ahs` (hồi sinh tốn ngọc), các lệnh tự dùng vật phẩm.
  - Có các lệnh gây nguy cơ bị khoá: `s`, `td` (tăng tốc), `sm`, `mv`, `g` (dịch chuyển).
  - Lệnh `out` thoát game.
- **Tác động:** ai ghi được vào database đều điều khiển được nhân vật. Với URL mặc định thì đó là database của tác giả mod.
- **Khuyến nghị:** để trống URL mặc định, bắt buộc xác thực Firebase, chỉ cho phép một danh sách lệnh vô hại, và ghi rõ dữ liệu nào bị gửi lên.

### G3. Tăng tốc nhân vật bật sẵn, dịch chuyển và gửi gói tin kiểu bot (medium, anti-cheat, đã xác nhận trong code)
- **Bằng chứng:**
  - `TaiptMod.java:9` đặt `charSpeed = 8`, trong khi bản gốc là 4 (`Char.java:110`).
  - `AutoThread.java:28` ghi đè `cspeed` mỗi 100 ms, đè luôn giá trị server gửi.
  - `TaiptMod.teleportTo` (`:976-986`) dịch chuyển bằng chuỗi `charMove`, được XMap, AutoPick, AutoTanSat và nhiều tính năng khác dùng.
  - Gói leo tường ở `TaiptMod.java:871-889`.
  - Các request định kỳ không có tuỳ chọn tắt: `openUIZone`, `pickItem(-1)`, `petInfo` (`TaiptMod.java:919-929`).
  - `CHECK_MOVE` không bị làm giả.
- **Tác động:** server dễ phát hiện, có nguy cơ khoá tài khoản. Không gây hại trên máy.
- **Khuyến nghị:** công bố rõ giá trị mặc định. Gõ `s4` để trả về tốc độ gốc.

### G4. Chế độ "vứt đồ" tự xác nhận mọi lần vứt đồ (medium, automation, đã xác nhận)
- **Bằng chứng:**
  - `Panel.java:4735-4745`: khi bật lọc đồ với hành động vứt, `itemRequest` gửi `useItem` ngay mà không hỏi Có/Không.
  - `AutoDropFilteredItems.java:5-16` vứt các item có ID trong danh sách, mỗi 100 ms. Danh sách mặc định là `"225"`.
- **Tác động:** trong lúc chế độ này bật, mọi lần vứt đồ thủ công, kể cả đồ có sao, đều không được hỏi lại. Đường đi này không áp dụng bộ lọc chặn đồ có sao/đồ set.
- **Chế độ:** tắt mặc định, không được lưu sang lần chạy sau.
- **Khuyến nghị:** chỉ tự xác nhận các index do chính `AutoDropFilteredItems` yêu cầu, và áp dụng bộ lọc đồ có sao/đồ set cho cả đường này.

### G5. Tự bán đồ (medium, automation, đã xác nhận)
- **Bằng chứng:** `AutoSellItems.java:11-54`.
- **Hành vi:** khi túi đầy hoặc còn N ô trống, mod về nhà, dịch chuyển tới NPC shop và bán đồ trong danh sách (bỏ qua đồ có sao/đồ set). Tắt mặc định.
- **Lỗi:** điều kiện ở `:31-32` thiếu ngoặc nên tác vụ có thể khởi động lại khi đang chạy.
- **Khuyến nghị:** cho xem trước danh sách sẽ bán và sửa điều kiện.

### G6–G10 (low)
- **G6.** Phản hồi notice lỗi định dạng làm treo vòng render (`ModNotice.java:165-175`, không có try/catch trên đường gọi). Mức tin cậy: nghi ngờ.
- **G7.** Mật khẩu game lưu dạng plaintext trong RMS (`LoginScr.java:515-516,535,671-672`). Mật khẩu proxy (`ProxySetupForm.java:51-54`) và URL/ID Firebase cũng plaintext. Phần mật khẩu game là hành vi của client gốc.
- **G8.** `CustomBackground` mở bất kỳ đường dẫn `file://` nào người dùng nhập. Chỉ đọc, dữ liệu chỉ dùng để tạo ảnh.
- **G9.** Chat trùng tên lệnh mod bị nuốt mất, không gửi lên server (`Service.java:632-645`). Một số lệnh không có trong `ReadMe.txt`: `sm`, `mv`, `sb`, `xy`, `checklag`, `akb`, `mk`, `view`.
- **G10.** Form proxy và danh sách server tuỳ chỉnh lưu cấu hình nhưng không đoạn code nào dùng tới. Không có server/proxy bên thứ ba nào được điền sẵn, nên không có chuyển hướng đăng nhập.

### Game: đã kiểm tra, không có vấn đề
- **Thông tin đăng nhập:** `rmsAcc`, `rmsPass`, `tfPass` chỉ đi tới `Service.login`/`requestRegister` hoặc hộp thoại trên máy. Không có hash/Base64 mật khẩu. `Res.outz` để trống nên không log ra đâu.
- **Mã định danh thiết bị:** `microedition.platform` chỉ gửi cho server game. IMEI đọc ra rồi bỏ.
- **Mạng:** bản gốc có 4 kênh: socket game, ModNotice, Firebase (opt-in), file nền trên máy. Sau G1, G2 chỉ còn socket game và file nền trên máy (`CustomBackground` ép `file:///`).
- **Code:** không có reflection, `Class.forName`, `Runtime.exec`, native. `XorCipher` và `StringDecoder` không có nơi nào gọi. `XorImageLoader` chỉ giải mã asset ảnh.
- **Bàn phím:** không có bộ đệm phím, phím không bị lưu hay gửi đi.
- **Tài sản:** không có tự giao dịch/tự cho đồ. Mọi lệnh `giaodich` đều nằm trong UI gốc.
- **Backdoor:** không có logic nào chỉ chạy cho một tên nhân vật hay ID cụ thể.

## Emulator (HERO Emulator)

### E1. Jar phát hành là loader mã hoá AES với key ghi cứng (medium, obfuscation, đã xác nhận)
- **Bằng chứng:** `loader/Bootstrap.java:33-35,131-186` giải mã `data.bin` rồi `defineClass` toàn bộ trong bộ nhớ.
- **Tác động:** che giấu code khỏi antivirus và người review. Một `data.bin` mới có thể đổi hành vi mà danh sách class bên ngoài không đổi.
- **Khuyến nghị:** dùng jar build từ `src/`, coi mọi bản còn chứa `data.bin` là chưa được audit.

### E2. Mật khẩu proxy lưu plaintext trong `~/.microemulator/hunghero_config2.xml` (medium)
- **Bằng chứng:** `Config.java:533-555,573-596,278-292`. File ghi bằng quyền mặc định, thường là 0644.
- **Khuyến nghị:** dùng keychain của hệ điều hành, hoặc đặt quyền file 0600.

### E3. `Authenticator.setDefault` toàn JVM làm lộ credential proxy (medium)
- **Bằng chứng:** `cldc/socket/SocketConnection.java:78-86` và `app/ui/swing/ProxyDialog.java:527-535`. Bản gốc không có đoạn này.
- **Tác động:** server game, web hoặc proxy của slot khác chỉ cần trả về `WWW-Authenticate: Basic` là lấy được user/pass của proxy.
- **Khuyến nghị:** chỉ trả credential khi `getRequestorType()==PROXY` và host/port khớp với proxy được gán.

### E4. Proxy theo slot có lỗ hổng: `ssl://` và `datagram://` đi thẳng (medium, privacy)
- **Bằng chứng:**
  - `cldc/ssl/Connection.java:46-62` và `cldc/datagram/Connection.java:45-48` không đi qua proxy.
  - `ProxyManager.getProxyForCurrentThread` (`:183-281`) trả về null khi không xác định được slot, và kết nối khi đó đi thẳng.
- **Tác động:** lộ IP thật, server có thể liên kết các tài khoản chạy nhiều slot với nhau.

### E5. `platformRequest` mở URL bất kỳ mà không hỏi (medium)
- **Bằng chứng:** `app/util/SlotEmulatorContext.java:61-71` gọi `Desktop.browse`, không giới hạn scheme. Bản gốc chỉ hiện thông báo.
- **Khuyến nghị:** hỏi xác nhận và chỉ cho phép `http`/`https`.

### E6–E9 (low)
- **E6.** IPC qua `127.0.0.1` (`SingleInstanceManager.java:63,160-186`) không xác thực. Mọi process trên máy đều gửi được `ACTIVATE` để emulator nạp và chạy một jar có sẵn trên đĩa. Hệ quả: trên máy dùng chung, người dùng khác có thể chạy code dưới quyền của anh. Có thể DoS bằng cách mở kết nối mà không gửi gì.
- **E7.** `SafeSecurityManager` cho phép mọi thứ trừ `exit`, và mọi slot dùng chung một JVM. Bản gốc cũng không có sandbox. **Một game jar độc hại có toàn quyền trên tài khoản người dùng**, kể cả đọc mật khẩu proxy (E2) và RMS của các slot khác. Trên Java 18+ thì `setSecurityManager` ném lỗi nên việc chặn `exit` cũng mất tác dụng.
- **E8.** Có kiểm tra thương hiệu bị làm rối (`Main.java:114-115,179-190`; `ProxyManager.java:54-66`). Nếu đổi tiêu đề "HERO Emulator" thì mọi kết nối mạng báo lỗi giả "Connection reset by peer".
- **E9.** Path traversal qua `MIDlet-Name` (thư mục RMS) và đường dẫn JSR-75. Đây là hành vi của bản gốc, JSR-75 tắt mặc định.

### Emulator: info
- TLS chấp nhận mọi chứng chỉ (`org/microemu/cldc/ssl/SslConnectionTrustAllManager.java`), giống bản gốc. Semgrep báo mức error.
- Tải jar qua HTTP thường (`MultiScreenPanel.java:289-338`), có thể bị đánh tráo.
- Nút "Test" proxy gửi `GET http://www.google.com`, chỉ khi người dùng bấm.
- Log ra console có host, port và username proxy, không có mật khẩu.
- Listener phím/chuột chỉ hoạt động trong cửa sổ của emulator, không phải hook toàn hệ thống. Phím `\` bị dùng làm phím bật chế độ ngủ.
- Clipboard chỉ được đọc khi người dùng dán.

### Emulator: đã kiểm tra, không có vấn đề
- Không phone-home, không kiểm tra cập nhật hay license, không telemetry. Chỉ có 1 URL ghi cứng (google.com khi test proxy) và 1 IP (127.0.0.1).
- Không đọc hay sửa gói tin của game. Socket/HTTP truyền thẳng, không có wrapper stream.
- Phần instrument bytecode giống hệt bản gốc. Không có `Runtime.exec`, native, `Robot`, hook bàn phím toàn hệ thống.
- Không có proxy mặc định của bên thứ ba. Không ghi file ngoài `~/.microemulator` trừ các thao tác do người dùng chọn.
- Các cảnh báo Semgrep về SSRF/path traversal đều nằm trong code mở kết nối/file theo yêu cầu của MIDlet hoặc người dùng (thiết kế của emulator). Không có đường nào cho bên ngoài điều khiển.

## Việc nên làm trước khi phát hành bản mod
1. Gỡ `ModNotice` (G1) và thay `icon.png` bằng ảnh sạch.
2. Bỏ URL Firebase mặc định, thêm xác thực và danh sách lệnh được phép (G2).
3. Đặt `charSpeed` mặc định về 4 và tắt các request định kỳ không cần thiết (G3).
4. Sửa đường tự xác nhận vứt đồ (G4) và điều kiện bán đồ (G5).
5. Emulator: sửa `Authenticator` (E3), cho `ssl`/`datagram` đi qua proxy (E4), hỏi xác nhận trước `platformRequest` (E5), thêm token cho IPC (E6), đặt quyền 0600 cho file cấu hình (E2).
6. Không chạy game jar không rõ nguồn trong emulator này (E7).
