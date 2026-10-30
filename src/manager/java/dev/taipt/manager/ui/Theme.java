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

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;

import dev.taipt.manager.ManagerLog;

/**
 * Look and feel (FlatLaf light or dark) and the design tokens of the Control Manager: status colors, surfaces,
 * spacing, text styles (docs/control-manager/ui-redesign.md). Colors are read at paint/build time, so a theme switch
 * only needs a repaint and a rebuild of what caches them. Swing thread only, except install() before the UI exists.
 */
public final class Theme {
    /** Spacing scale (px). */
    static final int S1 = 4;
    static final int S2 = 8;
    static final int S3 = 12;
    static final int S4 = 16;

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
        apply("dark".equals(p.getProperty("theme")));
    }

    static boolean dark() {
        return dark;
    }

    /** Switches light/dark, saves the choice and restyles every open window. */
    static void setDark(boolean on) {
        apply(on);
        remember("theme", on ? "dark" : "light");
    }

    /** A small UI preference kept across runs (theme, last tab). */
    static String recall(String key, String def) {
        return saved.getProperty(key, def);
    }

    static void remember(String key, String value) {
        saved.setProperty(key, value);
        if (dir == null) return;
        try (OutputStream out = Files.newOutputStream(dir.resolve(FILE))) {
            saved.store(out, "Control Manager UI");
        } catch (IOException e) {
            ManagerLog.warn("Không lưu được " + FILE + ": " + e);
        }
    }

    private static void apply(boolean on) {
        dark = on;
        UIManager.put("Component.arc", 8);
        UIManager.put("Button.arc", 8);
        UIManager.put("TextComponent.arc", 8);
        UIManager.put("CheckBox.arc", 4);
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
        UIManager.put("@accentColor", "#E87A1E");
        FlatLaf laf = on ? new FlatDarkLaf() : new FlatLightLaf();
        try {
            UIManager.setLookAndFeel(laf);
        } catch (Exception e) {
            ManagerLog.warn("Không dùng được FlatLaf: " + e);
            return;
        }
        for (Window w : Window.getWindows()) {
            SwingUtilities.updateComponentTreeUI(w);
        }
    }

    // ---- status colors (RPA dashboard palette: running green, failed red, queued amber, working blue) ----------

    static Color ok() { return dark ? new Color(0x4A, 0xDE, 0x80) : new Color(0x16, 0xA3, 0x4A); }

    static Color busy() { return dark ? new Color(0x60, 0xA5, 0xFA) : new Color(0x25, 0x63, 0xEB); }

    static Color waitColor() { return dark ? new Color(0xFB, 0xBF, 0x24) : new Color(0xB4, 0x53, 0x09); }

    static Color err() { return dark ? new Color(0xF8, 0x71, 0x71) : new Color(0xDC, 0x26, 0x26); }

    static Color muted() { return dark ? new Color(0x94, 0xA3, 0xB8) : new Color(0x64, 0x74, 0x8B); }

    /** Text and line icons. */
    static Color ink() { return dark ? new Color(0xCB, 0xD5, 0xE1) : new Color(0x33, 0x41, 0x55); }

    static Color accent() { return new Color(0xE8, 0x7A, 0x1E); }

    // ---- surfaces ----------------------------------------------------------------------------------------------

    static Color card() { return dark ? new Color(0x2B, 0x2D, 0x30) : new Color(0xFF, 0xFF, 0xFF); }

    static Color cardOn() { return dark ? new Color(0x2F, 0x3A, 0x4A) : new Color(0xEF, 0xF6, 0xFF); }

    static Color line() { return dark ? new Color(0x43, 0x45, 0x4A) : new Color(0xE2, 0xE8, 0xF0); }

    static Color lineOn() { return dark ? new Color(0x3B, 0x82, 0xF6) : new Color(0x93, 0xC5, 0xFD); }

    /** A translucent fill of a status color, behind status chips. */
    static Color tint(Color c) { return new Color(c.getRed(), c.getGreen(), c.getBlue(), dark ? 56 : 30); }

    /** A 1-px line on the given sides in the current line color (read when painted, so it follows the theme). */
    static javax.swing.border.Border lines(int top, int left, int bottom, int right) {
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
    static JLabel header(String text, String icon) {
        JLabel l = new JLabel(text, icon != null ? Icons.icon(icon, 14) : null, JLabel.LEFT);
        l.setIconTextGap(6);
        l.setFont(l.getFont().deriveFont(Font.BOLD, 13f));
        l.setBorder(BorderFactory.createEmptyBorder(S1, S1, S1, 0));
        return l;
    }

    /** Secondary text: hints, notes, empty states. */
    static JLabel note(String text) {
        JLabel l = new JLabel(text);
        mute(l);
        return l;
    }

    /** Muted color that follows the theme (re-read on each paint through the UI's foreground). */
    static void mute(JComponent c) {
        c.putClientProperty("FlatLaf.styleClass", "small");
        c.putClientProperty("FlatLaf.style", "foreground: $Label.disabledForeground");
    }

    /** The main action of a panel: filled accent button. */
    static void primary(JButton b) {
        b.putClientProperty("FlatLaf.style", "background: #E87A1E; foreground: #FFFFFF; borderColor: #E87A1E;"
            + " hoverBackground: #D46B12; pressedBackground: #BF5F0F; font: bold");
    }

    /** Toolbar style for a button that sits in a row of tools. */
    static <T extends JComponent> T tool(T c) {
        c.putClientProperty("JButton.buttonType", "toolBarButton");
        c.setFocusable(false);
        return c;
    }

    /** Placeholder and leading icon of a search field. */
    static void search(javax.swing.JTextField f, String placeholder) {
        f.putClientProperty("JTextField.placeholderText", placeholder);
        f.putClientProperty("JTextField.leadingIcon", Icons.icon(Icons.SEARCH, 14));
        f.putClientProperty("JTextField.showClearButton", true);
    }
}
