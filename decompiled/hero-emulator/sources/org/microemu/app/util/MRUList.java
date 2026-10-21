package org.microemu.app.util;

import emu.XMLElement;
import emu.cK968;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Stack;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/MRUList.class */
public class MRUList implements XMLItem {
    public /* synthetic */ String b;
    public /* synthetic */ Class c;
    public /* synthetic */ MRUListListener d;
    private static short[] fD = new short[11];
    public /* synthetic */ int maxCapacity = ((cK968.K[11] + 249) ^ 885) - 790947325;
    public /* synthetic */ Stack a = new Stack();
    public /* synthetic */ boolean e = cK968.K[4] ^ 903688167;

    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    @Override // org.microemu.app.util.XMLItem
    public void save(XMLElement lIIllIIlIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.e) {
            lIIllIIlIIlllIl.b.removeAllElements();
            lIIllIIlIIlllIl.a(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688173, ((cK968.K[4] + 520) ^ 94) - 903645535), (Object) String.valueOf(this.maxCapacity));
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((XMLItem) it.next()).save(lIIllIIlIIlllIl.a(this.b));
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            this.e = cK968.K[14] - 586648940;
        }
    }

    public void setListener(MRUListListener lIIllIIlIlIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (this.d != null) {
                throw new IllegalArgumentException();
            }
            this.d = lIIllIIlIlIlllI;
        }
    }

    public int getMaxCapacity() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.maxCapacity;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public Object push(Object lIIllIIlIlllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!(lIIllIIlIlllIlI instanceof XMLItem)) {
            throw new ClassCastException(lIIllIIlIlllIlI.getClass().getName());
        }
        this.e = ((cK968.K[11] + 249) ^ 885) - 790947334;
        if (this.a.size() > this.maxCapacity) {
            this.a.pop();
        }
        this.a.remove(lIIllIIlIlllIlI);
        if (this.a.empty()) {
            this.a.add(lIIllIIlIlllIlI);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            this.a.insertElementAt(lIIllIIlIlllIlI, cK968.K[4] ^ 903688166);
        }
        a(lIIllIIlIlllIlI);
        return lIIllIIlIlllIlI;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // org.microemu.app.util.XMLItem
    public void read(XMLElement lIIllIIlIIIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.e = ((cK968.K[11] + 249) ^ 885) - 790947335;
        this.a.removeAllElements();
        this.maxCapacity = lIIllIIlIIIllIl.b(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688613, cK968.K[14] - 586605851), cK968.K[5] - 1168746781);
        Enumeration lIIllIIlIIIllII = lIIllIIlIIIllIl.b.elements();
        while (lIIllIIlIIIllII.hasMoreElements()) {
            XMLElement lIIllIIlIIlIIIl = (XMLElement) lIIllIIlIIIllII.nextElement();
            if (lIIllIIlIIlIIIl.c.equals(this.b)) {
                try {
                    XMLItem lIIllIIlIIlIlII = (XMLItem) this.c.newInstance();
                    lIIllIIlIIlIlII.read(lIIllIIlIIlIIIl);
                    this.a.add(lIIllIIlIIlIlII);
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (IllegalAccessException lIIllIIlIIlIIlI) {
                    throw new RuntimeException(lIIllIIlIIlIIlI);
                } catch (InstantiationException lIIllIIlIIlIIll) {
                    throw new RuntimeException(lIIllIIlIIlIIll);
                }
            }
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.a.empty()) {
            return;
        }
        ListIterator lIIllIIlIIIllll = this.a.listIterator(this.a.size());
        while (lIIllIIlIIIllll.hasPrevious()) {
            XMLItem lIIllIIlIIlIIII = (XMLItem) lIIllIIlIIIllll.previous();
            a(lIIllIIlIIlIIII);
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public void a(Object lIIllIIlIllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.d != null) {
            this.d.listItemChanged(lIIllIIlIllIlII);
        }
    }

    public void setMaxCapacity(int lIIllIIlIlIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.maxCapacity = lIIllIIlIlIIlIl;
        }
    }

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MRUList(Class lIIllIIllIIIIlI, String lIIllIIllIIIIIl) {
        this.c = lIIllIIllIIIIlI;
        this.b = lIIllIIllIIIIIl;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 13857;
        sArr[1] = -11161;
        sArr[2] = -536;
        sArr[3] = 24668;
        sArr[4] = 21614;
        sArr[5] = -10162;
        sArr[6] = -2493;
        sArr[7] = -23940;
        sArr[8] = -27030;
        sArr[9] = -1829;
        sArr[10] = -3137;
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
