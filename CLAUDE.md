# nro-mod

Client Ngọc Rồng Online (decompiled J2ME, `src/dragonboy252/java`), emulator (`src/taipt-emulator`), hook trong game
(`src/dragonboy252/manager`) và Control Manager (`src/manager`).

## Nguyên tắc mod (người dùng chốt 2026-10-25, chi tiết: docs/control-manager/MODS.md mục 0)

Mod game là thay đổi và tối ưu thuật toán, giải thuật, cách implement ở phía client để tăng hiệu quả, bớt thao tác
và đẩy nhanh tiến trình chơi của người chơi.


1. Được sửa thẳng code client game để đổi tính năng mặc định, miễn giúp người chơi tốt hơn; không chỉ hook trong
   Control Manager. Không làm gói tin tự chế, không gửi dữ liệu ra ngoài.
2. Setting là tính năng chung mà người chơi thật sự chọn. Chiến lược tối ưu (ra đòn nhanh, phản ứng hồi sinh, đứng
   sẵn, bỏ animation...) do mod tự làm, không thành setting.
3. Mod tự nhận biết hoàn cảnh (ví dụ có TDLT thì dịch chuyển; không có thì đi bộ như client gốc để không lộ mod).
4. Một việc, một setting (ví dụ chỉ một "Đóng băng quái").
5. Đo theo kết quả người chơi muốn (Tàn sát: nhiều quái, nhiều tiềm năng nhất), có benchmark trước khi chốt.
6. Không có menu mod trong game: mọi tính năng chỉ chỉnh từ Control Manager (key trong `ModCatalog` + hook
   `ModControl`); tính năng cũ có bản thay thì xoá (MODS.md mục 0.6).
7. Lõi Tàn sát: đánh chết quái rồi mới đổi mục tiêu; giảm tối đa trễ client tới lúc server chấp nhận gói đánh; quái
   chết thì bỏ ngay, không gửi gói vào quái chết; toạ độ đứng để đổi mục tiêu nhanh nhất (MODS.md mục 0).
8. Bật tính năng là đã xác nhận: thao tác game có hộp xác nhận (vứt đồ, hồi sinh bằng ngọc...) khi thành tính năng mod
   thì mod tự bấm "Có", không hỏi lại trong game; tính năng mới loại này cũng không có hộp hỏi khi bật trong manager
   (MODS.md mục 0.7).

## Làm việc

- Graph codebase (understand-anything): `.understand-anything/knowledge-graph.json` (1 180 nút, 3 070 cạnh, 12 tầng, tour
  15 bước; 405 file của client game, hook, manager, `tools/`, `docs/`, bỏ emulator và `decompiled/`). Xem bằng
  `/understand-dashboard`; cập nhật bằng `/understand` (chỉ phân tích lại file đổi). Bộ công cụ mod:
  `docs/modding/toolkit.md`.

- Build: `./gradlew -q build` → `build/libs/{game,manager,emulator}.jar`. Test: `./gradlew -q test`.
- Code hook: class version 49, không lambda, dùng `Vector`/`Hashtable`. Manager: Java 8.
- `docs/account.md` là tài khoản test, không commit, không đưa tên tài khoản, mật khẩu, tên nhân vật vào commit/doc.
- Push lên `origin` chỉ khi người dùng đồng ý.
