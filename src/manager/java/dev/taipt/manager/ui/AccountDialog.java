package dev.taipt.manager.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;

import dev.taipt.manager.account.Account;
import dev.taipt.manager.slot.SlotController;

/** Add / edit one account. showDialog() returns the new Account, or null when cancelled. */
final class AccountDialog extends JDialog {
    /** Used until a slot has received the real list from the server. */
    static final String[] FALLBACK_SERVERS = {
        "Vũ trụ 1", "Vũ trụ 2", "Vũ trụ 3", "Vũ trụ 4", "Vũ trụ 5", "Vũ trụ 6", "Vũ trụ 7", "Vũ trụ 8", "Vũ trụ 9",
        "Vũ trụ 10", "Vũ trụ 11", "Vũ trụ 12", "Vũ trụ 13", "Vũ trụ 14", "Vũ trụ 15", "Super 1", "Super 2", "Super 3",
        "VIP 2", "Universe 1", "Naga", "Võ đài liên vũ trụ"};

    private static final class Choice {
        final String value;
        final String text;

        Choice(String value, String text) {
            this.value = value;
            this.text = text;
        }

        @Override
        public String toString() {
            return text;
        }
    }

    private final JTextField label = new JTextField(24);
    private final JTextField username = new JTextField(16);
    private final JPasswordField password = new JPasswordField(16);
    private final JCheckBox showPassword = new JCheckBox("Hiện");
    private final JCheckBox autoLogin = new JCheckBox("Tự đăng nhập lại (server đông, mất kết nối, bảo trì)");
    private final JComboBox<String> server = new JComboBox<>();
    private final JComboBox<Choice> slot = new JComboBox<>();
    private final JComboBox<Choice> proxy = new JComboBox<>();
    private final JTextField note = new JTextField(24);
    private final JLabel error = new JLabel(" ");
    private final Account editing;
    private final List<Account> others;
    private Account result;

    /**
     * @param editing the account to edit, or null to add one
     * @param all     every account, to reject a duplicate username on the same server
     */
    AccountDialog(Window owner, Account editing, List<Account> all, List<String> servers) {
        super(owner, editing == null ? "Thêm tài khoản" : "Sửa tài khoản", ModalityType.APPLICATION_MODAL);
        this.editing = editing;
        this.others = new ArrayList<>(all);
        if (editing != null) {
            others.removeIf(a -> a.id.equals(editing.id));
        }

        for (String s : servers.isEmpty() ? java.util.Arrays.asList(FALLBACK_SERVERS) : servers) {
            server.addItem(s);
        }
        server.setEditable(true);
        slot.addItem(new Choice("0", "Tự động (slot trống đầu tiên)"));
        for (int i = 1; i <= SlotController.MAX_SLOTS; i++) {
            slot.addItem(new Choice(String.valueOf(i), "Slot " + i));
        }
        proxy.addItem(new Choice("", "Không dùng (IP máy)"));
        for (Object o : ProxyManager.getInstance().getProxies()) {
            ProxyInfo p = (ProxyInfo) o;
            proxy.addItem(new Choice(p.id, p.name + " · " + p.getType() + " " + p.host + ":" + p.getPort()
                + (p.isEnabled() ? "" : " (đang tắt)")));
        }
        char echo = password.getEchoChar();
        showPassword.addActionListener(e -> password.setEchoChar(showPassword.isSelected() ? (char) 0 : echo));
        error.setForeground(new Color(200, 40, 40));

        if (editing != null) {
            label.setText(editing.label);
            username.setText(editing.username);
            password.setText(editing.password);
            server.setSelectedItem(editing.server);
            slot.setSelectedIndex(Math.max(0, Math.min(SlotController.MAX_SLOTS, editing.preferredSlot)));
            select(proxy, editing.proxyId, "(không còn) " + editing.proxyId);
            note.setText(editing.note);
            autoLogin.setSelected(editing.autoLogin);
        } else {
            server.setSelectedItem("Vũ trụ 4");
        }

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));
        JPanel pass = new JPanel(new BorderLayout(6, 0));
        pass.add(password, BorderLayout.CENTER);
        pass.add(showPassword, BorderLayout.EAST);
        int y = 0;
        y = row(form, y, "Tên gợi nhớ", label);
        y = row(form, y, "Tài khoản *", username);
        y = row(form, y, "Mật khẩu *", pass);
        y = row(form, y, "Server", server);
        y = row(form, y, "Slot ưu tiên", slot);
        y = row(form, y, "Proxy", proxy);
        y = row(form, y, "Ghi chú", note);
        y = row(form, y, "", autoLogin);
        JLabel hint = new JLabel("<html>Mật khẩu lưu trên máy này, quyền chỉ chủ máy đọc được, ngoài thư mục dự án.</html>");
        hint.setForeground(Color.GRAY);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = y++;
        c.gridwidth = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(8, 0, 0, 0);
        form.add(hint, c);
        c.gridy = y;
        form.add(error, c);

        JButton cancel = new JButton("Huỷ");
        JButton save = new JButton("Lưu");
        cancel.addActionListener(e -> dispose());
        save.addActionListener(e -> save());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(cancel);
        buttons.add(save);
        getRootPane().setDefaultButton(save);

        getContentPane().add(form, BorderLayout.CENTER);
        getContentPane().add(buttons, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(owner);
    }

    Account showDialog() {
        setVisible(true);
        return result;
    }

    private void save() {
        String user = username.getText().trim();
        String pass = new String(password.getPassword());
        Object sv = server.getEditor().getItem();
        String serverName = sv != null ? sv.toString().trim() : "";
        if (user.isEmpty() || pass.isEmpty()) {
            error.setText("Cần nhập tài khoản và mật khẩu.");
            return;
        }
        if (serverName.isEmpty()) {
            error.setText("Cần chọn server.");
            return;
        }
        for (Account a : others) {
            if (a.username.equals(user) && a.server.equals(serverName)) {
                error.setText("Tài khoản này trên " + serverName + " đã có (" + a.label + ").");
                return;
            }
        }
        result = new Account(editing != null ? editing.id : null, label.getText(), user, pass, serverName,
            Integer.parseInt(((Choice) slot.getSelectedItem()).value), ((Choice) proxy.getSelectedItem()).value,
            note.getText(), editing != null ? editing.profileId : "", autoLogin.isSelected());
        dispose();
    }

    private static void select(JComboBox<Choice> box, String value, String missingText) {
        for (int i = 0; i < box.getItemCount(); i++) {
            if (box.getItemAt(i).value.equals(value)) {
                box.setSelectedIndex(i);
                return;
            }
        }
        Choice c = new Choice(value, missingText);
        box.addItem(c);
        box.setSelectedItem(c);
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
}
