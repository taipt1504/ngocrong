# Cơ chế gameplay Ngọc Rồng Online theo client J2ME (Dragonboy250)

Phạm vi: những gì client mô hình hoá, đọc từ source decompile `src/dragonboy250/java/nro/` (commit `04dd61c`). Mọi trích dẫn `File.java:dòng` tính tương đối từ thư mục này. Không chạy game, không kết nối mạng. Class mod (TaiptMod, TaiptMenu, Auto*, *SetupForm, XMap*, ModInfoOverlay, …) chỉ được nhắc khi cần chỉ ra điểm hook hoặc phân biệt với code gốc.

Lưu ý chung trước khi đọc:

- **Tên hằng `Cmd` trong switch có thể sai ngữ cảnh.** Cmd.java có nhiều hằng trùng giá trị, nên decompiler/mapping có thể chọn nhầm tên. Ví dụ trong `Controller.messageSubCommand`, `case Cmd.LOGIN` thực chất là sub 0 (`ME_LOAD_ALL`); `CLIENT_INFO` là `ME_LOAD_SKILL`; `REGISTER_IMAGE` là `ME_LOAD_INFO`. Khi đọc tên cmd trong tài liệu này, ưu tiên giá trị số.
- **Mapping tên `TaskOrder`/`NinjaUtil` bị lệch:** nhiệm vụ chính dùng `NinjaUtil` (tương ứng `Task` của C#), xem mục 6.
- **Client không lưu một số giá trị server gửi** (vd `Mob.level`, `isDisable`, `isFire`; `MagicTree.level`), dù bản C# có lưu. Chưa xác định đây là do decompile hay bản client vốn vậy.
- "(suy luận)" đánh dấu chỗ không có bằng chứng trực tiếp trong code.
- Hầu hết công thức sát thương, rơi đồ, tỉ lệ nâng cấp: **client không có công thức này (server quyết định).** Client chỉ nhận kết quả.

## Mục lục

1. Nhân vật
2. Kỹ năng
3. Item
4. Map
5. Mob, quái và boss
6. NPC, menu và nhiệm vụ
7. Đệ tử, clan, giao dịch, PK, võ đài
8. Tiền tệ
9. Vòng lặp game, mạng và giới hạn tốc độ

## 1. Nhân vật

Mọi đường dẫn tương đối với `src/dragonboy250/java/nro/`. "C#" là client tham chiếu `Assembly-CSharp`.

> **Lưu ý: nhãn sub-command bị gán sai.** Trong `Controller.messageSubCommand` (Controller.java:1241), các nhãn `case Cmd.X` là do decompiler chọn theo giá trị số. Cmd.java có nhiều hằng trùng giá trị nên nhãn bị sai. Tài liệu này dùng tên thật:
>
> | Nhãn trong code | Sub thật (cmd -30) | Dòng |
> |---|---|---|
> | `Cmd.LOGIN` (0) | `ME_LOAD_ALL` | Controller.java:1246 |
> | `Cmd.REGISTER` (1) | `ME_LOAD_CLASS` | Controller.java:1438 |
> | `Cmd.CLIENT_INFO` (2) | `ME_LOAD_SKILL` | Controller.java:1445 |
> | `Cmd.SEND_SMS`/`POTENTIAL_UP`/`REGISTER_IMAGE` (3/16/4) | `ME_LOAD_INFO` (4); 3 và 16 rơi xuống cùng nhánh | Controller.java:1464-1509 |
> | `Cmd.ME_LOAD_HP` (5), `ME_LOAD_MP` (6), `PLAYER_LOAD_*` (7–15), `ME_ADD_SKILL` (23), `ME_UPDATE_SKILL` (62) | đúng tên | Controller.java:1519–1806 |

### 1.1 Hành tinh / class

- `Char.cgender` (Char.java:352): 0 = Trái Đất, 1 = Namếc, 2 = Xayda. C# định nghĩa `C_TRAIDAT_0 = 0`, `C_NAMEC_1 = 1`, `C_XAYDA_2 = 2` (C# Char.cs:831-835). Chuỗi hiển thị nằm ở `mResources.planetNames = {"Trái đất","Namếc","Xayda"}` (mResources.java:527).
- `Char.nClass` (Char.java:239) trỏ tới `GameScr.nClass[classId]` (GameScr.java:204). `NClass` chỉ có `classId` và `skillTemplates[]` (NClass.java). Tên class do server gửi trong gói skill, nhưng client đọc rồi bỏ đi (`dis.readUTF()`, Controller.java:5871).
- Nguồn dữ liệu: `ME_LOAD_ALL` đọc `cgender` (Controller.java:1256) và `nClass = GameScr.nClass[readByte]` (Controller.java:1266). `ME_LOAD_CLASS` (sub 1) đổi class, gán `cTiemNang`, và xoá skill (Controller.java:1439-1443). Nhân vật khác đọc qua `Controller.onMessage(Char, Message)` (Controller.java:40-41).
- Hệ quả theo gender phía client:
  - Mắt Namek/Trái Đất: Char.java:621.
  - Part mặc định: Char.java:2368-2372.
  - Cách gồng skill charge: Namek đứng gồng (`useChargeSkill`, Char.java:4997). Ngoại lệ map 170 (Char.java:5003). Xem thêm Controller.java:3796-3833.
- Sau `ME_LOAD_ALL`, client gửi `UPDATE_CAPTION` (-41) kèm `cgender` (Controller.java:1421). Server trả `strLevel[]` (Controller.java:4023-4030).

### 1.2 Chỉ số

Không có field `cStatus`. Trạng thái chỉ nằm ở `statusMe` (mục 1.5).

| Field (Char.java) | Kiểu | Ý nghĩa | Nguồn (cmd) |
|---|---|---|---|
| `cHP` :408 / `cHPFull` :211 | long | HP hiện tại / tối đa | -42 `ME_LOAD_POINT` (Controller.java:4003-4006); sub 5 `ME_LOAD_HP` (:1519); sub 4 `ME_LOAD_INFO` (:1512) |
| `cMP` :350 / `cMPFull` :336 | long | KI hiện tại / tối đa | -42; sub 6 `ME_LOAD_MP` (:1550) |
| `cHPGoc` :380, `cMPGoc` :341, `cDamGoc` :410, `cDefGoc` :318, `cCriticalGoc` :421 | int / byte | Chỉ số gốc (đã cộng tiềm năng, chưa cộng đồ) | -42 (Controller.java:4001-4019) |
| `cDamFull` :308, `cDefull` :268, `cCriticalFull` :407 | long / long / int | Sức đánh, giáp, chí mạng tổng | -42 (:4012-4014) |
| `cTiemNang` :310 | long | Điểm tiềm năng | -42 (:4015); -3 `PLAYER_UP_EXP` (:5601-5610); sub 1 |
| `cPower` :218 | long | Sức mạnh | `ME_LOAD_ALL` (:1262); -3 (:5596-5609); -17 `ME_DIE` (:5270) |
| `expForOneAdd` :185 | short | Hệ số chi phí tăng sức đánh | -42 (:4016) |
| `hpFrom1000TiemNang` :402, `mpFrom1000TiemNang` :231, `damFrom1000TiemNang` :243 | byte | Lượng tăng mỗi lần cộng điểm | -42 (:4009-4011) |
| `defFrom1000TiemNang` :154, `criticalFrom1000Tiemnang` :155 | byte | Mặc định 1. Không gói nào ghi | chỉ đọc ở Panel.java:3052, :4584 |
| `cspeed` :110 | int | Tốc độ chạy | -42 (:4008); sub 8 `PLAYER_SPEED` |
| `cDamReduce` :372, `cCritDamage` :364 | int | Giảm sát thương, sát thương chí mạng | -42 (:4018-4019) |
| `cStamina` :296 / `cMaxStamina` :290 | int / short | Thể lực | -68 / -69 (Controller.java:3137-3141). Client tự trừ 1 mỗi lần đánh (Char.java:1450) |
| `eff5BuffHp` :216, `eff5BuffMp` :206 | int | Buff HP/KI | `ME_LOAD_ALL` (:1264-1265) |
| `perCentMp` :160 | int | % KI của người khác | -123 `UPDATECHAR_MP` (Controller2.java:362-366) |
| `cNangdong` :259 | long | Điểm năng động | -97 (Controller.java:2258) |

- HP của người chơi khác được gửi chính xác:
  - sub 9 `PLAYER_LOAD_LEVEL` gửi `cHP` và `cHPFull` (Controller.java:1609-1616).
  - sub 14 `PLAYER_LOAD_HP` gửi `cHP`, `cHPFull` và loại hiệu ứng: 1 = hồi, 2 = bị đánh (:1683-1705).
- Client không có công thức tính `cHPFull`, `cDamFull`... (server quyết định). Client chỉ hiển thị số nhận về.

### 1.3 Tăng chỉ số bằng tiềm năng

- **UI**: `Panel` tab 2. Dòng `selected` từ 0 đến 4 lần lượt là HP, KI, Sức đánh, Giáp, Chí mạng. Dòng 5 là nội tại (gửi `speacialSkill(0)`, Panel.java:3057-3059). Từ dòng 6 trở đi là skill (Panel.java:2657-2664). Khi kiệt sức (`statusMe == 14`), UI chặn với chuỗi `can_not_do_when_die` (Panel.java:2657).
- **Gửi lên**: `Service.upPotential(type, num)` gửi cmd -30, sub 16, `byte type`, `short num` (Service.java:813-830).
  - `type = Panel.selected` (0..4).
  - `num` là 1, 10 hoặc 100, theo action 9000, 9006, 9007 (Panel.java:5458-5469). Sau đó client hiện `InfoDlg.showWait()`.
- **Kết quả**: server trả -42 `ME_LOAD_POINT`, gói này gọi `InfoDlg.hide()` (Controller.java:4020). Client không tự trừ tiềm năng. Server quyết định chi phí thật.
- **Công thức client dùng để hiển thị và chặn sớm** (i = `cHPGoc`, j = `cMPGoc`, k = `cDamGoc`, l = `cDefGoc`):

| Chỉ số | 1 điểm | 10 điểm | 100 điểm | Dòng |
|---|---|---|---|---|
| HP | `i+1000` | `10*(2*(i+1000)+180)/2` | `100*(2*(i+1000)+1980)/2` | Panel.java:2700-2795 |
| KI | `j+1000` | `10*(2*(j+1000)+180)/2` | `100*(2*(j+1000)+1980)/2` | Panel.java:2801-2895 |
| Sức đánh | `k*expForOneAdd` | `10*(2k+9)/2*expForOneAdd` | `100*(2k+99)/2*expForOneAdd` | Panel.java:2902-2998 |
| Giáp | `(l+5)*100000` | `10*(2(l+5)+9)/2*100000` | `100*(2(l+5)+99)/2*100000` | Panel.java:3015-3017 |
| Chí mạng | `critPotentialCost[min(cCriticalGoc, 13)]` | không có | không có | Panel.java:60-75, :3035-3056 |

- Chi phí 10/100 điểm là tổng cấp số cộng:
  - HP/KI: bước 20, vì mỗi lần cộng thêm 20 gốc (chuỗi `to_gain_20hp`/`add20BaseMp`, Panel.java:657-663).
  - Sức đánh: bước 1 × `expForOneAdd`.
  - Giáp: bước 100000.
- `critPotentialCost` = {5e7, 2.5e8, 1.25e9, 5e9, 1.5e10, 3e10, 4.5e10, 6e10, 7.5e10, 9e10, 1.1e11, 1.3e11, 1.5e11, 1.7e11} (Panel.java:60-75).
- Lỗi hiển thị trong client gốc:
  - Giáp: client chặn khi thiếu `50000 + cDefGoc*1000` (Panel.java:3007), nhưng menu hiện giá `(l+5)*100000` (Panel.java:3015). `addSkillDetail2` hiện `500000+cDefGoc*100000` (Panel.java:654), bằng giá menu.
  - Sức đánh: client chặn theo `cDamGoc*expForOneAdd`, nhưng thông báo in `k*100` (Panel.java:2902-2909). Panel.java:4558 cũng in `cDamGoc*100`.

### 1.4 Cấp độ / danh hiệu theo sức mạnh

- `GameScr.exps[]` (GameScr.java:219) là ngưỡng sức mạnh của từng cấp. Nguồn: cmd -28 `NOT_MAP`, sub `UPDATE_VERSION` (Controller.java:383-386). Case này không có `break` nên rơi xuống `case 5` (Controller.java:388).
- `Char.strLevel[]` (Char.java:392) là tên cấp. Nguồn: cmd -41 `UPDATE_CAPTION` (Controller.java:4023-4030). Server gửi theo gender mà client báo lên.
- `applyCharLevelPercent()` (Char.java:3377-3401):
  - Tìm `l` lớn nhất sao cho `cPower >= exps[l]`.
  - Gán `clevel = l` (Char.java:305).
  - Gán `cLevelPercent = (cPower-exps[l])*10000/(exps[l+1]-exps[l])` (Char.java:427), đơn vị 0,01%.
  - Ở cấp cuối, mẫu số bằng 1 (Char.java:3386). Phần trăm vì vậy tràn thành số rất lớn.
  - Hàm được gọi sau `ME_LOAD_ALL`, -3 và -17.
- `getStrLevel()` (Char.java:1729-1736) trả về `strLevel[clevel] + "+" + phần trăm`. Chuỗi dài hơn 23 ký tự thì rút gọn "cấp " thành "c".
- `Char.clevel` của người khác do server gửi (Controller.java:36).
- -115 `POWER_INFO` gọi `setPowerInfo(info, p, maxP, sc)` (Controller2.java:406, Char.java:2155). Hàm này ghi `powerPoint`, `maxPowerPoint`, `secondPower`. Các field này là thông tin giới hạn sức mạnh (suy luận).

### 1.5 Trạng thái: `statusMe`

`Char.statusMe` (Char.java:108). Khai báo khởi tạo bằng 5, nhưng constructor gán 6 (Char.java:1722). Switch cập nhật nằm ở Char.java:4391-4476. Tên lấy từ C# Char.cs:40-68.

| Giá trị | Hằng C# | Xử lý trong client |
|---|---|---|
| 1 | `A_STAND` | `updateCharStand` (Char.java:5873) |
| 2 | `A_RUN` | `updateCharRun` (:2947) |
| 3 | `A_JUMP` | `updateCharJump` (:1593) |
| 4 | `A_FALL` | `updateCharFall` (:3111). Đặt sau `ME_LOAD_ALL` (Controller.java:1397) |
| 5 | `A_DEADFLY` | Đang văng khi chết. `startDie` gán 5 (Char.java:1319). `updateCharDeadFly` (:4652) gán 14 khi chạm điểm đích (:4671) |
| 6 | `A_NOTHING` | Đứng yên / bị đánh (Char.java:4406-4447) |
| 7 | `A_ATTK` | Không xử lý trong switch |
| 8 | `A_INJURE` | Không xử lý trong switch |
| 9 | `A_AUTOJUMP` | `updateCharAutoJump` |
| 10 | `A_FLY` | `updateCharFly` (:2717). `startFly` gán 10 (:6266) |
| 12 | `SKILL_STAND` | `updateSkillFall` (:699) |
| 13 | `SKILL_FALL` | Không xử lý trong switch |
| 14 | `A_DEAD` | Kiệt sức (nằm). Cũng được gán khi người khác vào map với `cHP == 0` (Controller.java:46-48) |
| 15 | `A_HIDE` | Ẩn. `searchFocus` bỏ qua, `isCharInScreen` trả false (Char.java:2028) |
| 16 | `A_RESETPOINT` | `updateResetPoint` (:1967) |

- **Chết**:
  - cmd -17 `ME_DIE` (Controller.java:5264) gán `meDead = true` (Char.java:288) và `cPk`, gọi `startDie(x, y)`, rồi đọc `cPower` mới.
  - `startDie` (Char.java:1299-1333) gán `isMonkey = 0`, `isLockMove = true`, `cHP = 0`, `cTypePk = 0`. Hàm dừng skill charge, trừ khi skill là template 14.
  - Người khác chết: -8 `PLAYER_DIE`.
- **Hồi sinh**: UI có menu 11038 với các lựa chọn "Chờ", "Về nhà", "Hồi sinh ngay (1 ngọc)" (`deadOptions`, mResources.java:547; GameScr.java:1753-1758).
  - 110382 gọi `Service.returnTownFromDead()`, gửi cmd -15 `ME_BACK` (Service.java:1819).
  - 110383 gọi `wakeUpFromDead()`, gửi cmd -16 `ME_LIVE` (Service.java:833).
  - Server trả -16 `ME_LIVE`. Client gọi `liveFromDead()`, gán `cHP = cHPFull`, `cMP = cMPFull`, `statusMe = 1` (Char.java:2125-2133), rồi gán `isLockMove = false` (Controller.java:5277-5286).
  - Người khác sống lại: sub 15 `PLAYER_LOAD_LIVE` (Controller.java:1706-1718).
- **Bay**: `isFly` (Char.java:357), `canFly` (:116). Client không trừ KI khi bay. Việc trừ KI do server quyết định.
- **Ngồi**: không có field hay trạng thái "ngồi" riêng; grep "ngồi"/`isSit` không có kết quả. Lúc Tái tạo năng lượng, frame `cf = 17` (Char.java:4517) có thể là tư thế ngồi gồng (suy luận).
- **Hợp thể**: cmd 125 `FUSION` gọi `setFusion(type)` (Controller2.java:1020; Char.java:2096). Type 4/5 làm client gửi lại `funsion`. Type 1 thì `isNhapThe = false`, các type khác thì `true`. Ghi chú: dòng `HideObjects.hideFusion` trong hàm là hook của mod.

### 1.6 Cờ hiệu ứng

Nguồn chính là cmd -124 `HOLD` (Controller2.java:220-360), định dạng `byte b2` (1 = bật, 0 = tắt, 2 = xoá hết), `byte b3` (0 = player, 1 = mob), `ubyte effId`, `int playerId`. **effId ở đây là id hiệu ứng, không phải template id của skill.**

| effId | Field (Char.java) | Ý nghĩa | Dòng xử lý |
|---|---|---|---|
| 32 | `holdEffID` :395, `holder` :228, `charHold` :225 / `mobHold` :265 | Trói (đọc thêm `int` id kẻ trói) | Controller2.java:236-252; `setHoldChar` Char.java:1842 |
| 33 | `protectEff` :311 | Khiên năng lượng | Controller2.java:255-266 |
| 39 | `huytSao` :347 | Huýt sáo | :269-280 |
| 40 | `blindEff` :227 | Choáng (mù) | :283-294 |
| 41 | `sleepEff` :383 | Thôi miên (ngủ) | :297-308 |
| 42 | `stone` :414 | Hoá đá. Chỉ áp cho bản thân | :311-320 |
| b2 = 2 | gọi `removeAllEff()` | Xoá mọi hiệu ứng | Controller2.java:224-230; Char.java:2168 |

- Tên của 33/39/40/41 lấy theo nhãn mod ModInfoOverlay.java:388-408 ("Đang khiên", "huýt sáo", "Bị thôi miên", "Bị choáng"). Tên 32 = Trói là suy luận từ `setHoldChar`.
- Mob dùng các id 32, 40, 41 (Controller2.java:325-356).

Các cờ khác:

| Field | Ý nghĩa | Nguồn |
|---|---|---|
| `isFreez` :126, `freezSeconds` :241 | Bị đóng băng/choáng do skillPaint 42–48 | -45 `SKILL_NOT_FOCUS` sub 0 (Controller.java:3704-3760). Đọc số giây. Người đang gồng (`isFlyAndCharge`/`isStandAndCharge`) thì miễn |
| `isMonkey` :249 (byte), `isMask` :240 | Biến khỉ / đổi ngoại hình | -90 `UPDATE_BODY` (Controller.java:2556-2597). type -1 thì tắt |
| `isWaitMonkey` :156 | Đang chờ biến khỉ | Đặt ở Char.java:1500 |
| `isCharge` :256 | Đang Tái tạo năng lượng | -45 sub 1/3 (Controller.java:3766-3782) |
| `isFlyAndCharge` :145, `isStandAndCharge` :146 | Đang gồng skill charge | `useChargeSkill` (Char.java:4988) |
| `isMafuba` :182 | Bị phong ấn (Ma phong ba) | `Effect_End.java:112`. Tự hết sau 150 tick (Char.java:3404-3409) |
| `isMabuHold` :227 | Bị Mabư giữ | -117 / 52 |
| `isInvisiblez` :406 | Tàng hình | `Controller.onMessage(Char)` (:37) |
| `isLockMove` :403 | Khoá di chuyển | Bật khi chết, freeze, gồng |
| `cTypePk` :184, `cPk` :279, `cFlag` :269 | Loại PK / điểm PK / cờ | sub 35 (Controller.java:1732); 20 `UPDATE_PK`; -103 `CHANGE_FLAG` |

- Enum `cTypePk` (C# Char.cs:350-360): 0 = NORMAL, 1 = PHE, 2 = BANG, 3 = THIDAU, 4 = LUYENTAP, 5 = TUDO.
- Quy tắc client cho phép đánh người khác nằm ở `isMeCanAttackOtherPlayer` (Char.java:1698-1718). Ví dụ: cả hai cùng 3, cả hai cùng 1 hoặc cùng 4, một bên là 5, đang tỉ thí (`testCharId`), đang cừu sát (`killCharId`), hoặc cờ khác nhau. Mục tiêu đang ở trạng thái 5 hoặc 14 thì không đánh được.
- Bộ đếm giây `holdSeconds`, `protectSeconds`, `stunSeconds` (4 s), `sleepSeconds` (11 s), `huytSaoSeconds` (30 s), `monkeySeconds` (Char.java:3547-3636) **là code mod cài vào `Char.update`**: C# không có các bộ đếm này, chỉ ModInfoOverlay đọc chúng. Các hàm dùng skill point: `getTimeHold = point(slot 6)*5` (:1356), `getTimeProtect = point(slot 7)*5+10` (:2067), `getMonkeyTime = point(slot 4)*10+50` (:2031). Đây là chỉ số slot trong `nClass.skillTemplates[]`, không phải template id. Bộ đếm khỉ bắt đầu khi `this.cDamGoc == 1` (Char.java:3577). Điều kiện này gần như chắc là lỗi mod hoặc sai mapping (nên là `isMonkey == 1`).
- `getSkill2Time`, `getSkill6Time`, `getSkill4LongTime`, `getFixedTime4` (Char.java:2387, :2135, :4602, :2151) không có nơi gọi (code chết).

### Cơ hội cho mod

- HP chính xác của mọi người chơi trong map có sẵn (`cHP`/`cHPFull` từ sub 9/14), cũng như `perCentMp` (cmd -123). UI gốc chỉ vẽ thanh máu, nên mod có thể hiện số.
- Tự cộng tiềm năng: lấy `cTiemNang` và các công thức chuỗi ở mục 1.3 để tính số điểm mua được, rồi gọi `Service.upPotential(type, 1|10|100)`. Nên chờ -42 về trước khi gửi lệnh tiếp.
- Hiện % cấp chính xác (`cLevelPercent`) và sức mạnh còn thiếu tới cấp sau (`exps[clevel+1]-cPower`). Cần chặn trường hợp ở cấp cuối.
- Theo dõi hiệu ứng của đối thủ qua -124 (effId 32/33/39/40/41/42), `isMonkey` (-90) và `freezSeconds`, để làm bộ đếm thời gian. Nên sửa điều kiện `cDamGoc == 1` của bộ đếm khỉ.

## 2. Kỹ năng

### 2.1 Cấu trúc dữ liệu

| Class.field | Ý nghĩa |
|---|---|
| `NClass.skillTemplates[]` | Danh sách template của class, theo thứ tự slot |
| `SkillTemplate.id` (byte) | Template id |
| `SkillTemplate.name`, `description[]`, `damInfo`, `iconId`, `maxPoint` | Thông tin hiển thị |
| `SkillTemplate.manaUseType` | Cách tính mana (mục 2.3) |
| `SkillTemplate.type` | Loại skill (mục 2.2) |
| `SkillTemplate.skills[]` | Các cấp của skill (SkillTemplate.java) |
| `Skill.skillId` (short) | Id của từng cấp. Là khoá của `Skills.skills` (Skills.java) và chỉ số vào `GameScr.sks[]` (SkillPaint) |
| `Skill.point` | Cấp hiện tại |
| `Skill.powRequire` | Tiềm năng cần để học hoặc nâng |
| `Skill.manaUse`, `coolDown` (ms), `dx`, `dy` | Mana, hồi chiêu, tầm đánh |
| `Skill.damage` (short) | Sát thương. Với TTNL là % hồi mỗi giây |
| `Skill.moreInfo`, `curExp` (thành thạo), `lastTimeUseThisSkill`, `paintCanNotUseSkill` | Skill.java |

- **Nguồn dữ liệu template**: -28 sub `UPDATE_SKILL` (7) gọi `Controller.onMessage(DataInputStream)` (Controller.java:5855-5909). Dữ liệu được cache trong RMS `NRskill` và `NRskillVersion` (:427-439). Client đọc rồi bỏ một số trường: `sOptionTemplates`, tên class, 1 byte và 1 short trong mỗi `Skill` (:5900-5902).
- **Skill của bản thân**:
  - `ME_LOAD_ALL` gửi danh sách `skillId` (Controller.java:1271-1274).
  - sub 2 `ME_LOAD_SKILL` gán lại danh sách (:1451-1462).
  - sub 23 `ME_ADD_SKILL` thêm một skill và hiện "Bạn vừa học" (bỏ qua với skillId 0/14/28) (:1723-1730).
  - sub 62 `ME_UPDATE_SKILL` gọi `readUpdateSkill` (:5772): b0 = 0 cập nhật `curExp`, b0 = 1 tải ảnh, b0 = -1 thay bằng cấp mới.
- Với mỗi skill, `Controller.onMessage(Skill)` (Controller.java:1841-1856) thêm vào `vSkill`. Skill vào thêm `vSkillFight` (Char.java:118) khi type thuộc 1..4 và skill đã học (`maxPoint == 0`, hoặc `point > 0`).
- Thanh skill:
  - `GameScr.keySkill[10]` dùng cho phím, `onScreenSkill[10]` dùng cho cảm ứng (GameScr.java:5336-5337).
  - Được lưu và tải qua RMS server `KSkill`/`OSkill`/`CSkill` (sub 61 `LOAD_RMS`, Controller.java:1779-1801).
  - Server có thể ép thanh skill qua -113 `CHANGE_ONSKILL` (Controller2.java:409).
  - Client gửi -113 bằng `Service.changeOnKeyScr` (Service.java:1699).

### 2.2 `template.type`

| type | Hàm | Ý nghĩa và hệ quả |
|---|---|---|
| 1 | không có hàm riêng | Skill tấn công có mục tiêu. Cần focus mob/char, đi tới trong tầm `dx`/`dy` rồi đánh |
| 2 | `isBuffToPlayer()` | Buff lên người chơi (ví dụ Trị thương). Không đánh được người (`isMeCanAttackOtherPlayer`, Char.java:1701). Cần `charFocus`, nếu không `setSkillPaint` thoát sớm (Char.java:1432) |
| 3 | `isUseAlone()` | Dùng không cần mục tiêu. Đi nhánh `doUseSkillNotFocus` (GameScr.java:5519), không gửi gói tấn công (Char.java:5831) |
| 4 | `isSkillSpec()` | Tuyệt kỹ. Gửi `sendNewAttack`, tức -45 sub 20, kèm toạ độ mục tiêu (Char.java:2636-2649; GameScr.java:5240-5242). Nâng cấp qua Whis (`updSkill`, Panel.java:5472) |

Nguồn hàm: SkillTemplate.java.

### 2.3 Mana và cooldown

- **Chi phí mana** (Char.java:1442-1448, :5047-5053; GameScr.java:4729-4735):

| `manaUseType` | Chi phí |
|---|---|
| 0 (khác 1, 2) | `manaUse` (giá trị tuyệt đối) |
| 1 | `manaUse * cMPFull / 100` (theo %). Panel in kèm "%" (Panel.java:560-561) |
| 2 | Đặt `cMP = 1`, tức dùng hết KI. Tác giả không xác định được skill nào dùng loại này (suy luận: Tự phát nổ) |

- **Kiểm tra trước khi đánh**: `GameScr.checkSkillValid()` (GameScr.java:469-484).
  - Thiếu KI: hiện "Không đủ KI để sử dụng" (mResources.java:598) và gán `auto = 0`.
  - Skill có `maxPoint > 0` mà `point == 0`: hiện "Chiêu đánh hiện tại của bạn chưa nâng cấp độ" (mResources.java:541).
  - **Lỗi nhỏ**: với `manaUseType == 2`, hàm so `cMP >= manaUse` vì nó chỉ phân biệt type 1 và các type còn lại.
- **Cooldown**: tại `setSkillPaint` (Char.java:1436-1441). Nếu `now - lastTimeUseThisSkill < coolDown`, client bật `paintCanNotUseSkill` rồi thoát. Ngược lại client gán `lastTimeUseThisSkill = now`, trừ KI và trừ 1 `cStamina` ngay (dự đoán phía client). Server sẽ ghi đè KI bằng sub 6.
- Skill charge kiểm tra ở `useChargeSkillIfReady` (Char.java:1933-1950).
- Cmd -94 `UPDATE_COOLDOWN` (Controller.java:2509-2520) gồm nhiều cặp `short skillId, int remainMs`. Khi `remainMs < coolDown`, client gán `lastTimeUseThisSkill = now - (coolDown - remainMs)`.
- Vẽ thời gian hồi còn lại: GameScr.java:2102-2112, `Skill.strTimeRemain`.
- Kaioken (template 9) cần `cHP > cHPFull/10` (Char.java:1396).
- Trói (23) không dùng được khi mục tiêu hoặc bản thân đang có `holdEffID` (Char.java:1410-1422).
- Đang bị `sleepEff` hoặc `blindEff` thì không ra chiêu (Char.java:1424). Đang `stone` cũng vậy (Char.java:1396).

### 2.4 Chọn mục tiêu

- Focus nằm ở `Char.mobFocus` :244, `charFocus` :276, `npcFocus` :198, `itemFocus` :375. Cờ `isManualFocus` là static (Char.java:57).
- `searchFocus()` (Char.java:5143) tự chọn mục tiêu:
  - NPC trong hộp ±80×±30 (±20×±10 với NPC template 6).
  - Item trong hộp 48×48.
  - Mob và char trong hộp `cx ± (myskill.dx+10)`, `cy - dy - b0 - 20 .. min(cy+dy+20, cy+30)`. b0 = 40 với classId 0/1/3/5 (Char.java:5155-5157, :5295-5300).
  - Bỏ qua char có `statusMe == 15` hoặc tàng hình. Ưu tiên đối tượng gần nhất (khoảng cách Chebyshev).
  - Không đổi focus trong 200 tick sau khi vừa ra chiêu (`timeFocusToMob`, :5145-5148).
  - Điều kiện đầu `KeepTarget.target == null && !AutoSwitchTarget.enabled` là hook của mod.
- `findNextFocusByKey()` (Char.java:4685) chuyển mục tiêu bằng phím. `focusManualTo` (:1813) chọn bằng chạm.
- Mob có `status` 0/1 là mob đã chết hoặc biến mất và không thể focus. Mob thuộc phần khác.

### 2.5 Luồng ra chiêu và gửi tấn công

1. **Chọn skill**: `GameScr.doSelectSkill(skill, isShortcut)` (GameScr.java:5231). Nếu skill khác skill trước, client gửi `Service.selectSkill(templateId)`: cmd 34 `SKILL_SELECT`, `short templateId` (Service.java:798). Sau đó:
   - type 4: `sendNewAttack`.
   - type 3: `doUseSkillNotFocus`.
   - có mục tiêu: `doFire(true, true)`.
   - Chặn khi `taskMaint.taskId <= 1`, đang `isCreateDark` hoặc đang gồng.
2. **`doFire`** (GameScr.java:4039):
   - Bỏ qua nếu `charFocus` thấp hơn bản thân từ 48 px trở lên.
   - Kiểm tra `isMeCanAttackMob` và `checkSkillValid`.
   - Nếu `|dx| > skill.dx` hoặc `|dy| > skill.dy`, client tạo `MovePoint` để tự đi tới khoảng `skill.dx - 20` (`- 50` với BigBoss), rồi đánh khi tới nơi (action 8002) (GameScr.java:4159-4177).
   - Khi đã đứng sát (≤ 20 px, hoặc 60 px nếu `dx > 100`), client đẩy nhân vật ra cạnh mob. Template 20 không áp quy tắc này (GameScr.java:4179-4250).
3. **`Char.useSelectedSkill()`** (Char.java:2879) gọi `setSkillPaint(sks[skillId], 0 nếu đứng đất, 1 nếu trên không)`. Hàm này kiểm tra cooldown và trừ KI (mục 2.3). Các skill đặc biệt gửi thêm -45 (mục 2.6).
4. **Gửi tấn công**: animation tới frame đánh thì gọi `setAttack()` (gọi từ `stepSkillPaint`, Char.java:2335). Hàm `setAttack` (Char.java:5789-5835):
   - Xây `vMob` hoặc `vChar` chỉ với **1 mục tiêu** đang focus.
   - Gọi `Service.sendPlayerAttack(vMob, vChar, type)` với type = 1 nếu có mob, 2 nếu có char. Mỗi lần ra chiêu chỉ gửi một gói (`hasSendAttack`).
   - Skill type 3 không gửi.
5. **Định dạng gói** (`Service.sendPlayerAttack`, Service.java:1025-1082):
   - Chỉ mob: cmd 54 `PLAYER_ATTACK_NPC`. Mỗi mob ghi `byte mobId`, riêng mob đệ (`isMobMe`) ghi `byte -1, int id`.
   - Chỉ char: cmd -60 `PLAYER_ATTACK_PLAYER`, gồm các `int charID`.
   - Cả hai: cmd -4 `PLAYER_ATTACK_N_P` (type 1) hoặc 67 `PLAYER_ATTACK_P_N` (type 2), gồm `byte n` + các mobId + các charID.
   - Cuối gói luôn có `byte cdir`.
   - Type 0 thì không gửi gì.
   - **Sát thương, chí mạng, trúng/trượt do server tính.** Client chỉ vẽ kết quả từ -60, -10, -9...
6. **Auto đánh của game gốc**: `GameScr.auto` (GameScr.java:306).
   - Bấm phím bắn 2 lần trong 800 ms (`lastFireKeyTime`, GameScr.java:2962-2985), với đủ KI, skill đã học và có mục tiêu, thì client gán `auto = 10`.
   - Cứ 5 tick, nếu không đang đi, mục tiêu còn sống và skill không `paintCanNotUseSkill`, client gọi `doFire(false, true)` (GameScr.java:2991-3007).
   - Bấm phím di chuyển thì tắt auto (GameScr.java:2957-2959).
   - Chạm đúp lên đối tượng cũng gán `auto = 10` (GameScr.java:5640).
7. **Tự luyện tập phía server cho phép**: `GameScr.isAutoPlay` kết hợp `canAutoPlay` (server bật qua -116 `AUTOPLAY`, Controller2.java:403-404). Mỗi 20 tick (GameScr.java:4652-4790), client:
   - Xin đậu thần nếu túi không có item type 6.
   - Dùng HP khi HP hoặc KI ≤ 20%.
   - Dịch chuyển tới mob sống đầu tiên rồi `charMove`.
   - Chọn skill có cooldown dài nhất mà đủ KI và không bị khoá. Loại trừ các template 10, 11, 14, 23, 7 và type 4. Rồi `doSelectSkill` cộng `doDoubleClickToObj`.
   - Ghi chú: dòng `TaiptMod.getInstance().update()` đầu hàm `GameScr.update` (GameScr.java:4646) là hook của mod.

### 2.6 Skill đặc biệt (theo template id)

-45 `SKILL_NOT_FOCUS` gửi lên bằng `Service.skill_not_focus(byte status)` (Service.java:23). Server phát lại -45 với `byte status, int charId, short skillPaintId` (Controller.java:3631-3879).

Nguồn tên skill:
- **[x]**: có bằng chứng tên trong code mod hoặc C#. `Mod/Utils.cs:26` `ID_SKILL_BUFF = 7` ("Trị thương"). `Mod/PickMob/PickMobController.cs:13-15` có `IdSkillsCanNotAttack = {10, 11, 14, 23, 7}`, khớp đúng thứ tự với README.md:22 "Quả cầu kênh khí, Makankosappo, Tự phát nổ, Trói, Trị thương". `IdSkillsMelee = {0, 9, 2, 17, 4}`; README.md:21 nói Kaioken (9) được ưu tiên hơn Đấm Dragon (0). `Mod/CharEffect/CharEffectMain.cs:230-236` ghi 22 = thôi miên, 23 = trói, 6 = mù (`GetTimeBlind`). `AutoSkillSetupForm.java:37` và `AutoSkillExecutor.java:204` ghi 8 = Tái Tạo Năng Lượng.
- **(suy luận)**: tên đoán từ hành vi.

| template id | Tên | Hành vi phía client |
|---|---|---|
| 0 | Đấm Dragon [x] | Cận chiến (IdSkillsMelee) |
| 1, 3, 5 | Chiêu chưởng (suy luận: Kamejoko / Masenko / Antomic) | Phát âm thanh khi bắn đạn `PlayerDart` (Char.java:2304-2310) |
| 2, 4, 17 | Cận chiến (suy luận: Đấm Demon / Đấm Galick / Liên hoàn) | Có trong IdSkillsMelee |
| 6 | Thái Dương Hạ San [x: blind] | Gửi -45 status 0 và bật `GameScr.isUseFreez` (Char.java:1467-1470). Server phát -45 sub 0; skillPaint 42–48 làm `isFreez` mob/char trong `b74`/`b77` giây (Controller.java:3726-3760). Khi focus item, client nhặt item thay vì đánh (GameScr.java:4081) |
| 7 | Trị thương [x] | Bị loại khỏi auto (GameScr.java:4725) |
| 8 | Tái tạo năng lượng [x] | Bật/tắt: -45 status 1 để bắt đầu, status 3 để dừng; `isCharge` (Char.java:1477-1487). Mỗi giây client tự cộng `cHPFull*damage/100` HP và `cMPFull*damage/100` KI, rồi gửi -45 status 2 (Char.java:4516-4541). Bị đánh hoặc di chuyển thì dừng và gửi status 3 (Char.java:1597-1601, :2957-2961) |
| 9 | Kaioken [x] | Cần HP > 10% (Char.java:1396) |
| 10 | Quả cầu kênh khí [x] | Skill charge bay (`useChargeSkill(false)`, Char.java:1939-1941), gửi -45 status 4. Client đếm `seconds` từ server (Controller.java:3789-3791) |
| 11 | Makankosappo [x] | Skill charge đứng (`useChargeSkill(true)`, Char.java:1943-1945). Namek gửi -45 status 4 |
| 12 | Đẻ trứng (suy luận) | Gửi -45 status 8 (Char.java:1518-1520). Mob đệ nằm ở `Char.mobMe` (:205) và cập nhật qua -95 `MOB_ME_UPDATE` |
| 13 | Biến khỉ (suy luận, khớp `isMonkey`) | Gửi -45 status 6, `isWaitMonkey = true`. Không làm gì nếu đã là khỉ (Char.java:1490-1504). Server bật khỉ qua -90 `UPDATE_BODY` (byte `isMonkey`). Lúc là khỉ, skillPaint 35–41 bị thay bằng `sks[106]` (Char.java:1528-1530) |
| 14 | Tự phát nổ [x] | Gửi -45 status 7 và `useChargeSkill(true)` (Char.java:1507-1511). `startDie` không huỷ skill này (Char.java:1326) |
| 19 | Khiên năng lượng (suy luận; hiệu ứng 33) | Gửi -45 status 9 rồi thoát. Không vẽ chiêu, không gửi gói tấn công (Char.java:1522-1525) |
| 20 | Dịch chuyển tức thời (suy luận) | `doFire` không áp quy tắc đẩy ra cạnh mob (GameScr.java:4181). skillPaint 128–134 dịch chuyển tới mục tiêu và đặt `telePortSkill` (Char.java:1532-1547) |
| 21 | Huýt sáo (suy luận; hiệu ứng 39) | Gửi -45 status 10 rồi thoát (Char.java:1513-1516) |
| 22 | Thôi miên [x] | Server trả qua -124 hiệu ứng 41 |
| 23 | Trói [x] | Chặn khi đã có trói (Char.java:1410-1422). Server trả qua -124 hiệu ứng 32 |
| 24, 25, 26 | Tuyệt kỹ học ở Whis | Panel in "tiềm năng đến Whis để học" (Panel.java:4677-4679). Tên cụ thể (suy luận: Super Kamejoko / Ma phong ba / Cađíc liên hoàn chưởng) |

- **Tuyệt kỹ (type 4)**:
  - Client gửi -45 sub 20: `byte templateId, short cx, short cy, byte dir, short tx, short ty` (Service.java:1167-1180).
  - Server phát lại -45 sub 20 gọi `SetSkillPaint_NEW(paintId, isFly, typeFrame, typePaint, dir, timeGong, typeItem)` (Controller.java:3636-3657; Char.java:5035). Hàm này đặt `isSkillSpecial` 10 s và trừ KI.
  - Sub 21 mang danh sách mục tiêu trúng (Controller.java:3660-3700).
  - `typeFrame` 1..4 tương ứng C# `TYPE_SKILL_KAMEX10 = 1`, `FINAL = 2`, `MAFUBA = 3`, `GENKI = 4` (C# Char.cs:1213-1219; Char.java:5074-5110). Ma phong ba làm mục tiêu `isMafuba` (Effect_End.java:97-112).
- Bảng status của -45 phía client gửi: 0 = TDHS; 1/3 = bắt đầu/dừng TTNL; 2 = tick TTNL; 4 = bắt đầu gồng; 6 = khỉ; 7 = tự nổ; 8 = đẻ trứng; 9 = khiên; 10 = huýt sáo; 20 = tuyệt kỹ.
- Bảng status phía server phát: 0 = freeze; 1/3 = TTNL; 4 = gồng; 5 = dừng gồng; 6/8 = vẽ chiêu; 7 = tự nổ; 20/21 = tuyệt kỹ.

### 2.7 Học / nâng cấp skill

- Client không tự gửi lệnh nâng skill.
- Action 9002 (nâng) và 9004 (học) chỉ hiện thông báo "Khi có `powRequire` tiềm năng... mua Bí Kíp từ Urôn" (Panel.java:5470-5494). Tuyệt kỹ thì hiện thông báo về Whis.
- Server đẩy cấp mới qua sub 62 b0 = -1. Client thay skill trong `vSkill`, `vSkillFight`, `onScreenSkill`, `keySkill` và `myskill` (Controller.java:5813-5850).

### Cơ hội cho mod

- Cooldown chính xác của mọi skill: `lastTimeUseThisSkill + coolDown - now`, đã được -94 đồng bộ. Mod có thể vẽ cho cả skill không nằm trên thanh. Cũng có thể hiện `curExp` (thành thạo, sub 62 b0 = 0); UI gốc không hiện.
- Auto-skill nên dùng cùng điều kiện với client: `checkSkillValid`, `manaUseType`, cooldown, `isMeCanAttackOtherPlayer`, khoá theo `sleepEff`/`blindEff`/`stone`, và Kaioken cần HP > 10%. Gửi `selectSkill` rồi `useSelectedSkill`/`doFire`, không cần dựng gói tay.
- TTNL: client đã dự đoán hồi `damage`% mỗi giây. Mod có thể tự bật -45 status 1 khi HP/KI thấp và tắt status 3 khi đầy (client gốc không tự tắt).
- `sendPlayerAttack` nhận danh sách nhiều mob/char, nhưng client gốc chỉ gửi 1 mục tiêu. Server có chấp nhận nhiều mục tiêu hay không thì chưa kiểm chứng; server quyết định.

## 3. Item

Đường dẫn gốc: `src/dragonboy250/java/nro/`. C# = `Assembly-CSharp/` (pk9r). "sub N của X" = lệnh con trong dispatcher (`messageSubCommand` cho `SUB_COMMAND(-30)`, `messageNotMap` cho `NOT_MAP(-28)`). Cmd chỉ là tên hằng; một giá trị có thể được dùng lại cho nhiều lệnh con.

### 3.1 ItemTemplate / ItemTemplates: nạp danh mục item

**Khái niệm.** Danh mục tĩnh của mọi item. Client lưu cache trong RMS và chỉ tải lại khi version lệch.

**State.**
- `ItemTemplate` (ItemTemplate.java:4-12): `id`, `type`, `gender`, `name`, `description`, `strRequire` (sức mạnh yêu cầu), `iconID`, `part`, `isUpToUp` (cho phép cộng dồn).
- Tham số `level` của constructor (ItemTemplate.java:20) được đọc nhưng không lưu.
- `name` và `description` đi qua `Res.changeString` (ItemTemplate.java:30,32).
- `ItemTemplates.itemTemplate`: `MyHashTable` với khoá `Short(id)` (ItemTemplates.java:4-12).
- Option template: `GameScr.gI().iOptionTemplates[]` (Controller.java:544). `ItemOptionTemplate` gồm `id`, `name`, `type` (ItemOptionTemplate.java:4-6).

**Nguồn dữ liệu.** Tất cả vào `Controller.loadItemNew(DataInputStream, isSaveRMS)` (Controller.java:537). Byte đầu là `GameScr.vcItem` (version), byte thứ hai là kiểu khối:

| Kiểu | Nội dung | RMS |
|---|---|---|
| 0 | `short n` option template: `UTF name` + `byte` bỏ qua. Sau đó `short m` cặp `(short id, ubyte type)` gán `iOptionTemplates[id].type` (Controller.java:543-561) | `NRitem0` |
| 1 | Xoá bảng, `short n`. Mỗi template: `byte type, byte gender, UTF name, UTF desc, byte level, int strRequire, short icon, short part, bool isUpToUp`. id = chỉ số k (Controller.java:572-580) | `NRitem1`, `NRitemVersion` |
| 2 | **Bỏ qua** (`else if (short1 != 2)`, Controller.java:590). C# đọc `short start, short end` rồi thêm template [start, end) (C# Controller.cs:5644-5651) | (C# `NRitem2`) |
| 100 | `Char.partAnimFrames = readArrHead` | `NRitem100` |
| 101 | `Char.flyAnimHeadIds` | `NRitem101` |

Các đường gọi `loadItemNew`:
- `NOT_MAP(-28)` sub `UPDATE_ITEM(8)` (Controller.java:441-447). Client yêu cầu qua `Service.updateItem()`, gửi `messageNotMap(UPDATE_ITEM)` (Service.java:1569-1580).
- Main cmd **12**, không có hằng riêng vì 12 trùng `REQUEST_NPCPLAYER`. Nó gọi `readCmdExtraBig`, sub 0 rồi `loadItemNew` (Controller.java:4651-4656, 95-101).
- Từ cache: version server `GameScr.vsItem` đến ở Controller.java:287. Nếu `vsItem != vcItem` thì gọi `updateItem()`. Nếu bằng thì đọc `NRitem0/1/100/101` (Controller.java:346-370).

**Cơ hội cho mod**
- Dump `ItemTemplates.itemTemplate` (id → name/type/icon) ra file để tra id cho bộ lọc nhặt/bán.
- Kiểu 2 bị bỏ qua. Nếu server gửi template phân đoạn, item mới sẽ là `null`, gây NPE ở `ItemTemplates.get(...)`. Có thể port nhánh C# vào.

### 3.2 Giá trị `ItemTemplate.type`

Nguồn: hằng C# `Item.cs:21-55` (TYPE_*), `Mod/Constants/ItemTemplateType.cs` (bản pk9r) và chỗ Java so sánh.

| type | Ý nghĩa | Bằng chứng trong Java |
|---|---|---|
| 0 | Áo (TYPE_AO) | Mặc vào thì đặt `Char.body = template.part` (Controller.java:1314, 4064) |
| 1 | Quần (TYPE_QUAN) | Đặt `Char.leg = part` (Controller.java:1317, 4066) |
| 2 | Găng (TYPE_GANGTAY) | `isTypeBody` 0..5 (Item.java:270) |
| 3 | Giày (TYPE_GIAY) | như trên |
| 4 | Rada (TYPE_RADA) | như trên |
| 5 | Cải trang / avatar (TYPE_HAIR) | Không tô đỏ khi `compare<0` (Panel.java:2211); `getStarText` lấy type ≤5 (Item.java:160, mod) |
| 6 | Đậu thần (TYPE_DAUTHAN) | Cộng vào `GameScr.hpPotion` (Controller.java:1358, 4113); `useBeanFromBag` (Char.java:4637-4643) |
| 7 | Sách kỹ năng (TYPE_SACH) | Không có so sánh trong Java |
| 8 | Item nhiệm vụ (TYPE_NHIEMVU) | `Char.clearTask` xoá khỏi túi (Char.java:6202) |
| 9 | Vàng rơi đất (TYPE_GOLD) | Nhặt thì cộng `xu` (Controller.java:4411); túi đầy vẫn được auto-focus (Char.java:5259) |
| 10 | Ngọc xanh rơi đất (TYPE_DIAMOND) | Nhặt thì cộng `luong` (Controller.java:4416) |
| 11 | Ba lô / đồ đeo lưng (TYPE_BALO) | `isTypeBody` (Item.java:273) |
| 12 | Ngọc rồng (TYPE_NGOCRONG) | Chỉ có trong C# |
| 13 | Bùa (C# Charm) | Chỉ có trong C# |
| 14 | Đá nâng cấp | Icon thứ 2 trong hiệu ứng combine (Panel.java:7236) |
| 15 / 16 | Mảnh đá / bình phép (C#) | — |
| 22 | Vệ tinh (Satellite) | `ItemMap.isAuraItem` vẽ vòng hào quang bán kính `rO` (ItemMap.java:57, 77-90) |
| 23 | Thú cưỡi / phương tiện bay (TYPE_MOUNT) | `isTypeBody`; `setMountIsStart` (Char.java:5977) |
| 24 | Thú cưỡi VIP (TYPE_MOUNT_VIP) | Char.java:5977 |
| 25 | Gói 10 rada (C#) | — |
| 27 | Linh tinh / sự kiện. C# khai báo **trùng** `Miscellaneous = EventItem = 27` | — |
| 28 | Cờ (C#) | — |
| 29 | Item buff tiêu hao (C#) | — |
| 30 | Sao pha lê (C# Crystal) | — |
| 31 | Bánh sự kiện (C#) | — |
| 32 | Giáp tập luyện (TYPE_TRAINSUIT) | `isTypeBody` (Item.java:271) |
| 33 | Thẻ sưu tầm (C#) | — |
| 34 | Hồng ngọc rơi đất (TYPE_DIAMOND_LOCK / C# "Ruby") | Nhặt thì cộng `luongKhoa` (Controller.java:4421) |
| 35 | Mũ (TYPE_HAT; ItemTemplateType ghi "SecretSkillsBook") | `isTypeBody` (Item.java:272) |
| 36 / 37 | Danh hiệu / sách kỹ năng 2 (C#) | — |

`Item.isTypeBody()` (Item.java:269-275, giống C# Item.cs:364) quyết định menu "Sử dụng" theo hai nhánh:
- Item mặc được: lệnh `2000` gửi `getItem(BAG_BODY)`, cộng thêm "Cho đệ tử" (lệnh `2005`).
- Item dùng được: lệnh `2001` gửi `useItem` (Panel.java:2485-2491).

**Cơ hội cho mod**
- Lọc nhặt/bán theo `type` thay cho danh sách id: bỏ 9/10/34 khỏi lọc túi đầy, giữ 6 và 12.
- Viết enum `ItemType` bên Java theo bảng trên.

### 3.3 Item (instance) và ItemOption

**State `Item`** (Item.java:4-37). Field vanilla gồm:
- `template`, `quantity`, `itemOption[]`, `indexUI` (vị trí trong mảng gốc), `isSelect` (đã chọn để combine).
- `compare`: chênh option[0] so với đồ cùng type đang mặc.
- Shop: `buyCoin`, `buyGold`, `buySpec`, `iconSpec`, `isBuySpec`, `buyType`, `powerRequire`, `reason`, `newItem`, `isMe`.
- Ký gửi: `itemId`, `nameNguoiKyGui`, `kiguiPrice`, `quantilyToBuy`.
- Xem trước part: `headTemp`, `bodyTemp`, `legTemp`, `bagTemp`.
- Legacy: `options` (MyVector), `isLock`, `isExpires`, `upgrade`, `sys`, `saleCoinLock`.

Lưu ý thêm:
- Java **không có** `info`/`content`. Hai `readUTF` sau `quantity` bị đọc rồi bỏ (Controller.java:1295-1298). C# lưu chúng vào `item.info/content` (C# Item.cs:177-179, Controller.cs:1686).
- `isExpires` không được gán ở đâu, chỉ được copy trong `Char.clone` (Char.java:2693). Client không xử lý hạn dùng: không có code nào so `optionTemplate.id == 93`. Nếu item có hạn thì chỉ hiện thành dòng option chữ (suy luận).
- **Hàm mod trong Item.java** (không có trong C# Item.cs): `getEmptyBagSlotCount`, `isInNoPickList`, `addToNoPickList`, `removeFromNoPickList`, `isInPickList`, `addToPickList`, `removeFromPickList`, `isInSellList`, `findBagIndexByTemplateId`, `findBagItemByTemplateId`, `getStarCount`, `getStarText`, `paintItemIdName`, `hasSetOption`, `hasStarOption`, `getItemOptions`, `getOptionTemplate` (Item.java:39-253).
- `Item.isHaveOption(int id)` bỏ qua tham số và luôn so với 87 (Item.java:174-183). C# dùng `id` (Item.cs:321-329). Lỗi này vô hại vì nơi gọi duy nhất truyền 87 (Panel.java:3417). Có lẽ trình tối ưu đã inline hằng (suy luận).

**Đọc item từ mạng.** Định dạng chung cho body/bag/box/shop:
- `short templateId` (-1 = ô trống), `int quantity`, `UTF info` (bỏ), `UTF content` (bỏ), `ubyte nOpt`.
- Tiếp theo `nOpt ×` `readItemOption`: `short id`, `int param`. id = -1 cho ra `null` (Controller.java:18-31).

**ItemOption** (ItemOption.java:12-25): constructor đổi option 22 thành 6 và option 23 thành 7, cả hai `param *= 1000`. Theo C#, 6 và 7 là HP/KI (suy luận từ id; client không đặt tên). `getOptionString()` thay `#` trong `optionTemplate.name` bằng `param` (ItemOption.java:8-10). `Panel.getCompare` lặp lại phép đổi 22/23 (Panel.java:1840-1863). Nhánh đó gần như chết vì constructor đã đổi rồi. Chỉ option tạo bằng constructor rỗng mới lọt vào (suy luận).

**Quy tắc `getCompare`** (Panel.java:1826-1886):
- Item không thuộc body thì trả 0.
- Không có option thì trả -1.
- Có đồ cùng `type` đang mặc thì trả `opt[0].param − worn.opt[0].param`, ngược lại trả `opt[0].param`.
- `compare < 0` và `type != 5` thì chữ option tô đỏ (Panel.java:2211).

**Option id client xử lý riêng**

| id | Ý nghĩa (theo code) | Ở đâu |
|---|---|---|
| 6 / 7 | Đích đổi từ 22/23, param ×1000 | ItemOption.java:13-21; Panel.java:1840-1863 |
| 34 / 35 / 36 | OPT_STAR/MOON/SUN (C# Item.cs:3-7): vẽ overlay `o_1/o_2/o_3.png` lên icon | `Panel.paintOptItem` (Panel.java:6795-6830) |
| 41 | OPT_COLORNAME: màu tên, param 1→màu 0, 2→2, 3→8, 4→7 | Panel.java:7128-7146, 2186-2196 |
| 72 | OPT_LVITEM: cấp nâng `[+N]` sau tên; nền ô theo `getColorItemUpgrade(param)` | Panel.java:7119-7121, 2164, 7445-7474 |
| 87 | Ký gửi: có option này thì chỉ được "Bán bằng ngọc" (`10013`), không có thì "Bán bằng vàng" (`10012`) | Panel.java:3417-3421 |
| 102 | OPT_STARSLOT: số sao pha lê đã ép, lưu vào `ChatPopup.starSlot`. Khi `param > ChatPopup.numSlot(7)`, viền ô chạy hiệu ứng | Panel.java:7171, 1095-1096; ChatPopup.java:6,18 |
| 107 | OPT_MAXSTARSLOT: số lỗ sao tối đa, lưu vào `ChatPopup.maxStarSlot`. Popup vẽ sao theo nó (`>4` chia 2 hàng, `>=7` nhánh riêng) | Panel.java:7173; ChatPopup.java:407-426 |
| 102 / 107 | Không in thành dòng option trong danh sách | Panel.java:2205-2206, 2217 |
| 228 | Cường hoá: `param > 7` thì bật `cp.starCuongHoa[7..param-1]` | Panel.java:7183-7186 |
| 127–144 | Set kích hoạt. Chỉ hàm mod `Item.hasSetOption` dùng (Item.java:163-172) | — |
| 141 | `Char.isWearingFullSetOption(141)`: đủ 5 món ở slot 0..4 thì thời gian skill 3 ×2. Hàm `getSkill2Time` không có caller (Char.java:2387-2394, 3334-3352) | — |
| `name` bắt đầu bằng `$` | Option dạng cờ: param 1 dùng màu 1, param 0 dùng màu 0 (bỏ `$`) | Panel.java:7155-7163 |
| `optionTemplate.type > 0` | Dùng làm mã màu dòng option `|type|1|` | Panel.java:7175-7176 |

Bảng `getColorItemUpgrade(lv)` (Panel.java:7445-7474) có dạng `lv → mã màu`:
- 0..8 → 0, 9 → 4, 10 → 1, 11 → 5, 12 → 3, 13 → 2, còn lại → 6, âm → 0.
- `getColorItemBg(1..6)` đổi mã thành RGB (Panel.java:3876-3892). Mã 0 không có nền.

Lưu ý: hàm mod `Item.getStarCount` đọc option **107** (số lỗ tối đa), không đọc 102 (số đã ép) (Item.java:142). Chuỗi "N sao" do mod hiện ra là số lỗ.

**Cơ hội cho mod**
- Hiện thêm "đã ép/tối đa" (102/107) và `[+N]` (72) ngay trong danh sách túi.
- Sửa `getStarCount` sang 102, hoặc hiện cả hai.
- Lọc bán/vứt theo option: giữ đồ có 72 ≥ X, có 107, hoặc thuộc set 127–144.
- Khôi phục `info/content` từ hai `readUTF` đang bị bỏ.
- Sửa `isHaveOption` cho đúng tham số.

### 3.4 Túi / rương / body / đệ tử

**State.**
- `Char.arrItemBody` (Char.java:345), `arrItemBag` (:200), `arrItemBox` (:302), `arrItemShop[][]` (:273). Đệ tử: `Char.myPetz().arrItemBody` (Controller.java:2145).
- Phụ trợ: `GameScr.hpPotion` (tổng đậu), `hasCapsuleSpecial`/`hasCapsuleNormal` (item 194/193), `Panel.hasUse` (số ô rương đã dùng).

**Lệnh nhận**

| Lệnh | Payload / hành vi | File:line |
|---|---|---|
| `SUB_COMMAND(-30)` sub `0` (const `LOGIN`) "me load all" | … `long xu`, `int luongKhoa`, `int luong`. Sau đó `byte nBody` + items, `byte nBag` + items, `byte nBox` + items, … `short idAuraEff`, `byte idEff_Set_Item`, `short idHat` | Controller.java:1246-1436 |
| `BODY(-37)` action 0 | `short head`, `ubyte n` + items; cập nhật `body`/`leg` | Controller.java:4032-4072 |
| `BAG(-36)` action 0 | `ubyte n` + items, tính lại `hpPotion` và capsule | Controller.java:4076-4124 |
| `BAG(-36)` action 2 | `byte index`, `int qty`. qty=0 thì xoá ô; giảm `hpPotion` nếu là type 6 | Controller.java:4127-4145 |
| `BOX(-35)` action 0 | `ubyte n` + items | Controller.java:4147-4176 |
| `BOX(-35)` action 1 | Mở rương (`byte isClan` tuỳ chọn), gọi `setTypeBox` | Controller.java:4178-4190 |
| `BOX(-35)` action 2 | `byte index`, `int qty` | Controller.java:4192-4199 |
| `REFRESH_ITEM(100)` | `byte where (0 body / 1 bag)`, `byte index`, rồi item. Ghi đè tại chỗ | Controller2.java:778-810 |
| `SUB_COMMAND` sub `BOX_SORT(19)` | `Char.stackBoxItems()` gộp item `isUpToUp` cùng template/`isLock` rồi dồn ô (client tự làm) | Controller.java:1720-1721; Char.java:2544-2580 |
| `REQUEST_ITEM_PLAYER(90)` | Xem đồ người khác: `ubyte idx`, `int saleCoinLock`, `byte sys`, options → `currentCharViewInfo.arrItemBody[idx].options` | Controller.java:5149-5150, 729-746 |

**Lệnh gửi**

`Service.useItem(type, where, index, template)` gửi `USE_ITEM(-43)`. Khi `index == -1`, client gửi thêm `short template` để dùng theo id. Lệnh không gửi khi `statusMe == 14` (chết) (Service.java:875-889). Các giá trị dùng:

| type | where | Ý nghĩa | File:line |
|---|---|---|---|
| 0 | 1 | Dùng item trong túi | Panel.java:5369 |
| 0 | 0 | Dùng item đang mặc | Panel.java:5369 |
| 1 | 0/1 | "Vứt" (MOVEOUT) | Panel.java:5385 |
| 0 / 1 | 2 | Dùng / vứt trong rương | Panel.java:5349-5351 |
| 2 / 3 | — | Xác nhận | Panel.java:5391 |
| -1 | -1 | `isBag30Usable` | GameScr.java:2852 |

Luồng xác nhận: server trả `USE_ITEM(-43)` với `byte action, byte where, byte index, UTF info`. Client gọi `Panel.itemRequest` hiện YES/NO (Panel.java:4736-4746; Controller.java:3993-3998). Bấm YES thì gửi `useItem(action==0 ? 3 : 2, where, index)` (Panel.java:5387-5391).
- Mod chen vào đây: `TaiptMod.filterItemEnabled && filterItemAction == 1` thì tự xác nhận, không hỏi (Panel.java:4742).

`Service.getItem(type, index)` gửi `GET_ITEM(-40)` (Service.java:1296-1300). `type` lấy từ hằng `Panel` (Panel.java:39-45):

| Hằng | Giá trị |
|---|---|
| `BOX_BAG` | 0 |
| `BAG_BOX` | 1 |
| `BODY_BOX` | 3 |
| `BAG_BODY` | 4 |
| `BODY_BAG` | 5 |
| `BAG_PET` | 6 |
| `PET_BAG` | 7 |

Client không xử lý phản hồi -40, kể cả trong C#. Server gửi lại BAG/BODY/BOX (suy luận).

**Chỉ số UI.** Tab túi trong Panel ghép body rồi bag, mỗi trang 20 ô:
- `getInventorySelectBody = sel − 1 + page·20` (Panel.java:8992-8994).
- `getInventorySelectBag = sel − 1 + page·20 − body.length` (Panel.java:2539-2541).
- Ô `sel == 0` là nút chuyển trang (Panel.java:2473).

**Panel.type** (giá trị gán trong `setType*`):

| type | Bảng |
|---|---|
| 0 | Chính (tab 1 = hành trang) |
| 1 | Shop |
| 2 | Rương |
| 3 | Khu |
| 4 | Bản đồ |
| 7 | Chỉ body |
| 8 | Tin nhắn |
| 9 | Thành tích |
| 10 | Menu người chơi |
| 11 | Bạn bè |
| 12 | Combine |
| 13 | Giao dịch |
| 14 | Chuyển map |
| 15 | Top |
| 16 | Kẻ thù |
| 17 | Ký gửi |
| 18 | Cờ |
| 19 | Tuỳ chọn |
| 20 | Tài khoản |
| 21 | Đệ tử |
| 22 | Auto |
| 23 / 24 | Thông tin game |
| 25 | Kỹ năng đặc biệt |
| 26 | `paintNapTien` (Panel.java:6539) |

Các dòng gán nằm ở Panel.java:510, 893, 5815, 7764, 6855, 4968, 4884, 758, 7901, 6936, 3620, 7388, 4252, 5854, 4975, 8997, 8921, 7868, 4267, 1890, 4706, 5800, 682. Không có code nào gán `type = 26`.

**Cơ hội cho mod**
- Hook `BAG` action 0/2 để đếm item theo id (đậu, capsule, đá) mà không quét lại mảng.
- Tự xác nhận `USE_ITEM` có chọn lọc theo chuỗi `info`, an toàn hơn cờ toàn cục hiện tại.
- Tự sắp/gộp túi: client đã có `stackBoxItems` cho rương; làm tương tự cho túi để hiển thị (chỉ phía client).

### 3.5 Đậu thần (phần item) và capsule

- Đậu là item `type == 6`. `GameScr.hpPotion` là tổng số đậu, hiện ở HUD (GameScr.java:236, 1994, 2008).
- Dùng đậu: `GameScr.doUseHP()` chỉ chạy khi không bị hoá đá/mù/giữ, cooldown client **10 000 ms** (`lastUsePotion`, GameScr.java:1393-1407). Hàm gọi `Char.useBeanFromBag()`, lệnh này gửi `useItem(0, 1, -1, templateId)` theo id của ô đậu đầu tiên (Char.java:4636-4648). Hết đậu thì báo `outOfMagicBean`.
- Phím tắt: phím cách (ASCII 32, QWERTY) gọi `doUseHP` (GameScr.java:3104-3108).
- Auto-play gốc (`canAutoPlay`):
  - HP hoặc MP ≤ 20% thì `doUseHP()` (GameScr.java:4687-4689).
  - Không còn đậu thì cứ 150 tick gửi `Service.requestPean()` (`REQUEST_PEAN(-114)`, không payload) (GameScr.java:4675-4685; Service.java:236-240).
- Thu hoạch: `MagicTree.perform(1)` gửi `magicTree(1)` (`MAGIC_TREE(-34)`) (MagicTree.java:74-77; Service.java:174-177). Phần cây do người khác viết.
- Capsule: 193 (thường) và 194 (đặc biệt) bật cờ `hasCapsule*`. Nút trên HUD dùng ô 194 trước, sau đó 193 (GameScr.java:2854-2891). Dùng capsule thì đóng panel (Panel.java:5352-5354, 5370-5372).
- Phím `c`/`b` (capsule 193/194, bông tai 454/921) là của mod, chỉ chạy khi `TaiptMod.hotkeyEnabled` (GameScr.java:3110-3140).

**Cơ hội cho mod**
- Cooldown đậu 10 s chỉ là chặn phía client. Server có cooldown riêng hay không thì client không biết (suy luận).
- Ngưỡng 20% của auto-play đang hard-code. Mod có thể cho cấu hình riêng HP/MP.
- `requestPean` khi hết đậu là cách lấy đậu từ xa có sẵn trong client.

### 3.6 ItemTime: item có thời gian

**State.**
- `Char.vItemTime` (Vector, Char.java:10): icon buff.
- `GameScr.textTime`: dòng chữ đếm ngược.
- `ItemTime` (ItemTime.java:4-15): `idIcon`, `minute`, `second`, `time`, `coutTime`, `per`, `isText`, `dontClear`, `isEquivalence`, `text`.

**Lệnh.**
- `ITEM_TIME(-106)`: `short iconId`, `short seconds`. Icon đã tồn tại thì `initTime` (reset), chưa có thì thêm mới (Controller2.java:454-463). Danh sách bị xoá khi login (Controller.java:1251).
- `PLAYER_UP_EXPDOWN(65)` được dùng làm "text time": `byte id`, `UTF text`, `short seconds`. `seconds == 0` thì xoá; `-1` thì `dontClear` (không tự xoá, không hiện giờ) (Controller.java:5040-5057; ItemTime.java:101-117).

**Đếm giờ** (`update`, ItemTime.java:130-153; gọi mỗi frame ở GameScr.java:5126-5127):
- Mỗi ≥ 1000 ms: `second--`, `coutTime--`. Khi `second ≤ 0` thì `second = 60` (không phải 59) và `minute--`, nên mỗi lần sang phút lệch thêm 1 giây.
- `per = coutTime·100/time`.
- Xoá khi `minute < 0`.
- `idIcon == 14` thì vẽ thanh tiến độ thay chữ (`isEquivalence`, ItemTime.java:48-59, 85).

Vẽ trên HUD: icon cách nhau 24 px ở y = 55, nhãn `N'` hoặc `Ns` khi `minute == 0` (GameScr.java:1140-1153).

**Cơ hội cho mod**
- Bảng buff còn lại (`vItemTime`) để auto dùng lại item buff khi `minute == 0 && second < X`.
- Sửa `second = 59` nếu cần hiển thị chính xác.

### 3.7 ItemMap: item rơi trên đất và nhặt

**State.** `GameScr.vItemMap`. `ItemMap` (ItemMap.java:10-31) gồm `itemMapID`, `template`, `x/y`, `xEnd/yEnd`, `vx/vy`, `status`, `playerId` (chủ sở hữu), dữ liệu aura cho type 22. Kích thước va chạm 20×20 (ItemMap.java:33, 175).

**Lệnh thêm item**

| Lệnh | Payload | File:line |
|---|---|---|
| `MAP_INFO` gọi `loadInfoMap` | `byte n` × (`short id, short tmpl, short x, short y, int owner` [+ `short radius` nếu owner == -2]); bỏ trùng id | Controller.java:1010-1033 |
| `ITEMMAP_ADD(68)` | cùng định dạng | Controller.java:5061-5084 |
| `NPC_DIE` (mob chết rơi đồ) | `byte n` × (`short id, short tmpl, short x, short y, int playerId`); rơi từ vị trí mob | Controller.java:5311, 5335-5345 |
| `NPC_CHANGE` | 1 item rơi từ mob | Controller.java:5700-5716 |
| `ME_THROW(-18)` / `PLAYER_THROW(-14)` | Vứt đồ: mình thì xoá luôn ô túi `arrItemBag[idx]` | Controller.java:4477-4499 |

Lệnh xoá: `ITEMMAP_REMOVE(-21)` (`short id`, Controller.java:4388-4396). `ITEMMAP_PLAYERPICK(-19)` (`short id, int charId`): item bay về người nhặt rồi tự xoá khi tới nơi (Controller.java:4456-4475; ItemMap.java:167-184).

**Nhặt** — `GameScr.pickItem()` (GameScr.java:432-462):
1. Quay mặt về phía `itemFocus`.
2. Nếu `|dx| ≤ 40` và `|dy| < 40` thì gửi `Service.pickItem(itemMapID)`, tức `ITEMMAP_MYPICK(-20)` + `short id` (Service.java:712-715).
3. Nếu xa hơn thì đặt `MovePoint` để đi tới, với lệnh kết thúc 8002.
4. Template **673** hỏi xác nhận `confirmPickItem` trước khi nhặt (GameScr.java:443-457, 1770).

**Chọn focus tự động** — `Char.searchFocus` (Char.java:5250-5268):
- Item trong ô ±48 px, chọn item gần nhất theo khoảng cách Chebyshev.
- Khi `GameScr.auto != 0` và `isBagFull()` thì bỏ item khác type 9 (GameScr.java:1226-1234).

**Phản hồi nhặt `ITEMMAP_MYPICK(-20)`** (Controller.java:4398-4454):
- Payload: `short id`, `UTF msg`, `short qty`. Với type 9/10/34, server gửi thêm một `short` nữa, client cộng giá trị đó vào `xu`/`luong`/`luongKhoa`.
- `msg == ""` thì hiện "+N" bay lên (vàng/ngọc), hoặc "Bạn nhận được N <tên>". `msg` khác rỗng và dài hơn 1 ký tự thì hiện `msg`.

**Chủ sở hữu.** `ItemMap.playerId` có lưu, nhưng code vanilla chỉ đọc ở `Hint` (gợi ý nhiệm vụ item 73, Hint.java:102). Client **không lọc** item của người khác. Quyền nhặt do server quyết định.

**Cơ hội cho mod**
- Auto-nhặt: lọc `playerId == myCharz().charID || playerId == -1` (suy luận về -1) để khỏi gửi lệnh nhặt vô ích.
- Nhặt từ xa: ngưỡng 40 px chỉ là kiểm tra client. Server có kiểm khoảng cách không thì client không biết. Phải thử, không suy diễn.
- Đếm thu nhập: hook nhánh type 9/10/34 trong -20 và `ME_CHANGE_COIN`.

### 3.8 Shop: mua / bán / ký gửi

**Mở shop** `SHOP(-44)` (Controller.java:3880-3991). Payload: `byte typeShop`, `ubyte nTab`, rồi mỗi tab: `UTF "tên\nphụ"` [+ `ubyte maxPage` nếu type 2], `ubyte n`, rồi mỗi item: `short tmpl`, các field riêng theo typeShop (bảng dưới), `ubyte nOpt` + options, `byte newItem`, `byte hasPart` → 4 × short part, [+ `UTF nameNguoiKyGui` nếu type 2 và `TaiptMidlet.VERSION ≥ 237`].

| typeShop | Field riêng | Lệnh khi bấm (Panel.java:3285-3430) |
|---|---|---|
| 0 | `int buyCoin, int buyGold` | Vàng: `3000` gửi `buyItem(0, tmplId)`. Ngọc: `3001` gửi `buyItem(1, tmplId)`. Giá 0/0 thì "Nhận miễn phí" `3000`. Tab cuối là "Bán" với `3002` |
| 1 | `long powerRequire` (học kỹ năng) | `3004` gửi `buyItem(3, tmplId)` |
| 2 | Ký gửi: `short itemId, int buyCoin, int buyGold, byte buyType, int qty, byte isMe` | `10016/10017` gửi `kigui(3, itemId, 0/1, giá)` |
| 3 | `short iconSpec, int buySpec` (tiền đặc biệt) | `3005` gửi `buyItem(3, tmplId)` |
| 4 | `UTF reason` (hộp quà / rương phụ) | `30001/30002/30003` gửi `buyItem(0/1/2, selected)`, với `selected` là **chỉ số** |
| 8 | `int buyCoin, int buyGold, int qty` | `30001/30002` (như trên) |

`Service.buyItem(type, id, quantity)` gửi `ITEM_BUY(6)`: `byte type`, `short id` (Service.java:377-383). **Java bỏ qua `quantity`**. C# ghi thêm `short quantity` khi `quantity > 1` (C# Service.cs:1146-1147). Mọi nơi gọi trong Java đều truyền 0.

Phản hồi `ITEM_BUY(6)`: `long xu, int luong, int luongKhoa` (Controller.java:4593-4600).

Client **không chặn mua khi thiếu tiền**. Giá chỉ tô đỏ khi `xu < buyCoin` / `luong < buyGold` (Panel.java:1721, 1733). Server quyết định.

**Bán** — `ITEM_SALE(7)`:
1. Client gửi `saleItem(0, where 0 body / 1 bag, index)`.
2. Server trả `byte type, short id, UTF info` (giá) (Controller.java:4602-4606).
3. Client hiện YES/NO (Panel.java:5608-5613).
4. Client gửi `saleItem(1, type, id)` (Service.java:220-226; Panel.java:5413-5427).

Client không có công thức giá bán: server quyết định.

**Ký gửi** — `KIGUI(-100)` (Service.java:558-585):
- action 0: đăng bán, gửi `short itemId, byte moneyType (0 vàng / 1 ngọc), int giá, int qty`.
- action 1: huỷ (`10014`).
- action 2: nhận tiền (`10015`).
- action 3: mua.
- action 4: chuyển trang, gửi `byte tab, byte page`.
- action 5: "lên top" (`10018`).

Bán bằng ngọc thì hiện cảnh báo `notiRuby` trước: người bán nhận lại **Hồng Ngọc** (Panel.java:4691-4702; mResources.java:402). Server trả trang qua `KIGUI(-100)` (Controller2.java:567-633).

**Cơ hội cho mod**
- Mua số lượng lớn: thêm `if (quantity > 1) writeShort(quantity)` như bản C#. Cần thử xem server bản này có đọc field đó không.
- Auto-bán: đã có trong mod. Có thể dùng luồng 2 bước `saleItem(0)` → `saleItem(1)` và bỏ dialog.
- Cảnh báo trước khi mua nếu thiếu tiền. Client hiện chỉ tô màu.

### 3.9 Combine: nâng cấp / ép sao / pha lê

Lệnh `COMBINNE(-81)` (Controller.java:2838-2936):

| action | Hành vi |
|---|---|
| 0 | `UTF info, UTF topInfo` thì `setTypeCombine` (Panel.type 12) và hiện |
| 1 | `byte n` × `byte indexUI`: server báo các ô túi đã chọn. Đánh `isSelect`, đưa vào `panel.vItemCombine` |
| 2 | `combineSuccess = 0`, hiệu ứng 0 |
| 3 | `combineSuccess = 1`, hiệu ứng 0 |
| 4 / 5 / 7 | `short icon`, hiệu ứng 1 / 2 / 4 |
| 6 | `short icon1, short icon3`, hiệu ứng 3 |
| 8 | `combineSuccess = 1`, hiệu ứng 4 |

Sau action, server có thể gửi thêm `short npcId, short x, short y` để đặt vị trí hiệu ứng (Controller.java:2913-2932). Hiệu ứng 0 dùng icon item `type 14` (đá) làm icon thứ hai (Panel.java:7227-7241). Nghĩa của 0/1 (thành công hay thất bại) là suy luận; code chỉ chọn Effect 20/21 hoặc 22 (Panel.java:7996-8035).

Gửi lên:
- Trong túi chọn "Sử dụng để kết hợp" (`6000`, Panel.java:2481-2482). Nút xác nhận gọi `Service.combine(action, vItemCombine)`, gửi `byte 1` (luôn 1, **bỏ qua tham số action**), `byte n`, `n × byte indexUI` (Service.java:1647-1660; Panel.java:5624-5638).
- `Service.crystalCollectLock(items)` gửi `UPPEARL_LOCK(13)` + danh sách `indexUI` (Service.java:522-535).

Client **không có công thức** tỉ lệ, giá, số sao: server quyết định. `UPGRADE(14)`, `UPPEARL_LOCK(13)` (bản nhận) và `CONVERT_UPGRADE` chỉ là case rơi vào nhánh không làm gì (Controller.java:2062-2063, 408). `ITEM_SPLIT(40)` không có handler.

**Cơ hội cho mod**
- Auto-combine (ép sao / nâng cấp lặp): chọn `indexUI` rồi gửi `combine` và chờ action 2/3/8 làm tín hiệu xong.
- Ghi log kết quả (action 2/3/4…) để thống kê tỉ lệ thực tế.

### 3.10 Cải trang / part preview

- Cải trang là `type 5`, thuộc body. Server gửi part xem trước theo item trong shop (`setPartTemp`, Controller.java:3963-3969).
- Khi chọn item trong túi/shop, client gọi `Char.myCharz().setPartTemp(head, body, leg, bag)` để vẽ thử (Panel.java:2504, 3431, 7021).
- Mặc áo/quần (type 0/1) đổi trực tiếp `Char.body/leg = template.part`. Mũ/aura/set đến khi login: `idAuraEff`, `idEff_Set_Item`, `idHat` (Controller.java:1432-1434).

**Cơ hội cho mod**: "phòng thử đồ" offline, gọi `setPartTemp` với part tuỳ ý (chỉ client).


## 4. Map

Đường dẫn file tương đối với `src/dragonboy250/java/nro/`. Tên hằng `T_*`, `MA_*`, `TYPE_*` lấy từ client C# (`TileMap.cs`, `Mob.cs`). Bản Java đã inline thành số.

### 4.1 TileMap: state và lưới tile

**Khái niệm.** Map là lưới `tmw × tmh` ô. Mỗi ô rộng `size = 24` px (`TileMap.java:10`). `maps[]` giữ chỉ số ảnh tile (giá trị 0 nghĩa là ô trống, vì khi vẽ lấy `maps[...] - 1`, xem `TileMap.java:361`). `types[]` giữ bitmask va chạm và hiệu ứng của từng ô.

| Field (static) | Ý nghĩa | Nguồn |
|---|---|---|
| `mapID` (`TileMap.java:51`) | id template map | MAP_INFO `readUnsignedByte` (`Controller.java:4339`) |
| `planetID` (`:50`) | hành tinh, dùng làm chỉ số `mResources.planetNames` (`Panel.java:4834`) và kiểu tàu khi teleport | MAP_INFO (`Controller.java:4340`) |
| `tileID` (`:34`) | bộ tile set (ảnh `/t/<tileID>...`, `TileMap.java:98-129`) | MAP_INFO (`Controller.java:4341`) |
| `bgID` (`:35`), `bgType` (`:40`) | nền | MAP_INFO (`Controller.java:4342`, `:1212`) |
| `mapName` (`:12`) | tên map hiển thị | MAP_INFO `readUTF` (`Controller.java:4345`) |
| `zoneID` (`:44`) | khu hiện tại | MAP_INFO `readByte` (`Controller.java:4346`) |
| `tmw`, `tmh` (`:36`, `:48`), `pxw`, `pxh` (`:24`, `:28`) | kích thước theo ô và theo px (`pxw = tmw*size`, `TileMap.java:161-162`) | resource `/mymap/<id>` hoặc REQUEST_MAPTEMPLATE |
| `maps[]`, `types[]` (`:42`, `:45`) | chỉ số tile và cờ tile, phẳng `y*tmw + x` | như trên. `types` được tính trong `loadMap` |
| `tileType[][]`, `tileIndex[][][]` (`:37`, `:49`) | bảng tile set: với mỗi tileID có danh sách (cờ, các chỉ số tile mang cờ đó) | cmd TILE_SET (-82) (`Controller.java:2817-2837`) |
| `mapNames[]` (`:25`) | tên mọi map theo id | UPDATE_MAP (`Controller.java:1954-1958`) |
| `vGo` (`:16`) | danh sách `Waypoint` của map | MAP_INFO |
| `vCurrItem`, `vItemBg` (`:18`, `:17`) | vật trang trí nền (`BgItem`) | MAP_INFO + ITEM_BACKGROUND |
| `isMapDouble` (`:11`) | byte cuối MAP_INFO khác 0 | `Controller.java:4359` |
| `offlineId = {21,22,23,39,40,41}` (`:20`) | map offline | hằng |

**Cờ tile (`types[]`)**:

| Hằng (C#) | Giá trị | Dùng ở client Java |
|---|---|---|
| T_EMPTY | 0 | ô trống, khi `tileTypeAt(x,y) == 0` thì bóng rơi xuống (`Mob.java:771`) |
| T_CENTER | 1 | — |
| T_TOP | 2 | mặt đứng được: chạm đất (`Mob.java:851`, `Char.java:2881`), teleport tìm mặt đất (`Teleport.java:52`) |
| T_LEFT | 4 | tường trái (`Char.java:2805`, `:2983`) |
| T_RIGHT | 8 | tường phải (`Char.java:2812`, `:2991`) |
| T_TREE | 16 | vẽ parallax (`TileMap.java:373-376`) |
| T_WATERFALL | 32 | vẽ thác (`TileMap.java:363-364`) |
| T_WATERFLOW | 64 | mặt nước (`TileMap.java:244-273`) |
| T_TOPFALL | 128 | đầu thác (`TileMap.java:365-366`) |
| T_OUTSIDE | 256 | không vẽ ô (`TileMap.java:362`) |
| T_DOWN1PIXEL | 512 | ô lún 1px. Client tự bật/tắt bit này dưới chân nhân vật (`TileMap.addTileType`/`removeTileType`, `TileMap.java:138-142`, `:207-211`; gọi ở `Char.java:4621-4632`) |
| T_BRIDGE | 1024 | cầu (`Char.java:4620`) |
| T_UNDERWATER 2048, T_SOLIDGROUND 4096 | | không thấy dùng trực tiếp trong Java (đã grep `Char.java`) |
| T_BOTTOM | 8192 | trần: chạm thì rơi (`Char.java:710`, `:1673`, `:3904`) |
| T_DIE 16384, T_HEBI 32768, T_BANG 65536, T_JUM8 131072, T_NT0 262144, T_NT1 524288 | | chỉ có trong C# (`TileMap.cs:33-43`) |

Hằng kiểu địa hình nền (C# `TileMap.cs:141-171`): TRAIDAT_DOINUI 0, TRAIDAT_RUNG 1, TRAIDAT_DAORUA 2, TRAIDAT_DADO 3, NAMEK_DOINUI 4, NAMEK_THUNGLUNG 5, NAMEK_RUNG 6, NAMEK_DAO 7, SAYAI_DOINUI 8, SAYAI_RUNG 9, SAYAI_CITY 10, SAYAI_NIGHT 11, KAMISAMA 12, TIME_ROOM 13, HELL 15, BEERUS 16, THE_HELL 19.

**Hàm tra cứu:**
- `tileTypeAt(int x, int y)`: đối số là toạ độ **ô**. Trả `types[y*tmw + x]`. Nếu ngoài biên thì trả **1000** (`TileMap.java:285-291`). 1000 = 512|256|128|64|32|8, không có bit T_TOP.
- `tileTypeAt(int px, int py, int t)`: đối số là **pixel**. Trả `(types[py/24*tmw + px/24] & t) == t`. Nếu ngoài biên thì trả `false` (`TileMap.java:293-299`).
- `tileTypeAtPixel(px, py)`: đối số là pixel. Trả mask, ngoài biên trả 1000 (`TileMap.java:417-423`).
- `tileXofPixel`/`tileYofPixel` làm tròn xuống bội của 24 (`TileMap.java:94-96`, `:342-344`).
- `loadMap(tileId)`: với mỗi ô, nếu `maps[i]` nằm trong `tileIndex[tileId-1][j]` thì `types[i] |= tileType[tileId-1][j]` (`TileMap.java:160-187`). Nghĩa là va chạm được suy ra hoàn toàn ở client, từ tile set (TILE_SET) cộng với lưới `maps`.

**Cơ hội cho mod**
- Đọc trực tiếp `TileMap.types` để làm pathfinding hoặc kiểm tra đứng được (bit 2). Không cần server.
- Đọc `TileMap.mapNames[id]` để hiện tên mọi map theo id (đã có sau UPDATE_MAP).
- Khi gọi `tileTypeAt` theo ô, kiểm tra biên trước: giá trị 1000 dễ gây hiểu nhầm là ô có cờ.

### 4.2 MapTemplate

`MapTemplate` chỉ có các mảng 3 phần tử: `tmw`, `tmh`, `pxw`, `pxh`, `maps`, `types`, `vCurrItem` (`MapTemplate.java:4-10`). Chỉ số là giới tính/hành tinh. Class này chỉ được dùng ở màn tạo nhân vật (`CreateCharScr.java:51`, `:97`), không dùng cho map khi chơi.

**Cơ hội cho mod**
- Không đáng dùng. Dữ liệu map khi chơi nằm trong `TileMap`.

### 4.3 Nạp map: UPDATE_MAP, MAP_INFO, REQUEST_MAPTEMPLATE, TILE_SET

**Luồng client:**
1. **UPDATE_MAP** là lệnh con 6 của NOT_MAP (-28), trong `messageNotMap` (`Controller.java:270`, `:412-426`). `createMap` đọc lần lượt `vcMap`, `mapNames[]`, `Npc.npcTemplates[]` (tên, head/body/leg, menu) và `Mob.arrMobTemplate[]` (`Controller.java:1951-1991`). Gói này được lưu RMS `NRmap`/`NRmapVersion` (`Controller.java:419-421`).
2. **TILE_SET** (-82) điền `tileType`/`tileIndex` (`Controller.java:2817-2837`).
3. **MAP_INFO** (-24) được xử lý ở `Controller.java:4327-4367`. Client reset các vector (`GameScr.resetAllvector`, `vGo`, `PopUp.vPopups`). Sau đó đọc theo thứ tự:
   `mapID` (ubyte), `planetID`, `tileID`, `bgID`, 1 byte bỏ qua, `mapName` (UTF), `zoneID`.
   Tiếp theo client thử `loadMapFromResource(mapID)` từ `/mymap/<id>`: byte `tmw`, byte `tmh`, rồi `tmw*tmh` byte tile (`TileMap.java:193-205`). Nếu thất bại thì gọi `Service.requestMaptemplate(mapID)` (lệnh NOT_MAP con 10, `Service.java:146-158`) và giữ gói trong `messWait` (`Controller.java:4350-4353`).
   Cuối cùng gọi `loadInfoMap(msg)`, rồi đọc `isMapDouble`.
4. **REQUEST_MAPTEMPLATE** (lệnh con 10 của NOT_MAP) trả `tmw`, `tmh` và mảng byte `maps`. Client chạy tiếp `loadInfoMap(messWait)` (`Controller.java:452-489`).
5. `loadInfoMap` (`Controller.java:846-1225`) đọc theo thứ tự:
   - toạ độ nhân vật `cx`, `cy` (short, `:852-856`);
   - waypoint: n × (`minX`, `minY`, `maxX`, `maxY` short; `isEnter`, `isOffline` bool; `popupText` UTF) (`:879-896`);
   - mob: n × 14 trường cộng `isBoss`, xem 5.2 (`:898-965`);
   - 1 byte bỏ qua, rồi **NPC**: n × (`status` byte, `x` short, `y` short, `templateId` byte, `avatar` short) (`:974-1009`);
   - item map: n × (`itemMapID`, `templateId`, `x`, `y` short; `playerId` int; nếu `playerId == -2` thì thêm short) (`:1011-1038`);
   - BgItem: n × (`id`, `x`, `y` theo ô) và các key/value `eff`/`beff` (`:1071-1209`). Nhánh `lowGraphic` chỉ đọc bỏ qua (`:1046-1069`);
   - `bgType`, `teleportType` truyền vào `loadCurrMap` (`:1212-1213`).
6. `loadCurrMap(teleportType)` (`Controller.java:649-727`) chạy theo thứ tự: `loadTileImage`, `loadMap(tileID)` (tính `types`), `loadGameScr`, `loadBG`. Sau đó:
   - nếu `cy <= 10` và `teleportType ∉ {0,2}` thì thêm `Teleport` (tàu bay xuống) (`:699-703`);
   - hiện `InfoDlg(mapName, "Khu " + zoneID)` (`:720`).
7. `GameScr.switchToMe()` gửi **FINISH_LOADMAP** (-39) (`GameScr.java:3858-3868`, `Service.java:1400-1413`).

Lỗi trong `loadInfoMap` dẫn tới `resetToLoginScr` (`Controller.java:1214-1219`). Dòng `XMap.reloadCurrentMap()` (`:1219`) và `PetHelper.nudgeCharMove()` (`:1224`) là mã mod chèn vào code gốc.

**NPC theo map.** Client **không** có danh sách NPC cố định theo map. Danh sách NPC của map hiện tại chỉ đến từ MAP_INFO (`Controller.java:975-1009`). Client lọc theo nhiệm vụ trước khi thêm:
- template 6 luôn bị bỏ (`:986`);
- template 7/8/9 bị ẩn khi `taskId < 7`, hoặc khi `taskId == 7 && index <= 1` (`:988-991`);
- template 16 bị ẩn khi `taskId < 6` (`:996`);
- template 4 là `MagicTree` (Đậu thần) và kích hoạt `Service.magicTree(2)` (`:997-1000`).

NPC_ADD_REMOVE (-73) bật/tắt `isHideNpc` theo `npcTemplateId` (`Controller.java:5247-5263`). `Npc.npcTemplates` (tên, menu) có sẵn cho mọi NPC từ UPDATE_MAP.

**Cơ hội cho mod**
- Hook cuối `loadInfoMap` / `loadCurrMap` làm sự kiện "vào map xong", có sẵn `mapID`/`zoneID`/`vMob`/`vNpc`/`vGo`.
- Có thể đọc trước file `/mymap/<id>` (cùng định dạng `loadMapFromResource`) để có lưới tile của map chưa vào. Nhưng waypoint và NPC của map khác thì client không có.
- Dùng `Npc.npcTemplates[id].menu` để biết nhãn menu NPC mà không cần mở menu.

### 4.4 Khu (zone)

**State:**
- `TileMap.zoneID`.
- `GameScr.zones[]`, `pts[]`, `numPlayer[]`, `maxPlayer[]`, `rankName1/2[]`, `rank1/2[]` (`GameScr.java:1470-1498`).

**Giao thức:**
- Client gửi `Service.openUIZone()` = cmd OPEN_UI_ZONE (29) không có payload (`Service.java:1741-1752`). Server trả cùng cmd, gồm `n`, sau đó n × (`zoneId` byte, `pts` byte, `numPlayer` byte, `maxPlayer` byte, `hasRank` byte; nếu hasRank==1 thì `rankName1` UTF, `rank1` int, `rankName2` UTF, `rank2` int) (`Controller.java:4677-4678`, `GameScr.java:1483-1494`).
- Panel khu được vẽ ở `Panel.paintZone` (`Panel.java:4786-4817`). Cột màu lấy theo `zoneColor[pts]` = {0: 0x00AA00 xanh, 1: 0xE0F812 vàng, 2: 0xD80000 đỏ} (`Panel.java:848`). Chữ dạng `numPlayer/maxPlayer`. `pts` là mức độ đông của khu (suy luận từ màu). Zone id `-1` thì không vẽ số (`Panel.java:4806`).
- Chuyển khu dùng `Service.requestChangeZone(zoneId)` = cmd ZONE_CHANGE (21), payload 1 byte (`Service.java:1126-1135`). Panel loại 3 gọi hàm này khi đóng panel sau khi chọn khu, nếu `cHP > 0` và `statusMe != 14` (`Panel.java:5103-5108`). Lệnh 11067 về khu 0 (`GameScr.java:1779-1783`). Client tự gửi `requestChangeZone(-1)` khi bị đánh trong PLAYER_ATTACK_PLAYER (`Controller.java:3285`) lúc đang `isAutoPlay && canAutoPlay` (`Controller.java:3316-3321`). Server chọn khu (suy luận).
- Client không nhận ZONE_CHANGE. Server trả lời bằng MAP_INFO mới (case ZONE_CHANGE chỉ rơi vào `default`, `Controller.java:2069`, `:2125`).
- Map 135–138: tên khu hiển thị là `mResources.floor` ("tầng", `mResources.java:410`) + zoneID (`Panel.java:4836-4837`).

Luật "khu đầy" và giới hạn số người: **client không có công thức này (server quyết định)**. Client chỉ hiển thị `maxPlayer`.

**Cơ hội cho mod**
- Gửi OPEN_UI_ZONE ngầm rồi đọc `GameScr.zones`/`numPlayer` để chọn khu vắng nhất tự động.
- Gửi `requestChangeZone(id)` trực tiếp, không cần mở panel. Server vẫn kiểm tra.

### 4.5 Waypoint và chuyển map

**Field** (`Waypoint.java:4-10`): `minX`, `minY`, `maxX`, `maxY` (short, theo px); `isEnter`; `isOffline`; `popup`.

| `isEnter` | `isOffline` | Nghĩa | Hành động |
|---|---|---|---|
| false | – | cạnh map: đi vào vùng là chuyển map | popup lệnh 1: đi tới tâm (`Waypoint.java:14-25`) |
| true | false | cửa "vào" online (nhấn Vào) | lệnh 2 gọi `requestChangeMap()` (`:34-42`) |
| true | true | cửa vào map offline (nhà) | lệnh 2 gọi `getMapOffline()` (MAP_OFFLINE -33) (`:28-33`) |

**Constructor** (`Waypoint.java:53-99`). Waypoint chỉ được thêm vào `vGo` khi thoả cả hai điều kiện sau:
- không phải map 21/22/23 có `minX` trong [0,24];
- nếu là điểm offline thì phải đúng nhà theo giới tính: map 0 cho `cgender==0`, map 7 cho `cgender==1`, map 14 cho `cgender==2`.

Map trên không (`isInAirMap` = 45, 46, 48) và map 47 dùng popup kiểu khác. Ở map trên không, chỉ waypoint có `top <= 150` được thêm (`:90`).

**Tự chuyển map khi chạm:**
- `Char.isInWaypoint()` (`Char.java:1884-1905`) trả true trong các trường hợp:
  - ở map trên không với `cy >= pxh-48`;
  - ở map 47 hoặc map trên không với `cy <= minY+maxY` và x nằm trong khoảng. Map trên không còn yêu cầu `cTypePk == 0`;
  - điểm nằm trong hình chữ nhật và `!isEnter`.
- Trong `Char.update`, khi `!ischangingMap && isInWaypoint()` (`Char.java:4106-4120` và `:1658-1671`): client gửi `charMove()`, sau đó gửi `getMapOffline()` nếu là map tập luyện (39–41), ngược lại gửi `requestChangeMap()`. Tiếp theo đặt `isLockKey = ischangingMap = true` và hiện chờ. Cả hai lệnh đều **không có payload**: server tự biết waypoint theo vị trí đã gửi (`Service.java:503-507`).
- `isInEnterOnlinePoint`/`isInEnterOfflinePoint` (`Char.java:1857-1882`, `:659-680`) trả null khi `taskId == 0 && index < 6` (nhiệm vụ đầu).
- MAP_CLEAR (-22) xoá focus và khoá phím trước khi map mới đến (`Controller.java:4368-4387`).

**Cơ hội cho mod**
- Đi tới tâm waypoint (`(minX+maxX)/2`, `maxY`) rồi gọi `charMove()` + `requestChangeMap()`. Đây chính là cơ chế XMap dùng.
- Đọc `TileMap.vGo` để vẽ mũi tên chỉ hướng ra các lối. Tên đích nằm trong `popup` text.
- Nếu cần chuyển map lại, phải reset `Char.ischangingMap`. Biến này chỉ được xoá trong `loadCurrMap` (`Controller.java:697`).

### 4.6 Teleport (hiệu ứng tàu/dịch chuyển)

- cmd TELEPORT (-65) có payload `charId` int và `type` byte (`Controller.java:3178-3213`). Ý nghĩa `type`:
  - 0: bỏ qua;
  - 1: tàu theo giới tính (`planet = cgender`);
  - 3: tàu kiểu 3 (lỗ đen);
  - 2: ẩn nhân vật (`hide()`).

  Nếu là chính mình, client đặt `isStopReadMessage = true`, `lockTick = 500` (`:3188-3189`).
- `Teleport(x, y, head, dir, type, isMe, planet)` dò xuống từng 12px tối đa 100 bước để tìm T_TOP (`Teleport.java:36-58`). Với `planet > 2` client dùng ảnh `maybay4a/4b` và `hole` (`:63-75`), ngược lại dùng `maybay<planet+1>`.
- Khi vào map: `loadCurrMap` tạo Teleport hạ cánh nếu `cy <= 10` (`Controller.java:699-703`).
- SET_POS (123) đặt lại toạ độ một nhân vật kèm hiệu ứng 60/173 (`Controller2.java:989-1008`).

**Cơ hội cho mod**
- Bắt TELEPORT của char khác để biết ai vừa đến hoặc rời map (dùng `charId`).

### 4.7 TransportScr (tàu vũ trụ / tàu ngầm) và chọn map đích

- cmd TRANSPORT (-105) đến (`Controller2.java:465-471`) với `maxTime` short và `type` byte (0 = tàu vũ trụ `futherShip`, 1 = tàu ngầm `taungam`). Client mở `TransportScr` (`TransportScr.java:125-136`).
- Ở type 0, thanh tiến độ tính bằng `currSpeed = (w/2)*time/maxTime`, với `time` tăng 1 mỗi giây (`TransportScr.java:69-75`, `:107-111`). Khi `currSpeed >= w/2+30`, client gửi `Service.transportNow()` (TRANSPORT không payload) một lần (`:117-120`, `Service.java:698-710`).
- "Tăng tốc" chỉ có ở type 0 khi `checkLuong() > 0`. Hộp thoại hỏi "Bạn có đến tương lai ngay bây giờ với giá 1 ngọc không ?" (`mResources.java:438`). Đồng ý thì `isSpeed`, `currSpeed += 3`/frame (`TransportScr.java:40-49`, `:113-115`). Việc trừ ngọc do server quyết định.
- MAP_TRASPORT (-91) mở danh sách đích (`mapNames[]` và `planetNames[]`) (`Controller.java:2542-2555`). Chọn đích thì gửi `requestMapSelect(i)` = MAP_TRASPORT + byte (`Panel.java:5109-5110`, `Service.java:1096-1109`). Đây là giao thức của capsule bay.

**Cơ hội cho mod**
- Gửi `transportNow()` ngay khi nhận TRANSPORT để bỏ qua thời gian chờ. Server có thể từ chối nếu chưa đủ `maxTime` (chưa kiểm chứng).
- Sau khi dùng capsule, chọn đích bằng cách so `GameCanvas.panel.mapNames[i]` với `TileMap.mapNames[id]`.

### 4.8 Map id đặc biệt mà client so sánh

| Hàm / nơi | Map id | Hệ quả ở client |
|---|---|---|
| `isOfflineMap` (`TileMap.java:80-88`) | 21, 22, 23, 39, 40, 41 | ẩn nút chat (`GameScr.java:1046`), đổi hint (`GameCanvas.java:2452`), tắt dart (`Char.java:1429`) |
| map nhà (`Waypoint.java:61`) | 21, 22, 23 | bỏ waypoint mép trái (`minX` 0–24) |
| nhà theo giới tính (`Waypoint.java:63-65`) | 0 (cgender 0), 7 (1), 14 (2) | chỉ hiện cửa offline đúng nhà |
| `isTrainingMap` (`TileMap.java:305-307`) | 39, 40, 41 | chạm waypoint thì gửi MAP_OFFLINE thay vì MAP_CHANGE (`Char.java:4108`) |
| `isInAirMap` (`TileMap.java:189-191`) | 45, 46, 48 | rơi xuống đáy là sang map (`Char.java:1885`) |
| map 47 | 47 | luật waypoint giống map trên không (`Char.java:1894`) |
| `isDoubleMap` (`TileMap.java:59-78`) | 45, 46, 48, 51, 52, 103, 112, 113, 115, 117–121, 125, 129, 130 hoặc cờ `isMapDouble` | vẽ BgItem (`BgItem.java:80`) |
| `isVoDaiMap` (`TileMap.java:301-303`) | 51, 103, 112, 113, 129, 130 | chế độ VS (`GameScr.java:4481`) |
| map 112/113 | 112, 113 | khoá dùng skill khi `cTypePk == 0` (`GameScr.java:3981`) |
| map 129 | 129 | chỉ focus char khi `cy > 264` (`Char.java:4704`) |
| map 130 | 130 | thanh VS hai người (`GameScr.java:1286`), đếm ngược PvP (`Controller.java:1735`) |
| map 51/52 | 51, 52 | không mở menu người chơi (`Char.java:3962-3963`). NPC 51 quay mặt theo người chơi (`Npc.java:367`) |
| `isMapDoanhTrai` (`GameScr.java:5493-5495`) | 53–62 | ẩn nút bản đồ (`Panel.java:1295`) |
| `isMapFize` (`GameScr.java:4642-4644`) | `mapID >= 63` | ẩn nút bản đồ (`Panel.java:1297`) |
| `isLang` (`Char.java:6165-6176`) | 1, 10, 17, 22, 27, 32, 38, 43, 48, 72 | điều kiện `killCharId == charID` (cừu sát) chỉ được tính khi `!isLang()` (`Char.java:1710-1711`) |
| `isPhuBanMap` (`TileMap.java:55-57`) | `== infoPhuBan.idmapPaint` | thanh phó bản |
| Mabu (`Char.java:3280-3282`, `NewBoss.java:316`) | 114–120, 127, 128 | không cắt bóng theo tile |
| map 120 | 120 | thanh % Mabu `percentMabu` (`GameScr.java:821-823`) |
| map 127/128 | 127, 128 | thanh HP Mabu `mabuHpBar` (`GameScr.java:998-1002`). Map 128 vẽ đầu người bị Mabu giữ (`GameScr.java:616-622`) |
| map 135–138 | 135–138 | zone hiển thị là "tầng" (`Panel.java:4836`) |
| map 137 | 137 | rung màn hình mỗi 100 tick (`GameScr.java:4648`) |
| map 170 | 170 | map đấu đội "CT" (tên là suy luận): bảng điểm (`GameScr.java:1185`), `isPaintCt` (`Controller.java:4343`), skill nạp theo cờ (`Controller.java:3797-3823`) |
| map 172 | 172 | hiện "Chờ n/max" (`GameScr.java:1192-1194`) |
| nền đen (`GameCanvas.java:484-495`) | 115, 117, 118, 120, 137 (trừ 172) hoặc `isMapDouble` | tô đen nền |
| `hasWaterLineEffect` (`TileMap.java:90-92`) | trừ 54, 55, 56, 57, 138, 167 | đường nước |
| map 0 | 0 | giới hạn `life` (số bước update) của dart mob là 600 thay vì 60 (`MonsterDart.java:99-101`, `:110`) |
| map 50 | 50 | xử lý `changePos` (`Char.java:5899`) |
| map 92–96 | 92–96 | không vẽ lớp nền 1 (`GameCanvas.java:703`). Khớp nhóm Tương lai của XMap (suy luận) |
| map 113 | 113 | ẩn tên người khác khi `cy >= 360` (`Char.java:1022`). Đổi cách vẽ focus NPC (`Npc.java:259`) |
| map 103 | 103 | dịch nền `yb[0] -= 100` (`GameCanvas.java:1151-1153`) |
| map 122 | 122 | BgItem ảnh 11 không bị clip (`BgItem.java:69`) |
| map 45 | 45 | BgItem không lật (`Controller.java:1089`). `resetPartTemp` khi đóng panel (`Panel.java:2388`) |
| map 48 | 48 | vẽ thêm ảnh nền lớp 3 (`GameScr.java:2583`) |
| map 1 | 1 | vẽ cây cột `imgCaycot` (`GameCanvas.java:1930`) |
| rồng thần | `GameScr.mapRongThan`/`zoneRongThan` (động) | CALL_DRAGON lưu map/khu gọi rồng (`Controller.java:2791-2799`). Vào đúng map/khu thì vẽ rồng (`Controller.java:709-712`), ẩn rồng (`:2808`) |
| bản đồ thế giới | `Panel.mapIdTraidat/Namek/Saya` (`Panel.java:46-55`) | bảng id cứng của game gốc cho 3 hành tinh: Trái Đất {21,0,1,2,24,3,4,5,6,27,28,29,30,42,47,46}, Namếc {22,7,8,9,25,11,12,13,10,31,32,33,34,43}, Xayda {23,14,15,16,26,17,18,20,19,35,36,37,38,44}. Dùng để định vị trên bản đồ (`Panel.java:5804-5808`) |

**Nhóm map theo khu vực** (dữ liệu tay của mod `XMap.java:14-23`, chỉ để tham khảo id):
- Trái Đất: 21, 0–6, 27–30, 42, 47, 46, 45, 48, 50, 24
- Namếc: 22, 7–13, 31–34, 43, 25
- Xayda: 23, 14–20, 35–38, 44, 52, 26
- Tương lai: 92–94, 96–100, 102, 103
- Cold: 105–110
- Fide: 63–83 (thiếu 78)
- Ngũ Hành Sơn: 122–124
- Yardart: 131–133
- Bang hội: 153, 156–159

Chuỗi waypoint (`XMap.java:440-472`), ví dụ `{42,0,1,2,3,4,5,6}` hay Doanh trại `{53,58,59,60,61,62,55,56,54,57}`. Liên kết qua NPC dạng (map, npcId, menu) ở `XMap.java:42-82`. **Client gốc không có đồ thị liên kết map.** Đồ thị là dữ liệu tay của mod. Game gốc chỉ có danh sách id theo hành tinh cho bản đồ thế giới (`Panel.java:46-55`). Bản Java không có hàm `isMapBanDoKhoBau`. Phó bản chỉ nhận diện động qua `infoPhuBan.idmapPaint` (`TileMap.java:55-57`, giống C# `mapPhuBang`, `TileMap.cs:230`). C# còn có `isHighterMap` {21..26} và `isToOfflineMap` {0,7,14} (`TileMap.cs:181-183`, `:258-276`), nhưng bản Java không có hai hàm này. Nappa, Cold, Destron, Kho báu không có id cứng trong code gốc (đã grep `mapID ==`). Tên của chúng chỉ đến từ `mapNames` do server gửi.

**Cơ hội cho mod**
- Gom các phép so `mapID` trên vào một bảng id → tính chất, tránh lặp.
- Map 21–23 / 39–41 không có mob hay người chơi khác. Nên tắt các auto liên quan ở đó.
- Map 112/113 chặn skill ở client khi chưa PK. Có thể bỏ chặn ở client, nhưng server vẫn quyết định.

## 5. Mob, quái và boss

### 5.1 MobTemplate

`MobTemplate` (`MobTemplate.java:3-11`) có các field: `type`, `name`, `hp` (long), `rangeMove`, `speed`, `dartType`, `data` (`EffectData`). Template đến từ UPDATE_MAP theo thứ tự `type`, `name`, `hp`, `rangeMove`, `speed`, `dartType` (`Controller.java:1980-1990`), lưu vào `Mob.arrMobTemplate`. Ảnh lấy từ `/Mob/<id>`. Nếu không có ảnh, client gửi `requestModTemplate(id)` = cmd 11 + short (`Mob.java:322-331`, `Service.java:160-166`) và nhận về ở `Controller.java:4608-4630`. Client chỉ giữ tối đa khoảng 15 template có `data` (`Mob.java:333-336`).

| `type` (C#) | Giá trị | Hành vi client |
|---|---|---|
| TYPE_DUNG | 0 | đứng yên (`Mob.java:175-182`) |
| TYPE_DI | 1 | đi trong `xFirst ± rangeMove` (`Mob.java:183-200`) |
| TYPE_NHAY | 2 | như trên |
| TYPE_LET | 3 | như trên |
| TYPE_BAY | 4 | bay, `y` bám mục tiêu `/20` khi đánh (`Mob.java:105-107`) |
| TYPE_BAY_DAU | 5 | như TYPE_BAY |

**Cơ hội cho mod**
- `arrMobTemplate[id].name` và `.hp` cho biết tên và HP gốc của mọi quái mà không cần gặp.
- `rangeMove` cho biết vùng tuần tra của quái quanh `xFirst`. Dùng nó để đứng chờ quái.

### 5.2 Mob: state, trạng thái, gói tin

**Field chính** (`Mob.java:5-81`): `mobId` (chỉ số trong `GameScr.vMob`), `templateId`, `hp`/`maxHp` (long), `sys`, `status`, `x/y`, `xFirst/yFirst`, `levelBoss` (byte), `isBoss`, `isMobMe`, `isDontMove`/`isIce`/`isWind`/`isDisable`, `holdEffID`, `blindEff`, `sleepEff`, `isFreez`, `per` (% HP), `cFocus`, `dame`, `dameMp`.

**Tạo trong MAP_INFO** (`Controller.java:901-965`). Thứ tự đọc là:
`isDisable`, `isDontMove`, `isFire`, `isIce`, `isWind` (bool); `templateId` (short); `sys` (byte); `hp` (long); `level` (byte); `maxHp` (long); `x`, `y` (short); `status` (byte); `levelBoss` (byte); `isBoss` (bool).

Bản Java bỏ qua `isDisable` (luôn đặt false), `isFire` (dùng làm cờ nạp frame) và `level` (`Mob.java:392`, `:401`). Bản C# lưu các giá trị này (`Mob.cs:254-265`). `mobId` = thứ tự trong gói. Quái loại khác 0 bị lệch `x += 10 - i%20` (`Controller.java:930`).

**Trạng thái `status`:**

| Hằng (C#) | Giá trị | Client đặt ở đâu |
|---|---|---|
| MA_INHELL | 0 | ẩn (`isInvisible`, `Mob.java:657-659`). Sau khi chết bay xong thì đặt `hp = template.hp` (`Mob.java:844-846`). NPC_CHANGE cũng đặt 0 (`Controller.java:5712`) |
| MA_DEADFLY | 1 | `startDie` (`Mob.java:301-309`), bay rồi về 0 |
| MA_STANDWAIT | 2 | đứng chờ |
| MA_ATTACK | 3 | `setAttack`, `attackOtherMob` (`Mob.java:565-580`, `:527-549`) |
| MA_STANDFLY | 4 | quái bay đứng; `mobMe` mới tạo (`Controller.java:2314`) |
| MA_WALK | 5 | hồi sinh NPC_LIVE (`Controller.java:5304`) |
| MA_FALL | 6 | rơi |
| MA_INJURE | 7 | `setInjure` (`Mob.java:555-563`) với `timeStatus = 4`, đẩy lùi 10px |

**Phân loại theo template / cờ:**
- `templateId == 70` là `BigBoss`, 71 là `BachTuoc`, 72 là `BigBoss2`. `isBoss == true` thì là `NewBoss` (ưu tiên trước) (`Controller.java:938-964`).
- `isSpecial`: 58–65, 67, 68 (`Mob.java:666-668`). `isNewMod`: `>= 73` trừ 76 (`:289-291`). `isNewModStand`: 76 (`:487-489`). Các nhóm này khác nhau ở frame.
- Template 88 (đòn xa) và 89 rung màn hình khi đánh trúng mình (`Mob.java:145-153`).
- `checkIsBoss() = isBoss || levelBoss > 0` (`Mob.java:1159-1161`), dùng cho dart boss. `isBigBoss()` là `instanceof` 4 lớp boss (`Mob.java:1084-1086`).
- `levelBoss > 0` là quái "siêu". NPC_BOSS (-75) gửi `mobIdx` ubyte + `levelBoss` byte, client random `typeSuperEff` 0..3 để vẽ hiệu ứng (`Controller.java:5228-5246`, `Mob.java:803-805`).

**HP:** `updateHp_bar()` tính `per = hp*100/maxHp`. Màu thanh: dưới 30 đỏ, dưới 60 vàng (`Mob.java:1132-1146`). Client không tính sát thương. Mọi HP đều do server gửi.

**Gói tin mob** (client nhận):

| Cmd | Giá trị | Payload và xử lý |
|---|---|---|
| NPC_LIVE | -13 | `idx` ubyte, `sys` byte, `levelBoss` byte, `hp` long. Client đặt `maxHp = hp`, về `xFirst/yFirst`, `status = 5` (`Controller.java:5288-5310`) |
| NPC_DIE | -12 | `idx`, `dame` long, `crit` bool, n × item rơi (`itemMapID`, `templateId`, `xTo`, `yTo` short; `playerId` int). Client gọi `startDie` (`:5311-5351`) |
| NPC_ATTACK_ME | -11 | `idx`, `dameHp` long, [`dameMp` long]. Nếu mob đang bận thì `doInjure` ngay, ngược lại thì `setAttack(me)` (`:5352-5385`) |
| NPC_ATTACK_PLAYER | -10 | `idx`, `charId` int, `hpConLai` long, [`mp` long]. Client tính `dame = cHP - hpConLai` (`:5386-5417`) |
| MOB_HP | -9 | `idx`, `hp` long, `dame` long. Nếu dame==1 thì dừng. Nếu dame>1 thì `setInjure`. Tiếp theo `crit` bool, `effId` byte (-1 = không). Khi dame==0, client hiện "miss" và đưa mob về `xFirst` (`:5418-5464`) |
| NPC_MISS | 45 | `idx`, `hp`, rồi hiện "miss" (`:5682-5696`) |
| NPC_CHANGE | 74 | quái biến mất (`status = 0`) và rơi 1 item (`:5700-5720`) |
| MOB_MAX_HP | -84 | `idx`, `maxHp` long (`:2756-2768`) |
| NPC_IS_MOVE | 82 | `isDontMove` (`:5094-5096`) |
| NPC_IS_ICE / NPC_IS_WIND | 86 / 87 | `isIce` / `isWind` (`:5134-5143`) |
| NPC_IS_DISABLE / NPC_IS_FIRE | 81 / 85 | đọc nhưng **bỏ qua** (`:5090-5093`, `:5130-5133`) |
| HOLD | -124 | khi `b3 == 1` là mob: skill 32 giữ (`holdEffID`, `setHoldMob`), 40 mù, 41 ngủ (`Controller2.java:324-360`) |
| PLAYER_ATTACK_NPC | 54 | `charId`, `skillId`, tối đa 10 chỉ số mob. Client đặt `attMobs`/`mobFocus` cho char đó (`Controller.java:4868-4914`) |
| SUMON_ATTACK | 83 | `mobMe` của char tấn công mob (`:5097-5114`) |
| MOB_ME_UPDATE | -95 | tạo/xoá `mobMe` (quái triệu hồi của người chơi) với `status = 4`, `isMobMe = true` (`Controller.java:2292-2330`) |
| CHAGE_MOD_BODY | -112 | `setBody`/`clearBody` (đổi hình quái) (`Controller.java:2003-2011`) |

Client gửi `Service` PLAYER_ATTACK_NPC (`Service.java:1054`).

**Công thức sát thương, tỉ lệ rơi đồ, thời gian hồi sinh: client không có công thức này (server quyết định).** Client chỉ vẽ dart và hiệu ứng.

**Cơ hội cho mod**
- Lọc `GameScr.vMob` theo `status != 0 && status != 1 && hp > 0` để chọn mục tiêu sống. Dùng `levelBoss > 0` hoặc `isBoss` để né hoặc ưu tiên.
- NPC_LIVE cho biết chính xác lúc quái hồi sinh. Có thể đo chu kỳ hồi sinh theo `mobId`.
- NPC_DIE có `playerId` của item rơi, cho biết đồ của ai trước khi nhặt.
- NPC_ATTACK_PLAYER để lộ HP còn lại của người chơi khác.

### 5.3 MonsterDart (đạn quái)

Constructor `MonsterDart(x, y, isBoss, dame, dameMp, target, dartType)` lấy `info = GameScr.darts[dartType]` (`MonsterDart.java:70-85`).

Đạn tự dẫn:
- góc xoay tối đa 15°/bước;
- `va` tăng 1024 tới tối đa 8192 (`:128-144`).

Đạn nổ khi `|dx|,|dy| < 16` hoặc khi `life` vượt quá 60 (600 ở map 0) (`:99-110`). Khi nổ, client gọi `c.doInjure(dame, dameMp)`. Riêng `dameMp == -100` chỉ là hiệu ứng (`:111-125`).

Quái dùng dart khi `p3 != 0` (mục tiêu xa hơn `2w` × `2h`) (`Mob.java:120-131`, `:576-580`). Quái cũng tự bắn dart 25 vào nhân vật Trái Đất (`cgender == 0`) đang `isFlyAndCharge` với `cf == 32` (`Mob.java:699-720`). Sát thương đã do server tính trước (NPC_ATTACK_ME). Dart chỉ trì hoãn việc hiển thị.

**Cơ hội cho mod**
- HP trên màn hình bị trễ đến khi dart chạm. Muốn biết HP thật thì đọc giá trị nhận ở NPC_ATTACK_ME.

### 5.4 MobCapcha (quái capcha)

MOB_CAPCHA (-85) (`Controller.java:2732-2755`):
- `0`: ảnh PNG (`ushort` độ dài + bytes) vào `GameScr.imgCapcha`, chuỗi phím `capchaKeys`, tạo `GameScr.mobCapcha = new Mob()`, bỏ nút phải;
- `1`: `MobCapcha.isAttack`;
- `2`: `explode`. Khi đó `MobCapcha.paint` đặt `mobCapcha = null` (`MobCapcha.java:55-58`).

Khi `mobCapcha != null`, client chặn phần lớn thao tác (`GameScr.java:2823`, `:2897`, `:3092`). Người chơi bấm từng ký tự trên màn hình (`GameScr.java:2363-2392`). Mỗi ký tự gửi `Service.mobCapcha(char)` = MOB_CAPCHA + `writeChar` (`Service.java:1537-1545`). Đáp án nằm trong **ảnh**. `capchaKeys` chỉ là bàn phím ký tự. Việc kiểm tra đáp án: client không có công thức này (server quyết định).

**Cơ hội cho mod**
- Phát hiện capcha (`GameScr.gI().mobCapcha != null`) để tạm dừng auto và báo người dùng.
- Giải tự động cần OCR ảnh `imgCapcha`. Client không có đáp án.

### 5.5 Boss lớn

| Lớp | Nhận diện | Gói điều khiển | Đặc điểm client |
|---|---|---|---|
| `BigBoss` | template 70 (`Controller.java:938-940`). `sys` dùng làm `form` 0/1/2 (`BigBoss.java:297`, `:316-339`) | BIG_BOSS (101) (`Controller2.java:812-873`) | action 0–2: tấn công danh sách (char, dame); 3: bay lên tại (x,y) (`BigBoss.java:44-47`); 4: `doInjure` ngay (`:49-53`); 5: dạng 2 (`isSecondForm`); 6: nạp dạng 2 + toạ độ; 7: đòn đặc biệt; 8: hạ cánh; 9: đưa ra ngoài màn hình (-1000). Ảnh `effectdata/101` (dạng 1) và `100` (dạng 2). `getH() = 40` |
| `BigBoss2` | template 72 | BIG_BOSS_2 (102) action 0/1/2 tấn công, 6 ẩn (`Controller2.java:876-904`) | `BigBoss2.java:178-210` |
| `BachTuoc` | template 71 | BIG_BOSS_2 action 3/4 tấn công, 5 `move(x)`, 7 ẩn (`Controller2.java:906-941`) | Bạch tuộc. Chỉ đi ngang (`BachTuoc.java:320-323`) |
| `NewBoss` | `isBoss` trong MAP_INFO (`Controller.java:950-952`), mọi template | BIG_BOSS_2 action 10..29 gọi `readActionBoss`: `idx` byte; 10 `move(x,y)`; 11–20 tấn công kiểu `action-10` + byte; 21 `setStandFly(xTo,yTo)`; 23 `setInHell` (`Controller2.java:77-123`, `:943-946`) | frame lấy từ `Controller.frameNewBoss` (`NewBoss.java:90-97`). `getNewBoss(idx)` lấy theo chỉ số `vMob` (`Mob.java:661-664`) |
| `Mabu` (extends `Char`) | PLAYER_ADD có `clanID == -100` (`Controller.java:5518-5524`) | BOSS_SKILL (51): `charId`, `skillId`, `xTo`, `yTo`, n × (charId, dame) gọi `setSkill` (`Controller2.java:709-732`). MABU_HOLD (52): 1 giữ char (đặt cx, cy), 0 thả, 2 `eat(charId)`, 3 `mabuHpBar` (`:733-773`). MABU (-117): `percentMabu`, giá trị 100 bật `mabuEff`, 101 bật `Npc.mabuEff` (`:391-402`) | 4 skill frame (`Mabu.java:7-11`), ảnh `effectdata/102` |

Sát thương lên người chơi được truyền sẵn trong gói (mảng `long`). Boss chỉ hiển thị animation rồi gọi `doInjure`. HP boss cập nhật qua MOB_HP như mọi mob (boss lớn đều là `Mob`, trừ Mabu).

**Cơ hội cho mod**
- `Mob.getBigBoss()`, `getBachTuoc()`, `getBigBoss2()` cùng `instanceof NewBoss` trong `vMob` cho biết có boss trong map ngay sau MAP_INFO.
- Bắt BIG_BOSS / BIG_BOSS_2 để biết trước đòn và danh sách bị đánh (`Char[]`), từ đó né.
- Bắt MABU_HOLD để biết khi bị giữ (`setHeldByMabu`).

### 5.6 Thông báo boss xuất hiện

Client gốc **không** có chuỗi "BOSS ... vừa xuất hiện tại ..." (đã grep `mResources.java`). Văn bản do server gửi. Các kênh hiển thị:

| Cmd | Hiển thị |
|---|---|
| CHAT_VIP (93) | `Res.changeString` rồi `GameScr.chatVip(s)` (`Controller2.java:774-777`). Chữ chạy vàng ở đáy màn hình, hàng đợi `GameScr.vChatVip` (`GameScr.java:536-548`, vẽ ở `:1056-1060`, cuộn ở `:5135-5143`). Tiền tố `!` thì bắn pháo hoa (`:543-545`). Mod đã chèn `BossNotify.onServerChat` tại `GameScr.java:549`. Từ đó suy ra thông báo boss đi qua kênh này (suy luận) |
| CHAT_THEGIOI_SERVER (92) | khi tên người gửi rỗng thì `GameScr.info1.addInfo` (dòng thông tin), ngược lại `info2.addInfoWithChar` (`Controller.java:5152-5184`) |
| SERVER_MESSAGE (-25), SERVER_ALERT (94), BIG_MESSAGE (-70) | `GameScr.info1.addInfo` (`Controller.java:4324-4326`, `:5185-5187`, `:3129-3136`). `info1` là `InfoMe` (`GameScr.java:76`) |

**Cơ hội cho mod**
- Phân tích chuỗi trong `chatVip` bằng regex (tên boss, tên map) rồi tra `TileMap.mapNames` để ra id map.
- Lưu ý `chatVip` bỏ ký tự `!` đầu trước khi đưa vào hàng đợi.

## 6. NPC, menu và nhiệm vụ

Đường dẫn gốc: `src/dragonboy250/java/nro/`. Mọi số dòng tính theo file trong thư mục này.

### 6.1 NPC (`Npc`, `NpcTemplate`)

**Khái niệm.** NPC là một `Char` đặc biệt (`Npc extends Char`, Npc.java:3), dùng chung `cx/cy/statusMe/cdir/cTypePk` với nhân vật. Dữ liệu hình (đầu/thân/chân) và menu tĩnh nằm ở `NpcTemplate`.

**State client giữ.**

| Class.field | Ý nghĩa | Nguồn |
|---|---|---|
| `Npc.npcTemplates[]` (static) | Bảng template, chỉ số = `npcTemplateId` | Npc.java:4, nạp ở Controller.java:1960-1971 (`createMap`/dữ liệu NR_map) |
| `NpcTemplate.{npcTemplateId,name,headId,bodyId,legId,menu[][]}` | `menu[i][0]` là nhãn, `menu[i][1..]` là menu con | NpcTemplate.java:3-9 |
| `Npc.template` | Template của NPC | Npc.java:7, gán ở Npc.java:27 |
| `Char.cx/cy/statusMe` | Vị trí, trạng thái; `statusMe == 15` là bị ẩn (`hide()`) | Npc.java:21-25, Npc.java:397-399 |
| `Npc.isHideNpc` | Server ẩn/hiện NPC | Npc.java:11, ghi ở Controller.java:5254-5256 |
| `Npc.duahau[]`, `duaHauIndex`, `seconds` | NPC dưa hấu (template 51): ảnh theo giai đoạn và đếm ngược | Npc.java:8-14, `setStatus` Npc.java:390-395, đếm ngược 1 s ở Npc.java:320-329 |
| `Npc.idItem` | Khác 0 khi NPC giả dùng cho xác nhận nhặt item 673 | Npc.java:12, GameScr.java:450-457 |
| `GameScr.vNpc` | Danh sách NPC trong map | Controller.java:1000-1004 |
| `Char.npcFocus` | NPC đang chọn | Char.java:5212, 5243 |

**Dữ liệu đến từ đâu.**
- Lúc vào map (`loadInfoMap`): mỗi NPC gồm `status(byte)`, `x(short)`, `y(short)`, `templateId(byte)`, `avatar(short)` (Controller.java:978-984). NPC được tạo với `y + 3` (Controller.java:1003).
- Lọc theo nhiệm vụ ngay ở client:
  - Template 6 không bao giờ được thêm (Controller.java:986).
  - Template 7/8/9 bị bỏ nếu `taskId < 7` hoặc (`taskId == 7` và `index <= 1`) (Controller.java:988-990).
  - Template 16 bị bỏ nếu `taskId < 6` (Controller.java:996).
  - Template 4 là cây đậu `MagicTree` (Controller.java:997-1000).
- `NPC_ADD_REMOVE` (-73): `templateId(byte)` và `byte` (0 = ẩn, khác 0 = hiện) → `isHideNpc` (Controller.java:5247-5262).
- `NPC_CHAT` (124): `npcId(short)` và `text` → `npc.addInfo` (Controller2.java:1010-1018).

**Quy tắc phía client.**
- Tự chọn NPC (`Char.searchFocus`, Char.java:5143): hộp ±80 px theo x và ±30 px theo y quanh nhân vật. Riêng template 6 dùng ±20/±10. Trong hộp, NPC gần nhất được chọn theo khoảng cách Chebyshev `max(|dx|,|dy|)` (Char.java:5182-5243).
- Khoảng cách tối đa để nói chuyện: client có kiểm tra. Khi bấm vào NPC đang focus (GameScr.java:4271-4318):
  - Nếu `isHideNpc` thì bỏ qua (GameScr.java:4272).
  - Nếu `|dy| > 40`, client kéo `cy` của mình về `npc.cy - 40` (GameScr.java:4288-4290).
  - Nếu `|dx| < 60` (GameScr.java:4287, 4292), client gửi `Service.charMove()` rồi `Service.openMenu(templateId)` (GameScr.java:4310-4311).
  - Nếu xa hơn, nhân vật tự đi tới vị trí `npc.cx ± (20..39)` (GameScr.java:4314-4316).
  - Có chống spam `tMenuDelay = 50` frame (GameScr.java:4308, giảm dần ở GameScr.java:5116-5117).
- Ở nhiệm vụ 0, client chặn mở NPC 4 khi `index < 4` và NPC 3 khi `index < 3` (GameScr.java:4296-4305).
- Hiệu ứng "!" trên đầu NPC nhiệm vụ (`effTask`, Npc.java:336-364):
  - `efs[98]`: NPC đúng `getTaskNpcId()`.
  - `efs[57]` / `efs[62]`: NPC nhập môn (`abyte {-1,9,9,10,10,11,11}[classId]`) khi `ctaskId` là 9 hoặc 10.

**Hằng quan trọng.**

| templateId | Ghi chú trong code |
|---|---|
| 3, 4 | Bị chặn ở nhiệm vụ 0 (GameScr.java:4297-4305); 4 = cây đậu thần |
| 5 | NPC "ảo" dùng cho popup nhiệm vụ / OPEN_UI_SAY (Char.java:1745, Controller.java:4766) |
| 6 | Không thêm khi vào map; vẽ kèm số khu `TileMap.zoneID` (Npc.java:67-73) |
| 23, 42 | `ch = 45` (Npc.java:30-32) |
| 50, 51 | Mabu / dưa hấu (Npc.java:153-205) |
| 54 | Mở bằng nút trong Panel tool: `Service.openMenu(54)` (Panel.java:962, 1027) |

**Cơ hội cho mod.**
- Tự đi tới NPC rồi gửi `openMenu` / `confirmMenu` theo `templateId` mà không cần thao tác tay. Client chỉ kiểm tra `|dx| < 60`; server có thể kiểm tra riêng (suy luận).
- Hiện NPC đang bị ẩn (`isHideNpc`) hoặc NPC bị lọc theo nhiệm vụ (7/8/9/16) để debug. Server vẫn có thể từ chối khi nói chuyện.
- Đọc `GameScr.vNpc` và `NpcTemplate.menu` để biết trước menu tĩnh của từng NPC.

### 6.2 Mở menu: các cmd và luồng

**Gửi lên (Service).**

| Hàm | cmd | Payload |
|---|---|---|
| `openMenu(npcId)` | `OPEN_UI_MENU` 33 | `short npcId` (Service.java:1111) |
| `confirmMenu(npcID, select)` | `OPEN_UI_CONFIRM` 32 | `short npcId`, `byte select` (Service.java:130) |
| `menu(npcId, menuId, optionId)` | `MENU` 22 | 3 `byte` (Service.java:1186) |
| `menuId(menuId)` | `OPEN_MENU_ID` 27 | `short` (Service.java:969) |
| `textBoxId(menuId, str)` | `OPEN_TEXT_BOX_ID` | (Service.java:1755) |

**Nhận về (Controller.onMessage).**

| cmd | Xử lý |
|---|---|
| `OPEN_UI_MENU` 33 (Controller.java:4721) | Đọc liên tiếp các chuỗi tới hết message → `Command(…, 88822)`, rồi nối thêm `npcFocus.template.menu` → `Command(…, 88820)`. Không có `npcFocus` thì bỏ. |
| `OPEN_UI_CONFIRM` 32 (Controller.java:4680) | `short npcTemplateId`, `UTF` lời thoại, `byte n`, n × `UTF` lựa chọn, tuỳ chọn `short avatar`. Nếu NPC đang focus đúng template: `GameScr.createMenu` + `ChatPopup.addChatPopup(…, 100000, npc)`. Nếu không: tạo `Npc` ảo tại (-100,100) (Controller.java:4701). |
| case 38 = `OPEN_UI_SAY` (Controller.java:4749) | `short npcId`, `UTF` → popup nhiều dòng. Số 38 trùng `TRADE_LOCK_ITEM`, nên switch ghi số. |
| `OPEN_MENU_ID` 27 (Controller.java:4664) | `UTF` (bỏ qua), `byte n`, n × (`UTF`, `short id`) → `Command(…, 88819)` → gửi `Service.menuId(id)` (GameCanvas.java:258-260) |

**Lựa chọn → gửi lại.**

| Command id | Gửi gì |
|---|---|
| 11057 (GameScr.java:1760-1765) | `confirmMenu(templateId, menuSelectedItem)`. Nếu `npc.idItem != 0` thì nhánh nhặt item. |
| 88820 (GameCanvas.java:262-282) | Menu tĩnh: không có menu con → `menu(npcId, idx, 0)`; có menu con → mở cấp 2 |
| 88821 (GameCanvas.java:283-286) | `menu(npcId, idx, sub)` |
| 88822 (GameCanvas.java:288-290) | `menu(npcId, idx, 0)` |
| 888392 (GameCanvas.java:432-433) | Menu cây đậu: `menu(4, idx, 0)` |

**Menu / ChatPopup.**
- `Menu.startAt(items[, x, y])` (Menu.java:40, 139) hiện danh sách `Command`. `menuSelectedItem` là chỉ số được chọn (Menu.java:36).
- `ChatPopup.currChatPopup` (ChatPopup.java:9) là popup thoại đang mở. Nhiều chỗ chỉ vẽ dấu focus khi nó null (Npc.java:60).

**Cơ hội cho mod.**
- Ghi log mọi cặp `OPEN_UI_CONFIRM` → `confirmMenu(npc, select)` để dựng "macro menu" (chuỗi chỉ số lựa chọn), rồi phát lại bằng `Service.confirmMenu`.
- `OPEN_UI_CONFIRM` vẫn hoạt động khi không focus NPC (client tạo NPC ảo), nên macro không cần đứng đúng NPC phía client.
- Bỏ `tMenuDelay` / `InfoDlg.showWait` cho thao tác nhanh. Cần chú ý chống spam phía server (suy luận).

### 6.3 Nhiệm vụ chính (`Char.taskMaint`)

**Khái niệm.** Nhiệm vụ chính có `taskId`. Mỗi task gồm nhiều bước (`index`), và mỗi bước có bộ đếm `count/counts[index]`. Class giữ dữ liệu là `NinjaUtil` (tên lệch; tương ứng `Task` trong client C#).

**State.**
- `Char.taskMaint : NinjaUtil` có các field `taskId (short)`, `index`, `names[]`, `details[]`, `subNames[]`, `counts[]`, `count`, `contentInfo[]` (NinjaUtil.java:8-16, 157-166).
- `GameScr.tasks[]` là npcTemplateId của từng bước; `GameScr.mapTasks[]` là mapId của từng bước (Controller.java:4791-4799).
- `Char.ctaskId` được dùng cho hiệu ứng NPC nhập môn (Npc.java:338).

**Cmd.**

| cmd | Hướng | Payload / tác dụng |
|---|---|---|
| `TASK_GET` 40 (Controller.java:4782-4823) | S→C | `short taskId`, `byte index`, `UTF name`, `UTF detail`, `byte n`, n × (`UTF subName`, `byte npcId`, `short mapId`, `UTF contentInfo`), tuỳ chọn `short count` và n × `short counts`. Kết quả: `new NinjaUtil(...)`, `taskAction(true)`, `taskTick = 150`. |
| `TASK_NEXT` 41 (Controller.java:4824-4831) | S→C | `index++`, `count = 0`, `taskTick = 100` |
| `TASK_UPDATE` 43 (Controller.java:4832-4846) | S→C | `short count`, tuỳ chọn `short handPointX/Y` (mũi tay chỉ dẫn), `taskTick = 50` |
| `CLEAR_TASK` 17, sub `messageNotMap` (Controller.java:493-495) | S→C | `Char.clearTask()`: `taskMaint = null` và xoá item `type == 8` khỏi túi (Char.java:6198-6205) |

Client không có lệnh gửi nhiệm vụ riêng. Tiến độ do server đẩy về; client chỉ nói chuyện NPC qua menu.

**Quy tắc phía client (`Char.taskAction`, Char.java:1738-1811).**
- `contentInfo[index]` bắt đầu bằng `#` thì hiện popup của NPC 5. Ngược lại thì hiện `info1.addInfo` (Char.java:1741-1754).
- `taskId <= 2` thì `canFly = false` (Char.java:1758).
- `taskId == 0`: ẩn cây đậu và rada khi `index < 4`, hiện khi `index == 4` (Char.java:1770-1779).
- `taskId < 12` thì tab Panel không có Bang (`mainTabNames` thay vì `mainTabNamesWithClan`) (Char.java:1801-1805).
- `taskId > 10` thì ghi RMS `"fake"` (Char.java:1808-1809).
- Các mốc khác: `taskId > 1` mới có "Kết bạn" và "Giao dịch" trong menu người chơi (GameScr.java:500-503). `taskId >= 14` mới có "Thách đấu" và "Luyện tập" (GameScr.java:511, 519).
- Hiển thị ở Panel tab nhiệm vụ: `Panel.paintTask` (Panel.java:1291).
  - Mỗi bước hiện `(count/counts[k])` cho bước hiện tại; bỏ `/1` khi `counts[k] == 1` (Panel.java:1333-1351).
  - Dòng hướng dẫn "Tìm NPC X ở map Y" dựng từ `getTaskNpcId()` / `getTaskMapId()` (Panel.java:1477-1489, GameScr.java:2561, 1533).

### 6.4 Nhiệm vụ phụ / hằng ngày (`TaskOrder`)

- `Char.taskOrders : MyVector` (Char.java:125) chứa phần tử `TaskOrder{taskId,count,maxCount,name,description,killId}` (TaskOrder.java:3-18). Tham số `mapId` của constructor bị bỏ.
- `GET_TASK_ORDER` 96 thêm phần tử (Controller.java:5731-5745). `GET_TASK_UPDATE` 97 cập nhật `count` theo `taskId` (Controller.java:5746-5756).
- `CLEAR_TASK_ORDER` 98 chỉ nằm trong danh sách case rơi về `default` (Controller.java:2111), không có xử lý, nên danh sách không bao giờ bị xoá.
- Không có chỗ nào trong UI đọc `taskOrders` (grep chỉ thấy Char.java:125 và Controller.java). Client này không hiển thị nhiệm vụ hằng ngày.

**Cơ hội cho mod.**
- Overlay tiến độ: `taskMaint.subNames[index]`, `count/counts[index]`, NPC/map đích (`tasks[]`, `mapTasks[]`). Đây là đầu vào để tự đi tới NPC hoặc map nhiệm vụ.
- Hiện `taskOrders` (nhiệm vụ hằng ngày) mà client gốc bỏ qua.
- Dùng `TASK_UPDATE` / `TASK_NEXT` làm trigger để dừng auto đánh quái khi đủ số lượng.

### 6.5 Cây đậu thần (`MagicTree`)

**Khái niệm.** NPC template 4 được dựng thành `MagicTree extends Npc` (MagicTree.java:5). Cây hiện số hạt, đếm ngược ra hạt hoặc nâng cấp, và có popup.

**State.** `GameScr.magicTree` (GameScr.java:320). Các field (MagicTree.java:8-23):
- `id`: smallImage.
- `name`.
- `currPeas`, `maxPeas`, `remainPeas`.
- `seconds`: đếm ngược.
- `isUpdate`: đang nâng cấp.
- `peaPostionX/Y[]`.
- `isPeasEffect`.

Client không lưu `level`, `x`, `y`, `strInfo`: các byte này được đọc rồi bỏ (Controller.java:4215-4217, 4221). Client C# lưu chúng vào `magicTree.level`.

**Cmd `MAGIC_TREE` (-34).**

| Hướng | type | Nội dung |
|---|---|---|
| C→S | 2 | Xin trạng thái cây. Gửi khi vào map (Controller.java:999) và khi đếm ngược về 0 (sau 20 frame, MagicTree.java:91-107). `requestMagicTree` luôn ghi 2 (Service.java:926). |
| C→S | 1 | Bấm popup cây → xin menu (MagicTree.java:74-77, Service.java:174) |
| S→C | 0 | Dữ liệu đầy đủ (Controller.java:4209-4235): `id`, `name`, `x`, `y`, `level`, `currPeas`, `maxPeas`, `strInfo`, `seconds(int)`, `n`, n × (`byte x`, `byte y`), `bool isUpdate` |
| S→C | 1 | Danh sách chuỗi menu (thu hoạch / nâng cấp / …) → `Command 888392` → `Service.menu(4, idx, 0)` (Controller.java:4237-4249, GameCanvas.java:432-433) |
| S→C | 2 | Sau thu hoạch: `short remainPeas`, `int seconds`. Bật hiệu ứng rụng hạt cho tới khi `currPeas == remainPeas` (Controller.java:4251-4257, MagicTree.java:132-150) |

- Popup hiện `currPeas/maxPeas` và thời gian, hoặc "đang nâng cấp" + thời gian. Đủ hạt thì hiện `canHarvest` (MagicTree.java:109-126).
- HUD hiện số hạt khi focus NPC 4 (GameScr.java:1349-1350).
- `REQUEST_PEAN` (-114) qua `Service.requestPean()` (Service.java:236) là xin đậu, không phải thao tác trên cây.
- Thời gian ra hạt, giá nâng cấp và số hạt tối đa theo level: client không có công thức này (server quyết định). Client chỉ đếm ngược `seconds` mỗi 1000 ms (MagicTree.java:83-89).

**Cơ hội cho mod.**
- Auto thu hoạch: khi `currPeas == maxPeas` (hoặc `> 0`), gửi `magicTree(1)` rồi `menu(4, <chỉ số "thu hoạch">, 0)`. Chỉ số lấy từ chuỗi menu trả về ở type 1.
- Overlay đếm ngược của cây khi đang ở map khác. Giá trị lấy từ `seconds` lần cuối nhận, tự trừ thời gian đã trôi.

### 6.6 Rada / thẻ (`RadarScr`, `Info_RadaScr`)

**Khái niệm.** Bộ sưu tập thẻ (quái hoặc nhân vật). Mỗi thẻ có cấp, số mảnh (`amount/maxAmount`) và trạng thái "đang dùng" (`isUse`). Chỉ số (option) mở theo `activeCard` (cấp).

**State.**
- `RadarScr.list`: tất cả thẻ. `RadarScr.listUse`: các thẻ có `isUse == 1` (RadarScr.java:41-42, 195-204). `numCollected` (RadarScr.java:43).
- `Info_RadaScr` (Info_RadaScr.java:7-22): `id`, `no`, `idIcon`, `rank`, `type` (0 = quái, khác = nhân vật), `mobInfo/charInfo`, `name`, `info`, `level`, `isUse`, `amount`, `maxAmount`, `itemOption[]` (có `activeCard`).

**Cmd 127** (nhận ở Controller2.java:1033; gửi bằng `Service.SendRada(i, id)`, Service.java:300: `byte i` và, nếu `id != -1`, `short id`).

| Hướng | action | Nội dung |
|---|---|---|
| C→S | 0 | Xin danh sách. Gửi khi mở Rada mà `list` rỗng (Panel.java:5615-5621) |
| C→S | 1, id | Bật/tắt dùng thẻ (RadarScr.java:377-380) |
| S→C | 0 | `short n`, n × thẻ: `id`, `icon`, `rank`, `amount`, `max`, `type`, `mob template` hoặc `head/body/leg/bag`, `name`, `info`, `level`, `isUse`, `nOpt`, nOpt × (`option`, `activeCard`) (Controller2.java:1038-1114) |
| S→C | 1 | `short id`, `byte isUse` → cập nhật `listUse` (Controller2.java:1118-1126) |
| S→C | 2 | `short id`, `byte level` → đếm lại số thẻ có `level > 0` (Controller2.java:1129-1151) |
| S→C | 3 | `short id`, `byte amount`, `byte max` (Controller2.java:1152-1163) |
| S→C | 4 | `int charId`, `short idAuraEff`, `byte idEff_Set_Item` (hào quang/hiệu ứng set) (Controller2.java:1164-1178) |

**Quy tắc client.**
- Option có màu "1" (đã kích hoạt) khi `level > 0` và (`activeCard == 0` hoặc (`isUse != 0` và `level >= activeCard`)). Ngược lại là màu "2" (Info_RadaScr.java:60-69).
- Trang 5 thẻ (RadarScr.java:369-372).
- Thanh tiến độ: `amount * 100 / maxAmount` (RadarScr.java:485).
- Hiệu ứng lấp lánh khi `amount == maxAmount` (Info_RadaScr.java:116).
- Tỉ lệ rơi mảnh và điều kiện lên cấp: client không có công thức này (server quyết định).

**Cơ hội cho mod.**
- Bảng "thẻ sắp đủ mảnh" (`amount/maxAmount`) để chọn quái cần farm (`mobInfo.templateId`).
- Bật/tắt thẻ nhanh theo bộ (preset) bằng `SendRada(1, id)`.

### 6.7 Đập ngọc / vòng quay (`CrackBallScr`)

**Cmd `LUCKY_ROUND` (-127)** (Controller2.java:178 → `readLuckyRound`, Controller2.java:48-75). Gửi bằng `Service.SendCrackBall(type, soluong)` (Service.java:450): `byte type`, và `byte soluong` nếu `> 0`.

| Hướng | Nội dung |
|---|---|
| S→C type 0 | `byte n`, n × `short idImage` (ảnh các viên), `byte priceType` (0 = vàng `xu`, khác = ngọc), `int price` (mỗi viên), `short idTicket` (item vé) → `SetCrackBallScr` (CrackBallScr.java:530-610) |
| S→C type 1 | `byte n`, n × `short idImage` của phần thưởng → `DoneCrackBallScr`, `step = 3` (CrackBallScr.java:245-248) |
| C→S `(typePrice, 0)` | Mở hoặc làm mới vòng (CrackBallScr.java:266, 475) |
| C→S `(2, số viên)` | Đập: số viên = vé + viên trả tiền. Gửi sau hoạt ảnh và `timeSendCrack` (2–3 s ngẫu nhiên) (CrackBallScr.java:361, 263) |

**Công thức client.**
- `numTicket` = số lượng item `ticketItemId` trong túi (CrackBallScr.java:236-243).
- `countTicketBalls = min(số viên đã chọn, numTicket)` (CrackBallScr.java:488-502).
- `countPaidBalls = số viên chọn − vé` (CrackBallScr.java:617-630).
- `totalCost = pricePerBall * countPaidBalls` (CrackBallScr.java:272).
- Chặn chọn thêm viên khi đã dùng hết vé và `tiền < totalCost + pricePerBall`. Tiền là `xu` nếu `typePrice == 0`, ngược lại `luong + luongKhoa` (`checkLuong`, Char.java:2702) (CrackBallScr.java:504-516).
- Phần thưởng: client không có công thức (server quyết định).
- `QUAYSO` (-126) là con số may mắn khác: `startLuckyNumberRoll` / `setLuckyRoundInfo` (Controller2.java:181-194).

**Cơ hội cho mod.**
- Đập theo lô chỉ bằng vé (dừng khi `numTicket == 0`) để tránh tốn ngọc.
- Bỏ hoạt ảnh và gửi thẳng `SendCrackBall(2, n)`. Mod đã có `AutoCrackBallTask` cho việc này.

### 6.8 Nạp tiền (`NapTien`, `MoneyCharge`)

- `NapTien` chỉ là bảng hằng: `productIds` `nr_nap_25/150/350/800/2500`, tên và giá VND (NapTien.java:4-6). Không class nào tham chiếu tới nó (grep), nên đây là mã chết.
- Luồng thẻ cào: server gửi `INPUT_CARD` (16) trong `messageNotMap` → `MoneyCharge.gI().switchToMe()` (Controller.java:490-491).
  - Form có 2 `TField` (serial, mã thẻ).
  - Nút `topupCard`: kiểm tra rỗng, rồi `Service.sendCardInfo(serial, code)` = `messageNotMap(INPUT_CARD)` + 2 `UTF` (MoneyCharge.java:20-34, Service.java:1137).
- `ANDROID_IAP` (-98) type 0: hộp Yes/No với chuỗi server. Command 888397 chỉ đóng hộp (Controller.java:2246-2255, GameCanvas.java:456-459).
- `INAPP` (114) chỉ lưu `mSystem.curINAPP/maxINAPP` (Controller2.java:968-975).
- `Panel.canNapTien` được set từ `messageNotLogin` sub 2 (Controller.java:830) nhưng không nơi nào đọc.

**Cơ hội cho mod.**
- Không đáng làm tính năng. Có thể ẩn các hộp `ANDROID_IAP` gây phiền.

---

## 7. Đệ tử, clan, giao dịch, PK, võ đài

### 7.1 Đệ tử (pet)

**State.**
- `Char.myPetz()` là một `Char` riêng (`myPet`, `me = false`), không nằm trong `vCharInMap` (Char.java:6574-6580).
- `Char.myCharz().havePet` (Char.java:130).
- `Char.petStatus` (byte, Char.java:321).
- Đệ tử trong map là một `Char` có tên bắt đầu bằng `$` → `isPet = true`. Tiền tố `#` → `isMiniPet` (Char.java:1030-1038). Tên được vẽ bằng màu `blue1Small` (Char.java:1047-1048).

**Cmd.**
- `PET_INFO` (-107):
  - C→S `Service.petInfo()` không có payload (Service.java:665). Gửi từ menu tool (Panel.java:1034).
  - S→C (Controller.java:2127-2212): `byte b`; `b == 0` → `havePet = false`; `b == 1` → `havePet = true`; `b == 2` → chi tiết.
  - Chi tiết gồm: `head`, `arrItemBody` (template, quantity, 2 `UTF` bỏ qua, options), `cHP/cHPFull/cMP/cMPFull/cDamFull (long)`, `cName`, `currStrLevel`, `cPower`, `cTiemNang (long)`, `petStatus (byte)`, `cStamina/cMaxStamina (short)`, `cCriticalFull (byte)`, `cDefull (long)`, `arrPetSkill` (`short id`, hoặc `-1` + `UTF moreInfo` là skill chưa mở), `cDamReduce (byte)`, `cCritDamage (short)`.
- `PET_STATUS` (-108): C→S `Service.petStatus(byte)` (Service.java:955).
- `STATUS_PET` (31) không phải đệ tử. Đây là `petFollow` (thú theo sau, hình ảnh): `int charId`, `byte 1/0`, `short smallID`, frame… (Controller2.java:638-690).

**Enum `petStatus`** (`Panel.strStatus`, Panel.java:1897-1904; chuỗi ở mResources.java:417-425).

| Giá trị | Ý nghĩa |
|---|---|
| 0 | Đi theo (`follow`) |
| 1 | Bảo vệ (`defend`) |
| 2 | Tấn công (`attack`) |
| 3 | Về nhà (`goHome`) |
| 4 | Hợp thể (`fusion`) |
| 5 | Hợp thể vĩnh viễn: chỉ có khi `cgender == 1`, phải qua hộp xác nhận → 888351 → `petStatus(5)` (Panel.java:3552-3553, GameScr.java:1907-1908) |

- Panel tab đệ tử là `setTypePetMain` (type 21) (Panel.java:1889).
- Chọn trạng thái → `petStatus(selected)`. Client chỉ tự ghi `myPetz().petStatus` khi `selected < 4` (Panel.java:3555-3557).
- Tab 0 là đồ đệ tử, có nút tháo đồ (Panel.java:3536-3549). Đồ trong túi có lệnh "cho đệ tử" khi `havePet` (Panel.java:2488-2489).
- Sức mạnh, tiềm năng và AI đệ tử: client không có công thức (server quyết định).

**Cơ hội cho mod.**
- Gọi `petInfo()` định kỳ để theo dõi `cPower` / `cStamina` của đệ tử. Có thể tự đổi trạng thái (ví dụ tấn công khi farm, về nhà khi gặp boss) bằng `petStatus(0..3)`.
- Cảnh báo khi `cStamina` thấp.

### 7.2 Clan (bang)

**State.**
- `Char.myCharz().clan : Clan{ID,name,slogan,imgID,powerPoint,leaderName,currMember,maxMember=50,clanPoint,level,date}` (Clan.java:3-14).
- `Char.role`: vai trò của mình.
- `Panel.myMember`, `Panel.member` (xem bang khác), `Panel.clans[]` (kết quả tìm).
- `ClanMessage.vMessage`: tối đa 20 tin (ClanMessage.java:4, 43-45).

**Enum role** (`Member.getRole`, Member.java:18-26; màu tên ở ClanMessage.java:55-62).

| role | Nghĩa | Màu |
|---|---|---|
| 0 | Bang chủ (`clan_leader`) | đỏ |
| 1 | Phó bang (`clan_coleader`) | xanh lá |
| 2 | Thành viên (`member`) | xanh lá 2 |

**Enum `ClanMessage.type`** (`readClanMsg`, Controller.java:115-171).

| type | Nội dung | Payload thêm |
|---|---|---|
| 0 | Chat bang | `UTF text`, `byte color` (0 xám, khác đỏ) |
| 1 | Xin đậu | `byte recieve`, `byte maxCap`, `byte upToTop`. Có nút `give` khi tin không phải của mình và `recieve < maxCap`. Tin có `recieve == maxCap` bị xoá khỏi list (ClanMessage.java:32-34). |
| 2 | Xin gia nhập | Chỉ có option (`CANCEL`, `receive2`) khi `myCharz().role == 0` |

Header chung của mỗi tin: `byte type`, `int id`, `int playerId`, `UTF name`, `byte role`, `int time` (+1 000 000 000).

**Cmd (C→S, Service).**

| Hàm | cmd | Payload / ghi chú |
|---|---|---|
| `clanMessage(type, text, clanID)` | `CLAN_MESSAGE` -51 | type 0 + `UTF` = chat (Panel.java:1975); type 1 = xin đậu (Panel.java:3154); type 2 + `int clanID` = xin vào bang (Panel.java:5437) (Service.java:1609) |
| `clanDonate(msgId)` | `CLAN_DONATE` -54 | Cho đậu theo id tin xin đậu (Panel.java:3258, 5449) (Service.java:1266) |
| `joinClan(msgId, action)` | `CLAN_JOIN` -49 | 1 = chấp nhận, 0 = từ chối (Panel.java:3262-3264) (Service.java:412) |
| `clanRemote(memberId, role)` | `CLAN_REMOTE` -56 | 0 = nhường bang chủ, 1 = lên phó, 2 = giáng chức, -1 = đuổi (Panel.java:5450-5457) (Service.java:1521) |
| `leaveClan()` | `CLAN_LEAVE` -55 | (Service.java:911) |
| `clanInvite(action, playerID, clanID, code)` | `CLAN_INVITE` -57 | action 0 + `int playerID` = mời; 1/2 + `clanID`, `code` = đồng ý/từ chối (GameScr.java:1869-1875, 1905) (Service.java:77) |
| `getClan(action, imgId, slogan)` | `CLAN_CREATE_INFO` -46 | action 1/3 = xin danh sách biểu tượng; 2 = tạo bang (img, tên); 4 = đổi biểu tượng/slogan (TabClanIcon.java:118-122, Panel.java:1992) (Service.java:1217) |
| `searchClan(text)` | `CLAN_SEARCH` -47 | (Service.java:1202) |
| `clanMember(clanId)` | `CLAN_MEMBER` -50 | (Service.java:1684) |

Quyền ở client (Panel.java:3219-3242):
- Chỉ `role < 2` mới thấy lệnh với người khác.
- Thành viên role 2 có thể được "lên phó" (`promoteDeputy`).
- Chỉ role 0 có "nhường bang chủ" (`promoteLeader`) và "giáng chức" (`demote`) với phó.
- Đuổi (`kickMember`) khi `myRole < targetRole`.
- Mời vào bang từ menu người chơi khi `role < 2` và mục tiêu chưa có bang (GameScr.java:505-507).

**Cmd (S→C).**
- `CLAN_INFO` -53 (Controller.java:3399-3466): `int clanId`; `-1` nghĩa là rời bang (xoá `clan` và tin). Sau đó là thông tin bang, `role` của mình (Controller.java:3435), danh sách `Member`, rồi các `ClanMessage`.
- `CLAN_UPDATE` -52 (Controller.java:3468-3528): 0 = thêm thành viên; 1 = xoá theo index; 2 = sửa thành viên (nếu là mình thì cập nhật `role`).
- `CLAN_MESSAGE` -51 → `readClanMsg(msg, 0)` (Controller.java:3529-3535).
- `CLAN_MEMBER` -50, `CLAN_SEARCH` -47, `CLAN_CREATE_INFO` -46: type 1/3 là danh sách `ClanImage` (`ID`, `name`, `xu`, `luong` = giá); 4 là đổi `imgID`/`slogan` (Controller.java:3536-3630).
- `CLAN_INVITE` -57: `UTF`, `int clanID`, `int code` → popup (Controller.java:3393-3397, GameScr.java:5534-5538).
- `CLAN_DONATE/JOIN/LEAVE/REMOTE/PARTY` chỉ nằm trong danh sách case không xử lý (Controller.java:2029-2033). Kết quả về qua `CLAN_MESSAGE` / `CLAN_UPDATE` / `CLAN_INFO` (suy luận).
- Giới hạn đậu cho/nhận, `clanPoint` và cấp bang: client không có công thức (server quyết định).

**Cơ hội cho mod.**
- Auto cho đậu: quét `ClanMessage.vMessage` tìm `type == 1`, `playerId != mình`, `recieve < maxCap` → `clanDonate(id)`.
- Auto xin đậu định kỳ bằng `clanMessage(1, null, -1)`. Mod đã có `AutoPetBean` / `AutoMasterBean` gần với việc này.
- Auto duyệt đơn xin vào (`type == 2`, khi là bang chủ) bằng `joinClan(id, 1)`.

### 7.3 Giao dịch (trade)

**Cmd `GIAO_DICH` (-86)**: `Service.giaodich(action, playerID, index, num)` (Service.java:101). Nhận ở Controller.java:2645-2731.

| action | Hướng | Nội dung |
|---|---|---|
| 0 | C→S | Mời giao dịch `int playerID`. Điều kiện ở menu người chơi: `taskId > 1` (GameScr.java:500-502, 1808-1812) |
| 0 | S→C | `int playerID` → popup "muốn giao dịch" (GameScr.java:2428-2432) |
| 1 | C→S | Chấp nhận `int playerID` (GameScr.java:1815-1822) |
| 1 | S→C | `int playerID` → `panel.setTypeGiaoDich(c)` (type 13, Panel.java:7387) + `show` + `getPlayerMenu` |
| 2 | C→S | Thêm đồ: `byte indexUI`, `int quantity`. Thêm vàng: `index = -1`, `int money` (Panel.java:2049, 2074, 5298) |
| 2 | S→C | `byte indexUI` → gỡ khỏi `vMyGD` (đồ bị server từ chối) |
| 3 | C→S | Huỷ (đóng panel khi chưa `isAccept`, hoặc bỏ khoá) (Panel.java:2397, 4334, 7538) |
| 4 | C→S | Gỡ đồ `byte indexUI` (Panel.java:5309) |
| 5 | C→S | Khoá (`isLock`) (Panel.java:7534) |
| 6 | S→C | Đối phương khoá: `int money`, `byte n`, n × item → `vFriendGD`, `friendMoneyGD`, `isFriendLock = true` |
| 7 | C→S | Xác nhận cuối, cho phép khi `isLock && !isAccept && isFriendLock` (Panel.java:7544-7547, 5310-5313) |
| 7 | S→C | Hoàn tất → đóng panel |

- Các bước: mời (0) → chấp nhận (1) → thêm đồ/vàng (2/4) → khoá (5) → chờ đối phương khoá (6) → xác nhận (7).
- Kiểm tra phía client:
  - Số lượng phải trong `0 < q <= quantity` (Panel.java:2041).
  - Vàng phải `<= Char.myCharz().xu` (Panel.java:2068).
  - Đã khoá thì không sửa được đồ (Panel.java:7549-7551).
- Đồ được phép giao dịch, thuế và giới hạn vàng: client không có công thức (server quyết định).
- `TRADE_INVITE/TRADE_INVITE_ACCEPT/TRADE_ACCEPT` (36/37/39) và `cancelInviteTrade` (cmd 50) là API cũ. Trade hiện dùng `GIAO_DICH`.

**Cơ hội cho mod.**
- Hiện tổng giá trị/option đồ đối phương ở bước 6 trước khi xác nhận, để chống lừa.
- Auto nhận và xác nhận trade từ danh sách tên tin cậy (chuyển đồ giữa các acc).

### 7.4 PK và cờ

**State.**
- `Char.cTypePk` (byte).
- `Char.cFlag` (Char.java:269) và `flagImage`.
- `Char.cPk`: điểm PK.
- `testCharId` / `killCharId` (mặc định -9999, Char.java:122-123).
- `GameScr.vFlag : PKFlag{cflag,imageId}` (PKFlag.java:3-6).

**Nguồn dữ liệu.**
- `cTypePk` nhận ở `PLAYER_ADD` / `onMessage(Char,…)` (Controller.java:38), login (Controller.java:1261), và sub 35 `UPDATE_TYPE_PK` (Controller.java:1732-1777).
  - Khi `cTypePk` của mình đổi, client bỏ focus NPC/item.
  - Nếu là người khác và họ ở trạng thái 3/4 thì tự focus họ.
- `UPDATE_PK` (20, `messageNotMap`): `byte cPk` + thông báo (Controller.java:503-505).
- `CHANGE_FLAG` (-103), `Service.getFlag(action, flagType)` (Service.java:1351):
  - C→S 0 = mở danh sách cờ (Panel.java:968, 1039).
  - C→S 1 + `flagType` = đổi cờ (Panel.java:5581).
  - C→S 2 + `cflag` = xin ảnh cờ (GameScr.java:2437-2483).
  - S→C 0 = danh sách item cờ → `setTypeFlag` (Controller2.java:474-503).
  - S→C 1 = `int charId`, `byte cflag` (Controller2.java:506-519).
  - S→C 2 = `byte cflag`, `short imageId` → `vFlag` và cập nhật `flagImage` (Controller2.java:521-544).
- Cừu sát:
  - `ADD_CUU_SAT` 62: người khác cừu sát mình, gán `c.killCharId = myId` và tự focus (Controller.java:5010-5020).
  - `ME_CUU_SAT` 63: `killCharId` của mình (Controller.java:5022-5029).
  - `CLEAR_CUU_SAT` 64 (Controller.java:5030-5038).

**Ai đánh được ai** (`Char.isMeCanAttackOtherPlayer`, Char.java:1698-1718). Có hai điều kiện tiên quyết:
- Skill đang chọn không phải type 2 (buff). Type 4 chỉ dùng được khi mục tiêu `statusMe` là 14 hoặc 5.
- Mục tiêu không ở `statusMe` 14 hoặc 5.

Thoả tiên quyết thì được đánh nếu có một trong các điều kiện sau:
- Cả hai `cTypePk == 3`, cả hai `== 1`, hoặc cả hai `== 4`.
- Một bên có `cTypePk == 5`.
- `testCharId` của mình là mục tiêu (thách đấu).
- Cừu sát hai chiều (`killCharId`), và không ở làng (`isLang`: map 1, 27, 72, 10, 17, 22, 32, 38, 43, 48, Char.java:6165-6176).
- Về cờ:
  - Mình cờ 8 và họ có cờ.
  - Họ cờ 8 và mình có cờ.
  - Hai cờ khác nhau và đều khác 0.

`isMeCanAttackMob` (GameScr.java:2400-2416):
- `cTypePk == 5` thì đánh được mọi quái.
- Đang ở trạng thái 3/4 (`isAttacPlayerStatus`, Char.java:6185-6186) thì chỉ đánh được quái là mobMe.

| cTypePk | Suy ra từ code |
|---|---|
| 0 | Bình thường |
| 1 | Đánh nhau với người cũng là 1 |
| 3 | Thách đấu / PvP (tên đỏ, `isAttacPlayerStatus`) (Char.java:1028, 1049-1050) |
| 4 | Luyện tập (tên vàng, `isAttacPlayerStatus`) |
| 5 | Đồ sát: đánh và bị đánh bởi tất cả, tên đỏ |

Tên cho 1/3/4/5 là suy luận theo nhãn menu (`playerMenuOptions[0]` = "Thách đấu" gửi type 3, `[1]` = "Luyện tập" gửi type 4) (GameScr.java:511-520, mResources.java:533).

| cFlag | Ý nghĩa ở client |
|---|---|
| 0 / -1 | Không cờ (không vẽ) (Char.java:633, 640) |
| 8 | Cờ "đánh tất cả người có cờ" (Char.java:1712-1713) |
| khác | Đánh được người mang cờ khác. Màu tên theo ảnh: `flagImage == 2325` xanh, `2323` đỏ (Char.java:1058-1061) |

**Cơ hội cho mod.**
- Overlay cảnh báo người chơi có thể đánh mình. Dùng chính `isMeCanAttackOtherPlayer` theo chiều ngược, hoặc các trường hợp cờ 8, `cTypePk == 5`, `killCharId == myId`.
- Auto đổi cờ (`getFlag(1, x)`). Mod đã có `AutoFlag`.
- Tự bỏ focus quái khi `cTypePk` chuyển 3/4 để tránh đánh hụt.

### 7.5 Thách đấu, luyện tập, võ đài

- `PLAYER_VS_PLAYER` (-59), `Service.player_vs_player(action, type, playerId)` (Service.java:1552):
  - action 0 = mời (GameScr.java:1707-1714).
  - action 1 = đồng ý; `playerId = -1` nếu không tìm thấy người (GameScr.java:1694-1724).
  - action 2 type 4 = huỷ luyện tập (GameScr.java:1726-1728).
  - type 3 = thách đấu, type 4 = luyện tập.
  - S→C: `byte type`, `int charId`, `int` (bỏ qua), `UTF` → `showPvpInvite` (Controller.java:3386-3392, GameScr.java:1520-1531).
- `THACHDAU` (-118) qua `Service.sendThachDau(int id)` (Service.java:1669).
- Map võ đài: `TileMap.isVoDaiMap()` gồm map **51, 103, 112, 113, 129, 130** (TileMap.java:301-303).
  - `GameScr.isVS()` = map võ đài và (`cTypePk != 0` hoặc map 130 có đủ 2 đấu thủ `cTypePk != 0`) (GameScr.java:4480-4482).
  - Đếm ngược `secondVS = 180` giây (GameScr.java:1274-1277, vẽ ở 1364-1371). Bắt đầu khi vào map 130 hoặc khi `cTypePk` của mình đổi trong `isVS` (Controller.java:1735-1742).
  - Map 130 vẽ thanh HP hai đấu thủ (GameScr.java:1286-1290).
  - Map 51 có NPC quay mặt theo người chơi và đổi frame (Npc.java:367-381). Map 51 và 113 không vẽ tên NPC (Npc.java:252, 259).
- Lịch đại hội, đối thủ và thắng thua: client không có (server quyết định).

**Cơ hội cho mod.**
- Overlay `secondVS` và HP đối thủ trên mọi map võ đài, không chỉ map 130.
- Auto chấp nhận lời mời luyện tập từ người cùng bang (`showPvpInvite` type 4 → 2005).

### 7.6 Capcha quái (`MobCapcha`, chống bot)

- `MOB_CAPCHA` (-85) S→C (Controller.java:2732-2755):
  - type 0: `ushort len` + PNG → `GameScr.imgCapcha`, `UTF capchaKeys` (bàn phím ký tự cho phép), `keyInput = "-----"`, tạo `mobCapcha`, xoá nút phải.
  - type 1: `MobCapcha.isAttack = true`.
  - type 2: `explode = true` → `mobCapcha = null` và trả lại `cmdFocus` (MobCapcha.java:54-60).
- C→S `Service.mobCapcha(char)`: `writeChar`, mỗi phím một message (Service.java:1537).
  - Gửi khi chạm phím ảo (GameScr.java:2360-2392) hoặc gõ phím (GameScr.java:3702-3723).
  - `keyInput` chỉ là ô hiển thị cuộn 5 ký tự. Client không tự so đáp án; server chấm.
- Khi `mobCapcha != null`, client chặn đánh quái/người và tự chọn mục tiêu (GameScr.java:4108-4111, 4327-4330, 3321). Đây là cơ chế treo bot cho tới khi giải xong.

**Cơ hội cho mod.**
- Phát hiện capcha (`GameScr.gI().mobCapcha != null`) để tạm dừng mọi auto và báo người dùng (âm thanh/notify), thay vì để auto kẹt.
- Giải tự động cần OCR ảnh `imgCapcha` trên tập `capchaKeys`. Việc này nặng và có rủi ro bị khoá (suy luận). Không khuyến nghị.

## 8. Tiền tệ

### 8.1 Field và ý nghĩa

| Field (Char.java) | Kiểu | Tiền | Bằng chứng |
|---|---|---|---|
| `xu` (:361), `xuStr` (:393) | `long` | **Vàng** | Nhặt type 9 (TYPE_GOLD) cộng `xu` (Controller.java:4411-4415); menu "… vàng" so `xu < buyCoin` (Panel.java:1721, 3323) |
| `luong` (:252), `luongStr` (:237) | `int` | **Ngọc xanh** | Nhặt type 10 (TYPE_DIAMOND) (Controller.java:4416-4420); "… ngọc" so với `buyGold` (Panel.java:1733, 3334) |
| `luongKhoa` (:339), `luongKhoaStr` (:366) | `int` | **Hồng ngọc / ngọc khoá (ruby)** | Nhặt type 34. C# gọi `TYPE_DIAMOND_LOCK` (Item.cs:51), và ItemTemplateType.cs:154-156 mô tả "Ruby… cannot be given… locked gem" (Controller.java:4421-4425); icon `/mainImage/luongkhoa.png` (Panel.java:10) |
| `pendingGold` (:186) | `int` | Vàng chờ cộng | `ME_UP_COIN_LOCK` cộng vào; `ME_CHANGE_COIN` trừ ra và cộng vào `xu` |

Không có field "ruby" hay "hồng ngọc" riêng. Hồng ngọc chính là `luongKhoa` (suy luận mạnh từ 3 bằng chứng trên và chuỗi `mResources.hongNgoc = "hồng ngọc"`, mResources.java:595).

Tên shop dễ gây nhầm: `buyCoin` là giá **vàng**, `buyGold` là giá **ngọc**. Tên ảnh cũng lệch:
- `imgTienHoa` = `myTexture2dimgMoney.png` → vàng.
- `imgTicket` = `myTexture2dimgDiamond.png` → ngọc.
- `imgLuong` = `luongkhoa.png` → hồng ngọc.
- Định nghĩa ở Panel.java:7-10; dùng ở Panel.java:6368-6379.

### 8.2 Lệnh cập nhật

| Lệnh | Payload / hiệu ứng | File:line |
|---|---|---|
| `SUB_COMMAND(-30)` sub 0 (login) | `long xu, int luongKhoa, int luong` (thứ tự này) | Controller.java:1280-1285 |
| `SUB_COMMAND(-30)` sub 4 (const `REGISTER_IMAGE`, C# "me load info") | `long xu, int luong, long cHP, long cMP, int luongKhoa`. Thứ tự **khác** login; chuỗi vàng dùng `formatNumber`, không phải `formatNumber2` | Controller.java:1509-1517 |
| `ITEM_BUY(6)` | `long xu, int luong, int luongKhoa`, rồi đóng dialog | Controller.java:4593-4600 |
| `ITEMMAP_MYPICK(-20)` | Cộng dần theo type 9/10/34 (mục 3.7) | Controller.java:4409-4426 |
| `ME_UP_COIN_LOCK(-2)` | `int n`: `pendingGold += n`, chữ bay "+n" | Controller.java:5626-5630 |
| `ME_CHANGE_COIN(-1)` | `int n`: `xu += n`, `pendingGold -= n`, chữ bay | Controller.java:5632-5639 |
| `ME_UP_COIN_BAG(95)` | `int n`: `xu += n`, chữ bay | Controller.java:5724-5729 |

Định dạng số:
- `xuStr` = `Res.formatNumber2` (hầu hết nơi): ≥1e9 thì `"<tỷ>,<1 chữ số>" + billion`, ≥1e6 thì `"<tr>,<1 chữ số>" + million` (Res.java:610-636).
- `luongStr`/`luongKhoaStr` = `mSystem.numberTostring` dạng rút gọn `b`/`m` (mSystem.java:132+).

### 8.3 Hiển thị

- Đáy mọi Panel (trừ giao dịch tab 2): vàng ở x+24, ngọc ở x+85, hồng ngọc ở x+140 (Panel.java:6362-6380).
- `CrackBallScr` hiện cùng 3 chuỗi (CrackBallScr.java:176-179).
- Shop: vàng màu vàng, ngọc màu xanh lá; đỏ khi không đủ (Panel.java:1691-1765).
- Thưởng thành tích ghi "N hồng ngọc" (Panel.java:7080-7084).
- Giao dịch: nhập vàng, chặn nếu `k > xu` (`notEnoughMoneyRetry`), rồi gửi `giaodich(2, -1, -1, k)` (Panel.java:2060-2075).
- Clan: `ClanImage.xu/luong` là giá biểu tượng bang (Controller.java:3609-3616).

### 8.4 Nạp tiền

- `NapTien` (NapTien.java:4-6): 5 gói IAP cứng `nr_nap_25 … nr_nap_2500`, giá VND 22.000 … 1.099.000. Chỉ `Panel.paintNapTien` (Panel.type 26) dùng, mà type 26 không bao giờ được gán, nên đây là UI chết (suy luận).
- `Panel.canNapTien` đọc từ `NOT_LOGIN` sub 2 (Controller.java:830) nhưng không có chỗ nào đọc lại (Panel.java:59).
- Tab Tài khoản, mục 4 (Panel.java:7838-7859):
  - Ngôn ngữ Indonesia (`language == 2`) mở `http://dragonball.indonaga.com/coda/?username=…`.
  - Còn lại: `taskId ≤ 10` thì báo `finishQuestToTopup` ("…nhiệm vụ tìm ngọc 6 sao…"), ngược lại mở `MoneyCharge`.
- `MoneyCharge` là màn nhập thẻ cào `tfSerial` + `tfCode`. Gửi `Service.sendCardInfo` qua `NOT_MAP(-28)` sub `INPUT_CARD(16)` + `UTF serial, UTF pin` (MoneyCharge.java:14-31; Service.java:1137-1143). Server cũng có thể mở màn này bằng `NOT_MAP` sub 16 (Controller.java:490-491). Có link web cứng theo ngôn ngữ (MoneyCharge.java:124-132).
- `ANDROID_IAP(-98)` action 0 hiện YES/NO (`888397`), YES chỉ đóng dialog (Controller.java:2246-2255; GameCanvas.java:456-459).
- `INAPP(114)` cập nhật `mSystem.curINAPP/maxINAPP` (giới hạn nạp/ngày, `notiINAPP`) (Controller2.java:968-975).

Client **không có** công thức quy đổi tiền: server quyết định.

**Cơ hội cho mod**
- Overlay thu nhập/giờ: hook `ME_CHANGE_COIN`, `ME_UP_COIN_BAG`, các nhánh -20 và `ITEM_BUY` (tổng tuyệt đối).
- Cảnh báo hoặc chặn mua khi `xu < buyCoin` / `luong < buyGold` trước khi gửi `buyItem` (client hiện không chặn).
- Đổi tên ngoài UI: hiện rõ "Vàng / Ngọc / Hồng ngọc" vì tên field và ảnh dễ nhầm.
- Gỡ phần nạp tiền chết (`NapTien`, `canNapTien`, type 26) nếu muốn làm gọn.

## 9. Vòng lặp game, mạng và giới hạn tốc độ

Đường dẫn gốc: `src/dragonboy250/java/nro/`. Số dòng lấy theo source hiện tại (commit `04dd61c`).

### 9.1 Khởi động và các thread

- `TaiptMidlet.startApp()` (TaiptMidlet.java:26-39): tạo `GameCanvas`, chạy `new Thread(gamecanvas)` (thread game), gán `Controller.gI()` làm handler cho cả `Session_ME.gI()` và `gI2()`, đặt `gI2().isMainSession = false`, màn đầu là `new SplashScr()`.
- Danh sách thread:
  - **Thread game**: chạy `TCanvas.run()` (TCanvas.java:15-40).
  - **Thread vẽ**: là thread sự kiện của LCDUI, do `repaint()`/`serviceRepaints()` gọi tới `paint`.
  - **Thread input**: cũng là thread sự kiện LCDUI, gọi `keyPressed`/`pointerPressed`.
  - **Mỗi session có 3 thread**: `NetworkInit` (kết nối), `Sender` (gửi), `MessageCollector` (đọc) (NetworkInit.java:20-23).
  - **Thread timeout kết nối**: `ConnectTimeoutTask` (NetworkInit.java:10).

### 9.2 Vòng lặp chính (TCanvas / GameCanvas)

| Bước | Vị trí |
|---|---|
| Ngủ 100 ms rồi bật `bRun = true` | TCanvas.java:17-21 |
| Mỗi vòng: `update()`, rồi `repaint()` + `serviceRepaints()` (paint đồng bộ) | TCanvas.java:24-27 |
| Ngủ `TaiptMod.gameSpeedDelay - thời gian frame`, tối thiểu 2 ms | TCanvas.java:31-36 |
| Mặc định `gameSpeedDelay = 40L`, tức ~25 FPS (suy luận) | TaiptMod.java:10 |

**Điểm hook mod:** nhịp frame do mod điều khiển qua `TaiptMod.gameSpeedDelay` (TCanvas.java:31). `BlackScreenCanvas` đổi giá trị này thành 100 (BlackScreenCanvas.java:37).

**`GameCanvas.update()`** (GameCanvas.java:2236-2699), làm theo thứ tự:
1. Timeout load map: nếu `loadMapStep == 1` thì gọi `mSystem.onConnectionFail(true)` (2237-2244). Nếu `loadMapStep == 2`, mỗi 2 tick gửi `requestIcon` cho một ảnh trong hàng đợi `SmallImage.vt_images_watingDowload` (2246-2264).
2. `updateCounter` reset mỗi 1 s (2266-2271). `timeNow = currentTimeMillis()` được cập nhật mỗi 5 tick (2279-2281).
3. Cờ hiệu ứng nhịp: `isEff1` mỗi 780 ms, `isEff2` mỗi 7800 ms (2295-2307).
4. `++gameTick`: khi vượt 10000 thì về 0. Nếu đang ở `loginScr` và không bấm phím quá 20 s thì `TaiptMidlet.exit()` (2313-2319).
5. Ưu tiên input/update theo chuỗi `if/else` (2322-2371): `ChatPopup.serverChatPopUp`, rồi `currChatPopup`, rồi `currentDialog.update()`, rồi `menu`, rồi `panel`/`panel2`.
6. `currentScreen.update()` chạy khi `!isLoading` (2373-2375). `currentScreen.updateKey()` chạy khi không mở panel và không có serverChatPopUp (2377-2379).
7. Hint hướng dẫn nhiệm vụ cho `taskId` 0..3 và 9 (2381-2665). Sau đó `InfoDlg.update()` (2671).
8. Nếu cờ `isResetToLoginScr` bật thì gọi `resetToLoginScr()` (2672-2675). Cuối cùng cập nhật `GameScr.info1/info2` (2688-2696).

**`GameCanvas.paint(Graphics)`** (1997-2231):
- Đếm FPS: `frameCount` được chốt vào `fps` mỗi 1000 ms (1999-2004).
- Thứ tự vẽ: `currentScreen.paint`, rồi `panel`/`panel2`, rồi `InfoDlg`, rồi `currentDialog` hoặc `menu`, rồi `info1/info2`, rồi ChatPopup (2008-2048). `currentDialog` được vẽ lần nữa ở 2173-2175.
- Góc trái trên luôn hiển thị FPS: màu đỏ khi <20, vàng khi <40, xanh khi còn lại (2223-2230).

**State chính trong GameCanvas:**

| Field | Vai trò | Dòng |
|---|---|---|
| `currentScreen` | màn hình hiện tại | 116 |
| `currentDialog` | dialog đang mở | 77 |
| `gameTick` | đếm frame | 60 |
| `timeNow` | thời gian hiện tại (thô, cập nhật mỗi 5 tick) | 9 |
| `fps` | FPS đo được | 57 |
| `keyPressed` / `keyHold` / `keyReleased` | mảng phím `boolean[15]` | 12-14 |
| `px`, `py`, `isPointerDown/Click/JustRelease/Move/Select` | trạng thái con trỏ | 64, 73, 80, 84, 85, 93 |

`mScreen.switchToMe()` chỉ gán `GameCanvas.currentScreen = this` (mScreen.java:121-124). `mSystem.currentTimeMillis()` là `System.currentTimeMillis()` (mSystem.java:128-130).

### 9.3 Phím và con trỏ

- `keyPressed(int)` (GameCanvas.java:738-954):
  - Ghi `lastTimePress` (739).
  - **Điểm hook mod:** `ChatCommandMenu.keyPress` được gọi trước và có thể nuốt phím (740).
  - Nếu có `currentDialog` thì phím đi vào dialog. Nếu không thì vào `currentScreen.keyPress` và đặt `keyHold[i] = keyPressed[i] = true` (751-951).
- Bảng ánh xạ chỉ số phím:

  | Chỉ số | Mã phím | Ý nghĩa | Dòng |
  |---|---|---|---|
  | 2 | -1/-38 | lên | 772 |
  | 8 | -2/-39 | xuống | 763 |
  | 4 | -3 | trái | 807 |
  | 6 | -4 | phải | 799 |
  | 5 | -5/10 | fire | 791 |
  | 12 | -6/-21 | soft trái | 782 |
  | 13 | -7/-22 | soft phải | 777 |
  | 10 | `*` | | 815 |
  | 11 | `#` | | 811 |
  | 0..9 | phím số | chỉ nhận trong GameScr/CrackBallScr khi `isMoveNumberPad` bật và không mở ChatTextField | 818-951 |

- `keyReleased` hạ `keyHold` (1335-1350).
- `keyPressed[]` được xoá bởi `clearKeyPressed()` (1946-1952), gọi ở cuối `GameScr.updateKey()` (GameScr.java:3729).
- Pointer: `TCanvas.pointerPressed/Dragged/Released` chia toạ độ cho `zoomLevel` (TCanvas.java:9-13, 60-64, 78-82).
  - `onPress` (GameCanvas.java:1847-1861).
  - `onDrag` coi là kéo khi lệch ≥10 px (956-971).
  - `onRelease` đặt `isPointerClick` và `isPointerJustRelease` (1974-1986).

### 9.4 GameScr.update / paint

**`GameScr.update()`** (GameScr.java:4646-5156), theo thứ tự:
1. **Điểm hook mod:** `TaiptMod.getInstance().update()` là dòng đầu tiên (4647).
2. Autoplay gốc: chạy khi `isAutoPlay && gameTick % 20 == 0`. Hàm tự xin đậu, tự dùng HP/MP khi ≤20%, chọn mob, rồi chọn skill có `coolDown` lớn nhất mà đủ mana và gọi `doDoubleClickToObj` (4652-4788).
3. Vòng quay may mắn (4791-4843). Sau đó `SmallImage.update()` (4845).
4. Báo nhịp di chuyển: khi `tickMove == 100` thì gửi `checkMMove(số giây cho 100 lần gửi move)` (4856-4864). `tickMove` tăng trong `Service.charMove` (Service.java:775).
5. `lockTick` đếm lùi. Khi về 0 thì đặt `Controller.isStopReadMessage = false` (4866-4868).
6. Camera, khi `!isPaintOther`:
   - Nội suy `cmx/cmy` về `cmtoX/cmtoY`: mỗi frame tiến 1/4 khoảng cách, dùng fixed-point /16 (4871-4879).
   - Kẹp trong `[24, cmxLim]` × `[0, cmyLim]` (4880-4894).
   - Tính vùng tile cần vẽ (4897-4926).
7. Thứ tự update đối tượng:
   - `ChatTextField` (4932).
   - `vCharInMap[*].update()` (4934-4936), rồi `Teleport` (4938-4940), rồi `Char.myCharz().update()` (4942).
   - `popUpYesNo` (4947), rồi `EffecMn.update()` (4951).
   - `vMob` (4953-4955), rồi `vNpc` (4957-4959).
   - Thanh skill (4961-4972), dust (4973), fly text (4975-4995), `PopUp.updateAll` (4997).
   - `vItemMap` (5041-5043), rồi `Effect2` (5045-5068), rồi `BackgroudEffect` (5070), rồi `info1/info2` (5071-5072).
   - Thanh HP/MP trễ `dHP/dMP` (5082-5114), `tMenuDelay--` (5116-5118), `ItemTime` (5126-5132), chat VIP chạy chữ (5134-5146).
   - `EffectManager.updateAllEffects()` (5155).
8. Camera bám nhân vật:
   - `Char.update()` gán `cmtoX = cx - gW2 (+ gW6*cdir)` và `cmtoY = cy - gH23 - 1` khi `cmtoChar` bật (Char.java:4084-4090).
   - `loadCamera` tính `gW2 = gW>>1`, `gH23 = 2gH/3`, `gW6 = gW/6`, `cmxLim`, `cmyLim` (GameScr.java:1559-1579).

**`GameScr.paint()`** (552-~1000), vẽ theo lớp:
- Nền và bầu trời (592-594), rồi dịch camera `translate(-cmx, -cmy)` (598-601).
- Tilemap (611-612), rồi NPC (653), rồi bóng nhân vật (667-671), rồi mob (675), rồi người chơi khác (691), rồi nhân vật mình (695-700).
- `ItemMap` (722), rồi các lớp effect (753-810), rồi `PopUp` (820), rồi fly text (882).
- Thanh info (978).
- **Điểm hook mod:** `ModInfoOverlay.paintModInfo` (979).
- Các hook ẩn/giảm đồ hoạ trong paint: `HideObjects`/`ReduceGraphics` (674, 721, 773-813).

**`GameScr.updateKey()`** (2751-3734):
- Không chạy khi `Controller.isStopReadMessage`, đang teleport hoặc đang dùng skill đặc biệt (2752).
- **Điểm hook mod:** `TaiptMenu.gI().update()` (2753), phím tắt mod (3110-3193).

### 9.5 Tự focus mục tiêu (`Char.searchFocus`)

Hàm được gọi trong `Char.update()` của nhân vật mình (Char.java:4259), định nghĩa ở 5143.

- **Điểm hook mod:** bỏ qua toàn bộ hàm khi `KeepTarget.target != null` hoặc `AutoSwitchTarget.enabled` (5144).
- Khi đang có skill, `arr` hoặc `dart`, hàm đặt `timeFocusToMob = 200` frame rồi chờ đếm lùi (5145-5148).
- Chỉ quét ở tick lẻ (`gameTick % 2 != 0`) và khi `charFocus` không phải người có thể tấn công (5154).
- `isManualFocus`: giữ focus nếu đối tượng còn trong khung camera (±10 px). Nếu ra khỏi khung thì huỷ manual (5165-5180).
- Vùng quét theo loại mục tiêu:

  | Mục tiêu | Vùng quét | Dòng |
  |---|---|---|
  | NPC | `cx±80`, `cy±30`; NPC template 6 dùng `±20`/`±10` | 5182-5214 |
  | Item | `|dx| ≤ 48`, `|dy| ≤ 48`; khi auto mà túi đầy thì bỏ qua item khác type 9 | 5250-5260 |
  | Mob | `cx ± (getdxSkill()+10)`; trục dọc từ `cy - getdySkill() - b0 - 20` đến `min(cy + getdySkill() + 20, cy + 30)` | 5295-5300 |

  `b0 = 40` với `classId` 0, 1, 3, 5 (5156-5158).

### 9.6 Mạng: kết nối, đọc, gửi

**Kết nối** — `Session_ME.connect(host, port)` (Session_ME.java:33-46):
- Chỉ chạy khi chưa connected/connecting. Có chống gọi liên tiếp: `lastTimeConn = now + 50 ms` (35-36).
- Gọi `cleanNetwork()`, rồi chạy thread `NetworkInit`.
- `NetworkInit.run()` (NetworkInit.java:8-39):
  - Khởi động `ConnectTimeoutTask` với timeout **20000 ms**. Hết hạn mà vẫn `connecting` thì gọi `onConnectionFail` (ConnectTimeoutTask.java:8-22).
  - Mở `socket://host:port` (mSocket.java:40), khởi động `Sender` và `MessageCollector`.
  - Gửi ngay `GET_SESSION_ID (-27)` qua `doSendMessage` trực tiếp, không qua hàng đợi (25), rồi gọi `onConnectOK`.
- Server trả `-27`, `MessageCollector.getKey` xử lý (MessageCollector.java:113-134):
  - Đọc key XOR. Mỗi byte key được XOR dồn với byte trước (121-124).
  - Đặt `getKeyComplete = true`.
  - Đọc `IP2`, `PORT2`, `isConnect2`. Nếu có thì gọi `GameCanvas.connect2()` mở session phụ `gI2()` (127-133; GameCanvas.java:1808-1813).

**Mã hoá XOR** — `writeKey`/`readKey` dùng con trỏ vòng `curW`/`curR` trên mảng `key` (Session_ME.java:64-74, 136-147). Áp dụng cho:
- byte `cmd`;
- 2 byte độ dài;
- toàn bộ payload (93-117).

**Đọc** — `MessageCollector.run()` (MessageCollector.java:7-107), chạy vòng `while (session.isConnected())`:
- Đọc cmd. Độ dài thường là 2 byte.
- Riêng các cmd `-32, -66, 11, -67, -74, -87, 66, 12` dùng độ dài **3 byte**, cho gói lớn như ảnh/data (17, 50-53).
- `-27` được xử lý trong `getKey`. Mọi cmd khác gọi **`session.messageHandler.onMessage(msg)` trực tiếp trên thread đọc** (82-86). **Không có hàng đợi.**
- Khác với C#: `Session_ME.cs:427-445` có `recieveMsg` và `Session_ME.update()` xử lý trên main thread (`Main.cs:132`).

**Xử lý** — `Controller.onMessage(Message)` (Controller.java:1993):
- Bắt đầu bằng `mSystem.waitWhileStopRead()`: **chặn thread đọc**, ngủ 1000 ms mỗi vòng, khi `Controller.isStopReadMessage == true` (mSystem.java:62-70).
- Sau đó `Controller2.readMessage(msg)` xử lý trước (Controller.java:1998; Controller2.java:131).
- Tiếp theo là hai `switch (msg.command)`: 2002 và 5227. Đây là switch bị decompiler tách làm đôi. Nhiều cmd ở 2003-2126 chỉ là nhãn rơi xuống `default: break`, rồi được xử lý ở switch thứ hai (suy luận theo cấu trúc).
- Ví dụ `isStopReadMessage`: `TELEPORT (-65)` của chính mình đặt `isStopReadMessage = true`, `lockTick = 500` (hoặc 50) (Controller.java:3187-3197). Thread game mở khoá qua `lockTick` (GameScr.java:4866-4868). `resetToLoginScr` cũng mở khoá (GameCanvas.java:1233).

**Gửi** — `Session_ME.sendMessage` chỉ `sender.addMessage` vào `Vector` (Session_ME.java:130-134). Gửi là **bất đồng bộ**:
- Thread `Sender` lặp mỗi **10 ms**, đẩy hết hàng đợi khi `getKeyComplete` (Sender.java:22-41).
- `doSendMessage` là `synchronized` và `flush` từng gói (Session_ME.java:88-128).
- Mọi lần gửi/nhận đều `System.out.println` (Session_ME.java:89, 133; Controller.java:1997).

**`Service`:**
- Singleton `Service.gI()`, field `session = Session_ME.gI()` (Service.java:13-15).
- Một số hàm tạm đổi `this.session = Session_ME.gI2()` rồi trả lại (ví dụ 203-211, 1436-1442). Field này dùng chung, không có khoá.
- Wrapper sub-command:
  - `messageNotLogin(sub)`: `new Message(-29)` + byte sub (392-396).
  - `messageNotMap(sub)`: `-28` + byte sub (726-730).
  - Gửi sub-command ingame dùng `new Message(Cmd.SUB_COMMAND)`, ví dụ `upPotential` (813).

### 9.7 Bảng cmd chính (Cmd.java)

| Nhóm | Hằng = giá trị (Cmd.java:dòng) | Hướng / hàm |
|---|---|---|
| Phiên | `GET_SESSION_ID = -27` (146) | trao đổi key, NetworkInit.java:25 |
| Wrapper | `NOT_LOGIN = -29` (144), `NOT_MAP = -28` (145), `SUB_COMMAND = -30` (143) | Controller.java:4305-4313 phân tới `messageNotLogin` (823), `messageNotMap` (270), `messageSubCommand` (1241) |
| Login (sub của -29) | `LOGIN = 0` (5), `REGISTER = 1` (6), `CLIENT_INFO = 2` (7) | `Service.login` (38), `setClientType` (601), `requestRegister` (1590) |
| Login phụ | `LOGIN2 = -101` (88), `LOGINFAIL = -102` (87), `LOGIN_DE = 122` (262) đếm ngược login lại, `AUTO_SERVER = 48` (209) | Controller2.java:982-988, 702-708 |
| Dữ liệu (sub của -28) | `UPDATE_VERSION = 4`, `UPDATE_MAP = 6`, `UPDATE_SKILL = 7`, `UPDATE_ITEM = 8`, `REQUEST_MAPTEMPLATE = 10`, `CLIENT_OK = 13` (15-20, 38) | Service 199, 1485, 1569, 146, 1386 |
| Map | `MAP_INFO = -24` (149), `MAP_CHANGE = -23` (150), `MAP_CLEAR = -22` (151), `FINISH_LOADMAP = -39` (134), `MAP_OFFLINE = -33` (140), `ZONE_CHANGE = 21` (182), `TELEPORT = -65` (123) | `requestChangeMap` (Service 503), `requestChangeZone` (1126), `getMapOffline` (1322) |
| Di chuyển | `PLAYER_MOVE = -7` (166), `CHECK_MOVE = -78` (110), `PLAYER_ADD = -5`, `PLAYER_REMOVE = -6` (167-168) | `charMove` (746), `checkMMove` (1311); nhận move người khác: Controller.java:5474-5493 |
| Tấn công / skill | `PLAYER_ATTACK_NPC = 54` (215), `PLAYER_ATTACK_PLAYER = -60` (24), `PLAYER_ATTACK_N_P = -4` (169), `PLAYER_ATTACK_P_N = 67` (225), `SKILL_SELECT = 34` (195), `SKILL_NOT_FOCUS = -45` (128), `UPDATE_COOLDOWN = -94` (95) | `sendPlayerAttack` (1025), `selectSkill` (798) |
| Mob / chết | `MOB_HP = -9`, `NPC_DIE = -12`, `NPC_LIVE = -13`, `ME_DIE = -17`, `ME_LIVE = -16`, `ME_BACK = -15` (156-164) | `wakeUpFromDead` (833), `returnTownFromDead` (1819) |
| Item | `USE_ITEM = -43` (130), `ITEMMAP_MYPICK = -20` (153), `ITEMMAP_PLAYERPICK = -19` (154), `ITEM_BUY = 6`, `ITEM_SALE = 7` (173-174), `GET_ITEM = -40` (133), `COMBINNE = -81` (107), `REQUEST_PEAN = -114` (270) | `useItem` (875), `pickItem` (712), `buyItem` (377), `saleItem` (220) |
| Chat | `CHAT_MAP = 44` (205), `CHAT_PLAYER = -72` (116), `CHAT_THEGIOI_CLIENT = -71` (117), `SERVER_MESSAGE = -25` (148), `DIALOG_MESSAGE = -26` (147) | `chat` (632), `chatPlayer` (1506), `chatGlobal` (983) |
| NPC / menu | `MENU = 22` (183), `OPEN_UI_CONFIRM = 32` (193), `OPEN_UI_MENU = 33` (194), `OPEN_MENU_ID = 27` (188) | `menu` (1186), `confirmMenu` (130), `openMenu` (1111) |
| Đo trễ | `CHECK_CONTROLLER = -120` (278), `CHECK_MAP = -121` (279) | Service 544, 941; Controller2.java:380-387 |

Ghi chú: tên hằng trong `messageSubCommand` có thể sai ngữ cảnh vì nhiều hằng trùng giá trị (MODDING.md). Ví dụ `case Cmd.LOGIN` (Controller.java:1246) thực chất là sub 0. Sub này đọc `charID`, `ctaskId`, `cgender`, `head`, `cName`, `cPower`, ... (1254-1262), tức là gói "load toàn bộ nhân vật" (suy luận; C# đặt tên `ME_LOAD_ALL = 0`, Cmd.java:56).

### 9.8 Gửi vị trí (`Service.charMove`)

- **Điều kiện gửi** (Service.java:746-781): có lệch `cx-cxSend` hoặc `cy-cySend`, và tất cả các điều sau:
  - `!Char.ischangingMap`;
  - `!Controller.isStopReadMessage`;
  - `!isTeleport`;
  - `cy > 0`;
  - `!telePortSkill`.
- **Payload:** byte (1 nếu tile tại chỗ là 0, tức đang trên không (suy luận)), short `cx`, và short `cy` **chỉ khi y đổi** (763-772).
- Sau khi gửi thì gán `cxSend/cySend` và `tickMove++`.
- **Không có bộ hẹn giờ.** Lệnh gửi phát sinh theo sự kiện trong các hàm trạng thái của `Char`:

  | Trường hợp | Ngưỡng / sự kiện | Vị trí |
  |---|---|---|
  | Bay | lệch `|dx| > 96` hoặc `|dy| > 24`; khi dừng hẳn (`cvx == 0 && cvy == 0`) | Char.java:2862-2863; 2844-2847 |
  | Chạy | khi dừng chạy (`cvx` về 0); khi rời mặt đất | Char.java:3006-3007; 3017-3018 |
  | Rơi | lệch y > 0 hoặc x ≠ 0 | Char.java:3126-3127, 3231-3237 |
  | `update()` tổng | khi `statusMe != 4` và `|dx|+|dy| ≥ 70` trong lúc đi lên/ngang | Char.java:4123-4127 |
  | Kết thúc MovePoint | khi tới đích (±16 px) | Char.java:4135-4149 |
  | `startFly` | ngưỡng 96/24 | Char.java:6274-6277 |
  | Vào waypoint | `charMove()`, rồi `requestChangeMap()` hoặc `getMapOffline()`; sau đó `ischangingMap = isLockKey = true` | Char.java:1658-1670, 4106-4120; Waypoint.java:35-41 |
  | Sau load map | đặt `cxSend/cySend` theo vị trí server | Controller.java:852-856 |

- **Chống tốc độ phía server (suy luận):** sau mỗi 100 lần gửi move, client báo số giây đã trôi qua bằng `CHECK_MOVE` (GameScr.java:4856-4864).

### 9.9 Giới hạn tốc độ / chờ phía client (game gốc)

| Cơ chế | Giá trị | Vị trí |
|---|---|---|
| Hồi chiêu skill | `now - skill.lastTimeUseThisSkill < coolDown` thì chặn và vẽ `paintCanNotUseSkill` | Char.java:1436-1441, 1936; GameScr.java:2102 |
| Server đồng bộ cooldown | `lastTimeUseThisSkill = now - (coolDown - còn lại)` | Controller.java:2517 |
| Nhặt đồ | chỉ gửi khi `|dx| ≤ 40` và `|dy| < 40` so với `itemFocus`; item 673 hỏi xác nhận; **không có delay thời gian** | GameScr.java:432-458 |
| Mở menu NPC | `tMenuDelay = 50` frame | GameScr.java:4295-4310, 5116-5118 |
| Double-click đối tượng | `doubleClickCooldown = 10` frame | GameScr.java:5612-5613, 5028-5030 |
| Tự focus mob sau khi đánh | 200 frame | Char.java:5146 |
| Chat | **không có cooldown phía client**; `onChatFromMe` gửi thẳng `Service.chat` | GameScr.java:1199-1224; Service.java:632-647 |
| Đổi map | không giới hạn thời gian; khoá bằng cờ `Char.ischangingMap` | Char.java:1658-1668 |
| Autoplay gốc | chạy mỗi 20 tick; xin đậu mỗi 150 tick | GameScr.java:4652, 4684 |
| Gọi connect | khoảng cách tối thiểu 50 ms | Session_ME.java:35-36 |
| Đếm ngược login server ép (`LOGIN_DE`) | `timeLogin` giây, giảm mỗi 1000 ms rồi gọi `doLogin()` | LoginScr.java:110-119; Controller2.java:982-986 |

**Điểm hook mod:** `Service.chat` gọi `TaiptMod.getInstance().handleChatCommand(text)` trước khi gửi (Service.java:633). `onChatFromMe` gọi `ModSettingInput.handleInput` (GameScr.java:1201).

### 9.10 Ping, mất kết nối và tự kết nối lại

- **Ping gốc:**
  - Gõ chat `pingABCD` sẽ gửi `CHECK_CONTROLLER` và `CHECK_MAP`, đồng thời bật/tắt `isShowDebugInfo` (GameScr.java:1207-1211).
  - Server phản hồi thì client tính RTT `Service.logController` / `logMap` và **gửi lại ngay**, tạo vòng ping-pong liên tục (Controller2.java:380-387).
  - Kết quả hiển thị ở Res.java:126-127.
  - `Res.updateCheckLog()` có điều kiện `cur - now > 5000` nên không bao giờ đúng (Res.java:571-580). Đây là lỗi của bản gốc (suy luận).
- **`LagChecker` là class mod, không có trong C#.** Nó được gọi từ `AutoThread` (AutoThread.java:62-63). Class này kiểm tra `cTiemNang` mỗi 60 s; nếu không đổi thì gọi `AutoReconnect.resetToLogin()` (LagChecker.java:9-23).
- **Mất kết nối:**
  - `MessageCollector` thoát vòng. Nếu còn `connected` thì gọi `onDisconnected` (khi đã kết nối >500 ms) hoặc `onConnectionFail` (MessageCollector.java:94-105).
  - `Controller.onDisconnected` (Controller.java:1227-1239) gọi tới `mSystem.onDisconnected` (mSystem.java:88-108). Hàm này xoá hàng đợi gửi của cả 2 session, hiện dialog `maychutathoacmatsong + " [2]"`, rồi `resetToLoginScrz()`. Lệnh reset chạy ở frame sau trên thread game (GameCanvas.java:1284-1286, 2672-2675).
  - `resetToLoginScr()` (GameCanvas.java:1217-1276) xoá nhân vật/map/panel, đóng cả 2 session, đặt `ServerListScreen.isAutoConect = true`, rồi chuyển sang `serverScreen` (hoặc `serverScr` nếu `ipSelect == -1`).
- **Tự kết nối lại (gốc):** `ServerListScreen.update()` thử `connectSelectedServer()` mỗi **5000 ms** khi `isAutoConect && loadScreen` và chưa kết nối (ServerListScreen.java:135-147).
- **`waitToLogin`:**
  - Bật khi load map lỗi (Controller.java:1215-1217) hoặc khi gặp `AUTO_SERVER` (Controller2.java:702-707).
  - Tick 50 thì gọi `selectServer()`. Tick 100 thì gọi `doLogin()` + `finishUpdate()` (ServerListScreen.java:104-118).
- **Điểm hook mod:**
  - `AutoReconnect.isAutoReconnect` trong `ServerListScreen.update` (100-102).
  - `XMap.reloadCurrentMap()` khi load map lỗi (Controller.java:1219).
  - `PetHelper.nudgeCharMove()` cuối `loadInfoMap` (Controller.java:1224).

### 9.11 Thứ tự màn hình

1. `SplashScr` (TaiptMidlet.java:35):
   - Tick 30: `ServerListScreen.loadIP()`, rồi `connectSelectedServer()`, rồi `GameCanvas.connect()` (SplashScr.java:58-75, 20-29; ServerListScreen.java:354-360).
   - Từ tick 150 trở đi: chuyển sang `serverScreen` (SplashScr.java:77-88).
2. `onConnectOK`: phiên chính đặt `flagServer = 2` và gọi `setClientType()` (Controller.java:224-231). Gói `CLIENT_INFO` chứa `clientType`, `zoomLevel`, `w`, `h`, cờ qwerty/touch (Service.java:601-614). Phiên phụ gửi gói tương tự qua `gI2()`, kèm `platform|2.5.0` (Controller.java:234-262).
3. `ServerListScreen`/`ServerScr`: chọn server, rồi `LoginScr`.
   - Nếu có nhân vật lưu sẵn cho server đó thì vào `SelectCharScr.initSelectChar` (Controller.java:808-811).
   - Nếu không thì gọi `loginSelectedServer` (797-799, 814).
4. `LoginScr.doLogin()`: `GameCanvas.connect()` nếu cần, rồi `Service.login(acc, pass, "2.5.0", type)`, lưu `rmsSvSelect`, rồi `startWaitDlg` (LoginScr.java:338-344).
5. Server trả về một trong hai:
   - cmd `2`: tạo nhân vật, `CreateCharScr.gI().switchToMe()` (Controller.java:4582-4591);
   - sub 0 + `MAP_INFO (-24)`: `loadInfoMap` (846), rồi `loadCurrMap` (649), rồi `GameScr.gI().switchToMe()` (698).
6. `readCharList` (cmd 0) gọi `((ChooseCharScr)null).switchToMe()` (Controller.java:1947). Lệnh này sẽ ném NullPointerException, nên nhánh này chết (artifact decompile, suy luận).

### Cơ hội cho mod

- **Rủi ro thread (quan trọng nhất):**
  - `Controller.onMessage` chạy trên thread `MessageCollector`, song song với `GameScr.update` trên thread game và `AutoThread` ~100 ms của mod.
  - Các `Vector` (`vCharInMap`, `vMob`, `vItemMap`) bị sửa và duyệt cùng lúc mà không có khoá. Hệ quả có thể là `ArrayIndexOutOfBounds` hoặc focus vào đối tượng đã bị xoá.
  - `Service.session` bị đổi qua lại giữa `gI()` và `gI2()` mà không khoá (Service.java:203-211).
  - Logic auto nên chạy trên thread game, trong hook `TaiptMod.update()` ở GameScr.java:4647, hoặc chép snapshot trước khi duyệt.
  - Tránh gọi `isStopReadMessage = true` từ mod: cờ này làm thread đọc ngủ 1 s mỗi vòng.
- **Dữ liệu có mà UI không hiển thị:**
  - RTT `Service.logController` / `logMap`. Cần kích hoạt vòng ping-pong, vì `updateCheckLog` bị lỗi.
  - `Session_ME.strRecvByteCount` / `sendByteCount`. Lưu ý `recvByteCount` cộng dồn sai, đếm dư (MessageCollector.java:35, 61).
  - `GameCanvas.fps`, `updateCounter`, `Session_ME.sendMessageCount`.
  - `tickMove` / thời gian 100 lần move.
- **Hook / tự động hoá:**
  - `Service.charMove()` không giới hạn tần suất, nhưng server nhận `CHECK_MOVE` sau mỗi 100 gói. Teleport/di chuyển nhanh nên giữ bước nhảy ≤96 px ngang / 24 px dọc như client gốc để giống hành vi thật (suy luận).
  - Chat và nhặt đồ không có cooldown phía client. Giới hạn (nếu có) nằm ở server.
- **Mở rộng chỗ chặn sẵn có:**
  - `Controller2.readMessage` được gọi trước switch chính (Controller.java:1998). Đây là chỗ chèn handler hoặc log gói nhận.
  - `Session_ME.doSendMessage` (synchronized) là chỗ log/đo gói gửi.
  - `TCanvas.run` là chỗ điều chỉnh nhịp frame.
