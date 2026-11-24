# MOD DP 250 so với mod của mình: tổng hợp và lộ trình nâng cấp

Tài liệu này gom kết luận của 01–05 thành một danh sách việc. Chi tiết, bằng chứng và mức độ chắc chắn nằm ở mục được dẫn.

> **Cập nhật 2026-11-24 (người dùng):** các nguyên tắc cũ đã gỡ (`MODS.md` mục 0). DP 250 là chuẩn: tính năng của mod
> làm theo DP. **Riêng Tàn sát giữ thuật toán của mình.** Mục 3 và 4 dưới đây đã viết lại theo hướng này; mục 2 (lỗi)
> và mục 1 (so sánh) giữ nguyên để tra.

## 1. Bức tranh chung

DP 250 là bản port Unity, mỗi cửa sổ game tự chứa mod của mình: menu nổi trong game, phím tắt, lệnh chat. Cài đặt lưu thành file nhị phân theo tên nhân vật. Mod của mình điều khiển nhiều tài khoản từ Control Manager.

| Mặt | DP 250 | Mod của mình |
|---|---|---|
| Đánh quái | Nhịp 100 ms. Đi bộ kiểu "nhảy ô" 72 px mỗi nhịp hoặc dịch chuyển mỗi nhịp. Gói đánh gửi thẳng qua socket, sàn 415 ms (01 §3, §6.3) | Theo nhịp server, có cổng E1–E5, đi bộ thật khi không TDLT |
| Đi bản đồ | Đồ thị rộng hơn, chọn mục menu NPC theo chữ, gỡ cạnh khi NPC vắng (02 §1) | Có giá cho capsule, chặn map theo nhiệm vụ, gỡ kẹt, thử lại 3 lần mỗi map |
| Đăng nhập | Cách 35 s giữa hai lần, không về map cũ (02 §3) | Chính sách theo lý do, về lại map và khu cũ, giới hạn số slot gọi cùng lúc |
| Đồ, đậu, chỉ số | Nhiều thao tác một lần: dùng N món, bộ đồ, cộng tới mức. Có vài lỗi (03) | Lịch buff, giữ đậu, stash; thiếu cộng tiềm năng theo mức |
| Đệ tử | Hỏi `-107` mỗi giây, ép trạng thái đệ (04 §1) | Theo E16, giãn nhịp |
| Mạng ngoài | Captcha gửi tới `vietanhnd.site` qua HTTP, mở web quảng cáo mỗi ngày, proxy khoá nhà bán (04 §8) | Không gửi ra ngoài |
| Giao diện | Nhiều tuỳ chỉnh mỹ quan: skin, hue, theme, fake chỉ số (05) | Tập trung hiển thị có ích: HUD, thông báo boss, `view*` |

Kết luận: mod của mình chặt và an toàn hơn ở phần lõi (đánh, đi, đăng nhập). DP rộng hơn ở dữ liệu bản đồ, vài thao tác tiện lợi và phần hiển thị. Lợi ích lớn nhất khi học DP là: dữ liệu (cạnh map, nhóm hiệu ứng item, luật giữ đồ), cách chọn menu theo chữ, và vài tự xử lý không cần setting.

## 2. Lỗi của mình phát hiện qua đối chiếu (đã kiểm trong code)

| # | Lỗi | Bằng chứng | Hướng sửa |
|---|---|---|---|
| B1 | `MapLinks` có hai cạnh cùng NPC 19, cùng mục 3, khác đích | `MapLinks.java:134` `addNpcLink(45, 48, 19, 3)` và `:159` `addNpcLink(45, 46, 19, 3)`. DP đi 45→48 bằng "Đến Kaio", 45→46 bằng đi bộ tới (100, 576) (02 §8.2) | Bỏ cạnh NPC 45→46, dùng đường đi bộ. Kiểm trên Vũ trụ 15 |
| B2 | Khi bật "Xoá hiệu ứng" (`hideFusion`), client bỏ luôn gói `FUSION` (125) mà client gốc gửi lúc nhận hợp thể 4/5 | `Char.java:2144–2149`: `Service.gI().funsion(fusion)` nằm trong `if (!HideObjects.hideFusion)`. DP vẫn gửi gói này (04 §2) | Đưa `funsion(4/5)` ra ngoài điều kiện, chỉ ẩn hiệu ứng. Đây là sửa client, cần tạo lại file patch |

## Tình trạng (cập nhật 2026-11-24, sau beta.21)

| Đợt | Nội dung | Tình trạng | Phát hành |
|---|---|---|---|
| 0 | Sửa lỗi B1 (Thần điện), B2 (gói hợp thể) | Xong, E2E pass | beta.19 |
| 1 | Bản đồ, menu NPC theo chữ, mapdelay, maplock | Xong, E2E pass | beta.19 |
| 2 | Nhặt, vứt, item, đậu, cộng chỉ số, vòng quay | Xong (vứt: luật DP + giữ sao pha lê, beta.20) | beta.19, 20 |
| 3 | Đệ, hợp thể, chat, boss, tự thoát game, proxy | Xong, E2E pass | beta.19 |
| 4 | Danh sách trong khu, ẩn, mức đồ hoạ, Mod Skin, ảnh nền | Xong (không làm hue, theme UI) | beta.20 |
| 5 | Menu X, phím, lệnh chat, cài đặt riêng tài khoản, nút món đồ / shop / vòng quay | Xong | beta.21 |

Độ phủ thẻ: 45/50 (`docs/control-manager/coverage.md`). Còn thiếu:

- `drop`: cần một item trên tài khoản test được phép vứt (item 63 đã hết).
- `quickitems` (Set 1/2, Bán nhanh): chưa có kịch bản; Bán nhanh không chạy được trên tài khoản test (không bán).
- `bossauto`, `bossskill`, `stashfull`: treo theo người dùng (2026-11-08).

Chưa thử trên server thật: Hợp thể theo HP, chat thế giới và Loa, tắt cờ khi đệ bị đánh, Quay vòng quay, cộng chỉ số
thật, proxy SOCKS5 có mật khẩu, Mua nhiều, Set 1/2, Fake chỉ số, nút Auto vòng quay.

## 3. Lộ trình nâng cấp theo DP (bản 2026-11-24)

Nguyên tắc chọn: tính năng nào DP có thì làm theo cách DP làm (hành vi, nhịp, giá trị mặc định), nối vào Control
Manager để bật cho nhiều tài khoản. Tàn sát giữ thuật toán của mình; phần DP làm trong Tàn sát (nhặt trước khi chọn
quái, lọc HP hiện tại, bộ skill mặc định, Go back, về nhà khi hết KI) được xét như tuỳ chọn bổ sung, không thay lõi.

### Đợt 0: sửa lỗi đã xác nhận (xong 2026-11-24)

1. B1: bỏ cạnh NPC 45→46 sai trong `MapLinks`; 45→46 và 46→47 đi bộ tới (100, 576) như DP (`MapStep.toPoint`). E2E
   `thandien.e2e` pass trên Vũ trụ 15 (47→46→45 lên, 45→46→47 xuống, không qua Hành tinh Kaio).
2. B2: luôn gửi gói `FUSION` khi hợp thể, chỉ ẩn hiệu ứng (`Char.setFusion`). E2E `petfuse.e2e` (fx=1) pass.

### Đợt 1: di chuyển và bản đồ (02) (xong 2026-11-24)

3. Cạnh map của DP: chuỗi 160–163, Khí Ga 149–148, 155↔166, Noel 173–175; cạnh NPC Bill / Ngục tù / Khiêu chiến Boss /
   0→149 / 52↔181 / Noel; nhóm "Khí Ga", "Map mới". Chưa có: "Về nhà" từ 85–91 (mã NPC trong bản DP bị cắt).
4. Menu NPC chọn theo chữ (`MapStep.byText`, VI/EN/ID, quét từ cuối); gỡ cạnh khi NPC vắng 2,5 s hoặc 3 menu liền không
   có mục, rồi tính lại đường, hết đường thì báo ngay; tự bấm từ chối menu sự kiện; Khóa đổi map (`maplock`, client
   `Char`). Phát hiện: NPC 19 ở Thần điện trên Vũ trụ 15 là Mr.PôPô, không có "Đến Kaio" (cạnh cũ theo vị trí bấm nhầm
   "Quay ngọc May mắn").
5. Delay sau nạp map `mapdelay` (mặc định 1 000 ms, sàn 100), bước trong map thử lại mỗi 1 s. Capsule: giữ cách tính
   giá của mình (đã dùng capsule khi rút ngắn đường).
6. Nạp map treo: xin lại template mỗi 1 s, sau 10 lần xin lại khu (`MapChange.loadTick`). Tốc chạy mặc định 8.
   Dịch chuyển trong Auto map đã có (`mapmove` = 1). Chưa làm "Qua nhanh map tương lai" (chưa rõ DP đóng gì).
7. Phím tắt và lệnh chat chuyển sang đợt 5 (cùng menu trong game).

E2E Vũ trụ 15: `kaio`, `thandien`, `mapgoal`, `mapvehicle`, `farm`, `autologin`+`goback` đều PASS.

### Đợt 2: đồ và tài nguyên (03) (xong 2026-11-24, trừ phần chuyển sang đợt 5)

Đã làm:

- Auto nhặt: 50 px hoặc cả map (`pickall`), đồ người khác (`pickothers`), dịch chuyển tới đồ (3 gói không TDLT, 1 gói có
  TDLT), mỗi 551 ms, không đi bộ về. Tự vứt: `ID-N` (option 93), mỗi 2 s, gửi thẳng `useItem` type 2, giữ đồ option
  type 9/10. Lịch sử nhặt "Theo item" có cột Trung bình/giờ (chỉ tính lúc đang nhặt, nghỉ quá 10 phút không tính).
- Auto Item: nhóm hiệu ứng như DP (381/1150, 382/1152, 383/1151, 384/1153, 385/1154, 1517/1518, 663–667; thêm Bổ khí
  mà DP bỏ sót). Dùng theo số lượng / nâng cao: Thao tác → Dùng item nhiều lần (`act useitem id,n,ms`, sàn 100 ms).
- Auto Đậu Thần: 8 ngưỡng (HP, KI theo số và % cho sư phụ và đệ), xin đậu 305 s (mặc định bật), cho đậu 0,5 s, lấy
  đậu từ rương khi ở nhà mà túi hết (không chạy cùng Cho đậu). Công tắc "Tự ăn đậu" bật là ăn (không theo lỗi đảo
  nhánh của DP). Thu hoạch vẫn chọn theo chữ "Thu hoạch".
- Auto Cộng Chỉ Số (`autopoint`, `pointplan` mặc định `20sd-200hp-120mp-500sd-1def`): gói `min(gói lớn nhất đủ tiềm
  năng, số còn thiếu)` như DP, chờ `-42` (tối đa 1 s) giữa hai gói.
- Vòng quay ngọc rồng: Thao tác → Quay vòng quay ngọc rồng (`act crackball N`), 7 viên một gói, 333 ms một gói theo
  giờ thật.

Chuyển sang đợt 5 (là nút trong túi / shop / bảng của DP, làm cùng menu trong game): Sử dụng nhanh (Set 1/2), Mua
nhiều, Bán nhanh + Auto Sell Gold, Fake chỉ số.

8. Auto Nhặt theo DP: bán kính 50 px hoặc nhặt toàn map, nhặt đồ người khác (tuỳ chọn), dịch chuyển tới đồ, danh sách
   nhặt / loại trừ / vứt, lịch sử nhặt có lọc và trung bình mỗi giờ.
9. Tự vứt theo DP: mỗi 2 s một món, cú pháp `ID-N` (hạn < N ngày), giữ đồ option type 9/10, gửi thẳng `useItem` như DP.
10. Auto Item theo DP: 28 item buff với nhóm hiệu ứng (sửa luôn chỗ DP bỏ sót 383/1151), dùng theo thời gian / số lượng
    / nâng cao, Sử dụng nhanh (bộ đồ Set 1/2), Mua nhiều, Bán nhanh (Auto Sell Gold ở Santa, giữ dưới 2 tỉ vàng),
    Fake chỉ số.
11. Auto Đậu Thần theo DP: 8 ngưỡng HP/MP (số và %) cho sư phụ và đệ, xin đậu 305 s, cho đậu, thu đậu, rút đậu từ
    rương (sửa nhánh "ăn khi tắt" mà DP có thể bị lỗi).
12. Auto Cộng Chỉ Số theo chuỗi mức đích "20sd-200hp-120mp-500sd-1def".
13. Tự quay vòng quay ngọc rồng theo số lượt.

### Đợt 3: đệ, hợp thể, chat, boss, thoát game (04) (xong 2026-11-24)

Đã làm:

- Cờ: tắt cờ khi mình **hoặc đệ** bị quái đánh, bị người có cờ đánh; bật lại cờ sau `flagonms` (mặc định 5 phút như DP),
  chưa có cờ nào đã tắt thì bật cờ đen 8. Tự tách hợp thể 2 s một lần. Hỏi thông tin đệ (-107) mỗi 1 s khi có tính
  năng cần, như DP. Tự buff Namếc (`namekbuff`): Trị thương lên mình mỗi 5 s. "Cho đệ tấn công" là `petmode` = Tấn công.
- Auto hợp thể: theo HP (`fusehp`, `fusehppct`, 1 s giữa hai lần bông tai), theo thời gian (`fusetimed`, `fuseafter`,
  `unfuseafter`, luân phiên), tự động 2 s (`petfuse`). "Cho đệ về nhà" sau khi tách đi cùng phím tắt ở đợt 5.
- Auto chat: khu vực và thế giới chạy cùng lúc (`atc`/`atctext`/`atcdelay` ≥ 5 s, `atcw`/`atcwtext`/`atcwdelay`,
  `atcwloa` dùng Loa 1653); bỏ `atcmode` (nhóm cũ tự chuyển). Không gắn tiền tố `#n dp`. Ẩn chat quảng cáo
  (`chatfilter`, mặc định bật).
- Thông báo boss: bấm dòng trên lớp phủ để đi tới map; lịch sử "Thông báo boss" (xuất hiện, bị ai tiêu diệt, nhóm họ
  boss của DP) trong ngăn chi tiết → Lịch sử nhặt.
- Tự thoát game (`closepet` triệu, `closeonline` phút, `closeat` HH:MM, `closemaint`): chỉ thoát tài khoản đó và không
  tự đăng nhập lại (DP tắt cả client).
- Proxy: đã có từ trước (SOCKS5/HTTP từng tài khoản, lỗi thì không kết nối bằng IP máy). Sửa: hai slot dùng hai proxy
  SOCKS5 có mật khẩu cùng lúc từng ghi đè thông tin đăng nhập của nhau.

Chưa làm (sang đợt 4): danh sách boss trong khu trên màn hình.

E2E Vũ trụ 15: `fusemodes` (luân phiên 15 s), `autoclose`, `flag-black`, `chat`, `bossnotice-log` PASS. Phát hiện: ở map
nhà server không nhận hợp thể bằng bông tai và không trả bong bóng chat khu vực, nên hai kịch bản này chạy ở Làng Mori.
Chưa kiểm khi chạy thật: Tự buff Namếc, hợp thể theo HP, chat thế giới (tốn ngọc), loa, cờ tắt khi đệ bị đánh.

14. Up đệ theo DP: hiển thị thông tin đệ, tắt cờ khi bị đánh (cả khi đệ bị đánh), bật cờ đen sau 5 phút, tách hợp thể,
    buff Namếc, cho đệ tấn công, xin đậu, cấu hình / FPS up đệ, nhảy tại chỗ cho Kaioken.
15. Auto Hợp Thể theo HP / theo thời gian / tự động, Cho đệ về nhà, ẩn hiệu ứng HT.
16. Auto Chat khu vực và thế giới, loa liên server; bộ lọc chat quảng cáo.
17. Thông báo boss theo DP: lớp phủ 5 dòng, bấm để đi tới map, danh sách boss trong khu, nhóm theo họ boss; lịch sử
    boss.
18. Tự tắt game theo sức mạnh đệ, thời gian online, mốc giờ, thông báo bảo trì.
19. ~~Auto Captcha~~: không làm (người dùng 2026-11-24).
20. Proxy SOCKS5 / HTTP cho từng tài khoản (không khoá nhà cung cấp như DP).

### Đợt 4: hiển thị (05) (xong 2026-11-24, trừ phần ghi dưới)

Đã làm:

- Danh sách trong khu (`view2`) theo bộ lọc DP: boss, Trái Đất, Namếc, Xayda, đệ tử, ẩn người cùng bang (`listboss`,
  `listtd`, `listnm`, `listxd`, `listpet`, `listnoclan`); boss trước rồi người HP lớn nhất; **bấm một dòng để tới chỗ
  người đó** (chọn làm mục tiêu và dịch chuyển như DP). Bấm dòng thông báo boss để đi tới map (khối trạng thái
  `ModStrip` giờ nhận bấm).
- Ẩn pet (`anpet`, đệ của mình vẫn hiện), Ẩn vàng / ngọc (`anmoney`, hiện ****). Giờ và ping đã có trong khối trạng
  thái.
- Mức đồ hoạ 0–5 (`gfx`, thay `xdh`; nhóm cũ bật Xoá đồ hoạ thành mức 5): 1 hiệu ứng nền, 2 vật trang trí nền, 3 phụ
  kiện nhân vật và quái, 4 hiệu ứng và chi tiết ô đất, 5 nền phẳng.
- Mod Skin nhân vật và đệ (`skin*`, `petskin*`): đầu, thân, chân, đeo lưng, hào quang; chỉ trên máy mình.
- Ảnh nền: `bgpath` nhận thư mục, đổi ảnh mỗi 60 s (tối đa 20 ảnh).

Không làm / chuyển:

- Màu (hue) từng phần và theme UI: emulator J2ME vẽ không qua shader nên không đổi hue được; HUD mới đã có theme
  riêng. FPS cố định: `tg` (Tốc game) đã đặt độ dài khung hình.
- Lưu cài đặt theo tài khoản / toàn bộ / hành tinh với Reload: làm cùng menu trong game ở đợt 5 (menu và Control
  Manager dùng chung một nguồn cài đặt).
- Font chữ lớn cho danh sách, thanh mục tiêu mới: HUD mới (`hud`) đã có thanh mục tiêu.

Sửa theo phản hồi (2026-11-24): Tự vứt không bỏ được "Bí ngô N sao" vì mình còn giữ luật cũ "không bỏ đồ có sao, +N,
set, không giao dịch" và "không bỏ ở map 21–23". Người dùng chốt: luật "sao" của DP là trang bị đã đục lỗ / ép sao
pha lê (option 102, 107 > 0), không phải tên "N sao". Giờ: món trong danh sách thì bỏ ở mọi map, chỉ giữ trang bị có
sao pha lê và option có template type 9/10 (`Item.caq` của DP; trên Vũ trụ 15 server không gửi option nào type 9/10,
kiểm 2026-11-24).

21. Cài đặt hiển thị: danh sách boss / Trái Đất / Namếc / Xayda / đệ trong khu, ẩn bang, ẩn người, ẩn pet, ẩn vàng /
    ngọc, font lớn, hiện thời gian, thanh mục tiêu mới, bấm dòng để tới người đó.
22. Thang đồ hoạ 6 mức, FPS cố định, theme UI, màu (hue) từng phần nhân vật, Mod Skin cho nhân vật và đệ, ảnh nền xoay
    theo thư mục.
23. Lưu cài đặt theo tài khoản / toàn bộ / hành tinh với "Reload (theo toàn bộ)", nối vào nhóm mod của Control
    Manager.

### Đợt 5: menu mod trong game (người dùng 2026-11-24: làm lại menu mod cho game)

Đã làm (2026-11-24):

- 5a: thay đổi trong game thành cài đặt riêng của tài khoản (`ModEdits` → snapshot `edits` → `store.Overrides`, gộp sau
  nhóm, gửi lại mỗi lần đăng nhập); "Lưu cho toàn bộ" (`@group`), "Reload" (`@reset`). E2E `editsync` PASS.
- 5b: menu mod phím X (`ModMenu`), danh mục do manager gửi (`modcat`, `ModCatalog.menuLines`): một nguồn nhãn.
- 5c: phím DP x [ ] a c d f n (e, i của DP là phím skill qwerty của game nên bỏ); lệnh chat ts, tsa, tsi, ak, gb, pick,
  k, gm, s, goto_x_y, fake (không làm cheat, sfn/fn, protect, td_: có thể treo phiên hay gây đánh nhau). E2E `ingame`
  PASS.
- 5d: menu món đồ trong túi: Auto sử dụng (theo thời gian / số lượng / nâng cao) và Ngừng Auto, Thêm / Xoá khỏi Set 1,
  Set 2 (mặc bằng menu mod → Sử dụng nhanh), Bán nhanh trên thỏi vàng (Auto Sell Gold: Đảo Kamê, Santa, giữ vàng dưới
  2 tỉ), Fake chỉ số (chỉ trên máy mình); shop: Mua nhiều (1,05 s một lần); vòng quay: nút Auto / Stop; phím F tách thì
  cho đệ về nhà (`fusehome`). Cộng tới mức: dùng chuỗi `pointplan` ở menu mod (Auto cộng chỉ số). Chưa thử trên server:
  Bán nhanh (không bán trên tài khoản test), Mua nhiều, Set, Fake chỉ số, nút Auto vòng quay.

24. Menu chính kiểu DP (phím `x` và nút), bảng cài đặt cho từng tính năng, phím tắt và lệnh chat của DP. Menu đọc và ghi
    cùng giá trị với Control Manager (một nguồn cài đặt), để chỉnh được ở cả hai nơi.
25. Nút của DP trong túi, shop, bảng tiềm năng và vòng quay (từ đợt 2): Sử dụng nhanh (Set 1/2), Auto Sử Dụng / Ngừng
    Auto, Mua nhiều, Bán nhanh + Auto Sell Gold, Fake chỉ số, Cộng tới mức, Auto quay.

## 4. Tàn sát: giữ của mình

Thuật toán Tàn sát của mình (`FarmEngine`, `CombatCore`, `MoveCore`, `TANSAT.md`) được giữ. Không thay bằng cách DP
đi "nhảy ô" mỗi 100 ms, dịch chuyển mỗi nhịp, gửi gói đánh thẳng qua socket hay "Đóng Băng" skill. Những ý của DP
có thể thêm quanh Tàn sát, mỗi ý đo bằng benchmark trước khi chốt:
- lọc quái theo HP hiện tại (DP) bên cạnh HP tối đa (mình);
- về nhà khi hết KI (KI < 10 hoặc < 5 %);
- toạ độ người và boss theo server (01 §8.2);
- khôi phục thanh skill theo tài khoản (01 §6.6).

## 5. Quyết định của người dùng

Đã chốt (2026-11-24): làm theo thứ tự 0 → 5; không làm Auto Captcha; làm lại menu mod trong game. Test chỉ trên một
tài khoản (khối 1 của `docs/account.md`) ở Vũ trụ 15; các kịch bản cần hai tài khoản (`flag`, `bossscan`) tạm không chạy được.
