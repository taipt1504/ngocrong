# Control Manager: audit giao diện và kế hoạch làm lại layout (2026-10-31)

Skill dùng (cài theo dự án, `.claude/skills/`):

| Skill | Nguồn | Giấy phép | Dùng cho |
|---|---|---|---|
| `ui-ux-pro-max` 2.15.0 | github.com/nextlevelbuilder/ui-ux-pro-max-skill (`9a3f14f`) | MIT | 119 quy tắc UX, bảng màu theo loại sản phẩm, hướng dẫn app desktop (JavaFX/WPF/WinUI gần Swing nhất) |
| `frontend-design` | github.com/anthropics/skills (`ca45fc4`) | Apache 2.0 | hướng thẩm mỹ, typography, tránh giao diện "mặc định" |

Không skill nào có stack Swing: lấy quy tắc UX chung và phần desktop (JavaFX) rồi áp sang Swing. Script `search.py`
của `ui-ux-pro-max` bị auto mode chặn chạy; đã đọc thẳng dữ liệu CSV (không có mã mạng trong script).

## 1. Hiện trạng (ảnh chụp tab Nhóm mod, 1240 × 680)

- Look and feel Aqua mặc định, khung `TitledBorder` kiểu cũ, màu trạng thái viết cứng (`OK`, `BUSY`, `WAIT`, `ERR` trong
  `ManagerWindow`), không có bộ token màu / khoảng cách chung.
- Tab Nhóm mod:
  - mỗi thẻ tính năng cao ~75 px cho một dòng chữ: 7 thẻ mỗi màn, phải cuộn nhiều;
  - mũi tên mở rộng nằm cách tên xa, "Quản lý" mờ, "Bật" lệch dòng so với tên;
  - hàng lọc danh mục tràn sang dòng 2 chỉ vì "Khác";
  - danh sách nhóm và bảng thành viên trống không có hướng dẫn (empty state);
  - "Lưu" và "Lưu và áp dụng" là hai nút to bằng nhau, không có nút chính.
- Tab Tài khoản: thanh công cụ một dòng dài (thêm, gán nhóm, áp mod, đi tới map, thao tác…), tìm kiếm và nhập/xuất chung
  một hàng phải; bảng 10 cột; slot và nhật ký xếp chồng bên phải với chiều cao cố định 290 px.

## 2. Hướng thiết kế (từ dữ liệu của skill)

- Loại sản phẩm gần nhất: **RPA / Automation Dashboard** (`products.csv` 188) — "bot fleet": lưới trạng thái chạy /
  rảnh / lỗi, hàng đợi, cảnh báo ngoại lệ. Kiểu: Data-Dense Dashboard + Minimalism.
- Màu trạng thái (`colors.csv` 188): chạy xanh lá `#16A34A`, lỗi đỏ `#DC2626`, chờ hổ phách, xong xanh dương; nền tối
  `#0F172A` / bề mặt `#1E293B` / chữ phụ `#94A3B8` nếu chọn giao diện tối.
- Quy tắc desktop (`stacks/javafx.csv`): khung app BorderPane-style, form dạng lưới, khoảng cách lấy từ hằng số chung,
  token màu đặt một chỗ, bảng dài dùng component ảo hoá (JTable đã đúng), luôn có empty state, phím tắt đăng ký ở cấp
  cửa sổ.
- Quy tắc UX ưu tiên: tương phản ≥ 4.5:1, không dùng màu là tín hiệu duy nhất (kèm chữ / icon), nút chính rõ ràng,
  phản hồi khi đang xử lý, tiết lộ dần (progressive disclosure) cho phần cài đặt chi tiết.

## 3. Kế hoạch

1. **Nền:** lớp `Theme` (token màu, cỡ chữ, khoảng cách 4/8/12/16) thay màu viết cứng; tuỳ chọn FlatLaf (sáng/tối)
   thay Aqua.
2. **Tab Tài khoản:** chia thanh công cụ thành nhóm (tài khoản | điều khiển | dữ liệu), tìm kiếm sang trái ngay trên bảng;
   cột trạng thái thành chip màu + chữ; slot và nhật ký trong split dọc kéo được thay 290 px cố định; phím tắt
   (Ctrl+F tìm, Ctrl+N thêm, Enter sửa).
3. **Tab Nhóm mod:** thẻ tính năng một dòng gọn (~36 px): [mũi tên][Quản lý][icon tên][nhãn][…][Bật] thẳng hàng;
   danh mục dạng thanh một dòng cuộn ngang hoặc danh sách bên trái; empty state cho danh sách nhóm và thành viên; "Lưu
   và áp dụng" là nút chính, "Lưu" phụ.
4. **Kiểm:** chụp lại hai tab trước/sau, chạy `./gradlew -q test`, không đổi khoá mod hay hành vi.
