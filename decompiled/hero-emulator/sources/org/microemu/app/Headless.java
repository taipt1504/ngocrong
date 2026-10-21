package org.microemu.app;

import emu.cK968;
import emu.cless_J;
import java.util.ArrayList;
import org.microemu.EmulatorContext;
import org.microemu.app.util.DeviceEntry;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/Headless.class */
public class Headless {
    public static /* synthetic */ Class c;
    private static short[] fD = new short[120];
    public /* synthetic */ EmulatorContext b = new cless_J(this);
    public /* synthetic */ Common a = new Common(this.b);

    public static Class a(String llIIIIlIllllll) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(llIIIIlIllllll);
        } catch (ClassNotFoundException llIIIIllIIIIII) {
            throw new NoClassDefFoundError().initCause(llIIIIllIIIIII);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v15, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void main(String[] llIIIIllIIllII) throws Throwable {
        Class clsA;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList llIIIIllIIlIlI = new ArrayList();
        llIIIIllIIlIlI.add(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903645393));
        llIIIIllIIlIlI.add(mS(cK968.K[14] - 586648935, cK968.K[5] - 1168746785, cK968.K[4] - 903644731));
        int llIIIIllIIllIl = cK968.K[7] ^ 249687421;
        while (llIIIIllIIllIl < llIIIIllIIllII.length) {
            llIIIIllIIlIlI.add(llIIIIllIIllII[llIIIIllIIllIl]);
            if (stringBuffer.length() != 0) {
                stringBuffer.append(mS(((cK968.K[12] ^ 401) + 864) ^ 1055414148, ((cK968.K[6] + 244) ^ 242) - 368121912, ((cK968.K[6] + 388) ^ 247) - 368078962));
            }
            stringBuffer.append(mS((-1518186678) + cK968.K[9], cK968.K[3] ^ 954838592, cK968.K[13] - 570420395)).append(llIIIIllIIllII[llIIIIllIIllIl]).append(mS(((cK968.K[2] + 714) ^ 165) - 1318589257, cK968.K[12] ^ 1055413695, cK968.K[9] - 1518143018));
            llIIIIllIIllIl++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (llIIIIllIIllII.length > 0) {
            Logger.debug(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188444, ((cK968.K[0] + 194) ^ 441) - 1240755539, (-570419998) + cK968.K[13]), stringBuffer.toString());
        }
        Headless headless = new Headless();
        DeviceEntry llIIIIllIIlIII = new DeviceEntry(mS(cK968.K[6] ^ 368121845, ((cK968.K[15] ^ 262) + 4) ^ 503729721, ((cK968.K[7] ^ 553) + 602) ^ 249650401), (String) null, mS(((cK968.K[15] ^ 799) + 720) ^ 503729877, ((cK968.K[10] ^ 391) + 502) ^ 221372059, ((cK968.K[5] ^ 574) + 734) ^ 1168706794), cK968.K[7] ^ 249687420, (boolean) (((cK968.K[7] + 201) ^ 595) - 249687061));
        Common common = headless.a;
        if (c == null) {
            clsA = a(mS(cK968.K[13] - 570463690, ((cK968.K[2] + 110) ^ 745) - 1318589276, ((cK968.K[7] ^ 748) + 697) ^ 249648168));
            c = clsA;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsA = c;
        }
        common.initParams(llIIIIllIIlIlI, llIIIIllIIlIII, clsA);
        headless.a.initMIDlet(cK968.K[3] ^ 954838592);
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 17959;
        sArr[1] = -15255;
        sArr[2] = 15836;
        sArr[3] = -32673;
        sArr[4] = 29802;
        sArr[5] = 2055;
        sArr[6] = -8704;
        sArr[7] = -13759;
        sArr[8] = -20841;
        sArr[9] = -20216;
        sArr[10] = -1028;
        sArr[11] = 17003;
        sArr[12] = 6131;
        sArr[13] = -32263;
        sArr[14] = 16701;
        sArr[15] = -6366;
        sArr[16] = -441;
        sArr[17] = -21414;
        sArr[18] = -27145;
        sArr[19] = -32674;
        sArr[20] = -927;
        sArr[21] = 30821;
        sArr[22] = -4546;
        sArr[23] = 8757;
        sArr[24] = 24141;
        sArr[25] = 12542;
        sArr[26] = -29774;
        sArr[27] = -13705;
        sArr[28] = 16395;
        sArr[29] = 18980;
        sArr[30] = -32407;
        sArr[31] = -30947;
        sArr[32] = -12776;
        sArr[33] = 1138;
        sArr[34] = 7662;
        sArr[35] = 20535;
        sArr[36] = 23608;
        sArr[37] = -14248;
        sArr[38] = -27117;
        sArr[39] = 614;
        sArr[40] = -10578;
        sArr[41] = 247;
        sArr[42] = 7079;
        sArr[43] = 21102;
        sArr[44] = -24574;
        sArr[45] = -1543;
        sArr[46] = 22880;
        sArr[47] = 16242;
        sArr[48] = -22921;
        sArr[49] = -17363;
        sArr[50] = -4694;
        sArr[51] = -22351;
        sArr[52] = -17230;
        sArr[53] = -26478;
        sArr[54] = -31219;
        sArr[55] = 14968;
        sArr[56] = 7742;
        sArr[57] = -5967;
        sArr[58] = 15393;
        sArr[59] = 14954;
        sArr[60] = 22524;
        sArr[61] = -22029;
        sArr[62] = -24102;
        sArr[63] = -28830;
        sArr[64] = -20857;
        sArr[65] = 11293;
        sArr[66] = 28090;
        sArr[67] = 24737;
        sArr[68] = 23714;
        sArr[69] = 12450;
        sArr[70] = -25091;
        sArr[71] = 27208;
        sArr[72] = -10738;
        sArr[73] = -24383;
        sArr[74] = 27631;
        sArr[75] = -7624;
        sArr[76] = -8244;
        sArr[77] = -19996;
        sArr[78] = -9815;
        sArr[79] = 24413;
        sArr[80] = 7768;
        sArr[81] = -2996;
        sArr[82] = 21959;
        sArr[83] = -22386;
        sArr[84] = -27503;
        sArr[85] = 20601;
        sArr[86] = 15766;
        sArr[87] = -11657;
        sArr[88] = 7742;
        sArr[89] = -32537;
        sArr[90] = -23521;
        sArr[91] = 12902;
        sArr[92] = -16398;
        sArr[93] = 20873;
        sArr[94] = -32416;
        sArr[95] = 1888;
        sArr[96] = -14715;
        sArr[97] = -25511;
        sArr[98] = -12810;
        sArr[99] = -32641;
        sArr[100] = 7320;
        sArr[101] = -8184;
        sArr[102] = 13835;
        sArr[103] = 16966;
        sArr[104] = -24946;
        sArr[105] = 14583;
        sArr[106] = -1043;
        sArr[107] = 12982;
        sArr[108] = -30654;
        sArr[109] = -9733;
        sArr[110] = 31023;
        sArr[111] = 32590;
        sArr[112] = 30294;
        sArr[113] = 17546;
        sArr[114] = 19973;
        sArr[115] = 111;
        sArr[116] = -25464;
        sArr[117] = 24600;
        sArr[118] = -18949;
        sArr[119] = -15786;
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
