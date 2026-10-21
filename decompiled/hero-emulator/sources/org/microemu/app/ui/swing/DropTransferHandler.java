package org.microemu.app.ui.swing;

import emu.cK968;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.StringTokenizer;
import javax.swing.JComponent;
import javax.swing.TransferHandler;
import org.microemu.app.Common;
import org.microemu.app.ui.Message;
import org.microemu.app.util.IOUtils;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/swing/DropTransferHandler.class */
public class DropTransferHandler extends TransferHandler {
    public static /* synthetic */ boolean b;
    public static /* synthetic */ Class c;
    public static /* synthetic */ DataFlavor a;
    private static short[] fD = new short[151];

    public static Class b(String llllIIIllllII) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(llllIIIllllII);
        } catch (ClassNotFoundException llllIIIllllIl) {
            throw new NoClassDefFoundError().initCause(llllIIIllllIl);
        }
    }

    static {
        mS_i0(fD);
        a = new DataFlavor(mS(0, 36, 43564), (String) null);
        b = false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:163:0x0313 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x035a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0352  */
    /* JADX WARN: Code duplicated, block: B:97:0x039e  */
    /* JADX WARN: Code duplicated, block: B:99:0x03b1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v180, types: [boolean, int] */
    public boolean importData(JComponent jComponent, Transferable llllIIlIIlllI) {
        Class clsB;
        Object transferData;
        int i;
        String strA;
        int i2;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        DataFlavor[] transferDataFlavors = llllIIlIIlllI.getTransferDataFlavors();
        int llllIIlIIllII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (llllIIlIIllII < transferDataFlavors.length) {
            if (DataFlavor.javaFileListFlavor.equals(transferDataFlavors[llllIIlIIllII])) {
                Logger.debug(mS(cK968.K[4] ^ 903688130, ((cK968.K[4] + 520) ^ 94) - 903688615, cK968.K[14] - 586604557), transferDataFlavors[llllIIlIIllII]);
                try {
                    List llllIIllIIIll = (List) llllIIlIIlllI.getTransferData(DataFlavor.javaFileListFlavor);
                    if (llllIIllIIIll.get(cK968.K[5] - 1168746791) instanceof File) {
                        File llllIIllIIlII = (File) llllIIllIIIll.get(cK968.K[4] - 903688166);
                        if (Common.isMIDletUrlExtension(llllIIllIIlII.getName())) {
                            Common.openMIDletUrlAsync(IOUtils.getCanonicalFileURL(llllIIllIIlII));
                            int i4 = cK968.K[1];
                            if (((i4 * (i4 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            Message.warn(mS(cK968.K[7] ^ 249687376, ((cK968.K[12] ^ 401) + 864) ^ 1055414144, ((cK968.K[6] + 244) ^ 242) - 368077084) + llllIIllIIlII.getAbsolutePath() + mS(((cK968.K[6] + 388) ^ 247) - 368122227, (-1518186663) + cK968.K[9], cK968.K[3] ^ 954797057));
                        }
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        Logger.debug(mS(cK968.K[13] - 570463687, ((cK968.K[2] + 714) ^ 165) - 1318589248, cK968.K[12] ^ 1055454035), llllIIllIIIll.get(cK968.K[9] - 1518186691));
                    }
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (UnsupportedFlavorException llllIIllIIIlI) {
                    Logger.debug((Throwable) llllIIllIIIlI);
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (IOException llllIIllIIIIl) {
                    Logger.debug(llllIIllIIIIl);
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable llllIIllIIIII) {
                    throw new RuntimeException(llllIIllIIIII);
                }
                return ((cK968.K[9] ^ 808) + 936) ^ 1518188434;
            }
            if (DataFlavor.stringFlavor.equals(transferDataFlavors[llllIIlIIllII])) {
                try {
                    Object llllIIlIllIll = llllIIlIIlllI.getTransferData(DataFlavor.stringFlavor);
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                    if (llllIIlIllIll instanceof String) {
                        Logger.debug(mS(((cK968.K[0] + 194) ^ 441) - 1240755521, (-570463766) + cK968.K[13], cK968.K[6] ^ 368163467), transferDataFlavors[llllIIlIIllII]);
                        String strA2 = a((String) llllIIlIllIll);
                        if (Common.isMIDletUrlExtension(strA2)) {
                            Common.openMIDletUrlAsync(strA2);
                            int i10 = cK968.K[1];
                            if (((i10 * (i10 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            Message.warn(mS(((cK968.K[15] ^ 262) + 4) ^ 503729690, ((cK968.K[7] ^ 553) + 602) ^ 249688481, ((cK968.K[15] ^ 799) + 720) ^ 503767524) + strA2 + mS(((cK968.K[10] ^ 391) + 502) ^ 221372033, ((cK968.K[5] ^ 574) + 734) ^ 1168748011, cK968.K[7] ^ 249646909));
                        }
                        return ((cK968.K[7] + 201) ^ 595) - 249687060;
                    }
                    if (a.equals(transferDataFlavors[llllIIlIIllII])) {
                        try {
                            transferData = llllIIlIIlllI.getTransferData(a);
                            i = cK968.K[1];
                            if (((i * (i + 1)) & 1) != 0) {
                                throw null;
                            }
                            if (transferData instanceof String) {
                                Logger.debug(mS(cK968.K[13] - 570463739, ((cK968.K[2] + 110) ^ 745) - 1318589302, ((cK968.K[7] ^ 748) + 697) ^ 249650965), transferDataFlavors[llllIIlIIllII]);
                                strA = a((String) transferData);
                                if (Common.isMIDletUrlExtension(strA)) {
                                    Common.openMIDletUrlAsync(strA);
                                    i2 = cK968.K[1];
                                    if (((i2 * (i2 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else {
                                    Message.warn(mS(cK968.K[3] ^ 954838636, ((cK968.K[2] + 230) ^ 977) - 1318588880, ((cK968.K[7] + 871) ^ 141) - 249643339) + strA + mS(((cK968.K[10] ^ 984) + 912) ^ 221372948, (-1168746763) + cK968.K[5], cK968.K[9] - 1518145155));
                                }
                                return ((cK968.K[5] ^ 598) + 452) ^ 1168747828;
                            }
                        } catch (UnsupportedFlavorException e) {
                            int i11 = cK968.K[1];
                            if (((i11 * (i11 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } catch (IOException e2) {
                            int i12 = cK968.K[1];
                            if (((i12 * (i12 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                } catch (UnsupportedFlavorException e3) {
                    int i13 = cK968.K[1];
                    if (((i13 * (i13 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (IOException e4) {
                    int i14 = cK968.K[1];
                    if (((i14 * (i14 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            } else if (a.equals(transferDataFlavors[llllIIlIIllII])) {
                transferData = llllIIlIIlllI.getTransferData(a);
                i = cK968.K[1];
                if (((i * (i + 1)) & 1) != 0) {
                    throw null;
                }
                if (transferData instanceof String) {
                    Logger.debug(mS(cK968.K[13] - 570463739, ((cK968.K[2] + 110) ^ 745) - 1318589302, ((cK968.K[7] ^ 748) + 697) ^ 249650965), transferDataFlavors[llllIIlIIllII]);
                    strA = a((String) transferData);
                    if (Common.isMIDletUrlExtension(strA)) {
                        Common.openMIDletUrlAsync(strA);
                        i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        Message.warn(mS(cK968.K[3] ^ 954838636, ((cK968.K[2] + 230) ^ 977) - 1318588880, ((cK968.K[7] + 871) ^ 141) - 249643339) + strA + mS(((cK968.K[10] ^ 984) + 912) ^ 221372948, (-1168746763) + cK968.K[5], cK968.K[9] - 1518145155));
                    }
                    return ((cK968.K[5] ^ 598) + 452) ^ 1168747828;
                }
            }
            llllIIlIIllII++;
            int i15 = cK968.K[1];
            if (((i15 * (i15 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int llllIIlIIllII2 = cK968.K[12] ^ 1055413694;
        while (llllIIlIIllII2 < transferDataFlavors.length) {
            try {
                Class<?> representationClass = transferDataFlavors[llllIIlIIllII2].getRepresentationClass();
                if (representationClass != null) {
                    if (c == null) {
                        clsB = b(mS(cK968.K[9] ^ 1518186668, ((cK968.K[5] ^ 247) + 229) ^ 1168747193, ((cK968.K[14] + 653) ^ 333) - 586602053));
                        c = clsB;
                        int i16 = cK968.K[1];
                        if (((i16 * (i16 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        clsB = c;
                    }
                    if (clsB.isAssignableFrom(representationClass)) {
                        Logger.debug(mS(((cK968.K[12] + 434) ^ 403) - 1055413951, cK968.K[7] - 249687412, cK968.K[4] - 903643783), transferDataFlavors[llllIIlIIllII2]);
                        try {
                            try {
                                String externalForm = ((URL) llllIIlIIlllI.getTransferData(transferDataFlavors[llllIIlIIllII2])).toExternalForm();
                                if (Common.isMIDletUrlExtension(externalForm)) {
                                    Common.openMIDletUrlAsync(externalForm);
                                    int i17 = cK968.K[1];
                                    if (((i17 * (i17 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else {
                                    Message.warn(mS(((cK968.K[8] + 526) ^ 443) - 406611726, ((cK968.K[2] + 374) ^ 28) - 1318589043, ((cK968.K[0] + 905) ^ 804) - 1240710505) + externalForm + mS(((cK968.K[7] + 448) ^ 742) - 249687392, cK968.K[6] ^ 368121806, cK968.K[15] ^ 503772160));
                                }
                                int i18 = cK968.K[1];
                                if (((i18 * (i18 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } catch (UnsupportedFlavorException llllIIlIlIlII) {
                                Logger.debug((Throwable) llllIIlIlIlII);
                                int i19 = cK968.K[1];
                                if (((i19 * (i19 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            }
                        } catch (Throwable llllIIlIlIIll) {
                            Logger.debug(llllIIlIlIIll);
                        }
                        return ((cK968.K[6] ^ 601) + 152) ^ 368121380;
                    }
                }
                int i20 = cK968.K[1];
                if (((i20 * (i20 + 1)) & 1) != 0) {
                    throw null;
                }
                llllIIlIIllII2++;
                int i21 = cK968.K[1];
                if (((i21 * (i21 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable llllIIlIlIIIl) {
                throw new RuntimeException(llllIIlIlIIIl);
            }
        }
        return (-1055413694) + cK968.K[12];
    }

    public int getSourceActions(JComponent jComponent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v52, types: [boolean, int] */
    public boolean canImport(JComponent jComponent, DataFlavor[] llllIIllIllll) {
        Class clsB;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llllIIlllIIlI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (llllIIlllIIlI < llllIIllIllll.length) {
            try {
                Class<?> representationClass = llllIIllIllll[llllIIlllIIlI].getRepresentationClass();
                if (representationClass != null) {
                    if (c == null) {
                        clsB = b(mS(cK968.K[4] ^ 903688073, ((cK968.K[4] + 520) ^ 94) - 903688612, cK968.K[14] - 586601725));
                        c = clsB;
                        int i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        clsB = c;
                    }
                    if (clsB.isAssignableFrom(representationClass)) {
                        return cK968.K[5] - 1168746790;
                    }
                }
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                if (DataFlavor.javaFileListFlavor.equals(llllIIllIllll[llllIIlllIIlI])) {
                    return cK968.K[4] - 903688165;
                }
                if (DataFlavor.stringFlavor.equals(llllIIllIllll[llllIIlllIIlI])) {
                    return cK968.K[7] ^ 249687420;
                }
                if (a.equals(llllIIllIllll[llllIIlllIIlI])) {
                    return ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
                }
                llllIIlllIIlI++;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable llllIIlllIlII) {
                throw new RuntimeException(llllIIlllIlII);
            }
        }
        return ((cK968.K[6] + 244) ^ 242) - 368121914;
    }

    public static String a(String llllIIlIIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llllIIlIIIIlI == null) {
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(llllIIlIIIIlI.trim(), mS(((cK968.K[11] + 249) ^ 885) - 790947186, cK968.K[4] ^ 903688164, ((cK968.K[4] + 520) ^ 94) - 903640193));
        if (!stringTokenizer.hasMoreTokens()) {
            return llllIIlIIIIlI;
        }
        String strNextToken = stringTokenizer.nextToken();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return strNextToken;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 5682;
        sArr[1] = 11352;
        sArr[2] = -10765;
        sArr[3] = -8116;
        sArr[4] = 3167;
        sArr[5] = -22435;
        sArr[6] = 1592;
        sArr[7] = -30069;
        sArr[8] = -8581;
        sArr[9] = 24812;
        sArr[10] = 23500;
        sArr[11] = 23203;
        sArr[12] = 22567;
        sArr[13] = -9683;
        sArr[14] = -30332;
        sArr[15] = 10112;
        sArr[16] = 15875;
        sArr[17] = 7301;
        sArr[18] = 3586;
        sArr[19] = 10295;
        sArr[20] = -23476;
        sArr[21] = -30608;
        sArr[22] = -22999;
        sArr[23] = 19050;
        sArr[24] = 17994;
        sArr[25] = -7943;
        sArr[26] = -25699;
        sArr[27] = 12914;
        sArr[28] = 20470;
        sArr[29] = -3555;
        sArr[30] = -30379;
        sArr[31] = 26480;
        sArr[32] = 9747;
        sArr[33] = 19573;
        sArr[34] = 26130;
        sArr[35] = 30761;
        sArr[36] = -31722;
        sArr[37] = -24530;
        sArr[38] = -12821;
        sArr[39] = 29228;
        sArr[40] = -8574;
        sArr[41] = 26923;
        sArr[42] = -31769;
        sArr[43] = 31404;
        sArr[44] = 30684;
        sArr[45] = -24118;
        sArr[46] = -1762;
        sArr[47] = 18202;
        sArr[48] = 7743;
        sArr[49] = -4967;
        sArr[50] = -22984;
        sArr[51] = -14245;
        sArr[52] = 11358;
        sArr[53] = -3894;
        sArr[54] = 3403;
        sArr[55] = 13060;
        sArr[56] = -28982;
        sArr[57] = -24523;
        sArr[58] = -1107;
        sArr[59] = 19186;
        sArr[60] = -26690;
        sArr[61] = 432;
        sArr[62] = -5740;
        sArr[63] = 14229;
        sArr[64] = 22186;
        sArr[65] = 19536;
        sArr[66] = -27155;
        sArr[67] = -28477;
        sArr[68] = -924;
        sArr[69] = -24482;
        sArr[70] = 5566;
        sArr[71] = 29339;
        sArr[72] = 32369;
        sArr[73] = -7972;
        sArr[74] = -17340;
        sArr[75] = -9637;
        sArr[76] = 30605;
        sArr[77] = -30306;
        sArr[78] = -32411;
        sArr[79] = -4219;
        sArr[80] = -18824;
        sArr[81] = 3200;
        sArr[82] = 3579;
        sArr[83] = 26804;
        sArr[84] = -2987;
        sArr[85] = -24467;
        sArr[86] = -16976;
        sArr[87] = -7573;
        sArr[88] = 22038;
        sArr[89] = 2250;
        sArr[90] = 1002;
        sArr[91] = -5567;
        sArr[92] = -14391;
        sArr[93] = 464;
        sArr[94] = 10659;
        sArr[95] = -24671;
        sArr[96] = -31140;
        sArr[97] = 27750;
        sArr[98] = 3557;
        sArr[99] = 12378;
        sArr[100] = 9331;
        sArr[101] = -26545;
        sArr[102] = 24137;
        sArr[103] = 21128;
        sArr[104] = 3686;
        sArr[105] = -1843;
        sArr[106] = -17477;
        sArr[107] = 21136;
        sArr[108] = -22504;
        sArr[109] = -26055;
        sArr[110] = -9868;
        sArr[111] = -30791;
        sArr[112] = -20812;
        sArr[113] = -31498;
        sArr[114] = 11635;
        sArr[115] = 8424;
        sArr[116] = 5365;
        sArr[117] = 22737;
        sArr[118] = 17874;
        sArr[119] = -23903;
        sArr[120] = 3834;
        sArr[121] = -24477;
        sArr[122] = 17229;
        sArr[123] = 763;
        sArr[124] = 22403;
        sArr[125] = 6531;
        sArr[126] = -32293;
        sArr[127] = 18395;
        sArr[128] = -24834;
        sArr[129] = 9490;
        sArr[130] = 26054;
        sArr[131] = 26769;
        sArr[132] = 29868;
        sArr[133] = 24773;
        sArr[134] = 23936;
        sArr[135] = 12993;
        sArr[136] = -18681;
        sArr[137] = 8366;
        sArr[138] = 15196;
        sArr[139] = 29385;
        sArr[140] = -175;
        sArr[141] = -7820;
        sArr[142] = 31147;
        sArr[143] = -16437;
        sArr[144] = -306;
        sArr[145] = 9541;
        sArr[146] = 5568;
        sArr[147] = -14207;
        sArr[148] = -2918;
        sArr[149] = 4256;
        sArr[150] = -17055;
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
