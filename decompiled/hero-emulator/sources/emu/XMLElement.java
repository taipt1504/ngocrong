package emu;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Vector;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/XMLElement.class */
public class XMLElement {
    public /* synthetic */ Reader i;
    public /* synthetic */ String d;
    public /* synthetic */ char h;
    public /* synthetic */ Hashtable a;
    public /* synthetic */ String c;
    public /* synthetic */ boolean g;
    public /* synthetic */ int j;
    public /* synthetic */ Vector b;
    public /* synthetic */ boolean f;
    public /* synthetic */ Hashtable e;
    private static short[] fD = new short[179];

    public String toString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            ByteArrayOutputStream lIlIlIIlIIllII = new ByteArrayOutputStream();
            OutputStreamWriter lIlIlIIlIIlIll = new OutputStreamWriter(lIlIlIIlIIllII);
            a(lIlIlIIlIIlIll);
            lIlIlIIlIIlIll.flush();
            return new String(lIlIlIIlIIllII.toByteArray());
        } catch (IOException e) {
            return super.toString();
        }
    }

    public void d(StringBuffer lIlIIllllIlllI) throws IOException {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        do {
            char cD = d();
            if (cD == ((cK968.K[11] + 249) ^ 885) - 790947275) {
                char cD2 = d();
                if (cD2 != (cK968.K[4] ^ 903688135)) {
                    this.h = cD2;
                    return;
                }
                e(lIlIIllllIlllI);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (cD == ((cK968.K[4] + 520) ^ 94) - 903688586) {
                f(lIlIIllllIlllI);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                lIlIIllllIlllI.append(cD);
            }
            i = cK968.K[1];
        } while (((i * (i + 1)) & 1) == 0);
        throw null;
    }

    /* JADX WARN: Switch 'out' block B:8:0x0013 for B:9:0x0019 already processed. Defaulting to fallback option. */
    public char b() throws IOException {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        do {
            char cD = d();
            switch (cD) {
                case '\t':
                case '\n':
                case '\r':
                case ' ':
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                    i = cK968.K[1];
                    break;
                default:
                    return cD;
            }
        } while (((i * (i + 1)) & 1) == 0);
        throw null;
    }

    public XMLParseException e() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        return new XMLParseException(this.c, this.j, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688184, ((cK968.K[4] + 520) ^ 94) - 903644918));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[LOOP:1: B:16:0x0049->B:52:?, LOOP_END, SYNTHETIC] */
    public final XMLElement a(String lIlIlIllllIlII, Map lIlIlIllllIIlI) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Enumeration lIlIlIllllIIII = this.b.elements();
        while (lIlIlIllllIIII.hasMoreElements()) {
            XMLElement xMLElement = (XMLElement) lIlIlIllllIIII.nextElement();
            if (xMLElement.c.equals(lIlIlIllllIlII)) {
                for (Map.Entry entry : lIlIlIllllIIlI.entrySet()) {
                    String lIlIlIllllllII = (String) entry.getKey();
                    String strD = xMLElement.d(lIlIlIllllllII, (String) null);
                    if (entry.getValue() == null) {
                        if (strD != null) {
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        i = cK968.K[1];
                        if (((i * (i + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        if (!entry.getValue().equals(strD)) {
                            int i4 = cK968.K[1];
                            if (((i4 * (i4 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        i = cK968.K[1];
                        if (((i * (i + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
                return xMLElement;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean, int] */
    public XMLElement(boolean lIlIlllIIIIllI, boolean lIlIlllIIIIlIl) {
        this(new Hashtable(), ((cK968.K[11] + 249) ^ 885) - 790947334, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903688624);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean, int] */
    public XMLElement() {
        this(new Hashtable(), ((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903688623);
    }

    public char b(StringBuffer lIlIlIIIIIIIll) throws IOException {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        do {
            char lIlIlIIIIIIlIl = d();
            switch (lIlIlIIIIIIlIl) {
                case '\t':
                case '\n':
                case ' ':
                    lIlIlIIIIIIIll.append(lIlIlIIIIIIlIl);
                    break;
                case '\r':
                    break;
                default:
                    return lIlIlIIIIIIlIl;
            }
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            i = cK968.K[1];
        } while (((i * (i + 1)) & 1) == 0);
        throw null;
    }

    public final String d(String lIlIlIlIIlIlII, String lIlIlIlIIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (String) b(lIlIlIlIIlIlII, (Object) lIlIlIlIIlIIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final void a(XMLElement lIlIllIllIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b.addElement(lIlIllIllIIlIl);
        }
    }

    public final String c(String lIlIlIlIlllIlI, String lIlIlIlIllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement xMLElementB = b(lIlIlIlIlllIlI);
        if (xMLElementB == null) {
            return lIlIlIlIllIlIl;
        }
        String lIlIlIlIlllIlI2 = xMLElementB.d;
        if (lIlIlIlIlllIlI2 == null || lIlIlIlIlllIlI2.length() == 0) {
            return lIlIlIlIllIlIl;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return lIlIlIlIlllIlI2;
    }

    static {
        mS_i0(fD);
    }

    public final void a(Writer lIlIlIIlIIIIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            b(lIlIlIIlIIIIlI, ((cK968.K[11] + 249) ^ 885) - 790947335);
        }
    }

    public void c(XMLElement lIlIIlIlllIIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        StringBuffer lIlIIlIlllIIIl = new StringBuffer();
        a(lIlIIlIlllIIIl);
        String string = lIlIIlIlllIIIl.toString();
        lIlIIlIlllIIlI.c = string;
        char lIlIIlIllIllll = b();
        while (lIlIIlIllIllll != ((cK968.K[11] + 249) ^ 885) - 790947273 && lIlIIlIllIllll != (cK968.K[4] ^ 903688137)) {
            lIlIIlIlllIIIl.setLength(((cK968.K[4] + 520) ^ 94) - 903688624);
            this.h = lIlIIlIllIllll;
            a(lIlIIlIlllIIIl);
            String string2 = lIlIIlIlllIIIl.toString();
            if (b() != cK968.K[14] - 586648879) {
                throw g(mS(cK968.K[5] - 1168746761, cK968.K[4] - 903688165, cK968.K[7] ^ 249643412));
            }
            this.h = b();
            lIlIIlIlllIIIl.setLength(((cK968.K[12] ^ 401) + 864) ^ 1055414159);
            c(lIlIIlIlllIIIl);
            lIlIIlIlllIIlI.a(string2, lIlIIlIlllIIIl);
            lIlIIlIllIllll = b();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (lIlIIlIllIllll == ((cK968.K[6] + 244) ^ 242) - 368121867) {
            if (d() != ((cK968.K[6] + 388) ^ 247) - 368122225) {
                throw g(mS((-1518186660) + cK968.K[9], cK968.K[3] ^ 954838592, cK968.K[13] - 570419729));
            }
            return;
        }
        lIlIIlIlllIIIl.setLength(((cK968.K[2] + 714) ^ 165) - 1318589271);
        char cB = b(lIlIIlIlllIIIl);
        char lIlIIlIllIllll2 = cB;
        if (cB != (cK968.K[12] ^ 1055413634)) {
            this.h = lIlIIlIllIllll2;
            d(lIlIIlIlllIIIl);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            while (true) {
                char cD = d();
                lIlIIlIllIllll2 = cD;
                if (cD != cK968.K[9] - 1518186658) {
                    lIlIIlIlllIIIl.setLength(((cK968.K[9] ^ 808) + 936) ^ 1518188435);
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
                if (e(lIlIIlIlllIIIl)) {
                    d(lIlIIlIlllIIIl);
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
                char cB2 = b(lIlIIlIlllIIIl);
                lIlIIlIllIllll2 = cB2;
                if (cB2 != ((cK968.K[0] + 194) ^ 441) - 1240755497) {
                    this.h = lIlIIlIllIllll2;
                    d(lIlIIlIlllIIIl);
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
            }
        }
        if (lIlIIlIlllIIIl.length() != 0) {
            if (this.g) {
                lIlIIlIlllIIlI.d = lIlIIlIlllIIIl.toString().trim();
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                lIlIIlIlllIIlI.d = lIlIIlIlllIIIl.toString();
            }
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            while (lIlIIlIllIllll2 != (-570463728) + cK968.K[13]) {
                if (lIlIIlIllIllll2 != (cK968.K[6] ^ 368121845)) {
                    this.h = lIlIIlIllIllll2;
                    XMLElement xMLElementA = a();
                    c(xMLElementA);
                    lIlIIlIlllIIlI.a(xMLElementA);
                } else {
                    if (d() != (((cK968.K[15] ^ 262) + 4) ^ 503729690)) {
                        throw g(mS(((cK968.K[7] ^ 553) + 602) ^ 249688462, ((cK968.K[15] ^ 799) + 720) ^ 503729896, ((cK968.K[10] ^ 391) + 502) ^ 221344715));
                    }
                    if (d() != (((cK968.K[5] ^ 574) + 734) ^ 1168747994)) {
                        throw g(mS(cK968.K[7] ^ 249687389, ((cK968.K[7] + 201) ^ 595) - 249687043, cK968.K[13] - 570419369));
                    }
                    c();
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                if (b() != ((cK968.K[2] + 110) ^ 745) - 1318589251) {
                    throw g(mS(((cK968.K[7] ^ 748) + 697) ^ 249688696, cK968.K[3] ^ 954838592, ((cK968.K[2] + 230) ^ 977) - 1318543890));
                }
                lIlIIlIllIllll2 = d();
                int i10 = cK968.K[1];
                if (((i10 * (i10 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            this.h = lIlIIlIllIllll2;
        }
        if (d() != ((cK968.K[7] + 871) ^ 141) - 249688122) {
            throw g(mS(((cK968.K[10] ^ 984) + 912) ^ 221372955, (-1168746790) + cK968.K[5], cK968.K[9] - 1518141649));
        }
        char lIlIIlIlllIlII = b();
        this.h = lIlIIlIlllIlII;
        if (!f(string)) {
            throw g(string);
        }
        if (b() != (((cK968.K[5] ^ 598) + 452) ^ 1168747787)) {
            throw g(mS(cK968.K[12] ^ 1055413665, cK968.K[9] ^ 1518186690, ((cK968.K[5] ^ 247) + 229) ^ 1168705211));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v54, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v56, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v78, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v87, types: [char, int] */
    public boolean e(StringBuffer stringBuffer) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        char cD = d();
        if (cD != ((cK968.K[11] + 249) ^ 885) - 790947244) {
            this.h = cD;
            a(cK968.K[4] ^ 903688166);
            return ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        if (!f(mS(cK968.K[14] - 586648888, cK968.K[5] - 1168746785, cK968.K[4] - 903643248))) {
            a(cK968.K[7] ^ 249687420);
            return ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
        }
        while (true) {
            int i2 = ((cK968.K[6] + 244) ^ 242) - 368121914;
            while (i2 < ((cK968.K[6] + 388) ^ 247) - 368122284) {
                char cD2 = d();
                switch (cD2) {
                    case '>':
                        if (i2 >= (-1518186689) + cK968.K[9]) {
                            i2 = cK968.K[3] ^ 954838594;
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            int i4 = cK968.K[13] - 570463775;
                            while (i4 < i2) {
                                stringBuffer.append((char) (((cK968.K[2] + 714) ^ 165) - 1318589178));
                                i4++;
                                int i5 = cK968.K[1];
                                if (((i5 * (i5 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                            i2 = cK968.K[12] ^ 1055413694;
                            stringBuffer.append((char) (cK968.K[9] - 1518186629));
                            int i6 = cK968.K[1];
                            if (((i6 * (i6 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    case ']':
                        if (i2 >= (((cK968.K[9] ^ 808) + 936) ^ 1518188433)) {
                            stringBuffer.append((char) (((cK968.K[0] + 194) ^ 441) - 1240755464));
                            stringBuffer.append((char) ((-570463682) + cK968.K[13]));
                            int i7 = cK968.K[1];
                            if (((i7 * (i7 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            i2++;
                            int i8 = cK968.K[1];
                            if (((i8 * (i8 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        break;
                    default:
                        int i9 = cK968.K[6] ^ 368121812;
                        while (i9 < i2) {
                            stringBuffer.append((((cK968.K[15] ^ 262) + 4) ^ 503729770) == true ? (char) 1 : (char) 0);
                            i9++;
                            int i10 = cK968.K[1];
                            if (((i10 * (i10 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        stringBuffer.append(cD2);
                        int i11 = cK968.K[1];
                        if (((i11 * (i11 + 1)) & 1) != 0) {
                            throw null;
                        }
                        continue;
                }
                int i12 = cK968.K[1];
                if (((i12 * (i12 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            return ((cK968.K[7] ^ 553) + 602) ^ 249688495;
        }
    }

    public final XMLElement b(String lIlIllIIIllIlI, String lIlIllIIIllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Enumeration lIlIllIIIllIII = this.b.elements();
        while (lIlIllIIIllIII.hasMoreElements()) {
            XMLElement xMLElement = (XMLElement) lIlIllIIIllIII.nextElement();
            String lIlIllIIIlIIII = xMLElement.d(mS(((cK968.K[11] + 249) ^ 885) - 790947277, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903647618), (String) null);
            if (xMLElement.c.equals(lIlIllIIIllIlI) && (lIlIllIIIllIIl == lIlIllIIIlIIII || lIlIllIIIllIIl.equals(lIlIllIIIlIIII))) {
                return xMLElement;
            }
        }
        return null;
    }

    public final int b(String lIlIlIlIIIlIII, int lIlIlIlIIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.f) {
            lIlIlIlIIIlIII = lIlIlIlIIIlIII.toUpperCase();
        }
        String lIlIlIlIIIIllI = (String) this.a.get(lIlIlIlIIIlIII);
        if (lIlIlIlIIIIllI == null) {
            return lIlIlIlIIIIlll;
        }
        try {
            return Integer.parseInt(lIlIlIlIIIIllI);
        } catch (NumberFormatException e) {
            throw e(lIlIlIlIIIlIII, lIlIlIlIIIIllI);
        }
    }

    public final void a(String lIlIllIlIIlIIl, Object lIlIllIlIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.f) {
            lIlIllIlIIlIIl = lIlIllIlIIlIIl.toUpperCase();
        }
        this.a.put(lIlIllIlIIlIIl, lIlIllIlIIlIII.toString());
    }

    public void c() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlIIlllIlIlll = ((cK968.K[11] + 249) ^ 885) - 790947333;
        while (lIlIIlllIlIlll > 0) {
            if (d() == (cK968.K[4] ^ 903688139)) {
                lIlIIlllIlIlll--;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                lIlIIlllIlIlll = ((cK968.K[4] + 520) ^ 94) - 903688622;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (d() != cK968.K[14] - 586648878) {
            throw g(mS(cK968.K[5] - 1168746760, cK968.K[4] - 903688165, cK968.K[7] ^ 249643379));
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [char, int] */
    public final void a(Reader lIlIlIIllIIIll, int i) throws IOException {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.h = ((cK968.K[11] + 249) ^ 885) - 790947335;
        this.i = lIlIlIIllIIIll;
        this.j = cK968.K[4] ^ 903688167;
        while (b() == ((cK968.K[4] + 520) ^ 94) - 903688564) {
            char cD = d();
            if (cD != cK968.K[14] - 586648907 && cD != cK968.K[5] - 1168746728) {
                this.h = cD;
                c(this);
                return;
            } else {
                a(cK968.K[4] - 903688166);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        throw g(mS(cK968.K[7] ^ 249687375, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368076909));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(String lIlIlIIlllIlll, boolean lIlIlIIlllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String strMS = mS(((cK968.K[11] + 249) ^ 885) - 790947273, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903647195);
        String strMS2 = mS(cK968.K[14] - 586648873, cK968.K[5] - 1168746787, cK968.K[4] - 903646827);
        String lIlIlIIlllIIlI = lIlIlIIlllIlll;
        if (this.f) {
            lIlIlIIlllIIlI = lIlIlIIlllIlll.toUpperCase();
        }
        Object lIlIlIIlllIIIl = this.a.get(lIlIlIIlllIIlI);
        if (lIlIlIIlllIIIl == null) {
            return lIlIlIIlllIllI;
        }
        if (lIlIlIIlllIIIl.equals(strMS2)) {
            return cK968.K[7] ^ 249687420;
        }
        if (lIlIlIIlllIIIl.equals(strMS)) {
            return ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
        }
        throw e(lIlIlIIlllIIlI, (String) lIlIlIIlllIIIl);
    }

    public static void a(Writer lIlIlIIIIlllIl, String lIlIlIIIIlllII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlIlIIIIllllI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIlIlIIIIllllI < lIlIlIIIIlllII.length()) {
            int lIlIlIIIIllIII = lIlIlIIIIlllII.charAt(lIlIlIIIIllllI);
            switch (lIlIlIIIIllIII) {
                case 34:
                    lIlIlIIIIlllIl.write(cK968.K[4] ^ 903688128);
                    lIlIlIIIIlllIl.write(((cK968.K[4] + 520) ^ 94) - 903688511);
                    lIlIlIIIIlllIl.write(cK968.K[14] - 586648823);
                    lIlIlIIIIlllIl.write(cK968.K[5] - 1168746680);
                    lIlIlIIIIlllIl.write(cK968.K[4] - 903688050);
                    lIlIlIIIIlllIl.write(cK968.K[7] ^ 249687366);
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 38:
                    lIlIlIIIIlllIl.write(((cK968.K[12] ^ 401) + 864) ^ 1055414185);
                    lIlIlIIIIlllIl.write(((cK968.K[6] + 244) ^ 242) - 368121817);
                    lIlIlIIIIlllIl.write(((cK968.K[6] + 388) ^ 247) - 368122178);
                    lIlIlIIIIlllIl.write((-1518186579) + cK968.K[9]);
                    lIlIlIIIIlllIl.write(cK968.K[3] ^ 954838650);
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 39:
                    lIlIlIIIIlllIl.write(cK968.K[13] - 570463737);
                    lIlIlIIIIlllIl.write(((cK968.K[2] + 714) ^ 165) - 1318589174);
                    lIlIlIIIIlllIl.write(cK968.K[12] ^ 1055413710);
                    lIlIlIIIIlllIl.write(cK968.K[9] - 1518186580);
                    lIlIlIIIIlllIl.write(((cK968.K[9] ^ 808) + 936) ^ 1518188512);
                    lIlIlIIIIlllIl.write(((cK968.K[0] + 194) ^ 441) - 1240755498);
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 60:
                    lIlIlIIIIlllIl.write((-570463737) + cK968.K[13]);
                    lIlIlIIIIlllIl.write(cK968.K[6] ^ 368121784);
                    lIlIlIIIIlllIl.write(((cK968.K[15] ^ 262) + 4) ^ 503729731);
                    lIlIlIIIIlllIl.write(((cK968.K[7] ^ 553) + 602) ^ 249688469);
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 62:
                    lIlIlIIIIlllIl.write(((cK968.K[15] ^ 799) + 720) ^ 503729884);
                    lIlIlIIIIlllIl.write(((cK968.K[10] ^ 391) + 502) ^ 221372122);
                    lIlIlIIIIlllIl.write(((cK968.K[5] ^ 574) + 734) ^ 1168747907);
                    lIlIlIIIIlllIl.write(cK968.K[7] ^ 249687366);
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                default:
                    if (lIlIlIIIIllIII < ((cK968.K[7] + 201) ^ 595) - 249687029 || lIlIlIIIIllIII > cK968.K[13] - 570463649) {
                        lIlIlIIIIlllIl.write(((cK968.K[2] + 110) ^ 745) - 1318589273);
                        lIlIlIIIIlllIl.write(((cK968.K[7] ^ 748) + 697) ^ 249688681);
                        lIlIlIIIIlllIl.write(cK968.K[3] ^ 954838585);
                        lIlIlIIIIlllIl.write(Integer.toString(lIlIlIIIIllIII, ((cK968.K[2] + 230) ^ 977) - 1318588879));
                        lIlIlIIIIlllIl.write(((cK968.K[7] + 871) ^ 141) - 249688110);
                    } else {
                        lIlIlIIIIlllIl.write(lIlIlIIIIllIII);
                        int i7 = cK968.K[1];
                        if (((i7 * (i7 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    break;
            }
            lIlIlIIIIllllI++;
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public final int a(String lIlIlIllIlIIlI, int lIlIlIllIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIlIlIllIlIIII = b(lIlIlIllIlIIlI);
        if (lIlIlIllIlIIII == null) {
            return lIlIlIllIlIIIl;
        }
        try {
            return Integer.parseInt(lIlIlIllIlIIII.d);
        } catch (NumberFormatException e) {
            return lIlIlIllIlIIIl;
        }
    }

    public void a(int lIlIIlllIIllII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlIIlllIIlIll = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int i2 = cK968.K[4] ^ 903688166;
        if (lIlIIlllIIllII == 0) {
            char lIlIIlllIIllll = d();
            if (lIlIIlllIIllll == ((cK968.K[4] + 520) ^ 94) - 903688533) {
                lIlIIlllIIllII++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIlIIlllIIllll == cK968.K[14] - 586648895) {
                char lIlIIlllIIllll2 = d();
                if (lIlIIlllIIllll2 == cK968.K[5] - 1168746700) {
                    lIlIIlllIIllII++;
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (lIlIIlllIIllll2 == cK968.K[4] - 903688073) {
                    lIlIIlllIIllII--;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (lIlIIlllIIllll2 == (cK968.K[7] ^ 249687376)) {
                    c();
                    return;
                }
            }
        }
        while (lIlIIlllIIlIll > 0) {
            char lIlIIlllIIlllI = d();
            if (i2 == 0) {
                if (lIlIIlllIIlllI == (((cK968.K[12] ^ 401) + 864) ^ 1055414189) || lIlIIlllIIlllI == ((cK968.K[6] + 244) ^ 242) - 368121875) {
                    i2 = lIlIIlllIIlllI;
                } else if (lIlIIlllIIllII <= 0) {
                    if (lIlIIlllIIlllI == ((cK968.K[6] + 388) ^ 247) - 368122227) {
                        lIlIIlllIIlIll++;
                        int i6 = cK968.K[1];
                        if (((i6 * (i6 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (lIlIIlllIIlllI == (-1518186629) + cK968.K[9]) {
                        lIlIIlllIIlIll--;
                        int i7 = cK968.K[1];
                        if (((i7 * (i7 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
                if (lIlIIlllIIlllI == (cK968.K[3] ^ 954838554)) {
                    lIlIIlllIIllII++;
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (lIlIIlllIIlllI == cK968.K[13] - 570463682) {
                    lIlIIlllIIllII--;
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    continue;
                }
            } else if (lIlIIlllIIlllI == i2) {
                i2 = ((cK968.K[2] + 714) ^ 165) - 1318589271;
                int i10 = cK968.K[1];
                if (((i10 * (i10 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                continue;
            }
        }
    }

    public XMLParseException e(String lIlIIlIIlllIIl, String lIlIIlIIlllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        return new XMLParseException(this.c, this.j, mS(((cK968.K[11] + 249) ^ 885) - 790947264, cK968.K[4] ^ 903688173, ((cK968.K[4] + 520) ^ 94) - 903646748) + lIlIIlIIlllIIl + mS(cK968.K[14] - 586648858, cK968.K[5] - 1168746756, cK968.K[4] - 903645427) + lIlIIlIIlllIII + mS(cK968.K[7] ^ 249687304, ((cK968.K[12] ^ 401) + 864) ^ 1055414157, ((cK968.K[6] + 244) ^ 242) - 368074411));
    }

    public final Object b(String lIlIlIlIlIlllI, Object lIlIlIlIlIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.f) {
            lIlIlIlIlIlllI = lIlIlIlIlIlllI.toUpperCase();
        }
        Object obj = this.a.get(lIlIlIlIlIlllI);
        Object lIlIlIlIlIllII = obj;
        if (obj == null) {
            lIlIlIlIlIllII = lIlIlIlIlIllIl;
        }
        return lIlIlIlIlIllII;
    }

    public void c(StringBuffer lIlIIllllllIIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        char lIlIIllllllIII = d();
        if (lIlIIllllllIII != ((cK968.K[11] + 249) ^ 885) - 790947296 && lIlIIllllllIII != (cK968.K[4] ^ 903688132)) {
            throw g(mS(((cK968.K[4] + 520) ^ 94) - 903688505, cK968.K[14] - 586648934, cK968.K[5] - 1168699394));
        }
        while (true) {
            char cD = d();
            if (cD == lIlIIllllllIII) {
                return;
            }
            if (cD == cK968.K[4] - 903688128) {
                f(lIlIIllllllIIl);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                lIlIIllllllIIl.append(cD);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }

    public XMLElement(Hashtable lIlIllIlllIllI, boolean lIlIllIlllIlIl, boolean lIlIllIlllIlII, boolean lIlIllIllIllIl) {
        this.g = lIlIllIlllIlIl;
        this.f = lIlIllIllIllIl;
        this.c = null;
        this.d = "";
        this.a = new Hashtable();
        this.b = new Vector();
        this.e = lIlIllIlllIllI;
        Enumeration lIlIllIlllIIlI = this.e.keys();
        while (lIlIllIlllIIlI.hasMoreElements()) {
            Object objNextElement = lIlIllIlllIIlI.nextElement();
            Object obj = this.e.get(objNextElement);
            if (obj instanceof String) {
                char[] lIlIllIllllIlI = ((String) obj).toCharArray();
                this.e.put(objNextElement, lIlIllIllllIlI);
            }
        }
        if (lIlIllIlllIlII) {
            Hashtable hashtable = this.e;
            String strMS = mS(((cK968.K[11] + 249) ^ 885) - 790947210, cK968.K[4] ^ 903688165, ((cK968.K[4] + 520) ^ 94) - 903640806);
            char[] cArr = new char[cK968.K[14] - 586648939];
            cArr[cK968.K[5] - 1168746791] = cK968.K[4] - 12224;
            hashtable.put(strMS, cArr);
            Hashtable hashtable2 = this.e;
            String strMS2 = mS(cK968.K[7] ^ 249687549, ((cK968.K[12] ^ 401) + 864) ^ 1055414155, ((cK968.K[6] + 244) ^ 242) - 368074222);
            char[] cArr2 = new char[((cK968.K[6] + 388) ^ 247) - 368122286];
            cArr2[(-1518186691) + cK968.K[9]] = cK968.K[3] ^ 44643;
            hashtable2.put(strMS2, cArr2);
            Hashtable hashtable3 = this.e;
            String strMS3 = mS(cK968.K[13] - 570463643, ((cK968.K[2] + 714) ^ 165) - 1318589267, cK968.K[12] ^ 1055452766);
            char[] cArr3 = new char[cK968.K[9] - 1518186690];
            cArr3[((cK968.K[9] ^ 808) + 936) ^ 1518188435] = ((cK968.K[0] + 194) ^ 441) - 27966;
            hashtable3.put(strMS3, cArr3);
            Hashtable hashtable4 = this.e;
            String strMS4 = mS((-570463639) + cK968.K[13], cK968.K[6] ^ 368121814, ((cK968.K[15] ^ 262) + 4) ^ 503772537);
            char[] cArr4 = new char[((cK968.K[7] ^ 553) + 602) ^ 249688495];
            cArr4[((cK968.K[15] ^ 799) + 720) ^ 503729914] = ((cK968.K[10] ^ 391) + 502) ^ 56961;
            hashtable4.put(strMS4, cArr4);
            Hashtable hashtable5 = this.e;
            String strMS5 = mS(((cK968.K[5] ^ 574) + 734) ^ 1168747901, cK968.K[7] ^ 249687423, ((cK968.K[7] + 201) ^ 595) - 249638781);
            char[] cArr5 = new char[cK968.K[13] - 570463774];
            cArr5[((cK968.K[2] + 110) ^ 745) - 1318589311] = ((cK968.K[7] ^ 748) + 697) ^ 62068;
            hashtable5.put(strMS5, cArr5);
        }
    }

    public final Map a(String[] lIlIlIlIIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        HashMap lIlIlIlIIllllI = new HashMap();
        int lIlIlIlIlIIIIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIlIlIlIlIIIIl < lIlIlIlIIlllll.length) {
            String lIlIlIlIlIIIlI = lIlIlIlIIlllll[lIlIlIlIlIIIIl];
            lIlIlIlIIllllI.put(lIlIlIlIlIIIlI, d(lIlIlIlIlIIIlI, (String) null));
            lIlIlIlIlIIIIl++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lIlIlIlIIllllI;
    }

    public static void a(Writer lIlIlIIIlllIll, int lIlIlIIIlllIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlIlIIIllllII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIlIlIIIllllII < lIlIlIIIlllIlI) {
            lIlIlIIIlllIll.write(cK968.K[4] ^ 903688175);
            lIlIlIIIllllII++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public final int d(String lIlIllIIlIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlIllIIlIlIIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        Enumeration lIlIllIIlIlIII = this.b.elements();
        while (lIlIllIIlIlIII.hasMoreElements()) {
            if (((XMLElement) lIlIllIIlIlIII.nextElement()).c.equals(lIlIllIIlIlIlI)) {
                lIlIllIIlIlIIl++;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        return lIlIllIIlIlIIl;
    }

    public final XMLElement a(String lIlIllIlIlIlII, String lIlIllIlIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIlIllIlIlIIlI = a(lIlIllIlIlIlII);
        lIlIllIlIlIIlI.d = lIlIllIlIlIIll;
        return lIlIllIlIlIIlI;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v17, types: [char, int] */
    public char d() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.h != 0) {
            char c = this.h;
            this.h = ((cK968.K[11] + 249) ^ 885) - 790947335;
            return c;
        }
        int i2 = this.i.read();
        if (i2 < 0) {
            throw e();
        }
        if (i2 != (cK968.K[4] ^ 903688172)) {
            return (char) i2;
        }
        this.j += ((cK968.K[4] + 520) ^ 94) - 903688623;
        return cK968.K[14] - 586648930;
    }

    public final void e(String lIlIlIIlIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.f) {
            lIlIlIIlIlIlIl = lIlIlIIlIlIlIl.toUpperCase();
        }
        this.a.remove(lIlIlIIlIlIlIl);
    }

    public void b(Writer lIlIlIIIlIlIll, int lIlIlIIIlIlIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c == null) {
            a(lIlIlIIIlIlIll, this.d);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        a(lIlIlIIIlIlIll, lIlIlIIIlIlIlI);
        lIlIlIIIlIlIll.write(((cK968.K[11] + 249) ^ 885) - 790947275);
        lIlIlIIIlIlIll.write(this.c);
        if (!this.a.isEmpty()) {
            Enumeration enumerationKeys = this.a.keys();
            while (enumerationKeys.hasMoreElements()) {
                lIlIlIIIlIlIll.write(cK968.K[4] ^ 903688134);
                String lIlIlIIIllIIII = (String) enumerationKeys.nextElement();
                String lIlIlIIIlIllll = (String) this.a.get(lIlIlIIIllIIII);
                lIlIlIIIlIlIll.write(lIlIlIIIllIIII);
                lIlIlIIIlIlIll.write(((cK968.K[4] + 520) ^ 94) - 903688563);
                lIlIlIIIlIlIll.write(cK968.K[14] - 586648906);
                a(lIlIlIIIlIlIll, lIlIlIIIlIllll);
                lIlIlIIIlIlIll.write(cK968.K[5] - 1168746757);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (this.d != null && this.d.length() > 0) {
            lIlIlIIIlIlIll.write(cK968.K[4] - 903688104);
            a(lIlIlIIIlIlIll, this.d);
            lIlIlIIIlIlIll.write(cK968.K[7] ^ 249687361);
            lIlIlIIIlIlIll.write(((cK968.K[12] ^ 401) + 864) ^ 1055414176);
            lIlIlIIIlIlIll.write(this.c);
            lIlIlIIIlIlIll.write(((cK968.K[6] + 244) ^ 242) - 368121852);
            lIlIlIIIlIlIll.write(((cK968.K[6] + 388) ^ 247) - 368122277);
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (this.b.isEmpty()) {
            lIlIlIIIlIlIll.write((-1518186644) + cK968.K[9]);
            lIlIlIIIlIlIll.write(cK968.K[3] ^ 954838655);
            lIlIlIIIlIlIll.write(cK968.K[13] - 570463765);
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        lIlIlIIIlIlIll.write(((cK968.K[2] + 714) ^ 165) - 1318589209);
        lIlIlIIIlIlIll.write(cK968.K[12] ^ 1055413684);
        Enumeration lIlIlIIIlIllIl = this.b.elements();
        while (lIlIlIIIlIllIl.hasMoreElements()) {
            ((XMLElement) lIlIlIIIlIllIl.nextElement()).b(lIlIlIIIlIlIll, lIlIlIIIlIlIlI + (cK968.K[9] - 1518186690));
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        }
        a(lIlIlIIIlIlIll, lIlIlIIIlIlIlI);
        lIlIlIIIlIlIll.write(((cK968.K[9] ^ 808) + 936) ^ 1518188463);
        lIlIlIIIlIlIll.write(((cK968.K[0] + 194) ^ 441) - 1240755510);
        lIlIlIIIlIlIll.write(this.c);
        lIlIlIIIlIlIll.write((-570463713) + cK968.K[13]);
        lIlIlIIIlIlIll.write(cK968.K[6] ^ 368121822);
    }

    public final XMLElement c(String lIlIllIIllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement xMLElementB = b(lIlIllIIllIlII);
        XMLElement lIlIllIIllIIll = xMLElementB;
        if (xMLElementB == null) {
            lIlIllIIllIIll = a(lIlIllIIllIlII);
        }
        return lIlIllIIllIIll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    public boolean f(String lIlIIllIlllllI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int length = lIlIIllIlllllI.length();
        int lIlIIlllIIIIII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIlIIlllIIIIII < length) {
            if (d() != lIlIIllIlllllI.charAt(lIlIIlllIIIIII)) {
                return cK968.K[4] ^ 903688166;
            }
            lIlIIlllIIIIII++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return ((cK968.K[4] + 520) ^ 94) - 903688623;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    public XMLElement a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new XMLElement(this.e, this.g, ((cK968.K[11] + 249) ^ 885) - 790947335, this.f);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final XMLElement b(String lIlIllIIllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Enumeration lIlIllIIlllllI = this.b.elements();
        while (lIlIllIIlllllI.hasMoreElements()) {
            XMLElement xMLElement = (XMLElement) lIlIllIIlllllI.nextElement();
            if (xMLElement.c.equals(lIlIllIIllllll)) {
                return xMLElement;
            }
        }
        return null;
    }

    public void f(StringBuffer lIlIIlIlIIIlll) throws IOException {
        char lIlIIlIlIIIlIl;
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        StringBuffer lIlIIlIlIIIllI = new StringBuffer();
        do {
            char cD = d();
            if (cD == ((cK968.K[11] + 249) ^ 885) - 790947276) {
                String lIlIIlIlIIIlII = lIlIIlIlIIIllI.toString();
                if (lIlIIlIlIIIlII.charAt(cK968.K[4] ^ 903688166) != ((cK968.K[4] + 520) ^ 94) - 903688589) {
                    char[] lIlIIlIlIIlIIl = (char[]) this.e.get(lIlIIlIlIIIlII);
                    if (lIlIIlIlIIlIIl == null) {
                        throw h(lIlIIlIlIIIlII);
                    }
                    lIlIIlIlIIIlll.append(lIlIIlIlIIlIIl);
                    return;
                }
                try {
                    if (lIlIIlIlIIIlII.charAt(cK968.K[14] - 586648939) == cK968.K[5] - 1168746671) {
                        lIlIIlIlIIIlIl = (char) Integer.parseInt(lIlIIlIlIIIlII.substring(cK968.K[4] - 903688164), cK968.K[7] ^ 249687405);
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        lIlIIlIlIIIlIl = (char) Integer.parseInt(lIlIIlIlIIIlII.substring(((cK968.K[12] ^ 401) + 864) ^ 1055414158), ((cK968.K[6] + 244) ^ 242) - 368121904);
                    }
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                    lIlIIlIlIIIlll.append(lIlIIlIlIIIlIl);
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                    return;
                } catch (NumberFormatException e) {
                    throw h(lIlIIlIlIIIlII);
                }
            }
            lIlIIlIlIIIllI.append(cD);
            i = cK968.K[1];
        } while (((i * (i + 1)) & 1) == 0);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    public final XMLElement a(String lIlIllIlIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIlIllIlIlllIl = new XMLElement(((cK968.K[11] + 249) ^ 885) - 790947334, cK968.K[4] ^ 903688166);
        lIlIllIlIlllIl.c = lIlIllIlIllllI;
        a(lIlIllIlIlllIl);
        return lIlIllIlIlllIl;
    }

    public void a(StringBuffer lIlIlIIIIlIIll) throws IOException {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        do {
            char lIlIlIIIIlIIlI = d();
            if ((lIlIlIIIIlIIlI < ((cK968.K[11] + 249) ^ 885) - 790947270 || lIlIlIIIIlIIlI > (cK968.K[4] ^ 903688124)) && ((lIlIlIIIIlIIlI < ((cK968.K[4] + 520) ^ 94) - 903688527 || lIlIlIIIIlIIlI > cK968.K[14] - 586648818) && !((lIlIlIIIIlIIlI >= cK968.K[5] - 1168746743 && lIlIlIIIIlIIlI <= cK968.K[4] - 903688109) || lIlIlIIIIlIIlI == (cK968.K[7] ^ 249687330) || lIlIlIIIIlIIlI == (((cK968.K[12] ^ 401) + 864) ^ 1055414177) || lIlIlIIIIlIIlI == ((cK968.K[6] + 244) ^ 242) - 368121856 || lIlIlIIIIlIIlI == ((cK968.K[6] + 388) ^ 247) - 368122242 || lIlIlIIIIlIIlI > (-1518186565) + cK968.K[9]))) {
                this.h = lIlIlIIIIlIIlI;
                return;
            } else {
                lIlIlIIIIlIIll.append(lIlIlIIIIlIIlI);
                i = cK968.K[1];
            }
        } while (((i * (i + 1)) & 1) == 0);
        throw null;
    }

    public final void b(XMLElement lIlIlIIlIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b.removeElement(lIlIlIIlIllIll);
        }
    }

    public XMLParseException h(String lIlIIlIIIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        return new XMLParseException(this.c, this.j, mS(((cK968.K[11] + 249) ^ 885) - 790947195, cK968.K[4] ^ 903688186, ((cK968.K[4] + 520) ^ 94) - 903639776) + lIlIIlIIIIlllI + mS(cK968.K[14] - 586648772, cK968.K[5] - 1168746790, cK968.K[4] - 903642891));
    }

    public XMLParseException g(String lIlIIlIIlIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        return new XMLParseException(this.c, this.j, mS(((cK968.K[11] + 249) ^ 885) - 790947166, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903643141) + lIlIIlIIlIIIII);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -20937;
        sArr[1] = -7076;
        sArr[2] = -21001;
        sArr[3] = 28752;
        sArr[4] = 1113;
        sArr[5] = -18351;
        sArr[6] = 7732;
        sArr[7] = -11633;
        sArr[8] = 11901;
        sArr[9] = -20248;
        sArr[10] = -31794;
        sArr[11] = -26009;
        sArr[12] = -2045;
        sArr[13] = -19950;
        sArr[14] = 343;
        sArr[15] = -28807;
        sArr[16] = -18938;
        sArr[17] = 5258;
        sArr[18] = 9735;
        sArr[19] = 14400;
        sArr[20] = -23479;
        sArr[21] = 6241;
        sArr[22] = -31198;
        sArr[23] = 25183;
        sArr[24] = -20915;
        sArr[25] = 6392;
        sArr[26] = 7072;
        sArr[27] = 29302;
        sArr[28] = 12306;
        sArr[29] = 12803;
        sArr[30] = -16115;
        sArr[31] = 12056;
        sArr[32] = 32265;
        sArr[33] = -29566;
        sArr[34] = -29183;
        sArr[35] = -1978;
        sArr[36] = -29625;
        sArr[37] = -16261;
        sArr[38] = -31206;
        sArr[39] = -28045;
        sArr[40] = -25005;
        sArr[41] = -7938;
        sArr[42] = 25528;
        sArr[43] = -17794;
        sArr[44] = -14323;
        sArr[45] = -26100;
        sArr[46] = 18783;
        sArr[47] = -16549;
        sArr[48] = -27112;
        sArr[49] = -11150;
        sArr[50] = -12810;
        sArr[51] = -8180;
        sArr[52] = -25594;
        sArr[53] = -20412;
        sArr[54] = 3547;
        sArr[55] = -11714;
        sArr[56] = 3730;
        sArr[57] = 18501;
        sArr[58] = 1000;
        sArr[59] = -21969;
        sArr[60] = -57;
        sArr[61] = -30242;
        sArr[62] = -1690;
        sArr[63] = 1922;
        sArr[64] = 11917;
        sArr[65] = 21551;
        sArr[66] = -6708;
        sArr[67] = 28794;
        sArr[68] = 29821;
        sArr[69] = 22625;
        sArr[70] = 19930;
        sArr[71] = 17013;
        sArr[72] = -20918;
        sArr[73] = 10421;
        sArr[74] = 7197;
        sArr[75] = 564;
        sArr[76] = -24624;
        sArr[77] = 8671;
        sArr[78] = -22106;
        sArr[79] = -6306;
        sArr[80] = -29103;
        sArr[81] = 7255;
        sArr[82] = -12865;
        sArr[83] = -26536;
        sArr[84] = -25505;
        sArr[85] = -16233;
        sArr[86] = -2630;
        sArr[87] = 661;
        sArr[88] = -403;
        sArr[89] = 2326;
        sArr[90] = 9174;
        sArr[91] = 14957;
        sArr[92] = -16377;
        sArr[93] = -24040;
        sArr[94] = 8543;
        sArr[95] = -4225;
        sArr[96] = 24180;
        sArr[97] = 29882;
        sArr[98] = 5581;
        sArr[99] = 26694;
        sArr[100] = 15441;
        sArr[101] = 12327;
        sArr[102] = 24105;
        sArr[103] = -21916;
        sArr[104] = 30394;
        sArr[105] = -26333;
        sArr[106] = -27737;
        sArr[107] = 14972;
        sArr[108] = 16406;
        sArr[109] = -30199;
        sArr[110] = -11922;
        sArr[111] = 32618;
        sArr[112] = -10619;
        sArr[113] = -11097;
        sArr[114] = -8738;
        sArr[115] = -10191;
        sArr[116] = -21440;
        sArr[117] = 20612;
        sArr[118] = -25217;
        sArr[119] = -1373;
        sArr[120] = -18699;
        sArr[121] = 30824;
        sArr[122] = -31924;
        sArr[123] = -15581;
        sArr[124] = -6237;
        sArr[125] = -24219;
        sArr[126] = 16844;
        sArr[127] = 28604;
        sArr[128] = 16049;
        sArr[129] = -21289;
        sArr[130] = 28024;
        sArr[131] = -7989;
        sArr[132] = 15523;
        sArr[133] = 16546;
        sArr[134] = 11639;
        sArr[135] = -25936;
        sArr[136] = -30982;
        sArr[137] = -12181;
        sArr[138] = -1267;
        sArr[139] = -11566;
        sArr[140] = -8359;
        sArr[141] = -3759;
        sArr[142] = 18858;
        sArr[143] = -18518;
        sArr[144] = -12595;
        sArr[145] = -17117;
        sArr[146] = 26052;
        sArr[147] = 16617;
        sArr[148] = 3202;
        sArr[149] = -28478;
        sArr[150] = -26919;
        sArr[151] = -30320;
        sArr[152] = -15018;
        sArr[153] = -19513;
        sArr[154] = 6459;
        sArr[155] = -24192;
        sArr[156] = -17240;
        sArr[157] = 8898;
        sArr[158] = -28025;
        sArr[159] = 27801;
        sArr[160] = 17822;
        sArr[161] = 10068;
        sArr[162] = -8497;
        sArr[163] = 25560;
        sArr[164] = 16241;
        sArr[165] = 21331;
        sArr[166] = 5834;
        sArr[167] = 29089;
        sArr[168] = -26972;
        sArr[169] = 26633;
        sArr[170] = -27788;
        sArr[171] = 713;
        sArr[172] = -24731;
        sArr[173] = -9898;
        sArr[174] = -3525;
        sArr[175] = -20425;
        sArr[176] = -10414;
        sArr[177] = -27506;
        sArr[178] = 21803;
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
