package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cE.class */
public final class cE {
    public static final int jv;
    public int bV;
    public long an;
    public int bD;
    public int cl;
    public int dM;
    public boolean bl;
    public int bu;
    public int bF;
    public cT ah;
    public boolean br;
    private static int[] fd;
    public int dS;

    /* JADX INFO: renamed from: dS, reason: collision with other field name */
    public boolean f196dS;
    public int dN;
    public int dP;
    public boolean bg;
    public int dO;
    public byte aI;
    public cG[] b;
    public int dJ;
    public int dL;
    public int di;
    public int jw;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f197do;
    public cI a;
    public int dq;
    public short M = ((fd[0] ^ jv) ^ jv) == true ? 1 : 0;
    public byte R = ((fd[0] ^ jv) ^ jv) == true ? 1 : 0;
    public boolean cP = (fd[1] ^ jv) ^ jv;
    public String ao = "";
    public int dA = (fd[0] ^ jv) ^ jv;
    public int dy = (fd[0] ^ jv) ^ jv;
    public int dF = (fd[0] ^ jv) ^ jv;
    public int dD = (fd[0] ^ jv) ^ jv;
    public String V = "";

    public static int K() {
        cE[] cEVarArr = C0059ce.m206c().f233a;
        int i = (fd[1] ^ jv) ^ jv;
        for (int i2 = (fd[1] ^ jv) ^ jv; i2 < cEVarArr.length; i2++) {
            if (cEVarArr[i2] == null) {
                i++;
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean h(String str) {
        if (E.x == null || str == null || str.equals("")) {
            return (fd[1] ^ jv) ^ jv;
        }
        String[] strArrB = cV.b(E.x, Y.b("S"));
        for (int i = (fd[1] ^ jv) ^ jv; i < strArrB.length; i++) {
            if (strArrB[i].trim().equals(str.trim())) {
                return (fd[3] ^ jv) ^ jv;
            }
        }
        return (fd[1] ^ jv) ^ jv;
    }

    public static int b(short s) {
        for (int i = (fd[1] ^ jv) ^ jv; i < C0059ce.m206c().f233a.length; i++) {
            cE cEVar = C0059ce.m206c().f233a[i];
            if (cEVar != null && cEVar.a.O == s) {
                return i;
            }
        }
        return (fd[0] ^ jv) ^ jv;
    }

    public static void C(String str) {
        if (str == null || str.trim().equals("") || h(str)) {
            return;
        }
        if (E.x == null || E.x.trim().equals("")) {
            E.x = str.trim();
        } else {
            E.x = new StringBuffer().append(E.x.trim()).append(Y.b("S")).append(str.trim()).toString();
        }
        dl.iR();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean i(String str) {
        if (E.A == null || str == null || str.equals("")) {
            return (fd[1] ^ jv) ^ jv;
        }
        String[] strArrB = cV.b(E.A, Y.b("S"));
        for (int i = (fd[1] ^ jv) ^ jv; i < strArrB.length; i++) {
            if (strArrB[i].trim().equals(str.trim())) {
                return (fd[3] ^ jv) ^ jv;
            }
        }
        return (fd[1] ^ jv) ^ jv;
    }

    public final void hJ() {
        this.cl = C0073cs.f345a.b(this);
    }

    public static void D(String str) {
        if (str == null) {
            return;
        }
        String[] strArrB = cV.b(E.x, Y.b("S"));
        String strSubstring = "";
        for (int i = (fd[1] ^ jv) ^ jv; i < strArrB.length; i++) {
            String strTrim = strArrB[i].trim();
            if (!strTrim.equals("") && !strTrim.equals(str.trim())) {
                strSubstring = new StringBuffer().append(strSubstring).append(strTrim).append(Y.b("S")).toString();
            }
        }
        if (strSubstring.endsWith(Y.b("S"))) {
            strSubstring = strSubstring.substring((fd[1] ^ jv) ^ jv, strSubstring.length() - ((fd[3] ^ jv) ^ jv));
        }
        E.x = strSubstring;
        dl.iR();
    }

    public final void i(int i, int i2, int i3, int i4) {
        this.dA = i;
        this.dy = i2;
        this.dF = i3;
        this.dD = i4;
    }

    public static String a(cE cEVar) {
        for (int i = (fd[1] ^ jv) ^ jv; i < cEVar.b.length; i++) {
            String string = Integer.toString(cEVar.b[i].bC);
            if (cEVar.b[i].a.hS == ((fd[68] ^ jv) ^ jv)) {
                return string;
            }
        }
        return Y.b("X");
    }

    public static void a(aA aAVar, cE cEVar, String str, int i, int i2) {
        C0026az.J.b(aAVar, new StringBuffer().append(Y.b("3")).append((int) cEVar.a.O).append(Y.b("5U")).append(cEVar.a.b).append(str).toString(), i + ((fd[8] ^ jv) ^ jv), i2 + ((fd[3] ^ jv) ^ jv), (fd[1] ^ jv) ^ jv);
        C0026az.B.b(aAVar, b(cEVar), i + ((fd[69] ^ jv) ^ jv), i2 + ((fd[3] ^ jv) ^ jv), (fd[1] ^ jv) ^ jv);
    }

    public static cH a(cG cGVar) {
        return cGVar.a;
    }

    public static String b(cE cEVar) {
        return ((cEVar == null || cEVar.a.aJ > ((fd[8] ^ jv) ^ jv)) && cEVar.a.aJ != ((fd[63] ^ jv) ^ jv)) ? "" : new StringBuffer().append(String.valueOf(a(cEVar))).append(Y.b("H\u0006\u000f\b")).toString();
    }

    private static void hK() {
        fd = new int[71];
        fd[0] = -" ".length();
        fd[1] = (156 ^ 170) & ((190 ^ 136) ^ (-1));
        fd[2] = (((102 + 19) - 59) + 152) ^ (((162 + 8) - 166) + 192);
        fd[3] = " ".length();
        fd[4] = "  ".length();
        fd[5] = "   ".length();
        fd[6] = 80 ^ 84;
        fd[7] = (-((-2241) & 19655)) & (-4337) & 622591;
        fd[8] = (((63 + 120) - 109) + 82) ^ (((67 + 95) - 11) + 2);
        fd[9] = (9 ^ 81) ^ (61 ^ 99);
        fd[10] = (-((-8285) & 25949)) & (-145) & 685466;
        fd[11] = (((123 + 60) - 82) + 66) ^ (((96 + 133) - 102) + 33);
        fd[12] = (44 ^ 15) ^ (10 ^ 33);
        fd[13] = (-((-4183) & 15479)) & (-16669) & 3374908;
        fd[14] = 189 ^ 180;
        fd[15] = (-((-16642) & 26607)) & (-2051) & 3358703;
        fd[16] = (((151 + 34) - 106) + 110) ^ (((71 + 7) - 45) + 150);
        fd[17] = (-18649) & 4218328;
        fd[18] = (217 ^ 190) ^ (1 ^ 109);
        fd[19] = (-((-2905) & 12287)) & (-281) & 5062590;
        fd[20] = 117 ^ 121;
        fd[21] = (-13633) & 3290483;
        fd[22] = 189 ^ 176;
        fd[23] = (-24653) & 3956863;
        fd[24] = (88 ^ 31) ^ (141 ^ 196);
        fd[25] = (-5961) & 4593531;
        fd[26] = 37 ^ 42;
        fd[27] = (-19781) & 5066060;
        fd[28] = (233 ^ 188) ^ (97 ^ 36);
        fd[29] = (-1265) & 6685946;
        fd[30] = 188 ^ 173;
        fd[31] = (-((-20547) & 29663)) & (-2082) & 3370941;
        fd[32] = (-8705) & 27391;
        fd[33] = (-7683) & 24551;
        fd[34] = (-((-6276) & 7351)) & (-1) & 16127;
        fd[35] = (-(137 ^ 192)) & (-19461) & 32767;
        fd[36] = (-21575) & 32735;
        fd[37] = (-((-9363) & 32702)) & (-65) & 32747;
        fd[38] = (-3209) & 49032;
        fd[39] = (-((-4178) & 30335)) & (-19) & 65343;
        fd[40] = (-10353) & 43120;
        fd[41] = (-157) & 26268;
        fd[42] = (-4789) & 24500;
        fd[43] = (-((-789) & 19319)) & (-1153) & 32738;
        fd[44] = (-15) & 16744206;
        fd[45] = (-((-8961) & 12274)) & (-11) & 15040507;
        fd[46] = (-(165 ^ 189)) & (-2153) & 13397631;
        fd[47] = (-524) & 11754251;
        fd[48] = (-((-2069) & 11261)) & (-7) & 10055662;
        fd[49] = (-((-8707) & 16118)) & (-8713) & 8421115;
        fd[50] = (-((-8935) & 11239)) & (-17921) & 13520895;
        fd[51] = (-26883) & 12085735;
        fd[52] = (-((-10857) & 11900)) & (-513) & 10684127;
        fd[53] = (-7941) & 9379767;
        fd[54] = (-((-2105) & 23167)) & (-289) & 8016895;
        fd[55] = (-2148) & 6686947;
        fd[56] = (-((-16397) & 32207)) & (-33) & 16727547;
        fd[57] = (-8617) & 15016383;
        fd[58] = (-((-3332) & 20367)) & (-6145) & 13392543;
        fd[59] = (-20098) & 11751059;
        fd[60] = (-((-91) & 8059)) & (-1) & 10034991;
        fd[61] = (-((-3265) & 32755)) & (-129) & 8418239;
        fd[62] = 11 ^ 92;
        fd[63] = 100 ^ 68;
        fd[64] = 163 ^ 128;
        fd[65] = (102 ^ 3) ^ (254 ^ 140);
        fd[66] = ((65 + 34) - 84) + 112;
        fd[67] = (((244 ^ 173) + (105 ^ 67)) - (-(28 ^ 23))) + "  ".length();
        fd[68] = (((12 + 83) - 75) + 195) ^ (((164 + 12) - 105) + 117);
        fd[69] = 26 ^ 116;
        fd[70] = (-17792) & 574942719;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m161a(cE cEVar) {
        for (int i = (fd[1] ^ jv) ^ jv; i < m163a(cEVar).length; i++) {
            cG cGVar = m163a(cEVar)[i];
            if (a(cGVar).hS >= ((fd[66] ^ jv) ^ jv) && a(cGVar).hS <= ((fd[67] ^ jv) ^ jv)) {
                return (fd[3] ^ jv) ^ jv;
            }
        }
        return (fd[1] ^ jv) ^ jv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean k(int i) {
        for (int i2 = (fd[1] ^ jv) ^ jv; i2 < this.b.length; i2++) {
            cG cGVar = this.b[i2];
            if (cGVar != null && cGVar.a.hS == ((fd[62] ^ jv) ^ jv)) {
                return (fd[3] ^ jv) ^ jv;
            }
        }
        return (fd[1] ^ jv) ^ jv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m162b(cE cEVar) {
        for (int i = (fd[1] ^ jv) ^ jv; i < m163a(cEVar).length; i++) {
            if (a(m163a(cEVar)[i]).hS == ((fd[68] ^ jv) ^ jv)) {
                return (fd[3] ^ jv) ^ jv;
            }
        }
        return (fd[1] ^ jv) ^ jv;
    }

    public static void E(String str) {
        if (str == null || str.trim().equals("") || i(str)) {
            return;
        }
        if (E.A == null || E.A.trim().equals("")) {
            E.A = str.trim();
        } else {
            E.A = new StringBuffer().append(E.A.trim()).append(Y.b("S")).append(str.trim()).toString();
        }
        dl.iR();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean j(String str) {
        String[] strArrB = cV.b(E.s, Y.b("S"));
        for (int i = (fd[1] ^ jv) ^ jv; i < strArrB.length; i++) {
            if (str.equals(strArrB[i])) {
                return (fd[3] ^ jv) ^ jv;
            }
        }
        return (fd[1] ^ jv) ^ jv;
    }

    public static void F(String str) {
        if (str == null) {
            return;
        }
        String[] strArrB = cV.b(E.A, Y.b("S"));
        String strSubstring = "";
        for (int i = (fd[1] ^ jv) ^ jv; i < strArrB.length; i++) {
            String strTrim = strArrB[i].trim();
            if (!strTrim.equals("") && !strTrim.equals(str.trim())) {
                strSubstring = new StringBuffer().append(strSubstring).append(strTrim).append(Y.b("S")).toString();
            }
        }
        if (strSubstring.endsWith(Y.b("S"))) {
            strSubstring = strSubstring.substring((fd[1] ^ jv) ^ jv, strSubstring.length() - ((fd[3] ^ jv) ^ jv));
        }
        E.A = strSubstring;
        dl.iR();
    }

    public static cE a(short s) {
        for (int i = (fd[1] ^ jv) ^ jv; i < C0059ce.m206c().f233a.length; i++) {
            cE cEVar = C0059ce.m206c().f233a[i];
            if (cEVar != null && cEVar.a.O == s) {
                return cEVar;
            }
        }
        return null;
    }

    static {
        hK();
        jv = fd[70];
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static cG[] m163a(cE cEVar) {
        return cEVar.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cE() {
        int[] iArr = new int[(fd[2] ^ jv) ^ jv];
        iArr[(fd[1] ^ jv) ^ jv] = (fd[1] ^ jv) ^ jv;
        iArr[(fd[3] ^ jv) ^ jv] = (fd[1] ^ jv) ^ jv;
        iArr[(fd[4] ^ jv) ^ jv] = (fd[1] ^ jv) ^ jv;
        iArr[(fd[5] ^ jv) ^ jv] = (fd[1] ^ jv) ^ jv;
        iArr[(fd[6] ^ jv) ^ jv] = (fd[7] ^ jv) ^ jv;
        iArr[(fd[8] ^ jv) ^ jv] = (fd[7] ^ jv) ^ jv;
        iArr[(fd[9] ^ jv) ^ jv] = (fd[10] ^ jv) ^ jv;
        iArr[(fd[11] ^ jv) ^ jv] = (fd[10] ^ jv) ^ jv;
        iArr[(fd[12] ^ jv) ^ jv] = (fd[13] ^ jv) ^ jv;
        iArr[(fd[14] ^ jv) ^ jv] = (fd[15] ^ jv) ^ jv;
        iArr[(fd[16] ^ jv) ^ jv] = (fd[17] ^ jv) ^ jv;
        iArr[(fd[18] ^ jv) ^ jv] = (fd[19] ^ jv) ^ jv;
        iArr[(fd[20] ^ jv) ^ jv] = (fd[21] ^ jv) ^ jv;
        iArr[(fd[22] ^ jv) ^ jv] = (fd[23] ^ jv) ^ jv;
        iArr[(fd[24] ^ jv) ^ jv] = (fd[25] ^ jv) ^ jv;
        iArr[(fd[26] ^ jv) ^ jv] = (fd[27] ^ jv) ^ jv;
        iArr[(fd[28] ^ jv) ^ jv] = (fd[29] ^ jv) ^ jv;
        iArr[(fd[30] ^ jv) ^ jv] = (fd[31] ^ jv) ^ jv;
        int[][] iArr2 = new int[(fd[8] ^ jv) ^ jv][];
        int i = (fd[1] ^ jv) ^ jv;
        int[] iArr3 = new int[(fd[9] ^ jv) ^ jv];
        iArr3[(fd[1] ^ jv) ^ jv] = (fd[32] ^ jv) ^ jv;
        iArr3[(fd[3] ^ jv) ^ jv] = (fd[33] ^ jv) ^ jv;
        iArr3[(fd[4] ^ jv) ^ jv] = (fd[34] ^ jv) ^ jv;
        iArr3[(fd[5] ^ jv) ^ jv] = (fd[35] ^ jv) ^ jv;
        iArr3[(fd[6] ^ jv) ^ jv] = (fd[36] ^ jv) ^ jv;
        iArr3[(fd[8] ^ jv) ^ jv] = (fd[37] ^ jv) ^ jv;
        iArr2[i] = iArr3;
        int i2 = (fd[3] ^ jv) ^ jv;
        int[] iArr4 = new int[(fd[9] ^ jv) ^ jv];
        iArr4[(fd[1] ^ jv) ^ jv] = (fd[38] ^ jv) ^ jv;
        iArr4[(fd[3] ^ jv) ^ jv] = (fd[39] ^ jv) ^ jv;
        iArr4[(fd[4] ^ jv) ^ jv] = (fd[40] ^ jv) ^ jv;
        iArr4[(fd[5] ^ jv) ^ jv] = (fd[41] ^ jv) ^ jv;
        iArr4[(fd[6] ^ jv) ^ jv] = (fd[42] ^ jv) ^ jv;
        iArr4[(fd[8] ^ jv) ^ jv] = (fd[43] ^ jv) ^ jv;
        iArr2[i2] = iArr4;
        int i3 = (fd[4] ^ jv) ^ jv;
        int[] iArr5 = new int[(fd[9] ^ jv) ^ jv];
        iArr5[(fd[1] ^ jv) ^ jv] = (fd[44] ^ jv) ^ jv;
        iArr5[(fd[3] ^ jv) ^ jv] = (fd[45] ^ jv) ^ jv;
        iArr5[(fd[4] ^ jv) ^ jv] = (fd[46] ^ jv) ^ jv;
        iArr5[(fd[5] ^ jv) ^ jv] = (fd[47] ^ jv) ^ jv;
        iArr5[(fd[6] ^ jv) ^ jv] = (fd[48] ^ jv) ^ jv;
        iArr5[(fd[8] ^ jv) ^ jv] = (fd[49] ^ jv) ^ jv;
        iArr2[i3] = iArr5;
        int i4 = (fd[5] ^ jv) ^ jv;
        int[] iArr6 = new int[(fd[9] ^ jv) ^ jv];
        iArr6[(fd[1] ^ jv) ^ jv] = (fd[50] ^ jv) ^ jv;
        iArr6[(fd[3] ^ jv) ^ jv] = (fd[51] ^ jv) ^ jv;
        iArr6[(fd[4] ^ jv) ^ jv] = (fd[52] ^ jv) ^ jv;
        iArr6[(fd[5] ^ jv) ^ jv] = (fd[53] ^ jv) ^ jv;
        iArr6[(fd[6] ^ jv) ^ jv] = (fd[54] ^ jv) ^ jv;
        iArr6[(fd[8] ^ jv) ^ jv] = (fd[55] ^ jv) ^ jv;
        iArr2[i4] = iArr6;
        int i5 = (fd[6] ^ jv) ^ jv;
        int[] iArr7 = new int[(fd[9] ^ jv) ^ jv];
        iArr7[(fd[1] ^ jv) ^ jv] = (fd[56] ^ jv) ^ jv;
        iArr7[(fd[3] ^ jv) ^ jv] = (fd[57] ^ jv) ^ jv;
        iArr7[(fd[4] ^ jv) ^ jv] = (fd[58] ^ jv) ^ jv;
        iArr7[(fd[5] ^ jv) ^ jv] = (fd[59] ^ jv) ^ jv;
        iArr7[(fd[6] ^ jv) ^ jv] = (fd[60] ^ jv) ^ jv;
        iArr7[(fd[8] ^ jv) ^ jv] = (fd[61] ^ jv) ^ jv;
        iArr2[i5] = iArr7;
        int[] iArr8 = new int[(fd[9] ^ jv) ^ jv];
        iArr8[(fd[1] ^ jv) ^ jv] = (fd[4] ^ jv) ^ jv;
        iArr8[(fd[3] ^ jv) ^ jv] = (fd[3] ^ jv) ^ jv;
        iArr8[(fd[4] ^ jv) ^ jv] = (fd[3] ^ jv) ^ jv;
        iArr8[(fd[5] ^ jv) ^ jv] = (fd[3] ^ jv) ^ jv;
        iArr8[(fd[6] ^ jv) ^ jv] = (fd[3] ^ jv) ^ jv;
        iArr8[(fd[8] ^ jv) ^ jv] = (fd[3] ^ jv) ^ jv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean L() {
        return ((this.a.aJ >= 0 && this.a.aJ < ((fd[9] ^ jv) ^ jv)) || this.a.aJ == ((fd[63] ^ jv) ^ jv) || this.a.aJ == ((fd[64] ^ jv) ^ jv) || this.a.aJ == ((fd[18] ^ jv) ^ jv) || this.a.aJ == ((fd[65] ^ jv) ^ jv)) ? (fd[3] ^ jv) ^ jv : (fd[1] ^ jv) ^ jv;
    }
}
