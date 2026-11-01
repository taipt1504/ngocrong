package dev.taipt.manager.ui.fleet;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;

import javax.swing.Icon;

import dev.taipt.manager.ui.Theme;

/** The shape of a status family in its color (3.5: color never alone). 12 px unless told. */
public final class StatusIcon implements Icon {
    private final Kind kind;
    private final int size;

    public StatusIcon(Kind kind) {
        this(kind, 12);
    }

    public StatusIcon(Kind kind, int size) {
        this.kind = kind;
        this.size = size;
    }

    public static Color color(Kind k) {
        switch (k) {
            case OK: return Theme.ok();
            case BUSY: return Theme.busy();
            case WAIT:
            case WARN: return Theme.waitColor();
            case ERROR: return Theme.err();
            default: return Theme.muted();
        }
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
        g.translate(x, y);
        g.scale(size / 12.0, size / 12.0);
        g.setColor(color(kind));
        g.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        switch (kind) {
            case OK:
                g.fill(new Ellipse2D.Double(1.5, 1.5, 9, 9));
                break;
            case BUSY:
                g.draw(new Arc2D.Double(1.5, 1.5, 9, 9, 90, 270, Arc2D.OPEN));
                break;
            case WAIT:
                g.draw(new Ellipse2D.Double(1.5, 1.5, 9, 9));
                g.draw(new Line2D.Double(6, 3.5, 6, 6));
                g.draw(new Line2D.Double(6, 6, 8, 7.2));
                break;
            case WARN: {
                GeneralPath p = new GeneralPath();
                p.moveTo(6, 0.8);
                p.lineTo(11.4, 10.8);
                p.lineTo(0.6, 10.8);
                p.closePath();
                g.fill(p);
                g.setColor(Theme.surface());
                g.draw(new Line2D.Double(6, 4.4, 6, 7));
                g.fill(new Ellipse2D.Double(5.3, 8.2, 1.4, 1.4));
                break;
            }
            case ERROR:
                g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.draw(new Line2D.Double(2.5, 2.5, 9.5, 9.5));
                g.draw(new Line2D.Double(9.5, 2.5, 2.5, 9.5));
                break;
            default:
                g.draw(new Ellipse2D.Double(2, 2, 8, 8));
        }
        g.dispose();
    }
}
