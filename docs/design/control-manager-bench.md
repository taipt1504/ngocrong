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
| Game giả API 1, manager sau mục 7.7 (2026-11-03, load 17–20) | 605 / 771 | PASS | `ui.age` p95 424–430 ms; như trước |
| Hook không có `api()`, manager sau mục 7.7 (2026-11-03, load 17–20) | 619 / 766 | PASS | như trước |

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


## Sau khi thu nhỏ vùng vẽ (M3, commit `403860d`)

Thay đổi: thẻ Tổng quan chỉ thay phần đổi và tự vẽ lại cả thẻ khi loại trạng thái đổi (ack về chỉ vẽ lại dòng Mod); nút
Dừng tất cả chỉ đổi kiểu khi trạng thái dừng đổi (không theo "Đã áp"); mô tả thẻ tính năng là `WrapText` (vẽ dòng chữ,
không document, không caret) thay `JTextArea`; Nhóm mod được bố cục và vẽ ngoài màn hình sau khi cửa sổ mở, mỗi sự kiện
EDT một mảnh (một cột hoặc một thẻ), thay vì ở lần chuyển mục đầu.

Bộ đo thêm: mục "first switch to Nhóm mod" (chuyển sang Nhóm mod lần đầu, tách khỏi pha tìm), `edt.paint` và
`edt.dirty_kpx` ở mỗi pha. `edt.dirty_kpx` là diện tích xin vẽ lại trong một lượt `RepaintManager`, chỉ tính component
đang hiện; bảng in giá trị chia 1 000 nên cột "ms" đọc là kpx. Số này gần như không phụ thuộc tải máy. Dòng `[perf]
edt.paint` của lượt > 30 ms nay liệt kê ba lớp có vùng bẩn lớn nhất (trước đây tính cả component đang ẩn, nên từng chỉ
nhầm vào bảng C30 ẩn).

So sánh xen kẽ, 10 slot, 2026-11-02, load average 5–6 (máy vẫn bận, nhẹ hơn lần đo trước). **Bản trước** = mã manager
của `5833277` cộng đúng các thay đổi bộ đo trên (cùng kịch bản, cùng probe), **bản mới** = `403860d`. Thứ tự chạy
B1, N1, B2, N2, B3, N3.

| Chỉ số | B1 | B2 | B3 | N1 | N2 | N3 |
|---|---|---|---|---|---|---|
| Vùng vẽ pha áp, p95 (kpx) | 537 | 537 | 537 | 262 | 262 | 262 |
| Vùng vẽ pha dừng/tiếp tục, p95 (kpx) | 596 | 596 | 596 | 324 | 324 | 324 |
| `edt.paint` pha áp, p95 / p99 | 14,5 / 20,2 | 10,6 / 14,8 | 9,7 / 14,5 | 7,6 / 13,5 | 7,7 / 14,3 | 7,2 / 14,4 |
| `edt.event` p99 áp / dừng / tìm | 19,9 / 14,6 / 11,4 | 18,1 / 18,0 / 10,1 | 18,1 / 16,7 / 15,3 | 16,1 / 19,7 / 18,2 | 17,0 / 10,4 / 19,5 | 17,2 / 9,7 / 8,9 |
| Chuyển sang Nhóm mod lần đầu, lượt vẽ max | 63 | 25 | 29 | 21 | 21 | 19 |
| Vẽ ngoài màn hình Nhóm mod: số sự kiện / max | — | — | — | 115 / 6,4 | 115 / 5,3 | 115 / 7,0 |
| Sự kiện EDT > 50 ms sau khi cửa sổ đã mở | 1 (63, chuyển Nhóm mod) | 1 (53, lúc đăng nhập) | 0 | 0 | 0 | 0 |
| Lượt vẽ > 30 ms sau khi cửa sổ đã mở | 1 | 5 (đều có 10 thẻ Tổng quan) | 0 | 1 (31, thanh trên) | 1 (32, bảng thành viên) | 0 |

M1 (`apply.e2e` p95 52–54), M5 (`stop.e2e`) và M6 (`ui.search` p50 125–129) như nhau ở cả hai bản. Không tính các
sự kiện của lúc mở cửa sổ (dựng giao diện 0,5–0,8 s, lượt vẽ đầu của cửa sổ emulator, `WINDOW_GAINED_FOCUS` tới 1 s): có ở
cả hai bản, trước khi kịch bản chạy.

Đọc số:

- Vùng vẽ khi ack về giảm một nửa (537 → 262 kpx p95): trước đây mỗi ack vẽ lại nguyên 10 thẻ (240 kpx) cùng nút Dừng.
  Phần còn lại là dòng Mod của các thẻ, "Đã áp n/m" ở thanh trên và thanh trạng thái.
- Lần chuyển sang Nhóm mod đầu tiên: lượt vẽ max 19–21 ms thay 25–63 ms; việc vẽ trước chia thành 115 sự kiện, sự kiện
  lớn nhất ≤ 7 ms.
- p99 pha tìm không so được với bảng giai đoạn 2–3 phía trên: lần chuyển sang Nhóm mod đầu tiên nay nằm ở mục riêng.
  Giữa bản trước và bản mới ở cùng kịch bản, p99 pha tìm dao động 9–20 ms ở cả hai, chưa thấy khác biệt rõ.
- Nhảy cuộn: ảnh `PerfShots` cảnh Nhóm mod của bản trước mở ra ở giữa danh sách (thẻ "Trạng thái đệ", caret của
  `JTextArea` cuộn tới chính nó sau khi dựng lại); bản mới mở ở đầu danh sách. Ảnh đã xem rồi xoá, không commit.
- Lần chạy thử trước đó ở load 8–17 có những sự kiện 63–238 ms trong pha áp. Đó không phải lượt vẽ: đó là chính
  `perfSaveAndApply` của bộ đo trên EDT (`ui.groups.save` p99 tới 232 ms), xảy ra cùng lúc ghi đĩa chậm (`store.write`
  max 2,2 s). `StoreWriter.submit` chỉ giữ khoá rất ngắn, nên nghi là EDT chờ I/O khác trong đường lưu, ví dụ
  `ManagerLog` in ra stdout đã chuyển hướng vào file. Chưa chứng minh. Ở load 5–6 thì không có.

**M3**: ba lần chạy bản mới đều không có sự kiện EDT > 50 ms sau khi cửa sổ mở. p99 sự kiện EDT của pha áp 16–17 ms, vẫn
quanh ngưỡng 16 ms. Chưa đo trên máy rảnh.

## Sau khi tách stdout khỏi EDT (M3, 2026-11-03)

Thay đổi (commit `230a324`): dòng stdout của `ManagerLog`, các dòng `[perf]` của probe (`edt.slow`, `edt.paint`,
`edt.layout`, trước đây in ngay trong lượt vẽ đang đo) và dòng tóm tắt mỗi snapshot của `SlotController` (luồng lõi) đi
qua một luồng `manager-log`, đúng thứ tự, hàng đợi giới hạn 4 096 dòng (đầy thì bỏ dòng stdout, cửa sổ vẫn nhận), xả khi
thoát. `ui.properties` ghi trên `manager-io` 200 ms sau lần đổi cuối, không ghi đồng bộ mỗi lần chuyển mục. **Bản trước**
= `c97acaf` (HEAD lúc bắt đầu), **bản mới** = các commit của mục 7.7 trong `control-manager.md`.

Máy **rất bận** suốt buổi đo (load average 11–46 do các phiên khác chạy cùng lúc). Chưa có lần đo nào trên máy rảnh,
nên ngưỡng p99 16 ms của M3 vẫn **chưa kiểm được**.

**Chứng minh nguyên nhân (không phụ thuộc tải).** Cùng kịch bản 10 slot, stdout nối vào một ống không ai đọc
(`java … | sleep`), giới hạn 4 phút:

| Bản | Kết quả |
|---|---|
| trước | không ra bảng kết quả trong 4 phút (kịch bản dừng lại sau khi bộ đệm ống 64 KB đầy; chưa lấy `jstack` để xem luồng nào chờ) |
| mới | chạy hết kịch bản (áp ×50, dừng/tiếp tục ×20, tìm, nhập icon), ra đủ bảng; load 14–20 |

Với ống đọc chậm (20 dòng/s), load khoảng 6: `ui.groups.save` p95 / max **82 / 141 ms → 17 / 62 ms**; lần chạy lại bản
mới ở load 20+ được 63 / 70 ms (tải máy lấn số đo).

So sánh xen kẽ, 10 slot, stdout vào file như `run.sh` (thứ tự B3, N3, B4, N4):

| Chỉ số | B3 (load 18) | N3 (load 28) | B4 (load 20) | N4 (load 11) |
|---|---|---|---|---|
| `ui.groups.save` p50 / p95 / max | 6,9 / 49 / 293 | 7,3 / 31 / 42 | 3,0 / 10 / 27 | 3,1 / 13 / 18 |
| `edt.event` p99 áp / dừng / tìm | 42,5 / 50,0 / 29,6 | 48,1 / 24,6 / 22,4 | 14,5 / 16,4 / 30,6 | 15,6 / 14,7 / 28,6 |
| `apply.e2e` p95 / max (pha áp) | 81 / 201 | 81 / 106 | 53 / 59 | 54 / 66 |
| `stop.e2e` p95 | 58 | 61 | 47 | 50 |
| Sự kiện EDT > 50 ms (đang chạy pha, max) | 32 (408) | 23 (98) | 3 (161) | 4 (64) |
| Dừng giữ qua đăng nhập lại | PASS | PASS | PASS | PASS |

Đọc số:

- Đuôi dài của `ui.groups.save` (293 ms ở B3) không còn ở bản mới dưới tải tương đương hoặc nặng hơn (max 42 ms ở
  load 28). Phần còn lại là CPU bị tranh (EDT không được chạy), không phải chờ I/O.
- N4 là lần nhẹ nhất (load 11): p99 pha áp 15,6 ms, pha dừng 14,7 ms, dưới ngưỡng 16; B4 (load 20) cũng được 14,5 /
  16,4, nên con số này không phải nhờ lần sửa. Pha tìm 28,6 ms (B4 30,6), do lượt vẽ khi lọc 39 thẻ, không phải do
  stdout. M3 "p99 ≤ 16 ms" vẫn phải đo lại trên máy rảnh.
- Lần chạy bản trước đầu buổi (10 slot, load khoảng 5) có bốn sự kiện EDT 58, 88, 174, 225 ms trong lúc "Đăng nhập tất
  cả", sau khi cửa sổ đã mở (lượt `refresh` từ `SlotController`), ngoài các pha của bảng. Chưa tìm nguyên nhân.
- Các sự kiện > 50 ms còn lại ở bản mới đều là lượt vẽ (`RepaintManager`) hoặc nhập icon, xảy ra ở cả hai bản.

Số đo dừng / áp (M1 `apply.e2e` p95 53–54 ms, M5 `stop.e2e` p95 47–50 ms ở lần nhẹ) như trước.
