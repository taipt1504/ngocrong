# Task: Enhance UI/UX control manager:

## Các nhóm mod cần tổ chứ ở control manager:
- Auto luyện tập: nhóm này sẽ gồm các tính năng sau
  - Tàn sát: bật tắt tính năng tàn sát
  - Cho phép setup ngưỡng HP cần tấn công: trên bao nhiêu, dưới bao nhiêu - default setup ngưỡng mà nhân vật luôn đánh được trong toàn bộ map
  - Tự đánh: tính năng này sẽ tự động dùng skill hiện tại mà nhân vật đang select để đánh mục tiêu đang chọn - "không phải tàn sát đánh hết mục tiêu trong map"
  - Tự động đổi khu khi hết quái: tự động đổi sang map ít người nhanh khi map hiện tại hết quái
  - Chỉ chỉ định quái để đánh: lựa chọn các loại quái trong map để đánh
  - Chọn đánh siêu quái: chọn có đánh siêu quái hay không
  - Chọn đóng băng quái: chọn có đóng băng quái trong map hay không
  - Go back: thực hiện di chuyển trở lại map hiện tại khi tính năng được chọn, có 2 option:
    - Chọn trở lại bình thường: là chỉ di chuyển trở lại khu và map trước đó khi tính năng được bật
    - Chọn trở lại đúng vị trí: là chỉ di chuyển trở lại khu và map và đúng chính xác vị trí trước đó khi tính năng được bật
  - Chọn skill để auto luyện tập: cho phép chọn các skills để auto luyện tập ở các hành tinh
- Auto skill: nhóm này cho phép người chơi chọn các skill cần để dùng ở các hành tinh - tương tự như tính năng "Chọn skill để auto luyện tập" trong nhóm "Auto luyện tạp" nhưng sẽ support thêm cho người chơi không dùng auto luyện tập
  - Đóng băng: các skill được đồng băng thì người dùng sẽ không thể action trên các skill này
  - Skill được chọn: auto dùng skill này cho người chơi khi nó đc hồi chiêu
- Auto map: nhóm này cho phép người chơi auto đi đến một map được chỉ định, việc di chuyển bằng logic lựa chọn các phương tiện di chuyển sau:
  - Di chuyển thông thường: thuật toán chọn quản đường đi ngắn nhắn tới map được chỉ định, và việc di chuyển bằng việc dịch chuyển qua các map không đi hay bay như thông thường
  - Chọn di chuyển bằng capsule đặc biệt: thuật toán di chuyển tới map gần nhất với map được chỉ định sau đó áp dụng thuật toán như "Di chuyển thông thường"
  - Chọn di chuyển bằng capsule thường: thuật toán tương tự "Chọn di chuyển bằng capsule đặc biệt"
  -> Độ ưu tiên cho các phương tiện khi người dùng chọn các phương tiện "Chọn di chuyển bằng capsule đặc biệ" > "Chọn di chuyển bằng capsule thường" > "Di chuyển thông thường".
- Auto boss: nhóm này cho phép người chơi thực hiện đánh/săn boss một các auto theo cấu hình:
  - Cấu hình boss cần auto đánh: lựa chọn các boss cần auto đánh trong khu khi có boss xuất hiện - đồng thời khoá mục tiêu các boss này
  - Rà boss: các account trong nhóm tính năng này sẽ thực hiện đứng ở các khu khác nhau và khi boss xuất hiện ở một khu mà có account trong nhóm này thì tất cả các account khác trong nhóm auto chuyển qua khu đó
  - Auto chọn skill để săn boss: tương tự như tính năng "Chọn skill để auto luyện tập" trong nhóm "Auto luyện tạp", tính năng dùng setup các skill mà người chơi muốn dùng khi săn boss
- Auto nhặt: nhóm tính năng cho phép người chơi chọn các item auto cần nhật, item auto skip không nhật trong map, và cho phép người chơi chọn item cần auto bỏ
  - Nhập id/chọn các item cần auto nhặt
  - Nhập id/chọn các item cần auto skip không nhặt
  - Nhập id/chọn các item cần auto bỏ trong hành trang
- Auto đậu thần: giữ nguyên theo nhóm tính năng này ở mod hiện tại
- Cấu hình đồ hoạ: đổi tên nhóm tính năng hiện tại ở mod "Nhẹ máy" -> "Cấu hình đồ hoạ" và mang tính năng setup "Nền" vào nhóm cầu hình đồ hoạt này
- Cấu hình hiển thị: đổi tên nhóm tính năng hiện tại ở mod "Bảng thông tin trong game" -> "Cấu hình hiển thị"
- Auto item: đây là nhóm tính năng cho phép người chơi auto dùng vật phẩm có trong hành trang, đang là version nâng cấp của tính năng "Item buff" hiện tại của mod:
  - Liệt toàn kê danh sách các item mà nhân vật có thể dùng để tôi ưu việc luyện tập, up đồ, up vật phẩm như cuồng nộ, gáp sên, máy dò, khẩu trang, cỏ, tdlt,... để từ đó người dùng chọn các item cần thiết để dùng
  - Đồng thời với mỗi item cho phép config thêm time buffer khi item hết thời gian countdown - như mod hiện tại
- Auto up đệ: nhóm này cho phép người dùng thực hiện auto treo up đệ:
  - Chọn skill tự động đánh quái gần nhất khi đệ tử yêu cầu sự phụ đánh
  - auto buff đậu khi đệ tử yêu cầu xin đậu
  - chống mất kết nối: bằng việc di chuyển rất ngắn để server không biết nhân vật đang treo
  - Up đệ kaioken: thực hiện nảy lên xuống tại một điểm để đệ tử không dùng kaioken lên quái
  - Đổi trạng thái đệ khi tới một ngưỡng sức mạnh được setup
  - Tự động tắt cờ khi bị đánh
  - Tự đông bật cờ khi không bị đánh trong vòng X phút - X được input qua config
  - Auto dùng item: tdlt và x2 tiềm năng sức mạnh cho đệ tử
  - Tự đông tách hợp thể
  - Chọn tráng thái cho đệ tử: bảo vệ, tấn công, về nhà, đi theo
- Auto login: cho phép người chơi auto login vào game khi bị disconnect
  - Bật tắt auto login
- Auto chat: giữ như hiện tại trong mod
- Lịch sử nhật: cho phép người chơi xem danh sách lịch sử nhật đồ trong up
  - Xem toàn bộ lịch nhật sử theo thời gian
  - Xem sô lượng group theo các vật phẩm nhật

## Yêu cầu:
1. Đối với tab Mod:
- Nghiên cứu, thực hiện build các tính năng mods mà tôi liệu kê như trên
- Sử dụng skills, tools, plugins, mcps nghiên cứu design UI/UX một cách đẹp dễ dùng và thân thiện với người chơi, thêm các icon, hình ảnh để trực quan hơn, ví dụ icon/hình các item trong game, boss,...
- Thực hiện build test các nhóm mods một các kĩ lượng và deep dive đảm bảo bảo các thuật toán, logic áp dụng cho các mod là best practice nhất, ví dụ dùng A/B test một nhóm mod có thể có 2 3 thuật toán, logic để implement thì chọn ra một thuật toán logic best practice nhất để áp dùng
- Các setting các nhóm mod cũng cần được persit nhầm support người chơi khi start control manager không bị mất config
2. Đối với tab Account:
- Cần design lại một cách chuyên nghiệp không show những thông tin thừa thãi không có tác dụng như "Quản lí nhiều tài khoản, nhóm mod, tự đăng nhập,..." như hình `/Users/taiphan/Documents/Projects/lab/nro-mod/docs/prompts/img.png`, chuyên nghiệp ở đầy là đi vào đúng trọng tâm, đúng cái cần show để người chơi nhận thiết thương hiệu, nhận biết đuọng ngay những tính năng mà mod support không cần giải thích dài dòng
- Hướng dẫn và cho phép người chơi setting JVM để tăng số lượng account có thể chơi cùng lúc - hiện tại đang giới hạn 10
- Logs cần chi theo tưng tab account để dễ dàng xem hơn là đang logs chung tất cả
- cho phép xem nhanh thông tin sư phụ, đệ tử, hành trang từ tab account
3. Đối với client game:
- Update lại UI/layout hành trang, hiện tại đang chia 2 tab 1 và 2 -> điều này gây khó cho việc dùng và quản lí, do đó cần chuyển thành layout 1 tab ở dạng MxN(M cột, N dòng)
- Ngoài ra nguyên cứu thêm về việc tối ưu UI/UX/Layout cho client game