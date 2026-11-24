# nro-mod: hướng dẫn cài và sử dụng

Bản **1.0.0-beta.22** (24/11/2026). Đây là bản thử: có thể còn lỗi. Hãy dùng thử với tài khoản phụ trước.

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

1. Giải nén file `nro-mod-1.0.0-beta.22.zip` vào một thư mục, ví dụ `Documents/nro-mod`.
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

### Cửa sổ Control Manager

Thanh bên trái có sáu mục: **Tổng quan**, **Tài khoản**, **Nhóm mod**, **Nhật ký**, **Thống kê**, **Cài đặt** (⌘1…⌘6
trên macOS, Ctrl+1…Ctrl+6 trên Windows và Linux; Cài đặt nay là ⌘6).

- **Tổng quan**: mọi tài khoản dạng thẻ hoặc dạng bảng (quái/giờ, TN/giờ, sức mạnh đệ), cảnh báo cần xử lý (captcha,
  mất kết nối, đăng nhập lỗi). Nhấp một thẻ để mở **ngăn chi tiết** bên phải: sư phụ, đệ tử, hành trang, lịch sử nhặt,
  săn boss và nhật ký của tài khoản đó. Esc đóng ngăn. Danh sách slot của emulator nằm ở dải **Slot emulator** cuối mục.
- **Thanh trên** luôn có: ô **Tìm hoặc gõ lệnh** (⌘K / Ctrl+K), kết quả áp mod gần nhất ("Đã áp 8/8 slot"), nút đỏ
  **Dừng tất cả** (bấm lại để **Tiếp tục**; nhấp chuột phải: **Dừng tất cả và dừng hàng đăng nhập**), nút **chế độ
  riêng tư** (hình con mắt), nút sáng/tối và bảng phím tắt.
- Cửa sổ manager mở lại đúng chỗ và cỡ lần trước (cả sau "Xếp cạnh nhau"); nếu màn hình đó không còn, cửa sổ mở giữa
  màn hình.
- **Lần đầu** (chưa có tài khoản nào) manager mở ba bước **Bắt đầu**: thêm tài khoản, tạo nhóm mod, đăng nhập. Bước
  nào cũng bỏ qua được. Mở lại bằng bảng lệnh: "Hướng dẫn bắt đầu". Từ đó đầu mục Tổng quan có thẻ **Bắt đầu** đánh dấu ba
  việc (có tài khoản, có tài khoản trong một nhóm mod, đã vào game một lần), mỗi việc chưa xong có nút làm ngay. Thẻ tự
  ẩn hẳn khi đủ ba việc, hoặc khi bấm ×.
- **Băng đỏ / vàng** dưới thanh trên báo việc cần xử lý: không lưu được file (**Thử lại**, **Mở thư mục**), liên kết
  hỏng tới một slot (**Nạp lại slot**: hỏi một lần, rồi thoát và tự đăng nhập lại các tài khoản ở slot đó;
  **Sao chép chi tiết lỗi**, **Mở slot**), game bản cũ (dùng `game.jar` đi cùng `manager.jar` trong cùng bản phát
  hành).
- **Thông báo nhỏ** (cuối cửa sổ, kèm một dòng nhật ký) khi một tài khoản bị người chơi đánh và đã rời khu (tên người
  đánh chỉ hiện khi tắt chế độ riêng tư), hoặc rời khu vì gặp boss không có trong danh sách boss.
- **Thanh dưới**: số tài khoản trong game, đang đăng nhập, lỗi, hàng đợi "Đăng nhập tất cả" (kèm nút **Dừng hàng**),
  heap đang dùng.
- **Bảng lệnh** (⌘K / Ctrl+K): gõ không cần dấu, ví dụ "dang nhap tk 2", "tan sat", "xuat cau hinh". Bảng lệnh có
  mọi thao tác, từng tài khoản, từng nhóm, từng thẻ tính năng và từng mục cài đặt.

Phím tắt (trên Windows và Linux thay ⌘ bằng Ctrl):

| Phím | Việc |
|---|---|
| ⌘K | Bảng lệnh |
| ⌘1 … ⌘6 | Chuyển mục |
| ⌘F | Tìm trong mục đang mở |
| ⌘N | Thêm tài khoản (ở Nhóm mod: thêm nhóm) |
| ⌘L | Đăng nhập các tài khoản đang chọn |
| ⌘S / ⌘Enter | Lưu nhóm / Lưu và áp dụng |
| ⌘Z / ⌘⇧Z | Hoàn tác / làm lại trong nhóm đang sửa |
| ⌘⇧. | Dừng tất cả / Tiếp tục |
| ⌘/ | Bảng phím tắt |
| Esc | Đóng ngăn chi tiết, bảng lệnh |

Các phím trên chỉ có trong cửa sổ Control Manager.

### Chế độ riêng tư

Nút con mắt trên thanh trên (hoặc **Cài đặt → Hiển thị**, hoặc bảng lệnh "riêng tư") che tên trên màn hình: tài khoản
hiện là "TK 1", "TK 2"… theo thứ tự trong danh sách, tên đăng nhập và tên nhân vật thành "•••" ở bảng, thẻ, ngăn chi
tiết, nhật ký, hộp xác nhận (Xoá, Thoát, Đăng nhập tất cả, Gán nhóm, Tiếp tục, Toạ độ), thông báo nhỏ, và dải trên mỗi
ô emulator ghi "Slot n". Dữ liệu đã lưu không đổi. Bật trước khi chia sẻ màn hình hoặc chụp ảnh. Hộp **Sửa tài khoản**
vẫn hiện tên thật (đó là chỗ sửa).

### Cửa sổ emulator

- Mỗi ô slot có một dải trên: chấm trạng thái (xanh trong game, cam đang đăng nhập, đỏ mất kết nối hoặc lỗi), số slot,
  tên gợi nhớ, map và khu, HP. Dấu tam giác báo captcha hoặc HP thấp; di chuột lên dải để đọc thành chữ. Dải chỉ hiện
  **tên gợi nhớ** bạn đặt; tài khoản chưa có tên gợi nhớ hiện "Slot n".
- Captcha: viền ô nhấp nháy đỏ và cửa sổ emulator được đưa lên trước. Trả lời bằng tay.
- Nhấp một ô: tài khoản đó được chọn trong manager (bảng, thẻ, ngăn chi tiết nếu đang mở). Chọn tài khoản trong
  manager: ô đó thành ô đang chọn (viền vàng). Nhấp chuột phải một tài khoản → **Mở slot trong emulator** đưa cửa sổ
  emulator lên trước.
- **Nhấp đúp dải trên của ô** (không phải ảnh game) hoặc menu **Xem → Phóng to**: ô đó phóng lớn, các ô khác thành dải
  nhỏ bên phải. Nhấp đúp lại để trở về lưới.
- Menu **Xem**: kiểu lưới / thanh tab, phóng to, **Hiển thị mịn**. Menu "Scaled display" cũ đã bỏ: mỗi ô tự vẽ ở cỡ
  nét nhất vừa khung.
- Bảng lệnh "Xếp cạnh nhau": manager nửa trái màn hình, emulator nửa phải.

### Phím tắt trong game

Bật sẵn (thẻ **Phím tắt bàn phím** trong **Cấu hình hiển thị → Bảng thông tin** của nhóm mod). Mỗi phím chạy đúng nút
trên màn hình, không gửi thêm gì:

| Phím | Việc |
|---|---|
| B | Mở hành trang |
| K | Mở kỹ năng |
| Z | Đổi khu (như mục "Đổi khu" trong Chức năng; chết thì báo như game) |
| M | Bản đồ |
| 1 … 9 khi đang mở menu không tiêu tiền, không dịch chuyển (ví dụ chọn ô skill) | Chọn dòng 1 … 9 |
| 0 … 9 khi đang mở danh sách khu | Vào khu có số đó |
| Chuột phải lên một vật phẩm (hành trang, cửa hàng, rương, nâng cấp, giao dịch) | Mở ngay menu của vật phẩm đó |

- Số chỉ chọn dòng trên menu an toàn. Menu của NPC hay server, và menu có dòng mua, bán, nâng cấp, ép, đổi, dùng, bỏ,
  dịch chuyển, đi tới, về nhà hay ghi giá, giữ phím như game gốc: 2/4/6/8 dời dòng sáng, 5 chạy dòng đang sáng. Bấm
  nhầm số không bao giờ mua hay dịch chuyển.
- Phím không chạy khi đang gõ chat, có hộp thoại, có captcha quái (chữ lúc đó gửi cho server như game gốc).
- `I` không dùng cho hành trang: game gốc dùng q, w, e, r, t, y, u, i, o, p cho ô skill.
- Tắt thẻ thì B, K, Z, M mở ô chat như game gốc, số về như game gốc, chuột phải không làm gì.
- Chuột phải không còn là một lần chạm: nhấp chuột phải ngoài vật phẩm không di chuyển nhân vật.
- Nhấp đúp một ô trong hành trang: dùng vật phẩm (như bấm ô rồi **Dùng**). Vật phẩm cần xác nhận vẫn hỏi như game.
- Kéo một skill đã học từ tab **Kỹ năng** sang phải, thả lên một ô của thanh skill: gán skill vào ô đó (như **Gán
  phím** rồi chọn ô). Kéo lên xuống trong danh sách vẫn là cuộn.
- Với giao diện HUD **Mới**:
  - danh sách khu thành lưới số khu, màu theo độ đầy; phím lên/xuống đi một hàng, trái/phải đi một ô;
  - menu (NPC, vật phẩm) xếp dọc, mỗi dòng một câu đủ chữ, có số dòng khi phím số dùng được;
  - cửa hàng NPC thành lưới ô có giá dưới icon (ký gửi giữ danh sách như cũ); bấm ô để xem tên và chi tiết;
  - màn hình đủ rộng thì chi tiết vật phẩm hiện thành cột bên phải hành trang, không che danh sách.
- Chữ của giao diện mới dùng font Be Vietnam Pro (giấy phép SIL OFL 1.1, đi kèm emulator).

Chỗ cũ → chỗ mới:

| Trước | Bây giờ |
|---|---|
| Hàng nút trên tab Tài khoản (Sửa, Xoá, Đăng nhập, Thoát, Gán nhóm, Áp dụng mod, Đi tới map, Thao tác) | Chọn một hoặc nhiều dòng → thanh **Đã chọn n** dưới bảng, hoặc nhấp chuột phải, hoặc bảng lệnh |
| Xem nhanh | **Chi tiết**: ngăn bên phải của Tổng quan và Tài khoản |
| Bảng slot, nhật ký bên phải tab Tài khoản | **Tổng quan → Slot emulator**; mục **Nhật ký** (lọc theo tài khoản, mức, chữ) |
| Hộp Cài đặt, Heap và JVM… | Mục **Cài đặt** (Hiệu năng) |
| Nút xuất/nhập cấu hình | **Cài đặt → Dữ liệu** |
| Cột "Tài khoản" (tên đăng nhập) | Ẩn sẵn; nhấp chuột phải tiêu đề bảng hoặc **Cài đặt → Hiển thị** để hiện |

### Thêm tài khoản

Mục **Tài khoản** → **Thêm**, rồi nhập:
- tên gợi nhớ, tài khoản, mật khẩu;
- server (ví dụ Vũ trụ 15);
- slot ưu tiên, nếu muốn;
- proxy, nếu có. Proxy khai trong menu `HERO → Proxy` của emulator.

Nhấp đúp một dòng (hoặc Enter) để sửa. Ô **Tự đăng nhập lại** bật sẵn cho mọi tài khoản: manager tự vào lại game sau khi rớt
mạng, server quá tải hoặc bảo trì. Bỏ tích nếu không muốn. Sai mật khẩu hoặc tài khoản bị khoá thì manager dừng,
không thử lại.

### Đăng nhập

- **Đăng nhập** (thanh **Đã chọn n**, ⌘L): đăng nhập các tài khoản đang chọn. Manager tìm slot trống, nạp game rồi
  đăng nhập như người chơi bấm.
- **Đăng nhập tất cả**: đăng nhập các tài khoản đã tích, hoặc tất cả nếu chưa tích dòng nào. Mỗi tài khoản cách nhau
  10 s; đổi mức này trong **Cài đặt → Đăng nhập**.
- **Thoát**: đóng slot của tài khoản.

Lần đầu mỗi slot tự tải dữ liệu game, như khi cài game lần đầu. Server báo "Hệ thống đang quá tải" thì manager chờ
rồi tự thử lại.

### Nhóm mod

Mod được bật theo **nhóm**. Mỗi nhóm là một bộ cài đặt; một nhóm dùng được cho nhiều tài khoản.

Mục **Nhóm mod** có bốn cột: nhóm và thành viên | ô tìm và 14 nhóm tính năng (số thẻ đang bật trên số thẻ) | các thẻ |
bảng **Thay đổi**.

1. **Thêm** (hoặc **Nhân bản** một nhóm có sẵn).
2. Chọn nhóm tính năng ở cột hai, bật thẻ cần dùng, chỉnh thông số. Nút **?** trên mỗi thẻ ghi phần **Bạn chọn** và
   phần **Mod tự làm**.
3. Cột **Thay đổi** liệt kê mọi giá trị sẽ đổi (nút ↺ trả từng dòng về giá trị đã lưu). **Hoàn tác** / **Làm lại**
   (⌘Z / ⌘⇧Z) đi lùi, đi tới từng bước. **Bản đã lưu…** mở lại một trong 10 lần lưu gần nhất của nhóm.
4. Tích tài khoản ở bảng **Thành viên**, hoặc ở mục **Tài khoản**: chọn tài khoản → **Gán nhóm…**.
5. **Lưu và áp dụng** (⌘Enter) áp ngay cho tài khoản đang trong game. **Áp mod** trên thanh **Đã chọn n** áp lại.

Manager chỉ hỏi lại một lần, trong một hộp, khi lần lưu bật một tính năng tiêu ngọc hoặc tài nguyên (Item auto bỏ, Cho
đậu trong bang), khi thêm tài khoản vào nhóm đang bật chúng, hoặc khi một giá trị mới nằm ngoài cơ chế game. Thẻ tiêu
item chỉ có nhãn, không hỏi.

## 4. Các nhóm tính năng

| Nhóm | Làm gì |
|---|---|
| Auto luyện tập | Tàn sát: đánh quái liên tục. Có TDLT thì dịch chuyển, không có thì đi bộ như người chơi. Có Go back (về chỗ cũ sau khi chết hoặc rớt mạng; khi Tự đổi khu hoặc Săn boss sự kiện bật, và Rà boss sau khi đăng nhập lại, thì chỉ về map, khu do tính năng đó chọn), chọn skill, chọn loại quái, đóng băng quái, tự đổi khu (quái cuối chết mà quá thời gian đợi chưa có quái mới: mặc định theo thời gian quái hồi của map + 1 000 ms, hoặc đặt số ms; định kỳ nếu đặt; luôn sang khu ít người nhất, được về lại khu vừa rời). Tự hồi sinh bằng ngọc (mặc định tắt): chết khi đang luyện tập thì hồi sinh tại chỗ, mỗi lần 1 ngọc; hết ngọc hoặc quá 10 lần trong 10 phút thì về nhà như cũ |
| Auto map | Map đích (tự đi tới khi vào game), phương tiện (capsule), tốc chạy (mặc định 0 = tốc server gửi). **Đi tới map…** trên thanh **Đã chọn n** của mục Tài khoản. **Di chuyển trong map** (dùng cho đi map, Đi tới map…, Go back): **Dịch chuyển** (mặc định) nhảy thẳng tới cổng, NPC hay chỗ cũ, server kéo lại thì nhảy ngắn rồi đi bộ; không có TDLT thì cách này ngoài cơ chế game, người chơi tự chọn. **Đi bộ** đi như người chơi; kẹt ở góc tường thì tự nhảy, leo, đổi hướng, vẫn kẹt thì báo "kẹt địa hình". Không ảnh hưởng Tàn sát |
| Auto boss | Đánh boss theo danh sách tên, rà boss qua nhiều khu bằng nhiều tài khoản cùng nhóm. **Đi săn boss được thông báo** (mặc định tắt): server báo boss có tên trong danh sách xuất hiện ở map nào thì tự đi tới, dò từng khu (5 s một khu, tối đa 15 khu), gặp thì đánh, nhặt đồ của mình rồi Go back đưa về chỗ cũ; tối đa 10 phút một chuyến, không đi khi Săn boss sự kiện chạy |
| Auto nhặt | Item cần nhặt, item không nhặt, item tự bỏ (như MOD DP 250: món trong danh sách thì bỏ, ở mọi map; chỉ giữ trang bị đã đục lỗ / ép sao pha lê; tên "N sao" như Bí ngô 1 sao vẫn bỏ). **Cất đồ vào rương khi đầy túi** (mặc định tắt): đang đánh mà túi còn ≤ 2 ô trống và có đồ có sao, +N hoặc set thì về nhà cất đúng các món đó vào rương rồi quay lại map, khu, chỗ cũ; không bán, không vứt; rương đầy thì dừng và báo |
| Auto đậu thần | Thẻ Đậu thần, như MOD DP 250: ăn đậu khi HP hoặc KI dưới một số hay một % (4 ngưỡng cho sư phụ, 4 cho đệ, 0 = tắt), cho đệ ăn khi đệ xin, thu hoạch (bật Tự ăn đậu mà túi hết thì lấy đậu từ rương ra), xin đậu bang mỗi 305 s (mặc định bật), cho đậu mọi thành viên trong bang mỗi 0,5 s (rương hết thì tự cất đậu từ hành trang vào rương) |
| Auto skill | Tự dùng skill khi hồi xong, khoá skill không cho bấm nhầm |
| Cấu hình đồ hoạ | Mức đồ hoạ 0–5 (như MOD DP 250), ẩn quái, ẩn người, ẩn pet, tốc game. Nên dùng mức cao khi chạy nhiều slot. Ảnh nền: một file, hoặc một thư mục (đổi ảnh mỗi 60 s). **Mod Skin**: vẽ nhân vật / đệ với part khác, chỉ trên máy mình |
| Cấu hình hiển thị | **Danh sách trong khu** như MOD DP 250: lọc boss, Trái Đất, Namếc, Xayda, đệ tử, ẩn người cùng bang; boss trước; bấm một dòng để tới chỗ người đó. **Ẩn vàng / ngọc** (hiện ****). Bảng thông tin (Thông tin sư phụ có HP, KI đúng số trên số tối đa và % cấp; Thông tin up có TN nhận được và TN/giờ, không trừ phần đã cộng điểm; **Đồng hồ hiệu ứng**: thời gian còn lại của TDHS, thôi miên, choáng, trói, khiên, khỉ trên mình và mục tiêu, hồi chiêu các skill, buff đang chạy); Thông báo boss: tắt, mọi boss, hoặc chỉ boss có tên trong danh sách của Auto boss; bấm một dòng thông báo trên màn hình game để đi tới map đó; ngăn chi tiết → Lịch sử nhặt → **Thông báo boss** ghi boss xuất hiện ở đâu, bị ai tiêu diệt, theo nhóm họ boss |
| Auto item | Tự dùng lại các item có thời hạn khi hết hiệu lực (bản thường và bản 2 của Cuồng nộ, Bổ huyết, Bổ khí, Giáp Xên, Ẩn danh, Sát thương chuẩn, và 5 món ăn 663–667 tính là một hiệu ứng: đang có thì không dùng món kia); thẻ TDLT (tự động luyện tập). **Thao tác → Dùng item nhiều lần…**: ID, số lượng, delay ms (tối thiểu 100), như "Sử Dụng Theo Số Lượng / Nâng Cao" của MOD DP 250 |
| Auto cộng chỉ số | Cộng tiềm năng theo danh sách mức chỉ số gốc, ví dụ `20sd-200hp-120mp-500sd-1def` (sd sức đánh, hp, mp là KI, def giáp), làm lần lượt; hết tiềm năng thì chờ |
| Vòng quay ngọc rồng | Mở màn vòng quay trong game, rồi **Thao tác → Quay vòng quay ngọc rồng…**: số lượt, mỗi gói tối đa 7 viên, 0,33 s một gói như MOD DP 250; đóng màn hoặc nhập 0 thì dừng. Tiêu vàng/ngọc theo giá của vòng quay |
| Auto up đệ | Trạng thái đệ (cả trạng thái khi đệ đạt sức mạnh), đánh quái khi đệ gọi, chống mất kết nối, Cờ khi bị đánh (mình hoặc đệ bị đánh là tắt cờ; bật lại sau 5 phút, chưa có cờ thì bật cờ đen), Item x2 TNSM đệ tử (mua ở Santa: Đảo Kamê, Đảo Guru, Vách núi đen), Tự buff Namếc (Trị thương lên mình mỗi 5 s), Tự hợp thể / tách hợp thể (2 s), Hợp thể theo HP hoặc theo thời gian (luân phiên) |
| Auto login | Tự đăng nhập lại. **Tự thoát game** như MOD DP 250: khi sức mạnh đệ vượt N triệu, sau N phút online, tới mốc giờ HH:MM, hoặc khi server báo bảo trì; chỉ thoát tài khoản đó và không tự đăng nhập lại |
| Auto chat | Chat khu vực và chat thế giới chạy cùng lúc, mỗi kênh một danh sách câu và một delay (khu vực ≥ 5 s); chat thế giới có thể dùng Loa liên server. **Ẩn chat quảng cáo** (mặc định bật) |
| Lịch sử nhặt | Ghi lại các món server xác nhận đã nhặt, và các boss bị hạ khi mod đang đánh (Boss cần auto đánh, Đi săn boss, Săn boss sự kiện) với map, khu, giờ và đòn cuối có phải của mình không: ngăn chi tiết của tài khoản → Lịch sử nhặt → Diệt boss |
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
4. Theo dõi trong ngăn chi tiết của tài khoản (nhấp thẻ ở **Tổng quan**) → **Săn boss**: số boss đã hạ, số con mỗi
   giờ, đồ nhặt theo từng boss.

Cách mod săn:
- **Có TDLT:** luôn dịch chuyển tới boss bằng một bước, xa bao nhiêu cũng vậy, như client gốc có TDLT. Nhân vật
  đáp xuống mặt đất dưới boss. Boss bay trên biển hoặc ở chỗ không đứng được thì mod chờ, không nhảy qua lại.
- **Không TDLT:** đánh như client gốc, đi bộ; gặp tường hoặc bậc thì leo qua.
- **Zombie tự nổ khi chết:** mod đổi khu ngay khi Zombie chết.
- Khi bật Săn boss Halloween, Tàn sát và Auto boss tạm đứng ngoài.

Khi chạy thử 3 tài khoản trên Vũ trụ 15, Zombie đã rơi Pet ma dơi, CT Lý Tiểu Nương Bikini, Rồng nhí 2 sao và vàng.

### Thống kê chơi

Ghi lại kết quả chơi theo từng phút để xem theo ngày, theo tháng: mod nào, map nào, giờ nào cho nhiều TN nhất.

- **Bật**: **Cài đặt → Thống kê → Ghi thống kê chơi**, rồi **Lưu cài đặt**. Mặc định **tắt**; chỉ có số liệu từ lúc
  bật. "Giữ số liệu từng phút" mặc định 30 ngày (3–365). Quá số ngày đó chỉ còn bản gộp theo giờ, giữ mãi. Một tài
  khoản treo cả ngày tốn khoảng 0,3 MB mỗi ngày (8–10 MB cho 30 ngày), bản gộp khoảng 2–3 MB mỗi năm.
- **Xuất / Nhập cấu hình** không mang theo thống kê, và nhập cấu hình không xoá thống kê đang có. Muốn chuyển sang máy
  khác thì chép thư mục `accounts/<id>/stats/` bằng tay.
- Số liệu nằm trong `accounts/<id>/stats/` của thư mục dữ liệu, chỉ trên máy này, không gửi đi đâu. Không ghi tên
  người chơi khác (chỉ đếm số người trong khu).
- **Xem**: mục **Thống kê** (⌘5). Hàng trên cùng chọn tài khoản (mọi tài khoản, một nhóm mod hoặc một tài khoản),
  khoảng (Hôm nay, 7 ngày, 30 ngày, Tháng này, Tuỳ chọn) và tính năng (Tàn sát, Săn sự kiện, Auto boss, Khác).
- **Ô số**: TN mỗi giờ chơi, tổng TN, đòn trúng mỗi phút, phần trăm gói đánh trúng, quái hạ, boss hạ, chết, mất kết
  nối, giờ trong game. Dòng nhỏ dưới mỗi số so với cùng số ngày ngay trước (xem Hôm nay thì so với hôm qua): ▲/▼ kèm
  phần trăm, màu xanh là tốt hơn, đỏ là kém hơn (chết, mất kết nối giảm là tốt). Xem Hôm nay khi ngày chưa hết thì
  tổng luôn thấp hơn hôm qua; so các số "mỗi giờ", "mỗi phút".
- **Biểu đồ**: TN mỗi giờ chơi theo thời gian; đòn trúng và đòn phí mỗi phút; thời gian của Tàn sát và Săn sự kiện đi
  vào việc gì (đánh, chờ hồi chiêu, chờ quái hồi, di chuyển, nhặt, đổi khu, hồi máu); boss hạ mỗi ngày và đòn cuối của
  mình; từng lần chết, mất kết nối, đăng nhập; TN/giờ theo giờ trong ngày và thứ trong tuần (ô càng đậm càng nhiều, ô
  chỉ có viền là không chơi). Rê chuột (hoặc bấm vào biểu đồ rồi dùng phím mũi tên) để xem số chính xác. Nút **Bảng**
  trên mỗi biểu đồ cho xem số liệu dạng bảng.
- **Bảng** dưới cùng, bấm tiêu đề cột để sắp xếp: **Theo map và khu** (map nào cho TN/giờ, đòn trúng, TN mỗi quái sống
  tốt nhất), **Theo biến thể đánh** (so A/B khi chạy thử hai cách đánh), **Vật phẩm nhặt**.
- **Xuất CSV…** ghi số liệu của lựa chọn hiện tại (theo giờ; theo phút khi xem một ngày) để mở bằng bảng tính. Tên
  tài khoản trong file theo chế độ riêng tư.

## 6. Dữ liệu và sao lưu

- Tài khoản, nhóm mod và cài đặt nằm trong `~/.microemulator/manager/`. Trên Windows là
  `%USERPROFILE%\.microemulator\manager\`. Thư mục này nằm ngoài thư mục cài.
- **Mật khẩu được lưu dạng chữ thường**, giống game gốc lưu trong máy. Thư mục chỉ tài khoản người dùng hiện tại đọc
  được. Không chia sẻ thư mục này.
- Chuyển sang máy khác: **Cài đặt → Dữ liệu → Xuất cấu hình…**. Sau đó trên máy mới chọn **Nhập cấu hình…**. File xuất có mật khẩu, trừ khi bỏ tích "Kèm mật khẩu". Không gửi file đó cho người khác.
- Mod chỉ kết nối tới server game, hoặc qua proxy của bạn. Mod không gửi dữ liệu đi nơi khác.

## 7. Chạy nhiều tài khoản

- **Cài đặt → Hiệu năng** cho biết mỗi slot tốn bao nhiêu bộ nhớ, và cần `-Xmx` bao nhiêu cho số slot bạn muốn.
- Để tăng `-Xmx`, mở file `start.*` bằng trình soạn thảo và sửa `-Xmx2g`, ví dụ thành `-Xmx4g`.
- **Cài đặt → Chung → Số slot**: mặc định 10.
- Bật nhóm **Cấu hình đồ hoạ** cho các slot treo lâu để bớt tốn CPU.
- **Cài đặt → Hiển thị**: mật độ bảng **Gọn** / **Thoáng**, **Giảm chuyển động** (viền captcha không nhấp nháy),
  **Emulator: hiển thị mịn**. Các mục này áp ngay. **Cỡ chữ** (90 %, 100 %, 115 %, 130 %) áp dụng khi mở lại Control
  Manager, và phóng cả menu của cửa sổ emulator (hai cửa sổ dùng chung giao diện).
- Server giới hạn số tài khoản trên một IP, mức giới hạn không công bố. Nhiều tài khoản nên dùng proxy.

## 8. Lỗi thường gặp

| Hiện tượng | Cách xử lý |
|---|---|
| Nhấp đúp `start.*` không thấy gì, hoặc báo không tìm thấy Java | Cài Java 21 trở lên (mục 1), rồi chạy lại |
| Cửa sổ Terminal hiện `error Cannot set SafeSecurityManager … UnsupportedOperationException` | Vô hại: Java mới không cho cài Security Manager. Control Manager vẫn mở bình thường |
| macOS báo "cannot be opened" | Nhấp chuột phải → Open (mục 2) |
| Log báo "Chưa có file game" | Đặt `game.jar` cùng thư mục với `start.*`, hoặc chọn file trong **Cài đặt** |
| "Hệ thống đang quá tải" khi đăng nhập | Server đông. Bật **Tự đăng nhập lại** để manager tự thử lại |
| "Server không trả lời N lần liền" trong Nhật ký | Server im lặng khi đăng nhập. Auto login vẫn thử tiếp, không giới hạn số lần, chờ tăng dần 45 s tới 30 phút giữa các lần. Chỉ dừng khi sai mật khẩu, tài khoản bị khoá hoặc báo "sai thông tin nhiều lần" |
| Game chậm, máy nóng khi chạy nhiều slot | Bật **Cấu hình đồ hoạ**, giảm số slot, tăng `-Xmx` (mục 7) |
| Slot báo hết bộ nhớ (OutOfMemoryError) | Tăng `-Xmx` (mục 7) |

## 8b. Trong game: menu mod, phím tắt, lệnh chat (như MOD DP 250)

- **Menu mod:** phím **X** trong cửa sổ game. Chọn nhóm (như các nhóm của Control Manager), rồi chọn cài đặt: công tắc
  bật/tắt ngay, lựa chọn mở danh sách, số hay chữ thì nhập vào ô của game. Hai dòng cuối: **Lưu cho toàn bộ** (đưa các
  cài đặt riêng của tài khoản này vào nhóm mod, áp lại cho cả nhóm) và **Reload cài đặt (theo nhóm)** (bỏ cài đặt riêng).
- Mọi thay đổi trong game (menu, phím, lệnh chat) thành **cài đặt riêng của tài khoản** đó: Nhật ký ghi "trong game: …",
  lần đăng nhập sau vẫn giữ. Giá trị sai thì manager bỏ và áp lại giá trị của nhóm.
- **Phím** (cần bật "Phím tắt bàn phím"): X menu mod, [ ] lùi / tiến một khu, A Tự đánh, C capsule, D Đóng băng quái,
  F bông tai Porata, N Auto nhặt. B, K, Z, M, 1–9 giữ như cũ. E và I của DP là phím skill của game nên không dùng.
- **Lệnh chat** (gõ vào ô chat, không gửi lên server): `ts` bật/tắt Tàn sát, `tsa` đánh mọi loại quái trong map,
  `tsi<id>` chỉ đánh quái id, `ak` Tự đánh, `gb` Trở lại, `pick` nhặt, `k<n>` sang khu n, `gm<n>` đi tới map n,
  `s<n>` tốc chạy, `goto_<x>_<y>` dịch chuyển tới toạ độ, `fake<tên>` đổi tên hiển thị trên máy mình.
- **Menu món đồ** (bấm món trong hành trang): **Auto sử dụng** (theo thời gian, theo số lượng, nâng cao) hoặc **Ngừng
  Auto**; trang bị: **Thêm vào / Xoá khỏi Set 1, Set 2** (mặc cả set: menu mod → Sử dụng nhanh); thỏi vàng: **Bán nhanh**
  (về Đảo Kamê bán ở Santa, giữ vàng dưới 2 tỉ); mọi món: **Fake chỉ số** (chỉ đổi chữ trên máy mình). Shop: **Mua
  nhiều**. Vòng quay ngọc rồng: nút **Auto** (nhập số lượt) / **Stop**. Phím **F** khi đang hợp thể: tách rồi cho đệ về
  nhà (tắt được ở "Cho đệ về nhà khi tách bằng phím F").

## 9. Giới hạn đã biết của bản beta

- Đường leo tường khi săn boss mà không có TDLT chưa được thử trên server thật.
- Dơi nhí chưa gặp lần nào nên chưa thử.
- Server có thể đổi cơ chế sự kiện bất cứ lúc nào.
- Ở map nhà, server không nhận hợp thể bằng bông tai Porata và không hiện lại chat khu vực của mình: Hợp thể theo
  thời gian / theo HP và Auto chat nên dùng ngoài map nhà.
- Chưa thử trên server thật: Tự buff Namếc, Hợp thể theo HP, chat thế giới và Loa, tắt cờ khi đệ bị đánh, Quay vòng quay
  ngọc rồng, Auto cộng chỉ số khi cộng thật, proxy SOCKS5 có mật khẩu.

- Trình đọc màn hình: Swing trên macOS hỗ trợ hạn chế (Java Access Bridge chỉ có trên Windows).

Gặp lỗi, hãy gửi cho người phát hành: thời điểm xảy ra, việc đang làm, và vài dòng trong mục **Nhật ký** (lọc theo tài
khoản đó).
Xoá tên tài khoản và mật khẩu khỏi log trước khi gửi.
