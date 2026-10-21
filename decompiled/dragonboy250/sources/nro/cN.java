package nro;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cN.class */
public final class cN {
    public ByteArrayOutputStream a;
    public byte L;
    private static int[] fo;
    public DataOutputStream b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public DataInputStream f203b;
    public static final int jK;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public ByteArrayInputStream f204a;

    public cN(byte b) {
        this.a = null;
        this.b = null;
        this.f204a = null;
        this.f203b = null;
        this.L = b;
        this.a = new ByteArrayOutputStream((fo[0] ^ jK) ^ jK);
        this.b = new DataOutputStream(this.a);
    }

    public final DataInputStream b() {
        return this.f203b;
    }

    static {
        ic();
        jK = fo[1];
    }

    public final void ib() {
        try {
            if (this.f203b != null) {
                this.f203b.close();
            }
            if (this.b != null) {
                this.b.close();
            }
        } catch (IOException e) {
        }
    }

    private static void ic() {
        fo = new int[2];
        fo[0] = (-((-21634) & 32759)) & (-129) & 12277;
        fo[1] = (-((-9382) & 30461)) & (-1025) & 574947031;
    }

    public cN() {
        this.a = null;
        this.b = null;
        this.f204a = null;
        this.f203b = null;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final DataOutputStream m173b() {
        return this.b;
    }

    public cN(byte b, byte[] bArr) {
        this.a = null;
        this.b = null;
        this.f204a = null;
        this.f203b = null;
        this.L = b;
        this.f204a = new ByteArrayInputStream(bArr);
        this.f203b = new DataInputStream(this.f204a);
    }

    public final byte[] a() {
        return this.a.toByteArray();
    }

    public final int L() {
        return this.f203b.readInt();
    }
}
