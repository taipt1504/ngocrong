package org.microemu.util;

import emu.cK968;
import emu.cc;
import emu.cd;
import emu.ce;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordComparator;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordFilter;
import javax.microedition.rms.RecordListener;
import javax.microedition.rms.RecordStoreNotOpenException;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/util/RecordEnumerationImpl.class */
public class RecordEnumerationImpl implements RecordEnumeration {
    public /* synthetic */ boolean d;
    public /* synthetic */ RecordFilter b;
    public /* synthetic */ RecordComparator c;
    public /* synthetic */ int f;
    public /* synthetic */ RecordStoreImpl a;
    public /* synthetic */ Vector e = new Vector();
    public /* synthetic */ RecordListener g = new cc(this);

    @Override // javax.microedition.rms.RecordEnumeration
    public byte[] previousRecord() throws RecordStoreNotOpenException, InvalidRecordIDException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.a.isOpen()) {
            throw new RecordStoreNotOpenException();
        }
        if (this.f < 0) {
            throw new InvalidRecordIDException();
        }
        byte[] bArr = ((ce) this.e.elementAt(this.f)).b;
        this.f -= ((cK968.K[11] + 249) ^ 885) - 790947334;
        return bArr;
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public int previousRecordId() throws InvalidRecordIDException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.f < 0) {
            throw new InvalidRecordIDException();
        }
        int lIIllIlllIllIII = ((ce) this.e.elementAt(this.f)).a;
        this.f -= ((cK968.K[11] + 249) ^ 885) - 790947334;
        return lIIllIlllIllIII;
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public int nextRecordId() throws InvalidRecordIDException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.f >= numRecords()) {
            throw new InvalidRecordIDException();
        }
        int lIIllIllllIIIIl = ((ce) this.e.elementAt(this.f)).a;
        this.f += ((cK968.K[11] + 249) ^ 885) - 790947334;
        return lIIllIllllIIIIl;
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public boolean isKeptUpdated() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public void keepUpdated(boolean lIIllIllIllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!lIIllIllIllllII) {
            this.a.removeRecordListener(this.g);
        } else if (!this.d) {
            rebuild();
            this.a.addRecordListener(this.g);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        this.d = lIIllIllIllllII;
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public int numRecords() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.e.size();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
    @Override // javax.microedition.rms.RecordEnumeration
    public boolean hasPreviousElement() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.f == 0) {
            return cK968.K[4] ^ 903688166;
        }
        ?? r0 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return r0;
    }

    public static RecordComparator a(RecordEnumerationImpl lIIllIllIllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIllIllIllIlII.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
    @Override // javax.microedition.rms.RecordEnumeration
    public boolean hasNextElement() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.f == numRecords()) {
            return cK968.K[4] ^ 903688166;
        }
        ?? r0 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return r0;
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public void destroy() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public void rebuild() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.e.removeAllElements();
        Enumeration lIIllIlllIIIlII = this.a.records.keys();
        while (lIIllIlllIIIlII.hasMoreElements()) {
            Object objNextElement = lIIllIlllIIIlII.nextElement();
            byte[] lIIllIlllIIIllI = (byte[]) this.a.records.get(objNextElement);
            if (this.b == null || this.b.matches(lIIllIlllIIIllI)) {
                this.e.add(new ce(this, ((Integer) objNextElement).intValue(), lIIllIlllIIIllI));
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (this.c != null) {
            Collections.sort(this.e, new cd(this));
        }
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public void reset() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.f = ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
    }

    @Override // javax.microedition.rms.RecordEnumeration
    public byte[] nextRecord() throws RecordStoreNotOpenException, InvalidRecordIDException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.a.isOpen()) {
            throw new RecordStoreNotOpenException();
        }
        if (this.f >= numRecords()) {
            throw new InvalidRecordIDException();
        }
        byte[] bArr = ((ce) this.e.elementAt(this.f)).b;
        this.f += ((cK968.K[11] + 249) ^ 885) - 790947334;
        return bArr;
    }

    public RecordEnumerationImpl(RecordStoreImpl lIIllIllllllIII, RecordFilter lIIllIlllllIlll, RecordComparator lIIllIlllllIllI, boolean lIIllIlllllIlIl) {
        this.a = lIIllIllllllIII;
        this.b = lIIllIlllllIlll;
        this.c = lIIllIlllllIllI;
        this.d = lIIllIlllllIlIl;
        rebuild();
        if (lIIllIlllllIlIl) {
            lIIllIllllllIII.addRecordListener(this.g);
        }
    }
}
