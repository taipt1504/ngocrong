package dev.taipt.manager.ui.stats;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.util.function.Supplier;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.TableModel;

import dev.taipt.manager.ui.Icons;
import dev.taipt.manager.ui.Theme;

/**
 * A chart in a card (docs/design/stats-dashboard.md 5.2): title, a muted line saying what is plotted and how it is
 * computed, and a "Bảng" switch to the chart's table twin, so no value is reachable by hover alone. Swing thread only.
 */
final class ChartCard extends JPanel {
    private final CardLayout cards = new CardLayout();
    private final JPanel body = new JPanel(cards);
    private final JTable table = new JTable();
    private final Supplier<TableModel> model;
    private final JButton toggle = new JButton("Bảng", Icons.icon(Icons.LIST, 14));
    private boolean showingTable;

    ChartCard(String title, String subtitle, JComponent chart, Supplier<TableModel> model) {
        super(new BorderLayout(0, Theme.S2));
        this.model = model;
        setBackground(Theme.surface());
        setBorder(BorderFactory.createCompoundBorder(Theme.lines(1, 1, 1, 1),
            BorderFactory.createEmptyBorder(Theme.S3, Theme.S3, Theme.S3, Theme.S3)));
        JLabel t = new JLabel(title);
        t.setFont(t.getFont().deriveFont(Font.BOLD, Theme.pt(13f)));
        JLabel s = Theme.note(subtitle);
        JPanel words = new JPanel(new BorderLayout());
        words.setOpaque(false);
        words.add(t, BorderLayout.NORTH);
        words.add(s, BorderLayout.CENTER);
        Theme.tool(toggle);
        toggle.setFocusable(true);
        toggle.setToolTipText("Xem số liệu của biểu đồ dạng bảng");
        toggle.getAccessibleContext().setAccessibleName(title + ": xem dạng bảng");
        toggle.addActionListener(e -> setTable(!showingTable));
        JPanel head = new JPanel(new BorderLayout(Theme.S2, 0));
        head.setOpaque(false);
        head.add(words, BorderLayout.CENTER);
        head.add(toggle, BorderLayout.EAST);
        chart.getAccessibleContext().setAccessibleName(title);
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(false);
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(Theme.lines(1, 1, 1, 1));
        body.setOpaque(false);
        body.add(chart, "chart");
        body.add(sp, "table");
        add(head, BorderLayout.NORTH);
        add(body, BorderLayout.CENTER);
        setPreferredSize(new Dimension(Theme.px(440), Theme.px(290)));
    }

    /** New data in the chart: the table twin follows if it is the one showing. */
    void refresh() {
        if (showingTable) table.setModel(model.get());
        repaint();
    }

    private void setTable(boolean on) {
        showingTable = on;
        if (on) table.setModel(model.get());
        cards.show(body, on ? "table" : "chart");
        toggle.setText(on ? "Biểu đồ" : "Bảng");
        toggle.setIcon(Icons.icon(on ? Icons.CHART : Icons.LIST, 14));
        toggle.getAccessibleContext().setAccessibleName(on ? "Xem dạng biểu đồ" : "Xem dạng bảng");
    }

    @Override
    public void updateUI() {
        super.updateUI();
        setBackground(Theme.surface());
    }
}
