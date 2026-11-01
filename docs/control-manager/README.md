# Control Manager

Quản lý nhiều tài khoản game trên HERO Emulator: lưu tài khoản, đăng nhập một tài khoản hoặc đăng nhập tất cả vào các slot của emulator. Thiết kế: [`DESIGN.md`](DESIGN.md). Danh mục tính năng mod (nguồn sự thật cho thẻ, key, hành vi và lộ trình): [`FEATURES.md`](FEATURES.md).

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
- Tài khoản lỗi hoặc mất kết nối chỉ tự đăng nhập lại khi bật ô **"Tự đăng nhập lại"** của tài khoản đó
  (`features/auto-login.md`: chờ server đông, đăng nhập lại sau khi rớt hoặc bảo trì, dừng khi sai mật khẩu/bị khoá).
  Không bật thì bấm **Đăng nhập** để thử lại.
- **Đi tới map…**: chọn map theo hành tinh/tên, đi theo đường ít map nhất, có thể bay bằng capsule
  (`features/auto-map.md`).
- Khi slot trống (trước khi nạp game và sau khi thoát), manager xoá tài khoản/mật khẩu game lưu trong RMS của slot đó (`vjacc`, `vjpass`, `vjuserAo*`), để slot dùng lại không tự đăng nhập tài khoản cũ.
- Proxy của tài khoản không còn hoặc đang tắt thì báo lỗi, không đăng nhập bằng IP máy thay thế.

## Dữ liệu

`~/.microemulator/manager/` (`Config.getConfigPath()/manager`): `accounts.properties`, `settings.properties`. Thư mục quyền `0700`, file `0600`, mật khẩu lưu dạng văn bản rõ (giống RMS của game). Nằm ngoài repo.

## Code

Hai phần chạy ở hai classloader khác nhau, nên tách gốc package: manager (`dev.taipt.manager.*`, classloader của ứng dụng) và hook trong game (`nro.hook.*`, classloader của slot). Mỗi phần chia theo domain; giao diện là một package riêng.

**Manager — `src/manager/` (`:manager`), test: `./gradlew :manager:test`**

| Package | Lớp | Việc |
|---|---|---|
| `dev.taipt.manager` | `Launcher`, `ManagerLog`, `Settings` | khởi động emulator rồi gắn manager; nhật ký; cài đặt chung |
| `dev.taipt.manager.account` | `Account` | tài khoản |
| `dev.taipt.manager.slot` | `SlotController`, `SlotInfo`, `GameLink`, `AccountSession`, `LoginTarget`, `LoginOrchestrator` | theo dõi slot, đăng nhập, áp nhóm mod, cảnh báo; reflection tới hook |
| `dev.taipt.manager.mod` | `ModCatalog`, `ModProfile`, `ModStatus` | danh mục tính năng và thẻ, nhóm mod, trạng thái khớp/lệch |
| `dev.taipt.manager.store` | `ManagerStore`, `ModRms` | lưu tài khoản / cài đặt / nhóm (file 0600); chép cài đặt mod giữa slot và tài khoản |
| `dev.taipt.manager.ui` | `ManagerWindow`, `ModGroupsPanel`, `FeatureCards`, `AccountDialog`, `SettingsDialog`, `WrapLayout` | giao diện Swing |

Phụ thuộc một chiều: `ui` → `slot`, `mod`, `store`, `account`; `slot` → `mod`, `store`, `account`; `store` → `mod`, `account`.

**Hook trong game — `src/dragonboy252/manager/` (thêm vào source set của `:game`, regen không đụng), test: `./gradlew :game:test`**

| Package | Lớp | Việc |
|---|---|---|
| `nro` | `ManagerHook` | điểm vào duy nhất: các dòng được chèn vào code sinh ra và reflection của manager gọi tới đây; hàng đợi lệnh, snapshot, guard |
| `nro.hook.control` | `ModControl`, `ModFlags` | `ModControl` chuyển get/set theo key tới domain sở hữu key; `ModFlags` giữ các key gắn thẳng với cờ của mod gốc |
| `nro.hook.core` | `Body`, `EventBus`, `Scheduler`, `Clock`, `Travel`, `ZoneKeeper`, `Values` | dùng chung: chủ giữ thân (thay TripLock), sự kiện từ luồng mạng, hẹn giờ, đi map, đổi khu, đọc/ghi giá trị key |
| `nro.hook.farm` | `FarmEngine`, `FarmPlanner` | Tàn sát v2 |
| `nro.hook.item` | `BuffScheduler`, `BuffTimer`, `ItemGuard`, `SellTrip`, `DropQueue` | item buff, chốt chặn đồ, bán / vứt |
| `nro.hook.supply` | `BeanKeeper`, `TdltKeeper` | đậu thần, TDLT |
| `nro.hook.pet` | `PetKeeper` | đệ tử |
| `nro.hook.combat` | `TargetKeeper`, `Reviver` | tự đánh / mục tiêu, hồi sinh bằng ngọc |

Không đặt hook trong `org.microemu.*`, `emu.*`, `javax.*`: classloader của slot chuyển các package đó lên classloader cha, nơi không có class của game.

**Chỗ sửa code sinh ra** (`tools/manager/apply_hooks.py` chèn lại sau regen, chạy hai lần vẫn an toàn): `GameCanvas.update` → `ManagerHook.tick()`, `GameCanvas.paint` → `ManagerHook.shouldPaint()`, `Char.addInfo` → `ManagerHook.onChat(...)`, `TaiptMod.update` → `ManagerHook.periodicRequests()`.
