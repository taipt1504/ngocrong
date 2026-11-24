# MOD DP 250: tổng quan và cách dịch ngược

Bộ tài liệu này phân tích bản mod "MOD DP 250 - Code By Dũng Phạm", phiên bản 2.5.0 (26/09/2026). Đây là bản mod Ngọc Rồng Online trên PC được dùng nhiều nhất hiện nay. Mục đích là làm nền cho việc nâng cấp mod của repo này.

## Danh mục tài liệu

| File | Nội dung |
|---|---|
| `00-tong-quan.md` | Bản này: cấu trúc gói cài, cách dịch ngược, bảng tên class |
| `01-combat-train.md` | Tàn sát, gán chiêu, chọn mục tiêu, di chuyển, chống mất kết nối |
| `02-map-menu-login.md` | Auto map, menu mod, đăng nhập, server, proxy |
| `03-items-pick-bean.md` | Nhặt đồ, dùng/bán đồ, đậu thần, cộng chỉ số, vòng quay |
| `04-pet-chat-boss-network.md` | Đệ tử, hợp thể, chat, thông báo boss, thoát game, captcha, mọi kết nối ra ngoài |
| `05-ui-graphics-settings.md` | Khung giao diện mod, đồ hoạ, skin, FPS, nơi lưu cài đặt |
| `06-so-sanh-va-lo-trinh.md` | So sánh với mod của mình và lộ trình nâng cấp |

Quy ước bằng chứng: mỗi khẳng định ghi file và hàm trong mã đã dịch ngược, kèm mức độ chắc chắn:
- **Quan sát**: đọc thấy trực tiếp trong mã.
- **Suy luận**: rút ra từ tên chuỗi, cấu trúc hoặc nơi gọi.
- **Chưa rõ**: chưa kiểm được.

Mã đã bị làm rối tên, nên tên field và tên hàm trong tài liệu là tên do mình đặt, không phải tên gốc.

## 1. Gói cài

`(PC) ModDp250_Setup.exe` (sha256 `c111751d…606d`, 106 MB) là file tự giải nén của WinRAR. Bằng chứng: các dialog `STARTDLG`, `ASKNEXTVOL`, `LICENSEDLG` trong resource PE (REA `inspect_pe_resources`, Evidence `ev_7fcf1093…a3`). Phần dữ liệu là file ZIP nằm từ offset 609 280.

| File | Vai trò | sha256 (đầu) |
|---|---|---|
| `ModDP250.exe` | Unity player (Windows x86) | `5cdd6f3c…` |
| `GameAssembly.dll` | Toàn bộ code C# của game và mod, đã biên dịch IL2CPP thành mã máy x86 (11,5 MB) | `94009c8e…` |
| `ModDP250_Data/il2cpp_data/Metadata/global-metadata.dat` | Metadata IL2CPP v31 (tên type/method/field, chuỗi .NET) | `cce83f9c…` |
| `ModDP250_Data/data.unity3d` | Asset Unity 2022.3.62f2: 3 716 sprite, 521 TextAsset (ảnh PNG base64), 41 âm thanh, 29 font | `461900c4…` |
| `QLTK_NR.exe` | "Quản Lí Tài Khoản": launcher .NET 4.7.2 WinForms | `465a29c0…` |
| `Data/keyAPI.ini` | Key API giải captcha (37 byte, không ghi nội dung ra đây) | |
| `Data/size.ini` | Kích thước cửa sổ, ví dụ `1024x600` | |
| `Data/Login/`, `Data/Rms/` | Nơi lưu đăng nhập và RMS của game | |

`app.info` ghi công ty `DungPham`, sản phẩm `ModDP250`. Đây là bản **port Unity** của client Ngọc Rồng, không phải bản J2ME như client trong repo này. Tuy vậy, tên class gốc của game giống hệt: `GameScr`, `Char`, `Service`, `Controller`, `Panel`...

## 2. Launcher QLTK_NR.exe

Phân tích bằng REA `inspect_managed_artifact` và `inspect_managed_members` (Evidence `ev_5d7001b0…`, `ev_7dbbf3cd…`). Launcher có 9 type và 37 method.
- `FormMain` là lưới tài khoản với các cột STT, Tài khoản, Máy chủ, cùng nút Thêm/Xoá, ô Tài khoản, Mật khẩu, Máy chủ, Proxy ("Có thể bỏ qua") và Size X×Y.
- `User` có các trường username, password, server, proxy, cùng `GetData` và `HexToString`. Tài khoản lưu trong `Data\data.ini`, mỗi dòng các trường ngăn bởi `|`, dạng hex.
- Bấm đúp một dòng thì chạy `ModDP250.exe` cho tài khoản đó. Sau đó dùng P/Invoke `FindWindow`, `SetWindowText`, `MoveWindow`, `GetWindowRect` để đặt tên và xếp vị trí cửa sổ.
- Mỗi tài khoản là một tiến trình game riêng, không có quản lý tập trung kiểu Control Manager.

## 3. Cách dịch ngược (làm lại được)

Công cụ: REA (PE resource, .NET metadata), Il2CppDumper 6.7.46, Ghidra 12.1.4 (tự build decompiler native cho macOS arm64), UnityPy 1.25.4, capstone.

1. **Tách gói**: cắt ZIP từ offset 609 280 rồi giải nén.
2. **Khôi phục tên**: chạy Il2CppDumper trên GameAssembly.dll + metadata v31, ra `dump.cs`, `script.json`, `il2cpp.h`.
   - CodeRegistration `0x1087a680`, MetadataRegistration `0x108ebd18`.
   - Assembly-CSharp gồm TypeDefIndex 1391–1729, khoảng 340 type, phần lớn tên đã bị đổi thành 1–2 chữ (`km`, `be`, `df`...).
3. **Giải mã chuỗi**: chuỗi của game và mod không nằm trong metadata. Chúng được mã hoá trong class `<PrivateImplementationDetails>{50C33D50-…}.a`:
   - `.cctor` (VA `0x1026dcf0`) lấy mảng byte dài `0xbdb41`. Mảng này là giá trị mặc định của field `a.a_`, nằm tại offset tuyệt đối `0x1848C8` trong `global-metadata.dat`.
   - Hàm này giải mã từng byte: `b[i] ^= (byte)i ^ 0xAA`.
   - `a_(idx, start, len)` (VA `0x1026de10`) trả về `Encoding.UTF8.GetString(b, start, len)` và lưu cache vào `a___[idx]`. Có tối đa `0x2aca` slot.
   - Mỗi getter `a.xyz()` gọi `a_` với 3 hằng số. Mình đọc các hằng này bằng capstone và giải được **3 461/3 461 chuỗi**.
4. **Decompile**: Ghidra headless phân tích GameAssembly.dll. Script `Il2CppApplyDecompile.java` đặt tên 31 003 hàm theo `script.json` rồi decompile 2 872 method của Assembly-CSharp.
   - Script `post.py` thay lời gọi getter bằng chuỗi thật và đổi tên class bị làm rối sang tên suy luận.
5. **Tên class gốc**: `data.unity3d` chứa 377 MonoScript mang tên file .cs gốc của tác giả. Danh sách này cho biết mod có các class `AutoTrain`, `AutoMap`, `AutoPick`, `AutoPean`, `AutoCaptcha`, `ProxySocket`, `HTTPHandler`, `PetFollow`, `AutoDisciple`... Thứ tự MonoScript không khớp TypeDefIndex. Vì vậy mình gán tên cho class bị làm rối dựa trên chuỗi mà class đó dùng (mục 4).

Mọi sản phẩm dịch ngược nằm ở `docs/source/moddp250-re/`. Thư mục `docs/source/` bị `.gitignore` nên **không commit**, vì đây là mã của người khác. Gồm:
- `decompiled/`: pseudocode từng class, chuỗi đã chèn sẵn.
- `dump.cs`, `il2cpp.h`, `script.json`: đầu ra Il2CppDumper.
- `strings.json`: 3 461 chuỗi đã giải mã.
- `class_strings.txt`, `xref.json`: chuỗi theo class/method, gọi hàm theo method.
- `classmap.json`.
- `scripts/`: các script để làm lại toàn bộ quy trình.

Giới hạn: pseudocode từ mã máy x86 không phải mã C# gốc. Tên field vẫn bị làm rối (`param_1 + 0x14`). Ý nghĩa field phải suy ra từ cách dùng, nên các tài liệu 01–05 ghi rõ khẳng định nào là suy luận.

## 4. Bảng tên class (bị làm rối → suy luận)

Gán theo chuỗi mà class dùng (xem `class_strings.txt`).

**Mod**

| Obf | Tên suy luận | Chuỗi nhận diện |
|---|---|---|
| `gk` | AutoMenu (menu mod, giới thiệu) | `auto-revival`, `auto-focus`, `auto-zone`, `MOD DP 250 - Code By Dũng Phạm`, `Auto Login`, `Auto Sell Gold` |
| `gr` | AutoTrain (Tàn sát) | `auto-play`, `Tàn Sát`, `Bỏ Qua Siêu Quái`, `Đóng Băng Quái`, `Goback`, `Về Nhà Khi Hết KI` |
| `gn` | AutoSkill | `use-skill`, `pet-request`, `Save Skill`, `Đánh Khi Đệ Cần` |
| `et` | AutoFocus | `Cài Đặt Mục Tiêu`, `Chọn NPC/Quái/Vật Phẩm/Nhân Vật/Đệ Tử/Pet` |
| `fz` | AutoMove | `auto-move-to-nrd`, `anti-disconnect`, `auto-jump`, `Tối Ưu Tọa Độ Người Và Boss` |
| `fu` | AutoMap | `auto_map`, các NPC dịch chuyển (Kaio, thần điện, Bill, Ngục tù, bang, Đại hội võ thuật) |
| `gc` | AutoPick | `auto_pick`, `throw-item`, `Nhặt Toàn Map`, `Lịch Sử Nhặt` |
| `fc` | AutoItem | `use-item-`, `auto_item`, `auto_equip_item`, `Fake Chỉ Số`, `Bán Nhanh` |
| `ga` | AutoPean | `request-pean`, `send-pean`, `colect-pean`, `auto_pean` |
| `gg` | AutoPoint | `up-point`, `20sd-200hp-120mp-500sd-1def` |
| `er` | AutoDisciple (up đệ) | `auto-up-pet`, `auto-flag-pet`, `Nhảy Tại Chỗ (Hỗ Trợ Up Đệ Kaioken)` |
| `ev` | AutoFusion | `auto-fusion`, `Hợp Thể Theo HP/Thời Gian` |
| `en` | AutoChat | `chat-public`, `chat-global`, `Dùng Loa Liên Server` |
| `ep`, `gu`, `gy` | AutoChatVip + thông báo boss | `auto_chat_vip`, `https://service.dungpham.com.vn/thong-bao`, danh sách tên boss |
| `eq` | AutoClose | `auto-close`, `Thoát Game Theo Sức Mạnh Đệ/Thời Gian Online/Mốc Thời Gian/Bảo Trì` |
| `em` | AutoCaptcha | `auto-captcha`, `<RSAKeyValue>`, `Data\keyAPI.ini`, `mua key api tại dungpham.com.vn` |
| `ls` | ProxySocket | `socks5`, `CONNECT {0}:{1} HTTP/1.1`, `Proxy-Authorization: Basic` |
| `gp` | AutoSkin | `auto_skin`, `Mod Skin`, `Mod Skin Đệ Tử` |
| `ew` | AutoGraphic | `auto_graphic`, `Màu Đầu/Thân/Chân/Aura...` |
| `gl` | AutoScreen | `auto_screen`, `Danh Sách Boss Trong Khu`, `Ẩn Người Chơi Khác` |
| `eu` | AutoFPS | `auto_fps`, `5 FPS` … `Không Giới Hạn` |
| `el` | AutoBackground | `auto_background`, `link drive` |
| `bu` | CrackBallScr (vòng quay tự động) | `Nhập số lượt quay:`, `Stop`, `Auto` |
| `hb` | PickStats | `Tổng Số Lượng Nhặt:`, `Trung Bình:`, `/h` |
| `hu` | UserLoginManager | `user_login`, `User Manager` |
| `he`, `hi`, `hv` | Chọn màu UI / mức cấu hình / menu nút skill | `Chọn Màu UI:`, `Chọn Cấu Hình:`, `Tự Động Dùng`, `Đóng Băng` |

**Game**

| Obf | Tên suy luận |
|---|---|
| `df` | GameScr |
| `be` | Char |
| `km` | Panel |
| `lj` | Service |
| `br` | Controller |
| `db` | GameCanvas |
| `jl` | Mob |
| `my` | TileMap |
| `md` | SmallImage |
| `jd` | LoginScr |
| `lh` | ServerListScreen |
| `lv` | Session_ME |
| `ii` | NewPanel |
| `ky` | RadarScr |
| `mo`, `mq`, `mr` | mResources tiếng Việt / Anh / Indonesia |
| `ix` | bộ gõ tiếng Việt (telex) |

## 5. Kết nối ra ngoài (tóm tắt)

Chi tiết ở tài liệu 02 và 04. Các địa chỉ có trong chuỗi:
- `https://service.dungpham.com.vn/thong-bao` (thông báo boss)
- `https://captchadp.com.vn/` (bán captcha) và key API trong `Data\keyAPI.ini`
- `http://112.213.94.23/mod/server_extra.php` (danh sách server thêm)
- `https://proxy.dungpham.com.vn/` (bán proxy)
- Google Docs và Google Drive (hướng dẫn, ảnh nền)
- `modnro.pro`, `vangnick.com`, `shopngocrong.vn`

Theo nguyên tắc mod của repo (`MODS.md` mục 0: không gửi dữ liệu ra ngoài), những phần này chỉ để tham khảo, không đem sang.
