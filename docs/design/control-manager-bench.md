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

## Sau giai đoạn 1 (đường dữ liệu không trễ)

Manager ở commit `2c5bfd5` (đẩy snapshot qua notifier, thanh ghi mong muốn có phiên bản, "Dừng tất cả", `UiPump`,
ghi file và giải mã icon ngoài EDT), game giả ở chế độ API 2. Lệnh: `tools/perf/run.sh`.

Kịch bản có thêm hai pha thay cho pha "đứng yên" của baseline:

- **đứng yên thật**: game giả không đổi gì (`-Dnro.perf.still=1`), đo M8 / M10 đúng định nghĩa;
- **đang chạy**: HP, toạ độ, số quái đổi mỗi 0,5–2 s, giống pha "đứng yên" của baseline (game giả lúc đó vẫn chạy), nên
  so với baseline ở pha này.

CPU và rác được tách: luồng `manager-*` riêng, EDT riêng (EDT dùng chung với emulator: timer vẽ và trạng thái của
emulator chạy trên đó). Baseline cộng hai phần, nên cột so sánh dùng tổng.

| Chỉ số | Mục tiêu | 1 slot | 4 slot | 10 slot | Baseline (1 / 4 / 10) |
|---|---|---|---|---|---|
| M1 offline: bấm → ack hiện trên UI, p50 / p95 (`apply.e2e`, gồm 0–40 ms chờ tick giả và ~6 ms áp giả) | ≤ 60 ms + tick | 36 / 55 | 31 / 53 | 32 / 53 | 610 / 768 · 617 / 763 · 607 / 773 |
| M1: bấm → thanh ghi mọi slot đã ghi, p95 / max (`apply.cmd`) | ≤ 10 ms | 1,0 / 2,7 | 1,3 / 2,3 | 2,9 / 3,8 | — |
| M1: hook dựng snapshot có ack → UI, p95 (`apply.ack.ui`) | ≤ 50 ms | 1,9 | 3,0 | 6,5 | — |
| Lưu nhóm trên EDT, p50 / p95 (`ui.groups.save`) | — | 1,7 / 3,1 | 1,7 / 3,3 | 1,7 / 3,8 | 39 / 69 · 35 / 60 · 37 / 64 |
| Ghi file nháp trên EDT, p95 (`ui.groups.dirty`) | — | 0,25 | 0,21 | 0,20 | 5,1 · 4,6 · 4,4 |
| M2 tuổi dữ liệu khi lên bảng, p50 / p95 (`ui.age`, pha đang chạy) | ≤ 500 ms | 41 / 44 | 39 / 44 | 33 / 43 | 204 / 362 · 228 / 409 · 209 / 420 |
| M3 sự kiện EDT p99 / max trong các pha (đang chạy, áp, dừng, tìm, nhập icon) | p99 ≤ 16, không > 50 | 7,9 / 23 | 14 / 34 | 12,6 / 32 | max 38–815 |
| M3 số sự kiện EDT > 50 ms sau khi cửa sổ đã mở | 0 | 0 | 0 | 0 | 11–16 |
| M5 "Dừng tất cả" → mọi slot báo đã dừng, p50 / p95 / max (`stop.e2e`) | p95 < 150 ms | 17 / 46 / 46 | 29 / 46 / 50 | 27 / 47 / 51 | chưa có |
| M5: bấm → cờ dừng mọi slot đã ghi, p95 (`stop.cmd`) | ≤ 1 ms / slot | 0,36 | 0,55 | 1,0 | — |
| Dừng giữ qua đăng nhập lại, "Lưu và áp dụng" bỏ qua tài khoản dừng, "Tiếp tục" bật lại | đúng | PASS | PASS | PASS | — |
| M6 gõ ô tìm → lọc xong, p50 / max (`ui.search`, tính từ phím cuối, gồm giãn 120 ms) | ≤ 150 ms | 123 / 133 | 126 / 130 | 129 / 131 | 5 / 29 (lọc mỗi phím) |
| M6 phần lọc (`ui.cards.filter`, `setVisible` trên thẻ dựng sẵn), max | ≤ 16 ms | 2,2 | 2,2 | 1,2 | 20–33 (dựng lại thẻ) |
| Nhập 2 000 icon: EDT bị chặn / tổng thời gian (luồng nền) | — | 2,4 / 773 | 2,8 / 889 | 2,0 / 727 | 673–815 trên EDT |
| M7 khởi động | ≤ 3,2 s | 1 771 | 1 187 | 1 128 | 2 202 / 1 458 / 1 113 |
| M8 đứng yên thật: CPU `manager-*`, % một lõi mỗi slot | ≤ 0,2 | 0,046 | 0,031 | 0,010 | — |
| M8 đứng yên thật: CPU EDT (cả emulator), % một lõi | — | 0,10 | 0,22 | 0,16 | — |
| M10 đứng yên thật: rác `manager-*`, KB/s mỗi slot | ≤ 20 | 2,3 | 2,7 | 2,7 | — |
| Pha đang chạy: CPU `manager-*` + EDT, % mỗi slot | — | 0,57 | 0,29 | 0,17 | 1,76 / 0,26 / 0,24 |
| Pha đang chạy: rác `manager-*` + EDT, KB/s mỗi slot | — | 101 | 125 | 150 | 459 / 102 / 116 |

Nhận xét:

- M1 offline không còn phụ thuộc nhịp đọc: 0,6 s xuống 31–36 ms điển hình. Phần còn lại gần hết là chờ tick giả (40 ms)
  và chi phí áp giả; phần manager (ghi thanh ghi, đưa ack lên UI) dưới 10 ms ở cả 10 slot.
- Khi đang chạy, CPU và rác mỗi slot ngang baseline ở 4–10 slot (cao hơn 10–30 % về rác) vì dữ liệu được đọc tới 2–4 lần/s
  thay vì 1 lần/s, đổi lại bảng tươi hơn 10 lần (40 ms thay vì 400 ms). Khi đứng yên, phần của manager gần 0.
- EDT chỉ còn sự kiện > 50 ms lúc dựng và vẽ cửa sổ lần đầu (0,4–0,8 s, có từ trước); sau đó không còn sự kiện nào quá
  35 ms ở 1, 4 và 10 slot.
- `ui.pump.rows` trong bảng thô là số hàng được vẽ lại mỗi lần (ghi như µs, nên hiện 0,004 = 4 hàng).
- Trên dòng 1 slot của pha đang chạy, phần cố định (timer của emulator trên EDT) chiếm phần lớn.

### Tương thích với `game.jar` cũ (4 slot)

| Trường hợp | `apply.e2e` p50 / p95 | Dừng giữ qua đăng nhập lại | Ghi chú |
|---|---|---|---|
| Game giả API 1 (`API=1`: không có thanh ghi, dựng snapshot 400 ms) | 612 / 770 | PASS | manager đọc theo nhịp 1 s, lệnh `mod` qua FIFO; `ui.age` p95 412–448 ms |
| Hook bản cũ không có `api()` (`STUB=build/libs/perfstub-api1.jar`) | 615 / 776 | PASS | `HookAdapter` nhận API 1 vì thiếu hàm; "Dừng tất cả" đi qua FIFO, không có ack |

## Sau giai đoạn 2–3 (khung giao diện mới, Nhóm mod bốn cột)

Manager ở commit `485fced`, game giả API 2, cùng kịch bản. Máy **đang tải nặng** trong lúc đo (load average 7–12 do các
phiên làm việc khác chạy cùng), nên các số EDT dưới đây nhiễu hơn bảng giai đoạn 1. Lần chạy 4 slot đầu tiên không ra
kết quả (log bị `run.sh` xoá, không biết lý do); chạy lại với log giữ lại thì đủ, không có ngoại lệ.

| Chỉ số | Mục tiêu | 1 slot | 4 slot | 10 slot |
|---|---|---|---|---|
| M1 offline, p50 / p95 (`apply.e2e`) | ≤ 60 ms + tick | 37 / 53 | 34 / 51 | 33 / 54 |
| M2 tuổi dữ liệu, p50 / p95 (`ui.age`, đang chạy) | ≤ 500 ms | 39 / 44 | 38 / 44 | 31 / 44 |
| M5 dừng tất cả, p95 / max (`stop.e2e`) | p95 < 150 ms | 49 / 51 | 45 / 49 | 52 / 61 |
| M6 gõ ô tìm → lọc xong, p50 / max (`ui.search`) | ≤ 150 ms | 126 / 137 | 125 / 131 | 126 / 131 |
| M6 phần lọc, max (`ui.cards.filter`) | ≤ 16 ms | 3,5 | 5,7 | 2,0 |
| Lưu nhóm trên EDT, p50 / p95 (`ui.groups.save`, thêm bảng thay đổi và SpendCheck) | — | 4,8 / 25 | 7,5 / 15 | 7,8 / 13 |
| M3 sự kiện EDT > 50 ms sau khi cửa sổ đã mở | 0 | 3 | 0 | 2 |
| M3 sự kiện EDT p99 (áp, dừng, tìm), 10 slot | ≤ 16 | — | — | 18 / 24 / 24 |
| Dừng giữ qua đăng nhập lại | đúng | PASS | PASS | PASS |

So sánh cùng tải (10 slot, chạy xen kẽ bản trước giai đoạn 2 `81d276a` và bản mới, load average 7–11):

| Lần | Sự kiện EDT > 50 ms | p99 pha áp | p99 pha tìm |
|---|---|---|---|
| `81d276a` lần 1 | 1 (66 ms, pha dừng) | 15 | 12 |
| bản mới lần 1 | 2 (50 ms dừng, 58 ms nhập icon) | 16 | 15 |
| `81d276a` lần 2 | 0 | 9 | 5 |
| bản mới lần 2 | 1 (55 ms, pha tìm) | 22 | 23 |

Mọi sự kiện chậm là một lượt vẽ của `RepaintManager` (hoặc lần chuyển sang Nhóm mod lần đầu, dựng 39 thẻ). Probe
`edt.layout` / `edt.paint` (chỉ khi `-Dnro.perf`): bố cục ≤ 1 ms, vẽ p95 11 ms, các lượt quá 30 ms là vẽ cả vùng lớn
của cửa sổ. **M3 chưa đạt** ở bản mới: khoảng một lượt vẽ 50–80 ms mỗi lần chạy 10 slot và p99 cao hơn bản cũ ở pha áp
và tìm; dưới tải này bản cũ cũng có lúc vượt 50 ms. Việc tiếp: đo lại trên máy rảnh, rồi thu nhỏ vùng vẽ khi ack về (thẻ
Tổng quan, thanh trên, thanh trạng thái vẽ lại theo ô thay vì cả panel) và mô tả thẻ dạng nhẹ hơn `JTextArea`.

