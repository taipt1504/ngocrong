package nro;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Vector;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/H.class */
public class H implements Runnable {
    public static boolean U;
    public static final int aZ;
    public static long O;
    public static Vector e;
    public static final String E;
    private static int[] V;
    public static String F;

    /* JADX INFO: renamed from: V, reason: collision with other field name */
    public static boolean f35V;
    public static long P;
    public static final String G;

    /* JADX WARN: Multi-variable type inference failed */
    public static void ab() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f35V || jCurrentTimeMillis - P <= 60000) {
            return;
        }
        f35V = (V[6] ^ aZ) ^ aZ;
        P = jCurrentTimeMillis;
        new Thread(new H()).start();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x023a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x01fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x022c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0208 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean a(String str, boolean z) {
        HttpConnection httpConnectionOpen = null;
        InputStream inputStreamOpenInputStream = null;
        InputStreamReader inputStreamReader = null;
        try {
            try {
                httpConnectionOpen = Connector.open(str, (V[2] ^ aZ) ^ aZ, (V[6] ^ aZ) ^ aZ);
                httpConnectionOpen.setRequestMethod(Y.b("/0:"));
                httpConnectionOpen.setRequestProperty(Y.b("=\u0006\u000b\u0015E$\u0015\n\u0006\u0001"), Y.b("%\u001a\u0014\u000e\u0004\t\u0013@][^G@2\u001b\u0001\f\u001a\u0019\u0014H+&OYE@WSE%\u0006\u0006CZ\\H\u001dD[AU/\u0017\u0018\t\u00178\r\u0017%\u000e\u001cJG\\_[]QHM9'<8\"KH\t\u001b\u0004\rU)\u0002\u000b\u000e\u001dFH6\u0006\u0015\u0007\b\u0017@YG^IXKBAXU=\u0006\u000e\u0004\u0000\u0006G@]PFVD"));
                httpConnectionOpen.setRequestProperty(Y.b("+\u001a\u0000\t\r\u0006\u0006\u0006\u0007\u001b"), Y.b("\u000b\u0019\u0001\u0014\r"));
                if (httpConnectionOpen.getResponseCode() == ((V[17] ^ aZ) ^ aZ)) {
                    inputStreamOpenInputStream = httpConnectionOpen.openInputStream();
                    inputStreamReader = new InputStreamReader(inputStreamOpenInputStream, Y.b("=!(JP"));
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        int i = inputStreamReader.read();
                        if (i == ((V[7] ^ aZ) ^ aZ)) {
                            break;
                        }
                        stringBuffer.append((char) i);
                    }
                    String strTrim = stringBuffer.toString().trim();
                    if (strTrim.length() > 0) {
                        e.removeAllElements();
                        int i2 = (V[8] ^ aZ) ^ aZ;
                        int i3 = z ? (V[5] ^ aZ) ^ aZ : (V[18] ^ aZ) ^ aZ;
                        while (true) {
                            int iIndexOf = strTrim.indexOf(i3, i2);
                            if (iIndexOf == ((V[7] ^ aZ) ^ aZ)) {
                                break;
                            }
                            e.addElement(strTrim.substring(i2, iIndexOf).trim());
                            i2 = iIndexOf + ((V[6] ^ aZ) ^ aZ);
                        }
                        e.addElement(strTrim.substring(i2).trim());
                        boolean z2 = (V[6] ^ aZ) ^ aZ;
                        if (inputStreamReader != null) {
                            try {
                                inputStreamReader.close();
                            } catch (Exception e2) {
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (Exception e3) {
                            }
                        }
                        if (httpConnectionOpen != null) {
                            try {
                                httpConnectionOpen.close();
                            } catch (Exception e4) {
                            }
                        }
                        return z2;
                    }
                }
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    } catch (Exception e5) {
                    }
                }
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Exception e6) {
                    }
                }
                if (httpConnectionOpen != null) {
                    try {
                        httpConnectionOpen.close();
                    } catch (Exception e7) {
                    }
                }
            } catch (Throwable th) {
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    } catch (Exception e8) {
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (Exception e9) {
                                if (httpConnectionOpen != null) {
                                    try {
                                        httpConnectionOpen.close();
                                    } catch (Exception e10) {
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        }
                        if (httpConnectionOpen != null) {
                            httpConnectionOpen.close();
                        }
                        throw th;
                    }
                }
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                if (httpConnectionOpen != null) {
                    httpConnectionOpen.close();
                }
                throw th;
            }
        } catch (Exception e11) {
            System.out.println(new StringBuffer().append(Y.b("$\u001a\u0007]H")).append(e11.getMessage()).toString());
            if (inputStreamReader != null) {
                try {
                    inputStreamReader.close();
                } catch (Exception e12) {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (Exception e13) {
                            if (httpConnectionOpen != null) {
                                try {
                                    httpConnectionOpen.close();
                                } catch (Exception e14) {
                                }
                            }
                            return (V[8] ^ aZ) ^ aZ;
                        }
                    }
                    if (httpConnectionOpen != null) {
                        httpConnectionOpen.close();
                    }
                    return (V[8] ^ aZ) ^ aZ;
                }
            }
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            if (httpConnectionOpen != null) {
                httpConnectionOpen.close();
            }
        }
        return (V[8] ^ aZ) ^ aZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        String strTrim = G;
        if (strTrim != null) {
            strTrim = strTrim.trim();
            int iIndexOf = strTrim.indexOf(Y.b("\u0000\u0001\u001a\u0017"));
            if (iIndexOf > 0) {
                strTrim = strTrim.substring(iIndexOf);
            }
        }
        if (strTrim != null && strTrim.startsWith(Y.b("\u0000\u0001\u001a\u0017")) && a(strTrim, (V[8] ^ aZ) ^ aZ)) {
            return;
        }
        a(E, (V[6] ^ aZ) ^ aZ);
    }

    public static void e(String str) {
        String str2 = (String) e.elementAt((V[1] ^ aZ) ^ aZ);
        C0073cs.dg();
        cW cWVar = new cW((V[7] ^ aZ) ^ aZ, (V[8] ^ aZ) ^ aZ, (V[8] ^ aZ) ^ aZ, (V[8] ^ aZ) ^ aZ, (V[8] ^ aZ) ^ aZ, (V[8] ^ aZ) ^ aZ);
        cWVar.cR = (V[9] ^ aZ) ^ aZ;
        aE.b(str, (V[10] ^ aZ) ^ aZ, cWVar);
        if (str2.equals(F)) {
            aE.b.s = new C0063ci(Y.b("'>"), aE.b, (V[11] ^ aZ) ^ aZ, (Object) null);
            aE.b.s.dm = (C0073cs.cl / ((V[12] ^ aZ) ^ aZ)) - ((V[13] ^ aZ) ^ aZ);
            aE.b.s.dn = C0073cs.dj - ((V[13] ^ aZ) ^ aZ);
            return;
        }
        aE.b.s = new C0063ci(Y.b("+\u0086"), aE.b, (V[14] ^ aZ) ^ aZ, (Object) null);
        aE.b.s.dm = (C0073cs.cl / ((V[12] ^ aZ) ^ aZ)) - ((V[15] ^ aZ) ^ aZ);
        aE.b.s.dn = C0073cs.dj - ((V[13] ^ aZ) ^ aZ);
        aE.b.r = new C0063ci(Y.b("#\u001d\u009a\t\u000f"), aE.b, (V[11] ^ aZ) ^ aZ, (Object) null);
        aE.b.r.dm = (C0073cs.cl / ((V[12] ^ aZ) ^ aZ)) + ((V[16] ^ aZ) ^ aZ);
        aE.b.r.dn = C0073cs.dj - ((V[13] ^ aZ) ^ aZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void aZ() {
        if (U || e.size() <= 0 || C0073cs.ih % ((V[0] ^ aZ) ^ aZ) != 0) {
            return;
        }
        String str = (String) e.elementAt((V[1] ^ aZ) ^ aZ);
        String str2 = (String) e.elementAt((V[2] ^ aZ) ^ aZ);
        String str3 = (String) e.elementAt((V[3] ^ aZ) ^ aZ);
        if (str.equals(F)) {
            e(str2.replace(((V[4] ^ aZ) ^ aZ) == true ? (char) 1 : (char) 0, ((V[5] ^ aZ) ^ aZ) == true ? (char) 1 : (char) 0));
        } else {
            e(str3);
        }
        U = (V[6] ^ aZ) ^ aZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        ba();
        G = C0021au.f(Y.b("G\u001c\r\b\u0006K\u0002\u0001\u000f"));
        char[] cArr = new char[V[19]];
        cArr[V[8]] = V[20];
        cArr[V[6]] = V[21];
        cArr[V[12]] = V[21];
        cArr[V[2]] = V[22];
        cArr[V[3]] = V[23];
        cArr[V[24]] = V[25];
        cArr[V[26]] = V[25];
        cArr[V[27]] = V[20];
        cArr[V[1]] = V[28];
        cArr[V[29]] = V[30];
        cArr[V[5]] = V[31];
        cArr[V[16]] = V[32];
        cArr[V[33]] = V[34];
        cArr[V[35]] = V[36];
        cArr[V[37]] = V[32];
        cArr[V[38]] = V[39];
        cArr[V[40]] = V[41];
        cArr[V[42]] = V[21];
        cArr[V[43]] = V[31];
        cArr[V[44]] = V[45];
        cArr[V[46]] = V[47];
        cArr[V[48]] = V[39];
        cArr[V[49]] = V[50];
        cArr[V[51]] = V[52];
        cArr[V[53]] = V[47];
        cArr[V[54]] = V[25];
        cArr[V[55]] = V[56];
        cArr[V[57]] = V[58];
        cArr[V[59]] = V[60];
        cArr[V[61]] = V[25];
        cArr[V[62]] = V[63];
        cArr[V[64]] = V[45];
        cArr[V[65]] = V[66];
        cArr[V[67]] = V[68];
        cArr[V[69]] = V[52];
        cArr[V[13]] = V[70];
        cArr[V[71]] = V[72];
        cArr[V[73]] = V[39];
        cArr[V[74]] = V[21];
        cArr[V[75]] = V[41];
        cArr[V[76]] = V[21];
        E = new String(cArr);
        e = new Vector();
        F = Y.b("[[[");
        P = 0L;
        aZ = V[77];
    }

    private static void ba() {
        V = new int[78];
        V[0] = (-((-417) & 27123)) & (-513) & 27518;
        V[1] = 167 ^ 175;
        V[2] = "   ".length();
        V[3] = (79 ^ 30) ^ (149 ^ 192);
        V[4] = 179 ^ 136;
        V[5] = (225 ^ 135) ^ (14 ^ 98);
        V[6] = " ".length();
        V[7] = -" ".length();
        V[8] = ((((30 + 89) - 75) + 87) ^ (((134 + 94) - 214) + 183)) & (((10 ^ 73) ^ (78 ^ 75)) ^ (-" ".length()));
        V[9] = (-20649) & 22011;
        V[10] = (-((-25839) & 28159)) & (-8260) & 110579;
        V[11] = (-((-1225) & 11467)) & (-16401) & 27643;
        V[12] = "  ".length();
        V[13] = 77 ^ 110;
        V[14] = (-((-25153) & 31471)) & (-66) & 16383;
        V[15] = 193 ^ 138;
        V[16] = (119 ^ 23) ^ (195 ^ 168);
        V[17] = (((28 ^ 37) + (58 ^ 50)) - (-(59 ^ 103))) + (139 ^ 160);
        V[18] = 229 ^ 153;
        V[19] = 73 ^ 96;
        V[20] = (97 ^ 2) ^ (85 ^ 94);
        V[21] = (52 ^ 122) ^ (136 ^ 178);
        V[22] = (((98 + 40) - 91) + 153) ^ (((71 + 15) - 16) + 114);
        V[23] = 111 ^ 85;
        V[24] = (((71 + 46) - 29) + 71) ^ (((66 + 87) - 4) + 5);
        V[25] = 47 ^ 0;
        V[26] = 138 ^ 140;
        V[27] = (57 ^ 123) ^ (1 ^ 68);
        V[28] = (91 ^ 95) ^ (197 ^ 180);
        V[29] = (((56 + 46) - (-26)) + 4) ^ (((107 + 54) - 69) + 49);
        V[30] = (154 ^ 186) ^ (8 ^ 70);
        V[31] = (82 ^ 77) ^ (198 ^ 190);
        V[32] = 186 ^ 138;
        V[33] = 92 ^ 80;
        V[34] = 72 ^ 124;
        V[35] = 102 ^ 107;
        V[36] = 145 ^ 160;
        V[37] = (((94 + 138) - 149) + 120) ^ (((60 + 175) - 71) + 33);
        V[38] = 161 ^ 174;
        V[39] = (58 ^ 117) ^ (62 ^ 95);
        V[40] = (222 ^ 134) ^ (81 ^ 25);
        V[41] = 93 ^ 37;
        V[42] = 45 ^ 60;
        V[43] = (((171 + 192) - 196) + 43) ^ (((161 + 77) - 128) + 82);
        V[44] = (72 ^ 64) ^ (56 ^ 35);
        V[45] = (((236 + 94) - 187) + 106) ^ (((90 + 95) - 93) + 64);
        V[46] = (((90 + 99) - 82) + 49) ^ (((109 + 84) - 187) + 130);
        V[47] = (92 ^ 108) ^ (208 ^ 141);
        V[48] = 116 ^ 97;
        V[49] = (((22 + 86) - (-52)) + 18) ^ (((101 + 64) - 160) + 159);
        V[50] = (235 ^ 144) ^ (36 ^ 60);
        V[51] = (((29 + 117) - 63) + 78) ^ (((16 + 84) - 91) + 173);
        V[52] = 18 ^ 125;
        V[53] = 18 ^ 10;
        V[54] = (((98 + 142) - 155) + 58) ^ (((70 + 108) - 71) + 43);
        V[55] = (((75 + 104) - 70) + 53) ^ (((15 + 25) - (-35)) + 109);
        V[56] = 85 ^ 27;
        V[57] = (((61 + 29) - 9) + 76) ^ (((78 + 24) - 60) + 92);
        V[58] = 246 ^ 164;
        V[59] = 9 ^ 21;
        V[60] = 214 ^ 153;
        V[61] = 109 ^ 112;
        V[62] = 127 ^ 97;
        V[63] = (((179 + 13) - (-41)) + 11) ^ (((108 + 23) - 37) + 66);
        V[64] = (((141 + 87) - 93) + 50) ^ (((95 + 164) - 244) + 151);
        V[65] = 45 ^ 13;
        V[66] = (((90 + 213) - 171) + 90) ^ (((136 + 60) - 40) + 35);
        V[67] = 110 ^ 79;
        V[68] = 17 ^ 92;
        V[69] = (14 ^ 17) ^ (135 ^ 186);
        V[70] = (((150 + 47) - 51) + 91) ^ (((110 + 85) - 165) + 113);
        V[71] = 95 ^ 123;
        V[72] = (205 ^ 160) ^ (34 ^ 38);
        V[73] = 21 ^ 48;
        V[74] = (((91 + 118) - 162) + 86) ^ (((82 + 103) - 58) + 36);
        V[75] = 38 ^ 1;
        V[76] = (((29 + 112) - 128) + 121) ^ (((131 + 123) - 122) + 42);
        V[77] = (-4971) & 574929898;
    }
}
