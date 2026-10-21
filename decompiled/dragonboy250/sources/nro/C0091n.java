package nro;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: renamed from: nro.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/n.class */
public class C0091n extends Canvas {
    public long r;
    public String a;
    private static int[] B;
    public static boolean y;
    public static final int L;

    private static void Y() {
        B = new int[6];
        B[0] = " ".length();
        B[1] = (48 ^ 30) & ((137 ^ 167) ^ (-1));
        B[2] = (((94 ^ 57) + (((179 + 15) - (-50)) + 6)) - (((63 + 64) - (-10)) + 29)) + (135 ^ 195);
        B[3] = "  ".length();
        B[4] = "   ".length();
        B[5] = (-20483) & 574945410;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void keyPressed(int i) {
        C0073cs.aZ = System.currentTimeMillis();
        E.N = this.r;
        y = (B[1] ^ L) ^ L;
        Display.getDisplay(hero69.f545a).setCurrent(C0073cs.f357a);
    }

    public final void keyRepeated(int i) {
    }

    public void paint(Graphics graphics) {
        graphics.setColor((B[1] ^ L) ^ L, (B[1] ^ L) ^ L, (B[1] ^ L) ^ L);
        graphics.fillRect((B[1] ^ L) ^ L, (B[1] ^ L) ^ L, C0073cs.cl * aA.bH, C0073cs.dj * aA.bH);
        graphics.setColor((B[2] ^ L) ^ L, (B[2] ^ L) ^ L, (B[2] ^ L) ^ L);
        graphics.drawString(this.a, (C0073cs.cl * aA.bH) / ((B[3] ^ L) ^ L), (C0073cs.dj * aA.bH) / ((B[3] ^ L) ^ L), (B[4] ^ L) ^ L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0091n(String str) {
        this.a = str;
        setFullScreenMode((B[0] ^ L) ^ L);
    }

    static {
        Y();
        L = B[5];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z() {
        y = (B[0] ^ L) ^ L;
        this.r = E.N;
        E.N = 100L;
        Display.getDisplay(hero69.f545a).setCurrent(this);
    }

    public final void keyReleased(int i) {
    }
}
