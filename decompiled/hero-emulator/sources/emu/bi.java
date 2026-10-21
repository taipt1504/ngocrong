package emu;

import org.microemu.applet.CookieRecordStoreManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bi.class */
public final class bi {
    public /* synthetic */ String[] a;
    private static short[] fD = new short[58];

    static {
        mS_i0(fD);
    }

    public bi(CookieRecordStoreManager lIllIlllIIIIIl, char[] lIllIlllIIIIII) {
        this.a = new String[(lIllIlllIIIIII.length / (((cK968.K[11] + 249) ^ 885) - 790944263)) + (cK968.K[4] ^ 903688167)];
        System.out.println(mS(((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648917, cK968.K[5] - 1168703474) + this.a.length);
        int lIllIllIllllll = cK968.K[4] - 903688166;
        for (int lIllIlllIIIIll = cK968.K[7] ^ 249687421; lIllIlllIIIIll < this.a.length; lIllIlllIIIIll++) {
            int lIllIlllIIIlII = ((cK968.K[12] ^ 401) + 864) ^ 1055415183;
            if (lIllIllIllllll + (((cK968.K[6] + 244) ^ 242) - 368118842) > lIllIlllIIIIII.length) {
                lIllIlllIIIlII = lIllIlllIIIIII.length - lIllIllIllllll;
            }
            System.out.println(mS(((cK968.K[6] + 388) ^ 247) - 368122264, (-1518186676) + cK968.K[9], cK968.K[3] ^ 954794673) + lIllIlllIIIIll + mS(cK968.K[13] - 570463737, ((cK968.K[2] + 714) ^ 165) - 1318589270, cK968.K[12] ^ 1055455407) + lIllIllIllllll + mS(cK968.K[9] - 1518186653, ((cK968.K[9] ^ 808) + 936) ^ 1518188434, ((cK968.K[0] + 194) ^ 441) - 1240711252) + lIllIlllIIIlII);
            this.a[lIllIlllIIIIll] = new String(lIllIlllIIIIII, lIllIllIllllll, lIllIlllIIIlII);
            lIllIllIllllll += lIllIlllIIIlII;
        }
    }

    public final void a(int lIllIllIllIIII, String lIllIllIllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a == null) {
            this.a = new String[lIllIllIllIIII + (((cK968.K[11] + 249) ^ 885) - 790947334)];
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (this.a.length <= lIllIllIllIIII) {
            String[] strArr = new String[lIllIllIllIIII + (cK968.K[4] ^ 903688167)];
            System.arraycopy(this.a, ((cK968.K[4] + 520) ^ 94) - 903688624, strArr, cK968.K[14] - 586648940, this.a.length);
            this.a = strArr;
        }
        System.out.println(mS(cK968.K[5] - 1168746752, cK968.K[4] - 903688157, cK968.K[7] ^ 249643955) + lIllIllIllIIII + mS(((cK968.K[12] ^ 401) + 864) ^ 1055414185, ((cK968.K[6] + 244) ^ 242) - 368121913, ((cK968.K[6] + 388) ^ 247) - 368077982) + this.a.length);
        this.a[lIllIllIllIIII] = lIllIllIllIIlI;
    }

    public final String[] a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        System.out.println(mS(((cK968.K[11] + 249) ^ 885) - 790947287, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903643778) + this.a);
        return this.a;
    }

    public bi(CookieRecordStoreManager lIllIlllIIlIll) {
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 26155;
        sArr[1] = -31648;
        sArr[2] = -23077;
        sArr[3] = -16284;
        sArr[4] = -2971;
        sArr[5] = -28603;
        sArr[6] = -14783;
        sArr[7] = -7533;
        sArr[8] = -29071;
        sArr[9] = -10012;
        sArr[10] = 29652;
        sArr[11] = -5477;
        sArr[12] = 8239;
        sArr[13] = -1496;
        sArr[14] = 18829;
        sArr[15] = -18563;
        sArr[16] = -12742;
        sArr[17] = 1104;
        sArr[18] = -12821;
        sArr[19] = 12372;
        sArr[20] = 29783;
        sArr[21] = -6057;
        sArr[22] = 24111;
        sArr[23] = 29198;
        sArr[24] = -27051;
        sArr[25] = 4358;
        sArr[26] = 13226;
        sArr[27] = -7553;
        sArr[28] = -30717;
        sArr[29] = -19923;
        sArr[30] = 20833;
        sArr[31] = -24811;
        sArr[32] = 20000;
        sArr[33] = 17538;
        sArr[34] = 7711;
        sArr[35] = -30666;
        sArr[36] = -949;
        sArr[37] = 10379;
        sArr[38] = 19927;
        sArr[39] = 542;
        sArr[40] = -10652;
        sArr[41] = -9961;
        sArr[42] = -9288;
        sArr[43] = -28018;
        sArr[44] = 12310;
        sArr[45] = 6685;
        sArr[46] = -30350;
        sArr[47] = -24826;
        sArr[48] = -25062;
        sArr[49] = 7280;
        sArr[50] = -31221;
        sArr[51] = -12237;
        sArr[52] = 27701;
        sArr[53] = -8075;
        sArr[54] = 17936;
        sArr[55] = 19267;
        sArr[56] = 30371;
        sArr[57] = 12306;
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
