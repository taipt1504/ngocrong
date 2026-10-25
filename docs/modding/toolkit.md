# Bộ công cụ và kiến thức mod NRO (2026-10-25)

Tổng hợp từ một lượt tra cứu web và GitHub. **[V]** = đã đọc mã nguồn hoặc kiểm bằng tìm kiếm. **[U]** = chưa kiểm lại,
xác nhận trước khi dùng.

## 1. Mã nguồn server NRO công khai (tham khảo luật game)

Đều là server lậu viết lại, cùng một dòng mã (bản "Girlkun" bị lộ và các bản phái sinh), **không phải server chính thức
của TeaMobi**. Hằng số khác nhau giữa các bản: chỉ dùng làm giả thuyết, đo trên server thật trước khi dựa vào. Giấy
phép không rõ: chỉ đọc để tham khảo.

| Repo | Dòng | Dùng để |
|---|---|---|
| github.com/hoanghieu0301/NRO | `com.girlkun.*` | `models/mob/Mob.java`, `services/SkillService.java`, `services/PlayerService.java` [V] |
| github.com/NQHxDev/ZeionNRO | `nro.models.*`, Maven, Netty | bố cục mới nhất (ServerGame/Login/Common) [V] |
| github.com/DucHuy-Nro/xinnguoi | dòng Kayn/Twinkle | `network/MessageSendCollect.java`: khung gói và XOR [V] |
| github.com/NDLong1601/nro-server | dòng Kayn/Twinkle | thời gian hồi sinh cấu hình theo mẫu quái [V] |
| github.com/ElectroHeavenVN/DataNRO | C# | dữ liệu item, quái, NPC, map của server chính thức, cập nhật hằng ngày [V] |
| github.com/EHVNArchive/NRONameRestorer | C# | khôi phục tên class/method khi giải mã client [V] |
| github.com/zefoxs/DragonBoy237 | Java | mod của client 237, gần bản 250 của mình [V] |

### Luật game theo các bản server (giả thuyết cho server chính thức)

- **Hồi sinh quái:** trễ cố định sau lần chết của chính con đó, cộng sai số một nhịp cập nhật khu. Hồi sinh tại chỗ cũ
  với HP đầy. Trễ: Girlkun 5 000 ms, Zeion 2 000 ms, Kayn 3 000 ms.
  - Đo trên Vũ trụ 15: khoảng hồi sinh dao động IQR 430–1 070 ms (farm-strategy.md mục 12), nên không cố định như
    các bản này.
- **Sát thương:** bị giới hạn bằng HP còn lại.
  - Một số bản giảm đòn chí mạng từ HP đầy xuống HP − 1, nên quái không thể chết sau một đòn.
  - Vũ trụ 15 thì có: trace có "300000->0" ngay từ HP đầy.
- **Tiềm năng: tính theo từng đòn**, tỉ lệ với phần sát thương gây ra trên HP tối đa của quái, không tính lúc giết.
  - Tổng tiềm năng một con quái gần bằng giá trị HP của nó, bất kể ai đánh đòn nào.
  - Mục tiêu đúng là **tổng sát thương gây lên quái mỗi phút**; sát thương thừa (vượt HP còn lại) là phí.
- **Kiểm tra đòn (`SkillService.useSkill`, Girlkun):**
  - Hồi chiêu được dung sai 50 ms (`coolDown - 50`); gửi sớm hơn thì server lặng lẽ bỏ.
  - Kiểm tra tầm chỉ với skill cận chiến (Dragon, Demon, Galick, Liên hoàn, Kaioken): xa hơn 100 px thì trượt.
  - Skill ki không bị kiểm tra tầm, nhưng chỉ ở bản này; dùng là có rủi ro, chưa áp dụng.
- **Di chuyển:** `playerMove` không kiểm tra tốc độ hay dịch chuyển (Girlkun). Không tìm thấy `CHECK_MOVE` phía server
  trong các bản lậu, nhưng server chính thức có thể chặt hơn.
- **Quái đánh lại:** người chơi gần nhất trong 100 px, mỗi 2 s.
- **Giao thức:** `[cmd:1][len:2 BE][payload]`. Sau khi có key, mọi byte XOR với `key[cur++ % len]`, mỗi chiều một bộ
  đếm. Một số lệnh server → client dùng độ dài 3 byte.

## 2. Giải mã và sửa bytecode

| Công cụ | Dùng khi | Ghi chú |
|---|---|---|
| Vineflower (github.com/Vineflower/vineflower) | giải mã ra mã biên dịch lại được | bản 1.12.0 [V]; `java -jar vineflower.jar -dgs=1 in.jar out/` |
| CFR (github.com/leibnitz27/cfr) | ý kiến thứ hai cho method lỗi | `java -jar cfr.jar in.jar --outputdir out` |
| Recaf (github.com/Col-E/Recaf) | sửa một class/method ngay trong jar | 4.x cần Java 22+, 3.x ổn định [U] |
| Enigma (FabricMC) | đặt lại tên có lưu file mapping | thay cho đổi tên thủ công [U] |
| ASM / Javassist / Byte Buddy | tự viết bộ biến đổi, vá lúc build hoặc lúc chạy | [U] |
| `javap -c -p`, REA `compare_artifacts` / `find_changed_behavior` | so jar gốc với jar mình build | REA đã cài |

Quy trình đề xuất: giải mã bằng Vineflower và CFR, class nào không biên dịch được thì lấy bản của công cụ kia; so từng
method với jar gốc bằng `javap -c -p` đã bỏ số dòng.

## 3. Vá lúc chạy

- **Byte Buddy agent với `Advice`** [U]: chèn vào đầu/cuối method theo tên class và method, không sửa source. Phù hợp
  cho hook mỏng (log, gọi sang lớp hook, nghe gói). Client J2ME có class file cũ (major 45–49), cần cấu hình phiên bản.
- **Javassist/ASM lúc build** [U]: giữ jar gốc nguyên, áp bản vá bằng một task Gradle; dễ tái lập, diff nhỏ.
- **Mixin (SpongePowered):** phải tự viết `IMixinService` cho classloader MIDlet của emulator, chi phí lớn so với
  khoảng 220 class. Không nên.
- **Frida trên HotSpot** (REA MCP có sẵn): dò nhanh lúc chạy, không dùng để phát hành bản vá.
- Hiện tại dự án sửa thẳng source đã giải mã; giữ cách này cho thay đổi logic sâu.

## 4. Giao thức mạng

- Hook `Session_ME` trong emulator cho dữ liệu đã giải XOR, không cần MITM (cách nhanh nhất).
- Wireshark dissector viết bằng Lua (giữ trạng thái XOR mỗi chiều) để xem gói trên dây [U].
- Chạy một server lậu ở máy (ZeionNRO hoặc bản Girlkun; MySQL 5.7, Java 8) làm bàn thử không sợ khoá tài khoản: đo
  thời gian, phát lại gói, thử thuật toán [U].
- REA MCP: `inspect_pcap_capture`, `inspect_packet_fields` trên bản ghi đã giải mã.

## 5. MCP và plugin

| Tên | Dùng | Cài |
|---|---|---|
| rea (đã có) | giải mã jar, xref, Frida, pcap | có sẵn |
| understand-anything (đã có) | graph codebase, tour | `/understand` |
| Serena (github.com/oraios/serena) | tìm/sửa theo symbol bằng LSP Java trên toàn source | `claude mcp add serena -- uvx --from git+https://github.com/oraios/serena serena start-mcp-server --context ide-assistant --project "$(pwd)"` [U về tham số] |
| jadx-ai-mcp (zinja-coder) | class, method, xref, đổi tên qua jadx | `jadx plugins --install "github:zinja-coder:jadx-ai-mcp"` rồi chạy server Python bằng `uv` [U] |
| dejared-mcp | chọn CFR/Vineflower/Procyon theo từng lần gọi | cần Node 18+, Java 17+ [V] |
| GhidraMCP, IDA, Binary Ninja | chỉ cho mã máy, không cần ở đây | — |

Skill dự án: `client-mod` (nguyên tắc, nơi đặt code, benchmark), `malware-audit`. Nên thêm `nro-protocol`
(bảng lệnh, khung gói, XOR, hằng số server) khi đã đo xong trên server thật.

## 6. Thuật toán farm

1. **Mục tiêu:** tổng sát thương lên quái mỗi phút, tức tiềm năng; sát thương thừa là phí.
2. **Nhịp đòn:** gửi đúng lúc hết hồi chiêu.
   - Server dung sai khoảng 50 ms (theo bản lậu). Gửi sớm hơn thì bị bỏ, không có báo lỗi.
   - Hiện chờ thêm 30 ms; có thể thử 0 ms rồi đo tỉ lệ đòn phí.
3. **Xếp lịch:** bài toán orienteering có cửa sổ thời gian; dùng heuristic giá trị / (đường đi + chờ) hoặc EDF có nhìn
   trước 2–3 bước, lập lại mỗi khi quái chết hoặc hồi sinh. Có người khác cùng khu nên lập lại liên tục.
4. **Đứng sẵn:** đứng ở điểm hồi sinh khoảng RTT/2 trước giờ dự đoán.
5. **Nhiều slot cùng khu:** chia quái giữa các slot (đấu giá hoặc ghép cặp) để không tranh nhau.
6. **Quái đánh lại:** chỗ đứng chờ cách quái đang rảnh hơn 100 px để bớt mất máu.
