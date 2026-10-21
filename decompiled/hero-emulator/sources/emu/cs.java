package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cs.class */
public final class cs {
    public /* synthetic */ String e;
    public /* synthetic */ int h;
    public /* synthetic */ int a;
    public /* synthetic */ int c;
    public /* synthetic */ int b;
    public /* synthetic */ String f;
    public /* synthetic */ long d;
    public /* synthetic */ cs i;
    public /* synthetic */ String g;

    public final void a(long llIIIlIIlllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.b = ((cK968.K[11] + 249) ^ 885) - 790947330;
        this.d = llIIIlIIlllIlll;
        this.h = (cK968.K[4] ^ 1243795481) & (this.b + ((int) llIIIlIIlllIlll));
    }

    public final void a(double llIIIlIIllIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.b = ((cK968.K[11] + 249) ^ 885) - 790947329;
        this.d = Double.doubleToRawLongBits(llIIIlIIllIlIll);
        this.h = (cK968.K[4] ^ 1243795481) & (this.b + ((int) llIIIlIIllIlIll));
    }

    public cs(int llIIIlIlIIIIlIl, cs llIIIlIlIIIIlII) {
        this.a = llIIIlIlIIIIlIl;
        this.b = llIIIlIlIIIIlII.b;
        this.c = llIIIlIlIIIIlII.c;
        this.d = llIIIlIlIIIIlII.d;
        this.e = llIIIlIlIIIIlII.e;
        this.f = llIIIlIlIIIIlII.f;
        this.g = llIIIlIlIIIIlII.g;
        this.h = llIIIlIlIIIIlII.h;
    }

    public final void a(int llIIIlIIllIIIlI, String llIIIlIIllIIIIl, String llIIIlIIllIIIII, String llIIIlIIlIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.b = llIIIlIIllIIIlI;
        this.e = llIIIlIIllIIIIl;
        this.f = llIIIlIIllIIIII;
        this.g = llIIIlIIlIlllll;
        switch (llIIIlIIllIIIlI) {
            case 1:
            case 7:
            case 8:
            case 13:
                this.h = (((cK968.K[11] + 249) ^ 885) - (-1356536312)) & (llIIIlIIllIIIlI + llIIIlIIllIIIIl.hashCode());
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 10:
            case 11:
            default:
                this.h = (cK968.K[4] ^ 1243795481) & (llIIIlIIllIIIlI + (llIIIlIIllIIIIl.hashCode() * llIIIlIIllIIIII.hashCode() * llIIIlIIlIlllll.hashCode()));
                return;
            case 12:
                this.h = (((cK968.K[4] + 520) ^ 94) - (-1243795023)) & (llIIIlIIllIIIlI + (llIIIlIIllIIIIl.hashCode() * llIIIlIIllIIIII.hashCode()));
                return;
        }
    }

    public cs() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v44, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v47, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v52, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v57, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v74, types: [boolean, int] */
    public final boolean a(cs llIIIlIIlIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIIlIIlIlIllI.b != this.b) {
            return (-1518186691) + cK968.K[9];
        }
        switch (this.b) {
            case 1:
            case 7:
            case 8:
            case 13:
                return llIIIlIIlIlIllI.e.equals(this.e);
            case 2:
            case 9:
            case 10:
            case 11:
            default:
                return (llIIIlIIlIlIllI.e.equals(this.e) && llIIIlIIlIlIllI.f.equals(this.f) && llIIIlIIlIlIllI.g.equals(this.g)) ? ((cK968.K[11] + 249) ^ 885) - 790947334 : cK968.K[4] ^ 903688166;
            case 3:
            case 4:
                return llIIIlIIlIlIllI.c == this.c ? ((cK968.K[4] + 520) ^ 94) - 903688623 : cK968.K[14] - 586648940;
            case 5:
            case 6:
            case 15:
                return llIIIlIIlIlIllI.d == this.d ? cK968.K[5] - 1168746790 : cK968.K[4] - 903688166;
            case 12:
                return (llIIIlIIlIlIllI.e.equals(this.e) && llIIIlIIlIlIllI.f.equals(this.f)) ? cK968.K[7] ^ 249687420 : ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
            case 14:
                if (llIIIlIIlIlIllI.c != this.c || !llIIIlIIlIlIllI.e.equals(this.e)) {
                    return ((cK968.K[6] + 388) ^ 247) - 368122287;
                }
                ?? r0 = ((cK968.K[6] + 244) ^ 242) - 368121913;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
                return r0;
        }
    }

    public final void a(float llIIIlIIlllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.b = ((cK968.K[11] + 249) ^ 885) - 790947331;
        this.c = Float.floatToRawIntBits(llIIIlIIlllIIIl);
        this.h = (cK968.K[4] ^ 1243795481) & (this.b + ((int) llIIIlIIlllIIIl));
    }

    public final void a(int llIIIlIIlllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.b = ((cK968.K[11] + 249) ^ 885) - 790947332;
        this.c = llIIIlIIlllllIl;
        this.h = (cK968.K[4] ^ 1243795481) & (this.b + llIIIlIIlllllIl);
    }
}
