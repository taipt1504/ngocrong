package nro;

import java.util.Random;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.cs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cs.class */
public final class C0073cs extends AbstractRunnableC0046bs implements InterfaceC0076cv {
    public static int ig;
    public static int[] eh;
    public static int[] at;
    public static int ih;
    public static boolean cO;
    public static int ii;
    public static Image[] g;
    public static Image Z;
    public static int[] ei;
    public int cf;
    public static int[] ej;
    public static int dJ;
    public static boolean cP;
    public static int[] ek;
    public static boolean[] d;
    public int[] el;
    public static cT o;
    public static int cl;
    public static int[] em;
    public static int cs;
    public static boolean bd;
    public static boolean bt;
    private static int[] en;
    public static C0001aa a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static cK f343a;
    public static cT V;
    public static boolean bo;
    public static boolean cQ;
    public static Image aa;
    public static final int ij;
    public static int cn;
    public static boolean bg;
    public static int[] eo;
    public static cT f;
    public static int[] ep;
    public static boolean aE;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static bS f344a;
    public static int[] eq;
    public static Image[] h;
    public static long aW;
    public static boolean aC;
    public static boolean cR;
    public static long aX;
    public static int ik;
    public static boolean br;
    public static int il;
    public static boolean cS;
    public static long ay;
    public static int dP;
    public static boolean be;
    public static int dw;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static C0002ab f345a;
    public static Image[] i;
    public static boolean cT;
    public static int bI;
    public static int cG;

    /* JADX INFO: renamed from: cR, reason: collision with other field name */
    public static int f346cR;
    public static boolean aQ;
    public static long aY;
    public static long ab;
    public static int[] er;
    public static long aZ;
    public static boolean bk;
    public static C0002ab b;
    public static Image[] j;
    public static int dS;
    public static boolean bw;
    public static int[] es;
    public static Image[] k;
    public static boolean[] e;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static C0012al f347a;
    public static long ba;
    public static int im;

    /* JADX INFO: renamed from: ab, reason: collision with other field name */
    public static Image f348ab;
    public static int cb;
    public boolean cU;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static C0066cl f349a;
    public static cT W;
    public static Image ac;
    public static int in;
    public static int ca;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static cM f350a;
    public static int io;
    public static boolean aG;
    public int[] et;
    public static Image n;
    public static boolean bb;
    public int[] eu;
    public static int ip;
    public static boolean aJ;
    public static cT X;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static C0013am f351a;
    public static int dL;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static boolean[] f352f;
    public static int cF;
    public static int dd;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static aR[] f353a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static Image[][] f354a;
    public static Image ad;
    public static int dY;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static aQ f356a;
    public static boolean cV;
    public static int cK;
    public static int dj;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static C0073cs f357a;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static cS f358e;
    public static int dA;
    public static int dM;
    public static int[] ev;
    public static int df;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static aU f359a;

    /* JADX INFO: renamed from: bg, reason: collision with other field name */
    public static int f360bg;
    public static String gw;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static aB f361a;
    public static Image[] l;
    public static int iq;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public aA f355a = new aA();
    public long aU = System.currentTimeMillis() + 1000;
    public long aV = System.currentTimeMillis() + 1000;
    public int gW = (en[0] ^ ij) ^ ij;

    public static void cs() {
        if (aJ) {
            return;
        }
        j = new Image[(en[13] ^ ij) ^ ij];
        for (int i2 = (en[10] ^ ij) ^ ij; i2 < ((en[13] ^ ij) ^ ij); i2++) {
            j[i2] = bQ.b(new StringBuffer().append(Y.b("G\u0010A\u0010")).append(i2).append(Y.b("F\u0005\u0000\u0000")).toString());
        }
        int[] iArr = new int[(en[2] ^ ij) ^ ij];
        ei = iArr;
        int i3 = (en[10] ^ ij) ^ ij;
        int[] iArr2 = ei;
        int i4 = (en[3] ^ ij) ^ ij;
        int i5 = (en[11] ^ ij) ^ ij;
        iArr2[i4] = i5;
        iArr[i3] = i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0076cv
    public final void a(int i2, Object obj) {
        switch (i2) {
            case 999:
                f344a = null;
                cB.bZ();
                break;
            case 8881:
                try {
                    hero69.f545a.platformRequest((String) obj);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                f344a = null;
                break;
            case 8882:
                cB.bZ();
                f344a = null;
                C0012al.bp = (en[10] ^ ij) ^ ij;
                break;
            case 8884:
                f344a = null;
                cB.bZ();
                if (f351a == null) {
                    f351a = new C0013am();
                }
                f351a.cv();
                break;
            case 8885:
                hero69.f545a.ho();
                break;
            case 8886:
                f344a = null;
                cB.bZ();
                C0014an.a().m((String) obj);
                break;
            case 8887:
                f344a = null;
                cB.bZ();
                C0014an.a().Q(((Integer) obj).intValue());
                break;
            case 8888:
                C0014an.a().x(((Integer) obj).intValue());
                f344a = null;
                cB.bZ();
                break;
            case 8889:
                f344a = null;
                cB.bZ();
                C0014an.a().s((String) obj);
                break;
            case 9000:
                f344a = null;
                cB.bZ();
                C0021au.z = null;
                C0020at.Z();
                System.gc();
                C0012al.be = (en[3] ^ ij) ^ ij;
                C0012al.bm = (en[3] ^ ij) ^ ij;
                C0075cu.m227a().hu();
                if (f361a != f343a) {
                    f347a.dw();
                }
                break;
            case 9999:
                f344a = null;
                cB.bZ();
                cv();
                C0014an.a().dF();
                f343a.hT();
                break;
            case 10000:
                f344a = null;
                cB.bZ();
                break;
            case 10001:
                f344a = null;
                cB.bZ();
                break;
            case 20000:
                hero69.f545a.ho();
                break;
            case 88810:
                int iIntValue = ((Integer) obj).intValue();
                f344a = null;
                cB.bZ();
                C0014an.a().D(iIntValue);
                break;
            case 88811:
                f344a = null;
                cB.bZ();
                C0014an.a().dL();
                break;
            case 88814:
                f344a = null;
                cB.bZ();
                C0014an.a().a((cE[]) obj);
                break;
            case 88815:
                break;
            case 88817:
                aE.m37a("", (en[3] ^ ij) ^ ij, C0059ce.m206c().c);
                C0014an.a().a(C0059ce.m206c().c.f210a.bC, f350a.bH, (en[10] ^ ij) ^ ij);
                break;
            case 88818:
                C0014an.a().a(((Short) obj).shortValue(), ((bP) null).i.c());
                f344a = null;
                cB.bZ();
                break;
            case 88819:
                C0014an.a().a(((Short) obj).shortValue());
                break;
            case 88820:
                String[] strArr = (String[]) obj;
                if (C0059ce.m206c().c != null) {
                    Integer num = new Integer(f350a.bH);
                    if (strArr.length <= ((en[3] ^ ij) ^ ij)) {
                        aE.m37a("", (en[3] ^ ij) ^ ij, C0059ce.m206c().c);
                        C0014an.a().a(C0059ce.m206c().c.f210a.bC, num.intValue(), (en[10] ^ ij) ^ ij);
                    } else {
                        cT cTVar = new cT(Y.b("\u001e&\u001b\u0005"));
                        for (int i3 = (en[10] ^ ij) ^ ij; i3 < strArr.length - ((en[3] ^ ij) ^ ij); i3++) {
                            cTVar.addElement(new C0063ci(strArr[i3 + ((en[3] ^ ij) ^ ij)], f357a, (en[93] ^ ij) ^ ij, num));
                        }
                        f350a.c(cTVar);
                    }
                    break;
                }
                break;
            case 88821:
                int iIntValue2 = ((Integer) obj).intValue();
                aE.m37a("", (en[3] ^ ij) ^ ij, C0059ce.m206c().c);
                C0014an.a().a(C0059ce.m206c().c.f210a.bC, iIntValue2, f350a.bH);
                break;
            case 88822:
                aE.m37a("", (en[3] ^ ij) ^ ij, C0059ce.m206c().c);
                C0014an.a().a(C0059ce.m206c().c.f210a.bC, f350a.bH, (en[10] ^ ij) ^ ij);
                break;
            case 88823:
                l(aM.aK);
                break;
            case 88824:
                l(aM.Z);
                break;
            case 88825:
                k(aM.cK);
                break;
            case 88826:
                k(aM.X);
                break;
            case 88827:
                l(aM.gj);
                break;
            case 88828:
                l(aM.am);
                break;
            case 88829:
                String strC = ((bP) null).i.c();
                if (!strC.equals("")) {
                    C0014an.a().b(strC, ((Integer) obj).intValue());
                    cB.Z();
                    break;
                }
                break;
            case 88836:
                ((bP) null).i.S((en[34] ^ ij) ^ ij);
                ((bP) null).a(aM.fQ, new C0063ci(aM.bD, f357a, (en[94] ^ ij) ^ ij, (Object) null), (en[3] ^ ij) ^ ij);
                break;
            case 88837:
                String strC2 = ((bP) null).i.c();
                f344a = null;
                cB.bZ();
                try {
                    C0014an.a().y(Integer.parseInt(strC2.trim()));
                } catch (Exception e3) {
                    return;
                }
                break;
            case 88839:
                String strC3 = ((bP) null).i.c();
                f344a = null;
                cB.bZ();
                if (strC3.length() < ((en[34] ^ ij) ^ ij) || strC3.equals("")) {
                    l(aM.bg);
                } else {
                    try {
                        int i4 = (en[3] ^ ij) ^ ij;
                        int i5 = (en[95] ^ ij) ^ ij;
                        f356a.a(aM.ck, new C0063ci(aM.fU, f357a, (en[95] ^ ij) ^ ij, strC3), new C0063ci("", f357a, (en[95] ^ ij) ^ ij, strC3), new C0063ci(aM.cT, f357a, (en[91] ^ ij) ^ ij, (Object) null));
                        f356a.eH();
                    } catch (Exception e4) {
                        l(aM.fJ);
                        return;
                    }
                }
                break;
            case 100001:
                C0014an.a().d(((en[10] ^ ij) ^ ij) == true ? (byte) 1 : (byte) 0, ((en[11] ^ ij) ^ ij) == true ? (byte) 1 : (byte) 0);
                cB.Z();
                break;
            case 100002:
                if (f343a == null) {
                    f343a = new cK();
                }
                cK.cu();
                break;
            case 100003:
                break;
            case 100004:
                break;
            case 100005:
                if (C0059ce.m206c().hw == ((en[17] ^ ij) ^ ij)) {
                    l(aM.ba);
                } else {
                    C0014an.a().dV();
                }
                break;
            case 100006:
                bQ.b((en[3] ^ ij) ^ ij);
                break;
            case 100016:
                C0012al.a((en[8] ^ ij) ^ ij, (en[10] ^ ij) ^ ij);
                cf();
                C0012al.aC = (en[3] ^ ij) ^ ij;
                f344a = null;
                cB.bZ();
                break;
            case 101024:
                f344a = null;
                cB.bZ();
                break;
            case 101025:
                f344a = null;
                cB.bZ();
                if (C0012al.bm) {
                    f347a.cv();
                } else {
                    f347a.dx();
                }
                break;
            case 101026:
                bQ.b((en[3] ^ ij) ^ ij);
                break;
            case 888361:
                String strC4 = ((bP) null).i.c();
                f344a = null;
                cB.bZ();
                if (strC4.length() < ((en[34] ^ ij) ^ ij) || strC4.equals("")) {
                    l(aM.bg);
                } else {
                    try {
                        C0014an.a().M(Integer.parseInt(strC4));
                    } catch (Exception e5) {
                        l(aM.fJ);
                        return;
                    }
                }
                break;
            case 888391:
                f344a = null;
                cB.bZ();
                C0014an.a().I(Integer.parseInt((String) obj));
                break;
            case 888392:
                C0014an.a().a((en[24] ^ ij) ^ ij, f350a.bH, (en[10] ^ ij) ^ ij);
                break;
            case 888393:
                f343a.hT();
                break;
            case 888394:
                f344a = null;
                cB.bZ();
                break;
            case 888395:
                if (f361a.equals(C0021au.a) || f361a.equals(f347a)) {
                    f347a.cv();
                } else {
                    f343a.cv();
                }
                f344a = null;
                cB.bZ();
                break;
            case 888396:
                f344a = null;
                cB.bZ();
                break;
            case 888397:
                f344a = null;
                cB.bZ();
                break;
        }
    }

    public static void n(aA aAVar) {
        if (E.e == 0 && C.a != null) {
            C.b(aAVar);
            return;
        }
        if (D.N) {
            aAVar.U((en[41] ^ ij) ^ ij);
            aAVar.c((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
            return;
        }
        if (D.a(aAVar)) {
            return;
        }
        if (!aE) {
            aAVar.U((en[10] ^ ij) ^ ij);
            aAVar.c((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
        }
        if (C0059ce.aU) {
            return;
        }
        int i2 = C0075cu.bF;
        aAVar.g(-aAVar.l(), -aAVar.p());
        aAVar.U((en[10] ^ ij) ^ ij);
        aAVar.c((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
        try {
            if (!aG || aJ) {
                aAVar.U((en[71] ^ ij) ^ ij);
                aAVar.c((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
                if (f348ab != null) {
                    for (int iA = -((C0075cu.iR >> ((en[2] ^ ij) ^ ij)) % aA.a(f348ab)); iA < C0075cu.bF; iA += aA.a(f348ab)) {
                        aAVar.a(f348ab, iA, ((C0075cu.iW >> ((en[13] ^ ij) ^ ij)) + (dj / ((en[2] ^ ij) ^ ij))) - ((en[33] ^ ij) ^ ij), (en[10] ^ ij) ^ ij);
                    }
                    aAVar.U((en[72] ^ ij) ^ ij);
                    aAVar.c((en[10] ^ ij) ^ ij, (((C0075cu.iW >> ((en[13] ^ ij) ^ ij)) + (dj / ((en[2] ^ ij) ^ ij))) - ((en[33] ^ ij) ^ ij)) + aA.d(f348ab), i2, dj);
                    return;
                }
                return;
            }
            if (f361a == C0075cu.m227a()) {
                if (C0023aw.f175h != ((en[42] ^ ij) ^ ij) && (C0023aw.f175h == ((en[43] ^ ij) ^ ij) || C0023aw.f175h == ((en[44] ^ ij) ^ ij) || C0023aw.f175h == ((en[45] ^ ij) ^ ij) || C0023aw.f175h == ((en[46] ^ ij) ^ ij) || C0023aw.f175h == ((en[47] ^ ij) ^ ij) || C0023aw.bf)) {
                    aAVar.U((en[10] ^ ij) ^ ij);
                    aAVar.c((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
                    return;
                } else if (C0023aw.f175h == ((en[48] ^ ij) ^ ij)) {
                    aAVar.U((en[49] ^ ij) ^ ij);
                    aAVar.c((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
                    return;
                }
            }
            if (ik == 0) {
                a(aAVar, (en[24] ^ ij) ^ ij, (en[34] ^ ij) ^ ij, eq[(en[13] ^ ij) ^ ij], eh[(en[13] ^ ij) ^ ij]);
                a(aAVar, (en[13] ^ ij) ^ ij, (en[24] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[2] ^ ij) ^ ij]);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[13] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[3] ^ ij) ^ ij]);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                return;
            }
            if (ik == ((en[3] ^ ij) ^ ij)) {
                a(aAVar, (en[24] ^ ij) ^ ij, (en[34] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                a(aAVar, (en[13] ^ ij) ^ ij, (en[13] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                a(aAVar, eq[(en[2] ^ ij) ^ ij], (en[10] ^ ij) ^ ij, -(C0075cu.iW >> ((en[9] ^ ij) ^ ij)), i2, ev[(en[2] ^ ij) ^ ij], (en[9] ^ ij) ^ ij);
                a(aAVar, eh[(en[2] ^ ij) ^ ij], (en[10] ^ ij) ^ ij, (ev[(en[2] ^ ij) ^ ij] + em[(en[2] ^ ij) ^ ij]) - (C0075cu.iW >> ((en[13] ^ ij) ^ ij)), i2, (en[50] ^ ij) ^ ij, (en[13] ^ ij) ^ ij);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[3] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                return;
            }
            if (ik == ((en[2] ^ ij) ^ ij)) {
                a(aAVar, (en[9] ^ ij) ^ ij, (en[22] ^ ij) ^ ij, eq[(en[24] ^ ij) ^ ij], eh[(en[24] ^ ij) ^ ij]);
                a(aAVar, (en[24] ^ ij) ^ ij, (en[1] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eq[(en[2] ^ ij) ^ ij]);
                a(aAVar, (en[13] ^ ij) ^ ij, (en[9] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[2] ^ ij) ^ ij]);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[3] ^ ij) ^ ij]);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[3] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                return;
            }
            if (ik == ((en[13] ^ ij) ^ ij)) {
                int i3 = C0075cu.iW - (((en[51] ^ ij) ^ ij) - C0075cu.di);
                aAVar.g((en[10] ^ ij) ^ ij, -i3);
                a(aAVar, (C0075cu.m227a().dl || C0075cu.m227a().ck) ? C0075cu.m227a().jf : eq[(en[2] ^ ij) ^ ij], (en[10] ^ ij) ^ ij, i3 - (C0075cu.iW >> ((en[13] ^ ij) ^ ij)), i2, (ev[(en[2] ^ ij) ^ ij] - i3) + (C0075cu.iW >> ((en[13] ^ ij) ^ ij)) + ((en[18] ^ ij) ^ ij), (en[2] ^ ij) ^ ij);
                a(aAVar, (en[13] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[2] ^ ij) ^ ij]);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                aAVar.g((en[10] ^ ij) ^ ij, -aAVar.p());
                return;
            }
            if (ik == ((en[24] ^ ij) ^ ij)) {
                a(aAVar, (en[24] ^ ij) ^ ij, (en[12] ^ ij) ^ ij, eq[(en[13] ^ ij) ^ ij], (en[11] ^ ij) ^ ij);
                a(aAVar, (en[13] ^ ij) ^ ij, (en[13] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, aA.bH > ((en[3] ^ ij) ^ ij) ? eh[(en[2] ^ ij) ^ ij] : eq[(en[3] ^ ij) ^ ij]);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, eq[(en[3] ^ ij) ^ ij], eh[(en[3] ^ ij) ^ ij]);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[3] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                return;
            }
            if (ik == ((en[9] ^ ij) ^ ij)) {
                a(aAVar, (en[24] ^ ij) ^ ij, (en[7] ^ ij) ^ ij, eq[(en[13] ^ ij) ^ ij], (en[11] ^ ij) ^ ij);
                I(aAVar);
                aAVar.g((en[18] ^ ij) ^ ij, (en[22] ^ ij) ^ ij);
                I(aAVar);
                aAVar.g((en[52] ^ ij) ^ ij, (en[53] ^ ij) ^ ij);
                s(aAVar);
                a(aAVar, (en[13] ^ ij) ^ ij, (en[22] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[34] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[24] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                aAVar.g((en[10] ^ ij) ^ ij, (en[54] ^ ij) ^ ij);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                aAVar.g((en[10] ^ ij) ^ ij, (en[20] ^ ij) ^ ij);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                aAVar.g(-aAVar.l(), -aAVar.p());
                return;
            }
            if (ik == ((en[34] ^ ij) ^ ij)) {
                a(aAVar, (en[9] ^ ij) ^ ij, (en[22] ^ ij) ^ ij, eq[(en[24] ^ ij) ^ ij], eh[(en[24] ^ ij) ^ ij]);
                I(aAVar);
                s(aAVar);
                aAVar.g((en[15] ^ ij) ^ ij, (en[19] ^ ij) ^ ij);
                s(aAVar);
                aAVar.g((en[55] ^ ij) ^ ij, (en[56] ^ ij) ^ ij);
                a(aAVar, (en[24] ^ ij) ^ ij, (en[12] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[13] ^ ij) ^ ij]);
                C0056cb.s(aAVar);
                a(aAVar, (en[13] ^ ij) ^ ij, (en[24] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[13] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[3] ^ ij) ^ ij]);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                return;
            }
            if (ik == ((en[12] ^ ij) ^ ij)) {
                a(aAVar, (en[24] ^ ij) ^ ij, (en[34] ^ ij) ^ ij, eq[(en[13] ^ ij) ^ ij], eh[(en[13] ^ ij) ^ ij]);
                a(aAVar, (en[13] ^ ij) ^ ij, (en[9] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[24] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[13] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                return;
            }
            if (ik == ((en[1] ^ ij) ^ ij)) {
                a(aAVar, (en[24] ^ ij) ^ ij, (en[1] ^ ij) ^ ij, eq[(en[13] ^ ij) ^ ij], eh[(en[13] ^ ij) ^ ij]);
                I(aAVar);
                s(aAVar);
                a(aAVar, (en[13] ^ ij) ^ ij, (en[24] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[2] ^ ij) ^ ij]);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[3] ^ ij) ^ ij]);
                if (!((C0023aw.f175h >= ((en[67] ^ ij) ^ ij) && C0023aw.f175h <= ((en[68] ^ ij) ^ ij)) || C0023aw.f175h == ((en[69] ^ ij) ^ ij) || C0023aw.f175h == ((en[70] ^ ij) ^ ij)) || f361a == f343a) {
                    a(aAVar, (en[3] ^ ij) ^ ij, (en[3] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                    return;
                }
                return;
            }
            if (ik == ((en[29] ^ ij) ^ ij)) {
                a(aAVar, (en[24] ^ ij) ^ ij, (en[1] ^ ij) ^ ij, eq[(en[13] ^ ij) ^ ij], eh[(en[13] ^ ij) ^ ij]);
                I(aAVar);
                s(aAVar);
                aAVar.g((en[57] ^ ij) ^ ij, (en[20] ^ ij) ^ ij);
                s(aAVar);
                aAVar.g((en[36] ^ ij) ^ ij, (en[58] ^ ij) ^ ij);
                C0056cb.s(aAVar);
                a(aAVar, (en[13] ^ ij) ^ ij, (en[9] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[13] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                return;
            }
            if (ik == ((en[22] ^ ij) ^ ij)) {
                int i4 = C0075cu.iW - (((en[59] ^ ij) ^ ij) - C0075cu.di);
                aAVar.g((en[10] ^ ij) ^ ij, -i4);
                a(aAVar, C0075cu.m227a().dl ? C0075cu.m227a().jf : eq[(en[3] ^ ij) ^ ij], (en[10] ^ ij) ^ ij, i4 - (C0075cu.iW >> ((en[2] ^ ij) ^ ij)), i2, (ev[(en[3] ^ ij) ^ ij] - i4) + (C0075cu.iW >> ((en[2] ^ ij) ^ ij)) + ((en[18] ^ ij) ^ ij), (en[2] ^ ij) ^ ij);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[3] ^ ij) ^ ij]);
                I(aAVar);
                s(aAVar);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
                aAVar.g((en[10] ^ ij) ^ ij, -aAVar.p());
                return;
            }
            if (ik == ((en[37] ^ ij) ^ ij)) {
                a(aAVar, (en[13] ^ ij) ^ ij, (en[34] ^ ij) ^ ij, eq[(en[2] ^ ij) ^ ij], eh[(en[2] ^ ij) ^ ij]);
                I(aAVar);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[13] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[3] ^ ij) ^ ij]);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                return;
            }
            if (ik == ((en[0] ^ ij) ^ ij)) {
                aAVar.U((en[60] ^ ij) ^ ij);
                aAVar.c((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
                a(aAVar, (en[13] ^ ij) ^ ij, (en[24] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[61] ^ ij) ^ ij);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[13] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[61] ^ ij) ^ ij);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[61] ^ ij) ^ ij);
                return;
            }
            if (ik == ((en[25] ^ ij) ^ ij)) {
                aAVar.U((en[62] ^ ij) ^ ij);
                aAVar.c((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[9] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, (en[62] ^ ij) ^ ij);
                return;
            }
            if (ik == ((en[7] ^ ij) ^ ij)) {
                aAVar.U((en[63] ^ ij) ^ ij);
                aAVar.c((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[13] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[3] ^ ij) ^ ij]);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                return;
            }
            if (ik == ((en[64] ^ ij) ^ ij)) {
                a(aAVar, (en[24] ^ ij) ^ ij, (en[34] ^ ij) ^ ij, eq[(en[13] ^ ij) ^ ij], eh[(en[13] ^ ij) ^ ij]);
                for (int i5 = (en[10] ^ ij) ^ ij; i5 < i.length; i5++) {
                    aAVar.a(i[i5], er[i5], es[i5], (en[66] ^ ij) ^ ij);
                }
                a(aAVar, (en[13] ^ ij) ^ ij, (en[24] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[2] ^ ij) ^ ij]);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[13] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[3] ^ ij) ^ ij]);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                return;
            }
            if (ik == ((en[65] ^ ij) ^ ij)) {
                a(aAVar, (en[9] ^ ij) ^ ij, (en[22] ^ ij) ^ ij, eq[(en[24] ^ ij) ^ ij], eh[(en[24] ^ ij) ^ ij]);
                a(aAVar, (en[24] ^ ij) ^ ij, (en[1] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eq[(en[2] ^ ij) ^ ij]);
                a(aAVar, (en[13] ^ ij) ^ ij, (en[9] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[2] ^ ij) ^ ij]);
                a(aAVar, (en[2] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[3] ^ ij) ^ ij]);
                a(aAVar, (en[3] ^ ij) ^ ij, (en[3] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
                return;
            }
            a(aAVar, eh[(en[13] ^ ij) ^ ij], (en[10] ^ ij) ^ ij, ev[(en[13] ^ ij) ^ ij] + em[(en[13] ^ ij) ^ ij], C0075cu.bF, ev[(en[2] ^ ij) ^ ij] + em[(en[2] ^ ij) ^ ij], (en[34] ^ ij) ^ ij);
            a(aAVar, (en[24] ^ ij) ^ ij, (en[34] ^ ij) ^ ij, eq[(en[13] ^ ij) ^ ij], eh[(en[13] ^ ij) ^ ij]);
            I(aAVar);
            a(aAVar, (en[13] ^ ij) ^ ij, (en[24] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[2] ^ ij) ^ ij]);
            a(aAVar, (en[2] ^ ij) ^ ij, (en[13] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[3] ^ ij) ^ ij]);
            a(aAVar, (en[3] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, (en[11] ^ ij) ^ ij, eh[(en[10] ^ ij) ^ ij]);
        } catch (Exception e2) {
            aAVar.U((en[10] ^ ij) ^ ij);
            aAVar.c((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
        }
    }

    private static void hk() {
        en = new int[98];
        en[0] = 33 ^ 45;
        en[1] = (((13 + 27) - 26) + 152) ^ (((85 + 25) - (-56)) + 8);
        en[2] = "  ".length();
        en[3] = " ".length();
        en[4] = ((180 + 134) - 133) + 59;
        en[5] = (-((-10711) & 32255)) & (-10903) & 32766;
        en[6] = ((74 + 60) - 55) + 81;
        en[7] = (((111 + 121) - 221) + 196) ^ (((161 + 106) - 250) + 175);
        en[8] = 145 ^ 128;
        en[9] = 53 ^ 48;
        en[10] = ((((69 + 1) - (-52)) + 117) ^ (((47 + 18) - (-129)) + 1)) & (((66 ^ 39) ^ (33 ^ 104)) ^ (-" ".length()));
        en[11] = -" ".length();
        en[12] = (13 ^ 100) ^ (249 ^ 151);
        en[13] = "   ".length();
        en[14] = ((6 + 35) - (-91)) + 44;
        en[15] = 73 ^ 117;
        en[16] = (-16552) & 26551;
        en[17] = 206 ^ 192;
        en[18] = (155 ^ 145) ^ (24 ^ 118);
        en[19] = 72 ^ 96;
        en[20] = (225 ^ 135) ^ (199 ^ 181);
        en[21] = (186 ^ 134) ^ (142 ^ 171);
        en[22] = 116 ^ 126;
        en[23] = (232 ^ 169) ^ ((228 ^ 188) & ((194 ^ 154) ^ (-1)));
        en[24] = 49 ^ 53;
        en[25] = (((65 + 97) - 89) + 97) ^ (((104 + 74) - 142) + 131);
        en[26] = (-((-4267) & 32510)) & (-1) & 28543;
        en[27] = 39 ^ 75;
        en[28] = 109 ^ 127;
        en[29] = (123 ^ 15) ^ (46 ^ 83);
        en[30] = (69 ^ 43) ^ (126 ^ 8);
        en[31] = (90 ^ 51) ^ (218 ^ 173);
        en[32] = -"  ".length();
        en[33] = 244 ^ 198;
        en[34] = (((51 + 11) - (-13)) + 62) ^ (((42 + 93) - 93) + 101);
        en[35] = (((((37 + 80) - 60) + 71) + (48 ^ 102)) - (77 ^ 34)) + (96 ^ 79);
        en[36] = 5 ^ 85;
        en[37] = 182 ^ 189;
        en[38] = (-9772) & 10171;
        en[39] = (((112 ^ 35) + (((56 + 54) - 53) + 123)) - (99 ^ 45)) + (75 ^ 68);
        en[40] = (-" ".length()) & (-1) & 16777215;
        en[41] = (-((-24644) & 31699)) & (-1025) & 6324207;
        en[42] = ((51 + 11) - 27) + 137;
        en[43] = (((32 ^ 45) + (12 ^ 54)) - (-(131 ^ 181))) + (11 ^ 7);
        en[44] = 4 ^ 119;
        en[45] = 53 ^ 64;
        en[46] = 180 ^ 194;
        en[47] = 1 ^ 121;
        en[48] = ((77 + 7) - 45) + 99;
        en[49] = (-(((73 + 83) - 139) + 128)) & (-1) & 6776823;
        en[50] = 28 ^ 90;
        en[51] = (-((-275) & 12219)) & (-20481) & 32749;
        en[52] = -((((215 + 98) - 286) + 191) ^ (((79 + 2) - (-49)) + 60));
        en[53] = -((243 ^ 199) ^ (57 ^ 7));
        en[54] = 77 ^ 86;
        en[55] = -((178 ^ 186) ^ (182 ^ 130));
        en[56] = -(107 ^ 67);
        en[57] = -((53 ^ 78) ^ (163 ^ 136));
        en[58] = -(121 ^ 109);
        en[59] = (-((-26227) & 28406)) & (-17921) & 20479;
        en[60] = (-12289) & 9173759;
        en[61] = (-" ".length()) & (-1) & 14417919;
        en[62] = (-1540) & 15269627;
        en[63] = (-1457) & 2633208;
        en[64] = 91 ^ 75;
        en[65] = (((98 + 93) - 91) + 32) ^ (((92 + 76) - 89) + 72);
        en[66] = (12 ^ 4) ^ (144 ^ 185);
        en[67] = 206 ^ 146;
        en[68] = (142 ^ 170) ^ (19 ^ 87);
        en[69] = 118 ^ 69;
        en[70] = 112 ^ 68;
        en[71] = (-2093) & 2317951;
        en[72] = (-((-19) & 26771)) & (-265) & 5111807;
        en[73] = 245 ^ 175;
        en[74] = (((74 ^ 69) + (156 ^ 139)) - (14 ^ 23)) + (35 ^ 86);
        en[75] = 232 ^ 143;
        en[76] = 78 ^ 88;
        en[77] = 16 ^ 61;
        en[78] = (((104 + 36) - 112) + 193) ^ (((87 + 97) - 59) + 25);
        en[79] = ((5 + 135) - 120) + 120;
        en[80] = (((((82 + 5) - 34) + 86) + (42 ^ 96)) - (((108 + 19) - 2) + 50)) + ((47 + 79) - 15) + 21;
        en[81] = (((((37 + 82) - 94) + 103) + (((6 + 101) - 41) + 70)) - (((55 + 47) - 93) + 134)) + (200 ^ 171);
        en[82] = (((((79 + 66) - 131) + 181) + (211 ^ 183)) - (((72 + 44) - 68) + 144)) + ((6 + 73) - (-37)) + 31;
        en[83] = (-17445) & 17894;
        en[84] = (-28674) & 29173;
        en[85] = ((5 + 113) - 24) + 67;
        en[86] = 32 ^ 16;
        en[87] = (((161 + 135) - 196) + 80) ^ (((18 + 50) - (-61)) + 12);
        en[88] = (16 ^ 60) ^ (19 ^ 69);
        en[89] = 176 ^ 144;
        en[90] = (((88 + 147) - 172) + 117) ^ (((44 + 87) - 31) + 71);
        en[91] = (-1) & 8882;
        en[92] = (-27650) & 28649;
        en[93] = (-((-20901) & 29103)) & (-257) & 97279;
        en[94] = (-((-523) & 4751)) & (-8211) & 900799;
        en[95] = (-((-11875) & 15995)) & (-16385) & 908895;
        en[96] = (-((-27777) & 28059)) & (-4166) & 24447;
        en[97] = (-((-10305) & 32103)) & (-522) & 574947247;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean b(int i2, int i3, int i4, int i5) {
        if (bg || aC) {
            return (dP < i2 || dP > i2 + i4 || dJ < i3 || dJ > i3 + i5) ? (en[10] ^ ij) ^ ij : (en[3] ^ ij) ^ ij;
        }
        return (en[10] ^ ij) ^ ij;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void z(String str) {
        f356a.a(str, (C0063ci) null, new C0063ci(Y.b("'>"), f357a, (en[96] ^ ij) ^ ij, (Object) null), (C0063ci) null);
        f344a = f356a;
        f356a.aJ = (en[3] ^ ij) ^ ij;
    }

    public final void keyPressed(int i2) {
        aZ = System.currentTimeMillis();
        if (C0097t.b(i2)) {
        }
        if ((i2 >= ((en[86] ^ ij) ^ ij) && i2 <= ((en[87] ^ ij) ^ ij)) || ((i2 >= ((en[23] ^ ij) ^ ij) && i2 <= ((en[88] ^ ij) ^ ij)) || i2 == ((en[22] ^ ij) ^ ij) || i2 == ((en[1] ^ ij) ^ ij) || i2 == ((en[25] ^ ij) ^ ij) || i2 == ((en[89] ^ ij) ^ ij) || i2 == ((en[90] ^ ij) ^ ij))) {
            cb = i2;
        }
        if (f344a != null) {
            f344a.l(i2);
            cb = (en[10] ^ ij) ^ ij;
            return;
        }
        f361a.l(i2);
        switch (i2) {
            case -39:
            case -2:
                if ((f361a instanceof C0075cu) || (f361a instanceof C0065ck)) {
                    C0059ce.m206c();
                }
                d[(en[1] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                e[(en[1] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case -38:
            case -1:
                if ((f361a instanceof C0075cu) || (f361a instanceof C0065ck)) {
                    C0059ce.m206c();
                }
                d[(en[2] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                e[(en[2] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case -22:
            case -7:
                d[(en[25] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                e[(en[25] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case -21:
            case -6:
                d[(en[0] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                e[(en[0] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case -5:
            case 10:
                if ((f361a instanceof C0075cu) || (f361a instanceof C0065ck)) {
                    C0059ce.m206c();
                }
                d[(en[9] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                e[(en[9] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case -4:
                if ((f361a instanceof C0075cu) || (f361a instanceof C0065ck)) {
                    C0059ce.m206c();
                }
                d[(en[34] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                e[(en[34] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case -3:
                if ((f361a instanceof C0075cu) || (f361a instanceof C0065ck)) {
                    C0059ce.m206c();
                }
                d[(en[24] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                e[(en[24] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case 35:
                d[(en[37] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                e[(en[37] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case 42:
                d[(en[22] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                e[(en[22] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case 48:
                d[(en[10] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                e[(en[10] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case 49:
                if (f361a == C0065ck.b || (f361a == C0075cu.f383a && bk && !C0060cf.a().bj)) {
                    d[(en[3] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    e[(en[3] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                }
                break;
            case 50:
                if (f361a == C0065ck.b || (f361a == C0075cu.f383a && bk && !C0060cf.a().bj)) {
                    d[(en[2] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    e[(en[2] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                }
                break;
            case 51:
                if (f361a == C0065ck.b || (f361a == C0075cu.f383a && bk && !C0060cf.a().bj)) {
                    d[(en[13] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    e[(en[13] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                }
                break;
            case 52:
                if (f361a == C0065ck.b || (f361a == C0075cu.f383a && bk && !C0060cf.a().bj)) {
                    d[(en[24] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    e[(en[24] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                }
                break;
            case 53:
                if (f361a == C0065ck.b || (f361a == C0075cu.f383a && bk && !C0060cf.a().bj)) {
                    d[(en[9] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    e[(en[9] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                }
                break;
            case 54:
                if (f361a == C0065ck.b || (f361a == C0075cu.f383a && bk && !C0060cf.a().bj)) {
                    d[(en[34] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    e[(en[34] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                }
                break;
            case 55:
                d[(en[12] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                e[(en[12] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case 56:
                if (f361a == C0065ck.b || (f361a == C0075cu.f383a && bk && !C0060cf.a().bj)) {
                    d[(en[1] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    e[(en[1] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                }
                break;
            case 57:
                d[(en[29] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                e[(en[29] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.AbstractRunnableC0046bs
    public final void d(int i2, int i3) {
        be = (en[10] ^ ij) ^ ij;
        if (C0007ag.j(i2 - dS) >= ((en[22] ^ ij) ^ ij) || C0007ag.j(i3 - dY) >= ((en[22] ^ ij) ^ ij)) {
            bw = (en[10] ^ ij) ^ ij;
            bg = (en[3] ^ ij) ^ ij;
            bd = (en[3] ^ ij) ^ ij;
        }
        dP = i2;
        dJ = i3;
        int i4 = in + ((en[3] ^ ij) ^ ij);
        in = i4;
        if (i4 > ((en[13] ^ ij) ^ ij)) {
            in = (en[10] ^ ij) ^ ij;
        }
        f353a[in] = new aR(i2, i3);
    }

    public static void a(String str, C0063ci c0063ci, C0063ci c0063ci2) {
        f356a.a(str, c0063ci, (C0063ci) null, c0063ci2);
        f356a.eH();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b(int i2, int i3, int i4) {
        if (aJ) {
            return (en[10] ^ ij) ^ ij;
        }
        int i5 = i2 == ((en[3] ^ ij) ^ ij) ? (en[10] ^ ij) ^ ij : (en[3] ^ ij) ^ ij;
        if (this.el[i5] != ((en[11] ^ ij) ^ ij)) {
            return (en[10] ^ ij) ^ ij;
        }
        this.el[i5] = (en[10] ^ ij) ^ ij;
        this.eu[i5] = i3;
        this.et[i5] = i4;
        return (en[3] ^ ij) ^ ij;
    }

    public static void cu() {
        for (int i2 = (en[10] ^ ij) ^ ij; i2 < d.length; i2++) {
            d[i2] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0073cs() {
        cl = x();
        dj = w();
        aB.ez = C0026az.p.k() + ((en[1] ^ ij) ^ ij);
        f350a = new cM();
        f345a = new C0002ab();
        new cT(Y.b("\u001e6\u001b\u0015\u001a5\u001d\u001f\u001d\u0005"));
        df = cl / ((en[2] ^ ij) ^ ij);
        dA = dj / ((en[2] ^ ij) ^ ij);
        if (hasPointerEvents()) {
            cS = (en[3] ^ ij) ^ ij;
            if (cl >= ((en[4] ^ ij) ^ ij)) {
                br = (en[3] ^ ij) ^ ij;
            }
            if (cl < ((en[5] ^ ij) ^ ij)) {
                bo = (en[3] ^ ij) ^ ij;
            }
        }
        f356a = new aQ();
        if (dj <= ((en[6] ^ ij) ^ ij)) {
            C0001aa.bC = (en[7] ^ ij) ^ ij;
            aB.ey = (en[8] ^ ij) ^ ij;
        }
        f357a = this;
        System.gc();
        a = new C0001aa();
        if (!aJ) {
            if (f354a == null) {
                f354a = new Image[(en[2] ^ ij) ^ ij][(en[9] ^ ij) ^ ij];
                for (int i2 = (en[10] ^ ij) ^ ij; i2 < ((en[2] ^ ij) ^ ij); i2++) {
                    for (int i3 = (en[10] ^ ij) ^ ij; i3 < ((en[9] ^ ij) ^ ij); i3++) {
                        f354a[i2][i3] = bQ.b(new StringBuffer().append(Y.b("G\u0010A\u0003")).append(i2).append(i3).append(Y.b("F\u0005\u0000\u0000")).toString());
                    }
                }
            }
            this.eu = new int[(en[2] ^ ij) ^ ij];
            this.et = new int[(en[2] ^ ij) ^ ij];
            this.el = new int[(en[2] ^ ij) ^ ij];
            int[] iArr = this.el;
            int i4 = (en[10] ^ ij) ^ ij;
            int[] iArr2 = this.el;
            int i5 = (en[3] ^ ij) ^ ij;
            int i6 = (en[11] ^ ij) ^ ij;
            iArr2[i5] = i6;
            iArr[i4] = i6;
        }
        cs();
        aa = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0014A\u0018\u001b\t"));
        int iC = C0008ah.c(C0008ah.a);
        if (iC != ((en[11] ^ ij) ^ ij)) {
            bQ.bB = iC;
        }
        if (bQ.bB == ((en[12] ^ ij) ^ ij) && (C0008ah.d(Y.b("\u000e\u0014\u0005\u0002")) == null || C0008ah.d(Y.b("\u000e\u0014\u0005\u0002")) == "")) {
            aa = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0010\t\f\u0006A\u0018\u001b\t"));
        }
        W = new cT(Y.b("\u001e1\u000b\u0005\u001d\u0002'\u001f\f\u0014\u001a\u0002"));
        X = new cT(Y.b("\u001e1\u000b%\u001d\u0002\"\u000e\u0001\u0001"));
        o = new cT(Y.b("\u001e1\u000b\u0005\u001d\u0002!\n\u001b\u001c\u0001\t"));
        for (int i7 = (en[10] ^ ij) ^ ij; i7 < ((en[13] ^ ij) ^ ij); i7++) {
            l[i7] = bQ.b(new StringBuffer().append(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0010\u000b")).append(i7).append(Y.b("F\u0005\u0000\u0000")).toString());
        }
        aA.a(l[(en[10] ^ ij) ^ ij]);
        aA.d(l[(en[10] ^ ij) ^ ij]);
        aA.a(l[(en[3] ^ ij) ^ ij]);
        aA.d(l[(en[3] ^ ij) ^ ij]);
        C0002ab.bU = C0008ah.c(Y.b("\u0004\u001a\u0019 \u001a\u0004\u0002\u0007\u0001\u0016"));
        aJ = C0008ah.c(Y.b("\u0004\u001a\u0019 \u001a\u0004\u0002\u0007\u0001\u0016")) == ((en[3] ^ ij) ^ ij) ? (en[3] ^ ij) ^ ij : (en[10] ^ ij) ^ ij;
        C0075cu.dy = C0008ah.c(Y.b("\u001b\u0010\u001c\u0011\r\u0017\u0011\u0007\t\u0001")) != ((en[3] ^ ij) ^ ij) ? (en[3] ^ ij) ^ ij : (en[10] ^ ij) ^ ij;
        C0059ce.f289cu = C0008ah.c(Y.b("\u0001\u0006>\u0006\u0001\u000b\u0006.\u001d\u0007\u000f")) == ((en[3] ^ ij) ^ ij) ? (en[3] ^ ij) ^ ij : (en[10] ^ ij) ^ ij;
        C0059ce.bL = C0008ah.c(Y.b("\u0001\u0006>\u0006\u0001\u000b\u0006.\u001d\u0007\u000fU")) == ((en[3] ^ ij) ^ ij) ? (en[3] ^ ij) ^ ij : (en[10] ^ ij) ^ ij;
        C0007ag.Z();
        C0020at.cv();
        C0005ae.Z();
        C0002ab.cW = (en[14] ^ ij) ^ ij;
        if (((en[14] ^ ij) ^ ij) > cl) {
            C0002ab.cW = cl;
        }
        Z = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010AVPN\\\u001f\u0006\u0012"));
        for (int i8 = (en[10] ^ ij) ^ ij; i8 < ((en[12] ^ ij) ^ ij); i8++) {
            k[i8] = bQ.b(new StringBuffer().append(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fH\n\t\u0007\nG")).append(i8).append(Y.b("F\u0005\u0000\u0000")).toString());
            h[i8] = bQ.b(new StringBuffer().append(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fH\u001e\f\u001d\u0003\r\u0001A")).append(i8).append(Y.b("F\u0005\u0000\u0000")).toString());
        }
        f347a = new C0012al();
        f351a = new C0013am();
        f343a = new cK();
        f349a = new C0066cl();
        E.a();
    }

    public static void p(int i2) {
        try {
            int i3 = C0075cu.di;
            switch (i2) {
                case 0:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) + ((en[50] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = (ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij]) + ((en[20] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) + ((en[31] ^ ij) ^ ij);
                    ev[(en[13] ^ ij) ^ ij] = (ev[(en[2] ^ ij) ^ ij] - em[(en[13] ^ ij) ^ ij]) + ((en[33] ^ ij) ^ ij);
                    break;
                case 1:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) + ((en[47] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = (ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij]) + ((en[19] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = ev[(en[3] ^ ij) ^ ij] - ((en[73] ^ ij) ^ ij);
                    ev[(en[13] ^ ij) ^ ij] = ev[(en[2] ^ ij) ^ ij] - ((en[21] ^ ij) ^ ij);
                    break;
                case 2:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) + ((en[35] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = (ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij]) - ((en[15] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) - ((en[19] ^ ij) ^ ij);
                    ev[(en[13] ^ ij) ^ ij] = (ev[(en[2] ^ ij) ^ ij] - em[(en[13] ^ ij) ^ ij]) - ((en[22] ^ ij) ^ ij);
                    ev[(en[24] ^ ij) ^ ij] = ev[(en[13] ^ ij) ^ ij] - em[(en[24] ^ ij) ^ ij];
                    break;
                case 3:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) + ((en[22] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = ev[(en[10] ^ ij) ^ ij] + ((en[36] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) - ((en[22] ^ ij) ^ ij);
                    break;
                case 4:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) + ((en[74] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij];
                    ev[(en[2] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) - ((en[20] ^ ij) ^ ij);
                    ev[(en[13] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) - ((en[36] ^ ij) ^ ij);
                    break;
                case 5:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) + ((en[19] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = (ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij]) + ((en[22] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) + ((en[7] ^ ij) ^ ij);
                    ev[(en[13] ^ ij) ^ ij] = (ev[(en[2] ^ ij) ^ ij] - em[(en[13] ^ ij) ^ ij]) + ((en[33] ^ ij) ^ ij);
                    break;
                case 6:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) + ((en[18] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = (ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij]) - ((en[31] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) + ((en[22] ^ ij) ^ ij);
                    ev[(en[13] ^ ij) ^ ij] = (ev[(en[2] ^ ij) ^ ij] - em[(en[13] ^ ij) ^ ij]) + ((en[7] ^ ij) ^ ij);
                    ev[(en[24] ^ ij) ^ ij] = (ev[(en[13] ^ ij) ^ ij] - em[(en[24] ^ ij) ^ ij]) + ((en[7] ^ ij) ^ ij);
                    break;
                case 7:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) + ((en[20] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = (ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij]) + ((en[7] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) + ((en[20] ^ ij) ^ ij);
                    ev[(en[13] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) - ((en[22] ^ ij) ^ ij);
                    break;
                case 8:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - ((en[75] ^ ij) ^ ij)) + ((en[35] ^ ij) ^ ij);
                    if (C0023aw.f175h == ((en[75] ^ ij) ^ ij)) {
                        int[] iArr = ev;
                        int i4 = (en[10] ^ ij) ^ ij;
                        iArr[i4] = iArr[i4] - ((en[18] ^ ij) ^ ij);
                    }
                    ev[(en[3] ^ ij) ^ ij] = (ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij]) - ((en[22] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) + ((en[19] ^ ij) ^ ij);
                    ev[(en[13] ^ ij) ^ ij] = (ev[(en[2] ^ ij) ^ ij] - em[(en[13] ^ ij) ^ ij]) + ((en[22] ^ ij) ^ ij);
                    break;
                case 9:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) + ((en[18] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = (ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij]) + ((en[76] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) + ((en[33] ^ ij) ^ ij);
                    ev[(en[13] ^ ij) ^ ij] = ev[(en[2] ^ ij) ^ ij] - em[(en[13] ^ ij) ^ ij];
                    break;
                case 10:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) - ((en[77] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = (ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij]) - ((en[22] ^ ij) ^ ij);
                    break;
                case 11:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) + ((en[15] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = (ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij]) + ((en[9] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) - ((en[7] ^ ij) ^ ij);
                    break;
                case 12:
                    ev[(en[10] ^ ij) ^ ij] = i3 + ((en[19] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = ev[(en[10] ^ ij) ^ ij] - ((en[19] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = ev[(en[3] ^ ij) ^ ij] - ((en[19] ^ ij) ^ ij);
                    break;
                case 13:
                    ev[(en[10] ^ ij) ^ ij] = i3 - ((en[36] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = ev[(en[10] ^ ij) ^ ij];
                    break;
                case 14:
                case 17:
                case 18:
                default:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) + ((en[78] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = (ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij]) + ((en[33] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) + ((en[33] ^ ij) ^ ij);
                    ev[(en[13] ^ ij) ^ ij] = (ev[(en[2] ^ ij) ^ ij] - em[(en[13] ^ ij) ^ ij]) + ((en[73] ^ ij) ^ ij);
                    break;
                case 15:
                    ev[(en[10] ^ ij) ^ ij] = i3 - ((en[20] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = ev[(en[10] ^ ij) ^ ij] - ((en[36] ^ ij) ^ ij);
                    break;
                case 16:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) + ((en[78] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = (ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij]) + ((en[33] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) + ((en[33] ^ ij) ^ ij);
                    ev[(en[13] ^ ij) ^ ij] = (ev[(en[2] ^ ij) ^ ij] - em[(en[13] ^ ij) ^ ij]) + ((en[73] ^ ij) ^ ij);
                    break;
                case 19:
                    ev[(en[10] ^ ij) ^ ij] = (i3 - em[(en[10] ^ ij) ^ ij]) + ((en[35] ^ ij) ^ ij);
                    ev[(en[3] ^ ij) ^ ij] = (ev[(en[10] ^ ij) ^ ij] - em[(en[3] ^ ij) ^ ij]) - ((en[15] ^ ij) ^ ij);
                    ev[(en[2] ^ ij) ^ ij] = (ev[(en[3] ^ ij) ^ ij] - em[(en[2] ^ ij) ^ ij]) - ((en[19] ^ ij) ^ ij);
                    ev[(en[13] ^ ij) ^ ij] = (ev[(en[2] ^ ij) ^ ij] - em[(en[13] ^ ij) ^ ij]) - ((en[22] ^ ij) ^ ij);
                    ev[(en[24] ^ ij) ^ ij] = ev[(en[13] ^ ij) ^ ij] - em[(en[24] ^ ij) ^ ij];
                    break;
            }
        } catch (Exception e2) {
            for (int i5 = (en[10] ^ ij) ^ ij; i5 < ev.length; i5++) {
                ev[i5] = (en[3] ^ ij) ^ ij;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void cf() {
        try {
            C0059ce.aU = (en[10] ^ ij) ^ ij;
            C0059ce.ca = (en[10] ^ ij) ^ ij;
            aY.a();
            cK.bk = (en[10] ^ ij) ^ ij;
            C0023aw.dP = (en[10] ^ ij) ^ ij;
            C0023aw.dJ = (en[10] ^ ij) ^ ij;
            C0059ce.cu();
            C0075cu.cP();
            C0075cu.cu();
            cB.bZ();
            C0075cu.b.b.hE();
            C0075cu.f381a.b.hE();
            C0075cu.f381a.n = null;
            aE.c = null;
            C0064cj.bj = (en[10] ^ ij) ^ ij;
            C0075cu.l((en[11] ^ ij) ^ ij, (en[11] ^ ij) ^ ij);
            C0075cu.f372ac.removeAllElements();
            C0075cu.iR = (en[18] ^ ij) ^ ij;
            f345a.dj = (en[10] ^ ij) ^ ij;
            f345a.cS = cS ? (en[11] ^ ij) ^ ij : (en[10] ^ ij) ^ ij;
            f345a.cr();
            b = null;
            C0075cu.dz = (en[3] ^ ij) ^ ij;
            C0062ch.S.removeAllElements();
            C0075cu.E.removeAllElements();
            C0075cu.C.removeAllElements();
            C0075cu.aa.removeAllElements();
            C0023aw.f174y.removeAllElements();
            C0056cb.s.removeAllElements();
            C0068cn.s.removeAllElements();
            C0069co.J.removeAllElements();
            f350a.aJ = (en[10] ^ ij) ^ ij;
            f345a.aJ = (en[10] ^ ij) ^ ij;
            f345a.h.removeAllElements();
            if (f345a.f138a != null) {
                f345a.f138a.bg = (en[10] ^ ij) ^ ij;
            }
            C0015ao.a().dZ();
            C0015ao.b().dZ();
        } catch (Exception e2) {
        }
        C0012al.bp = (en[3] ^ ij) ^ ij;
        C0012al.dS = (en[11] ^ ij) ^ ij;
        C0012al.bm = (en[3] ^ ij) ^ ij;
        if (C0012al.dq == ((en[11] ^ ij) ^ ij)) {
            f351a.cv();
        } else {
            if (f347a == null) {
                f347a = new C0012al();
            }
            f347a.cv();
        }
        System.gc();
    }

    public static void s(aA aAVar) {
        if (ac != null) {
            aAVar.a(ac, cK, ca, (en[10] ^ ij) ^ ij);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hl() {
        this.cU = (en[3] ^ ij) ^ ij;
    }

    public static void a(aA aAVar, int i2, int i3, int i4, int i5, int i6, int i7) {
        aAVar.U(i2);
        int i8 = C0075cu.iW;
        int i9 = i8;
        if (i8 > dj) {
            i9 = dj;
        }
        aAVar.c((en[10] ^ ij) ^ ij, i4 - (i7 != 0 ? i9 >> i7 : (en[10] ^ ij) ^ ij), i5, i6 + (i7 != 0 ? i9 >> i7 : (en[10] ^ ij) ^ ij));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void j(String str) {
        f356a.a(str, (C0063ci) null, new C0063ci(aM.cm, f357a, (en[91] ^ ij) ^ ij, (Object) null), (C0063ci) null);
        f344a = f356a;
        f356a.aJ = (en[3] ^ ij) ^ ij;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v61, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v64, types: [boolean] */
    static {
        hk();
        aJ = en[10];
        ab = 0L;
        bk = en[3];
        cS = en[10];
        e = new boolean[en[7]];
        f352f = new boolean[en[7]];
        d = new boolean[en[7]];
        f353a = new aR[en[24]];
        new Object();
        in = en[10];
        k = new Image[en[12]];
        h = new Image[en[12]];
        f358e = new cS("");
        f = new cT("");
        dw = en[11];
        bI = en[11];
        l = new Image[en[13]];
        i = new Image[en[13]];
        ik = en[11];
        ev = new int[en[9]];
        f346cR = en[10];
        int[] iArr = new int[en[13]];
        iArr[en[10]] = en[3];
        iArr[en[3]] = en[24];
        iArr[en[2]] = en[37];
        ej = iArr;
        new int[en[3]][en[10]] = en[11];
        aZ = 0L;
        new cT(Y.b("\u001e3\u0002\u001e<\u0000\n\u001b"));
        iq = en[10];
        ii = cl - en[15];
        V = new cT("");
        cR = en[10];
        new Random();
        aQ = en[3];
        im = en[7];
        ij = en[97];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void I(aA aAVar) {
        if (ad != null) {
            aAVar.a(ad, dd, cs, (en[10] ^ ij) ^ ij);
        }
        if (cO) {
            if (ih % ((en[39] ^ ij) ^ ij) == 0) {
                cQ = (en[3] ^ ij) ^ ij;
            }
            if (cQ) {
                int i2 = cG + ((en[3] ^ ij) ^ ij);
                cG = i2;
                if (i2 == ((en[22] ^ ij) ^ ij)) {
                    cG = (en[10] ^ ij) ^ ij;
                    cQ = (en[10] ^ ij) ^ ij;
                }
                if (cG % ((en[2] ^ ij) ^ ij) == 0) {
                    aAVar.U((en[40] ^ ij) ^ ij);
                    aAVar.c((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
                }
            }
        }
    }

    public final void keyReleased(int i2) {
        cb = (en[10] ^ ij) ^ ij;
        switch (i2) {
            case -39:
            case -2:
                d[(en[1] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case -38:
            case -1:
                d[(en[2] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case -22:
            case -7:
                d[(en[25] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                f352f[(en[25] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case -21:
            case -6:
                d[(en[0] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                f352f[(en[0] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case -5:
            case 10:
                d[(en[9] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                f352f[(en[9] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case -4:
                d[(en[34] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case -3:
                d[(en[24] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case 35:
                d[(en[37] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                f352f[(en[37] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case 42:
                d[(en[22] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                f352f[(en[22] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case 48:
                d[(en[10] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                f352f[(en[10] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case 49:
                if (f361a == C0075cu.f383a && bk && !C0060cf.a().bj) {
                    d[(en[3] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                    f352f[(en[3] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    break;
                }
                break;
            case 50:
                if (f361a == C0075cu.f383a && bk && !C0060cf.a().bj) {
                    d[(en[2] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                    f352f[(en[2] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    break;
                }
                break;
            case 51:
                if (f361a == C0075cu.f383a && bk && !C0060cf.a().bj) {
                    d[(en[13] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                    f352f[(en[13] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    break;
                }
                break;
            case 52:
                if (f361a == C0075cu.f383a && bk && !C0060cf.a().bj) {
                    d[(en[24] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                    f352f[(en[24] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    break;
                }
                break;
            case 53:
                if (f361a == C0075cu.f383a && bk && !C0060cf.a().bj) {
                    d[(en[9] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                    f352f[(en[9] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    break;
                }
                break;
            case 54:
                if (f361a == C0075cu.f383a && bk && !C0060cf.a().bj) {
                    d[(en[34] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                    f352f[(en[34] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    break;
                }
                break;
            case 55:
                d[(en[12] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                f352f[(en[12] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
            case 56:
                if (f361a == C0075cu.f383a && bk && !C0060cf.a().bj) {
                    d[(en[1] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                    f352f[(en[1] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                    break;
                }
                break;
            case 57:
                d[(en[29] ^ ij) ^ ij] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
                f352f[(en[29] ^ ij) ^ ij] = ((en[3] ^ ij) ^ ij) == true ? 1 : 0;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void l(int i2) {
        try {
            if (D.N) {
                return;
            }
            aE = (en[3] ^ ij) ^ ij;
            if (ik == ((en[0] ^ ij) ^ ij)) {
                C0056cb.cu = C0023aw.er - ((en[18] ^ ij) ^ ij);
            } else {
                C0056cb.cu = C0023aw.er - ((en[6] ^ ij) ^ ij);
            }
            C0007ag.k(new StringBuffer().append(Y.b("\u0004\u001a\u000f\u0003H\u0007\u0015O\u0001\u0011SG")).append(i2).append(Y.b("\u0005\u0014\u001eG!!OO")).append(C0023aw.f175h).toString());
            C0056cb.Z();
            o(i2);
            if ((C0023aw.f173do == i2 && C0023aw.dJ == C0023aw.dP) || i2 == ((en[11] ^ ij) ^ ij)) {
                return;
            }
            cF = (en[0] ^ ij) ^ ij;
            C0023aw.f173do = (byte) i2;
            C0023aw.dJ = (byte) C0023aw.dP;
            int[] iArr = new int[(en[9] ^ ij) ^ ij];
            iArr[(en[10] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
            iArr[(en[3] ^ ij) ^ ij] = (en[2] ^ ij) ^ ij;
            iArr[(en[2] ^ ij) ^ ij] = (en[13] ^ ij) ^ ij;
            iArr[(en[13] ^ ij) ^ ij] = (en[12] ^ ij) ^ ij;
            iArr[(en[24] ^ ij) ^ ij] = (en[1] ^ ij) ^ ij;
            ep = iArr;
            ek = new int[(en[9] ^ ij) ^ ij];
            at = new int[(en[9] ^ ij) ^ ij];
            ik = i2;
            cO = (en[10] ^ ij) ^ ij;
            g = null;
            ad = null;
            n = null;
            switch (ik) {
                case 0:
                    n = bQ.a(Y.b("G\u0017\tH\u000b\u0004\u000b\f\u0007\u0001@\u0017\u0006\u0002"));
                    int[] iArr2 = new int[(en[24] ^ ij) ^ ij];
                    iArr2[(en[10] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr2[(en[3] ^ ij) ^ ij] = (en[13] ^ ij) ^ ij;
                    iArr2[(en[2] ^ ij) ^ ij] = (en[9] ^ ij) ^ ij;
                    iArr2[(en[13] ^ ij) ^ ij] = (en[12] ^ ij) ^ ij;
                    ep = iArr2;
                    f346cR = (en[24] ^ ij) ^ ij;
                    if (C0023aw.dP == ((en[2] ^ ij) ^ ij)) {
                        cF = (en[1] ^ ij) ^ ij;
                    }
                    break;
                case 1:
                    cF = (en[12] ^ ij) ^ ij;
                    f346cR = (en[24] ^ ij) ^ ij;
                    break;
                case 2:
                    int[] iArr3 = new int[(en[9] ^ ij) ^ ij];
                    iArr3[(en[10] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr3[(en[3] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr3[(en[2] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr3[(en[13] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr3[(en[24] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    ek = iArr3;
                    int[] iArr4 = new int[(en[9] ^ ij) ^ ij];
                    iArr4[(en[10] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr4[(en[3] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr4[(en[2] ^ ij) ^ ij] = (en[2] ^ ij) ^ ij;
                    iArr4[(en[13] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr4[(en[24] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    at = iArr4;
                    f346cR = (en[9] ^ ij) ^ ij;
                    break;
                case 3:
                    f346cR = (en[13] ^ ij) ^ ij;
                    break;
                case 4:
                    C0056cb.l((en[13] ^ ij) ^ ij);
                    int[] iArr5 = new int[(en[9] ^ ij) ^ ij];
                    iArr5[(en[10] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr5[(en[3] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr5[(en[2] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr5[(en[13] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr5[(en[24] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    ek = iArr5;
                    int[] iArr6 = new int[(en[9] ^ ij) ^ ij];
                    iArr6[(en[10] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr6[(en[3] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr6[(en[2] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr6[(en[13] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr6[(en[24] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    at = iArr6;
                    f346cR = (en[24] ^ ij) ^ ij;
                    break;
                case 5:
                    f346cR = (en[24] ^ ij) ^ ij;
                    break;
                case 6:
                    int[] iArr7 = new int[(en[9] ^ ij) ^ ij];
                    iArr7[(en[10] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr7[(en[3] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr7[(en[2] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr7[(en[13] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr7[(en[24] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    ek = iArr7;
                    int[] iArr8 = new int[(en[9] ^ ij) ^ ij];
                    iArr8[(en[10] ^ ij) ^ ij] = (en[2] ^ ij) ^ ij;
                    iArr8[(en[3] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr8[(en[2] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr8[(en[13] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr8[(en[24] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    at = iArr8;
                    f346cR = (en[9] ^ ij) ^ ij;
                    break;
                case 7:
                    f346cR = (en[24] ^ ij) ^ ij;
                    break;
                case 8:
                    cF = (en[1] ^ ij) ^ ij;
                    f346cR = (en[24] ^ ij) ^ ij;
                    break;
                case 9:
                    C0056cb.l((en[29] ^ ij) ^ ij);
                    f346cR = (en[24] ^ ij) ^ ij;
                    break;
                case 10:
                    f346cR = (en[2] ^ ij) ^ ij;
                    break;
                case 11:
                    cF = (en[12] ^ ij) ^ ij;
                    ep[(en[2] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    f346cR = (en[13] ^ ij) ^ ij;
                    break;
                case 12:
                    int[] iArr9 = new int[(en[9] ^ ij) ^ ij];
                    iArr9[(en[10] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr9[(en[3] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr9[(en[2] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr9[(en[13] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr9[(en[24] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    ek = iArr9;
                    int[] iArr10 = new int[(en[9] ^ ij) ^ ij];
                    iArr10[(en[10] ^ ij) ^ ij] = (en[2] ^ ij) ^ ij;
                    iArr10[(en[3] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr10[(en[2] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr10[(en[13] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr10[(en[24] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    at = iArr10;
                    f346cR = (en[13] ^ ij) ^ ij;
                    break;
                case 13:
                    f346cR = (en[2] ^ ij) ^ ij;
                    break;
                case 14:
                case 17:
                case 18:
                default:
                    int[] iArr11 = new int[(en[24] ^ ij) ^ ij];
                    iArr11[(en[10] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr11[(en[3] ^ ij) ^ ij] = (en[13] ^ ij) ^ ij;
                    iArr11[(en[2] ^ ij) ^ ij] = (en[9] ^ ij) ^ ij;
                    iArr11[(en[13] ^ ij) ^ ij] = (en[12] ^ ij) ^ ij;
                    ep = iArr11;
                    f346cR = (en[24] ^ ij) ^ ij;
                    break;
                case 15:
                    C0007ag.k(Y.b(" 0\"+"));
                    f346cR = (en[2] ^ ij) ^ ij;
                    break;
                case 16:
                    int[] iArr12 = new int[(en[24] ^ ij) ^ ij];
                    iArr12[(en[10] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr12[(en[3] ^ ij) ^ ij] = (en[13] ^ ij) ^ ij;
                    iArr12[(en[2] ^ ij) ^ ij] = (en[9] ^ ij) ^ ij;
                    iArr12[(en[13] ^ ij) ^ ij] = (en[12] ^ ij) ^ ij;
                    ep = iArr12;
                    f346cR = (en[24] ^ ij) ^ ij;
                    break;
                case 19:
                    int[] iArr13 = new int[(en[9] ^ ij) ^ ij];
                    iArr13[(en[10] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr13[(en[3] ^ ij) ^ ij] = (en[2] ^ ij) ^ ij;
                    iArr13[(en[2] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr13[(en[13] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr13[(en[24] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    ek = iArr13;
                    int[] iArr14 = new int[(en[9] ^ ij) ^ ij];
                    iArr14[(en[10] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr14[(en[3] ^ ij) ^ ij] = (en[2] ^ ij) ^ ij;
                    iArr14[(en[2] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr14[(en[13] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr14[(en[24] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    at = iArr14;
                    f346cR = (en[9] ^ ij) ^ ij;
                    break;
            }
            if (i2 <= ((en[64] ^ ij) ^ ij)) {
                cn = C0033bf.cx[ik];
            } else {
                try {
                    String string = new StringBuffer().append(Y.b("G\u0017\tH\n")).append(ik).append((en[13] ^ ij) ^ ij).append(Y.b("F\u0005\u0000\u0000")).toString();
                    if (C0023aw.dP != 0) {
                        string = new StringBuffer().append(Y.b("G\u0017\tH\n")).append(ik).append((en[13] ^ ij) ^ ij).append(Y.b("E")).append(C0023aw.dP).append(Y.b("F\u0005\u0000\u0000")).toString();
                    }
                    int[] iArr15 = new int[(en[3] ^ ij) ^ ij];
                    Image imageA = bQ.a(string);
                    imageA.getRGB(iArr15, (en[10] ^ ij) ^ ij, (en[3] ^ ij) ^ ij, aA.c(imageA) / ((en[2] ^ ij) ^ ij), (en[10] ^ ij) ^ ij, (en[3] ^ ij) ^ ij, (en[3] ^ ij) ^ ij);
                    cn = iArr15[(en[10] ^ ij) ^ ij];
                } catch (Exception e2) {
                    cn = C0033bf.cx[C0033bf.cx.length - ((en[3] ^ ij) ^ ij)];
                }
            }
            eq = new int[C0033bf.cx.length];
            eh = new int[C0033bf.cx.length];
            for (int i3 = (en[10] ^ ij) ^ ij; i3 < C0033bf.cx.length; i3++) {
                eq[i3] = C0033bf.cx[i3];
                eh[i3] = C0033bf.cx[i3];
            }
            if (aJ) {
                f348ab = bQ.a(Y.b("G\u0017\tH\nSAA\u0018\u001b\t"));
                return;
            }
            g = new Image[f346cR];
            eo = new int[f346cR];
            em = new int[f346cR];
            eh = new int[f346cR];
            eq = new int[f346cR];
            if (C0023aw.dP == ((en[18] ^ ij) ^ ij)) {
                g[(en[10] ^ ij) ^ ij] = bQ.a(Y.b("G\u0017\tH\nTB_F\u0005\u0000\u0000"));
                g[(en[3] ^ ij) ^ ij] = bQ.a(Y.b("G\u0017\tH\nTB_F\u0005\u0000\u0000"));
                g[(en[2] ^ ij) ^ ij] = bQ.a(Y.b("G\u0017\tH\n]@BY[\u001e\t\u000f"));
                g[(en[13] ^ ij) ^ ij] = bQ.a(Y.b("G\u0017\tH\n\\AA\u0018\u001b\t"));
                for (int i4 = (en[10] ^ ij) ^ ij; i4 < f346cR; i4++) {
                    if (g[i4] != null) {
                        int[] iArr16 = new int[(en[3] ^ ij) ^ ij];
                        g[i4].getRGB(iArr16, (en[10] ^ ij) ^ ij, (en[3] ^ ij) ^ ij, aA.c(g[i4]) / ((en[2] ^ ij) ^ ij), (en[10] ^ ij) ^ ij, (en[3] ^ ij) ^ ij, (en[3] ^ ij) ^ ij);
                        eq[i4] = iArr16[(en[10] ^ ij) ^ ij];
                        int[] iArr17 = new int[(en[3] ^ ij) ^ ij];
                        g[i4].getRGB(iArr17, (en[10] ^ ij) ^ ij, (en[3] ^ ij) ^ ij, aA.c(g[i4]) / ((en[2] ^ ij) ^ ij), aA.e(g[i4]) - ((en[3] ^ ij) ^ ij), (en[3] ^ ij) ^ ij, (en[3] ^ ij) ^ ij);
                        eh[i4] = iArr17[(en[10] ^ ij) ^ ij];
                        eo[i4] = aA.a(g[i4]);
                        em[i4] = aA.d(g[i4]);
                    } else if (f346cR > ((en[3] ^ ij) ^ ij)) {
                        g[i4] = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\n")).append(ik).append(Y.b("X[\u001e\t\u000f")).toString());
                        eo[i4] = aA.a(g[i4]);
                        em[i4] = aA.d(g[i4]);
                    }
                }
            } else {
                for (int i5 = (en[10] ^ ij) ^ ij; i5 < f346cR; i5++) {
                    String string2 = new StringBuffer().append(Y.b("G\u0017\tH\n")).append(ik).append(i5).append(Y.b("F\u0005\u0000\u0000")).toString();
                    if (C0023aw.dP != 0) {
                        string2 = new StringBuffer().append(Y.b("G\u0017\tH\n")).append(ik).append(i5).append(Y.b("E")).append(C0023aw.dP).append(Y.b("F\u0005\u0000\u0000")).toString();
                    }
                    g[i5] = bQ.a(string2);
                    if (g[i5] != null) {
                        int[] iArr18 = new int[(en[3] ^ ij) ^ ij];
                        g[i5].getRGB(iArr18, (en[10] ^ ij) ^ ij, (en[3] ^ ij) ^ ij, aA.c(g[i5]) / ((en[2] ^ ij) ^ ij), (en[10] ^ ij) ^ ij, (en[3] ^ ij) ^ ij, (en[3] ^ ij) ^ ij);
                        eq[i5] = iArr18[(en[10] ^ ij) ^ ij];
                        int[] iArr19 = new int[(en[3] ^ ij) ^ ij];
                        g[i5].getRGB(iArr19, (en[10] ^ ij) ^ ij, (en[3] ^ ij) ^ ij, aA.c(g[i5]) / ((en[2] ^ ij) ^ ij), aA.e(g[i5]) - ((en[3] ^ ij) ^ ij), (en[3] ^ ij) ^ ij, (en[3] ^ ij) ^ ij);
                        eh[i5] = iArr19[(en[10] ^ ij) ^ ij];
                        eo[i5] = aA.a(g[i5]);
                        em[i5] = aA.d(g[i5]);
                    } else if (f346cR > ((en[3] ^ ij) ^ ij)) {
                        g[i5] = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\n")).append(ik).append(Y.b("X[\u001e\t\u000f")).toString());
                        eo[i5] = aA.a(g[i5]);
                        em[i5] = aA.d(g[i5]);
                    }
                }
            }
            p(ik);
            C0007ag.k(Y.b("]"));
            int[] iArr20 = new int[(en[9] ^ ij) ^ ij];
            iArr20[(en[10] ^ ij) ^ ij] = (C0075cu.bF / ((en[2] ^ ij) ^ ij)) - ((en[19] ^ ij) ^ ij);
            iArr20[(en[3] ^ ij) ^ ij] = (C0075cu.bF / ((en[2] ^ ij) ^ ij)) + ((en[19] ^ ij) ^ ij);
            iArr20[(en[2] ^ ij) ^ ij] = (C0075cu.bF / ((en[2] ^ ij) ^ ij)) - ((en[18] ^ ij) ^ ij);
            iArr20[(en[13] ^ ij) ^ ij] = (C0075cu.bF / ((en[2] ^ ij) ^ ij)) - ((en[36] ^ ij) ^ ij);
            iArr20[(en[24] ^ ij) ^ ij] = (C0075cu.bF / ((en[2] ^ ij) ^ ij)) - ((en[47] ^ ij) ^ ij);
            er = iArr20;
            int[] iArr21 = new int[(en[9] ^ ij) ^ ij];
            iArr21[(en[10] ^ ij) ^ ij] = (en[74] ^ ij) ^ ij;
            iArr21[(en[3] ^ ij) ^ ij] = (en[18] ^ ij) ^ ij;
            iArr21[(en[2] ^ ij) ^ ij] = (en[35] ^ ij) ^ ij;
            iArr21[(en[13] ^ ij) ^ ij] = (en[79] ^ ij) ^ ij;
            iArr21[(en[24] ^ ij) ^ ij] = (en[36] ^ ij) ^ ij;
            es = iArr21;
            i = null;
            if (ik != 0) {
                if (ik == ((en[2] ^ ij) ^ ij)) {
                    ad = bQ.a(Y.b("G\u0017\tH\u001b\u0010\u001c_F\u0005\u0000\u0000"));
                    dd = (C0075cu.bF / ((en[2] ^ ij) ^ ij)) + ((en[33] ^ ij) ^ ij);
                    cs = ev[(en[24] ^ ij) ^ ij] - ((en[19] ^ ij) ^ ij);
                    C0023aw.y = bQ.a(Y.b("G\u00019\u0006\u001c\u0000\u0000@\u001f\u0001\u001d"));
                } else if (ik == ((en[65] ^ ij) ^ ij)) {
                    C0023aw.y = bQ.a(Y.b("G\u00019\u0006\u001c\u0000\u0000@\u001f\u0014\u001a\u0002\u001a:\u0014\u0003\u0007\u00021TZ"));
                } else if (ik == ((en[24] ^ ij) ^ ij)) {
                    ad = bQ.a(Y.b("G\u0017\tH\u001b\u0010\u001c]F\u0005\u0000\u0000"));
                    dd = (C0075cu.bF / ((en[2] ^ ij) ^ ij)) + ((en[31] ^ ij) ^ ij);
                    cs = ev[(en[13] ^ ij) ^ ij];
                } else if (ik == ((en[12] ^ ij) ^ ij)) {
                    ad = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001c\\")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    ac = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001c[")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    dd = C0075cu.bF - (C0075cu.bF / ((en[13] ^ ij) ^ ij));
                    cs = ev[(en[13] ^ ij) ^ ij] - ((en[36] ^ ij) ^ ij);
                    cK = dd - ((en[18] ^ ij) ^ ij);
                    ca = ev[(en[13] ^ ij) ^ ij] - ((en[31] ^ ij) ^ ij);
                } else if (ik == ((en[34] ^ ij) ^ ij)) {
                    ad = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001cZ")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    ac = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001cY")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    dd = C0075cu.bF - (C0075cu.bF / ((en[13] ^ ij) ^ ij));
                    cs = ev[(en[24] ^ ij) ^ ij];
                    cK = dd - ((en[18] ^ ij) ^ ij);
                    ca = ev[(en[24] ^ ij) ^ ij] + ((en[20] ^ ij) ^ ij);
                } else if (i2 == ((en[9] ^ ij) ^ ij)) {
                    ad = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001cW")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    ac = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001cX")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    dd = (C0075cu.bF / ((en[2] ^ ij) ^ ij)) - ((en[33] ^ ij) ^ ij);
                    cs = ev[(en[13] ^ ij) ^ ij] + ((en[20] ^ ij) ^ ij);
                    cK = (C0075cu.bF / ((en[2] ^ ij) ^ ij)) + ((en[20] ^ ij) ^ ij);
                    ca = ev[(en[13] ^ ij) ^ ij] - ((en[31] ^ ij) ^ ij);
                } else if (ik == ((en[1] ^ ij) ^ ij) && C0023aw.f175h < ((en[73] ^ ij) ^ ij)) {
                    ad = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001cV")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    ac = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001c^X")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    dd = (C0075cu.bF / ((en[2] ^ ij) ^ ij)) - ((en[31] ^ ij) ^ ij);
                    cs = ev[(en[13] ^ ij) ^ ij] + ((en[15] ^ ij) ^ ij);
                    cK = (C0075cu.bF / ((en[2] ^ ij) ^ ij)) + ((en[20] ^ ij) ^ ij);
                    ca = ev[(en[13] ^ ij) ^ ij] + ((en[22] ^ ij) ^ ij);
                } else if (i2 == ((en[29] ^ ij) ^ ij)) {
                    ad = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001c^Y")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    ac = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001c^Z")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    dd = C0075cu.bF - (C0075cu.bF / ((en[13] ^ ij) ^ ij));
                    cs = ev[(en[24] ^ ij) ^ ij] + ((en[20] ^ ij) ^ ij);
                    cK = dd - ((en[36] ^ ij) ^ ij);
                    ca = ev[(en[24] ^ ij) ^ ij] + ((en[19] ^ ij) ^ ij);
                } else if (i2 == ((en[22] ^ ij) ^ ij)) {
                    ad = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001c^[")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    ac = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001c^\\")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    dd = C0075cu.bF - (C0075cu.bF / ((en[13] ^ ij) ^ ij));
                    cs = ev[(en[3] ^ ij) ^ ij] - ((en[31] ^ ij) ^ ij);
                    cK = dd - ((en[36] ^ ij) ^ ij);
                    ca = ev[(en[3] ^ ij) ^ ij];
                } else if (i2 == ((en[37] ^ ij) ^ ij)) {
                    ad = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001c^]")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    ac = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\nTC\\")).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    dd = (C0075cu.bF / ((en[2] ^ ij) ^ ij)) - ((en[31] ^ ij) ^ ij);
                    cs = ev[(en[2] ^ ij) ^ ij] - ((en[31] ^ ij) ^ ij);
                } else if (i2 == ((en[0] ^ ij) ^ ij)) {
                    int[] iArr22 = new int[(en[9] ^ ij) ^ ij];
                    iArr22[(en[10] ^ ij) ^ ij] = (en[39] ^ ij) ^ ij;
                    iArr22[(en[3] ^ ij) ^ ij] = (en[80] ^ ij) ^ ij;
                    iArr22[(en[2] ^ ij) ^ ij] = (en[81] ^ ij) ^ ij;
                    iArr22[(en[13] ^ ij) ^ ij] = (en[35] ^ ij) ^ ij;
                    iArr22[(en[24] ^ ij) ^ ij] = (en[82] ^ ij) ^ ij;
                    es = iArr22;
                } else if (i2 == ((en[64] ^ ij) ^ ij)) {
                    int[] iArr23 = new int[(en[12] ^ ij) ^ ij];
                    iArr23[(en[10] ^ ij) ^ ij] = (en[73] ^ ij) ^ ij;
                    iArr23[(en[3] ^ ij) ^ ij] = (en[80] ^ ij) ^ ij;
                    iArr23[(en[2] ^ ij) ^ ij] = (en[82] ^ ij) ^ ij;
                    iArr23[(en[13] ^ ij) ^ ij] = (en[5] ^ ij) ^ ij;
                    iArr23[(en[24] ^ ij) ^ ij] = (en[38] ^ ij) ^ ij;
                    iArr23[(en[9] ^ ij) ^ ij] = (en[83] ^ ij) ^ ij;
                    iArr23[(en[34] ^ ij) ^ ij] = (en[84] ^ ij) ^ ij;
                    er = iArr23;
                    int[] iArr24 = new int[(en[12] ^ ij) ^ ij];
                    iArr24[(en[10] ^ ij) ^ ij] = ev[(en[2] ^ ij) ^ ij] + ((en[9] ^ ij) ^ ij);
                    iArr24[(en[3] ^ ij) ^ ij] = ev[(en[2] ^ ij) ^ ij] - ((en[20] ^ ij) ^ ij);
                    iArr24[(en[2] ^ ij) ^ ij] = ev[(en[2] ^ ij) ^ ij] - ((en[33] ^ ij) ^ ij);
                    iArr24[(en[13] ^ ij) ^ ij] = ev[(en[2] ^ ij) ^ ij] - ((en[31] ^ ij) ^ ij);
                    iArr24[(en[24] ^ ij) ^ ij] = ev[(en[2] ^ ij) ^ ij] - ((en[33] ^ ij) ^ ij);
                    iArr24[(en[9] ^ ij) ^ ij] = ev[(en[2] ^ ij) ^ ij];
                    iArr24[(en[34] ^ ij) ^ ij] = ev[(en[2] ^ ij) ^ ij] - ((en[19] ^ ij) ^ ij);
                    es = iArr24;
                    i = new Image[(en[12] ^ ij) ^ ij];
                    for (int i6 = (en[10] ^ ij) ^ ij; i6 < i.length; i6++) {
                        int i7 = (en[6] ^ ij) ^ ij;
                        if (i6 == ((en[3] ^ ij) ^ ij) || i6 == ((en[13] ^ ij) ^ ij)) {
                            i7 = (en[85] ^ ij) ^ ij;
                        }
                        i[i6] = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001c")).append(i7).append(Y.b("F\u0005\u0000\u0000")).toString());
                    }
                } else if (i2 == ((en[65] ^ ij) ^ ij)) {
                    int[] iArr25 = new int[(en[9] ^ ij) ^ ij];
                    iArr25[(en[10] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr25[(en[3] ^ ij) ^ ij] = (en[2] ^ ij) ^ ij;
                    iArr25[(en[2] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr25[(en[13] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr25[(en[24] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    ek = iArr25;
                    int[] iArr26 = new int[(en[9] ^ ij) ^ ij];
                    iArr26[(en[10] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr26[(en[3] ^ ij) ^ ij] = (en[2] ^ ij) ^ ij;
                    iArr26[(en[2] ^ ij) ^ ij] = (en[3] ^ ij) ^ ij;
                    iArr26[(en[13] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    iArr26[(en[24] ^ ij) ^ ij] = (en[10] ^ ij) ^ ij;
                    at = iArr26;
                    f346cR = (en[9] ^ ij) ^ ij;
                } else {
                    ad = null;
                    ac = null;
                    ad = bQ.a(new StringBuffer().append(Y.b("G\u0017\tH\u001b\u0010\u001c")).append(i2).append(C0023aw.dP == 0 ? "" : new StringBuffer().append(Y.b("E")).append(C0023aw.dP).toString()).append(Y.b("F\u0005\u0000\u0000")).toString());
                    if (bQ.a(new StringBuffer().append(Y.b("G\u00019\u0006\u001c\u0000\u0000@\u001f\u0014\u001a\u0002\u001a:\u0014\u0003\u0007\u00021")).append(i2).toString()) != null) {
                        C0023aw.y = bQ.a(new StringBuffer().append(Y.b("G\u00019\u0006\u001c\u0000\u0000@\u001f\u0014\u001a\u0002\u001a:\u0014\u0003\u0007\u00021")).append(i2).toString());
                    }
                    dd = C0075cu.bF - (C0075cu.bF / ((en[13] ^ ij) ^ ij));
                    cs = ev[(en[2] ^ ij) ^ ij] - ((en[31] ^ ij) ^ ij);
                }
            }
            aG = (en[10] ^ ij) ^ ij;
            aG = (en[3] ^ ij) ^ ij;
        } catch (Exception e3) {
            aE = (en[10] ^ ij) ^ ij;
        }
    }

    public static void bZ() {
        if (C0015ao.b().i()) {
            return;
        }
        C0007ag.k(new StringBuffer().append(Y.b("!%\\ZH")).append(hero69.N).append(Y.b("H%!5<E@RH")).append(hero69.bF).toString());
        C0015ao.b().d(hero69.N, hero69.bF);
    }

    public static void A(aA aAVar) {
        aAVar.g(-aAVar.l(), -aAVar.p());
        aAVar.g((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij);
        aAVar.e((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
        aAVar.g(-C0075cu.iR, -C0075cu.iW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void cQ() {
        C0059ce.aU = (en[3] ^ ij) ^ ij;
    }

    public static void o(int i2) {
        for (int i3 = (en[10] ^ ij) ^ ij; i3 < ej.length; i3++) {
            if (i2 == ej[i3] && C0007ag.e((en[10] ^ ij) ^ ij, (en[2] ^ ij) ^ ij) == 0) {
                C0056cb.l((en[10] ^ ij) ^ ij);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void k(String str) {
        f356a.a(str, (C0063ci) null, new C0063ci(aM.cm, f357a, (en[91] ^ ij) ^ ij, (Object) null), (C0063ci) null);
        f344a = f356a;
        f356a.aJ = (en[3] ^ ij) ^ ij;
    }

    public static void cv() {
        if (C0015ao.a().i()) {
            return;
        }
        C0015ao.a().d(hero69.Q, hero69.bH);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.AbstractRunnableC0046bs
    public final void e(int i2, int i3) {
        be = (en[10] ^ ij) ^ ij;
        aC = (en[10] ^ ij) ^ ij;
        cR = (en[3] ^ ij) ^ ij;
        bg = (en[3] ^ ij) ^ ij;
        bw = (en[10] ^ ij) ^ ij;
        bd = (en[10] ^ ij) ^ ij;
        aZ = System.currentTimeMillis();
        dM = i2;
        dL = i3;
        dS = i2;
        dY = i3;
        dP = i2;
        dJ = i3;
    }

    public static void a(aA aAVar, int i2, int i3, int i4, int i5) {
        try {
            int i6 = i2 - ((en[3] ^ ij) ^ ij);
            if (i6 == g.length - ((en[3] ^ ij) ^ ij) && (C0075cu.m227a().dl || C0075cu.m227a().ck)) {
                aAVar.U(C0075cu.m227a().jf);
                aAVar.c((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
                if (ik == ((en[2] ^ ij) ^ ij) || ik == ((en[24] ^ ij) ^ ij) || ik == ((en[12] ^ ij) ^ ij)) {
                    I(aAVar);
                    s(aAVar);
                }
                if (!C0075cu.m227a().ck || aJ) {
                    return;
                }
                bB.C(aAVar);
                return;
            }
            if (g == null || g[i6] == null) {
                return;
            }
            if (ek[i6] != 0) {
                int[] iArr = ek;
                iArr[i6] = iArr[i6] + at[i6];
            }
            int i7 = C0075cu.iW;
            int i8 = i7;
            if (i7 > dj) {
                i8 = dj;
            }
            if (ep[i6] != 0) {
                for (int i9 = -(((C0075cu.iR + ek[i6]) >> ep[i6]) % eo[i6]); i9 < C0075cu.bF; i9 += eo[i6]) {
                    aAVar.a(g[i6], i9, ev[i6] - (i3 > 0 ? i8 >> i3 : (en[10] ^ ij) ^ ij), (en[10] ^ ij) ^ ij);
                }
            } else {
                for (int i10 = (en[10] ^ ij) ^ ij; i10 < C0075cu.bF; i10 += eo[i6]) {
                    aAVar.a(g[i6], i10, ev[i6] - (i3 > 0 ? i8 >> i3 : (en[10] ^ ij) ^ ij), (en[10] ^ ij) ^ ij);
                }
            }
            if (i4 != ((en[11] ^ ij) ^ ij)) {
                if (i6 == f346cR - ((en[3] ^ ij) ^ ij)) {
                    a(aAVar, i4, (en[10] ^ ij) ^ ij, -(i8 >> i3), C0075cu.bF, ev[i6], i3);
                } else {
                    a(aAVar, i4, (en[10] ^ ij) ^ ij, ev[i6 - ((en[3] ^ ij) ^ ij)] + em[i6 - ((en[3] ^ ij) ^ ij)], C0075cu.bF, ev[i6] - (ev[i6 - ((en[3] ^ ij) ^ ij)] + em[i6 - ((en[3] ^ ij) ^ ij)]), i3);
                }
            }
            if (i5 != ((en[11] ^ ij) ^ ij)) {
                if (i6 == 0) {
                    a(aAVar, i5, (en[10] ^ ij) ^ ij, ev[i6] + em[i6], C0075cu.bF, C0075cu.bD - (ev[i6] + em[i6]), i3);
                } else {
                    a(aAVar, i5, (en[10] ^ ij) ^ ij, ev[i6] + em[i6], C0075cu.bF, (ev[i6 - ((en[3] ^ ij) ^ ij)] - (ev[i6] + em[i6])) + ((en[36] ^ ij) ^ ij), i3);
                }
            }
            if (f361a == C0075cu.f383a) {
                if (i2 == ((en[3] ^ ij) ^ ij) && ik == ((en[37] ^ ij) ^ ij) && C0023aw.dP == 0) {
                    aAVar.a(ac, (-(C0075cu.iR >> ep[(en[10] ^ ij) ^ ij])) + ((en[38] ^ ij) ^ ij), (ev[(en[10] ^ ij) ^ ij] + ((en[31] ^ ij) ^ ij)) - (i8 >> ((en[2] ^ ij) ^ ij)), C0033bf.bB);
                }
                if (i2 == ((en[3] ^ ij) ^ ij) && ik == ((en[25] ^ ij) ^ ij)) {
                    aAVar.a(g[(en[3] ^ ij) ^ ij], (-(C0075cu.iR >> ep[(en[10] ^ ij) ^ ij])) + ((C0023aw.bC * ((en[30] ^ ij) ^ ij)) / ((en[24] ^ ij) ^ ij)), (ev[(en[10] ^ ij) ^ ij] - (i8 >> ((en[13] ^ ij) ^ ij))) + ((en[31] ^ ij) ^ ij), (en[10] ^ ij) ^ ij);
                    aAVar.b(g[(en[3] ^ ij) ^ ij], (en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, eo[(en[3] ^ ij) ^ ij], em[(en[3] ^ ij) ^ ij], (en[2] ^ ij) ^ ij, (-(C0075cu.iR >> ep[(en[10] ^ ij) ^ ij])) + ((C0023aw.bC * ((en[30] ^ ij) ^ ij)) / ((en[24] ^ ij) ^ ij)) + eo[(en[3] ^ ij) ^ ij], (ev[(en[10] ^ ij) ^ ij] - (i8 >> ((en[13] ^ ij) ^ ij))) + ((en[31] ^ ij) ^ ij), (en[10] ^ ij) ^ ij);
                }
                if (i2 == ((en[13] ^ ij) ^ ij) && C0023aw.f175h == ((en[3] ^ ij) ^ ij)) {
                    for (int i11 = (en[10] ^ ij) ^ ij; i11 < C0023aw.er / aA.d(n); i11++) {
                        aAVar.a(n, (-(C0075cu.iR >> ep[(en[2] ^ ij) ^ ij])) + ((en[26] ^ ij) ^ ij), (i11 * aA.d(n)) - (i8 >> ((en[13] ^ ij) ^ ij)), (en[10] ^ ij) ^ ij);
                    }
                }
            }
            C0068cn.a(aAVar, -((C0075cu.iR + ek[i6]) >> ep[i6]), (ev[i6] + em[i6]) - (i8 >> i3), i6);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void cE() {
        for (int i2 = (en[10] ^ ij) ^ ij; i2 < e.length; i2++) {
            e[i2] = ((en[10] ^ ij) ^ ij) == true ? 1 : 0;
        }
        aC = (en[10] ^ ij) ^ ij;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void cC() {
        bw = (en[10] ^ ij) ^ ij;
        bg = (en[10] ^ ij) ^ ij;
        cR = (en[10] ^ ij) ^ ij;
        aC = (en[10] ^ ij) ^ ij;
        be = (en[10] ^ ij) ^ ij;
        C0075cu.m227a().bn = 0L;
        C0075cu.m227a().aL = (en[10] ^ ij) ^ ij;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public static boolean m224e(int i2, int i3) {
        if (i2 >= C0075cu.iR && i2 <= C0075cu.iR + C0075cu.bF && i3 >= C0075cu.iW && i3 <= C0075cu.iW + C0075cu.bD + ((en[31] ^ ij) ^ ij)) {
            return (en[3] ^ ij) ^ ij;
        }
        return (en[10] ^ ij) ^ ij;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.AbstractRunnableC0046bs
    public final void h(int i2, int i3) {
        if (!bd) {
            be = (en[3] ^ ij) ^ ij;
        }
        bg = (en[10] ^ ij) ^ ij;
        aC = (en[3] ^ ij) ^ ij;
        bd = (en[10] ^ ij) ^ ij;
        bw = (en[3] ^ ij) ^ ij;
        aB.bP = (en[11] ^ ij) ^ ij;
        dP = i2;
        dJ = i3;
    }

    public static C0073cs a() {
        return f357a;
    }

    public static void C(aA aAVar) {
        aAVar.g(-aAVar.l(), -aAVar.p());
        aAVar.e((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
    }

    public final void paint(Graphics graphics) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        il += (en[3] ^ ij) ^ ij;
        if (jCurrentTimeMillis - ba >= 1000) {
            ig = il;
            il = (en[10] ^ ij) ^ ij;
            ba = jCurrentTimeMillis;
        }
        this.f355a.a = graphics;
        X.removeAllElements();
        if (f361a != null) {
            f361a.C(this.f355a);
        }
        this.f355a.g(-this.f355a.l(), -this.f355a.p());
        this.f355a.e((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
        if (f345a.aJ) {
            f345a.C(this.f355a);
            if (b != null && b.aJ) {
                b.C(this.f355a);
            }
            if (f345a.f100a != null && f345a.f100a.bj) {
                f345a.f100a.ad(this.f355a);
            }
            if (b != null && b.f100a != null && b.f100a.bj) {
                b.f100a.ad(this.f355a);
            }
        }
        if (C0075cu.aD) {
            C0007ag.C(this.f355a);
        }
        cB.C(this.f355a);
        if (f344a != null) {
            f344a.C(this.f355a);
        } else if (f350a.aJ) {
            C(this.f355a);
            f350a.ak(this.f355a);
        }
        C0075cu.b.ai(this.f355a);
        C0075cu.f381a.ai(this.f355a);
        if (C0075cu.m227a().f399a != null) {
            C0075cu.m227a().f399a.Y(this.f355a);
        }
        if (aE.c != null) {
            aE.c.C(this.f355a);
        }
        aA aAVar = this.f355a;
        if (aE.b == null && !C0059ce.m206c().bq && !C0059ce.m206c().bn) {
            try {
                if (bX.aC && ((bX.bC <= C0075cu.iR || bX.bC >= C0075cu.iR + C0075cu.bF || bX.bH <= C0075cu.iW || bX.bH >= C0075cu.iW + C0075cu.bD) && ih % ((en[22] ^ ij) ^ ij) >= ((en[9] ^ ij) ^ ij) && aE.c == null && aE.b == null && !f345a.aJ && bX.bf)) {
                    int i2 = bX.bC - C0059ce.m206c().gV;
                    int i3 = bX.bH - C0059ce.m206c().gq;
                    int i4 = (en[10] ^ ij) ^ ij;
                    int i5 = (en[10] ^ ij) ^ ij;
                    int i6 = (en[10] ^ ij) ^ ij;
                    if (i2 <= 0 || i3 < 0) {
                        if (i2 >= 0 && i3 < 0) {
                            if (C0007ag.j(i2) >= C0007ag.j(i3)) {
                                i4 = C0075cu.bF - ((en[22] ^ ij) ^ ij);
                                i5 = (C0075cu.bD / ((en[2] ^ ij) ^ ij)) + ((en[31] ^ ij) ^ ij);
                                if (cS) {
                                    i5 = (C0075cu.bD / ((en[2] ^ ij) ^ ij)) + ((en[22] ^ ij) ^ ij);
                                }
                                i6 = (en[10] ^ ij) ^ ij;
                            } else {
                                i4 = C0075cu.bF / ((en[2] ^ ij) ^ ij);
                                i5 = (en[22] ^ ij) ^ ij;
                                i6 = (en[34] ^ ij) ^ ij;
                            }
                        }
                    } else if (C0007ag.j(i2) >= C0007ag.j(i3)) {
                        i4 = C0075cu.bF - ((en[22] ^ ij) ^ ij);
                        i5 = (C0075cu.bD / ((en[2] ^ ij) ^ ij)) + ((en[31] ^ ij) ^ ij);
                        if (cS) {
                            i5 = (C0075cu.bD / ((en[2] ^ ij) ^ ij)) + ((en[22] ^ ij) ^ ij);
                        }
                        i6 = (en[10] ^ ij) ^ ij;
                    } else {
                        i4 = C0075cu.bF / ((en[2] ^ ij) ^ ij);
                        i5 = C0075cu.bD - ((en[22] ^ ij) ^ ij);
                        i6 = (en[9] ^ ij) ^ ij;
                    }
                    if (i2 >= 0 || i3 < 0) {
                        if (i2 <= 0 && i3 < 0) {
                            if (C0007ag.j(i2) >= C0007ag.j(i3)) {
                                i4 = (en[22] ^ ij) ^ ij;
                                i5 = (C0075cu.bD / ((en[2] ^ ij) ^ ij)) + ((en[31] ^ ij) ^ ij);
                                if (cS) {
                                    i5 = (C0075cu.bD / ((en[2] ^ ij) ^ ij)) + ((en[22] ^ ij) ^ ij);
                                }
                                i6 = (en[13] ^ ij) ^ ij;
                            } else {
                                i4 = C0075cu.bF / ((en[2] ^ ij) ^ ij);
                                i5 = (en[22] ^ ij) ^ ij;
                                i6 = (en[34] ^ ij) ^ ij;
                            }
                        }
                    } else if (C0007ag.j(i2) >= C0007ag.j(i3)) {
                        i4 = (en[22] ^ ij) ^ ij;
                        i5 = (C0075cu.bD / ((en[2] ^ ij) ^ ij)) + ((en[31] ^ ij) ^ ij);
                        if (cS) {
                            i5 = (C0075cu.bD / ((en[2] ^ ij) ^ ij)) + ((en[22] ^ ij) ^ ij);
                        }
                        i6 = (en[13] ^ ij) ^ ij;
                    } else {
                        i4 = C0075cu.bF / ((en[2] ^ ij) ^ ij);
                        i5 = C0075cu.bD - ((en[22] ^ ij) ^ ij);
                        i6 = (en[9] ^ ij) ^ ij;
                    }
                    C0075cu.n(aAVar);
                    aAVar.b(C0075cu.aj, (en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, (en[25] ^ ij) ^ ij, (en[64] ^ ij) ^ ij, i6, i4, i5, C0033bf.cu);
                }
            } catch (Exception e2) {
            }
            if (f350a.bD == 0 && bX.bi && aE.f45b == null && !C0059ce.ca && f361a == C0075cu.m227a() && (!f345a.aJ || f345a.cJ == 0)) {
                if (bX.bf) {
                    aAVar.g(-C0075cu.iR, -C0075cu.iW);
                }
                if (bX.dn == 0) {
                    aAVar.a(C0002ab.e, bX.bC - ((en[7] ^ ij) ^ ij), bX.bH, (en[10] ^ ij) ^ ij);
                }
                if (bX.dn == ((en[3] ^ ij) ^ ij)) {
                    aAVar.b(C0002ab.e, (en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, (en[17] ^ ij) ^ ij, (en[64] ^ ij) ^ ij, (en[2] ^ ij) ^ ij, bX.bC + ((en[7] ^ ij) ^ ij), bX.bH, C0033bf.bH);
                }
                if (bX.bw) {
                    aAVar.a(cF.ba, bX.bC, bX.bH, (en[13] ^ ij) ^ ij);
                }
                aAVar.g(-aAVar.l(), -aAVar.p());
            }
        }
        if (aE.b != null) {
            aE.b.C(this.f355a);
        }
        for (int i7 = (en[10] ^ ij) ^ ij; i7 < AbstractC0045br.F.size(); i7++) {
            AbstractC0045br abstractC0045br = (AbstractC0045br) AbstractC0045br.F.elementAt(i7);
            if ((abstractC0045br instanceof aE) && !abstractC0045br.equals(aE.c) && !abstractC0045br.equals(aE.b)) {
                abstractC0045br.C(this.f355a);
            }
        }
        if (f344a != null) {
            f344a.C(this.f355a);
        }
        if (C0059ce.aU || cK.bk || C0012al.aC || C0066cl.aJ) {
            aA aAVar2 = this.f355a;
            C(aAVar2);
            aAVar2.U((en[10] ^ ij) ^ ij);
            aAVar2.c((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
            aAVar2.a(cK.bb, cl / ((en[2] ^ ij) ^ ij), (dj / ((en[2] ^ ij) ^ ij)) - ((en[30] ^ ij) ^ ij), C0033bf.bB);
            a(df, (dj / ((en[2] ^ ij) ^ ij)) + ((en[30] ^ ij) ^ ij), aAVar2);
            C0026az.u.b(aAVar2, new StringBuffer().append(aM.dd).append(cK.g > 0 ? new StringBuffer().append(Y.b("H")).append((int) cK.g).append(Y.b("\u001b")).toString() : "").toString(), cl / ((en[2] ^ ij) ^ ij), dj / ((en[2] ^ ij) ^ ij), (en[2] ^ ij) ^ ij);
            if (im > 0 && cK.g <= 0 && bQ.a() - aW >= 1000) {
                int i8 = im - ((en[3] ^ ij) ^ ij);
                im = i8;
                if (i8 == 0) {
                    im = (en[7] ^ ij) ^ ij;
                }
                aW = bQ.a();
            }
        }
        C(this.f355a);
        C0068cn.I(this.f355a);
        if (bb && !bt) {
            if (f361a == f343a || f361a == f347a || f361a == f351a) {
                this.f355a.a(Z, (en[9] ^ ij) ^ ij, (en[9] ^ ij) ^ ij, (en[10] ^ ij) ^ ij);
            }
            if (f361a == C0010aj.f155a) {
                this.f355a.a(Z, df, (en[9] ^ ij) ^ ij, (en[10] ^ ij) ^ ij);
            }
        }
        for (int i9 = (en[10] ^ ij) ^ ij; i9 < V.size(); i9++) {
            String str = (String) V.elementAt(i9);
            C0026az.B.b(this.f355a, str, cl, (dj - this.gW) - (i9 * this.gW), (en[3] ^ ij) ^ ij);
            C0026az.u.b(this.f355a, str, cl - ((en[3] ^ ij) ^ ij), ((dj - this.gW) - (i9 * this.gW)) - ((en[3] ^ ij) ^ ij), (en[3] ^ ij) ^ ij);
        }
        C(this.f355a);
        int i10 = dj / ((en[24] ^ ij) ^ ij);
        if (f361a != null && (f361a instanceof C0075cu) && gw != null) {
            this.f355a.e((en[15] ^ ij) ^ ij, i10, cl - ((en[47] ^ ij) ^ ij), C0026az.d.k() + ((en[2] ^ ij) ^ ij));
            C0026az.A.b(this.f355a, gw, ii, i10 + ((en[3] ^ ij) ^ ij), (en[10] ^ ij) ^ ij);
            C0026az.N.b(this.f355a, gw, ii, i10, (en[10] ^ ij) ^ ij);
            this.f355a.e((en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, cl, dj);
        }
        C(this.f355a);
        C0026az c0026az = C0026az.l;
        if (ig < ((en[20] ^ ij) ^ ij)) {
            c0026az = C0026az.e;
        } else if (ig < ((en[19] ^ ij) ^ ij)) {
            c0026az = C0026az.N;
        }
        c0026az.b(this.f355a, String.valueOf(ig), (en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, C0026az.f177F);
    }

    public final void sizeChanged(int i2, int i3) {
    }

    /* JADX WARN: Code duplicated, block: B:301:0x0e2c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.AbstractRunnableC0046bs
    public final void dj() {
        if (dw == ((en[3] ^ ij) ^ ij) && ay < bQ.a()) {
            ay = bQ.a();
            dw = (en[11] ^ ij) ^ ij;
            C0059ce.aU = (en[10] ^ ij) ^ ij;
            f344a = null;
            cB.bZ();
            bQ.a((en[3] ^ ij) ^ ij);
        }
        if (dw == ((en[2] ^ ij) ^ ij) && ay < bQ.a() && ih % ((en[2] ^ ij) ^ ij) == 0 && f361a != null) {
            if (f361a == C0075cu.m227a()) {
                if (C0059ce.aU) {
                    C0059ce.aU = (en[10] ^ ij) ^ ij;
                }
                if (C0012al.aC) {
                    C0012al.aC = (en[10] ^ ij) ^ ij;
                }
            }
            if (C0020at.u.size() > 0) {
                C0014an.a().w(((bI) C0020at.u.elementAt((en[10] ^ ij) ^ ij)).bH);
                C0020at.u.removeElementAt((en[10] ^ ij) ^ ij);
            }
            C0069co.T.size();
        }
        if (bQ.a() > this.aU) {
            this.aU += 1000;
            iq = (en[10] ^ ij) ^ ij;
        }
        iq += (en[3] ^ ij) ^ ij;
        if (f.size() > 0 && gw == null) {
            gw = (String) f.elementAt((en[10] ^ ij) ^ ij);
            ii = cl - ((en[15] ^ ij) ^ ij);
            bI = (en[11] ^ ij) ^ ij;
            f.removeElementAt((en[10] ^ ij) ^ ij);
        }
        if (ih % ((en[9] ^ ij) ^ ij) == 0) {
            ab = bQ.a();
        }
        if (bQ.a() > this.aV) {
            this.aV += 1000;
            io = (en[10] ^ ij) ^ ij;
        }
        io += (en[3] ^ ij) ^ ij;
        W.removeAllElements();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C0075cu.aD) {
            C0007ag.cv();
        }
        if (jCurrentTimeMillis - aY < 780 || cP) {
            cP = (en[10] ^ ij) ^ ij;
        } else {
            aY = jCurrentTimeMillis;
            cP = (en[3] ^ ij) ^ ij;
        }
        if (jCurrentTimeMillis - aX < 7800 || cT) {
            cT = (en[10] ^ ij) ^ ij;
        } else {
            aX = jCurrentTimeMillis;
            cT = (en[3] ^ ij) ^ ij;
        }
        if (f360bg > 0) {
            f360bg -= (en[3] ^ ij) ^ ij;
        }
        int i2 = ih + ((en[3] ^ ij) ^ ij);
        ih = i2;
        if (i2 > ((en[16] ^ ij) ^ ij)) {
            if (System.currentTimeMillis() - aZ > 20000 && f361a == f343a) {
                hero69.f545a.ho();
            }
            ih = (en[10] ^ ij) ^ ij;
        }
        if (f361a != null) {
            if (aE.b != null) {
                aE.b.Z();
                aE.b.ev();
            } else if (aE.c != null) {
                aE.c.Z();
                aE.c.ev();
            } else if (f344a != null) {
                f344a.Z();
            } else if (f350a.aJ) {
                f350a.hY();
                f350a.ia();
            } else if (f345a.aJ) {
                f345a.cn();
                if (b(f345a.bH, (en[10] ^ ij) ^ ij, f345a.bF, f345a.bD)) {
                    cV = (en[10] ^ ij) ^ ij;
                }
                if (b != null && b.aJ) {
                    b.cn();
                    if (b(b.bH, (en[10] ^ ij) ^ ij, b.bF, b.bD)) {
                        cV = (en[3] ^ ij) ^ ij;
                    }
                }
                if (b == null || !cV) {
                    f345a.de();
                } else {
                    b.de();
                }
                if (f345a.f100a != null && f345a.f100a.bj) {
                    f345a.cg();
                } else if (b != null && b.f100a != null && b.f100a.bj) {
                    b.cg();
                } else if ((b(f345a.bH, (en[10] ^ ij) ^ ij, f345a.bF, f345a.bD) && b != null) || b == null) {
                    f345a.de();
                } else if (b != null && b.aJ && b(b.bH, (en[10] ^ ij) ^ ij, b.bF, b.bD)) {
                    b.de();
                }
                if (b(f345a.bH + f345a.bF, (en[10] ^ ij) ^ ij, cl - (f345a.bF << ((en[3] ^ ij) ^ ij)), f345a.bD) && aC && f345a.aG) {
                    f345a.cx();
                }
            }
            if (!bt) {
                f361a.bZ();
            }
            if (!f345a.aJ && aE.b == null) {
                f361a.dj();
            }
            if (C0059ce.m206c().f287a != null && f361a == C0075cu.f383a) {
                short s = C0059ce.m206c().f287a.i;
                int i3 = C0059ce.m206c().f287a.bC;
                bX.bf = (en[10] ^ ij) ^ ij;
                bX.dn = (en[10] ^ ij) ^ ij;
                bX.bB = (en[10] ^ ij) ^ ij;
                bX.bi = (en[3] ^ ij) ^ ij;
                bX.aC = (en[3] ^ ij) ^ ij;
                if (f350a.aJ && s > 0) {
                    bX.bi = (en[10] ^ ij) ^ ij;
                }
                switch (s) {
                    case 0:
                        if (aE.c == null && C0059ce.m206c().hw != ((en[17] ^ ij) ^ ij)) {
                            if (i3 == 0 && C0023aw.w.size() != 0) {
                                bX.bC = ((C0025ay) C0023aw.w.elementAt((en[10] ^ ij) ^ ij)).j - ((en[18] ^ ij) ^ ij);
                                bX.bH = ((C0025ay) C0023aw.w.elementAt((en[10] ^ ij) ^ ij)).k + ((en[19] ^ ij) ^ ij);
                                bX.bf = (en[3] ^ ij) ^ ij;
                            }
                            if (i3 == ((en[3] ^ ij) ^ ij)) {
                                bX.l((en[10] ^ ij) ^ ij);
                            }
                            if (i3 == ((en[2] ^ ij) ^ ij)) {
                                bX.Z();
                            }
                            if (i3 == ((en[13] ^ ij) ^ ij)) {
                                if (!f345a.aJ) {
                                    bX.Z();
                                } else if (f345a.dj == 0) {
                                    if (f345a.f81a == null) {
                                        bX.bC = f345a.cF + (f345a.cb / ((en[2] ^ ij) ^ ij));
                                        bX.bH = f345a.cc + ((en[20] ^ ij) ^ ij);
                                    } else if (f350a.bD != 0) {
                                        bX.bC = f345a.cF + ((en[21] ^ ij) ^ ij);
                                        bX.bH = f345a.cc + ((en[15] ^ ij) ^ ij);
                                    }
                                } else if (f345a.dj == ((en[3] ^ ij) ^ ij)) {
                                    bX.bC = f345a.df + ((en[22] ^ ij) ^ ij);
                                    bX.bH = (en[23] ^ ij) ^ ij;
                                }
                            }
                            if (i3 == ((en[24] ^ ij) ^ ij)) {
                                if (f345a.aJ) {
                                    bX.bC = f345a.m.dm + ((en[9] ^ ij) ^ ij);
                                    bX.bH = f345a.m.dn + ((en[9] ^ ij) ^ ij);
                                } else if (f350a.aJ) {
                                    bX.bC = cl / ((en[2] ^ ij) ^ ij);
                                    bX.bH = dj - ((en[20] ^ ij) ^ ij);
                                } else {
                                    bX.Z();
                                }
                            }
                            if (i3 == ((en[9] ^ ij) ^ ij)) {
                                bX.Z();
                            }
                        } else {
                            bX.bC = cl / ((en[2] ^ ij) ^ ij);
                            bX.bH = dj - ((en[7] ^ ij) ^ ij);
                        }
                        break;
                    case 1:
                        if (aE.c == null && C0059ce.m206c().hw != ((en[17] ^ ij) ^ ij)) {
                            if (i3 == 0) {
                                if (C0023aw.i()) {
                                    bX.l((en[10] ^ ij) ^ ij);
                                } else {
                                    bX.cv();
                                }
                            }
                            if (i3 == ((en[3] ^ ij) ^ ij)) {
                                if (!C0023aw.i()) {
                                    bX.l((en[3] ^ ij) ^ ij);
                                } else {
                                    bX.Z();
                                }
                            }
                        } else {
                            bX.bC = cl / ((en[2] ^ ij) ^ ij);
                            bX.bH = dj - ((en[7] ^ ij) ^ ij);
                        }
                        break;
                    case 2:
                        if (aE.c == null && C0059ce.m206c().hw != ((en[17] ^ ij) ^ ij)) {
                            if (i3 == 0) {
                                if (!C0023aw.i()) {
                                    bX.br = (en[3] ^ ij) ^ ij;
                                }
                                if (f345a.aJ) {
                                    if (bX.br) {
                                        if (bX.bo) {
                                            bX.bi = (en[10] ^ ij) ^ ij;
                                        } else {
                                            bX.bC = f345a.m.dm + ((en[9] ^ ij) ^ ij);
                                            bX.bH = f345a.m.dn + ((en[9] ^ ij) ^ ij);
                                        }
                                    } else if (f345a.dj == 0) {
                                        int i4 = dj > ((en[26] ^ ij) ^ ij) ? (en[7] ^ ij) ^ ij : (en[22] ^ ij) ^ ij;
                                        bX.bC = f345a.cF + (f345a.cb / ((en[2] ^ ij) ^ ij));
                                        bX.bH = (f345a.cc + f345a.cC) - i4;
                                    } else {
                                        bX.bC = f345a.df + ((en[22] ^ ij) ^ ij);
                                        bX.bH = (en[23] ^ ij) ^ ij;
                                    }
                                } else if (bX.br) {
                                    if (C0075cu.J() != C0023aw.f175h) {
                                        bX.l((en[10] ^ ij) ^ ij);
                                    } else if (!bX.k()) {
                                        bX.cv();
                                    }
                                    if (bX.br) {
                                        bX.bo = (en[3] ^ ij) ^ ij;
                                    }
                                } else {
                                    bX.bC = C0075cu.m227a().L.dm;
                                    bX.bH = C0075cu.m227a().L.dn + ((en[25] ^ ij) ^ ij);
                                    bX.dn = (en[3] ^ ij) ^ ij;
                                }
                                if (C0059ce.m206c().aF <= 0) {
                                    bX.bC = C0075cu.iE + ((en[9] ^ ij) ^ ij);
                                    bX.bH = C0075cu.iC + ((en[25] ^ ij) ^ ij);
                                    bX.bf = (en[10] ^ ij) ^ ij;
                                }
                            }
                            if (i3 == ((en[3] ^ ij) ^ ij)) {
                                bX.bi = (en[10] ^ ij) ^ ij;
                                bX.aC = (en[10] ^ ij) ^ ij;
                            }
                        } else {
                            bX.bC = cl / ((en[2] ^ ij) ^ ij);
                            bX.bH = dj - ((en[7] ^ ij) ^ ij);
                        }
                        break;
                    case 3:
                        if (aE.c != null || C0059ce.m206c().hw == ((en[17] ^ ij) ^ ij)) {
                            bX.bC = cl / ((en[2] ^ ij) ^ ij);
                            bX.bH = dj - ((en[7] ^ ij) ^ ij);
                        } else if (i3 != 0) {
                            bX.bi = (en[10] ^ ij) ^ ij;
                            bX.aC = (en[10] ^ ij) ^ ij;
                        } else {
                            if (f345a.aJ) {
                                if (!bX.bh) {
                                    bX.bC = ((f345a.cF + ((en[22] ^ ij) ^ ij)) + ((en[27] ^ ij) ^ ij)) - ((en[28] ^ ij) ^ ij);
                                    bX.bH = (en[23] ^ ij) ^ ij;
                                } else if (bX.bo) {
                                    bX.bi = (en[10] ^ ij) ^ ij;
                                } else {
                                    bX.bC = f345a.m.dm + ((en[9] ^ ij) ^ ij);
                                    bX.bH = f345a.m.dn + ((en[9] ^ ij) ^ ij);
                                }
                            } else if (bX.bh) {
                                if (C0075cu.J() != C0023aw.f175h) {
                                    bX.l((en[10] ^ ij) ^ ij);
                                } else if (!bX.k()) {
                                    bX.cv();
                                }
                                if (bX.br) {
                                    bX.bo = (en[3] ^ ij) ^ ij;
                                }
                            } else {
                                bX.bC = C0075cu.m227a().L.dm;
                                bX.bH = C0075cu.m227a().L.dn + ((en[25] ^ ij) ^ ij);
                                bX.dn = (en[3] ^ ij) ^ ij;
                            }
                            if (C0059ce.m206c().aF <= 0) {
                                bX.bC = C0075cu.iE + ((en[9] ^ ij) ^ ij);
                                bX.bH = C0075cu.iC + ((en[25] ^ ij) ^ ij);
                                bX.bf = (en[10] ^ ij) ^ ij;
                            }
                        }
                        break;
                    default:
                        if (C0059ce.m206c().f287a.i == ((en[29] ^ ij) ^ ij) && C0059ce.m206c().f287a.bC == ((en[2] ^ ij) ^ ij)) {
                            int i5 = (en[10] ^ ij) ^ ij;
                            while (true) {
                                if (i5 >= C0005ae.f146s.size()) {
                                    bX.bi = (en[10] ^ ij) ^ ij;
                                    bX.aC = (en[10] ^ ij) ^ ij;
                                } else {
                                    C0005ae c0005ae = (C0005ae) C0005ae.f146s.elementAt(i5);
                                    if (c0005ae.bD <= ((en[30] ^ ij) ^ ij)) {
                                        bX.bC = c0005ae.bF + (c0005ae.bH / ((en[2] ^ ij) ^ ij));
                                        bX.bH = c0005ae.bD + ((en[31] ^ ij) ^ ij);
                                        bX.bf = (en[3] ^ ij) ^ ij;
                                        bX.bi = (en[10] ^ ij) ^ ij;
                                        bX.aC = (en[3] ^ ij) ^ ij;
                                    } else {
                                        i5++;
                                    }
                                }
                            }
                        } else {
                            bX.bi = (en[10] ^ ij) ^ ij;
                            bX.aC = (en[10] ^ ij) ^ ij;
                        }
                        break;
                }
            } else {
                bX.bi = (en[10] ^ ij) ^ ij;
                bX.aC = (en[10] ^ ij) ^ ij;
            }
            int i6 = bX.dn == 0 ? (en[2] ^ ij) ^ ij : (en[32] ^ ij) ^ ij;
            if (bX.bs) {
                bX.bF += (en[3] ^ ij) ^ ij;
                if (bX.bB == 0) {
                    if (bX.bF == ((en[2] ^ ij) ^ ij)) {
                        bX.bC += i6 * ((en[2] ^ ij) ^ ij);
                        bX.bH -= (en[24] ^ ij) ^ ij;
                        bX.bw = (en[3] ^ ij) ^ ij;
                    }
                    if (bX.bF == ((en[24] ^ ij) ^ ij)) {
                        bX.bC -= i6 * ((en[2] ^ ij) ^ ij);
                        bX.bH += (en[24] ^ ij) ^ ij;
                        bX.bs = (en[10] ^ ij) ^ ij;
                        bX.bw = (en[10] ^ ij) ^ ij;
                        bX.bF = (en[10] ^ ij) ^ ij;
                    }
                    if (bX.bF > ((en[24] ^ ij) ^ ij)) {
                        bX.bs = (en[10] ^ ij) ^ ij;
                    }
                }
                if (bX.bB == ((en[3] ^ ij) ^ ij)) {
                    if (bX.bF == ((en[2] ^ ij) ^ ij)) {
                        if (cS) {
                            C0075cu.a(aM.aW, bX.bC, bX.bH + ((en[22] ^ ij) ^ ij), (en[10] ^ ij) ^ ij, (en[20] ^ ij) ^ ij, (en[12] ^ ij) ^ ij);
                        }
                        bX.bw = (en[3] ^ ij) ^ ij;
                        bX.bC += i6 * ((en[2] ^ ij) ^ ij);
                        bX.bH -= (en[24] ^ ij) ^ ij;
                    }
                    if (bX.bF == ((en[24] ^ ij) ^ ij)) {
                        bX.bw = (en[10] ^ ij) ^ ij;
                        bX.bC -= i6;
                        bX.bH += (en[2] ^ ij) ^ ij;
                    }
                    if (bX.bF == ((en[34] ^ ij) ^ ij)) {
                        bX.bw = (en[3] ^ ij) ^ ij;
                        bX.bC += i6;
                        bX.bH -= (en[2] ^ ij) ^ ij;
                    }
                    if (bX.bF == ((en[1] ^ ij) ^ ij)) {
                        bX.bw = (en[10] ^ ij) ^ ij;
                        bX.bC -= i6;
                        bX.bH += (en[2] ^ ij) ^ ij;
                    }
                    if (bX.bF == ((en[22] ^ ij) ^ ij)) {
                        bX.bC -= i6;
                        bX.bH += (en[2] ^ ij) ^ ij;
                        bX.bs = (en[10] ^ ij) ^ ij;
                        bX.bF = (en[10] ^ ij) ^ ij;
                    }
                }
            } else {
                bX.bw = (en[10] ^ ij) ^ ij;
                int i7 = bX.bF + ((en[3] ^ ij) ^ ij);
                bX.bF = i7;
                if (i7 == ((en[33] ^ ij) ^ ij)) {
                    bX.bF = (en[10] ^ ij) ^ ij;
                    bX.bs = (en[3] ^ ij) ^ ij;
                }
            }
            aY.a();
        }
        System.currentTimeMillis();
        cB.cv();
        if (this.cU) {
            this.cU = (en[10] ^ ij) ^ ij;
            cf();
        }
        if (f361a != null && (f361a instanceof C0075cu)) {
            int i8 = ii + (bI << ((en[3] ^ ij) ^ ij));
            ii = i8;
            if (i8 - C0002ab.f86h.getWidth() <= ((en[15] ^ ij) ^ ij)) {
                bI = (en[10] ^ ij) ^ ij;
                this.cf += (en[3] ^ ij) ^ ij;
                if (this.cf > ((en[35] ^ ij) ^ ij)) {
                    this.cf = (en[10] ^ ij) ^ ij;
                    gw = null;
                }
            }
        }
        if (f361a != null && f361a.equals(C0075cu.m227a())) {
            if (C0075cu.b != null) {
                C0075cu.b.hI();
            }
            if (C0075cu.f381a != null) {
                C0075cu.f381a.hI();
            }
        }
        be = (en[10] ^ ij) ^ ij;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c(int i2, int i3, int i4, int i5) {
        if (bg || aC) {
            return (dP < i2 || dP > i2 + i4 || dJ < i3 || dJ > i3 + i5) ? (en[10] ^ ij) ^ ij : (en[3] ^ ij) ^ ij;
        }
        return (en[10] ^ ij) ^ ij;
    }

    public static void a(String str, int i2, Object obj) {
        f356a.a(str, (C0063ci) null, new C0063ci(aM.dQ, f357a, i2, (Object) null), (C0063ci) null);
        f356a.eH();
    }

    public static void a(int i2, int i3, aA aAVar) {
        int i4 = ip % (bQ.bB == ((en[12] ^ ij) ^ ij) ? (en[1] ^ ij) ^ ij : (en[29] ^ ij) ^ ij);
        int i5 = ip + ((en[3] ^ ij) ^ ij);
        ip = i5;
        if (i5 == ((en[92] ^ ij) ^ ij)) {
            ip = (en[10] ^ ij) ^ ij;
        }
        aAVar.b(aa, (en[10] ^ ij) ^ ij, i4 << ((en[24] ^ ij) ^ ij), (en[64] ^ ij) ^ ij, (en[64] ^ ij) ^ ij, (en[10] ^ ij) ^ ij, i2, i3, (en[13] ^ ij) ^ ij);
    }

    public static void dg() {
        f344a = null;
        cB.bZ();
    }

    public static void l(String str) {
        C0087j.b(str);
        if (str.startsWith(Y.b("*Ổ\u0000G\u0003\r\u0086\u0001\u000fU\u001a\u000fẫEţẺ\u0001U\u0005\u000f\u001dE\u0004ẞ\u000bU\u0000\u0087\u0011")) || str.startsWith(Y.b("#\u001d\u009a\t\u000fE\u0006\u0007ẫUſẲ\u0001E\u0019\u0007\u001dU\u0018ẖ\u000bE\u0006\u001d\u0007\u001b\tG\u0005\u0004\u0002O\u0006\u0095\u0017")) || str.startsWith(Y.b("#\u001d\u009a\t\u000fE\u0006\u0007ẫU\r\u000f\u001d\u001cằ\u0001H\u001e\u0006\u0012H\u0013ẃ\fF")) || str.startsWith(Y.b("#\u001d\u009a\t\u000fE\u0006\u0007ẫUſẲ\u0001E\u0019\u0007\u001dU\u0018ẖ\u000b")) || str.startsWith(Y.b("+\u0014\u0000G\u0006\n\u0006O\u000b\u001d\u000f\t\u000f\u0000R\u0015\u0007\u001b\u000bG\u0001\u000bR\u001b\u0000\u001c\u001dG\u0005\u0004\u0002")) || str.startsWith(Y.b("<\u001c\n\u0006\u0003E\u0010\u0006\u001b\u0014"))) {
            return;
        }
        f356a.a(str, (C0063ci) null, new C0063ci(aM.dQ, f357a, (en[91] ^ ij) ^ ij, (Object) null), (C0063ci) null);
        f344a = f356a;
    }

    public final void hm() {
        if (aJ) {
            return;
        }
        try {
            for (int i2 = (en[10] ^ ij) ^ ij; i2 < ((en[2] ^ ij) ^ ij); i2++) {
                if (this.el[i2] != ((en[11] ^ ij) ^ ij)) {
                    int[] iArr = this.el;
                    int i3 = i2;
                    iArr[i3] = iArr[i3] + ((en[3] ^ ij) ^ ij);
                    if (this.el[i2] >= ((en[9] ^ ij) ^ ij)) {
                        this.el[i2] = (en[11] ^ ij) ^ ij;
                    }
                    if (i2 == 0) {
                        int[] iArr2 = this.eu;
                        int i4 = i2;
                        iArr2[i4] = iArr2[i4] - ((en[3] ^ ij) ^ ij);
                    } else {
                        int[] iArr3 = this.eu;
                        int i5 = i2;
                        iArr3[i5] = iArr3[i5] + ((en[3] ^ ij) ^ ij);
                    }
                    int[] iArr4 = this.et;
                    int i6 = i2;
                    iArr4[i6] = iArr4[i6] - ((en[3] ^ ij) ^ ij);
                }
            }
        } catch (Exception e2) {
        }
    }
}
