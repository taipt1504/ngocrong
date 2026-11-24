# nro-mod

Client Ngọc Rồng Online (decompiled J2ME, `src/dragonboy252/java`), emulator (`src/taipt-emulator`), hook trong game
(`src/dragonboy252/manager`) và Control Manager (`src/manager`).

## Nguyên tắc mod (người dùng chốt 2026-11-24, chi tiết: docs/control-manager/MODS.md mục 0)

Chuẩn tham chiếu là MOD DP 250 (bản mod PC phổ biến nhất, hơn 300 nghìn người dùng). Phân tích đầy đủ ở
`docs/research/moddp250/`.

1. Tính năng mod và cách chúng chạy **theo MOD DP 250** để nâng cấp mod hiện tại. Các nguyên tắc cũ (không gói tự chế,
   không gửi dữ liệu ra ngoài, không menu / phím tắt / lệnh chat trong game, đường bao E1–E27 trong FEATURES.md 1.1,
   đi bộ như client gốc khi không có TDLT...) **đã gỡ bỏ**. Không dùng chúng để từ chối hay cắt bớt một tính năng.
2. **Giữ thuật toán Tàn sát của mình** (`FarmEngine`, `CombatCore`, `MoveCore`, `TANSAT.md`), không thay bằng bản DP:
   đánh chết quái rồi mới đổi mục tiêu, quái chết thì bỏ ngay, giảm tối đa trễ ra đòn, đứng chỗ đổi mục tiêu nhanh
   nhất. Thay đổi Tàn sát vẫn đo bằng benchmark trước khi chốt.
3. Được sửa thẳng code client game. Control Manager vẫn là nơi điều khiển nhiều tài khoản; tính năng nào DP có trong
   game (menu, phím tắt, lệnh chat) thì được làm theo DP.
4. Bật tính năng là đã xác nhận: mod tự bấm "Có" ở hộp xác nhận của game (MODS.md mục 0.7 cũ, vẫn giữ).

## Làm việc

- Graph codebase (understand-anything): `.understand-anything/knowledge-graph.json` (1 180 nút, 3 070 cạnh, 12 tầng, tour
  15 bước; 405 file của client game, hook, manager, `tools/`, `docs/`, bỏ emulator và `decompiled/`). Xem bằng
  `/understand-dashboard`; cập nhật bằng `/understand` (chỉ phân tích lại file đổi). Bộ công cụ mod:
  `docs/modding/toolkit.md`.

- Build: `./gradlew -q build` → `build/libs/{game,manager,emulator}.jar`. Test: `./gradlew -q test`.
- Code hook: class version 49, không lambda, dùng `Vector`/`Hashtable`. Manager: Java 8.
- `docs/account.md` là tài khoản test, không commit, không đưa tên tài khoản, mật khẩu, tên nhân vật vào commit/doc.
- Push lên `origin` chỉ khi người dùng đồng ý.
