package org.microemu.applet;

import emu.bi;
import emu.cK968;
import java.applet.Applet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.StringTokenizer;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordComparator;
import javax.microedition.rms.RecordEnumeration;
import javax.microedition.rms.RecordFilter;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotFoundException;
import javax.microedition.rms.RecordStoreNotOpenException;
import netscape.javascript.JSObject;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;
import org.microemu.log.Logger;
import org.microemu.util.Base64Coder;
import org.microemu.util.ExtendedRecordListener;
import org.microemu.util.RecordStoreImpl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/applet/CookieRecordStoreManager.class */
public class CookieRecordStoreManager implements RecordStoreManager {
    public /* synthetic */ ExtendedRecordListener a = null;
    public /* synthetic */ Applet b;
    public /* synthetic */ HashMap d;
    public /* synthetic */ String e;
    public /* synthetic */ JSObject c;
    private static short[] fD = new short[226];

    @Override // org.microemu.RecordStoreManager
    public void saveChanges(RecordStoreImpl lIlIIlIIIIllIII) throws RecordStoreNotOpenException, IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        ByteArrayOutputStream lIlIIlIIIIlIlll = new ByteArrayOutputStream();
        DataOutputStream lIlIIlIIIIlIllI = new DataOutputStream(lIlIIlIIIIlIlll);
        lIlIIlIIIIllIII.write(lIlIIlIIIIlIllI);
        bi lIlIIlIIIIlIlIl = new bi(this, Base64Coder.encode(lIlIIlIIIIlIlll.toByteArray()));
        bi lIlIIlIIIIlIlII = (bi) this.d.get(lIlIIlIIIIllIII.getName());
        if (lIlIIlIIIIlIlII != null) {
            a(lIlIIlIIIIllIII.getName(), lIlIIlIIIIlIlII);
        }
        this.d.put(lIlIIlIIIIllIII.getName(), lIlIIlIIIIlIlIl);
        String[] lIlIIlIIIIlIIll = lIlIIlIIIIlIlIl.a();
        if (lIlIIlIIIIlIIll.length == ((cK968.K[11] + 249) ^ 885) - 790947334) {
            this.c.setMember(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688618, cK968.K[14] - 586605690), mS(cK968.K[5] - 1168746785, cK968.K[4] - 903688165, cK968.K[7] ^ 249644300) + lIlIIlIIIIllIII.getName() + mS(((cK968.K[12] ^ 401) + 864) ^ 1055414152, ((cK968.K[6] + 244) ^ 242) - 368121912, ((cK968.K[6] + 388) ^ 247) - 368078854) + lIlIIlIIIIlIIll[(-1518186691) + cK968.K[9]] + this.e);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            int lIlIIlIIIIllIlI = cK968.K[3] ^ 954838593;
            while (lIlIIlIIIIllIlI < lIlIIlIIIIlIIll.length) {
                this.c.setMember(mS(cK968.K[13] - 570463775, ((cK968.K[2] + 714) ^ 165) - 1318589265, cK968.K[12] ^ 1055456588), lIlIIlIIIIllIlI + lIlIIlIIIIllIII.getName() + mS(cK968.K[9] - 1518186684, ((cK968.K[9] ^ 808) + 936) ^ 1518188433, ((cK968.K[0] + 194) ^ 441) - 1240712124) + lIlIIlIIIIlIIll[lIlIIlIIIIllIlI] + this.e);
                lIlIIlIIIIllIlI++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        System.out.println(mS((-570463766) + cK968.K[13], cK968.K[6] ^ 368121817, ((cK968.K[15] ^ 262) + 4) ^ 503768307) + lIlIIlIIIIllIII.getName() + mS(((cK968.K[7] ^ 553) + 602) ^ 249688504, ((cK968.K[15] ^ 799) + 720) ^ 503729912, ((cK968.K[10] ^ 391) + 502) ^ 221345129) + lIlIIlIIIIlIlIl.a().length + mS(((cK968.K[5] ^ 574) + 734) ^ 1168748015, cK968.K[7] ^ 249687420, ((cK968.K[7] + 201) ^ 595) - 249643274));
    }

    public void a(String lIlIIIllllllIIl, bi lIlIIIllllllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String[] strArrA = lIlIIIllllllIII.a();
        if (strArrA.length == ((cK968.K[11] + 249) ^ 885) - 790947334) {
            this.c.setMember(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688618, cK968.K[14] - 586605690), mS(cK968.K[5] - 1168746785, cK968.K[4] - 903688165, cK968.K[7] ^ 249644300) + lIlIIIllllllIIl + mS(((cK968.K[12] ^ 401) + 864) ^ 1055414166, ((cK968.K[6] + 244) ^ 242) - 368121912, ((cK968.K[6] + 388) ^ 247) - 368078444));
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            int lIlIIIllllllIll = (-1518186691) + cK968.K[9];
            while (lIlIIIllllllIll < strArrA.length) {
                this.c.setMember(mS(cK968.K[3] ^ 954838593, cK968.K[13] - 570463769, ((cK968.K[2] + 714) ^ 165) - 1318546021), lIlIIIllllllIll + lIlIIIllllllIIl + mS(cK968.K[12] ^ 1055413671, cK968.K[9] - 1518186689, ((cK968.K[9] ^ 808) + 936) ^ 1518148816));
                lIlIIIllllllIll++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        System.out.println(mS(((cK968.K[0] + 194) ^ 441) - 1240755530, (-570463761) + cK968.K[13], cK968.K[6] ^ 368163749) + lIlIIIllllllIIl);
    }

    @Override // org.microemu.RecordStoreManager
    public void setRecordListener(ExtendedRecordListener lIlIIIllllIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = lIlIIIllllIlllI;
        }
    }

    public CookieRecordStoreManager(Applet lIlIIlIlIIIIIll) {
        this.b = lIlIIlIlIIIIIll;
        Calendar.getInstance().add(((cK968.K[11] + 249) ^ 885) - 790947334, cK968.K[4] ^ 903688167);
        new SimpleDateFormat(mS(((cK968.K[4] + 520) ^ 94) - 903688583, cK968.K[14] - 586648914, cK968.K[5] - 1168701900));
        this.e = mS(cK968.K[4] - 903688099, cK968.K[7] ^ 249687407, ((cK968.K[12] ^ 401) + 864) ^ 1055454218);
        System.out.println(mS(((cK968.K[6] + 244) ^ 242) - 368121829, ((cK968.K[6] + 388) ^ 247) - 368122261, (-1518144012) + cK968.K[9]) + this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean, int] */
    @Override // org.microemu.RecordStoreManager
    public RecordStore openRecordStore(String lIlIIlIIIllIIIl, boolean lIlIIlIIIllIIII) throws RecordStoreNotFoundException, IOException {
        RecordStoreImpl lIlIIlIIIlIlllI;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        bi biVar = (bi) this.d.get(lIlIIlIIIllIIIl);
        if (biVar != null) {
            int lIlIIlIIIllIlIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
            int lIlIIlIIIllIlII = cK968.K[4] ^ 903688166;
            while (lIlIIlIIIllIlII < biVar.a.length) {
                lIlIIlIIIllIlIl += biVar.a[lIlIIlIIIllIlII].length();
                lIlIIlIIIllIlII++;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            char[] cArr = new char[lIlIIlIIIllIlIl];
            int lIlIIlIIIlllIIl = ((cK968.K[4] + 520) ^ 94) - 903688624;
            int lIlIIlIIIlllIll = cK968.K[14] - 586648940;
            while (lIlIIlIIIlllIll < biVar.a.length) {
                System.out.println(mS(cK968.K[5] - 1168746680, cK968.K[4] - 903688153, cK968.K[7] ^ 249648383) + lIlIIlIIIlllIll + mS(((cK968.K[12] ^ 401) + 864) ^ 1055414259, ((cK968.K[6] + 244) ^ 242) - 368121913, ((cK968.K[6] + 388) ^ 247) - 368074800) + lIlIIlIIIlllIIl + mS((-1518186567) + cK968.K[9], cK968.K[3] ^ 954838592, cK968.K[13] - 570416288) + lIlIIlIIIllIlIl + mS(((cK968.K[2] + 714) ^ 165) - 1318589147, cK968.K[12] ^ 1055413695, cK968.K[9] - 1518139204) + biVar.a[lIlIIlIIIlllIll].length());
                System.arraycopy(biVar.a[lIlIIlIIIlllIll].toCharArray(), ((cK968.K[9] ^ 808) + 936) ^ 1518188435, cArr, lIlIIlIIIlllIIl, biVar.a[lIlIIlIIIlllIll].length());
                lIlIIlIIIlllIIl += biVar.a[lIlIIlIIIlllIll].length();
                lIlIIlIIIlllIll++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            byte[] lIlIIlIIIlllIII = Base64Coder.decode(cArr);
            lIlIIlIIIlIlllI = new RecordStoreImpl(this, new DataInputStream(new ByteArrayInputStream(lIlIIlIIIlllIII)));
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
            System.out.println(mS(((cK968.K[0] + 194) ^ 441) - 1240755432, (-570463758) + cK968.K[13], cK968.K[6] ^ 368159744) + lIlIIlIIIllIIIl + mS(((cK968.K[15] ^ 262) + 4) ^ 503729697, ((cK968.K[7] ^ 553) + 602) ^ 249688492, ((cK968.K[15] ^ 799) + 720) ^ 503768366) + biVar.a().length + mS(((cK968.K[10] ^ 391) + 502) ^ 221372069, ((cK968.K[5] ^ 574) + 734) ^ 1168748022, cK968.K[7] ^ 249644662));
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            if (!lIlIIlIIIllIIII) {
                throw new RecordStoreNotFoundException(lIlIIlIIIllIIIl);
            }
            lIlIIlIIIlIlllI = new RecordStoreImpl(this, lIlIIlIIIllIIIl);
            System.out.println(mS(((cK968.K[7] + 201) ^ 595) - 249686936, cK968.K[13] - 570463758, ((cK968.K[2] + 110) ^ 745) - 1318541227) + lIlIIlIIIllIIIl + mS(((cK968.K[7] ^ 748) + 697) ^ 249688668, cK968.K[3] ^ 954838595, ((cK968.K[2] + 230) ^ 977) - 1318544907) + biVar + mS(((cK968.K[7] + 871) ^ 141) - 249688145, ((cK968.K[10] ^ 984) + 912) ^ 221372969, (-1168703004) + cK968.K[5]));
        }
        lIlIIlIIIlIlllI.setOpen(cK968.K[9] - 1518186690);
        if (this.a != null) {
            lIlIIlIIIlIlllI.addRecordListener(this.a);
        }
        fireRecordStoreListener(((cK968.K[5] ^ 598) + 452) ^ 1168747837, lIlIIlIIIllIIIl);
        return lIlIIlIIIlIlllI;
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
        Iterator lIlIIlIIllIllIl = this.d.keySet().iterator();
        while (lIlIIlIIllIllIl.hasNext()) {
            try {
                deleteRecordStore((String) lIlIIlIIllIllIl.next());
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (RecordStoreException lIlIIlIIllIllll) {
                Logger.error((Throwable) lIlIIlIIllIllll);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        System.out.println(mS(((cK968.K[11] + 249) ^ 885) - 790947193, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903639987));
    }

    @Override // org.microemu.RecordStoreManager
    public void init(MicroEmulator microEmulator) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // org.microemu.RecordStoreManager
    public String getName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getClass().toString();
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

    public void init() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.c = (JSObject) JSObject.getWindow(this.b).getMember(mS(((cK968.K[11] + 249) ^ 885) - 790947180, cK968.K[4] ^ 903688174, ((cK968.K[4] + 520) ^ 94) - 903639857));
        this.d = new HashMap();
        String lIlIIlIIlIlIlll = (String) this.c.getMember(mS(cK968.K[14] - 586648940, cK968.K[5] - 1168746785, cK968.K[4] - 903644916));
        if (lIlIIlIIlIlIlll != null) {
            StringTokenizer lIlIIlIIlIllIlI = new StringTokenizer(lIlIIlIIlIlIlll, mS(cK968.K[7] ^ 249687518, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368072984));
            while (lIlIIlIIlIllIlI.hasMoreTokens()) {
                String strTrim = lIlIIlIIlIllIlI.nextToken().trim();
                int iIndexOf = strTrim.indexOf(mS(((cK968.K[6] + 388) ^ 247) - 368122123, (-1518186690) + cK968.K[9], cK968.K[3] ^ 954798342));
                if (iIndexOf != cK968.K[13] - 570463776 && strTrim.charAt(iIndexOf + (((cK968.K[2] + 714) ^ 165) - 1318589270)) == (cK968.K[12] ^ 1055413727)) {
                    String strSubstring = strTrim.substring(cK968.K[9] - 1518186691, ((cK968.K[9] ^ 808) + 936) ^ 1518188434);
                    String lIlIIlIIlIllllI = strTrim.substring(((cK968.K[0] + 194) ^ 441) - 1240755556, iIndexOf).trim();
                    bi biVar = (bi) this.d.get(lIlIIlIIlIllllI);
                    bi lIlIIlIIlIlllIl = biVar;
                    if (biVar == null) {
                        lIlIIlIIlIlllIl = new bi(this);
                        this.d.put(lIlIIlIIlIllllI, lIlIIlIIlIlllIl);
                    }
                    if (strSubstring.equals(mS((-570463769) + cK968.K[13], cK968.K[6] ^ 368121813, ((cK968.K[15] ^ 262) + 4) ^ 503768646))) {
                        lIlIIlIIlIlllIl.a(((cK968.K[7] ^ 553) + 602) ^ 249688494, strTrim.substring(iIndexOf + (((cK968.K[15] ^ 799) + 720) ^ 503729912)));
                        int i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        try {
                            lIlIIlIIlIlllIl.a(Integer.parseInt(strSubstring), strTrim.substring(iIndexOf + (((cK968.K[10] ^ 391) + 502) ^ 221372095)));
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } catch (NumberFormatException e) {
                        }
                    }
                    System.out.println(mS(((cK968.K[5] ^ 574) + 734) ^ 1168747858, cK968.K[7] ^ 249687419, ((cK968.K[7] + 201) ^ 595) - 249641802) + strTrim.substring(cK968.K[13] - 570463775, iIndexOf) + mS(((cK968.K[2] + 110) ^ 745) - 1318589140, ((cK968.K[7] ^ 748) + 697) ^ 249688651, cK968.K[3] ^ 954801675) + strTrim.substring(iIndexOf + (((cK968.K[2] + 230) ^ 977) - 1318588893)) + mS(((cK968.K[7] + 871) ^ 141) - 249688145, ((cK968.K[10] ^ 984) + 912) ^ 221372969, (-1168703004) + cK968.K[5]));
                }
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        System.out.println(mS(cK968.K[9] - 1518186526, ((cK968.K[5] ^ 598) + 452) ^ 1168747827, cK968.K[12] ^ 1055450485) + this.d.size());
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
        System.out.println(mS(((cK968.K[11] + 249) ^ 885) - 790947163, cK968.K[4] ^ 903688183, ((cK968.K[4] + 520) ^ 94) - 903642897));
        String[] strArr = (String[]) this.d.keySet().toArray();
        String[] lIlIIlIIlIIlIIl = strArr;
        if (strArr.length == 0) {
            lIlIIlIIlIIlIIl = null;
        }
        return lIlIIlIIlIIlIIl;
    }

    @Override // org.microemu.RecordStoreManager
    public void fireRecordStoreListener(int lIlIIIllllIIlll, String lIlIIIllllIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.a != null) {
            this.a.recordStoreEvent(lIlIIIllllIIlll, System.currentTimeMillis(), lIlIIIllllIIllI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.microemu.RecordStoreManager
    public int getSizeAvailable(RecordStoreImpl recordStoreImpl) throws RecordStoreNotOpenException, InvalidRecordIDException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlIIlIIIIIIlII = (((cK968.K[11] + 249) ^ 885) - 790931975) - recordStoreImpl.getHeaderSize();
        RecordEnumeration recordEnumerationEnumerateRecords = recordStoreImpl.enumerateRecords((RecordFilter) null, (RecordComparator) null, cK968.K[4] ^ 903688166);
        while (recordEnumerationEnumerateRecords.hasNextElement()) {
            lIlIIlIIIIIIlII -= recordEnumerationEnumerateRecords.nextRecord().length + recordStoreImpl.getRecordHeaderSize();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        System.out.println(mS(((cK968.K[4] + 520) ^ 94) - 903688435, cK968.K[14] - 586648922, cK968.K[5] - 1168700672) + lIlIIlIIIIIIlII);
        return lIlIIlIIIIIIlII;
    }

    @Override // org.microemu.RecordStoreManager
    public void deleteRecordStore(String lIlIIlIIlllIlll) throws RecordStoreNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        bi biVar = (bi) this.d.get(lIlIIlIIlllIlll);
        if (biVar == null) {
            throw new RecordStoreNotFoundException(lIlIIlIIlllIlll);
        }
        a(lIlIIlIIlllIlll, biVar);
        this.d.remove(lIlIIlIIlllIlll);
        fireRecordStoreListener(((cK968.K[11] + 249) ^ 885) - 790947325, lIlIIlIIlllIlll);
        System.out.println(mS(cK968.K[4] ^ 903687977, ((cK968.K[4] + 520) ^ 94) - 903688605, cK968.K[14] - 586601880) + lIlIIlIIlllIlll);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 24100;
        sArr[1] = -21410;
        sArr[2] = -16931;
        sArr[3] = 10338;
        sArr[4] = 3179;
        sArr[5] = 30791;
        sArr[6] = -4610;
        sArr[7] = 18983;
        sArr[8] = -8581;
        sArr[9] = -24365;
        sArr[10] = 5067;
        sArr[11] = 27282;
        sArr[12] = -10210;
        sArr[13] = -7652;
        sArr[14] = -9869;
        sArr[15] = 22383;
        sArr[16] = 20122;
        sArr[17] = -31676;
        sArr[18] = -18975;
        sArr[19] = 16456;
        sArr[20] = 11333;
        sArr[21] = -1955;
        sArr[22] = 1505;
        sArr[23] = 12866;
        sArr[24] = -31110;
        sArr[25] = -5923;
        sArr[26] = -31809;
        sArr[27] = -11709;
        sArr[28] = 24535;
        sArr[29] = -5648;
        sArr[30] = 26933;
        sArr[31] = 30545;
        sArr[32] = -25012;
        sArr[33] = 7359;
        sArr[34] = 28219;
        sArr[35] = 14362;
        sArr[36] = 11293;
        sArr[37] = 18497;
        sArr[38] = -16902;
        sArr[39] = 4665;
        sArr[40] = -18797;
        sArr[41] = -5890;
        sArr[42] = -1120;
        sArr[43] = 10871;
        sArr[44] = 22520;
        sArr[45] = 16899;
        sArr[46] = -3752;
        sArr[47] = 10312;
        sArr[48] = 7995;
        sArr[49] = -21350;
        sArr[50] = -17131;
        sArr[51] = -5871;
        sArr[52] = 32032;
        sArr[53] = -30464;
        sArr[54] = 7547;
        sArr[55] = 19246;
        sArr[56] = -2298;
        sArr[57] = 15;
        sArr[58] = 4975;
        sArr[59] = 21192;
        sArr[60] = -8374;
        sArr[61] = -22159;
        sArr[62] = -32218;
        sArr[63] = 8248;
        sArr[64] = 28493;
        sArr[65] = 17545;
        sArr[66] = -31450;
        sArr[67] = -1937;
        sArr[68] = 5232;
        sArr[69] = 18543;
        sArr[70] = -16951;
        sArr[71] = 8828;
        sArr[72] = -444;
        sArr[73] = -5901;
        sArr[74] = -13274;
        sArr[75] = 2563;
        sArr[76] = -107;
        sArr[77] = -18002;
        sArr[78] = 14707;
        sArr[79] = -12397;
        sArr[80] = -29046;
        sArr[81] = 21632;
        sArr[82] = 30205;
        sArr[83] = 8280;
        sArr[84] = 5215;
        sArr[85] = -26498;
        sArr[86] = 28056;
        sArr[87] = 14969;
        sArr[88] = 28223;
        sArr[89] = -14096;
        sArr[90] = -17388;
        sArr[91] = -11672;
        sArr[92] = 24557;
        sArr[93] = -26226;
        sArr[94] = 26979;
        sArr[95] = 22367;
        sArr[96] = -27062;
        sArr[97] = -25459;
        sArr[98] = -18935;
        sArr[99] = 14464;
        sArr[100] = -7021;
        sArr[101] = 10255;
        sArr[102] = -505;
        sArr[103] = -13751;
        sArr[104] = -14705;
        sArr[105] = 2304;
        sArr[106] = 11236;
        sArr[107] = -5447;
        sArr[108] = 26685;
        sArr[109] = -11779;
        sArr[110] = -28364;
        sArr[111] = 8118;
        sArr[112] = -22853;
        sArr[113] = 17648;
        sArr[114] = -661;
        sArr[115] = -3854;
        sArr[116] = 19693;
        sArr[117] = -12056;
        sArr[118] = -4662;
        sArr[119] = -21829;
        sArr[120] = 22273;
        sArr[121] = 4202;
        sArr[122] = 27492;
        sArr[123] = 31529;
        sArr[124] = 28519;
        sArr[125] = 8557;
        sArr[126] = 31172;
        sArr[127] = 6068;
        sArr[128] = 11945;
        sArr[129] = 19758;
        sArr[130] = 5546;
        sArr[131] = 24803;
        sArr[132] = 9460;
        sArr[133] = -14164;
        sArr[134] = -8857;
        sArr[135] = 8859;
        sArr[136] = 32496;
        sArr[137] = 8355;
        sArr[138] = -21693;
        sArr[139] = -11494;
        sArr[140] = 3996;
        sArr[141] = -9889;
        sArr[142] = -22137;
        sArr[143] = 26519;
        sArr[144] = 28332;
        sArr[145] = -23278;
        sArr[146] = 11693;
        sArr[147] = -7994;
        sArr[148] = 5334;
        sArr[149] = 10519;
        sArr[150] = 30026;
        sArr[151] = -9571;
        sArr[152] = 9971;
        sArr[153] = 4262;
        sArr[154] = 23364;
        sArr[155] = 4819;
        sArr[156] = 32615;
        sArr[157] = 2400;
        sArr[158] = 10693;
        sArr[159] = 8129;
        sArr[160] = 11996;
        sArr[161] = -6866;
        sArr[162] = 9675;
        sArr[163] = -16246;
        sArr[164] = -7036;
        sArr[165] = 10444;
        sArr[166] = -31417;
        sArr[167] = -5382;
        sArr[168] = 30416;
        sArr[169] = -4031;
        sArr[170] = 13217;
        sArr[171] = -9568;
        sArr[172] = 28474;
        sArr[173] = 16691;
        sArr[174] = 4632;
        sArr[175] = -4076;
        sArr[176] = -24786;
        sArr[177] = -23359;
        sArr[178] = -27298;
        sArr[179] = -20155;
        sArr[180] = 7392;
        sArr[181] = -22300;
        sArr[182] = -27332;
        sArr[183] = -5346;
        sArr[184] = 30388;
        sArr[185] = 6245;
        sArr[186] = -23655;
        sArr[187] = -11554;
        sArr[188] = 24328;
        sArr[189] = -1774;
        sArr[190] = 31191;
        sArr[191] = 10227;
        sArr[192] = 28397;
        sArr[193] = 3312;
        sArr[194] = -31379;
        sArr[195] = 10532;
        sArr[196] = 15664;
        sArr[197] = 28898;
        sArr[198] = 23841;
        sArr[199] = 19164;
        sArr[200] = 5810;
        sArr[201] = -14243;
        sArr[202] = -15483;
        sArr[203] = 25308;
        sArr[204] = 8028;
        sArr[205] = -28415;
        sArr[206] = -11800;
        sArr[207] = 12228;
        sArr[208] = 26345;
        sArr[209] = -21261;
        sArr[210] = -6798;
        sArr[211] = 10471;
        sArr[212] = 25856;
        sArr[213] = -10019;
        sArr[214] = -6701;
        sArr[215] = -27986;
        sArr[216] = -18700;
        sArr[217] = -10137;
        sArr[218] = 27463;
        sArr[219] = 4895;
        sArr[220] = 28582;
        sArr[221] = -20019;
        sArr[222] = -9728;
        sArr[223] = -22604;
        sArr[224] = 7867;
        sArr[225] = 19685;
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
