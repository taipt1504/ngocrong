# Control Manager

Quản lý nhiều tài khoản game trên HERO Emulator: lưu tài khoản, đăng nhập một tài khoản hoặc đăng nhập tất cả vào các slot của emulator. Thiết kế: [`DESIGN.md`](DESIGN.md).

## Chạy

```bash
./gradlew runManager                                   # build từ source rồi chạy
java -jar build/libs/manager.jar build/libs/game.jar   # jar đã build (manager.jar cần emulator.jar cùng thư mục)
```

- Emulator mở như bình thường, kèm cửa sổ **Control Manager** và menu **Control Manager → Mở Control Manager** để mở lại.
- File game truyền vào dòng lệnh không được nạp sẵn vào slot 1 như emulator thường; manager nạp nó vào slot khi một tài khoản đăng nhập. Đổi file game trong **Cài đặt**.
- `java -jar build/libs/emulator.jar …` vẫn chạy emulator gốc, không có manager.

## Dùng

- **Thêm tài khoản**: tên gợi nhớ, tài khoản, mật khẩu, server (theo tên), slot ưu tiên, proxy (proxy đã khai trong menu `HERO → Proxy`), ghi chú. Nhấp đúp một dòng để sửa; chuột phải để mở menu.
- **Đăng nhập**: chọn một dòng rồi bấm **Đăng nhập**. Manager chọn slot (slot ưu tiên nếu trống, không thì slot trống đầu tiên, hết thì mở thêm tab, tối đa 10), gán proxy, nạp game rồi đăng nhập như người chơi bấm trên màn chọn server.
- **Đăng nhập tất cả**: các tài khoản đã tích, hoặc tất cả nếu chưa tích dòng nào. Từng tài khoản một, giãn cách theo cài đặt (mặc định 10 s), mặc định dừng khi một tài khoản lỗi. Có cảnh báo khi nhiều tài khoản dùng chung IP máy.
- **Thoát**: đóng slot của tài khoản.

Hành vi cần biết:
- Slot mới chưa có dữ liệu game sẽ tự bấm "Tải dữ liệu" một lần, như cài game lần đầu.
- Tài khoản lỗi hoặc mất kết nối **không** được tự đăng nhập lại. Bấm **Đăng nhập** để thử lại.
- Khi slot trống (trước khi nạp game và sau khi thoát), manager xoá tài khoản/mật khẩu game lưu trong RMS của slot đó (`vjacc`, `vjpass`, `vjuserAo*`), để slot dùng lại không tự đăng nhập tài khoản cũ.
- Proxy của tài khoản không còn hoặc đang tắt thì báo lỗi, không đăng nhập bằng IP máy thay thế.

## Dữ liệu

`~/.microemulator/manager/` (`Config.getConfigPath()/manager`): `accounts.properties`, `settings.properties`. Thư mục quyền `0700`, file `0600`, mật khẩu lưu dạng văn bản rõ (giống RMS của game). Nằm ngoài repo.

## Code

| Ở đâu | Gì |
|---|---|
| `src/manager/` (`:manager`) | `Launcher`, `ManagerWindow` và các hộp thoại, `SlotController` (theo dõi slot, máy trạng thái đăng nhập), `LoginOrchestrator` (đăng nhập tất cả), `AccountStore`, `GameLink` (reflection tới hook). Test: `./gradlew :manager:test`. |
| `src/dragonboy250/manager/nro/ManagerHook.java` | Hook phía game: hàng đợi lệnh và snapshot trạng thái, chạy trên luồng game. |
| `src/dragonboy250/java/nro/GameCanvas.java` | Một dòng `ManagerHook.tick();` ở đầu `update()`. Regen game chèn lại dòng này qua `tools/manager/apply_hooks.py`. |
