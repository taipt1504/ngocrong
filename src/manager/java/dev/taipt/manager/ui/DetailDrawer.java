package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;

import dev.taipt.manager.account.Account;
import dev.taipt.manager.slot.SlotController;
import dev.taipt.manager.ui.fleet.FleetRow;
import dev.taipt.manager.ui.fleet.Kind;
import dev.taipt.manager.ui.fleet.StatusIcon;
import dev.taipt.manager.ui.shell.WrapRow;

/**
 * The detail drawer on the right of Tổng quan and Tài khoản (docs/design/control-manager.md 3.2, replaces the "Xem
 * nhanh" dialog): the account's state and actions on top, then Tổng quan, Sư phụ, Đệ tử, Hành trang, Lịch sử nhặt,
 * Săn boss and its own log. Esc closes it. Swing thread only.
 */
final class DetailDrawer extends JPanel {
    interface Host {
        void login(String accountId);

        void logout(String accountId);

        void apply(String accountId);

        void edit(String accountId);

        void gotoMap(String accountId);

        void close();
    }

    static final int WIDTH = 400;
    private final Host host;
    private final QuickView quick;
    private final JLabel name = new JLabel();
    private final JLabel state = new JLabel();
    private final JButton login = new JButton("Đăng nhập", Icons.icon(Icons.LOGIN, 14));
    private final JButton logout = new JButton("Thoát", Icons.icon(Icons.LOGOUT, 14));
    private final JPanel summary = new JPanel(new GridBagLayout());
    final JTabbedPane tabs = new JTabbedPane();
    private Account account;
    private String shown = "";

    DetailDrawer(SlotController slots, Host host) {
        super(new BorderLayout());
        this.host = host;
        this.quick = new QuickView(slots);
        setPreferredSize(new Dimension(Theme.px(WIDTH), Theme.px(400)));
        setBorder(Theme.lines(0, 1, 0, 0));
        name.setFont(name.getFont().deriveFont(Font.BOLD, Theme.pt(16f)));
        state.setIconTextGap(6);
        JButton close = Theme.tool(new JButton(Icons.icon(Icons.CLOSE, 14)));
        close.setToolTipText("Đóng (Esc)");
        close.getAccessibleContext().setAccessibleName("Đóng ngăn chi tiết");
        close.addActionListener(e -> host.close());
        JPanel title = new JPanel(new BorderLayout(Theme.S2, 0));
        title.setOpaque(false);
        title.add(name, BorderLayout.CENTER);
        title.add(close, BorderLayout.EAST);
        login.addActionListener(e -> host.login(account.id));
        logout.addActionListener(e -> host.logout(account.id));
        JButton apply = new JButton("Áp mod", Icons.icon(Icons.APPLY, 14));
        apply.setToolTipText("Áp nhóm mod của tài khoản ngay (đang trong game)");
        apply.addActionListener(e -> host.apply(account.id));
        JButton edit = new JButton("Sửa", Icons.icon(Icons.EDIT, 14));
        edit.addActionListener(e -> host.edit(account.id));
        JButton go = new JButton("Đi tới map…", Icons.icon(Icons.MAP, 14));
        go.addActionListener(e -> host.gotoMap(account.id));
        JPanel actions = new WrapRow(Theme.S1);
        for (JButton b : new JButton[] {login, logout, apply, go, edit}) {
            b.putClientProperty("JButton.buttonType", "roundRect");
            actions.add(b);
        }
        JPanel head = new JPanel(new BorderLayout(0, Theme.S1));
        head.setBorder(BorderFactory.createCompoundBorder(Theme.lines(0, 0, 1, 0),
            BorderFactory.createEmptyBorder(Theme.S3, Theme.S3, Theme.S2, Theme.S2)));
        head.add(title, BorderLayout.NORTH);
        head.add(state, BorderLayout.CENTER);
        head.add(actions, BorderLayout.SOUTH);

        summary.setBorder(BorderFactory.createEmptyBorder(Theme.S3, Theme.S3, Theme.S3, Theme.S3));
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.add(summary, BorderLayout.NORTH);
        tabs.putClientProperty("JTabbedPane.tabType", "underlined");
        tabs.putClientProperty("JTabbedPane.tabHeight", 30);
        tabs.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);
        JScrollPane summaryScroll = new JScrollPane(wrap, JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        summaryScroll.setBorder(BorderFactory.createEmptyBorder());
        tabs.addTab("Tổng quan", Icons.icon(Icons.HOME, 14), summaryScroll);
        quick.addTabsTo(tabs);
        add(head, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
        addHierarchyListener(e -> {
            if ((e.getChangeFlags() & java.awt.event.HierarchyEvent.SHOWING_CHANGED) != 0) quick.running(isShowing());
        });
    }

    /** A tab after the built-in ones (the account's log). */
    void addTab(String title, String icon, JComponent c) {
        tabs.addTab(title, Icons.icon(icon, 14), c);
    }

    String accountId() {
        return account != null ? account.id : "";
    }

    void show(Account a, FleetRow r) {
        boolean other = account == null || !account.id.equals(a.id);
        account = a;
        quick.setAccount(a);
        if (other) shown = "";
        update(r);
    }

    /** New figures for the account shown (the window's refresh). */
    void update(FleetRow r) {
        if (r == null || account == null) return;
        String k = r.key() + Theme.dark();
        if (k.equals(shown)) return;
        shown = k;
        name.setText(r.label);
        state.setText(r.state + (r.slot.isEmpty() ? "" : " · " + r.slot) + (r.place.isEmpty() ? "" : " · " + r.place));
        state.setIcon(new StatusIcon(r.kind));
        state.setForeground(r.kind == Kind.IDLE || r.kind == Kind.OK ? Theme.text() : StatusIcon.color(r.kind));
        boolean idle = r.kind == Kind.IDLE || r.kind == Kind.ERROR;
        login.setVisible(idle);
        logout.setVisible(!idle);
        summary.removeAll();
        GridBagConstraints g = new GridBagConstraints();
        g.anchor = GridBagConstraints.NORTHWEST;
        g.insets = new Insets(3, 0, 3, Theme.S4);
        int y = 0;
        if (!r.inGame) {
            JLabel note = new JLabel("<html><div style='width:330px'>" + esc(r.label)
                + " chưa vào game. Chỉ số, đệ và hành trang hiện khi vào game.</div></html>");
            note.setForeground(Theme.muted());
            g.gridy = y++;
            g.gridwidth = 2;
            g.fill = GridBagConstraints.HORIZONTAL;
            g.weightx = 1;
            summary.add(note, g);
            g.gridwidth = 1;
            g.fill = GridBagConstraints.NONE;
            g.weightx = 0;
        }
        y = row(g, y, "Nhóm mod", r.group.isEmpty() ? "—" : r.group, null);
        y = row(g, y, "Mod", r.mod.isEmpty() ? "—" : r.mod, r.mod.isEmpty() ? null : r.modKind);
        for (String d : r.modDetails) y = row(g, y, "", d, null);
        if (r.inGame) {
            y = row(g, y, "Bộ máy", r.engine, null);
            y = row(g, y, "Quái / giờ", FleetRow.compact(r.kph), null);
            y = row(g, y, "TN / giờ", FleetRow.compact(r.tnPerHour), null);
            y = row(g, y, "Sức mạnh đệ", FleetRow.compact(r.petPower), null);
        }
        g.gridy = y;
        g.weighty = 1;
        summary.add(new JLabel(), g);
        summary.revalidate();
        summary.repaint();
    }

    private int row(GridBagConstraints g, int y, String label, String value, Kind kind) {
        g.gridy = y;
        g.gridx = 0;
        JLabel l = new JLabel(label);
        l.setForeground(Theme.muted());
        summary.add(l, g);
        g.gridx = 1;
        g.weightx = 1;
        JLabel v = new JLabel("<html><div style='width:230px'>" + esc(value) + "</div></html>");
        if (kind != null) {
            v.setIcon(new StatusIcon(kind, 10));
            v.setForeground(kind == Kind.IDLE ? Theme.text() : StatusIcon.color(kind));
        }
        summary.add(v, g);
        g.weightx = 0;
        g.gridx = 0;
        return y + 1;
    }

    private static String esc(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
