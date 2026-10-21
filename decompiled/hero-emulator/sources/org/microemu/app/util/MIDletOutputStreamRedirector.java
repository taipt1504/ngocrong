package org.microemu.app.util;

import emu.bf;
import emu.cK968;
import java.io.PrintStream;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/MIDletOutputStreamRedirector.class */
public class MIDletOutputStreamRedirector extends PrintStream {
    public static final /* synthetic */ PrintStream out;
    public static /* synthetic */ Class b;
    public /* synthetic */ boolean a;
    public static final /* synthetic */ PrintStream err;
    public static /* synthetic */ Class c;
    private static short[] fD = new short[56];

    static {
        Class clsA;
        Class clsA2;
        mS_i0(fD);
        out = new MIDletOutputStreamRedirector(false);
        err = new MIDletOutputStreamRedirector(true);
        try {
            if (b == null) {
                clsA = a(mS(0, 50, 43830));
                b = clsA;
            } else {
                clsA = b;
            }
            Logger.addLogOrigin(clsA);
            try {
                if (c == null) {
                    clsA2 = a(mS(50, 6, 44844));
                    c = clsA2;
                } else {
                    clsA2 = c;
                }
                Logger.addLogOrigin(clsA2);
            } catch (Throwable lIlIIlIlIIlIlIl) {
                throw new RuntimeException(lIlIIlIlIIlIlIl);
            }
        } catch (Throwable lIlIIlIlIIlIllI) {
            throw new RuntimeException(lIlIIlIlIIlIllI);
        }
    }

    @Override // java.io.PrintStream
    public void println(double lIlIIlIllIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.println(lIlIIlIllIlIIII);
        }
    }

    @Override // java.io.PrintStream
    public void print(char lIlIIllIIIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.print(lIlIIllIIIlIlIl);
        }
    }

    @Override // java.io.PrintStream
    public void print(float lIlIIllIIIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.print(lIlIIllIIIIIIll);
        }
    }

    @Override // java.io.PrintStream
    public void print(long lIlIIlIllllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.print(lIlIIlIllllIlll);
        }
    }

    @Override // java.io.PrintStream
    public void print(double lIlIIllIIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.print(lIlIIllIIIIlIIl);
        }
    }

    @Override // java.io.PrintStream
    public void println(String lIlIIlIlIllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.flush();
        if (!this.a) {
            Logger.info(lIlIIlIlIllIIlI);
            return;
        }
        Logger.error(lIlIIlIlIllIIlI);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public MIDletOutputStreamRedirector(boolean lIlIIllIIlIIIIl) {
        super(new bf(lIlIIllIIlIIIIl));
        this.a = lIlIIllIIlIIIIl;
    }

    @Override // java.io.PrintStream
    public void println() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.println();
        }
    }

    @Override // java.io.PrintStream
    public void print(String lIlIIlIlllIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.print(lIlIIlIlllIlIll);
        }
    }

    @Override // java.io.PrintStream
    public void println(long lIlIIlIlIlllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.println(lIlIIlIlIlllllI);
        }
    }

    @Override // java.io.PrintStream
    public void println(float lIlIIlIllIIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.println(lIlIIlIllIIlIlI);
        }
    }

    @Override // java.io.PrintStream
    public void print(boolean lIlIIllIIIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.print(lIlIIllIIIllIll);
        }
    }

    @Override // java.io.PrintStream
    public void println(boolean lIlIIlIlllIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.println(lIlIIlIlllIIIlI);
        }
    }

    @Override // java.io.PrintStream
    public void print(Object lIlIIlIllllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.print(lIlIIlIllllIIIl);
        }
    }

    @Override // java.io.PrintStream, java.io.FilterOutputStream, java.io.OutputStream
    public void write(int lIlIIlIlIIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.write(lIlIIlIlIIllllI);
        }
    }

    @Override // java.io.PrintStream, java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] lIlIIlIlIlIlIlI, int lIlIIlIlIlIlIIl, int lIlIIlIlIlIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.write(lIlIIlIlIlIlIlI, lIlIIlIlIlIlIIl, lIlIIlIlIlIlIII);
        }
    }

    @Override // java.io.PrintStream
    public void print(int lIlIIlIllllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.print(lIlIIlIllllllIl);
        }
    }

    @Override // java.io.PrintStream
    public void println(int lIlIIlIllIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.println(lIlIIlIllIIIlII);
        }
    }

    @Override // java.io.PrintStream
    public void print(char[] lIlIIllIIIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.print(lIlIIllIIIIllll);
        }
    }

    public static Class a(String lIlIIlIlIIllIlI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIlIIlIlIIllIlI);
        } catch (ClassNotFoundException lIlIIlIlIIllIll) {
            throw new NoClassDefFoundError().initCause(lIlIIlIlIIllIll);
        }
    }

    @Override // java.io.PrintStream
    public void println(char[] lIlIIlIllIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.println(lIlIIlIllIlIllI);
        }
    }

    @Override // java.io.PrintStream
    public void println(Object lIlIIlIlIlllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.flush();
        if (!this.a) {
            Logger.info(lIlIIlIlIlllIII);
            return;
        }
        Logger.error(lIlIIlIlIlllIII);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // java.io.PrintStream
    public void println(char lIlIIlIllIlllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.println(lIlIIlIllIlllII);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 7738;
        sArr[1] = 25680;
        sArr[2] = -8725;
        sArr[3] = -8106;
        sArr[4] = -13227;
        sArr[5] = -1963;
        sArr[6] = 15920;
        sArr[7] = 611;
        sArr[8] = -25023;
        sArr[9] = 22772;
        sArr[10] = 2980;
        sArr[11] = 14955;
        sArr[12] = -10243;
        sArr[13] = -17898;
        sArr[14] = -24227;
        sArr[15] = 5997;
        sArr[16] = -27128;
        sArr[17] = -9088;
        sArr[18] = -14853;
        sArr[19] = 22596;
        sArr[20] = 17477;
        sArr[21] = 16487;
        sArr[22] = -12767;
        sArr[23] = 23137;
        sArr[24] = 18001;
        sArr[25] = -28415;
        sArr[26] = -13387;
        sArr[27] = -19846;
        sArr[28] = 24591;
        sArr[29] = -26105;
        sArr[30] = 364;
        sArr[31] = -26776;
        sArr[32] = -12773;
        sArr[33] = 21613;
        sArr[34] = 32267;
        sArr[35] = 12337;
        sArr[36] = 13364;
        sArr[37] = -26504;
        sArr[38] = 11793;
        sArr[39] = -1422;
        sArr[40] = 30369;
        sArr[41] = 22545;
        sArr[42] = 17285;
        sArr[43] = -9526;
        sArr[44] = 14174;
        sArr[45] = -26249;
        sArr[46] = 14908;
        sArr[47] = 14424;
        sArr[48] = -24853;
        sArr[49] = -7011;
        sArr[50] = 3571;
        sArr[51] = 14360;
        sArr[52] = -13279;
        sArr[53] = 91;
        sArr[54] = -2572;
        sArr[55] = -7593;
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
