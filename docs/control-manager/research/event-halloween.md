# Sự kiện Halloween 2026: nghiên cứu để build tool cày sự kiện

Trạng thái: nghiên cứu, chưa build. Sự kiện chạy từ sau bảo trì 31/10/2026 tới 23h59 17/11/2026. Bài gốc của admin nằm
ở `docs/prompts/261101-sk-hallowen.md` (không commit).

Mức bằng chứng:
- **[LIVE]**: quan sát ngày 01/11/2026 trên Vũ trụ 4, hai phiên tổng khoảng 75 phút. Nhân vật chỉ đứng xem, đi map và
  đổi khu, không đánh, không mua bán. Trace scratch ghi Char vào/ra map, item rơi, ItemTime và ngoại hình của mình.
- **[POST]**: bài thông báo của admin.
- **[PRIV]**: source private server `leekyoung9x/NroKimKan` (`models/boss/halloween/*`). Có thể khác server chính thức.
- **[DATA]**: `docs/research/data/items.tsv`, `maps.tsv`.

## 1. Sinh vật sự kiện là boss (Char), không phải quái

[LIVE] Mọi sinh vật sự kiện là Char trong `GameScr.vCharInMap`:
- `charID` âm (khoảng −1 000 000 xxx);
- `cTypePk = 5`, nên `isMeCanAttackOtherPlayer` cho đánh;
- tên dạng "Loại N", chữ đầu viết hoa, nên `BossInfo.isBossChar` nhận là boss.

Không có template nào trong `mobs.tsv` [DATA]. Vì vậy Tàn sát (`FarmEngine`, chỉ đánh `Mob`) không đánh được chúng.

| Tên trong game | HP tối đa | Part (đầu/thân/chân) | Map thấy (khu) [LIVE] | Bài viết [POST] |
|---|---|---|---|---|
| Ma trơi N | 500 000 | 651/652/653 | 84 Siêu Thị (9, 14; chỉ rà 15/50 khu), 99 Thung lũng phía bắc (0, 2, 13), 100 Thị trấn Ginder (0, 3, 13) | Siêu Thị, Thung Lũng Phía Bắc, Thị Trấn Ginder |
| Bí ma N | 500 000 | 760/761/762 | 29 Nam Kamê (1, 6, 7), 37 Thung lũng đen (0–6) | Nam Guru, Nam Kame, Thung Lũng Đen |
| Xương khô N | 500 000 | 545/548/549 | 28 (0), 35 (0) | "Bộ Xương" |
| Zombie N | 10 000 000 | 547/548/549 | 29 (12, 14), 37 (5), 42 Vách núi Aru (4, 8) | khu 2 trở lên, không ở chỗ tân thủ |
| Dơi Nhí | chưa thấy | chưa biết | không thấy ở 7, 14, 42 | Làng Aru, Kakarot, Mori, Vách Núi |

Ghi chú:
- **Có thể chúng đi giữa các map** (suy luận). Cùng id và tên "Bí ma 47" thấy ở 29 khu 1, rồi ở 37 khu 1 [LIVE]. Đó có
  thể là một con đi map, hoặc id được dùng lại sau khi hồi sinh. Bảng map chỉ là nơi hay gặp.
- **Siêu Thị (84) có 50 khu**; lượt rà chỉ đi 15 khu đầu. Số Ma trơi ở 84 là mức tối thiểu. Rà hết 50 khu với 12 s mỗi
  khu mất khoảng 10 phút, nên tool cần chọn khu (khu vừa thấy, số người trong danh sách khu), không rà mù.
- **Số thứ tự trong tên lên tới khoảng 160 với Zombie, 47 với Bí ma.** Mỗi loại có nhiều con cùng lúc.
- **Mỗi đòn trừ một lượng cố định, không theo sức đánh** [LIVE, Vũ trụ 15, 01/11]. Test đánh một Bí ma 500 000 HP:
  - nhân vật sức đánh 63 083, skill "Chiêu đấm Demon" cấp 7;
  - mỗi đòn trừ đúng 4 500 HP, đòn chí mạng 10 750 (87 + 10 đòn, tổng khớp 500 000);
  - hạ được sau 106 lần ra chiêu trong 93 s, đứng một mình trong khu;
  - Bí ma đánh trả rất nhẹ: HP của mình chỉ mất 1 rồi hồi ngay.
  Sức đánh không quyết định tốc độ hạ; tốc độ ra đòn và tỉ lệ chí mạng mới quyết định. Zombie 10 000 000 HP cần khoảng
  2 200 đòn, tức khoảng 30 phút một mình, nếu cùng cơ chế (chưa thử).
- **Hạ Bí ma không thấy rơi gì.** Không có item rơi, không có thông báo, Kẹo bàn tay trong túi giữ nguyên 15. Có thể phần
  thưởng là ngẫu nhiên, hoặc cần điều kiện chưa biết. Kẹo bàn tay rơi tự do (owner −1) vẫn thấy ở khu 0 của map 37.
- **Con thứ hai không đánh được.** Sau khi hạ con đầu, skill đang chọn đổi thành "Liên hoàn" cấp 4. Auto-fire của client
  gốc không ra đòn nào vào Bí ma 39 trong khoảng 60 s, rồi con đó rời khu. Chưa rõ nguyên nhân. Tool phải tự chọn skill
  đánh được Char, không dựa vào skill đang chọn.
- **Dơi Nhí không thấy** trong 2 phiên, kể cả ở Làng Mori, Làng Kakarot và Vách núi Aru. Có thể chỉ ra vào "những ngày
  bầu trời đen tối" [POST]. Ngoại hình của nó chưa biết.
- Cùng map còn có boss thường như Raiti, Thỏ đại ca, Ăn trộm, Broly, S Virus. Bộ lọc phải theo tên loại sự kiện, không
  theo "là boss".

## 2. Lây bệnh (bị biến thành sinh vật)

[LIVE]
- Sinh vật đánh cả người không đánh chúng. Nhân vật đứng xem vẫn bị lây hai lần:
  - lúc đăng nhập (ngoại hình Ma trơi);
  - khi đi qua map 28 có Xương khô (ngoại hình 654–656).
- Khi bị lây:
  - ngoại hình của mình đổi: sau Ma trơi thành 651–653, sau Xương khô (part 545/548/549) thành 654–656. Ngoại hình bệnh
    không nhất thiết là part của con đã lây; bảng icon→part của [PRIV] không đúng trên server thật;
  - thanh ItemTime có icon 5101;
  - `cHPFull` thay đổi nhiều lần (390 244, 780 488, 1 326 828), lẫn với các buff khác (icon 433, 12760, 12761, 7066,
    3781). Chưa tách được tác động riêng của bệnh.
- Hết bệnh thì ngoại hình về như cũ. Không thấy `cTypePk` của mình đổi: vẫn 0, không thành PK.

[PRIV] Bệnh chia HP, KI và sức đánh cho 1,5 trong thời gian ItemTime. Quái không đánh chết được người đang bệnh.

**Lỗi client đã sửa (commit `9ad31bc`).**
- Nguyên nhân: part của ngoại hình bệnh có ít frame hơn bảng `CharInfo`. `Char.isPartImageInUse` chạy mỗi 1 000 tick
  trên vòng lặp game. Hàm này ném `ArrayIndexOutOfBoundsException`, vòng lặp `TCanvas.run` chết, và game treo: màn hình
  chỉ còn nền.
- Phiên 1 bị treo sau khoảng 9 phút.
- Cùng commit chặn `/ by zero` trong `GameScr.paintImageBar` khi `cHPFull` hoặc `cMPFull` bằng 0.
- Phiên 2 dùng bản đã sửa, chạy 45 phút, có bệnh (ngoại hình 654–656). Hai lỗi trên không lặp lại. Phiên 2 vẫn có một
  `ArrayIndexOutOfBoundsException` gốc trong `GameScr.findMobInMap`, không liên quan. Trường hợp ngoại hình 651–653 (gây
  treo ở phiên 1) chưa chạy lại; chốt chặn áp dụng cho mọi part ít frame.

**Người bị lây không phải mục tiêu.**
- [LIVE] Có khoảng 250 lượt người chơi mang ngoại hình sinh vật. `isBossChar` đều false, vì tên viết thường.
- Một người chơi có `cTypePk = 5`, cờ 8, và `isMeCanAttackOtherPlayer` = true.
- Bộ lọc mục tiêu phải bắt buộc `charID < 0`. Không được dựa vào part hay `cTypePk`, nếu không sẽ đánh nhầm người
  (thành PK).

## 3. Item sự kiện

| Id | Tên trong game | Vai trò [POST] | Ghi chú |
|---|---|---|---|
| 702–708 | Bí ngô 1 sao … 7 sao | "Ngọc Bí", đủ bộ gọi Rồng Xương | [LIVE] thấy rơi 708 (owner −1, cạnh Ma trơi), 705 và 708 của người khác. Tối đa 50 mỗi loại mỗi ngày |
| 901 | Kẹo bàn tay | 99 cái + 1 Giỏ + 3 Giấy thành Hộp Kẹo Ma Quỷ | [LIVE] thấy rơi owner −1 ở map 37, khu có Bí ma và Zombie. Có giới hạn mỗi ngày |
| 1354 | Giấy trang trí Halloween | nguyên liệu, mua ở Chi Chi | tiêu vàng hoặc ngọc |
| 1355 | Giỏ đựng kẹo trái bí | nguyên liệu, mua ở Chi Chi | tiêu vàng hoặc ngọc |
| 1356 | Hộp Kẹo Ma Quỷ | chế ở Bà Hạt Mít | |
| 1726 | Kẹo mù Halloween | đổi từ Hộp Kẹo Ma Quỷ, mở ra quà | |
| 1348? | Giỏ đựng ngọc bí | có thể là "Túi Đựng Ngọc" (Santa), cần để Ma trơi và Dơi Nhí rơi Ngọc Bí, mất khi hạ | **chưa xác nhận id** |
| 899, 900, 902, 903 | Kẹo một mắt, Súp bí hắc ám, Bánh gato nhện, Hamburger sâu | buff 20 phút, từ ước nguyện bằng ngọc | |
| 1702, 1708, 1709 | Lưỡi hái hồng, CT Android 21 Thân Thiện, CT Android 21 Evil | quà hiếm | |

Ngọc Bí và kẹo rơi trên đất, nên chúng đi qua Auto nhặt bình thường (`pickids`).

**Chưa kiểm chứng [POST]:**
- "Mỗi ngày đăng nhập đánh quái sẽ nhận được các Ngọc Bí".
- "Đánh quái mỗi ngày để nhặt kẹo".

Nhân vật test đã có `901×16` và `706×1` từ trước (không phải trong phiên này), nên có cách nhận khác ngoài sinh vật.
Server chưa xác nhận lần nhặt nào trong phiên, vì không nhặt.

**Map và NPC [DATA]:**
- Map: 0 Làng Aru, 7 Làng Mori, 14 Làng Kakarot, 29 Nam Kamê, 33 Nam Guru, 37 Thung lũng đen, 39/42 Vách núi Aru,
  84 Siêu Thị, 99 Thung lũng phía bắc, 100 Thị trấn Ginder.
- NPC: 13 Quy Lão Kame, 17 Bò Mộng, 21 Bà Hạt Mít, 39 Santa, 82 Chi Chi.

## 4. Mod hiện có làm được gì

| Việc | Có sẵn | Thiếu |
|---|---|---|
| Ngọc Bí và kẹo từ quái thường | Tàn sát + Auto nhặt `pickids=702,703,704,705,706,707,708,901` | Chưa đo xem quái thường có rơi không, rơi bao nhiêu mỗi giờ, và giới hạn trong ngày |
| Tìm sinh vật | "Rà boss" (`bossscan`, `BossZoneScanner`) + `bossnames` | Chỉ rà khu của map đang đứng; tắt sau con đầu tiên; không đi map khác; chỉ lọc theo tên chứa chuỗi, không có `charID < 0` |
| Đánh sinh vật | "Boss cần auto đánh" (`akb`, `AutoAttack`) | Là đường gói đánh tự dựng `sendPlayerAttack` trên thread riêng, trái nguyên tắc 1 (`combat-boss.md` §0.3). Không dùng cho tool mới |
| Đi map | Auto map (`Travel`, `MapRoute`), capsule 194 | Đủ |
| Đổi khu | `ZoneKeeper.join` | Đủ |
| Nhặt | `FarmEngine.pickUp` | Chỉ chạy khi Tàn sát bật |

## 5. Đề xuất tool "Săn sự kiện" (một setting, mod tự lo chiến lược)

Một setting chọn loại sinh vật (Ma trơi, Bí ma, Xương khô, Dơi Nhí, Zombie). Mod tự lo các bước sau:

1. **Lịch map × khu theo loại**, khởi đầu từ bảng mục 1 và tự học: map/khu vừa thấy con nào thì ưu tiên.
2. **Rà liên tục:**
   - đi map;
   - mở danh sách khu;
   - đổi khu theo nhịp người (≥ khoảng 10 s một khu, như `ZoneKeeper`);
   - thấy mục tiêu thì dừng và đánh;
   - mục tiêu chết hoặc rời map thì rà tiếp.
3. **Mục tiêu:**
   - `charID < 0`, `cTypePk == 5`, còn sống;
   - tên bắt đầu bằng tên loại đã chọn;
   - không bao giờ là người chơi.
4. **Đánh:**
   - qua đường bắn của client gốc: focus `charFocus`, `doSelectSkill`, rồi `doFire` khi trong tầm, như lõi Tàn sát với
     Mob;
   - đứng sát theo cách đi của client gốc;
   - có TDLT thì dịch chuyển, không có thì đi bộ (nguyên tắc 3).
5. **Nhặt:** chỉ item `owner` là mình hoặc −1, thuộc danh sách sự kiện.
6. **Giới hạn ngày:**
   - đếm nhặt theo id mỗi ngày (PickLog đã có);
   - đủ 50 một loại Ngọc Bí thì bỏ loại đó khỏi danh sách nhặt;
   - bắt chữ server báo khi nhặt bị từ chối, nếu có.
7. **Điều kiện thiếu thì báo `need:`, không tự làm:**
   - thiếu Túi Đựng Ngọc với Ma trơi/Dơi Nhí;
   - sức mạnh dưới 10 tỷ với đường xin kẹo;
   - thiếu Cải trang Ma Quỷ.
8. **Đo theo kết quả (nguyên tắc 5):** Ngọc Bí và kẹo mỗi giờ, so với Tàn sát + Auto nhặt ở map quái thường.

Code dự kiến:
- `hook/farm/EventHunter.java`: rà và lịch map/khu;
- mở rộng đường bắn của FarmEngine cho mục tiêu Char;
- key mới trong `ModCatalog` và `ModControl`;
- snapshot `event.*` để manager hiện trạng thái.

## 6. Câu hỏi mở (cần thử trên server thật)

1. ~~Mỗi đòn trừ bao nhiêu HP?~~ Đã trả lời ở mục 1: 4 500 cố định, chí mạng 10 750; khoảng 110 đòn, 1,5 phút một con
   500 000 HP.
2. **Hạ Bí ma được gì?** Lần hạ đầu không rơi gì. Cần hạ thêm vài con để biết tỉ lệ.
3. **Ai được rơi đồ khi con boss chết:** người hạ, hay người gây nhiều sát thương nhất? Có cần Túi Đựng Ngọc với Bí ma
   và Xương khô không?
4. **Dơi Nhí ra vào giờ nào?** Có lịch "bầu trời đen tối" không?
5. **Quái thường có rơi Ngọc Bí hoặc kẹo không?** Rơi bao nhiêu mỗi giờ? Thử bằng một lượt Tàn sát + Auto nhặt 30 phút.
6. **Sinh vật hồi sinh sau bao lâu**, và có đi theo lịch map cố định không?
7. **Id thật của "Túi Đựng Ngọc"**: mở shop Santa xem, không mua.

## 7. Cần người dùng cho phép (tài khoản thật)

- Mua Túi Đựng Ngọc (Santa), Radar 30 ngọc hoặc 1 ngọc, Giấy và Giỏ ở Chi Chi.
- Chế Hộp Kẹo Ma Quỷ và đổi Kẹo Mù ở Bà Hạt Mít; ước nguyện 50 ngọc.

Những việc này tiêu vàng, ngọc hoặc item, nên chỉ làm khi có lời cho phép.
