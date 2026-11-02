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
  102 → 24 ngay sau 27/28/29; tương lai chỉ vào qua NPC Ca Lích (38; Ca Đíc 72 cũng được nhận), đứng ở một trong 27 Rừng Bamboo, 28 Rừng dương xỉ, 29 Nam Kamê: tới một trong ba map đó, không thấy NPC sau 2,5 s thì sang map kế bên; thấy thì dịch chuyển cạnh NPC, mở menu, chọn mục có chữ "tương lai" (Vũ trụ 15: "Kể Chuyện | Đi đến Tương lai | Từ chối"); xem đủ cả ba map vẫn không thấy thì dừng và báo. Server chỉ gửi Ca Lích cho nhân vật đã mở đường (Vũ trụ 15: nhiệm vụ 24 không có, 25 có), nên map 92–103 bị coi là khoá khi nhiệm vụ ≤ 24; map 84 về trạm tàu theo hành tinh; các map khoá
  theo nhiệm vụ (84/104, 92–103 tới nhiệm vụ 24, 105–110, 131–133) báo lỗi thay vì đi.
- Mỗi bước đi bằng bộ thực thi của mod (`XMap.goToNextMap`), cách nhau theo "delay xmap" của mod (tối thiểu 0,5 s):
  - cổng chuyển map: dịch chuyển thẳng tới cổng rồi xin chuyển map (kiểu "Dịch Chuyển" của Xmap, giống phím J/K/L của
    mod), không chạy bộ qua map; có TDLT thì một bước, không TDLT thì từng 150 px (FEATURES.md, `mapmove`);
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
| Capsule đặc biệt (194) | Bay là 1 bước. Dùng khi danh sách điểm đáp cho thấy bay rồi đi tiếp ngắn hơn đi bộ |
| Cả capsule thường (193 "Gói 10 viên Capsule", mất 1 viên mỗi lần; **mặc định** từ 2026-10-23) | Như trên; khi không có 194 thì dùng 193, chỉ khi bay giúp bớt ít nhất N map (Cài đặt, mặc định 3) |

- Danh sách điểm đáp chỉ biết sau khi mở capsule (server gửi tên map, `MAP_TRASPORT`). Danh sách được ghép với tên map
  của game để ra id, lưu theo từng tài khoản (`accounts/<id>/capsule.txt`) và gửi lại cho game mỗi lần đăng nhập.
- Chưa có danh sách và đường đi bộ dài từ 4 map: mở capsule để xem (194 nếu có; 193 khi chế độ cho phép capsule
  thường). Danh sách hiện ra thì chọn điểm đáp tốt nhất, hoặc đóng lại khi đi bộ ngắn bằng. Trước 2026-10-23 chỉ mở 194
  để xem, nên tài khoản chỉ có 193 không bao giờ bay.
- Khi danh sách hiện ra: chọn điểm đáp cho tổng số map ít nhất; không có điểm nào tốt hơn đi bộ thì đóng danh sách và
  đi bộ. Danh sách không hiện trong 5 s thì đi bộ cho hết chuyến.
- Các chuyến tự động khác (đi bán đồ, mua TDLT, quay lại map sau khi rớt mạng) dùng cùng cách đi và cùng lựa chọn capsule.

Kiểm thật (Vũ trụ 15, 2026-10-23): tài khoản chỉ có 193 (97 viên). Nhà Moori (22) → Đảo Balê (94): mở 193 ở map 22,
danh sách điểm đáp `47,0,7,14,5,20,13,24,27,19,79,84,52` được lưu, chọn 27 Rừng Bamboo (bỏ 8 map đi bộ), tốn 1 viên;
cả chuyến 77 s (đi bộ cùng đường khoảng 2 phút 10 giây).
