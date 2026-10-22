# Protocol client ↔ server (Dragonboy250, client 2.5.0)

Mức bằng chứng: **client-confirmed** (đọc code, kèm `file:line` trong `src/dragonboy250/java/nro/`), riêng phần framing và trình tự đăng nhập đã được đối chiếu với bản ghi thật trong `capture.md`. Đặc tả do nhiều agent viết theo cùng một schema; mỗi phần có danh sách nghi vấn ở cuối.

Mục lục: 1. Tầng vận chuyển và khung message · 2. Cmd client bỏ qua · 3. Server→client phần 1 (switch thứ nhất, tới `SHOP`) · 4. Server→client phần 2 (phần còn lại + multiplexer `-28/-29/-30`) · 5. Client→server (`Service`) và `Controller2`

# 1. Tầng vận chuyển và khung message

### Tầng vận chuyển

- TCP thường, không TLS. Client mở socket tới `TaiptMidlet.IP:TaiptMidlet.PORT` (`Session_ME.connect`, `Session_ME.java:33`; luồng `NetworkInit`). Có session phụ `Session_ME.instance2` nối tới `IP2:PORT2` nếu server bật cờ trong `-27`; trong lần chạy thật cờ này là `false`.
- Một luồng gửi (`Sender.run`, `Sender.java:26`): lấy message từ hàng đợi mỗi 10 ms, chỉ gửi khi đã có khoá. Một luồng nhận (`MessageCollector.run`, `MessageCollector.java:9`): gọi `Controller.onMessage` ngay trên luồng nhận (không qua game loop).

### Khung message

```
C>S:  [cmd:1] [len:2, big-endian] [payload:len]
S>C:  [cmd:1] [len:2]             [payload:len]      (mặc định)
S>C:  [cmd:1] [b0:1][b1:1][b2:1]  [payload]          (cmd ∈ {-32, -66, 11, -67, -74, -87, 66, 12})
      len = ((b2+128) << 16) | ((b1+128) << 8) | (b0+128)   — mỗi byte đã giải mã, cộng 128
```

- Nguồn: `Session_ME.doSendMessage` (`Session_ME.java:88`), `MessageCollector.run` (`MessageCollector.java:17–75`). Bộ cmd dùng độ dài 3 byte là các gói tài nguyên lớn (ảnh, effect, data). Ví dụ thật: `12` dài 145 016 byte, `-74` dài tới vài chục KB.
- Mã hoá: XOR luồng với khoá lặp vòng. Mọi byte sau khi có khoá (cmd, độ dài, payload) đều XOR với `key[cur]`, `cur` tăng 1 và quay vòng theo `key.length`. Chiều gửi (`curW`) và chiều nhận (`curR`) có bộ đếm riêng (`Session_ME.writeKey`/`readKey`, `Session_ME.java:63`, `:136`). Không có MAC, không có số thứ tự: chèn hay sửa byte chỉ cần giữ đúng bộ đếm.
- Bắt tay: client gửi `-27` rỗng (chưa mã hoá). Server trả `-27` không mã hoá: `byte n`, `n byte` khoá, rồi khoá được "giải nén" bằng `key[i+1] ^= key[i]` (`MessageCollector.getKey`, `MessageCollector.java:119`), kèm `UTF IP2`, `int PORT2`, `byte isConnect2`.

### Multiplexer

| main cmd | tên | byte đầu payload là | nơi xử lý (S>C) | helper gửi (C>S) |
|---|---|---|---|---|
| `-29` | `NOT_LOGIN` | sub-command trước đăng nhập (0 LOGIN, 1 REGISTER, 2 CLIENT_INFO …) | `Controller.messageNotLogin` (`Controller.java:823`) | `Service.messageNotLogin` |
| `-28` | `NOT_MAP` | sub-command dữ liệu/map (4, 6 map data, 7 skill data, 8 item data, 10 map template, 13 …) | `Controller.messageNotMap` (`Controller.java:270`) | `Service.messageNotMap` |
| `-30` | `SUB_COMMAND` | sub-command trạng thái nhân vật (0 thông tin nhân vật, 4 chỉ số, 14 HP người chơi …) | `Controller.messageSubCommand` (`Controller.java:1241`) | `Service.messageSubCommand` |

Tên trong `Cmd.java` lấy từ client C#; một số giá trị bị trùng (ví dụ `11` vừa là `REQUEST_NPCTEMPLATE` vừa là `PLAYER_LOAD_AO`, `66` vừa là `GET_IMG_BY_NAME` vừa là `ME_DIE_EXP_DOWN`), nên tên dưới đây đặt theo hành vi thực tế của handler.


# 2. Cmd client này không xử lý

Các id dưới đây có tên trong `Cmd.java` (lấy từ client C#) nhưng client Java này bỏ qua: chúng rơi vào chuỗi `case` rỗng ở `Controller.java:2012–2126`, và `Controller2.readMessage` cũng không có case cho chúng. Server có gửi thì client không đọc gì.

`-58` CLAN_PARTY, `14` UPGRADE, `23` OPEN_UI, `25` OPEN_UI_PT, `26` OPEN_UI_SHOP, `28` OPEN_UI_COLLECT, `30` OPEN_UI_TRADE, `36` TRADE_INVITE, `49` ALERT_SEND_SMS, `59` TEST_INVITE, `70` USE_SKILL_MY_BUFF, `75` PARTY_INVITE, `78` PLAYER_IN_PARTY, `79` PARTY_OUT, `80` FRIEND_ADD, `91` CHAT_PRIVATE, `98` CLEAR_TASK_ORDER, `99` ADD_ITEM_MAP.

Các tên còn lại không có mục riêng (`SEND_SMS`, `ME_LOAD_HP`, `PLAYER_SPEED`, `SAVE_RMS`, `LOAD_RMS`, …) là sub-command, nằm trong các mục `-28/N`, `-29/N`, `-30/N`.


# 3. Server→client, phần 1


Phạm vi: `src/dragonboy250/java/nro/net/Controller.java`, `onMessage(Message msg)` bắt đầu ở dòng 1993, `switch (msg.command)` ở dòng 2002 (nhãn `label4972`). Bao phủ các case từ dòng 2003 tới hết `case Cmd.SHOP` (dòng 3880–3992). Case kế tiếp `Cmd.USE_ITEM` (dòng 3993) thuộc agent khác.

Quy ước chung:
- Mọi field đọc bằng `DataInputStream` của `msg.reader()` (big-endian). `byte` = `readByte()` (có dấu), `ubyte` = `readUnsignedByte()`, `ushort` = `readUnsignedShort()`, `UTF` = `readUTF()` (2 byte độ dài + modified UTF-8).
- `ItemOption` = `readItemOption(msg)` (`Controller.java:18`): `short optionId`, `int param`; nếu `optionId == -1` thì trả `null` nhưng vẫn đã đọc đủ 6 byte.
- `bytesI` = `NinjaUtil.readByteArray(Message)` (`NinjaUtil.java:199`): `int len`, rồi `bytes[len]` **chỉ khi `len > 1`**; nếu `len <= 1` thì trả `null` và **không đọc phần thân** (xem mục nghi vấn).
- `bytesD` = `NinjaUtil.readByteArray(DataInputStream)` (`NinjaUtil.java:77`): `int len`, `bytes[len]` (không có ngưỡng).
- Trước switch, `Controller2.readMessage(msg)` (`Controller.java:2000`, `Controller2.java:131`) được gọi với cùng stream; nó chỉ xử lý các cmd riêng của nó (-128, LUCKY_ROUND, ..., GET_IMAGE_SOURCE2, SERVER_DATA, ITEM_TIME, ...), không trùng với các cmd được mô tả dưới đây, nên không làm lệch offset.
- Sau switch thứ nhất (khi `break`), code chạy tiếp switch thứ hai ở `Controller.java:5227`; các case trong phạm vi này không có mặt trong switch thứ hai. Case nào `return` thì bỏ qua switch thứ hai.

### Nhóm case rơi về `default: break` (dòng 2012–2126)

`Controller.java:2012–2126` liệt kê khoảng 110 nhãn (GET_IMAGE_SOURCE2, SERVER_DATA, -109, PET_STATUS, ITEM_TIME, TRANSPORT, LOCK_INVENTORY, CHANGE_FLAG, LOGINFAIL, LOGIN2, KIGUI, ..., NPC_BOSS, NPC_ADD_REMOVE, ME_DIE, ..., MOB_HP, PLAYER_MOVE, PLAYER_ADD, ..., GET_TASK_UPDATE, các số 3,4,5,8,9,10,15,55,60,61,71–73,89,103–111) đều fall-through xuống `default: break;` ở dòng 2125–2126. Trong switch thứ nhất chúng **không đọc payload**. Payload thực tế được đọc ở `Controller2.readMessage` (`Controller2.java:131`) hoặc ở switch thứ hai (`Controller.java:5227`) — ngoài phạm vi file này. Không tính chúng vào số command.

---

#### `-112` `Cmd.CHAGE_MOD_BODY`
- Nguồn: `Controller.java:2003–2011`
- Payload (theo thứ tự đọc):

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | type | 0 = trả lại thân mặc định, 1 = đổi thân |
| 2 | byte | mobIndex | chỉ khi type==0 hoặc type==1; tham số của `GameScr.findMobInMap` |
| 3 | short | bodyId | chỉ khi type==1 |

- Client làm gì: type 0 gọi `Mob.clearBody()`, type 1 gọi `Mob.setBody(bodyId)` cho mob tìm theo id. Case không có `break`, rơi xuống `default` (vô hại).
- Liên quan gameplay/mod: mob đổi hình dạng (biến hình) — chỉ ảnh hưởng hiển thị.

#### `-107` `Cmd.PET_INFO`
- Nguồn: `Controller.java:2127–2213`; `readItemOption` `Controller.java:18`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | type | 0 = không có đệ tử, 1 = có đệ tử, 2 = thông tin đầy đủ; type 0/1 dừng tại đây |
| 2 | short | head | chỉ khi type==2 |
| 3 | ubyte | nItemBody | số ô trang bị |
| 4 | short | templateId | lặp nItemBody lần (4–9); -1 = ô trống, bỏ qua 5–9 |
| 5 | int | quantity | chỉ khi templateId != -1 |
| 6 | UTF | info | bị bỏ qua (C# gán `info`) |
| 7 | UTF | content | bị bỏ qua (C# gán `content`) |
| 8 | ubyte | nOption | |
| 9 | ItemOption | option | lặp nOption lần (short + int) |
| 10 | long | cHP | |
| 11 | long | cHPFull | |
| 12 | long | cMP | |
| 13 | long | cMPFull | |
| 14 | long | cDamFull | |
| 15 | UTF | cName | |
| 16 | UTF | currStrLevel | tên cấp sức mạnh |
| 17 | long | cPower | |
| 18 | long | cTiemNang | tiềm năng |
| 19 | byte | petStatus | |
| 20 | short | cStamina | |
| 21 | short | cMaxStamina | |
| 22 | byte | cCriticalFull | |
| 23 | long | cDefull | giáp |
| 24 | byte | nSkill | |
| 25 | short | skillId | lặp nSkill lần (25–26); -1 = ô skill chưa mở |
| 26 | UTF | moreInfo | chỉ khi skillId == -1 (điều kiện mở skill) |
| 27 | byte | cDamReduce | |
| 28 | short | cCritDamage | |

- Client làm gì: type 0/1 đặt `Char.myCharz().havePet`; type 2 ẩn `InfoDlg`, ghi toàn bộ chỉ số vào `Char.myPetz()` (head/body/leg lấy từ `template.part` của item type 0/1), `arrItemBody`, `arrPetSkill`.
- Liên quan gameplay/mod: HP/MP/sức mạnh đệ tử realtime → dùng cho auto chăm đệ tử, hiển thị chỉ số đệ tử.

#### `-99` `Cmd.ENEMY_LIST`
- Nguồn: `Controller.java:2214–2245`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | type | chỉ type==0 mới đọc tiếp; khác 0 thì bỏ |
| 2 | ubyte | n | |
| 3 | int | charID | lặp n lần (3–11) |
| 4 | short | head | |
| 5 | short | headICON | |
| 6 | short | body | |
| 7 | short | leg | |
| 8 | short | bag | |
| 9 | UTF | cName | |
| 10 | UTF | info | text hiển thị (InfoItem) |
| 11 | bool | isOnline | |

- Client làm gì: làm mới `GameCanvas.panel.vEnemy`, `setTypeEnemy()` rồi mở panel danh sách kẻ thù.
- Liên quan gameplay/mod: biết kẻ thù nào đang online.

#### `-98` `Cmd.ANDROID_IAP`
- Nguồn: `Controller.java:2246–2256`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | type | |
| 2 | UTF | question | chỉ khi type==0 |
| 3 | UTF | payload | chỉ khi type==0; gắn vào Command YES (action 888397) |

- Client làm gì: tắt menu; type 0 mở hộp thoại Yes/No, YES gọi `GameCanvas.perform(888397, payload)`.

#### `-97` `Cmd.UPDATE_ACTIVEPOINT`
- Nguồn: `Controller.java:2257–2259`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | int | cNangdong | điểm năng động |

- Client làm gì: gán `Char.myCharz().cNangdong`.

#### `-96` `Cmd.TOP`
- Nguồn: `Controller.java:2260–2291`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | topType | truyền vào `panel.setTypeTop` |
| 2 | UTF | topName | tiêu đề bảng xếp hạng |
| 3 | byte | n | |
| 4 | int | rank | lặp n lần (4–12) |
| 5 | int | pId | id người chơi |
| 6 | short | headID | |
| 7 | short | headICON | |
| 8 | short | leg | |
| 9 | short | body | |
| 10 | UTF | name | |
| 11 | UTF | info | |
| 12 | UTF | info2 | |

- Client làm gì: làm mới `GameCanvas.panel.vTop` (TopInfo), mở panel TOP.

#### `-95` `Cmd.MOB_ME_UPDATE`
- Nguồn: `Controller.java:2292–2508`
- Payload (byte đầu là `type`, phần còn lại theo nhánh):

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | type | 0,1,2,3,5,6,7; type 4 không được xử lý |
| 2 | int | ownerId | type==0 (dòng 2294) |
| 3 | short | mobTemplateId | type==0 |
| 4 | long | hp | type==0; dùng cho cả hp và maxHp. C# đọc `readInt3Byte` (bản cũ) |
| 5 | int | ownerId | type==1 (dòng 2337) |
| 6 | byte | targetMobId | type==1 |
| 7 | int | attackerId | type==2 (dòng 2353): ownerId của mobMe, hoặc id mob thường |
| 8 | int | targetCharId | type==2 |
| 9 | long | dame | type==2 |
| 10 | long | (bỏ qua) | type==2; chưa rõ nghĩa |
| 11 | int | ownerId | type==3 (dòng 2395) |
| 12 | int | targetMobId | type==3 |
| 13 | long | mobHp | type==3; HP mới của mob bị đánh |
| 14 | long | dame | type==3; 0 = miss |
| 15 | int | charId | type==5 (dòng 2427) |
| 16 | byte | skillPaintId | type==5; chỉ số `GameScr.sks[]` |
| 17 | int | targetMobId | type==5 |
| 18 | long | dame | type==5; 0 = miss |
| 19 | long | mobHp | type==5 |
| 20 | int | ownerId | type==6 (dòng 2469) |
| 21 | int | ownerId | type==7 (dòng 2482) |

- Client làm gì: quản lý "mobMe" (quái đệ / đẻ trứng của nhân vật): type 0 tạo `Mob` gắn vào `Char.mobMe` và `GameScr.vMob`; 1 mobMe tấn công mob; 2 mob (mobMe hoặc mob thường) đánh char (`doInjure`/`setAttack`); 3 mobMe đánh mob, cập nhật `mob.hp`; 5 char dùng skill lên mob, cập nhật `mob.hp`; 6 mobMe chết (`startDie`); 7 xoá mobMe khỏi `vMob`.
- Liên quan gameplay/mod: type 3/5 mang HP mob realtime → dùng cho auto đánh/hiển thị HP.

#### `-94` `Cmd.UPDATE_COOLDOWN`
- Nguồn: `Controller.java:2509–2521`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | skillId | lặp tới khi `available() == 0` (1–2) |
| 2 | int | cooldownLeft | ms còn lại |

- Client làm gì: với skill trong `Char.myCharz().vSkill` có `skillId` khớp và `cooldownLeft < coolDown`, đặt `lastTimeUseThisSkill = now - (coolDown - cooldownLeft)`.
- Liên quan gameplay/mod: biết cooldown skill do server ép → auto skill dùng để canh thời điểm cast.

#### `-93` `Cmd.BGITEM_VERSION`
- Nguồn: `Controller.java:2522–2529`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | n | |
| 2 | byte | version | lặp n lần |

- Client làm gì: gán `BgItem.newSmallVersion` (phiên bản từng ảnh nền để quyết định tải lại).

#### `-92` `Cmd.SET_CLIENTTYPE`
- Nguồn: `Controller.java:2530–2541`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | clientType | |

- Client làm gì: gán `mSystem.clientType`; nếu đã có `rmsResVersion` thì xoá toàn bộ RMS; lưu clientType và zoomLevel; nếu sau đó không còn resVersion thì báo "khởi động lại game" (action 8885).

#### `-91` `Cmd.MAP_TRASPORT`
- Nguồn: `Controller.java:2542–2555`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | n | |
| 2 | UTF | mapName | lặp n lần (2–3) |
| 3 | UTF | planetName | |

- Client làm gì: điền `GameCanvas.panel.mapNames/planetNames`, `setTypeMapTrans()`, mở panel chọn điểm dịch chuyển (capsule).
- Liên quan gameplay/mod: danh sách đích dịch chuyển → auto đi map.

#### `-90` `Cmd.UPDATE_BODY`
- Nguồn: `Controller.java:2556–2627`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | type | -1 = gỡ mặt nạ/biến hình |
| 2 | int | charId | |
| 3 | short | head | chỉ khi type != -1; -1 = giữ nguyên |
| 4 | short | body | chỉ khi type != -1; -1 = giữ nguyên |
| 5 | short | leg | chỉ khi type != -1; -1 = giữ nguyên |
| 6 | byte | isMonkey | chỉ khi type != -1 |

- Client làm gì: đặt `isMask`, `isMonkey`, head/body/leg cho char; nếu là mình thì kiểm tra lại capsule (`GameScr.hasCapsuleSpecial` item 194, `hasCapsuleNormal` item 193) và `isBag30Usable`.
- Liên quan gameplay/mod: phát hiện biến khỉ (isMonkey) của bản thân/người khác.

#### `-88` `Cmd.SERVERSCREEN`
- Nguồn: `Controller.java:2628–2631`
- Payload: không có.
- Client làm gì: đóng dialog, chuyển về màn hình chọn server (`GameCanvas.serverScreen.switchToMe()`).

#### `-87` `Cmd.UPDATE_DATA`
- Nguồn: `Controller.java:2632–2644`; `createData` `Controller.java:191`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | vcData | phiên bản data |
| 2 | bytesD | NR_dart | int len + bytes |
| 3 | bytesD | NR_arrow | |
| 4 | bytesD | NR_effect | |
| 5 | bytesD | NR_image | |
| 6 | bytesD | NR_part | |
| 7 | bytesD | NR_skill | |

- Client làm gì: `mark` → `createData` lưu 6 blob vào RMS và xoá "NRdata" → `reset` rồi đọc lại toàn bộ (mảng `abyte` bị bỏ không dùng); lưu `NRdataVersion = vcData`, gọi `GameScr.readOk()`.

#### `-86` `Cmd.GIAO_DICH`
- Nguồn: `Controller.java:2645–2731`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 0,1,2,6,7 |
| 2 | int | playerId | action==0: lời mời giao dịch |
| 3 | int | playerId | action==1: bắt đầu giao dịch (dòng 2652) |
| 4 | byte | indexUI | action==2: xoá item khỏi `vMyGD` |
| 5 | int | friendMoney | action==6 (dòng 2676): vàng đối phương đặt |
| 6 | byte | nItem | action==6 |
| 7 | short | templateId | action==6, lặp nItem lần (7–10) |
| 8 | int | quantity | |
| 9 | ubyte | nOption | |
| 10 | ItemOption | option | lặp nOption lần |

- Client làm gì: 0 → `GameScr.giaodich(playerId)` (hiện lời mời); 1 → mở panel giao dịch với char, gửi `getPlayerMenu`; 2 → bỏ item của mình; 6 → khoá đối phương, nạp `vFriendGD` và `friendMoneyGD`; 7 → đóng panel. action 1: nếu không tìm thấy char thì `return`.
- Liên quan gameplay/mod: thấy item/vàng đối phương đặt trước khi chấp nhận.

#### `-85` `Cmd.MOB_CAPCHA`
- Nguồn: `Controller.java:2732–2755`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | type | 0 = captcha mới, 1 = mob captcha tấn công, 2 = nổ |
| 2 | ushort | imgLen | chỉ khi type==0 |
| 3 | bytes[imgLen] | imgCapcha | PNG |
| 4 | UTF | capchaKeys | chuỗi phím đáp án (độ dài = số phím) |

- Client làm gì: type 0 tạo ảnh `GameScr.imgCapcha`, reset `keyInput="-----"`, tạo `mobCapcha`; 1 đặt `MobCapcha.isAttack`; 2 đặt `MobCapcha.explode` và khôi phục nút phải.
- Liên quan gameplay/mod: chống bot — `capchaKeys` gửi plain → auto giải captcha khả thi (chưa chắc ngữ nghĩa `capchaKeys` là đáp án hay bảng phím; xem nghi vấn).

#### `-84` `Cmd.MOB_MAX_HP`
- Nguồn: `Controller.java:2756–2768`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | ubyte | mobIndex | chỉ số trong `GameScr.vMob` (không phải mobId) |
| 2 | long | maxHp | chỉ đọc nếu tìm thấy mob |

- Client làm gì: gán `mob.maxHp`.
- Liên quan gameplay/mod: maxHp mob để tính % HP.

#### `-83` `Cmd.CALL_DRAGON`
- Nguồn: `Controller.java:2769–2816`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | type | 0 = rồng xuất hiện, 1 = rồng biến mất |
| 2 | short | mapId | type==0 |
| 3 | short | bgRID | type==0; bị bỏ qua (tên theo C#) |
| 4 | ubyte | zoneId | type==0 |
| 5 | int | callerCharId | type==0 |
| 6 | UTF | text | type==0; bị bỏ qua |
| 7 | short | rongThanX | type==0 |
| 8 | short | rongThanY | type==0 |
| 9 | byte | isNamek | type==0; 1 = rồng Namek |

- Client làm gì: type 0 lưu `GameScr.mapRongThan/zoneRongThan/rongThanX/Y/isRongNamek`, bật hiệu ứng rồng nếu mình gọi hoặc cùng map+zone, khác map thì đổi màu trời; type 1 tắt hiệu ứng.
- Liên quan gameplay/mod: biết map/zone đang có người gọi rồng.

#### `-82` `Cmd.TILE_SET`
- Nguồn: `Controller.java:2817–2837`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | nTileSet | |
| 2 | byte | nType | lặp nTileSet lần (2–5) |
| 3 | int | tileType | lặp nType lần (3–5) |
| 4 | byte | nIndex | |
| 5 | byte | tileIndex | lặp nIndex lần |

- Client làm gì: dựng `TileMap.tileType[][]` và `TileMap.tileIndex[][][]` (cờ va chạm/đứng của tile).
- Liên quan gameplay/mod: dữ liệu va chạm tile → dùng cho pathfinding/auto di chuyển.

#### `-81` `Cmd.COMBINNE`
- Nguồn: `Controller.java:2838–2937`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 0..8 |
| 2 | UTF | combineInfo | action==0 |
| 3 | UTF | combineTopInfo | action==0 |
| 4 | byte | n | action==1 (dòng 2850) |
| 5 | byte | indexUI | action==1, lặp n lần; item trong túi được chọn |
| 6 | short | iconID3 | action==4, 5, 7 |
| 7 | short | iconID1 | action==6 |
| 8 | short | iconID3 | action==6 |
| 9 | short | npcTemplateId | tuỳ chọn, mọi action (try/catch); mặc định 21 |
| 10 | short | xS | tuỳ chọn |
| 11 | short | yS | tuỳ chọn |

- Client làm gì: 0 mở panel nâng cấp/pha lê với 2 dòng mô tả; 1 đánh dấu item được chọn vào `vItemCombine`; 2 thất bại; 3 thành công; 4–8 chạy hiệu ứng kết quả (`setCombineEff`) với icon tương ứng; cuối cùng xác định vị trí NPC (theo `npcTemplateId` nếu có trong map) để vẽ hiệu ứng.
- Liên quan gameplay/mod: kết quả nâng cấp/đập đồ → auto nâng cấp biết thành công/thất bại.

#### `-80` `Cmd.FRIEND`
- Nguồn: `Controller.java:2938–2999`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 0 = danh sách, 2 = xoá, 3 = online/offline |
| 2 | ubyte | n | action==0 |
| 3 | int | charID | action==0, lặp n lần (3–11) |
| 4 | short | head | |
| 5 | short | headICON | |
| 6 | short | body | |
| 7 | short | leg | |
| 8 | short | bag | |
| 9 | UTF | cName | |
| 10 | bool | isOnline | lưu ý: thứ tự khác ENEMY_LIST (bool trước UTF) |
| 11 | UTF | power | hiển thị "Sức mạnh: ..." |
| 12 | int | charId | action==3 (dòng 2966) |
| 13 | bool | isOnline | action==3; chỉ đọc nếu tìm thấy bạn trong `vFriend` |
| 14 | int | charId | action==2: xoá khỏi danh sách |

- Client làm gì: cập nhật `GameCanvas.panel.vFriend`; action 0 mở panel bạn bè.

#### `-79` `Cmd.PLAYER_MENU`
- Nguồn: `Controller.java:3000–3010`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | int | charId | bị bỏ qua |
| 2 | long | cPower | chỉ đọc khi `panel.charMenu != null` |
| 3 | UTF | currStrLevel | |

- Client làm gì: gán sức mạnh và tên cấp cho `GameCanvas.panel.charMenu` (char đang mở menu).
- Liên quan gameplay/mod: xem sức mạnh người chơi khác.

#### `-77` `Cmd.SMALLIMAGE_VERSION`
- Nguồn: `Controller.java:3011–3020`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | n | |
| 2 | byte | version | lặp n lần |

- Client làm gì: `SmallImage.newSmallVersion`, `maxSmall = n`, cấp phát `SmallImage.imgNew[n]`.

#### `-76` `Cmd.ARCHIVEMENT`
- Nguồn: `Controller.java:3021–3051`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 0 = danh sách, 1 = đã nhận thưởng |
| 2 | ubyte | index | action==1 |
| 3 | byte | n | action==0; n <= 0 thì `return` |
| 4 | UTF | info1 | action==0, lặp n lần (4–8); client thêm tiền tố "k. " |
| 5 | UTF | info2 | |
| 6 | short | money | thưởng (ngọc) |
| 7 | bool | isFinish | |
| 8 | bool | isRecieve | |

- Client làm gì: action 0 dựng `Char.myCharz().arrArchive` và mở panel thành tích; action 1 đặt `isRecieve = true`.

#### `-74` `Cmd.GET_IMAGE_SOURCE`
- Nguồn: `Controller.java:3052–3128`
- Payload (nếu `ServerListScreen.stopDownload` thì `return` không đọc gì):

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 0..3 |
| 2 | int | resVersion | action==0 |
| 3 | short | nBig | action==1: tổng số file |
| 4 | UTF | path | action==2 (dòng 3090); lấy phần sau "/" cuối |
| 5 | int | len | action==2 |
| 6 | bytes[len] | data | action==2 |
| 7 | int | lastVersion | action==3 (dòng 3109) |

- Client làm gì: 0 so `resVersion` với RMS — trùng thì đăng nhập luôn, khác thì `serverScreen.show2()` để tải; 1 lưu `nBig`, gửi `getResource(2)`; 2 lưu file vào RMS key `"x"+zoomLevel+tên`, tăng %; 3 lưu `rmsResVersion`, gửi `getResource(3)`, nạp ảnh lớn, `GameScr.loadGameScr()`, `Service.updateData()`.

#### `-70` `Cmd.BIG_MESSAGE`
- Nguồn: `Controller.java:3129–3136`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | avatar | icon NPC |
| 2 | UTF | text | |

- Client làm gì: tạo `Npc` tạm với avatar (không dùng tiếp) rồi `GameScr.info1.addInfo(text, 0)` — hiện dòng thông báo chạy.
- Liên quan gameplay/mod: thông báo server/boss xuất hiện → có thể parse để auto săn boss.

#### `-69` `Cmd.MAXSTAMINA`
- Nguồn: `Controller.java:3137–3139`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | cMaxStamina | |

- Client làm gì: gán `Char.myCharz().cMaxStamina`.

#### `-68` `Cmd.STAMINA`
- Nguồn: `Controller.java:3140–3142`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | cStamina | |

- Client làm gì: gán `Char.myCharz().cStamina`.
- Liên quan gameplay/mod: thể lực hiện tại → auto ăn/nghỉ khi hết thể lực.

#### `-67` `Cmd.REQUEST_ICON`
- Nguồn: `Controller.java:3143–3163`; `NinjaUtil.java:199`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | int | iconId | |
| 2 | bytesI | imageData | int len + PNG (chỉ đọc thân khi len > 1) |

- Client làm gì: tạo ảnh vào `SmallImage.imgNew[iconId].img` (lỗi thì ảnh 1x1); lưu RMS `zoomLevel+"Small"+iconId`.

#### `-66` `Cmd.GET_EFFDATA`
- Nguồn: `Controller.java:3164–3177`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | effId | |
| 2 | bytesI | data | mô tả frame |
| 3 | byte | typeData | 0 = `readData`, khác 0 = `readDataNewBoss(data, typeData)` |
| 4 | bytesI | img | PNG |

- Client làm gì: nạp dữ liệu và ảnh cho `EffectData` của `effId`.

#### `-65` `Cmd.TELEPORT`
- Nguồn: `Controller.java:3178–3213`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | int | charId | |
| 2 | byte | type | 0 = không làm gì (break ngay, dòng 3183); 1 = dịch chuyển theo hành tinh của char; 2 = ẩn; 3 = hiệu ứng kiểu 3 |

- Client làm gì: nếu là mình: khoá đọc message (`isStopReadMessage = true`), `lockTick`, thêm hiệu ứng `Teleport` (type 1 dùng `cgender`) hoặc `hide()`; người khác: đặt `isTeleport1` và thêm `Teleport` hoặc `hide()`.
- Liên quan gameplay/mod: biết người chơi/boss dịch chuyển đi (chuyển map).

#### `-64` `Cmd.UPDATE_BAG`
- Nguồn: `Controller.java:3214–3234`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | int | charId | |
| 2 | short | bagId | id ba lô/cánh hiển thị |

- Client làm gì: gán `c.bag`, `Effect.addEffData`; bagId 30 của mình → `GameScr.isBag30Usable = true`.

#### `-63` `Cmd.GET_BAG`
- Nguồn: `Controller.java:3235–3253`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | bagId | |
| 2 | byte | nFrame | <= 0 thì bỏ |
| 3 | short | imageId | lặp nFrame lần |

- Client làm gì: tạo `ClanImage` với danh sách frame, `ClanImage.idImages.put(bagId, ...)`.

#### `-62` `Cmd.CLAN_IMAGE`
- Nguồn: `Controller.java:3254–3271`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | ubyte | clanImageId | |
| 2 | byte | nImage | |
| 3 | short | imageId | lặp nImage lần; chỉ đọc nếu nImage > 0 và `ClanImage.getClanImage(id) != null` |

- Client làm gì: gán `idImage[]` cho ClanImage, thêm id > 0 vào `SmallImage.vKeys` để tải icon.

#### `-61` `Cmd.UPDATE_CLANID`
- Nguồn: `Controller.java:3272–3284`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | int | charId | |
| 2 | int | clanId | chỉ đọc khi char tồn tại trong map (người khác) hoặc mình có `clan != null` |

- Client làm gì: gán `clanID` cho char khác (`-2` → `isCopy = true`, bản sao/phân thân) hoặc `Char.myCharz().clan.ID`.

#### `-60` `Cmd.PLAYER_ATTACK_PLAYER`
- Nguồn: `Controller.java:3285–3385`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | int | attackerId | |
| 2 | byte | (skillPaintId) | chỉ khi attacker là mình; bỏ qua |
| 3 | byte | (nTarget) | chỉ khi attacker là mình; bỏ qua |
| 4 | int | targetId | chỉ khi attacker là mình; chỉ đọc 1 target |
| 5 | ubyte | skillPaintId | khi attacker là người khác (nếu không tìm thấy → `return`) |
| 6 | byte | nTarget | khi attacker là người khác |
| 7 | int | targetId | lặp nTarget lần |
| 8 | byte | hasDamage | trong try/catch; 1 thì đọc 9–12 |
| 9 | byte | typeDame | 0 = gọi `doInjure` |
| 10 | long | damHP | áp cho target cuối cùng (`j2`) |
| 11 | bool | isDie | |
| 12 | bool | isCrit | |

- Client làm gì: vẽ skill của attacker, đặt `attChars/charFocus`; nếu target là mình và đang auto play thì `requestChangeZone(-1)` + `isAutoPlaySuspended = true` (tự né sang khu khác khi bị PK); cập nhật `isDie/isCrit/damHP` và trừ máu.
- Liên quan gameplay/mod: phát hiện bị PK → logic né khu có sẵn trong client; isDie của mình → khoá phím.

#### `-59` `Cmd.PLAYER_VS_PLAYER`
- Nguồn: `Controller.java:3386–3392`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | inviteType | typePK |
| 2 | int | charId | |
| 3 | int | (bỏ qua) | C# truyền vào `player_vs_player` làm tham số thứ 2 (chưa rõ: tiền cược?) |
| 4 | UTF | content | |

- Client làm gì: `GameScr.showPvpInvite(charId, content, inviteType)` — hiện lời mời thách đấu.

#### `-57` `Cmd.CLAN_INVITE`
- Nguồn: `Controller.java:3393–3398`; `GameScr.java:5534`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | UTF | strInvite | |
| 2 | int | clanId | |
| 3 | int | code | mã gửi lại khi chấp nhận |

- Client làm gì: `GameScr.clanInvite(...)` tạo `ClanObject` và hiện lời mời vào bang.

#### `-53` `Cmd.CLAN_INFO`
- Nguồn: `Controller.java:3399–3467`; `readClanMsg` `Controller.java:115`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | int | clanId | -1 = không có bang → xoá clan, `return` |
| 2 | UTF | name | |
| 3 | UTF | slogan | |
| 4 | short | imgID | |
| 5 | UTF | powerPoint | |
| 6 | UTF | leaderName | |
| 7 | ubyte | currMember | |
| 8 | ubyte | maxMember | |
| 9 | byte | myRole | gán `Char.myCharz().role` |
| 10 | int | clanPoint | |
| 11 | byte | level | |
| 12 | Member+ | member | lặp currMember lần, mỗi member: int id, short head, short headIcon, short leg, short body, UTF name, byte role, UTF powerPoint, int donate, int receive_donate, int clanPoint, **int curClanPoint**, int joinTime |
| 13 | ubyte | nMsg | |
| 14 | ClanMsg | message | lặp nMsg lần, xem cấu trúc ClanMsg ở `-51` |

- Client làm gì: dựng `Char.myCharz().clan` và `GameCanvas.panel.myMember`, nạp tin nhắn bang (`ClanMessage`).

#### `-52` `Cmd.CLAN_UPDATE`
- Nguồn: `Controller.java:3468–3528`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 0 = thêm, 1 = xoá, 2 = cập nhật |
| 2 | Member | member | action==0 hoặc 2: int id, short head, short headIcon, short leg, short body, UTF name, byte role, UTF powerPoint, int donate, int receive_donate, int clanPoint, int joinTime (**không có** curClanPoint) |
| 3 | byte | index | action==1: vị trí trong `myMember` |

- Client làm gì: thêm/xoá/thay member trong `GameCanvas.panel.myMember`; action 2 nếu là mình thì cập nhật `Char.myCharz().role`.

#### `-51` `Cmd.CLAN_MESSAGE`
- Nguồn: `Controller.java:3529–3535`; `readClanMsg` `Controller.java:115–169`
- Payload (ClanMsg):

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | type | 0 = chat, 1 = xin đậu, 2 = xin vào bang |
| 2 | int | id | |
| 3 | int | playerId | |
| 4 | UTF | playerName | |
| 5 | byte | role | |
| 6 | int | time | client cộng 1000000000 |
| 7 | UTF | chat | type==0 |
| 8 | byte | color | type==0 |
| 9 | byte | recieve | type==1 |
| 10 | byte | maxCap | type==1 |
| 11 | byte | isNew | type==1; 1 = báo tin mới |

- Client làm gì: thêm vào `ClanMessage` (index 0 = đầu danh sách), bật `GameScr.isNewClanMessage`; type 2 với leader hiện nút Huỷ/Nhận.
- Liên quan gameplay/mod: xin/cho đậu thần trong bang → auto cho đậu.

#### `-50` `Cmd.CLAN_MEMBER`
- Nguồn: `Controller.java:3536–3563`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | n | |
| 2 | Member | member | lặp n lần; cấu trúc như `-52` (không có curClanPoint) |

- Client làm gì: thay `GameCanvas.panel.member`, bật chế độ xem thành viên (`isViewMember`).

#### `-47` `Cmd.CLAN_SEARCH`
- Nguồn: `Controller.java:3564–3595`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | n | 0 = không tìm thấy |
| 2 | int | ID | lặp n lần (2–10) |
| 3 | UTF | name | |
| 4 | UTF | slogan | |
| 5 | short | imgID | |
| 6 | UTF | powerPoint | |
| 7 | UTF | leaderName | |
| 8 | ubyte | currMember | |
| 9 | ubyte | maxMember | |
| 10 | int | date | |

- Client làm gì: gán `GameCanvas.panel.clans[]`, bật `isSearchClan`, vẽ lại tab bang.

#### `-46` `Cmd.CLAN_CREATE_INFO`
- Nguồn: `Controller.java:3596–3630`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 1/3 = danh sách biểu tượng, 4 = đổi icon+slogan |
| 2 | short | n | action==1 hoặc 3 |
| 3 | short | ID | lặp n lần (3–6) |
| 4 | UTF | name | |
| 5 | int | xu | giá vàng |
| 6 | int | luong | giá ngọc |
| 7 | short | imgID | action==4 |
| 8 | UTF | slogan | action==4 |

- Client làm gì: action 1/3 làm mới `ClanImage.vClanImage` và mở tab chọn icon (nếu đã có bang); action 4 cập nhật `Char.myCharz().clan.imgID/slogan`.

#### `-45` `Cmd.SKILL_NOT_FOCUS`
- Nguồn: `Controller.java:3631–3879`; `Char.SetSkillPaint_NEW` `Char.java:5035`; `Char.SetSkillPaint_STT` `Char.java:4907`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | type | 0,1,3,4,5,6,7,8,20,21 |
| 2 | int | charId | người dùng skill |
| 3 | short | skillId | skillNotFocusID / skillTemplateId tuỳ type |
| 4 | byte | frameType | type==20 (dòng 3636) |
| 5 | byte | dir | type==20 |
| 6 | short | timeGong | type==20 |
| 7 | byte | isFly | type==20; != 0 |
| 8 | byte | typePaint | type==20 |
| 9 | byte | typeItem | type==20; tuỳ chọn (try), mặc định -1 |
| 10 | short | targetX | type==21 (dòng 3660) |
| 11 | short | targetY | type==21 |
| 12 | short | timeDame | type==21 |
| 13 | short | rangeDame | type==21 |
| 14 | byte | typePaint | type==21; tuỳ chọn |
| 15 | byte | nObj | type==21; tuỳ chọn |
| 16 | byte | objType | type==21, lặp nObj lần; 0 = mob |
| 17 | byte/int | objId | byte nếu objType==0, ngược lại int |
| 18 | byte | typeItem | type==21; tuỳ chọn |
| 19 | byte | nMob | type==0 (dòng 3704) |
| 20 | byte | mobIndex | type==0, lặp nMob lần (20–21); chỉ số trong `vMob` |
| 21 | byte | seconds | |
| 22 | byte | nChar | type==0 |
| 23 | int | charId | type==0, lặp nChar lần (23–24) |
| 24 | byte | seconds | |
| 25 | short | seconds | type==4 (dòng 3788): mình thì `seconds = value - 1000` |
| 26 | short | seconds | type==7 (dòng 3863) |

- Client làm gì: 20 vẽ skill kiểu mới (`SetSkillPaint_NEW`); 21 vẽ skill có điểm đích và danh sách mục tiêu (`SetSkillPaint_STT`); 0 vẽ skill và, nếu skillId 42–48, đóng băng mob/char (`isFreez`, `freezSeconds`, khoá di chuyển của mình); 1/3 bật/tắt `isCharge`; 4 bắt đầu gồng skill (`useChargeSkill`, xử lý riêng map 170); 5 `stopUseChargeSkill`; 6/8 `setAutoSkillPaint`; 7 gồng với thời gian.
- Liên quan gameplay/mod: biết mình/mob bị đóng băng bao lâu và ai đang gồng chiêu → auto né/đánh.

#### `-44` `Cmd.SHOP`
- Nguồn: `Controller.java:3880–3992`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | shopType | 0 thường, 1 học skill, 2 ký gửi, 3 đổi item đặc biệt, 4 có lý do, 8 có số lượng |
| 2 | ubyte | nTab | |
| 3 | UTF | tabName | lặp nTab lần (3–27); tách bằng "\n" thành 2 dòng |
| 4 | ubyte | maxPage | chỉ khi shopType==2 |
| 5 | ubyte | nItem | |
| 6 | short | templateId | lặp nItem lần (6–27); -1 = ô trống, bỏ qua 7–27 |
| 7 | int | buyCoin | shopType==8 |
| 8 | int | buyGold | shopType==8 |
| 9 | int | quantity | shopType==8 |
| 10 | UTF | reason | shopType==4 |
| 11 | int | buyCoin | shopType==0 |
| 12 | int | buyGold | shopType==0 |
| 13 | long | powerRequire | shopType==1 |
| 14 | short | itemId | shopType==2 |
| 15 | int | buyCoin | shopType==2 |
| 16 | int | buyGold | shopType==2 |
| 17 | byte | buyType | shopType==2 |
| 18 | int | quantity | shopType==2 |
| 19 | byte | isMe | shopType==2 |
| 20 | short | iconSpec | shopType==3 |
| 21 | int | buySpec | shopType==3 |
| 22 | ubyte | nOption | mọi shopType |
| 23 | ItemOption | option | lặp nOption lần |
| 24 | byte | isNew | != 0 → `newItem` |
| 25 | byte | hasPart | 1 thì đọc 26 |
| 26 | short×4 | head, body, leg, bag | chỉ khi hasPart==1; `setPartTemp` |
| 27 | UTF | nameNguoiKyGui | chỉ khi shopType==2 và `TaiptMidlet.VERSION >= 237` (hiện là 248 → luôn đọc) |

- Client làm gì: dựng `Char.myCharz().arrItemShop[tab][]` và `GameCanvas.panel.shopTabName`, `setTypeShop(shopType)`, mở panel (màn rộng thì thêm `panel2` hiển thị thân, trừ ký gửi).
- Liên quan gameplay/mod: giá/tồn kho cửa hàng và ký gửi → auto mua, lọc đồ ký gửi giá rẻ.

---

### Bảng tổng hợp

| cmd | tên | một dòng mô tả |
|---|---|---|
| -112 | CHAGE_MOD_BODY | Đổi/khôi phục thân hình mob |
| -107 | PET_INFO | Trạng thái có đệ tử hoặc thông tin đầy đủ đệ tử |
| -99 | ENEMY_LIST | Danh sách kẻ thù |
| -98 | ANDROID_IAP | Hộp thoại xác nhận thanh toán Yes/No |
| -97 | UPDATE_ACTIVEPOINT | Điểm năng động |
| -96 | TOP | Bảng xếp hạng |
| -95 | MOB_ME_UPDATE | Quái đệ (mobMe): tạo/tấn công/chết/xoá, HP mob |
| -94 | UPDATE_COOLDOWN | Ép thời gian hồi chiêu |
| -93 | BGITEM_VERSION | Phiên bản ảnh nền |
| -92 | SET_CLIENTTYPE | Đặt loại client, xoá RMS |
| -91 | MAP_TRASPORT | Danh sách điểm dịch chuyển capsule |
| -90 | UPDATE_BODY | Đổi head/body/leg, biến khỉ, mặt nạ |
| -88 | SERVERSCREEN | Về màn chọn server |
| -87 | UPDATE_DATA | Gói data game (dart/arrow/effect/image/part/skill) |
| -86 | GIAO_DICH | Giao dịch giữa người chơi |
| -85 | MOB_CAPCHA | Captcha chống bot |
| -84 | MOB_MAX_HP | Max HP của mob theo chỉ số |
| -83 | CALL_DRAGON | Rồng thần xuất hiện/biến mất |
| -82 | TILE_SET | Bảng loại tile (va chạm) |
| -81 | COMBINNE | Nâng cấp/pha lê hoá: mở UI và kết quả |
| -80 | FRIEND | Danh sách bạn, online/offline, xoá bạn |
| -79 | PLAYER_MENU | Sức mạnh của char đang mở menu |
| -77 | SMALLIMAGE_VERSION | Phiên bản icon nhỏ |
| -76 | ARCHIVEMENT | Thành tích |
| -74 | GET_IMAGE_SOURCE | Tải tài nguyên ảnh lớn |
| -70 | BIG_MESSAGE | Thông báo chạy có avatar |
| -69 | MAXSTAMINA | Thể lực tối đa |
| -68 | STAMINA | Thể lực hiện tại |
| -67 | REQUEST_ICON | Ảnh icon theo id |
| -66 | GET_EFFDATA | Dữ liệu + ảnh hiệu ứng |
| -65 | TELEPORT | Hiệu ứng dịch chuyển/ẩn char |
| -64 | UPDATE_BAG | Đổi ba lô của char |
| -63 | GET_BAG | Frame ảnh của ba lô |
| -62 | CLAN_IMAGE | Frame ảnh của biểu tượng bang |
| -61 | UPDATE_CLANID | Đổi clanId của char |
| -60 | PLAYER_ATTACK_PLAYER | Người chơi đánh người chơi (PK) |
| -59 | PLAYER_VS_PLAYER | Lời mời thách đấu |
| -57 | CLAN_INVITE | Lời mời vào bang |
| -53 | CLAN_INFO | Thông tin bang của mình + thành viên + tin nhắn |
| -52 | CLAN_UPDATE | Thêm/xoá/cập nhật thành viên bang |
| -51 | CLAN_MESSAGE | Một tin nhắn bang (chat/xin đậu/xin vào) |
| -50 | CLAN_MEMBER | Danh sách thành viên bang (xem bang khác) |
| -47 | CLAN_SEARCH | Kết quả tìm bang |
| -46 | CLAN_CREATE_INFO | Danh sách biểu tượng bang / đổi slogan |
| -45 | SKILL_NOT_FOCUS | Skill không chỉ định mục tiêu: gồng, đóng băng, vẽ chiêu |
| -44 | SHOP | Nội dung cửa hàng |

Tổng: 46 command (không tính nhóm fall-through ở dòng 2012–2126).

### Các case khó đọc / chưa chắc

1. **Nhóm fall-through dòng 2012–2126**: khoảng 110 nhãn rơi vào `default: break` nên switch thứ nhất không đọc gì. Payload của chúng nằm ở `Controller2.readMessage` hoặc switch thứ hai (`Controller.java:5227`) — ngoài phạm vi. Cần agent còn lại xác nhận mọi nhãn đều có handler thật.
2. **`NinjaUtil.readByteArray(Message)` với `len <= 1`** (`NinjaUtil.java:202`): trả `null` mà không đọc phần thân. Ở `-66 GET_EFFDATA` field đầu là blob giữa message, nên `len == 1` làm lệch stream: `typeData` đọc nhầm. `effectdata.readData(null)` cũng có thể ném lỗi. `-67` không bị lệch vì blob nằm cuối.
3. **`-60 PLAYER_ATTACK_PLAYER` khi attacker là mình** (dòng 3288–3291): client đọc `byte, byte, int` và chỉ lấy đúng 1 targetId. Nếu server gửi `nTarget > 1`, các int còn lại bị đọc thành `hasDamage`... Hiện có try/catch nên không crash. Chưa chắc 2 byte bỏ qua là `skillPaintId` + `nTarget` (suy ra từ nhánh người khác).
4. **`-95 MOB_ME_UPDATE`**: type 2 có thêm một `long` bị bỏ qua, chưa rõ nghĩa (có thể là HP còn lại của target). Bản C# cũ đọc HP bằng `readInt3Byte`, bản này đọc `long`, nên lệch phiên bản. Type 4 không được xử lý. Ở type 5, `mob15` có thể null → NPE (bị bắt ở catch ngoài).
5. **`-84 MOB_MAX_HP`**: key là chỉ số trong `GameScr.vMob`, không phải mobId. Nếu không tìm thấy mob thì `long` không được đọc (cuối message, vô hại).
6. **`-53 CLAN_INFO` và `-52/-50`**: cấu trúc Member khác nhau. CLAN_INFO có thêm `int curClanPoint` trước `joinTime`, hai cmd kia thì không. Đã đối chiếu code, không phải lỗi đọc.
7. **`-80 FRIEND`**: thứ tự `bool isOnline` rồi `UTF power`, ngược với `-99 ENEMY_LIST` (`UTF info` rồi `bool`). Đã đối chiếu code, đúng như vậy.
8. **`-59 PLAYER_VS_PLAYER`**: `int` thứ 2 bị bỏ qua. C# truyền nó vào `player_vs_player`, chưa rõ nghĩa (tiền cược?).
9. **`-83 CALL_DRAGON`**: `short` thứ 2 (tên `bgRID` theo C#) và `UTF` đều bị bỏ qua.
10. **`-85 MOB_CAPCHA`**: chưa chắc `capchaKeys` là đáp án hay chỉ là bảng phím. Client chỉ dùng độ dài của nó để cấp phát `keyCapcha`.
11. **`-65 TELEPORT`**: `type == 0` bị `break` ở dòng 3183, nên các nhánh `b18 == 0` phía sau là dead code. Nhánh người khác với `type == 2` không kiểm tra null (`c37.hide()`).
12. **`-81 COMBINNE`**: 3 short cuối (`npcTemplateId`, x, y) là tuỳ chọn và nằm trong try/catch. Server cũ có thể không gửi; khi đó mặc định NPC 21.
13. **`-45 SKILL_NOT_FOCUS` type 20/21**: nhiều field cuối là tuỳ chọn (try/catch). Ở type 0, khoảng skillId 42–48 được coi là skill đóng băng; tên skill chưa xác minh.
14. **`-44 SHOP`**: `nameNguoiKyGui` phụ thuộc `TaiptMidlet.VERSION >= 237` (`TaiptMidlet.java:9` = 248). Server cho client cũ hơn sẽ không gửi field này.
15. **`-87 UPDATE_DATA`**: sau `createData`, client `reset` stream rồi đọc lại toàn bộ vào `abyte`, nhưng mảng này không được dùng.


# 4. Server→client, phần 2


Phạm vi: `src/dragonboy250/java/nro/net/Controller.java`
- `onMessage(Message)`: các case từ dòng 3993 (`USE_ITEM`) tới hết switch thứ nhất (5225), toàn bộ switch thứ hai (5227–5760).
- `onMessage(DataInputStream)` (5855–5909): dữ liệu skill/nClass.
- Các multiplexer: `messageNotMap` (270–522), `messageNotLogin` (823–844), `messageSubCommand` (1241–1839).
- Các helper được gọi để đọc payload: `readItemOption` (18), `onMessage(Char,Message)` (34), `readCmdExtraBig` (95), `readGetImgByName` (175), `createData` (191), `readArrHead` (203), `loadItemNew` (537), `readFrameNewBoss` (629), `readViewCharItemInfo` (729), `readOptExtra` (749), `loadInfoMap` (846), `readInfoPhuBan` (1859), `readCharList` (1932), `createMap` (1951), `readUpdateSkill` (5772), `readOpt` (5919); ngoài Controller: `GameScr.openUIZone` (GameScr.java:1470), `ServerListScreen.getServerList` (ServerListScreen.java:189), `NinjaUtil.readByteArray` (NinjaUtil.java:77, 199).

Case `Cmd.SHOP` (-44) bắt đầu ở dòng 3880 (trước 3900) nên thuộc phạm vi agent kia, không đặc tả ở đây.

Quy ước kiểu: `byte` = `readByte()` (có dấu), `ubyte` = `readUnsignedByte()`, `ushort` = `readUnsignedShort()`, `short`/`int`/`long` = big-endian DataInputStream, `UTF` = `readUTF()` (2 byte độ dài + modified UTF-8), `bool` = `readBoolean()`. "Tùy chọn" = field đọc trong khối `try { } catch {}` nên server có thể bỏ (client nuốt lỗi, giữ giá trị cũ/mặc định).

---

### 0. Cơ chế dispatch cần biết trước

1. **`Controller2.readMessage(msg)` chạy trước** (`Controller.java:2000`) trên cùng stream. Các id do Controller2 xử lý: -128, -127, -126, -125, -124, -123, -122, -121, -120, -119, -117, -116, -115, -113, -111, -110, -106, -105, -103, -102, -101, -100, -89, 31, 42, 48, 51, 52, 93, 100, 101, 102, 113, 114, 121–125, 127 (Controller2.java:133–1033). Đã kiểm tra (verified): **không id nào trùng** với các id trong phạm vi tài liệu này, nên không có chuyện đọc stream hai lần.
2. **Hai switch nối tiếp.** Switch thứ nhất (`label4972`, 2002–5225): case nào kết thúc bằng `break` hoặc `break label4972` sẽ **rơi tiếp vào switch thứ hai** (5227). Switch thứ hai xử lý 25 id; 24 id trong đó nằm trong khối case rỗng `2012–2125` của switch 1 (chỉ `break`), nên switch 2 mới là handler thật. Riêng id **66** có handler ở cả hai: switch 1 (5058) gọi `readGetImgByName`, sau đó switch 2 (5697) chỉ log "ME DIE XP DOWN NOT IMPLEMENT" — vô hại.
3. Mọi case đều nằm trong `try/catch(Exception)`; lỗi đọc thiếu byte bị nuốt, phần còn lại của message bị bỏ (5761). `finally` luôn `msg.cleanup()`.

#### Bảng main cmd → multiplexer / sub-dispatcher

| main cmd | Cmd | Hàm | Byte sub đầu tiên |
|---|---|---|---|
| -30 | `SUB_COMMAND` | `messageSubCommand` (`Controller.java:4305` → `:1241`) | `byte` |
| -29 | `NOT_LOGIN` | `messageNotLogin` (`:4308` → `:823`) | `byte` |
| -28 | `NOT_MAP` | `messageNotMap` (`:4311` → `:270`) | `byte` |
| 24 | `OPTION_HAT` | `readOpt` (`:4661` → `:5919`), sub 127 → `readOptExtra` (`:749`) | `byte` |
| 12 | (chưa đặt tên) | `readCmdExtraBig` (`:4651` → `:95`) | `byte` (chỉ 0) |
| 20 | `PHUBANG_INFO` | `readInfoPhuBan` (`:4658` → `:1859`) | `byte` |
| 112 | `SPEACIAL_SKILL` | inline `:5188` | `byte` (0/1) |
| -37/-36/-35/-34 | `BODY`/`BAG`/`BOX`/`MAGIC_TREE` | inline | `byte` action |

---

### 1. Cấu trúc dùng chung

#### S1. `ItemOption` — `readItemOption` (`Controller.java:18`)
| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | optionTemplateId | -1 ⇒ trả về null (vẫn đọc int) |
| 2 | int | param | |

#### S2. Mục item (Item entry) — dùng trong `ME_LOAD_ALL`, `BODY`, `BAG`, `BOX`
| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | templateId | -1 ⇒ ô trống, **không đọc các field sau** |
| 2 | int | quantity | |
| 3 | UTF | (bỏ qua) | đọc rồi vứt (thường là info) |
| 4 | UTF | (bỏ qua) | đọc rồi vứt (thường là content) |
| 5 | ubyte hoặc byte | nOption | kiểu từng chỗ ghi rõ trong mục tương ứng |
| 6.. | S1 × nOption | itemOption[] | |

#### S3. `CharInfo` — `onMessage(Char c, Message msg)` (`Controller.java:34`)
Dùng bởi `-30/7 PLAYER_LOAD_ALL` và `-5 PLAYER_ADD`.
| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | clevel | |
| 2 | bool | isInvisiblez | |
| 3 | byte | cTypePk | |
| 4 | byte | nClass index | `GameScr.nClass[idx]` |
| 5 | byte | cgender | |
| 6 | short | head | |
| 7 | UTF | cName | |
| 8 | long | cHP | 0 ⇒ statusMe=14 (chết) |
| 9 | long | cHPFull | |
| 10 | short | body | -1 ⇒ body mặc định |
| 11 | short | leg | -1 ⇒ leg mặc định |
| 12 | short | bag | |
| 13 | byte | (bỏ qua) | |
| 14 | short | cx | |
| 15 | short | cy | |
| 16 | short | eff5BuffHp | |
| 17 | short | eff5BuffMp | |
| 18 | byte | nEff | |
| 19.. | {byte templateId, int timeStart, int timeLength, short param} × nEff | vEffChar | `EffectChar(byte,int,int,short)` |
Trả về `false` nếu lỗi (khi đó `PLAYER_ADD` bỏ qua đoạn giữa nhưng vẫn đọc tiếp cờ — xem mục -5).

#### S4. Thứ tự tham số `ItemMap`
- `ItemMap(short itemMapId, short itemTemplateId, int fromX, int fromY, int toX, int toY)` (ItemMap.java:44) — dùng khi rơi đồ: wire là `short itemMapId, short templateId, short toX, short toY` (fromX/fromY lấy từ vị trí mob/char).
- `ItemMap(int ownerId, short itemMapId, short itemTemplateId, int x, int y, short radius)` (ItemMap.java:70) — dùng trong `ITEMMAP_ADD` và `loadInfoMap`.

#### S5. Mảng byte có độ dài
- `NinjaUtil.readByteArray(Message)` (NinjaUtil.java:199): `int len`; **chỉ đọc `len` byte khi `len > 1`**, ngược lại trả null. Nếu server gửi len == 1 thì 1 byte đó không bị đọc ⇒ lệch stream (xem nghi vấn).
- `NinjaUtil.readByteArray(DataInputStream)` (NinjaUtil.java:77): `int len` + `bytes[len]`, luôn đọc.

---

### 2. Luồng đăng nhập (timeline)

1. Client kết nối → gửi `NOT_LOGIN/CLIENT_INFO` (client type, zoom, w, h, platform `"…|2.5.0"`) (`Controller.java:224–264`).
2. Server trả **`-29/2`** — chuỗi danh sách server (link) + cờ nạp tiền (mục `-29/2` bên dưới). Hoặc đường thay thế **`24/127` EXTRA_LINK** (danh sách server + nhân vật xem trước mỗi server, `readOptExtra`).
3. Client gửi `NOT_LOGIN/LOGIN` (user, pass, version "2.5.0", type).
4. Kết quả:
   - **`-102 LOGINFAIL`** (Controller2.java:547, ngoài phạm vi dòng): `byte`; ==1 ⇒ `isLogin2=false`, đăng nhập lại bằng acc/pass đã lưu.
   - **`-101 LOGIN2`** (Controller2.java:555, ngoài phạm vi dòng): `UTF token` ⇒ lưu RMS `"userAo"+ipSelect`, rồi tự login bằng token với pass rỗng, type 1 (tài khoản ảo/chơi ngay).
   - **`-26 DIALOG_MESSAGE`**: UTF lỗi → hộp thoại OK, quay về màn chọn server.
   - **`1`**: kết quả đăng ký (xoá userAo, login lại).
5. **`-28/4 UPDATE_VERSION`**: so 4 version (data/map/skill/item); nếu lệch thì client gửi yêu cầu cập nhật → server trả `-87 UPDATE_DATA` (ngoài phạm vi, đọc bằng `createData` `:191`), `-28/6`, `-28/7`, `-28/8` (hoặc `12/0`). Khi đủ, `GameScr.readOk()` gửi `NOT_MAP/CLIENT_OK`.
6. **`0`** danh sách nhân vật → chọn nhân vật; hoặc **`2`** chưa có nhân vật → màn tạo nhân vật.
7. **`-30/0 ME_LOAD_ALL`** — toàn bộ thông tin nhân vật của mình; client gửi lại `-41 UPDATE_CAPTION(gender)`, server trả **`-41`** danh sách tên cấp.
8. **`-24 MAP_INFO`** — vào map (nếu thiếu tile map thì qua `-28/10`).

---

### 3. Multiplexer `-29 NOT_LOGIN` — `messageNotLogin` (`Controller.java:823`)

Chỉ có một sub được xử lý; sub khác bị bỏ qua (switch không có default thực thi gì).

#### `-29/2` `CLIENT_INFO` (phản hồi: link danh sách server)
- Nguồn: `Controller.java:826–835` → `ServerListScreen.getServerList` (`ServerListScreen.java:189–223`)
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | UTF | linkDefault | chuỗi danh sách server, ngữ pháp bên dưới; gán `ServerListScreen.linkDefault` |
| 2 | byte | canNapTien | **tùy chọn**; `==1` ⇒ `Panel.canNapTien=true` |

Ngữ pháp `linkDefault` (tách bằng `,` sau `trim()`):
```
server_0,server_1,...,server_{n-1},<language>,<serverPriority>
server_i = name:ip:port:lang[:typeSv[:isNew]]
```
- Token áp chót (`astring[len-2]`) là byte ngôn ngữ ⇒ `mResources.loadLanguague(...)`.
- Token cuối là `serverPriority` (byte).
- Mỗi server: `name`, `address`, `port` (short), `language` (byte), `typeSv` (byte, mặc định 0), `isNew` (byte, mặc định 0). Sau đó `saveIP()` lưu RMS.
- Client làm gì: thay danh sách server hiển thị bằng danh sách server gửi, đặt cờ `isGetClientInfo = true`.
- Liên quan gameplay/mod: đây là điểm server "đẩy" danh sách IP/port, mod có thể chặn/ghi đè để khoá server cố định.

---

### 4. Multiplexer `-28 NOT_MAP` — `messageNotMap` (`Controller.java:270`)

Byte đầu tiên là sub. Các sub 5, 9, 11, 12, 13, 14, 15, 19, 21–34 và default: không làm gì (`:388–411`).

#### `-28/4` `Cmd.UPDATE_VERSION`
- Nguồn: `Controller.java:275–387`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | vsData | version data (dart/arrow/effect/image/part/skill-paint) |
| 2 | byte | vsMap | version map/npc/mob template |
| 3 | byte | vsSkill | version skill template |
| 4 | byte | vsItem | version item template |
| 5 | byte | (bỏ qua) | |
| 6 | byte | nExp | |
| 7.. | long × nExp | GameScr.exps[] | ngưỡng exp/sức mạnh theo cấp |

- Client làm gì: lưu tài khoản; nếu `loginScr.isLogin2` thì **xoá acc/pass** đã lưu, ngược lại xoá token `"userAo"+ipSelect` (`:289–294`). So từng version server với version client (`vcData/vcMap/vcSkill/vcItem`): lệch thì gửi `UPDATE_DATA`(-87)/`NOT_MAP UPDATE_MAP`/`UPDATE_SKILL`/`UPDATE_ITEM`; trùng thì nạp từ RMS (`NRmap`, `NRskill`, `NRitem0/1/100/101`). Cuối cùng gọi `GameScr.readOk()` (gửi `CLIENT_OK` khi cả 4 version khớp) hoặc gửi thẳng `clientOk()` nếu đã `isLoadAllData`. Các byte 6–7 được đọc **sau** khi xử lý version.
- Liên quan gameplay/mod: ép version khác để buộc client tải lại toàn bộ template; mảng `exps` quyết định thanh % cấp.

#### `-28/6` `Cmd.UPDATE_MAP` — template map/NPC/mob
- Nguồn: `Controller.java:412–426` → `createMap(DataInputStream)` (`:1951–1991`)
- Payload (toàn bộ phần còn lại cũng được lưu nguyên khối vào RMS `NRmap`):

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | vcMap | version map mới |
| 2 | short | nMap | |
| 3.. | UTF × nMap | TileMap.mapNames[] | tên map theo mapId |
| 4 | byte | nNpcTemplate | |
| 5.. | lặp nNpcTemplate: | NpcTemplate | npcTemplateId = chỉ số vòng lặp |
| 5a | UTF | name | |
| 5b | short | headId | |
| 5c | short | bodyId | |
| 5d | short | legId | |
| 5e | byte | nMenu | |
| 5f | lặp nMenu: `byte nItem` + `UTF × nItem` | menu[][] | menu mặc định của NPC |
| 6 | short | nMobTemplate | |
| 7.. | lặp nMobTemplate: | MobTemplate | id = chỉ số |
| 7a | byte | type | 0 = đứng đất, khác 0 = bay |
| 7b | UTF | name | |
| 7c | long | hp | |
| 7d | byte | rangeMove | |
| 7e | byte | speed | |
| 7f | byte | dartType | |

- Client làm gì: dựng bảng tên map, NPC template, mob template; lưu `NRmap` và `NRmapVersion`; `LoginScr.isUpdateMap=false`, gọi `readOk()`.
- Liên quan gameplay/mod: nguồn tên map (dùng cho XMap/auto đi map) và HP gốc mob.

#### `-28/7` `Cmd.UPDATE_SKILL` — template skill / nClass
- Nguồn: `Controller.java:427–440` → `onMessage(DataInputStream)` (`:5855–5909`)
- Payload (cả khối lưu vào RMS `NRskill`):

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | vcSkill | |
| 2 | byte | nSkillOption | |
| 3.. | UTF × nSkillOption | (tên SkillOptionTemplate, bị bỏ) | chỉ tạo object rỗng |
| 4 | byte | nClass | |
| 5.. | lặp nClass: | NClass | classId = chỉ số (0 Trái Đất, 1 Namek, 2 Xayda theo thông lệ — chưa chắc trong code) |
| 5a | UTF | (tên class, bỏ) | |
| 5b | byte | nSkillTemplate | |
| 5c.. | lặp nSkillTemplate: | SkillTemplate | |
| | byte | id | |
| | UTF | name | |
| | byte | maxPoint | |
| | byte | manaUseType | |
| | byte | type | 1–4 là skill đánh (vào `vSkillFight`) |
| | short | iconId | |
| | UTF | damInfo | |
| | UTF | description | cắt dòng theo font |
| | byte | nSkill (level) | |
| | lặp nSkill: | Skill | thêm vào `Skills` (map skillId → Skill) |
| | short | skillId | |
| | byte | point | level |
| | long | powRequire | |
| | short | manaUse | |
| | int | coolDown | ms |
| | short | dx | tầm X |
| | short | dy | tầm Y |
| | byte | (bỏ, maxFight) | |
| | short | damage | |
| | short | (bỏ, price) | |
| | UTF | moreInfo | |

- Client làm gì: dựng `GameScr.nClass[]` và bảng `Skills`; mọi chỗ khác chỉ gửi `skillId` (short) để tham chiếu.
- Liên quan gameplay/mod: `coolDown`, `dx/dy`, `manaUse` dùng cho auto-skill/auto-train của mod.

#### `-28/8` `Cmd.UPDATE_ITEM` — template item (từng phần)
- Nguồn: `Controller.java:441–451` → `loadItemNew(d, true)` (`:537–627`)
- Payload chung:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | vcItem | |
| 2 | byte | type | 0 / 1 / 100 / 101 (2 bị bỏ qua) |
| 3.. | tuỳ `type` | | bảng dưới |

`type = 0` — option template (lưu `NRitem0`):
| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| a | short | nOption | |
| b | lặp nOption: `UTF name`, `byte type` (byte bị bỏ) | iOptionTemplates[i] | id = chỉ số |
| c | short | nTypeOverride | **tùy chọn** |
| d | lặp: `short optionId`, `ubyte type` | iOptionTemplates[id].type | |

`type = 1` — item template (lưu `NRitem1` + `NRitemVersion`):
| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| a | short | nItem | id = chỉ số |
| b | lặp nItem: | ItemTemplate(ItemTemplate.java:14) | |
| | byte | type | 0 áo, 1 quần, 6 đậu thần, 9 vàng, 10 ngọc, 34 hồng ngọc… |
| | byte | gender | |
| | UTF | name | |
| | UTF | description | |
| | byte | level | |
| | int | powerRequire | |
| | short | iconId | |
| | short | part | |
| | bool | isUpToUp | |

`type = 100` — `Char.partAnimFrames` qua `readArrHead` (`:203`) (lưu `NRitem100`):
| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| a | short | n | |
| b | lặp n: `byte m` + `short × m` | int[n][m] | |

`type = 101` — `Char.flyAnimHeadIds` (lưu `NRitem101`):
| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| a | short | n | |
| b | short × n | headId | lỗi ⇒ mảng rỗng |

- Client làm gì: thay bảng template item/option; lưu RMS để lần sau khỏi tải. `UPDATE_ITEM` không tự gọi `readOk()` — main cmd 12 (bên dưới) mới gọi.
- Liên quan gameplay/mod: tên item, `type` (để nhận đồ vàng/ngọc khi nhặt), `iconId`.

#### `-28/10` `Cmd.REQUEST_MAPTEMPLATE` — tile map
- Nguồn: `Controller.java:452–489`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | byte | tmw | chiều rộng (tile) |
| 2 | byte | tmh | chiều cao |
| 3.. | ubyte × (tmw·tmh) | TileMap.maps[] | đọc `byte` rồi +256 nếu âm |

- Client làm gì: nạp lưới tile rồi **tiếp tục phân tích message `MAP_INFO` đã lưu ở `this.messWait`** (`loadInfoMap(messWait)` + byte tùy chọn `isMapDouble` đọc từ messWait). Trình tự: `-24 MAP_INFO` → `TileMap.loadMapFromResource` lỗi → client lưu msg vào `messWait`, gửi `NOT_MAP/REQUEST_MAPTEMPLATE(mapId)` → server trả `-28/10` → client parse tiếp `messWait`.
- Liên quan gameplay/mod: map tuỳ biến của server private đi qua đường này.

#### `-28/16` `Cmd.INPUT_CARD`
- Nguồn: `Controller.java:490–492`. Payload: không có.
- Client làm gì: mở màn nạp thẻ `MoneyCharge`.

#### `-28/17` `Cmd.CLEAR_TASK`
- Nguồn: `Controller.java:493–496`. Payload: không có.
- Client làm gì: `Char.clearTask()` — xoá nhiệm vụ hiện tại.

#### `-28/18` `Cmd.CHANGE_NAME`
- Nguồn: `Controller.java:497–502`
- Payload: `| 1 | int | charId | tham số gửi lại khi đổi tên |`
- Client làm gì: mở hộp nhập tên mới (`mResources.charNeedRename`), xác nhận gửi `NOT_MAP/CHANGE_NAME`. Code decompile gọi `((InputDlg)null).show(...)` ⇒ NPE ngay — **chưa chắc**, nhiều khả năng decompiler mất tham chiếu tới field tĩnh (vd. `GameCanvas.inputDlg`).

#### `-28/20` `Cmd.UPDATE_PK`
- Nguồn: `Controller.java:503–506`
- Payload: `| 1 | byte | cPk | điểm PK của mình |`
- Client làm gì: cập nhật và in "điểm PK của bạn là …".

#### `-28/35` `NOT_USEACC` (decompiler ghi `35`)
- Nguồn: `Controller.java:507–511`
- Payload: `| 1 | UTF | info | |`
- Client làm gì: đóng hộp thoại, reset nút, hiện thông báo ở `info1`.

#### `-28/36` `Cmd.ME_LOAD_ACTIVE`
- Nguồn: `Controller.java:512–514`
- Payload: `| 1 | byte | loadMeActive | |`
- Client làm gì: gán `GameScr.loadMeActive` (cờ khoá/kích hoạt tài khoản; client không dùng thêm trong file này).

---

### 5. Multiplexer `-30 SUB_COMMAND` — `messageSubCommand` (`Controller.java:1241`)

Byte đầu là sub (`int i = readByte()`). Các sub 3, 16, 17, 18, 20, 21, 22, 24–34, 36–60 và default: không làm gì (`:1464–1508`). Tên Cmd decompiler gán (do trùng giá trị) ghi trong "Nguồn"; tiêu đề dùng tên đúng ngữ nghĩa.

#### `-30/0` `Cmd.ME_LOAD_ALL` — thông tin đầy đủ nhân vật của mình (sau khi chọn nhân vật)
- Nguồn: `Controller.java:1246–1437` (decompiler ghi `Cmd.LOGIN`)
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | int | charID | |
| 2 | byte | ctaskId | |
| 3 | byte | cgender | |
| 4 | short | head | |
| 5 | UTF | cName | |
| 6 | byte | cPk | |
| 7 | byte | cTypePk | |
| 8 | long | cPower | sức mạnh |
| 9 | short | eff5BuffHp | |
| 10 | short | eff5BuffMp | |
| 11 | byte | nClass index | |
| 12 | byte | nSkill | |
| 13.. | short × nSkill | skillId | tra `Skills.get` |
| 14 | long | xu | vàng |
| 15 | int | luongKhoa | hồng ngọc |
| 16 | int | luong | ngọc |
| 17 | byte | nBody | |
| 18.. | S2 × nBody, nOption = **ubyte** | arrItemBody | item type 0 → body = part, type 1 → leg = part |
| 19 | byte | nBag | |
| 20.. | S2 × nBag, nOption = **byte** | arrItemBag | đếm đậu thần (type 6), capsule 193/194 |
| 21 | byte | nBox | |
| 22.. | S2 × nBox, nOption = **byte** | arrItemBox | |
| 23 | short | nHead | |
| 24.. | {short idHead, short idAvatar} × nHead | Char.idHead/idAvatar | bảng đầu → avatar |
| 25 | short | charId[gender][0] | id NPC/avatar theo hành tinh (dùng cho popup NPC ảo) |
| 26 | short | charId[gender][1] | |
| 27 | short | charId[gender][2] | |
| 28 | byte | isNhapThe | ==1 ⇒ đang hợp thể |
| 29 | int | serverTime (giây) | `deltaTime = now - x*1000` |
| 30 | byte | isNewMember | |
| 31 | short | idAuraEff | **tùy chọn** |
| 32 | byte | idEff_Set_Item | **tùy chọn** |
| 33 | short | idHat | **tùy chọn** |

- Client làm gì: reset danh sách char/item trên map, dựng lại toàn bộ trạng thái nhân vật; gửi `-41 UPDATE_CAPTION(gender)` để lấy tên cấp.
- Liên quan gameplay/mod: nguồn chuẩn cho id nhân vật, túi đồ, rương, skill — mod auto đọc ở đây.

#### `-30/1` `Cmd.ME_LOAD_CLASS`
- Nguồn: `Controller.java:1438–1444` (decompiler ghi `Cmd.REGISTER`)
- Payload: `| 1 | byte | nClass index |` · `| 2 | long | cTiemNang | tiềm năng |`
- Client làm gì: đổi class, xoá danh sách skill và `myskill`.

#### `-30/2` `Cmd.ME_LOAD_SKILL`
- Nguồn: `Controller.java:1445–1463` (decompiler ghi `Cmd.CLIENT_INFO`)
- Payload: `| 1 | byte | n |` · `| 2.. | short × n | skillId |`
- Client làm gì: hồi đầy HP/MP nếu chưa chết, nạp lại danh sách skill và sắp xếp.

#### `-30/4` `Cmd.ME_LOAD_INFO`
- Nguồn: `Controller.java:1509–1518` (decompiler ghi `Cmd.REGISTER_IMAGE`)
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | long | xu | |
| 2 | int | luong | |
| 3 | long | cHP | |
| 4 | long | cMP | |
| 5 | int | luongKhoa | |

- Client làm gì: cập nhật tiền, HP, MP của mình.

#### `-30/5` `Cmd.ME_LOAD_HP`
- Nguồn: `Controller.java:1519–1549`. Payload: `| 1 | long | cHP |`
- Client làm gì: cập nhật HP, bay chữ +/− HP.
- Liên quan gameplay/mod: mốc để auto ăn đậu.

#### `-30/6` `Cmd.ME_LOAD_MP`
- Nguồn: `Controller.java:1550–1578`. Payload: `| 1 | long | cMP |`
- Client làm gì: cập nhật KI, bay chữ +/− KI.

#### `-30/7` `Cmd.PLAYER_LOAD_ALL`
- Nguồn: `Controller.java:1579–1600` → S3 (`:34`)
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | int | charId | không có trên map ⇒ bỏ cả message |
| 2 | int | clanID | -2 ⇒ `isCopy` (phân thân) |
| 3.. | S3 | CharInfo | |
| n | short | idAuraEff | **tùy chọn** |
| n+1 | byte | idEff_Set_Item | **tùy chọn** |
| n+2 | short | idHat | **tùy chọn** |

- Client làm gì: cập nhật toàn bộ thông tin một người chơi khác.

#### `-30/8` `Cmd.PLAYER_SPEED`
- Nguồn: `Controller.java:1601–1608`. Payload: `int charId`, `byte cspeed`.

#### `-30/9` `Cmd.PLAYER_LOAD_LEVEL`
- Nguồn: `Controller.java:1609–1617`. Payload: `int charId`, `long cHP`, `long cHPFull`.

#### `-30/10` `Cmd.PLAYER_LOAD_VUKHI`
- Nguồn: `Controller.java:1618–1633`
- Payload: `int charId`, `long cHP`, `long cHPFull`, `short eff5BuffHp`, `short eff5BuffMp`, `short wp` (-1 ⇒ vũ khí mặc định).

#### `-30/11` `Cmd.PLAYER_LOAD_AO`
- Nguồn: `Controller.java:1634–1649`
- Payload: `int charId`, `long cHP`, `long cHPFull`, `short eff5BuffHp`, `short eff5BuffMp`, `short body` (-1 ⇒ mặc định).

#### `-30/12` `Cmd.PLAYER_LOAD_QUAN`
- Nguồn: `Controller.java:1650–1665`
- Payload: `int charId`, `long cHP`, `long cHPFull`, `short eff5BuffHp`, `short eff5BuffMp`, `short leg` (-1 ⇒ mặc định).

#### `-30/13` `Cmd.PLAYER_LOAD_BODY`
- Nguồn: `Controller.java:1666–1682`
- Payload: `int charId` (có thể là chính mình), `long cHP`, `long cHPFull`, `short eff5BuffHp`, `short eff5BuffMp`.

#### `-30/14` `Cmd.PLAYER_LOAD_HP`
- Nguồn: `Controller.java:1683–1705`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | int | charId | |
| 2 | long | cHP | |
| 3 | byte | effType | 1 ⇒ hiệu ứng hồi máu (eff 11, 104); 2 ⇒ `doInjure()` |
| 4 | long | cHPFull | **tùy chọn** |

#### `-30/15` `Cmd.PLAYER_LOAD_LIVE`
- Nguồn: `Controller.java:1706–1719`
- Payload: `int charId`, `long cHP`, `long cHPFull`, `short cx`, `short cy`.
- Client làm gì: hồi sinh người chơi khác tại (cx, cy) với hiệu ứng 109.

#### `-30/19` `Cmd.BOX_SORT`
- Nguồn: `Controller.java:1720–1722`. Payload: không có.
- Client làm gì: gộp/sắp xếp item trong rương (`stackBoxItems`).

#### `-30/23` `Cmd.ME_ADD_SKILL`
- Nguồn: `Controller.java:1723–1731`. Payload: `| 1 | short | skillId |`
- Client làm gì: thêm skill; trừ skillId 0, 14, 28 thì in "Bạn đã học …".

#### `-30/35` `Cmd.UPDATE_TYPE_PK` (decompiler ghi `35`)
- Nguồn: `Controller.java:1732–1778`
- Payload: `| 1 | int | charId |` · `| 2 | byte | cTypePk | chỉ đọc nếu charId là mình hoặc có trên map |`
- Client làm gì: đổi kiểu PK (cờ/đồ sát); map 130 hoặc đang VS thì bắt đầu đếm ngược PvP; nếu người kia đang tấn công mình thì focus vào họ.
- Liên quan gameplay/mod: auto né/đánh người theo cTypePk.

#### `-30/61` `Cmd.LOAD_RMS`
- Nguồn: `Controller.java:1779–1802`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | UTF | key | `"KSkill"`, `"OSkill"`, `"CSkill"` |
| 2 | int | len | |
| 3 | bytes[len] | data | len == 0 ⇒ null |

- Client làm gì: khôi phục cấu hình phím skill / skill trên màn hình / skill hiện tại đã lưu phía server.

#### `-30/62` `Cmd.ME_UPDATE_SKILL`
- Nguồn: `Controller.java:1803–1806` → `readUpdateSkill` (`:5772–5853`)
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | skillId | |
| 2 | byte | mode | **tùy chọn**, mặc định -1 |
| 3a | short | curExp | khi mode = 0 |
| 3b | byte | skin | khi mode = 1: nạp ảnh `Skills_<tpl>_<skin>_<0..19>` |

- Client làm gì: mode -1 ⇒ nâng cấp skill lên `Skills.get(skillId)` và thay ở mọi chỗ (vSkill, vSkillFight, onScreenSkill, keySkill, myskill), in thông báo.

#### `-30/63` `Cmd.GET_PLAYER_MENU`
- Nguồn: `Controller.java:1807–1829`
- Payload: `| 1 | byte | n | ≤0 ⇒ bỏ |` · lặp n: `UTF caption`, `UTF caption2`, `short menuId`.
- Client làm gì: dựng menu thao tác trên người chơi đang focus (tab player menu).

---

### 6. Sub-dispatcher `24 OPTION_HAT` — `readOpt` (`Controller.java:5919`)

#### `24/0` set mũ
- Payload: `short idHat`. Client gán `Char.myCharz().idHat`.

#### `24/2` banner nhân vật
- Payload: `int charId`, `byte b1`, `short bannerId` (ép về byte). Client lưu `"<bannerId>,<b1>"` vào `GameCanvas.hashCharBanner`, nạp ảnh `banner_<id>`.

#### `24/3` ảnh nước nền
- Payload: `short imageId` ⇒ `BackgroudEffect.waterImageId`.

#### `24/4` chữ chạy
- Payload: `UTF text` ⇒ thêm vào `GameCanvas.vRunText`.

#### `24/5` Chiến trường (CT) — sub thứ hai `byte s`
| s | Payload | Ý nghĩa |
|---|---|---|
| 0 | `UTF teamName`, `byte nTeamA` | `ctTeamName`, `nTop = ctTeamB = n`, `ctTeamTotal = n·2`, tắt vẽ CT |
| 1 | `int timeSec` (ép byte), `byte floor` | `ctFloor`, `ctTimeEnd`, bật vẽ CT |
| 2 | `byte nTop`, `byte ctTeamB`, `byte n`, lặp n: `byte`, `UTF`, `short`, `int` | bảng xếp hạng CT (`vCtTop`, chuỗi nối bằng `|`) |
| 3 | không | client **gửi lại** `OPTION_HAT(5, 3)` cho server, tắt CT |
| 4 | `byte waitCount`, `byte waitMax` | hàng đợi |

#### `24/127` EXTRA_LINK — `readOptExtra` (`Controller.java:749–821`)
| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | UTF | linkDefault | cùng ngữ pháp như `-29/2`, gọi `getServerList` |
| 2 | byte | nSv | |
| 3.. | lặp nSv: `byte typeClass` | | nếu `typeClass >= 0` đọc tiếp: |
| | short | head | |
| | short | body | |
| | short | leg | |
| | short | bag | |
| | UTF | cName | nhân vật xem trước trên server i |
- Client làm gì: lưu danh sách server + nhân vật xem trước (`saveExtraLink`); nếu không có nhân vật, acc, hay userAo thì tự login server đã chọn; nếu có nhân vật trên server đã chọn thì vào màn chọn nhân vật `selectCharScr`, ngược lại mở màn chọn server.
- Sub khác (1, 6–126…) tới `readOptExtra` nhưng chỉ 127 được xử lý.

---

### 7. Main cmd 12 và 20

#### `12` (chưa đặt tên; C#: extra big) — `readCmdExtraBig`
- Nguồn: `Controller.java:4651–4657` → `:95–105` → `loadItemNew(reader, true)` (`:537`)
- Payload: `| 1 | byte | sub | chỉ 0 được xử lý |` · `| 2.. | xem -28/8 | item template block (vcItem, type, …) |`
- Client làm gì: nạp item template (giống `-28/8`), rồi **luôn** đặt `isUpdateItem=false`, gọi `readOk()` và đóng dialog.
- Liên quan gameplay/mod: đường thứ hai để gửi item template (một message lớn).

#### `20` `Cmd.PHUBANG_INFO` — `readInfoPhuBan` (`Controller.java:1859–1930`)
Byte đầu `pbType`; chỉ xử lý khi `pbType == 0`. Byte thứ hai `act`:
| act | Payload | Ý nghĩa |
|---|---|---|
| 0 | `short mapIdPaint` (ép byte), `UTF team1`, `UTF team2`, `int pointLimit`, `short timeLimit`, `byte maxLife` | tạo `InfoPhuBan` |
| 1 | `int point1` (ép byte), `int point2` | cập nhật điểm |
| 2 | `byte result` | 1 thắng / 2 thua ⇒ hiệu ứng kết thúc, xoá info |
| 4 | `byte life1`, `byte life2` | cập nhật mạng |
| 5 | `short maxTime` (ép byte) | đặt thời gian, bắt đầu đếm |
- Liên quan gameplay/mod: thông tin phó bản/đấu đội (HUD).

---

### 8. Main command — switch thứ nhất (`Controller.java:3993–5225`)

#### `-43` `Cmd.USE_ITEM`
- Nguồn: `Controller.java:3993–3999`
- Payload: `byte itemAction`, `byte where`, `byte index`, `UTF info` (thứ tự tham số `Panel.itemRequest(itemAction, info, where, index)`, Panel.java:4736).
- Client làm gì: `panel.itemRequest(type, info, where, index)` — hỏi xác nhận dùng/vứt item.

#### `-42` `Cmd.ME_LOAD_POINT`
- Nguồn: `Controller.java:4000–4022` (2 int đầu đọc qua `Message.readInt()` = `reader().readInt()`, Message.java:57)
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | int | cHPGoc | HP gốc |
| 2 | int | cMPGoc | |
| 3 | int | cDamGoc | |
| 4 | long | cHPFull | |
| 5 | long | cMPFull | |
| 6 | long | cHP | |
| 7 | long | cMP | |
| 8 | byte | cspeed | |
| 9 | byte | hpFrom1000TiemNang | |
| 10 | byte | mpFrom1000TiemNang | |
| 11 | byte | damFrom1000TiemNang | |
| 12 | long | cDamFull | |
| 13 | long | cDefull | |
| 14 | byte | cCriticalFull | |
| 15 | long | cTiemNang | |
| 16 | short | expForOneAdd | |
| 17 | int | cDefGoc | C# đọc short — khác phiên bản |
| 18 | byte | cCriticalGoc | |
| 19 | byte | cDamReduce | không có trong C# |
| 20 | short | cCritDamage | không có trong C# |

- Client làm gì: cập nhật bảng chỉ số; ẩn dialog chờ.
- Liên quan gameplay/mod: nguồn HP/MP max cho auto đậu, sức đánh cho tính toán.

#### `-41` `Cmd.UPDATE_CAPTION`
- Nguồn: `Controller.java:4023–4031`
- Payload: `byte n`, `UTF × n` ⇒ `Char.myCharz().strLevel[]` (tên các cấp sức mạnh theo hành tinh).

#### `-37` `Cmd.BODY`
- Nguồn: `Controller.java:4032–4075`
- Payload: `byte action`; chỉ action 0 có dữ liệu:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | head | |
| 2 | ubyte | nBody | |
| 3.. | S2 × nBody, nOption = **ubyte** | arrItemBody | type 0 → body part, type 1 → leg part |

- Client làm gì: thay đồ đang mặc của mình.

#### `-36` `Cmd.BAG`
- Nguồn: `Controller.java:4076–4146`
- Payload: `byte action`:
  - action 0: `ubyte n`, S2 × n (nOption = **ubyte**) ⇒ `arrItemBag`, tính lại đậu thần, capsule 193/194.
  - action 2: `byte index`, `int quantity` ⇒ cập nhật số lượng ô; 0 ⇒ xoá ô.
- Liên quan gameplay/mod: số đậu (`hpPotion`), có capsule hay không (auto về nhà/dịch chuyển).

#### `-35` `Cmd.BOX`
- Nguồn: `Controller.java:4147–4205`
- Payload: `byte action`:
  - action 0: `ubyte n`, S2 × n (nOption = **ubyte**) ⇒ `arrItemBox`.
  - action 1: `byte isBoxClan` (**tùy chọn**, ==1) ⇒ mở panel rương (rương bang nếu cờ bật).
  - action 2: `byte index`, `int quantity` (0 ⇒ xoá ô).

#### `-34` `Cmd.MAGIC_TREE` (đậu thần)
- Nguồn: `Controller.java:4206–4259`
- Payload: `byte action`:
  - action 0 (chỉ khi `magicTree != null`): `short id`, `UTF name`, `short` (bỏ), `short` (bỏ), `byte` (bỏ), `short currPeas`, `short maxPeas`, `UTF` (bỏ), `int seconds`, `byte n`, lặp n: `byte peaX`, `byte peaY`, `bool isUpdate`.
  - action 1: `UTF` lặp **tới hết message** ⇒ menu cây đậu.
  - action 2: `short remainPeas`, `int seconds` ⇒ hiệu ứng thu hoạch.
- Liên quan gameplay/mod: auto thu đậu (đếm `seconds`).

#### `-32` `Cmd.BACKGROUND_TEMPLATE`
- Nguồn: `Controller.java:4260–4280`
- Payload: `short bgId`, `int len`, `bytes[len]` (PNG).
- Client làm gì: tạo ảnh vật thể nền `BgItem.imgNew[bgId]`; lưu RMS `<zoom>bgItem<id>` nếu zoom ≥ 1. Phản hồi cho yêu cầu `getBgTemplate` từ `loadInfoMap`.

#### `-31` `Cmd.ITEM_BACKGROUND`
- Nguồn: `Controller.java:4281–4304`
- Payload: `short n`; lặp n (id = chỉ số): `short idImage`, `byte layer`, `short dx`, `short dy`, `byte m`, lặp m: `byte tileX`, `byte tileY`.
- Client làm gì: dựng `TileMap.vItemBg` (template vật thể nền). Lỗi chỉ số (xem nghi vấn).

#### `-30` `Cmd.SUB_COMMAND` → mục 5. `-29` `Cmd.NOT_LOGIN` → mục 3. `-28` `Cmd.NOT_MAP` → mục 4.
- Nguồn: `Controller.java:4305–4313`.

#### `-26` `Cmd.DIALOG_MESSAGE`
- Nguồn: `Controller.java:4314–4323`
- Payload: `UTF text`.
- Client làm gì: hộp thoại OK, huỷ trạng thái tiếp tục login/đang tải map; nếu đang ở màn login thì chuyển sang màn chọn server. Thường dùng cho thông báo lỗi đăng nhập.

#### `-25` `Cmd.SERVER_MESSAGE`
- Nguồn: `Controller.java:4324–4326`. Payload: `UTF text` ⇒ `info1.addInfo`.

#### `-24` `Cmd.MAP_INFO`
- Nguồn: `Controller.java:4327–4367` → `loadInfoMap` (`:846–1225`)
- Payload phần đầu:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | ubyte | mapID | |
| 2 | byte | planetID | |
| 3 | byte | tileID | |
| 4 | byte | bgID | |
| 5 | byte | (bỏ, typeMap) | |
| 6 | UTF | mapName | |
| 7 | byte | zoneID | khu |

Nếu tile của map không có trong resource ⇒ lưu msg vào `messWait`, gửi `REQUEST_MAPTEMPLATE`, dừng; phần còn lại được parse khi nhận `-28/10`. Ngược lại parse tiếp `loadInfoMap`:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 8 | short | cx | vị trí của mình |
| 9 | short | cy | |
| 10 | byte | nWaypoint | |
| 11.. | lặp: `short left, short top, short right, short bottom, bool isEnter, bool isOffline, UTF popupText` | Waypoint | Waypoint.java:53 |
| 12 | byte | nMob | mobId = chỉ số |
| 13.. | lặp nMob: | Mob (Mob.java:374) | |
| | bool ×5 | disable, dontMove, fire, ice, wind | |
| | short | templateId | |
| | byte | sys | |
| | long | hp | |
| | byte | level | |
| | long | maxHp | |
| | short | x | |
| | short | y | |
| | byte | status | |
| | byte | levelBoss | |
| | bool | isBoss | template 70/71/72 hoặc isBoss ⇒ lớp boss riêng |
| 14 | byte | (bỏ) | |
| 15 | byte | nNpc | |
| 16.. | lặp: `byte status, short x, short y, byte templateId, short avatar` | Npc | template 6 bỏ; 7/8/9 ẩn nếu task < 7; 16 ẩn nếu task < 6; template 4 = cây đậu (client gửi `magicTree(2)`) |
| 17 | byte | nItemMap | |
| 18.. | lặp: `short itemMapId, short templateId, short x, short y, int ownerId` + `short radius` **chỉ khi ownerId == -2** | ItemMap (S4 ctor 2) | |
| 19 | short | nBgItem | |
| 20.. | lặp: `short bgId, short tx, short ty` | vật thể nền (x,y nhân `TileMap.size`) | |
| 21 | short | nKV | |
| 22.. | lặp: `UTF key, UTF value` | hiệu ứng map | key `"eff"`: value `"id.layer.x.y[.loop.loopCount[.typeEff[.from.to]]]"`; key `"beff"`: id hiệu ứng nền |
| 23 | byte | bgType | |
| 24 | byte | teleportType | truyền vào `loadCurrMap` |
| 25 | byte | isMapDouble | **tùy chọn**, ≠0 ⇒ true (đọc ở `:4359` hoặc `:479`) |

Ghi chú: hai nhánh `lowGraphic` trong `loadInfoMap` (`:1046–1210`) đọc cùng định dạng byte, chỉ khác việc dựng đồ hoạ.
- Client làm gì: reset toàn bộ map, dựng waypoint/mob/NPC/item/nền, vào `GameScr`. Lỗi parse ⇒ về màn login và `XMap.reloadCurrentMap()`.
- Liên quan gameplay/mod: nguồn danh sách mob/NPC/waypoint cho auto-train và XMap.

#### `-22` `Cmd.MAP_CLEAR`
- Nguồn: `Controller.java:4368–4387`. Payload: không có.
- Client làm gì: khoá phím, đánh dấu đang chuyển map, bỏ mọi focus.

#### `-21` `Cmd.ITEMMAP_REMOVE`
- Nguồn: `Controller.java:4388–4397`. Payload: `short itemMapId` ⇒ xoá vật phẩm khỏi map.

#### `-20` `Cmd.ITEMMAP_MYPICK`
- Nguồn: `Controller.java:4398–4455`
- Payload (chỉ đọc nếu itemMapId đang có trên map):

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | itemMapId | |
| 2 | UTF | text | "" ⇒ client tự tạo thông báo; độ dài 1 ⇒ im lặng |
| 3 | short | quantity | **tùy chọn** |
| 4 | short | quantity2 | **tùy chọn**, chỉ khi template.type ∈ {9 vàng, 10 ngọc, 34 hồng ngọc}; **ghi đè** #3 và cộng vào xu/luong/luongKhoa |

- Client làm gì: vật phẩm bay về người, cộng tiền, in "Bạn nhận được …".
- Liên quan gameplay/mod: auto nhặt đồ.

#### `-19` `Cmd.ITEMMAP_PLAYERPICK`
- Nguồn: `Controller.java:4456–4476`. Payload: `short itemMapId`, `int charId` ⇒ vật phẩm bay về người chơi khác.

#### `-18` `Cmd.ME_THROW`
- Nguồn: `Controller.java:4477–4491`
- Payload: `byte bagIndex`, `short itemMapId`, `short toX`, `short toY` ⇒ tạo ItemMap từ item trong túi tại vị trí mình, xoá ô túi.

#### `-14` `Cmd.PLAYER_THROW`
- Nguồn: `Controller.java:4492–4500`
- Payload: `int charId`, `short itemMapId`, `short templateId`, `short toX`, `short toY`.

#### `-4` `Cmd.PLAYER_ATTACK_N_P`
- Nguồn: `Controller.java:4501–4566`
- Payload: `int charId`, `ubyte skillPaintId` (`GameScr.sks[]`), `byte nMob`, `byte mobIndex × nMob`, rồi `int charId` lặp **tới hết message** (tối đa 10).
- Client làm gì: vẽ người chơi khác ra chiêu vào mob/người.

#### `0` (chưa đặt tên; danh sách nhân vật) — `readCharList`
- Nguồn: `Controller.java:4567–4569` → `:1932–1949`
- Payload: `byte n`; lặp n: `int charId`, `UTF name`, `short head`, `short body`, `short leg`, `long power` ⇒ `PlayerData` (PlayerData.java:11).
- Client làm gì: điền `ChooseCharScr.playerData`, rồi gọi `((ChooseCharScr)null).switchToMe()` — instance method trên null ⇒ NPE (bị catch). **chưa chắc**: có thể decompiler mất field tĩnh; C# gọi `readLogin(msg)`.
- Liên quan gameplay/mod: bước chọn nhân vật trong luồng đăng nhập.

#### `1` (chưa đặt tên; kết quả đăng ký)
- Nguồn: `Controller.java:4570–4581`
- Payload: `bool isRes`; nếu false: `UTF message`.
- Client làm gì: false ⇒ hộp thoại lỗi; true ⇒ `isLogin2=false`, xoá token `"userAo"+ipSelect`, gọi `loginScr.doLogin()`.

#### `2` (chưa đặt tên; chưa có nhân vật → tạo nhân vật)
- Nguồn: `Controller.java:4582–4592`. Payload: không có.
- Client làm gì: `readPart()` nếu chưa nạp hết data, mở `CreateCharScr`. Java đặt `Char.isLoadingMap = true`, C# đặt `false` — khác biệt.

#### `6` `Cmd.ITEM_BUY`
- Nguồn: `Controller.java:4593–4601`. Payload: `long xu`, `int luong`, `int luongKhoa` ⇒ cập nhật tiền sau khi mua.

#### `7` `Cmd.ITEM_SALE`
- Nguồn: `Controller.java:4602–4607`. Payload: `byte type`, `short id`, `UTF info` ⇒ `panel.saleRequest` (xác nhận bán).

#### `11` (chưa đặt tên; dữ liệu mob template — old research: MOB_TEMPLATE_DATA)
- Nguồn: `Controller.java:4608–4650`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | mobTemplateId | |
| 2 | byte | typeData | ≠0 ⇒ `readDataNewBoss(bytes, type)`, 0 ⇒ `readData(bytes)` |
| 3 | int + bytes | frame data | S5 (Message), bỏ qua nếu len ≤ 1 |
| 4 | int + bytes | image PNG | S5 (Message) |
| 5 | byte | typeData2 | 1 hoặc 2 ⇒ đọc tiếp frame boss |
| 6.. | `byte n`, lặp n: `byte m` + `byte × m` | frameNewBoss | chỉ khi #5 ∈ {1,2}, `readFrameNewBoss` (`:629`) |

- Client làm gì: nạp ảnh/khung hình mob, cập nhật w/h của các mob và mobMe cùng template.

#### `12` → mục 7. `20` `PHUBANG_INFO` → mục 7. `24` `OPTION_HAT` → mục 6.
- Nguồn: `Controller.java:4651–4663`.

#### `27` `Cmd.OPEN_MENU_ID`
- Nguồn: `Controller.java:4664–4676`
- Payload: `UTF` (bỏ), `byte n`, lặp n: `UTF caption`, `short id` ⇒ menu, chọn gửi id.

#### `29` `Cmd.OPEN_UI_ZONE`
- Nguồn: `Controller.java:4677–4679` → `GameScr.openUIZone` (GameScr.java:1470–1497)
- Payload: `byte nZone`; lặp: `byte zoneId`, `byte pts`, `byte numPlayer`, `byte maxPlayer`, `byte hasRank`; nếu hasRank == 1: `UTF rankName1`, `int rank1`, `UTF rankName2`, `int rank2`.
- Client làm gì: hiện danh sách khu.
- Liên quan gameplay/mod: auto đổi khu ít người.

#### `32` `Cmd.OPEN_UI_CONFIRM`
- Nguồn: `Controller.java:4680–4720`
- Payload: `short npcTemplateId`, `UTF chat`, `byte n`, `UTF × n` (menu), `short avatar` (**tùy chọn**, chỉ đọc khi NPC không phải NPC đang focus).
- Client làm gì: popup lời NPC + menu lựa chọn; nếu NPC không có trên map thì tạo NPC ảo.

#### `33` `Cmd.OPEN_UI_MENU`
- Nguồn: `Controller.java:4721–4748`
- Payload: `UTF` lặp **tới hết message** ⇒ các mục menu; sau đó thêm menu mặc định của NPC đang focus (từ template).

#### `38` `Cmd.OPEN_UI_SAY` (decompiler ghi `38`)
- Nguồn: `Controller.java:4749–4777`
- Payload: `short npcTemplateId`, `UTF text`, `short avatar` (**tùy chọn**, chỉ khi NPC không có trên map).
- Client làm gì: popup lời thoại nhiều dòng của NPC.

#### `39` `Cmd.TRADE_ACCEPT`
- Nguồn: `Controller.java:4778–4781`. Payload: không có. Client đặt `unusedTypeTradeOrder = 2` (giao dịch: đối phương đã chấp nhận).

#### `40` `Cmd.TASK_GET`
- Nguồn: `Controller.java:4782–4823`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | short | taskId | |
| 2 | byte | index | bước hiện tại |
| 3 | UTF | name | |
| 4 | UTF | detail | |
| 5 | byte | nSub | |
| 6.. | lặp nSub: `UTF subName`, `byte npcId`, `short mapId`, `UTF content` | | `GameScr.tasks[]`, `mapTasks[]` |
| 7 | short | count | **tùy chọn** |
| 8 | short × nSub | countList | **tùy chọn** |

- Client làm gì: tạo `taskMaint` (lớp `NinjaUtil`), cập nhật hiệu ứng nhiệm vụ.
- Liên quan gameplay/mod: auto làm nhiệm vụ (npc/map đích).

#### `41` `Cmd.TASK_NEXT`
- Nguồn: `Controller.java:4824–4831`. Payload: không có ⇒ `taskMaint.index++`, `count = 0`.

#### `43` `Cmd.TASK_UPDATE`
- Nguồn: `Controller.java:4832–4846`. Payload: `short count`, `short handX` + `short handY` (**tùy chọn**).

#### `46` `Cmd.RESET_POINT`
- Nguồn: `Controller.java:4847–4850`. Payload: `short x`, `short y` ⇒ `setResetPoint`, mở khoá phím.

#### `47` `Cmd.ALERT_MESSAGE`
- Nguồn: `Controller.java:4851–4853`. Payload: không có ⇒ `resetButton()`.

#### `50` `Cmd.GAME_INFO` (decompiler ghi `50`)
- Nguồn: `Controller.java:4854–4867`
- Payload: `byte n`; lặp: `short id`, `UTF main`, `UTF content` ⇒ `Panel.vGameInfo` (tin tức); đánh dấu đã đọc theo RMS.

#### `54` `Cmd.PLAYER_ATTACK_NPC`
- Nguồn: `Controller.java:4868–4914`
- Payload: `int charId`, `ubyte skillPaintId`, rồi `byte mobIndex` lặp **tới hết message** (tối đa 10).

#### `56` `Cmd.HAVE_ATTACK_PLAYER`
- Nguồn: `Controller.java:4915–4974`
- Payload: `int charId`, `long cHP`, `long damage` (0 ⇒ "miss"), `bool isCrit` (**tùy chọn**), `byte hitEff` (**tùy chọn**, -1 = không).
- Client làm gì: cập nhật HP của mình/người khác bị đánh, bay chữ sát thương.

#### `57` `Cmd.OPEN_UI_NEWMENU`
- Nguồn: `Controller.java:4975–4979`. Payload: `UTF caption` ⇒ menu một mục.

#### `58` `Cmd.MOVE_FAST`
- Nguồn: `Controller.java:4980–5009`
- Payload: `int charId`, `short x`, `short y`, `int charId2` (**tùy chọn**; char này được đặt ngay tại x,y).
- Client làm gì: dịch chuyển tức thời (`teleportInfo`).

#### `62` `Cmd.ADD_CUU_SAT`
- Nguồn: `Controller.java:5010–5021`. Payload: `int charId` ⇒ người đó bắt đầu cừu sát mình; tự focus.

#### `63` `Cmd.ME_CUU_SAT`
- Nguồn: `Controller.java:5022–5029`. Payload: `int killCharId` ⇒ mình cừu sát người đó.

#### `64` `Cmd.CLEAR_CUU_SAT`
- Nguồn: `Controller.java:5030–5039`. Payload: `int charId` (**tùy chọn**, thiếu ⇒ chính mình) ⇒ `killCharId = -9999`.

#### `65` `Cmd.MESSAGE_TIME` (decompiler ghi `PLAYER_UP_EXPDOWN`)
- Nguồn: `Controller.java:5040–5057`
- Payload: `byte id`, `UTF text`, `short seconds` (0 ⇒ xoá).
- Client làm gì: dòng chữ đếm ngược trên HUD (`GameScr.textTime`).

#### `66` `Cmd.GET_IMG_BY_NAME` (decompiler ghi `ME_DIE_EXP_DOWN`)
- Nguồn: `Controller.java:5058–5060` → `readGetImgByName` (`:175–189`); sau đó rơi xuống switch 2 `:5697` (chỉ log).
- Payload: `UTF name`, `byte nFrame`, S5 (Message) bytes PNG.
- Client làm gì: `ImgByName.SetImage`, lưu RMS (ảnh cải trang/thú cưỡi theo tên).

#### `68` `Cmd.ITEMMAP_ADD`
- Nguồn: `Controller.java:5061–5086`
- Payload: `short itemMapId`, `short templateId`, `short x`, `short y`, `int ownerId`, `short radius` (chỉ khi ownerId == -2). Không thêm nếu trùng itemMapId.

#### `69` `Cmd.DEL_ACC`
- Nguồn: `Controller.java:5087–5089`. Payload: `byte` ≠0 ⇒ hiện tuỳ chọn xoá tài khoản.

#### `81` `Cmd.NPC_IS_DISABLE`
- Nguồn: `Controller.java:5090–5093`. Payload: `ubyte mobIndex`, `bool` (đọc nhưng bỏ).

#### `82` `Cmd.NPC_IS_MOVE`
- Nguồn: `Controller.java:5094–5096`. Payload: `ubyte mobIndex`, `bool isDontMove`.

#### `83` `Cmd.SUMON_ATTACK`
- Nguồn: `Controller.java:5097–5114`. Payload: `int charId`, `ubyte mobIndex` ⇒ đệ tử/mobMe của char đánh mob.

#### `84` `Cmd.RETURN_POINT_MAP`
- Nguồn: `Controller.java:5115–5129`. Payload: `int charId`, `short cx`, `short cy` ⇒ hồi đầy HP/MP và hồi sinh tại điểm.

#### `85` `Cmd.NPC_IS_FIRE`
- Nguồn: `Controller.java:5130–5133`. Payload: `ubyte mobIndex`, `bool` (bỏ).

#### `86` `Cmd.NPC_IS_ICE`
- Nguồn: `Controller.java:5134–5140`. Payload: `ubyte mobIndex`, `bool isIce` (false ⇒ hiệu ứng 77 tan băng).

#### `87` `Cmd.NPC_IS_WIND`
- Nguồn: `Controller.java:5141–5143`. Payload: `ubyte mobIndex`, `bool isWind`.

#### `88` `Cmd.OPEN_TEXT_BOX_ID`
- Nguồn: `Controller.java:5144–5148`. Payload: `UTF title`, `short id` ⇒ hộp nhập, gửi `textBoxId(id, text)`. Cùng vấn đề `((InputDlg)null)` như `-28/18`.

#### `90` `Cmd.REQUEST_ITEM_PLAYER`
- Nguồn: `Controller.java:5149–5151` → `readViewCharItemInfo` (`:729–747`)
- Payload: `ubyte bodyIndex`, `int saleCoinLock`, `byte sys`, rồi S1 lặp **tới hết message**.
- Client làm gì: chi tiết một món đồ trên người chơi đang xem.

#### `92` `Cmd.CHAT_THEGIOI_SERVER`
- Nguồn: `Controller.java:5152–5184`
- Payload: `UTF senderName`, `UTF text`; nếu senderName ≠ "": `int charId`, `short head`, `short headICON`, `short body`, `short bag`, `short leg`, `byte isNormal` (0 ⇒ thường).
- Client làm gì: tên rỗng ⇒ thông báo hệ thống `info1`; ngược lại tin chat thế giới có avatar (`info2`).

#### `94` `Cmd.SERVER_ALERT`
- Nguồn: `Controller.java:5185–5187`. Payload: `UTF text` ⇒ `info1`.

#### `112` `Cmd.SPEACIAL_SKILL` (nội tại)
- Nguồn: `Controller.java:5188–5224`
- Payload: `byte type`:
  - 0: `short specialImage`, `UTF specialInfo`.
  - 1: `byte nTab`; lặp: `UTF tabName` (có thể chứa `\n` ⇒ 2 dòng), `byte n`, lặp n: `short imgId`, `UTF info` ⇒ mở panel nội tại.

---

### 9. Main command — switch thứ hai (`Controller.java:5227–5760`)

#### `-75` `Cmd.NPC_BOSS`
- Nguồn: `:5228–5246`. Payload: `ubyte mobIndex`, `byte levelBoss` (>0 ⇒ hiệu ứng siêu quái ngẫu nhiên).

#### `-73` `Cmd.NPC_ADD_REMOVE`
- Nguồn: `:5247–5263`. Payload: `byte npcTemplateId`, `byte show` (chỉ đọc nếu NPC có trên map; 0 ⇒ ẩn).

#### `-17` `Cmd.ME_DIE`
- Nguồn: `:5264–5276`. Payload: `byte cPk`, `short x`, `short y`, `long cPower` (**tùy chọn**).
- Client làm gì: mình chết tại (x,y).
- Liên quan gameplay/mod: trigger auto hồi sinh/về nhà.

#### `-16` `Cmd.ME_LIVE`
- Nguồn: `:5277–5287`. Payload: không có ⇒ hồi sinh tại chỗ (hoặc wdx/wdy).

#### `-13` `Cmd.NPC_LIVE` (mob hồi sinh)
- Nguồn: `:5288–5310`. Payload: `ubyte mobIndex`, `byte sys`, `byte levelBoss`, `long hp` (= maxHp).

#### `-12` `Cmd.NPC_DIE` (mob chết)
- Nguồn: `:5311–5351`
- Payload: `ubyte mobIndex`, `long damage`, `bool isCrit`, `byte nDrop` (**tùy chọn**: bản ghi thật cho thấy server bỏ hẳn byte này khi không rơi đồ, message dài 10 byte; client đọc trong try/catch); lặp nDrop: `short itemMapId`, `short templateId`, `short toX`, `short toY`, `int ownerId` (S4 ctor 1, from = vị trí mob).
- Liên quan gameplay/mod: ownerId cho auto nhặt đồ của mình.

#### `-11` `Cmd.NPC_ATTACK_ME`
- Nguồn: `:5352–5385`. Payload: `ubyte mobIndex`, `long dameHp`, `long dameMp` (**tùy chọn**, mặc định 0).

#### `-10` `Cmd.NPC_ATTACK_PLAYER`
- Nguồn: `:5386–5417`. Payload: `ubyte mobIndex`, `int charId`, `long newHp` (dame = HP cũ − newHp), `long cMP` (**tùy chọn**).

#### `-9` `Cmd.MOB_HP`
- Nguồn: `:5418–5464`
- Payload: `ubyte mobIndex`, `long hp`, `long damage` (==1 ⇒ dừng đọc), `bool isCrit`, `byte hitEff` (-1 = không).

#### `-8` `Cmd.PLAYER_DIE`
- Nguồn: `:5465–5473`. Payload: `int charId`, `byte cPk`, `short x`, `short y`.

#### `-7` `Cmd.PLAYER_MOVE`
- Nguồn: `:5474–5493`. Payload: `int charId`, `short x`, `short y` (chỉ đọc nếu char có trên map).

#### `-6` `Cmd.PLAYER_REMOVE`
- Nguồn: `:5494–5513`. Payload: `int charId`.

#### `-5` `Cmd.PLAYER_ADD`
- Nguồn: `:5514–5592`
- Payload:

| # | kiểu | tên field | ghi chú |
|---|---|---|---|
| 1 | int | charId | |
| 2 | int | clanID | -100 ⇒ tạo `Mabu`; -2 ⇒ `isCopy` |
| 3.. | S3 | CharInfo | nếu S3 lỗi ⇒ bỏ #4–#6 |
| 4 | byte | teleportType | 0/2 bình thường; 2 ⇒ `show()`; khác & cy ≤ 10 ⇒ hiệu ứng teleport |
| 5 | byte | isMonkey | |
| 6 | short | mountId | -1 = không; 346–348 thường, 349–351 VIP, 396 sự kiện, 532 đặc biệt, ≥ `idNewMount` mới |
| 7 | byte | cFlag | |
| 8 | byte | isNhapThe | ==1 |
| 9 | short | idAuraEff | **tùy chọn** |
| 10 | byte | idEff_Set_Item | **tùy chọn** |
| 11 | short | idHat | **tùy chọn** |

#### `-3` `Cmd.PLAYER_UP_EXP`
- Nguồn: `:5593–5625`. Payload: `byte type` (0 sức mạnh, 1 tiềm năng, 2 cả hai), `int amount`.

#### `-2` `Cmd.ME_UP_COIN_LOCK`
- Nguồn: `:5626–5631`. Payload: `int amount` ⇒ `pendingGold += amount`.

#### `-1` `Cmd.ME_CHANGE_COIN`
- Nguồn: `:5632–5640`. Payload: `int amount` ⇒ `xu += amount`, `pendingGold -= amount`.

#### `18` `Cmd.REQUEST_PLAYERS`
- Nguồn: `:5641–5658`. Payload: `byte n`; lặp: `int charId`, `short x`, `short y`, `long hp`.

#### `19` `Cmd.UPDATE_ACHIEVEMENT`
- Nguồn: `:5659–5664`. Payload: `ushort`, `ushort` (đều bỏ).

#### `44` `Cmd.CHAT_MAP`
- Nguồn: `:5665–5681`. Payload: `int charId`, `UTF text` ⇒ bong bóng chat.

#### `45` `Cmd.NPC_MISS`
- Nguồn: `:5682–5696`. Payload: `ubyte mobIndex`, `long hp` (chỉ đọc nếu mob tồn tại) ⇒ "miss".

#### `66` (switch 2) `Cmd.ME_DIE_EXP_DOWN`
- Nguồn: `:5697–5699`. Không đọc gì; chỉ log. Payload thật xem `66` ở mục 8.

#### `74` `Cmd.NPC_CHANGE`
- Nguồn: `:5700–5723`. Payload: `ubyte mobIndex`, `short itemMapId`, `short templateId`, `short toX`, `short toY` ⇒ mob biến mất và rơi một vật phẩm.

#### `95` `Cmd.ME_UP_COIN_BAG`
- Nguồn: `:5724–5730`. Payload: `int amount` ⇒ `xu += amount`.

#### `96` `Cmd.GET_TASK_ORDER`
- Nguồn: `:5731–5745`. Payload: `byte id`, `short count`, `short maxCount`, `UTF name`, `UTF description`, `byte killId`, `byte mapId` ⇒ `TaskOrder` (TaskOrder.java:11).

#### `97` `Cmd.GET_TASK_UPDATE`
- Nguồn: `:5746–5757`. Payload: `byte taskId`, `short count` (chỉ đọc nếu task tồn tại).

---

### 10. Bảng tổng hợp

| cmd | sub | tên | mô tả 1 dòng |
|---|---|---|---|
| -29 | 2 | CLIENT_INFO (link server) | UTF danh sách server + byte canNapTien tùy chọn |
| -28 | 4 | UPDATE_VERSION | 4 version + byte bỏ + bảng exps; kích hoạt tải template |
| -28 | 6 | UPDATE_MAP | template map/NPC/mob (`createMap`), lưu `NRmap` |
| -28 | 7 | UPDATE_SKILL | template skill/nClass, lưu `NRskill` |
| -28 | 8 | UPDATE_ITEM | template item theo type 0/1/100/101, lưu `NRitem*` |
| -28 | 10 | REQUEST_MAPTEMPLATE | tile map w·h, rồi parse tiếp `messWait` |
| -28 | 16 | INPUT_CARD | mở màn nạp thẻ |
| -28 | 17 | CLEAR_TASK | xoá nhiệm vụ |
| -28 | 18 | CHANGE_NAME | int charId, yêu cầu đổi tên |
| -28 | 20 | UPDATE_PK | byte điểm PK |
| -28 | 35 | NOT_USEACC | UTF thông báo |
| -28 | 36 | ME_LOAD_ACTIVE | byte loadMeActive |
| -30 | 0 | ME_LOAD_ALL | toàn bộ nhân vật của mình (id, skill, tiền, body/bag/box, head map, thời gian server) |
| -30 | 1 | ME_LOAD_CLASS | nClass + tiềm năng |
| -30 | 2 | ME_LOAD_SKILL | danh sách skillId |
| -30 | 4 | ME_LOAD_INFO | xu, ngọc, HP, MP, hồng ngọc |
| -30 | 5 | ME_LOAD_HP | long HP |
| -30 | 6 | ME_LOAD_MP | long MP |
| -30 | 7 | PLAYER_LOAD_ALL | CharInfo đầy đủ của người khác |
| -30 | 8 | PLAYER_SPEED | tốc độ người khác |
| -30 | 9 | PLAYER_LOAD_LEVEL | HP/HPFull người khác |
| -30 | 10 | PLAYER_LOAD_VUKHI | HP + vũ khí |
| -30 | 11 | PLAYER_LOAD_AO | HP + áo |
| -30 | 12 | PLAYER_LOAD_QUAN | HP + quần |
| -30 | 13 | PLAYER_LOAD_BODY | HP + buff |
| -30 | 14 | PLAYER_LOAD_HP | HP + hiệu ứng + HPFull tùy chọn |
| -30 | 15 | PLAYER_LOAD_LIVE | người khác hồi sinh |
| -30 | 19 | BOX_SORT | gộp item rương |
| -30 | 23 | ME_ADD_SKILL | học skill mới |
| -30 | 35 | UPDATE_TYPE_PK | đổi kiểu PK |
| -30 | 61 | LOAD_RMS | khôi phục KSkill/OSkill/CSkill |
| -30 | 62 | ME_UPDATE_SKILL | exp/skin/nâng cấp skill |
| -30 | 63 | GET_PLAYER_MENU | menu thao tác trên người chơi |
| 24 | 0 | OPTION_HAT/idHat | mũ |
| 24 | 2 | OPTION_HAT/banner | banner nhân vật |
| 24 | 3 | OPTION_HAT/water | ảnh nước |
| 24 | 4 | OPTION_HAT/runText | chữ chạy |
| 24 | 5 | OPTION_HAT/chiến trường | sub-sub 0–4 |
| 24 | 127 | EXTRA_LINK | danh sách server + nhân vật xem trước |
| 12 | 0 | (extra big) | item template + readOk |
| 20 | 0 | PHUBANG_INFO | phó bản act 0/1/2/4/5 |
| 112 | 0/1 | SPEACIAL_SKILL | nội tại |
| -43 | – | USE_ITEM | xác nhận dùng item |
| -42 | – | ME_LOAD_POINT | bảng chỉ số |
| -41 | – | UPDATE_CAPTION | tên cấp |
| -37 | 0 | BODY | đồ mặc |
| -36 | 0/2 | BAG | hành trang |
| -35 | 0/1/2 | BOX | rương |
| -34 | 0/1/2 | MAGIC_TREE | cây đậu |
| -32 | – | BACKGROUND_TEMPLATE | ảnh vật thể nền |
| -31 | – | ITEM_BACKGROUND | template vật thể nền |
| -26 | – | DIALOG_MESSAGE | hộp thoại OK (lỗi login) |
| -25 | – | SERVER_MESSAGE | thông báo info1 |
| -24 | – | MAP_INFO | vào map |
| -22 | – | MAP_CLEAR | chuẩn bị đổi map |
| -21 | – | ITEMMAP_REMOVE | xoá vật phẩm map |
| -20 | – | ITEMMAP_MYPICK | mình nhặt |
| -19 | – | ITEMMAP_PLAYERPICK | người khác nhặt |
| -18 | – | ME_THROW | mình vứt đồ |
| -14 | – | PLAYER_THROW | người khác vứt đồ |
| -4 | – | PLAYER_ATTACK_N_P | người khác đánh mob/người |
| 0 | – | (danh sách nhân vật) | chọn nhân vật |
| 1 | – | (kết quả đăng ký) | bool + UTF |
| 2 | – | (tạo nhân vật) | mở CreateCharScr |
| 6 | – | ITEM_BUY | tiền sau khi mua |
| 7 | – | ITEM_SALE | xác nhận bán |
| 11 | – | (mob template data) | ảnh/khung mob |
| 27 | – | OPEN_MENU_ID | menu có id |
| 29 | – | OPEN_UI_ZONE | danh sách khu |
| 32 | – | OPEN_UI_CONFIRM | NPC hỏi + menu |
| 33 | – | OPEN_UI_MENU | menu tới hết message |
| 38 | – | OPEN_UI_SAY | NPC nói |
| 39 | – | TRADE_ACCEPT | đối phương chấp nhận giao dịch |
| 40 | – | TASK_GET | nhiệm vụ |
| 41 | – | TASK_NEXT | bước nhiệm vụ kế |
| 43 | – | TASK_UPDATE | đếm nhiệm vụ |
| 46 | – | RESET_POINT | đặt lại vị trí |
| 47 | – | ALERT_MESSAGE | reset nút |
| 50 | – | GAME_INFO | tin tức |
| 54 | – | PLAYER_ATTACK_NPC | người khác đánh mob |
| 56 | – | HAVE_ATTACK_PLAYER | người bị đánh |
| 57 | – | OPEN_UI_NEWMENU | menu 1 mục |
| 58 | – | MOVE_FAST | dịch chuyển tức thời |
| 62 | – | ADD_CUU_SAT | bị cừu sát |
| 63 | – | ME_CUU_SAT | mình cừu sát |
| 64 | – | CLEAR_CUU_SAT | huỷ cừu sát |
| 65 | – | MESSAGE_TIME | chữ đếm ngược HUD |
| 66 | – | GET_IMG_BY_NAME | ảnh theo tên |
| 68 | – | ITEMMAP_ADD | thêm vật phẩm map |
| 69 | – | DEL_ACC | cờ xoá tài khoản |
| 81 | – | NPC_IS_DISABLE | (bỏ) |
| 82 | – | NPC_IS_MOVE | mob bị giữ chân |
| 83 | – | SUMON_ATTACK | mobMe đánh mob |
| 84 | – | RETURN_POINT_MAP | hồi sinh tại điểm |
| 85 | – | NPC_IS_FIRE | (bỏ) |
| 86 | – | NPC_IS_ICE | mob bị đóng băng |
| 87 | – | NPC_IS_WIND | mob bị gió |
| 88 | – | OPEN_TEXT_BOX_ID | hộp nhập có id |
| 90 | – | REQUEST_ITEM_PLAYER | chi tiết đồ người khác |
| 92 | – | CHAT_THEGIOI_SERVER | chat thế giới |
| 94 | – | SERVER_ALERT | thông báo |
| -75 | – | NPC_BOSS | cấp boss của mob |
| -73 | – | NPC_ADD_REMOVE | ẩn/hiện NPC |
| -17 | – | ME_DIE | mình chết |
| -16 | – | ME_LIVE | mình hồi sinh |
| -13 | – | NPC_LIVE | mob hồi sinh |
| -12 | – | NPC_DIE | mob chết + rơi đồ |
| -11 | – | NPC_ATTACK_ME | mob đánh mình |
| -10 | – | NPC_ATTACK_PLAYER | mob đánh người khác |
| -9 | – | MOB_HP | HP mob + sát thương |
| -8 | – | PLAYER_DIE | người khác chết |
| -7 | – | PLAYER_MOVE | người khác di chuyển |
| -6 | – | PLAYER_REMOVE | người khác rời map |
| -5 | – | PLAYER_ADD | người khác vào map |
| -3 | – | PLAYER_UP_EXP | cộng sức mạnh/tiềm năng |
| -2 | – | ME_UP_COIN_LOCK | vàng chờ |
| -1 | – | ME_CHANGE_COIN | vàng chờ → vàng |
| 18 | – | REQUEST_PLAYERS | vị trí/HP nhiều người |
| 19 | – | UPDATE_ACHIEVEMENT | 2 ushort (bỏ) |
| 44 | – | CHAT_MAP | chat trong map |
| 45 | – | NPC_MISS | mob né |
| 74 | – | NPC_CHANGE | mob biến thành vật phẩm |
| 95 | – | ME_UP_COIN_BAG | cộng vàng |
| 96 | – | GET_TASK_ORDER | nhiệm vụ phụ |
| 97 | – | GET_TASK_UPDATE | đếm nhiệm vụ phụ |

Tham chiếu ngoài phạm vi dòng (Controller2): `-102 LOGINFAIL` (Controller2.java:547), `-101 LOGIN2` (Controller2.java:555); dữ liệu `-87 UPDATE_DATA` dùng `createData` (`Controller.java:191`: byte vcData + 6 khối `int len + bytes` lưu `NR_dart`, `NR_arrow`, `NR_effect`, `NR_image`, `NR_part`, `NR_skill`) — case dispatch nằm trước dòng 3900.

### 11. Bảng main cmd → multiplexer

| main cmd | Cmd | dispatch | sub được xử lý |
|---|---|---|---|
| -30 | SUB_COMMAND | `messageSubCommand` (`:1241`) | 0, 1, 2, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 23, 35, 61, 62, 63 |
| -29 | NOT_LOGIN | `messageNotLogin` (`:823`) | 2 |
| -28 | NOT_MAP | `messageNotMap` (`:270`) | 4, 6, 7, 8, 10, 16, 17, 18, 20, 35, 36 |
| 24 | OPTION_HAT | `readOpt` (`:5919`) / `readOptExtra` (`:749`) | 0, 2, 3, 4, 5 (0–4), 127 |
| 12 | – | `readCmdExtraBig` (`:95`) | 0 |
| 20 | PHUBANG_INFO | `readInfoPhuBan` (`:1859`) | pbType 0 × act 0, 1, 2, 4, 5 |

### 12. Nghi vấn

1. **`NinjaUtil.readByteArray(Message)` bỏ qua `len == 1`** (NinjaUtil.java:202): đọc int nhưng không đọc 1 byte dữ liệu ⇒ lệch stream ở cmd 11 và 66. Server thực tế có lẽ không bao giờ gửi len 1 — chưa chắc.
2. **NPE do `(X)null`**: `readCharList` (`:1947–1948`, `ChooseCharScr`), `-28/18` (`:501`, `InputDlg`), `88` (`:5147`). Đều là instance method trên null. Nhiều khả năng decompiler mất field tĩnh (vd. `GameCanvas.chooseCharScr`/`inputDlg`); nếu đúng như code thì luồng chọn nhân vật qua cmd 0 không hiện màn hình — chưa chắc, cần đối chiếu bytecode.
3. **`ITEM_BACKGROUND` (-31)** ghi `bgitem.tileX[i39]`/`tileY[i39]` (`:4298–4299`) thay vì chỉ số vòng trong `l39` ⇒ `ArrayIndexOutOfBounds` khi `i39 >= m`, nuốt phần còn lại của message. Định dạng wire không đổi.
4. **Ép kiểu cắt cụt**: `readInfoPhuBan` dùng `(byte)readShort()`/`(byte)readInt()` (`:1869, :1881, :1906`); `readOpt` 5/1 `(byte)readInt()` cho thời gian (`:5952`) và 2 `(byte)readShort()` cho bannerId (`:5930`) — giá trị > 127 bị sai.
5. **`readOpt` 5/3 gửi ngược** `OPTION_HAT(5,3)` lên server (`:5966`) — handler S2C có tác dụng phụ C2S.
6. **`-28/4`**: khi `isLogin2` (đăng nhập bằng token) lại xoá **acc/pass** chứ không xoá token, ngược lại xoá token (`:289–294`). Logic có vẻ đảo nhưng giống bản C#? — chưa chắc.
7. **`ME_LOAD_POINT` (-42)** khác C#: `cDefGoc` int (C# short), thêm `cDamReduce` byte và `cCritDamage` short — đặc thù bản 2.5.0/server riêng.
8. **cmd 2**: Java đặt `Char.isLoadingMap = true` (`:4583`), C# đặt false.
9. **`-30/35` UPDATE_TYPE_PK**: vòng lặp `findCharInMap(i3)` truyền chỉ số thay vì charId (`:1766`) và `mobFocus.isMobMe` có thể NPE khi `mobFocus == null` — lỗi logic client, không ảnh hưởng wire.
10. **`-30/0` ME_LOAD_ALL**: số option của body dùng `ubyte`, bag/box dùng `byte` (`:1303`, `:1346`, `:1383`) — server gửi > 127 option ở bag/box sẽ hỏng.
11. **Hai switch nối tiếp**: mọi case `break` ở switch 1 đều rơi vào switch 2; hiện chỉ id 66 bị xử lý hai lần (vô hại). Nếu sau này thêm case trùng id ở switch 2 sẽ đọc stream hai lần.
12. **Tên sub-command**: nhiều nhãn `Cmd.*` decompiler gán sai do trùng giá trị (vd. `Cmd.LOGIN` cho `-30/0`, `PLAYER_UP_EXPDOWN` cho 65, `ME_DIE_EXP_DOWN` cho 66); tài liệu dùng tên theo hành vi.


# 5. Client→server và Controller2


Nguồn: `src/dragonboy250/java/nro/` (client J2ME "Ngọc Rồng Online" bản 2.5.0, `TaiptMidlet.VERSION = 248`, đã decompile và đặt tên). Mọi số dòng dưới đây tính trong thư mục đó. Tài liệu chỉ dựa trên đọc code. Không chạy game, không bắt gói.

### Quy ước

- **Kiểu dữ liệu** (theo `java.io.DataOutputStream`/`DataInputStream`, big-endian):
  - `byte` = 1 byte có dấu.
  - `bool` = 1 byte (0/1).
  - `short` = 2 byte.
  - `char` = 2 byte (UTF-16 code unit).
  - `int` = 4 byte.
  - `long` = 8 byte.
  - `UTF` = `u16` độ dài + chuỗi modified UTF-8.
  - `ubyte` = `readUnsignedByte`.
  - `bytes[n]` = n byte thô.
- **Cmd id** là `byte` có dấu (`Message.command`, `Message.java:14`). Ký hiệu `-28/10` nghĩa là main cmd `-28`, byte đầu payload (sub-command) = `10`. Tên sub-command được tra theo **đúng main cmd**, vì `Cmd.java` dùng chung không gian giá trị. Ví dụ `16` là `INPUT_CARD` dưới `-28`, `POTENTIAL_UP` dưới `-30`, và `PLEASE_INPUT_PARTY` khi đứng ở main.
- Trong bảng payload, sub-command byte được liệt kê là dòng #0 khi nó do helper ghi.
- **Phân loại nguồn kích hoạt** (đối chiếu tên file Java với cây C# `Assembly-CSharp`; file không có bản C# được coi là mod):
  - **UI**: code game gốc (Panel, GameScr, GameCanvas.perform, Char, …).
  - **mod**: tính năng HERO mod (TaiptMod, TaiptMenu, Auto*, XMap/XmapStep, PetHelper, LockPlayer, GoBack, AvoidBoss, BossZoneScanner, …).
  - **server**: gửi để đáp lại một gói server (handshake, echo, tải dữ liệu), gọi từ `Controller`/`Controller2`.
- `GameCanvas.perform(int idAction, Object p)` (`GameCanvas.java:139`) là bộ xử lý `Command` của dialog/menu gốc. Các mục ghi `GameCanvas:<dòng> (action <id>)` đều đi qua nó.

### Cơ chế chung

- Mọi method của `Service` gửi qua `this.session.sendMessage(message)`. `session` mặc định là `Session_ME.gI()` (`Service.java:13`). `sendMessage` đếm `TaiptMidlet.sendMessageCount` rồi xếp hàng cho `Sender` (`Session_ME.java:130`).
- Một số method **tạm chuyển sang phiên phụ** `Session_ME.gI2()` nếu phiên đó đang kết nối, rồi trả lại `gI()`. Đó là `updateMap`, `updateSkill`, `updateItem`, `updateData`, `requestIcon`, `imageSource`, `getBgTemplate` và `getResource`. Các mục này ghi chú **Phiên: gI2 nếu có**.
- Helper (`static`, không tự gửi):
  - `Service.messageNotLogin(byte subCmd)` (`Service.java:392`) = `new Message(-29)` + `byte subCmd` → nhóm `NOT_LOGIN` (-29).
  - `Service.messageNotMap(byte subCmd)` (`Service.java:726`) = `new Message(-28)` + `byte subCmd` → nhóm `NOT_MAP` (-28).
  - **Không có `messageSubCommand` trong bản Java này.** Các gói `-30` (`SUB_COMMAND`) được dựng inline: `new Message(Cmd.SUB_COMMAND)` + `writeByte(16|63|64)` trong `upPotential`, `requestPlayerInfo`, `playerMenuAction`. Bản C# có `Service.messageSubCommand` (`Service.cs:715`).
- Ngoài `Service`, chỉ có 4 chỗ tạo Message để **gửi** (mục A.2). `MessageCollector.java:47` và `:73` có `new Message(b0, data)` nhưng đó là phía **nhận** (dựng Message từ byte đọc trên socket), nên không đưa vào.

---

## Phần A — Client → Server

### A.1 Các method của `Service`

#### `Service.skill_not_focus(byte status)` → `-45` `SKILL_NOT_FOCUS`
- Nguồn: `Service.java:23`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | status | Sub-command thực tế. Giá trị dùng: 0, 1, 2, 3, 4, 6, 7, 8, 9, 10 |

- Gọi từ (đều UI/`Char`):
  - `Char.java:1460`, `:1464`: skill template 10/11 → status 4.
  - `Char.java:1472`: template 6 → status 0.
  - `Char.java:1480`, `:1484`: template 8, bắt đầu/kết thúc gồng → status 1/3.
  - `Char.java:1501`: template 13 → status 6.
  - `Char.java:1509`: template 14 → status 7.
  - `Char.java:1514`: template 21 → status 10. Ngoài ra template 12 → status 8 (`:1519`), template 19 → status 9 (`:1523`).
  - `Char.java:4541`: status 2.
  - Nhiều chỗ gửi 3 để hủy gồng: `:1601`, `:2961`, `:4657`, `:6587`.
  - Gửi 4: `:3864` (skillId 77–83), `:5000`.
- Ý nghĩa gameplay: báo server dùng skill không cần mục tiêu (biến hình, tái tạo năng lượng, gồng/hủy gồng, khiên, …), phân biệt bằng `status`.

#### `Service.login(String username, String pass, String version, byte type)` → `-29/0` `NOT_LOGIN`/`LOGIN`
- Nguồn: `Service.java:38`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | subCmd = 0 | do `messageNotLogin` ghi |
| 1 | UTF | username | |
| 2 | UTF | pass | `""` khi `type=1` |
| 3 | UTF | version | luôn `"2.5.0"` |
| 4 | byte | type | 0 = mật khẩu, 1 = đăng nhập bằng phiên/tài khoản ảo (`userAo`) |
| 5 | byte | `mResources.language` | **bản C# không có field này** |

- Gọi từ:
  - `LoginScr.java:341`: UI, `type = isLogin2 ? 1 : 0`.
  - `LoginScr.java:399`, `ServerListScreen.java:583`, `:799`: UI, `type=1`, pass rỗng.
  - `Controller2.java:551`: server, đáp `LOGINFAIL` sub 1.
  - `Controller2.java:565`: server, đáp `LOGIN2`.
- Ý nghĩa gameplay: đăng nhập tài khoản.

#### `Service.sendServerData(byte action, int id, byte[] data)` → `-110` `SERVER_DATA`
- Nguồn: `Service.java:55`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | 1 (hằng) | tham số `action` bị bỏ qua, luôn ghi 1 |
| 2 | int | id | -1 nếu RMS không có |
| 3 | short | len | chỉ khi `data != null` |
| 4 | bytes[len] | data | chỉ khi `data != null` |

- Gọi từ: `Controller2.java:439`, `:441`. Nguồn: server, đáp `SERVER_DATA` sub 1 (mục B).
- Ý nghĩa gameplay: trả server một blob mà server từng lưu vào RMS của client, dùng như storage phía client.

#### `Service.clanInvite(byte action, int playerID, int clanID, int code)` → `-57` `CLAN_INVITE`
- Nguồn: `Service.java:77`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 0 mời, 1 chấp nhận, 2 từ chối |
| 2 | int | playerID | chỉ khi action = 0 |
| 3 | int | clanID | chỉ khi action ∈ {1,2} |
| 4 | int | code | chỉ khi action ∈ {1,2} |

- Gọi từ: `GameScr.java:1869` (1), `:1875` (2), `:1905` (0). Nguồn: UI.
- Ý nghĩa gameplay: mời người chơi vào bang, hoặc trả lời lời mời vào bang.

#### `Service.giaodich(byte action, int playerID, byte index, int num)` → `-86` `GIAO_DICH`
- Nguồn: `Service.java:101`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | action | giá trị dùng: 0, 1, 2, 3, 4, 5, 7 |
| 2 | int | playerID | chỉ khi action ∈ {0,1} |
| 3 | byte | index | chỉ khi action = 2 (indexUI trong túi, -1 = vàng) |
| 4 | int | num | chỉ khi action = 2 (số lượng / số vàng) |
| 5 | byte | index | chỉ khi action = 4 (bỏ item khỏi khay) |

- Gọi từ (đều UI):
  - `GameScr.java:1811`: 0, mời.
  - `GameScr.java:1822`: 1, chấp nhận lời mời.
  - `Panel.java:2049`, `:2074`, `:5298`: 2, đặt item hoặc vàng.
  - `Panel.java:2397`, `:4334`: 3, hủy khi đóng panel lúc chưa đồng ý.
  - `Panel.java:5309`: 4, rút item.
  - `Panel.java:7534`: 5, khóa.
  - `Panel.java:5313`: 7, đồng ý cuối (action 7002).
- Ý nghĩa gameplay: các bước giao dịch giữa hai người chơi: mời, chấp nhận, đặt/rút item, khóa, đồng ý, hủy.

#### `Service.confirmMenu(short npcID, byte select)` → `32` `OPEN_UI_CONFIRM`
- Nguồn: `Service.java:130`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | short | npcID | template id NPC |
| 2 | byte | select | chỉ số dòng menu |

- Gọi từ:
  - `GameScr.java:1765`: UI.
  - `XmapStep.java:129`: mod XMap.
  - `AutoTDLT.java:32`: mod, NPC 39 dòng 0.
  - `AutoPean.java:66`: mod, cây đậu dòng 0.
- Ý nghĩa gameplay: chọn một dòng trong menu NPC kiểu confirm.

#### `Service.requestMaptemplate(int maptemplateId)` → `-28/10` `NOT_MAP`/`REQUEST_MAPTEMPLATE`
- Nguồn: `Service.java:146`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | subCmd = 10 | |
| 1 | byte | maptemplateId | `writeByte(int)`, cắt còn 8 bit |

- Gọi từ: `Controller.java:4351`. Nguồn: server, xử lý `MAP_INFO` (-24) khi thiếu template map.
- Ý nghĩa gameplay: xin dữ liệu tile/template của map.

#### `Service.requestModTemplate(int modTemplateId)` → `11` (không có tên main trong `Cmd`)
- Nguồn: `Service.java:160`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | short | modTemplateId | mob template id |

- Gọi từ: `Mob.java:330`, `BigBoss.java:325`/`:472`, `BigBoss2.java:204`, `BachTuoc.java:108`, `NewBoss.java:76`, `Char.java:6289` (id 50). Nguồn: UI/engine, tải lười.
- Ý nghĩa gameplay: xin dữ liệu hình/khung hình của một mob template chưa có.

#### `Service.magicTree(byte type)` → `-34` `MAGIC_TREE`
- Nguồn: `Service.java:174`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | type | 1 hoặc 2 |

- Gọi từ: `MagicTree.java:76` (1), UI. `Controller.java:999` (2), server, trong `loadInfoMap`.
- Ý nghĩa gameplay: thao tác hoặc xin thông tin cây đậu thần.

#### `Service.getPlayerMenu(int playerID)` → `-79` `PLAYER_MENU`
- Nguồn: `Service.java:185`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | playerID | |

- Gọi từ: `GameScr.java:1801`, `:4352` (UI). `Controller.java:2661`: server, sau `GIAO_DICH` sub 1.
- Ý nghĩa gameplay: xin danh sách lệnh hiển thị khi chạm vào một người chơi.

#### `Service.updateMap()` → `-28/6` `NOT_MAP`/`UPDATE_MAP`
- Nguồn: `Service.java:199`. Phiên: gI2 nếu có.
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | subCmd = 6 | không có field khác |

- Gọi từ: `Controller.java:316`, `:326`. Nguồn: server, trong `messageNotMap` khi version map lệch.
- Ý nghĩa gameplay: xin gói dữ liệu map mới.

#### `Service.saleItem(byte action, byte type, short id)` → `7` `ITEM_SALE`
- Nguồn: `Service.java:220`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 0 hỏi giá, 1 xác nhận bán |
| 2 | byte | type | 0 body, 1 bag |
| 3 | short | id | index item |

- Gọi từ: `Panel.java:5423`, `:5427` (UI). `AutoSellItems.java:16`, `:17` (mod, gửi 0 rồi 1 liên tiếp).
- Ý nghĩa gameplay: bán item cho shop.

#### `Service.requestPean()` → `-114` `REQUEST_PEAN`
- Nguồn: `Service.java:236`
- Payload: rỗng.
- Gọi từ: `GameScr.java:4685` (UI).
- Ý nghĩa gameplay: xin đậu thần từ thành viên bang.

#### `Service.addFriend(String name)` → `53` `FRIEND_INVITE`
- Nguồn: `Service.java:250`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | UTF | name | |

- Gọi từ: `GameCanvas.java:177` (action 8886), UI.
- Ý nghĩa gameplay: chấp nhận/gửi lời kết bạn theo tên.

#### `Service.setLockInventory(int pass)` → `-104` `LOCK_INVENTORY`
- Nguồn: `Service.java:264`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | pass | |

- Gọi từ: `Panel.java:2002` (UI).
- Ý nghĩa gameplay: đặt/mở khóa rương đồ bằng mật mã.

#### `Service.requestIcon(int id)` → `-67` `REQUEST_ICON`
- Nguồn: `Service.java:278`. Phiên: gI2 nếu có. Gọi `GameCanvas.connect()` trước khi gửi.
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | id | small image id |

- Gọi từ: `SmallImage.java:139`, `:190`, `:222`, `GameCanvas.java:2259`. Nguồn: UI/engine, tải icon lười.
- Ý nghĩa gameplay: xin ảnh icon nhỏ chưa có trong cache.

#### `Service.SendRada(int i, int id)` → `127` (không có tên trong `Cmd`)
- Nguồn: `Service.java:300`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | i | 0 mở radar, 1 dùng/bỏ thẻ |
| 2 | short | id | chỉ khi `id != -1` |

- Gọi từ: `Panel.java:5618` (0), `RadarScr.java:379` (1). Nguồn: UI.
- Ý nghĩa gameplay: radar/sổ sưu tầm thẻ: mở danh sách, bật/tắt dùng một thẻ.

#### `Service.addPartyCancel(int charId)` → `77` `PARTY_CANCEL`
- Nguồn: `Service.java:318`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | charId | |

- Gọi từ: `GameCanvas.java:187` (action 8888), UI.
- Ý nghĩa gameplay: từ chối lời mời vào nhóm.

#### `Service.changeName(String name, int id)` → `-28/18` `NOT_MAP`/`CHANGE_NAME`
- Nguồn: `Service.java:332`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | subCmd = 18 | |
| 1 | int | id | |
| 2 | UTF | name | |

- Gọi từ: `GameCanvas.java:316` (action 88829), UI.
- Ý nghĩa gameplay: đổi tên nhân vật.

#### `Service.imageSource(MyVector vID)` → `-111` `GET_IMAGE_SOURCE2`
- Nguồn: `Service.java:347`. Phiên: gI2 nếu có. Nếu không có, gửi trên gI và bật `reciveFromMainSession`.
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | short | n | `vID.size()` |
| 2 | UTF ×n | ImageSource.id | lặp n lần |

- Gọi từ: `ImageSource.java:19`, `:42`. Nguồn: engine, kiểm tra version ảnh.
- Ý nghĩa gameplay: gửi danh sách id nguồn ảnh đang có để server đối chiếu version.

#### `Service.buyItem(byte type, int id, int quantity)` → `6` `ITEM_BUY`
- Nguồn: `Service.java:377`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | type | 0, 1, 2, 3 (loại tiền / tab shop) |
| 2 | short | id | item template id hoặc index |

  `quantity` bị bỏ qua. Bản C# ghi thêm `short quantity` khi `quantity > 1`.
- Gọi từ: `Panel.java:5399`, `:5402`, `:5405`, `:5408`, `:5412`, `:5429` (UI). `AutoTDLT.java:38` (mod, mua item 521 bằng type 1).
- Ý nghĩa gameplay: mua item từ shop NPC.

#### `Service.openLockAccProtect(int pass)` → `-28/39` `NOT_MAP`/`ME_OPEN_LOCK`
- Nguồn: `Service.java:398`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | subCmd = 39 | |
| 1 | int | pass | |

- Gọi từ: `GameCanvas.java:329` (action 88837), UI.
- Ý nghĩa gameplay: mở khóa bảo vệ tài khoản.

#### `Service.joinClan(int id, byte action)` → `-49` `CLAN_JOIN`
- Nguồn: `Service.java:412`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | id | id tin nhắn xin vào bang |
| 2 | byte | action | 1 duyệt, 0 từ chối |

- Gọi từ: `Panel.java:3262`, `:3264` (UI).
- Ý nghĩa gameplay: chủ bang duyệt/từ chối đơn xin vào bang.

#### `Service.charInfo(String day, String month, String year, String address, String cmnd, String dayCmnd, String noiCapCmnd, String sdt, String name)` → `42` `USER_INFO`
- Nguồn: `Service.java:428`
- Payload: 9 × UTF theo đúng thứ tự tham số: day, month, year, address, cmnd, dayCmnd, noiCapCmnd, sdt, name.
- Gọi từ: `RegisterScreen.java:411` (UI). Các field address/cmnd/dayCmnd/noiCapCmnd được truyền `""`.
- Ý nghĩa gameplay: khai báo thông tin chủ tài khoản (ngày sinh, SĐT, tên) theo yêu cầu đăng ký.

#### `Service.SendCrackBall(byte type, byte soluong)` → `-127` `LUCKY_ROUND`
- Nguồn: `Service.java:450`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | type | `typePrice` hoặc 2 |
| 2 | byte | soluong | chỉ khi `soluong > 0` |

- Gọi từ:
  - `CrackBallScr.java:266`, `:475`: UI, `(typePrice, 0)`.
  - `CrackBallScr.java:361`: UI, `(2, số bóng)`.
  - `AutoCrackBallTask.java:24-49` gọi gián tiếp qua `CrackBallScr.accessCrack`. File này không có trong C#, nên tính là mod.
- Ý nghĩa gameplay: vòng quay may mắn / đập bóng: mở màn hoặc đập n bóng.

#### `Service.createChar(String name, int gender, int hair)` → `-28/2` `NOT_MAP`/`CREATE_PLAYER`
- Nguồn: `Service.java:468`. Dựng inline `new Message(NOT_MAP)` + `writeByte(2)`, không qua helper. Không gọi `cleanup()`.
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | subCmd = 2 | |
| 1 | UTF | name | |
| 2 | byte | gender | 0 Trái Đất, 1 Namek, 2 Xayda |
| 3 | byte | hair | head id (cắt 8 bit) |

- Gọi từ: `CreateCharScr.java:273` (UI).
- Ý nghĩa gameplay: tạo nhân vật mới.

#### `Service.friend(byte action, int playerId)` → `-80` `FRIEND`
- Nguồn: `Service.java:484`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 0 xem danh sách, 1 thêm, 2 xóa |
| 2 | int | playerId | chỉ khi `playerId != -1` |

- Gọi từ: `GameScr.java:1806` (1), `Panel.java:5316` (1), `:5318` (2), `:7822` (0). Nguồn: UI.
- Ý nghĩa gameplay: quản lý danh sách bạn bè.

#### `Service.requestChangeMap()` → `-23` `MAP_CHANGE`
- Nguồn: `Service.java:503`
- Payload: rỗng.
- Gọi từ:
  - `Waypoint.java:36`: UI, đi vào cổng chuyển map.
  - `Char.java:1664`, `:4112`: UI.
  - `XmapStep.java:52`, `:168`: mod XMap.
- Ý nghĩa gameplay: xin chuyển sang map kế qua waypoint mà nhân vật đang đứng.

#### `Service.finishUpdate(int playerID)` → `-38` `FINISH_UPDATE`
- Nguồn: `Service.java:509`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | playerID | nhân vật được chọn |

- Gọi từ: `ChooseCharScr.java:28` (UI).
- Ý nghĩa gameplay: chọn nhân vật để vào game, sau khi đã cập nhật xong dữ liệu.

#### `Service.crystalCollectLock(Item[] items)` → `13` `UPPEARL_LOCK`
- Nguồn: `Service.java:522`. Gọi `GameCanvas.msgdlg.pleaseWait()` trước khi gửi.
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte ×k | items[i].indexUI | chỉ các phần tử khác null. **Không có count**, độ dài = số byte còn lại |

- Gọi từ: `GameCanvas.java:244` (action 88814), UI.
- Ý nghĩa gameplay: gửi danh sách item để thu thập/ghép ngọc (khóa).

#### `Service.sendCheckController()` → `-120` `CHECK_CONTROLLER`
- Nguồn: `Service.java:544`. Ghi `curCheckController` = thời điểm gửi.
- Payload: rỗng.
- Gọi từ:
  - `Controller2.java:386`: server, echo `CHECK_CONTROLLER`.
  - `GameScr.java:1208`: UI, khi gõ chat `pingABCD`.
  - `Res.java:574`.
- Ý nghĩa gameplay: ping đo độ trễ vòng controller. Client echo lại mỗi khi server gửi -120.

#### `Service.kigui(byte action, int itemId, byte moneyType, int money, int quaintly)` → `-100` `KIGUI`
- Nguồn: `Service.java:558`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 0..5 |
| 2 | short | itemId | action = 0 |
| 3 | byte | moneyType | action = 0 |
| 4 | int | money | action = 0 (giá) |
| 5 | int | quaintly | action = 0 (số lượng) |
| 2' | short | itemId | action ∈ {1,2} |
| 2'' | short | itemId | action = 3 |
| 3'' | byte | moneyType | action = 3 (0 = coin/`buyCoin`, 1 = gold/`buyGold`) |
| 4'' | int | money | action = 3 |
| 2''' | byte | tab | action = 4 (`moneyType` mang giá trị tab) |
| 3''' | byte | page | action = 4 (`money` cắt 8 bit) |
| 2'''' | short | itemId | action = 5 |

- Gọi từ (đều UI):
  - `Panel.java:2080`, `:2088`: 0, đăng ký gửi.
  - `Panel.java:5552`: 1, hủy ký gửi.
  - `Panel.java:5555`: 2, nhận tiền.
  - `Panel.java:5559`, `:5563`: 3, mua.
  - `Panel.java:303`, `:307`, `:336`, `:340`, `:5069`, …: 4, lật trang.
  - `Panel.java:5566`: 5, đẩy lên top.
- Ý nghĩa gameplay: shop ký gửi giữa người chơi.

#### `Service.setClientType()` → `-29/2` `NOT_LOGIN`/`CLIENT_INFO`
- Nguồn: `Service.java:601`. Nạp `mSystem.clientType` từ RMS nếu có.
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | subCmd = 2 | |
| 1 | byte | `mSystem.clientType` | |
| 2 | byte | `mGraphics.zoomLevel` | |
| 3 | bool | false | |
| 4 | int | `GameCanvas.w` | |
| 5 | int | `GameCanvas.h` | |
| 6 | bool | `TField.isQwerty` | |
| 7 | bool | `GameCanvas.isTouch` | |
| 8 | UTF | `microedition.platform + "|2.5.0"` | |
| 9 | short + bytes | dữ liệu `res\info` | chỉ khi resource tồn tại. Code decompile hỏng (`((Object[])null).length` → NPE), xem nghi vấn |

- Gọi từ:
  - `Controller.java:229`: server/handshake, `onConnectOK` phiên chính.
  - `GameCanvas.java:215` (action 9999): UI.
  - `LoginScr.java:398`, `ServerListScreen.java:582`, `:794`: UI.
  - `Controller2.java:564`: server, đáp `LOGIN2`.
- Ý nghĩa gameplay: khai báo thông tin thiết bị/màn hình trước khi đăng nhập.

#### `Service.chat(String text)` → `44` `CHAT_MAP`
- Nguồn: `Service.java:632`. **Mod hook:** nếu `TaiptMod.getInstance().handleChatCommand(text)` trả `true`, gói **không** được gửi (lệnh chat của mod bị nuốt).
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | UTF | text | |

- Gọi từ:
  - `GameScr.java:1221`: UI, `onChatFromMe`, sau khi `ModSettingInput.handleInput` không nhận.
  - `AutoChat.java:24`, `:28`: mod.
- Ý nghĩa gameplay: chat công khai trong map.

#### `Service.login2(String user)` → `-101` `LOGIN2`
- Nguồn: `Service.java:649`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | UTF | user | mọi call site truyền `""` |
| 2 | byte | 1 (hằng) | |

- Gọi từ: `LoginScr.java:403`, `ServerListScreen.java:512`, `:585`, `:801` (UI, chơi ngay không cần tài khoản).
- Ý nghĩa gameplay: xin server cấp tài khoản ảo. Server trả `LOGIN2` kèm username (mục B).

#### `Service.petInfo()` → `-107` `PET_INFO`
- Nguồn: `Service.java:665`
- Payload: rỗng.
- Gọi từ: `Panel.java:1034` (UI). `TaiptMod.java:926` (mod, **poll mỗi 20 tick** khi có đệ tử).
- Ý nghĩa gameplay: xin thông tin đệ tử.

#### `Service.enemy(byte b, int charID)` → `-99` `ENEMY_LIST`
- Nguồn: `Service.java:679`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | b | 0 xem danh sách, 1 / 2 thao tác với kẻ thù |
| 2 | int | charID | chỉ khi b ∈ {1,2} |

- Gọi từ: `Panel.java:7826` (0), `:5497` (1), `:5500` (2). Nguồn: UI.
- Ý nghĩa gameplay: danh sách kẻ thù (xem, tìm/đến, xóa).

#### `Service.transportNow()` → `-105` `TRANSPORT`
- Nguồn: `Service.java:698`
- Payload: rỗng.
- Gọi từ: `TransportScr.java:119` (UI).
- Ý nghĩa gameplay: dịch chuyển ngay, bỏ qua thời gian chờ của màn hình di chuyển.

#### `Service.pickItem(int itemMapId)` → `-20` `ITEMMAP_MYPICK`
- Nguồn: `Service.java:712`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | short | itemMapId | -1 trong mod |

- Gọi từ:
  - `GameScr.java:446`, `:1770`: UI. `GameScr:4082`/`:4431` gọi `this.pickItem()` rồi gián tiếp tới đây.
  - `AutoPick.java:98`: mod.
  - `TaiptMod.java:922`: mod, gửi `-1` **mỗi 10 tick** khi ở map nhà (`cgender + 21`).
- Ý nghĩa gameplay: nhặt vật phẩm rơi trên map.

#### `Service.finishUpdate()` → `-38` `FINISH_UPDATE`
- Nguồn: `Service.java:732`. Overload không tham số.
- Payload: rỗng.
- Gọi từ: `LoginScr.java:142`, `ServerListScreen.java:116` (UI).
- Ý nghĩa gameplay: báo đã tải xong dữ liệu cập nhật. Phiên bản có `int` dùng khi chọn nhân vật.

#### `Service.charMove()` → `-7` `PLAYER_MOVE`
- Nguồn: `Service.java:746`
- Điều kiện gửi: `!Char.ischangingMap`, có dịch chuyển (dx ≠ 0 hoặc dy ≠ 0 so với `cxSend`/`cySend`), `!Controller.isStopReadMessage`, `!isTeleport`, `cy > 0`, `!telePortSkill`. Sau khi gửi, cập nhật `cxSend`/`cySend` và tăng `GameScr.tickMove`.
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | onAir | 1 nếu `tileTypeAt(cx,cy) == 0` (đang bay), ngược lại 0 |
| 2 | short | cx | |
| 3 | short | cy | **chỉ khi dy ≠ 0** |

- Gọi từ:
  - UI: `GameScr.java:1702`, `:3415`, …, `:4264` (11 chỗ); `Char.java` (15 chỗ); `Waypoint.java:24`, `:29`, `:35`; `Controller.java:682` (`loadCurrMap`, server).
  - Mod: `TaiptMod.java:887` (rơi/bay), `TaiptMod.java:977`, `:980`, `:983` (`teleportTo`, 3 gói liên tiếp); `AutoMove.java:52`; `AutoKaioken.java:25`, `:30`; `PetHelper.java:34`, `:100`.
- Ý nghĩa gameplay: cập nhật vị trí nhân vật lên server.

#### `Service.requestBagImage(int bagId)` → `-63` `GET_BAG`
- Nguồn: `Service.java:783`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | short | bagId | |

- Gọi từ: `Char.java:436` (UI/engine).
- Ý nghĩa gameplay: xin dữ liệu hình cánh/ba lô.

#### `Service.selectSkill(int skillTemplateId)` → `34` `SKILL_SELECT`
- Nguồn: `Service.java:798`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | short | skillTemplateId | |

- Gọi từ:
  - `GameScr.java:2738`, `:3987`, `:5235`, `:5256`, `:5523`: UI.
  - `Controller.java:1852`: server, sau khi nhận skill.
  - `AutoHealNamek.java:34`, `:36`, `:44`, `:46`: mod, chọn skill 7 (trị thương) rồi trả lại skill cũ.
- Ý nghĩa gameplay: chọn skill đang dùng.

#### `Service.upPotential(int typePotential, int num)` → `-30/16` `SUB_COMMAND`/`POTENTIAL_UP`
- Nguồn: `Service.java:813`. Dựng inline, không qua helper.
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | sub = 16 | |
| 1 | byte | typePotential | chỉ số (HP/KI/SĐ/giáp/chí mạng) |
| 2 | short | num | 1 / 10 / 100 |

- Gọi từ: `Panel.java:5459`, `:5463`, `:5467` (UI). `AutoUpPotential.java:85` (mod).
- Ý nghĩa gameplay: cộng điểm tiềm năng.

#### `Service.wakeUpFromDead()` → `-16` `ME_LIVE`
- Nguồn: `Service.java:833`
- Payload: rỗng.
- Gọi từ: `GameScr.java:1902` (UI). `TaiptMod.java:946` (mod, tự hồi sinh mỗi 20 tick khi chết và còn ngọc).
- Ý nghĩa gameplay: hồi sinh tại chỗ, mất ngọc.

#### `Service.cancelInviteTrade()` → `50` `TRADE_INVITE_CANCEL`
- Nguồn: `Service.java:847`. Code ghi `new Message((byte)50)`. Trong `Cmd`, giá trị 50 vừa là `TRADE_INVITE_CANCEL` vừa là `GAME_INFO`.
- Payload: rỗng.
- Gọi từ: `GameCanvas.java:238` (action 88811), UI.
- Ý nghĩa gameplay: từ chối lời mời giao dịch.

#### `Service.clanImage(byte id)` → `-62` `CLAN_IMAGE`
- Nguồn: `Service.java:861`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | id | clan image id |

- Gọi từ: `ClanImage.java:34` (UI/engine).
- Ý nghĩa gameplay: xin ảnh biểu tượng bang.

#### `Service.useItem(byte type, byte where, byte index, short template)` → `-43` `USE_ITEM`
- Nguồn: `Service.java:875`. **Không gửi** nếu `Char.myCharz().statusMe == 14` (đang chết).
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | type | 0 dùng, 1 vứt, 2/3 xác nhận theo yêu cầu server, -1 túi nhanh |
| 2 | byte | where | 0 body, 1 bag, 2 … |
| 3 | byte | index | -1 = dùng theo template |
| 4 | short | template | **chỉ khi index == -1** |

- Gọi từ:
  - UI: `GameScr.java:2852` (`-1,-1,-1`), `:2869`, `:2888`, `:3115`, …; `Panel.java:5349`, `:5351`, `:5369`, `:5385`, `:5391`; `Char.java:4644`.
  - Mod:
    - `Panel.java:4743`: hook `TaiptMod.filterItemEnabled`, tự xác nhận trong `itemRequest`.
    - `AutoUseBuffItems.java:94`, `:132`, `:151`, `:162`.
    - `TaiptMenu.java:153`–`:166`.
    - `XMap.java:107`: dùng capsule theo template.
    - `AutoDropFilteredItems.java:9`: type 1 = vứt.
- Ý nghĩa gameplay: dùng, vứt hoặc xác nhận item trong túi/người.

#### `Service.speacialSkill(byte index)` → `112` `SPEACIAL_SKILL`
- Nguồn: `Service.java:897`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | 0 (hằng) | tham số `index` bị bỏ qua. Bản C# ghi `index` |

- Gọi từ: `Panel.java:3059` (UI).
- Ý nghĩa gameplay: mở/xin thông tin nội tại (special skill).

#### `Service.leaveClan()` → `-55` `CLAN_LEAVE`
- Nguồn: `Service.java:911`
- Payload: rỗng.
- Gọi từ: `Panel.java:3177` (UI).
- Ý nghĩa gameplay: rời bang.

#### `Service.requestMagicTree(byte type)` → `-34` `MAGIC_TREE`
- Nguồn: `Service.java:926`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | 2 (hằng) | tham số `type` bị bỏ qua |

- Gọi từ: `MagicTree.java:105` (UI).
- Ý nghĩa gameplay: xin trạng thái cây đậu. Gói giống hệt `magicTree((byte)2)`.

#### `Service.sendCheckMap()` → `-121` `CHECK_MAP`
- Nguồn: `Service.java:941`. Ghi `curCheckMap` = thời điểm gửi.
- Payload: rỗng.
- Gọi từ: `Controller2.java:382` (server echo), `GameScr.java:1209` (`pingABCD`), `Res.java:578`.
- Ý nghĩa gameplay: ping vòng map, tương tự `CHECK_CONTROLLER`.

#### `Service.petStatus(byte status)` → `-108` `PET_STATUS`
- Nguồn: `Service.java:955`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | status | 0 đi theo, 1 bảo vệ, 2 tấn công, 3 về nhà, 4 hợp thể, 5 hợp thể vĩnh viễn (`Panel.strStatus`, `Panel.java:846`) |

- Gọi từ:
  - `GameScr.java:1908` (5), `Panel.java:3555` (selected): UI.
  - `TaiptMod.java:953`, `:958`, `:963`, `:968` (0..3): mod, ép trạng thái đệ tử.
  - `AutoKaioken.java:17` (1): mod.
- Ý nghĩa gameplay: ra lệnh trạng thái cho đệ tử.

#### `Service.menuId(short menuId)` → `27` `OPEN_MENU_ID`
- Nguồn: `Service.java:969`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | short | menuId | |

- Gọi từ: `GameCanvas.java:260` (action 88819), UI.
- Ý nghĩa gameplay: chọn một mục menu do server định nghĩa theo id.

#### `Service.chatGlobal(String text)` → `-71` `CHAT_THEGIOI_CLIENT`
- Nguồn: `Service.java:983`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | UTF | text | |

- Gọi từ: `Panel.java:2014` (UI).
- Ý nghĩa gameplay: chat thế giới (tốn ngọc).

#### `Service.acceptInviteTrade(int playerMapId)` → `37` `TRADE_INVITE_ACCEPT`
- Nguồn: `Service.java:997`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | playerMapId | |

- Gọi từ: `GameCanvas.java:233` (action 88810), UI.
- Ý nghĩa gameplay: chấp nhận lời mời giao dịch. Song song với `giaodich(1)`.

#### `Service.getEffData(short id)` → `-66` `GET_EFFDATA`
- Nguồn: `Service.java:1011`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | short | id | effect id |

- Gọi từ: `Effect.java:322`, `:388` (engine).
- Ý nghĩa gameplay: xin dữ liệu hiệu ứng chưa có.

#### `Service.sendPlayerAttack(MyVector vMob, MyVector vChar, int type)` → `-60` / `54` / `-4` / `67`
- Nguồn: `Service.java:1025`. Một method dựng 4 opcode khác nhau. `type == 0` thì không gửi gì.
- Chọn opcode:

| điều kiện | opcode |
|---|---|
| vMob > 0 && vChar > 0 && type == 1 | `-4` `PLAYER_ATTACK_N_P` |
| vMob > 0 && vChar > 0 && type == 2 | `67` `PLAYER_ATTACK_P_N` |
| vMob > 0 && vChar > 0 && type khác | `message` null → NPE bị nuốt, không gửi |
| chỉ vMob > 0 | `54` `PLAYER_ATTACK_NPC` |
| chỉ vChar > 0 | `-60` `PLAYER_ATTACK_PLAYER` |

- Payload `-4`/`67` (giống hệt nhau):

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | n = vMob.size() | |
| 2 | byte ×n | mob.mobId | |
| 3 | int ×m | char.charID | -1 nếu phần tử null. **Không có count m** |
| 4 | byte | `Char.myCharz().cdir` | hướng mặt |

- Payload `54`:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | lặp ×n | mob | `byte mobId` nếu `!isMobMe`; ngược lại `byte -1` + `int mobId` (mob của người chơi). **Không có count** |
| 2 | byte | cdir | |

- Payload `-60`:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int ×m | charID | **không có count**, m = (len - 1) / 4 |
| 2 | byte | cdir | |

- Gọi từ:
  - UI: `Char.java:5833`. Gửi `type = 1` nếu có `mobFocus`, `2` nếu có `charFocus`; tối đa một vector có phần tử, nên `-4`/`67` không đạt được.
  - Mod:
    - `AutoAttack.java:127` (mob, 1), `:136` (char, 2).
    - `AutoTanSat.java:432` (char, 2), `:437` (mob, -1).
    - `AutoSkillExecutor.java:173` (mob, -1), `:177` (char, 1).
    - `AutoHealNamek.java:57` (char, -1).
    - `PetHelper.java:47` (mob, 1), `:54`, `:63` (char, 2).
- Ý nghĩa gameplay: dùng skill đang chọn tấn công mob, người chơi, hoặc cả hai. Với skill trị thương (id 7) gói `-60` là hồi sinh/hồi máu đồng đội.

#### `Service.sendDelAcc()` → `69` `DEL_ACC`
- Nguồn: `Service.java:1084`
- Payload: rỗng.
- Gọi từ: `Panel.java:955` (UI, mục cuối của tool panel khi `SoundMn.isShowDeleteAccount`).
- Ý nghĩa gameplay: yêu cầu xóa tài khoản.

#### `Service.requestMapSelect(int selected)` → `-91` `MAP_TRASPORT`
- Nguồn: `Service.java:1096`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | selected | chỉ số map trong danh sách server gửi |

- Gọi từ: `Panel.java:5110` (UI). `XMap.java:122` (mod, chọn map đích của capsule).
- Ý nghĩa gameplay: chọn map đích khi dùng capsule/tàu vũ trụ.

#### `Service.openMenu(int npcId)` → `33` `OPEN_UI_MENU`
- Nguồn: `Service.java:1111`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | short | npcId | template id NPC |

- Gọi từ:
  - `GameScr.java:4311`, `Panel.java:962`, `:1027` (NPC 54): UI.
  - `XmapStep.java:125`: mod.
  - `AutoTDLT.java:31` (NPC 39): mod.
  - `AutoPean.java:30`, `:64`: mod.
- Ý nghĩa gameplay: mở menu thoại của NPC.

#### `Service.requestChangeZone(int zoneId)` → `21` `ZONE_CHANGE`
- Nguồn: `Service.java:1126`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | zoneId | -1 trong `Controller` (có thể nghĩa là khu bất kỳ) |

- Gọi từ:
  - `Panel.java:5108`, `GameScr.java:1781` (zone 0): UI.
  - `Controller.java:3319`: server. Khi nhận `-60` bị người chơi khác đánh trong lúc auto-play, client đổi khu `-1`.
  - Mod: `AutoJoinZone.java:34`, `BossZoneScanner.java:118`, `AvoidBoss.java:23`, `AutoThread.java:48` (reconnect), `GoBack.java:54`.
- Ý nghĩa gameplay: chuyển khu (zone) trong cùng map.

#### `Service.sendCardInfo(String NAP, String PIN)` → `-28/16` `NOT_MAP`/`INPUT_CARD`
- Nguồn: `Service.java:1137`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | subCmd = 16 | |
| 1 | UTF | NAP | serial |
| 2 | UTF | PIN | mã thẻ |

- Gọi từ: `MoneyCharge.java:31` (UI).
- Ý nghĩa gameplay: nạp thẻ cào.

#### `Service.getImgByName(String nameImg)` → `66` (`Cmd.ME_DIE_EXP_DOWN`, thực chất `GET_IMG_BY_NAME`)
- Nguồn: `Service.java:1152`. Trong `Cmd`, 66 có hai tên: `ME_DIE_EXP_DOWN` (main) và `GET_IMG_BY_NAME` (nhóm sub -28). Deobfuscator chọn tên đầu. Theo ngữ nghĩa thì là lấy ảnh theo tên, và gói gửi ở main 66, không phải `-28/66`.
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | UTF | nameImg | |

- Gọi từ: `ImgByName.java:47` (engine).
- Ý nghĩa gameplay: xin ảnh theo tên file.

#### `Service.new_skill_not_focus(byte idTemplateSkill, byte dir, short x, short y)` → `-45/20` `SKILL_NOT_FOCUS`
- Nguồn: `Service.java:1167`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | 20 (hằng) | sub-command |
| 2 | byte | idTemplateSkill | |
| 3 | short | `myCharz().cx` | vị trí hiện tại |
| 4 | short | `myCharz().cy` | |
| 5 | byte | dir | |
| 6 | short | x | điểm đích |
| 7 | short | y | |

- Gọi từ: `Char.java:2649` (UI, skill mới có điểm đích).
- Ý nghĩa gameplay: dùng skill định hướng theo điểm (chưởng/laze mới).

#### `Service.menu(int npcId, int menuId, int optionId)` → `22` `MENU`
- Nguồn: `Service.java:1186`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | npcId | cắt 8 bit |
| 2 | byte | menuId | |
| 3 | byte | optionId | |

- Gọi từ:
  - `GameCanvas.java:250`, `:271`, `:286`, `:290`: UI (actions 88817, 88820, 88821).
  - `GameCanvas.java:433` (npc 4, action 888392): UI.
  - `AutoPean.java:65`: mod, `(cây đậu, 0, 0)`.
- Ý nghĩa gameplay: chọn mục trong menu NPC kiểu cũ (template menu).

#### `Service.searchClan(String text)` → `-47` `CLAN_SEARCH`
- Nguồn: `Service.java:1202`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | UTF | text | `""` = danh sách mặc định |

- Gọi từ: `Panel.java:1971`, `:2459`, `:3102`, `:3197` (UI).
- Ý nghĩa gameplay: tìm bang theo tên.

#### `Service.getClan(byte action, int imgId, String slogan)` → `-46` `CLAN_CREATE_INFO`
- Nguồn: `Service.java:1217`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 1, 2, 3, 4 |
| 2 | short | imgId | chỉ khi action ∈ {2,4} |
| 3 | UTF | slogan | chỉ khi action ∈ {2,4} (với 2 là tên bang) |

- Gọi từ:
  - `GameScr.java:1861`, `Panel.java:3097`: action 1, mở tạo bang.
  - `TabClanIcon.java:118`: action 2, tạo bang với icon và tên.
  - `Panel.java:3187`, `:3192`: action 3.
  - `TabClanIcon.java:122`, `Panel.java:1992`: action 4, đổi icon/khẩu hiệu.
  - Nguồn: UI.
- Ý nghĩa gameplay: tạo bang và chỉnh thông tin bang.

#### `Service.getArchivemnt(int index)` → `-76` `ARCHIVEMENT`
- Nguồn: `Service.java:1237`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | index | |

- Gọi từ: `Panel.java:4762`, `:4767` (UI).
- Ý nghĩa gameplay: nhận thưởng nhiệm vụ thành tích.

#### `Service.clearAccProtect(int pass2)` → `-28/41` `NOT_MAP`/`ME_CLEAR_LOCK`
- Nguồn: `Service.java:1252`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | subCmd = 41 | |
| 1 | int | pass2 | |

- Gọi từ: `GameCanvas.java:430` (action 888391), UI.
- Ý nghĩa gameplay: gỡ bỏ khóa bảo vệ tài khoản.

#### `Service.clanDonate(int id)` → `-54` `CLAN_DONATE`
- Nguồn: `Service.java:1266`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | id | id tin nhắn xin đậu |

- Gọi từ: `Panel.java:3258`, `:5449` (UI). `AutoPean.java:86` (mod, tự cho đậu).
- Ý nghĩa gameplay: cho đậu thần cho thành viên bang đã xin.

#### `Service.sendTop(String topName, byte selected)` → `-96` `TOP`
- Nguồn: `Service.java:1281`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | UTF | topName | |
| 2 | byte | selected | |

- Gọi từ: `Panel.java:7575` (UI).
- Ý nghĩa gameplay: chọn một người trong bảng xếp hạng.

#### `Service.getItem(byte type, byte id)` → `-40` `GET_ITEM`
- Nguồn: `Service.java:1296`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | type | `Panel.BOX_BAG`=0, `BAG_BOX`=1, `BODY_BOX`=3, `BAG_BODY`=4, `BODY_BAG`=5, `BAG_PET`=6, `PET_BAG`=7 (`Panel.java:39-45`) |
| 2 | byte | id | index nguồn |

- Gọi từ: `Panel.java:5341`, `:5343`, `:5347`, `:5357`, `:5374`, `:5393`, `:5396` (UI). `LockPlayer.java:158` (mod, type 4: mặc đồ từ túi).
- Ý nghĩa gameplay: chuyển item giữa rương, túi, người và đệ tử.

#### `Service.checkMMove(int second)` → `-78` `CHECK_MOVE`
- Nguồn: `Service.java:1311`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | second | số giây để gửi 100 gói `PLAYER_MOVE` |

- Gọi từ: `GameScr.java:4863`. Engine gửi khi `GameScr.tickMove == 100`; `tickMove` tăng trong `charMove`.
- Ý nghĩa gameplay: chống speed-hack. Server so tốc độ gửi gói di chuyển.

#### `Service.getMapOffline()` → `-33` `MAP_OFFLINE`
- Nguồn: `Service.java:1322`
- Payload: rỗng.
- Gọi từ: `Waypoint.java:31`, `Char.java:1662`, `:4109` (UI). `XmapStep.java:54`, `:166` (mod).
- Ý nghĩa gameplay: xin chuyển map ở waypoint loại offline (map riêng, ví dụ nhà). Gửi thay cho `requestChangeMap`.

#### `Service.gotoPlayer(int id)` → `18` `REQUEST_PLAYERS`
- Nguồn: `Service.java:1337`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | id | charID |

- Gọi từ: `Panel.java:5320` (UI, từ danh sách bạn). `LockPlayer.java:167` (mod).
- Ý nghĩa gameplay: dịch chuyển tới chỗ một người chơi (bạn bè/kẻ thù, cần item).

#### `Service.getFlag(byte action, byte flagType)` → `-103` `CHANGE_FLAG`
- Nguồn: `Service.java:1351`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 0 xem danh sách cờ, 1 đổi cờ, 2 xin ảnh cờ |
| 2 | byte | flagType | chỉ khi action ≠ 0 |

- Gọi từ:
  - `Panel.java:968`, `:1039`, `GameCanvas.java:361` (0): UI.
  - `GameScr.java:2437`, `:2459`, `:2483` (2): engine, `updateCharFlagImage`.
  - `AutoFlag.java:33` (1, 8), `:38` (1, 0): mod.
  - `PetHelper.java:51`, `:58` (1, 8): mod, bật cờ 8 trước khi đánh người.
- Ý nghĩa gameplay: chọn cờ PK. Cờ 8 là cờ đánh tự do.

#### `Service.playerMenuAction(int charId, short select)` → `-30/64` `SUB_COMMAND`/`PLAYER_MENU_ACTION`
- Nguồn: `Service.java:1370`. Dựng inline.
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | sub = 64 | |
| 1 | int | charId | |
| 2 | short | select | `charFocus.menuSelect` |

- Gọi từ: `GameScr.java:1830` (UI).
- Ý nghĩa gameplay: chọn một lệnh trong menu người chơi do server gửi.

#### `Service.clientOk()` → `-28/13` `NOT_MAP`/`CLIENT_OK`
- Nguồn: `Service.java:1386`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | subCmd = 13 | không có field khác |

- Gọi từ: `Controller.java:378` (server, `messageNotMap` sau khi cập nhật xong). `GameScr.java:5557` (engine).
- Ý nghĩa gameplay: báo client đã sẵn sàng vào game.

#### `Service.finishLoadMap()` → `-39` `FINISH_LOADMAP`
- Nguồn: `Service.java:1400`
- Payload: rỗng.
- Gọi từ: `GameScr.java:3867` (engine). `XMap.java:370` (mod).
- Ý nghĩa gameplay: báo đã tải xong map. Server bắt đầu gửi người chơi/mob.

#### `Service.activeAccProtect(int pass)` → `-28/37` `NOT_MAP`/`ME_ACTIVE`
- Nguồn: `Service.java:1415`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | subCmd = 37 | |
| 1 | int | pass | |

- Gọi từ: `GameCanvas.java:416` (action 888361), UI.
- Ý nghĩa gameplay: kích hoạt khóa bảo vệ tài khoản.

#### `Service.getBgTemplate(short id)` → `-32` `BACKGROUND_TEMPLATE`
- Nguồn: `Service.java:1429`. Phiên: gI2 nếu có.
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | short | id | `BgItem.idImage` |

- Gọi từ:
  - `Controller.java:1100`, `:1131`: server, `loadInfoMap`.
  - `CreateCharScr.java:489`, `SelectCharScr.java:129`: UI. `SelectCharScr` không có bản C#, chưa rõ là gốc hay mod.
- Ý nghĩa gameplay: xin ảnh vật thể nền.

#### `Service.funsion(byte type)` → `125` `FUSION`
- Nguồn: `Service.java:1451`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | type | 4 hoặc 5 |

- Gọi từ: `Char.java:2101`, trong `setFusion`. Đây là **echo** khi server gửi `FUSION` (125, `Controller2.java:1020`) với type 4/5 cho chính mình. **Mod hook:** nếu `HideObjects.hideFusion` bật thì không echo.
- Ý nghĩa gameplay: xác nhận hiệu ứng hợp thể với server.

#### `Service.sendClientInput(TField[] t)` → `-125` `CLIENT_INPUT`
- Nguồn: `Service.java:1466`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | n | `t.length` |
| 2 | UTF ×n | t[i].getText() | |

- Gọi từ: `ClientInput.java:167`, `:183` (UI).
- Ý nghĩa gameplay: gửi các ô nhập liệu mà server yêu cầu qua `CLIENT_INPUT` (mục B).

#### `Service.updateSkill()` → `-28/7` `NOT_MAP`/`UPDATE_SKILL`
- Nguồn: `Service.java:1485`. Phiên: gI2 nếu có.
- Payload: chỉ subCmd = 7.
- Gọi từ: `Controller.java:332`, `:342` (server, `messageNotMap`).
- Ý nghĩa gameplay: xin dữ liệu skill mới.

#### `Service.chatPlayer(String text, int id)` → `-72` `CHAT_PLAYER`
- Nguồn: `Service.java:1506`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | id | người nhận |
| 2 | UTF | text | |

- Gọi từ: `GameScr.java:1204`, `Panel.java:2028` (UI).
- Ý nghĩa gameplay: chat riêng.

#### `Service.clanRemote(int id, byte role)` → `-56` `CLAN_REMOTE`
- Nguồn: `Service.java:1521`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | id | member id |
| 2 | byte | role | 0, 1, 2, -1 (đuổi) |

- Gọi từ: `Panel.java:5451`, `:5453`, `:5455`, `:5457` (UI).
- Ý nghĩa gameplay: phong chức hoặc đuổi thành viên bang.

#### `Service.mobCapcha(char ch)` → `-85` `MOB_CAPCHA`
- Nguồn: `Service.java:1537`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | char | ch | 2 byte |

- Gọi từ: `GameScr.java:2392`, `:3723` (UI).
- Ý nghĩa gameplay: nhập từng ký tự captcha chống bot (mob captcha).

#### `Service.player_vs_player(byte action, byte type, int playerId)` → `-59` `PLAYER_VS_PLAYER`
- Nguồn: `Service.java:1552`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 0 mời, 1 chấp nhận, 2 … |
| 2 | byte | type | 3 so tài, 4 đấu (cừu sát) |
| 3 | int | playerId | -1 khi không có |

- Gọi từ: `GameScr.java:1697`, `:1701`, `:1710`, `:1714`, `:1720`, `:1724`, `:1728` (UI, actions 2000–2006).
- Ý nghĩa gameplay: mời/chấp nhận thách đấu PvP.

#### `Service.updateItem()` → `-28/8` `NOT_MAP`/`UPDATE_ITEM`
- Nguồn: `Service.java:1569`. Phiên: gI2 nếu có.
- Payload: chỉ subCmd = 8.
- Gọi từ: `Controller.java:348`, `:360` (server).
- Ý nghĩa gameplay: xin dữ liệu item template mới.

#### `Service.requestRegister(String username, String password, String userAo, String version)` → `-29/1` `NOT_LOGIN`/`REGISTER`
- Nguồn: `Service.java:1590`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | subCmd = 1 | |
| 1 | UTF | username | |
| 2 | UTF | password | |
| 3 | UTF | userAo | chỉ khi `userAo` khác null/rỗng |
| 4 | UTF | "a" | cùng điều kiện với #3 |

  Tham số `version` không được ghi.
- Gọi từ: `LoginScr.java:533` (UI).
- Ý nghĩa gameplay: đăng ký tài khoản, kèm nâng cấp tài khoản ảo nếu có.

#### `Service.clanMessage(int type, String text, int clanID)` → `-51` `CLAN_MESSAGE`
- Nguồn: `Service.java:1609`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | type | 0 chat bang, 1 xin đậu, 2 xin vào bang |
| 2 | UTF | text | chỉ khi type = 0 |
| 3 | int | clanID | chỉ khi type = 2 |

- Gọi từ: `Panel.java:1975` (0), `:3154` (1), `:5437` (2) (UI). `AutoPean.java:75` (1, mod tự xin đậu).
- Ý nghĩa gameplay: kênh tin nhắn bang.

#### `Service.requestPlayerInfo(int charId)` → `-30/63` `SUB_COMMAND`/`GET_PLAYER_MENU`
- Nguồn: `Service.java:1632`. Dựng inline.
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 0 | byte | sub = 63 | |
| 1 | int | charId | |

- Gọi từ: `GameScr.java:1802`, `:4353` (UI, đi cùng `getPlayerMenu`).
- Ý nghĩa gameplay: xin thông tin/menu chi tiết của người chơi đang focus.

#### `Service.combine(byte action, MyVector id)` → `-81` `COMBINNE`
- Nguồn: `Service.java:1647`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | 1 (hằng) | tham số `action` bị bỏ qua. C# ghi `action` |
| 2 | byte | n | `id.size()` |
| 3 | byte ×n | Item.indexUI | |

- Gọi từ: `Panel.java:5638` (UI).
- Ý nghĩa gameplay: đặt item vào lò ghép/nâng cấp.

#### `Service.sendThachDau(int id)` → `-118` `THACHDAU`
- Nguồn: `Service.java:1669`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | id | -1 hoặc `TopInfo.pId` |

- Gọi từ: `Panel.java:4338` (-1), `:5222` (UI).
- Ý nghĩa gameplay: thách đấu người trong bảng xếp hạng (võ đài).

#### `Service.clanMember(int id)` → `-50` `CLAN_MEMBER`
- Nguồn: `Service.java:1684`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | id | clan id |

- Gọi từ: `Panel.java:5443` (UI).
- Ý nghĩa gameplay: xem danh sách thành viên của bang.

#### `Service.changeOnKeyScr(byte[] skill)` → `-113` `CHANGE_ONSKILL`
- Nguồn: `Service.java:1699`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte ×K | skill[i] | K = `GameScr.onScreenSkill.length` (= 10, khớp phía đọc `Controller2.java:410`). **Không có count** |

- Gọi từ: `GameScr.java:3900`, `:5286` (UI).
- Ý nghĩa gameplay: lưu bố cục phím tắt skill lên server.

#### `Service.getResource(byte action, MyVector vResourceIndex)` → `-74` `GET_IMAGE_SOURCE`
- Nguồn: `Service.java:1718`. Phiên: gI2 nếu có, nếu không thì bật `reciveFromMainSession`. Tham số `vResourceIndex` không được ghi.
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | action | 1, 2, 3 |

- Gọi từ: `ServerListScreen.java:491` (1, UI). `Controller.java:3087` (2), `:3114` (3) (server, xử lý `GET_IMAGE_SOURCE`).
- Ý nghĩa gameplay: tải gói tài nguyên ảnh theo bước.

#### `Service.openUIZone()` → `29` `OPEN_UI_ZONE`
- Nguồn: `Service.java:1741`
- Payload: rỗng.
- Gọi từ:
  - `GameScr.java:3148`, `GameCanvas.java:381`, `Panel.java:977`, `:1048`: UI.
  - `TaiptMenu.java:172`: mod.
  - `TaiptMod.java:918`: mod, **poll mỗi 20 tick vô điều kiện**.
- Ý nghĩa gameplay: xin danh sách khu và số người mỗi khu.

#### `Service.textBoxId(short menuId, String str)` → `88` `OPEN_TEXT_BOX_ID`
- Nguồn: `Service.java:1755`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | short | menuId | |
| 2 | UTF | str | |

- Gọi từ: `GameCanvas.java:254` (action 88818). Code decompile đọc `((InputDlg)null).tfInput`, sẽ NPE; xem nghi vấn.
- Ý nghĩa gameplay: gửi chuỗi người dùng nhập cho hộp thoại server.

#### `Service.addPartyAccept(int charId)` → `76` `PARTY_ACCEPT`
- Nguồn: `Service.java:1770`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | charId | |

- Gọi từ: `GameCanvas.java:183` (action 8887), UI.
- Ý nghĩa gameplay: chấp nhận lời mời vào nhóm.

#### `Service.acceptPleaseParty(String str)` → `17` `ACCEPT_PLEASE_PARTY`
- Nguồn: `Service.java:1784`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | UTF | str | |

- Gọi từ: `GameCanvas.java:195` (action 8889), UI.
- Ý nghĩa gameplay: chấp nhận đơn xin vào nhóm.

#### `Service.updateData()` → `-87` `UPDATE_DATA`
- Nguồn: `Service.java:1798`. Phiên: gI2 nếu có. Không dùng helper `-28`, mà gửi main `-87`.
- Payload: rỗng.
- Gọi từ: `Controller.java:303`, `:310` (`messageNotMap`), `:3123` (`GET_IMAGE_SOURCE`). Nguồn: server.
- Ý nghĩa gameplay: xin gói dữ liệu game (template NPC/mob/…).

#### `Service.returnTownFromDead()` → `-15` `ME_BACK`
- Nguồn: `Service.java:1819`
- Payload: rỗng.
- Gọi từ: `GameScr.java:1899` (UI). `LockPlayer.java:37`, `GoBack.java:24` (mod).
- Ý nghĩa gameplay: chết thì về nhà.

### A.2 Gói gửi ngoài `Service`

#### `NetworkInit.run` → `-27` `GET_SESSION_ID`
- Nguồn: `NetworkInit.java:25`. Gọi `Session_ME.accessDoSendMessage(session, new Message(GET_SESSION_ID))`, **gửi trực tiếp, bỏ qua hàng đợi `Sender`**, ngay sau khi mở socket.
- Payload: rỗng.
- Gọi từ: thread kết nối (`NetworkInit`), cho cả phiên chính và phiên phụ. Nguồn: handshake.
- Ý nghĩa gameplay: xin khóa phiên. Phía nhận, `MessageCollector.java:82-83` chặn `-27` để `getKey`, không chuyển cho `Controller`.

#### `Controller.onConnectOK` (inline `setClientType`) → `-29/2` `NOT_LOGIN`/`CLIENT_INFO`
- Nguồn: `Controller.java:242-262`. Payload giống hệt `Service.setClientType()`. Khác biệt: gửi trên **`Session_ME.gI2()`** (phiên phụ, `:258`) rồi trả `session` về `gI()`.
- Gọi từ: `Controller.onConnectOK`, nhánh không phải phiên chính (`!isMain1`), khi không ở màn server mới. Nguồn: handshake.
- Ý nghĩa gameplay: khai báo client trên socket phụ (socket tải tài nguyên).

#### `Controller.messageSubCommand` case 0 (inline `updateCaption`) → `-41` `UPDATE_CAPTION`
- Nguồn: `Controller.java:1421`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | gender | `Char.myCharz().cgender` |

- Gọi từ: server. Gửi khi nhận `-30/0` (`ME_LOAD_ALL`, `Controller.java:1246`).
- Ý nghĩa gameplay: xin bảng danh hiệu sức mạnh theo hành tinh.

#### `Controller.readOpt` sub 5/3 (inline `sendOptHat`) → `24` `OPTION_HAT`
- Nguồn: `Controller.java:5966`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | b0 = 5 | sub ngoài. Nhánh `else` sau `b0 != 5` (`Controller.java:5941-5943`) nên b0 luôn bằng 5 |
| 2 | byte | b2 = 3 | sub trong |

- Gọi từ: server. Khi nhận `24` (`OPTION_HAT`, `Controller.java:4661` → `readOpt`), sub 5 (Chiến trường), sub trong 3. Gói gửi đi luôn là `[24][05][03]`, tức echo lại header.
- Ý nghĩa gameplay: xác nhận kết thúc trận chiến trường (client tắt HUD CT).

---

## Phần B — Server → Client: `Controller2.readMessage(Message)`

### Vị trí trong luồng nhận

1. `MessageCollector` đọc gói từ socket, giải XOR bằng key phiên, rồi dựng `new Message(cmd, data)` (`MessageCollector.java:47`, `:73`).
2. Gói `-27` được chặn để `getKey`. Mọi gói khác chuyển cho `session.messageHandler.onMessage` (`MessageCollector.java:82-85`).
3. `Controller.onMessage(Message)` (`Controller.java:1993`) gọi **`Controller2.readMessage(msg)` trước tiên** (`Controller.java:2000`), cho **mọi** cmd, rồi mới vào `switch` riêng của `Controller`.
4. Để không đọc stream hai lần, `Controller.onMessage` gom các cmd mà `Controller2` xử lý vào một chuỗi `case` rỗng rơi xuống `default: break` (`Controller.java:2012-2126`). Các cmd chỉ có ở `Controller2` (`-128`, `127`, `-127..-113`, `113..125` trừ 112) **không có `case` thật** trong `Controller.onMessage` (đã grep toàn file). `SPEACIAL_SKILL` (112) và `CHAGE_MOD_BODY` (-112) do `Controller` xử lý, không thuộc `Controller2`.
5. Mọi exception trong `readMessage` bị nuốt (`Controller2.java:1186`).

Kết luận: `Controller2` là handler duy nhất cho 40 cmd dưới đây. `ItemOption` = `short id` + `int param` (`Controller.readItemOption`).

#### `-128` (không có tên trong `Cmd`): hiệu ứng trên nhân vật
- Nguồn: `Controller2.java:134`
- Payload (thứ tự đọc):

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | action | |
| 2 | int | charId | |
| 3 | short | effId | action = 0 |
| 4 | byte | layer | action = 0 |
| 5 | byte | loop | action = 0 |
| 6 | short | loopCount/time | action = 0 |
| 7 | byte | isStand | action = 0 |
| 3' | short | effId | action = 1 |

- Client làm gì: action 0 → `addEffChar(new Effect(...))`; 1 → `removeEffChar(0, id)`; 2 → xóa hết hiệu ứng.

#### `-127` `LUCKY_ROUND`
- Nguồn: `Controller2.java:178` → `readLuckyRound` (`:48`)
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | type | |
| 2 | byte | n | type ∈ {0,1} |
| 3 | short ×n | id ảnh/item | |
| 4 | byte | ? | chỉ type = 0 |
| 5 | int | giá | chỉ type = 0 |
| 6 | short | id vé | chỉ type = 0 |

- Client làm gì: type 0 → `CrackBallScr.SetCrackBallScr` (mở màn đập bóng); type 1 → `DoneCrackBallScr` (kết quả). Phía gửi là `Service.SendCrackBall`.

#### `-126` `QUAYSO`
- Nguồn: `Controller2.java:181`
- Payload: `byte type`. Nếu type = 1: `byte` (bỏ qua) + `UTF s1` + `UTF s2`. Nếu type = 0: `UTF info`.
- Client làm gì: 1 → `GameScr.startLuckyNumberRoll(s1, s2)`; 0 → `setLuckyRoundInfo`.

#### `-125` `CLIENT_INPUT`
- Nguồn: `Controller2.java:196`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | UTF | title | |
| 2 | byte | n | |
| 3 | lặp ×n | `UTF name` + `byte inputType` | 0 → kiểu 1 (số), 1 → kiểu 0 (chữ), 2 → kiểu 2 (mật khẩu) |

- Client làm gì: mở `ClientInput` với n ô nhập. Người dùng trả lời bằng `Service.sendClientInput` (-125).

#### `-124` `HOLD`
- Nguồn: `Controller2.java:220`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | effAction | 1 = bật, khác = tắt, 2 = xóa hết eff |
| 2 | byte | targetType | 0 = nhân vật, 1 = mob |
| — | | | **targetType = 0:** |
| 3 | int | charId | chỉ khi effAction = 2 (removeAllEff) |
| 4 | ubyte | skillId | |
| 5 | int | playerId | |
| 6 | int | holderId | chỉ khi skillId = 32 && effAction = 1 |
| — | | | **targetType = 1:** |
| 3' | ubyte | skillId | |
| 4' | byte | mobId | |
| 5' | int | charId | chỉ khi skillId = 32 && effAction = 1 |

- Client làm gì: bật/tắt hiệu ứng khống chế theo skillId: 32 trói, 33 khiên, 39 huýt sáo, 40 choáng/mù, 41 ngủ, 42 hóa đá. Áp lên nhân vật hoặc mob.

#### `-123` `UPDATECHAR_MP`
- Nguồn: `Controller2.java:362`
- Payload: `int charId` + `byte perCentMp` (chỉ đọc nếu tìm thấy char).
- Client làm gì: cập nhật % KI của người chơi khác.

#### `-122` `DUAHAU`
- Nguồn: `Controller2.java:369`
- Payload: `short npcId` + `byte n` + `short ×n` + `byte status` + `int time`.
- Client làm gì: cập nhật trạng thái dưa hấu (trồng/thu hoạch) trên NPC. NPE nếu NPC không tồn tại; lỗi bị nuốt.

#### `-121` `CHECK_MAP`
- Nguồn: `Controller2.java:380`
- Payload: rỗng.
- Client làm gì: tính `Service.logMap` = now − `curCheckMap`, rồi **gửi lại ngay** `Service.sendCheckMap()` (-121).

#### `-120` `CHECK_CONTROLLER`
- Nguồn: `Controller2.java:384`
- Payload: rỗng.
- Client làm gì: tính `Service.logController`, rồi echo `Service.sendCheckController()` (-120).

#### `-119` `THELUC`
- Nguồn: `Controller2.java:388`
- Payload: `int rank`.
- Client làm gì: `Char.myCharz().rank = rank`.

#### `-117` `MABU`
- Nguồn: `Controller2.java:391`
- Payload: `byte percent`.
- Client làm gì: thanh tiến độ Mabu. 100 → `mabuEff`; 101 → `Npc.mabuEff`.

#### `-116` `AUTOPLAY`
- Nguồn: `Controller2.java:403`
- Payload: `byte` (1 = cho phép).
- Client làm gì: `GameScr.canAutoPlay`.

#### `-115` `POWER_INFO`
- Nguồn: `Controller2.java:406`
- Payload: `UTF` + `short` + `short` + `short`.
- Client làm gì: `Char.myCharz().setPowerInfo(...)` (thông tin sức mạnh/giới hạn).

#### `-113` `CHANGE_ONSKILL`
- Nguồn: `Controller2.java:409`
- Payload: `byte ×10` (cố định, không có count).
- Client làm gì: nạp bố cục phím tắt skill (`onKSkill`/`onOSkill`/`onCSkill`). Phía gửi là `Service.changeOnKeyScr`.

#### `-111` `GET_IMAGE_SOURCE2`
- Nguồn: `Controller2.java:420`
- Payload: `short n` + n × (`UTF id` + `byte version`).
- Client làm gì: thay `ImageSource.vSource`, đối chiếu RMS (`checkRMS`) và lưu lại.

#### `-110` `SERVER_DATA`
- Nguồn: `Controller2.java:433`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | action | |
| 2 | int | key | action = 1 (đọc) |
| 2' | int | key | action = 0 (ghi) |
| 3' | short | len | action = 0 |
| 4' | bytes[len] | data | action = 0 |

- Client làm gì:
  - action 1 → đọc `Rms.loadRMS(key)` và gửi `Service.sendServerData` (-110). Trả `id = -1` nếu không có.
  - action 0 → `Rms.saveRMS(key, data)`.
  - Kết quả: **server có thể ghi/đọc tùy ý vào RMS client theo tên record là số** (xem nghi vấn).

#### `-106` `ITEM_TIME`
- Nguồn: `Controller2.java:454`
- Payload: `short iconId` + `short seconds`.
- Client làm gì: thêm hoặc cập nhật bộ đếm thời gian item (`Char.vItemTime`).

#### `-105` `TRANSPORT`
- Nguồn: `Controller2.java:465`
- Payload: `short maxTime` + `byte type`.
- Client làm gì: chuyển sang `TransportScr` (màn chờ di chuyển). Người dùng có thể gửi `transportNow` (-105).

#### `-103` `CHANGE_FLAG`
- Nguồn: `Controller2.java:472`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | action | |
| — | | | **action = 0:** danh sách cờ |
| 2 | byte | n | |
| 3 | lặp ×n | `short templateId`; nếu ≠ -1: `byte nOpt`; nếu ≠ -1: nOpt × ItemOption | |
| — | | | **action = 1:** đổi cờ |
| 2' | int | charId | |
| 3' | byte | cflag | |
| — | | | **action = 2:** ảnh cờ |
| 2'' | byte | cflag | |
| 3'' | short | imageId | |

- Client làm gì: 0 → mở panel chọn cờ; 1 → đặt `cFlag` cho người chơi và cập nhật ảnh; 2 → thêm `PKFlag` vào `GameScr.vFlag` và gán ảnh cho mọi người có cờ đó. Phía gửi là `Service.getFlag`.

#### `-102` `LOGINFAIL`
- Nguồn: `Controller2.java:547`
- Payload: `byte`.
- Client làm gì: nếu = 1 → tắt `isLogin2` và **tự đăng nhập lại** bằng acc/pass lưu trong RMS (`Service.login(..., type 0)`).

#### `-101` `LOGIN2`
- Nguồn: `Controller2.java:555`
- Payload: `UTF userAo`.
- Client làm gì: lưu `rmsUserAo + ipSelect`, rồi `GameCanvas.connect()`, `setClientType()`, `login(userAo, "", "2.5.0", 1)`. Đây là trả lời cho `Service.login2`.

#### `-100` `KIGUI`
- Nguồn: `Controller2.java:567`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | tab | < 0 → dừng |
| 2 | byte | maxPage | |
| 3 | byte | currPage | |
| 4 | ubyte | n | |
| 5 | lặp ×n | item | `short templateId`; nếu ≠ -1 thì: `short itemId`, `int buyCoin`, `int buyGold`, `byte buyType`, `int quantity`, `byte isMe`, `byte nOpt` (≠ -1 → nOpt × ItemOption), `byte hasPart` (= 1 → 4 × `short` part), và `UTF nameNguoiKyGui` **chỉ khi `TaiptMidlet.VERSION >= 237`** (bản này là 248, nên luôn đọc) |

- Client làm gì: nạp một trang shop ký gửi vào `Char.myCharz().arrItemShop[tab]`, mở tab ký gửi. Case này rơi xuống `default: return`.

#### `-89` `OPEN3HOUR`
- Nguồn: `Controller2.java:635`
- Payload: `byte` (1 = hiện).
- Client làm gì: `GameCanvas.isShowImg18` (cảnh báo chơi quá 3 giờ / 18+).

#### `31` `STATUS_PET`
- Nguồn: `Controller2.java:638`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | int | charId | |
| 2 | byte | has | ≠ 1 → gỡ pet đi theo, dừng |
| 3 | short | smallId | |
| 4 | byte | nFrame | try/catch, có thể thiếu |
| 5 | byte | n | khi nFrame > 0 |
| 6 | byte ×n | frame | |
| 7 | short | w | |
| 8 | short | h | |

- Client làm gì: tạo hoặc gỡ `PetFollow` (pet trang trí đi theo) cho mình hoặc người khác.

#### `42` `USER_INFO`
- Nguồn: `Controller2.java:691`
- Payload: `byte type`.
- Client làm gì: mở `RegisterScreen(type)` để khai thông tin. Người dùng trả lời bằng `Service.charInfo` (42).

#### `48` `AUTO_SERVER`
- Nguồn: `Controller2.java:702`
- Payload: `byte serverIndex`.
- Client làm gì: đổi server đang chọn, reset về màn login, đóng socket chính, đặt `waitToLogin` (chuyển server tự động).

#### `51` `BOSS_SKILL`
- Nguồn: `Controller2.java:709`
- Payload: `int mabuId` + `byte skill` + `short x` + `short y` + `byte n` + n × (`int charId` + `long dmg`).
- Client làm gì: `Mabu.setSkill(...)`. Ép kiểu `(Mabu)`; nếu không phải Mabu → ClassCastException bị nuốt.

#### `52` `MABU_HOLD`
- Nguồn: `Controller2.java:733`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | action | |
| 2 | int | charId | action = 1 |
| 3 | short | cx | action = 1, chỉ khi char tồn tại hoặc là mình |
| 4 | short | cy | action = 1, cùng điều kiện |
| 2' | int | charId | action = 0 |
| 2'' | int | mabuId | action = 2 |
| 3'' | int | victimId | action = 2 |
| 2''' | byte | hpBar | action = 3 |

- Client làm gì: 1 bị Mabu giữ (đặt vị trí); 0 thả; 2 Mabu "ăn" nạn nhân; 3 thanh máu Mabu.

#### `93` `CHAT_VIP`
- Nguồn: `Controller2.java:774`
- Payload: `UTF`.
- Client làm gì: `GameScr.chatVip` (chữ chạy thông báo VIP).

#### `100` `REFRESH_ITEM`
- Nguồn: `Controller2.java:778`
- Payload:

| # | kiểu | field | ghi chú |
|---|---|---|---|
| 1 | byte | where | 0 body, 1 bag |
| 2 | byte | index | |
| 3 | short | templateId | -1 → dừng |
| 4 | int | quantity | |
| 5 | UTF | (bỏ qua) | |
| 6 | UTF | (bỏ qua) | |
| 7 | byte | nOpt | ≠ 0 → nOpt × ItemOption |

- Client làm gì: cập nhật tại chỗ một item trong body/bag.

#### `101` `BIG_BOSS`
- Nguồn: `Controller2.java:812`
- Payload:
  - `byte action`.
  - action ∈ {0,1,2,4}: `byte n` + n × (`int charId` + `long dmg`).
  - action ∈ {3,8}: `short x` + `short y`.
  - action = 6: `short x` + `short y`.
  - action 5, 7, 9: không có field.
- Client làm gì: điều khiển boss lớn (`Mob.getBigBoss()`): tấn công, bay lên, hóa dạng 2, đáp xuống, ẩn (9).

#### `102` `BIG_BOSS_2`
- Nguồn: `Controller2.java:874`
- Payload:
  - `byte action`.
  - action ∈ {0,1,2} (BigBoss2): `byte n` + n × (`int` + `long`). Action 6 ẩn boss.
  - action ∈ {3,4} (Bạch tuộc): `byte n` + n × (`int` + `long`).
  - action 5: `short x`. Action 7 ẩn.
  - action 10..29: `readActionBoss`, gồm `byte bossId` và:
    - 10: `short x` + `short y`.
    - 11..20: `byte n` + n × (`int` + `long`) + `byte`.
    - 21: `short` + `short`.
    - 23: xuống địa ngục.
- Client làm gì: điều khiển BigBoss2, BachTuoc và `NewBoss`.

#### `113` `SERVER_EFFECT`
- Nguồn: `Controller2.java:948`
- Payload: `byte loop` + `byte layer` + `short id` + `short x` + `short y` + `short loopCount`. Đọc trong try/catch, field thiếu thì dùng mặc định.
- Client làm gì: `EffecMn.addEff(new Effect(...))`, hiệu ứng tại tọa độ.

#### `114` `INAPP`
- Nguồn: `Controller2.java:968`
- Payload: `UTF` (bỏ qua) + `byte cur` + `byte max`.
- Client làm gì: `mSystem.curINAPP`/`maxINAPP`.

#### `121` `SHOW_ADS`
- Nguồn: `Controller2.java:977`
- Payload: `UTF publicID` + `UTF` (bỏ qua).
- Client làm gì: lưu `mSystem.publicID`.

#### `122` `LOGIN_DE`
- Nguồn: `Controller2.java:982`
- Payload: `short seconds`.
- Client làm gì: đặt thời gian chờ đăng nhập lại (`LoginScr.timeLogin`), đóng dialog.

#### `123` `SET_POS`
- Nguồn: `Controller2.java:989`
- Payload: `int charId` + `short x` + `short y` + `byte type`.
- Client làm gì: hiệu ứng (60 hoặc 173) và `setPos` cho nhân vật. Dùng khi server dịch chuyển cưỡng bức.

#### `124` `NPC_CHAT`
- Nguồn: `Controller2.java:1010`
- Payload: `short npcId` + `UTF text`.
- Client làm gì: hiện bong bóng chat trên NPC.

#### `125` `FUSION`
- Nguồn: `Controller2.java:1020`
- Payload: `byte type` + `int charId`.
- Client làm gì: `setFusion(type)`. Nếu là mình và type ∈ {4,5} thì client **echo `Service.funsion(type)`** (125), trừ khi mod `HideObjects.hideFusion` bật.

#### `127` (không có tên trong `Cmd`): Radar / thẻ sưu tầm
- Nguồn: `Controller2.java:1033`
- Payload:
  - `byte action`.
  - **action = 0:** `short n`, rồi n × (`short id`, `short iconId`, `byte rank`, `byte amount`, `byte maxAmount`, `byte type`). Tiếp theo:
    - type = 0: `short mobTemplateId`.
    - type khác: 4 × `short` (head/body/leg/bag).
    - Sau đó: `UTF name`, `UTF info`, `byte level`, `byte use`, `byte nOpt`, và nOpt × (ItemOption + `byte activeCard`).
  - **action = 1:** `short id` + `byte use`.
  - **action = 2:** `short id` + `byte level`.
  - **action = 3:** `short id` + `byte amount` + `byte max`.
  - **action = 4:** `int charId` + `short auraId` + `byte setEff` (byte cuối chỉ đọc khi tìm thấy char).
- Client làm gì: dựng/cập nhật `RadarScr` (danh sách thẻ, level, đang dùng), và hào quang/hiệu ứng set đồ. Phía gửi là `Service.SendRada` (127).

---

## Bảng tổng hợp client → server

Cột "sub" là byte đầu payload khi nó đóng vai sub-command. Trong cột "mô tả", nhãn **[mod]** nghĩa là có caller từ code mod, **[srv]** nghĩa là gửi để đáp lại gói server.

### Đăng nhập / handshake / tải dữ liệu

| cmd | sub | method | mô tả |
|---|---|---|---|
| -27 | — | `NetworkInit.run` | xin key phiên, gửi trực tiếp [srv] |
| -29 | 0 | `login` | user, pass, version, type (0 pass / 1 phiên), lang |
| -29 | 1 | `requestRegister` | đăng ký (+ userAo, "a") |
| -29 | 2 | `setClientType`, `Controller.onConnectOK` | thông tin thiết bị. Bản Controller gửi trên gI2 [srv] |
| -101 | — | `login2` | xin tài khoản ảo (UTF "", byte 1) |
| -38 | — | `finishUpdate()` | xong cập nhật (rỗng) |
| -38 | — | `finishUpdate(int)` | chọn nhân vật |
| -28 | 2 | `createChar` | tạo nhân vật |
| -28 | 6 | `updateMap` | xin data map (gI2) [srv] |
| -28 | 7 | `updateSkill` | xin data skill (gI2) [srv] |
| -28 | 8 | `updateItem` | xin data item (gI2) [srv] |
| -87 | — | `updateData` | xin data game (gI2) [srv] |
| -28 | 13 | `clientOk` | client sẵn sàng [srv] |
| -74 | — | `getResource` | tải tài nguyên, action 1/2/3 [srv] |
| -111 | — | `imageSource` | danh sách id ảnh (gI2) |
| -67 | — | `requestIcon` | icon nhỏ (gI2) |
| -32 | — | `getBgTemplate` | ảnh nền (gI2) [srv] |
| -66 | — | `getEffData` | data hiệu ứng |
| 11 | — | `requestModTemplate` | data mob template |
| -63 | — | `requestBagImage` | ảnh ba lô |
| -62 | — | `clanImage` | ảnh icon bang |
| 66 | — | `getImgByName` | ảnh theo tên |
| -41 | — | inline `Controller:1421` | xin danh hiệu theo giới tính [srv] |
| -110 | — | `sendServerData` | trả blob RMS cho server [srv] |
| -120 | — | `sendCheckController` | ping/echo [srv] |
| -121 | — | `sendCheckMap` | ping/echo [srv] |
| -78 | — | `checkMMove` | thời gian 100 gói di chuyển (chống speed) |

### Di chuyển / map / zone

| cmd | sub | method | mô tả |
|---|---|---|---|
| -7 | — | `charMove` | byte onAir, short x, [short y nếu đổi] [mod: teleport, auto move] |
| -23 | — | `requestChangeMap` | qua waypoint [mod XMap] |
| -33 | — | `getMapOffline` | waypoint offline [mod XMap] |
| -39 | — | `finishLoadMap` | xong tải map [mod XMap] |
| -28 | 10 | `requestMaptemplate` | xin template map [srv] |
| 21 | — | `requestChangeZone` | đổi khu [mod: AutoJoinZone, BossZoneScanner, AvoidBoss, GoBack, AutoThread] |
| 29 | — | `openUIZone` | danh sách khu [mod: poll 20 tick] |
| -91 | — | `requestMapSelect` | chọn map capsule [mod XMap] |
| -105 | — | `transportNow` | đi ngay |
| 18 | — | `gotoPlayer` | dịch chuyển tới người chơi [mod LockPlayer] |
| -16 | — | `wakeUpFromDead` | hồi sinh tại chỗ [mod auto revive] |
| -15 | — | `returnTownFromDead` | về nhà khi chết [mod GoBack, LockPlayer] |

### Tấn công / skill

| cmd | sub | method | mô tả |
|---|---|---|---|
| 54 | — | `sendPlayerAttack` (chỉ mob) | n × (byte mobId \| -1 + int), byte dir [mod] |
| -60 | — | `sendPlayerAttack` (chỉ char) | m × int charId, byte dir [mod] |
| -4 | — | `sendPlayerAttack` (cả hai, type 1) | byte n, n × byte, m × int, byte dir. Không đạt được trong client |
| 67 | — | `sendPlayerAttack` (cả hai, type 2) | giống -4 |
| 34 | — | `selectSkill` | short skill template [mod AutoHealNamek] |
| -45 | 0..10 | `skill_not_focus` | skill không mục tiêu (0,1,2,3,4,6,7,8,9,10) |
| -45 | 20 | `new_skill_not_focus` | skill có điểm đích: id, cx, cy, dir, x, y |
| -113 | — | `changeOnKeyScr` | 10 byte phím tắt skill |
| 112 | — | `speacialSkill` | luôn byte 0 (nội tại) |
| -30 | 16 | `upPotential` | cộng tiềm năng: byte type, short num [mod AutoUpPotential] |
| -59 | — | `player_vs_player` | action 0/1/2, type 3/4, int id |
| -118 | — | `sendThachDau` | thách đấu top |
| -103 | — | `getFlag` | cờ PK: 0 list, 1 đổi (flag), 2 ảnh [mod AutoFlag, PetHelper] |
| 125 | — | `funsion` | echo hợp thể 4/5 [srv] |
| -85 | — | `mobCapcha` | ký tự captcha (char) |

### Item / túi / rương / shop

| cmd | sub | method | mô tả |
|---|---|---|---|
| -43 | — | `useItem` | type, where, index, [short template nếu index = -1] [mod: buff, porata, capsule, drop] |
| -40 | — | `getItem` | chuyển item: 0 BOX_BAG, 1 BAG_BOX, 3 BODY_BOX, 4 BAG_BODY, 5 BODY_BAG, 6 BAG_PET, 7 PET_BAG [mod LockPlayer] |
| -20 | — | `pickItem` | short itemMapId [mod AutoPick, TaiptMod -1] |
| 6 | — | `buyItem` | byte type 0..3, short id [mod AutoTDLT] |
| 7 | — | `saleItem` | action 0 hỏi / 1 bán, type, short id [mod AutoSellItems] |
| -81 | — | `combine` | byte 1, byte n, n × indexUI |
| 13 | — | `crystalCollectLock` | k × indexUI (không có count) |
| -104 | — | `setLockInventory` | int pass |
| -100 | — | `kigui` | ký gửi: 0 đăng, 1 hủy, 2 nhận tiền, 3 mua, 4 trang, 5 up top |
| -34 | — | `magicTree`, `requestMagicTree` | cây đậu: byte 1/2 |
| -114 | — | `requestPean` | xin đậu bang |
| -127 | — | `SendCrackBall` | đập bóng: type, [số lượng] |
| 127 | — | `SendRada` | radar thẻ: 0 mở, 1 + short id |
| -76 | — | `getArchivemnt` | nhận thưởng thành tích |

### NPC / menu / hộp thoại server

| cmd | sub | method | mô tả |
|---|---|---|---|
| 33 | — | `openMenu` | mở menu NPC (short npcId) [mod XmapStep, AutoTDLT, AutoPean] |
| 32 | — | `confirmMenu` | chọn dòng menu confirm [mod XmapStep, AutoTDLT, AutoPean] |
| 22 | — | `menu` | chọn menu cũ: byte npc, menu, option [mod AutoPean] |
| 27 | — | `menuId` | chọn menu theo id (short) |
| 88 | — | `textBoxId` | short menuId + UTF |
| -125 | — | `sendClientInput` | byte n + n × UTF |
| 24 | 5 | inline `Controller:5966` | echo `[5][3]` kết thúc chiến trường [srv] |

### Giao dịch

| cmd | sub | method | mô tả |
|---|---|---|---|
| -86 | — | `giaodich` | 0 mời, 1 nhận, 2 đặt item/vàng, 3 hủy, 4 rút, 5 khóa, 7 đồng ý |
| 37 | — | `acceptInviteTrade` | chấp nhận mời giao dịch |
| 50 | — | `cancelInviteTrade` | từ chối mời giao dịch |

### Clan (bang)

| cmd | sub | method | mô tả |
|---|---|---|---|
| -57 | — | `clanInvite` | 0 mời (playerId), 1/2 trả lời (clanId, code) |
| -49 | — | `joinClan` | duyệt đơn: int id, byte 1/0 |
| -46 | — | `getClan` | 1 mở, 2 tạo (icon, tên), 3, 4 đổi icon/khẩu hiệu |
| -47 | — | `searchClan` | tìm bang |
| -50 | — | `clanMember` | xem thành viên |
| -51 | — | `clanMessage` | 0 chat, 1 xin đậu, 2 xin vào bang [mod AutoPean] |
| -54 | — | `clanDonate` | cho đậu [mod AutoPean] |
| -56 | — | `clanRemote` | phong chức/đuổi |
| -55 | — | `leaveClan` | rời bang |

### Đệ tử

| cmd | sub | method | mô tả |
|---|---|---|---|
| -107 | — | `petInfo` | thông tin đệ [mod: poll 20 tick] |
| -108 | — | `petStatus` | 0 theo, 1 bảo vệ, 2 tấn công, 3 về nhà, 4 hợp thể, 5 hợp thể vĩnh viễn [mod TaiptMod, AutoKaioken] |

### Chat / xã hội / nhóm

| cmd | sub | method | mô tả |
|---|---|---|---|
| 44 | — | `chat` | chat map (mod có thể nuốt lệnh) [mod AutoChat] |
| -71 | — | `chatGlobal` | chat thế giới |
| -72 | — | `chatPlayer` | chat riêng |
| -80 | — | `friend` | 0 list, 1 thêm, 2 xóa |
| 53 | — | `addFriend` | kết bạn theo tên |
| -99 | — | `enemy` | 0 list, 1/2 thao tác |
| 76 | — | `addPartyAccept` | nhận mời nhóm |
| 77 | — | `addPartyCancel` | từ chối mời nhóm |
| 17 | — | `acceptPleaseParty` | nhận đơn xin vào nhóm |
| -79 | — | `getPlayerMenu` | menu người chơi |
| -30 | 63 | `requestPlayerInfo` | thông tin người chơi |
| -30 | 64 | `playerMenuAction` | chọn lệnh menu người chơi |
| -96 | — | `sendTop` | chọn trong bảng xếp hạng |

### Tài khoản / khác

| cmd | sub | method | mô tả |
|---|---|---|---|
| -28 | 16 | `sendCardInfo` | nạp thẻ (serial, pin) |
| -28 | 18 | `changeName` | đổi tên |
| -28 | 37 | `activeAccProtect` | bật khóa tài khoản |
| -28 | 39 | `openLockAccProtect` | mở khóa tài khoản |
| -28 | 41 | `clearAccProtect` | gỡ khóa tài khoản |
| 42 | — | `charInfo` | 9 × UTF thông tin chủ tài khoản |
| 69 | — | `sendDelAcc` | xóa tài khoản |

**Đếm:** 104 method gửi trong `Service` (kể cả 2 overload `finishUpdate`) + 2 helper `static` không gửi + 4 điểm gửi ngoài `Service` = **108 mục gửi** ở Phần A; **40 cmd** ở Phần B.

---

## Nghi vấn và điểm cần kiểm chứng

1. **Không có `messageSubCommand` trong Java.** Task và bản C# (`Service.cs:715`) có helper này; bản Java dựng `-30` inline (`Service.java:819`, `:1374`, `:1636`). Bản C# còn có các sender `-30/17` (upSkill), `-30/19` (boxSort), `-30/21` (boxCoinOut), `-30/22` (requestItem), `-30/60` (saveRms), `-30/61` (loadRms); bản Java **không có**. Có thể chúng bị obfuscator gỡ vì không dùng. Hệ quả: client này không bao giờ gửi các sub đó.
2. **Các method C# vắng mặt trong Java:** addCuuSat, addParty, outParty, pleaseInputParty, tradeInvite, tradeAccept, tradeItemLock, throwItem, requestItemInfo, requestItemPlayer, requestNpcTemplate, requestSkill, selectZone, upgradeItem, inputNumSplit, getQuayso, sendCT_ready, selectCharToPlay, chatPrivate, … `updateCaption` và `sendOptHat` vẫn còn nhưng bị inline vào `Controller` (A.2).
3. **Lệch payload so với C#:**
   - `login` ghi thêm `byte mResources.language` (`Service.java:47`). Server không đọc byte này có thể vẫn chạy; server đọc chặt thì lệch.
   - `buyItem` bỏ `quantity` (C# ghi `short` khi > 1).
   - `combine` luôn ghi `1` thay cho `action`.
   - `speacialSkill` luôn ghi `0`; `requestMagicTree` luôn ghi `2`; `sendServerData` luôn ghi `1`. Tham số của các method này bị bỏ qua.
   - `charMove` thiếu nhánh kiểm `canFly`/MP mà C# có (`Service.cs:923+`).
4. **Code decompile hỏng, sẽ NPE nếu chạy tới:**
   - `setClientType`, nhánh `res\info` (`Service.java:618-623`), và bản inline ở `Controller.java:251-256`: `((Object[])null).length`. Chỉ chạy khi resource `res\info` tồn tại.
   - `GameCanvas.java:254` (`textBoxId`): `((InputDlg)null).tfInput`.
   - Cần đối chiếu bytecode gốc.
5. **`sendPlayerAttack` với `type = -1` và cả hai vector khác rỗng** → `message == null` → NPE bị nuốt, không gửi gì (`Service.java:1031-1036`, `:1075`). Các caller mod hiện luôn để một vector rỗng nên chưa dính. Nhánh `-4`/`67` vẫn không đạt được từ client.
6. **Cmd không có tên/trùng tên:**
   - `11` (`requestModTemplate`) không có tên main.
   - `127` (`SendRada`, và handler B) không có tên.
   - `-128` (B) không có tên.
   - `50` = `TRADE_INVITE_CANCEL` = `GAME_INFO`.
   - `66` = `ME_DIE_EXP_DOWN` (tên deobf) nhưng ngữ nghĩa là `GET_IMG_BY_NAME`.
   - Giá trị 16 mang ba nghĩa tùy main (xem Quy ước).
7. **`requestChangeZone(-1)`** từ `Controller.java:3319`: byte -1 có thể nghĩa là "khu ngẫu nhiên/khu trống". Chưa có bằng chứng phía server.
8. **`SERVER_DATA` (-110):** server đọc/ghi tùy ý record RMS có tên là số nguyên (`Controller2.java:433-452`). Đây là kênh lưu trữ phía client do server điều khiển. Cần lưu ý về quyền riêng tư/an ninh.
9. **`LOGINFAIL` sub 1** tự đăng nhập lại bằng mật khẩu lưu trong RMS (`Controller2.java:549-551`), không hỏi người dùng.
10. **Mod tạo lưu lượng nền:**
    - `TaiptMod.update` gửi `openUIZone` mỗi 20 tick vô điều kiện, `petInfo` mỗi 20 tick, và `pickItem(-1)` mỗi 10 tick ở map nhà (`TaiptMod.java:918-926`).
    - `teleportTo` gửi 3 gói `-7` liên tiếp (`TaiptMod.java:977-983`). Server có thể dùng `-78 CHECK_MOVE` để phát hiện.
11. **Mod thay đổi hành vi protocol gốc:**
    - `TaiptMod.handleChatCommand` nuốt gói chat (`Service.java:633`).
    - `HideObjects.hideFusion` chặn echo `FUSION` (`Char.java:2097`).
    - `TaiptMod.filterItemEnabled` tự trả lời yêu cầu xác nhận item (`Panel.java:4742-4743`).
12. **`crystalCollectLock` (13), `-60` và `54` không có count**, nên phải parse theo độ dài gói. `54` có phần tử dài biến đổi (xem `oldmain/PACKETS.md`).
13. **Ý nghĩa một số giá trị là suy luận từ caller/caption**, chưa có bằng chứng server:
    - `giaodich` action 3/4/5/7.
    - `getClan` action 1/3.
    - `player_vs_player` action 2 / type 3/4.
    - `enemy` 1/2.
    - `useItem` where = 2.
    - `CHANGE_FLAG` action 2.
14. **Phân loại mod/gốc dựa trên việc file có trong cây C#.** `SelectCharScr`, `AutoCrackBallTask`, `LockPlayer`, `GoBack`, `AutoThread` không có bản C#. `SelectCharScr` trông như màn gốc J2ME nên phân loại chưa chắc.
15. **`Res.java:574`/`:578`** gọi `sendCheckController`/`sendCheckMap` (lối vào debug); chưa truy ngữ cảnh.
