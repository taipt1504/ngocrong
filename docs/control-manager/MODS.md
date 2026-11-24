# Control Manager: tính năng mod theo nhóm tài khoản (thiết kế)

Trạng thái: **đang implement.** Bổ sung cho [`DESIGN.md`](DESIGN.md).

Đã có: nhóm mod và áp theo nhóm, giao diện theo thẻ tính năng (mục 6), lưu cài đặt mod theo tài khoản (4.3), lịch dùng item buff (4.4), sửa hook (2.8), guard (2.5), bỏ gói định kỳ ẩn, Tàn sát v2 ([`TANSAT.md`](TANSAT.md)), đổi khu kiểu người chơi (`ZoneKeeper`), cảnh báo (captcha, thể lực, người lạ, boss), hồi sinh bằng ngọc có giới hạn, bán / vứt đồ với `ItemGuard`, TDLT (dùng và mua có giới hạn), đậu thần (ăn, thu hoạch, xin, cho), đệ tử (trạng thái, đánh khi đệ gọi, giữ hợp thể Porata, dừng khi đệ đủ sức mạnh), tự đánh / khoá mục tiêu / đổi mục tiêu theo tên, vẽ thưa cho slot ẩn, đi tới map.
Chưa làm: Xmap viết lại (đang dùng bộ dò đường của mod qua `Travel`, có kiểm tra không có đường và giới hạn thời gian), khoá người (F72), Kaioken đệ viết lại, nhận dạng client.
Chưa chạy thật (sẽ tiêu ngọc, bán/vứt đồ hoặc cần điều kiện chưa có trên tài khoản test): bán, vứt, mua TDLT, hồi sinh bằng ngọc, đậu thần, đệ tử.

Bằng chứng (đọc từ source, kèm `file:line`): [`research/f01-f22.md`](research/f01-f22.md), [`research/f23-f47.md`](research/f23-f47.md), [`research/f48-f73-infra.md`](research/f48-f73-infra.md). Mã `F..` theo [`docs/research/mod-features.md`](../research/mod-features.md).

## 0. Nguyên tắc mod (người dùng chốt 2026-11-24, thay bản 2026-10-25)

1. **Chuẩn tham chiếu là MOD DP 250** v2.5.0 (hơn 300 nghìn người dùng). Tính năng và cách chạy của mod này theo DP
   (`docs/research/moddp250/`, lộ trình ở `06-so-sanh-va-lo-trinh.md`).
2. **Gỡ bỏ các nguyên tắc cũ** dưới đây (mục "Bản cũ 2026-10-25") và đường bao an toàn E1–E27 (`FEATURES.md` 1.1):
   không gói tự chế, không gửi dữ liệu ra ngoài, không menu / phím tắt / lệnh chat trong game, đi bộ như client gốc khi
   không có TDLT, nhịp gói theo client gốc... Chúng không còn là lý do để từ chối, cắt bớt hay đổi một tính năng của DP.
3. **Giữ thuật toán Tàn sát của mình** (người dùng 2026-11-24: "tương đối tốt"): `FarmEngine`, `CombatCore`,
   `MoveCore` và lõi Tàn sát bên dưới. Các luật E1–E10 vẫn đúng **bên trong Tàn sát** như một phần thuật toán của nó,
   không còn là luật chung. Thay đổi Tàn sát vẫn có benchmark trước khi chốt.
4. **Bật tính năng là đã xác nhận** (mục 7 cũ) vẫn giữ.
5. Control Manager vẫn là nơi điều khiển nhiều tài khoản. Phần DP làm trong game (menu, phím tắt, lệnh chat) được làm
   theo DP khi cần.

### Bản cũ 2026-10-25 (đã gỡ, giữ để tra lịch sử; trừ lõi Tàn sát và mục 7)

Dùng để audit và để xây mọi mod. Mod game là thay đổi và tối ưu thuật toán, giải thuật, cách implement ở phía client
để tăng hiệu quả, bớt thao tác và đẩy nhanh tiến trình chơi của người chơi.

1. **Được sửa code client game.** Mod không chỉ là hook trong Control Manager: được sửa thẳng source client
   (`src/dragonboy252/java/nro/...`) để đổi tính năng mặc định của game, miễn là giúp người chơi tốt hơn.
   - Ví dụ đã làm: `dbq` cho quái đứng yên trong `Mob.update`; tắt Nagle và ghi mỗi gói một lần trong `mSocket` và
     `Session_ME`; sửa `GameScr.isMeCanAttackMob`.
   - Vẫn không làm: gói tin tự chế (gói server chưa bao giờ nhận từ client gốc), gửi thông tin ra ngoài, và những
     giới hạn tài khoản người dùng đã đặt.
2. **Setting là tính năng chung, không phải mẹo cho một tình huống.** Chỉ đưa ra setting những gì người chơi thật sự
   chọn: bật hay tắt, chọn gì, ở đâu.
   - Chiến lược để đạt kết quả tốt nhất (ra đòn nhanh, phản ứng khi quái hồi sinh, đứng sẵn chỗ quái sắp hồi sinh, bỏ
     animation...) do mod tự làm, không phải setting.
3. **Mod tự nhận biết hoàn cảnh** thay vì hỏi người dùng.
   - Ví dụ: có TDLT thì dịch chuyển và gửi đòn ngay.
   - Không có TDLT thì đi bộ và ra đòn như client gốc, để không lộ là client mod.
4. **Một việc, một setting.** Ví dụ chỉ có một "Đóng băng quái": bật thì mọi quái đứng yên, mọi hành tinh, không cần
   skill.
5. **Đo theo kết quả người chơi muốn.** Với Tàn sát là đánh được nhiều quái nhất và nhận nhiều tiềm năng nhất. Mọi thay
   đổi phải có số đo (benchmark xen kẽ cùng khu, `farm-strategy.md`).

**Lõi Tàn sát (người dùng chốt 2026-10-26):**

- Tàn sát giúp người chơi tự đánh quái: chọn quái trong map để đánh, up tiềm năng, sức mạnh, farm vàng, item từ quái;
  **phải đánh chết quái rồi mới chuyển mục tiêu mới** (không có "chạm một đòn rồi đổi").
- Giảm tối đa độ trễ phía client từ lúc quyết định ra đòn tới lúc gói đánh quái được server chấp nhận: bỏ animation
  skill và các chờ khác của client.
- Xử lý nhanh gói thông tin quái từ server: quái đã chết thì không đánh, không gửi gói đánh nữa, chuyển mục tiêu ngay.
- Tối ưu toạ độ nhân vật để chuyển mục tiêu nhanh nhất.

Tàn sát v2 theo nguyên tắc này chỉ còn các setting: `farm` (bật), `farmhop` (tự đổi khu), `farmrest` (nghỉ khi máu thấp, mặc định tắt), `farmmobs` (chọn quái),
`farmsuper` (siêu quái), `dbq` (đóng băng quái), `farmskill0..2` (skill theo hành tinh), `kts` (bán kính).

6. **Không còn menu mod trong game** (người dùng chốt 2026-10-25). Mọi tính năng mod chỉ bật, tắt và chỉnh từ Control
   Manager; tính năng cũ đã có bản thay thế thì xoá khỏi source.
   - Đã xoá khỏi client: menu mod (phím `m`, nút Menu), phím tắt và nút C/B/Z/J/K/L/G/S/X, lệnh chat (mọi dòng chat giờ
     đi lên server như client gốc), ô nhập setting, các form thiết lập, mục "danh sách nhặt / auto skill" trong bảng đồ và
     skill, menu Xmap, nút Auto ở danh sách khu và ở vòng quay ngọc rồng, chạm vào bảng boss / danh sách người.
   - Đã xoá vì có bản thay: Tàn sát cũ và auto skill (`FarmEngine`), đậu (`BeanKeeper`), TDLT (`TdltKeeper`), bán / vứt
     đồ (`SellTrip`, `DropQueue`), buff item và Porata (`BuffScheduler`, `PetKeeper`), thoát khi đệ đủ sức mạnh
     (`petgoalm`), tự đánh gói tự dựng và đổi mục tiêu (`TargetKeeper`), tự đăng nhập, kiểm lag, hẹn giờ bật / tắt (manager
     đăng nhập và giữ phiên), vào khu khi trống (`ZoneKeeper`).
   - Đưa sang manager (key mới, hook `nro.hook.control.ModOptions`): boss (`bossnames`, `bosshp`, `bosszone`,
     `bossmode`, `bossnotice`), Kaioken (`kokmode`, `koktarget`, `kokmove`, `kokmobs` theo loại quái), nhặt đồ
     (`pickmode`, `pickmove`, `pickids`, `nopickids`), TTNL (`ttnlmode`, `ttnlpct`), hồi máu Namek (`ahsnm`,
     `ahsnmmode`, `ahsnmpct`), cờ chống PK (`cflag`), auto chat (`atc`, `atcmode`, `atctext`, `atcdelay`), đi theo nhân vật
     (`gsm`, `gsmname`), ẩn người / hiệu ứng TDHS (`annguoi`, `tdhs`), đánh khi đệ gọi theo sư phụ / đệ (`petcallhit`),
     khoá vị trí (`kvt`), nền (`bg`, `bgpath`, `bgcolor`), dùng item theo danh sách (`itemlist`), nghỉ giữa bước đi map
     (`xmapdelay`). Các key này không lưu RMS: manager là nơi giữ giá trị.
   - Thao tác một lần (nút **Thao tác…** trên thanh công cụ, lệnh hook `act`, `nro.hook.control.Actions`): dùng capsule,
     dùng bông tai, đổi khu, cộng tiềm năng (hỏi xác nhận), dừng cộng tiềm năng. Đi tới map vẫn là **Đi tới map…**.
   - Làm ở phía manager: lịch tắt / bật theo giờ Việt Nam (`onoff`, `offat`, `onat`; thoát khi tới giờ, tự đăng nhập lại
     khi hết giờ, thoát bằng tay thì không), về lại khu cũ sau khi mất kết nối (`sz`, sau khi `walkBack` về tới map cũ,
     tối đa 3 lần xin khu). Hook chỉ nhận và trả lại các key này.
   - Kiểm lag (`checklag`, hook): 60 s không lên tiềm năng thì ngắt kết nối để manager tự đăng nhập lại, như bản mod.
   - Thao tác thêm: đi bộ tới toạ độ (`act move x,y`, bản mod `sm`/`mv`), tới mục tiêu đang chọn trong cửa sổ game
     (`act focus`, bản mod `g`), xem toạ độ (snapshot `pos`, bản mod `xy`).
   - Bỏ hẳn: hẹn giờ theo thông báo bảo trì (manager đã tự chờ và thử lại khi bảo trì).
   - Lệnh chat cũ (`ts`, `xmap`...) gõ trong game giờ là chat công khai lên server.
7. **Bật tính năng là đã xác nhận** (người dùng chốt 2026-11-06). Một thao tác của game có hộp xác nhận (vứt đồ, hồi
   sinh bằng ngọc...) khi chuyển thành tính năng mod thì mod tự trả lời "Có" như người chơi bấm, không hỏi lại trong
   game: người chơi bật tính năng nghĩa là luôn đồng ý dùng. Control Manager cũng không hỏi khi bật: không còn tính năng
   bậc `SPENDS` (`drop`, `chodau`, `hoisinh` chuyển sang `CONSUMES`, 2026-11-06), hộp "Tiêu ngọc" không còn hiện. Hộp
   "Ngoài cơ chế game" (mục 2.9) vẫn giữ. Ví dụ: `DropQueue` tự xác nhận lời hỏi vứt
   đồ của server; `hoisinh` gửi "Hồi sinh ngay (1 ngọc)" thẳng như nút của menu chết và bật không có hộp "Tiêu ngọc".
   Giới hạn an toàn của tính năng (số lần, giữ lại tài nguyên) vẫn giữ trong mod.

## 1. Mục tiêu

- Bật/tắt và chỉnh tham số tính năng mod của **nhiều tài khoản cùng lúc**, theo nhóm. Ví dụ có 6 tài khoản: 2 tài khoản dùng nhóm "Dò capsule" (tàn sát + nhặt + `amd` dùng Máy dò Capsule kì bí, để quái rơi Viên Capsule kì bí; **không** mở capsule), 4 tài khoản dùng nhóm "Farm" (tàn sát + nhặt + auto skill).
- Đổi nhóm của tài khoản, hoặc sửa nhóm, có hiệu lực ngay với các tài khoản đang trong game.
- Manager là nơi giữ cấu hình; không phải vào từng cửa sổ game gõ lệnh chat.

Ngoài phạm vi bản này: lệnh một lần (Xmap tới map X, cộng tiềm năng, ...), lịch bật/tắt theo giờ, tính năng mod mới. Khung dưới đây để sẵn chỗ cho chúng.

## 2. Những điều tra được quyết định thiết kế

1. **Mỗi lần đăng nhập là một bản game mới.** `SlotController.doLogin` luôn `loadGame` vào slot trống, `loadGame` tạo `MIDletClassLoader` mới (`EmulatorSlotPanel.java:927`), nên mọi biến static của mod về mặc định. Thứ duy nhất đi theo slot là **RMS của slot**. Vì vậy không cần "reset trạng thái khi đổi tài khoản"; chỉ cần quản lý RMS.
2. **Hầu hết công tắc là toggle và không lưu.** `ts`, `ats`, `cskb`, `amd`, ... mỗi lần gọi là đảo trạng thái; tắt game là mất. Muốn đặt giá trị chắc chắn phải *đọc rồi mới đổi*, và phải áp lại sau mỗi lần đăng nhập.
3. **Toggle có điều kiện không tắt được khi thiếu điều kiện.** `cskb` cần item 380 trong túi, `amd` cần 379, `ahs` cần ngọc...: handler kiểm tra cả khi tắt (`TaiptMod.java:428-445`). Bật thì đi qua handler (giữ nguyên kiểm tra); tắt thì ghi thẳng field.
4. **Một số tính năng tự tắt** theo thiết kế: `ts`/`ats` khi danh sách skill rỗng, `akn` khi danh sách mục tiêu rỗng, `cskb`/`amd` khi hết item. Manager không tự bật lại.
5. **Một số tính năng tranh quyền với manager** và phải luôn tắt trên slot do manager mở:
   - `alogin` (F65) tự bấm "Chơi TK";
   - `checklag` (F66) gọi `resetToLogin`;
   - `out` (F30) gọi `TaiptMidlet.exit()` → vòng lặp game dừng, hook không chạy nữa;
   - Firebase (F64) chạy lệnh chat từ thread khác mỗi 5 s (đã xoá khỏi source, `docs/security/AUDIT.md` G2);
   - Auto On-Off (F67) chỉ có tác dụng khi `alogin` bật.
6. **Cài đặt được lưu là của slot, không của tài khoản.** Các form lưu vào `Setup_*` và `vj*` trong `slot_N/suite-*/`. Đọc một lần lúc khởi động (`research/f48-f73-infra.md` B1). Tài khoản B vào slot vừa dùng cho A sẽ nhận cài đặt của A (danh sách skill, danh sách nhặt, cấu hình tàn sát...).
7. **Danh sách skill theo template id, khác nhau theo hành tinh.** Không đặt được một danh sách skill cho nhóm có cả Trái Đất, Namek, Xayda. Nó thuộc về tài khoản, không thuộc nhóm.
8. **Hook hiện tại có ba chỗ cần sửa trước:**
   - đếm thời gian bằng tick (`CONNECTED_TICKS`, `SNAPSHOT_EVERY`), trong khi `td` (F59) đổi độ dài tick → chuyển sang `System.currentTimeMillis()`;
   - một lệnh lỗi làm `tick()` xoá cả hàng đợi → mỗi lệnh một `try`;
   - handler item dùng túi đồ không kiểm null → lệnh mod chỉ chạy khi `IN_GAME` và túi đã có.

9. **Nguyên tắc (bạn đã chốt): hỗ trợ tối đa theo cơ chế game; dùng ngoài cơ chế là lựa chọn của người dùng.**
   - Mỗi tính năng ghi rõ **điều kiện cơ chế game**: khi nào game gốc cũng cho làm việc đó. Ví dụ dịch chuyển **tới quái** hợp cơ chế khi TDLT đang hiệu lực (khi đó client gốc tự dịch chuyển tới quái, `TANSAT.md` §3); chạy nhanh hơn tốc server gửi thì ngoài cơ chế kể cả khi có TDLT (client gốc không đổi tốc khi có TDLT, `features/movement.md` §0.4); dùng item cần có item; hồi sinh bằng ngọc cần có ngọc.
   - Manager **không chặn** tính năng ngoài cơ chế. Hook tính điều kiện theo thời gian thực, manager hiện "Trong cơ chế game" / "Ngoài cơ chế game" ở từng tài khoản; bật ngoài cơ chế thì hỏi xác nhận một lần cho nhóm. Người dùng chịu trách nhiệm.
   - Chỉ loại khỏi manager những gì **hỏng kỹ thuật** khi chạy dưới manager (tranh quyền đăng nhập, làm dừng hook, cần trỏ mục tiêu bằng tay), không loại vì "rủi ro".
   - Mỗi tính năng được nghiên cứu riêng để ra cách làm tốt nhất theo cơ chế game (như [`TANSAT.md`](TANSAT.md) cho tàn sát), trước khi implement tính năng đó.

## 3. Mô hình

```
ModFeature (catalog, cố định trong code)
  key, nhãn, nhóm hiển thị, kiểu (bật/tắt | số | lựa chọn), giới hạn,
  điều kiện cơ chế game (vd "TDLT hiệu lực", "có item 379", "luôn", "không bao giờ"),
  mức (an toàn | tiêu item | rủi ro), tự tắt?, phụ thuộc (vd tdlt cần gb)

ModProfile = "Nhóm mod" (người dùng tạo)
  id, tên
  values: key -> giá trị     // key không có trong map = "không quản lý"

Account
  ... (như cũ)
  profileId                  // 0 hoặc 1 nhóm
```

- Một tài khoản thuộc **tối đa một nhóm**. Nhóm = tập tài khoản cùng `profileId`. Ví dụ ở mục 1 là hai nhóm.
- Mỗi tính năng trong nhóm hoặc **không quản lý** (để nguyên như trong game) hoặc có **giá trị**. Tắt một tính năng = quản lý với giá trị "tắt".
- Chồng nhiều nhóm lên một tài khoản (vd "Cơ bản" + "Capsule") làm được sau này bằng cách gộp `values` theo thứ tự; bản đầu không làm.

Lưu: `manager/profiles.properties` (cùng thư mục, quyền như `accounts.properties`), `account.<i>.profile` thêm vào `accounts.properties`.

## 4. Kiến trúc

```
Manager                                         Game (mỗi slot)
─────────────────────────────────────────       ─────────────────────────────────────────
ModCatalog (key, kiểu, mức, thứ tự áp)          nro.ModControl
ProfileStore ── ModProfile                        get(key) / set(key, value) cho từng key
ModApplier                                         theo chiến lược của từng tính năng
  khi tài khoản IN_GAME, hoặc bấm "Áp dụng":     ManagerHook
    lệnh {"mod", k1, v1, k2, v2, ...}  ───────►    chỉ chạy lệnh mod khi IN_GAME và túi đã có
  đọc lại từ snapshot  ◄─────────────────────      snapshot: "mod.<key>" = giá trị hiện tại,
    → trạng thái: khớp / lệch / thiếu điều kiện               "modResult", "modKeys"
                                                    guard mỗi tick (slot do manager mở):
                                                    alogin, checklag, out tắt
```

### 4.1 Phía game: `nro.ModControl`

File mới trong `src/dragonboy252/manager/nro/` (regen không xoá). Mỗi key có `get` và `set` viết tay theo bảng ở `research/`:

| Chiến lược | Dùng cho | Ví dụ |
|---|---|---|
| Ghi field trực tiếp (+ lưu RMS nếu tính năng có lưu) | toggle không điều kiện, giá trị số, view/ẩn | `xdh`: `ReduceGraphics.enabled = v; Rms.saveRMSInt("reduceGraphic", ...)` |
| Đọc rồi gọi handler nếu khác | toggle có tác dụng phụ khi bật/tắt | `gb` tắt phải xoá map đã lưu; `kvt` bật ghi vị trí |
| Bật qua handler, tắt bằng ghi field | toggle có điều kiện (item, ngọc, hành tinh) | `amd`, `cskb`, `acn`... |
| Đặt danh sách/tham số trước, rồi mới bật, rồi đọc lại | tính năng tự tắt khi thiếu dữ liệu | `ats` trước `ts` |

- Mỗi `set` một `try` riêng; kết quả: `ok`, `need:<lý do>` (vd `need:item 379`), `err:<lỗi>`.
- Thứ tự áp trong một lệnh theo catalog: tham số và danh sách → công tắc phụ thuộc (`gb`) → công tắc chính.
- `snapshot` thêm `mod.<key>` cho mọi key hỗ trợ, `modResult` của lệnh gần nhất, và `modKeys` (danh sách key hook hỗ trợ). Manager so `modKeys` với catalog lần đầu một slot vào game và ghi nhật ký nếu lệch (hai nơi định nghĩa key: catalog ở manager, cài đặt ở game).

### 4.2 Phía manager

- `ModCatalog`: danh sách `ModFeature` (mục 5), thứ tự áp, kiểm tra giá trị.
- `ProfileStore`: đọc/ghi nhóm; test round-trip như `AccountStore`.
- `ModApplier` (trong vòng poll của `SlotController`):
  - tài khoản chuyển `IN_GAME` → gửi `{"mod", ...}` với giá trị của nhóm, một lần;
  - người dùng bấm "Áp dụng" hoặc lưu nhóm → gửi lại cho các thành viên đang `IN_GAME`;
  - sau khi gửi, so `mod.<key>` trong snapshot với giá trị nhóm → **trạng thái mod** của tài khoản:
    - `Khớp`;
    - `Thiếu điều kiện` (vd hết Máy dò) — từ `modResult`;
    - `Đã tự tắt` — key có cờ tự tắt và đã từng khớp;
    - `Đổi trong game` — các lệch khác.
  - Không tự áp lại khi lệch. Người dùng bấm "Áp dụng" nếu muốn.
- Không có gói nào gửi thêm ra server do việc áp cấu hình: chỉ đổi biến trong game. Tính năng được bật sau đó mới tự gửi gói như khi người chơi tự bật.

### 4.3 Cài đặt lưu trong slot: đồng bộ theo tài khoản (đã chọn b)

Cài đặt được lưu (mục 2.6) phải xử lý khi slot đổi tài khoản. Cả hai cách chỉ đụng file khi slot `EMPTY` (sau `destroyCurrentMidlet`), giống `wipeLoginData`, không gọi `Rms` từ thread manager. RMS ghi xuống đĩa ngay mỗi lần đổi (`FileRecordStoreManager.saveChanges` → `saveToDisk`), nên lúc slot trống file đã đầy đủ.

Danh sách file mod (allowlist, từ `research/f48-f73-infra.md` B1): `vjHotKey`, `vjreduceGraphic`, `vjRemoveChar/Mob/Item`, `vjSuperEff/BombQCKK/Fusion/TDHS`, `vjPaintBoss/PaintChar/InfoChar/InfoPet/InfoUp/CheckInfo`, `vjRangeTanSat`, `vjDistanceAutoPick`, `vjSpeedChar`, `vjSpeedGame`, `vjColorBG`, `vjPowerPet`, `vjDelayXmap`, `vjDelayLogin`, `vjItemConfig`, `vjlistSkillsAuto`, `Setup_*`, `BG_Image`. Luôn xoá, không mang theo: `Setup_Controller` (Firebase), `Setup_Proxy`, `List_Server`.

- **(a) Xoá:** trước khi nạp game, xoá các file trên trong slot. Mỗi lần đăng nhập bắt đầu từ mặc định của mod + nhóm. Đơn giản; nhưng những gì chỉnh trong game (danh sách skill, danh sách nhặt, cấu hình tàn sát) mất ở lần đăng nhập sau.
- **(b) Đồng bộ theo tài khoản — đã chọn:** khi slot đóng, chép các file trên từ slot sang `manager/accounts/<id>/rms/`, rồi xoá khỏi slot; trước khi nạp game, chép bộ của tài khoản vào slot. Chỉnh trong game đi theo tài khoản, kể cả danh sách skill (mục 2.7). Nhóm vẫn ghi đè các key nó quản lý.

### 4.4 Lịch dùng item buff: đệm thời gian sau khi hết hiệu lực

**Mod hiện tại** (`AutoUseBuffItems.update`, `AutoUseBuffItems.java:40-87`): mỗi 100 tick (khoảng 4 s ở 40 ms/tick) kiểm tra biểu tượng hiệu lực trong `Char.vItemTime` (vd Cuồng nộ = icon 2754); không còn thì dùng item ngay. Không có đệm, không có độ lệch ngẫu nhiên, nhịp phụ thuộc tốc độ game, và khi server chậm xác nhận có thể dùng hai lần liền.

**Đề xuất:** với các buff có thời hạn, manager **không bật cờ của mod** mà chạy bộ lập lịch riêng `nro.BuffScheduler` trong hook (cùng thư mục `src/dragonboy252/manager/`, regen không xoá), tính theo đồng hồ thật:

| Áp dụng cho | Item → icon hiệu lực |
|---|---|
| `acn` Cuồng nộ | 381 → 2754 |
| `abh` Bổ huyết | 382 → 2755 |
| `abk` Bổ khí | 383 → 2756 |
| `agx` Giáp xên | 384 → 2757 |
| `amd` Máy dò capsule kì bí | 379 → 2758 |
| `aad` Ẩn danh | 385 → 2760 |
| `akt` Khẩu trang | 764 → 7149 |

Không áp cho `cskb` (mở capsule liên tục tới khi hết, không có thời hạn) và `anho` (dùng theo ngưỡng thể lực).

Mỗi item, trong nhóm mod, có:
- **Bật/Tắt.**
- **Đệm (giây)**: chờ thêm bao lâu sau khi hiệu lực hết rồi mới dùng item mới. Mặc định 5 s.

Ngoài đệm, manager luôn cộng thêm một khoảng ngẫu nhiên 0–3 s mỗi lần (cố định, không cấu hình), để mỗi lần chờ dài khác nhau và các tài khoản cùng nhóm không dùng item trong cùng một giây.

Cách chạy, mỗi item một trạng thái:
1. Hiệu lực đang chạy (icon có trong `Char.vItemTime`): ghi lại thời gian còn lại (`ItemTime.coutTime`) để manager hiển thị.
2. Hiệu lực vừa mất: `hạn = bây giờ + đệm + random(0..3 s)`. Lúc bật tính năng mà chưa có hiệu lực thì cũng tính như vừa mất.
3. Tới hạn, còn item trong túi, nhân vật còn sống và đang ở trong game: dùng item (`Service.useItem`, như mod).
4. Sau khi dùng, chờ tối đa 15 s cho icon hiệu lực xuất hiện; trong lúc chờ không dùng lại. Không thấy icon thì tính hạn mới như bước 2; 3 lần liên tiếp không thấy thì dừng item đó với trạng thái `need:server không nhận`.
5. Hết item trong túi: trạng thái `need:item <id>`, kiểm tra lại mỗi 10 s, có item thì chạy tiếp.
6. Nhiều item tới hạn cùng lúc: dùng cách nhau ít nhất 1,5 s.

Snapshot thêm `buff.<key>`: `active:<giây còn lại>`, `wait:<giây tới hạn>`, `need:<lý do>`. Bảng tài khoản hiện thời gian còn lại của từng buff khi rê chuột vào cột Mod.

## 5. Catalog bản đầu

> **Ghi chú (2026-11-02):** danh mục tính năng mod (thẻ, key, giá trị, hành vi, lộ trình) từ nay được duy trì ở
> [`FEATURES.md`](FEATURES.md). Bảng ở mục 5 và mục 5.2 dưới đây chỉ còn giá trị lịch sử.

Chỉ các tính năng bật/tắt hoặc số đơn giản, áp từ xa được (cột "remote-fit: yes" trong `research/`).

| Nhóm hiển thị | Key | Tính năng | Kiểu | Mức | Ghi chú |
|---|---|---|---|---|---|
| Đánh quái | `farm` | Tàn sát v2 | bật/tắt + tham số | an toàn | thiết kế riêng: [`TANSAT.md`](TANSAT.md); loại trừ với `ts` |
| | `ts` | F13 Tàn sát (bản cũ của mod) | bật/tắt | an toàn | tự tắt nếu danh sách skill rỗng; áp sau `ats`; loại trừ với `farm` |
| | `kts` | F15 Bán kính tàn sát | số (-1 = không giới hạn) | an toàn | tâm = vị trí lúc áp |
| | `ats` | F17 Auto skill | bật/tắt | an toàn | danh sách skill thuộc tài khoản |
| | `ttnl` | F21 Auto TTNL | bật/tắt | an toàn | cần skill 8 trên thanh |
| | `kok` | F31 Up đệ Kaioken | bật/tắt | an toàn | cách, loại quái: `kokmode`, `koktarget`, `kokmove`, `kokmobs` |
| | `ak` | F18 Tự đánh mục tiêu đang chọn | bật/tắt | an toàn | qua `GameScr.auto` của client gốc |
| | `keep`, `switch` | F20 Khoá mục tiêu, F19 Đổi mục tiêu | mục tiêu = tài khoản mình quản lý (charID) hoặc tên | đánh người: ngoài cơ chế nếu không được PK | `features/combat-boss.md` |
| | `gsm` | F72 Khoá người (giảm sức mạnh) | cặp tài khoản A (bị) – B (đánh) trong nhóm | như trên | `features/combat-boss.md` |
| Boss | `view1` | F35 Thông báo boss | bật/tắt | an toàn | |
| | `sb` | F36 Dò khu tìm boss | bật/tắt | an toàn | tự tắt |
| | `akb` | F37 Tấn công boss | bật/tắt | an toàn | nhận boss theo chữ hoa (lỏng) |
| | `fb` | F38 Focus boss | bật/tắt | an toàn | |
| | `nb` | F39 Né boss | bật/tắt | an toàn | |
| Nhặt đồ | `anhat` | F23 Auto nhặt | bật/tắt | an toàn | |
| | `x` | F23 Khoảng cách nhặt | số ≥ 1 | an toàn | không bao giờ gửi `x` trống (= tắt nhặt) |
| Item | `amd` | F41 Máy dò capsule kì bí (379) | bật/tắt + đệm | tiêu item | lịch riêng, mục 4.4 |
| | `cskb` | F27 Mở capsule kì bí (380) | bật/tắt | tiêu item | bật cần item; tự tắt khi hết |
| | `acn` `abh` `abk` `agx` `aad` `akt` | F41 Cuồng nộ, Bổ huyết, Bổ khí, Giáp xên, Ẩn danh, Khẩu trang | bật/tắt + đệm | tiêu item | lịch riêng, mục 4.4 |
| | `anho` | F43 Auto nho | bật/tắt | tiêu item | |
| Đậu thần | `xindau` `thudau` | F47 Xin đậu, Thu đậu | bật/tắt | an toàn | `chodau` (cho đậu) để bậc sau |
| Đệ tử | `petcall` | F29 Đánh khi đệ kêu | lựa chọn | an toàn | mode 1/2 bật cờ PK 8 |
| Di chuyển | `gb` | F10 Goback | bật/tắt | an toàn | tắt phải đi qua handler |
| | `k` | F08 Auto vào khu | số khu, hoặc tắt | an toàn | |
| | `speed` | F06 Tốc chạy | số 1–8, mặc định = tốc server | trong cơ chế khi ≤ tốc server và frame ≥ 40 ms | `CHECK_MOVE` đo thời gian (`proposals.md` 0.2) |
| | `move` | Kiểu di chuyển của Xmap/Tàn sát/nhặt: đi bộ / dịch chuyển / A* | lựa chọn | dịch chuyển **tới quái** trong cơ chế khi TDLT hiệu lực; dịch chuyển tới waypoint/NPC/đồ/điểm bất kỳ luôn ngoài cơ chế | dịch chuyển gửi **một** gói `charMove` như client gốc |
| | `td` | F59 Tốc độ game (độ dài frame) | số | ngoài cơ chế khi khác 40 ms | hook đã chuyển sang đếm theo đồng hồ (mục 2.8) |
| Nhẹ máy / hiển thị | `xdh` | F56 Xoá đồ hoạ | bật/tắt | an toàn | giảm tải khi chạy nhiều slot |
| | `anquai` `anitem` | F54 Ẩn quái, ẩn item | bật/tắt | an toàn | `annguoi` không đưa vào: phá dữ liệu người trong map |
| | `fx` | F55 Xoá 4 loại hiệu ứng | bật/tắt | an toàn | |
| | `view2`–`view6` | F49–F53 Bảng thông tin | bật/tắt | an toàn | |

**Bậc tiêu tài nguyên — làm trong bản này** (đã chọn), có thêm rào chắn ở mục 5.1:

| Nhóm hiển thị | Key | Tính năng | Kiểu | Mức | Ghi chú |
|---|---|---|---|---|---|
| Tiêu tài nguyên | `locdo` | F25 Lọc đồ – bán | bật/tắt + danh sách id | bán đồ | cần `gb`; khoá `AutoSellItems.isActive` phải được gỡ khi tắt (lỗi ở `proposals.md` 0.4) |
| | `ahs` | F44 Hồi sinh bằng ngọc | bật/tắt + giới hạn số lần | tiêu ngọc | |
| | `tdlt` | F46 Auto TDLT (mua item 521 bằng ngọc) | bật/tắt + phút + số lần + giới hạn | tiêu ngọc | cần `gb`; lỗi `Setup_AutoTDLT` (byte/int) phải sửa; chi tiết TDLT: [`TANSAT.md`](TANSAT.md) |
| | `chodau` | F47 Cho đậu | bật/tắt | cho đi đậu | |
| | `petbean`, `masterbean` | F32/F40 Buff đậu đệ / sư phụ | bật/tắt + ngưỡng HP/KI | tiêu đậu | ghi cả 8 trường `Setup_Char` |

| | `vutdo` | F26 Lọc đồ – vứt | bật/tắt + danh sách id | huỷ đồ | đưa vào sau khi sửa: bỏ `sleep(500)` trong AutoThread (hàng đợi mỗi tick một ô, `proposals.md` 0.5), không vứt đồ có sao/set |

### 5.1 Rào chắn cho bậc tiêu tài nguyên

- **Xác nhận khi lưu/áp (bỏ từ 2026-11-06, mục 0.7: không còn tính năng bậc này):** nhóm có bật tính năng bậc này thì "Lưu và áp dụng" hiện hộp xác nhận liệt kê tính năng và số tài khoản bị ảnh hưởng. Gán tài khoản vào nhóm như vậy cũng hỏi.
- **Giới hạn mỗi phiên, do hook đếm:** `ahs` số lần hồi sinh, `tdlt` số lần mua. Chạm giới hạn thì hook tắt tính năng và báo `need:limit`. Đăng nhập lại mới đếm lại. Giá trị mặc định nhỏ (vd 3).
- **Ghi lại mỗi lần tiêu:** hook đếm số lần dùng/mua/bán trong snapshot (`spend.<key>`); manager ghi nhật ký và hiện trong chi tiết tài khoản.
- **Danh sách bán phải do người dùng nhập**; không có danh sách mặc định. Đồ có sao/set không bao giờ bán (mod đã loại, phải giữ).

**Không đưa vào manager:**

| Tính năng | Lý do |
|---|---|
| F30 `out` (bản của mod) | gọi `TaiptMidlet.exit()`, hook dừng. Manager sẽ tự làm "thoát khi đệ đủ sức mạnh" bằng cách đóng slot (nghiên cứu ở bước sau) |
| F64 Firebase (đã xoá khỏi source), F65 `alogin`, F66 `checklag`, F67 Auto On-Off | tranh quyền đăng nhập; luôn ép tắt |
| F03 `g` (dịch chuyển tới mục tiêu đang trỏ) | gửi 3 gói, cần trỏ tay; client gốc chỉ dịch chuyển tới quái khi có TDLT |
| F60, F62, F09 | chỉ là UI trong game |
| F01 Xmap, F22 cộng tiềm năng | là lệnh một lần, để cho phần "lệnh nhanh" sau |

## 5.2 Thiết kế tốt nhất cho từng tính năng

Mỗi tính năng có spec riêng (cơ chế game, điều kiện "trong cơ chế" kiểm được lúc chạy, lỗi bản mod hiện tại, thiết kế, dữ liệu hook cần, công sức):

| Nhóm | Spec |
|---|---|
| Di chuyển: Xmap, qua map, A*, tốc chạy, vào khu, Goback, giữ khu, khoá vị trí, tốc game, kiểu di chuyển | [`features/movement.md`](features/movement.md) |
| Đánh, skill, boss, hồi sinh, cờ PK, khoá người | [`features/combat-boss.md`](features/combat-boss.md) |
| Item: nhặt, bán, vứt, túi đầy, lọc theo option, capsule, buff, nho, Porata | [`features/items.md`](features/items.md) |
| Đệ tử, đậu thần, TDLT | [`features/pet-beans-tdlt.md`](features/pet-beans-tdlt.md) |
| Hiển thị, hiệu năng nhiều slot, cảnh báo, gói định kỳ ẩn, nhận dạng client | [`features/display-perf-misc.md`](features/display-perf-misc.md) |
| Tàn sát v2 + TDLT | [`TANSAT.md`](TANSAT.md) |

**Thành phần dùng chung** (trong hook, `src/dragonboy252/manager/nro/`), để các tính năng không tranh nhau:
- `MoveExec` + một chủ di chuyển duy nhất: mọi kiểu di chuyển (đi bộ theo đường A*, dịch chuyển tới quái 1 gói) đi qua đây; A* chỉ lập đường, bước đi dùng cơ chế chạm-để-đi của game.
- `ZoneKeeper`: mọi yêu cầu đổi khu; mở bảng khu trước, tối đa 1 yêu cầu mỗi 10 s, đọc thông báo "chờ N giây" (private server có cooldown 5–10 s; bản mod hiện gửi mỗi 0,1–1 s).
- `CombatCore`: một bộ duy nhất chọn skill và đánh, qua đường đánh của client gốc (`doSelectSkill` + `doFire`), dùng chung cho Tàn sát v2, đánh boss, tự đánh, khoá mục tiêu.
- `BuffScheduler` (mục 4.4), `BeanKeeper` (ăn đậu cho sư phụ và đệ, một chỗ duy nhất, giới hạn 10 s của game), `PickPlanner` (nhặt dùng chung với Tàn sát v2).
- `ItemGuard`: chặn cứng việc bán/vứt đồ có sao (option 102 **và** 107), có `+N` (72), đồ set (127–144) và các loại được bảo vệ. Bản mod chỉ kiểm 107.
- Bộ cảnh báo: captcha `-85` → dừng mọi auto của slot và đưa slot lên trước; người lạ vào map (không tính tài khoản của mình); boss xuất hiện (cmd 93, gộp từ mọi slot); hết thể lực; mất kết nối.

**Những điều nghiên cứu sửa lại so với trước:**
- **Tốc chạy:** TDLT không cho chạy nhanh hơn; chỉ cho dịch chuyển tới quái.
- **Tự đánh (F18)** có sẵn trong client gốc (bấm đánh hai lần → `GameScr.auto`), không cần TDLT → đưa vào catalog. Khoá mục tiêu, đổi mục tiêu (F19/F20) và khoá người (F72) cũng đưa vào: mục tiêu lấy theo charID của tài khoản mình quản lý, không cần trỏ bằng tay.
- **Hồi sinh Namek (F45):** theo private server, Namek hồi sinh được đồng đội chết trong 300 px miễn phí → tài khoản Namek có thể hồi sinh các tài khoản khác trong nhóm.
- **Máy dò capsule (379)** chỉ có tác dụng ở map Tương lai (92–94, 96–100, theo private server); ngoài đó chỉ tốn item → `BuffScheduler` chỉ dùng 379 khi đang ở các map này và đang đánh quái.
- **Dùng item buff khi hiệu lực còn** làm đặt lại thời gian, mất phần còn lại → chỉ dùng sau khi hết (đúng với mục 4.4).
- **Porata (F33):** dùng bông tai là bật/tắt hợp thể; bản mod dùng lại định kỳ nên tự tách hợp thể → chế độ "giữ hợp thể".
- **Thu đậu (F47):** bản mod chọn mục menu 0 mù; khi cây đang nâng cấp, mục 0 là "Nâng cấp nhanh N ngọc" → có thể tiêu ngọc. Thiết kế mới chọn theo nhãn "Thu hoạch".
- **Bán đồ (F25):** bản mod bán khi chưa mở shop và không chờ server xác nhận → thiết kế mới đi tới NPC, mở shop, bán từng món, chờ xác nhận.
- **Đánh khi đệ kêu (F29):** bản mod phản ứng với câu "sao sư phụ" của *bất kỳ ai* trong map → chỉ nghe đệ của mình.
- **Xoá hiệu ứng TDHS (F55)** không chỉ là hiển thị: nó bỏ kiểm tra bị đóng băng, cho chọn skill khi đang bị Thái Dương Hạ San → ngoài cơ chế cho tới khi sửa thành chỉ ẩn hình.
- **Ẩn người (F54)** xoá danh sách người trong map khi đang duyệt → hỏng dữ liệu; chỉ đưa vào sau khi sửa thành chỉ bỏ qua lúc vẽ.
- **Gói định kỳ ẩn (F69, F28):** bỏ gửi định kỳ; tính năng nào cần dữ liệu khu/đệ thì tự xin khi cần, ≥ 30–60 s một lần. `pickItem(-1)` và bước nhích 1 px sau khi vào map không có trong client gốc → bỏ.
- **Slot không hiển thị** vẫn vẽ đầy đủ; nên vẽ ~1 khung/giây (không phải 0: một số logic game chạy trong hàm vẽ, vd xoá captcha).
- **Repo không có client gốc**: `docs/source/Dragonboy250 v3.5.jar` là bản đã mod. Nhịp 40 ms/frame của client gốc chưa xác minh.

**Cần kiểm thật (chỉ đọc, không tiêu gì)**, gom từ các spec: nhãn menu shop của NPC bán đồ; túi đầy có nhận gộp chồng khi nhặt không; thời gian hiệu lực của 379 và 764; Bùa Thu Hút có nằm trong `vItemTime` không; `isNhapThe` có phản ánh hợp thể Porata không; giá và số phút của TDLT ở shop Santa.

## 6. Giao diện

**Bản đã build:** tab "Nhóm mod" xếp theo thẻ tính năng (`ModCatalog.Component`, `FeatureCards`): mỗi thẻ có "Quản lý", công tắc chính, nhãn rủi ro (tiêu item / tiêu tài nguyên / ngoài cơ chế) và tuỳ chọn riêng; lọc theo nhóm tính năng (Đánh quái, Item, Đậu & TDLT, Đệ tử, Boss & sinh tồn, Nhẹ máy & hiển thị), tìm theo tên, "chỉ hiện đang quản lý". Bảng tài khoản có thêm "Đi tới map…". Mô tả ban đầu bên dưới.


- **Bảng tài khoản:** thêm cột **Nhóm mod** và **Mod** (Khớp / Thiếu điều kiện / Đã tự tắt / Đổi trong game, rê chuột xem chi tiết). Thanh công cụ thêm **Gán nhóm mod…** (cho các dòng đã tích) và **Áp dụng mod** (gửi lại cho các dòng đã tích đang trong game).
- **Tab "Nhóm mod":**
  - trái: danh sách nhóm (Thêm, Đổi tên, Nhân bản, Xoá), số thành viên;
  - giữa: các tính năng theo nhóm hiển thị; mỗi dòng có ô **Quản lý**, ô giá trị, nhãn mức (tiêu item / rủi ro);
  - phải: thành viên (tích để gán/bỏ);
  - nút **Lưu** và **Lưu và áp dụng** (cho thành viên đang trong game).

Prototype: artboard "Nhóm mod" trong canvas Control Manager.

## 7. Kế hoạch implement

Mỗi bước có điểm kiểm; qua mới commit.

1. **Hook:** sửa 3 điểm ở mục 2.8; `BuffScheduler` (mục 4.4); guard mỗi tick cho slot do manager mở; `ModControl` với các key ở mục 5; snapshot `mod.*`, `modResult`, `modKeys`. Kiểm: build; vào game bằng tài khoản test, áp `xdh`/`anquai`/`view5` rồi đọc lại; áp `amd` khi không có item 379 → `need:item 379`. `BuffScheduler` có test đơn vị cho phần tính hạn (đồng hồ giả, không cần game).
2. **Manager, dữ liệu:** `ModCatalog`, `ModProfile`, `ProfileStore`, `Account.profileId`. Test: round-trip, thứ tự áp, giá trị sai bị từ chối, key không quản lý không được gửi.
3. **Áp và trạng thái:** `ModApplier` trong `SlotController`. Test với slot giả: áp một lần khi vào game, áp lại khi bấm, phân loại lệch.
4. **Giao diện:** tab Nhóm mod, hai cột mới, gán hàng loạt.
5. **RMS theo phương án được chọn (mục 4.3).** Test trên thư mục tạm: allowlist, không đụng dữ liệu game (`vjNR*`, `vjx*`, ảnh), chỉ chạy khi slot trống.
6. **Kiểm thật** với tài khoản test: gán nhóm A → vào game → khớp; đổi sang nhóm B khi đang trong game → áp ngay; thoát, đăng nhập lại → cài đặt đúng.

## 8. Quyết định

1. Cài đặt lưu trong slot: **(b) đồng bộ theo tài khoản**.
2. "Dò capsule kì bí" = `amd`: dùng Máy dò (379) trong lúc đánh quái để quái rơi Viên Capsule kì bí (380). Không mở capsule. `cskb` vẫn có trong catalog như một tính năng riêng.
3. Bậc tiêu tài nguyên **làm trong bản này**, với rào chắn ở mục 5.1.
