package org.microemu.app.util;

import emu.ba;
import emu.bb;
import emu.bc;
import emu.bd;
import emu.be;
import emu.cK968;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Hashtable;
import java.util.List;
import java.util.Vector;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotFoundException;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.app.Config;
import org.microemu.log.Logger;
import org.microemu.util.ExtendedRecordListener;
import org.microemu.util.RecordStoreImpl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/FileRecordStoreManager.class */
public class FileRecordStoreManager implements RecordStoreManager {
    public static final /* synthetic */ List a;
    public /* synthetic */ AccessControlContext e;
    public /* synthetic */ MicroEmulator b;
    private static short[] fD = new short[265];
    public /* synthetic */ Hashtable c = new Hashtable();
    public /* synthetic */ ExtendedRecordListener d = null;
    public /* synthetic */ FilenameFilter f = new ba(this);
    public /* synthetic */ int slotId = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ String suiteName = null;

    @Override // org.microemu.RecordStoreManager
    public void init(MicroEmulator lIlIIIlIlIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b = lIlIIIlIlIIIlll;
            this.e = AccessController.getContext();
        }
    }

    static {
        mS_i0(fD);
        Vector vector = new Vector();
        a = vector;
        vector.add(mS(0, 1, 43155));
        a.add(mS(1, 1, 43192));
        a.add(mS(2, 1, 43229));
        a.add(mS(3, 1, 43010));
        a.add(mS(4, 1, 43047));
        a.add(mS(5, 1, 43084));
        a.add(mS(6, 1, 43121));
        a.add(mS(7, 1, 43414));
    }

    @Override // org.microemu.RecordStoreManager
    public void saveChanges(RecordStoreImpl lIlIIIIlllIlIIl) throws RecordStoreException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            File lIlIIIIlllIlIII = new File(getSuiteFolder(), b(lIlIIIIlllIlIIl.getName()));
            a(lIlIIIIlllIlIII, lIlIIIIlllIlIIl);
        }
    }

    @Override // org.microemu.RecordStoreManager
    public void deleteStores() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String[] lIlIIIIllIllIlI = listRecordStores();
        int lIlIIIIllIlllII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIlIIIIllIlllII < lIlIIIIllIllIlI.length) {
            String lIlIIIIllIlllIl = lIlIIIIllIllIlI[lIlIIIIllIlllII];
            try {
                deleteRecordStore(lIlIIIIllIlllIl);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (RecordStoreException lIlIIIIllIllllI) {
                Logger.debug(mS(cK968.K[4] ^ 903688174, ((cK968.K[4] + 520) ^ 94) - 903688607, cK968.K[14] - 586605185), (Throwable) lIlIIIIllIllllI);
            }
            lIlIIIIllIlllII++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    @Override // org.microemu.RecordStoreManager
    public void fireRecordStoreListener(int lIlIIIIlIlIIlIl, String lIlIIIIlIlIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.d != null) {
            this.d.recordStoreEvent(lIlIIIIlIlIIlIl, System.currentTimeMillis(), lIlIIIIlIlIIlII);
        }
    }

    @Override // org.microemu.RecordStoreManager
    public int getSizeAvailable(RecordStoreImpl recordStoreImpl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 789898759;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static RecordStoreImpl a(FileRecordStoreManager lIlIIIIlIIllIll, File lIlIIIIlIIllIlI) throws FileNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIlIIIIlIIllIll.b(lIlIIIIlIIllIlI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static String b(String lIlIIIlIIlIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        for (String str : a) {
            String lIlIIIlIIlIllll = str;
            String lIlIIIlIIlIlllI = a(str);
            if (lIlIIIlIIlIllll.equals(mS(((cK968.K[11] + 249) ^ 885) - 790947329, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645503))) {
                lIlIIIlIIlIllll = mS(cK968.K[14] - 586648915, cK968.K[5] - 1168746789, cK968.K[4] - 903644323);
            }
            lIlIIIlIIlIllII = lIlIIIlIIlIllII.replaceAll(mS(cK968.K[7] ^ 249687398, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368078016) + lIlIIIlIIlIllll + mS(((cK968.K[6] + 388) ^ 247) - 368122259, (-1518186690) + cK968.K[9], cK968.K[3] ^ 954794718), lIlIIIlIIlIlllI);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lIlIIIlIIlIllII + mS(cK968.K[13] - 570463746, ((cK968.K[2] + 714) ^ 165) - 1318589268, cK968.K[12] ^ 1055455572);
    }

    public static String a(String lIlIIIlIIllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947303, cK968.K[4] ^ 903688165, ((cK968.K[4] + 520) ^ 94) - 903644503) + lIlIIIlIIllIlIl.charAt(cK968.K[14] - 586648940) + mS(cK968.K[5] - 1168746756, cK968.K[4] - 903688163, cK968.K[7] ^ 249643189);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getSlotId() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.slotId;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public RecordStoreImpl b(File lIlIIIIllIIIIll) throws FileNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        RecordStoreImpl lIlIIIIllIIIIlI = null;
        try {
            DataInputStream lIlIIIIllIIIlll = new DataInputStream(new BufferedInputStream(new FileInputStream(lIlIIIIllIIIIll)));
            lIlIIIIllIIIIlI = new RecordStoreImpl(this, lIlIIIIllIIIlll);
            lIlIIIIllIIIlll.close();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (FileNotFoundException lIlIIIIllIIIllI) {
            throw lIlIIIIllIIIllI;
        } catch (IOException lIlIIIIllIIIlIl) {
            Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790947297, cK968.K[4] ^ 903688142, ((cK968.K[4] + 520) ^ 94) - 903647418) + lIlIIIIllIIIIll.getName(), lIlIIIIllIIIlIl);
        }
        return lIlIIIIllIIIIlI;
    }

    public static void a(FileRecordStoreManager fileRecordStoreManager, File lIlIIIIlIIIlllI, RecordStoreImpl lIlIIIIlIIIllIl) throws RecordStoreException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!lIlIIIIlIIIlllI.getParentFile().exists() && !lIlIIIIlIIIlllI.getParentFile().mkdirs()) {
            throw new RecordStoreException(mS(((cK968.K[11] + 249) ^ 885) - 790947257, cK968.K[4] ^ 903688128, ((cK968.K[4] + 520) ^ 94) - 903645976));
        }
        try {
            DataOutputStream lIlIIIIlIIlIIIl = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(lIlIIIIlIIIlllI)));
            lIlIIIIlIIIllIl.write(lIlIIIIlIIlIIIl);
            lIlIIIIlIIlIIIl.close();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (IOException lIlIIIIlIIlIIII) {
            Logger.error(mS(cK968.K[14] - 586648824, cK968.K[5] - 1168746742, cK968.K[4] - 903639807) + lIlIIIIlIIIlllI.getName(), lIlIIIIlIIlIIII);
            throw new RecordStoreException(lIlIIIIlIIlIIII.getMessage());
        }
    }

    @Override // org.microemu.RecordStoreManager
    public void setRecordListener(ExtendedRecordListener lIlIIIIlIlIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.d = lIlIIIIlIlIllII;
        }
    }

    @Override // org.microemu.RecordStoreManager
    public String getName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947170, cK968.K[4] ^ 903688183, ((cK968.K[4] + 520) ^ 94) - 903643156);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    @Override // org.microemu.RecordStoreManager
    public RecordStore openRecordStore(String lIlIIIlIIIIlllI, boolean lIlIIIlIIIIllIl) throws RecordStoreException {
        RecordStoreImpl lIlIIIlIIIIlIll;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        File file = new File(getSuiteFolder(), b(lIlIIIlIIIIlllI));
        try {
            lIlIIIlIIIIlIll = a(file);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (FileNotFoundException e) {
            if (!lIlIIIlIIIIllIl) {
                throw new RecordStoreNotFoundException(lIlIIIlIIIIlllI);
            }
            lIlIIIlIIIIlIll = new RecordStoreImpl(this, lIlIIIlIIIIlllI);
            a(file, lIlIIIlIIIIlIll);
        }
        lIlIIIlIIIIlIll.setOpen(((cK968.K[11] + 249) ^ 885) - 790947334);
        if (this.d != null) {
            lIlIIIlIIIIlIll.addRecordListener(this.d);
        }
        this.c.put(file.getName(), lIlIIIlIIIIlIll);
        fireRecordStoreListener(cK968.K[4] ^ 903688174, lIlIIIlIIIIlllI);
        return lIlIIIlIIIIlIll;
    }

    public String getSuiteName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.suiteName;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void init() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public RecordStoreImpl a(File lIlIIIIllIIllll) throws FileNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return (RecordStoreImpl) AccessController.doPrivileged(new bd(this, lIlIIIIllIIllll), this.e);
        } catch (PrivilegedActionException lIlIIIIllIlIIIl) {
            if (lIlIIIIllIlIIIl.getCause() instanceof FileNotFoundException) {
                throw ((FileNotFoundException) lIlIIIIllIlIIIl.getCause());
            }
            Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790947153, cK968.K[4] ^ 903688181, ((cK968.K[4] + 520) ^ 94) - 903642745) + lIlIIIIllIIllll, lIlIIIIllIlIIIl);
            throw new FileNotFoundException();
        }
    }

    public File getSuiteFolder() {
        File lIlIIIlIIlllIll;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String lIlIIIlIIllllII = this.suiteName;
        if (lIlIIIlIIllllII == null || lIlIIIlIIllllII.trim().isEmpty()) {
            if (this.b == null || this.b.getLauncher() == null || this.b.getLauncher().getSuiteName() == null) {
                lIlIIIlIIllllII = mS(((cK968.K[11] + 249) ^ 885) - 790947134, cK968.K[4] ^ 903688161, ((cK968.K[4] + 520) ^ 94) - 903642270);
            } else {
                lIlIIIlIIllllII = this.b.getLauncher().getSuiteName();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (this.slotId > 0) {
            File lIlIIIlIIllllll = new File(Config.getConfigPath(), mS(cK968.K[14] - 586648732, cK968.K[5] - 1168746786, cK968.K[4] - 903641335) + this.slotId);
            lIlIIIlIIlllIll = new File(lIlIIIlIIllllll, mS(cK968.K[7] ^ 249687464, ((cK968.K[12] ^ 401) + 864) ^ 1055414153, ((cK968.K[6] + 244) ^ 242) - 368074879) + lIlIIIlIIllllII);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIlIIIlIIlllIll = new File(Config.getConfigPath(), mS(((cK968.K[6] + 388) ^ 247) - 368122074, (-1518186685) + cK968.K[9], cK968.K[3] ^ 954800634) + lIlIIIlIIllllII);
        }
        if (!lIlIIIlIIlllIll.exists()) {
            lIlIIIlIIlllIll.mkdirs();
        }
        return lIlIIIlIIlllIll;
    }

    public void setSlotId(int lIlIIIlIlIllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.slotId = lIlIIIlIlIllIIl;
        }
    }

    public void a(File lIlIIIIlIllIlll, RecordStoreImpl lIlIIIIlIllIllI) throws RecordStoreException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            AccessController.doPrivileged(new be(this, lIlIIIIlIllIlll, lIlIIIIlIllIllI), this.e);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (PrivilegedActionException lIlIIIIlIlllIIl) {
            if (lIlIIIIlIlllIIl.getCause() instanceof RecordStoreException) {
                throw ((RecordStoreException) lIlIIIIlIlllIIl.getCause());
            }
            Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790947153, cK968.K[4] ^ 903688181, ((cK968.K[4] + 520) ^ 94) - 903642745) + lIlIIIIlIllIlll, lIlIIIIlIlllIIl);
            throw new RecordStoreException();
        }
    }

    public void setSuiteName(String lIlIIIlIlIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.suiteName = lIlIIIlIlIlIIII;
        }
    }

    @Override // org.microemu.RecordStoreManager
    public void deleteRecordStore(String lIlIIIlIIIlllll) throws RecordStoreException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        File file = new File(getSuiteFolder(), b(lIlIIIlIIIlllll));
        RecordStoreImpl lIlIIIlIIIlllIl = (RecordStoreImpl) this.c.get(file.getName());
        if (lIlIIIlIIIlllIl != null && lIlIIIlIIIlllIl.isOpen()) {
            throw new RecordStoreException();
        }
        try {
            a(file);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            try {
                AccessController.doPrivileged(new bb(this, file, lIlIIIlIIIlllll), this.e);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (PrivilegedActionException lIlIIIlIIlIIIIl) {
                Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790947116, cK968.K[4] ^ 903688181, ((cK968.K[4] + 520) ^ 94) - 903653408) + file, lIlIIIlIIlIIIIl);
                throw new RecordStoreException();
            }
        } catch (FileNotFoundException e) {
            throw new RecordStoreNotFoundException(lIlIIIlIIIlllll);
        }
    }

    @Override // org.microemu.RecordStoreManager
    public String[] listRecordStores() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            String[] lIlIIIIllllIlIl = (String[]) AccessController.doPrivileged(new bc(this), this.e);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            if (lIlIIIIllllIlIl != null) {
                if (lIlIIIIllllIlIl.length == 0) {
                    lIlIIIIllllIlIl = null;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    int lIlIIIIllllIlll = cK968.K[14] - 586648940;
                    while (lIlIIIIllllIlll < lIlIIIIllllIlIl.length) {
                        String lIlIIIIlllllIII = lIlIIIIllllIlIl[lIlIIIIllllIlll];
                        for (String str : a) {
                            String lIlIIIIlllllIll = str;
                            String lIlIIIIlllllIlI = a(str);
                            if (lIlIIIIlllllIll.equals(mS(cK968.K[5] - 1168746785, cK968.K[4] - 903688165, cK968.K[7] ^ 249644300))) {
                                lIlIIIIlllllIll = mS(((cK968.K[12] ^ 401) + 864) ^ 1055414166, ((cK968.K[6] + 244) ^ 242) - 368121912, ((cK968.K[6] + 388) ^ 247) - 368078444);
                            }
                            lIlIIIIlllllIII = lIlIIIIlllllIII.replaceAll(lIlIIIIlllllIlI, lIlIIIIlllllIll);
                            int i4 = cK968.K[1];
                            if (((i4 * (i4 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        lIlIIIIllllIlIl[lIlIIIIllllIlll] = lIlIIIIlllllIII.substring((-1518186691) + cK968.K[9], lIlIIIIlllllIII.length() - (cK968.K[3] ^ 954838594));
                        lIlIIIIllllIlll++;
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
            }
            return lIlIIIIllllIlIl;
        } catch (PrivilegedActionException lIlIIIIllllIIlI) {
            Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790947097, cK968.K[4] ^ 903688189, ((cK968.K[4] + 520) ^ 94) - 903652553), lIlIIIIllllIIlI);
            return null;
        }
    }

    public static FilenameFilter a(FileRecordStoreManager lIlIIIIlIIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIlIIIIlIIlllll.f;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -25051;
        sArr[1] = -13218;
        sArr[2] = 21966;
        sArr[3] = -4045;
        sArr[4] = -5059;
        sArr[5] = 8202;
        sArr[6] = -12801;
        sArr[7] = 18982;
        sArr[8] = -4489;
        sArr[9] = 24810;
        sArr[10] = 11210;
        sArr[11] = -23903;
        sArr[12] = 28713;
        sArr[13] = -7632;
        sArr[14] = -9854;
        sArr[15] = -22657;
        sArr[16] = -10692;
        sArr[17] = 13446;
        sArr[18] = -8699;
        sArr[19] = 10298;
        sArr[20] = 21587;
        sArr[21] = 26730;
        sArr[22] = 13863;
        sArr[23] = -26008;
        sArr[24] = 26182;
        sArr[25] = -7970;
        sArr[26] = -3136;
        sArr[27] = -15750;
        sArr[28] = -6197;
        sArr[29] = -9770;
        sArr[30] = -18163;
        sArr[31] = 30509;
        sArr[32] = -6656;
        sArr[33] = -19323;
        sArr[34] = -10746;
        sArr[35] = 24605;
        sArr[36] = 9246;
        sArr[37] = -4011;
        sArr[38] = -31301;
        sArr[39] = 27245;
        sArr[40] = 11843;
        sArr[41] = -1866;
        sArr[42] = 1046;
        sArr[43] = 25197;
        sArr[44] = -4112;
        sArr[45] = 8728;
        sArr[46] = 26983;
        sArr[47] = 22391;
        sArr[48] = -24948;
        sArr[49] = 29744;
        sArr[50] = 30157;
        sArr[51] = 14502;
        sArr[52] = 31927;
        sArr[53] = 8375;
        sArr[54] = -23125;
        sArr[55] = 21117;
        sArr[56] = -12717;
        sArr[57] = 26822;
        sArr[58] = 13351;
        sArr[59] = -30083;
        sArr[60] = 28673;
        sArr[61] = 23049;
        sArr[62] = 16756;
        sArr[63] = 18292;
        sArr[64] = 7772;
        sArr[65] = 5216;
        sArr[66] = 1501;
        sArr[67] = -18284;
        sArr[68] = 25767;
        sArr[69] = -32568;
        sArr[70] = -31333;
        sArr[71] = 27228;
        sArr[72] = 15906;
        sArr[73] = -24365;
        sArr[74] = -9225;
        sArr[75] = 12876;
        sArr[76] = 20432;
        sArr[77] = -32265;
        sArr[78] = 2397;
        sArr[79] = 26460;
        sArr[80] = 28271;
        sArr[81] = -7083;
        sArr[82] = -31258;
        sArr[83] = -18295;
        sArr[84] = -23406;
        sArr[85] = 4300;
        sArr[86] = 23937;
        sArr[87] = -28060;
        sArr[88] = -456;
        sArr[89] = -7967;
        sArr[90] = 19421;
        sArr[91] = -25950;
        sArr[92] = 2106;
        sArr[93] = -26037;
        sArr[94] = 8494;
        sArr[95] = 1868;
        sArr[96] = -12737;
        sArr[97] = 27781;
        sArr[98] = 7670;
        sArr[99] = -32647;
        sArr[100] = 1156;
        sArr[101] = -22437;
        sArr[102] = 1521;
        sArr[103] = 27185;
        sArr[104] = -2425;
        sArr[105] = -9998;
        sArr[106] = -7208;
        sArr[107] = 12977;
        sArr[108] = 28749;
        sArr[109] = -24004;
        sArr[110] = -30405;
        sArr[111] = 3899;
        sArr[112] = -14768;
        sArr[113] = -29578;
        sArr[114] = 30225;
        sArr[115] = 22634;
        sArr[116] = -25446;
        sArr[117] = 8367;
        sArr[118] = -27282;
        sArr[119] = -19799;
        sArr[120] = 7935;
        sArr[121] = 10410;
        sArr[122] = -27821;
        sArr[123] = 27433;
        sArr[124] = 30528;
        sArr[125] = -26263;
        sArr[126] = -24142;
        sArr[127] = 16304;
        sArr[128] = -26939;
        sArr[129] = -31445;
        sArr[130] = 15820;
        sArr[131] = -7969;
        sArr[132] = 11403;
        sArr[133] = -3894;
        sArr[134] = 11614;
        sArr[135] = 696;
        sArr[136] = -26866;
        sArr[137] = -12097;
        sArr[138] = 23397;
        sArr[139] = 19258;
        sArr[140] = -22703;
        sArr[141] = 6490;
        sArr[142] = -25981;
        sArr[143] = -19295;
        sArr[144] = 7572;
        sArr[145] = 3929;
        sArr[146] = -18724;
        sArr[147] = -9265;
        sArr[148] = 18298;
        sArr[149] = -21670;
        sArr[150] = 11983;
        sArr[151] = -32376;
        sArr[152] = -674;
        sArr[153] = 13263;
        sArr[154] = 2357;
        sArr[155] = -20088;
        sArr[156] = 7331;
        sArr[157] = 23242;
        sArr[158] = -23935;
        sArr[159] = 21649;
        sArr[160] = -21082;
        sArr[161] = -28854;
        sArr[162] = 12007;
        sArr[163] = -19520;
        sArr[164] = -28821;
        sArr[165] = -5945;
        sArr[166] = 13629;
        sArr[167] = 23296;
        sArr[168] = 30422;
        sArr[169] = -10165;
        sArr[170] = 11193;
        sArr[171] = 21248;
        sArr[172] = 18328;
        sArr[173] = 8487;
        sArr[174] = 27146;
        sArr[175] = 8198;
        sArr[176] = 24349;
        sArr[177] = 17589;
        sArr[178] = -25260;
        sArr[179] = 313;
        sArr[180] = -12990;
        sArr[181] = 28886;
        sArr[182] = -19163;
        sArr[183] = 11007;
        sArr[184] = 14037;
        sArr[185] = -22464;
        sArr[186] = -1112;
        sArr[187] = 29439;
        sArr[188] = 32641;
        sArr[189] = 29038;
        sArr[190] = 457;
        sArr[191] = -14363;
        sArr[192] = -26918;
        sArr[193] = -23324;
        sArr[194] = -31389;
        sArr[195] = 22806;
        sArr[196] = 19753;
        sArr[197] = 12605;
        sArr[198] = -748;
        sArr[199] = -3377;
        sArr[200] = -16733;
        sArr[201] = 8237;
        sArr[202] = -1203;
        sArr[203] = 4772;
        sArr[204] = -212;
        sArr[205] = -3757;
        sArr[206] = -19962;
        sArr[207] = -16350;
        sArr[208] = 14036;
        sArr[209] = 19630;
        sArr[210] = 21837;
        sArr[211] = -14094;
        sArr[212] = -27398;
        sArr[213] = 30967;
        sArr[214] = -8944;
        sArr[215] = 27377;
        sArr[216] = -2297;
        sArr[217] = -30600;
        sArr[218] = -9366;
        sArr[219] = -7315;
        sArr[220] = -272;
        sArr[221] = -32489;
        sArr[222] = 6222;
        sArr[223] = -20898;
        sArr[224] = -22669;
        sArr[225] = 3479;
        sArr[226] = -25292;
        sArr[227] = 24869;
        sArr[228] = 25910;
        sArr[229] = 28982;
        sArr[230] = 15633;
        sArr[231] = -7324;
        sArr[232] = -28740;
        sArr[233] = 14893;
        sArr[234] = 17165;
        sArr[235] = -21636;
        sArr[236] = 9983;
        sArr[237] = 2310;
        sArr[238] = -4082;
        sArr[239] = -4577;
        sArr[240] = -2268;
        sArr[241] = 28058;
        sArr[242] = 15637;
        sArr[243] = 12638;
        sArr[244] = 15713;
        sArr[245] = -26241;
        sArr[246] = 9427;
        sArr[247] = 6930;
        sArr[248] = 30570;
        sArr[249] = -7653;
        sArr[250] = -15665;
        sArr[251] = 13204;
        sArr[252] = -22744;
        sArr[253] = -24287;
        sArr[254] = -10212;
        sArr[255] = -31206;
        sArr[256] = -8395;
        sArr[257] = -31353;
        sArr[258] = 19748;
        sArr[259] = -20149;
        sArr[260] = -29361;
        sArr[261] = -3694;
        sArr[262] = -17213;
        sArr[263] = -19676;
        sArr[264] = 26554;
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
