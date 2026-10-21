package nro;

import java.io.IOException;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aH.class */
public class aH {
    public int[] bJ;
    public int dm;
    public int bF;
    public boolean bd;
    public int bB;
    public int bH;
    private static int[] bK;
    public int bD;
    public int cu;
    public float a;
    public int[] bL;
    public long aj;
    public int di;
    public long ae;
    public int bu;
    public int cJ;
    public static final int eF;
    public int bC;

    /* JADX WARN: Multi-variable type inference failed */
    public aH(int i, int i2, int i3, int i4, int i5) {
        this.bu = (bK[0] ^ eF) ^ eF;
        this.dm = (bK[1] ^ eF) ^ eF;
        this.ae = 0L;
        this.aj = 150L;
        this.bd = (bK[2] ^ eF) ^ eF;
        this.bJ = new int[(bK[3] ^ eF) ^ eF];
        this.bL = new int[(bK[3] ^ eF) ^ eF];
        this.di = i2;
        this.bF = i;
        this.a = 1.0f;
        this.bB = i3;
        this.cJ = i4;
        this.bC = C0073cs.cl;
        this.bH = C0073cs.dj;
        this.ae = System.currentTimeMillis();
        for (int i6 = (bK[0] ^ eF) ^ eF; i6 < ((bK[3] ^ eF) ^ eF); i6++) {
            this.bJ[i6] = i;
            this.bL[i6] = i2;
        }
        this.dm = i5;
    }

    public static void a(cN cNVar) {
        try {
            byte b = cNVar.b().readByte();
            if (b == 0) {
                int i = cNVar.b().readByte();
                short[] sArr = new short[i];
                for (int i2 = (bK[0] ^ eF) ^ eF; i2 < i; i2 = (byte) (i2 + ((bK[2] ^ eF) ^ eF))) {
                    sArr[i2] = cNVar.b().readShort();
                }
                C0065ck.m215a().a(sArr, cNVar.b().readByte(), cNVar.b().readInt(), cNVar.b().readShort());
                return;
            }
            if (b == ((bK[2] ^ eF) ^ eF)) {
                int i3 = cNVar.b().readByte();
                short[] sArr2 = new short[i3];
                for (int i4 = (bK[0] ^ eF) ^ eF; i4 < i3; i4 = (byte) (i4 + ((bK[2] ^ eF) ^ eF))) {
                    sArr2[i4] = cNVar.b().readShort();
                }
                C0065ck.m215a().a(sArr2);
            }
        } catch (IOException e) {
        }
    }

    static {
        ey();
        eF = bK[30];
    }

    public static void a(cN cNVar, int i) {
        try {
            C0034bg c0034bgA = cO.a(cNVar.b().readByte());
            if (c0034bgA == null) {
                return;
            }
            if (i == ((bK[13] ^ eF) ^ eF)) {
                c0034bgA.a(cNVar.b().readShort(), cNVar.b().readShort());
            }
            if (i >= ((bK[26] ^ eF) ^ eF) && i <= ((bK[27] ^ eF) ^ eF)) {
                int i2 = cNVar.b().readByte();
                C0059ce[] c0059ceArr = new C0059ce[i2];
                long[] jArr = new long[i2];
                for (int i3 = (bK[0] ^ eF) ^ eF; i3 < i2; i3++) {
                    int i4 = cNVar.b().readInt();
                    c0059ceArr[i3] = null;
                    if (i4 != C0059ce.m206c().hf) {
                        c0059ceArr[i3] = C0075cu.a(i4);
                    } else {
                        c0059ceArr[i3] = C0059ce.m206c();
                    }
                    jArr[i3] = cNVar.b().readLong();
                }
                c0034bgA.a(c0059ceArr, jArr, (byte) (i - ((bK[13] ^ eF) ^ eF)), cNVar.b().readByte());
            }
            if (i == ((bK[28] ^ eF) ^ eF)) {
                c0034bgA.bC = cNVar.b().readShort();
                c0034bgA.bH = cNVar.b().readShort();
                c0034bgA.fi();
            }
            if (i == ((bK[29] ^ eF) ^ eF)) {
                c0034bgA.fj();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(aA aAVar, int i, int i2, int i3) {
        aAVar.U(i3);
        aAVar.c(i, i2, (bK[2] ^ eF) ^ eF, (bK[3] ^ eF) ^ eF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: MOVE (r3 I:??) = (r4 I:??), block:B:554:0x1d7b */
    public static void b(cN cNVar) {
        try {
            switch (cNVar.L) {
                case -128:
                    try {
                        byte b = cNVar.b().readByte();
                        int i = cNVar.b().readInt();
                        C0059ce c0059ceM206c = i == C0059ce.m206c().hf ? C0059ce.m206c() : C0075cu.a(i);
                        if (b == 0) {
                            short s = cNVar.b().readShort();
                            byte b2 = cNVar.b().readByte();
                            byte b3 = cNVar.b().readByte();
                            short s2 = cNVar.b().readShort();
                            byte b4 = cNVar.b().readByte();
                            if (c0059ceM206c != null) {
                                c0059ceM206c.a(new C0069co(s, c0059ceM206c, b2, b3, s2, b4));
                            }
                            return;
                        }
                        if (b == ((bK[2] ^ eF) ^ eF)) {
                            short s3 = cNVar.b().readShort();
                            if (c0059ceM206c != null) {
                                c0059ceM206c.j((bK[0] ^ eF) ^ eF, s3);
                            }
                            return;
                        } else {
                            if (b == ((bK[3] ^ eF) ^ eF)) {
                                if (c0059ceM206c != null) {
                                    c0059ceM206c.j((bK[4] ^ eF) ^ eF, (bK[0] ^ eF) ^ eF);
                                }
                                return;
                            }
                            return;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                case -127:
                    a(cNVar);
                    return;
                case -126:
                    byte b5 = cNVar.b().readByte();
                    C0007ag.k(new StringBuffer().append(Y.b("\u001c\f\u001e\u0002H\u0014\u0007\u000e\u0011HN")).append((int) b5).toString());
                    if (b5 == ((bK[2] ^ eF) ^ eF)) {
                        cNVar.b().readByte();
                        C0075cu.m227a().d(cNVar.b().readUTF(), cNVar.b().readUTF());
                    }
                    if (b5 == 0) {
                        C0075cu.m227a().B(cNVar.b().readUTF());
                        return;
                    }
                    return;
                case -125:
                    C0060cf.a().bj = (bK[0] ^ eF) ^ eF;
                    String utf = cNVar.b().readUTF();
                    C0007ag.k(new StringBuffer().append(Y.b("\u001c\u001c\u001a\u000e\u0004\u0000OO")).append(utf).toString());
                    byte b6 = cNVar.b().readByte();
                    bN.a().b(b6, utf);
                    for (int i2 = (bK[0] ^ eF) ^ eF; i2 < b6; i2++) {
                        bN.a().f184a[i2].ag = cNVar.b().readUTF();
                        byte b7 = cNVar.b().readByte();
                        if (b7 == 0) {
                            bN.a().f184a[i2].T((bK[2] ^ eF) ^ eF);
                        }
                        if (b7 == ((bK[2] ^ eF) ^ eF)) {
                            bN.a().f184a[i2].T((bK[0] ^ eF) ^ eF);
                        }
                        if (b7 == ((bK[3] ^ eF) ^ eF)) {
                            bN.a().f184a[i2].T((bK[3] ^ eF) ^ eF);
                        }
                    }
                    return;
                case -124:
                    byte b8 = cNVar.b().readByte();
                    byte b9 = cNVar.b().readByte();
                    if (b9 == 0) {
                        if (b8 == ((bK[3] ^ eF) ^ eF)) {
                            int i3 = cNVar.b().readInt();
                            if (i3 == C0059ce.m206c().hf) {
                                C0059ce.m206c().gw();
                            } else if (C0075cu.a(i3) != null) {
                                C0075cu.a(i3).gw();
                            }
                        }
                        int unsignedByte = cNVar.b().readUnsignedByte();
                        int i4 = cNVar.b().readInt();
                        C0007ag.k(new StringBuffer().append(Y.b("\u0018\u0019\u000f\u001e\r\u0017;+UU")).append(i4).append(Y.b("H\u0006\u0005\u000e\u0004\t;+UU")).append(unsignedByte).toString());
                        if (unsignedByte == ((bK[5] ^ eF) ^ eF)) {
                            if (b8 == ((bK[2] ^ eF) ^ eF)) {
                                int i5 = cNVar.b().readInt();
                                if (i4 == C0059ce.m206c().hf) {
                                    C0059ce.m206c().hD = unsignedByte;
                                    C0075cu.a(i5).e(C0059ce.m206c());
                                } else if (C0075cu.a(i4) != null && i5 != C0059ce.m206c().hf) {
                                    C0075cu.a(i4).hD = unsignedByte;
                                    C0075cu.a(i5).e(C0075cu.a(i4));
                                } else if (C0075cu.a(i4) != null && i5 == C0059ce.m206c().hf) {
                                    C0075cu.a(i4).hD = unsignedByte;
                                    C0059ce.m206c().e(C0075cu.a(i4));
                                }
                            } else if (i4 == C0059ce.m206c().hf) {
                                C0059ce.m206c().gA();
                            } else if (C0075cu.a(i4) != null) {
                                C0075cu.a(i4).gA();
                            }
                        }
                        if (unsignedByte == ((bK[6] ^ eF) ^ eF)) {
                            if (b8 == ((bK[2] ^ eF) ^ eF)) {
                                if (i4 == C0059ce.m206c().hf) {
                                    C0059ce.m206c().aT = (bK[2] ^ eF) ^ eF;
                                } else if (C0075cu.a(i4) != null) {
                                    C0075cu.a(i4).aT = (bK[2] ^ eF) ^ eF;
                                }
                            } else if (i4 == C0059ce.m206c().hf) {
                                C0059ce.m206c().gE();
                            } else if (C0075cu.a(i4) != null) {
                                C0075cu.a(i4).gE();
                            }
                        }
                        if (unsignedByte == ((bK[7] ^ eF) ^ eF)) {
                            if (b8 == ((bK[2] ^ eF) ^ eF)) {
                                if (i4 == C0059ce.m206c().hf) {
                                    C0059ce.m206c().f281cn = (bK[2] ^ eF) ^ eF;
                                } else if (C0075cu.a(i4) != null) {
                                    C0075cu.a(i4).f281cn = (bK[2] ^ eF) ^ eF;
                                }
                            } else if (i4 == C0059ce.m206c().hf) {
                                C0059ce.m206c().gz();
                            } else if (C0075cu.a(i4) != null) {
                                C0075cu.a(i4).gz();
                            }
                        }
                        if (unsignedByte == ((bK[8] ^ eF) ^ eF)) {
                            if (b8 == ((bK[2] ^ eF) ^ eF)) {
                                if (i4 == C0059ce.m206c().hf) {
                                    C0059ce.m206c().bR = (bK[2] ^ eF) ^ eF;
                                } else if (C0075cu.a(i4) != null) {
                                    C0075cu.a(i4).bR = (bK[2] ^ eF) ^ eF;
                                }
                            } else if (i4 == C0059ce.m206c().hf) {
                                C0059ce.m206c().gv();
                            } else if (C0075cu.a(i4) != null) {
                                C0075cu.a(i4).gv();
                            }
                        }
                        if (unsignedByte == ((bK[9] ^ eF) ^ eF)) {
                            if (b8 == ((bK[2] ^ eF) ^ eF)) {
                                if (i4 == C0059ce.m206c().hf) {
                                    C0059ce.m206c().cz = (bK[2] ^ eF) ^ eF;
                                } else if (C0075cu.a(i4) != null) {
                                    C0075cu.a(i4).cz = (bK[2] ^ eF) ^ eF;
                                }
                            } else if (i4 == C0059ce.m206c().hf) {
                                C0059ce.m206c().gG();
                            } else if (C0075cu.a(i4) != null) {
                                C0075cu.a(i4).gG();
                            }
                        }
                        if (unsignedByte == ((bK[10] ^ eF) ^ eF)) {
                            if (b8 == ((bK[2] ^ eF) ^ eF)) {
                                if (i4 == C0059ce.m206c().hf) {
                                    C0059ce.m206c().cH = (bK[2] ^ eF) ^ eF;
                                }
                            } else if (i4 == C0059ce.m206c().hf) {
                                C0059ce.m206c().cH = (bK[0] ^ eF) ^ eF;
                                C0007ag.k(Y.b("\u001c\u0007\u000fG\u001e\u0000R\u0007\u001d\fN\u0004\u0000\f\u0017\u001aHG"));
                            }
                        }
                    }
                    if (b9 == ((bK[2] ^ eF) ^ eF)) {
                        int unsignedByte2 = cNVar.b().readUnsignedByte();
                        byte b10 = cNVar.b().readByte();
                        C0007ag.k(new StringBuffer().append(Y.b("\u0005\u001a\n\u0005 \n\u001e\u000b!1SG")).append((int) b10).append(Y.b("H\u0006\u0005\u000e\u0004\t;+UU")).append(unsignedByte2).append(Y.b("\r\u0013\bG!!OO")).append((int) b8).toString());
                        if (unsignedByte2 == ((bK[5] ^ eF) ^ eF)) {
                            if (b8 == ((bK[2] ^ eF) ^ eF)) {
                                int i6 = cNVar.b().readInt();
                                if (i6 == C0059ce.m206c().hf) {
                                    C0075cu.a(b10).hD = unsignedByte2;
                                    C0059ce.m206c().e(C0075cu.a(b10));
                                } else if (C0075cu.a(i6) != null) {
                                    C0075cu.a(b10).hD = unsignedByte2;
                                    C0075cu.a(i6).e(C0075cu.a(b10));
                                }
                            } else {
                                C0075cu.a(b10).cY();
                            }
                        }
                        if (unsignedByte2 == ((bK[8] ^ eF) ^ eF)) {
                            if (b8 == ((bK[2] ^ eF) ^ eF)) {
                                C0075cu.a(b10).bR = (bK[2] ^ eF) ^ eF;
                            } else {
                                C0075cu.a(b10).bY();
                            }
                        }
                        if (unsignedByte2 == ((bK[9] ^ eF) ^ eF)) {
                            if (b8 == ((bK[2] ^ eF) ^ eF)) {
                                C0075cu.a(b10).cz = (bK[2] ^ eF) ^ eF;
                                return;
                            } else {
                                C0075cu.a(b10).cg();
                                return;
                            }
                        }
                        return;
                    }
                    return;
                case -123:
                    int i7 = cNVar.b().readInt();
                    if (C0075cu.a(i7) != null) {
                        C0075cu.a(i7).hF = cNVar.b().readByte();
                        return;
                    }
                    return;
                case -122:
                    cW cWVarA = C0075cu.a(cNVar.b().readShort());
                    int i8 = cNVar.b().readByte();
                    cWVarA.fz = new int[i8];
                    for (int i9 = (bK[0] ^ eF) ^ eF; i9 < i8; i9++) {
                        cWVarA.fz[i9] = cNVar.b().readShort();
                    }
                    cWVarA.c(cNVar.b().readByte(), cNVar.b().readInt());
                    return;
                case -121:
                    C0014an.ac = bQ.a() - C0014an.aa;
                    C0014an.a().dO();
                    return;
                case -120:
                    C0014an.Z = bQ.a() - C0014an.ab;
                    C0014an.a().dE();
                    return;
                case -119:
                    C0059ce.m206c().dN = cNVar.b().readInt();
                    return;
                case -117:
                    C0075cu.m227a().gD = (bK[0] ^ eF) ^ eF;
                    C0075cu.m227a().aB = cNVar.b().readByte();
                    if (C0075cu.m227a().aB == ((bK[11] ^ eF) ^ eF)) {
                        C0075cu.m227a().aX = (bK[2] ^ eF) ^ eF;
                    }
                    if (C0075cu.m227a().aB == ((bK[12] ^ eF) ^ eF)) {
                        cW.dH = (bK[2] ^ eF) ^ eF;
                        return;
                    }
                    return;
                case -116:
                    C0075cu.bM = cNVar.b().readByte() == ((bK[2] ^ eF) ^ eF) ? (bK[2] ^ eF) ^ eF : (bK[0] ^ eF) ^ eF;
                    return;
                case -115:
                    C0059ce.m206c().a(cNVar.b().readUTF(), cNVar.b().readShort(), cNVar.b().readShort(), cNVar.b().readShort());
                    return;
                case -113:
                    byte[] bArr = new byte[(bK[13] ^ eF) ^ eF];
                    for (int i10 = (bK[0] ^ eF) ^ eF; i10 < ((bK[13] ^ eF) ^ eF); i10++) {
                        bArr[i10] = cNVar.b().readByte();
                    }
                    C0075cu.m227a().d(bArr);
                    C0075cu.m227a().e(bArr);
                    C0075cu.m227a().f(bArr);
                    return;
                case -111:
                    short s4 = cNVar.b().readShort();
                    bW.I = new cT("");
                    for (int i11 = (bK[0] ^ eF) ^ eF; i11 < s4; i11++) {
                        bW.I.addElement(new bW(cNVar.b().readUTF(), cNVar.b().readByte()));
                    }
                    bW.Z();
                    bW.cv();
                    return;
                case -110:
                    byte b11 = cNVar.b().readByte();
                    if (b11 == ((bK[2] ^ eF) ^ eF)) {
                        int i12 = cNVar.b().readInt();
                        byte[] bArrA = C0008ah.a(String.valueOf(i12));
                        if (bArrA == null) {
                            C0014an.a().a(((bK[2] ^ eF) ^ eF) == true ? (byte) 1 : (byte) 0, (bK[4] ^ eF) ^ eF, (byte[]) null);
                        } else {
                            C0014an.a().a(((bK[2] ^ eF) ^ eF) == true ? (byte) 1 : (byte) 0, i12, bArrA);
                        }
                    }
                    if (b11 == 0) {
                        int i13 = cNVar.b().readInt();
                        int i14 = cNVar.b().readShort();
                        byte[] bArr2 = new byte[i14];
                        cNVar.b().read(bArr2, (bK[0] ^ eF) ^ eF, i14);
                        C0008ah.a(String.valueOf(i13), bArr2);
                        return;
                    }
                    return;
                case -106:
                    short s5 = cNVar.b().readShort();
                    int i15 = cNVar.b().readShort();
                    if (cJ.d(s5)) {
                        cJ.b(s5).b(i15, (bK[0] ^ eF) ^ eF);
                        return;
                    } else {
                        C0059ce.f293i.addElement(new cJ(s5, i15));
                        return;
                    }
                case -105:
                    C0024ax.a().h = ((bK[0] ^ eF) ^ eF) == true ? (short) 1 : (short) 0;
                    C0024ax.a().i = cNVar.b().readShort();
                    C0024ax c0024axA = C0024ax.a();
                    C0024ax c0024axA2 = C0024ax.a();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c0024axA2.ac = jCurrentTimeMillis;
                    c0024axA.Z = jCurrentTimeMillis;
                    C0024ax.a().L = cNVar.b().readByte();
                    C0024ax.a().cv();
                    return;
                case -103:
                    byte b12 = cNVar.b().readByte();
                    C0007ag.k(new StringBuffer().append(Y.b("\u001b\u0010\u001c\u0011\r\u0017R\b\u001d\u001cN\u0011\rE\u0013\f\u001c\u001c\u0001\t.\t\u0013\bHHN")).append((int) b12).toString());
                    if (b12 == 0) {
                        C0073cs.f345a.p.removeAllElements();
                        byte b13 = cNVar.b().readByte();
                        for (int i16 = (bK[0] ^ eF) ^ eF; i16 < b13; i16++) {
                            cE cEVar = new cE();
                            short s6 = cNVar.b().readShort();
                            if (s6 != ((bK[4] ^ eF) ^ eF)) {
                                cEVar.a = C0051bx.a(s6);
                                int i17 = cNVar.b().readByte();
                                if (i17 != ((bK[4] ^ eF) ^ eF)) {
                                    cEVar.b = new cG[i17];
                                    for (int i18 = (bK[0] ^ eF) ^ eF; i18 < cEVar.b.length; i18++) {
                                        C0064cj.a();
                                        cG cGVarA = C0064cj.a(cNVar);
                                        if (cGVarA != null) {
                                            cEVar.b[i18] = cGVarA;
                                        }
                                    }
                                }
                            }
                            C0073cs.f345a.p.addElement(cEVar);
                        }
                        C0073cs.f345a.dg();
                        C0073cs.f345a.bY();
                        return;
                    }
                    if (b12 == ((bK[2] ^ eF) ^ eF)) {
                        int i19 = cNVar.b().readInt();
                        byte b14 = cNVar.b().readByte();
                        C0007ag.k(new StringBuffer().append(Y.b("EXCJEH_BEXCJEH_\u000e\u000b\u0001\u0007\b\u0006#\u001e\u000e\u000fDTGH")).append(i19).append(Y.b("HON")).append((int) b14).toString());
                        if (i19 == C0059ce.m206c().hf) {
                            C0059ce.m206c().f251at = b14;
                        } else if (C0075cu.a(i19) != null) {
                            C0075cu.a(i19).f251at = b14;
                        }
                        C0075cu.m227a();
                        C0075cu.a(i19, b14);
                        return;
                    }
                    if (b12 == ((bK[3] ^ eF) ^ eF)) {
                        byte b15 = cNVar.b().readByte();
                        short s7 = cNVar.b().readShort();
                        bL bLVar = new bL();
                        bLVar.L = b15;
                        bLVar.bH = s7;
                        C0075cu.Y.addElement(bLVar);
                        for (int i20 = (bK[0] ^ eF) ^ eF; i20 < C0075cu.Y.size(); i20++) {
                            bL bLVar2 = (bL) C0075cu.Y.elementAt(i20);
                            C0007ag.k(new StringBuffer().append(Y.b("\u0001ON")).append(i20).append(Y.b("HU\r\u0001\u0004\u0004\u0015UH")).append((int) bLVar2.L).append(Y.b("HUN.,\f\u001f\u000e\u000f\u0010(\u000b\t\u0002HO")).append(bLVar2.bH).toString());
                        }
                        for (int i21 = (bK[0] ^ eF) ^ eF; i21 < C0075cu.Z.size(); i21++) {
                            C0059ce c0059ce = (C0059ce) C0075cu.Z.elementAt(i21);
                            if (c0059ce != null && c0059ce.f251at == b15) {
                                c0059ce.ho = s7;
                            }
                        }
                        if (C0059ce.m206c().f251at == b15) {
                            C0059ce.m206c().ho = s7;
                            return;
                        }
                        return;
                    }
                    return;
                case -102:
                    byte b16 = cNVar.b().readByte();
                    if (b16 == 0 || b16 != ((bK[2] ^ eF) ^ eF)) {
                        return;
                    }
                    C0073cs.f343a.bd = (bK[0] ^ eF) ^ eF;
                    C0014an.a().a(C0008ah.d(C0008ah.S), C0008ah.d(C0008ah.R), Y.b("Z[[IX"), ((bK[0] ^ eF) ^ eF) == true ? (byte) 1 : (byte) 0);
                    return;
                case -101:
                    if (C0073cs.f343a == null) {
                        C0073cs.f343a = new cK();
                    }
                    C0073cs.f343a.bd = (bK[2] ^ eF) ^ eF;
                    C0073cs.cv();
                    String utf2 = cNVar.b().readUTF();
                    C0008ah.b(new StringBuffer().append(C0008ah.O).append(C0012al.dq).toString(), utf2);
                    C0014an.a().dF();
                    C0014an.a().a(utf2, "", Y.b("Z[[IX"), ((bK[2] ^ eF) ^ eF) == true ? (byte) 1 : (byte) 0);
                    return;
                case -100:
                    cB.bZ();
                    int i22 = (bK[0] ^ eF) ^ eF;
                    if (C0073cs.cl > ((bK[3] ^ eF) ^ eF) * C0002ab.cW) {
                        i22 = (bK[2] ^ eF) ^ eF;
                    }
                    byte b17 = cNVar.b().readByte();
                    if (b17 < 0) {
                        return;
                    }
                    C0007ag.k(new StringBuffer().append(Y.b("\u001cU'\t\f\u001d\u0017RH")).append((int) b17).toString());
                    C0073cs.f345a.aq[b17] = cNVar.b().readByte();
                    C0073cs.f345a.f118aH[b17] = cNVar.b().readByte();
                    C0007ag.k(new StringBuffer().append(Y.b("\u0005\u0014\u0016G\u0018\u0004\u0015\nUU")).append(C0073cs.f345a.aq[b17]).append(Y.b("H\u0016\u001b\u0015\u001aE\u0002\u000e\u000f\u0010SG")).append(C0073cs.f345a.f118aH[b17]).toString());
                    int unsignedByte3 = cNVar.b().readUnsignedByte();
                    C0059ce.m206c().f252a[b17] = new cE[unsignedByte3];
                    C0002ab.L = aM.ep;
                    for (int i23 = (bK[0] ^ eF) ^ eF; i23 < unsignedByte3; i23++) {
                        short s8 = cNVar.b().readShort();
                        if (s8 != ((bK[4] ^ eF) ^ eF)) {
                            C0059ce.m206c().f252a[b17][i23] = new cE();
                            C0059ce.m206c().f252a[b17][i23].a = C0051bx.a(s8);
                            C0059ce.m206c().f252a[b17][i23].bF = cNVar.b().readShort();
                            C0059ce.m206c().f252a[b17][i23].dq = cNVar.b().readInt();
                            C0059ce.m206c().f252a[b17][i23].dP = cNVar.b().readInt();
                            C0059ce.m206c().f252a[b17][i23].R = cNVar.b().readByte();
                            C0059ce.m206c().f252a[b17][i23].jw = cNVar.b().readInt();
                            C0059ce.m206c().f252a[b17][i23].aI = cNVar.b().readByte();
                            int i24 = cNVar.b().readByte();
                            if (i24 != ((bK[4] ^ eF) ^ eF)) {
                                C0059ce.m206c().f252a[b17][i23].b = new cG[i24];
                                for (int i25 = (bK[0] ^ eF) ^ eF; i25 < C0059ce.m206c().f252a[b17][i23].b.length; i25++) {
                                    C0064cj.a();
                                    cG cGVarA2 = C0064cj.a(cNVar);
                                    if (cGVarA2 != null) {
                                        C0059ce.m206c().f252a[b17][i23].b[i25] = cGVarA2;
                                        C0059ce.m206c().f252a[b17][i23].cl = C0073cs.f345a.b(C0059ce.m206c().f252a[b17][i23]);
                                    }
                                }
                            }
                            if (cNVar.b().readByte() == ((bK[2] ^ eF) ^ eF)) {
                                C0059ce.m206c().f252a[b17][i23].i(cNVar.b().readShort(), cNVar.b().readShort(), cNVar.b().readShort(), cNVar.b().readShort());
                            }
                            if (hero69.bD >= ((bK[14] ^ eF) ^ eF)) {
                                C0059ce.m206c().f252a[b17][i23].V = cNVar.b().readUTF();
                                C0007ag.j(new StringBuffer().append(Y.b("\u0006\u0012\u001b\b\u0001E\u0019\u0006H\u0012\u001b\u000eHE")).append(C0059ce.m206c().f252a[b17][i23].V).toString());
                            }
                        }
                    }
                    if (i22 != 0) {
                        C0073cs.b.cf();
                    }
                    C0073cs.f345a.cK();
                    C0002ab c0002ab = C0073cs.f345a;
                    C0002ab c0002ab2 = C0073cs.f345a;
                    int i26 = (bK[0] ^ eF) ^ eF;
                    c0002ab2.cu = i26;
                    c0002ab.di = i26;
                    return;
                case -89:
                    C0073cs.bb = cNVar.b().readByte() == ((bK[2] ^ eF) ^ eF) ? (bK[2] ^ eF) ^ eF : (bK[0] ^ eF) ^ eF;
                    return;
                case 31:
                    int i27 = cNVar.b().readInt();
                    if (cNVar.b().readByte() != ((bK[2] ^ eF) ^ eF)) {
                        if (i27 == C0059ce.m206c().hf) {
                            C0059ce.m206c().f231a.fz();
                            C0059ce.m206c().f231a = null;
                            return;
                        } else {
                            C0059ce c0059ceA = C0075cu.a(i27);
                            c0059ceA.f231a.fz();
                            c0059ceA.f231a = null;
                            return;
                        }
                    }
                    short s9 = cNVar.b().readShort();
                    int i28 = (bK[4] ^ eF) ^ eF;
                    int[] iArr = null;
                    int i29 = (bK[0] ^ eF) ^ eF;
                    int i30 = (bK[0] ^ eF) ^ eF;
                    try {
                        byte b18 = cNVar.b().readByte();
                        i28 = b18;
                        if (b18 > 0) {
                            int i31 = cNVar.b().readByte();
                            iArr = new int[i31];
                            for (int i32 = (bK[0] ^ eF) ^ eF; i32 < i31; i32++) {
                                iArr[i32] = cNVar.b().readByte();
                            }
                            i29 = cNVar.b().readShort();
                            i30 = cNVar.b().readShort();
                        }
                        break;
                    } catch (Exception e2) {
                    }
                    if (i27 == C0059ce.m206c().hf) {
                        C0059ce.m206c().f231a = new C0049bv();
                        C0059ce.m206c().f231a.q = s9;
                        if (i28 > 0) {
                            C0059ce.m206c().f231a.a(i28, iArr, i29, i30);
                            return;
                        }
                        return;
                    }
                    C0059ce c0059ceA2 = C0075cu.a(i27);
                    c0059ceA2.f231a = new C0049bv();
                    c0059ceA2.f231a.q = s9;
                    if (i28 > 0) {
                        c0059ceA2.f231a.a(i28, iArr, i29, i30);
                        return;
                    }
                    return;
                case 42:
                    C0073cs.dg();
                    cK.bk = (bK[0] ^ eF) ^ eF;
                    C0059ce.aU = (bK[0] ^ eF) ^ eF;
                    byte b19 = cNVar.b().readByte();
                    if (C0073cs.f359a == null) {
                        C0073cs.f359a = new aU(b19);
                    }
                    C0073cs.f359a.cv();
                    return;
                case 48:
                    C0012al.a(cNVar.b().readByte(), (bK[0] ^ eF) ^ eF);
                    C0073cs.cf();
                    C0015ao.a().dZ();
                    C0073cs.dg();
                    C0012al.aC = (bK[2] ^ eF) ^ eF;
                    return;
                case 51:
                    aJ aJVar = (aJ) C0075cu.a(cNVar.b().readInt());
                    byte b20 = cNVar.b().readByte();
                    short s10 = cNVar.b().readShort();
                    short s11 = cNVar.b().readShort();
                    int i33 = cNVar.b().readByte();
                    C0059ce[] c0059ceArr = new C0059ce[i33];
                    long[] jArr = new long[i33];
                    for (int i34 = (bK[0] ^ eF) ^ eF; i34 < i33; i34++) {
                        int i35 = cNVar.b().readInt();
                        C0007ag.k(new StringBuffer().append(Y.b("\u000b\u001d\u000f\u0015H,6R")).append(i35).toString());
                        c0059ceArr[i34] = null;
                        if (i35 != C0059ce.m206c().hf) {
                            c0059ceArr[i34] = C0075cu.a(i35);
                        } else {
                            c0059ceArr[i34] = C0059ce.m206c();
                        }
                        jArr[i34] = cNVar.b().readLong();
                    }
                    aJVar.a(b20, s10, s11, c0059ceArr, jArr);
                    return;
                case 52:
                    byte b21 = cNVar.b().readByte();
                    if (b21 == ((bK[2] ^ eF) ^ eF)) {
                        int i36 = cNVar.b().readInt();
                        if (i36 == C0059ce.m206c().hf) {
                            C0059ce.m206c().d((bK[2] ^ eF) ^ eF);
                            C0059ce.m206c().gV = cNVar.b().readShort();
                            C0059ce.m206c().gq = cNVar.b().readShort();
                        } else {
                            C0059ce c0059ceA3 = C0075cu.a(i36);
                            if (c0059ceA3 != null) {
                                c0059ceA3.d((bK[2] ^ eF) ^ eF);
                                c0059ceA3.gV = cNVar.b().readShort();
                                c0059ceA3.gq = cNVar.b().readShort();
                            }
                        }
                    }
                    if (b21 == 0) {
                        int i37 = cNVar.b().readInt();
                        if (i37 == C0059ce.m206c().hf) {
                            C0059ce.m206c().d((bK[0] ^ eF) ^ eF);
                        } else {
                            C0059ce c0059ceA4 = C0075cu.a(i37);
                            if (c0059ceA4 != null) {
                                c0059ceA4.d((bK[0] ^ eF) ^ eF);
                            }
                        }
                    }
                    if (b21 == ((bK[3] ^ eF) ^ eF)) {
                        ((aJ) C0075cu.a(cNVar.b().readInt())).W(cNVar.b().readInt());
                    }
                    if (b21 == ((bK[15] ^ eF) ^ eF)) {
                        C0075cu.aE = cNVar.b().readByte();
                        return;
                    }
                    return;
                case 93:
                    C0075cu.m227a().A(C0007ag.c(cNVar.b().readUTF()));
                    return;
                case 100:
                    byte b22 = cNVar.b().readByte();
                    short s12 = cNVar.b().readByte();
                    cE cEVar2 = b22 == 0 ? C0059ce.m206c().f279c[s12] : null;
                    if (b22 == ((bK[2] ^ eF) ^ eF)) {
                        cEVar2 = C0059ce.m206c().f233a[s12];
                    }
                    short s13 = cNVar.b().readShort();
                    if (s13 != ((bK[4] ^ eF) ^ eF)) {
                        cEVar2.a = C0051bx.a(s13);
                        cEVar2.jw = cNVar.b().readInt();
                        cNVar.b().readUTF();
                        cNVar.b().readUTF();
                        int i38 = cNVar.b().readByte();
                        if (i38 != 0) {
                            cEVar2.b = new cG[i38];
                            for (int i39 = (bK[0] ^ eF) ^ eF; i39 < cEVar2.b.length; i39++) {
                                C0064cj.a();
                                cG cGVarA3 = C0064cj.a(cNVar);
                                if (cGVarA3 != null) {
                                    cEVar2.b[i39] = cGVarA3;
                                }
                            }
                        }
                        if (cEVar2.jw <= 0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                case 101:
                    C0007ag.k(Y.b("\n\u001c\tG\n\n\u0001\u001cEXCJEH_BEXCJEH_BEXCJEH_BEXCJEH_BEXCJEH_BEXCJEH_BEX"));
                    C0030bc c0030bcM178a = cO.m178a();
                    if (c0030bcM178a == null) {
                        return;
                    }
                    byte b23 = cNVar.b().readByte();
                    if (b23 == 0 || b23 == ((bK[2] ^ eF) ^ eF) || b23 == ((bK[3] ^ eF) ^ eF) || b23 == ((bK[16] ^ eF) ^ eF) || b23 == ((bK[15] ^ eF) ^ eF)) {
                        if (b23 == ((bK[15] ^ eF) ^ eF)) {
                            short s14 = cNVar.b().readShort();
                            c0030bcM178a.dS = s14;
                            c0030bcM178a.f186bC = s14;
                            ((cO) c0030bcM178a).dY = cNVar.b().readShort();
                            c0030bcM178a.fc();
                        } else {
                            int i40 = cNVar.b().readByte();
                            C0007ag.k(new StringBuffer().append(Y.b("+=;(&\"R\u0001+\u001d\u000f\u0015UE")).append(i40).toString());
                            C0059ce[] c0059ceArr2 = new C0059ce[i40];
                            long[] jArr2 = new long[i40];
                            for (int i41 = (bK[0] ^ eF) ^ eF; i41 < i40; i41++) {
                                int i42 = cNVar.b().readInt();
                                C0007ag.k(new StringBuffer().append(Y.b("\u000b\u001d\u000f\u0015H,6R")).append(i42).toString());
                                c0059ceArr2[i41] = null;
                                if (i42 != C0059ce.m206c().hf) {
                                    c0059ceArr2[i41] = C0075cu.a(i42);
                                } else {
                                    c0059ceArr2[i41] = C0059ce.m206c();
                                }
                                jArr2[i41] = cNVar.b().readLong();
                            }
                            c0030bcM178a.b(c0059ceArr2, jArr2, b23);
                        }
                    }
                    if (b23 == ((bK[17] ^ eF) ^ eF)) {
                        c0030bcM178a.bj = (bK[2] ^ eF) ^ eF;
                        c0030bcM178a.jL = (bK[3] ^ eF) ^ eF;
                    }
                    if (b23 == ((bK[18] ^ eF) ^ eF)) {
                        c0030bcM178a.fe();
                        c0030bcM178a.f205do = cNVar.b().readShort();
                        c0030bcM178a.dq = cNVar.b().readShort();
                    }
                    if (b23 == ((bK[19] ^ eF) ^ eF)) {
                        c0030bcM178a.b((C0059ce[]) null, (long[]) null, b23);
                    }
                    if (b23 == ((bK[20] ^ eF) ^ eF)) {
                        short s15 = cNVar.b().readShort();
                        c0030bcM178a.dS = s15;
                        c0030bcM178a.f186bC = s15;
                        ((cO) c0030bcM178a).dY = cNVar.b().readShort();
                        c0030bcM178a.jL = (bK[3] ^ eF) ^ eF;
                    }
                    if (b23 == ((bK[21] ^ eF) ^ eF)) {
                        int i43 = (bK[22] ^ eF) ^ eF;
                        ((cO) c0030bcM178a).dY = i43;
                        c0030bcM178a.dS = i43;
                        c0030bcM178a.f186bC = i43;
                        c0030bcM178a.dq = i43;
                        c0030bcM178a.f205do = i43;
                        return;
                    }
                    return;
                case 102:
                    byte b24 = cNVar.b().readByte();
                    if (b24 == 0 || b24 == ((bK[2] ^ eF) ^ eF) || b24 == ((bK[3] ^ eF) ^ eF) || b24 == ((bK[18] ^ eF) ^ eF)) {
                        C0043bp c0043bpM176a = cO.m176a();
                        if (c0043bpM176a == null) {
                            return;
                        }
                        if (b24 == ((bK[18] ^ eF) ^ eF)) {
                            int i44 = (bK[22] ^ eF) ^ eF;
                            ((cO) c0043bpM176a).dY = i44;
                            c0043bpM176a.dS = i44;
                            c0043bpM176a.f189bH = i44;
                            c0043bpM176a.bC = i44;
                            c0043bpM176a.dq = i44;
                            c0043bpM176a.f205do = i44;
                            return;
                        }
                        int i45 = cNVar.b().readByte();
                        C0059ce[] c0059ceArr3 = new C0059ce[i45];
                        long[] jArr3 = new long[i45];
                        for (int i46 = (bK[0] ^ eF) ^ eF; i46 < i45; i46++) {
                            int i47 = cNVar.b().readInt();
                            c0059ceArr3[i46] = null;
                            if (i47 != C0059ce.m206c().hf) {
                                c0059ceArr3[i46] = C0075cu.a(i47);
                            } else {
                                c0059ceArr3[i46] = C0059ce.m206c();
                            }
                            jArr3[i46] = cNVar.b().readLong();
                        }
                        c0043bpM176a.c(c0059ceArr3, jArr3, b24);
                    }
                    if (b24 == ((bK[15] ^ eF) ^ eF) || b24 == ((bK[16] ^ eF) ^ eF) || b24 == ((bK[17] ^ eF) ^ eF) || b24 == ((bK[19] ^ eF) ^ eF)) {
                        aK aKVarM177a = cO.m177a();
                        if (aKVarM177a == null) {
                            return;
                        }
                        if (b24 == ((bK[19] ^ eF) ^ eF)) {
                            int i48 = (bK[22] ^ eF) ^ eF;
                            ((cO) aKVarM177a).dY = i48;
                            aKVarM177a.dS = i48;
                            aKVarM177a.bH = i48;
                            aKVarM177a.f51bC = i48;
                            aKVarM177a.dq = i48;
                            aKVarM177a.f205do = i48;
                            return;
                        }
                        if (b24 == ((bK[15] ^ eF) ^ eF) || b24 == ((bK[16] ^ eF) ^ eF)) {
                            int i49 = cNVar.b().readByte();
                            C0059ce[] c0059ceArr4 = new C0059ce[i49];
                            long[] jArr4 = new long[i49];
                            for (int i50 = (bK[0] ^ eF) ^ eF; i50 < i49; i50++) {
                                int i51 = cNVar.b().readInt();
                                c0059ceArr4[i50] = null;
                                if (i51 != C0059ce.m206c().hf) {
                                    c0059ceArr4[i50] = C0075cu.a(i51);
                                } else {
                                    c0059ceArr4[i50] = C0059ce.m206c();
                                }
                                jArr4[i50] = cNVar.b().readLong();
                            }
                            aKVarM177a.a(c0059ceArr4, jArr4, b24);
                        }
                        if (b24 == ((bK[17] ^ eF) ^ eF)) {
                            aKVarM177a.d(cNVar.b().readShort());
                        }
                    }
                    if (b24 <= ((bK[21] ^ eF) ^ eF) || b24 >= ((bK[23] ^ eF) ^ eF)) {
                        return;
                    }
                    a(cNVar, b24);
                    return;
                case 113:
                    int i52 = (bK[0] ^ eF) ^ eF;
                    int i53 = (bK[0] ^ eF) ^ eF;
                    int i54 = (bK[0] ^ eF) ^ eF;
                    int i55 = (bK[0] ^ eF) ^ eF;
                    int i56 = (bK[0] ^ eF) ^ eF;
                    int i57 = (bK[4] ^ eF) ^ eF;
                    try {
                        i52 = cNVar.b().readByte();
                        i53 = cNVar.b().readByte();
                        i54 = cNVar.b().readShort();
                        i55 = cNVar.b().readShort();
                        i56 = cNVar.b().readShort();
                        i57 = cNVar.b().readShort();
                        break;
                    } catch (Exception e3) {
                    }
                    C0068cn.a(new C0069co(i54, i55, i56, i53, i52, i57));
                    return;
                case 114:
                    try {
                        cNVar.b().readUTF();
                        bQ.ai = cNVar.b().readByte();
                        bQ.aj = cNVar.b().readByte();
                        return;
                    } catch (Exception e4) {
                        return;
                    }
                case 121:
                    bQ.P = cNVar.b().readUTF();
                    cNVar.b().readUTF();
                    C0007ag.k(new StringBuffer().append(Y.b(";=!0H$6O\u0018\u0000\f\u000b\u0001\u0006R&,HN")).append(bQ.P).toString());
                    return;
                case 122:
                    short s16 = cNVar.b().readShort();
                    C0007ag.k(new StringBuffer().append(Y.b("\u001b\u0010\r\b\u0006\u0001R\u0003\u0007\u0012\u0007\tHXR")).append((int) s16).toString());
                    cK.g = s16;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    cK.ae = jCurrentTimeMillis2;
                    cK.aj = jCurrentTimeMillis2;
                    C0073cs.dg();
                    return;
                case 123:
                    int i58 = cNVar.b().readInt();
                    short s17 = cNVar.b().readShort();
                    short s18 = cNVar.b().readShort();
                    byte b25 = cNVar.b().readByte();
                    C0007ag.k(new StringBuffer().append(Y.b(";0:G8*!<;&=4;6!<;&=4;6!<;&=4;6!<;&=4;6!<;&=4;6!<;&=4;6!<;&=4;6\u0001\u001cH\rSG")).append((int) s17).append(Y.b("H\fSG")).append((int) s18).append(Y.b("\u000b\u001d\u000f7\u0007\u0016OO")).append(i58).append(Y.b("\u001c\f\u001e\u0002H5\u001d\u001cUU")).append((int) b25).toString());
                    C0059ce c0059ceA5 = null;
                    if (i58 == C0059ce.m206c().hf) {
                        c0059ceA5 = C0059ce.m206c();
                    } else if (C0075cu.a(i58) != null) {
                        c0059ceA5 = C0075cu.a(i58);
                    }
                    if (c0059ceA5 != null) {
                        C0011ak.a(b25 == 0 ? (bK[24] ^ eF) ^ eF : (bK[25] ^ eF) ^ eF, c0059ceA5, (bK[2] ^ eF) ^ eF);
                        c0059ceA5.a(s17, s18, b25);
                        return;
                    }
                    return;
                case 124:
                    short s19 = cNVar.b().readShort();
                    String utf3 = cNVar.b().readUTF();
                    C0007ag.k(new StringBuffer().append(Y.b("\u0006\u001a\u0007G\u000b\r\u0007\u0016\r\u001bNZH")).append(utf3).append(Y.b("\u0006\u0005\rG!!OO")).append((int) s19).toString());
                    cW cWVarA2 = C0075cu.a(s19);
                    if (cWVarA2 != null) {
                        cWVarA2.v(utf3);
                        return;
                    }
                    return;
                case 125:
                    byte b26 = cNVar.b().readByte();
                    int i59 = cNVar.b().readInt();
                    if (i59 == C0059ce.m206c().hf) {
                        C0059ce.m206c().k(b26);
                        return;
                    } else {
                        if (C0075cu.a(i59) != null) {
                            C0075cu.a(i59).k(b26);
                            return;
                        }
                        return;
                    }
                case 127:
                    try {
                        byte b27 = cNVar.b().readByte();
                        if (b27 != 0) {
                            if (b27 == ((bK[2] ^ eF) ^ eF)) {
                                short s20 = cNVar.b().readShort();
                                byte b28 = cNVar.b().readByte();
                                if (bH.a(C0006af.f148u, s20) != null) {
                                    bH.a(C0006af.f148u, s20).j(b28);
                                }
                                C0006af.cf();
                                return;
                            }
                            if (b27 == ((bK[3] ^ eF) ^ eF)) {
                                short s21 = cNVar.b().readShort();
                                byte b29 = cNVar.b().readByte();
                                int i60 = (bK[0] ^ eF) ^ eF;
                                for (int i61 = (bK[0] ^ eF) ^ eF; i61 < C0006af.f148u.size(); i61++) {
                                    bH bHVar = (bH) C0006af.f148u.elementAt(i61);
                                    if (bHVar != null) {
                                        if (bHVar.bD == s21) {
                                            bHVar.i(b29);
                                        }
                                        if (bHVar.af > 0) {
                                            i60++;
                                        }
                                    }
                                }
                                C0006af.d(i60, C0006af.f148u.size());
                                if (bH.a(C0006af.f147t, s21) != null) {
                                    bH.a(C0006af.f147t, s21).i(b29);
                                    return;
                                }
                            } else if (b27 == ((bK[15] ^ eF) ^ eF)) {
                                short s22 = cNVar.b().readShort();
                                byte b30 = cNVar.b().readByte();
                                byte b31 = cNVar.b().readByte();
                                if (bH.a(C0006af.f148u, s22) != null) {
                                    bH.a(C0006af.f148u, s22).e(b30, b31);
                                }
                                if (bH.a(C0006af.f147t, s22) != null) {
                                    bH.a(C0006af.f147t, s22).e(b30, b31);
                                    return;
                                }
                            } else if (b27 == ((bK[16] ^ eF) ^ eF)) {
                                int i62 = cNVar.b().readInt();
                                short s23 = cNVar.b().readShort();
                                C0059ce c0059ceM206c2 = i62 == C0059ce.m206c().hf ? C0059ce.m206c() : C0075cu.a(i62);
                                if (c0059ceM206c2 != null) {
                                    c0059ceM206c2.y = s23;
                                    c0059ceM206c2.u = cNVar.b().readByte();
                                    return;
                                }
                            }
                            return;
                        }
                        C0006af.a();
                        cT cTVar = new cT("");
                        short s24 = cNVar.b().readShort();
                        int i63 = (bK[0] ^ eF) ^ eF;
                        for (int i64 = (bK[0] ^ eF) ^ eF; i64 < s24; i64++) {
                            bH bHVar2 = new bH();
                            short s25 = cNVar.b().readShort();
                            int i65 = i64 + ((bK[2] ^ eF) ^ eF);
                            short s26 = cNVar.b().readShort();
                            byte b32 = cNVar.b().readByte();
                            byte b33 = cNVar.b().readByte();
                            byte b34 = cNVar.b().readByte();
                            int i66 = (bK[4] ^ eF) ^ eF;
                            C0059ce c0059ce2 = null;
                            byte b35 = cNVar.b().readByte();
                            if (b35 == 0) {
                                i66 = cNVar.b().readShort();
                            } else {
                                short s27 = cNVar.b().readShort();
                                short s28 = cNVar.b().readShort();
                                short s29 = cNVar.b().readShort();
                                short s30 = cNVar.b().readShort();
                                C0059ce c0059ce3 = new C0059ce();
                                c0059ce3.gD = s27;
                                c0059ce3.cg = s28;
                                c0059ce3.cv = s29;
                                c0059ce3.f261bY = s30;
                                c0059ce2 = c0059ce3;
                            }
                            String utf4 = cNVar.b().readUTF();
                            String utf5 = cNVar.b().readUTF();
                            byte b36 = cNVar.b().readByte();
                            byte b37 = cNVar.b().readByte();
                            int i67 = cNVar.b().readByte();
                            cG[] cGVarArr = null;
                            if (i67 != 0) {
                                cGVarArr = new cG[i67];
                                for (int i68 = (bK[0] ^ eF) ^ eF; i68 < cGVarArr.length; i68++) {
                                    C0064cj.a();
                                    cG cGVarA4 = C0064cj.a(cNVar);
                                    byte b38 = cNVar.b().readByte();
                                    if (cGVarA4 != null) {
                                        cGVarArr[i68] = cGVarA4;
                                        cGVarArr[i68].M = b38;
                                    }
                                }
                            }
                            bHVar2.bD = s25;
                            bHVar2.cu = i65;
                            bHVar2.di = s26;
                            bHVar2.L = b32;
                            bHVar2.aa = b35;
                            if (i66 != ((bK[4] ^ eF) ^ eF)) {
                                bHVar2.c = new cO();
                                bHVar2.c.df = i66;
                            }
                            bHVar2.dz = utf4;
                            bHVar2.ag = utf5;
                            bHVar2.j = c0059ce2;
                            bHVar2.a = cGVarArr;
                            bHVar2.fP();
                            bHVar2.i(b36);
                            bHVar2.j(b37);
                            bHVar2.e(b33, b34);
                            cTVar.addElement(bHVar2);
                            if (b36 > 0) {
                                i63++;
                            }
                        }
                        C0006af.a().a(cTVar, i63, s24);
                        return;
                    } catch (Exception e5) {
                        e5.printStackTrace();
                        return;
                    }
                default:
                    return;
            }
        } catch (Exception e6) {
        }
    }

    private static void ey() {
        bK = new int[31];
        bK[0] = ((103 ^ 116) ^ (186 ^ 142)) & (((228 ^ 152) ^ (238 ^ 181)) ^ (-" ".length()));
        bK[1] = (-((-6712) & 31487)) & (-6193) & 16742647;
        bK[2] = " ".length();
        bK[3] = "  ".length();
        bK[4] = -" ".length();
        bK[5] = 150 ^ 182;
        bK[6] = (((210 + 173) - 325) + 167) ^ (((136 + 33) - 132) + 155);
        bK[7] = (119 ^ 94) ^ (174 ^ 160);
        bK[8] = 7 ^ 47;
        bK[9] = (181 ^ 157) ^ " ".length();
        bK[10] = 188 ^ 150;
        bK[11] = 248 ^ 156;
        bK[12] = 230 ^ 131;
        bK[13] = (75 ^ 66) ^ "   ".length();
        bK[14] = ((178 + 34) - 43) + 68;
        bK[15] = "   ".length();
        bK[16] = (106 ^ 11) ^ (107 ^ 14);
        bK[17] = (38 ^ 41) ^ (33 ^ 43);
        bK[18] = (95 ^ 59) ^ (240 ^ 146);
        bK[19] = (89 ^ 100) ^ (161 ^ 155);
        bK[20] = 206 ^ 198;
        bK[21] = (((112 + 33) - 44) + 32) ^ (((17 + 29) - 27) + 121);
        bK[22] = -((-((-4706) & 5749)) & (-28677) & 30719);
        bK[23] = (174 ^ 151) ^ (50 ^ 21);
        bK[24] = 59 ^ 7;
        bK[25] = ((160 + 68) - 158) + 103;
        bK[26] = 36 ^ 47;
        bK[27] = 57 ^ 45;
        bK[28] = (((53 + 65) - 96) + 164) ^ (((114 + 37) - 122) + 146);
        bK[29] = 55 ^ 32;
        bK[30] = (-21567) & 574946494;
    }

    public aH() {
    }
}
