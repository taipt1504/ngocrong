# MOD DP 250: nhặt đồ, dùng/bán đồ, đậu thần, cộng chỉ số, vòng quay

Phạm vi: `AutoPick` (`gc`), `PickStats` (`hb`), `AutoItem` (`fc`), `AutoPean` (`ga`), `AutoPoint` (`gg`), `CrackBallScr` (`bu`, phần tự quay) và các chỗ Panel gọi vào chúng. Quy ước bằng chứng giống [`00-tong-quan.md`](00-tong-quan.md):

- **Quan sát**: đọc thấy trực tiếp trong mã.
- **Suy luận**: rút ra từ tên chuỗi, cấu trúc hoặc nơi gọi.
- **Chưa rõ**: chưa kiểm được.

Tên class, field và hàm là tên mình đặt, trừ khi ghi rõ là tên gốc.

**Nguồn đọc**

- Pseudocode Ghidra: `docs/source/moddp250-re/decompiled/*.c`.
- `dump.cs` (khai báo, RVA), `xref.json` (hàm gọi hàm), `class_strings.txt`.
- Hằng số float/double đọc từ `GameAssembly.dll`. Mảng tĩnh đọc từ `global-metadata.dat`, ở offset ghi trong `dump.cs`.
- Opcode của từng hàm `Service` (`lj`) lấy từ tham số `Message.ctor` trong `Service__lj.c`, rồi đối chiếu tên với `src/dragonboy252/java/nro/net/Cmd.java` của mình.
- Tên item, option, NPC, map lấy từ `docs/research/data/*.tsv`.

**Bảng tra hàm `Service` dùng trong tài liệu** (Quan sát, `Service__lj.c`):

| Hàm DP | Opcode | Tên trong client J2ME của mình |
|---|---|---|
| `lj.ebo(int)` | -20 | `pickItem(itemMapId)` (`ITEMMAP_MYPICK`) |
| `lj.eaj()` | -7 | `charMove()` |
| `lj.dzk(sbyte,sbyte,sbyte,short)` | -43 | `useItem(type, where, index, template)` |
| `lj.dzu(sbyte,sbyte)` | -40 | `getItem(type, index)` |
| `lj.eav(sbyte,int,int)` | 6 | `buyItem(type, id, quantity)` |
| `lj.eau(sbyte,sbyte,short)` | 7 | `saleItem(action, type, id)` |
| `gk.Sale(long)` | -125 | `CLIENT_INPUT` (gói tự dựng trong `AutoMenu`, ghi 1 dòng số lượng) |
| `lj.edl(int,int)` | -30 sub | `upPotential(type, num)` |
| `lj.eeg(byte,byte)` | -127 | `SendCrackBall(type, soluong)` (`LUCKY_ROUND`) |
| `lj.dzj(int,string,int)` | -51 | `clanMessage(type, text, clanID)` |
| `lj.dzi(int)` | -54 | `clanDonate(id)` |
| `lj.eba(int)` | 33 | `openMenu(npcId)` (`OPEN_UI_MENU`) |
| `lj.menu(int,int,int)` (tên gốc còn giữ) | 22 | `menu(npcId, menuId, optionId)` |

**Đồng hồ chung của mod** (Quan sát, `if.c`):

- `if.crl(key, ms, Action)` đăng ký một việc lặp theo `Time.unscaledTime`. Tham số `ms` được chia cho 1000.0 (`DAT_1085b630`).
- `if.crm(key)` gỡ việc đó. `if.cro(key)` hỏi việc còn chạy không. `if.crn(key)` đánh dấu gỡ ở vòng sau.
- Mọi tính năng "Auto ..." dạng định kỳ bên dưới đều đi qua đồng hồ này, kèm khoảng lặp cố định.

**Lưu cài đặt** (Quan sát, `gc$$ckb`, `ga$$cjr`, `fc$$cgu`, `gg$$ckw`; `lb$$dwd`, `lb$$dwf`, `lb$$dwa`):

- Mỗi màn có 3 nút: "Lưu Cho Tài Khoản" ghi vào key `<tên nhân vật>_<key>`, "Lưu Cho Toàn Bộ" ghi vào `<key>`, "Reload Cài Đặt (Theo Toàn Bộ)" xoá bản theo tài khoản rồi nạp lại bản chung.
- Lúc vào game (`gk$$cmg`), mod nạp bản theo tài khoản trước. Không có thì nạp bản chung.
- `Char.bav()` trả tên nhân vật đã bỏ phần trong ngoặc vuông (Suy luận, từ chuỗi `"["` và `Split`).
- Các key: `auto_pick`, `auto_pean`, `auto_item`, `auto_equip_item`. **Auto cộng chỉ số lưu vào key `auto_skill`** (Quan sát, `gg$$.cctor`). Key này trùng tiền tố với Auto Skill (`gn` dùng `auto-skill`, `auto_screen-skill`), có vẻ là lỗi đặt tên của tác giả.

---

## 1. Auto Nhặt (`AutoPick`, `gc`)

### 1.1 Người chơi thấy và chỉnh gì

Menu "Chức Năng" (`gc$$ccv`) có 4 nút:

- "Chức Năng": màn cài đặt.
- "Danh Sách Vật Phẩm": tra ID item.
- "Danh Sách Chỉ Số": tra ID option.
- "Lịch Sử Nhặt".

Màn "Auto Nhặt" (`gc$$bbo` case 8), cột trái rộng 0x113:

| Mục | Kiểu | Field | Mặc định |
|---|---|---|---|
| Tự Động Nhặt | bật/tắt | `+0x08` | tắt |
| Nhặt Vật Phẩm Của Người Khác | bật/tắt | `+0x0c` | tắt |
| Nhặt Toàn Map | bật/tắt | `+0x10` | tắt |
| Tự Động Vứt Vật Phẩm | bật/tắt, có hành động 4 | `+0x14` | tắt |
| D/S ItemID Nhặt: | ô chữ, tối đa 500 ký tự | `+0x18` `HashSet<int>` | rỗng = nhặt mọi món |
| D/S ItemID Loại Trừ: | ô chữ | `+0x1c` `HashSet<int>` | rỗng |
| D/S ItemID Vứt Bỏ: | ô chữ, dạng `ID` hoặc `ID-N` | `+0x20` `Dictionary<int,int>` | `225,226` |

- Gợi ý trong ô: "mỗi ItemID cách nhau bằng dấu ','" (Quan sát, `gc$$.ctor`).
- Mặc định vứt là `{225: 0, 226: 0}` (Quan sát, `gc$$.ctor`). 225 là Mảnh đá vụn, 226 là Bình nước phép (`items.tsv`).
- Nhập xong, mod báo lại danh sách: "Danh Sách ItemID:", "Danh Sách ItemID Loại Trừ:" hoặc "Danh Sách ItemID Vứt:" (Quan sát, `gc$$bbo` case 1–3).
- ID sai thì báo "Danh Sách ItemID Không Hợp Lệ, Vui Lòng Nhập Lại!" (chuỗi trong `class_strings.txt`).
- Lưu theo tài khoản hoặc chung (`gc$$bbo` case 5–7). Bản lưu (`gc$$ckc`, `gc$$ckd`) gồm danh sách nhặt, danh sách loại trừ và chuỗi vứt. **Không thấy lưu 4 công tắc** trong phần đã dịch. `gc$$ckc` còn đoạn tiếp `FUN_103b74af` chưa dịch, nên đây là Chưa rõ.

**Cú pháp `ID-N` của danh sách vứt** (Quan sát, `gc$$ckf` và `gc$$ckn`; `Item$$cbo`):

- `ID` hoặc `ID-0`: vứt mọi món mang template đó.
- `ID-N` với N > 0: chỉ vứt món có option 93 ("Hạn sử dụng # ngày", `item_options.tsv`) với giá trị **nhỏ hơn N**.
- `Item.cbo()` trả giá trị option 93, hoặc −1 nếu không có. Món không có hạn sử dụng thì không bị vứt khi N > 0.
- Vậy N là "vứt nếu còn hạn dưới N ngày", **không phải số lượng**.

### 1.2 Thuật toán nhặt

**Ai gọi** (Quan sát, `gk$$Update`, `gr$$cpi`):

- `AutoMenu.Update` chạy mỗi frame. Nó chỉ gọi `ckh()` rồi `cki()` khi "Tự Động Nhặt" bật và công tắc chính của Tàn sát (`AutoTrain +0x08`) tắt.
- Khi Tàn sát bật, `AutoTrain.cpi` tự gọi nhặt. Lúc không có quái đang chọn (`Char +0x2b8` bằng 0, Suy luận là `mobFocus`), nó gọi `ckh`, rồi `cki` nếu có món, rồi `ckh` lần nữa. Chỉ khi không còn món nó mới chọn quái.
- Vậy trong Tàn sát, **nhặt được ưu tiên trước khi chọn quái mới**. Chi tiết vòng Tàn sát ở [`01-combat-train.md`](01-combat-train.md).

**Chọn món: `ckh`** (Quan sát, `gc$$ckh`):

1. Bán kính `r` = 50 px. Nếu bật "Nhặt Toàn Map" thì `r` = `int.MaxValue`.
2. Nếu đang có món mục tiêu (`Char.itemFocus`, `+0x2cc`):
   - "Nhặt Toàn Map" bật: giữ món đó.
   - Món còn trong `r` theo cả hai trục: giữ món đó.
   - Ngoài `r`: bỏ món đó rồi chọn lại.
3. Duyệt `GameScr.vItemMap` (`+0xb8`) **theo thứ tự trong danh sách** và lấy món **đầu tiên** đạt đủ các điều kiện sau, không tìm món gần nhất:
   - Danh sách nhặt rỗng, hoặc chứa template của món.
   - Template không nằm trong danh sách loại trừ.
   - Món là của mình hoặc tự do: `playerId` (`ItemMap +0x24`) bằng −1 hoặc bằng `charID`. Nếu bật "Nhặt Vật Phẩm Của Người Khác" thì nhận cả món của người khác.
   - `|cx − x| ≤ r` và `|cy − y| ≤ r`.

**Đi tới và nhặt: `cki`** (Quan sát, `gc$$cki`; hằng số từ `GameAssembly.dll`):

1. Nếu `|dx| < 51` và `|dy| < 51`: gửi `pickItem(itemMapID)` (`-20`), nhưng chỉ khi đã qua **551 ms** (`0x227`) kể từ gói nhặt trước. Mốc giờ dùng `DateTimeOffset.UtcNow` (`iq$$cui`).
2. Nếu xa hơn và `Char +0x3b8` bằng 0 (Chưa rõ, có thể là cờ đang bị khống chế hoặc đang bay): cứ 100 ms gọi `ckl(x, y)` để **dịch chuyển tới món đồ**.

`ckl(x, y)` (Quan sát, `gc$$ckl`):

```
if (!GameScr.canAutoPlay) {          // +0x235; fc$$che dùng cùng cờ này cho TDLT (521)
    me.cx = x; me.cy = y;     Service.charMove();
    me.cy = y + 1;            Service.charMove();
    me.cy = y;                Service.charMove();   // 3 gói -7 liền nhau
} else {
    me.cx = x; me.cy = y;     Service.charMove();   // 1 gói
}
```

- Có TDLT thì nhảy một gói. Không có TDLT thì vẫn nhảy, chỉ thêm 2 gói "nhún" `y+1` rồi `y` (Suy luận: để server nhận như đang đi).
- Không có đi bộ. Bán kính 50 px (hoặc cả map) là phạm vi dịch chuyển, không phải phạm vi đi bộ.

**Lọc đồ hiện trên map** (Quan sát, `br$$bds`; gọi từ `Controller`, nhánh thêm `ItemMap` vào `vItemMap`):

- Ở map 85–91, item không thuộc 342–345 (vệ tinh) và 372–378 (ngọc rồng sao đen) không được thêm vào `vItemMap`, nên không vẽ và không nhặt.
- Ngay sau đó có lệnh gọi `gc.ckj(id)` (kiểm `372 ≤ id ≤ 378`), nhưng kết quả bị bỏ, nên không có tác dụng.
- Chưa rõ phần lọc này là code gốc của bản Unity hay do mod thêm vào.

### 1.3 Tự động vứt

- Bật "Tự Động Vứt Vật Phẩm" thì mod đăng ký `if.crl("throw-item", 2000 ms, ckn)` (Quan sát, `gc$$bbo` case 4).
- Mỗi 2 s, `ckn` duyệt túi (`Char +0x280`) **từ ô cuối lên ô đầu** và vứt **một** món mỗi lần (Quan sát, `gc$$ckn`). Món bị vứt khi đủ các điều kiện sau:
  - Template của món nằm trong danh sách vứt.
  - Món không có option nào mà template option có `type` 9 hoặc 10 (`Item$$caq`). Theo `item_options.tsv`, type 9 là set kích hoạt ("$(5 món ...)"), type 10 là các dòng "$[n] Tăng ..." nâng skill. Vậy đồ kích hoạt và đồ có dòng nâng skill không bao giờ bị vứt.
  - Điều kiện hạn sử dụng ở mục 1.1, nếu có N.
- Gói gửi: `useItem(2, 1, index, -1)`, tức `type 2`, túi, ô, template −1. Đây là gói "đã xác nhận vứt". **Mod bỏ bước `type 1`** (hỏi server) và không chờ câu hỏi `-43` của server (Quan sát).

### 1.4 Lịch sử nhặt và `PickStats` (`hb`)

**Ghi lịch sử**

- `gc.ckm(templateId, quantity)` thêm một bản ghi `gc.gb` gồm id, số lượng, `DateTime.Now` và mốc ms (Quan sát, `gc$$ckm`).
- Theo `xref.json`, nơi gọi là `Controller.bdh`, tức `onMessage`. Ghidra không dịch được hàm này (hết thời gian), nên Suy luận đây là nhánh `ITEMMAP_MYPICK` (`-20`), lúc server xác nhận mình nhặt được.
- Chỉ lưu trong RAM, không lưu file (Suy luận, không thấy ghi vào `lb`).

**Xem lịch sử** (`gc$$bbo` case 9–12; `gc.gb$$cjw`; `hb$$.ctor`):

- "Tất Cả": liệt kê từ mới tới cũ, mỗi dòng `[HH:mm:ss dd/MM] Tên item (xSố lượng)`.
- "Lọc Theo Tên Và Thời Gian": sắp theo id rồi theo thời gian.
- "Lọc Theo Tên Và Số Lượng":
  - Chỉ tính bản ghi từ mốc `AutoTrain +0x40` trở đi (Suy luận: lúc bật Tàn sát).
  - Cộng dồn số lượng theo từng id.
  - Mỗi id tạo một `PickStats(id, tổng, thời gian)`. `PickStats` tính `tổng / giờ` với hằng 3600.0, làm tròn 2 chữ số khi dưới 10, ngược lại in dạng `N0`.
  - Hiện "Tổng Số Lượng Nhặt: …  Trung Bình: …/h".
- Danh sách rỗng thì báo "Danh Sách Nhặt Trống!".

**Bảng tra** (Quan sát, `gc$$bbo` case 13, 14):

- "Danh Sách Vật Phẩm" liệt kê mọi template item.
- "Danh Sách Chỉ Số" liệt kê mọi template option (`GameScr +0x20`).
- Mục đích là để người chơi tra ID khi nhập danh sách.

### 1.5 Hằng số

| Hằng | Giá trị | Nguồn |
|---|---|---|
| Bán kính chọn món | 50 px; `int.MaxValue` khi "Nhặt Toàn Map" | `gc$$ckh` (`0x32`) |
| Hộp gửi nhặt | `|dx| < 51`, `|dy| < 51` | `gc$$cki` (`0x33`) |
| Khoảng giữa hai gói nhặt | ≥ 551 ms | `gc$$cki` (`0x227`) |
| Khoảng giữa hai lần dịch chuyển | > 100 ms | `gc$$cki` |
| Số gói `-7` mỗi lần dịch chuyển | 3 khi không có TDLT; 1 khi có TDLT | `gc$$ckl` |
| Chu kỳ vứt | 2000 ms, một món mỗi lần | `gc$$bbo` case 4 (`0x44fa0000`) |
| Danh sách vứt mặc định | 225, 226 | `gc$$.ctor` |

### 1.6 Điểm hook

- `AutoMenu.Update` gọi `ckh` và `cki` khi không Tàn sát.
- `AutoTrain.cpi` gọi `ckh` và `cki` trong Tàn sát.
- `Controller.onMessage` gọi `ckm` để ghi lịch sử.
- `Controller.bds` lọc đồ trên map.
- Đồng hồ `if` có key `throw-item`.

### 1.7 So với mod của mình và hướng nâng cấp

Mod của mình (`PickCore`, FEATURES.md E8, E9, E18, E19):

- Gói nhặt chỉ gửi trong hộp 40 × 40 của client gốc, cách nhau ≥ 1 s cho cả client, tối đa 3 lần mỗi món.
- Chỉ nhặt đồ của mình hoặc đồ tự do. Ưu tiên đồ của mình, rồi tới món gần nhất.
- Đi bộ tới món đồ. Chỉ Tàn sát và săn sự kiện được nhảy tới đồ khi có TDLT, theo ngoại lệ tạm E9 (a).
- Có `pickids` và `nopickids` (mặc định 342–345), có `drop`/`dropids` qua `DropQueue` + `ItemGuard`, có `pickhist` ở manager.

Khác biệt và việc nên làm:

1. **Không chép cách đi tới đồ.**
   - DP dịch chuyển tới đồ cả khi không có TDLT, và gửi 3 gói `-7` "nhún". Cách này trái E8 và E9.
   - Nhịp nhặt 551 ms cũng phí gói: server bỏ im lặng gói nhặt thứ hai trong vòng 1 000 ms (E18).
   - Lõi của mình đã đúng hướng, giữ nguyên.
2. **Không thêm "Nhặt Vật Phẩm Của Người Khác".**
   - Đồ của người khác do server khoá theo `playerId`. Gửi `-20` vào đó chỉ tốn gói, có thể còn bị ghi nhận là bất thường.
   - Nếu người chơi muốn nhặt đồ đã hết khoá thì `PickCore` đã nhận `playerId = -1`. Đó là phần mod tự nhận biết hoàn cảnh (nguyên tắc 3), không cần setting.
3. **"Nhặt Toàn Map" không cần thành setting.**
   - Theo nguyên tắc 2, phạm vi nhặt là chiến lược mod tự làm.
   - Có thể đo B3 với bán kính lớn hơn khi map ít quái. Nếu kết quả tốt hơn thì `PickCore` tự nới bán kính khi không còn mục tiêu đánh.
4. **Nâng `dropids` theo cú pháp `ID-N` (hạn sử dụng).** Đây là ý đáng lấy nhất.
   - DP cho vứt đồ còn hạn dưới N ngày (option 93), nên giữ được đồ hạn dài.
   - Mình có thể nhận `ID-N` trong `dropids` và kiểm option 93 trong `ItemGuard`/`DropQueue`.
   - Vẫn giữ luồng `type 1` → chờ `-43` → "Có" (E19, nguyên tắc 7). Không gửi thẳng `type 2` như DP.
5. **Thêm luật vào `ItemGuard`: không vứt đồ có option type 9 hoặc 10.**
   - `ItemGuard` của mình hiện dựa vào danh sách option cụ thể (sao 102/107, set 127–144, `+N`).
   - DP dùng `type` của template option, nên tự phủ cả set mới (ví dụ 234) và các dòng "$[n]".
   - Nên bổ sung luật theo type, có test.
6. **Lịch sử nhặt: thêm "trung bình/giờ theo item".**
   - `pickhist` của mình đã gộp theo item. Thêm cột "/giờ" tính từ lúc bật tính năng đánh, như `PickStats`.
   - Việc này làm ở manager, không gói.
7. Lọc đồ ở map 85–91 không cần làm. Mình đã có `anitem` để bớt vẽ.

---

## 2. Auto Item (`AutoItem`, `fc`)

`AutoItem` gom nhiều việc khác nhau: tự dùng item theo danh sách, dùng theo thời gian hoặc số lượng, bộ đồ mặc nhanh, sửa chỉ số hiển thị, mua nhiều. Các nút nằm chủ yếu trong **NewPanel (`ii`)**, không phải `Panel` (`km`).

### 2.1 Màn "Auto Item": tự dùng item buff

**Người chơi thấy gì** (Quan sát, `fc$$ccv`; mảng đọc từ metadata offset `0x183EC0`)

- 28 công tắc, mỗi item một dòng (tên template), theo thứ tự:
  - 381 Cuồng nộ, 1150 Cuồng nộ 2, 384 Giáp Xên bọ hung, 1153 Giáp Xên 2, 382 Bổ huyết, 1152 Bổ huyết 2, 383 Bổ khí, 1151 Bổ khí 2.
  - 1517 Sát thương chuẩn, 1518 Sát thương chuẩn 2.
  - 663–667 (Pudding, Xúc xích, Kem dâu, Mì ly, Sushi).
  - 880–882 (Cua rang me, Bạch tuộc nướng, Tôm tẩm bột).
  - 385 Ẩn danh, 1154 Ẩn danh 2.
  - 211 Nho tím, 212 Nho xanh.
  - 521 TDLT, 1628 Bùa x2 TN/SM đệ tử, 2035 Năng lượng E10, 1635 Cỏ bốn lá, 764 Khẩu trang, 379 Máy dò Capsule kì bí.
- Lưu theo tài khoản hoặc chung, key `auto_item` (`fc$$bbo` case 5–7). Bản lưu là danh sách id đang bật (`fc$$cgw`, `fc$$cgy`).
- Màn đệ tử (`er$$ccv` → `fc$$chj`) có thêm 2 công tắc "Tự Dùng: …" cho 521 và 1628.

**Thuật toán** (Quan sát, `fc$$bbo` case 3, `fc$$chb`, `fc.ey$$cgj`, `fc$$che`, `fc$$chf`)

- Bật một item thì mod đăng ký `if.crl("use-item-<id>", 1000 ms, …)`. Tắt thì gỡ.
- Mỗi giây: nếu `che(id)` trả "còn hiệu lực" thì bỏ qua. Ngược lại gửi `useItem(0, 1, -1, id)`, tức dùng theo template, ô −1.
- `che(id)` coi item "còn hiệu lực" khi một trong các icon của nhóm đang có trong `ItemTime` (`ei$$ccg`). Nhóm:
  - 521: còn hiệu lực khi `GameScr.canAutoPlay` (`+0x235`) bật, hoặc icon 521 đang hiện.
  - 1628, 379, 880, 881, 882, 2035, 1635, 764: icon của chính nó.
  - Cặp thường/bản 2 coi là **một** hiệu ứng: 381/1150, 382/1152, 384/1153, 385/1154, 1517/1518. Một trong hai còn icon thì không dùng cái kia.
  - 663–667: một món còn icon thì không dùng món nào khác (mảng 5 phần tử ở metadata offset `0x182B98`).
  - 211, 212 (nho): còn hiệu lực khi `Char +0x2fc > 5` (Suy luận: thể lực > 5).
  - **383 và 1151 (Bổ khí) không có trong `che`**, nên trả "hết hiệu lực" mãi và bị dùng **mỗi giây** khi còn trong túi. Có vẻ là lỗi của mod (Suy luận).
- Không có cờ "đang chờ icon". Giữa lúc gửi gói và lúc icon về (một lượt RTT) có thể gửi trùng gói thứ hai, nếu icon về chậm quá 1 s (Suy luận).

**Hằng số**: chu kỳ 1000 ms. Không có đệm ngẫu nhiên.

### 2.2 Dùng theo thời gian, theo số lượng, nâng cao

**Lối vào** (Quan sát, `ii$$csw`, `fc$$bbo` case 15)

- Trong túi, chọn một item có thể dùng. NewPanel thêm nút "Chức Năng", mở menu `fc.bbo(15, panel)`.
- Nếu là thỏi vàng (457): nút "Bán Nhanh" (mục 2.6).
- Nếu template `type` bằng 18: nút "Sử Dụng Nhanh". Chưa rõ type 18 là loại gì.
- Còn lại: "Auto Sử Dụng", hoặc "Ngừng Auto" nếu item đang được tự dùng.
- Nếu là món mặc được (`Item$$cas`: type 0–5, 11, 23, 32, 35): "Sử Dụng Nhanh".
- Ở panel chính có thêm "Fake Chỉ Số" (mục 2.5).

**"Auto Sử Dụng"** có 3 cách (`fc$$bbo` case 1, 9–12; `fc$$bfh`):

| Cách | Hỏi gì | Làm gì | Gói |
|---|---|---|---|
| Sử Dụng Theo Thời Gian | "Nhập Delay", tính bằng ms, tối thiểu 100 | `chb(id, ms)`: như mục 2.1, chu kỳ do người chơi nhập; bỏ qua khi `che` báo còn hiệu lực | `useItem(0,1,-1,id)` |
| Sử Dụng Theo Số Lượng | "Nhập Số Lượng" | `chc(id, 100 ms, tồn − n)`: dùng mỗi 100 ms tới khi số món trong túi còn `tồn − n` thì tự dừng (`fc.ez$$cgk`) | như trên |
| Sử Dụng Nâng Cao | 2 ô: "số lượng sử dụng" và "delay sử dụng (mili giây - tối thiểu 100ms)" | `chc(id, delay, tồn − n)` | như trên |

- Số lượng nhập lớn hơn số đang có thì bị cắt về số đang có. Số âm thành 1.
- Mod báo "Auto 'ID': xN (… Mili Giây)".
- "Ngừng Auto" gỡ timer `use-item-<id>` (`fc$$chg`). Thoát game thì gỡ mọi timer trong danh sách 28 item (`fc$$Close`).

### 2.3 "Sử Dụng Nhanh": bộ đồ mặc nhanh (`auto_equip_item`)

Tên nút dễ hiểu nhầm. Nút này **không dùng item ngay**. Nó mở menu "Thêm Vào/Xóa Khỏi Set N Sư Phụ" (`fc$$bbo` case 4).

**Người chơi chỉnh gì**

- Có 2 bộ (mảng `HashSet<string>` dài 2, `fc$$.ctor`).
- Mỗi món được nhận diện bằng chữ ký `Item.cbi()` = `templateId-số lượng-optId-param-…` (Quan sát, `Item$$cbi`). Hai món cùng template nhưng khác chỉ số là hai món khác nhau.
- "Xóa Dữ Liệu" xoá cả hai bộ. Lưu theo tài khoản, key `auto_equip_item` (`fc$$cgv`, `fc$$cgx`).

**Thuật toán** (Quan sát, `fc$$chk`, `fc.fb$$MoveNext`; gọi từ `gk$$cmc`, tức menu nhanh của AutoMenu)

1. Cờ bận `+0x14` chặn chạy chồng.
2. Duyệt túi từ ô cuối. Món có chữ ký nằm trong bộ thì:
   - Mặc được: `getItem(4, index)`, tức túi → người.
   - Không mặc được: `useItem(0, 1, index, -1)`.
3. Chờ 50 ms rồi xét ô tiếp theo.

### 2.4 Mua nhiều ("Nhập Số Lượng Mua")

**Lối vào** (Quan sát, `ii$$ctf`, `fc$$bbo` case 8, `fc$$bfh`, `fc.fa$$MoveNext`)

- Ở shop, menu một món có thêm nút "Mua Nhiều\n<giá> Vàng/1" hoặc "… Ngọc/1".
- Hỏi "Nhập Số Lượng Mua", tối thiểu 1.

**Thuật toán**

- Lặp N lần: gửi `buyItem(giá ngọc > 0 ? 1 : 0, templateId, 0)` rồi chờ **1,05 s**.
- Dừng sớm khi `GameScr.bpq()` trả true. Suy luận: túi đầy hoặc panel đóng.
- Mỗi lần mua đúng một món như bấm tay. Không dùng tham số số lượng.

### 2.5 "Fake Chỉ Số": sửa chỉ số hiển thị

**Lối vào** (Quan sát, `fc$$bbo` case 13, `fc$$bfh`, `Item$$cbk`, `Item$$cbl`, `km$$dpn`)

- Có ở menu item của NewPanel (panel chính) và của `Panel` (`km$$dpn`).
- Hộp "Thay Đổi Chỉ Số" điền sẵn chuỗi option hiện tại theo dạng `optId-param,optId-param,…` (`Item.cbk`).

**Thuật toán**

- Người chơi sửa chuỗi. `Item.cbl(chuỗi)` **thay mảng option của món đó ngay trong RAM client**.
- Riêng option 22 ("HP+#K") đổi thành 6 ("HP+#") × 1000, option 23 ("KI+#K") đổi thành 7 ("KI+#") × 1000.
- Mod xoá cache chuỗi mô tả của món, rồi gọi `Char.baz()`.
- `Char.baz()` tính lại các ô tổng hợp phía client từ đồ đang mặc (`Char +0x288`): % vàng, sức mạnh, set... (Suy luận, `be$$baz` đọc option và các chuỗi "vàng", "sức mạnh", "exp", regex `\+(\d+)%`).

**Thực chất thay đổi gì**

- **Không có gói nào được gửi** (Quan sát: `cbl` và `baz` không gọi `Service`).
- Server vẫn giữ chỉ số thật. HP, sức đánh và mọi phép tính của server không đổi.
- Chỉ đổi dòng chữ trong bảng item và các số tổng hợp mà client tự tính.
- Lần server gửi lại túi hoặc đồ đang mặc thì giá trị giả bị ghi đè (Suy luận, theo cách client nạp `-36`/`-37`).
- Ứng dụng thực tế: chụp ảnh "đồ xịn" để khoe hoặc lừa giao dịch.

### 2.6 "Bán Nhanh" và Auto Sell Gold

**Lối vào** (Quan sát, `fc$$bbo` case 15 tạo nút → `gk$$bbo` case 3 → coroutine `gk.gj$$MoveNext`)

- Chỉ có ở thỏi vàng 457.
- Nút này bật/tắt "Auto Sell Gold [Status: ON/OFF]".

**Thuật toán** (Quan sát)

1. Tìm 457 trong túi. Không có thì tìm 2032 (Thỏi vàng NRJ).
2. Nếu chưa ở map 5 (Đảo Kamê): gọi `AutoMap` về map 5, chờ 0,5 s.
3. Nếu cách NPC 39 (Santa) ≥ 61 px theo một trục: `AutoMenu.cmm(x, y−3)` đi tới. Suy luận: cũng là dịch chuyển, xem `gk$$cmm` gọi `charMove`.
4. Gửi `openMenu(39)`, chờ 0,1 s, gửi `saleItem(0, 1, index)` để hỏi giá.
5. Nếu số món ≥ 2: chờ tối đa 20 × 100 ms cho hộp nhập số lượng (`ia`) hiện ra.
   - Mod tính số thỏi bán được là `(2 000 000 000 − vàng hiện có) / 36 900 000`, để không vượt trần 2 tỉ vàng.
   - Mod đọc số trong hộp bằng regex `\d+`.
   - Gửi `CLIENT_INPUT` (`-125`, `gk$$Sale`) với số lượng đó.
6. Gửi `saleItem(1, 1, index)` để xác nhận. Nếu chỉ có 1 món thì xác nhận sau 1 s.
7. Lặp lại.

**Chú ý**

- `gk.Sale` tự dựng gói `-125` trong `AutoMenu`, không đi qua `Service`. Nội dung khớp gói nhập số của client gốc.
- Phần di chuyển bằng Auto map thuộc [`02-map-menu-login.md`](02-map-menu-login.md).

### 2.7 Mục "Danh Sách ItemID" (`+0x08`, `+0x0c`)

- `fc$$bbo` case 14 nhận chuỗi id rồi ghi vào 2 tập: id và icon id (`ItemTemplate +0x1a`).
- Constructor nạp sẵn 18 id buff: 663–667, 381, 382, 384, 385, 1150, 1152–1154, 1517, 1518, 880–882.
- Không thấy nút nào gọi case 14, cũng không thấy chỗ nào đọc 2 tập này trong `fc`. Chưa rõ, có thể là code cũ còn sót.

### 2.8 So với mod của mình và hướng nâng cấp

Mod của mình:

- `itemusems` dạng `id:đệm,…`: dùng lại khi icon hết + đệm + 0–3 s ngẫu nhiên, qua một đồng hồ chung `ItemCore`. Mỗi item chờ icon về rồi mới tính lại (BuffScheduler xác nhận trong 15 s).
- `tdlt` (`TdltKeeper`) và `petx2` (`PetKeeper`) tách riêng.
- Nho ăn khi thể lực thấp. Capsule kì bí mở theo phản hồi server. Máy dò 379 chỉ dùng ở map Tương lai.

Việc nên làm:

1. **Gộp nhóm hiệu ứng trong `BuffScheduler`.** Đây là việc cụ thể nhất.
   - Mình tra icon theo template của chính item (`ItemTime.getItemById(tpl.iconID)`).
   - Nếu người chơi chọn cả 381 và 1150, mod sẽ dùng cả hai dù server có thể chỉ giữ một hiệu ứng.
   - Cần một bảng nhóm như DP: 381/1150, 382/1152, 383/1151, 384/1153, 385/1154, 1517/1518 và 663–667. Một món trong nhóm còn icon thì không dùng món khác.
   - Nên kiểm live xem server giữ một hay cả hai hiệu ứng trước khi chốt.
   - Thêm 383/1151 vào `KNOWN` (DP bỏ sót, mình đã có 383).
2. **Không chép chu kỳ 1 s mà thiếu cờ chờ.** Luồng chờ icon và đệm của mình tốt hơn (E24, X22).
3. **"Dùng theo số lượng"**, ví dụ mở N capsule hoặc ăn N món sự kiện, là thao tác một lần.
   - Có thể thêm vào nút **Thao tác…** của manager (lệnh `act use id,n`), theo nguyên tắc 6.
   - Mỗi lần dùng chờ server trả lời (số món trong túi giảm), như capsule 380.
   - Không lặp 100 ms mù như DP.
4. **Bộ đồ mặc nhanh (Set 1/2)** là tính năng người chơi thật sự chọn (đổi đồ giữa farm và đánh boss).
   - Nếu làm: thao tác một lần trong manager (`act equip set1`), chữ ký món giống `Item.cbi` (template + option).
   - Gói `getItem(4, i)` đúng như client gốc, mỗi món cách nhau theo nhịp người bấm, không phải 50 ms.
5. **"Mua Nhiều", "Bán Nhanh", "Auto Sell Gold" không đưa vào lộ trình.**
   - Người dùng đã xoá `tdltbuy*`, `sell*` và bậc mua/bán (FEATURES.md, C22, C23).
   - Ghi ở đây để biết DP có. Nếu sau này mở lại thì cách tính "số thỏi bán để không vượt 2 tỉ vàng" là ý hay: không bán quá mức làm mất vàng.
6. **"Fake Chỉ Số" không làm.**
   - Tính năng này chỉ làm giả chỉ số hiển thị, không giúp người chơi chơi tốt hơn (MODS.md mục 0).
   - Nó còn dễ bị dùng để lừa khi giao dịch.

---

## 3. Auto Đậu Thần (`AutoPean`, `ga`)

### 3.1 Người chơi thấy và chỉnh gì

Màn "Auto Đậu Thần" (Quan sát, `ga$$ccv`, `ga$$.ctor`):

| Mục | Field | Mặc định |
|---|---|---|
| Tự Động Xin Đậu | `+0x08` | **bật** |
| Tự Động Cho Đậu | `+0x0c` | tắt |
| Tự Động Thu Đậu | `+0x10` | tắt |
| Tự Động Ăn Đậu | `+0x1c` | tắt |
| Ăn Đậu Cho Đệ (Cần Bật HTTT Đệ Tử) | `+0x20` | tắt |
| Ăn Đậu Khi HP Dưới: (số HP) | `+0x18` (long) | 10 |
| Ăn Đậu Khi MP Dưới: | `+0x28` (long) | 10 |
| Ăn Đậu Khi %HP Dưới: | `+0x14` | 10 |
| Ăn Đậu Khi %MP Dưới: | `+0x24` | 10 |
| 4 ô tương tự cho đệ | `+0x30`, `+0x38`, `+0x2c`, `+0x34` | 10 |

- Ô số dài tối đa 12 ký tự. Ô % dài tối đa 3 ký tự với HP, 5 ký tự với MP.
- Lưu theo tài khoản hoặc chung, key `auto_pean` (`ga$$bbo` case 8–10, `ga$$cjt`, `ga$$cju`).
- Lúc nạp, nếu "Tự Động Xin Đậu" bật thì mod khởi động timer ngay (`ga$$cjv`).

### 3.2 Ăn đậu

**Thuật toán** (Quan sát, `ga$$Update`, gọi mỗi frame từ `AutoMenu.Update`; hằng 0,1 s từ `DAT_1085b568`)

1. Bỏ qua khi `Char +0x546` bật. Suy luận: đang chết, vì `AutoTrain.cpi` cũng thoát ở cờ này rồi gửi về nhà.
2. Bỏ qua khi chưa đủ **0,1 s** kể từ lần ăn trước.
3. Nhánh sư phụ: so cả 4 ngưỡng. HP < ngưỡng HP, **hoặc** MP < ngưỡng MP, **hoặc** %HP < ngưỡng, **hoặc** %MP < ngưỡng thì ăn.
4. Nhánh đệ: chỉ khi "Ăn Đậu Cho Đệ" bật **và** `Char +0x3d8` bật. Suy luận: đó là "Hiển thị thông tin đệ tử", đúng như nhãn "Cần Bật HTTT". Nhánh này so 4 ngưỡng với `Char.ti()` (đệ của mình).
5. Ăn bằng `GameScr.bre()`. Suy luận: đây là `doUseHP` của client gốc. Hàm này dùng mốc thời gian `jv.des`, tìm đậu trong túi (`be.yr`) và tự có hồi chiêu.

**Điểm lạ (Quan sát trên mã máy)**

```
103b22f5: cmpb $0x0, 0x8(%eax)   ; eax = field +0x1c ("Tự Động Ăn Đậu")
103b22f9: jne  0x103b2504        ; BẬT  -> nhảy thẳng sang nhánh đệ
                                 ; TẮT  -> chạy nhánh so ngưỡng của sư phụ
```

- Nhánh sư phụ chỉ chạy khi công tắc "Tự Động Ăn Đậu" **tắt**.
- Nếu field `+0x08` của lớp công tắc `is` là "đang bật" (đúng như mọi chỗ khác, ví dụ `gc$$bbo` case 4), thì:
  - Bật "Tự Động Ăn Đậu" lại **tắt** việc ăn theo ngưỡng của sư phụ.
  - Để tắt, mod vẫn ăn khi HP hoặc MP dưới 10 (mặc định).
- Chưa rõ đây là lỗi của mod hay là cách hiểu công tắc khác đi. Cần kiểm khi chạy thật.

### 3.3 Xin, cho, thu đậu

Ba timer `if` (Quan sát: `ga$$bbo` case 1–3 cho chu kỳ; lambda `ga.<>c.cjo/cjp/cjq` ở VA `0x103B0C70`, `0x103B0CE0`, `0x103B0E20`, đọc bằng `objdump` và tra tên qua `dump.cs`):

| Việc | Key | Chu kỳ | Làm gì |
|---|---|---|---|
| Xin đậu | `request-pean` | **305 000 ms** (5 phút 5 s) | `clanMessage(1, "", -1)` (`-51`). Tham số đọc từ mã máy; chuỗi rỗng là `<PrivateImplementationDetails>.a.jx()` trong `strings.json`. Đây là đúng gói "xin đậu" của client gốc (Suy luận theo type 1). |
| Cho đậu | `send-pean` | **500 ms** | Duyệt danh sách tin bang (`kc.dgx/dgy`). Tin xin đậu chưa đủ số và không phải của mình (`playerId ≠ charID`, `+0x104`) thì `clanDonate(id)` (`-54`). |
| Thu đậu | `colect-pean` | **1 000 ms** | Chỉ ở map 21–23 (nhà), xem chi tiết dưới bảng. |

Chi tiết "Thu đậu":

1. Duyệt các ô có item type 6 (đậu), giới hạn 30 ô. Gọi `getItem(1, index)`, tức chuyển đậu giữa rương và túi. Suy luận: lấy đậu từ rương.
2. Nếu có cây đậu (`GameScr +0x690`) và cây đã đủ (`+0x8c` = 10, Suy luận: số đậu trên cây đạt tối đa): gửi `openMenu(4)` (NPC 4 = Đậu thần) rồi `menu(4, 0, 0)`.

**Chú ý**

- Thu hoạch chọn **dòng 0** của menu cây mà không đọc nhãn.
- Không mở cây bằng `-34` trước, khác chuỗi `-34` type 1 rồi `22` của client gốc.

### 3.4 So với mod của mình và hướng nâng cấp

Mod của mình (`BeanKeeper`, E21, E22): một chỗ duy nhất ăn đậu cho cả sư phụ và đệ.

| Việc | Mod của mình | DP |
|---|---|---|
| Ăn đậu | Qua `doUseHP` (hồi chiêu 10 s), ngưỡng %, giữ lại `beanreserve` | Ngưỡng tuyệt đối + %, không giữ lại |
| Xin đậu | Mỗi 5 phút + 1–21 s ngẫu nhiên | 305 s cố định |
| Cho đậu | Từng hạt như nút "Cho", tự cất đậu vào rương khi rương hết | Mỗi 500 ms |
| Thu hoạch | Mở `-34` rồi chọn dòng theo nhãn "Thu hoạch" | Chọn dòng 0 |

Việc nên làm:

1. **Thêm ngưỡng theo số tuyệt đối cho HP và KI là không cần.**
   - Theo nguyên tắc 2, mình chỉ giữ một ngưỡng %.
   - DP có cả 2 loại ngưỡng × 2 chỉ số × 2 nhân vật = 8 ô. Đó là ví dụ đúng cái nguyên tắc 4 muốn tránh.
2. **Ngưỡng MP riêng cho sư phụ.**
   - `eatpct` của mình đã áp cho "HP hoặc KI" chung một mức. Giữ nguyên.
3. **Không chép cách thu hoạch chọn dòng 0 hay cho đậu mỗi 500 ms.**
   - E21 của mình chọn theo nhãn để không bao giờ trúng dòng tốn ngọc.
   - Việc cho đậu đã chạy theo yêu cầu của bang.
4. **Chép thêm:** lấy đậu từ rương ra túi khi ở nhà và túi sắp hết.
   - Mình hiện chỉ có chiều ngược lại (`StashTrip.beans` cất đậu vào rương).
   - Nếu `eatbean` bật và túi ≤ `beanreserve` trong lúc đang ở nhà, mod có thể rút một chồng đậu từ rương ra. Gói `getItem` đúng như nút "Lấy" của client gốc, một lần mỗi chuyến.
   - Đây là chiến lược mod tự làm, không phải setting.

---

## 4. Auto Cộng Chỉ Số (`AutoPoint`, `gg`)

### 4.1 Người chơi thấy và chỉnh gì

**Màn "Auto Cộng Chỉ Số"** (Quan sát, `gg$$ccv`, `gg$$.ctor`, `gg$$cla`)

- Có công tắc "Trạng Thái" và ô "Chỉ Số:".
- Mặc định ô "Chỉ Số:" là **`20sd-200hp-120mp-500sd-1def`**.
- Cú pháp là chuỗi các bước ngăn bởi `-`. Mỗi bước là `<mức><hp|mp|sd|def>`, tức **mức chỉ số gốc cần đạt**, không phải số lần cộng.
- Các bước làm **theo thứ tự**. Ví dụ mặc định nghĩa là: sức đánh gốc lên 20, rồi HP gốc lên 200, rồi KI gốc lên 120, rồi sức đánh gốc lên 500, rồi giáp gốc lên 1.
- Danh sách rỗng mà bật thì mod báo "Danh Sách Chỉ Số Cần Cộng Đang Trống!" và tự tắt.
- Lưu theo tài khoản hoặc chung, key `auto_skill` (xem đầu tài liệu).

**Trong bảng tiềm năng** (Quan sát, `ii$$ctg`)

- Mỗi dòng chỉ số có nút "Cộng\nTới Mức". Khi đang chạy, nút thành "Dừng Cộng".
- Nút hỏi "Nhập Chỉ Số", tức mức đích.
- Với HP và KI, mức phải chia hết cho 20. Mức sai thì báo "Chỉ Số Không Hợp Lệ, Vui Lòng Nhập Lại!" (`gg$$bfh`).

### 4.2 Thuật toán

**Danh sách bước** (Quan sát, `gg$$bbo` case 2, `gg$$cli`; chu kỳ 100 ms đọc từ `0x42c80000`)

- Mỗi 100 ms, mod tìm **bước đầu tiên chưa đạt** (so `cHPGoc +0x528`, `cMPGoc +0x52c`, `cDamGoc +0x524`, `cDefGoc +0x530`).
- Với bước đó, mod gửi **một** gói `upPotential(type, n)` rồi chờ chu kỳ sau.
- `type`: 0 là HP, 1 là KI, 2 là sức đánh, 3 là giáp.

**Cách tính `n`** (Quan sát, `gg$$cle/clf/clg/clh`)

```
k = gói lớn nhất đủ tiềm năng (cTiemNang +0x198): 100, 10, 1 hoặc 0   // theo công thức giá của game
need = (mức đích − mức gốc) / 20      // HP, KI (mỗi lần +20)
need = (mức đích − mức gốc)           // sức đánh, giáp
n = min(k, need)
if (k == 0) dừng bước này
```

**Nút "Cộng Tới Mức"** (Quan sát, `gg$$clc`, coroutine `gg.gf$$MoveNext`)

- Mỗi chỉ số chạy một coroutine riêng, dùng cùng cách tính.
- Giữa hai gói chờ `WaitForSecondsRealtime(0,1 s)`.
- Hết tiềm năng thì báo "Không Đủ Tiềm Năng Để Nâng HP/MP/Sức Đánh/Giáp Gốc!".
- `type` 4 (chí mạng, `+0x534`) gửi một gói `upPotential(4, đích − hiện tại)` duy nhất.

### 4.3 Điểm cần lưu ý

- **`n` có thể khác 1, 10, 100.**
  - Client gốc chỉ gửi 3 giá trị đó (`Panel.java:5693-5701`).
  - DP gửi `min(k, need)`, nên khi gần mức đích sẽ ra số như 37 hoặc 3. Với chí mạng là cả hiệu số.
  - Đây là gói mang giá trị client gốc không bao giờ gửi (Quan sát).
- **Không chờ server trả `-42`** (`ME_LOAD_POINT`) giữa hai gói. Gói đi theo đồng hồ 100 ms.
  - Nếu `-42` về chậm hơn 100 ms, mức gốc còn cũ nên mod có thể gửi thừa (Suy luận).

### 4.4 So với mod của mình và hướng nâng cấp

Mod của mình (`act uppoint`, `AutoUpPotential`):

- Thao tác một lần: cộng vào **một** chỉ số tới khi hết tiềm năng.
- `n` ∈ {1, 10, 100}. Chờ `-42` rồi đợi thêm 500 ms mới cộng tiếp. Dừng khi server báo "tối đa".

Việc nên làm:

1. **Thêm "mức đích" và "chuỗi bước".**
   - Cú pháp `20sd-200hp-120mp-500sd-1def` gọn và đúng nhu cầu: cộng theo kế hoạch build, rồi tự dừng.
   - Đề xuất làm thao tác một lần `act uppoint 20sd-200hp-…`, hoặc một setting `uppointplan` nếu người chơi muốn nó chạy mỗi khi có tiềm năng mới (ví dụ trong lúc Tàn sát).
   - Setting này là "người chơi chọn build gì", nên hợp nguyên tắc 2.
2. **Giữ gói của client gốc.**
   - Khi gần mức đích, chọn gói lớn nhất trong {100, 10, 1} không vượt `need`. Không gửi `min(k, need)` tuỳ ý (nguyên tắc 1: không gói tự chế).
   - Có thể vượt đích tối đa 19 HP/KI ở bước cuối khi `need` không chia hết. Chấp nhận, hoặc dừng ở bội gần nhất.
3. **Giữ cách chờ `-42`** thay cho đồng hồ 100 ms.

---

## 5. Vòng quay ngọc rồng: tự quay (`CrackBallScr`, `bu`)

### 5.1 Người chơi thấy và chỉnh gì

**Nút và giá** (Quan sát, `bu$$bcd`, `bu$$bfc`)

- Màn vòng quay có thêm nút "Auto". Khi đang chạy, nút thành "Stop".
- Bấm "Auto" thì hỏi "Nhập số lượt quay:". Dưới ô nhập ghi giá: "<giá> vàng/1 lượt" hoặc "<giá> ngọc/1 lượt" (`AutoMenu.cmr`).

**Kiểm tra đầu vào** (Quan sát, `bu$$bfh`)

- Số < 1 thì báo "Số lượt quay không hợp lệ, vui lòng nhập lại!".
- Số hợp lệ thì ghi vào `CrackBallScr +0x24` (số lượt còn lại) và bật `+0x20` (đang tự quay).

### 5.2 Thuật toán

Quan sát, `bu$$bcc`, chạy mỗi frame của màn vòng quay.

```
if (autoSpin && GameCanvas.gameTick % 20 == 0) {
    n = min(remaining, 7);
    Service.SendCrackBall(2, n);      // -127, type 2 = quay bằng giá hiện tại, n viên
    remaining -= 7;
    if (remaining < 1) autoSpin = false;
}
```

- Mỗi 20 tick game gửi một gói, tối đa 7 viên mỗi gói, giống số viên tối đa người chơi chọn tay.
- Client gốc gửi cùng gói `SendCrackBall(2, số viên đã chọn)` (`CrackBallScr.java:375` của mình).
- Nhịp phụ thuộc FPS:
  - Ở 60 FPS là khoảng 333 ms một gói.
  - Ở FPS không giới hạn (`eu`, `AutoFPS`) có thể dày hơn nhiều.
- Không kiểm vàng/ngọc còn đủ. Không chờ server trả kết quả lượt trước.
- Bấm "Stop" (nhánh `param_3 == 2` của `bu$$bfc`) thì tắt `+0x20`.
- Lượt quay tay vẫn đi theo đường cũ: có hiệu ứng, chờ 2–3 s (`la.dvi(2000, 3000)`).

### 5.3 So với mod của mình và hướng nâng cấp

- Mình đã **xoá** nút Auto ở vòng quay khỏi client (MODS.md mục 0.6). Không có thay thế trong manager.
- Nếu muốn có lại thì làm thao tác một lần trong manager (`act crackball n`):
  - Mỗi gói `SendCrackBall(2, ≤7)` chỉ gửi **sau khi** server trả kết quả lượt trước. Đó là gói kết quả vòng quay, `bfd` của DP đặt trạng thái 3.
  - Cộng nhịp người bấm.
  - Dừng khi server báo không đủ tiền.
- Nhịp theo `gameTick` như DP không dùng được ở mình, vì `tg` (tốc game) đổi số tick mỗi giây.
- Tính năng này tiêu vàng/ngọc. Theo nguyên tắc 7, bật là đã đồng ý, không hỏi lại.

---

## 6. Điểm hook trong Panel

Phần lớn hook nằm trong **NewPanel (`ii`)**. `Panel` (`km`) chỉ có 3 chỗ (Quan sát, `xref.json`):

| Chỗ | Thêm gì | Gọi tới |
|---|---|---|
| `ii$$csw` (menu item trong túi) | "Chức Năng"; "Ngừng Auto" nếu item đang được tự dùng | `fc.bbo(15)`, `fc.chi`, `fc.bbo(2)` |
| `ii$$ctf` (menu item ở shop) | "Mua Nhiều <giá> Vàng/1" hoặc "Ngọc/1" | `fc.bbo(8)` |
| `ii$$ctg` (bảng tiềm năng) | "Cộng Tới Mức" / "Dừng Cộng" | `gg.bbo(1)` |
| `km$$dpn` (menu item ở Panel cũ) | "Fake Chỉ Số" | `fc.bbo(13)` |
| `km$$dpx` | Menu mod chính "Auto Map, Auto Skill, Auto Train, Auto Nhặt, Auto Item, …" | `gk.cme` |
| `km$$dmg` | Chụp màn hình vào `\CaptureScreen\DP*.png` | `gk.cmw` |

Bán và vứt **bằng tay** trong Panel vẫn chạy theo code gốc. Mod không chặn hộp xác nhận của server cho thao tác tay. Bản thân `AutoPick.ckn` bỏ hộp xác nhận bằng cách gửi thẳng `type 2`.

---

## 7. Tóm tắt "đáng lấy / không lấy"

| Ý của DP | Quyết định | Lý do |
|---|---|---|
| `dropids` dạng `ID-N` (vứt khi còn hạn < N ngày, option 93) | **Lấy**, giữ luồng `type 1` → `-43` → "Có" | Người chơi thật sự chọn, không đổi gói |
| `ItemGuard` theo `type` 9/10 của template option | **Lấy** | Tự phủ mọi set và dòng "$[n]" mới |
| Nhóm hiệu ứng buff (thường/bản 2, 5 món ăn) | **Lấy** cho `BuffScheduler`, kiểm live trước | Tránh dùng 2 món cho một hiệu ứng |
| Cộng tiềm năng theo chuỗi mức đích | **Lấy**, gói chỉ {1, 10, 100}, chờ `-42` | Bớt thao tác, hợp nguyên tắc 2 |
| Rút đậu từ rương khi ở nhà | **Lấy** như chiến lược của `BeanKeeper` | Bổ sung chiều còn thiếu của `StashTrip.beans` |
| Trung bình/giờ theo item trong lịch sử nhặt | **Lấy** ở manager | Không gói |
| Dùng N món, bộ đồ mặc nhanh, tự quay | Có thể làm thành thao tác một lần, chờ phản hồi server | Nguyên tắc 6 |
| Dịch chuyển tới đồ không cần TDLT, 3 gói `-7` | Không | Trái E8, E9 |
| Nhặt mỗi 551 ms, nhặt đồ người khác | Không | Trái E18; đồ bị khoá theo `playerId` |
| Gửi `useItem` type 2 thẳng | Không | Trái E19 |
| Thu hoạch chọn dòng 0 | Không | Trái E21 |
| `upPotential` với `n` tuỳ ý mỗi 100 ms | Không | Gói client gốc không gửi (nguyên tắc 1) |
| Mua nhiều, Bán nhanh, Auto Sell Gold | Không (người dùng đã xoá mua/bán) | FEATURES.md C22, C23 |
| Fake Chỉ Số | Không | Chỉ làm giả hiển thị, dễ dùng để lừa |
