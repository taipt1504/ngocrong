package org.microemu.app.util;

import emu.XMLElement;
import emu.cK968;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.StringTokenizer;
import java.util.Vector;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/MidletURLReference.class */
public class MidletURLReference implements XMLItem {
    public /* synthetic */ String a;
    public /* synthetic */ String b;
    private static short[] fD = new short[26];

    public String getName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    public boolean equals(Object llIIIlllIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIIlllIlIIIll instanceof MidletURLReference) {
            return ((MidletURLReference) llIIIlllIlIIIll).b.equals(this.b);
        }
        ?? r0 = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return r0;
    }

    public MidletURLReference() {
    }

    @Override // org.microemu.app.util.XMLItem
    public void save(XMLElement llIIIlllIIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        llIIIlllIIIIIll.b.removeAllElements();
        llIIIlllIIIIIll.a(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903645412), this.a);
        llIIIlllIIIIIll.a(mS(cK968.K[14] - 586648936, cK968.K[5] - 1168746788, cK968.K[4] - 903645081), this.b);
    }

    static {
        mS_i0(fD);
    }

    public String toString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            URL url = new URL(this.b);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            String llIIIlllIIlIIll = url.getProtocol();
            if (llIIIlllIIlIIll.equals(mS(((cK968.K[11] + 249) ^ 885) - 790947328, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903645153)) || llIIIlllIIlIIll.startsWith(mS(cK968.K[14] - 586648929, cK968.K[5] - 1168746787, cK968.K[4] - 903644803))) {
                stringBuffer.append(llIIIlllIIlIIll).append(mS(cK968.K[7] ^ 249687410, ((cK968.K[12] ^ 401) + 864) ^ 1055414156, ((cK968.K[6] + 244) ^ 242) - 368078166));
                if (url.getHost() != null) {
                    stringBuffer.append(url.getHost());
                }
                Vector llIIIlllIIllIII = new Vector();
                StringTokenizer stringTokenizer = new StringTokenizer(url.getPath(), mS(((cK968.K[6] + 388) ^ 247) - 368122269, (-1518186690) + cK968.K[9], cK968.K[3] ^ 954795116));
                while (stringTokenizer.hasMoreTokens()) {
                    llIIIlllIIllIII.add(stringTokenizer.nextToken());
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                if (llIIIlllIIllIII.size() > cK968.K[13] - 570463772) {
                    stringBuffer.append(mS(((cK968.K[2] + 714) ^ 165) - 1318589253, cK968.K[12] ^ 1055413695, cK968.K[9] - 1518143126));
                    stringBuffer.append(llIIIlllIIllIII.get(((cK968.K[9] ^ 808) + 936) ^ 1518188435));
                    stringBuffer.append(mS(((cK968.K[0] + 194) ^ 441) - 1240755538, (-570463771) + cK968.K[13], cK968.K[6] ^ 368163935)).append(mS(((cK968.K[15] ^ 262) + 4) ^ 503729701, ((cK968.K[7] ^ 553) + 602) ^ 249688495, ((cK968.K[15] ^ 799) + 720) ^ 503768279));
                    stringBuffer.append(llIIIlllIIllIII.get(llIIIlllIIllIII.size() - (((cK968.K[10] ^ 391) + 502) ^ 221372095)));
                    stringBuffer.append(mS(((cK968.K[5] ^ 574) + 734) ^ 1168748005, cK968.K[7] ^ 249687420, ((cK968.K[7] + 201) ^ 595) - 249643496));
                    stringBuffer.append(llIIIlllIIllIII.get(llIIIlllIIllIII.size() - (cK968.K[13] - 570463774)));
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    stringBuffer.append(url.getPath());
                }
            } else {
                stringBuffer.append(this.b);
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (this.a != null) {
                stringBuffer.append(mS(((cK968.K[2] + 110) ^ 745) - 1318589288, ((cK968.K[7] ^ 748) + 697) ^ 249688649, cK968.K[3] ^ 954795341));
                stringBuffer.append(this.a);
            }
            return stringBuffer.toString();
        } catch (MalformedURLException llIIIlllIIllIIl) {
            Logger.error((Throwable) llIIIlllIIllIIl);
            return this.b;
        }
    }

    @Override // org.microemu.app.util.XMLItem
    public void read(XMLElement llIIIlllIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = llIIIlllIIIlIIl.c(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903645412), "");
            this.b = llIIIlllIIIlIIl.c(mS(cK968.K[14] - 586648936, cK968.K[5] - 1168746788, cK968.K[4] - 903645081), "");
        }
    }

    public String getUrl() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public MidletURLReference(String llIIIlllIlIlIll, String llIIIlllIlIlIlI) {
        this.a = llIIIlllIlIlIll;
        this.b = llIIIlllIlIlIlI;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -14811;
        sArr[1] = 3179;
        sArr[2] = 32220;
        sArr[3] = 26719;
        sArr[4] = -3010;
        sArr[5] = -14314;
        sArr[6] = -25069;
        sArr[7] = -24026;
        sArr[8] = -20868;
        sArr[9] = 4335;
        sArr[10] = 19423;
        sArr[11] = -28053;
        sArr[12] = 18415;
        sArr[13] = 21016;
        sArr[14] = -7859;
        sArr[15] = 24367;
        sArr[16] = -18874;
        sArr[17] = 13404;
        sArr[18] = 21977;
        sArr[19] = 10287;
        sArr[20] = 5168;
        sArr[21] = 48;
        sArr[22] = -27129;
        sArr[23] = -30158;
        sArr[24] = -22904;
        sArr[25] = 18679;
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
