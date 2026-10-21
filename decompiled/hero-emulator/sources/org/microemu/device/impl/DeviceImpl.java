package org.microemu.device.impl;

import emu.XMLElement;
import emu.XMLParseException;
import emu.cK968;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.microedition.lcdui.Image;
import org.microemu.EmulatorContext;
import org.microemu.app.util.IOUtils;
import org.microemu.device.Device;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/DeviceImpl.class */
public abstract class DeviceImpl implements Device {
    public /* synthetic */ boolean h;
    public /* synthetic */ Image c;
    public static final /* synthetic */ String DEFAULT_LOCATION;
    public /* synthetic */ boolean j;
    public static /* synthetic */ EmulatorContext b;
    public /* synthetic */ Image d;
    public /* synthetic */ String a;
    public /* synthetic */ String m;
    public /* synthetic */ EmulatorContext emulatorContext;
    public /* synthetic */ int l;
    public static /* synthetic */ Map n;
    public static final /* synthetic */ String RESIZABLE_LOCATION;
    public /* synthetic */ boolean i;
    public static /* synthetic */ InheritableThreadLocal threadContext;
    public /* synthetic */ Image e;
    private static short[] fD = new short[707];
    public /* synthetic */ Vector f = new Vector();
    public /* synthetic */ Vector g = new Vector();
    public /* synthetic */ Map k = new HashMap();

    @Override // org.microemu.device.Device
    public boolean hasRepeatEvents() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.j;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String getDescriptorLocation() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.m;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(XMLElement lIllIlIlIIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        DeviceDisplayImpl deviceDisplayImpl = (DeviceDisplayImpl) getDeviceDisplay();
        boolean zIsResizable = deviceDisplayImpl.isResizable();
        Enumeration enumerationElements = lIllIlIlIIlIIll.b.elements();
        while (enumerationElements.hasMoreElements()) {
            XMLElement xMLElement = (XMLElement) enumerationElements.nextElement();
            if (xMLElement.c.equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688182, ((cK968.K[4] + 520) ^ 94) - 903645184))) {
                this.h = a(xMLElement.d);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (xMLElement.c.equals(mS(cK968.K[14] - 586648924, cK968.K[5] - 1168746769, cK968.K[4] - 903644276))) {
                this.i = a(xMLElement.d);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (xMLElement.c.equals(mS(cK968.K[7] ^ 249687387, ((cK968.K[12] ^ 401) + 864) ^ 1055414144, ((cK968.K[6] + 244) ^ 242) - 368077343))) {
                this.j = a(xMLElement.d);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (xMLElement.c.equals(mS(((cK968.K[6] + 388) ^ 247) - 368122234, (-1518186685) + cK968.K[9], cK968.K[3] ^ 954797786))) {
                Object lIllIlIlIlIllIl = null;
                Hashtable hashtable = new Hashtable();
                Enumeration enumerationElements2 = xMLElement.b.elements();
                while (enumerationElements2.hasMoreElements()) {
                    XMLElement lIllIlIlIllIIll = (XMLElement) enumerationElements2.nextElement();
                    if (lIllIlIlIllIIll.c.equals(mS(cK968.K[13] - 570463716, ((cK968.K[2] + 714) ^ 165) - 1318589266, cK968.K[12] ^ 1055454680))) {
                        String lIllIlIlIIIIlII = lIllIlIlIllIIll.d(mS(cK968.K[9] - 1518186627, ((cK968.K[9] ^ 808) + 936) ^ 1518188438, ((cK968.K[0] + 194) ^ 441) - 1240714310), mS((-570463706) + cK968.K[13], cK968.K[6] ^ 368121810, ((cK968.K[15] ^ 262) + 4) ^ 503770332));
                        Vector lIllIlIlIllIllI = new Vector();
                        Enumeration lIllIlIlIllIlIl = lIllIlIlIllIIll.b.elements();
                        while (lIllIlIlIllIlIl.hasMoreElements()) {
                            XMLElement xMLElement2 = (XMLElement) lIllIlIlIllIlIl.nextElement();
                            if (xMLElement2.c.equals(mS(((cK968.K[7] ^ 553) + 602) ^ 249688549, ((cK968.K[15] ^ 799) + 720) ^ 503729918, ((cK968.K[10] ^ 391) + 502) ^ 221347102))) {
                                lIllIlIlIllIllI.addElement(xMLElement2.d);
                            }
                            int i5 = cK968.K[1];
                            if (((i5 * (i5 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        char[] cArr = new char[lIllIlIlIllIllI.size()];
                        int lIllIlIlIlllIII = ((cK968.K[5] ^ 574) + 734) ^ 1168748023;
                        while (lIllIlIlIlllIII < lIllIlIlIllIllI.size()) {
                            String str = (String) lIllIlIlIllIllI.elementAt(lIllIlIlIlllIII);
                            if (str.length() > 0) {
                                cArr[lIllIlIlIlllIII] = str.charAt(cK968.K[7] ^ 249687421);
                                int i6 = cK968.K[1];
                                if (((i6 * (i6 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                cArr[lIllIlIlIlllIII] = ((cK968.K[7] + 201) ^ 595) - 60405;
                            }
                            lIllIlIlIlllIII++;
                            int i7 = cK968.K[1];
                            if (((i7 * (i7 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        hashtable.put(lIllIlIlIIIIlII, cArr);
                        int i8 = cK968.K[1];
                        if (((i8 * (i8 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (lIllIlIlIllIIll.c.equals(mS(cK968.K[13] - 570463696, ((cK968.K[2] + 110) ^ 745) - 1318589302, ((cK968.K[7] ^ 748) + 697) ^ 249648860)) && !zIsResizable) {
                        lIllIlIlIlIllIl = b(lIllIlIlIllIIll);
                        int i9 = cK968.K[1];
                        if (((i9 * (i9 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (lIllIlIlIllIIll.c.equals(mS(cK968.K[3] ^ 954838553, ((cK968.K[2] + 230) ^ 977) - 1318588888, ((cK968.K[7] + 871) ^ 141) - 249645740)) && !zIsResizable) {
                        lIllIlIlIlIllIl = c(lIllIlIlIllIIll);
                    }
                    int i10 = cK968.K[1];
                    if (((i10 * (i10 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int lIllIlIlIllIIlI = xMLElement.b(mS(((cK968.K[10] ^ 984) + 912) ^ 221373047, (-1168746784) + cK968.K[5], cK968.K[9] - 1518144003), ((cK968.K[5] ^ 598) + 452) ^ (-978735819));
                Vector buttons = getButtons();
                int lIllIlIlIllIIII = this.l;
                String lIllIlIlIIIlIIl = mS(cK968.K[12] ^ 1055413720, cK968.K[9] ^ 1518186695, ((cK968.K[5] ^ 247) + 229) ^ 1168706879);
                String lIllIlIlIlIllll = xMLElement.d(lIllIlIlIIIlIIl, (String) null);
                String lIllIlIlIIIlIIl2 = mS(((cK968.K[14] + 653) ^ 333) - 586649162, ((cK968.K[12] + 434) ^ 403) - 1055413984, cK968.K[7] - 249644658);
                String strD = xMLElement.d(lIllIlIlIIIlIIl2, (String) null);
                String lIllIlIlIIIlIIl3 = mS(cK968.K[4] - 903688057, ((cK968.K[8] + 526) ^ 443) - 406611758, ((cK968.K[2] + 374) ^ 28) - 1318541898);
                buttons.addElement(deviceDisplayImpl.createButton(lIllIlIlIllIIII, lIllIlIlIlIllll, (Shape) lIllIlIlIlIllIl, lIllIlIlIllIIlI, strD, xMLElement.d(lIllIlIlIIIlIIl3, (String) null), hashtable, xMLElement.a(mS(((cK968.K[0] + 905) ^ 804) - 1240755213, ((cK968.K[7] + 448) ^ 742) - 249687505, cK968.K[6] ^ 368160052), cK968.K[15] ^ 503729973)));
                int i11 = cK968.K[1];
                if (((i11 * (i11 + 1)) & 1) != 0) {
                    throw null;
                }
                int i12 = cK968.K[1];
                if (((i12 * (i12 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (xMLElement.c.equals(mS(((cK968.K[6] ^ 601) + 152) ^ 368121505, (-1055413684) + cK968.K[12], (-586600986) + cK968.K[14]))) {
                Vector lIllIlIlIIllIll = new Vector();
                Object lIllIlIlIIllIlI = null;
                Rectangle lIllIlIlIIllIIl = null;
                javax.microedition.lcdui.Font lIllIlIlIIllIII = null;
                Enumeration enumerationElements3 = xMLElement.b.elements();
                while (enumerationElements3.hasMoreElements()) {
                    XMLElement lIllIlIlIlIIIIl = (XMLElement) enumerationElements3.nextElement();
                    if (lIllIlIlIlIIIIl.c.equals(mS(cK968.K[9] ^ 1518186636, cK968.K[15] ^ 503729980, ((cK968.K[1] ^ 30) + 292) ^ 740196591)) && !zIsResizable) {
                        lIllIlIlIIllIlI = b(lIllIlIlIlIIIIl);
                        int i13 = cK968.K[1];
                        if (((i13 * (i13 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (lIllIlIlIlIIIIl.c.equals(mS(((cK968.K[4] ^ 742) + 309) ^ 903687789, (-1168746784) + cK968.K[5], (-368079383) + cK968.K[6])) && !zIsResizable) {
                        lIllIlIlIIllIlI = c(lIllIlIlIlIIIIl);
                        int i14 = cK968.K[1];
                        if (((i14 * (i14 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (lIllIlIlIlIIIIl.c.equals(mS(cK968.K[5] - 1168746649, ((cK968.K[5] ^ 211) + 1000) ^ 1168747989, cK968.K[1] ^ 740204282))) {
                        lIllIlIlIIllIIl = b(lIllIlIlIlIIIIl);
                        int i15 = cK968.K[1];
                        if (((i15 * (i15 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (lIllIlIlIlIIIIl.c.equals(mS(cK968.K[11] ^ 790947054, (-1318588705) + cK968.K[2], ((cK968.K[12] + 867) ^ 979) - 1055366170))) {
                        lIllIlIlIIllIll.addElement(lIllIlIlIlIIIIl.d);
                        int i16 = cK968.K[1];
                        if (((i16 * (i16 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (lIllIlIlIlIIIIl.c.equals(mS(((cK968.K[1] ^ 190) + 944) ^ 740173627, ((cK968.K[8] ^ 210) + 669) ^ 406611769, ((cK968.K[15] + 270) ^ 378) - 503681431))) {
                        String lIllIlIlIlIIIlI = mS((-1168746629) + cK968.K[5], cK968.K[0] ^ 1240755230, ((cK968.K[12] + 489) ^ 949) - 1055364316);
                        String strD2 = lIllIlIlIlIIIIl.d(lIllIlIlIlIIIlI, (String) null);
                        String lIllIlIlIlIIIlI2 = mS(cK968.K[13] ^ 570463929, (-1518186686) + cK968.K[9], ((cK968.K[11] + 676) ^ 182) - 790902478);
                        String strD3 = lIllIlIlIlIIIIl.d(lIllIlIlIlIIIlI2, (String) null);
                        String lIllIlIlIlIIIlI3 = mS(((cK968.K[1] + 674) ^ 554) - 740173596, ((cK968.K[14] + 175) ^ 988) - 586649027, cK968.K[6] - 368076369);
                        String lIllIlIlIlIIIlI4 = lIllIlIlIlIIIIl.d(lIllIlIlIlIIIlI3, (String) null);
                        int i17 = cK968.K[14] - 586648940;
                        if (strD2.equalsIgnoreCase(mS(((cK968.K[13] ^ 588) + 511) ^ 570463997, cK968.K[15] ^ 503729971, (-368076439) + cK968.K[6]))) {
                            i17 = cK968.K[9] ^ 1518186691;
                            int i18 = cK968.K[1];
                            if (((i18 * (i18 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else if (strD2.equalsIgnoreCase(mS((-903687985) + cK968.K[4], (-570463766) + cK968.K[13], cK968.K[10] ^ 221343508))) {
                            i17 = cK968.K[9] ^ 1518186723;
                            int i19 = cK968.K[1];
                            if (((i19 * (i19 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else if (strD2.equalsIgnoreCase(mS(cK968.K[7] ^ 249687491, cK968.K[5] ^ 1168746795, ((cK968.K[11] ^ 816) + 132) ^ 790909719))) {
                            i17 = ((cK968.K[5] ^ 761) + 817) ^ 1168748367;
                        }
                        int lIllIlIlIlIIlII = cK968.K[11] - 790946937;
                        String lIllIlIlIIIIIII = strD3.toLowerCase();
                        if (lIllIlIlIIIIIII.indexOf(mS(cK968.K[8] - 406610856, (-1055413689) + cK968.K[12], cK968.K[6] ^ 368157381)) != (-570463776) + cK968.K[13]) {
                            lIllIlIlIlIIlII = ((cK968.K[11] ^ 187) + 807) ^ 790947817;
                        }
                        if (lIllIlIlIIIIIII.indexOf(mS(cK968.K[12] - 1055413487, ((cK968.K[11] ^ 453) + 138) ^ 790947394, (-570417000) + cK968.K[13])) != ((cK968.K[13] + 726) ^ 591) - 570464955) {
                            lIllIlIlIlIIlII = ((cK968.K[2] + 620) ^ 883) - 1318588646;
                        }
                        if (lIllIlIlIIIIIII.indexOf(mS(cK968.K[8] - 406610847, cK968.K[2] ^ 1318588718, ((cK968.K[8] + 48) ^ 190) - 406564267)) != (-1168746792) + cK968.K[5]) {
                            lIllIlIlIlIIlII |= ((cK968.K[11] ^ 914) + 634) ^ 790948455;
                        }
                        if (lIllIlIlIIIIIII.indexOf(mS(cK968.K[0] - 1240755009, ((cK968.K[1] + 985) ^ 675) - 740173181, ((cK968.K[2] ^ 956) + 614) ^ 1318624353)) != (cK968.K[6] ^ (-368121813))) {
                            lIllIlIlIlIIlII |= cK968.K[13] ^ 570463771;
                        }
                        int i20 = ((cK968.K[5] ^ 689) + 519) ^ 1168747933;
                        if (lIllIlIlIlIIIlI4.equalsIgnoreCase(mS((-1240754999) + cK968.K[0], cK968.K[9] - 1518186686, ((cK968.K[2] + 742) ^ 138) - 1318554326))) {
                            i20 = (-1518186683) + cK968.K[9];
                            int i21 = cK968.K[1];
                            if (((i21 * (i21 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else if (lIllIlIlIlIIIlI4.equalsIgnoreCase(mS(((cK968.K[8] + 772) ^ 387) - 406611469, ((cK968.K[10] ^ 8) + 57) ^ 221371783, ((cK968.K[12] + 843) ^ 814) - 1055379629))) {
                            i20 = ((cK968.K[5] + 225) ^ 558) - 1168746534;
                            int i22 = cK968.K[1];
                            if (((i22 * (i22 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else if (lIllIlIlIlIIIlI4.equalsIgnoreCase(mS((-903687928) + cK968.K[4], ((cK968.K[15] ^ 707) + 213) ^ 503729870, cK968.K[1] - 740137222))) {
                            i20 = cK968.K[6] - 368121796;
                        }
                        lIllIlIlIIllIII = javax.microedition.lcdui.Font.getFont(i17, lIllIlIlIlIIlII, i20);
                    }
                    int i23 = cK968.K[1];
                    if (((i23 * (i23 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int lIllIlIlIlIIIII = xMLElement.b(mS(cK968.K[8] - 406610963, ((cK968.K[9] ^ 766) + 227) ^ 1518187303, cK968.K[9] ^ 1518147075), 1577019873 + cK968.K[13]);
                int lIllIlIlIIlllll = this.l;
                String lIllIlIlIIIlIIl4 = mS((-586648838) + cK968.K[14], (-1168746787) + cK968.K[5], ((cK968.K[10] ^ 166) + 589) ^ 221333433);
                String strD4 = xMLElement.d(lIllIlIlIIIlIIl4, (String) null);
                String lIllIlIlIIIlIIl5 = mS(cK968.K[1] - 740172513, cK968.K[14] ^ 586648943, cK968.K[9] - 1518143928);
                String lIllIlIlIIIIIII2 = xMLElement.d(lIllIlIlIIIlIIl5, (String) null);
                String lIllIlIlIIIlIIl6 = mS(cK968.K[9] ^ 1518186544, (-1318588703) + cK968.K[2], cK968.K[15] ^ 503759999);
                SoftButton lIllIlIlIIlllII = deviceDisplayImpl.createSoftButton(lIllIlIlIIlllll, strD4, (Shape) lIllIlIlIIllIlI, lIllIlIlIlIIIII, lIllIlIlIIIIIII2, lIllIlIlIIllIIl, xMLElement.d(lIllIlIlIIIlIIl6, (String) null), lIllIlIlIIllIll, lIllIlIlIIllIII);
                getButtons().addElement(lIllIlIlIIlllII);
                getSoftButtons().addElement(lIllIlIlIIlllII);
                int i24 = cK968.K[1];
                if (((i24 * (i24 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int i25 = cK968.K[1];
            if (((i25 * (i25 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static XMLElement a(InputStream lIllIlIIIIIIllI) throws IOException {
        BufferedReader lIllIlIIIIIlIlI;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement xMLElement = new XMLElement();
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(lIllIlIIIIIIllI);
            bufferedInputStream.mark(((cK968.K[11] + 249) ^ 885) - 790947235);
            StringBuffer lIllIlIIIIIlllI = new StringBuffer();
            while (true) {
                int lIllIlIIIIIllIl = bufferedInputStream.read();
                if (lIllIlIIIIIllIl == (cK968.K[4] ^ (-903688167)) || lIllIlIIIIIlllI.length() >= ((cK968.K[4] + 520) ^ 94) - 903688524) {
                    break;
                }
                lIllIlIIIIIlllI.append((char) lIllIlIIIIIllIl);
                if (lIllIlIIIIIllIl == cK968.K[14] - 586648878) {
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) == 0) {
                        break;
                    }
                    throw null;
                }
            }
            bufferedInputStream.reset();
            String lIllIlIIIIIllII = null;
            Matcher lIllIlIIIIIlIll = Pattern.compile(mS(cK968.K[5] - 1168746539, cK968.K[4] - 903688138, cK968.K[7] ^ 249652093)).matcher(lIllIlIIIIIlllI.toString());
            if (lIllIlIIIIIlIll.find()) {
                lIllIlIIIIIllII = lIllIlIIIIIlIll.group(((cK968.K[12] ^ 401) + 864) ^ 1055414157);
            }
            if (lIllIlIIIIIllII == null) {
                lIllIlIIIIIlIlI = new BufferedReader(new InputStreamReader(bufferedInputStream));
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                lIllIlIIIIIlIlI = new BufferedReader(new InputStreamReader(bufferedInputStream, lIllIlIIIIIllII));
            }
            try {
                xMLElement.a(lIllIlIIIIIlIlI, ((cK968.K[6] + 244) ^ 242) - 368121913);
                lIllIlIIIIIlIlI.close();
                bufferedInputStream.close();
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                return xMLElement;
            } catch (Throwable th) {
                lIllIlIIIIIlIlI.close();
                bufferedInputStream.close();
                throw th;
            }
        } catch (XMLParseException lIllIlIIIIIlIIl) {
            throw new IOException(lIllIlIIIIIlIIl.toString());
        } catch (UnsupportedEncodingException lIllIlIIIIIlIII) {
            throw new RuntimeException(lIllIlIIIIIlIII);
        } catch (IOException lIllIlIIIIIIlll) {
            throw new RuntimeException(lIllIlIIIIIIlll);
        }
    }

    public static String a(String lIllIIlllllIlII, String lIllIIlllllIIll) {
        String lIllIIlllllIlII2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIllIIlllllIIll.startsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947055, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903655845))) {
            lIllIIlllllIlII2 = lIllIIlllllIIll;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIllIIlllllIlII2 = lIllIIlllllIlII + mS(cK968.K[14] - 586648660, cK968.K[5] - 1168746790, cK968.K[4] - 903655387) + lIllIIlllllIIll;
        }
        if (lIllIIlllllIlII2.startsWith(mS(cK968.K[7] ^ 249687141, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368089135))) {
            lIllIIlllllIlII2 = lIllIIlllllIlII2.substring(((cK968.K[6] + 388) ^ 247) - 368122286);
        }
        return lIllIIlllllIlII2;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    @Override // org.microemu.device.Device
    public boolean vibrate(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.Device
    public InputMethod getInputMethod() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.emulatorContext != null ? this.emulatorContext.getDeviceInputMethod() : getEmulatorContext().getDeviceInputMethod();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v26, types: [boolean, int] */
    public static DeviceImpl create(EmulatorContext lIllIlllIlIlIIl, ClassLoader lIllIlllIlIlIII, String lIllIlllIlIIlll, Class lIllIlllIlIIllI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        XMLElement lIllIlllIlIIlIl = a(lIllIlllIlIlIII, lIllIlllIlIIlll);
        DeviceImpl lIllIlllIlIIlII = null;
        Enumeration enumerationElements = lIllIlllIlIIlIl.b.elements();
        while (enumerationElements.hasMoreElements()) {
            XMLElement xMLElement = (XMLElement) enumerationElements.nextElement();
            if (xMLElement.c.equals(mS(((cK968.K[11] + 249) ^ 885) - 790947054, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903655381))) {
                try {
                    lIllIlllIlIIlII = (DeviceImpl) Class.forName(xMLElement.d, cK968.K[14] - 586648939, lIllIlllIlIlIII).newInstance();
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) == 0) {
                        break;
                    }
                    throw null;
                } catch (ClassNotFoundException lIllIlllIlIllll) {
                    throw new IOException(lIllIlllIlIllll.getMessage());
                } catch (IllegalAccessException lIllIlllIlIllIl) {
                    throw new IOException(lIllIlllIlIllIl.getMessage());
                } catch (InstantiationException lIllIlllIlIlllI) {
                    throw new IOException(lIllIlllIlIlllI.getMessage());
                }
            }
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (lIllIlllIlIIlII == null) {
            try {
                lIllIlllIlIIlII = (DeviceImpl) lIllIlllIlIIllI.newInstance();
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (IllegalAccessException lIllIlllIlIlIlI) {
                throw new IOException(lIllIlllIlIlIlI.getMessage());
            } catch (InstantiationException lIllIlllIlIlIll) {
                throw new IOException(lIllIlllIlIlIll.getMessage());
            }
        }
        b = lIllIlllIlIlIIl;
        lIllIlllIlIIlII.emulatorContext = lIllIlllIlIlIIl;
        lIllIlllIlIIlII.m = lIllIlllIlIIlll;
        lIllIlllIlIIlII.loadConfig(lIllIlllIlIlIII, b(lIllIlllIlIIlll), lIllIlllIlIIlIl);
        return lIllIlllIlIIlII;
    }

    @Override // org.microemu.device.Device
    public String getName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.Device
    public Vector getButtons() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.f;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void init(EmulatorContext lIllIlllIIIllII, String lIllIlllIIIlIll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        b = lIllIlllIIIllII;
        if (lIllIlllIIIlIll.startsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947055, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903655845))) {
            this.m = lIllIlllIIIlIll.substring(cK968.K[14] - 586648939);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            this.m = lIllIlllIIIlIll;
        }
        String lIllIlllIIIlIlI = lIllIlllIIIlIll.substring(cK968.K[5] - 1168746791, lIllIlllIIIlIll.lastIndexOf(mS(cK968.K[4] - 903687886, cK968.K[7] ^ 249687420, ((cK968.K[12] ^ 401) + 864) ^ 1055446916)));
        XMLElement lIllIlllIIIlIIl = a(getClass().getClassLoader(), lIllIlllIIIlIll);
        loadConfig(getClass().getClassLoader(), lIllIlllIIIlIlI, lIllIlllIIIlIIl);
    }

    public void init(EmulatorContext lIllIlllIIlIlIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            init(lIllIlllIIlIlIl, mS(((cK968.K[11] + 249) ^ 885) - 790947044, cK968.K[4] ^ 903688128, ((cK968.K[4] + 520) ^ 94) - 903654735));
        }
    }

    public static EmulatorContext getEmulatorContext() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        EmulatorContext emulatorContext = (EmulatorContext) threadContext.get();
        if (emulatorContext == null) {
            return b;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return emulatorContext;
    }

    @Override // org.microemu.device.Device
    public boolean hasPointerEvents() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.h;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.Device
    public Vector getSoftButtons() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.g;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0328  */
    /* JADX WARN: Code duplicated, block: B:51:0x036a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0378  */
    /* JADX WARN: Code duplicated, block: B:58:0x038e  */
    /* JADX WARN: Code duplicated, block: B:74:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x03a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[LOOP:1: B:23:0x015f->B:76:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static XMLElement a(XMLElement xMLElement, XMLElement lIllIlIIIlIlIII, String lIllIlIIIlIIlll) {
        XMLElement lIllIlIIIlIllIl;
        int i;
        int i2;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (n == null) {
            Hashtable hashtable = new Hashtable();
            n = hashtable;
            String strMS = mS(((cK968.K[11] + 249) ^ 885) - 790947006, cK968.K[4] ^ 903688170, ((cK968.K[4] + 520) ^ 94) - 903649471);
            String[] strArr = new String[cK968.K[14] - 586648937];
            strArr[cK968.K[5] - 1168746791] = mS(cK968.K[4] - 903688004, cK968.K[7] ^ 249687417, ((cK968.K[12] ^ 401) + 864) ^ 1055451321);
            strArr[((cK968.K[6] + 244) ^ 242) - 368121913] = mS(((cK968.K[6] + 388) ^ 247) - 368122121, (-1518186686) + cK968.K[9], cK968.K[3] ^ 954801820);
            strArr[cK968.K[13] - 570463773] = mS(((cK968.K[2] + 714) ^ 165) - 1318589100, cK968.K[12] ^ 1055413690, cK968.K[9] - 1518141248);
            hashtable.put(strMS, strArr);
        }
        if (xMLElement == null) {
            return lIllIlIIIlIlIII;
        }
        String lIllIlIIIlIlIll = lIllIlIIIlIlIII.d;
        xMLElement.d = lIllIlIIIlIlIll;
        Enumeration enumerationKeys = lIllIlIIIlIlIII.a.keys();
        while (enumerationKeys.hasMoreElements()) {
            String str = (String) enumerationKeys.nextElement();
            xMLElement.a(str, lIllIlIIIlIlIII.b(str, (Object) null));
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        Enumeration enumerationElements = lIllIlIIIlIlIII.b.elements();
        while (enumerationElements.hasMoreElements()) {
            XMLElement xMLElement2 = (XMLElement) enumerationElements.nextElement();
            String lIllIlIIIlIllII = (lIllIlIIIlIIlll + mS(((cK968.K[9] ^ 808) + 936) ^ 1518188171, ((cK968.K[0] + 194) ^ 441) - 1240755556, (-570430996) + cK968.K[13]) + xMLElement2.c).toUpperCase(Locale.ENGLISH);
            String lIllIlIIIlIlIll2 = mS(cK968.K[6] ^ 368121778, ((cK968.K[15] ^ 262) + 4) ^ 503729715, ((cK968.K[7] ^ 553) + 602) ^ 249648676);
            if (xMLElement2.d(lIllIlIIIlIlIll2, (String) null) != null) {
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                if (lIllIlIIIlIlIII.d(xMLElement2.c) <= (((cK968.K[15] ^ 799) + 720) ^ 503729915) && xMLElement.d(xMLElement2.c) <= (((cK968.K[10] ^ 391) + 502) ^ 221372092)) {
                    lIllIlIIIlIllIl = xMLElement.b(xMLElement2.c);
                }
                if (xMLElement2.a(mS(cK968.K[13] - 570463434, ((cK968.K[2] + 110) ^ 745) - 1318589303, ((cK968.K[7] ^ 748) + 697) ^ 249654059), cK968.K[3] ^ 954838593)) {
                    xMLElement2.e(mS(((cK968.K[2] + 230) ^ 977) - 1318588554, ((cK968.K[7] + 871) ^ 141) - 249688161, ((cK968.K[10] ^ 984) + 912) ^ 221346633));
                    if (lIllIlIIIlIllIl != null) {
                        xMLElement.b(lIllIlIIIlIllIl);
                        lIllIlIIIlIllIl = null;
                    }
                }
                if (lIllIlIIIlIllIl == null) {
                    xMLElement.a(xMLElement2);
                    i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    a(lIllIlIIIlIllIl, xMLElement2, lIllIlIIIlIllII);
                }
                i = cK968.K[1];
                if (((i * (i + 1)) & 1) != 0) {
                    throw null;
                }
            }
            String[] strArr2 = (String[]) n.get(lIllIlIIIlIllII);
            if (strArr2 != null) {
                lIllIlIIIlIllIl = xMLElement.a(xMLElement2.c, xMLElement2.a(strArr2));
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                String lIllIlIIIlIlIll3 = mS(((cK968.K[5] ^ 574) + 734) ^ 1168747921, cK968.K[7] ^ 249687417, ((cK968.K[7] + 201) ^ 595) - 249644171);
                lIllIlIIIlIllIl = xMLElement.b(xMLElement2.c, xMLElement2.d(lIllIlIIIlIlIll3, (String) null));
            }
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
            if (xMLElement2.a(mS(cK968.K[13] - 570463434, ((cK968.K[2] + 110) ^ 745) - 1318589303, ((cK968.K[7] ^ 748) + 697) ^ 249654059), cK968.K[3] ^ 954838593)) {
                xMLElement2.e(mS(((cK968.K[2] + 230) ^ 977) - 1318588554, ((cK968.K[7] + 871) ^ 141) - 249688161, ((cK968.K[10] ^ 984) + 912) ^ 221346633));
                if (lIllIlIIIlIllIl != null) {
                    xMLElement.b(lIllIlIIIlIllIl);
                    lIllIlIIIlIllIl = null;
                }
            }
            if (lIllIlIIIlIllIl == null) {
                xMLElement.a(xMLElement2);
                i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                a(lIllIlIIIlIllIl, xMLElement2, lIllIlIIIlIllII);
            }
            i = cK968.K[1];
            if (((i * (i + 1)) & 1) != 0) {
                throw null;
            }
        }
        return xMLElement;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v54, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v610, types: [boolean, int] */
    public void loadConfig(ClassLoader lIllIllIIllIIII, String lIllIllIIlIllll, XMLElement lIllIllIIlIlllI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String lIllIllIIlIllIl = mS(((cK968.K[11] + 249) ^ 885) - 790947233, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903645734);
        String strD = lIllIllIIlIlllI.d(lIllIllIIlIllIl, (String) null);
        if (strD != null) {
            this.a = strD;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            this.a = lIllIllIIlIllll;
        }
        String lIllIllIIlIllIl2 = mS(cK968.K[14] - 586648591, cK968.K[5] - 1168746786, cK968.K[4] - 903648662);
        String strD2 = lIllIllIIlIlllI.d(lIllIllIIlIllIl2, (String) null);
        if (strD2 == null || !strD2.endsWith(mS(cK968.K[7] ^ 249687071, ((cK968.K[12] ^ 401) + 864) ^ 1055414152, ((cK968.K[6] + 244) ^ 242) - 368082187))) {
            this.l = (-1518166691) + cK968.K[9];
        } else {
            this.l = ((cK968.K[6] + 388) ^ 247) - 368102285;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        this.h = cK968.K[3] ^ 954838593;
        this.i = cK968.K[13] - 570463775;
        this.j = ((cK968.K[2] + 714) ^ 165) - 1318589271;
        ((FontManagerImpl) getFontManager()).setAntialiasing(cK968.K[12] ^ 1055413694);
        XMLElement lIllIllIIlIlIlI = lIllIllIIlIlllI.b(mS(cK968.K[9] - 1518186330, ((cK968.K[9] ^ 808) + 936) ^ 1518188436, ((cK968.K[0] + 194) ^ 441) - 1240715571));
        DeviceDisplayImpl deviceDisplayImpl = (DeviceDisplayImpl) getDeviceDisplay();
        if (lIllIllIIlIlIlI.d(mS((-570463407) + cK968.K[13], cK968.K[6] ^ 368121821, ((cK968.K[15] ^ 262) + 4) ^ 503763820), mS(((cK968.K[7] ^ 553) + 602) ^ 249688279, ((cK968.K[15] ^ 799) + 720) ^ 503729919, ((cK968.K[10] ^ 391) + 502) ^ 221331681)).equalsIgnoreCase(mS(((cK968.K[5] ^ 574) + 734) ^ 1168747657, cK968.K[7] ^ 249687417, ((cK968.K[7] + 201) ^ 595) - 249646355))) {
            deviceDisplayImpl.setResizable(cK968.K[13] - 570463774);
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            deviceDisplayImpl.setResizable(((cK968.K[2] + 110) ^ 745) - 1318589311);
        }
        Enumeration lIllIllIIlIIllI = lIllIllIIlIlIlI.b.elements();
        while (lIllIllIIlIIllI.hasMoreElements()) {
            XMLElement lIllIllIlIIlIIl = (XMLElement) lIllIllIIlIIllI.nextElement();
            if (lIllIllIlIIlIIl.c.equals(mS(((cK968.K[7] ^ 748) + 697) ^ 249689032, cK968.K[3] ^ 954838600, ((cK968.K[2] + 230) ^ 977) - 1318551786))) {
                deviceDisplayImpl.setNumColors(Integer.parseInt(lIllIllIlIIlIIl.d));
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIllIllIlIIlIIl.c.equals(mS(((cK968.K[7] + 871) ^ 141) - 249687774, ((cK968.K[10] ^ 984) + 912) ^ 221372975, (-1168709643) + cK968.K[5]))) {
                deviceDisplayImpl.setIsColor(a(lIllIllIlIIlIIl.d));
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIllIllIlIIlIIl.c.equals(mS(cK968.K[9] - 1518186289, ((cK968.K[5] ^ 598) + 452) ^ 1168747835, cK968.K[12] ^ 1055442458))) {
                deviceDisplayImpl.setNumAlphaLevels(Integer.parseInt(lIllIllIlIIlIIl.d));
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIllIllIlIIlIIl.c.equals(mS(cK968.K[9] ^ 1518186851, ((cK968.K[5] ^ 247) + 229) ^ 1168747199, ((cK968.K[14] + 653) ^ 333) - 586611286))) {
                deviceDisplayImpl.setBackgroundColor(new Color(Integer.parseInt(lIllIllIlIIlIIl.d, ((cK968.K[12] + 434) ^ 403) - 1055413971)));
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIllIllIlIIlIIl.c.equals(mS(cK968.K[7] - 249686995, cK968.K[4] - 903688156, ((cK968.K[8] + 526) ^ 443) - 406573163))) {
                deviceDisplayImpl.setForegroundColor(new Color(Integer.parseInt(lIllIllIlIIlIIl.d, ((cK968.K[2] + 374) ^ 28) - 1318589042)));
                int i9 = cK968.K[1];
                if (((i9 * (i9 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIllIllIlIIlIIl.c.equals(mS(((cK968.K[0] + 905) ^ 804) - 1240755256, ((cK968.K[7] + 448) ^ 742) - 249687506, cK968.K[6] ^ 368161602))) {
                Rectangle rectangleB = b(lIllIllIlIIlIIl);
                if (deviceDisplayImpl.isResizable()) {
                    rectangleB.x = cK968.K[15] ^ 503729973;
                    rectangleB.y = ((cK968.K[6] ^ 601) + 152) ^ 368121381;
                }
                deviceDisplayImpl.setDisplayRectangle(rectangleB);
                int i10 = cK968.K[1];
                if (((i10 * (i10 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (!lIllIllIlIIlIIl.c.equals(mS((-1055413552) + cK968.K[12], (-586648931) + cK968.K[14], cK968.K[9] ^ 1518144882))) {
                continue;
            } else if (deviceDisplayImpl.isResizable()) {
                deviceDisplayImpl.setDisplayPaintable(new Rectangle(cK968.K[15] ^ 503729973, ((cK968.K[1] ^ 30) + 292) ^ 740172921, deviceDisplayImpl.getFullWidth(), deviceDisplayImpl.getFullHeight()));
                int i11 = cK968.K[1];
                if (((i11 * (i11 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                deviceDisplayImpl.setDisplayPaintable(b(lIllIllIlIIlIIl));
                int i12 = cK968.K[1];
                if (((i12 * (i12 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        Enumeration lIllIllIIlIIllI2 = lIllIllIIlIlIlI.b.elements();
        while (lIllIllIIlIIllI2.hasMoreElements()) {
            XMLElement lIllIllIIlllIll = (XMLElement) lIllIllIIlIIllI2.nextElement();
            if (lIllIllIIlllIll.c.equals(mS(((cK968.K[4] ^ 742) + 309) ^ 903688065, (-1168746788) + cK968.K[5], (-368082967) + cK968.K[6]))) {
                String lIllIllIIlIllIl3 = mS(cK968.K[5] - 1168746689, ((cK968.K[5] ^ 211) + 1000) ^ 1168747992, cK968.K[1] ^ 740197569);
                if (!lIllIllIIlllIll.d(lIllIllIIlIllIl3, (String) null).equals(mS(cK968.K[11] ^ 790947278, (-1318588710) + cK968.K[2], ((cK968.K[12] + 867) ^ 979) - 1055376345))) {
                    String lIllIllIIlIllIl4 = mS(((cK968.K[1] ^ 190) + 944) ^ 740173763, ((cK968.K[8] ^ 210) + 669) ^ 406611769, ((cK968.K[15] + 270) ^ 378) - 503687599);
                    if (!lIllIllIIlllIll.d(lIllIllIIlIllIl4, (String) null).equals(mS((-1168746350) + cK968.K[5], cK968.K[0] ^ 1240755230, ((cK968.K[12] + 489) ^ 949) - 1055353737))) {
                        String lIllIllIIlIllIl5 = mS(cK968.K[13] ^ 570463865, (-1518186687) + cK968.K[9], ((cK968.K[11] + 676) ^ 182) - 790904865);
                        if (lIllIllIIlllIll.d(lIllIllIIlIllIl5, (String) null).equals(mS(((cK968.K[1] + 674) ^ 554) - 740173322, ((cK968.K[14] + 175) ^ 988) - 586649027, cK968.K[6] - 368062391))) {
                            String lIllIllIIlIllIl6 = mS(cK968.K[14] - 586648491, ((cK968.K[13] ^ 588) + 511) ^ 570463830, cK968.K[15] ^ 503752324);
                            if (lIllIllIIlllIll.d(lIllIllIIlIllIl6, (String) null).equals(mS((-368121359) + cK968.K[6], cK968.K[9] ^ 1518186688, (-903628468) + cK968.K[4]))) {
                                String lIllIllIIlIllIl7 = mS((-570463319) + cK968.K[13], cK968.K[10] ^ 221371715, cK968.K[9] ^ 1518164578);
                                deviceDisplayImpl.setMode123Image(new PositionedImage(b(lIllIllIIllIIII, lIllIllIIlIllll, lIllIllIIlllIll.d(lIllIllIIlIllIl7, (String) null)), b(lIllIllIIlllIll.b(mS(cK968.K[7] ^ 249687539, cK968.K[5] ^ 1168746798, ((cK968.K[11] ^ 816) + 132) ^ 790911612)))));
                                int i13 = cK968.K[1];
                                if (((i13 * (i13 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                String lIllIllIIlIllIl8 = mS(((cK968.K[5] ^ 761) + 817) ^ 1168748238, cK968.K[11] - 790946933, cK968.K[8] - 406551233);
                                if (lIllIllIIlllIll.d(lIllIllIIlIllIl8, (String) null).equals(mS((-1055413235) + cK968.K[12], cK968.K[6] ^ 368121815, (-570403855) + cK968.K[13]))) {
                                    String lIllIllIIlIllIl9 = mS(((cK968.K[11] ^ 187) + 807) ^ 790947361, cK968.K[12] - 1055413691, ((cK968.K[11] ^ 453) + 138) ^ 790891751);
                                    deviceDisplayImpl.setModeAbcLowerImage(new PositionedImage(b(lIllIllIIllIIII, lIllIllIIlIllll, lIllIllIIlllIll.d(lIllIllIIlIllIl9, (String) null)), b(lIllIllIIlllIll.b(mS((-570463633) + cK968.K[13], ((cK968.K[13] + 726) ^ 591) - 570464945, ((cK968.K[2] + 620) ^ 883) - 1318540086)))));
                                    int i14 = cK968.K[1];
                                    if (((i14 * (i14 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else {
                                    String lIllIllIIlIllIl10 = mS(cK968.K[8] - 406610609, cK968.K[2] ^ 1318588716, ((cK968.K[8] + 48) ^ 190) - 406551147);
                                    if (lIllIllIIlllIll.d(lIllIllIIlIllIl10, (String) null).equals(mS((-1168746329) + cK968.K[5], ((cK968.K[11] ^ 914) + 634) ^ 790948454, cK968.K[0] - 1240695195))) {
                                        String lIllIllIIlIllIl11 = mS(((cK968.K[1] + 985) ^ 675) - 740172735, ((cK968.K[2] ^ 956) + 614) ^ 1318589689, cK968.K[6] ^ 368180597);
                                        deviceDisplayImpl.setModeAbcUpperImage(new PositionedImage(b(lIllIllIIllIIII, lIllIllIIlIllll, lIllIllIIlllIll.d(lIllIllIIlIllIl11, (String) null)), b(lIllIllIIlllIll.b(mS(cK968.K[13] ^ 570463889, ((cK968.K[5] ^ 689) + 519) ^ 1168747924, (-1240706665) + cK968.K[0])))));
                                        int i15 = cK968.K[1];
                                        if (((i15 * (i15 + 1)) & 1) != 0) {
                                            throw null;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
                int lIllIllIlIIlIII = this.l;
                String lIllIllIIlIllIl12 = mS(cK968.K[9] - 1518186589, ((cK968.K[2] + 742) ^ 138) - 1318589568, (-1518143801) + cK968.K[9]);
                String strD3 = lIllIllIIlllIll.d(lIllIllIIlIllIl12, (String) null);
                Rectangle lIllIllIlIIIllI = b(lIllIllIIlllIll.b(mS(((cK968.K[8] + 772) ^ 387) - 406611559, ((cK968.K[10] ^ 8) + 57) ^ 221371784, ((cK968.K[12] + 843) ^ 814) - 1055366262)));
                String lIllIllIIlIllIl13 = mS(((cK968.K[5] + 225) ^ 558) - 1168746078, (-903688163) + cK968.K[4], ((cK968.K[15] ^ 707) + 213) ^ 503751786);
                Image imageB = b(lIllIllIIllIIII, lIllIllIIlIllll, lIllIllIIlllIll.d(lIllIllIIlIllIl13, (String) null));
                String lIllIllIIlIllIl14 = mS(cK968.K[1] - 740172163, cK968.K[6] - 368121809, cK968.K[8] - 406550993);
                getSoftButtons().addElement(deviceDisplayImpl.createSoftButton(lIllIllIlIIlIII, strD3, lIllIllIlIIIllI, imageB, b(lIllIllIIllIIII, lIllIllIIlIllll, lIllIllIIlllIll.d(lIllIllIIlIllIl14, (String) null))));
                int i16 = cK968.K[1];
                if (((i16 * (i16 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIllIllIIlllIll.c.equals(mS(((cK968.K[9] ^ 766) + 227) ^ 1518187249, cK968.K[9] ^ 1518186695, (-570403614) + cK968.K[13]))) {
                Image lIllIllIIllllll = null;
                Image lIllIllIIlllllI = null;
                Enumeration lIllIllIIllllIl = lIllIllIIlllIll.b.elements();
                while (lIllIllIIllllIl.hasMoreElements()) {
                    XMLElement xMLElement = (XMLElement) lIllIllIIllllIl.nextElement();
                    if (xMLElement.c.equals(mS(((cK968.K[10] ^ 717) + 402) ^ 221372587, cK968.K[9] - 1518186688, ((cK968.K[11] ^ 714) + 722) ^ 790920760))) {
                        String lIllIllIIlIllIl15 = mS(((cK968.K[11] ^ 17) + 604) ^ 790947490, (-406611054) + cK968.K[8], ((cK968.K[1] + 151) ^ 971) - 740128927);
                        if (xMLElement.d(lIllIllIIlIllIl15, (String) null).equals(mS(cK968.K[10] ^ 221371547, ((cK968.K[13] ^ 820) + 234) ^ 570463763, ((cK968.K[5] ^ 722) + 958) ^ 1168720426))) {
                            String lIllIllIIlIllIl16 = mS((-1055413238) + cK968.K[12], cK968.K[4] ^ 903688165, ((cK968.K[8] ^ 726) + 52) ^ 406621305);
                            lIllIllIIllllll = b(lIllIllIIllIIII, lIllIllIIlIllll, xMLElement.d(lIllIllIIlIllIl16, (String) null));
                            int i17 = cK968.K[1];
                            if (((i17 * (i17 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            String lIllIllIIlIllIl17 = mS(cK968.K[15] ^ 503730003, ((cK968.K[15] + 339) ^ 343) - 503730651, ((cK968.K[13] ^ 183) + 231) ^ 570437637);
                            if (xMLElement.d(lIllIllIIlIllIl17, (String) null).equals(mS(cK968.K[5] ^ 1168746694, cK968.K[13] ^ 570463768, (-368060746) + cK968.K[6]))) {
                                String lIllIllIIlIllIl18 = mS((-1518186235) + cK968.K[9], ((cK968.K[14] ^ 311) + 387) ^ 586649053, cK968.K[9] - 1518126626);
                                lIllIllIIlllllI = b(lIllIllIIllIIII, lIllIllIIlIllll, xMLElement.d(lIllIllIIlIllIl18, (String) null));
                            }
                        }
                    }
                    int i18 = cK968.K[1];
                    if (((i18 * (i18 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                String lIllIllIIlIllIl19 = mS(cK968.K[2] ^ 1318588750, cK968.K[6] ^ 368121808, (-1240712336) + cK968.K[0]);
                getSoftButtons().addElement(deviceDisplayImpl.createSoftButton(this.l, lIllIllIIlllIll.d(lIllIllIIlIllIl19, (String) null), b(lIllIllIIlllIll.b(mS(cK968.K[6] - 368121670, cK968.K[1] - 740172610, cK968.K[1] - 740124058))), lIllIllIIllllll, lIllIllIIlllllI));
                int i19 = cK968.K[1];
                if (((i19 * (i19 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lIllIllIIlllIll.c.equals(mS((-586648471) + cK968.K[14], (-1168746785) + cK968.K[5], ((cK968.K[10] ^ 166) + 589) ^ 221318280))) {
                String lIllIllIIlIllIl20 = mS(cK968.K[1] - 740172517, cK968.K[14] ^ 586648936, cK968.K[9] - 1518143801);
                if (lIllIllIIlllIll.d(lIllIllIIlIllIl20, (String) null).equals(mS(cK968.K[9] ^ 1518186627, (-1318588707) + cK968.K[2], cK968.K[15] ^ 503770666))) {
                    Rectangle lIllIllIlIIIIIl = b(lIllIllIIlllIll.b(mS(((cK968.K[9] ^ 56) + 877) ^ 1518187750, (-406611049) + cK968.K[8], cK968.K[1] ^ 740204282)));
                    Enumeration enumerationElements = lIllIllIIlllIll.b.elements();
                    while (enumerationElements.hasMoreElements()) {
                        XMLElement lIllIllIlIIIIll = (XMLElement) enumerationElements.nextElement();
                        if (lIllIllIlIIIIll.c.equals(mS(cK968.K[7] - 249686985, ((cK968.K[2] + 979) ^ 834) - 1318590390, (-790908092) + cK968.K[11]))) {
                            String lIllIllIIlIllIl21 = mS(cK968.K[10] - 221371610, (-1168746787) + cK968.K[5], ((cK968.K[8] + 209) ^ 95) - 406568338);
                            if (lIllIllIlIIIIll.d(lIllIllIIlIllIl21, (String) null).equals(mS(cK968.K[8] - 406610605, cK968.K[2] ^ 1318588715, ((cK968.K[11] + 194) ^ 96) - 790887465))) {
                                String lIllIllIIlIllIl22 = mS(cK968.K[7] ^ 249687221, ((cK968.K[5] + 135) ^ 754) - 1168747353, ((cK968.K[12] ^ 712) + 409) ^ 1055437742);
                                deviceDisplayImpl.setMode123Image(new PositionedImage(b(lIllIllIIllIIII, lIllIllIIlIllll, lIllIllIlIIIIll.d(lIllIllIIlIllIl22, (String) null)), lIllIllIlIIIIIl));
                                int i20 = cK968.K[1];
                                if (((i20 * (i20 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                String lIllIllIIlIllIl23 = mS(((cK968.K[4] ^ 380) + 542) ^ 903688414, cK968.K[9] ^ 1518186695, ((cK968.K[8] + 392) ^ 986) - 406568598);
                                if (lIllIllIlIIIIll.d(lIllIllIIlIllIl23, (String) null).equals(mS(((cK968.K[4] + 653) ^ 202) - 903688430, cK968.K[11] - 790946934, ((cK968.K[6] + 361) ^ 319) - 368061938))) {
                                    String lIllIllIIlIllIl24 = mS(cK968.K[4] - 903687710, (-249687418) + cK968.K[7], cK968.K[6] ^ 368180597);
                                    deviceDisplayImpl.setModeAbcLowerImage(new PositionedImage(b(lIllIllIIllIIII, lIllIllIIlIllll, lIllIllIlIIIIll.d(lIllIllIIlIllIl24, (String) null)), lIllIllIlIIIIIl));
                                    int i21 = cK968.K[1];
                                    if (((i21 * (i21 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else {
                                    String lIllIllIIlIllIl25 = mS(cK968.K[9] - 1518186589, ((cK968.K[2] ^ 609) + 498) ^ 1318589759, ((cK968.K[8] ^ 600) + 747) ^ 406638239);
                                    if (lIllIllIlIIIIll.d(lIllIllIIlIllIl25, (String) null).equals(mS(cK968.K[10] - 221371250, (-1168746788) + cK968.K[5], ((cK968.K[10] ^ 481) + 66) ^ 221329052))) {
                                        String lIllIllIIlIllIl26 = mS((-503729517) + cK968.K[15], ((cK968.K[8] + 466) ^ 149) - 406611662, cK968.K[4] - 903628101);
                                        deviceDisplayImpl.setModeAbcUpperImage(new PositionedImage(b(lIllIllIIllIIII, lIllIllIIlIllll, lIllIllIlIIIIll.d(lIllIllIIlIllIl26, (String) null)), lIllIllIlIIIIIl));
                                    }
                                }
                            }
                        }
                        int i22 = cK968.K[1];
                        if (((i22 * (i22 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    int i23 = cK968.K[1];
                    if (((i23 * (i23 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    continue;
                }
            } else {
                continue;
            }
        }
        Enumeration lIllIllIIllIIlI = lIllIllIIlIlllI.b.elements();
        while (lIllIllIIllIIlI.hasMoreElements()) {
            XMLElement xMLElement2 = (XMLElement) lIllIllIIllIIlI.nextElement();
            if (xMLElement2.c.equals(mS(((cK968.K[14] ^ 612) + 549) ^ 586649797, ((cK968.K[9] + 589) ^ 558) - 1518186797, cK968.K[1] - 740111360))) {
                Enumeration lIllIllIIllIlll = xMLElement2.b.elements();
                while (lIllIllIIllIlll.hasMoreElements()) {
                    XMLElement lIllIllIIlIlIlI2 = (XMLElement) lIllIllIIllIlll.nextElement();
                    if (lIllIllIIlIlIlI2.c.equals(mS(cK968.K[6] - 368121307, ((cK968.K[8] ^ 45) + 650) ^ 406611686, cK968.K[9] - 1518128681))) {
                        Map map = this.k;
                        String lIllIllIIlIllIl27 = mS(((cK968.K[14] ^ 517) + 171) ^ 586649714, (-1318588708) + cK968.K[2], ((cK968.K[15] ^ 957) + 544) ^ 503769378);
                        String strD4 = lIllIllIIlIlIlI2.d(lIllIllIIlIllIl27, (String) null);
                        String lIllIllIIlIllIl28 = mS(((cK968.K[1] + 778) ^ 646) - 740172491, ((cK968.K[10] + 573) ^ 425) - 221372111, ((cK968.K[0] + 283) ^ 90) - 1240697448);
                        map.put(strD4, lIllIllIIlIlIlI2.d(lIllIllIIlIllIl28, (String) null));
                        int i24 = cK968.K[1];
                        if (((i24 * (i24 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
                int i25 = cK968.K[1];
                if (((i25 * (i25 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (xMLElement2.c.equals(mS(((cK968.K[6] ^ 44) + 534) ^ 368122810, cK968.K[8] ^ 406611057, ((cK968.K[13] + 799) ^ 683) - 570426328)) && !((DeviceDisplayImpl) getDeviceDisplay()).isResizable()) {
                try {
                    String lIllIllIIlIllIl29 = mS(((cK968.K[8] ^ 504) + 630) ^ 406612070, (-1318588708) + cK968.K[2], ((cK968.K[2] + 974) ^ 376) - 1318546948);
                    if (xMLElement2.d(lIllIllIIlIllIl29, (String) null).equals(mS(((cK968.K[11] + 823) ^ 263) - 790947036, cK968.K[6] - 368121806, cK968.K[14] ^ 586637557))) {
                        String lIllIllIIlIllIl30 = mS(cK968.K[14] - 586648484, ((cK968.K[2] + 400) ^ 923) - 1318588704, ((cK968.K[2] + 795) ^ 392) - 1318529834);
                        this.c = b(lIllIllIIllIIII, lIllIllIIlIllll, xMLElement2.d(lIllIllIIlIllIl30, (String) null));
                        int i26 = cK968.K[1];
                        if (((i26 * (i26 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        String lIllIllIIlIllIl31 = mS(((cK968.K[4] + 447) ^ 960) - 903688703, ((cK968.K[14] + 908) ^ 928) - 586650452, ((cK968.K[14] ^ 789) + 579) ^ 586626870);
                        if (xMLElement2.d(lIllIllIIlIllIl31, (String) null).equals(mS(cK968.K[7] ^ 249687920, (-903688162) + cK968.K[4], cK968.K[2] - 1318530171))) {
                            String lIllIllIIlIllIl32 = mS(((cK968.K[10] ^ 222) + 36) ^ 221371402, (-221371709) + cK968.K[10], ((cK968.K[9] ^ 699) + 268) ^ 1518164261);
                            this.d = b(lIllIllIIllIIII, lIllIllIIlIllll, xMLElement2.d(lIllIllIIlIllIl32, (String) null));
                            int i27 = cK968.K[1];
                            if (((i27 * (i27 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            String lIllIllIIlIllIl33 = mS(((cK968.K[11] ^ 188) + 101) ^ 790947148, (-406611054) + cK968.K[8], ((cK968.K[11] + 112) ^ 733) - 790904490);
                            if (xMLElement2.d(lIllIllIIlIllIl33, (String) null).equals(mS(((cK968.K[3] + 424) ^ 72) - 954838464, (-1518186684) + cK968.K[9], ((cK968.K[14] ^ 187) + 432) ^ 586637581))) {
                                String lIllIllIIlIllIl34 = mS(cK968.K[15] ^ 503729917, cK968.K[2] ^ 1318588715, (-1168686726) + cK968.K[5]);
                                this.e = b(lIllIllIIllIIII, lIllIllIIlIllll, xMLElement2.d(lIllIllIIlIllIl34, (String) null));
                            }
                        }
                    }
                    int i28 = cK968.K[1];
                    if (((i28 * (i28 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (IOException e) {
                    PrintStream lIllIllIIllIllI = System.out;
                    StringBuffer stringBuffer = new StringBuffer(mS(cK968.K[13] - 570463246, ((cK968.K[10] ^ 57) + 669) ^ 221372442, ((cK968.K[3] + 796) ^ 588) - 954780984));
                    String lIllIllIIlIllIl35 = mS(cK968.K[10] - 221371256, ((cK968.K[5] + 282) ^ 21) - 1168747089, (-368061747) + cK968.K[6]);
                    lIllIllIIllIllI.println(stringBuffer.append(xMLElement2.d(lIllIllIIlIllIl35, (String) null)).toString());
                    return;
                }
            } else if (xMLElement2.c.equals(mS(((cK968.K[10] + 50) ^ 826) - 221371435, ((cK968.K[9] ^ 472) + 551) ^ 1518187335, (-790888041) + cK968.K[11]))) {
                a(lIllIllIIllIIII, lIllIllIIlIllll, xMLElement2);
                int i29 = cK968.K[1];
                if (((i29 * (i29 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (xMLElement2.c.equals(mS(cK968.K[10] ^ 221371648, ((cK968.K[3] ^ 346) + 619) ^ 954839427, (-954797346) + cK968.K[3])) || xMLElement2.c.equals(mS(((cK968.K[7] ^ 305) + 556) ^ 249687130, ((cK968.K[9] + 791) ^ 989) - 1518186495, ((cK968.K[2] + 629) ^ 789) - 1318529414))) {
                a(xMLElement2);
            }
            int i30 = cK968.K[1];
            if (((i30 * (i30 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    static {
        mS_i0(fD);
        mS_i1(fD);
        DEFAULT_LOCATION = mS(291, 38, 33889);
        RESIZABLE_LOCATION = mS(554, 40, 64394);
        threadContext = new InheritableThreadLocal();
    }

    public static String b(String lIllIIllllllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIllIIllllllIII.substring(((cK968.K[11] + 249) ^ 885) - 790947335, lIllIIllllllIII.lastIndexOf(mS(cK968.K[4] ^ 903687934, ((cK968.K[4] + 520) ^ 94) - 903688623, cK968.K[14] - 586616161)));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void setThreadEmulatorContext(EmulatorContext lIllIllIllllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            threadContext.set(lIllIllIllllIll);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(ClassLoader lIllIlIlllIlIII, String lIllIlIlllIIlll, XMLElement lIllIlIlllIIllI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        FontManagerImpl fontManagerImpl = (FontManagerImpl) getFontManager();
        String lIllIlIlllIIIll = lIllIlIlllIIllI.d(mS(((cK968.K[11] + 249) ^ 885) - 790946741, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903623434), (String) null);
        int i2 = cK968.K[14] - 586648940;
        if (lIllIlIlllIIIll != null && lIllIlIlllIIIll.equals(mS(cK968.K[5] - 1168746193, cK968.K[4] - 903688154, cK968.K[7] ^ 249631407))) {
            i2 = ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
        }
        fontManagerImpl.setAntialiasing(i2);
        Enumeration lIllIlIlllIIIIl = lIllIlIlllIIllI.b.elements();
        while (lIllIlIlllIIIIl.hasMoreElements()) {
            XMLElement xMLElement = (XMLElement) lIllIlIlllIIIIl.nextElement();
            if (xMLElement.c.equals(mS(((cK968.K[6] + 244) ^ 242) - 368121756, ((cK968.K[6] + 388) ^ 247) - 368122283, (-1518137633) + cK968.K[9]))) {
                String lIllIlIlllIllIl = xMLElement.d(mS(cK968.K[3] ^ 954838755, cK968.K[13] - 570463771, ((cK968.K[2] + 714) ^ 165) - 1318540321), (String) null).toLowerCase();
                String lIllIlIlllIllII = xMLElement.d(mS(cK968.K[12] ^ 1055413528, cK968.K[9] - 1518186686, ((cK968.K[9] ^ 808) + 936) ^ 1518143310), (String) null).toLowerCase();
                String lIllIlIlllIlIll = xMLElement.d(mS(((cK968.K[0] + 194) ^ 441) - 1240755386, (-570463771) + cK968.K[13], cK968.K[6] ^ 368158295), (String) null).toLowerCase();
                if (lIllIlIlllIllIl.startsWith(mS(((cK968.K[15] ^ 262) + 4) ^ 503729237, ((cK968.K[7] ^ 553) + 602) ^ 249688491, ((cK968.K[15] ^ 799) + 720) ^ 503758579))) {
                    lIllIlIlllIllIl = lIllIlIlllIllIl.substring(((cK968.K[10] ^ 391) + 502) ^ 221372088);
                }
                if (lIllIlIlllIllII.startsWith(mS(((cK968.K[5] ^ 574) + 734) ^ 1168748432, cK968.K[7] ^ 249687419, ((cK968.K[7] + 201) ^ 595) - 249625152))) {
                    lIllIlIlllIllII = lIllIlIlllIllII.substring(cK968.K[13] - 570463769);
                }
                if (lIllIlIlllIlIll.startsWith(mS(((cK968.K[2] + 110) ^ 745) - 1318588690, ((cK968.K[7] ^ 748) + 697) ^ 249688655, cK968.K[3] ^ 954817761))) {
                    lIllIlIlllIlIll = lIllIlIlllIlIll.substring(((cK968.K[2] + 230) ^ 977) - 1318588890);
                }
                Enumeration lIllIlIlllIlIlI = xMLElement.b.elements();
                while (lIllIlIlllIlIlI.hasMoreElements()) {
                    XMLElement lIllIlIllllIIlI = (XMLElement) lIllIlIlllIlIlI.nextElement();
                    if (lIllIlIllllIIlI.c.equals(mS(((cK968.K[7] + 871) ^ 141) - 249687994, ((cK968.K[10] ^ 984) + 912) ^ 221372974, (-1168701418) + cK968.K[5]))) {
                        fontManagerImpl.setFont(lIllIlIlllIllIl, lIllIlIlllIllII, lIllIlIlllIlIll, fontManagerImpl.createSystemFont(lIllIlIllllIIlI.d(mS(cK968.K[9] - 1518186589, ((cK968.K[5] ^ 598) + 452) ^ 1168747825, cK968.K[12] ^ 1055453748), (String) null), lIllIlIllllIIlI.d(mS(cK968.K[9] ^ 1518186597, ((cK968.K[5] ^ 247) + 229) ^ 1168747184, ((cK968.K[14] + 653) ^ 333) - 586603991), (String) null), Integer.parseInt(lIllIlIllllIIlI.d(mS(((cK968.K[12] + 434) ^ 403) - 1055413816, cK968.K[7] - 249687417, cK968.K[4] - 903642723), (String) null)), i2));
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (lIllIlIllllIIlI.c.equals(mS(((cK968.K[8] + 526) ^ 443) - 406611145, ((cK968.K[2] + 374) ^ 28) - 1318589055, ((cK968.K[0] + 905) ^ 804) - 1240693332))) {
                        String lIllIlIllllIIIl = lIllIlIllllIIlI.d(mS(((cK968.K[7] + 448) ^ 742) - 249687059, cK968.K[6] ^ 368121815, cK968.K[15] ^ 503752084), (String) null);
                        String lIllIlIllllIIII = lIllIlIllllIIlI.d(mS(((cK968.K[6] ^ 601) + 152) ^ 368121475, (-1055413689) + cK968.K[12], (-586603663) + cK968.K[14]), (String) null);
                        fontManagerImpl.setFont(lIllIlIlllIllIl, lIllIlIlllIllII, lIllIlIlllIlIll, fontManagerImpl.createTrueTypeFont(a(lIllIlIlllIlIII, lIllIlIlllIIlll, lIllIlIllllIIIl), lIllIlIllllIIII, Integer.parseInt(lIllIlIllllIIlI.d(mS(cK968.K[9] ^ 1518186600, cK968.K[15] ^ 503729969, ((cK968.K[1] ^ 30) + 292) ^ 740201978), (String) null)), i2));
                    }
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

    @Override // org.microemu.device.Device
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

    @Override // org.microemu.device.Device
    public Map getSystemProperties() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.k;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static XMLElement a(ClassLoader lIllIlIIlIIIlII, String lIllIlIIlIIIIll) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        InputStream resourceAsStream = lIllIlIIlIIIlII.getResourceAsStream(lIllIlIIlIIIIll);
        if (resourceAsStream == null) {
            throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790946706, cK968.K[4] ^ 903688185, ((cK968.K[4] + 520) ^ 94) - 903625722) + lIllIlIIlIIIIll);
        }
        try {
            XMLElement lIllIlIIlIIIllI = a(resourceAsStream);
            IOUtils.closeQuietly(resourceAsStream);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            String lIllIlIIlIIIlIl = lIllIlIIlIIIllI.d(mS(cK968.K[14] - 586648280, cK968.K[5] - 1168746784, cK968.K[4] - 903624829), (String) null);
            if (lIllIlIIlIIIlIl == null) {
                return lIllIlIIlIIIllI;
            }
            XMLElement xMLElementA = a(a(lIllIlIIlIIIlII, a(b(lIllIlIIlIIIIll), lIllIlIIlIIIlIl)), lIllIlIIlIIIllI, mS(cK968.K[7] ^ 249687141, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368089135));
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
            return xMLElementA;
        } catch (Throwable th) {
            IOUtils.closeQuietly(resourceAsStream);
            throw th;
        }
    }

    @Override // org.microemu.device.Device
    public DeviceDisplay getDeviceDisplay() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.emulatorContext != null ? this.emulatorContext.getDeviceDisplay() : getEmulatorContext().getDeviceDisplay();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static boolean a(String lIllIlIIlIlllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIllIlIIlIlllII.toLowerCase().equals(new String(mS(((cK968.K[11] + 249) ^ 885) - 790946953, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903647918)).toLowerCase());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Polygon c(XMLElement lIllIlIIllIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Polygon lIllIlIIllIIlIl = new Polygon();
        Enumeration enumerationElements = lIllIlIIllIIllI.b.elements();
        while (enumerationElements.hasMoreElements()) {
            XMLElement lIllIlIIllIIlll = (XMLElement) enumerationElements.nextElement();
            if (lIllIlIIllIIlll.c.equals(mS(((cK968.K[11] + 249) ^ 885) - 790946668, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903637354))) {
                String lIllIlIIllIlIIl = mS(cK968.K[14] - 586648268, cK968.K[5] - 1168746790, cK968.K[4] - 903636531);
                int i2 = Integer.parseInt(lIllIlIIllIIlll.d(lIllIlIIllIlIIl, (String) null));
                String lIllIlIIllIlIIl2 = mS(cK968.K[7] ^ 249688028, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368070242);
                lIllIlIIllIIlIl.addPoint(i2, Integer.parseInt(lIllIlIIllIIlll.d(lIllIlIIllIlIIl2, (String) null)));
            }
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lIllIlIIllIIlIl;
    }

    @Override // org.microemu.device.Device
    public Image getPressedImage() {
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

    public static Rectangle b(XMLElement lIllIlIIlllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Rectangle rectangle = new Rectangle();
        Enumeration lIllIlIIlllIlII = lIllIlIIlllIllI.b.elements();
        while (lIllIlIIlllIlII.hasMoreElements()) {
            XMLElement xMLElement = (XMLElement) lIllIlIIlllIlII.nextElement();
            if (xMLElement.c.equals(mS(((cK968.K[11] + 249) ^ 885) - 790946663, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903636989))) {
                rectangle.x = Integer.parseInt(xMLElement.d);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (xMLElement.c.equals(mS(cK968.K[14] - 586648267, cK968.K[5] - 1168746790, cK968.K[4] - 903636494))) {
                rectangle.y = Integer.parseInt(xMLElement.d);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (xMLElement.c.equals(mS(cK968.K[7] ^ 249688031, ((cK968.K[12] ^ 401) + 864) ^ 1055414154, ((cK968.K[6] + 244) ^ 242) - 368070385))) {
                rectangle.width = Integer.parseInt(xMLElement.d);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (xMLElement.c.equals(mS(((cK968.K[6] + 388) ^ 247) - 368121608, (-1518186685) + cK968.K[9], cK968.K[3] ^ 954819668))) {
                rectangle.height = Integer.parseInt(xMLElement.d);
            }
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return rectangle;
    }

    @Override // org.microemu.device.Device
    public Image getNormalImage() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Image b(ClassLoader lIllIIlllIllllI, String lIllIIlllIllIII, String lIllIIlllIlllII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        return ((DeviceDisplayImpl) getDeviceDisplay()).createSystemImage(a(lIllIIlllIllllI, lIllIIlllIllIII, lIllIIlllIlllII));
    }

    @Override // org.microemu.device.Device
    public FontManager getFontManager() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.emulatorContext != null ? this.emulatorContext.getDeviceFontManager() : getEmulatorContext().getDeviceFontManager();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.Device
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

    public static URL a(ClassLoader lIllIIllllIllII, String lIllIIllllIlIll, String lIllIIllllIlIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String lIllIIllllIlIll2 = a(lIllIIllllIlIll, lIllIIllllIlIlI);
        URL resource = lIllIIllllIllII.getResource(lIllIIllllIlIll2);
        if (resource == null) {
            throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790946650, cK968.K[4] ^ 903688176, ((cK968.K[4] + 520) ^ 94) - 903636365) + lIllIIllllIlIll2);
        }
        return resource;
    }

    @Override // org.microemu.device.Device
    public Image getOverImage() {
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

    @Override // org.microemu.device.Device
    public boolean hasPointerMotionEvents() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.i;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 5678;
        sArr[1] = 11364;
        sArr[2] = -21025;
        sArr[3] = -8120;
        sArr[4] = 11361;
        sArr[5] = 10329;
        sArr[6] = -31172;
        sArr[7] = 663;
        sArr[8] = -395;
        sArr[9] = -20256;
        sArr[10] = 7128;
        sArr[11] = 21151;
        sArr[12] = 43;
        sArr[13] = -28118;
        sArr[14] = -11903;
        sArr[15] = 16257;
        sArr[16] = 1592;
        sArr[17] = -9134;
        sArr[18] = 24049;
        sArr[19] = -4010;
        sArr[20] = 15447;
        sArr[21] = 6251;
        sArr[22] = -18902;
        sArr[23] = 4709;
        sArr[24] = -4541;
        sArr[25] = -16146;
        sArr[26] = 11174;
        sArr[27] = -30099;
        sArr[28] = 26621;
        sArr[29] = -26084;
        sArr[30] = 14671;
        sArr[31] = -14485;
        sArr[32] = -4600;
        sArr[33] = -7038;
        sArr[34] = 28161;
        sArr[35] = -32701;
        sArr[36] = 25670;
        sArr[37] = 18534;
        sArr[38] = 15821;
        sArr[39] = 12838;
        sArr[40] = -14740;
        sArr[41] = 18717;
        sArr[42] = -27695;
        sArr[43] = -1386;
        sArr[44] = 30758;
        sArr[45] = 21023;
        sArr[46] = 22800;
        sArr[47] = 5904;
        sArr[48] = -4557;
        sArr[49] = -2935;
        sArr[50] = 20010;
        sArr[51] = -10163;
        sArr[52] = -15280;
        sArr[53] = -4018;
        sArr[54] = -8763;
        sArr[55] = -32120;
        sArr[56] = -2482;
        sArr[57] = -10047;
        sArr[58] = -15327;
        sArr[59] = -7645;
        sArr[60] = -24649;
        sArr[61] = -11824;
        sArr[62] = -5739;
        sArr[63] = 10161;
        sArr[64] = 26219;
        sArr[65] = -9187;
        sArr[66] = 11674;
        sArr[67] = 16545;
        sArr[68] = 19620;
        sArr[69] = 30813;
        sArr[70] = -29262;
        sArr[71] = -13685;
        sArr[72] = -16799;
        sArr[73] = 22738;
        sArr[74] = 17462;
        sArr[75] = -13763;
        sArr[76] = -22595;
        sArr[77] = -1594;
        sArr[78] = -3729;
        sArr[79] = -28834;
        sArr[80] = 22099;
        sArr[81] = -7079;
        sArr[82] = 32212;
        sArr[83] = -28531;
        sArr[84] = -13162;
        sArr[85] = -32594;
        sArr[86] = -16911;
        sArr[87] = -19900;
        sArr[88] = -499;
        sArr[89] = -32584;
        sArr[90] = -17440;
        sArr[91] = -11721;
        sArr[92] = 2003;
        sArr[93] = 16834;
        sArr[94] = -22103;
        sArr[95] = -2228;
        sArr[96] = 1634;
        sArr[97] = 25672;
        sArr[98] = -18982;
        sArr[99] = -28548;
        sArr[100] = -13177;
        sArr[101] = -16193;
        sArr[102] = -31359;
        sArr[103] = -21918;
        sArr[104] = -16840;
        sArr[105] = 2273;
        sArr[106] = 977;
        sArr[107] = -19930;
        sArr[108] = 30638;
        sArr[109] = 24946;
        sArr[110] = -3657;
        sArr[111] = -10285;
        sArr[112] = 28366;
        sArr[113] = -31472;
        sArr[114] = -10867;
        sArr[115] = 2308;
        sArr[116] = -25329;
        sArr[117] = -24446;
        sArr[118] = -25212;
        sArr[119] = -27971;
        sArr[120] = 28435;
        sArr[121] = -8068;
        sArr[122] = 27454;
        sArr[123] = 19204;
        sArr[124] = 10128;
        sArr[125] = 14737;
        sArr[126] = -26137;
        sArr[127] = 14306;
        sArr[128] = 3853;
        sArr[129] = -6881;
        sArr[130] = -17068;
        sArr[131] = -26437;
        sArr[132] = 15526;
        sArr[133] = -14178;
        sArr[134] = 5499;
        sArr[135] = 13020;
        sArr[136] = -2254;
        sArr[137] = -10085;
        sArr[138] = -15529;
        sArr[139] = 13084;
        sArr[140] = -8372;
        sArr[141] = -16035;
        sArr[142] = 27013;
        sArr[143] = 10145;
        sArr[144] = -6490;
        sArr[145] = 23824;
        sArr[146] = -29265;
        sArr[147] = 24772;
        sArr[148] = 31965;
        sArr[149] = 2329;
        sArr[150] = -15032;
        sArr[151] = 12958;
        sArr[152] = 22244;
        sArr[153] = -16233;
        sArr[154] = -15561;
        sArr[155] = 25358;
        sArr[156] = 8086;
        sArr[157] = 18845;
        sArr[158] = 16789;
        sArr[159] = -8303;
        sArr[160] = -22858;
        sArr[161] = 1293;
        sArr[162] = -14989;
        sArr[163] = -22376;
        sArr[164] = -29535;
        sArr[165] = -30499;
        sArr[166] = -10949;
        sArr[167] = -21764;
        sArr[168] = -31038;
        sArr[169] = -22477;
        sArr[170] = -7273;
        sArr[171] = 19116;
        sArr[172] = -20688;
        sArr[173] = 8535;
        sArr[174] = 18958;
        sArr[175] = -8205;
        sArr[176] = -266;
        sArr[177] = 7340;
        sArr[178] = 13613;
        sArr[179] = -5840;
        sArr[180] = -25293;
        sArr[181] = -3880;
        sArr[182] = 17723;
        sArr[183] = 2838;
        sArr[184] = 26332;
        sArr[185] = 71;
        sArr[186] = -1089;
        sArr[187] = -19706;
        sArr[188] = -30830;
        sArr[189] = -20183;
        sArr[190] = 12750;
        sArr[191] = -2070;
        sArr[192] = 28389;
        sArr[193] = 25815;
        sArr[194] = -29356;
        sArr[195] = 12571;
        sArr[196] = 13598;
        sArr[197] = -5822;
        sArr[198] = 19731;
        sArr[199] = 4820;
        sArr[200] = 7850;
        sArr[201] = 91;
        sArr[202] = 2881;
        sArr[203] = 10902;
        sArr[204] = -30946;
        sArr[205] = -16065;
        sArr[206] = 31224;
        sArr[207] = 1999;
        sArr[208] = 7906;
        sArr[209] = -27448;
        sArr[210] = -15015;
        sArr[211] = -14142;
        sArr[212] = 5333;
        sArr[213] = 18713;
        sArr[214] = -19150;
        sArr[215] = -13549;
        sArr[216] = -4391;
        sArr[217] = 27073;
        sArr[218] = -23879;
        sArr[219] = 9088;
        sArr[220] = 7952;
        sArr[221] = -11985;
        sArr[222] = -20382;
        sArr[223] = 20094;
        sArr[224] = 1923;
        sArr[225] = -4779;
        sArr[226] = -2860;
        sArr[227] = -7876;
        sArr[228] = 13631;
        sArr[229] = 20767;
        sArr[230] = -25324;
        sArr[231] = -9363;
        sArr[232] = 12139;
        sArr[233] = -1578;
        sArr[234] = -7490;
        sArr[235] = 15253;
        sArr[236] = -4331;
        sArr[237] = 14628;
        sArr[238] = 10298;
        sArr[239] = -31178;
        sArr[240] = 24401;
        sArr[241] = 30067;
        sArr[242] = 25872;
        sArr[243] = 20779;
        sArr[244] = 7476;
        sArr[245] = 12592;
        sArr[246] = -23289;
        sArr[247] = -21654;
        sArr[248] = -10304;
        sArr[249] = 4659;
        sArr[250] = 27363;
        sArr[251] = 31554;
        sArr[252] = -18724;
        sArr[253] = 10448;
        sArr[254] = -8141;
        sArr[255] = 24111;
        sArr[256] = 20292;
        sArr[257] = -23122;
        sArr[258] = -8883;
        sArr[259] = -20126;
        sArr[260] = -13045;
        sArr[261] = 26941;
        sArr[262] = 1248;
        sArr[263] = 2871;
        sArr[264] = 30605;
        sArr[265] = 23097;
        sArr[266] = 29411;
        sArr[267] = -15431;
        sArr[268] = -20783;
        sArr[269] = -30657;
        sArr[270] = 28931;
        sArr[271] = -18657;
        sArr[272] = 8212;
        sArr[273] = 28126;
        sArr[274] = -931;
        sArr[275] = 10832;
        sArr[276] = -25094;
        sArr[277] = 22989;
        sArr[278] = -9136;
        sArr[279] = -11257;
        sArr[280] = -18654;
        sArr[281] = -9845;
        sArr[282] = -19725;
        sArr[283] = 2890;
        sArr[284] = -20762;
        sArr[285] = -10027;
        sArr[286] = -18246;
        sArr[287] = 30396;
        sArr[288] = 32721;
        sArr[289] = -21233;
        sArr[290] = -854;
        sArr[291] = 31058;
        sArr[292] = -23195;
        sArr[293] = -1656;
        sArr[294] = 11457;
        sArr[295] = 27522;
        sArr[296] = 16200;
        sArr[297] = -9733;
        sArr[298] = 17179;
        sArr[299] = 31498;
        sArr[300] = 7826;
        sArr[301] = 10425;
        sArr[302] = 30828;
        sArr[303] = 32394;
        sArr[304] = 22413;
        sArr[305] = -4745;
        sArr[306] = 25878;
        sArr[307] = -14013;
        sArr[308] = -21156;
        sArr[309] = 27032;
        sArr[310] = -21327;
        sArr[311] = -23662;
        sArr[312] = -8360;
        sArr[313] = 29195;
        sArr[314] = 23339;
        sArr[315] = 11034;
        sArr[316] = -10590;
        sArr[317] = 24745;
        sArr[318] = 10366;
        sArr[319] = -22920;
        sArr[320] = -8291;
        sArr[321] = -2649;
        sArr[322] = 7462;
        sArr[323] = 6451;
        sArr[324] = 7500;
        sArr[325] = -20187;
        sArr[326] = -27360;
        sArr[327] = 27489;
        sArr[328] = 6055;
        sArr[329] = -5824;
        sArr[330] = -1488;
        sArr[331] = -31742;
        sArr[332] = -372;
        sArr[333] = -8019;
        sArr[334] = -24346;
        sArr[335] = 28420;
        sArr[336] = 10;
        sArr[337] = 9687;
        sArr[338] = 31848;
        sArr[339] = 16827;
        sArr[340] = -23082;
        sArr[341] = 18817;
        sArr[342] = 5246;
        sArr[343] = 15294;
        sArr[344] = -2028;
        sArr[345] = 24959;
        sArr[346] = -21913;
        sArr[347] = 13374;
        sArr[348] = 3802;
        sArr[349] = -18335;
        sArr[350] = 28872;
        sArr[351] = -16696;
        sArr[352] = -12323;
        sArr[353] = -23037;
        sArr[354] = 17489;
        sArr[355] = -5706;
        sArr[356] = 11711;
        sArr[357] = -9797;
        sArr[358] = -29546;
        sArr[359] = 11253;
        sArr[360] = -22453;
        sArr[361] = -22172;
        sArr[362] = -15848;
        sArr[363] = -11299;
        sArr[364] = 3697;
        sArr[365] = -6006;
        sArr[366] = 207;
        sArr[367] = 1771;
        sArr[368] = -24695;
        sArr[369] = -23041;
        sArr[370] = 5248;
        sArr[371] = -32317;
        sArr[372] = 24006;
        sArr[373] = -32282;
        sArr[374] = 7323;
        sArr[375] = 11252;
        sArr[376] = 10194;
        sArr[377] = -13961;
        sArr[378] = -11737;
        sArr[379] = 31726;
        sArr[380] = -22910;
        sArr[381] = 4217;
        sArr[382] = -12144;
        sArr[383] = 13968;
        sArr[384] = 32691;
        sArr[385] = -29174;
        sArr[386] = -25587;
        sArr[387] = 518;
        sArr[388] = -14833;
        sArr[389] = -19993;
        sArr[390] = 21610;
        sArr[391] = 3109;
        sArr[392] = -26629;
        sArr[393] = -1690;
        sArr[394] = -3482;
        sArr[395] = 25512;
        sArr[396] = -18892;
        sArr[397] = 12371;
        sArr[398] = -12022;
        sArr[399] = 3882;
        sArr[400] = 6191;
        sArr[401] = 32229;
        sArr[402] = 5143;
        sArr[403] = -17924;
        sArr[404] = 19965;
        sArr[405] = 14865;
        sArr[406] = -15280;
        sArr[407] = -27638;
        sArr[408] = 10192;
        sArr[409] = -1663;
        sArr[410] = -32179;
        sArr[411] = 15250;
        sArr[412] = -27102;
        sArr[413] = 6203;
        sArr[414] = -16140;
        sArr[415] = -28908;
        sArr[416] = 14273;
        sArr[417] = -16953;
        sArr[418] = -17336;
        sArr[419] = -30213;
        sArr[420] = -8690;
        sArr[421] = 25134;
        sArr[422] = 7267;
        sArr[423] = -996;
        sArr[424] = 22410;
        sArr[425] = -28357;
        sArr[426] = -19873;
        sArr[427] = -13404;
        sArr[428] = 5680;
        sArr[429] = -18383;
        sArr[430] = 14598;
        sArr[431] = 26370;
        sArr[432] = 45;
        sArr[433] = -16897;
        sArr[434] = 29748;
        sArr[435] = 4571;
        sArr[436] = -27199;
        sArr[437] = -19967;
        sArr[438] = 17436;
        sArr[439] = -29744;
        sArr[440] = -10330;
        sArr[441] = 29377;
        sArr[442] = 14777;
        sArr[443] = 18560;
        sArr[444] = -18928;
        sArr[445] = 31731;
        sArr[446] = -1226;
        sArr[447] = 21842;
        sArr[448] = 11335;
        sArr[449] = 30292;
        sArr[450] = 4049;
        sArr[451] = -3496;
        sArr[452] = 28243;
        sArr[453] = 8705;
        sArr[454] = -16382;
        sArr[455] = -4037;
        sArr[456] = 1141;
        sArr[457] = -29984;
        sArr[458] = -7719;
        sArr[459] = 16496;
        sArr[460] = -25076;
        sArr[461] = -27653;
        sArr[462] = -27846;
        sArr[463] = 19772;
        sArr[464] = 9297;
        sArr[465] = 7745;
        sArr[466] = 24544;
        sArr[467] = -30142;
        sArr[468] = -18867;
        sArr[469] = 31279;
        sArr[470] = -10264;
        sArr[471] = 10281;
        sArr[472] = -2961;
        sArr[473] = 2848;
        sArr[474] = 10692;
        sArr[475] = 28748;
        sArr[476] = 19920;
        sArr[477] = -11273;
        sArr[478] = -17618;
        sArr[479] = 3390;
        sArr[480] = 5203;
        sArr[481] = -29075;
        sArr[482] = -24564;
        sArr[483] = 25121;
        sArr[484] = -27086;
        sArr[485] = -28058;
        sArr[486] = -22523;
        sArr[487] = -6048;
        sArr[488] = 21594;
        sArr[489] = -31989;
        sArr[490] = -11857;
        sArr[491] = 10372;
        sArr[492] = -6652;
        sArr[493] = -23539;
        sArr[494] = 9272;
        sArr[495] = 3670;
        sArr[496] = 23777;
        sArr[497] = 13991;
        sArr[498] = -12504;
        sArr[499] = 8987;
    }

    private static void mS_i1(short[] sArr) {
        sArr[500] = 24365;
        sArr[501] = 27405;
        sArr[502] = 1928;
        sArr[503] = 8507;
        sArr[504] = -11095;
        sArr[505] = 21137;
        sArr[506] = 521;
        sArr[507] = -28592;
        sArr[508] = -4640;
        sArr[509] = 25567;
        sArr[510] = -23630;
        sArr[511] = 26032;
        sArr[512] = -13101;
        sArr[513] = 24069;
        sArr[514] = -18524;
        sArr[515] = 2697;
        sArr[516] = 26250;
        sArr[517] = -9570;
        sArr[518] = 28637;
        sArr[519] = 16536;
        sArr[520] = 7224;
        sArr[521] = 8873;
        sArr[522] = 18957;
        sArr[523] = 16482;
        sArr[524] = -14874;
        sArr[525] = -5226;
        sArr[526] = -19621;
        sArr[527] = -8841;
        sArr[528] = 5234;
        sArr[529] = -29130;
        sArr[530] = -28750;
        sArr[531] = -15781;
        sArr[532] = -2444;
        sArr[533] = -5460;
        sArr[534] = -22577;
        sArr[535] = 28844;
        sArr[536] = 25712;
        sArr[537] = -5453;
        sArr[538] = -30229;
        sArr[539] = -28622;
        sArr[540] = -31300;
        sArr[541] = 19331;
        sArr[542] = 25446;
        sArr[543] = -21150;
        sArr[544] = 7287;
        sArr[545] = -22943;
        sArr[546] = 4018;
        sArr[547] = 10837;
        sArr[548] = -416;
        sArr[549] = -11625;
        sArr[550] = 12218;
        sArr[551] = 2197;
        sArr[552] = -7061;
        sArr[553] = -7402;
        sArr[554] = 10549;
        sArr[555] = 4362;
        sArr[556] = -29302;
        sArr[557] = -17515;
        sArr[558] = 15292;
        sArr[559] = -12836;
        sArr[560] = -4913;
        sArr[561] = -10411;
        sArr[562] = 12142;
        sArr[563] = 10913;
        sArr[564] = 24244;
        sArr[565] = 27347;
        sArr[566] = 12172;
        sArr[567] = 8385;
        sArr[568] = 23831;
        sArr[569] = 29386;
        sArr[570] = -26366;
        sArr[571] = 6361;
        sArr[572] = 7517;
        sArr[573] = 15238;
        sArr[574] = 17339;
        sArr[575] = 11723;
        sArr[576] = -4896;
        sArr[577] = -28858;
        sArr[578] = 1913;
        sArr[579] = -30062;
        sArr[580] = -22877;
        sArr[581] = 8931;
        sArr[582] = -130;
        sArr[583] = -1837;
        sArr[584] = -10969;
        sArr[585] = 27354;
        sArr[586] = -7918;
        sArr[587] = -14103;
        sArr[588] = -21139;
        sArr[589] = -5260;
        sArr[590] = 9161;
        sArr[591] = 17083;
        sArr[592] = -25680;
        sArr[593] = 8566;
        sArr[594] = 14207;
        sArr[595] = 27284;
        sArr[596] = 26277;
        sArr[597] = -32039;
        sArr[598] = 16195;
        sArr[599] = 4260;
        sArr[600] = -19654;
        sArr[601] = 11691;
        sArr[602] = 32543;
        sArr[603] = -14492;
        sArr[604] = -9480;
        sArr[605] = -21231;
        sArr[606] = -21394;
        sArr[607] = -21878;
        sArr[608] = -7291;
        sArr[609] = 22839;
        sArr[610] = 16138;
        sArr[611] = 17149;
        sArr[612] = 5912;
        sArr[613] = 8944;
        sArr[614] = 30572;
        sArr[615] = -10010;
        sArr[616] = -27460;
        sArr[617] = 18991;
        sArr[618] = -3681;
        sArr[619] = 26854;
        sArr[620] = -29315;
        sArr[621] = 25382;
        sArr[622] = -11254;
        sArr[623] = -29178;
        sArr[624] = 5403;
        sArr[625] = 18100;
        sArr[626] = 32539;
        sArr[627] = 15088;
        sArr[628] = -28919;
        sArr[629] = -27930;
        sArr[630] = 1824;
        sArr[631] = 14561;
        sArr[632] = 31927;
        sArr[633] = -3480;
        sArr[634] = 10652;
        sArr[635] = 18655;
        sArr[636] = -17035;
        sArr[637] = -15610;
        sArr[638] = 31723;
        sArr[639] = -4633;
        sArr[640] = -29440;
        sArr[641] = 11988;
        sArr[642] = 10097;
        sArr[643] = -11496;
        sArr[644] = 5915;
        sArr[645] = -25865;
        sArr[646] = -14576;
        sArr[647] = 18673;
        sArr[648] = 11527;
        sArr[649] = 29304;
        sArr[650] = -26260;
        sArr[651] = -14033;
        sArr[652] = 9672;
        sArr[653] = 25463;
        sArr[654] = 9146;
        sArr[655] = 15832;
        sArr[656] = 1227;
        sArr[657] = 12037;
        sArr[658] = 24450;
        sArr[659] = -13561;
        sArr[660] = 22215;
        sArr[661] = -17661;
        sArr[662] = 16154;
        sArr[663] = -3843;
        sArr[664] = -13101;
        sArr[665] = 6790;
        sArr[666] = -32394;
        sArr[667] = 31074;
        sArr[668] = -23302;
        sArr[669] = -27887;
        sArr[670] = 2644;
        sArr[671] = 7280;
        sArr[672] = -29394;
        sArr[673] = 22359;
        sArr[674] = -18752;
        sArr[675] = 839;
        sArr[676] = 12106;
        sArr[677] = -21714;
        sArr[678] = -12505;
        sArr[679] = 312;
        sArr[680] = 7550;
        sArr[681] = -13327;
        sArr[682] = -22303;
        sArr[683] = 424;
        sArr[684] = -10948;
        sArr[685] = -1325;
        sArr[686] = 31255;
        sArr[687] = -11213;
        sArr[688] = -23250;
        sArr[689] = -8271;
        sArr[690] = 5936;
        sArr[691] = -7325;
        sArr[692] = -6282;
        sArr[693] = -21726;
        sArr[694] = 1761;
        sArr[695] = 284;
        sArr[696] = 21872;
        sArr[697] = 13341;
        sArr[698] = -26427;
        sArr[699] = -1636;
        sArr[700] = 11548;
        sArr[701] = -13629;
        sArr[702] = 25126;
        sArr[703] = 15394;
        sArr[704] = 32055;
        sArr[705] = -2141;
        sArr[706] = 14142;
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
