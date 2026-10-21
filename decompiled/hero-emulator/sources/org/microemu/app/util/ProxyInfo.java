package org.microemu.app.util;

import emu.cK968;
import java.io.Serializable;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/ProxyInfo.class */
public class ProxyInfo implements Serializable {
    public /* synthetic */ String host;
    public /* synthetic */ String username;
    public /* synthetic */ Type type;
    public /* synthetic */ int port;
    public /* synthetic */ String password;
    public /* synthetic */ String id;
    public /* synthetic */ boolean enabled;
    public /* synthetic */ String name;
    public static final /* synthetic */ long serialVersionUID = 1;
    private static short[] fD = new short[7];

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/ProxyInfo$Type.class */
    public enum Type {
        HTTP,
        SOCKS5;

        private static short[] fD = new short[10];

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Type[] valuesCustom() {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return (Type[]) values().clone();
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }

        public static Type valueOf(String lIIIllIIIlIllII) {
            int i = cK968.K[0];
            if (((i * (i + 1)) & 1) == 0) {
                return (Type) Enum.valueOf(Type.class, lIIIllIIIlIllII);
            }
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }

        static {
            mS_i0(fD);
        }

        private static void mS_i0(short[] sArr) {
            sArr[0] = -2524;
            sArr[1] = -23444;
            sArr[2] = -18979;
            sArr[3] = -16288;
            sArr[4] = -25551;
            sArr[5] = 26643;
            sArr[6] = -25076;
            sArr[7] = -21939;
            sArr[8] = 7845;
            sArr[9] = -18153;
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

    public void setUsername(String lIllIIIllIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.username = lIllIIIllIIIlll;
        }
    }

    public String getPassword() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.password;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setPort(int lIllIIIllIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.port = lIllIIIllIlIIII;
        }
    }

    public String toString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.name + mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688164, ((cK968.K[4] + 520) ^ 94) - 903645450) + this.type + mS(cK968.K[14] - 586648938, cK968.K[5] - 1168746788, cK968.K[4] - 903645155) + this.host + mS(cK968.K[7] ^ 249687416, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368078830) + this.port + mS(((cK968.K[6] + 388) ^ 247) - 368122281, (-1518186690) + cK968.K[9], cK968.K[3] ^ 954795568);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public ProxyInfo(String lIllIIlIIIIIlIl, String lIllIIlIIIIIlII, Type lIllIIlIIIIIIll, String lIllIIlIIIIIIlI, int lIllIIlIIIIIIIl) {
        this.id = lIllIIlIIIIIlIl;
        this.name = lIllIIlIIIIIlII;
        this.type = lIllIIlIIIIIIll;
        this.host = lIllIIlIIIIIIlI;
        this.port = lIllIIlIIIIIIIl;
        this.enabled = ((cK968.K[11] + 249) ^ 885) - 790947334;
    }

    public boolean isEnabled() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.enabled;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Type getType() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.type;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setType(Type lIllIIIlllIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.type = lIllIIIlllIIIlI;
        }
    }

    public void setPassword(String lIllIIIlIlllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.password = lIllIIIlIlllllI;
        }
    }

    public int getPort() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.port;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public ProxyInfo() {
    }

    public void setId(String lIllIIIllllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.id = lIllIIIllllIlII;
        }
    }

    public void setEnabled(boolean lIllIIIlIllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.enabled = lIllIIIlIllIlIl;
        }
    }

    public String getUsername() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.username;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String getHost() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.host;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String getName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.name;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setHost(String lIllIIIllIllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.host = lIllIIIllIllIIl;
        }
    }

    public void setName(String lIllIIIlllIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.name = lIllIIIlllIlIIl;
        }
    }

    static {
        mS_i0(fD);
    }

    public String getId() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.id;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -6620;
        sArr[1] = 13418;
        sArr[2] = -29240;
        sArr[3] = 24639;
        sArr[4] = 17494;
        sArr[5] = -30710;
        sArr[6] = 26108;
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
