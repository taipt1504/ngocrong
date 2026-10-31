# Nâng cấp Control Manager và client: bản đồ yêu cầu và kế hoạch (2026-10-31)

Nguồn: yêu cầu của người dùng ngày 2026-10-31 (bản nháp trong `docs/prompts/`, không commit). Mỗi dòng dưới đây là một
mục của yêu cầu. Các cột cho biết khoá mod đã có, nơi cần sửa (M = manager, H = hook trong game, C = mã client), tier, và
mục đó có cần benchmark A/B hay không.

Nguyên tắc vẫn giữ: CLAUDE.md mục 1–7, MODS.md mục 0. Cụ thể:
- không gói tin tự chế;
- chiến lược do mod chọn, không thành setting (người dùng chọn *được dùng* phương tiện nào, mod chọn thứ tự);
- một việc một setting;
- tính năng cũ có bản thay thì xoá;
- Tàn sát không tự dừng khi bấm phím di chuyển.

## 1. Tab Nhóm mod: đặc tả chốt (2026-10-31, lượt 2)

Đúng 13 nhóm, đúng tên và thứ tự trong task. Mỗi mục của task là một thẻ, tên thẻ theo lời task. Không có nhóm "Khác".
`ModCatalogTest` kiểm tên nhóm và tên thẻ.

Ký hiệu:
- **có**: khoá đã có, giữ.
- **mới**: phải làm. Thẻ chưa làm xong hiện mờ với nhãn "chưa làm", không có công tắc.
- **M**: khoá chỉ manager dùng, không gửi xuống game.

| # | Nhóm | Thẻ (theo task) | Khoá | Trạng thái |
|---|---|---|---|---|
| 1 | Auto luyện tập | Tàn sát | `farm` | có |
| | | Ngưỡng HP quái cần tấn công | `farmhpmin`, `farmhpmax` (0 = không giới hạn; mặc định không lọc = đánh được mọi quái trong map) | mới |
| | | Tự đánh | `ak` | có |
| | | Tự động đổi khu khi hết quái | `farmhop` | có; thêm tiêu chí "khu ít người" và bench A/B |
| | | Chỉ định quái để đánh | `farmmobs` | có |
| | | Đánh siêu quái | `farmsuper` | có |
| | | Đóng băng quái | `dbq` | có |
| | | Go back | `gb`: 0 tắt, 1 trở lại bình thường (map + khu), 2 trở lại đúng vị trí (map + khu + x,y) | 1 có; 2 mới. Go back thay "về khu cũ sau khi mất kết nối" (`sz`) |
| | | Skill auto luyện tập | `farmskill0..2` | có |
| 2 | Auto skill | Đóng băng skill | `skilllock0..2` (theo hành tinh) | mới |
| | | Skill được chọn (tự dùng khi hồi chiêu) | `autoskill0..2`; TTNL và Trị thương (7) chọn ở đây, mod tự quyết lúc dùng theo HP/KI | mới; thay `ttnl*`, `ahsnm*` |
| 3 | Auto map | Map đích | `mapgoal` (M): tự đi khi vào game hoặc áp nhóm | mới |
| | | Phương tiện | đi thường (luôn dùng), `mapcs194`, `mapcs193`; có 194 thì dùng thay đi bộ, chỉ có 193 thì dùng 193 thay đi bộ | mới; thay `Settings.capsuleMode`, `capsuleSaveHops` |
| | | Tốc chạy | `speed` | có (người dùng giữ) |
| 4 | Auto boss | Boss cần auto đánh (đánh + khoá mục tiêu) | `akb` (bật cả tấn công theo tên và focus), `bossnames` | có; gộp `fb`, `bossmode` |
| | | Rà boss | `bossscan` (M) | mới |
| | | Skill săn boss | `bossskill0..2` | mới |
| 5 | Auto nhặt | Item cần auto nhặt | `anhat`, `pickids` (trống = mọi món) | có; bỏ `pickmode`, `pickmove`, `x` (mod tự chọn) |
| | | Item auto bỏ qua không nhặt | `nopickids` | có |
| | | Item auto bỏ trong hành trang | `drop`, `dropids`: bỏ ngay khi có trong túi | đổi hành vi; bỏ `dropfree`, `dropmax` |
| 6 | Auto đậu thần | Đậu thần | `eatbean`, `eatpct`, `petpct`, `beanreserve`, `beanmax`, `thudau`, `xindau`, `chodau`, `donatereserve`, `donatemax` | có, giữ nguyên |
| 7 | Cấu hình đồ hoạ | Đồ hoạ | `xdh`, `anquai`, `anitem`, `annguoi`, `fx`, `tdhs`, `tg` | có; `td` gộp vào `tg` (cùng một biến) |
| | | Nền | `bg`, `bgpath`, `bgcolor` | có |
| 8 | Cấu hình hiển thị | Bảng thông tin | `view2..6` | có |
| | | Thông báo boss | `view1`, `bossnotice` | có |
| 9 | Auto item | Item dùng tự động | danh sách item trong túi, mỗi item có đệm giây | mới; thay `amd`, `acn`, `abh`, `abk`, `agx`, `aad`, `akt`, `itemlist`, `cskb`, `anho`, `tdlt` |
| 10 | Auto up đệ | Đánh quái khi đệ gọi | `petcall` + `petcallskill0..2` | `petcall` có; chọn skill mới |
| | | Cho đệ ăn đậu khi đệ xin | `petbean` | mới |
| | | Chống mất kết nối | `antiidle` | mới |
| | | Up đệ Kaioken | `kok` (nảy lên xuống tại chỗ) | có; bỏ `kokmode`, `koktarget`, `kokmove`, `kokmobs` |
| | | Đổi trạng thái đệ theo sức mạnh | `petgoal` (triệu), `petgoalmode` | mới; thay `petgoalm` (thoát) |
| | | Tự tắt cờ khi bị đánh | `flagoff` | mới; thay `cflag` |
| | | Tự bật cờ khi không bị đánh X phút | `flagon`, `flagonmin` | mới |
| | | Item cho đệ: TDLT và x2 tiềm năng | `pettdlt`, `petx2` (id lấy từ dữ liệu item của game) | mới |
| | | Tự tách hợp thể | `petunfuse` (khoá mới, không dùng lại `porata`) | mới; thay `porata` |
| | | Trạng thái đệ | `petmode` | có |
| 11 | Auto login | Auto login | `autologin` (M), mặc định bật | mới; thay ô "Tự đăng nhập lại" ở Sửa tài khoản |
| 12 | Auto chat | Auto chat | `atc`, `atcmode`, `atctext`, `atcdelay` | có |
| 13 | Lịch sử nhặt | Ghi lịch sử nhặt | `pickhist` (M); xem theo giờ và gộp theo item ở phần xem nhanh của tài khoản | mới |

**Xoá (người dùng chốt):**
- Không còn mặt trong task:
  - đổi khu và kiểm lag: `sz` (Go back thay), `checklag`;
  - tiêu tài nguyên: `ahs`, `ahsmax`, `sell`, `sellids`, `sellfree`, `sellmax`, `tdltbuy`, `tdltmin`, `tdltrefill`, `tdltmax`;
  - đi theo và lịch: `gsm`, `gsmname`, `onoff`, `offat`, `onat`;
  - Tàn sát và mục tiêu: `farmrest`, `kts`, `nb`, `keep`, `keepnames`, `switch`.
- Mod tự chọn hoặc có bản thay:
  - di chuyển: `xmapdelay`, `kokmode`, `koktarget`, `kokmove`, `kokmobs`, `pickmode`, `pickmove`, `x`;
  - boss: `sb`, `bosszone`, `bosshp`, `bossmode`, `fb`;
  - đệ tử: `petcallhit`, `kvt`;
  - vứt đồ: `dropfree`, `dropmax`.
- Thay bằng khoá mới (theo bảng trên): `td`, `ttnl*`, `ahsnm*`, `petgoalm`, `porata`, `cflag`, các khoá item buff, `cskb`, `anho`,
  `tdlt`.

**Chuyển dữ liệu cũ:**
- Khi đọc nhóm đã lưu:
  - `td` → `tg = 100 − td`;
  - `gb` 1 → 1;
  - `sz` 1 và `gb` chưa có → `gb` 1;
  - `Account.autoLogin` → `autologin` của nhóm (mặc định bật). Tệp xuất cũ vẫn đọc được.
- Khoá đã xoá thì bỏ khỏi nhóm.
- Hook đặt tính năng đã xoá về trạng thái trung tính khi khởi động. Ví dụ: bán kính tàn sát −1 (giá trị cũ còn trong RMS),
  né boss tắt.

## 2. Tab Tài khoản

| Mục | Hiện trạng | Việc |
|---|---|---|
| Banner gọn, đúng trọng tâm | dòng phụ "Quản lý nhiều tài khoản · …" | bỏ dòng phụ; còn logo, tên, số liệu phiên |
| JVM và số tài khoản cùng lúc | `MAX_SLOTS = 10` viết cứng; tab emulator không giới hạn | số slot tối đa trong Cài đặt; hướng dẫn `-Xmx` tính từ heap đo thật mỗi slot; `runManager` nhận `-Pxmx` |
| Nhật ký theo từng tài khoản | `ManagerLog` một luồng chung, tên tài khoản nằm trong chữ | log mang id tài khoản từ chỗ gọi; tab "Tất cả" + một tab mỗi tài khoản đang chạy |
| Xem nhanh sư phụ, đệ, hành trang | không có | H: snapshot chỉ đọc (chỉ số, đệ, túi); M: bảng xem nhanh, icon item đọc từ RMS cache của game (`<zoom>Small<iconID>`), không tải từ web |

## 3. Client game

| Mục | Việc |
|---|---|
| Hành trang 1 tab dạng lưới M×N | `nro.ui.Panel`: bỏ tab 1/2 của túi, vẽ lưới cuộn; giữ nguyên gói tin đổi chỗ / dùng item |
| Tối ưu UI/UX khác | khảo sát sau khi xong lưới hành trang |

## 4. Thứ tự làm

- **A (chỉ manager, không đụng game):** gom thẻ theo 14 nhóm và đổi tên; banner; nhật ký theo tài khoản; số slot +
  hướng dẫn JVM.
- **B (hook chỉ đọc):** xem nhanh sư phụ/đệ/hành trang; liệt kê item dùng được; lịch sử nhặt.
- **C (hook hành vi mới, có test):** ngưỡng HP, Go back 2 chế độ, Auto skill, phần mới của Auto up đệ, Rà boss.
- **D (mã client):** hành trang lưới.

Benchmark chỉ cho mục có lựa chọn thuật toán thật: tiêu chí đổi khu, chống mất kết nối. Tài khoản thật: không tiêu
ngọc/vàng, các mục CONSUMES/SPENDS mặc định tắt khi bench.

## 4b. Người dùng chốt (2026-10-31)

- Đổi khu: giữ tiêu chí hiện tại, thêm tiêu chí "khu ít người", bench A/B, giữ cái cho nhiều tiềm năng hơn.
- Auto login: giữ theo tài khoản; thẻ Auto login của nhóm mod chỉ có về khu cũ, kiểm lag, lịch.
- Auto map: giữ nguyên tắc hiện tại (qua cổng như game). Có 3 ô: đi thường, capsule đặc biệt, capsule thường.
  - Có capsule đặc biệt thì dùng nó thay vì đi bộ.
  - Không có capsule đặc biệt mà có capsule thường thì dùng capsule thường thay vì đi bộ.
  - Việc này bỏ ngưỡng "bớt được ít nhất N map" khi người chơi đã tick capsule thường.
- Làm phần B tiếp theo.

## 4c. Người dùng chốt (2026-10-31, lượt 2)

- Đúng 13 nhóm của task, không có nhóm phụ.
- Giữ tốc chạy và tốc game; mọi tính năng khác ngoài task thì xoá. Về khu cũ thuộc Go back, còn né boss thì Tàn sát đã tự chọn mục tiêu.
- Auto login chuyển vào nhóm mod, mặc định bật.
- TTNL và Trị thương gộp vào Auto skill; mod tự quyết lúc dùng.
- Lịch sử nhặt: có thẻ ghi lịch sử trong nhóm, xem ở phần xem nhanh của tài khoản.
- Item auto bỏ: bỏ ngay khi item có trong túi.
- Auto map có map đích, tự đi khi vào game.
- Ngưỡng sức mạnh: đổi trạng thái đệ, thay cho thoát game.
- Tách hợp thể: luôn giữ đệ ở trạng thái tách ra.
- Mở Capsule kì bí và Nho đưa vào danh sách Auto item.

## 5. Tiến độ

- [x] A — xem mục 6.
- [x] Cấu trúc 13 nhóm, xoá tính năng ngoài task, chuyển dữ liệu cũ, Auto login theo nhóm (lượt 2).
- [x] Các thẻ của mục 1 (lượt 3), trừ tiêu chí "khu ít người" của đổi khu (cần bench A/B).
- [x] Xem nhanh sư phụ / đệ / hành trang và lịch sử nhặt (tab Tài khoản).
- [x] D: hành trang một tab dạng lưới M×N (`Panel.paintInventory`), kiểm bằng ảnh chụp trong s101.
- [x] Tàn sát giữ nguyên lõi sau các thay đổi: s101 (farm-strategy.md mục 29).
- [x] Icon boss: hook gửi icon đầu của boss trong map (`bossicons`); manager lưu `bosses.properties`; danh sách boss chọn theo
  tên và icon.
- [x] Rương dạng lưới như hành trang (`Panel.paintBox`, chưa thử trong game).
- [x] Bench A/B đổi khu (s106, farm-strategy.md mục 30): hai cách ngang nhau, giữ cách hiện tại (đã gồm "hết quái thì sang
  khu ít người"). Sửa lỗi kẹt khi một khu từ chối.
- [x] Thử thật s107 (block 3, Vũ trụ 15, 2026-10-31):
  - Auto skill: Đẻ trứng (12) tự dùng khi hồi chiêu, rồi chọn lại skill cũ. Tàn sát vẫn đánh bằng 17.
  - Tự tách hợp thể: đang hợp thể thì dùng bông tai và tách.
  - Đổi trạng thái đệ theo sức mạnh: đệ 20 tỷ, ngưỡng 1 triệu, chuyển sang "Đi theo".
  - Auto item: không có item 381 thì báo "thiếu item 381", không dùng gì.
  - Map đích:
    - tới 93 rồi đứng yên 2 phút; Go back (chế độ 2) không kéo về map cũ, nhờ bản sửa "chuyến đi của mình";
    - đổi map đích sang 94 thì đi về 94.
  - Xem nhanh: đọc đủ sư phụ, đệ (sau khi tách hợp thể), hành trang.
  - Icon boss: thấy "Ăn trộm 2" kèm icon đầu.
  - Hành trang lưới: icon nào game chưa tải thì hiện chấm, chụp 4 s sau khi mở. Client gốc cũng xin icon từ server như vậy.
- [ ] Chưa thử thật:
  - Boss cần auto đánh, Skill săn boss: cần lúc có boss.
  - Rà boss: cần 2 tài khoản cùng server.
  - Tự tắt / bật cờ: có thể làm tài khoản bị PK.
  - Cho đệ ăn đậu khi xin, đánh quái khi đệ gọi: cần đệ tự lên tiếng.
  - Chống mất kết nối: cần đứng yên 4–7 phút.
  - Bùa x2: túi không có.
  - Rương lưới: phải về nhà.
  - Icon hành trang tải đủ: phải chờ lâu hơn.

## 6. Đã làm

**Phần A (2026-10-31):**
- `ModCatalog.CATEGORIES` = 13 nhóm theo yêu cầu (12 nhóm + "Khác"); thẻ được tách / gộp lại:
  - "Tự đánh" (`ak`) và "Go back" (`gb`) thành thẻ riêng trong Auto luyện tập;
  - "Khoá mục tiêu" sang Auto boss;
  - "Nền" gộp vào "Cấu hình đồ hoạ";
  - `sz`, `checklag` và lịch sang Auto login.
  Khoá mod và dữ liệu nhóm đã lưu không đổi.
- Nhãn trong thẻ Tàn sát bỏ tiền tố "Tàn sát v2:". Icon vẽ tay mới cho từng nhóm: skill, boss, nhặt, chat, đồ hoạ,
  đăng nhập lại.
- Banner chỉ còn logo, tên và số liệu phiên.
- Nhật ký: `ManagerLog` mang tài khoản từ chỗ gọi (`info(Account, text)`…). Tab "Tất cả" và một tab mỗi tài khoản;
  tab có cảnh báo hay lỗi chưa xem hiện ●; chọn tài khoản trong bảng thì mở tab của nó.
- Số slot: `Settings.maxSlots` (1–40, mặc định 10, lưu và xuất / nhập cùng cấu hình).
- Cài đặt → "Heap và JVM…":
  - đo heap sau GC chia cho số slot đang chạy;
  - ước số slot chứa được;
  - gợi ý `-Xmx`.
  `./gradlew runManager -Pxmx=4g`, hoặc `java -Xmx4g -jar build/libs/manager.jar build/libs/game.jar`.

**Lượt 3 (2026-10-31):**
- Auto luyện tập:
  - `farmhpmin`, `farmhpmax`: lọc theo HP đầy của quái trong `FarmPlanner.eligible`.
  - `gb` = 2: GoBack lưu chỗ đứng cuối trong map, về tới khu thì đi bộ tới đó (`AutoMove.moveTo`). Sau khi mất kết nối,
    manager gửi `act move x,y`.
- Auto map:
  - `mapgoal` (manager): đi tới khi vào game hoặc áp nhóm; sau khi mất kết nối, Go back đi trước.
  - `mapcs194`: mặc định bật. `mapcs193`: mặc định tắt, vì tiêu item.
  - Travel nhận bit cho phép: đặc biệt trước thường, mỗi lần bay tốn 1 bước.
  - `capsuleMode` cũ trong `settings.properties` được chuyển vào các nhóm một lần.
- Danh mục item:
  - hook `ItemCatalog` gửi template `id|type|icon|name|timed`; manager lưu ở `items.txt`;
  - icon là PNG game đã lưu trong RMS, đọc trên luồng game và chép vào `manager/icons/`;
  - không xin gì từ server.
- Auto nhặt:
  - chọn item theo tên và icon (`ItemPickerDialog`);
  - Tàn sát nhặt đồ của mình cũng theo danh sách nhặt / không nhặt;
  - item bỏ thì bỏ ngay.
- Auto skill (`SkillKeeper`):
  - Đóng băng skill: `GameScr.doPlayerSelectSkill` bỏ qua skill bị khoá khi chạm hoặc bấm phím tắt.
  - Skill được chọn: dùng khi hồi chiêu xong. TTNL khi HP hoặc KI ≤ 50 %, Trị thương khi HP < 70 %.
  - Mỗi giây một skill, 1,5 s sau chọn lại skill cũ.
- Auto boss:
  - `akb` đánh boss có tên trong danh sách ở mọi mức HP (sửa lỗi so tên chữ hoa) và khoá mục tiêu vào boss đó.
  - `bossskill0..2`: skill dùng khi đánh boss.
  - `bossscan` (manager): mỗi tài khoản đứng một khu; một tài khoản thấy boss thì các tài khoản khác cùng map xin vào khu đó;
    mỗi tài khoản 15 s một lần xin.
- Auto item (`itemuse` = "id:đệm,…"):
  - Chỉ có item có thời hạn: mô tả nhắc "phút", "giây" hoặc "trong vòng". Hiệu ứng nhận theo icon của item.
  - Item không chắc có icon hiệu ứng: thử một lần là dừng.
  - Không bao giờ dùng: item đổi hoặc nâng skill đệ, bông tai, capsule 193/194, TDLT, bùa x2 đệ.
  - Capsule kì bí và Nho dùng theo cách riêng.
- Auto up đệ (`PetKeeper`):
  - skill đánh giúp đệ khi đệ gọi;
  - ăn đậu khi đệ xin (nhận ra bằng chữ "đậu" trong lời đệ; chưa thử thật);
  - chống treo: đứng yên 4–7 phút thì bước 12 px;
  - đổi trạng thái khi đệ đạt ngưỡng sức mạnh;
  - tắt cờ khi bị đánh, bật lại đúng cờ đó sau N phút;
  - bùa x2 tn,sm đệ tử (1628): 30 phút một lần;
  - tách hợp thể.
- Lịch sử nhặt (`PickLog`):
  - lấy từ `Controller.ITEMMAP_MYPICK` khi server xác nhận;
  - manager ghi `accounts/<id>/picks.csv`, xem theo giờ và gộp theo item.
- Xem nhanh: sư phụ, đệ, hành trang (có icon), lịch sử nhặt.

**Icon (2026-10-31, s108–s111):**
- Server chỉ trả khoảng 100–140 icon mỗi lần đăng nhập, gần như hết ngay lúc vào game. Sau đó các yêu cầu icon không được trả
  lời (s109: 356 lần xin, 0 lần nhận).
- Client:
  - icon nhận được luôn được lưu RMS, kể cả khi ô ảnh đã bị dọn (cách của 2.5.2);
  - khi đang chơi, icon chưa có được xếp hàng và gửi lúc tải map, như 2.5.2;
  - icon tích luỹ dần qua các lần đăng nhập.
- Manager:
  - không tự xin icon nữa, để không chiếm phần của game;
  - lúc khởi động đọc icon các game trên máy đã lưu (`vj1Small<id>.rs`);
  - cắt icon từ ảnh gộp Big0–3 trong file game, theo bảng `vjNR_image`: 592 icon, trong đó có 73 icon item;
  - tên item, map, quái, icon skill lấy từ dữ liệu game kèm theo (`docs/research/data/*.tsv`).
- Bản PC (Unity) cũng tải icon từ server: trong `resources.assets` chỉ có Small1085 và Small1086, giống bản J2ME.

**Icon: nguyên nhân gốc và cách sửa (s112–s114):**
- Server chỉ trả khoảng 130 yêu cầu icon (`-67`) mỗi lần đăng nhập. s113: client gửi 258, server trả 139. Sau đó server không
  trả thêm: xin chậm (2–3 s một icon), xin sau khi đổi map, xin lại đều không có trả lời. Server cũng không gửi icon qua lệnh
  khác (`66`, `-74`). Đây là giới hạn phía server, không vượt được nếu không tự chế gói tin.
- Cách sửa:
  - Kho icon dùng chung `manager/icons/` cho mọi slot và mọi lần đăng nhập.
  - Game mới nạp nhận cả kho (`ManagerHook.putIcons` vào `SmallImage.shared`) và đọc kho trước khi xin server.
  - Icon server gửi được giữ lại (`SmallImage.fresh`, `takeFreshIcons`) và chuyển cho các game khác đang chạy.
  - Mỗi lần đăng nhập kho tăng thêm khoảng 130 icon mới.
- s114, hai lần đăng nhập liền nhau:
  - lần 2 chỉ cần xin 127 icon và được trả đủ (lần 1: xin 250, được 130);
  - hành trang hiện đủ icon;
  - kho có 282 icon.

**Kho icon cục bộ đầy đủ (2026-10-31):**
- Game đọc kho trực tiếp từ thư mục (`ManagerHook.setIconDir` → `SmallImage.iconDir`, file `<id>.png`), trước RMS và trước
  khi xin server. Không đẩy cả kho vào bộ nhớ từng slot.
- Nhập bộ icon: Cài đặt → "Nhập thư mục icon…" (chỉ thêm icon kho chưa có). Bộ x1 dùng:
  - nguồn: `data/icon/x1` của github.com/NDLong1601/nro-server, 16 063 file;
  - lấy bằng `git clone --depth 1 --filter=blob:none --sparse … && git sparse-checkout set data/icon/x1`;
  - không đưa vào repo (63 MB, tài sản của game).
  So với icon cắt từ ảnh gộp của game chính thức, 592 icon cùng id: cùng kích thước, cùng hình, chỉ lệch màu nhẹ do nén.
- Phủ được 1 446 / 1 683 icon item và 22 / 22 icon skill. Phần còn lại là item mới; server gửi dần qua các lần đăng nhập rồi
  kho tự giữ.

