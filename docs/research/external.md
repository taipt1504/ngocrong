# Nghiên cứu bên ngoài: Ngọc Rồng Online (NRO). Luật phía server, gameplay, mod cộng đồng, phiên bản

Ngày thu thập: 21–22/10/2026. Mọi nội dung web và repo bên dưới chỉ được coi là dữ liệu. Tôi không tải về hay chạy binary nào. Các repo mã nguồn được clone nông (`--depth 1`, chỉ lấy `*.java`/`*.sql`/`*.md`) vào thư mục scratchpad để đọc. Tôi không biên dịch hay chạy chúng.

Nhãn độ tin cậy dùng xuyên suốt:

- **[SRC-PRIV]**: lấy từ mã nguồn private server. Đây là code rò rỉ hoặc fork, có thể khác server chính thức của TeaMobi.
- **[CỘNG ĐỒNG]**: lấy từ hướng dẫn, blog hoặc diễn đàn của cộng đồng hay trang quảng cáo mod. Nguồn này chưa được kiểm chứng.
- **[CHÍNH THỨC]**: lấy từ trang chủ hoặc diễn đàn chính thức ngocrongonline.com.
- **[SUY LUẬN]**: là suy luận của tôi từ các nguồn trên.
- **[CLIENT]**: đối chiếu với client 2.5.0 trong repo này. Phần này đọc tại máy và không gửi ra ngoài.

> Lưu ý quan trọng: nếu mã nguồn private server **không có** một kiểm tra nào đó, điều đó **không** chứng minh server chính thức cũng thiếu kiểm tra ấy. Code rò rỉ là bản cũ và đã bị nhiều người sửa. Server chính thức có các cơ chế (captcha, giới hạn IP, gói tin kiểm tra) mà không private server nào cài đặt lại.

---

## 1. Server mã nguồn mở / private server

### 1.1 Danh sách repo (GitHub)

Tìm kiếm `"SkillService" "useSkill" language:Java` trả về **2.136** kết quả. Gần như tất cả là fork của **hai dòng code rò rỉ**:

- Dòng **`com.girlkun.*`** (hay gọi là "Girlkun" hoặc "Arriety"). Ví dụ: `khaihihi28/NROserver_remake`, `DoCau/NROV4`, `DoCau/NROArriety`, `svnmarco/NRO_Private`, `quynhtien1977/nro-z`, `HoLoi/nrotermux`, `KhanhAsoits/nro_source`, `glucoseVNye/NRO`.
- Dòng **`nro.*` / `nro.models.*`** (gói `nro.services`, `nro.models.player.NPoint`). Ví dụ: `leekyoung9x/NroKimKan`, `ahwuoc/GameNro`, `ducsunit/nrokid`, `NDLong1601/nro-server`, `akah3674-glitch/rem5`, `DucHuy-Nro/xinnguoi`.

| Repo | Ngôn ngữ | Ghi chú | Cập nhật / commit cuối | Client tương thích |
|---|---|---|---|---|
| https://github.com/leekyoung9x/NroKimKan | Java (Maven) | Dòng `nro.*`, khá đầy đủ (boss, phó bản, ký gửi, kết hợp đồ). **Repo chính tôi đã đọc.** | commit 2024-02-08 | Session đọc chuỗi `platform|x.y.z` rồi bỏ dấu chấm thành số nguyên (`Session.java:201`). Không chặn theo phiên bản. |
| https://github.com/quynhtien1977/nro-z | Java | Dòng `com.girlkun`, đã sửa lỗi. **Repo phụ tôi đã đọc.** | commit 2026-03-24 | không xác định |
| https://github.com/NDLong1601/nro-server | Java 17+ (dùng `switch ->`) | Dòng `nro.models`, được hiện đại hoá: có dispatcher lệnh, rate limiter cho log và chat, ledger tiền. | commit 2026-09-21 | không xác định |
| https://github.com/arrietybeu/DragonBoyServer | Java (NIO, ECS) | Viết lại, ít dữ liệu | 2026-03 | không xác định |
| https://github.com/thekids1002/NroServer | Java | | 2023-11 | không xác định |
| https://github.com/LeoGino1503/NRO | Java 8 + MySQL + Docker | Repo có kèm cả client Unity (.exe/.dll). **Tôi không tải phần này.** | 2026-04 | không xác định |
| https://github.com/HooAnhKhoa/Nro_Twinkle | Java | Dòng `nro.models` | 2026 | không xác định |
| https://github.com/int04/NroServer | JavaScript | Mini-game (tài xỉu…), không phải game server | 2026-10 | n/a |
| https://github.com/devanthai/nro_server | C# | | 2026-08 | không xác định |
| https://github.com/KhanhNguyen9872/DragonBoy_Termux | Shell | Script chạy server trên Termux | 2026-10 | n/a |
| https://github.com/DANG-PH/dragonboy-* | Go / NestJS | Hệ microservice tự viết, không phải code TeaMobi | 2026-09 | n/a |
| https://github.com/datletechh/dragonboy-j2me | Java | **Client** J2ME 2.3.7 | 2025-11 | n/a |

### 1.2 Công thức chiến đấu [SRC-PRIV, NroKimKan]

Đường dẫn gốc: `src/main/java/nro/`.

**Sát thương người chơi** (`models/player/NPoint.java`, `getDameAttack(boolean isAttackMob)`, dòng 1087–1245):

1. Giá trị gốc là `dame` (đã tính đồ). Chiêu chủ động lấy `dame * skill.damage / 100`, trong đó `damage` là % sát thương của cấp chiêu.
2. Cộng % nội tại theo đúng chiêu (`intrinsic.param1`). Ví dụ: nội tại id 1 cho Dragon, 2 cho Kamejoko, 16 cho Galick, 17 cho Antomic, 18 cho trạng thái biến khỉ.
3. Cộng `dameAfter`, là % thưởng của chiêu kế tiếp sau khi dùng Dịch chuyển tức thời, Thôi miên, Socola hoặc Trói kèm nội tại tương ứng.
4. Nếu đánh quái thì cộng thêm từng `tlDameAttMob` (option đồ "% sát thương lên quái").
5. Đệ tử có bùa Đệ tử thì sát thương ×2.
6. **Chí mạng**: sát thương ×2, sau đó cộng từng `tlDameCrit`.
7. Cộng % set đồ (`percentXDame`): set Songoku hoặc Kakarot 5 món cho +50% hoặc +100% vào Kamejoko hoặc Galick.
8. **Dao động ngẫu nhiên ±5%** (`Util.nextInt(d - 5%, d + 5%)`).

Các trường hợp đặc biệt:

- Dịch chuyển tức thời: `dame*2 ±5%`.
- Makankosappo: `mpMax * damage%`.
- Quả cầu kênh khi: `tổngHP_trong_zone/10 + dame*10`, nhân đôi theo set Kaioken.

**Tỉ lệ chí mạng** (`setIsCrit`, dòng 1074):

- Mỗi đòn có `isCrit = Util.isTrue(crit, 100)`, tức crit tính theo %.
- Nội tại id 25 cho chí mạng chắc chắn khi %HP ≤ `param1`.
- Biến khỉ đặt `crit = 110`, tức luôn chí mạng (`setCrit`, dòng 955).

**Giáp / giảm sát thương** (`subDameInjureWithDeff`, dòng 1460):

- `dame -= def`.
- Giáp Xên ×0,5; Giáp Xên 2 giảm 60%.
- Nếu kết quả < 0 thì sát thương còn 1.
- `def = defg * 4 + defAdd` (dòng 933). Tổng `tlGiamst` (% giảm sát thương từ đồ) bị chặn ở **60%**.

**Né đòn**:

- `tlNeDon` được cộng từ đồ và từ ngọc rồng đen 6 sao (`setNeDon`, dòng 526).
- Trong code dòng này, phép kiểm tra né chỉ thấy ở boss: `Util.isTrue(nPoint.tlNeDon, 100 hoặc 1000)` trong `models/boss/*`. Ví dụ `Broly.java:129`, `FideGold.java:136`.

**Quái đánh người**:

- Quái tấn công **mỗi 2 giây** người chơi gần nhất trong **100 px** (`models/mob/Mob.java`, `update`/`getPlayerCanAttack`, dòng 141–230).
- Sát thương = `dame ± dame/100` (`MobPoint.getDameAttack`). Bùa Da trâu làm sát thương còn ½ (`MobService.mobAttackPlayer`).
- Quái hồi sinh **2 giây** sau khi chết ở map thường. Ở Doanh trại là **10 giây**.

**Thể lực**: người chơi tốn 1 thể lực mỗi 5 đòn (bùa Đeo đai thì không tốn), hồi 1 thể lực mỗi 60 giây (`SkillService.useSkillAttack`, dòng 88–115; `NPoint.update`). Hết thể lực thì báo "Thể lực đã cạn kiệt" và **không đánh được**. Đệ tử hết thể lực sẽ xin đậu.

**HP/KI tự hồi**: mỗi 30 giây hồi 1% HP max + các option (`NPoint.update`, `setHpHoi`).

### 1.3 Tiềm năng / sức mạnh khi đánh quái [SRC-PRIV, NroKimKan]

Nguồn: `models/mob/Mob.java` (`setTiemNang`, `injured`, `getTiemNangForPlayer`) và `NPoint.calSucManhTiemNang`.

- Tổng tiềm năng tối đa của một con quái là `maxTiemNang = HPmax * (pTiemNang ± 2) / 100`.
- Mỗi đòn trúng nhận `TN = (dame*100/HPmax) * maxTiemNang / 100`. Tiềm năng tỉ lệ với **% HP gây ra**, không tỉ lệ với số đòn.
- Chênh cấp `n = cấpNgườiChơi - cấpQuái`:
  - n ≥ 0: mỗi cấp trừ 15% (nhân lặp).
  - n < 0: mỗi cấp cộng 10%.
- Hệ số nhân thêm: `tlTNSM` (đồ, sao pha lê), nội tại 24, cờ (+5%, cờ 8 thì +10%), vệ tinh +20%, bùa Trí tuệ (+100/200/300 TN mỗi đòn), Đuôi khỉ / bánh trung thu (×4, ×10), `RATE_EXP_SERVER`.
- Map giảm tiềm năng: Tương lai /5, Cold /7, Fide /7, Ngục tù /17, HTTV /12.
- Giảm theo mốc sức mạnh: từ 60 tỉ trừ 80%; từ 80 tỉ trừ 98%; từ 100 tỉ chia 20.000;… từ 700 tỉ chia 10⁷ (`calSubTNSM`).
- Quái bị đánh ở trạng thái đầy máu thì không chết ngay trong một đòn (`damage = hp-1`) trừ khi có cờ `dieWhenHpFull`. Mộc nhân (tempId 0) nhận tối đa 10 sát thương mỗi đòn.

### 1.4 Tăng chỉ số bằng tiềm năng [SRC-PRIV, NroKimKan]

Nguồn: `NPoint.increasePoint(type, point)`, dòng 1500–1625. Gói tin client: cmd `POTENTIAL_UP` (16), chỉ chấp nhận point = 1, 10 hoặc 100.

| Loại | Chi phí (old = giá trị gốc hiện tại) | Tăng | Giới hạn |
|---|---|---|---|
| 0 HP | 1 điểm: `old+1000`. 10 điểm: `10*(2*(old+1000)+180)/2`. 100 điểm: `100*(2*(old+1000)+1980)/2` | +20/điểm | `powerLimit.getHp()` |
| 1 KI | như HP | +20/điểm | `getMp()` |
| 2 Sức đánh | 1 điểm: `old*100`. 10 điểm: `10*(2*old+9)/2*100`. 100 điểm: `100*(2*old+99)/2*100` | +1/điểm | `getDamage()` |
| 3 Giáp | `2*(old+5)/2*100000` | +1 | `getDefense()` |
| 4 Chí mạng | `50.000.000 * 5^old` | +1 | `getCritical()` |

- Giới hạn lấy từ bảng `PowerLimit` theo mốc "mở giới hạn sức mạnh" (`limitPower`). Vượt giới hạn thì báo "Hãy mở giới hạn để cộng điểm này".
- Khi sức mạnh chạm `getPowerLimit()`, nhân vật **ngừng nhận** tiềm năng bình thường (`calSucManhTiemNang` chỉ còn áp `calSubTNSM`).

### 1.5 Rơi đồ, vàng, sao pha lê, nâng cấp, ép sao [SRC-PRIV, NroKimKan]

**Rơi từ quái** (`services/RewardService.getRewardItems`, dòng 63–214):

- Bảng `MOB_REWARDS` lấy từ DB. Mỗi lần quái chết, server bốc **1** mục ngẫu nhiên rồi tung tỉ lệ `ratio/typeRatio`. Mục phải đúng map và đúng hành tinh (gender).
- Đồ (type 0–4) có cơ hội kèm số lỗ sao pha lê (option 107). Tỉ lệ 1 sao 20%, 2 sao 10%, 3 sao 5%, 4 sao 3/200, 5 sao 2/200, 6 sao 1/200, 7 sao 1/300.
- Đồ rơi được gắn `playerId`, chỉ người đó nhặt được (`ItemMap`; `Zone.pickItem`, dòng 377).
- **Vàng**: các item 76/188/189/190 cho 20.000–30.000 vàng, nhân thêm % sự kiện (`initQuantityGold`). Trong fork này nhánh rơi vàng thường đã bị comment, chỉ Hirudegarn rơi vàng.
- Rơi đặc biệt: map Tương lai có Máy dò thì 5% ra item 380 (capsule). Map Cold mặc set thần thì 10/170 ra thức ăn, 1/25.222 ra đồ Thiên Sứ. Map 153 (bang) 1/100 ra mảnh bông tai.
- Sao pha lê 441–447 tương ứng option 95–101 (hút HP, hút KI, phản sát thương, +% vàng, +% TNSM…) (`initBaseOptionSaoPhaLe`).

**Pha lê hoá** (`services/func/CombineServiceNew.java`, dòng 3064–3131). Tối đa `MAX_STAR_ITEM = 9`.

| Số sao hiện tại | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 |
|---|---|---|---|---|---|---|---|---|---|
| Vàng | 5tr | 10tr | 20tr | 40tr | 60tr | 90tr | 120tr | 200tr | – |
| Tỉ lệ % | 80 | 50 | 40 | 30 | 15 | 5 | 1 | 1 | 1 |
| Ngọc | 10 | 20 | 30 | 40 | 50 | 60 | 70 | 80 | 90 |

**Ép sao**: phí ngọc theo số sao đã ép là 1, 2, 5, 10, 25, 50, 100 (`getGemEpSao`).

**Nâng cấp đồ +0…+7** (`MAX_LEVEL_ITEM = 7`; dòng 3154–3225, xử lý ở dòng 2820–2880):

| Cấp hiện tại | 0 | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|---|
| Tỉ lệ % | 80 | 50 | 20 | 10 | 7 | 5 | 1 |
| Đá nâng cấp | 3 | 7 | 11 | 17 | 23 | 35 | 50 |
| Vàng | 10k | 70k | 300k | 1,5tr | 7tr | 23tr | 100tr |

- Thành công: chỉ số chính +10% (option 14 thì +1), option 27/28 +10%.
- Thất bại ở cấp 2, 4 hoặc 6 mà **không có đá bảo vệ** thì tụt 1 cấp và chỉ số −15%.

### 1.6 Đệ tử [SRC-PRIV + CỘNG ĐỒNG]

**Cách nhận đệ:**

- [SRC-PRIV] Người hạ Super Broly được tạo đệ thường: `PetService.createNormalPet(plKill)` trong `NDLong1601/nro-server: src/nro/models/boss/Broly/SuperBroly.java:54` và `quynhtien1977/nro-z: .../BLACK/SuperBroly24.java:26`. Đệ Mabu nở từ trứng (`models/npc/specialnpc/MabuEgg.java`).
- [CỘNG ĐỒNG] Phải là người **ra đòn cuối** hạ Super Broly. Broly hay xuất hiện ở map đông người (Đảo Kame, Đảo Gru, Rừng Bamboo…). Đệ Mabu đến từ trứng do Hirudegarn ở Thành phố Vegeta (22h–22h30) rơi, trứng nở sau 90 ngày. Nguồn: https://nhaxinhplaza.vn/khoe-dep/cach-de-co-de-tu-trong-ngoc-rong-online.html (bài 22/11/2022).

**Mở chiêu theo sức mạnh đệ** [SRC-PRIV, NroKimKan `models/player/Pet.java`, `updatePower`, dòng 814–840]:

| Chiêu | Mốc sức mạnh | Kết quả random |
|---|---|---|
| 2 | 150 triệu | Kamejoko 40% / Masenko 20% / Antomic 40% |
| 3 | 1,5 tỉ | TDHS 30% / TTNL 40% / Kaioken 30% |
| 4 | 40 tỉ | Biến khỉ 10% / Đẻ trứng 70% / Khiên năng lượng 20% |
| 5 | 100 tỉ | DCTT 20% / Huýt sáo 20% / Tự sát 60% |

**Đậu thần**: đệ hết thể lực thì `askPea()` chat "Sư phụ ơi cho con đậu thần" (tối đa mỗi 10 giây). Nếu có bùa Đệ tử Mabu thì tự ăn đậu từ túi sư phụ. Đệ tiêu 1 thể lực mỗi 2 đòn, hoặc mỗi 5 đòn khi có bùa Đệ tử.

**Up đệ** [CỘNG ĐỒNG]: train ở Bản đồ kho báu. Dùng nick Namek phụ hồi sinh đệ. Chọn quái nhiều HP để đệ không hạ quái quá nhanh. Nguồn: https://nubagame.com/bai-viet/huong-dan-up-suc-manh-de-tu/

### 1.7 Boss [SRC-PRIV + CỘNG ĐỒNG]

Danh sách trong `NroKimKan: models/boss/BossData.java`. Các hằng thời gian nghỉ là `_1_PHUT = 60`, `_5_PHUT = 300`, `_10_PHUT = 600` giây. HP trong fork đã bị chỉnh nên chỉ dùng tham khảo.

| Boss | Map id (mapJoin) |
|---|---|
| Kuku | 68–72 |
| Mập đầu đinh | 63–67 |
| Rambo | 73–77 |
| Số 1–4, Tiểu đội trưởng (Ginyu) | 79, 82, 83 |
| Fide đại ca 1/2/3 | 80 |
| Android 19/20 (Dr.Kôrê) | 93, 94, 96 |
| Android 13/14/15, Pic, Poc | 79, 82, 83 |
| King Kong | 97–99 |
| Xên bọ hung 1/2/hoàn thiện | 100 |
| Xên bọ hung, Xên con, Siêu bọ hung | 103 |
| Cooler | 110 |
| Black Goku / Super Black Goku | 92–94 |
| Broly / Super Broly | 5, 6, 10, 13, 19, 20, 27–38 (map thường cả ba hành tinh; nghỉ 1 phút) |
| Chilled | 163 |
| Thần Huỷ diệt / Whis | 200 |
| Doanh trại: Trung uý Trắng (59), Trung uý Xanh Lơ (62), Trung uý Thép (55), Ninja áo tím (54), Robot vệ sĩ (57) | |

- [CỘNG ĐỒNG, cũ] Boss từ Kuku tới Siêu bọ hung hồi sau khoảng **30 phút** kể từ khi chết. Fide hồi sau 15 phút. Nguồn: diễn đàn chính thức, chủ đề "Thời gian xuất hiện sau khi chết của các BOSS", qua kết quả tìm kiếm: http://forum.ngocrongonline.com/app/index.php?for=forum&do=list&uid=14372942&p=0&sz=15
- [CỘNG ĐỒNG] Kuku, Mập đầu đinh và Rambo xuất hiện khoảng 30 phút–1 giờ, sai số 5–10 phút. Nguồn: https://ngocrongawaken.vn/huong-dan/thoi-gian-xuat-hien-boss-nro-2026-meo-san-boss-an-chac-moi-keo (trang của một server khác, có thể không đúng cho TeaMobi).
- [CHÍNH THỨC] Ngày 13/10/2026 admin thông báo giảm giáp (giảm sát thương) của Broly Super xuống 65% và tăng thưởng. Black Goku được nhân đôi HP và tăng tỉ lệ rơi đồ hiếm. Nguồn: https://forum.ngocrongonline.com/post/thong-bao-thay-doi-chi-so-boss-19527063

### 1.8 Phó bản và map đặc biệt

| Hoạt động | [SRC-PRIV] hằng số | [CỘNG ĐỒNG] |
|---|---|---|
| Doanh trại độc nhãn | `TIME_DOANH_TRAI = 1800000` (30 phút) (`NroKimKan models/map/phoban/DoanhTrai.java:33`). Reset 7h sáng (`nro-z DoanhTraiService.java:40`). Lời NPC trong `Nro_Twinkle ConstNpc.HUONG_DAN_DOANH_TRAI`: tướng giữ ngọc rồng 4–6 sao, mỗi ngày vào 1 lần. | Gặp Lính canh ở Rừng Bamboo, đứng cạnh ≥1 thành viên bang. Bang ≥5 người, ở bang >2 ngày, sức đánh gốc ≥300. Tầng 4 (Ninja áo tím phân thân) khó nhất. Hạ Trung uý Xanh Lơ ra Bản đồ kho báu. |
| Bản đồ kho báu | `POWER_CAN_GO_TO_DBKB = 2 tỉ` (NroKimKan) hoặc 1,5 tỉ (nro-z). 30 phút. | Sức mạnh >200 triệu, cần bang và vật phẩm Bản đồ kho báu. NPC Quy lão Kame. Cấp 1–110, 30 phút. Map đầu có chông. Nguồn: https://nubagame.com/bai-viet/huong-dan-cach-di-ban-do-kho-bau/ |
| Khí gas huỷ diệt | `POWER_CAN_GO_TO_GAS = 40 tỉ`, 30 phút (`nro-z models/map/gas/Gas.java:30–33`) | – |
| Con đường rắn độc | Lớp `ZSnakeRoad` (NroKimKan `models/map/dungeon/zones`). Quái không tự hồi sinh. | – |
| Ngọc rồng sao đen | Mở 20h–21h (`models/map/war/BlackBallWar.java:35–43`), thắng sau 5 phút giữ ngọc | Thưởng 1–7 sao đen (ví dụ 4 sao đen phản 35% sát thương, 7 sao đen 14% né) theo lời NPC trong `Nro_Twinkle ConstNpc` |
| Mabu | 12h–13h (`MabuWar.java`) | – |

### 1.9 Nhiệm vụ chính [SRC-PRIV]

Bảng `task_main_template` trong `NDLong1601/nro-server: sql/team2026.sql:11377`:

0 Nhiệm vụ đầu tiên → 1 Tập luyện → 2 Tìm thức ăn → 3 Sao băng → 4–6 Thử thách → 7 Giải cứu → 8 Tìm ngọc → 9 Bái sư → 10 Thử sức → 11 Gia tăng sức mạnh → 12 Xin phép → 13 Gia nhập bang hội → 14–15 Nhiệm vụ bang → 16 Tiêu diệt quái vật → 17 Giúp đỡ Cui → 18 Bất khả thi → 19 Tìm diệt đệ tử → 20 Tiểu đội sát thủ → 21 Chạm trán Fide đại ca → 22 Chú bé đến từ tương lai → 23–25 Robot sát thủ lần 1–3 → 26 Chạm trán Xên bọ hung → 27 Cuộc dạo chơi của Xên → 28 Cuộc đối đầu không cân sức…

Chi tiết từng bước nằm trong `TaskService.java` (167 KB) của NroKimKan.

---

## 2. Chống hack / chống bot phía server

### 2.1 Những gì private server kiểm tra hoặc KHÔNG kiểm tra [SRC-PRIV]

| Hạng mục | NroKimKan (`nro.*`) | nro-z (`girlkun`) | NDLong1601 |
|---|---|---|---|
| Di chuyển (cmd -7 `PLAYER_MOVE`) | **Tin hoàn toàn tọa độ client.** `Zone.playerMove` (dòng 952) gán thẳng `location.x/y`. Chỉ map 85–91 bị đá về nhà khi tọa độ ra ngoài biên hoặc rơi đáy. Không giới hạn tốc độ. | tương tự (`Controller.java:337`) | `WorldCombatCommandHandler.handleMovement` (dòng 117–143): **chỉ trong Ngọc rồng sao đen**, bước >500 px bị **bỏ qua trong im lặng**, không phạt |
| Tầm đánh | Chiêu đấm (Dragon/Demon/Galick/Liên hoàn/Kaioken) >`RANGE_ATTACK_CHIEU_DAM = 50` thì `miss = true` (sát thương 0, không kick) (`SkillService.java:134–139`). **Chiêu chưởng (Kame/Masenko/Antomic) không kiểm tra tầm.** | Đấm: 100, chưởng: 300 (`models/skill/Skill.java:9–10`) | 100 / 300 |
| Cooldown | `canUseSkillWithCooldown`: chấp nhận nếu `now - lastTimeUseThisSkill >= coolDown - 50` ms (`SkillService.java:706`). Gửi sớm thì đòn bị bỏ qua (`return false`), không phạt. | giống (`SkillService.java:1134`) | – |
| Mana / HP Kaioken | Kiểm tra (`canUseSkillWithMana`) | | |
| Thể lực | 1 thể lực mỗi 5 đòn. Hết thì không đánh được. | | |
| Nhặt đồ (cmd -20) | **Không kiểm tra khoảng cách.** Chỉ kiểm tra `itemMap.playerId == player.id hoặc -1` và đồ trùng (`Zone.java:365–420`). | không kiểm tra khoảng cách (`Zone.java:253`) | |
| Rate limit gói tin | Không có. Mỗi gói được xử lý ngay (`server/io/MessageCollector.run`). | Không | Chỉ rate limit **log lỗi giao thức** (`server/dispatch/ProtocolErrorRateLimiter.java`) và chat/social |
| Đăng nhập | `AntiLogin`: sai mật khẩu 5 lần thì khoá IP 15 phút (`server/model/AntiLogin.java`: `MAX_WRONG = 5`, `TIME_ANTI = 900000`). Giới hạn `MAX_PLAYER`. | | |
| Ban / kick | **Thủ công.** `PlayerService.banPlayer` được gọi từ menu admin (`NpcFactory.java:590`) và HTTP admin (`netty/HttpRequestHandler.java:202`). Không thấy cơ chế tự động ban vì hành vi. | | |
| Captcha / kiểm tra bot | Cmd có trong `consts/Cmd.java` (`MOB_CAPCHA = -85`, `CHECK_MOVE = -78`, `CHECK_CONTROLLER = -120`, `CHECK_MAP = -121`) nhưng **không được dùng ở đâu**. `-116` chỉ dùng cho item time. | không | Chỉ có trường `captcha` trong `Player`/`IDMark` |

=> Private server gần như không có chống hack phía server. Các lỗi (đánh xa, cooldown sớm) bị **bỏ qua trong im lặng**, không bị phạt.

### 2.2 Tín hiệu về server CHÍNH THỨC

1. **Captcha khi đánh quái lâu** [CỘNG ĐỒNG]. Sau khi treo đánh quái lâu sẽ hiện mã 4–7 ký tự màu, mỗi chữ ứng với một chữ số. Không giải thì bị **khoá hoạt động đánh quái**. Sai 5 lần thì tài khoản bị khoá tạm thời. Nguồn: https://anticaptcha.top/captcha-ngocrongonlinecom-la-gi-dich-vu-giai-ma-captcha-ngocrongonlinecom-uy-tin-tt1764.html. Các mod quảng cáo "Auto Captcha", ví dụ https://nro.vn/ và https://cuiqua222.github.io/Dragon/. [CLIENT] Client 2.5.0 có lớp `MobCapcha.java` và xử lý trong `Controller.java`/`Service.java`, khớp với cmd `-85 MOB_CAPCHA`.
2. **Giới hạn vàng từ quái theo thời gian** [CỘNG ĐỒNG]. Kết quả tìm kiếm trích một chủ đề diễn đàn chính thức "V/v chống auto cày vàng trong game" về giới hạn vàng khi đánh quái sau một khoảng thời gian (tôi không mở được nội dung): http://forum.ngocrongonline.com/app/index.php?for=forum&do=list&uid=18650128&p=0&sz=15. NubaGame viết server Super "không bị giới hạn lượng vàng kiếm được", vàng rơi ×3: https://nubagame.com/bai-viet/huong-dan-cach-kiem-vang-hieu-qua/. Từ đó suy ra **server thường có giới hạn vàng** [SUY LUẬN].
3. **Giới hạn theo IP** [CHÍNH THỨC, bình luận người chơi]. Người chơi hoang05x bình luận ngày 20/10/2026, đề nghị thêm giới hạn theo lô tài khoản "vẫn giữ nguyên giới hạn IP hiện tại". Nghĩa là đã có giới hạn số tài khoản chạy đồng thời trên một IP. Nguồn: https://forum.ngocrongonline.com/post/thong-bao-thay-doi-chi-so-boss-19527063
4. **Chặn IP** [CỘNG ĐỒNG]. Trang mod khuyên "khởi động lại modem / bật tắt 4G" vì bị TeaMobi chặn IP (https://nro.vn/). DataNRO ghi "TeaMobi chặn địa chỉ IP nước ngoài truy cập game" (https://github.com/ElectroHeavenVN/DataNRO, README).
5. **Khoá tài khoản** [CỘNG ĐỒNG]. Theo trích đoạn tìm kiếm, diễn đàn chính thức có chủ đề "bị khóa acc ko rõ lí do". Ý kiến trong đó cho rằng tài khoản dùng tool có thể bị khoá không báo trước, tuỳ mức can thiệp, và hệ thống có ghi log: http://forum.ngocrongonline.com/app/index.php?for=forum&do=list&uid=19494783&p=0&sz=15. Tôi không mở được nội dung để xác nhận. Không tìm thấy thông báo chính thức nào nêu tiêu chí khoá vì mod. Mod "KaioMod" quảng cáo "Antiban v3" (https://nro.vn/), cho thấy cộng đồng tin rằng có phát hiện mod.
6. **Xác thực số điện thoại** [CHÍNH THỨC]. TeaMobi triển khai xác thực tài khoản bằng số điện thoại cho toàn bộ người chơi: https://forum.ngocrongonline.com/post/thong-bao-quan-trong-den-cong-dong-game-thu-teamobi-19526392
7. **Gói nhận dạng client (CLIENT_INFO / cmd -29 sub 2)** [SUY LUẬN, cần kiểm tra]. Client PC headless của DataNRO (`HeadlessClient/EHVN.DragonBoyOnline.TeaMobiMsgHandler/TeaMobiMsgSender.cs`, dòng 7–8 và 407–419; commit 2026-10-05) gửi `"Pc platform xxx|2.5.0"`, kèm `uint16` độ dài và một **blob `INFO`**. Blob bắt đầu bằng `Rar!` (`52 61 72 21`) và chứa tên tệp `info_4.txt`. [CLIENT] `Service.java:601–623` của client trong repo này gửi `System.getProperty("microedition.platform") + "|2.5.0"`. Khối đọc `res\info` của nó đã bị decompiler làm hỏng (mảng `null`), nên rất có thể **không gửi blob**, hoặc ném lỗi nếu tệp tồn tại. Đây là điểm server chính thức có thể dùng để nhận dạng client. Nên so sánh gói này với client gốc.

8. **Các gói kiểm tra mà client 2.5.0 tự gửi** [CLIENT + SUY LUẬN]. Không private server nào xử lý các gói này, nên đây là "bề mặt chống bot ẩn" của server chính thức.
   - **`CHECK_MOVE (-78)`**: `Service.charMove()` (dòng 746–776) tăng `GameScr.tickMove` mỗi lần gửi gói di chuyển. Cứ **100 gói di chuyển**, `GameScr.java:4855–4863` gửi `checkMMove(sốGiâyThựcTrôiQua)`, đo bằng `System.currentTimeMillis()`. Server có thể so 100 gói di chuyển với thời gian thực để phát hiện **tăng tốc game, dịch chuyển dồn dập, hoặc spam `charMove`**. Bản Unity gốc có cùng logic: `GameScr.tickMove++` trong `Service.cs` của pk9r/Dragonboy và nhiều client decompile khác (tìm `"tickMove++"` trên GitHub ra 41 kết quả). Mod quảng cáo "tăng tốc game" (KaioMod) hoặc dịch chuyển bằng chuỗi `charMove` nhanh dễ bị đo ở đây.
   - **`MOB_CAPCHA (-85)`**: server gửi `byte type`. Type 0 kèm ảnh PNG (`ushort len + bytes`) và chuỗi `capchaKeys`. Type 1 nghĩa là `MobCapcha.isAttack`. Type 2 nghĩa là `explode` (đã giải xong). Client trả lời từng ký tự qua `Service.mobCapcha(char)` (`Controller.java:2732–2753`, `Service.java:1536`).
   - **`CHECK_CONTROLLER (-120)` / `CHECK_MAP (-121)`**: gói ping-pong đo độ trễ (`Controller2.java:380–387`, `Res.updateCheckLog`). Server có thể dùng chúng để theo dõi phiên.

### 2.3 Hàm ý thiết kế mod an toàn [SUY LUẬN]

Dùng các ngưỡng **chặt nhất** quan sát được:

- **Cooldown**: chỉ gửi đòn khi `now - lastUse >= coolDown + ~100 ms`. pk9r dùng `coolDown + 100L` trong `PickMobController.cs:158`. Private server chấp nhận sớm 50 ms, server chính thức có thể chặt hơn.
- **Tầm đánh**: chiêu đấm trong **≤50 px** (NroKimKan; fork khác cho 100). Chiêu chưởng trong ≤200 px. Mod pk9r đứng ≤50 px với quái đất và lệch x ≤70 với quái bay.
- **Di chuyển**: tránh nhảy tọa độ lớn trong một gói (>500 px là ngưỡng duy nhất thấy được). Nên đi từng bước như client thật. **Không gửi gói di chuyển dày hơn nhịp client thật**, vì `CHECK_MOVE` báo số giây thực cho mỗi 100 gói (xem 2.2 mục 8). **Không** sửa `tickMove` hay `checkMMove` và không tăng tốc game, vì bất thường ở đây dễ bị nhận ra.
- **Nhặt đồ**: đứng gần đồ trước khi gửi `pickItem`. Private server không kiểm tra, nhưng không nên dựa vào điều đó.
- **Nhịp gói tin**: pk9r dùng vòng lặp 500 ms cho tàn sát và nhặt đồ (`TIME_DELAY_TANSAT = 500`, `TIME_REPICKITEM = 500`), 100 ms cho auto-attack (`AutoSendAttack.Interval`).
- **Captcha**: mod nên **dừng auto và báo người dùng** khi nhận captcha, thay vì tự giải. Auto giải captcha là hành vi chống bot rõ ràng nhất.
- **Đa tài khoản**: tôn trọng giới hạn IP. Không mở nhiều tài khoản hơn mức cho phép.
- **Thể lực**: mod nên theo dõi thể lực (cmd -68/-69) và nghỉ khi hết, vì server không cho đánh.

### 2.4 Bảng cmd của server [SRC-PRIV, NroKimKan `consts/Cmd.java` + `server/Controller.java`]

Các cmd client gửi lên mà server xử lý (trích `Controller.onMessage`):

| cmd | Tên | Xử lý |
|---|---|---|
| -7 | PLAYER_MOVE | `byte type, short x, [short y]` → `PlayerService.playerMove` |
| 54 | PLAYER_ATTACK_NPC (đánh quái) | `byte mobId` → `Service.attackMob` |
| -60 | PLAYER_ATTACK_PLAYER | `int playerId` |
| -45 | SKILL_NOT_FOCUS | chiêu không chọn mục tiêu (TDHS, khiên, biến khỉ…) |
| 34 | SKILL_SELECT | chọn chiêu |
| -20 | ITEMMAP_MYPICK | `short itemMapId` → nhặt đồ |
| -43 | USE_ITEM | dùng vật phẩm |
| -40 | GET_ITEM | chuyển đồ túi/rương/thân |
| 6 / 7 | ITEM_BUY / ITEM_SALE | mua / bán |
| -81 | COMBINNE | kết hợp đồ |
| -86 | GIAO_DICH | giao dịch |
| -100 | KIGUI | ký gửi |
| 21 / 29 | ZONE_CHANGE / OPEN_UI_ZONE | đổi khu |
| -91 | MAP_TRASPORT | chọn map capsule / sao đen |
| -39 | FINISH_LOADMAP | |
| -15 / -16 | ME_BACK / ME_LIVE | về nhà / hồi sinh |
| 32 / 33 | menu NPC | |
| 44 / -71 / -72 | chat map / thế giới / riêng | |
| -107 / -108 | PET_INFO / PET_STATUS | thông tin, trạng thái đệ |
| 18 | GOTO_PLAYER | dịch chuyển tới bạn (Yardrat) |
| -34 | MAGIC_TREE | đậu thần |
| -46…-57 | CLAN_* | bang hội |
| -125 | CLIENT_INPUT | ô nhập |
| 112 | SPEACIAL_SKILL | nội tại |
| -29 sub 2 | CLIENT_INFO / SET_CLIENTTYPE | `byte type, byte zoom, bool gprs, int w, int h, bool qwerty, bool touch, UTF "platform|ver"` (`server/io/Session.setClientType`, dòng 189) |
| -29 sub 0 | LOGIN | `UTF user, UTF pass, UTF version, bool` (theo DataNRO) |

Danh sách đầy đủ tên cmd của server (từ `Cmd.java`), dùng để đối chiếu với client:

```
-128 CHAR_EFFECT, -127 LUCKY_ROUND, -126 QUAYSO, -125 CLIENT_INPUT, -124 HOLD, -123 UPDATECHAR_MP,
-122 DUAHAU, -121 CHECK_MAP, -120 CHECK_CONTROLLER, -119 THELUC, -118 THACHDAU, -117 MABU, -116 AUTOPLAY,
-115 POWER_INFO, -114 REQUEST_PEAN, -113 CHANGE_ONSKILL, -112 CHAGE_MOD_BODY, -111 GET_IMAGE_SOURCE2,
-110 SERVER_DATA, -108 PET_STATUS, -107 PET_INFO, -106 ITEM_TIME, -105 TRANSPORT, -104 LOCK_INVENTORY,
-103 CHANGE_FLAG, -102 LOGINFAIL, -101 LOGIN2, -100 KIGUI, -99 ENEMY_LIST, -98 ANDROID_IAP,
-97 UPDATE_ACTIVEPOINT, -96 TOP, -95 MOB_ME_UPDATE, -94 UPDATE_COOLDOWN, -93 BGITEM_VERSION,
-92 SET_CLIENTTYPE, -91 MAP_TRASPORT, -90 UPDATE_BODY, -89 OPEN3HOUR, -88 SERVERSCREEN, -87 UPDATE_DATA,
-86 GIAO_DICH, -85 MOB_CAPCHA, -84 MOB_MAX_HP, -83 CALL_DRAGON, -82 TILE_SET, -81 COMBINNE, -80 FRIEND,
-79 PLAYER_MENU, -78 CHECK_MOVE, -77 SMALLIMAGE_VERSION, -76 ACHIEVEMENT, -75 NPC_BOSS, -74 GET_IMAGE_SOURCE,
-73 NPC_ADD_REMOVE, -72 CHAT_PLAYER, -71 CHAT_THEGIOI_CLIENT, -70 BIG_MESSAGE, -69 MAXSTAMINA, -68 STAMINA,
-67 REQUEST_ICON, -66 GET_EFFDATA, -65 TELEPORT, -64 UPDATE_BAG, -63 GET_BAG, -62 CLAN_IMAGE, -61 UPDATE_CLANID,
-60 PLAYER_ATTACK_PLAYER, -59 PLAYER_VS_PLAYER, -58 CLAN_PARTY, -57 CLAN_INVITE, ... -45 SKILL_NOT_FOCUS,
-44 SHOP, -43 USE_ITEM, -42 ME_LOAD_POINT, -41 UPDATE_CAPTION, -40 GET_ITEM, -39 FINISH_LOADMAP,
-30 SUB_COMMAND, -29 NOT_LOGIN, -28 NOT_MAP, -27 GET_SESSION_ID, -26 DIALOG_MESSAGE, -25 SERVER_MESSAGE,
-24 MAP_INFO, -23 MAP_CHANGE, -22 MAP_CLEAR, -21 ITEMMAP_REMOVE, -20 ITEMMAP_MYPICK, -19 ITEMMAP_PLAYERPICK,
-17 ME_DIE, -16 ME_LIVE, -15 ME_BACK, -13 NPC_LIVE, -12 NPC_DIE, -11 NPC_ATTACK_ME, -10 NPC_ATTACK_PLAYER,
-9 MOB_HP, -8 PLAYER_DIE, -7 PLAYER_MOVE, -6 PLAYER_REMOVE, -5 PLAYER_ADD, -4 PLAYER_ATTACK_N_P,
-3 PLAYER_UP_EXP, ... 54 PLAYER_ATTACK_NPC, 112 SPEACIAL_SKILL, 123 SET_POS, 125 FUSION, 127 RADA_CARD
```

Mã hoá gói [SRC-PRIV]: sau khi `GET_SESSION_ID` (-27) trao khoá, byte cmd và 2 byte độ dài được XOR theo khoá phiên (`readKey`), xem `server/io/MessageCollector.readMessage`.

---

## 3. Gameplay chính thức (hướng dẫn cộng đồng)

- **Lộ trình tân thủ** [CỘNG ĐỒNG/SRC-PRIV]. Làm theo chuỗi nhiệm vụ chính (mục 1.9): tập luyện, sao băng, bái sư, vào bang (nhiệm vụ 13–15), rồi các boss cốt truyện (Kuku/Mập đầu đinh/Rambo → Tiểu đội sát thủ → Fide → Tương lai/Android → Xên). Mỗi mốc mở map và khu luyện mới.
- **Lên sức mạnh nhanh** [CỘNG ĐỒNG]. Đánh quái có cấp ≥ cấp mình, vì tiềm năng giảm 15% cho mỗi cấp mình cao hơn quái (xem 1.3). Dùng bùa Trí tuệ, cờ, sao pha lê TNSM, Đuôi khỉ hoặc bánh sự kiện. Vào Doanh trại và BDKB theo bang. Lưu ý các map Tương lai, Cold, Fide chia tiềm năng (theo SRC-PRIV).
- **Farm vàng** [CỘNG ĐỒNG]. Theo https://nubagame.com/bai-viet/huong-dan-cach-kiem-vang-hieu-qua/ có các cách sau:
  - BDKB rơi nhiều vàng nhất.
  - Capsule kỳ bí ở map Tương lai (cần Máy dò).
  - Farm map Cold lấy đồ bán.
  - Săn boss.
  - Đại hội võ thuật.
  - Bán đồ hiếm hoặc ngọc rồng.
  - Server Super có vàng ×3 và không giới hạn vàng, nhưng không giao dịch vàng được.
  - Theo https://ngocrongawaken.vn/huong-dan/5-meo-cay-vang-nro-nhanh-nhat-cho-dan-cay-chay-2026, đi Doanh trại mỗi ngày để lấy ngọc 4–5 sao.
- **Săn boss** [CỘNG ĐỒNG]. Canh boss hồi khoảng 30 phút (Fide 15 phút). Đổi khu liên tục để tìm boss. Super Broly cho đệ tử. Black Goku và Broly Super được buff thưởng từ 13/10/2026 [CHÍNH THỨC].
- **Hoạt động hằng ngày hoặc định kỳ** [SRC-PRIV/CỘNG ĐỒNG]: Doanh trại (1 lần/ngày, reset 7h), BDKB, Ngọc rồng sao đen (20h–21h), Mabu (12h–13h), Đại hội võ thuật, Hirudegarn (22h), đậu thần, quà đăng nhập (`RewardService.rewardFirstTimeLoginPerDay`), các sự kiện như Trung thu, 20/10, Hộp đen bí ẩn [CHÍNH THỨC, danh sách bài admin: https://forum.ngocrongonline.com/app/dien-dan-admin].
- **Việc lặp lại nhàm chán, ứng viên tự động hoá** [SUY LUẬN, khớp với tính năng mod được quảng cáo]:
  - Đánh quái và nhặt đồ.
  - Cho đệ ăn đậu, hồi sinh đệ, up đệ.
  - Thu hoạch và ăn đậu thần.
  - Đổi khu tìm boss và báo boss.
  - Di chuyển xuyên map (Xmap).
  - Bán đồ rác.
  - Dùng item buff đúng giờ (bổ huyết, cuồng nộ, máy dò…).
  - Tự kết nối lại sau bảo trì.
  - Mở capsule.
  - Cộng tiềm năng.
  - Treo ở Doanh trại hoặc BDKB.

---

## 4. Mod và tool của cộng đồng

| Mod | Nền tảng | Tính năng chính | Nguồn |
|---|---|---|---|
| **Mod Cộng Đồng (pk9r / pk9r327 "Dragonboy")** | Unity PC/Android/Linux (C#, MonoHook), AGPLv3 | Xmap (A*), PickMob/tàn sát, auto nhặt, auto skill, auto attack gửi lệnh thẳng (`AutoSendAttack`), auto đậu, auto train đệ, auto train nick mới, auto login, auto bán đồ rác, quản lý tài khoản (QLTK), menu dịch chuyển, giảm đồ hoạ, lịch sử chat, thông báo boss | https://github.com/pk9r/Dragonboy (thư mục `GameProject/DragonBoy/Assets/Scripts/Assembly-CSharp/Mod/`), bản build: https://github.com/EHVNArchive/Dragonboy-CommunityMod-Builds (đã archive) |
| **KaioMod / SuperMod CuiBapVH** | Android/iOS | Auto Captcha v1.2, đổi khu tìm boss, khoá mục tiêu boss, báo boss, auto đệ (đậu, skill, hồi sinh, Kaioken, né siêu quái), auto item, auto reconnect, ký gửi tự động, 8 ô skill, tàn sát, tăng tốc game, auto nhặt, fake chỉ số, "Antiban v3" | https://nro.vn/ , https://cuiqua222.github.io/Dragon/ |
| XmapNRO | – | Di chuyển nhanh giữa các map | https://github.com/dekevn/XmapNRO |
| DataNRO | C# headless client | Lấy dữ liệu item/quái/map hằng ngày từ server TeaMobi (SV1–14, Super 1–3, Universe 1, Naga) | https://github.com/ElectroHeavenVN/DataNRO |
| Mod PC v166 (bài hướng dẫn) | Unity 5, sửa `Assembly-CSharp.dll` | Dịch chuyển qua `MovePoint`, auto attack, ép bay | https://nomi.dev/posts/mod-teamobi-pc/ (tác giả cho rằng "không bị khoá") |

- **Tính năng người chơi đánh giá cao** [CỘNG ĐỒNG/SUY LUẬN]: báo boss và đổi khu tự động, Xmap, auto đệ (đậu, hồi sinh), auto nhặt và tàn sát, auto captcha, auto reconnect, quản lý nhiều tài khoản.
- **Rủi ro bị ban được nhắc tới** [CỘNG ĐỒNG]:
  - Khoá tài khoản không báo trước, tuỳ mức can thiệp. Có log.
  - TeaMobi chặn IP.
  - Bản mod giả mạo lấy cắp tài khoản (nro.vn tự cảnh báo).
  - Mod mã hoá nguồn bị antivirus báo virus.
  - Mod hiện IP lạ khi đăng nhập (quảng cáo).
  - Captcha sai 5 lần thì khoá tạm.

---

## 5. Thông tin phiên bản và "4 sao"

- **Client 2.5.0** [CHÍNH THỨC/CỘNG ĐỒNG]:
  - Trang chủ https://ngocrongonline.com/ ghi bản **250** cho Java (JAD), Android, Google Play và PC. iOS không ghi số.
  - DataNRO (commit 2026-10-05) dùng `TEAMOBI_VERSION = "2.5.0"`, platform `"Pc platform xxx"`.
  - [CLIENT] Client trong repo này gửi `"2.5.0"` khi login (`LoginScr.java:341`, `Controller2.java:551`) và `"<platform>|2.5.0"` trong CLIENT_INFO.
  - Kết luận: **2.5.0 là bản chính thức hiện hành**.
- **Mod KaioMod** quảng cáo bản 2.4.0 (https://nro.vn/), tức chậm hơn bản chính thức một phiên bản.
- **Danh sách server chính thức**:
  - [CHÍNH THỨC] Tên là **"Vũ trụ N"**. Vũ trụ 15 khai mở 10h 28/08/2026: https://forum.ngocrongonline.com/post/khai-mo-vu-tru-15-19526713
  - [CỘNG ĐỒNG, DataNRO] Ngoài ra có **Super 1–3**, **Universe 1** (quốc tế) và **Naga/Indonaga** (Indonesia). SV8, 9, 10 đã gộp.
  - [CLIENT] Danh sách cứng trong `ServerListScreen.java:10–13`: `Vũ trụ N:dragonN.teamobi.com:14445`, cùng bản IP (ví dụ `112.213.94.23:14445`, Vũ trụ 8 cổng 14446), và `Naga:dragon.indonaga.com:14446`. Server có thể đẩy danh sách mới qua `sendLinkIP`, nên danh sách người chơi thấy có thể khác.
- **"4 sao"**: **không tìm thấy** server chính thức hay private nào tên "4 sao".
  - Tên server chính thức chỉ có "Vũ trụ N", "Super N", "Universe", "Naga".
  - Trên diễn đàn chính thức, "1 Sao", "2 Sao", "5 Sao", "14 Sao" là **cấp bậc thành viên** hiển thị cạnh tên người đăng.
  - Trong game, "ngọc rồng 4 sao" là vật phẩm (Doanh trại rơi ngọc 4–6 sao), "4 sao đen" là phần thưởng Ngọc rồng sao đen, "Super 4 sao" là tên cờ.
  - Tìm "Ngọc Rồng 4 Sao" trên web chỉ ra private server khác (ví dụ "Ngọc Rồng RED SV 2", https://nrored2.pro/, quảng cáo rơi ngọc 4 sao).
  - [CLIENT] Tôi grep toàn bộ cây mã nguồn của repo này: không có chuỗi `tên:host:port` nào chứa "4 sao" hoặc "sao".
  - Kết luận [SUY LUẬN]: nếu người dùng thấy "4 sao" trong danh sách server của mod, đó nhiều khả năng là một mục server tự thêm (private) hoặc là cấp bậc diễn đàn, không phải server TeaMobi. Không có IP công khai nào để ghi.
