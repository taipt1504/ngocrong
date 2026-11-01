# nro-mod: hướng dẫn cài và sử dụng

Bản **1.0.0-beta.4** (01/11/2026). Đây là bản thử: có thể còn lỗi. Hãy dùng thử với tài khoản phụ trước.

nro-mod gồm ba file:
- **Control Manager** (`manager.jar`): quản lý nhiều tài khoản Ngọc Rồng Online, đăng nhập, bật tắt mod;
- **emulator** (`emulator.jar`): chạy game J2ME trên máy tính, mỗi tài khoản một slot;
- **game đã mod** (`game.jar`).

Mọi tính năng mod chỉ chỉnh trong Control Manager. Trong game không có menu mod.

## 1. Yêu cầu

- Windows 10/11, macOS 12 trở lên hoặc Linux có giao diện.
- **Java 21 trở lên** (bản này đã chạy thử trên Java 21). Nếu máy chưa có Java, tải bản "JDK 21 LTS" tại
  <https://adoptium.net> rồi cài như phần mềm bình thường.
- RAM: mức `-Xmx2g` mặc định dùng được cho vài slot. Nhiều slot hơn xem mục 7.

## 2. Cài

1. Giải nén file `nro-mod-1.0.0-beta.4.zip` vào một thư mục, ví dụ `Documents/nro-mod`.
2. Giữ nguyên các file trong thư mục giải nén (`manager.jar`, `emulator.jar`, `game.jar`, các file `start.*`), không
   tách riêng file nào.
3. Chạy:
   - **Windows:** nhấp đúp `start.bat`;
   - **macOS:** nhấp đúp `start.command`. Lần đầu macOS có thể chặn file tải từ mạng: nhấp chuột phải vào file →
     **Open** → **Open**. Nếu báo không có quyền chạy, mở Terminal trong thư mục đó và gõ `chmod +x start.command`;
   - **Linux:** `./start.sh`.

Cửa sổ emulator mở ra cùng cửa sổ **Control Manager**. Lỡ đóng Control Manager thì mở lại bằng menu
**Control Manager → Mở Control Manager** trên cửa sổ emulator.

Nâng cấp lên bản mới: giải nén bản mới, rồi chạy file `start.*` của bản mới. Tài khoản và cài đặt nằm ngoài thư mục
cài (mục 6), nên được giữ nguyên.

## 3. Bắt đầu

### Thêm tài khoản

Tab **Tài khoản** → **Thêm**, rồi nhập:
- tên gợi nhớ, tài khoản, mật khẩu;
- server (ví dụ Vũ trụ 15);
- slot ưu tiên, nếu muốn;
- proxy, nếu có. Proxy khai trong menu `HERO → Proxy` của emulator.

Nhấp đúp một dòng để sửa. Ô **Tự đăng nhập lại** bật sẵn cho mọi tài khoản: manager tự vào lại game sau khi rớt
mạng, server quá tải hoặc bảo trì. Bỏ tích nếu không muốn. Sai mật khẩu hoặc tài khoản bị khoá thì manager dừng,
không thử lại.

### Đăng nhập

- **Đăng nhập**: đăng nhập tài khoản đang chọn. Manager tìm slot trống, nạp game rồi đăng nhập như người chơi bấm.
- **Đăng nhập tất cả**: đăng nhập các tài khoản đã tích, hoặc tất cả nếu chưa tích dòng nào. Mỗi tài khoản cách nhau
  10 s; đổi mức này trong **Cài đặt**.
- **Thoát**: đóng slot của tài khoản.

Lần đầu mỗi slot tự tải dữ liệu game, như khi cài game lần đầu. Server báo "Hệ thống đang quá tải" thì manager chờ
rồi tự thử lại.

### Nhóm mod

Mod được bật theo **nhóm**. Mỗi nhóm là một bộ cài đặt; một nhóm dùng được cho nhiều tài khoản.

1. Tab **Nhóm mod** → **Thêm** (hoặc **Nhân bản** một nhóm có sẵn).
2. Bật các thẻ tính năng cần dùng, chỉnh thông số trong thẻ, rồi bấm **Lưu**.
3. Tab **Tài khoản**: chọn tài khoản → **Gán nhóm…**.
4. Tài khoản đang trong game nhận cài đặt ngay khi lưu nhóm. Bấm **Áp dụng mod** để áp lại.

Thẻ nào tiêu vàng, ngọc hoặc item thì manager hỏi lại trước khi lưu.

## 4. Các nhóm tính năng

| Nhóm | Làm gì |
|---|---|
| Auto luyện tập | Tàn sát: đánh quái liên tục. Có TDLT thì dịch chuyển, không có thì đi bộ như người chơi. Có Go back (về chỗ cũ sau khi chết hoặc rớt mạng; khi Tự đổi khu hoặc Săn boss sự kiện bật, và Rà boss sau khi đăng nhập lại, thì chỉ về map, khu do tính năng đó chọn), chọn skill, chọn loại quái, đóng băng quái, tự đổi khu khi hết quái |
| Auto map | Map đích (tự đi tới khi vào game), phương tiện (capsule), tốc chạy (mặc định 0 = tốc server gửi). Nút **Đi tới map…** trên tab Tài khoản |
| Auto boss | Đánh boss theo danh sách tên, rà boss qua nhiều khu bằng nhiều tài khoản cùng nhóm |
| Auto nhặt | Item cần nhặt, item không nhặt, item tự bỏ |
| Auto đậu thần | Thẻ Đậu thần: ăn đậu theo % HP/KI, cho đệ ăn khi đệ xin, thu hoạch, xin và cho đậu trong bang |
| Auto skill | Tự dùng skill khi hồi xong, khoá skill không cho bấm nhầm |
| Cấu hình đồ hoạ | Bớt đồ hoạ, ẩn quái, ẩn người, tốc game. Nên bật khi chạy nhiều slot |
| Cấu hình hiển thị | Bảng thông tin; Thông báo boss: tắt, mọi boss, hoặc chỉ boss có tên trong danh sách của Auto boss |
| Auto item | Tự dùng lại các item có thời hạn khi hết hiệu lực; thẻ TDLT (tự động luyện tập) |
| Auto up đệ | Trạng thái đệ (cả trạng thái khi đệ đạt sức mạnh), đánh quái khi đệ gọi, chống mất kết nối, Cờ khi bị đánh (tắt cờ, bật lại sau), Bùa x2 đệ |
| Auto login | Tự đăng nhập lại |
| Auto chat | Chat tự động theo danh sách câu |
| Lịch sử nhặt | Ghi lại các món server xác nhận đã nhặt |
| Săn boss sự kiện | Săn sinh vật Halloween (mục 5) |

Một số cơ chế mod tự làm, không có ô cài đặt. Ví dụ: khi chết rồi về nhà, nhân vật ăn đùi gà trên sàn cho đầy HP và
KI rồi mới đi tiếp.

## 5. Săn boss sự kiện Halloween

Sự kiện kéo dài tới 23:59 ngày 17/11/2026.

1. Tạo một nhóm. Trong nhóm tính năng **Săn boss sự kiện**, bật thẻ **Săn boss Halloween**, rồi chọn loại cần săn
   ở thẻ **Boss cần săn**. **Zombie** được bật sẵn, vì nó rơi cải trang và pet.
2. Ma trơi và Dơi nhí chỉ rơi Ngọc Bí khi trong hành trang có **Túi Đựng Ngọc**. Không có túi thì mod bỏ qua hai loại
   này và báo trong log.
3. Gán nhóm cho tài khoản rồi đăng nhập. Mod tự đi các map của loại đã chọn, đổi khu tìm boss, đánh, rồi nhặt đồ.
4. Theo dõi trong tab **Tài khoản → Xem nhanh → Săn boss**: số boss đã hạ, số con mỗi giờ, đồ nhặt theo từng boss.

Cách mod săn:
- **Có TDLT:** luôn dịch chuyển tới boss bằng một bước, xa bao nhiêu cũng vậy, như client gốc có TDLT. Nhân vật
  đáp xuống mặt đất dưới boss. Boss bay trên biển hoặc ở chỗ không đứng được thì mod chờ, không nhảy qua lại.
- **Không TDLT:** đánh như client gốc, đi bộ; gặp tường hoặc bậc thì leo qua.
- **Zombie tự nổ khi chết:** mod đổi khu ngay khi Zombie chết.
- Khi bật Săn boss Halloween, Tàn sát và Auto boss tạm đứng ngoài.

Khi chạy thử 3 tài khoản trên Vũ trụ 15, Zombie đã rơi Pet ma dơi, CT Lý Tiểu Nương Bikini, Rồng nhí 2 sao và vàng.

## 6. Dữ liệu và sao lưu

- Tài khoản, nhóm mod và cài đặt nằm trong `~/.microemulator/manager/`. Trên Windows là
  `%USERPROFILE%\.microemulator\manager\`. Thư mục này nằm ngoài thư mục cài.
- **Mật khẩu được lưu dạng chữ thường**, giống game gốc lưu trong máy. Thư mục chỉ tài khoản người dùng hiện tại đọc
  được. Không chia sẻ thư mục này.
- Chuyển sang máy khác: tab Tài khoản → nút xuất/nhập → **Xuất cấu hình…**. Sau đó trên máy mới chọn
  **Nhập cấu hình…**. File xuất có mật khẩu, trừ khi bỏ tích "Kèm mật khẩu". Không gửi file đó cho người khác.
- Mod chỉ kết nối tới server game, hoặc qua proxy của bạn. Mod không gửi dữ liệu đi nơi khác.

## 7. Chạy nhiều tài khoản

- **Cài đặt → Heap và JVM…** cho biết mỗi slot tốn bao nhiêu bộ nhớ, và cần `-Xmx` bao nhiêu cho số slot bạn muốn.
- Để tăng `-Xmx`, mở file `start.*` bằng trình soạn thảo và sửa `-Xmx2g`, ví dụ thành `-Xmx4g`.
- **Cài đặt → Số slot tối đa**: mặc định 10.
- Bật nhóm **Cấu hình đồ hoạ** cho các slot treo lâu để bớt tốn CPU.
- Server giới hạn số tài khoản trên một IP, mức giới hạn không công bố. Nhiều tài khoản nên dùng proxy.

## 8. Lỗi thường gặp

| Hiện tượng | Cách xử lý |
|---|---|
| Nhấp đúp `start.*` không thấy gì, hoặc báo không tìm thấy Java | Cài Java 21 trở lên (mục 1), rồi chạy lại |
| Cửa sổ Terminal hiện `error Cannot set SafeSecurityManager … UnsupportedOperationException` | Vô hại: Java mới không cho cài Security Manager. Control Manager vẫn mở bình thường |
| macOS báo "cannot be opened" | Nhấp chuột phải → Open (mục 2) |
| Log báo "Chưa có file game" | Đặt `game.jar` cùng thư mục với `start.*`, hoặc chọn file trong **Cài đặt** |
| "Hệ thống đang quá tải" khi đăng nhập | Server đông. Bật **Tự đăng nhập lại** để manager tự thử lại |
| Game chậm, máy nóng khi chạy nhiều slot | Bật **Cấu hình đồ hoạ**, giảm số slot, tăng `-Xmx` (mục 7) |
| Slot báo hết bộ nhớ (OutOfMemoryError) | Tăng `-Xmx` (mục 7) |

## 9. Giới hạn đã biết của bản beta

- Đường leo tường khi săn boss mà không có TDLT chưa được thử trên server thật.
- Dơi nhí chưa gặp lần nào nên chưa thử.
- Server có thể đổi cơ chế sự kiện bất cứ lúc nào.

Gặp lỗi, hãy gửi cho người phát hành: thời điểm xảy ra, việc đang làm, và vài dòng log trong tab của tài khoản đó.
Xoá tên tài khoản và mật khẩu khỏi log trước khi gửi.
