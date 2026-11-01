package dev.taipt.manager.ui;

import java.awt.Component;
import java.lang.management.ManagementFactory;

import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 * How many slots this JVM can hold and how to give it more heap. The heap per slot is measured on the running
 * manager (heap in use after a GC, divided by the slots in game), never assumed.
 */
final class JvmGuide {
    private static final long MB = 1024L * 1024L;

    private JvmGuide() {
    }

    /** @param inGame slots with a game loaded right now */
    static void show(Component owner, int inGame, int maxSlots) {
        Runtime rt = Runtime.getRuntime();
        // no System.gc() here: a full GC stops every slot. The heap after the last collection (old generation pools)
        // is the in-use figure; before any collection, the plain used heap
        long used = usedAfterGc();
        if (used < 0) used = (rt.totalMemory() - rt.freeMemory()) / MB;
        long max = rt.maxMemory() / MB;
        String xmx = "";
        for (String a : ManagementFactory.getRuntimeMXBean().getInputArguments()) {
            if (a.startsWith("-Xmx")) xmx = a;
        }
        StringBuilder t = new StringBuilder();
        t.append("Heap tối đa của JVM: ").append(max).append(" MB")
            .append(xmx.isEmpty() ? " (mặc định của Java, thường 1/4 RAM máy)" : " (" + xmx + ")").append('\n');
        t.append("Đang dùng sau GC: ").append(used).append(" MB với ").append(inGame).append(" slot đang chạy game\n");
        if (inGame > 0) {
            long per = Math.max(1, used / inGame); // includes the manager itself: errs on the safe side
            long fit = max * 8 / 10 / per; // keep 20 % for GC headroom
            t.append("Ước tính mỗi slot: ~").append(per).append(" MB → heap hiện tại chứa được khoảng ").append(fit)
                .append(" slot\n");
            long need = (per * maxSlots * 10 / 8 + 255) / 256 * 256;
            t.append("Để chạy ").append(maxSlots).append(" slot (Cài đặt) cần khoảng -Xmx").append(need).append("m\n");
        } else {
            t.append("Chưa có slot nào chạy game: đăng nhập vài tài khoản rồi mở lại để đo heap mỗi slot.\n");
        }
        t.append('\n');
        t.append("Tăng số tài khoản chạy cùng lúc:\n");
        t.append("1. Cài đặt → \"Số slot tối đa\" (giới hạn của manager, mặc định 10).\n");
        t.append("2. Nếu heap không đủ, khởi động lại manager với -Xmx lớn hơn:\n");
        t.append("   ./gradlew runManager -Pxmx=4g\n");
        t.append("   java -Xmx4g -jar build/libs/manager.jar build/libs/game.jar\n");
        t.append("3. Mỗi slot còn tốn CPU: bật thẻ \"Cấu hình đồ hoạ\" (xoá đồ hoạ, độ dài khung hình ≥ 40 ms)\n");
        t.append("   cho các slot treo lâu.\n");
        t.append("4. Server giới hạn số tài khoản theo IP (không công bố): nhiều tài khoản nên dùng proxy.\n");
        JTextArea area = new JTextArea(t.toString());
        area.setEditable(false);
        area.setFont(new java.awt.Font(java.awt.Font.MONOSPACED, java.awt.Font.PLAIN, 12));
        area.setMargin(new java.awt.Insets(Theme.S2, Theme.S2, Theme.S2, Theme.S2));
        JOptionPane.showMessageDialog(owner, new JScrollPane(area), "JVM và số slot", JOptionPane.INFORMATION_MESSAGE);
    }

    /** MB in use after the last GC (sum of the pools' collection usage), or -1 when no pool reports one yet. */
    private static long usedAfterGc() {
        long sum = 0;
        boolean any = false;
        for (java.lang.management.MemoryPoolMXBean p : ManagementFactory.getMemoryPoolMXBeans()) {
            java.lang.management.MemoryUsage u = p.getType() == java.lang.management.MemoryType.HEAP ? p.getCollectionUsage() : null;
            if (u != null && u.getUsed() > 0) {
                sum += u.getUsed();
                any = true;
            }
        }
        return any ? sum / MB : -1;
    }
}
