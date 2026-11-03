package dev.taipt.manager.ui.shell;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRootPane;
import javax.swing.SwingUtilities;

import dev.taipt.manager.ui.Icons;
import dev.taipt.manager.ui.Theme;

/**
 * First run (control-manager.md 3.6, phase 5): three steps over the window when there is no account yet, each one
 * skippable, opened again from the palette ("Hướng dẫn bắt đầu"). Each step only runs what the window already has
 * (add an account, add a group, log in); nothing here turns a mod on. Swing thread.
 */
public final class FirstRunWizard extends Overlay {
    /** What the steps run, from the window. */
    public interface Host {
        void addAccount();

        int accountCount();

        void addGroup();

        void loginFirst();

        void tileWindows();
    }

    static final String[] STEPS = {"Thêm tài khoản", "Chọn nhóm mod", "Đăng nhập"};
    private final Host host;
    private final CardLayout cards = new CardLayout();
    private final JPanel body = new JPanel(cards);
    private final JLabel progress = new JLabel();
    private final JLabel count = new JLabel();
    private final JButton back = new JButton("Quay lại");
    private final JButton next = new JButton("Tiếp");
    private int step;
    /** the notes, muted again after a theme switch (built while the window had the other theme) */
    private final java.util.List<JLabel> notes = new java.util.ArrayList<>();

    public FirstRunWizard(JRootPane root, Host host) {
        super(root, 560, 400);
        this.host = host;
        card.setLayout(new BorderLayout(0, Theme.S3));
        card.setBorder(BorderFactory.createEmptyBorder(Theme.S4, Theme.S4, Theme.S3, Theme.S4));
        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        head.add(Theme.header("Bắt đầu", Icons.HOME), BorderLayout.WEST);
        progress.setFont(progress.getFont().deriveFont(Font.BOLD, Theme.pt(12f)));
        head.add(progress, BorderLayout.EAST);
        card.add(head, BorderLayout.NORTH);
        body.setOpaque(false);

        JButton add = new JButton("Thêm tài khoản…", Icons.icon(Icons.ADD, 14));
        Theme.primary(add);
        add.addActionListener(e -> {
            host.addAccount();
            sync();
        });
        body.add(step("Bước 1. Thêm tài khoản",
            "Tên gợi nhớ (hiện ở bảng và trên slot emulator), tài khoản, mật khẩu, server và proxy nếu có.",
            "Tài khoản lưu trong thư mục dữ liệu của manager (thư mục 0700, file 0600), ngoài repo; không gửi đi đâu.",
            add, count), "0");

        JButton group = new JButton("Tạo nhóm mod…", Icons.icon(Icons.GROUP, 14));
        group.addActionListener(e -> {
            close();
            host.addGroup();
        });
        body.add(step("Bước 2. Chọn nhóm mod",
            "Nhóm mod gom cài đặt cho nhiều tài khoản. Nhóm mới lấy mặc định của từng tính năng: không bật tính năng"
                + " nào tiêu vàng, ngọc hay item.",
            "Có thể bỏ qua: tài khoản không nhóm chạy như game gốc. Gán nhóm sau ở Tài khoản → Gán nhóm.", group, null), "1");

        JButton login = new JButton("Đăng nhập tài khoản đầu tiên", Icons.icon(Icons.LOGIN, 14));
        Theme.primary(login);
        login.addActionListener(e -> {
            host.loginFirst();
            close();
        });
        JButton tile = new JButton("Xếp cạnh nhau", Icons.icon(Icons.SLOT, 14));
        tile.setToolTipText("Manager nửa trái màn hình, cửa sổ emulator nửa phải");
        tile.addActionListener(e -> host.tileWindows());
        JPanel two = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.S2, 0));
        two.setOpaque(false);
        two.add(login);
        two.add(tile);
        body.add(step("Bước 3. Đăng nhập",
            "Slot hiện trong cửa sổ emulator, mỗi ô một tài khoản, dải trên ô ghi tên gợi nhớ, map và HP.",
            "Nhấp một ô emulator để chọn tài khoản đó ở đây; chọn ở đây thì ô đó được chọn bên emulator.", two, null), "2");
        card.add(body, BorderLayout.CENTER);

        JButton skip = new JButton("Bỏ qua");
        skip.setToolTipText("Đóng; mở lại bằng bảng lệnh: \"Hướng dẫn bắt đầu\"");
        skip.addActionListener(e -> close());
        back.addActionListener(e -> go(step - 1));
        next.addActionListener(e -> {
            if (step < STEPS.length - 1) go(step + 1);
            else close();
        });
        JPanel bar = new JPanel(new BorderLayout());
        bar.setOpaque(false);
        bar.add(skip, BorderLayout.WEST);
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, Theme.S2, 0));
        right.setOpaque(false);
        right.add(back);
        right.add(next);
        bar.add(right, BorderLayout.EAST);
        card.add(bar, BorderLayout.SOUTH);
    }

    private JComponent step(String title, String what, String note, JComponent action, JComponent extra) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        JLabel t = new JLabel(title);
        t.setFont(t.getFont().deriveFont(Font.BOLD, Theme.pt(15f)));
        p.add(left(t));
        p.add(javax.swing.Box.createVerticalStrut(Theme.S2));
        p.add(left(new JLabel("<html><div style='width:400px'>" + what + "</div></html>")));
        p.add(javax.swing.Box.createVerticalStrut(Theme.S3));
        JPanel a = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        a.setOpaque(false);
        a.add(action);
        p.add(left(a));
        if (extra != null) {
            p.add(javax.swing.Box.createVerticalStrut(Theme.S2));
            p.add(left(extra));
        }
        p.add(javax.swing.Box.createVerticalStrut(Theme.S3));
        JLabel n = new JLabel("<html><div style='width:400px'>" + note + "</div></html>");
        Theme.mute(n);
        notes.add(n);
        p.add(left(n));
        return p;
    }

    private static JComponent left(JComponent c) {
        c.setAlignmentX(LEFT_ALIGNMENT);
        return c;
    }

    /** Opens on the first step not done: step 1 while there is no account, else step 2. */
    public void start() {
        SwingUtilities.updateComponentTreeUI(this); // built under the theme of the start, maybe switched since
        for (JLabel n : notes) Theme.mute(n);
        open();
        go(host.accountCount() == 0 ? 0 : 1);
    }

    public boolean showing() {
        return isOpen();
    }

    public void dismiss() {
        close();
    }

    /** Test seam and the buttons: shows step i (0..2). */
    void go(int i) {
        step = Math.max(0, Math.min(STEPS.length - 1, i));
        cards.show(body, String.valueOf(step));
        sync();
    }

    int step() {
        return step;
    }

    private void sync() {
        progress.setText((step + 1) + "/" + STEPS.length + " · " + STEPS[step]);
        int n = host.accountCount();
        count.setText(n == 0 ? "Chưa có tài khoản nào." : "Đã có " + n + " tài khoản.");
        back.setEnabled(step > 0);
        next.setText(step == STEPS.length - 1 ? "Xong" : "Tiếp");
    }

    @Override
    protected void focusFirst() {
        SwingUtilities.invokeLater(next::requestFocusInWindow);
    }
}
