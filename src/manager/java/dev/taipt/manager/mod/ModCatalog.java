package dev.taipt.manager.mod;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Mod features the manager can set (docs/control-manager/MODS.md section 5). The game side implements the same keys
 * in nro.ModControl; the hook publishes its keys as "modKeys" and the manager logs any difference.
 *
 * The list order is the apply order: parameters before the switches that use them, ats before ts.
 */
public final class ModCatalog {
    public enum Type { BOOL, INT, TEXT, NAMES, ENUM }

    public enum Tier {
        SAFE(""),
        CONSUMES("tiêu item"),
        /** Spends gems/gold or gives items away: confirmation on save, per-session caps (MODS.md 5.1). */
        SPENDS("tiêu tài nguyên");

        public final String badge;

        Tier(String badge) {
            this.badge = badge;
        }
    }

    public static final class Feature {
        public final String key;
        public final String section;
        public final String label;
        public final Type type;
        public final int min;
        public final int max;
        public final String def;
        public final Tier tier;
        /** Turns itself off by design (no mobs, no item...): drift is shown as "đã tự tắt", never re-applied. */
        public final boolean selfOff;
        /** Timed buff item: has a buffer in seconds, key + ".buf" (MODS.md 4.4). */
        public final boolean timed;
        /** When the value is within the game's own mechanics (MODS.md 2.9); "" when always. */
        public final String mechanics;
        public final String note;
        /** ENUM only: "value|label" pairs. */
        public String[] options = new String[0];
        /** BOOL option (not a card's main switch) that the game has on until told otherwise. */
        public boolean onByDefault;

        Feature(String key, String section, String label, Type type, int min, int max, String def, Tier tier,
                boolean selfOff, boolean timed, String mechanics, String note) {
            this.key = key;
            this.section = section;
            this.label = label;
            this.type = type;
            this.min = min;
            this.max = max;
            this.def = def;
            this.tier = tier;
            this.selfOff = selfOff;
            this.timed = timed;
            this.mechanics = mechanics;
            this.note = note;
        }

        /** @return null when valid, else why not */
        public String check(String value) {
            if (type == Type.BOOL) {
                return "0".equals(value) || "1".equals(value) ? null : "phải là 0 hoặc 1";
            }
            if (type == Type.ENUM) {
                for (String o : options) {
                    if (o.startsWith(value + "|")) return null;
                }
                return "không phải lựa chọn hợp lệ";
            }
            if (type == Type.NAMES) {
                return value.indexOf(';') < 0 && value.indexOf('\n') < 0 ? null : "tên cách nhau bằng dấu phẩy";
            }
            if (type == Type.TEXT) {
                return value.matches("\\s*(\\d+\\s*(,\\s*\\d+\\s*)*)?") ? null : "dạng 225, 226, 227";
            }
            try {
                int n = Integer.parseInt(value);
                return n < min || n > max ? "phải trong " + min + ".." + max : null;
            } catch (NumberFormatException e) {
                return "không phải số";
            }
        }

        /** Whether this value is outside the game's mechanics (MODS.md 2.9), for a warning; never blocks. */
        public boolean outsideMechanics(String value) {
            if (key.equals("speed")) {
                return Integer.parseInt(value) > 4;
            }
            if (key.equals("tg")) {
                return Integer.parseInt(value) > 60;
            }
            if (key.equals("td")) {
                return Integer.parseInt(value) < 40;
            }
            if (key.equals("tdltbuy")) {
                return "1".equals(value); // no stock automation buys with gems
            }
            return false;
        }
    }

    public static final int DEFAULT_BUFFER_SEC = 5;

    /**
     * The buffer of a timed feature when the group does not set one. Máy dò capsule kì bí (379): its effect lasts
     * about 5 min after the icon's countdown ends (seen by the user on Vũ trụ 15), so it is used again 300 s later.
     */
    public static int defaultBuffer(String key) {
        return key.equals("amd") ? 300 : DEFAULT_BUFFER_SEC;
    }

    private static final List<Feature> ALL;
    private static final Map<String, Feature> BY_KEY = new LinkedHashMap<>();

    static {
        List<Feature> l = new ArrayList<>();
        // parameters first
        l.add(num("speed", "Di chuyển", "Tốc chạy", 1, 8, "4", "trong cơ chế khi ≤ tốc server gửi (thường 4)",
            "Server đo thời gian di chuyển (CHECK_MOVE)"));
        l.add(num("tg", "Di chuyển", "Tốc game (0–100, cao = nhanh)", 0, 100, "60", "trong cơ chế khi ≤ 60",
            "Như \"Tốc Game\" của mod: mỗi khung hình dài 100 − giá trị (ms); game gốc là 60. Cùng một biến với "
                + "\"Độ dài khung hình\" ở thẻ Cấu hình đồ hoạ: một nhóm chỉ quản lý một trong hai"));
        l.add(num("td", "Nhẹ máy", "Độ dài khung hình (ms)", 0, 100, "40", "trong cơ chế khi ≥ 40 ms",
            "Lớn hơn 40 làm game chậm lại, đỡ CPU khi chạy nhiều slot"));
        l.add(num("kts", "Đánh quái", "Bán kính tàn sát (px, -1 = không giới hạn)", -1, 5000, "-1", "",
            "Tâm là vị trí nhân vật lúc áp"));
        l.add(num("x", "Nhặt đồ", "Khoảng cách nhặt (px)", 1, 1000, "150", "", ""));
        l.add(num("ahsmax", "Hồi sinh", "Hồi sinh bằng ngọc: tối đa mỗi phiên", 0, 50, "3", "",
            "Đăng nhập lại mới đếm lại"));
        l.add(new Feature("keepnames", "Mục tiêu", "Tên mục tiêu (người, boss, quái), cách nhau bằng dấu phẩy", Type.NAMES,
            0, 0, "", Tier.SAFE, false, false, "", "Ví dụ tên nhân vật của tài khoản khác trong nhóm"));
        Feature petmode = new Feature("petmode", "Đệ tử", "Trạng thái đệ", Type.ENUM, -1, 3, "1", Tier.SAFE, false, false,
            "", "Gửi 1 lần mỗi khi khác, như chọn trong bảng đệ tử");
        petmode.options = new String[] {"-1|Giữ nguyên", "0|Đi theo", "1|Bảo vệ", "2|Tấn công", "3|Về nhà"};
        l.add(petmode);
        l.add(num("petgoalm", "Đệ tử", "Đệ đủ sức mạnh (triệu) thì dừng và thoát (0 = tắt)", 0, 2000000, "0", "",
            "Manager tắt các auto rồi đóng slot; không đăng nhập lại tài khoản đó trong phiên manager"));
        l.add(num("eatpct", "Đậu thần", "Ăn đậu khi HP hoặc KI sư phụ ≤ %", 0, 90, "20", "trong cơ chế ở 20 % khi có TDLT", ""));
        l.add(num("petpct", "Đậu thần", "Ăn đậu khi HP đệ ≤ % (0 = tắt)", 0, 90, "0", "", "Một hạt đậu hồi cả sư phụ và đệ"));
        l.add(num("beanreserve", "Đậu thần", "Giữ lại ít nhất N đậu", 0, 999, "5", "", ""));
        l.add(num("beanmax", "Đậu thần", "Ăn tối đa N đậu mỗi giờ", 0, 360, "60", "", "Game giới hạn 1 hạt / 10 s"));
        l.add(num("donatereserve", "Đậu thần", "Cho đậu: giữ lại N đậu trong rương", 0, 999, "10", "", ""));
        l.add(num("donatemax", "Đậu thần", "Cho đậu: tối đa mỗi phiên", 0, 500, "20", "", ""));
        l.add(num("tdltmin", "TDLT", "TDLT: số item 521 giữ trong túi", 0, 10, "1", "", ""));
        l.add(num("tdltrefill", "TDLT", "TDLT: đi mua khi hiệu lực còn ≤ N phút", 1, 500, "30", "", ""));
        l.add(num("tdltmax", "TDLT", "TDLT: mua tối đa mỗi phiên", 0, 20, "2", "", ""));
        l.add(new Feature("sellids", "Bán / vứt đồ", "Bán đồ: id item cần bán", Type.TEXT, 0, 0, "", Tier.SAFE, false,
            false, "", "Bắt buộc nhập; không bao giờ bán đồ có sao, +N, set, \"không giao dịch\""));
        l.add(num("sellfree", "Bán / vứt đồ", "Bán đồ: đi bán khi còn ≤ N ô trống", 0, 20, "0", "", ""));
        l.add(num("sellmax", "Bán / vứt đồ", "Bán đồ: tối đa mỗi phiên", 0, 1000, "200", "", ""));
        l.add(new Feature("dropids", "Bán / vứt đồ", "Vứt đồ: id item cần vứt", Type.TEXT, 0, 0, "", Tier.SAFE, false,
            false, "", "Chỉ khi túi đầy; không vứt ở map 21–23"));
        l.add(num("dropfree", "Bán / vứt đồ", "Vứt đồ: vứt khi còn ≤ N ô trống", 0, 20, "0", "", ""));
        l.add(num("dropmax", "Bán / vứt đồ", "Vứt đồ: tối đa mỗi phiên", 0, 500, "50", "", ""));
        l.add(new Feature("bossnames", "Boss", "Tên boss theo dõi, cách nhau bằng dấu phẩy", Type.NAMES, 0, 0, "", Tier.SAFE,
            false, false, "", "Dùng cho thông báo, dò khu, tấn công và focus boss"));
        l.add(num("bosshp", "Boss", "Tấn công boss theo tên khi HP ≤", 1, Integer.MAX_VALUE, "1", "", ""));
        l.add(choice("bosszone", "Boss", "Dò khu tìm boss theo thứ tự", "0", "", "0|Từ trên xuống", "1|Từ dưới lên",
            "2|Ngẫu nhiên"));
        l.add(choice("bossmode", "Boss", "Tấn công boss", "0", "", "0|Mọi boss", "1|Theo tên và HP"));
        l.add(choice("kokmode", "Đệ tử", "Up đệ Kaioken: cách", "0", "", "0|Nhảy lên xuống", "1|Di chuyển tới quái"));
        l.add(choice("koktarget", "Đệ tử", "Up đệ Kaioken: tới quái", "0", "", "0|Mọi quái", "1|Loại quái chỉ định"));
        l.add(choice("kokmove", "Đệ tử", "Up đệ Kaioken: kiểu di chuyển", "0", "", "0|Chạy bộ", "1|Dịch chuyển", "2|A*"));
        l.add(new Feature("kokmobs", "Đệ tử", "Up đệ Kaioken: id loại quái chỉ định", Type.TEXT, 0, 0, "", Tier.SAFE, false,
            false, "", "Id loại quái như ở \"chỉ đánh các loại quái\" của Tàn sát"));
        l.add(choice("petcallhit", "Đệ tử", "Khi đệ gọi, đánh", "0", "Không có tác dụng khi \"Đánh 1 quái khi đệ gọi\" đang bật (nó trả lời tiếng gọi trước)",
            "0|Không", "1|Sư phụ", "2|Đệ tử"));
        l.add(choice("pickmode", "Nhặt đồ", "Nhặt", "0", "", "0|Mọi món", "1|Theo id"));
        l.add(choice("pickmove", "Nhặt đồ", "Tới chỗ đồ bằng", "0", "", "0|Chạy bộ", "1|Dịch chuyển", "2|A*"));
        l.add(new Feature("pickids", "Nhặt đồ", "Id item nhặt (khi nhặt theo id)", Type.TEXT, 0, 0, "76, 188, 189, 190",
            Tier.SAFE, false, false, "", ""));
        l.add(new Feature("nopickids", "Nhặt đồ", "Id item không nhặt", Type.TEXT, 0, 0, "342, 343, 344, 345", Tier.SAFE,
            false, false, "", ""));
        l.add(choice("ttnlmode", "Đánh quái", "Auto TTNL: dùng khi", "0", "", "0|Hết hồi chiêu", "1|HP hoặc KI ≤ %"));
        l.add(num("ttnlpct", "Đánh quái", "Auto TTNL: % HP/KI", 1, 99, "50", "", ""));
        l.add(choice("ahsnmmode", "Hồi máu Namek", "Hồi máu khi", "0", "", "0|Hết hồi chiêu", "1|HP hoặc KI ≤ %"));
        l.add(num("ahsnmpct", "Hồi máu Namek", "% HP/KI", 1, 99, "50", "", ""));
        l.add(choice("atcmode", "Auto chat", "Kênh", "0", "", "0|Chat trong map", "1|Chat thế giới (≥ 5 ngọc)"));
        l.add(new Feature("atctext", "Auto chat", "Nội dung, các câu cách nhau bằng |", Type.NAMES, 0, 0, "", Tier.SAFE,
            false, false, "", "Gửi lần lượt từng câu"));
        l.add(num("atcdelay", "Auto chat", "Mỗi câu cách (ms)", 1000, 3600000, "6000", "", ""));
        l.add(new Feature("gsmname", "Đi theo", "Tên nhân vật đi theo", Type.NAMES, 0, 0, "", Tier.SAFE, false, false, "",
            "Nhận ra khi gặp nhân vật đó trong map lần đầu"));
        l.add(new Feature("bgpath", "Hiển thị", "Ảnh nền: đường dẫn file", Type.NAMES, 0, 0, "", Tier.SAFE, false, false, "",
            "Ảnh PNG trên máy"));
        l.add(num("bgcolor", "Hiển thị", "Màu nền (số RGB, -1 = mặc định)", -1, 0xFFFFFF, "-1", "", "Ví dụ 0 = đen"));
        l.add(new Feature("itemlist", "Item", "Dùng item theo danh sách: id-hiệu ứng, cách nhau bằng dấu phẩy", Type.NAMES, 0,
            0, "", Tier.CONSUMES, false, false, "", "Ví dụ 381-2754: dùng item 381 khi không có hiệu ứng 2754"));
        l.add(num("offat", "Lịch", "Tắt lúc (giờ phút, ví dụ 2330)", 0, 2359, "2330", "", "Giờ Việt Nam"));
        l.add(num("onat", "Lịch", "Bật lại lúc (giờ phút, ví dụ 600)", 0, 2359, "600", "", "Có thể qua nửa đêm"));
        l.add(num("xmapdelay", "Di chuyển", "Đi map: nghỉ giữa hai bước (ms)", 500, 10000, "1000", "", ""));
        // switches; farm options before farm itself
        l.add(bool("petcall", "Đệ tử", "Đánh 1 quái khi đệ gọi \"sao sư phụ\"", Tier.SAFE, false,
            "Chỉ nghe đệ của mình; cũng đánh 1 lần nếu 15–25 phút chưa đánh; bỏ qua khi đang tàn sát"));
        l.add(bool("porata", "Đệ tử", "Giữ hợp thể Porata", Tier.SAFE, false,
            "Chỉ dùng bông tai khi chưa hợp thể (dùng khi đang hợp thể là tách ra)"));
        l.add(bool("eatbean", "Đậu thần", "Tự ăn đậu (sư phụ + đệ)", Tier.CONSUMES, false,
            "Qua đường ăn đậu của game; hết đậu khi có TDLT thì xin đậu như game"));
        l.add(bool("thudau", "Đậu thần", "Thu hoạch đậu khi ở nhà", Tier.SAFE, false,
            "Chọn đúng \"Thu hoạch\", không bao giờ chọn mục tốn ngọc (bản mod có thể tiêu ngọc khi cây đang nâng cấp)"));
        l.add(bool("xindau", "Đậu thần", "Xin đậu bang", Tier.SAFE, false, "Khi ít đậu và chưa có yêu cầu đang mở, 5 phút / lần"));
        l.add(new Feature("chodau", "Đậu thần", "Cho đậu tài khoản mình trong bang", Type.BOOL, 0, 1, "1", Tier.SPENDS,
            false, false, "", "Chỉ cho tài khoản do manager quản lý, lấy từ rương, giữ lại một ít"));
        l.add(bool("tdlt", "TDLT", "Dùng TDLT (521) khi hết hiệu lực", Tier.CONSUMES, false,
            "Không dùng khi còn hiệu lực (dùng lại là tắt); TDLT cho phép Tàn sát v2 dịch chuyển tới quái"));
        l.add(new Feature("tdltbuy", "TDLT", "Mua TDLT ở Santa khi hết", Type.BOOL, 0, 1, "1", Tier.SPENDS, false, false,
            "mua tự động là ngoài cơ chế (tiêu ngọc không có người)",
            "Đi bộ tới Santa (map 5), mở \"Cửa hàng\", xem giá, mua từng cái theo phản hồi server, rồi quay lại"));
        l.add(new Feature("drop", "Bán / vứt đồ", "Vứt đồ rác khi túi đầy", Type.BOOL, 0, 1, "1", Tier.SPENDS, false,
            false, "", "Từng món, xác nhận đúng ô đã yêu cầu"));
        l.add(new Feature("sell", "Bán / vứt đồ", "Đi bán đồ khi túi đầy", Type.BOOL, 0, 1, "1", Tier.SPENDS, false,
            false, "", "Đi bộ tới shop làng nhà, mở \"Cửa hàng\", bán từng món, rồi quay lại chỗ cũ"));
        l.add(new Feature("ahs", "Hồi sinh", "Hồi sinh bằng ngọc", Type.BOOL, 0, 1, "1", Tier.SPENDS, false, false,
            "", "Một lần mỗi lần chết, sau 1,5–2,5 s, cần ≥ 2 ngọc; dừng khi đủ số lần tối đa"));
        l.add(bool("farmsuper", "Đánh quái", "đánh cả siêu quái", Tier.SAFE, false, ""));
        l.add(bool("dbq", "Đánh quái", "Đóng băng quái", Tier.SAFE, false,
            "Mọi quái đứng yên ở điểm sinh, mọi hành tinh, không cần skill. Quái chỉ đi lại ở phía client; server vẫn "
                + "cho quái đánh như thường"));
        for (int i = 0; i < SkillNames.PLANETS.length; i++) {
            l.add(new Feature("farmskill" + i, "Đánh quái", "skill " + SkillNames.PLANETS[i] + " (theo thứ tự ưu tiên)",
                Type.TEXT, 0, 0, i == 1 ? "17" : "", Tier.SAFE, false, false, "",
                "Để trống = tự chọn skill sát thương cao nhất. Dùng skill đầu tiên trong danh sách đã hồi xong; "
                    + "skill không có trên thanh thì bỏ qua" + (i == 1 ? ". Mặc định Namek: Đấm Liên hoàn (17)" : "")));
        }
        l.add(new Feature("farmmobs", "Đánh quái", "chỉ đánh các loại quái", Type.TEXT, 0, 0, "", Tier.SAFE,
            false, false, "", "Để trống = mọi quái. Chọn trong danh sách quái của các map mà nhân vật đã vào"));
        l.add(bool("farmhop", "Đánh quái", "tự đổi khu", Tier.SAFE, false,
            "Đổi khu khi hết quái sống 45 s, khi có boss, hoặc khi khu khác đánh được nhiều quái hơn (đo theo tỉ lệ quái "
                + "sống đủ lâu để đòn của mình tới server). Thử khu mới tối đa 3 phút một lần, mỗi lần một yêu cầu như người chơi"));
        l.add(bool("farmrest", "Đánh quái", "nghỉ khi máu thấp", Tier.SAFE, false,
            "Máu dưới 30 % hoặc sắp chết mà không có đậu hồi: ngừng đánh, đứng xa quái tới khi máu lên lại (50 % khi "
                + "không có đậu, 80 % khi có). Tắt: cứ đánh tiếp, hợp nhân vật có hút máu. Ăn đậu là setting riêng"));
        l.add(bool("farm", "Đánh quái", "Tàn sát", Tier.SAFE, false,
            "Đánh quái tới khi chết, ra đòn nhanh nhất có thể để gây nhiều sát thương nhất. Có TDLT thì dịch chuyển tới quái "
                + "và gửi đòn ngay; không có TDLT thì đi bộ và ra đòn như client gốc. Tự nhặt đồ của mình; tắt Tàn sát cũ, "
                + "tự đánh, auto nhặt của mod và vòng tự đánh TDLT khi bật. Bán kính = kts"));
        l.add(bool("gb", "Di chuyển", "Goback (về chỗ cũ khi chết)", Tier.SAFE, false, ""));
        l.add(bool("ttnl", "Đánh quái", "Auto TTNL", Tier.SAFE, false, "Cần skill TTNL trên thanh"));
        l.add(bool("ak", "Mục tiêu", "Tự đánh mục tiêu đang chọn", Tier.SAFE, false,
            "Như bấm đánh hai lần trong game; không gửi gói đánh tự dựng"));
        l.add(bool("switch", "Mục tiêu", "Đổi lần lượt giữa các tên sau mỗi đòn", Tier.SAFE, false, ""));
        l.add(bool("keep", "Mục tiêu", "Khoá mục tiêu theo tên", Tier.SAFE, false,
            "Đánh người chỉ khi game cho phép (cờ PK); không có thì chờ"));
        l.add(bool("kok", "Đệ tử", "Up đệ Kaioken", Tier.SAFE, false, ""));
        l.add(bool("sz", "Di chuyển", "Về lại khu cũ sau khi mất kết nối", Tier.SAFE, false,
            "Sau khi tự đăng nhập lại và về tới map cũ, xin vào khu cũ như người chơi (tối đa 3 lần)"));
        l.add(bool("checklag", "Di chuyển", "Kiểm lag: đang Tàn sát mà 60 s không lên tiềm năng thì đăng nhập lại", Tier.SAFE, false,
            "Ngắt kết nối để manager tự đăng nhập lại; cần bật tự đăng nhập. Mỗi lần là một lần đăng nhập"));
        l.add(bool("onoff", "Lịch", "Tắt / bật theo giờ", Tier.SAFE, false,
            "Tới giờ tắt thì thoát; hết giờ thì manager đăng nhập lại. Thoát bằng tay thì lịch không tự đăng nhập lại"));
        l.add(bool("ahsnm", "Hồi máu Namek", "Tự hồi máu bằng skill Namek", Tier.SAFE, false, "Cần skill hồi máu (7)"));
        l.add(bool("cflag", "Sinh tồn", "Treo cờ chống PK", Tier.SAFE, false,
            "Bật cờ khi không ai trong map có cờ, bỏ cờ khi có người treo cờ"));
        l.add(bool("atc", "Auto chat", "Auto chat", Tier.SAFE, false, "Gửi công khai: người khác đọc được"));
        l.add(bool("gsm", "Đi theo", "Đi theo nhân vật (giảm sức mạnh)", Tier.SAFE, false,
            "Dịch chuyển tới nhân vật bằng Yardrat và focus vào đó; có người lạ trong map thì đứng đánh quái gần nhất"));
        l.add(bool("kvt", "Đệ tử", "Khoá vị trí (chỗ đứng lúc áp)", Tier.SAFE, false,
            "Lấy lại chỗ đứng mỗi lần áp mod hoặc đăng nhập lại, như bán kính tàn sát"));
        l.add(bool("annguoi", "Nhẹ máy", "Ẩn người chơi khác", Tier.SAFE, false, ""));
        l.add(bool("tdhs", "Nhẹ máy", "Ẩn hiệu ứng Thái dương hạ san", Tier.SAFE, false, ""));
        l.add(bool("bossnotice", "Boss", "Chỉ thông báo boss có tên trong danh sách", Tier.SAFE, false, ""));
        l.add(bool("bg", "Hiển thị", "Ảnh nền riêng", Tier.SAFE, false, ""));
        l.add(bool("view1", "Boss", "Thông báo boss", Tier.SAFE, false, ""));
        l.add(bool("sb", "Boss", "Dò khu tìm boss", Tier.SAFE, true, "Tự tắt khi tìm thấy"));
        l.add(bool("akb", "Boss", "Tấn công boss", Tier.SAFE, false, ""));
        l.add(bool("fb", "Boss", "Focus boss", Tier.SAFE, false, ""));
        l.add(bool("nb", "Boss", "Né boss", Tier.SAFE, false, ""));
        l.add(bool("anhat", "Nhặt đồ", "Auto nhặt", Tier.SAFE, false, ""));
        l.add(timed("amd", "Máy dò capsule kì bí (379)", "Chỉ dùng ở map Tương lai; quái rơi Viên Capsule kì bí"));
        l.add(timed("acn", "Cuồng nộ (381)", ""));
        l.add(timed("abh", "Bổ huyết (382)", ""));
        l.add(timed("abk", "Bổ khí (383)", ""));
        l.add(timed("agx", "Giáp xên (384)", ""));
        l.add(timed("aad", "Ẩn danh (385)", ""));
        l.add(timed("akt", "Khẩu trang (764)", ""));
        l.add(bool("cskb", "Item", "Mở Viên Capsule kì bí (380)", Tier.CONSUMES, true, "Bật cần có item; tự tắt khi hết"));
        l.add(bool("anho", "Item", "Auto nho (thể lực thấp)", Tier.CONSUMES, false, ""));
        l.add(bool("xdh", "Nhẹ máy", "Xoá đồ hoạ", Tier.SAFE, false, "Nên bật khi chạy nhiều slot"));
        l.add(bool("anquai", "Nhẹ máy", "Ẩn quái", Tier.SAFE, false, ""));
        l.add(bool("anitem", "Nhẹ máy", "Ẩn đồ rơi", Tier.SAFE, false, ""));
        l.add(bool("fx", "Nhẹ máy", "Xoá hiệu ứng (hào quang, bom, hợp thể)", Tier.SAFE, false, ""));
        l.add(bool("view2", "Hiển thị", "Người và boss trong map", Tier.SAFE, false, ""));
        l.add(bool("view3", "Hiển thị", "Thông tin sư phụ", Tier.SAFE, false, ""));
        l.add(bool("view4", "Hiển thị", "Thông tin đệ tử", Tier.SAFE, false, ""));
        l.add(bool("view5", "Hiển thị", "Thông tin up", Tier.SAFE, false, ""));
        l.add(bool("view6", "Hiển thị", "Check thông tin", Tier.SAFE, false, ""));
        ALL = Collections.unmodifiableList(l);
        for (Feature f : ALL) {
            BY_KEY.put(f.key, f);
        }
    }

    /**
     * A feature as the user sees it (MODS.md 6): one card holding the switches and parameters that belong together,
     * for example "Tàn sát v2" with its teleport, super-mob, zone and radius options.
     */
    public static final class Component {
        public final String id;
        public final String category;
        public final String title;
        /** The card's on/off switch, or null when each row has its own. */
        public final String mainKey;
        public final List<String> keys;
        public final String description;

        Component(String id, String category, String title, String mainKey, String description, String... keys) {
            this.id = id;
            this.category = category;
            this.title = title;
            this.mainKey = mainKey;
            this.description = description;
            this.keys = Collections.unmodifiableList(Arrays.asList(keys));
        }

        public List<Feature> features() {
            List<Feature> out = new ArrayList<>();
            for (String k : keys) out.add(BY_KEY.get(k));
            return out;
        }
    }

    /** The feature groups of the "Nhóm mod" tab, in the order the user asked for (docs/control-manager/enhance-plan.md). */
    public static final List<String> CATEGORIES = Collections.unmodifiableList(Arrays.asList(
        "Auto luyện tập", "Auto skill", "Auto map", "Auto boss", "Auto nhặt", "Auto đậu thần", "Auto item", "Auto up đệ",
        "Auto login", "Auto chat", "Cấu hình đồ hoạ", "Cấu hình hiển thị", "Khác"));

    private static final List<Component> COMPONENTS = Collections.unmodifiableList(Arrays.asList(
        new Component("farm", "Auto luyện tập", "Tàn sát", "farm",
            "Chọn quái theo đường đi và thời gian giết, đánh qua đường của game, tự nhặt đồ của mình.",
            "farm", "farmhop", "farmrest", "farmmobs", "farmsuper", "dbq", "farmskill0", "farmskill1", "farmskill2", "kts"),
        new Component("autohit", "Auto luyện tập", "Tự đánh", "ak",
            "Đánh mục tiêu đang chọn bằng skill đang chọn, như bấm đánh hai lần; không đánh hết quái trong map.", "ak"),
        new Component("goback", "Auto luyện tập", "Go back", "gb", "Về lại map và khu cũ khi rời đi (chết, bị đưa về nhà).",
            "gb"),
        new Component("ttnl", "Auto skill", "Auto TTNL", "ttnl", "", "ttnl", "ttnlmode", "ttnlpct"),
        new Component("namek", "Auto skill", "Hồi máu Namek", "ahsnm", "", "ahsnm", "ahsnmmode", "ahsnmpct"),
        new Component("move", "Auto map", "Di chuyển", null,
            "Đường đi ngắn nhất qua cổng map; capsule chọn ở \"Đi tới map…\" (đặc biệt > thường > đi).",
            "speed", "tg", "xmapdelay"),
        new Component("boss", "Auto boss", "Boss", null, "", "bossnames", "view1", "bossnotice", "sb", "bosszone", "akb",
            "bossmode", "bosshp", "fb", "nb"),
        new Component("target", "Auto boss", "Khoá mục tiêu", "keep", "Đánh và giữ mục tiêu theo tên (boss, người, quái).",
            "keep", "keepnames", "switch"),
        new Component("pick", "Auto nhặt", "Nhặt đồ", "anhat", "Không chạy khi Tàn sát bật (Tàn sát tự nhặt đồ của mình).",
            "anhat", "x", "pickmode", "pickmove", "pickids", "nopickids"),
        new Component("drop", "Auto nhặt", "Vứt đồ rác khi túi đầy", "drop", "", "drop", "dropids", "dropfree", "dropmax"),
        new Component("sell", "Auto nhặt", "Bán đồ khi túi đầy", "sell",
            "Đi bộ tới shop làng nhà, bán từng món, quay lại. Không bao giờ bán đồ sao/+N/set.",
            "sell", "sellids", "sellfree", "sellmax"),
        new Component("bean", "Auto đậu thần", "Đậu thần", "eatbean", "Một hạt hồi cả sư phụ và đệ; game cho 1 hạt / 10 s.",
            "eatbean", "eatpct", "petpct", "beanreserve", "beanmax", "thudau", "xindau", "chodau", "donatereserve",
            "donatemax"),
        new Component("buff", "Auto item", "Item buff", null,
            "Dùng lại sau khi hết hiệu lực + đệm + ngẫu nhiên 0–3 s.", "amd", "acn", "abh", "abk", "agx", "aad", "akt", "itemlist"),
        new Component("tdlt", "Auto item", "TDLT (tự động luyện tập)", "tdlt",
            "TDLT cho phép Tàn sát dịch chuyển tới quái như vòng tự đánh của game.",
            "tdlt", "tdltbuy", "tdltmin", "tdltrefill", "tdltmax"),
        new Component("capsule", "Auto item", "Capsule kì bí và nho", null, "", "cskb", "anho"),
        new Component("pet", "Auto up đệ", "Đệ tử", null, "", "petmode", "petcall", "petcallhit", "porata", "petgoalm", "kvt"),
        new Component("kaioken", "Auto up đệ", "Up đệ Kaioken", "kok", "", "kok", "kokmode", "koktarget", "kokmove", "kokmobs"),
        new Component("flag", "Auto up đệ", "Cờ chống PK", "cflag", "", "cflag"),
        new Component("relogin", "Auto login", "Sau khi mất kết nối", null,
            "Tự đăng nhập lại bật theo từng tài khoản (Sửa tài khoản).", "sz", "checklag"),
        new Component("schedule", "Auto login", "Lịch tắt / bật", "onoff", "", "onoff", "offat", "onat"),
        new Component("chat", "Auto chat", "Auto chat", "atc", "", "atc", "atcmode", "atctext", "atcdelay"),
        new Component("light", "Cấu hình đồ hoạ", "Cấu hình đồ hoạ", null, "Nên bật khi chạy nhiều slot.",
            "xdh", "anquai", "anitem", "annguoi", "fx", "tdhs", "td", "bg", "bgpath", "bgcolor"),
        new Component("views", "Cấu hình hiển thị", "Cấu hình hiển thị", null, "",
            "view2", "view3", "view4", "view5", "view6"),
        new Component("revive", "Khác", "Hồi sinh bằng ngọc", "ahs", "", "ahs", "ahsmax"),
        new Component("follow", "Khác", "Đi theo nhân vật", "gsm", "", "gsm", "gsmname")));

    public static List<Component> components() {
        return COMPONENTS;
    }

    private ModCatalog() {
    }

    public static List<Feature> all() {
        return ALL;
    }

    /** @return the feature for a key, also for "<key>.buf"; null when unknown */
    public static Feature get(String key) {
        int dot = key.indexOf('.');
        return BY_KEY.get(dot < 0 ? key : key.substring(0, dot));
    }

    public static List<String> keys() {
        return new ArrayList<>(BY_KEY.keySet());
    }

    /**
     * The command arguments for the hook: key, value pairs in apply order, each buffer right before its buff.
     * Unknown keys and invalid values are dropped.
     */
    public static List<String> applyArgs(Map<String, String> values) {
        List<String> out = new ArrayList<>();
        for (Feature f : ALL) {
            String v = values.get(f.key);
            if (v == null || f.check(v) != null) {
                continue;
            }
            if (f.timed) {
                String buf = values.getOrDefault(f.key + ".buf", String.valueOf(defaultBuffer(f.key)));
                out.addAll(Arrays.asList(f.key + ".buf", validBuffer(buf)));
            }
            out.add(f.key);
            out.add(f.type == Type.TEXT ? v.replaceAll("\\s", "")
                : f.type == Type.NAMES ? v.trim().replaceAll("\\s*,\\s*", ",") : v); // as the game reports it
        }
        return out;
    }

    static String validBuffer(String v) {
        try {
            return String.valueOf(Math.max(0, Math.min(3600, Integer.parseInt(v))));
        } catch (NumberFormatException e) {
            return String.valueOf(DEFAULT_BUFFER_SEC);
        }
    }

    private static Feature on(Feature f) {
        f.onByDefault = true;
        return f;
    }

    private static Feature bool(String key, String section, String label, Tier tier, boolean selfOff, String note) {
        return new Feature(key, section, label, Type.BOOL, 0, 1, "1", tier, selfOff, false, "", note);
    }

    private static Feature timed(String key, String label, String note) {
        return new Feature(key, "Item buff", label, Type.BOOL, 0, 1, "1", Tier.CONSUMES, false, true,
            "dùng sau khi hết hiệu lực + đệm + 0–3 s", note);
    }

    private static Feature choice(String key, String section, String label, String def, String note, String... options) {
        Feature f = new Feature(key, section, label, Type.ENUM, 0, options.length - 1, def, Tier.SAFE, false, false, "", note);
        f.options = options;
        return f;
    }

    private static Feature num(String key, String section, String label, int min, int max, String def,
                               String mechanics, String note) {
        return new Feature(key, section, label, Type.INT, min, max, def, Tier.SAFE, false, false, mechanics, note);
    }
}
