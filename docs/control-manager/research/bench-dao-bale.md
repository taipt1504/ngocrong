# Benchmark: Tàn sát v2 + TDLT ở Đảo Balê (Vũ trụ 15, 2026-10-23)

Mục tiêu: một nhân vật đánh được bao nhiêu quái ở map đông người. Số Viên Capsule kì bí (380) dò được phụ thuộc số
quái mình gây sát thương, nên lượt này không bật máy dò (379).

Cách đo: Control Manager, 1 slot, số liệu `bench.*` + `farm.*` mỗi 10 s (`hook/core/Bench`, `FarmEngine.report`).
Nhân vật 381 k HP, nhiệm vụ 25, TDLT đang hiệu lực. Map 94 Đảo Balê, 7 quái Xên con cấp 3 (300 000 HP).
Không mua bằng ngọc, không hồi sinh bằng ngọc, không bán / vứt đồ.

## Kết quả

| | Khu đông (khu 3) | Khu vắng nhất (`farmzone`, sang khu 5) |
|---|---|---|
| Thời gian | 5 phút | 5 phút |
| Nhóm mod | Tàn sát v2, dịch chuyển, TDLT | như bên trái, thêm `farmcontest`, `farmfreeze`, `farmsuper`, Liên hoàn (người dùng sửa nhóm giữa lượt) |
| Người chơi khác trong khu | 3–6 | 3–5 |
| Quái còn sống khi đo | thường 0–1 / 7 | thường 0–1 / 7 |
| Quái hạ (đếm của FarmEngine) | 54 (36 trong 2 phút đầu) | 43 |
| Sức mạnh tăng | 403 k (cả 403 k trong 2 phút đầu) | 779 k |
| Sát thương một đòn | 100 k – 250 k (khoảng 3 đòn / quái) | như bên trái |
| Quái hồi sinh | 5,4 – 6,2 s | 5,3 – 6,2 s |
| Đứng kẹt ở "pick" | khoảng 30 s (1 món) | khoảng 80 s (2 món) |
| FPS | 23–24 | 23–24 |
| Chết | 0 | 0 |

Hai cột khác nhau cả khu lẫn nhóm mod, nên không so trực tiếp được hiệu quả từng tuỳ chọn.

## Nhận xét

1. **Giới hạn là số quái, không phải sức đánh.** 7 quái, hồi sinh khoảng 5,7 s, 3–6 người cùng đánh: phần lớn thời
   gian không còn quái sống (`wait`, `tele-wait`). "Khu vắng nhất" của Đảo Balê vẫn 3–5 người.
2. **Kẹt nhặt đồ:** một món rơi mà dịch chuyển không tới được trong tầm nhặt bị thử mãi (30–50 s một món, không đánh
   gì trong lúc đó), khoảng 18 % thời gian của lượt. Đã sửa: bỏ món đó sau 5 s và không thử lại trong map
   (`FarmEngine.PICK_GIVE_UP_MS`).
3. **"Quái hạ" là số quái mình đã gây sát thương rồi chết** (`FarmEngine`: `hitByUs`, đòn cuối có thể của người
   khác), tức đúng con số quyết định số capsule. Khu đông có 3 phút thêm 18 quái như vậy mà sức mạnh không tăng; khu
   vắng sức mạnh tăng theo đợt (một lần +580 k). Chưa rõ server cộng sức mạnh theo đợt hay theo phần sát thương; cần
   thêm số sát thương mình gây để so.

## Lượt đo tiếp theo đề xuất

- Thêm chỉ số: sát thương mình gây mỗi phút, số quái mình gây đòn cuối.
- Mỗi lượt chỉ đổi một biến, cùng khu: (a) mặc định, (b) `farmcontest`, (c) Liên hoàn, (d) `farmfreeze`.
- Chạy bản đã sửa lỗi kẹt nhặt đồ.
