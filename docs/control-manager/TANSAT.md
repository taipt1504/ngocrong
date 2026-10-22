# Tàn sát v2: tối ưu đánh quái và kết hợp TDLT (thiết kế)

Trạng thái: **bản đầu đã implement** (`src/dragonboy250/manager/nro/hook/farm/FarmEngine.java`, `FarmPlanner.java`). Một tính năng trong catalog nhóm mod ([`MODS.md`](MODS.md)), key `farm` (+ `farmtele`, `farmsuper`; bán kính dùng `kts`).

**Khác thiết kế dưới đây, sau khi chạy thật:**
- Engine không tự đi tới quái: chỉ đặt mục tiêu và skill, rồi bật auto-fire của client gốc (`doDoubleClickToObj` → `GameScr.auto`). `doFire` gốc tự đi tới `dx - 20` và đánh theo nhịp gốc. Engine chỉ tự đi khi chờ quái hồi sinh và khi nhặt đồ.
- Client gốc tự chuyển focus sang quái gần nhất (`Char.searchFocus`). Engine nhận lựa chọn đó khi quái hợp lệ thay vì giành lại (giành lại làm huỷ bước đi).
- Luôn bỏ `charFocus`: nếu focus rơi vào người chơi, auto-fire gốc gửi gói đánh người (`-60`); đã thấy khi chạy thử, đã chặn.
- Quái mà auto-fire gốc bỏ liên tục (trần chắn, ngoài tầm) bị bỏ qua 30 s.
- Skill: chọn **một** skill có sát thương/giây bền vững tốt nhất, không đổi theo hồi chiêu (mỗi lần đổi gửi gói chọn skill và tắt auto-fire).
- "Quái bị tranh" đoán theo HP giảm khi mình không đánh; "đã tham gia giết" chỉ tính khi HP giảm ngay sau đòn của mình; "rơi đồ của mình" đếm đồ rơi có chủ là mình (người kết liễu nhận đồ).
- Ăn đậu khi HP hoặc KI ≤ 20 % qua `doUseHP` gốc (như vòng TDLT), giữ cooldown 10 s của game.

**Chạy thử** (tài khoản test, Vũ trụ 4, map Thành phố phía nam khu 0, rất đông người, 3 lần × ~70 s): 31 đòn gửi đi (`54`), tham gia giết 12 quái, 0 gói đánh người, 8 gói chọn skill; rơi đồ của mình 0 vì người khác kết liễu trước. Khu đông người: đã thêm chọn khu vắng (`ZoneKeeper`).

**So sánh (phương án b).** Tài khoản test chưa có TDLT (item 521) và chỉ có 2 ngọc, nên không chạy được vòng tự đánh TDLT gốc. Mốc so sánh dùng tự đánh gốc của client không có TDLT (bấm đánh hai lần → `GameScr.auto`, focus quái gần nhất của game; key `ak`), cùng tài khoản, cùng map Rừng nấm, mỗi bên 150 s, đổi nhóm ngay khi đang trong game:

| | Đòn đánh (`54`) | Đồ rơi của mình | Gói đánh người | Gói chọn skill |
|---|---|---|---|---|
| Tự đánh gốc | 28 | 4 | 0 | 0 |
| Tàn sát v2 | 121 | 17 | 0 | 0 |

Tàn sát v2 ≈ 4,3 lần số đòn và ≈ 4,25 lần số lần rơi đồ của mình. Tự đánh gốc còn đi lạc sang map bên (Thung lũng tre). Một lần đo, một map; cần đo thêm ở map khác và so với vòng TDLT khi có item 521.

Bằng chứng (đọc source, kèm `file:line`; số liệu server lấy từ source private server nên ghi rõ nguồn):
[`research/tansat-combat.md`](research/tansat-combat.md), [`research/tansat-tdlt-drops.md`](research/tansat-tdlt-drops.md), [`research/f01-f22.md`](research/f01-f22.md) (F13–F17).

## 1. Mục tiêu và thước đo

Mục tiêu: **nhiều item rơi cho mình nhất mỗi giờ**, trong giới hạn hành vi của client gốc.

- **Item/giờ** = số quái *mình* kết liễu mỗi giờ × tỉ lệ rơi. Người đánh đòn cuối giữ quyền nhặt; chia sát thương không ảnh hưởng (`tansat-tdlt-drops.md` §4, nguồn private server). Tỉ lệ rơi phụ thuộc map và cấp quái, không phụ thuộc sức mạnh mình. Viên Capsule kì bí (380) chỉ rơi khi Máy dò (379) đang hiệu lực, khoảng 5–10 %/quái ở map Tương lai (nguồn private server).
- Vì vậy tối ưu = **tăng số quái mình kết liễu mỗi giờ**: đánh nhanh hơn, bớt thời gian chết (đi bộ, chờ, nhặt), không đánh tranh quái người khác.
- Phụ: **tiềm năng/giờ** (cộng `-3`) cho người cần up.

## 2. Tàn sát hiện tại chậm ở đâu

Từ `tansat-combat.md` §1, xếp theo mức ảnh hưởng:

| # | Vấn đề | Bằng chứng |
|---|---|---|
| 1 | Quyết định mỗi 20 frame (~800 ms), mỗi lần tối đa 1 đòn → trần ~1,25 đòn/s, trong khi skill đấm hồi chiêu 330–500 ms. Client gốc tự đánh thử lại mỗi 5 frame (~200 ms) → nhanh gần gấp đôi. | `TaiptMod.java:892`, `GameScr.java:2991-3007` |
| 2 | Không đánh khi đang đi. | `AutoTanSat.java:294` |
| 3 | Đi tới tâm quái thay vì dừng ở tầm skill (client gốc dừng ở `dx - 20`). | `AutoTanSat.java:340-372`, `GameScr.java:4159-4177` |
| 4 | Mỗi lần chọn lại "điểm sinh gần nhất", không nhìn máu, đường đi, cụm quái; hay đổi mục tiêu. | `AutoTanSat.java:127-198` |
| 5 | Khoá 1 s khi đổi skill; skill loại 4 không bao giờ dùng. | `AutoTanSat.java:374-423` |
| 6 | Hết quái 1 s là đổi khu (quái private server hồi 2 s). | `AutoTanSat.java:325-337` |
| 7 | Nhặt đồ chặn đánh, mỗi item thử tới 50 lần (~20 s nếu không nhặt được). | `AutoPick`, `AutoTanSat.java:287` |
| 8 | Gửi gói đánh thẳng, bỏ qua hoạt ảnh, KI, thể lực phía client; tốc chạy 8; dịch chuyển 3 gói một lần. Khác hẳn client gốc. | `AutoTanSat.java:419-444` |

## 3. TDLT thực chất là gì, và "kết hợp" nghĩa là gì

- **TDLT = item 521 "Tự động luyện tập"**, mua bằng ngọc ở Santa (map 5). Dùng item thì server gửi `-116` bật `GameScr.canAutoPlay` và đếm giờ (tối đa 533 phút một lần). Dùng lần nữa thì tắt và trả lại thời gian còn dư.
- **Server không tự đánh hộ.** Mọi việc vẫn do client làm (`GameScr.java:4652-4788`), mỗi 20 tick:
  - chưa có mục tiêu thì **dịch chuyển** tới quái sống *đầu tiên* trong danh sách (không phải gần nhất);
  - chọn skill hồi chiêu dài nhất đủ KI, đánh theo đường bình thường;
  - ăn đậu khi HP/KI ≤ 20 %, xin đậu khi hết;
  - không nhặt đồ.
- **TDLT không tăng sát thương hay tỉ lệ rơi.** Không có thưởng riêng cho TDLT (nguồn private server; chưa xác nhận trên server chính thức).
- **Chạy TDLT cùng Tàn sát hiện tại là chạy hai bộ tự đánh chồng nhau.** Cả hai chạy cùng frame, tranh nhau chọn skill, gửi thêm gói chọn skill (cmd 34) liên tục (`tansat-tdlt-drops.md` §3).

Cái TDLT thật sự mang lại:
1. **Dịch chuyển tới quái như client gốc**: server bật `canAutoPlay`, và khi cờ này bật thì chính client gốc gửi một gói `charMove` dịch chuyển tới quái. Suy ra: trong lúc TDLT hiệu lực, dịch chuyển là hành vi của game (suy luận từ client; server chính thức kiểm tra gì thì chưa biết).
2. **Ăn đậu, xin đậu tự động.**

Vì vậy "kết hợp TDLT" trong thiết kế này là: **Tàn sát v2 là bộ duy nhất ra quyết định và đánh**; TDLT được dùng để (1) cho phép di chuyển kiểu dịch chuyển giống hệt client gốc khi đang có hiệu lực, (2) giữ phần ăn/xin đậu của game. Vòng tự đánh gốc của TDLT bị tắt trong lúc Tàn sát v2 chạy, để không có hai luồng đánh.

## 4. Cơ chế game và lựa chọn của người dùng

Nguyên tắc chung cho mọi tính năng mod (xem `MODS.md` mục 2.9): hỗ trợ tối đa theo cơ chế game; tính năng vượt cơ chế vẫn cho bật, manager ghi rõ "ngoài cơ chế game" và người dùng tự chịu trách nhiệm.

Với Tàn sát v2:

| Hành vi | Trong cơ chế game khi | Ngoài cơ chế | Mặc định |
|---|---|---|---|
| Dịch chuyển tới quái (một gói `charMove`) | TDLT hiệu lực (`canAutoPlay`) | không có TDLT | bật nếu có TDLT, tắt nếu không |
| Tốc chạy | = tốc server gửi (`cspeed`, thường 4) | > tốc server | tốc server |
| Nhịp đánh | ≥ `max(hồi chiêu, hoạt ảnh, 200 ms)` | nhanh hơn | trong cơ chế, **không cho chỉnh** (server kiểm hồi chiêu, đánh nhanh hơn chỉ mất gói) |
| Số mục tiêu mỗi gói `54` | 1 | > 1 | 1, **không cho chỉnh** (client gốc không bao giờ gửi) |

Luôn giữ, không phụ thuộc lựa chọn:

- Mỗi đòn một gói `54`, một mục tiêu, đúng như client gốc. Không gửi nhiều quái trong một gói.
- Nhịp đánh không nhanh hơn client gốc: một đòn mỗi `max(hồi chiêu, hoạt ảnh, 200 ms)`. Đánh **qua đường của client gốc** (`doSelectSkill` + `doFire`), để hoạt ảnh, KI, thể lực, kiểm tra tầm giống hệt.
- Đi bộ bằng `charMove` như client gốc.
- Dịch chuyển: **một** gói `charMove` mỗi lần, như vòng tự đánh gốc (không phải 3 gói như lệnh `g` của mod).
- Dừng mọi thứ khi có captcha (`-85`), khi hết thể lực (`-68`), khi bị người chơi đánh (như client gốc: `isAutoPlaySuspended`).

## 5. Thuật toán

### 5.1 Mô hình thế giới (cập nhật từ gói server đã nhận, không gửi thêm gì)

- **Điểm sinh quái**: từ `GameScr.vMob` (`xFirst`, `yFirst`, HP, HP tối đa, trạng thái, siêu quái). Vị trí server của quái coi như cố định tại điểm sinh; hình ảnh chỉ lắc ±33 px.
- **Hồi sinh**: đo `-12` (chết) → `-13` (sống lại) theo từng quái; dùng trung vị các lần đo. Chưa đo được thì giả định 2 s, rồi tự cập nhật.
- **Sát thương mỗi đòn** theo từng skill: trung vị `dame` trong `-9` các đòn gần nhất của mình.
- **Quái bị tranh**: quái mà người khác đánh (`54` từ người khác) trong 5 s gần nhất.
- **Đồ rơi**: `vItemMap` với chủ là mình hoặc `-1`.
- **Địa hình**: lưới ô 24 px từ `TileMap`, chỗ đứng được (`T_TOP`). Đường đi bằng A* sẵn có (`PathFinder`).

### 5.2 Mô hình skill

Với mỗi skill đã học: tầm `dx × dy`, hồi chiêu, KI, `damage %`, số frame hoạt ảnh (từ `NR_skill`). Đòn mỗi giây hiệu dụng = `1 / max(hồi chiêu, hoạt ảnh, 200 ms)`. Sát thương/giây = sát thương mỗi đòn đo được × đòn/giây.

- Skill chính khi đứng sát: sát thương/giây cao nhất, đủ KI.
- Skill tầm xa (Kamejoko, Masenko, Antomic) dùng khi còn ngoài tầm skill chính, kể cả trên đường đi tới.
- Kaioken chỉ khi HP > 10 % + biên an toàn.
- Skill diện rộng (24/25/26, 10, 14) hồi chiêu ≥ 80 s: dùng mở màn khi có ≥ N quái trong tầm. Hình dạng vùng ảnh hưởng do server tính, chưa biết → **mặc định tắt**, chỉ bật sau khi đo thật.

### 5.3 Chọn chỗ đứng

Với một quái mục tiêu và skill định dùng: các điểm ứng viên là hai bên quái, cách `dx - 20`, cùng tầng (`|Δy| ≤ dy`, đấm chỉ có dy = 18 nên phải đứng cùng mặt đất). Chọn điểm:
1. đứng được, đi tới được;
2. **bao được nhiều điểm sinh quái sống khác nhất** trong hộp `dx × dy` (để đánh tiếp mà không phải đi);
3. thời gian đi ngắn nhất.

Skill tầm xa (dx 140–220) cho một chỗ đứng phủ nhiều điểm sinh; đấm (dx 24–44) gần như phải đi theo từng con.

### 5.4 Chọn mục tiêu

Mỗi lần cần mục tiêu mới, chấm điểm từng quái sống (hoặc sắp sống lại trước khi mình tới):

```
chi_phí(m) = thời_gian_đi(chỗ đứng hiện tại → chỗ đứng cho m)
           + thời_gian_giết(m) = ceil(HP còn / sát thương mỗi đòn) × chu kỳ đòn
           + thời_gian_nhặt đồ của mình trên đường
           + phạt nếu m đang bị người khác đánh / là siêu quái (theo cài đặt)
lợi(m) = 1 lần kết liễu (+ ưu tiên theo cài đặt: tên quái, cấp)
```

Chọn quái có `lợi / chi_phí` lớn nhất, nhìn trước 2 bước (chọn m1 rồi m2 tốt nhất sau m1) để không đi xa rồi phải quay lại. Ràng buộc:
- **Bám mục tiêu**: không bỏ quái đã mất máu khi còn tới được.
- **Không đánh thừa**: dự đoán đòn hiện tại là đòn kết liễu thì chọn sẵn mục tiêu tiếp và chuyển ngay sau khi gửi đòn, không chờ `-12`.
- Bộ lọc của người dùng giữ nguyên ý nghĩa cũ: danh sách tên/id quái, khoảng HP, bỏ siêu quái, bán kính quanh điểm bắt đầu.

### 5.5 Nhặt đồ trong lúc đánh

- Chỉ nhặt đồ của mình hoặc `-1`, khi đang đứng trong ô nhặt của client gốc (`|Δx| ≤ 40, |Δy| < 40`), hoặc rẽ qua nếu đồ nằm gần đường tới mục tiêu kế (đã tính trong chi phí).
- Mỗi item thử tối đa 3 lần. Không chặn việc đánh quá 1 s.
- Túi đầy: dừng nhặt đồ thường, báo về manager.

### 5.6 Khi không còn quái

- Đi tới điểm sinh có thời điểm sống lại sớm nhất và chờ ở chỗ đứng tốt nhất cho nó.
- Chỉ đổi khu khi thời gian chờ dự đoán > chi phí đổi khu (khoảng 2,5 s + tải map) **và** khu đông người tranh. Không đổi khu sau 1 s như bản cũ.

### 5.7 Vòng chạy

**Ai di chuyển nhân vật:** chỉ `FarmEngine`. `doFire` của client gốc tự đi tới `mob.x ± (dx - 20)` khi mục tiêu ngoài tầm (`GameScr.java:4159-4177`), nên engine chỉ gọi `doFire` khi đã đứng ở chỗ đứng đã chọn (trong tầm) — lúc đó `doFire` không tự đi. Đổi skill: `doSelectSkill` gửi cmd 34 rồi trả về, không đánh trong cùng lần gọi (`GameScr.java:5231`); engine đổi skill trước một nhịp và đánh ở lần gọi sau.

Chạy trên luồng game, trong hook, mỗi frame nhưng chỉ ra quyết định khi có sự kiện (quái chết/sống, đòn xong hoạt ảnh, tới nơi) hoặc mỗi 100 ms:

```
nếu captcha / hết thể lực / bị PK / đang tải map → dừng, báo manager
cập nhật mô hình (5.1)
nếu chưa có mục tiêu hoặc mục tiêu chết/ bị cướp → chọn mục tiêu (5.4) và chỗ đứng (5.3)
nếu chưa tới chỗ đứng → đi (đi bộ; dịch chuyển nếu TDLT hiệu lực và cài đặt cho phép: mọi quái ngoài tầm skill, kể cả quái gần, cách nhau ≥ 0,8 s như vòng tự đánh gốc);
                         trên đường, nếu skill tầm xa trong tầm và hết hồi chiêu → đánh
nếu tới nơi → nhặt đồ trong ô nhặt (5.5); đánh bằng skill chính qua doSelectSkill + doFire
ăn đậu khi HP/KI ≤ ngưỡng (đường doUseHP của client gốc); hết đậu thì xin đậu như TDLT gốc
```

## 6. TDLT trong Tàn sát v2

- Trong lúc Tàn sát v2 chạy: giữ `canAutoPlay` (để được dịch chuyển kiểu gốc) nhưng đặt `GameScr.isAutoPlay = false` mỗi frame, để vòng tự đánh gốc không chạy song song. Phần ăn/xin đậu do 5.7 làm bằng đúng các hàm gốc.
- Tự mua TDLT (F46) giữ trong bậc tiêu tài nguyên (`MODS.md` 5.1), sửa các lỗi:
  - `tdltMinutes` ≥ 533 làm mua tới hết ngọc → giới hạn và giới hạn số lần mua mỗi phiên;
  - hết hiệu lực khi đang ở map farm mà túi không còn 521 thì đứng im → báo `need` về manager, Tàn sát v2 chạy tiếp bằng đi bộ;
  - lỗi lưu `Setup_AutoTDLT` (ghi byte, đọc int).
- Không có TDLT: Tàn sát v2 chạy bình thường, chỉ không dịch chuyển.

## 7. Đo và so sánh

Hook đếm, gửi qua snapshot `farm.*`, manager hiện theo từng tài khoản:
- quái mình kết liễu/giờ (đếm `-12` có đồ rơi của mình; quái chết không rơi gì thì không biết là của ai → thêm số `-12` của quái mình đang đánh);
- item nhặt/giờ theo loại (`-20`), riêng Viên Capsule kì bí;
- tiềm năng/giờ (tổng `-3`);
- đòn/giây, % thời gian: đánh / đi / nhặt / chờ quái;
- thời gian hồi sinh đo được của map;
- ngọc đã tiêu (TDLT, hồi sinh).

So sánh: cùng map, cùng khu, cùng tài khoản, 15 phút Tàn sát cũ rồi 15 phút Tàn sát v2. Mục tiêu đặt ra trước khi đo: **v2 ≥ 1,5 × quái/giờ của bản cũ** (ước tính từ nhịp đánh gấp đôi và bớt đi bộ); không đạt thì xem lại số đo từng phần trước khi tinh chỉnh.

## 8. Kiến trúc và kế hoạch implement

Code trong `src/dragonboy250/manager/nro/` (regen không xoá):
- `FarmWorld`: mô hình 5.1, cập nhật từ dữ liệu game.
- `FarmPlanner`: chọn mục tiêu, chỗ đứng, skill. **Thuần logic**, không gọi game, test đơn vị được bằng dữ liệu giả (map lưới, danh sách quái, skill).
- `FarmEngine`: vòng 5.7, gọi hàm game.
- `FarmStats`: số đo mục 7.

Trong catalog nhóm mod: key `farm` (Tàn sát v2) với tham số: lọc quái, khoảng HP, bỏ siêu quái, bán kính, nhặt đồ, ngưỡng ăn đậu, dịch chuyển khi có TDLT, mở màn bằng skill diện rộng (mặc định tắt). `farm` và `ts` cũ loại trừ nhau.

Tuỳ chọn thêm sau lần chạy thật trên Vũ trụ 15 (2026-10-23):
- `farmtele`: khi TDLT hiệu lực thì **không đi bộ**: quái nào ngoài tầm skill cũng dịch chuyển tới (kể cả quái gần), các
  lần cách nhau ≥ 0,8 s, giữa hai lần thì đứng im. Chờ quái hồi sinh cũng đứng im; nhặt đồ cũng dịch chuyển tới đồ.
  Trước đây chỉ dịch chuyển khi đổi sang quái cách > 200 px, còn lại đi bộ.
- `farmcontest`: đánh cả quái người khác đang đánh (mặc định tắt: bỏ sang con khác).
- `farmfreeze`: tới sát quái và skill sẵn sàng thì dùng Thái Dương Hạ San (6), Thôi miên (22), Trói (23) hoặc Biến
  Sôcôla (18) trước, trừ khi quái đã bị choáng/mù/ngủ/trói. Skill được dùng trực tiếp như người chơi bấm (vòng tự
  đánh gốc bỏ qua skill "dùng một mình" như Thái Dương Hạ San, nên bản đầu chỉ chọn mà không bao giờ dùng). Dùng mà
  game không nhận trong 1,5 s thì bỏ đóng băng 60 s.
- `tg`: tốc game 0–100 như "Tốc Game" của mod (khung hình = 100 − giá trị ms; 60 là tốc gốc). Cùng biến với `td`.
- `farmskill0/1/2`: danh sách skill theo hành tinh của nhân vật (Trái Đất, Namek, Xayda), theo thứ tự ưu tiên; chọn
  bằng nút "Chọn skill…" (tích theo thứ tự). Dùng skill đầu tiên đã hồi xong và đủ KI. Bỏ hết thì chọn theo sát thương
  như trước. Danh sách tên lấy từ game mỗi khi một nhân vật vào game (`skillset` trong snapshot) và lưu ở
  `manager/skills.properties`.
  Hộp chọn chỉ hiện skill của hành tinh đó. Chưa có nhân vật hành tinh nào vào game thì hiện danh sách thường gặp
  (Namek đọc từ game; Trái Đất, Xayda theo client, sẽ được thay bằng danh sách của game). Skill được tìm trong mọi
  skill đã học, không chỉ thanh phím tắt. Skill không phải chiêu đánh thường (Huýt sáo, Khiên, Biến khỉ, Đẻ trứng,
  Quả cầu kênh khí...) được dùng trực tiếp như người chơi bấm, vì vòng tự đánh của game chỉ bắn chiêu đánh thường;
  dùng mà game không nhận trong 1,5 s thì bỏ skill đó 60 s.
- Quái và đồ cách cổng chuyển map < 60 px bị bỏ qua: đi tới đó có thể bước vào cổng và game tự đổi map.
- Đo (cùng tài khoản, Đồi nấm tím, có TDLT, khu 4 quái và 6–11 người khác): bản cũ 58 quái / 24 lần rơi đồ của mình
  trong khoảng 3,7 phút; bản dịch chuyển mọi quái 149 quái / 32 lần rơi đồ trong khoảng 6,6 phút. Gói đánh (`54`)
  47 → 70 mỗi phút, gói di chuyển (`-7`) 86 → 148 mỗi phút.

Các bước, mỗi bước có điểm kiểm:
1. `FarmStats` + đo Tàn sát cũ (cần chạy thật, xem câu hỏi 1).
2. `FarmPlanner` + test: chọn chỗ đứng phủ nhiều quái nhất, thứ tự mục tiêu không quay đầu, bám mục tiêu, không đánh thừa, chờ hồi sinh thay vì đổi khu.
3. `FarmWorld` + `FarmEngine`, chạy thật ngắn (vài phút), kiểm gói gửi đi giống client gốc: một mục tiêu mỗi gói `54`, nhịp đánh không dưới hồi chiêu, không có chuỗi `charMove` dồn dập.
4. So sánh 15 + 15 phút (mục 7), tinh chỉnh.
5. Nối vào manager (catalog `farm`, cột số đo).

## 9. Câu hỏi cần bạn quyết

1. **Chạy thử thật trên tài khoản test.** Bước 1, 3, 4 cần treo đánh quái liên tục trên tài khoản test. Trước đây ta thống nhất không treo auto lâu trên tài khoản thật (tránh captcha/khoá). Đo Tàn sát *cũ* nghĩa là 15 phút với kiểu hành vi dễ bị phát hiện (tốc 8, dịch chuyển 3 gói, gói đánh thô). Phương án nhẹ hơn:
   - (a) đo bản cũ với `s4` + đi bộ, mỗi lần 5–10 phút;
   - (b) bỏ đo bản cũ; so Tàn sát v2 với vòng tự đánh gốc của TDLT;
   - (c) dùng tài khoản phụ nếu có.
   Mức "v2 ≥ 1,5× bản cũ" là ước tính: chưa trích được độ dài hoạt ảnh skill.
2. **Mua TDLT:** giá ngọc và số phút mỗi lần mua không có trong client. Cần mở shop Santa một lần (chỉ xem, không mua) để đọc giá từ gói `SHOP -44`. Cho phép không?
