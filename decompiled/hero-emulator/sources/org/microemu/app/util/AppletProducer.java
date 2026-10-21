package org.microemu.app.util;

import emu.cK968;
import emu.class_aY;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarInputStream;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;
import org.microemu.app.classloader.ClassPreprocessor;
import org.microemu.app.classloader.ExtensionsClassLoader;
import org.microemu.app.classloader.InstrumentationConfig;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/AppletProducer.class */
public class AppletProducer {
    public static /* synthetic */ Class a;
    public static /* synthetic */ Class b;
    private static short[] fD = new short[975];

    static {
        mS_i0(fD);
        mS_i1(fD);
    }

    public static void createHtml(File lIlllIlIllllIll, DeviceImpl lIlllIlIllllIlI, String lIlllIlIllllIIl, File lIlllIlIllllIII, File lIlllIlIlllIlll, File lIlllIlIlllIllI) throws IOException {
        int lIlllIlIlllIlIl;
        int lIlllIlIlllIlII;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (((DeviceDisplayImpl) lIlllIlIllllIlI.getDeviceDisplay()).isResizable()) {
            lIlllIlIlllIlIl = lIlllIlIllllIlI.getDeviceDisplay().getFullWidth();
            lIlllIlIlllIlII = lIlllIlIllllIlI.getDeviceDisplay().getFullHeight();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIlllIlIlllIlIl = lIlllIlIllllIlI.getNormalImage().getWidth();
            lIlllIlIlllIlII = lIlllIlIllllIlI.getNormalImage().getHeight();
        }
        FileWriter lIlllIlIlllIIll = null;
        try {
            FileWriter fileWriter = new FileWriter(lIlllIlIllllIll);
            lIlllIlIlllIIll = fileWriter;
            fileWriter.write("");
            lIlllIlIlllIIll.write(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688103, ((cK968.K[4] + 520) ^ 94) - 903644509));
            lIlllIlIlllIIll.write(mS(cK968.K[14] - 586648875, cK968.K[5] - 1168746784, cK968.K[4] - 903646844));
            lIlllIlIlllIIll.write(mS(cK968.K[7] ^ 249687349, ((cK968.K[12] ^ 401) + 864) ^ 1055414151, ((cK968.K[6] + 244) ^ 242) - 368080058));
            lIlllIlIlllIIll.write(mS(((cK968.K[6] + 388) ^ 247) - 368122207, (-1518186660) + cK968.K[9], cK968.K[3] ^ 954796828));
            lIlllIlIlllIIll.write(mS(cK968.K[13] - 570463664, ((cK968.K[2] + 714) ^ 165) - 1318589262, cK968.K[12] ^ 1055452552));
            lIlllIlIlllIIll.write(mS(cK968.K[9] - 1518186571, ((cK968.K[9] ^ 808) + 936) ^ 1518188443, ((cK968.K[0] + 194) ^ 441) - 1240708085));
            lIlllIlIlllIIll.write(mS((-570463647) + cK968.K[13], cK968.K[6] ^ 368121854, ((cK968.K[15] ^ 262) + 4) ^ 503771945));
            lIlllIlIlllIIll.write(mS(((cK968.K[7] ^ 553) + 602) ^ 249688324, ((cK968.K[15] ^ 799) + 720) ^ 503729905, ((cK968.K[10] ^ 391) + 502) ^ 221343582) + lIlllIlIlllIlIl + mS(((cK968.K[5] ^ 574) + 734) ^ 1168747842, cK968.K[7] ^ 249687415, ((cK968.K[7] + 201) ^ 595) - 249641390) + lIlllIlIlllIlII + mS(cK968.K[13] - 570463584, ((cK968.K[2] + 110) ^ 745) - 1318589309, ((cK968.K[7] ^ 748) + 697) ^ 249643275));
            lIlllIlIlllIIll.write(mS(cK968.K[3] ^ 954838656, ((cK968.K[2] + 230) ^ 977) - 1318588882, ((cK968.K[7] + 871) ^ 141) - 249641997) + lIlllIlIlllIlll.getName() + mS(((cK968.K[10] ^ 984) + 912) ^ 221373158, (-1168746790) + cK968.K[5], cK968.K[9] - 1518140266));
            if (lIlllIlIlllIllI != null) {
                lIlllIlIlllIIll.write(lIlllIlIlllIllI.getName() + mS(((cK968.K[5] ^ 598) + 452) ^ 1168748027, cK968.K[12] ^ 1055413695, cK968.K[9] ^ 1518142874));
            }
            lIlllIlIlllIIll.write(lIlllIlIllllIII.getName() + mS(((cK968.K[5] ^ 247) + 229) ^ 1168747130, ((cK968.K[14] + 653) ^ 333) - 586649265, ((cK968.K[12] + 434) ^ 403) - 1055367231));
            lIlllIlIlllIIll.write(mS(cK968.K[7] - 249687211, cK968.K[4] - 903688135, ((cK968.K[8] + 526) ^ 443) - 406576916) + lIlllIlIllllIIl + mS(((cK968.K[2] + 374) ^ 28) - 1318588851, ((cK968.K[0] + 905) ^ 804) - 1240755332, ((cK968.K[7] + 448) ^ 742) - 249640759));
            if (lIlllIlIllllIlI.getDescriptorLocation() != null) {
                lIlllIlIlllIIll.write(mS(cK968.K[6] ^ 368121637, cK968.K[15] ^ 503729962, ((cK968.K[6] ^ 601) + 152) ^ 368155527) + lIlllIlIllllIlI.getDescriptorLocation() + mS((-1055413487) + cK968.K[12], (-586648937) + cK968.K[14], cK968.K[9] ^ 1518143079));
            }
            lIlllIlIlllIIll.write(mS(cK968.K[15] ^ 503729701, ((cK968.K[1] ^ 30) + 292) ^ 740172917, ((cK968.K[4] ^ 742) + 309) ^ 903720577));
            lIlllIlIlllIIll.write(mS((-1168746507) + cK968.K[5], (-368121803) + cK968.K[6], cK968.K[5] - 1168713712));
            lIlllIlIlllIIll.write(mS(((cK968.K[5] ^ 211) + 1000) ^ 1168747769, cK968.K[1] ^ 740172611, cK968.K[11] ^ 790914568));
            IOUtils.closeQuietly(lIlllIlIlllIIll);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th) {
            IOUtils.closeQuietly(lIlllIlIlllIIll);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    public static void createMidlet(URL lIlllIlIlIIlllI, File lIlllIlIlIIllIl) {
        JarOutputStream lIlllIlIlIIlIlI;
        Class clsA;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        InstrumentationConfig instrumentationConfig = new InstrumentationConfig();
        instrumentationConfig.setEnhanceThreadCreation(((cK968.K[11] + 249) ^ 885) - 790947334);
        try {
            try {
                JarInputStream lIlllIlIlIIllII = new JarInputStream(lIlllIlIlIIlllI.openStream());
                Manifest lIlllIlIlIlIIlI = lIlllIlIlIIllII.getManifest();
                if (lIlllIlIlIlIIlI == null) {
                    lIlllIlIlIIlIlI = new JarOutputStream(new FileOutputStream(lIlllIlIlIIllIl));
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    lIlllIlIlIIlIlI = new JarOutputStream(new FileOutputStream(lIlllIlIlIIllIl), lIlllIlIlIlIIlI);
                }
                byte[] lIlllIlIlIlIIIl = new byte[cK968.K[4] ^ 903687142];
                while (true) {
                    JarEntry nextJarEntry = lIlllIlIlIIllII.getNextJarEntry();
                    if (nextJarEntry == null) {
                        if (a == null) {
                            clsA = a(mS(((cK968.K[4] + 520) ^ 94) - 903688323, cK968.K[14] - 586648904, cK968.K[5] - 1168712314));
                            a = clsA;
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            clsA = a;
                        }
                        URL lIlllIlIlIllIIl = clsA.getResource(mS(cK968.K[4] - 903687829, cK968.K[7] ^ 249687403, ((cK968.K[12] ^ 401) + 864) ^ 1055444312));
                        if (lIlllIlIlIllIIl == null) {
                            Logger.error(mS(cK968.K[13] - 570463389, ((cK968.K[2] + 714) ^ 165) - 1318589216, cK968.K[12] ^ 1055442657));
                            IOUtils.closeQuietly(lIlllIlIlIIllII);
                            IOUtils.closeQuietly((InputStream) null);
                            IOUtils.closeQuietly(lIlllIlIlIIlIlI);
                            return;
                        }
                        JarInputStream lIlllIlIlIIlIll = new JarInputStream(lIlllIlIlIllIIl.openStream());
                        while (true) {
                            JarEntry nextJarEntry2 = lIlllIlIlIIlIll.getNextJarEntry();
                            if (nextJarEntry2 == null) {
                                IOUtils.closeQuietly(lIlllIlIlIIllII);
                                IOUtils.closeQuietly(lIlllIlIlIIlIll);
                                IOUtils.closeQuietly(lIlllIlIlIIlIlI);
                                return;
                            } else if (nextJarEntry2.getName().equals(mS(((cK968.K[6] + 244) ^ 242) - 368121555, ((cK968.K[6] + 388) ^ 247) - 368122260, (-1518146399) + cK968.K[9]))) {
                                lIlllIlIlIIlIlI.putNextEntry(new JarEntry(nextJarEntry2.getName()));
                                while (true) {
                                    int i4 = lIlllIlIlIIlIll.read(lIlllIlIlIlIIIl);
                                    if (i4 <= 0) {
                                        break;
                                    }
                                    lIlllIlIlIIlIlI.write(lIlllIlIlIlIIIl, cK968.K[3] ^ 954838593, i4);
                                    int i5 = cK968.K[1];
                                    if (((i5 * (i5 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                }
                            }
                        }
                    } else if (!nextJarEntry.isDirectory()) {
                        String lIlllIlIlIlIlIl = nextJarEntry.getName();
                        int lIlllIlIlIlIlll = cK968.K[9] - 1518186691;
                        int lIlllIlIlIlIlII = lIlllIlIlIlIIIl.length;
                        while (true) {
                            int lIlllIlIlIlIlII2 = lIlllIlIlIIllII.read(lIlllIlIlIlIIIl, lIlllIlIlIlIlll, lIlllIlIlIlIlII);
                            if (lIlllIlIlIlIlII2 <= 0) {
                                byte[] lIlllIlIlIlIIll = lIlllIlIlIlIIIl;
                                int lIlllIlIlIlIlII3 = lIlllIlIlIlIlll;
                                if (lIlllIlIlIlIlIl.endsWith(mS(((cK968.K[7] ^ 553) + 602) ^ 249688087, ((cK968.K[15] ^ 799) + 720) ^ 503729916, ((cK968.K[10] ^ 391) + 502) ^ 221328914))) {
                                    byte[] bArrInstrument = ClassPreprocessor.instrument(new ByteArrayInputStream(lIlllIlIlIlIIIl, ((cK968.K[5] ^ 574) + 734) ^ 1168748023, lIlllIlIlIlIlll), instrumentationConfig);
                                    lIlllIlIlIlIIll = bArrInstrument;
                                    lIlllIlIlIlIlII3 = bArrInstrument.length;
                                }
                                lIlllIlIlIIlIlI.putNextEntry(new JarEntry(lIlllIlIlIlIlIl));
                                lIlllIlIlIIlIlI.write(lIlllIlIlIlIIll, cK968.K[7] ^ 249687421, lIlllIlIlIlIlII3);
                                int i6 = cK968.K[1];
                                if (((i6 * (i6 + 1)) & 1) == 0) {
                                    break;
                                } else {
                                    throw null;
                                }
                            }
                            lIlllIlIlIlIlll += lIlllIlIlIlIlII2;
                            lIlllIlIlIlIlII = ((cK968.K[9] ^ 808) + 936) ^ 1518187411;
                            if (lIlllIlIlIlIlll + (((cK968.K[0] + 194) ^ 441) - 1240754533) > lIlllIlIlIlIIIl.length) {
                                byte[] bArr = new byte[lIlllIlIlIlIlll + (-570462751) + cK968.K[13]];
                                System.arraycopy(lIlllIlIlIlIIIl, cK968.K[6] ^ 368121812, bArr, ((cK968.K[15] ^ 262) + 4) ^ 503729719, lIlllIlIlIlIIIl.length);
                                lIlllIlIlIlIIIl = bArr;
                                int i7 = cK968.K[1];
                                if (((i7 * (i7 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                        }
                    }
                }
            } catch (FileNotFoundException lIlllIlIlIlIIII) {
                throw new RuntimeException(lIlllIlIlIlIIII);
            } catch (Throwable lIlllIlIlIIllll) {
                throw new RuntimeException(lIlllIlIlIIllll);
            }
        } catch (Throwable th) {
            IOUtils.closeQuietly((InputStream) null);
            IOUtils.closeQuietly((InputStream) null);
            IOUtils.closeQuietly((OutputStream) null);
            throw th;
        }
    }

    public static void main(String[] lIlllIlIIIllllI) {
        Class clsA;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String lIlllIlIIIlllIl = null;
        File lIlllIlIIIlllII = null;
        File lIlllIlIIIllIll = null;
        File lIlllIlIIIllIlI = null;
        File lIlllIlIIIllIIl = null;
        File lIlllIlIIIllIII = null;
        File lIlllIlIIIlIlll = null;
        File lIlllIlIIIlIllI = null;
        ArrayList arrayList = new ArrayList();
        int lIlllIlIIlIlIIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIlllIlIIlIlIIl < lIlllIlIIIllllI.length) {
            arrayList.add(lIlllIlIIIllllI[lIlllIlIIlIlIIl]);
            lIlllIlIIlIlIIl++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String lIlllIlIIlIlIII = (String) it.next();
            it.remove();
            if (lIlllIlIIlIlIII.equals(mS(cK968.K[4] ^ 903687769, ((cK968.K[4] + 520) ^ 94) - 903688618, cK968.K[14] - 586589151)) || lIlllIlIIlIlIII.equals(mS(cK968.K[5] - 1168746338, cK968.K[4] - 903688161, cK968.K[7] ^ 249627685))) {
                System.out.println(mS(((cK968.K[2] + 230) ^ 977) - 1318588331, ((cK968.K[7] + 871) ^ 141) - 249687845, ((cK968.K[10] ^ 984) + 912) ^ 221324088));
                System.exit((-1168746791) + cK968.K[5]);
            } else if (lIlllIlIIlIlIII.equals(mS(((cK968.K[12] ^ 401) + 864) ^ 1055413829, ((cK968.K[6] + 244) ^ 242) - 368121901, ((cK968.K[6] + 388) ^ 247) - 368061958))) {
                lIlllIlIIIlllIl = (String) it.next();
                it.remove();
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIlllIlIIlIlIII.equals(mS((-1518186220) + cK968.K[9], cK968.K[3] ^ 954838604, cK968.K[13] - 570402965))) {
                lIlllIlIIIlllII = new File((String) it.next());
                it.remove();
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIlllIlIIlIlIII.equals(mS(((cK968.K[2] + 714) ^ 165) - 1318588787, cK968.K[12] ^ 1055413683, cK968.K[9] - 1518125656))) {
                lIlllIlIIIllIll = new File((String) it.next());
                it.remove();
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIlllIlIIlIlIII.equals(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188130, ((cK968.K[0] + 194) ^ 441) - 1240755544, (-570406355) + cK968.K[13]))) {
                lIlllIlIIIllIlI = new File((String) it.next());
                it.remove();
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIlllIlIIlIlIII.equals(mS(cK968.K[6] ^ 368121386, ((cK968.K[15] ^ 262) + 4) ^ 503729723, ((cK968.K[7] ^ 553) + 602) ^ 249631668))) {
                lIlllIlIIIllIIl = new File((String) it.next());
                it.remove();
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIlllIlIIlIlIII.equals(mS(((cK968.K[15] ^ 799) + 720) ^ 503729392, ((cK968.K[10] ^ 391) + 502) ^ 221372083, ((cK968.K[5] ^ 574) + 734) ^ 1168722187))) {
                lIlllIlIIIllIII = new File((String) it.next());
                it.remove();
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIlllIlIIlIlIII.equals(mS(cK968.K[7] ^ 249687909, ((cK968.K[7] + 201) ^ 595) - 249687047, cK968.K[13] - 570404893))) {
                lIlllIlIIIlIlll = new File((String) it.next());
                it.remove();
                int i9 = cK968.K[1];
                if (((i9 * (i9 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIlllIlIIlIlIII.equals(mS(((cK968.K[2] + 110) ^ 745) - 1318588761, ((cK968.K[7] ^ 748) + 697) ^ 249688644, cK968.K[3] ^ 954816073))) {
                lIlllIlIIIlIllI = new File((String) it.next());
                it.remove();
                int i10 = cK968.K[1];
                if (((i10 * (i10 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i11 = cK968.K[1];
            if (((i11 * (i11 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (lIlllIlIIIlllIl == null || lIlllIlIIIlllII == null || lIlllIlIIIllIll == null || lIlllIlIIIllIlI == null || lIlllIlIIIllIIl == null || lIlllIlIIIllIII == null || lIlllIlIIIlIlll == null || lIlllIlIIIlIllI == null) {
            System.out.println(mS(cK968.K[9] - 1518186127, ((cK968.K[5] ^ 598) + 452) ^ 1168747633, cK968.K[12] ^ 1055429806));
            System.exit(cK968.K[9] ^ 1518186691);
        }
        try {
            DeviceImpl lIlllIlIIlIIIll = null;
            String lIlllIlIIlIIIlI = null;
            Enumeration<JarEntry> enumerationEntries = new JarFile(lIlllIlIIIllIll).entries();
            while (true) {
                if (!enumerationEntries.hasMoreElements()) {
                    int i12 = cK968.K[1];
                    if (((i12 * (i12 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
                String lIlllIlIIlIIlll = enumerationEntries.nextElement().getName();
                if (lIlllIlIIlIIlll.toLowerCase().endsWith(mS(((cK968.K[5] ^ 247) + 229) ^ 1168746957, ((cK968.K[14] + 653) ^ 333) - 586649264, ((cK968.K[12] + 434) ^ 403) - 1055403711)) || lIlllIlIIlIIlll.toLowerCase().endsWith(mS(cK968.K[7] - 249686529, cK968.K[4] - 903688156, ((cK968.K[8] + 526) ^ 443) - 406601233))) {
                    if (!lIlllIlIIlIIlll.toLowerCase().startsWith(mS(((cK968.K[2] + 374) ^ 28) - 1318588156, ((cK968.K[0] + 905) ^ 804) - 1240755327, ((cK968.K[7] + 448) ^ 742) - 249676645))) {
                        lIlllIlIIlIIIlI = lIlllIlIIlIIlll;
                        int i13 = cK968.K[1];
                        if (((i13 * (i13 + 1)) & 1) == 0) {
                            break;
                        } else {
                            throw null;
                        }
                    }
                    int i14 = cK968.K[1];
                    if (((i14 * (i14 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
            if (lIlllIlIIlIIIlI != null) {
                class_aY lIlllIlIIlIIllI = new class_aY();
                URL[] lIlllIlIIlIIlIl = new URL[cK968.K[6] ^ 368121813];
                lIlllIlIIlIIlIl[cK968.K[15] ^ 503729973] = lIlllIlIIIllIll.toURI().toURL();
                ExtensionsClassLoader lIlllIlIIlIIlII = new ExtensionsClassLoader(lIlllIlIIlIIlIl, lIlllIlIIlIIlIl.getClass().getClassLoader());
                String str = lIlllIlIIlIIIlI;
                if (b == null) {
                    clsA = a(mS(((cK968.K[6] ^ 601) + 152) ^ 368121259, (-1055413659) + cK968.K[12], (-586637005) + cK968.K[14]));
                    b = clsA;
                    int i15 = cK968.K[1];
                    if (((i15 * (i15 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    clsA = b;
                }
                lIlllIlIIlIIIll = DeviceImpl.create(lIlllIlIIlIIllI, lIlllIlIIlIIlII, str, clsA);
            }
            if (lIlllIlIIlIIIll == null) {
                System.out.println(mS(cK968.K[9] ^ 1518187378, cK968.K[15] ^ 503729963, ((cK968.K[1] ^ 30) + 292) ^ 740165174) + lIlllIlIIlIIIlI);
                System.exit(((cK968.K[4] ^ 742) + 309) ^ 903687733);
            }
            createHtml(lIlllIlIIIllIIl, lIlllIlIIlIIIll, lIlllIlIIIlllIl, lIlllIlIIIlIllI, lIlllIlIIIllIII, lIlllIlIIIlIlll);
            createMidlet(lIlllIlIIIllIlI.toURI().toURL(), lIlllIlIIIlIllI);
            IOUtils.copyFile(lIlllIlIIIlllII, lIlllIlIIIllIII);
            IOUtils.copyFile(lIlllIlIIIllIll, lIlllIlIIIlIlll);
            int i16 = cK968.K[1];
            if (((i16 * (i16 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (IOException lIlllIlIIlIIIII) {
            lIlllIlIIlIIIII.printStackTrace();
            int i17 = cK968.K[1];
            if (((i17 * (i17 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable lIlllIlIIIlllll) {
            throw new RuntimeException(lIlllIlIIIlllll);
        }
        System.exit((-1168746791) + cK968.K[5]);
    }

    public static Class a(String lIlllIIllllllll) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIlllIIllllllll);
        } catch (ClassNotFoundException lIlllIlIIIIIIII) {
            throw new NoClassDefFoundError().initCause(lIlllIlIIIIIIII);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -20989;
        sArr[1] = -15227;
        sArr[2] = -4599;
        sArr[3] = -4036;
        sArr[4] = 21583;
        sArr[5] = -6035;
        sArr[6] = 1570;
        sArr[7] = 2651;
        sArr[8] = -6581;
        sArr[9] = 18681;
        sArr[10] = 2974;
        sArr[11] = 10867;
        sArr[12] = -22539;
        sArr[13] = -21986;
        sArr[14] = 18792;
        sArr[15] = 3941;
        sArr[16] = 26128;
        sArr[17] = 23672;
        sArr[18] = 11801;
        sArr[19] = 16428;
        sArr[20] = -11204;
        sArr[21] = -14209;
        sArr[22] = 24086;
        sArr[23] = 25197;
        sArr[24] = 13915;
        sArr[25] = -20214;
        sArr[26] = 29613;
        sArr[27] = -28027;
        sArr[28] = 22534;
        sArr[29] = 12816;
        sArr[30] = -20125;
        sArr[31] = 12374;
        sArr[32] = -4381;
        sArr[33] = -4953;
        sArr[34] = -13019;
        sArr[35] = -14053;
        sArr[36] = -4820;
        sArr[37] = 8462;
        sArr[38] = -21111;
        sArr[39] = -29891;
        sArr[40] = 28331;
        sArr[41] = 14362;
        sArr[42] = -13446;
        sArr[43] = 725;
        sArr[44] = -12459;
        sArr[45] = 27005;
        sArr[46] = -9675;
        sArr[47] = -30651;
        sArr[48] = -16654;
        sArr[49] = -11112;
        sArr[50] = 1331;
        sArr[51] = -22260;
        sArr[52] = -31460;
        sArr[53] = -20192;
        sArr[54] = 15737;
        sArr[55] = 858;
        sArr[56] = 11960;
        sArr[57] = -20437;
        sArr[58] = -19573;
        sArr[59] = 8929;
        sArr[60] = 16231;
        sArr[61] = 22893;
        sArr[62] = 14914;
        sArr[63] = 24641;
        sArr[64] = 7872;
        sArr[65] = -5104;
        sArr[66] = 19859;
        sArr[67] = -5994;
        sArr[68] = 25753;
        sArr[69] = 26745;
        sArr[70] = 32240;
        sArr[71] = -25912;
        sArr[72] = -8641;
        sArr[73] = 168;
        sArr[74] = -19442;
        sArr[75] = 2661;
        sArr[76] = 8165;
        sArr[77] = 468;
        sArr[78] = 16793;
        sArr[79] = 14262;
        sArr[80] = 30282;
        sArr[81] = -3010;
        sArr[82] = 32190;
        sArr[83] = 30851;
        sArr[84] = -19322;
        sArr[85] = 22694;
        sArr[86] = 32219;
        sArr[87] = 29364;
        sArr[88] = -12784;
        sArr[89] = -12092;
        sArr[90] = -11273;
        sArr[91] = 16956;
        sArr[92] = -4148;
        sArr[93] = 453;
        sArr[94] = 12703;
        sArr[95] = -18530;
        sArr[96] = 5721;
        sArr[97] = 23599;
        sArr[98] = 5584;
        sArr[99] = -1933;
        sArr[100] = 1142;
        sArr[101] = -5962;
        sArr[102] = 32333;
        sArr[103] = -23930;
        sArr[104] = 7778;
        sArr[105] = 28883;
        sArr[106] = -17465;
        sArr[107] = -17780;
        sArr[108] = -10212;
        sArr[109] = 2615;
        sArr[110] = -13958;
        sArr[111] = 22456;
        sArr[112] = -24912;
        sArr[113] = -31502;
        sArr[114] = -25227;
        sArr[115] = -20248;
        sArr[116] = -19205;
        sArr[117] = -26405;
        sArr[118] = 11730;
        sArr[119] = -13662;
        sArr[120] = 24296;
        sArr[121] = -32680;
        sArr[122] = 25406;
        sArr[123] = -9451;
        sArr[124] = -18539;
        sArr[125] = 27044;
        sArr[126] = -15863;
        sArr[127] = -18426;
        sArr[128] = 28296;
        sArr[129] = -768;
        sArr[130] = 17788;
        sArr[131] = -10047;
        sArr[132] = 25796;
        sArr[133] = 28904;
        sArr[134] = 1441;
        sArr[135] = 31458;
        sArr[136] = -31024;
        sArr[137] = -20349;
        sArr[138] = -17611;
        sArr[139] = 11002;
        sArr[140] = 18318;
        sArr[141] = 22919;
        sArr[142] = 2538;
        sArr[143] = -14358;
        sArr[144] = -8549;
        sArr[145] = -23315;
        sArr[146] = 7562;
        sArr[147] = 8367;
        sArr[148] = 3252;
        sArr[149] = 14584;
        sArr[150] = -623;
        sArr[151] = 17138;
        sArr[152] = -8928;
        sArr[153] = 7057;
        sArr[154] = 18693;
        sArr[155] = 31050;
        sArr[156] = -27428;
        sArr[157] = -1289;
        sArr[158] = -7492;
        sArr[159] = -11049;
        sArr[160] = 17764;
        sArr[161] = -24802;
        sArr[162] = 1693;
        sArr[163] = -23648;
        sArr[164] = -28758;
        sArr[165] = -1145;
        sArr[166] = 12030;
        sArr[167] = 8641;
        sArr[168] = 13613;
        sArr[169] = -7261;
        sArr[170] = 21349;
        sArr[171] = -27968;
        sArr[172] = -18602;
        sArr[173] = -20151;
        sArr[174] = 8750;
        sArr[175] = 6186;
        sArr[176] = 8005;
        sArr[177] = 7399;
        sArr[178] = -8932;
        sArr[179] = 12529;
        sArr[180] = -4864;
        sArr[181] = 4315;
        sArr[182] = -27336;
        sArr[183] = -31977;
        sArr[184] = -24867;
        sArr[185] = 18502;
        sArr[186] = 11186;
        sArr[187] = -31993;
        sArr[188] = 22415;
        sArr[189] = -5845;
        sArr[190] = -32258;
        sArr[191] = -18462;
        sArr[192] = -30968;
        sArr[193] = -2888;
        sArr[194] = -10953;
        sArr[195] = -28432;
        sArr[196] = -19199;
        sArr[197] = -3808;
        sArr[198] = -29349;
        sArr[199] = 17166;
        sArr[200] = 32484;
        sArr[201] = -4049;
        sArr[202] = 11087;
        sArr[203] = 29350;
        sArr[204] = -26840;
        sArr[205] = 26963;
        sArr[206] = -13888;
        sArr[207] = -24627;
        sArr[208] = 16100;
        sArr[209] = 7367;
        sArr[210] = 13512;
        sArr[211] = 28989;
        sArr[212] = 21846;
        sArr[213] = -1741;
        sArr[214] = 15660;
        sArr[215] = -3217;
        sArr[216] = 4021;
        sArr[217] = 4648;
        sArr[218] = -27999;
        sArr[219] = 15224;
        sArr[220] = 28414;
        sArr[221] = 4383;
        sArr[222] = -12200;
        sArr[223] = 22136;
        sArr[224] = -2179;
        sArr[225] = -29265;
        sArr[226] = -27430;
        sArr[227] = -3795;
        sArr[228] = -17080;
        sArr[229] = -1728;
        sArr[230] = 5405;
        sArr[231] = -9346;
        sArr[232] = 4034;
        sArr[233] = -26069;
        sArr[234] = -13647;
        sArr[235] = -19578;
        sArr[236] = -242;
        sArr[237] = 12559;
        sArr[238] = 4200;
        sArr[239] = 5734;
        sArr[240] = -28787;
        sArr[241] = 1399;
        sArr[242] = 1268;
        sArr[243] = 16695;
        sArr[244] = 11576;
        sArr[245] = 18798;
        sArr[246] = 17677;
        sArr[247] = -25752;
        sArr[248] = 18350;
        sArr[249] = -24079;
        sArr[250] = -13653;
        sArr[251] = 31600;
        sArr[252] = 18176;
        sArr[253] = 8447;
        sArr[254] = -8110;
        sArr[255] = -6576;
        sArr[256] = 24437;
        sArr[257] = -4763;
        sArr[258] = -6908;
        sArr[259] = 14633;
        sArr[260] = 1322;
        sArr[261] = 20990;
        sArr[262] = -7043;
        sArr[263] = -25546;
        sArr[264] = -12292;
        sArr[265] = -1791;
        sArr[266] = 17017;
        sArr[267] = -5184;
        sArr[268] = 26192;
        sArr[269] = -8081;
        sArr[270] = -24284;
        sArr[271] = -24768;
        sArr[272] = 16229;
        sArr[273] = -29399;
        sArr[274] = 13481;
        sArr[275] = -1630;
        sArr[276] = -16983;
        sArr[277] = -15999;
        sArr[278] = 21764;
        sArr[279] = -7233;
        sArr[280] = -8403;
        sArr[281] = -7784;
        sArr[282] = -23810;
        sArr[283] = -11430;
        sArr[284] = 1700;
        sArr[285] = -22328;
        sArr[286] = -20357;
        sArr[287] = 7837;
        sArr[288] = 14242;
        sArr[289] = -4776;
        sArr[290] = 1235;
        sArr[291] = 31166;
        sArr[292] = 7534;
        sArr[293] = 20827;
        sArr[294] = 23736;
        sArr[295] = -11369;
        sArr[296] = 18269;
        sArr[297] = 6598;
        sArr[298] = 818;
        sArr[299] = 25481;
        sArr[300] = -2286;
        sArr[301] = -6010;
        sArr[302] = -28565;
        sArr[303] = -12697;
        sArr[304] = -2176;
        sArr[305] = 32084;
        sArr[306] = 19697;
        sArr[307] = 10648;
        sArr[308] = -27237;
        sArr[309] = 26999;
        sArr[310] = -21360;
        sArr[311] = -25743;
        sArr[312] = 12167;
        sArr[313] = 25082;
        sArr[314] = 2796;
        sArr[315] = -19536;
        sArr[316] = -30904;
        sArr[317] = 24821;
        sArr[318] = 10298;
        sArr[319] = -10666;
        sArr[320] = 20299;
        sArr[321] = -2683;
        sArr[322] = -2814;
        sArr[323] = -18040;
        sArr[324] = 1426;
        sArr[325] = 4358;
        sArr[326] = 25853;
        sArr[327] = 23360;
        sArr[328] = -22634;
        sArr[329] = 4616;
        sArr[330] = 4857;
        sArr[331] = -13376;
        sArr[332] = -22696;
        sArr[333] = 14567;
        sArr[334] = 6218;
        sArr[335] = -8634;
        sArr[336] = 5979;
        sArr[337] = -25139;
        sArr[338] = -25494;
        sArr[339] = -5693;
        sArr[340] = -29236;
        sArr[341] = 12740;
        sArr[342] = 19623;
        sArr[343] = 19458;
        sArr[344] = -32680;
        sArr[345] = -13989;
        sArr[346] = 6721;
        sArr[347] = -5158;
        sArr[348] = -6538;
        sArr[349] = -3963;
        sArr[350] = 6348;
        sArr[351] = -276;
        sArr[352] = 14305;
        sArr[353] = 19967;
        sArr[354] = 21626;
        sArr[355] = 20917;
        sArr[356] = 17852;
        sArr[357] = 10708;
        sArr[358] = 9367;
        sArr[359] = -19581;
        sArr[360] = 8153;
        sArr[361] = 12674;
        sArr[362] = 29228;
        sArr[363] = -23549;
        sArr[364] = 18050;
        sArr[365] = 4241;
        sArr[366] = 6388;
        sArr[367] = 13960;
        sArr[368] = 10141;
        sArr[369] = -6649;
        sArr[370] = 9382;
        sArr[371] = -20039;
        sArr[372] = -14901;
        sArr[373] = -1536;
        sArr[374] = 23711;
        sArr[375] = 25490;
        sArr[376] = 6120;
        sArr[377] = 10643;
        sArr[378] = -24005;
        sArr[379] = 27666;
        sArr[380] = -364;
        sArr[381] = -28159;
        sArr[382] = 27076;
        sArr[383] = -14472;
        sArr[384] = 5741;
        sArr[385] = -27593;
        sArr[386] = -23535;
        sArr[387] = -3593;
        sArr[388] = -20998;
        sArr[389] = -22018;
        sArr[390] = 1111;
        sArr[391] = -25544;
        sArr[392] = 24528;
        sArr[393] = -5761;
        sArr[394] = -3509;
        sArr[395] = 2960;
        sArr[396] = 32292;
        sArr[397] = 22587;
        sArr[398] = -28414;
        sArr[399] = 30494;
        sArr[400] = 18457;
        sArr[401] = 19979;
        sArr[402] = 17440;
        sArr[403] = 20967;
        sArr[404] = 13802;
        sArr[405] = -3570;
        sArr[406] = -27579;
        sArr[407] = -3064;
        sArr[408] = -20514;
        sArr[409] = 2447;
        sArr[410] = 4699;
        sArr[411] = -7264;
        sArr[412] = 32308;
        sArr[413] = -4051;
        sArr[414] = 22802;
        sArr[415] = -12528;
        sArr[416] = -28631;
        sArr[417] = 22011;
        sArr[418] = 11315;
        sArr[419] = -1578;
        sArr[420] = 19937;
        sArr[421] = -3555;
        sArr[422] = -7116;
        sArr[423] = 17431;
        sArr[424] = -2067;
        sArr[425] = 18848;
        sArr[426] = -24024;
        sArr[427] = 21487;
        sArr[428] = 24201;
        sArr[429] = 4254;
        sArr[430] = -30495;
        sArr[431] = 16127;
        sArr[432] = 18418;
        sArr[433] = -16852;
        sArr[434] = 13379;
        sArr[435] = -7736;
        sArr[436] = -14895;
        sArr[437] = -9811;
        sArr[438] = -2908;
        sArr[439] = 7143;
        sArr[440] = -24515;
        sArr[441] = 4802;
        sArr[442] = 27068;
        sArr[443] = -16255;
        sArr[444] = -25075;
        sArr[445] = 15406;
        sArr[446] = -21661;
        sArr[447] = -21196;
        sArr[448] = -9159;
        sArr[449] = 18033;
        sArr[450] = 16364;
        sArr[451] = 8789;
        sArr[452] = -2450;
        sArr[453] = -28158;
        sArr[454] = 24579;
        sArr[455] = 28734;
        sArr[456] = 23700;
        sArr[457] = 15103;
        sArr[458] = 8630;
        sArr[459] = -8055;
        sArr[460] = -23029;
        sArr[461] = -31750;
        sArr[462] = 27453;
        sArr[463] = -4775;
        sArr[464] = -7090;
        sArr[465] = -4392;
        sArr[466] = 22510;
        sArr[467] = 27172;
        sArr[468] = -14796;
        sArr[469] = 21076;
        sArr[470] = -10231;
        sArr[471] = -12282;
        sArr[472] = -19364;
        sArr[473] = 21253;
        sArr[474] = -18003;
        sArr[475] = 30852;
        sArr[476] = -16864;
        sArr[477] = -3057;
        sArr[478] = -9354;
        sArr[479] = -2801;
        sArr[480] = -21469;
        sArr[481] = -8567;
        sArr[482] = 6179;
        sArr[483] = 23098;
        sArr[484] = 1549;
        sArr[485] = 585;
        sArr[486] = -12318;
        sArr[487] = -32699;
        sArr[488] = 7307;
        sArr[489] = 25406;
        sArr[490] = 12766;
        sArr[491] = -16203;
        sArr[492] = -23084;
        sArr[493] = -25636;
        sArr[494] = -5329;
        sArr[495] = 1323;
        sArr[496] = -29615;
        sArr[497] = 22041;
        sArr[498] = 30616;
        sArr[499] = 12943;
    }

    private static void mS_i1(short[] sArr) {
        sArr[500] = 13984;
        sArr[501] = 23168;
        sArr[502] = -5;
        sArr[503] = -3922;
        sArr[504] = 7300;
        sArr[505] = 29326;
        sArr[506] = 27119;
        sArr[507] = 22598;
        sArr[508] = 21962;
        sArr[509] = 23537;
        sArr[510] = -9350;
        sArr[511] = 3446;
        sArr[512] = 21643;
        sArr[513] = 17969;
        sArr[514] = -24622;
        sArr[515] = -15707;
        sArr[516] = -4423;
        sArr[517] = 2744;
        sArr[518] = -26715;
        sArr[519] = -8066;
        sArr[520] = -17324;
        sArr[521] = -15675;
        sArr[522] = -30260;
        sArr[523] = 30743;
        sArr[524] = 11681;
        sArr[525] = -19520;
        sArr[526] = 9079;
        sArr[527] = 30103;
        sArr[528] = 19612;
        sArr[529] = 22162;
        sArr[530] = -24668;
        sArr[531] = 14926;
        sArr[532] = 1639;
        sArr[533] = 12959;
        sArr[534] = -28734;
        sArr[535] = 12445;
        sArr[536] = -5102;
        sArr[537] = 31427;
        sArr[538] = 8693;
        sArr[539] = 6201;
        sArr[540] = -18991;
        sArr[541] = 23496;
        sArr[542] = -25685;
        sArr[543] = 23975;
        sArr[544] = 31829;
        sArr[545] = 15918;
        sArr[546] = 10189;
        sArr[547] = 12914;
        sArr[548] = 11899;
        sArr[549] = 12983;
        sArr[550] = -28801;
        sArr[551] = -18248;
        sArr[552] = -13060;
        sArr[553] = 31341;
        sArr[554] = 353;
        sArr[555] = -20186;
        sArr[556] = -12874;
        sArr[557] = 21455;
        sArr[558] = 7073;
        sArr[559] = -577;
        sArr[560] = -31548;
        sArr[561] = 14074;
        sArr[562] = 3957;
        sArr[563] = 29438;
        sArr[564] = -8330;
        sArr[565] = 11086;
        sArr[566] = -16687;
        sArr[567] = -13942;
        sArr[568] = -10912;
        sArr[569] = 9161;
        sArr[570] = 31029;
        sArr[571] = 8586;
        sArr[572] = -21313;
        sArr[573] = -23889;
        sArr[574] = 23188;
        sArr[575] = 7312;
        sArr[576] = 28075;
        sArr[577] = 18255;
        sArr[578] = -28950;
        sArr[579] = 27585;
        sArr[580] = 32612;
        sArr[581] = -7329;
        sArr[582] = 14014;
        sArr[583] = 10649;
        sArr[584] = -10897;
        sArr[585] = -15396;
        sArr[586] = -14014;
        sArr[587] = 24985;
        sArr[588] = 15537;
        sArr[589] = -9568;
        sArr[590] = 19043;
        sArr[591] = 1153;
        sArr[592] = 1396;
        sArr[593] = -12418;
        sArr[594] = -16643;
        sArr[595] = -21582;
        sArr[596] = 24411;
        sArr[597] = 17261;
        sArr[598] = -31055;
        sArr[599] = -5785;
        sArr[600] = -25283;
        sArr[601] = 19434;
        sArr[602] = -12014;
        sArr[603] = 361;
        sArr[604] = -11135;
        sArr[605] = -5488;
        sArr[606] = -3469;
        sArr[607] = -13200;
        sArr[608] = -31356;
        sArr[609] = -14482;
        sArr[610] = -243;
        sArr[611] = -23646;
        sArr[612] = 14153;
        sArr[613] = 7050;
        sArr[614] = 32415;
        sArr[615] = 27000;
        sArr[616] = -8882;
        sArr[617] = -23553;
        sArr[618] = -9949;
        sArr[619] = -24200;
        sArr[620] = 19600;
        sArr[621] = -11623;
        sArr[622] = -11708;
        sArr[623] = 3170;
        sArr[624] = -2731;
        sArr[625] = 18331;
        sArr[626] = -18660;
        sArr[627] = -21617;
        sArr[628] = 5946;
        sArr[629] = 17180;
        sArr[630] = -30961;
        sArr[631] = -30392;
        sArr[632] = 26014;
        sArr[633] = 17421;
        sArr[634] = 6387;
        sArr[635] = -3640;
        sArr[636] = 13536;
        sArr[637] = 27401;
        sArr[638] = -3502;
        sArr[639] = -31664;
        sArr[640] = -15003;
        sArr[641] = 3979;
        sArr[642] = 14124;
        sArr[643] = 11135;
        sArr[644] = -8406;
        sArr[645] = -15573;
        sArr[646] = 1795;
        sArr[647] = 26969;
        sArr[648] = 7599;
        sArr[649] = -7136;
        sArr[650] = -1792;
        sArr[651] = -20009;
        sArr[652] = 31987;
        sArr[653] = 23290;
        sArr[654] = -1455;
        sArr[655] = 19522;
        sArr[656] = 1334;
        sArr[657] = 18364;
        sArr[658] = 32567;
        sArr[659] = 9072;
        sArr[660] = -18661;
        sArr[661] = -25799;
        sArr[662] = -2316;
        sArr[663] = -22233;
        sArr[664] = 17789;
        sArr[665] = 3120;
        sArr[666] = 18640;
        sArr[667] = -22105;
        sArr[668] = -19263;
        sArr[669] = -27926;
        sArr[670] = 23073;
        sArr[671] = 5169;
        sArr[672] = -2748;
        sArr[673] = 4012;
        sArr[674] = 10055;
        sArr[675] = -31904;
        sArr[676] = -24823;
        sArr[677] = 25420;
        sArr[678] = 22243;
        sArr[679] = 12614;
        sArr[680] = 15756;
        sArr[681] = -23491;
        sArr[682] = -1823;
        sArr[683] = -5706;
        sArr[684] = 13520;
        sArr[685] = 4826;
        sArr[686] = -17874;
        sArr[687] = 27694;
        sArr[688] = 7703;
        sArr[689] = -28711;
        sArr[690] = -2474;
        sArr[691] = -7091;
        sArr[692] = -24584;
        sArr[693] = -7204;
        sArr[694] = -25004;
        sArr[695] = -3562;
        sArr[696] = 30172;
        sArr[697] = -5299;
        sArr[698] = -3919;
        sArr[699] = -32252;
        sArr[700] = 27682;
        sArr[701] = -21941;
        sArr[702] = 6912;
        sArr[703] = -23268;
        sArr[704] = -27097;
        sArr[705] = 28617;
        sArr[706] = -2458;
        sArr[707] = 1083;
        sArr[708] = 26600;
        sArr[709] = -13333;
        sArr[710] = -14782;
        sArr[711] = 547;
        sArr[712] = 15851;
        sArr[713] = -19618;
        sArr[714] = 20670;
        sArr[715] = -21995;
        sArr[716] = -27595;
        sArr[717] = 16954;
        sArr[718] = -7409;
        sArr[719] = 19723;
        sArr[720] = 5680;
        sArr[721] = -4102;
        sArr[722] = 15993;
        sArr[723] = -31700;
        sArr[724] = -6180;
        sArr[725] = 11257;
        sArr[726] = -16844;
        sArr[727] = -15883;
        sArr[728] = 21947;
        sArr[729] = 11118;
        sArr[730] = 12430;
        sArr[731] = -1562;
        sArr[732] = 7173;
        sArr[733] = 25132;
        sArr[734] = -11553;
        sArr[735] = 11515;
        sArr[736] = 22016;
        sArr[737] = 18412;
        sArr[738] = -29047;
        sArr[739] = 17438;
        sArr[740] = -26673;
        sArr[741] = -21498;
        sArr[742] = 13859;
        sArr[743] = 518;
        sArr[744] = 3530;
        sArr[745] = 27507;
        sArr[746] = 28831;
        sArr[747] = -32268;
        sArr[748] = -25580;
        sArr[749] = -7659;
        sArr[750] = -11536;
        sArr[751] = 13550;
        sArr[752] = 15889;
        sArr[753] = -22553;
        sArr[754] = -360;
        sArr[755] = 27659;
        sArr[756] = -18500;
        sArr[757] = 5015;
        sArr[758] = -16747;
        sArr[759] = -5674;
        sArr[760] = -486;
        sArr[761] = -15485;
        sArr[762] = -12177;
        sArr[763] = -7612;
        sArr[764] = -25500;
        sArr[765] = 25221;
        sArr[766] = 10943;
        sArr[767] = 11486;
        sArr[768] = 21985;
        sArr[769] = -14313;
        sArr[770] = -344;
        sArr[771] = -23557;
        sArr[772] = 14252;
        sArr[773] = 7077;
        sArr[774] = 32392;
        sArr[775] = 27107;
        sArr[776] = -8663;
        sArr[777] = -23660;
        sArr[778] = -10100;
        sArr[779] = -23981;
        sArr[780] = 19575;
        sArr[781] = -11658;
        sArr[782] = -11573;
        sArr[783] = 3277;
        sArr[784] = -2574;
        sArr[785] = 18440;
        sArr[786] = -18781;
        sArr[787] = -21524;
        sArr[788] = 6045;
        sArr[789] = 17335;
        sArr[790] = -31112;
        sArr[791] = -30285;
        sArr[792] = 26105;
        sArr[793] = 17314;
        sArr[794] = 10332;
        sArr[795] = 10787;
        sArr[796] = 5191;
        sArr[797] = 16998;
        sArr[798] = -1379;
        sArr[799] = 9405;
        sArr[800] = -2624;
        sArr[801] = 30776;
        sArr[802] = 7859;
        sArr[803] = 25564;
        sArr[804] = 8077;
        sArr[805] = 11208;
        sArr[806] = 22119;
        sArr[807] = 20927;
        sArr[808] = 7690;
        sArr[809] = -21581;
        sArr[810] = -3987;
        sArr[811] = 10802;
        sArr[812] = -31658;
        sArr[813] = 2647;
        sArr[814] = -13652;
        sArr[815] = 11432;
        sArr[816] = 3538;
        sArr[817] = 28709;
        sArr[818] = 30402;
        sArr[819] = 1001;
        sArr[820] = 7804;
        sArr[821] = -7592;
        sArr[822] = -10281;
        sArr[823] = 22674;
        sArr[824] = -11176;
        sArr[825] = 27329;
        sArr[826] = -7619;
        sArr[827] = -14206;
        sArr[828] = -21082;
        sArr[829] = -5177;
        sArr[830] = 21370;
        sArr[831] = -10856;
        sArr[832] = -861;
        sArr[833] = -10667;
        sArr[834] = 22484;
        sArr[835] = 31449;
        sArr[836] = -24980;
        sArr[837] = 25191;
        sArr[838] = -10298;
        sArr[839] = -22367;
        sArr[840] = -11161;
        sArr[841] = -15660;
        sArr[842] = -7606;
        sArr[843] = 18577;
        sArr[844] = 21945;
        sArr[845] = 27576;
        sArr[846] = 15243;
        sArr[847] = 1417;
        sArr[848] = 9391;
        sArr[849] = -20920;
        sArr[850] = -16413;
        sArr[851] = -5430;
        sArr[852] = -413;
        sArr[853] = 25207;
        sArr[854] = -18506;
        sArr[855] = -22415;
        sArr[856] = 21559;
        sArr[857] = 15073;
        sArr[858] = -1510;
        sArr[859] = 8289;
        sArr[860] = 13705;
        sArr[861] = 27560;
        sArr[862] = -3237;
        sArr[863] = -31367;
        sArr[864] = 11388;
        sArr[865] = 11894;
        sArr[866] = 8181;
        sArr[867] = 8890;
        sArr[868] = 22099;
        sArr[869] = -5518;
        sArr[870] = -2137;
        sArr[871] = 130;
        sArr[872] = 9286;
        sArr[873] = -13577;
        sArr[874] = 16939;
        sArr[875] = 114;
        sArr[876] = 19864;
        sArr[877] = -5231;
        sArr[878] = 29546;
        sArr[879] = -31382;
        sArr[880] = -9075;
        sArr[881] = 26211;
        sArr[882] = -10238;
        sArr[883] = -19801;
        sArr[884] = -446;
        sArr[885] = 8834;
        sArr[886] = 23;
        sArr[887] = 26704;
        sArr[888] = -15773;
        sArr[889] = -15148;
        sArr[890] = 32708;
        sArr[891] = -22901;
        sArr[892] = -31769;
        sArr[893] = -25082;
        sArr[894] = -27331;
        sArr[895] = -9379;
        sArr[896] = -1438;
        sArr[897] = 22680;
        sArr[898] = 4629;
        sArr[899] = -19332;
        sArr[900] = -8147;
        sArr[901] = -27611;
        sArr[902] = 31214;
        sArr[903] = 28233;
        sArr[904] = -28017;
        sArr[905] = -29446;
        sArr[906] = -16;
        sArr[907] = 3769;
        sArr[908] = 1093;
        sArr[909] = -18876;
        sArr[910] = -6884;
        sArr[911] = -13540;
        sArr[912] = 559;
        sArr[913] = -14189;
        sArr[914] = -3546;
        sArr[915] = -27575;
        sArr[916] = -8108;
        sArr[917] = 27788;
        sArr[918] = 25025;
        sArr[919] = 30242;
        sArr[920] = 21112;
        sArr[921] = 5409;
        sArr[922] = -4193;
        sArr[923] = 32482;
        sArr[924] = 21370;
        sArr[925] = -12917;
        sArr[926] = 21996;
        sArr[927] = -15348;
        sArr[928] = -27905;
        sArr[929] = 18627;
        sArr[930] = 18742;
        sArr[931] = -12997;
        sArr[932] = -7868;
        sArr[933] = 21788;
        sArr[934] = -5837;
        sArr[935] = -28943;
        sArr[936] = 10950;
        sArr[937] = -23502;
        sArr[938] = 14252;
        sArr[939] = -271;
        sArr[940] = -11382;
        sArr[941] = 19835;
        sArr[942] = -10757;
        sArr[943] = 17403;
        sArr[944] = 4880;
        sArr[945] = 2058;
        sArr[946] = -24154;
        sArr[947] = -2945;
        sArr[948] = 10384;
        sArr[949] = -2928;
        sArr[950] = -3607;
        sArr[951] = 9918;
        sArr[952] = -9580;
        sArr[953] = -19297;
        sArr[954] = -20481;
        sArr[955] = -20906;
        sArr[956] = -23590;
        sArr[957] = -8735;
        sArr[958] = 30134;
        sArr[959] = -31832;
        sArr[960] = -1379;
        sArr[961] = 4152;
        sArr[962] = -1611;
        sArr[963] = -916;
        sArr[964] = -1921;
        sArr[965] = -7007;
        sArr[966] = -3620;
        sArr[967] = 11933;
        sArr[968] = 19043;
        sArr[969] = -852;
        sArr[970] = -16432;
        sArr[971] = 24101;
        sArr[972] = 31657;
        sArr[973] = -18992;
        sArr[974] = -2683;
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
