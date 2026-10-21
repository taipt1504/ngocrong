package org.microemu.util;

import emu.cK968;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordComparator;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordFilter;
import javax.microedition.rms.RecordListener;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreFullException;
import javax.microedition.rms.RecordStoreNotOpenException;
import org.microemu.RecordStoreManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/util/RecordStoreImpl.class */
public class RecordStoreImpl extends RecordStore {
    public /* synthetic */ int b;
    public transient /* synthetic */ RecordStoreManager f;
    public /* synthetic */ int d;
    public /* synthetic */ Hashtable records;
    public /* synthetic */ long c;
    public /* synthetic */ String a;
    public transient /* synthetic */ Vector g;
    public transient /* synthetic */ boolean e;

    @Override // javax.microedition.rms.RecordStore
    public void addRecordListener(RecordListener llllIlllIIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (this.g.contains(llllIlllIIIIIII)) {
                return;
            }
            this.g.addElement(llllIlllIIIIIII);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.microedition.rms.RecordStore
    public void closeRecordStore() throws RecordStoreNotOpenException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (!this.e) {
                throw new RecordStoreNotOpenException();
            }
            if (this.g != null) {
                this.g.removeAllElements();
            }
            this.f.fireRecordStoreListener(((cK968.K[11] + 249) ^ 885) - 790947326, getName());
            this.e = cK968.K[4] ^ 903688166;
        }
    }

    public boolean isOpen() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.e;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getHeaderSize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.length() + (((cK968.K[11] + 249) ^ 885) - 790947331) + (cK968.K[4] ^ 903688174) + (((cK968.K[4] + 520) ^ 94) - 903688620);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.rms.RecordStore
    public int getVersion() throws RecordStoreNotOpenException {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.e) {
            throw new RecordStoreNotOpenException();
        }
        synchronized (this) {
            i = this.b;
        }
        return i;
    }

    @Override // javax.microedition.rms.RecordStore
    public void deleteRecord(int llllIllIlIlIlII) throws RecordStoreException, IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.e) {
            throw new RecordStoreNotOpenException();
        }
        synchronized (this) {
            if (this.records.remove(Integer.valueOf(llllIllIlIlIlII)) == null) {
                throw new InvalidRecordIDException();
            }
            this.b += ((cK968.K[11] + 249) ^ 885) - 790947334;
            this.c = System.currentTimeMillis();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        this.f.saveChanges(this);
        a(cK968.K[4] ^ 903688162, llllIllIlIlIlII);
    }

    public void a(int llllIlIlllIlllI, int llllIlIlllIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        long llllIlIlllIllII = System.currentTimeMillis();
        if (this.g != null) {
            Enumeration enumerationElements = this.g.elements();
            while (enumerationElements.hasMoreElements()) {
                RecordListener recordListener = (RecordListener) enumerationElements.nextElement();
                if (!(recordListener instanceof ExtendedRecordListener)) {
                    switch (llllIlIlllIlllI) {
                        case 1:
                            recordListener.recordAdded(this, llllIlIlllIllIl);
                        case 2:
                        default:
                            int i2 = cK968.K[1];
                            if (((i2 * (i2 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 3:
                            recordListener.recordChanged(this, llllIlIlllIllIl);
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 4:
                            recordListener.recordDeleted(this, llllIlIlllIllIl);
                            break;
                    }
                } else {
                    ((ExtendedRecordListener) recordListener).recordEvent(llllIlIlllIlllI, llllIlIlllIllII, this, llllIlIlllIllIl);
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }

    @Override // javax.microedition.rms.RecordStore
    public byte[] getRecord(int llllIllIIlIIlII) throws RecordStoreNotOpenException, InvalidRecordIDException {
        byte[] bArr;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            bArr = new byte[getRecordSize(llllIllIIlIIlII)];
            getRecord(llllIllIIlIIlII, bArr, ((cK968.K[11] + 249) ^ 885) - 790947335);
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        if (bArr.length > 0) {
            return bArr;
        }
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return null;
    }

    @Override // javax.microedition.rms.RecordStore
    public void removeRecordListener(RecordListener llllIllIllllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.g.removeElement(llllIllIllllIlI);
        }
    }

    @Override // javax.microedition.rms.RecordStore
    public int getNumRecords() throws RecordStoreNotOpenException {
        int size;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.e) {
            throw new RecordStoreNotOpenException();
        }
        synchronized (this) {
            size = this.records.size();
        }
        return size;
    }

    @Override // javax.microedition.rms.RecordStore
    public String getName() throws RecordStoreNotOpenException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.e) {
            return this.a;
        }
        throw new RecordStoreNotOpenException();
    }

    @Override // javax.microedition.rms.RecordStore
    public RecordEnumeration enumerateRecords(RecordFilter llllIllIIIIIIlI, RecordComparator llllIllIIIIIIIl, boolean llllIllIIIIIIII) throws RecordStoreNotOpenException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.e) {
            return new RecordEnumerationImpl(this, llllIllIIIIIIlI, llllIllIIIIIIIl, llllIllIIIIIIII);
        }
        throw new RecordStoreNotOpenException();
    }

    @Override // javax.microedition.rms.RecordStore
    public int addRecord(byte[] llllIllIllIIlII, int llllIllIllIIIll, int llllIllIllIIIlI) throws RecordStoreException, IOException {
        int llllIllIllIIllI;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.e) {
            throw new RecordStoreNotOpenException();
        }
        if (llllIllIllIIlII == null && llllIllIllIIIlI > 0) {
            throw new NullPointerException();
        }
        if (llllIllIllIIIlI > this.f.getSizeAvailable(this)) {
            throw new RecordStoreFullException();
        }
        byte[] bArr = new byte[llllIllIllIIIlI];
        if (llllIllIllIIlII != null) {
            System.arraycopy(llllIllIllIIlII, llllIllIllIIIll, bArr, ((cK968.K[11] + 249) ^ 885) - 790947335, llllIllIllIIIlI);
        }
        synchronized (this) {
            this.records.put(Integer.valueOf(this.d), bArr);
            this.b += cK968.K[4] ^ 903688167;
            llllIllIllIIllI = this.d;
            this.d = llllIllIllIIllI + (((cK968.K[4] + 520) ^ 94) - 903688623);
            this.c = System.currentTimeMillis();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        this.f.saveChanges(this);
        a(cK968.K[14] - 586648939, llllIllIllIIllI);
        return llllIllIllIIllI;
    }

    public int getRecordHeaderSize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947327;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.rms.RecordStore
    public void setRecord(int llllIllIIIlIlII, byte[] llllIllIIIlIIll, int llllIllIIIlIIlI, int llllIllIIIlIIIl) throws RecordStoreException, IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.e) {
            throw new RecordStoreNotOpenException();
        }
        if (llllIllIIIlIIIl > this.f.getSizeAvailable(this)) {
            throw new RecordStoreFullException();
        }
        byte[] bArr = new byte[llllIllIIIlIIIl];
        System.arraycopy(llllIllIIIlIIll, llllIllIIIlIIlI, bArr, ((cK968.K[11] + 249) ^ 885) - 790947335, llllIllIIIlIIIl);
        synchronized (this) {
            Integer llllIllIIIlIlll = Integer.valueOf(llllIllIIIlIlII);
            if (this.records.remove(llllIllIIIlIlll) == null) {
                throw new InvalidRecordIDException();
            }
            this.records.put(llllIllIIIlIlll, bArr);
            this.b += cK968.K[4] ^ 903688167;
            this.c = System.currentTimeMillis();
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        this.f.saveChanges(this);
        a(((cK968.K[4] + 520) ^ 94) - 903688621, llllIllIIIlIlII);
    }

    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    public RecordStoreImpl(RecordStoreManager llllIllllIlIllI, String llllIllllIlIlIl) {
        this.records = new Hashtable();
        this.b = ((cK968.K[11] + 249) ^ 885) - 790947335;
        this.c = 0L;
        this.d = cK968.K[4] ^ 903688167;
        this.g = new Vector();
        this.f = llllIllllIlIllI;
        if (llllIllllIlIlIl.length() <= ((cK968.K[4] + 520) ^ 94) - 903688592) {
            this.a = llllIllllIlIlIl;
        } else {
            this.a = llllIllllIlIlIl.substring(cK968.K[14] - 586648940, cK968.K[5] - 1168746759);
        }
        this.e = cK968.K[4] - 903688166;
    }

    @Override // javax.microedition.rms.RecordStore
    public int getSizeAvailable() throws RecordStoreNotOpenException, InvalidRecordIDException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.e) {
            return this.f.getSizeAvailable(this);
        }
        throw new RecordStoreNotOpenException();
    }

    @Override // javax.microedition.rms.RecordStore
    public long getLastModified() throws RecordStoreNotOpenException {
        long j;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.e) {
            throw new RecordStoreNotOpenException();
        }
        synchronized (this) {
            j = this.c;
        }
        return j;
    }

    public void setOpen(boolean llllIlllIlIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.e = llllIlllIlIllIl;
        }
    }

    public void write(DataOutputStream llllIlllIlllIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        llllIlllIlllIlI.writeUTF(this.a);
        llllIlllIlllIlI.writeInt(this.b);
        llllIlllIlllIlI.writeLong(this.c);
        llllIlllIlllIlI.writeInt(this.d);
        Enumeration enumerationKeys = this.records.keys();
        while (enumerationKeys.hasMoreElements()) {
            Integer num = (Integer) enumerationKeys.nextElement();
            llllIlllIlllIlI.writeInt(num.intValue());
            byte[] llllIlllIllllII = (byte[]) this.records.get(num);
            llllIlllIlllIlI.writeInt(llllIlllIllllII.length);
            llllIlllIlllIlI.write(llllIlllIllllII);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.rms.RecordStore
    public int getSize() throws RecordStoreNotOpenException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.e) {
            throw new RecordStoreNotOpenException();
        }
        int llllIlllIIlIIlI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        Enumeration llllIlllIIlIIll = this.records.keys();
        while (llllIlllIIlIIll.hasMoreElements()) {
            llllIlllIIlIIlI += ((byte[]) this.records.get(llllIlllIIlIIll.nextElement())).length;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return llllIlllIIlIIlI;
    }

    @Override // javax.microedition.rms.RecordStore
    public int getRecordSize(int llllIllIlIIlIII) throws RecordStoreNotOpenException, InvalidRecordIDException {
        int length;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.e) {
            throw new RecordStoreNotOpenException();
        }
        synchronized (this) {
            byte[] bArr = (byte[]) this.records.get(Integer.valueOf(llllIllIlIIlIII));
            if (bArr == null) {
                throw new InvalidRecordIDException();
            }
            length = bArr.length;
        }
        return length;
    }

    @Override // javax.microedition.rms.RecordStore
    public int getRecord(int llllIllIIlllIIl, byte[] llllIllIIlllIII, int llllIllIIllIlll) throws RecordStoreNotOpenException, InvalidRecordIDException {
        int llllIllIIlllIll;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            llllIllIIlllIll = getRecordSize(llllIllIIlllIIl);
            System.arraycopy(this.records.get(Integer.valueOf(llllIllIIlllIIl)), ((cK968.K[11] + 249) ^ 885) - 790947335, llllIllIIlllIII, llllIllIIllIlll, llllIllIIlllIll);
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        a(cK968.K[4] ^ 903688164, llllIllIIlllIIl);
        return llllIllIIlllIll;
    }

    @Override // javax.microedition.rms.RecordStore
    public int getNextRecordID() throws RecordStoreNotOpenException {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.e) {
            throw new RecordStoreNotOpenException();
        }
        synchronized (this) {
            i = this.d;
        }
        return i;
    }

    public RecordStoreImpl(RecordStoreManager llllIllllIIlIIl, DataInputStream llllIllllIIlIII) throws IOException {
        this.records = new Hashtable();
        this.b = ((cK968.K[11] + 249) ^ 885) - 790947335;
        this.c = 0L;
        this.d = cK968.K[4] ^ 903688167;
        this.g = new Vector();
        this.f = llllIllllIIlIIl;
        this.a = llllIllllIIlIII.readUTF();
        this.b = llllIllllIIlIII.readInt();
        this.c = llllIllllIIlIII.readLong();
        this.d = llllIllllIIlIII.readInt();
        while (true) {
            try {
                int llllIllllIIllII = llllIllllIIlIII.readInt();
                byte[] llllIllllIIlIll = new byte[llllIllllIIlIII.readInt()];
                llllIllllIIlIII.read(llllIllllIIlIll, ((cK968.K[4] + 520) ^ 94) - 903688624, llllIllllIIlIll.length);
                this.records.put(Integer.valueOf(llllIllllIIllII), llllIllllIIlIll);
            } catch (EOFException e) {
                return;
            }
        }
    }
}
