package dev.taipt.manager.ui.theme;

import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Vietnamese coverage of the UI font (docs/design/control-manager.md 3.5): San Francisco and Segoe UI have every mark,
 * some Linux system fonts do not. When the look and feel's font cannot show stacked marks, the first installed family
 * of FALLBACKS that can is used instead, same size and style.
 */
public final class Fonts {
    /** Stacked marks and the capital Đ: what a font without full Vietnamese coverage gets wrong first. */
    public static final String SAMPLE = "Đặng ặ ỗ ữ ỹ Ỷ ậ ẫ Đăng nhập tất cả";
    static final String[] FALLBACKS = {"Segoe UI", "Noto Sans", "DejaVu Sans", "Liberation Sans", "Arial", "Helvetica Neue",
        Font.SANS_SERIF, Font.DIALOG};

    private Fonts() {
    }

    public static boolean coversVietnamese(Font f) {
        return f != null && f.canDisplayUpTo(SAMPLE) == -1;
    }

    /** @return null when f already shows Vietnamese (keep it), else a font that does, or null when none is installed */
    public static Font vietnamese(Font f) {
        if (f == null || coversVietnamese(f)) return null;
        Set<String> installed = new HashSet<>(Arrays.asList(
            GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames()));
        for (String family : FALLBACKS) {
            boolean logical = family.equals(Font.SANS_SERIF) || family.equals(Font.DIALOG);
            if (!logical && !installed.contains(family)) continue;
            Font candidate = new Font(family, f.getStyle(), f.getSize());
            if (coversVietnamese(candidate)) return f instanceof javax.swing.plaf.UIResource
                ? new javax.swing.plaf.FontUIResource(candidate) : candidate;
        }
        return null;
    }
}
