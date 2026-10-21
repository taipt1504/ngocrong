package org.microemu.util;

import emu.cK968;
import java.util.Vector;
import java.util.jar.Manifest;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/util/JadProperties.class */
public class JadProperties extends Manifest {
    public /* synthetic */ Vector b = null;
    public /* synthetic */ String c = null;
    public static /* synthetic */ String a;
    private static short[] fD = new short[120];

    public String getProperty(String llIIIIIlIIIIlI, String llIIIIIlIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String llIIIIIIllllll = null;
        try {
            llIIIIIIllllll = super.getMainAttributes().getValue(llIIIIIlIIIIlI);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (IllegalArgumentException e) {
        }
        if (llIIIIIIllllll == null) {
            return llIIIIIlIIIIIl;
        }
        String strTrim = llIIIIIIllllll.trim();
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return strTrim;
    }

    public void setCorrectedJarURL(String llIIIIlIlIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c = llIIIIlIlIIIIl;
        }
    }

    public String[] split(String llIIIIIlIllIll, char llIIIIIlIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Vector llIIIIIlIllIIl = new Vector();
        int llIIIIIlIllIII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int llIIIIIlIlIlll = llIIIIIlIllIll.indexOf(llIIIIIlIllIlI);
        while (llIIIIIlIlIlll != (cK968.K[4] ^ (-903688167))) {
            llIIIIIlIllIIl.addElement(llIIIIIlIllIll.substring(llIIIIIlIllIII, llIIIIIlIlIlll));
            llIIIIIlIllIII = llIIIIIlIlIlll + (((cK968.K[4] + 520) ^ 94) - 903688623);
            llIIIIIlIlIlll = llIIIIIlIllIll.indexOf(llIIIIIlIllIlI, llIIIIIlIllIII);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        llIIIIIlIllIIl.addElement(llIIIIIlIllIll.substring(llIIIIIlIllIII));
        String[] strArr = new String[llIIIIIlIllIIl.size()];
        llIIIIIlIllIIl.copyInto(strArr);
        return strArr;
    }

    public String getVersion() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getProperty(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688168, ((cK968.K[4] + 520) ^ 94) - 903645222));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String getProperty(String llIIIIIIllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getProperty(llIIIIIIllIlIl, (String) null);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String getSuiteName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getProperty(mS(((cK968.K[11] + 249) ^ 885) - 790947321, cK968.K[4] ^ 903688173, ((cK968.K[4] + 520) ^ 94) - 903645017));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Vector getMidletEntries() {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.b == null || this.b.isEmpty()) {
            Vector llIIIIlIIIlIIl = new Vector();
            int llIIIIlIIIlIlI = ((cK968.K[11] + 249) ^ 885) - 790947334;
            do {
                String llIIIIlIIIllII = getProperty(a + llIIIIlIIIlIlI);
                if (llIIIIlIIIllII == null) {
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                    this.b = llIIIIlIIIlIIl;
                } else {
                    int llIIIIlIIIIIlI = llIIIIlIIIllII.indexOf(cK968.K[4] ^ 903688138);
                    if (llIIIIlIIIIIlI != ((cK968.K[4] + 520) ^ 94) - 903688625) {
                        String llIIIIlIIIllll = llIIIIlIIIllII.substring(cK968.K[14] - 586648940, llIIIIlIIIIIlI).trim();
                        int llIIIIlIIIIIII = llIIIIlIIIllII.indexOf(cK968.K[5] - 1168746747, llIIIIlIIIIIlI + (cK968.K[4] - 903688165));
                        if (llIIIIlIIIIIII != (cK968.K[7] ^ (-249687422))) {
                            String strTrim = llIIIIlIIIllII.substring(llIIIIlIIIIIlI + (((cK968.K[12] ^ 401) + 864) ^ 1055414158), llIIIIlIIIIIII).trim();
                            String llIIIIlIIlIIII = llIIIIlIIIllII.substring(llIIIIlIIIIIII + (((cK968.K[6] + 244) ^ 242) - 368121913)).trim();
                            llIIIIlIIIlIIl.addElement(new JadMidletEntry(llIIIIlIIIllll, strTrim, llIIIIlIIlIIII));
                        }
                    }
                    llIIIIlIIIlIlI++;
                    i = cK968.K[1];
                }
            } while (((i * (i + 1)) & 1) == 0);
            throw null;
        }
        return this.b;
    }

    public String getJarURL() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c == null) {
            return getProperty(mS(((cK968.K[11] + 249) ^ 885) - 790947310, cK968.K[4] ^ 903688168, ((cK968.K[4] + 520) ^ 94) - 903644553));
        }
        String str = this.c;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return str;
    }

    public String getMainMidletClassName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Vector llIIIIIlIIllII = getMidletEntries();
        if (llIIIIIlIIllII.size() > 0) {
            return ((JadMidletEntry) llIIIIIlIIllII.get(((cK968.K[11] + 249) ^ 885) - 790947335)).getClassName();
        }
        return null;
    }

    public String getProfile() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getProperty(mS(((cK968.K[11] + 249) ^ 885) - 790947296, cK968.K[4] ^ 903688178, ((cK968.K[4] + 520) ^ 94) - 903643665));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.util.jar.Manifest
    public void clear() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.clear();
        this.b = null;
        this.c = null;
    }

    static {
        mS_i0(fD);
        a = mS(59, 7, 41356);
    }

    public String getVendor() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getProperty(mS(((cK968.K[11] + 249) ^ 885) - 790947269, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903647151));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String getConfiguration() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getProperty(mS(((cK968.K[11] + 249) ^ 885) - 790947256, cK968.K[4] ^ 903688188, ((cK968.K[4] + 520) ^ 94) - 903646167));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getJarSize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return Integer.parseInt(getProperty(mS(((cK968.K[11] + 249) ^ 885) - 790947230, cK968.K[4] ^ 903688169, ((cK968.K[4] + 520) ^ 94) - 903641318)));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Vector getChildrenMidletEntries() {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Vector vector = new Vector();
        int i3 = ((cK968.K[11] + 249) ^ 885) - 790947335;
        do {
            String property = getProperty(String.valueOf(i3));
            if (property == null) {
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                return vector;
            }
            String[] strArrSplit = split(property, (cK968.K[4] ^ 903688138) == true ? (char) 1 : (char) 0);
            if (strArrSplit.length >= ((cK968.K[4] + 520) ^ 94) - 903688621) {
                vector.addElement(new JadMidletEntry(strArrSplit[cK968.K[14] - 586648940].trim(), strArrSplit[cK968.K[5] - 1168746790].trim(), strArrSplit[cK968.K[4] - 903688164].trim()));
            }
            i3++;
            i = cK968.K[1];
        } while (((i * (i + 1)) & 1) == 0);
        throw null;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -4562;
        sArr[1] = 23650;
        sArr[2] = 9695;
        sArr[3] = 20581;
        sArr[4] = 11360;
        sArr[5] = -20388;
        sArr[6] = -4549;
        sArr[7] = 17045;
        sArr[8] = -20876;
        sArr[9] = -32547;
        sArr[10] = -25639;
        sArr[11] = 31389;
        sArr[12] = -32723;
        sArr[13] = 25132;
        sArr[14] = -20165;
        sArr[15] = 22325;
        sArr[16] = 24144;
        sArr[17] = -25485;
        sArr[18] = -2544;
        sArr[19] = 14439;
        sArr[20] = -11148;
        sArr[21] = -14227;
        sArr[22] = -10777;
        sArr[23] = -3520;
        sArr[24] = -10602;
        sArr[25] = 18661;
        sArr[26] = 31639;
        sArr[27] = -15780;
        sArr[28] = -18447;
        sArr[29] = -13814;
        sArr[30] = -11953;
        sArr[31] = -12435;
        sArr[32] = -31131;
        sArr[33] = -21391;
        sArr[34] = 9712;
        sArr[35] = -30669;
        sArr[36] = 31805;
        sArr[37] = 28763;
        sArr[38] = 5650;
        sArr[39] = 31253;
        sArr[40] = 11882;
        sArr[41] = -5867;
        sArr[42] = 29629;
        sArr[43] = 27348;
        sArr[44] = 3951;
        sArr[45] = 4479;
        sArr[46] = -5562;
        sArr[47] = -18434;
        sArr[48] = 12019;
        sArr[49] = -29511;
        sArr[50] = -27340;
        sArr[51] = -1745;
        sArr[52] = 9525;
        sArr[53] = 8462;
        sArr[54] = 23953;
        sArr[55] = -23836;
        sArr[56] = -20806;
        sArr[57] = 4133;
        sArr[58] = 19341;
        sArr[59] = -15827;
        sArr[60] = -6225;
        sArr[61] = -30250;
        sArr[62] = 18830;
        sArr[63] = -14434;
        sArr[64] = 20147;
        sArr[65] = 1111;
        sArr[66] = 9627;
        sArr[67] = 16494;
        sArr[68] = -4986;
        sArr[69] = -22401;
        sArr[70] = 26082;
        sArr[71] = -21827;
        sArr[72] = 9861;
        sArr[73] = 30957;
        sArr[74] = -7170;
        sArr[75] = 31301;
        sArr[76] = 28625;
        sArr[77] = 12752;
        sArr[78] = 22951;
        sArr[79] = 3925;
        sArr[80] = 24153;
        sArr[81] = -957;
        sArr[82] = 26082;
        sArr[83] = -10121;
        sArr[84] = -17265;
        sArr[85] = -32564;
        sArr[86] = 32227;
        sArr[87] = -15778;
        sArr[88] = 24100;
        sArr[89] = 6359;
        sArr[90] = 1015;
        sArr[91] = -13748;
        sArr[92] = -28715;
        sArr[93] = -9763;
        sArr[94] = 16816;
        sArr[95] = -10428;
        sArr[96] = -8599;
        sArr[97] = 23667;
        sArr[98] = -8718;
        sArr[99] = -20377;
        sArr[100] = 7296;
        sArr[101] = -32676;
        sArr[102] = -429;
        sArr[103] = -26066;
        sArr[104] = -6540;
        sArr[105] = 8258;
        sArr[106] = 828;
        sArr[107] = -21757;
        sArr[108] = -20594;
        sArr[109] = -7763;
        sArr[110] = -5660;
        sArr[111] = -6142;
        sArr[112] = -24822;
        sArr[113] = 17623;
        sArr[114] = -8878;
        sArr[115] = 24765;
        sArr[116] = 21716;
        sArr[117] = -32561;
        sArr[118] = -25168;
        sArr[119] = 8969;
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
