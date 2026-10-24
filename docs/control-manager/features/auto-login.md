# Tự đăng nhập lại (server đông, mất kết nối, bảo trì)

Bật theo từng tài khoản: ô **"Tự đăng nhập lại"** trong hộp thoại Thêm/Sửa tài khoản. Mặc định tắt. Code ở
`slot/AutoLogin.java` (chính sách) và `slot/SlotController.java` (thực hiện).

## 1. Đo trên server đông (Vũ trụ 15, 2026-10-22)

Đăng nhập một tài khoản thật bằng manager, trong slot mới, không proxy:

- Game kết nối TCP được. Nó gửi `-27` (`GET_SESSION_ID`, trao đổi key) nhưng server không trả key. Khoảng 5 s sau
  kết nối bị đóng. Màn chọn server tự kết nối lại sau 5 s (`ServerListScreen.update`, `timeReconnect`), lặp mãi.
- `setClientType` (`-29`) nằm chờ trong hàng gửi, vì key chưa xong.
- Lần 51, sau khoảng 4 phút 56 giây, server trả key (`====> getKey true`). Lúc đó game mới bấm được "Chơi TK".
- Không có hộp thoại lỗi nào trong suốt thời gian chờ. Trước đây manager báo lỗi sau 45 s ("Quá 45 s chưa vào game")
  và huỷ lệnh đăng nhập, nên server 15 gần như không bao giờ vào được qua manager.

Kết luận: với server đông, cách "đăng nhập lại" đúng là **chờ tiếp trong cùng lần thử**. Game tự gõ cửa 5 s một
lần, giống người chơi để máy ở màn chọn server. Đóng slot rồi mở lại không giúp gì mà còn tải lại game.

Kiểm thật với tính năng đã làm (2026-10-23, Vũ trụ 15):
- Ba lần đăng nhập vào được sau 20 s đến 3 phút (13–19 lần kết nối lại).
- Cắt kết nối giữa lúc farm (đóng socket của slot): manager thấy "Máy chủ tắt hoặc mất sóng", đóng slot, 20 s sau
  đăng nhập lại, vào game sau 22 s, áp lại nhóm mod, Tàn sát v2 chạy tiếp ở đúng map.
- Hai lỗi tìm thấy và đã sửa: màn hình game khác trong lúc vẫn còn kết nối từng bị tính là mất kết nối; lần thử lại
  từng bị huỷ ngay vì đọc danh sách slot cũ.

## 2. Chính sách

| Tình huống | Manager làm gì |
|---|---|
| Đang đăng nhập, kết nối cứ rớt (server đông) | Mỗi lần rớt, hạn chờ lùi thêm 45 s, tối đa 20 phút tính từ lúc gửi lệnh đăng nhập. Mỗi phút ghi một dòng "server đông, đã kết nối lại N lần". |
| Hết hạn chờ, quá 45 s mà kết nối vẫn ổn, nạp game lỗi, hộp thoại lỗi lạ | Đóng slot, chờ rồi thử lại từ đầu |
| Đang trong game thì mất kết nối (server kick, bảo trì, rớt mạng) | Ghi lại map đang đứng. Đóng slot, 20 s sau đăng nhập lại. Vào game xong thì áp lại nhóm mod và tự đi về map cũ. |
| Lý do có chữ "bảo trì" | Không thử lại sớm hơn 5 phút |
| Sai mật khẩu, tài khoản không tồn tại hoặc bị khoá, có người đăng nhập ở nơi khác, lỗi cài đặt (proxy, hết slot, thiếu file game, server không có trong danh sách) | Dừng, không thử lại. Đăng nhập ở nơi khác thường là chủ tài khoản: không giành lại. |
| Người dùng bấm Thoát, xoá tài khoản hoặc tự đóng slot | Dừng hẳn |
| Đệ đạt mục tiêu sức mạnh (`petgoalm`) | Thoát và không đăng nhập lại, như trước |

- **Giữ slot giữa các lần thử** (từ 2026-10-23): khi game trong slot đã qua bước nạp (tới màn chọn server hoặc xa
  hơn), manager không đóng slot. Game được đưa về màn chọn server, ngắt kết nối và không tự gọi server trong lúc chờ
  (lệnh `offline` của hook giữ `ServerListScreen.timeReconnect`); tới giờ thì gửi đăng nhập lại ngay trong slot đó,
  không nạp lại jar. Slot chỉ bị đóng và nạp lại khi game chưa nạp xong hoặc slot hỏng.
- Khoảng chờ giữa các lần: 30 s mỗi lần (từ 2026-10-23, trước đây tăng dần 30 s → 10 phút; Vũ trụ 15 báo "Hệ thống
  đang quá tải" vài phút rồi mới cho vào). Bảo trì vẫn chờ ít nhất 5 phút. Tối đa 500 lần liền (khoảng 4 giờ), rồi
  dừng. Gọi dày hơn thì dễ bị chặn IP hơn.
- Ở trong game liên tục 10 phút thì bộ đếm về 0: lần rớt sau lại bắt đầu từ 20 s.
- Trong lúc chờ, tài khoản ở trạng thái **"Chờ đăng nhập lại"**, cột chi tiết ghi lý do và giờ thử lại. Slot được
  đóng nên không gửi gì lên server. Bấm **Đăng nhập** thì thử ngay; bấm **Thoát** thì huỷ.
- Lý do được so khớp theo chữ, đã bỏ dấu (`AutoLogin.retryable`). Câu chữ thật của server cho sai mật khẩu, khoá
  tài khoản và đăng nhập nơi khác chưa thu được; log ghi nguyên văn hộp thoại để chỉnh danh sách.

## Gọi lại nhanh (2026-10-23)

- Khi đăng nhập tài khoản bật "Tự đăng nhập lại", hook tự gọi server thay cho vòng của game:
  - kết nối rớt thì gọi lại sau **1,5 s** (game tự gọi sau 5 s);
  - kết nối lên mà **3 s** chưa có key thì tự cắt rồi gọi lại, không chờ server cắt.
  - Cả hai chỉnh trong Cài đặt (tối thiểu 1 s). Tối đa **2 slot** gọi cùng lúc (Cài đặt); slot thứ ba chờ.
- Hook báo số lần gọi (`dials`) và thời gian từ lúc kết nối tới lúc có key (`keyMs`). Log ghi "đã gọi N lần" mỗi phút
  và ghi `keyMs` khi vào game.
- Đo trên Vũ trụ 15: khoảng 38 lần gọi mỗi phút, trước đây khoảng 11.
- Rủi ro: gọi càng dày, càng nhiều slot gọi cùng lúc trên một IP thì càng dễ bị server chặn IP.

## 3. Vì sao không dùng `AutoReconnect`/`alogin` của mod

`alogin` (F65) đếm khung hình ở màn chọn server rồi bấm đăng nhập. Nó không biết slot, mật khẩu do manager quản lý,
nhóm mod hay giới hạn số lần, và giành quyền đăng nhập với manager. Manager vẫn ép tắt nó (`ManagerHook.guard`).

## 4. Treo up đệ qua bảo trì

Nhóm mod (Tàn sát v2, TDLT, đậu, đệ...) được áp lại mỗi lần vào game. Vì thế treo đệ chạy tiếp sau khi server bảo
trì xong mà không cần làm gì, trong giới hạn 500 lần thử. Trong thời gian bảo trì manager thử lại 5 phút một
lần. Mỗi lần thử, slot đứng ở màn chọn server và kết nối lại 5 s một lần, như người chơi chờ server mở.

## 5. "Hệ thống đang quá tải" và lần thử bị treo 60 s (2026-10-24)

- Vũ trụ 15, từ khoảng 18:00: server nhận tài khoản và mật khẩu, nhưng khi vào game thì trả `DIALOG_MESSAGE` (-26)
  "Hệ thống đang quá tải, vui lòng thử lại sau ít phút." khoảng 5–7 s sau lệnh đăng nhập. Thông báo đăng nhập kiểu
  "tài khoản --> Ngọc Rồng - sv22 - IP: ok" mà người dùng nhận qua Telegram khớp từng lần gửi đăng nhập của manager
  (19:20:19, 19:22:28, 19:23:07, 19:27:22...). "ok" là bước xác thực tài khoản, chưa phải vào game. IP trong đó là
  IP public của máy chơi. Client và manager không có mã Telegram nào (đã quét mã nguồn và cả ba jar), nên thông báo
  này đến từ phía server hoặc tài khoản. Mỗi lần thử đăng nhập lại sinh một thông báo.
- **Lỗi đã sửa:** 13 trên 25 lần thử treo 60 s ("Quá 60 s chưa tới màn chọn server") rồi mới thử lại.
  - Sau mỗi lần thất bại, manager gửi `cancel` rồi "offline". `cancel` của hook xoá cả hàng đợi ở khung hình kế tiếp.
    Khi game chưa kịp chạy khung nào giữa hai lệnh, "offline" bị xoá theo.
  - Hậu quả: game tiếp tục tự gọi lại server mỗi 5 s, rồi chuyển sang màn đăng nhập. Lần thử sau chờ màn chọn server
    tới hết 60 s.
  - Sửa: `cancel` chỉ bỏ những lệnh đã có trong hàng đợi lúc gọi. Ngoài ra, khi game đứng ở màn đăng nhập (offline)
    giữa hai lần thử, manager gửi lại "offline" (tối đa 5 s một lần) để đưa game về màn chọn server.
- Quá tải là giới hạn phía server, client không vượt được. Manager thử lại mỗi 30 s, tối đa 500 lần.

## 6. Giữ kết nối khi server báo quá tải (2026-10-25)

Một lần đăng nhập vào server đông phải qua hai cửa:

1. **Có key:** server nhận kết nối TCP nhưng không trả key exchange. Manager gọi lại mỗi `dialMs`. Ngày
   2026-10-24, một lần thử phải gọi 201 lần trong 6 phút mới có key.
2. **Vào game:** có key thì gửi đăng nhập. Server xác thực tài khoản (lúc này có thông báo đăng nhập "ok" qua
   Telegram), rồi có thể trả "Hệ thống đang quá tải, vui lòng thử lại sau ít phút." hoặc "Vui lòng chờ một lát nữa
   [N]". **Kết nối vẫn mở** (snapshot: `SERVER_LIST connected` kèm hộp thoại).

Trước đây manager coi hộp thoại đó là lỗi: đóng kết nối, chờ 30 s, rồi qua lại cửa 1. Từ bản này:

- Hook (`ManagerHook.relogin`) giữ kết nối. `RELOGIN_MS` (2 s) sau hộp thoại, nó đóng hộp thoại rồi gọi
  `LoginScr.doLogin()`, đúng như người chơi bấm "Đăng nhập" lại: gói đăng nhập gốc, gửi trên kết nối đang mở.
  - Với "chờ một lát" (có vẻ là giới hạn tần suất) thì chờ gấp 3 lần.
  - Snapshot có `relogins`. Log có các dòng `[login] <ms> ...`: gửi đăng nhập, hộp thoại, gửi lại, kết thúc.
- Manager (`SlotController.holdConnection`) không coi hai hộp thoại đó là lỗi khi kết nối còn mở. Nó báo mỗi phút
  "server quá tải, giữ kết nối, đã gửi lại N lần".
  - Không có lần gửi lại mới trong 45 s, hoặc quá `BUSY_WAIT_MS` (20 phút): thất bại theo đường cũ (đóng, chờ
    30 s, gọi lại).
  - Mất kết nối: cũng theo đường cũ.
- Mỗi lần gửi lại là một thông báo đăng nhập trên Telegram: khoảng 6 thông báo mỗi phút khi server quá tải.
- Chưa đo được: kết nối sống bao lâu sau hộp thoại quá tải, và server có trả lời lần đăng nhập thứ hai trên cùng kết
  nối không. Sẽ đo bằng các dòng `[login]` ở lượt chạy tới.
