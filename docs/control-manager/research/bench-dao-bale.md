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
3. **"Quái hạ" và "sát thương" bị thổi phồng:** FarmEngine coi mọi lần HP quái giảm trong 1,5 s sau đòn của mình là
   đòn của mình, nên ở khu đông đòn của người khác cũng được tính. Sức mạnh / tiềm năng (server chỉ cộng cho đòn tới
   khi quái còn sống) là cột đáng tin. Khu đông có 3 phút "hạ" thêm 18 quái mà sức mạnh không tăng: nhân vật chưa max
   sức mạnh, nên rất có thể đòn của mình tới server khi quái đã chết, và những đòn đó cũng không được tính khi dò
   capsule. Từ lượt 3 có số đo theo exp: `farm.landed` / `farm.wasted` / `farm.tags`.

## Lượt đo tiếp theo đề xuất

- Thêm chỉ số: sát thương mình gây mỗi phút, số quái mình gây đòn cuối.
- Mỗi lượt chỉ đổi một biến, cùng khu: (a) mặc định, (b) `farmcontest`, (c) Liên hoàn, (d) `farmfreeze`.
- Chạy bản đã sửa lỗi kẹt nhặt đồ.

## Lượt 2: A/B theo khu và tuỳ chọn (cùng ngày, 08:36–09:08)

Một phiên đăng nhập, 6 trường hợp nối tiếp, mỗi trường hợp khoảng 5 phút, đều có TDLT, dịch chuyển, Liên hoàn (trừ C),
bản đã sửa lỗi kẹt nhặt đồ. "Quái/phút" và "Sát thương/phút" bị thổi phồng (xem nhận xét 3 ở trên); cột sức mạnh
là cột đáng tin.

| Trường hợp | Quái/phút | Sát thương/phút | Sức mạnh tăng | Rảnh TB | Người/khu |
|---|---|---|---|---|---|
| UC1 khu đông (khu 18, ở lại) | 2,6 | 0,49 M | 69 k | 81 % | 6,1 |
| UC2 khu vắng nhất một lần (khu 4) | 7,4 | 1,53 M | 374 k | 69 % | 5,3 |
| UC3 tự đổi khu `farmhop` (4 → 3 sau 40 s, rảnh 80 %) | 11,1 | 2,20 M | 616 k | 62 % | 4,9 |
| B: + `farmcontest` | 18,2 | 3,19 M | 1 078 k | 53 % | 4,9 |
| C: tự chọn skill (không Liên hoàn) | 19,7 | 3,51 M | 1 184 k | 50 % | 4,7 |
| D: + `farmfreeze` | 16,6 | 2,98 M | 1 049 k | 55 % | 4,6 |

- `farmhop` chạy đúng: đổi khu một lần rồi ở lại khu 3 (không có khu nào vắng hơn ≥ 2 người).
- Đòn cuối (đồ rơi của mình): 0–1 mỗi trường hợp.
- D không thấy lần đóng băng nào trong các lần lấy mẫu (có thể nhân vật không có skill đóng băng trên thanh).
- **Nhiễu theo thời gian:** số quái tăng dần đúng theo thứ tự chạy, số người trong khu giảm dần. B, C, D chạy cùng khu 3
  liền nhau và chênh nhau trong khoảng ±10 %, không đủ để kết luận `farmcontest`, Liên hoàn hay `farmfreeze` tốt hơn.
  UC1 → UC3 thì chênh nhiều lần (2,6 → 11,1 quái/phút), khớp với số người và độ rảnh: chọn khu là yếu tố lớn nhất.
- Lượt sau nên chạy xen kẽ (ví dụ C, B, C, B, mỗi đoạn 3 phút, cùng khu) để tách ảnh hưởng thời gian.

## Lượt 3: đòn trúng thật và chiến thuật mới (09:20–09:41)

Số đo theo exp: một đòn tính là trúng (`landed`) khi tiềm năng / sức mạnh tăng trong 0,8 s sau đòn (server gửi
`PLAYER_UP_EXP` cho đòn tới khi quái còn sống); `wasted` là đòn không có exp; `tags` là số quái khác nhau có ít nhất
một đòn trúng. Một phiên, khu vắng + `farmhop` + Liên hoàn, xen kẽ A (như cũ) và B (`farmfast` + `farmsurvive` +
`farmprepos`), mỗi đoạn khoảng 2,8 phút. Thể lực luôn khoảng 9 950, không phải nguyên nhân.

| Đoạn | Khu | Quái trúng/phút (tags) | Đòn trúng/phút | Đòn phí/phút | Tiềm năng/phút |
|---|---|---|---|---|---|
| A1 | 5 | 6,8 | 7,1 | 45,0 | 421 k |
| B1 | 5 | 17,3 | 18,7 | 38,5 | 1 192 k |
| A2 | 5 | 11,3 | 11,3 | 45,5 | 734 k |
| B2 | 5 → 3 (`farmhop`) | 10,2 | 10,9 | 37,1 | 791 k |
| A3 | 3 | 8,5 | 9,9 | 54,7 | 652 k |
| B3 | 3 | 7,8 | 8,5 | 35,6 | 597 k |
| **Tổng A** | | **8,9** | 9,5 | 48,5 | **606 k** |
| **Tổng B** | | **11,8** | 12,7 | 37,1 | **860 k** |

- Đòn phí rất nhiều: A chỉ 16 % số đòn có exp, B 26 %. Đòn phí khi quái < 30 % HP: A 77, B 55; khi quái đang bị người
  khác đánh: A 30, B 7 (`farmsurvive` bỏ được phần lớn loại này).
- B hơn A khoảng +32 % quái trúng/phút và +42 % tiềm năng/phút, nhưng phần lớn chênh lệch nằm ở cặp đầu; hai cặp sau
  gần bằng nhau. Cần thêm cặp để chắc chắn.
- Chưa chắc server gửi exp cho từng đòn: nếu server gộp exp của nhiều đòn Liên hoàn (hồi chiêu ngắn) thì "đòn phí" bị
  đếm thừa. `farm.tags` và tiềm năng không bị ảnh hưởng.
