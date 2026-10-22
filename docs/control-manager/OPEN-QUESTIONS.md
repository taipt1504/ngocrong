# Việc chờ người dùng (hỏi lại ở lần làm việc sau)

## Tài khoản test riêng cho tính năng tiêu tài nguyên

Người dùng sẽ cung cấp sau. Khi có, chạy thật:
- bán đồ (`SellTrip`), vứt đồ (`DropQueue`), mua TDLT (`TdltKeeper`), hồi sinh bằng ngọc (`Reviver`);
- đậu thần (`BeanKeeper`): cần ở map nhà (thu hoạch), cần bang (xin / cho đậu);
- đệ tử (`PetKeeper`): cần tài khoản có đệ;
- đo lại Tàn sát v2 so với vòng tự đánh của TDLT, khi tài khoản có item 521 (`TANSAT.md`, phần "So sánh").

## Kiểm tra chỉ xem trong game (không tiêu gì)

- nhãn menu shop của NPC bán đồ làng nhà (Bunma / Dende / Appule) và của Santa;
- túi đầy có nhận gộp chồng khi nhặt không;
- thời gian hiệu lực của item 379 và 764;
- Bùa Thu Hút có nằm trong `Char.vItemTime` không;
- `Char.isNhapThe` có phản ánh hợp thể Porata không.

## Git

- 22 commit trên `main` chưa push lên `origin/main` (từ `0c17cc7`); người dùng chưa trả lời.
