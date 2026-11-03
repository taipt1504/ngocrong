package dev.taipt.manager.ui.groups;

import java.awt.Component;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import dev.taipt.manager.ui.Icons;
import dev.taipt.manager.ui.Theme;

/**
 * The one confirmation box (docs/design/control-manager.md 3.3): spending features that would start, with the
 * accounts affected, and new values outside the game's mechanics, in one dialog instead of two in a row. Shown only
 * when SpendCheck says something new would spend or leave the mechanics. Swing thread only.
 */
public final class ConfirmSheet {
    private ConfirmSheet() {
    }

    /** @return true to go on (also when nothing needs asking) */
    public static boolean ask(Component owner, String action, SpendCheck.Ask a) {
        if (!a.needed()) return true;
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        if (!a.spends.isEmpty()) {
            p.add(head("Tiêu ngọc / tài nguyên", Theme.err()));
            p.add(text("Bật: " + String.join(", ", a.spends) + "."));
            if (!a.accounts.isEmpty()) {
                p.add(text("Cho " + a.accounts.size() + " tài khoản: " + String.join(", ", a.accounts) + "."));
            }
            p.add(note("Có giới hạn mỗi phiên và được ghi nhật ký. Manager không bao giờ tự bật các tính năng này."));
        }
        if (!a.outside.isEmpty()) {
            if (!a.spends.isEmpty()) p.add(javax.swing.Box.createVerticalStrut(Theme.S3));
            p.add(head("Ngoài cơ chế game", Theme.waitColor()));
            for (String o : a.outside) p.add(text("• " + o));
            p.add(note("Người dùng tự chịu trách nhiệm. Đã xác nhận một giá trị thì lần lưu sau không hỏi lại."));
        }
        p.setPreferredSize(new Dimension(460, p.getPreferredSize().height));
        return JOptionPane.showConfirmDialog(owner, p, action, JOptionPane.OK_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE)
            == JOptionPane.OK_OPTION;
    }

    private static JLabel head(String t, java.awt.Color c) {
        JLabel l = new JLabel(t, Icons.icon(Icons.WARN, 14, c), JLabel.LEFT);
        l.setFont(l.getFont().deriveFont(java.awt.Font.BOLD));
        l.setForeground(c);
        l.setBorder(BorderFactory.createEmptyBorder(0, 0, Theme.S1, 0));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private static JLabel text(String t) {
        // names masked in privacy mode, like the toasts
        String shown = dev.taipt.manager.ui.Privacy.scrub(t);
        JLabel l = new JLabel("<html><div style='width:430px'>" + shown.replace("<", "&lt;") + "</div></html>");
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private static JLabel note(String t) {
        JLabel l = text(t);
        l.setForeground(Theme.muted());
        l.setBorder(BorderFactory.createEmptyBorder(Theme.S1, 0, 0, 0));
        return l;
    }
}
