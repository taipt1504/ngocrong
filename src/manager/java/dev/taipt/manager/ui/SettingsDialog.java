package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import java.io.File;
import java.nio.file.Path;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.filechooser.FileNameExtensionFilter;

import dev.taipt.manager.Settings;

/** Manager settings. showDialog() returns the new Settings, or null when cancelled. */
final class SettingsDialog extends JDialog {
    private final JTextField gameJar = new JTextField(28);
    private final JSpinner gap;
    private final JCheckBox stopOnError = new JCheckBox("Dừng \"đăng nhập tất cả\" khi một tài khoản lỗi");
    private final JSpinner ipWarn;
    private final JSpinner dial;
    private final JSpinner keyWait;
    private final JSpinner maxDialing;
    private final JSpinner maxSlots;
    private Settings result;

    SettingsDialog(Window owner, Settings s, String defaultJar, Path storeDir, int gameSlots) {
        super(owner, "Cài đặt", ModalityType.APPLICATION_MODAL);
        gameJar.setText(s.gameJar);
        gameJar.setToolTipText("Để trống: dùng file game mở cùng emulator (" + defaultJar + ")");
        gap = new JSpinner(new SpinnerNumberModel(s.loginGapSec, 3, 600, 1));
        stopOnError.setSelected(s.stopOnError);
        ipWarn = new JSpinner(new SpinnerNumberModel(s.ipWarnLimit, 1, 10, 1));
        dial = new JSpinner(new SpinnerNumberModel(s.dialMs, 1000, 10000, 250));
        keyWait = new JSpinner(new SpinnerNumberModel(s.keyWaitMs, 1000, 10000, 250));
        maxDialing = new JSpinner(new SpinnerNumberModel(s.maxDialing, 1, 10, 1));
        maxSlots = new JSpinner(new SpinnerNumberModel(s.maxSlots, 1, Settings.MAX_SLOTS_LIMIT, 1));
        JButton jvm = new JButton("Heap và JVM…");
        jvm.addActionListener(e -> JvmGuide.show(this, gameSlots, (Integer) maxSlots.getValue()));
        JPanel slotsRow = new JPanel(new BorderLayout(6, 0));
        slotsRow.add(maxSlots, BorderLayout.CENTER);
        slotsRow.add(jvm, BorderLayout.EAST);

        JButton browse = new JButton("Chọn…");
        browse.addActionListener(e -> {
            JFileChooser fc = new JFileChooser(gameJar.getText().isEmpty() ? new File(defaultJar) : new File(gameJar.getText()));
            fc.setFileFilter(new FileNameExtensionFilter("MIDlet jar", "jar"));
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                gameJar.setText(fc.getSelectedFile().getAbsolutePath());
            }
        });
        JPanel jar = new JPanel(new BorderLayout(6, 0));
        jar.add(gameJar, BorderLayout.CENTER);
        jar.add(browse, BorderLayout.EAST);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));
        int y = 0;
        y = row(form, y, "File game nạp vào slot", jar);
        y = row(form, y, "Số slot (tài khoản) chạy cùng lúc", slotsRow);
        JLabel iconCount = new JLabel(iconCount());
        JButton iconImport = new JButton("Nhập thư mục icon…");
        iconImport.setToolTipText("Thư mục các file <id>.png (bộ icon x1); chỉ thêm icon kho chưa có");
        iconImport.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
            iconImport.setEnabled(false);
            importIcons(this, fc.getSelectedFile().toPath(), n -> {
                iconImport.setEnabled(true);
                iconCount.setText(iconCount());
                if (n >= 0) javax.swing.JOptionPane.showMessageDialog(this, "Thêm " + n + " icon vào kho.");
            });
        });
        JPanel icons = new JPanel(new BorderLayout(6, 0));
        icons.add(iconCount, BorderLayout.CENTER);
        icons.add(iconImport, BorderLayout.EAST);
        y = row(form, y, "Kho icon (dùng chung mọi slot)", icons);
        y = row(form, y, "Giãn cách giữa hai tài khoản (giây)", gap);
        y = row(form, y, "", stopOnError);
        y = row(form, y, "Cảnh báo khi số tài khoản dùng IP máy vượt", ipWarn);
        y = row(form, y, "Server đông: gọi lại sau khi rớt (ms)", dial);
        y = row(form, y, "Server đông: bỏ kết nối chưa có key sau (ms)", keyWait);
        y = row(form, y, "Server đông: số slot gọi cùng lúc", maxDialing);
        JLabel info = new JLabel("<html>Tài khoản lưu dạng văn bản rõ trong " + storeDir
            + " (thư mục 0700, file 0600), giống cách game lưu trong RMS.<br>"
            + "Server chính thức có giới hạn tài khoản theo IP nhưng không công bố con số.<br>"
            + "Gọi lại server đông chỉ áp cho tài khoản bật \"Tự đăng nhập lại\". Gọi càng dày, nhiều slot cùng gọi"
            + " trên một IP thì càng dễ bị server chặn IP.</html>");
        info.setForeground(Theme.muted());
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = y;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(10, 0, 0, 0);
        form.add(info, c);

        JButton cancel = new JButton("Huỷ");
        JButton save = new JButton("Lưu");
        cancel.addActionListener(e -> dispose());
        save.addActionListener(e -> {
            result = new Settings(gameJar.getText().trim(), (Integer) gap.getValue(), stopOnError.isSelected(),
                (Integer) ipWarn.getValue(), (Integer) dial.getValue(), (Integer) keyWait.getValue(),
                (Integer) maxDialing.getValue(), (Integer) maxSlots.getValue());
            dispose();
        });
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(cancel);
        buttons.add(save);
        getRootPane().setDefaultButton(save);
        getContentPane().add(form, BorderLayout.CENTER);
        getContentPane().add(buttons, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(owner);
    }

    private static String iconCount() {
        java.nio.file.Path d = dev.taipt.manager.store.ItemIcons.dir();
        if (d == null) return "chưa có";
        try (java.util.stream.Stream<java.nio.file.Path> s = java.nio.file.Files.list(d)) {
            return s.count() + " icon";
        } catch (java.io.IOException e) {
            return "chưa có";
        }
    }

    Settings showDialog() {
        setVisible(true);
        return result;
    }

    private static int row(JPanel form, int y, String text, JComponent field) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = y;
        c.insets = new Insets(4, 0, 4, 10);
        c.anchor = GridBagConstraints.WEST;
        form.add(new JLabel(text), c);
        c.gridx = 1;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(4, 0, 4, 0);
        form.add(field, c);
        return y + 1;
    }

    /**
     * "Nhập thư mục icon…" off the Swing thread (docs/design/control-manager.md 2.9): a SwingWorker copies the files,
     * a progress window with Huỷ follows it, and done gets the number added (-1 on error, already reported) on the
     * Swing thread.
     */
    static javax.swing.SwingWorker<Integer, int[]> importIcons(java.awt.Component owner, java.nio.file.Path from,
                                                               java.util.function.IntConsumer done) {
        javax.swing.ProgressMonitor pm = new javax.swing.ProgressMonitor(owner, "Nhập icon từ " + from.getFileName(), "",
            0, 100);
        pm.setMillisToDecideToPopup(300);
        javax.swing.SwingWorker<Integer, int[]> w = new javax.swing.SwingWorker<Integer, int[]>() {
            @Override
            protected Integer doInBackground() throws Exception {
                return dev.taipt.manager.store.ItemIcons.importFolder(from, (seen, total) -> publish(new int[] {seen, total}),
                    () -> isCancelled() || pm.isCanceled());
            }

            @Override
            protected void process(java.util.List<int[]> chunks) {
                int[] last = chunks.get(chunks.size() - 1);
                pm.setMaximum(Math.max(1, last[1]));
                pm.setProgress(last[0]);
                pm.setNote(last[0] + "/" + last[1] + " file");
            }

            @Override
            protected void done() {
                pm.close();
                int n = -1;
                try {
                    n = get();
                } catch (Exception ex) {
                    javax.swing.JOptionPane.showMessageDialog(owner, "Không đọc được thư mục: " + ex.getMessage());
                }
                done.accept(n);
            }
        };
        w.execute();
        return w;
    }
}
