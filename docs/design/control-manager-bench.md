# Control Manager: số đo bộ đo offline

Bộ đo của [`control-manager.md`](control-manager.md) mục 1.4: `tools/perf/run.sh` chạy `manager.jar` với game giả
`build/libs/perfstub.jar` (MIDlet rỗng, `nro.ManagerHook` giả cùng hợp đồng reflection, không nạp game thật, không mở
socket tới server nào), trong một thư mục home tạm mới cho mỗi lần chạy, với tài khoản giả "TK 1".."TK n" do
`perf.PerfRun` sinh ra. Home tạm bị xoá sau mỗi lần chạy. Kịch bản: đăng nhập tất cả, 20 s đứng yên, 50 lần "Lưu và áp
dụng" (đổi ngẫu nhiên một key hiển thị), 20 lần "Dừng tất cả" rồi "Tiếp tục" (khi bản build có), gõ ô tìm 3 lượt, nhập
2 000 icon giả.

Đây là **số offline**: game giả tick mỗi 40 ms và áp mỗi key mất 20 µs (500 µs với key ghi RMS). Nó đo phần manager và
biên reflection, không phải độ trễ "Lưu → đã áp" trong game thật (mục 1.2).

Máy: macOS 15 (Darwin 24.0.0), Corretto 21.0.8. Số là mili giây trừ khi ghi khác.

## Baseline (giai đoạn 0, trước khi đổi đường dữ liệu)

Manager ở commit `8da3922` (đọc theo nhịp 1 s, `invokeAndWait`, lệnh `mod` trong hàng FIFO), game giả ở chế độ API 1 (dựng
snapshot đầy đủ mỗi 400 ms như hook cũ). Lệnh: `MANAGER=… API=1 tools/perf/run.sh`.

| Chỉ số | Probe | 1 slot | 4 slot | 10 slot |
|---|---|---|---|---|
| M1 offline: bấm "Lưu và áp dụng" → ack hiện trên UI, p50 / p95 | `apply.e2e` | 610 / 768 | 617 / 763 | 607 / 773 |
| Lưu nhóm trên EDT (ghi 2 file + dựng lại thẻ), p50 / p95 | `ui.groups.save` | 39 / 69 | 35 / 60 | 37 / 64 |
| Ghi file nháp trên EDT mỗi lần chỉnh, p95 / max | `ui.groups.dirty` | 5,1 / 19 | 4,6 / 17 | 4,4 / 15 |
| M2 tuổi dữ liệu khi lên bảng, p50 / p95 | `ui.age` | 204 / 362 | 228 / 409 | 209 / 420 |
| M3 sự kiện EDT p99 / max khi đứng yên | `edt.event` | 5,7 / 38 | 4,6 / 19 | 9,4 / 82 |
| M3 số sự kiện EDT > 50 ms trong 50 lần áp | `edt.slow` | 14 | 10 | 14 |
| M5 "Dừng tất cả" | — | chưa có | chưa có | chưa có |
| M6 gõ ô tìm → lọc xong, p50 / p95 / max | `ui.search` | 5,0 / 20 / 29 | 5,4 / 18 / 33 | 5,2 / 18 / 20 |
| Nhập 2 000 icon: EDT bị chặn | `icons.import` | 815 | 673 | 673 |
| M7 khởi động tới cửa sổ manager dùng được | `startup` | 2 202 | 1 458 | 1 113 |
| M8 CPU luồng manager + EDT khi đứng yên, % một lõi mỗi slot | ThreadMXBean | 1,76 | 0,26 | 0,24 |
| M10 rác của luồng manager + EDT khi đứng yên, KB/s mỗi slot | ThreadMXBean | 459 | 102 | 116 |
| Lượt đọc 1 s: tổng, p95 / chờ EDT trong `invokeAndWait`, p95 | `poll` / `poll.edtwait` | 2,0 / 0,44 | 3,9 / 0,24 | 6,0 / 0,73 |

Nhận xét:

- M1 bị chặn bởi nhịp đọc 1 s cộng một tick: khoảng 0,6 s điển hình, 0,8 s xấu nhất, không phụ thuộc số slot.
- M2: snapshot được dựng mỗi 400 ms và đọc mỗi 1 s, nên dữ liệu trên bảng đã cũ 0,2–0,4 s.
- M8 / M10 khi 1 slot bị chi phối bởi phần cố định (refresh 1 Hz, sự kiện vẽ); từ 4 slot trở lên là khoảng 0,25 % và
  100 KB/s mỗi slot, vượt ngân sách 0,2 % và 20 KB/s.
- EDT bị chặn 0,7–0,8 s khi nhập 2 000 icon; với 16 063 icon thật sẽ là vài giây.
- Khởi động 1 slot chậm hơn vì là lần chạy đầu (JIT, cache đĩa); các lần sau 1,1–1,5 s.
