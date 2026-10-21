package nro;

/* JADX INFO: renamed from: nro.ad, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ad.class */
public final class C0004ad {
    public C0072cr a;
    public int bu;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public byte[] f143a;
    public static final int dl;
    public int bV;
    public int bB;
    public int cu;
    public byte[] b;
    public byte L;
    private static int[] aP;
    public int bF;
    public int di;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public C0072cr f144b;
    public int bD;
    public int cJ;
    public int bH;
    public int dm;
    public int dn;
    public byte[] c;
    public boolean aC = (aP[0] ^ dl) ^ dl;
    public boolean bd = (aP[0] ^ dl) ^ dl;
    public boolean be = (aP[0] ^ dl) ^ dl;

    private static void dl() {
        aP = new int[27];
        aP[0] = ((134 ^ 171) ^ (45 ^ 29)) & (((((130 + 87) - 132) + 49) ^ (((82 + 69) - 31) + 35)) ^ (-" ".length()));
        aP[1] = 218 ^ 194;
        aP[2] = (211 ^ 146) ^ (3 ^ 78);
        aP[3] = " ".length();
        aP[4] = 36 ^ 47;
        aP[5] = "  ".length();
        aP[6] = 121 ^ 115;
        aP[7] = "   ".length();
        aP[8] = (117 ^ 67) ^ (133 ^ 186);
        aP[9] = (115 ^ 34) ^ (236 ^ 185);
        aP[10] = (48 ^ 116) ^ (2 ^ 78);
        aP[11] = (255 ^ 158) ^ (222 ^ 186);
        aP[12] = 110 ^ 105;
        aP[13] = (209 ^ 187) ^ (200 ^ 164);
        aP[14] = 85 ^ 88;
        aP[15] = 100 ^ 115;
        aP[16] = 205 ^ 195;
        aP[17] = 165 ^ 179;
        aP[18] = (((104 + 25) - 75) + 127) ^ (((61 + 122) - 106) + 109);
        aP[19] = (((105 + 125) - 185) + 107) ^ (((67 + 54) - 78) + 98);
        aP[20] = (140 ^ 192) ^ (22 ^ 74);
        aP[21] = (152 ^ 140) ^ ((7 ^ 80) & ((228 ^ 179) ^ (-1)));
        aP[22] = (((102 + 91) - 151) + 110) ^ (((22 + 23) - (-39)) + 53);
        aP[23] = 49 ^ 34;
        aP[24] = 112 ^ 98;
        aP[25] = (-((-2389) & 3063)) & (-18437) & 19455;
        aP[26] = (-((-3601) & 3927)) & (-1546) & 574926799;
    }

    public final void a(aA aAVar, C0072cr c0072cr, int i, boolean z) {
        int i2;
        if (c0072cr == null) {
            return;
        }
        int i3 = c0072cr.bB / ((aP[7] ^ dl) ^ dl);
        int i4 = i3;
        if (i3 <= 0) {
            i4 = (aP[3] ^ dl) ^ dl;
        }
        if (c0072cr.bB > ((aP[7] ^ dl) ^ dl)) {
            i2 = (this.bu / ((aP[7] ^ dl) ^ dl)) % ((aP[5] ^ dl) ^ dl) == 0 ? (aP[0] ^ dl) ^ dl : (aP[7] ^ dl) ^ dl;
        } else {
            i2 = this.bu % i4;
        }
        int i5 = (i4 * this.c[this.dn]) + i2;
        if (c0072cr.bB < ((aP[7] ^ dl) ^ dl)) {
            i5 = (this.bu / ((aP[7] ^ dl) ^ dl)) % c0072cr.bB;
        }
        c0072cr.a(i5, this.bH, this.bB, this.b[this.dn], (aP[7] ^ dl) ^ dl, aAVar);
    }

    public final void dm() {
        this.bu += (aP[3] ^ dl) ^ dl;
        this.bH += this.bD;
        this.bB += this.cu;
    }

    public final int d(int i) {
        int i2;
        if (i <= ((aP[18] ^ dl) ^ dl) || i > ((aP[25] ^ dl) ^ dl)) {
            i2 = (aP[2] ^ dl) ^ dl;
        } else {
            int i3 = ((i - ((aP[18] ^ dl) ^ dl)) / ((aP[18] ^ dl) ^ dl)) + ((aP[3] ^ dl) ^ dl);
            int i4 = i3;
            if (i3 > ((aP[1] ^ dl) ^ dl)) {
                i4 = (aP[1] ^ dl) ^ dl;
            }
            i2 = this.f143a[i4];
        }
        return i2;
    }

    static {
        dl();
        dl = aP[26];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0004ad() {
        byte[] bArr = new byte[(aP[1] ^ dl) ^ dl];
        bArr[(aP[0] ^ dl) ^ dl] = ((aP[2] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[3] ^ dl) ^ dl] = ((aP[4] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[5] ^ dl) ^ dl] = ((aP[6] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[7] ^ dl) ^ dl] = ((aP[8] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[9] ^ dl) ^ dl] = ((aP[10] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[11] ^ dl) ^ dl] = ((aP[12] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[13] ^ dl) ^ dl] = ((aP[13] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[12] ^ dl) ^ dl] = ((aP[11] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[10] ^ dl) ^ dl] = ((aP[9] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[8] ^ dl) ^ dl] = ((aP[7] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[6] ^ dl) ^ dl] = ((aP[5] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[4] ^ dl) ^ dl] = ((aP[3] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[2] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[14] ^ dl) ^ dl] = ((aP[15] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[16] ^ dl) ^ dl] = ((aP[17] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[18] ^ dl) ^ dl] = ((aP[19] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[20] ^ dl) ^ dl] = ((aP[21] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[22] ^ dl) ^ dl] = ((aP[23] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[24] ^ dl) ^ dl] = ((aP[24] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[23] ^ dl) ^ dl] = ((aP[22] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[21] ^ dl) ^ dl] = ((aP[20] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[19] ^ dl) ^ dl] = ((aP[18] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[17] ^ dl) ^ dl] = ((aP[16] ^ dl) ^ dl) == true ? 1 : 0;
        bArr[(aP[15] ^ dl) ^ dl] = ((aP[14] ^ dl) ^ dl) == true ? 1 : 0;
        this.f143a = bArr;
        byte[] bArr2 = new byte[(aP[1] ^ dl) ^ dl];
        bArr2[(aP[0] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[3] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[5] ^ dl) ^ dl] = ((aP[5] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[7] ^ dl) ^ dl] = ((aP[3] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[9] ^ dl) ^ dl] = ((aP[3] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[11] ^ dl) ^ dl] = ((aP[5] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[13] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[12] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[10] ^ dl) ^ dl] = ((aP[5] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[8] ^ dl) ^ dl] = ((aP[3] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[6] ^ dl) ^ dl] = ((aP[3] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[4] ^ dl) ^ dl] = ((aP[5] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[2] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[14] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[16] ^ dl) ^ dl] = ((aP[5] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[18] ^ dl) ^ dl] = ((aP[3] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[20] ^ dl) ^ dl] = ((aP[3] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[22] ^ dl) ^ dl] = ((aP[5] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[24] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[23] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[21] ^ dl) ^ dl] = ((aP[5] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[19] ^ dl) ^ dl] = ((aP[3] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[17] ^ dl) ^ dl] = ((aP[3] ^ dl) ^ dl) == true ? 1 : 0;
        bArr2[(aP[15] ^ dl) ^ dl] = ((aP[5] ^ dl) ^ dl) == true ? 1 : 0;
        this.c = bArr2;
        byte[] bArr3 = new byte[(aP[1] ^ dl) ^ dl];
        bArr3[(aP[0] ^ dl) ^ dl] = ((aP[5] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[3] ^ dl) ^ dl] = ((aP[5] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[5] ^ dl) ^ dl] = ((aP[7] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[7] ^ dl) ^ dl] = ((aP[7] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[9] ^ dl) ^ dl] = ((aP[7] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[11] ^ dl) ^ dl] = ((aP[9] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[13] ^ dl) ^ dl] = ((aP[11] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[12] ^ dl) ^ dl] = ((aP[11] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[10] ^ dl) ^ dl] = ((aP[11] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[8] ^ dl) ^ dl] = ((aP[11] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[6] ^ dl) ^ dl] = ((aP[11] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[4] ^ dl) ^ dl] = ((aP[3] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[2] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[14] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[16] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[18] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[20] ^ dl) ^ dl] = ((aP[0] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[22] ^ dl) ^ dl] = ((aP[12] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[24] ^ dl) ^ dl] = ((aP[13] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[23] ^ dl) ^ dl] = ((aP[13] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[21] ^ dl) ^ dl] = ((aP[13] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[19] ^ dl) ^ dl] = ((aP[13] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[17] ^ dl) ^ dl] = ((aP[13] ^ dl) ^ dl) == true ? 1 : 0;
        bArr3[(aP[15] ^ dl) ^ dl] = ((aP[5] ^ dl) ^ dl) == true ? 1 : 0;
        this.b = bArr3;
    }
}
