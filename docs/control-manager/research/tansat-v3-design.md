# Tàn sát v3: thiết kế để review (chưa implement)

Ngày: 2026-10-24. Trạng thái: **đề xuất, chờ review**. Nền: Tàn sát v2 (`FarmEngine`, `FarmPlanner`, `ZoneHop`),
số đo ở [`farm-strategy.md`](farm-strategy.md) mục 10–13, trace lượt 61–71 (Vũ trụ 15, Đảo Balê).

Mục tiêu người dùng đặt: tỉ lệ **lần quái hồi sinh mà mình đánh trúng ít nhất 1 đòn có exp**:

- khu đông người ≥ 80 %;
- khu ít người ≥ 95 %.

## 1. Tóm tắt

| Khu | Hiện tại (tg 100) | Trần lý thuyết với độ trễ hiện tại | v3 dự kiến | Đạt mục tiêu? |
|---|---|---|---|---|
| Ít người (lượt 71) | 68 % | 95–98 % | **tối đa ≈ 95 %** | chỉ khi có đủ 3 điều kiện ở dưới |
| Đông người (lượt 67–70) | 18–43 % | 48–54 % | **≈ 50 %** | **không**, giới hạn là độ trễ mạng |
| Đông người + gửi đòn ngay (ngoài cơ chế, cần bạn duyệt) | — | 63–71 % | ≈ 65 % | không |

- Khu ít người: thiếu hụt hiện tại là do **lập lịch**. Ta đánh hết một con (3 đòn) rồi mới sang con khác, trong khi
  quái khác hồi sinh và bị người khác lấy. Đổi sang "mỗi quái mới chạm 1 đòn trước, xếp theo hạn chót" thì mô phỏng
  trên chính trace lượt 71 cho 95 %. Đây là **trần trên**, không phải số chắc chắn: mô phỏng không tính đòn bị server
  bỏ qua (lượt 71 có 9 đòn liền không tác dụng). Ba điều kiện để chạm được 95 %:
  1. **`farmtelegap` ≤ 400 ms** (ngoài cơ chế khi < 800). Chạm trước cần một lần dịch chuyển mỗi đòn, nên nhịp bắn là
     max(hồi chiêu, khoảng cách dịch chuyển). Lượt 71: 360 ms → 95 %, 400 → 94 %, 600 → 93 %, 800 → 88 %.
  2. **Đánh cả siêu quái** (`farmsuper` = 1). Ít nhất 7 % số lần hồi sinh ở lượt 71 là siêu quái; bỏ chúng thì trần còn
     khoảng 88 %.
  3. tg 100 (đã chọn).
- Khu đông người: một đòn chỉ tính khi tới server trước lúc quái chết. Từ lúc client thấy quái sống tới lúc đòn của
  mình tới server mất tối thiểu `ra đòn + RTT` ≈ 49 + 155 ms. Trong khu đông, 26–38 % số quái chết sớm hơn thế, nên
  không thuật toán nào trong client vượt được khoảng 54 %. Muốn 80 % thì tổng đó phải ≤ khoảng 100 ms, tức RTT phải
  giảm (mạng, vị trí máy), điều client không làm được.
- Vì vậy v3 có thêm **chọn khu theo trần đo được**: chỉ ở khu mà trần ≥ mục tiêu, bỏ khu có người hạ quái quá nhanh.

## 2. Cơ chế game (đã kiểm từ mã client và trace)

### 2.1 Vòng đời quái

- Quái là một chỉ số trong `GameScr.vMob`, đúng một lần tải map/khu (`Controller.loadInfoMap`). Đổi khu thì chỉ số đổi
  nghĩa.
- Tin quái hồi sinh duy nhất: `NPC_LIVE` (-13), có `idx, sys, levelBoss, hp`. Quái xuất hiện ở `xFirst/yFirst` với
  HP đầy. **Không có hẹn giờ hồi sinh, không có tín hiệu báo trước.**
- `NPC_DIE` (-12) có sát thương cuối và đồ rơi kèm `playerId` (chủ đồ = người kết liễu). **Không có id người giết.**
- `MOB_HP` (-9): HP còn và sát thương, **không có id người đánh**. Đòn của mình chỉ nhận ra qua `PLAYER_UP_EXP` (-3)
  tới ngay sau (không có id quái), như `FarmEngine.observe` đang làm.
- `PLAYER_ATTACK_NPC` (54) phát cho mọi người: `charId, skill`, rồi tới 10 chỉ số quái. Đây là tín hiệu "ai đang đánh
  con nào", v2 chưa dùng.
- Quái di chuyển chỉ ở client (`xFirst ± rangeMove`). Server không gửi vị trí quái, nên luôn ngắm theo `xFirst/yFirst`.
- Siêu quái: `levelBoss > 0` (`NPC_LIVE` hoặc `NPC_BOSS` -75). v2 bỏ qua khi `farmsuper` = 0; lượt 71 có 254 lần bỏ.
- Hồi sinh: khoảng hồi sinh của từng quái dao động, IQR 430–1 070 ms, không có nhịp server (mục 12). Không đoán trước
  đủ chính xác để bắn trước lúc quái sống.

### 2.2 Đòn đánh

- Client gốc gửi `PLAYER_ATTACK_NPC` (54) với **một** quái: các byte chỉ số quái nối nhau, không có byte đếm, rồi
  `cdir`. Đòn diện rộng do server tính. Nhét nhiều quái vào một gói là **gói tự chế**, nằm ngoài giới hạn đã đặt, nên
  không dùng.
- Đường gốc: `doFire` → `setSkillPaint` → animation → gói được gửi ở khung cuối. Ở tg 100, ra đòn → gói đo được 49 ms
  (tg 90: 140–175 ms; tg 60: khoảng 600 ms).
- Hồi chiêu: Đấm Liên hoàn (17) bắn mỗi 350–370 ms (trung vị 367 ms, lượt 71).
- Đổi skill thì gửi gói chọn skill và tắt auto-fire, mất thêm một nhịp.
- `AutoAttack` của mod (có sẵn) gọi thẳng `sendPlayerAttack`, bỏ qua animation. Đây là "gửi đòn ngay", nằm trong danh
  sách "Không làm" (ngoài cơ chế).

### 2.3 Di chuyển và kiểm tra của server

- `teleportTo` gửi 3 gói `PLAYER_MOVE` (-7). Cứ 100 gói move, client gửi `CHECK_MOVE` (-78) kèm số giây. Đây gần như
  chắc là kiểm tra tốc độ ở server. Dịch chuyển dày (`farmtelegap` 200 ms) làm số giây này rất nhỏ.
- `RESET_POINT` (46) là server kéo nhân vật về chỗ cũ: dấu hiệu server kiểm khoảng cách. v3 phải đếm gói này.
- Server không xác nhận hay từ chối đòn. Chỉ có `MOB_HP` và `PLAYER_UP_EXP`.

### 2.4 Độ trễ (tg 100, lượt 70)

| Đoạn | Trung vị |
|---|---|
| quái sống (client thấy) → quyết định ra đòn | 4 ms |
| ra đòn → gói gửi đi | 49 ms |
| gửi → exp về (RTT) | 155 ms |
| người khác đánh trúng đầu tiên, tính từ lúc client thấy quái sống | 117 ms |
| quái sống được (khu đông) | 214 ms |

Đòn của mình tới server lúc `t_thấy_sống + phản ứng + ra đòn + RTT/2`. Server thấy quái chết lúc
`t_thấy_chết − RTT/2`. Thắng khi `thời gian sống > phản ứng + ra đòn + RTT` ≈ 208 ms.

## 3. Trần lý thuyết theo độ trễ (mô phỏng trên trace)

`simtag.py`: lấy thời điểm sống/chết thật của mọi lần hồi sinh, cho bot bắn mỗi 360 ms, một đòn thắng nếu gửi đi trước
lúc chết ít nhất `lead` ms. Kiểm chứng: chính sách "đánh hết 3 đòn" của v2 cho 45 % (lượt 70) và 65 % (lượt 71), khớp
số thật 42 % và 68 %.

| `lead` (ms) | Lượt 67 | Lượt 69 | Lượt 70 | Lượt 71 (ít người) |
|---|---|---|---|---|
| 205 (hiện tại, tg 100) | 48 % | 54 % | 52 % | 95 % |
| 160 (gửi ngay, bỏ animation) | 63 % | 64 % | 71 % | 95 % |
| 120 | 69 % | 67 % | 77 % | 98 % |
| 80 | 90 % | 91 % | 96 % | 98 % |

Nhịp bắn (`H`) ở bảng trên là 360 ms. Lượt 71 với `lead` 205 theo `H`: 360 → 95 %, 400 → 94 %, 600 → 93 %,
800 → 88 %.

Trong khu đông, chính sách lập lịch (EDF lý tưởng, chạm cũ nhất, chạm mới nhất) cho kết quả gần như nhau. Chỉ `lead`
thay đổi được kết quả.

## 4. Kiến trúc v3

```
 mạng (luồng đọc)          luồng game (mỗi khung)
 ─────────────────         ──────────────────────────────────────────────
 NPC_LIVE / DIE / MOB_HP ─► EventLog ─► MobBook ─► Estimators ─► Scheduler ─► Executor ─► (gói gốc)
 PLAYER_ATTACK_NPC        (dấu giờ     (mỗi quái:  (RTT, ra đòn,  (chạm trước,   (stock fire
 PLAYER_UP_EXP             lúc nhận)    spawn,      hồi chiêu,     EDF, đứng      hoặc gửi
 RESET_POINT                            đã chạm,    đối thủ,       chờ, khu)      ngay*)
                                        đối thủ)    trần khu)
                                                        │
                                                        └─► ZoneSelector (trần khu, số người)
 * chỉ khi bạn duyệt
```

### 4.1 EventLog (mới)

- Hook các handler `NPC_LIVE`, `NPC_DIE`, `MOB_HP`, `PLAYER_ATTACK_NPC`, `PLAYER_UP_EXP`, `RESET_POINT` trong
  `Controller`. Ghi dấu giờ **lúc nhận ở luồng mạng**, không đợi khung game (v2 so HP mỗi khung nên trễ tới 1 khung).
- Hàng đợi không khoá: luồng game đọc. Không gửi gì từ luồng mạng (trừ tuỳ chọn ở 4.6).

### 4.2 MobBook (thay `Track`)

Mỗi quái (theo map, khu, idx):

- vị trí spawn, mẫu, siêu quái;
- lần sống hiện tại: lúc sống, các đòn của người khác (thời điểm, sát thương, `charId` từ `PLAYER_ATTACK_NPC`), mình đã
  chạm chưa, đòn của mình đang bay;
- lịch sử hồi sinh (khoảng chết → sống).

Bỏ luật "8 đòn không giảm HP → khoá 30 s". Thay bằng: đòn bay mà không có exp và không có `MOB_HP` trong 2×RTT thì
tính là hụt. Khoá chỉ khi hụt liên tiếp **lúc quái vẫn sống** (sửa ở lượt 71 là bước đầu).

### 4.3 Estimators

| Ước lượng | Cách đo | Dùng cho |
|---|---|---|
| RTT, ra đòn → gói, hồi chiêu | trung vị trượt (đã có) | `lead`, nhịp bắn |
| Đối thủ trong khu | phân bố "sống → đòn đầu của người khác" và "sống → chết", 60 lần hồi sinh gần nhất | hạn chót, trần khu |
| Hạn chót của một quái | `t_sống + q20(thời gian sống)`; nếu đã có đòn người khác: thêm số đòn còn lại × nhịp của `charId` đó | xếp lịch |
| Trần khu | tỉ lệ lần hồi sinh sống lâu hơn `lead` | chọn khu |
| Hồi sinh | trung vị khoảng chết → sống của từng quái | đứng chờ |

Trần khu đo được **khi không đánh**: chỉ cần thấy quái sống và chết. Đứng một khu khoảng 30 giây (khoảng 30 lần hồi
sinh) là đủ, không cần thua mới biết.

### 4.4 Scheduler (thay `FarmPlanner.chooseTarget`)

Mỗi lượt có thể bắn (hết hồi chiêu và hết khoảng cách dịch chuyển):

1. Ứng viên = quái đang sống, hợp lệ, **chưa chạm**, `hạn_chót − bây_giờ > lead`.
2. Có ứng viên thì chọn con có hạn chót sớm nhất (EDF). Hoà thì chọn con gần chỗ đứng (đỡ dịch chuyển).
3. Không có ứng viên: đánh con đã chạm còn sống (lấy thêm exp), ưu tiên con người khác không đánh.
4. Không có quái sống: đứng chờ (4.5).

Thay đổi so với v2:

- mặc định chạm trước (`farmtag` thành chính sách chính, không phải tuỳ chọn);
- `farmsurvive` thành hạn chót;
- `farmcontest` (bỏ quái bị tranh) không còn cần.

Lượt bắn đã chọn thì không đổi giữa chừng. Đổi mục tiêu chỉ ở ranh giới đòn, nên không mất gói.

### 4.5 Đứng chờ (thay `farmprepos`)

- Chọn **điểm đứng** chứ không phải quái: điểm có nhiều quái sắp hồi sinh trong tầm skill (`dx`, `dy`) nhất, có trọng
  số theo xác suất hồi sinh trong 1 s tới.
- Vì hồi sinh dao động 0,4–1 s, đứng ở điểm phủ được nhiều spawn tốt hơn dịch chuyển theo dự đoán của một con.
- Đứng sẵn trong tầm thì đòn đầu không cần dịch chuyển, nên phản ứng giữ ở 4 ms.

### 4.6 Executor

- **Mặc định (trong cơ chế):** đường gốc như v2: chọn skill → focus → `doDoubleClickToObj`. Dịch chuyển dùng
  `teleportTo` gốc, khoảng cách tối thiểu theo `farmtelegap`.
- **Tuỳ chọn "gửi đòn ngay" (ngoài cơ chế, cần duyệt):** gọi `sendPlayerAttack` với một quái như `AutoAttack`, giữ hồi
  chiêu và KI như client gốc. `lead` giảm khoảng 49 ms, trần khu đông tăng khoảng 10–20 điểm. Gói vẫn là gói gốc, chỉ
  khác thời điểm (không chờ animation). Không gửi từ luồng mạng.
- Đếm `RESET_POINT` và số gói move mỗi giây. Có `RESET_POINT` thì tăng `farmtelegap` lên lại 800 ms.

### 4.7 ZoneSelector (thay `ZoneHop` theo exp)

- Đo trần khu (4.3) trong 30 s. Ở lại nếu trần ≥ mục tiêu (mặc định 95 % ở khu ≤ N người, 80 % ở khu khác).
- Không thì thử khu ít người chưa đo. Nhớ trần từng khu trong 10 phút.
- Mỗi lần đổi khu cách ≥ 10 s, một gói, như người chơi (giữ `ZoneKeeper`).
- Rời ngay khi có boss.

## 5. Chỉ số và benchmark

Ghi mỗi giây vào trace và bench:

- tỉ lệ chạm (đúng định nghĩa mục tiêu), tỉ lệ thắng theo hạn chót;
- trần khu đo được, `lead`;
- tiềm năng/phút;
- số gói move/giây, `RESET_POINT`.

Benchmark xen kẽ v2/v3 cùng khu, 3 cặp × 2 phút như lượt 69–70. Thêm một chế độ chạy lại offline: `simtag.py`
chuyển thành test Java, dùng trace thật làm dữ liệu cho `Scheduler`.

## 6. Rủi ro

- Dịch chuyển dày: mỗi lần chạm một quái mới cần một lần dịch chuyển. Ở khu ít người khoảng 1 lần/s (3 gói move/lần).
  Vòng TDLT gốc ở tg 60 khoảng 1,25 lần/s, nên tương đương.
- tg 100 và "gửi đòn ngay" nằm ngoài cơ chế. Server có thể đo nhịp đòn (mod có `AutoAttack.getSkillDelay` dùng
  `max(406, coolDown × 1,2)`, có thể là dấu hiệu). v3 không bắn nhanh hơn hồi chiêu.
- Mục tiêu 80 % ở khu đông không đạt được trong client. Nếu muốn 80 % thì chỉ có cách đứng ở khu có trần ≥ 80 %
  (ZoneSelector).

## 7. Thứ tự làm (sau khi duyệt)

1. EventLog + MobBook + trace mới. Kiểm: trace khớp v2.
2. Scheduler chạm trước + hạn chót. Kiểm: chạy lại trace lượt 70–71 cho ≥ 94 % ở lượt 71.
3. Đứng chờ theo điểm phủ. Kiểm: phản ứng trung vị < 20 ms với quái hồi sinh trong tầm.
4. ZoneSelector theo trần. Kiểm: một lượt `farmhop`, khu được chọn có trần đo ≥ mục tiêu.
5. Benchmark v2/v3 xen kẽ ở khu ít người và khu đông.
6. (Nếu duyệt) "gửi đòn ngay", benchmark riêng.

## 8. Cần bạn quyết

1. Chấp nhận mục tiêu khu đông ≈ 50 % (trong cơ chế), hay cho phép "gửi đòn ngay" (≈ 65 %, ngoài cơ chế)?
2. Mặc định chạm trước: hy sinh "đánh hết" để lấy tỉ lệ chạm.
   - Giả thuyết, chưa đo: exp mỗi đòn gần như bằng nhau nên tiềm năng/phút không giảm. Exp mỗi đòn trong trace dao
     động 23–44 k; benchmark v2/v3 sẽ kiểm.
   - Ít lần kết liễu hơn, mà người kết liễu nhận đồ rơi, nên **capsule và đồ rơi sẽ giảm**.
   - So sánh trước đây: mục 7 và lượt 67–68 ở khu đông (chạm 29 % so với 28 %), không khác biệt.
3. ZoneSelector được phép đổi khu theo trần đo được (mặc định bật cùng `farmhop`)?
4. Siêu quái: tính vào mục tiêu không? Hiện `farmsuper` = 0 bỏ chúng, khiến trần khu ít người còn khoảng 88 %.
5. Cho phép `farmtelegap` 400 ms (ngoài cơ chế) để đạt 94–95 % ở khu ít người? Giữ 800 ms thì trần khoảng 88 %.
