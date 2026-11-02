# Chiến lược Tàn sát v2 + TDLT theo mục tiêu

Nghiên cứu ngày 2026-10-23: client (source decompile), server (4 dòng server lậu: NroKimKan = K, nro-z = Z,
nro-server = N, duanngohuu = D) và đo thật trên Vũ trụ 15 (`bench-dao-bale.md`). Mức bằng chứng:

- **[SRC]** đọc trong client, có `file:line` (đường dẫn tính từ `src/dragonboy252/java/nro/`).
- **[PRIV]** source server lậu; có thể khác server chính thức.
- **[OBS]** đo trên server chính thức.
- **[GUESS]** suy luận.

## 1. Cơ chế quyết định kết quả

### 1.1 Một đòn đi từ client tới server

- Bấm skill → `Char.setSkillPaint` (`model/Char.java:1440`): kiểm tra hồi chiêu đúng tới ms (`:1482`), trừ KI, trừ thể
  lực, đóng dấu `lastTimeUseThisSkill`. [SRC]
- **Gói tấn công chỉ được gửi ở khung vẽ cuối của hoạt ảnh** (`Char.paintCharWithSkill` tăng `indexSkill`,
  `:6595`; `setAttack` khi `indexSkill == len-1`, `:2380`). Độ trễ ra đòn → gói = (số khung − 1) × khoảng cách giữa
  hai lần vẽ. Đòn cận chiến chọn ngẫu nhiên hoạt ảnh nên độ trễ thay đổi theo từng đòn. [SRC]
  - Hệ quả: slot không hiện trên màn hình mà ít vẽ thì đòn tới rất muộn. Đã sửa: slot ẩn vẽ đủ khung khi đang ra đòn,
    10 khung/s khi Tàn sát v2 chạy (`ManagerHook.shouldPaint`).
- Một gói một mục tiêu cho mỗi lần ra đòn, kể cả Liên hoàn (chuỗi đòn chỉ là hoạt ảnh). [SRC]
- Server: bỏ qua đòn tới sớm hơn hồi chiêu − 50 ms (không phạt); đòn cận chiến xa hơn khoảng 50 px thành trượt nhưng
  vẫn mất hồi chiêu và thể lực; quái đã chết thì đòn bị bỏ, không mất gì. [PRIV K]

### 1.2 Server trả gì

| Gói | Có gì | Dùng được cho |
|---|---|---|
| `-9 MOB_HP` | HP mới, sát thương; **không có id người đánh** (`net/Controller.java:5499`) | HP quái, tốc độ người khác đánh |
| `54 PLAYER_ATTACK_NPC` | id người đánh + quái, chỉ của người khác (đòn của mình không được nhận ra, `:4949`) | biết quái đang bị ai tranh |
| `-3 PLAYER_UP_EXP` | loại + số exp, không có quái (`:5674`); loại chỉ là chỉ số tăng (0 sức mạnh, 1 tiềm năng, 2 cả hai), không phải ai gây ra | **đòn của mình trúng quái còn sống** khi trùng (≤ 100 ms) lúc HP mục tiêu giảm (`combat-deep-dive.md` mục 5); exp không trùng là của đệ, trứng, bang |
| `-12 NPC_DIE` | sát thương đòn cuối, danh sách đồ rơi kèm `ownerId` (`:5392`) | **đồ rơi thuộc ai** = ai đánh đòn cuối |
| `-13 NPC_LIVE` | quái sống lại tại điểm hồi sinh, HP đầy (`:5369`) | thời điểm đua đòn đầu |

### 1.3 Luật server (theo server lậu, cần xác nhận trên server chính thức)

- **Đồ rơi (vàng, item, ngọc rồng, capsule kì bí) thuộc người đánh đòn cuối**, không phải người gây nhiều sát thương
  nhất; cả 4 bản server lậu giống nhau. "Top sát thương" chỉ có ở boss. Đồ chỉ chủ nhặt được trong 15–45 s, sau đó ai
  cũng nhặt được, biến mất sau 20–60 s. [PRIV K/Z/N/D]
  - Khác với điều bạn mô tả ("dame cao nhất mới nhặt được"): cần test ở mục 4 để biết server chính thức theo luật nào.
    Số liệu đã có phù hợp với luật đòn cuối: khu đông, 0–1 món rơi thuộc mình mỗi 5 phút. [OBS]
- **Viên Capsule kì bí (380): mỗi lần mình hạ quái ở map Tương lai khi máy dò đang bật, 5–20 % ra 1 viên**, thuộc
  người hạ. Không theo số quái gây sát thương. [PRIV K/Z/N/D] Cũng cần test (mục 4).
- **Tiềm năng / sức mạnh: tính theo từng đòn trúng**, theo sát thương đã cắt bằng HP còn lại (đánh thừa không được
  gì, đòn cuối không thưởng thêm); đòn tới khi quái đã chết không được gì. K tính theo phần trăm HP quái (số nguyên),
  nên đòn gây < 1 % HP quái gần như không có tiềm năng. Trí tuệ cộng cố định mỗi đòn (có lợi cho skill nhanh).
  [PRIV] Đã thấy trên server chính thức: 74–84 % đòn không có exp. [OBS]
- Quái thường không tăng HP theo số người; mỗi khu tối đa khoảng 15 người, 10 khu; quái hồi sinh khoảng 5,7 s ở Đảo
  Balê. [PRIV, OBS]
- Server lậu không chặn tốc độ đánh, dịch chuyển hay số gói; server chính thức có captcha, giới hạn IP, khoá tài khoản
  không báo trước. [PRIV, cộng đồng]

## 2. Một bộ lập kế hoạch, nhiều mục tiêu

Mọi mục tiêu đều cần cùng một thứ: **đòn của mình phải tới server khi quái còn sống**. Khác nhau ở chỗ đòn nào có giá
trị. Bộ lập kế hoạch chấm điểm từng quái theo giá trị kỳ vọng trên mỗi giây:

```
điểm(quái) = Σ trọng_số(mục tiêu) × giá_trị(mục tiêu, quái) × P(đòn tới khi còn sống) / thời_gian(tới + ra đòn)
```

Các đại lượng ước lượng mỗi khung từ dữ liệu client có:

| Đại lượng | Cách ước lượng |
|---|---|
| Độ trễ của mình L | thời gian chờ dịch chuyển còn lại + số khung hoạt ảnh × khoảng vẽ + RTT (đo: từ ra đòn tới `-3`) |
| Thời gian sống còn lại T | HP còn / tốc độ người khác đánh (từ `-9` không phải của mình, 2 s gần nhất) |
| P(đòn tới khi còn sống) | ≈ 1 khi T ≫ L; ≈ 0 khi T < L |
| P(mình đánh đòn cuối) | HP còn ≤ sát thương một đòn của mình và T > L: ra đòn kết liễu; quái không ai tranh: cao |
| Giá trị tiềm năng của một đòn | min(sát thương mình, HP còn) / HP tối đa |

Trọng số theo mục tiêu (preset trong nhóm mod):

| Mục tiêu | Giá trị chính | Hành vi |
|---|---|---|
| **Up tiềm năng / sức mạnh** | đòn trúng × % HP mỗi đòn | Đánh quái còn nhiều HP, không ai tranh hoặc ít người đánh; bỏ quái sắp chết; không cần đòn cuối; skill sát thương/giây cao nhất (Namek: Liên hoàn). |
| **Up vàng / item / capsule kì bí (luật đòn cuối)** | số quái mình hạ | Ưu tiên quái **không ai tranh** và hạ trọn; với quái đang bị tranh: chỉ ra đòn khi một đòn của mình kết liễu được (HP ≤ sát thương mình) và kịp tới trước; đứng sẵn ở điểm hồi sinh; nhặt đồ của mình trước khi hết thời gian riêng (15–45 s). |
| **Dò capsule (nếu server chính thức tính theo quái gây sát thương)** | số quái khác nhau có đòn trúng | Mỗi quái chỉ cần 1 đòn trúng rồi chuyển sang quái chưa trúng; ưu tiên quái mới hồi sinh. |

Phần dùng chung cho mọi mục tiêu:

- **Giảm độ trễ (trong cơ chế của client)**: vẽ đủ khung khi ra đòn; quyết định ngay khi quái hồi sinh (`farmfast`);
  đứng sẵn ở điểm hồi sinh trước khoảng 0,7 s (`farmprepos`, TDLT); không ra đòn sớm hơn hồi chiêu.
- **Bỏ đòn chắc chắn phí**: quái sẽ chết trước khi đòn tới (`farmsurvive`).
- **Chọn khu**: số người trong khu là yếu tố lớn nhất (khu đông 2,6 quái/phút, khu vắng + tự đổi khu 11,1 quái/phút
  [OBS]). `farmhop` đổi khu theo độ rảnh; nên đổi theo đúng số đo của mục tiêu (tiềm năng/phút, quái hạ/phút).
- **Không làm**: gói tấn công nhiều mục tiêu (client gốc luôn 1 mục tiêu), ra đòn sớm hơn hồi chiêu, gửi gói khi hoạt
  ảnh chưa xong. Đều là gói / nhịp mà client gốc không bao giờ gửi.

## 3. Số đo cho từng mục tiêu

| Số đo | Nguồn | Mục tiêu |
|---|---|---|
| tiềm năng/phút | `cTiemNang` | up tiềm năng |
| `farm.landed`, `farm.wasted` | `-3` trong 0,8 s sau đòn | mọi mục tiêu |
| `farm.drops` (đồ rơi thuộc mình) = số quái mình hạ | `ownerId` trong `-12` | vàng, item, capsule |
| vàng nhặt/phút, item nhặt | túi đồ, `-20` | vàng, item |
| `farm.tags` | `-3` theo quái | dò capsule (nếu theo quái gây sát thương) |
| capsule 380 thêm vào túi | `bench.capsuleGain` | dò capsule |

## 4. Test để chốt luật của server chính thức

1. **Capsule kì bí:** một phiên máy dò ở Đảo Balê, ghi song song số quái mình hạ (`farm.drops`), số quái có đòn trúng
   (`farm.tags`) và số capsule nhận được. Capsule tỉ lệ với số quái mình hạ ⇒ luật đòn cuối; tỉ lệ với số quái trúng
   ⇒ luật gây sát thương.
2. **Chủ đồ rơi:** hai tài khoản của mình cùng khu; A đánh một con tới khoảng 90 % HP, B đánh đòn cuối; xem `ownerId`.
3. **Tiềm năng theo map:** so tiềm năng trên mỗi % HP ở map Tương lai và map thường cùng cấp quái.

## 5. Thứ tự làm

1. Thêm số đo còn thiếu: đồ rơi của mình (đã có `farm.drops`), vàng nhặt, độ trễ đo được (ra đòn → `-3`).
2. Chạy test mục 4.1 (cần bật máy dò: tiêu 1 máy dò, cần bạn đồng ý).
3. Viết bộ chấm điểm theo mục tiêu trong `FarmPlanner` (thuần logic, có unit test), preset `farmgoal` = tiềm năng /
   đồ rơi / chạm quái, thay cho việc bật tắt từng cờ.
4. A/B xen kẽ theo từng mục tiêu, mỗi mục tiêu đo đúng số đo của nó.

## 6. Test capsule kì bí (2026-10-23, 11:12–11:46, Vũ trụ 15)

Một máy dò (379, hiệu lực 30 phút), Đảo Balê, Tàn sát v2 + TDLT + `farmhop` + `farmfast` + `farmsurvive` +
`farmprepos`, Liên hoàn. Máy dò bật lúc 11:17:30 (lỗi chờ 300 s trước lần dùng đầu, đã sửa), đo tới 11:46.

| Trong thời gian máy dò (khoảng 28 phút) | Số |
|---|---|
| Capsule kì bí tăng trong túi | 8 (cộng dồn các lần tăng) |
| Quái có đòn trúng của mình (`farm.tags`) | 116 |
| Quái chết trong 1 s sau đòn trúng của mình (`farm.lastHits`, ước lượng đòn cuối) | 105 |
| Đồ rơi thuộc mình trên đất (`farm.drops`) | 8, không món nào là capsule |
| Tiềm năng tăng | khoảng 7,8 M |

- Capsule không rơi xuống đất: server cho thẳng vào túi (`farm.capDrops` = 0 suốt lượt).
- 8 capsule ≈ 7,6 % số quái mình đánh đòn cuối, ≈ 6,9 % số quái mình đánh trúng. Ở lượt này hai số gần bằng nhau
  (Liên hoàn thường hạ trọn quái mình đánh), nên **chưa phân biệt được** luật đòn cuối và luật gây sát thương; tỉ lệ
  khoảng 7 % nằm trong khoảng 5–20 % của server lậu.
- Từ 11:24 tới 11:33 số capsule trong túi giảm từng viên (999 → 980): có thứ đã mở capsule trong lúc test (nhóm mod
  đặt `cskb=0`). Các lần tăng vẫn đếm được, nhưng nếu một lần mở trùng một lần nhận trong cùng 1 s thì bị đếm thiếu.
- Để phân biệt: cần một lượt mà số quái đánh trúng lớn hơn hẳn số đòn cuối, ví dụ chế độ "chạm rồi đổi" (trúng một đòn
  rồi sang quái khác) ở khu đông.

## 7. Test "chạm rồi đổi" (`farmtag`) với máy dò (2026-10-23, 14:21–14:56)

Capsule trong túi đã cất vào rương trước (còn 2 viên). Một máy dò dùng ngay lúc bắt đầu, đo đủ 35 phút. `farmtag` +
`farmzone` + `farmhop` + `farmfast` / `farmsurvive` / `farmprepos`, Liên hoàn. Mọi khu Đảo Balê có 4–5 người.

| Số đo (35 phút) | Số |
|---|---|
| Capsule kì bí nhận | 3 |
| Quái có đòn trúng (`tags`) | 26 |
| Đòn cuối ước lượng (`lastHits`) | 25 |
| Đòn trúng / đòn phí | 26 / 923 |
| Tiềm năng | khoảng 1,6 M |
| Đổi khu | 8 lần (khu 14, 4, 12, 9) |

- `farmtag` ở khu đông **kém hơn nhiều** lượt trước (lượt 6: 116 quái trúng, 7,8 M tiềm năng / 28 phút): đánh cả quái
  người khác đang đánh nên gần như mọi đòn tới sau khi quái chết (97 % đòn phí). Không dùng `farmtag` ở khu đông.
- Vẫn chưa tách được hai luật (quái trúng ≈ đòn cuối). Một capsule tới lúc 14:40:15 khi đã hơn 2 phút không có đòn
  nào có exp: hoặc capsule không cần đòn có exp của mình, hoặc có đòn trúng mà server không gửi exp. Mẫu quá ít (3
  capsule) để kết luận.
- Tỉ lệ capsule / quái mình hạ: lượt 6 khoảng 7 %, lượt này khoảng 12 % (3/25); cả hai trong khoảng 5–20 % của server
  lậu.

## 8. Độ trễ của một đòn và tốc độ game (2026-10-23, 15:15–15:27)

Luật (người dùng xác nhận): **đòn gây sát thương trúng quái còn sống** thì khi quái chết có khả năng ra capsule kì bí, và
đòn đó cho tiềm năng / sức mạnh. Mục tiêu chung của mọi kiểu up: nhiều đòn trúng nhất, trên nhiều quái nhất.

Đo trên Đảo Balê (khu 3–4, 3–6 người, có boss Thỏ đại ca từ 15:22), Liên hoàn, TDLT, `farmfast/survive/prepos/hop`:

| Đoạn (trung vị) | Tốc game mặc định (`tg` 60, khung 40 ms, 23 FPS) | `tg` 90 (khung 10 ms, 82–85 FPS) |
|---|---|---|
| Ra đòn → gói tấn công (`farm.castMs`) | **528–600 ms** | **150–168 ms** |
| Gói → exp (`farm.rttMs`) | 137 ms | 79–137 ms |
| Quái hồi sinh → ra đòn (`farm.reactMs`) | 44–45 ms | 12–45 ms |

- Phần lớn độ trễ nằm ở **hoạt ảnh ra đòn**: gói tấn công chỉ đi ở khung cuối của hoạt ảnh (khoảng 13 khung với Liên
  hoàn). Tăng tốc game (`tg`) giảm khoảng 400 ms mỗi đòn, lớn hơn mọi thứ khác đo được; phản ứng khi quái hồi sinh đã
  nhanh (< 50 ms).
- Số đòn trúng / phút trong lượt này quá ít và nhiễu (boss, khu đông) để so A/B/C; cần lượt khác.
- Nhân vật chết lúc 15:27 vì boss Thỏ đại ca (hồi sinh bằng ngọc tắt) → thêm: `farmhop` rời khu ngay khi có boss.

Thay đổi theo số đo:
- `farmsurvive` dùng độ trễ đo được (castMs + rttMs) thay vì 600 ms cố định.
- `farmhop`: có boss trong khu thì sang khu khác ngay (không chờ 40 s, không cần khu vắng hơn).
- `farmtelegap`: khoảng cách giữa 2 lần dịch chuyển (mặc định 800 ms như vòng TDLT của game).

## 9. Chỉ đánh loại quái đã chọn (`farmmobs`)

- Game báo các loại quái của map đang đứng (snapshot `mobtypes` = "mapId|templateId=tên;..."); manager lưu theo map
  trong `mobs.properties` (`store/MobNames`).
- Thẻ Tàn sát v2 có ô "chỉ đánh các loại quái" với nút **Chọn quái…**: danh sách quái theo từng map nhân vật đã vào,
  tích các loại cần đánh. Để trống = mọi quái.
- Trong game: quái không thuộc danh sách bị bỏ khi chọn mục tiêu, khi chờ hồi sinh và khi đứng sẵn chỗ hồi sinh
  (đếm vào "blocked" của `farm.mobs`).

## 10. Benchmark tiềm năng / sức mạnh (2026-10-23, 22:10–23:37, Vũ trụ 15, Đảo Balê)

Đo theo từng đoạn liền nhau (mỗi lần đổi nhóm là một đoạn, bỏ 30–45 s đầu, cắt ở lần chết), các nhánh xen kẽ.
Số chính là **tiềm năng/phút** (`tnGain`; sức mạnh tăng bằng đúng số đó). `farm.dmgTotal` không dùng được làm sát thương
vì đếm cả đòn người khác. Trace từng đòn: `-Dnro.farmtrace=true` (dòng `[ftrace]`: FIRE, SENT, EXP, HP, DIE, LIVE).

### 10.1 Server trả exp theo từng đòn trúng [OBS]

- 106 đòn có cả HP giảm lẫn exp: exp (tiềm năng + sức mạnh) ≈ **1,155 × sát thương của đòn**, cắt ở HP còn lại
  (đòn cuối chỉ được phần HP còn). Đòn không trúng quái còn sống thì không có exp.
- Vậy tiềm năng/phút = sát thương mình gây lên quái còn sống. "Đòn phí" (`farm.wasted`) phần lớn là đòn tới sau khi
  người khác đã hạ quái, không phải lỗi đếm.
- Khu đông ở Đảo Balê: quái sống **trung vị 273 ms** sau khi hồi sinh (người khác hạ trong một đòn). Mình ra đòn
  12–45 ms sau khi quái hồi sinh, gói tấn công đi sau 150–170 ms (tg 90) hoặc khoảng 600 ms (tg 60).

### 10.2 Tốc game: tg 90 so với tg 60 (3 cặp xen kẽ, cùng khu 14/19/3)

| Đoạn | tg 60 | tg 90 |
|---|---|---|
| cặp 1 | 231 k | 262 k |
| cặp 2 | 49 k | 250 k |
| cặp 3 | 230 k | 466 k |
| **tổng** | **169 k/phút** | **326 k/phút** |

- tg 90 thắng cả 3 cặp, khoảng 1,9 lần: ra đòn → gói giảm từ khoảng 600 ms xuống 160 ms.
- **tg > 60 nằm ngoài cơ chế của game** (`ModCatalog`): chưa đổi mặc định. Chọn hay không là quyết định của bạn.

### 10.3 Skill Namek (tg 90, cùng khu 20, không đổi khu, xen kẽ S17 S3 S2 S2 S3 S17)

| Skill | Tiềm năng/phút (2 đoạn) | Ra đòn → gói | Exp mỗi đòn trúng |
|---|---|---|---|
| Liên hoàn (17) | 1 012 k, 2 395 k | 157–161 ms | 133 k |
| Masenko (3) | 1 960 k, 2 145 k | 160 ms | 121 k |
| Đấm Demon (2) | 2 415 k, 2 485 k | 138–150 ms | 137 k |

- Đấm Demon nhỉnh nhất và ổn định nhất (hoạt ảnh ngắn hơn khoảng 15 ms, sát thương mỗi đòn như Liên hoàn); đoạn đầu
  của Liên hoàn thấp có thể do vừa vào khu. Chênh lệch nhỏ so với nhiễu: chưa đổi skill mặc định, cần thêm cặp.

### 10.4 Khu là yếu tố lớn nhất

- Cùng tg 90, Liên hoàn: khu 1 khoảng 3,2 M/phút, khu 20 khoảng 2,4 M/phút, khu 14/19/3 chỉ 0,05–0,47 M/phút.
- Số người trong khu không cho biết khu nào tốt: khu 13 có 0 người nhưng không có quái sống; khu 20 có 9–11 người vẫn
  tốt. Tỉ lệ thời gian không có quái sống khoảng 70 % ở mọi khu.
- `farmhop` mới chọn khu theo exp thu được (mục "Thay đổi" bên dưới). Bản đầu đổi khu quá nhiều: một lượt 10,5 phút
  đi qua khu 4, 5, 12, 10 được 0,93 M/phút, trong khi ở yên khu 20 được 2,4 M/phút. Đã sửa: tính theo 2 bucket, chỉ
  thử khu mới khi chưa có khu nào thắng được ≥ 30 % số lần hồi sinh. Bản sửa chưa đo live.

### 10.5 Chết vì quái khi đứng ở điểm hồi sinh

22:42: HP từ 67 % xuống 0 trong 80 s ở khu 20 khi đứng sẵn ở điểm hồi sinh (`farmprepos`), xuống 4 % mà không thấy hồi
máu. Không hồi sinh bằng ngọc (`ahs=0`); game đưa về nhà, mất khoảng 12 phút (không có gì tự quay lại map farm; lúc
22:53 có lệnh "đi tới Đảo Balê" từ giao diện manager). Lượt sau túi có 5 đậu (`bench.beans`); lượt có lần chết chưa
có số đậu nên chưa biết vì sao không ăn đậu.

### Thay đổi

- `farmhop` chọn khu theo exp thu được mỗi phút và tỉ lệ lần hồi sinh mình đánh trúng (`ZoneHop.decide`), bỏ tiêu
  chí "rảnh ≥ 60 % và ít hơn ≥ 2 người". Vẫn rời ngay khi có boss hoặc 45 s không có quái sống.
- Dưới 30 % HP mà không ăn được đậu (hết đậu, hoặc vẫn dưới 20 % sau 12 s): ngừng đánh, đứng ở điểm xa mọi quái
  (`FarmPlanner.restPoint`) tới khi HP ≥ 80 % (`farm.state` = `rest:N%`).
- Số đậu trong túi trong benchmark (`bench.beans`); trace từng đòn khi bật `-Dnro.farmtrace=true`.

## 11. Benchmark tiếp (2026-10-24, 00:13–02:08, Vũ trụ 15, Đảo Balê, tg 90)

### 11.1 `farmhop` theo exp (bản 2 bucket)

Vào khu 0 (12 người, trúng 9/71 lần hồi sinh, 344 k/phút exp) → sang khu 2 sau 1 phút, rồi ở lại cả 10 phút (trúng
khoảng 40 % lần hồi sinh, khoảng 1 M/phút exp = 0,5 M/phút tiềm năng). Không còn đổi khu thừa như bản đầu. Lượt
01:49: khu 1 → 16 → 4 → 16 rồi ở lại khu 16.

### 11.2 Đấm Demon và Liên hoàn (khu 2, 3 cặp)

| Cặp | Đấm Demon (2) | Liên hoàn (17) |
|---|---|---|
| 1 | 668 k | 675 k |
| 2 | 446 k | 532 k |
| 3 | 318 k | 437 k |

Liên hoàn thắng cả 3 cặp ở đây; ở mục 10.3 Đấm Demon nhỉnh hơn. Kết luận: **ngang nhau**, giữ Liên hoàn.

### 11.3 Khoảng cách giữa 2 lần dịch chuyển (`farmtelegap`, khu 16, 6 đoạn xen kẽ)

| `farmtelegap` | Tiềm năng/phút (2 đoạn) | Tổng | Lần hồi sinh mình ra đòn | Lần hồi sinh mình trúng |
|---|---|---|---|---|
| 800 ms | 355 k, 561 k | **458 k** | 65 % | 40 % |
| 400 ms | 659 k, 575 k | **617 k** | 69 % | 46 % |
| 200 ms | 503 k, 556 k | **529 k** | 71 % | 45 % |

- 400 ms hơn 800 ms ở cả 2 cặp (+35 % tổng, phần lớn ở cặp đầu); 200 ms không hơn 400 ms.
- Quái sống trung vị khoảng 590 ms sau khi hồi sinh ở khu 2: chờ 800 ms giữa 2 lần dịch chuyển làm lỡ nhiều quái. Ở
  lượt 00:13, 42 % lần hồi sinh mình không ra đòn.
- Vòng TDLT của game dịch chuyển tối đa mỗi 20 khung: 800 ms ở tg 60, 200 ms ở tg 90. `farmtelegap` < 800 được đánh
  dấu ngoài cơ chế; khi đã dùng tg 90 thì 400 ms vẫn chậm hơn vòng của game ở tốc độ đó. Chưa đổi mặc định.

### 11.4 Sự cố

- 00:42–01:07 và 01:28–01:49: server báo "Hệ thống đang quá tải", rồi "Máy chủ tắt hoặc mất sóng"; tự đăng nhập lại
  mỗi 30 s cho tới khi vào được.
- Lượt 00:42 (vào game lúc 01:07 sau khi slot bị đóng và nạp lại): Tàn sát không chạy suốt 20 phút (`farm.*` rỗng)
  dù manager báo đã áp nhóm mod. Lượt sau vào bình thường thì chạy đúng; chưa tái hiện được. Driver giờ ghi thêm
  `hook.pending`, `hook.seq`, `hook.error`, `hook.modResult` mỗi dòng benchmark.

## 12. Mục tiêu "trúng ≥ 70 % lần quái hồi sinh" (2026-10-24, 07:57–09:27, Vũ trụ 15, Đảo Balê)

Số đo: lần hồi sinh có ít nhất một đòn trúng của mình (có exp) ÷ mọi lần hồi sinh trong khu (dòng `LIVE`/`DIE`/`EXP`
của trace). Trace giờ có thêm `STATE` (mỗi lần `farm.state` đổi), `TELE` và toạ độ điểm hồi sinh trong `LIVE`.

### 12.1 Mất ở đâu (trace lượt 62–66, khoảng 4 000 lần hồi sinh, tg 90)

| Nhóm | Tỉ lệ |
|---|---|
| Trúng | 37–43 % |
| Có ra đòn nhưng quái chết trước khi đòn tới | 15–27 % |
| Không ra đòn: đang đánh con khác | 9–23 % |
| Không ra đòn: đang chờ (`wait`, `tele-wait`), bỏ qua vì `farmcontest`/`farmsurvive` | 18–22 % |

- Thời gian hồi sinh dao động lớn (cùng một con: khoảng giữa 50 % là 430–1 070 ms), không thấy nhịp server cố định:
  không đoán trước được đúng lúc quái sống lại.
- Người khác đánh đòn đầu trung vị 180–205 ms sau khi mình thấy quái sống lại; đòn của mình tới server sau khoảng
  ra đòn → gói (160 ms ở tg 90) + RTT (140–180 ms).
- `farmsurvive` ước lượng sai: coi một đòn lớn là tốc độ đều nên đoán quái còn 5–60 ms, thật ra còn sống trung vị
  300–400 ms (người khác đánh theo nhịp hồi chiêu của họ).

### 12.2 Mô phỏng lại trên trace (tham số đo được, một mục tiêu, ưu tiên quái mới hồi sinh, đổi con sau đòn trúng)

| Cấu hình | Tỉ lệ trúng ước lượng |
|---|---|
| tg 60, cách 800 ms giữa 2 lần dịch chuyển (trong cơ chế) | 4–57 % (khu đông dưới 35 %) |
| tg 90, 400 ms | 64–84 % |
| tg 90, 200 ms | 64–84 % |
| gói đi ngay khi ra đòn | 74–89 % |

Trong cơ chế (tg 60) không đạt 70 % ở khu đông. 70 % chỉ có thể khi độ trễ ngắn và khu không có người nhanh hơn mình.

### 12.3 Đo live

- **Chế độ chạm (`farmtag` + `farmcontest`, bỏ `farmsurvive`/`farmprepos`) và cấu hình cũ: như nhau** (29 % / 28 %,
  khu thay đổi; lượt 67 ở khu 16 cả hai 11–14 %). Không đổi.
- Lượt 67, khu 16: từ 08:12 có người hạ quái trung vị 200 ms sau khi hồi sinh (đòn đầu 95 ms): mọi cấu hình chỉ trúng
  6–21 %. Không thuật toán nào thắng được độ trễ đó với tg 90.
- **`farmhop` lấy mốc 70 % (thử rồi bỏ)**: không khu nào đạt 70 %, khu tốt nhất (18) 45–50 %, nên nhân vật đi thử khu
  mới mỗi phút rồi quay về 18: 0,33–0,38 M/phút tiềm năng, kém ở yên. Đã hoàn lại mốc 30 %.
- **tg 100 và tg 90** (khu 18, `farmtelegap` 200, 3 cặp xen kẽ):

| Đoạn | tg 90 | tg 100 |
|---|---|---|
| cặp 1 | 46 % | **63 %** |
| cặp 2 (có người nhanh vào khu) | 8 %, 6 % | **20 %** |
| cặp 3 | 6 % | **50 %** |
| tổng | 21 %, 229 k/phút | **44 %, 487 k/phút** |

  Ra đòn → gói: 175 ms (tg 90) → 54 ms (tg 100). tg 100 thắng mọi cặp, khoảng 2,1 lần tiềm năng. Cao nhất 63 % một
  đoạn, chưa tới 70 %. tg > 60 nằm ngoài cơ chế; tg 100 tốn CPU hơn (khung không nghỉ).

### 12.4 Kết luận

- Phần lớn lần hồi sinh mất là do người khác đánh nhanh hơn, không phải do chọn mục tiêu: chỉ có rút độ trễ (tg) hoặc
  chọn khu/map ít người nhanh mới tăng được tỉ lệ.
- Còn lại trong tay thuật toán: 18–22 % lần hồi sinh không ra đòn vì chờ / dịch chuyển; sửa `farmsurvive` theo nhịp
  đòn của người khác.

## 13. `farmsurvive` với tg 100 (2026-10-24, 11:36–12:15, Vũ trụ 15, Đảo Balê)

### 13.1 Dự đoán "người khác hạ quái trước khi đòn mình tới" đúng khoảng một nửa

Chạy lại trace lượt 66–69: mỗi lần người khác đánh trúng một con quái, dự đoán nó có chết trong L ms không (L = ra đòn
+ RTT, 220 ms ở tg 100), so với lúc nó chết thật.

| Mô hình | Lần bỏ quái đúng (lượt 67 / 68 / 69) |
|---|---|
| hiện tại: HP còn / tốc sát thương 2 s (tối thiểu 300 ms) | 77 % / 59 % / 56 % |
| rời rạc: số đòn còn × khoảng cách đòn trung vị của khu | 73 % / 56 % / 53 % |

Theo số đòn còn lại (HP / đòn lớn nhất của người khác), xác suất chết trong 220 ms: còn 1 đòn 58–63 %, còn 2 đòn
33–42 %, còn ≥ 3 đòn 16–28 %. Không nhóm nào đủ chắc để bỏ quái. Mô hình rời rạc không tốt hơn, nên giữ mô hình cũ.

### 13.2 Sửa: chỉ ưu tiên, không bỏ hẳn

- Quái được dự đoán chết trước chỉ bị xếp sau. Nếu không còn quái nào khác, đánh con sống lâu nhất theo dự đoán thay vì
  đứng chờ hồi sinh.
- Không bao giờ bỏ mục tiêu đang đánh vì `farmsurvive`.
- Trace `SURV pick=<id> lead=<ms> dying <id>[*]:<lifeMs> ...` khi đổi mục tiêu mà có quái bị đoán chết trước
  (`*` = vẫn chọn nó).

### 13.3 Benchmark lượt 70 (tg 100, `farmtelegap` 200, cùng khu sau 4 phút `farmhop`, 3 cặp xen kẽ)

| Cặp | `farmsurvive` mới | tắt |
|---|---|---|
| 1 | 40 % | 36 % |
| 2 | 43 % | 43 % |
| 3 | 48 % | 47 % |
| tổng | **43 %, 499 k/phút** | 42 %, 482 k/phút |

- 94 lần đổi mục tiêu có quái bị đoán chết trước; khoảng 60 lần chỉ còn quái đó và vẫn đánh.
- Bản mới bằng hoặc hơn trong cả 3 cặp, nhưng chênh 1 điểm: trong mức nhiễu. Bản cũ ở lượt 69 (tg 100) được 44 %.
- `farmsurvive` không còn làm hại, nhưng cũng không đưa tỉ lệ lên 70 %. Giới hạn vẫn là độ trễ so với người chơi khác
  (mục 12.4).

### 13.4 Quái sống mà không ra đòn (lượt 70–71)

- Lượt 70: 113 lần hồi sinh sống ≥ 300 ms mà không ra đòn; nhân vật dịch chuyển đi chờ con khác.
- **Lỗi khoá quái nhầm (đã sửa):** sau 8 đòn mà HP không giảm, quái bị bỏ 30 s (dành cho quái đánh không tới). Nhưng
  thua người khác 8 lần liền trên một con cũng đếm như vậy, vì quái chết chứ không giảm HP. Khoảng 10 % số lần không ra
  đòn ở lượt 69–70 rơi vào các lần khoá này. Giờ bộ đếm về 0 khi quái hồi sinh. Một đòn có exp cũng gỡ khoá: ở lượt 71,
  server bỏ qua 9 đòn trong 3 s rồi đòn thứ 10 hạ quái, nhưng con đó vẫn bị khoá 30 s.
- Trace `NOPICK <id>:<lý do>` khi không chọn được mục tiêu dù game có quái sống. Lượt 71: `mine` (quái của mình) 332,
  siêu quái bỏ qua vì `farmsuper` = 0 là 254, `blocked` 37 (2 lần khoá, đều là lỗi trên).
- Lượt 71 (tg 100, `farmsurvive` mới, 6,5 phút): trúng 69 % lần hồi sinh, 1,23 M/phút. Quái sống trung vị khoảng 1,4 s,
  so với 0,2–0,5 s ở lượt 70: lúc đó trong khu ít người đánh nhanh. Không so được trực tiếp với lượt 70.

## 14. Tàn sát v3 lần đầu (lượt 73, 2026-10-24 22:08–22:36, Vũ trụ 15, Đảo Balê, tg 100)

Thiết kế: [`tansat-v3-design.md`](tansat-v3-design.md). Cách đếm "trúng": lần hồi sinh mà exp server trả về được ghi
cho chính con quái đó (`verify.py`, `segrace.py`). Cách đếm phụ theo HP giảm sau gói của mình không dùng được ở khu
đông, vì đòn người khác rơi cùng khung hình.

Đầu lượt: 5 phút `farmhop` theo trần. Sau đó 3 cấu hình × 3 đoạn 2,5 phút, xen kẽ, cùng khu (khoảng 2 người):

| Cấu hình | Trúng | Không tính quái 5 | Trần đo được | Tiềm năng/phút |
|---|---|---|---|---|
| V2 (như cũ, `farmtelegap` 200) | 55 % | 62 % | 94 % | 925 k |
| V3 (`farmtag`, `farmsuper`, `farmtelegap` 400) | 60 % | 69 % | 93 % | 1 472 k |
| V3Q (V3 + `farmquick`) | 61 % | 71 % | 95 % | 1 377 k |

- **Quái 5 không bị đánh lần nào** (0 trên 157 lần hồi sinh, khoảng 1/7 số lần).
  - Nguyên nhân: `GameScr.isMeCanAttackMob` gọi `findCharInMap(mob.mobId)`, tức tìm người chơi có id bằng số thứ tự
    của quái. Trong khu có một người chơi id 5, nên quái 5 bị coi như người đó và bị bỏ (`NOPICK 5:noattack` 1 047 lần).
  - Đường đánh gốc (`doFire`) cũng từ chối quái này. Sửa (`d30cdc2`): `farmquick` tự kiểm tra quái, không dùng
    phép tìm theo id đó.
- `farmquick`: ra đòn → gói từ 49 ms xuống 0 ms. Nhưng RTT đo được tăng (152 → 200 ms), nên chỉ hơn V3 1–2 điểm.
- **Dịch chuyển qua lại:** quái đi lang thang ở client, nhân vật dịch chuyển lại mỗi đòn (310 ↔ 338). Sửa: với
  `farmquick`, đứng ở điểm hồi sinh cũng tính là trong tầm.
- **Quái HP = 1:** quái có HP 1/300 000 mà đòn của mình không làm giảm, bị khoá sau 8 đòn (`blocked` 83–106 lần ở V3,
  V3Q). Chưa rõ nguyên nhân.
- **`farmhop` theo trần:** khu 11, 3, 18 có trần 72–89 %, không khu nào tới 95 %, nên đổi qua lại 4 lần trong 5 phút.
- Máy ngủ khi chạy bằng pin làm hỏng lượt đầu (đoạn 150 s kéo dài 16–49 phút). Từ lượt này chạy dưới `caffeinate -i`.

### 14.1 Lượt 74 (2026-10-25 00:53–01:15, khu đông, sau bản sửa quái 5)

Đăng nhập: 93 lần thử trong khoảng 30 phút (server quá tải, thử lại 5 s). Sau 4 phút `farmhop`, xen kẽ V3Q, V2
3 cặp, cùng khu (khoảng 2 người nhưng đánh nhanh: trần đo được 50–68 %).

| Cặp | V2 | V3Q |
|---|---|---|
| 1 | 30 % | 33 % |
| 2 | 20 % | 43 % |
| 3 | 23 % | 47 % |
| tổng | 25 %, 436 k/phút | **40 %, 847 k/phút** |

- V3Q thắng cả 3 cặp: tỉ lệ trúng khoảng 1,6 lần, tiềm năng khoảng 1,9 lần.
- Quái 5 được đánh (16/53 lần hồi sinh). Lượt này không có người chơi id 5 trong khu, nên V2 cũng đánh được nó.
- Vẫn còn quái bị khoá vì 8 đòn không giảm HP (`NOPICK blocked` 251 lần ở V3Q).
- `farmhop` theo trần: khu 3 (69 %) → 19 → 4 (55 %) → 19 (91 % lúc đo). Sau đó khu 19 đông lên. Trần thay đổi theo
  người vào ra, nên một lần đo 60 s chưa đủ để giữ khu.

### 14.2 So với mục tiêu

| Khu | Mục tiêu | V2 | V3Q | Trần đo được |
|---|---|---|---|---|
| Ít người (lượt 73) | ≥ 95 % | 55 % (62 % không tính quái 5) | 61 % (71 %) | 93–95 % |
| Đông (lượt 74) | ≥ 80 % | 25 % | 40 % | 50–68 % |

Chưa đạt. Ở khu đông, trần đo được đã dưới 80 %, nên không chọn mục tiêu nào đạt được. Ở khu ít người còn cách trần
khoảng 24 điểm. Phần mất còn lại là thua đua dù đã bắn (lost-fired 20–30 % số lần hồi sinh) và quái bị khoá.

### 14.3 Lượt 75 (2026-10-25 01:28–01:48, sau bản sửa đổi khu và quái 1 HP)

Khu rất đông: trần đo được khoảng 50 %. Lý do là đoạn `farmhop` gặp boss "Ăn trộm" nên chuyển sang khu 19, và các đoạn
so sánh không đổi khu.

| Cặp | V2 | V3Q |
|---|---|---|
| 1 | 21 % | 24 % |
| 2 | 32 % | 30 % |
| 3 | 22 % | 31 % |
| tổng | 25 %, 364 k/phút | 28 %, 703 k/phút |

- Không còn quái bị khoá (`NOPICK blocked` 0, lượt 74 là 251).
- Ở khu trần 50 %, tỉ lệ trúng gần như bằng nhau, nhưng tiềm năng vẫn khoảng 1,9 lần.
- Đoạn `farmhop` trước đó (khu 11, 3, 9) trúng 45 %. Ở khu đông, chọn khu quan trọng hơn chọn quái.
- **`farmhop` bỏ khu tốt:**
  - Lượt 73: khu 3 trần 89 % → thử khu 18 (79 %) → quay về 3 → thử 11 (72 %) → quay về.
  - Lượt 74: khu 19 trần 91 % → thử khu 4 (55 %) → quay về.
  - Mỗi lần thử mất một phút ở khu kém hơn. Sửa: giữ khu khi trần ≥ 85 % (trước là 95 %).

### 14.4 Lượt 76 (2026-10-25 02:01–02:22): V3Q kèm `farmhop`, xen với V2

`farmhop` giữ khu từ trần 85 % (`d120c93`): khu 3 → 11 → 3 (85 %, ở lại) → 15. Khu 15 có trần 93–100 % và được giữ tới
hết lượt.

| Đoạn (300 s V3Q + hop, 150 s V2) | V3Q + hop | V2 (đứng ở khu V3Q vừa chọn) |
|---|---|---|
| 1 (khu 3, 11, 3) | 65 % | 73 % |
| 2 (khu 15, chết 3 lần) | 70 % | 71 % |
| 3 (khu 15) | **94 %** | 77 % |
| tổng | 75 %, 1 700 k/phút | 74 %, 1 351 k/phút |

- Ở khu ít người, đoạn 3 đạt **94 %**, sát mục tiêu 95 %.
- V2 cũng cao vì đứng ngay trong khu V3Q đã chọn, nên đây chưa phải so sánh công bằng giữa hai cấu hình.
- **Chết 4 lần trong 12 phút** ở khu 15, mỗi lần khoảng 45 s:
  - Khu ít người nên mọi quái đánh mình; HP mất 100–250 k mỗi 10 s.
  - Đậu được ăn ở 20 % (mỗi hạt khoảng 250 k) vẫn không kịp, 5 hạt mất trong 12 phút.
  - Sửa: khi HP mất trong 10 s qua, nếu mất thêm 2 lần như vậy, sẽ hết, thì ăn đậu ngay. Hết đậu thì đứng nghỉ xa quái.

### 14.5 Lượt 77 (2026-10-25 02:28–02:52): ăn đậu sớm

| Đoạn | V3Q + hop | V2 |
|---|---|---|
| 1 (khu 2, rồi 3) | 66 % | 56 % |
| 2 (khu 3) | 73 % | 46 % (nghỉ 31 lần hồi sinh) |
| 3 (khu 3, hết đậu) | 49 % (nghỉ 88 lần hồi sinh) | 62 % |
| tổng | **63 %, 1 207 k/phút** | 55 %, 668 k/phút |

- **Không chết lần nào** (lượt 76 chết 4 lần).
- **Đậu hết:** đầu lượt còn 2 hạt, cuối lượt 0 (lượt 76 đầu lượt có 9 hạt). Từ đoạn 3, không còn đậu nên nhân vật
  phải nghỉ.
- Nghỉ quá sớm: luật "mất thêm 2 lần như 10 s qua thì hết" cho nghỉ từ 61–74 % HP. HP hồi theo từng nấc (236 k đứng
  30 s rồi lên 279 k, rồi đầy), nên nhân vật đứng không gần nửa thời gian. Sửa: khi hết đậu, chỉ nghỉ khi mất thêm
  **một** lần như 10 s qua là còn dưới 10 %. Luật "2 lần" chỉ dùng để quyết định ăn đậu sớm.
- `farmhop`: khu 2 (93 %, 89 %, rồi 74 %) → khu 3, ở lại 18 phút với trần 86–97 %. Không còn đổi khu qua lại.

### 14.6 Lượt 78 (2026-10-25 02:55–03:16)

- Chỉ có đoạn đầu dùng được: V3Q + hop 70 %, V2 71 %. Nghỉ chiếm 17 lần hồi sinh, trước là 88. Không chết.
- Từ 03:02 game không nhận được byte nào trong 14 phút. HP và quái đứng yên, cho tới khi game báo "Máy chủ tắt hoặc
  mất sóng" lúc 03:16. Sửa: trong game mà 60 s không nhận được gì (`Session_ME.recvByteCount` không đổi) thì hook đóng
  kết nối, để manager tự đăng nhập lại ngay.
- `farmhop` rời khu 5 vì boss "Sói hẹc quyn", rồi khu 6 (94 %, 87 %, 84 %) → về 5.

### 14.7 Lượt 79 (2026-10-25 03:21–03:45)

- Chỉ chạy được 3 phút: V3Q + hop trúng **86 %** ở khu 2 (trần 97 %). Sau đó `farmhop` rời khu vì boss "Ở dơ", rồi mất
  kết nối lúc 03:25.
- Lần đăng nhập lại trong cùng slot làm game tự thoát ("slot 1 đã đóng"), nên không thử lại nữa và các đoạn sau trống.
  - Nguyên nhân: client gốc thoát khi `gameTick` > 10 000 khung và 20 s không bấm phím trong lúc đang ở màn đăng nhập
    (`GameCanvas.update`).
  - Ở tg 100 khung rất ngắn, nên sau vài phút trong game, lần đăng nhập lại nào cũng chạm luật này.
  - Sửa: hook giữ `GameCanvas.lastTimePress` luôn mới, vì manager điều khiển và không ai bấm phím.

### 14.8 Lượt 80 (2026-10-25 04:33–04:57)

- Lần chạy đầu (03:47) không đăng nhập được: danh sách 22 server game nhận về không có Vũ trụ 15, manager coi là lỗi
  không thử lại và đứng chờ 45 phút. Sửa (`ed5e4a5`): thử lại mỗi 5 phút, nạp lại game để lấy danh sách mới.
- Giờ đông (04:35–04:55): trần các khu 34–92 %, boss (Xinbatô, Ăn trộm) liên tục.

| Đoạn | V3Q + hop | V2 |
|---|---|---|
| 1 | 50 % | 25 % (nghỉ 67 lần hồi sinh) |
| 2 | 39 % | 33 % |
| 3 | 30 % | 55 % |
| tổng | 40 %, 924 k/phút | 37 %, 556 k/phút |

- Không chết. Lần mất kết nối nào cũng vào lại được (không còn "slot đã đóng").
- `farmhop` đổi khu 12 lần trong 20 phút: khu nào cũng dưới 85 %, nên phút nào cũng thử một khu mới, và một nửa số lần
  khu mới kém hơn. Sửa: thử khu chưa đo tối đa 3 phút một lần; giữa các lần thử chỉ quay về khu đã đo tốt hơn
  10 điểm.

### 14.9 Lượt 81 (2026-10-25 04:59–05:23): thử khu mới tối đa 3 phút một lần

| Đoạn | V3Q + hop | V2 |
|---|---|---|
| 1 | 54 % | 60 % |
| 2 (nghỉ 38 lần hồi sinh) | 45 % | 66 % |
| 3 (khu 3, trần khoảng 92 %) | **65 %** | 43 % |
| tổng | 56 %, 990 k/phút | 56 %, 814 k/phút |

- `farmhop` đổi khu 4 lần, giữ khu 3 suốt 8 phút cuối.
- Không chết, mất kết nối một lần và vào lại sau 1 phút.
- **Vì sao V3Q còn cách trần khoảng 30 điểm (đoạn 3):**
  - Những lần trúng: đòn đầu gửi đi 4–19 ms sau khi quái sống.
  - Những lần đã bắn mà thua: đòn đầu gửi đi trung vị 222 ms sau khi quái sống.
  - Tức là quái hồi sinh đúng lúc nhân vật đang bận con khác, vì mỗi đòn phải chờ cả hồi chiêu (Liên hoàn
    khoảng 360 ms) lẫn khoảng cách dịch chuyển (400 ms).
- Thử tiếp (lượt 82): V3F = V3Q với `farmtelegap` 200 và `farmskill1` = "17,3,2". Skill có hồi chiêu riêng, nên khi
  Liên hoàn đang hồi thì đánh bằng skill khác. Với `farmquick`, đổi skill rồi đánh ngay ở khung hình kế tiếp.

### 14.10 Lượt 82 (2026-10-25 05:26–05:47): V3F (`farmtelegap` 200, skill 17, 3, 2) và V3Q

Khu đông. Những lần đã bắn mà thua: đòn đầu gửi đi 4–5 ms sau khi quái sống, tức thua vì đường truyền, không phải vì
bận con khác.

| | V3Q | V3F |
|---|---|---|
| trúng | **36 %** | 32 % |
| tiềm năng/phút | **649 k** | 505 k |
| khoảng giữa 2 đòn (trung vị) | 613–1 068 ms | 152–155 ms |
| đòn phí mỗi phút | 39 | 100 |

- V3F bắn nhiều gấp khoảng 3 lần nhưng phần lớn đòn bằng skill 3 và 2 không có exp. Kết luận: không dùng nhiều skill
  xoay vòng. `farmskill1` giữ "17".
- Lượt sau thử riêng `farmtelegap` 200 với một skill (V3G).

### 14.11 Lượt 83 (2026-10-25 05:48–06:09): `farmtelegap` 200 (V3G) và 400 (V3Q)

Các đoạn so sánh rơi vào khu có người hạ quái rất nhanh: V3Q 10 %, V3G 7 %. Đoạn `farmhop` trước đó, ở các khu khác,
được 38 %. `farmtelegap` 200 không hơn 400. Giữ 400.

## 15. Cấu hình khuyến nghị sau lượt 73–83

Cho farm có TDLT, nhân vật Namek, Đảo Balê. Các tuỳ chọn ngoài cơ chế người dùng đã chấp nhận ngày 2026-10-24.

| Key | Giá trị | Lý do |
|---|---|---|
| `tg` | 100 | ra đòn → gói 49 ms (tg 90: 140–175 ms) |
| `farmquick` | 1 | bỏ animation; đánh được quái bị client gốc giấu (quái 5, lượt 73) |
| `farmtag` | 1 | chạm mỗi quái mới trước; khu ít người 86–94 % (lượt 76, 79) |
| `farmsuper` | 1 | siêu quái khoảng 7 % số lần hồi sinh |
| `farmtelegap` | 400 | 200 không hơn (lượt 83) |
| `farmhop` | 1 | chọn khu theo trần: lợi nhất ở giờ đông |
| `farmskill1` | 17 | xoay 3 skill làm kém đi (lượt 82) |
| `farmfast`, `farmsurvive`, `farmprepos` | 1 | như trước |

Kết quả so với V2 (mặc định cũ, tg 100):

| Lượt | Khu | V2 | V3 |
|---|---|---|---|
| 74 | đông, trần 50–68 % | 25 % | 40 % |
| 76, 79 | ít người, trần 93–100 % | 71–77 % | 86–94 % (đoạn tốt nhất) |
| 73–81, cả lượt | lẫn lộn | 25–74 % | 28–75 % |

- **Tiềm năng/phút của V3 gấp 1,2–1,9 lần V2 trong mọi lượt.**
- Giới hạn còn lại không thuộc thuật toán:
  - **Đường truyền:** ở khu đông, những lần đã bắn mà thua đều gửi đòn đầu 4–5 ms sau khi quái sống.
  - **Người trong khu:** trần thay đổi theo người vào ra, có lúc dưới 50 %.
- Mục tiêu 80 % ở khu đông không đạt được ở phía client. Mục tiêu 95 % ở khu ít người đạt sát (94 %) khi `farmhop`
  tìm được khu trần ≥ 93 %.

## 16. Sửa client: tắt Nagle, gửi gói một lần, `dbq` (lượt 85, 2026-10-25 06:47–07:10)

Bản client có `cea773d` (TCP_NODELAY) và `9bb17bd` (mỗi gói một lần ghi, gửi ngay khi hàng đợi trống, sửa
`isMeCanAttackMob` và quái chết 1 HP). Chưa có bản rút gọn setting (`61c000d`).

**Gửi → exp (RTT đo được):**

| | p10 | p25 | trung vị | p75 | p90 |
|---|---|---|---|---|---|
| lượt 81, 83 | 69–77 | 99–100 | 118–129 | 169–183 | 206–238 |
| lượt 85 | **50** | **65** | **100** | **114** | 244 |

- Trung vị giảm khoảng 20–30 ms, p25 khoảng 35 ms. p90 không đổi: phần đuôi là phía server.

**Khu đông** (quái sống trung vị 103 ms, chỉ 56 % sống quá 100 ms):

| Đoạn | V3Q | V3D (V3Q + `dbq`) |
|---|---|---|
| tổng | 48 %, 1 021 k/phút | 50 %, 758 k/phút |
| đoạn `farmhop` trước đó | 59 % (khu khác) | |

- Trúng 48 % ở khu có trung vị đời quái 103 ms. Lượt 70 (lead khoảng 205 ms) ở khu tương tự chỉ được 40–43 %.
- `dbq` không làm khác tỉ lệ trúng (50 % so với 48 %, trong mức nhiễu). Tiềm năng thấp hơn ở các đoạn của nó vì có ít
  lần hồi sinh hơn (80, 67 so với 113–128), do người trong khu. `dbq` là tính năng hiển thị (quái đứng yên) chứ không
  phải để tăng tỉ lệ trúng.

## 17. Step86: bản setting rút gọn (61c000d), Đảo Balê, Vũ trụ 15 (2026-10-25)

Hai nhóm xen kẽ, 3 đoạn mỗi nhóm: `NEW` (`farmhop=1`, `farmsuper=1`, skill 17, tg 100, TDLT) và `NOHOP` (cùng, `farmhop=0`).

| | phút | TN/phút | trúng/phút | tag/phút | đòn phí/phút |
|---|---|---|---|---|---|
| NEW | 5,9 | 1 113 k | 37,6 | 33,0 | 31,3 |
| NOHOP | 4,5 | 1 001 k | 36,3 | 31,7 | 40,1 |

- Từng đoạn dao động 338 k tới 1 458 k trong cùng một nhóm: chênh 11 % giữa hai nhóm nằm trong nhiễu, chưa kết luận được `farmhop`.
- Bản rút gọn chạy đúng: dịch chuyển, đánh nhanh và đổi khu (khu 11 → 0, trần 81 %) hoạt động không cần setting cũ; không có lỗi.
- Đòn phí ít hơn khi đổi khu (31 so với 40 mỗi phút).

## 18. Step87: chờ sau hồi chiêu 0 / 30 / 60 ms (2026-10-25)

Một lần đăng nhập, khu 14 (Đảo Balê, Vũ trụ 15), `farmhop=0`, 3 đoạn 150 s mỗi nhóm xen kẽ. Biên tạm `farmqm` chỉ có trong bản build đo, không nằm trong repo.

| chờ | TN/phút | trúng/phút | đòn phí/phút |
|---|---|---|---|
| 0 ms | 896 k | 27,3 | 26,4 |
| 30 ms (hiện tại) | 1 253 k | 36,2 | 21,1 |
| 60 ms | 1 142 k | 32,0 | 26,2 |

- Từng đoạn dao động nhiều (608 k tới 1 790 k), nhưng 0 ms thấp nhất ở 2 trong 3 đoạn và có nhiều đòn phí hơn: hợp với giả thuyết server bỏ đòn tới sớm quá dung sai.
- 60 ms không hơn 30 ms. Giữ `QUICK_MARGIN_MS` = 30.

## 19. Strategy mix: số liệu từ trace s86 + s87, và việc nên làm tiếp (2026-10-25)

Dữ liệu: trace của s86 và s87 (khu 14 và 11, Đảo Balê, Vũ trụ 15), khoảng 2 400 lần hồi sinh, 2 500 đòn ra, 1 400 lần
server trả exp. Script: `tools/bench/spawnpts.py`, `firewin.py`, `expperhit.py`, `respawn.py` (chạy trên file log của
`runbench.sh`).

### 19.1 Số đo

| Việc | Số đo | Kết luận |
|---|---|---|
| Vị trí quái | 7–8 điểm sinh, cách nhau 103–300 px; trong 100 px quanh một điểm chỉ có 1 điểm sinh khác (tối đa 2 ở 150 px) | không có "điểm đứng phủ nhiều chỗ sinh" cho skill cận chiến |
| Exp mỗi đòn | thân đòn có sát thương ≥ 150 k: trung vị 46–48 k bất kể sát thương (250 k hay 150 k); sát thương 60 k → 16 k; 20 k → 7 k | exp mỗi đòn bão hoà ở khoảng 48 k, chỉ đòn lên quái còn ít máu mới ít |
| Đòn thưởng | 9 % số đòn trả 200–250 k (gấp 5), chiếm 34 % tổng exp; xảy ra đều với mọi quái, mọi mức máu, đòn đầu hay sau | giống thưởng ngẫu nhiên theo đòn, không điều khiển được; tổng exp tỉ lệ số đòn trúng |
| Giá trị một lần hồi sinh | đòn đầu ≈ 48 k, đòn sau khi quái còn 12 % máu ≈ 10 k | thắng đòn đầu là phần chính |
| Đòn trúng theo tuổi quái lúc ra đòn | quái mới (< 50 ms): 62 % và 76 % (hai khu); 150–400 ms: 17–41 % | phản ứng ngay vẫn là việc quyết định |
| Hồi sinh | chết → sống lại: trung vị 5,6 s, độ lệch khoảng 0,4 s (50 % ở 5,3–5,9 s), không theo nhịp 1 s hay 5 s | không đoán được giờ sống lại tới vài chục ms; số 430–1 070 ms ở mục 12 là bề rộng dao động, không phải thời gian |
| Nhịp ra đòn | giữa hai đòn: p10 375 ms (hồi chiêu), trung vị 378–863 ms | khu ít người: slot đòn không thiếu (58 đòn/phút trên 159 chỗ), quái mới là chỗ nghẽn |
| Gửi → exp | cụm nhọn ở 50–60 ms và 100–110 ms (137 và 276 trong 1 400), cách nhau khoảng 50 ms | server xử lý đòn theo nhịp khoảng 50 ms; đòn tới sau mốc nhịp bị xử lý ở nhịp sau, chậm thêm 50 ms |
| Thua cuộc đua | 62 % số lần hồi sinh trúng ở khu ít người; phần còn lại thua người có độ trễ thấp hơn | không còn gì để chọn lịch: mọi đòn mới đều đã gửi sau 4–5 ms |

### 19.2 Việc bỏ

- **Đứng ở điểm phủ nhiều chỗ sinh:** không có điểm như vậy (trên). Dịch chuyển và ra đòn đi chung một lượt (TELE và FIRE
  cách nhau 3 ms), đứng sẵn không làm đòn tới sớm hơn.
- **Đứng cách quái rảnh hơn 100 px:** `deaths` = 0 trong s86 và s87; nhân vật có hút máu. Là việc của `farmrest`
  (setting), không phải của thuật toán.
- **Nhiều slot cùng khu:** exp tính cho từng tài khoản, hai slot chia nhau quái. Chỉ nên đảm bảo hai slot của mình
  không vào cùng một khu (kiểm `ZoneKeeper`).
- **Bắn đoán trước giờ hồi sinh:** độ lệch 0,4 s, cái giá là cả một hồi chiêu 378 ms cho mỗi phát; không đáng.
- **Chọn khu theo giờ:** đoạn của cùng một nhóm, cùng giờ dao động 4–5 lần (249 k → 1 358 k); số người trong khu 2–4 ở
  mọi giờ từ 22:00 đến 07:00. Khu quyết định, giờ không. `farmhop` theo trần đo được đã làm việc này.

### 19.3 Còn lại, theo thứ tự đáng làm

1. **Nhịp 50 ms của server:** nếu đúng, thêm hoặc bớt 10–20 ms độ trễ có thể chuyển nhiều đòn từ cụm 100 ms về cụm 50 ms,
   tức tới trước người khác một nhịp. Thử: (a) đo tỉ lệ cụm 50 ms theo kiểu kết nối (Wi-Fi, mạng dây, VPS gần server) bằng
   `firewin.py`/bench; (b) thêm vào trace thời điểm gói tới từng nhịp. Là việc ngoài mã client (đường truyền), cần bạn quyết.
2. **Skill tầm xa không cần dịch chuyển:** bớt một gói move trước mỗi đòn và nhẹ tay hơn với server; chưa đo được vì chưa
   biết `dx`, `dy` của skill 17 và của các skill khác. Thêm `reach=dx,dy` vào dòng `FIRE`, rồi đo.
3. **Khu đông (trần < 85 %):** chọn khu theo `trúng/phút` đo được sau mỗi 60 s đã có; thêm nhớ trần từng khu qua các lần
   đăng nhập (trí nhớ 10 phút hiện chỉ trong một phiên).
4. **Sửa tài liệu cũ:** mục 12 và `tansat-v3-design.md` mục 2.1 ghi thời gian hồi sinh 430–1 070 ms; đúng là độ lệch của
   thời gian hồi sinh trung vị 5,6 s.

## 20. s90: thuật toán mới và cũ trên Vũ trụ 4 (2026-10-26)

Tài khoản Vũ trụ 4, map 93, một mình trong khu, TDLT, tg 100, skill 4 (tầm 42 × 18), quái 250 k máu, đòn của mình
khoảng 28–60 k (5–9 đòn một con). Xen kẽ 4 cặp × 150 s, cùng một lần đăng nhập.

| | TN/phút | trúng/phút | đòn phí/phút | chết |
|---|---|---|---|---|
| NEW (chạm trước + chọn đòn trả nhiều nhất) | 282 k | 39,9 | 54,4 | mỗi đoạn |
| OLD (đánh tới chết) | 706 k | 79,8 | 42,3 | không |

- Exp mỗi đòn cũng bão hoà ở đây: khoảng 10 k cho mọi đòn từ 20 k sát thương trở lên. Thước đo vẫn là số đòn được trả.
- Một mình trong khu, chạm trước làm hỏng: mỗi đòn một con khác, dịch chuyển liên tục (400 ms mỗi lần), quái bị chạm
  đều đánh lại nên chết mỗi đoạn, và số đòn trúng giảm một nửa.
- Sửa (cùng commit với mục này): chỉ chạm trước khi có người khác đánh quái trong khu trong 10 s gần nhất; một mình thì
  giữ mục tiêu tới khi chết như bản cũ. Chưa đo lại; cần một lượt ở khu đông (Vũ trụ 15) để kiểm phần chạm trước.

## 21. Đường đi của một đòn: client tới lúc server chấp nhận (s90 OLD, Vũ trụ 4, 2026-10-26)

Theo lõi Tàn sát (MODS.md mục 0): đánh chết quái rồi mới đổi mục tiêu, giảm mọi trễ cho tới lúc server chấp nhận gói
đánh. Script: `tools/bench` (scratch `pipe.py`, `real.py`, `miss.py`).

| Đoạn | Số đo | Kết luận |
|---|---|---|
| Hai đòn liền trên cùng quái | 531 ms (p10 529, p90 534) | đúng hồi chiêu 500 ms + 30 ms chờ: client không trễ thêm |
| Hai đòn qua lần đổi mục tiêu | 531 ms (p10 529, p90 535) | đổi mục tiêu không tốn thời gian |
| Đòn hạ → client thấy quái chết | p50 245 ms, p90 462 ms | luôn trước khi hết hồi chiêu; 0 gói đánh vào quái đã chết |
| Gửi → exp | p10 54, p50 208, p90 445 ms | server Vũ trụ 4 xử lý chậm và lệch nhiều |
| Gói đánh được trả exp | 761 / 1 105 (68 %) | phần mất lớn nhất |

Gói không được trả exp (344):

- **235: server từ chối vì tới sớm.** Ngay sau đó server gửi `UPDATE_COOLDOWN` (Controller) kèm thời gian hồi chiêu
  còn lại. Lệch xảy ra khi đòn trước bị server xử lý trễ: gửi đòn sau < 150 ms sau khi thấy đòn trước được trả thì chỉ
  34 % được nhận, ≥ 250 ms thì 66–71 %.
- **105: quái đã chết trước khi đòn tới** (đệ tử đánh cùng quái, 80–95 k mỗi đòn, gấp ba sát thương của mình).
- Trước đây trace đếm `UPDATE_COOLDOWN` như một đòn (lastTimeUseThisSkill đổi): sửa, giờ là dòng `CDSYNC left=` và
  cột `farm.cdsync`. Sát thương của mình giờ lấy từ HP giảm cùng khung với exp (trước đây lẫn đòn của đệ).

Việc tiếp theo (chưa làm): cho đòn sau chờ theo lúc server xử lý đòn trước
(`max(gửi trước + hồi chiêu + 30, thấy đòn trước được trả + hồi chiêu − khoảng 100)`), dùng `CDSYNC left` để hiệu chỉnh;
chỉ được chờ lâu hơn client gốc, không bao giờ sớm hơn. Đo xen kẽ trên Vũ trụ 4.

## 22. s91: chờ theo nhịp server (Vũ trụ 4, 2026-10-26)

Một lần đăng nhập, map 93, TDLT, tg 100, skill 4 (hồi chiêu 500 ms), xen kẽ 3 nhóm × 3 đoạn 150 s. Đòn sau chờ thêm tới
`lúc thấy exp đòn trước + hồi chiêu − X`.

| Nhóm | TN/phút | gói được trả exp | trúng/phút | đòn phí/phút |
|---|---|---|---|---|
| M30 (không chờ thêm) | 520 k | 65 % | 74,0 | 39,3 |
| G250 (X = 250 ms) | 661 k | 80 % | 86,1 | 20,8 |
| G100 (X = 100 ms) | 722 k | 90 % | 89,8 | 9,8 |

- G100 hơn M30 39 % tiềm năng, ở cả 3 đoạn (650–800 k so với 482–581 k). Chốt X = 100 ms trong code.
- Gửi ít gói hơn (755 so với 819) mà trúng nhiều hơn: gói tới sớm bị server bỏ làm mất cả một nhịp hồi chiêu.
- `CDSYNC` (server gửi lại hồi chiêu còn lại) khoảng 90 lần mỗi nhóm, như nhau: không chỉ đi sau gói bị từ chối như mục
  21 đoán. Phần mất do quái chết trước (đệ đánh cùng) vẫn còn.
- Còn thử: X = 50 và 0 ms.

## 23. s92: X = 100, 50, 0 ms (Vũ trụ 4, 2026-10-26)

Cùng điều kiện mục 22, 3 nhóm × 3 đoạn 150 s.

| Nhóm | TN/phút | gói được trả exp | trúng/phút | đòn phí/phút | lần hạ quái/phút |
|---|---|---|---|---|---|
| G100 | 731 k | 89 % | 89,0 | 10,6 | 23,7 |
| G50 | 726 k | 93 % | 90,9 | 7,8 | 28,2 |
| G0 | 710 k | 94 % | 91,6 | 5,1 | 30,2 |

- Tiềm năng như nhau trong mức nhiễu (từng đoạn 553–954 k ở mọi nhóm). Số đòn trúng và lần hạ quái tăng nhẹ khi X
  nhỏ, đòn phí giảm. Đã tới ngưỡng: giữ X = 100 ms trong code.
- Trần lý thuyết với hồi chiêu 500 ms là 113 đòn/phút; còn khoảng 20 % là thời gian chờ server và quái do đệ hạ trước.

## 24. s93: đệ tử Bảo vệ và Tấn công (Vũ trụ 4, 2026-10-26) — không kết luận được

Chờ theo nhịp server 100 ms, xen kẽ 4 cặp × 150 s. Từ 03:05 có 2 người lạ vào map, nhân vật bị chuyển sang khu 4 (engine
không đổi khu: không có `STATE zone`, `farmhop` tắt), rồi chết 14 lần trong 15 phút, HP tối đa từ 412 k xuống 244 k.
Chỉ đo được 3,2 phút (DEF) và 3,5 phút (ATK).

| Nhóm | TN/phút | trúng/phút | đòn phí/phút |
|---|---|---|---|
| DEF (Bảo vệ) | 483 k | 86,2 | 8,5 |
| ATK (Tấn công) | 387 k | 79,1 | 16,0 |

- Cặp sạch duy nhất (trước 03:05, khu 0): DEF 567 k, ATK 459 k.
- Ở cả hai chế độ đệ vẫn đánh quái (59 và 33 lần HP giảm cỡ đòn của đệ): Bảo vệ không làm đệ đứng yên.
- Cần chạy lại khi khu yên.

## 25. s94: một skill hay đổi skill (Vũ trụ 4, 2026-10-26) — bỏ

Nhân vật vào game đã chết, 10 phút đầu ở nhà; 2 cặp đo được ở map 92 (MULTI 664/600 k, SINGLE 642/437 k), không kết
luận được. Người dùng chốt: Tàn sát dùng một skill (người chơi thường chỉ đặt một skill), nên bỏ việc tự đổi skill;
giữ trace `SKILLS` và sửa lỗi đếm đổi skill là một lần ra đòn.

## 26. s95: bản cuối, một skill (Vũ trụ 4, map 92, 2026-10-26)

Commit `125531e`: đánh chết quái mới đổi mục tiêu, gửi đòn ngay khi hết hồi chiêu + 30 ms, chờ theo nhịp server 100 ms,
bỏ quái chết ngay. Skill 4 (hồi chiêu 500 ms), TDLT, tg 100, không đổi khu, 6 đoạn × 150 s, khoảng 3 người trong khu.

| Số đo | Giá trị |
|---|---|
| TN/phút | 676 k (từng đoạn 495–803 k, ba đoạn sau 775–803 k) |
| gói đánh được trả exp | 1 187 / 1 316 (90 %) |
| trúng/phút | 80,7 |
| đòn phí/phút | 9,3 |
| khoảng gửi hai đòn | p10 531, p50 600, p90 727 ms |
| chết | 0 |

- Gói không được trả: 73 vì quái đã chết trước khi đòn tới (đệ hoặc người khác hạ), 56 vì tới sớm.
- Map khác s91/s92 (map 93, một mình): chỉ so tương đối. Tỉ lệ gói được nhận giữ ở 90 % như G100 ở s91/s92.

## 27. s96: client 2.5.2 và sàn 500 ms giữa hai gói đánh (Vũ trụ 4, map 92, 2026-10-31)

Commit `525b99d`: như s95, thêm `MIN_ATTACK_GAP_MS` 500 (sàn của client PC 2.5.2, `v252.md` mục 6); lần đầu đăng nhập
bằng giao thức 2.5.2 (mã build + `"2.5.2"`), vào game ngay lần thử đầu. Cùng cấu hình s95, 6 đoạn × 150 s; đo được 5
đoạn (7,3 phút) vì đoạn cuối nhân vật chết khi có boss trong map.

| Số đo | s96 | s95 |
|---|---|---|
| TN/phút | 672 k (từng đoạn 515–840 k) | 676 k |
| gói đánh được trả exp | 1 386 / 1 432 (96,8 %) | 90 % |
| trúng/phút | 91,8 | 80,7 |
| đòn phí/phút | 2,9 | 9,3 |
| khoảng gửi hai đòn | p10 532, p50 601, p90 727 ms | 531 / 600 / 727 |
| chết | 1 (boss) | 0 |

- Skill 4 hồi chiêu 500 ms nên sàn gần như không chặn đòn nào (khoảng gửi giống s95); TN/phút ngang s95. Tỉ lệ trả
  cao hơn và ít đòn phí hơn là do khu (khoảng 5 người, có boss), không do sàn.
- Khu đổi 0 → 2 → 3 trong lúc chạy dù `farmhop=0`; engine không ghi lần đổi khu nào. Như s93: chưa rõ ai đổi.

### s97: chạy lại s96 (Vũ trụ 4, map 92, khu 0, 2026-10-31)

Khu đổi và lần chết ở s96 là do người dùng tự tránh boss Super Black Goku, nên đo lại cùng cấu hình: 6 đoạn × 150 s
(9 phút), khoảng 3 người trong khu, không boss, không chết, không đổi khu.

| Số đo | s97 | s96 | s95 |
|---|---|---|---|
| TN/phút | 588 k (từng đoạn 522–686 k) | 672 k | 676 k |
| trúng/phút | 95,1 | 91,8 | 80,7 |
| đòn phí/phút | 0,8 | 2,9 | 9,3 |
| khoảng gửi hai đòn | p10 539, p50 601, p90 723 ms; không khoảng nào < 500 | 532 / 601 / 727 | 531 / 600 / 727 |
| exp mỗi đòn: trung vị / trung bình | 11,3 k / 11,9 k | 11,1 k / 14,6 k | |
| đòn trả lớn (> 20 k) | 5,2 % số đòn, 21 % tổng exp | 11,2 %, 41 % | |

- Số đòn trúng mỗi phút cao nhất từ trước tới giờ, gần như không đòn phí; sàn 500 ms không làm chậm skill 4.
- TN/phút thấp hơn s96 chỉ vì ít đòn trả lớn ngẫu nhiên (mục 1.2 `tansat-audit.md`: không điều khiển được); exp trung
  vị mỗi đòn như nhau.

## 28. s99: có và không có sàn 500 ms, xen kẽ (Vũ trụ 4, map 93, Xên con cấp 2, 2026-10-31)

Hỏi lại vì s96 có thể trùng sự kiện x3 tiềm năng: một lần đăng nhập, xen kẽ OLD (không sàn) và NEW (sàn 500 ms) bằng khoá
tạm `farmgap` chỉ có trong jar bench. Map 93 khu 0, chỉ đánh mẫu 59 (250 k máu), gần như một mình (0,1 người), skill 4,
TDLT, tg 100. Dừng sớm vì server bảo trì: đo được 3 đoạn OLD và 4 đoạn NEW × 150 s; đoạn OLD thứ tư (0,3 phút, nhân
vật về 0 HP lúc bảo trì) bỏ. (s98 trước đó bỏ: nhân vật bị đánh chết về nhà.)

| Số đo | OLD | NEW |
|---|---|---|
| TN/phút | 592 k (539, 555, 683) | 632 k (659, 674, 661, 534) |
| trúng/phút | 94,6 | 95,6 |
| đòn phí/phút | 3,7 | 0,3 |
| khoảng gửi < 500 ms mỗi đoạn | 4–6 (ngắn nhất 150 ms) | 0 (ngắn nhất 518 ms) |
| exp mỗi đòn: trung vị / đòn > 20 k | 12,3 k / 4,9 % | 12,1 k / 5,3 % |

- Bản cũ có lỗi thật: khoảng 100 ms sau khi gửi, server gửi `UPDATE_COOLDOWN` với `left=0` (trace `CDSYNC left=0
  sinceSent≈100`), client coi skill đã hồi và Tàn sát gửi tiếp sau 150 ms; server bỏ đòn đó. Sàn 500 ms chặn đúng trường
  hợp này: đòn phí từ 3,7 xuống 0,3 mỗi phút.
- TN/phút chênh +7 % nghiêng về NEW nhưng lệch giữa các đoạn (534–683 k) lớn hơn chênh lệch: chỉ chắc phần đòn phí.
- Exp mỗi đòn hai nhóm như nhau, tỉ lệ đòn lớn 5 % như s97: không còn sự kiện x3 trong lần đo này. TN/phút cao ở s95–s96
  (11 % đòn lớn ở s96) nhiều khả năng do sự kiện.

## 29. s101: kiểm tra lại sau khi dựng lại các nhóm mod (Vũ trụ 4, map 93, Xên con cấp 2, 2026-10-31)

Mục đích: đảm bảo lõi Tàn sát không đổi sau các thay đổi ở `enhance-plan.md` (bỏ `farmrest` vốn mặc định tắt; thêm ngưỡng HP, danh
sách nhặt, Auto skill, đều chỉ chạy khi nhóm đặt). Cấu hình như s99 NEW: `farm=1`, `farmmobs=59`, `tg=100`, gần như một mình
(0,1 người), một đoạn 8,8 phút.

| Số đo | s99 NEW | s101 |
|---|---|---|
| TN/phút | 632 k (534–683 k mỗi đoạn) | 547 k |
| trúng/phút | 95,6 | 95,3 |
| đòn phí/phút | 0,3 | 0,5 |
| exp mỗi đòn: trung vị | 12,1 k | 12,1 k |
| đòn trả lớn (> 20 k) | 5,3 % | 1,9 % |

- Nhịp ra đòn, số đòn trúng, exp mỗi đòn như cũ: lõi Tàn sát giữ nguyên.
- TN/phút thấp hơn chỉ do ít đòn trả lớn ngẫu nhiên (như s97, mục 27).
- Lịch sử nhặt ghi 25 lần nhặt server xác nhận trong lượt (`picks.csv`).
- Hành trang lưới (ảnh chụp cuối lượt): 4 cột ở bề rộng bảng mặc định, đầu bảng "Hành trang 11/20". Icon chưa tải hiện chấm như
  client gốc và hiện ra khi game tải xong.

## 30. s106: đổi khu A (trần khu + hết quái) và B (chỉ khi hết quái, sang khu ít người) (Vũ trụ 15, Đảo Balê, 2026-10-31)

Yêu cầu của người dùng: "tự động đổi sang khu ít người khi hết quái". Hai nhánh, chạy xen kẽ, mỗi nhánh 2 đoạn 5 phút.
Cấu hình: `farm=1`, `farmhop=1`, `farmsuper=1`, `tg=100`. Nhánh B bật bằng khoá tạm `farmhopb`, chỉ có trong jar bench.
Tài khoản block 3, vào khu 17.

| đoạn | khu | TN/phút | trúng/phút | đòn phí/phút | người |
|---|---|---|---|---|---|
| A1 | 17 → 15 | 663 k | 21,1 | 25,6 | 4,5 |
| B1 | 15 | 2 048 k | 48,8 | 19,0 | 5,0 |
| A2 | 15 | 2 595 k | 59,8 | 10,2 | 4,1 |
| B2 | 15 | 2 543 k | 60,5 | 9,8 | 3,9 |

- Hai đoạn sau, cùng khu 15: A và B ngang nhau (2 595 k và 2 543 k). A1 thấp vì bắt đầu ở khu 17 (trần 65 %) rồi mới
  sang khu 15.
- Nhánh A còn thử sang khu 0 (trần 80 % < 85 %), nhưng khu 0 không cho vào. Server không báo gì cho 38 lần xin trong s105.
  Bản sửa: một khu từ chối 2 lần thì bỏ và né 3 phút. Vì vậy nhân vật không kẹt mà ở lại khu 15.
- Kết luận: không có bằng chứng B hơn A. Giữ A. A đã gồm "hết quái thì sang khu ít người nhất" (45 s không còn quái sống),
  thêm phần chọn khu theo trần đã đo ở mục 10.
- s105 (bản chưa sửa) cho thấy lỗi kẹt: hết quái, xin khu 0 mãi, nhân vật đứng yên khoảng 4 phút.
