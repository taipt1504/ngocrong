# Nâng cấp thuật toán chiến đấu cho server đông (Vũ trụ 15)

Ngày: 02/11/2026. Phạm vi: Tàn sát (`FarmEngine`, `FarmPlanner`, `ZoneHop`), CombatCore, `akb` (`BossAttack`,
`SkillKeeper`), Săn boss sự kiện (`EventHunter`). Tài liệu này ghi lại quyết định cho từng thuật toán, bằng chứng
kèm mức tin cậy, lợi ích dự kiến, rủi ro so với luật E (`FEATURES.md` mục 1.1), và kế hoạch A/B.

Nền tảng:

- Audit 10 thuật toán tại `9ee6208`. Bảng lỗi ở mục 12 của audit; dưới đây gọi là "lỗi audit N".
- Nghiên cứu server, gọi là SC. Tóm lại:
  - mỗi đòn một gói `-3`. Byte loại của nó chỉ chọn chỉ số tăng (0 sức mạnh, 1 tiềm năng, 2 cả hai:
    `Controller.java:5706-5726`, `case Cmd.PLAYER_UP_EXP`), không cho biết ai gây ra. Server chính thức gửi loại 2 cho
    đòn của mình (`bench-2026-11-02.md` lượt D1: 45 phút, 0 exp loại 0, 57,5 M tiềm năng đều loại 2). Đòn của mình là
    `-3` bất kỳ loại tới trong 100 ms (trước hay sau) lúc HP mục tiêu vừa đánh giảm. Ghi chú cũ "chỉ type 0 là của
    mình" lấy từ server lậu và sai (mục 0, dòng 8);
  - đòn vào quái đã chết bị bỏ im lặng;
  - mọi skill thường đánh một mục tiêu;
  - exp mỗi đòn = min(sát thương, HP còn), không có thưởng đòn cuối;
  - quái đầy máu không chết trong một đòn (sát thương bị cắt còn hp − 1);
  - hồi sinh tại chỗ cố định, sau khoảng 5–6 s;
  - đồ rơi thuộc đòn cuối.

**Nhãn bằng chứng:**

| Nhãn | Nghĩa |
|---|---|
| [ĐO] | Có số đo trên server chính thức |
| [NGUỒN] | Đọc mã client hoặc server lậu |
| [SUY LUẬN] | Suy ra, chưa đo |

Các luật bất biến, không variant nào được nới:

- không gói tự chế;
- một mục tiêu mỗi gói đánh (E1);
- không đánh mục tiêu đã chết (E2);
- sàn 500 ms và hồi chiêu + 30 ms (E3);
- không thăm dò dung sai server.

## 0. Bản đồ thay đổi

| # | Thay đổi | Loại | Commit |
|---|---|---|---|
| 1 | Đánh tới chết (kill through) | Sửa lỗi, mọi variant | `60d33dc` |
| 2 | Tàn sát nhảy theo E9: lùi khi bị kéo về, đáp xuống mặt đất | Sửa lỗi audit 1, 13 | `4eaaa0e` |
| 3 | Chỉ `-3` type 0 là đòn của mình (**sai**, sửa ở dòng 8); `syncAt` theo từng skill | Sửa lỗi audit 3 và lỗi observe | `d08262e` |
| 4 | `akb`: đứng ngoài khi có chuyến đi hoặc HomeHeal, bám boss, một skill, chạy mỗi khung | Sửa lỗi audit 2, 10, 11, 12 | `4127264` |
| 5 | Số đo khu chỉ tính quái hợp lệ; bucket đầu ở khu mới | Sửa lỗi audit 5, 8 | `2855a68` |
| 6 | Variant `kt`, `ks`, `st` | Chiến lược, A/B được | `0e06235` |
| 7 | Sàn 500 ms cho mọi gói đánh của client | Sửa lỗi audit 4 | `79a6a17` |
| 8 | Đòn của mình: `-3` bất kỳ loại trùng (≤ 100 ms, trước hay sau) lúc HP mục tiêu vừa đánh giảm; thay luật "type 0" của dòng 3 | Sửa lỗi dòng 3 | `685927a`, `61a889c` |
| 9 | Săn sự kiện: đòn cuối của mình trên Zombie thì nhặt đồ rồi mới rời khu | Sửa lỗi, mọi variant | `caec40c` |
| 10 | Variant `ks2`: không giữ đòn, chọn skill ở cửa sổ cuối, bỏ phụ thuộc paint | Chiến lược, A/B được | `a0c9190` |
| 11 | Variant `hf`: săn sự kiện chọn khu theo những gì đã thấy | Chiến lược, A/B được | `166800a` |

Lỗi audit 7 (nhặt đồ chặn quái vừa hồi sinh) và lỗi audit 9 (nhận tiêu điểm gốc) nằm trong commit 1.

## 1. Đánh tới chết (yêu cầu 1)

**Bằng chứng.**

- `CombatCore.alive` coi mọi quái có `hp == 1 && maxHp > 1` là đã chết [NGUỒN]. Điều kiện này được thêm để chặn gói
  `-9` tới muộn sau khi quái chết.
- SC mục 4: quái đầy máu bị một đòn lớn hơn HP thì còn đúng 1 HP [NGUỒN, server lậu, cả 4 bản].
- Ghép hai điều trên: sau đòn đầu, mod thấy quái "chết", tính một lần hạ, rồi bỏ đi khi quái còn 1 HP. Đây chính là
  hiện tượng người dùng thấy.

**Quyết định.**

- Quái chết tính từ `NPC_DIE` tới `NPC_LIVE`. Tín hiệu là `Mob.isDisable`: chỉ `startDie` bật cờ này, và chỉ
  `NPC_LIVE` (hoặc danh sách quái của map mới) tắt nó [NGUỒN, `Mob.java`, `Controller.java`].
  - Một gói `-9` tới muộn, hay hiệu ứng `setInjure`, có cho quái chết HP 1 thì quái vẫn là chết.
  - Quái sống với 1 HP thì vẫn sống, và đòn lấy nốt 1 HP đó được gửi.
- Gỡ mọi đường bỏ dở mục tiêu còn sống. Mục tiêu chỉ được bỏ khi quái chết, biến mất, không tới được (bị chặn, không
  có chỗ đứng, kẹt), hoặc bị kéo về 3 lần.

| Đường bỏ dở mục tiêu | Trước | Sau |
|---|---|---|
| Đổi khu theo bucket (`ZoneHop`) | Đi ngay, kể cả khi đang đánh dở | Chờ mục tiêu chết. Có boss trong khu thì vẫn đi ngay (ngoại lệ duy nhất, vì boss giết nhân vật đang farm) |
| Đang nhặt đồ | Nhặt dở chạy trước, tới 5 s | Có mục tiêu còn sống, hoặc có quái hồi sinh sau lúc bắt đầu nhặt, thì nhặt chờ (giữ nguyên món đang nhặt) |
| Tiêu điểm gốc `searchFocus` (lỗi audit 9) | Nhận bất cứ lúc nào | Chỉ nhận khi không còn mục tiêu sống |
| `akb` hoặc săn sự kiện lấy thân | Quên mục tiêu | Giữ mục tiêu; thân trả lại thì đánh nốt nếu quái còn sống |

**Lợi ích dự kiến.** Kills (đòn cuối của mình) mỗi phút tăng. Hết các lần "hạ" giả. `farm.kills` và `ZoneHop.died`
đếm đúng hơn.

**Rủi ro.**

- Nếu server chính thức gửi `-9` HP 1 cho quái đã chết mà không có `NPC_DIE` thì mod sẽ gửi một gói vào quái chết. Gói
  đó bị bỏ, không tốn hồi chiêu (SC mục 7). Chưa thấy trường hợp này.
- Tuân E2.

## 2. Chọn mục tiêu kế: variant `kt` (yêu cầu 2, lỗi audit 6)

**Bằng chứng.**

- Exp mỗi đòn = min(sát thương, HP còn) [NGUỒN]. Exp bão hoà khoảng 48 k mỗi đòn [ĐO, farm-strategy 19.1].
- Quái thấp máu trả ít, và dễ bị người khác kết liễu trước [ĐO, bench-dao-bale lượt 3: đòn phí khi quái < 30 % HP là
  55–77/phút].
- Đòn tới sau khi người khác đã hạ quái thì không được gì [NGUỒN + ĐO].
- Đồ rơi thuộc đòn cuối [NGUỒN].
- Có TDLT thì đường đi là một bước nhảy, chi phí không phụ thuộc khoảng cách (E10).
- Thước đo cũ `travel + killMs` thực chất chọn con ít đòn còn lại nhất (lỗi audit 6) [NGUỒN].

**Quyết định.** Mục tiêu mặc định của Tàn sát là **tiềm năng + đồ rơi của mình**. Hằng `DROP_HITS = 1` nghĩa là một đòn
cuối đáng bằng một đòn trả đủ.

Với mỗi quái còn sống hợp lệ, **chỉ ở lần chọn kế** (mục tiêu đang đánh luôn được giữ):

- Đòn đầu tới lúc A = chờ cổng + nửa RTT + (có TDLT: phần còn lại của khoảng 400 ms giữa hai lần nhảy; không TDLT: thời
  gian đi bộ).
- r là tốc độ người khác lấy HP của quái, tính bằng tổng các lần tụt HP không phải của mình, giảm dần theo hàm mũ với
  τ = 2 s.
- P(còn sống khi đòn tới) = exp(−r·A / HP).
- Phần của mình = (d/c) / (d/c + r), với d là sát thương mỗi đòn và c là nhịp ra đòn, bằng max(hồi chiêu + 30, 500).
- Trả = P(sống) × max(min(d, HP còn), phần × HP còn) / d.
- P(đòn cuối) = P(sống) × phần.
- Điểm = (trả + DROP_HITS × P(đòn cuối)) / (A + số đòn của mình × c).
- Quái đầy máu, không ai khác đánh, mà d ≥ HP thì tính 2 đòn.

Kết quả của công thức:

- Quái thấp máu đang bị người khác đánh mạnh: điểm thấp, bị bỏ qua.
- Quái thấp máu không ai đánh: đòn cuối rẻ, được chọn (đồ rơi).
- Quái mới hồi sinh: trả đủ đòn.

**Lợi ích dự kiến.** Tỉ lệ đòn trúng ÷ `pkt.54` tăng nhờ ít đòn phí kiểu DEAD_BEFORE/STOLEN. Đòn cuối mỗi phút tăng ở
khu đông.

**Rủi ro.**

- Đơn vị "trả" là HP lấy được, chưa tính trần exp. Nếu trần nhỏ hơn d thì quái thấp máu bị đánh giá thấp hơn thực tế
  một chút.
- r chỉ có sau khi thấy HP tụt, nên quái vừa sinh không có tín hiệu về người tranh.
- Không đổi luật E nào.

## 3. Đòn cuối trên boss: variant `ks` (yêu cầu 2)

**Bằng chứng.**

- Đồ của boss thuộc đòn cuối [NGUỒN].
- HP của boss đọc được mỗi khung (không có gói `-9` cho Char). Đòn của mình nhận ra bằng HP tụt cùng khung với một `-3`
  (loại bất kỳ) sau gói gửi; lớp `HitRates` tách đòn của mình và tốc độ của người khác.
- Sinh vật sự kiện **không cho exp** (lượt E1 của `bench-2026-11-02.md`: không có `-3` nào trong 40 phút đánh). Với
  chúng, `HitRates.target(hp, true)` nhận đòn của mình là lần HP tụt đầu tiên trong 400 ms sau gói (một lần mỗi gói), và
  lần tụt về 0 không tính làm mẫu sát thương. Trước bản `1817782`, sát thương luôn là −1 nên `ks` không bao giờ giữ đòn:
  ở E1, `ks` chạy y như `kt`.

**Quyết định (`KillShot.hold`).** Khi cổng mở, giữ đòn lại nếu cả hai điều kiện đúng:

- HP lúc đòn tới (HP − r × nửa RTT) vẫn lớn hơn d;
- gửi ngay thì người khác sẽ lấy phần còn lại trước đòn kế của mình, tức HP − d ≤ r × (c + nửa RTT).

Giữ tối đa một nhịp c. Chỉ **trì hoãn**, không bao giờ gửi trước cổng hay vào mục tiêu chết. Không có người khác (r = 0)
hoặc chưa đo được d thì không giữ. Áp cho `akb` và săn sự kiện. Lúc giữ cũng không nhảy. Đòn của đệ tử bị tính là "người khác", nên khi chỉ có đệ cùng đánh, `ks` có thể giữ đòn vô ích (tối đa
một nhịp).

**Lợi ích dự kiến.** Tăng đòn cuối (KS) trên boss đông người.

**Đo.** Chưa có số đo hợp lệ: E1 không đánh giá được (xem trên). Chỉ số từ nay: `event.lastHits`, `event.kills`,
`event.drops` trong dòng `[bench]`; `killExp` của dòng `A` kind c (đòn cuối của mình) và phần "bosses" của `ctrace.py`.

**Rủi ro.**

- Mất tối đa một đòn mỗi boss nếu đoán sai.
- Bộ đếm "không mất HP 20 s" vẫn chạy theo HP boss, mà người khác vẫn làm HP tụt, nên không bị bỏ boss oan.
- Tuân E2, E3.

## 4. Nhảy có TDLT, kẹt khi đi bộ (yêu cầu 3)

**Bằng chứng.**

- Ba chỗ gọi `teleportTo` của Tàn sát không kiểm `ST_RESET`, không lùi (lỗi audit 1) [NGUỒN].
- Chỗ đáp có thể là không trung (lỗi audit 13).
- akb và săn sự kiện đã có cơ chế lùi [NGUỒN].

**Quyết định.**

- **Mọi variant.** `FarmEngine.jump` qua `PullBack`:
  - không nhảy khi `statusMe 16` và trong 2 s sau gói `RESET_POINT`;
  - mục tiêu bị từ chối 3 lần thì bỏ: quái 2 phút, đồ rơi trong map này;
  - đáp tại **điểm sinh** (`xFirst`/`yFirst`, vị trí phía server), lên mặt đất gần nhất trong `max(24, dy)` của skill;
  - quái bay đáp xuống mặt đất ngay dưới nó (client vẽ quái bay theo độ cao của mình);
  - không có chỗ đứng, hoặc đã đứng đúng chỗ mà vẫn ngoài tầm, thì bỏ quái 30 s (không tới được).
- **Variant `st`, khi không có TDLT** (`Stuck`). Đi bộ không gần thêm 12 px trong 1,5 s thì lần lượt:
  1. nhảy hoặc leo kiểu client gốc (`climbWall`, nếu không có tường thì chạm một điểm phía trên);
  2. vòng sang phía bên kia quái;
  3. bỏ quái vì không tới được.

  Chỉ dùng input của client gốc (`MovePoint`), không tự gửi `charMove`.

  Từ `4cf2217` (sau lượt N1): khoảng cách đo tới chỗ quái đang đứng, không phải điểm sinh. Trong hộp tầm của auto bắn gốc
  (`|dx| ≤ dx`, `|dy| ≤ dy` của skill) thì không bao giờ là kẹt. Một lần bắn của mình vào quái đó, hoặc một đòn trúng có
  exp, trong `max(3 s, hồi chiêu + 1 s)` được tính là có tiến triển. Không được gọi trong 500 ms (quái chết rồi hồi, nhặt
  đồ) thì bắt đầu đếm lại.
- TODO: chuyển sang MoveCore (agent khác đang làm) khi MoveCore nhận mục tiêu đánh.

**Lợi ích dự kiến.** `farm.resets` không tăng thành bão nhảy. Ít thời gian đứng `TRAVEL`/`STALL` khi đi bộ.

**Rủi ro.**

- Quái bay ở chỗ không có mặt đất bên dưới bị bỏ.
- Quái bay cao hơn `dy` của skill so với mặt đất cũng bị bỏ. Client chỉ kéo `y` của quái bay về phía người chơi khi
  quái đang ra đòn (`Mob.java`), nên đứng dưới đất thì vẫn ngoài tầm. Client gốc thì đáp lơ lửng ngang quái.
  - Với skill tầm ngắn (đấm, Liên hoàn), map toàn quái bay có thể mất phần lớn TN.
  - Nếu benchmark cho thấy mất, cần người dùng chọn lại giữa "đáp lên mặt đất" (E9) và "đáp ngang quái như client gốc".
- Đo bằng dòng trace `NOGROUND` và `STUCK`.

**Đo (lượt N1, không TDLT, Vũ trụ 4).** `kt-ks-st` kém `kt-ks`: quái hạ/phút 14,0 với 17,2, tiềm năng/phút −19 %. 107
bước `STUCK`, không bước nào là tường thật: 74 bước tới trong 1,5 s sau khi chính auto bắn gốc bắn vào quái đó, đứng
cách 29 px. Nguyên nhân là `Stuck` chỉ đo khoảng cách, mà `inReach` của mod (`dx − 20`) hẹp hơn tầm bắn thật của auto
bắn gốc (`dx`). Cùng chỗ lệch đó làm số TRAVEL 66–81 % của lượt bị thổi phồng.

**Quyết định.** `st` tắt mặc định (`DEFAULT_VARIANT = "kt-ks"`) tới khi đo lại bản đã sửa trên map có tường hoặc bậc
thật. Luật qua như mục 6, thêm điều kiện: số bước `STUCK` trong lúc đang bắn trúng (dòng `FIRE` của quái đó trong 3 s
trước) bằng 0.

**Đo lại (lượt N3, không TDLT, Vũ trụ 4, map 0, bản đã sửa `Stuck`).** `kt` với `kt-st`, 3 cặp × 10 phút: quái hạ/phút
5,7 (khởi động), 6,9, 6,9 với 6,8, 7,0, 6,3, tức hoà trong độ nhiễu. TRAVEL giảm từ 15,6 % xuống 5,4 %. Không có bước
`STUCK` nào trong các đoạn `kt-st`.

**Quyết định (sau N3).** Bật lại `st` mặc định: `DEFAULT_VARIANT = "kt-st"`. Map 0 không có tường thật, nên phần phát
hiện kẹt thật vẫn chưa được kiểm.

## 5. Các sửa lỗi khác

| Lỗi | Sửa | Bằng chứng |
|---|---|---|
| observe tính exp đệ, trứng, bang là của mình | `-3` bất kỳ loại, trong 800 ms sau gói, chỉ tính khi trùng (≤ 100 ms, trước hay sau) lúc HP mục tiêu của một gói đánh trong 1,5 s qua giảm (quái: `-9` hoặc `-12`, đòn hạ không có `-9`; boss: đọc HP của char mỗi khung). Mỗi gói nhận nhiều nhất một exp. Exp không trùng HP giảm là exp khác (đệ, trứng, bang, nhiệm vụ). Khi chạm giới hạn sức mạnh (không có exp loại nào trong 60 s qua 10 đòn), dùng HP mục tiêu tụt làm tín hiệu. Bản `d08262e` chỉ nhận loại 0, nên trên server chính thức không thấy đòn trúng nào cho tới fallback 60 s. **Đổi nhịp exp: phải ghi chú khi benchmark.** Giới hạn còn lại: exp đệ hay bang tới cùng khung với đòn của người khác lên mục tiêu của mình vẫn bị tính là của mình | `Controller.java:5706-5726` [NGUỒN]; `bench-2026-11-02.md` lượt D1 [ĐO] |
| 3: `syncAt` toàn cục | CombatCore ghi mốc mà `-94` viết theo từng skill. Gói của mình lấy từ bộ đếm `sends` của CombatCore, không suy từ mốc skill đổi | Audit 6.5.1 |
| 4: sàn 500 ms | `apply_hooks.py` đặt `CombatCore.attackPacket` đầu `Service.sendPlayerAttack`: gói thứ hai trong 500 ms bị bỏ, như client PC 2.5.2. Áp cho auto bắn gốc, gọi đệ, Trị thương. Cổng của CombatCore và `autoskill` cũng chờ sàn này | v252 mục 6 [NGUỒN] |
| 2, 10, 11, 12: `akb` | Đứng ngoài khi có chuyến đi hoặc HomeHeal (trừ chuyến `event` của chính săn sự kiện). Bám boss đang đánh. Một skill `bossskill` cho cả trận. Chạy mỗi khung | Audit 10.5, 5.5, 7.5 |
| 5, 8: số đo khu | Chỉ quái mà bộ lọc nhận. Quái đã sống lúc vào khu tính thời gian sống từ lúc thấy nó | Audit 9.5 |

## 7. Sau lượt E2: `ks2`, nhặt đồ trước khi rời khu, `hf` (02/11/2026)

### 7.1 Vì sao `ks` thua [ĐO + SUY LUẬN]

- Lượt E2: `kt` 13,2 đòn cuối của mình mỗi giờ, 64,7 đòn mỗi boss hạ; `kt-ks` 7,7 và 75,6 [ĐO, mẫu nhỏ: 14 đòn cuối].
- Đòn cuối thuộc về đòn nào tới server đầu tiên lúc HP về 0. Khi HP còn thấp, mọi đòn đều có thể là đòn kết liễu, nên
  khả năng đòn cuối là của mình gần bằng phần của mình trong số đòn tới server ở khoảng cuối [SUY LUẬN].
- Giữ đòn làm giảm số đòn của mình trong khoảng đó, nên giảm khả năng lấy đòn cuối. Dữ liệu E2 khớp với cách giải thích này.

### 7.2 Variant `ks2` (`a0c9190`)

**Quyết định.** Không bao giờ giữ đòn. `ks2` thắng `ks` khi có cả hai tag. Ở **cửa sổ cuối** (`KillShot.finalWindow`),
mục tiêu là nhiều đòn tới server nhất và trễ ít nhất:

- Cửa sổ cuối: HP boss ≤ 3 × sát thương mỗi đòn của mình + lượng HP người khác lấy trong 2 nhịp ra đòn. Hai đại lượng lấy
  từ `HitRates`. Chưa biết cả hai thì không vào cửa sổ.
- Đứng yên khi còn trong tầm. Chỉ nhảy khi ra ngoài tầm (giống `kt`).
- Cổng ra đòn giữ nguyên: max(hồi chiêu + 30, 500) tính từ lần đánh, có hiệu chỉnh `-94` của server. Không thăm dò.
- `akb`, khi người chơi không đặt danh sách `bossskill`: lúc vào cửa sổ cuối, đổi **một lần mỗi boss** sang skill
  đánh thường có sát thương cao nhất trong các skill ở nhịp sàn (`KillShot.floorSkill`).
  - Nhịp sàn là hồi chiêu + 30 ≤ 500 ms, tức hồi chiêu ≤ 470 ms. Các skill này ra đòn cùng nhịp, nên sát thương quyết
    định một đòn có kết liễu được không.
  - Skill đang chọn đã ở nhịp sàn và không yếu hơn thì giữ, không gửi gói chọn skill.
  - Bỏ boss thì chọn lại skill cũ.
  - Có danh sách `bossskill` thì không đổi, vì `SkillKeeper` sẽ chọn lại và tạo vòng lặp chọn skill (lỗi audit 11).
- Săn sự kiện: mỗi đòn trừ HP cố định, nên vẫn dùng skill hồi nhanh nhất. Skill đang chọn nhanh bằng ở cổng (cùng nhịp)
  thì giữ, không chọn lại.
- **Phụ thuộc paint.** Cờ `paintCanNotUseSkill` chỉ được xoá trong paint của thanh skill.
  - Slot ẩn chỉ chạy `akb` (không Tàn sát, không săn sự kiện) thì paint mỗi giây một lần (`ManagerHook.shouldPaint`).
  - `BossAttack.quickHit` bỏ lượt khi cờ còn bật, nên đòn có thể trễ tới 1 s.
  - Với `ks2`, chỉ cổng của CombatCore quyết định.
  - Đường đánh nhanh của săn sự kiện không phụ thuộc paint: vòng `TCanvas.run` gọi `update` mỗi khung, không phụ thuộc
    paint có chạy hay không.
  - Còn lại: auto bắn của client gốc (không TDLT) với `akb` ở slot ẩn vẫn chờ cờ này. Chỗ sửa nằm ở `ManagerHook`, ngoài
    phạm vi lần này.

**Đo.**

- Dòng trace `FINAL,<t>,<akb|evhunt>,<id>,<hp>,<sát thương>,<tốc độ người khác>` đánh dấu lúc vào cửa sổ cuối.
- Cột `event.finalShare` = số lần HP tụt là của mình / tổng số lần HP tụt trong các cửa sổ cuối. Đây là **chỉ số
  chính** của `ks2`: mỗi boss cho nhiều mẫu, còn đòn cuối mỗi giờ chỉ cho một mẫu mỗi boss.

**Rủi ro.**

- Một gói chọn skill (`34`) mỗi boss với `akb`.
- Sát thương của skill lấy từ `Skill.damage` (phần trăm), chưa đo theo từng skill.
- Tuân E1–E3.

### 7.3 Nhặt đồ trước khi rời khu (`caec40c`, sửa lỗi, mọi variant)

**Bằng chứng [NGUỒN].** Lượt E2 nhặt được 0 món.

- Khi Zombie chết, `follow` gọi `escape` ngay, nên `ZoneKeeper` bận từ khung đó.
- `hunt` trả về ở `ZoneKeeper.busy()` trước khi tới `FarmEngine.pickUp`.
- Sau khoảng 30 s đánh, khoảng 5 s giữa hai lần đổi khu đã qua, nên gói đổi khu `-1` đi ra ở khung kế.
- Lúc chờ, nhân vật đi bộ ra xa 240 px, ngoài tầm nhặt 120 px.
- Kết quả: đồ của mình rơi ở khu cũ, không bao giờ được nhặt.

**Quyết định.**

- Đòn cuối là của mình (`HitRates.lastDropOurs`) thì chưa rời khu:
  - chờ món rơi tối đa 1 s;
  - nhặt các món của mình trong 240 px quanh chỗ boss chết, tối đa 4 s;
  - HP của mình giảm (vụ nổ) thì rời khu ngay;
  - chết, bị HomeHeal hay chuyến đi khác lấy thân, hoặc đã sang map/khu khác thì bỏ cửa sổ, không gửi gói đổi khu nữa.
- Đòn cuối không phải của mình thì rời khu ngay như cũ: đồ rơi thuộc đòn cuối, nên không có gì của mình để nhặt.
- Đây là sửa lỗi nên áp cho mọi variant, không gắn vào `ks2` để A/B combat không lẫn với nhặt đồ.

**Rủi ro.** Đứng lại tối đa 4 s ở khu có Zombie vừa nổ. Theo người dùng, vụ nổ xảy ra lúc nó chết, tức đã qua khi mod
thấy nó chết [SUY LUẬN, chưa đo].

**Đo.** Cột `event.ownSeen` = số món của mình thấy trên đất (trong 120 px quanh mình, như tầm bắt đầu nhặt của
`FarmEngine.pickUp`) trong cửa sổ nhặt.

- Có đòn cuối mà `ownSeen` bằng 0: phần thưởng vào thẳng túi. `settleLoot` ghi phần đó vào Lịch sử nhặt.
- `ownSeen` lớn hơn 0 mà `event.drops` bằng 0: lỗi nhặt. Một nguyên nhân có thể có [NGUỒN, chưa thấy]: `FarmEngine.pickUp`
  không nhặt khi `targetId` của Tàn sát trỏ vào một quái còn sống. Biến này chỉ được đặt lại lúc bật Tàn sát, nên một id
  cũ có thể trùng quái ở map 37, 29, 42. Chỗ sửa nằm trong `FarmEngine`, ngoài phạm vi lần này.

### 7.4 Variant `hf`: tìm boss sự kiện (`166800a`)

**Bằng chứng.**

- Lượt E2: khoảng 50 % thời gian săn là đổi khu hoặc đổi map để tìm boss [ĐO].
- Mỗi lần đổi khu tốn ít nhất 5 s. Đây là luật của server (người dùng xác nhận) và giữ nguyên.
- Danh sách khu (`29`) chỉ có số khu, độ đông, số người chơi và tên top. Không có thông tin boss [NGUỒN,
  `GameScr.openUIZone`].
- `BossNotify` chỉ đọc thông báo "BOSS … vừa xuất hiện tại". Chưa thấy thông báo nào cho Zombie hay các sinh vật sự kiện.
- Hook không có dữ liệu chia sẻ giữa các tài khoản (phần đó ở manager).
- Vì vậy `hf` không dùng thông báo, độ đông hay tài khoản khác. Nó chỉ dùng những gì chính nó đã thấy.
- Lỗi thứ tự quét [NGUỒN]:
  - danh sách khu đã xem bị xoá mỗi lần đổi map;
  - mỗi map chỉ xem tối đa 15 khu, theo thứ tự danh sách;
  - nên mỗi lần quay lại một map, mod quét lại đúng 15 khu đầu, không bao giờ tới các khu sau.

**Quyết định.**

- Nhớ từng khu qua mọi map và mọi vòng quét:
  - lúc xem gần nhất;
  - lúc thấy sinh vật còn sống;
  - lúc sinh vật chết.
- Thứ tự chọn khu (`EventHunter.rank`):
  1. khu có sinh vật còn sống, thấy trong 60 s qua, chưa thấy chết và chưa quét lại thấy trống sau đó (mới nhất trước);
  2. khu có sinh vật chết cách đây lâu hơn thời gian hồi sinh ước lượng, và chưa xem lại từ lúc hết thời gian đó (chết
     lâu nhất trước);
  3. khu lâu nhất chưa xem (khu chưa xem bao giờ trước). Khu trống đã xem trong 60 s qua thì bỏ qua.

  Trùng hạng thì theo thứ tự danh sách. Vẫn bỏ qua khu đang đứng, khu đầy, khu dưới mức tối thiểu (Zombie từ khu 2) và
  khu đã xem trong vòng này. Giới hạn 15 khu mỗi vòng giữ nguyên.
- Thời gian hồi sinh ước lượng là khoảng ngắn nhất từ lúc một sinh vật chết tới lúc gặp lại sinh vật ở khu đó sau khi
  quay lại. Mỗi mẫu là cận trên [SUY LUẬN]. Cột `event.respawn` (−1 khi chưa có mẫu).
- Map kế: map khác có khu hạng 1 hoặc 2 thì tới đó; không có thì đi theo vòng như cũ.
- Sau khi hạ:
  - còn sinh vật khác trong khu thì ở lại đánh tiếp. Vụ nổ đã xảy ra lúc chết [SUY LUẬN];
  - khoảng 5 s đã qua thì vào thẳng khu hạng cao nhất (mở danh sách khu như người chơi rồi chọn), không để server chọn
    khu ngẫu nhiên bằng `-1`;
  - chưa qua 5 s thì vẫn `escape` như cũ (đi bộ ra xa rồi `-1`).

**Đo.** Số khu đã vào / số boss tìm thấy (`event.zones` / `event.found`), phần ZONE_HOP trong dòng `BUDGET`, số boss tìm
thấy mỗi giờ.

**Rủi ro.**

- Ước lượng hồi sinh sai, nếu sinh vật đi lang thang giữa các khu.
- Tối đa thêm một lượt mở danh sách khu sau mỗi lần hạ.
- Không đổi luật E nào.

### 7.5 A/B

| Lượt | So sánh | Chỉ số chính | Luật qua |
|---|---|---|---|
| A1 | `act variant kt` với `act variant kt-ks2`, `akb` một mình ở slot ẩn, có TDLT, không đặt `bossskill`, ít nhất 3 cặp | dòng `FINAL`, đòn cuối boss (`ctrace.py` phần bosses), đòn mỗi boss | **Lượt quyết định `ks2`.** Đòn cuối mỗi boss không thấp hơn `kt`; đòn mỗi boss không tăng quá 1 |
| E3 | `kt` với `kt-ks2`, săn sự kiện Zombie, cùng khu, cùng giờ, ít nhất 3 cặp × 15 phút | `event.finalShare`, `event.ownSeen`, `event.drops`, `event.lastHits`/giờ | Lượt nền, không dùng để bật `ks2` (xem dưới); đo bản sửa nhặt đồ |
| E4 | `act variant kt` với `act variant kt-hf` (hoặc `kt-ks2` với `kt-ks2-hf`) | `event.found`/giờ, `event.zones`/`event.found`, ZONE_HOP % | Tìm được nhiều boss/giờ hơn, ít khu mỗi boss hơn; đòn cuối/giờ không giảm |

- Ở săn sự kiện, `kt` vốn đã không giữ đòn, đứng yên khi trong tầm và ra đòn ngay ở cổng. `ks2` chỉ khác ở chỗ không
  chọn lại skill cùng nhịp.
  - Với sinh vật không cho exp, "đòn của mình" là lần HP tụt đầu tiên trong 400 ms sau gói. Vì vậy `finalShare` gần
    bằng số gói của mình chia cho tổng số lần tụt, và hai nhánh có cổng như nhau sẽ cho cùng một tỉ lệ.
  - E3 vì thế là lượt A/A, cho biết độ nhiễu của `finalShare`. "Không thấp hơn" ở lượt này sẽ qua chỉ do nhiễu.
- `event.ownSeen` và `event.drops` đo ở mọi lượt, vì bản sửa nhặt đồ áp cho mọi variant. Bản sửa này đổi cả `kt`: mỗi
  đòn cuối của mình trên Zombie có thể ở lại khu thêm tối đa 4 s. Vì vậy số của E2 không so thẳng được với các lượt sau.
- E2 chỉ có 14 đòn cuối, nên chỉ số đòn cuối/giờ cần nhiều giờ mỗi nhánh mới thấy chênh lệch ±20 %.
- Qua thì thêm tag vào `CombatCore.DEFAULT_VARIANT` và ghi số đo vào đây. Không qua thì giữ `kt-st`.
- **Lượt S2 (2026-11-04, Vũ trụ 15):** `hf` giảm thời gian đổi khu tìm boss từ 41,5 % xuống 10,7 %, số khu phải dò cho mỗi
  boss tìm được từ 14,5 xuống 4, số boss tìm được mỗi giờ ngang nhau (16 với 14, mẫu nhỏ vì server cắt kết nối 6 lần).
  **Quyết định:** thêm `hf` vào mặc định, `DEFAULT_VARIANT = "kt-st-hf"`.

## 6. Kế hoạch A/B

**Cách chạy.**

- Variant là chuỗi tag nối bằng `-`.
- Mặc định là `kt-st` (`st` tắt sau lượt N1, bật lại sau lượt N3; `ks` tắt từ lượt E2 của `bench-2026-11-02.md`: ít đòn cuối boss mỗi giờ hơn). `base` tắt cả ba và giữ hành vi
  chiến lược cũ.
- Các sửa lỗi áp cho mọi variant, nên `base` lúc này **không** giống hệt bản `11876e8`.
- Trong phiên bench (`-Dnro.bench=true`), dùng `act variant <tên>` hoặc `tools/bench/mkbench.py --order
  variant=base Farm:600 variant=kt-ks-st Farm:600 ...`. Xen kẽ ít nhất 3 cặp, cùng khu, cùng giờ.
- Tách từng thay đổi bằng `kt`, `ks`, `st` riêng.
- Tổng hợp bằng `tools/bench/ctrace.py`, chia theo `combat.variant`.
- Với log cũ thiếu cột này, ctrace.py mặc định là `base`. Đó là `base` cũ (`11876e8`), khác `base` mới.

**Luật qua, cho variant mới so với `base`.** Phải đạt tất cả:

1. TN mỗi phút-quái-sống không thấp hơn;
2. đòn trúng ÷ `pkt.54` không thấp hơn;
3. `farm.resets` không cao hơn;
4. kills (đòn cuối của mình) mỗi phút tăng.

Cho `ks`: đòn cuối trên boss (`event.kills`, dòng ctrace của `akb`/`evhunt`) tăng, và số đòn lên boss mỗi phút không
giảm quá một đòn mỗi boss.

Không qua thì đặt lại `CombatCore.DEFAULT_VARIANT` (bỏ tag không qua) và ghi số đo vào đây.

**Ghi chú cho số liệu nền 45 phút đang chạy (`11876e8`, `base` cũ).** So với bản này:

- `landed` của Tàn sát không còn tính exp đệ;
- `pkt.54` có thể giảm vì sàn chặn gói gốc;
- `farm.kills` không còn tính các lần "hạ" giả ở 1 HP.

Khi so, dùng số của ctrace (LANDED theo luật exp trùng HP giảm, từ `61a889c`), không dùng `farm.landed` cũ. Log của
`11876e8` phân loại theo type 0, nên mọi LANDED trong đó đến từ fallback `capped`; dòng `EXP` mới cho ctrace.py đếm exp
theo loại.
