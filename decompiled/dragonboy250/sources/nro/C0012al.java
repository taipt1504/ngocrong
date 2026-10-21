package nro;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: nro.al, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/al.class */
public final class C0012al extends aB implements InterfaceC0076cv {
    public static int dS;
    public static int dq;
    public static String T;
    public static int dJ;
    public static boolean bn;
    public static byte[] d;
    public C0063ci p;
    private static int[] bg;

    /* JADX INFO: renamed from: bg, reason: collision with other field name */
    public static boolean f157bg;
    public static boolean bo;
    public static byte M;
    public static String[] m;
    public static byte[] e;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public static short[] f158d;
    public static C0063ci q;
    public static int dM;
    public static int dP;
    public static String U;
    public static String V;
    public static int dT;
    public static String[] n;
    public static String W;
    public static String X;
    public static boolean bp;
    public static String Y;
    public static String Z;
    public static boolean be;
    public static String aa;
    public static String ab;
    public static int dU;
    public static C0059ce[] a;
    public static boolean bm;
    public static boolean bk;
    public static final int dV;
    public static String ac;
    public static byte[] f;
    public static boolean aC;
    public static byte[] g;

    /* JADX INFO: renamed from: Y, reason: collision with other field name */
    public static long f159Y;
    public int df;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public C0063ci[] f160a;
    public static String ad;

    public void cs() {
        C0007ag.k(new StringBuffer().append(Y.b("\u0004\u001a\u000f\u0003H6\u0011\u001d\r\u0010\u0000ZH")).append(bm).append(Y.b("H\u0006\u000b\u000b\r\u0006\u0006RH")).append(dU).toString());
        if (bm) {
            this.y = new C0063ci("", this, this.f160a[dU].bD, (Object) null);
        } else {
            this.y = q;
        }
    }

    public static void cj() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(aM.f61Z);
            dataOutputStream.writeByte(m.length);
            for (int i = (bg[0] ^ dV) ^ dV; i < m.length; i++) {
                dataOutputStream.writeUTF(m[i]);
                dataOutputStream.writeUTF(n[i]);
                dataOutputStream.writeShort(f158d[i]);
                dataOutputStream.writeByte(f[i]);
                try {
                    dataOutputStream.writeByte(e[i]);
                } catch (Exception e2) {
                    dataOutputStream.writeByte((bg[0] ^ dV) ^ dV);
                }
                try {
                    dataOutputStream.writeByte(g[i]);
                } catch (Exception e3) {
                    dataOutputStream.writeByte((bg[0] ^ dV) ^ dV);
                }
            }
            dataOutputStream.writeByte(M);
            C0008ah.a(Z, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            C0021au.cf();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public static void A(aA aAVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void bZ() {
        if (C0081d.f436d) {
            C0083f.t();
        }
        if (aC) {
            int i = dT + ((bg[6] ^ dV) ^ dV);
            dT = i;
            if (i == ((bg[21] ^ dV) ^ dV)) {
                C0073cs.f347a.dv();
                aC = (bg[0] ^ dV) ^ dV;
            }
            if (dT == ((bg[2] ^ dV) ^ dV)) {
                if (C0073cs.f343a == null) {
                    C0073cs.f343a = new cK();
                }
                C0073cs.f343a.hT();
                C0014an.a().dI();
                aC = (bg[0] ^ dV) ^ dV;
            }
        }
        for (int i2 = (bg[0] ^ dV) ^ dV; i2 < this.f160a.length; i2++) {
            if (i2 == dU) {
                this.f160a[i2].bd = (bg[6] ^ dV) ^ dV;
            } else {
                this.f160a[i2].bd = (bg[0] ^ dV) ^ dV;
            }
        }
        C0075cu.iR += (bg[6] ^ dV) ^ dV;
        if (!bm && (be || dP == ((bg[2] ^ dV) ^ dV))) {
            q = null;
        }
        super.bZ();
        if (!C0059ce.aU && bm && bp && C0073cs.f361a == this) {
            if (!C0015ao.a().i()) {
                if (bQ.a() <= f159Y) {
                    return;
                }
                a(dq, (bg[6] ^ dV) ^ dV);
                C0015ao.a().dZ();
                cP();
            }
            f159Y = bQ.a() + 5000;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void dv() {
        C0015ao.a().dZ();
        hero69.Q = n[dq];
        hero69.bH = f158d[dq];
        C0008ah.a(Y, dq);
        if (f[dq] != aM.f61Z) {
            aM.a(f[dq]);
        }
        cK.ag = m[dq];
        co();
        bm = (bg[6] ^ dV) ^ dV;
        dS = (bg[1] ^ dV) ^ dV;
        bp = (bg[6] ^ dV) ^ dV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void dw() {
        C0075cu.iW = (bg[0] ^ dV) ^ dV;
        C0075cu.iR = (bg[0] ^ dV) ^ dV;
        co();
        bk = (bg[0] ^ dV) ^ dV;
        C0073cs.f343a = null;
        String strD = C0008ah.d(C0008ah.Q);
        if (((strD == null || strD == "") ? (bg[1] ^ dV) ^ dV : Integer.parseInt(strD)) > 0) {
            bm = (bg[6] ^ dV) ^ dV;
            C0073cs.l((bg[0] ^ dV) ^ dV);
        }
        be = (bg[6] ^ dV) ^ dV;
        this.f160a[((bg[16] ^ dV) ^ dV) + this.df].f326a = new StringBuffer().append(aM.cd).append(Y.b("RU")).append(m[dq]).toString();
        this.y = new C0063ci("", this, this.f160a[dU].bD, (Object) null);
        this.f160a[((bg[6] ^ dV) ^ dV) + this.df].f326a = aM.cg;
        if (this.f160a.length == ((bg[9] ^ dV) ^ dV) + this.df) {
            this.f160a[((bg[12] ^ dV) ^ dV) + this.df].f326a = aM.fe;
        }
        super.cv();
    }

    public static void l(String str) {
        String[] strArrA = C0007ag.a(str.trim(), Y.b("D"), (bg[0] ^ dV) ^ dV);
        C0007ag.k(new StringBuffer().append(Y.b("VKPG\u000f\u0000\u0006<\r\u0007\u0018\u0002\u001a)\u001b\u001c\u001cHN")).append(str).toString());
        aM.a(Byte.parseByte(strArrA[strArrA.length - ((bg[16] ^ dV) ^ dV)]));
        m = new String[strArrA.length - ((bg[16] ^ dV) ^ dV)];
        n = new String[strArrA.length - ((bg[16] ^ dV) ^ dV)];
        f158d = new short[strArrA.length - ((bg[16] ^ dV) ^ dV)];
        f = new byte[strArrA.length - ((bg[16] ^ dV) ^ dV)];
        e = new byte[strArrA.length - ((bg[16] ^ dV) ^ dV)];
        g = new byte[strArrA.length - ((bg[16] ^ dV) ^ dV)];
        for (int i = (bg[0] ^ dV) ^ dV; i < strArrA.length - ((bg[16] ^ dV) ^ dV); i++) {
            String[] strArrA2 = C0007ag.a(strArrA[i].trim(), Y.b("R"), (bg[0] ^ dV) ^ dV);
            m[i] = strArrA2[(bg[0] ^ dV) ^ dV];
            n[i] = strArrA2[(bg[6] ^ dV) ^ dV];
            f158d[i] = Short.parseShort(strArrA2[(bg[16] ^ dV) ^ dV]);
            f[i] = Byte.parseByte(strArrA2[(bg[12] ^ dV) ^ dV].trim());
            try {
                e[i] = Byte.parseByte(strArrA2[(bg[9] ^ dV) ^ dV].trim());
            } catch (Exception e2) {
                e[i] = ((bg[0] ^ dV) ^ dV) == true ? 1 : 0;
            }
            try {
                g[i] = Byte.parseByte(strArrA2[(bg[18] ^ dV) ^ dV].trim());
            } catch (Exception e3) {
                g[i] = ((bg[0] ^ dV) ^ dV) == true ? 1 : 0;
            }
        }
        M = Byte.parseByte(strArrA[strArrA.length - ((bg[6] ^ dV) ^ dV)]);
        C0007ag.k(new StringBuffer().append(Y.b("VKPG\u000f\u0000\u0006<\r\u0007\u0018\u0002\u001a)\u001b\u001c\u001cHN\u0014\r\u0017\u0004\n\u001a%\u001c\u000e\u0007\u0017\u001b\u001b\u0011ON")).append((int) M).toString());
        cj();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void dx() {
        C0075cu.iR = (bg[0] ^ dV) ^ dV;
        C0075cu.iW = (bg[0] ^ dV) ^ dV;
        co();
        bm = (bg[0] ^ dV) ^ dV;
        dP = (bg[0] ^ dV) ^ dV;
        be = (bg[0] ^ dV) ^ dV;
        bn = (bg[0] ^ dV) ^ dV;
        dM = (bg[0] ^ dV) ^ dV;
        C0059ce.aU = (bg[0] ^ dV) ^ dV;
        if (!bm) {
            C0063ci c0063ci = new C0063ci(aM.bG, this, (bg[16] ^ dV) ^ dV, (Object) null);
            q = c0063ci;
            c0063ci.bd = (bg[6] ^ dV) ^ dV;
            q.dm = (C0073cs.cl / ((bg[16] ^ dV) ^ dV)) - (aB.cw / ((bg[16] ^ dV) ^ dV));
            q.dn = C0073cs.dA + ((bg[22] ^ dV) ^ dV);
            if (q.dn > C0073cs.dj - ((bg[36] ^ dV) ^ dV)) {
                q.dn = C0073cs.dj - ((bg[36] ^ dV) ^ dV);
            }
        }
        if (!C0073cs.cS) {
            dU = (bg[0] ^ dV) ^ dV;
            cs();
        }
        super.cv();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void cv() {
        C0047bt.cv();
        C0075cu.iW = (bg[0] ^ dV) ^ dV;
        C0075cu.iR = (bg[0] ^ dV) ^ dV;
        co();
        bk = (bg[0] ^ dV) ^ dV;
        C0073cs.f343a = null;
        String strD = C0008ah.d(C0008ah.Q);
        if (((strD == null || strD == "") ? (bg[1] ^ dV) ^ dV : Integer.parseInt(strD)) > 0) {
            bm = (bg[6] ^ dV) ^ dV;
            C0073cs.l((bg[0] ^ dV) ^ dV);
        }
        be = (bg[6] ^ dV) ^ dV;
        this.f160a[((bg[16] ^ dV) ^ dV) + this.df].f326a = new StringBuffer().append(aM.cd).append(Y.b("RU")).append(m[dq]).toString();
        this.y = new C0063ci("", this, this.f160a[dU].bD, (Object) null);
        this.f160a[((bg[6] ^ dV) ^ dV) + this.df].f326a = aM.cg;
        if (this.f160a.length == ((bg[9] ^ dV) ^ dV) + this.df) {
            this.f160a[((bg[12] ^ dV) ^ dV) + this.df].f326a = aM.fe;
        }
        C0059ce.aU = (bg[0] ^ dV) ^ dV;
        bQ.Z();
        super.cv();
    }

    @Override // nro.aB
    public final void dj() {
        if (C0073cs.cS) {
            if (this.p != null && this.p.E()) {
                this.p.gW();
            }
            if (!bm) {
                if (q != null && q.E()) {
                    q.gW();
                }
                super.dj();
                return;
            }
            int length = this.f160a.length;
            for (int i = (bg[0] ^ dV) ^ dV; i < length; i++) {
                if (this.f160a[i] != null && this.f160a[i].E()) {
                    this.f160a[i].gW();
                }
            }
        } else {
            if (bQ.bB == ((bg[6] ^ dV) ^ dV) && C0073cs.e[(bg[4] ^ dV) ^ dV]) {
                C0073cs.e[(bg[4] ^ dV) ^ dV] = ((bg[0] ^ dV) ^ dV) == true ? 1 : 0;
                this.p.gW();
            }
            if (bm) {
                if (C0073cs.e[(bg[8] ^ dV) ^ dV]) {
                    int length2 = this.f160a.length - ((bg[6] ^ dV) ^ dV);
                    C0073cs.e[(bg[8] ^ dV) ^ dV] = ((bg[0] ^ dV) ^ dV) == true ? 1 : 0;
                    int i2 = dU + ((bg[6] ^ dV) ^ dV);
                    dU = i2;
                    if (i2 > length2) {
                        dU = (bg[0] ^ dV) ^ dV;
                    }
                    cs();
                }
                if (C0073cs.e[(bg[16] ^ dV) ^ dV]) {
                    int length3 = this.f160a.length - ((bg[6] ^ dV) ^ dV);
                    C0073cs.e[(bg[16] ^ dV) ^ dV] = ((bg[0] ^ dV) ^ dV) == true ? 1 : 0;
                    int i3 = dU - ((bg[6] ^ dV) ^ dV);
                    dU = i3;
                    if (i3 < 0) {
                        dU = length3;
                    }
                    cs();
                }
            }
        }
        super.dj();
    }

    public static void a(int i, boolean z) {
        dq = i;
        if (z) {
            C0008ah.a(Y, dq);
            C0007ag.j(new StringBuffer().append(Y.b("ZKPY\u001b\u0004\u0004\n:8=.\u0006\u0011HOH'#47\u0016\u0004\u001c\r\u0019\u000b\u0004\u001cEORH")).append(dq).toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void dy() {
        if (C0073cs.f347a == null) {
            C0073cs.f347a = new C0012al();
        }
        dM = (bg[0] ^ dV) ^ dV;
        dP = (bg[0] ^ dV) ^ dV;
        f157bg = (bg[6] ^ dV) ^ dV;
        C0073cs.f347a.dx();
        bn = (bg[0] ^ dV) ^ dV;
        q.bd = (bg[6] ^ dV) ^ dV;
        this.y = new C0063ci("", this, (bg[16] ^ dV) ^ dV, (Object) null);
    }

    public static void cP() {
        hero69.Q = n[dq];
        hero69.bH = f158d[dq];
        aM.a(f[dq]);
        cK.ag = m[dq];
        C0073cs.cv();
    }

    @Override // nro.aB
    public final void C(aA aAVar) {
        if (bm) {
            C0073cs.n(aAVar);
        } else {
            aAVar.U((bg[0] ^ dV) ^ dV);
            aAVar.c((bg[0] ^ dV) ^ dV, (bg[0] ^ dV) ^ dV, C0073cs.cl, C0073cs.dj);
        }
        C0026az.d.b(aAVar, new StringBuffer().append(Y.b("\u001eG@RFUZ")).append(aA.bH).append(Y.b("A")).toString(), C0073cs.cl - ((bg[16] ^ dV) ^ dV), (bg[17] ^ dV) ^ dV, (bg[6] ^ dV) ^ dV, C0026az.A);
        try {
            if (dS == 0) {
                new StringBuffer(String.valueOf("")).append(m[dq]).append(Y.b("H\u0011\u0007\u0014\u000b\n\u001c\u0001\r\u0016\u001a")).toString();
            } else {
                new StringBuffer(String.valueOf("")).append(m[dq]).append(Y.b("H\u0016\u0001\t\u0006\u0000\u0011\u001b\r\u0011")).toString();
            }
        } catch (Exception e2) {
        }
        if ((!bn || bm) && bQ.bB == ((bg[6] ^ dV) ^ dV) && !C0073cs.cS) {
            C0026az.d.b(aAVar, ac, C0073cs.cl - ((bg[16] ^ dV) ^ dV), C0073cs.dj - ((bg[10] ^ dV) ^ dV), (bg[6] ^ dV) ^ dV, C0026az.A);
        } else {
            C0026az.d.b(aAVar, ac, C0073cs.cl - ((bg[16] ^ dV) ^ dV), (bg[16] ^ dV) ^ dV, (bg[6] ^ dV) ^ dV, C0026az.A);
        }
        if (!bm) {
            if (be) {
                return;
            }
            aAVar.a(cK.bb, C0073cs.df, C0073cs.dA - ((bg[19] ^ dV) ^ dV), (bg[12] ^ dV) ^ dV);
            if (!bn) {
                C0026az.u.b(aAVar, aM.dn, C0073cs.df, C0073cs.dA + ((bg[20] ^ dV) ^ dV), (bg[16] ^ dV) ^ dV);
                if (q != null) {
                    q.ae(aAVar);
                    return;
                }
                return;
            }
            if (q != null) {
                q.ae(aAVar);
            }
            aAVar.e((bg[0] ^ dV) ^ dV, (bg[0] ^ dV) ^ dV, C0073cs.cl, C0073cs.dj);
            C0026az.u.b(aAVar, new StringBuffer().append(aM.bK).append(dP).append(Y.b("M")).toString(), C0073cs.cl / ((bg[16] ^ dV) ^ dV), C0073cs.dA + ((bg[20] ^ dV) ^ dV), (bg[16] ^ dV) ^ dV);
            C0075cu.a(C0075cu.f400aI, C0075cu.f401aJ, C0075cu.ao, (C0073cs.cl / ((bg[16] ^ dV) ^ dV)) - ((bg[21] ^ dV) ^ dV), C0073cs.dA + ((bg[22] ^ dV) ^ dV), (bg[2] ^ dV) ^ dV, 100.0f, aAVar);
            C0075cu.a(C0075cu.f395aE, C0075cu.f390aB, C0075cu.f370Z, (C0073cs.cl / ((bg[16] ^ dV) ^ dV)) - ((bg[21] ^ dV) ^ dV), C0073cs.dA + ((bg[22] ^ dV) ^ dV), (bg[2] ^ dV) ^ dV, dP, aAVar);
            return;
        }
        int length = (C0073cs.dA - (((bg[10] ^ dV) ^ dV) * this.f160a.length)) - ((bg[10] ^ dV) ^ dV);
        int i = length;
        if (length < ((bg[23] ^ dV) ^ dV)) {
            i = (bg[23] ^ dV) ^ dV;
        }
        if (cK.bb != null) {
            aAVar.a(cK.bb, C0073cs.df, i, (bg[12] ^ dV) ^ dV);
        }
        int length2 = this.f160a.length;
        for (int i2 = (bg[0] ^ dV) ^ dV; i2 < length2; i2++) {
            this.f160a[i2].ae(aAVar);
        }
        aAVar.e((bg[0] ^ dV) ^ dV, (bg[0] ^ dV) ^ dV, C0073cs.cl, C0073cs.dj);
        if (aA.bH == ((bg[6] ^ dV) ^ dV)) {
            if (dS != ((bg[1] ^ dV) ^ dV)) {
                aAVar.b(C0075cu.ah, (bg[0] ^ dV) ^ dV, dS * ((bg[15] ^ dV) ^ dV), (bg[15] ^ dV) ^ dV, (bg[15] ^ dV) ^ dV, (bg[0] ^ dV) ^ dV, ((C0073cs.cl - C0026az.a.d(this.f160a[((bg[16] ^ dV) ^ dV) + this.df].f326a)) >> ((bg[6] ^ dV) ^ dV)) - ((bg[24] ^ dV) ^ dV), this.f160a[((bg[16] ^ dV) ^ dV) + this.df].dn + ((bg[26] ^ dV) ^ dV), (bg[0] ^ dV) ^ dV);
            } else if (C0073cs.ih % ((bg[7] ^ dV) ^ dV) > ((bg[24] ^ dV) ^ dV)) {
                aAVar.b(C0075cu.ah, (bg[0] ^ dV) ^ dV, (bg[25] ^ dV) ^ dV, (bg[15] ^ dV) ^ dV, (bg[15] ^ dV) ^ dV, (bg[0] ^ dV) ^ dV, ((C0073cs.cl - C0026az.a.d(this.f160a[((bg[16] ^ dV) ^ dV) + this.df].f326a)) >> ((bg[6] ^ dV) ^ dV)) - ((bg[24] ^ dV) ^ dV), this.f160a[((bg[16] ^ dV) ^ dV) + this.df].dn + ((bg[24] ^ dV) ^ dV), (bg[0] ^ dV) ^ dV);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        C0007ag.k(new StringBuffer().append(Y.b("\u0018\u0010\u001c\u0001\u0007\u0017\u001fO\u001c\u0007\u0001\t\u000fE!\n\u001a\u0003\u000b\u0015$\f\u0001\u001b;\u0016\u001c\u0002\r\u000b")).append(i).toString());
        if (i == ((bg[27] ^ dV) ^ dV)) {
            C0073cs.cv();
        }
        if (i == ((bg[6] ^ dV) ^ dV) || i == ((bg[9] ^ dV) ^ dV)) {
            C0015ao.a().dZ();
            bp = (bg[0] ^ dV) ^ dV;
            bm = (bg[6] ^ dV) ^ dV;
            dS = (bg[0] ^ dV) ^ dV;
            bn = (bg[0] ^ dV) ^ dV;
            C0008ah.Z();
            cv();
        }
        if (i == ((bg[16] ^ dV) ^ dV)) {
            f157bg = (bg[0] ^ dV) ^ dV;
            C0063ci c0063ci = new C0063ci(aM.gl, this, (bg[9] ^ dV) ^ dV, (Object) null);
            q = c0063ci;
            c0063ci.dm = (C0073cs.cl / ((bg[16] ^ dV) ^ dV)) - (aB.cw / ((bg[16] ^ dV) ^ dV));
            q.dn = C0073cs.dA + ((bg[28] ^ dV) ^ dV);
            this.w = null;
            if (!C0073cs.cS) {
                q.dm = (C0073cs.cl / ((bg[16] ^ dV) ^ dV)) - (aB.cw / ((bg[16] ^ dV) ^ dV));
                q.dn = (C0073cs.dj - aB.ey) - ((bg[6] ^ dV) ^ dV);
            }
            this.y = new C0063ci("", this, (bg[9] ^ dV) ^ dV, (Object) null);
            if (!bn) {
                C0014an.a().b(((bg[6] ^ dV) ^ dV) == true ? (byte) 1 : (byte) 0, (cT) null);
                if (!C0073cs.cS) {
                    q.bd = (bg[6] ^ dV) ^ dV;
                    this.y = new C0063ci("", this, (bg[9] ^ dV) ^ dV, (Object) null);
                }
                bn = (bg[6] ^ dV) ^ dV;
            }
        }
        if (i == ((bg[12] ^ dV) ^ dV)) {
            cC();
        }
        if (i == ((bg[14] ^ dV) ^ dV)) {
            if (C0073cs.f343a == null) {
                C0073cs.f343a = new cK();
            }
            C0073cs.f343a.cv();
            C0073cs.cv();
            C0014an.a().o("");
            C0007ag.k(Y.b("\u001c\u0014\u0001G\u001d\u0016\u0017\u001dH\u0014\u0001"));
            C0073cs.cQ();
            cK.ag = m[dq];
        }
        if (i == ((bg[18] ^ dV) ^ dV)) {
            Z();
            if (m.length == ((bg[6] ^ dV) ^ dV)) {
                return;
            }
            cT cTVar = new cT("");
            for (int i2 = (bg[0] ^ dV) ^ dV; i2 < m.length; i2++) {
                cTVar.addElement(new C0063ci(m[i2], this, (bg[29] ^ dV) ^ dV, (Object) null));
            }
            C0073cs.f350a.c(cTVar);
            if (!C0073cs.cS) {
                C0073cs.f350a.bH = dq;
            }
        }
        if (i == ((bg[29] ^ dV) ^ dV)) {
            a(C0073cs.f350a.bH, (bg[0] ^ dV) ^ dV);
            dv();
        }
        if (i == ((bg[15] ^ dV) ^ dV)) {
            if (C0073cs.f343a == null) {
                C0073cs.f343a = new cK();
            }
            C0073cs.f343a.cv();
        }
        if (i == ((bg[8] ^ dV) ^ dV)) {
            int i3 = C0008ah.c(Y.b("\u0004\u001a\u0019 \u001a\u0004\u0002\u0007\u0001\u0016")) == ((bg[6] ^ dV) ^ dV) ? (bg[6] ^ dV) ^ dV : (bg[0] ^ dV) ^ dV;
            cT cTVar2 = new cT(Y.b("\u000b\u0014\u001bG\u0000\f\u001c\u0007"));
            cTVar2.addElement(new C0063ci(aM.gq, this, (bg[26] ^ dV) ^ dV, (Object) null));
            cTVar2.addElement(new C0063ci(aM.ao, this, (bg[24] ^ dV) ^ dV, (Object) null));
            C0073cs.f350a.c(cTVar2);
            if (i3 != 0) {
                C0073cs.f350a.bH = (bg[0] ^ dV) ^ dV;
            } else {
                C0073cs.f350a.bH = (bg[6] ^ dV) ^ dV;
            }
        }
        if (i == ((bg[26] ^ dV) ^ dV)) {
            C0008ah.a(Y.b("\u0004\u001a\u0019 \u001a\u0004\u0002\u0007\u0001\u0016"), (bg[6] ^ dV) ^ dV);
            C0073cs.a(aM.de, (bg[30] ^ dV) ^ dV, (Object) null);
        }
        if (i == ((bg[24] ^ dV) ^ dV)) {
            C0008ah.a(Y.b("\u0004\u001a\u0019 \u001a\u0004\u0002\u0007\u0001\u0016"), (bg[0] ^ dV) ^ dV);
            C0073cs.a(aM.de, (bg[30] ^ dV) ^ dV, (Object) null);
        }
        if (i == ((bg[31] ^ dV) ^ dV)) {
            if (C0073cs.f343a == null) {
                C0073cs.f343a = new cK();
            }
            C0073cs.f343a.cv();
            String strD = C0008ah.d(new StringBuffer().append(C0008ah.O).append(dq).toString());
            if (strD == null || strD.equals("")) {
                C0014an.a().o("");
            } else {
                C0073cs.f343a.bd = (bg[6] ^ dV) ^ dV;
                C0073cs.cv();
                C0014an.a().dF();
                C0014an.a().a(strD, "", Y.b("Z[[IX"), ((bg[6] ^ dV) ^ dV) == true ? (byte) 1 : (byte) 0);
            }
            C0073cs.j(aM.dd);
            C0007ag.k(Y.b("\u001c\u0014\u0001G\u001d\u0016\u0017\u001dH\u0014\u0001"));
        }
        if (i == ((bg[32] ^ dV) ^ dV)) {
            hero69.f545a.ho();
        }
        if (i == ((bg[4] ^ dV) ^ dV) && (!bn || bm)) {
            switch (bQ.bB) {
                case 1:
                    bQ.cv();
                    break;
            }
        }
        if (i == ((bg[25] ^ dV) ^ dV)) {
            C0073cs.a(aM.bz, new C0063ci(aM.fU, C0073cs.f347a, (bg[10] ^ dV) ^ dV, (Object) null), new C0063ci(aM.cT, C0073cs.f347a, (bg[33] ^ dV) ^ dV, (Object) null));
        }
        if (i == ((bg[10] ^ dV) ^ dV)) {
            C0008ah.Z();
            C0073cs.a(aM.de, (bg[30] ^ dV) ^ dV, (Object) null);
        }
        if (i == ((bg[33] ^ dV) ^ dV)) {
            cB.bZ();
            C0073cs.f344a = null;
        }
        if (i == ((bg[17] ^ dV) ^ dV)) {
            if (C0073cs.f351a == null) {
                C0073cs.f351a = new C0013am();
            }
            C0073cs.f351a.cv();
        }
        if (i == ((bg[34] ^ dV) ^ dV)) {
            C0073cs.dg();
            cB.bZ();
            if (C0073cs.f351a == null) {
                C0073cs.f351a = new C0013am();
            }
            C0073cs.f351a.cv();
        }
        if (i == ((bg[35] ^ dV) ^ dV)) {
            if (bQ.bB == ((bg[6] ^ dV) ^ dV)) {
                cB.bZ();
                C0073cs.f344a = null;
            } else {
                dS = (bg[0] ^ dV) ^ dV;
                bp = (bg[6] ^ dV) ^ dV;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean] */
    static {
        dz();
        T = Y.b(">ĜN\u0013\u001aẀR^R\u0011\u001c\u0006\u000f\n\u001c^F\u0001\u000b\u0006\u0005\n\u0010\u0006F\u0016\u0001\nRTF[\\@TWRUH_D#ćG\u001c\u0017ẗOZO\n\u0015\t\u0002\u001d\u0001Z[\u001a\u0002\t\b\u001d\r\u0001[\r\b\u0005_C[\\A[]X_BUXY8ĎH\u0011\u0000ẊHFT\u0003\u001a\u0004\u0015\u0000\u0006F@\u0013\r\u0004\u001f\u0000\n\u001c@\u0004\u0007\bH^\\AZRRUH_REB1āE\u0006\u001dẍUZ]\f\u0017\u0013\b\u0007\u001bZI\u001c\u0000\u0013\u0002\u0007\u0017\u0007I\u000b\n\u001fUYAZS]_BUXO^K>ČR\u001b\u001aẐNRR\u0001\u0000\u000e\u000f\u001a\u0000RF\u0011\u0017\u000e\u0005\u001a\f\u000eF\u0006\u001d\u0002RDZS\\PH_RETWD3ěO\u001c\u0007ẋG^_\u0016\u001d\t\u0012\u0001\t^K\u0006\n\t\u0018\u0001\u0005\u0001K\u0011\u0000\u0005O_S\\QGUXO^]XI$ĆH\u0001\u001cẂHRH\u000b\u001a\u0014\t\b\u0006R\\\u001b\r\u0014\u0003\b\n\f\\\f\u0007\u0018TV\\QFZRETWRU^9āU\u001a\u0015ẍEJU\f\u0007\u000f\u0000\u0007\u000bC_F\u0001\u000b\u0006\u0005\n\u0010\u0006F\u0016\u0001\nRTF[\\CTWRUH_D#ćG\u001c\u0017ẗOQO\n\u0015\t\u0002\u001d\u0001YE@\u0013\r\u0004\u001f\u0000\n\u001c@\u0004\u0007\bH^\\AZPRUH_REB1āE\u0006\u001dẍU_WR\u0001\u0000\u000e\u000f\u001a\u0000VXK\u0006\n\t\u0018\u0001\u0005\u0001K\u0011\u0000\u0005O_S\\QGUXO^]XI$ĆH\u0001\u001cẂHTCU\f\u0007\u000f\u0000\u0007\u000bC^F\u0001\u000b\u0006\u0005\n\u0010\u0006F\u0016\u0001\nRTF[\\@TWRUH_D#\u009bGŹ\u0085\u001bO\u0004\u001c\u0084\tH\u0013ěO\u001c\u0007ẋ]\f\u0017\u0013\b\u0007\u001b\u0019\u0006\u001aK\u0006\n\t\u0018\u0001\u0005\u0001K\u0011\u0000\u0005O\\WXUBUXO^]XI'\u0001\u0001\u0003\u000b\u0015\u001b\u0000R^R\u0011\u001c\u0006\u000f\n\u001cA\u0001\u001b\n\b\u0006\u0004\u0015\u000eF\u0016\u0001\nRTF[\\@TVRUH_D;\u000f\u0000\t_\u0016\u001d\t\u0012\u0001\tF\f\u001c\u000b\u0007\u001b\u000f\u0000\tK\u0011\u0000\u0005O_S\\QDUZO^]XIBCX");
        ab = Y.b(">ĜN\u0013\u001aẀR^RD_UFWC\\FLZIZVH^\\AZRRUH_REB1āE\u0006\u001dẍU\\]ZTBAZD_IYUKAYLW]YQF[]O^]X_BC>ĜN\u0013\u001aẀR\\RD_UFWC\\FM[IP]H^\\AZRRUH_REB1āE\u0006\u001dẍUZ]ZR\\_FD\\IYSFUYAZS]_BUXO^K>ČR\u001b\u001aẐNRRWEAX[_UFTDUYAZS]_BUXO^K>ČR\u001b\u001aẐNQRWEAX[_UFTE\\RDZS\\PH_RETWD3ěO\u001c\u0007ẋG__C^Z[\\V[KK[FG\\TRTF[\\@TWRUH_D#ćG\u001c\u0017ẗOPO\\PFU\\^\\[XQRTF[\\CTWRUH_D#ćG\u001c\u0017ẗOQO\\PFU\\^\\[XQRTF[\\BTWRUH_D#ćG\u001c\u0017ẗOYETU_KBAYA@Q^_C[\\A[]X_BUXY8ĎH\u0011\u0000ẊHD_]YT@AZD]IPP\\\\]O_S\\QGUXO^]XI$\u009aHŤ\u008e\u000eH\t\u001b\u0085\u0006U\u0018ĎH\u0011\u0000ẊRGYIXKC]FDYTRWB_XETWRUH_D \u0000\u000e\u001e\u0000\u0000\u001c\rU_]]W\\X\\[\\TXK@]RDZS\\PH^RETWD+\u0013\b\tO[UFRFAZF^IZWH^\\AZQRWH_REBWDU");
        ad = Y.b("&\u0014\t\u0006R\u0001\u0000\u000e\u000f\u001a\u0000I\u0001\u000b\u0016\u0000\u0006\u0014\t\u0006F\u0006\u001d\u0002RDZS\\SH]RETWDW^_");
        U = Y.b("&\u0014\t\u0006RP@A_A@U[U\\]ZO_S\\QDUZO^]XI@CX");
        V = Y.b("=\u001b\u0007\u0011\r\u0017\u0001\nHDT\u0003\u001a\u0004\u0015\u0000\u0006[\u0007\t\f\n\u001c\u000e\u000f\u0014@\u0004\u0007\bH^\\AZRRTH_REBVDU");
        aa = Y.b("=\u001b\u0007\u0011\r\u0017\u0001\nHDTRZKE[FG]WFW@UYAZS]_CUXO^KYIB");
        W = ab;
        Z = Y.b("&'\u0002\u000e\u0006\u000eA");
        bn = bg[0];
        dS = bg[1];
        bp = bg[6];
        Y = Y.b("\u001b\u0003\u001d\u0002\u0004\u0000\u0011\u001b");
        X = Y.b("&'\u0002\u000e\u0006\u000e-\n\u0010\u0001\u001c\u0006");
        dV = bg[38];
    }

    public static void cN() {
        if (d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeByte((byte) d.length);
                for (int i = (bg[0] ^ dV) ^ dV; i < d.length; i++) {
                    dataOutputStream.writeByte(d[i]);
                    if (d[i] >= 0 && a != null && a[i] != null) {
                        dataOutputStream.writeShort((short) a[i].gD);
                        dataOutputStream.writeShort((short) a[i].cg);
                        dataOutputStream.writeShort((short) a[i].cv);
                        dataOutputStream.writeShort((short) a[i].f261bY);
                        dataOutputStream.writeUTF(a[i].f304gu);
                    }
                }
                C0008ah.a(X, byteArrayOutputStream.toByteArray());
                dataOutputStream.close();
                C0021au.cf();
            } catch (Exception e2) {
            }
        }
    }

    public C0012al() {
        System.getProperty(Y.b("\u000b\u001a\u0003I\u001b\n\u001c\u0016\r\u0007\u0007\u0004\u001b\u0016\u001d\u0001F\u001c\u0003\u0002\u0001"));
        co();
        if (!C0073cs.cS) {
            dU = (bg[0] ^ dV) ^ dV;
            cs();
        }
        C0075cu.l((bg[1] ^ dV) ^ dV, (bg[1] ^ dV) ^ dV);
        C0075cu.iR = (bg[2] ^ dV) ^ dV;
        C0075cu.iW = (bg[3] ^ dV) ^ dV;
        if (this.p == null) {
            this.p = new C0063ci(Y.b("/Ẹ\u0007G\u0000\n\u0006\u0003\u0001\u001b\u000b"), this, (bg[4] ^ dV) ^ dV, (Object) null);
            this.p.dm = C0073cs.cl - ((bg[5] ^ dV) ^ dV);
            if (bQ.bB != ((bg[6] ^ dV) ^ dV) || C0073cs.cS) {
                this.p.dn = (bg[8] ^ dV) ^ dV;
            } else {
                this.p.dn = C0073cs.dj - ((bg[7] ^ dV) ^ dV);
            }
        }
        if (((bg[0] ^ dV) ^ dV) != 0) {
            W = aa;
            if (bQ.bB == ((bg[6] ^ dV) ^ dV)) {
                W = aa;
                return;
            } else {
                W = V;
                return;
            }
        }
        W = ab;
        if (bQ.bB == ((bg[6] ^ dV) ^ dV)) {
            W = ab;
        } else {
            W = T;
        }
    }

    public static void cE() {
        byte[] bArrA = C0008ah.a(Z);
        if (bArrA == null) {
            l(W);
            return;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArrA));
        try {
            aM.a(dataInputStream.readByte());
            int i = dataInputStream.readByte();
            m = new String[i];
            n = new String[i];
            f158d = new short[i];
            f = new byte[i];
            e = new byte[i];
            g = new byte[i];
            for (int i2 = (bg[0] ^ dV) ^ dV; i2 < i; i2++) {
                m[i2] = dataInputStream.readUTF();
                n[i2] = dataInputStream.readUTF();
                f158d[i2] = dataInputStream.readShort();
                f[i2] = dataInputStream.readByte();
                try {
                    e[i2] = dataInputStream.readByte();
                } catch (Exception e2) {
                    e[i2] = ((bg[0] ^ dV) ^ dV) == true ? 1 : 0;
                }
                try {
                    g[i2] = dataInputStream.readByte();
                } catch (Exception e3) {
                    g[i2] = ((bg[0] ^ dV) ^ dV) == true ? 1 : 0;
                }
            }
            M = dataInputStream.readByte();
            dataInputStream.close();
            C0021au.cf();
        } catch (IOException e4) {
        }
    }

    public static void cf() {
    }

    private static void dz() {
        bg = new int[39];
        bg[0] = ((101 ^ 55) ^ (131 ^ 192)) & (((((45 + 91) - 57) + 102) ^ (((38 + 119) - (-6)) + 1)) ^ (-" ".length()));
        bg[1] = -" ".length();
        bg[2] = 92 ^ 56;
        bg[3] = ((51 + 196) - 164) + 117;
        bg[4] = (230 ^ 173) ^ (38 ^ 96);
        bg[5] = (85 ^ 69) ^ (108 ^ 55);
        bg[6] = " ".length();
        bg[7] = (105 ^ 51) ^ (80 ^ 30);
        bg[8] = 34 ^ 42;
        bg[9] = 28 ^ 24;
        bg[10] = 204 ^ 195;
        bg[11] = (50 ^ 92) ^ (18 ^ 96);
        bg[12] = "   ".length();
        bg[13] = (67 ^ 36) ^ (75 ^ 59);
        bg[14] = (-((-17205) & 21437)) & (-2049) & 16380;
        bg[15] = (44 ^ 53) ^ (153 ^ 135);
        bg[16] = "  ".length();
        bg[17] = (75 ^ 114) ^ (86 ^ 126);
        bg[18] = 198 ^ 195;
        bg[19] = (((125 + 126) - 106) + 11) ^ (((7 + 3) - (-120)) + 58);
        bg[20] = 5 ^ 29;
        bg[21] = 155 ^ 169;
        bg[22] = (((50 + 111) - 99) + 90) ^ (((133 + 100) - 60) + 8);
        bg[23] = (((188 + 171) - 298) + 130) ^ (((134 + 23) - 156) + 165);
        bg[24] = 142 ^ 132;
        bg[25] = (((51 + 41) - (-1)) + 66) ^ (((6 + 131) - (-6)) + 2);
        bg[26] = 151 ^ 158;
        bg[27] = (-((-4434) & 23895)) & (-12305) & 32765;
        bg[28] = (84 ^ 13) ^ (147 ^ 139);
        bg[29] = 122 ^ 124;
        bg[30] = (-3331) & 12215;
        bg[31] = 64 ^ 75;
        bg[32] = (135 ^ 160) ^ (117 ^ 94);
        bg[33] = (183 ^ 192) ^ (94 ^ 57);
        bg[34] = (173 ^ 189) ^ "  ".length();
        bg[35] = 0 ^ 19;
        bg[36] = (((89 + 125) - 200) + 120) ^ (((91 + 137) - 154) + 82);
        bg[37] = (-((-8199) & 25679)) & (-4098) & 30461;
        bg[38] = (-18254) & 574943181;
    }

    public static void Z() {
        l(W);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void cC() {
        if (C0073cs.f343a == null) {
            C0073cs.f343a = new cK();
        }
        C0073cs.f343a.cv();
        int i = (bg[0] ^ dV) ^ dV;
        int i2 = (bg[0] ^ dV) ^ dV;
        String strD = C0008ah.d(new StringBuffer().append(C0008ah.O).append(dq).toString());
        try {
            if (!C0008ah.d(C0008ah.S).equals("")) {
                i = (bg[6] ^ dV) ^ dV;
            }
            if (!strD.equals("")) {
                i2 = (bg[6] ^ dV) ^ dV;
            }
        } catch (Exception e2) {
        }
        C0073cs.cv();
        C0014an.a().dF();
        if (i == 0 && i2 == 0) {
            C0073cs.cv();
            if (strD == null || strD.equals("")) {
                C0014an.a().o("");
            } else {
                C0073cs.f343a.bd = (bg[6] ^ dV) ^ dV;
                C0014an.a().a(strD, "", Y.b("Z[[IX"), ((bg[6] ^ dV) ^ dV) == true ? (byte) 1 : (byte) 0);
            }
            C0008ah.a(Y, dq);
            if (C0015ao.a().bt) {
                C0073cs.cQ();
            } else {
                C0073cs.a(aM.de, (bg[37] ^ dV) ^ dV, (Object) null);
            }
        } else {
            C0073cs.f343a.hT();
        }
        cK.ag = m[dq];
    }

    public void co() {
        this.df = (bg[0] ^ dV) ^ dV;
        String strD = C0008ah.d(C0008ah.S);
        if (strD != null ? !strD.equals("") || C0008ah.a(new StringBuffer().append(C0008ah.O).append(dq).toString()) != null : C0008ah.a(new StringBuffer().append(C0008ah.O).append(dq).toString()) != null) {
            this.df = (bg[6] ^ dV) ^ dV;
        }
        int i = aA.bH;
        int i2 = (bg[6] ^ dV) ^ dV;
        this.f160a = new C0063ci[((bg[9] ^ dV) ^ dV) + this.df];
        int length = (C0073cs.dA - (((bg[10] ^ dV) ^ dV) * this.f160a.length)) + ((bg[11] ^ dV) ^ dV);
        for (int i3 = (bg[0] ^ dV) ^ dV; i3 < this.f160a.length; i3++) {
            switch (i3) {
                case 0:
                    this.f160a[(bg[0] ^ dV) ^ dV] = new C0063ci("", this, (bg[12] ^ dV) ^ dV, (Object) null);
                    if (strD == null) {
                        this.f160a[(bg[0] ^ dV) ^ dV].f326a = aM.bb;
                        if (C0008ah.a(new StringBuffer().append(C0008ah.O).append(dq).toString()) != null) {
                            this.f160a[(bg[0] ^ dV) ^ dV].f326a = aM.dP;
                        }
                    } else if (strD.equals("")) {
                        this.f160a[(bg[0] ^ dV) ^ dV].f326a = aM.bb;
                        if (C0008ah.a(new StringBuffer().append(C0008ah.O).append(dq).toString()) != null) {
                            this.f160a[(bg[0] ^ dV) ^ dV].f326a = aM.dP;
                        }
                    } else {
                        this.f160a[(bg[0] ^ dV) ^ dV].f326a = new StringBuffer().append(aM.fz).append(Y.b("RU")).append(strD).toString();
                        if (this.f160a[(bg[0] ^ dV) ^ dV].f326a.length() > ((bg[13] ^ dV) ^ dV)) {
                            this.f160a[(bg[0] ^ dV) ^ dV].f326a = this.f160a[(bg[0] ^ dV) ^ dV].f326a.substring((bg[0] ^ dV) ^ dV, (bg[13] ^ dV) ^ dV);
                            C0063ci c0063ci = this.f160a[(bg[0] ^ dV) ^ dV];
                            c0063ci.f326a = new StringBuffer().append(c0063ci.f326a).append(Y.b("F[@")).toString();
                        }
                    }
                    break;
                case 1:
                    if (this.df == ((bg[6] ^ dV) ^ dV)) {
                        this.f160a[(bg[6] ^ dV) ^ dV] = new C0063ci("", this, (bg[14] ^ dV) ^ dV, (Object) null);
                        this.f160a[(bg[6] ^ dV) ^ dV].f326a = aM.bb;
                    } else {
                        this.f160a[(bg[6] ^ dV) ^ dV] = new C0063ci(aM.cg, this, (bg[15] ^ dV) ^ dV, (Object) null);
                    }
                    break;
                case 2:
                    if (this.df == ((bg[6] ^ dV) ^ dV)) {
                        this.f160a[(bg[16] ^ dV) ^ dV] = new C0063ci(aM.cg, this, (bg[15] ^ dV) ^ dV, (Object) null);
                    } else {
                        this.f160a[(bg[16] ^ dV) ^ dV] = new C0063ci("", this, (bg[17] ^ dV) ^ dV, (Object) null);
                    }
                    break;
                case 3:
                    if (this.df == ((bg[6] ^ dV) ^ dV)) {
                        this.f160a[(bg[12] ^ dV) ^ dV] = new C0063ci("", this, (bg[17] ^ dV) ^ dV, (Object) null);
                    } else {
                        this.f160a[(bg[12] ^ dV) ^ dV] = new C0063ci(aM.fe, this, (bg[8] ^ dV) ^ dV, (Object) null);
                    }
                    break;
                case 4:
                    this.f160a[(bg[9] ^ dV) ^ dV] = new C0063ci(aM.fe, this, (bg[8] ^ dV) ^ dV, (Object) null);
                    break;
            }
            this.f160a[i3].dn = length;
            this.f160a[i3].gV();
            this.f160a[i3].dm = (C0073cs.cl - this.f160a[i3].bV) / ((bg[16] ^ dV) ^ dV);
            length += 30;
        }
    }
}
