# MOD DP 250 so với mod của mình: tổng hợp và lộ trình nâng cấp

Tài liệu này gom kết luận của 01–05 thành một danh sách việc. Chi tiết, bằng chứng và mức độ chắc chắn nằm ở mục được dẫn. Mọi đề xuất phải qua nguyên tắc mod (`docs/control-manager/MODS.md` mục 0):
- không gói tự chế, không gửi dữ liệu ra ngoài;
- mod tự quyết chiến lược;
- một việc một setting;
- không menu mod trong game;
- đo trước khi chốt.

## 1. Bức tranh chung

DP 250 là bản port Unity, mỗi cửa sổ game tự chứa mod của mình: menu nổi trong game, phím tắt, lệnh chat. Cài đặt lưu thành file nhị phân theo tên nhân vật. Mod của mình điều khiển nhiều tài khoản từ Control Manager.

| Mặt | DP 250 | Mod của mình |
|---|---|---|
| Đánh quái | Nhịp 100 ms. Đi bộ kiểu "nhảy ô" 72 px mỗi nhịp hoặc dịch chuyển mỗi nhịp. Gói đánh gửi thẳng qua socket, sàn 415 ms (01 §3, §6.3) | Theo nhịp server, có cổng E1–E5, đi bộ thật khi không TDLT |
| Đi bản đồ | Đồ thị rộng hơn, chọn mục menu NPC theo chữ, gỡ cạnh khi NPC vắng (02 §1) | Có giá cho capsule, chặn map theo nhiệm vụ, gỡ kẹt, thử lại 3 lần mỗi map |
| Đăng nhập | Cách 35 s giữa hai lần, không về map cũ (02 §3) | Chính sách theo lý do, về lại map và khu cũ, giới hạn số slot gọi cùng lúc |
| Đồ, đậu, chỉ số | Nhiều thao tác một lần: dùng N món, bộ đồ, cộng tới mức. Có vài lỗi (03) | Lịch buff, giữ đậu, stash; thiếu cộng tiềm năng theo mức |
| Đệ tử | Hỏi `-107` mỗi giây, ép trạng thái đệ (04 §1) | Theo E16, giãn nhịp |
| Mạng ngoài | Captcha gửi tới `vietanhnd.site` qua HTTP, mở web quảng cáo mỗi ngày, proxy khoá nhà bán (04 §8) | Không gửi ra ngoài |
| Giao diện | Nhiều tuỳ chỉnh mỹ quan: skin, hue, theme, fake chỉ số (05) | Tập trung hiển thị có ích: HUD, thông báo boss, `view*` |

Kết luận: mod của mình chặt và an toàn hơn ở phần lõi (đánh, đi, đăng nhập). DP rộng hơn ở dữ liệu bản đồ, vài thao tác tiện lợi và phần hiển thị. Lợi ích lớn nhất khi học DP là: dữ liệu (cạnh map, nhóm hiệu ứng item, luật giữ đồ), cách chọn menu theo chữ, và vài tự xử lý không cần setting.

## 2. Lỗi của mình phát hiện qua đối chiếu (đã kiểm trong code)

| # | Lỗi | Bằng chứng | Hướng sửa |
|---|---|---|---|
| B1 | `MapLinks` có hai cạnh cùng NPC 19, cùng mục 3, khác đích | `MapLinks.java:134` `addNpcLink(45, 48, 19, 3)` và `:159` `addNpcLink(45, 46, 19, 3)`. DP đi 45→48 bằng "Đến Kaio", 45→46 bằng đi bộ tới (100, 576) (02 §8.2) | Bỏ cạnh NPC 45→46, dùng đường đi bộ. Kiểm trên Vũ trụ 15 |
| B2 | Khi bật "Xoá hiệu ứng" (`hideFusion`), client bỏ luôn gói `FUSION` (125) mà client gốc gửi lúc nhận hợp thể 4/5 | `Char.java:2144–2149`: `Service.gI().funsion(fusion)` nằm trong `if (!HideObjects.hideFusion)`. DP vẫn gửi gói này (04 §2) | Đưa `funsion(4/5)` ra ngoài điều kiện, chỉ ẩn hiệu ứng. Đây là sửa client, cần tạo lại file patch |

## 3. Lộ trình nâng cấp

Ưu tiên theo lợi ích chia cho rủi ro. "Setting" là số setting mới; mục tiêu là 0, mod tự làm.

### Đợt 1: dữ liệu và độ tin cậy khi đi (không setting mới)

1. **Thêm các cạnh map còn thiếu** (02 §8.2):
   - 50↔154↔155 (Bill, Ngục tù), 155↔166;
   - 153→165 (Khiêu chiến Boss);
   - 0→149 cùng chuỗi Khí Ga 147–152;
   - 52↔181;
   - chuỗi Noel 173–175 (chỉ khi server bật sự kiện);
   - 160–163;
   - "Về nhà" từ 85–91.

   Kiểm từng cạnh bằng "Đi tới map…".
2. **Chọn mục menu NPC theo chữ** (02 §8.3): `MapStep` mang danh sách chữ VI/EN/ID. Có chữ thì so chữ, không thì dùng vị trí. Gói gửi vẫn là `confirmMenu`. Sửa được gốc rễ lỗi kiểu B1.
3. **Gỡ cạnh khi NPC vắng rồi tính đường lại** (02 §8.4). Hiện mới làm cho Ca Lích, cần mở rộng cho mọi cạnh NPC.
4. **Tự bấm "từ chối" ở menu sự kiện chặn đường** (02 §8.7). Hợp quy tắc 0.7.
5. **Gỡ kẹt khi nạp map** (02 §8.6): chờ 10 s, xin lại template một lần, rồi mới xin lại khu qua `ZoneCore`. Cần đo xem có thật sự kẹt trên Vũ trụ 15 không.
6. **Đo sàn `xmapdelay`**: 0,5 s so với 0,2 s và 0,1 s, tính từ lúc nạp xong map (02 §8.5). Chỉ hạ nếu không tăng lỗi.

### Đợt 2: đồ và tài nguyên

7. **`dropids` dạng `ID-N`**: vứt khi hạn sử dụng (option 93) còn dưới N ngày. Vẫn đi luồng hỏi server rồi trả lời "Có" (03 §1, §7).
8. **`ItemGuard` theo option type 9/10**: tự giữ mọi đồ set kích hoạt và dòng "$[n]" (03 §1).
9. **Nhóm hiệu ứng trong `BuffScheduler`**: bản thường và bản 2 (381/1150…, 1517/1518), các món ăn 663–667, và cả Bổ khí 383/1151 mà DP bỏ sót. Kiểm live trước xem server giữ một hay hai hiệu ứng (03 §2).
10. **Cộng tiềm năng theo chuỗi mức đích**, ví dụ "20sd-200hp-…". Gói chỉ gửi 1/10/100 như client gốc và chờ `-42` (03 §4). Một setting: danh sách mức đích, do người chơi chọn.
11. **Rút đậu từ rương ra túi khi ở nhà**, bổ sung cho `BeanKeeper`. Không setting (03 §3).
12. **Lịch sử nhặt thêm cột trung bình mỗi giờ** ở manager (03 §1, 01 §9).

### Đợt 3: chiến đấu và đệ

13. **Toạ độ người khác và boss theo server, không nội suy** (`Char.moveTo`, 01 §8.2). Giúp `akb`, `bosshunt`, `evhunt` đánh trúng boss đang chạy. Không đụng `setResetPoint`. Đo tỉ lệ trúng trước khi chốt.
14. **Khôi phục thanh skill theo tài khoản** bằng `GameScr.sendOnScreenSkill()` (gói `-113` gốc), một lần sau khi vào game (01 §6.6).
15. **`flagoff` phản ứng cả khi đệ bị đánh** (04 §10).
16. **`petfuse` hợp thể ngay khi đang nguy hiểm** (HP thấp, đang bị đánh), không thêm ô chỉnh. Đo trước (04 §10).
17. **Kiểm `petcall` chọn quái gần nhất.** DP chọn xa nhất, có thể là lỗi của DP (04 §1, 01 §6.7).
18. **Lọc loại tiêu điểm** (NPC/quái/đồ/người/đệ/pet) trong `Char.searchFocus` (01 §7). Cần người dùng xác nhận có muốn không.

### Đợt 4: hiển thị và quản lý

19. **Lịch sử boss cục bộ trong Control Manager**: phân tích `chatVip` xuất hiện/bị giết, nhóm theo họ boss, ước chu kỳ xuất hiện, bấm một dòng để đi tới map qua `bosshunt`. Không gửi ra ngoài (04 §10.1).
20. **Lọc và sắp xếp cho `view2`**: boss, hành tinh, đệ, khác bang (05 §4.3).
21. **Gộp ẩn pet vào `annguoi`** thành một lựa chọn 3 mức (05 §4.3).
22. **`xdh` thành thang mức**, chỉ gồm chi tiết vẽ chưa có key riêng. Đo bằng `Bench` (05 §4.3).
23. **Ping trong HUD**, đo thụ động từ gói gốc, không gói mới (05 §4.3, 01 §10).
24. **Tầng ghi đè theo id tài khoản** trên giá trị nhóm, có nút "Bỏ ghi đè" (05 §4.3).

## 4. Không đem sang (và lý do)

| Ý của DP | Lý do |
|---|---|
| Menu, bảng nổi, phím tắt, lệnh chat trong game | Quy tắc 6 |
| Đi "nhảy ô" mỗi 100 ms, dịch chuyển mỗi nhịp, 3 gói `-7` mỗi lần dịch chuyển, nhích 1 px chống AFK | E8, E9, E10, E12 |
| Gói đánh gửi thẳng qua socket, sàn 415 ms, tầm 5/3 | E3, E4, quy tắc 1 và 3 |
| "Đóng Băng" skill: bỏ hồi chiêu và KI phía client | E3 |
| Hỏi `-107` mỗi giây, ép trạng thái đệ, gửi `-108` mỗi 100 ms | E16 |
| Nhặt đồ người khác, nhặt mỗi 551 ms, vứt bằng `useItem` type 2 thẳng, thu đậu chọn dòng 0 mù | E18, E19, E21 |
| `upPotential` với số bất kỳ mỗi 100 ms, vòng quay không chờ kết quả | Quy tắc 1 (gói client gốc không gửi) |
| Mua/bán nhanh, Auto Sell Gold | Người dùng đã xoá (C22, C23) |
| Fake chỉ số, skin, hue, theme, ẩn vàng/ngọc | Chỉ mỹ quan, có thể dùng để lừa người khác |
| Giải captcha qua API ngoài, mở web mỗi ngày, tải ảnh từ Drive, proxy khoá nhà bán | Gửi dữ liệu ra ngoài; E17 |
| Tiền tố `#n` trong auto chat | Lộ người dùng mod |

## 5. Câu hỏi cho người dùng trước khi làm

1. **Hết KI mà hết đậu**: DP về nhà ăn đùi gà khi KI < 10 hoặc < 5 %. Mình đã xoá việc về nhà. Mod có nên tự xử lý (đứng chờ hồi KI, hoặc đổi sang skill rẻ nhất), không thêm setting (01 §11)?
2. **Lọc loại tiêu điểm** (mục 18) có cần không, hay hiện tại đã đủ?
3. **Thứ tự làm**: đề xuất đợt 1 trước, vì nó sửa lỗi đường đi và không thêm setting.
