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
        /** When the value is within the game's own mechanics (MODS.md 2.9); "" when always. */
        public final String mechanics;
        public final String note;
        /** ENUM only: "value|label" pairs. */
        public String[] options = new String[0];
        /** BOOL option (not a card's main switch) that the game has on until told otherwise. */
        public boolean onByDefault;
        /** Done by the manager itself (auto login, boss scan...): never sent to the game, not in the hook's keys. */
        public boolean managerOnly;

        Feature(String key, String section, String label, Type type, int min, int max, String def, Tier tier,
                boolean selfOff, String mechanics, String note) {
            this.key = key;
            this.section = section;
            this.label = label;
            this.type = type;
            this.min = min;
            this.max = max;
            this.def = def;
            this.tier = tier;
            this.selfOff = selfOff;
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
            if (type == Type.TEXT && key.equals("dropids")) { // MOD DP 250: "ID" or "ID-N" (expires in under N days)
                return value.matches("\\s*(\\d+(-\\d+)?\\s*(,\\s*\\d+(-\\d+)?\\s*)*)?") ? null : "dạng 225, 226-7";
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
            return false;
        }
    }

    private static final List<Feature> ALL;
    private static final Map<String, Feature> BY_KEY = new LinkedHashMap<>();

    static {
        List<Feature> l = new ArrayList<>();
        // parameters first
        l.add(num("speed", "Auto map", "Tốc chạy (0 = tốc server)", 0, 8, "8", "",
            "Mặc định 8 như MOD DP 250. 0 = dùng tốc server gửi (thường 4)"));
        l.add(new Feature("maplock", "Auto map", "Khóa đổi map", Type.BOOL, 0, 1, "0", Tier.SAFE, false, "",
            "Đứng ở cổng không tự sang map khác (trừ khi đang đi map), như MOD DP 250"));
        l.add(num("mapdelay", "Auto map", "Delay load map (ms)", 100, 10000, "1000", "",
            "Chờ sau khi nạp xong map rồi mới đi bước kế, như MOD DP 250 (mặc định 1000, tối thiểu 100)"));
        l.add(num("tg", "Cấu hình đồ hoạ", "Tốc game (0–100, cao = nhanh)", 0, 100, "60", "trong cơ chế khi ≤ 60",
            "Mỗi khung hình dài 100 − giá trị (ms); game gốc là 60. Thấp hơn làm game chậm lại, đỡ CPU khi chạy nhiều slot"));
        Feature petmode = new Feature("petmode", "Auto up đệ", "Trạng thái thường", Type.ENUM, -1, 3, "1", Tier.SAFE, false,
            "", "Gửi 1 lần mỗi khi khác, như chọn trong bảng đệ tử");
        petmode.options = new String[] {"-1|Giữ nguyên", "0|Đi theo", "1|Bảo vệ", "2|Tấn công", "3|Về nhà"};
        l.add(petmode);
        l.add(num("eathp", "Auto đậu thần", "Ăn đậu khi HP sư phụ dưới (0 = tắt)", 0, Integer.MAX_VALUE, "10", "",
            "Như MOD DP 250: ăn khi một trong bốn ngưỡng HP, KI (số hoặc %) bị vượt"));
        l.add(num("eatmp", "Auto đậu thần", "Ăn đậu khi KI sư phụ dưới (0 = tắt)", 0, Integer.MAX_VALUE, "10", "", ""));
        l.add(num("eatpct", "Auto đậu thần", "Ăn đậu khi %HP sư phụ dưới (0 = tắt)", 0, 100, "10", "", ""));
        l.add(num("eatmppct", "Auto đậu thần", "Ăn đậu khi %KI sư phụ dưới (0 = tắt)", 0, 100, "10", "", ""));
        l.add(num("pethp", "Auto đậu thần", "Ăn đậu khi HP đệ dưới (0 = tắt)", 0, Integer.MAX_VALUE, "0", "",
            "Một hạt đậu hồi cả sư phụ và đệ. Ngưỡng của đệ làm mod hỏi thông tin đệ (HTTT đệ tử)"));
        l.add(num("petmp", "Auto đậu thần", "Ăn đậu khi KI đệ dưới (0 = tắt)", 0, Integer.MAX_VALUE, "0", "", ""));
        l.add(num("petpct", "Auto đậu thần", "Ăn đậu khi %HP đệ dưới (0 = tắt)", 0, 100, "0", "", ""));
        l.add(num("petmppct", "Auto đậu thần", "Ăn đậu khi %KI đệ dưới (0 = tắt)", 0, 100, "0", "", ""));
        l.add(num("beanreserve", "Auto đậu thần", "Giữ lại ít nhất N đậu", 0, 999, "5", "", ""));
        l.add(new Feature("dropids", "Auto nhặt", "Item cần bỏ", Type.TEXT, 0, 0, "225, 226", Tier.SAFE, false, "",
            "Như MOD DP 250: mỗi 2 s bỏ một món, ở mọi map; \"ID-N\" chỉ bỏ món còn hạn dưới N ngày; chỉ giữ lại trang bị đã"
                + " đục lỗ / ép sao pha lê (tên \"N sao\" như Bí ngô 1 sao vẫn bỏ)"));
        l.add(new Feature("bossnames", "Auto boss", "Tên boss cần auto đánh, cách nhau bằng dấu phẩy", Type.NAMES, 0, 0, "",
            Tier.SAFE, false, "", "Dùng cho tấn công, khoá mục tiêu và thông báo boss"));
        l.add(new Feature("pickids", "Auto nhặt", "Item cần nhặt (không chọn = mọi món)", Type.TEXT, 0, 0, "", Tier.SAFE,
            false, "", ""));
        l.add(new Feature("pickall", "Auto nhặt", "Nhặt toàn map", Type.BOOL, 0, 1, "0", Tier.SAFE, false, "",
            "Nhặt đồ ở mọi chỗ trong map thay vì trong 50 px quanh nhân vật (MOD DP 250)"));
        l.add(new Feature("pickothers", "Auto nhặt", "Nhặt vật phẩm của người khác", Type.BOOL, 0, 1, "0", Tier.SAFE,
            false, "", "Nhặt cả đồ rơi của người khác (MOD DP 250)"));
        l.add(new Feature("nopickids", "Auto nhặt", "Item không nhặt", Type.TEXT, 0, 0, "342, 343, 344, 345", Tier.SAFE,
            false, "", ""));
        l.add(new Feature("atctext", "Auto chat", "Chat khu vực: nội dung, các câu cách nhau bằng |", Type.NAMES, 0, 0, "",
            Tier.SAFE, false, "", "Gửi lần lượt từng câu"));
        l.add(num("atcdelay", "Auto chat", "Chat khu vực: mỗi câu cách (ms)", 5000, 3600000, "5000", "",
            "Ít nhất 5 000 ms như MOD DP 250"));
        l.add(new Feature("atcwtext", "Auto chat", "Chat thế giới: nội dung, các câu cách nhau bằng |", Type.NAMES, 0, 0, "",
            Tier.SAFE, false, "", "Gửi lần lượt từng câu; mỗi câu tốn 5 ngọc"));
        l.add(num("atcwdelay", "Auto chat", "Chat thế giới: mỗi câu cách (ms)", 1000, 36000000, "60000", "",
            "Mặc định 60 000 ms như MOD DP 250"));
        l.add(new Feature("bgpath", "Cấu hình đồ hoạ", "Ảnh nền: đường dẫn file hoặc thư mục", Type.NAMES, 0, 0, "",
            Tier.SAFE, false, "", "Ảnh PNG/JPG trên máy; một thư mục thì đổi ảnh mỗi 60 s như MOD DP 250 (tối đa 20 ảnh)"));
        l.add(num("bgcolor", "Cấu hình đồ hoạ", "Màu nền (số RGB, -1 = mặc định)", -1, 0xFFFFFF, "-1", "", "Ví dụ 0 = đen"));
        l.add(new Feature("itemusems", "Auto item", "Item dùng tự động", Type.NAMES, 0, 0, "", Tier.CONSUMES, false, "", "Dùng lại sau khi hết hiệu lực + đệm (ms) + ngẫu nhiên 0–3 000 ms. Viên Capsule kì bí: mở khi có; Nho: ăn khi"
                + " thể lực thấp; Máy dò capsule: chỉ ở map Tương lai"));
        l.add(num("petgoal", "Auto up đệ", "Khi đệ đạt sức mạnh (triệu, 0 = tắt)", 0, 2000000, "0", "", ""));
        Feature goalMode = new Feature("petgoalmode", "Auto up đệ", "Thì chuyển đệ sang", Type.ENUM, 0, 3, "3", Tier.SAFE,
            false, "", "Thay cho trạng thái thường từ lúc đạt ngưỡng");
        goalMode.options = new String[] {"0|Đi theo", "1|Bảo vệ", "2|Tấn công", "3|Về nhà"};
        l.add(goalMode);
        l.add(num("flagonms", "Auto up đệ", "Bật lại cờ sau (ms không bị đánh)", 60000, 36000000, "300000", "",
            "Mặc định 5 phút như MOD DP 250"));
        l.add(num("fusehp", "Auto up đệ", "Hợp thể khi HP dưới (0 = tắt)", 0, Integer.MAX_VALUE, "0", "",
            "Như MOD DP 250 \"Hợp Thể Theo HP\": dùng bông tai Porata, mỗi lần cách ít nhất 1 s"));
        l.add(num("fusehppct", "Auto up đệ", "Hợp thể khi %HP dưới (0 = tắt)", 0, 100, "0", "", ""));
        l.add(num("fuseafter", "Auto up đệ", "Hợp thể sau (giây) kể từ lần tách", 1, 86400, "60", "", ""));
        l.add(num("unfuseafter", "Auto up đệ", "Tách hợp thể sau (giây) kể từ lần hợp thể", 1, 86400, "60", "", ""));
        for (int i = 0; i < SkillNames.PLANETS.length; i++) {
            l.add(new Feature("petcallskill" + i, "Auto up đệ", "Skill đánh giúp đệ " + SkillNames.PLANETS[i], Type.TEXT, 0, 0,
                "", Tier.SAFE, false, "", "Skill đầu tiên đã học trong danh sách; trống = skill tốn ít KI nhất"));
        }
        l.add(num("farmhpmin", "Auto luyện tập", "Chỉ đánh quái có HP tối đa từ (0 = không giới hạn)", 0,
            Integer.MAX_VALUE, "0", "", "So với HP đầy của quái, không phải HP đang còn"));
        l.add(num("farmhpmax", "Auto luyện tập", "Tới (0 = không giới hạn)", 0, Integer.MAX_VALUE, "0", "",
            "Để 0 cả hai: đánh mọi quái trong map"));
        Feature mapmove = new Feature("mapmove", "Auto map", "Di chuyển trong map", Type.ENUM, 0, 1, "1", Tier.SAFE, false,
            "khi Đi bộ hoặc có TDLT; ngoài cơ chế khi không có TDLT",
            "Cách tới cổng, NPC và chỗ cũ khi đi map, Go back: Dịch chuyển = nhảy thẳng tới (mỗi lần cách nhau ≥ 0,4 s), "
                + "server kéo lại thì nhảy ngắn 150 px rồi đi bộ; Đi bộ = đi như người chơi, kẹt thì nhảy, leo, đổi hướng. "
                + "Không ảnh hưởng Tàn sát");
        mapmove.options = new String[] {"0|Đi bộ", "1|Dịch chuyển"};
        l.add(mapmove);
        l.add(manager(num("mapgoal", "Auto map", "Map đích", -1, 999, "-1", "", "Tự đi tới khi vào game và khi áp nhóm")));
        // switches; farm options before farm itself
        l.add(bool("petcall", "Auto up đệ", "Đánh 1 quái khi đệ gọi \"sao sư phụ\"", Tier.SAFE, false,
            "Chỉ nghe đệ của mình; cũng đánh 1 lần nếu 15–25 phút chưa đánh; bỏ qua khi đang tàn sát"));
        l.add(bool("eatbean", "Auto đậu thần", "Tự ăn đậu (sư phụ + đệ)", Tier.CONSUMES, false,
            "Qua đường ăn đậu của game; hết đậu khi có TDLT thì xin đậu như game"));
        l.add(bool("thudau", "Auto đậu thần", "Thu hoạch đậu khi ở nhà", Tier.SAFE, false,
            "Chọn đúng \"Thu hoạch\", không bao giờ chọn mục tốn ngọc. Bật Tự ăn đậu mà túi còn ≤ số giữ lại thì lấy đậu"
                + " từ rương ra, mỗi giây một ô (MOD DP 250); không lấy khi đang bật Cho đậu"));
        l.add(new Feature("xindau", "Auto đậu thần", "Xin đậu bang", Type.BOOL, 0, 1, "1", Tier.SAFE, false, "",
            "Mỗi 305 s như MOD DP 250 (server cho xin 5 phút một lần); mặc định bật như DP"));
        l.add(bool("autopoint", "Auto cộng chỉ số", "Trạng thái", Tier.CONSUMES, false,
            "Cộng tiềm năng theo danh sách chỉ số; chờ server báo điểm mới rồi mới cộng tiếp"));
        l.add(new Feature("pointplan", "Auto cộng chỉ số", "Chỉ số", Type.TEXT, 0, 0, "20sd-200hp-120mp-500sd-1def",
            Tier.SAFE, false, "", "Mỗi bước là mức chỉ số gốc cần đạt: hp, mp (KI), sd (sức đánh), def (giáp)"));
        l.add(new Feature("chodau", "Auto đậu thần", "Cho đậu thành viên trong bang", Type.BOOL, 0, 1, "1", Tier.CONSUMES, // no spend sheet (MODS.md 0.7)
            false, "", "Cho mọi yêu cầu xin đậu của thành viên trong bang, không giới hạn. Game lấy đậu từ rương; rương hết"
                + " thì về nhà cất đậu từ hành trang vào rương rồi cho tiếp (bật Tự ăn đậu thì giữ lại chồng đậu nhiều nhất)"));
        l.add(bool("tdlt", "Auto item", "TDLT (521): dùng khi hết hiệu lực", Tier.CONSUMES, false,
            "Không dùng khi còn hiệu lực (dùng lại là tắt); TDLT cho phép Tàn sát dịch chuyển tới quái"));
        l.add(new Feature("drop", "Auto nhặt", "Item auto bỏ trong hành trang", Type.BOOL, 0, 1, "1", Tier.CONSUMES, false, // no spend sheet (MODS.md 0.7)
            "", "Từng món, xác nhận đúng ô đã yêu cầu"));
        l.add(bool("stashfull", "Auto nhặt", "Cất đồ vào rương khi đầy túi", Tier.SAFE, false,
            "Đang đánh mà túi còn ≤ 2 ô trống và có đồ đáng giữ (có sao, +N, set) thì về nhà, cất đúng các món đó vào rương,"
                + " rồi quay lại map, khu, chỗ cũ. Không bán, không vứt món nào. Rương đầy thì dừng và báo"));
        l.add(bool("farmsuper", "Auto luyện tập", "Đánh siêu quái", Tier.SAFE, false, "Tàn sát đánh cả siêu quái"));
        l.add(bool("dbq", "Auto luyện tập", "Đóng băng quái", Tier.SAFE, false,
            "Mọi quái đứng yên ở điểm sinh, mọi hành tinh, không cần skill. Quái chỉ đi lại ở phía client; server vẫn "
                + "cho quái đánh như thường"));
        for (int i = 0; i < SkillNames.PLANETS.length; i++) {
            l.add(new Feature("farmskill" + i, "Auto luyện tập", "Skill " + SkillNames.PLANETS[i] + " (theo thứ tự ưu tiên)",
                Type.TEXT, 0, 0, i == 1 ? "17" : "", Tier.SAFE, false, "",
                "Để trống = tự chọn skill sát thương cao nhất. Dùng skill đầu tiên trong danh sách đã hồi xong; "
                    + "skill không có trên thanh thì bỏ qua" + (i == 1 ? ". Mặc định Namek: Đấm Liên hoàn (17)" : "")));
        }
        for (int i = 0; i < SkillNames.PLANETS.length; i++) {
            l.add(new Feature("skilllock" + i, "Auto skill", "Skill đóng băng " + SkillNames.PLANETS[i], Type.TEXT, 0, 0,
                "", Tier.SAFE, false, "", "Chạm hoặc phím tắt vào skill này không có tác dụng"));
        }
        for (int i = 0; i < SkillNames.PLANETS.length; i++) {
            l.add(new Feature("autoskill" + i, "Auto skill", "Skill tự dùng " + SkillNames.PLANETS[i], Type.TEXT, 0, 0,
                "", Tier.SAFE, false, "",
                "Dùng khi hồi chiêu xong và đủ KI; TTNL khi HP hoặc KI ≤ 50 %, Trị thương khi HP < 70 %"));
        }
        for (int i = 0; i < SkillNames.PLANETS.length; i++) {
            l.add(new Feature("bossskill" + i, "Auto boss", "Skill săn boss " + SkillNames.PLANETS[i], Type.TEXT, 0, 0,
                "", Tier.SAFE, false, "", "Đánh boss bằng skill đầu tiên trong danh sách đã hồi xong"));
        }
        l.add(new Feature("farmmobs", "Auto luyện tập", "Chỉ đánh các loại quái", Type.TEXT, 0, 0, "", Tier.SAFE,
            false, "", "Để trống = mọi quái. Danh sách chỉ hiện quái của map nhân vật trong nhóm đang đứng (tích Hiện mọi map để xem hết)"));
        l.add(bool("farmhop", "Auto luyện tập", "Tự đổi khu", Tier.SAFE, false,
            "Đổi khu khi hết quái sống quá thời gian đợi, định kỳ nếu đặt, hoặc khi khu này ít quái đánh được (đo theo tỉ lệ "
                + "quái sống đủ lâu để đòn của mình tới server). Luôn sang khu ít người nhất; mỗi lần một yêu cầu như người chơi"));
        l.add(num("farmhopdead", "Auto luyện tập", "Đợi tối đa khi hết quái sống (ms)", 0, Integer.MAX_VALUE,
            "6200", "", "Tính từ lúc con quái cuối cùng chết: quá đúng thời gian này chưa có quái nào hồi thì đổi khu. "
                + "Server chính thức hồi quái 5 300–6 000 ms sau khi chết (đo ở map 6 và 94), nên mặc định 6 200; "
                + "đặt thấp hơn 5 300 thì hết quái là đổi khu ngay"));
        l.add(num("farmhopevery", "Auto luyện tập", "Đổi khu định kỳ (ms, 0 = tắt)", 0, 14400000, "0", "",
            "Ở một khu đủ thời gian này thì đổi khu, dù còn quái hay không (đánh chết quái đang đánh trước)"));
        l.add(bool("farm", "Auto luyện tập", "Tàn sát", Tier.SAFE, false,
            "Đánh quái tới khi chết, ra đòn nhanh nhất có thể để gây nhiều sát thương nhất. Có TDLT thì dịch chuyển tới quái "
                + "và gửi đòn ngay; không có TDLT thì đi bộ và ra đòn như client gốc. Tự nhặt đồ của mình. Gặp boss không có trong "
                + "danh sách Boss cần auto đánh thì đổi khu ngay, kể cả khi tắt Tự đổi khu; tắt Tàn sát cũ, "
                + "tự đánh, auto nhặt của mod và vòng tự đánh TDLT khi bật"));
        l.add(bool("hoisinh", "Auto luyện tập", "Tự hồi sinh bằng ngọc", Tier.CONSUMES, false, // no "Tiêu ngọc" sheet: turning it on is the confirmation (MODS.md 0.7)
            "Chết khi đang luyện tập (Tàn sát, TDLT, săn boss...) thì bấm \"Hồi sinh ngay (1 ngọc)\" của game và luyện "
                + "tập tiếp tại chỗ. Hết ngọc, server không hồi sinh, hoặc quá 10 lần trong 10 phút thì về nhà miễn phí như cũ"));
        l.add(choice("gb", "Auto luyện tập", "Trở lại", "1",
            "Về map và khu cũ khi bị đưa đi (chết, về nhà) và sau khi mất kết nối, đăng nhập lại",
            "0|Tắt", "1|Trở lại bình thường (map và khu)", "2|Trở lại đúng vị trí (map, khu và chỗ đứng)"));
        l.add(bool("evhunt", "Săn boss sự kiện", "Săn boss sự kiện", Tier.SAFE, false,
            "Đi các map có boss đã chọn, dò từng khu (5 s một khu, như người chơi), đánh tới khi boss chết bằng đường đánh"
                + " của game rồi nhặt đồ rơi của mình. Tắt Tàn sát, Tự đánh và Boss cần auto đánh trong lúc chạy"));
        l.add(on(bool("evzombie", "Săn boss sự kiện", "Zombie (nên săn: rơi cải trang, pet vĩnh viễn)", Tier.SAFE, false,
            "Khu 2 trở lên ở Nam Kamê, Thung lũng đen, Vách núi Aru; 10 triệu HP, mỗi đòn trừ một lượng cố định")));
        l.add(bool("evbima", "Săn boss sự kiện", "Bí ma (rơi Kẹo bàn tay)", Tier.SAFE, false,
            "Kẹo bàn tay cũng rơi khi đánh quái thường: Tàn sát + Auto nhặt (901) thường lợi hơn săn Bí ma"));
        l.add(bool("evmatroi", "Săn boss sự kiện", "Ma trơi (cần Túi Đựng Ngọc)", Tier.SAFE, false,
            "Cần Túi Đựng Ngọc trong hành trang (bán ở NPC Santa), hạ boss mới rơi Ngọc Bí và mất túi; không có túi thì"
                + " bỏ qua và báo"));
        l.add(bool("evdoinhi", "Săn boss sự kiện", "Dơi nhí (cần Túi Đựng Ngọc; chưa gặp lần nào)", Tier.SAFE, false,
            "Như Ma trơi: cần Túi Đựng Ngọc trong hành trang"));
        l.add(bool("ak", "Auto luyện tập", "Tự đánh", Tier.SAFE, false,
            "Đánh mục tiêu đang chọn bằng skill đang chọn, như bấm đánh hai lần; không gửi gói đánh tự dựng"));
        l.add(bool("kok", "Auto up đệ", "Up đệ Kaioken", Tier.SAFE, false,
            "Nảy lên xuống tại chỗ để đệ không dùng Kaioken lên quái"));
        l.add(bool("petbean", "Auto đậu thần", "Cho đệ ăn đậu khi đệ xin", Tier.CONSUMES, false,
            "Ăn một hạt (một hạt hồi cả sư phụ và đệ) qua đường ăn đậu của game"));
        l.add(bool("antiidle", "Auto up đệ", "Chống mất kết nối", Tier.SAFE, false,
            "Đứng yên 4–7 phút thì bước 12 px sang bên, lần sau bước lại, như người chơi; không chạy khi Tàn sát"));
        l.add(bool("flagoff", "Auto up đệ", "Tự tắt cờ khi bị đánh", Tier.SAFE, false,
            "Mình hoặc đệ bị quái, bị người có cờ đánh là tắt cờ, như MOD DP 250"));
        l.add(bool("flagon", "Auto up đệ", "Tự bật cờ khi không bị đánh", Tier.SAFE, false,
            "Bật lại cờ đã tắt trước đó, chưa có thì bật cờ đen (8) như MOD DP 250, sau thời gian (ms) bên dưới"));
        l.add(bool("petx2", "Auto up đệ", "Item x2 TNSM đệ tử (1628)", Tier.CONSUMES, false,
            "Dùng lại 30 phút + 5 s sau lần dùng trước (hoặc 5 s sau khi biểu tượng của nó hết, nếu game hiện)."
                + " Trong game tên là \"Bùa x2 tn,sm đệ tử\", mua ở Santa (Đảo Kamê, Đảo Guru, Vách núi đen), tab Hỗ trợ"));
        l.add(bool("petunfuse", "Auto up đệ", "Tự tách hợp thể", Tier.SAFE, false,
            "Đang hợp thể thì dùng bông tai Porata để tách, cứ 2 s thử một lần (MOD DP 250)"));
        l.add(num("closepet", "Auto login", "Thoát game khi sức mạnh đệ vượt (triệu, 0 = tắt)", 0, 2000000, "0", "",
            "MOD DP 250 dùng 149 (149 000 000)"));
        l.add(num("closeonline", "Auto login", "Thoát game sau (phút online, 0 = tắt)", 0, 100000, "0", "",
            "Tính từ lúc vào game của phiên này; DP mặc định 180"));
        l.add(new Feature("closeat", "Auto login", "Thoát game lúc (HH:MM, trống = tắt)", Type.TEXT, 0, 0, "", Tier.SAFE,
            false, "", "Trong giờ đó, từ phút đó trở đi, như MOD DP 250 (ví dụ 3:20)"));
        l.add(bool("closemaint", "Auto login", "Thoát game khi server báo bảo trì", Tier.SAFE, false,
            "Khi có dòng \"Hệ thống sẽ bảo trì sau…\""));
        l.add(bool("namekbuff", "Auto up đệ", "Tự buff vào bản thân (Namếc)", Tier.SAFE, false,
            "Như MOD DP 250: cứ 5 s dùng Trị thương lên chính mình khi skill đã hồi, không xét HP"));
        l.add(on(bool("fusehome", "Auto up đệ", "Cho đệ về nhà khi tách bằng phím F", Tier.SAFE, false,
            "Như MOD DP 250: phím F dùng bông tai; nếu đang hợp thể thì tách rồi cho đệ về nhà")));
        l.add(new Feature("equipset1", "Auto item", "Set 1 (Sử dụng nhanh)", Type.TEXT, 0, 0, "", Tier.SAFE, false, "",
            "Thêm / xoá món ở menu món đồ trong game; mặc bằng menu mod (phím X) → Sử dụng nhanh"));
        l.add(new Feature("equipset2", "Auto item", "Set 2 (Sử dụng nhanh)", Type.TEXT, 0, 0, "", Tier.SAFE, false, "", ""));
        l.add(bool("sellgold", "Auto item", "Bán nhanh thỏi vàng (Auto Sell Gold)", Tier.CONSUMES, false,
            "Như MOD DP 250: về Đảo Kamê, bán thỏi vàng ở Santa, giữ vàng dưới 2 tỉ; bật ở menu của thỏi vàng"));
        l.add(bool("fusetimed", "Auto up đệ", "Hợp thể theo thời gian", Tier.SAFE, false,
            "Luân phiên: hợp thể sau N giây kể từ lần tách, tách sau M giây kể từ lần hợp thể (bông tai Porata)"));
        l.add(bool("petfuse", "Auto up đệ", "Tự hợp thể", Tier.SAFE, false,
            "Chưa hợp thể thì dùng bông tai Porata nếu có trong túi, không có thì chọn Hợp thể ở bảng đệ tử; cứ 2 s một lần, "
                + "3 lần không được thì chờ 2 phút. "
                + "Bật cùng Tự tách hợp thể thì chỉ Tự tách chạy"));
        l.add(bool("atc", "Auto chat", "Tự động chat khu vực", Tier.SAFE, false, "Gửi công khai: người khác đọc được"));
        l.add(new Feature("atcw", "Auto chat", "Tự động chat thế giới", Type.BOOL, 0, 1, "0", Tier.CONSUMES, false, "",
            "Chạy cùng lúc với chat khu vực, như MOD DP 250"));
        l.add(new Feature("chatfilter", "Auto chat", "Ẩn chat quảng cáo", Type.BOOL, 0, 1, "1", Tier.SAFE, false, "",
            "Như MOD DP 250: ẩn câu chat nhắc modnro.pro, vangnick.com, shopngocrong.vn và câu auto chat của mod khác (bắt đầu"
                + " bằng #). Chỉ ẩn trên máy mình"));
        l.add(new Feature("atcwloa", "Auto chat", "Dùng loa liên server khi chat thế giới", Type.BOOL, 0, 1, "0",
            Tier.CONSUMES, false, "", "Dùng item Loa (1653) thay cho câu chat, như MOD DP 250"));
        l.add(bool("annguoi", "Cấu hình đồ hoạ", "Ẩn người chơi khác", Tier.SAFE, false, ""));
        l.add(new Feature("loginmask", "Cấu hình đồ hoạ", "Che tên đăng nhập", Type.BOOL, 0, 1, "1", Tier.SAFE, false, "",
            "Trong game hiện \"taiptdev\" thay cho tên tài khoản (ô đăng nhập, dòng máy chủ). Chỉ đổi phần hiển thị: game vẫn "
                + "gửi đúng tài khoản và mật khẩu thật. Mặc định bật, giữ cả ở màn đăng nhập"));
        l.add(bool("tdhs", "Cấu hình đồ hoạ", "Ẩn hiệu ứng Thái dương hạ san", Tier.SAFE, false, ""));
        l.add(bool("bg", "Cấu hình đồ hoạ", "Ảnh nền riêng", Tier.SAFE, false, ""));
        l.add(choice("view1", "Cấu hình hiển thị", "Thông báo boss", "0",
            "Danh sách lấy ở thẻ Boss cần auto đánh (nhóm Auto boss)",
            "0|Tắt", "1|Mọi boss", "2|Chỉ boss có tên trong danh sách"));
        l.add(bool("akb", "Auto boss", "Boss cần auto đánh", Tier.SAFE, false,
            "Đánh boss có tên trong danh sách khi nó xuất hiện trong khu và khoá mục tiêu vào boss đó"));
        l.add(bool("bosshunt", "Auto boss", "Đi săn boss được thông báo", Tier.SAFE, false,
            "Server báo boss trong danh sách Boss cần auto đánh xuất hiện ở map nào thì đi tới map đó, dò từng khu (5 s một"
                + " khu, tối đa 15 khu), gặp thì đánh như Boss cần auto đánh (kể cả khi thẻ đó tắt), nhặt đồ của mình rồi để Go back"
                + " đưa về chỗ cũ. Tối đa 10 phút một chuyến; không đi khi Săn boss sự kiện chạy"));
        l.add(bool("anhat", "Auto nhặt", "Auto nhặt", Tier.SAFE, false,
            "Không chạy khi Tàn sát bật (Tàn sát tự nhặt đồ của mình)"));
        l.add(choice("gfx", "Cấu hình đồ hoạ", "Mức đồ hoạ", "0",
            "Như MOD DP 250: mỗi mức bỏ thêm phần vẽ (1 hiệu ứng nền, 2 vật trang trí nền, 3 phụ kiện nhân vật và quái, "
                + "4 hiệu ứng và chi tiết ô đất, 5 nền phẳng). Nên dùng mức cao khi chạy nhiều slot",
            "0|Mức 0 - Cao", "1|Mức 1", "2|Mức 2", "3|Mức 3", "4|Mức 4", "5|Mức 5 - Siêu thấp"));
        l.add(bool("anquai", "Cấu hình đồ hoạ", "Ẩn quái", Tier.SAFE, false, ""));
        l.add(bool("anitem", "Cấu hình đồ hoạ", "Ẩn đồ rơi", Tier.SAFE, false, ""));
        l.add(bool("fx", "Cấu hình đồ hoạ", "Xoá hiệu ứng (hào quang, bom, hợp thể)", Tier.SAFE, false, ""));
        l.add(bool("view2", "Cấu hình hiển thị", "Người và boss trong map", Tier.SAFE, false, ""));
        l.add(bool("view3", "Cấu hình hiển thị", "Thông tin sư phụ", Tier.SAFE, false, ""));
        l.add(bool("view4", "Cấu hình hiển thị", "Thông tin đệ tử", Tier.SAFE, false, ""));
        l.add(bool("view5", "Cấu hình hiển thị", "Thông tin up", Tier.SAFE, false, ""));
        l.add(bool("view6", "Cấu hình hiển thị", "Check thông tin", Tier.SAFE, false, ""));
        l.add(bool("view7", "Cấu hình hiển thị", "Đồng hồ hiệu ứng", Tier.SAFE, false,
            "Thời gian còn lại của TDHS, thôi miên, choáng, trói, hoá đá, khiên, khỉ trên mình và mục tiêu; hồi chiêu các"
                + " skill; buff đang chạy. Chỉ hiển thị, không gửi gì thêm"));
        l.add(bool("uidebug", "Cấu hình hiển thị", "Chế độ chẩn đoán (FPS)", Tier.SAFE, false,
            "Dòng chẩn đoán trong game: FPS và số đo giao diện. Mặc định tắt"));
        l.add(on(bool("listboss", "Cấu hình hiển thị", "Danh sách boss trong khu", Tier.SAFE, false,
            "Trong \"Người và boss trong map\" (MOD DP 250); bấm một dòng để tới chỗ người đó")));
        l.add(on(bool("listtd", "Cấu hình hiển thị", "Danh sách Trái Đất", Tier.SAFE, false, "")));
        l.add(on(bool("listnm", "Cấu hình hiển thị", "Danh sách Namếc", Tier.SAFE, false, "")));
        l.add(on(bool("listxd", "Cấu hình hiển thị", "Danh sách Xayda", Tier.SAFE, false, "")));
        l.add(on(bool("listpet", "Cấu hình hiển thị", "Danh sách đệ tử trong khu", Tier.SAFE, false, "")));
        l.add(bool("listnoclan", "Cấu hình hiển thị", "Ẩn danh sách bang trong khu", Tier.SAFE, false,
            "Không liệt kê người cùng bang với mình"));
        l.add(bool("anpet", "Cấu hình đồ hoạ", "Ẩn pet", Tier.SAFE, false, "Không vẽ đệ, pet của người khác (đệ của mình vẫn hiện)"));
        l.add(bool("anmoney", "Cấu hình hiển thị", "Ẩn vàng / ngọc", Tier.SAFE, false,
            "Vàng, ngọc của mình hiện **** trên màn hình (MOD DP 250), ví dụ khi quay video"));
        l.add(bool("skin", "Cấu hình đồ hoạ", "Mod Skin nhân vật", Tier.SAFE, false,
            "Như MOD DP 250: vẽ nhân vật với part khác (chỉ trên máy mình, người khác vẫn thấy đồ thật)"));
        l.add(num("skinhead", "Cấu hình đồ hoạ", "Skin: Đầu (id part, -1 = giữ nguyên)", -1, 32767, "-1", "", ""));
        l.add(num("skinbody", "Cấu hình đồ hoạ", "Skin: Thân (id part, -1 = giữ nguyên)", -1, 32767, "-1", "", ""));
        l.add(num("skinleg", "Cấu hình đồ hoạ", "Skin: Chân (id part, -1 = giữ nguyên)", -1, 32767, "-1", "", ""));
        l.add(num("skinbag", "Cấu hình đồ hoạ", "Skin: Đeo lưng (id part, -1 = giữ nguyên)", -1, 32767, "-1", "", ""));
        l.add(num("skinaura", "Cấu hình đồ hoạ", "Skin: Hào quang (id part, -1 = giữ nguyên)", -1, 32767, "-1", "", ""));
        l.add(bool("petskin", "Cấu hình đồ hoạ", "Mod Skin đệ tử", Tier.SAFE, false, "Như Mod Skin, cho đệ của mình"));
        l.add(num("petskinhead", "Cấu hình đồ hoạ", "Skin đệ: Đầu (id part, -1 = giữ nguyên)", -1, 32767, "-1", "", ""));
        l.add(num("petskinbody", "Cấu hình đồ hoạ", "Skin đệ: Thân (id part, -1 = giữ nguyên)", -1, 32767, "-1", "", ""));
        l.add(num("petskinleg", "Cấu hình đồ hoạ", "Skin đệ: Chân (id part, -1 = giữ nguyên)", -1, 32767, "-1", "", ""));
        l.add(choice("hud", "Cấu hình hiển thị", "Giao diện HUD", "0",
            "Mới: thanh HP/KI/% kinh nghiệm có số, thời gian buff, vòng hồi chiêu, mục tiêu, bản đồ nhỏ, thông báo. Chỉ hiển thị, không gửi gì thêm",
            "0|Cũ", "1|Mới"));
        l.add(on(bool("uikeys", "Cấu hình hiển thị", "Phím tắt bàn phím", Tier.SAFE, false,
            "B hành trang, K kỹ năng, Z đổi khu, M bản đồ, 1-9 chọn dòng menu NPC. Chạy đúng lệnh của nút trên màn hình;"
                + " không chạy khi đang gõ chat, có hộp thoại hay captcha. Tắt thì các chữ này mở ô chat như game gốc")));
        l.add(manager(bool("bossscan", "Auto boss", "Rà boss", Tier.SAFE, false,
            "Cần ít nhất 2 tài khoản cùng nhóm, cùng map, đang trong game")));
        l.add(manager(on(bool("mapcs194", "Auto map", "Capsule đặc biệt (194, không mất)", Tier.SAFE, false,
            "Có trong túi thì bay bằng nó thay cho đi"))));
        l.add(manager(bool("mapcs193", "Auto map", "Capsule thường (193, mất 1 viên mỗi lần bay)", Tier.CONSUMES, false,
            "Chỉ khi không có capsule đặc biệt. Mặc định tắt")));
        l.add(manager(on(bool("pickhist", "Lịch sử nhặt", "Ghi lịch sử nhặt", Tier.SAFE, false,
            "Mặc định bật. Xem ở ngăn chi tiết của tài khoản → Lịch sử nhặt"))));
        l.add(manager(on(bool("autologin", "Auto login", "Auto login", Tier.SAFE, false,
            "Tự đăng nhập lại khi mất kết nối hoặc server đông. Mặc định bật cho mọi tài khoản"))));
        ALL = Collections.unmodifiableList(l);
        for (Feature f : ALL) {
            BY_KEY.put(f.key, f);
        }
    }

    /**
     * A feature as the user sees it (MODS.md 6, enhance-plan.md 1): one card per item of the user's request, holding
     * the switches and parameters that belong together. A card with no keys is not built yet: shown greyed with its
     * "todo"; a card whose keys only cover part of the request says what is missing in "todo".
     */
    public static final class Component {
        public final String id;
        public final String category;
        public final String title;
        /** The card's on/off switch, or null when each row has its own. */
        public final String mainKey;
        public final List<String> keys;
        public final String description;
        /** What of this card is still to be built; "" when done. */
        public final String todo;

        Component(String id, String category, String title, String mainKey, String description, String... keys) {
            this(id, category, title, mainKey, description, "", Arrays.asList(keys));
        }

        private Component(String id, String category, String title, String mainKey, String description, String todo,
                          List<String> keys) {
            this.id = id;
            this.category = category;
            this.title = title;
            this.mainKey = mainKey;
            this.description = description;
            this.todo = todo;
            this.keys = Collections.unmodifiableList(keys);
        }

        public boolean built() {
            return !keys.isEmpty();
        }

        public List<Feature> features() {
            List<Feature> out = new ArrayList<>();
            for (String k : keys) out.add(BY_KEY.get(k));
            return out;
        }
    }

    /** The mod groups of the user's request (enhance-plan.md 1), same names, same order. */
    public static final List<String> CATEGORIES = Collections.unmodifiableList(Arrays.asList(
        "Auto luyện tập", "Auto skill", "Auto map", "Auto boss", "Auto nhặt", "Auto đậu thần", "Cấu hình đồ hoạ",
        "Cấu hình hiển thị", "Auto item", "Auto cộng chỉ số", "Auto up đệ", "Auto login", "Auto chat", "Lịch sử nhặt", "Săn boss sự kiện"));

    /** A card of the request that is not built yet. */
    private static Component todo(String id, String category, String title, String what) {
        return new Component(id, category, title, null, "", what, Collections.<String>emptyList());
    }

    /** A card whose keys cover only part of its request item; "todo" says what is missing. */
    private static Component partial(String id, String category, String title, String mainKey, String description,
                                     String todo, String... keys) {
        return new Component(id, category, title, mainKey, description, todo, Arrays.asList(keys));
    }

    private static final List<Component> COMPONENTS = Collections.unmodifiableList(Arrays.asList(
        new Component("farm", "Auto luyện tập", "Tàn sát", "farm",
            "Chọn quái theo đường đi và thời gian giết, đánh qua đường của game, tự nhặt đồ của mình.", "farm"),
        new Component("farmhp", "Auto luyện tập", "Ngưỡng HP quái cần tấn công", null,
            "Tàn sát chỉ đánh quái có HP đầy trong khoảng này; mặc định (0, 0) đánh mọi quái trong map.",
            "farmhpmin", "farmhpmax"),
        new Component("autohit", "Auto luyện tập", "Tự đánh", "ak",
            "Đánh mục tiêu đang chọn bằng skill đang chọn; không đánh hết quái trong map như Tàn sát.", "ak"),
        new Component("farmhop", "Auto luyện tập", "Tự động đổi khu khi hết quái", "farmhop",
            "Đổi khu khi hết quái sống quá thời gian đợi, định kỳ nếu đặt, hoặc khi khu này ít quái đánh được; luôn sang "
                + "khu ít người nhất. Mỗi lần một yêu cầu như người chơi, cách nhau ít nhất 5 s.",
            "farmhop", "farmhopdead", "farmhopevery"),
        new Component("farmmobs", "Auto luyện tập", "Chỉ định quái để đánh", null, "", "farmmobs"),
        new Component("farmsuper", "Auto luyện tập", "Đánh siêu quái", "farmsuper", "", "farmsuper"),
        new Component("dbq", "Auto luyện tập", "Đóng băng quái", "dbq", "", "dbq"),
        new Component("hoisinh", "Auto luyện tập", "Tự hồi sinh bằng ngọc", "hoisinh", "Mỗi lần 1 ngọc.", "hoisinh"),
        new Component("goback", "Auto luyện tập", "Go back", null,
            "Đúng vị trí: chỗ đứng cuối cùng trong map đó, đi bộ như người chơi. Khi Tự động đổi khu hoặc Săn boss sự kiện "
                + "đang bật (và Rà boss, sau khi đăng nhập lại), chỉ về map cũ, khu do tính năng đó chọn.", "gb"),
        new Component("farmskill", "Auto luyện tập", "Skill auto luyện tập", null,
            "Skill Tàn sát dùng ở từng hành tinh.", "farmskill0", "farmskill1", "farmskill2"),
        new Component("skilllock", "Auto skill", "Đóng băng skill", null,
            "Skill đóng băng không dùng được bằng tay (chạm, phím tắt); auto của mod vẫn theo danh sách riêng.",
            "skilllock0", "skilllock1", "skilllock2"),
        new Component("autoskill", "Auto skill", "Skill được chọn", null,
            "Tự dùng skill khi hồi chiêu xong, cả khi không Tàn sát; mỗi giây một skill, rồi chọn lại skill đang dùng.",
            "autoskill0", "autoskill1", "autoskill2"),
        new Component("mapgoal", "Auto map", "Map đích", null,
            "Sau khi mất kết nối, Go back đưa về chỗ cũ trước; map đích chờ lần vào game hoặc lần áp nhóm sau.", "mapgoal"),
        new Component("mapvehicle", "Auto map", "Phương tiện", null,
            "Đường ít map nhất; qua mỗi map bằng Di chuyển trong map (dịch chuyển hoặc đi bộ) rồi qua cổng như game. Có capsule "
                + "đặc biệt thì bay bằng nó thay cho đi; không có mà có capsule thường thì bay bằng capsule thường.",
            "mapmove", "mapcs194", "mapcs193", "mapdelay", "maplock"),
        new Component("speed", "Auto map", "Tốc chạy", null, "", "speed"),
        new Component("bossauto", "Auto boss", "Boss cần auto đánh", "akb", "", "akb", "bossnames"),
        new Component("bossscan", "Auto boss", "Rà boss", "bossscan",
            "Các tài khoản của nhóm đứng mỗi người một khu; boss trong danh sách (trống = mọi boss) xuất hiện ở khu nào thì"
                + " các tài khoản khác cùng map xin vào khu đó. Nên tắt \"Tự động đổi khu khi hết quái\".", "bossscan"),
        new Component("bosshunt", "Auto boss", "Đi săn boss được thông báo", "bosshunt",
            "Boss lấy từ danh sách của Boss cần auto đánh; thiếu danh sách thì không chạy. Đi bằng Phương tiện của Auto map.",
            "bosshunt"),
        new Component("bossskill", "Auto boss", "Skill săn boss", null,
            "Khi Boss cần auto đánh đang đánh một boss.", "bossskill0", "bossskill1", "bossskill2"),
        new Component("pick", "Auto nhặt", "Item cần auto nhặt", "anhat",
            "Như MOD DP 250: trong 50 px (hoặc cả map), dịch chuyển tới món đồ, nhặt mỗi 0,55 s.", "anhat", "pickids",
            "pickall", "pickothers"),
        new Component("nopick", "Auto nhặt", "Item auto bỏ qua không nhặt", null,
            "Mod không xin nhặt các item này. Đồ server tự cộng khi đứng gần (luôn có vàng 76, 188, 189, 190; có lúc cả đồ khác) thì không chặn được.", "nopickids"),
        new Component("drop", "Auto nhặt", "Item auto bỏ trong hành trang", "drop", "", "drop", "dropids"),
        new Component("stashfull", "Auto nhặt", "Cất đồ vào rương khi đầy túi", "stashfull",
            "Chỉ đồ có sao, +N hoặc set; đồ thường vẫn theo Item auto bỏ trong hành trang. Đi bằng Phương tiện của Auto map.",
            "stashfull"),
        new Component("bean", "Auto đậu thần", "Đậu thần", "eatbean", "Một hạt hồi cả sư phụ và đệ; game cho 1 hạt / 10 s.",
            "eatbean", "eathp", "eatmp", "eatpct", "eatmppct", "pethp", "petmp", "petpct", "petmppct", "petbean",
            "beanreserve", "thudau", "xindau", "chodau"),
        new Component("light", "Cấu hình đồ hoạ", "Đồ hoạ", null, "Nên bật khi chạy nhiều slot.",
            "gfx", "anquai", "anitem", "annguoi", "anpet", "fx", "tdhs", "tg", "loginmask"),
        new Component("background", "Cấu hình đồ hoạ", "Nền", null, "", "bg", "bgpath", "bgcolor"),
        new Component("modskin", "Cấu hình đồ hoạ", "Mod Skin", null, "Như MOD DP 250; chỉ đổi hình trên máy mình.",
            "skin", "skinhead", "skinbody", "skinleg", "skinbag", "skinaura", "petskin", "petskinhead", "petskinbody",
            "petskinleg"),
        new Component("views", "Cấu hình hiển thị", "Bảng thông tin", null, "", "view2", "view3", "view4", "view5", "view6",
            "view7", "uidebug", "hud", "uikeys", "anmoney"),
        new Component("zonelist", "Cấu hình hiển thị", "Danh sách trong khu", null,
            "Khi bật \"Người và boss trong map\". Như MOD DP 250: boss trước, rồi người mạnh nhất; bấm một dòng để tới chỗ người đó.", "listboss", "listtd",
            "listnm", "listxd", "listpet", "listnoclan"),
        new Component("bossnotice", "Cấu hình hiển thị", "Thông báo boss", null,
            "Boss server báo xuất hiện, hiện ở góc màn hình với map và thời gian.", "view1"),
        new Component("items", "Auto item", "Item dùng tự động", null,
            "Chọn trong các item dùng được mà nhân vật đã có trong túi; mỗi item một mức đệm (ms).", "itemusems"),
        new Component("quickitems", "Auto item", "Sử dụng nhanh, Bán nhanh", null,
            "Như MOD DP 250, chỉnh ở menu món đồ trong game.", "equipset1", "equipset2", "sellgold"),
        new Component("tdlt", "Auto item", "TDLT (tự động luyện tập)", "tdlt",
            "Item của sư phụ: dùng khi biểu tượng hết và túi có 521, không dùng khi còn hiệu lực.", "tdlt"),
        new Component("autopoint", "Auto cộng chỉ số", "Auto cộng chỉ số", "autopoint",
            "Như MOD DP 250: làm lần lượt từng bước \"<mức gốc><hp|mp|sd|def>\", cách nhau bằng dấu -.",
            "autopoint", "pointplan"),
        new Component("petcall", "Auto up đệ", "Đánh quái khi đệ gọi", "petcall", "Đánh quái gần nhất một lần.",
            "petcall", "petcallskill0", "petcallskill1", "petcallskill2"),
        new Component("antiidle", "Auto up đệ", "Chống mất kết nối", "antiidle", "", "antiidle"),
        new Component("kaioken", "Auto up đệ", "Up đệ Kaioken", "kok", "", "kok"),
        new Component("flag", "Auto up đệ", "Cờ khi bị đánh", "flagoff",
            "Tắt cờ khi bị đánh; tuỳ chọn bật lại cờ sau một lúc không bị đánh.", "flagoff", "flagon", "flagonms"),
        new Component("petx2", "Auto up đệ", "Item x2 TNSM đệ tử", "petx2",
            "Item \"Bùa x2 tn,sm đệ tử\" (1628) mua ở Santa: Đảo Kamê, Đảo Guru hoặc Vách núi đen, tab Hỗ trợ.", "petx2"),
        new Component("petunfuse", "Auto up đệ", "Tự tách hợp thể", "petunfuse", "", "petunfuse"),
        new Component("petfuse", "Auto up đệ", "Tự hợp thể", "petfuse", "", "petfuse"),
        new Component("namekbuff", "Auto up đệ", "Tự buff Namếc", "namekbuff", "", "namekbuff"),
        new Component("fusemodes", "Auto up đệ", "Hợp thể theo HP, theo thời gian", null,
            "Như MOD DP 250. Theo thời gian thay cho Tự hợp thể và Tự tách hợp thể khi bật.", "fusehp", "fusehppct",
            "fusetimed", "fuseafter", "unfuseafter", "fusehome"),
        new Component("petmode", "Auto up đệ", "Trạng thái đệ", null,
            "Trạng thái thường, và trạng thái khi đệ đạt sức mạnh (0 = không đổi).", "petmode", "petgoal", "petgoalmode"),
        new Component("autologin", "Auto login", "Auto login", "autologin",
            "Tự đăng nhập lại khi mất kết nối; mặc định bật. Về lại map, khu cũ là việc của Go back.", "autologin"),
        new Component("autoclose", "Auto login", "Tự thoát game", null,
            "Như \"Cài Đặt Thoát Game\" của MOD DP 250: chỉ thoát tài khoản này và không tự đăng nhập lại.", "closepet",
            "closeonline", "closeat", "closemaint"),
        new Component("chat", "Auto chat", "Auto chat", "atc", "Khu vực và thế giới chạy cùng lúc (MOD DP 250).", "atc",
            "atctext", "atcdelay", "atcw", "atcwtext", "atcwdelay", "atcwloa", "chatfilter"),
        new Component("pickhist", "Lịch sử nhặt", "Ghi lịch sử nhặt", "pickhist",
            "Mọi món nhặt được mà server xác nhận, theo giờ và gộp theo item; xem ở ngăn chi tiết của tài khoản.", "pickhist"),
        new Component("evhunt", "Săn boss sự kiện", "Săn boss Halloween", "evhunt",
            "Dò khu tìm boss đã chọn, khu từng gặp boss được xem trước; đánh bằng skill ra đòn nhanh nhất (mỗi đòn trừ HP"
                + " boss một lượng cố định). Item nhặt được, số boss đã hạ: ngăn chi tiết của tài khoản → Săn boss.",
            "evhunt"),
        new Component("evboss", "Săn boss sự kiện", "Boss cần săn", null,
            "Chỉ boss của server, không bao giờ người chơi bị lây mang hình boss. Ma trơi, Dơi nhí cần Túi Đựng Ngọc.",
            "evzombie", "evbima", "evmatroi", "evdoinhi")));

    /**
     * The in-game mod menu's catalog (MOD DP 250 menu; hook.ui.ModMenu): one line per setting the game holds, in card
     * order, "key TAB category TAB label TAB type TAB min TAB max TAB options" (options "v|label;v|label"). Labels and
     * choices then come from here only, the one source of the settings.
     */
    public static List<String> menuLines() {
        List<String> out = new ArrayList<>();
        java.util.Set<String> seen = new java.util.HashSet<>();
        for (Component c : components()) {
            for (String k : c.keys) {
                Feature f = get(k);
                if (f == null || f.managerOnly || !seen.add(k)) continue;
                String label = f.label.replace('\t', ' ');
                out.add(k + "\t" + c.category + "\t" + label + "\t" + f.type + "\t" + f.min + "\t" + f.max + "\t"
                    + String.join(";", f.options));
            }
        }
        return out;
    }

    public static List<Component> components() {
        return COMPONENTS;
    }

    private ModCatalog() {
    }

    public static List<Feature> all() {
        return ALL;
    }

    /** @return the feature for a key; null when unknown */
    public static Feature get(String key) {
        int dot = key.indexOf('.');
        return BY_KEY.get(dot < 0 ? key : key.substring(0, dot));
    }

    public static List<String> keys() {
        return new ArrayList<>(BY_KEY.keySet());
    }

    /** The keys the game's hook implements: every key but the manager's own. */
    public static List<String> hookKeys() {
        List<String> out = new ArrayList<>();
        for (Feature f : ALL) {
            if (!f.managerOnly) out.add(f.key);
        }
        return out;
    }

    /**
     * The command arguments for the hook: key, value pairs in apply order.
     * Unknown keys and invalid values are dropped.
     */
    /**
     * "Dừng tất cả": the keys that make a character act, turned off for the session on a stop and kept off in the
     * desired state of a stopped account (docs/design/control-manager.md 2.4). The hook's StopSwitch.KEYS lists the
     * same (ModCatalogTest).
     */
    public static final List<String> STOP_KEYS = Collections.unmodifiableList(Arrays.asList(
        "farm", "evhunt", "ak", "akb", "anhat", "kok", "atc", "atcw", "tdlt", "eatbean", "thudau", "xindau", "chodau", "autopoint", "sellgold", "drop",
        "petcall", "antiidle", "autoskill0", "autoskill1", "autoskill2", "itemusems", "stashfull", "bosshunt", "hoisinh"));

    /** The value of a STOP_KEYS key that turns it off. */
    public static String stopOff(String key) {
        return "itemusems".equals(key) ? "" : "0";
    }

    /** The desired state of a stopped account: every stop key off, nothing else. */
    public static String[] stoppedArgs() {
        String[] kv = new String[STOP_KEYS.size() * 2];
        for (int i = 0; i < STOP_KEYS.size(); i++) {
            kv[2 * i] = STOP_KEYS.get(i);
            kv[2 * i + 1] = stopOff(STOP_KEYS.get(i));
        }
        return kv;
    }

    public static List<String> applyArgs(Map<String, String> values) {
        List<String> out = new ArrayList<>();
        for (Feature f : ALL) {
            String v = values.get(f.key);
            if (v == null || f.check(v) != null || f.managerOnly) {
                continue;
            }
            out.add(f.key);
            out.add(f.type == Type.TEXT ? v.replaceAll("\\s", "")
                : f.type == Type.NAMES ? v.trim().replaceAll("\\s*,\\s*", ",") : v); // as the game reports it
        }
        return out;
    }

    private static Feature manager(Feature f) {
        f.managerOnly = true;
        return f;
    }

    private static Feature on(Feature f) {
        f.onByDefault = true;
        return f;
    }

    private static Feature bool(String key, String section, String label, Tier tier, boolean selfOff, String note) {
        return new Feature(key, section, label, Type.BOOL, 0, 1, "1", tier, selfOff, "", note);
    }

    private static Feature choice(String key, String section, String label, String def, String note, String... options) {
        Feature f = new Feature(key, section, label, Type.ENUM, 0, options.length - 1, def, Tier.SAFE, false, "", note);
        f.options = options;
        return f;
    }

    private static Feature num(String key, String section, String label, int min, int max, String def,
                               String mechanics, String note) {
        return new Feature(key, section, label, Type.INT, min, max, def, Tier.SAFE, false, mechanics, note);
    }
}
