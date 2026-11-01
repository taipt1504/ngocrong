package dev.taipt.manager.ui.shell;

import java.awt.BorderLayout;
import java.awt.CardLayout;

import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JPanel;

/**
 * The window's frame (docs/design/control-manager.md 3.1): top bar and bands, the left rail, the section in view, the
 * detail drawer on the right (Tổng quan and Tài khoản only), the status bar. Follows NavState. Swing thread only.
 */
public final class AppShell extends JPanel {
    public final NavState nav;
    public final TopBar top = new TopBar();
    public final Banners banners = new Banners();
    public final StatusBar status = new StatusBar();
    public final NavRail rail;
    private final CardLayout cards = new CardLayout();
    private final JPanel pages = new JPanel(cards);
    private final JPanel drawerHolder = new JPanel(new BorderLayout());

    public AppShell(NavState nav) {
        super(new BorderLayout());
        this.nav = nav;
        this.rail = new NavRail(nav);
        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        top.setAlignmentX(LEFT_ALIGNMENT);
        banners.setAlignmentX(LEFT_ALIGNMENT);
        north.add(top);
        north.add(banners);
        JPanel content = new JPanel(new BorderLayout());
        content.add(pages, BorderLayout.CENTER);
        content.add(drawerHolder, BorderLayout.EAST);
        drawerHolder.setVisible(false);
        add(north, BorderLayout.NORTH);
        add(rail, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
        add(status, BorderLayout.SOUTH);
        nav.addListener(this::sync);
    }

    public void addPage(String page, JComponent c) {
        pages.add(c, page);
        sync();
    }

    public void setDrawer(JComponent drawer) {
        drawerHolder.removeAll();
        drawerHolder.add(drawer, BorderLayout.CENTER);
        sync();
    }

    private void sync() {
        cards.show(pages, nav.page());
        boolean d = nav.drawerVisible() && drawerHolder.getComponentCount() > 0;
        if (drawerHolder.isVisible() != d) {
            drawerHolder.setVisible(d);
            revalidate();
        }
    }
}
