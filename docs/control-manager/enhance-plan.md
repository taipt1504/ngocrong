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

## 1. Tab Nhóm mod

| Nhóm / mục | Đã có | Nơi | Tier | A/B |
|---|---|---|---|---|
| **Auto luyện tập** | | | | |
| Tàn sát | `farm`, `kts`, `farmrest` | — | SAFE | đã bench (farm-strategy.md) |
| Ngưỡng HP quái (trên / dưới) | mới: `farmhpmin`, `farmhpmax` | H (FarmPlanner lọc), M | SAFE | không: lọc thuần |
| Tự đánh mục tiêu đang chọn bằng skill đang chọn | `ak` | — | SAFE | |
| Đổi khu khi hết quái | `farmhop` | — | SAFE | **hỏi**: yêu cầu nói "khu ít người", `farmhop` hiện chọn theo tỉ lệ giết được (đã bench) |
| Chỉ đánh quái chỉ định | `farmmobs` | — | SAFE | |
| Đánh siêu quái | `farmsuper` | — | SAFE | |
| Đóng băng quái | `dbq` | — | SAFE | |
| Go back: bình thường / đúng vị trí | `gb` (BOOL, về map + khu) | H (GoBack lưu thêm x,y), M (BOOL → ENUM, chuyển dữ liệu cũ 1 → 1) | SAFE | không |
| Skill luyện tập theo hành tinh | `farmskill0..2` | — | SAFE | |
| **Auto skill** | | | | |
| Skill đóng băng (không bấm được) | mới: `skilllock` | H (chặn ở `GameScr.doUseSkill`/phím tắt) | SAFE | không |
| Skill tự dùng khi hồi xong | mới: `autoskill0..2` (+ `ttnl`, `ahsnm` đã có) | H | SAFE | không |
| **Auto map** | "Đi tới map…" + Cài đặt `capsuleMode` (Travel: 194 đặc biệt, 193 thường, đường ngắn nhất) | M: đưa lựa chọn capsule vào tab Nhóm mod | 193 = CONSUMES | đã có quy tắc: 194 > 193 > đi |
| "Di chuyển bằng dịch chuyển qua các map, không đi hay bay" | Travel dịch chuyển tới cổng (teleport trong map) rồi qua cổng như game | — | | qua map không qua cổng/capsule/NPC là gói tin tự chế: không làm |
| **Auto boss** | | | | |
| Boss cần đánh + khoá mục tiêu | `bossnames`, `akb`, `bossmode`, `bosshp`, `fb`, `keep`, `keepnames` | M: gom một thẻ | SAFE | |
| Rà boss nhiều tài khoản | `sb` chỉ một tài khoản dò | M (đọc `bosses` của từng slot, ra lệnh đổi khu cho cả nhóm) + H (lệnh đổi khu đã có) | SAFE | không |
| Skill săn boss | mới: `bossskill0..2` | H | SAFE | |
| **Auto nhặt** | `anhat`, `pickmode`, `pickids`, `nopickids`, `x`, `pickmove`; bỏ: `drop`, `dropids` | M: chọn item theo tên + icon | bỏ = SPENDS | |
| **Auto đậu thần** | `bean` | giữ nguyên | | |
| **Cấu hình đồ hoạ** | `light` + `background` | M: đổi tên, gộp | SAFE | |
| **Cấu hình hiển thị** | `views` | M: đổi tên | SAFE | |
| **Auto item** | `amd`, `acn`, `abh`, `abk`, `agx`, `aad`, `akt`, `itemlist`, `cskb`, `anho`, `tdlt` | H: liệt kê item dùng được trong túi; M: chọn từ danh sách, đệm giây mỗi item | CONSUMES | |
| **Auto up đệ** | | | | |
| Đánh quái gần nhất khi đệ gọi | `petcall`, `petcallhit` | — | | |
| Cho đệ ăn đậu khi đệ xin | `petpct` (theo % HP đệ) | H: nghe tiếng xin đậu của đệ | CONSUMES | |
| Chống mất kết nối (di chuyển ngắn) | mới: `antiidle` | H | SAFE | ngưỡng thời gian: đo |
| Up đệ Kaioken | `kok`, `kokmode`… | — | | |
| Đổi trạng thái đệ ở ngưỡng sức mạnh | `petgoalm` (thoát), mới: `petgoalmode` | H/M | SAFE | |
| Tắt cờ khi bị đánh / bật lại sau X phút | `cflag` (theo người treo cờ) | H: thêm điều kiện bị đánh, `cflagmin` | SAFE | |
| TDLT và x2 tiềm năng cho đệ | mới | H | CONSUMES | |
| Tự tách hợp thể | `porata` (giữ hợp thể) | H: thêm chế độ tách | SAFE | |
| Trạng thái đệ | `petmode` | — | | |
| **Auto login** | tự đăng nhập theo tài khoản (`Account.autoLogin`), `sz`, `checklag`, lịch `onoff` | M | | **hỏi**: giữ theo tài khoản hay chuyển sang nhóm (một setting) |
| **Auto chat** | `chat` | giữ nguyên | | |
| **Lịch sử nhặt** | `stat.mydrops` chỉ là số đếm | H: phát sự kiện nhặt (id, số lượng, giờ); M: lưu file theo tài khoản, xem theo giờ và gộp theo item | | |

Còn lại không có trong yêu cầu, giữ trong nhóm "Khác": hồi sinh bằng ngọc, đi theo nhân vật, lịch tắt/bật, bán đồ,
TTNL, hồi máu Namek (hai cái sau thuộc Auto skill).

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

## 5. Tiến độ

- [x] A — xem mục 6.
- [ ] B, C, D.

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
