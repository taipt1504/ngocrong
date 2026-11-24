# MOD DP 250: đánh quái và luyện tập (Tàn sát, gán chiêu, mục tiêu, di chuyển)

Phạm vi: `AutoTrain` (`gr`, kèm lớp con `gr.Goback`, `gr.gq`), `AutoSkill` (`gn`), `SkillButtonMenu` (`hv`), `AutoFocus`
(`et`), `AutoMove` (`fz`), `PickStats` (`hb`), và các chỗ `GameScr` (`df`), `Char` (`be`), `Mob` (`jl`), `Skill`,
`Service` (`lj`), `Controller` (`br`) gọi vào chúng. Mã nguồn: `docs/source/moddp250-re/decompiled/*.c` (pseudocode
Ghidra). Tên hàm ghi theo dạng `File.c` `lớp$$hàm @ địa chỉ`.

Nhãn bằng chứng (như `00-tong-quan.md`): **Quan sát** = đọc thấy trong mã; **Suy luận** = rút ra từ chuỗi, cấu trúc,
nơi gọi hoặc từ client J2ME cùng game (`src/dragonboy252/java/nro`); **Chưa rõ** = chưa kiểm được. Tên trường bị làm rối,
nên mọi nghĩa của trường ở bảng mục 1 là suy luận trừ khi ghi khác.

Tóm tắt nhanh:
- Tàn sát của DP là một vòng 100 ms do bộ hẹn giờ riêng của mod gọi. Không có TDLT thì nó tự "bay" theo đường BFS trên
  lưới ô trống, mỗi nhịp nhảy tối đa 3 ô (72 px) và gửi một `charMove`. Có TDLT thì nó dịch chuyển thẳng tới quái mỗi
  nhịp. Ra đòn đi qua đường bắn gốc (`setSkillPaint`).
- "Tự Động Đánh" của `AutoSkill` thì khác: tự dựng gói `54`/`-60` (đúng byte như gói gốc) và gửi thẳng qua socket,
  không qua `Service`, không hoạt ảnh, nhịp 1,2 × hồi chiêu (sàn 415 ms), tầm 5/3 × `dx`, cả khi không có TDLT.
- "Đóng Băng" trên từng skill làm client coi skill đó tốn 0 KI và hồi chiêu 50 ms, ngay trong đường bắn gốc
  (`Char.setSkillPaint`). Đây là bỏ qua hồi chiêu phía client, không phải khoá skill như `skilllock` của mình.
- Thứ đáng lấy nhất: một nửa của "Tối Ưu Tọa Độ Người Và Boss": đặt thẳng người chơi khác và boss vào toạ độ server
  gửi thay vì cho đi dần (`Char.moveTo`). Nửa còn lại (bỏ hoạt ảnh khi server kéo mình về) thì không lấy. Ngoài ra có bộ
  lọc loại đối tượng khi chọn mục tiêu (`AutoFocus`), lưu và khôi phục thanh skill theo tài khoản, và thống kê nhặt/giờ.

## 1. Bảng trường và hằng số dùng trong tài liệu

Nghĩa của trường là **Suy luận** (từ cách dùng và từ client J2ME), trừ dòng ghi Quan sát.

| Lớp | Offset | Kiểu | Nghĩa | Căn cứ |
|---|---|---|---|---|
| `gr` (AutoTrain) | 0x8 / 0xC / 0x10 | `is` (bật/tắt) | "Tàn Sát" (mặc định tắt) / "Bỏ Qua Siêu Quái" (mặc định **bật**) / "Đóng Băng Quái" (tắt) | Quan sát: `gr$$.ctor`, nhãn trong `gr$$bbo` case 1 |
| `gr` | 0x14 / 0x18 | `mx` (ô nhập) | ô "Đánh Quái HP Trên:" / "Đánh Quái HP Dưới:" | Quan sát: `gr$$.ctor`, `gr$$bbo` |
| `gr` | 0x1C | `gr.Goback` | cụm Go back | Quan sát: `gr$$.ctor` |
| `gr` | 0x20 | `List<gr.gq>` | đường đi đã tính tới quái (mỗi `gq` là chỉ số ô) | Quan sát: `gr$$cpi` |
| `gr` | 0x24 | bool | đã khởi tạo danh sách skill mặc định | Quan sát: `gr$$cph` |
| `gr` | 0x28 | int | bộ đếm nhịp đứng đè lên quái | Quan sát: `gr$$cpi` |
| `gr` | 0x30 / 0x38 | long | HP trần (mặc định 10 000 000 001) / HP sàn (mặc định 0) | Quan sát: `gr$$.ctor` ghi 0x540BE401 + 2·2³² |
| `gr` | 0x40 / 0x48 / 0x50 | long | lúc bật Tàn sát / hai chỉ số nhân vật lúc bật (Char+0x240, Char+0xD0; Suy luận: sức mạnh và tiềm năng, cho số "/h") | `gr$$bbo` case 2 |
| `gr` | 0x58 | long | mốc thời gian nhịp di chuyển | `gr$$cpi` |
| `gr` | 0x60 | `Dictionary<int, List<gq>>` | đồ thị ô trống của map (ô → ô kề) | Quan sát: `gr$$cpq`, `gr$$cpr` |
| `gr` static | 0x4 / 0x8 | string / `HashSet<int>` | `"auto-play"` (tên bộ hẹn giờ) / bộ skill Tàn sát mặc định {0,2,4,6,8,12,13,17,19} | Quan sát: `gr$$.cctor` |
| `gr.Goback` | 0x8 | long | bộ đếm nhịp | `gr$$cpi` |
| `gr.Goback` | 0x10 | `is` | "Trạng Thái" (bật Go back) | Quan sát: `gr$$cpp` |
| `gr.Goback` | 0x14 / 0x18 / 0x20 / 0x24 | int | map / khu / x / y (x, y mặc định −1) | Quan sát: `gr.Goback$$.ctor`, nhãn `mapID`, `zoneID`, `x`, `y` |
| `gr.Goback` | 0x28 / 0x30 | long / int | "Về Nhà Khi MP Dưới" (mặc định 10) / "Về Nhà Khi %MP Dưới" (mặc định 5) | Quan sát: `gr.Goback$$.ctor` |
| `gr.Goback` | 0x34 / 0x38 | `is` | "Về Nhà Khi Hết KI" / "Sử Dụng Tọa Độ" (cả hai mặc định tắt) | Quan sát |
| `gr.Goback` | 0x3C / 0x40 | bool / long | đang trên đường về nhà / lúc bắt đầu về | `gr$$cpi` |
| `gn` (AutoSkill) | 0x8 / 0xC / 0x14 | `is` | "Tự Động Đánh" / "Đánh Khi Đệ Cần" / "Buff Vào Bản Thân Khi Dùng Chiêu Trị Thương" (đều tắt) | Quan sát: `gn$$.ctor`, `gn$$bbo` case 1 |
| `gn` | 0x10 / 0x18 | bool / long | đệ vừa gọi / lúc gửi đòn gần nhất | `Char__be.c` `be$$te`, `gn$$com` |
| `gn` static | 0x4..0x10 | string | `"use-skill"`, `"pet-request"`, `"auto-skill"`, `"auto_screen-skill"` | Quan sát: `gn$$.cctor` |
| `mb` (SkillTemplate) | 0x8 / 0x18 / 0x1C | sbyte / int / int | id / manaUseType / type | Suy luận (J2ME `SkillTemplate`) |
| `mb` | 0x30 / 0x34 / 0x38 | `is` (mod thêm) | "Tự Động Dùng" / bật cho Tàn sát / "Đóng Băng" | Quan sát: `hv$$.ctor` (0x30, 0x38), `gr$$bbo` case 3 (0x34) |
| `Skill` | 0x8 / 0x20 / 0x28 / 0x30 / 0x34 / 0x3C / 0x44 | | template / coolDown / lastTimeUseThisSkill / dx / dy / manaUse / paintCanNotUseSkill | Suy luận: trùng thứ tự trường J2ME `Skill` |
| `Skill` | `egn()` / `ego()` | long | KI tiêu / hồi chiêu hiệu dụng | Quan sát: `Skill.c` |
| `jl` (Mob) | 0x40 / 0x48 / 0x70 / 0x80 / 0x84 / 0xA0 | | hp / maxHp / status (0, 1 = chết) / x / y / mobId | Suy luận (client gốc: `status != 0 && != 1`, `hp > 0`) |
| `jl` | 0xB8 / 0xDC / 0xDE / 0xDF | | templateId / levelBoss / isBoss / isMobMe | Suy luận; `jl$$dck` = `isBoss || levelBoss > 0` (Quan sát) |
| `jn` (MobTemplate) | 0xC / 0xE | sbyte | rangeMove / type | Suy luận |
| `jn` | 0x24 / 0x28 | `is` / `Dictionary<map, Dictionary<mobId, is>>` (mod thêm) | chọn quái theo tên / theo vị trí từng map | Quan sát: `gr$$cpo`, `gk$$cnj` |
| `be` (Char) | 0xE0 / 0xE4 / 0xFC / 0x100 / 0x108 | int | cx / cy / statusMe / cdir / cgender | Suy luận |
| `be` | 0x148 / 0x150 / 0x170 | long | cMP / cHP / cMPFull | Suy luận |
| `be` | 0x264 / 0x270 / 0x2B8 / 0x2C8 / 0x2CC / 0x3DC | | vSkill / myskill / mobFocus / charFocus / itemFocus / npcFocus | Suy luận (kiểu `kc`, `Skill`, `jl`, `be`, `ec`, `jr`) |
| `be` | 0x542 / 0x546 / 0x54D | sbyte / bool / bool | đang biến khỉ / meDead / đang có khiên | Suy luận từ cách lọc skill 13, 19 |
| `df` (GameScr) static | 0xC4 / 0x20C / 0x235 | | vMob / thanh skill trên màn hình (`onScreenSkill`: `GameScr.bpn` gửi đúng mảng này bằng `-113` như `GameScr.sendOnScreenSkill` của J2ME) / **canAutoPlay** | 0x235: Quan sát `bs.c` cmd `-116` (= `Cmd.AUTOPLAY` của client J2ME, `Controller2.java:441`) |
| `TileMap` static | 0x0 / 0x1C / 0x38 / 0x58 / 0x60 | | tmw / mảng ô / kích thước ô / mapID / zoneID | Suy luận |

Hằng số float trong lời gọi bộ hẹn giờ: `0x42c80000` = 100, `0x43fa0000` = 500, `0x447a0000` = 1000, `0x453b8000` =
3000; `if$$crl` chia số này cho một hằng rồi so với `Time.unscaledTime`, nên đơn vị là ms (**Suy luận**: không đọc được
giá trị hằng chia, chỉ thấy phép chia ở `if.c` `if$$crl @ 101b3c60`).

## 2. Hạ tầng chung: bộ hẹn giờ, vòng Update, khởi tạo

- **Bộ hẹn giờ `if`** (**Quan sát**: `if.c` `if$$.cctor @ 101b3a60`, `if$$crl`, `if$$crm`): một coroutine chờ
  `WaitForSecondsRealtime(0.1)` (`0x3dcccccd`), giữ `Dictionary<string, task>`. `crl(tên, ms, Action)` đăng ký hoặc
  thay task, `crm(tên)` gỡ, `cro(tên)` hỏi đang chạy. Mọi auto trong phạm vi này chạy trên đó:

  | Tên task | Nhịp | Hàm | Bật ở |
  |---|---|---|---|
  | `auto-play` | 100 ms | `gr$$cpv` → `gr$$cpi` (Tàn sát + Go back) | `gr$$bbo` case 2 |
  | `use-skill` | 100 ms | `gn$$cop` → `gn$$coh` (Tự Động Dùng) | `gn$$bbo` case 2 |
  | `pet-request` | 1000 ms | `gn$$coq` → `gn$$con` (Đánh Khi Đệ Cần) | `gn$$bbo` case 3 |
  | `auto-move` | 500 ms | `fz$$cjl` (Chạy Qua Lại) | `fz$$bbo` case 2 |
  | `auto-jump` | 500 ms | `fz$$cjm` (Nhảy Qua Lại) | `fz$$bbo` case 3 |
  | `anti-disconnect` | 1000 ms | `fz$$cjn` (Chống Mất Kết Nối) | `fz$$bbo` case 4 |
  | `ping` | 3000 ms | `gd$$ckq` (đo ping) | `gd$$cko` |

  Vì nhịp coroutine là 0,1 s, task 100 ms chạy khoảng mỗi 100 ms, không theo frame game. Ai khởi động coroutine thì
  **Chưa rõ** (`if$$crq` không có nơi gọi trong `xref.json`).
- **Vòng mỗi frame** (**Quan sát**: `AutoMenu__gk.c` `gk$$Update @ 103bca00`, được `GameScr` gọi từ `df$$bcc`):
  gọi `AutoSkill.Update` (cập nhật cờ hồi chiêu, chạy Tự Động Đánh), và khi Tàn sát **tắt** mà Auto Nhặt bật thì tự gọi
  `AutoPick.ckh` + `cki` (khi Tàn sát bật thì nhặt đồ nằm trong vòng Tàn sát, mục 3.2 bước 4).
- **Khởi tạo sau khi vào game** (**Quan sát**: `gk$$cmg`, được `Controller` gọi từ `br$$bdw`): `AutoSkill.coe` (nạp thanh
  skill đã lưu, mục 6.6), `AutoTrain.cph` (bật cờ Tàn sát cho các skill mặc định, mục 3.3).
- **Đo ping** (**Quan sát**: `gd.c` `gd$$ckq`, `ls$$efh` gọi `gd$$ckp`): mỗi 3 s gửi `Service.dzf(charID của mình)` =
  gói `-79` (`Cmd.PLAYER_MENU` của client J2ME), lấy nửa thời gian khứ hồi làm ping (`gd+0x10`). Tàn sát dùng số này
  (mục 3.2 bước 9). Đây là gói định kỳ client gốc không gửi. `gd$$cko` (hàm bật task `ping`) không có nơi gọi trong
  `xref.json` (**Chưa rõ**: có thể chỉ chạy khi bật một tuỳ chọn hiển thị ping; khi không chạy thì `gd+0x10` = 0 và cổng
  "ping > 1000 ms" không bao giờ chặn).
- **Phím tắt** (**Quan sát**: `gk$$cmc @ 103bfff0`): phím `'` bật/tắt "Tự Động Dùng" của skill đang cầm rồi gọi lại
  `gn$$bbo(2)`; phím `,` làm việc đó cho Khiên năng lượng (19); phím `.` mở menu Tàn sát (gọi hàm ảo khe 4 = `ccv`,
  **Suy luận** về khe); phím `d` (100) bật/tắt "Đóng Băng" skill đang cầm, báo "Đã Bỏ Đóng Băng".
- **Lệnh chat** (**Quan sát**: `gk$$cnj @ 103c38b0`): `ts` bật Tàn sát; `tsa` bật mọi loại quái và mọi vị trí ở map
  hiện tại rồi bật Tàn sát; `tsi<id>` chỉ bật loại quái `id` (tắt loại khác), báo "Không tìm thấy quái có ID" nếu không
  có; `gb` bật Go back và chụp vị trí hiện tại; `tgb` tắt Go back (**Suy luận**: nhánh `else` cuối của `gb`/`tgb`);
  `tts` (**Chưa rõ**, có lẽ tắt Tàn sát).

## 3. Tàn sát (`AutoTrain`, `gr`)

### 3.1 Người chơi thấy gì

Menu "Chức Năng" → "Cài Đặt Kỹ Năng Tàn Sát", "Auto Captcha", "Goback" (**Quan sát**: `gr$$ccv @ 1018e370`). Bảng "Auto
Train" (**Quan sát**: `gr$$bbo` case 1):
- "Tàn Sát" (bật/tắt), "Bỏ Qua Siêu Quái" (mặc định bật), "Đóng Băng Quái" (mục 5);
- "Đánh Quái HP Trên:", "Đánh Quái HP Dưới:" (ô số);
- "Chọn Quái Theo Tên:" (`hk`, tích từng loại quái trong map) và "Chọn Quái Theo Vị Trí:" (`hj`, tích từng con theo
  "(id - x - y)", sắp theo `OrderBy`) (**Quan sát**: chuỗi `hk$$cqa`, `hj$$cqa`, `hj$$.ctor`).

"Cài Đặt Kỹ Năng Tàn Sát" (case 3) liệt kê mọi skill đã học (`Char.vSkill`) với một ô tích (`mb+0x34`).

Lưu: `gr`, `gr.Goback`, `et`, `fz` **không gọi** `lb.dwd`/`lb.dwf` (lớp đọc ghi RMS, **Suy luận**); trong phạm vi này chỉ
`gn` gọi (**Quan sát**: `xref.json`). Vậy cài đặt Tàn sát, Go back, mục tiêu, di chuyển **không thấy được lưu** (mất khi
tắt game); chọn quái theo tên/vị trí nằm trên đối tượng `MobTemplate` nên giữ trong phiên. **Chưa rõ** có lưu ở lớp
khác hay không.

### 3.2 Thuật toán (`gr$$cpi @ 1018e6f0`, mỗi 100 ms)

Thứ tự trong một nhịp (**Quan sát** trừ chỗ ghi khác):

1. **Captcha:** nếu cờ của `MobCapcha` (`jm`) chưa sẵn và `GameScr+0x7C` khác 0 thì đặt bộ đếm về 0 và thoát
   (**Suy luận**: dừng khi đang có captcha).
2. **Go back** (nếu bật): mục 4. Khi Go back đang đưa về thì nhịp dừng ở đó.
3. **Điều kiện chạy:** Tàn sát bật; không chết (`Char+0x546`); `statusMe` khác 14 và 5; không ở nhà
   (`mapID == 21 + cgender`). Rồi xoá `npcFocus`, xoá vector `Char+0x3B4` và cờ `Char+0x54F` (**Suy luận**: bỏ các đích
   di chuyển và tiêu điểm khác để chỉ đánh quái).
4. **Nhặt trước, đánh sau:** nếu chưa có `mobFocus` (hoặc mobFocus là quái của người khác `isMobMe`), và Auto Nhặt bật thì
   `AutoPick.ckh` tìm đồ; có `itemFocus` thì `AutoPick.cki` nhặt và không chọn quái nhịp này. Auto Nhặt tắt thì xoá
   `itemFocus`.
5. **Giữ mục tiêu tới khi chết:** nếu `mobFocus` còn sống (`hp > 0`, `status` khác 0, 1) và còn qua bộ lọc (`cpn`, `cpo`)
   thì giữ. Ngược lại chọn mục tiêu mới bằng `cpm(0)` và gán vào `mobFocus`.
6. **Không làm gì** khi `Char+0x30D`, `Char+0x49E`, `Char+0x561`, `Char+0x563` bật, `Char+0x548 != 0` hoặc
   `GameScr.brp()` đúng (**Suy luận**: đang gồng / đang bay-gồng / đang dùng chiêu gồng, như các điều kiện của vòng TDLT
   gốc `GameScr.java:4651-4657`).
7. **Chọn skill** (mục 3.3) rồi `GameScr.brq(skill, true)` (= `doSelectSkill`, **Suy luận** từ chuỗi "only select skill",
   "use skill not focus" của `df$$brq`), chỉ khi skill khác skill đang cầm, hoặc skill đang cầm bị bỏ khỏi danh sách,
   hoặc `mb.egt()` đúng (**Chưa rõ** `egt`; hàm rỗng trong xref).
8. **Có TDLT (`canAutoPlay`):**
   - cách mục tiêu < 51 px cả hai trục (`0x33`) thì `GameScr.brm()`: phần cuối của `doFire` gốc, gọi
     `Char.setSkillPaint(sks[myskill.skillId], …)` (**Suy luận**: `df$$brm @ 103732b0` cùng cấu trúc với
     `GameScr.java:4442-4446`); hoạt ảnh, KI, hồi chiêu do client gốc kiểm;
   - xa hơn thì `cpk(mob.x, mob.y)`: đặt `cx, cy` bằng toạ độ quái rồi **một** `Service.charMove` (`-7`). Không tìm mặt
     đất, không giãn cách: mỗi nhịp 100 ms có thể nhảy một lần.
9. **Không có TDLT:**
   - cách < 50 px cả hai trục thì `GameScr.brm()` (ra đòn kiểu gốc như trên);
   - dừng nếu `Char+0x3B8` hoặc `Char` static 0x6E bật (**Suy luận**: đang khoá di chuyển / đang gõ chữ);
   - đặt hướng nhìn về phía quái;
   - **đứng đè lên quái** (|Δx| ≤ `rangeMove/2`, |Δy| < 11): ping > 1000 ms thì thôi; đếm nhịp tới 30 (khoảng 3 s), cách
     lần trước ≥ 200 ms, và quái loại 4 (hoặc loại 1 khi mình đứng trên mặt ô): dịch `cx` thêm ngẫu nhiên 3..5 px **về
     phía quái** (`cx < mob.x` thì cộng, ngược lại trừ), lấy mặt đất **cao nhất** ở cột đó (`gk$$cmq`: dò từ y = 74
     xuống từng 24 px, tối đa 30 ô, dừng ở ô `T_TOP` đầu tiên) rồi `cpk` tới đó (không TDLT: 3 gói `-7`). **Chưa rõ**
     mục đích; có thể là gửi lại vị trí cho server khi đứng trên quái lâu mà chưa hạ được;
   - **đi tới quái:** cách lần trước ≥ 100 ms; tìm đường BFS trên đồ thị ô trống (mục 3.4) từ ô của mình tới ô của quái,
     giữ đường trong `gr+0x20` tới khi đích đổi ô; rồi **nhảy `cx, cy` qua tối đa 3 nút** (mỗi nút một ô 24 px, tổng
     bình phương quãng < 0x70E4 = 170², dừng khi đổi độ cao > 72 px hoặc đã vào tầm) và gửi **một** `charMove`.
     Tức là tối đa khoảng 72 px mỗi 100 ms, khoảng 720 px/s, đi xuyên không trung (**Suy luận** về tốc độ; client gốc
     đi bộ `cspeed` 4 px/frame).

Đoạn mã nhảy qua nút (rút gọn từ `gr$$cpi`, khoảng `1018fca0`):

```c
while (moved2 < 0x70e4) {                       // tổng bình phương quãng < 170^2
  if (abs(cy0 - me.cy) > 0x48) break;           // đổi độ cao > 72 px
  if (abs(mob.x - me.cx) <= range/2 && abs(mob.y - me.cy) < 0xb) break; // đã tới
  node = path[next];                            // ô kế tiếp trên đường BFS
  nx = (node % tmw) * size + size/2;  ny = (node / tmw + 1) * size;
  moved2 += (ny-me.cy)^2 + (nx-me.cx)^2;  me.cx = nx; me.cy = ny;
  if (++steps > 2) break;                       // tối đa 3 nút một nhịp
}
Service.charMove();                             // một gói -7
```

### 3.3 Chọn skill

**Quan sát** (`gr$$cpi`, vòng trên `GameScr+0x20C`; `gr$$cph @ 1018e550`):
- Chỉ xét skill trên **thanh skill màn hình** (`GameScr+0x20C`), bỏ ô trống và skill đang hồi chiêu (`Skill+0x44`).
- Skill phải được tích cho Tàn sát (`mb+0x34`) và đủ KI (`cMP ≥ Skill.egn()`).
- Bỏ Khiên (19) khi đang có khiên (`Char+0x54D`), Biến khỉ (13) khi đang là khỉ (`Char+0x542 > 0`), Đẻ trứng (12) khi
  `Char+0x10` (long) > 0 (**Suy luận**: đang có trứng).
- Trong các skill còn lại chọn **hồi chiêu dài nhất** (`Skill+0x20` lớn nhất), giống vòng TDLT gốc.
- Danh sách mặc định (`cph`, chạy một lần sau khi vào game): bật cờ cho template {0 Dragon, 2 Demon, 4 Galick, 6 Thái
  Dương Hạ San, 8 Tái tạo năng lượng, 12 Đẻ trứng, 13 Biến khỉ, 17 Liên hoàn, 19 Khiên} (tên theo `SkillNames.java`);
  riêng Demon (2) bị tắt nếu đã học Liên hoàn (17) (`AutoSkill.coo(17)`).

### 3.4 Chọn mục tiêu và tìm đường

**Quan sát** (`gr$$cpm @ 10190740`, `gr$$cpn`, `gr$$cpo`, `gr$$cpr`, `gr$$cpu`):
- **Lọc** (`cpn`, `cpo`):
  - quái sống, không phải `isMobMe`;
  - siêu quái (`isBoss || levelBoss > 0`) bị bỏ khi "Bỏ Qua Siêu Quái" bật, **trừ khi có TDLT**: `cpn` trả `true` ngay khi
    `canAutoPlay`, nên dưới TDLT siêu quái luôn được đánh;
  - `HP sàn < mob.hp < HP trần`, so trên **HP hiện tại** (`jl+0x40`), không phải HP tối đa;
  - loại quái được tích (`jn+0x24`) và con đó được tích ở map hiện tại (`jn+0x28[mapID][mobId]`, chưa có thì tạo, mặc
    định bật).
- **Chọn:** có TDLT thì quái gần nhất theo khoảng cách Manhattan `|Δx| + |Δy|`. Không có TDLT thì quái có **đường BFS
  ngắn nhất** (số ô trên đường), chạy BFS cho từng quái mỗi lần cần mục tiêu mới. Hàm còn nhánh `cpm(1)` chọn quái có
  `jl+0x48` (maxHp) nhỏ nhất, không thấy ai gọi nhánh này.
- **Đồ thị** (`cpr`): mỗi ô có giá trị tile < 1 (ô trống) là một nút, nối 8 hướng với ô trống kề (đường chéo cần cả hai ô
  thẳng kề cũng trống). Toạ độ nút = giữa ô theo x, đáy ô theo y. Đồ thị dựng một lần khi rỗng (`cpu` gọi `cpr` khi
  `Count == 0`); **Chưa rõ** ai xoá nó khi đổi map (không thấy nơi gọi `Clear` khác).
- **BFS** (`cpu`): hàng đợi các đường đi, `HashSet` ô đã thăm, trả đường đầu tiên tới ô đích.

### 3.5 Hằng số

| Hằng | Giá trị | Ở đâu |
|---|---|---|
| Nhịp vòng | 100 ms | `gr$$bbo` case 2 |
| Tầm đánh kiểu gốc | < 50 px (không TDLT), < 51 px (TDLT), cả hai trục | `gr$$cpi` |
| "Đã tới quái" | \|Δx\| ≤ `rangeMove/2`, \|Δy\| < 11 | `gr$$cpi` |
| Bước đi mỗi nhịp | ≤ 3 ô, ≤ 170 px, dừng khi đổi cao > 72 px | `gr$$cpi` |
| Đè quái | 30 nhịp đè quái, cách ≥ 200 ms, dịch 3..5 px về phía quái, bỏ khi ping > 1000 ms | `gr$$cpi`, `gd+0x10` |
| HP lọc mặc định | 0 < hp < 10 000 000 001 | `gr$$.ctor` |
| Skill mặc định | {0,2,4,6,8,12,13,17,19}, tắt 2 khi có 17 | `gr$$.cctor`, `gr$$cph` |

### 3.6 Móc vào game

Không có hook trong `GameScr.update`: vòng là task `auto-play` của bộ hẹn giờ (mục 2), bật ở `gr$$bbo` case 2 (khi bật
Tàn sát hoặc Go back), gỡ khi cả hai tắt. Các chỗ game gọi vào cài đặt Tàn sát: `Mob.ny/dcf/dcg/dcd` (Đóng Băng Quái,
mục 5). Danh sách mục tiêu dùng `GameScr.vMob`, đánh qua `GameScr.brm` (đường bắn gốc), chọn skill qua `GameScr.brq`.

### 3.7 So với mod của mình

Mình có: `farm`, `farmhpmin/farmhpmax`, `farmmobs`, `farmsuper`, `dbq`, `farmskill0..2`, `farmhop`, `anhat`
(`TANSAT.md`, `FEATURES.md` 2.1).

| Điểm | DP | Mình | Đánh giá |
|---|---|---|---|
| Giữ mục tiêu tới chết | có | có (lõi Tàn sát, E2) | ngang |
| Chọn mục tiêu | gần nhất (TDLT) hoặc đường BFS ngắn nhất | `FarmPlanner`: thời gian đi + thời gian giết, nhìn trước 6 bước, bỏ quái bị tranh, đứng sẵn điểm hồi | mình hơn |
| Chọn skill | hồi chiêu dài nhất trên thanh skill màn hình | skill đầu tiên đã hồi trong `farmskill`, hoặc sát thương/giây tốt nhất, tìm trong mọi skill đã học | mình hơn; audit B2 đã thấy kiểu "hồi lâu nhất" kéo cả Biến hình, Huýt sáo vào |
| Lọc HP | HP **hiện tại** | HP **tối đa** (`FarmPlanner.eligible`) | khác nghĩa; của mình đúng với ý "loại quái" |
| Siêu quái dưới TDLT | luôn đánh (bỏ qua cài đặt) | theo `farmsuper` | của DP là lỗi hoặc chủ ý không ghi; mình đúng |
| Chọn quái theo vị trí từng con | có (`hj`) | không | trùng C3 / `kts` người dùng đã bỏ (`FEATURES.md` 2.15): không nhận |
| Di chuyển không TDLT | nhảy `cx, cy` 3 ô mỗi 100 ms + `charMove` (khoảng 720 px/s, xuyên không trung) | `MovePoint` để `Char` gốc gửi `-7` (E8) | DP phạm E8, E12; không lấy |
| Dịch chuyển có TDLT | mỗi 100 ms, tới đúng toạ độ quái | một bước tới mặt đất dưới quái, cách ≥ 400 ms, lùi khi bị kéo về (E9, E10) | mình chặt hơn |
| Ra đòn | `setSkillPaint` gốc mỗi nhịp khi trong tầm | CombatCore: QUICK có TDLT (gói gốc, E3), STOCK không TDLT | tương đương ở STOCK |
| Đứng đè lên quái 3 s | dịch 3..5 px về phía quái, lên mặt đất cao nhất của cột, 3 gói `-7` | không có; có "miss thì lại gần" (E4, chưa làm hết) | mục đích chưa rõ, gói theo đồng hồ riêng (E8, E10); không lấy |
| Nhặt trong lúc đánh | nhặt chặn đánh: có đồ là không chọn quái | PickCore chèn khe, đồ của mình | mình hơn |
| Ping | gửi `-79` mỗi 3 s để đo | `Ping` thụ động (gói đánh → exp) | mình đúng nguyên tắc 1 |

Đề xuất nâng cấp (giữ nguyên tắc `MODS.md` mục 0):
1. **Không lấy** đường đi tự nhảy theo ô, `cpk` 3 gói, dịch chuyển mỗi 100 ms, đo ping bằng `-79`: đều là gói theo đồng
   hồ riêng (E8, E10, mục 1.1 "Khu, map, polling").
2. **Ping xấu:** DP bỏ bước "đè quái" khi ping > 1000 ms (nếu task ping chạy, mục 2). Mình có `Ping` thụ động; MoveCore
   có thể tạm ngừng dịch chuyển khi RTT > 1 s thay vì chỉ nới cửa sổ nhận diện bị kéo về (`RESET_WINDOW_MAX_MS`). Việc của
   mod, không setting; cần số đo trước (số lần bị kéo về theo RTT).
3. **Phím tắt / lệnh chat `ts`, `tsa`, `tsi`:** trái nguyên tắc 6, không lấy. Ý "bật mọi loại quái của map hiện tại" đã có
   bằng `farmmobs` trống.

## 4. Go back và "Về Nhà Khi Hết KI" (`gr.Goback`)

### 4.1 Người chơi thấy gì

Bảng "Goback" (**Quan sát**: `gr$$bbo` case 4, `gr$$cpp`): "Trạng Thái", "Sử Dụng Tọa Độ", "Về Nhà Khi Hết KI", "Map:",
"Khu Vực:", "Tọa Độ X:", "Tọa Độ Y:", "Về Nhà Khi MP Dưới:", "Về Nhà Khi %MP Dưới:". Khi Go back đang tắt, mở bảng
hoặc gõ `gb` sẽ chụp map, khu (và x, y nếu "Sử Dụng Tọa Độ" tắt) hiện tại (`gr.Goback$$cpf @ 10184ac0`). Bảng trạng thái
trên màn hình: lớp `gx` ("Goback", gọi `gr$$cpp`). Không thấy lưu (mục 3.1).

### 4.2 Thuật toán (đầu `gr$$cpi`, **Quan sát**)

1. Mỗi nhịp tăng bộ đếm `Goback+0x8`.
2. **Chết** (`Char+0x546`): nếu `AutoMenu.cnr()` đúng thì chờ (**Suy luận**: `cnr` trả "bận" khi chưa qua 500 ms kể từ
   mốc `Char+0x60` hoặc AutoMap mới làm việc trong 3 s); ngược lại `Service.ebq()` = gói `-15` (về nhà khi chết,
   `Cmd.ME_BACK`). Không thấy giãn cách riêng ngoài `cnr` (**Chưa rõ** có gửi lặp mỗi 100 ms không).
3. **Hết KI** (nếu bật): nếu chưa trên đường về và `cMP ≥ ngưỡng MP` và `cMP ≥ %MP × cMPFull / 100` thì bỏ qua. Ngược lại:
   - chưa ở nhà (`21 + cgender`) → đánh dấu đang về, ghi giờ, `AutoMap.cij(nhà)`;
   - đã ở nhà → chờ ≥ 1 001 ms kể từ lúc đánh dấu, bỏ cờ, `Service.ebo(-1)` = `pickItem(-1)` (gói `-20` với id −1;
     **Suy luận**: nhặt đùi gà ở nhà để hồi đầy, như `HomeHeal` của mình), rồi `AutoMap.cij(cgender × 7)` (map 0, 7,
     14: làng đầu của mỗi hành tinh, **Suy luận** là bước đệm để AutoMap tìm đường).
4. **Về map:** khác map đã lưu → `AutoMap.cij(map)` mỗi nhịp.
5. **Về khu:** khác khu đã lưu → mỗi 20 nhịp (khoảng 2 s) `Service.eah(khu, -1)` = gói `21` (đổi khu).
6. **Về chỗ đứng** (nếu "Sử Dụng Tọa Độ" và x, y khác −1): chưa đứng đúng (x, y) → mỗi 10 nhịp (khoảng 1 s)
   `cpk(x, y)`, tức không TDLT gửi 3 gói `-7` (y, y+1, y), có TDLT gửi 1 gói (**Quan sát**: `gr$$cpk @ 10190520`).

### 4.3 So với mod của mình

- `gb` (0/1/2) + `GoBackTask`, `DeadHome`, `Travel`, `ZoneCore` (`FEATURES.md` 2.1 Go back) làm cùng việc nhưng: `-15`
  gửi 2 s sau khi chết rồi mỗi 20 s; đổi khu ≤ 2 lần, cách ≥ 5 s (DP 2 s, không giới hạn); về chỗ đứng bằng `MoveCore`
  (một bước nhảy có TDLT, đi bộ khi không) thay vì 3 gói `-7` mỗi giây. Mình hơn ở mọi điểm về an toàn.
- `pickItem(-1)` mỗi lần về nhà: `ManagerHook.java:694-697` đã ghi client gốc không bao giờ gửi `pickItem(-1)` theo nhịp;
  `HomeHeal` của mình nhặt đùi gà theo `itemMapID` thấy trong `vItemMap` (`HomeHeal.java:107`). Không lấy cách của DP.
- **"Về nhà khi hết KI"**: mình không có. Gần nhất là C1 "Về nhà hồi phục khi hết đậu", người dùng **đã xoá** ngày
  2026-11-06 (`FEATURES.md` 2.15), và `Recover` chỉ xét HP. Không đề xuất làm lại; ghi ở câu hỏi mở (mục 11).

## 5. Đóng Băng Quái (`gr+0x10`)

**Quan sát** (`Mob__jl.c`): khi bật, `jl$$ny @ 101d0bd0` (cập nhật hoạt ảnh/di chuyển) thoát sớm; `jl$$dcf @ 101cf020`
bỏ bước kéo `x` dần về đích (`x += (đích − x) / 20`); `jl$$dcg @ 101cf720` bỏ nhánh di chuyển theo loại quái; `jl$$dcd
@ 101cec80` trả loại quái 0. Chỉ phía client, không gói.

So với mình: `dbq` làm đúng việc này (`FEATURES.md` 2.1 "Đóng băng quái", vẽ quái ở điểm sinh). Ngang nhau; không cần
đổi.

## 6. AutoSkill (`gn`) và nút skill (`hv`)

### 6.1 Người chơi thấy gì

Menu "Chức Năng" → "Cài Đặt Gán Chiêu" (**Quan sát**: `gn$$ccv @ 101882d0`). Bảng "Auto Skill" (`gn$$bbo` case 1):
"Tự Động Đánh", "Đánh Khi Đệ Cần", "Buff Vào Bản Thân Khi Dùng Chiêu Trị Thương", rồi mỗi skill đã học một dòng
`SkillButtonMenu` với hai ô "Tự Động Dùng" (`mb+0x30`) và "Đóng Băng" (`mb+0x38`) (**Quan sát**: `hv$$.ctor @ 10198e70`).
Menu "Save Skill" (case 0xF): "Lưu Cho Tài Khoản", "Lưu Cho Hành Tinh", "Xóa Toàn Bộ Cài Đặt". Cùng `SkillButtonMenu`
xuất hiện trong menu đệ tử (`AutoDisciple__er.c:324`).

### 6.2 Cập nhật hồi chiêu mỗi frame (`gn$$Update @ 10187480`, **Quan sát**)

Với mỗi skill trên thanh skill màn hình: `paintCanNotUseSkill = now < lastTimeUse + Skill.ego()`. Rồi nếu "Tự Động Đánh" bật
thì gọi `coi`.

### 6.3 Tự Động Đánh (`gn$$coi @ 10188fc0`, `gn$$com @ 10189910`)

**Quan sát:**
- Dừng khi chết, HP ≤ 0, `statusMe` 14 hoặc 5, skill đang cầm loại 3 (`mb+0x1C`, **Suy luận**: skill dùng một mình),
  là Quả cầu kênh khí (10) hoặc Makankosappo (11), hoặc đang hồi chiêu.
- Skill đang cầm là Trị thương (7) và "Buff Vào Bản Thân…" bật: cách gói trước ≥ 1 000 ms thì ghi `lastTimeUse`, bật cờ
  hồi chiêu và `com(chính mình)`: gói `-60` với `charID` của mình (tự hồi máu).
- Nhịp giữa hai đòn (`coj`): skill 20, 22, 7, 18, 23 (Dịch chuyển, Thôi miên, Trị thương, Biến Sôcôla, Trói) chờ
  `ego() + 500` ms; skill khác chờ `ego() × 6 / 5`, tối thiểu 415 ms (`0x19F`).
- Mục tiêu: `mobFocus` nếu `GameScr.bql(mob)` đúng (**Suy luận**: `isMeCanAttackMob`); có TDLT thì đánh luôn, không có
  thì chỉ khi |Δx| ≤ `dx × 5/3` và |Δy| ≤ `dy × 5/3`. Không thì `charFocus` nếu `col(char)` đúng (luật PK theo cờ
  `Char+0x383`, loại `Char+0x2A9`, map 113 riêng), với skill hồi < 1 000 ms đánh luôn, còn lại cũng theo tầm 5/3.
- **Gửi gói đánh ngoài `Service`:** `com` tạo `Message(54)` (quái: byte `mobId`, hoặc `-1` + int `mobId` nếu
  `isMobMe`) hoặc `Message(-60)` (int `charID`), thêm byte `cdir`, rồi gửi **thẳng** bằng `ProxySocket.cai`, không qua
  `Service`, không hoạt ảnh, không trừ KI phía client. Định dạng byte giống `Service.sendPlayerAttack` gốc
  (`Service.java:1074-1114`), nên theo định nghĩa `MODS.md` 0.1 đây **không** phải gói tự chế; cái sai là nhịp, tầm và
  việc đánh gói khi không có TDLT (mục 6.8).

### 6.4 Tự Động Dùng (`gn$$coh @ 10188a50`, task `use-skill` 100 ms)

**Quan sát:** bật task khi có ít nhất một skill tích "Tự Động Dùng" (`gn$$bbo` case 2). Mỗi nhịp, trừ khi đang gồng,
chết, `statusMe` 14/5, `Char.wc()`, `Char.wj()` (**Suy luận**: đang dùng chiêu gồng/đang trong hoạt ảnh skill): trong mọi
skill **đã học** (`Char.vSkill`), hết hồi chiêu, có "Tự Động Dùng", đủ KI, qua bộ lọc khiên/khỉ/trứng như 3.3, chọn
skill **hồi chiêu dài nhất**. Nếu là Trị thương đang cầm và Tự Động Đánh tắt: cách ≥ 1 000 ms thì `com(chính mình)`.
Còn lại `GameScr.brq(skill, true)` (đường chọn/dùng skill gốc).

### 6.5 Đóng Băng (từng skill, `mb+0x38`)

**Quan sát** (`Skill.c` `Skill$$egn @ 1024ee00`, `Skill$$ego @ 1024eeb0`): khi bật, `egn()` (KI tiêu) trả 0 và `ego()`
(hồi chiêu) trả 50 ms. Hai hàm này được chính đường bắn gốc dùng: `Char$$wd @ 10161240` (`setSkillPaint`) so
`now − lastTimeUse < ego()` để chặn và trừ `cMP -= egn()` (**Quan sát**: `Char__be.c:24634-24648`); `Controller br$$bdh`
và `Char$$wf` cũng gọi `ego`. Vậy "Đóng Băng" = **client bỏ hồi chiêu và KI của skill đó**, bắn lại sau 50 ms. Server
vẫn kiểm hồi chiêu: đòn sớm bị bỏ (**Suy luận** theo E3 của mình). Phím `d` bật/tắt cho skill đang cầm.

Khác hẳn `skilllock0..2` của mình ("Đóng băng skill": skill trong danh sách **không dùng được bằng tay**,
`FEATURES.md` 2.2). Không nhầm hai thứ.

### 6.6 Save Skill (thanh skill màn hình theo tài khoản / hành tinh)

**Quan sát** (`gn$$bbo` case 0x10..0x12, `gn$$cog`, `gn$$coe`, `gn$$cof`, `gn$$coc`, `gn$$cod`):
- "Lưu Cho Tài Khoản" ghi mảng `sbyte` id template theo thứ tự ô trên thanh skill màn hình (−1 = ô trống) vào khoá
  `Char.bav() + "_auto_screen-skill"` (**Chưa rõ** `bav` là tên nhân vật hay tài khoản); "Lưu Cho Hành Tinh" ghi vào
  `cgender + "_auto_screen-skill"` (`lb.dwd`).
- Sau khi vào game (`gk$$cmg` → `coe`): đọc khoá tài khoản, không có thì khoá hành tinh, không có nữa thì dựng thanh
  mặc định từ `Char+0x25C`; rồi `GameScr.bpn()` gửi `Service.eea` = gói `-113` (`Cmd.CHANGE_ONSKILL`). Client J2ME gửi
  đúng gói này ở `GameScr.sendOnScreenSkill()` (`GameScr.java:5284-5296`, gọi từ `:1923`, `:2013` khi người chơi đổi ô
  skill; `Service.changeOnKeyScr`, `Service.java:1753-1763`: một byte id template mỗi ô, −1 = trống).
- "Xóa Toàn Bộ Cài Đặt" xoá cả hai khoá và dựng lại thanh mặc định.

### 6.7 Đánh Khi Đệ Cần (`gn$$con @ 10189c00`)

**Quan sát:**
- Bật: cần đang cầm một skill (không thì báo "Vui lòng chọn một chiêu trước!" và tắt); lưu template đó vào
  `AutoDisciple+0x54`, báo "Đã auto bằng …", đăng ký task `pet-request` 1 000 ms.
- Cờ "đệ gọi" (`gn+0x10`) do `Char$$te`/`Char$$ut` bật khi một Char là đệ (`Char+0x4D4` hoặc `+0x4D5`) nói câu chứa
  "Sao sư phụ không đánh đi?" (**Quan sát**: `Char__be.c:11729`, `17516`). Không kiểm đệ đó có phải của mình không
  (**Suy luận**: chỉ kiểm cờ đệ).
- Mỗi giây, nếu cờ bật và có quái: cầm lại skill đã lưu nếu đang cầm skill khác; bỏ nếu skill loại 3 hoặc đang hồi chiêu;
  chọn quái theo khoảng cách bình phương rồi gán `mobFocus`; nếu `GameScr.bql` đúng (**Suy luận**: `isMeCanAttackMob`,
  chưa đọc thân hàm nên không biết có kiểm tầm không) thì `com(mob)` một gói `54` rồi tắt cờ.
- Vòng chọn quái so `if (d² <= best) giữ con trước`, với `best` bắt đầu 0: theo pseudocode nó lấy **con xa nhất**
  (**Chưa rõ**: có thể là lỗi của mod hoặc lỗi dịch ngược). `con` không có bước đi lại gần và tự nó không so tầm.

### 6.8 So với mod của mình

| DP | Mình | Đánh giá |
|---|---|---|
| Tự Động Đánh: gói `54`/`-60` đúng byte gốc nhưng gửi thẳng qua socket, nhịp 1,2 × hồi chiêu (sàn 415 ms), tầm 5/3 `dx` | `ak` qua CombatCore: QUICK có TDLT (gói gốc qua `Service.sendPlayerAttack`, E3 sàn 500 ms, mốc exp), STOCK không TDLT (auto-fire gốc) | DP phạm E3 (415 < 500 ms), E4 (tầm 5/3; với `charFocus` dùng `dx` cho cả hai trục), nguyên tắc 3 (đánh gói khi không có TDLT); đi vòng `Service` nên một bản như vậy ở mình sẽ lọt sàn 500 ms đặt trong `Service.sendPlayerAttack`. Không lấy |
| Tự Động Dùng: hồi chiêu dài nhất trong skill tích, `doSelectSkill` | `autoskill0..2` + `SkillKeeper`: lượt chèn khe của CombatCore, TTNL khi HP/KI ≤ 50 %, Trị thương khi HP < 70 % | mình hơn (có điều kiện dùng, không tranh skill với Tàn sát) |
| Buff Trị thương lên mình: `-60` với `charID` mình, ≥ 1 s | Trị thương lên chính mình qua `AutoHealNamek`/`SkillKeeper`, chịu sàn 500 ms | ngang về ý; cách gửi của mình qua `Service` |
| Đóng Băng skill: bỏ hồi chiêu và KI phía client | không có (và không nên) | phạm E3; không lấy |
| Đánh Khi Đệ Cần: chuỗi chat, đòn gửi ngoài `Service`, có thể lấy quái xa nhất | `petcall` + `petcallskill`: đệ **của mình**, quái gần nhất trong 300 px, một đòn qua CombatCore | mình hơn |
| Save Skill: lưu thanh skill màn hình theo tài khoản/hành tinh, khôi phục bằng `-113` gốc | không có | **đề xuất 1** dưới |

Đề xuất nâng cấp:
1. **Khôi phục thanh skill sau khi đăng nhập** (mới, an toàn): manager lưu thứ tự ô thanh skill theo tài khoản (như
   `zonemem.txt`, `capsule.txt`), hook khôi phục sau khi vào game bằng đúng đường gốc khi người chơi sắp xếp skill
   (`-113`, một lần). Giá trị: tài khoản mới tạo hay sau khi game xoá RMS vẫn có thanh skill đúng cho Tàn sát (Tàn sát của
   mình tìm trong mọi skill đã học nên không phụ thuộc, nhưng người chơi bấm tay thì có). Một setting bật/tắt, hoặc không
   setting nếu coi là "giữ cấu hình của người chơi". Đường gửi đã có sẵn: đặt `GameScr.onScreenSkill` rồi gọi
   `GameScr.sendOnScreenSkill()` một lần (`GameScr.java:5284`). Cần kiểm thêm: server có tự gửi lại thanh skill khi vào
   game không (nếu có thì chỉ khôi phục khi khác).
2. Kiểm nhanh `petcall`: DP không kiểm đệ là của ai; mình đã kiểm (`FEATURES.md` 2.10). Giữ.

## 7. AutoFocus: bộ lọc loại mục tiêu (`et`)

### 7.1 Người chơi thấy gì

Bảng "Cài Đặt Mục Tiêu" (**Quan sát**: `et$$ccv @ 1039d400`), 7 ô: "Chọn NPC", "Chọn Quái", "Chọn Vật Phẩm", "Chọn Nhân
Vật", "Chọn Đệ Tử", "Chọn Pet", "Chỉ Chọn Nhân Vật Có Thể Tấn Công". Mặc định 5 ô đầu bật, "Chọn Pet" và "Chỉ Chọn
Nhân Vật Có Thể Tấn Công" tắt (**Quan sát**: `et$$.ctor` bật ô `i < 7 − 2`). Không thấy lưu.

### 7.2 Thuật toán

**Quan sát** (`et$$cev @ 1039d8f0`, `et$$ceu`, `et$$cer/ces/cet`):
- `cev(đối tượng)` cho chạm màn hình (`GameScr$$bqs @ 10370050`, hàm tìm đối tượng tại điểm chạm, **Suy luận**): Npc →
  ô 0; Mob → ô 1; ItemMap → ô 2; Char → nếu ô 6 bật thì `Char.yu(c)` (**Suy luận**: có đánh được không), còn không: đệ
  (`+0x4D4`/`+0x4D5`) → ô 4; `Char+0x2A9 == 0` và tên `Char+0x1FC` rỗng → ô 5 (Pet, **Suy luận**); còn lại → ô 3.
- `ceu(char)`, `cer`, `ces`, `cet` cho `Char$$yf @ 1016e420` (tự tìm tiêu điểm của client, có chuỗi "focus size=",
  "co the tan cong nguoi", "co the tan ong quai"; **Suy luận** = `Char.searchFocus` của J2ME): bỏ loại bị tắt khỏi lượt
  tìm tiêu điểm tự động.

Không gói; chỉ đổi đối tượng client chọn làm tiêu điểm.

### 7.3 So với mod của mình

Mình không có thẻ này. Tàn sát đã luôn bỏ `charFocus` (`TANSAT.md` đầu tài liệu: tránh auto-fire gốc gửi `-60` vào người)
và `TargetKeeper`/`ak` dùng mục tiêu người chơi chọn. Đề xuất: **một** setting "Tiêu điểm tự động chỉ chọn" (danh sách
loại: NPC, quái, đồ, người, đệ, pet; mặc định như gốc) áp ở `Char.searchFocus` và chỗ chạm của `GameScr`, sửa thẳng client
(nguyên tắc 1). Giá trị: chơi tay hay `ak` ở map đông không bị chạm nhầm người/đệ/NPC; "chỉ người đánh được" giúp PK.
Kiểm trước với Tàn sát: hook Tàn sát vẫn phải thắng (nó tự gán `mobFocus`), và không được để lọc này chặn đồ rơi PickCore
cần. Ưu tiên thấp hơn mục 8.4.

## 8. AutoMove (`fz`)

### 8.1 Người chơi thấy gì

Bảng "Auto Di Chuyển" (**Quan sát**: `fz$$ccv @ 103b18b0`): "Tối Ưu Tọa Độ Người Và Boss" (`fz+0x20`), "Chạy Qua Lại",
"Nhảy Qua Lại", "Chống Mất Kết Nối" (mảng `fz+0x8`), tất cả mặc định tắt. Chuỗi `"auto-move-to-nrd"` (`fz` static 0x4) có
nhưng không thấy dùng trong `fz` (**Chưa rõ**, có lẽ thuộc Ngọc Rồng Đen ở `AutoMap`). "Nhảy Qua Lại" cũng có ở menu đệ
tử (`AutoDisciple__er.c:275-284`).

### 8.2 Tối Ưu Tọa Độ Người Và Boss (`fz+0x20`)

**Quan sát:** cờ này được đọc ở hai hàm của `Char`:
- `Char$$uh @ 1015a890`: cùng thân với `Char.setResetPoint(x, y)` của J2ME (`Char.java:5985-6001`: khác `cy` thì đặt
  `statusMe = 16`, lưu đích `cp2, cp3`, ghi `cxSend, cySend` của mình), tức **server kéo nhân vật của mình về** (gói
  `46`, `FEATURES.md` E9). Cờ tắt: như gốc. Cờ bật: gọi `xs` để đặt thẳng `cx, cy`, bỏ hoạt ảnh bị kéo về.
- `Char$$xs @ 1016d080`: cùng thân với `Char.moveTo(x, y, type)` của J2ME (cờ tắt: tính hướng, tốc, nội suy khi
  |Δx| < 101 và |Δy| < 301). Cờ bật: đặt thẳng `cx, cy`, xoá vector di chuyển, `statusMe = 0`, xoá `npcFocus`.

Nơi gọi: `xref.json` ghi `Controller br$$bdh` gọi cả `uh` và `xs`, nhưng Ghidra không dịch được `bdh` ("decompile failed:
timeout", `Controller__br.c:50-53`), nên không đọc được từng `case`. Theo client J2ME, `moveTo` được gọi ở
`Cmd.PLAYER_MOVE` cho Char tìm theo `charID` trong `vCharInMap` (`Controller.java:5598-5612`), tức người chơi khác và
boss; trong mã DP `xs` còn được `Char$$ut` gọi cho đệ đi theo sư phụ ±45 px (`Char__be.c:17438`, `17457`) và
`CrackBallScr` gọi. Ghép tên hàm với J2ME là **Suy luận** (cùng cấu trúc thân hàm), việc `bdh` dùng chúng ở gói nào là
**Suy luận** theo J2ME.

Kết quả: (a) người chơi khác, boss (và đệ) hiện đúng chỗ server báo ngay khi gói tới, không trễ vì hoạt ảnh đi;
(b) khi server kéo mình về, nhân vật nhảy ngay về chỗ mới, không qua `statusMe 16`. Không gói gửi đi.

### 8.3 Chạy Qua Lại, Nhảy Qua Lại, Chống Mất Kết Nối

**Quan sát:**
- **Chạy Qua Lại** (`fz$$cjl`, 500 ms): lưu (x0, y0) lúc bật; mỗi nhịp, khi không chết, không khoá di chuyển, AutoMap
  rảnh (`AutoMap+0x34 == -1`), đặt `npcFocus` = một NPC giả `kx(x0 ± 50, y0)` bên kia mình, để client gốc tự đi tới.
  Đi bộ kiểu gốc.
- **Nhảy Qua Lại** (`fz$$cjm`, 500 ms): đổi `cy` giữa y0 và y0 − 50 rồi `Service.charMove` mỗi nhịp.
- **Chống Mất Kết Nối** (`fz$$cjn`, task 1 000 ms, làm việc mỗi > 10 000 ms): khi không chết, nhích `cx` ±1 px (kiểm
  tường bằng `TileMap.eng(…, 4)` và `(…, 8)`), rồi `Service.charMove`.

### 8.4 So với mod của mình

| DP | Mình | Đánh giá |
|---|---|---|
| Tối Ưu Tọa Độ Người Và Boss | không có; `dbq` chỉ cho quái; `BossAttack`/`EventHunter` đánh boss theo `cx, cy` client đang nội suy | **nửa (a) nên lấy**; nửa (b) không lấy: `MoveCore` dựa vào `statusMe 16` để nhận ra bị kéo về (E9) |
| Chạy Qua Lại (NPC giả, client tự đi) | không có thẻ; `antiidle` bước 12 px bằng `MovePoint` mỗi 4–7 phút | ý giữ kết nối đã có; chạy liên tục không có mục đích người chơi cần |
| Nhảy Qua Lại (`charMove` 500 ms) | không | phạm E8 (gói theo đồng hồ riêng, nảy lên xuống); không lấy |
| Chống Mất Kết Nối (nhích 1 px + `charMove` mỗi 10 s) | `antiidle` (`FEATURES.md` 2.10): đi bộ gốc, 4–7 phút ngẫu nhiên | mình đúng E8 hơn; DP gửi `-7` theo đồng hồ, nhích 1 px |

Đề xuất nâng cấp:
1. **Toạ độ đúng cho Char khác và boss** (mới, sửa client, không gói): trong `Char.moveTo` của client J2ME, khi Char
   đó là mục tiêu của một tính năng đánh boss/Char (`akb`, `bosshunt`, `evhunt`), hoặc luôn luôn với boss, đặt thẳng
   `cx, cy` theo gói `PLAYER_MOVE` thay vì nội suy. Đây là bản cho Char của `dbq` (vốn "giúp toạ độ mục tiêu phía client
   khớp điểm sinh phía server"). Lợi ích kỳ vọng: bớt đòn trượt, tính tầm E4 đúng hơn, và chỗ đáp khi dịch chuyển tới
   boss đúng hơn (E9 đang lùi khi bị kéo về). Theo nguyên tắc 2, 3 có thể không cần setting (mod tự dùng khi đánh Char);
   nếu người dùng muốn thấy cả người chơi khác đứng đúng chỗ thì là một setting hiển thị. Cần benchmark: tỉ lệ đòn trúng
   boss (`-9` > 0) và số lần bị kéo về, bật/tắt xen kẽ (nguyên tắc 5).
2. **Không** đổi `Char.setResetPoint` của mình: bỏ `statusMe 16` sẽ làm `MoveCore` mất tín hiệu bị kéo về (E9, lùi
   bước, `BACKOFF_MS`).

## 9. PickStats (`hb`)

**Quan sát** (`PickStats__hb.c` `hb$$.ctor @ 10193e40`, `hb$$cqa`): một dòng trong bảng Auto Nhặt: tên item (`eh.ccb(id)`)
+ ": " + tổng số đã nhặt, và "Trung Bình: … /h" tính bằng `số lượng / thời gian × hằng` (làm tròn 2 chữ số khi nhỏ,
định dạng `N0` khi lớn). Lớp chỉ được tạo trong `AutoPick` (`AutoPick__gc.c` tham chiếu `PickStats_TypeInfo`), không thuộc
vòng đánh. Không gói.

So với mình: `pickhist` (manager) ghi lịch sử nhặt; `FarmStats` có "item nhặt/giờ theo loại" trong thiết kế
(`TANSAT.md` mục 7). Đề xuất nhỏ: hiện "số món / giờ theo từng item" trong bảng Lịch sử nhặt của manager nếu chưa có
(không gói, không setting). Chi tiết nhặt thuộc `03-items-pick-bean.md`.

## 10. Bảng tổng hợp: nên lấy gì

| # | Ý từ DP | Làm ở đâu | Setting | Lý do / điều kiện |
|---|---|---|---|---|
| 1 | Toạ độ Char/boss theo server, không nội suy (8.2 nửa a, `Char.moveTo`) | client `Char` + hook `akb`, `bosshunt`, `evhunt` | không (hoặc 1 setting hiển thị) | không gói; không đụng `setResetPoint`; benchmark tỉ lệ trúng boss và số lần bị kéo về |
| 2 | Khôi phục thanh skill theo tài khoản (6.6) | manager lưu, hook khôi phục bằng `GameScr.sendOnScreenSkill()` (`-113`) một lần | 1 bật/tắt hoặc không | gói gốc, một lần, chỉ khi khác thanh hiện tại |
| 3 | Lọc loại tiêu điểm tự động (7) | client `Char.searchFocus`, chạm `GameScr` | 1 danh sách loại | sửa client; không xung đột Tàn sát, PickCore |
| 4 | Dùng ping để tạm dừng dịch chuyển khi RTT > 1 s | `CombatCore`, `MoveCore` dùng `Ping` thụ động | không | không gửi `-79` như DP |
| 5 | Số món/giờ theo item (9) | manager | không | hiển thị |

Không lấy (mỗi dòng một lý do theo `FEATURES.md` 1.1 / `MODS.md` mục 0):
- Đi theo ô 3 nút mỗi 100 ms + `charMove` (E8, E12); `cpk` 3 gói `-7` (E10, `TANSAT.md` mục 2 dòng 8 đã bỏ chính kiểu này).
- Dịch chuyển mỗi 100 ms tới đúng toạ độ quái (E9, E10).
- Gói đánh gửi ngoài `Service` qua `ProxySocket` (byte đúng gốc, nhưng E3 sàn 415 < 500 ms, E4 tầm 5/3, nguyên tắc 3 đánh gói khi không có TDLT, và đi vòng sàn 500 ms của mình).
- Bỏ hoạt ảnh bị server kéo về (`setResetPoint`, 8.2 nửa b): làm mất tín hiệu E9.
- Dịch 3..5 px về phía quái sau 3 s đè quái + 3 gói `-7` (mục đích chưa rõ; E8, E10).
- Đóng Băng skill: bỏ hồi chiêu/KI phía client (E3).
- Nhảy Qua Lại, nhích 1 px mỗi 10 s (E8).
- Gói `-79` mỗi 3 s để đo ping, `pickItem(-1)` theo nhịp (gói định kỳ không có ở client gốc).
- Lệnh chat `ts`/`tsa`/`tsi`/`gb`, phím tắt `'`, `,`, `.`, `d` (nguyên tắc 6).
- Chọn quái theo vị trí từng con (trùng C3/`kts` đã bỏ).
- Siêu quái luôn đánh khi có TDLT (lỗi của DP; mình giữ `farmsuper`).

## 11. Câu hỏi mở

1. **Về nhà khi hết KI:** DP về nhà ăn đùi gà khi KI < 10 hoặc < 5 %. Mình đã xoá C1 (về nhà khi hết đậu) và `Recover`
   chỉ xét HP. Với nhân vật dùng skill tốn KI (chưởng), Tàn sát của mình làm gì khi KI cạn mà hết đậu: đứng chờ hồi KI,
   hay đổi sang skill rẻ nhất? Người dùng có muốn mod tự xử lý (không setting) không?
2. `Char.bav()` là tên nhân vật hay tên tài khoản (ảnh hưởng nghĩa "Lưu Cho Tài Khoản")? Cần đọc `Char__be.c` `be$$bav`.
3. Hai nhánh `AutoTrain` chưa rõ: ai xoá đồ thị ô (`gr+0x60`) khi đổi map; `cpm(1)` (quái maxHp nhỏ nhất) có ai gọi.
4. `AutoSkill.con` chọn quái xa nhất là thật hay lỗi dịch ngược: kiểm bằng assembly ở `gn$$con @ 10189c00`.
