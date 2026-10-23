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
    private static final Color CARD = new Color(250, 250, 252);
    private static final Color CARD_ON = new Color(236, 244, 255);
    private static final Color LINE = new Color(214, 218, 226);
    private static final Color MUTED = new Color(110, 115, 125);
    private static final Color ITEM = new Color(150, 95, 0);
    private static final Color SPEND = new Color(190, 40, 40);

    private Map<String, String> values = new LinkedHashMap<>();
    private final Runnable onChange;
    private String category = "";
    private String query = "";
    private boolean onlyManaged;
    private boolean editable;
    private final Map<String, Boolean> expanded = new LinkedHashMap<>();

    FeatureCards(Runnable onChange) {
        this.onChange = onChange;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
    }

    /** Shows a group's values (the map is edited in place). editable is false when no group is selected. */
    void show(Map<String, String> v, boolean canEdit) {
        values = v;
        editable = canEdit;
        rebuild();
    }

    void filter(String cat, String text, boolean managedOnly) {
        category = cat;
        query = text.trim().toLowerCase();
        onlyManaged = managedOnly;
        rebuild();
    }

    private void rebuild() {
        removeAll();
        int shown = 0;
        for (ModCatalog.Component c : ModCatalog.components()) {
            if (!category.isEmpty() && !c.category.equals(category)) continue;
            if (onlyManaged && !managed(c)) continue;
            if (!query.isEmpty() && !matches(c)) continue;
            add(card(c));
            add(Box.createVerticalStrut(8));
            shown++;
        }
        if (shown == 0) {
            JLabel none = new JLabel("Không có tính năng nào khớp bộ lọc.");
            none.setForeground(MUTED);
            add(none);
        }
        add(Box.createVerticalGlue());
        revalidate();
        repaint();
    }

    private boolean matches(ModCatalog.Component c) {
        StringBuilder b = new StringBuilder(c.title).append(' ').append(c.description);
        for (ModCatalog.Feature f : c.features()) b.append(' ').append(f.label).append(' ').append(f.note);
        return b.toString().toLowerCase().contains(query);
    }

    private boolean managed(ModCatalog.Component c) {
        for (String k : c.keys) {
            if (values.containsKey(k)) return true;
        }
        return false;
    }

    private JComponent card(ModCatalog.Component c) {
        boolean on = managed(c);
        JPanel card = new JPanel(new BorderLayout(0, 4));
        card.setBackground(on ? CARD_ON : CARD);
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(on ? new Color(150, 185, 235) : LINE),
            BorderFactory.createEmptyBorder(6, 8, 8, 10)));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        left.setOpaque(false);
        boolean open = expanded.getOrDefault(c.id, on);
        JButton toggle = new JButton(open ? "▾" : "▸");
        toggle.setBorderPainted(false);
        toggle.setContentAreaFilled(false);
        toggle.setFocusable(false);
        toggle.setMargin(new Insets(0, 0, 0, 0));
        toggle.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        toggle.setToolTipText(open ? "Thu gọn" : "Mở rộng");
        toggle.addActionListener(e -> {
            expanded.put(c.id, !open);
            rebuild();
        });
        JCheckBox manage = new JCheckBox("Quản lý", on);
        manage.setOpaque(false);
        manage.setEnabled(editable);
        manage.setToolTipText("Không tích: nhóm không đụng tới tính năng này, để nguyên như trong game");
        manage.addActionListener(e -> {
            setManaged(c, manage.isSelected());
            expanded.put(c.id, manage.isSelected());
            changed();
        });
        JLabel title = new JLabel(c.title, Icons.icon(Icons.ofCategory(c.category), 16), JLabel.LEFT);
        title.setIconTextGap(6);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 13f));
        left.add(toggle);
        left.add(manage);
        left.add(title);
        for (JLabel badge : badges(c)) left.add(badge);
        head.add(left, BorderLayout.WEST);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        right.setOpaque(false);
        if (c.mainKey != null) {
            JCheckBox main = new JCheckBox("Bật", "1".equals(values.get(c.mainKey)));
            main.setOpaque(false);
            main.setEnabled(editable && on);
            main.addActionListener(e -> set(c.mainKey, main.isSelected() ? "1" : "0"));
            right.add(main);
        } else {
            right.add(muted(summary(c)));
        }
        head.add(right, BorderLayout.EAST);
        card.add(head, BorderLayout.NORTH);

        if (open) {
            JPanel body = new JPanel(new GridBagLayout());
            body.setOpaque(false);
            int y = 0;
            if (!c.description.isEmpty()) {
                GridBagConstraints g = cell(0, y++);
                g.gridwidth = 3;
                body.add(muted(c.description), g);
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

    private int row(JPanel body, int y, ModCatalog.Feature f, boolean on, ModCatalog.Component c) {
        boolean can = editable && on;
        String v = values.getOrDefault(f.key, f.type == ModCatalog.Type.BOOL ? (f.onByDefault ? "1" : "0") : f.def);
        JComponent control;
        int planet = SkillNames.planetOf(f.key);
        if (planet >= 0) {
            control = skillPicker(f, planet, v);
        } else if (f.key.equals("farmmobs")) {
            control = mobPicker(f, v);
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
                    tf.setBorder(err == null ? new JTextField().getBorder() : BorderFactory.createLineBorder(SPEND));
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
            g.gridwidth = f.timed ? 1 : 3;
            body.add(control, g);
            if (f.timed) {
                int buf;
                try {
                    buf = Integer.parseInt(values.getOrDefault(f.key + ".buf", String.valueOf(ModCatalog.defaultBuffer(f.key))));
                } catch (NumberFormatException e) {
                    buf = ModCatalog.defaultBuffer(f.key);
                }
                JPanel bp = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
                bp.setOpaque(false);
                JSpinner sp = new JSpinner(new SpinnerNumberModel(Math.max(0, Math.min(3600, buf)), 0, 3600, 1));
                sp.setPreferredSize(new Dimension(70, sp.getPreferredSize().height));
                sp.setEnabled(can && "1".equals(v));
                sp.addChangeListener(e -> set(f.key + ".buf", String.valueOf(sp.getValue())));
                bp.add(muted("đệm"));
                bp.add(sp);
                bp.add(muted("giây"));
                body.add(bp, cell(1, y));
            }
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
        JLabel shown = new JLabel(SkillNames.describe(planet, value));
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
                JCheckBox cb = new JCheckBox(s.getValue() + "  (id " + s.getKey() + ")", order.contains(s.getKey()));
                cb.addActionListener(ev -> {
                    if (cb.isSelected()) order.add(s.getKey()); else order.remove(s.getKey());
                });
                boxes.put(s.getKey(), cb);
                list.add(cb);
            }
            String head = "<html>Skill " + SkillNames.PLANETS[planet] + ", ưu tiên theo thứ tự tích chọn. Bỏ hết = tự chọn"
                + " theo sát thương." + (SkillNames.learned(planet) ? ""
                : "<br>Danh sách thường gặp; đăng nhập một nhân vật " + SkillNames.PLANETS[planet]
                    + " để lấy đúng danh sách từ game.")
                + "</html>";
            JPanel all = new JPanel(new BorderLayout(0, 8));
            all.add(new JLabel(head), BorderLayout.NORTH);
            all.add(list, BorderLayout.CENTER);
            if (JOptionPane.showConfirmDialog(this, all, "Skill Tàn sát v2", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
                return;
            }
            StringBuilder b = new StringBuilder();
            for (Integer id : order) {
                if (boxes.containsKey(id)) b.append(b.length() > 0 ? "," : "").append(id);
            }
            set(f.key, b.toString());
            shown.setText(SkillNames.describe(planet, b.toString()));
        });
        p.add(shown);
        p.add(pick);
        return p;
    }

    /** "Xên con cấp 3 (60)  [Chọn quái…]": mob kinds by map (store.MobNames) as checkboxes. */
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
            Map<Integer, Map<Integer, String>> byMap = MobNames.byMap();
            for (Map.Entry<Integer, Map<Integer, String>> m : byMap.entrySet()) {
                JLabel head = new JLabel(MapNames.label(m.getKey()));
                head.setFont(head.getFont().deriveFont(Font.BOLD));
                list.add(head);
                for (Map.Entry<Integer, String> mob : m.getValue().entrySet()) {
                    JCheckBox cb = new JCheckBox("   " + mob.getValue() + "  (id " + mob.getKey() + ")", chosen.contains(mob.getKey()));
                    cb.addActionListener(ev -> {
                        if (cb.isSelected()) chosen.add(mob.getKey()); else chosen.remove(mob.getKey());
                    });
                    list.add(cb);
                }
            }
            if (byMap.isEmpty()) {
                list.add(new JLabel("Chưa có danh sách quái: cho một nhân vật vào map cần đánh để lấy từ game."));
            }
            JScrollPane scroll = new JScrollPane(list);
            scroll.setPreferredSize(new Dimension(420, 360));
            JPanel all = new JPanel(new BorderLayout(0, 8));
            all.add(new JLabel("<html>Tàn sát v2 chỉ đánh các loại quái được tích. Bỏ hết = đánh mọi quái.</html>"),
                BorderLayout.NORTH);
            all.add(scroll, BorderLayout.CENTER);
            if (JOptionPane.showConfirmDialog(this, all, "Quái Tàn sát v2", JOptionPane.OK_CANCEL_OPTION,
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
                if (f.timed) values.putIfAbsent(f.key + ".buf", String.valueOf(ModCatalog.defaultBuffer(f.key)));
            } else {
                values.remove(f.key);
                values.remove(f.key + ".buf");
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
        return managed(c) ? on + "/" + bools + " bật" : "";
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
        if (item) out.add(badge("tiêu item", ITEM));
        if (spend) out.add(badge("tiêu tài nguyên", SPEND));
        if (outside) out.add(badge("ngoài cơ chế game", SPEND));
        return out;
    }

    private JComponent badgeFor(ModCatalog.Feature f) {
        String v = values.get(f.key);
        if (v != null && f.check(v) == null && f.outsideMechanics(v)) return badge("ngoài cơ chế", SPEND);
        if (f.tier == ModCatalog.Tier.SPENDS) return badge(f.tier.badge, SPEND);
        if (f.tier == ModCatalog.Tier.CONSUMES && f.timed) return new JLabel("");
        return new JLabel("");
    }

    private static JLabel badge(String text, Color c) {
        JLabel l = new JLabel(text);
        l.setForeground(c);
        l.setFont(l.getFont().deriveFont(Font.PLAIN, 11f));
        l.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(c),
            BorderFactory.createEmptyBorder(0, 4, 0, 4)));
        return l;
    }

    private static JLabel muted(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(MUTED);
        l.setFont(l.getFont().deriveFont(11.5f));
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
        g.insets = new Insets(3, x == 0 ? 26 : 10, 3, 0);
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
