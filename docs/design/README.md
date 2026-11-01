# Thiết kế

Tài liệu thiết kế (chưa implement, hoặc đang implement theo giai đoạn). Mỗi tài liệu ghi trạng thái và commit làm gốc ở
đầu file.

| Tài liệu | Nội dung |
|---|---|
| [`../control-manager/FEATURES.md`](../control-manager/FEATURES.md) | Catalog tính năng mod duy nhất: đường bao an toàn từ cơ sở tri thức server, mọi thẻ và key, sửa lỗi và hợp nhất, kiến trúc lõi hook (CombatCore, PickCore, scheduler trên luồng game), lộ trình P0–P3. |
| [`client-ui.md`](client-ui.md) | Thiết kế lại giao diện, UX và kiến trúc phía client game: render scale ở emulator (không đổi `zoomLevel`), chữ nét qua font vector, bố cục theo neo, HUD mới chỉ hiển thị, luồng đổi khu / dùng item ngắn hơn mà vẫn gửi đúng chuỗi gói gốc, bảng chờ bỏ / giữ, khung emulator nhiều slot, overlay mod chỉ đọc, lộ trình 6 giai đoạn. |
| [`control-manager.md`](control-manager.md) | Thiết kế lại Control Manager: ngân sách trễ đo được (Lưu → đã áp p95 < 200 ms, bảng tươi ≤ 500 ms, EDT không bị chặn > 16 ms), bộ đo offline bằng MIDlet giả, snapshot đẩy thay kéo, thanh ghi cài đặt có phiên bản và ack, dừng khẩn cấp ngoài băng, một adapter reflection có test, ghi file và icon ngoài EDT; giao diện mới (Tổng quan dạng fleet, Tài khoản gọn, Nhóm mod bốn cột có bảng thay đổi, Nhật ký hợp nhất, bảng lệnh, phím tắt, token màu sáng/tối), làm quen lần đầu, gắn với `SlotView`; lộ trình 6 giai đoạn. |

Đầu vào chung: [`../control-manager/research/ui-manager-survey.md`](../control-manager/research/ui-manager-survey.md),
[`../control-manager/MODS.md`](../control-manager/MODS.md) mục 0, [`../research/README.md`](../research/README.md).

## Lộ trình hợp nhất

Ba tài liệu có lộ trình riêng (FEATURES P0–P3, client-ui giai đoạn 0–5, control-manager giai đoạn 0–5). Thứ tự làm chung:

1. **Nền đo và an toàn build:** client-ui giai đoạn 0 (làm mới `game.patch`, kiểm regen-diff, probe `[perf]`) cùng
   control-manager giai đoạn 0 (probe, `:perfstub`, `ReflectionBoundaryTest`, baseline). Hai bên dùng chung probe.
2. **FEATURES P0 (an toàn mod):** P0.1–P0.10. P0.1 là chủ của việc bỏ `AutoThread`; client-ui giai đoạn 5 chỉ dọn phần còn lại.
   P0.5 là chủ của cổng đổi khu ≥ 10 s, mà luồng đổi khu ngắn của client-ui đi qua.
3. **control-manager giai đoạn 1** (đường dữ liệu không trễ, dừng khẩn cấp), song song với **client-ui giai đoạn 1** (đọc được,
   bớt chờ; ảnh sau của emulator).
4. **FEATURES P1** (lõi CombatCore / PickCore / scheduler, tính năng giá trị cao). P1.8 làm cùng **control-manager giai đoạn
   3** (Nhóm mod mới, chuyển đổi cấu hình FEATURES mục 2.16, chung `ModCatalogTest`).
5. **control-manager giai đoạn 2** (khung giao diện mới) và **client-ui giai đoạn 2–3** (HUD mới, panel).
6. **client-ui giai đoạn 4 cùng control-manager giai đoạn 4** (`SlotView`, khung emulator nhiều slot).
7. FEATURES P2–P3, client-ui giai đoạn 5, control-manager giai đoạn 5.

Mọi bước chạy thật trong game chỉ dùng tài khoản test khi người dùng cho phép; không dò kiểm tra của server.
