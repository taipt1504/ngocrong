# Đi tới map (auto map)

Nút **"Đi tới map…"** ở tab Tài khoản, áp cho các tài khoản đang chọn và đang trong game. Code: `hook/core/MapRoute`
(tìm đường, có test), `hook/core/Travel` (đi từng bước), `ui/MapPickerDialog`, `store/MapNames`.

## Chọn map

- Hộp thoại có danh sách hành tinh bên trái, các map của hành tinh đó bên phải, ô tìm theo tên và ô nhập id.
- Tên map lấy từ game mỗi khi một nhân vật vào game (snapshot `maps`), lưu ở `manager/maps.properties`. Chưa có nhân
  vật nào vào game thì chỉ nhập được id.
- Chọn kiểu capsule ngay trong hộp thoại; lựa chọn này được lưu vào Cài đặt.

## Tìm đường

- Đồ thị là bảng liên kết map của Xmap trong mod (`XMap.mapLinks`: cổng chuyển map và menu NPC, mỗi bước = 1 map).
- Tìm theo chiều rộng nên luôn ra đường ít map nhất. Bản của mod thử mọi đường theo chiều sâu (tốn thời gian theo cấp
  số mũ) và chỉ dùng capsule để đáp xuống một map nằm trên đường đi bộ của nó.
- Giữ đúng các luật của mod: hành tinh Cold (105–110) chỉ đi qua khi nhiệm vụ > 30 hoặc điểm đầu/cuối ở đó; không đi
  102 → 24 ngay sau 27/28/29; tương lai vào qua NPC 38 ở map 27–29; map 84 về trạm tàu theo hành tinh; các map khoá
  theo nhiệm vụ (84/104, 92–103, 105–110, 131–133) báo lỗi thay vì đi.
- Mỗi bước đi bằng bộ thực thi của mod (`XMap.goToNextMap`), cách nhau theo "delay xmap" của mod (tối thiểu 0,5 s):
  - cổng chuyển map: dịch chuyển thẳng tới cổng rồi xin chuyển map (kiểu "Dịch Chuyển" của Xmap, giống phím J/K/L của
    mod), không chạy bộ qua map;
  - đứng một map quá 12 s mà chưa qua được (không tìm thấy cổng, server kéo nhân vật lại) thì chuyển sang chạy theo
    đường tới cổng (kiểu A* của mod);
  - menu NPC: mở menu và chọn như người chơi.
  - Đo trên Vũ trụ 4 (2026-10-23): Rừng nấm → Làng Mori (6 map) 8 s, chiều về 9 s; trước đây chạy bộ 35 s và 36 s.
- Đường đi được tính lại ở mỗi map. Bộ lập đường của mod luôn tắt trong lúc này,
  nên nó không tự mở capsule.
- Quá 3 phút chưa tới thì dừng và báo lỗi.

## Capsule bay

| Lựa chọn (Cài đặt hoặc hộp thoại) | Hành vi |
|---|---|
| Không dùng capsule | Chỉ đi bộ |
| Capsule đặc biệt (194, mặc định) | Bay là 1 bước. Dùng khi danh sách điểm đáp cho thấy bay rồi đi tiếp ngắn hơn đi bộ |
| Cả capsule thường (193, mất 1 cái mỗi lần) | Như trên; khi không có 194 thì dùng 193, nhưng chỉ khi bay giúp bớt ít nhất N map (Cài đặt, mặc định 4) |

- Danh sách điểm đáp chỉ biết sau khi mở capsule (server gửi tên map, `MAP_TRASPORT`). Danh sách được ghép với tên map
  của game để ra id, lưu theo từng tài khoản (`accounts/<id>/capsule.txt`) và gửi lại cho game mỗi lần đăng nhập.
- Chưa có danh sách: chỉ mở capsule **đặc biệt** để xem, và chỉ khi đường đi bộ dài từ 4 map. Không bao giờ mở capsule
  thường chỉ để xem danh sách (không biết item mất lúc mở hay lúc chọn).
- Khi danh sách hiện ra: chọn điểm đáp cho tổng số map ít nhất; không có điểm nào tốt hơn đi bộ thì đóng danh sách và
  đi bộ. Danh sách không hiện trong 5 s thì đi bộ cho hết chuyến.
- Các chuyến tự động khác (đi bán đồ, mua TDLT, quay lại map sau khi rớt mạng) dùng cùng cách đi và cùng lựa chọn capsule.
