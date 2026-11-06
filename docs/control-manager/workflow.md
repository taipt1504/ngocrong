# Quy trình build, test và release một tính năng mod

Quy trình chốt sau đợt audit 2026-11-07 (`audit-2026-11-07.md`). Áp dụng cho mọi việc thêm, sửa hoặc xoá tính năng
mod: thẻ trong Control Manager, hook trong game, sửa client.

## 0. Trước khi viết code

1. **Viết DoD**: một câu nói kết quả người chơi thấy được và kiểm được. Ví dụ: "Chết khi đang luyện tập thì 2 s sau
   gửi hồi sinh, sống lại tại chỗ; hết ngọc thì về nhà". Ghi DoD vào:
   - bảng thẻ trong audit hoặc `FEATURES.md`;
   - đầu kịch bản E2E (mục 3);
   - javadoc của lớp chính.
2. **Kiểm nguyên tắc mod** (`MODS.md` mục 0, `CLAUDE.md`):
   - một việc một setting;
   - chiến lược do mod tự làm;
   - không gói tin tự chế;
   - không menu mod trong game;
   - bật tính năng là đã xác nhận (mục 0.7).
3. **Tìm chỗ dùng lại trước khi viết mới.** Ví dụ:
   - skill: `SkillBook` (danh sách theo hành tinh), `SkillPick` (luật và chiến lược chọn);
   - thân nhân vật: `Body` (ai giữ thân), `GoBackTask.tripAllowed` (thân rảnh cho một chuyến đi);
   - di chuyển: `Travel`, `MoveCore`, `ZoneCore`;
   - đồ: `ItemCore`, `ItemGuard`;
   - đọc giá trị setting: `Values`.

   Không chép một điều kiện hay bộ chọn thứ hai.

## 1. Code

- **Hook** (`src/dragonboy252/manager/nro/hook`):
  - class version 49, không lambda (dùng lớp vô danh), `Vector`/`Hashtable`;
  - chỉ chạy trên luồng game;
  - mỗi key nằm ở `KEYS` của lớp sở hữu và được `ModControl` chuyển tới.
- **Quyết định viết thành hàm thuần** (tham số vào, kết quả ra, không đọc trạng thái game), để unit test được. Mẫu:
  `FarmPlanner`, `KillShot`, `DeadHome.reviveNow`, `BeanKeeper.givable`.
- **Sửa client** (`src/dragonboy252/java/nro`):
  - Nếu chỉ chèn một lời gọi hook thì thêm vào `tools/manager/apply_hooks.py`; `ApplyHooksTest` sẽ bắt nếu thiếu.
  - Nếu là sửa hành vi thì chạy `tools/decompile/save_patches.sh` trong một worktree của HEAD sau khi commit (mục
    4.3).
- **Manager** (`src/manager/java`, Java 8):
  - thẻ và key thêm trong `ModCatalog` (component, feature, `STOP_KEYS` nếu tính năng làm nhân vật hành động);
  - key bỏ đi thì thêm vào `ManagerStore.REMOVED`, để nhóm cũ tự bỏ;
  - tài liệu cho người dùng ở `docs/release/HUONG-DAN.md`.

## 2. Test (bắt buộc cho mỗi thẻ)

| Tầng | Ở đâu | Kiểm cái gì |
|---|---|---|
| Unit | `src/dragonboy252/manager-test`, `src/manager/test` | Bảng quyết định của các hàm thuần. Tên test đọc như DoD |
| Integration chung | `CatalogIntegrationTest` | Mọi key của catalog: set rồi get đúng giá trị; hook biết đúng bộ key; key Dừng tất cả khớp hai bên |
| Integration riêng | test của lớp, cộng test nguồn (như `StockAutoSkillTest`) | Đường riêng: lời gọi hook trong client, snapshot, cảnh báo của manager |
| E2E thật | `tools/bench/e2e/scenarios/<thẻ>.e2e` | Client mod thật, tài khoản thật, tín hiệu pass trong log |

Lệnh:
- `./gradlew -q build`: build và chạy toàn bộ unit và integration test. Phải xanh trước mỗi commit.
- `./gradlew -q :game:jacocoTestReport`: line coverage của hook, ở `src/dragonboy252/build/reports/jacoco/test/html`.
  Dùng để tìm chỗ chưa test; mục tiêu tính theo thẻ, không theo dòng.

Một thẻ chỉ tính là **đã phủ** khi có đủ: DoD, unit, integration và một kịch bản E2E pass gần nhất. Mục tiêu là ≥ 98 %
số thẻ, nên 43/43 thẻ đều phải đủ.

## 3. E2E thật

Một kịch bản `tools/bench/e2e/scenarios/<thẻ>.e2e`:

```
# DoD: <kết quả mong đợi>
#card <component id>
#block <khối tài khoản trong docs/account.md>
#group <Tên nhóm> key=value,key=value
#expect <regex: tín hiệu pass>
#expectn <N> <regex: tín hiệu phải có ít nhất N lần>
#forbid <regex: không được xuất hiện>
<các bước Driver: addfile|Acc|{cred}|{server}, assign, login, waitgame, goto, bench, act, peek, watchskill, skill, dump, logout>
```

Chạy:
- `python3 -I tools/bench/e2e/e2e.py tools/bench/e2e/scenarios/<thẻ>.e2e [--block N] [--keep]`.
- Có thể chạy nhiều kịch bản trong một lệnh.
- Kết quả in PASS/FAIL theo từng tín hiệu và ghi thêm vào `build/e2e/results.tsv`. File này không có tên tài khoản
  hay tên nhân vật.

Tín hiệu thường dùng:
- dòng trace của hook: `[ftrace]` (Tàn sát), `[deadhome]`, `[bean]`, `[diag]`;
- Nhật ký manager: `WARN Acc: …`, `OK Acc: vào game`;
- `[bench]` mỗi 10 s: map, khu, số lần đổi khu;
- `[dump]` snapshot: `buff`, `stats`;
- `[driver] peek me.<field>` / `pet.<field>` / `Lớp#field`;
- `[driver] watch` (skill đang chọn, khỉ, hợp thể).

Quy tắc khi chạy:
- **Tài khoản:** chỉ các khối trong `docs/account.md`. Mọi khối trong file đều được dùng (người dùng chốt
  2026-11-07); tài khoản nào người dùng đang chơi thì đã bỏ ra khỏi file. Đăng nhập một tài khoản đang chạy ở máy khác
  sẽ đá cả hai phiên (`auto-login.md` mục 8).
- **Thông tin đăng nhập:** chỉ đọc bằng `e2e.py` (file 0600, xoá sau mỗi lượt). Không in ra, không ghi vào log, commit
  hay tài liệu. Khi đọc `docs/account.md` thì dùng `/usr/bin/grep` hoặc Python; lệnh `grep` qua hook rtk từng in cả
  file ra.
- **Tài nguyên:** được tiêu đậu, 1–2 ngọc mỗi lượt, 1 TDLT, capsule, item cần cho thẻ, và mua 1–2 item để test (bùa)
  (người dùng chốt 2026-11-07). Không giao dịch, không bán.
- **Log** có tên nhân vật: chỉ giữ khi cần đọc (`--keep`), đọc xong thì xoá.
- **Thẻ cần sự kiện ngoài ý muốn:**
  - boss: test trên boss của nhiệm vụ hiện tại của tài khoản;
  - bị người đánh: chạy dài và chờ (pass khi sự việc xảy ra);
  - không có thì dùng gói tin ghi lại từ lượt thật để chạy lại.

## 4. Trước khi commit và release

1. `./gradlew -q build` xanh.
2. E2E của các thẻ bị đụng tới đều pass, kèm thẻ Tàn sát nếu đụng tới combat hoặc di chuyển.
3. Nếu có sửa client (`src/dragonboy252/java`), sau khi commit:
   - `git worktree add --detach /tmp/wt HEAD`;
   - `cd /tmp/wt && PATH=/usr/bin:$PATH bash tools/decompile/save_patches.sh`;
   - chép `tools/decompile/patches/*.patch` về repo, rồi commit;
   - `bash tools/decompile/check_regen.sh` phải in "regen reproduces HEAD".
4. Commit message nói hành vi và số đo, theo kiểu của repo. Không đưa tên tài khoản hay tên nhân vật vào.
5. **Release chỉ khi người dùng đồng ý:**
   - sửa phiên bản ở `build.gradle` và `docs/release/HUONG-DAN.md`;
   - `./gradlew -q build releaseZip`;
   - commit "Release 1.0.0-beta.N";
   - push `main`, tạo và push tag `v1.0.0-beta.N`;
   - `gh release create … --prerelease` kèm zip và ghi chú (thay đổi, lưu ý, cài, giới hạn đã biết);
   - kiểm tag trỏ đúng HEAD và asset đã "uploaded".
6. Báo người dùng: đã làm gì, đo được gì, cái gì chưa kiểm, commit nào chưa phát hành.
