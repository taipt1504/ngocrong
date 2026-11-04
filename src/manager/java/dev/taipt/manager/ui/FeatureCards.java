package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.Scrollable;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;

import dev.taipt.manager.mod.ModCatalog;
import dev.taipt.manager.mod.SkillNames;
import dev.taipt.manager.store.MapNames;
import dev.taipt.manager.store.MobNames;

/**
 * The selected group's features as cards, one per feature component (ModCatalog.Component): a header with
 * "Quản lý", the title, risk badges and the main switch; a body with the component's options. Filtered by
 * category, search text and "only managed". Edits go to the shared values map; onChange is called after each.
 * Swing thread only.
 */
final class FeatureCards extends JPanel implements Scrollable {

    private Map<String, String> values = new LinkedHashMap<>();
    private final Runnable onChange;
    private String category = "";
    private String query = "";
    private boolean onlyManaged;
    private boolean editable;
    private final Map<String, Boolean> expanded = new LinkedHashMap<>();

    /** The maps the group's characters stand in now (the mob picker shows only theirs); empty: unknown. */
    private java.util.function.Supplier<Set<Integer>> currentMaps = java.util.Collections::emptySet;

    void setCurrentMaps(java.util.function.Supplier<Set<Integer>> maps) {
        currentMaps = maps != null ? maps : java.util.Collections::emptySet;
    }

    FeatureCards(Runnable onChange) {
        this.onChange = onChange;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(Theme.S2, Theme.S2, Theme.S2, Theme.S2));
        // item icons are decoded off the Swing thread after the cards asked for them: the icons paint themselves from
        // the cache (IconCache), so a batch only needs a repaint, never a rebuild
        dev.taipt.manager.store.ItemIcons.addListener(() -> {
            if (!iconsPending) {
                iconsPending = true;
                javax.swing.SwingUtilities.invokeLater(() -> {
                    iconsPending = false;
                    repaint();
                });
            }
        });
    }

    private volatile boolean iconsPending;

    /** Shows a group's values (the map is edited in place). editable is false when no group is selected. */
    void show(Map<String, String> v, boolean canEdit) {
        values = v;
        editable = canEdit;
        rebuild();
    }

    /** Category, search text, managed only: shows and hides the cards already built (no rebuild). */
    void filter(String cat, String text, boolean managedOnly) {
        long perfT0 = dev.taipt.manager.perf.Perf.start();
        category = cat;
        query = text.trim();
        onlyManaged = managedOnly;
        applyVisibility();
        dev.taipt.manager.perf.Perf.end("ui.cards.filter", perfT0);
    }

    /** Every card, built once per group shown or structural change: {component, card, gap after it}. */
    private final java.util.List<Object[]> built = new java.util.ArrayList<>();
    private JPanel none;
    /** "Xoá tìm kiếm" on the no-match line (control-manager.md 3.7); set by the panel that owns the search field. */
    Runnable clearSearch = () -> { };

    /** Width of the last description laid out (WrapText), the first guess for the next rebuild's. */
    private int textWidth;

    private void rebuild() {
        long perfT0 = dev.taipt.manager.perf.Perf.start();
        // the list stays where it was: a rebuild (a switch, "Quản lý", a picker) must not move what the user looks at
        javax.swing.JViewport vp = getParent() instanceof javax.swing.JViewport ? (javax.swing.JViewport) getParent() : null;
        java.awt.Point at = vp != null ? vp.getViewPosition() : null;
        removeAll();
        built.clear();
        for (ModCatalog.Component c : ModCatalog.components()) {
            java.awt.Component card = card(c);
            java.awt.Component gap = Box.createVerticalStrut(Theme.S1 + 2);
            add(card);
            add(gap);
            built.add(new Object[] {c, card, gap});
        }
        none = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, Theme.S2, 0));
        none.setOpaque(false);
        none.setAlignmentX(LEFT_ALIGNMENT);
        JLabel noneText = new JLabel("Không có tính năng nào khớp bộ lọc.");
        noneText.setForeground(Theme.muted());
        javax.swing.JButton clear = new javax.swing.JButton("Xoá tìm kiếm");
        clear.addActionListener(e -> clearSearch.run());
        none.add(noneText);
        none.add(clear);
        add(none);
        add(Box.createVerticalGlue());
        applyVisibility();
        if (at != null && at.y > 0 && vp.isShowing()) {
            vp.validate();
            int max = Math.max(0, getHeight() - vp.getExtentSize().height);
            vp.setViewPosition(new java.awt.Point(0, Math.min(at.y, max)));
        }
        dev.taipt.manager.perf.Perf.end("ui.cards.rebuild", perfT0); // probe 8
    }

    private void applyVisibility() {
        int shown = 0;
        for (Object[] b : built) {
            ModCatalog.Component c = (ModCatalog.Component) b[0];
            boolean v = (category.isEmpty() || c.category.equals(category)) && (!onlyManaged || managed(c))
                && (query.isEmpty() || matches(c));
            ((java.awt.Component) b[1]).setVisible(v);
            ((java.awt.Component) b[2]).setVisible(v);
            if (v) shown++;
        }
        if (none != null) none.setVisible(shown == 0);
        revalidate();
        repaint();
    }

    private boolean matches(ModCatalog.Component c) {
        StringBuilder b = new StringBuilder(c.title).append(' ').append(c.description).append(' ').append(c.todo);
        for (ModCatalog.Feature f : c.features()) b.append(' ').append(f.label).append(' ').append(f.note);
        return dev.taipt.manager.ui.shell.Fold.matches(query, b.toString() + " " + c.category);
    }

    private boolean managed(ModCatalog.Component c) {
        for (String k : c.keys) {
            if (values.containsKey(k)) return true;
        }
        return false;
    }

    private JComponent card(ModCatalog.Component c) {
        if (!c.built()) return pending(c);
        boolean on = managed(c);
        JPanel card = new JPanel(new BorderLayout(0, 0)) {
            @Override
            protected void paintComponent(java.awt.Graphics g0) {
                java.awt.Graphics2D g = (java.awt.Graphics2D) g0.create();
                g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                g.setColor(on ? Theme.cardOn() : Theme.card());
                g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g.setColor(on ? Theme.cardOnLine() : Theme.line());
                g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(Theme.S1, Theme.S2, Theme.S1, Theme.S3));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        // one line: [chevron] [Quản lý] [icon title] [badges] ............ [Bật | n/m bật]
        JPanel head = new JPanel(new GridBagLayout());
        head.setOpaque(false);
        boolean open = expanded.getOrDefault(c.id, on);
        Runnable flip = () -> {
            expanded.put(c.id, !open);
            rebuild();
        };
        JButton toggle = new JButton(open ? "▾" : "▸");
        toggle.setBorderPainted(false);
        toggle.setContentAreaFilled(false);
        toggle.setFocusable(false);
        toggle.setMargin(new Insets(0, 0, 0, 0));
        toggle.setPreferredSize(new Dimension(Theme.px(20), Theme.px(24)));
        toggle.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        toggle.setToolTipText(open ? "Thu gọn" : "Mở rộng");
        toggle.addActionListener(e -> flip.run());
        JCheckBox manage = new JCheckBox("Quản lý", on);
        manage.setOpaque(false);
        manage.setEnabled(editable);
        manage.setFont(manage.getFont().deriveFont(Theme.pt(11.5f)));
        manage.setToolTipText("Không tích: nhóm không đụng tới tính năng này, để nguyên như trong game");
        manage.addActionListener(e -> {
            setManaged(c, manage.isSelected());
            expanded.put(c.id, manage.isSelected());
            changed();
        });
        JLabel title = new JLabel(c.title, Icons.icon(Icons.ofCategory(c.category), 16), JLabel.LEFT);
        title.setIconTextGap(6);
        title.setFont(title.getFont().deriveFont(Font.BOLD, Theme.pt(13f)));
        title.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        title.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                flip.run();
            }
        });
        JPanel badgeRow = new JPanel(new FlowLayout(FlowLayout.LEFT, Theme.S1, 0));
        badgeRow.setOpaque(false);
        for (JLabel badge : badges(c)) badgeRow.add(badge);
        JComponent right;
        if (c.mainKey != null) {
            JCheckBox main = new JCheckBox("Bật", "1".equals(values.get(c.mainKey)));
            main.setOpaque(false);
            main.setEnabled(editable && on);
            main.setFont(main.getFont().deriveFont(Font.BOLD));
            main.addActionListener(e -> set(c.mainKey, main.isSelected() ? "1" : "0"));
            right = main;
        } else {
            right = muted(summary(c));
        }
        GridBagConstraints hg = new GridBagConstraints();
        hg.anchor = GridBagConstraints.CENTER;
        hg.gridy = 0;
        hg.insets = new Insets(0, 0, 0, Theme.S2);
        head.add(toggle, hg);
        head.add(manage, hg);
        head.add(title, hg);
        head.add(badgeRow, hg);
        hg.weightx = 1;
        head.add(Box.createHorizontalGlue(), hg);
        hg.weightx = 0;
        head.add(helpButton(c), hg);
        hg.insets = new Insets(0, 0, 0, 0);
        head.add(right, hg);
        card.add(head, BorderLayout.NORTH);

        if (open) {
            JPanel body = new JPanel(new GridBagLayout());
            body.setOpaque(false);
            body.setBorder(BorderFactory.createCompoundBorder(Theme.lines(1, 0, 0, 0),
                BorderFactory.createEmptyBorder(Theme.S1, 0, Theme.S2, 0)));
            int y = 0;
            if (!c.description.isEmpty()) {
                GridBagConstraints g = cell(0, y++);
                g.gridwidth = 3;
                g.fill = GridBagConstraints.HORIZONTAL;
                g.weightx = 1;
                body.add(wrapped(c.description), g);
            }
            if (!c.todo.isEmpty()) {
                GridBagConstraints g = cell(0, y++);
                g.gridwidth = 3;
                JLabel todo = muted("Đang làm: " + c.todo + ".");
                todo.setForeground(Theme.waitColor());
                body.add(todo, g);
            }
            for (ModCatalog.Feature f : c.features()) {
                if (f.key.equals(c.mainKey)) continue;
                y = row(body, y, f, on, c);
            }
            card.add(body, BorderLayout.CENTER);
        }
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, card.getPreferredSize().height));
        return card;
    }

    /**
     * "?" of a card (docs/design/control-manager.md 3.6): what the player chooses (the card's settings, with the tier of
     * each) and what the mod does by itself (the card's description), from the catalog.
     */
    private JComponent helpButton(ModCatalog.Component c) {
        JButton help = new JButton("?");
        help.putClientProperty("JButton.buttonType", "help");
        help.setFocusable(false);
        help.setToolTipText("Bạn chọn / Mod tự làm");
        help.getAccessibleContext().setAccessibleName("Trợ giúp " + c.title);
        help.addActionListener(e -> {
            StringBuilder b = new StringBuilder("<html><div style='width:320px'><b>").append(esc(c.title)).append("</b>");
            b.append("<p style='margin-top:6px'><b>Bạn chọn</b></p><ul style='margin-left:14px;margin-top:2px'>");
            for (ModCatalog.Feature f : c.features()) {
                b.append("<li>").append(esc(f.label));
                if (f.tier != ModCatalog.Tier.SAFE) b.append(" <i>(").append(f.tier.badge).append(")</i>");
                if (!f.mechanics.isEmpty()) b.append(" <i>— trong cơ chế ").append(esc(f.mechanics)).append("</i>");
                b.append("</li>");
            }
            b.append("</ul>");
            b.append("<p style='margin-top:6px'><b>Mod tự làm</b></p><p>")
                .append(c.description.isEmpty() ? "Áp đúng giá trị bạn chọn khi vào game và khi Lưu và áp dụng; không cần"
                    + " thao tác thêm." : esc(c.description)).append("</p>");
            if (!c.todo.isEmpty()) b.append("<p style='margin-top:6px'><i>Còn thiếu: ").append(esc(c.todo)).append("</i></p>");
            b.append("</div></html>");
            javax.swing.JPopupMenu pop = new javax.swing.JPopupMenu();
            JLabel l = new JLabel(b.toString());
            l.setBorder(BorderFactory.createEmptyBorder(Theme.S2, Theme.S3, Theme.S2, Theme.S3));
            pop.add(l);
            pop.show(help, help.getWidth() - pop.getPreferredSize().width, help.getHeight());
        });
        return help;
    }

    private static String esc(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    /** A card of the request that is not built yet: greyed, no switch, what it will do. */
    private JComponent pending(ModCatalog.Component c) {
        JPanel card = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(java.awt.Graphics g0) {
                java.awt.Graphics2D g = (java.awt.Graphics2D) g0.create();
                g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                g.setColor(Theme.line());
                g.setStroke(new java.awt.BasicStroke(1f, java.awt.BasicStroke.CAP_BUTT, java.awt.BasicStroke.JOIN_ROUND,
                    1f, new float[] {4f, 3f}, 0f));
                g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                g.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(Theme.S1 + 2, Theme.S2 + 20, Theme.S1 + 2, Theme.S3));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel title = new JLabel(c.title, Icons.icon(Icons.ofCategory(c.category), 16, Theme.muted()), JLabel.LEFT);
        title.setIconTextGap(6);
        title.setForeground(Theme.muted());
        title.setFont(title.getFont().deriveFont(Font.BOLD, Theme.pt(13f)));
        GridBagConstraints g = new GridBagConstraints();
        g.gridy = 0;
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(0, 0, 0, Theme.S2);
        card.add(title, g);
        card.add(badge("chưa làm", Theme.muted()), g);
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        card.add(muted(c.todo), g);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, card.getPreferredSize().height));
        return card;
    }

    private int row(JPanel body, int y, ModCatalog.Feature f, boolean on, ModCatalog.Component c) {
        boolean can = editable && on;
        String v = values.getOrDefault(f.key, f.type == ModCatalog.Type.BOOL ? (f.onByDefault ? "1" : "0") : f.def);
        JComponent control;
        int planet = SkillNames.planetOf(f.key);
        if (planet >= 0) {
            control = skillPicker(f, planet, v);
        } else if (f.key.equals("farmmobs")) {
            control = mobPicker(f, v);
        } else if (f.key.equals("mapgoal")) {
            control = mapPicker(f, v);
        } else if (f.key.equals("pickids") || f.key.equals("nopickids") || f.key.equals("dropids")) {
            control = itemPicker(f, v);
        } else if (f.key.equals("itemusems")) {
            control = itemUse(f, v);
        } else if (f.key.equals("bossnames")) {
            control = bossPicker(f, v);
        } else switch (f.type) {
            case BOOL: {
                JCheckBox cb = new JCheckBox(shortLabel(f, c), "1".equals(v));
                cb.setOpaque(false);
                cb.addActionListener(e -> set(f.key, cb.isSelected() ? "1" : "0"));
                control = cb;
                break;
            }
            case INT: {
                int n;
                try {
                    n = Integer.parseInt(v);
                } catch (NumberFormatException e) {
                    n = Integer.parseInt(f.def);
                }
                JSpinner sp = new JSpinner(new SpinnerNumberModel(Math.max(f.min, Math.min(f.max, n)), f.min, f.max, 1));
                sp.setPreferredSize(new Dimension(f.max > 99999 ? 110 : 80, sp.getPreferredSize().height));
                sp.addChangeListener(e -> set(f.key, String.valueOf(sp.getValue())));
                control = sp;
                break;
            }
            case ENUM: {
                JComboBox<String> box = new JComboBox<>();
                int sel = 0;
                for (int i = 0; i < f.options.length; i++) {
                    box.addItem(f.options[i].substring(f.options[i].indexOf('|') + 1));
                    if (f.options[i].startsWith(v + "|")) sel = i;
                }
                box.setSelectedIndex(sel);
                box.addActionListener(e -> {
                    String o = f.options[box.getSelectedIndex()];
                    set(f.key, o.substring(0, o.indexOf('|')));
                });
                control = box;
                break;
            }
            default: {
                JTextField tf = new JTextField(v, 22);
                Runnable commit = () -> {
                    String err = f.check(tf.getText().trim());
                    tf.setBorder(err == null ? new JTextField().getBorder() : BorderFactory.createLineBorder(Theme.err()));
                    tf.setToolTipText(err);
                    if (err == null && !tf.getText().trim().equals(values.getOrDefault(f.key, ""))) set(f.key, tf.getText().trim());
                };
                tf.addActionListener(e -> commit.run());
                tf.addFocusListener(new FocusAdapter() {
                    @Override
                    public void focusLost(FocusEvent e) {
                        commit.run();
                    }
                });
                tf.setMinimumSize(tf.getPreferredSize()); // the hint row below must not squeeze it
                control = tf;
            }
        }
        control.setEnabled(can);
        control.setToolTipText(tip(f));

        if (f.type == ModCatalog.Type.BOOL) {
            GridBagConstraints g = cell(0, y);
            g.gridwidth = 3;
            body.add(control, g);
            body.add(badgeFor(f), cell(2, y));
        } else {
            JLabel l = new JLabel(shortLabel(f, c));
            l.setEnabled(can);
            body.add(l, cell(0, y));
            body.add(control, cell(1, y));
            body.add(badgeFor(f), cell(2, y));
        }
        return y + 1;
    }

    /** "Kaioken, Kamejoko  [Chọn skill…]": the planet's skills as checkboxes, in the order they were ticked. */
    private JComponent skillPicker(ModCatalog.Feature f, int planet, String value) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        p.setOpaque(false);
        boolean byDamage = f.key.startsWith("farmskill") || f.key.startsWith("bossskill") || f.key.startsWith("petcallskill");
        String empty = byDamage ? "tự chọn theo sát thương" : "chưa chọn";
        JLabel shown = new JLabel(SkillNames.describe(planet, value, empty));
        JButton pick = new JButton("Chọn skill…");
        pick.addActionListener(e -> {
            List<Integer> order = new ArrayList<>();
            for (String s : values.getOrDefault(f.key, "").split(",")) {
                try {
                    if (!s.trim().isEmpty()) order.add(Integer.parseInt(s.trim()));
                } catch (NumberFormatException ignored) {
                    // dropped
                }
            }
            JPanel list = new JPanel(new GridLayout(0, 1));
            Map<Integer, JCheckBox> boxes = new LinkedHashMap<>();
            for (Map.Entry<Integer, String> s : SkillNames.skills(planet).entrySet()) {
                JCheckBox cb = new JCheckBox(s.getValue() + "  (id " + s.getKey() + ")",
                    ItemPickerDialog.icon(SkillNames.iconOf(s.getKey()), 20), order.contains(s.getKey()));
                cb.addActionListener(ev -> {
                    if (cb.isSelected()) order.add(s.getKey()); else order.remove(s.getKey());
                });
                boxes.put(s.getKey(), cb);
                list.add(cb);
            }
            String what = f.key.startsWith("skilllock") ? "bị đóng băng: chạm hoặc phím tắt vào skill này không có tác dụng."
                : f.key.startsWith("autoskill") ? "tự dùng khi hồi chiêu xong (TTNL khi HP hoặc KI ≤ 50 %, Trị thương khi"
                    + " HP < 70 %)."
                : "ưu tiên theo thứ tự tích chọn. Bỏ hết = tự chọn theo sát thương.";
            String head = "<html>Skill " + SkillNames.PLANETS[planet] + " " + what + (SkillNames.learned(planet) ? ""
                : "<br>Danh sách thường gặp; đăng nhập một nhân vật " + SkillNames.PLANETS[planet]
                    + " để lấy đúng danh sách từ game.")
                + "</html>";
            JPanel all = new JPanel(new BorderLayout(0, 8));
            all.add(new JLabel(head), BorderLayout.NORTH);
            all.add(list, BorderLayout.CENTER);
            if (JOptionPane.showConfirmDialog(this, all, f.label, JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
                return;
            }
            StringBuilder b = new StringBuilder();
            for (Integer id : order) {
                if (boxes.containsKey(id)) b.append(b.length() > 0 ? "," : "").append(id);
            }
            set(f.key, b.toString());
            shown.setText(SkillNames.describe(planet, b.toString(), empty));
        });
        p.add(shown);
        p.add(pick);
        return p;
    }

    /** "Xên con cấp 3 (60)  [Chọn quái…]": mob kinds by map (store.MobNames) as checkboxes. */
    /** An item list (Auto nhặt): the chosen items with their icons, and the picker. */
    private JComponent itemPicker(ModCatalog.Feature f, String value) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        p.setOpaque(false);
        String[] ids = value.trim().isEmpty() ? new String[0] : value.split(",");
        int shown = 0;
        for (String s : ids) {
            if (shown == 8) break;
            try {
                int id = Integer.parseInt(s.trim());
                dev.taipt.manager.store.ItemNames.Item it = dev.taipt.manager.store.ItemNames.get(id);
                JLabel l = new JLabel(it != null ? it.name : "item " + id,
                    it != null ? ItemPickerDialog.icon(it.icon, 18) : null, JLabel.LEFT);
                l.setToolTipText("id " + id);
                p.add(l);
                shown++;
            } catch (NumberFormatException ignored) {
                // skipped
            }
        }
        if (ids.length > shown) p.add(muted("+" + (ids.length - shown)));
        if (ids.length == 0) p.add(muted(f.key.equals("pickids") ? "mọi món" : "chưa chọn"));
        JButton pick = new JButton("Chọn item…");
        pick.addActionListener(e -> {
            String r = new ItemPickerDialog(javax.swing.SwingUtilities.getWindowAncestor(this), f.label,
                f.note.isEmpty() ? "Tích các item cần có trong danh sách." : f.note, values.getOrDefault(f.key, f.def),
                !f.key.equals("dropids")).showDialog();
            if (r != null) {
                set(f.key, r);
                javax.swing.SwingUtilities.invokeLater(this::rebuild);
            }
        });
        p.add(pick);
        return p;
    }

    /** Auto boss's list: each boss with its head icon (once a character saw it), and the picker. */
    private JComponent bossPicker(ModCatalog.Feature f, String value) {
        JPanel p = new JPanel(new WrapLayout(FlowLayout.LEFT, 6, 2));
        p.setOpaque(false);
        java.util.List<String> chosen = new ArrayList<>();
        for (String n : value.split(",")) {
            if (!n.trim().isEmpty()) chosen.add(n.trim());
        }
        for (String n : chosen) {
            p.add(new JLabel(n, ItemPickerDialog.icon(dev.taipt.manager.store.BossNames.icon(n), 18), JLabel.LEFT));
        }
        if (chosen.isEmpty()) p.add(muted("chưa chọn"));
        JButton pick = new JButton("Chọn boss…", Icons.icon(Icons.CROWN, 14));
        pick.addActionListener(e -> {
            Map<String, Integer> known = dev.taipt.manager.store.BossNames.all();
            JPanel list = new JPanel(new GridLayout(0, 1));
            Map<String, JCheckBox> boxes = new LinkedHashMap<>();
            for (Map.Entry<String, Integer> b : known.entrySet()) {
                JCheckBox cb = new JCheckBox(b.getKey(), ItemPickerDialog.icon(b.getValue(), 22), containsIgnoreCase(chosen, b.getKey()));
                boxes.put(b.getKey(), cb);
                list.add(cb);
            }
            if (known.isEmpty()) list.add(muted("Chưa gặp boss nào: tên boss sẽ hiện ở đây khi một nhân vật thấy boss trong map."));
            StringBuilder other = new StringBuilder();
            for (String n : chosen) {
                if (!containsIgnoreCase(new ArrayList<>(known.keySet()), n)) other.append(other.length() > 0 ? ", " : "").append(n);
            }
            JTextField extra = new JTextField(other.toString(), 28);
            Theme.search(extra, "Tên khác, cách nhau bằng dấu phẩy (khớp một phần tên)");
            extra.putClientProperty("JTextField.leadingIcon", null);
            JScrollPane scroll = new JScrollPane(list);
            scroll.setPreferredSize(new Dimension(360, 300));
            JPanel all = new JPanel(new BorderLayout(0, 8));
            all.add(new JLabel("<html>Boss đã gặp (tích để đánh). Tên khớp một phần: \"Fide\" khớp mọi boss Fide.</html>"),
                BorderLayout.NORTH);
            all.add(scroll, BorderLayout.CENTER);
            all.add(extra, BorderLayout.SOUTH);
            if (JOptionPane.showConfirmDialog(this, all, f.label, JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE)
                != JOptionPane.OK_OPTION) {
                return;
            }
            StringBuilder b = new StringBuilder();
            for (Map.Entry<String, JCheckBox> c : boxes.entrySet()) {
                if (c.getValue().isSelected()) b.append(b.length() > 0 ? ", " : "").append(c.getKey());
            }
            for (String n : extra.getText().split(",")) {
                if (!n.trim().isEmpty()) b.append(b.length() > 0 ? ", " : "").append(n.trim());
            }
            set(f.key, b.toString());
            javax.swing.SwingUtilities.invokeLater(this::rebuild);
        });
        p.add(pick);
        return p;
    }

    private static boolean containsIgnoreCase(java.util.List<String> list, String s) {
        for (String x : list) {
            if (x.equalsIgnoreCase(s)) return true;
        }
        return false;
    }

    /** Auto item's list: each chosen item with its icon and buffer, and the editor. */
    private JComponent itemUse(ModCatalog.Feature f, String value) {
        JPanel p = new JPanel(new WrapLayout(FlowLayout.LEFT, 6, 2));
        p.setOpaque(false);
        int n = 0;
        for (String part : value.split(",")) {
            String[] a = part.trim().split(":");
            try {
                int id = Integer.parseInt(a[0].trim());
                dev.taipt.manager.store.ItemNames.Item it = dev.taipt.manager.store.ItemNames.get(id);
                JLabel l = new JLabel((it != null ? it.name : "item " + id) + (a.length > 1 ? " · " + a[1].trim() + " ms" : ""),
                    it != null ? ItemPickerDialog.icon(it.icon, 18) : null, JLabel.LEFT);
                p.add(l);
                n++;
            } catch (NumberFormatException ignored) {
                // skipped
            }
        }
        if (n == 0) p.add(muted("chưa chọn"));
        JButton edit = new JButton("Chọn item…");
        edit.addActionListener(e -> {
            String r = new ItemUseDialog(javax.swing.SwingUtilities.getWindowAncestor(this), values.getOrDefault(f.key, ""))
                .showDialog();
            if (r != null) {
                set(f.key, r);
                javax.swing.SwingUtilities.invokeLater(this::rebuild);
            }
        });
        p.add(edit);
        return p;
    }

    /** "Map đích": the chosen map's name, a picker and a way to clear it. */
    private JComponent mapPicker(ModCatalog.Feature f, String value) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        p.setOpaque(false);
        int id;
        try {
            id = Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            id = -1;
        }
        p.add(new JLabel(id >= 0 ? MapNames.label(id) : "chưa chọn"));
        JButton pick = new JButton("Chọn map…", Icons.icon(Icons.MAP, 14));
        pick.addActionListener(e -> {
            int m = new MapPickerDialog(javax.swing.SwingUtilities.getWindowAncestor(this), "Map đích", "Chọn").showDialog();
            if (m >= 0) {
                set(f.key, String.valueOf(m));
                javax.swing.SwingUtilities.invokeLater(this::rebuild);
            }
        });
        p.add(pick);
        if (id >= 0) {
            JButton clear = new JButton("Bỏ");
            clear.addActionListener(e -> {
                set(f.key, "-1");
                javax.swing.SwingUtilities.invokeLater(this::rebuild);
            });
            p.add(clear);
        }
        return p;
    }

    /**
     * The mob picker's rows: the mobs of the maps in only (null: every map the characters have been in, then every
     * kind of the game's data); with only set, the chosen kinds of other maps follow, so they can be unticked.
     */
    private static void fillMobs(JPanel list, Set<Integer> chosen, Set<Integer> only) {
        Map<Integer, Map<Integer, String>> byMap = MobNames.byMap();
        Set<Integer> listed = new java.util.HashSet<>();
        for (Map.Entry<Integer, Map<Integer, String>> m : byMap.entrySet()) {
            if (only != null && !only.contains(m.getKey())) continue;
            list.add(bold(MapNames.label(m.getKey())));
            for (Map.Entry<Integer, String> mob : m.getValue().entrySet()) {
                list.add(mobBox(mob.getKey(), mob.getValue(), chosen));
                listed.add(mob.getKey());
            }
        }
        if (only != null && listed.isEmpty()) {
            list.add(new JLabel("   Chưa biết quái của map này: bấm Hiện mọi map."));
        }
        Map<Integer, String> kinds = MobNames.allKinds();
        if (only != null) {
            boolean head = false;
            for (Integer id : chosen) {
                if (listed.contains(id)) continue;
                if (!head) {
                    list.add(bold("Đã chọn ở map khác"));
                    head = true;
                }
                list.add(mobBox(id, kinds.getOrDefault(id, "quái " + id), chosen));
            }
            return;
        }
        // every kind of the game's data, for maps no character has been in yet
        list.add(bold("Mọi loại quái (dữ liệu game)"));
        for (Map.Entry<Integer, String> mob : kinds.entrySet()) {
            if (!listed.contains(mob.getKey())) list.add(mobBox(mob.getKey(), mob.getValue(), chosen));
        }
    }

    private static JLabel bold(String text) {
        JLabel l = new JLabel(text);
        l.setFont(l.getFont().deriveFont(Font.BOLD));
        return l;
    }

    private static JCheckBox mobBox(int id, String name, Set<Integer> chosen) {
        JCheckBox cb = new JCheckBox("   " + name + "  (id " + id + ")", chosen.contains(id));
        cb.addActionListener(ev -> {
            if (cb.isSelected()) chosen.add(id); else chosen.remove(id);
        });
        return cb;
    }

    private JComponent mobPicker(ModCatalog.Feature f, String value) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        p.setOpaque(false);
        JLabel shown = new JLabel(MobNames.describe(value));
        JButton pick = new JButton("Chọn quái…");
        pick.addActionListener(e -> {
            Set<Integer> chosen = new LinkedHashSet<>();
            for (String s : values.getOrDefault(f.key, "").split(",")) {
                try {
                    if (!s.trim().isEmpty()) chosen.add(Integer.parseInt(s.trim()));
                } catch (NumberFormatException ignored) {
                    // dropped
                }
            }
            JPanel list = new JPanel(new GridLayout(0, 1));
            Set<Integer> here = currentMaps.get();
            JCheckBox every = new JCheckBox("Hiện mọi map", here.isEmpty());
            every.setEnabled(!here.isEmpty());
            Runnable fill = () -> {
                list.removeAll();
                fillMobs(list, chosen, every.isSelected() ? null : here);
                list.revalidate();
                list.repaint();
            };
            every.addActionListener(ev -> fill.run());
            fill.run();
            JScrollPane scroll = new JScrollPane(list);
            scroll.setPreferredSize(new Dimension(420, 360));
            JPanel all = new JPanel(new BorderLayout(0, 8));
            JPanel top = new JPanel(new BorderLayout(0, 4));
            top.add(new JLabel("<html>Tàn sát chỉ đánh các loại quái được tích. Bỏ hết = đánh mọi quái. "
                + (here.isEmpty() ? "Chưa có nhân vật nào trong game: hiện mọi map."
                    : "Đang hiện map nhân vật đang đứng.") + "</html>"), BorderLayout.NORTH);
            top.add(every, BorderLayout.SOUTH);
            all.add(top, BorderLayout.NORTH);
            all.add(scroll, BorderLayout.CENTER);
            if (JOptionPane.showConfirmDialog(this, all, "Chỉ định quái để đánh", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
                return;
            }
            StringBuilder b = new StringBuilder();
            for (Integer id : chosen) b.append(b.length() > 0 ? "," : "").append(id);
            set(f.key, b.toString());
            shown.setText(MobNames.describe(b.toString()));
        });
        p.add(shown);
        p.add(pick);
        return p;
    }

    private void setManaged(ModCatalog.Component c, boolean on) {
        for (ModCatalog.Feature f : c.features()) {
            if (on) {
                values.putIfAbsent(f.key, f.type == ModCatalog.Type.BOOL
                    ? (f.key.equals(c.mainKey) || f.onByDefault ? "1" : "0") : f.def);
            } else {
                values.remove(f.key);
            }
        }
    }

    /**
     * Stores a value. The cards are rebuilt (later, outside the control's own event) only when the layout depends on
     * it: a main switch enables the options, a buff switch its buffer, a value can cross the mechanics limit.
     * Rebuilding on every spinner step would take the focus away while typing.
     */
    private void set(String key, String v) {
        ModCatalog.Feature f = ModCatalog.get(key);
        String old = values.put(key, v);
        boolean outsideChanged = f != null && !key.endsWith(".buf")
            && (old != null && f.check(old) == null && f.outsideMechanics(old)) != (f.check(v) == null && f.outsideMechanics(v));
        boolean structural = f != null && !key.endsWith(".buf")
            && (f.type == ModCatalog.Type.BOOL || isMain(key) || outsideChanged);
        onChange.run();
        if (structural) {
            javax.swing.SwingUtilities.invokeLater(this::rebuild);
        }
    }

    private static boolean isMain(String key) {
        for (ModCatalog.Component c : ModCatalog.components()) {
            if (key.equals(c.mainKey)) return true;
        }
        return false;
    }

    private void changed() {
        onChange.run();
        javax.swing.SwingUtilities.invokeLater(this::rebuild);
    }

    private String summary(ModCatalog.Component c) {
        int bools = 0;
        int on = 0;
        for (ModCatalog.Feature f : c.features()) {
            if (f.type == ModCatalog.Type.BOOL) {
                bools++;
                if ("1".equals(values.get(f.key))) on++;
            }
        }
        return managed(c) && bools > 0 ? on + "/" + bools + " bật" : "";
    }

    private List<JLabel> badges(ModCatalog.Component c) {
        boolean item = false;
        boolean spend = false;
        boolean outside = false;
        for (ModCatalog.Feature f : c.features()) {
            item |= f.tier == ModCatalog.Tier.CONSUMES;
            spend |= f.tier == ModCatalog.Tier.SPENDS;
            String v = values.get(f.key);
            outside |= v != null && f.check(v) == null && f.outsideMechanics(v);
        }
        List<JLabel> out = new ArrayList<>();
        if (!c.todo.isEmpty()) {
            JLabel b = badge("đang làm", Theme.busy());
            b.setToolTipText("Còn thiếu: " + c.todo);
            out.add(b);
        }
        if (item) out.add(badge("tiêu item", Theme.waitColor()));
        if (spend) out.add(badge("tiêu tài nguyên", Theme.err()));
        if (outside) out.add(badge("ngoài cơ chế game", Theme.err()));
        return out;
    }

    private JComponent badgeFor(ModCatalog.Feature f) {
        String v = values.get(f.key);
        if (v != null && f.check(v) == null && f.outsideMechanics(v)) return badge("ngoài cơ chế", Theme.err());
        if (f.tier == ModCatalog.Tier.SPENDS) return badge(f.tier.badge, Theme.err());
        return new JLabel("");
    }

    /** A small rounded tag: tinted fill, colored text. */
    private static JLabel badge(String text, Color c) {
        JLabel l = new JLabel(text) {
            @Override
            protected void paintComponent(java.awt.Graphics g0) {
                java.awt.Graphics2D g = (java.awt.Graphics2D) g0.create();
                g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                g.setColor(Theme.tint(c));
                g.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
                g.dispose();
                super.paintComponent(g0);
            }
        };
        l.setForeground(c);
        l.setFont(l.getFont().deriveFont(Font.BOLD, Theme.pt(10.5f)));
        l.setBorder(BorderFactory.createEmptyBorder(1, 7, 1, 7));
        return l;
    }

    /** A description that wraps to the card's width (the column is narrower with four columns). */
    private JComponent wrapped(String text) {
        WrapText a = new WrapText(text);
        a.setForeground(Theme.muted());
        a.setFont(new JLabel().getFont().deriveFont(Theme.pt(11.5f)));
        return a;
    }

    /**
     * Read-only text wrapped at word boundaries to the width it is given, drawn as plain lines: no document, view tree,
     * caret or focus of a JTextArea (whose caret scrolled the card list to itself after a rebuild). The height follows
     * the width: when a new width needs another line count it asks for a new layout once.
     */
    final class WrapText extends JComponent {
        private final String text;
        private List<String> lines = new ArrayList<>();
        private int linesFor = -1;
        private Font linesFont;

        WrapText(String text) {
            this.text = text;
            setOpaque(false);
            setFocusable(false);
        }

        private List<String> lines(int width) {
            Font f = getFont();
            if (width == linesFor && f == linesFont) return lines;
            java.awt.FontMetrics fm = getFontMetrics(f);
            List<String> out = new ArrayList<>();
            for (String para : text.split("\n", -1)) {
                StringBuilder line = new StringBuilder();
                for (String word : para.split(" ")) {
                    if (word.isEmpty()) continue;
                    String next = line.length() == 0 ? word : line + " " + word;
                    if (line.length() > 0 && fm.stringWidth(next) > width) {
                        out.add(line.toString());
                        line.setLength(0);
                        line.append(word);
                    } else {
                        line.setLength(0);
                        line.append(next);
                    }
                }
                out.add(line.toString());
            }
            lines = out;
            linesFor = width;
            linesFont = f;
            return out;
        }

        private int heightFor(int width) {
            Insets in = getInsets();
            return lines(Math.max(1, width - in.left - in.right)).size() * getFontMetrics(getFont()).getHeight()
                + in.top + in.bottom;
        }

        @Override
        public Dimension getPreferredSize() {
            if (isPreferredSizeSet()) return super.getPreferredSize();
            // not laid out yet: the width the descriptions had before the rebuild, so the first layout is the right one
            int w = getWidth() > 0 ? getWidth() : textWidth > 0 ? textWidth : 20 * getFontMetrics(getFont()).charWidth('m');
            return new Dimension(w, heightFor(w));
        }

        @Override
        public Dimension getMinimumSize() {
            return new Dimension(0, getPreferredSize().height);
        }

        @Override
        public void setBounds(int x, int y, int w, int h) {
            boolean refit = w != getWidth() && heightFor(w) != h;
            super.setBounds(x, y, w, h);
            if (w > 0) textWidth = w;
            if (refit) revalidate(); // the new width wraps to another height: one more layout pass
        }

        @Override
        protected void paintComponent(java.awt.Graphics g0) {
            java.awt.Graphics2D g = (java.awt.Graphics2D) g0.create();
            Object hints = java.awt.Toolkit.getDefaultToolkit().getDesktopProperty("awt.font.desktophints");
            if (hints instanceof Map) g.addRenderingHints((Map<?, ?>) hints); // the text antialiasing Swing uses
            else g.setRenderingHint(java.awt.RenderingHints.KEY_TEXT_ANTIALIASING, java.awt.RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g.setFont(getFont());
            g.setColor(getForeground());
            Insets in = getInsets();
            java.awt.FontMetrics fm = g.getFontMetrics();
            int y = in.top + fm.getAscent();
            for (String l : lines(Math.max(1, getWidth() - in.left - in.right))) {
                g.drawString(l, in.left, y);
                y += fm.getHeight();
            }
            g.dispose();
        }
    }

    private static JLabel muted(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(Theme.muted());
        l.setFont(l.getFont().deriveFont(Theme.pt(11.5f)));
        return l;
    }

    private static String tip(ModCatalog.Feature f) {
        String t = f.note;
        if (!f.mechanics.isEmpty()) t = (t.isEmpty() ? "" : t + " · ") + "cơ chế game: " + f.mechanics;
        return t.isEmpty() ? null : "<html><div style='width:320px'>" + t + "</div></html>";
    }

    /**
     * "Bán đồ: tối đa mỗi phiên" -> "Tối đa mỗi phiên" inside the "Bán đồ khi túi đầy" card; the prefix stays when
     * it names something else than the card ("Cho đậu: ..." inside "Đậu thần").
     */
    private static String shortLabel(ModCatalog.Feature f, ModCatalog.Component c) {
        int colon = f.label.indexOf(": ");
        if (colon <= 0 || colon > 24 || !c.title.toLowerCase().contains(f.label.substring(0, colon).toLowerCase())) {
            return f.label;
        }
        String s = f.label.substring(colon + 2);
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    private static GridBagConstraints cell(int x, int y) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = x;
        g.gridy = y;
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(3, x == 0 ? 28 : 10, 3, 0);
        if (x == 2) g.weightx = 1;
        return g;
    }

    // Scrollable: follow the viewport width so cards stretch, scroll vertically
    @Override
    public Dimension getPreferredScrollableViewportSize() {
        return getPreferredSize();
    }

    @Override
    public int getScrollableUnitIncrement(Rectangle r, int orientation, int direction) {
        return 16;
    }

    @Override
    public int getScrollableBlockIncrement(Rectangle r, int orientation, int direction) {
        return orientation == SwingConstants.VERTICAL ? r.height - 32 : r.width;
    }

    @Override
    public boolean getScrollableTracksViewportWidth() {
        return true;
    }

    @Override
    public boolean getScrollableTracksViewportHeight() {
        return false;
    }
}
