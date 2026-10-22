# Đề xuất tính năng mod

Tổng hợp từ:
- `protocol.md`, `gameplay.md`: client-confirmed;
- `capture.md`: captured live;
- `external.md`: nguồn ngoài;
- `mod-features.md`: những gì bản mod đã có.

Mã `F..` là số hiệu tính năng trong `mod-features.md`. Mỗi đề xuất ghi:
- **Giá trị** cho người chơi: cao / vừa / thấp.
- **Công sức**: S (vài giờ), M (1–2 ngày), L (lâu hơn).
- **Rủi ro**: mức tác động lên tài khoản. Thấp nghĩa là chỉ đổi phía client, không thêm gói nào khác client gốc. Cao nghĩa là gói tin hoặc nhịp gói khác hẳn client gốc.

Rủi ro chỉ ước lượng. Luật của server chính thức không công khai. Các tín hiệu biết được nằm ở `external.md` mục 2.2: captcha khi treo lâu, giới hạn IP, `CHECK_MOVE`, khoá tài khoản không báo.

## 0. Sửa trước khi thêm tính năng mới

Các mục này sửa hành vi hiện có. Chúng giảm lưu lượng lạ và sửa lỗi mà người dùng đang gặp. Nên làm trước mọi thứ khác.

| # | Việc | Bằng chứng | Công sức |
|---|---|---|---|
| 0.1 | Bỏ polling vô điều kiện trong `TaiptMod.update`:<br>- `openUIZone` mỗi 20 tick<br>- `petInfo` mỗi 20 tick<br>- `pickItem(-1)` mỗi 10 tick ở map nhà<br><br>Thay bằng:<br>- gửi khi người dùng mở bảng khu / tab đệ tử;<br>- hoặc khi overlay cần dữ liệu, với chu kỳ ≥ 5 s. | `capture.md`: 506/909 gói C>S (56 %) trong một phiên đứng yên. Gói gốc chỉ gửi khi mở UI. `TaiptMod.java:917–927` (F69, F28). | S |
| 0.2 | Đưa tốc chạy mặc định về 4 như game gốc. Chỉ bật tốc cao khi người dùng chọn, kèm cảnh báo. | `TaiptMod.charSpeed = 8` (`TaiptMod.java:9`). Client báo số giây thực cho mỗi 100 gói `-7` qua `CHECK_MOVE -78` (`Service.java:775`, `GameScr.java:4855–4863`). | S |
| 0.3 | Dịch chuyển (`g`, F03) không gửi 3 gói `-7` liền nhau. Đi theo bước như `AutoMove`, mỗi gói không vượt quãng client gốc đi được trong một nhịp. | `TaiptMod.java:977–983`. Server private bỏ qua bước nhảy > 500 px ở NRSD. Server chính thức chưa rõ. | M |
| 0.4 | Bán đồ không được khoá các auto khác. Thêm ngoặc thiếu trong điều kiện kích hoạt. | `AutoSellItems.isActive` chỉ được trả về `false` ở `GoBack.java:58`, nên không bật `gb` thì `TaiptMod.java:891` chặn Tàn sát/Nhặt/… mãi. Điều kiện `AutoSellItems.java:31–32` thiếu ngoặc quanh hai nhánh `\|\|`. | S |
| 0.5 | Chế độ vứt đồ không `sleep(500)` trong `AutoThread`. Chuyển sang hàng đợi xử lý mỗi tick một ô. | `AutoDropFilteredItems.java:13`, gọi từ `AutoThread`. | S |
| 0.6 | *(theo kiểm kê, chưa kiểm lại từng dòng)* Sửa lệnh chat thiếu tham số: `s`, `td`, `k`, `x`, `out`. Không nuốt chat bắt đầu bằng `sm`/`mv`. Lệnh `sz` có giãn cách. | như trên | S |
| 0.7 | *(theo kiểm kê)* Lưu trạng thái bật/tắt của các auto vào RMS (hiện mất khi khởi động lại). | như trên | M |
| 0.8 | *(theo kiểm kê)* `HideObjects` không xoá danh sách nhân vật khi đang lặp. Chỉ ẩn lúc vẽ. | như trên | S |

## 1. Thông tin trên màn hình

Chỉ đọc dữ liệu server đã gửi, nên rủi ro thấp. Toàn bộ dữ liệu đã có sẵn trong client (`gameplay.md`, các mục "Cơ hội cho mod").

| # | Tính năng | Dữ liệu sẵn có | Giá trị | Công sức |
|---|---|---|---|---|
| 1.1 | Số HP/KI chính xác cho người chơi, quái, boss trong map. Thanh HP boss to ở đầu màn hình. | `-30/14` HP người chơi (433 gói trong phiên), `-9` MOB_HP, `-84` MOB_MAX_HP, `-123` perCentMp | cao | S |
| 1.2 | Đồng hồ hồi chiêu cho mọi skill, kể cả skill không nằm trên thanh. Đồng hồ buff/item thời gian. | `Skill.lastTimeUseThisSkill + coolDown` (đồng bộ bởi `-94`), `vItemTime` | cao | S |
| 1.3 | % cấp chính xác, sức mạnh còn thiếu tới cấp sau, tiềm năng/giờ, vàng/giờ. Mở rộng F52 `FarmStats`. | `cLevelPercent`, `cPower`, `-42`, `-20`/ME_CHANGE_COIN | cao | M |
| 1.4 | Mũi tên tới các waypoint, kèm tên map đích. Bảng NPC trong map, kèm nhãn menu khỏi phải mở. | `TileMap.vGo`, `Npc.npcTemplates[].menu` (bảng `data/npcs.tsv`) | vừa | S |
| 1.5 | Danh sách quái trong map: tên, HP, số lượng còn sống, thời gian hồi sinh đo được (từ cặp `-12`/`-13`). | `vMob`, `-12`, `-13` (khoảng 125 lần mỗi loại/phiên) | vừa | S |
| 1.6 | Tra cứu trong game: item, option, map, quái, NPC, skill. Tìm theo tên ra id, dùng cho bộ lọc nhặt/bán. | `ItemTemplates`, `TileMap.mapNames`, `Mob.arrMobTemplate` (bản dump: `data/*.tsv`) | vừa | M |
| 1.7 | Đánh dấu đồ giá trị trong túi: số sao ép/tối đa (option 102/107), `[+N]` (72), set kích hoạt (127–144). | `ItemOption` (`data/item_options.tsv`) | vừa | S |

## 2. Cảnh báo

Rủi ro thấp: chỉ đọc gói đến, phản ứng phía client.

| # | Tính năng | Kích hoạt từ | Giá trị | Công sức |
|---|---|---|---|---|
| 2.1 | Cảnh báo khi người lạ vào map / khu, kèm tuỳ chọn tự dừng auto. Hiện đang thiếu. | `-5` thêm người chơi | cao | S |
| 2.2 | Cảnh báo khi xuất hiện captcha (`-85`): dừng mọi auto, phát âm thanh, đưa cửa sổ lên trước. | `Controller.java:2732–2753` | cao | S |
| 2.3 | Lịch boss: ghi lại thông báo boss (tên, map, giờ) thành danh sách. Bấm vào thì chạy XMap tới map đó. | thông báo chạy chữ / `CHAT_VIP 93` (suy luận, cần xác nhận bằng một lần bắt gói khi boss ra) | cao | M |
| 2.4 | Cảnh báo HP thấp, hết thể lực (`-68/-69`), mất kết nối. Báo qua âm thanh hoặc thông báo hệ điều hành; phía emulator gọi được `java.awt`. | `-30/14`, `-68/-69`, `onDisconnected` | vừa | S |

## 3. Tự động hoá, theo thứ tự rủi ro tăng dần

| # | Tính năng | Ghi chú | Giá trị | Rủi ro | Công sức |
|---|---|---|---|---|---|
| 3.1 | Trợ lý nhiệm vụ chính: hiện bước tiếp theo, map và quái mục tiêu. Nút "đi tới" dùng XMap. Hiện mod không có (`mod-features.md` mục 7). | Dữ liệu nhiệm vụ ở `NinjaUtil` (`gameplay.md` mục 6). Chỉ di chuyển theo đường client thật. | cao | thấp–vừa | M |
| 3.2 | Chọn khu thông minh: khu vắng nhất, hoặc khu có boss. | Gửi `OPEN_UI_ZONE` một lần khi người dùng yêu cầu, không polling. | vừa | thấp | S |
| 3.3 | Cộng tiềm năng theo kế hoạch: tỉ lệ HP/KI/SĐ mục tiêu. Chờ `-42` về rồi mới gửi lệnh tiếp. | Mở rộng F22. Bảng chi phí ở `external.md` mục 1.4. | vừa | thấp | S |
| 3.4 | Tự bật/tắt TTNL theo ngưỡng HP/KI. Client gốc không tự tắt. | Mở rộng F21. | vừa | thấp | S |
| 3.5 | Lọc nhặt/bán/vứt theo `type` và option thay cho danh sách id. Ví dụ: giữ đồ có 107, hoặc 72 ≥ N. | Mở rộng F23–F26. Bán dùng luồng `saleItem(0)` → `saleItem(1)` như client. | cao | vừa (có giao dịch vàng) | M |
| 3.6 | Ghép đồ lặp (ép sao, pha lê hoá) có giới hạn: số lần, số vàng/ngọc tối đa, dừng khi thành công. Ghi log tỉ lệ thực tế. | Chờ `COMBINNE` action 2/3/8 sau mỗi lần. Tiêu tài nguyên, nên bắt người dùng xác nhận mỗi phiên. | vừa | vừa | M |
| 3.7 | Quản lý nhiều tài khoản: lưu danh sách, đăng nhập nhanh, đổi server. | Mật khẩu lưu như RMS hiện tại (đã là bản rõ). Không vượt giới hạn tài khoản theo IP. | vừa | vừa | M |

## 4. Không khuyến nghị

- **Tự giải captcha.** Đây là hành vi chống bot rõ ràng nhất. Sai 5 lần thì tài khoản bị khoá tạm (`external.md` 2.2). Thay bằng 2.2 ở trên.
- **Tăng tốc game (F59), tốc chạy cao (F06), dịch chuyển tức thời (F03 hiện tại).** `CHECK_MOVE` đo thời gian thực cho mỗi 100 gói di chuyển. Chênh lệch quãng đường/thời gian là thứ server dễ đo nhất.
- **Gói tấn công nhiều mục tiêu (`-4`/`67`).** Client gốc không bao giờ gửi (`protocol.md`). Chưa biết server chính thức xử lý ra sao.
- **Bất cứ thứ gì dựa vào `SERVER_DATA -110`** (server đọc/ghi RMS của client) hoặc tự đăng nhập lại khi `LOGINFAIL` mà không hỏi người dùng.

## 5. Việc cần kiểm chứng trước khi build

1. **Bắt một phiên client gốc để làm đường cơ sở.** Repo không có client gốc: `docs/source/Dragonboy250 v3.5.jar` là bản đã mod (ReadMe là hướng dẫn lệnh mod, vòng frame ngủ theo `gameSpeedDelay`; `docs/control-manager/features/movement.md` §0.1). Dùng build hiện tại với `TaiptMod.update` tắt, hoặc tìm client gốc. So nhịp gói và CLIENT_INFO với `capture.md`. Đặc biệt kiểm tra: tắt polling (0.1) thì kết nối có giữ được không.
2. **Bắt gói lúc boss xuất hiện** để biết thông báo boss đi qua cmd nào (`93`, `-70`, hay chạy chữ `readOpt` 4). Cần cho 2.3.
3. **Bắt gói lúc nhận captcha `-85`** (treo đánh quái lâu, trên tài khoản test). Cần cho 2.2.
4. Mỗi lần bắt dùng `tools/research/capture/`. Giữ log trong thư mục tạm, không commit (`msgs.tsv` có id nhân vật và chat của người khác).
