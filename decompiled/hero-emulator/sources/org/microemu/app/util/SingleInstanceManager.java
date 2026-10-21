package org.microemu.app.util;

import emu.cK968;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import javax.swing.SwingUtilities;
import org.microemu.app.Config;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/SingleInstanceManager.class */
public class SingleInstanceManager {
    public static /* synthetic */ ActivationListener activationListener;
    public static /* synthetic */ ServerSocket serverSocket;
    public static /* synthetic */ FileChannel fileChannel;
    public static /* synthetic */ FileLock fileLock;
    public static /* synthetic */ RandomAccessFile lockRaf;
    private static short[] fD = new short[186];

    /* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/SingleInstanceManager$ActivationListener.class */
    public interface ActivationListener {
        void onActivate(String[] strArr);
    }

    public static /* synthetic */ void access$100(Socket llIIllIIllllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            handleClient(llIIllIIllllIIl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v96, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v35, types: [boolean, int] */
    public static boolean checkSingleInstance(String[] llIIllIlIlIllll) {
        File file;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            File configPath = Config.getConfigPath();
            if (configPath != null && !configPath.exists()) {
                configPath.mkdirs();
            }
            if (configPath != null) {
                file = configPath;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                file = new File(System.getProperty(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688168, ((cK968.K[4] + 520) ^ 94) - 903645222)));
            }
            lockRaf = new RandomAccessFile(new File(file, mS(cK968.K[14] - 586648926, cK968.K[5] - 1168746773, cK968.K[4] - 903644170)), mS(cK968.K[7] ^ 249687389, ((cK968.K[12] ^ 401) + 864) ^ 1055414157, ((cK968.K[6] + 244) ^ 242) - 368077812));
            fileChannel = lockRaf.getChannel();
            try {
                fileLock = fileChannel.tryLock(0L, 1L, ((cK968.K[6] + 388) ^ 247) - 368122287);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable th) {
                fileLock = null;
            }
            try {
                if (fileLock != null) {
                    serverSocket = new ServerSocket(cK968.K[9] - 1518186691, ((cK968.K[9] ^ 808) + 936) ^ 1518188438, InetAddress.getByName(mS(((cK968.K[0] + 194) ^ 441) - 1240755492, (-570463766) + cK968.K[13], cK968.K[6] ^ 368162116)));
                    int localPort = serverSocket.getLocalPort();
                    lockRaf.seek(1L);
                    lockRaf.writeInt(localPort);
                    lockRaf.getFD().sync();
                    Thread thread = new Thread(new Runnable() { // from class: org.microemu.app.util.SingleInstanceManager.1
                        @Override // java.lang.Runnable
                        public void run() {
                            int i4 = cK968.K[0];
                            if (((i4 * (i4 + 1)) & 1) != 0) {
                                try {
                                    throw null;
                                } catch (Throwable unused2) {
                                    throw null;
                                }
                            }
                            while (SingleInstanceManager.access$000() != null && !SingleInstanceManager.access$000().isClosed()) {
                                try {
                                    SingleInstanceManager.access$100(SingleInstanceManager.access$000().accept());
                                    int i5 = cK968.K[1];
                                    if (((i5 * (i5 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } catch (Throwable th2) {
                                    int i6 = cK968.K[1];
                                    if (((i6 * (i6 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                    return;
                                }
                            }
                        }
                    }, mS(((cK968.K[15] ^ 262) + 4) ^ 503729789, ((cK968.K[7] ^ 553) + 602) ^ 249688504, ((cK968.K[15] ^ 799) + 720) ^ 503769646));
                    thread.setDaemon(((cK968.K[10] ^ 391) + 502) ^ 221372092);
                    thread.start();
                    Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() { // from class: org.microemu.app.util.SingleInstanceManager.2
                        @Override // java.lang.Runnable
                        public void run() {
                            int i4 = cK968.K[0];
                            if (((i4 * (i4 + 1)) & 1) != 0) {
                                try {
                                    throw null;
                                } catch (Throwable unused2) {
                                    throw null;
                                }
                            } else {
                                SingleInstanceManager.cleanup();
                            }
                        }
                    }, mS(((cK968.K[5] ^ 574) + 734) ^ 1168747927, cK968.K[7] ^ 249687400, ((cK968.K[7] + 201) ^ 595) - 249644070)));
                    return cK968.K[13] - 570463774;
                }
                try {
                    lockRaf.seek(1L);
                    int i4 = lockRaf.readInt();
                    if (i4 > 0 && i4 <= (-1518121156) + cK968.K[9]) {
                        notifyExistingInstance(i4, llIIllIlIlIllll);
                    }
                    try {
                        fileChannel.close();
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Throwable th2) {
                    }
                    try {
                        lockRaf.close();
                        int i6 = cK968.K[1];
                        if (((i6 * (i6 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Throwable th3) {
                        int i7 = cK968.K[1];
                        if (((i7 * (i7 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                } catch (Throwable llIIllIlIllIlIl) {
                    Logger.error(mS(cK968.K[3] ^ 954838627, cK968.K[13] - 570463744, ((cK968.K[2] + 714) ^ 165) - 1318544288), llIIllIlIllIlIl);
                    try {
                        fileChannel.close();
                        int i8 = cK968.K[1];
                        if (((i8 * (i8 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Throwable th4) {
                    }
                    try {
                        lockRaf.close();
                        int i9 = cK968.K[1];
                        if (((i9 * (i9 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Throwable th5) {
                        int i10 = cK968.K[1];
                        if (((i10 * (i10 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
                return cK968.K[12] ^ 1055413694;
            } catch (Throwable llIIllIlIlIlIlI) {
                try {
                    fileChannel.close();
                    int i11 = cK968.K[1];
                    if (((i11 * (i11 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable th6) {
                }
                try {
                    lockRaf.close();
                    int i12 = cK968.K[1];
                    if (((i12 * (i12 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable th7) {
                }
                throw llIIllIlIlIlIlI;
            }
        } catch (Throwable llIIllIlIllIIII) {
            Logger.error(mS(((cK968.K[2] + 110) ^ 745) - 1318589194, ((cK968.K[7] ^ 748) + 697) ^ 249688663, cK968.K[3] ^ 954799569), llIIllIlIllIIII);
            return ((cK968.K[2] + 230) ^ 977) - 1318588894;
        }
    }

    public static /* synthetic */ ActivationListener access$200() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return activationListener;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static /* synthetic */ ServerSocket access$000() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return serverSocket;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void setActivationListener(ActivationListener llIIllIlIllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            activationListener = llIIllIlIllllll;
        }
    }

    static {
        mS_i0(fD);
    }

    public static void cleanup() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th) {
        }
        try {
            if (fileLock != null && fileLock.isValid()) {
                fileLock.release();
            }
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th2) {
        }
        try {
            if (fileChannel != null && fileChannel.isOpen()) {
                fileChannel.close();
            }
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th3) {
        }
        try {
            if (lockRaf != null) {
                lockRaf.close();
            }
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th4) {
        }
    }

    public static void notifyExistingInstance(int llIIllIlIIllIll, String[] llIIllIlIIllIlI) {
        int length;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Socket socket = null;
        try {
            try {
                Socket socket2 = new Socket(InetAddress.getByName(mS(((cK968.K[11] + 249) ^ 885) - 790947270, cK968.K[4] ^ 903688175, ((cK968.K[4] + 520) ^ 94) - 903647008)), llIIllIlIIllIll);
                socket2.setSoTimeout(cK968.K[14] - 586645940);
                DataOutputStream llIIllIlIIlllIl = new DataOutputStream(socket2.getOutputStream());
                llIIllIlIIlllIl.writeUTF(mS(cK968.K[5] - 1168746645, cK968.K[4] - 903688158, cK968.K[7] ^ 249647183));
                if (llIIllIlIIllIlI != null) {
                    length = llIIllIlIIllIlI.length;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    length = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
                }
                llIIllIlIIlllIl.writeInt(length);
                if (llIIllIlIIllIlI != null) {
                    int length2 = llIIllIlIIllIlI.length;
                    int i3 = ((cK968.K[6] + 244) ^ 242) - 368121914;
                    while (i3 < length2) {
                        llIIllIlIIlllIl.writeUTF(llIIllIlIIllIlI[i3]);
                        i3++;
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
                llIIllIlIIlllIl.flush();
                if (socket2 != null) {
                    try {
                        socket2.close();
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Throwable th) {
                        int i6 = cK968.K[1];
                        if (((i6 * (i6 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        socket.close();
                        int i7 = cK968.K[1];
                        if (((i7 * (i7 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (Throwable th3) {
                    }
                }
                throw th2;
            }
        } catch (Throwable llIIllIlIIlllII) {
            Logger.error(mS(((cK968.K[6] + 388) ^ 247) - 368122133, (-1518186659) + cK968.K[9], cK968.K[3] ^ 954801763), llIIllIlIIlllII);
            if (0 != 0) {
                try {
                    socket.close();
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable th4) {
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
        }
    }

    public static void handleClient(Socket llIIllIlIIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(llIIllIlIIIIIll.getInputStream());
            String utf = dataInputStream.readUTF();
            int i2 = dataInputStream.readInt();
            final String[] strArr = new String[i2];
            int llIIllIlIIIlIII = ((cK968.K[11] + 249) ^ 885) - 790947335;
            while (llIIllIlIIIlIII < i2) {
                strArr[llIIllIlIIIlIII] = dataInputStream.readUTF();
                llIIllIlIIIlIII++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            llIIllIlIIIIIll.close();
            if (mS(cK968.K[4] ^ 903688052, ((cK968.K[4] + 520) ^ 94) - 903688616, cK968.K[14] - 586600506).equals(utf) && activationListener != null) {
                SwingUtilities.invokeLater(new Runnable() { // from class: org.microemu.app.util.SingleInstanceManager.3
                    @Override // java.lang.Runnable
                    public void run() {
                        int i4 = cK968.K[0];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            try {
                                throw null;
                            } catch (Throwable unused2) {
                                throw null;
                            }
                        } else if (SingleInstanceManager.access$200() != null) {
                            SingleInstanceManager.access$200().onActivate(strArr);
                        }
                    }
                });
            }
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th) {
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -10705;
        sArr[1] = 7265;
        sArr[2] = -18978;
        sArr[3] = 14437;
        sArr[4] = 29794;
        sArr[5] = 22620;
        sArr[6] = -451;
        sArr[7] = -32108;
        sArr[8] = 9844;
        sArr[9] = 30941;
        sArr[10] = -31783;
        sArr[11] = 4765;
        sArr[12] = 20525;
        sArr[13] = -32212;
        sArr[14] = -5834;
        sArr[15] = 16178;
        sArr[16] = 7709;
        sArr[17] = 1183;
        sArr[18] = -484;
        sArr[19] = -26541;
        sArr[20] = -5018;
        sArr[21] = 14474;
        sArr[22] = 26075;
        sArr[23] = 31260;
        sArr[24] = -22942;
        sArr[25] = -5869;
        sArr[26] = 5047;
        sArr[27] = -15734;
        sArr[28] = -6128;
        sArr[29] = -5575;
        sArr[30] = 6406;
        sArr[31] = -20702;
        sArr[32] = 30209;
        sArr[33] = -13177;
        sArr[34] = -6666;
        sArr[35] = -20452;
        sArr[36] = -5091;
        sArr[37] = -5903;
        sArr[38] = 17776;
        sArr[39] = -9429;
        sArr[40] = 7919;
        sArr[41] = -6052;
        sArr[42] = 876;
        sArr[43] = 6835;
        sArr[44] = -10429;
        sArr[45] = -22174;
        sArr[46] = -3563;
        sArr[47] = 51;
        sArr[48] = -18634;
        sArr[49] = -8976;
        sArr[50] = 13575;
        sArr[51] = -24308;
        sArr[52] = -17139;
        sArr[53] = 20737;
        sArr[54] = -12960;
        sArr[55] = -15557;
        sArr[56] = -24833;
        sArr[57] = 20588;
        sArr[58] = -29827;
        sArr[59] = -23870;
        sArr[60] = -16558;
        sArr[61] = 4427;
        sArr[62] = -13788;
        sArr[63] = 26660;
        sArr[64] = 14151;
        sArr[65] = 21519;
        sArr[66] = -21078;
        sArr[67] = -16257;
        sArr[68] = 11408;
        sArr[69] = -10108;
        sArr[70] = -29209;
        sArr[71] = 15038;
        sArr[72] = -20844;
        sArr[73] = -12133;
        sArr[74] = 15310;
        sArr[75] = 6676;
        sArr[76] = 6048;
        sArr[77] = 18881;
        sArr[78] = -32394;
        sArr[79] = -110;
        sArr[80] = -4452;
        sArr[81] = 17551;
        sArr[82] = -16988;
        sArr[83] = -3989;
        sArr[84] = 27750;
        sArr[85] = 162;
        sArr[86] = -573;
        sArr[87] = -1380;
        sArr[88] = -14749;
        sArr[89] = 30987;
        sArr[90] = -17441;
        sArr[91] = 29220;
        sArr[92] = -12368;
        sArr[93] = -32335;
        sArr[94] = 18822;
        sArr[95] = -14463;
        sArr[96] = 13917;
        sArr[97] = 25702;
        sArr[98] = 24037;
        sArr[99] = 20570;
        sArr[100] = 3187;
        sArr[101] = 16463;
        sArr[102] = -22969;
        sArr[103] = -9591;
        sArr[104] = 13927;
        sArr[105] = -30502;
        sArr[106] = 9146;
        sArr[107] = -25967;
        sArr[108] = -2023;
        sArr[109] = -15808;
        sArr[110] = 29042;
        sArr[111] = -12401;
        sArr[112] = 1581;
        sArr[113] = -23453;
        sArr[114] = -8716;
        sArr[115] = 16455;
        sArr[116] = 27746;
        sArr[117] = 8343;
        sArr[118] = -27283;
        sArr[119] = -5424;
        sArr[120] = -14554;
        sArr[121] = 6297;
        sArr[122] = 29513;
        sArr[123] = -11503;
        sArr[124] = -12376;
        sArr[125] = 8535;
        sArr[126] = -1638;
        sArr[127] = -26698;
        sArr[128] = -29013;
        sArr[129] = 25893;
        sArr[130] = 30116;
        sArr[131] = 28904;
        sArr[132] = 13554;
        sArr[133] = 18598;
        sArr[134] = 21854;
        sArr[135] = 8863;
        sArr[136] = 22261;
        sArr[137] = 26782;
        sArr[138] = -9380;
        sArr[139] = 13087;
        sArr[140] = -20553;
        sArr[141] = -22208;
        sArr[142] = -24151;
        sArr[143] = -28759;
        sArr[144] = -20802;
        sArr[145] = -736;
        sArr[146] = -8862;
        sArr[147] = -26457;
        sArr[148] = 5296;
        sArr[149] = 2254;
        sArr[150] = 25989;
        sArr[151] = -30008;
        sArr[152] = 22300;
        sArr[153] = 26831;
        sArr[154] = 9065;
        sArr[155] = -13649;
        sArr[156] = -16569;
        sArr[157] = 24919;
        sArr[158] = -17888;
        sArr[159] = 26688;
        sArr[160] = 14133;
        sArr[161] = 9465;
        sArr[162] = -4862;
        sArr[163] = -16121;
        sArr[164] = 27920;
        sArr[165] = -22296;
        sArr[166] = 25957;
        sArr[167] = 25382;
        sArr[168] = 14074;
        sArr[169] = -30619;
        sArr[170] = -29831;
        sArr[171] = -7490;
        sArr[172] = 16214;
        sArr[173] = 12615;
        sArr[174] = 6704;
        sArr[175] = 26672;
        sArr[176] = -189;
        sArr[177] = 31977;
        sArr[178] = 25874;
        sArr[179] = 16631;
        sArr[180] = -4864;
        sArr[181] = 18680;
        sArr[182] = -21163;
        sArr[183] = -19658;
        sArr[184] = -16628;
        sArr[185] = 24693;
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
