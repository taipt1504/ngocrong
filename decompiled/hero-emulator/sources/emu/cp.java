package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cp.class */
public final class cp implements co {
    public /* synthetic */ ch j;
    public /* synthetic */ cg h;
    public /* synthetic */ int f;
    public /* synthetic */ int g;
    public final /* synthetic */ int d;
    public final /* synthetic */ int c;
    public final /* synthetic */ int e;
    public final /* synthetic */ cm b;
    public /* synthetic */ cp a;
    public /* synthetic */ cg i;
    private static short[] fD = new short[93];

    /* JADX WARN: Multi-variable type inference failed */
    @Override // emu.co
    public final AnnotationVisitor a(String lIIlIIllllIIlll, boolean lIIlIIllllIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ci lIIlIIllllIIlIl = new ci();
        lIIlIIllllIIlIl.b(this.b.a(lIIlIIllllIIlll)).b(((cK968.K[11] + 249) ^ 885) - 790947335);
        cg lIIlIIllllIIlII = new cg(this.b, cK968.K[4] ^ 903688167, lIIlIIllllIIlIl, lIIlIIllllIIlIl, ((cK968.K[4] + 520) ^ 94) - 903688622);
        if (lIIlIIllllIIllI) {
            lIIlIIllllIIlII.a = this.h;
            this.h = lIIlIIllllIIlII;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIIlIIllllIIlII.a = this.i;
            this.i = lIIlIIllllIIlII;
        }
        return lIIlIIllllIIlII;
    }

    public final void a(ci lIIlIIlllIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lIIlIIlllIIlllI.b(this.c).b(this.d).b(this.e);
        int lIIlIIlllIIllIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if (this.g != 0) {
            lIIlIIlllIIllIl++;
        }
        if ((this.c & (cK968.K[4] ^ 903692262)) != 0 && (this.b.b & (((cK968.K[4] + 520) ^ 94) - 903623089)) < cK968.K[14] - 586648891) {
            lIIlIIlllIIllIl++;
        }
        if ((this.c & (cK968.K[5] - 1168615719)) != 0) {
            lIIlIIlllIIllIl++;
        }
        if (this.f != 0) {
            lIIlIIlllIIllIl++;
        }
        if (this.h != null) {
            lIIlIIlllIIllIl++;
        }
        if (this.i != null) {
            lIIlIIlllIIllIl++;
        }
        if (this.j != null) {
            lIIlIIlllIIllIl += this.j.a();
        }
        lIIlIIlllIIlllI.b(lIIlIIlllIIllIl);
        if (this.g != 0) {
            lIIlIIlllIIlllI.b(this.b.a(mS(cK968.K[4] - 903688166, cK968.K[7] ^ 249687408, ((cK968.K[12] ^ 401) + 864) ^ 1055457272)));
            lIIlIIlllIIlllI.c(((cK968.K[6] + 244) ^ 242) - 368121912).b(this.g);
        }
        if ((this.c & (((cK968.K[6] + 388) ^ 247) - 368118191)) != 0 && (this.b.b & ((-1518121156) + cK968.K[9])) < (cK968.K[3] ^ 954838640)) {
            lIIlIIlllIIlllI.b(this.b.a(mS(cK968.K[13] - 570463762, ((cK968.K[2] + 714) ^ 165) - 1318589262, cK968.K[12] ^ 1055457202))).c(cK968.K[9] - 1518186691);
        }
        if ((this.c & (((cK968.K[9] ^ 808) + 936) ^ 1518319507)) != 0) {
            lIIlIIlllIIlllI.b(this.b.a(mS(((cK968.K[0] + 194) ^ 441) - 1240755535, (-570463765) + cK968.K[13], cK968.K[6] ^ 368164024))).c(((cK968.K[15] ^ 262) + 4) ^ 503729719);
        }
        if (this.f != 0) {
            lIIlIIlllIIlllI.b(this.b.a(mS(((cK968.K[7] ^ 553) + 602) ^ 249688462, ((cK968.K[15] ^ 799) + 720) ^ 503729907, ((cK968.K[10] ^ 391) + 502) ^ 221344630)));
            lIIlIIlllIIlllI.c(((cK968.K[5] ^ 574) + 734) ^ 1168748021).b(this.f);
        }
        if (this.h != null) {
            lIIlIIlllIIlllI.b(this.b.a(mS(cK968.K[7] ^ 249687380, ((cK968.K[7] + 201) ^ 595) - 249687036, cK968.K[13] - 570418903)));
            this.h.a(lIIlIIlllIIlllI);
        }
        if (this.i != null) {
            lIIlIIlllIIlllI.b(this.b.a(mS(((cK968.K[2] + 110) ^ 745) - 1318589245, ((cK968.K[7] ^ 748) + 697) ^ 249688657, cK968.K[3] ^ 954797386)));
            this.i.a(lIIlIIlllIIlllI);
        }
        if (this.j != null) {
            this.j.a(this.b, (byte[]) null, ((cK968.K[2] + 230) ^ 977) - 1318588895, ((cK968.K[7] + 871) ^ 141) - 249688170, ((cK968.K[10] ^ 984) + 912) ^ (-221372969), lIIlIIlllIIlllI);
        }
    }

    static {
        mS_i0(fD);
    }

    public final int a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIlIIlllIlIlIl = ((cK968.K[11] + 249) ^ 885) - 790947327;
        if (this.g != 0) {
            this.b.a(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688611, cK968.K[14] - 586605813));
            lIIlIIlllIlIlIl += 8;
        }
        if ((this.c & (cK968.K[5] - 1168742695)) != 0 && (this.b.b & (cK968.K[4] - 903622631)) < (cK968.K[7] ^ 249687372)) {
            this.b.a(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414146, ((cK968.K[6] + 244) ^ 242) - 368121905, ((cK968.K[6] + 388) ^ 247) - 368078755));
            lIIlIIlllIlIlIl += 6;
        }
        if ((this.c & ((-1518055619) + cK968.K[9])) != 0) {
            this.b.a(mS(cK968.K[3] ^ 954838615, cK968.K[13] - 570463765, ((cK968.K[2] + 714) ^ 165) - 1318545387));
            lIIlIIlllIlIlIl += 6;
        }
        if (this.f != 0) {
            this.b.a(mS(cK968.K[12] ^ 1055413662, cK968.K[9] - 1518186682, ((cK968.K[9] ^ 808) + 936) ^ 1518148184));
            lIIlIIlllIlIlIl += 8;
        }
        if (this.h != null) {
            this.b.a(mS(((cK968.K[0] + 194) ^ 441) - 1240755516, (-570463750) + cK968.K[13], cK968.K[6] ^ 368162972));
            lIIlIIlllIlIlIl += (((cK968.K[15] ^ 262) + 4) ^ 503729727) + this.h.b();
        }
        if (this.i != null) {
            this.b.a(mS(((cK968.K[7] ^ 553) + 602) ^ 249688556, ((cK968.K[15] ^ 799) + 720) ^ 503729889, ((cK968.K[10] ^ 391) + 502) ^ 221347254));
            lIIlIIlllIlIlIl += (((cK968.K[5] ^ 574) + 734) ^ 1168748031) + this.i.b();
        }
        if (this.j != null) {
            lIIlIIlllIlIlIl += this.j.a(this.b, (byte[]) null, cK968.K[7] ^ 249687421, ((cK968.K[7] + 201) ^ 595) - 249687062, cK968.K[13] - 570463776);
        }
        return lIIlIIlllIlIlIl;
    }

    @Override // emu.co
    public final void a(ch lIIlIIlllIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lIIlIIlllIllIll.b = this.j;
            this.j = lIIlIIlllIllIll;
        }
    }

    public cp(cm lIIlIIllllllIlI, int lIIlIIllllllIIl, String lIIlIIllllllIII, String lIIlIIlllllIlll, String lIIlIIllllIllll, Object lIIlIIlllllIlIl) {
        if (lIIlIIllllllIlI.g == null) {
            lIIlIIllllllIlI.g = this;
        } else {
            lIIlIIllllllIlI.h.a = this;
        }
        lIIlIIllllllIlI.h = this;
        this.b = lIIlIIllllllIlI;
        this.c = lIIlIIllllllIIl;
        this.d = lIIlIIllllllIlI.a(lIIlIIllllllIII);
        this.e = lIIlIIllllllIlI.a(lIIlIIlllllIlll);
        if (lIIlIIllllIllll != null) {
            this.f = lIIlIIllllllIlI.a(lIIlIIllllIllll);
        }
        if (lIIlIIlllllIlIl != null) {
            this.g = lIIlIIllllllIlI.a(lIIlIIlllllIlIl).a;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 30241;
        sArr[1] = -27542;
        sArr[2] = -25111;
        sArr[3] = 12382;
        sArr[4] = 3183;
        sArr[5] = -24509;
        sArr[6] = 24130;
        sArr[7] = -13699;
        sArr[8] = 24170;
        sArr[9] = 24790;
        sArr[10] = 3006;
        sArr[11] = 661;
        sArr[12] = -30699;
        sArr[13] = 482;
        sArr[14] = -3770;
        sArr[15] = -28862;
        sArr[16] = 15959;
        sArr[17] = 23681;
        sArr[18] = 22048;
        sArr[19] = -26507;
        sArr[20] = 21638;
        sArr[21] = 18;
        sArr[22] = -6681;
        sArr[23] = -26047;
        sArr[24] = 18071;
        sArr[25] = -16126;
        sArr[26] = 27626;
        sArr[27] = -5503;
        sArr[28] = -12259;
        sArr[29] = 29228;
        sArr[30] = 26891;
        sArr[31] = -26837;
        sArr[32] = 5644;
        sArr[33] = 17539;
        sArr[34] = 13844;
        sArr[35] = 14375;
        sArr[36] = 1090;
        sArr[37] = -22406;
        sArr[38] = 9751;
        sArr[39] = 23160;
        sArr[40] = -22954;
        sArr[41] = -14082;
        sArr[42] = -27745;
        sArr[43] = -30090;
        sArr[44] = 32762;
        sArr[45] = -28159;
        sArr[46] = 4440;
        sArr[47] = -26552;
        sArr[48] = 28478;
        sArr[49] = 5275;
        sArr[50] = 9493;
        sArr[51] = -20212;
        sArr[52] = -13025;
        sArr[53] = -18173;
        sArr[54] = 21884;
        sArr[55] = 13116;
        sArr[56] = 12035;
        sArr[57] = -22516;
        sArr[58] = -15504;
        sArr[59] = -9531;
        sArr[60] = 22345;
        sArr[61] = -1678;
        sArr[62] = -19929;
        sArr[63] = 18499;
        sArr[64] = 12110;
        sArr[65] = 17544;
        sArr[66] = -29293;
        sArr[67] = -3979;
        sArr[68] = 3200;
        sArr[69] = -10120;
        sArr[70] = -10795;
        sArr[71] = -19786;
        sArr[72] = -26996;
        sArr[73] = 28918;
        sArr[74] = 27593;
        sArr[75] = 27150;
        sArr[76] = -18522;
        sArr[77] = 25015;
        sArr[78] = -11905;
        sArr[79] = 20383;
        sArr[80] = 24212;
        sArr[81] = -27494;
        sArr[82] = -27220;
        sArr[83] = -22426;
        sArr[84] = -29585;
        sArr[85] = -32633;
        sArr[86] = -16950;
        sArr[87] = 21125;
        sArr[88] = -24997;
        sArr[89] = -3834;
        sArr[90] = -7226;
        sArr[91] = 10781;
        sArr[92] = -6215;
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
