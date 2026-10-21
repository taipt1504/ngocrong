package nro;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: nro.ao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ao.class */
public final class C0015ao implements InterfaceC0044bq {
    public Thread b;
    public static C0015ao a;
    public static boolean bd;
    public byte Q;
    public int bu;
    public boolean bs;
    public boolean bf;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public DataInputStream f163a;
    public static final int ed;
    public Thread c;
    private static int[] bj;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public DataOutputStream f164a;
    public static int bg;
    public byte R;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public InterfaceC0079cy f165a;
    public Thread d;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static C0015ao f166b;
    public boolean bt;
    public int cJ;
    public long ae;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public aO f168a;
    public boolean bk = (bj[0] ^ ed) ^ ed;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final bC f162a = new bC(this);
    public byte[] h = null;

    /* JADX INFO: renamed from: ae, reason: collision with other field name */
    public String f167ae = "";
    public long ad = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(String str, int i) {
        System.out.println(new StringBuffer().append(Y.b("VK\r\b\u0006\u000b\u0017\f\u001cON")).append(str).append(Y.b("R")).append(i).toString());
        if (this.bt || this.bs || bQ.a() < this.ad) {
            return;
        }
        this.ad = bQ.a() + 50;
        if (this.bk) {
            C0012al.dS = (bj[2] ^ ed) ^ ed;
        }
        this.bf = (bj[1] ^ ed) ^ ed;
        cE();
        this.d = new Thread(new RunnableC0031bd(this, str, i));
        this.d.start();
    }

    public static C0015ao a() {
        return a;
    }

    public static bC a(C0015ao c0015ao) {
        return c0015ao.f162a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static aO m87a(C0015ao c0015ao) {
        return c0015ao.f168a;
    }

    public final void dY() {
        bC.a(this.f162a).removeAllElements();
    }

    public byte a(byte b) {
        byte[] bArr = this.h;
        byte b2 = this.R;
        this.R = (byte) (b2 + ((bj[0] ^ ed) ^ ed));
        byte b3 = (byte) ((bArr[b2] & ((bj[5] ^ ed) ^ ed)) ^ (b & ((bj[5] ^ ed) ^ ed)));
        if (this.R >= this.h.length) {
            this.R = (byte) (this.R % this.h.length);
        }
        return b3;
    }

    public static void a(C0015ao c0015ao, cN cNVar) {
        c0015ao.a(cNVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m88a(C0015ao c0015ao) {
        c0015ao.cE();
    }

    public final void dZ() {
        cE();
    }

    public synchronized void a(cN cNVar) {
        System.out.println(new StringBuffer().append(Y.b(",:N4-+6O%&)]H")).append((int) cNVar.L).toString());
        byte[] bArrA = cNVar.a();
        try {
            if (this.bf) {
                this.f164a.writeByte(a(cNVar.L));
            } else {
                this.f164a.writeByte(cNVar.L);
            }
            if (bArrA != null) {
                int length = bArrA.length;
                if (this.bf) {
                    this.f164a.writeByte(a((byte) (length >> ((bj[3] ^ ed) ^ ed))));
                    this.f164a.writeByte(a((byte) length));
                } else {
                    this.f164a.writeShort(length);
                }
                if (this.bf) {
                    for (int i = (bj[1] ^ ed) ^ ed; i < bArrA.length; i++) {
                        bArrA[i] = a(bArrA[i]);
                    }
                }
                this.f164a.write(bArrA);
                this.cJ += ((bj[4] ^ ed) ^ ed) + bArrA.length;
            } else {
                this.f164a.writeShort((bj[1] ^ ed) ^ ed);
                this.cJ += (bj[4] ^ ed) ^ ed;
            }
            this.f164a.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // nro.InterfaceC0044bq
    public final void b(cN cNVar) {
        bg += (bj[0] ^ ed) ^ ed;
        this.f162a.c(cNVar);
        System.out.println(new StringBuffer().append(Y.b(";0 #H(!(RU")).append((int) cNVar.L).toString());
    }

    public static byte a(C0015ao c0015ao, byte b) {
        byte[] bArr = c0015ao.h;
        byte b2 = c0015ao.Q;
        c0015ao.Q = (byte) (b2 + ((bj[0] ^ ed) ^ ed));
        byte b3 = (byte) ((bArr[b2] & ((bj[5] ^ ed) ^ ed)) ^ (b & ((bj[5] ^ ed) ^ ed)));
        if (c0015ao.Q >= c0015ao.h.length) {
            c0015ao.Q = (byte) (c0015ao.Q % c0015ao.h.length);
        }
        return b3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean i() {
        return (!this.bt || this.f168a == null || this.f168a.a == null || this.f163a == null) ? (bj[1] ^ ed) ^ ed : (bj[0] ^ ed) ^ ed;
    }

    public static C0015ao b() {
        return f166b;
    }

    public final void a(InterfaceC0079cy interfaceC0079cy) {
        this.f165a = interfaceC0079cy;
    }

    static {
        ea();
        a = new C0015ao();
        f166b = new C0015ao();
        ed = bj[6];
    }

    public static void a(C0015ao c0015ao, aO aOVar) {
        c0015ao.f168a = aOVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cE() {
        this.h = null;
        this.Q = ((bj[1] ^ ed) ^ ed) == true ? (byte) 1 : (byte) 0;
        this.R = ((bj[1] ^ ed) ^ ed) == true ? (byte) 1 : (byte) 0;
        try {
            this.bt = (bj[1] ^ ed) ^ ed;
            this.bs = (bj[1] ^ ed) ^ ed;
            if (this.f168a != null && this.f168a.a != null) {
                this.f168a.eE();
            }
            this.f168a = null;
            if (this.f164a != null) {
                this.f164a.close();
            }
            this.f164a = null;
            if (this.f163a != null) {
                this.f163a.close();
            }
            this.f163a = null;
            if (this.c != null) {
                this.c.interrupt();
            }
            this.c = null;
            if (this.b != null) {
                this.b.interrupt();
            }
            this.b = null;
            if (this.bk) {
                C0012al.dS = (bj[1] ^ ed) ^ ed;
            }
            System.gc();
            C0064cj.bk = (bj[1] ^ ed) ^ ed;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void ea() {
        bj = new int[7];
        bj[0] = " ".length();
        bj[1] = (93 ^ 9) & ((11 ^ 95) ^ (-1));
        bj[2] = -" ".length();
        bj[3] = 63 ^ 55;
        bj[4] = (188 ^ 150) ^ (18 ^ 61);
        bj[5] = (((((11 + 182) - (-12)) + 0) + (((109 + 103) - 200) + 241)) - ((-17997) & 18429)) + ((44 + 134) - 25) + 77;
        bj[6] = (-17244) & 574942171;
    }

    public static void a(C0015ao c0015ao, DataOutputStream dataOutputStream) {
        c0015ao.f164a = dataOutputStream;
    }
}
