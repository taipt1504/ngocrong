package org.microemu.device.j2se;

import emu.cK968;
import emu.class_bQ;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.Enumeration;
import java.util.Map;
import java.util.WeakHashMap;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.SoftButton;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/J2SEDeviceButtonsHelper.class */
public class J2SEDeviceButtonsHelper {
    public static /* synthetic */ Class b;
    public static /* synthetic */ Map a;
    private static short[] fD = new short[90];

    /* JADX WARN: Type inference failed for: r1v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [byte, int] */
    public static class_bQ a() throws Throwable {
        Class clsA;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Device llllIlIIIlIlll = DeviceFactory.getDevice();
        if (b == null) {
            clsA = a(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688150, ((cK968.K[4] + 520) ^ 94) - 903644832));
            b = clsA;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsA = b;
        }
        Class cls = clsA;
        synchronized (clsA) {
            class_bQ class_bq = (class_bQ) a.get(llllIlIIIlIlll);
            class_bQ llllIlIIIllIII = class_bq;
            if (class_bq == null) {
                class_bQ llllIlIIIllIII2 = new class_bQ(cK968.K[14] - 586648940);
                int i3 = cK968.K[5] - 1168746791;
                Enumeration llllIlIIIllIIl = llllIlIIIlIlll.getButtons().elements();
                while (llllIlIIIllIIl.hasMoreElements()) {
                    J2SEButton llllIlIIIllllI = (J2SEButton) llllIlIIIllIIl.nextElement();
                    int[] llllIlIIIlllIl = llllIlIIIllllI.getKeyboardKeyCodes();
                    int llllIlIIlIIIII = cK968.K[4] - 903688166;
                    while (llllIlIIlIIIII < llllIlIIIlllIl.length) {
                        llllIlIIIllIII2.a.put(new Integer(llllIlIIIlllIl[llllIlIIlIIIII]), llllIlIIIllllI);
                        llllIlIIlIIIII++;
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    char[] keyboardCharCodes = llllIlIIIllllI.getKeyboardCharCodes();
                    int llllIlIIIlllll = cK968.K[7] ^ 249687421;
                    while (llllIlIIIlllll < keyboardCharCodes.length) {
                        llllIlIIIllIII2.b.put(new Integer(keyboardCharCodes[llllIlIIIlllll]), llllIlIIIllllI);
                        llllIlIIIlllll++;
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    llllIlIIIllIII2.c.put(llllIlIIIllllI.getFunctionalName(), llllIlIIIllllI);
                    if (llllIlIIIllllI.isModeChange()) {
                        i3 = ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
                    }
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                if (i3 == 0) {
                    J2SEButton llllIlIIIllIll = (J2SEButton) llllIlIIIllIII2.c.get(ButtonName.KEY_POUND);
                    if (llllIlIIIllIll != null) {
                        llllIlIIIllIll.a = ((cK968.K[6] + 244) ^ 242) - 368121913;
                        int i7 = cK968.K[1];
                        if (((i7 * (i7 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        Logger.warn(mS(((cK968.K[6] + 388) ^ 247) - 368122239, (-1518186649) + cK968.K[9], cK968.K[3] ^ 954797263));
                    }
                }
                if (llllIlIIIllIII2.c.get(ButtonName.DELETE) == null) {
                    llllIlIIIlIlll.getButtons().add(new J2SEButton(ButtonName.DELETE));
                }
                if (llllIlIIIllIII2.c.get(ButtonName.BACK_SPACE) == null) {
                    llllIlIIIlIlll.getButtons().add(new J2SEButton(ButtonName.BACK_SPACE));
                }
                llllIlIIIllIII = llllIlIIIllIII2;
            }
            class_bQ class_bq2 = llllIlIIIllIII;
            return class_bq2;
        }
    }

    public static SoftButton getSoftButton(MouseEvent llllIlIlIIIlll) {
        Rectangle paintable;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        for (SoftButton softButton : DeviceFactory.getDevice().getSoftButtons()) {
            if (softButton.isVisible() && (paintable = softButton.getPaintable()) != null && paintable.contains(llllIlIlIIIlll.getX(), llllIlIlIIIlll.getY())) {
                return softButton;
            }
        }
        return null;
    }

    static {
        mS_i0(fD);
        a = new WeakHashMap();
    }

    public static Class a(String llllIlIIIIlIIl) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(llllIlIIIIlIIl);
        } catch (ClassNotFoundException llllIlIIIIlIlI) {
            throw new NoClassDefFoundError().initCause(llllIlIIIIlIlI);
        }
    }

    public static J2SEButton getButton(ButtonName llllIlIIlIllII) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (J2SEButton) a().c.get(llllIlIIlIllII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static J2SEButton getSkinButton(MouseEvent llllIlIIllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Enumeration llllIlIIlllIll = DeviceFactory.getDevice().getButtons().elements();
        while (llllIlIIlllIll.hasMoreElements()) {
            J2SEButton j2SEButton = (J2SEButton) llllIlIIlllIll.nextElement();
            if (j2SEButton.getShape() != null && j2SEButton.getShape().contains(llllIlIIllllII.getX(), llllIlIIllllII.getY())) {
                return j2SEButton;
            }
        }
        return null;
    }

    public static J2SEButton getButton(KeyEvent llllIlIIllIIll) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        class_bQ class_bqA = a();
        J2SEButton llllIlIIllIIIl = (J2SEButton) class_bqA.b.get(new Integer(llllIlIIllIIll.getKeyChar()));
        if (llllIlIIllIIIl == null) {
            return (J2SEButton) class_bqA.a.get(new Integer(llllIlIIllIIll.getKeyCode()));
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return llllIlIIllIIIl;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 11835;
        sArr[1] = -19379;
        sArr[2] = 3562;
        sArr[3] = 4175;
        sArr[4] = 15444;
        sArr[5] = 10328;
        sArr[6] = -4559;
        sArr[7] = 12946;
        sArr[8] = -20928;
        sArr[9] = 2289;
        sArr[10] = 23461;
        sArr[11] = 19050;
        sArr[12] = -22532;
        sArr[13] = -15849;
        sArr[14] = 22876;
        sArr[15] = 6008;
        sArr[16] = -25077;
        sArr[17] = -17282;
        sArr[18] = -25091;
        sArr[19] = -28608;
        sArr[20] = -31669;
        sArr[21] = 28773;
        sArr[22] = -4578;
        sArr[23] = 2657;
        sArr[24] = 9805;
        sArr[25] = -3839;
        sArr[26] = 9140;
        sArr[27] = -1414;
        sArr[28] = -32752;
        sArr[29] = 16903;
        sArr[30] = -9877;
        sArr[31] = -26777;
        sArr[32] = 7700;
        sArr[33] = 15470;
        sArr[34] = 7693;
        sArr[35] = 28721;
        sArr[36] = -965;
        sArr[37] = -16265;
        sArr[38] = 22030;
        sArr[39] = -9615;
        sArr[40] = -22945;
        sArr[41] = -18414;
        sArr[42] = 29571;
        sArr[43] = -13623;
        sArr[44] = -18591;
        sArr[45] = 24952;
        sArr[46] = 23099;
        sArr[47] = 14423;
        sArr[48] = -31114;
        sArr[49] = 7193;
        sArr[50] = -27210;
        sArr[51] = 6285;
        sArr[52] = 31896;
        sArr[53] = 22676;
        sArr[54] = -6669;
        sArr[55] = -27954;
        sArr[56] = -20932;
        sArr[57] = -22363;
        sArr[58] = 9231;
        sArr[59] = -23962;
        sArr[60] = -24638;
        sArr[61] = -3631;
        sArr[62] = 2457;
        sArr[63] = 12211;
        sArr[64] = 1600;
        sArr[65] = -25526;
        sArr[66] = -16952;
        sArr[67] = -28546;
        sArr[68] = -4977;
        sArr[69] = -32605;
        sArr[70] = 24034;
        sArr[71] = 31389;
        sArr[72] = 9737;
        sArr[73] = -18250;
        sArr[74] = -11298;
        sArr[75] = 29237;
        sArr[76] = 26551;
        sArr[77] = -3645;
        sArr[78] = -26202;
        sArr[79] = 32676;
        sArr[80] = -10671;
        sArr[81] = 5177;
        sArr[82] = 9687;
        sArr[83] = 16494;
        sArr[84] = -13185;
        sArr[85] = -12109;
        sArr[86] = 17874;
        sArr[87] = -21843;
        sArr[88] = -10725;
        sArr[89] = -22330;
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
