package emu;

import java.util.Calendar;
import java.util.Date;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_i.class */
public class class_i extends Canvas {
    public /* synthetic */ Calendar a = Calendar.getInstance();
    public /* synthetic */ int e;
    public /* synthetic */ int b;
    public /* synthetic */ int c;
    public /* synthetic */ int d;
    private static short[] fD = new short[2];

    @Override // javax.microedition.lcdui.Canvas, javax.microedition.lcdui.Displayable
    public synchronized void keyPressed(int lIIIlIllllIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIIlIllllIIIII2 = getGameAction(lIIIlIllllIIIII);
        if (lIIIlIllllIIIII2 == ((cK968.K[11] + 249) ^ 885) - 790947333 && this.e > 0) {
            this.e -= cK968.K[4] ^ 903688167;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lIIIlIllllIIIII2 == ((cK968.K[4] + 520) ^ 94) - 903688619 && this.e < cK968.K[14] - 586648938) {
            this.e += cK968.K[5] - 1168746790;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            if (lIIIlIllllIIIII2 == cK968.K[4] - 903688165) {
                Calendar lIIIlIllllIIIll = Calendar.getInstance();
                switch (this.e) {
                    case 0:
                        lIIIlIllllIIIll.set(cK968.K[7] ^ 249687420, this.d);
                        lIIIlIllllIIIll.set(((cK968.K[12] ^ 401) + 864) ^ 1055414157, this.b);
                        lIIIlIllllIIIll.set(((cK968.K[6] + 244) ^ 242) - 368121909, this.c);
                        lIIIlIllllIIIll.set(((cK968.K[6] + 388) ^ 247) - 368122276, (-1518186690) + cK968.K[9]);
                        lIIIlIllllIIIll.setTime(lIIIlIllllIIIll.getTime());
                        lIIIlIllllIIIll.add(cK968.K[3] ^ 954838596, cK968.K[13] - 570463774);
                        if (lIIIlIllllIIIll.get(((cK968.K[2] + 714) ^ 165) - 1318589269) == this.b) {
                            this.c += cK968.K[12] ^ 1055413695;
                            int i4 = cK968.K[1];
                            if (((i4 * (i4 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            this.c = cK968.K[9] - 1518186690;
                            int i5 = cK968.K[1];
                            if (((i5 * (i5 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    case 1:
                        if (this.b == (((cK968.K[9] ^ 808) + 936) ^ 1518188440)) {
                            this.b = ((cK968.K[0] + 194) ^ 441) - 1240755557;
                            int i6 = cK968.K[1];
                            if (((i6 * (i6 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            this.b += (-570463774) + cK968.K[13];
                        }
                        lIIIlIllllIIIll.set(cK968.K[6] ^ 368121813, this.d);
                        lIIIlIllllIIIll.set(((cK968.K[15] ^ 262) + 4) ^ 503729717, this.b);
                        lIIIlIllllIIIll.set(((cK968.K[7] ^ 553) + 602) ^ 249688491, ((cK968.K[15] ^ 799) + 720) ^ 503729894);
                        lIIIlIllllIIIll.set(((cK968.K[10] ^ 391) + 502) ^ 221372086, ((cK968.K[5] ^ 574) + 734) ^ 1168748022);
                        lIIIlIllllIIIll.setTime(lIIIlIllllIIIll.getTime());
                        lIIIlIllllIIIll.add(cK968.K[7] ^ 249687416, ((cK968.K[7] + 201) ^ 595) - 249687057);
                        int lIIIlIllllIIIII3 = (cK968.K[13] - 570463747) + ((((cK968.K[2] + 110) ^ 745) - 1318589307) - lIIIlIllllIIIll.get(((cK968.K[7] ^ 748) + 697) ^ 249688655));
                        if (this.c > lIIIlIllllIIIII3) {
                            this.c = lIIIlIllllIIIII3;
                            int i7 = cK968.K[1];
                            if (((i7 * (i7 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        break;
                    case 2:
                        if (this.d < (cK968.K[3] ^ 954842569)) {
                            this.d += ((cK968.K[2] + 230) ^ 977) - 1318588894;
                            if (this.c == ((cK968.K[7] + 871) ^ 141) - 249688140 && this.b == (((cK968.K[10] ^ 984) + 912) ^ 221372969)) {
                                this.c = (-1168746763) + cK968.K[5];
                            }
                        }
                        break;
                }
                repaint();
                return;
            }
            if (lIIIlIllllIIIII2 != cK968.K[9] - 1518186685) {
                return;
            }
            Calendar lIIIlIllllIIIlI = Calendar.getInstance();
            switch (this.e) {
                case 0:
                    if (this.c > (((cK968.K[5] ^ 598) + 452) ^ 1168747828)) {
                        this.c -= cK968.K[12] ^ 1055413695;
                        int i8 = cK968.K[1];
                        if (((i8 * (i8 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        lIIIlIllllIIIlI.set(cK968.K[9] ^ 1518186690, this.d);
                        lIIIlIllllIIIlI.set(((cK968.K[5] ^ 247) + 229) ^ 1168747191, this.b);
                        lIIIlIllllIIIlI.set(((cK968.K[14] + 653) ^ 333) - 586649263, ((cK968.K[12] + 434) ^ 403) - 1055413959);
                        lIIIlIllllIIIlI.set(cK968.K[7] - 249687410, cK968.K[4] - 903688165);
                        lIIIlIllllIIIlI.setTime(lIIIlIllllIIIlI.getTime());
                        lIIIlIllllIIIlI.add(((cK968.K[8] + 526) ^ 443) - 406611766, ((cK968.K[2] + 374) ^ 28) - 1318589054);
                        int lIIIlIllllIIIII4 = (((cK968.K[0] + 905) ^ 804) - 1240755307) + ((((cK968.K[7] + 448) ^ 742) - 249687511) - lIIIlIllllIIIlI.get(cK968.K[6] ^ 368121809));
                        this.c = lIIIlIllllIIIII4;
                        int i9 = cK968.K[1];
                        if (((i9 * (i9 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                case 1:
                    if (this.b == 0) {
                        this.b = cK968.K[15] ^ 503729982;
                        int i10 = cK968.K[1];
                        if (((i10 * (i10 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        this.b -= ((cK968.K[6] ^ 601) + 152) ^ 368121380;
                    }
                    lIIIlIllllIIIlI.set((-1055413693) + cK968.K[12], this.d);
                    lIIIlIllllIIIlI.set((-586648938) + cK968.K[14], this.b);
                    lIIIlIllllIIIlI.set(cK968.K[9] ^ 1518186694, cK968.K[15] ^ 503729961);
                    lIIIlIllllIIIlI.set(((cK968.K[1] ^ 30) + 292) ^ 740172914, ((cK968.K[4] ^ 742) + 309) ^ 903687732);
                    lIIIlIllllIIIlI.setTime(lIIIlIllllIIIlI.getTime());
                    lIIIlIllllIIIlI.add((-1168746786) + cK968.K[5], (-368121811) + cK968.K[6]);
                    int lIIIlIllllIIIII5 = (cK968.K[5] - 1168746763) + ((((cK968.K[5] ^ 211) + 1000) ^ 1168747992) - lIIIlIllllIIIlI.get(cK968.K[1] ^ 740172622));
                    if (this.c > lIIIlIllllIIIII5) {
                        this.c = lIIIlIllllIIIII5;
                        int i11 = cK968.K[1];
                        if (((i11 * (i11 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    break;
                case 2:
                    if (this.d > (cK968.K[11] ^ 790947729)) {
                        this.d -= (-1318588711) + cK968.K[2];
                        if (this.c == ((cK968.K[12] + 867) ^ 979) - 1055414997 && this.b == (((cK968.K[1] ^ 190) + 944) ^ 740173732)) {
                            this.c = ((cK968.K[8] ^ 210) + 669) ^ 406611745;
                        }
                    }
                    break;
            }
        }
        repaint();
    }

    public final void a(Date lIIIllIIIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.a.setTime(lIIIllIIIIlllIl);
        this.d = this.a.get(((cK968.K[11] + 249) ^ 885) - 790947334);
        this.b = this.a.get(cK968.K[4] ^ 903688164);
        this.c = this.a.get(((cK968.K[4] + 520) ^ 94) - 903688619);
        repaint();
    }

    static {
        mS_i0(fD);
    }

    @Override // javax.microedition.lcdui.Canvas, javax.microedition.lcdui.Displayable
    public void paint(Graphics lIIIllIIIIIIlll) {
        int lIIIlIllllllIII;
        int lIIIlIllllllIll;
        int lIIIlIllllllIII2;
        int lIIIlIllllllIll2;
        int lIIIlIllllllIII3;
        int lIIIlIllllllIll3;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIIllIIIIIIllI = getWidth();
        int lIIIllIIIIIIlIl = getHeight();
        lIIIllIIIIIIlll.setColor(((cK968.K[11] + 249) ^ 885) - 774170120);
        lIIIllIIIIIIlll.fillRect(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688624, lIIIllIIIIIIllI, lIIIllIIIIIIlIl);
        Font font = Font.getFont(cK968.K[14] - 586648908, cK968.K[5] - 1168746790, cK968.K[4] - 903688166);
        String lIIIllIIIIIIIll = Integer.toString(this.c);
        if (this.c < (cK968.K[7] ^ 249687415)) {
            lIIIllIIIIIIIll = mS(((cK968.K[12] ^ 401) + 864) ^ 1055414159, ((cK968.K[6] + 244) ^ 242) - 368121913, ((cK968.K[6] + 388) ^ 247) - 368079132) + lIIIllIIIIIIIll;
        }
        String lIIIllIIIIIIIlI = Integer.toString(this.b + (-1518186690) + cK968.K[9]);
        if (this.b + (cK968.K[3] ^ 954838592) < cK968.K[13] - 570463765) {
            lIIIllIIIIIIIlI = mS(((cK968.K[2] + 714) ^ 165) - 1318589271, cK968.K[12] ^ 1055413695, cK968.K[9] - 1518143536) + lIIIllIIIIIIIlI;
        }
        String lIIIllIIIIIIIIl = Integer.toString(this.d);
        String lIIIllIIIIIIIII = mS(((cK968.K[9] ^ 808) + 936) ^ 1518188434, ((cK968.K[0] + 194) ^ 441) - 1240755556, (-570420583) + cK968.K[13]);
        int lIIIllIIIIIIlIl2 = (lIIIllIIIIIIlIl - font.getHeight()) >>> (cK968.K[6] ^ 368121813);
        int lIIIlIlllllllll = font.stringWidth(lIIIllIIIIIIIll);
        int lIIIlIllllllllI = font.stringWidth(lIIIllIIIIIIIlI);
        int lIIIlIlllllllIl = font.stringWidth(lIIIllIIIIIIIIl);
        int iStringWidth = font.stringWidth(lIIIllIIIIIIIII);
        int lIIIllIIIIIIllI2 = (lIIIllIIIIIIllI - (((lIIIlIlllllllll + lIIIlIllllllllI) + lIIIlIlllllllIl) + (iStringWidth << (((cK968.K[15] ^ 262) + 4) ^ 503729718)))) >>> (((cK968.K[7] ^ 553) + 602) ^ 249688495);
        int i2 = lIIIllIIIIIIllI2 + lIIIlIlllllllll;
        int lIIIlIllllllIlI = i2 + iStringWidth;
        int lIIIlIllllllIIl = lIIIlIllllllIlI + lIIIlIllllllllI;
        int i3 = iStringWidth + lIIIlIllllllIIl;
        lIIIllIIIIIIlll.setColor(((cK968.K[15] ^ 799) + 720) ^ 503729914);
        lIIIllIIIIIIlll.setFont(font);
        lIIIllIIIIIIlll.drawString(lIIIllIIIIIIIII, i2, lIIIllIIIIIIlIl2, ((cK968.K[10] ^ 391) + 502) ^ 221372073);
        lIIIllIIIIIIlll.drawString(lIIIllIIIIIIIII, lIIIlIllllllIIl, lIIIllIIIIIIlIl2, ((cK968.K[5] ^ 574) + 734) ^ 1168748003);
        if (this.e == 0) {
            lIIIlIllllllIII = cK968.K[7] ^ 249687421;
            lIIIlIllllllIll = ((cK968.K[7] + 201) ^ 595) - 232909846;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIIIlIllllllIII = cK968.K[13] - 553686560;
            lIIIlIllllllIll = ((cK968.K[2] + 110) ^ 745) - 1318589311;
        }
        lIIIllIIIIIIlll.setColor(lIIIlIllllllIII);
        lIIIllIIIIIIlll.fillRect(lIIIllIIIIIIllI2, lIIIllIIIIIIlIl2, lIIIlIlllllllll, font.getHeight());
        lIIIllIIIIIIlll.setColor(lIIIlIllllllIll);
        lIIIllIIIIIIlll.drawString(lIIIllIIIIIIIll, lIIIllIIIIIIllI2, lIIIllIIIIIIlIl2, ((cK968.K[7] ^ 748) + 697) ^ 249688670);
        if (this.e == (cK968.K[3] ^ 954838592)) {
            lIIIlIllllllIII2 = ((cK968.K[2] + 230) ^ 977) - 1318588895;
            lIIIlIllllllIll2 = ((cK968.K[7] + 871) ^ 141) - 232910954;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIIIlIllllllIII2 = ((cK968.K[10] ^ 984) + 912) ^ 231611863;
            lIIIlIllllllIll2 = (-1168746791) + cK968.K[5];
        }
        lIIIllIIIIIIlll.setColor(lIIIlIllllllIII2);
        lIIIllIIIIIIlll.fillRect(lIIIlIllllllIlI, lIIIllIIIIIIlIl2, lIIIlIllllllllI, font.getHeight());
        lIIIllIIIIIIlll.setColor(lIIIlIllllllIll2);
        lIIIllIIIIIIlll.drawString(lIIIllIIIIIIIlI, lIIIlIllllllIlI, lIIIllIIIIIIlIl2, cK968.K[9] - 1518186671);
        if (this.e == (((cK968.K[5] ^ 598) + 452) ^ 1168747831)) {
            lIIIlIllllllIII3 = cK968.K[12] ^ 1055413694;
            lIIIlIllllllIll3 = cK968.K[9] ^ 1518489404;
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIIIlIllllllIII3 = ((cK968.K[5] ^ 247) + 229) ^ 1163285834;
            lIIIlIllllllIll3 = ((cK968.K[14] + 653) ^ 333) - 586649268;
        }
        lIIIllIIIIIIlll.setColor(lIIIlIllllllIII3);
        lIIIllIIIIIIlll.fillRect(i3, lIIIllIIIIIIlIl2, lIIIlIlllllllIl, font.getHeight());
        lIIIllIIIIIIlll.setColor(lIIIlIllllllIll3);
        lIIIllIIIIIIlll.drawString(lIIIllIIIIIIIIl, i3, lIIIllIIIIIIlIl2, ((cK968.K[12] + 434) ^ 403) - 1055413967);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -12763;
        sArr[1] = -7074;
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
