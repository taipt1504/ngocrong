# Audit thuật toán Tàn sát v2 và thuật toán đề xuất (2026-10-25)

Đọc lại `FarmEngine`, `FarmPlanner` và `ZoneHop` ở HEAD, so với trace s86 và s87 (khoảng 2 400 lần hồi sinh,
2 500 đòn, 1 400 lần exp), luật của bản server lậu (`com.girlkun.models.mob.Mob`) và các mục 12–19 của
`farm-strategy.md`. Đánh dấu: **[ĐO]** số đo trên Vũ trụ 15, **[NGUỒN]** đọc mã, **[GT]** giả thuyết chưa kiểm.

## 1. Phát hiện

### 1.1 Chạm trước (tag-first) đã mất ở `61c000d` [NGUỒN]

- Commit rút gọn setting bỏ `farmtag`, `farmsurvive`, `farmcontest` nhưng không giữ hành vi của chúng làm mặc định:
  `params()` không gán `p.tagMode`, `p.survive`; `views()` không gán `MobView.contested`, `lifeMs`.
- Hệ quả: `FarmPlanner.chooseTarget` luôn giữ con đang đánh tới khi nó chết (`m.id == currentId` trả về ngay),
  `diesFirst` và nhánh `tagMode` là mã chết.
- Thiết kế (`tansat-v3-design.md` 4.4) và cấu hình khuyến nghị (`farm-strategy.md` mục 15) lấy chạm trước làm chính
  sách chính. Step86 và step87 vì vậy **không đo V3Q**, mà đo "đánh tới chết + đánh nhanh + đổi khu".
- Trace s87: 411 trong 1 285 đòn ra vào quái sống quá 150 ms, trúng 17–41 %, so với 62–76 % ở quái mới. Chưa tách được
  bao nhiêu trong số đó là do giữ con cũ khi đã có quái mới (cần thêm vào trace danh sách quái mới lúc ra đòn).

### 1.2 Exp mỗi đòn có trần, không tỉ lệ sát thương [ĐO]

| Máu quái giảm sau đòn của mình | Exp trung vị |
|---|---|
| < 20 k | 6,7 k |
| 20–60 k | 15,7 k |
| 60–150 k | 46,1 k |
| 150–250 k | 45,4 k |
| ≥ 250 k | 48,0 k |

- Bản server lậu tính tuyến tính theo sát thương (`dame * 100 / hpFull * maxTiemNang / 100`) [NGUỒN]; server thật có
  trần khoảng 48 k mỗi đòn với quái 300 k máu, đạt từ khoảng 60–150 k sát thương.
- 9 % số đòn trả gấp 5 lần (200–250 k), chiếm 34 % tổng exp, đều ở mọi quái, mọi mức máu, đòn đầu hay đòn sau.
  Không điều khiển được; chỉ làm tổng exp tỉ lệ với **số đòn được trả**.
- SM tăng bằng TN trong mọi đoạn của `seg.py`: một mục tiêu, không phải hai.
- Hệ quả: `toolkit.md` mục 6 và `farm-strategy.md` mục 1 ("tổng sát thương mỗi phút, sát thương thừa là phí") sai với
  server này. Mục tiêu đúng: **số đòn được trả × exp mỗi đòn**, mà exp mỗi đòn ≈ min(trần, k × sát thương thật).
- `bestSkill` xếp skill theo sát thương % / hồi chiêu: sai thước đo khi có trần. Skill hồi nhanh, sát thương vừa đủ
  trần có thể hơn skill mạnh nhưng chậm. **s88 là phép thử** (mỗi skill đứng riêng 120 s, ghi `reach` và `dist`).

### 1.3 Server gửi theo nhịp 100 ms [ĐO]

- Thời điểm client nhận `LIVE`, `HP`, `DIE`, `EXP` tập trung theo pha của chu kỳ 100 ms (độ tập trung pha trung vị
  0,29–0,46 trong mỗi cửa sổ 30 s; chu kỳ 95, 105, 200, 1 000 ms chỉ 0,1–0,16).
- Nghĩa là server gom gói ra theo nhịp khoảng 100 ms. "Gửi → exp" (50 và 100 ms) phần lớn là chờ nhịp gửi này, không
  phải đường truyền.
- Chưa biết server xử lý đòn ngay khi nhận hay theo nhịp. Nếu theo nhịp, mọi đòn tới trong cùng 100 ms ngang nhau, và
  bớt độ trễ chỉ có ích khi đòn qua được mốc nhịp sớm hơn. [GT]
- Ý trước (mục 19.3: nhịp 50 ms) sai chu kỳ; sửa ở đây.

### 1.4 Vật phẩm [NGUỒN + ĐO]

- Bản lậu: đồ rơi thuộc người đánh đòn chết (`sendMobDieAffterAttacked(plKill)`, `ItemMap.playerId`).
- s87: 237 lần mình hạ quái, 23 món rơi của mình, 79 lần nhặt (gồm đồ không chủ). Đồ rơi hiếm so với exp; mục tiêu đồ
  không đáng đổi lấy đòn đầu ở khu đông.
- `pickUp` đã đúng hướng: chỉ nhặt khi không có quái đang đánh, đồ của mình hoặc không chủ, trong 120 px.

### 1.5 Các phần khác của engine

| Phần | Đánh giá |
|---|---|
| Đánh nhanh (`sendPlayerAttack` khi hết hồi chiêu + 30 ms) | đúng; 0 và 60 ms kém hơn (mục 18) |
| Dịch chuyển khi có TDLT, `TELE_GAP_MS` 400 | đúng; 200 không hơn |
| `inReach` coi điểm sinh là trong tầm | đúng với quái chỉ đi lại phía client |
| Đứng chờ quái hồi sinh trước 700 ms (`waitForRespawn`) | vô hại, ít tác dụng: hồi sinh lệch khoảng 0,4 s và TELE + FIRE đi cùng lượt |
| `ZoneHop` theo trần đo được | đúng; vẫn là đòn bẩy lớn nhất (khu quyết định, giờ không) |
| Look-ahead theo đường đi (`LOOKAHEAD` 6, `killMs`) | thừa khi dịch chuyển: thời gian đi = 0, `killMs` dựa trên sát thương thay vì đòn được trả |
| `farmrest`, đậu | đã đưa về setting (`434695b`, `8a78e1d`) |

## 2. Thuật toán đề xuất (chờ s88 xác nhận trần)

> **Đã bỏ (2026-10-26).** s90 (Vũ trụ 4) cho thấy chạm trước làm giảm một nửa số đòn trúng và chết mỗi đoạn; người
> dùng chốt lõi Tàn sát là đánh chết quái rồi mới đổi mục tiêu (MODS.md mục 0). Phần dưới chỉ để tham khảo.

Một lịch duy nhất, không setting mới, tự nhận hoàn cảnh (nguyên tắc 3 và 4).

**Giá trị một đòn** lên quái `m` nếu gửi bây giờ:

```
pay(m)   = min(CAP, k × min(hpLeft(m), dmg))            // CAP, k đo từ EXP/HP trong trace, cập nhật liên tục
P(m)     = xác suất đòn tới khi m còn sống               // theo tuổi quái: < 50 ms ≈ 0,6–0,75; 150–400 ms ≈ 0,2–0,4
value(m) = P(m) × pay(m)
```

**Mỗi lượt có thể ra đòn** (hết hồi chiêu, hết khoảng dịch chuyển):

1. Có quái chưa chạm còn đủ máu cho một đòn trọn trần → con có `value` cao nhất (thực tế: con mới hồi sinh nhất).
2. Không có → con đang có `hpLeft` lớn nhất trong số quái còn sống (đòn thứ hai trọn trần nếu còn ≥ ngưỡng trần).
3. Còn quái nhưng chỉ còn ít máu → đánh con đó (exp nhỏ + đồ rơi nếu là đòn chết).
4. Không quái sống → đứng chờ như hiện tại.

Khu đông và khu ít người không cần hai chính sách: ở khu đông bước 1 gần như luôn có ứng viên (chạm trước), ở khu ít
người bước 2 và 3 dùng chỗ ra đòn dư (58 trên 159 mỗi phút ở s87) để lấy thêm đòn trả đủ trần.

**Chọn skill:** theo `pay / max(hồi chiêu, khoảng dịch chuyển)` thay cho sát thương % / hồi chiêu, lấy `pay` đo được
theo từng skill.

## 3. Thứ tự làm

1. Đọc s88: trần exp theo từng skill, số đòn trả mỗi lần hồi sinh, tầm `dx`, `dy`. Nếu skill 0/1 không có trên thanh,
   đoạn đó rơi về `bestSkill` (kiểm `skill=` trong `FIRE`).
2. Khôi phục chạm trước làm mặc định (bước 1–3 ở trên) trong `FarmPlanner.chooseTarget`, test đơn vị bằng trace thật.
3. Benchmark xen kẽ: HEAD (đánh tới chết) với bản mới, cùng khu, 3 cặp × 150 s.
4. Đổi `bestSkill` theo `pay` nếu s88 cho thấy skill khác nhau ở trần.
5. Sửa `toolkit.md` mục 6 và `farm-strategy.md` mục 1 theo mục tiêu đúng.
