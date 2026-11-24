# 04. Đệ tử, hợp thể, chat, thông báo boss, thoát game, captcha và mọi kết nối ra ngoài (MOD DP 250)

Phạm vi: các class `er` (AutoDisciple), `ev` (AutoFusion), `en` (AutoChat), `ep`/`gu`/`gy` (AutoChatVip, BossNotice,
BossInfoView), `eq` (AutoClose), `em` (AutoCaptcha), `ls` (ProxySocket), phần chuỗi server của `lh` (ServerListScreen)
và mọi chỗ trong bản mod mở kết nối hay mở trình duyệt. Tên class là tên suy ra từ chuỗi (xem `00-tong-quan.md` mục 4),
không phải tên gốc chắc chắn.

Nguồn: `docs/source/moddp250-re/decompiled/*.c` (pseudocode Ghidra), `xref.json`, `dump.cs`, `class_strings.txt`, và
`GameAssembly.dll` của bản cài (đọc hằng số float trực tiếp). Mỗi kết luận gắn nhãn:

- **Quan sát**: đọc thẳng trong pseudocode hoặc dữ liệu, có ghi file và hàm.
- **Suy luận**: kết luận từ tên, chuỗi, offset hoặc từ đối chiếu với client J2ME của mình, chưa thấy trực tiếp.
- **Chưa rõ**: chưa đủ dữ liệu.

## 0. Những điều chung cần biết trước

### 0.1 Bộ hẹn giờ `if` (lặp lại một Action)

`if$$crl(key, float b, Action a)` lưu Action theo `key`, chu kỳ là `b / 1000` giây (hằng `DAT_1085b630` = 1000.0, đọc
từ `GameAssembly.dll`), so với `Time.unscaledTime`. Vậy mọi số truyền vào `crl` là **mili giây**. `if$$crm(key)` gỡ
Action. Quan sát: `decompiled/if.c`, hàm `if__crl`.

Hằng float hay gặp: `0x42c80000` = 100 ms, `0x447a0000` = 1000 ms, `0x44fa0000` = 2000 ms.

### 0.2 Tên hàm Service của bản mod, đối chiếu với client J2ME của mình

Map theo mã lệnh trong `new Message(cmd)` của `Service__lj.c` và `nro/net/Cmd.java` (Quan sát):

| Hàm mod | Cmd | Tên trong client của mình |
|---|---|---|
| `lj.dyo()` | | `Service.gI()` |
| `lj.eds(a, b)` | -103 `CHANGE_FLAG` | đổi cờ (`action`, `flagType`) |
| `lj.edu(a)` | -108 `PET_STATUS` | `petStatus` |
| `lj.edo()` | -107 `PET_INFO` | hỏi thông tin đệ |
| `lj.dzk(type, where, index, template)` | -43 `USE_ITEM` | `useItem` |
| `lj.edw(a)` | 125 `FUSION` | `funsion` |
| `lj.chat(text)` | 44 `CHAT_MAP` | chat khu vực |
| `lj.ecl(text)` | -71 `CHAT_THEGIOI_CLIENT` | chat thế giới |
| `lj.dzc(char)` | -85 `MOB_CAPCHA` | `mobCapcha(char)` |

Các offset Char hay dùng (Suy luận từ cách dùng): `be.th()` = `Char.myCharz()`, `be.ti()` = `Char.myPetz()`,
`+0x383` = `cFlag`, `+0xc0` = `isNhapThe` (đang hợp thể; `be$$zl` đặt nó bằng `type != 1`), `+0x104` = `charID`, `+0x150/0x154` = `cHP` (long),
`+0x168/0x16c` = `cHPFull`, `+0x270` = skill đang chọn, `+0x280` = túi đồ, `+0x226` = `me`, `+0x4d4/0x4d5` = cờ "là đệ
tử", pet `+0xdc` = trạng thái đệ, pet `+0xd0/0xd4` = `cPower`.

### 0.3 Tên ký hiệu IL2CPP bị gộp, đừng đọc nhầm

Ghidra đặt tên theo hàm thân giống nhau đầu tiên, nên nhiều lời gọi mang tên sai (Quan sát):

- `UnityEngine_AI_NavMesh_OnNavMeshPreUpdate___ctor(...)` thực ra là constructor của `System.Action`/delegate.
- `UnityEngine_TerrainUtils_TerrainTileCoord___ctor(...)` thực ra là constructor `KeyValuePair<int,int>`.
- `UnityEngine_SubsystemsImplementation_SubsystemWithProvider___ctor` là constructor `object` rỗng.
- `UnityEngine.Networking.DownloadHandler$$ReceiveData` trong xref của `Controller.bdh` nhiều khả năng là hàm thân trùng,
  **không phải** lời gọi web (Suy luận): trong toàn bộ `xref.json` không có lời gọi `UnityWebRequest`, `WWW` hay
  `HttpWebRequest` nào, nên không có đường nào để `DownloadHandler` nhận dữ liệu. Mọi lời gọi web thật đều qua
  `System.Net.WebClient` (mục 8, Quan sát).

### 0.4 Chỗ dữ liệu bị thiếu

`Controller.bdh` (`br$$bdh`, bộ xử lý mọi gói từ server) giải mã thất bại vì quá thời gian
(`Controller__br.c`: "decompile failed: ... timeout"). Mọi kết luận về điều `bdh` làm chỉ dựa vào `xref.json` (danh
sách hàm gọi và chuỗi), nên gắn nhãn Suy luận.

---

## 1. AutoDisciple (`er`): nhóm "Chức Năng Up Đệ"

### 1.1 Người chơi thấy gì

Menu "Chức Năng Up Đệ" (`er$$ccv`), theo thứ tự:

| Mục | Field | Ghi chú |
|---|---|---|
| Hiển Thị Thông Tin Đệ Tử | `er.iof` (+0x8) | |
| Đánh Khi Đệ Cần | `gn.jao` (AutoSkill +0xC, key `pet-request`) | thuộc AutoSkill |
| Tự Động Bật Cờ Đen (5 Phút Kể Từ Lúc Tắt) | `er.ioh` (+0x10) | |
| Tự Động Tắt Cờ Khi Bị Đánh | `er.iog` (+0xC) | |
| Tự Tách Hợp Thể | `er.ioi` (+0x14) | |
| Tự Buff Vào Bản Thân (Dành Cho Namếc) | `er.ioj` (+0x18) | |
| Cho Đệ Tấn Công (Cần Bật Thông Tin Đệ) | `er.iok` (+0x1C) | |
| Tự Động Xin Đậu | `ga` (AutoPean +0x8) | thuộc AutoPean |
| Cấu Hình Up Đệ (Mức 2 - Thấp), (Mức 5 - Siêu Thấp) | `hd(level)` | đổi mức đồ hoạ, báo "khởi động lại game" |
| FPS Up Đệ (30 FPS), (5 FPS) | `gw(fps)` | `Application.targetFrameRate` |
| Nhảy Tại Chỗ (Hỗ Trợ Up Đệ Kaioken) | `fz` (AutoMove) | thuộc AutoMove, xem file 02 |
| Nút skill cho skill mẫu 19 (Khiên năng lượng) và 8 (Tái tạo năng lượng) | `SkillButtonMenu` | gán auto dùng skill |

Quan sát: `AutoDisciple__er.c`, `er$$ccv`; `xref.json` cho `hd$$cqc`, `gw$$cqc`. Tên skill 19 và 8 lấy từ
`SkillNames.java` của mình.

### 1.2 Vòng lặp chung

`er$$bbo(1)`: nếu một trong 5 field `iof`, `iog`, `ioh`, `ioi`, `ioj` bật thì đăng ký `er.Auto` mỗi **100 ms**, tắt hết
thì gỡ. `iok` (Cho đệ tấn công) **không** nằm trong điều kiện: bật riêng nó thì vòng lặp không chạy (Quan sát). Sau khi đổi
toggle mà `iof` đang bật thì xoá chuỗi hiển thị `iou` và mốc `iot` (Quan sát).

Ba key static trong `er$$.cctor`: `auto-up-pet` là tên đăng ký vòng lặp ở bộ hẹn giờ (`er$$bbo` dùng nó với `crl`/`crm`);
`auto-drop-flag-pet` và `auto-flag-pet` được khai báo nhưng không thấy chỗ nào đọc (Quan sát: tìm offset static `+0x8`,
`+0xC` của `er` trong mọi file, chỉ có phép gán trong `.cctor`). Suy luận: tên dự phòng cho tính năng cờ chưa dùng.

`er.Auto` chạy các khối dưới đây theo thứ tự, mỗi khối có bộ đếm tick riêng (`ion`, `ioo`, `iop`), nên "mỗi 10 tick" là
khoảng 1 s.

### 1.3 Tự tắt cờ khi bị đánh (`iog`)

Điểm hook ghi nhận "bị đánh" là `er$$ceo(attacker, victim)`, được gọi từ:

- `be$$yd` (Char): khi một Char nhận lệnh đánh một Char khác. Quan sát.
- `bs$$bel`: khi quái đánh mình, gọi `ceo(null, me)`. Quan sát.
- `br$$bdh` (Controller): có trong xref. Suy luận (hàm này không giải mã được).

Điều kiện ghi nhận (Quan sát, `er$$ceo`): `iog` bật, mình đang có cờ (`cFlag != 0`), kẻ đánh là null hoặc đang có cờ,
và nạn nhân là chính mình (`victim.me`) hoặc đệ của mình (`victim` là đệ và `victim.charID == -me.charID`). Khi đó lưu
`iom = now` và đặt `iol = true`.

Trong `Auto` (Quan sát):

```
if iog && iol:
    if me.cFlag < 1: iol = false
    else every 10 ticks: Service.changeFlag(1, 0)   // -103, tắt cờ
```

### 1.4 Tự bật cờ đen 5 phút (`ioh`)

```
if ioh && me.cFlag == 0 && now - iom > 300000:
    iol = false
    every 10 ticks: Service.changeFlag(1, 8)        // cờ 8 = cờ đen
```

Quan sát: `er$$Auto`. Hằng 300 000 ms. Luôn bật **cờ 8**, không nhớ cờ trước đó. `iom` ban đầu là 0 nên vừa bật tính
năng mà đang không cờ thì bật cờ đen ngay (Suy luận từ giá trị khởi tạo).

### 1.5 Tự tách hợp thể (`ioi`)

Đang hợp thể (`me+0xc0`) thì mỗi 20 tick (khoảng 2 s) gọi `AutoFusion.cfe()` (dùng bông tai Porata, mục 2.2). Quan sát.

### 1.6 Tự buff vào bản thân cho Namếc (`ioj`)

Mỗi 50 tick (khoảng 5 s), tìm skill mẫu 7 (Trị thương) của mình (`be$$tp(me, 7)`):

- skill đó đang được chọn: đặt mốc dùng skill (`skill+0x28 = now`) rồi `AutoSkill.com(me)` gửi skill lên chính mình;
- chưa chọn: `GameScr.brq(skill)` chọn skill, đặt bộ đếm về 44 để 6 tick sau (khoảng 0,6 s) thử lại.

Quan sát: `er$$Auto`. Không kiểm HP trước khi buff: cứ 5 s buff một lần nếu skill hồi xong (Suy luận: việc chặn hồi
chiêu nằm trong `AutoSkill.com` hoặc ở server).

### 1.7 Cho đệ tấn công (`iok`)

Khi vòng lặp đang chạy và mình không hợp thể (Quan sát):

```
if iok:  if pet.status != 2: Service.petStatus(2)   // Tấn công
else:    if pet.status != 1: Service.petStatus(1)   // Bảo vệ
```

Không có giãn cách: trạng thái đệ chỉ đổi khi server gửi lại thông tin đệ, nên trong khoảng chờ đó gói -108 có thể đi
**mỗi 100 ms** (Suy luận). Đáng chú ý: tắt "Cho đệ tấn công" không có nghĩa là "để nguyên", mà là **ép đệ về Bảo vệ**.

### 1.8 Hiển thị thông tin đệ và việc hỏi -107

Cuối mỗi lần `Auto` chạy, không phụ thuộc toggle nào (Quan sát):

```
if now - NewPanel.lastPetInfo > 1000:
    NewPanel.lastPetInfo = now
    Service.petInfo()                               // -107
```

Mốc `NewPanel` static `+0x40` dùng chung với bảng đệ (`ii$$csl`, `ii$$csp`) để không hỏi trùng khi bảng mở (Suy luận).
Như vậy hễ bật bất kỳ tính năng nào trong 5 toggle, mod hỏi -107 khoảng **mỗi giây**. Thông tin hiện ở lớp phủ góc màn
hình "Đệ Tử: SM: ... TN: ... HP: ..." do `gk$$cly` vẽ, và chỉ vẽ khi `iof` bật (Quan sát: `gk$$cly` đọc `er.iof` rồi
mới vẽ dòng "Đệ Tử:").

### 1.9 Đánh khi đệ cần (AutoSkill, key `pet-request`)

- Bật mục này trong `gn$$bbo`: lưu skill đang chọn vào `AutoDisciple.iov` (+0x54). Quan sát.
- `be$$te` (Char nhận câu chat): câu chứa "Sao sư phụ không đánh đi?" và người nói là đệ (`+0x4d4` hoặc `+0x4d5`) thì
  đặt `AutoSkill.jap = true`. Quan sát.
- `gn$$con` (đăng ký qua delegate `gn$$coq` trong `gn$$bbo`, chu kỳ Chưa rõ):
  1. nếu skill đang chọn khác skill đã lưu thì chọn lại skill đã lưu;
  2. bỏ qua nếu skill là loại 3 hoặc đang hồi;
  3. duyệt `GameScr.vMob`, tính bình phương khoảng cách tới mình; phép so `<=` giữ giá trị lớn hơn, nên **chọn quái xa
     nhất** (Quan sát; có thể là lỗi của tác giả hoặc của decompiler);
  4. đặt quái đó làm mục tiêu; nếu `GameScr.bql` cho phép thì gửi một đòn (`AutoSkill.com`) và xoá cờ `jap`.

Một câu "Sao sư phụ không đánh đi?" dẫn tới đúng một đòn.

### 1.10 Hằng số

| Hằng | Giá trị | Ở đâu |
|---|---|---|
| Chu kỳ vòng lặp | 100 ms | `er$$bbo` |
| Tắt cờ, bật cờ: lặp gói | 10 tick (~1 s) | `er$$Auto` |
| Thời gian không bị đánh trước khi bật cờ | 300 000 ms | `er$$Auto` |
| Cờ bật lại | 8 (đen) | `er$$Auto` |
| Tách hợp thể | 20 tick (~2 s) | `er$$Auto` |
| Buff Namếc | 50 tick (~5 s), skill mẫu 7 | `er$$Auto` |
| Hỏi -107 | > 1000 ms | `er$$Auto` |
| Câu đệ gọi | "Sao sư phụ không đánh đi?" | `be$$te`, `be$$ut` |

---

## 2. AutoFusion (`ev`): "Auto Hợp Thể"

### 2.1 Người chơi thấy gì

| Mục | Field | Mặc định |
|---|---|---|
| Cho Đệ Về Nhà | `ipj` (+0xC) | bật |
| Tự Động Hợp Thể | `ipi` (+0x8) | tắt |
| Ẩn Hiệu Ứng HT | `ipl` (+0x14) | bật |
| Hợp Thể Theo HP | `ipk` (+0x10) | tắt |
| Hợp Thể Theo Thời Gian | `ipo` (+0x20) | tắt |
| Hợp Thể Khi HP Dưới | `ipn` (+0x1C, long) | 10 |
| Hợp Thể Khi %HP Dưới | `ipm` (+0x18) | 10 % |
| Hợp Thể Sau (Giây) kể từ lần tách gần nhất | `ipp` (+0x24) | 60 |
| Tách Hợp Thể Sau (Giây) kể từ lần hợp thể gần nhất | `ipq` (+0x28) | 60 |
| Lưu Cho Tài Khoản / Lưu Cho Toàn Bộ / Reload | | RMS `<tên>_auto_fusion` hoặc `auto_fusion` |

Quan sát: `AutoFusion__ev.c`, `ev$$ccv`, `ev$$.ctor`, `ev$$bbo`.

### 2.2 Dùng bông tai (`ev$$cfe`)

```
for item in me.arrItemBag:
    if item.template.id in (454, 921, 1884):        // các loại bông tai Porata
        lastUse = Time.unscaledTime
        Service.useItem(0, 1, item.indexUI, -1)      // -43
        return true
return false
```

Quan sát. Một lần dùng bông tai vừa hợp thể vừa tách, tuỳ trạng thái lúc đó.

### 2.3 Ba chế độ

- **Tự động hợp thể** (`ev$$cfm`, mỗi 2000 ms): chưa hợp thể thì `cfe()`. Quan sát.
- **Theo HP** (`ev$$cfh`, gọi mỗi frame từ `gk$$Update`): chưa hợp thể, đã qua 1 s từ lần dùng bông tai trước (hằng
  `DAT_1085b690` = 1.0), và `cHP < ipn` hoặc `cHP * 100 / cHPFull < ipm` thì `cfe()`. Quan sát.
- **Theo thời gian** (`ev$$cfl`, mỗi 1000 ms): chưa hợp thể và đã qua `ipp` giây từ lần dùng bông tai trước thì hợp
  thể; đang hợp thể và đã qua `ipq` giây thì tách. Quan sát. Mốc chung `lastUse` (+0x3C) nên hai chiều luân phiên.

### 2.4 Tách và cho đệ về nhà (`ev$$cfd`)

Gọi từ `gk$$cmc` ở nhánh mã `0x66` (Suy luận: phím `f` hoặc nút tắt trên màn hình). Hàm luôn dùng bông tai, nên bấm
khi chưa hợp thể thì thành **hợp thể**. Nếu trước đó đang hợp thể và dùng được bông tai (tức là vừa tách) và "Cho Đệ Về
Nhà" bật thì gửi thêm `petStatus(3)` (Về nhà). Quan sát.

### 2.5 Ẩn hiệu ứng hợp thể (`be$$zl`, tức `Char.setFusion`)

Bản mod sửa `Char.setFusion(type)` (Quan sát, `Char__be.c`, `be$$zl`):

```
if type in (4, 5) && this.me: Service.funsion(type)      // 125, luôn gửi
if !ipl && type in (4, 5): thêm hiệu ứng 34
if !ipl && type == 6:      thêm hiệu ứng 38
if this.me: ẩn panel, khoá phím
if ipl: tắt cờ vẽ hợp thể (+0x55a) và mở khoá phím
this.isNhapThe = (type != 1)
```

Điểm khác client của mình: khi `HideObjects.hideFusion` bật, `Char.setFusion` (`nro/model/Char.java:2140`) bỏ qua cả
khối, kể cả `Service.gI().funsion(fusion)`. Bản mod vẫn gửi gói 125 khi ẩn hiệu ứng. Xem mục 10.

---

## 3. AutoChat (`en`)

### 3.1 Người chơi thấy gì

| Mục | Field | Mặc định |
|---|---|---|
| Tự Động Chat Khu Vực | `imp` (+0x8) | tắt |
| Tự Động Chat Thế Giới | `imq` (+0xC) | tắt |
| Dùng Loa Liên Server Khi Chat Thế Giới | `imr` (+0x10) | tắt |
| Nội Dung Chat Khu Vực | `ims` (+0x14) | "Dũng Đẹp Trai" |
| Delay Chat Khu Vực (ms) | `imu` (+0x1C) | 5000 |
| Nội Dung Chat Thế Giới | `imt` (+0x18) | "Dũng Đẹp Trai" |
| Delay Chat Thế Giới (ms) | `imv` (+0x20) | 60000 |

Quan sát: `AutoChat__en.c`, `en$$.ctor`, `en$$bbo`.

### 3.2 Thuật toán

- Khu vực (`en$$cdm` đăng ký `en$$cdo`): chu kỳ `max(imu, 5000)` ms (hằng `DAT_1085b748` = 5000.0). Mỗi lần gửi
  `Service.chat("#" + n + "dp " + ims)`, `n` là bộ đếm tăng dần riêng của kênh khu vực. Quan sát.
- Thế giới (`en$$cdn` đăng ký `en$$cdp`): chu kỳ đúng `imv` ms, **không kẹp giá trị nhỏ nhất**. Nếu "Dùng Loa" tắt thì
  `Service.chatGlobal("#" + n + "dp " + imt)` (-71); nếu bật thì chỉ gửi `useItem(0, 1, -1, 1653)` (dùng item mẫu 1653,
  không gửi nội dung). Quan sát. Nội dung loa tới server bằng cách nào: Chưa rõ (Suy luận: server mở ô nhập sau khi dùng
  loa, mod không điền).

Tiền tố `#<số>dp ` làm mỗi câu khác nhau (lách bộ lọc câu trùng của server, Suy luận) và đánh dấu công khai người dùng mod
DP.

### 3.3 Bộ lọc chat đi kèm (`Info$$bxm`)

Mọi câu chat bong bóng và thông báo (`Info$$bxn`, gọi từ `be$$te`, `be$$ut`, `ds$$bye`, `ds$$byf`) đi qua
`Info$$bxm` (Quan sát):

1. bỏ dấu cách, chuyển chữ thường;
2. khi tham số bool thứ hai của `bxm` là false (chưa rõ đó là loại câu nào), câu bắt đầu bằng `#` mà **không** chứa
   `dp` thì ẩn (ẩn auto chat của mod khác, giữ auto chat của DP);
3. câu chứa một trong `modnro.pro`, `vangnick.com`, `shopngocrong.vn` (HashSet `AutoMenu+0x34`, nạp trong `gk$$.ctor`)
   thì ẩn.

Đây là bộ lọc quảng cáo của đối thủ, chỉ chạy trên máy người dùng, không gửi gì ra ngoài.

---

## 4. Thông báo boss: AutoChatVip (`ep`), BossNotice (`gu`), BossInfoView (`gy`)

### 4.1 Người chơi thấy gì

- Menu (`ep$$ccv`): "Thông Báo Boss [Status: ON/OFF]", "Lịch Sử Boss (Xem Trên Web)", rồi một nút cho mỗi nhóm boss
  đã ghi nhận.
- Lớp phủ trên màn hình: tối đa 5 dòng mới nhất, mỗi dòng "Tên boss - Map - Ns" (dưới 60 s) hoặc "Nm", đổi màu khi mình
  đang ở đúng map đó và thấy boss trong danh sách Char của map. Bấm vào dòng thì tự đi tới map đó (`AutoMap.cij`).
- Chọn một nhóm: danh sách boss trong nhóm (mới nhất trước), mỗi mục có "Boss", "Xuất hiện", "Map", "Người tiêu diệt",
  "Thời gian chết" và nút "Đến <map>".

Quan sát: `AutoChatVip__ep.c`, `BossNotice__gu.c`, `BossInfoView__gy.c`.

### 4.2 Nguồn dữ liệu và thuật toán

Điểm hook là `GameScr.chatVip(text)` (`df$$bur`): mọi dòng chữ chạy của server đi qua `ep$$ced(text)` trước khi vào
hàng đợi hiển thị gốc. Quan sát.

```
ced(text):
    if text.Contains("tiêu diệt"): ceh(text)        // tin boss chết
    elif text.StartsWith("BOSS"): ceg(text)         // tin boss xuất hiện
    if text.StartsWith("BOSS"):
        notices.Add(new BossNotice(text))           // lớp phủ
        if notices.Count > 5: notices.RemoveAt(0)
        đặt lại toạ độ: x = GameCanvas.w - 12, y = 42, 52, 62...
```

- `ceg`: bỏ "BOSS ", thay " vừa xuất hiện tại " và " appear at " bằng `|`, tách ra tên và map, tạo bản ghi
  `eo(name, map, appearTime = now)`, chèn lên đầu danh sách theo tên (`ino`) rồi gọi `cei` để xếp vào nhóm.
- `ceh`: thay ": Đã tiêu diệt được " bằng `|`, bỏ " mọi người đều ngưỡng mộ.", tách ra người giết và tên boss. Nếu chưa
  có bản ghi của boss đó thì tạo bản ghi mới chỉ có người giết và giờ chết; nếu có thì sửa bản ghi mới nhất: đặt người
  giết và giờ chết = now.
- `BossNotice` tra map id bằng cách so tên map với `TileMap.mapNames` (không thấy thì -1, không đi được).
- `cee`: không vẽ lớp phủ khi map id trong khoảng 85..91 (Suy luận: các map Ngọc Rồng Sao Đen hoặc map sự kiện).

Nhóm boss (`ep$$cei`, so tên chữ thường): Super Broly; Black Goku; "Pic - Poc - King Kong"; "Android 13-14-15";
"Android 19-20" (dr.kôrê, android 19); Cooler (cooler, cooler 2); "Fide Đại Ca" (1, 2, 3); "Xên Bọ Hung" (siêu bọ hung,
xên hoàn thiện, xên bọ hung, xên con...); "Tiểu Đội Bojack" (bujin, bido, zangya, kugo, bojack, siêu bojack); "Tiểu Đội
Sát Thủ" (số 1-4, tiểu đội trưởng). Tên khác giữ nguyên tên làm nhóm riêng.

Trạng thái bật/tắt lưu RMS `auto_chat_vip` (`ep$$cea`, `ep$$bbo` case 1). Dữ liệu boss chỉ nằm trong bộ nhớ, mất khi
thoát game (Quan sát: không thấy ghi file hay RMS).

### 4.3 "Lịch Sử Boss (Xem Trên Web)"

`ep$$bbo` case 5: `Application.OpenURL("https://service.dungpham.com.vn/thong-bao")`. Chỉ mở trình duyệt tới trang
cố định, **không** kèm tham số, không gửi dữ liệu boss lên. Quan sát. Trang web đó lấy dữ liệu từ đâu: Chưa rõ (không có
code nào trong client gửi tin boss ra ngoài).

---

## 5. AutoClose (`eq`): "Cài Đặt Thoát Game"

### 5.1 Người chơi thấy gì

| Mục | Field | Mặc định |
|---|---|---|
| Thoát Game Theo Sức Mạnh Đệ | `int[0]` | tắt |
| Thoát Game Theo Thời Gian Online | `int[1]` | tắt |
| Thoát Game Theo Mốc Thời Gian | `int[2]` | tắt |
| Thoát Game Khi Có Thông Báo Bảo Trì | `int[3]` | tắt |
| Sức Mạnh Đệ Tử Vượt | `inv` | 149 000 000 |
| Thời Gian Online (Phút) | `inu` | 180 |
| Mốc Giờ (theo 24h) | `inw` | 3 |
| Mốc Phút | `inx` | 20 |
| D/S ItemID ("ItemID-SL", cách nhau dấu phẩy) | `ioa` | `1868-100` |

Mảng bool có 10 ô nhưng chỉ 4 ô có trong menu. Quan sát: `AutoClose__eq.c`, `eq$$.ctor`, `eq$$ccv`.

### 5.2 Thuật toán (`eq$$Auto`, mỗi 1000 ms khi có ít nhất một ô bật)

```
if int[0] && me.havePet:
    if now - NewPanel.lastPetInfo > 3000: NewPanel.lastPetInfo = now; Service.petInfo()   // -107
    elif myPetz.cPower >= inv: Application.Quit()
if int[1] && AutoMenu.onlineMs + (now - AutoMenu.loginAt) > inu * 60000: Application.Quit()
if int[2] && Now.Hour == inw && Now.Minute >= inx: Application.Quit()
if int[3] && iny: Application.Quit()
```

- `AutoMenu.loginAt` (+0x68) được đặt trong `gk$$cmg` (chạy khi vào game). `onlineMs` (+0x60): chỗ ghi Chưa rõ.
- `iny` (bảo trì) bật trong `ds$$byf` (Suy luận: `InfoMe.addInfo`) khi một dòng thông báo chứa "Hệ thống sẽ bảo trì sau";
  `eq$$cem` xoá cờ này khi vào game. Quan sát.
- Mốc giờ dùng so bằng giờ: chỉ thoát trong đúng giờ đó, từ phút `inx` trở đi.
- **Thoát theo item: chỉ có UI.** `eq$$Auto` không đọc `ioa`, và không file nào khác đọc offset đó; `cel`/`cek` chỉ
  phân tích và in danh sách. Quan sát. Có thể là tính năng của bản trả phí hoặc chưa làm xong (Suy luận).
- `Application.Quit()` tắt hẳn client; không có tự mở lại trong client (launcher có mở lại hay không: Chưa rõ).

### 5.3 Ghi mốc khi thoát (`Main$$OnApplicationQuit`)

Khi thoát lúc đang trong game, bản mod ghi `now + 35000` ms: trên PC ghi vào file có đường dẫn ở `AutoMenu+0xC`, trên
điện thoại ghi RMS. Quan sát. Suy luận: đây là mốc "không đăng nhập lại trước 35 s" để tránh lỗi đăng nhập lại quá sớm
của server.

---

## 6. AutoCaptcha (`em`): "Tự Động Giải Captcha"

### 6.1 Người chơi thấy gì

Menu "Auto Captcha": "Tự Động Giải Captcha" (toggle `imj`, mặc định tắt) và ô "Key API:" với gợi ý "mua key api tại
dungpham.com.vn". Nhập key thì hiện "Thay Đổi Thành Công!". Menu chính còn có nút "Website Mua Captcha"
(`https://captchadp.com.vn/`). Quan sát: `AutoCaptcha__em.c`, `em$$ccv`, `em$$bbo`, `gk$$bbo`.

### 6.2 Lưu key

- Trên PC (`AutoMenu.izn` = nền tảng không phải Android/iPhone, đặt trong `gk$$.ctor`): key ghi thẳng, **chữ rõ**, vào
  `Data\keyAPI.ini` (`File.WriteAllText`), đọc lại khi vào game (`em$$ccx`, `File.ReadAllText`).
- Trên điện thoại: RMS `auto_captcha`.

Quan sát. Nội dung `Data\keyAPI.ini` của bản cài không được ghi ra tài liệu này.

### 6.3 Kích hoạt

- `em$$ccy`: toggle bật thì đăng ký `em$$cdg` mỗi 1000 ms.
- `em$$cdg`: nếu không phải trạng thái `jm+0x3c && jm+0x24` (Chưa rõ nghĩa), `GameScr+0x7c` khác null (Suy luận: đang có
  `mobCapcha`), không đang giải dở (`imh`), key không rỗng và **chứa dấu `-`** thì đặt `imh = true` và chạy `em$$cdh`
  trên thread nền (`iq$$cuc` tạo `Thread`, `IsBackground`).
- Ảnh captcha: `em$$cdc(sbyte[])` chép mảng byte vào `imi`; hàm gọi nó là `Controller.bdh` (theo xref). Suy luận: đó là
  byte ảnh trong gói `MOB_CAPCHA` (-85) mà client gốc dùng để vẽ `GameScr.imgCapcha`.

### 6.4 Thuật toán giải (`em$$cdh`), rút gọn

```
b64  = Base64(captchaImageBytes)
r    = Random.Next(50) + 50                              // 50..99
rsa.FromXmlString(PUBLIC_KEY)                            // modulus "ge+pd6iZ...", 1024 bit
form = { key: apiKey,
         data: Base64(rsa.Encrypt(UTF8(b64[0:r]))),      // chỉ 50..99 ký tự đầu được mã hoá
         captcha: b64[r:] }                              // phần còn lại gửi nguyên
url  = UTF8(hex(TripleDES_ECB_decrypt(key=MD5("ppu"), Base64("jeV98J62..."))))
resp = Encoding.Default(WebClient.UploadValues(url, form))   // POST
if !resp.StartsWith("true"): imh = false; return        // giây sau thử lại
rsa.FromXmlString(PRIVATE_KEY)                           // khoá riêng nằm sẵn trong client
answer = UTF8(rsa.Decrypt(Base64(resp[5:])))
Thread.Sleep(6500)
for ch in answer: Service.mobCapcha(ch); GameScr.capchaText += ch; Thread.Sleep(100)
imh = false
```

Quan sát: `em$$cdh`, `em$$cda`. Hằng: ngẫu nhiên 50..99, chờ 6500 ms (`0x1964`) trước khi gõ, 100 ms mỗi ký tự.

**URL bị giấu và đã giải được.** Chuỗi `jeV98J62uO2uxVNs...` giải bằng TripleDES-ECB (PKCS7) với khoá `MD5("ppu")`
(`4d36cf6c...`), ra chuỗi hex `687474703A2F2F...`, tức **`http://vietanhnd.site/captcha`**. Quan sát: giải lại bằng
`openssl enc -des-ede -d -K <MD5("ppu")>` trên máy, khớp đúng các bước của `em$$cda`. URL này không có trong
`class_strings.txt` vì bị mã hoá; tên miền khác tên miền bán key (`dungpham.com.vn`, `captchadp.com.vn`).

**Hai khoá RSA hard-code** (`em$$.cctor`, `em$$.ctor`): một khoá công khai (modulus bắt đầu `ge+pd6iZ`, 1024 bit) để mã
hoá yêu cầu, và một khoá **đầy đủ cả phần riêng** (`<D>`, `<P>`, `<Q>`..., modulus bắt đầu `se5cxtZl`, 1024 bit) để
giải câu trả lời. Ai có client cũng có khoá riêng này, nên lớp RSA chỉ là làm rối, không phải bảo mật (Suy luận).

Gói gửi lên server game là `MOB_CAPCHA` (-85) từng ký tự, đúng như người chơi gõ (Quan sát: `Service.dzc`).

### 6.5 Kiểm tra key, bản quyền

- Trong client chỉ có một điều kiện: key phải chứa `-`. Key đúng hay sai do server `vietanhnd.site` quyết (trả về bắt
  đầu bằng `true`). Quan sát.
- Không thấy kiểm tra bản quyền, HWID, hay gọi server bản quyền nào khác trong client (Quan sát: quét `xref.json` theo
  `WebClient`, `TcpClient.Connect`, `Dns`, `Process`, `Registry`, `GetCommandLineArgs`, `SystemInfo`, hàm mã hoá; chỉ
  có các chỗ liệt kê ở mục 8). Câu "Mua Phiên Bản Trả Phí Sẽ Có Nhiều Tính Năng" chỉ là chữ trong menu.

---

## 7. ProxySocket (`ls`) và danh sách server (`lh`)

### 7.1 Proxy

- Nguồn cấu hình: `AutoMenu+0x1C`, kiểu `in`, dựng bằng `in$$.ctor(string)` tách chuỗi theo `:` thành
  `type:host:port:user:pass`. Quan sát: `in.c`. Hàm dựng nó là `gk$$clw`, hàm này đọc `Environment.GetCommandLineArgs` và
  đường dẫn `Data\Login\..._sv`; phần đọc tham số nằm trong `FUN_103be23d` chưa giải mã. Suy luận: launcher `QLTK_NR.exe`
  truyền proxy (cột Proxy của `Data\data.ini`) cho từng cửa sổ qua tham số dòng lệnh.
- `ls$$efc(host, port)` (mở kết nối tới server game), Quan sát:

```
if proxy == null: connect thẳng
elif !(user/pass chứa "dml" | "ghs" | "gmr" | "jxs" | "qtf"): connect thẳng      // khoá nhà cung cấp
elif proxy.type == "http":
    connect(proxy.host, proxy.port)
    gửi "CONNECT host:port HTTP/1.1\r\nHost: host:port\r\n[Proxy-Authorization: Basic b64(user:pass)]\r\n\r\n"
    đọc 1024 byte; có "HTTP/1" và "200" thì AutoMenu.proxyOk = true, không thì Debug.Log rồi bỏ (không kết nối)
elif proxy.type == "socks5":
    bắt tay SOCKS5, xác thực user/pass (RFC 1929) nếu server đòi, CONNECT theo IPv4 hoặc tên miền
    lỗi thì Debug.Log rồi bỏ; thành công thì AutoMenu.proxyOk = true
mở 3 thread đọc, ghi, tải tài nguyên; gửi gói -27 (GET_SESSION_ID) như Session_ME gốc
```

Cụ thể điều kiện là: user chứa `dml`, hoặc pass chứa `dml`, hoặc user chứa `ghs`, hoặc pass chứa `gmr`, hoặc user
chứa `jxs`, hoặc pass chứa `qtf`. Proxy nào không khớp (proxy mua nơi khác, proxy không mật khẩu) thì client **lặng lẽ
kết nối thẳng bằng IP thật**, không báo gì (Quan sát). Suy luận: chỉ proxy bán ở `proxy.dungpham.com.vn` có user/pass mang
các chuỗi này.

### 7.2 Danh sách server và `server_extra.php`

- `lh$$.cctor` giải các chuỗi hex thành danh sách server chính thức: `dragon1..11.teamobi.com`, `dragonwar.teamobi.com`,
  `dragon.indonaga.com` và các IP tương ứng (`112.213.94.23`, `52.74.230.22`...). Quan sát.
- `http://112.213.94.23/mod/server_extra.php` chỉ được gán vào static `ServerListScreen+0x54` trong `.cctor`. Tìm đúng
  biểu thức `ServerListScreen_TypeInfo + 0x5c) + 0x54)` trong mọi file giải mã: chỉ có đúng phép gán đó. Chỗ nhắc
  `ServerListScreen` trong `Controller__br.c` (`br$$bdv`) là static `+0x58`, tức chuỗi danh sách server (chép từ `+0x40`
  trong `.cctor`, đọc ở `lh$$dxt`, `lh$$dxz`), không phải URL này. Ngoài ra toàn bộ `xref.json` không có
  `UnityWebRequest`, `WWW` hay `HttpWebRequest`, và hai chỗ dùng `WebClient` (captcha, ảnh nền) không đọc offset này, nên
  không có đường nào tải URL đó. Quan sát: **chuỗi có, không thấy code tải**. `112.213.94.23` là IP của server chính thức
  "Vũ trụ 1" trong chính danh sách đó, nên đây nhiều khả năng là chuỗi còn sót của client gốc, không phải server của tác
  giả mod (Suy luận).

---

## 8. Kết nối ra ngoài

### 8.1 Bảng đầy đủ

| # | Đích | Giao thức | Khi nào | Dữ liệu rời máy | Nhận về | Bằng chứng |
|---|---|---|---|---|---|---|
| 1 | `http://vietanhnd.site/captcha` (URL giấu) | HTTP POST, **không TLS** | Bật Tự Động Giải Captcha, có captcha, key có `-`; thử lại mỗi giây tới khi được | Key API (chữ rõ, trường `key`), toàn bộ ảnh captcha base64 (50..99 ký tự đầu mã hoá RSA, phần còn lại chữ rõ), IP của máy | `true` + đáp án mã hoá RSA | Quan sát, `em$$cdh` |
| 2 | Server game (teamobi/indonaga) | TCP, có thể qua proxy | Luôn | Gói game như client gốc | Gói game | Quan sát, `ls$$efc`, `lv$$ega` |
| 3 | Proxy do người dùng nhập | HTTP CONNECT / SOCKS5 | Có proxy và user/pass khớp chuỗi nhà cung cấp | User/pass proxy (HTTP: Basic base64, coi như chữ rõ), host:port server game | Kết nối chuyển tiếp | Quan sát, `ls$$efc` |
| 4 | `https://drive.google.com/uc?export=download&id=<id>` | HTTPS GET | Người dùng nhập "Link Drive" ở "Background Setting" | ID file người dùng nhập, IP | Ảnh nền, lưu RMS `background_image` | Quan sát, `el.ej$$ccq`, `el$$bbo` |
| 5 | Facebook, YouTube của tác giả, `https://dungpham.com.vn/` | Mở trình duyệt | **Tự động mỗi ngày một lần trên PC**, khi vào game (RMS `day_web` khác ngày trong năm) | Những gì trình duyệt gửi khi mở trang (IP, cookie của trình duyệt) | Trang web | Quan sát, `gk$$cmg` |
| 6 | `https://service.dungpham.com.vn/thong-bao` | Mở trình duyệt | Bấm "Lịch Sử Boss (Xem Trên Web)" | Như trên, không kèm tham số | Trang web | Quan sát, `ep$$bbo` |
| 7 | Google Docs hướng dẫn, `captchadp.com.vn`, `proxy.dungpham.com.vn`, FB, YouTube, `dungpham.com.vn` | Mở trình duyệt | Bấm nút trong menu mod | Như trên | Trang web | Quan sát, `gk$$bbo` |
| 8 | `ngocrongonline.com`, `ngocrongonline.com/matkhau`, `dragonball.indonaga.com/coda/?username=` | Mở trình duyệt | Nút của client gốc (đăng ký, quên mật khẩu, nạp) | Link nạp indonaga kèm tên tài khoản như client gốc | Trang web | Suy luận: chuỗi của client gốc trong `jd`, `kz`, `km$$drg`, `mo/mq/mr` |
| 9 | `http://112.213.94.23/mod/server_extra.php` | | **Không thấy gọi** | | | Quan sát, mục 7.2 |
| 10 | Dịch vụ Unity (Analytics, Crash Reporting, Performance Reporting) | | Chưa rõ | Chưa rõ | | Bản build có `UnityAnalyticsModule.dll`, `CrashReportingModule.dll`, `PerformanceReportingModule.dll`, `UnityConnectModule.dll` trong `ScriptingAssemblies.json`; có bật trong cấu hình dự án hay không cần đọc `globalgamemanagers` trong `data.unity3d`, chưa làm |

Ngoài bảng này không thấy kết nối nào khác:

- Ảnh chụp màn hình (`gk$$cmw`, `ScreenCapture.CaptureScreenshot`) chỉ lưu vào thư mục `CaptureScreen\DP*.png` cạnh game,
  không tải lên. Quan sát.
- `GUIUtility.systemCopyBuffer` (`bh$$bbo`) chỉ chép chữ vào clipboard. Quan sát.
- Launcher `QLTK_NR.exe`: metadata không có tham chiếu `System.Net`, `WebClient`, `HttpClient`, `Socket`; chỉ có
  `Process` và `user32` (`MoveWindow`, `SetWindowText`). Quan sát (quét chuỗi ASCII và UTF-16 của file .exe).

### 8.2 Rủi ro, nói thẳng

1. **Key API đi chữ rõ qua HTTP** tới một tên miền khác tên miền bán key. Ai nghe được đường truyền (Wi-Fi chung, ISP,
   proxy trung gian) lấy được key. Ảnh captcha gần như cũng đi chữ rõ.
2. **Ảnh captcha của tài khoản rời máy** tới bên thứ ba cùng IP người chơi. Không thấy tên tài khoản hay tên nhân vật đi
   kèm (Quan sát: form chỉ có `key`, `data`, `captcha`). Nhưng bên dịch vụ ghép được IP + thời điểm + key mua (gắn với
   người mua) với hoạt động trong game.
3. **Khoá riêng RSA nằm trong client** và URL chỉ bị làm rối bằng 3DES khoá cố định: lớp mã hoá không bảo vệ gì trước
   người có file game.
4. **Key lưu chữ rõ** trong `Data\keyAPI.ini`; tài khoản trong `Data\data.ini` chỉ là hex (đảo ngược được ngay, xem
   `00-tong-quan.md`). Ai đọc được thư mục game là có cả mật khẩu tài khoản lẫn key.
5. **Proxy bị khoá theo nhà cung cấp và rơi về kết nối thẳng không báo.** Người dùng tưởng đang đi proxy nhưng thực ra
   lộ IP thật; nhiều tài khoản cùng máy có thể bị server liên kết với nhau. HTTP proxy gửi user/pass dạng Basic.
6. **Tự mở trình duyệt mỗi ngày** tới 3 trang của tác giả (quảng cáo). Không gửi dữ liệu game, nhưng trình duyệt lộ IP
   và cookie cho các trang đó.
7. **Dấu vết công khai trong chat:** mọi câu auto chat có tiền tố `#<n>dp `, ai đọc chat cũng nhận ra người dùng mod DP.
8. **Gói tin dày bất thường:** -107 mỗi giây khi bật bất kỳ tính năng đệ nào (client gốc chỉ hỏi khi mở bảng đệ), -108
   có thể mỗi 100 ms khi chờ đổi trạng thái đệ, -103 mỗi giây khi chờ đổi cờ. Đây là dấu hiệu nhận diện client mod.
   Theo FEATURES.md E16 của mình, -107 còn huỷ giao dịch đang mở.
9. **Không có kiểm tra bản quyền** nào trong client để lo về backdoor bản quyền; điều này cũng nghĩa là không có gì
   ngăn bản sửa đổi của người khác dùng lại khoá và URL trên.

---

## 9. Điểm hook trong bản mod (tóm tắt)

| Hook | Chỗ gốc | Mục đích | Nhãn |
|---|---|---|---|
| `be$$yd` → `er$$ceo` | Char bắt đầu đánh Char khác | ghi "bị đánh" cho tắt cờ | Quan sát |
| `bs$$bel` → `er$$ceo` | quái đánh mình | như trên | Quan sát |
| `br$$bdh` → `er$$ceo`, `em$$cdc` | Controller xử lý gói | ghi bị đánh; lấy ảnh captcha | Suy luận (xref) |
| `be$$te` | Char nhận câu chat | phát hiện "Sao sư phụ không đánh đi?" | Quan sát |
| `be$$zl` | `Char.setFusion` | ẩn hiệu ứng hợp thể | Quan sát |
| `df$$bur` → `ep$$ced` | `GameScr.chatVip` | ghi tin boss | Quan sát |
| `ds$$byf` | dòng thông báo (`InfoMe.addInfo`) | cờ bảo trì | Quan sát |
| `Info$$bxn` → `Info$$bxm` | thêm câu chat/thông báo | lọc quảng cáo, lọc auto chat mod khác | Quan sát |
| `gk$$Update` → `ev$$cfh` | mỗi frame | hợp thể theo HP | Quan sát |
| `gk$$cmg` | vào game | nạp cài đặt, mốc online, mở web mỗi ngày | Quan sát |
| `ls$$efc` | mở socket server game | proxy | Quan sát |
| `Main$$OnApplicationQuit` | thoát | ghi mốc +35 s | Quan sát |

---

## 10. So với mod của mình và hướng nâng cấp

Ràng buộc: MODS.md mục 0 (không gửi dữ liệu ra ngoài, không gói tự chế, setting chỉ là lựa chọn của người chơi, mod tự
nhận biết hoàn cảnh, mọi chỉnh sửa từ Control Manager), FEATURES.md E16 (không hỏi -107 định kỳ) và E17 (captcha: dừng
auto, báo người dùng, không tự trả lời).

| Tính năng DP | Mod của mình | Đánh giá, đề xuất |
|---|---|---|
| Tự tắt cờ khi bị đánh | `flagoff`: máu tụt là tắt cờ | DP còn tính cả lúc **đệ bị đánh** và lúc bị một Char có cờ nhắm đánh (trước khi mất máu). Đề xuất: kiểm xem `flagoff` có phản ứng khi đệ bị đánh chưa; nếu chưa, thêm nguồn "đệ bị đánh" như một phần hành vi của `flagoff` (không thêm setting). |
| Bật cờ đen sau 5 phút | `flagon` + `flagonms` (bật lại đúng cờ trước đó, thời gian chỉnh được) | Của mình tốt hơn: không ép cờ 8. Giữ. |
| Tự tách hợp thể (2 s) | `petunfuse` (10 s một lần) | Giữ nhịp 10 s; DP thử mỗi 2 s chỉ thêm gói. |
| Auto hợp thể, theo HP, theo thời gian | `petfuse` (10 s) | Không thêm ô ngưỡng HP/giây (nguyên tắc 2, 4). Có thể cho `petfuse` tự quyết thêm một trường hợp: đang nguy hiểm (HP thấp, đang bị đánh) mà có Porata thì hợp thể ngay, bỏ qua nhịp 10 s. Cần benchmark (nguyên tắc 5) trước khi chốt. |
| Ẩn hiệu ứng HT vẫn gửi gói 125 | `fx`/`hideFusion` bỏ qua cả `Service.funsion` | **Nên sửa**: client gốc gửi `FUSION` (125) cho `me` khi nhận hợp thể 4/5, DP vẫn gửi khi ẩn hiệu ứng; mình bỏ gói này là lệch khỏi client gốc, chỉ riêng điều đó đã đủ lý do (nguyên tắc 3: không lộ client mod). Sửa `Char.setFusion` để luôn gửi `funsion(4/5)` khi `me`, chỉ bỏ phần hiệu ứng. Đo xem server phản ứng ra sao là việc thêm, không phải điều kiện để sửa. |
| Cho đệ tấn công (ép trạng thái mỗi 100 ms) | `petmode` (giữ nguyên/đi theo/bảo vệ/tấn công/về nhà), giãn 10 s | Của mình tốt hơn. Không chép việc ép Bảo vệ khi tắt. |
| Hiển thị thông tin đệ (hỏi -107 mỗi giây) | `PetInfoSource`, -107 tối đa 1 lần/5 phút (E16) | Không chép: trái E16 và huỷ giao dịch. |
| Đánh khi đệ cần | `petcall` / `petcallhit`, `petcallskill*` | Tương đương. DP chọn quái **xa nhất** (có thể là lỗi); nên kiểm `petcall` chọn quái gần nhất có thể đánh. |
| Buff Namếc mỗi 5 s | `ahsnm` (ngưỡng `ahsnmpct`); trong Tàn sát, `farmskill` dùng Trị thương khi HP < 70 % | Của mình tốt hơn (có điều kiện HP). |
| Cấu hình/FPS up đệ, nhảy Kaioken | đồ hoạ trong manager, `kok` | Đã có. |
| Thoát theo sức mạnh đệ | `petgoal` + `petgoalmode` (đổi trạng thái đệ thay vì tắt game) | Của mình hợp lý hơn; MODS.md 0.6 đã xoá `petgoalm`. Giữ. |
| Thoát theo giờ, theo thời gian online | lịch `onoff`/`offat`/`onat` ở manager | Có thể thêm "giới hạn phút chơi mỗi phiên" vào lịch của manager nếu người dùng muốn; đây là lựa chọn của người chơi nên hợp nguyên tắc 2. Không làm trong hook. |
| Thoát khi có thông báo bảo trì | `AutoLogin` chờ và thử lại khi bảo trì | MODS.md 0.6 đã bỏ hẹn giờ theo bảo trì. Không làm lại. |
| Thoát theo item | | DP chỉ có UI, không có logic. Bỏ qua. |
| Auto chat | `atc`, `atcmode`, `atctext` (nhiều câu), `atcdelay` (khu vực ≥ 5 s, thế giới ≥ 30 s) | Của mình tốt hơn: không gắn dấu, có kẹp kênh thế giới. Không chép tiền tố `#n`. |
| Lọc chat quảng cáo | | Có thể cân nhắc một setting "ẩn chat quảng cáo" (chỉ ẩn trên máy, không gửi gì). Ưu tiên thấp. |
| Thông báo boss, lớp phủ 5 dòng, bấm để đi | `view1`/`bossnotice`, `bosshunt` | Đề xuất ở 10.1. |
| Lịch sử boss trên web | | Không làm bản web (gửi ra ngoài). Làm bản cục bộ ở 10.1. |
| Auto captcha qua API | E17: dừng auto, báo người dùng | **Giữ E17.** Không giải captcha, cả qua dịch vụ ngoài lẫn giải cục bộ. |
| Proxy | | Không có kế hoạch. Nếu sau này làm: không khoá nhà cung cấp, không lặng lẽ kết nối thẳng khi proxy lỗi (dừng và báo), hiện trạng thái proxy trong manager. |
| Mở web quảng cáo mỗi ngày | | Không làm. |

### 10.1 Đề xuất cụ thể: lịch sử boss cục bộ trong Control Manager

Hook đã nhận `chatVip` cho `bossnotice`. Đề xuất (không thêm menu trong game, nguyên tắc 6):

1. Hook phân tích hai mẫu câu giống DP: "BOSS <tên> vừa xuất hiện tại <map>" (và bản tiếng Anh "appear at") và "<người>:
   Đã tiêu diệt được <boss> mọi người đều ngưỡng mộ.", gửi lên manager qua snapshot như các key hiện có.
2. Manager giữ lịch sử theo tài khoản và theo server (chỉ trên máy), nhóm theo họ boss; bảng nhóm của DP ở mục 4.2 dùng
   lại được.
3. Mỗi dòng: giờ xuất hiện, map, giờ chết, người giết; từ đó ước lượng chu kỳ xuất hiện của từng boss để báo trước.
4. Bấm một dòng thì dùng đường đi map sẵn có (`bosshunt` hoặc thao tác "Đi tới map…"), không thêm cách đi mới.

Tất cả nằm trên máy người dùng, không gửi dữ liệu ra ngoài, không gói tin mới.

### 10.2 Những gì không chép

- Hỏi -107 định kỳ, ép trạng thái đệ, gửi lại gói mỗi 100 ms tới khi server trả lời.
- Tiền tố `#n` trong auto chat; thế giới không kẹp delay.
- Gửi captcha hay bất kỳ dữ liệu game nào ra dịch vụ ngoài; khoá hay URL giấu trong client.
- Tự mở trình duyệt.
