package nro;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.cj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cj.class */
public final class C0064cj implements InterfaceC0079cy {
    private static int[] dN;
    public static final int hW;
    public static boolean bk;
    public static boolean bj;
    public static cS d;
    public cN a;
    public static boolean aJ;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static C0064cj f327a;

    /* JADX INFO: renamed from: d, reason: collision with other field name */
    public float f328d;

    public static cG a(cN cNVar) {
        cG cGVar = null;
        try {
            short s = cNVar.b().readShort();
            int i = cNVar.b().readInt();
            if (s != ((dN[1] ^ hW) ^ hW)) {
                cGVar = new cG(s, i);
            }
        } catch (Exception e) {
            C0007ag.j(Y.b("VKPY\u001a\u0000\u0013\u000bF<\u001a\u0002\u0005*\u0002\u001b\u0001\u001a\u0000GH\u0000\u0000\u001d\u001aO"));
        }
        return cGVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(C0059ce c0059ce, cN cNVar) {
        try {
            c0059ce.dt = cNVar.b().readByte();
            c0059ce.cF = cNVar.b().readBoolean();
            c0059ce.al = cNVar.b().readByte();
            C0007ag.k(new StringBuffer().append(Y.b(")1*G<<\"*H%%ZH")).append((int) c0059ce.al).append(Y.b("H\u0001\u0001G\u0018\t\u0013\u0016\r\u0007N")).append(c0059ce.hf).toString());
            c0059ce.f240a = C0075cu.f374a[cNVar.b().readByte()];
            c0059ce.ht = cNVar.b().readByte();
            c0059ce.gD = cNVar.b().readShort();
            c0059ce.f304gu = cNVar.b().readUTF();
            c0059ce.aN = cNVar.b().readLong();
            c0059ce.aw = c0059ce.aN;
            if (c0059ce.aN == 0) {
                c0059ce.hw = (dN[81] ^ hW) ^ hW;
            }
            c0059ce.ar = cNVar.b().readLong();
            if (c0059ce.gq >= C0023aw.er - ((dN[24] ^ hW) ^ hW)) {
                c0059ce.bK = (dN[3] ^ hW) ^ hW;
            }
            c0059ce.cg = cNVar.b().readShort();
            c0059ce.cv = cNVar.b().readShort();
            c0059ce.f261bY = cNVar.b().readShort();
            C0007ag.k(new StringBuffer().append(Y.b("H\u0017\u0001\u0003\u0011XR")).append(c0059ce.cg).append(Y.b("H\u0019\u000b\u0000UE")).append(c0059ce.cv).append(Y.b("H\u0017\u000f\u0000U")).append(c0059ce.f261bY).append(Y.b("*4)GUX")).append(c0059ce.f261bY).append(Y.b("B_DMBOXEB_DMBOXEB_DMBOXEB_DMBOXEB")).toString());
            c0059ce.cI = (dN[3] ^ hW) ^ hW;
            cNVar.b().readByte();
            if (c0059ce.cp == ((dN[1] ^ hW) ^ hW)) {
                c0059ce.gC();
            }
            if (c0059ce.cg == ((dN[1] ^ hW) ^ hW)) {
                c0059ce.gI();
            }
            if (c0059ce.cv == ((dN[1] ^ hW) ^ hW)) {
                c0059ce.gx();
            }
            C0007ag.k(Y.b("Y"));
            c0059ce.gV = cNVar.b().readShort();
            c0059ce.gq = cNVar.b().readShort();
            c0059ce.gt = c0059ce.gV;
            c0059ce.gk = c0059ce.gq;
            c0059ce.dz = cNVar.b().readShort();
            c0059ce.dx = cNVar.b().readShort();
            byte b = cNVar.b().readByte();
            for (int i = (dN[2] ^ hW) ^ hW; i < b; i++) {
                c0059ce.L.addElement(new bG(cNVar.b().readByte(), cNVar.b().readInt(), cNVar.b().readInt(), cNVar.b().readShort()));
            }
            C0007ag.k(new StringBuffer().append(Y.b("+\u001a\u0000\u0013\u001a\n\u001e\u0003\r\u0007N\u0015\r\u0004\u0016,\u0000\u0014\u001c.\u0006\u0003\u001dO\n\u001a\n\u001eRE\u0010\u0000\f\f\u0012\u000b\r\u0002\u000e\r\t\u0012N")).append(c0059ce.cg).append(c0059ce.cv).append(c0059ce.f261bY).toString());
            return (dN[3] ^ hW) ^ hW;
        } catch (Exception e) {
            e.printStackTrace();
            return (dN[2] ^ hW) ^ hW;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(cN cNVar) {
        try {
            byte b = cNVar.b().readByte();
            bQ.p(new StringBuffer().append(Y.b("VKCJE\u0017\u0017\u000e\f*\r\n\f \n\u001b\u001a\u0014,\u000e\u000fH\u0001\u001a\nO")).append((int) b).append(Y.b("HU")).append(cNVar.b().available()).toString());
            if (b == 0) {
                b(cNVar.b(), (dN[3] ^ hW) ^ hW);
            }
        } catch (Exception e) {
        }
    }

    public static Image a(byte[] bArr) {
        try {
            return Image.createImage(bArr, (dN[2] ^ hW) ^ hW, bArr.length);
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(cN cNVar, int i) {
        try {
            C0062ch c0062ch = new C0062ch();
            byte b = cNVar.b().readByte();
            c0062ch.bH = b;
            c0062ch.hS = cNVar.b().readInt();
            c0062ch.bB = cNVar.b().readInt();
            c0062ch.gv = cNVar.b().readUTF();
            c0062ch.ak = cNVar.b().readByte();
            c0062ch.ac = cNVar.b().readInt() + ((dN[68] ^ hW) ^ hW);
            C0007ag.k(new StringBuffer().append(Y.b("\u001c\f\u001e\u0002UE")).append(c0062ch.bH).append(Y.b("H\u001c\nZH")).append(c0062ch.hS).append(Y.b("H\u0005\u0002\u0006\u0011,6RH")).append(c0062ch.bB).append(Y.b("H\u0001\u0007\n\rXR")).append(c0062ch.ac).toString());
            int i2 = (dN[2] ^ hW) ^ hW;
            C0075cu.dm = (dN[2] ^ hW) ^ hW;
            if (b == 0) {
                String utf = cNVar.b().readUTF();
                C0007ag.k(new StringBuffer().append(Y.b("\u001b\u0001\u001cG\u000b\r\u0013\u001bH")).append(utf).toString());
                C0075cu.dm = (dN[3] ^ hW) ^ hW;
                if (C0026az.f177F.d(utf) > C0002ab.cW - ((dN[53] ^ hW) ^ hW)) {
                    c0062ch.aa = C0026az.f177F.a(utf, C0002ab.cW - ((dN[10] ^ hW) ^ hW));
                } else {
                    c0062ch.aa = new String[(dN[3] ^ hW) ^ hW];
                    c0062ch.aa[(dN[2] ^ hW) ^ hW] = utf;
                }
                c0062ch.ae = cNVar.b().readByte();
            } else if (b == ((dN[3] ^ hW) ^ hW)) {
                c0062ch.hU = cNVar.b().readByte();
                c0062ch.dm = cNVar.b().readByte();
                int i3 = cNVar.b().readByte() == ((dN[3] ^ hW) ^ hW) ? (dN[3] ^ hW) ^ hW : (dN[2] ^ hW) ^ hW;
                i2 = i3;
                if (i3 != 0) {
                    C0075cu.dm = (dN[3] ^ hW) ^ hW;
                }
                if (c0062ch.bB != C0059ce.m206c().hf) {
                    if (c0062ch.hU < c0062ch.dm) {
                        String[] strArr = new String[(dN[3] ^ hW) ^ hW];
                        strArr[(dN[2] ^ hW) ^ hW] = aM.cY;
                        c0062ch.ab = strArr;
                    } else {
                        c0062ch.ab = null;
                    }
                }
                if (C0073cs.f345a.f81a != null) {
                    C0073cs.f345a.d(c0062ch.hU, c0062ch.dm);
                }
            } else if (b == ((dN[0] ^ hW) ^ hW) && C0059ce.m206c().f248as == 0) {
                C0075cu.dm = (dN[3] ^ hW) ^ hW;
                String[] strArr2 = new String[(dN[0] ^ hW) ^ hW];
                strArr2[(dN[2] ^ hW) ^ hW] = aM.cm;
                strArr2[(dN[3] ^ hW) ^ hW] = aM.bi;
                c0062ch.ab = strArr2;
            }
            if (C0073cs.f361a != C0075cu.f383a) {
                C0075cu.dm = (dN[2] ^ hW) ^ hW;
            } else if (C0073cs.f345a.aJ && C0073cs.f345a.cl == 0 && C0073cs.f345a.dj == ((dN[13] ^ hW) ^ hW)) {
                C0075cu.dm = (dN[2] ^ hW) ^ hW;
            }
            C0062ch.a(c0062ch, i, i2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void e(cN cNVar) {
        try {
            String utf = cNVar.b().readUTF();
            byte b = cNVar.b().readByte();
            byte[] bArrA = cV.a(cNVar);
            C0080cz.a(utf, a(bArrA), b);
            if (bArrA != null) {
                C0080cz.a(utf, b, bArrA);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(DataInputStream dataInputStream, boolean z) {
        C0075cu.f379ac = dataInputStream.readByte();
        C0007ag.k(new StringBuffer().append(Y.b("\u001e\u0016*\u0006\u001c\u0004OO")).append((int) C0075cu.f379ac).append(Y.b("H\u0003*\u0006\u001c\u0004O")).append((int) C0075cu.aC).toString());
        C0008ah.a(Y.b("&'1\u0003\t\u0017\u0006"), cV.a(dataInputStream));
        C0008ah.a(Y.b("&'1\u0006\u001a\u0017\u001d\u0018"), cV.a(dataInputStream));
        C0008ah.a(Y.b("&'1\u0002\u000e\u0003\u0017\f\u001c"), cV.a(dataInputStream));
        C0008ah.a(Y.b("&'1\u000e\u0005\u0004\u0015\n"), cV.a(dataInputStream));
        C0008ah.a(Y.b("&'1\u0017\t\u0017\u0006"), cV.a(dataInputStream));
        C0008ah.a(Y.b("&'1\u0014\u0003\f\u001e\u0003"), cV.a(dataInputStream));
        C0008ah.l(Y.b("&'\n\u0006\u001c\u0004"));
    }

    public static int[][] a(DataInputStream dataInputStream) {
        int[][] iArr = new int[(dN[3] ^ hW) ^ hW][];
        int i = (dN[2] ^ hW) ^ hW;
        int[] iArr2 = new int[(dN[0] ^ hW) ^ hW];
        iArr2[(dN[2] ^ hW) ^ hW] = (dN[94] ^ hW) ^ hW;
        iArr2[(dN[3] ^ hW) ^ hW] = (dN[95] ^ hW) ^ hW;
        iArr[i] = iArr2;
        int[][] iArr3 = iArr;
        try {
            iArr3 = new int[dataInputStream.readShort()][];
            for (int i2 = (dN[2] ^ hW) ^ hW; i2 < iArr3.length; i2++) {
                int i3 = dataInputStream.readByte();
                iArr3[i2] = new int[i3];
                for (int i4 = (dN[2] ^ hW) ^ hW; i4 < i3; i4++) {
                    iArr3[i2][i4] = dataInputStream.readShort();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return iArr3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0079cy
    public final void a(boolean z) {
        if (C0073cs.f361a == C0073cs.f351a && C0073cs.f351a.aJ) {
            return;
        }
        if (z) {
            System.out.println(Y.b("\u000b\u001a\u0000\t\r\u0006\u0006OYU\u0001\f"));
            C0012al.dS = (dN[0] ^ hW) ^ hW;
            C0014an.a().dF();
            C0014an.a();
            return;
        }
        C0014an c0014anA = C0014an.a();
        if (C0008ah.c(C0008ah.a) != ((dN[1] ^ hW) ^ hW)) {
            bQ.bB = C0008ah.c(C0008ah.a);
        }
        try {
            C0007ag.k(Y.b("\u001b\u0010\u001a3\u0011\u0015\u0017"));
            cN cNVarA = C0014an.a(((dN[0] ^ hW) ^ hW) == true ? (byte) 1 : (byte) 0);
            cNVarA.m173b().writeByte(bQ.bB);
            cNVarA.m173b().writeByte(aA.bH);
            cNVarA.m173b().writeBoolean((dN[2] ^ hW) ^ hW);
            cNVarA.m173b().writeInt(C0073cs.cl);
            cNVarA.m173b().writeInt(C0073cs.dj);
            cNVarA.m173b().writeBoolean(C0022av.bo);
            cNVarA.m173b().writeBoolean(C0073cs.cS);
            cNVarA.m173b().writeUTF(new StringBuffer().append(System.getProperty(Y.b("\u0005\u001c\r\u0015\u0007\u0000\u0016\u0006\u001c\u001c\u0001\tF\u0015\u001e\u000e\u001c\u0013\u0001\u0015\u0005"))).append(Y.b("\u0014G@RFU")).toString());
            InputStream resourceAsStream = c0014anA.getClass().getResourceAsStream(Y.b("\u001a\u0010\u001d;\u0001\u000b\u0014\u0000"));
            if (resourceAsStream != null) {
                resourceAsStream.read((byte[]) null);
                cNVarA.m173b().writeShort(((Object[]) null).length);
                cNVarA.m173b().write((byte[]) null);
                C0007ag.j(new StringBuffer().append(Y.b("\u001f\u0007\u0007\u0013\rE")).append(((Object[]) null).length).append(Y.b("\u0014G@RFU")).toString());
            }
            c0014anA.f161a = C0015ao.b();
            c0014anA.f161a.b(cNVarA);
            c0014anA.f161a = C0015ao.a();
            cNVarA.ib();
        } catch (IOException e) {
            e.printStackTrace();
        }
        C0014an.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public void f(cN cNVar) {
        try {
            byte b = cNVar.b().readByte();
            bQ.p(new StringBuffer().append(Y.b("\u0005\u0010\u001d\u0014\t\u0002\u0017!\u0007\u0001#\u0006\u0018_R\f\u0005\u0011T")).append((int) b).toString());
            switch (b) {
                case 4:
                    C0073cs.f343a.hV();
                    C0075cu.cU = (dN[2] ^ hW) ^ hW;
                    C0075cu.bM = (dN[2] ^ hW) ^ hW;
                    cK.bt = (dN[3] ^ hW) ^ hW;
                    cK.bs = (dN[3] ^ hW) ^ hW;
                    cK.br = (dN[3] ^ hW) ^ hW;
                    cK.bo = (dN[3] ^ hW) ^ hW;
                    cK.bh = (dN[3] ^ hW) ^ hW;
                    C0075cu.aC = cNVar.b().readByte();
                    C0075cu.f414aG = cNVar.b().readByte();
                    C0075cu.f387ad = cNVar.b().readByte();
                    C0075cu.f424ab = cNVar.b().readByte();
                    cNVar.b().readByte();
                    if (C0073cs.f343a.bd) {
                        C0008ah.b(C0008ah.S, "");
                        C0008ah.b(C0008ah.R, "");
                    } else {
                        C0008ah.b(new StringBuffer().append(C0008ah.O).append(C0012al.dq).toString(), "");
                    }
                    C0007ag.k(new StringBuffer().append(Y.b("B_DMBOR+)!/G>  <!: ]H6\u0017\u001d\u001e\u0010\u001cG")).append((int) C0075cu.aC).append(Y.b("H6\u0002\u000e\r\u000b\u0006O")).append((int) C0075cu.f379ac).toString());
                    C0007ag.k(new StringBuffer().append(Y.b("B_DMBOR\")%N1-7!&';TG;\u0000\u0000\u0019\r\u0007N")).append((int) C0075cu.f414aG).append(Y.b("H6\u0002\u000e\r\u000b\u0006O")).append((int) C0075cu.aA).toString());
                    C0007ag.k(new StringBuffer().append(Y.b("B_DMBOR<#<\"+H37=;<!)RE!\n\u001a\u0003\u000b\u0015H")).append((int) C0075cu.f387ad).append(Y.b("H6\u0002\u000e\r\u000b\u0006O")).append((int) C0075cu.aF).toString());
                    C0007ag.k(new StringBuffer().append(Y.b("B_DMBOR&<0#G>  <!: ]H6\u0017\u001d\u001e\u0010\u001cG")).append((int) C0075cu.f424ab).append(Y.b("H6\u0002\u000e\r\u000b\u0006O")).append((int) C0075cu.f365Y).toString());
                    if (C0075cu.aC != C0075cu.f379ac) {
                        C0007ag.k(Y.b("\u001b\u0010\u0000\u0003H\u0010\u0002\u000b\t\u0001\u000bG\f\u0004\u0006\u000e"));
                        C0075cu.f385bj = (dN[2] ^ hW) ^ hW;
                        C0014an.a().dW();
                    } else {
                        try {
                            cK.bs = (dN[2] ^ hW) ^ hW;
                        } catch (Exception e) {
                            e.printStackTrace();
                            C0075cu.f379ac = ((dN[1] ^ hW) ^ hW) == true ? (byte) 1 : (byte) 0;
                            C0014an.a().dW();
                        }
                    }
                    if (C0075cu.f414aG != C0075cu.aA) {
                        C0075cu.f385bj = (dN[2] ^ hW) ^ hW;
                        C0014an.a().dB();
                    } else {
                        try {
                            if (!C0075cu.f385bj) {
                                m213a(new DataInputStream(new ByteArrayInputStream(C0008ah.a(Y.b("&'\u0003\u0006\u0018")))));
                            }
                            cK.br = (dN[2] ^ hW) ^ hW;
                        } catch (Exception e2) {
                            C0075cu.aA = ((dN[1] ^ hW) ^ hW) == true ? (byte) 1 : (byte) 0;
                            C0014an.a().dB();
                        }
                    }
                    if (C0075cu.f387ad != C0075cu.aF) {
                        C0075cu.f385bj = (dN[2] ^ hW) ^ hW;
                        C0014an.a().dT();
                    } else {
                        try {
                            if (!C0075cu.f385bj) {
                                b(new DataInputStream(new ByteArrayInputStream(C0008ah.a(Y.b("&'\u001d\f\u0001\t\u001e")))));
                            }
                            cK.bo = (dN[2] ^ hW) ^ hW;
                        } catch (Exception e3) {
                            C0075cu.aF = ((dN[1] ^ hW) ^ hW) == true ? (byte) 1 : (byte) 0;
                            C0014an.a().dT();
                        }
                    }
                    if (C0075cu.f424ab != C0075cu.f365Y) {
                        C0075cu.f385bj = (dN[2] ^ hW) ^ hW;
                        C0014an.a().dU();
                    } else {
                        try {
                            b(new DataInputStream(new ByteArrayInputStream(C0008ah.a(Y.b("&'\u0007\u0013\r\bB")))), (dN[2] ^ hW) ^ hW);
                            b(new DataInputStream(new ByteArrayInputStream(C0008ah.a(Y.b("&'\u0007\u0013\r\bC")))), (dN[2] ^ hW) ^ hW);
                            b(new DataInputStream(new ByteArrayInputStream(C0008ah.a(Y.b("&'\u0007\u0013\r\bC_X")))), (dN[2] ^ hW) ^ hW);
                            cK.bh = (dN[2] ^ hW) ^ hW;
                        } catch (Exception e4) {
                            C0075cu.f365Y = ((dN[1] ^ hW) ^ hW) == true ? (byte) 1 : (byte) 0;
                            C0014an.a().dU();
                        }
                        try {
                            byte[] bArrA = C0008ah.a(Y.b("&'\u0007\u0013\r\bC_Y"));
                            if (bArrA != null) {
                                b(new DataInputStream(new ByteArrayInputStream(bArrA)), (dN[2] ^ hW) ^ hW);
                            }
                            break;
                        } catch (Exception e5) {
                        }
                    }
                    System.out.println(new StringBuffer().append(Y.b("[KPY\u001a\u0000\u0013\u000b'\u001eT\u000e\u001b)\u001d\u000e\f4\u0002\u000b,\u0004\u0006\u000eRU")).append(C0075cu.f385bj).toString());
                    if (C0075cu.f385bj) {
                        C0014an.a().dR();
                    } else {
                        C0075cu.m227a();
                        C0075cu.cQ();
                    }
                    int i = cNVar.b().readByte();
                    C0007ag.k(new StringBuffer().append(Y.b("+4>3!*<O$0 3UE")).append(i).toString());
                    C0075cu.h = new long[i];
                    for (int i2 = (dN[2] ^ hW) ^ hW; i2 < C0075cu.h.length; i2++) {
                        C0075cu.h[i2] = cNVar.b().readLong();
                    }
                    break;
                case 5:
                case 9:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 19:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                default:
                    break;
                case 6:
                    C0007ag.k(new StringBuffer().append(Y.b("/0:G=56.<01*)5R")).append(cNVar.b().available()).append(Y.b("H\u0017\u0017\u0013\r\u0016")).toString());
                    cNVar.b().mark((dN[21] ^ hW) ^ hW);
                    m213a(cNVar.b());
                    cNVar.b().reset();
                    byte[] bArr = new byte[cNVar.b().available()];
                    cNVar.b().readFully(bArr);
                    C0008ah.a(Y.b("&'\u0003\u0006\u0018"), bArr);
                    byte[] bArr2 = new byte[(dN[3] ^ hW) ^ hW];
                    bArr2[(dN[2] ^ hW) ^ hW] = C0075cu.aA;
                    C0008ah.a(Y.b("&'\u0003\u0006\u00183\u0017\u001d\u001b\u001c\u0001\t"), bArr2);
                    C0007ag.k(new StringBuffer().append(Y.b("/0:G=56.<01*)5R!:\u0018\u000f\u0017>\u0000\u0000\u001c\u0001\u001a\u0000]")).append(bArr2).toString());
                    cK.br = (dN[2] ^ hW) ^ hW;
                    C0075cu.m227a();
                    C0075cu.cQ();
                    break;
                case 7:
                    C0007ag.k(new StringBuffer().append(Y.b("/0:G=56.<014#,>#H")).append(cNVar.b().available()).append(Y.b("H\u0017\u0017\u0013\r\u0016")).toString());
                    cNVar.b().mark((dN[21] ^ hW) ^ hW);
                    b(cNVar.b());
                    cNVar.b().reset();
                    byte[] bArr3 = new byte[cNVar.b().available()];
                    cNVar.b().readFully(bArr3);
                    C0008ah.a(Y.b("&'\u001d\f\u0001\t\u001e"), bArr3);
                    byte[] bArr4 = new byte[(dN[3] ^ hW) ^ hW];
                    bArr4[(dN[2] ^ hW) ^ hW] = C0075cu.aF;
                    C0008ah.a(Y.b("&'\u001d\f\u0001\t\u001e9\r\u0007\u001d\u000e\u0007\u000b"), bArr4);
                    cK.bo = (dN[2] ^ hW) ^ hW;
                    C0075cu.m227a();
                    C0075cu.cQ();
                    break;
                case 8:
                    C0007ag.k(new StringBuffer().append(Y.b("/0:G=56.<01.< ?O")).append(cNVar.b().available()).append(Y.b("H\u0017\u0017\u0013\r\u0016")).toString());
                    try {
                        b(cNVar.b(), (dN[3] ^ hW) ^ hW);
                    } catch (Exception e6) {
                        e6.printStackTrace();
                    }
                    break;
                case 10:
                    try {
                        C0059ce.aU = (dN[3] ^ hW) ^ hW;
                        C0007ag.k(Y.b(":0?2-6&O%4>G< ??$4:\""));
                        C0073cs.bt = (dN[3] ^ hW) ^ hW;
                        C0023aw.aX = null;
                        C0023aw.bs = null;
                        System.gc();
                        C0023aw.bC = cNVar.b().readByte();
                        C0023aw.bH = cNVar.b().readByte();
                        C0023aw.aX = new int[C0023aw.bC * C0023aw.bH];
                        C0007ag.k(new StringBuffer().append(Y.b("+\u0018\nI: #:-&:8%$\";-8>+)17RYENG\u001f\u0019:RH")).append(C0023aw.bC).append(Y.b("\u0014")).append(C0023aw.bH).append(Y.b("bU*\u000e\r\u000bR;\u0001\u0016\u0006GUE")).append(C0023aw.bC * C0023aw.bH).toString());
                        for (int i3 = (dN[2] ^ hW) ^ hW; i3 < C0023aw.aX.length; i3++) {
                            byte b2 = cNVar.b().readByte();
                            int i4 = b2;
                            if (b2 < 0) {
                                i4 += 256;
                            }
                            C0023aw.aX[i3] = (char) i4;
                        }
                        C0023aw.bs = new int[C0023aw.aX.length];
                        cNVar = this.a;
                        i(cNVar);
                        try {
                            C0023aw.bf = cNVar.b().readByte() != 0 ? (dN[3] ^ hW) ^ hW : (dN[2] ^ hW) ^ hW;
                            break;
                        } catch (Exception e7) {
                        }
                    } catch (Exception e8) {
                        e8.printStackTrace();
                    }
                    cNVar.ib();
                    this.a.ib();
                    this.a = null;
                    cNVar = null;
                    break;
                case 16:
                    aC.a().cv();
                    break;
                case 17:
                    C0059ce.m206c();
                    C0059ce.ce();
                    break;
                case 18:
                    C0073cs.bt = (dN[2] ^ hW) ^ hW;
                    C0073cs.dg();
                    ((bP) null).a(aM.dy, new C0063ci(aM.dQ, C0073cs.f357a, (dN[79] ^ hW) ^ hW, new Integer(cNVar.b().readInt())), (dN[2] ^ hW) ^ hW);
                    break;
                case 20:
                    C0059ce.m206c().f255au = cNVar.b().readByte();
                    C0075cu.b.e(new StringBuffer().append(aM.aq).append(Y.b("H")).append((int) C0059ce.m206c().f255au).toString(), (dN[2] ^ hW) ^ hW);
                    break;
                case 35:
                    C0073cs.dg();
                    C0075cu.m227a().hz();
                    C0075cu.b.e(cNVar.b().readUTF(), (dN[2] ^ hW) ^ hW);
                    break;
                case 36:
                    C0075cu.f415aH = cNVar.b().readByte();
                    C0007ag.k(new StringBuffer().append(Y.b("\u0004\u001a\u000f\u0003H(\u0017O)\u0016\u001a\u000e\u001e\u0000HO")).append((int) C0075cu.f415aH).toString());
                    break;
            }
            if (cNVar != null) {
                cNVar.ib();
            }
        } catch (Exception e9) {
            if (cNVar != null) {
                cNVar.ib();
            }
        } catch (Throwable th) {
            if (cNVar != null) {
                cNVar.ib();
            }
            throw th;
        }
    }

    @Override // nro.InterfaceC0079cy
    public final void b(boolean z) {
        if (z) {
            bQ.a(z);
            return;
        }
        if (C0073cs.f361a == C0073cs.f347a && C0012al.bn && !C0014an.br) {
            C0012al.dS = (dN[2] ^ hW) ^ hW;
            C0073cs.f347a.dy();
        }
        bQ.a(z);
    }

    public void b(DataInputStream dataInputStream, boolean z) {
        try {
            dataInputStream.mark((dN[92] ^ hW) ^ hW);
            C0075cu.f365Y = dataInputStream.readByte();
            short s = dataInputStream.readByte();
            bQ.p(new StringBuffer().append(Y.b("VK\u0002\b\t\u0001;\u001b\r\u0018 \u0002\u001f_RO\u001c\f\u001e\u0002R")).append((int) s).toString());
            if (s == 0) {
                C0075cu.m227a().f411a = new cH[dataInputStream.readShort()];
                for (int i = (dN[2] ^ hW) ^ hW; i < C0075cu.m227a().f411a.length; i++) {
                    C0075cu.m227a().f411a[i] = new cH();
                    C0075cu.m227a().f411a[i].hS = i;
                    C0075cu.m227a().f411a[i].b = dataInputStream.readUTF();
                    C0075cu.m227a();
                    dataInputStream.readByte();
                }
                try {
                    short s2 = dataInputStream.readShort();
                    for (int i2 = (dN[2] ^ hW) ^ hW; i2 < s2; i2++) {
                        C0075cu.m227a().f411a[dataInputStream.readShort()].bB = dataInputStream.readUnsignedByte();
                    }
                } catch (Exception e) {
                }
                if (z) {
                    dataInputStream.reset();
                    byte[] bArr = new byte[dataInputStream.available()];
                    dataInputStream.readFully(bArr);
                    C0008ah.a(Y.b("&'\u0007\u0013\r\bB"), bArr);
                    return;
                }
                return;
            }
            if (s == ((dN[3] ^ hW) ^ hW)) {
                C0051bx.b.clear();
                short s3 = dataInputStream.readShort();
                for (int i3 = (dN[2] ^ hW) ^ hW; i3 < s3; i3++) {
                    C0051bx.a(new cI((short) i3, dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readUTF(), dataInputStream.readUTF(), dataInputStream.readByte(), dataInputStream.readInt(), dataInputStream.readShort(), dataInputStream.readShort(), dataInputStream.readBoolean()));
                }
                if (z) {
                    dataInputStream.reset();
                    byte[] bArr2 = new byte[dataInputStream.available()];
                    dataInputStream.readFully(bArr2);
                    C0008ah.a(Y.b("&'\u0007\u0013\r\bC"), bArr2);
                    byte[] bArr3 = new byte[(dN[3] ^ hW) ^ hW];
                    bArr3[(dN[2] ^ hW) ^ hW] = C0075cu.f365Y;
                    C0008ah.a(Y.b("&'\u0007\u0013\r\b$\n\u001a\u0006\u0007\b\u0006"), bArr3);
                    return;
                }
                return;
            }
            if (s != ((dN[0] ^ hW) ^ hW)) {
                if (s == ((dN[24] ^ hW) ^ hW)) {
                    C0059ce.o = a(dataInputStream);
                    if (z) {
                        dataInputStream.reset();
                        byte[] bArr4 = new byte[dataInputStream.available()];
                        dataInputStream.readFully(bArr4);
                        C0008ah.a(Y.b("&'\u0007\u0013\r\bC_X"), bArr4);
                        return;
                    }
                    return;
                }
                if (s == ((dN[93] ^ hW) ^ hW)) {
                    try {
                        int i4 = dataInputStream.readShort();
                        C0059ce.f313k = new short[i4];
                        for (int i5 = (dN[2] ^ hW) ^ hW; i5 < i4; i5++) {
                            C0059ce.f313k[i5] = dataInputStream.readShort();
                        }
                        if (z) {
                            dataInputStream.reset();
                            byte[] bArr5 = new byte[dataInputStream.available()];
                            dataInputStream.readFully(bArr5);
                            C0008ah.a(Y.b("&'\u0007\u0013\r\bC_Y"), bArr5);
                        }
                    } catch (Exception e2) {
                        C0059ce.f313k = new short[(dN[2] ^ hW) ^ hW];
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public static void b(cN cNVar, int i) {
        try {
            int i2 = cNVar.b().readByte();
            int[][] iArr = new int[i2][];
            for (int i3 = (dN[2] ^ hW) ^ hW; i3 < i2; i3++) {
                int i4 = cNVar.b().readByte();
                iArr[i3] = new int[i4];
                for (int i5 = (dN[2] ^ hW) ^ hW; i5 < i4; i5++) {
                    iArr[i3][i5] = cNVar.b().readByte();
                }
            }
            d.put(String.valueOf(i), iArr);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(byte b) {
        C0007ag.k(new StringBuffer().append(Y.b("\u0001\u0006N\u000b\u0007\u0004\u0016\u0006\u0006\u0012N\n\t\u0015RRH")).append(C0059ce.aU).toString());
        C0075cu.m227a().iT = (dN[2] ^ hW) ^ hW;
        C0075cu.bV = (dN[2] ^ hW) ^ hW;
        C0010aj.f155a = null;
        C0075cu.b.br = (dN[2] ^ hW) ^ hW;
        C0075cu.f381a.br = (dN[2] ^ hW) ^ hW;
        C0075cu.dU = (dN[2] ^ hW) ^ hW;
        C0073cs.f345a.aJ = (dN[2] ^ hW) ^ hW;
        aY.a();
        if (!C0075cu.f385bj && !C0010aj.bj) {
            C0075cu.m227a().hw();
        }
        C0075cu.l(b == ((dN[3] ^ hW) ^ hW) ? C0059ce.m206c().gV : (dN[1] ^ hW) ^ hW, b == 0 ? (dN[1] ^ hW) ^ hW : (dN[2] ^ hW) ^ hW);
        C0023aw.dg();
        C0023aw.o(C0023aw.bD);
        C0007ag.k(Y.b("$:/#H\"3\"-&-5HW"));
        C0059ce.m206c().dA = (dN[2] ^ hW) ^ hW;
        C0059ce.m206c().hw = (dN[8] ^ hW) ^ hW;
        C0059ce.m206c().f232a = null;
        C0059ce.m206c().f242e = null;
        C0059ce.m206c().f254m = null;
        C0059ce.m206c().c = null;
        C0059ce.m206c().f294a = null;
        C0059ce.m206c().f238b = null;
        C0059ce.m206c().d((dN[2] ^ hW) ^ hW);
        C0059ce.m206c().f278c = null;
        C0073cs.cC();
        if (C0059ce.m206c().gq >= C0023aw.er - ((dN[24] ^ hW) ^ hW)) {
            C0059ce.m206c().bK = (dN[3] ^ hW) ^ hW;
            C0059ce.m206c().gV += C0007ag.j(C0007ag.e((dN[2] ^ hW) ^ hW, (dN[69] ^ hW) ^ hW));
            C0014an.a().dJ();
        }
        C0075cu.m227a().hu();
        C0073cs.l(C0023aw.dO);
        C0059ce.cs = (dN[2] ^ hW) ^ hW;
        for (int i = (dN[2] ^ hW) ^ hW; i < C0059ce.m206c().L.size(); i++) {
            C0059ce.m206c().L.elementAt(i);
        }
        C0073cs.cu();
        C0073cs.cE();
        C0075cu.m227a().bf = C0059ce.m206c().aN;
        C0075cu.m227a().bs = C0059ce.m206c().aF;
        C0059ce.ca = (dN[2] ^ hW) ^ hW;
        C0075cu.m227a().cv();
        if (C0059ce.m206c().gq <= ((dN[10] ^ hW) ^ hW) && b != 0 && b != ((dN[0] ^ hW) ^ hW)) {
            C0036bi.a(new C0036bi(C0059ce.m206c().gV, C0059ce.m206c().gq, C0059ce.m206c().gD, C0059ce.m206c().f275bU, (dN[3] ^ hW) ^ hW, (dN[3] ^ hW) ^ hW, b == ((dN[3] ^ hW) ^ hW) ? C0059ce.m206c().ht : b));
            C0059ce.m206c().bn = (dN[3] ^ hW) ^ hW;
        }
        if (b == ((dN[0] ^ hW) ^ hW)) {
            C0059ce.m206c().go();
        }
        if (C0075cu.m227a().dl) {
            if (C0023aw.f175h == C0075cu.m227a().iZ && C0023aw.f == C0075cu.m227a().iP) {
                C0075cu.m227a().m(C0075cu.m227a().iS, C0075cu.m227a().iB);
            }
            if (aA.bH >= ((dN[3] ^ hW) ^ hW)) {
                C0075cu.m227a().hx();
            }
        }
        cB.bZ();
        cB.a(C0023aw.al, new StringBuffer().append(aM.eJ).append(Y.b("H")).append(C0023aw.f).toString(), (dN[11] ^ hW) ^ hW);
        C0073cs.dg();
        C0073cs.bt = (dN[2] ^ hW) ^ hW;
        bX.cv();
        bX.Z();
        C0073cs.dw = (dN[0] ^ hW) ^ hW;
        C0073cs.ay = bQ.a() + 1000;
    }

    public void g(cN cNVar) {
        try {
            cE cEVar = C0075cu.r.f279c[cNVar.b().readUnsignedByte()];
            cEVar.dM = cNVar.b().readInt();
            cEVar.bV = cNVar.b().readByte();
            cEVar.ah = new cT(Y.b("\u0001\u0001\u000b\nF\n\u0002\u001b\u0001\u001a\u0000\u0014"));
            while (true) {
                try {
                    cG cGVarA = a(cNVar);
                    if (cGVarA != null) {
                        cEVar.ah.addElement(cGVarA);
                    }
                } catch (Exception e) {
                    return;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private static void gY() {
        dN = new int[97];
        dN[0] = "  ".length();
        dN[1] = -" ".length();
        dN[2] = (37 ^ 7) & ((7 ^ 37) ^ (-1));
        dN[3] = " ".length();
        dN[4] = (-12291) & 900687;
        dN[5] = (-((-18946) & 23429)) & (-16385) & 909263;
        dN[6] = (165 ^ 156) ^ (44 ^ 61);
        dN[7] = -(104 ^ 64);
        dN[8] = (((102 + 44) - (-24)) + 29) ^ (((5 + 19) - (-76)) + 95);
        dN[9] = 170 ^ 184;
        dN[10] = (178 ^ 134) ^ (189 ^ 131);
        dN[11] = 145 ^ 143;
        dN[12] = -((62 ^ 115) ^ (0 ^ 41));
        dN[13] = "   ".length();
        dN[14] = -"  ".length();
        dN[15] = 130 ^ 135;
        dN[16] = 79 ^ 73;
        dN[17] = 8 ^ 15;
        dN[18] = (-((-173) & 23727)) & (-321) & 32759;
        dN[19] = ((67 + 101) - (-17)) + 9;
        dN[20] = (((((128 + 88) - 108) + 50) + (197 ^ 193)) - (224 ^ 147)) + ((142 + 141) - 176) + 39;
        dN[21] = (-16707) & 116706;
        dN[22] = 108 ^ 100;
        dN[23] = 176 ^ 165;
        dN[24] = (192 ^ 179) ^ (15 ^ 24);
        dN[25] = -((-((-8353) & 32510)) & (-8353) & 2013298429);
        dN[26] = (-30729) & 31228;
        dN[27] = (((88 + 124) - 110) + 59) ^ (((63 + 34) - (-33)) + 17);
        dN[28] = (81 ^ 42) ^ (5 ^ 106);
        dN[29] = (((11 + 29) - 11) + 135) ^ (((82 + 68) - 64) + 56);
        dN[30] = 83 ^ 99;
        dN[31] = (-((-362) & 10619)) & (-20481) & 31737;
        dN[32] = (((242 ^ 158) + (((22 + 81) - (-32)) + 7)) - (((88 + 149) - 224) + 226)) + ((5 + 78) - 6) + 82;
        dN[33] = (((104 + 7) - (-75)) + 16) ^ (((117 + 127) - 213) + 104);
        dN[34] = 253 ^ 174;
        dN[35] = (((177 + 117) - 165) + 76) ^ (((22 + 14) - (-65)) + 38);
        dN[36] = (24 ^ 19) ^ (111 ^ 40);
        dN[37] = (((227 ^ 173) + (((169 + 90) - 164) + 119)) - (((197 + 116) - 249) + 166)) + ((36 + 91) - 27) + 75;
        dN[38] = (-24855) & 913246;
        dN[39] = -((-((-13869) & 32429)) & (-4145) & 32703);
        dN[40] = 153 ^ 150;
        dN[41] = (157 ^ 140) ^ (2 ^ 26);
        dN[42] = 73 ^ 107;
        dN[43] = (-17425) & 22107;
        dN[44] = 178 ^ 133;
        dN[45] = (-8449) & 97267;
        dN[46] = (-((-21541) & 29997)) & (-1) & 97278;
        dN[47] = (-((-2627) & 11846)) & (-265) & 98303;
        dN[48] = (((127 ^ 73) + (10 ^ 51)) - (74 ^ 29)) + (19 ^ 109);
        dN[49] = -"   ".length();
        dN[50] = (-(46 ^ 35)) & (-1) & 88829;
        dN[51] = (-((-4177) & 12637)) & (-1025) & 98302;
        dN[52] = 178 ^ 171;
        dN[53] = (58 ^ 54) ^ (144 ^ 160);
        dN[54] = 105 ^ 113;
        dN[55] = (-130) & 475;
        dN[56] = (-4741) & 5087;
        dN[57] = (-((-6493) & 16349)) & (-16420) & 26623;
        dN[58] = (-((-2553) & 24569)) & (-2049) & 24413;
        dN[59] = (-((-8985) & 32666)) & (-8225) & 32255;
        dN[60] = (-((-16661) & 20917)) & (-8705) & 13311;
        dN[61] = (-((-16676) & 30071)) & (-513) & 14303;
        dN[62] = (-((-2335) & 15871)) & (-16644) & 30711;
        dN[63] = -((((171 + 78) - 81) + 19) ^ (((108 + 33) - (-20)) + 30));
        dN[64] = (-((-4683) & 32335)) & (-49) & 32702;
        dN[65] = ((84 + 19) - 79) + 106;
        dN[66] = (((241 ^ 186) + (135 ^ 181)) - (66 ^ 5)) + (23 ^ 93);
        dN[67] = ((164 + 152) - 224) + 116;
        dN[68] = (-4244) & 1000004243;
        dN[69] = 25 ^ 73;
        dN[70] = (((112 + 5) - 97) + 174) ^ (((90 + 64) - 93) + 72);
        dN[71] = 100 ^ 44;
        dN[72] = (55 ^ 4) ^ (91 ^ 120);
        dN[73] = 126 ^ 83;
        dN[74] = "   ".length() ^ (109 ^ 64);
        dN[75] = 97 ^ 78;
        dN[76] = (((105 + 155) - 92) + 35) ^ (((159 + 56) - 161) + 125);
        dN[77] = 62 ^ 15;
        dN[78] = ((85 + 23) - 49) + 68;
        dN[79] = (-9219) & 98047;
        dN[80] = -(52 ^ 29);
        dN[81] = 119 ^ 121;
        dN[82] = (-3125) & 8127;
        dN[83] = -(8 ^ 2);
        dN[84] = (144 ^ 174) ^ (63 ^ 28);
        dN[85] = 149 ^ 130;
        dN[86] = (-1025) & 6025;
        dN[87] = (((73 + 136) - 121) + 49) ^ (((108 + 81) - 60) + 1);
        dN[88] = 173 ^ 197;
        dN[89] = (32 ^ 78) ^ "   ".length();
        dN[90] = (8 ^ 51) ^ (28 ^ 59);
        dN[91] = (-((-11047) & 32679)) & (-5) & 32751;
        dN[92] = (-4375) & 1004374;
        dN[93] = (106 ^ 32) ^ (18 ^ 61);
        dN[94] = (-((-3598) & 24399)) & (-1185) & 22527;
        dN[95] = (-10529) & 11071;
        dN[96] = (-4917) & 574929844;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(byte b, cN cNVar) {
        try {
            if (b == ((dN[78] ^ hW) ^ hW)) {
                C0073cs.dg();
                String utf = cNVar.b().readUTF();
                C0012al.W = utf;
                C0012al.l(utf);
                C0007ag.k(new StringBuffer().append(Y.b("VKPY\u001a\u0000\u0013\u000bF\u001c\u001d\"01 .79')#E")).append(utf).toString());
                int i = cNVar.b().readByte();
                C0007ag.k(new StringBuffer().append(Y.b("VKPY\u001a\u0000\u0013\u000bF\u001c\u001d\"01 .79')#ER\u0001\u001d\u0018=\u0011RE")).append(i).toString());
                if (i > 0) {
                    C0012al.d = new byte[i];
                    C0012al.a = new C0059ce[i];
                    for (int i2 = (dN[2] ^ hW) ^ hW; i2 < i; i2++) {
                        C0012al.d[i2] = cNVar.b().readByte();
                        C0007ag.k(new StringBuffer().append(C0012al.m[i2]).append(Y.b("VKPY\u001a\u0000\u0013\u000bF\u001c\u001d\"01 .79')#ER\u001b\u0011\u0005\u000b$\u0004\u0004\u0001\u001cRU")).append((int) C0012al.d[i2]).toString());
                        if (C0012al.d[i2] >= 0) {
                            C0012al.bo = (dN[3] ^ hW) ^ hW;
                            C0012al.a[i2] = new C0059ce();
                            C0012al.a[i2].ht = C0012al.d[i2];
                            C0012al.a[i2].gD = cNVar.b().readShort();
                            C0012al.a[i2].cg = cNVar.b().readShort();
                            C0012al.a[i2].cv = cNVar.b().readShort();
                            C0012al.a[i2].f261bY = cNVar.b().readShort();
                            C0012al.a[i2].f304gu = cNVar.b().readUTF();
                        }
                    }
                }
                C0012al.cN();
                C0012al.bk = (dN[2] ^ hW) ^ hW;
                C0059ce.aU = (dN[2] ^ hW) ^ hW;
                cK.bk = (dN[2] ^ hW) ^ hW;
                C0012al.aC = (dN[2] ^ hW) ^ hW;
                int i3 = (dN[2] ^ hW) ^ hW;
                int i4 = (dN[2] ^ hW) ^ hW;
                try {
                    if (!C0008ah.d(C0008ah.S).equals("")) {
                        i3 = (dN[3] ^ hW) ^ hW;
                    }
                    if (!C0008ah.d(new StringBuffer().append(C0008ah.O).append(C0012al.dq).toString()).equals("")) {
                        i4 = (dN[3] ^ hW) ^ hW;
                    }
                } catch (Exception e) {
                }
                if (!C0012al.bo && i3 == 0 && i4 == 0) {
                    C0012al.cC();
                    return;
                }
                if (C0008ah.c(C0012al.Y) == ((dN[1] ^ hW) ^ hW)) {
                    C0013am.bj = (dN[2] ^ hW) ^ hW;
                    C0073cs.f351a.cv();
                    return;
                }
                C0012al.a(C0008ah.c(C0012al.Y), (dN[2] ^ hW) ^ hW);
                if (C0012al.a == null || C0012al.a[C0012al.dq] == null) {
                    C0012al.cC();
                } else {
                    C0073cs.f349a.f(C0012al.a[C0012al.dq]);
                }
            }
        } catch (Exception e2) {
            C0007ag.k(Y.b("VKPY\u001a\u0000\u0013\u000bF\u001c\u001d\"01 .79')#ER\n\u001a\u0007\u001c]"));
            C0073cs.f351a.cv();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void h(cN cNVar) {
        try {
            switch (cNVar.b().readByte()) {
                case 2:
                    String utf = cNVar.b().readUTF();
                    C0012al.W = utf;
                    C0012al.l(utf);
                    try {
                        C0002ab.aP = cNVar.b().readByte() == ((dN[3] ^ hW) ^ hW) ? (dN[3] ^ hW) ^ hW : (dN[2] ^ hW) ^ hW;
                        break;
                    } catch (Exception e) {
                    }
                    bk = (dN[3] ^ hW) ^ hW;
                    if (cNVar != null) {
                        return;
                    } else {
                        return;
                    }
                default:
                    if (cNVar != null) {
                        return;
                    } else {
                        return;
                    }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        } finally {
            if (cNVar != null) {
                cNVar.ib();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0669 A[Catch: Exception -> 0x1069, TryCatch #0 {Exception -> 0x1069, blocks: (B:2:0x0000, B:4:0x001c, B:6:0x0029, B:8:0x00f8, B:10:0x010f, B:16:0x015f, B:18:0x018b, B:19:0x01ab, B:22:0x01c1, B:23:0x0200, B:26:0x0225, B:28:0x02c0, B:30:0x02d4, B:32:0x02fb, B:31:0x02e9, B:33:0x0325, B:35:0x0359, B:36:0x038d, B:38:0x03a3, B:39:0x03d2, B:41:0x03e8, B:42:0x0417, B:44:0x041f, B:47:0x044a, B:58:0x048d, B:50:0x045a, B:53:0x046a, B:56:0x047a, B:57:0x0485, B:59:0x04a3, B:61:0x04ac, B:63:0x04bb, B:64:0x04fd, B:67:0x053e, B:69:0x05a1, B:71:0x05c4, B:73:0x05de, B:83:0x063c, B:85:0x0656, B:87:0x0669, B:89:0x067c, B:90:0x06c0, B:75:0x05f7, B:77:0x060a, B:79:0x061d, B:82:0x0633, B:91:0x06f5, B:92:0x06fb, B:95:0x0734, B:97:0x0783, B:98:0x078c, B:99:0x07bf, B:101:0x07ca, B:103:0x07e0, B:104:0x07f2, B:107:0x07fd, B:108:0x0805, B:109:0x080b, B:111:0x0824, B:112:0x0827, B:114:0x0833, B:116:0x0839, B:118:0x083f, B:120:0x0853, B:122:0x0867, B:124:0x087b, B:126:0x088f, B:128:0x08a3, B:130:0x08b7, B:132:0x08cb, B:134:0x08df, B:137:0x08fe, B:138:0x091c, B:141:0x093b, B:228:0x1052, B:143:0x0954, B:146:0x0973, B:148:0x0996, B:150:0x09f5, B:152:0x0a0a, B:154:0x0a27, B:156:0x0a3e, B:153:0x0a1a, B:157:0x0a50, B:159:0x0a61, B:161:0x0a74, B:163:0x0a9f, B:164:0x0b09, B:186:0x0cbf, B:165:0x0b1d, B:167:0x0b55, B:169:0x0b5b, B:171:0x0bb7, B:174:0x0bcb, B:176:0x0be6, B:177:0x0bfa, B:182:0x0c20, B:184:0x0c4b, B:185:0x0cae, B:179:0x0c0c, B:187:0x0ccd, B:189:0x0cdb, B:190:0x0ce9, B:191:0x0cf1, B:192:0x0cf7, B:193:0x0d06, B:195:0x0d11, B:197:0x0d25, B:199:0x0d5e, B:200:0x0d8c, B:202:0x0dbd, B:203:0x0dec, B:204:0x0df7, B:205:0x0dfd, B:208:0x0e6b, B:210:0x0ebf, B:212:0x0ec5, B:214:0x0f47, B:216:0x0f94, B:218:0x0fbd, B:220:0x0fea, B:221:0x101c, B:215:0x0f68, B:227:0x104c, B:222:0x1024, B:224:0x1031, B:226:0x1044, B:11:0x0125, B:13:0x0140, B:15:0x014c, B:5:0x0024), top: B:233:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x067c A[Catch: Exception -> 0x1069, TryCatch #0 {Exception -> 0x1069, blocks: (B:2:0x0000, B:4:0x001c, B:6:0x0029, B:8:0x00f8, B:10:0x010f, B:16:0x015f, B:18:0x018b, B:19:0x01ab, B:22:0x01c1, B:23:0x0200, B:26:0x0225, B:28:0x02c0, B:30:0x02d4, B:32:0x02fb, B:31:0x02e9, B:33:0x0325, B:35:0x0359, B:36:0x038d, B:38:0x03a3, B:39:0x03d2, B:41:0x03e8, B:42:0x0417, B:44:0x041f, B:47:0x044a, B:58:0x048d, B:50:0x045a, B:53:0x046a, B:56:0x047a, B:57:0x0485, B:59:0x04a3, B:61:0x04ac, B:63:0x04bb, B:64:0x04fd, B:67:0x053e, B:69:0x05a1, B:71:0x05c4, B:73:0x05de, B:83:0x063c, B:85:0x0656, B:87:0x0669, B:89:0x067c, B:90:0x06c0, B:75:0x05f7, B:77:0x060a, B:79:0x061d, B:82:0x0633, B:91:0x06f5, B:92:0x06fb, B:95:0x0734, B:97:0x0783, B:98:0x078c, B:99:0x07bf, B:101:0x07ca, B:103:0x07e0, B:104:0x07f2, B:107:0x07fd, B:108:0x0805, B:109:0x080b, B:111:0x0824, B:112:0x0827, B:114:0x0833, B:116:0x0839, B:118:0x083f, B:120:0x0853, B:122:0x0867, B:124:0x087b, B:126:0x088f, B:128:0x08a3, B:130:0x08b7, B:132:0x08cb, B:134:0x08df, B:137:0x08fe, B:138:0x091c, B:141:0x093b, B:228:0x1052, B:143:0x0954, B:146:0x0973, B:148:0x0996, B:150:0x09f5, B:152:0x0a0a, B:154:0x0a27, B:156:0x0a3e, B:153:0x0a1a, B:157:0x0a50, B:159:0x0a61, B:161:0x0a74, B:163:0x0a9f, B:164:0x0b09, B:186:0x0cbf, B:165:0x0b1d, B:167:0x0b55, B:169:0x0b5b, B:171:0x0bb7, B:174:0x0bcb, B:176:0x0be6, B:177:0x0bfa, B:182:0x0c20, B:184:0x0c4b, B:185:0x0cae, B:179:0x0c0c, B:187:0x0ccd, B:189:0x0cdb, B:190:0x0ce9, B:191:0x0cf1, B:192:0x0cf7, B:193:0x0d06, B:195:0x0d11, B:197:0x0d25, B:199:0x0d5e, B:200:0x0d8c, B:202:0x0dbd, B:203:0x0dec, B:204:0x0df7, B:205:0x0dfd, B:208:0x0e6b, B:210:0x0ebf, B:212:0x0ec5, B:214:0x0f47, B:216:0x0f94, B:218:0x0fbd, B:220:0x0fea, B:221:0x101c, B:215:0x0f68, B:227:0x104c, B:222:0x1024, B:224:0x1031, B:226:0x1044, B:11:0x0125, B:13:0x0140, B:15:0x014c, B:5:0x0024), top: B:233:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x06c0 A[Catch: Exception -> 0x1069, TryCatch #0 {Exception -> 0x1069, blocks: (B:2:0x0000, B:4:0x001c, B:6:0x0029, B:8:0x00f8, B:10:0x010f, B:16:0x015f, B:18:0x018b, B:19:0x01ab, B:22:0x01c1, B:23:0x0200, B:26:0x0225, B:28:0x02c0, B:30:0x02d4, B:32:0x02fb, B:31:0x02e9, B:33:0x0325, B:35:0x0359, B:36:0x038d, B:38:0x03a3, B:39:0x03d2, B:41:0x03e8, B:42:0x0417, B:44:0x041f, B:47:0x044a, B:58:0x048d, B:50:0x045a, B:53:0x046a, B:56:0x047a, B:57:0x0485, B:59:0x04a3, B:61:0x04ac, B:63:0x04bb, B:64:0x04fd, B:67:0x053e, B:69:0x05a1, B:71:0x05c4, B:73:0x05de, B:83:0x063c, B:85:0x0656, B:87:0x0669, B:89:0x067c, B:90:0x06c0, B:75:0x05f7, B:77:0x060a, B:79:0x061d, B:82:0x0633, B:91:0x06f5, B:92:0x06fb, B:95:0x0734, B:97:0x0783, B:98:0x078c, B:99:0x07bf, B:101:0x07ca, B:103:0x07e0, B:104:0x07f2, B:107:0x07fd, B:108:0x0805, B:109:0x080b, B:111:0x0824, B:112:0x0827, B:114:0x0833, B:116:0x0839, B:118:0x083f, B:120:0x0853, B:122:0x0867, B:124:0x087b, B:126:0x088f, B:128:0x08a3, B:130:0x08b7, B:132:0x08cb, B:134:0x08df, B:137:0x08fe, B:138:0x091c, B:141:0x093b, B:228:0x1052, B:143:0x0954, B:146:0x0973, B:148:0x0996, B:150:0x09f5, B:152:0x0a0a, B:154:0x0a27, B:156:0x0a3e, B:153:0x0a1a, B:157:0x0a50, B:159:0x0a61, B:161:0x0a74, B:163:0x0a9f, B:164:0x0b09, B:186:0x0cbf, B:165:0x0b1d, B:167:0x0b55, B:169:0x0b5b, B:171:0x0bb7, B:174:0x0bcb, B:176:0x0be6, B:177:0x0bfa, B:182:0x0c20, B:184:0x0c4b, B:185:0x0cae, B:179:0x0c0c, B:187:0x0ccd, B:189:0x0cdb, B:190:0x0ce9, B:191:0x0cf1, B:192:0x0cf7, B:193:0x0d06, B:195:0x0d11, B:197:0x0d25, B:199:0x0d5e, B:200:0x0d8c, B:202:0x0dbd, B:203:0x0dec, B:204:0x0df7, B:205:0x0dfd, B:208:0x0e6b, B:210:0x0ebf, B:212:0x0ec5, B:214:0x0f47, B:216:0x0f94, B:218:0x0fbd, B:220:0x0fea, B:221:0x101c, B:215:0x0f68, B:227:0x104c, B:222:0x1024, B:224:0x1031, B:226:0x1044, B:11:0x0125, B:13:0x0140, B:15:0x014c, B:5:0x0024), top: B:233:0x0000 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public void i(cN cNVar) {
        int i;
        int i2;
        try {
            C0007ag.k(new StringBuffer().append(Y.b("YG]G\u000b\r\u0013\u001dUU")).append(C0059ce.m206c()).toString() == null ? Y.b("\u0006\u0000\u0002\u000b") : Y.b("I\u001b\u001b\u000b\u0004"));
            C0059ce c0059ceM206c = C0059ce.m206c();
            C0059ce c0059ceM206c2 = C0059ce.m206c();
            C0059ce.m206c();
            short s = cNVar.b().readShort();
            c0059ceM206c2.gv = s;
            c0059ceM206c.gV = s;
            C0059ce c0059ceM206c3 = C0059ce.m206c();
            C0059ce c0059ceM206c4 = C0059ce.m206c();
            C0059ce.m206c();
            short s2 = cNVar.b().readShort();
            c0059ceM206c4.gm = s2;
            c0059ceM206c3.gq = s2;
            C0059ce.m206c().gt = C0059ce.m206c().gV;
            C0059ce.m206c().gk = C0059ce.m206c().gq;
            C0007ag.k(new StringBuffer().append(Y.b("\u0000\u0010\u000f\u0003UE")).append(C0059ce.m206c().gD).append(Y.b("H\u0017\u0001\u0003\u0011XR")).append(C0059ce.m206c().cg).append(Y.b("H\u0019\u000b\u0001\u001cXR")).append(C0059ce.m206c().cv).append(Y.b("H\rSG")).append(C0059ce.m206c().gV).append(Y.b("H\fSG")).append(C0059ce.m206c().gq).append(Y.b("H\u0016\u0006\u0012\u0006\u0002R\u001b\u0007\u0016SG")).append(C0059ce.m206c().ht).toString());
            if (C0059ce.m206c().gV >= 0 && C0059ce.m206c().gV <= ((dN[24] ^ hW) ^ hW)) {
                C0059ce.m206c().f275bU = (dN[3] ^ hW) ^ hW;
            } else if (C0059ce.m206c().gV >= C0023aw.bC - ((dN[24] ^ hW) ^ hW) && C0059ce.m206c().gV <= C0023aw.bC) {
                C0059ce.m206c().f275bU = (dN[1] ^ hW) ^ hW;
            }
            byte b = cNVar.b().readByte();
            C0007ag.k(new StringBuffer().append(Y.b("\u001e2\u0001G\u001b\f\b\nUU")).append((int) b).toString());
            if (!C0075cu.b.bs) {
                C0075cu.b.bF = C0059ce.m206c().gV - C0075cu.iR;
                C0075cu.b.bB = C0059ce.m206c().gq - C0075cu.iW;
            }
            for (int i3 = (dN[2] ^ hW) ^ hW; i3 < b; i3++) {
                new C0025ay(cNVar.b().readShort(), cNVar.b().readShort(), cNVar.b().readShort(), cNVar.b().readShort(), cNVar.b().readBoolean(), cNVar.b().readBoolean(), cNVar.b().readUTF());
            }
            byte b2 = cNVar.b().readByte();
            cO.ak.removeAllElements();
            for (int i4 = (dN[2] ^ hW) ^ hW; i4 < b2; i4 = (byte) (i4 + ((dN[3] ^ hW) ^ hW))) {
                cO cOVar = new cO(i4, cNVar.b().readBoolean(), cNVar.b().readBoolean(), cNVar.b().readBoolean(), cNVar.b().readBoolean(), cNVar.b().readBoolean(), cNVar.b().readShort(), cNVar.b().readByte(), cNVar.b().readLong(), cNVar.b().readByte(), cNVar.b().readLong(), cNVar.b().readShort(), cNVar.b().readShort(), cNVar.b().readByte(), cNVar.b().readByte());
                cOVar.dr = cOVar.f205do;
                cOVar.dt = cOVar.dq;
                cOVar.bB = cNVar.b().readBoolean();
                if (cO.a[cOVar.df].ag != 0) {
                    if (i4 % ((dN[13] ^ hW) ^ hW) == 0) {
                        cOVar.dO = (dN[1] ^ hW) ^ hW;
                    } else {
                        cOVar.dO = (dN[3] ^ hW) ^ hW;
                    }
                    cOVar.f205do += ((dN[10] ^ hW) ^ hW) - (i4 % ((dN[28] ^ hW) ^ hW));
                }
                cOVar.dW = (dN[2] ^ hW) ^ hW;
                C0030bc c0030bc = cOVar.df == ((dN[35] ^ hW) ^ hW) ? new C0030bc(i4, (short) cOVar.f205do, (short) cOVar.dq, (dN[35] ^ hW) ^ hW, cOVar.bt, cOVar.ae, cOVar.dD) : null;
                aK aKVar = cOVar.df == ((dN[70] ^ hW) ^ hW) ? new aK(i4, (short) cOVar.f205do, (short) cOVar.dq, (dN[70] ^ hW) ^ hW, cOVar.bt, cOVar.ae) : null;
                C0043bp c0043bp = cOVar.df == ((dN[71] ^ hW) ^ hW) ? new C0043bp(i4, (short) cOVar.f205do, (short) cOVar.dq, (dN[71] ^ hW) ^ hW, cOVar.bt, cOVar.ae) : null;
                C0034bg c0034bg = cOVar.bB ? new C0034bg(i4, (short) cOVar.f205do, (short) cOVar.dq, cOVar.df, cOVar.bt, cOVar.ae) : null;
                if (c0034bg != null) {
                    C0075cu.f380ae.addElement(c0034bg);
                } else if (c0030bc != null) {
                    C0075cu.f380ae.addElement(c0030bc);
                } else if (aKVar != null) {
                    C0075cu.f380ae.addElement(aKVar);
                } else if (c0043bp != null) {
                    C0075cu.f380ae.addElement(c0043bp);
                } else {
                    C0075cu.f380ae.addElement(cOVar);
                }
            }
            if (C0059ce.m206c().d != null && C0075cu.b(C0059ce.m206c().d.bi) == null) {
                C0059ce.m206c().d.id();
                C0059ce.m206c().d.f205do = C0059ce.m206c().gV;
                C0059ce.m206c().d.dq = C0059ce.m206c().gq - ((dN[6] ^ hW) ^ hW);
                C0075cu.f380ae.addElement(C0059ce.m206c().d);
            }
            cNVar.b().readByte();
            byte b3 = cNVar.b().readByte();
            C0007ag.k(new StringBuffer().append(Y.b("&%-G\u001b\f\b\nUU")).append((int) b3).toString());
            for (int i5 = (dN[2] ^ hW) ^ hW; i5 < b3; i5++) {
                byte b4 = cNVar.b().readByte();
                short s3 = cNVar.b().readShort();
                short s4 = cNVar.b().readShort();
                byte b5 = cNVar.b().readByte();
                C0007ag.k(new StringBuffer().append(Y.b("\u001c\u0010\u0003\u0017\t\t\u0006\nHHN")).append((int) b5).toString());
                short s5 = cNVar.b().readShort();
                C0007ag.k(Y.b("Y"));
                if (b5 != ((dN[16] ^ hW) ^ hW)) {
                    C0007ag.k(Y.b("Z"));
                    if (C0059ce.m206c().f287a.i < ((dN[17] ^ hW) ^ hW) || (C0059ce.m206c().f287a.i == ((dN[17] ^ hW) ^ hW) && C0059ce.m206c().f287a.bC <= ((dN[3] ^ hW) ^ hW))) {
                        if (b5 != ((dN[17] ^ hW) ^ hW) && b5 != ((dN[22] ^ hW) ^ hW) && b5 != ((dN[41] ^ hW) ^ hW)) {
                            C0007ag.k(Y.b("["));
                            if (C0059ce.m206c().f287a.i < ((dN[16] ^ hW) ^ hW) || b5 != ((dN[72] ^ hW) ^ hW)) {
                                if (b5 == ((dN[8] ^ hW) ^ hW)) {
                                    C0075cu.m227a().f396a = new cL(i5, b4, s3, s4, b5, s5);
                                    C0014an.a().c(((dN[0] ^ hW) ^ hW) == true ? (byte) 1 : (byte) 0);
                                    C0075cu.ab.addElement(C0075cu.m227a().f396a);
                                    C0007ag.k(Y.b("]"));
                                } else {
                                    C0075cu.ab.addElement(new cW(i5, b4, s3, s4 + ((dN[13] ^ hW) ^ hW), b5, s5));
                                    C0007ag.k(Y.b("^"));
                                }
                            }
                        }
                    } else if (C0059ce.m206c().f287a.i < ((dN[16] ^ hW) ^ hW)) {
                        if (b5 == ((dN[8] ^ hW) ^ hW)) {
                            C0075cu.m227a().f396a = new cL(i5, b4, s3, s4, b5, s5);
                            C0014an.a().c(((dN[0] ^ hW) ^ hW) == true ? (byte) 1 : (byte) 0);
                            C0075cu.ab.addElement(C0075cu.m227a().f396a);
                            C0007ag.k(Y.b("]"));
                        } else {
                            C0075cu.ab.addElement(new cW(i5, b4, s3, s4 + ((dN[13] ^ hW) ^ hW), b5, s5));
                            C0007ag.k(Y.b("^"));
                        }
                    } else if (b5 == ((dN[8] ^ hW) ^ hW)) {
                        C0075cu.m227a().f396a = new cL(i5, b4, s3, s4, b5, s5);
                        C0014an.a().c(((dN[0] ^ hW) ^ hW) == true ? (byte) 1 : (byte) 0);
                        C0075cu.ab.addElement(C0075cu.m227a().f396a);
                        C0007ag.k(Y.b("]"));
                    } else {
                        C0075cu.ab.addElement(new cW(i5, b4, s3, s4 + ((dN[13] ^ hW) ^ hW), b5, s5));
                        C0007ag.k(Y.b("^"));
                    }
                }
            }
            byte b6 = cNVar.b().readByte();
            C0007ag.k(new StringBuffer().append(Y.b("\u0001\u0001\u000b\nH\u0016\u001b\u0015\rUSG")).append((int) b6).toString());
            for (int i6 = (dN[2] ^ hW) ^ hW; i6 < b6; i6++) {
                short s6 = cNVar.b().readShort();
                short s7 = cNVar.b().readShort();
                short s8 = cNVar.b().readShort();
                short s9 = cNVar.b().readShort();
                int i7 = cNVar.b().readInt();
                int i8 = (dN[2] ^ hW) ^ hW;
                if (i7 == ((dN[14] ^ hW) ^ hW)) {
                    i8 = cNVar.b().readShort();
                }
                cF cFVar = new cF(i7, s6, s7, s8, s9, i8 == true ? (short) 1 : (short) 0);
                int i9 = (dN[2] ^ hW) ^ hW;
                for (int i10 = (dN[2] ^ hW) ^ hW; i10 < C0075cu.ad.size(); i10++) {
                    if (((cF) C0075cu.ad.elementAt(i10)).jz == cFVar.jz) {
                        i9 = (dN[3] ^ hW) ^ hW;
                        break;
                    }
                }
                if (i9 == 0) {
                    C0075cu.ad.addElement(cFVar);
                }
            }
            C0023aw.f174y.removeAllElements();
            if (aA.bH == ((dN[3] ^ hW) ^ hW)) {
                C0058cd.Z();
            }
            C0058cd.K.removeAllElements();
            if (!C0073cs.aJ || ((C0073cs.aJ && C0023aw.l()) || C0023aw.f175h == ((dN[73] ^ hW) ^ hW) || C0023aw.f175h == ((dN[74] ^ hW) ^ hW) || C0023aw.f175h == ((dN[75] ^ hW) ^ hW) || C0023aw.f175h == ((dN[30] ^ hW) ^ hW) || C0023aw.f175h == ((dN[76] ^ hW) ^ hW) || C0023aw.f175h == ((dN[66] ^ hW) ^ hW) || C0023aw.f175h == ((dN[32] ^ hW) ^ hW) || C0023aw.f175h == ((dN[77] ^ hW) ^ hW))) {
                short s10 = cNVar.b().readShort();
                for (int i11 = (dN[2] ^ hW) ^ hW; i11 < s10; i11++) {
                    short s11 = cNVar.b().readShort();
                    short s12 = cNVar.b().readShort();
                    short s13 = cNVar.b().readShort();
                    if (C0023aw.a(s11) != null) {
                        C0058cd c0058cdA = C0023aw.a(s11);
                        C0058cd c0058cd = new C0058cd();
                        c0058cd.bC = s11;
                        c0058cd.i = c0058cdA.i;
                        c0058cd.cu = c0058cdA.cu;
                        c0058cd.di = c0058cdA.di;
                        c0058cd.bF = s12 * C0023aw.U;
                        c0058cd.bD = s13 * C0023aw.U;
                        c0058cd.ak = c0058cdA.ak;
                        if (C0023aw.e(c0058cd.bC)) {
                            c0058cd.bH = i11 % ((dN[0] ^ hW) ^ hW) == 0 ? (dN[2] ^ hW) ^ hW : (dN[0] ^ hW) ^ hW;
                            if (C0023aw.f175h == ((dN[73] ^ hW) ^ hW)) {
                                c0058cd.bH = (dN[2] ^ hW) ^ hW;
                            }
                        }
                        if (!C0058cd.c.containsKey(String.valueOf((int) c0058cd.i))) {
                            if (aA.bH == ((dN[3] ^ hW) ^ hW)) {
                                Image imageC = bQ.c(new StringBuffer().append(Y.b("G\u0018\u000f\u0017*\u0004\u0011\u0004/\u0007\u0001\u0012\u0006\u0001]")).append((int) c0058cd.i).append(Y.b("F\u0005\u0000\u0000")).toString());
                                Image imageCreateRGBImage = imageC;
                                if (imageC == null) {
                                    int[] iArr = new int[(dN[3] ^ hW) ^ hW];
                                    iArr[(dN[2] ^ hW) ^ hW] = (dN[25] ^ hW) ^ hW;
                                    imageCreateRGBImage = Image.createRGBImage(iArr, (dN[3] ^ hW) ^ hW, (dN[3] ^ hW) ^ hW, (dN[3] ^ hW) ^ hW);
                                    C0015ao.b().i();
                                    C0014an.a().c(c0058cd.i);
                                }
                                C0058cd.c.put(String.valueOf((int) c0058cd.i), imageCreateRGBImage);
                            } else {
                                int i12 = (dN[2] ^ hW) ^ hW;
                                byte[] bArrA = C0008ah.a(new StringBuffer().append(aA.bH).append(Y.b("\n\u0012'\u0013\r\b")).append((int) c0058cd.i).toString());
                                if (bArrA != null) {
                                    if (C0058cd.l != null) {
                                        C0007ag.k(new StringBuffer().append(Y.b(";\u0018\u000f\u000b\u0004ER\u0003\t\u0006\u001aZH")).append(bArrA.length % ((dN[78] ^ hW) ^ hW)).append(Y.b("\u0006\u0010\u0019G>\u0000\u0000\u001c\u0001\u001a\u0000ZH")).append((int) C0058cd.l[c0058cd.i]).toString());
                                        if (bArrA.length % ((dN[78] ^ hW) ^ hW) != C0058cd.l[c0058cd.i]) {
                                            i12 = (dN[3] ^ hW) ^ hW;
                                        }
                                    }
                                    if (i12 == 0) {
                                        Image imageCreateImage = Image.createImage(bArrA, (dN[2] ^ hW) ^ hW, bArrA.length);
                                        if (imageCreateImage != null) {
                                            C0058cd.c.put(String.valueOf((int) c0058cd.i), imageCreateImage);
                                        } else {
                                            int i13 = (dN[3] ^ hW) ^ hW;
                                        }
                                    }
                                } else {
                                    int i14 = (dN[3] ^ hW) ^ hW;
                                }
                                if (i12 != 0) {
                                    Image imageC2 = bQ.c(new StringBuffer().append(Y.b("G\u0018\u000f\u0017*\u0004\u0011\u0004/\u0007\u0001\u0012\u0006\u0001]")).append((int) c0058cd.i).append(Y.b("F\u0005\u0000\u0000")).toString());
                                    Image imageCreateRGBImage2 = imageC2;
                                    if (imageC2 == null) {
                                        int[] iArr2 = new int[(dN[3] ^ hW) ^ hW];
                                        iArr2[(dN[2] ^ hW) ^ hW] = (dN[25] ^ hW) ^ hW;
                                        imageCreateRGBImage2 = Image.createRGBImage(iArr2, (dN[3] ^ hW) ^ hW, (dN[3] ^ hW) ^ hW, (dN[3] ^ hW) ^ hW);
                                        C0014an.a().c(c0058cd.i);
                                    }
                                    C0058cd.c.put(String.valueOf((int) c0058cd.i), imageCreateRGBImage2);
                                }
                            }
                            C0058cd.J.addElement(String.valueOf((int) c0058cd.i));
                        }
                        if (!C0058cd.c(String.valueOf((int) c0058cd.i))) {
                            C0058cd.K.addElement(String.valueOf((int) c0058cd.i));
                        }
                        C0023aw.f174y.addElement(c0058cd);
                    }
                }
                int i15 = (dN[2] ^ hW) ^ hW;
                while (i15 < C0058cd.J.size()) {
                    String str = (String) C0058cd.J.elementAt(i15);
                    if (!C0058cd.c(str)) {
                        C0058cd.c.remove(str);
                        if (C0058cd.c.containsKey(new StringBuffer().append(str).append(Y.b("\n\u0019\u000b\t\f")).append((dN[3] ^ hW) ^ hW).toString())) {
                            C0058cd.c.remove(new StringBuffer().append(str).append(Y.b("\n\u0019\u000b\t\f")).append((dN[3] ^ hW) ^ hW).toString());
                        }
                        if (C0058cd.c.containsKey(new StringBuffer().append(str).append(Y.b("\n\u0019\u000b\t\f")).append((dN[13] ^ hW) ^ hW).toString())) {
                            C0058cd.c.remove(new StringBuffer().append(str).append(Y.b("\n\u0019\u000b\t\f")).append((dN[13] ^ hW) ^ hW).toString());
                        }
                        C0058cd.J.removeElementAt(i15);
                        i15--;
                    }
                    i15++;
                }
                C0056cb.bt = (dN[2] ^ hW) ^ hW;
                C0056cb.bD = (dN[2] ^ hW) ^ hW;
                C0068cn.s.removeAllElements();
                C0056cb.s.removeAllElements();
                C0069co.J.removeAllElements();
                short s14 = cNVar.b().readShort();
                System.out.println(new StringBuffer().append(Y.b("\u0006>\u000b\u001eUE")).append((int) s14).toString());
                for (int i16 = (dN[2] ^ hW) ^ hW; i16 < s14; i16++) {
                    String utf = cNVar.b().readUTF();
                    String utf2 = cNVar.b().readUTF();
                    System.out.println(new StringBuffer().append(Y.b("\u0003\u0010\u0017ZH")).append(utf).append(Y.b("H\u0003\u000f\u000b\u001d\u0000OO")).append(utf2).append(Y.b("EXCJEH_BEXCJEH_BEXCJEH_BEXCJEH_BEXCJEH_BEXCJEH_BEXCJEH_BEXCJEH_BEXCJ")).toString());
                    if (utf.equals(Y.b("\r\u0013\b"))) {
                        if (C0002ab.bU <= 0) {
                            String[] strArrA = C0007ag.a(utf2, Y.b("F"), (dN[2] ^ hW) ^ hW);
                            int i17 = Integer.parseInt(strArrA[(dN[2] ^ hW) ^ hW]);
                            int i18 = Integer.parseInt(strArrA[(dN[3] ^ hW) ^ hW]);
                            int i19 = Integer.parseInt(strArrA[(dN[0] ^ hW) ^ hW]);
                            int i20 = Integer.parseInt(strArrA[(dN[13] ^ hW) ^ hW]);
                            if (strArrA.length <= ((dN[8] ^ hW) ^ hW)) {
                                i = (dN[1] ^ hW) ^ hW;
                                i2 = (dN[3] ^ hW) ^ hW;
                            } else {
                                i = Integer.parseInt(strArrA[(dN[8] ^ hW) ^ hW]);
                                i2 = Integer.parseInt(strArrA[(dN[15] ^ hW) ^ hW]);
                            }
                            C0069co c0069co = new C0069co(i17, i19, i20, i18, i, i2);
                            if (strArrA.length > ((dN[16] ^ hW) ^ hW)) {
                                c0069co.bH = Integer.parseInt(strArrA[(dN[16] ^ hW) ^ hW]);
                                if (strArrA.length > ((dN[17] ^ hW) ^ hW)) {
                                    c0069co.bB = Integer.parseInt(strArrA[(dN[17] ^ hW) ^ hW]);
                                    c0069co.bF = Integer.parseInt(strArrA[(dN[22] ^ hW) ^ hW]);
                                }
                            }
                            C0068cn.a(c0069co);
                        }
                    } else if (utf.equals(Y.b("\n\u0010\b\u0001")) && C0002ab.bU <= ((dN[3] ^ hW) ^ hW)) {
                        C0056cb.l(Integer.parseInt(utf2));
                    }
                }
            } else {
                short s15 = cNVar.b().readShort();
                for (int i21 = (dN[2] ^ hW) ^ hW; i21 < s15; i21++) {
                    cNVar.b().readShort();
                    cNVar.b().readShort();
                    cNVar.b().readShort();
                }
                short s16 = cNVar.b().readShort();
                for (int i22 = (dN[2] ^ hW) ^ hW; i22 < s16; i22++) {
                    cNVar.b().readUTF();
                    cNVar.b().readUTF();
                }
            }
            C0023aw.dP = cNVar.b().readByte();
            a(cNVar.b().readByte());
        } catch (Exception e) {
            C0007ag.j(Y.b("VKPYV[LQVKPYV[LQVKPYV[LQVKPYV[LO$\u001a\u000f\u0003\u0005\u0004\u0002O\u0003\u001d\u0001\t\u000fE\u0006\u0007\t\u001b\u0006G\u000b\n\u001c\b"));
            C0073cs.cf();
            C0012al.aC = (dN[3] ^ hW) ^ hW;
            C0073cs.dg();
            C0082e.o();
        }
        C0073cs.bt = (dN[2] ^ hW) ^ hW;
        C0007ag.j(Y.b("VKPYV[LQVKPYV[LQVKPYV[LQVKPYV[LO$\u001a\u000f\u0003\u0005\u0004\u0002O\u001c\u001d\u000f\t\u0000E\u0011\u0000\u0006\u0012"));
        C0084g.w();
    }

    @Override // nro.InterfaceC0079cy
    public final void d(boolean z) {
        if (!z) {
            if (C0073cs.f361a == C0073cs.f347a && !C0014an.br) {
                C0073cs.f347a.dy();
            }
            if (C0073cs.f361a != C0073cs.f343a || C0014an.br) {
                return;
            }
        }
        bQ.b(z);
    }

    /* JADX WARN: Code duplicated, block: B:332:0x1546  */
    /* JADX WARN: Code duplicated, block: B:457:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public void j(cN cNVar) {
        try {
            try {
                byte b = cNVar.b().readByte();
                C0007ag.k(new StringBuffer().append(Y.b("\u001b\u0000\f]H")).append((int) b).toString());
                switch (b) {
                    case 0:
                        C0006af.f148u = new cT("");
                        C0036bi.s.removeAllElements();
                        C0075cu.Z.removeAllElements();
                        C0075cu.ad.removeAllElements();
                        C0059ce.f293i.removeAllElements();
                        C0075cu.ch();
                        C0075cu.r = C0059ce.m206c();
                        C0059ce.m206c().hf = cNVar.b().readInt();
                        C0059ce.m206c().ea = cNVar.b().readByte();
                        C0059ce.m206c().ht = cNVar.b().readByte();
                        C0059ce.m206c().gD = cNVar.b().readShort();
                        C0007ag.k(new StringBuffer().append(Y.b("+\u001d\u000f\u0015H\r\u0017\u000e\fUSG")).append(C0059ce.m206c().gD).append(Y.b("C^ELCNYDC^ELCNYDC^ELCNYDC^ELCNYDC")).toString());
                        C0059ce.m206c().f304gu = cNVar.b().readUTF();
                        C0059ce.m206c().f255au = cNVar.b().readByte();
                        C0059ce.m206c().al = cNVar.b().readByte();
                        C0059ce.m206c().as = cNVar.b().readLong();
                        C0059ce.m206c().gD();
                        C0059ce.m206c().dz = cNVar.b().readShort();
                        C0059ce.m206c().dx = cNVar.b().readShort();
                        C0059ce.m206c().f240a = C0075cu.f374a[cNVar.b().readByte()];
                        C0059ce.m206c().N.removeAllElements();
                        C0059ce.m206c().O.removeAllElements();
                        C0075cu.m227a().bf = C0059ce.m206c().aN;
                        C0075cu.m227a().bs = C0059ce.m206c().aF;
                        byte b2 = cNVar.b().readByte();
                        for (int i = (dN[2] ^ hW) ^ hW; i < b2; i = (byte) (i + ((dN[3] ^ hW) ^ hW))) {
                            c(bT.a(cNVar.b().readShort()));
                        }
                        C0075cu.m227a();
                        C0075cu.cb();
                        C0075cu.m227a();
                        C0059ce.m206c().aI = cNVar.b().readLong();
                        C0059ce.m206c().cQ = cNVar.b().readInt();
                        C0059ce.m206c().gF = cNVar.b().readInt();
                        C0059ce.m206c().f239M = bQ.d(C0059ce.m206c().gF);
                        C0059ce.m206c().dP = bQ.d(C0059ce.m206c().cQ);
                        C0059ce.m206c().f306cp = C0007ag.d(C0059ce.m206c().aI);
                        C0059ce.m206c().f279c = new cE[cNVar.b().readByte()];
                        try {
                            C0059ce.m206c().gs();
                            for (int i2 = (dN[2] ^ hW) ^ hW; i2 < C0059ce.m206c().f279c.length; i2++) {
                                short s = cNVar.b().readShort();
                                if (s != ((dN[1] ^ hW) ^ hW)) {
                                    cI cIVarA = C0051bx.a(s);
                                    byte b3 = cIVarA.aJ;
                                    C0059ce.m206c().f279c[i2] = new cE();
                                    C0059ce.m206c().f279c[i2].a = cIVarA;
                                    C0059ce.m206c().f279c[i2].jw = cNVar.b().readInt();
                                    C0059ce.m206c();
                                    cNVar.b().readUTF();
                                    C0059ce.m206c();
                                    cNVar.b().readUTF();
                                    int unsignedByte = cNVar.b().readUnsignedByte();
                                    C0007ag.k(new StringBuffer().append(Y.b("\u0007\u0005\u001a\u000e\u0007\u000bR\u001c\u0001\u000f\u000bZH")).append(unsignedByte).toString());
                                    if (unsignedByte != 0) {
                                        C0059ce.m206c().f279c[i2].b = new cG[unsignedByte];
                                        for (int i3 = (dN[2] ^ hW) ^ hW; i3 < C0059ce.m206c().f279c[i2].b.length; i3++) {
                                            cG cGVarA = a(cNVar);
                                            if (cGVarA != null) {
                                                C0059ce.m206c().f279c[i2].b[i3] = cGVarA;
                                            }
                                        }
                                    }
                                    if (b3 == 0) {
                                        C0007ag.k(new StringBuffer().append(Y.b("\u001c\u001a\u0007G\f\u0004\u000bOUHSZUXORUHSZUXORUHSZUXORUHSZUXORUHSZUXO")).append(C0059ce.m206c().cg).toString());
                                        C0059ce.m206c().cg = C0059ce.m206c().f279c[i2].a.e;
                                    } else if (b3 == ((dN[3] ^ hW) ^ hW)) {
                                        C0059ce.m206c().cv = C0059ce.m206c().f279c[i2].a.e;
                                        C0007ag.k(new StringBuffer().append(Y.b("\u001c\u001a\u0007G\f\u0004\u000bOUHSZUXORUHSZUXORUHSZUXORUHSZUXORUHSZUXO")).append(C0059ce.m206c().cv).toString());
                                    }
                                }
                                break;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        C0059ce.m206c().f233a = new cE[cNVar.b().readByte()];
                        C0075cu.je = (dN[2] ^ hW) ^ hW;
                        C0075cu.bQ = (dN[2] ^ hW) ^ hW;
                        C0075cu.aY = (dN[2] ^ hW) ^ hW;
                        for (int i4 = (dN[2] ^ hW) ^ hW; i4 < C0059ce.m206c().f233a.length; i4++) {
                            short s2 = cNVar.b().readShort();
                            if (s2 != ((dN[1] ^ hW) ^ hW)) {
                                C0059ce.m206c().f233a[i4] = new cE();
                                C0059ce.m206c().f233a[i4].a = C0051bx.a(s2);
                                C0059ce.m206c().f233a[i4].jw = cNVar.b().readInt();
                                C0059ce.m206c();
                                cNVar.b().readUTF();
                                C0059ce.m206c();
                                cNVar.b().readUTF();
                                C0059ce.m206c().f233a[i4].di = i4;
                                int i5 = cNVar.b().readByte();
                                if (i5 != 0) {
                                    C0059ce.m206c().f233a[i4].b = new cG[i5];
                                    for (int i6 = (dN[2] ^ hW) ^ hW; i6 < C0059ce.m206c().f233a[i4].b.length; i6++) {
                                        cG cGVarA2 = a(cNVar);
                                        if (cGVarA2 != null) {
                                            C0059ce.m206c().f233a[i4].b[i6] = cGVarA2;
                                            C0059ce.m206c().f233a[i4].hJ();
                                        }
                                    }
                                }
                                if (C0059ce.m206c().f233a[i4].a.aJ == ((dN[16] ^ hW) ^ hW)) {
                                    C0075cu.je += C0059ce.m206c().f233a[i4].jw;
                                }
                                if (s2 == ((dN[19] ^ hW) ^ hW)) {
                                    C0075cu.bQ = C0059ce.m206c().f233a[i4].jw > 0 ? (dN[3] ^ hW) ^ hW : (dN[2] ^ hW) ^ hW;
                                } else if (s2 == ((dN[20] ^ hW) ^ hW) && !C0075cu.bQ) {
                                    C0075cu.aY = C0059ce.m206c().f233a[i4].jw > 0 ? (dN[3] ^ hW) ^ hW : (dN[2] ^ hW) ^ hW;
                                }
                            }
                        }
                        C0059ce.m206c().f265b = new cE[cNVar.b().readByte()];
                        C0073cs.f345a.bQ = (dN[2] ^ hW) ^ hW;
                        for (int i7 = (dN[2] ^ hW) ^ hW; i7 < C0059ce.m206c().f265b.length; i7++) {
                            short s3 = cNVar.b().readShort();
                            if (s3 != ((dN[1] ^ hW) ^ hW)) {
                                C0059ce.m206c().f265b[i7] = new cE();
                                C0059ce.m206c().f265b[i7].a = C0051bx.a(s3);
                                C0059ce.m206c().f265b[i7].jw = cNVar.b().readInt();
                                C0059ce.m206c();
                                cNVar.b().readUTF();
                                C0059ce.m206c();
                                cNVar.b().readUTF();
                                C0059ce.m206c().f265b[i7].b = new cG[cNVar.b().readByte()];
                                for (int i8 = (dN[2] ^ hW) ^ hW; i8 < C0059ce.m206c().f265b[i7].b.length; i8++) {
                                    cG cGVarA3 = a(cNVar);
                                    if (cGVarA3 != null) {
                                        C0059ce.m206c().f265b[i7].b[i8] = cGVarA3;
                                        C0059ce.m206c().f265b[i7].hJ();
                                    }
                                }
                                C0073cs.f345a.bQ += (dN[3] ^ hW) ^ hW;
                            }
                        }
                        C0059ce.m206c().hw = (dN[8] ^ hW) ^ hW;
                        C0008ah.c(new StringBuffer().append(C0059ce.m206c().f304gu).append(Y.b("\u001e\u0016\u0007")).toString());
                        int i9 = cNVar.b().readShort();
                        C0059ce.i = new short[i9];
                        C0059ce.f283j = new short[i9];
                        for (int i10 = (dN[2] ^ hW) ^ hW; i10 < i9; i10++) {
                            C0059ce.i[i10] = cNVar.b().readShort();
                            C0059ce.f283j[i10] = cNVar.b().readShort();
                        }
                        C0075cu.b.h[C0059ce.m206c().ht][(dN[2] ^ hW) ^ hW] = cNVar.b().readShort();
                        C0075cu.b.h[C0059ce.m206c().ht][(dN[3] ^ hW) ^ hW] = cNVar.b().readShort();
                        C0075cu.b.h[C0059ce.m206c().ht][(dN[0] ^ hW) ^ hW] = cNVar.b().readShort();
                        C0059ce.m206c().bm = cNVar.b().readByte() == ((dN[3] ^ hW) ^ hW) ? (dN[3] ^ hW) ^ hW : (dN[2] ^ hW) ^ hW;
                        C0075cu.bh = bQ.a() - (((long) cNVar.b().readInt()) * 1000);
                        C0075cu.az = cNVar.b().readByte();
                        C0007ag.k(new StringBuffer().append(Y.b("\f\u0010\u0002\u0013\tE\u0006\u0006\u0005\u0010SG")).append(C0075cu.bh).toString());
                        C0014an c0014anA = C0014an.a();
                        byte b4 = (byte) C0059ce.m206c().ht;
                        cN cNVar2 = null;
                        try {
                            try {
                                cN cNVar3 = new cN(((dN[80] ^ hW) ^ hW) == true ? (byte) 1 : (byte) 0);
                                cNVar2 = cNVar3;
                                cNVar3.m173b().writeByte(b4);
                                c0014anA.f161a.b(cNVar2);
                                cNVar2.ib();
                            } catch (Throwable th) {
                                cNVar2.ib();
                                throw th;
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            cNVar2.ib();
                        }
                        C0014an.a();
                        try {
                            C0059ce.m206c().y = cNVar.b().readShort();
                            C0059ce.m206c().u = cNVar.b().readByte();
                            C0059ce.m206c().w = cNVar.b().readShort();
                            break;
                        } catch (Exception e3) {
                        }
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 1:
                        C0059ce.m206c().f240a = C0075cu.f374a[cNVar.b().readByte()];
                        C0059ce.m206c().aC = cNVar.b().readLong();
                        C0059ce.m206c().N.removeAllElements();
                        C0059ce.m206c().O.removeAllElements();
                        C0059ce.m206c().f258d = null;
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 2:
                        if (C0059ce.m206c().hw != ((dN[81] ^ hW) ^ hW) && C0059ce.m206c().hw != ((dN[15] ^ hW) ^ hW)) {
                            C0059ce.m206c().aN = C0059ce.m206c().ar;
                            C0059ce.m206c().aF = C0059ce.m206c().aE;
                        }
                        C0059ce.m206c().N.removeAllElements();
                        C0059ce.m206c().O.removeAllElements();
                        byte b5 = cNVar.b().readByte();
                        for (int i11 = (dN[2] ^ hW) ^ hW; i11 < b5; i11 = (byte) (i11 + ((dN[3] ^ hW) ^ hW))) {
                            short s4 = cNVar.b().readShort();
                            C0007ag.k(new StringBuffer().append(Y.b("\u001b\u001e\u0007\u0003\fE\u001b\u000bH\u0018\u0017GH\u0006\u001a\u000e\u001aHN")).append((int) s4).toString());
                            c(bT.a(s4));
                        }
                        C0075cu.m227a();
                        C0075cu.cb();
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 3:
                    case 16:
                    case 17:
                    case 18:
                    case 20:
                    case 21:
                    case 22:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    default:
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 4:
                        C0059ce.m206c().aI = cNVar.b().readLong();
                        C0059ce.m206c().gF = cNVar.b().readInt();
                        C0059ce.m206c().aN = cNVar.b().readLong();
                        C0059ce.m206c().aF = cNVar.b().readLong();
                        C0059ce.m206c().cQ = cNVar.b().readInt();
                        C0059ce.m206c().f239M = bQ.d(C0059ce.m206c().gF);
                        C0059ce.m206c().dP = bQ.d(C0059ce.m206c().cQ);
                        C0059ce.m206c().f306cp = C0007ag.c(C0059ce.m206c().aI);
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 5:
                        long j = C0059ce.m206c().aN;
                        C0059ce.m206c().aN = cNVar.b().readLong();
                        C0007ag.k(new StringBuffer().append(Y.b("\u0000\u0005\t\b\u000bERR")).append(C0059ce.m206c().hA).append(Y.b("H\u001d\u001eG\u000e\u0010\u001e\u0003UU")).append(C0059ce.m206c().ar).toString());
                        if (C0059ce.m206c().aN > j && C0059ce.m206c().al != ((dN[8] ^ hW) ^ hW)) {
                            C0075cu.a(new StringBuffer().append(Y.b("C")).append(C0059ce.m206c().aN - j).append(Y.b("H")).append(aM.dJ).toString(), C0059ce.m206c().gV, (C0059ce.m206c().gq - C0059ce.m206c().eL) - ((dN[28] ^ hW) ^ hW), (dN[2] ^ hW) ^ hW, (dN[1] ^ hW) ^ hW, (dN[41] ^ hW) ^ hW);
                            aY.a();
                            if (C0059ce.m206c().f231a != null && C0059ce.m206c().f231a.q == ((dN[82] ^ hW) ^ hW)) {
                                aG.a(C0059ce.m206c().f231a.bu + (C0059ce.m206c().f231a.bH == ((dN[3] ^ hW) ^ hW) ? (dN[10] ^ hW) ^ hW : (dN[83] ^ hW) ^ hW), C0059ce.m206c().f231a.bD + ((dN[10] ^ hW) ^ hW), (dN[3] ^ hW) ^ hW, -1L, -1L, C0059ce.m206c(), (dN[84] ^ hW) ^ hW);
                            }
                        }
                        if (C0059ce.m206c().aN < j) {
                            C0075cu.a(new StringBuffer().append(Y.b("E")).append(j - C0059ce.m206c().aN).append(Y.b("H")).append(aM.dJ).toString(), C0059ce.m206c().gV, (C0059ce.m206c().gq - C0059ce.m206c().eL) - ((dN[28] ^ hW) ^ hW), (dN[2] ^ hW) ^ hW, (dN[1] ^ hW) ^ hW, (dN[41] ^ hW) ^ hW);
                        }
                        C0007ag.k(new StringBuffer().append(Y.b("\u000b\u0000\u001c\u0015H-\"RH")).append(C0059ce.m206c().aN).toString());
                        C0075cu.m227a().bf = C0059ce.m206c().aN;
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 6:
                        long j2 = C0059ce.m206c().aF;
                        C0059ce.m206c().aF = cNVar.b().readLong();
                        if (C0059ce.m206c().aF > j2) {
                            C0075cu.a(new StringBuffer().append(Y.b("C")).append(C0059ce.m206c().aF - j2).append(Y.b("H")).append(aM.aP).toString(), C0059ce.m206c().gV, (C0059ce.m206c().gq - C0059ce.m206c().eL) - ((dN[85] ^ hW) ^ hW), (dN[2] ^ hW) ^ hW, (dN[14] ^ hW) ^ hW, (dN[10] ^ hW) ^ hW);
                            aY.a();
                            if (C0059ce.m206c().f231a != null && C0059ce.m206c().f231a.q == ((dN[86] ^ hW) ^ hW)) {
                                aG.a(C0059ce.m206c().f231a.bu + (C0059ce.m206c().f231a.bH == ((dN[3] ^ hW) ^ hW) ? (dN[10] ^ hW) ^ hW : (dN[83] ^ hW) ^ hW), C0059ce.m206c().f231a.bD + ((dN[10] ^ hW) ^ hW), (dN[3] ^ hW) ^ hW, -1L, -1L, C0059ce.m206c(), (dN[84] ^ hW) ^ hW);
                            }
                        }
                        if (C0059ce.m206c().aF < j2) {
                            C0075cu.a(new StringBuffer().append(Y.b("E")).append(j2 - C0059ce.m206c().aF).append(Y.b("H")).append(aM.aP).toString(), C0059ce.m206c().gV, (C0059ce.m206c().gq - C0059ce.m206c().eL) - ((dN[85] ^ hW) ^ hW), (dN[2] ^ hW) ^ hW, (dN[14] ^ hW) ^ hW, (dN[10] ^ hW) ^ hW);
                        }
                        C0075cu.m227a().bs = C0059ce.m206c().aF;
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 7:
                        C0059ce c0059ceA = C0075cu.a(cNVar.b().readInt());
                        if (c0059ceA == null) {
                            if (cNVar != null) {
                                cNVar.ib();
                                return;
                            }
                            return;
                        }
                        c0059ceA.cC = cNVar.b().readInt();
                        if (c0059ceA.cC == ((dN[14] ^ hW) ^ hW)) {
                            c0059ceA.cw = (dN[3] ^ hW) ^ hW;
                        }
                        a(c0059ceA, cNVar);
                        try {
                            c0059ceA.y = cNVar.b().readShort();
                            c0059ceA.u = cNVar.b().readByte();
                            c0059ceA.w = cNVar.b().readShort();
                            C0069co.d(c0059ceA);
                            break;
                        } catch (Exception e4) {
                        }
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 8:
                        C0059ce c0059ceA2 = C0075cu.a(cNVar.b().readInt());
                        if (c0059ceA2 == null) {
                            if (cNVar != null) {
                                cNVar.ib();
                                return;
                            }
                            return;
                        } else {
                            c0059ceA2.cn = cNVar.b().readByte();
                            if (cNVar != null) {
                                cNVar.ib();
                                return;
                            }
                            return;
                        }
                    case 9:
                        C0059ce c0059ceA3 = C0075cu.a(cNVar.b().readInt());
                        if (c0059ceA3 == null) {
                            if (cNVar != null) {
                                cNVar.ib();
                                return;
                            }
                            return;
                        } else {
                            c0059ceA3.aN = cNVar.b().readLong();
                            c0059ceA3.ar = cNVar.b().readLong();
                            if (cNVar != null) {
                                cNVar.ib();
                                return;
                            }
                            return;
                        }
                    case 10:
                        C0059ce c0059ceA4 = C0075cu.a(cNVar.b().readInt());
                        if (c0059ceA4 == null) {
                            if (cNVar != null) {
                                cNVar.ib();
                                return;
                            }
                            return;
                        }
                        c0059ceA4.aN = cNVar.b().readLong();
                        c0059ceA4.ar = cNVar.b().readLong();
                        c0059ceA4.dz = cNVar.b().readShort();
                        c0059ceA4.dx = cNVar.b().readShort();
                        c0059ceA4.cp = cNVar.b().readShort();
                        if (c0059ceA4.cp == ((dN[1] ^ hW) ^ hW)) {
                            c0059ceA4.gC();
                        }
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 11:
                        C0059ce c0059ceA5 = C0075cu.a(cNVar.b().readInt());
                        if (c0059ceA5 == null) {
                            if (cNVar != null) {
                                cNVar.ib();
                                return;
                            }
                            return;
                        }
                        c0059ceA5.aN = cNVar.b().readLong();
                        c0059ceA5.ar = cNVar.b().readLong();
                        c0059ceA5.dz = cNVar.b().readShort();
                        c0059ceA5.dx = cNVar.b().readShort();
                        c0059ceA5.cg = cNVar.b().readShort();
                        if (c0059ceA5.cg == ((dN[1] ^ hW) ^ hW)) {
                            c0059ceA5.gI();
                        }
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 12:
                        C0059ce c0059ceA6 = C0075cu.a(cNVar.b().readInt());
                        if (c0059ceA6 == null) {
                            if (cNVar != null) {
                                cNVar.ib();
                                return;
                            }
                            return;
                        }
                        c0059ceA6.aN = cNVar.b().readLong();
                        c0059ceA6.ar = cNVar.b().readLong();
                        c0059ceA6.dz = cNVar.b().readShort();
                        c0059ceA6.dx = cNVar.b().readShort();
                        c0059ceA6.cv = cNVar.b().readShort();
                        if (c0059ceA6.cv == ((dN[1] ^ hW) ^ hW)) {
                            c0059ceA6.gx();
                        }
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 13:
                        int i12 = cNVar.b().readInt();
                        C0059ce c0059ceM206c = i12 == C0059ce.m206c().hf ? C0059ce.m206c() : C0075cu.a(i12);
                        if (c0059ceM206c == null) {
                            if (cNVar != null) {
                                cNVar.ib();
                                return;
                            }
                            return;
                        }
                        c0059ceM206c.aN = cNVar.b().readLong();
                        c0059ceM206c.ar = cNVar.b().readLong();
                        c0059ceM206c.dz = cNVar.b().readShort();
                        c0059ceM206c.dx = cNVar.b().readShort();
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 14:
                        C0059ce c0059ceA7 = C0075cu.a(cNVar.b().readInt());
                        if (c0059ceA7 == null) {
                            if (cNVar != null) {
                                cNVar.ib();
                                return;
                            }
                            return;
                        }
                        c0059ceA7.aN = cNVar.b().readLong();
                        byte b6 = cNVar.b().readByte();
                        if (b6 == ((dN[3] ^ hW) ^ hW)) {
                            C0011ak.a((dN[87] ^ hW) ^ hW, c0059ceA7, (dN[15] ^ hW) ^ hW);
                            C0011ak.a((dN[88] ^ hW) ^ hW, c0059ceA7, (dN[8] ^ hW) ^ hW);
                        }
                        if (b6 == ((dN[0] ^ hW) ^ hW)) {
                            c0059ceA7.gO();
                        }
                        try {
                            c0059ceA7.ar = cNVar.b().readLong();
                            break;
                        } catch (Exception e5) {
                        }
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 15:
                        C0059ce c0059ceA8 = C0075cu.a(cNVar.b().readInt());
                        if (c0059ceA8 == null) {
                            if (cNVar != null) {
                                cNVar.ib();
                                return;
                            }
                            return;
                        }
                        c0059ceA8.aN = cNVar.b().readLong();
                        c0059ceA8.ar = cNVar.b().readLong();
                        c0059ceA8.gV = cNVar.b().readShort();
                        c0059ceA8.gq = cNVar.b().readShort();
                        c0059ceA8.hw = (dN[3] ^ hW) ^ hW;
                        c0059ceA8.dD = (dN[2] ^ hW) ^ hW;
                        C0011ak.a((dN[89] ^ hW) ^ hW, c0059ceA8, (dN[0] ^ hW) ^ hW);
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 19:
                        C0059ce.m206c().gB();
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 23:
                        short s5 = cNVar.b().readShort();
                        C0016ap c0016apA = bT.a(s5);
                        c(c0016apA);
                        if (s5 != 0 && s5 != ((dN[81] ^ hW) ^ hW) && s5 != ((dN[90] ^ hW) ^ hW)) {
                            C0075cu.b.e(new StringBuffer().append(aM.eH).append(Y.b("H")).append(c0016apA.a.b).toString(), (dN[2] ^ hW) ^ hW);
                        }
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 35:
                        int i13 = cNVar.b().readInt();
                        C0007ag.k(new StringBuffer().append(Y.b("+<*GUE")).append(i13).toString());
                        if (C0023aw.f175h == ((dN[65] ^ hW) ^ hW)) {
                            C0075cu.m227a().hs();
                        }
                        if (i13 == C0059ce.m206c().hf) {
                            C0059ce.m206c().al = cNVar.b().readByte();
                            if (C0075cu.m227a().I() && C0059ce.m206c().al != 0) {
                                C0075cu.m227a().hs();
                            }
                            C0007ag.k(new StringBuffer().append(Y.b("\u001c\f\u001e\u0002H\u0015\u0019RH")).append((int) C0059ce.m206c().al).toString());
                            C0059ce.m206c().c = null;
                            C0075cu.m227a();
                            if (!C0075cu.a(C0059ce.m206c().f242e)) {
                                C0059ce.m206c().f242e = null;
                            }
                            C0059ce.m206c().f294a = null;
                        } else {
                            C0059ce c0059ceA9 = C0075cu.a(i13);
                            if (c0059ceA9 != null) {
                                C0007ag.k(new StringBuffer().append(Y.b("\u001c\f\u001e\u0002H\u0015\u0019RH")).append((int) c0059ceA9.al).toString());
                                c0059ceA9.al = cNVar.b().readByte();
                                if (c0059ceA9.m205D()) {
                                    C0059ce.m206c().f254m = c0059ceA9;
                                }
                            }
                        }
                        for (int i14 = (dN[2] ^ hW) ^ hW; i14 < C0075cu.Z.size(); i14++) {
                            C0059ce c0059ceA10 = C0075cu.a(i14);
                            if (c0059ceA10 != null && c0059ceA10.al != 0 && c0059ceA10.al == C0059ce.m206c().al) {
                                if (!C0059ce.m206c().f242e.dW) {
                                    C0059ce.m206c().f242e = null;
                                }
                                C0059ce.m206c().c = null;
                                C0059ce.m206c().f294a = null;
                                C0007ag.k(Y.b("\u001d\u0005\n\u0006\u001c\u0000R\u001b\u0011\u0005\u000bG\u0018\u000eOO"));
                                if (cNVar != null) {
                                    cNVar.ib();
                                    return;
                                }
                                return;
                            }
                        }
                        C0007ag.k(Y.b("\u001d\u0005\n\u0006\u001c\u0000R\u001b\u0011\u0005\u000bG\u0018\u000eOO"));
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 61:
                        String utf = cNVar.b().readUTF();
                        byte[] bArr = new byte[cNVar.b().readInt()];
                        cNVar.b().read(bArr);
                        if (bArr.length == 0) {
                            bArr = null;
                        }
                        if (utf.equals(Y.b("#&\u0005\u000e\u0004\t"))) {
                            C0075cu.m227a().d(bArr);
                            if (cNVar != null) {
                                cNVar.ib();
                                return;
                            }
                            return;
                        }
                        if (utf.equals(Y.b("'&\u0005\u000e\u0004\t"))) {
                            C0075cu.m227a().e(bArr);
                        } else if (utf.equals(Y.b("+&\u0005\u000e\u0004\t"))) {
                            C0075cu.m227a().f(bArr);
                            if (cNVar != null) {
                                cNVar.ib();
                                return;
                            }
                            return;
                        }
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 62:
                        C0007ag.k(Y.b("%0N28!3;-U=,!)>"));
                        m(cNVar);
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                    case 63:
                        byte b7 = cNVar.b().readByte();
                        if (b7 > 0) {
                            C0073cs.f345a.q.removeAllElements();
                            cB.Z();
                            cT cTVar = C0073cs.f345a.f121m;
                            for (int i15 = (dN[2] ^ hW) ^ hW; i15 < b7; i15++) {
                                String utf2 = cNVar.b().readUTF();
                                String utf3 = cNVar.b().readUTF();
                                short s6 = cNVar.b().readShort();
                                C0073cs.f345a.q.addElement(String.valueOf((int) s6));
                                C0059ce.m206c().f254m.dX = s6;
                                C0063ci c0063ci = new C0063ci(utf2, (dN[91] ^ hW) ^ hW, C0059ce.m206c().f254m);
                                c0063ci.M = utf3;
                                cTVar.addElement(c0063ci);
                            }
                            cB.bZ();
                            C0073cs.f345a.cu();
                        }
                        if (cNVar != null) {
                            cNVar.ib();
                            return;
                        }
                        return;
                }
            } catch (Exception e6) {
                e6.printStackTrace();
                if (cNVar != null) {
                    cNVar.ib();
                }
            }
        } catch (Throwable th2) {
            if (cNVar != null) {
                cNVar.ib();
            }
            throw th2;
        }
    }

    public static void c(C0016ap c0016ap) {
        if (C0059ce.m206c().f258d == null || c0016ap.a.equals(C0059ce.m206c().f258d.a)) {
            C0059ce.m206c().f258d = c0016ap;
        }
        C0059ce.m206c().N.addElement(c0016ap);
        if (c0016ap.a.em == ((dN[3] ^ hW) ^ hW) || c0016ap.a.em == ((dN[8] ^ hW) ^ hW) || c0016ap.a.em == ((dN[0] ^ hW) ^ hW) || c0016ap.a.em == ((dN[13] ^ hW) ^ hW)) {
            if (c0016ap.a.bB == 0 || (c0016ap.a.bB > 0 && c0016ap.eg > 0)) {
                if (c0016ap.a.S == C0059ce.m206c().f314cr) {
                    C0014an.a().C(C0059ce.m206c().f314cr);
                }
                C0059ce.m206c().O.addElement(c0016ap);
            }
        }
    }

    public void k(cN cNVar) {
        try {
            byte b = cNVar.b().readByte();
            if (b == 0) {
                try {
                    byte b2 = cNVar.b().readByte();
                    if (b2 == 0) {
                        byte b3 = (byte) cNVar.b().readShort();
                        String utf = cNVar.b().readUTF();
                        String utf2 = cNVar.b().readUTF();
                        int i = cNVar.b().readInt();
                        short s = cNVar.b().readShort();
                        byte b4 = cNVar.b().readByte();
                        C0032be c0032be = new C0032be(b, b3, utf, utf2, i, s);
                        C0075cu.f368a = c0032be;
                        c0032be.di = b4;
                        C0075cu.f368a.d(b, (dN[2] ^ hW) ^ hW, (dN[2] ^ hW) ^ hW);
                        return;
                    }
                    if (b2 == ((dN[3] ^ hW) ^ hW)) {
                        byte b5 = (byte) cNVar.b().readInt();
                        int i2 = cNVar.b().readInt();
                        if (C0075cu.f368a != null) {
                            C0032be c0032be2 = C0075cu.f368a;
                            c0032be2.bC = b;
                            c0032be2.bB = b5;
                            c0032be2.bF = i2;
                        }
                    } else {
                        if (b2 == ((dN[0] ^ hW) ^ hW)) {
                            byte b6 = cNVar.b().readByte();
                            int i3 = (dN[2] ^ hW) ^ hW;
                            if (b6 == ((dN[3] ^ hW) ^ hW)) {
                                i3 = (dN[3] ^ hW) ^ hW;
                            } else if (b6 == ((dN[0] ^ hW) ^ hW)) {
                                i3 = (dN[0] ^ hW) ^ hW;
                            }
                            C0075cu.f368a = null;
                            C0075cu.a(i3, (dN[1] ^ hW) ^ hW, (dN[2] ^ hW) ^ hW, C0073cs.df, C0073cs.dA, (dN[2] ^ hW) ^ hW, (dN[2] ^ hW) ^ hW, ((dN[1] ^ hW) ^ hW) == true ? (short) 1 : (short) 0, (C0004ad[]) null);
                            return;
                        }
                        if (b2 == ((dN[15] ^ hW) ^ hW)) {
                            byte b7 = (byte) cNVar.b().readShort();
                            if (C0075cu.f368a != null) {
                                C0032be c0032be3 = C0075cu.f368a;
                                c0032be3.bC = b;
                                c0032be3.f = b7;
                                c0032be3.ai = C0073cs.ab;
                            }
                        } else if (b2 == ((dN[8] ^ hW) ^ hW)) {
                            byte b8 = cNVar.b().readByte();
                            byte b9 = cNVar.b().readByte();
                            if (C0075cu.f368a != null) {
                                C0075cu.f368a.d(b, b8, b9);
                            }
                        }
                    }
                } catch (Exception e) {
                }
            }
        } catch (Exception e2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void l(cN cNVar) throws IOException {
        int i = cNVar.b().readByte();
        C0061cg.a = new aS[i];
        C0007ag.k(new StringBuffer().append(Y.b("39+)5E\u0001\u0003H\u001b\t\u0012\u0007\fR\f\u0000\u001a\u0007G")).append(i).toString());
        for (int i2 = (dN[2] ^ hW) ^ hW; i2 < i; i2++) {
            C0061cg.a[i2] = new aS(cNVar.b().readInt(), cNVar.b().readUTF(), cNVar.b().readShort(), cNVar.b().readShort(), cNVar.b().readShort(), cNVar.b().readLong());
        }
        ((C0061cg) null).cv();
        ((C0061cg) null).l((byte) i);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m213a(DataInputStream dataInputStream) {
        System.out.println(new StringBuffer().append(Y.b("VKP\u0004\u001a\u0000\u0013\u001b\r8\u000f\u0017RE")).append(dataInputStream.available()).toString());
        C0075cu.aA = dataInputStream.readByte();
        C0023aw.h = new String[dataInputStream.readShort()];
        for (int i = (dN[2] ^ hW) ^ hW; i < C0023aw.h.length; i++) {
            C0023aw.h[i] = dataInputStream.readUTF();
        }
        cW.a = new Z[dataInputStream.readByte()];
        int i2 = (dN[2] ^ hW) ^ hW;
        while (true) {
            int i3 = i2;
            if (i3 >= cW.a.length) {
                break;
            }
            cW.a[i3] = new Z();
            cW.a[i3].bC = i3;
            cW.a[i3].f39a = dataInputStream.readUTF();
            cW.a[i3].bB = dataInputStream.readShort();
            cW.a[i3].bF = dataInputStream.readShort();
            cW.a[i3].bD = dataInputStream.readShort();
            cW.a[i3].a = new String[dataInputStream.readByte()][];
            for (int i4 = (dN[2] ^ hW) ^ hW; i4 < cW.a[i3].a.length; i4++) {
                cW.a[i3].a[i4] = new String[dataInputStream.readByte()];
                for (int i5 = (dN[2] ^ hW) ^ hW; i5 < cW.a[i3].a[i4].length; i5++) {
                    cW.a[i3].a[i4][i5] = dataInputStream.readUTF();
                }
            }
            i2 = (byte) (i3 + ((dN[3] ^ hW) ^ hW));
        }
        cO.a = new cQ[dataInputStream.readShort()];
        for (int i6 = (dN[2] ^ hW) ^ hW; i6 < cO.a.length; i6++) {
            cO.a[i6] = new cQ();
            cO.a[i6].ag = dataInputStream.readByte();
            cO.a[i6].S = dataInputStream.readUTF();
            cO.a[i6].Z = dataInputStream.readLong();
            cO.a[i6].L = dataInputStream.readByte();
            cO.a[i6].M = dataInputStream.readByte();
            cO.a[i6].ae = dataInputStream.readByte();
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: MOVE (r1 I:??) = (r3 I:??), block:B:1619:0x725e */
    /* JADX WARN: Not initialized variable reg: 5, insn: MOVE (r1 I:??) = (r5 I:??), block:B:1594:0x70cc */
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v2474 ??, still in use, count: 1, list:
          (r1v2474 ?? I:nro.cT) from 0x3472: IPUT (r1v2474 ?? I:nro.cT), (r0v2516 ?? I:nro.ab) A[Catch: Exception -> 0x91d7, all -> 0x9206] nro.ab.i nro.cT
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    @Override // nro.InterfaceC0079cy
    public final void b(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v2474 ??, still in use, count: 1, list:
          (r1v2474 ?? I:nro.cT) from 0x3472: IPUT (r1v2474 ?? I:nro.cT), (r0v2516 ?? I:nro.ab) A[Catch: Exception -> 0x91d7, all -> 0x9206] nro.ab.i nro.cT
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r23v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static void m(cN cNVar) {
        try {
            short s = cNVar.b().readShort();
            int i = (dN[1] ^ hW) ^ hW;
            try {
                i = cNVar.b().readByte();
            } catch (Exception e) {
            }
            if (i == 0) {
                short s2 = cNVar.b().readShort();
                for (int i2 = (dN[2] ^ hW) ^ hW; i2 < C0059ce.m206c().N.size(); i2++) {
                    C0016ap c0016ap = (C0016ap) C0059ce.m206c().N.elementAt(i2);
                    if (c0016ap.h == s) {
                        c0016ap.f = s2;
                        return;
                    }
                }
                return;
            }
            if (i == ((dN[3] ^ hW) ^ hW)) {
                byte b = cNVar.b().readByte();
                for (int i3 = (dN[2] ^ hW) ^ hW; i3 < C0059ce.m206c().N.size(); i3++) {
                    C0016ap c0016ap2 = (C0016ap) C0059ce.m206c().N.elementAt(i3);
                    if (c0016ap2.h == s) {
                        for (int i4 = (dN[2] ^ hW) ^ hW; i4 < ((dN[28] ^ hW) ^ hW); i4++) {
                            C0080cz.a(new StringBuffer().append(Y.b(";\u001e\u0007\u000b\u0004\u0016-")).append((int) c0016ap2.a.S).append(Y.b("7")).append((int) b).append(Y.b("7")).append(i4).toString(), C0080cz.b);
                        }
                        return;
                    }
                }
                return;
            }
            if (i == ((dN[1] ^ hW) ^ hW)) {
                C0016ap c0016apA = bT.a(s);
                for (int i5 = (dN[2] ^ hW) ^ hW; i5 < C0059ce.m206c().N.size(); i5++) {
                    if (((C0016ap) C0059ce.m206c().N.elementAt(i5)).a.S == c0016apA.a.S) {
                        C0059ce.m206c().N.setElementAt(c0016apA, i5);
                        break;
                    }
                }
                for (int i6 = (dN[2] ^ hW) ^ hW; i6 < C0059ce.m206c().O.size(); i6++) {
                    if (((C0016ap) C0059ce.m206c().O.elementAt(i6)).a.S == c0016apA.a.S) {
                        C0059ce.m206c().O.setElementAt(c0016apA, i6);
                        break;
                    }
                }
                for (int i7 = (dN[2] ^ hW) ^ hW; i7 < C0075cu.c.length; i7++) {
                    if (C0075cu.c[i7] != null && C0075cu.c[i7].a.S == c0016apA.a.S) {
                        C0075cu.c[i7] = c0016apA;
                        break;
                    }
                }
                for (int i8 = (dN[2] ^ hW) ^ hW; i8 < C0075cu.f382d.length; i8++) {
                    if (C0075cu.f382d[i8] != null && C0075cu.f382d[i8].a.S == c0016apA.a.S) {
                        C0075cu.f382d[i8] = c0016apA;
                        break;
                    }
                }
                if (C0059ce.m206c().f258d.a.S == c0016apA.a.S) {
                    C0059ce.m206c().f258d = c0016apA;
                }
                C0075cu.b.e(new StringBuffer().append(aM.br).append(c0016apA.a.b).append(aM.aO).append(c0016apA.eg).toString(), (dN[2] ^ hW) ^ hW);
            }
        } catch (Exception e2) {
        }
    }

    public static void b(DataInputStream dataInputStream) throws IOException {
        C0075cu.aF = dataInputStream.readByte();
        C0075cu.m227a().f405a = new bK[dataInputStream.readByte()];
        for (int i = (dN[2] ^ hW) ^ hW; i < C0075cu.m227a().f405a.length; i++) {
            C0075cu.m227a().f405a[i] = new bK();
            C0075cu.m227a();
            C0075cu.m227a();
            dataInputStream.readUTF();
        }
        C0075cu.f374a = new cU[dataInputStream.readByte()];
        for (int i2 = (dN[2] ^ hW) ^ hW; i2 < C0075cu.f374a.length; i2++) {
            C0075cu.f374a[i2] = new cU();
            C0075cu.f374a[i2].bC = i2;
            dataInputStream.readUTF();
            C0075cu.f374a[i2].a = new C0019as[dataInputStream.readByte()];
            for (int i3 = (dN[2] ^ hW) ^ hW; i3 < C0075cu.f374a[i2].a.length; i3++) {
                C0075cu.f374a[i2].a[i3] = new C0019as();
                C0075cu.f374a[i2].a[i3].S = dataInputStream.readByte();
                C0075cu.f374a[i2].a[i3].b = dataInputStream.readUTF();
                C0075cu.f374a[i2].a[i3].bB = dataInputStream.readByte();
                C0075cu.f374a[i2].a[i3].ek = dataInputStream.readByte();
                C0075cu.f374a[i2].a[i3].em = dataInputStream.readByte();
                C0075cu.f374a[i2].a[i3].cu = dataInputStream.readShort();
                C0075cu.f374a[i2].a[i3].ag = dataInputStream.readUTF();
                int i4 = (dN[65] ^ hW) ^ hW;
                if (C0073cs.cl == ((dN[66] ^ hW) ^ hW) || C0073cs.dj <= ((dN[67] ^ hW) ^ hW)) {
                    i4 = (dN[24] ^ hW) ^ hW;
                }
                C0075cu.f374a[i2].a[i3].r = C0026az.J.a(dataInputStream.readUTF(), i4);
                C0075cu.f374a[i2].a[i3].a = new C0016ap[dataInputStream.readByte()];
                for (int i5 = (dN[2] ^ hW) ^ hW; i5 < C0075cu.f374a[i2].a[i3].a.length; i5++) {
                    C0075cu.f374a[i2].a[i3].a[i5] = new C0016ap();
                    C0075cu.f374a[i2].a[i3].a[i5].h = dataInputStream.readShort();
                    C0075cu.f374a[i2].a[i3].a[i5].a = C0075cu.f374a[i2].a[i3];
                    C0075cu.f374a[i2].a[i3].a[i5].eg = dataInputStream.readByte();
                    C0075cu.f374a[i2].a[i3].a[i5].Z = dataInputStream.readLong();
                    C0075cu.f374a[i2].a[i3].a[i5].ee = dataInputStream.readShort();
                    C0075cu.f374a[i2].a[i3].a[i5].eh = dataInputStream.readInt();
                    C0075cu.f374a[i2].a[i3].a[i5].di = dataInputStream.readShort();
                    C0075cu.f374a[i2].a[i3].a[i5].cJ = dataInputStream.readShort();
                    dataInputStream.readByte();
                    C0075cu.f374a[i2].a[i3].a[i5].g = dataInputStream.readShort();
                    dataInputStream.readShort();
                    C0075cu.f374a[i2].a[i3].a[i5].ac = dataInputStream.readUTF();
                    bT.c(C0075cu.f374a[i2].a[i3].a[i5]);
                }
            }
        }
    }

    public static C0064cj a() {
        if (f327a == null) {
            f327a = new C0064cj();
        }
        return f327a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    static {
        gY();
        aJ = dN[2];
        bk = dN[2];
        d = new cS(Y.b("\u000e\u0007\u000f\n\rE\u001c\n\u001fU\f\b\u001b\u0016"));
        hW = dN[96];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n(cN cNVar) {
        try {
            byte b = cNVar.b().readByte();
            if (b == 0) {
                C0059ce.m206c().w = cNVar.b().readShort();
                aY.a();
                aY.cu();
            } else if (b == ((dN[0] ^ hW) ^ hW)) {
                int i = cNVar.b().readInt();
                byte b2 = cNVar.b().readByte();
                byte b3 = (byte) cNVar.b().readShort();
                String string = new StringBuffer().append((int) b3).append(Y.b("D")).append((int) b2).toString();
                C0080cz.a(new StringBuffer().append(Y.b("\n\u0014\u0000\t\r\u0017-")).append((int) b3).toString(), C0080cz.b);
                C0073cs.f358e.put(String.valueOf(i), string);
            } else if (b == ((dN[13] ^ hW) ^ hW)) {
                short s = cNVar.b().readShort();
                C0020at.l(s);
                C0056cb.i = s;
            } else if (b == ((dN[8] ^ hW) ^ hW)) {
                C0073cs.f.addElement(cNVar.b().readUTF());
            } else if (b != ((dN[15] ^ hW) ^ hW)) {
                a(b, cNVar);
            } else {
                String strB = Y.b("b\t-\u000f\u0001\u0000\u001c;\u001a\u0000\u0001\t\u000f\u0019>\u0000\u000fON");
                byte b4 = cNVar.b().readByte();
                if (b4 == 0) {
                    C0075cu.fn = cNVar.b().readUTF();
                    byte b5 = cNVar.b().readByte();
                    C0075cu.gJ = b5;
                    C0075cu.cT = b5;
                    C0075cu.cD = b5 << ((dN[3] ^ hW) ^ hW);
                    C0075cu.aK = (dN[2] ^ hW) ^ hW;
                    strB = new StringBuffer().append(strB).append(Y.b("a\u0006\u001b\u0005HEROX\tNG\u0006&&0\u001c\u0010\u000f\nUE")).append(C0075cu.fn).append(Y.b("\u0014\u001b-371\u0017\u000e\u00054NZ")).append(C0075cu.cT).append(Y.b("HU\u0007\u00148\u0004\u001b\u0001\u001c*-3U\u0003\u0013\u0003\u001b\u0010Nm")).toString();
                } else if (b4 == ((dN[3] ^ hW) ^ hW)) {
                    byte b6 = (byte) cNVar.b().readInt();
                    byte b7 = cNVar.b().readByte();
                    C0075cu.f377aD = b7;
                    C0075cu.bj = ((long) (b6 * ((dN[31] ^ hW) ^ hW))) + bQ.a();
                    C0075cu.aK = (dN[3] ^ hW) ^ hW;
                    strB = new StringBuffer().append(strB).append(Y.b("a\u0006\u001b\u0005HEROYU\b\u000b\u0007\n\u0000RH")).append((int) b7).append(Y.b("\u0014\u0001\u0007\n\r'\u0013\u0003\u0004\u0001\u000bZH")).append((int) b6).append(Y.b("\u0001\u0006>\u0006\u0001\u000b\u00060+!S\u0013\u001a\u0010\u0017Ob")).toString();
                } else if (b4 == ((dN[0] ^ hW) ^ hW)) {
                    C0075cu.cT = cNVar.b().readByte();
                    C0075cu.gJ = cNVar.b().readByte();
                    C0075cu.f389af.removeAllElements();
                    byte b8 = cNVar.b().readByte();
                    for (int i2 = (dN[2] ^ hW) ^ hW; i2 < b8; i2++) {
                        C0075cu.f389af.addElement(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("").append((int) cNVar.b().readByte()).append(Y.b("\u0014")).toString()).append(cNVar.b().readUTF()).append(Y.b("\u0014")).toString()).append((int) cNVar.b().readShort()).append(Y.b("\u0014")).toString()).append(cNVar.b().readInt()).toString());
                    }
                    strB = new StringBuffer().append(strB).append(Y.b("a\u0006\u001b\u0005HER]\u0014UN&UE")).append(C0075cu.cT).append(Y.b("\u00147NZ")).append(C0075cu.gJ).append(Y.b("HU\u0007\u00148\u0004\u001b\u0001\u001c*-3U\u0011\u0000\u001a\rUd")).toString();
                } else if (b4 == ((dN[13] ^ hW) ^ hW)) {
                    C0014an c0014anA = C0014an.a();
                    cN cNVar2 = null;
                    try {
                        try {
                            cN cNVar3 = new cN(((dN[54] ^ hW) ^ hW) == true ? (byte) 1 : (byte) 0);
                            cNVar2 = cNVar3;
                            cNVar3.m173b().writeByte(b);
                            cNVar2.m173b().writeByte(b4);
                            C0007ag.j(new StringBuffer().append(Y.b("HHSZUXLO;0 #H*\";!: 8 $&O")).append((int) b).append(Y.b("7")).append((int) b4).toString());
                            c0014anA.f161a.b(cNVar2);
                            cNVar2.ib();
                        } catch (Exception e) {
                            cNVar2.ib();
                        }
                        C0075cu.f377aD = ((dN[2] ^ hW) ^ hW) == true ? (byte) 1 : (byte) 0;
                        C0075cu.bj = 0L;
                        C0075cu.aK = (dN[2] ^ hW) ^ hW;
                        strB = new StringBuffer().append(strB).append(Y.b("a\u0006\u001b\u0005HERO[\tNG\u0001\u0016\"\u000e\u0001\u001b\u001a8+1O\t\t\u0019\u001d\u0002Ho")).toString();
                    } catch (Throwable th) {
                        cNVar2.ib();
                        throw th;
                    }
                } else if (b4 == ((dN[8] ^ hW) ^ hW)) {
                    C0075cu.jn = cNVar.b().readByte();
                    C0075cu.cm = cNVar.b().readByte();
                }
                C0007ag.j(new StringBuffer().append(strB).append(Y.b("-;*G$*5O+!@")).toString());
            }
        } catch (Exception e2) {
        }
    }
}
