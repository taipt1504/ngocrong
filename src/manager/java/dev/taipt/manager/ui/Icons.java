package dev.taipt.manager.ui;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;
import java.awt.geom.RoundRectangle2D;

import javax.swing.Icon;

/**
 * Small line icons painted with Java2D: sharp at any scale, no image files, no licences. Drawn on a 16-unit grid and
 * scaled to the requested size.
 */
public final class Icons {
    public static final String ADD = "add";
    public static final String EDIT = "edit";
    public static final String DELETE = "delete";
    public static final String LOGIN = "login";
    public static final String LOGOUT = "logout";
    public static final String PLAY_ALL = "play-all";
    public static final String STOP = "stop";
    public static final String GROUP = "group";
    public static final String APPLY = "apply";
    public static final String MAP = "map";
    public static final String SETTINGS = "settings";
    public static final String SEARCH = "search";
    public static final String CAPSULE = "capsule";
    public static final String USER = "user";
    public static final String SLOT = "slot";
    public static final String LOG = "log";
    public static final String SWORD = "sword";
    public static final String ITEM = "item";
    public static final String BEAN = "bean";
    public static final String PET = "pet";
    public static final String SHIELD = "shield";
    public static final String EYE = "eye";
    public static final String DRAGON_BALL = "ball";
    public static final String BOLT = "bolt";
    public static final String CROWN = "crown";
    public static final String PICK = "pick";
    public static final String CHAT = "chat";
    public static final String MONITOR = "monitor";
    public static final String REFRESH = "refresh";
    public static final String EXPORT = "export";
    public static final String IMPORT = "import";
    public static final String SUN = "sun";
    public static final String MOON = "moon";
    public static final String GRID = "grid";
    public static final String LIST = "list";
    public static final String CLOSE = "close";
    public static final String WARN = "warn";
    public static final String CHECK = "check";
    public static final String KEYBOARD = "keyboard";
    public static final String HOME = "home";
    public static final String CHART = "chart";

    static final Color ACCENT = new Color(0xE8, 0x7A, 0x1E);

    private Icons() {
    }

    /** Icon kind of a mod catalog category (ModCatalog.CATEGORIES), or of "Tất cả". */
    public static String ofCategory(String category) {
        switch (category) {
            case "Auto luyện tập": return SWORD;
            case "Auto skill": return BOLT;
            case "Auto map": return MAP;
            case "Auto boss": return CROWN;
            case "Auto nhặt": return PICK;
            case "Auto đậu thần": return BEAN;
            case "Auto item": return ITEM;
            case "Auto up đệ": return PET;
            case "Auto login": return REFRESH;
            case "Auto chat": return CHAT;
            case "Cấu hình đồ hoạ": return MONITOR;
            case "Cấu hình hiển thị": return EYE;
            case "Lịch sử nhặt": return LOG;
            default: return DRAGON_BALL;
        }
    }

    public static Icon icon(String kind, int size) {
        return new Painted(kind, size, null);
    }

    public static Icon icon(String kind, int size, Color color) {
        return new Painted(kind, size, color);
    }

    /** The kind's own color from the theme tokens (read when painted, so it follows the theme), null for the ink. */
    private static Color colorOf(String kind) {
        switch (kind) {
            case DELETE:
            case STOP:
            case LOGOUT:
            case WARN:
                return Theme.err();
            case LOGIN:
            case PLAY_ALL:
            case APPLY:
            case CHECK:
                return Theme.ok();
            case MAP:
            case CAPSULE:
            case DRAGON_BALL:
                return Theme.accent();
            case GROUP:
            case SETTINGS:
                return Theme.busy();
            default:
                return null;
        }
    }

    private static final class Painted implements Icon {
        private final String kind;
        private final int size;
        private final Color color;

        Painted(String kind, int size, Color color) {
            this.kind = kind;
            this.size = size;
            this.color = color;
        }

        @Override
        public int getIconWidth() {
            return size;
        }

        @Override
        public int getIconHeight() {
            return size;
        }

        @Override
        public void paintIcon(Component c, Graphics g0, int x, int y) {
            Graphics2D g = (Graphics2D) g0.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
            g.translate(x, y);
            g.scale(size / 16.0, size / 16.0);
            Color own = color != null ? color : colorOf(kind);
            Color col = c != null && !c.isEnabled() ? Theme.muted() : own != null ? own : Theme.ink();
            g.setColor(col);
            g.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            draw(g, col);
            g.dispose();
        }

        private void draw(Graphics2D g, Color col) {
            switch (kind) {
                case ADD:
                    user(g, 6, 5);
                    g.draw(new Line2D.Double(12, 9, 12, 15));
                    g.draw(new Line2D.Double(9, 12, 15, 12));
                    break;
                case USER:
                    user(g, 8, 5);
                    break;
                case EDIT: {
                    GeneralPath p = new GeneralPath();
                    p.moveTo(3, 13);
                    p.lineTo(3.5, 10.5);
                    p.lineTo(11, 3);
                    p.lineTo(13, 5);
                    p.lineTo(5.5, 12.5);
                    p.closePath();
                    g.draw(p);
                    g.draw(new Line2D.Double(9.5, 4.5, 11.5, 6.5));
                    break;
                }
                case DELETE:
                    g.draw(new Line2D.Double(3, 4.5, 13, 4.5));
                    g.draw(new Line2D.Double(6.5, 4.5, 6.5, 2.5));
                    g.draw(new Line2D.Double(6.5, 2.5, 9.5, 2.5));
                    g.draw(new Line2D.Double(9.5, 2.5, 9.5, 4.5));
                    g.draw(new RoundRectangle2D.Double(4.5, 4.5, 7, 9, 1.5, 1.5));
                    g.draw(new Line2D.Double(7, 7, 7, 11));
                    g.draw(new Line2D.Double(9, 7, 9, 11));
                    break;
                case LOGIN:
                    play(g, 4, 3, 12);
                    break;
                case PLAY_ALL:
                    play(g, 2, 3, 9);
                    play(g, 7, 3, 9);
                    break;
                case LOGOUT: {
                    g.draw(new RoundRectangle2D.Double(2.5, 2.5, 7, 11, 1.5, 1.5));
                    g.draw(new Line2D.Double(7, 8, 14, 8));
                    GeneralPath p = new GeneralPath();
                    p.moveTo(11.5, 5.5);
                    p.lineTo(14, 8);
                    p.lineTo(11.5, 10.5);
                    g.draw(p);
                    break;
                }
                case STOP:
                    g.fill(new RoundRectangle2D.Double(4, 4, 8, 8, 2, 2));
                    break;
                case EXPORT:
                case IMPORT: {
                    GeneralPath tray = new GeneralPath();
                    tray.moveTo(2.5, 10);
                    tray.lineTo(2.5, 13.5);
                    tray.lineTo(13.5, 13.5);
                    tray.lineTo(13.5, 10);
                    g.draw(tray);
                    g.draw(new Line2D.Double(8, 2.5, 8, 10));
                    boolean up = kind.equals(EXPORT);
                    GeneralPath head = new GeneralPath();
                    head.moveTo(5, up ? 5.5 : 7);
                    head.lineTo(8, up ? 2.5 : 10);
                    head.lineTo(11, up ? 5.5 : 7);
                    g.draw(head);
                    break;
                }
                case GROUP:
                    g.draw(new RoundRectangle2D.Double(2.5, 2.5, 5, 5, 1.5, 1.5));
                    g.draw(new RoundRectangle2D.Double(8.5, 2.5, 5, 5, 1.5, 1.5));
                    g.draw(new RoundRectangle2D.Double(2.5, 8.5, 5, 5, 1.5, 1.5));
                    g.fill(new RoundRectangle2D.Double(8.5, 8.5, 5, 5, 1.5, 1.5));
                    break;
                case APPLY: {
                    GeneralPath p = new GeneralPath();
                    p.moveTo(3, 8.5);
                    p.lineTo(6.5, 12);
                    p.lineTo(13, 4.5);
                    g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g.draw(p);
                    break;
                }
                case MAP: {
                    GeneralPath p = new GeneralPath();
                    p.moveTo(8, 14.5);
                    p.curveTo(4, 10, 3.5, 8, 3.5, 6.5);
                    p.curveTo(3.5, 3.8, 5.6, 2, 8, 2);
                    p.curveTo(10.4, 2, 12.5, 3.8, 12.5, 6.5);
                    p.curveTo(12.5, 8, 12, 10, 8, 14.5);
                    p.closePath();
                    g.draw(p);
                    g.fill(new Ellipse2D.Double(6.4, 4.9, 3.2, 3.2));
                    break;
                }
                case CAPSULE: {
                    g.draw(new RoundRectangle2D.Double(2.5, 5.5, 11, 6, 6, 6));
                    g.fill(new RoundRectangle2D.Double(2.5, 5.5, 5.5, 6, 6, 6));
                    g.fill(new java.awt.geom.Rectangle2D.Double(5, 5.5, 3, 6));
                    g.draw(new Line2D.Double(8, 2, 8, 4));
                    g.draw(new Line2D.Double(11.5, 2.8, 10.7, 4.3));
                    g.draw(new Line2D.Double(4.5, 2.8, 5.3, 4.3));
                    break;
                }
                case SETTINGS: {
                    for (int i = 0; i < 8; i++) {
                        double a = Math.PI * i / 4;
                        g.draw(new Line2D.Double(8 + Math.cos(a) * 4.3, 8 + Math.sin(a) * 4.3, 8 + Math.cos(a) * 6.5,
                            8 + Math.sin(a) * 6.5));
                    }
                    g.draw(new Ellipse2D.Double(3.8, 3.8, 8.4, 8.4));
                    g.draw(new Ellipse2D.Double(6.3, 6.3, 3.4, 3.4));
                    break;
                }
                case SEARCH:
                    g.draw(new Ellipse2D.Double(2.5, 2.5, 8, 8));
                    g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g.draw(new Line2D.Double(9.5, 9.5, 13.5, 13.5));
                    break;
                case SLOT:
                    g.draw(new RoundRectangle2D.Double(4, 1.5, 8, 13, 2, 2));
                    g.draw(new RoundRectangle2D.Double(5.5, 3.5, 5, 6, 1, 1));
                    g.fill(new Ellipse2D.Double(7, 11, 2, 2));
                    break;
                case LOG:
                    g.draw(new RoundRectangle2D.Double(3, 2, 10, 12, 2, 2));
                    g.draw(new Line2D.Double(5.5, 5.5, 10.5, 5.5));
                    g.draw(new Line2D.Double(5.5, 8, 10.5, 8));
                    g.draw(new Line2D.Double(5.5, 10.5, 8.5, 10.5));
                    break;
                case SWORD: {
                    g.draw(new Line2D.Double(3, 13, 12, 4));
                    g.draw(new Line2D.Double(12, 4, 13.5, 2.5));
                    g.draw(new Line2D.Double(4, 9, 7, 12));
                    g.draw(new Line2D.Double(2.5, 13.5, 4, 12));
                    break;
                }
                case ITEM:
                    g.draw(new RoundRectangle2D.Double(2.5, 5, 11, 8.5, 2, 2));
                    g.draw(new Line2D.Double(2.5, 8, 13.5, 8));
                    g.draw(new RoundRectangle2D.Double(6, 2.5, 4, 2.5, 1, 1));
                    break;
                case BEAN:
                    g.draw(new Ellipse2D.Double(3, 4, 10, 8));
                    g.draw(new Line2D.Double(8, 4.5, 8, 11.5));
                    break;
                case PET:
                    g.draw(new Ellipse2D.Double(4.5, 6, 7, 7.5));
                    g.fill(new Ellipse2D.Double(3, 2.5, 3, 3));
                    g.fill(new Ellipse2D.Double(10, 2.5, 3, 3));
                    break;
                case SHIELD: {
                    GeneralPath p = new GeneralPath();
                    p.moveTo(8, 2);
                    p.lineTo(13, 4);
                    p.curveTo(13, 9, 11, 12.5, 8, 14);
                    p.curveTo(5, 12.5, 3, 9, 3, 4);
                    p.closePath();
                    g.draw(p);
                    break;
                }
                case EYE: {
                    GeneralPath p = new GeneralPath();
                    p.moveTo(1.5, 8);
                    p.quadTo(8, 1.5, 14.5, 8);
                    p.quadTo(8, 14.5, 1.5, 8);
                    g.draw(p);
                    g.fill(new Ellipse2D.Double(6, 6, 4, 4));
                    break;
                }
                case DRAGON_BALL: {
                    g.fill(new Ellipse2D.Double(1.5, 1.5, 13, 13));
                    g.setColor(new Color(0xD7, 0x26, 0x26));
                    star(g, 8, 8.4, 3.6, 1.5);
                    g.setColor(new Color(255, 255, 255, 150));
                    g.fill(new Ellipse2D.Double(4, 3.5, 3, 2));
                    break;
                }
                case BOLT: {
                    GeneralPath p = new GeneralPath();
                    p.moveTo(9.5, 1.5);
                    p.lineTo(3.5, 9);
                    p.lineTo(7.5, 9);
                    p.lineTo(6.5, 14.5);
                    p.lineTo(12.5, 7);
                    p.lineTo(8.5, 7);
                    p.closePath();
                    g.draw(p);
                    break;
                }
                case CROWN: {
                    GeneralPath p = new GeneralPath();
                    p.moveTo(2.5, 12.5);
                    p.lineTo(2, 4.5);
                    p.lineTo(5.5, 8);
                    p.lineTo(8, 3);
                    p.lineTo(10.5, 8);
                    p.lineTo(14, 4.5);
                    p.lineTo(13.5, 12.5);
                    p.closePath();
                    g.draw(p);
                    g.draw(new Line2D.Double(3, 14.5, 13, 14.5));
                    break;
                }
                case PICK: {
                    g.draw(new RoundRectangle2D.Double(2.5, 8.5, 11, 5.5, 2, 2));
                    g.draw(new Line2D.Double(8, 1.5, 8, 9));
                    GeneralPath head = new GeneralPath();
                    head.moveTo(5, 6);
                    head.lineTo(8, 9);
                    head.lineTo(11, 6);
                    g.draw(head);
                    break;
                }
                case CHAT: {
                    GeneralPath p = new GeneralPath();
                    p.moveTo(4.5, 2.5);
                    p.lineTo(11.5, 2.5);
                    p.quadTo(14, 2.5, 14, 5);
                    p.lineTo(14, 8.5);
                    p.quadTo(14, 11, 11.5, 11);
                    p.lineTo(7, 11);
                    p.lineTo(4, 14);
                    p.lineTo(4, 11);
                    p.quadTo(2, 10.8, 2, 8.5);
                    p.lineTo(2, 5);
                    p.quadTo(2, 2.5, 4.5, 2.5);
                    p.closePath();
                    g.draw(p);
                    break;
                }
                case MONITOR:
                    g.draw(new RoundRectangle2D.Double(1.5, 2.5, 13, 9, 2, 2));
                    g.draw(new Line2D.Double(8, 11.5, 8, 14));
                    g.draw(new Line2D.Double(5, 14, 11, 14));
                    break;
                case REFRESH: {
                    g.draw(new java.awt.geom.Arc2D.Double(2.5, 2.5, 11, 11, 60, 280, java.awt.geom.Arc2D.OPEN));
                    GeneralPath head = new GeneralPath();
                    head.moveTo(13.5, 2);
                    head.lineTo(11, 3.3);
                    head.lineTo(13, 5.8);
                    g.draw(head);
                    break;
                }
                case SUN:
                    g.draw(new Ellipse2D.Double(5, 5, 6, 6));
                    for (int i = 0; i < 8; i++) {
                        double a = Math.PI * i / 4;
                        g.draw(new Line2D.Double(8 + Math.cos(a) * 5, 8 + Math.sin(a) * 5, 8 + Math.cos(a) * 6.8,
                            8 + Math.sin(a) * 6.8));
                    }
                    break;
                case MOON: {
                    java.awt.geom.Area a = new java.awt.geom.Area(new Ellipse2D.Double(2.5, 2.5, 11, 11));
                    a.subtract(new java.awt.geom.Area(new Ellipse2D.Double(6, 0.5, 10, 10)));
                    g.draw(a);
                    break;
                }
                case GRID:
                    g.draw(new RoundRectangle2D.Double(2.5, 2.5, 4.5, 4.5, 1, 1));
                    g.draw(new RoundRectangle2D.Double(9, 2.5, 4.5, 4.5, 1, 1));
                    g.draw(new RoundRectangle2D.Double(2.5, 9, 4.5, 4.5, 1, 1));
                    g.draw(new RoundRectangle2D.Double(9, 9, 4.5, 4.5, 1, 1));
                    break;
                case LIST:
                    for (int i = 0; i < 3; i++) {
                        g.fill(new Ellipse2D.Double(2, 3.2 + i * 4.3, 1.8, 1.8));
                        g.draw(new Line2D.Double(5.5, 4.1 + i * 4.3, 14, 4.1 + i * 4.3));
                    }
                    break;
                case CLOSE:
                    g.draw(new Line2D.Double(4, 4, 12, 12));
                    g.draw(new Line2D.Double(12, 4, 4, 12));
                    break;
                case WARN: {
                    GeneralPath p = new GeneralPath();
                    p.moveTo(8, 2);
                    p.lineTo(14.5, 13.5);
                    p.lineTo(1.5, 13.5);
                    p.closePath();
                    g.draw(p);
                    g.draw(new Line2D.Double(8, 6.5, 8, 9.5));
                    g.fill(new Ellipse2D.Double(7.2, 11, 1.6, 1.6));
                    break;
                }
                case CHECK: {
                    GeneralPath p = new GeneralPath();
                    p.moveTo(3, 8.5);
                    p.lineTo(6.5, 12);
                    p.lineTo(13, 4.5);
                    g.draw(p);
                    break;
                }
                case KEYBOARD:
                    g.draw(new RoundRectangle2D.Double(1.5, 4, 13, 8.5, 2, 2));
                    for (int i = 0; i < 4; i++) g.fill(new Ellipse2D.Double(3.6 + i * 2.6, 6.2, 1.2, 1.2));
                    g.draw(new Line2D.Double(5, 10, 11, 10));
                    break;
                case HOME: {
                    GeneralPath p = new GeneralPath();
                    p.moveTo(2, 8);
                    p.lineTo(8, 2.5);
                    p.lineTo(14, 8);
                    g.draw(p);
                    g.draw(new java.awt.geom.Rectangle2D.Double(4, 7, 8, 7));
                    g.draw(new java.awt.geom.Rectangle2D.Double(7, 10, 2, 4));
                    break;
                }
                case CHART: {
                    g.draw(new java.awt.geom.Line2D.Double(2, 14, 14, 14));
                    g.draw(new java.awt.geom.Rectangle2D.Double(3.5, 8, 2, 6));
                    g.draw(new java.awt.geom.Rectangle2D.Double(7, 4, 2, 10));
                    g.draw(new java.awt.geom.Rectangle2D.Double(10.5, 6.5, 2, 7.5));
                    break;
                }
                default:
                    g.draw(new Ellipse2D.Double(3, 3, 10, 10));
            }
        }

        private static void user(Graphics2D g, double cx, double top) {
            g.draw(new Ellipse2D.Double(cx - 2.5, top - 2.5, 5, 5));
            GeneralPath p = new GeneralPath();
            p.moveTo(cx - 5, top + 9.5);
            p.curveTo(cx - 5, top + 5, cx + 5, top + 5, cx + 5, top + 9.5);
            g.draw(p);
        }

        private static void play(Graphics2D g, double x, double y, double h) {
            GeneralPath p = new GeneralPath();
            p.moveTo(x, y);
            p.lineTo(x + h * 0.8, y + h / 2);
            p.lineTo(x, y + h);
            p.closePath();
            g.fill(p);
        }

        private static void star(Graphics2D g, double cx, double cy, double r, double inner) {
            GeneralPath p = new GeneralPath();
            for (int i = 0; i < 10; i++) {
                double a = -Math.PI / 2 + Math.PI * i / 5;
                double rr = i % 2 == 0 ? r : inner;
                if (i == 0) p.moveTo(cx + Math.cos(a) * rr, cy + Math.sin(a) * rr);
                else p.lineTo(cx + Math.cos(a) * rr, cy + Math.sin(a) * rr);
            }
            p.closePath();
            g.fill(p);
        }
    }
}
