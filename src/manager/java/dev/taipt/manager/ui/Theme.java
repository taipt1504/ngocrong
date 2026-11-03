package dev.taipt.manager.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.Window;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.formdev.flatlaf.FlatLaf;

import dev.taipt.manager.ManagerLog;
import dev.taipt.manager.ui.theme.Fonts;
import dev.taipt.manager.ui.theme.NroDark;
import dev.taipt.manager.ui.theme.NroLight;

/**
 * Look and feel (FlatLaf light or dark) and the design tokens of the Control Manager: status colors, surfaces,
 * spacing, text styles (docs/control-manager/ui-redesign.md). Colors are read at paint/build time, so a theme switch
 * only needs a repaint and a rebuild of what caches them. Swing thread only, except install() before the UI exists.
 */
public final class Theme {
    /** Spacing scale (px). */
    public static final int S1 = 4;
    public static final int S2 = 8;
    public static final int S3 = 12;
    public static final int S4 = 16;

    private static final String FILE = "ui.properties";
    private static boolean dark;
    private static Path dir;
    private static final Properties saved = new Properties();

    private Theme() {
    }

    /** Applies the saved theme (light by default) to every open window. */
    public static void install(Path managerDir) {
        dir = managerDir;
        Properties p = saved;
        Path f = managerDir.resolve(FILE);
        if (Files.isRegularFile(f)) {
            try (InputStream in = Files.newInputStream(f)) {
                p.load(in);
            } catch (IOException e) {
                ManagerLog.warn("Không đọc được " + f + ": " + e);
            }
        }
        useScale(p); // read once by FlatLaf: before its first install below
        apply("dark".equals(p.getProperty("theme")));
    }

    /** The saved Cỡ chữ as flatlaf.uiScale, unless one was given on the command line. */
    static void useScale(Properties p) {
        String scale = p.getProperty("ui.scale", "");
        if (SCALES.contains(scale) && !scale.equals("1") && System.getProperty("flatlaf.uiScale") == null) {
            System.setProperty("flatlaf.uiScale", scale);
        }
    }

    /** Cỡ chữ of Cài đặt → Hiển thị (3.5): flatlaf.uiScale values, taken at the next start. */
    public static final java.util.List<String> SCALES = java.util.Arrays.asList("0.9", "1", "1.15", "1.3");

    /** A font size of the type scale (13 body, 18 title...) times the UI scale: what deriveFont takes. */
    public static float pt(float size) {
        return com.formdev.flatlaf.util.UIScale.scale(size);
    }

    /** A size in px (row heights) times the UI scale. */
    public static int px(int size) {
        return com.formdev.flatlaf.util.UIScale.scale(size);
    }

    public static boolean dark() {
        return dark;
    }

    /** Switches light/dark, saves the choice and restyles every open window. */
    public static void setDark(boolean on) {
        apply(on);
        remember("theme", on ? "dark" : "light");
    }

    /** A small UI preference kept across runs (theme, last tab). */
    public static String recall(String key, String def) {
        return saved.getProperty(key, def);
    }

    /** Kept at once; the file is written on manager-io 200 ms after the last change (a page switch never waits on disk). */
    public static void remember(String key, String value) {
        if (value.equals(saved.getProperty(key))) return;
        saved.setProperty(key, value);
        if (dir == null) return;
        Path f = dir.resolve(FILE);
        Properties copy = (Properties) saved.clone();
        dev.taipt.manager.store.StoreWriter.shared().submit(FILE, 200, () -> {
            try (OutputStream out = Files.newOutputStream(f)) {
                copy.store(out, "Control Manager UI");
            }
        }, e -> ManagerLog.warn("Không lưu được " + FILE + ": " + e));
    }

    private static void apply(boolean on) {
        dark = on;
        UIManager.put("Component.arc", 8);
        UIManager.put("Button.arc", 8);
        UIManager.put("TextComponent.arc", 8);
        UIManager.put("CheckBox.arc", 4);
        UIManager.put("Component.focusWidth", 2); // the focus ring stays visible everywhere (3.8)
        UIManager.put("ScrollBar.showButtons", false);
        UIManager.put("ScrollBar.width", 10);
        UIManager.put("ScrollBar.thumbArc", 999);
        UIManager.put("ScrollBar.thumbInsets", new java.awt.Insets(2, 2, 2, 2));
        UIManager.put("TabbedPane.showTabSeparators", false);
        UIManager.put("TabbedPane.tabHeight", 34);
        UIManager.put("TabbedPane.selectedBackground", null);
        UIManager.put("Table.showHorizontalLines", true);
        UIManager.put("Table.showVerticalLines", false);
        UIManager.put("Table.intercellSpacing", new java.awt.Dimension(0, 1));
        UIManager.put("TitlePane.unifiedBackground", true);
        UIManager.put("SplitPaneDivider.style", "plain");
        FlatLaf laf = on ? new NroDark() : new NroLight();
        try {
            UIManager.setLookAndFeel(laf);
        } catch (Exception e) {
            ManagerLog.warn("Không dùng được FlatLaf: " + e);
            return;
        }
        Font vi = Fonts.vietnamese(UIManager.getFont("defaultFont"));
        if (vi != null) UIManager.put("defaultFont", vi); // the system font lacks Vietnamese marks: one that has them
        for (Window w : Window.getWindows()) {
            SwingUtilities.updateComponentTreeUI(w);
        }
        for (Runnable r : LISTENERS) r.run();
    }

    private static final java.util.List<Runnable> LISTENERS = new java.util.concurrent.CopyOnWriteArrayList<>();

    /** Runs after every theme switch (Swing thread), for what caches colors. */
    public static void onChange(Runnable r) {
        LISTENERS.add(r);
    }

    // ---- tokens (ui/theme/NroLight.properties, NroDark.properties; ThemeContrastTest checks the pairs) -----------

    /** Chip fill: a status color at this alpha over the surface (ThemeContrastTest checks the text on it). */
    static final int TINT_LIGHT = 22;
    static final int TINT_DARK = 40;

    private static Color token(String key, int light, int dark) {
        Color c = UIManager.getColor("Nro." + key);
        return c != null ? c : new Color(Theme.dark ? dark : light);
    }

    public static Color bg() { return token("bg", 0xF8FAFC, 0x0F172A); }

    public static Color surface() { return token("surface", 0xFFFFFF, 0x1E293B); }

    public static Color surfaceRaised() { return token("surfaceRaised", 0xF1F5F9, 0x273449); }

    public static Color text() { return token("text", 0x0F172A, 0xF1F5F9); }

    public static Color onAccent() { return token("onAccent", 0xFFFFFF, 0x0F172A); }

    public static Color onDanger() { return token("onDanger", 0xFFFFFF, 0xFFFFFF); }

    public static Color onOk() { return token("onOk", 0xFFFFFF, 0x0F172A); }

    public static Color selected() { return token("selected", 0xFFF7ED, 0x3A2A1E); }

    // status colors (dark ops palette: running green, failed red, waiting amber, working blue); never alone: always
    // with an icon shape and a word (3.5)

    public static Color ok() { return token("ok", 0x157236, 0x4ADE80); }

    public static Color busy() { return token("info", 0x1D4ED8, 0x93C5FD); }

    public static Color waitColor() { return token("warn", 0xA14A08, 0xFBBF24); }

    public static Color err() { return token("danger", 0xB91C1C, 0xFCA5A5); }

    public static Color muted() { return token("textMuted", 0x475569, 0x94A3B8); }

    /** Text and line icons. */
    public static Color ink() { return token("icon", 0x334155, 0xCBD5E1); }

    public static Color accent() { return token("accent", 0xC2410C, 0xFB923C); }

    // ---- surfaces ----------------------------------------------------------------------------------------------

    public static Color card() { return surface(); }

    /** A managed feature card (FeatureCards): a quiet tint, not the selection's. */
    public static Color cardOn() { return token("managed", 0xFFF7ED, 0x243149); }

    public static Color cardOnLine() { return token("managedBorder", 0xF3B27A, 0x8A5A33); }

    public static Color line() { return token("border", 0xE2E8F0, 0x334155); }

    public static Color lineOn() { return token("selectedBorder", 0xC2410C, 0xFB923C); }

    /** A translucent fill of a status color, behind status chips. */
    public static Color tint(Color c) { return new Color(c.getRed(), c.getGreen(), c.getBlue(), dark ? TINT_DARK : TINT_LIGHT); }

    /** A 1-px line on the given sides in the current line color (read when painted, so it follows the theme). */
    public static javax.swing.border.Border lines(int top, int left, int bottom, int right) {
        return new javax.swing.border.AbstractBorder() {
            @Override
            public void paintBorder(java.awt.Component c, java.awt.Graphics g, int x, int y, int w, int h) {
                g.setColor(line());
                if (top > 0) g.fillRect(x, y, w, 1);
                if (bottom > 0) g.fillRect(x, y + h - 1, w, 1);
                if (left > 0) g.fillRect(x, y, 1, h);
                if (right > 0) g.fillRect(x + w - 1, y, 1, h);
            }

            @Override
            public java.awt.Insets getBorderInsets(java.awt.Component c) {
                return new java.awt.Insets(top, left, bottom, right);
            }
        };
    }

    // ---- text styles -------------------------------------------------------------------------------------------

    /** Section title above a list or table, in place of a titled border. */
    public static JLabel header(String text, String icon) {
        JLabel l = new JLabel(text, icon != null ? Icons.icon(icon, 14) : null, JLabel.LEFT);
        l.setIconTextGap(6);
        l.setFont(l.getFont().deriveFont(Font.BOLD, Theme.pt(13f)));
        l.setBorder(BorderFactory.createEmptyBorder(S1, S1, S1, 0));
        return l;
    }

    /** Secondary text: hints, notes, empty states. */
    public static JLabel note(String text) {
        JLabel l = new JLabel(text);
        mute(l);
        return l;
    }

    /** Muted color that follows the theme (re-read on each paint through the UI's foreground). */
    public static void mute(JComponent c) {
        c.putClientProperty("FlatLaf.styleClass", "small");
        c.putClientProperty("FlatLaf.style", "foreground: $Label.disabledForeground");
    }

    /** The main action of a panel: filled accent button. */
    public static void primary(JButton b) {
        b.putClientProperty("FlatLaf.style", "background: $Nro.accent; foreground: $Nro.onAccent; borderColor: $Nro.accent;"
            + " hoverBackground: $Nro.accentHover; pressedBackground: $Nro.accentPressed; font: bold");
    }

    /** The red "Dừng tất cả": filled danger button (green "Tiếp tục" with ok = true). */
    public static void danger(JButton b, boolean ok) {
        b.putClientProperty("FlatLaf.style", ok
            ? "background: $Nro.ok; foreground: $Nro.onOk; borderColor: $Nro.ok; font: bold"
            : "background: $Nro.dangerFill; foreground: $Nro.onDanger; borderColor: $Nro.dangerFill;"
                + " hoverBackground: $Nro.dangerFillHover; font: bold");
    }

    /** Toolbar style for a button that sits in a row of tools. */
    public static <T extends JComponent> T tool(T c) {
        c.putClientProperty("JButton.buttonType", "toolBarButton");
        c.setFocusable(false);
        return c;
    }

    /** Placeholder and leading icon of a search field. */
    public static void search(javax.swing.JTextField f, String placeholder) {
        f.putClientProperty("JTextField.placeholderText", placeholder);
        f.putClientProperty("JTextField.leadingIcon", Icons.icon(Icons.SEARCH, 14));
        f.putClientProperty("JTextField.showClearButton", true);
    }
}
