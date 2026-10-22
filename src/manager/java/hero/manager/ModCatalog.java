package hero.manager;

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
    public enum Type { BOOL, INT, TEXT, NAMES }

    public enum Tier {
        SAFE(""),
        CONSUMES("tiêu item"),
        /** Spends gems/gold or gives items away: confirmation on save, per-session caps (MODS.md 5.1). */
        SPENDS("tiêu ngọc");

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

    private static final List<Feature> ALL;
    private static final Map<String, Feature> BY_KEY = new LinkedHashMap<>();

    static {
        List<Feature> l = new ArrayList<>();
        // parameters first
        l.add(num("speed", "Di chuyển", "Tốc chạy", 1, 8, "4", "trong cơ chế khi ≤ tốc server gửi (thường 4)",
            "Server đo thời gian di chuyển (CHECK_MOVE)"));
        l.add(num("td", "Nhẹ máy", "Độ dài khung hình (ms)", 0, 100, "40", "trong cơ chế khi ≥ 40 ms",
            "Lớn hơn 40 làm game chậm lại, đỡ CPU khi chạy nhiều slot"));
        l.add(num("kts", "Đánh quái", "Bán kính tàn sát (px, -1 = không giới hạn)", -1, 5000, "-1", "",
            "Tâm là vị trí nhân vật lúc áp"));
        l.add(num("x", "Nhặt đồ", "Khoảng cách nhặt (px)", 1, 1000, "150", "", ""));
        l.add(num("ahsmax", "Hồi sinh", "Hồi sinh bằng ngọc: tối đa mỗi phiên", 0, 50, "3", "",
            "Đăng nhập lại mới đếm lại"));
        l.add(new Feature("keepnames", "Mục tiêu", "Tên mục tiêu (người, boss, quái), cách nhau bằng dấu phẩy", Type.NAMES,
            0, 0, "", Tier.SAFE, false, false, "", "Ví dụ tên nhân vật của tài khoản khác trong nhóm"));
        l.add(num("petmode", "Đệ tử", "Trạng thái đệ: -1 giữ nguyên, 0 đi theo, 1 bảo vệ, 2 tấn công, 3 về nhà", -1, 3,
            "1", "", "Gửi 1 lần mỗi khi khác, như chọn trong bảng đệ tử"));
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
        l.add(bool("farmtele", "Đánh quái", "Tàn sát v2: dịch chuyển tới quái khi có TDLT", Tier.SAFE, false,
            "Chỉ dịch chuyển khi TDLT đang hiệu lực, như vòng tự đánh của game; không có TDLT thì đi bộ"));
        l.add(bool("farmsuper", "Đánh quái", "Tàn sát v2: đánh cả siêu quái", Tier.SAFE, false, ""));
        l.add(bool("farmzone", "Đánh quái", "Tàn sát v2: sang khu vắng nhất", Tier.SAFE, false,
            "Khi bắt đầu và mỗi lần sang map; mở danh sách khu rồi gửi 1 yêu cầu, cách nhau ≥ 10 s như người chơi"));
        l.add(bool("farm", "Đánh quái", "Tàn sát v2", Tier.SAFE, false,
            "Chọn quái theo đường đi + thời gian giết, đánh qua đường của client gốc, tự nhặt đồ của mình; "
                + "tắt Tàn sát cũ, tự đánh, auto nhặt của mod và vòng tự đánh TDLT khi bật. Bán kính = kts"));
        l.add(bool("gb", "Di chuyển", "Goback (về chỗ cũ khi chết)", Tier.SAFE, false, ""));
        l.add(bool("ats", "Đánh quái", "Auto skill", Tier.SAFE, true, "Danh sách skill để trong game, theo từng tài khoản"));
        l.add(bool("ts", "Đánh quái", "Tàn sát", Tier.SAFE, true, "Tự tắt nếu danh sách skill rỗng"));
        l.add(bool("ttnl", "Đánh quái", "Auto TTNL", Tier.SAFE, false, "Cần skill TTNL trên thanh"));
        l.add(bool("ak", "Mục tiêu", "Tự đánh mục tiêu đang chọn", Tier.SAFE, false,
            "Như bấm đánh hai lần trong game; không gửi gói đánh tự dựng"));
        l.add(bool("switch", "Mục tiêu", "Đổi lần lượt giữa các tên sau mỗi đòn", Tier.SAFE, false, ""));
        l.add(bool("keep", "Mục tiêu", "Khoá mục tiêu theo tên", Tier.SAFE, false,
            "Đánh người chỉ khi game cho phép (cờ PK); không có thì chờ"));
        l.add(bool("kok", "Đệ tử", "Up đệ Kaioken", Tier.SAFE, false, "Danh sách quái để trong game"));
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
                String buf = values.getOrDefault(f.key + ".buf", String.valueOf(DEFAULT_BUFFER_SEC));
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

    private static Feature bool(String key, String section, String label, Tier tier, boolean selfOff, String note) {
        return new Feature(key, section, label, Type.BOOL, 0, 1, "1", tier, selfOff, false, "", note);
    }

    private static Feature timed(String key, String label, String note) {
        return new Feature(key, "Item buff", label, Type.BOOL, 0, 1, "1", Tier.CONSUMES, false, true,
            "dùng sau khi hết hiệu lực + đệm + 0–3 s", note);
    }

    private static Feature num(String key, String section, String label, int min, int max, String def,
                               String mechanics, String note) {
        return new Feature(key, section, label, Type.INT, min, max, def, Tier.SAFE, false, false, mechanics, note);
    }
}
