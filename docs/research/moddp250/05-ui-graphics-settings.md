# MOD DP 250: khung giao diện, đồ hoạ và cách lưu cài đặt

Phạm vi: khung mod trong client (vòng cập nhật, menu, bảng cài đặt, phím), cách lưu cài đặt, các tính năng hiển thị /
đồ hoạ (AutoScreen, AutoGraphic, AutoSkin, AutoFPS, AutoBackground, UiColorPicker, GraphicLevelPicker, NewPanel,
CustomBitmapFont), và so sánh với mod của mình. Tính năng đánh, nhặt, map, đệ tử, mạng thuộc các báo cáo khác
(01-04); ở đây chỉ ghi chúng đi qua khung nào.

Nguồn: `docs/source/moddp250-re/` (Ghidra pseudocode của bản Unity IL2CPP). Ghi chứng cứ dạng `file` + `lớp$$hàm`;
thư mục `decompiled/` viết tắt `d/`. Tên lớp (AutoMenu, AutoScreen...) là tên suy ra trong `classmap.json`; tên lớp
không có trong map (fv, gv, hm, `if`, es, lb...) là tên đã bị làm rối, vai trò ghi trong bảng 1.1 là **Suy luận**.

Nhãn: **Quan sát** = đọc thấy trực tiếp trong pseudocode; **Suy luận** = kết luận từ cách dùng, chưa thấy chữ ký rõ;
**Chưa rõ** = chưa tìm được bằng chứng.

---

## 1. Kiến trúc mod trong client

### 1.1 Vai trò các lớp

| Lớp (bị rối) | Vai trò | Nhãn | Bằng chứng |
|---|---|---|---|
| `gm` | lớp gốc trừu tượng của mọi Auto*, chỉ có `ccv()` = mở bảng cài đặt của tính năng | Quan sát | `dump.cs` `abstract class gm { abstract void ccv(); }`; 20 lớp `: gm, di` (el, eu, ew, gl, gp, gn...) |
| `di` | interface `bbo(int action, object param)`: listener nhận id hành động từ nút | Quan sát | `dump.cs` `interface di` |
| `dj` | interface nhận kết quả ô nhập chữ: `bfh(string, string)`, `bfi()` | Quan sát | `dump.cs` `interface dj`; `gp$$bfh` đọc chỉ số nội tại nhập vào |
| `gk` AutoMenu | trung tâm: menu chính, phím tắt, HUD, nạp toàn bộ cài đặt, danh sách nhân vật trong khu | Quan sát | `d/AutoMenu__gk.c` |
| `fv` | bảng cài đặt nổi (một instance tĩnh `fv.iui`), chứa `List<ih>`; MonoScript `CustomPanel` (Suy luận). Khác `ii` NewPanel | Quan sát (tên: Suy luận) | `dump.cs` `class fv` (iuj tiêu đề, iuq List<ih>); `fv$$cje` |
| `ih` | widget gốc: x, y, w, h, cờ hiện/nửa cột; ảo `cqa(jj)` vẽ, `Update`, `cqc` bấm, `csa(x,y)` chạm | Quan sát (vai trò hàm: Suy luận) | `dump.cs` `class ih` |
| `gv` | ô tích (MonoScript `BtnCheckBox`): nhãn, `is` (bool có thể lưu), listener + id gọi khi đổi | Quan sát (tên: Suy luận) | `dump.cs` `gv : ih { is jdg; string jdh; di jdi; int jdj; object jdk }` |
| `hm` | nút hành động chung: listener, id, tham số, chữ (dùng cho các nút Lưu / Reload). Tên MonoScript: Chưa rõ | Quan sát | `dump.cs` `hm : ih { di jea; int jeb; object jec; string jed }` |
| `hn` | ô nhập chữ (Link Drive) | Quan sát | xref `el$$ccv` |
| `ho` | ô nhập float "(0 - 100)" của AutoGraphic (MonoScript `BtnOptionGraphic`, Suy luận) | Quan sát | xref `ho$$bbo` (Single.Parse) |
| `hq` / `hr` | ô nhập int / long (MonoScript `BtnTFieldChangeValueInt/Long`, Suy luận), báo "Giá Trị Mới" | Quan sát | xref `hq$$bbo`, `hr$$bbo` (Int32/Int64.Parse) |
| `gw` | nút chọn FPS (MonoScript `BtnFPS`, Suy luận): bấm là `Application.targetFrameRate = n` | Quan sát | xref `gw$$cqc` |
| `hc` / `hd` | nút trong UiColorPicker / GraphicLevelPicker (MonoScript `BtnSelectColorGraphic` / `BtnSelectLevelGraphic`, Suy luận) | Quan sát | xref `hc$$cqc` ghi `ui_default`; `hd$$cqc` báo "Đổi Khu Vực Hoặc Lưu Cài Đặt..." |
| `hz` | một dòng trong danh sách part của AutoSkin (MonoScript `BtnViewPart`, Suy luận) | Quan sát | xref `gp$$bbo` gọi `hz$$.ctor` |
| `gx` | nút "Goback" (MonoScript `BtnGoback`, Suy luận) | Quan sát | xref `gx$$.ctor` chuỗi "Goback" |
| `hu` | dòng tài khoản trong "User Manager" (MonoScript `BtnUserLogin`, Suy luận) | Quan sát | `class_strings.txt` `## hu` |
| `he` UiColorPicker, `hi` GraphicLevelPicker | hàng nút chọn theme UI / mức đồ hoạ | Quan sát | xref `he$$.ctor`, `hi$$.ctor` |
| `ib` | một dòng của danh sách nhân vật trong khu (vẽ, bấm) | Quan sát | `d/ib.c` `ib$$cqa`, `ib$$cqc` |
| `gs` | nút chạm trên màn hình mang một mã phím; bấm gọi `gk.cmc(phím)`; ảnh `/ui_mod/btnAuto` nên khả năng là MonoScript `BtnAuto` (Suy luận) | Quan sát | xref `gs$$cpy` → `gk$$cmc`; `gs$$cpw` |
| `bq` + `kc` | lệnh (Command: chữ, listener, id, tham số) và danh sách lệnh của client gốc, mở bằng `Menu.startAt` | Quan sát | `gk$$cme` dựng `kc` gồm `bq(...)`, `gk$$cmf` gọi `Menu$$cxk` |
| `if` | bộ hẹn giờ theo tên chạy bằng coroutine 100 ms | Quan sát | mục 1.2 |
| `es` | hàng đợi `Queue<Action>` chạy trên luồng chính (`Main.OnGUI` → `es.Update`); khả năng cao là MonoScript `AutoDispatcher` | Quan sát (tên: Suy luận) | `dump.cs` `class es { Queue<Action> iox; ceq(Action); Update() }`; xref `Main$$OnGUI` gọi `es$$Update` |
| `gd` | đo ping, hẹn giờ "ping" mỗi 3000 ms; HUD in "FPS: n - x ms" (AutoPing) | Quan sát | `gk$$cmg` gọi `if.crl(gd.name, 3000f, gd.ckq)`; `gd$$.cctor` chuỗi "ping" |
| `lb` | lớp Rms port từ J2ME: đọc / ghi / xoá file trong `Data\Rms` | Quan sát | mục 2 |
| `bz` / `by` | DataOutputStream / DataInputStream kiểu J2ME (writeBool/Int/Float/UTF, readBool/Int/Float/UTF) | Quan sát | `dump.cs` `class bz`, `class by` |
| `ii` NewPanel | lớp con của `Panel` (km): bảng hành trang, thông tin, shop, khu vẽ lại | Quan sát | `dump.cs` `ii : km`; xref chuỗi `ii$$csg`... |
| `ig` CustomBitmapFont | font bitmap kiểu BMFont đọc từ `FontSys/Stroke/` | Quan sát | `class_strings.txt` dòng `## ig` |
| `ia` | hộp nhập chữ nhiều ô (mx[] TField, bq lệnh), MonoScript `CustomTField`; được `GameCanvas.update/paint` gọi | Suy luận | xref `db$$blf` → `ia$$Update`, `db$$bnb` → `ia$$cra` |

### 1.2 Vòng cập nhật: không có một vòng duy nhất

Mod không gom mọi Auto* vào một vòng. Có năm đường vào, mỗi đường gắn vào một chỗ của client gốc:

| Đường | Ai gọi | Chạy gì | Nhãn | Bằng chứng |
|---|---|---|---|---|
| A. Cập nhật màn chơi | `GameScr.update` (`df$$bcc`) | `gk.Update` → AutoFusion `ev.cfh`, AutoPean `ga.Update`, AutoSkill `gn.Update`, AutoPick `gc.ckh/cki` | Quan sát | xref `df$$bcc` gọi `gk$$Update`; xref `gk$$Update` |
| B. Vẽ màn chơi | `GameScr.paint` (`df$$bcd`) | `gk.cly`: HUD của mod (mục 3.7) | Quan sát | xref `df$$bcd` gọi `gk$$cly` |
| C. Bảng nổi | `GameCanvas.update` (`db$$blf`) / `GameCanvas.paint` (`db$$bnb`) | `fv.Update` / `fv.cjc`; `ia.Update` / `ia.cra` | Quan sát | xref `db$$blf`, `db$$bnb` |
| D. Hẹn giờ theo tên | coroutine của `if` (MonoBehaviour `Main`) | phần lớn công tắc: khi bật thì `if.crl(tên, chu kỳ ms, Action)`, khi tắt thì `if.crm(tên)` | Quan sát | xref callers của `if$$crl`: em, en, eq, er, ev, fc, fz, ga, gc, gd, gg, gk, gn, gr |
| E. Về luồng chính | `Main.OnGUI` → `es.Update` | Action do luồng nền gửi về (tải ảnh nền xong, ...) | Quan sát | `el.ej$$ccq` gọi `es$$ceq` |

Bộ hẹn giờ `if` (Quan sát, `d/if.c` `if$$crl`, `d/if.ie.c` `MoveNext`, `if$$.cctor`):

```c
// if.crl(name, ms, action): đổi ms sang giây, lưu {name, interval, next=now, action} vào Dictionary<string, Task>
param_3 = param_3 / _DAT_1085b630;           // ms -> s (hằng số chia, Suy luận = 1000)
// coroutine: mỗi WaitForSecondsRealtime(0.1f) (0x3dcccccd)
now = Time.unscaledTime;
foreach (task in dict) if (task.next <= now) { task.next = task.interval + now; task.action(); }
foreach (name in pendingRemove) dict.Remove(name);   // crm() chỉ đánh dấu, xoá ở nhịp sau
```

Hệ quả: mọi tính năng hẹn giờ có độ phân giải 100 ms, chạy trên luồng chính (coroutine), dùng giờ thật
(`unscaledTime`) nên không bị `timeScale` làm chậm. Ví dụ: tự hồi sinh `if.crl(name, 100f, ...)` trong
`gk$$cnk` (hằng 0x42c80000 = 100.0f); ping 3000 ms trong `gk$$cmg` (0x453b8000 = 3000.0f).

**Chưa rõ:** `AutoSkin.Update` (`gp$$Update`) không có nơi gọi trong `xref.json` và không có delegate
`Method_gp_Update` trong pseudocode. Có thể Ghidra bỏ sót lời gọi. Không khẳng định nó chạy mỗi khung.

### 1.3 Menu chính và bảng cài đặt

**Menu chính** (Quan sát, `gk$$cme`): danh sách lệnh của client gốc (`kc` gồm `bq(chữ, listener=AutoMenu, id,
tham số)`), mở bằng `Menu.startAt` (`gk$$cmf` → `Menu$$cxk`). Thứ tự: Auto Map, Auto Skill, Auto Train, Auto
Nhặt, Auto Item, Thông Tin Boss, Auto Up Đệ, Auto Chat, Auto Hợp Thể, Auto Di Chuyển, Auto Cộng Chỉ Số, Auto Đậu
Thần, Auto Login [Status], Tự Động Tắt Game, Cài Đặt Background (di động) hoặc Loại Bỏ Background [Status] (PC),
Mod Skin, Cài Đặt Hiển Thị, Cài Đặt Mục Tiêu, Cài Đặt FPS, Cài Đặt Đồ Họa, Hướng Dẫn Sử Dụng, Thông Tin Phiên Bản.
Mục Auto* dùng id 1 với tham số là singleton của tính năng; `gk.bbo(1, x)` gọi `x.ccv()` (ảo của `gm`) để mở bảng
của nó (Suy luận: `gl$$ccv`, `ew$$ccv`... không có nơi gọi trực tiếp trong xref, nên đi qua vtable).

**Bảng cài đặt** `fv.cje(tiêu đề, rộng, cao, List<ih>)` (Quan sát, `d/fv.c` `fv$$cje`, `fv$$cjf`, `fv$$Update`):

- Căn giữa màn hình, kẹp rộng / cao vào `GameCanvas.w-10`, `h-10`; vùng nội dung bắt đầu dưới thanh tiêu đề 26 px.
- Rộng âm (mọi bảng của mod gọi `-200`, ví dụ `gl$$ccv` → `fv.cje(..., 0xffffff38, 0xbe, ...)`) bật chế độ hai
  cột: widget có cờ `jho` (offset 0x19) xếp hai cột, widget khác chiếm cả dòng.
- Cuộn bằng kéo: lưu điểm bắt đầu, cộng độ lệch, kẹp `[0, max]`, và trượt mượt mỗi khung một nửa quãng còn lại
  (`(target - cur) >> 1`, tối thiểu 1).
- Chạm ra ngoài bảng thì đóng (`GameCanvas.boi` xoá trạng thái chạm, `iuk = false`).
- Mỗi khung gọi `Update` ảo của từng widget; chạm trúng widget nào thì gọi `cqc` của nó.

Mọi bảng Auto* dựng cùng một mẫu: các `gv`/`ho`/`hq`/`hn`, rồi ba nút `hm`: "Lưu Cho Tài Khoản", "Lưu Cho Toàn
Bộ", "Reload Cài Đặt (Theo Toàn Bộ)" với id riêng của lớp (mục 2.3).

### 1.4 Phím tắt và lệnh chat (chỉ phần định tuyến)

`gk.cmc(int key)` là bộ xử lý phím, được `GameScr` gọi từ hàm xử lý phím `df$$bcq` và từ nút chạm `gs$$cpy/cpz`
(Quan sát). Mã phím là ASCII chữ thường (Suy luận từ nhãn đi kèm từng nhánh, `d/AutoMenu__gk.c` `gk$$cmc`):

| Phím | Việc | Gửi gói lên server? |
|---|---|---|
| `[` / `]` | đổi khu về khu −1 / +1 (`Service.eah(zone±1)`) | Có (đổi khu) |
| `a` | bật/tắt Tự đánh (AutoSkill) | gián tiếp (đánh) |
| `b` | `Service.dzd(0,-1)` | Có, Chưa rõ là gói gì |
| `c` | dùng item template 0xc1/0xc2 trong túi (`Service.dzk`) | Có (dùng item) |
| `d` | đóng băng / bỏ đóng băng | Chưa rõ |
| `e` | bật/tắt Auto Hồi Sinh (hẹn giờ 100 ms) | gián tiếp |
| `f` | hợp thể (AutoFusion) | Có |
| `g` | mời giao dịch mục tiêu (`Service.dyv`) | Có |
| `i` | khoá / bỏ khoá mục tiêu | Không |
| `j` / `k` / `l` | AutoMap đi 3 điểm định sẵn (`fu.ciu(0/2/1)`) | gián tiếp |
| `m` | `Service.eay()` | Có, Chưa rõ |
| `n` | bật/tắt Auto Nhặt | gián tiếp |
| `o` | chỉ ở map 5: `gk.bbo(3)` | Chưa rõ |
| `v` | tìm mục tiêu (`gk.cmp`, "Không Tìm Thấy Mục Tiêu") | Không |
| `w` | chụp màn hình `\CaptureScreen\DP<n>.png` (`gk$$cmw`) | Không |
| `x` | mở menu chính (`gk.cme` + `Menu.startAt`) | Không |

Lệnh chat do `gk$$cnj` xử lý ("gb", "tgb", "ts", "tsa", "tsi", "gx", "td_", "protect", "fake", "sfn", "pick", "ak",
"fn", "k"...); chi tiết ở báo cáo của nhóm map/menu. Điểm thuộc phạm vi này: lệnh chat chặn trước khi chat đi lên
server, tức là vẫn còn "menu ẩn trong game".

---

## 2. Lưu cài đặt

### 2.1 Nơi lưu và định dạng

- Thư mục: `Main.Start` đặt `Main+0x28` = `Application.persistentDataPath` nếu `Application.platform` là 11 hoặc 8
  (Android / iPhone trong enum `RuntimePlatform` của Unity), còn lại là chuỗi tương đối `"Data\\Rms"` (Quan sát,
  `d/Main.c` `Main$$Start`).
- Mỗi bản ghi là **một file**: `lb.dwb(tên, bytes)` mở `FileStream(path + "/" + tên, Create)` và ghi;
  `lb.dwc(tên)` đọc cả file; `lb.dwa(tên)` `File.Delete`; `lb.dvz` xoá hết file trong thư mục (Quan sát, `d/lb.c`).
  `lb.dwd/dwf` là bản `sbyte[]` (chuyển qua `i.nf/ne`), `lb.dvx/dvw` ghi / đọc một int (`BitConverter`, đọc lỗi trả
  -1), `lb.dwe/dwg` ghi / đọc chuỗi UTF-8.
- Nội dung: dãy nhị phân viết bằng `bz` (giống `DataOutputStream` J2ME): mỗi lớp tự ghi field theo thứ tự cố định,
  không có tên khoá, không có số phiên bản, không mã hoá (Quan sát: `gl$$cny`, `ew$$cfr`, `eu$$cex`, `gp$$cpb`,
  `el$$cct`). Đọc lại bằng `by` đúng thứ tự (`gl$$cnx`, `ew$$cfq`...). Thêm hay bớt field là lệch cả file
  (Suy luận).
- Ví dụ AutoScreen: `cny` chỉ ghi 11 bool của mảng `jad` (writeBoolean từng phần tử). "Ẩn Vàng" và "Ẩn Ngọc" là hai
  `is` riêng (`jae`, `jaf`) **không** nằm trong mảng nên không được lưu (Quan sát, `gl$$cny`, `gl$$ccv`).
- Ví dụ AutoGraphic: byte mức đồ hoạ, byte theme UI, byte số phần tử + float hue từng skill (30), byte số phần tử +
  float hue từng phần nhân vật (8) (Quan sát thứ tự ở `ew$$cfr`; kiểu: Suy luận, mục dưới).
- Kiểu của từng hàm ghi suy từ cặp ghi / đọc: `eu$$cex` ghi `bgi`, `bgo` và `eu$$cey` đọc `bfs` (trả `int`),
  `bfx` (trả `sbyte`); `ew$$cfr` ghi `bgo`, `bgp` và `ew$$cfq` đọc `bfx`, `bfy` (trả `float`); `gp$$cpb` ghi
  `bgr`, `bgo`, `bgi` và `gp$$cpa` đọc `bga` (trả `bool`), `bfx`, `bfs`. Vậy `bgi` = writeInt, `bgo` = writeByte
  (nhận `int` như `writeByte(int)` của J2ME), `bgp` = writeFloat, `bgr` = writeBoolean, `bgq` = writeUTF
  (Suy luận; kiểu trả về của hàm đọc lấy từ `dump.cs` `class by`). AutoFPS lưu targetFrameRate là int, vSync là
  byte.

### 2.2 Ba phạm vi

| Phạm vi | Tên file | Nhãn | Bằng chứng |
|---|---|---|---|
| Toàn bộ | khoá tĩnh của lớp: `auto_screen`, `auto_graphic`, `auto_fps`, `auto_skin`, `auto_background`, `auto_pick`, `auto_pean`, `auto_chat`... | Quan sát | `gl$$.cctor` gán "auto_screen"; `class_strings.txt` |
| Tài khoản | `Char.myCharz().bav()` + `"_"` + khoá. `bav()` là tên nhân vật đã làm sạch (cache ở `+0x638`, nguồn `cName` `+0x1FC`) | Quan sát | `gl$$cnw`, `ew$$cfp`, `eu$$cew`, `gp$$coy`; `be$$bav` |
| Hành tinh (chỉ AutoSkill) | `cgender` (0/1/2) + `"_"` + khoá skill | Quan sát | `gn$$cod` (`Int32.ToString(char+0x108)`); chuỗi "Lưu Cho Hành Tinh" chỉ có trong `gn$$bbo` |

Khoá theo **tên nhân vật**, không theo tài khoản hay máy chủ: hai nhân vật trùng tên ở hai server dùng chung file
(Suy luận, vì tên file không có server). Ngoài ra vài khoá lẻ: `ui_default` (int, theme UI mặc định), `day_web`
(int, ngày trong năm), `background_image` (bytes ảnh). Chuỗi `Data\Login\` cũng có trong `gk` (Chưa rõ, mục 5).

### 2.3 Lưu, nạp, "Reload"

Mỗi lớp tự đánh số id nút; không có một bảng id chung (Quan sát):

| Lớp | Lưu tài khoản | Lưu toàn bộ | Reload | Id khác |
|---|---|---|---|---|
| AutoScreen `gl$$bbo` | 2 | 3 | 4 | 1 = dựng lại danh sách (`coa`), 5 = đổi font các dòng (`ib.cre`) |
| AutoGraphic `ew$$bbo` | 1 | 2 | 3 | |
| AutoFPS `eu$$bbo` | 1 | 2 | 3 | 4 = bật/tắt vSync |
| AutoSkin `gp$$bbo` | 1 | 2 | 3 | 4 = mở bảng Mod Skin, 5 = danh sách part theo item, 6 = danh sách part, 7 = hỏi chỉ số nội tại |
| AutoBackground `el$$bbo` | (chỉ toàn bộ) 1 | | | 2 = tải ảnh từ link, 3 = bật/tắt ẩn nền |

- **Lưu** = ghi đè file (`lb.dwd(key, bytes)`).
- **Nạp** (`gl$$cnz`, `ew$$cfs`, `eu$$cez`, `gp$$cpc`): đọc file tài khoản; không có thì đọc file toàn bộ; không có
  nữa thì giữ mặc định trong constructor.
- **Reload Cài Đặt (Theo Toàn Bộ)**: `lb.dwa(file tài khoản)` rồi đọc file toàn bộ. Tức là **bỏ phần ghi đè của
  tài khoản**, không phải đọc lại cùng file (Quan sát, `gl$$bbo` case 4, `ew$$bbo` case 3).
- **Khi nào nạp:**
  - `Main.Start`: nạp FPS (`eu.cfa`) và đồ hoạ (`ew.cft`) bản toàn bộ, trước khi đăng nhập (Quan sát).
  - Sau khi vào game: `Controller` (`br$$bdw`, nhánh nhận thông tin nhân vật) gọi `gk.cmg`, hàm này gọi tuần tự hàm
    nạp của AutoMap, AutoFPS, AutoFusion, AutoPean, AutoChat, AutoItem, AutoPoint, AutoSkill, AutoPick, AutoTrain,
    AutoGraphic, AutoCaptcha, AutoScreen, AutoChatVip, AutoSkin, AutoClose; rồi bắt đầu hẹn giờ ping và coroutine
    của `if` (Quan sát, `gk$$cmg`).
  - Cũng trong `gk.cmg`, trên PC: nếu `day_web` khác ngày hôm nay thì ghi lại và **mở 3 URL** (Facebook, YouTube,
    website tác giả) bằng `Application.OpenURL` (Quan sát).
- Một số thay đổi cần khởi động lại: đổi theme UI ghi `ui_default` và báo "Vui Lòng Khởi Động Lại Game..."
  (`hc$$cqc`); đổi mức đồ hoạ báo "Đổi Khu Vực Hoặc Lưu Cài Đặt Rồi Khởi Động Lại Game Để Load Dữ Liệu"
  (`hd$$cqc`, `ew$$bbo`).

---

## 3. Từng tính năng hiển thị / đồ hoạ

Cột "Server" ghi tính năng có làm client gửi gói nào khác client gốc không.

### 3.1 AutoScreen (`gl`), "Cài Đặt Hiển Thị"

Field (Quan sát, `gl$$.ctor`, `gl$$ccv`): `jad[11]` bool, mặc định `true` cho 0-4 và 9, còn lại `false`.

| Chỉ số | Nhãn | Tác dụng | Nhãn chứng cứ | Bằng chứng |
|---|---|---|---|---|
| 0 | Danh Sách Boss Trong Khu | giữ nhân vật có cờ `Char+8` (cờ này là "boss": Suy luận từ nhãn) | Quan sát (ý nghĩa cờ: Suy luận) | `gl$$coa` |
| 1 / 2 / 3 | Danh Sách Trái Đất / Namếc / Xayda | lọc theo `Char+0x108` = 0 / 1 / 2 (`cgender`, khớp `gn$$cod`) | Quan sát | `gl$$coa` |
| 4 | Danh Sách Đệ Tử Trong Khu | giữ nhân vật có `+0x4d4` hoặc `+0x4d5` (cờ đệ: Suy luận, `gk$$cmi` cũng loại hai cờ này) | Quan sát (ý nghĩa: Suy luận) | `gl$$coa` |
| 8 | Ẩn Danh Sách Bang Trong Khu | khi bật **bỏ** nhân vật cùng bang với mình (`myChar.clan.id == char.clanID` thì không thêm); mình không có bang thì không bỏ ai | Quan sát | `gl$$coa` |
| 5 | Ẩn Người Chơi Khác | `cob(char)` trả "không vẽ" theo cờ `+0x226` | Quan sát (ý nghĩa `+0x226`: Chưa rõ) | `gl$$cob`; được `be$$te/ua/ut/wq/xf` gọi |
| 6 | Ẩn Pet | `cob(char)` trả `+0x4d6` (cờ pet: Suy luận) | Quan sát | `gl$$cob` |
| 7 | Font Chữ Lớn | chỉ đổi font các dòng danh sách (`ji+0xe8` thay `ji+0x68`) | Quan sát | `d/ib.c` `ib$$cre`, `ib$$cqa` |
| 9 | Hiển thị thời gian | HUD in "Time: HH:mm:ss dd/MM/yyyy" | Quan sát | `gk$$cly` |
| 10 | Chuyển sang thanh mục tiêu mới | `GameScr` vẽ thanh thông tin bằng `bsz` thay vì `bsy` | Quan sát (bsz là bản mới: Suy luận) | `d/GameScr__df.c` `df$$btf` |
| `jae` / `jaf` | Ẩn Vàng / Ẩn Ngọc | NewPanel thay số vàng / ngọc của mình bằng `****`; không lưu | Quan sát (`****`: Suy luận) | `d/NewPanel__ii.c` dòng 1959-2035, `ii$$csx`; `gl$$cny` |

Kiểm tra bang (8) chỉ thấy ở nhánh `cgender == 2` trong pseudocode (Chưa rõ). Có thể nguồn gốc viết điều kiện
`&&`/`||` mà Ghidra tách nhánh như vậy (Suy luận).

Thuật toán danh sách (Quan sát, `gl$$coa`, `gk$$cmi`, `gk$$cly`):

1. Khi một nhân vật vào khu, `GameScr` (`df$$bsp`) gọi `gk.cmi(char)`: dựng lại danh sách và lưu nhân vật vào
   `Dictionary<charID, Char>` (bỏ "Trọng tài" và đệ).
2. `coa()` duyệt `GameScr.vCharInMap`, giữ nhân vật theo các công tắc trên, bọc mỗi nhân vật vào một dòng `ib`, sắp
   bằng `OrderByDescending(bool).ThenByDescending(int).ThenByDescending(long)`. Ba khoá sắp là lambda
   `gl.<>c.cnt/cnu/cnv` chưa dịch được; Suy luận là boss trước, rồi một số nguyên, rồi sức mạnh hoặc HP.
3. `gk.cly` vẽ các dòng ở góc màn hình, mỗi dòng `(h+1)*i + 45` (hoặc `+95` khi đang có bảng boss).
4. Bấm một dòng (`ib$$cqc`) gọi `gk.cmn` (chọn làm mục tiêu) và `gk.cmo`; `cmo` gọi `Char.xi` rồi
   `Service.eaj()` (gói di chuyển nhân vật, chuỗi "LOI CHAR MOVE"). Suy luận: bấm là dịch chuyển tới nhân vật đó.

Server: danh sách và ẩn là thuần client. Bấm vào dòng có gửi gói di chuyển (Suy luận về ý nghĩa, Quan sát về lời
gọi `lj$$eaj`).

### 3.2 AutoGraphic (`ew`), "Cài Đặt Đồ Họa"

Field (Quan sát, `ew$$.ctor`, `dump.cs`): `ipy` mức đồ hoạ (0-5), `ipz` theme UI (mặc định 5), `iqb[30]` float theo
skill, `iqc[8]` float theo phần nhân vật.

- **Mức đồ hoạ** (GraphicLevelPicker "Mức 0 - Cao" ... "Mức 5 - Siêu Thấp"). `cfu(n)`: `GameCanvas.lowGraphic
  (+9) = n > 0`, `Panel+0x54` theo đó. Các chỗ vẽ của client đọc `ipy` để bỏ chi tiết (Quan sát, đếm theo file):
  `TileMap.emy` vẽ chi tiết nền chỉ khi `< 2`; `jj` (mGraphics) tô màu theme khi `< 3`; đổi màu hue cho nhân vật,
  quái, ảnh nhỏ khi `< 4` (`Char__be.c`, `Mob__jl.c`, `SmallImage__md.c`); hiệu ứng `ei.ccl` khi `< 5`.
- **Màu từng phần**: "Màu Đầu / Thân / Chân / Aura / Hào Quang / Danh Hiệu / Thú Cưỡi / Đeo Lưng Nhân Vật" và "Màu
  <tên skill>" (mỗi skill template trong `GameScr+0xd4`). Giá trị nhập "(0 - 100)". Đây **không** phải RGB mà là độ
  xoay màu: `jj.cctor` nạp shader `Custom/HueShift`, `jj.daq` đặt `Material.SetFloat("_Hue", v)` rồi
  `Graphics.DrawTexture` (Quan sát, xref `jj$$.cctor`, `jj$$daq`). `Char` gọi `cfz/cga/cgb` (đầu / thân / chân) ở
  `be$$xo`, `cgd` (aura) ở `be$$uu/wu/wv/za`, `cgf` ở `be$$vk/vm`, `cgg` ở `be$$xk`; quái gọi `cfy(12)`.
  Áp cho mọi nhân vật được vẽ, không chỉ mình (Suy luận: các hàm vẽ là của `Char` chung, không thấy điều kiện
  `myCharz`).
- **Theme UI** (UiColorPicker): 7 lựa chọn "Xanh No Hope", "Hồng Lãng Mạn", "Tím Mộng Mơ", "Xanh Lá Chuối", "Nâu
  Vàng Vang", "Xanh Đại Dương", "UI Mặc Định". `cfw(color)` đổi ba màu nền gốc của UI (0x165b56, 0x52aa9d,
  0x5ac5bf) sang màu theme; `cfx()` trả hue 0.55 / 0.7 / 0.1 / 0.35 / 0.95 cho ảnh UI. Khi `ui_default` bật thì
  giữ màu gốc (Quan sát, `ew$$cfw`, `ew$$cfx`, `hc$$cqc`).

Server: không gửi gì (Quan sát: không có lời gọi `Service` trong `ew`).

### 3.3 AutoSkin (`gp`), "Mod Skin"

- Hai công tắc "Mod Skin" (mình) và "Mod Skin Đệ Tử", 16 ô số `hq` (int): Đầu, Thân, Chân, Aura, Hiệu Ứng Nâng Item,
  Thú Cưỡi, Đeo Lưng cho mình và cho đệ; -1 = không đổi (Quan sát, `gp$$coz`).
- `gp.Update` ghi thẳng field của `Char.myCharz()`: head `+0x428`, body `+0x430`, leg `+0x42c`, aura `+0x5b4`, hiệu
  ứng nâng item `+0x5c4`, thú cưỡi `+0x344 = base + id`, đeo lưng `+0x434` (bỏ qua khi `Char.bbb()`); phần đệ ghi vào
  `myCharz().+0x390` khi có đệ (`+0x3d8`) (Quan sát, `gp$$Update`). Nơi gọi `gp.Update`: Chưa rõ (mục 1.2).
  `Char.vr` đọc `gp.cpd()` để thay id thú cưỡi khi dựng thú cưỡi (Quan sát, `Char__be.c` quanh dòng 17578).
- "Danh Sách Part Theo Item" / "Danh Sách Part": bảng liệt kê part (widget `hz`) để người dùng tra id (Quan sát,
  `gp$$bbo`, `gp$$ccv`).
- **Fake chỉ số nội tại**: hỏi "Nhập Chỉ Số Nội Tại" (`gk.cms`), thay khoảng "x% đến y%" trong mô tả nội tại bằng giá
  trị nhập (3 regex), lưu `ir<int,string>` ở `gp+0x14`; `Panel.dnw` vẽ icon và chữ này thay cho nội tại thật (Quan
  sát, `gp$$bfh`, `gp$$cpe`, `d/Panel__km.c` dòng 10539).

Server: không gửi gì; người khác vẫn thấy đồ thật (Suy luận: chỉ đổi field cục bộ, không có lời gọi `Service`).

### 3.4 AutoFPS (`eu`), "Cài Đặt FPS"

- Các nút `gw`: 5, 10, 20, 30, 35, 60, 75, 100, 120, 144, 175 FPS, "Không Giới Hạn"; ô "Đồng Bộ Theo Màn Hình"
  (`QualitySettings.vSyncCount`) (Quan sát, `eu$$.ctor`, `eu$$ccv`).
- Bấm là `Application.targetFrameRate = n` (`gw$$cqc`). Lưu: targetFrameRate và vSyncCount (`eu$$cex`); nạp lúc
  `Main.Start` (`eu$$cfa`, có kiểm tra platform) và sau đăng nhập (`eu$$cez`).
- HUD in "FPS: n - x ms" (FPS ở `Main+0x2c`, ping từ `gd`) (Quan sát, `gk$$cly`).

Server: không gửi gì. Ping (`gd.ckq`, mỗi 3 s) có gửi gói (gọi `Service`, `lj$$dzf`), Chưa rõ là gói gì.

### 3.5 AutoBackground (`el`)

- **PC** (`gk+0x39` = platform khác Android và iPhone, `gk$$.ctor`): đọc mọi file trong thư mục `Backgrounds\`
  (tương đối với thư mục chạy, không nằm trong `Data\Rms`) thành ảnh; menu hiện "Loại Bỏ Background [Status]" để
  bật/tắt ẩn nền gốc (Quan sát, `el$$ccs`, `gk$$cme`).
- **Di động**: ô "Link Drive:"; `el.bbo(2)` lấy đoạn thứ hai từ cuối khi tách link theo `/` làm id, chạy luồng nền
  `WebClient.DownloadData("https://drive.google.com/uc?export=download&id=" + id)`, rồi `es.ceq` đưa về luồng chính
  để lưu `background_image` (Quan sát, `el$$bbo`, `el.ej$$ccq`, `el.ek$$ccr`).
- Vẽ: `GameCanvas` (`db$$bmc`) lấy ảnh từ `el.ccw()`: một ảnh thì dùng luôn; nhiều ảnh thì đổi ảnh mỗi 60 000 ms
  (Quan sát, `el$$ccw`).

Server game: không gửi gì. Có một request ra ngoài (Google Drive) khi người dùng nhập link.

### 3.6 NewPanel (`ii`) và CustomBitmapFont (`ig`)

- `gk.clw` (gọi từ `ml$$bcc` lúc khởi tạo) gọi `NewPanel.csc()`: nạp `show_info_panel`, ảnh `img_show/img_hide`,
  nền `bgr/inventory`, `bgr/equip`, sao `/ue/star/`; chọn bộ ảnh UI nhúng base64 (`im` hoặc `il`) theo `ui_default`
  (Quan sát, `gk$$clw`, xref `ii$$csc`).
- NewPanel thay các bảng gốc khi `Controller` hoặc `Panel` tạo bảng (`br$$bdh`, `km$$dls/dlt/dmp/dqu`, `db$$blb`
  gọi `ii$$.ctor`). Nội dung thêm, theo chuỗi (Quan sát, xref `ii$$cs*`): CharID / ClanID trong thông tin, `[+cấp]`,
  `[HSD nD]`, tên set; bảng chỉ số đầy đủ (HP, MP, Sức Đánh, Chí Mạng, STCM, Giáp, Giảm Sát Thương, Sát Thương
  Chuẩn / Boss, Né Đòn, Hút Máu / KI, TNSM, Vàng Rơi); "Mua Nhiều"; "Cộng Tới Mức" / "Dừng Cộng"; danh sách khu có
  "[Đang auto vào khu]", "(Top n)". Hành vi của các nút này thuộc báo cáo item / map.
- CustomBitmapFont: font viền `StaccatoStroke{Gold, Damage, Hp, Mana, Exp, White, Pink}`, `BarmenoStroke` đọc từ
  `FontSys/Stroke/` (file cấu hình BMFont: `char id x y width height xoffset yoffset xadvance`). Dùng ở `mFont`
  (`ji$$cxy`), `jv$$dfg` (Suy luận: chữ bay sát thương) và chữ của NewPanel (`ii$$cse`) (Quan sát, xref
  callers `ig$$crs/crw/crx`).

Server: phần vẽ không gửi gì.

### 3.7 HUD của AutoMenu (`gk.cly`)

Vẽ mỗi khung trong `GameScr.paint` (Quan sát, `gk$$cly`): "FPS: n - x ms"; tên map, `(mapID - zoneID)`, "X-Y:";
"Time:" (nếu AutoScreen 9 bật); "Đang Di Chuyển Đến:" (AutoMap); "Tự Đánh: On", "Auto Hồi Sinh: On", "Auto Nhặt:
On", "Khóa: <tên>", "Đã Khóa Đổi Map"; bảng boss của AutoChatVip (`ep$$ceb`); thông tin mục tiêu quái (`gk$$clz`);
khối "Đệ Tử:" SM, TN, TL, HP, KI, SM, AR của đệ; rồi danh sách nhân vật (3.1). Màu ô nền đi qua `AutoGraphic.cfw`.

---

## 4. So sánh với mod của mình

### 4.1 Khác biệt về kiến trúc

| Mặt | MOD DP 250 | Mod của mình | Nhận xét |
|---|---|---|---|
| Nơi chỉnh | bảng nổi `fv` + menu phím `x` + phím tắt + lệnh chat, trong từng cửa sổ game | Control Manager: `ModCatalog` key, nhóm mod, hook `ModControl`/`ModFlags`/`ModOptions` (MODS.md 3-4) | Quy tắc 6 cấm phần bên trái; không port |
| Phạm vi lưu | 3 mức: tên nhân vật / toàn bộ / hành tinh, file nhị phân không phiên bản | nhóm mod trong `profiles.properties` (key=giá trị, có lịch sử 10 bản), RMS mod đồng bộ theo **id tài khoản** (`ModRms`), skill theo hành tinh `farmskill0..2` | Mình đã có "theo hành tinh"; khoá theo id tài khoản chắc hơn theo tên nhân vật |
| Reload | "bỏ ghi đè tài khoản, quay về toàn bộ" | "Áp dụng mod" gửi lại giá trị nhóm; trạng thái Khớp / Lệch | Mình thiếu tầng ghi đè riêng một tài khoản trên nhóm (MODS.md 3 đã để chỗ "chồng nhiều nhóm") |
| Vòng chạy | 5 đường (GameScr, GameCanvas, hẹn giờ 100 ms, hàng đợi luồng chính) | hook gọi từ vòng game (J2ME), một luồng | Bộ hẹn giờ theo tên là mẫu gọn; xem 4.3 |
| Lưu cài đặt lúc nào | nạp sau gói thông tin nhân vật | manager gửi `{"mod", ...}` khi tài khoản `IN_GAME` | tương đương |

### 4.2 Bảng tính năng hiển thị

| DP 250 | Mình đã có | Ghi chú |
|---|---|---|
| Danh sách nhân vật / boss trong khu (AutoScreen 0-4) | `view2` "Người và boss trong map" (`ModInfoOverlay.paintCharsInMap`), `view1` thông báo boss | DP lọc theo hành tinh, boss, đệ, bang và sắp xếp; `view2` chưa có lọc |
| Ẩn người chơi khác / Ẩn pet | `annguoi`; `xdh`, `anquai`, `anitem`, `fx` | DP không có ẩn quái / đồ rơi / hiệu ứng; mình rộng hơn. Ẩn pet riêng: chưa có |
| Hiển thị thời gian, FPS + ping | `uidebug` (FPS), `hud` mới (thanh, đồng hồ buff, minimap...) , `view7` đồng hồ hiệu ứng | Ping: chưa thấy trong HUD của mình |
| Thanh mục tiêu mới | `hud=1` (`HudTarget`) | tương đương |
| Ẩn Vàng / Ẩn Ngọc | không | mục đích che màn hình khi quay video; không giúp tiến trình |
| Font chữ lớn | không | chỉ cho danh sách nhân vật |
| FPS cố định 5-175 | `tg` "Tốc game" (độ trễ vòng game, `TaiptMod.gameSpeedDelay`) | cùng mục đích "nhẹ máy"; J2ME không có `targetFrameRate` |
| Mức đồ hoạ 0-5 | `xdh` "Xoá đồ hoạ" (bật/tắt) | DP có thang 6 mức |
| Ảnh nền | `bg`, `bgpath` (một file), `bgcolor` | DP PC xoay nhiều ảnh mỗi 60 s |
| Hue từng phần, theme UI, Mod Skin, fake nội tại | không | thuần mỹ quan |

### 4.3 Ý tưởng nâng cấp (theo MODS.md mục 0)

Đề xuất, xếp theo lợi ích cho người chơi:

1. **Lọc cho `view2`.** Thêm một key lựa chọn kiểu `view2filter`. Giá trị: Mọi người / Chỉ boss / Boss + Trái Đất /
   Boss + Namek / Boss + Xayda / Đệ tử / Không cùng bang. Sắp boss trước, rồi theo sức mạnh như `gl$$coa`. Đúng quy
   tắc 2 và 4: người chơi chọn "xem ai", là một setting. Thuần client. Không làm phần "bấm dòng để dịch chuyển tới
   nhân vật": quy tắc 6 cấm thao tác trong game, và dịch chuyển là ngoài cơ chế khi không có TDLT (MODS.md 2.9).
2. **Ẩn pet** gộp vào `annguoi` thành lựa chọn "Không ẩn / Ẩn người khác / Ẩn người khác và pet". Một việc một setting
   (quy tắc 4); giảm vẽ khi nhiều slot.
3. **`xdh` thành thang mức** thay cho bật/tắt, theo cách DP gắn ngưỡng ở từng chỗ vẽ. Thang chỉ gồm chi tiết vẽ mà
   chưa có key riêng: mức 1 bỏ chi tiết tile nền, mức 2 bỏ hiệu ứng nền / thời tiết, mức 3 vẽ ảnh nhỏ thay ảnh đầy đủ.
   Không đưa vào thang những gì `annguoi`, `anquai`, `anitem`, `fx` đã làm (quy tắc 4: một việc một setting). Cần đo
   FPS / CPU theo slot trước khi chốt (quy tắc 5, `Bench` đã có `bench.fps`).
4. **Ping trong HUD mới.** Đo bằng thời điểm gửi và nhận một gói client gốc vốn đã gửi định kỳ, không tạo gói mới
   (quy tắc 1). Chỉ hiện, không gửi thêm.
5. **`bgpath` nhận thư mục** và xoay ảnh mỗi N giây như `el$$ccw`. Tải ảnh từ link: không làm, vì là request ra
   ngoài (quy tắc 1: không gửi dữ liệu ra ngoài).
6. **Ghi đè theo tài khoản trên nhóm.** Một số giá trị (danh sách part, skill, danh sách nhặt) thuộc về tài khoản.
   Manager có thể thêm tầng "giá trị riêng của tài khoản", gộp sau giá trị nhóm, với nút "Bỏ ghi đè" giống "Reload
   Cài Đặt (Theo Toàn Bộ)" của DP. Khoá theo id tài khoản như `ModRms`, không theo tên nhân vật như DP.
7. **Bộ hẹn giờ theo tên trong hook.** Nếu hook có nhiều việc định kỳ rải rác, gom vào một bảng `Hashtable<tên,
   {chu kỳ, lần sau, việc}>` chạy mỗi tick bằng `System.currentTimeMillis()`. Đúng ràng buộc class version 49 /
   `Hashtable` / không lambda: dùng interface `Runnable`. Lợi ích: một chỗ để bật/tắt, đo, và log. Chỉ làm khi thật
   sự có nhiều bộ đếm trùng nhau (chưa kiểm hết hook).

Không port, và lý do:

- Bảng `fv`, menu phím `x`, phím tắt `[ ] a…x`, lệnh chat chặn trước khi gửi: quy tắc 6.
- Mod Skin, hue từng phần, theme UI, CustomBitmapFont, fake nội tại, Ẩn Vàng / Ngọc: mỹ quan, không làm người chơi
  nhanh hơn hay bớt thao tác (mục đích ở đầu mục 0). Fake nội tại còn hiển thị chỉ số sai cho chính người chơi.
- Tải ảnh Google Drive: request ra ngoài (quy tắc 1).
- Mở 3 URL mỗi ngày (`day_web`): quảng cáo, gửi truy cập ra ngoài.
- Lưu nhị phân không tên khoá, không phiên bản: mình đã có key=giá trị qua manager.

---

## 5. Còn chưa rõ

- Ai gọi `AutoSkin.Update` (`gp$$Update`).
- Ba khoá sắp của danh sách nhân vật (`gl.<>c.cnt/cnu/cnv` không có pseudocode).
- Vì sao "Ẩn Danh Sách Bang" chỉ thấy ở nhánh Xayda trong `gl$$coa`.
- Gói do phím `b`, `m`, `o` và do `gd.ckq` (ping) gửi.
- `bz.bgh(int)` chưa thấy dùng trong các lớp của phạm vi này nên chưa xác định là writeShort hay kiểu khác.
- `Data\Login\` (chuỗi trong `gk`): lớp nào ghi và định dạng gì; thuộc báo cáo đăng nhập / mạng.
