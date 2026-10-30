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
