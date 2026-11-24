# MOD DP 250: di chuyển map, khu, menu, đăng nhập và phiên kết nối

Phân tích bản "MOD DP 250" v2.5.0 (26/09/2026) của Dũng Phạm, bản Unity IL2CPP của client Ngọc Rồng Online, để
nâng cấp mod của mình. Phạm vi của tài liệu này: AutoMap (`fu`), AutoMenu (`gk`), LoginScr (`jd`), ServerListScreen
(`lh`), UserLoginManager (`hu`), Session_ME (`lv`), ProxySocket (`ls`), phần chống kẹt khi mất dữ liệu map, và các chỗ
GameScr / GameCanvas / Controller gọi vào chúng. Các tài liệu khác của cùng đợt phân tích lo phần đánh, đệ, mạng.

## Cách đọc

- Nguồn: pseudocode Ghidra ở `docs/source/moddp250-re/decompiled/<Tên>__<tên rối>.c`, khai báo ở `dump.cs`, chuỗi ở
  `class_strings.txt`, tham chiếu ở `xref.json`. Tên lớp như `AutoMap`, `Service` là tên suy ra từ chuỗi
  (`classmap.json`), không phải tên gốc.
- Dữ liệu đồ thị map nằm trong mảng tĩnh `<PrivateImplementationDetails>`. Ghidra không in nội dung các mảng này. Tôi
  đọc lại chúng từ `global-metadata.dat` của bản cài (offset lấy ở `dump.cs`) bằng một script tạm. Kết quả ở mục 1.3.
- Hằng số float (`DAT_1085b630` = 1000.0, `DAT_1085b560` = 0.0, `DAT_1085b74c` = 0.55, `DAT_1085b694` = 10.0) đọc
  thẳng từ `GameAssembly.dll`.
- Tên lệnh mạng: số lệnh lấy từ `Message___ctor` trong `Service__lj.c`, rồi đối chiếu với thân hàm cùng việc trong
  `src/dragonboy252/java/nro/net/Service.java` của mình. Bảng dùng trong tài liệu:

| Hàm DP (`lj$$`) | Lệnh | Hàm client gốc tương ứng |
|---|---|---|
| `eba` | 33 | `openMenu(npcId)` |
| `eaz` | 32 | `confirmMenu(npcId, select)` |
| `edn` | -91 | `requestMapSelect(index)` (chọn điểm đáp capsule) |
| `eaj` | -7 | `charMove()` |
| `eaf` | -23 | `requestChangeMap()` |
| `edb` | -33 | `getMapOffline()` |
| `dzk` | -43 | `useItem(type, where, index, template)` |
| `eah` | 21 | `requestChangeZone(zoneId, -1)` (`Cmd.ZONE_CHANGE`) |
| `eay` | 29 | `openUIZone()` |
| `ebq` | -15 | `returnTownFromDead()` |
| `ebo` | -20 | `pickItem(id)` |
| `ecf` | -28 / 10 | `requestMaptemplate(mapId)` |
| `ead` | (đăng nhập) | `login(acc, pass, version, userAo)` |
| `eau` | 7 | bán / cất đồ (`ITEM_SALE`), dùng ở Auto Sell Gold |

- Nhãn bằng chứng: **Quan sát** là đọc thẳng từ code. **Suy luận** là kết luận từ code nhưng còn một bước đoán.
  **Chưa rõ** là code bị cắt hoặc không tìm thấy chỗ dùng.

## 1. Auto Map (`fu`, khoá lưu `auto_map`)

### 1.1 Người chơi thấy gì

- Mục "Auto Map" trong menu chính của mod (phím `x`, `gk$$cme`). Menu đầu liệt kê 8 nhóm hành tinh: Trái Đất, Namếc,
  Xayda, Fide, Tương Lai, Cold, Khí Ga, Map Mới, và một mục "Cài Đặt" (`fu$$ccv`). Chọn nhóm thì hiện danh sách
  `[id]\n<tên map>`, chọn map thì bắt đầu đi (`fu$$bbo` case 1 và 2, gọi `fu$$cij`). Quan sát.
- "Cài Đặt Auto Map" (`fu$$bbo` case 3) có các ô sau. Mặc định lấy từ `fu$$.ctor`: `is(1)` là bật, `is()` là tắt.

| Nhãn | Trường | Mặc định | Được lưu | Tác dụng |
|---|---|---|---|---|
| Sử Dụng Capsule Đặc Biệt | `itp` (+0x18) | bật | có | cho phép dùng item 194 |
| Sử Dụng Capsule Thường | `ito` (+0x14) | bật | có | cho phép dùng item 193 |
| Qua Nhanh Map Tương Lai | `itq` (+0x1C) | tắt | có | bỏ màn tàu thời gian (mục 1.6) |
| Khóa Đổi Map | `itr` (+0x20) | tắt | không | chặn tự đổi map khi chạm mép map (mục 1.6) |
| Bỏ qua CMD sự kiện | `its` (+0x24) | bật | không | tự bấm mục "từ chối" của menu sự kiện (mục 1.6) |
| Delay Load Map: (ms) | `itv` (+0x30) | 1000 | có | chờ sau khi nạp map rồi mới đi bước kế (sàn 100 ms) |

- Lưu: "Lưu Cho Tài Khoản" ghi RMS khoá `<tên nhân vật>_auto_map` (`fu$$cif` nối `Char.bav()` với `"_"` và
  `"auto_map"`). "Lưu Cho Toàn Bộ" ghi khoá `auto_map`. "Reload Cài Đặt (Theo Toàn Bộ)" xoá khoá riêng rồi đọc khoá
  chung (`fu$$bbo` case 5, 6, 7). Dữ liệu ghi theo thứ tự: capsule đặc biệt, capsule thường, qua nhanh tương lai
  (mỗi ô 1 byte), rồi delay (int) (`fu$$cih`, `fu$$cii`). Quan sát. "Khóa Đổi Map" và "Bỏ qua CMD sự kiện" không nằm
  trong dữ liệu lưu, nên mỗi lần mở game đều về mặc định.
- Dòng trạng thái trên màn hình (`gk$$cly`): "Đang Di Chuyển Đến: <map>" khi đang đi, "Đã Khóa Đổi Map" khi bật khoá.
  Quan sát (chuỗi).
- Nơi khác gọi đi map: Auto Train / Goback (`gr$$cpi`), Thông Tin Boss (`gu$$cqc`, `ep$$bbo`), Auto Sell Gold
  (`gk.gj`, đi map 5), lệnh chat `gm<id>` (`gk$$cnj`). Quan sát (`xref.json`).

### 1.2 Mô hình đồ thị

`fu.ity` (+0x3C) là `Dictionary<int, List<fu.fe>>`: map id ra danh sách bước đi khỏi map đó. Mỗi bước là một lớp con
của `fu.fe` (trường `ish` là map đích), mỗi lớp có `Next()` thực hiện bước đó. Quan sát (`dump.cs` dòng 72405 trở
đi, các file `fu.*.c`).

| Lớp | Tạo bởi | Cách đi (`Next`) |
|---|---|---|
| `fg(đích)` | `cio(chuỗi)`: mỗi cặp kề nhau nối hai chiều | Tìm cổng (`TileMap` waypoint) có tên popup trùng tên map đích, rồi `ciz(cổng)` |
| `fi(đích, npc, chọn)` | `cip(từ, đích, npc, chọn)` | Tìm NPC (`GameScr.bsm`); không thấy thì xoá đường đang đi. Thấy thì dịch tới cạnh NPC (`ciw`), `openMenu(npc)`, `confirmMenu(npc, chọn)` |
| `fj(đích, npc, chọn, từ)` | động, cho đường tới Tương Lai | Như `fi`; không thấy NPC mà đang ở map "từ" thì **gỡ cạnh này khỏi đồ thị** rồi tính lại |
| `fk(đích, npc, chữ[])` | `ciq(từ, đích, npc, chữ[])` | Dịch tới NPC, `openMenu`; khi menu về (mục 1.5) tìm từ cuối lên mục có chữ đã chuẩn hoá nằm trong danh sách, rồi `confirmMenu(npc, vị trí)` |
| `fl(đích, tên)` | khi tìm đường có capsule | Chưa có danh sách điểm đáp: dùng item 194 rồi 193 (`cja`). Có danh sách: chọn dòng có tên kết thúc bằng tên map (riêng "Nhà...": dòng "Về nhà" / "Pulang" / đuôi "house" / "home"), gửi `requestMapSelect` |
| `fm(đích, x, y)` | `cir(từ, đích, x, y)`: thay cạnh cổng bằng cạnh này | Dịch tới toạ độ (x ± 5, y) rồi `requestChangeMap` (map thường) hoặc `getMapOffline` (map 0, 7, 14 hoặc `TileMap.emg()`) |

Chuẩn hoá chữ menu (`fu.fk$$chp`): bỏ `\n`, `\r`, `\b`, dấu cách, rồi viết thường. Một cạnh `fk` mang cả chữ tiếng
Việt, Anh và Indonesia, nên chạy được trên mọi bản ngôn ngữ của server và không phụ thuộc thứ tự mục trong menu.
Quan sát.

### 1.3 Dữ liệu đồ thị (đọc từ metadata)

Chuỗi cổng nối hai chiều (`cio`, `fu$$.ctor`):

```
[0,21] [1,47] [47,111] [2,24] [5,29] [7,22] [9,25] [13,33] [14,23] [16,26] [20,37] [39,21] [40,22] [41,23]
[109,105] [109,106] [106,107] [108,105] [3,27,28,29,30] [11,31,32,33,34] [17,35,36,37,38]
[109,108,107,110,106] [47,46] [46,45] [131,132,133] [42,0,1,2,3,4,5,6] [43,7,8,9,11,12,13,10]
[52,44,14,15,16,17,18,20,19] [53,58,59,60,61,62,55,56,54,57]
[68,69,70,71,72,64,65,63,66,67,73,74,75,76,77,81,82,83,79,80] [102,92,93,94,96,97,98,99,100,103]
[160,161,162,163] [156,157,158,159] [149,147,152,151,148] [155,166] [173,174,175]
```

Đi bộ tới toạ độ thay cho cổng (`cir`): 46 → 47 và 45 → 46, cùng điểm (100, 576). Đây là đường xuống từ Thần điện và
Tháp Karin, chỗ không có cổng thường. Quan sát.

Menu NPC theo vị trí (`cip`, dạng từ → đích qua NPC, chọn):

```
19→68 (12,1)  19→109 (12,0)  24→25 (10,0)  24→26 (10,1)  24→84 (10,2)  25→24 (11,0)  25→26 (11,1)
25→84 (11,2)  26→24 (12,0)  26→25 (12,1)  26→84 (12,2)  27→53 (25,0)  52→127 (44,0)  68→19 (12,0)
80→131 (60,0) 102→27 (38,1) 127→52 (44,2) 131→80 (60,1) 181→52 (44,0)
```

Menu NPC theo chữ (`ciq`, chữ VI / EN / ID):

| Từ → đích | NPC | Chữ được nhận |
|---|---|---|
| 45 → 48 | 19 | Đến Kaio / Go to Kaio / Pergi ke Kaio |
| 48 → 45 | 20 | Di chuyển, Về thần điện / Move, Go to the Palace of god / ... |
| 48 → 50 | 20 | Di chuyển, Thánh địa Kaio / Move, Kaio Realm |
| 50 → 48 | 44 | Đến Kaio |
| 50 → 154 | 44 | Đến hành tinh Bill / Go to Beerus planet |
| 154 → 50 | 55 | Về thánh địa Kaio |
| 154 → 155 | 44 | Đến hành tinh Ngục tù / Go to Prison |
| 155 → 154 | 44 | Đến hành tinh Bill |
| 5 → 153 | 13 | Nói chuyện, Về khu vực bang / Talk, Return to Clan area |
| 153 → 5 | 10 | Đảo Kame / Kame Island |
| 52 → 113 | 23 | Giải Siêu Hạng / Super Rank |
| 113 → 52 | 23 | Về Đại Hội Võ Thuật |
| 52 → 129 | 23 | Đại Hội Võ Thuật Lần thứ 23 |
| 129 → 52 | 23 | Về Đại Hội Võ Thuật |
| 153 → 165 | 47 | Khiêu chiến Boss, Miễn phí / Challenge Boss, Close |
| 153 → 156 | 47 | OK |
| 0 → 149 | 67 | OK, Đồng ý, Yes |
| 52 → 181 | 44 | Bình hút năng lượng, OK |
| 0, 7, 17 → 173 | 81 | Vùng đất băng giá Sự kiện Noel |

Cạnh động, dựng lại mỗi lần nạp map (`fu$$cig`, gọi từ `gk$$cmg`):

- 84 (Siêu thị) → trạm tàu của hành tinh mình (`giới tính + 24`) qua NPC 10, mục 0.
- Các map 85 → 91 (Ngọc rồng sao đen): cạnh "Về nhà" / "Home" / "House" về nhà (`giới tính + 21`) qua NPC 36, 30, 31,
  32... (một NPC cho mỗi map; danh sách bị cắt ở đoạn cuối hàm). Suy luận.
- 80 → 105 (Cold) chỉ mở khi `Char+0x10C` (nhiệm vụ) lớn hơn 30; trước đó các cạnh vào 80 / 105 bị gỡ
  (`fu.<>c$$chv`, `chx`). Quan sát.
- Ba cạnh `fj` 27, 28, 29 → 102 qua NPC 38, mục 1 (Bunma Tương Lai đứng ở một trong ba map). Quan sát.

Nhóm hiện trong menu (`itz`): Trái Đất `[42,21,0..6,27..30,42,24,46,47,45,48,50,53,58..62,55,56,54,57]`, Namếc
`[43,22,7..13,31..34,43,25]`, Xayda `[44,23,14..20,35..38,52,44,26,84,113,127,129]`, Fide (68..83, 131..133), Tương
Lai (102, 92..103), Cold (105..110), Khí Ga (147..152), Map Mới (153..166, 173..175, 181). Quan sát (metadata).

### 1.4 Tìm đường (`fu$$cis`)

Tìm theo chiều rộng trên trạng thái `fu.State(MapId, ItemUsed)`. Mỗi bước tính là một bước, không có trọng số.
Quan sát.

```
queue = [([start], used=false)]; seen = {}
while queue:
    path, used = dequeue
    m = path.last.ish
    if m == target: return path
    if (m, used) in seen: continue; seen.add((m, used))
    for e in ity[m]: enqueue(path + e, used)
    if allowCapsule:                       # tham số c
        for d in capsule.isp (trừ m):      # điểm đáp đã biết
            enqueue(path + fl(d, tên map d), true)
return null
```

Lưu ý: nhánh capsule không kiểm tra `used`, nên capsule có thể nằm ở bất kỳ bước nào, không chỉ ở map xuất phát.
Quan sát. Trong thực tế điểm đáp chỉ biết ở map đang đứng, nên hầu như chỉ bước đầu dùng được.

Danh sách điểm đáp (`fu.fn$$chq`, gọi qua `fu$$cjb` từ `Controller$$bdh` khi server gửi danh sách `MAP_TRASPORT`):

1. Luôn có nhà mình (`giới tính + 21`).
2. Chỉ nhận danh sách nếu nó chứa tên map 0, 7 hoặc 14 (Làng Aru, Mori, Kakarot), để chắc đây là danh sách capsule.
3. Mỗi dòng được ghép với `TileMap.mapNames` theo đuôi tên để ra id. Quan sát.
4. Biến `itt` (+0x28) bật thì bỏ dòng có chữ "chỗ cũ". Không thấy ô cài đặt nào gán `itt`. Chưa rõ.

### 1.5 Vòng đi (`fu$$cij`, coroutine `fu.ft$$MoveNext`)

Bắt đầu (`cij`):

- Đích 21, 22, 23 được đổi thành nhà của chính nhân vật (`giới tính + 21`). Quan sát.
- Đang ở đích hoặc đang đi tới đích đó thì bỏ qua.
- Gọi từ luồng khác luồng chính thì đẩy về luồng chính (`es$$ceq`).
- Đang có chuyến khác thì dừng chuyến đó (gọi lại lần hai là huỷ). Quan sát.

Mỗi vòng (trạng thái 0 và 7 của coroutine), khi chưa tới đích:

1. Quá hạn thì báo "Đã Hủy Tìm Đường Do Quá 180 Giây Không Thể Đến Đích" và dừng. **Code so với 120 000 ms**, không
   phải 180 s: câu báo và hằng số lệch nhau. Quan sát.
2. Xoá mục tiêu đang đánh: `Char+0x3B4` (danh sách), `Char+0x3DC`, `GameScr+0xF0`, cờ `GameScr+0x234`.
3. Chờ cho đủ `max(100, Delay Load Map)` ms tính từ lúc nạp map. Mốc nạp map là `fu.iue` (+0x50), ghi ở
   `Controller` khi nhận thông tin map (`Controller__br.c` dòng 5696). Quan sát.
4. Cờ `iuc` (+0x49) bật (ghi ở cùng chỗ trong `Controller`, nghĩa là map đang nạp) thì chờ thêm một nhịp delay.
   Chỗ tắt cờ: Chưa rõ.
5. Đang có hộp thoại kiểu `nb` (tàu tương lai) thì chờ.
6. Nhân vật chết (`Char+0x546`):
   - `AutoMenu$$cnr()` đúng thì chờ. Hàm này đúng khi `Char+0x561` bật, hoặc khi chưa qua 500 ms từ mốc
     `Char+0x60`, hoặc khi chưa qua 3 000 ms từ lúc nạp map. Hàm không đọc cờ Auto Hồi Sinh (`gk.izq`). Ý nghĩa
     của `Char+0x561` và `Char+0x60`: Chưa rõ.
   - Ngược lại thì gửi `returnTownFromDead`, xoá đường và điểm đáp, chờ 1 s. Quan sát.
7. Đang ở nhà mình và tới giờ (mốc `Time.time + 0.55`) thì gửi `pickItem(-1)` rồi chờ 0,5 s. Quan sát. Đây là hành vi
   **không có ở client gốc** (mục 7).
8. Chưa có đường thì tính đường (xem bên dưới).
9. Không ra đường thì báo "Không Tìm Thấy Đường Đi!!!". Nếu đích là map Tương Lai (`iuh` = 92..103) thì dựng lại ba
   cạnh `fj` 27/28/29 → 102. Dừng chuyến (không tự thử lại). Quan sát.
10. Tìm map đang đứng trong đường, lấy bước kế, gọi `Next()`. Map đang đứng không có trong đường thì xoá đường để tính
    lại.
11. Chờ tối đa 10 × 0,1 s. Trong lúc chờ, nếu `cho()` báo bước cần làm lại (với `fk`: menu NPC vừa về) thì gọi lại
    `Next()` và đếm lại từ đầu. Hết 1 s vẫn ở map cũ thì quay về bước 3, nghĩa là cứ khoảng `delay + 1 s` thì thử lại
    bước hiện tại.

Chọn đường có hay không có capsule (khúc giữa của `MoveNext`):

```
if !capThường && !capĐặcBiệt:  path = cis(cur, target, noCapsule)
else:
    walk = civ() ? null : cis(cur, target, noCapsule)     # civ: đang ở map 85..91
    if civ() || walk == null || walk.Count > 3:           # đường bộ quá 2 bước
        if chưa có điểm đáp && thử < 5:
            dùng 194 nếu bật và có, không thì 193; chờ 0,2 s
            chờ tối đa 10 × 0,1 s cho danh sách về
        path = cis(cur, target, withCapsule) ?? walk
    else: path = walk
```

`walk.Count` đếm cả map xuất phát, nên "> 3" nghĩa là từ 3 bước đi bộ trở lên. Quan sát.

Kết thúc (`fu.ft$$cib`): đặt đích về -1, đóng `Panel` đang mở. Quan sát.

### 1.6 Các bước di chuyển và tuỳ chọn phụ

- **Dịch chuyển (`fu$$ciw`)**: không đi bộ. Code gán thẳng `Char.cx`, `Char.cy` rồi gửi `charMove`. Nếu x hoặc y lệch từ
  50 px trở lên thì gửi ba gói: (x, y), (x, y + 1), (x, y). Nếu cờ `GameScr+0x235` bật thì chỉ
  gửi một gói. Trước đó code tắt `Char+0x54F` và xoá mục tiêu. Quan sát.
- **Tới cổng (`fu$$ciz`)**:
  - Cổng sát mép trái (maxX < 60) thì đứng ở `maxX - rand(5, 7)`.
  - Cổng sát mép phải thì đứng ở `minX + rand(5, 7)`.
  - Ngoài ra đứng giữa cổng, lệch `rand(-5, 5)`.
  - y lấy mặt đất dưới popup (`ciy`: dò `TileMap.eng` theo bước 24 px, tối đa 30 lần), không vượt maxY.
  - Sau khi dịch: `requestChangeMap`, hoặc `getMapOffline` khi cổng là cổng offline hay map hiện tại là map offline.
  - Quan sát.
- **Tới NPC**: dịch tới (x của NPC + rand(-5, 5), mặt đất ở y - 10) rồi mở menu. Quan sát (`fu.fi$$Next`).
- **Menu NPC về**: `GameScr` (dòng 7860 và 11645 của `GameScr__df.c`) chép mảng chữ của menu vào `fu.itm` (+0xC) trước
  khi dựng `Menu` (lệnh 0x2B31). `fk` đọc mảng đó. Quan sát.
- **Phím tắt `j` / `k` / `l`** (`gk$$cmc` gọi `fu$$ciu` 0 / 2 / 1): sang cổng trái / giữa / phải.
  - Trái: cổng có maxX (+0xC) < 100, chọn cổng có maxY lớn nhất. Phải: cổng có minX (+0x8) ≥ chiều rộng map - 100. Không có cổng thì dịch tới
    x = 60 hoặc rộng - 60.
  - Giữa: cổng giữa map. Riêng ở map 85..91, phím giữa tìm NPC mẫu 30..36 hoặc vật phẩm mẫu 372..378 (ngọc rồng sao
    đen) để tới đó.
  - Quan sát.
- **Khóa Đổi Map**: `fu$$cil()` đúng khi đang có chuyến đi hoặc khi khoá bật.
  - `Char` (dòng 2863 và 19193 của `Char__be.c`) chỉ tự gửi `charMove` + `requestChangeMap` lúc chạm mép map khi
    `cil()` sai.
  - Bấm popup cổng (`nc$$bbo`) cũng bị chặn khi khoá bật.
  - Tác dụng: đứng train sát mép không bị đẩy sang map khác, và trong lúc auto map client không tự đổi map ngoài kế
    hoạch.
  - Quan sát.
- **Qua Nhanh Map Tương Lai**: khi màn tàu thời gian (`nb`, ảnh `myTexture2dfutherShip.png`) mở, nếu ô này bật thì
  gọi `GameCanvas.bnc()` (đóng hộp thoại) ngay. Quan sát (`nb.c` dòng 166).
- **Bỏ qua CMD sự kiện**: khi `Menu$$cxr` mở menu, mục nào có chữ (đã chuẩn hoá) thuộc tập `iud` thì được bấm luôn
  (`GameCanvas.bmh(-5)`). Tập `iud` gồm "Từ chối nhận kẹo" / "Refuse candy" / "Tolak permen" và "Chúc mừng Giáng
  sinh" / "Merry Christmas" (`fu$$cin`). Tác dụng: lời mời sự kiện của NPC không chặn đường đi. Quan sát (`bq$$bcs`,
  `Menu.c` dòng 1663).

### 1.7 Điểm móc vào vòng game

| Nơi gọi | Việc |
|---|---|
| `Controller` (nhận thông tin map) | ghi `fu.iue = now`, bật `fu.iuc`, xoá bảng của AutoTrain |
| `Controller$$bdh` | chuyển danh sách điểm đáp capsule cho `fu$$cjb` |
| `Controller$$bdw` → `gk$$cmg` → `fu$$cig` | dựng lại cạnh động mỗi lần vào map |
| `GameScr` (dựng menu NPC) | chép chữ menu vào `fu.itm` |
| `Char` (chạm mép), `nc$$bbo` (bấm cổng) | hỏi `fu$$cil` trước khi đổi map |
| `Menu$$cxr` | tự bấm mục sự kiện |
| `nb` (tàu tương lai) | bỏ màn khi "Qua Nhanh" bật |
| `Main.StartCoroutine` | chạy `fu.ft` |

`Main$$Start` đặt `Time.timeScale` = 2,5 trên PC và 2,0 trên điện thoại (`Main.c` dòng 120 trở đi). Mọi chờ trong
coroutine dùng `WaitForSecondsRealtime`, nên các delay ở trên là giây thật. Riêng mốc nhặt ở nhà dùng `Time.time`
(thời gian game đã nhân tốc), nên 0,55 s thành khoảng 0,22 s thật trên PC. Quan sát (giá trị), Suy luận (tác dụng).

## 2. AutoMenu (`gk`): menu chính, phím tắt, khoá mục tiêu

### 2.1 Menu chính (`gk$$cme`, mở bằng phím `x` hoặc `GameScr$$brx`)

Các mục: Auto Map, Auto Skill, Auto Train, Auto Nhặt, Auto Item, Thông Tin Boss, Auto Up Đệ, Auto Chat, Auto Hợp Thể,
Auto Di Chuyển, Auto Cộng Chỉ Số, Auto Đậu Thần, "Auto Login [Status: ON/OFF]", Tự Động Tắt Game, Cài Đặt / Loại Bỏ
Background, Mod Skin, Cài Đặt Hiển Thị, Cài Đặt Mục Tiêu, Cài Đặt FPS, Cài Đặt Đồ Họa, Hướng Dẫn Sử Dụng (mở Google
Docs), Thông Tin Phiên Bản (menu link Facebook / YouTube / website / "Mua Captcha" / "Mua Proxy" và dòng "Mua Phiên
Bản Trả Phí Sẽ Có Nhiều Tính Năng Hơn"). Quan sát.

"Auto Sell Gold" có xử lý (`gk$$bbo` case 3) nhưng không nằm trong menu chính của bản này. Chưa rõ cách bật.

### 2.2 Khoá chuỗi trong `gk$$.cctor`

| Trường tĩnh | Giá trị | Chỗ dùng |
|---|---|---|
| +4 | `auto-revival` | tên lịch chạy của Auto Hồi Sinh (`if$$crl`, chu kỳ 100 ms), phím `e` |
| +8 | `auto-focus` | tên lịch chạy của Khóa Mục Tiêu (100 ms) |
| +0xC | `auto-zone` | không thấy chỗ đọc. Chưa rõ |
| +0x10 | `auto-chat-vip` | không thấy chỗ đọc. Chưa rõ |
| +0x14, +0x18 | `2.5.0`, `(26/09/2026)` | hiện trong "Thông Tin Phiên Bản" |
| +0x1C, +0x20 | tên mod, `https://dungpham.com.vn/` | hiện thông tin |

`if` là bộ hẹn giờ theo tên: `crl(tên, ms, việc)` đặt việc lặp lại, `crm(tên)` gỡ. Quan sát (`gk$$cmc`,
`gk$$cnk`). Không có khái niệm "theo tài khoản" ở các khoá này: chúng là tên việc trong bộ hẹn giờ, không phải khoá lưu.

### 2.3 Phím tắt (`gk$$cmc`, gọi từ `gs$$cpy/cpz` và `GameScr$$bcq`)

Bảng phím ở `gk$$.ctor` (danh sách `gs`): `j k l m s v c a f e h g u n i z - =`. Các phím thuộc phạm vi tài liệu này:

| Phím | Việc |
|---|---|
| `[` / `]` | `requestChangeZone(khu - 1)` / `(khu + 1)` |
| `g` | đang ở map 85..91: xin lại đúng khu đang đứng; ở map khác: mời giao dịch người đang chọn (`GIAO_DICH`) |
| `j` / `k` / `l` | sang cổng trái / giữa / phải (mục 1.6) |
| `m` | `openUIZone` (mở danh sách khu) |
| `e` | bật / tắt Auto Hồi Sinh (`izq`, lịch `auto-revival` 100 ms) |
| `i` | Khóa Mục Tiêu theo charID (`gk$$cmc` case 0x69, `bfh`, `cnk`, `cns`) |
| `o` | ở map 5: mở menu Auto Sell Gold |
| `x` | menu chính |

Quan sát. Thân hàm lặp của Auto Hồi Sinh (`gk.<>c$$clj`) không được Ghidra xuất ra. Chưa rõ nó gửi gói gì.

### 2.3b Lệnh chat ẩn (`gk$$cnj @ 103c38b0`, gọi từ `GameScr$$bfh` trước khi gửi chat)

Không có trong menu. Gõ vào ô chat thì mod chặn lại, không gửi lên server. Quan sát cho tên lệnh và lời gọi; nghĩa gói
ghi theo `Cmd.java` của client J2ME.

| Lệnh | Việc | Ghi chú |
|---|---|---|
| `ts` | bật Tàn sát | |
| `tsa` | đánh dấu mọi loại quái trong map vào danh sách Tàn sát | |
| `tsi<id>` | chỉ đánh quái template `<id>` ("Không tìm thấy quái có ID: …") | |
| `tts`, `gb`, `tgb` | bật/tắt Tàn sát, Goback (chụp vị trí) | thân `tts`/`tgb` chưa đọc hết |
| `ak` | bật/tắt Tự đánh (AutoSkill) | |
| `pick` | `pickItem(-1)` (gói `-20`) | |
| `k<n>` | đổi sang khu `<n>` (gói `21`) | |
| `gm<n>` | AutoMap đi tới map `<n>` | |
| `s<n>` | tốc chạy (`Char+0x118`, mặc định 8) | xem 2.5 |
| `goto_<x>_<y>` | gán thẳng toạ độ nhân vật rồi gửi `charMove`: dịch chuyển tới toạ độ bất kỳ | |
| `cheat<f>` / `cheatf<f>` | `Time.timeScale = f` (hoặc f chia một hằng): tăng tốc toàn bộ client, báo "Cheat: …" | |
| `sfn` | bật/tắt cờ `Service+0x29`: `Service$$ede` (gửi `FINISH_LOADMAP`, `-39`) không gửi nữa | Suy luận: không báo server đã nạp xong map |
| `fn` | tự dựng và gửi gói `-39` qua `ProxySocket` | đi cặp với `sfn`, gửi "nạp xong map" lúc mình chọn |
| `protect` | `Service$$dzh(9)` = gói `-45` (`SKILL_NOT_FOCUS`) kiểu 9 | Chưa rõ kiểu 9 là skill nào |
| `td_<id>` | gói `-118` (`THACHDAU`): thách đấu nhân vật `<id>` | |
| `fake<tên>` | ghi đè `Char+0x1fc` của mình (Suy luận: tên hiển thị) | chỉ phía client |
| `gx…` | có nhánh so chuỗi nhưng thân không thấy trong pseudocode | Chưa rõ |

Không có lệnh hay khoá nào bật "đổi khu khi hết quái". Hằng `auto-zone` (mục 2.2) chỉ được gán trong `gk$$.cctor`,
không có chỗ đọc. Gói đổi khu (`Service$$eah`, `21`) chỉ được gọi từ:
- phím `[` `]` `g` (`gk$$cmc`) và lệnh `k<n>` (`gk$$cnj`);
- Goback (`gr$$cpi`);
- danh sách khu của game (`df$$bue/bum`, `ii$$ctp/ctq`, `km$$ctq`);
- xin lại khu khi nạp map bị kẹt (`ls$$efi`).

Kết luận: bản 2.5.0 **không có** tự đổi khu khi hết quái. Dòng "Mua Phiên Bản Trả Phí Sẽ Có Nhiều Tính Năng Hơn" cho
thấy bản trả phí có thể có thêm, nhưng code của tính năng đó không nằm trong bản này.

### 2.4 Khóa mục tiêu theo charID (`gk$$bfh`, `gk$$cns`)

1. Hộp nhập "Nhập CharID Của Nhân Vật Cần Khóa".
2. Số hợp lệ thì lưu vào `gk.izu` (+0x54), bật `izt` (+0x50), báo "Đã Khóa: <id>".
3. Đặt lịch `auto-focus` 100 ms. Mỗi lần chạy, `cns` tìm trong `GameScr.vCharInMap` người có `charID` bằng id đã khoá
   (bỏ qua người đang ẩn hay chết), rồi gán `Char.charFocus` cho người đó và xoá các mục tiêu khác
   (`+0x2B8`, `+0x2C4`, `+0x2CC`).
4. Số sai thì báo "ID Của Nhân Vật Không Hợp Lệ, Vui Lòng Nhập Lại!".

Quan sát. Đây là thao tác chọn mục tiêu phía client, không gửi gói riêng.

### 2.5 Tốc chạy

- `gk$$Update` gán mỗi khung hình `Char+0x118 = gk.izs` (mặc định 8, `gk$$.ctor`). Quan sát.
- Lệnh chat `s<n>` đổi `izs` và báo "Tốc độ di chuyển: n". Quan sát.
- `Char+0x118` nhiều khả năng là `cspeed` (client gốc mặc định 4). Suy luận. Nếu đúng, mod ép tốc chạy 8 ở mọi lúc,
  gấp đôi tốc server.

## 3. Tự đăng nhập (Auto Login) và giữ phiên

### 3.1 Nguồn tài khoản

- Bộ quản lý `QLTK_NR.exe` (.NET, cùng thư mục cài) có bảng tài khoản với các cột user, password, server, proxy, lưu ở
  `Data\data.ini`. Nó có hàm `StringToHex` / `HexToString` và chạy `ModDP250.exe`. Quan sát (chuỗi trong
  `QLTK_NR.exe`).
- Trong game, `gk$$clw` đọc `Environment.GetCommandLineArgs()`, viết hoa, giải hex (`gk$$clv`), tách chuỗi, parse số,
  và dựng chuỗi đường dẫn `Data\Login\...` (với `"."` thay bằng `"_"` và đuôi `_sv<server>`, `gk$$clx`). Quan sát
  (danh sách gọi trong `xref.json`).
- Thân hàm sau đoạn đầu bị Ghidra cắt (`FUN_103be23d`). Vì vậy chưa thấy trực tiếp các bước gán acc, pass, server
  (`gk.izg`, +0x20, mặc định 5) và cấu hình proxy (`gk.izf`, +0x1C, kiểu `in`). Kết luận "bộ quản lý truyền
  acc / pass / server / proxy dạng hex qua dòng lệnh" là Suy luận mạnh.
- Đoạn đầu `clw` chọn một trong bốn chuỗi base64 của lớp `im` (bản điện thoại) hoặc `il` (bản PC) theo
  `jj+0x18 - 1`, giải base64 rồi `dl$$bwl`. Các chuỗi này là ảnh PNG (bắt đầu `iVBORw0KGgo`, `il.c` dòng 28), có lẽ là
  ảnh nền. Suy luận.

### 3.2 Danh sách tài khoản trong game: User Manager (`hu`)

- Nút "Auto Manager" ở màn đăng nhập (`jd$$.ctor`) mở danh sách "User Manager" (`hu$$cqr`). Mỗi dòng ghi
  "Máy chủ N sao: <acc>" (`hu$$cqa`). Bấm dòng thì có menu "Đăng Nhập" / "Xóa" (`hu$$cqc`).
- Mỗi lần người chơi đăng nhập tay, cặp (acc, pass) được thêm vào danh sách nếu chưa có (`hu$$cqu`, gọi từ
  `jd$$bbo`).
- Lưu RMS khoá `user_login`: số dòng, rồi mỗi dòng [byte server][UTF acc][UTF pass]. **Mật khẩu lưu dạng rõ.**
  Quan sát (`hu$$cqt`, `hu$$cqs`).
- "Đăng Nhập" (`hu$$bbo` case 1 và coroutine `hu.ht`):
  1. Ghi `acc` / `pass` vào RMS.
  2. Chờ màn server có dữ liệu (`ServerListScreen+0xB0`), kiểm tra 0,1 s một lần.
  3. Đổi server: lưu `svselect`, gán `ServerListScreen+0x7C`, gọi `dxn` (đóng socket cũ, nối server mới).
  4. Chờ kết nối, rồi gọi hàm đăng nhập của màn server (slot ảo 9).
  5. Quan sát.

### 3.3 Coroutine Auto Login (`gk.gi$$MoveNext`, bật / tắt ở `gk$$bbo` case 2)

1. Chờ 1 s. Chờ (0,1 s / lần) tới khi màn server có dữ liệu và đang ở màn server.
2. Vòng giữ phiên: cứ 1 s kiểm tra tên nhân vật (`Char+0x1FC`). Có tên nghĩa là đang trong game, không làm gì.
3. Mất tên (đã văng ra):
   1. Bản PC ghi `acc` / `pass` = `"ngocrong"` vào RMS. Mục đích Chưa rõ.
   2. Đọc **mốc được đăng nhập lại**: PC đọc file `gk.izb` (đường dẫn `Data\Login\...`), điện thoại đọc RMS
      `gk.izc` (giây).
   3. Chưa tới mốc thì hiện "Vui lòng chờ Ns" (`GameCanvas.bnd`).
4. Tới mốc:
   1. Lưu `svselect = izg - 1`.
   2. Server đang chọn khác `izg - 1` thì gán lại và gọi `ServerListScreen.dxn` để nối server đó.
   3. Chờ socket nối, tối đa 50 × 0,1 s.
5. Socket nối mà chưa vào game:
   1. Gọi đăng nhập (slot ảo 9 của màn server).
   2. Ghi mốc mới = bây giờ + 35 000 ms (PC: `File.WriteAllText`; điện thoại: RMS, đơn vị giây).
6. Chờ vào game tối đa 350 × 0,1 s = 35 s. Vào được và `gk.izw` (+0x5C) tắt thì ghi mốc về 0 (lần sau không phải
   chờ). Socket chưa nối thì chờ 1 s rồi thử lại.

Thêm: `Main$$OnApplicationQuit` cũng ghi mốc = bây giờ + 35 s (`Main.c` dòng 883 và 894). Quan sát.

Bật và mặc định:

- `gk$$clw` (chạy khi game khởi động với tham số dòng lệnh) gọi `gk$$cnd` và `StartCoroutine`. Quan sát
  (`xref.json`). Nghĩa là mở game từ `QLTK_NR.exe` thì Auto Login tự chạy. Điều kiện cụ thể nằm ở đoạn bị cắt:
  Suy luận.
- Bật / tắt tay ở menu chính (`gk$$bbo` case 2) chỉ khởi động hoặc dừng coroutine, không ghi khoá RMS nào. Trạng
  thái không được lưu. Quan sát.

Ý nghĩa (Suy luận): file mốc nằm trong `Data\Login\` và theo tài khoản + server. Mọi cửa sổ cùng tài khoản đọc chung
file đó, nên sau khi một cửa sổ đăng nhập hay thoát, không cửa sổ nào đăng nhập lại cùng tài khoản trong 35 s. Server
NRO đá phiên cũ nếu đăng nhập lại quá nhanh.

### 3.4 Màn đăng nhập (`jd`) và danh sách server (`lh`)

- `jd$$cwe` là luồng đăng nhập gốc: đọc RMS `acc` / `pass`; không có thì dùng tài khoản ảo `userAo<server>` với mật
  khẩu `"a"`; nối socket nếu chưa nối; gọi `Service.ead` (login); lưu `svselect`. Quan sát. Giống
  `LoginScr.doLogin` của client gốc; chỉ thêm một dòng log `" = Controller.isEXTRA_LINK "`.
- `jd$$cwg` lưu `check`, `acc`, `pass` (đã `ToLower().Trim()`) khi chọn "nhớ". Quan sát.
- Danh sách server cố định trong `lh$$.cctor`, giải hex (`lh$$dxj`):
  - Bản tên miền: Vũ trụ 1..11 `dragon1..11.teamobi.com:14445`, Vũ trụ 8 / 9 ở `dragon10:14446/14447`, Võ đài liên vũ
    trụ `dragonwar.teamobi.com:20000`, Universe 1 / Naga ở `dragon.indonaga.com`.
  - Bản IP: Vũ trụ 1 `112.213.94.23`, 2 `210.211.109.199`, 3 `112.213.85.88`, 4 `27.0.12.164`, 5 `27.0.12.16`,
    6 `27.0.12.173`, 7 `112.213.94.223`, 8–10 `27.0.14.66`, 11 `112.213.85.35`; Universe / Naga `52.74.230.22`.
  - Bản này cũ hơn danh sách của mình: không có Vũ trụ 12–15, Super 1–3, VIP 2.
  - Quan sát.
- Danh sách server từ server game (`Controller$$bdv` → `lh$$dxm`) được parse và lưu RMS `NRlink3`, như client gốc.
  Quan sát.

### 3.5 Kết nối: `ProxySocket` (`ls`) thay `Session_ME` (`lv`)

- `Service.gI()` gửi qua `ProxySocket.efa()` (`lj$$dyo`, `lj$$.ctor`). `Session_ME` cũ (`lv`) vẫn còn, dùng ở vài chỗ
  (`GameCanvas$$blk`, "IP2 / PORT 2"). Quan sát.
- `ls$$cah` (connect):
  - Chặn nối dồn: đang nối thì bỏ (log ">>>>chặn việc nó kết nối 2 3 lần liên tục"), và hai lần nối cách nhau ít nhất
    50 ms.
  - Sau đó đóng socket cũ, mở luồng `efb` → `efc`.
  - Quan sát.
- `ls$$efc`: `TcpClient` có `NoDelay = true`, rồi:
  - **Chỉ dùng proxy khi user hoặc pass của proxy chứa một trong các chuỗi `dml`, `ghs`, `gmr`, `jxs`, `qtf`**. Ngược
    lại nối thẳng server, dù đã điền proxy. Quan sát. Suy luận: đó là dấu tài khoản proxy bán ở proxy.dungpham.com.vn
    (menu "Mua Proxy"), nên proxy mua nơi khác bị bỏ qua.
  - `http`: gửi `CONNECT host:port HTTP/1.1\r\nHost: host:port\r\n` + `Proxy-Authorization: Basic base64(user:pass)`
    (nếu có) + `\r\n`. Đọc 1 024 byte, cần có `HTTP/1` và `200`. Báo "Đã Kết Nối Proxy!", bật `gk.izz` (+0x70).
    Hỏng thì log "Kết Nối Proxy HTTP Thất Bại:".
  - `socks5`:
    1. Gửi lời chào 4 byte (một mảng tĩnh; Ghidra đọc sai tên trường; theo cách xử lý trả lời thì là `05 02 00 02`,
       Suy luận).
    2. Trả lời phải có byte đầu là 5. Phương thức 2 và có user / pass thì gửi RFC 1929
       `[01][len][user][len][pass]`, cần trạng thái 0 ("Xác Thực SOCKS5 Thất Bại!"). Phương thức khác 0 thì báo
       "...Yêu Cầu Phương Thức Xác Thực Không Hỗ Trợ".
    3. Gửi CONNECT `05 01 00` + (`01` + IPv4, hoặc `03` + độ dài + tên miền) + cổng 2 byte. Đọc 10 byte, byte thứ hai
       phải bằng 0 ("Kết Nối Socks5 Thất Bại: <mã>").
  - Rồi dựng `BinaryReader` / `BinaryWriter`, ba luồng nền (gửi, nhận, tải ảnh `efo`), và gửi `-27`
    (`GET_SESSION_ID`) như client gốc.
  - Quan sát.
- Gửi gói (`ls$$cai`) đẩy vào `BlockingCollection`, luồng gửi ghi ra socket. Nhận gói đẩy vào `ConcurrentQueue`,
  `Main$$OnGUI` gọi `ls$$efi` mỗi khung hình để xử lý trên luồng chính. Quan sát.
- `ls$$efo` (luồng tải ảnh): khi thiếu ảnh / hiệu ứng trong RMS (`Small...`, `eff_...`, `ImgByName_...`), xin server
  game qua `Service.eef` / `ecs` rồi ngủ 100 ms. Đây là tải từ **server game**, không phải web. Quan sát.

### 3.6 Chống kẹt khi nạp map (`ls$$efi`)

Khi hàng nhận rỗng và `Controller+8` khác null:

1. Cứ mỗi 1 s gửi lại `requestMaptemplate(mapId)` (-28 / 10) và tăng đếm.
2. Đếm vượt 9 (khoảng 10 s) thì gửi `requestChangeZone(khu hiện tại)` để server gửi lại toàn bộ map.

Quan sát (code). `Controller+8` khớp với `Controller.messWait` của client gốc: client gốc gán `messWait` khi thiếu
file map và đã gửi `requestMaptemplate` một lần (`Controller.java` dòng 4451). Suy luận (khớp offset và cách dùng).
Client gốc chỉ xin một lần. Việc xin lại mỗi giây và xin lại khu là của mod.

### 3.7 Khi mất kết nối

- `GameCanvas$$blg` (mất kết nối): gọi `gk$$Close` (dừng Auto Map và các coroutine), đóng `ProxySocket` và
  `Session_ME`, rồi về màn đăng nhập (`bls`, log "Loi tai doResetToLoginScr"). Quan sát.
- Mod không có cơ chế "về lại khu cũ" hay "về lại map cũ" sau khi đăng nhập lại. Auto Login chỉ đưa nhân vật vào game.
  Việc quay về chỗ train do Auto Train / Goback lo (thuộc tài liệu khác). Suy luận (không thấy code nào khác trong
  phạm vi này).

## 4. Auto Sell Gold (`gk.gj`, `gk$$Sale`)

Không thuộc trọng tâm của tài liệu này. Ghi lại vì nó dùng Auto Map và có gói đáng chú ý:

1. Tìm thỏi vàng (item 457) trong túi và bán bằng `Service.eau` (lệnh 7, `ITEM_SALE`); chờ 1 s giữa các lần.
2. Khi vàng < 1 963 000 001 thì tính số cần mua theo `(2 000 000 000 - vàng) / 36 900 000` hoặc `/ 195 000 000`,
   đi map 5 (`fu$$cij(5)`), tới NPC 39 (`openMenu(39)`).
3. Trả lời ô nhập số lượng bằng `gk$$Sale`: gói -125 (`CLIENT_INPUT`) `[byte 1][UTF số lượng]` gửi thẳng qua
   `ProxySocket`.

Quan sát (code). Gói -125 là gói client gốc dùng để trả lời hộp nhập của server. Nó chỉ hợp lệ nếu server vừa mở hộp
nhập. Trong `gk.gj` có nhánh mở menu NPC trước, nhưng tôi không thấy chỗ kiểm tra hộp nhập đã mở. Chưa rõ.

## 5. Mọi kết nối ra ngoài server game (phạm vi tài liệu này)

| Đích | Gửi gì | Nhận gì | Ở đâu | Nhãn |
|---|---|---|---|---|
| Proxy HTTP do người dùng điền | `CONNECT host:port`, kèm `Proxy-Authorization: Basic base64(user:pass)` | dòng trạng thái HTTP | `ls$$efc` | Quan sát |
| Proxy SOCKS5 do người dùng điền | lời chào, user / pass (RFC 1929), host và cổng server game | trạng thái SOCKS | `ls$$efc` | Quan sát |
| `http://112.213.94.23/mod/server_extra.php` | không thấy | không thấy | chỉ được gán vào `ServerListScreen+0x54` trong `lh$$.cctor`; không thấy chỗ đọc | Chưa rõ (khai báo, không thấy dùng) |
| `http://ngocrongonline.com` (bản ID: `http://dragonball.indonaga.com`) | trình duyệt mở link | trang web | gán `ServerListScreen+0x60` (`lh$$.cctor`, `js.c` dòng 3526); `jd$$bbo` có chuỗi này cạnh nút "Gọi hotline" | Suy luận: là nút mở trang chủ, giống client gốc |
| Facebook, YouTube, `https://dungpham.com.vn/` | trình duyệt mở link | trang web | `gk$$cmg`: **tự mở cả ba mỗi ngày một lần** (RMS `day_web` lưu ngày trong năm), chỉ bản PC, lúc vào map đầu tiên trong ngày | Quan sát |
| Google Docs hướng dẫn, captchadp.com.vn, proxy.dungpham.com.vn | trình duyệt mở link | trang web | chỉ khi bấm menu (`gk$$bbo` case 4, 0xB) | Quan sát |

Ngoài phạm vi: `AutoCaptcha` (`em`) gửi dữ liệu bằng `WebClient.UploadValues` và `AutoBackground` (`el.ej`) tải bằng
`WebClient.DownloadData`. Hai lớp này thuộc tài liệu khác.

Không thấy code nào trong phạm vi này gửi tài khoản, mật khẩu hay dữ liệu nhân vật ra ngoài server game và proxy.
Proxy thấy được toàn bộ luồng game (không mã hoá), vì vậy dùng proxy của bên thứ ba là tin bên đó.

## 6. Bảng hằng số

| Hằng | Giá trị | Nguồn |
|---|---|---|
| Hạn mỗi chuyến auto map | 120 000 ms (câu báo ghi 180 s) | `fu.ft$$MoveNext` |
| Delay Load Map | mặc định 1 000 ms, sàn 100 ms | `fu$$.ctor` (`iu(1000)`), `MoveNext` |
| Chờ đổi map sau một bước | 10 × 0,1 s | `MoveNext` case 6 |
| Dùng capsule khi đường bộ | > 3 nút (≥ 3 bước) | `MoveNext` |
| Số lần thử mở capsule | 5; chờ 0,2 s rồi 10 × 0,1 s cho danh sách | `MoveNext` case 4, 5 |
| Item capsule | 194 đặc biệt, 193 thường | `cja(0xC2)`, `cja(0xC1)` |
| Chết khi đang đi | chờ khi `gk$$cnr()` đúng (`Char+0x561` bật, hoặc chưa qua 500 ms từ `Char+0x60`, hoặc chưa qua 3 000 ms từ lúc nạp map; hàm không đọc cờ Auto Hồi Sinh `izq`); không thì `returnTownFromDead`, chờ 1 s | `MoveNext`, `gk$$cnr` |
| Nhặt ở nhà | `pickItem(-1)` mỗi `Time.time + 0,55` | `MoveNext`, `DAT_1085b74c` |
| Dịch chuyển gửi ba gói | khi lệch ≥ 50 px | `fu$$ciw` |
| Lệch ngẫu nhiên khi tới cổng / NPC | 5..7 px / ±5 px | `fu$$ciz`, `fu.fi$$Next` |
| Map cần dùng capsule dù đường ngắn | 85..91 | `fu$$civ` |
| Tốc chạy ép | 8 | `gk$$.ctor` (`izs`), `gk$$Update` |
| Auto Hồi Sinh, Khóa Mục Tiêu | lịch 100 ms | `gk$$cmc`, `gk$$cnk` |
| Hạn giữa hai lần đăng nhập một tài khoản | 35 000 ms | `gk.gi`, `Main$$OnApplicationQuit` |
| Chờ vào game sau khi bấm đăng nhập | 35 s (350 × 0,1 s) | `gk.gi` case 6 |
| Chờ socket nối khi đổi server | 5 s (50 × 0,1 s) | `gk.gi` case 3, 4 |
| Khoảng cách tối thiểu hai lần nối | 50 ms | `ls$$cah` |
| Xin lại map template | 1 s / lần; sau 10 lần xin lại khu | `ls$$efi` |
| `Time.timeScale` | 2,5 PC, 2,0 điện thoại | `Main$$Start` |

## 7. Đối chiếu nguyên tắc MODS.md mục 0

Mỗi hành vi dưới đây được xếp: gói của client gốc dùng đúng cách, hay hành vi client gốc không có. Những hành vi không
có ở client gốc thì không đề xuất chép.

| Hành vi DP | Client gốc có không | Ghi chú |
|---|---|---|
| `openMenu` + `confirmMenu` theo chữ menu | có (người chơi bấm) | chép được |
| `requestMapSelect` sau khi mở capsule | có | chép được |
| `requestChangeMap` / `getMapOffline` ở cổng | có | chép được |
| Dịch chuyển: gán `cx/cy` rồi `charMove`, ba gói khi lệch xa | không | mình đã có `mapmove` (Dịch chuyển / Đi bộ) và TDLT; không chép kiểu ba gói |
| `pickItem(-1)` ở nhà mỗi 0,55 s game | không | `ManagerHook` đã bỏ có chủ ý (dòng 694–697) |
| Xin lại `requestMaptemplate` mỗi giây, xin lại khu sau 10 lần | gói có, nhịp lặp thì không | xem đề xuất 8.6 |
| Ép `cspeed = 8` | không | mình có `speed` với cảnh báo "ngoài cơ chế"; không đổi |
| `Time.timeScale` 2,5 | không | thay đổi phía client; ngoài phạm vi so sánh |
| Bấm sẵn mục "từ chối" của menu sự kiện | có (người chơi bấm) | chép được, khớp mục 0.7 |
| Bỏ màn tàu tương lai | có (người chơi bấm đóng) | chép được |
| Trả lời -125 bằng số tự tính | chỉ hợp lệ khi server đang hỏi | Chưa rõ DP có chờ hộp nhập không |
| Lệnh chat `fn` gửi -39 | Chưa rõ | ngoài phạm vi; mình đã bỏ lệnh chat (mục 0.6) |

## 8. So với mod của mình và đề xuất nâng cấp

### 8.1 Cái mình đã hơn

- **Tìm đường**: `MapRoute` cũng tìm theo chiều rộng, nhưng có giá cho capsule (193 đắt hơn 194), luật Cold, luật
  102 → 24, map bị khoá theo nhiệm vụ và map server từ chối. DP chỉ đếm bước và luôn ưu tiên capsule khi đường bộ từ 3
  bước. Quan sát (`MapRoute.java`, `fu$$cis`).
- **Kẹt trong map**: `Travel` có `STUCK_MS = 12 s` rồi MoveCore gỡ (nhảy, leo, hướng khác, rồi dịch chuyển nếu
  `mapmove` cho). DP chỉ gọi lại `Next()` mỗi `delay + 1 s`, không có cách gỡ khác.
- **Hạn chuyến**: mình 180 s và báo đúng. DP 120 s mà báo 180 s.
- **Đi bộ thật**: `mapmove = 0` đi như người chơi (MODS.md 0.3). DP luôn dịch chuyển.
- **Đăng nhập lại**: `AutoLogin` / `SlotController` có chính sách theo lý do (bảo trì, sai mật khẩu, server đông),
  gọi lại nhanh, chờ key, giới hạn số slot gọi cùng lúc, về lại map cũ và khu cũ (`sz`, `walkBack`). DP chỉ có mốc
  35 s và vòng kiểm 1 s.
- **Đổi khu**: `ZoneCore` giữ ≥ 5 s giữa hai lần xin, lùi theo câu "vui lòng đợi N giây", bỏ khu đầy, có thứ tự ưu
  tiên. Phím `[` / `]` của DP gửi ngay, không giãn.
- **Proxy**: `Account.proxyId` gắn proxy cho từng tài khoản; emulator có `ProxyManager` / `ProxyInfo` với kiểu
  SOCKS5 và HTTP (`ProxyDialog.java` dòng 522, `cldc/http/Connection.java` dòng 301). Không có giới hạn kiểu "chỉ
  proxy của người bán".
- **Mật khẩu**: cả hai đều lưu rõ. DP lưu `user_login` trong RMS game. Manager của mình lưu `password` trong file
  của manager (`ManagerStore.java` dòng 94, có ghi chú "contains passwords, keep private"). Không bên nào hơn.

### 8.2 Đồ thị: các cạnh DP có mà `MapLinks` chưa có

So `fu$$.ctor` và `fu$$cig` (mục 1.3) với `MapLinks.initWaypointLinks` / `initNpcLinks`:

| Cạnh | NPC / cách | Ghi chú |
|---|---|---|
| 50 ↔ 154 (hành tinh Bill), 154 ↔ 155 (Ngục tù) | NPC 44 (đi), 55 (154 → 50) | mình thiếu cả nhóm |
| 155 ↔ 166 | cổng | thiếu |
| 153 → 165 (Khiêu chiến Boss) | NPC 47, "Khiêu chiến Boss / Miễn phí" | thiếu |
| 0 → 149 và chuỗi Khí Ga 149, 147, 152, 151, 148 | NPC 67, "OK / Đồng ý" | thiếu |
| 52 ↔ 181 | NPC 44, "Bình hút năng lượng" (đi), mục 0 (về) | thiếu |
| 0, 7, 17 → 173 và chuỗi 173, 174, 175 | NPC 81, "Vùng đất băng giá Sự kiện Noel" | cạnh sự kiện, chỉ có khi server bật |
| chuỗi 160, 161, 162, 163 | cổng | thiếu, chưa rõ đường vào (DP cũng chỉ có chuỗi) |
| 85..91 → nhà | NPC từng map, "Về nhà / Home / House" | thiếu |
| 84 → trạm tàu theo giới tính | NPC 10, mục 0 | mình có "84 về trạm tàu theo hành tinh" trong `Travel` |
| 46 → 47, 45 → 46 bằng toạ độ (100, 576) | đi tới điểm rồi xin đổi map | mình có chuỗi cổng 47–46–45 **và** `addNpcLink(45, 46, 19, 3)`, trùng NPC và trùng mục với `addNpcLink(45, 48, 19, 3)`: hai đích khác nhau cùng một lựa chọn, một trong hai sai (nhiều khả năng 45 → 46). DP đi 45 → 48 bằng chữ "Đến Kaio" và 45 → 46 bằng cách đi bộ tới toạ độ |

Cạnh mình có mà DP không có: 24 ↔ 139, 139 → 25 / 26 (NPC 63), chuỗi 139–140, 123–124–122, 0 ↔ 123 (NPC 49).

Đề xuất 8.2: thêm các cạnh trên vào `MapLinks`, kèm nhóm trong bộ chọn map (`mapsBangHoi` đã có 153, 156–159).
Kiểm từng cạnh trên Vũ trụ 15 bằng `Đi tới map…` trước khi chốt (MODS.md 0.5). Tên map lấy từ snapshot `maps`.

### 8.3 Chọn mục menu NPC theo chữ thay vì theo vị trí

- Hiện tại `addNpcLinkMenus(48, 45, 20, {3, 0})` dựa vào thứ tự mục. Server đổi thứ tự (sự kiện thêm mục đầu menu,
  bản ngôn ngữ khác) là đi sai. Ví dụ đã có lỗi: `addNpcLink(45, 46, 19, 3)` và `addNpcLink(45, 48, 19, 3)` cùng NPC,
  cùng mục, khác đích (mục 8.2).
- DP so chữ đã chuẩn hoá (bỏ cách, xuống dòng, viết thường), quét từ cuối lên, nhận cả VI / EN / ID.
- Đề xuất: `MapStep` mang thêm danh sách chữ (khi có thì ưu tiên chữ, không thấy chữ thì mới dùng vị trí). `Travel`
  đã làm việc này cho Ca Lích ("tương lai"); mở rộng cho mọi cạnh NPC.
- Gói gửi vẫn là `confirmMenu` như người chơi bấm.

### 8.4 Tự sửa đồ thị khi NPC vắng

- `fj` gỡ cạnh khi tới map mà không thấy NPC, rồi tìm đường khác.
- `Travel` đã làm điều tương tự cho Ca Lích (2,5 s, sang map kế bên) và có bảng `refused` cho map server từ chối.
- Đề xuất: áp `NPC_WAIT_MS` cho mọi cạnh NPC. NPC không xuất hiện thì ghi cạnh đó vào bảng bỏ qua của phiên, tính lại
  đường. Không gửi thêm gói.

### 8.5 Delay sau khi nạp map

- DP tính delay từ mốc nạp map (`Controller` ghi `iue`), sàn 100 ms, mặc định 1 000 ms.
- `xmapdelay` của mình có sàn 0,5 s.
- Đề xuất: đo xen kẽ (MODS.md 0.5) trên cùng một chuyến (ví dụ Rừng nấm → Làng Mori, 6 map): sàn 0,5 s so với 0,2 s
  và 0,1 s, tính từ lúc nạp xong map. Ghi số lần server kéo lại hay từ chối. Chỉ hạ sàn nếu không tăng lỗi.
- Đây là chiến lược nên không thành setting mới (MODS.md 0.2). Giữ `xmapdelay` cho người chơi muốn đi chậm.

### 8.6 Nạp map bị kẹt

- Client gốc xin template một lần rồi đợi. Mất gói là kẹt màn chờ.
- DP xin lại mỗi giây và xin lại khu sau 10 s.
- Đề xuất trong khuôn MODS.md 0.1 (chỉ gói client gốc từng gửi, không lặp dày):
  1. Hook đo `messWait` khác null quá 10 s.
  2. Rồi gửi lại `requestMaptemplate` một lần.
  3. Thêm 10 s nữa vẫn kẹt thì xin lại khu qua `ZoneCore`, để giữ giãn 5 s và bộ chọn khu.
- Cần đo trước: có thật sự kẹt trên Vũ trụ 15 không (`Diag.mapInfo` đã ghi lúc thiếu file map).

### 8.7 Menu sự kiện chặn đường

- DP tự bấm "Từ chối nhận kẹo" và "Chúc mừng Giáng sinh" khi menu đó mở.
- Đề xuất: trong `Travel` (và Tàn sát), khi một menu NPC không do mình mở hiện ra mà có mục "từ chối" thuộc danh
  sách sự kiện, bấm mục đó như người chơi.
- Khớp mục 0.7 (bật tính năng là đã đồng ý). Không thêm setting.
- Danh sách chữ lấy từ log hộp thoại thật của server.

### 8.8 Màn tàu tương lai

- Khi `Travel` đi vào 102, màn `nb` (tàu) chiếm vài giây.
- Đề xuất: đóng màn này ngay khi đang có chuyến (như người chơi bấm bỏ qua), không thành setting.
- Đo thời gian 27 → 102 trước và sau.

### 8.9 Khoá đổi map khi chạm mép

- DP chặn client tự đổi map khi nhân vật chạm mép trong lúc đứng train hoặc đang đi theo kế hoạch.
- Mình nên kiểm xem Tàn sát / Goback có bị kéo sang map khác khi đuổi quái sát mép không.
- Nếu có, chặn trong hook khi đang có tính năng giữ map (không cần setting, MODS.md 0.3: mod tự biết hoàn cảnh). Cần
  một lần đo trên map có quái sát mép.

### 8.10 Giãn giữa hai lần đăng nhập cùng tài khoản

- DP giữ 35 s giữa hai lần đăng nhập, ghi cả lúc thoát game.
- `AutoLogin` của mình chờ 20 s sau khi rớt và 30 s giữa các lần thử. Lần thử đầu sau khi người dùng bấm Thoát rồi bấm
  Đăng nhập lại thì không chờ.
- Đề xuất: đo trên server thật xem đăng nhập lại cùng tài khoản trong vòng 35 s có bị báo "đăng nhập ở nơi khác" / kick
  không. Nếu có, manager tự giữ mốc theo tài khoản (đã có `AccountSession`), không ghi file vào thư mục game.

### 8.11 Không chép

- Danh sách server cứng: của mình mới hơn (có Vũ trụ 12–15, Super, VIP).
- Ép tốc chạy 8, `timeScale` 2,5, nhặt `-1` ở nhà, ba gói `charMove`, tự mở trang web mỗi ngày.
- Lọc proxy theo chuỗi người bán.
- Lưu mật khẩu rõ trong RMS game.
- Phím tắt và lệnh chat trong game (MODS.md 0.6).

## 9. Việc còn mở

- Phần sau của `gk$$clw` (`FUN_103be23d`, địa chỉ 0x103BE23D) bị cắt. Decompile lại bằng REA trên `GameAssembly.dll`
  sẽ chốt định dạng dòng lệnh và cách đặt proxy.
- Thân `gk.<>c$$clj` (Auto Hồi Sinh) không có trong bản xuất.
- Không thấy chỗ đọc `auto-zone`, `auto-chat-vip`, `fu.itt`, `server_extra.php`.
- Chỗ tắt cờ `fu.iuc`.
- `Char+0x118` có phải `cspeed` không: cần khớp bố cục trường của lớp `be` với `Char` gốc.
