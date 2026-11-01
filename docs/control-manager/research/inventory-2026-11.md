# Kiểm kê tính năng mod hiện tại (nro-mod, HEAD 2155eac, 2026-11-02)

Nguồn sự thật là code: `src/manager/java/dev/taipt/manager/mod/ModCatalog.java` (key, nhóm, thẻ), `src/dragonboy252/manager/nro/**` (hook: ModControl, keeper) và `src/dragonboy252/java/nro/mod/**` (mod cũ trong client). Tài liệu cũ chỉ dùng để đối chiếu.

Quy ước đường dẫn:
- `H/` = `src/dragonboy252/manager/nro/`
- `J/` = `src/dragonboy252/java/nro/`
- `MC:n` = dòng n của ModCatalog.java

"Đã thử thật" nghĩa là có bằng chứng chạy trên server chính thức trong `docs/control-manager/research/*.md`, `TANSAT.md`, `enhance-plan.md` §5 (lượt sNN) hoặc trong commit. "Không thấy bằng chứng" chỉ có nghĩa là không tìm thấy ghi chép, không chứng minh là chưa chạy.

## 0. Số liệu tổng

| Hạng mục | Số lượng |
|---|---|
| Nhóm (`CATEGORIES`, MC:314) | 14. Kế hoạch gốc có 13 nhóm; "Săn boss sự kiện" thêm sau ở 856ef74 |
| Thẻ (`COMPONENTS`) | 41, đều đã có key (không còn thẻ `todo`) |
| Key | 88. Gồm 82 key gửi xuống hook (`ModControl.KEYS`) và 6 key manager tự làm: `mapgoal`, `bossscan`, `mapcs194`, `mapcs193`, `pickhist`, `autologin` |
| Lệnh một lần ngoài key (`H/hook/control/Actions.java`, `H/ManagerHook.java:482`) | `act capsule`, `act earring`, `act zone N`, `act move x,y`, `act focus`, `act bag`, `act uppoint 0..3/-1`, `act iconprobe`, `goto <map>`, `stash <ids>`, `travel <bits,maps>`, `owners`, `login`, `offline`, `download` |
| Tính năng chạy ngầm không có key | HomeHeal (ăn đùi gà ở nhà); trèo tường khi không có TDLT (trong Tàn sát và Săn boss); né boss lạ (trong Tàn sát); chống thoát vì đứng yên (`ManagerHook.guard`); ngắt kết nối khi im lặng 60 s (`STALL_MS`) |

Cách manager hiểu giá trị mặc định:
- Key BOOL mặc định tắt. Chỉ bật sẵn khi có cờ `onByDefault`: `evzombie`, `mapcs194`, `pickhist`, `autologin`.
- Trường `def="1"` của BOOL là giá trị khi bật, không phải mặc định (`FeatureCards.java:277`).
- Khi bật một thẻ, chỉ key chính của thẻ (`mainKey`) và các key `onByDefault` được đặt thành 1 (`FeatureCards.java:648`).

Luồng chạy trong game:
- `ManagerHook.tick()` chạy mỗi khung hình (`J/GameCanvas.java:2295`). Thứ tự: HomeHeal → gotoStep → BuffScheduler → PetKeeper, TargetKeeper, SkillKeeper, ItemCatalog, BeanKeeper, TdltKeeper, DropQueue, StashTrip, ModControl → Bench → ZoneKeeper, FarmEngine, EventHunter (`H/ManagerHook.java:224-268`).
- Mod cũ chạy ở hai chỗ:
  - `TaiptMod.update` mỗi khung hình (`J/screen/GameScr.java:4635`).
  - Một luồng riêng `AutoThread`, lặp 100 ms (`J/mod/AutoThread.java:44-78`). Luồng này gửi gói từ ngoài luồng game: AutoAttack, AutoChat, mở capsule kì bí.
- Độ dài khung hình là `gameSpeedDelay = 100 − tg` ms. Mọi cổng kiểu `gameTick % N` trong mod cũ vì thế đổi nhịp theo `tg`.

## 1. Bảng tính năng hiện tại

Cột "Thử thật": C = có, M = một phần, K = không thấy bằng chứng.

### 1.1 Auto luyện tập

| Thẻ | Key (giá trị, mặc định) | Cài đặt trong game | Cách hoạt động, gói tin, nhịp | Chiến lược mod tự làm (nguyên tắc 2) | Thử thật | Vấn đề, giới hạn |
|---|---|---|---|---|---|---|
| Tàn sát | `farm` (0/1, tắt) | `H/hook/farm/FarmEngine.java`: `tick` :325, `decide` :337-520, `set` :1350 | Ra quyết định mỗi 150 ms (`DECIDE_MS`); khi đang chờ hồi chiêu thì quyết định ngay khung kế. **Có TDLT** (`teleporting()` = `GameScr.canAutoPlay`, :1132): (1) dịch chuyển bằng `cx/cy` + `Service.charMove()` (:1179-1188), cách nhau ≥ 400 ms (`TELE_GAP_MS`), mỗi lần tối đa 150 px (`HOP_PX`); (2) gửi thẳng `Service.sendPlayerAttack(vMob,…,1)` (:487), bỏ qua animation, khi đủ cả ba điều kiện: hồi chiêu + 30 ms, ≥ 500 ms sau gói trước (`MIN_ATTACK_GAP_MS`), và ≥ cd − 100 ms sau lúc thấy exp của đòn trước (`PACE_EARLY_MS`). **Không có TDLT**: chọn mục tiêu rồi `doDoubleClickToObj` (:514), tức auto-fire gốc (bắn mỗi 5 khung, tự đi tới dx − 20). Đổi skill bằng `doSelectSkill` (:470). Skill không phải đánh thường đi qua `doUseSkill` / `doUseSkillNotFocus` (:1195). Nhặt đồ: `Service.pickItem` mỗi 1 s, tối đa 3 lần mỗi món, bỏ món sau 5 s (:1041-1100) | Chọn mục tiêu theo đường đi và thời gian giết, nhìn trước 6 bước (`FarmPlanner`). Bám mục tiêu tới khi quái chết. Bỏ quái người khác đang đánh (4 s). Đứng sẵn ở điểm hồi sinh 700 ms trước (`PREPOS_LEAD_MS`). Đo độ trễ cast + RTT. Leo tường (≤ 4 lần, ≤ 12 ô). Bỏ quái gần cổng map (60 px). Chỉ nhặt đồ của mình. Có boss không nằm trong danh sách thì rời khu ngay (`bossInZone` :946). Tạm dừng khi chết, đang tải map, có captcha, hết thể lực, bị đánh, HomeHeal | C, đo nhiều: farm-strategy.md §10-30; s91: +39 % TN, 90 % gói được tính; s95: 676 k TN/phút; s97: 95 đòn/phút; s99: đòn phí 3,7 → 0,3/phút; s101: 547 k/phút | (a) Mỗi lần quyết định đặt `AutoPick.isAutoPick = false` (:340) mà không trả lại khi tắt farm, nên `anhat` bị lệch và tắt luôn sau khi farm dừng. (b) AutoAttack (`akb`) không kiểm tra `FarmEngine.running()` (`J/mod/auto/AutoAttack.java:34`), nên khi có boss trong danh sách thì hai bên cùng đánh. (c) Khu đông chỉ đạt khoảng 40-50 % trần |
| Ngưỡng HP quái | `farmhpmin`, `farmhpmax` (0..2³¹, 0 = không giới hạn) | `FarmEngine.set` :1365; `FarmPlanner.eligible` | Lọc theo HP đầy của quái | — | K (da53537) | — |
| Tự đánh | `ak` (0/1) | `H/hook/combat/TargetKeeper.java`: `tick` :53, `set` :138 | Nạp lại auto-fire gốc bằng `doDoubleClickToObj(focus)` mỗi ≥ 1 s khi `auto ≤ 0`, tức tối đa 60 lần/phút. Không gửi gói tự dựng. Đứng ngoài khi có farm, evhunt, chuyến đi (TripLock), chết, tải map, captcha | — | M (s-bench: ak gốc 28 đòn/150 s so với v2 121) | Phần `keep/rotate/names/find` (:66-129) không còn key nào bật, là code chết. `configure()` đặt `KeepTarget.target = null` mỗi khung khi `ak` bật, nên tranh với khoá mục tiêu của `akb` |
| Tự động đổi khu khi hết quái | `farmhop` (0/1) | `H/hook/farm/ZoneHop.java`: `tick` :158; `H/hook/core/ZoneKeeper.java` | Chấm mỗi khu theo bucket 60 s: trần = số quái chết "thắng được" / tổng số quái chết. Đánh giá khi có ≥ 8 quái chết: ở lại nếu trần ≥ 85 %, sang khu đã biết nếu trần cao hơn ≥ 10 điểm, khám khu mới ≤ 1 lần/3 phút. Rời ngay khi có boss hoặc 45 s không có quái sống. Đọc danh sách khu bằng `openUIZone` ngầm (:194), ≤ 1 lần/15 s, chỉ trong 10 s cuối bucket hoặc khi gấp. Đổi khu: `ZoneKeeper` → `requestChangeZone(z)` (ZoneKeeper:167), cách nhau ≥ 10 s, tối đa 6 lần hoặc 120 s; khu từ chối 2 lần thì né 3 phút | Toàn bộ tiêu chí chọn khu | C: s86, s106 (A = B, giữ A); s105 kẹt khu từ chối, sửa ở 336199c | Mô tả thẻ (MC:337) vẫn ghi "sang khu ít người nhất", trong khi code dùng trần |
| Chỉ định quái để đánh | `farmmobs` (danh sách id) | `FarmEngine.set` :1351 | Lọc template | — | C (s99, s101) | — |
| Đánh siêu quái | `farmsuper` (0/1) | `FarmEngine` `p.skipSuper` | — | — | M | Chỉ đo khi gộp với cài đặt khác |
| Đóng băng quái | `dbq` (0/1) | `TaiptMod.freezeMobs` (ModFlags:105) → `J/model/Mob.java:187-191` | Mỗi lần update, đưa quái về `xFirst/yFirst`. Chỉ phía client, không gửi gói | — | C (s85: tỉ lệ trúng không đổi, 50 % so với 48 %) | Server vẫn cho quái đánh. Tàn sát dựa vào việc quái chỉ đi lại phía client khi coi điểm sinh là "trong tầm" (FarmEngine:608-611) |
| Go back | `gb` (0 tắt; 1 map + khu; 2 map + khu + chỗ đứng; 3 chỉ map; mặc định 1) | Trong game: `J/mod/auto/GoBack.java` (gọi mỗi 30 tick, TaiptMod:179). Sau đăng nhập lại: manager `SlotController.walkBack` :1041 (`goto`) + `zoneBack` :674 (`act zone`, ≤ 3 lần, cách 15 s; mode 2 thêm `act move`) | Khi chết: `returnTownFromDead` mỗi 5 s. Khi lệch map: `XMap.start` tới map cũ, mỗi bước cách 1 s (`xmapDelay`). Trong map cũ: `requestChangeZone(savedZone)` ≥ 1 s/lần (mode 1, 2). Mode 2 đi bộ bằng `AutoMove` (`charMove` mỗi 150 ms, bước 48 px) | Tự cập nhật khu khi farmhop đổi khu trong map. Chờ HomeHeal xong. Bỏ chỗ đã lưu khi có chuyến đi (TripLock) | M (s107 mode 2; 302452b thấy lỗi mode 3) | (a) Hai cài đặt khác nhau cho cùng một việc: GoBack trong game và walkBack/zoneBack của manager. (b) GoBack dùng XMap của mod. Sau một lần `Travel`, `TaiptMod.xmapMoveType` (static) giữ giá trị 1/2 nên GoBack chuyển sang dịch chuyển tới cổng (`goThroughWaypoint`: 3 × `charMove`). Điều này trái với chú thích Travel:27 ("XMap luôn tắt"). (c) Mode 3 chỉ tồn tại để nhường khu cho farmhop |
| Skill auto luyện tập | `farmskill0..2` (danh sách id theo hành tinh; Namek mặc định 17) | `FarmEngine.chooseSkill` :1108, `bestSkill` :1244 | Dùng skill đầu tiên đã hồi xong; không có thì chọn sát thương/giây tốt nhất | Không xoay skill (s82, s94: xoay kém hơn) | C | — |

### 1.2 Auto skill

| Thẻ | Key | Cài đặt | Cách hoạt động | Thử thật | Vấn đề |
|---|---|---|---|---|---|
| Đóng băng skill | `skilllock0..2` | `H/hook/combat/SkillKeeper.java` :69 → `GameScr.lockedSkills`, kiểm ở `doPlayerSelectSkill` (GameScr:5223-5229) | Chặn chạm và phím tắt của người chơi. Auto của mod vẫn dùng được | K | — |
| Skill được chọn | `autoskill0..2` | `SkillKeeper.tick` :64 | Tối đa 1 skill/1 s (`GAP_MS`), thử lại sau ≥ 3 s, trả lại skill cũ sau 1,5 s. Gói `selectSkill` ×2 (:92, :94, :124). TTNL (id 8) dùng khi HP hoặc KI ≤ 50 %. Trị thương (id 7) dùng khi HP < 70 %: `selectSkill(7)` → `sendPlayerAttack(…,me,-1)` (`AutoHealNamek:63`) → chọn lại skill cũ. Bỏ qua khi ở nhà hoặc đang gồng | C (s107: skill 12 dùng đúng hồi chiêu) | Mỗi lần dùng tốn khoảng 3 gói chọn skill. Tranh skill đang chọn với farm |

### 1.3 Auto map

| Thẻ | Key | Cài đặt | Cách hoạt động | Thử thật | Vấn đề |
|---|---|---|---|---|---|
| Map đích | `mapgoal` (manager, −1..999) | `SlotController.goToGoal` :1120 → lệnh `goto` → `ManagerHook.gotoStep` :382 → `H/hook/core/Travel.java` `to()` | Đường ít map nhất qua liên kết Xmap (`MapRoute`). Từng bước qua `XmapStep` của mod: bấm popup cổng (type 0), dịch chuyển tới cổng (type 1) hoặc đi bộ (type 2). Menu NPC: `openMenu` + `confirmMenu` cách 500 ms rồi chờ 2 s. Hết giờ sau 180 s. Kẹt 12 s thì tự tìm đường. Cổng tương lai: chờ NPC 2,5 s, menu 4 s | C (s107; auto-map.md:49) | Chờ GoBack xong trước (MC:353-354) |
| Phương tiện | `mapcs194` (bật sẵn), `mapcs193` (tắt) | `Travel` :231 (`useItem`), :318 (`requestMapSelect`) | 194 trước 193 trước đi bộ. Chưa biết danh sách bãi đáp thì mở 194 khi đường đi ≥ 4 bước | C (một viên 193: 77 s so với khoảng 130 s đi bộ, 720c68a) | Mở danh sách quá 5 s thì đi bộ cho cả chuyến |
| Tốc chạy | `speed` (1..8, mặc định manager 4) | `ModFlags.set` :85 → `TaiptMod.charSpeed`; `J/mod/AutoThread.java:45` ghi `Char.myCharz().cspeed = charSpeed` mỗi 100 ms | Ghi đè tốc độ server gửi (Controller:1691/4100) | K | **Lệch mặc định**: game dùng 8 (`TaiptMod.java:34`) hoặc giá trị trong RMS cho tới khi manager gửi key; manager hiển thị 4. Không có giá trị "giữ tốc server". Hook chỉ kiểm ≥ 1, không chặn tối đa. Quá 4 là ngoài cơ chế (server đo CHECK_MOVE) |

### 1.4 Auto boss

| Thẻ | Key | Cài đặt | Cách hoạt động | Thử thật | Vấn đề |
|---|---|---|---|---|---|
| Boss cần auto đánh | `akb` (0/1) + `bossnames` (tên, cách nhau dấu phẩy) | `ModFlags.set` :60 → `AutoAttack.autoAttackBoss` + `KeepTarget.autoTargetByName`; `J/mod/auto/AutoAttack.java:32` chạy trên AutoThread mỗi 100 ms | Chọn boss gần nhất có tên chứa một tên trong danh sách. Trong 40 px: gói **tự dựng từ mod cũ** `sendPlayerAttack(…,vChar,2)` (:111), hồi chiêu riêng = max(406, cd × 1,2). Xa hơn: `TaiptMod.teleportTo` = 3 × `charMove` (y, y + 1, y), ≥ 500 ms/lần, tức tới 360 `charMove`/phút. `KeepTarget.update` lấy lại focus mỗi 10 tick | K (enhance-plan:165) | (a) Trái chú thích TargetKeeper ("không gói tự dựng như AutoAttack") và trái thiết kế CombatCore MODS §5.2. (b) `BossInfo.isBossChar` chỉ xét chữ hoa đầu tên, nên người chơi có tên chứa tên trong danh sách cũng bị nhắm khi cờ PK cho phép. (c) Không đứng ngoài khi Tàn sát chạy. (d) Danh sách rỗng thì không đánh boss nào (5d8abb5) |
| Rà boss | `bossscan` (manager) | `SlotController.bossScan` :600 | Các tài khoản cùng nhóm, cùng map đứng mỗi người một khu. Ai thấy boss thì các tài khoản khác gửi `act zone`, ≤ 1 lần/15 s mỗi tài khoản | K (enhance-plan:166) | Cần ≥ 2 tài khoản. Tranh với farmhop (thẻ khuyên tắt farmhop) |
| Skill săn boss | `bossskill0..2` | `SkillKeeper` :112-130 | Chỉ khi `akb` đang giữ focus boss: `selectSkill` skill đầu tiên đã hồi xong | K | Chỉ có tác dụng khi bật `akb` |

### 1.5 Auto nhặt

| Thẻ | Key | Cài đặt | Cách hoạt động | Thử thật | Vấn đề |
|---|---|---|---|---|---|
| Item cần auto nhặt | `anhat` (0/1) + `pickids` (rỗng = mọi món) | `ModFlags` :69; `J/mod/auto/AutoPick.java:47` (mỗi 10 tick, TaiptMod:174); `ModOptions` :43 cũng truyền danh sách cho FarmEngine | Gom đồ trong 150 px (của mình hoặc đồ tự do). Đi bộ tới (`currentMovePoint`). Gửi `pickItem(id)` ở **mỗi lần update kể cả khi còn xa**, tối đa 50 lần mỗi món (:107): ở tg 60 khoảng 150 gói/phút. Nhặt xong thì **dịch chuyển** về chỗ cũ (`teleportTo`, 3 gói, :118). Không chạy ở nhà, khi chết, khi XMap hoặc GoBack đang chạy | M (s101: ghi được 25 lần nhặt) | Không có tác dụng khi farm bật, vì farm ghi đè cờ (xem 1.1). Lệch client gốc: gửi pick từ xa và dịch chuyển về |
| Item bỏ qua không nhặt | `nopickids` (mặc định 342-345) | ModOptions :47 | Dùng chung cho Tàn sát, AutoPick và Săn boss | M | — |
| Item auto bỏ trong hành trang | `drop` (0/1) + `dropids` | `H/hook/item/DropQueue.java` `tick` :52 | Duyệt túi từ ô cuối. `useItem(1,1,i,-1)` (:97). Hộp thoại server bị chặn trên luồng mạng (`Controller.java:4088` → `takePrompt` :110). Xác nhận `useItem(2/3,…)` (:70) sau 0,4-0,9 s. Món kế sau 0,5-1,2 s. Không có kết quả sau 4 s thì nghỉ 10 s. Khoảng 60-100 gói/phút khi đang bỏ | Không bỏ đồ có sao, +N, set, không giao dịch (`ItemGuard`). Không bỏ ở map 21-23 | M (6010b25: thấy hộp thoại nháy) | Ẩn hộp thoại và xác nhận nhanh hơn người đọc |

### 1.6 Auto đậu thần (thẻ "Đậu thần", `H/hook/supply/BeanKeeper.java`)

| Key (mặc định) | Cách hoạt động | Thử thật |
|---|---|---|
| `eatbean` (0/1), `eatpct` (20), `petpct` (0 = tắt), `beanreserve` (5), `beanmax` (60/giờ) | `eatStep` :113 → `GameScr.doUseHP()` (:140), dùng hồi chiêu gốc 10 s, nên tối đa 6 hạt/phút. Túi hết mà có TDLT: `requestPean()` mỗi 12 s (:128) | M (s77) |
| `thudau` (0/1) | Chỉ ở nhà, khi TripLock rảnh. Đi tới trong 40 px (hết giờ 20 s) → `magicTree(1)` (:174) → chọn đúng mục "Thu hoạch", không bao giờ chọn mục tốn ngọc. Thử lại sau 30 s, hoặc 300 s nếu thất bại | K |
| `xindau` (0/1) | Trong bang, túi < 10, không có yêu cầu mở trong 5 phút: `clanMessage(1,null,-1)` (:228), mỗi 5-7 phút | K |
| `chodau` (0/1), `donatereserve` (10), `donatemax` (20/phiên) | Chỉ cho tài khoản trong `owners` của manager. Cần đã mở rương một lần. `clanDonate(id)` (:271), chờ 5 s, khoảng cách ngẫu nhiên 2-4 s | K |

Vấn đề:
- `eats()` (:373) không ai gọi.
- Nhánh `if` rỗng ở :360.
- Khi có TDLT, auto-play gốc cũng tự ăn ở 20 % và `requestPean` (GameScr:4672-4677), chạy song song với BeanKeeper.

### 1.7 Cấu hình đồ hoạ và hiển thị (chỉ vẽ, không gửi gói, trừ chỗ có ghi)

| Thẻ | Key | Cài đặt | Ghi chú |
|---|---|---|---|
| Đồ hoạ | `xdh` | `ReduceGraphics.enabled`, khoảng 40 chỗ chặn vẽ | Che mất `bgcolor` (GameCanvas:518-523) |
| Đồ hoạ | `anquai`, `anitem` | Vòng vẽ bỏ qua quái, đồ (GameScr:752, :799) | — |
| Đồ hoạ | `fx` | Một key bật ba cờ: hào quang, bom QCKK, hợp thể | — |
| Đồ hoạ | `annguoi` | `HideObjects.clearOtherChars` (`J/mod/auto/HideObjects.java:28`), mỗi 5 tick | **Xoá thật khỏi `vCharInMap`**, không chỉ ẩn khi vẽ. Hệ quả: view2, tìm theo tên và bossInZone không thấy người. Có lỗi vòng lặp: `removeElementAt(i)` không `i--`, nên bỏ sót phần tử. MODS §5.2 đã dặn không đưa key này vào cho tới khi sửa |
| Đồ hoạ | `tdhs` | GameScr:633, :5163 | **Bỏ qua kiểm tra bị đóng băng** (`isFreez && !hideTdhs`), tức có ảnh hưởng gameplay. MODS §5.2 xếp loại "ngoài cơ chế"; catalog lại để SAFE |
| Đồ hoạ | `tg` (0..100, mặc định 60) | ModFlags :93 | Có đo: tg 90 rút cast → gói từ 528-600 ms xuống 150-168 ms; tg 100 còn 49 ms |
| Nền | `bg`, `bgpath`, `bgcolor` | CustomBackground | — |
| Bảng thông tin | `view2..view6` | ModInfoOverlay :105-208 | `view4` kéo theo `petInfo` mỗi 60 s. Bật `view5` thì reset FarmStats |
| Thông báo boss | `view1` + `bossnotice` | BossNotify | Lỗi `formatElapsed`: dùng `% 3660` thay cho 3600 (BossNotify:46) |

Không thấy bằng chứng thử thật cho nhóm này, trừ `tg`.

### 1.8 Auto item

| Thẻ | Key | Cài đặt | Cách hoạt động | Thử thật | Vấn đề |
|---|---|---|---|---|---|
| Item dùng tự động | `itemuse` ("id:đệm,…"; đệm mặc định 5 s, 0..3600) | `H/hook/item/BuffScheduler.java`, `BuffTimer.step` :52 | Dùng khi biểu tượng hiệu lực biến mất, sau đệm + ngẫu nhiên 0-3 s. Chờ xác nhận 15 s. Hai lần dùng cách ≥ 1,5 s. Gói `useItem(0,1,idx,-1)`. Danh sách cấm `NEVER` (:38): 193, 194, 400-404, 454, 521, 759, 921, 1628, 1884, 1890. **Capsule kì bí 380**: bật `TaiptMod.autoOpenMysteryCapsule`, AutoThread mở 1 viên mỗi 300 ms (AutoThread:56-65), khoảng **200 gói/phút**. **Máy dò 379**: chỉ dùng ở map 92-100. **Nho 211/212**: `updateAutoNho` khi thể lực ≤ 10 % | M (s107: mới thử nhánh thiếu item 381) | Timer đã dừng không chạy lại khi id vẫn còn trong danh sách (`reset()` không được gọi). Tốc độ mở capsule là chỗ lệch nhịp người chơi lớn nhất |

### 1.9 Auto up đệ (`H/hook/pet/PetKeeper.java`; riêng `tdlt` ở TdltKeeper)

| Thẻ | Key | Cách hoạt động, gói | Thử thật | Vấn đề |
|---|---|---|---|---|
| Đánh quái khi đệ gọi | `petcall`, `petcallskill0..2` | Kích hoạt khi đệ của mình chat "sao sư phụ" (còn mới trong 10 s), hoặc giữ kết nối khi 15-25 phút (ngẫu nhiên) chưa đánh. Chọn quái gần nhất trong 300 px: `doSelectSkill`, 300 ms sau `doDoubleClickToObj` (:339). Dừng sau đòn đầu hoặc 8 s. Đứng ngoài khi farm, evhunt hoặc auto-play | K (b68f9dd sửa lỗi giữ kết nối) | — |
| Cho đệ ăn đậu khi đệ xin | `petbean` | Đệ chat "đậu" → `doUseHP()` (:137), qua `BeanKeeper.canEat` | K | Đậu ăn theo đường này hầu như không tính vào `beanmax` |
| Chống mất kết nối | `antiidle` | Đứng yên 4-7 phút (ngẫu nhiên) thì bước 12 px sang bên, lần sau bước lại (đi bộ gốc) | K | — |
| Up đệ Kaioken | `kok` | `J/mod/auto/AutoKaioken.java:19`, mỗi 20 tick: `petStatus(1)` nếu đệ khác 1; nảy cy ± 40 + `charMove`, ≤ 1 lần/s. Bật kèm **nhảy tường bằng dịch chuyển** mỗi khung (TaiptMod:147-166: cx + 24 · hướng, rồi `charMove`) | K | Nhánh đuổi quái của mod cũ không còn dùng được. Nhảy tường là dịch chuyển phía client, áp dụng cả khi XMap chạy |
| Đổi trạng thái đệ theo sức mạnh | `petgoal` (triệu, 0 = tắt), `petgoalmode` (0..3, mặc định 3) | Khi sức mạnh đệ ≥ ngưỡng thì dùng `petgoalmode` thay `petmode`. Sức mạnh chỉ cập nhật theo nhịp `petInfo` 60 s | C (s107) | — |
| Tự tắt cờ khi bị đánh | `flagoff` | HP tụt trong 1,5 s và đang treo cờ → `getFlag(1,0)` (:223) | K | "Bị đánh" là bất kỳ lần HP giảm nào, kể cả độc |
| Tự bật cờ khi không bị đánh | `flagon`, `flagonmin` (10 phút) | `getFlag(1,heldFlag)` (:227). ≤ 1 gói/3 s | K | Chỉ bật lại cờ mà `flagoff` đã hạ |
| Item cho đệ | `tdlt` | `H/hook/supply/TdltKeeper.java` :100-122: khi biểu tượng 4387 không có và túi có 521 → `useItem` (:108). Chờ 10 s, hỏng 3 lần thì đứng ở "need" | K | Nhánh mua TDLT ở Santa (ShopVisit, `buyItem` :184, chuyến về) là code chết. Bộ đếm hỏng chỉ reset khi thấy biểu tượng. TDLT bật chế độ dịch chuyển của farm, HomeHeal, evhunt |
| Item cho đệ | `petx2` (1628) | Dùng lại sau 30 phút + 5 s, hoặc 5 s sau khi biểu tượng hết (:251) | K (túi không có) | — |
| Tự tách hợp thể | `petunfuse` | Đang hợp thể thì dùng bông tai 921/454/1884 (:172), mỗi 10 s | C (s107) | MODS §5.2 thiết kế ngược lại ("giữ hợp thể") |
| Trạng thái đệ | `petmode` (−1 giữ nguyên, 0..3; mặc định 1) | `petStatus(mode)` (:270), thử lại 10 s, tối đa 3 lần | M (s93) | Hỏng 3 lần thì kẹt; bật tắt lại không reset |

Cả nhóm (trừ antiidle) không kiểm tra TripLock.

### 1.10 Auto login, Auto chat, Lịch sử nhặt

| Thẻ | Key | Cài đặt | Thử thật | Vấn đề |
|---|---|---|---|---|
| Auto login | `autologin` (manager, bật sẵn) | `ManagerHook.login` :603, `dial` :683; SlotController | C (auto-login.md:20, Vũ trụ 15: qua được quá tải, 13-19 lần nối lại) | Về lại chỗ cũ là việc của Go back |
| Auto chat | `atc`, `atcmode` (0 map, 1 thế giới), `atctext` (các câu cách nhau `\|`), `atcdelay` (≥ 1000 ms, mặc định 6000) | `J/mod/auto/AutoChat.java:21`, chạy trên AutoThread | K | `atcmode = 1` chỉ thêm kiểm tra "≥ 5 ngọc" rồi vẫn gửi `Service.chat` thường (:32-33), nên **kênh thế giới không chạy**. Tối đa 60 câu/phút |
| Ghi lịch sử nhặt | `pickhist` (manager, bật sẵn) | `SlotController.recordPicks` :1054; nguồn `ManagerHook.onPick`, `PickLog` (vòng 100) | M | — |

### 1.11 Săn boss sự kiện

| Thẻ | Key | Cài đặt | Cách hoạt động | Thử thật | Vấn đề |
|---|---|---|---|---|---|
| Săn boss Halloween | `evhunt` | `H/hook/farm/EventHunter.java`: `tick` :146, `follow` :243, `quickHit` :332, `scan` :433 | Đi qua các map của boss đã chọn (Travel dưới TripLock "event"), tối đa 15 khu mỗi map, xem trước khu từng gặp boss. Đổi khu qua ZoneKeeper (≥ 10 s/khu). Có TDLT: dịch chuyển 150 px mỗi bước, đáp xuống mặt đất (`teleportToward` / `ground`), rồi gửi `sendPlayerAttack(…,vChar,2)` (:384), hồi chiêu + 30 ms, ≥ 500 ms. Không có TDLT: auto-fire gốc + leo tường. Server kéo về 3 lần thì bỏ boss. Zombie chết là rời khu (`requestChangeZone(-1)`). Chết 45 s thì `returnTownFromDead` (mỗi 30 s). Nhặt đồ của mình | Skill nhanh nhất (mỗi đòn trừ HP cố định). Mỗi nhân vật bắt đầu ở map khác nhau | C (event-halloween §5: Vũ trụ 15, 3 tài khoản; Bí ma 25,7/giờ có TDLT so với 11,4 đi bộ; khoảng 100 Zombie) | Leo tường không TDLT và Dơi nhí chưa thử (HUONG-DAN §9). Nhặt đồ bỏ qua `pickids` (`pickUp(…,false)`) |
| Boss cần săn | `evzombie` (bật sẵn), `evbima`, `evmatroi`, `evdoinhi` | `EventHunter.set` :681 | Ma trơi và Dơi nhí cần Túi Đựng Ngọc (`checkBag`) | M | — |

### 1.12 Tính năng không có key

| Tính năng | Cài đặt | Cách hoạt động | Thử thật |
|---|---|---|---|
| HomeHeal | `H/hook/supply/HomeHeal.java` | Ở nhà, HP hoặc KI chưa đầy: tìm đùi gà (template 74). Có TDLT thì `teleportToward` mỗi 400 ms; không có thì đi bộ. `pickItem` mỗi 1 s. Chờ 5 s khi vừa tới, bỏ sau 10 s. Chặn Travel, GoBack và farm | C (event-halloween §5.1; sửa 5b091ec) |
| Chống thoát vì không bấm phím; ngắt khi kết nối treo | `ManagerHook.guard` (giữ `lastTimePress`), `watchStall` (60 s) | Không gửi gói | C |
| Chuyến cất rương | lệnh `stash`, `H/hook/item/StashTrip.java` | Về nhà → NPC 3 → `getItem(BAG_BOX,i)`, mỗi món ≥ 700 ms | K |
| Cộng tiềm năng | `act uppoint`, `J/mod/auto/AutoUpPotential` | Luồng riêng, `upPotential` mỗi 500 ms | K |
| Mỗi lần vào map | `PetHelper.nudgeCharMove` (Controller:1308) | Gửi `charMove` (cy − 1) vô điều kiện | — |

## 2. Đối chiếu với tài liệu cũ

### 2.1 Có trong MODS.md §5 / §5.2 nhưng chưa làm hoặc bị bỏ

- **Hồi sinh nhóm bằng Namek** (§5.2 F45, "hồi sinh các tài khoản khác trong nhóm"): chưa làm.
- **CombatCore** (§5.2: đánh "qua đường đánh của client gốc (`doSelectSkill` + `doFire`)"): code đã đi xa hơn. Có TDLT thì gửi gói đánh gốc ngay, bỏ animation (farmquick). `akb` vẫn dùng đường đánh tự dựng của mod cũ.
- **Ẩn hiệu ứng TDHS chỉ ẩn hình** (F55) và **Ẩn người không xoá danh sách** (F54): đã đưa key vào nhưng chưa sửa như §5.2 yêu cầu.
- **Porata "giữ hợp thể"** (F33): làm ngược lại, thành `petunfuse` (enhance-plan §4c chọn tách).
- **Bán đồ** (F25) và thiết kế ItemGuard cho bán: bỏ. ItemGuard chỉ còn phục vụ `drop`.
- **Mua TDLT ở Santa**: bỏ, code còn sót.
- Ghi "Chưa làm" ở MODS.md:6: dấu vân tay client, viết lại Xmap, viết lại Kaioken.
- Bỏ theo quyết định người dùng (enhance-plan §1 "Xoá"): `kts` F15, `keep` F20, `switch` F19, `gsm` F72, `nb` F39 (thay bằng việc Tàn sát rời khu khi có boss lạ), `ahs` F44, `locdo` F25, `x` F23, `move`.
- MODS.md tự mâu thuẫn:
  - §0 vẫn liệt kê `farmrest` và `kts`.
  - Dòng 7 ghi nhóm đệ và đậu "chưa chạy thật", trong khi s107 đã chạy `petunfuse` và `petgoal`.
  - §5/§7 còn mô hình toggle cũ (`ts`, `ats`).

### 2.2 Đã làm nhưng không có trong MODS.md §5

`tg`, `petmode`, `eatpct`, `petpct`, `beanreserve`, `beanmax`, `donatereserve`, `donatemax`, `dropids`, `itemuse`, `petgoal`, `petgoalmode`, `flagonmin`, `petcallskill*`, `farmhpmin/max`, `mapgoal`, `eatbean`, `drop`, `skilllock*`, `autoskill*`, `bossskill*`, `evhunt` và các `ev*`, `antiidle`, `flagoff`, `flagon`, `petx2`, `petunfuse`, `bossscan`, `mapcs194/193`, `pickhist`, `autologin`.

Chỉ có trong văn xuôi §0.6, không có trong bảng §5: `farmhop`, `farmmobs`, `farmsuper`, `dbq`, `farmskill*`, `bossnames`, `bossnotice`, `pickids`, `nopickids`, `atc*`, `annguoi`, `tdhs`, `bg*`.

Lệch với enhance-plan.md:
- `gb` mode 3 không có trong spec (spec chỉ có 0/1/2).
- `pettdlt` trong spec không tồn tại.
- Spec ghi `itemuse` thay `tdlt`; code giữ `tdlt` và `itemuse` cấm 521.
- Spec ghi 13 nhóm; code có 14.

### 2.3 Tính năng cũ trong docs/research/mod-features.md đã bị xoá

Đã kiểm tra: các file sau không còn trong `J/mod`: TaiptMenu, AutoTanSat, AutoTDLT, AutoSellItems, AutoDropFilteredItems, AutoJoinZone, AutoReconnect, AutoSwitchTarget, AutoExitOnPetPower, AutoPetBean, AutoMasterBean, AutoPean, BlackScreenCanvas, ChatCommandMenu, LagChecker, AutoOnOff, FirebaseRemoteControl, AutoCrackBallTask, ProxySetupForm.

| Cũ | Thay bằng |
|---|---|
| F13/F14/F16 Tàn sát, danh sách quái, đổi khu | `farm`, `farmmobs`, `farmhop` |
| F17 ats, F21 ttnl, F45 hồi máu Namek | `autoskill*` |
| F26 vứt đồ | `drop`, `dropids` |
| F27, F41-F43 buff, capsule, nho | `itemuse` |
| F30 thoát khi đệ đủ sức mạnh | `petgoal*` |
| F32/F40 đậu đệ, đậu sư phụ | `eatbean`, `eatpct`, `petpct`, `petbean` |
| F33 Porata, trạng thái đệ | `petunfuse`, `petmode` |
| F36 rà boss | `bossscan` |
| F37/F38 đánh, khoá boss | `akb` |
| F46 TDLT | `tdlt` (chỉ dùng, không mua) |
| F59 tốc game | `tg` |
| F65 tự đăng nhập | `autologin` |
| F71 cờ chống PK | `flagoff`, `flagon` |
| F01-F05, F08-F11, F22, F61 (Xmap, g, mv, k, menu, hotkey) | `goto`, `mapgoal`, `act focus`, `act move`, `act zone`, `act uppoint`, `act capsule`, `act earring`, `gb` |
| F07 leo tường | Nằm trong Tàn sát và evhunt, không có key |

Bỏ, không có bản thay: F12 khoá vị trí, F15 bán kính Tàn sát, F19/F20 đổi/khoá mục tiêu (khoá chỉ còn trong `akb`), F25 bán đồ, F44 hồi sinh bằng ngọc, F60 màn hình đen, F62 danh sách lệnh, F64 Firebase, F66 kiểm lag (còn ngắt khi im lặng 60 s), F67 lịch bật tắt, F68 proxy, F72 khoá người chơi, auto đập bóng.

**Còn sót, trái nguyên tắc 0.6 ("có bản thay thì xoá")**: AvoidBoss, BossZoneScanner, LockPlayer, AutoFlag, AutoHealNamek, `AutoSkillExecutor.updateAutoTtnl`, PetHelper (gọi đánh, khoá vị trí), danh sách AutoUseBuffItems.
- Các class này vẫn được AutoThread gọi mỗi 100 ms.
- `ModControl.neutral()` (:76-98) ép cờ về tắt **mỗi khung hình**.
- Code chết khác: `TaiptMod.autoRevive`, `quickCapsuleMode`, `kaiokenMoveType`, `autoPickMoveType`, `tanSatRange` (vẫn được truyền vào `FarmPlanner` dưới dạng −1), ChatCommandItem, hotkey J/K/L.

Không còn đường điều khiển trong game: không có trình phân tích lệnh chat, không có menu mod.

### 2.4 Trùng lặp, chồng chéo (vi phạm "một việc, một setting" hoặc nguyên tắc 3)

1. **`gb` mode 3 và `farmhop`**: mode 3 chỉ để nhường khu cho farmhop. Mod nên tự biết khi farmhop bật (nguyên tắc 3).
2. **Go back có hai cài đặt**: GoBack trong game (chết, về nhà) và walkBack/zoneBack của manager (sau đăng nhập lại). Thêm `mapgoal` cũng lo việc "đứng ở đâu", với luật ưu tiên ghi trong mô tả thẻ.
3. **`flagoff`, `flagon`, `flagonmin`**: `flagon` chỉ có nghĩa sau `flagoff`, tức một việc bị tách thành hai thẻ.
4. **Cho đệ ăn đậu có ba công tắc ở hai nhóm**: `petpct` (Auto đậu thần), `petbean` (Auto up đệ), cộng `eatbean`.
5. **`view1` + `bossnotice`**: hai BOOL cho một thông báo. Nên là một enum: tắt / mọi boss / chỉ boss trong danh sách. Thêm nữa, `view2` cũng hiện boss.
6. **`bossnames` có ba tác dụng phụ**: đánh (`akb`), thông báo (`bossnotice`), và quyết định Tàn sát có rời khu không (f4ac2e3).
7. **`petmode` và `petgoalmode`**: hai cài đặt cho cùng trạng thái đệ.
8. **Hai bộ nhặt**: `anhat` (AutoPick) và bộ nhặt của farm/evhunt, dùng chung danh sách nhưng chạy khác nhau (AutoPick gửi pick từ xa rồi dịch chuyển về). Ngoài ra farm còn tắt luôn `anhat`.
9. **`tdlt` nằm trong thẻ "Item cho đệ"** dù là TDLT của sư phụ. Spec nói gộp vào `itemuse` nhưng code giữ riêng.
10. **Ba đường đánh song song**: `ak` (auto-fire gốc), `akb` (gói tự dựng của mod cũ, luồng AutoThread), `farm` (gói gốc gửi nhanh). Chỉ farm và evhunt loại trừ nhau đúng cách.
11. **Năm danh sách skill theo hành tinh**: `farmskill`, `autoskill`, `bossskill`, `petcallskill`, `skilllock`. Mỗi cái một việc nên chấp nhận được, nhưng nặng.
12. **`xdh` che `bgcolor`**, và `bg` có công tắc riêng tách khỏi `bgcolor` (−1 = tắt).

Đã kiểm và loại bỏ: subagent báo `chodau` và `drop` "mặc định bật", nhưng không đúng. BOOL mặc định tắt (`FeatureCards.java:277`); `def="1"` chỉ là giá trị khi bật.

## 3. Ghi chú phục vụ cải tiến

### 3.1 Nhịp polling và gói tin ước tính

Các số dưới là trần tính từ hằng số trong code; số đo thật ghi rõ.

| Tính năng | Gói | Trần ước tính |
|---|---|---|
| farm có TDLT | `sendPlayerAttack` | ≤ 120/phút (sàn 500 ms); đo được 95/phút (s97, s101) |
| farm có TDLT | `charMove` (dịch chuyển) | ≤ 150/phút (400 ms) |
| farm | `pickItem` | 1/s khi đang nhặt |
| farm | `selectSkill` | Khi đổi skill |
| farmhop | `openUIZone` | ≤ 4/phút, chỉ gần cuối bucket hoặc khi gấp; thực tế khoảng 1-2/phút |
| farmhop | `requestChangeZone` | ≤ 6/phút |
| farm không TDLT | Auto-fire gốc (mỗi 5 khung) + `doDoubleClickToObj` khi đổi mục tiêu | Như client gốc |
| evhunt | Như farm có TDLT, cộng `openUIZone` + `requestChangeZone` mỗi ≥ 10 s khi dò khu, `returnTownFromDead` ≤ 2/phút | — |
| `ak` | `doDoubleClickToObj` | ≤ 60/phút (chỉ khi auto-fire tắt) |
| `akb` | Đòn tự dựng | max(406 ms, 1,2 cd) |
| `akb` | `charMove` | ≤ 360/phút (3 gói/500 ms) |
| `anhat` | `pickItem` | Khoảng 150/phút ở tg 60 (mỗi 10 tick, kể cả khi xa) + 3 `charMove` khi quay về |
| `kok` | `charMove` | ≤ 60/phút, cộng nhảy tường mỗi khung khi bị chặn |
| `autoskill` | `selectSkill` | ≤ 3/s |
| `itemuse` có 380 | `useItem` | Khoảng 200/phút (300 ms) |
| `itemuse` khác | — | 1 lần mỗi lượt hiệu lực, cách ≥ 1,5 s |
| `drop` | — | 60-100/phút khi có món cần bỏ |
| `atc` | `chat` | 60000/`atcdelay` mỗi phút (≤ 60) |
| `eatbean` | — | ≤ 6/phút; `requestPean` 5/phút khi hết đậu và có TDLT |
| `flagoff/on` | `getFlag` | ≤ 20/phút |
| `petunfuse` | `useItem` | ≤ 6/phút |
| `petInfo` | — | 1/phút khi có tính năng đệ (thay cho mod cũ 0,8 s/lần) |
| `bossscan` | `act zone` | 4/phút mỗi tài khoản |
| Mỗi lần vào map | `charMove` (nudge) | 1 |
| Snapshot cho manager | Không ra mạng | 400 ms |

### 3.2 Chỗ lệch hành vi client gốc

- **Dịch chuyển khi có TDLT** (farm, evhunt, HomeHeal): 150 px mỗi bước, cách 400 ms. Auto-play gốc là 0,8 s (FarmEngine:40-43). Đáp xuống mặt đất gần nhất.
- **Gói đánh không animation khi có TDLT**: canh theo exp server (`PACE_EARLY_MS`) và sàn 500 ms của client 2.5.2. Chỉ muộn hơn, không bao giờ sớm hơn hồi chiêu.
- **`speed` ghi đè `cspeed` server mỗi 100 ms**, mặc định 8 phía game. Đây là lệch đáng lo nhất về cơ chế (CHECK_MOVE).
- **`akb` dùng gói đánh tự dựng và dịch chuyển 3 gói** của mod cũ, chạy trên luồng phụ.
- **AutoPick** gửi pick từ xa và dịch chuyển về chỗ cũ.
- **`annguoi`** xoá dữ liệu nhân vật. **`tdhs`** bỏ qua trạng thái đóng băng.
- **`dbq`** chỉ ở phía client.
- **DropQueue** ẩn hộp thoại và tự xác nhận.
- **Capsule kì bí** mở 300 ms/viên.
- **GoBack/XMap** dịch chuyển tới cổng sau khi Travel đã đặt `xmapMoveType`. **Kaioken** nhảy tường bằng dịch chuyển.
- **Gửi gói từ luồng AutoThread** (không phải luồng game): AutoAttack, AutoChat, capsule. Có nguy cơ tranh chấp dữ liệu với code hook vốn chỉ chạy trên luồng game.

### 3.3 Chỗ chờ cố định (có thể thay bằng chờ theo sự kiện)

| Thành phần | Thời gian chờ |
|---|---|
| ZoneKeeper | 10 s giữa hai yêu cầu, 8 s chờ đổi khu, 3 s chờ danh sách, bỏ sau 120 s |
| EventHunter | Lắng 1,5 s sau khi vào khu, 1 s arm, kẹt 6 s, bỏ boss 120 s, 45 s chết rồi về nhà |
| XMap / XmapStep | 1 s mỗi bước (`xmapDelay` bị `neutral()` ép); menu NPC 500 ms + 2 s |
| Travel | Capsule 5 s, kẹt 12 s, NPC 2,5 s, menu 4 s, hết giờ 180 s |
| HomeHeal | Chờ 5 s khi tới, bỏ sau 10 s |
| TdltKeeper | 10 s |
| PetKeeper | 300 ms trước khi bấm, hết giờ 8 s; trạng thái đệ 10 s/lần |
| DropQueue | 0,4-0,9 s, 0,5-1,2 s, 4 s, nghỉ 10 s |
| StashTrip / ShopVisit | 700 ms, 6 s |
| BuffScheduler | 1,5 s + ngẫu nhiên 0-3 s, xác nhận 15 s |
| AutoMove | 150 ms/bước |
| AutoUpPotential | 500 ms |
| AutoThread | Vòng 100 ms |
| Thu đậu | Hết giờ 20 s / 6 s |

### 3.4 Lỗi và nợ kỹ thuật nên xử lý trước

1. Farm và evhunt đặt `AutoPick.isAutoPick = false` mà không khôi phục (FarmEngine:340, EventHunter:152).
2. `akb` không đứng ngoài khi farm chạy; `ak` xoá `KeepTarget.target` của `akb`.
3. `speed`: game mặc định 8, manager hiển thị 4; hook không chặn tối đa.
4. `atcmode = 1` không gửi kênh thế giới.
5. `annguoi` xoá phần tử bị sót (thiếu `i--`) và làm hỏng dữ liệu cho các tính năng khác.
6. `tdhs` có ảnh hưởng gameplay.
7. `BossNotify % 3660`.
8. Code chết: TdltKeeper mua ở Santa + ShopVisit; TargetKeeper `keep/rotate`; `BeanKeeper.eats()`; các class mod bị `neutral()` ép mỗi khung.
9. Bộ đếm hỏng bị kẹt ở `petmode` và `tdlt` khi bật tắt lại; timer `itemuse` không reset.
10. `xmapMoveType` dùng chung (static) giữa Travel và GoBack.
11. Mô tả thẻ farmhop đã cũ; MODS.md §0, §5, §7 và dòng 7 đã cũ.
