# Thống kê chơi: ghi số liệu và bảng điều khiển (2026-11-04)

Trạng thái: **đã implement** (manager, không đổi hook). Code: `src/manager/java/dev/taipt/manager/stats/` (ghi, lưu,
truy vấn) và `src/manager/java/dev/taipt/manager/ui/stats/` (trang Thống kê). Đường dẫn trong tài liệu tính từ
`src/manager/java/dev/taipt/manager/` trừ khi ghi rõ.

Mục đích: người chơi bật mod, chơi hằng ngày, và có bằng chứng theo ngày, theo tháng để biết thay đổi nào của mod làm
tăng TN/giờ, giảm đòn phí, giảm chết, đổi khu ít hơn; so được hai biến thể đánh (`combat.variant`) trên dữ liệu chơi
thật, không chỉ trên các lần bench ngắn của `tools/bench/ctrace.py`.

## 1. Nguyên tắc

- **Chỉ trên máy.** Số liệu nằm trong `~/.microemulator/manager/accounts/<id>/stats/`. Không gửi đi đâu (nguyên tắc 1
  của `CLAUDE.md`). Xuất CSV chỉ khi người dùng bấm, vào file người dùng chọn.
- **Mặc định tắt.** Cài đặt → Thống kê → "Ghi thống kê chơi". Lý do: ghi đĩa liên tục (60 dòng/giờ cho mỗi tài khoản, mỗi
  dòng khoảng 150–250 byte, tức khoảng 0,3 MB/ngày và 8–10 MB cho 30 ngày với một tài khoản treo cả ngày) và lưu lịch sử
  chơi là việc người dùng nên tự chọn. Không có lý do mạnh để bật sẵn: mod
  vẫn chạy đúng khi tắt. Đây là một setting chung (nguyên tắc 2: tính năng người chơi thật sự chọn), không theo từng tài
  khoản: lọc theo tài khoản làm ở trang Thống kê, không cần tắt ghi riêng một tài khoản.
- **Không lưu tên người chơi khác.** Từ `players` chỉ lấy số đếm (`bench.players`); `zone.attackedby` không được đọc. Tên
  boss là boss của server (như `store/BossKills` đã làm). Lý do mất kết nối không lưu chữ của hộp thoại game.
- **Chế độ riêng tư.** Trang Thống kê và file CSV gọi tài khoản bằng `Privacy.label` ("TK n" khi bật riêng tư). File
  thống kê lưu theo id tài khoản, không có tên đăng nhập hay tên nhân vật.
- **Không làm chậm game và EDT.** Ghi trên `manager-core` (đã có, nhịp 1 s), file trên `manager-io`, đọc và cộng dồn trên
  luồng riêng `manager-stats`. EDT chỉ vẽ dữ liệu đã cộng.

## 2. Mô hình dữ liệu

### 2.1. Một dòng (`stats/StatRow`)

Khoá của dòng: **(thời điểm bắt đầu, map, khu, tính năng, biến thể)**. Thời điểm là đầu phút (file phút), đầu giờ (file
gộp giờ) hoặc đầu ngày (khi vẽ). Tính năng là bộ máy đang báo: `event` (Săn sự kiện, khi `event.state` khác `off`),
`farm` (Tàn sát, khi có `farm.state`), `boss` (`mod.akb` hoặc `mod.bosshunt` bật), còn lại `idle`. Biến thể là
`bench.combat.variant` ("-" khi không có). Một phút đổi map hay khu thì có hai dòng.

Giá trị **chỉ là tổng**. Tỉ lệ (TN/giờ, đòn trúng/phút) luôn tính lúc đọc: tổng TN chia tổng thời gian trong game, không
bao giờ là trung bình của các tỉ lệ từng phút.

| Cột | Nghĩa | Nguồn trong snapshot | Loại |
|---|---|---|---|
| `ms` | thời gian trong game (ms) | đồng hồ manager, giữa hai mẫu | thời gian |
| `tn` | tiềm năng tăng | `me.tn` | mức, chỉ cộng phần tăng |
| `sm` | sức mạnh tăng | `bench.power` | mức, chỉ cộng phần tăng |
| `goldIn`, `goldOut` | vàng tăng, giảm | `me.gold` | mức, tách tăng / giảm |
| `gemIn`, `gemOut` | ngọc tăng, giảm | `me.gem` | mức, tách tăng / giảm |
| `landed` | đòn trúng của Tàn sát | `farm.landed` | bộ đếm |
| `atk` | gói đánh quái đã gửi | `bench.pkt.54` | bộ đếm |
| `wasted` | đòn không ra kinh nghiệm | `farm.wasted` | bộ đếm |
| `wLow`, `wCont` | trong đó: quái sắp chết, bị tranh (hai tập con **chồng nhau** của `wasted`) | `farm.wastedLow`, `farm.wastedContested` | bộ đếm |
| `kills`, `lastHits` | quái hạ, đòn cuối của mình | `farm.kills`, `farm.lastHits` | bộ đếm |
| `deaths` | chết | `bench.deaths` | bộ đếm |
| `zoneCh` | đổi khu | `bench.zoneChanges` | bộ đếm |
| `pullBacks` | bị server kéo về | `farm.resets` (RESET_POINT) | bộ đếm |
| `hops` | lần đổi khu của ZoneHop | `farm.hops` | bộ đếm |
| `picks` | nhặt được server xác nhận | `bench.pick.got` | bộ đếm |
| `beans` | đậu đã ăn | `spend.bean` (không phải `bench.beans`, là số trong túi) | bộ đếm |
| `tRespawn` … `tRecover` | ngân sách thời gian: chờ quái hồi, di chuyển, đánh, chờ hồi chiêu, nhặt, đổi khu, khác, hồi máu | `farm.t.*` + `event.t.*` (TimeBudget); `PREEMPTED` và `STALL` gộp vào `tOther` vì bảng màu chỉ có 8 ô | bộ đếm (ms) |
| `bFound`, `evLast`, `evDrops`, `evKills` | Săn sự kiện: boss thấy, đòn cuối, rơi đồ, quái sự kiện hạ | `event.found`, `event.lastHits`, `event.drops`, tổng của `event.kills` | bộ đếm |
| `bKilled`, `bOwn` | boss hạ, đòn cuối của mình | danh sách `kills` (`store/BossKills.newKills`) | sự kiện |
| `disc`, `logins` | mất kết nối, vào game (cả vào lại) | chuyển trạng thái phiên trong `SlotController` | sự kiện |
| `playerMs`, `mobMs`, `fpsMs` | người chơi, quái sống, FPS nhân thời gian | `bench.players`, phần trước "/" của `bench.mobs`, `bench.fps` | đo, cộng theo thời gian |

Không có trong snapshot nên **không ghi**: `DEAD_BEFORE` / `STOLEN` của từng gói (chỉ có trong `ctrace`; `wLow` /
`wCont` là phần gần nhất), số lần dùng item (BuffScheduler chỉ báo trạng thái), vàng tiêu cho từng việc. Không thêm code
hook cho các số này: bảng đã đủ để so biến thể và map; khi cần thì thêm khoá vào `Bench` rồi thêm cột (đọc theo tên cột
nên file cũ vẫn đọc được).

### 2.2. Sự kiện (`stats/StatEvent`)

Một dòng mỗi lần: `L` vào game, `R` vào lại sau khi rớt, `O` thoát, `D` mất kết nối, `X` chết, `B` boss hạ (tên boss,
`n` = 1 đòn cuối của mình, 0 người khác, -1 không rõ), `P` nhặt (id mẫu item, `n` = số lượng, map). Phiên chơi là đoạn từ
`L`/`R` tới `O`/`D` của cùng tài khoản.

## 3. Thuật toán ghi (`stats/StatsRecorder`)

Gọi từ `SlotController` trên `manager-core`:

- **Lấy mẫu một lần mỗi giây**, trong nhánh hẹn giờ 1 s của `afterIngest`, cho mỗi tài khoản đang `IN_GAME` có snapshot
  trong game và còn kết nối. Không lấy theo mỗi lần hook đẩy snapshot (dày khi đánh, thưa khi đứng yên: trung bình người
  chơi, quái sống sẽ lệch). Bộ đếm là luỹ kế nên lấy mẫu thưa hơn không mất gì.
- **Bộ đếm** (cột "bộ đếm"): phần tăng giữa hai mẫu. Ba luật:
  1. Mẫu đầu tiên của một tài khoản (sau khi manager mở, sau khi bật setting, sau khi thoát rồi vào lại) **chỉ đặt mốc**,
     không cộng: nếu không thì toàn bộ lịch sử của lần chạy trước dồn vào một phút.
  2. Bộ đếm **giảm** nghĩa là bắt đầu lại (bộ máy bật lại, tải game mới): phần tăng là giá trị mới (đếm từ 0).
  3. Khoá **biến mất** (bộ máy tắt nên không báo nữa): mốc thành 0, lần sau xuất hiện thì đếm từ 0.
  `bench.sec` lùi lại nghĩa là một lần tải game mới: mọi mốc bộ đếm về 0, mốc mức (TN, sức mạnh, vàng, ngọc) đặt lại.
- **Mức** (`me.tn`, `bench.power`): chỉ cộng phần tăng. Tiêu tiềm năng để tăng chỉ số làm `me.tn` giảm; đó không phải lần
  đặt lại, nên không áp luật 2. Vàng và ngọc ghi riêng phần tăng và phần giảm (mod không tự tiêu, nhưng người chơi có).
- **Đo** (người chơi, quái sống, FPS): giá trị nhân khoảng thời gian, chia lại khi đọc ra trung bình theo thời gian.
- **Khoảng trống đồng hồ**: khoảng giữa hai mẫu dài hơn 120 s (máy ngủ, manager treo) hay âm (đổi giờ hệ thống) thì
  không cộng thời gian và đo; bộ đếm vẫn cộng phần tăng (luỹ kế nên vẫn đúng).
- **Phút kết thúc** khi mẫu sau thuộc phút khác, khi hẹn giờ 1 s thấy phút đã qua (tài khoản đứng không có mẫu), khi
  mất kết nối, khi thoát, khi tắt setting (phút đang mở bị bỏ), khi đóng cửa sổ (`SlotController.flushStats` trước
  `StoreWriter.flush`). Dòng toàn số 0 không ghi.
- Boss hạ và nhặt lấy đúng danh sách mà `recordKills` / `recordPicks` đã tách, trước cổng "Ghi lịch sử nhặt" (không gọi
  `newKills` lần thứ hai vì hàm đó sửa `killSeq`).
- **Nhiều tài khoản**: mỗi tài khoản một trạng thái riêng, một thư mục riêng. Truy vấn cộng các tài khoản lúc đọc.

Chi phí: một mẫu là vài chục lần `Long.parseLong` trên bảng có sẵn của `SlotInfo`, không cấp phát theo khoá trừ một dòng
mỗi phút. Không có I/O trên `manager-core`.

## 4. Lưu trữ (`stats/StatsStore`)

Thư mục `accounts/<id>/stats/`, văn bản UTF-8, cột cách bằng tab. Dòng 1 `# nro-stats <loại> v1`, dòng 2 là tên cột;
người đọc lấy cột theo tên (cột lạ bỏ qua, cột thiếu là 0), nên thêm cột không làm hỏng file cũ.

| File | Nội dung | Giữ |
|---|---|---|
| `min-YYYY-MM-DD.tsv` | dòng phút | N ngày (Cài đặt, mặc định 30, 3–365) |
| `ev-YYYY-MM-DD.tsv` | sự kiện | N ngày |
| `hour-YYYY-MM.tsv` | dòng gộp theo (giờ, map, khu, tính năng, biến thể) của mọi ngày đã đóng | mãi (khoảng 2–3 MB/năm cho một tài khoản treo cả ngày, nhiều hơn khi đổi khu nhiều) |
| `drop-YYYY-MM.tsv` | nhặt theo (ngày, item, map): số lần, tổng số lượng | mãi |
| `rolled.txt` | các ngày đã gộp | mãi |

- Ghi nối đuôi bằng `StoreWriter.execute` (giữ thứ tự trên `manager-io`; không dùng `submit` vì `submit` chỉ giữ bản ghi
  cuối của mỗi khoá).
- **Gộp giờ, không gộp ngày**: giữ được bản đồ nhiệt giờ × thứ và bảng theo map cho cả những ngày đã quá N ngày.
- **Bảo trì** (`maintain`, trên `manager-io`): lúc mở, khi đổi setting và mỗi khi sang ngày mới. Mọi ngày trước hôm nay
  có file phút hay sự kiện mà chưa có trong `rolled.txt` thì gộp; **gộp lại một ngày là thay** các dòng của ngày đó trong
  file tháng (không bao giờ cộng hai lần). File phút và sự kiện quá N ngày chỉ bị xoá **sau khi** ngày đó đã gộp
  (`StatsStoreTest` khoá thứ tự này). File tháng ghi vào file tạm rồi đổi tên nguyên tử.
- **Dòng dở**: người đọc bỏ đoạn cuối chưa có xuống dòng (đang ghi, hoặc ghi dở khi sập); lần ghi sau bắt đầu ở dòng mới.
- Sao lưu: thống kê là lịch sử của máy này (hàng MB mỗi tháng mỗi tài khoản), nên "Xuất cấu hình" **không** đưa
  `accounts/<id>/stats/` vào file xuất, và "Nhập cấu hình" thay mọi file của `accounts/` **trừ** các thư mục `stats/`
  (`Backup.stats`, `BackupTest`). Muốn chuyển thống kê sang máy khác thì chép thư mục đó bằng tay.

## 5. Trang Thống kê (`ui/stats/StatsPanel`)

Mục mới trên thanh trái, giữa Nhật ký và Cài đặt: **Thống kê** (⌘/Ctrl+5; Cài đặt thành ⌘/Ctrl+6).

### 5.1. Bố cục

```
┌ Thống kê ───────────────────────────────────────────────────────────────────────────────┐
│ [Mọi tài khoản ▾] [Hôm nay|7 ngày|30 ngày|Tháng này|Tuỳ chọn] [Mọi tính năng ▾] ⟳ [Xuất CSV…] │
│ ⚠ Chưa bật ghi thống kê … [Bật trong Cài đặt]           (chỉ khi setting tắt)              │
│ 29/10 – 04/11 · 3 tài khoản · 53 g 32 ph trong game                                        │
├─────────────────────────────────────────────────────────────────────────────────────────┤
│ [TN/giờ ▲] [Tổng TN] [Đòn trúng/ph] [Gói trúng %] [Quái hạ] [Boss hạ] [Chết] [Mất KN] [Giờ] │
│ ┌ TN mỗi giờ chơi (đường) ──────┐ ┌ Đòn đánh mỗi phút (cột chồng) ─┐   2 cột ≥ 1000 px,       │
│ ┌ Thời gian theo việc (% / ngày)┐ ┌ Boss hạ mỗi ngày (cột chồng) ──┐   1 cột khi hẹp          │
│ ┌ Chết, mất kết nối, đăng nhập ─┐ ┌ TN/giờ theo giờ × thứ (nhiệt) ─┐                          │
│ [Theo map và khu | Theo biến thể đánh | Vật phẩm nhặt]  bảng sắp xếp được                    │
└─────────────────────────────────────────────────────────────────────────────────────────┘
```

- Bộ lọc là một hàng trên mọi thứ nó áp (quy tắc của skill `dataviz`). Tài khoản: mọi tài khoản, từng nhóm mod, từng tài
  khoản. Lựa chọn khoảng và tài khoản được nhớ trong `ui.properties`.
- Ô số (stat tile): nhãn, giá trị (22 px, đậm), thay đổi so với **cùng số ngày ngay trước** (một ngày: so với hôm qua),
  có mũi tên ▲/▼, dấu và chữ, không chỉ màu. Màu là hướng × có tốt không (Chết, Mất kết nối: giảm là tốt). Khoảng trước
  không có số liệu thì ghi "mới"; khoảng đang xem chưa chơi thì "Chưa chơi trong khoảng này".
- Mỗi biểu đồ nằm trong một thẻ có dòng chữ phụ nói cách tính, và nút **Bảng** chuyển sang bảng số của chính biểu đồ đó
  (bảng sinh đôi: không giá trị nào chỉ đọc được bằng rê chuột).
- Trạng thái trống: "Chưa có số liệu: bật Ghi thống kê chơi rồi vào game", không vẽ chú thích khi không có số liệu.

### 5.2. Chọn dạng và màu (skill `dataviz`)

| Câu hỏi | Dạng | Màu |
|---|---|---|
| TN/giờ đổi thế nào theo thời gian | đường 2 px, nền 10 %, nhãn giá trị cuối; chỗ không chơi để trống | 1 màu (ô 1) |
| Đòn trúng / đòn phí mỗi phút | cột chồng; "trong đó quái sắp chết / bị tranh" và gói đánh/phút trong hộp rê chuột (hai tập con chồng nhau nên không xếp chồng) | ô 1, 2 |
| Thời gian đi đâu mỗi ngày | cột chồng 100 %, 8 phần | ô 1–8 (tối đa của bảng màu) |
| Boss mỗi ngày | cột chồng: đòn cuối của mình / người khác hoặc không rõ; boss sự kiện thấy và quái sự kiện hạ trong hộp | ô 1, 2 |
| Chết / mất kết nối / đăng nhập | dải thời gian, mỗi loại một làn **và một hình** (chéo, tam giác, chấm) | ô 8, 2, 1 |
| Giờ nào trong tuần tốt nhất | bản đồ nhiệt 7 × 24, **một sắc xanh**, có thang số; ô viền = không chơi | dải xanh tuần tự |

- Bảng màu phân loại theo thứ tự cố định của skill (xanh, cam, ngọc, vàng, hồng, lục, tím, đỏ), màu đi theo chuỗi
  không theo hạng. Đã chạy `validate_palette.js` với nền thật của manager: sáng `#FFFFFF` (cặp kề tệ nhất CVD ΔE 9,1,
  thường 19,6), tối `#1E293B` (8,4 / 19,3), đạt. Ba ô sáng dưới 3:1 trên nền trắng (cảnh báo của validator) nên mọi biểu
  đồ có bảng sinh đôi và chú thích (luật "relief").
- Dải nhiệt: sáng → đậm là nhiều hơn trên nền sáng; trên nền tối đảo lại (xa nền hơn là nhiều hơn), bỏ các bậc quá tối
  sẽ chìm vào nền.
- Màu trạng thái (`Theme.ok`, `err`…) không bao giờ là màu chuỗi; chỉ dùng cho mũi tên tốt / xấu của ô số.
- Dấu: cột ≤ 24 px, góc trên tròn 4 px, đáy vuông; khe 2 px màu nền giữa các đoạn; lưới đường mảnh liền; một trục y từ 0
  với vạch tròn (1, 2, 5 × 10^k); chữ luôn mang màu chữ, không mang màu chuỗi.
- Tương tác: rê chuột hoặc phím mũi tên (biểu đồ nhận focus, có viền focus) hiện hộp số chính xác; Esc tắt. Tên truy cập
  của biểu đồ là tiêu đề, mô tả là giá trị đang chọn.

### 5.3. Hiệu năng

- Độ phân giải theo khoảng, không theo bề rộng: **10 phút** khi xem một ngày còn dữ liệu phút, **giờ** tới 7 ngày,
  **ngày** từ 8 ngày (`StatsQuery.resolution`). Một biểu đồ có tối đa vài trăm cột; đổi cỡ cửa sổ không đọc lại.
- Khi cột nhiều hơn chỗ (ít nhất 3 px mỗi điểm đường, 4 px mỗi cột), `stats/Downsample` gộp các cột kề bằng trung bình
  có trọng số thời gian trong game (bằng tổng / tổng thời gian), chỗ không chơi vẫn là chỗ trống. Hộp rê chuột ghi "(gộp)".
- Đọc file và cộng dồn trên `manager-stats`; câu trả lời của một bộ lọc cũ bị bỏ (đếm thế hệ). Trang tự đọc lại mỗi
  60 s khi đang hiện, không đọc khi ẩn.
- Bảng: mô hình giữ số (bộ sắp xếp so số), định dạng lúc vẽ; cột rộng tối thiểu bằng tiêu đề, cửa sổ hẹp thì chỉ bảng
  cuộn ngang, trang không cuộn ngang.

### 5.4. Bảng

- **Theo map và khu**: giờ chơi, TN/giờ, đòn trúng/phút, gói trúng (trúng / gói đánh), TN mỗi đòn trúng, TN mỗi
  quái-sống-phút (như `ctrace.py`), quái hạ/giờ, tỉ lệ đòn cuối, người chơi và quái sống trung bình, chết, đổi khu/giờ.
- **Theo biến thể đánh**: so A/B cùng các số trên cộng đòn phí và FPS trung bình.
- **Vật phẩm nhặt**: item, số lần, tổng số lượng, map nhặt nhiều nhất.

### 5.5. Xuất CSV

"Xuất CSV…" ghi các dòng của bộ lọc (theo giờ; theo phút khi xem một ngày còn dữ liệu phút), một dòng mỗi tài khoản ×
thời điểm × nhãn: `time,account,map_id,map,zone,feature,variant` rồi mọi cột của 2.1. Tài khoản theo `Privacy.label`.
Chạy trên `manager-stats`, báo bằng toast.

## 6. Kiểm

- `stats/StatsRecorderTest`: tắt thì không ghi; mẫu đầu chỉ là mốc; bộ đếm giảm và khoá biến mất đếm từ 0; tải game mới;
  tiêu TN không phải đặt lại; khoảng trống không cộng thời gian; một phút tách theo khu; sự kiện đúng thứ tự, không có tên
  người chơi; tắt giữa chừng bỏ phút đang mở.
- `stats/StatsStoreTest`: ghi / đọc lại, bỏ dòng dở, đọc theo tên cột; gộp giờ đúng và gộp hai lần không đổi; xoá chỉ sau
  khi gộp; truy vấn (độ phân giải, TN/giờ là tổng chia tổng, kỳ trước, nhiệt, bảng); CSV (nhãn riêng tư, trích dẫn);
  `Downsample` (trọng số, chỗ trống).
- `store/ManagerStoreTest`: setting mặc định tắt, 30 ngày, lưu và đọc lại.
- `ui/stats/StatsPanelShotTest`: dữ liệu giả `perf.StatsFixture` (3 tài khoản "TK n", 35 ngày, thư mục tạm) vẽ ở 960 và
  1 600 px, sáng và tối, Hôm nay / 7 ngày / 30 ngày, có và không có băng "chưa bật"; kiểm không thẻ nào vượt mép phải.
  `NRO_STATS_SHOTS=<thư mục>` ghi ảnh ra để xem.
- `perf.PerfShots` thêm cảnh `stats`; bộ đo offline (`tools/perf/run.sh`) bật setting trong home tạm và, khi chụp ảnh,
  nạp 35 ngày giả.

## 7. Giới hạn đã biết

- Phút đang mở mất khi manager bị giết (không qua đóng cửa sổ): tối đa một phút mỗi tài khoản.
- So "Hôm nay" với cả ngày hôm qua: tổng (TN, quái hạ) của một ngày chưa hết luôn thấp hơn; các tỉ lệ (TN/giờ, đòn
  trúng/phút) thì so được.
- Đòn trúng, đòn phí chỉ có của Tàn sát; Săn sự kiện chỉ có boss thấy, đòn cuối, quái sự kiện, rơi đồ và ngân sách thời
  gian.
- Sự kiện (từng lần chết, mất kết nối) chỉ còn N ngày; quá N ngày chỉ còn số đếm trong dòng gộp (thanh trạng thái của
  trang ghi số ngày như vậy).
- Bộ đo offline (`tools/perf/run.sh`) bật ghi thống kê từ commit `2b9901d`: số M8 / M10 đo sau đó gồm cả bộ ghi
  (mỗi mẫu cấp phát một dòng thử và vài chục chuỗi con; chưa đo riêng).
- Chưa đo trong game thật (cần phiên của người dùng): số liệu thật của `bench.*`, `farm.*` qua một ngày chơi, và chi phí
  CPU của bộ ghi với 10 slot.
