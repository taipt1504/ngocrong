# Danh mục tính năng mod: thiết kế chốt (2026-11-02)

Trạng thái: **thiết kế, chưa implement.** Từ ngày 2026-11-02, đây là nguồn sự thật duy nhất cho danh mục tính năng mod
(thẻ, key, giá trị, hành vi). [`MODS.md`](MODS.md) giữ mô hình nhóm mod, kiến trúc manager và nguyên tắc (mục 0); bảng
catalog ở MODS.md mục 5 và mục 5.2 chỉ còn giá trị lịch sử. Khi code đổi, sửa tài liệu này trước.

Đầu vào đã dùng (không làm lại):
- Hiện trạng: [`research/inventory-2026-11.md`](research/inventory-2026-11.md) (41 thẻ, 88 key, lỗi, chồng chéo, nhịp gói,
  chờ cố định), đối chiếu với `src/manager/java/dev/taipt/manager/mod/ModCatalog.java` và `src/dragonboy252/manager/nro/**`.
- Cơ sở tri thức server: [`../research/server-session-move-map-items.md`](../research/server-session-move-map-items.md)
  (viết tắt **KB-S**), [`../research/server-combat-mob-boss-pet.md`](../research/server-combat-mob-boss-pet.md)
  (viết tắt **KB-C**), tóm tắt ở [`../research/README.md`](../research/README.md).
- Ý tưởng: [`../research/community-mods.md`](../research/community-mods.md) (C1–C30),
  [`../research/proposals.md`](../research/proposals.md).
- Bằng chứng chạy thật của dự án: [`research/farm-strategy.md`](research/farm-strategy.md),
  [`research/event-halloween.md`](research/event-halloween.md), [`TANSAT.md`](TANSAT.md), `research/tansat-*.md`.
- Quyết định đã chốt của người dùng: [`enhance-plan.md`](enhance-plan.md) mục 1 (thẻ theo task, danh sách "Xoá").

Quy ước đường dẫn giống bản kiểm kê: `H/` = `src/dragonboy252/manager/nro/`, `J/` = `src/dragonboy252/java/nro/`.

## 0. Cách đọc

### 0.1 Nhãn bằng chứng

Tài liệu này dùng một bộ nhãn duy nhất. Nhãn của tài liệu nguồn được quy đổi như sau.

| Nhãn | Nghĩa | Nhãn gốc tương ứng |
|---|---|---|
| **[CLIENT]** | Đọc từ mã client 2.5.2 trong repo, có `file:line` ở tài liệu nguồn | `[CLIENT]`, `[SRC]`, client-confirmed |
| **[CHÍNH THỨC]** | Quan sát trên server chính thức trong các lượt chạy của dự án | `[LIVE]`, `[OBS]`, `[ĐO]`, captured live |
| **[SRC-PRIV]** | Mã nguồn server lậu; chỉ là mô hình, không phải thước đo an toàn | `[SRC-PRIV]`, `[PRIV-A]`, `[PRIV-K]`, external |
| **[SUY LUẬN]** | Suy ra từ các nhãn trên, chưa kiểm | `[SUY LUẬN]`, `[GUESS]` |
| **[NGƯỜI DÙNG]** | Người dùng đã chốt | CLAUDE.md, MODS.md mục 0, enhance-plan.md |

"Server lậu không kiểm X" không bao giờ là lý do để gửi thứ client gốc không gửi (KB-S mục 8; README nghiên cứu, mục "Cơ sở
tri thức server").

### 0.2 Trạng thái, bậc, đơn vị đếm

Đơn vị đếm là **thẻ** của tab Nhóm mod (`ModCatalog.COMPONENTS`). Mỗi thẻ hiện có nhận đúng một trạng thái:

| Trạng thái | Nghĩa |
|---|---|
| **giữ** | Key và hành vi giữ nguyên; có thể nhận thêm key của thẻ khác gộp vào |
| **sửa** | Key giữ (có thể thêm giá trị hoặc đổi mặc định), hành vi hoặc cách implement đổi |
| **gộp** | Thẻ biến mất; key của nó chuyển sang thẻ khác, giá trị đã lưu vẫn dùng được |
| **bỏ** | Thẻ và key bị xoá |
| **mới** | Thẻ mới. Tính năng mới không có thẻ (hành vi mod tự làm, việc của manager) đếm riêng |

Bậc theo `ModCatalog.Tier`: **an toàn** (`SAFE`), **tiêu item** (`CONSUMES`), **tiêu tài nguyên** (`SPENDS`, cần xác
nhận khi lưu và giới hạn mỗi phiên theo MODS.md mục 5.1). Nhãn "ngoài cơ chế" (MODS.md mục 2.9) ghi riêng khi có.

"Cần benchmark" theo nguyên tắc 5: **có** nghĩa là không được bật mặc định hay thay bản cũ cho tới khi có số đo xen kẽ cùng
khu trên tài khoản test (cách đo ở `research/farm-strategy.md`), với chỉ số ghi ở thẻ. **Không** nghĩa là thay đổi chỉ để
đúng khuôn client gốc hoặc sửa lỗi, kiểm bằng test đơn vị và kiểm offline là đủ.

## 1. Phạm vi và nguyên tắc

Nguyên tắc đầy đủ ở [`MODS.md`](MODS.md) mục 0 và `CLAUDE.md` mục 1–7. Tóm lại những gì tài liệu này dùng để quyết từng
thẻ:

1. Mod là thay đổi thuật toán phía client để người chơi đạt kết quả nhanh hơn, bớt thao tác. Được sửa thẳng client. Không
   gói tin tự chế, không gửi dữ liệu ra ngoài.
2. Chỉ những gì người chơi thật sự chọn mới thành setting (bật hay tắt, chọn gì, ở đâu). Chiến lược để đạt kết quả (ra đòn
   nhanh, chỗ đứng, thứ tự, nhịp) là việc của mod.
3. Mod tự nhận biết hoàn cảnh: có TDLT thì dịch chuyển tới quái và gửi đòn ngay; không có TDLT thì đi bộ và ra đòn như
   client gốc.
4. Một việc, một setting.
5. Đo theo kết quả người chơi muốn, có benchmark trước khi chốt.
6. Không có menu mod trong game; mọi setting là một key trong `ModCatalog` và một nhánh trong `ModControl`. Tính năng cũ có
   bản thay thì xoá khỏi source.
7. Lõi Tàn sát: đánh chết rồi mới đổi mục tiêu; giảm trễ client tới lúc server nhận gói đánh; quái chết thì bỏ ngay, không
   gửi gói vào quái chết; chọn chỗ đứng để đổi mục tiêu nhanh nhất.

Ngoài phạm vi: mọi tính năng nằm trong danh sách "Xoá (người dùng chốt)" của `enhance-plan.md` mục 1 (hồi sinh bằng ngọc,
bán đồ, mua TDLT, đi theo nhân vật, lịch bật tắt, nghỉ khi máu thấp, bán kính Tàn sát, né boss dạng setting, khoá và đổi
mục tiêu). Ý tưởng cộng đồng trùng với danh sách này không được nhận lại (mục 2.15); nếu muốn xét lại thì là câu hỏi mở
(mục 6).

### 1.1 Đường bao an toàn

> **Đã gỡ (người dùng 2026-11-24, `MODS.md` mục 0).** Bảng E1–E27 dưới đây không còn là luật chung; tính năng theo MOD
> DP 250. Chỉ các mục dùng trong thuật toán Tàn sát (E1–E10 khi Tàn sát chạy) được giữ như một phần thuật toán đó.

Mọi tính năng, cũ hay mới, phải nằm trong các luật dưới đây. Mỗi luật diễn đạt theo "client gốc làm gì" rồi "mod giữ khuôn đó
thế nào", vì mục đích là ở đúng phạm vi client gốc, không phải tìm chỗ server không kiểm. Không có luật nào được lấp bằng
cách dò server: chỗ chưa biết chỉ lấp bằng quan sát thụ động khi chơi bình thường (README nghiên cứu, cuối mục "Cơ sở tri
thức server").

**Đánh**

| # | Luật | Bằng chứng | Nguồn |
|---|---|---|---|
| E1 | Mỗi gói đánh có **đúng một mục tiêu** và đúng định dạng client gốc, kể cả byte `cdir` cuối: `54` cho quái, `-60` cho Char (boss, sinh vật sự kiện). Không bao giờ dùng `-4`/`67` (nhiều mục tiêu trong một gói). | [CLIENT] `Char.setAttack` chỉ lấy một mục tiêu; [CHÍNH THỨC] 139/139 gói `54` thấy được đều một mục tiêu; [SRC-PRIV] cả ba dòng chỉ đọc một byte, `-4`/`67` không có handler | KB-C mục 1 luật 1, mục 2.2, 2.4 |
| E2 | **Không gửi gói đánh vào mục tiêu đã chết.** Bỏ mục tiêu ngay khi nhận `-12` (quái) hoặc khi HP trong `-9` về 0; với Char, khi Char biến khỏi danh sách hoặc HP về 0. Chỉ đếm lại một lần hồi sinh khi có `-12` rồi `-13`. | [SRC-PRIV] gói vào quái chết bị bỏ trước khi trừ KI, hồi chiêu; [CHÍNH THỨC] đòn tới sau khi quái chết không có exp; [NGƯỜI DÙNG] nguyên tắc 7 | KB-C luật 4, 7; mục 3.2, 3.3 |
| E3 | **Nhịp ra đòn chậm hơn hoặc bằng client gốc, không bao giờ sớm hơn:** gói kế cách gói trước ≥ `max(hồi chiêu + 30 ms, 500 ms)`, và ≥ `lúc thấy exp của đòn trước + hồi chiêu − 100 ms`. Không lấy `-94 left = 0` tới trong 500 ms sau gói làm mốc, không coi `-94` là lời từ chối. Đòn được nhận đếm bằng `-3` khi quái còn sống. | [CLIENT] client PC 2.5.2 có sàn 500 ms; [CHÍNH THỨC] chờ theo exp nâng tỉ lệ được nhận 65 % → 90 %, sàn 500 ms đưa đòn phí 3,7 → 0,3/phút, chờ thêm 30 ms tốt hơn 0 và 60 ms | KB-C mục 2.2; `research/farm-strategy.md` mục 18, 22, 28 |
| E4 | **Tầm:** chiêu đấm chỉ ra khi khoảng cách thẳng tới điểm sinh của quái ≤ 50 px và cùng mặt đất (`dy` 18 px); chiêu chưởng chỉ ra trong hộp `dx`, `dy` của skill như client gốc. Một đòn "miss" (`-9` sát thương 0) là dấu hiệu toạ độ phía server lệch: dừng ra đòn, đi lại gần, không gửi tiếp. | [SRC-PRIV] đấm ngoài tầm vẫn mất hồi chiêu, KI, thể lực (tầm 50 hoặc 100 px tuỳ dòng, lấy mức chặt nhất); [CLIENT] hộp `dx`, `dy` | KB-C luật 5, mục 2.2 |
| E5 | **Đổi skill:** gửi `34` một lần khi đổi, đòn đầu bằng skill mới đi ở lượt sau. Không gửi `34` liên tục hay theo vòng "chọn – đánh – chọn lại" khi không cần. | [CLIENT] `doSelectSkill`; [SRC-PRIV] server giữ skill đang chọn riêng | KB-C mục 2.1 |
| E6 | `-45` chỉ cho đúng các skill không mục tiêu của client gốc, đúng `status`, sau khi đã `34` chọn skill đó; tuyệt kỹ (status 20) mang toạ độ của gói `-7` gần nhất. | [CLIENT] bảng status; [SRC-PRIV] gửi `-45` khi đang chọn skill đánh là mất KI và hồi chiêu | KB-C mục 2.5 |
| E7 | Không ra đòn, không nhặt khi đang chết, đang tải map (trước `-39`), có captcha, hết thể lực (`-68`), đang bị khống chế. | [CLIENT] + [SRC-PRIV] | KB-S mục 4.2; KB-C mục 2.2 bước 2, 6 |

**Di chuyển**

| # | Luật | Bằng chứng | Nguồn |
|---|---|---|---|
| E8 | **Đi bộ thì để `Char` gốc gửi `-7`** (mỗi khi đi được ≥ 70 px, khi chạm đất, đổi hướng, trước waypoint). Mod chỉ đặt đích (`MovePoint`), không bao giờ gửi `charMove` theo đồng hồ riêng (vòng 150 ms, nhích 1 px, nảy lên xuống). Không sửa `tickMove`, không gọi, không chặn `-78`. | [CLIENT] `Char.java` nhịp 70 px; [CHÍNH THỨC] 7 gói `-7` khi đi bộ, chu kỳ trung vị 295 ms; [SUY LUẬN] `-78` báo số giây thực cho mỗi 100 gói di chuyển, dễ dùng để phát hiện | KB-S mục 3.1, 3.3, mục 8 điều 1 |
| E9 | **Dịch chuyển chỉ khi TDLT đang hiệu lực** (`GameScr.canAutoPlay`) và **chỉ tới mục tiêu đánh** (quái, boss): một gói `charMove` tới chỗ đứng được (mặt đất dưới hoặc cạnh mục tiêu). Không dịch chuyển tới cổng, NPC, đồ rơi, chỗ đứng đã lưu hay điểm bất kỳ. Không dịch chuyển khi đang bị kéo về (`statusMe 16`) và 2 s sau đó; một mục tiêu làm server kéo về 3 lần thì bỏ 2 phút. **Có TDLT thì khoảng cách dịch chuyển không giới hạn** (người dùng xác nhận 2026-11-02): client gốc có TDLT nhảy thẳng tới quái bằng một bước, mod cũng một bước tới chỗ đứng dưới mục tiêu. Các lần bị kéo về trước đây (0/44 bước ≥ 300 px giữ được trong một phiên) nhiều khả năng do chỗ đáp không đứng được, chưa kiểm chứng; vì vậy luật đáp lên mặt đất và lùi khi bị kéo về vẫn giữ. **Chuyến đi map do người chơi chọn** (người dùng quyết 2026-11-02): `mapmove` = 1 (mặc định) cho chuyến Auto map và Go back dịch chuyển tới cổng, NPC, chỗ đứng đã lưu bằng cùng một bước nhảy, cả khi không có TDLT (ngoài cơ chế, ghi nhãn ở thẻ), lùi về bước 150 px rồi đi bộ khi bị kéo về (mục 2.3). **Hai ngoại lệ tạm, có thời hạn:** (a) Tàn sát dịch chuyển tới đồ rơi của mình (trong 120 px) được giữ tới khi có kết quả benchmark B3; (b) dịch chuyển tới **boss/Char** (`akb`, `evhunt`, `bosshunt`) là mở rộng khuôn auto gốc (auto gốc chỉ nhảy tới quái trong `vMob`), bằng chứng chạy thật chỉ có ở `event-halloween.md` mục 5; ghi ở mục 6. | [CLIENT] auto gốc có TDLT đặt `cx, cy` bằng toạ độ quái rồi gửi **một** `charMove`, không nhặt đồ; [CHÍNH THỨC] 0/44 bước ≥ 300 px giữ được, kéo về bằng `46`; [NGƯỜI DÙNG] nguyên tắc 3; có TDLT thì không giới hạn khoảng cách (2026-11-02); MODS.md mục 5 dòng `move` | KB-S mục 3.1, 3.2; KB-C mục 2.6; `research/tansat-tdlt-drops.md` mục 1 |
| E10 | **Một bước nhảy, không nối chuỗi bước** (người dùng xác nhận 2026-11-02): có TDLT thì dịch chuyển tới mục tiêu đánh bằng đúng một bước, bất kể khoảng cách, như client gốc; chuỗi bước 150 px cũ đã bỏ. Giữ khoảng cách 400 ms giữa hai lần dịch chuyển cho tới khi benchmark B4 (mục 5) so với nhịp 0,8 s của auto gốc. | [NGƯỜI DÙNG] 2026-11-02; [CLIENT] auto gốc nhảy một bước, chạy mỗi 20 tick (khoảng 0,8 s); [CHÍNH THỨC] trước đây bước 150 px giữ được | KB-S mục 3.1 "Hàm ý", mục 9 điều 9 |
| E11 | **Qua waypoint:** đi bộ vào vùng waypoint để `Char` gốc gửi `charMove` cuối rồi mới `-23`/`-33`. Không gửi `-23` từ xa, không dịch chuyển tới cổng. | [CLIENT] `Waypoint.java`; [SRC-PRIV] đứng ngoài vùng waypoint bị kéo về | KB-S mục 4.1 |
| E12 | **Tốc chạy:** mặc định dùng tốc server gửi (`ME_LOAD_POINT`). Chỉ ghi đè khi người chơi chọn, ghi một lần khi giá trị server đổi, có nhãn "ngoài cơ chế" khi lớn hơn tốc server. | [CLIENT] `cspeed = 4`, server đặt lại; [SUY LUẬN] tốc cao làm lệch `-78` | KB-S mục 3.1, 3.3; proposals 0.2 |
| E13 | Sau khi vào map: không hành động trước khi map tải xong; không gửi thêm `charMove` ngoài gói client gốc tự gửi lúc vào map. | [CLIENT] `Controller.java:760-767` | KB-S mục 4.2; MODS.md mục 5.2 "Gói định kỳ ẩn" |

**Khu, map, polling**

| # | Luật | Bằng chứng | Nguồn |
|---|---|---|---|
| E14 | **Đổi khu ≥ 5 s giữa hai gói `21` bất kỳ** (người dùng xác nhận 2026-11-02), kể cả `requestChangeZone(-1)` khi thoát hiểm. Gặp "vui lòng đợi N giây" thì lùi đúng N s; "Khu vực đã đầy" hoặc khu im lặng từ chối hai lần thì tránh khu đó 3 phút. `-1` chỉ dùng trong đúng tình huống client gốc dùng: đang auto mà bị người chơi đánh, hoặc thoát hiểm (Zombie sắp nổ). | [NGƯỜI DÙNG] 5 s trên server chính thức (2026-11-02); [SRC-PRIV] ba dòng 10 s, ND 5 s, `-1` vẫn tiêu một lượt chờ; [CHÍNH THỨC] 10 s chạy ổn, khu 0 từ chối 38 lần không báo; [CLIENT] `Controller.java:3407-3410` | KB-S mục 4.4; KB-C mục 8.3 |
| E15 | **Danh sách khu `29`** chỉ gửi ngay trước khi chọn khu (như người mở bảng khu rồi bấm), một lần cho mỗi quyết định, không theo đồng hồ nền. | [CHÍNH THỨC] polling 0,87 s là chữ ký rõ nhất của phiên mod | KB-S mục 4.3 |
| E16 | **Thông tin đệ `-107`** không hỏi định kỳ. Client gốc chỉ hỏi khi mở bảng đệ. Tính năng cần sức mạnh đệ hỏi tối đa 1 lần/5 phút và ngay sau khi chính mod đổi trạng thái đệ; đây là lệch có chủ đích, ghi ở mục 6. | [CLIENT] `Panel.java:1082`; [CHÍNH THỨC] polling 868 ms của mod cũ; [SRC-PRIV] `-107` huỷ giao dịch đang mở | KB-C mục 4.1 |
| E17 | Gói kiểm tra (`-78`, `-120`, `-121`) không sửa, không chặn, không gọi thủ công. Captcha `-85`: dừng mọi auto của slot, báo người dùng, không bao giờ tự trả lời. | [CLIENT]; [SUY LUẬN] | KB-S mục 8 điều 9; proposals mục 4 |

**Đồ đạc, đậu, hồi sinh**

| # | Luật | Bằng chứng | Nguồn |
|---|---|---|---|
| E18 | **Nhặt:** chỉ gửi `-20` khi `|dx| ≤ 40` và `|dy| < 40` so với món đồ; mỗi món một gói; **≥ 1 s giữa hai gói nhặt bất kỳ** (một đồng hồ chung cho mọi tính năng); chỉ đồ của mình hoặc đồ tự do (`playerId` = mình hoặc −1); tối đa 3 lần mỗi món; không nhặt khi chết hay túi đầy. Đi tới món đồ bằng đi bộ (E8, E9). | [CLIENT] `GameScr.pickItem` hộp 40 × 40; [SRC-PRIV] cả bốn dòng bỏ im lặng gói thứ hai trong 1 000 ms; [CHÍNH THỨC] đùi gà id −1 nhặt được | KB-S mục 5.1; KB-C mục 3.4, 3.5 |
| E19 | **Vứt, dùng có xác nhận:** chỉ gửi `useItem` type 2/3 sau khi nhận câu hỏi `-43` của server cho đúng `where/index` đó, trễ cỡ người bấm (0,4–0,9 s). Không bỏ bước type 1. | [CLIENT] `Panel.java:4884-4891`, `:5502`; [SRC-PRIV] server lậu không nhớ đã hỏi | KB-S mục 5.2 |
| E20 | **Hộp thoại server không bị ẩn**, trừ đúng câu hỏi xác nhận vứt cho ô mà chính mod vừa vứt (E19), được trả lời bằng chính gói nút "Có" của client gốc. Mọi hộp thoại khác hiện như thường. | [CLIENT]; commit `6010b25` | KB-S mục 5.2 "Mod hiện tại" |
| E21 | Rương, NPC, cây đậu: đi đúng chuỗi client gốc (`33` → `32` → `-44` → `6`; `-34` type 1 rồi mới `22`); chuyển rương chỉ khi ở nhà với tab rương mở được; mỗi thao tác một gói nhịp người bấm. | [CLIENT]; [SRC-PRIV] gửi `22` khi chưa mở menu cây là chọn theo menu cũ, có thể tốn ngọc | KB-S mục 5.3, 5.4; KB-C mục 5.1 |
| E22 | **Đậu:** ăn bằng đường `useBeanFromBag` với hồi chiêu 10 s của client; `requestPean` chỉ khi auto gốc đang chạy và túi hết đậu, tối đa 1 lần/12 s, không gửi song song với auto gốc; xin đậu bang ≥ 5 phút một lần. | [CLIENT] `GameScr.doUseHP`, `GameScr.java:4673`; [SRC-PRIV] xin đậu 5 phút | KB-C mục 5.2–5.4 |
| E23 | **Chết:** `-15` (về nhà) và `-16` (hồi sinh) chỉ gửi khi đã chết, sau khi server đặt trạng thái chết; gửi rồi chờ phản hồi, không lặp theo nhịp tick. Không tính năng nào trong catalog dùng `-16` (hồi sinh bằng ngọc đã bị người dùng xoá). | [CLIENT] chỉ gửi từ menu khi chết; [SRC-PRIV] không bản nào kiểm đã chết | KB-C mục 6 |

**Luồng, chat, đăng nhập, dữ liệu**

| # | Luật | Bằng chứng | Nguồn |
|---|---|---|---|
| E24 | **Mọi gói đi từ luồng game** (`ManagerHook.tick`, gọi từ `GameCanvas.update`). Không luồng thứ hai nào gửi gói (bỏ `AutoThread`, luồng `AutoUpPotential`). Code chạy trên luồng mạng (`Controller`) chỉ ghi sự kiện vào hàng đợi, không gửi gói và không đổi trạng thái của hook. | [CLIENT] hook chỉ chạy trên luồng game; kiểm kê mục 3.2 "Gửi gói từ luồng AutoThread" | kiểm kê mục 2.3, 3.2 |
| E25 | **Chat:** chat map và chat riêng ≥ 5 s một tin, kênh thế giới ≥ 30 s và đi đúng gói `-71`. Lệnh của mod không bao giờ đi lên server (không còn lệnh chat). | [SRC-PRIV] 5 s / 5 s / 10–30 s | KB-S mục 6 |
| E26 | **Đăng nhập:** đường client gốc (`CLIENT_INFO` rồi `LOGIN` trên cùng kết nối), có khoảng chờ, dừng khi sai mật khẩu hoặc bị khoá, không vượt số kết nối mỗi IP. | [CLIENT]; [SRC-PRIV] 5 lần sai khoá IP 15 phút | KB-S mục 2, mục 8 điều 8 |
| E27 | Không gói tự chế, không gửi gì ra bên thứ ba. Manager chỉ đổi biến trong game; gói chỉ đi khi tính năng được bật tự gửi như người chơi. | [NGƯỜI DÙNG] nguyên tắc 1 | MODS.md mục 0, 4.2 |

Các luật E9, E10, E16 có phần chưa chắc; mục 6 ghi cái gì còn mở và cách lấp bằng quan sát thụ động.

## 2. Danh mục tính năng

### 2.0 Tổng quan

Sau thiết kế này: **41 thẻ** (41 cũ − 3 gộp + 1 tách ra từ thẻ "Item cho đệ" + 2 mới), **90 key** (88 − `bossnotice` +
`bosshunt`, `stashfull`, `view7`). Nhóm vẫn là 14 nhóm theo thứ tự hiện tại (`ModCatalog.CATEGORIES`). Mọi key cũ giữ tên và
kiểu dữ liệu, trừ các thay đổi ở bảng chuyển đổi (mục 2.16).

| Nhóm | Thẻ (nhãn UI) | Key | Bậc | Trạng thái | Benchmark |
|---|---|---|---|---|---|
| Auto luyện tập | Tàn sát | `farm` | an toàn | sửa | có: B1, B2, B3, B4 |
| | Ngưỡng HP quái cần tấn công | `farmhpmin`, `farmhpmax` | an toàn | giữ | không |
| | Tự đánh | `ak` | an toàn | sửa | không |
| | Tự động đổi khu khi hết quái | `farmhop` | an toàn | sửa | có: B5 |
| | Chỉ định quái để đánh | `farmmobs` | an toàn | giữ | không |
| | Đánh siêu quái | `farmsuper` | an toàn | giữ | không |
| | Đóng băng quái | `dbq` | an toàn | giữ | không |
| | Go back | `gb` | an toàn | sửa | không |
| | Skill auto luyện tập | `farmskill0..2` | an toàn | giữ | không |
| Auto skill | Đóng băng skill | `skilllock0..2` | an toàn | giữ | không |
| | Skill được chọn | `autoskill0..2` | an toàn | sửa | có: B6 |
| Auto map | Map đích | `mapgoal` (manager) | an toàn | giữ | không |
| | Phương tiện | `mapmove`; `mapcs194`, `mapcs193` (manager) | an toàn / tiêu item; `mapmove` = 1 ngoài cơ chế khi không có TDLT | sửa | có: B7 |
| | Tốc chạy | `speed` | an toàn; ngoài cơ chế khi > tốc server | sửa | không |
| Auto boss | Boss cần auto đánh | `akb`, `bossnames` | an toàn | sửa | có: B8 |
| | Rà boss | `bossscan` (manager) | an toàn | giữ | không |
| | Skill săn boss | `bossskill0..2` | an toàn | giữ | không |
| | Đi săn boss được thông báo | `bosshunt` | an toàn | **mới** | có: B9 |
| Auto nhặt | Item cần auto nhặt | `anhat`, `pickids` | an toàn | sửa | có: B3 |
| | Item auto bỏ qua không nhặt | `nopickids` | an toàn | giữ | không |
| | Item auto bỏ trong hành trang | `drop`, `dropids` | tiêu tài nguyên | giữ | không |
| | Cất đồ vào rương khi đầy túi | `stashfull` | an toàn | **mới** | không |
| Auto đậu thần | Đậu thần | `eatbean`, `eatpct`, `petpct`, `petbean`, `beanreserve`, `thudau`, `xindau`, `chodau` (`beanmax`, `donatereserve`, `donatemax` bỏ 2026-11-07) | tiêu item; `chodau` tiêu tài nguyên | sửa (nhận `petbean`) | không |
| Cấu hình đồ hoạ | Đồ hoạ | `xdh`, `anquai`, `anitem`, `annguoi`, `fx`, `tdhs`, `tg` | an toàn; `tg` ngoài cơ chế khi > 60 | sửa | không |
| | Nền | `bg`, `bgpath`, `bgcolor` | an toàn | giữ | không |
| Cấu hình hiển thị | Bảng thông tin | `view2..view7` | an toàn | sửa (thêm `view7`) | không |
| | Thông báo boss | `view1` (enum 0..2) | an toàn | sửa (nhận `bossnotice`) | không |
| Auto item | Item dùng tự động | `itemusems` | tiêu item | sửa | không |
| | TDLT (tự động luyện tập) | `tdlt` | tiêu item | sửa (tách từ "Item cho đệ") | không |
| Auto up đệ | Đánh quái khi đệ gọi | `petcall`, `petcallskill0..2` | an toàn | sửa | không |
| | Chống mất kết nối | `antiidle` | an toàn | giữ | không |
| | Up đệ Kaioken | `kok` | an toàn | sửa | không |
| | Cờ khi bị đánh | `flagoff`, `flagon`, `flagonms` | an toàn | giữ (nhận thẻ "Tự bật cờ") | không |
| | Item x2 TNSM đệ tử | `petx2` | tiêu item | sửa (còn lại của "Item cho đệ") | không |
| | Tự tách hợp thể | `petunfuse` | an toàn | giữ | không |
| | Trạng thái đệ | `petmode`, `petgoal`, `petgoalmode` | an toàn | giữ (nhận thẻ "Đổi trạng thái đệ theo sức mạnh") | không |
| Auto login | Auto login | `autologin` (manager) | an toàn | giữ | không |
| Auto chat | Auto chat | `atc`, `atcmode`, `atctext`, `atcdelay` | an toàn | sửa | không |
| Lịch sử nhặt | Ghi lịch sử nhặt | `pickhist` (manager) | an toàn | giữ (thêm lịch sử diệt boss) | không |
| Săn boss sự kiện | Săn boss Halloween | `evhunt` | an toàn | sửa | có: B10 |
| | Boss cần săn | `evzombie`, `evbima`, `evmatroi`, `evdoinhi` | an toàn | giữ | không |

Số đếm theo thẻ cũ: **19 giữ, 19 sửa, 3 gộp, 0 bỏ** (41 thẻ). Thêm: 1 thẻ tách ra (TDLT, tính là sửa trong bảng trên, nên bảng
có 20 dòng sửa), **2 thẻ mới**. Bỏ ở mức nhỏ hơn thẻ: key `bossnotice` (gộp vào `view1`), giá trị `gb` = 3, gói nhích `charMove`
khi vào map, và các class mod cũ ở mục 3 (X10). Tính năng mới tổng cộng 15: 2 thẻ (`bosshunt`, `stashfull`), 1 key trong thẻ cũ
(`view7`), 12 hành vi hoặc việc manager không có key (C1, C4, C5, C7, C8, C11, C12, C19, C21, C24, C26, C30; mục 2.15).

Thẻ gộp (biến mất khỏi UI, key giữ): "Cho đệ ăn đậu khi đệ xin" (`petbean`) vào "Đậu thần"; "Tự bật cờ khi không bị đánh"
(`flagon`, `flagonms`) vào "Cờ khi bị đánh" (đổi tên từ "Tự tắt cờ khi bị đánh"); "Đổi trạng thái đệ theo sức mạnh"
(`petgoal`, `petgoalmode`) vào "Trạng thái đệ". Thẻ "Item cho đệ: TDLT và x2 tiềm năng" tách thành "TDLT" (nhóm Auto item)
và "Item x2 TNSM đệ tử".

Trong mọi thẻ dưới đây, "Người chơi chọn" là phần thành setting; "Mod tự làm" là chiến lược không có setting. Gói chỉ liệt kê
gói client gốc gửi cho cùng thao tác người chơi; lõi dùng chung (CombatCore, PickCore, MoveCore, ZoneCore, Body) mô tả ở mục 4.

### 2.1 Auto luyện tập

#### Tàn sát: `farm` (0/1, tắt) · an toàn · sửa · benchmark có

- **Người chơi chọn:** bật hay tắt; lọc quái bằng các thẻ "Ngưỡng HP", "Chỉ định quái", "Đánh siêu quái"; skill theo hành
  tinh ("Skill auto luyện tập").
- **Mod tự làm:** chọn mục tiêu theo đường đi và thời gian giết (`FarmPlanner`, nhìn trước 6 bước), bám tới khi chết, bỏ quái
  người khác đang đánh, đứng sẵn ở điểm hồi sinh, đo trễ cast + RTT, leo tường, bỏ quái sát cổng map, nhặt đồ của mình, rời
  khu khi có boss không nằm trong `bossnames`, rời khu một lần khi bị người chơi đánh như auto gốc (C21), về nhà hồi phục khi
  máu thấp mà hết đậu (C1), ra khỏi tầm quái chờ hồi HP khi máu thấp mà không ăn được đậu (`Recover`, mục 2.6), tạm
  dừng khi chết, tải map, captcha, hết thể lực, HomeHeal.
- **Hành vi:** giữ thuật toán chọn mục tiêu và nhịp đã đo (s91–s101). Đổi phần thực thi:
  - đánh qua **CombatCore** (mục 4.3): có TDLT thì gói đánh gốc gửi ngay theo E3; không TDLT thì auto-fire của client gốc
    (`doSelectSkill` + `doDoubleClickToObj`);
  - di chuyển qua **MoveCore**: có TDLT thì bước nhảy theo E9/E10, không TDLT thì `MovePoint`;
  - nhặt qua **PickCore** (mục 4.4), không còn tự quản `AutoPick.isAutoPick`;
  - quyết định chạy khi có sự kiện (`-12`, `-13`, `-3`, `-9`, hồi chiêu xong) thay cho vòng 150 ms cố định; vòng 150 ms chỉ
    còn là lưới an toàn khi không có sự kiện nào trong 150 ms.
- **Gói:** `54` (một quái), `34` (khi đổi skill), `-7` (do `Char` gốc khi đi bộ; một gói mỗi bước nhảy khi có TDLT), `-20`.
- **Benchmark:** B1 (CombatCore không làm giảm TN/phút, trúng/phút; đòn phí/phút không tăng so với s101), B2 (một bước nhảy
  so với chuỗi bước), B3 (nhặt đi bộ so với dịch chuyển tới đồ), B4 (nhịp nhảy 400 ms so với 800 ms).

#### Ngưỡng HP quái cần tấn công: `farmhpmin`, `farmhpmax` (0..2³¹−1, 0 = không giới hạn) · an toàn · giữ

- **Người chơi chọn:** khoảng HP đầy của quái muốn đánh. **Mod tự làm:** lọc trong `FarmPlanner.eligible`.
- **Gói:** không thêm. Chưa thử thật (kiểm kê mục 1.1): kiểm bằng test đơn vị `FarmPlannerTest` là đủ.

#### Tự đánh: `ak` (0/1, tắt) · an toàn · sửa · benchmark không

- **Người chơi chọn:** bật hay tắt. Mục tiêu là thứ người chơi đang chọn trong cửa sổ game (hoặc `act focus`), skill là
  skill đang chọn.
- **Mod tự làm:** đánh mục tiêu đang chọn tới khi chết, rồi dừng (không tự tìm mục tiêu mới, đó là việc của Tàn sát).
- **Hành vi:** đi qua CombatCore với chủ "ak" (mục 4.2). Có TDLT: gói đánh gốc theo E3, không di chuyển (chỉ đánh khi mục
  tiêu trong tầm skill, ngoài tầm thì đi bộ lại gần). Không TDLT: nạp lại auto-fire gốc khi `auto ≤ 0`, tối đa 1 lần/s như
  hiện tại. Không còn ghi `KeepTarget.target = null` mỗi khung (lỗi tranh mục tiêu với `akb`); xoá phần `keep/rotate/names/find`
  không còn key.
- **Gói:** `54`/`-60`, `34` khi người chơi đổi skill; `-7` do `Char` gốc.

#### Tự động đổi khu khi hết quái: `farmhop` (0/1, tắt) · an toàn · sửa · benchmark có

- **Người chơi chọn:** có cho Tàn sát đổi khu hay không.
- **Mod tự làm:** toàn bộ tiêu chí (trần khu theo bucket 60 s, ở lại khi trần ≥ 85 %, sang khu đã biết khi hơn ≥ 10 điểm,
  khám khu mới ≤ 1 lần/3 phút, rời khi 45 s không có quái sống hoặc có boss lạ). Nhớ trần từng khu qua lần đăng nhập (manager
  lưu theo tài khoản và map), đã đề xuất ở `farm-strategy.md` mục 19.3.
- **Hành vi:** mọi gói `21` và `29` đi qua ZoneCore (mục 4.5). Bỏ việc đọc danh sách khu ngầm "≤ 1 lần/15 s trong 10 s cuối
  bucket": `29` chỉ gửi khi đã quyết định rời khu, ngay trước khi chọn khu đích (E15). Quyết định "có rời không" chỉ dựa trên
  số đo của khu hiện tại và trí nhớ các khu đã qua. Mô tả thẻ đổi thành: "Đổi khu khi hết quái sống 45 s, hoặc khi khu khác đánh
  được nhiều quái hơn; mỗi lần một yêu cầu như người chơi, cách nhau ít nhất 5 s".
- **Gói:** `29`, `21`.
- **Đã làm (P2.8, 2026-11-03):** trần từng khu nhớ theo map (`ZoneHop.memory`), không còn xoá khi đổi map, bật lại Tàn
  sát hay đăng nhập lại; hook báo `farm.zonemem` ("map:khu=trần,lúc đo,chết,thắng được;…|map:…", chỉ mục còn trong 10 phút),
  manager lưu `zonemem.txt` theo tài khoản (như `capsule.txt`) và gửi lại bằng lệnh `zonemem` sau khi vào game. Mỗi mục vẫn
  chỉ dùng 10 phút từ lúc đo (`KNOWN_MS`, như trong một lần vào khu): đủ cho rớt mạng rồi tự đăng nhập lại; dùng lâu hơn là
  đổi chiến lược, chờ B5. Test: `ZoneHopTest.theZoneMemoryRoundTripsAndForgetsOldCeilings`.
- **Benchmark:** B5 (bỏ đọc danh sách ngầm không làm giảm TN/phút và trần khu trung bình quá mức nhiễu).
- **Người dùng chốt (2026-11-05):** thêm hai setting và đổi khu đích.
  - `farmhopdead` (ms, mặc định 6 200, không giới hạn, dùng đúng số người chơi đặt, không cộng thêm): tính từ lúc con
    quái cuối cùng mà Tàn sát đánh được chết, quá thời gian này chưa có con nào hồi thì đổi khu (người dùng chốt; ví dụ
    đặt 2 000 thì quái cuối chết 2 s mà chưa có con mới là đổi). Đặt 0: hết quái là đổi ngay.
    - Mặc định 6 200 ms theo thời gian hồi đo trên server chính thức (`server-combat-mob-boss-pet.md` 3.2): quá mức này mà
      chưa có quái thì gần như chắc không có con nào sắp hồi. Đặt dưới khoảng 5 300 ms thì hết quái là đổi khu, trước khi
      quái kịp hồi.
  - `farmhopevery` (ms, 0–14 400 000, mặc định 0 = tắt): ở một khu đủ thời gian này thì đổi khu, dù còn quái hay không. Chờ
    quái đang đánh chết trước, như đổi khu theo bucket. Không có khu nào để sang thì đếm lại từ đầu.
  - Mọi lần đổi khu (hết quái, có boss, định kỳ, theo bucket) đều sang khu ít người nhất, không đầy. Khu vừa rời được chọn lại
    ngay (người dùng chốt), trừ khu vừa rời vì boss hoặc bị server từ chối: tránh 3 phút. Cùng số người thì chọn khu có trần đo được cao hơn (trong 10 phút). Bucket vẫn quyết định có rời hay không
    như cũ. Nhưng không còn "về khu đã biết trần cao hơn ≥ 10 điểm" nếu khu đó đông hơn.
  - Test: `ZoneHopTest.everyMoveGoesToTheEmptiestZone`, `asFewPlayersGoesToTheHigherKnownCeiling`,
    `theTimedMoveAndTheDeadWaitAreSettings`.

- **Đơn vị (người dùng chốt 2026-11-05):** mọi setting thời gian trong Control Manager tính bằng ms: `farmhopdead`,
  `farmhopevery`, `flagonms` (trước là `flagonmin`, phút), đệm của `itemusems` (trước là `itemuse`, giây), `atcdelay`,
  và ở Cài đặt: giãn cách đăng nhập (`loginGapMs`, trước là `loginGapSec`), `dialMs`, `keyWaitMs`. `ManagerStore.migrate`
  đổi nhóm đã lưu và file xuất cũ (×1 000 cho giây, ×60 000 cho phút); `settings.properties` cũ đọc `loginGapSec` × 1 000.
  "Giữ số liệu từng phút (ngày)" của Thống kê vẫn tính bằng ngày: đó là thời hạn giữ dữ liệu, không phải nhịp chạy.

#### Chỉ định quái để đánh: `farmmobs` (danh sách id loại quái, trống = mọi loại) · an toàn · giữ

- Lọc template trong `FarmEngine.set`. Đã chạy thật (s99, s101). Không gói thêm.

#### Đánh siêu quái: `farmsuper` (0/1, tắt) · an toàn · giữ

- Bật thì Tàn sát đánh cả siêu quái (khoảng 7 % số lần hồi sinh, `farm-strategy.md` mục 15). Không gói thêm.

#### Đóng băng quái: `dbq` (0/1, tắt) · an toàn · giữ

- Chỉ phía client: quái được vẽ ở điểm sinh (`Mob.update`). Server vẫn cho quái đánh. Đây là tính năng hiển thị và giúp toạ
  độ mục tiêu phía client khớp điểm sinh phía server; không làm tăng tỉ lệ trúng (s85: 50 % so với 48 %). Không gói.

#### Go back: `gb` (0 tắt, 1 map + khu, 2 map + khu + chỗ đứng; mặc định 1) · an toàn · sửa · benchmark không

- **Người chơi chọn:** trở lại tới mức nào. Giá trị 3 ("chỉ map, khu do Tự đổi khu chọn") bị bỏ: mod tự nhận biết (nguyên tắc
  3). Khi `farmhop`, `bossscan`, `bosshunt` hoặc `evhunt` đang bật, Go back chỉ đưa về map, khu do tính năng đó chọn.
- **Mod tự làm:** chờ HomeHeal xong; chờ hồi phục khi về nhà vì hết đậu (C1); nhường chuyến tự đưa về (Về nhà hồi phục, Cất đồ khi đầy túi,
  Đi săn boss) rồi đi tiếp sau chuyến đó, bỏ chỗ đã lưu khi có chuyến đi khác (Body, mức chuyến đi);
  cập nhật khu đã lưu khi `farmhop` đổi khu.
- **Hành vi:** **một** cài đặt duy nhất trong hook, `GoBackTask`, dùng cho cả ba tình huống: chết rồi về nhà, bị đưa sang map
  khác, đăng nhập lại. Bỏ `J/mod/auto/GoBack.java` và XMap của mod; manager không còn `walkBack`/`zoneBack` riêng mà chỉ gửi
  map, khu, chỗ đứng đã lưu xuống hook sau khi đăng nhập (lệnh hiện có `goto` mang thêm khu và toạ độ). Đường đi qua `Travel`
  (đi bộ tới cổng, capsule nếu được chọn, E11); về khu qua ZoneCore (≤ 3 lần, cách ≥ 5 s); về chỗ đứng (mode 2) bằng
  `MovePoint`, không dùng `AutoMove`. Khi chết: chờ server đặt trạng thái chết, gửi `-15` một lần, chờ vào map nhà; không lặp
  mỗi 5 s.
- **Đã làm (P1.7, 2026-11-03).** `H/hook/core/GoBackTask` chạy từ `ManagerHook.tick`. Chỗ đã lưu (map, khu, x, y) theo nhân
  vật khi ở map đã lưu và không đang quay lại; chuyến đi của chủ khác ở mức TRIP (Đi tới map, Auto map, lệnh `stash`, chuyến
  đổi map của săn sự kiện) làm quên chỗ đó, chỗ mới bắt đầu nơi chuyến kia dừng. Chuyến tự đưa về (Về nhà hồi phục, Cất đồ
  khi đầy túi, cả cuộc Đi săn boss kể cả lúc dò khu ngoài TRIP) thì giữ chỗ: `GoBackTask.takeTrip`/`hold` dừng Go back
  đang chạy và nhường thân (trước đây Cất đồ phải chờ Go back xong, Đi săn boss bỏ thông báo), chỗ đã lưu đứng yên trong lúc
  chuyến đó chạy; chuyến xong thì Go back đi tiếp (ngay nếu nó đang chạy dở, không thì sau 5 s ngoài map đã lưu, kể cả từ nhà
  sau Về nhà hồi phục khi không còn gì để đánh), hoặc chỗ lại theo nhân vật nếu chuyến kia đã đưa về. Đi săn boss chỉ
  `resume` chỗ lúc bắt đầu săn khi Go back không còn giữ chỗ nào. Giữ quá 15 phút thì bỏ (chủ quên nhả). `goto` vẫn huỷ Go back; ra màn chọn server, đăng nhập hay chọn nhân
  vật cũng quên (manager gửi lại sau khi rớt mạng). Chết: `-15` do `DeadHome` gửi (một nơi cho mọi tính năng: `gb` 1/2,
  Tàn sát, săn sự kiện, `akb`, Đi săn boss): 2 s sau khi chết (45 s khi săn sự kiện bật: map sự kiện có thể tự hồi sinh),
  lại mỗi 20 s khi vẫn chết, dòng `[deadhome]`; không còn chờ `statusMe 14` (lượt S1 nằm ở `statusMe 5` suốt lúc chết).
  Phiên vẫn nối mà server không trả lời gì (3 lần đổi map treo liền, 3 lần `-15` không trả lời, Tàn sát 45 s không quái
  sống và 2 lần hỏi danh sách khu không trả lời, ở map đã từng trả lời danh sách khu) thì `Link` đóng phiên như một lần
  rớt mạng thật (`mSystem.onDisconnected`), dòng `[login] ... closing`, auto login vào lại, tối đa một lần mỗi 5 phút. Ra khỏi map đã lưu 5 s (không do chuyến của mình) hoặc manager gửi `goto map khu x,y`
  sau khi đăng nhập lại: claim TRIP `goback`, `Travel.to` (chờ HomeHeal, capsule theo thẻ Phương tiện), rồi khu qua
  `ZoneCore.join(khu, ASK)` một lần (ZoneCore thử tối đa 2 lần với khu đó, cách ≥ 5 s; khi `farmhop` hoặc `evhunt` giữ quyền
  chọn khu thì bỏ qua bước này), rồi `gb` 2 thì `MoveCore.go` tới chỗ đứng (theo `mapmove`, như Go back cũ). Chuyến hỏng thì
  quên chỗ, không lặp. Manager bỏ `walkBack`/`zoneBack`/`act move`: khi rớt mạng lưu {map, khu (−1 nếu `farmhop`, `bossscan`,
  `evhunt` hoặc `bosshunt` bật), "x,y"} rồi sau khi vào game gửi `goto` bốn tham số (hook API 1 cũ chỉ đọc map). Đã xoá
  `J/mod/auto/GoBack.java`, bộ lập đường của XMap (`update`, `start`, `moveTowardMap` mở capsule theo `quickCapsuleMode`),
  `XmapStep` và `TaiptMod.quickCapsuleMode`; bảng nối map và bước đi chuyển sang `H/hook/core/MapLinks`, `MapStep`.
  `XMap.java` (lớp rỗng còn lại vì import của `BossNotify`) đã xoá cùng import đó. Test: `GoBackTaskTest`.
- **Gói:** `-15` (khi chết), `-7` do `Char` gốc, `-23`, `21`, `29`, `-91` (capsule, sau khi server mở bảng chọn).

#### Skill auto luyện tập: `farmskill0..2` (danh sách id theo hành tinh; Namek mặc định 17) · an toàn · giữ

- Skill đầu tiên đã hồi xong trong danh sách; trống thì mod chọn skill sát thương/giây tốt nhất. Không xoay skill (s82, s94:
  xoay kém hơn). `34` chỉ khi đổi.

### 2.2 Auto skill

#### Đóng băng skill: `skilllock0..2` (danh sách id theo hành tinh) · an toàn · giữ

- Skill trong danh sách không dùng được bằng tay (chạm, phím tắt); auto của mod vẫn dùng theo danh sách riêng. Kiểm ở
  `GameScr.doPlayerSelectSkill`. Không gói. Kiểm bằng test đơn vị phần đọc danh sách và kiểm offline trên emulator.

#### Skill được chọn: `autoskill0..2` (danh sách id theo hành tinh) · an toàn · sửa · benchmark có

- **Người chơi chọn:** skill nào được tự dùng khi hồi chiêu xong, kể cả Tái tạo năng lượng (8) và Trị thương (7).
- **Mod tự làm:** lúc dùng (TTNL khi HP hoặc KI ≤ 50 %, Trị thương khi HP < 70 %), không dùng khi ở nhà hoặc đang gồng, thứ
  tự khi nhiều skill cùng sẵn sàng.
- **Hành vi:** không còn tự gửi `selectSkill` theo nhịp riêng (hiện tại khoảng 3 gói chọn skill cho mỗi lần dùng, tranh skill
  đang chọn với Tàn sát). Skill tự dùng xin một **lượt** từ CombatCore (mục 4.3): CombatCore chèn lượt đó vào khe giữa hai đòn
  của chủ đang đánh (Tàn sát, Tự đánh, boss), gửi `34` một lần, ra skill (`-45` với status đúng bảng E6, hoặc gói có mục tiêu
  với Trị thương lên chính mình như client gốc), rồi chỉ chọn lại skill đánh khi chủ đang đánh cần ra đòn tiếp. Không có chủ
  đánh nào thì skill tự dùng chạy một mình, vẫn theo E3, E5.
- **Gói:** `34`, `-45`, `54`/`-60` theo skill.
- **Benchmark:** B6 (Tàn sát có `autoskill` bật không giảm TN/phút quá mức nhiễu so với tắt; số gói `34`/phút giảm so với bản
  hiện tại).

### 2.3 Auto map

#### Map đích: `mapgoal` (manager, −1 tắt, 0..999) · an toàn · giữ

- Manager gửi lệnh `goto` khi vào game và khi áp nhóm; hook đi bằng `Travel` (đường ít map nhất, `MapRoute`). Go back chạy
  trước (luật ưu tiên trong mô tả thẻ giữ nguyên). Đã chạy thật (s107).

#### Phương tiện: `mapcs194` (bật sẵn), `mapcs193` (tắt) (manager) · an toàn, `mapcs193` tiêu item · sửa · benchmark có

- **Người chơi chọn:** được dùng capsule đặc biệt (194) và capsule thường (193, mất một viên mỗi lần) hay không.
- **Mod tự làm:** thứ tự 194 → 193 → đi bộ; mở 194 khi chưa biết danh sách bãi đáp và đường ≥ 4 bước.
- **Hành vi:** giữ. Cách qua mỗi map theo `mapmove` (dưới đây, người dùng quyết 2026-11-02, thay quyết định đi bộ của P0.8):
  vào vùng waypoint bằng `MoveCore` rồi đổi map gốc (`Char.isInWaypoint`, cửa thì bấm popup cổng), menu NPC như hiện tại.
  Chờ menu NPC theo sự kiện (nhận menu NPC server gửi về) thay cho 500 ms + 2 s cố định; vẫn giữ trễ cỡ người bấm
  (0,4–0,9 s) trước khi chọn dòng. Bỏ biến dùng chung `TaiptMod.xmapMoveType` (lỗi kiểm kê mục 3.4 điều 10).
- **Gói:** `-7` do `Char` gốc, `-23`/`-33`, `33`/`32`/`22` (menu NPC), `-43` (dùng capsule), `-91` (sau khi server mở bảng
  chọn).
- **Benchmark:** B7 (thời gian trung bình mỗi chuyến đi bộ tới cổng so với dịch chuyển tới cổng, trên cùng 5 tuyến; chấp
  nhận nếu chậm hơn ≤ 30 %; nếu chậm hơn nhiều thì ghi câu hỏi ở mục 6, không quay lại dịch chuyển).

#### Di chuyển trong map: `mapmove` (0 Đi bộ, 1 Dịch chuyển; mặc định 1) · an toàn, ngoài cơ chế khi không có TDLT · mới

- **Người chơi chọn** (người dùng quyết 2026-11-02, nguyên tắc 9 của MODS.md: người chơi chọn, nhãn ghi thật): chuyến đi map
  (`Travel`: Map đích, Đi tới map…, chuyến bán đồ, chuyến TDLT; Xmap của Go back; tới Ca Lích; Go back về đúng chỗ đứng) dịch
  chuyển hay đi bộ. Không áp cho Tàn sát, Săn boss sự kiện, `akb` (vẫn theo E9). HomeHeal, ShopVisit, StashTrip tới NPC vẫn đi bộ.
- **Dịch chuyển (1):** mỗi chặng (một điểm trong map: cổng, NPC, chỗ cũ) có TDLT (`GameScr.canAutoPlay`) thì một bước
  nhảy thẳng lên mặt đất ở điểm đó (`FarmEngine.ground`), mọi khoảng cách; không có TDLT thì nhảy từng 150 px ngay từ
  bước đầu (lượt N3 của `research/bench-2026-11-02.md`: server từ chối mọi bước nhảy dài hơn và giữ mọi bước 150 px;
  bước nhảy bị từ chối mà rơi vào cổng thì đổi map gốc đi ngay, server đổi map theo chỗ nó giữ là cổng vừa vào, nên
  chuyến `goto 20` qua lại 16 ↔ 26 tới khi hết giờ; sửa ở `MoveCore`, thay một phần quyết định "mọi khoảng cách, có
  TDLT hay không" ngày 2026-11-02). Bước nhảy là `FarmEngine.teleportToward` (gói `charMove` duy nhất
  của mod, `CharMoveTest`), cách bước trước ≥ 400 ms (chung nhịp với Tàn sát, `teleportDue`). Server kéo lại (`46`
  RESET_POINT, `statusMe 16`) trong khung sau bước nhảy (1,5 s, hoặc 2 × p90 thời gian gửi tới exp của đòn trúng
  `CombatCore.rttP90` nếu dài hơn, tối đa 4 s; đêm ở Vũ trụ 4 có lần kéo về 1,9 s sau bước nhảy): không nhảy trong 2 s (E9), rồi chặng đó nhảy từng 150 px; bị kéo lại
  3 lần thì đi bộ. Chặng đã tới thì giữ là đã tới (Tàn sát hay thứ khác dời nhân vật đi không mở lại chặng), trừ khi server
  kéo lại chính bước nhảy đó. Tới nơi thì đổi map gốc. Không có chỗ đứng ở điểm đó (biển, trời): đi bộ.
- **Đi bộ (0):** `MovePoint` gốc, không bao giờ dịch chuyển.
- **Kẹt (cả hai cách, khi đi bộ):** 1,3 s không lại gần thêm 8 px (góc địa hình, tường làm `Char` bỏ điểm đi) thì lần lượt: nhảy
  gốc (`statusMe 3`, như nảy Kaioken), leo (điểm thẳng lên 72 px rồi ngang), đi lại từ phía gần của điểm (±40 px); vẫn kẹt
  thì dịch chuyển (theo bước 150 px) nếu `mapmove` = 1, một lần mỗi chặng, còn không thì chặng là "kẹt": `Travel` dừng với
  `need:kẹt địa hình…`, Xmap của Go back dừng và Go back thử lại sau. `Travel` ở một map quá 12 s (và mỗi 12 s sau) thì ép
  bước gỡ kẹt kế tiếp ngay.
- **Gói:** `-7` của bước nhảy (một gói), `-7` do `Char` gốc khi đi bộ, nhảy, leo; đổi map gốc.

#### Tốc chạy: `speed` (0 = tốc server, 1..8; mặc định 0) · an toàn, ngoài cơ chế khi lớn hơn tốc server · sửa

- **Người chơi chọn:** để tốc server (mặc định mới) hay ép một tốc cố định.
- **Hành vi:** không còn ghi `cspeed` mỗi 100 ms trên `AutoThread`. Hook ghi một lần khi người chơi đặt giá trị và một lần sau
  mỗi `ME_LOAD_POINT` (lúc server đặt lại tốc), trên luồng game. Giá trị 0 không ghi gì. Phía game mặc định 0 (bỏ mặc định 8 ở
  `TaiptMod.java:34`), khớp với manager. Manager hiện nhãn "ngoài cơ chế" ở tài khoản có `speed` lớn hơn tốc server báo về trong
  snapshot (MODS.md mục 2.9).
- **Gói:** không trực tiếp; mật độ `-7` do `Char` gốc theo tốc đang dùng (E8, E12).

### 2.4 Auto boss

#### Boss cần auto đánh: `akb` (0/1, tắt) + `bossnames` (tên, cách nhau dấu phẩy) · an toàn · sửa · benchmark có

- **Người chơi chọn:** bật hay tắt, và danh sách boss. Danh sách rỗng thì không đánh boss nào (giữ 5d8abb5).
- **Mod tự làm:** chọn boss gần nhất có tên khớp; skill theo "Skill săn boss"; chỗ đứng; khi nào nhường cho Tàn sát.
- **Hành vi:** viết lại trên CombatCore, bỏ hẳn đường của mod cũ:
  - bỏ `J/mod/auto/AutoAttack.java` (gói đánh tự dựng, hồi chiêu riêng `max(406, 1,2 · cd)`, chạy trên `AutoThread`), bỏ
    `TaiptMod.teleportTo` (3 gói `charMove`, tới 360 gói/phút), bỏ `KeepTarget.update`;
  - nhận diện boss: `charID < 0` **và** tên khớp danh sách (bỏ `BossInfo.isBossChar` theo chữ hoa đầu tên, vốn nhắm cả người
    chơi có tên chứa tên boss);
  - chủ "boss" có độ ưu tiên cao hơn Tàn sát và Tự đánh (mục 4.2): khi boss trong danh sách có mặt và đánh được
    (`Char.isMeCanAttackOtherPlayer`), Tàn sát tạm nhường thân, hạ boss xong thì tự chạy tiếp. Không còn hai bên cùng đánh;
  - có TDLT: bước nhảy tới mặt đất dưới boss trong tầm skill (E9), gói `-60` theo E3; không TDLT: auto-fire gốc lên boss, đi
    bộ, leo tường như Tàn sát;
  - `bossnames` vẫn có ba tác dụng (đánh, thông báo ở chế độ "chỉ boss trong danh sách", Tàn sát không rời khu vì boss đó).
    Ba tác dụng cùng một ý "boss tôi quan tâm", nên giữ một danh sách; mô tả thẻ ghi rõ cả ba.
- **Gói:** `-60` (một Char), `34`, `-7` do `Char` gốc hoặc một gói mỗi bước nhảy khi có TDLT.
- **Benchmark:** B8 (đòn được nhận/phút trên boss và thời gian hạ, so với bản hiện tại; chỉ đo khi boss trong danh sách tự xuất
  hiện trong lúc chơi bình thường, không gọi boss, không dò).

#### Rà boss: `bossscan` (manager, 0/1, tắt) · an toàn · giữ

- Các tài khoản cùng nhóm, cùng map đứng mỗi người một khu; ai thấy boss thì các tài khoản khác xin vào khu đó (lệnh
  `act zone`, ≤ 1 lần/15 s mỗi tài khoản, qua ZoneCore nên luôn ≥ 5 s). Thay đổi nhỏ: khi `bossscan` bật, ZoneCore giao
  quyền chọn khu cho Rà boss và `farmhop` tự đứng ngoài, nên bỏ dòng khuyên "nên tắt Tự động đổi khu" trong mô tả thẻ. Cần
  ≥ 2 tài khoản.

#### Skill săn boss: `bossskill0..2` (danh sách id theo hành tinh) · an toàn · giữ

- Skill đầu tiên đã hồi xong trong danh sách, khi chủ "boss" (`akb` hoặc `bosshunt`) đang đánh. Đi qua bộ chọn skill của
  CombatCore nên không gửi `34` thừa.

#### Đi săn boss được thông báo: `bosshunt` (0/1, tắt) · an toàn · **mới** · benchmark có

- **Nguồn:** C6 (Hirudegarn, Napa, trứng Mabu…) gộp với proposals 2.3 (lịch boss). Thay cho việc phải canh giờ.
- **Người chơi chọn:** bật hay tắt. Boss nào thì lấy từ `bossnames` (một danh sách, một ý).
- **Mod tự làm:** khi nhận thông báo `93` "Boss X vừa xuất hiện tại <map>" với X trong danh sách, và nhân vật đủ điều kiện vào
  map đó, mod đi tới map (Travel dưới TripLock "boss", capsule theo thẻ Phương tiện), dò khu qua ZoneCore (≤ 15 khu, 5 s mỗi
  khu, khu từng gặp boss đó xem trước, như Săn boss sự kiện), gặp thì giao cho chủ "boss" của CombatCore đánh; hạ xong, hoặc
  có thông báo "X vừa bị tiêu diệt", hoặc dò hết khu mà không thấy, thì để Go back đưa về chỗ cũ. Một chuyến tối đa 10 phút.
  Không đi khi `evhunt` đang chạy. Nhặt đồ của mình bằng PickCore.
- **Gói:** như Auto map, Đổi khu và Boss cần auto đánh. Không gói mới.
- **Benchmark:** B9 (số boss trong danh sách hạ được mỗi giờ khi treo, so với không bật; số lần đi mà không tới kịp).
- **Đã làm (P2.1, 2026-11-03; B9 chưa chạy, luôn mặc định tắt):** `H/farm/BossHunt`. Đọc `93` (CHAT_VIP, đã có trong EventBus) và
  thông báo `-25`/`94`: "BOSS X vừa xuất hiện tại Y" (không phân biệt hoa thường, bỏ "!" đầu, khoảng trắng thừa, dấu câu và
  "khu (vực) N" cuối); boss phải khớp `bossnames` (danh sách trống thì `bosshunt` không bật, như `akb`). Map: tên trùng khít
  (`TileMap.mapNames`), không thì tên map dài nhất (≥ 4 chữ) nằm trong chữ thông báo. Đi bằng Travel dưới Body `TRIP`
  (`bosshunt.go`; Travel trả `need:` khi map chưa mở theo nhiệm vụ thì dừng). Trong map: Body mức mới `BOSSHUNT` = 48 (dưới
  săn sự kiện 50, trên `akb` 45 và Tàn sát 40), chỉ muốn thân khi đang dò khu hoặc nhặt, không bao giờ khi boss trong danh sách
  có trong khu: lúc đó `BossAttack` (chủ `akb`, cả khi `akb` tắt nhờ cờ `BossAttack.hunt`) đánh. Dò khu qua ZoneCore hạng
  HUNT (`ModControl` đưa `BossHunt.hunting()` vào `choosers`): `29` ngay trước lựa chọn, ≥ 5 s giữa hai `21`, bỏ khu đầy, khu
  từ chối, tối đa 15 khu, lắng 1,5 s mỗi khu. Boss chết (HP 0 hoặc rời ở ≤ 5 %) thì nhặt đồ của mình 4 s (PickCore, theo
  `pickids`), rồi Go back: `GoBackTask.resume(map, khu, chỗ)` lúc bắt đầu (theo `gb`; `gb` = 0 thì đứng lại, không để lại
  yêu cầu về; chết giữa chuyến cũng về chỗ lúc bắt đầu, không về map boss). Boss của thông báo khớp `bossnames` theo mục không
  rỗng, không phân biệt hoa thường (`BossHunt.watched`; `BossInfo.isWatchedBoss` của `akb` coi mục rỗng như "Broly;" là mọi boss). Dừng khi có
  thông báo "… tiêu diệt" có tên boss, dò hết khu, quá 10 phút, rời map, chết (Go back và đường về nhà gốc lo), `evhunt` bật,
  tắt `bosshunt` (cả Dừng tất cả). Chưa làm: "khu từng gặp boss xem trước" (chưa có bộ nhớ khu cho boss thường). Test:
  `BossHuntTest` (các dạng chữ `93`, thông báo tiêu diệt, chọn map).

### 2.5 Auto nhặt

#### Item cần auto nhặt: `anhat` (0/1, tắt) + `pickids` (rỗng = mọi món) · an toàn · sửa · benchmark có

- **Người chơi chọn:** có nhặt khi không Tàn sát hay không, và món nào.
- **Mod tự làm:** thứ tự nhặt, đi tới, số lần thử (C12), bỏ món không nhặt được.
- **Hành vi:** bỏ `J/mod/auto/AutoPick.java`; mọi việc nhặt đi qua **PickCore** (mục 4.4), dùng chung với Tàn sát, Săn boss,
  HomeHeal. Khác bản hiện tại: không gửi `pickItem` từ xa ở mỗi lần update (khoảng 150 gói/phút), không dịch chuyển về chỗ cũ
  sau khi nhặt (3 gói), không thử lại theo nhịp 10 tick. `anhat` bật thì PickCore chạy cả khi không có tính năng đánh nào;
  Tàn sát không còn tắt `anhat`.
- **Gói:** `-20` theo E18, `-7` do `Char` gốc.
- **Benchmark:** B3 (đồ của mình nhặt được/giờ và TN/phút khi Tàn sát nhặt bằng đi bộ, so với dịch chuyển tới đồ).

#### Item auto bỏ qua không nhặt: `nopickids` (mặc định 342–345) · an toàn · giữ

- Dùng chung cho mọi tính năng nhặt qua PickCore. Không gói.

#### Item auto bỏ trong hành trang: `drop` (0/1, tắt) + `dropids` · tiêu tài nguyên · giữ

- Giữ thiết kế `DropQueue` (commit `6010b25`): duyệt túi từ ô cuối, `useItem(1,1,i,-1)`, chỉ chặn câu hỏi `-43` cho đúng ô vừa
  vứt và trả lời bằng gói "Có" gốc sau 0,4–0,9 s (E19, E20); `ItemGuard` không bao giờ vứt đồ có sao, `+N`, set, không giao
  dịch; không vứt ở map 21–23. Đổi nhỏ: chờ câu hỏi `-43` theo sự kiện thay cho 4 s cố định (vẫn bỏ sau 4 s nếu không có).

#### Cất đồ vào rương khi đầy túi: `stashfull` (0/1, tắt) · an toàn · **mới** · benchmark không

- **Nguồn:** C9 (Mod Cường Lê, DragonBoy237, OpenKore `storageAuto`).
- **Người chơi chọn:** có cho mod về nhà cất đồ khi túi gần đầy hay không.
- **Mod tự làm:** khi túi còn ≤ 2 ô trống và có đồ đáng giữ (có sao, `+N`, set kích hoạt, sao pha lê theo `ItemGuard`), mod
  dừng tính năng đánh (Body, mục 4.2), về nhà (capsule theo thẻ Phương tiện, không thì đi bộ), mở rương ở NPC như hiện có
  (`StashTrip`, mỗi món ≥ 700 ms), chuyển đúng các món đó, rồi Go back. Rương đầy thì dừng, báo manager và không thử lại trong
  phiên. Không bao giờ chuyển đồ đang mặc.
- **Gói:** `-7` do `Char` gốc, `-23`, `33`/`32`, `-40` type 1 (túi → rương) như người bấm (E21).
- **Kiểm:** test đơn vị cho phần chọn món (dùng lại `ItemGuardTest`), một lượt thật có quan sát trên tài khoản test.
- **Đã làm (P2.2, 2026-11-03), bậc an toàn:** trong `H/item/StashTrip` (cùng chuyến với lệnh `stash`, Body mức chuyến đi). Đồ đáng
  giữ là `ItemGuard.isValuable`: chỉ luật option (sao 102/107, set 127–144, `+N` từ +1), bản thường của cùng template không tính,
  "không giao dịch" (30) một mình không tính; sao pha lê dạng item riêng chưa nhận diện được (chưa biết template). Chỉ chạy khi một
  chủ đánh (Tàn sát, `akb`, săn sự kiện) đang giữ thân; xem túi 5 s một lần. Về: map (Travel), khu (`ZoneCore.join` hạng ASK,
  tính năng tự chọn khu thì giữ khu của nó), chỗ đứng (MoveCore), như Về nhà hồi phục; không qua Go back. Chuyến không cất được món
  nào hoặc hỏng thì 10 phút sau mới thử lại; rương không nhận thêm thì thôi trong lần vào game đó. Tắt `stashfull` (cả Dừng tất cả)
  dừng chuyến đang chạy. `StashFullTest`, `ItemGuardTest`.

### 2.6 Auto đậu thần

#### Đậu thần: 11 key · tiêu item, `chodau` tiêu tài nguyên · sửa (nhận `petbean`) · benchmark không

Key và giá trị: `eatbean` (0/1), `eatpct` (0..90, mặc định 20), `petpct` (0..90, 0 = tắt), `petbean` (0/1, chuyển từ thẻ
"Cho đệ ăn đậu khi đệ xin"), `beanreserve` (0..999, 5), `beanmax` (bỏ 2026-11-07: không giới hạn mỗi giờ), `thudau` (0/1), `xindau` (0/1),
`chodau` (0/1); `donatereserve`, `donatemax` đã bỏ (2026-11-07, không giới hạn).

- **Người chơi chọn:** có tự ăn không, ngưỡng của sư phụ và đệ, có cho đệ ăn khi đệ xin không, giữ lại bao nhiêu, trần mỗi giờ;
  có thu hoạch, xin, cho đậu không.
- **Mod tự làm:** lúc ăn, đường đi tới cây, chọn đúng mục "Thu hoạch" theo nhãn, nhịp xin và cho.
- **Hành vi:** `BeanKeeper` là **chỗ duy nhất** ăn đậu cho cả sư phụ và đệ:
  - mọi lần ăn đi qua `GameScr.doUseHP()` (hồi chiêu 10 s của client, E22). Khi auto gốc có TDLT đang chạy, nó cũng ăn ở 20 %
    qua cùng hàm và cùng hồi chiêu, nên không thể ăn quá 1 hạt/10 s; `beanmax` đếm theo số đậu trong túi giảm đi (mọi nguồn,
    kể cả auto gốc và lần ăn khi đệ xin), không đếm theo lần mod gọi;
  - `requestPean`: mod không tự gửi khi auto gốc đang chạy (auto gốc đã gửi mỗi 12 s khi hết đậu); chỉ gửi khi TDLT hiệu lực mà
    auto gốc đang tạm dừng vì mod giữ thân, tối đa 1 lần/12 s;
  - cho đệ ăn khi đệ xin (`petbean`): khi đệ của mình chat câu xin đậu (tối đa 10 s một lần phía server lậu), ăn một hạt nếu
    `BeanKeeper.canEat`;
  - thu hoạch: chỉ ở nhà, mở menu cây (`-34` type 1) rồi mới chọn dòng có nhãn "Thu hoạch" (E21), không bao giờ chọn dòng tốn
    ngọc; chờ menu theo sự kiện `-34`;
  - **Sửa 2026-11-07 (người dùng: xin đậu và cho đậu không chạy):** xin đậu bang mỗi 5 phút + 1–21 s (giới hạn của server),
    bất kể túi còn bao nhiêu (trước chỉ xin khi túi < 10 hạt nên không bao giờ xin); cho đậu: mọi yêu cầu của thành viên khác
    trong bang chưa đủ 5 lần, từng hạt như nút "Cho", không giới hạn phiên, không giữ lại trong rương (trước chỉ cho tài khoản
    trong `owners`, giữ 10 hạt, tối đa 20/phiên). Rương hết đậu (hoặc 3 lần cho liền không được trả lời) mà túi còn đậu thì
    `StashTrip.beans` về nhà cất các chồng đậu vào rương rồi quay lại (bật `eatbean` thì giữ chồng nhiều nhất), cách nhau ≥ 10
    phút. Đo live (Vũ trụ 15): xin lúc vào game và 318 s sau; cho 18 hạt vào 4 yêu cầu trong 3 phút; rương 7 → 0 thì tự cất
    đậu từ túi vào rương rồi cho tiếp. Lượt cho đậu ghi vào Nhật ký ở mức Tin (trước là Cảnh báo mỗi hạt). Bản cũ (đã thay):
  - dọn: bỏ `eats()` không ai gọi, nhánh `if` rỗng (`BeanKeeper.java:360`).
- **Đã xoá (2026-11-06, người dùng: "remove cơ chế tự về nhà trong auto luyện tập"; `HomeRest` và `HomeRestTest` không còn; thay bằng `hoisinh` khi chết, xem dưới). Phần dưới là ghi chép cũ.** **Hành vi cũ không có setting (C1, về nhà hồi phục):** khi đang có tính năng đánh, HP hoặc KI dưới `eatpct`, túi hết đậu và
  không có yêu cầu xin đậu nào sắp được cho, mod về nhà (capsule nếu thẻ Phương tiện cho phép, không thì đi bộ), để HomeHeal
  ăn đùi gà, rồi Go back. Tối đa 1 lần/10 phút; nếu vẫn hết đậu thì lần sau chỉ báo manager.
  **Đã làm (P1.10, `HomeRest`, chạy từ `BeanKeeper.tick`):** "hết đậu" là túi ≤ `beanreserve` (đúng lúc BeanKeeper báo hết đậu,
  không ăn nữa); "có tính năng đánh" là Tàn sát, `akb` hoặc săn sự kiện xin thân. Chuyến về là chủ mức TRIP (`homerest`): Travel
  về nhà, HomeHeal (mức HOME) ăn đùi gà, cho thu đậu trong lúc ở nhà; ở nhà tới khi đầy HP/KI hoặc 15 s không có gì hồi; rồi
  Travel về map cũ, `ZoneCore.join` khu cũ (chỉ hỏi, hạng `ASK`: `farmhop`/`evhunt` giữ khu thì bỏ qua), MoveCore tới chỗ cũ. Go back cũ không dùng ở đây (nó bị xoá mốc khi có chuyến đi).
  Dừng ngay khi tắt `eatbean` (kể cả Dừng tất cả) hoặc chết; hết chuyến mà không còn chủ đánh nào thì ở lại nhà. Test: `HomeRestTest`.
  **Sau lượt V1 (bench-2026-11-02.md):** `eatbean` tắt mà TDLT bật thì luật ăn đậu gốc (`CombatCore.stockBean`: 20 %, ăn tới
  hạt cuối) thay cho `eatbean`: HP/KI ≤ 20 % và túi hết hẳn đậu thì cũng về nhà như trên. Chuyến này dừng khi không còn chủ
  đánh nào (Dừng tất cả tắt `farm`) hoặc chết. `requestPean` của vòng auto gốc (bị CombatCore giữ tắt) chưa được gửi lại:
  nếu server ghi nó thành yêu cầu xin đậu bang của mình thì `askOpen` chặn chuyến về nhà tới 5 phút. Cần kiểm live trước.
- **Hành vi mới không có setting (hồi HP ngoài tầm quái, `Recover`, sau lượt V1):** đây là chiến lược của mod (nguyên tắc 2),
  không phải setting. Lượt V1: hết đậu thì HP bị server giữ ở 1 trong 31 % thời gian giữa đám quái; 45 % gói `54` gửi lúc HP
  < 5 % và chỉ 1 % trúng (≥ 5 % trúng 50 %); HP chỉ hồi khi không còn quái trong tầm (24 k lên đầy trong 90 s). Về nhà hồi
  phục chỉ chạy một lần mỗi đợt hết đậu, sau đó chỉ báo.
  - **Khi nào:** có chủ đánh xin thân (Tàn sát, `akb`, săn sự kiện); HP ≤ một đòn gần đây; không có hạt nào ăn được ngay;
    không có chuyến đi, Về nhà hồi phục, HomeHeal, Go back hay đổi khu đang chạy.
    - "Một đòn gần đây" là trung vị các lần HP tụt trong 60 s, không tính lúc HP đang bị giữ ở 1. Kẹp trong khoảng 10–20 % HP
      tối đa. Ở V1, đòn trung vị là 30 k (10 % của 302 k), p90 là 60 k (20 %). Mức trên 20 % là ngưỡng của Về nhà hồi phục.
    - "Không có hạt ăn được": luật đang áp không có hạt để ăn, hoặc hồi chiêu 10 s của `doUseHP` chưa xong. Luật là
      `eatbean` (`BeanKeeper.canEat`), hoặc luật gốc khi có TDLT (túi còn hạt). Không TDLT và `eatbean` tắt thì không ai ăn đậu.
  - **Làm gì:**
    - Giữ thân ở mức TRIP (`recover`, qua `GoBackTask.takeTrip`, nên Go back giữ chỗ cũ). Các chủ đánh không gửi gói đánh
      nào. Auto-fire gốc bị tắt (`auto = 0`, bỏ focus).
    - Đi bộ tới chỗ đứng gần nhất mà trong 150 px không có quái sống, điểm hồi sinh hay boss. Server cho quái đánh người gần
      nhất trong 100 px, cộng thêm biên. Có tính điểm hồi sinh vì quái sống lại sau khoảng 5,6 s.
    - **Không dịch chuyển, kể cả khi có TDLT:** E9 chỉ cho dịch chuyển tới mục tiêu đánh, và chỗ đứng chờ không phải mục tiêu
      đánh. `MoveCore.walk` không bao giờ nhảy, kể cả khi đi bộ bị kẹt.
    - Không có chỗ an toàn trong khu: hỏi đổi sang khu đông người nhất chưa đầy (`ZoneCore.busiest`). Khu đông có người khác
      giết quái và chịu đòn. Lượt R1 và V1 cho thấy khu ít người nhận sát thương nhiều nhất. Danh sách `29` chỉ có số người,
      không có số quái.
      - Hạng chọn khu như Tự đổi khu (`HOP`). Khi thợ săn giữ khu thì không đổi.
      - Giữ khoảng 5 s giữa hai gói `21` (E14), không gửi `-1`.
      - Mọi khu của một map có cùng bố trí quái, nên đổi khu chỉ đổi độ đông.
      - Đổi lần nữa khi HP không tăng trong 30 s (quái vẫn với tới; server giữ HP ở 1 nên chờ mãi không hết). Tối đa 3 lần
        mỗi 10 phút, như BossDodge. Hết lượt thì báo `recover:HP không hồi, quái vẫn trong tầm`.
    - Trong lúc chờ đổi khu, hoặc khi không còn lần đổi khu nào, đứng ở chỗ xa quái nhất và vẫn không đánh. Đi bộ bị kẹt thì
      báo `recover:kẹt`.
  - **Hết khi:**
    - HP về 80 %, hoặc có hạt ăn được (chủ đánh lấy lại thân, luật đậu ăn ngay).
    - Chết, hoặc không còn chủ đánh nào (kể cả Dừng tất cả).
    - Về nhà hồi phục định về nhà: nó lấy chuyến đi từ guard.
  - **Chọn mức hồi 80 %:** hồi HP ngoài tầm quái và sát thương nhận vào đều gần tuyến tính, nên tỉ lệ đánh/chờ gần như không
    đổi theo mức hồi. Mức hồi cao thì chia đều chi phí mỗi lần đi ra, quay lại cho một đoạn đánh dài hơn, và còn khoảng 4 đòn
    p90 làm biên. Từ 10 % lên 80 % mất khoảng 70 s.
  - **Báo cáo:** `farm.state` và `event.state` là `recover:<bước>`; `buff.recover` cho `akb`; ô thời gian mới `RECOVER`
    (`farm.t.RECOVER`, `event.t.RECOVER`).
  - Test: `RecoverTest`, `MoveCoreTest` (đi bộ không nhảy), `ZoneCoreTest` (`busiest`). Chưa kiểm live.
- **Gói:** `-43` (ăn đậu theo template), `-114`, `-34`, `22`, `-51` type 1, `-54`.

### 2.7 Cấu hình đồ hoạ

#### Đồ hoạ: `xdh`, `anquai`, `anitem`, `annguoi`, `fx`, `tdhs` (0/1, tắt), `tg` (0..100, mặc định 60) · an toàn, `tg` ngoài cơ chế khi > 60 · sửa

- **Người chơi chọn:** bớt vẽ gì để nhẹ máy, và tốc game.
- **Hành vi:**
  - `annguoi` **chỉ bỏ qua lúc vẽ**, không xoá phần tử khỏi `GameScr.vCharInMap` (hiện tại `HideObjects.clearOtherChars` xoá
    thật và bỏ sót phần tử vì thiếu `i--`, làm `view2`, tìm theo tên và nhận diện boss trong khu mù). Bỏ `HideObjects`.
    Người bị ẩn không bao giờ thành mục tiêu của client gốc: chạm, chuyển mục tiêu bằng phím, tự chọn mục tiêu (`searchFocus`),
    đổi cờ PK và cừu sát đều bỏ qua `HideObjects.hidden(c)`; mục tiêu đang giữ bị ẩn thì bỏ. Không đổi gói gửi đi.
  - `tdhs` **chỉ ẩn hình** hiệu ứng Thái dương hạ san; trả lại kiểm tra bị đóng băng (`isFreez`) ở `GameScr:633`, `:5163`. Hiện
    tại nó cho chọn skill khi đang bị choáng, tức ảnh hưởng gameplay.
  - `xdh` không che `bgcolor` nữa: nếu người chơi đặt màu nền thì dùng màu đó cả khi xoá đồ hoạ.
  - `tg` giữ nguyên (đo được: tg 90 rút cast → gói 528–600 ms xuống 150–168 ms; tg 100 còn 49 ms; người dùng đã chấp nhận dùng
    ngoài cơ chế ngày 2026-10-24, `farm-strategy.md` mục 15). Mọi đồng hồ trong hook đã theo `System.currentTimeMillis()`, nên
    `tg` không làm lệch nhịp gói của mod; các cổng `gameTick % N` của mod cũ biến mất cùng các class cũ (mục 3).
  - `anquai`, `anitem`, `fx` giữ.
- **Gói:** không.

#### Nền: `bg` (0/1), `bgpath` (đường dẫn file), `bgcolor` (−1 mặc định, 0..0xFFFFFF) · an toàn · giữ

- `CustomBackground` giữ. Không gói.

### 2.8 Cấu hình hiển thị

#### Bảng thông tin: `view2..view6` (0/1) + `view7` (0/1, mới) · an toàn · sửa · benchmark không

- `view2` (người và boss trong map): thêm tia chỉ đường tới boss khi boss ở ngoài màn hình (C5), không key riêng.
- `view3` (thông tin sư phụ), `view5` (thông tin up): thêm HP/KI chính xác, % cấp, tiềm năng/giờ (proposals 1.1, 1.3). Bật
  `view5` không còn reset `FarmStats` (lỗi kiểm kê mục 1.7).
- `view4` (thông tin đệ): lấy dữ liệu từ nguồn thông tin đệ chung (mục 4.6), không tự kéo `petInfo` mỗi 60 s.
- `view6` giữ.
- `view7` (**mới**, "Đồng hồ hiệu ứng"): thời gian còn lại của hiệu ứng trên mình và trên mục tiêu (TDHS, thôi miên, trói, hoá
  đá, khiên, socola), hồi chiêu mọi skill, buff/item đang chạy (C18, proposals 1.2). Chỉ đọc `Char.isFreez`,
  `freezSeconds`, `-124`, `-106`, `Skill.lastTimeUseThisSkill`. Không gói.
  **Đã làm (P2.3, 2026-11-03):** `H/ui/EffectClock` thêm các dòng "Bạn:", "Mục tiêu:" (Char hoặc quái đang chọn), "Hồi chiêu:",
  "Buff:" (tên item theo icon) vào `ModStrip`. Thôi miên, choáng, khiên, khỉ, huýt sáo, TDHS lấy số giây client gốc tự đếm; bị trói
  và mọi hiệu ứng trên quái không có số giây trong client nên chỉ hiện tên; trói của mình có `holdSeconds`; hoá đá đếm từ lúc mod thấy
  (client không có đồng hồ). Socola không có cờ riêng trong client 2.5.2, chưa hiện. `view3` thêm HP, KI dạng số/tối đa và
  "Cấp N +x,yz%"; `view5` thêm "TN Sư phụ" (chỉ cộng phần TN tăng, cộng điểm không trừ) và TN/giờ, đặt lại cùng `FarmStats`; số này
  đếm mỗi khung trong game cả khi `view5` tắt (`H/hook/core/TnGain`, mốc bắt đầu là khung đầu vào game), bật `view5` chỉ
  để hiện.

#### Thông báo boss: `view1` (0 tắt, 1 mọi boss, 2 chỉ boss trong `bossnames`; mặc định 0) · an toàn · sửa (nhận `bossnotice`)

- Một việc, một setting: hai BOOL `view1` + `bossnotice` gộp thành một enum trên key `view1` (chuyển đổi ở mục 2.16).
- Sửa `BossNotify.formatElapsed` dùng `% 3600` thay cho `% 3660`.
- Thông báo boss gom về manager như hiện có (cảnh báo boss). Không gói.

### 2.9 Auto item

#### Item dùng tự động: `itemusems` ("id:đệm,…"; đệm mặc định 5 s, 0..3600) · tiêu item · sửa · benchmark không

- **Người chơi chọn:** item nào và đệm bao lâu sau khi hết hiệu lực.
- **Mod tự làm:** lúc dùng (hết icon hiệu lực + đệm + ngẫu nhiên 0–3 s), chờ xác nhận, điều kiện riêng (Máy dò 379 chỉ ở map
  92–100 khi đang đánh quái; Nho 211/212 khi thể lực ≤ 10 %), danh sách cấm `NEVER`.
- **Hành vi:**
  - **Capsule kì bí 380** không còn mở trên `AutoThread` mỗi 300 ms (khoảng 200 gói/phút). Mở trên luồng game: một viên, chờ
    phản hồi của server (túi đổi hoặc thông báo nhận quà), rồi viên kế sau 1–2 s ngẫu nhiên, khoảng 30–40 viên/phút như người
    bấm liên tục. Dừng khi túi đầy.
  - Timer của item đã dừng được đặt lại khi item vẫn còn trong danh sách mà người chơi áp lại nhóm hoặc khi item xuất hiện lại
    trong túi (lỗi `reset()` không được gọi).
  - Bỏ danh sách `AutoUseBuffItems` và cờ `TaiptMod.autoOpenMysteryCapsule` của mod cũ.
- **Gói:** `-43` type 0 (dùng theo ô, đọc ô từ túi mới nhất).

#### TDLT (tự động luyện tập): `tdlt` (0/1, tắt) · tiêu item · sửa (tách từ "Item cho đệ") · benchmark không

- **Lý do tách:** TDLT là item của sư phụ, đặt trong thẻ "Item cho đệ" là sai chỗ. Không gộp vào `itemusems` vì dùng 521 khi
  đang hiệu lực sẽ **tắt** TDLT (`research/tansat-tdlt-drops.md` mục 1), nên nó cần luật riêng.
- **Hành vi:** khi icon 4387 không có và túi có 521 thì dùng một lần, chờ `-116` byte 1 hoặc icon trong 10 s. Bộ đếm hỏng (3
  lần) được đặt lại khi người chơi áp lại nhóm hoặc bật lại, không chỉ khi thấy icon. Xoá nhánh mua ở Santa và `ShopVisit` (code
  chết, mua TDLT đã bị người dùng xoá).
- **Gói:** `-43` type 0.

### 2.10 Auto up đệ

#### Đánh quái khi đệ gọi: `petcall` (0/1) + `petcallskill0..2` · an toàn · sửa · benchmark không

- **Người chơi chọn:** có đánh giúp khi đệ gọi không, bằng skill nào (trống = skill tốn ít KI nhất).
- **Hành vi:** khi đệ **của mình** chat "sao sư phụ" (còn mới trong 10 s), chủ "petcall" xin thân ở mức ưu tiên thấp (mục
  4.2), chọn quái gần nhất trong 300 px, đánh một đòn qua CombatCore, rồi trả thân (tối đa 8 s). Chờ 300 ms cố định trước khi
  bấm thay bằng chờ `34` được gửi xong ở tick trước. Phần "giữ kết nối khi 15–25 phút chưa đánh" chuyển sang thẻ "Chống mất
  kết nối" (một việc, một setting). Kiểm TripLock (cả nhóm đệ hiện không kiểm).
- **Gói:** `34`, `54`, `-7` do `Char` gốc.

#### Chống mất kết nối: `antiidle` (0/1) · an toàn · giữ

- Đứng yên 4–7 phút (ngẫu nhiên) thì bước 12 px sang bên rồi lần sau bước lại, bằng `MovePoint` (đi bộ gốc). Nhận thêm phần giữ
  kết nối cũ của `petcall`. Không chạy khi có chủ khác giữ thân.

#### Up đệ Kaioken: `kok` (0/1) · an toàn · sửa · benchmark không

- **Hành vi:** chuyển từ `J/mod/auto/AutoKaioken.java` (mỗi 20 tick) sang hook. Giữ `petStatus(1)` khi đệ khác trạng thái 1
  (một lần, chờ phản hồi). Thay cú "nảy" `cy ± 40` + `charMove` tự gửi bằng thao tác nhảy của client gốc (đặt trạng thái nhảy như
  khi người chơi bấm phím lên), để `Char` gốc tự gửi `-7` khi rời đất và chạm đất (E8). Bỏ "nhảy tường bằng dịch chuyển" mỗi
  khung (`TaiptMod:147-166`, cx + 24 · hướng rồi `charMove`); gặp tường thì leo như Tàn sát (chạm một điểm phía trên bằng
  `MovePoint`).
- **Gói:** `-108` (một lần), `-7` do `Char` gốc.

#### Cờ khi bị đánh: `flagoff` (0/1), `flagon` (0/1), `flagonms` (1..600 phút, 10) · an toàn · giữ (nhận thẻ "Tự bật cờ")

- Đổi tên thẻ từ "Tự tắt cờ khi bị đánh". `flagon` chỉ có nghĩa sau `flagoff`, nên hai thẻ thành một; key giữ để không mất cấu
  hình. Thẻ có công tắc chính `flagoff`, `flagon` là tuỳ chọn con hiện khi `flagoff` bật.
- Sửa "bị đánh": chỉ tính khi có gói tấn công lên mình (`-11` quái đánh mình, `-60` có mình là mục tiêu), không tính mọi lần HP
  giảm (độc, Kaioken của mình).
- **Gói:** gói chọn cờ của bảng cờ gốc (`Service.getFlag`), ≤ 1 gói/3 s.

#### Item x2 TNSM đệ tử: `petx2` (0/1) · tiêu item · sửa (còn lại của "Item cho đệ")

- Dùng 1628 lại sau 30 phút + 5 s, hoặc 5 s sau khi icon hết. Đi qua cùng bộ lập lịch với `itemusems` (một đồng hồ "hai lần dùng
  item cách ≥ 1,5 s"). **Gói:** `-43` type 0.

#### Tự tách hợp thể: `petunfuse` (0/1) · an toàn · giữ

- Đang hợp thể thì dùng bông tai 921/454/1884 mỗi 10 s cho tới khi tách. Giữ hướng "tách" mà enhance-plan mục 4c đã chọn;
  thiết kế "giữ hợp thể" của MODS.md mục 5.2 F33 không làm. Ý tưởng C14 (hợp thể khi HP thấp) mâu thuẫn trực tiếp với thẻ này,
  để ở mục 6.

#### Trạng thái đệ: `petmode` (−1 giữ nguyên, 0..3; mặc định 1), `petgoal` (triệu, 0 tắt), `petgoalmode` (0..3, 3) · an toàn · giữ (nhận thẻ "Đổi trạng thái đệ theo sức mạnh")

- Một việc ("đệ ở trạng thái nào") nên một thẻ: `petmode` là trạng thái thường, `petgoal`/`petgoalmode` là trạng thái khi đệ
  đủ sức mạnh.
- Sửa: bộ đếm hỏng 3 lần được đặt lại khi áp lại nhóm (hiện bật tắt lại không reset); sức mạnh đệ đọc từ nguồn thông tin đệ
  chung (mục 4.6), tối đa 1 lần/5 phút.
- **Gói:** `-108` khi cần đổi, thử lại sau 10 s, tối đa 3 lần; `-107` theo E16.

### 2.11 Auto login

#### Auto login: `autologin` (manager, bật sẵn) · an toàn · giữ

- Giữ (`features/auto-login.md`, đã chạy thật ở Vũ trụ 15: 13–19 lần nối lại). Về lại chỗ cũ là việc của Go back (mục 2.1).
  Theo E26.

### 2.12 Auto chat

#### Auto chat: `atc` (0/1), `atcmode` (0 map, 1 thế giới), `atctext` (các câu cách nhau `|`), `atcdelay` (ms) · an toàn · sửa

- **Hành vi:** chuyển khỏi `AutoThread` sang luồng game. `atcmode = 1` gửi đúng gói kênh thế giới `-71` (hiện chỉ kiểm "≥ 5
  ngọc" rồi gửi chat map, nên kênh thế giới không chạy). Giới hạn dưới của `atcdelay` theo E25: 5 000 ms với chat map, 30 000 ms
  với kênh thế giới (manager kiểm khi lưu, hook kẹp khi nhận). Mô tả thẻ giữ cảnh báo "gửi công khai".
- **Gói:** `44` hoặc `-71`.

### 2.13 Lịch sử nhặt

#### Ghi lịch sử nhặt: `pickhist` (manager, bật sẵn) · an toàn · giữ (thêm lịch sử diệt boss)

- Giữ (`SlotController.recordPicks`, nguồn `ManagerHook.onPick`, `PickLog`). Thêm **lịch sử diệt boss** (C4) không key riêng:
  khi một boss mà chủ "boss" hoặc Săn boss sự kiện đang đánh biến mất với HP về 0 hoặc có thông báo "vừa tiêu diệt", ghi tên,
  map, khu, giờ và các món nhặt trong 30 s sau đó (cơ chế ghi nguồn của Săn boss sự kiện đã có). Xem ở tab Tài khoản.
  **Đã làm (P2.7, 2026-11-03):** `H/combat/BossKills` (vòng 50 dòng `seq|ms|boss|map|khu|của mình`, khoá `kills` của snapshot chậm)
  ghi khi mục tiêu của `akb` (cả khi Đi săn boss giao cho nó) hết là mục tiêu mà HP về 0, hoặc rời danh sách ở ≤ 5 % HP trong lúc mình
  còn ở đúng map, khu đó, còn sống và không đổi map; Săn boss sự kiện ghi ở chỗ nó đã đếm con hạ. "Của mình" = lần tụt HP cuối là đòn
  của mình (`HitRates.lastDrop`: của mình, không phải của mình, hoặc không rõ khi chưa thấy lần tụt HP nào từ lúc nhận
  mục tiêu; nhật ký ghi "đòn cuối không rõ của ai", cột `?`). Manager ghi nhật ký "hạ boss …" và nối vào `accounts/<id>/bosskills.csv` (tắt cùng
  `pickhist`), xem ở ngăn chi tiết → Lịch sử nhặt → Diệt boss. Chỉ lưu tên boss của server, không tên người chơi. Chưa làm: món
  nhặt trong 30 s sau và thông báo "vừa bị tiêu diệt" (nhặt vẫn ở Lịch sử nhặt theo giờ).

### 2.14 Săn boss sự kiện

#### Săn boss Halloween: `evhunt` (0/1, tắt) · an toàn · sửa · benchmark có

- **Giữ:** mục tiêu `charID < 0`, `cTypePk == 5`, tên bắt đầu bằng loại đã chọn; dò ≤ 15 khu mỗi map, khu từng gặp boss xem
  trước; skill hồi nhanh nhất; bỏ boss sau 3 lần bị kéo về; rời khu khi Zombie sắp chết; ghi nguồn đồ nhặt. Đã chạy thật
  (`event-halloween.md` mục 5.2; Bí ma 25,7/giờ có TDLT so với 11,4 đi bộ).
- **Sửa:**
  - đánh qua CombatCore với chủ "event", di chuyển qua MoveCore, nhặt qua PickCore;
  - không còn đặt `AutoPick.isAutoPick = false` (`EventHunter:152`);
  - thoát Zombie đi qua ZoneCore và **giữ 5 s** từ lần đổi khu trước (E14). Nếu chưa đủ 5 s thì đi bộ ra xa Zombie (ngược
    hướng, ≥ 200 px) cho tới khi được đổi khu, không gửi `21` sớm;
  - nhặt đồ rơi của boss vẫn không theo `pickids` (đồ boss sự kiện là mục tiêu), chỉ trừ `nopickids`; mô tả thẻ ghi rõ;
  - chết 45 s mới về nhà: đổi thành chờ server đặt trạng thái chết rồi gửi `-15` một lần (E23), giữ khoảng chờ 45 s chỉ như
    thời gian cho người chơi khác hồi sinh hộ (không có hồi sinh bằng ngọc).
- **Gói:** `-60`, `34`, `-7`, `29`, `21`, `-20`, `-15`.
- **Benchmark:** B10 (con/giờ qua CombatCore không thấp hơn e6; số lần bị kéo về/giờ không tăng). Chỉ đo khi sự kiện còn mở.

#### Boss cần săn: `evzombie` (bật sẵn), `evbima`, `evmatroi`, `evdoinhi` (0/1) · an toàn · giữ

- Ma trơi và Dơi nhí cần Túi Đựng Ngọc (`checkBag`). Không gói thêm.

### 2.15 Tính năng không có thẻ, lệnh một lần, ý tưởng không nhận

**Hành vi mod tự làm, không có key** (nguyên tắc 2, 3):

| Tính năng | Trạng thái | Thiết kế | Gói |
|---|---|---|---|
| HomeHeal (ăn đùi gà ở nhà) | sửa | Giữ (`H/hook/supply/HomeHeal.java`, đã chạy thật). Bỏ dịch chuyển tới đùi gà khi có TDLT (E9: đùi gà không phải mục tiêu đánh); luôn đi bộ (`MovePoint`), nhặt trong 40 px qua PickCore (đồng hồ 1 s chung). Chờ 5 s khi tới đổi thành chờ thấy ItemMap template 74 trong `vItemMap`, tối đa 5 s. | `-7` do `Char` gốc, `-20` (id −1) |
| Leo tường khi không TDLT (Tàn sát, săn boss) | giữ | Chạm một điểm phía trên rồi sang ngang (`MovePoint`), ≤ 4 lần, ≤ 12 ô. | `-7` do `Char` gốc |
| Rời khu khi có boss lạ (Tàn sát) | sửa | Mở rộng (C7): áp cho mọi chủ đứng một chỗ lâu trong khu (Tàn sát, Up đệ Kaioken, Chống mất kết nối, Đánh quái khi đệ gọi), không áp khi `bossscan`, `bosshunt`, `evhunt` hay Go back mode 2 đang giữ khu. Qua ZoneCore (E14). Không key, vì người dùng đã bỏ `nb` dạng setting và chọn "Tàn sát tự rời khu". **Đã làm (P2.4, 2026-11-03):** `H/hook/core/BossDodge`, một chỗ nhận diện boss lạ (`BossInfo.isBossChar` và tên không khớp `bossnames`; danh sách trống thì mọi boss là lạ). Tàn sát dùng chính chỗ đó cho lần rời khu của `ZoneHop` (boss trong danh sách không làm Tàn sát rời khu nữa, `akb` lấy thân khi bật). Chủ đứng một chỗ khác (`akb` đang chờ, Auto nhặt, `kok`, `antiidle`, `petcall`) rời khu vì boss không phải quái sự kiện (Bí ma, Ma trơi, Zombie, Dơi nhí vẫn chỉ làm Tàn sát rời khu như trước), một lần mỗi lần vào khu và tối đa 3 lần/10 phút (sau đó chỉ báo), bằng `ZoneCore.escape` (đi xa trong lúc chờ 5 s, một `-1`); không áp khi Tàn sát chạy, săn sự kiện giữ quyền chọn khu, có chuyến đi hoặc Go back đang quay lại (cách hiểu "Go back mode 2 giữ khu"), `akb` đang đánh, chết, tải map. Báo `zone.dodged`. Chưa biết `bossscan` của manager (bên manager). Test: `BossDodgeTest`. | `29`, `21` |
| Phản ứng khi bị người chơi đánh (C21) | mới | **Đã làm (P1.10):** `ZoneKeeper` (nay `ZoneCore`, P1.5) nghe `-60`, chủ của mod giữ thân (`Body.attackOwnerAbove(AK)`) thì `escape` (đi xa trong lúc chờ 5 s, đúng một `-1`), một lần mỗi lần vào khu (đặt lại ở `MAP_READY`); không đặt `isAutoPlaySuspended` (nó tắt dịch chuyển của Tàn sát), không đánh trả; báo `zone.attackedby`, `zone.attackedat` (cảnh báo phía manager còn chờ). Như auto gốc (`Controller.java:3407-3410`): khi đang có chủ đánh mà nhận `-60` có mình là mục tiêu từ một người chơi (`charID > 0`), đúng **một** đường gửi `requestChangeZone(-1)`: nếu auto gốc đang chạy (không chủ nào của mod giữ thân) thì để client gốc tự gửi như hiện có; nếu mod đang giữ thân (auto gốc bị tạm dừng, mục 4.2) thì ZoneCore gửi một gói, chỉ khi mốc đổi khu chung (mục 4.5) đã qua 5 s (E14). Báo manager tên người đánh. | `21` |
| Về nhà hồi phục khi hết đậu (C1) | **đã xoá** (2026-11-06) | Người dùng bỏ: hết đậu không còn tự về nhà ăn đùi gà. Hồi HP ngoài tầm quái (`Recover`) vẫn chạy. | |
| Tự hồi sinh bằng ngọc (`hoisinh`) | mới (2026-11-06) | Thẻ "Tự hồi sinh bằng ngọc" (Auto luyện tập, mặc định tắt, Dừng tất cả tắt). Chết khi có tính năng điều khiển nhân vật (Tàn sát, Go back, săn sự kiện, `akb`, săn boss) hoặc TDLT gốc đang chạy, còn ≥ 1 ngọc (`luong + luongKhoa`): sau 2 s gửi "Hồi sinh ngay (1 ngọc)" của menu chết (`ME_LIVE`, `Service.wakeUpFromDead`), tối đa 2 lần mỗi lần chết, cách 5 s. Không được hồi sinh, hết ngọc, hoặc đã 10 lần trong 10 phút thì về nhà miễn phí (`-15`) như cũ. `H/hook/core/DeadHome`, test `DeadHomeTest`. Bật không có hộp "Tiêu ngọc" (MODS.md 0.7). **Đo live (Vũ trụ 4, 2026-11-06):** Tàn sát bật, Tự phát nổ (`act` của Driver: `skill|1|14`) làm chết, 2 s sau gửi hồi sinh, sống lại đủ HP trước giây thứ 4; ngọc khoá 5 → 4 (ngọc xanh 0), không có hộp xác nhận nào trong game. | `ME_LIVE` gốc |
| Hồi HP ngoài tầm quái (sau lượt V1) | mới | Mô tả ở thẻ Đậu thần (mục 2.6). **Đã làm:** `H/hook/supply/Recover`, không key. | `-7` của `Char` gốc, `29`, `21` |
| Bỏ cảnh tàu vũ trụ khi đổi hành tinh (C8) | **không làm** (P2.5, 2026-11-03) | Đọc mã (`J/map/Teleport.java`, `Controller.java` `TELEPORT` và `loadCurrMap`): client 2.5.2 **đã bỏ phần bay**: đầu `Teleport.update` đặt `y = -80` khi tàu lên và `y = y2` khi tàu xuống, nên tàu chạm đất ngay khung đầu. Cảnh kết thúc không gửi gói nào: `Teleport` không gọi `Service`; khi tàu đi (type 0, của mình) chạm `y <= -80` thì client chỉ trả `Controller.isStopReadMessage = false` (luồng mạng thôi chờ ở `mSystem.waitWhileStopRead`, ngủ từng 1 s) rồi đặt `Char.ischangingMap = true`; tàu đến (type 1) chỉ tắt `isTeleport` ngay khung chạm đất. Thứ còn lại là lúc tàu đứng chờ `tPrepare` (11 khung ở hành tinh 0–2, 31 khung ở hành tinh khác, khoảng 0,4–1 s) và nhịp ngủ 1 s của luồng mạng. Tua nhanh `Teleport.update` giữ đúng chuỗi gói nhưng chỉ bớt tối đa khoảng 1 s mỗi lần đổi hành tinh, không đáng một nhánh mã; bớt nhịp 1 s thì phải sửa chỗ chờ của luồng mạng, ngoài phạm vi. Không có code. | gói gốc |
| Giới hạn số lần thử nhặt (C12) | mới | Trong PickCore: 3 lần mỗi món, bỏ món sau 5 s. | bớt `-20` |
| Chống thoát vì không bấm phím (`ManagerHook.guard`), ngắt khi kết nối im lặng 60 s (`STALL_MS`) | giữ | Không gửi gói. | không |
| Snapshot cho manager (400 ms) | giữ | Không ra mạng. | không |
| Nhích `charMove` khi vào map (`PetHelper.nudgeCharMove`, `Controller:1308`) | **bỏ** | Gói thêm ngoài khuôn gốc (E13); client gốc đã tự gửi khi cần. | — |

**Việc của manager, không có key trong ModCatalog:**

| Tính năng | Trạng thái | Thiết kế |
|---|---|---|
| Nút dừng khẩn cấp (C24) | **xong** (StopSwitch, lệnh `stop`, `ModCatalogTest`; kiểm lại 2026-11-03) | Nút trên thanh công cụ và menu chuột phải: gửi lệnh `stop` cho một slot hoặc cả nhóm; hook nhả mọi chủ của Body, tắt mọi key bật/tắt trong phiên (không ghi đè nhóm), dừng TripLock. Không phím tắt trong game (nguyên tắc 6). |
| Chế độ riêng tư (C26) | mới | Cài đặt của manager (không phải key mod): che tên tài khoản và tên nhân vật trong bảng, nhật ký và tiêu đề cửa sổ. **Đã làm (P2.6, 2026-11-03):** `ui/Privacy`, nút con mắt trên thanh trên, Cài đặt → Hiển thị; cả dải ô emulator ("Slot n"); phạm vi ở `control-manager.md` 7.6. Bảng tổng hợp nhóm (C30) đã có từ giai đoạn 2. |
| Bảng tổng hợp nhóm (C30) | mới | TN/giờ, vàng/giờ, sức mạnh đệ, trạng thái mod của mọi slot trên một bảng, từ snapshot sẵn có. |
| Bảng hiệu năng slot (C19) | mới | FPS, thời gian khung, RAM của emulator; chỉ số đo phía emulator. |
| Cảnh báo (captcha, người lạ, boss, thể lực, mất kết nối) | giữ | Đã có (MODS.md mục 5.2 "Bộ cảnh báo"); thêm cảnh báo bị người chơi đánh (C21). |

**Lệnh một lần** (`H/hook/control/Actions.java`, `ManagerHook`): giữ `act capsule`, `act earring`, `act zone N` (qua ZoneCore),
`act bag`, `act iconprobe`, `goto`, `stash`, `travel`, `owners`, `login`, `offline`, `download`. Sửa:
- `act move x,y` và `act focus`: đi bằng `MovePoint`, bỏ `AutoMove` (vòng `charMove` 150 ms, bước 48 px).
- `act uppoint`: bỏ luồng riêng `AutoUpPotential` (500 ms); cộng trên luồng game, mỗi lần chờ `-42` (chỉ số mới) về rồi mới
  cộng tiếp (proposals 3.3).
- Mới (C11, P3): `act set N`, mặc bộ trang bị N người chơi lưu trong manager, từng món một gói `-40` type 4 như người bấm.

**Ý tưởng không nhận** (ngoài các mục "Không khuyến nghị" của `community-mods.md` mục 4 và proposals mục 4, vốn vẫn loại):

| Ý tưởng | Lý do |
|---|---|
| C2 Hồi sinh bằng ngọc | Người dùng đã xoá `ahs` (enhance-plan mục 1). |
| C3 Đánh dấu cụm quái | Trùng `kts` (bán kính Tàn sát) người dùng đã xoá; chỗ đứng là việc của mod. |
| C22 Mua TDLT khi hết, C23 mua số lượng ở shop | Người dùng đã xoá `tdltbuy*`, `sell*` và bậc mua/bán. |
| C28 Lịch chạy nhóm | Trùng `onoff`, `offat`, `onat` người dùng đã xoá. |
| C29 Theo chân tài khoản chính | Trùng `gsm` người dùng đã xoá. |
| C20 Đổi khu khi người lạ vào | `farmhop` đã chọn khu theo trần đo được (có tính người trong khu); thêm một setting đổi khu nữa trái "một việc, một setting". Chỉ giữ cảnh báo. |
| C27 Bộ gõ TELEX | Giá trị thấp. |
| C10, C13, C14, C15, C16, C17, proposals 3.1, 3.5, 3.6 | Chưa nhận: cần nghiên cứu hoặc quyết định của người dùng, ghi ở mục 6. |

### 2.16 Chuyển đổi cấu hình

Manager đọc nhóm đã lưu (`ModProfile` qua `ManagerStore`) và tệp xuất cũ, chuyển như sau rồi ghi lại. Hook nhận key cũ từ manager
bản cũ vẫn hiểu (cột cuối). Key bị xoá thì bỏ khỏi nhóm như quy tắc hiện có (enhance-plan mục 1 "Chuyển dữ liệu cũ").

| Key cũ | Key mới | Quy tắc | Hook nhận giá trị cũ |
|---|---|---|---|
| `gb` = 3 | `gb` = 1 | Mod tự nhận biết `farmhop`/`bossscan`/`bosshunt`/`evhunt` để không xin lại khu cũ | 3 hiểu như 1 |
| `view1` = 1, `bossnotice` = 0 | `view1` = 1 | mọi boss | — |
| `view1` = 1, `bossnotice` = 1 | `view1` = 2 | chỉ boss trong danh sách | `bossnotice` = 1 khi `view1` = 1 → 2 |
| `view1` = 0 | `view1` = 0 | `bossnotice` bị bỏ | `bossnotice` bỏ qua |
| `speed` không có trong nhóm | không quản lý | Trên game, mặc định 0 (tốc server) | — |
| `speed` = 1..8 | giữ | Người chơi đã chọn; nhãn ngoài cơ chế khi lớn hơn tốc server | — |
| `atcdelay` < 5 000 (`atcmode` 0), < 30 000 (`atcmode` 1) | kẹp lên mức dưới | Báo trong nhật ký manager | kẹp |
| `petbean`, `flagon`, `flagonms`, `petgoal`, `petgoalmode`, `tdlt`, `petx2` | giữ tên | Chỉ đổi thẻ chứa key (`COMPONENTS`); thẻ gộp có `mainKey` của thẻ nhận (`eatbean`, `flagoff`, không có cho "Trạng thái đệ") | — |
| (không có) | `bosshunt`, `stashfull`, `view7` | Mặc định tắt | — |

`ModControl.neutral()` không còn chạy mỗi khung: chỉ chạy một lần khi hook khởi động, để đặt trạng thái trung tính cho các cờ
của mod cũ còn trong RMS (bán kính Tàn sát −1, né boss tắt…), rồi bị xoá cùng các class cũ ở P1 (mục 5).

**Key giao diện theo kế hoạch của [`docs/design/client-ui.md`](../design/client-ui.md)** (nhóm Cấu hình hiển thị, chưa có trong
tổng 90 key ở trên, thêm khi giai đoạn tương ứng của thiết kế UI được làm): `hud` (HUD cũ / mới), `uidebug` (bộ đếm FPS và
thông tin chẩn đoán), `uikeys` (phím tắt desktop). Chúng chỉ đổi cách vẽ và cách nhập, không gửi thêm gói nào.

## 3. Sửa lỗi và hợp nhất

Mỗi dòng ứng với một lỗi, chồng chéo hoặc chỗ lệch client gốc trong bản kiểm kê (cột "Kiểm kê" ghi mục). Cột "Pha" khớp lộ trình
ở mục 5.

| # | Vấn đề | Kiểm kê | Sửa | Luật | Pha |
|---|---|---|---|---|---|
| X1 | Tàn sát và Săn boss sự kiện đặt `AutoPick.isAutoPick = false` mỗi lần quyết định mà không trả lại, nên `anhat` tắt luôn sau khi farm dừng | 1.1 (a), 3.4.1 | Bước tạm (P0): lưu giá trị lúc farm/evhunt bắt đầu, trả lại khi dừng. Bước chốt (P1): xoá `AutoPick`; PickCore là bộ nhặt duy nhất, không ai tắt ai. **Xong ở P1.4 (2026-11-03):** `AutoPick` chỉ còn cờ `isAutoPick` (ModStrip đọc để vẽ tầm nhặt), chỉ `ModFlags` ghi cờ này (`PickCoreTest`) | — | P0, P1 (xong) |
| X2 | `akb` dùng gói đánh tự dựng của mod cũ, hồi chiêu riêng, dịch chuyển 3 gói `charMove` (tới 360 gói/phút), chạy trên `AutoThread`, không đứng ngoài khi Tàn sát chạy, nhận nhầm người chơi theo chữ hoa | 1.4, 2.4.10, 3.2 | P0: `akb` đứng ngoài khi `FarmEngine.running()` hoặc `evhunt`; thay `teleportTo` bằng một bước nhảy (E9) chỉ khi có TDLT, đi bộ khi không; gói đánh lấy cổng nhịp của Tàn sát (E3); nhận diện `charID < 0`. P1: viết lại trên CombatCore, xoá `AutoAttack`, `KeepTarget`, `BossInfo.isBossChar` | E1, E3, E9, E24 | P0, P1 |
| X3 | `ak` ghi `KeepTarget.target = null` mỗi khung, tranh mục tiêu với `akb`; phần `keep/rotate/names/find` là code chết | 1.1, 3.4.2 | Bỏ dòng xoá mục tiêu; xoá code chết; P1 chuyển sang CombatCore với chủ "ak" | — | P0, P1 |
| X4 | `speed` ghi đè `cspeed` mỗi 100 ms trên luồng phụ; game mặc định 8 còn manager hiện 4; không có "giữ tốc server"; không chặn tối đa | 1.3, 3.2, 3.4.3 | Giá trị 0 = tốc server, mặc định 0 cả hai phía; ghi một lần khi đặt và sau mỗi `ME_LOAD_POINT`; kẹp 1..8; nhãn ngoài cơ chế | E12, E24 | P0 |
| X5 | `annguoi` xoá thật khỏi `vCharInMap` và bỏ sót phần tử (thiếu `i--`) | 1.7, 3.4.5 | Chỉ bỏ qua lúc vẽ; xoá `HideObjects` | — | P0 |
| X6 | `tdhs` bỏ qua kiểm tra bị đóng băng | 1.7, 3.4.6 | Chỉ ẩn hình; trả lại `isFreez` ở `GameScr:633`, `:5163` | E7 | P0 |
| X7 | Ba đường đánh song song (`ak` auto-fire, `akb` tự dựng, `farm` gói nhanh), chỉ farm và evhunt loại trừ nhau | 2.4.10 | Một CombatCore (mục 4.3) và một Body (mục 4.2) cho mọi chủ: Tàn sát, Tự đánh, boss, săn sự kiện, đánh khi đệ gọi, skill tự dùng | E1–E6 | P1 (Body xong ở P1.2; CombatCore ở P1.3) |
| X8 | Hai bộ nhặt: AutoPick gửi `pickItem` ở mỗi lần update kể cả khi xa (khoảng 150 gói/phút, tối đa 50 lần mỗi món), rồi dịch chuyển về chỗ cũ (3 gói); bộ nhặt của farm riêng | 1.5, 2.4.8, 3.2 | Một PickCore (mục 4.4): hộp 40 × 40, đồng hồ 1 s chung, 3 lần mỗi món, đi bộ tới. **Xong ở P1.4:** bộ nhặt riêng của farm đã xoá; Tàn sát, săn sự kiện, Auto nhặt cùng đi qua PickCore (mục 4.4) | E18 | P0 (cổng 40 px + 1 s cho AutoPick), P1 (xong) |
| X9 | Go back có hai cài đặt (GoBack trong game và `walkBack`/`zoneBack` của manager); GoBack dùng XMap của mod và dịch chuyển tới cổng (`goThroughWaypoint`, 3 × `charMove`) khi `xmapMoveType` còn giữ giá trị sau một lần Travel; mode 3 chỉ để nhường khu | 1.1, 2.4.1, 2.4.2, 3.4.10 | Một `GoBackTask` trong hook (mục 2.1), đi qua Travel và ZoneCore; manager chỉ gửi chỗ đã lưu; bỏ `GoBack.java`, XMap của mod, `xmapMoveType`; bỏ mode 3 (chuyển 3 → 1). **Code xong (P1.7, 2026-11-03):** `GoBackTask` (mục 2.1); kiểm offline còn chờ | E9, E11, E14 | P1 (code xong) |
| X10 | Class mod cũ đã có bản thay vẫn được `AutoThread` gọi mỗi 100 ms (AvoidBoss, BossZoneScanner, LockPlayer, AutoFlag, AutoHealNamek, `AutoSkillExecutor.updateAutoTtnl`, PetHelper gọi đánh và khoá vị trí, danh sách `AutoUseBuffItems`); `ModControl.neutral()` ép cờ về tắt mỗi khung; code chết `TaiptMod.autoRevive`, `quickCapsuleMode`, `kaiokenMoveType`, `autoPickMoveType`, `tanSatRange`, ChatCommandItem, hotkey J/K/L | 2.3 | Xoá các class và biến trên khỏi `J/mod` theo nguyên tắc 6 (có bản thay thì xoá); `neutral()` chạy một lần lúc khởi động rồi xoá; `FarmPlanner` bỏ tham số `tanSatRange`. **Xong phần lớn ở P1.9 (2026-11-03)**, chi tiết ở dòng P1.9 mục 5; hotkey J/K/L, `kaiokenMoveType`, `autoPickMoveType` đã không còn từ trước. `quickCapsuleMode` xoá cùng bộ lập đường XMap ở P1.7. Còn: các phần vẫn được đọc ghi dưới bảng P1 | E24 | P0 (ngừng gọi), P1 (phần lớn xong) |
| X11 | `ZoneKeeper.escape` bỏ qua khoảng 10 s giữa hai lần đổi khu | 1.11; KB-C 8.3 | Mọi `21` qua ZoneCore với một mốc thời gian chung; thoát hiểm khi chưa đủ 10 s thì đi bộ ra xa rồi gửi đúng một gói khi đủ. **Xong (P0.5, P1.5):** ZoneCore, mốc chung 5 s cộng lùi theo câu "vui lòng đợi N giây" | E14 | P0, P1 (xong) |
| X12 | Gửi gói từ luồng thứ hai: `AutoThread` (AutoAttack, AutoChat, mở capsule kì bí, ghi tốc chạy), `AutoUpPotential` (500 ms) | 1.12, 2.3, 3.2 | Xoá `AutoThread` và luồng `AutoUpPotential`; mọi việc chuyển vào hook chạy ở `ManagerHook.tick`. Thêm test quét source: không lớp nào tạo `Thread` gọi `Service.gI()` | E24 | P0 |
| X13 | `AutoMove` gửi `charMove` mỗi 150 ms, bước 48 px (dùng bởi `act move`, Go back mode 2) | 1.1, 3.3 | Thay bằng `MovePoint` của client gốc; xoá `AutoMove` | E8 | P0 |
| X14 | Up đệ Kaioken nảy `cy ± 40` bằng `charMove` tự gửi và nhảy tường bằng dịch chuyển mỗi khung, kể cả khi XMap chạy | 1.9, 3.2 | Nảy bằng thao tác nhảy gốc; leo tường bằng `MovePoint`; chuyển vào hook | E8, E9 | P0 |
| X15 | `PetHelper.nudgeCharMove` gửi `charMove` (cy − 1) vô điều kiện mỗi lần vào map | 1.12 | Bỏ | E13 | P0 |
| X16 | Dịch chuyển tới thứ không phải mục tiêu đánh: Tàn sát tới đồ rơi (`pickUp` → `teleportTo`), HomeHeal tới đùi gà, Travel bước "dịch chuyển tới cổng" (`XmapStep` type 1) | 3.2; MODS.md mục 5 dòng `move` | HomeHeal và Travel: đi bộ (P0, không cần benchmark vì chỉ đổi thời gian, không đổi kết quả người chơi muốn; B7 đo để biết giá). Travel, Xmap và Go back: người dùng quyết lại 2026-11-02, dịch chuyển hay đi bộ theo `mapmove` (mục 2.3). Tàn sát tới đồ: đi bộ sau khi B3 cho thấy không mất quá mức nhiễu; nếu mất nhiều, ghi câu hỏi ở mục 6 trước khi quyết. P1.5 (2026-11-03) giữ nguyên luật MoveCore; phần còn lại chờ B3 và P1.12 | E9 | P0, P1 |
| X17 | `farmhop` đọc danh sách khu ngầm (≤ 1 lần/15 s trong 10 s cuối bucket); mô tả thẻ cũ ("sang khu ít người nhất") | 1.1, 3.1 | `29` chỉ ngay trước khi chọn khu đích; sửa mô tả thẻ. **Code xong (P1.5):** `ZoneHop` quyết rời trước, rồi một `29` qua `ZoneCore.askList` | E15 | P0 (mô tả), P1 (ZoneCore xong, B5 chưa chạy) |
| X18 | `petInfo` mỗi 60 s khi có tính năng đệ (`view4`, `petgoal`) | 1.7, 1.9, 3.1 | Nguồn thông tin đệ chung, tối đa 1 lần/5 phút khi có tính năng cần, cộng một lần sau khi mod đổi trạng thái đệ. **Xong (P1.6):** `PetInfoSource`. | E16 | P1 |
| X19 | `atcmode = 1` không gửi kênh thế giới; `atcdelay` cho phép 1 s; chạy trên `AutoThread` | 1.10, 3.4.4 | Gói `-71` thật; mức dưới 5 s / 30 s; luồng game | E24, E25 | P0 |
| X20 | `BossNotify` dùng `% 3660`; `view1` và `bossnotice` là hai BOOL cho một thông báo; `bossnames` ba tác dụng; `BossInfo.isBossChar` lỏng | 1.7, 2.4.5, 2.4.6, 3.4.7 | `% 3600`; enum trên `view1`; giữ một danh sách `bossnames` với mô tả đủ ba tác dụng; nhận diện boss bằng `charID < 0` | — | P0 (lỗi), P1 (enum) |
| X21 | `BeanKeeper.eats()` không ai gọi, nhánh `if` rỗng; auto gốc có TDLT ăn và `requestPean` song song với BeanKeeper; đậu ăn qua `petbean` không tính vào `beanmax`; ba công tắc cho đệ ăn ở hai nhóm | 1.6, 1.9, 2.4.4 | Dọn code chết; `beanmax` đếm theo số đậu giảm trong túi; không gửi `requestPean` khi auto gốc đang chạy; `petbean` vào thẻ Đậu thần | E22 | P0 (dọn, `requestPean`), P1 (gộp thẻ) |
| X22 | Timer `itemusems` không chạy lại khi id còn trong danh sách; capsule kì bí mở 300 ms/viên (khoảng 200 gói/phút) trên luồng phụ | 1.8, 3.2 | `reset()` khi áp lại nhóm hoặc item xuất hiện lại; capsule mở theo phản hồi server, 1–2 s một viên, luồng game. **Xong:** reset/hồi sinh timer và capsule theo phản hồi ở P0; ItemCore (P1.6) thêm đồng hồ chung. | E24 | P0 |
| X23 | Bộ đếm hỏng của `petmode` và `tdlt` kẹt sau 3 lần, bật tắt lại không reset | 1.9, 3.4.9 | Đặt lại khi áp lại nhóm hoặc bật lại | — | P0 |
| X24 | Code chết: TdltKeeper mua ở Santa + `ShopVisit`; `TargetKeeper` keep/rotate | 1.9, 3.4.8 | Xoá | — | P0 |
| X25 | `flagoff` coi mọi lần HP giảm là bị đánh | 1.9 | Chỉ tính `-11` và `-60` có mình là mục tiêu. **Xong (P1.11):** nghe `-11`, `-60` qua EventBus; cờ chạy cả khi không có đệ (`FlagTest`). | — | P1 |
| X26 | Nhóm đệ (trừ `antiidle`) không kiểm TripLock | 1.9 | Mọi chủ xin thân qua Body (mục 4.2), Body biết chuyến đi đang chạy | — | P1 (xong 2026-11-03 cho "đệ gọi", mục 4.2) |
| X27 | `tdlt` nằm trong thẻ "Item cho đệ" | 2.4.9 | Thẻ "TDLT" trong nhóm Auto item | — | P1 |
| X28 | `xdh` che `bgcolor`; `bg` và `bgcolor` hai công tắc | 1.7, 2.4.12 | `xdh` dùng `bgcolor` nếu đã đặt. Giữ `bg` riêng vì ảnh nền và màu nền là hai lựa chọn khác nhau. **Xong (P1.11):** `GameCanvas.paintBGGameScr` (`UpInfoTest`). | — | P1 |
| X29 | Bật `view5` thì reset `FarmStats` | 1.7 | Không reset khi bật; thêm thao tác "đặt lại số đo" trong manager nếu cần. **Xong (P1.11):** `ModFlags.setView` (`UpInfoTest`); chưa có nút đặt lại số đo. | — | P1 |
| X30 | Nhịp nhảy 400 ms (`TELE_GAP_MS`) nhanh gấp đôi auto gốc (khoảng 0,8 s); chuỗi bước 150 px ngoài khuôn gốc | 3.2; KB-S 3.1 | Chuỗi bước đã bỏ: có TDLT thì một bước, không giới hạn khoảng cách (người dùng xác nhận 2026-11-02); nhịp 400 ms giữ tạm, quyết sau B4 | E10 | P1 |
| X31 | `petunfuse` ngược với MODS.md mục 5.2 F33 ("giữ hợp thể") | 2.1 | Giữ `petunfuse` theo enhance-plan mục 4c; MODS.md mục 5.2 chỉ còn giá trị lịch sử | — | — |
| X32 | DropQueue ẩn hộp thoại và tự xác nhận | 3.2 | Giữ: đúng E19, E20 (chỉ câu hỏi của ô mod vừa vứt, gói "Có" gốc, trễ người bấm) | E19, E20 | — |
| X33 | `dbq` chỉ phía client | 1.1, 3.2 | Giữ, ghi rõ là tính năng hiển thị | — | — |
| X34 | `gb` mode 3, `pettdlt` trong spec không tồn tại, spec ghi `itemusems` thay `tdlt`, spec 13 nhóm còn code 14 | 2.2 | Tài liệu này thay spec ở enhance-plan mục 1 cho phần catalog; `ModCatalogTest` kiểm 14 nhóm và tên thẻ mới | — | P1 |
| X35 | Tài liệu cũ: MODS.md mục 0 còn `farmrest`, `kts`; dòng 7; mục 5, 7 còn mô hình toggle cũ | 2.1, 3.4.11 | Không viết lại MODS.md; thêm ghi chú đầu mục 5 trỏ về tài liệu này | — | xong cùng tài liệu này |

## 4. Kiến trúc lõi hook đề xuất

Ràng buộc: code hook ở `src/dragonboy252/manager/nro/`, class version 49, không lambda, không generic, dùng `Vector`/`Hashtable`;
mọi trạng thái của hook chỉ đọc và ghi trên luồng game. Các lõi dưới đây thay cho các mảnh đang rải ở `FarmEngine`, `EventHunter`,
`TargetKeeper`, `ZoneKeeper`, `TripLock`, `HomeHeal` và mod cũ; chúng không thêm gói nào client gốc không gửi.

```
Luồng mạng (Controller)            Luồng game (GameCanvas.update -> ManagerHook.tick)
-----------------------            ---------------------------------------------------------------
gói server tới                      EventBus.drain()  -> các lõi và tính năng nhận sự kiện
  -> EventBus.post(ev)  ------->    Scheduler.runDue() -> việc hẹn giờ tới hạn
     (chỉ ghi hàng đợi)             Body.tick()        -> chủ đang giữ thân chạy một bước
                                      CombatCore / MoveCore / PickCore / ZoneCore / ItemCore
                                    Features: tick nhẹ (cập nhật điều kiện, xin hoặc nhả thân)
                                    Snapshot cho manager
```

### 4.1 EventBus và Scheduler

- **EventBus** (`nro.hook.core.EventBus`): các dòng đã chèn vào `Controller` (qua `tools/manager/apply_hooks.py`) gọi
  `EventBus.post(type, a, b, obj)`; hàm này chỉ thêm một bản ghi vào `Vector` có `synchronized`, không làm gì khác. Đầu mỗi
  `ManagerHook.tick()`, `drain()` chuyển hàng đợi sang luồng game và gọi các bên đăng ký (`Hashtable` từ kiểu sự kiện tới
  `Vector` các `Listener`; `Listener` là interface một hàm, cài bằng lớp thường hoặc lớp ẩn danh, không lambda).
- Sự kiện tối thiểu: `MOB_HP (-9)`, `MOB_DIE (-12)`, `MOB_LIVE (-13)`, `MOB_SUPER (-75)`, `EXP (-3)`, `RESET_POINT (46)`,
  `ME_DIE (-17)`, `ME_LIVE (-16)`, `MAP_READY` (sau khi tải map xong), `ITEM_TIME (-106)`, `AUTOPLAY (-116)`, `BAG_CHANGED`,
  `PICKED (-20)`, `ITEM_GONE (-21)`, `ZONE_LIST (29)`, `SERVER_TEXT` (thông báo "vui lòng đợi N giây", "Khu vực đã đầy"…),
  `CHAT_VIP (93)`, `PET_CHAT`, `CAPTCHA (-85)`, `STAMINA (-68)`, `ATTACKED_BY_MOB (-11)`, `ATTACKED_BY_PLAYER (-60)`,
  `USE_PROMPT (-43)`, `MAGIC_TREE (-34)`, `PET_INFO (-107)`, `POINT (-42)`, `SPEED` (`ME_LOAD_POINT`).
- `DropQueue.takePrompt` hiện chặn câu hỏi ngay trên luồng mạng: giữ phần "không hiện hộp thoại" ở đó (phải quyết đồng bộ),
  nhưng việc gửi gói "Có" chuyển sang luồng game qua EventBus.
- **Scheduler** (`nro.hook.core.Scheduler`): `at(ms, Task)` và `await(eventType, filter, timeoutMs, Task onEvent, Task
  onTimeout)`. Đây là cách thay chờ cố định bằng chờ sự kiện (bảng ở mục 4.8). Đồng hồ là `System.currentTimeMillis()` qua một
  `Clock` thay được trong test.
- **Đã làm (P1.1, 2026-11-02).** `EventBus`, `Scheduler`, `Clock` ở `H/hook/core/`; `ManagerHook.tick` gọi `drain()`,
  `runDue()`, `Body.tick()` đầu mỗi khung, cả khi chưa vào game. Kiểu sự kiện của gói server là id `Cmd` của nó, sự kiện riêng
  của hook từ 1000 (`MAP_READY`, `PICKED`, `USE_PROMPT`, `CHAT`, `SERVER_TEXT`). Hàng đợi tối đa 2 048 bản ghi, đầy thì bỏ bản
  cũ nhất và đếm (`dropped`). `apply_hooks.py` chèn 23 lời gọi `post` vào `Controller`/`Controller2`, mỗi lời gọi đặt sau khi
  code gốc đã đọc gói và cập nhật trạng thái của nó, chỉ dùng biến cục bộ có sẵn: `-9`, `-12`, `-13`, `-17`, `-16`, `-42`,
  `46`, `-107`, `BAG`, `-34`, `68`, `-21`, `-19`, `29`, `-3`, `MAP_READY`, `-25`/`94` (`SERVER_TEXT`), `-116`, `-106`, `93`.
  `MAP_READY` là "bước tải map đã xong", có cả khi tải hỏng (về màn đăng nhập); ZoneCore (P1.5) phải kiểm thêm trước khi dùng.
  `ApplyHooksTest` chạy script hai lần trên bản sao. Chuyển sang bus: câu hỏi của DropQueue (`USE_PROMPT`; quyết ẩn hộp thoại
  vẫn ở luồng mạng, mỗi yêu cầu một lần), lượt nhặt cho Lịch sử nhặt và săn sự kiện (`PICKED`, trước chạy trên luồng mạng),
  bóng chat cho PetKeeper (`CHAT`, cũng trước chạy trên luồng mạng), `act uppoint` đếm `-42` qua `EventBus.count` thay cho
  `Controller.cmdCount`. **Giữ nguyên có chủ ý:** dấu thời gian đổi khu (`ZoneCore.sent` trong `Service.requestChangeZone`,
  ghi một `long volatile`): hoãn tới lần drain sau sẽ mở một khung hở để gói `21` của luồng game đi sớm hơn 5 s sau `-1` của
  auto gốc (E14). **Chưa làm:** `post` cho `-75`, `-85`, `-68` (thêm khi có bên nhận); `-11` và `-60` (có mình là mục tiêu, `a` = id người đánh, `obj` = Char người đánh) đã thêm ở P1.10/P1.11; Scheduler
  chưa có bên dùng, các chỗ chờ của mục 4.8 chuyển dần ở P1.4–P1.6. **Đã chuyển ở P1.3:** hồi chiêu `-94`
  (`UPDATE_COOLDOWN`). `Controller.cooldownSyncAt/Left` đã xoá; `apply_hooks.py` chèn `post(-94, skillId, left)` và chính
  việc dời mốc `lastTimeUseThisSkill` của code gốc chạy trên luồng game (`CombatCore.onCooldown`, trễ tối đa một khung, tức
  chỉ chậm hơn), cùng chỗ ghi `syncAt`. Nhờ vậy Tàn sát không bao giờ thấy mốc đổi trước khi thấy bản ghi (trước đây hai
  dòng liền nhau trên luồng mạng vẫn để hở một khe nhỏ, khi đó một lần đồng bộ bị đếm nhầm thành một đòn).

### 4.2 Body: một chủ giữ thân

- Thân (di chuyển, đánh, nhặt, đổi khu) có **đúng một chủ** tại mỗi thời điểm. `Body.claim(owner, priority)` trả về có được
  hay không; `Body.release(owner)`. Thay cho `TripLock` và các kiểm tra "đứng ngoài" rải rác (`FarmEngine.running()`,
  `EventHunter.active`, `TargetKeeper` đứng ngoài…).
- Thứ tự ưu tiên (cao xuống thấp):
  1. Dừng cứng: captcha, chết, đang tải map, nút dừng khẩn cấp (không ai giữ thân).
  2. Chuyến đi: HomeHeal, về nhà hồi phục (C1), Go back, Cất đồ (`stashfull`), lệnh `goto`/`stash`/`travel`.
  3. Săn boss sự kiện (`evhunt`), Đi săn boss được thông báo (`bosshunt`).
  4. Boss cần auto đánh (`akb`), khi có boss trong danh sách đánh được ở khu.
  5. Tàn sát (`farm`).
  6. Tự đánh (`ak`).
  7. Đánh quái khi đệ gọi (`petcall`), Up đệ Kaioken (`kok`), Chống mất kết nối (`antiidle`).
- Chủ ưu tiên thấp bị lấy thân thì nhận `onPreempt()` và tự dừng sạch (huỷ `MovePoint`, nhả mục tiêu); khi chủ cao nhả, chủ
  thấp đang chờ được gọi lại. Không chủ nào tự đổi cờ của chủ khác (hết lỗi X1, X3).
- Auto gốc có TDLT (`GameScr.isAutoPlay`): khi có chủ của mod giữ thân thì đặt `isAutoPlaySuspended`, nhả thì trả lại như cũ,
  để auto gốc và mod không cùng điều khiển nhân vật.
- **Đã làm (P1.2, 2026-11-02), chỉ tái cấu trúc, không đổi quyết định.** `H/hook/core/Body`: `claim(who, level, Owner)`,
  `release`, `owner`, `holds`, `ownerAt`, `busyAt`, `takenAbove`, `attackOwnerAbove`; `Owner.wants()`, `onPreempt(by)`,
  `onResume()`. Trong một mức, claim đầu giữ thân, claim thứ hai bị từ chối (như TripLock); claim mức cao hơn không xoá
  claim thấp, chủ thấp nhận `onPreempt` và được trả thân khi chủ cao nhả. `TripLock` đã xoá. Mức như code hiện có, chưa theo
  thứ tự trên: HomeHeal (`HOME`) trên chuyến đi (`TRIP`: `goto`, `event` khi săn sự kiện đi map, `stash`), trên săn sự kiện
  (`EVENT`), trên Tàn sát (`FARM`); `akb` vẫn đứng ngoài khi Tàn sát chạy (P0.3), đổi lên trên Tàn sát ở P1.3. `akb`, `ak`,
  Auto nhặt, PetKeeper, DropQueue, TDLT, đậu chỉ hỏi (`attackOwnerAbove`, `busyAt(TRIP)`), chưa claim; callback của các chủ
  đã chuyển đều rỗng. `BodyTest` so mọi câu hỏi mới với câu hỏi cũ trong cả 64 trạng thái. **X26 (2026-11-03):** "đệ gọi"
  (`PetKeeper.callStep`) chờ khi có chuyến đi hoặc HomeHeal (`busyAt(TRIP)`, `busyAt(HOME)`): lượt đánh dở thì dừng auto
  bắn, lời gọi chưa tính là đã trả lời nên còn hạn thì đánh sau chuyến (`PetCallTest`). Up đệ Kaioken (`AutoKaioken`, mã
  client) mới chỉ đứng ngoài Go back và lúc nhặt.
- **P1.3 (2026-11-02).** `akb` claim mức `AKB` = 45, trên Tàn sát (40), dưới săn sự kiện (50), và chỉ muốn thân khi trong khu
  có boss nó đánh được (đúng danh sách, đủ điều kiện HP, chưa bị bỏ qua). Khi đó Tàn sát chờ, không đổi khu né boss, rồi
  chạy lại khi boss chết hoặc biến mất. Tàn sát và săn sự kiện có `onPreempt` thật: dừng auto-fire gốc, huỷ `MovePoint`
  (và leo tường), nhả mục tiêu. Săn sự kiện bỏ qua lần bị chính chuyến đi `event` của nó lấy thân. **Auto gốc có TDLT:** không
  dùng `isAutoPlaySuspended`, vì cờ này là "bị người chơi đánh" của code gốc: `FarmEngine.teleporting()` và `pauseReason`
  đọc nó, đặt lên sẽ làm Tàn sát dừng. Thay vào đó `CombatCore.tick()` lưu `GameScr.isAutoPlay`, giữ nó tắt khi Tàn sát,
  `akb` hoặc săn sự kiện muốn thân, rồi trả lại giá trị cũ khi không còn ai muốn (cách `Travel` đang làm). Trước đây Tàn sát
  tắt nó và không bao giờ bật lại. **Mức dừng cứng** (chết, đang tải map, captcha, hết thể lực; E7) là điều kiện chặn trong
  CombatCore cho mọi gói đánh, `34` và lần nạp auto-fire, không đi qua `onPreempt`/`onResume`. Lý do: mỗi lần đổi khu là
  một lần tải map, nếu đi qua preempt thì trạng thái Tàn sát bị xoá sau mỗi lần nhảy khu.

### 4.3 CombatCore

- API: `engage(owner, target, SkillPolicy)`, `disengage(owner)`, `requestSlot(skillId, Task)` (cho Skill được chọn), `step()`.
  `target` là quái (theo `mobId`) hoặc Char (theo `charID`).
- Mỗi `step()`, theo thứ tự: mục tiêu còn sống (E2) → chọn skill theo `SkillPolicy` (danh sách theo hành tinh của chủ:
  `farmskill`, `bossskill`, `petcallskill`, hay "hồi nhanh nhất" của săn sự kiện) → nếu khác skill đang chọn thì `34` và dừng
  lượt này (E5) → trong tầm (E4)? nếu không thì nhờ MoveCore → cổng nhịp (E3) → gửi.
- Hai chế độ, chọn tự động theo `canAutoPlay` (nguyên tắc 3):
  - **QUICK** (có TDLT): `Service.sendPlayerAttack` với đúng một mục tiêu và `cdir`, bỏ animation, cổng E3 (hồi chiêu + 30 ms,
    sàn 500 ms, mốc exp − 100 ms). Đây là đường đã đo ở s91–s101, chuyển nguyên từ `FarmEngine`.
  - **STOCK** (không TDLT): `doSelectSkill` + `doDoubleClickToObj`, để auto-fire của client gốc ra đòn với hoạt ảnh và hồi
    chiêu của nó; nạp lại khi `auto ≤ 0`, tối đa 1 lần/s.
- Lượt của Skill được chọn: chèn vào khe khi chủ đang đánh vừa ra đòn và skill đánh còn hồi ≥ 300 ms; xong lượt thì không tự
  chọn lại skill đánh, để `step()` kế của chủ đó làm (một `34` khi thật sự cần).
- Theo dõi kết quả: `-3` khi quái còn sống là đòn được nhận; `-9` sát thương 0 là "miss" (dừng, nhờ MoveCore lại gần);
  `-12` là bỏ mục tiêu ngay.
- **Đã làm (P1.3, 2026-11-02): một đường gửi, chưa đổi chiến lược.** `H/hook/combat/CombatCore`. API thực tế:
  - `hitMob(level, mob, skill, now)` / `hitChar(...)` (QUICK) trả về `SENT`, `WAIT`, `SWITCH`, `DEAD`, `FAR`, `STOP`
    hoặc `BUSY`;
  - `select` (một `34`, không lặp lại trong 1 s nếu chưa ăn), `arm(level, target, paced, now)` (STOCK; paced là khi auto-fire
    đang tắt và tối đa 1 lần/s, cho `ak`, `akb`, săn sự kiện; Tàn sát nạp lại ngay khi đổi quái như cũ), `cast` (E6),
    `useOwn` + `slotFree` (Skill được chọn), `ready` (cổng E3 cho bên dịch chuyển trước), `landed(sentAt, now)`.

  Thứ tự kiểm: E7 → chủ cao hơn (`Body.attackOwnerAbove`) → E2 → E5 → E4 → E3 → E1. Trong `CombatCoreTest`, mỗi luật E1–E7
  có test riêng với `Clock` giả, một `Wire` ghi lại các lời gọi GameScr và một `ISession` giả sau `Service` thật, nên byte
  của gói `54`/`-60` được kiểm trực tiếp. Có thêm một test quét source: trong hook chỉ CombatCore gọi `sendPlayerAttack`.
  Cách chuyển từng chủ:
  - **Tàn sát:** giữ nguyên chọn quái, chọn skill, dịch chuyển, nhặt và số đo. Chỉ chuyển gói đánh nhanh, `34`, nạp auto-fire,
    `cast` và `alive()` sang CombatCore. Mốc nhịp theo exp vẫn do `observe()` của Tàn sát quy cho đòn của mình rồi báo
    `landed`, nên exp của đệ hay exp lạc không dời mốc.
  - **Săn sự kiện:** gói `-60`, `34`, nạp auto-fire.
  - **`akb`:** viết lại thành `BossAttack`, bỏ `AutoAttack.java`. Boss không mất HP trong 20 s, hoặc làm server kéo về 3 lần
    (E9), thì bỏ qua 2 phút để Tàn sát không bị giữ mãi.
  - **`ak`, `petcall`:** nạp auto-fire và `34` qua CombatCore.
  - **`autoskill`:** chỉ chạy khi `slotFree` (không có chủ đánh, hoặc skill đánh đang chọn còn ≥ 300 ms hồi chiêu). Không chọn
    lại skill cũ khi Tàn sát hoặc săn sự kiện giữ thân, vì chúng tự chọn lại.

  Luật mới chỉ chặn thêm, không nới; so với trước có ba chỗ khác:
  - sàn 500 ms tính từ gói đánh gần nhất của **bất kỳ** chủ nào;
  - hồi chiêu tính từ mốc muộn hơn giữa mốc skill và gói của mình, nên `-94 left = 0` không làm gói đi sớm (E3);
  - hết thể lực chặn cả săn sự kiện và `akb`.
- **Nâng cấp 02/11/2026** (`research/combat-deep-dive.md`):
  - quái chết tính từ `NPC_DIE` tới `NPC_LIVE` (`Mob.isDisable`), nên quái 1 HP vẫn được đánh nốt;
  - đánh tới chết qua đổi khu, nhặt đồ, tiêu điểm gốc và lúc bị lấy thân;
  - sàn 500 ms đặt ở `Service.sendPlayerAttack`, áp cho mọi gói đánh;
  - đòn của mình là `-3` bất kỳ loại trùng (≤ 100 ms) lúc HP mục tiêu vừa đánh giảm (loại chỉ là chỉ số tăng: 0 sức
    mạnh, 1 tiềm năng, 2 cả hai, `Controller.java:5706-5726`; server chính thức gửi loại 2 cho đòn của mình,
    `research/bench-2026-11-02.md`);
  - chủ có claim dừng khi có chuyến đi hoặc HomeHeal;
  - variant `kt`, `ks` mặc định bật; `st` tắt từ lượt N1 (`research/bench-2026-11-02.md`) tới khi đo lại; `base`
    dùng để so A/B.

  **Chưa làm:**
  - E4 cho chiêu đấm (thẳng ≤ 50 px, `dy` 18) và "miss thì dừng": hộp tầm vẫn là hộp gốc `dx − 20`, `max(24, dy)`. Chặn
    `dy` 18 sẽ làm Tàn sát kẹt ở quái lệch một ô đất (trong tầm nên không nhảy, ngoài luật nên không đánh), nên chờ
    benchmark;
  - lượt Skill được chọn mới là điều kiện khe, chưa phải `requestSlot(Task)`;
  - hai chỗ gửi gói đánh của mod cũ còn lại, ngoài CombatCore, được test khoá danh sách: `PetHelper` (không còn ai gọi từ
    khi bỏ `AutoThread`) và Trị thương lên chính mình (`AutoHealNamek`, gói `-60`, đi qua khe của SkillKeeper nhưng không qua
    sàn 500 ms). Cả hai xoá hoặc chuyển ở P1.9, nên X7 chưa xong hẳn. P1.9 đã xoá đường của `PetHelper`; Trị thương
    (`AutoHealNamek.healChar`) còn lại, nay chịu sàn 500 ms ở `Service.sendPlayerAttack`;
  - `KeepTarget` (Char đọc nó để giữ tiêu điểm boss khi không TDLT) và `BossInfo.isBossChar` vẫn còn, xoá ở P1.9 khi có
    khoá tiêu điểm thay thế;
  - B1, B6, B8, B10 chưa chạy.

### 4.4 PickCore

- Một hàng đợi ứng viên: ItemMap có `playerId` là mình hoặc −1, đúng danh sách của bên gọi (`pickids` hoặc "mọi món trừ
  `nopickids`"), trong tầm của bên gọi (Tàn sát 120 px như `PICK_REACH_PX` hiện tại, Auto nhặt 150 px, HomeHeal riêng đùi
  gà), không sát cổng map.
- Đi tới bằng MoveCore đi bộ; trong hộp 40 × 40 thì gửi `-20`. **Một đồng hồ 1 s chung** cho mọi gói nhặt của slot (E18).
  Mốc thời gian không nằm trong PickCore mà nằm ở chính `Service.pickItem` (sửa client theo nguyên tắc 1, hoặc chèn qua
  `apply_hooks.py`), vì người chơi vẫn tự nhặt bằng tay và hook không thấy lần đó; PickCore chỉ đọc mốc này. Cũng vậy với
  `Service.useItem` cho ItemCore (mục 4.6). Tối đa
  3 lần mỗi món, bỏ món sau 5 s hoặc khi nhận `-21`; nhận `-20` thì ghi `PickLog`.
- Không nhặt khi chết, túi đầy, đang đổi map hoặc khi chủ giữ thân không cho phép (ví dụ đang đánh mục tiêu chưa chết: Tàn sát
  chỉ nhặt giữa hai mục tiêu như hiện tại).
- **Đã làm (P1.4, 2026-11-03).** `H/hook/core/PickCore`, một món mỗi lúc cho cả slot:
  - mỗi tính năng là một `Spec`: Auto nhặt (`AUTO`, vòng tròn `TaiptMod.autoPickDistance`, mặc định 150 px, theo `pickids`),
    Tàn sát (`FarmEngine.PICK`, hộp 120 px, theo `pickids`), săn sự kiện (`EventHunter.PICK`, hộp 120 px, mọi món trừ
    `nopickids`). Danh sách `pickids`/`nopickids` nằm ở PickCore (`nopickids` mặc định 342–345 như manager); `Item.isInPickList`,
    `isInNoPickList` và các biến danh sách của `TaiptMod` đã xoá;
  - **đồng hồ 1 s** là mốc ở `Service.pickItem` (`PickCore.packet()`): mọi gói `-20` của client, kể cả nhặt bằng tay và
    đùi gà của HomeHeal, đặt mốc; một gói trong 1 s sau gói trước không được gửi (server cũng bỏ nó). PickCore chờ mốc này, nên
    lần bị chặn không tính là một lần thử;
  - `-20` chỉ khi `|dx| ≤ 40`, `|dy| < 40`; tối đa 3 lần mỗi món, lần thứ ba được chờ đủ 1 s rồi mới bỏ; bỏ món sau 5 s kể từ
    lúc bắt đầu; món đã bỏ không thử lại khi còn nằm đó;
  - ứng viên: `playerId` là mình hoặc −1, đồ của mình trước, rồi gần nhất; không sát cổng map (`FarmEngine.nearWaypoint`, mới
    với Auto nhặt); túi đầy thì chỉ còn tiền (template loại 9, 10, 34 vào ví, không cần ô; mới với Tàn sát, trước đây túi đầy
    là bỏ cả vàng); Auto nhặt có danh sách thì bỏ món đã đủ 99 trong túi như cũ; dừng cứng E7 qua `CombatCore.stopped()`;
  - **thân (Body):** Tàn sát và săn sự kiện chỉ nhặt khi chính claim của mình giữ thân, gọi từ bước quyết định của mình (Tàn
    sát truyền `yield` khi còn mục tiêu sống hoặc có quái vừa hồi sau lúc bắt đầu nhặt, giữ nguyên món đang nhặt). Auto nhặt chỉ
    chạy khi không ai giữ thân: không chủ đánh nào (`attackOwnerAbove(PICK)`), **và mới: không chuyến đi, không HomeHeal**;
    vẫn không chạy ở nhà, khi XMap hay Go back của mod đang chạy. Một tính năng nhặt khi món đang nhặt là của tính năng khác thì
    lấy lại từ đầu (ví dụ Tàn sát tắt giữa chừng, Auto nhặt nhặt tiếp);
  - **di chuyển:** đi bộ bằng một `MovePoint` (chỉ đặt lại khi đích đổi). Tàn sát và săn sự kiện có TDLT thì nhảy tới món đồ
    bằng bước nhảy của Tàn sát (`FarmEngine.pick`: PullBack, `TELE_GAP_MS`, không có chỗ đứng thì bỏ món), như trước: ngoại lệ
    (a) của E9 cho Tàn sát tới khi có B3. Săn sự kiện cũng nhảy tới đồ như code trước P1.4 (E9 chưa ghi ngoại lệ này, câu hỏi
    mở cùng B3). Auto nhặt không bao giờ nhảy, vẫn đi bộ về chỗ cũ sau khi hết món;
  - Auto nhặt chạy mỗi khung từ `ModControl.tick` (trước là mỗi 10 tick từ `TaiptMod.update`); Up đệ Kaioken chờ khi
    `PickCore.busy()`;
  - số đo giữ nguyên tên: `farm.picks` (món Tàn sát đang nhặt đã rời đất), `bench.pick.sent`, `bench.pick.got` (của Auto nhặt:
    gói đã gửi, lượt nhặt server xác nhận trong 3 s sau gói của nó);
  - `PickCoreTest` thay `AutoPickTest`; `FarmPickTest`, `BodyTest`, `TickPathTest`, `PullBackTest` theo API mới; test quét
    source: trong hook chỉ PickCore gửi `pickItem` (trừ HomeHeal, cùng đồng hồ). **Chưa làm:** HomeHeal chưa đi qua PickCore
    (chỉ chịu mốc 1 s ở `Service`); bỏ món khi nhận `-21` mới qua việc món biến khỏi `vItemMap`; B3 chưa chạy.

### 4.5 MoveCore và ZoneCore

- **MoveCore** (`nro.hook.core.MoveCore`):
  - `walkTo(x, y)`: đặt `MovePoint`; `Char` gốc tự gửi `-7` (E8). Có leo tường như `FarmEngine.climbWall`.
  - `jumpTo(target)`: chỉ khi `canAutoPlay` và target là mục tiêu đánh (E9). Tính chỗ đứng: mặt đất gần nhất dưới hoặc cạnh
    target trong tầm skill (`FarmEngine.ground`). Một `charMove`, một bước bất kể khoảng cách (E10, người dùng xác nhận
    2026-11-02). Không nhảy khi `statusMe 16` và 2 s sau; 3 lần bị kéo về thì báo
    chủ bỏ target 2 phút.
  - Là nơi duy nhất trong hook gọi `Service.charMove()`.
- **ZoneCore** (thay `ZoneKeeper`, giữ tên lớp để giảm diff nếu tiện):
  - nơi duy nhất **trong hook** gửi `21` và `29`. Mốc `lastZoneRequest` đặt ở chính `Service.requestChangeZone` (sửa client
    hoặc chèn qua `apply_hooks.py`), nên nó tính cả gói client gốc tự gửi (`requestChangeZone(-1)` khi bị người chơi đánh lúc auto,
    `Controller.java:3407-3410`) và lần người chơi chọn khu bằng tay; ZoneCore chỉ đọc mốc này, kể cả khi thoát hiểm (E14);
  - `request(zone, reason)`: nếu chưa đủ 5 s thì xếp hàng, không gửi; đọc `SERVER_TEXT` để lùi N s hoặc đánh dấu khu đầy 3 phút;
    khu im lặng từ chối 2 lần thì tránh 3 phút; tối đa 6 lần hoặc 120 s mỗi yêu cầu như hiện tại;
  - `list(Task onList)`: gửi `29` một lần ngay trước khi chọn (E15), chờ sự kiện `ZONE_LIST` tối đa 3 s;
  - quyền chọn khu: một tính năng giữ (`bossscan` > `bosshunt`/`evhunt` > `farmhop`); tính năng không giữ quyền thì không xin đổi
    khu (trừ thoát hiểm và phản ứng bị người chơi đánh).
- **Đã làm (P1.5, 2026-11-03).** `H/hook/core/ZoneCore` thay `ZoneKeeper` (giữ cùng máy trạng thái: một yêu cầu, 6 lần hoặc
  120 s, khu từ chối hai lần thì bỏ, thoát hiểm đi bộ ra xa rồi đúng một `-1`, C21). Thêm: `askList` gửi `29` chỉ khi một
  quyết định cần (bỏ qua nếu danh sách mới tới trong 3 s, nên `join` ngay sau đó không gửi `29` lần hai); `SERVER_TEXT`
  "vui lòng đợi N giây"/"chờ N giây nữa" lùi mọi yêu cầu thêm N s (`gapLeft` = max(5 s, lùi)), "Khu vực (này) đã đầy" bỏ
  khu đang xin (`takeFailedZone`, Tự đổi khu tránh 3 phút); quyền chọn khu theo hạng `MANAGER` (`act zone`: lệnh người chơi,
  Rà boss) > `HUNT` (`evhunt`) > `HOP` (`farmhop`) > `ASK` (Go back, Về nhà hồi phục): `join` của hạng thấp hơn chủ đang bật
  bị từ chối, không gửi gì; `escape` không bao giờ bị từ chối. Chủ đang bật do `ModControl.tick` báo mỗi khung theo cờ
  `farmhop`, `evhunt` (`bosshunt` thêm vào cùng chỗ khi có). Tự đổi khu bỏ lượt đọc danh sách ngầm (≤ 1 lần/15 s trong
  10 s cuối bucket): quyết định "có rời không" chỉ dựa trên số đo khu hiện tại và trí nhớ (`ZoneHop.worthLeaving`), rồi mới
  một `29`, chờ tối đa 10 s, chọn khu (`decide`/`pick`); một quyết định theo bucket vẫn chờ mục tiêu đang giữ chết. Săn sự
  kiện xin danh sách qua `askList`. Lớp chuyển tiếp `ZoneKeeper` đã xoá: dấu thời gian trong `Service.requestChangeZone`
  và thời gian chờ của HUD gọi thẳng ZoneCore. MoveCore không đổi.
  Test: `ZoneCoreTest` (hạng, lùi theo server, chỉ ZoneCore gửi `21`/`29` trong hook trừ ô chọn khu của người chơi),
  `ZoneHopTest.leavingIsJudgedWithoutTheZoneList`, `ZoneGapTest`. Chưa kiểm thật: câu "vui lòng đợi" có tới qua
  `SERVER_MESSAGE`/`SERVER_ALERT` không; B5.

### 4.6 ItemCore, nguồn thông tin đệ

- **ItemCore**: mọi `useItem` của mod (buff, capsule, TDLT, bùa đệ, bông tai, capsule bay) qua một hàng đợi trên luồng game, cách
  nhau ≥ 1,5 s, đọc ô từ túi mới nhất, chờ phản hồi (`ITEM_TIME`, `BAG_CHANGED`, `AUTOPLAY`) bằng Scheduler. `BuffScheduler`,
  `TdltKeeper`, phần item của `PetKeeper` chuyển sang dùng nó.
- **Nguồn thông tin đệ** (`PetInfoSource`): giữ bản thông tin đệ gần nhất từ `-107`; chỉ gửi `-107` khi có tính năng cần
  (`view4`, `petgoal`) và bản cũ hơn 5 phút, hoặc một lần sau khi mod gửi `-108`; dữ liệu thấy được từ Char của đệ trong map dùng
  trước khi cần hỏi.
- **Đã làm (P1.6, 2026-11-03).** `H/hook/item/ItemCore`: không xếp hàng bất đồng bộ mà là một cổng đồng bộ (`free`, `want`,
  `use`), vì `BuffTimer` bắt đầu 15 s chờ xác nhận ngay khi được phép dùng. Mốc dùng item đặt ở chính `Service.useItem` (type 0,
  mọi nguồn: bean của client gốc, capsule bay của Travel, `act capsule`, người chơi bấm tay); lần sau phải cách ≥ 1,5 s và đã
  thấy phản hồi (`BAG`, `ITEM_TIME`, `AUTOPLAY` đếm qua `EventBus.count`), tối đa chờ 5 s. Ưu tiên khi nhiều bên cùng chờ:
  TDLT > buff `itemusems` > item đệ (`petx2`, bông tai) > capsule kì bí 380 (test: một chuỗi capsule không làm TDLT chờ quá 1,5 s).
  `BuffScheduler` (timer và 380), `TdltKeeper`, `PetKeeper` dùng nó. Chỉ dùng mốc chung, không đi qua cổng: Travel (capsule
  bay), `Actions` (`act capsule`, `act earring`), DropQueue (gói "Có" phải theo đúng câu hỏi). `H/hook/pet/PetInfoSource`: mọi
  `-107` tới đều tính là bản mới (bảng đệ của client gốc, server tự đẩy); mod hỏi khi `view4`, `petgoal`, `petmode` hoặc tính
  năng đệ của mod cần, tối đa 1 lần/5 phút tính từ cả lần hỏi lẫn bản tới cuối; thêm đúng một lần 2 s sau `-108` của mod, bỏ
  nếu đã có bản tới. Test: `ItemCoreTest`, `PetInfoSourceTest`.

### 4.7 Từ key tới lõi

`ModControl.set(key, value)` chỉ ghi vào đối tượng cấu hình của tính năng sở hữu key (như hiện tại qua `ModFlags`, `ModOptions`);
tính năng tự xin lõi khi chạy. Không key nào trỏ thẳng vào cờ của mod cũ sau P1.

| Key | Tính năng (chủ) | Lõi dùng |
|---|---|---|
| `farm`, `farmhpmin/max`, `farmmobs`, `farmsuper`, `farmskill*`, `dbq` | Tàn sát (Body mức 5) | CombatCore, MoveCore, PickCore |
| `farmhop` | Tàn sát | ZoneCore (quyền chọn khu thấp nhất) |
| `ak` | Tự đánh (mức 6) | CombatCore |
| `akb`, `bossnames`, `bossskill*` | Boss (mức 4) | CombatCore, MoveCore |
| `bosshunt` | Săn boss được thông báo (mức 3) | Travel, ZoneCore, CombatCore, PickCore |
| `evhunt`, `ev*` | Săn sự kiện (mức 3) | Travel, ZoneCore, CombatCore, MoveCore, PickCore |
| `gb`, `mapgoal`, `mapcs*` | Go back, Map đích (mức 2) | Travel, ZoneCore, MoveCore |
| `anhat`, `pickids`, `nopickids` | Auto nhặt (chạy khi không ai giữ thân, hoặc qua chủ đang giữ) | PickCore |
| `stashfull` | Cất đồ (mức 2) | Travel, StashTrip |
| `drop`, `dropids` | DropQueue (không cần thân) | ItemCore, EventBus (`USE_PROMPT`) |
| `autoskill*` | Skill được chọn | CombatCore (lượt chèn) |
| `skilllock*` | Đóng băng skill | không (chặn đầu vào tay) |
| `eatbean`, `eatpct`, `petpct`, `petbean`, `beanreserve`, `beanmax`, `thudau`, `xindau`, `chodau`, `donate*` | BeanKeeper | ItemCore; thu đậu và cho đậu xin thân mức 2 khi phải đi |
| `itemusems`, `tdlt`, `petx2`, `petunfuse` | BuffScheduler, TdltKeeper, PetKeeper | ItemCore |
| `petcall*`, `kok`, `antiidle` | PetKeeper, Kaioken, AntiIdle (mức 7) | CombatCore, MoveCore |
| `petmode`, `petgoal*`, `flagoff`, `flagon`, `flagonms` | PetKeeper | PetInfoSource, EventBus |
| `speed` | MoveCore | EventBus (`SPEED`) |
| `xdh`, `anquai`, `anitem`, `annguoi`, `fx`, `tdhs`, `tg`, `bg*`, `view*` | Hiển thị | không gửi gói |
| `atc*` | AutoChat | Scheduler |
| `autologin`, `pickhist`, `bossscan` | Manager | lệnh `login`, `onPick`, `act zone` qua ZoneCore |

### 4.8 Chờ cố định đổi thành chờ sự kiện

| Chỗ chờ hiện tại (kiểm kê mục 3.3) | Thay bằng | Giới hạn trên giữ lại |
|---|---|---|
| ZoneKeeper 8 s chờ đổi khu, 3 s chờ danh sách | `MAP_READY` sau `21`; `ZONE_LIST` sau `29` | 8 s, 3 s |
| EventHunter lắng 1,5 s sau khi vào khu, 1 s arm | `MAP_READY` + danh sách Char đã có (`-5` của người trong khu tới) | 1,5 s |
| XMap/XmapStep 1 s mỗi bước, menu 500 ms + 2 s | `MAP_READY`; menu NPC tới | trễ người bấm 0,4–0,9 s trước khi chọn dòng, 4 s |
| Travel capsule 5 s, NPC 2,5 s, menu 4 s | bảng chọn của server (`-91` mở), menu tới | như cũ |
| HomeHeal chờ 5 s khi tới | thấy ItemMap 74 | 5 s |
| TdltKeeper 10 s | `AUTOPLAY` byte 1 hoặc icon 4387 | 10 s |
| PetKeeper 300 ms trước khi bấm; trạng thái đệ 10 s/lần | `34` đã gửi ở tick trước; `PET_INFO` hoặc thông báo của server | 8 s, 10 s |
| DropQueue 4 s không có kết quả | `USE_PROMPT` cho đúng ô | 4 s (trễ trả lời 0,4–0,9 s giữ nguyên) |
| BuffScheduler xác nhận 15 s | `ITEM_TIME` có icon | 15 s |
| AutoMove 150 ms/bước, AutoThread 100 ms, AutoUpPotential 500 ms | bỏ (MovePoint; luồng game; `POINT -42`) | — |
| Thu đậu 20 s / 6 s | `MAGIC_TREE` | 20 s |

## 5. Lộ trình

Công sức: **S** vài giờ, **M** 1–2 ngày, **L** lâu hơn. Rủi ro: tác động lên tài khoản và khả năng làm hỏng tính năng đang chạy.
Kiểm:
- **Test đơn vị:** trong `src/dragonboy252/manager-test` (đã có `FarmPlannerTest`, `ZoneHopTest`, `EventHunterTest`,
  `MapRouteTest`, `HomeHealTest`, `BuffTimerTest`, `ItemGuardTest`, `DropQueueTest`, `GoBackTest`) cho hook, và test của
  `:manager` cho catalog và chuyển đổi. Đồng hồ giả qua `Clock`, gói ghi vào một `Service` giả để đếm.
- **Kiểm offline:** `./gradlew -q build` và `./gradlew -q test`; chạy game trong emulator với tài khoản test, bật trace
  (`-Dnro.farmtrace=true`) và công cụ bắt gói `tools/research/capture/` (trên worktree riêng, không commit log) để đếm gói theo
  loại và nhịp, đối chiếu với các luật E. Không cần chạy lâu, không nhằm đo hiệu quả.
- **Benchmark thật:** chỉ trên tài khoản test, chỉ khi người dùng cho phép, xen kẽ cùng khu theo cách của `farm-strategy.md`.
  Không có bước nào dò kiểm tra của server.

### P0: an toàn và lỗi (làm trước mọi thứ)

| Việc | Sửa (mục 3) | Công sức | Rủi ro | Kiểm |
|---|---|---|---|---|
| P0.1 Bỏ mọi luồng thứ hai gửi gói: xoá `AutoThread`, chuyển AutoChat, mở capsule kì bí, ghi tốc chạy vào hook trên luồng game; `act uppoint` trên luồng game, chờ `-42` | X12, X19, X22, X4 | M | vừa (đụng nhiều chỗ của mod cũ) | test quét source: không `new Thread` nào trong `J/mod` và hook gọi `Service.gI()`; test đơn vị nhịp capsule và chat; kiểm offline đếm gói |
| P0.2 Ngừng gọi class mod cũ đã có bản thay; `neutral()` chạy một lần khi khởi động | X10 | S | thấp | build, test; kiểm offline: không còn gói từ AvoidBoss, LockPlayer, AutoFlag… |
| P0.3 `akb` tạm: đứng ngoài khi Tàn sát hoặc săn sự kiện chạy; bỏ gói tự dựng và dịch chuyển 3 gói, dùng cổng nhịp của Tàn sát và một bước nhảy khi có TDLT; nhận diện `charID < 0` | X2, X20 (một phần) | M | vừa | test đơn vị cổng nhịp (đồng hồ giả: không gói nào sớm hơn E3); kiểm offline với boss sự kiện nếu có |
| P0.4 Auto nhặt tạm: chỉ gửi trong hộp 40 × 40, đồng hồ 1 s, tối đa 3 lần, không dịch chuyển về; Tàn sát và săn sự kiện lưu và trả lại `isAutoPick` | X1, X8 (một phần) | S | thấp | test đơn vị; kiểm offline đếm `-20`/phút |
| P0.5 `ZoneKeeper.escape` giữ 10 s, đi bộ ra xa khi chưa đủ | X11 | S | thấp | test đơn vị: hai `21` bất kỳ cách ≥ 10 s, kể cả escape |
| P0.6 Tốc chạy: 0 = tốc server, mặc định 0, ghi một lần khi đổi | X4 | S | thấp | test catalog; kiểm offline `cspeed` sau `ME_LOAD_POINT` |
| P0.7 `annguoi` chỉ ẩn lúc vẽ; `tdhs` chỉ ẩn hình | X5, X6 | S | thấp | kiểm offline: `view2` vẫn thấy người khi `annguoi` bật; bị TDHS thì không chọn được skill |
| P0.8 Bỏ `charMove` tự gửi ngoài bước nhảy: `nudgeCharMove`, `AutoMove` (thay `MovePoint`), nảy Kaioken, nhảy tường bằng dịch chuyển, `goThroughWaypoint`; HomeHeal và Travel đi bộ thay dịch chuyển (Travel, Xmap và Go back: người dùng quyết lại 2026-11-02, dịch chuyển theo `mapmove`, mục 2.3) | X13, X14, X15, X16 (một phần) | M | vừa (Travel và HomeHeal chậm hơn chút) | test quét source: `Service.charMove` chỉ còn ở bước nhảy; `GoBackTest`, `HomeHealTest`, `MapRouteTest`; kiểm offline một chuyến Travel và một lần về nhà |
| P0.9 `ak` không xoá mục tiêu; xoá code chết `TargetKeeper`, `TdltKeeper` Santa, `ShopVisit`, `BeanKeeper.eats()` | X3, X24, X21 (một phần) | S | thấp | build, test |
| P0.10 Lỗi nhỏ: `% 3600`; `atcmode` thế giới và mức dưới `atcdelay`; reset bộ đếm `petmode`, `tdlt`, timer `itemusems`; BeanKeeper không gửi `requestPean` khi auto gốc chạy; mô tả thẻ `farmhop` | X19, X20, X21, X22, X23, X17 (mô tả) | S | thấp | test đơn vị từng chỗ |

### P1: lõi chung và hợp nhất (giá trị cao)

| Việc | Sửa | Công sức | Rủi ro | Kiểm |
|---|---|---|---|---|
| P1.1 EventBus + Scheduler + Clock; chèn `post` vào `Controller` qua `apply_hooks.py` (**xong 2026-11-02**, mục 4.1) | nền cho mọi việc dưới | M | vừa (sửa code sinh ra) | `EventBusTest` (post từ luồng khác, drain trên luồng gọi); chạy `apply_hooks.py` hai lần vẫn an toàn (`ApplyHooksTest`) |
| P1.2 Body (thay TripLock và các kiểm tra đứng ngoài) (**xong 2026-11-02** phần tái cấu trúc, mục 4.2; X26 và X7 còn lại ở P1.3) | X7, X26 | M | vừa | `BodyTest`: ưu tiên, `onPreempt`, trả thân |
| P1.3 CombatCore; chuyển Tàn sát, săn sự kiện, `akb`, `ak`, `petcall`, `autoskill` sang (**code xong 2026-11-02**, mục 4.3; B1 chưa chạy) | X2, X3, X7 | L | cao (chạm lõi Tàn sát đã tối ưu) | `CombatCoreTest` (E1–E6 với đồng hồ giả và `Service` giả); benchmark B1, B6, B8, B10 |
| P1.4 PickCore; xoá `AutoPick`, bộ nhặt riêng của farm (**code xong 2026-11-03**, mục 4.4; B3 chưa chạy) | X1, X8 | M | vừa | `PickCoreTest` (hộp 40 px, 1 s chung, 3 lần, bỏ sau 5 s, đồ của mình trước, túi đầy, không nhặt khi chủ khác giữ thân); benchmark B3 |
| P1.5 MoveCore và ZoneCore (thay ZoneKeeper, `29` chỉ trước quyết định, quyền chọn khu) (**code xong 2026-11-03**, mục 4.5; MoveCore giữ nguyên luật, B5 chưa chạy) | X11, X17, X16 | M | vừa | `MoveCoreTest` (chỉ nhảy khi TDLT, < 200 px, chặn sau `46`), `ZoneCoreTest`; benchmark B5 |
| P1.6 ItemCore và nguồn thông tin đệ (**xong 2026-11-03**, mục 4.6) | X18, X22 | M | thấp | `BuffTimerTest` mở rộng; test đếm `-107` ≤ 1/5 phút |
| P1.7 Go back một cài đặt (`GoBackTask`), manager bỏ `walkBack`/`zoneBack`; xoá XMap, `GoBack.java` (**code xong 2026-11-03**, mục 2.1; `XMap.java` rỗng đã xoá; kiểm offline còn chờ) | X9 | M | vừa (đăng nhập lại là đường hay dùng) | `GoBackTest` mở rộng (ba tình huống); kiểm offline: thoát rồi đăng nhập lại, chết rồi về |
| P1.8 Manager: gộp thẻ, tách TDLT, enum `view1`, bỏ `bossnotice`, `gb` 3 → 1, kẹp `atcdelay`, `speed` 0; `ModCatalogTest` (**xong 2026-11-02**: 39 thẻ, chưa có 2 thẻ mới của P2; `kẹp atcdelay` và `speed` 0 đã xong ở P0.10, P0.6; hook tự nhận `farmhop`/`evhunt`, manager nhận thêm `bossscan` khi đăng nhập lại) | X20, X21, X27, X34, mục 2.16 | M | thấp | test round-trip nhóm cũ → nhóm mới, test tên nhóm và thẻ |
| P1.9 Xoá hẳn class mod cũ và `neutral()` (**xong 2026-11-03**, trừ phần còn được đọc, ghi dưới bảng) | X10 | S | thấp | build; grep không còn tham chiếu |
| P1.10 Nút dừng khẩn cấp (C24), phản ứng bị người chơi đánh (C21), về nhà hồi phục khi hết đậu (C1) (**code xong 2026-11-03**, mục 2.15; kiểm offline còn chờ) | mới | M | thấp | test đơn vị điều kiện kích hoạt; kiểm offline nút dừng |
| P1.11 `flagoff` theo gói tấn công; `xdh` và `bgcolor`; `view5` không reset (**code xong 2026-11-03**) | X25, X28, X29 | S | thấp | test đơn vị, kiểm offline |
| P1.12 Quyết định chuỗi bước nhảy và nhịp nhảy theo B2, B4; quyết định Tàn sát nhặt đi bộ theo B3 | X16, X30 | S (sau khi có số đo) | vừa | benchmark |

**P1.9, đã xoá (2026-11-03):** `AvoidBoss`, `BossZoneScanner` (cùng lượt hỏi danh sách khu 30 s/lần của nó trong
`ManagerHook.periodicRequests`, vốn không bao giờ bật), `LockPlayer`, `AutoFlag`, `ChatCommandItem`, `xmap/PathNode`;
phần gọi đánh khi đệ gọi, khoá vị trí và `isPetCalled` của `PetHelper` (`Char.addInfo` không đặt cờ này nữa); vòng TTNL
của `AutoSkillExecutor`; `AutoHealNamek` chỉ còn `healChar` (Trị thương của Skill được chọn); danh sách "id-icon" của
`AutoUseBuffItems`; `ModControl.neutral()`. Các biến `neutral()` ép về giá trị trung tính được xoá khỏi `TaiptMod`
(`tanSatRange` và tâm, không đọc RMS `RangeTanSat` nữa; `autoRevive`, `bossZoneOrder`, `attackBossMode`, `ttnlMode`,
`ttnlHpMpPercent`, `namekReviveMode`, `namekReviveHpMpPercent`), còn `bossHpLimit` mặc định là `Integer.MAX_VALUE` như
`neutral()` đặt (`akb` đánh boss trong danh sách ở mọi mức HP); `FarmPlanner` bỏ lọc bán kính. **Còn lại vì vẫn được đọc:**
`PetHelper.isAttackOnPetCall` (PetKeeper ghi, luôn tắt) và `openPetPanel` (Panel); `KeepTarget` (tiêu điểm boss của `akb`,
`Char`, `ModStrip`; xoá khi có khoá tiêu điểm thay thế); `TargetKeeper` (`ak`); các hàm skill của `AutoSkillExecutor`
(CombatCore, BossAttack, SkillKeeper, PetKeeper); nho của `AutoUseBuffItems` (BuffScheduler); cờ `AutoPick.isAutoPick` và
`TaiptMod.autoPickDistance` (ModStrip). `AutoHealNamek.healChar` là gói đánh duy nhất của mod cũ còn lại (`CombatCoreTest`
khoá danh sách); chuyển vào CombatCore cần thêm một đường gửi riêng (bộ đếm `sends` của CombatCore là mốc Tàn sát ghi đòn
của mình), nên để sau.

### P2: tính năng mới giá trị vừa

| Việc | Nguồn | Công sức | Rủi ro | Kiểm |
|---|---|---|---|---|
| P2.1 Đi săn boss được thông báo (`bosshunt`) (**code xong 2026-11-03**, mục 2.4; B9 chưa chạy) | C6, proposals 2.3 | M | vừa (đi xa, đổi khu nhiều) | test đơn vị phân tích thông báo `93`, chọn map; benchmark B9 |
| P2.2 Cất đồ vào rương khi đầy túi (`stashfull`) (**code xong 2026-11-03**, mục 2.5; lượt quan sát thật còn chờ) | C9 | M | thấp | `ItemGuardTest` mở rộng; một lượt quan sát thật |
| P2.3 `view7` đồng hồ hiệu ứng; HP/KI chính xác, % cấp, TN/giờ trong `view3`, `view5` (**code xong 2026-11-03**: `H/ui/EffectClock` trong `ModStrip`; kiểm offline còn chờ) | C18, proposals 1.1–1.3 | S | thấp | kiểm offline |
| P2.4 Né boss lạ cho mọi chủ đứng một chỗ (**code xong 2026-11-03**, mục 2.15; quan sát còn chờ) | C7 | S | thấp | test đơn vị điều kiện; quan sát thụ động |
| P2.5 Bỏ cảnh tàu vũ trụ (**không làm**, 2026-11-03: client đã bỏ phần bay, còn khoảng 0,4–1 s; mục 2.15) | C8 | S | vừa (phải giữ đúng gói gốc) | kiểm offline bắt gói khi đổi hành tinh, so trước và sau |
| P2.6 Chế độ riêng tư, bảng tổng hợp nhóm | C26, C30 | S, M | thấp | test UI của manager |
| P2.7 Lịch sử diệt boss (**code xong 2026-11-03**, mục 2.13) | C4 | S | thấp | test ghi nhận khi boss biến mất với HP 0 |
| P2.8 Nhớ trần khu qua lần đăng nhập cho `farmhop` (**code xong 2026-11-03**, thẻ `farmhop` mục 2.1; mỗi mục dùng 10 phút từ lúc đo) | `farm-strategy.md` mục 19.3 | S | thấp | test lưu và đọc; benchmark B5 |

### P3: sau, cần nghiên cứu thêm

- Tia chỉ đường tới boss trong `view2` (C5), bảng hiệu năng slot (C19), mở ô mã bảo vệ hành trang (C25), `act set N` (C11): S
  mỗi việc, rủi ro thấp, kiểm offline.
- Các ý tưởng chưa nhận ở mục 2.15 (C10, C13–C17, proposals 3.1, 3.5, 3.6): mỗi cái cần một tài liệu nghiên cứu riêng trước (luồng
  NPC, dữ liệu nhiệm vụ, quyết định tiêu tài nguyên của người dùng).

### 5.1 Kế hoạch benchmark

Mọi lượt: tài khoản test, có lời cho phép của người dùng, cùng khu, xen kẽ ít nhất 3 cặp đoạn 150 s (hoặc theo chỉ dẫn từng
dòng), ghi trace; so trong một lần đăng nhập khi có thể. Kết luận "không kém" nghĩa là chênh lệch nằm trong dao động giữa các
đoạn của cùng một nhóm.

| # | So sánh | Chỉ số chính | Chỉ số phụ | Điều kiện chốt |
|---|---|---|---|---|
| B1 | Tàn sát qua CombatCore với Tàn sát hiện tại | TN/phút | trúng/phút, đòn phí/phút, gói `54`/phút | không kém; đòn phí không tăng |
| B2 | Một bước nhảy (< 200 px, xa hơn thì đi bộ trước) với chuỗi bước 150 px | TN/phút | số `46`/giờ, gói `-7`/phút | chọn bản một bước nếu TN/phút không kém; nếu kém thì giữ chuỗi và ghi ở mục 6 (không cần nữa: có TDLT thì một bước, không giới hạn khoảng cách, người dùng xác nhận 2026-11-02) |
| B3 | Tàn sát nhặt đi bộ với dịch chuyển tới đồ | đồ của mình nhặt được/giờ | TN/phút | chọn đi bộ nếu cả hai không kém |
| B4 | Nhịp nhảy 400 ms với 800 ms | TN/phút | gói `-7`/phút | chọn 800 ms nếu không kém |
| B5 | `farmhop` không đọc danh sách khu ngầm (và có nhớ trần) với bản hiện tại | TN/phút | trần khu trung bình, số `29`/giờ, số `21`/giờ | không kém |
| B6 | Tàn sát có `autoskill` (qua lượt chèn) với tắt | TN/phút | gói `34`/phút | mất không quá mức nhiễu; `34`/phút thấp hơn bản hiện tại |
| B7 | Travel đi bộ tới cổng với dịch chuyển tới cổng, 5 tuyến cố định | giây mỗi chuyến | số lần kẹt | chấp nhận chậm hơn ≤ 30 % |
| B8 | `akb` qua CombatCore với bản hiện tại (chỉ khi boss tự xuất hiện) | đòn được nhận/phút trên boss | thời gian hạ | không kém |
| B9 | Treo có `bosshunt` với không | boss trong danh sách hạ được/giờ | chuyến không tới kịp | có lợi rõ thì bật được; luôn mặc định tắt |
| B10 | Săn sự kiện qua CombatCore với e6 | con/giờ | số `46`/giờ | không kém (chỉ khi sự kiện còn mở) |

## 6. Câu hỏi còn mở, chưa kiểm chứng

Chỉ lấp bằng quan sát thụ động khi chơi bình thường hoặc bằng quyết định của người dùng; không có câu nào được trả lời bằng cách
dò server.

1. **Bước nhảy khi có TDLT:** chưa tách được yếu tố khoảng cách với yếu tố "đích có đứng được không" (KB-S mục 9 điều 1). Thiết
   kế giữ mức chặt (< 200 px, mặt đất, E9). Ghi số `46` theo độ dài bước trong các lượt benchmark B2 để có thêm dữ liệu, không
   chạy lượt nào chỉ để thử ngưỡng.
2. **Dịch chuyển tới boss/Char khi có TDLT** (E9 ngoại lệ b): auto gốc chỉ nhảy tới quái; nhảy tới boss là mở rộng của mod, đã chạy
   ở Săn boss sự kiện (`event-halloween.md` mục 5, e6) nhưng chưa có bằng chứng cho boss thường. Thiết kế giữ vì cùng dạng một gói
   tới mặt đất dưới mục tiêu đánh; nếu người dùng muốn chặt hơn thì `akb`/`bosshunt` chỉ đi bộ (B8 so được hai cách).
3. **Chuỗi bước và nhịp 400 ms (E10):** nếu B2, B4 cho thấy bản trong khuôn kém rõ rệt, có giữ chuỗi bước không là quyết định của
   người dùng (ngoài cơ chế, MODS.md mục 2.9).
4. **Tàn sát dịch chuyển tới đồ rơi:** nếu B3 cho thấy đi bộ mất nhiều đồ (đồ hết hạn sở hữu trước khi tới), người dùng quyết
   có chấp nhận dịch chuyển tới đồ của mình như một lựa chọn ngoài cơ chế không.
5. **`-107` 1 lần/5 phút (E16):** là lệch có chủ đích để `petgoal` biết sức mạnh đệ. Chưa biết server chính thức có để ý nhịp
   `-107` không (KB-C mục 11 điều 8). Cách khác không cần `-107`: người chơi tự mở bảng đệ; hoặc bỏ `petgoal`. Cần người dùng
   chọn nếu muốn chặt hơn.
6. **Cooldown đổi khu chính thức và ý nghĩa `-1`:** 5 s (người dùng xác nhận 2026-11-02; trước đó giữ 10 s vì không có dữ liệu
   cho mức thấp hơn, KB-S mục 9 điều 2). Ý nghĩa `-1` vẫn chưa rõ.
7. **Nhịp nhặt chính thức, thời gian chủ đồ:** giữ 1 s và chỉ đồ của mình (KB-C mục 11 điều 3).
8. **`requestPean -114`** server chính thức làm gì; thiết kế chỉ gửi đúng điều kiện auto gốc.
9. **Treo không có gói nào:** chưa kiểm phiên tắt mọi polling có bị đóng không (KB-S mục 9 điều 7). P0 bỏ gần hết gói nền; nếu
   thấy mất kết nối do rảnh, `antiidle` (đi bộ gốc) là cách trong khuôn.
10. **Cảnh tàu vũ trụ (C8):** đã trả lời bằng đọc mã (2026-11-03, mục 2.15): cảnh kết thúc không gửi gói nào, chỉ trả luồng mạng và đặt `ischangingMap`; client 2.5.2 đã bỏ phần bay, nên P2.5 không làm.
11. **Ý tưởng chưa nhận:** C10 (mặc bộ khi biến khỉ), C13 (mở quà và mặc đồ cho tân thủ), C14 (hợp thể khi HP thấp, mâu thuẫn
    `petunfuse`), C15 (nhiệm vụ Bò Mộng), C16 (hoạt động theo giờ), C17 (tháp Whis), proposals 3.1 (trợ lý nhiệm vụ), 3.5 (lọc
    theo option), 3.6 (ghép đồ, tiêu tài nguyên). Cần người dùng xếp ưu tiên; mỗi cái cần nghiên cứu luồng NPC trên client 2.5.2.
12. **Ý tưởng trùng danh sách người dùng đã xoá** (C2, C3, C22, C23, C28, C29): chỉ xét lại nếu người dùng mở lại.
13. **Hồi sinh đồng đội bằng Namek** (MODS.md mục 5.2 F45): chỉ có bằng chứng [SRC-PRIV]; chưa đưa vào catalog.
14. **`tg` ngoài cơ chế:** người dùng đã chấp nhận ngày 2026-10-24; KB-S mục 3.3 cho thấy `-78` báo thời gian thực theo gói di
    chuyển, nên `tg` cao chủ yếu đổi nhịp vẽ và cast, không đổi nhịp `-7` của `Char` gốc theo quãng đường [SUY LUẬN]; chưa
    kiểm.
15. **Nhịp 50 ms của server** (`farm-strategy.md` mục 19.3 điều 1): việc ngoài mã client (đường truyền), không thuộc catalog.
