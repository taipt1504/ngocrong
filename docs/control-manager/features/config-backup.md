# Lưu và chuyển cấu hình

Control Manager tự lưu mọi thứ trong `~/.microemulator/manager/` (Windows: `%USERPROFILE%\.microemulator\manager\`)
và đọc lại mỗi lần mở. Thư mục chỉ chủ máy đọc được (0700, file 0600). Code: `store/ManagerStore`, `store/Backup`.

| Dữ liệu | File |
|---|---|
| Tài khoản (gồm mật khẩu, nhóm mod, tự đăng nhập lại) | `accounts.properties` |
| Nhóm mod | `profiles.properties` |
| Cài đặt chung | `settings.properties` |
| Thay đổi nhóm mod chưa bấm Lưu | `draft.properties` |
| Cài đặt mod trong game của từng tài khoản, danh sách capsule | `accounts/<id>/` |
| Tên map, tên chiêu | `maps.properties`, `skills.properties` |
| Proxy | `taiptdev_config.xml` (cấu hình emulator, thư mục cha) |

## Thay đổi nhóm mod chưa lưu

Mỗi lần sửa thẻ hoặc thành viên của nhóm, bản nháp được ghi ra `draft.properties`. Đóng manager mà chưa bấm **Lưu**
thì lần mở sau nhóm đó hiện lại đúng như lúc đóng, kèm dòng "Có thay đổi chưa lưu (từ lần trước)". Bản nháp chưa áp
cho tài khoản nào: vẫn phải bấm **Lưu** (qua các hộp xác nhận tiêu tài nguyên / ngoài cơ chế như thường). Lưu, bỏ
thay đổi hoặc chọn nhóm khác thì bản nháp bị xoá.

## Xuất / nhập cấu hình (chuyển máy)

- **Xuất cấu hình…** (tab Tài khoản) ghi một file JSON: tài khoản, nhóm mod, cài đặt, proxy và các file khác của
  thư mục manager (cài đặt mod trong game, capsule, tên map, tên chiêu; dạng base64). Không gồm bản nháp và các bản
  backup cũ.
- Mặc định file có mật khẩu tài khoản và proxy ở dạng chữ thường, tạo với quyền 0600. Không gửi file cho người khác.
  Bỏ tích "Kèm mật khẩu" thì file không có mật khẩu.
- **Nhập cấu hình…** thay toàn bộ cấu hình hiện tại. Chỉ làm được khi không có slot nào mở và không có tài khoản nào
  đang chờ đăng nhập lại.
  - Trước khi thay, các file hiện tại được chép vào `backup/<ngày-giờ>/` trong thư mục manager.
  - File không có mật khẩu: tài khoản / proxy trùng id giữ mật khẩu đang có, còn lại phải nhập lại.
  - Đường dẫn file game trong file nhập không có trên máy này thì giữ đường dẫn hiện tại.
  - File JSON lạ, hỏng, từ bản mới hơn hoặc có đường dẫn ra ngoài thư mục manager (`..`, đường dẫn tuyệt đối) bị từ
    chối, không thay gì.
