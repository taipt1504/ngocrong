package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ch.class */
public class ch {
    public /* synthetic */ ch b;
    public final /* synthetic */ String a;
    public /* synthetic */ byte[] c;

    public final void a(cm lllIlIIlIIllI, byte[] bArr, int i, int i2, int i3, ci lllIlIIlIIIIl) {
        int i4 = cK968.K[0];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ch lllIlIIlIlIII = this;
        while (lllIlIIlIlIII != null) {
            ci lllIlIIlIlIIl = lllIlIIlIlIII.b();
            lllIlIIlIIIIl.b(lllIlIIlIIllI.a(lllIlIIlIlIII.a)).c(lllIlIIlIlIIl.b);
            lllIlIIlIIIIl.a(lllIlIIlIlIIl.a, ((cK968.K[11] + 249) ^ 885) - 790947335, lllIlIIlIlIIl.b);
            lllIlIIlIlIII = lllIlIIlIlIII.b;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public ci b() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ci ciVar = new ci();
        ciVar.a = this.c;
        ciVar.b = this.c.length;
        return ciVar;
    }

    public ch(String lllIlIlIllllI) {
        this.a = lllIlIlIllllI;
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
        int lllIlIlIIIIIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        ch lllIlIlIIIIll = this;
        while (lllIlIlIIIIll != null) {
            lllIlIlIIIIIl++;
            lllIlIlIIIIll = lllIlIlIIIIll.b;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lllIlIlIIIIIl;
    }

    public final int a(cm lllIlIIlllIII, byte[] bArr, int i, int i2, int i3) {
        int i4 = cK968.K[0];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ch lllIlIIllIIll = this;
        int lllIlIIllIllI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lllIlIIllIIll != null) {
            lllIlIIlllIII.a(lllIlIIllIIll.a);
            lllIlIIllIllI += lllIlIIllIIll.b().b + (cK968.K[4] ^ 903688160);
            lllIlIIllIIll = lllIlIIllIIll.b;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lllIlIIllIllI;
    }

    public final ch a(ck lllIlIlIlIlIl, int lllIlIlIlIlII, int lllIlIlIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ch chVar = new ch(this.a);
        chVar.c = new byte[lllIlIlIlIIll];
        System.arraycopy(lllIlIlIlIlIl.a, lllIlIlIlIlII, chVar.c, ((cK968.K[11] + 249) ^ 885) - 790947335, lllIlIlIlIIll);
        return chVar;
    }
}
