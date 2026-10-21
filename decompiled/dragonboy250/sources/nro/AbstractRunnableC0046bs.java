package nro;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;

/* JADX INFO: renamed from: nro.bs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bs.class */
public abstract class AbstractRunnableC0046bs extends Canvas implements Runnable {
    private static int[] cJ;
    public static final int fx;
    public static boolean bI;

    static {
        fw();
        fx = cJ[5];
    }

    private static void fw() {
        cJ = new int[6];
        cJ[0] = " ".length();
        cJ[1] = (-21248) & 2094847;
        cJ[2] = (-492) & 691691;
        cJ[3] = (-((-10757) & 11103)) & (-1665) & 155610;
        cJ[4] = (40 ^ 31) & ((13 ^ 58) ^ (-1));
        cJ[5] = (-803) & 574925730;
    }

    public final void pointerPressed(int i, int i2) {
        e(i / aA.bH, i2 / aA.bH);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        try {
            Thread.sleep(100L);
        } catch (Exception e) {
        }
        bI = (cJ[0] ^ fx) ^ fx;
        while (bI) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            dj();
            repaint();
            serviceRepaints();
            try {
                long jCurrentTimeMillis2 = E.N - (System.currentTimeMillis() - jCurrentTimeMillis);
                if (jCurrentTimeMillis2 > 0) {
                    Thread.sleep(jCurrentTimeMillis2);
                } else {
                    Thread.sleep(2L);
                }
            } catch (Exception e2) {
            }
        }
    }

    public int getHeight() {
        return super/*javax.microedition.lcdui.Displayable*/.getHeight();
    }

    public abstract void h(int i, int i2);

    public final int w() {
        int height = super/*javax.microedition.lcdui.Displayable*/.getHeight();
        return (height / aA.bH) + (height % aA.bH == 0 ? (cJ[4] ^ fx) ^ fx : (cJ[0] ^ fx) ^ fx);
    }

    public final int x() {
        int width = super/*javax.microedition.lcdui.Displayable*/.getWidth();
        return (width / aA.bH) + (width % aA.bH == 0 ? (cJ[4] ^ fx) ^ fx : (cJ[0] ^ fx) ^ fx);
    }

    public abstract void dj();

    public final void pointerDragged(int i, int i2) {
        d(i / aA.bH, i2 / aA.bH);
    }

    public abstract void d(int i, int i2);

    public abstract void e(int i, int i2);

    public int getWidth() {
        return super/*javax.microedition.lcdui.Displayable*/.getWidth();
    }

    public static void a(hero69 hero69Var) {
        Display.getDisplay(hero69Var).setCurrent(C0073cs.f357a);
    }

    public final void pointerReleased(int i, int i2) {
        h(i / aA.bH, i2 / aA.bH);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractRunnableC0046bs() {
        setFullScreenMode((cJ[0] ^ fx) ^ fx);
        int width = super/*javax.microedition.lcdui.Displayable*/.getWidth();
        int height = super/*javax.microedition.lcdui.Displayable*/.getHeight();
        if (width * height >= ((cJ[1] ^ fx) ^ fx)) {
            aA.bH = (cJ[0] ^ fx) ^ fx;
            return;
        }
        if (width * height >= ((cJ[2] ^ fx) ^ fx)) {
            aA.bH = (cJ[0] ^ fx) ^ fx;
        } else if (width * height > ((cJ[3] ^ fx) ^ fx)) {
            aA.bH = (cJ[0] ^ fx) ^ fx;
        } else {
            aA.bH = (cJ[0] ^ fx) ^ fx;
        }
    }
}
