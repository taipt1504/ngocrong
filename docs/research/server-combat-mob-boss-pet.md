# Kho kiến thức: server xử lý gói đánh, quái, boss, đệ tử, đậu thần, hồi sinh, nhiệm vụ

Ngày soạn: 02/11/2026. Tài liệu này nối tiếp `docs/research/external.md` (công thức ở §1.2–1.9, bảng cmd ở §2.4),
`docs/research/protocol.md`, `docs/research/capture.md` và các ghi chép chạy thật trong
`docs/control-manager/research/` (`tansat-combat.md`, `tansat-tdlt-drops.md`, `farm-strategy.md`,
`event-halloween.md`, `v252.md`). Những gì đã viết ở đó tôi chỉ dẫn lại, không chép lại.

## 0. Cách đọc

### 0.1 Mục đích

Tài liệu này ghi lại server làm gì với từng gói mà client gốc gửi, để mod **luôn nằm trong những gì client gốc làm**:
cùng loại gói, cùng thứ tự field, cùng nhịp, cùng điều kiện gửi. Mod được phép thông minh hơn (chọn mục tiêu, chọn chỗ
đứng, canh đúng lúc hết hồi chiêu, không đánh quái đã chết), nhưng không được gửi thứ mà client gốc không bao giờ gửi.
"Server lậu không kiểm tra X" **không phải** lý do để làm X: server chính thức có chống bot không công khai (captcha,
giới hạn IP, khoá tài khoản không báo trước, xem `external.md` §2.2), và nhiều kiểm tra chỉ thấy được khi chạy thật.

### 0.2 Nhãn bằng chứng (thứ tự tin cậy giảm dần)

- **[CHÍNH THỨC]**: quan sát trực tiếp trên server TeaMobi (Vũ trụ 4, Vũ trụ 15) trong các lượt chạy của dự án này,
  hoặc bài của admin. Ghi rõ tài liệu và mục.
- **[CLIENT]**: đọc từ client 2.5.2 trong repo (`src/dragonboy252/java/nro/`). Cây mã này **đã có phần mod** (ví dụ
  `Service.pickItem` đếm người gọi ở `net/Service.java:735-744`, `Controller` ghi `cooldownSyncAt` ở
  `net/Controller.java:2605-2606`); số dòng là của cây này, không phải của client gốc nguyên bản.
- **[SRC-PRIV]**: mã nguồn server lậu. Có thể khác server chính thức.
- **[CỘNG ĐỒNG]**: hướng dẫn, diễn đàn.
- **[SUY LUẬN]**: suy luận của tôi từ các nguồn trên.

### 0.3 Viết tắt đường dẫn

| Viết tắt | Đường dẫn gốc | Dòng code |
|---|---|---|
| `C/` | `src/dragonboy252/java/nro/` (client 2.5.2 của repo) | client |
| `K/` | `github.com/leekyoung9x/NroKimKan@5b874cf/src/main/java/nro/` | dòng `nro.*` |
| `N/` | `github.com/NDLong1601/nro-server@0fc368b/src/nro/models/` | dòng `nro.models`, đã hiện đại hoá |
| `Z/` | `github.com/quynhtien1977/nro-z@cf8a00f/src/com/girlkun/` | dòng `com.girlkun` |
| `H/` | `github.com/khaihihi28/NROserver_remake@a3f2a9c/src/com/girlkun/` | dòng `com.girlkun` |

Quy ước nhãn mặc định: mọi trích dẫn `K/`, `N/`, `Z/`, `H/` là [SRC-PRIV]; mọi trích dẫn `C/` là [CLIENT]; trích dẫn tài
liệu trong `docs/` mang nhãn mà tài liệu đó ghi. Chỗ nào là suy luận của tôi thì ghi rõ [SUY LUẬN].

### 0.4 Vì sao số liệu của server lậu chỉ là mô hình

Client 2.5.2 đọc HP và sát thương bằng `long` trong mọi gói quái: `-9 MOB_HP` (`C/net/Controller.java:5514-5560`, đọc
`readLong` hai lần), `-12 NPC_DIE` (`:5407-5447`), `-13 NPC_LIVE` (`:5384-5406`), `-11 NPC_ATTACK_ME` (`:5448-5481`),
`-10 NPC_ATTACK_PLAYER` (`:5482-5513`). Bản ghi thật xác nhận `-9` dài 19 byte (ubyte + 2 long + bool + byte) và `-13` dài
11 byte [CHÍNH THỨC, `docs/research/capture.md:98,103`].

Mọi server lậu đã đọc đều ghi `int` ở các vị trí này: `K/services/MobService.java:43-48` (`-9`), `:60-62` (`-12`),
`:157-160` (`-13`); `Z/models/mob/Mob.java:929-934`, `:441-446`, `:458-460`; `N/mob/Mob.java:542-546`; `H/models/mob/Mob.java:384`.
Nghĩa là **cả hai dòng server lậu đều cũ hơn giao thức chính thức hiện hành** [SUY LUẬN từ hai dữ kiện trên]. Hằng số, công thức, thời gian trong
chúng có thể đã đổi trên server thật. Khi số liệu chạy thật mâu thuẫn với server lậu, tài liệu này theo số chạy thật.

## 1. Những luật quan trọng nhất (tóm tắt)

| # | Luật | Độ tin cậy | Chi tiết |
|---|---|---|---|
| 1 | Mỗi lần ra đòn, client gốc gửi **một** gói đánh với **một** mục tiêu, ở khung vẽ cuối của hoạt ảnh. Server đọc đúng một mục tiêu. | [CLIENT] + [CHÍNH THỨC] 139/139 gói `54` thấy được đều 1 mục tiêu + [SRC-PRIV] cả 3 dòng chỉ đọc 1 byte | §2.2 |
| 2 | Gói đánh tới sớm hơn hồi chiêu thì server **bỏ, không phạt**. `-94 UPDATE_COOLDOWN` trên server chính thức là gói đồng bộ hồi chiêu đi **thường xuyên** (cả lúc đứng yên lẫn lúc đánh), đôi khi ngay sau gói bị bỏ; **không phải** tín hiệu từ chối. Tín hiệu "đòn được nhận" đáng tin là `-3` exp kèm HP giảm trong `-9`. | [CHÍNH THỨC] `farm-strategy.md` §21–23, §28, `capture.md:156`; [SRC-PRIV] chỉ bỏ, không gửi `-94` | §2.2, §9 |
| 3 | Dung sai hồi chiêu khác nhau giữa các bản lậu: K, N, H nhận từ `coolDown − 50 ms` (so sánh `>`); Z dùng đủ `coolDown` cho đòn có mục tiêu. Dung sai của server chính thức **chưa biết**. | [SRC-PRIV] | §2.2 |
| 4 | Đánh quái đã chết: server bỏ gói **trước** khi trừ KI, hồi chiêu, thể lực. Không có lợi gì khi gửi, và trái nguyên tắc 7 của dự án. | [SRC-PRIV] cả 3 dòng | §2.2 |
| 5 | Chiêu đấm xa hơn tầm server thành **trượt** (`-9` với sát thương 0, client hiện "miss") nhưng **vẫn mất** hồi chiêu, KI, thể lực. Chiêu chưởng không bị kiểm tra tầm. Tầm: K 50 px, Z/H/N 100 px, khoảng cách Euclid tới toạ độ quái phía server. | [SRC-PRIV]; [CLIENT] cách hiện "miss" | §2.2 |
| 6 | Đồ rơi thuộc **người ra đòn cuối** (đệ tử hạ thì thuộc sư phụ). Chỉ chủ nhặt được trong một khoảng, sau đó ai cũng nhặt; client **không được báo** khi đồ thành đồ chung. | [SRC-PRIV] mọi dòng; [CHÍNH THỨC] phù hợp (`farm-strategy.md` §1.3) | §3.4 |
| 7 | Tiềm năng/sức mạnh tính **theo từng đòn trúng quái còn sống**, theo sát thương đã cắt bằng HP còn lại. Đòn tới khi quái đã chết không được gì. | [SRC-PRIV] + [CHÍNH THỨC] `farm-strategy.md` §10.1 | §3.3 |
| 8 | Quái thường hồi sinh: server lậu 2 s; **server chính thức trung vị 5,6 s, lệch khoảng 0,4 s**, không theo nhịp cố định. | [CHÍNH THỨC] `farm-strategy.md` §19.1 mâu thuẫn [SRC-PRIV] | §3.2 |
| 9 | Server chính thức **kéo về** (`RESET_POINT 46`) những bước dịch chuyển dài (≥ 300 px không đứng lại được, < 200 px thì được). Không bản lậu nào làm vậy. | [CHÍNH THỨC] `event-halloween.md` §5 | §2.6 |
| 10 | Nhặt đồ: cả hai dòng lậu bỏ trong im lặng gói nhặt thứ hai trong vòng 1 000 ms. Không kiểm tra khoảng cách. | [SRC-PRIV] | §3.5 |
| 11 | Hồi sinh `-16` cần ngọc (K: phải có ≥ 2 ngọc xanh); về nhà `-15` **không** kiểm tra đã chết ở bản lậu nào, nhưng client gốc chỉ gửi khi đã chết. | [SRC-PRIV] + [CLIENT] | §6 |
| 12 | Xin đậu bang: 5 phút một lần, tối đa 5 người cho; cho đậu lấy từ **rương**. Cây đậu chỉ dùng được ở nhà (map 21–23). Ăn đậu không có hồi chiêu phía server lậu; hồi chiêu 10 s là của client. | [SRC-PRIV] + [CLIENT] | §5 |
| 13 | Quest giết quái chỉ tính khi **chính nhân vật** ra đòn hạ (đệ tử hạ không tính). | [SRC-PRIV] | §7 |
| 14 | Đệ tử ở chế độ "Bảo vệ" và "Tấn công" chạy **cùng một đoạn AI** ở K: đều tự đánh quái trong 200 px. | [SRC-PRIV] + [CHÍNH THỨC] `farm-strategy.md` §24 | §4 |

## 2. Đánh và dùng skill (client → server)

Luồng của client gốc, đã mô tả kỹ ở `tansat-combat.md` §2 và `farm-strategy.md` §1.1, tóm tắt lại để đối chiếu:

1. Đổi skill: `GameScr.doSelectSkill` gửi `34 SKILL_SELECT` rồi trả về; lần bấm sau mới ra đòn.
2. Ra đòn: `Char.setSkillPaint` kiểm tra hồi chiêu đúng tới ms (`C/model/Char.java:1481`), đóng dấu
   `lastTimeUseThisSkill` (`:1486`), trừ KI theo `manaUseType` (`:1487-1493`), trừ 1 thể lực (`:1495`). Skill không cần
   mục tiêu thì gửi luôn `-45` (`:1503-1570`).
3. Gói đánh có mục tiêu chỉ đi ở **khung vẽ cuối** của hoạt ảnh (`C/model/Char.java:2379`) qua `Char.setAttack`, chỉ lấy
   `charFocus` **hoặc** `mobFocus` (`:5841-5846`) và chỉ gửi một lần cho mỗi lần ra đòn (`hasSendAttack`, `:5876-5879`).
4. Client PC 2.5.2 chính thức thêm sàn 500 ms giữa hai gói đánh (`lastTimeSendPlayerAttack`) [CLIENT PC,
   `v252.md` §6 mục 7].

### 2.1 `34 SKILL_SELECT`: chọn skill

- **Client:** `Service.selectSkill(int skillTemplateId)` (`C/net/Service.java:829-842`), ghi `short templateId`.
  Gọi từ `GameScr.doSelectSkill` khi skill khác skill đang chọn.
- **Server:**
  - K: `K/server/Controller.java:463-468` → `SkillService.selectSkill` (`K/services/SkillService.java:873-902`).
  - Z: `Z/server/Controller.java:542-548` → `SkillService.selectSkill`.
  - N: `N/server/dispatch/WorldCombatCommandHandler.java:46-47`.
- **Kiểm tra:** chỉ tìm skill có `template.id` khớp trong danh sách skill đã học; không khớp thì bỏ qua. Không có rate
  limit. Dòng phạt "đổi skill thì cộng nửa hồi chiêu" có trong code nhưng **đã bị comment** ở K
  (`K/services/SkillService.java:891`) và Z (`Z/services/SkillService.java:1323`).
- **Hậu quả:** server giữ `skillSelect` riêng; **mọi gói đánh sau đó dùng skill server đang giữ**, không phải skill
  client nghĩ. `-45` (trừ status 20) cũng dùng skill này (§2.4).
- **Khác nhau giữa các dòng:** không đáng kể.
- **Hàm ý cho mod:**
  - Client gốc gửi `34` một lần khi đổi skill, rồi đòn đầu tiên mới đi ở lượt bấm sau. Mod nên giữ thứ tự này: đổi skill
    xong mới ra đòn bằng skill mới, không gửi `34` liên tục.
  - Người dùng đã chốt Tàn sát dùng một skill (`farm-strategy.md` §25), nên `34` gần như chỉ đi một lần mỗi phiên.
    Khi phải đổi (ví dụ skill đánh được boss sự kiện, `event-halloween.md` §1), đổi một lần trước khi ra đòn.

### 2.2 `54 PLAYER_ATTACK_NPC`: đánh quái

- **Client:** `Service.sendPlayerAttack(vMob, vChar, type)` (`C/net/Service.java:1056-1113`), nhánh chỉ có quái
  (`:1085-1097`). Thứ tự field: lặp `byte mobId` cho mỗi quái (quái của người chơi khác, `isMobMe`, thì ghi
  `byte -1, int id`), cuối cùng `byte cdir` (`:1107`). **Không có trường đếm.** Client gốc luôn có đúng một quái
  (`Char.setAttack`, `C/model/Char.java:5841-5846`).
- **Server:**
  - K: `K/server/Controller.java:469-473` đọc **một** `byte` rồi gọi `Service.attackMob`
    (`K/services/Service.java:1054-1063`), phần còn lại của gói (kể cả `cdir`) bị bỏ. `attackMob` tìm quái trong khu theo
    id rồi gọi `SkillService.useSkill(pl, null, mob)`.
  - Z: `Z/server/Controller.java:549-553`, giống K.
  - N: `N/server/dispatch/WorldCombatCommandHandler.java:167-175` đọc `byte mobId`; nếu là `-1` thì đọc thêm `int` id chủ
    quái (đánh đệ trứng của người khác) → `N/services/Service.java:1170-1189`.
- **Các bước kiểm tra trong `useSkill`** (`K/services/SkillService.java:46-86`; Z `Z/services/SkillService.java:84-145`;
  N `N/services/SkillService.java:100-217`), theo thứ tự:
  1. Skill hỗ trợ (type 2, Trị thương) thì đi nhánh riêng (`K:51-54`).
  2. Đang bị hiệu ứng khống chế (choáng, trói, thôi miên…) thì bỏ, trừ Tự phát nổ, Quả cầu kênh khí, Makankosappo
     (`K:55-58`).
  3. **Quái đã chết (`hp <= 0`) thì bỏ** (`K:60`, `Z:112-114`, `N:180`). Bước này nằm **trước** khi trừ KI, thể lực và
     đóng dấu hồi chiêu, nên gói vào quái chết không tốn gì nhưng cũng không được gì.
  4. Không đủ KI thì bỏ (`canUseSkillWithMana`, `K:670-704`). Kaioken cần HP > 10 % HP tối đa (`K:672-677`).
  5. **Chưa hết hồi chiêu thì bỏ**:
     - K: `now − lastTimeUseThisSkill > coolDown − 50` (`K/services/SkillService.java:706-709`, `Util.canDoWithTime` so
       sánh `>` ở `K/utils/Util.java:260-262`).
     - N: như K, có thêm option 224 làm hồi chiêu còn 100 ms (`N/services/SkillService.java:1424-1429`).
     - H: như K (`H/services/SkillService.java:57`, `:636`).
     - **Z: đủ `coolDown`, không có 50 ms** (`Z/services/SkillService.java:118-121`). Hàm có dung sai 50 ms của Z
       (`:1132-1136`) chỉ dùng cho skill type 2.
  6. Hết thể lực: báo "Thể lực đã cạn kiệt, hãy nghỉ ngơi để lấy lại sức" và bỏ (`K:111-114`). Thể lực trừ 1 sau mỗi
     5 đòn ở K và Z (`K:103-108`, `Z/services/SkillService.java:551-558`), nhưng **mỗi 500 đòn ở N**
     (`N/services/SkillService.java:675`). Bùa Đeo dai miễn trừ.
- **Tầm đánh** (`K/services/SkillService.java:130-139`): chỉ chiêu đấm (Dragon, Demon, Galick, Liên hoàn, Kaioken) bị
  kiểm tra; xa hơn `RANGE_ATTACK_CHIEU_DAM` thì `miss = true`.
  - K: 50 px (`K/models/skill/Skill.java:10`). Z, H: 100 px (`Z/models/skill/Skill.java:9`, `H/models/skill/Skill.java:9`).
    N: 100 px (`N/skill/Skill.java:7`).
  - Khoảng cách là Euclid giữa `player.location` và `mob.location` phía server (`K/utils/Util.java:147-149,168-170`).
    Toạ độ người chơi phía server là toạ độ gói `-7` cuối cùng (§2.6). Toạ độ quái phía server là điểm sinh: K không có
    code di chuyển quái thường, client chỉ vẽ quái đi lại ±33 px (`tansat-combat.md` §3); với server chính thức đây là
    [SUY LUẬN].
  - Chiêu chưởng (Kamejoko, Masenko, Antomic) **không** bị kiểm tra tầm ở cả ba dòng. Hằng `RANGE_ATTACK_CHIEU_CHUONG`
    (K 200, Z 300) chỉ dùng cho AI boss: hằng này chỉ được tham chiếu trong `Boss.java` ở cả bốn bản (`K/models/boss/Boss.java:579-585`).
- **Khi trượt:** sát thương = 0 (`K/services/SkillService.java:630-632`) nhưng `affterUseSkill` vẫn chạy, nghĩa là **vẫn
  trừ KI, vẫn đóng dấu hồi chiêu, vẫn tính thể lực** (`K:149-157`, `K:711-737`). Server phát `-9` với sát thương 0; client
  hiện chữ "miss" và đặt quái về điểm sinh (`C/net/Controller.java:5546-5551`). Không kick, không cờ nào trong code.
- **Khi đòn trúng:** `playerAttackMob` (`K/services/SkillService.java:613-637`) tính sát thương bằng
  `NPoint.getDameAttack(true)` (công thức ở `external.md` §1.2), phát `54` cho cả khu (`sendPlayerAttackMob`, `K:858-871`),
  rồi `Mob.injured` (§3.3). Chí mạng, dao động ±5 %, né… **đều do server tính**; client chỉ hiện con số trong `-9`/`-12`.
- **Live trên server chính thức:**
  - Gói tới sớm bị bỏ. Gửi đòn sau < 150 ms sau khi thấy đòn trước được trả thì chỉ 34 % được nhận, ≥ 250 ms thì
    66–71 % [CHÍNH THỨC, `farm-strategy.md` §21].
  - `-94` đi khoảng 90 lần mỗi nhóm 150 s ở mọi cách chờ, "không chỉ đi sau gói bị từ chối" [CHÍNH THỨC, §22]; lúc chỉ
    đăng nhập và đổi map cũng có 44 gói trong 226 s, cách nhau trung vị khoảng 5 s [CHÍNH THỨC, `capture.md:156`]. Vậy
    `-94` là gói đồng bộ định kỳ, không phải lời từ chối; đòn được nhận thì có `-3` và HP giảm trong `-9`.
  - Chờ tới `lúc thấy exp của đòn trước + hồi chiêu − 100 ms` nâng tỉ lệ gói được trả từ 65 % lên 90 %
    [CHÍNH THỨC, §22–23].
  - Khoảng 100 ms sau khi gửi, server có thể gửi `-94` với `left = 0`; nếu client tin ngay thì gửi tiếp sau 150 ms và bị bỏ.
    Sàn 500 ms giữa hai gói (như client PC 2.5.2) loại hẳn trường hợp này: đòn phí từ 3,7 xuống 0,3 mỗi phút
    [CHÍNH THỨC, §28].
  - Thời gian gửi → exp dồn thành cụm ở 50–60 ms và 100–110 ms [CHÍNH THỨC, §19.1]; cách hiểu "server xử lý đòn theo
    nhịp 50 ms" là [SUY LUẬN] (chính §19.3 ghi "nếu đúng").
  - Không có bản lậu nào gửi `-94` khi từ chối đòn (bên lậu `-94` chỉ đi lúc đăng nhập và khi nội tại giảm hồi chiêu:
    `K/services/Service.java:1471-1489`, gọi từ `K/server/Controller.java:723` và `K/services/SkillService.java:809`).
    Đây là hành vi riêng của server chính thức.
- **Hàm ý cho mod:**
  - Một gói, một quái, đúng định dạng client gốc (kể cả byte `cdir` cuối). Không bao giờ gửi nhiều id trong một gói `54`.
  - Không ra đòn trước `max(hồi chiêu, 500 ms)` tính từ gói trước; nên chờ theo lúc server xác nhận đòn trước như Tàn sát
    đã làm (`landSeenAt + cd − 100`). Mọi cách chờ đều phải **lâu hơn hoặc bằng** client gốc, không bao giờ sớm hơn.
  - Không nhận `-94 left=0` tới sớm (< 500 ms sau gói) làm mốc ra đòn, và không coi `-94` là "đòn trước bị từ chối".
    Đếm đòn được nhận bằng `-3` khi quái còn sống.
  - Bỏ quái ngay khi nhận `-12`; trước đó dùng `hp` trong `-9` để biết quái còn sống. Đổi mục tiêu không tốn thời gian
    (531 ms qua lần đổi, bằng hai đòn liền, `farm-strategy.md` §21).
  - Chiêu đấm: đứng sao cho khoảng cách thẳng tới **điểm sinh** của quái ≤ 50 px (mức chặt nhất thấy được) và cùng mặt đất
    (`dy` của đòn đấm chỉ 18 px). Một đòn "miss" (`-9` sát thương 0) là dấu hiệu toạ độ mình phía server lệch: dừng ra đòn,
    đi lại gần, không gửi tiếp vì mỗi đòn trượt vẫn mất hồi chiêu.
  - Chiêu chưởng: bên lậu không kiểm tra tầm, nhưng client gốc chỉ bắn khi `|Δx| ≤ dx` và `|Δy| ≤ dy` của skill
    (`tansat-combat.md` §3). Mod giữ đúng hộp đó.
  - Theo dõi thể lực bằng `-68`/`-69`; hết thể lực thì nghỉ, không gửi tiếp.

### 2.3 `-60 PLAYER_ATTACK_PLAYER`: đánh người chơi hoặc boss

- **Client:** cùng hàm `sendPlayerAttack`, nhánh chỉ có Char (`C/net/Service.java:1098-1105`): lặp `int charId`, rồi
  `byte cdir`. Boss và sinh vật sự kiện là Char (id âm), nên đánh boss cũng đi gói này.
- **Server:** K `K/server/Controller.java:474-479` đọc một `int` → `Service.attackPlayer`
  (`K/services/Service.java:1417-1419`) → `useSkill(pl, target, null)`. Z `Z/server/Controller.java:554-559`. N
  `N/server/dispatch/WorldCombatCommandHandler.java:49-50`.
- **Kiểm tra thêm so với đánh quái:**
  - `canAttackPlayer` (`K/services/SkillService.java:836-856`): cả hai còn sống, và một bên có `typePk > 0`, hoặc hai bên
    khác cờ (cờ 8 đánh tất), hoặc đang thách đấu nhau. Boss ở trạng thái tấn công có `typePk = PK_ALL`
    (`K/models/boss/Boss.java:738-741`); ở trạng thái nghỉ thì `NON_PK` và không đánh được.
  - N chặn đánh người cùng bang ở Ngọc rồng sao đen và người **vừa hồi sinh dưới 1,5 s** (`N/services/SkillService.java:101-111`).
  - Né đòn có ở người chơi: `Util.isTrue(tlNeDon, 100)` trả sát thương 0 (`K/models/player/Player.java:802-806`).
    (`external.md` §1.2 ghi chỉ thấy né ở boss; thực ra `Player.injured` cũng có.)
  - Khiên năng lượng: mọi đòn còn 1 sát thương; đòn lớn hơn HP tối đa thì vỡ khiên (`K/models/player/Player.java:810-815`).
- **Hậu quả khi sai:** bỏ trong im lặng, như đánh quái.
- **Live:** sinh vật sự kiện Halloween nhận sát thương cố định mỗi đòn (4 500, chí mạng 10 750), không theo sức đánh
  [CHÍNH THỨC, `event-halloween.md` §1]. K có mẫu tương tự: `MaTroi.injured` luôn trừ 1 HP và đánh trả
  (`K/models/boss/halloween/MaTroi.java:29-38`).
- **Hàm ý cho mod:**
  - Chỉ đánh Char mà client gốc cho đánh (`Char.isMeCanAttackOtherPlayer`, `C/model/Char.java:1743`). Với sự kiện, bắt buộc
    `charID < 0` để không đánh nhầm người bị lây (`event-halloween.md` §2).
  - Boss sự kiện trừ HP cố định: tốc độ hạ chỉ phụ thuộc số đòn được nhận, nên chọn skill hồi nhanh nhất và áp dụng đúng
    các quy tắc nhịp ở §2.2.

### 2.4 `-4 PLAYER_ATTACK_N_P` và `67 PLAYER_ATTACK_P_N`: đánh quái và người trong một gói

- **Client:** `C/net/Service.java:1062-1084`: `byte nMob`, các `byte mobId`, các `int charId`, `byte cdir`. Chỉ đi khi
  `vMob` và `vChar` đều không rỗng, điều mà `Char.setAttack` của client gốc không bao giờ tạo ra (chỉ một trong hai).
- **Server:** **không có handler** trong K (danh sách `case` ở `K/server/Controller.java:52-513`), Z và N.
- **Hàm ý cho mod:** không dùng. Đây là gói client gốc không gửi.

### 2.5 `-45 SKILL_NOT_FOCUS`: skill không cần mục tiêu

- **Client:** `Service.skill_not_focus(byte status)` (`C/net/Service.java:38-51`) chỉ ghi `byte status`. Tuyệt kỹ dùng
  `Service.new_skill_not_focus` (`:1198-1215`): `byte 20, byte templateId, short cx, short cy, byte dir, short x, short y`.
- **Status client gốc gửi** (gọi trong `Char.setSkillPaint`, `C/model/Char.java:1503-1570`):

| status | Skill (template) | Ghi chú |
|---|---|---|
| 0 | Thái dương hạ san (6) | `:1516-1518` |
| 1 / 3 | Tái tạo năng lượng (8): bắt đầu / dừng | `:1523-1531`; 3 cũng gửi khi bị ngắt (`:1646`, `:3005`, `:4701`, `:6632`) |
| 2 | Tái tạo năng lượng: mỗi nhịp hồi KI | `:4585` |
| 4 | Quả cầu kênh khí (10), Makankosappo (11): bắt đầu tụ | `:1504-1510`, `:5044-5067` |
| 6 | Biến hình / biến khỉ (13) | `:1546` |
| 7 | Tự phát nổ (14) | `:1554` |
| 8 | Đẻ trứng (12) | `:1564` |
| 9 | Khiên năng lượng (19) | `:1568` |
| 10 | Huýt sáo (21) | `:1559` |
| 20 | Tuyệt kỹ 24/25/26 | `:2694` |

- **Server:**
  - K: `K/server/Controller.java:336-340` → `Service.useSkillNotFocus` (`K/services/Service.java:1255-1268`). Với status
    khác 20, **byte status bị bỏ qua**: server gọi `useSkill(pl, null, null)` với skill **đang chọn phía server**. Với 20,
    đọc đủ field rồi gọi `SkillService.useSKillNotFocus` (`K/services/SkillService.java:904-990`), hàm này **bỏ gói nếu
    `cx, cy` trong gói khác toạ độ server đang giữ** (`:909-911`).
  - Z: `Z/server/Controller.java:423-427` → `useSkill(player, null, null, msg)`; type 4 đọc gói trong `userSkillSpecial`
    (`Z/services/SkillService.java:147-170`).
  - N: `N/server/dispatch/WorldCombatCommandHandler.java:143-149` đọc status, có kiểm tra không đang giao dịch, rồi
    `useSkill(..., status, msg)`. Nếu status 20 mà template trong gói khác skill đang chọn thì server tự chọn skill đó và
    bỏ lượt (`N/services/SkillService.java:190-192`).
- **Kiểm tra:** như §2.2 bước 2, 4, 5 (khống chế, KI, hồi chiêu). Không có kiểm tra tầm cho người dùng; tầm ảnh hưởng do
  server tính khi áp hiệu ứng (§2.7).
- **Rủi ro thật:** ở K, gửi `-45` khi skill đang chọn phía server là skill đánh (type 1) sẽ đi vào `useSkillAttack` với
  mục tiêu rỗng: **mất KI và hồi chiêu của skill đó mà không trúng ai** [SRC-PRIV, suy từ `K:46-86`].
- **Hàm ý cho mod:**
  - Chỉ gửi `-45` cho đúng các skill ở bảng trên, với đúng status, và chỉ sau khi đã `34` chọn skill đó.
  - Tuyệt kỹ (status 20): `cx, cy` trong gói phải là toạ độ đã gửi bằng `-7` gần nhất (client gốc lấy
    `Char.myCharz().cx/cy`). Không dịch chuyển rồi bắn tuyệt kỹ trong cùng nhịp nếu chưa chắc server đã nhận gói di chuyển.

### 2.6 `-7 PLAYER_MOVE` liên quan tới đánh (đứng chỗ nào, dịch chuyển)

Định dạng và nhịp gói di chuyển đã có ở `external.md` §2.1 và §2.2 mục 8 (`CHECK_MOVE -78`). Phần này chỉ ghi những gì
ảnh hưởng tới chiến đấu.

- **Server lậu:** K tin toạ độ client (`K/models/map/Zone.java:951-975`), bỏ gói khi đang bị khống chế
  (`K/server/Controller.java:258`); N bỏ bước > 500 px chỉ ở Ngọc rồng sao đen
  (`N/server/dispatch/WorldCombatCommandHandler.java:117-141`). Gói `-7` **phá Trói của chính mình** và **dừng tụ khí**
  (`K/models/map/Zone.java:954-959`).
- **Server chính thức:** kéo về bằng `46 RESET_POINT` những bước dài; với TDLT, 0/44 bước ≥ 300 px đứng lại được, bước
  < 200 px thì được [CHÍNH THỨC, `event-halloween.md` §5]. Client nhận ở `C/net/Controller.java:4943-4946`
  (`Char.setResetPoint`, `statusMe = 16`, `C/model/Char.java:5971`). Bên lậu chỉ gửi `46` ở cổng map và mép map
  (`K/models/map/Zone.java:947`, `K/services/Service.java:421-432`).
- **Client gốc tự dịch chuyển** khi server cho auto (`-116` byte 1, TDLT): đặt `cx, cy` bằng toạ độ quái rồi `charMove`
  (`tansat-tdlt-drops.md` §1). Client PC 2.5.2 cũng vậy (`v252.md` §6 mục 5).
- **Hàm ý cho mod:**
  - Có TDLT: dịch chuyển như client gốc, nhưng từng bước ≤ 150–200 px, đặt lên mặt đất; không dịch chuyển khi đang bị kéo
    về (`statusMe 16`) và 2 s sau đó (đã làm trong `FarmEngine`).
  - Không có TDLT: đi bộ với tốc chạy server cấp, như client gốc.
  - Trói người/boss: sau khi trói, đứng yên; một gói `-7` hay một skill khác sẽ thả mục tiêu (§2.7).

### 2.7 Skill hiệu ứng: TDHS, Trói, Thôi miên, DCTT, Socola, Khiên, Biến khỉ, Tự phát nổ, Quả cầu

Tất cả do server quyết định mục tiêu và thời gian; client chỉ gửi kích hoạt và hiện hiệu ứng.

| Skill | Gói client | Server lậu (K) | Ghi chú cho mod |
|---|---|---|---|
| Thái dương hạ san (6) | `-45` 0 | Choáng mọi quái trong `120 + 30·cấp` px và người chơi đánh được (`K/services/SkillService.java:296-345`, tầm ở `K/utils/SkillUtil.java:134-136`), thời gian `(cấp + 2)` s (`:108-110`). Đồ Thiên Xin Hằng tăng thời gian. Quái đang choáng **không đánh người** (`K/models/mob/Mob.java:163`). | Tầm 150→330 px **khớp đúng** `dx` của dữ liệu client (`tansat-combat.md` §2). Server trả `-45` sub 0 với danh sách quái và người bị choáng; client đánh dấu `isFreez` và số giây (`C/net/Controller.java:3794-3854`). Dùng làm "đóng băng" an toàn khi đứng giữa đám quái. |
| Trói (23) | `54`/`-60` có mục tiêu | Giữ mục tiêu `cấp × 5` s (`K/services/SkillService.java:270-285`, `K/utils/SkillUtil.java:121-124`); không trói được người đang tụ Quả cầu/Makankosappo/Tự nổ. Người trói dùng skill khác hoặc di chuyển thì trói bị huỷ (`K:63-65`, `K/models/map/Zone.java:957-959`). Đòn đánh vào người đang bị trói luôn chí mạng (`K:568-570`). | Client gốc không cho bắn Trói khi mục tiêu hoặc mình đang bị giữ (`C/model/Char.java:1455-1469`). Hiệu ứng tới qua `-124 HOLD` id 32 (`C/net/Controller2.java:258-283`). |
| Thôi miên (22), DCTT (20), Socola (18) | `54`/`-60` | Thôi miên `(cấp+4)` s; DCTT đặt mình tới chỗ mục tiêu bằng `setPos`, làm mù `(cấp+1)×0,5` s và đòn sau chắc chắn chí mạng (`K:236-276`); Socola cố định. Nội tại tăng sát thương đòn kế tiếp (`affterUseSkill`, `K:711-737`). | DCTT do **server** đổi toạ độ của mình; mod không tự gửi `-7` theo. |
| Khiên năng lượng (19) | `-45` 9 | Thời gian `(cấp+2) × 5` s, icon 3784 (`K:371-376`, `K/utils/SkillUtil.java:116-119`); đòn vào mình còn 1 (§2.3). | Hiệu ứng qua `-124` id 33 (`C/net/Controller2.java:285-295`). |
| Biến khỉ (13) | `-45` 6 | Đặt trạng thái khỉ (`K:355-370`); khi khỉ, `crit = 110`, tức mọi đòn chí mạng (`K/models/player/NPoint.java:963-964`); thời gian `(cấp+5) × 10` s (`K/utils/SkillUtil.java:100-102`). | Client không cho biến khi đang là khỉ (`C/model/Char.java:1536-1539`). |
| Tự phát nổ (14) | `-45` 7 | Lần 1 chuẩn bị 2 s; lần 2 sau ≥ 1,5 s thì nổ, sát thương = HP tối đa lên mọi quái trong `400 + 30·cấp` px và người đánh được, rồi chết (`K:420-468`). Lần 2 tới sớm hơn 1,5 s thì mất hồi chiêu mà không nổ (`K:425-429`). | Chỉ dùng như client gốc (một lần bấm, client tự gửi tiếp). |
| Quả cầu kênh khí (10), Makankosappo (11) | `-45` 4 rồi gói đánh | Lần 1 tụ (4 s / 3 s, phát `-45` sub 4), lần 2 ném; Quả cầu lan ra quái quanh mục tiêu (`K:160-217`). | Mọi AoE thật có hồi chiêu ≥ 80 s (`tansat-combat.md` §2): chỉ là đòn mở màn hiếm. |
| Kaioken (9) | gói đánh | Trừ 10 % HP mỗi đòn; không đủ HP thì không đánh (`K:121-129`, `K:672-677`). Ở K có lỗi trừ HP theo `mp` (`K:126`), N đã sửa (`N/services/SkillService.java:693-704`). | Chỉ dùng khi HP còn dư nhiều. |

## 3. Quái: vòng đời, đánh trả, exp, đồ rơi, nhặt

### 3.1 Quái đánh người

- **Server lậu:** quái còn sống, không bị khống chế và không phải Mộc nhân thì mỗi **2 s** đánh người gần nhất trong
  **100 px** (`K/models/mob/Mob.java:156`, `:162-173`, `:186-204`; `Z/models/mob/Mob.java:269-302`, `:362-382`;
  N cũng 100 px, `N/mob/Mob.java:375-380`). Người tàng hình, đệ tử mini, người đang có vệ tinh phòng thủ bị bỏ qua.
  Sát thương `dame ± dame/100`; bùa Da trâu chia đôi (`K/services/MobService.java:112-118`).
- **Siêu quái** (Z): sát thương = 10 % HP tối đa của người bị đánh (`Z/models/mob/Mob.java:390-392`). N không cho siêu quái
  đánh ở map thường (`N/mob/Mob.java:366`).
- **Client:** `-11 NPC_ATTACK_ME` (`C/net/Controller.java:5448-5481`) và `-10 NPC_ATTACK_PLAYER` (`:5482-5513`).
- **Live:** đứng sẵn ở điểm hồi sinh trong khu nhiều quái có thể chết sau 80 s nếu không hồi máu
  [CHÍNH THỨC, `farm-strategy.md` §10.5]; "chạm trước" nhiều quái làm chúng cùng đánh lại, chết mỗi đoạn [§20].
- **Hàm ý cho mod:** giữ một mục tiêu tới khi chết khi đứng một mình; quái bị chạm sẽ đánh trả theo nhịp 2 s nếu mình trong
  100 px. TDHS là cách client gốc có để làm cả đám đứng im (§2.7).

### 3.2 Chết, hồi sinh, siêu quái, hồi máu

- **Chết:** `Mob.injured` thấy `hp <= 0` thì phát `-12` cho cả khu, gọi rơi đồ, cộng nhiệm vụ, ghi `lastTimeDie`
  (`K/models/mob/Mob.java:94-99`; `Z/models/mob/Mob.java:145-165`).
- **Hồi sinh:**
  - K: map thường/offline/sao đen sau 2 s, Doanh trại 10 s, Con đường rắn độc không hồi (`K/models/mob/Mob.java:141-153`).
    Gói `-13` ghi `levelBoss = 0` cố định (`K/services/MobService.java:149-167`).
  - Z: 2 s ở map thường, kèm tung siêu quái 1/150 (`Z/models/mob/Mob.java:255-262`, `:427-431`); gói `-13` ghi `lvMob`
    (`:439-450`).
  - N: thời gian theo cấu hình từng mẫu quái (`N/mob/Mob.java:327-330`,
    `N/admin/AdminSpawnConfigService.java:179-185`); siêu quái có HP ×10 (`N/mob/Mob.java:513-514`).
  - **Server chính thức: trung vị 5,6 s, 50 % nằm trong 5,3–5,9 s**, không theo nhịp 1 s hay 5 s
    [CHÍNH THỨC, `farm-strategy.md` §19.1].
  - **Đo lại 2026-11-05** (Vũ trụ 4, map 6, lượt T12, 167 lần hồi, từ `-12` tới `-13` ở client): min 4 760, p5 4 923,
    p25 5 429, trung vị 5 616, p75 5 824, p95 6 087, p99 7 088 ms; 84 % trong 5 000–6 000, 98 % ≤ 6 200. Thời điểm hồi
    mod 1 000 ms phân bố đều ở mọi khu. Khớp map 94 (Vũ trụ 15). [CHÍNH THỨC]
  - **Cơ chế khả dĩ nhất** [SRC-PRIV, suy luận cho server chính thức]: dòng girlkun (nhiều repo trên GitHub, ví dụ
    `com/girlkun/models/mob/Mob.java` `update()`: `Util.canDoWithTime(lastTimeDie, 5000)` rồi `hoiSinh()`), `Mob.update`
    chạy trong vòng `Map` mỗi khoảng 1 000 ms (`Thread.sleep(1000 - timeDo)`). Tức quái hồi ở nhịp vòng đầu tiên sau 5 s:
    5–6 s, đúng khoảng đo được; vòng có `timeDo` thay đổi nên pha trôi dần, khớp pha phân bố đều. Server chính thức đóng
    mã, nên con số "5 000 ms + vòng 1 s" là suy luận từ mã lậu cùng dòng và số đo, chưa đọc được trực tiếp. Map Cold
    2–3 s (người dùng báo) chưa đo; dòng N cho mỗi mẫu quái một thời gian riêng, nên map khác có thể khác. Siêu quái khoảng 7 % số lần hồi sinh [CHÍNH THỨC, `farm-strategy.md` §15].
- **Hồi máu quái** (chỉ N): mỗi 30 s cộng 10 % HP, phát `-9` với sát thương = 1; nếu đã đầy thì gửi lại `-13`
  (`N/mob/Mob.java:331-339`, `:537-555`). Client bỏ qua chữ bay khi sát thương = 1 (`C/net/Controller.java:5531-5533`),
  khớp với cách server dùng giá trị 1 làm dấu "hồi máu".
- **Client:** `-12` (`C/net/Controller.java:5407-5447`) gọi `startDie` ngay; `-13` (`:5384-5406`) đặt lại toạ độ điểm sinh,
  `status = 5`, `levelBoss`; `-75 NPC_BOSS` (`:5324-5342`) báo một quái thành siêu quái giữa chừng (bản ghi thật có
  28 lần `-75` trong 226 s, `capture.md:158`).
- **Hàm ý cho mod:**
  - Đếm một lần hồi sinh chỉ khi có `-12` trước `-13` (ở N, `-13` cũng đi khi quái đầy máu).
  - Không đoán trước giờ hồi sinh để bắn sớm: độ lệch 0,4 s lớn hơn hồi chiêu (`farm-strategy.md` §19.2).
  - Đứng sẵn ở điểm sinh rồi bắn ngay khi nhận `-13` là đúng cách client gốc (client gốc cũng ra đòn khi thấy quái).

### 3.3 Exp, tiềm năng, chia sát thương, đòn cuối

- **Tiềm năng giảm theo sức mạnh (2026-11-05, người dùng hỏi: 2 nhân vật trên 40 tỷ ở Rừng băng):**
  - Số đo của người dùng (dashboard, Vũ trụ 15): Rừng băng 2 700–3 900 TN mỗi đòn trúng (2 nhân vật trên 40 tỷ), Đảo
    Balê 37 600–51 000 TN mỗi đòn (3 nhân vật khác): khoảng 10 lần. [CHÍNH THỨC, đo]
  - Cộng đồng: "sau 40 tỉ, tiềm năng từ quái giảm mạnh, khoảng mười lần (100k còn 10k); tiềm năng nhiệm vụ không giảm"
    (diễn đàn ngocrongonline.com, thread "về lên 40 tỉ tnsm bị giảm", khoảng 5 năm trước). Thay đổi 18/03/2015: mỗi cấp
    nhân vật vượt cấp quái giảm 15 % sức mạnh nhận (hơn 5 cấp thì gần 99 %). [CỘNG ĐỒNG, chưa kiểm]
  - Mã lậu dòng girlkun (`Mob.getTiemNangForPlayer`, `NPoint.calSucManhTiemNang`, `calSubTNSM`) [SRC-PRIV]: TN = % HP
    quái bị đòn lấy × TN tối đa của quái; mỗi cấp nhân vật hơn cấp quái −10 % (kém thì +10 %); bùa, cờ, danh hiệu,
    vật phẩm x2/x5/x7/x10 cộng thêm; sức mạnh ≥ 60 tỷ −50 %, ≥ 200 tỷ −60 %, ≥ 250 tỷ −70 % rồi thêm các nấc ≥ 200–590 tỷ;
    map băng (`isMapbang`) chia 10 000. Số và mốc là của server lậu, không phải server chính thức.
  - Hàm ý cho mod: với nhân vật trên mốc, TN/giờ = đòn trúng/giờ × TN mỗi đòn mà TN mỗi đòn đã bị server cắt, nên mod
    chỉ còn tăng được số đòn trúng (ít đổi khu, ít đứng chờ) và việc dùng vật phẩm/bùa tăng TN là do người chơi chọn.

- **Công thức:** đã có ở `external.md` §1.3 (`K/models/mob/Mob.java:107-139`). Z giảm 10 % mỗi cấp chênh thay vì 15 %
  (`Z/models/mob/Mob.java:186-192`) và nhân 4 ở một số map (`:205-207`).
- **Mỗi đòn trúng cộng exp ngay**, theo sát thương đã cắt bằng HP còn lại (`K:82-84`, `:103-105`). Quái đầy máu không
  chết trong một đòn (`K:86-88`); Mộc nhân tối đa 10 sát thương (`K:89-91`).
- **Đệ tử:** exp của đệ tử cũng cộng cho sư phụ (qua `calSubTNSM`) (`K/services/Service.java:871-884`).
- **Bang:** mọi thành viên bang **cùng khu** nhận tiềm năng bằng đúng số đó (`K/services/Service.java:902-905`,
  `K/models/clan/Clan.java:154-162`). PRIV-A (`tansat-tdlt-drops.md` §5) giới hạn trong 500 px.
- **Không có chia sát thương cho quái thường:** người ra đòn cuối nhận đồ rơi, mọi người nhận exp theo đòn của mình.
  "Top sát thương" chỉ thấy ở vài boss (K `FutureBoss.topDame`, `K/models/boss/FutureBoss.java:18-48`, chỉ hiện bảng xếp
  hạng). N có `damageMap` trong `Mob` nhưng không dùng (`N/mob/Mob.java:61`).
- **Live:** exp ≈ 1,155 × sát thương của đòn, đòn không trúng quái còn sống không có exp [CHÍNH THỨC, `farm-strategy.md`
  §10.1]; exp mỗi đòn bão hoà quanh một mức, có đòn thưởng ngẫu nhiên gấp 5 [§19.1, §27].
- **Loại của `-3` không cho biết ai gây ra:** client chỉ dùng byte loại để chọn chỉ số tăng (0 sức mạnh, 1 tiềm năng,
  2 cả hai; `C/net/Controller.java:5706-5726`). Server chính thức gửi loại 2 cho đòn của chính mình (45 phút ở Vũ trụ 15:
  0 exp loại 0, 57,5 M tiềm năng đều loại 2) [CHÍNH THỨC, `control-manager/research/bench-2026-11-02.md` lượt D1]. Exp của
  đệ, trứng, bang cũng tới bằng `-3`, nên đòn của mình là `-3` bất kỳ loại trùng (≤ 100 ms, trước hay sau) lúc HP mục
  tiêu vừa đánh giảm (`-9`, hoặc `-12` cho đòn hạ; boss: HP của char). Ghi chú cũ "loại 0 là đòn của mình" là sai.
- **Hàm ý cho mod:** thước đo là số đòn được trả (`-3 PLAYER_UP_EXP` trùng lúc HP mục tiêu giảm, `C/net/Controller.java:5689`). Mọi thứ làm đòn tới
  sau khi quái chết là mất trắng: bỏ quái ngay khi `-12`.

### 3.4 Đồ rơi và quyền sở hữu

- **Sinh đồ:** khi quái chết, server tạo đồ rồi ghi vào `-12` (`K/services/MobService.java:57-110`), mỗi món có
  `ownerId` = id người ra đòn cuối (`K/services/RewardService.java:63`, `:88`). Đồ nhiệm vụ cũng gắn người hạ
  (`K/services/MobService.java:220-250`).
- **Đệ tử hạ quái thì đồ thuộc sư phụ:** id đệ tử là `−id sư phụ` (`K/services/PetService.java:312`) và `ItemMap` lưu
  `Math.abs(playerId)` (`K/models/map/ItemMap.java:49`) [SRC-PRIV, suy từ hai dòng trên]. Bùa Thu hút của sư phụ cũng hút
  đồ do đệ hạ (`K/services/MobService.java:83-90`).
- **Thời gian giữ riêng / biến mất:**

| Bản | Chỉ chủ nhặt | Biến mất | Nguồn |
|---|---|---|---|
| K | 15 s | 30 s (trừ map nhà 21–23 và item 78) | `K/models/map/ItemMap.java:95-103` |
| Z, H | 15 s | 20 s | `Z/models/map/ItemMap.java:104-112`, `H/models/map/ItemMap.java:100-107` |
| N | 45 s | 50 s (vệ tinh 30 phút) | `N/map/ItemMap.java:111-121` |
| PRIV-A | 30 s | 60 s | `tansat-tdlt-drops.md` §4 |
| Chính thức | chưa đo | chưa đo | `farm-strategy.md` §1.3 ghi 15–45 s theo lậu |

- **Client không được báo** khi đồ thành đồ chung: `playerId` trong `vItemMap` giữ nguyên id chủ cũ
  (`C/net/Controller.java:5433-5438`). Biến mất thì nhận `-21 ITEMMAP_REMOVE` (`:4480`).
- **Hàm ý cho mod:** nhặt đồ của mình trước tiên, trong vài giây đầu. Đồ của người khác thì không nhặt (không biết lúc nào
  nó thành đồ chung; nhặt hụt vẫn tiêu một lượt nhặt 1 s phía server, §3.5).

### 3.5 `-20 ITEMMAP_MYPICK`: nhặt đồ

- **Client:** `Service.pickItem(int itemMapId)` (`C/net/Service.java:735-756`), ghi `short itemMapId`. Client gốc chỉ gửi
  khi `|Δx| ≤ 40 && |Δy| < 40` (`tansat-combat.md` §6).
- **Server:**
  - K: `K/server/Controller.java:487-492` (bỏ nếu đã chết) → `ItemMapService.pickItem` **bỏ trong im lặng nếu lần nhặt
    trước chưa quá 1 000 ms** (`K/services/ItemMapService.java:23-34`) → `Zone.pickItem` kiểm chủ (`playerId == id` hoặc
    `-1`), đồ trùng, túi đầy (`K/models/map/Zone.java:362-420`).
  - Z: `Z/server/Controller.java:567-572` → `Z/services/ItemMapService.java:21-31`, cùng giới hạn 1 000 ms (trừ khi
    do bùa Thu hút).
  - N: `N/server/dispatch/WorldCombatCommandHandler.java:51-56`.
  - Không bản nào kiểm khoảng cách.
- **Trả lời:** `-20` gửi lại cho người nhặt (`C/net/Controller.java:4490-4551`); người khác nhận `-19`
  (`:4552-4572`). Đồ của người khác: K không trả gì, chỉ bỏ qua.
- **Hàm ý cho mod:**
  - Đi tới trong hộp 40 px rồi mới gửi, như client gốc.
  - **Các lần nhặt cách nhau ≥ 1 s.** Vòng thử 400 ms của AutoPick cũ (`tansat-combat.md` §6) nằm ngoài giới hạn này:
    server so với lần nhặt **được nhận** gần nhất bằng `>`, nên thử mỗi 400 ms thì chỉ các lần ở 0, 1 200, 2 400 ms… được
    nhận, 2/3 số gói bị bỏ ở bản lậu; và đó là nhịp client gốc không có.
  - Đồ "Đùi gà nướng" ở nhà có `itemMapID = −1` và nhặt bằng `pickItem(-1)` vẫn được [CHÍNH THỨC,
    `event-halloween.md` §5.1]; K giữ món 74 không bị đánh dấu đã nhặt (`K/models/map/Zone.java:400-402`).

## 4. Đệ tử

### 4.1 `-107 PET_INFO`: xem thông tin đệ

- **Client:** `Service.petInfo()` (`C/net/Service.java:685-697`), không có field. Client gốc chỉ gọi khi mở bảng đệ tử
  (`C/ui/Panel.java:1082`). Đọc trả lời ở `C/net/Controller.java:2214-2300`.
- **Server:** K `K/server/Controller.java:176-180` → `Service.showInfoPet` (`K/services/Service.java:1528`), hàm này
  **huỷ giao dịch đang mở** (`:1529`) rồi gửi toàn bộ thông tin đệ (khoảng 187 byte mỗi lần ở bản ghi thật). Z
  `Z/server/Controller.java:222-226`. Không rate limit.
- **Live:** mod cũ hỏi `-107` mỗi 868 ms, chiếm phần lớn gói client gửi [CHÍNH THỨC, `capture.md:62,118`].
- **Hàm ý cho mod:** không hỏi định kỳ; chỉ gửi `-107` khi người dùng mở bảng, như client gốc.
  - Khi đệ ở cùng map, nó là một Char trong `vCharInMap` nên vị trí và một phần trạng thái thấy được qua gói map
    [SUY LUẬN, chưa kiểm từng field]. Thể lực đệ thì không được phát; khi đệ về nhà thì nó ở map khác.
  - Tín hiệu có sẵn của client gốc: đệ chat "Sư phụ ơi cho con đậu thần" khi hết KI/thể lực, tối đa 10 s một lần
    (`K/models/player/Pet.java:438-447`). Mod có thể cho đệ ăn đậu khi thấy câu chat đó, không cần hỏi `-107`.

### 4.2 `-108 PET_STATUS`: đổi trạng thái đệ

- **Client:** `Service.petStatus(byte status)` (`C/net/Service.java:986-998`). Client gốc gửi khi chọn trong bảng đệ
  (`C/ui/Panel.java:3703`) và status 5 từ một hộp thoại (`C/screen/GameScr.java:1985-1987`).
- **Server:** K `K/server/Controller.java:181-185` → `Pet.changeStatus` (`K/models/player/Pet.java:73-91`). Status: 0 đi
  theo, 1 bảo vệ, 2 tấn công, 3 về nhà, 4 hợp thể, 5 hợp thể vĩnh viễn (`:33-38`). Từ chối với "Không thể thực hiện" khi đệ
  đang về nhà, đang hợp thể, đệ chết mà xin hợp thể, hoặc ở map 128 (`:74-77`). Hợp thể lại phải chờ 5 s sau khi tách
  (`:56`, `:195-214`).
- **AI đệ tử phía server** (`K/models/player/Pet.java:291-436`):
  - **Bảo vệ và Tấn công chạy cùng một đoạn code ở K:** tìm quái còn sống gần nhất trong 200 px của đệ (`:798-812`), đấm khi
    ≤ 50 px (dịch tới cạnh quái), chưởng khi xa hơn (`:313-389`). Z cũng vậy với tầm 300/100 px
    (`Z/models/player/Pet.java:20-21`, `:283-330`). N tách ra: Bảo vệ đánh người đang đánh sư phụ
    (`N/player/Pet.java:347-365`).
  - Đệ chết tự hồi sinh sau 50 s (K `:296-301`, Z `Z/models/player/Pet.java:259`); N mặc định 120 s
    (`N/player/Pet.java:315`).
  - Hết KI hoặc thể lực: chat "Sư phụ ơi cho con đậu thần", tối đa 10 s một lần; có bùa Đệ tử Mabu thì tự ăn đậu từ túi sư
    phụ (`K:438-447`). Thể lực đệ trừ 1 mỗi 2 đòn, mỗi 5 đòn khi có bùa Đệ tử (`K/services/SkillService.java:90-100`).
  - Đệ dùng cùng `SkillService.useSkill` với người chơi, nên chịu cùng kiểm tra hồi chiêu, KI, tầm.
- **Live:** ở cả hai chế độ đệ vẫn đánh quái; Bảo vệ không làm đệ đứng yên [CHÍNH THỨC, `farm-strategy.md` §24]. Đệ đánh
  cùng quái làm 105/344 gói của mình tới khi quái đã chết [§21].
- **Hàm ý cho mod:**
  - Đổi trạng thái đệ là thao tác người chơi tự làm; mod chỉ gửi khi người dùng chọn (setting), không bật tắt liên tục.
  - Đệ đánh cùng quái làm quái chết sớm hơn dự tính: dự đoán HP còn lại phải tính cả sát thương đệ (thấy qua `-9` không kèm
    exp của mình). Đồ đệ hạ vẫn thuộc mình (§3.4), nhưng **quest giết quái thì không tính** (§7).

## 5. Đậu thần, TDLT

### 5.1 `-34 MAGIC_TREE` và `22 MENU`: cây đậu, thu hoạch

- **Client:**
  - `Service.magicTree(byte type)` (`C/net/Service.java:190-199`): type 1 mở menu cây (khi chạm cây,
    `C/model/MagicTree.java:88-91`), type 2 xin trạng thái cây (khi vào map nhà, `C/net/Controller.java:1083`).
  - `Service.requestMagicTree` (`C/net/Service.java:957-970`) luôn gửi type 2, gọi khi bộ đếm hạt về 0
    (`C/model/MagicTree.java:111-121`).
  - Chọn dòng trong menu cây: `Service.menu(4, chỉSốDòng, 0)` (`C/GameCanvas.java:486-488`), tức cmd `22 MENU` với
    `byte npcId = 4, byte menuId, byte optionId` (`C/net/Service.java:1217-1231`).
- **Server:**
  - `-34`: K `K/server/Controller.java:130-141` → `MagicTree.openMenuTree` (`K/models/npc/specialnpc/MagicTree.java:132-158`)
    hoặc `loadMagicTree` (`:100-130`). Z giống (`Z/server/Controller.java:180-191`).
  - `22`: K `K/server/Controller.java:323-328` **đọc bỏ byte đầu, lấy byte thứ hai làm lựa chọn**, gọi
    `DauThan.confirmMenu` (`K/models/npc/NpcForge/DauThan.java:29-75`). N `N/server/dispatch/WorldCombatCommandHandler.java:34-38`.
- **Kiểm tra:**
  - Cây đậu chỉ dùng ở map nhà 21–23, không kiểm khoảng cách (`K/models/npc/Npc.java:220-229`). NPC khác phải đứng trong
    **60 px** (`:230-237`).
  - Ý nghĩa của lựa chọn phụ thuộc menu server đặt ở lần mở cây gần nhất (`iDMark.getIndexMenu`, đặt ở
    `MagicTree.java:143-149`). Thu hoạch là dòng 0 trong cả hai menu (cây đầy / chưa đầy). Dòng 1, 2 là nâng cấp và kết hạt
    nhanh **tốn ngọc**.
  - Hạt: tối đa `(cấp − 1) × 2 + 5`, mỗi hạt `cấp × 60` s (`K/models/npc/specialnpc/MagicTree.java:233-239`).
- **Hàm ý cho mod:** luôn mở menu (`-34` type 1) rồi mới gửi `22` chọn dòng 0, đúng thứ tự client gốc. Gửi `22` khi chưa
  mở menu sẽ được hiểu theo menu cũ phía server, có thể là nâng cấp hoặc kết hạt nhanh tốn ngọc.

### 5.2 Ăn đậu: `-43 USE_ITEM`

- **Client:**
  - Writer: `Service.useItem(byte type, byte where, byte index, short template)` (`C/net/Service.java:906-926`). Thứ tự
    field: `byte type, byte where, byte index`, và **chỉ khi `index == -1`** thì thêm `short template`. Không gửi gì khi
    nhân vật đang chết (`statusMe == 14`, `:907`).
  - Ăn đậu: `GameScr.doUseHP` (`C/screen/GameScr.java:1471-1485`) chặn hồi chiêu **10 s** (`lastUsePotion`), không ăn khi
    bị hoá đá, mù, trói; rồi `Char.useBeanFromBag` (`C/model/Char.java:4681-4693`) tìm hạt type 6 trong túi và gửi
    `useItem(0, 1, -1, templateId)` (`:4688`). Auto của client gốc ăn đậu khi HP hoặc KI ≤ 20 % (`tansat-tdlt-drops.md` §1).
  - Bật/tắt TDLT (item 521) và mọi item dùng được khác cũng đi cmd này, với `index` là ô trong túi.
- **Server:**
  - K `K/server/Controller.java:392-396` → `UseItem.doItem` (`K/services/func/UseItem.java:107-…`): **huỷ giao dịch đang
    mở** (`:108`), đọc `type, where, index` (`:111-113`). `index != -1` thì lấy item ở ô `index` của túi (kiểm trong giới
    hạn, `:117-119`); `index == -1` thì **không đọc template mà ăn hạt type 6 đầu tiên trong túi** (`:155-157` →
    `K/services/InventoryService.java:916-955`). Nhánh dùng item type 6 theo ô ở `K/services/func/UseItem.java:241-243`.
  - **Không có hồi chiêu phía server** cho đậu. Ăn đậu cũng hồi HP/KI và **thể lực** cho đệ đang ở cùng khu
    (`K/services/InventoryService.java:941-951`).
- **Hàm ý cho mod:**
  - Ăn đậu bằng đúng đường client gốc (`useBeanFromBag`), để các field và chỉ số ô khớp túi đồ phía server.
  - Hồi chiêu 10 s là của client gốc; mod giữ đúng 10 s, không ăn nhanh hơn chỉ vì server lậu không chặn.
  - Dùng item khác theo ô thì đọc ô từ túi mới nhất server gửi, vì lệch ô là dùng nhầm item.

### 5.3 `-114 REQUEST_PEAN`: xin đậu (auto của client gốc)

- **Client:** `Service.requestPean()` (`C/net/Service.java:252-264`), không field. Auto của client gốc gửi khi túi hết đậu,
  khoảng 12 s một lần (`C/screen/GameScr.java:4673`, `tansat-tdlt-drops.md` §1).
- **Server:** K **không có handler**; N coi là no-op (`N/server/dispatch/WorldCombatCommandHandler.java:72-74`). Z không có.
  Server chính thức xử lý thế nào: **chưa biết**.
- **Hàm ý cho mod:** chỉ gửi theo đúng điều kiện và nhịp của auto client gốc (khi đang auto và túi hết đậu).

### 5.4 `-51 CLAN_MESSAGE` type 1 và `-54 CLAN_DONATE`: xin đậu, cho đậu trong bang

- **Client:** `Service.clanMessage(int type, String text, int clanID)` (`C/net/Service.java:1640-1661`): type 0 ghi thêm
  `UTF text`, type 1 (xin đậu) **không có field**, type 2 ghi `int clanID`. Gọi type 1 ở `C/ui/Panel.java:3302`.
  `Service.clanDonate(int id)` (`C/net/Service.java:1297-1310`) ghi `int id` của tin xin đậu, gọi ở `C/ui/Panel.java:3406`,
  `:5560`.
- **Server:**
  - Xin: `K/services/ClanService.java:160-176` → `askForPea` (`:402-423`): **5 phút một lần** cho mỗi thành viên, mỗi tin
    nhận tối đa **5** lần cho. Sai nhịp thì báo "Bạn chỉ có thể xin đậu 5 phút 1 lần."
  - Cho: `clanDonate` (`K/services/ClanService.java:180-215`): lấy một hạt từ **rương** (`getPeaBox`) của người cho, đưa vào
    túi người nhận đang online.
  - Z: `Z/server/Controller.java:433-442`; ở Z, `case -54` **thiếu `break`** và rơi xuống `-43 USE_ITEM`
    (`Z/server/Controller.java:438-491`), lỗi riêng của bản này.
- **Hàm ý cho mod:** xin tối đa 5 phút một lần; cho đậu thì cần đậu trong rương; mỗi lần bấm cho một hạt như client gốc.

### 5.5 TDLT (`-116 AUTOPLAY`)

Đã mô tả kỹ ở `tansat-tdlt-drops.md` §1 và `v252.md` §3, §6. Bổ sung từ server lậu:

- Dùng item 521 bật/tắt (`K/services/func/UseItem.java:354-356`, `:2199-2205`); server gửi `-116` byte 1/0
  (`K/services/ItemTimeService.java:137-146`). Thoát game thì server tự tắt và trả thời gian về item
  (`K/server/Client.java:144-149`).
- **Không bản lậu nào dùng cờ TDLT để cho phép hay chặn gói đánh, gói di chuyển** (`isUseTDLT` chỉ có ở `UseItem`,
  `ItemTimeService`, `Client`, DAO). Đánh khi không có TDLT vẫn được nhận như thường.
- **Hàm ý cho mod:** quy tắc dự án: có TDLT thì dịch chuyển như auto client gốc, không có thì đi bộ (CLAUDE.md nguyên tắc 3).
  Lý do là để không lộ mod (client gốc không có TDLT không bao giờ dịch chuyển), không phải vì server chặn.

## 6. Chết, hồi sinh, về nhà

### 6.1 `-16 ME_LIVE`: hồi sinh tại chỗ

- **Client:** `Service.wakeUpFromDead()` (`C/net/Service.java:864-876`), không field. Client gốc gửi từ menu khi chết
  (`C/screen/GameScr.java:1835`, `:1979-1981`).
- **Server:**
  - K: `K/server/Controller.java:509-513` → `PlayerService.hoiSinh` (`K/services/PlayerService.java:226-261`): phải đang
    chết; map Mabu 14h cấm; Ngọc rồng sao đen/Mabu tốn vàng; còn lại **cần `gem > 1`**, tức ít nhất 2 ngọc xanh, trừ 1.
  - Z: `Z/server/Controller.java:587-590` (thiếu `break`, rơi vào `default` nên vô hại).
  - N: chặn ở Đại hội võ thuật (`N/server/dispatch/WorldCombatCommandHandler.java:62-66`) và **chặn hai lần hồi sinh cách
    nhau dưới 1,5 s** (`N/services/PlayerService.java:295-297`).
- **S→C:** `-16` (`C/net/Controller.java:5373-5383`) bỏ khoá di chuyển, `meDead = false`.
- **Hàm ý cho mod:** chỉ gửi khi đang chết và đủ ngọc; sau khi gửi, chờ `-16` từ server rồi mới gửi lại. Tính năng tự hồi
  sinh của mod hiện thử lại mỗi 20 tick khi còn chết (`C/mod/TaiptMod.java:189-191`), nhanh hơn người bấm menu.

### 6.2 `-15 ME_BACK`: về nhà

- **Client:** `Service.returnTownFromDead()` (`C/net/Service.java:1850-1862`), không field. Client gốc chỉ gửi từ menu khi
  chết (`C/screen/GameScr.java:1834`, `:1976-1978`).
- **Server:** K `K/server/Controller.java:502-508` đưa về map `21 + gender` bằng tàu; Z `Z/server/Controller.java:582-586`;
  N về map 114 nếu đang ở map Mabu (`N/server/dispatch/WorldCombatCommandHandler.java:57-61`). **Không bản nào kiểm tra
  người chơi đã chết.**
- **Hàm ý cho mod:** chỉ gửi khi đã chết, như client gốc. Mod hiện đã gate bằng `TaiptMod.isMeDead()`
  (`C/mod/auto/GoBack.java:30-38`, `C/mod/auto/LockPlayer.java:44-47`). Dùng `-15` làm "dịch chuyển về nhà" khi còn sống
  là gói client gốc không bao giờ gửi.
- **Ở nhà:** nhặt "Đùi gà nướng" (item 74) hồi đầy HP và KI [CHÍNH THỨC, `event-halloween.md` §5.1].

## 7. Nhiệm vụ, bang, tổ đội

- **Nhiệm vụ giết quái:** `TaskService.checkDoneTaskKillMob` (`K/services/TaskService.java:472-…`) gọi khi quái chết với
  người ra đòn cuối (`K/models/mob/Mob.java:97-98`). **Bỏ qua nếu là đệ tử hoặc boss** (`K:473`). Nhiệm vụ bang (ví dụ
  14–15) cần ít nhất **2** thành viên bang cùng khu (`NMEMBER_DO_TASK_TOGETHER = 2`, `K/services/TaskService.java:37`,
  `:496-512`).
- **S→C:** `40 TASK_GET`, `41 TASK_NEXT`, `43 TASK_UPDATE` (`C/net/Controller.java:4878`, `:4920`, `:4928`); server lậu gửi
  ở `K/services/TaskService.java:98`, `:131-146`.
- **Bang và exp:** thành viên cùng khu nhận tiềm năng (§3.3). Đây là phần thưởng thụ động, không cần gói nào.
- **Tổ đội:** K không có handler `-58 CLAN_PARTY` hay gói tổ đội nào trong `Controller` (danh sách `case`,
  `K/server/Controller.java:52-513`). Không tìm thấy luật chia exp theo tổ đội ở các bản đã đọc.
- **Hàm ý cho mod:** khi làm nhiệm vụ giết quái, nhân vật phải tự ra đòn cuối; tắt hoặc để đệ ở chế độ không tranh quái.
  Nhiệm vụ bang cần đồng đội cùng khu, mod không giả được.

## 8. Boss và sinh vật sự kiện

Boss không có gói riêng từ client: đánh boss là `-60` (§2.3), đi tìm boss là đổi map/đổi khu.

### 8.1 Vòng đời phía server lậu (K)

- **Trạng thái:** nghỉ → vào map → nói → đánh → chết → nói → rời map → hồi sinh (`K/models/boss/Boss.java:48-58`,
  `:280-368`).
- **Lịch:** sau khi chết, chờ `secondsRest` (mặc định 1 800 s, mỗi boss tự đặt trong `BossData`: `_1_PHUT` = 60,
  `_5_PHUT` = 300, `_10_PHUT` = 600, `_15_PHUT` = 900) rồi vào map lại (`K/models/boss/Boss.java:88`, `:177`, `:266-270`,
  `:692-694`; `K/models/boss/BossData.java:17-20`). Danh sách map của từng boss ở `external.md` §1.7.
- **Chọn khu:** lấy ngẫu nhiên một map trong `mapJoin`, rồi một khu ngẫu nhiên của map đó
  (`K/models/boss/Boss.java:464-488`, `K/services/MapService.java:193-203`); khu đã có chính boss đó thì bỏ lượt
  (`K/models/map/Zone.java:194-201`). Z có thêm khu chỉ định (`zoneFinal`) và boss con theo boss mẹ
  (`Z/models/boss/Boss.java:280-311`).
- **Thông báo:** "Boss X vừa xuất hiện tại <map>" khi vào map và **nhắc lại mỗi 15 phút** khi boss còn trong map
  (`K/models/boss/Boss.java:107`, `:353-364`, `:472`); "X vừa tiêu diệt được Y" khi chết (`:430-434`). Gửi bằng cmd
  `93` cho mọi người (`K/server/ServerNotify.java:48-58`). Z bỏ thông báo ở một số map (Mabu, sao đen, 131–133, 140, 143)
  (`Z/models/boss/Boss.java:327-336`).
- **Chọn người để đánh:** người ngẫu nhiên trong khu, đổi sau 10–20 lượt (`K/models/boss/Boss.java:588-613`); tầm đánh của
  boss là 50/200 px theo loại chiêu (`:579-585`); 15 % lượt boss tự dịch lại gần (`:633-642`).
- **Phần thưởng:** boss chết thì `rewards(plAtt)` với **người ra đòn cuối** (`K/models/boss/Boss.java:370-383`); đồ rơi gắn
  id người đó (`dropItemReward`, `:701-717`). Z: `die(plKill)` → `reward(plKill)` (`Z/models/boss/Boss.java:447-462`).
  Bảng "top sát thương" chỉ để hiển thị ở vài boss (`K/models/boss/FutureBoss.java:18-48`).
- **Siêu Broly cho đệ tử** người hạ cuối (`external.md` §1.6).

### 8.2 Sinh vật sự kiện Halloween

- **Live:** sinh vật là Char id âm, `cTypePk = 5`; mỗi đòn trừ HP cố định (4 500, chí mạng 10 750); Zombie 10 000 000 HP
  **tự nổ khi chết**, đứng gần là mất máu; có lây bệnh (đổi ngoại hình, icon 5101) [CHÍNH THỨC + người dùng,
  `event-halloween.md` §1–2].
- **Server lậu K:** Ma trơi (`K/models/boss/halloween/MaTroi.java`) 500 HP, mỗi đòn trừ 1, đánh trả mỗi lần bị đánh
  (`:29-38`), lây trạng thái "Ma trơi" (icon 6091) (`:51-57`), rơi item 2043 cho người hạ (`:74-79`); nghỉ 1 phút; map join
  là các map thường của ba hành tinh (`K/models/boss/BossData.java:112-127`). **Không bản lậu nào có Zombie hay cơ chế tự
  nổ khi chết**, nên bán kính nổ chỉ đo được trên server thật.
- **Hàm ý cho mod:** theo đúng thiết kế đã có (`event-halloween.md` §5): chỉ đánh `charID < 0`; rời khu khi Zombie sắp chết
  bằng `requestChangeZone(-1)` như client gốc làm khi bị đánh lúc auto; đổi khu 10 s một lần như người chơi.

### 8.3 `21 ZONE_CHANGE`: đổi khu (tìm boss, né Zombie nổ, hết quái)

- **Client:** `Service.requestChangeZone(int zoneId)` (`C/net/Service.java:1157-1167`), ghi `byte zoneId`. Client gốc gửi
  từ bảng chọn khu, và tự gửi `-1` (khu bất kỳ) khi bị người đánh lúc đang auto (`tansat-tdlt-drops.md` §1).
- **Server:** K `K/server/Controller.java:82-91` → `ChangeMapService.changeZone`
  (`K/services/func/ChangeMapService.java:96-124`): **10 s một lần** (`:106`), sớm hơn thì báo "Không thể đổi khu vực lúc
  này, vui lòng đợi …" (`:121-123`); khu đầy thì báo "Khu vực đã đầy" (`:111-112`); một số map (Doanh trại, kho báu,
  phó bản) không cho đổi khu. N `N/server/dispatch/WorldCombatCommandHandler.java:31-32`.
- **Live:** khu 0 từ chối 38 lần xin mà **không báo gì** [CHÍNH THỨC, `farm-strategy.md` §30].
- **Hàm ý cho mod:** đổi khu cách nhau ≥ 10 s (như `ZoneKeeper`); khu từ chối hai lần thì bỏ một lúc.
  - Rời khu khẩn cấp: client gốc cũng gửi `requestChangeZone(-1)` một lần khi bị đánh lúc auto, không xét 10 s, nên một gói
    như vậy nằm trong hành vi client gốc. Nhưng `ZoneKeeper.escape` hiện bỏ qua khoảng chờ 10 s (`event-halloween.md` §5);
    nếu server chính thức giữ luật 10 s như K thì lần thoát ngay sau một lần đổi khu sẽ bị từ chối và nhân vật vẫn đứng
    cạnh Zombie [SUY LUẬN]. Nên ghi lại lần đổi khu trước và gửi đúng một gói, không lặp.

### 8.4 Thông báo boss phía client

- `93 CHAT_VIP` (`C/net/Controller2.java:812-815`) → `GameScr.chatVip` (`C/screen/GameScr.java:614-627`) → mod
  `BossNotify.onServerChat` (`C/mod/auto/BossNotify.java:104-108` nhận mẫu "boss … vừa xuất hiện tại …"). Bản ghi thật có
  11 gói `93` trong 226 s [CHÍNH THỨC, `capture.md:164`], khớp kênh mà server lậu dùng.
- Không có gói nào cho biết **khu** của boss; phải đổi khu để tìm (`event-halloween.md` §1 về rà khu).

## 9. Gói server → client mà mod dựa vào

| cmd | Tên (`C/net/Cmd.java`) | Field (client 2.5.2) | Đọc ở | Dùng cho |
|---|---|---|---|---|
| `-9` | MOB_HP | ubyte idx, long hp, long dame, bool crit, byte eff | `C/net/Controller.java:5514-5560` | HP quái; `dame = 0` là trượt (`:5546-5551`); `dame = 1` là hồi máu, bỏ qua (`:5531-5533`). Không có id người đánh. |
| `-12` | NPC_DIE | ubyte idx, long dame, bool crit, [byte n, n × (short itemMapId, short tmpl, short x, short y, int ownerId)] | `:5407-5447` | Quái chết, đồ rơi và chủ. `n` vắng khi không rơi đồ (`capture.md:105`). |
| `-13` | NPC_LIVE | ubyte idx, byte sys, byte levelBoss, long hp | `:5384-5406` | Quái hồi sinh ở điểm sinh, có phải siêu quái không. |
| `-75` | NPC_BOSS | ubyte idx, byte levelBoss | `:5324-5342` | Quái đổi thành siêu quái. |
| `-11` | NPC_ATTACK_ME | ubyte idx, long dame, [long dameMp] | `:5448-5481` | Quái đánh mình. |
| `-10` | NPC_ATTACK_PLAYER | ubyte idx, int charId, long hp, [long mp] | `:5482-5513` | Quái đánh người khác. |
| `54` | PLAYER_ATTACK_NPC | int charId, ubyte skillId, byte mobIdx… | `:4964-5010` | Ai đang đánh quái nào (đòn của người khác). |
| `-60` | PLAYER_ATTACK_PLAYER | (server lậu: int att, byte skill, byte n, int target, byte, byte type, int dame, bool die, bool crit) | `:3375-3475` | Đòn lên Char, kể cả boss. |
| `-3` | PLAYER_UP_EXP | byte type, int amount | `:5689-5721` | Exp mỗi đòn trúng (type = chỉ số tăng: 0 sức mạnh, 1 tiềm năng, 2 cả hai; không phải ai gây ra). Đòn của mình được server nhận khi trùng lúc HP mục tiêu giảm (§3.3); đệ, trứng, bang cũng gửi gói này. |
| `-94` | UPDATE_COOLDOWN | lặp (short skillId, int msLeft) | `:2596-2610` | Đồng bộ hồi chiêu định kỳ, **không phải** lời từ chối đòn. Client chỉ nhận khi `msLeft < coolDown`. Bản ghi thật: 44 gói/226 s, trung vị khoảng 5 s một gói [CHÍNH THỨC, `capture.md:156`]; mỗi gói 48 byte, có lẽ là đủ danh sách skill (8 × 6 byte) [SUY LUẬN]. Khi đánh: khoảng 90 gói/150 s, đôi khi ngay sau gói bị bỏ, đôi khi `left = 0` khoảng 100 ms sau gói [CHÍNH THỨC, §2.2]. |
| `-68` / `-69` | STAMINA / MAXSTAMINA | short | `:3229-3231`, `:3226-3228` | Thể lực. |
| `-20` | ITEMMAP_MYPICK | short id, UTF msg, [short qty] … | `:4490-4551` | Mình nhặt được. |
| `-19` | ITEMMAP_PLAYERPICK | | `:4552-4572` | Người khác nhặt. |
| `-21` | ITEMMAP_REMOVE | short id | `:4480-4489` | Đồ biến mất. |
| `68` | ITEMMAP_ADD | | `:5157-5182` | Đồ rơi không từ quái (boss). |
| `-17` | ME_DIE | byte cPk, short x, short y, [long power] | `:5360-5372` | Mình chết. |
| `-16` | ME_LIVE | | `:5373-5383` | Mình sống lại. |
| `46` | RESET_POINT | short x, short y | `:4943-4946` | Server kéo về (§2.6). |
| `-45` | SKILL_NOT_FOCUS | byte type, int charId, short skillId, … | `:3721-3969` | Kết quả TDHS (danh sách quái/người bị choáng), tụ khí, tuyệt kỹ. |
| `-124` | HOLD | byte action, byte, … | `C/net/Controller2.java:258-399` | Trói (32), khiên (33) và hiệu ứng giữ. |
| `-116` | AUTOPLAY | byte | `C/net/Controller2.java:441-443` | Có TDLT hay không. |
| `-106` | ITEM_TIME | short icon, short seconds | `C/net/Controller2.java:492-502` | Buff, TDLT (icon 4387), bệnh sự kiện (5101). |
| `-34` | MAGIC_TREE | byte sub, … | `C/net/Controller.java:4298-4351` | Cây đậu: trạng thái, menu, sau thu hoạch. |
| `-107` | PET_INFO | byte có đệ, … | `:2214-2300` | Thông tin đệ. |
| `93` | CHAT_VIP | UTF | `C/net/Controller2.java:812-815` | Thông báo boss. |
| `40/41/43` | TASK_GET/NEXT/UPDATE | | `C/net/Controller.java:4878-4942` | Tiến độ nhiệm vụ. |
| `-85` | MOB_CAPCHA | byte type, … | `:2821-2844` | Captcha: dừng mọi auto. |

## 10. Bảng khác biệt giữa các dòng server lậu

| Hạng mục | K (`nro.*`) | Z, H (`com.girlkun`) | N (`nro.models`) | Chính thức (live) |
|---|---|---|---|---|
| Kiểu HP trong gói quái | int | int | int | long |
| Dung sai hồi chiêu đòn có mục tiêu | −50 ms | Z: 0 ms; H: −50 ms | −50 ms | chưa biết; đòn sớm bị bỏ |
| Gửi `-94` | lúc đăng nhập, khi nội tại giảm hồi chiêu | như K | như K | định kỳ khoảng 5 s, dày hơn khi đánh |
| Tầm chiêu đấm | 50 px | 100 px | 100 px | chưa biết |
| Thể lực | 1 / 5 đòn | 1 / 5 đòn | 1 / 500 đòn | chưa đo |
| Hồi sinh quái | 2 s | 2 s | theo cấu hình | trung vị 5,6 s |
| Siêu quái | không (`-13` luôn ghi 0, `K/services/MobService.java:159`; trường `sieuquai` không dùng) | 1/150 | gần như không (0/10000) | khoảng 7 % |
| Quái hồi máu | không | không | 10 %/30 s | chưa đo |
| Giữ đồ cho chủ / biến mất | 15 / 30 s | 15 / 20 s | 45 / 50 s | chưa đo |
| Giới hạn nhặt | 1 lần/s | 1 lần/s | (không xem) | chưa đo |
| Kéo về bước dài | không | không | chỉ sao đen > 500 px | ≥ 300 px bị kéo về |
| Hồi sinh `-16` | ≥ 2 ngọc | ngọc | + chặn 1,5 s | tốn ngọc |
| Đệ Bảo vệ | đánh quái như Tấn công | như K | đánh người đánh sư phụ | vẫn đánh quái |
| Đệ tự hồi sinh | 50 s | 50 s | 120 s | chưa đo |

## 11. Còn chưa giải được

1. **Dung sai hồi chiêu và tầm đánh của server chính thức.** Chỉ biết đòn sớm bị bỏ và có `-94`; không biết bao nhiêu ms là
   "sớm", và tầm đấm thật là 50 hay 100 px. Mod giữ mức chặt nhất (hồi chiêu đầy + sàn 500 ms; đấm ≤ 50 px).
2. **Hình dạng và số mục tiêu tối đa của AoE** (TDHS ngoài tầm tròn của K, Quả cầu, tuyệt kỹ 24–26).
3. **Thời gian giữ đồ cho chủ và thời gian đồ biến mất** trên server chính thức (bản lậu 15–45 s).
4. **Lịch boss và cách chọn khu** trên server chính thức; bản lậu chọn khu ngẫu nhiên và nhắc lại mỗi 15 phút.
5. **Bán kính và sát thương nổ của Zombie**, thời gian hồi của sinh vật sự kiện, ai nhận thưởng khi nhiều người cùng đánh
   (bản lậu: người ra đòn cuối).
6. **`-114 REQUEST_PEAN`** server chính thức làm gì (bản lậu không xử lý).
7. **Chủ của đồ do đệ tử hạ** trên server chính thức (bản lậu K: thuộc sư phụ).
8. **Server chính thức có kiểm tra nhịp `-107`, nhịp nhặt, nhịp đổi khu** hay không: không có dữ liệu; giữ nhịp client gốc.
9. Bản lậu đọc gói đánh không có `cdir` và bỏ qua phần thừa; server chính thức có đọc `cdir` hay số mục tiêu không thì
   không biết. Không có lý do để thử, vì client gốc luôn gửi một mục tiêu kèm `cdir`.
