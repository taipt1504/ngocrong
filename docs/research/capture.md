# Bắt gói thật: một phiên trên Vũ trụ 4

Bằng chứng mức "captured live". Ngày 2026-10-21, client build từ `src/` (commit `04dd61c`) cộng một harness ghi log. Harness chỉ nằm trong scratch, không commit. Máy chủ Vũ trụ 4 (`27.0.12.164:14445`), tài khoản test của dự án. Tài khoản, mật khẩu, token và tên nhân vật không xuất hiện trong tài liệu này.

## Cách bắt

- Hook ở mức `Message`, không ở socket, nên log là payload đã giải XOR:
  - nhận: `MessageCollector.run`, ngay trước `onMessage`/`getKey`;
  - gửi: `Session_ME.doSendMessage`, ngay sau `msg.getData()`, trước vòng XOR (vòng này sửa mảng tại chỗ).
- Mỗi dòng log: thời điểm (ms từ lúc khởi động), hướng, session (1/2), cmd, sub-command (với `-28/-29/-30`), độ dài, hex.
- Payload `-29/0` (LOGIN, mang mật khẩu rõ), `-29/1` (REGISTER) và `-101` (LOGIN2, token tài khoản ảo) bị thay bằng `REDACTED` ngay lúc ghi.
- Harness đọc lệnh từ một file: chụp màn hình bằng cách vẽ lại canvas vào ảnh offscreen, nhấn phím, chạm, đăng nhập (ghi acc/pass vào RMS rồi dùng cơ chế `ServerListScreen.waitToLogin` có sẵn).
- Hành động đã làm, theo thứ tự:
  1. vào màn hình chọn server;
  2. đăng nhập;
  3. đứng yên khoảng 40 giây;
  4. mở panel và các tab Nhiệm vụ, Hành trang, Kỹ năng, Chức năng, Đệ tử;
  5. chạm đất để đi bộ;
  6. chạm biển tên waypoint để sang map bên cạnh (map 94 sang 93);
  7. mở lại panel;
  8. đứng yên khoảng 30 giây;
  9. tắt client.
- Không giao dịch, không mua bán, không dùng ngọc hay vàng, không bật tính năng auto nào, không gửi gói tự dựng. Tổng thời gian trong game là 226 giây.
- Gói `-29/0` xuất hiện 2 lần là do harness: lệnh đăng nhập tự động và cú chạm nút "Chơi TK" cùng kích hoạt. Server vẫn chấp nhận.

## Trình tự đăng nhập quan sát được

| t (s) | hướng | cmd | ý nghĩa |
|---|---|---|---|
| 0 | C>S | `-27` rỗng, chưa mã hoá | xin khoá phiên |
| 0 | S>C | `-27` | khoá XOR, `IP2/PORT2`, `isConnect2 = 0` |
| 0 | C>S | `-29/2` | CLIENT_INFO: `clientType=1`, `zoom=1`, `false`, `w=989`, `h=524`, `qwerty=0`, `touch=1`, `"MicroEmulator\|2.5.0"` |
| 0 | S>C | `-29/2` (821 B) | chuỗi danh sách server (`name:ip:port:lang[:type[:new]]`, xem `protocol.md`) |
| 0 | C>S / S>C | `-111`, `-74` | đồng bộ phiên bản và nguồn ảnh |
| 0,06 | C>S | `-29/0` | LOGIN (`user`, `pass`, `"2.5.0"`, `type`, `language`), đã che |
| 0,06 | S>C | `-77` (17 744 B), `-93` | khối dữ liệu lớn đầu phiên |
| 1,06 | S>C | `-28/4` | phiên bản dữ liệu (`vsData/vsMap/vsSkill/vsItem`); client so với RMS |
| 1,07 | S>C | `-31`, `-82`, `-89` | nền item, ảnh, cờ cập nhật |
| 1,08 | C>S | `-28/6`, `-28/7`, `-28/8` | xin bảng map, skill, item vì RMS trống |
| 4,0 | S>C | `-28/6` (9 071 B), `-28/7` (16 678 B), `-28/8` (9 800 + 368 + 9 B), `12` (145 016 B) | bảng dữ liệu, được lưu vào RMS `NRmap`, `NRskill`, `NRitem0/1/100/101` |
| 4,1 | C>S | `-28/13`, `-38` | xong cập nhật |
| 4,2 | S>C | `-42`, `40`, `-30/0` (2 683 B), `-53`, `-64`, `92`, `-69/-68/-97/-107`, `65`, `-119`, `-113`, `50` | trạng thái nhân vật: chỉ số, nhiệm vụ, toàn bộ thông tin + túi, clan, cờ PK, thông báo, đệ tử, skill bar |
| 4,2 | S>C | `-24` (771 B) | thông tin map hiện tại: map, zone, waypoint, mob, NPC, item rơi |
| 4,3 | C>S | `-28/10`, `11`, `-32`×3, `-66` | xin map template, NPC/mob template, ảnh nền, effect |
| 4,4 | C>S | `-39` | FINISH_LOADMAP; từ đây server đẩy người chơi khác (`-5`), di chuyển (`-7`) … |

Đổi map qua waypoint:
1. Client gửi vài `-7` để tới mép map, rồi `-23` (MAP_CHANGE, rỗng).
2. Server trả `-22` (xoá map), `-68`, `-30/4`, `-24` (thông tin map mới).
3. Client lại xin `-28/10`, `11`, `-32`, `-66`, rồi gửi `-39`.
4. Server đẩy `-5` (thêm người chơi) và `-30/8` cho từng người trong map.

Toàn bộ chuỗi mất khoảng 0,45 giây.

## Thống kê 226 giây trong game

Tổng cộng 5 281 message.
- C>S có 26 loại cmd/sub, S>C có 77 loại. Đầy đủ ở bảng cuối file.
- **C>S, theo số lần:**
  - `-67` REQUEST_ICON: 337 lần, bùng thành đợt cách nhau khoảng 42 ms, là lúc tải icon.
  - `29` OPEN_UI_ZONE: 253 lần, chu kỳ trung vị 867 ms.
  - `-107` PET_INFO: 253 lần, chu kỳ 868 ms.
  - Phần còn lại dưới 15 lần mỗi loại.
- **S>C:**
  - `-7` PLAYER_MOVE: 1 664 lần (người khác di chuyển).
  - `-30/14` HP người chơi: 433 lần.
  - `-67` icon: 337 lần, khoảng 186 KB.
  - `-107` và `29`: 253 lần mỗi loại, tổng khoảng 66 KB, chỉ để trả lời polling ở trên.
  - `113` SERVER_EFFECT: 180 lần.
  - `-9` MOB_HP: 170 lần.
  - `54` PLAYER_ATTACK_NPC: 139 lần.
  - `-12`/`-13` mob chết/hồi sinh: khoảng 125 lần mỗi loại.
  - `-74` ảnh: 123 lần, khoảng 583 KB.
- Cả map đều phát realtime: mỗi cú đánh của người khác lên mob (`54`), HP mob (`-9`), mob chết và hồi sinh (`-12`, `-13`), HP người chơi (`-30/14`). Client biết đủ để vẽ bản đồ mob và HP chính xác mà không cần hỏi thêm.

## Phát hiện từ bản ghi

1. **Polling nền của mod là chữ ký rõ nhất của phiên.**
   - Nguồn: `TaiptMod.update` (`TaiptMod.java:917–927`).
   - Cứ 20 tick (khoảng 0,87 s) client gửi `OPEN_UI_ZONE` vô điều kiện, và gửi `PET_INFO` nếu có đệ tử.
   - Kết quả: 506 trên tổng 909 message C>S sau đăng nhập (56 %), khi người chơi gần như không làm gì. Client gốc chỉ gửi hai lệnh này khi mở bảng khu vực hoặc tab đệ tử.
   - Ở map nhà, `pickItem(-1)` còn chạy mỗi 10 tick. Phiên này không ở map nhà nên chưa thấy.
2. **CLIENT_INFO khai `MicroEmulator|2.5.0` và màn hình 989×524.**
   - Chuỗi lấy từ `System.getProperty("microedition.platform")` (`Service.java:616`).
   - Server có thể nhận ra client chạy trên emulator chỉ từ gói này.
3. **Dữ liệu tĩnh được cache nguyên văn trong RMS.**
   - Đã giải mã `NRmap`, `NRskill`, `NRitem0`, `NRitem1` thành các bảng trong `data/`, không còn byte thừa.
   - Script: `tools/research/dump_rms.py` (bảng thống kê: `tools/research/capstats.py`; harness: `tools/research/capture/`).
4. **Không có heartbeat riêng.** Server không cần gói nào từ client để giữ kết nối trong 226 giây ngoài polling của mod. Còn cần một phiên client gốc để xác nhận chiều ngược lại: tắt polling thì kết nối có bị đóng không.
5. **Client nhận cả danh sách server lẫn cờ nạp tiền từ server** (`-29/2`). Danh sách thật có 22 máy chủ, nhiều hơn danh sách viết cứng trong `ServerListScreen.javaVN` (thêm Vũ trụ 12–15, Super 1–3, VIP 2).

## Đối chiếu đặc tả với bytes thật

Độ dài suy ra từ bảng field trong `protocol.md`, so với độ dài quan sát được (phân bố trong toàn phiên):

| cmd | field theo đặc tả | độ dài dự kiến | quan sát | kết quả |
|---|---|---|---|---|
| S>C `-42` ME_LOAD_POINT | 3 int, 4 long, 4 byte, 2 long, byte, long, short, int `cDefGoc`, byte, byte, short | 83 | 83 (4/4) | ✓ (khớp cả 2 field mới so với C#: `cDamReduce`, `cCritDamage`) |
| S>C `-9` MOB_HP | ubyte, long, long, bool, byte | 19 | 19 (170/170) | ✓ |
| S>C `54` PLAYER_ATTACK_NPC | int, ubyte, n × byte | 5 + n | 6 (139/139) | ✓, luôn 1 mục tiêu |
| S>C `113` SERVER_EFFECT | byte, byte, 4 × short | 10 | 10 | ✓ |
| S>C `-90` UPDATE_BODY | byte, int, 3 × short, byte | 12 | 12 | ✓ |
| S>C `-13` NPC_LIVE | ubyte, byte, byte, long | 11 | 11 (124/124) | ✓ |
| S>C `-10` NPC_ATTACK_PLAYER | ubyte, int, long, [long cMP] | 13 hoặc 21 | 13 (68/68) | ✓, phiên này server không gửi `cMP` |
| S>C `-7` PLAYER_MOVE | int, short, short | 8 | 8 | ✓ |
| S>C `-30/14` HP người chơi | sub, int, long, byte, [long] | 14 hoặc 22 | 22 | ✓ |
| S>C `-12` NPC_DIE | ubyte, long, bool, byte nDrop, nDrop × (4 short, int) | 11 + 12·n | 10 (125), 23 (4) | **sửa đặc tả**: `nDrop` vắng mặt khi không rơi đồ (10 byte); 23 = 10 + 1 + 12 khớp 1 món rơi |
| C>S `-7` PLAYER_MOVE | byte, short x, [short y khi y đổi] | 3 hoặc 5 | 3 và 5 | ✓ |

## Phụ lục: bảng đầy đủ

`hướng | cmd | sub | tên trong Cmd.java (có thể trùng nghĩa) | số lần | tổng byte payload | chu kỳ trung vị (ms, khi có ít nhất 5 mẫu)`

| hướng | cmd | sub | tên (Cmd.java) | số lần | tổng byte | chu kỳ trung vị (ms) |
|---|---|---|---|---|---|---|
| C>S | -67 |  | REQUEST_ICON | 337 | 1348 | 42 |
| C>S | 29 |  | OPEN_UI_ZONE | 253 | 0 | 867 |
| C>S | -107 |  | PET_INFO | 253 | 0 | 868 |
| C>S | -66 |  | GET_EFFDATA | 12 | 24 | 4612 |
| C>S | -32 |  | BACKGROUND_TEMPLATE | 9 | 18 | 0 |
| C>S | 66 |  | GET_IMG_BY_NAME/ME_DIE_EXP_DOWN | 9 | 104 | 1843 |
| C>S | -7 |  | PLAYER_MOVE | 7 | 29 | 295 |
| C>S | -103 |  | CHANGE_FLAG | 6 | 12 | 0 |
| C>S | -63 |  | GET_BAG | 5 | 10 |  |
| C>S | 11 |  | REQUEST_NPCTEMPLATE/PLAYER_LOAD_AO | 4 | 8 |  |
| C>S | -29 | 2 | NOT_LOGIN | 3 | 105 |  |
| C>S | -111 |  | GET_IMAGE_SOURCE2 | 3 | 6 |  |
| C>S | -74 |  | GET_IMAGE_SOURCE | 3 | 3 |  |
| C>S | -27 |  | GET_SESSION_ID | 2 | 0 |  |
| C>S | -29 | 0 | NOT_LOGIN | 2 | 96 |  |
| C>S | -28 | 10 | NOT_MAP | 2 | 4 |  |
| C>S | -39 |  | FINISH_LOADMAP | 2 | 0 |  |
| C>S | -87 |  | UPDATE_DATA | 1 | 0 |  |
| C>S | -28 | 6 | NOT_MAP | 1 | 1 |  |
| C>S | -28 | 7 | NOT_MAP | 1 | 1 |  |
| C>S | -28 | 8 | NOT_MAP | 1 | 1 |  |
| C>S | -28 | 13 | NOT_MAP | 1 | 1 |  |
| C>S | -38 |  | FINISH_UPDATE | 1 | 0 |  |
| C>S | -41 |  | UPDATE_CAPTION | 1 | 1 |  |
| C>S | 34 |  | INVITE_CLANDUN/SKILL_SELECT | 1 | 2 |  |
| C>S | -23 |  | MAP_CHANGE | 1 | 0 |  |
| S>C | -7 |  | PLAYER_MOVE | 1664 | 13312 | 11 |
| S>C | -30 | 14 | SUB_COMMAND | 433 | 9526 | 502 |
| S>C | -67 |  | REQUEST_ICON | 337 | 186487 | 29 |
| S>C | -107 |  | PET_INFO | 254 | 47312 | 869 |
| S>C | 29 |  | OPEN_UI_ZONE | 253 | 19228 | 869 |
| S>C | 113 |  | SERVER_EFFECT | 180 | 1800 | 102 |
| S>C | -9 |  | MOB_HP | 170 | 3230 | 602 |
| S>C | 54 |  | PLAYER_ATTACK_NPC | 139 | 834 | 602 |
| S>C | -12 |  | NPC_DIE | 129 | 1342 | 1660 |
| S>C | -13 |  | NPC_LIVE | 124 | 1364 | 1802 |
| S>C | -74 |  | GET_IMAGE_SOURCE | 123 | 582935 | 2 |
| S>C | -10 |  | NPC_ATTACK_PLAYER | 68 | 884 | 1214 |
| S>C | -30 | 8 | SUB_COMMAND | 66 | 396 | 1516 |
| S>C | -90 |  | UPDATE_BODY | 49 | 574 | 1425 |
| S>C | -94 |  | UPDATE_COOLDOWN | 44 | 2112 | 5017 |
| S>C | -5 |  | PLAYER_ADD | 36 | 2452 | 1 |
| S>C | -75 |  | NPC_BOSS | 28 | 56 | 2404 |
| S>C | -6 |  | PLAYER_REMOVE | 24 | 96 | 5407 |
| S>C | -60 |  | PLAYER_ATTACK_PLAYER | 23 | 254 | 0 |
| S>C | 24 |  | OPTION_HAT | 20 | 160 | 9596 |
| S>C | 92 |  | CHAT_THEGIOI_SERVER | 18 | 1825 | 5074 |
| S>C | -106 |  | ITEM_TIME | 17 | 68 | 5039 |
| S>C | 93 |  | CHAT_VIP | 11 | 961 | 17958 |
| S>C | -30 | 7 | SUB_COMMAND | 10 | 660 | 2876 |
| S>C | -32 |  | BACKGROUND_TEMPLATE | 9 | 11408 | 13 |
| S>C | -66 |  | GET_EFFDATA | 9 | 20298 | 5751 |
| S>C | 44 |  | CHAT_MAP | 8 | 127 | 20037 |
| S>C | -68 |  | STAMINA | 6 | 12 | 31625 |
| S>C | 66 |  | GET_IMG_BY_NAME/ME_DIE_EXP_DOWN | 6 | 78428 | 29 |
| S>C | -63 |  | GET_BAG | 5 | 99 |  |
| S>C | -30 | 5 | SUB_COMMAND | 5 | 45 |  |
| S>C | -30 | 6 | SUB_COMMAND | 5 | 45 |  |
| S>C | 68 |  | ITEMMAP_ADD | 5 | 60 |  |
| S>C | -19 |  | ITEMMAP_PLAYERPICK | 5 | 30 |  |
| S>C | -42 |  | ME_LOAD_POINT | 4 | 332 |  |
| S>C | -30 | 4 | SUB_COMMAND | 4 | 132 |  |
| S>C | 11 |  | REQUEST_NPCTEMPLATE/PLAYER_LOAD_AO | 4 | 14533 |  |
| S>C | -95 |  | MOB_ME_UPDATE | 4 | 40 |  |
| S>C | -21 |  | ITEMMAP_REMOVE | 4 | 8 |  |
| S>C | -111 |  | GET_IMAGE_SOURCE2 | 3 | 4404 |  |
| S>C | -29 | 2 | NOT_LOGIN | 3 | 2463 |  |
| S>C | -28 | 8 | NOT_MAP | 3 | 10177 |  |
| S>C | -27 |  | GET_SESSION_ID | 2 | 282 |  |
| S>C | -77 |  | SMALLIMAGE_VERSION | 2 | 35488 |  |
| S>C | -93 |  | BGITEM_VERSION | 2 | 712 |  |
| S>C | -22 |  | MAP_CLEAR | 2 | 0 |  |
| S>C | -64 |  | UPDATE_BAG | 2 | 12 |  |
| S>C | -24 |  | MAP_INFO | 2 | 1483 |  |
| S>C | 43 |  | USE_BOOK_SKILL/TASK_UPDATE | 2 | 12 |  |
| S>C | -28 | 10 | NOT_MAP | 2 | 3088 |  |
| S>C | -70 |  | BIG_MESSAGE | 2 | 1063 |  |
| S>C | -103 |  | CHANGE_FLAG | 2 | 434 |  |
| S>C | -124 |  | HOLD | 2 | 18 |  |
| S>C | 56 |  | HAVE_ATTACK_PLAYER | 2 | 44 |  |
| S>C | -128 |  | ? | 2 | 19 |  |
| S>C | -87 |  | UPDATE_DATA | 1 | 202042 |  |
| S>C | -28 | 4 | NOT_MAP | 1 | 175 |  |
| S>C | -31 |  | ITEM_BACKGROUND | 1 | 3738 |  |
| S>C | -82 |  | TILE_SET | 1 | 1670 |  |
| S>C | -89 |  | OPEN3HOUR | 1 | 1 |  |
| S>C | -28 | 6 | NOT_MAP | 1 | 9071 |  |
| S>C | -28 | 7 | NOT_MAP | 1 | 16678 |  |
| S>C | 12 |  | REQUEST_NPCPLAYER/PLAYER_LOAD_QUAN | 1 | 145016 |  |
| S>C | 112 |  | SPEACIAL_SKILL | 1 | 58 |  |
| S>C | 40 |  | ITEM_SPLIT/TASK_GET | 1 | 465 |  |
| S>C | -30 | 0 | SUB_COMMAND | 1 | 2683 |  |
| S>C | -53 |  | CLAN_INFO | 1 | 4 |  |
| S>C | -69 |  | MAXSTAMINA | 1 | 2 |  |
| S>C | -97 |  | UPDATE_ACTIVEPOINT | 1 | 4 |  |
| S>C | 65 |  | MESSAGE_TIME/PLAYER_UP_EXPDOWN | 1 | 81 |  |
| S>C | -119 |  | THELUC | 1 | 4 |  |
| S>C | -113 |  | CHANGE_ONSKILL | 1 | 10 |  |
| S>C | 50 |  | GAME_INFO/TRADE_INVITE_CANCEL | 1 | 646 |  |
| S>C | -41 |  | UPDATE_CAPTION | 1 | 461 |  |
| S>C | 31 |  | STATUS_PET | 1 | 7 |  |
| S>C | 100 |  | REFRESH_ITEM | 1 | 37 |  |
| S>C | -61 |  | UPDATE_CLANID | 1 | 8 |  |
