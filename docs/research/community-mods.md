# Mod cộng đồng NRO và game tương tự: ý tưởng tính năng mới (2026-11-02)

Tài liệu này bổ sung cho `docs/research/external.md` mục 4 và `docs/research/proposals.md`. Những gì đã có ở hai file đó (Mod Cộng Đồng pk9r, KaioMod/SuperMod CuiBapVH, XmapNRO, DataNRO, bài Mod PC v166 của nomi.dev) không nhắc lại. Danh sách ý tưởng đã loại mọi mục đã có trong `ModCatalog.java` hoặc `proposals.md`. Mục 3 ghi rõ những gì tìm được nhưng trùng với tính năng sẵn có.

Cách làm: chỉ đọc README, mô tả trang web và chuỗi văn bản trong mã nguồn công khai (qua GitHub API). Không tải, không chạy bất kỳ APK, JAR, EXE hay DLL nào. Danh sách tính năng của các trang gavl.io.vn là bản tóm tắt do công cụ đọc trang trả về, có trích vài cụm nguyên văn, không phải bản chép nguyên văn. Ngày ghi dấu ~ là ngày quy đổi từ mốc tương đối ("1 tháng trước") tính từ 2026-11-02.

## 1. Mod NRO mới tìm thấy

Các mod gom theo dòng họ mã nguồn, vì phần lớn là bản sửa của vài gốc chung.

### 1.1 GaMod (Gà Tập Chơi, GitHub Mrk4tsu)

- Nền tảng: client Unity của TeaMobi, bản Windows và Android (APK ARMv7, ARM64).
- Phiên bản: 250v5 (~2026-10-02), 250v6 (~2026-11-01). Có thêm bản vá Android (~2026-10-12).
- Nguồn: https://gavl.io.vn/mod , https://gavl.io.vn/mod/mod-ngoc-rong-online-version-250v5 , https://gavl.io.vn/mod/mod-ngoc-rong-online-250v6-1 , https://gavl.io.vn/mod/ban-va-fix-va-update-them-mot-so-chuc-nang . Tác giả liên kết tới https://github.com/Mrk4tsu (có repo `Dragonboy` cũ 2024 và một diễn đàn chia sẻ mod NRO).
- Tính năng theo mô tả (tóm tắt):
  - Chiến đấu: tàn sát quái và boss, tự đánh, farm khu PK, né siêu quái, đóng băng quái phía client, tự dùng skill, tự dùng thuốc theo ngưỡng HP/MP, tự hồi sinh, tự đổi mục tiêu.
  - Nhặt: lọc theo chủ, chỉ ngọc, theo id hoặc loại, giới hạn số lần nhặt.
  - Di chuyển: A* giữa các hành tinh, đổi khu nhanh, waypoint, dịch tới NPC hoặc id, về vị trí đã lưu, chống mất kết nối, phím J/K/L đổi map tức thì sang cổng trái/giữa/phải.
  - Tiến trình: "Auto Quest" tự nhận diện tân thủ, làm "chuỗi nhiệm vụ Mộc nhân, đùi gà, sao băng, quái bay, Ngưu Ma Vương, ngọc rồng 7 sao", "tự mở quà và trang bị đồ"; nhiệm vụ vàng hằng ngày; up đệ; nhập ngọc rồng; cộng tiềm năng (nút trong bảng kỹ năng); đậu thần ("xin đậu siêu tốc (bypass 5 phút)", cho đậu bang, thu hoạch).
  - Boss: thông báo boss, "vẽ tia chỉ đường màu đỏ tới Boss trong khu", "lịch sử diệt Boss", rà boss nhiều tài khoản.
  - Hiển thị: VSync, giới hạn FPS 15–240, giảm đồ hoạ, "ẩn phụ kiện giảm lag", map/toạ độ/đồng hồ, danh sách người trong khu, bảng đệ tử, "hiệu ứng trạng thái (CharEffect)", bảng đo hiệu năng (F9/F10).
  - Tiện ích: "Đổi nhanh & cài đặt 4 bộ trang bị (Set 1 – Set 4)" (phím S), mua số lượng lớn ở shop NPC, auto captcha, giả vật phẩm/tên/trang phục, quản lý nhiều tài khoản có chế độ riêng tư khi stream, bộ gõ TELEX, "Nhấn F12 để dừng ngay toàn bộ Auto".
  - "PowerReducer": "Dịch chuyển bám mục tiêu map tương lai", "tự hủy và lặp vô hạn".

### 1.2 DragonBoy237 (zefoxs) và các bản sao

- Nền tảng: client Java J2ME bản 237 (cùng họ với client của repo này).
- Ngày: commit cuối 2026-05-19. Bản sao cùng mã: `Chisato012/Mod-NRO237-Java`, `ngoctienz/NRO_JAVA237`.
- Nguồn: https://github.com/zefoxs/DragonBoy237 (thư mục `src/mod/Auto/Modules/`, `src/mod/Xmap/`).
- Tính năng (từ chuỗi trong mã):
  - `AutoSKHManager`: "Tự bán đồ rác", "Tự cất đồ VIP", "Tự mua TDLT", "Tự dùng TDLT".
  - `AutoPets`: đậu cho đệ theo % HP/MP đệ, "Auto Kok", "Auto cờ đen", "Né boss" ("Phát hiện boss! Chuẩn bị đổi khu..."), "Trị thương" (Namek hồi cho đệ), "Thoát khi SM đệ", "Tự động hồi sinh ngọc".
  - `AutoBoss`: dò boss theo danh sách tên, "Auto dịch theo boss", "Auto gim boss", "Auto tấn công boss".
  - `AutoItem`: danh sách item buff đặt tên sẵn (Bổ huyết, Bổ khí, Cuồng nộ, Giáp xên, Khẩu trang, Ẩn danh, Cỏ 4 lá, Máy dò, đồ ăn sự kiện, "Mở cskb", "Búa x2 đệ").
  - `AutoPoint`: cộng tiềm năng tới mức HP, MP, Sức đánh, Giáp, Chí mạng mong muốn.
  - `AutoTrainNewAccount`: tân thủ, "nhận quà", Karin, "Thưởng Bùa 1h ngẫu nhiên".
  - `AutoSellTrash`: giữ lại đồ có tên chứa "hủy diệt", "thiên sứ", "thần" và id 521, 1523, 1524.
  - Ngoài ra: AutoLogin, AutoChat, AutoBuy, Xmap (A*).

### 1.3 Họ Mod Kòi (Kòi Octiiu957 / Dũng Phạm)

- **Mod Kòi NRO v222** (`EHVNArchive/ModKoiNRO`).
  - Nền tảng: Unity C#. Commit cuối 2022-10-30; chuỗi phiên bản trong mã "2.0.6 - 06/04/2022".
  - Nguồn: https://github.com/EHVNArchive/ModKoiNRO
  - Tính năng (chuỗi trong `MainMod.cs`, `AutoItem.cs`): Auto Train, Auto Skill, Auto Pick, Auto Pean, Auto Point, Auto Map, Auto Chat, "Auto Hồi Sinh", "Auto Vào NRD", "Auto T77", "Auto Khống Chế", "Auto Bom Pic Poc", "Tàn Sát Người", "Khoá Mục Tiêu" theo charID, "Hợp Thể Khi HP Dưới", "Tấn Công Boss", "Thông Báo Boss", danh sách người trong map, giảm đồ hoạ, hiện "Bị TDHS: N giây", Auto Item có mua/bán theo số lượng và delay. Kèm liên kết bán tài khoản, vàng, ngọc.
- **thanhei/MOD_NRO** (gốc Kòi ghép thêm mã Mod Cộng Đồng).
  - Nền tảng: Unity C#. Commit cuối 2026-10-02.
  - Nguồn: https://github.com/thanhei/MOD_NRO
  - Tính năng thêm: `AutoInventoryPass` (tự bật ô nhập mã bảo vệ khi server báo "Chức năng bảo vệ đã được bật"), `AutoLogin` (đăng nhập lại rồi về map, khu, vị trí cũ; mỗi tab nhớ tài khoản riêng), `ModSkin` (đổi ngoại hình phía client: đầu, thân, chân, ván bay, đeo lưng), `AutoTrain` có "Đánh Ảo", "Né Siêu Quái", "Về Nhà Khi MP Dưới", "Tàn Sát Theo Vị Trí", "Goback Tọa Độ", `AutoManagerData` (quản lý nhiều tài khoản).
- **Mod Cường Lê** (`cuongle4399/Mod-nro-unity`, dựa trên Kòi).
  - Nền tảng: Unity, build Android/PC. Commit cuối 2025-08-16.
  - Nguồn: https://github.com/cuongle4399/Mod-nro-unity
  - Tính năng thêm (chuỗi trong `ModProCuongLe.cs`, `AutoTrain.cs`, `AutoboMong.cs`, `AutoEpNro.cs`, `AutoMap.cs`):
    - "Auto bò mộng": nhiệm vụ hằng ngày Bò Mộng (pem quái, nhặt vàng, pem người), tự bỏ nhiệm vụ không muốn làm, chọn map up vàng; mô tả kèm "bug nv pem người" bằng cách tự đấm bản thân.
    - "Auto mặc sét 1 khi khỉ, khỉ sịt mặc sét 2".
    - "Cất đồ sao,kh,TL khi full ht", "Cất đồ kh+ spl vào rương", "Bán đồ rác khi full ht".
    - "Ép toàn bộ nro về N sao" (ép ngọc rồng hàng loạt).
    - "Auto leo Tháp Whis", "Auto map Boss trứng mabu", "Farm boss napa", "Auto tìm boss Hirde".
    - "Auto trị thương bản thân (namek)", "Auto Up Kaioken", "Tự động pem khi đệ sủa".
    - "Auto Cờ đen chống địch", "Chế độ đồ sát người", "Tiêu diệt all người bật cờ".
    - "Train Fake TDLT", "vượt địa hình", "Thông Tin up vàng".
    - AutoMap: tự ăn đùi gà, thu đậu, dùng capsule; chặn đường qua map 154/155/166 khi sức mạnh dưới 40 tỷ hoặc 60 tỷ.

### 1.4 Repo nhỏ

| Mod | Nền tảng | Ngày (commit cuối) | Tính năng | Nguồn |
|---|---|---|---|---|
| datletechh/dragonboy-mod | Unity C# | 2025-05-14 | AutoMap, AutoPean, AutoSkill; bảng map/khu/giờ; danh sách người trong map (bấm để dịch tới); danh sách boss tách từ chat VIP "BOSS … vừa xuất hiện tại …" kèm số giây từ lúc xuất hiện, tô đỏ boss ở map hiện tại; HP mục tiêu và "Bị TDHS: N giây" | https://github.com/datletechh/dragonboy-mod |
| lenguyen144/NRO-Mod | Harmony patch (C#) | 2026-05-30 | AutoAttack, AutoDau, AutoSkill, autoLoot; `MarkingFeature`: đánh dấu từng con quái cụ thể (theo id cá thể trong map) và chỉ đánh những con đó | https://github.com/lenguyen144/NRO-Mod |
| ltbh190207/Mod-Nro (ModLord) | Unity C# | 2025-12-15 | Auto Train, Auto Pick, Auto Item, Auto Map, Boss, Tự đánh, Đồ hoạ, "Auto GSM" | https://github.com/ltbh190207/Mod-Nro |

Bản sao của Mod Cộng Đồng pk9r (`IceWolf0110/nro`, `nghialvm/nro-client`) không ghi riêng vì pk9r đã có ở external.md mục 4. Tuy vậy, đọc lại mã pk9r thấy vài mục external.md chưa liệt kê: `SkipSpaceship` (bỏ cảnh tàu vũ trụ), menu bộ trang bị (`OpenSetsMenu`), `PickMob_LimitPickTimes` (giới hạn số lần thử nhặt một món), `CharEffect` (đếm thời gian thôi miên, khiên, trói, hoá đá, TDHS, ngọc rồng sao đen trên mục tiêu), bộ gõ tiếng Việt, xuất dữ liệu game ra JSON.

### 1.5 Chưa đọc được nội dung (chỉ thấy tiêu đề hoặc đoạn trích)

Các mục sau không được coi là nguồn xác nhận tính năng.

- `HuynhLoc2004/tools_nro`: repo trả 404. Đoạn trích tìm kiếm ghi "DragonBoy 2.5.0 PC", phím F2 mở bảng mod, J/K/L dịch map, auto nhặt, đậu, item, hồi sinh, đóng băng quái.
- Dũng Phạm "MOD DP 250" (https://dungpham.com.vn/tools/131): trang chỉ trả về tiêu đề. Đoạn trích tìm kiếm ghi bản 2.5.0, PC/APK/iOS, cập nhật 27/09/2026.
- TuanXinh.com (bán tool theo tuần/tháng: auto nhặt ngọc, auto up sức mạnh): tên miền không phân giải được.
- YouTube https://www.youtube.com/watch?v=SydA5aoK10Y : chỉ đọc được tiêu đề "Auto Úp Đệ, Auto Úp Đồ Sao, Auto Úp Cskb".
- modkrt.blogspot.com: bài 2019 cho bản NRO 167 Premium v8, cũ.
- gavl.io.vn "MOD Auto PRO NRO HOT": dành cho server lậu, bỏ qua.

### 1.6 Game tương tự

- **Ninja School Online (TeaMobi)**:
  - `tungdxb696969-collab/ninja-school-account-manager` (2026-06-15): quản lý nhiều tài khoản, bật/tắt emulator, tự đăng nhập, theo dõi trạng thái, "Lập lịch chạy – Bật các tab theo thời gian".
  - `cudhuy/modNSO-148` (2026-10-09): README nhắc auto chat, tàn sát, quạt buff, "né anticheat", và một EXE điều khiển đồng loạt nhiều cửa sổ emulator (không mở, không chạy).
  - `nomi-san/nso-pc`: chỉ là mã nguồn dịch ngược, không có danh sách tính năng.
- **OpenKore (bot Ragnarok Online, mã nguồn mở)**: dùng để lấy ý tưởng QoL.
  - `storageAuto`: tự cất đồ khi chết, chạm giới hạn mang hoặc hết vật phẩm.
  - `teleportAuto_hp`: tự thoát khi HP dưới ngưỡng và đang bị quái đánh.
  - `avoidList`, `avoidGM_*`: phản ứng khi người trong danh sách hoặc GM tới gần; có danh sách bỏ qua.
  - `buyAuto`, `equipAuto`, `autoSwitch`: tự mua, tự mặc, đổi trang bị theo tình huống.
  - `follow`: tài khoản phụ đi theo một nhân vật.
  - `attackAuto notWhile storageAuto`: dừng đánh khi đang đi cất đồ.
- **Hiệp Sĩ Online, Avatar (TeaMobi)**: chỉ tìm thấy repo server (ví dụ `ALKAstraverse/hso-server`, `baocongx4/avatar`), không có danh sách tính năng mod client.
- MapleStory: không tìm được nguồn công khai đáng tin, nên không dùng.

## 2. Ý tưởng mới (chưa có trong ModCatalog hoặc proposals.md)

Ký hiệu cột "Gói": ✓ nghĩa là chỉ dùng gói mà client gốc vẫn gửi khi người chơi tự làm cùng việc đó (cùng luồng UI, cùng nhịp). Ý tưởng ✗ nằm ở mục 4. Bậc "tiêu tài nguyên" ứng với `Tier.CONSUMES` của catalog: tiêu vàng, ngọc hoặc vật phẩm, cần rào chắn theo MODS.md mục 5.1.

Tên trường dữ liệu lấy từ `src/dragonboy252/java` (đã grep) hoặc từ proposals.md. Chỗ nào chưa xác minh tên trường thì mô tả bằng lời.

### 2.1 Tàn sát / farm

| # | Ý tưởng | Giá trị cho người chơi | Dữ liệu client | Gói | Nguồn |
|---|---|---|---|---|---|
| C1 | **Về nhà hồi phục khi hết đậu.** Khi HP hoặc KI dưới ngưỡng an toàn và không còn đậu (đã xin đậu bang mà chưa có), mod về nhà bằng capsule hoặc đi bộ, chờ hồi rồi để Go back đưa về chỗ cũ. Đây là hành vi mod tự làm, không thêm setting. | Phiên treo không chết lặp lại khi hết đậu, không mất thời gian hồi sinh. | `Char.cHP/cHPFull`, `cMP/cMPFull`, số đậu trong túi, `GoBack` | ✓ (dùng capsule, đi qua cổng như người chơi) | Mod Cường Lê và thanhei "Về Nhà Khi MP Dưới"; OpenKore `teleportAuto_hp` |
| C2 | **Hồi sinh bằng ngọc khi chết** trong lúc săn boss hoặc ở map xa, thay vì về nhà. Mặc định tắt. | Không mất vị trí tranh boss, không phải đi lại. | Hộp thoại hồi sinh của server, số ngọc | ✓, **tiêu tài nguyên** | DragonBoy237 "Tự động hồi sinh ngọc"; Mod Kòi "Auto Hồi Sinh" |
| C3 | **Đánh dấu cụm quái cụ thể** (theo id cá thể trong map) để Tàn sát chỉ đánh những con đó. Lưu ý: có thể trái nguyên tắc 2 (toạ độ đứng là việc của mod). Chỉ nên làm nếu benchmark cho thấy lõi tự chọn không đạt. | Đứng một chỗ, ít di chuyển ở map địa hình xấu. | `vMob`, `Mob.mobId`, `TileMap.mapID` | ✓ | lenguyen144 `MarkingFeature`; Mod Cường Lê "Tàn Sát Theo Vị Trí" |

### 2.2 Boss

| # | Ý tưởng | Giá trị | Dữ liệu client | Gói | Nguồn |
|---|---|---|---|---|---|
| C4 | **Lịch sử diệt boss.** Ghi boss mình hạ hoặc tham gia đánh: tên, map, khu, giờ, đồ nhặt được (nối với `pickhist`). Xem ở tab Tài khoản. | Biết boss nào đáng săn, tỉ lệ rơi thực tế. | Thông báo boss (`chatVip`), boss biến khỏi map lúc mình đang đánh, `pickhist` | ✓ (chỉ đọc) | GaMod "lịch sử diệt Boss" |
| C5 | **Tia chỉ đường tới boss trong khu**, vẽ từ nhân vật tới boss khi boss ở ngoài màn hình. | Người chơi tay tìm boss nhanh hơn ở map rộng. | Danh sách nhân vật trong map, nhận diện boss như `BossNotify` | ✓ (chỉ vẽ) | GaMod "vẽ tia chỉ đường màu đỏ tới Boss" |
| C6 | **Mở rộng Săn boss sự kiện sang boss định kỳ**: Hirudegarn (22h), Napa, trứng Mabu. Một mục chọn mỗi boss, như cách `evzombie`/`evbima` đang làm. | Không cần canh giờ. | Giờ hệ thống, `TileMap.mapID`, danh sách boss trong khu | ✓ (đi và đánh qua đường của game) | Mod Cường Lê "Auto tìm boss Hirde", "Farm boss napa", "Auto map Boss trứng mabu" |
| C7 | **Né boss cả khi không Tàn sát** (lúc up đệ Kaioken, treo cờ, đứng yên): boss lạ vào khu thì đổi khu. Hiện catalog chỉ né khi Tàn sát bật. Client đã có lớp `nro/mod/auto/AvoidBoss.java` (đổi sang khu kề bên) nhưng không có key nào trong catalog bật nó. Nên gộp vào hành vi sẵn có, không thêm setting. | Đệ và sư phụ không bị boss giết khi treo. | Danh sách boss trong khu, `requestChangeZone` | ✓ (một yêu cầu đổi khu như người chơi) | DragonBoy237 `AutoPets` "Né boss" |

### 2.3 Di chuyển

| # | Ý tưởng | Giá trị | Dữ liệu client | Gói | Nguồn |
|---|---|---|---|---|---|
| C8 | **Bỏ cảnh tàu vũ trụ khi đổi hành tinh.** Đây là việc mod tự làm (nguyên tắc 2: bỏ animation), không phải setting. Cần đo xem client gốc có gửi gói nào sau khi cảnh kết thúc; nếu có, vẫn gửi đúng gói đó, chỉ bỏ phần vẽ. | Đổi hành tinh nhanh hơn vài giây mỗi lần. | Lớp `Teleport`, cờ `isTeleport` trong client | ✓, cần kiểm nhịp gói | pk9r `SkipSpaceship` |

### 2.4 Nhặt đồ / đồ đạc

| # | Ý tưởng | Giá trị | Dữ liệu client | Gói | Nguồn |
|---|---|---|---|---|---|
| C9 | **Cất đồ giá trị vào rương khi hành trang gần đầy.** Khi túi còn ít ô, mod về nhà, chuyển đồ có sao, +N, set kích hoạt, sao pha lê vào rương, rồi Go back. Dừng đánh trong lúc đi cất. | Treo cả đêm không bị đầy túi, không phải bán hay bỏ đồ tốt. | `Char.arrItemBag`, `arrItemBox`, `Service.getItem(type, id)` (đường chuyển túi sang rương của bảng rương), option 102/107/72/127–144 | ✓ (cùng thao tác trong bảng rương) | Mod Cường Lê "Cất đồ sao,kh,TL khi full ht"; DragonBoy237 "Tự cất đồ VIP"; OpenKore `storageAuto` |
| C10 | **Tự mặc bộ đồ theo trạng thái.** Người chơi lưu hai bộ trong manager; mod tự mặc bộ 1 khi biến khỉ và bộ 2 khi hết khỉ. Mỗi tick gửi một lệnh mặc. Nhận biết hoàn cảnh là việc mod (nguyên tắc 3), setting chỉ là nội dung hai bộ. | Tận dụng chỉ số đồ khỉ mà không phải đổi tay. | `Char.isMonkey`, `arrItemBody`, `arrItemBag`, `Service.useItem` (đường mặc đồ của hành trang) | ✓ | Mod Cường Lê "Auto mặc sét 1 khi khỉ, khỉ sịt mặc sét 2" |
| C11 | **Đổi nhanh bộ trang bị từ manager.** Nút "Mặc bộ N" trong Control Manager cho từng slot hoặc cả nhóm. | Chuyển đồ farm/đồ săn boss cho cả nhóm bằng một bấm. | Như C10 | ✓ | GaMod "4 bộ trang bị"; pk9r `OpenSetsMenu` |
| C12 | **Giới hạn số lần thử nhặt một món.** Món nhặt không được (của người khác, server từ chối) sau N lần thì bỏ qua. Đây là hành vi mod tự làm, không phải setting. | Bớt gói thừa, nhân vật không đứng kẹt cạnh đồ không nhặt được. | Đồ rơi trong map, phản hồi nhặt của server | ✓ (bớt gói) | pk9r `PickMob_LimitPickTimes`; GaMod "giới hạn số lần nhặt" |
| C13 | **Tự mở quà và mặc đồ tốt hơn** cho nhân vật mới: mở hộp quà nhận được, so chỉ số rồi mặc món tốt hơn đồ đang mặc. | Tân thủ khỏi phải mở túi từng lần. | `arrItemBag`, `arrItemBody`, `ItemOption`, `Service.useItem` | ✓ | GaMod Auto Quest "tự mở quà và trang bị đồ" |

### 2.5 Đệ tử

| # | Ý tưởng | Giá trị | Dữ liệu client | Gói | Nguồn |
|---|---|---|---|---|---|
| C14 | **Hợp thể khi HP sư phụ dưới ngưỡng**, dùng bông tai Porata. Bổ sung cho `petunfuse` (tự tách). Chỉ làm khi có bông tai. | Sống sót khi bị boss hoặc quái mạnh đánh. | `cHP/cHPFull`, bông tai trong túi, trạng thái hợp thể | ✓ (dùng item như người chơi) | Mod Kòi "Hợp Thể Khi HP Dưới" |

### 2.6 Nhiệm vụ

| # | Ý tưởng | Giá trị | Dữ liệu client | Gói | Nguồn |
|---|---|---|---|---|---|
| C15 | **Nhiệm vụ hằng ngày Bò Mộng**: nhận nhiệm vụ, tự đi tới map quái hợp lệ, đánh hoặc nhặt đủ số, về trả. Tự bỏ loại nhiệm vụ không làm được (pem người) bằng lựa chọn có sẵn trong menu NPC. Không dùng mẹo tự đấm bản thân. | Lấy thưởng hằng ngày mà không tốn thao tác. | Menu NPC, `Service.confirmMenu`, `taskMain`, Xmap | ✓ | Mod Cường Lê `AutoboMong`; GaMod "nhiệm vụ vàng hằng ngày" |
| C16 | **Tham gia hoạt động theo giờ**: Ngọc rồng sao đen (20h–21h), Doanh trại (theo bang, 1 lần/ngày), BDKB, Mabu (12h–13h). Đi tới NPC và chọn mục vào như người chơi; sau đó dùng Tàn sát sẵn có. | Không bỏ lỡ phần thưởng định kỳ. | Giờ hệ thống, menu NPC, thông tin bang, `TileMap.mapID` | ✓ | Mod Kòi "Auto Vào NRD"; external.md mục 3 (lịch hoạt động) |
| C17 | **Leo tháp Whis**: thách đấu lặp tới khi thua, ghi tầng đạt được. | Lên hạng tháp không cần ngồi canh. | Menu NPC Whis, kết quả trận | ✓ (cần xác minh luồng tháp trên client 250) | Mod Cường Lê "Auto leo Tháp Whis" |

### 2.7 Thông tin / HUD

| # | Ý tưởng | Giá trị | Dữ liệu client | Gói | Nguồn |
|---|---|---|---|---|---|
| C18 | **Đồng hồ hiệu ứng trên mục tiêu và trên mình**: còn bao nhiêu giây bị TDHS, thôi miên, trói, hoá đá, khiên, socola. Proposals 1.2 chỉ nói buff/item của mình. | Biết lúc nào boss hết choáng, lúc nào mình thoát khống chế. | `Char.isFreez`, `freezSeconds`, `blindEff` và các cờ hiệu ứng khác trong `Char` | ✓ (chỉ vẽ) | pk9r `CharEffectMain`; datletechh và Mod Kòi "Bị TDHS: N giây" |
| C19 | **Bảng hiệu năng từng slot trong manager**: FPS, thời gian khung hình, RAM của emulator. | Biết slot nào làm máy chậm khi chạy nhiều tài khoản. | Số đo phía emulator | ✓ (không gửi gói) | GaMod bảng đo hiệu năng F9/F10 |

### 2.8 Cảnh báo

| # | Ý tưởng | Giá trị | Dữ liệu client | Gói | Nguồn |
|---|---|---|---|---|---|
| C20 | **Người lạ vào khu thì đổi khu.** Mở rộng proposals 2.1 (mới chỉ cảnh báo và dừng). Tài khoản cùng nhóm trong manager tự nằm trong danh sách bỏ qua. | Treo không bị người khác báo cáo hay PK. | Gói `-5` thêm người chơi, danh sách tài khoản của nhóm, `requestChangeZone` | ✓ | OpenKore `avoidList`, `avoidList_ignoreList`, `avoidGM_*` |
| C21 | **Cảnh báo bị người chơi đánh**: phân biệt sát thương từ người chơi với từ quái, báo về manager kèm tên kẻ đánh. Proposals 2.4 chỉ báo HP thấp. | Phản ứng kịp khi bị PK, biết ai đánh. | `cTypePk`, gói HP của mình, nhân vật tấn công | ✓ (chỉ đọc) | Mod Cường Lê "Auto Cờ đen chống địch" (ý tưởng gốc) |

### 2.9 Kinh tế (không giao dịch)

| # | Ý tưởng | Giá trị | Dữ liệu client | Gói | Nguồn |
|---|---|---|---|---|---|
| C22 | **Mua TDLT khi hết** (rồi `tdlt` dùng như hiện tại). Có trần số vàng/ngọc mỗi phiên. | Tàn sát không rơi về chế độ đi bộ giữa đêm. | `Service.buyItem(type, id, quantity)`, vàng/ngọc hiện có | ✓, **tiêu tài nguyên** | DragonBoy237 "Tự mua TDLT" |
| C23 | **Mua số lượng ở shop NPC** (đậu, bùa, thuốc) theo số người chơi nhập trong manager. Mỗi lần mua đúng một gói như UI gốc. | Khỏi bấm mua lặp lại. | `Service.buyItem` | ✓, **tiêu tài nguyên** | GaMod "mua số lượng lớn"; Mod Kòi AutoItem "Nhập số lượng mua"; OpenKore `buyAuto` |

### 2.10 Tiện ích

| # | Ý tưởng | Giá trị | Dữ liệu client | Gói | Nguồn |
|---|---|---|---|---|---|
| C24 | **Nút dừng khẩn cấp** trong Control Manager: tắt mọi auto của một slot hoặc cả nhóm ngay lập tức. Theo nguyên tắc 6, không làm phím F12 trong game. | Thoát nhanh khi thấy bất thường (captcha, GM, người lạ). | Kênh `ModControl` | ✓ (không gửi gói game) | GaMod "Nhấn F12 để dừng ngay toàn bộ Auto" |
| C25 | **Tự mở ô nhập mã bảo vệ hành trang** khi server báo chức năng bảo vệ đã bật, rồi đưa cửa sổ lên trước. Không lưu mã bảo vệ (đó là bí mật như mật khẩu). | Khỏi phải mở bảng tìm ô nhập. | Thông báo hệ thống, ô nhập của Panel | ✓ (chỉ mở UI) | thanhei `AutoInventoryPass` |
| C26 | **Chế độ riêng tư trong manager**: che tên tài khoản và tên nhân vật khi chia sẻ màn hình. Cũng hợp với quy định repo không để lộ tên tài khoản. | Stream, chụp màn hình an toàn. | Dữ liệu hiển thị của manager | ✓ (không gửi gói) | GaMod "chế độ riêng tư khi stream" |
| C27 | **Bộ gõ tiếng Việt (TELEX) trong ô chat của emulator.** Giá trị thấp. | Chat có dấu trên PC. | Ô nhập `ChatTextField` | ✓ | pk9r `OpenVietnameseInputMenu`; GaMod |

### 2.11 Đa tài khoản

| # | Ý tưởng | Giá trị | Dữ liệu client | Gói | Nguồn |
|---|---|---|---|---|---|
| C28 | **Lịch chạy nhóm**: bật/tắt slot hoặc áp nhóm mod theo giờ (ví dụ bật nhóm săn NRSD lúc 19h55, tắt lúc 21h). | Máy không phải chạy cả ngày; khớp với hoạt động theo giờ. | Đồng hồ manager, cơ chế áp nhóm sẵn có | ✓ (đăng nhập như auto login) | NSO account manager "Lập lịch chạy" |
| C29 | **Theo chân tài khoản chính**: các tài khoản phụ tự đi tới map và khu của tài khoản chính khi nó đổi chỗ, giữ khoảng cách. | Cả nhóm cùng farm hoặc cùng đánh boss mà chỉ điều khiển một nhân vật. | Map/khu của từng slot (manager biết), Xmap, `requestChangeZone` | ✓ | OpenKore `follow`, `followDistanceMin/Max` |
| C30 | **Bảng tổng hợp nhóm**: tiềm năng/giờ, vàng/giờ, sức mạnh đệ của mọi slot trên một bảng. Proposals 1.3 mới làm cho từng tài khoản. | So nhanh slot nào farm kém. | `FarmStats` từng slot | ✓ (chỉ đọc) | Mod Cường Lê "Thông Tin up vàng" |

## 3. Tìm thấy nhưng đã có (không tính là ý tưởng mới)

- "Thoát khi SM đệ" (DragonBoy237): đã có `petgoal` + `petgoalmode`.
- "Trị thương" bản thân (Namek): đã có trong `autoskill`.
- Auto Kok, "pem khi đệ sủa", "Pet attack", né siêu quái: đã có `kok`, `petcall`, `petmode`, `farmsuper`.
- Goback toạ độ: đã có `goback` mode 2.
- Thu đậu, dùng capsule khi đi map: đã có `thudau`, `mapcs194`, `mapcs193`.
- Mở capsule kì bí, máy dò, bùa x2 đệ, item buff: đã có `itemuse`, `petx2`.
- "Auto cờ đen" cho đệ: gần với `flagon`/`flagoff`.
- Danh sách boss kèm thời gian từ lúc xuất hiện: proposals 2.3.
- Cộng tiềm năng tới HP/MP/SĐ/Giáp/Chí mạng mục tiêu: proposals 3.3.
- Ép sao và **ép ngọc rồng hàng loạt** (Mod Cường Lê): mở rộng proposals 3.6, bậc tiêu tài nguyên.
- Chuỗi nhiệm vụ tân thủ (Mộc nhân, đùi gà, sao băng…): mở rộng proposals 3.1; pk9r "auto train nick mới" đã có ở external.md.
- Bán đồ rác khi đầy túi, danh sách giữ lại theo tên ("hủy diệt", "thiên sứ", "thần"): mở rộng proposals 3.5.
- Rà boss nhiều tài khoản: đã có `bossscan`.
- Lịch sử nhặt: đã có `pickhist`.
- Đăng nhập lại rồi về chỗ cũ: đã có `autologin` + `goback`.
- Quản lý nhiều tài khoản: proposals 3.7 và Control Manager.
- Ẩn phụ kiện giảm lag, giảm đồ hoạ, giới hạn FPS: gần với `xdh`, "Xoá hiệu ứng" và tốc game.

## 4. Không khuyến nghị

| Ý tưởng | Gói | Lý do | Nguồn |
|---|---|---|---|
| PowerReducer "dịch chuyển bám mục tiêu map tương lai", lặp vô hạn | ✗ | Dịch chuyển bằng gói di chuyển tự dựng; `CHECK_MOVE` đo quãng đường theo thời gian thực (proposals mục 4). | GaMod |
| Phím J/K/L đổi map tức thì sang cổng | ✗ | Nhảy toạ độ tới cổng, không đi theo bước như client gốc. Catalog đã có đường đi qua cổng như game. | GaMod; HuynhLoc2004/tools_nro (đoạn trích) |
| "Train Fake TDLT", "vượt địa hình" | ✗ | Giả dịch chuyển khi không có TDLT; trái nguyên tắc 3 (không có TDLT thì đi bộ như client gốc). | Mod Cường Lê |
| "Xin đậu siêu tốc (bypass 5 phút)" | ✗ | Gửi yêu cầu ngoài thời gian chờ mà client gốc tôn trọng. | GaMod |
| Auto captcha | ✗ | Đã loại ở proposals mục 4. | GaMod, KaioMod |
| "Bug nv pem người" bằng tự đấm bản thân, "Tự đấm bản thân đến chết" | ✗ | Khai thác lỗi, client gốc không cho tự đánh mình; dấu hiệu bot rõ. | Mod Cường Lê |
| Tàn sát người, "Tiêu diệt all người bật cờ", "Chế độ đồ sát người", Auto Bom, khoá mục tiêu theo charID người chơi | ✗ (về mục đích) | Gói có thể là gói thường, nhưng hại người chơi khác, dễ bị báo cáo; không phải "giúp người chơi tốt hơn". | Mod Kòi, Mod Cường Lê |
| Giả vật phẩm, tên, chỉ số, trang phục (ModSkin, fake item) | ✓ nhưng không làm | Chỉ phía client, nhưng giá trị thấp và có thể dùng để lừa người khác bằng ảnh chụp. | GaMod, thanhei `ModSkin` |
| Ký gửi, mua bán vàng/tài khoản | ✗ | Giao dịch; ngoài phạm vi. | Mod Kòi (liên kết bán), KaioMod |

## Nguồn

Mod NRO:
- https://gavl.io.vn/mod
- https://gavl.io.vn/mod/mod-ngoc-rong-online-version-250v5
- https://gavl.io.vn/mod/mod-ngoc-rong-online-250v6-1
- https://gavl.io.vn/mod/ban-va-fix-va-update-them-mot-so-chuc-nang
- https://gavl.io.vn/mod/mod-android-ngoc-rong-online-version-250v2
- https://github.com/Mrk4tsu
- https://github.com/zefoxs/DragonBoy237
- https://github.com/Chisato012/Mod-NRO237-Java
- https://github.com/ngoctienz/NRO_JAVA237
- https://github.com/EHVNArchive/ModKoiNRO
- https://github.com/thanhei/MOD_NRO
- https://github.com/cuongle4399/Mod-nro-unity
- https://github.com/datletechh/dragonboy-mod
- https://github.com/lenguyen144/NRO-Mod
- https://github.com/ltbh190207/Mod-Nro
- https://github.com/pk9r/Dragonboy (đọc lại `Mod/ModMenu/ModMenuMain.cs`, `Mod/CharEffect/CharEffectMain.cs`)
- https://github.com/IceWolf0110/nro , https://github.com/nghialvm/nro-client (bản sao pk9r)

Chưa đọc được nội dung:
- https://github.com/HuynhLoc2004/tools_nro (404)
- https://dungpham.com.vn/tools/131
- https://tuanxinh.com/nro-new
- https://www.youtube.com/watch?v=SydA5aoK10Y
- https://modkrt.blogspot.com/

Game tương tự:
- https://github.com/tungdxb696969-collab/ninja-school-account-manager
- https://github.com/cudhuy/modNSO-148
- https://github.com/nomi-san/nso-pc
- https://openkore.com/wiki/Category:config.txt
- https://openkore.com/wiki/storageAuto
- https://openkore.com/wiki/teleportAuto_hp
- https://openkore.com/wiki/avoidList
- https://github.com/ALKAstraverse/hso-server , https://github.com/baocongx4/avatar (chỉ có server)
