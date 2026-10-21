package emu;

import java.util.Calendar;
import java.util.Date;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/classz.class */
public class classz extends Canvas {
    public /* synthetic */ int d;
    public /* synthetic */ int b;
    public /* synthetic */ Calendar a = Calendar.getInstance();
    public /* synthetic */ int c;
    private static short[] fD = new short[4];

    @Override // javax.microedition.lcdui.Canvas, javax.microedition.lcdui.Displayable
    public void paint(Graphics lIIIIIIIIlllIIl) {
        int lIIIIIIIIlllIII;
        int lIIIIIIIIlIlllI;
        int lIIIIIIIIlllIII2;
        int lIIIIIIIIlIlllI2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIIIIIIIlllIII3 = getWidth();
        int height = getHeight();
        lIIIIIIIIlllIIl.setColor(((cK968.K[11] + 249) ^ 885) - 774170120);
        lIIIIIIIIlllIIl.fillRect(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688624, lIIIIIIIIlllIII3, height);
        Font font = Font.getFont(cK968.K[14] - 586648908, cK968.K[5] - 1168746790, cK968.K[4] - 903688166);
        String lIIIIIIIIllIlIl = Integer.toString(this.c);
        if (this.c < (cK968.K[7] ^ 249687415)) {
            lIIIIIIIIllIlIl = mS(((cK968.K[12] ^ 401) + 864) ^ 1055414159, ((cK968.K[6] + 244) ^ 242) - 368121913, ((cK968.K[6] + 388) ^ 247) - 368079132) + lIIIIIIIIllIlIl;
        }
        String lIIIIIIIIllIlII = Integer.toString(this.b);
        if (this.b < (-1518186681) + cK968.K[9]) {
            lIIIIIIIIllIlII = mS(cK968.K[3] ^ 954838593, cK968.K[13] - 570463774, ((cK968.K[2] + 714) ^ 165) - 1318546116) + lIIIIIIIIllIlII;
        }
        String strMS = mS(cK968.K[12] ^ 1055413695, cK968.K[9] - 1518186688, ((cK968.K[9] ^ 808) + 936) ^ 1518149453);
        int height2 = (height - font.getHeight()) >>> (((cK968.K[0] + 194) ^ 441) - 1240755556);
        int lIIIIIIIIlIIlIl = font.stringWidth(lIIIIIIIIllIlIl);
        int lIIIIIIIIllIIIl = font.stringWidth(lIIIIIIIIllIlII);
        int iStringWidth = font.stringWidth(strMS);
        int lIIIIIIIIlIllll = lIIIIIIIIlIIlIl + lIIIIIIIIllIIIl + iStringWidth;
        int lIIIIIIIIlllIII4 = (lIIIIIIIIlllIII3 - lIIIIIIIIlIllll) >>> ((-570463774) + cK968.K[13]);
        int lIIIIIIIIlllIII5 = lIIIIIIIIlllIII4 + lIIIIIIIIlIIlIl;
        int i2 = iStringWidth + lIIIIIIIIlllIII5;
        lIIIIIIIIlllIIl.setColor(cK968.K[6] ^ 368121812);
        lIIIIIIIIlllIIl.setFont(font);
        lIIIIIIIIlllIIl.drawString(strMS, lIIIIIIIIlllIII5, height2, ((cK968.K[15] ^ 262) + 4) ^ 503729699);
        if (this.d == 0) {
            lIIIIIIIIlllIII = ((cK968.K[7] ^ 553) + 602) ^ 249688494;
            lIIIIIIIIlIlllI = ((cK968.K[15] ^ 799) + 720) ^ 519680261;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIIIIIIIIlllIII = ((cK968.K[10] ^ 391) + 502) ^ 231612738;
            lIIIIIIIIlIlllI = ((cK968.K[5] ^ 574) + 734) ^ 1168748023;
        }
        lIIIIIIIIlllIIl.setColor(lIIIIIIIIlllIII);
        lIIIIIIIIlllIIl.fillRect(lIIIIIIIIlllIII4, height2, lIIIIIIIIlIIlIl, font.getHeight());
        lIIIIIIIIlllIIl.setColor(lIIIIIIIIlIlllI);
        lIIIIIIIIlllIIl.drawString(lIIIIIIIIllIlIl, lIIIIIIIIlllIII4, height2, cK968.K[7] ^ 249687401);
        if (this.d == ((cK968.K[7] + 201) ^ 595) - 249687060) {
            lIIIIIIIIlllIII2 = cK968.K[13] - 570463775;
            lIIIIIIIIlIlllI2 = ((cK968.K[2] + 110) ^ 745) - 1301812096;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIIIIIIIIlllIII2 = ((cK968.K[7] ^ 748) + 697) ^ 236850613;
            lIIIIIIIIlIlllI2 = cK968.K[3] ^ 954838593;
        }
        lIIIIIIIIlllIIl.setColor(lIIIIIIIIlllIII2);
        lIIIIIIIIlllIIl.fillRect(i2, height2, lIIIIIIIIllIIIl, font.getHeight());
        lIIIIIIIIlllIIl.setColor(lIIIIIIIIlIlllI2);
        lIIIIIIIIlllIIl.drawString(lIIIIIIIIllIlII, i2, height2, ((cK968.K[2] + 230) ^ 977) - 1318588875);
    }

    @Override // javax.microedition.lcdui.Canvas, javax.microedition.lcdui.Displayable
    public synchronized void keyPressed(int lIIIIIIIIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int gameAction = getGameAction(lIIIIIIIIIlllIl);
        if (gameAction == ((cK968.K[11] + 249) ^ 885) - 790947333 && this.d > 0) {
            this.d -= cK968.K[4] ^ 903688167;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (gameAction == ((cK968.K[4] + 520) ^ 94) - 903688619 && this.d <= 0) {
            this.d += cK968.K[14] - 586648939;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            if (gameAction == cK968.K[5] - 1168746790) {
                switch (this.d) {
                    case 0:
                        this.c += cK968.K[4] - 903688165;
                        if (this.c > (cK968.K[7] ^ 249687402)) {
                            this.c = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
                            int i4 = cK968.K[1];
                            if (((i4 * (i4 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        break;
                    case 1:
                        this.b += ((cK968.K[6] + 244) ^ 242) - 368121913;
                        if (this.b > ((cK968.K[6] + 388) ^ 247) - 368122228) {
                            this.b = (-1518186691) + cK968.K[9];
                        }
                        break;
                }
                repaint();
                return;
            }
            if (gameAction == (cK968.K[3] ^ 954838599)) {
                switch (this.d) {
                    case 0:
                        this.c -= cK968.K[13] - 570463774;
                        if (this.c < 0) {
                            this.c = ((cK968.K[2] + 714) ^ 165) - 1318589248;
                            int i5 = cK968.K[1];
                            if (((i5 * (i5 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        break;
                    case 1:
                        this.b -= cK968.K[12] ^ 1055413695;
                        if (this.b < 0) {
                            this.b = cK968.K[9] - 1518186632;
                        }
                        break;
                }
            } else {
                return;
            }
        }
        repaint();
    }

    public final void a(Date lIIIIIIIlIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.a.setTime(lIIIIIIIlIIlIll);
        this.c = this.a.get(((cK968.K[11] + 249) ^ 885) - 790947324);
        this.b = this.a.get(cK968.K[4] ^ 903688170);
        repaint();
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -12763;
        sArr[1] = -21411;
        sArr[2] = 32220;
        sArr[3] = -6059;
    }

    private static String mS(int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = (cK968.K[(i + i4) & 15] ^ (i3 + (i4 * 31))) & 65535;
            int i6 = (fD[i + i4] - ((i4 & 7) * 13)) & 65535;
            cArr[i4] = (char) ((((i6 << 5) | (i6 >>> 11)) & 65535) ^ i5);
        }
        return new String(cArr);
    }
}
