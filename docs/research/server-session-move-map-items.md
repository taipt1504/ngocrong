# Server xử lý gói client như thế nào: phiên, di chuyển, map/khu, vật phẩm, chat (cơ sở tri thức cho mod)

Ngày thu thập: 02/11/2026. Tài liệu này nối tiếp `docs/research/external.md` (§1.1, §2, §2.4), `docs/research/protocol.md`
(đặc tả gói phía client), `docs/research/capture.md` (bắt gói thật), `docs/control-manager/research/event-halloween.md`
(quan sát thật khi săn boss sự kiện) và `docs/control-manager/research/v252.md` (khác biệt 2.5.0 → 2.5.2). Phần nào
các tài liệu đó đã có, ở đây chỉ dẫn lại và bổ sung số dòng; không làm lại.

Mục đích của tài liệu là giữ mod **trong đúng khuôn mà client gốc gửi**. Tài liệu không đi tìm lỗ hổng của server. Câu
"private server không kiểm tra X" không bao giờ là lý do để gửi X: server chính thức có cơ chế chống bot không công bố
(xem `external.md` §2.2), và bằng chứng sống ở mục 3 cho thấy nó kiểm tra những thứ mà cả bốn bản rò rỉ đều không có.
Không có gói tự dựng nào được đề xuất ở đây.

Cách làm: chỉ đọc `*.java`/`*.sql`/`*.md` trong bốn bản clone, không biên dịch, không chạy, không kết nối server nào.
Không có tên tài khoản, mật khẩu, tên nhân vật hay mã build đăng nhập trong tài liệu này.

## 0. Nhãn bằng chứng và ký hiệu đường dẫn

Thứ tự tin cậy, cao xuống thấp:

| Nhãn | Nghĩa |
|---|---|
| **[LIVE]** | quan sát trên server chính thức (Vũ trụ 4, Vũ trụ 15) trong `capture.md` hoặc `event-halloween.md` |
| **[CHÍNH THỨC]** | trang chủ hoặc diễn đàn chính thức ngocrongonline.com (dẫn lại từ `external.md`) |
| **[CLIENT]** | đọc từ client 2.5.2 trong repo, có `file:line` |
| **[SRC-PRIV]** | đọc từ mã nguồn private server rò rỉ/fork; có thể khác server TeaMobi |
| **[CỘNG ĐỒNG]** | hướng dẫn, diễn đàn, trang quảng cáo mod (dẫn lại từ `external.md`) |
| **[SUY LUẬN]** | suy luận của tôi từ các nguồn trên |

Ký hiệu đường dẫn (mọi `file:line` bên dưới tính từ các gốc này):

| Ký hiệu | Gốc | Dòng code |
|---|---|---|
| `CL/` | `src/dragonboy252/java/nro/` (repo nro-mod, client 2.5.2) | client |
| `KK/` | `github.com/leekyoung9x/NroKimKan@5b874cf/src/main/java/nro/` | `nro.*` |
| `ND/` | `github.com/NDLong1601/nro-server@0fc368b/src/nro/models/` | `nro.models` (hiện đại hoá) |
| `NZ/` | `github.com/quynhtien1977/nro-z@cf8a00f/src/com/girlkun/` | `com.girlkun` |
| `KH/` | `github.com/khaihihi28/NROserver_remake@a3f2a9c/src/com/girlkun/` | `com.girlkun` |

Hai bản `com.girlkun` (NZ, KH) giống nhau ở gần hết các handler được xét. Khi viết "girlkun", nghĩa là cả hai giống
nhau ở chỗ đó, đã đọc cả hai; chỗ nào khác thì ghi riêng.

---

## 1. Dòng code nào gần client 2.5.2 nhất

### 1.1 Phương pháp

1. **Hằng số `Cmd`.** Chỉ KK có tệp `consts/Cmd.java`. Tôi trích mọi cặp `TÊN = giá trị` của nó và của `CL/net/Cmd.java`
   rồi so theo tên. Ba bản còn lại không có tệp Cmd, chỉ viết số thẳng trong `case`, nên với chúng tôi so **tập id có
   `case`** với tập id mà client gửi (trích từ mọi `new Message(...)` trong `CL/net/Service.java`).
2. **Thứ tự đọc.** Với 22 gói client→server mẫu, tôi viết ra chuỗi `write*` của client 2.5.2 rồi so với chuỗi `read*`
   của handler ở từng bản. Mỗi ô được chấm một trong ba mức:
   - **khớp**: đọc đúng toàn bộ trường mà client ghi, đúng kiểu, đúng thứ tự;
   - **chịu được**: đọc đúng một tiền tố và bỏ qua phần đuôi, hoặc đọc trường tuỳ chọn qua `available()`/bắt ngoại lệ;
     gói vẫn được xử lý đúng nghĩa;
   - **lệch**: đọc sai kiểu, sai thứ tự, hoặc bỏ mất một nhánh làm đổi nghĩa gói.
3. Đối chiếu thêm vài gói server→client với cách client 2.5.2 đọc, và đối chiếu hành vi với các quan sát [LIVE].

### 1.2 Hằng số và tập cmd

- **KK so với client** [SRC-PRIV + CLIENT]: 282 tên trùng nhau, **0 tên lệch giá trị**. Server có thêm 7 tên mà client
  không đặt (`ACHIEVEMENT`, `BOX_COIN_IN`, `CHAR_EFFECT`, `ITEM_BAG_REFRESH`, `MOVE_FAST_NPC`, `OPEN_UI_BOX`,
  `RADA_CARD`). Bảng tên cmd của cả hệ NRO dùng chung một nguồn, nên phép so này không phân biệt được các dòng code.
- **Cmd client gửi mà không có `case` ở server** [SRC-PRIV + CLIENT]:

| Bản | Số id có `case` | Cmd client 2.5.2 gửi nhưng server không xử lý |
|---|---|---|
| KK | 77 | -121, -120, -114, -110, -105, -104, -96, -85, -78, -4, 13, 17, 27, 37, 50, 53, 67, 69, 76, 77, 88, 125 |
| NZ | 76 | như KK, trừ -105 (có), cộng -38 |
| KH | 74 | như NZ, cộng -118, -76 |
| ND | 87 | -121, -120, -110, -96, -85, -4, 17, 37, 50, 53, 67, 69, 76, 77, 88, 125 |

Cả bốn bản đều không xử lý `-85` (captcha), `-120`/`-121` (ping kiểm tra), `-110` (dữ liệu RMS server đọc). Chỉ ND có
`case -78` (CHECK_MOVE), và nó **đọc `int` rồi bỏ đi** (`ND/server/dispatch/WorldCombatCommandHandler.java:71`). Đây chính
là các gói "kiểm tra" mà server chính thức có thể dùng (xem `external.md` §2.2 mục 8). Bản rò rỉ không cho biết server
chính thức làm gì với chúng.

### 1.3 Thứ tự đọc của 22 gói mẫu

Chuỗi client lấy từ `CL/net/Service.java`. "✓" khớp, "≈" chịu được, "✗" lệch.

| cmd | Client 2.5.2 ghi (Service.java) | KK | NZ | KH | ND |
|---|---|---|---|---|---|
| `-29/0` LOGIN | UTF mã build, UTF user, UTF pass, UTF "2.5.2", byte type, byte lang (`:53–69`) | ✗ đọc 2 UTF (`Controller.java:532`) | ✗ 2 UTF (`server/Controller.java:609`) | ✗ 3 UTF (`server/Controller.java:559–563`) | ✗ 2 UTF (`dispatch/AuthAssetCommandHandler.java:129`) |
| `-29/2` CLIENT_INFO | byte, byte, bool, int, int, bool, bool, UTF "platform\|2.5.2" (`:621–650`) | ✓ (`server/io/Session.java:189–201`) | ✓ (`services/Service.java:2570–2581`) | ✓ (`services/Service.java:1802`) | ✓ (`services/Service.java:1941–1954`) |
| `-7` PLAYER_MOVE | byte, short x, [short y nếu y đổi] (`:777–812`) | ≈ `available()>=2` (`Controller.java:258–273`) | ≈ bắt ngoại lệ (`server/Controller.java:326–338`) | ≈ như NZ (`server/Controller.java:300–311`) | ≈ try/catch (`WorldCombatCommandHandler.java:117–146`) |
| `-23` MAP_CHANGE | rỗng (`:523–527`) | ✓ `:329–335` | ✓ `:416–422` | ✓ `:370–376` | ✓ `WorldCombat…:39–42` |
| `21` ZONE_CHANGE | byte zone (`:1157–1166`) | ✓ `:82–91` | ✓ `:275–280` | ✓ `:261–266` | ✓ `WorldCombat…:31–32` |
| `29` OPEN_UI_ZONE | rỗng (`:1772–1784`) | ✓ `:73–81` | ✓ `:270–274` | ✓ `:256–260` | ✓ `WorldCombat…:30` |
| `-20` ITEMMAP_MYPICK | short itemMapId (`:735–756`) | ✓ `:487–492` | ✓ `:567–572` | ✓ `:517–522` | ✓ `WorldCombat…:51–56` |
| `-43` USE_ITEM | byte type, byte where, byte index, [short template nếu index = −1] (`:906–926`) | ≈ 3 byte, không đọc template (`services/func/UseItem.java:110–112`) | ≈ (`services/func/UseItem.java:142–144`) | ≈ (`services/func/UseItem.java:125–127`) | ✓ đọc cả template (`services_func/UseItem.java:192–194`, `:263`) |
| `-40` GET_ITEM | byte type, byte index (`:1327–1340`) | ✓ (`UseItem.java:69–70`) | ✓ (`UseItem.java:79–80`) | ✓ (`UseItem.java:64–65`) | ✓ (`UseItem.java:133–134`) |
| `6` ITEM_BUY | byte type, short id; **không** ghi số lượng (`:397–410`) | ≈ short số lượng tuỳ chọn (`Controller.java:186–197`) | ✗ đọc thô 4 byte, số lượng thành 0 (`server/Controller.java:232–256`) | ≈ như KK (`:231–243`) | ✓ (`dispatch/InventoryShopCommandHandler.java:62–69`) |
| `7` ITEM_SALE | byte action, byte type, short id (`:236–250`) | ✓ `:199–211` | ✓ `:258–269` | ✓ `:244–255` | ✓ `InventoryShop…:71–83` |
| `54` đánh quái | n × (byte mobId \| byte −1 + int), byte dir (`:1056–1113`) | ✗ chỉ 1 byte, không có nhánh quái của người (−1 + int) (`:469–473`) | ✗ (`:549–553`) | ✗ (`:499–503`) | ✓ có nhánh −1 + int (`WorldCombat…:167–175`) |
| `-60` đánh người | m × int charId, byte dir (`:1056–1113`) | ≈ đọc 1 int (`:474–479`) | ≈ `:554–559` | ≈ `:504–509` | ≈ `WorldCombat…:49–50` |
| `-45` SKILL_NOT_FOCUS | byte status; status 20: byte id, short cx, short cy, byte dir, short x, short y (`:38–51`, `:1198–1216`) | ✓ (`services/Service.java:1255–1265`) | ✓ (`services/SkillService.java:151–157`) | ✗ chỉ đọc byte status, bỏ toàn bộ trường của sub 20 (`server/Controller.java:377–381`) | ✓ (`services/SkillService.java:122–129`) |
| `-107` PET_INFO | rỗng (`:685–697`) | ✓ `:176–180` | ✓ `:222–226` | ✓ `:220–225` | ✓ `InventoryShop…:22–25` |
| `-108` PET_STATUS | byte (`:986`) | ✓ `:181–185` | ✓ `:227–231` | ✓ `:226–230` | ✓ `InventoryShop…:26–30` |
| `-113` phím tắt skill | 10 byte (`:1730–1747`) | ✓ đọc theo `available()` (`:229–239`) | ✗ chỉ 5 byte (`:291–298`) | ✗ chỉ 5 byte (`:277–284`) | ✓ 10 byte (`InventoryShop…:85–94`) |
| `11` mob template | **short** id (`:176–188`) | ✗ đọc byte (`:431–434`) | ✗ `:520–523` | ✗ `:471–474` | ✗ đọc byte (`AuthAsset…:77–78`) |
| `18` tới người chơi | int id (`:1368–1380`) | ✓ (`services/FriendAndEnemyService.java:288`) | ✓ (`services/FriendAndEnemyService.java:275`) | ✓ (`services/FriendAndEnemyService.java:265`) | ✓ (`services/FriendAndEnemyService.java:298`) |
| `-72` chat riêng | int id, UTF (`:1537–1550`) | ✓ (`FriendAndEnemyService.java:255–256`) | ✓ (`:241–242`) | ✓ (`:230–238`) | ✓ (`:262–263`) |
| `-80` bạn bè | byte action, [int id] (`:504–522`) | ✓ (`:46–55`) | ✓ (`:37–46`) | ✓ (`:35+`) | ✓ (`:42–59`) |
| `-100` ký gửi, action 0 | byte, short, byte, int, **int** số lượng (`:578–620`) | ✓ int khi version cao (`models/kygui/ConsignmentShop.java:57–67`) | ✓ version ≥ 214 (`server/Controller.java:83`) | ✓ version ≥ 222 (`server/Controller.java:78`) | ✓ version ≥ 220 (`dispatch/EconomyCommandHandler.java:44`) |

Tổng (22 gói):

| Bản | Khớp | Chịu được | Lệch | Lệch ở |
|---|---|---|---|---|
| KK | 15 | 4 | 3 | `-29/0`, `11`, `54` (chỉ nhánh quái của người) |
| NZ | 14 | 3 | 5 | `-29/0`, `11`, `6`, `54`, `-113` |
| KH | 13 | 4 | 5 | `-29/0`, `11`, `54`, `-113`, `-45` sub 20 |
| ND | 18 | 2 | 2 | `-29/0`, `11` (cả hai lệch chung cho mọi bản) |

(Ghi chú cách đếm: 6 gói `29`, `21`, `-20`, `-40`, `7`, `-107` khớp ở cả bốn bản nên không phân biệt được gì; bỏ chúng
đi thì thứ hạng không đổi. Hàng `54` của KK ghi "✗" trong bảng nhưng gói của người chơi thường (không có quái của người)
vẫn được xử lý đúng; chỉ nhánh "đánh quái của người khác" bị đọc sai.)

Những điểm phân biệt có ý nghĩa nhất:

- **Không bản nào biết 2.5.2.** Client 2.5.2 ghi mã build (UTF) **trước** username trong `-29/0` (`CL/net/Service.java:58`,
  `CL/util/LoginCode.java`; `v252.md` §4). Cả bốn bản đọc UTF đầu làm username, nên với client 2.5.2 đúng nghĩa thì cả bốn
  đều đăng nhập sai. KH đọc thêm UTF thứ ba làm "version" và in ra (`KH/server/Controller.java:563`), khớp bố cục của
  2.5.0. Mọi bản rò rỉ đều cũ hơn 2.5.2.
- **`11` (xin mob template)**: client ghi `short`, cả bốn bản đọc `byte`. Với id < 256, byte đầu của short là 0, nên
  server rò rỉ luôn trả template 0. Lệch chung cho cả bốn, cho thấy client đã đổi kiểu trường sau thời điểm các bản này.
- KH đọc `-45` chỉ lấy byte status rồi gọi `useSkill` không có dữ liệu (`KH/server/Controller.java:377–381`), nên mất toàn bộ
  skill có điểm đích (sub 20). NZ, KK, ND đọc đủ.
- **Chỉ ND** đọc nhánh "quái của người" trong `54`, đọc template của `-43` khi index = −1, đọc đúng 10 byte của `-113`,
  có `case -78`, và có nhánh "khu đang thi đấu" trong gói `29` server gửi đi (`ND/map/service/ChangeMapService.java:134–150`),
  khớp với cách client đọc `29` (`CL/screen/GameScr.java:1552–1570`: byte cờ, nếu 1 thì 2 × (UTF, int)). KK và girlkun luôn
  ghi `0` ở chỗ này (`KK/services/Service.java:1421–1446`).

### 1.4 Kết luận

- **Gần nhất về định dạng gói: ND (`NDLong1601/nro-server`, dòng `nro.models`)**: 18/22 khớp, chỉ lệch ở hai chỗ chung cho
  mọi bản. **Nhì: KK (`leekyoung9x/NroKimKan`, dòng `nro.*`)**. Hai bản `com.girlkun` xa nhất (đọc 5/10 byte ở `-113`;
  NZ còn đọc sai `6`, KH bỏ trường của `-45` sub 20).
- **Gần nhất về luật chơi thì không chắc là ND.** ND được "hiện đại hoá" mạnh: dispatcher theo miền, `SessionCloseCause`,
  rate limiter cho chat/xã hội, ledger tiền, hệ clan v2, câu cá… Nhiều con số của nó (đổi khu 5 s, đồ thành vô chủ sau 45 s)
  là tuỳ biến riêng. Vì vậy ở các mục sau, luật của ND được gắn nhãn **[SRC-PRIV, ND]** và không được coi là luật chung; khi
  ba bản kia cùng một giá trị (ví dụ đổi khu 10 s), giá trị chung đó đáng tin hơn.
- Bằng chứng mạnh nhất rằng **cả bốn bản đều thiếu kiểm tra của server chính thức**: server chính thức kéo người chơi về
  (`RESET_POINT 46` → `statusMe 16`) khi bước nhảy dài [LIVE], còn không bản rò rỉ nào gửi `46` cho bước nhảy dài (mục 3.2).

---

## 2. Phiên, đăng nhập, bắt tay

### 2.1 Trình tự phía client [CLIENT + LIVE]

Trình tự thật đã ghi ở `capture.md` (bảng "Trình tự đăng nhập quan sát được"): `-27` rỗng không mã hoá → server trả khoá
XOR, `IP2/PORT2`, `isConnect2` → `-29/2` CLIENT_INFO → server trả danh sách server → `-111`/`-74` → `-29/0` LOGIN → dữ liệu
lớn (`-77`, `-93`, `-28/4`) → client xin bảng thiếu (`-28/6/7/8`) → `-28/13`, `-38` → trạng thái nhân vật → `-24` map →
client xin template → `-39` FINISH_LOADMAP. Gói `-29/0` gửi hai lần trong phiên đó vẫn được chấp nhận [LIVE].

Client 2.5.2 **giữ gói LOGIN cho tới khi đã gửi CLIENT_INFO** trong cùng thế hệ kết nối (`v252.md` §4) [CLIENT].

### 2.2 Từng cmd

#### `-27` `GET_SESSION_ID` (xin khoá phiên)

- **Client**: gửi rỗng, không mã hoá, từ `NetworkInit.run` (`protocol.md` bảng tổng hợp) [CLIENT].
- **Server** [SRC-PRIV]: KK `Controller.java:480–482` → `sendSessionKey`, ghi `byte n, KEYS[0], KEYS[i]^KEYS[i-1], UTF host,
  int port, bool` (`KK/server/io/MessageSender.java:113–120`). Girlkun `server/Controller.java:560–563` (gửi thêm phiên bản
  tài nguyên). ND `AuthAsset…:79`. Trước khi có khoá, KK bỏ mọi gói khác: vòng đọc dừng nếu `!connected && cmd != -27`
  (`KK/server/io/MessageCollector.java:35–37`).
- **Vi phạm**: gói khác `-27` trước khi bắt tay làm KK đóng phiên (vòng đọc thoát rồi `kickSession`,
  `MessageCollector.java:44`).
- **Hàm ý cho mod**: không đụng. Bắt tay là việc của `Session_ME`/`NetworkInit` gốc.

#### `-29/2` `CLIENT_INFO` (thông tin thiết bị)

- **Client**: `Service.setClientType` (`CL/net/Service.java:621–650`): byte `clientType`, byte `zoomLevel`, bool `false`,
  int `w`, int `h`, bool `isQwerty`, bool `isTouch`, UTF `microedition.platform + "|2.5.2"`. Khối `res\info` phía sau bị
  decompiler làm hỏng và chỉ chạy nếu tài nguyên đó tồn tại (`:637–642`). [LIVE] Phiên bắt gói gửi
  `MicroEmulator|2.5.0`, 989×524 (`capture.md` phát hiện 2).
- **Server** [SRC-PRIV]: cả bốn đọc đúng thứ tự trên; tách chuỗi theo `|`, bỏ dấu chấm thành số nguyên (`2.5.2` → `252`)
  (KK `Session.java:199–201`; NZ `services/Service.java:2579–2581`; ND `services/Service.java:1950–1954`). KK chỉ nhận
  **lần đầu** (`isSetClientType`, `Session.java:191`). ND kiểm tra zoom 1–4, sai thì ép về 1 và ghi log
  (`Service.java:1956–1960`). Sau đó server gửi danh sách IP (`sendLinkIP`).
- **Kiểm tra phiên bản** [SRC-PRIV]: KK có nhánh từ chối `version < 225` với "Hãy tải phiên bản từ Trang Chủ"
  (`KK/jdbc/daos/GodGK.java:79–80`), nhưng hàm `GodGK.login` chứa nó **không có lời gọi nào** trong KK (đăng nhập đi qua
  máy chủ đăng nhập riêng, `Session.java:278`); có thể là nhánh cũ không chạy. Các nhánh khác chỉ dùng version để đổi định dạng gói (`>= 214`, `>= 220`, `>= 222`).
- **Vi phạm**: KK: không có CLIENT_INFO thì LOGIN bị **bỏ qua im lặng** (`Session.java:254`).
- **Hàm ý cho mod**: chuỗi platform và kích thước màn hình là dấu hiệu nhận diện rõ nhất mà server chính thức có thể đọc
  (`external.md` §2.2 mục 7). Mod không sửa gói này cho "giống" một client khác (đó là gói tự chế), nhưng nên biết rằng
  `MicroEmulator` lộ ra ở đây. Luôn để client gốc gửi CLIENT_INFO trước LOGIN, đúng như 2.5.2 làm.

#### `-29/0` `LOGIN`

- **Client**: `Service.login` (`CL/net/Service.java:53–69`): UTF mã build (đọc từ `/login_codes_generated.txt`,
  `CL/util/LoginCode.java`), UTF user, UTF pass, UTF `"2.5.2"`, byte `type` (0 mật khẩu, 1 tài khoản ảo), byte
  `mResources.language`. Người gọi gốc: `CL/screen/LoginScr.java:360`, `:418`; `CL/screen/ServerListScreen.java:597`,
  `:813`; tự đăng nhập lại ở `CL/net/Controller2.java:589`, `:603`.
- **Server** [SRC-PRIV]: đọc 2 UTF (xem 1.3). Các bước sau đó:
  - KK: chuyển sang **máy chủ đăng nhập riêng** (`KK/login/*`) (`Session.java:278`). Chặn khi bảo trì, khi chưa có
    CLIENT_INFO, khi đang đăng nhập dở, khi `AntiLogin` khoá IP, khi đầy `MAX_PLAYER` (`Session.java:245–271`).
  - Girlkun: `MySession.login` (`NZ/server/io/MySession.java:148–175`) cùng các chặn như KK, rồi `GodGK.login`.
  - ND: `MySession.login` (`ND/network/MySession.java:237–260`), rồi `MrFinn.login`.
- **`AntiLogin`** (cả bốn): sai mật khẩu 5 lần thì khoá **theo IP** 15 phút, báo "Bạn đã đăng nhập tài khoản sai quá
  nhiều lần…" (`KK/server/model/AntiLogin.java:16–17`, `:49`; NZ `server/model/AntiLogin.java:39`; ND `src/models/AntiLogin.java:32`).
- **Hạn chót đăng nhập**: phiên chưa đăng nhập xong bị đóng sau `timeWait` nhịp. KK: 50 nhịp × 0,8 s ≈ 40 s
  (`KK/server/io/Session.java:42`, `KK/server/Client.java:215–234`). ND: 100 nhịp, lý do `LOGIN_TIMEOUT`
  (`ND/network/MySession.java:39`, `ND/server/Client.java:327–333`).
- **Đăng nhập trùng** [SRC-PRIV]:
  - KK: nếu tài khoản đang có phiên khác, **đá cả hai** và báo "Máy chủ tắt hoặc mất sóng" (`KK/login/LoginController.java:134–139`).
    Nhánh DB trực tiếp `KK/jdbc/daos/GodGK.java:61–77` (đá phiên cũ; báo "Tài khoản đang đăng nhập máy chủ khác!" khi
    `last_time_login > last_time_logout`) nằm trong `GodGK.login`, hàm không có lời gọi nào, nên có thể không chạy.
  - Girlkun: đá phiên cũ, báo "Ai đó đang đăng nhập tài khoản?" (`NZ/jdbc/daos/GodGK.java:117–122`).
  - ND: đá phiên cũ với lý do `DUPLICATE_LOGIN` (`ND/database/MrFinn.java:110–114`, `:128–131`).
- **Chờ giữa hai lần đăng nhập** [SRC-PRIV]: girlkun có `SECOND_WAIT_LOGIN`: đăng nhập lại quá sớm sau khi thoát thì báo
  "Vui lòng chờ Ns" (`NZ/jdbc/daos/GodGK.java:110–127`). Giá trị: NZ 0 (`NZ/server/Manager.java:73`), KH 5 s
  (`KH/server/Manager.java:68`). ND có `loginWaitSeconds` cấu hình được (`ND/database/MrFinn.java:103–118`).
- **Tài khoản bị khoá**: girlkun "Tài khoản đã bị khóa!"; KK "…do vi phạm điều khoản!"; ND "…Liên hệ Admin…". Người đang
  chơi bị ban thì bị đá sau 5 s (`KK/models/player/Player.java:376–377`; ND `models/player/Player.java:516–517` với
  `SECURITY_VIOLATION`). Ban luôn là thao tác admin (`external.md` §2.1).
- **[LIVE]** Lượt 5 săn Zombie mất kết nối 7 lần và đều tự đăng nhập lại được (`event-halloween.md` §5.2). Không thấy
  thông báo chờ hay khoá.
- **Hàm ý cho mod**: tự đăng nhập lại (auto login) phải đi đúng đường của client gốc: `setClientType` rồi `login` trong
  cùng kết nối, như `Controller2` làm (`CL/net/Controller2.java:601–603`). Giữa các lần thử nên có khoảng chờ tăng dần
  (≥ 5 s là mức an toàn theo KH; server chính thức chưa đo). Không thử lại dồn dập khi bị báo sai mật khẩu: 5 lần là
  khoá IP 15 phút ở mọi bản rò rỉ, và IP dùng chung cho nhiều tài khoản.

#### `-29/1` `REGISTER` (đăng ký)

- **Client**: `Service.requestRegister` (`CL/net/Service.java:1621–1638`): sub 1, UTF user, UTF pass, [UTF tài khoản ảo,
  UTF `"a"`] (`:1626–1630`). Người gọi gốc: `CL/screen/LoginScr.java:552`.
- **Server** [SRC-PRIV]: `messageNotLogin` của cả bốn chỉ có sub 0 và 2 (KK `server/Controller.java:526–543`; NZ
  `server/Controller.java:602–624`; KH `:553–575`; ND `AuthAsset…:123–131`). Sub 1 rơi vào `default` và bị **bỏ im lặng**.
  Đăng ký ở bản rò rỉ đi qua cmd `42` → `regisAccount` (KK `server/Controller.java:460–462`; NZ `:162–164`), trong khi client
  2.5.2 dùng `42` cho `charInfo` (9 UTF thông tin chủ tài khoản, `protocol.md` bảng tổng hợp).
- **Hàm ý cho mod**: không liên quan tới mod; chỉ ghi để biết gói đăng ký gốc không được bản rò rỉ xử lý.

#### `-102` `LOGINFAIL` (server→client) và tự đăng nhập lại

- **Client**: sub `1` thì client tự đăng nhập lại bằng tài khoản/mật khẩu trong RMS, không hỏi
  (`CL/net/Controller2.java:585–591`) [CLIENT]. Không bản rò rỉ nào gửi `-102` sub 1 trong các luồng đã đọc.
- **Hàm ý cho mod**: đây là đường tự đăng nhập lại do server yêu cầu; mod không cần thêm cơ chế riêng cho trường hợp này.

#### `-101` `LOGIN2` (tài khoản ảo)

- **Client**: UTF user, byte 1 (`CL/net/Service.java:669–683`). Server trả UTF tên ảo, client lưu RMS rồi gọi
  `setClientType` + `login(…, type 1)` (`CL/net/Controller2.java:593–604`).
- **Server**: cả bốn có `case -101` → `login2` (KK `Controller.java:240–242`; ND `AuthAsset…:84`).
- **Hàm ý cho mod**: không dùng cho tài khoản thật.

#### Giới hạn theo IP và số người [SRC-PRIV]

- KK: `MAX_PER_IP = 3` kết nối, vượt thì **đóng socket ngay khi accept** (`KK/server/ServerManager.java:120–160`,
  `KK/server/Manager.java:70`). NZ 2 (`NZ/server/Manager.java:74`), KH 5 (`KH/server/Manager.java:69`). ND: `IpLease`, vượt thì
  `IP_REJECTED` (`ND/server/ServerManager.java:207–212`).
- [CHÍNH THỨC] server thật có giới hạn số tài khoản trên một IP (`external.md` §2.2 mục 3), con số chưa biết.
- **Hàm ý cho mod**: Control Manager không mở nhiều phiên hơn giới hạn IP; khi bị từ chối kết nối thì không thử lại liên tục.

#### Giữ phiên, heartbeat, treo máy

- [SRC-PRIV] KK có hằng `TIME_WAIT_READ_MESSAGE = 180 000` ms nhưng lệnh đá phiên im lặng đã bị comment
  (`KK/server/io/Session.java:33`, `:88–91`). Không bản nào đá phiên vì đứng yên.
- [LIVE] Không có heartbeat riêng; phiên 226 s không cần gói nào ngoài polling của mod (`capture.md` phát hiện 4). Chiều
  ngược lại (tắt polling thì có bị đóng không) **chưa kiểm**.
- ND đóng phiên nếu hàng đợi gửi tràn (`SLOW_CONSUMER`, `ND/network/Sender.java:185–197`): client đọc chậm thì bị ngắt.

---

## 3. Di chuyển

### 3.1 `-7` `PLAYER_MOVE`

- **Client**: `Service.charMove` (`CL/net/Service.java:777–812`):
  - chỉ gửi khi toạ độ đổi so với lần gửi trước, không đang đổi map, không đang dịch chuyển bằng skill, `cy > 0`;
  - byte `1` nếu ô dưới chân là ô trống (đang bay), `0` nếu đứng; short `cx`; short `cy` **chỉ khi y đổi** (gói 3 hoặc 5 byte,
    [LIVE] `capture.md` bảng đối chiếu);
  - mỗi lần gửi tăng `GameScr.tickMove`.
- **Nhịp của client gốc** [CLIENT]:
  - khi đang chạy, client gửi khi **tổng |dx| + |dy| so với lần gửi trước ≥ 70 px** và không đang rơi xuống
    (`CL/model/Char.java:4167–4172`); tới đích (|dx|, |dy| ≤ 16) thì gửi một gói chốt (`Char.java:4179–4193`);
  - còn gửi ở các điểm sự kiện: chạm đất, đổi hướng, trước khi qua waypoint (`Char.java:1703–1704`,
    `CL/map/Waypoint.java:30–46`), sau khi vào map nếu đang ở đáy (`CL/net/Controller.java:760–767`);
  - tốc chạy gốc `cspeed = 4` (`Char.java:155`), server đặt lại qua `ME_LOAD_POINT` (`CL/net/Controller.java:4100`);
  - [LIVE] trong phiên bắt gói, 7 gói `-7` khi đi bộ, chu kỳ trung vị 295 ms (`capture.md` phụ lục).
  - **Auto gốc khi có TDLT** (`canAutoPlay`, server bật qua `-116`): đặt `cx, cy` bằng toạ độ quái rồi gửi **một**
    `charMove`, tức một bước nhảy thẳng tới quái (`v252.md` §3 mục 2; bản PC 2.5.2 tương tự, `v252.md` §6 mục 5).
- **Server** [SRC-PRIV]:
  - KK: bỏ qua nếu đang bị hiệu ứng khống chế (`!player.effectSkill.isHaveEffectSkill()`, `Controller.java:259`); gán thẳng
    `location.x/y` (`KK/models/map/Zone.java:952–961`). Chỉ ở map Ngọc rồng sao đen 85–91: ra ngoài biên hoặc rơi đáy thì
    **chuyển về nhà** (`Zone.java:963–981`).
  - Girlkun: không kiểm hiệu ứng; gán thẳng (`NZ/services/PlayerService.java:200–244`), cùng quy tắc map 85–91.
  - ND: chết thì gửi lại trạng thái chết; có hiệu ứng thì bỏ; **chỉ ở Ngọc rồng sao đen, bước > 500 px bị bỏ im lặng**
    (`WorldCombatCommandHandler.java:117–146`); ở 85–91 ra ngoài biên thì kéo về và trừ 10 % HP (`ND/models/player/Player.java:1446–1466`).
  - Không bản nào kiểm tốc độ, khoảng cách bước (trừ ND ở sao đen), hay va chạm địa hình.
- **Server chính thức** [LIVE] (`event-halloween.md` §5 "Dịch chuyển trên địa hình gồ ghề"):
  - khi dịch chuyển tới boss sự kiện, **không bước nào trong 44 bước ≥ 300 px đứng lại được**; bước < 200 px thì đứng được;
  - server kéo về bằng `RESET_POINT (46)`: client gọi `Char.setResetPoint` → `statusMe = 16`, trượt về chỗ cũ
    (`CL/net/Controller.java:4943–4945`, `CL/model/Char.java:5971–5983`);
  - có lúc kẹt 20 s trong vòng "nhảy → bị kéo về → nhảy lại".
  - **Cảnh báo về ngưỡng**: quan sát này có yếu tố gây nhiễu là địa hình. Bước 150 px nào cũng được đặt lên mặt đất, còn các
    bước ≥ 300 px có thể rơi vào chỗ không đứng được. Không được ghi "server giới hạn 300 px": đúng hơn là "trong phiên đó,
    bước ≥ 300 px không bao giờ giữ được, bước < 200 px đặt trên mặt đất thì giữ được". Auto gốc nhảy thẳng tới quái
    (thường ở trên mặt đất) bằng một gói, nên server chính thức có thể chấp nhận bước dài nếu đích hợp lệ [SUY LUẬN].
- **Hậu quả khi vi phạm**:
  - rò rỉ: không có (trừ map sao đen: về nhà, hoặc bỏ im lặng với ND);
  - chính thức: **kéo về** (`46`), không thấy thông báo, không thấy bị ngắt [LIVE]. Có thể có ghi log phía server (không biết).
- **Hàm ý cho mod**:
  - khuôn của client gốc chỉ có hai kiểu: **đi bộ** (gửi mỗi khi đi được ≥ 70 px, do `Char` gốc tự gửi) và **một bước
    nhảy thẳng tới quái** khi auto gốc chạy với TDLT (`canAutoPlay`). Mod đi bộ thì để `Char` gốc gửi, không gửi `charMove`
    theo nhịp riêng; mod dịch chuyển thì chỉ trong tình huống có TDLT, và mỗi lần là **một** gói tới chỗ đứng được (mặt đất
    dưới mục tiêu);
  - **chuỗi bước 150 px mà mod đang dùng** (`FarmEngine.HOP_PX`, `event-halloween.md` §5) **nằm ngoài khuôn gốc**: client
    gốc không bao giờ nối nhiều bước nhảy liên tiếp. Nó đã giữ được trong một lượt thử [LIVE], nhưng có cùng dạng với "3 gói
    liền" của bản mod cũ (`protocol.md` nghi vấn 10) và mỗi bước làm tăng `tickMove`, nên làm giảm số giây trong báo cáo
    `-78` (mục 3.3). Đây là rủi ro mở (mục 9), không phải khuyến nghị. Khi đích ở xa, cách trong khuôn là đi bộ, hoặc một
    bước nhảy kiểu auto gốc nếu đích đứng được;
  - khi thấy `statusMe 16` thì dừng dịch chuyển, chờ hết trượt rồi mới tính lại (mod đã làm: chặn 2 s, 3 lần thì bỏ mục
    tiêu). Bị kéo về lặp lại là tín hiệu bất thường rõ nhất mà server có thể đếm.

### 3.2 Ai gửi `RESET_POINT (46)` trong bản rò rỉ

Tìm mọi lời gọi `resetPoint(` ở bốn bản [SRC-PRIV]. Server chỉ kéo về khi:

| Tình huống | KK | Girlkun | ND |
|---|---|---|---|
| Qua waypoint nhưng không đứng trong vùng waypoint / không vào được map | `Zone.java:938–948` ("Không thể đến khu vực này") | `ChangeMapService.java:412–437` (NZ), `:409–434` (KH) | `ChangeMapService.java:513–531` ("Bạn chưa thể đến khu vực này") |
| Bị từ chối vào map (sức mạnh, nhiệm vụ…) | `ChangeMapService.java:278` | `ChangeMapService.java:385` (NZ) | `ChangeMapService.java:396`, `:460` |
| Đang giữ ngọc rồng Namek, đổi map trong 30 s | `ChangeMapService.java:277–280` | | `ChangeMapService.java:329–331` |
| Ra ngoài biên ở map sao đen | (về nhà thay vì kéo) | | `Player.java:1454`, `:1462` |
| Đặt lại sau cộng điểm | `NPoint.java:382` | `NPoint.java:176` | `NPoint.java:425` |

**Không có trường hợp nào kéo về vì bước di chuyển dài.** Server chính thức thì có (3.1). Đây là bằng chứng trực tiếp rằng
bản rò rỉ thiếu kiểm tra di chuyển của server chính thức, và là lý do không được lấy bản rò rỉ làm thước đo an toàn cho di
chuyển [SUY LUẬN, dựa trên LIVE + SRC-PRIV].

### 3.3 `-78` `CHECK_MOVE`

- **Client**: `Service.checkMMove(int giây)` (`CL/net/Service.java:1342–1351`). `GameScr` ghi giờ khi `tickMove == 1` và
  khi `tickMove == 100` thì gửi số giây thực đã trôi qua cho 100 gói di chuyển, rồi đặt lại (`CL/screen/GameScr.java:4843–4851`).
- **Server** [SRC-PRIV]: KK và girlkun không có `case`; ND đọc `int` rồi bỏ (`WorldCombatCommandHandler.java:71`).
- **Server chính thức**: không biết. Đây là gói duy nhất client tự gửi để báo nhịp di chuyển theo thời gian thực, nên rất
  có thể được dùng để phát hiện tăng tốc hoặc spam di chuyển [SUY LUẬN, `external.md` §2.2 mục 8].
- **Hàm ý cho mod**: không sửa `tickMove`, không gọi `checkMMove` thủ công, không chặn nó. Mật độ gói `-7` của mod phải
  tương đương client gốc (100 gói ứng với ít nhất vài chục giây đi bộ thật), để giá trị trong `-78` trông bình thường.

### 3.4 `-45` dịch chuyển bằng skill, `18` tới người chơi

- **`-45` sub 20** (`new_skill_not_focus`, `CL/net/Service.java:1198–1216`): byte skill, short `cx`, short `cy`, byte dir,
  short x, short y. Server đọc đúng (1.3). KK không kiểm toạ độ đích trong đoạn đã đọc (`KK/services/Service.java:1255–1265`).
- **`18` `REQUEST_PLAYERS`** (`gotoPlayer`, `CL/net/Service.java:1368–1380`): int id. Server yêu cầu đang mặc đồ có khả năng
  dịch chuyển tức thời, nếu không thì báo "Yêu cầu trang bị có khả năng dịch chuyển tức thời"; người đích ở map cấm thì
  "Không thể thực hiện" (`KK/services/FriendAndEnemyService.java:286–316`; NZ `:273–288`; ND `:296–318`).
- **Hàm ý cho mod**: `gotoPlayer` chỉ dùng khi người chơi có đồ Yardrat và đúng tình huống người chơi tự bấm (danh sách
  bạn bè/kẻ thù).

---

## 4. Đổi map, waypoint, đổi khu

### 4.1 `-23` `MAP_CHANGE` và `-33` `MAP_OFFLINE` (qua waypoint)

- **Client**: gói rỗng (`CL/net/Service.java:523–527`, `:1353–1366`). Client gốc **luôn gửi `charMove` ngay trước**
  `requestChangeMap`, để server có toạ độ nằm trong vùng waypoint (`CL/model/Char.java:1703–1709`, `CL/map/Waypoint.java:30–46`).
  Map luyện tập dùng `-33` (`Char.java:1705–1707`).
- **Server** [SRC-PRIV]: cả `-33` và `-23` cùng gọi `changeMapWaypoint` + ẩn hộp chờ (KK `Controller.java:329–335`; NZ `:416–422`;
  ND `WorldCombat…:39–42`). `changeMapWaypoint` tìm waypoint chứa **toạ độ server đang giữ** (`KK/services/MapService.java:34–41`:
  `minX ≤ x ≤ maxX` và `minY ≤ y ≤ maxY`), rồi kiểm map đích có vào được không (`getMapCanJoin`: nhiệm vụ, sức mạnh, khu
  còn chỗ).
- **Vi phạm**: không đứng trong waypoint → **kéo về** cách mép map 60 px và báo "Không thể đến khu vực này" (KK
  `Zone.java:938–948`) hoặc "Bạn chưa thể đến khu vực này" (ND `ChangeMapService.java:513–520`).
- **[LIVE]** Chuỗi đổi map thật: vài `-7` tới mép map rồi `-23`; server trả `-22`, `-68`, `-30/4`, `-24`; client xin template
  rồi `-39`; tổng khoảng 0,45 s (`capture.md` "Đổi map qua waypoint").
- **Hàm ý cho mod**: Auto map phải đi bộ (hoặc dịch chuyển hợp lệ) tới vùng waypoint, để `Char` gốc gửi `charMove` cuối rồi
  mới `requestChangeMap`, đúng như `Waypoint.java`. Không gửi `-23` từ xa.

### 4.2 `-39` `FINISH_LOADMAP`

- **Client**: rỗng (`CL/net/Service.java:1431–1444`), sau khi tải xong map.
- **Server** [SRC-PRIV]: `ChangeMapService.finishLoadMap` (KK `services/func/ChangeMapService.java:373`), gửi thêm trứng Mabu/Bill
  ở map nhà (KK `Controller.java:409–430`). Từ đây server mới đẩy người chơi khác vào client [LIVE `capture.md`].
- **Hàm ý cho mod**: không gửi trước khi map tải xong; mọi hành động (đánh, nhặt) chờ sau `-39`.

### 4.3 `29` `OPEN_UI_ZONE` (danh sách khu)

- **Client gốc**: gửi khi người chơi mở bảng khu (`CL/ui/Panel.java:1025`, `:1096`; `CL/GameCanvas.java:435`). Client đọc
  trả lời ở `CL/screen/GameScr.java:1552–1570`.
- **Server** [SRC-PRIV]: trả `byte n`, mỗi khu `byte zoneId, byte mức đông (0 nếu < 5 người, 1 nếu < 8, 2 còn lại), byte số
  người, byte tối đa, byte cờ` (KK `services/Service.java:1421–1446`; ND thêm nhánh thi đấu,
  `map/service/ChangeMapService.java:116–150`). Từ chối ở map offline, Doanh trại, Bản đồ kho báu, 120, 126, phó bản:
  "Không thể đổi khu vực trong map này". KK chặn cả map Tranh ngọc Namek (`Controller.java:73–81`).
- **Không có giới hạn tần suất** ở bản nào.
- **[LIVE]** Mod cũ gửi `29` mỗi 0,87 s suốt 226 s, chiếm 56 % gói client; server trả đủ (mỗi trả lời trung bình 76 byte,
  khớp 1 + 15 × 5 byte cho map 15 khu [SUY LUẬN]) và không có hậu quả thấy được trong phiên (`capture.md` phát hiện 1).
- **Hàm ý cho mod**: hậu quả không thấy được không có nghĩa là an toàn: polling này là chữ ký rõ nhất của phiên mod. Chỉ gửi
  `29` khi cần chọn khu (lúc đổi khu, lúc rà boss), với nhịp tương đương người mở bảng khu, không gửi theo đồng hồ nền.

### 4.4 `21` `ZONE_CHANGE` (đổi khu)

- **Client**: byte zone (`CL/net/Service.java:1157–1166`). Người gọi gốc:
  - chọn khu trên bảng (`CL/ui/Panel.java:5243–5248`), chỉ khi còn sống và `statusMe != 14`, kèm hộp chờ;
  - nút về khu 0 (`CL/screen/GameScr.java:1857–1861`);
  - **`requestChangeZone(-1)`** khi đang auto gốc mà bị người chơi khác đánh (`CL/net/Controller.java:3407–3410`);
  - bản PC 2.5.2: hết quái liên tục 3 s và cách lần đổi trước ≥ 3 s thì sang khu kế (`v252.md` §6 mục 4).
- **Server** [SRC-PRIV]:
  - **cooldown**: KK 10 s (`services/func/ChangeMapService.java:106–107`), NZ 10 s (`services/func/ChangeMapService.java:183–184`),
    KH 10 s (`services/func/ChangeMapService.java:179–180`), **ND 5 s** (`map/service/ChangeMapService.java:197`). Admin và
    boss bỏ qua;
  - **mốc thời gian được ghi trước khi kiểm số khu**: KK/girlkun/ND đều gán `lastTimeChangeZone = now` rồi mới xét
    `zoneId` (KK `ChangeMapService.java:107–109`). Vì vậy **`zoneId = -1` bị báo "Không thể thực hiện" nhưng vẫn tiêu một lượt
    cooldown** (KK `:118–119`). Server rò rỉ không có ý nghĩa "khu ngẫu nhiên" cho −1;
  - **sức chứa**: khu đầy (`getNumOfPlayers() >= maxPlayer`) thì "Khu vực đã đầy" (KK `:111–114`);
  - map cấm đổi khu: Doanh trại, Mabu 14h, Bản đồ kho báu, 120, 126, phó bản, map VS (KK `:97–104`); girlkun thêm Khí gas, map
    offline, 51 (NZ `:160–181`); NZ còn chặn vào khu có boss nhiệm vụ trong "giờ hỗ trợ" (`:193–215`).
- **Vi phạm**: gửi sớm → thông báo "Không thể đổi khu vực lúc này, vui lòng đợi Ns" (KK `:121–123`) hoặc hướng dẫn NPC
  "Chưa thể chuyển khu vực lúc này…" (ND `:212–214`). Không kick, không ban.
- **[LIVE]** Mod đổi khu 10 s một lần (`ZoneKeeper`) chạy ổn ở Vũ trụ 4/15 (`event-halloween.md` §5 "Dò khu"). Khi Zombie
  chết, mod rời khu ngay bằng `requestChangeZone(-1)` khoảng 100 lần và đều rời được (`§5.2`). Lần rời đó thường đến sau một
  trận dài, nên **không chứng minh** server chính thức cho đổi khu nhanh hơn 10 s, cũng không chứng minh ý nghĩa của −1.
- **Hàm ý cho mod**:
  - giữ ≥ 10 s giữa hai lần đổi khu (giá trị chung của ba bản và của mod hiện tại); không lấy 5 s của ND hay 3 s của auto PC
    làm chuẩn cho tới khi đo được trên server chính thức;
  - dùng −1 chỉ trong đúng tình huống client gốc dùng (đang auto bị đánh, hoặc thoát hiểm); nhớ rằng ở bản rò rỉ, −1 vẫn
    tiêu cooldown;
  - khi nhận thông báo "vui lòng đợi" hoặc "Khu vực đã đầy" thì lùi lại, không gửi lại ngay.

### 4.5 `-91` `MAP_TRASPORT`, `-105` `TRANSPORT`, `-15` `ME_BACK`, `-16` `ME_LIVE`

- **`-91`** (`requestMapSelect`, byte, `CL/net/Service.java:1127–1140`): server chỉ xử lý khi trước đó **chính server** đã
  mở bảng chọn (`typeChangeMap` là capsule hoặc sao đen) (KK `Controller.java:397–408`; ND `WorldCombat…:156–165`). Gửi khi
  chưa mở bảng thì bị bỏ im lặng.
- **`-105`** (`transportNow`, rỗng, `:718–730`): server dựa trên trạng thái `type/maxTime` đã đặt trước (ND `WorldCombat…:80–115`;
  NZ `server/Controller.java:153–161`). KK không có `case`.
- **`-15`** (`returnTownFromDead`, rỗng, `:1850–1862`): về nhà bằng tàu (KK `Controller.java:502–508`; ND về 114 nếu ở map Mabu).
- **`-16`** (`wakeUpFromDead`, rỗng, `:864–876`): hồi sinh tại chỗ, tốn 1 ngọc (map sao đen/Mabu: 20 triệu vàng), không đủ thì
  báo (KK `services/PlayerService.java:226–260`).
- **Hàm ý cho mod**: các gói này chỉ có nghĩa sau khi server đã mở đúng hộp thoại/trạng thái; mod gửi chúng như người bấm
  nút trên hộp thoại đó, không gửi "mù".

---

## 5. Vật phẩm

### 5.1 `-20` `ITEMMAP_MYPICK` (nhặt đồ)

- **Client gốc** (`GameScr.pickItem`, `CL/screen/GameScr.java:510–544`): chỉ gửi khi **|dx| ≤ 40 và |dy| < 40** so với vật
  phẩm; xa hơn thì đặt `MovePoint` đi tới đó trước. Riêng item 673 có hộp xác nhận ở phía client (`:525–537`). Gói: short
  `itemMapId` (`CL/net/Service.java:735–756`).
- **Server** [SRC-PRIV]:
  - **nhịp**: mỗi người **1 lần/1 000 ms**, gói dư bị **bỏ im lặng** (KK `services/ItemMapService.java:23–33`; NZ
    `services/ItemMapService.java:27–30`; KH `:22`; ND `map/service/ItemMapService.java:21–27`). Không phản hồi gì cho gói bị bỏ;
  - **chủ sở hữu**: chỉ nhặt khi `itemMap.playerId == player.id` hoặc `-1`; không thì "Không thể nhặt vật phẩm của người khác"
    (KK `models/map/Zone.java:399–467`; NZ `Zone.java:253`, `:363`; ND `Zone.java:345–346`, `:419`);
  - **hết hạn sở hữu**: đồ rơi thành vô chủ sau 15 s (KK `models/map/ItemMap.java:101–103`; NZ `:110–111`; KH `:106–107`),
    **ND 45 s** (`ND/map/ItemMap.java:111–113`);
  - **biến mất**: KK 30 s (trừ map nhà 21–23 và item 78) (`ItemMap.java:95–99`); girlkun 20 s (NZ `:104–107`); ND 50 s
    (`:116–121`);
  - **khoảng cách**: không bản nào kiểm (`external.md` §2.1, xác nhận lại ở bốn bản);
  - **người chết** không nhặt được (cả bốn kiểm `!player.isDie()` ở controller);
  - trùng item độc nhất, túi đầy, ngọc rồng sao đen, Tất giáng sinh có thông báo riêng (KK `Zone.java:362–470`);
  - **Đùi gà (template 74) ở map nhà 21–23 không bị xoá khi nhặt** ở cả bốn bản (KK `Zone.java:400`, `:448`; NZ `:342`;
    KH `:293`; ND `:395`).
- **[LIVE]** Đùi gà ở nhà có `itemMapID = -1` và `pickItem(-1)` nhặt được nhiều lần, hồi 100 % HP/KI (`event-halloween.md`
  §5.1). Khớp với hành vi "không xoá" của bản rò rỉ.
- **Hàm ý cho mod**:
  - chỉ gửi `pickItem` khi đứng trong hộp 40 × 40 px của client gốc (đã làm: Đùi gà trong 40 px);
  - mỗi item một gói, **cách nhau ≥ 1 s** giữa hai gói nhặt bất kỳ. Gói thứ hai trong 1 s bị server rò rỉ bỏ, nên gửi dày
    không lợi gì mà chỉ để lộ nhịp;
  - không nhặt đồ của người khác trước khi hết hạn sở hữu: phía client có `playerId`/owner để lọc;
  - không gửi `pickItem` khi đang chết.

### 5.2 `-43` `USE_ITEM` (dùng, vứt, xác nhận)

- **Client**: `Service.useItem(type, where, index, template)` (`CL/net/Service.java:906–926`); không gửi khi `statusMe == 14`.
  Các `type` theo server [SRC-PRIV, KK `services/func/UseItem.java:46–49`]: 0 dùng, 1 vứt, 2 xác nhận vứt, 3 xác nhận dùng.
  `index = -1` nghĩa là dùng theo template (ăn đậu); client ghi thêm `short template` (`:914–916`).
- **Server** [SRC-PRIV]:
  - mọi `doItem` đều **huỷ giao dịch đang mở** trước (KK `UseItem.java:107–108`);
  - type 0: item cần xác nhận (type 22 vệ tinh, type 7 sách skill, item 401 đổi đệ) thì server **gửi lại `-43`** kèm câu hỏi;
    còn lại dùng ngay. `index = -1` → ăn đậu (KK `:113–158`); ND đọc thêm template và tìm item theo template (`ND/services_func/UseItem.java:262–265`);
  - type 1 (vứt): ở map nhà 21–23 thì "Không thể thực hiện"; nếu không, server gửi `-43` hỏi "Bạn chắc chắn muốn vứt …?"
    (KK `:159–180`);
  - type 2/3: thực hiện vứt/dùng (KK `:181–193`). Vứt item 457 bị từ chối "Đây là vật phẩm quý hiếm…"
    (`KK/services/InventoryService.java:281–287`);
  - **không có trạng thái "đã hỏi"**: server không nhớ đã gửi câu hỏi, nên type 2/3 được thực hiện cả khi không có câu hỏi
    trước đó [SRC-PRIV]. Không biết server chính thức có nhớ hay không.
  - ND chặn thêm khi đang giao dịch hoặc bật bảo vệ tài khoản ("Chức năng bảo vệ đã được bật…",
    `InventoryShopCommandHandler.java:119–141`).
- **Luồng xác nhận phía client gốc**: nhận `-43` (byte type, byte where, byte index, UTF câu hỏi) → `Panel.itemRequest` hiện
  hộp Có/Không (`CL/ui/Panel.java:4884–4891`) → bấm Có gửi `useItem(type == 0 ? 3 : 2, where, index, -1)` (`Panel.java:5502`).
  Vứt từ hành trang/thân: `useItem(1, …)` (`Panel.java:5460`, `:5496`).
- **Mod hiện tại** (không phải mã gốc): `DropQueue.takePrompt` chặn câu hỏi cho đúng ô mà Item auto bỏ vừa vứt và trả lời
  bằng chính gói Có của client gốc sau 0,4–0,9 s (`CL/net/Controller.java:4088`; commit `6010b25`).
- **Hàm ý cho mod**: chỉ gửi type 2/3 **sau khi nhận câu hỏi `-43` của server** cho đúng `where/index` đó, như hộp Có/Không
  gốc; giữ độ trễ cỡ người bấm (mod đang làm đúng). Không bỏ qua bước type 1 để gửi thẳng type 2, dù server rò rỉ cho phép.

### 5.3 `-40` `GET_ITEM` (chuyển túi ↔ rương ↔ thân ↔ đệ)

- **Client**: byte type, byte index (`CL/net/Service.java:1327–1340`). Type: 0 rương→túi/thân, 1 túi→rương, 3 thân→rương,
  4 túi→thân, 5 thân→túi, 6 túi→thân đệ, 7 thân đệ→túi (KK `UseItem.java:38–43`; `protocol.md` bảng tổng hợp).
- **Server** [SRC-PRIV]: huỷ giao dịch trước, chuyển theo type, rồi tính lại set đồ và gửi lại chỉ số (KK `UseItem.java:65–104`).
  KK không đòi `player != null` ở controller (`Controller.java:386–388`). ND chặn khi đang giao dịch (`InventoryShop…:38–42`).
  Không bản nào kiểm vị trí (đứng gần rương) trong đoạn đã đọc.
- **Hàm ý cho mod**: chỉ chuyển rương khi client gốc cho mở tab rương (ở nhà); mỗi thao tác một gói như người bấm.

### 5.4 `6` `ITEM_BUY`, `7` `ITEM_SALE`

- **Client**: mua `byte type, short id` (không có số lượng, `CL/net/Service.java:397–410`); bán `byte action (0 hỏi, 1 bán),
  byte type, short id` (`:236–250`).
- **Server** [SRC-PRIV]:
  - mua dựa trên **shop đang mở do NPC mở trước đó** (`iDMark.getShopId()` ở KK `services/func/ShopService.java:814–830`;
    `getTagNameShop()` ở ND `shop/ShopService.java:485–501`). Không mở shop qua NPC thì không mua được;
  - bán action 0 → server gửi hộp xác nhận giá; action 1 → bán, kiểm `index` trong khoảng (KK `ShopService.java:832–890`). KK
    trừ 3 vào index cho client < 220 (`Controller.java:205–206`);
  - chặn khi bảo trì (girlkun, ND), khi đang giao dịch hoặc bật bảo vệ tài khoản (ND `InventoryShop…:62–83`).
- **Hàm ý cho mod**: đi đúng chuỗi gốc `33` mở menu NPC → `32` chọn dòng → nhận `-44` SHOP → `6` mua; bán thì `7` action 0,
  chờ hộp xác nhận, rồi action 1. Mua/bán từng món với nhịp người bấm.

### 5.5 `-81` `COMBINNE`, `-100` `KIGUI`, `-86` `GIAO_DICH`

Chỉ ghi định dạng (1.3) và một điểm: KK đòi tài khoản "đã kích hoạt" cho ký gửi và giao dịch ("Vui lòng kích hoạt tài khoản!",
`KK/server/Controller.java:92–101`, `:167–175`); đó là luật riêng của private server. Mod không tự động giao dịch hay ký gửi
nếu người chơi không chọn.

---

## 6. Chat, bạn bè

| cmd | Client (Service.java) | Server rò rỉ | Hậu quả |
|---|---|---|---|
| `44` chat map | UTF (`:652–667`) | KK: **1 lần/5 s**, sớm hơn thì "Chat tutu thoi" (`KK/server/Controller.java:435–446`). Girlkun: không giới hạn, chuỗi bắt đầu bằng lệnh admin được xử lý riêng (`NZ/services/Service.java:810+`). ND: `Command.chat` (`ND/server/Command.java:247`) | thông báo, gói bị bỏ |
| `-71` chat thế giới | UTF (`:1014–1027`) | KK: 30 s ở controller (`:212–222`) và 10 s + sức mạnh > 20 tỉ trong service (`KK/services/ChatGlobalService.java:45–67`). NZ: tốn ngọc (≥ 1 000), sức mạnh > 1 tỉ. KH: ≥ 5 ngọc, sức mạnh > 2 tỉ. ND: ≥ 5 ngọc, > 1,5 triệu. Hàng đợi đầy thì "Kênh thế giới hiện đang quá tải…" | thông báo |
| `-72` chat riêng | int id, UTF (`:1537–1550`) | cả bốn **1 lần/5 s** (`KK/services/FriendAndEnemyService.java:252`; NZ `:238`; ND `:259`) | gói bị bỏ |
| `-80` bạn bè | byte action, [int id] (`:504–522`) | 0 danh sách, 1 thêm, 2 xoá (`KK/…/FriendAndEnemyService.java:44–56`). ND có thêm rate limiter xã hội v2 (`ND/social/SocialActionRateLimiter.java:30–33`: 30 tìm kiếm/phút, 10 lời mời/10 phút) và chat v2 3 tin/giây (`SocialChatRateLimiter.java:30–32`) | bị từ chối |
| `53` kết bạn theo tên | UTF (`:266–279`) | không có `case` ở cả bốn | bỏ qua |

Hàm ý cho mod: lệnh chat của mod (`TaiptMod.handleChatCommand`) phải được nuốt ở client và **không bao giờ đi ra server**
(`protocol.md` nghi vấn 11). Chat tự động (nếu có) giữ ≥ 5 s giữa hai tin map/riêng, ≥ 30 s cho kênh thế giới, và không lặp
nội dung. Mọi giới hạn ở bảng trên là [SRC-PRIV]; server chính thức chưa đo.

---

## 7. Giới hạn tần suất, chống flood, chống bot: tổng hợp

| Hạng mục | Giá trị trong bản rò rỉ | Hậu quả khi vượt | Chính thức |
|---|---|---|---|
| Kết nối mỗi IP | KK 3, NZ 2, KH 5, ND cấu hình | đóng socket khi accept | có giới hạn IP [CHÍNH THỨC], số chưa biết |
| Sai mật khẩu | 5 lần → khoá IP 15 phút (cả bốn) | thông báo, từ chối đăng nhập | chưa biết |
| Hạn chót đăng nhập | KK ≈ 40 s, ND 100 nhịp | đóng phiên | chưa biết |
| Đăng nhập trùng | đá phiên cũ (girlkun, ND), đá cả hai (KK) | ngắt kết nối | chưa biết |
| Chờ đăng nhập lại | KH 5 s, NZ 0, ND cấu hình | "Vui lòng chờ Ns" | chưa biết; [LIVE] tự đăng nhập lại 7 lần không bị chặn |
| Phiên bản | KK `< 225` từ chối | thông báo | chưa biết |
| Di chuyển | không giới hạn; ND: sao đen > 500 px bỏ im lặng | về nhà (sao đen) | **kéo về `46`** cho bước dài [LIVE] |
| `CHECK_MOVE -78` | không dùng (ND đọc rồi bỏ) | – | chưa biết; client gửi mỗi 100 gói di chuyển |
| Đổi khu | 10 s (KK, NZ, KH), 5 s (ND); −1 vẫn tiêu cooldown | thông báo chờ | mod chạy 10 s ổn [LIVE] |
| Danh sách khu `29` | không giới hạn | – | polling 0,87 s không thấy hậu quả [LIVE], nhưng là chữ ký mod |
| Nhặt đồ | 1 lần/1 s mỗi người (cả bốn) | gói dư **bỏ im lặng** | chưa biết |
| Hồi chiêu skill | chấp nhận sớm 50 ms (`external.md` §2.1) | đòn bị bỏ im lặng | chưa biết; bản PC 2.5.2 có sàn 500 ms giữa hai gói đánh (`v252.md` §6) |
| Chat map / riêng / thế giới | 5 s / 5 s / 10–30 s (KK) | thông báo hoặc bỏ | chưa biết |
| Lỗi giao thức | ND chỉ giới hạn **ghi log** (`dispatch/ProtocolErrorRateLimiter.java`) | không ngắt | chưa biết |
| Hàng đợi gửi tràn | ND `SLOW_CONSUMER` | ngắt kết nối | chưa biết |
| Captcha `-85` | không bản nào cài | – | có, khoá đánh quái, sai 5 lần khoá tạm [CỘNG ĐỒNG] |
| Ban | chỉ thủ công (admin) | đá sau 5 s | khoá không báo trước [CỘNG ĐỒNG] |

Không bản rò rỉ nào có bộ đếm gói chung theo phiên, phát hiện bot theo hành vi, hay ban tự động [SRC-PRIV]. Những gì server
chính thức có thêm (kéo về khi nhảy dài, captcha, giới hạn IP, khoá tài khoản) đều **không** có trong mã rò rỉ, nên bảng
trên chỉ là cận dưới của những gì server thật kiểm.

---

## 8. Hàm ý chung cho mod

Mỗi điều dưới đây diễn đạt theo "client gốc làm gì" và "mod ở trong khuôn đó thế nào".

1. **Di chuyển**: client gốc gửi `-7` mỗi khi đi được ≥ 70 px, và chỉ nhảy **một** gói thẳng tới quái khi auto gốc có TDLT.
   Mod để `Char` gốc gửi khi đi bộ; khi dịch chuyển thì một gói tới chỗ đứng được, và dừng khi bị kéo về. Chuỗi nhiều bước
   nhảy liên tiếp (cách mod đang làm với bước 150 px) là ngoài khuôn gốc, xem mục 9.
2. **Qua waypoint**: client gốc gửi `charMove` ngay trước `-23` khi đã đứng trong vùng waypoint. Mod làm y như vậy.
3. **Đổi khu**: client gốc đổi khu khi người bấm, hoặc khi auto bị đánh. Mod giữ ≥ 10 s, dùng −1 đúng tình huống gốc, lùi lại
   khi bị báo chờ hoặc khu đầy.
4. **Danh sách khu, thông tin đệ**: client gốc chỉ hỏi khi mở bảng. Mod không polling nền; hỏi khi cần quyết định.
5. **Nhặt đồ**: client gốc chỉ nhặt trong hộp 40 × 40 px. Mod giữ đúng hộp đó, một gói một món, cách nhau ≥ 1 s, không nhặt đồ
   của người khác khi chưa hết hạn sở hữu.
6. **Vứt/dùng có xác nhận**: client gốc chỉ gửi gói xác nhận sau khi server hỏi. Mod chờ câu hỏi `-43` đúng ô rồi mới trả lời,
   với độ trễ cỡ người bấm.
7. **Mua/bán**: client gốc đi qua menu NPC tới shop. Mod đi đúng chuỗi đó.
8. **Đăng nhập lại**: client gốc gửi CLIENT_INFO rồi LOGIN trong cùng kết nối. Mod dùng đường gốc, có khoảng chờ, không thử dồn
   dập khi sai mật khẩu, tôn trọng giới hạn IP.
9. **Gói kiểm tra** (`-78`, `-120`, `-121`, `-85`): client gốc tự gửi/trả lời. Mod không sửa, không chặn, không gọi thủ công;
   gặp captcha thì dừng auto và báo người dùng (`external.md` §2.3).

---

## 9. Khoảng trống chưa giải được

1. **Ngưỡng kéo về của server chính thức**: chưa tách được yếu tố khoảng cách với yếu tố "đích có đứng được không". Cần một
   lần đo có kiểm soát: cùng địa hình phẳng, bước 150/200/250/300 px, ghi `46`. Auto gốc nhảy thẳng tới quái bằng một gói,
   nên có thể server chấp nhận bước dài khi đích hợp lệ hoặc khi đang `canAutoPlay`.
2. **Cooldown đổi khu chính thức**: 10 s (ba bản rò rỉ, mod) hay ngắn hơn (ND 5 s, auto PC 2.5.2 thử mỗi 3 s)? Ý nghĩa của
   `requestChangeZone(-1)` trên server chính thức (bản rò rỉ coi là khu không hợp lệ nhưng vẫn tính cooldown).
3. **Nhịp nhặt đồ chính thức**: không biết có giới hạn 1 s như bản rò rỉ, có kiểm khoảng cách hay không.
4. **`CHECK_MOVE -78`, `-120`, `-121`**: server chính thức dùng thế nào, có ngưỡng gì. Không có trong mã rò rỉ.
5. **Mã build trong `-29/0` của 2.5.2**: không bản rò rỉ nào đọc nó, nên không biết server chính thức kiểm tra gì (đối chiếu với
   phiên bản? theo nền tảng?).
6. **Server có nhớ đã hỏi xác nhận `-43` hay không**: bản rò rỉ không nhớ; server chính thức chưa rõ. Mod hiện vẫn chờ câu hỏi
   nên không phụ thuộc điểm này.
7. **Treo máy và heartbeat**: chưa kiểm một phiên client gốc tắt mọi polling xem server có ngắt sau một khoảng nào không.
8. **Chờ đăng nhập lại và giới hạn IP**: chưa có số đo trên server chính thức.
9. **Chuỗi bước nhảy 150 px của mod** (Tàn sát, săn boss sự kiện, Đùi gà): giữ được trên server chính thức trong một lượt
   [LIVE], nhưng client gốc không bao giờ gửi nhiều bước nhảy liên tiếp, và mỗi bước đẩy nhanh bộ đếm `tickMove` của báo
   cáo `-78`. Cần quyết định có thay bằng đi bộ hoặc một bước nhảy kiểu auto gốc hay không, và nếu giữ thì cần đo xem
   `-78` của phiên mod có khác hẳn phiên client gốc không.
