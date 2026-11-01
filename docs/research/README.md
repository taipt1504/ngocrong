# Nghiên cứu game: cơ chế, gameplay, protocol

Đầu vào cho việc build tính năng mod. Tài liệu chia theo ba mức bằng chứng, mỗi tài liệu ghi rõ mức của mình:

| Mức | Nghĩa | Ở đâu |
|---|---|---|
| **client-confirmed** | đọc từ source decompile, kèm `file:line` | `protocol.md`, `gameplay.md`, `mod-features.md` |
| **captured live** | quan sát trong một phiên thật trên Vũ trụ 4 | `capture.md`, `data/` |
| **external** | source private server, hướng dẫn cộng đồng, forum; có thể khác server chính thức | `external.md` |

| Tài liệu | Nội dung |
|---|---|
| [`protocol.md`](protocol.md) | Framing, XOR, bắt tay `-27`, các multiplexer `-28/-29/-30`. Đặc tả từng cmd server→client và client→server (thứ tự field, kiểu, điều kiện), kèm danh sách cmd mà client bỏ qua. |
| [`gameplay.md`](gameplay.md) | 9 hệ thống theo cách client mô hình hoá: nhân vật và chỉ số, skill, item và option, map/zone/waypoint, quái và boss, NPC và nhiệm vụ, đệ tử/clan/giao dịch/PK, tiền tệ, vòng lặp game. Mỗi hệ thống có mục "Cơ hội cho mod". |
| [`mod-features.md`](mod-features.md) | Kiểm kê 73 tính năng của bản mod hiện tại: kích hoạt, mặc định, cơ chế. Có danh sách lệnh chat, khoảng trống, lỗi. |
| [`capture.md`](capture.md) | Trình tự đăng nhập và đổi map quan sát thật, thống kê 5 281 message, các phát hiện từ bản ghi. |
| [`external.md`](external.md) | Công thức chiến đấu, tiềm năng, nâng cấp, đệ tử, boss (từ private server). Những gì server kiểm tra hoặc không kiểm tra. Tín hiệu chống bot của server chính thức. Mod cộng đồng. |
| [`server-session-move-map-items.md`](server-session-move-map-items.md) | Server xử lý gói client: phiên/đăng nhập, di chuyển, đổi map/khu, vật phẩm, chat, giới hạn tần suất. Có phép thử chọn dòng code server lậu gần client 2.5.2 nhất. |
| [`server-combat-mob-boss-pet.md`](server-combat-mob-boss-pet.md) | Server xử lý gói đánh và skill, vòng đời quái, đồ rơi và quyền nhặt, boss, đệ tử, đậu thần, TDLT, hồi sinh, nhiệm vụ. Bảng gói server→client mà mod dựa vào. |
| [`community-mods.md`](community-mods.md) | Mod cộng đồng mới (11/2026) và 30 ý tưởng tính năng C1–C30, kèm danh sách không khuyến nghị. |
| [`proposals.md`](proposals.md) | Đề xuất: việc cần sửa trước, tính năng mới xếp theo giá trị, công sức, rủi ro; những thứ không nên làm; việc cần kiểm chứng. |
| `data/*.tsv` | Bảng dữ liệu server gửi về, giải mã từ cache RMS: 187 map, 88 NPC (kèm menu), 97 quái, 2 103 item, 269 item option, 32 skill template, 221 cấp skill, 63 skill option. |

## Những điều quan trọng nhất

1. **Protocol không có lớp bảo vệ nào.**
   - Gói là TCP thường, XOR với khoá cấp mỗi phiên, không MAC, không số thứ tự.
   - Mọi gói client gửi đều dựng được từ `Service`.
   - Server phát realtime HP của mọi người chơi và quái trong map, nên phần lớn tính năng "thông tin" không cần gửi thêm gì.
2. **Bản mod hiện tại tự để lộ mình.**
   - Polling `OPEN_UI_ZONE` + `PET_INFO` khoảng 0,87 s một lần chiếm 56 % gói client gửi.
   - Tốc chạy mặc định 8.
   - Dịch chuyển gửi 3 gói liền nhau.
   - Client khai `MicroEmulator|2.5.0` trong CLIENT_INFO.
   - Client báo thời gian thực cho mỗi 100 gói di chuyển (`CHECK_MOVE -78`).
3. **Server chính thức có chống bot, nhưng không công khai.** Biết được: captcha khi treo lâu, giới hạn IP, khoá tài khoản không báo trước. Private server gần như không kiểm tra gì, nên đừng lấy chúng làm thước đo an toàn.
4. **Khoảng trống lớn nhất của mod:**
   - trợ lý nhiệm vụ chính;
   - cảnh báo (người lạ, captcha, HP);
   - thông tin chính xác trên màn hình (HP, hồi chiêu, buff, % cấp);
   - lọc đồ theo option;
   - lưu cấu hình auto.

## Cách tái tạo

- Giải mã bảng dữ liệu từ thư mục RMS của MicroEmulator:
  ```
  python3 tools/research/dump_rms.py "<home>/.microemulator/slot_1/suite-Dragonboy250 v3.5" docs/research/data
  ```
- Bắt gói, chụp màn hình, điều khiển client bằng lệnh: `tools/research/capture/apply.sh` (hướng dẫn trong đầu file). Script luôn chạy trên một git worktree riêng, không đụng `src/`.
- Thống kê bản ghi:
  ```
  python3 tools/research/capstats.py src/dragonboy252/java/nro/net/Cmd.java <capture>/msgs.tsv
  ```
- Bản ghi thô (`msgs.tsv`) và ảnh chụp không được commit. Chúng chứa id nhân vật, chat của người chơi khác và cache RMS có mật khẩu.

## Cơ sở tri thức server (11/2026)

Hai tài liệu `server-*.md` tổ chức theo từng gói client gửi: hàm ghi trong `Service.java`, handler trong bốn mã nguồn server lậu, các kiểm tra, hậu quả khi vi phạm và hàm ý cho mod. Mục đích là giữ mod trong đúng phạm vi client gốc làm, không phải tìm chỗ server không kiểm tra. Server chính thức có chống bot không công khai, nên "server lậu không kiểm tra X" không bao giờ là lý do để gửi thứ client gốc không gửi.

Những luật quan trọng nhất:

1. **Dòng gần client 2.5.2 nhất là `NDLong1601/nro-server` (`nro.models`).** So thứ tự đọc 22 gói client→server: 18 khớp, 2 chấp nhận được, 2 lệch. Không dòng nào hiểu đúng 2.5.2 (cả bốn đọc `-29/0` và `11` theo bản cũ), nên số liệu của chúng chỉ là mô hình.
2. **Bước nhảy dài bị kéo về trên server chính thức** [live]: server gửi `RESET_POINT 46`, client trượt về (`statusMe 16`). Bước ≥ 300 px chưa lần nào giữ được, bước < 200 px trên mặt đất thì giữ. Không server lậu nào có kiểm tra này, nên chúng không dùng được để đo an toàn di chuyển. **Người dùng xác nhận 2026-11-02:** có TDLT thì khoảng cách dịch chuyển không giới hạn, client gốc nhảy thẳng tới quái bằng một bước. Các lần kéo về ở trên nhiều khả năng do chỗ đáp không đứng được (chưa kiểm chứng), nên mod nhảy một bước nhưng vẫn đáp lên mặt đất và lùi khi bị kéo về.
3. **Một gói đánh, một mục tiêu.** Gói đánh trước hồi chiêu hoặc vào quái đã chết bị bỏ im lặng, không mất KI hay hồi chiêu. Đánh cận chiến ngoài tầm (50–100 px tuỳ dòng) là trượt nhưng vẫn mất hồi chiêu, KI, thể lực. `-94` là gói đồng bộ hồi chiêu định kỳ, không phải tín hiệu bị từ chối; tín hiệu đánh trúng là `-3` cộng exp và HP giảm trong `-9`.
4. **Đòn cuối giữ đồ rơi**; đệ tử giết thì đồ thuộc chủ. Thời gian chỉ chủ nhặt 15–45 s tuỳ dòng; client không được báo lúc đồ thành của chung.
5. **Nhặt đồ: 1 lần/giây/người** ở mọi dòng lậu, gói dư bị bỏ im lặng. Client gốc chỉ nhặt trong ô 40 × 40 px.
6. **Đổi khu: 10 s/lần** ở ba trong bốn dòng (dòng ND 5 s); khu đầy báo "Khu vực đã đầy". **Người dùng xác nhận 2026-11-02:** server chính thức là 5 s, mod chờ 5 s giữa hai lần đổi khu.
7. **Đăng nhập:** sai mật khẩu 5 lần khoá IP 15 phút (lậu), đăng nhập trùng đá phiên cũ, 2–5 kết nối/IP.
8. **Hồi quái chính thức** có trung vị 5,6 s ± 0,4 (live), khác 2 s của server lậu.

Chưa xác định trên server chính thức: ngưỡng kéo về thật (người dùng xác nhận khoảng cách không giới hạn khi có TDLT; chỗ đứng chưa kiểm chứng), hồi chiêu dung sai và tầm cận chiến, thời gian chủ đồ, tần suất nhặt có giới hạn không, cách dùng `-78`/`-120`/`-121`, timeout rảnh, giới hạn IP. Các mục này chỉ được lấp bằng quan sát thụ động khi chơi bình thường, không dò server.
