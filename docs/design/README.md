# Thiết kế

Tài liệu thiết kế (chưa implement, hoặc đang implement theo giai đoạn). Mỗi tài liệu ghi trạng thái và commit làm gốc ở
đầu file.

| Tài liệu | Nội dung |
|---|---|
| [`client-ui.md`](client-ui.md) | Thiết kế lại giao diện, UX và kiến trúc phía client game: render scale ở emulator (không đổi `zoomLevel`), chữ nét qua font vector, bố cục theo neo, HUD mới chỉ hiển thị, luồng đổi khu / dùng item ngắn hơn mà vẫn gửi đúng chuỗi gói gốc, bảng chờ bỏ / giữ, khung emulator nhiều slot, overlay mod chỉ đọc, lộ trình 6 giai đoạn. |
| [`control-manager.md`](control-manager.md) | Thiết kế lại Control Manager: ngân sách trễ đo được (Lưu → đã áp p95 < 200 ms, bảng tươi ≤ 500 ms, EDT không bị chặn > 16 ms), bộ đo offline bằng MIDlet giả, snapshot đẩy thay kéo, thanh ghi cài đặt có phiên bản và ack, dừng khẩn cấp ngoài băng, một adapter reflection có test, ghi file và icon ngoài EDT; giao diện mới (Tổng quan dạng fleet, Tài khoản gọn, Nhóm mod bốn cột có bảng thay đổi, Nhật ký hợp nhất, bảng lệnh, phím tắt, token màu sáng/tối), làm quen lần đầu, gắn với `SlotView`; lộ trình 6 giai đoạn. |

Đầu vào chung: [`../control-manager/research/ui-manager-survey.md`](../control-manager/research/ui-manager-survey.md),
[`../control-manager/MODS.md`](../control-manager/MODS.md) mục 0, [`../research/README.md`](../research/README.md).
