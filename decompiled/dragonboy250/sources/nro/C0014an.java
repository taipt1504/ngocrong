package nro;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: nro.an, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/an.class */
public final class C0014an {
    public static long Z;
    public static C0014an a;
    private static int[] bi;
    public static boolean br;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public InterfaceC0044bq f161a = C0015ao.a();
    public static long aa;
    public static final int ec;
    public static long ab;
    public static long ac;

    public static C0014an a() {
        if (a == null) {
            a = new C0014an();
        }
        return a;
    }

    public final void b(byte b) {
        C0007ag.k(new StringBuffer().append(Y.b(";\u001e\u0007\u000b\u0004E\u001c\u0000\u001cU\b\b\u000b\u0010\u0001O\u001b\u001aN")).append((int) b).toString());
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[16] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(String str, String str2, String str3, byte b) {
        C0007ag.k(new StringBuffer().append(Y.b("$\u001a\t\u000e\u0006E")).append(str).append(Y.b("H")).append(str2).append(Y.b("H")).append(str3).toString());
        try {
            cN cNVarA = a(((bi[4] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            cNVarA.m173b().writeUTF(str);
            cNVarA.m173b().writeUTF(str2);
            cNVarA.m173b().writeUTF(str3);
            cNVarA.m173b().writeByte(b);
            cNVarA.m173b().writeByte(aM.f61Z);
            this.f161a.b(cNVarA);
            cNVarA.ib();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final void a(byte b, int i, byte[] bArr) {
        cN cNVar = null;
        try {
            try {
                C0007ag.k(Y.b(";0<1-7R+)!/"));
                cN cNVar2 = new cN(((bi[96] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte((bi[3] ^ ec) ^ ec);
                cNVar.m173b().writeInt(i);
                if (bArr != null) {
                    int length = bArr.length;
                    cNVar.m173b().writeShort(length);
                    cNVar.m173b().write(bArr, (bi[4] ^ ec) ^ ec, length);
                }
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(byte b, int i, int i2, int i3) {
        C0007ag.k(new StringBuffer().append(Y.b("\u0001\u001b\u0018\u000e\u001c\u0000R\u000e\u000b\u0001\u0007\b\u0006EOO")).append((int) b).append(Y.b("\u0004\u0014\u0017\u0002\u001a\f\u0016RH")).append(i).append(Y.b("H\u0016\u0002\u0006\u0006,6RH")).append(i2).append(Y.b("H\u0016\u0001\u0003\rXR")).append(i3).toString());
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[26] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                if (b == 0) {
                    cNVar.m173b().writeInt(i);
                }
                if (b == ((bi[3] ^ ec) ^ ec) || b == ((bi[6] ^ ec) ^ ec)) {
                    cNVar.m173b().writeInt(i2);
                    cNVar.m173b().writeInt(i3);
                }
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(byte b, int i, byte b2, int i2) {
        C0007ag.k(new StringBuffer().append(Y.b("\u000f\u001c\u000f\bH\u0001\u001b\f\u0000U\u000f\u0004\u001c\f\u001d\u0001HHN")).append((int) b).toString());
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[5] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                if (b == 0 || b == ((bi[3] ^ ec) ^ ec)) {
                    cNVar.m173b().writeInt(i);
                }
                if (b == ((bi[6] ^ ec) ^ ec)) {
                    C0007ag.k(new StringBuffer().append(Y.b("\u000f\u0000\u0007G\u0004\u0000\u001cO\u0001\u001b\n\u001f\rEO")).append((int) b2).append(Y.b("H\u001b\u001b\nUE")).append(i2).toString());
                    cNVar.m173b().writeByte(b2);
                    cNVar.m173b().writeInt(i2);
                }
                if (b == ((bi[7] ^ ec) ^ ec)) {
                    cNVar.m173b().writeByte(b2);
                }
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(short s, byte b) {
        C0007ag.k(new StringBuffer().append(Y.b("\u000b\u001a\u0000\u0001\u0001\u0017\u001f\nH\u0018\u000b\t\u001dX")).append((int) b).append(Y.b("H\u001b\u001e\u0004UE")).append((int) s).toString());
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[44] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeShort(s);
                cNVar.m173b().writeByte(b);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void s(int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVarM85b = m85b(((bi[66] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVarM85b;
                cNVarM85b.m173b().writeByte(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void t(int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[38] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeShort(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void c(byte b) {
        cN cNVar = new cN(((bi[34] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
        try {
            cNVar.m173b().writeByte(b);
            this.f161a.b(cNVar);
            cNVar.ib();
        } catch (Exception e) {
        }
    }

    public final void u(int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[14] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dB() {
        cN cNVarM85b = null;
        try {
            cNVarM85b = m85b(((bi[40] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            if (!C0015ao.b().i() || C0015ao.b().bs) {
                this.f161a = C0015ao.a();
            } else {
                this.f161a = C0015ao.b();
            }
            this.f161a.b(cNVarM85b);
            this.f161a = C0015ao.a();
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar = cNVarM85b;
        } finally {
            cNVarM85b.ib();
        }
    }

    public final void a(byte b, byte b2, short s) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[39] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                cNVar.m173b().writeByte(b2);
                cNVar.m173b().writeShort(s);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dC() {
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[98] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVar);
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar2 = cNVar;
        } finally {
            cNVar.ib();
        }
    }

    public final void m(String str) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[62] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeUTF(str);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void v(int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[91] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void w(int i) {
        C0073cs.cv();
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[71] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeInt(i);
                if (!C0015ao.b().i() || C0015ao.b().bs) {
                    this.f161a = C0015ao.a();
                } else {
                    this.f161a = C0015ao.b();
                }
                this.f161a.b(cNVar);
                this.f161a = C0015ao.a();
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void e(int i, int i2) {
        cN cNVar = new cN(((bi[103] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
        try {
            cNVar.m173b().writeByte(i);
            if (i2 != ((bi[12] ^ ec) ^ ec)) {
                cNVar.m173b().writeShort(i2);
            }
            this.f161a.b(cNVar);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            cNVar.ib();
        }
    }

    public final void x(int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[64] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void b(String str, int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVarM85b = m85b(((bi[0] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVarM85b;
                cNVarM85b.m173b().writeInt(i);
                cNVar.m173b().writeUTF(str);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(cT cTVar) {
        cN cNVar = null;
        try {
            try {
                C0007ag.k(new StringBuffer().append(Y.b("!8/ -E! ='-\"H\u0016\u001b\u0015\rHN")).append(cTVar.size()).toString());
                cN cNVar2 = new cN(((bi[95] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeShort(cTVar.size());
                if (cTVar.size() > 0) {
                    for (int i = (bi[4] ^ ec) ^ ec; i < cTVar.size(); i++) {
                        C0007ag.k(new StringBuffer().append(Y.b("\u000f\u0000\u0007G\u0004\u0000\u001cO\u001b\u0001\u001cG")).append(((bW) cTVar.elementAt(i)).Q).toString());
                        cNVar.m173b().writeUTF(((bW) cTVar.elementAt(i)).Q);
                    }
                }
                if (!C0015ao.b().i() || C0015ao.b().bs) {
                    this.f161a = C0015ao.a();
                    br = (bi[3] ^ ec) ^ ec;
                } else {
                    this.f161a = C0015ao.b();
                }
                this.f161a.b(cNVar);
                this.f161a = C0015ao.a();
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(byte b, int i, int i2) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[40] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                cNVar.m173b().writeShort(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public static cN a(byte b) throws IOException {
        cN cNVar = new cN(((bi[29] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
        cNVar.m173b().writeByte(b);
        return cNVar;
    }

    public final void y(int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVarM85b = m85b(((bi[73] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVarM85b;
                cNVarM85b.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(int i, byte b) {
        C0007ag.k(new StringBuffer().append(Y.b("\":')H&>.&U")).append(i).toString());
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[21] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeInt(i);
                cNVar.m173b().writeByte(b);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[1] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeUTF(str);
                cNVar.m173b().writeUTF(str2);
                cNVar.m173b().writeUTF(str3);
                cNVar.m173b().writeUTF(str4);
                cNVar.m173b().writeUTF(str5);
                cNVar.m173b().writeUTF(str6);
                cNVar.m173b().writeUTF(str7);
                cNVar.m173b().writeUTF(str8);
                cNVar.m173b().writeUTF(str9);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void b(byte b, byte b2) {
        cN cNVar = new cN(((bi[102] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
        try {
            cNVar.m173b().writeByte(b);
            if (b2 > 0) {
                cNVar.m173b().writeByte(b2);
            }
            this.f161a.b(cNVar);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            cNVar.ib();
        }
    }

    public final void a(String str, int i, int i2) {
        cN cNVar = new cN(((bi[30] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
        try {
            cNVar.m173b().writeByte((bi[6] ^ ec) ^ ec);
            cNVar.m173b().writeUTF(str);
            cNVar.m173b().writeByte(i);
            cNVar.m173b().writeByte(i2);
            C0007ag.k(new StringBuffer().append(Y.b("\u0006\u0014\u0003\u0002UE")).append(str).append(Y.b("H\u0012\u000b\t\f\u0000\u0000RH")).append(i).append(Y.b("H\u001d\u000f\u000e\u001aX")).append(i2).toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f161a.b(cNVar);
    }

    public final void a(byte b, int i) {
        C0007ag.k(Y.b("\t\u0011\nG\u000e\u0017\u001b\n\u0006\u0011"));
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[11] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                if (i != ((bi[12] ^ ec) ^ ec)) {
                    cNVar.m173b().writeInt(i);
                }
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dD() {
        cN cNVar = new cN(((bi[33] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
        this.f161a.b(cNVar);
        cNVar.ib();
    }

    public final void z(int i) {
        cN cNVar = null;
        try {
            cN cNVar2 = new cN(((bi[76] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            cNVar = cNVar2;
            cNVar2.m173b().writeInt(i);
            this.f161a.b(cNVar);
        } catch (Exception e) {
            cN cNVar3 = cNVar;
        } finally {
            cNVar.ib();
        }
    }

    public final void a(cE[] cEVarArr) {
        C0073cs.f356a.eI();
        cN cNVar = null;
        try {
            try {
                cNVar = new cN(((bi[49] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                for (int i = (bi[4] ^ ec) ^ ec; i < cEVarArr.length; i++) {
                    if (cEVarArr[i] != null) {
                        cNVar.m173b().writeByte(cEVarArr[i].di);
                    }
                }
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dE() {
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[31] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVar);
            ab = bQ.a();
            cNVar.ib();
        } catch (Exception e) {
            ab = bQ.a();
            cNVar.ib();
        } catch (Throwable th) {
            ab = bQ.a();
            cNVar.ib();
            throw th;
        }
    }

    public final void a(byte b, int i, byte b2, int i2, int i3) {
        cN cNVar = null;
        try {
            try {
                C0007ag.k(new StringBuffer().append(Y.b("\u0003\u001cN\u0000\u001d\fR\u000e\u000b\u0001\u0007\b\u0006XR")).append((int) b).append(Y.b("H\u001c\u001a\u0002\u0005E\u001b\u000bUU")).append(i).toString());
                cN cNVar2 = new cN(((bi[87] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                if (b == 0) {
                    cNVar.m173b().writeShort(i);
                    cNVar.m173b().writeByte(b2);
                    cNVar.m173b().writeInt(i2);
                    cNVar.m173b().writeInt(i3);
                    C0007ag.k(new StringBuffer().append(Y.b("\u0003\u001cN\u0000\u001d\fR\u001c\u0007U\u0002\u0012\u0007\u000b\u0015O")).append(i3).toString());
                }
                if (b == ((bi[3] ^ ec) ^ ec) || b == ((bi[6] ^ ec) ^ ec)) {
                    cNVar.m173b().writeShort(i);
                }
                if (b == ((bi[88] ^ ec) ^ ec)) {
                    cNVar.m173b().writeShort(i);
                    cNVar.m173b().writeByte(b2);
                    cNVar.m173b().writeInt(i2);
                }
                if (b == ((bi[7] ^ ec) ^ ec)) {
                    cNVar.m173b().writeByte(b2);
                    cNVar.m173b().writeByte(i2);
                    C0007ag.k(new StringBuffer().append(Y.b("\u000b\u0000\u001c\u0015<\u0004\u0010RH")).append((int) b2).append(Y.b("H\u0005\u000f\u0000\rXR")).append(i2).toString());
                }
                if (b == ((bi[89] ^ ec) ^ ec)) {
                    cNVar.m173b().writeShort(i);
                }
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void dF() {
        if (C0008ah.c(C0008ah.a) != ((bi[12] ^ ec) ^ ec)) {
            bQ.bB = C0008ah.c(C0008ah.a);
        }
        try {
            C0007ag.k(Y.b("\u001b\u0010\u001a3\u0011\u0015\u0017"));
            cN cNVarA = a(((bi[6] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            cNVarA.m173b().writeByte(bQ.bB);
            cNVarA.m173b().writeByte(aA.bH);
            cNVarA.m173b().writeBoolean((bi[4] ^ ec) ^ ec);
            cNVarA.m173b().writeInt(C0073cs.cl);
            cNVarA.m173b().writeInt(C0073cs.dj);
            cNVarA.m173b().writeBoolean(C0022av.bo);
            cNVarA.m173b().writeBoolean(C0073cs.cS);
            cNVarA.m173b().writeUTF(new StringBuffer().append(System.getProperty(Y.b("\u0005\u001c\r\u0015\u0007\u0000\u0016\u0006\u001c\u001c\u0001\tF\u0015\u001e\u000e\u001c\u0013\u0001\u0015\u0005"))).append(Y.b("\u0014G@RFU")).toString());
            InputStream resourceAsStream = getClass().getResourceAsStream(Y.b("\u001a\u0010\u001d;\u0001\u000b\u0014\u0000"));
            if (resourceAsStream != null) {
                resourceAsStream.read((byte[]) null);
                cNVarA.m173b().writeShort(((Object[]) null).length);
                cNVarA.m173b().write((byte[]) null);
                C0007ag.j(new StringBuffer().append(Y.b("\u001f\u0007\u0007\u0013\rE")).append(((Object[]) null).length).append(Y.b("\u0014G@RFU")).toString());
            }
            this.f161a.b(cNVarA);
            cNVarA.ib();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final void n(String str) {
        if (E.a().d(str)) {
            return;
        }
        cN cNVar = null;
        try {
            try {
                C0007ag.k(new StringBuffer().append(Y.b(";\u0010\u0000\u0003H\u0006\u001a\u000e\u001cU")).append(str).toString());
                cN cNVar2 = new cN(((bi[59] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeUTF(str);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void o(String str) {
        C0007ag.k(Y.b("$\u001a\t\u000e\u0006E@"));
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[79] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeUTF(str);
                cNVar.m173b().writeByte((bi[3] ^ ec) ^ ec);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dG() {
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[83] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVar);
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar2 = cNVar;
        } finally {
            cNVar.ib();
        }
    }

    public final void b(byte b, int i) {
        C0007ag.k(Y.b("\t\u0011\nG\u000e\u0017\u001b\n\u0006\u0011"));
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[86] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                if (b == ((bi[3] ^ ec) ^ ec) || b == ((bi[6] ^ ec) ^ ec)) {
                    cNVar.m173b().writeInt(i);
                }
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dH() {
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[93] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVar);
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar2 = cNVar;
        } finally {
            cNVar.ib();
        }
    }

    public final void A(int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[56] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeShort(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static cN m85b(byte b) throws IOException {
        cN cNVar = new cN(((bi[30] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
        cNVar.m173b().writeByte(b);
        return cNVar;
    }

    public final void dI() {
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[76] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVar);
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar2 = cNVar;
        } finally {
            cNVar.ib();
        }
    }

    public final void dJ() {
        int i = C0059ce.m206c().gV - C0059ce.m206c().gv;
        int i2 = C0059ce.m206c().gq - C0059ce.m206c().gm;
        if (C0059ce.ca) {
            return;
        }
        if ((i == 0 && i2 == 0) || C0064cj.bj || C0059ce.m206c().bn || C0059ce.m206c().gq <= 0 || C0059ce.m206c().ci) {
            return;
        }
        try {
            cN cNVar = new cN(((bi[37] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            C0059ce.m206c().gv = C0059ce.m206c().gV;
            C0059ce.m206c().gm = C0059ce.m206c().gq;
            C0059ce.m206c();
            C0059ce.m206c();
            C0059ce.m206c();
            C0059ce.m206c();
            if (C0023aw.f(C0059ce.m206c().gV / C0023aw.U, C0059ce.m206c().gq / C0023aw.U) == 0) {
                cNVar.m173b().writeByte((bi[3] ^ ec) ^ ec);
            } else {
                cNVar.m173b().writeByte((bi[4] ^ ec) ^ ec);
            }
            cNVar.m173b().writeShort(C0059ce.m206c().gV);
            if (i2 != 0) {
                cNVar.m173b().writeShort(C0059ce.m206c().gq);
            }
            this.f161a.b(cNVar);
            C0075cu.dX += (bi[3] ^ ec) ^ ec;
            cNVar.ib();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void B(int i) {
        C0007ag.k(Y.b("\u001a\u0010\u001f\u0012\r\u0016\u0006O\n\u0014\tG\u0001\b\u0013\b\r"));
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[78] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeShort(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void C(int i) {
        C0007ag.k(new StringBuffer().append(C0059ce.m206c().f304gu).append(Y.b("H&++-&&O;>'+$E")).append(i).toString());
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[41] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeShort(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void f(int i, int i2) {
        cN cNVar = null;
        try {
            try {
                int i3 = (bi[3] ^ ec) ^ ec;
                cN cNVar2 = new cN(((bi[80] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar2.m173b().writeByte((bi[70] ^ ec) ^ ec);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(i);
                cNVar2.m173b().writeShort(i2);
                C0007ag.k(new StringBuffer().append(Y.b("\u000fẘ\u0007G\u001cŦ\u001c\bH\u0001\u0007Ầ\u0005E\u001cŬ\u0006\u0012N)=(OO")).append(i2).append(Y.b("H\u0001\u0017\u0017\rXR")).append(i).toString());
                this.f161a.b(cNVar2);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dK() {
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[58] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVar);
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar2 = cNVar;
        } finally {
            cNVar.ib();
        }
    }

    public final void dL() {
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[51] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVar);
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar2 = cNVar;
        } finally {
            cNVar.ib();
        }
    }

    public final void d(byte b) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[15] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(byte b, byte b2, byte b3, short s) {
        if (C0059ce.m206c().hw != ((bi[19] ^ ec) ^ ec)) {
            cN cNVar = null;
            try {
                try {
                    cN cNVar2 = new cN(((bi[20] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                    cNVar = cNVar2;
                    cNVar2.m173b().writeByte(b);
                    cNVar.m173b().writeByte(b2);
                    cNVar.m173b().writeByte(b3);
                    if (b3 == ((bi[12] ^ ec) ^ ec)) {
                        cNVar.m173b().writeShort(s);
                    }
                    this.f161a.b(cNVar);
                    cNVar.ib();
                } catch (Exception e) {
                    e.printStackTrace();
                    cNVar.ib();
                }
            } catch (Throwable th) {
                cNVar.ib();
                throw th;
            }
        }
    }

    private static void dM() {
        bi = new int[107];
        bi[0] = (122 ^ 79) ^ (154 ^ 189);
        bi[1] = (44 ^ 33) ^ (25 ^ 62);
        bi[2] = -((((96 + 25) - 54) + 77) ^ (((35 + 77) - 38) + 119));
        bi[3] = " ".length();
        bi[4] = ((28 ^ 35) ^ (128 ^ 132)) & (((((152 + 84) - 180) + 102) ^ (((151 + 46) - 51) + 19)) ^ (-" ".length()));
        bi[5] = -(102 ^ 48);
        bi[6] = "  ".length();
        bi[7] = 145 ^ 149;
        bi[8] = -(97 ^ 28);
        bi[9] = (202 ^ 179) ^ (53 ^ 60);
        bi[10] = -(100 ^ 49);
        bi[11] = -(194 ^ 146);
        bi[12] = -" ".length();
        bi[13] = -(240 ^ 188);
        bi[14] = -((102 ^ 44) ^ (45 ^ 40));
        bi[15] = -((38 ^ 84) ^ (226 ^ 174));
        bi[16] = -(147 ^ 190);
        bi[17] = -(160 ^ 150);
        bi[18] = -(106 ^ 89);
        bi[19] = 179 ^ 189;
        bi[20] = -(20 ^ 63);
        bi[21] = -(19 ^ 34);
        bi[22] = -((((0 + 67) - (-32)) + 56) ^ (((16 + 7) - (-59)) + 87));
        bi[23] = -(31 ^ 48);
        bi[24] = -((((115 + 46) - 39) + 34) ^ (((150 + 89) - 229) + 154));
        bi[25] = -(25 ^ 46);
        bi[26] = -(146 ^ 171);
        bi[27] = -(191 ^ 145);
        bi[28] = -(109 ^ 69);
        bi[29] = -((206 ^ 130) ^ (70 ^ 23));
        bi[30] = -(26 ^ 6);
        bi[31] = -((67 ^ 2) ^ (18 ^ 43));
        bi[32] = -(220 ^ 165);
        bi[33] = -(63 ^ 40);
        bi[34] = -(76 ^ 110);
        bi[35] = 40 ^ 61;
        bi[36] = -((129 ^ 186) ^ (21 ^ 96));
        bi[37] = -(57 ^ 62);
        bi[38] = (14 ^ 106) ^ (32 ^ 79);
        bi[39] = (101 ^ 8) ^ (250 ^ 144);
        bi[40] = 65 ^ 71;
        bi[41] = (((123 + 153) - 211) + 126) ^ (((83 + 107) - 143) + 110);
        bi[42] = -((((191 + 2) - 170) + 184) ^ (((140 + 69) - 167) + 99));
        bi[43] = 184 ^ 165;
        bi[44] = 24 ^ 56;
        bi[45] = (((229 + 70) - 202) + 133) ^ (((113 + 173) - 281) + 194);
        bi[46] = (123 ^ 3) ^ (253 ^ 147);
        bi[47] = (18 ^ 65) ^ (70 ^ 14);
        bi[48] = 13 ^ 85;
        bi[49] = 92 ^ 81;
        bi[50] = (((5 + 133) - 11) + 48) ^ (((9 + 81) - 44) + 92);
        bi[51] = (108 ^ 76) ^ (142 ^ 156);
        bi[52] = -((238 ^ 157) ^ (242 ^ 133));
        bi[53] = (((123 + 128) - 141) + 20) ^ (((74 + 81) - (-14)) + 24);
        bi[54] = 12 ^ 58;
        bi[55] = -(70 ^ 122);
        bi[56] = -((74 ^ 28) ^ (25 ^ 91));
        bi[57] = -((102 ^ 126) ^ (185 ^ 174));
        bi[58] = -((113 ^ 104) ^ (62 ^ 55));
        bi[59] = 173 ^ 129;
        bi[60] = -(62 ^ 105);
        bi[61] = 105 ^ 97;
        bi[62] = (71 ^ 88) ^ (74 ^ 96);
        bi[63] = (((189 + 119) - 278) + 172) ^ (((57 + 82) - 60) + 55);
        bi[64] = (55 ^ 75) ^ (123 ^ 74);
        bi[65] = -(183 ^ 140);
        bi[66] = (((150 + 117) - 224) + 144) ^ (((53 + 60) - (-51)) + 13);
        bi[67] = (94 ^ 49) ^ (53 ^ 75);
        bi[68] = -(249 ^ 177);
        bi[69] = -(15 ^ 72);
        bi[70] = 182 ^ 166;
        bi[71] = -(69 ^ 6);
        bi[72] = (((101 + 119) - 109) + 20) ^ (((110 + 29) - 96) + 127);
        bi[73] = (((35 + 119) - 54) + 65) ^ (((12 + 108) - 97) + 107);
        bi[74] = -(144 ^ 176);
        bi[75] = -((((106 + 96) - 12) + 40) ^ (((115 + 84) - 124) + 124));
        bi[76] = -(26 ^ 60);
        bi[77] = -(129 ^ 166);
        bi[78] = -(248 ^ 199);
        bi[79] = -(" ".length() ^ (94 ^ 58));
        bi[80] = -((86 ^ 60) ^ (127 ^ 11));
        bi[81] = -(247 ^ 189);
        bi[82] = -((46 ^ 124) ^ (105 ^ 96));
        bi[83] = -((170 ^ 175) ^ (17 ^ 127));
        bi[84] = -((((89 + 68) - 153) + 208) ^ (((126 + 69) - 75) + 60));
        bi[85] = -((((185 + 81) - 71) + 40) ^ (((94 + 29) - 76) + 110));
        bi[86] = -(62 ^ 93);
        bi[87] = -((((112 + 98) - 13) + 31) ^ (((30 + 42) - (-1)) + 55));
        bi[88] = "   ".length();
        bi[89] = (((51 + 105) - 51) + 78) ^ (((21 + 101) - 111) + 167);
        bi[90] = -((72 ^ 98) ^ (136 ^ 197));
        bi[91] = -(245 ^ 157);
        bi[92] = -((216 ^ 159) ^ (69 ^ 110));
        bi[93] = -(222 ^ 183);
        bi[94] = 60 ^ 65;
        bi[95] = -((255 ^ 145) ^ " ".length());
        bi[96] = -((((5 + 62) - (-89)) + 16) ^ (((93 + 169) - 205) + 137));
        bi[97] = -(239 ^ 158);
        bi[98] = -(253 ^ 143);
        bi[99] = (((82 + 5) - 41) + 140) ^ (((118 + 115) - 208) + 108);
        bi[100] = 26 ^ 90;
        bi[101] = 248 ^ 186;
        bi[102] = -(((25 + 66) - 73) + 109);
        bi[103] = (((217 ^ 187) + (6 ^ 26)) - (145 ^ 178)) + (180 ^ 144);
        bi[104] = 25 ^ 92;
        bi[105] = (((110 + 36) - 72) + 117) ^ (((93 + 123) - 59) + 14);
        bi[106] = (-((-264) & 21855)) & (-777) & 574947295;
    }

    public final void e(byte b) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[9] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte((bi[4] ^ ec) ^ ec);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dN() {
        C0007ag.k(Y.b("$0/1-E1#);"));
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[25] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVar);
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar2 = cNVar;
        } finally {
            cNVar.ib();
        }
    }

    public final void f(byte b) {
        C0007ag.k(Y.b("\u001a\u0010\u001f\u0012\r\u0016\u0006O\u0005\u0014\t\u000e\u000bE\u0006\u001d\r\u0010"));
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[34] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte((bi[6] ^ ec) ^ ec);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dO() {
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[32] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVar);
            aa = bQ.a();
            cNVar.ib();
        } catch (Exception e) {
            aa = bQ.a();
            cNVar.ib();
        } catch (Throwable th) {
            aa = bQ.a();
            cNVar.ib();
            throw th;
        }
    }

    public final void g(byte b) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[92] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(short s) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[47] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeShort(s);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void p(String str) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[69] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeUTF(str);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void D(int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[50] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void b(short s) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[42] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeShort(s);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(cT cTVar, cT cTVar2, int i) {
        try {
            C0007ag.k(new StringBuffer().append(Y.b(";0 #H$&;)6:G\u001e&\u001a\u000e\u001aHNG")).append(cTVar2.size()).toString());
            cN cNVar = null;
            if (i != 0) {
                if (cTVar.size() > 0 && cTVar2.size() > 0) {
                    if (i == ((bi[3] ^ ec) ^ ec)) {
                        cNVar = new cN(((bi[52] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                    } else if (i == ((bi[6] ^ ec) ^ ec)) {
                        cNVar = new cN(((bi[53] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                    }
                    cNVar.m173b().writeByte(cTVar.size());
                    for (int i2 = (bi[4] ^ ec) ^ ec; i2 < cTVar.size(); i2++) {
                        cNVar.m173b().writeByte(((cO) cTVar.elementAt(i2)).bi);
                    }
                    for (int i3 = (bi[4] ^ ec) ^ ec; i3 < cTVar2.size(); i3++) {
                        C0059ce c0059ce = (C0059ce) cTVar2.elementAt(i3);
                        if (c0059ce != null) {
                            cNVar.m173b().writeInt(c0059ce.hf);
                        } else {
                            cNVar.m173b().writeInt((bi[12] ^ ec) ^ ec);
                        }
                    }
                } else if (cTVar.size() > 0) {
                    C0007ag.k(Y.b("89/>-7R.<!/$#E<?+"));
                    cNVar = new cN(((bi[54] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                    for (int i4 = (bi[4] ^ ec) ^ ec; i4 < cTVar.size(); i4++) {
                        cO cOVar = (cO) cTVar.elementAt(i4);
                        if (cOVar.dW) {
                            cNVar.m173b().writeByte((bi[12] ^ ec) ^ ec);
                            cNVar.m173b().writeInt(cOVar.bi);
                        } else {
                            cNVar.m173b().writeByte(cOVar.bi);
                        }
                    }
                } else if (cTVar2.size() > 0) {
                    C0007ag.k(Y.b("\u0018\u0019\u000f\u001e\r\u0017R\u000e\u001c\u0001\u000f\u0004\u0003E\u0002\u0003\t\f\u000b\u0015H"));
                    cNVar = new cN(((bi[55] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                    for (int i5 = (bi[4] ^ ec) ^ ec; i5 < cTVar2.size(); i5++) {
                        cNVar.m173b().writeInt(((C0059ce) cTVar2.elementAt(i5)).hf);
                    }
                }
                cNVar.m173b().writeByte((byte) C0059ce.m206c().f275bU);
                if (cNVar != null) {
                    this.f161a.b(cNVar);
                }
            }
        } catch (Exception e) {
        }
    }

    public final void dP() {
        cN cNVar = new cN(((bi[104] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
        try {
            this.f161a.b(cNVar);
        } catch (Exception e) {
        } finally {
            cNVar.ib();
        }
    }

    public final void E(int i) {
        C0007ag.k(Y.b("\u001a\u0010\u001f\u0012\r\u0016\u0006O\u0005\u0014\t\u000e\u000bE\u0006\u001d\r\u0010"));
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[82] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void F(int i) {
        C0007ag.k(new StringBuffer().append(Y.b("\u0006\u0005\rG\u0001\u0001")).append(i).toString());
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[45] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeShort(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void G(int i) {
        cN cNVar = new cN(((bi[35] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
        try {
            cNVar.m173b().writeByte(i);
            this.f161a.b(cNVar);
            cNVar.ib();
        } catch (Exception e) {
        }
    }

    public final void c(String str, String str2) {
        cN cNVar = null;
        try {
            try {
                cN cNVarM85b = m85b(((bi[70] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVarM85b;
                cNVarM85b.m173b().writeUTF(str);
                cNVar.m173b().writeUTF(str2);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void q(String str) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[101] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeUTF(str);
                C0007ag.k(new StringBuffer().append(Y.b("VKP\u0000\r\u00115\n\u001c<\u0003\u0000*\u001c<\u000e\u0005\u0010NZH")).append(str).toString());
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(byte b, byte b2, short s, short s2) {
        cN cNVar = null;
        try {
            cN cNVar2 = new cN(((bi[16] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            cNVar = cNVar2;
            cNVar2.m173b().writeByte((bi[105] ^ ec) ^ ec);
            cNVar.m173b().writeByte(b);
            cNVar.m173b().writeShort(C0059ce.m206c().gV);
            cNVar.m173b().writeShort(C0059ce.m206c().gq);
            cNVar.m173b().writeByte(b2);
            cNVar.m173b().writeShort(s);
            cNVar.m173b().writeShort(s2);
            this.f161a.b(cNVar);
            cNVar.ib();
        } catch (Exception e) {
            cNVar.ib();
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(int i, int i2, int i3) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[46] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(i);
                cNVar.m173b().writeByte(i2);
                cNVar.m173b().writeByte(i3);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void r(String str) {
        C0007ag.k(new StringBuffer().append(Y.b("\u001b\u0010\u0000\u0003H67.:6&G+)3!H")).append(str).toString());
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[23] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeUTF(str);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(byte b, int i, String str) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[27] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                if (b == ((bi[6] ^ ec) ^ ec) || b == ((bi[7] ^ ec) ^ ec)) {
                    cNVar.m173b().writeShort((short) i);
                    cNVar.m173b().writeUTF(str);
                    C0007ag.k(new StringBuffer().append(Y.b(";0 #H6> /4 ZH")).append(str).toString());
                }
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void H(int i) {
        C0007ag.k(Y.b("\u000f\u0010\u001aG\u0006\u0002\u001d\f"));
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[13] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void I(int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVarM85b = m85b(((bi[72] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVarM85b;
                cNVarM85b.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void J(int i) {
        cN cNVar = null;
        try {
            try {
                C0007ag.k(Y.b("+9/)H!=!)!+"));
                cN cNVar2 = new cN(((bi[17] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(String str, byte b) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[84] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeUTF(str);
                cNVar.m173b().writeByte(b);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void c(byte b, byte b2) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[28] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                cNVar.m173b().writeByte(b2);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void K(int i) {
        cN cNVar = new cN(((bi[36] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
        try {
            cNVar.m173b().writeInt(i);
            this.f161a.b(cNVar);
            cNVar.ib();
        } catch (Exception e) {
        }
    }

    static {
        dM();
        ec = bi[106];
    }

    public final void dQ() {
        C0007ag.k(Y.b("\u001b\u0010\u0000\u0003H\b\u0013\u001fH\u001a\b\u0001\u0004\f\u001c\n"));
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[75] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVar);
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar2 = cNVar;
        } finally {
            cNVar.ib();
        }
    }

    public final void L(int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[0] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void d(byte b, byte b2) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[90] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                C0007ag.k(new StringBuffer().append(Y.b("EXCJEH_BEXCJ\u001b\u0000\u0000\u0019\u0001\u0016\u000bJEER")).append((int) b).append(Y.b("HUN")).append((int) b2).toString());
                if (b != 0) {
                    cNVar.m173b().writeByte(b2);
                }
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(int i, short s) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[80] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte((bi[100] ^ ec) ^ ec);
                cNVar.m173b().writeInt(i);
                cNVar.m173b().writeShort(s);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dR() {
        cN cNVarM85b = null;
        try {
            cNVarM85b = m85b(((bi[49] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVarM85b);
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar = cNVarM85b;
        } finally {
            cNVarM85b.ib();
        }
    }

    public final void dS() {
        C0007ag.k(Y.b("\u000e\u001c\u0000\u000e\u001b\r>\u0000\t\u0011#\u0006\u0018"));
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[77] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVar);
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar2 = cNVar;
        } finally {
            cNVar.ib();
        }
    }

    public final void M(int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVarM85b = m85b(((bi[50] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVarM85b;
                cNVarM85b.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void c(short s) {
        C0007ag.k(new StringBuffer().append(Y.b("\u000f\u0010\u001aG\u0001\b\u0013\b\rU\u0007\u0003UE")).append((int) s).toString());
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[74] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeShort(s);
                if (!C0015ao.b().i() || C0015ao.b().bs) {
                    this.f161a = C0015ao.a();
                } else {
                    this.f161a = C0015ao.b();
                }
                this.f161a.b(cNVar);
                this.f161a = C0015ao.a();
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void h(byte b) {
        cN cNVar = null;
        try {
            try {
                C0007ag.k(Y.b(".  4!*<"));
                cN cNVar2 = new cN(((bi[94] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(C0022av[] c0022avArr) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[8] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(c0022avArr.length);
                for (int i = (bi[4] ^ ec) ^ ec; i < c0022avArr.length; i++) {
                    cNVar.m173b().writeUTF(c0022avArr[i].c());
                }
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dT() {
        cN cNVarM85b = null;
        try {
            cNVarM85b = m85b(((bi[39] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            if (!C0015ao.b().i() || C0015ao.b().bs) {
                this.f161a = C0015ao.a();
            } else {
                this.f161a = C0015ao.b();
            }
            this.f161a.b(cNVarM85b);
            this.f161a = C0015ao.a();
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar = cNVarM85b;
        } finally {
            cNVarM85b.ib();
        }
    }

    public final void c(String str, int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[68] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeInt(i);
                cNVar.m173b().writeUTF(str);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void b(int i, byte b) {
        C0007ag.k(new StringBuffer().append(Y.b(":0#(< R,$4 G\u0001\u0001RRH")).append(i).append(Y.b("H\u0007\u0001\u000b\rXR")).append((int) b).toString());
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[24] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeInt(i);
                cNVar.m173b().writeByte(b);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(char c) {
        C0007ag.k(new StringBuffer().append(Y.b("\u000b\u0014\u001eG\u000b\r\u0013\u001dH\u0016SG")).append(c).toString());
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[10] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeChar(c);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(byte b, byte b2, int i) {
        C0007ag.k(Y.b("89/>-7R9;U>+)<7="));
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[65] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                cNVar.m173b().writeByte(b2);
                cNVar.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dU() {
        cN cNVarM85b = null;
        try {
            cNVarM85b = m85b(((bi[61] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            if (!C0015ao.b().i() || C0015ao.b().bs) {
                this.f161a = C0015ao.a();
            } else {
                this.f161a = C0015ao.b();
            }
            this.f161a.b(cNVarM85b);
            this.f161a = C0015ao.a();
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar = cNVarM85b;
        } finally {
            cNVarM85b.ib();
        }
    }

    public final void a(String str, String str2, String str3, String str4) throws IOException {
        C0007ag.k(new StringBuffer().append(Y.b(":\u0010\u001f\u0012\r\u0016\u0006O:\u0010\t\u000e\u001b\u0011\u0017\u001dH")).append(str).append(Y.b("H")).append(str2).append(Y.b("H")).append(str4).toString());
        try {
            cN cNVarA = a(((bi[3] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            cNVarA.m173b().writeUTF(str);
            cNVarA.m173b().writeUTF(str2);
            if (str3 != null && !str3.equals("")) {
                cNVarA.m173b().writeUTF(str3);
                cNVarA.m173b().writeUTF(Y.b("\t"));
            }
            this.f161a.b(cNVarA);
            cNVarA.ib();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final void a(int i, String str, int i2) {
        cN cNVar = null;
        try {
            try {
                C0007ag.k(Y.b("+9/)H(7<;4)\""));
                cN cNVar2 = new cN(((bi[18] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(i);
                if (i == 0) {
                    cNVar.m173b().writeUTF(str);
                }
                if (i == ((bi[6] ^ ec) ^ ec)) {
                    cNVar.m173b().writeInt(i2);
                }
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void N(int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[80] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte((bi[99] ^ ec) ^ ec);
                cNVar.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void a(byte b, cT cTVar) {
        C0007ag.k(Y.b("\u000b\u001a\u0003\u0005\u0001\u000b\u0017"));
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[2] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte((bi[3] ^ ec) ^ ec);
                cNVar.m173b().writeByte(cTVar.size());
                for (int i = (bi[4] ^ ec) ^ ec; i < cTVar.size(); i++) {
                    cNVar.m173b().writeByte(((cE) cTVar.elementAt(i)).di);
                    C0007ag.k(new StringBuffer().append(Y.b("\u000f\u0000\u0007G\u0001\u0001R")).append(((cE) cTVar.elementAt(i)).di).toString());
                }
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void O(int i) {
        C0007ag.k(Y.b("/ 'G<-3, U*&=$"));
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[85] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void P(int i) {
        C0007ag.k(new StringBuffer().append(Y.b("%0#%-7R,$4 G")).append(i).toString());
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[22] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void b(byte[] bArr) {
        cN cNVar = null;
        try {
            try {
                cNVar = new cN(((bi[97] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                for (int i = (bi[4] ^ ec) ^ ec; i < C0075cu.c.length; i++) {
                    cNVar.m173b().writeByte(bArr[i]);
                }
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(byte b, cT cTVar) {
        C0007ag.k(new StringBuffer().append(Y.b("\u001a\u0010\u001f\u0012\r\u0016\u0006O\u001a\u0010\u001d\b\u001d\u0017\u0011\nH\u0014\r\u0013\u0001\n\u001cRH")).append((int) b).toString());
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[81] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeByte(b);
                if (!C0015ao.b().i() || C0015ao.b().bs) {
                    br = (bi[3] ^ ec) ^ ec;
                    this.f161a = C0015ao.a();
                } else {
                    this.f161a = C0015ao.b();
                }
                this.f161a.b(cNVar);
                this.f161a = C0015ao.a();
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dV() {
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[43] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVar);
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar2 = cNVar;
        } finally {
            cNVar.ib();
        }
    }

    public final void a(short s, String str) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[48] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeShort(s);
                cNVar.m173b().writeUTF(str);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void Q(int i) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[63] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeInt(i);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void s(String str) {
        cN cNVar = null;
        try {
            try {
                cN cNVar2 = new cN(((bi[67] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
                cNVar = cNVar2;
                cNVar2.m173b().writeUTF(str);
                this.f161a.b(cNVar);
                cNVar.ib();
            } catch (Exception e) {
                e.printStackTrace();
                cNVar.ib();
            }
        } catch (Throwable th) {
            cNVar.ib();
            throw th;
        }
    }

    public final void dW() {
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[60] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            if (!C0015ao.b().i() || C0015ao.b().bs) {
                this.f161a = C0015ao.a();
            } else {
                this.f161a = C0015ao.b();
            }
            this.f161a.b(cNVar);
            this.f161a = C0015ao.a();
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar2 = cNVar;
        } finally {
            cNVar.ib();
        }
    }

    public final void dX() {
        cN cNVar = null;
        try {
            cNVar = new cN(((bi[57] ^ ec) ^ ec) == true ? (byte) 1 : (byte) 0);
            this.f161a.b(cNVar);
        } catch (Exception e) {
            e.printStackTrace();
            cN cNVar2 = cNVar;
        } finally {
            cNVar.ib();
        }
    }
}
