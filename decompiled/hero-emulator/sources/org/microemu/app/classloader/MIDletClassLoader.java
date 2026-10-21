package org.microemu.app.classloader;

import emu.LoadClassByParentException;
import emu.au;
import emu.av;
import emu.aw;
import emu.ax;
import emu.cK968;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.StringTokenizer;
import org.microemu.app.util.IOUtils;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/classloader/MIDletClassLoader.class */
public class MIDletClassLoader extends URLClassLoader {
    public static /* synthetic */ boolean enhanceCatchBlock;
    public static /* synthetic */ boolean traceSystemClassLoading;
    public static /* synthetic */ boolean traceClassLoading;
    public /* synthetic */ boolean b;
    public /* synthetic */ Set d;
    public /* synthetic */ boolean delegatingToParent;
    public /* synthetic */ AccessControlContext e;
    public static /* synthetic */ boolean instrumentMIDletClasses;
    public static final /* synthetic */ boolean debug;
    public /* synthetic */ InstrumentationConfig c;
    private static short[] fD = new short[182];

    @Override // java.net.URLClassLoader, java.lang.ClassLoader
    public Class findClass(String llIllllIIlIllIl) throws ClassNotFoundException {
        byte[] llIllllIIllIlIl;
        int llIllllIIllIIII;
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (classLoadByParent(llIllllIIlIllIl)) {
            throw new LoadClassByParentException(llIllllIIlIllIl);
        }
        try {
            InputStream inputStream = (InputStream) AccessController.doPrivileged(new aw(this, llIllllIIlIllIl), this.e);
            InputStream llIllllIIllllIl = inputStream;
            if (inputStream == null && this.b) {
                try {
                    addClassURL(llIllllIIlIllIl);
                    i = ((cK968.K[11] + 249) ^ 885) - 790947334;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (MalformedURLException e) {
                    i = cK968.K[4] ^ 903688166;
                }
                if (i != 0) {
                    llIllllIIllllIl = (InputStream) AccessController.doPrivileged(new ax(this, llIllllIIlIllIl), this.e);
                }
            }
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
            try {
                if (llIllllIIllllIl == null) {
                    throw new ClassNotFoundException(llIllllIIlIllIl);
                }
                try {
                    if (traceClassLoading) {
                        Logger.info(mS(((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648923, cK968.K[5] - 1168703332), llIllllIIlIllIl);
                    }
                    if (instrumentMIDletClasses) {
                        byte[] bArrInstrument = ClassPreprocessor.instrument(llIllllIIllllIl, this.c);
                        llIllllIIllIlIl = bArrInstrument;
                        llIllllIIllIIII = bArrInstrument.length;
                        int i5 = cK968.K[1];
                        if (((i5 * (i5 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        llIllllIIllIlIl = new byte[cK968.K[4] - 903686118];
                        llIllllIIllIIII = cK968.K[7] ^ 249687421;
                        while (true) {
                            try {
                                int i6 = llIllllIIllllIl.read(llIllllIIllIlIl, llIllllIIllIIII, llIllllIIllIlIl.length - llIllllIIllIIII);
                                int i7 = cK968.K[1];
                                if (((i7 * (i7 + 1)) & 1) != 0) {
                                    throw null;
                                }
                                if (i6 == (((cK968.K[12] ^ 401) + 864) ^ (-1055414160))) {
                                    int i8 = cK968.K[1];
                                    if (((i8 * (i8 + 1)) & 1) == 0) {
                                        break;
                                    }
                                    throw null;
                                }
                                if (llIllllIIllIlIl.length + (((cK968.K[6] + 244) ^ 242) - 368119866) > ((cK968.K[6] + 388) ^ 247) - 368105903) {
                                    throw new ClassNotFoundException(llIllllIIlIllIl, new ClassFormatError(mS((-1518186674) + cK968.K[9], cK968.K[3] ^ 954838630, cK968.K[13] - 570419269)));
                                }
                                llIllllIIllIIII += i6;
                                if (llIllllIIllIlIl.length == llIllllIIllIIII) {
                                    byte[] llIllllIIllIlll = new byte[llIllllIIllIlIl.length + (((cK968.K[2] + 714) ^ 165) - 1318587223)];
                                    System.arraycopy(llIllllIIllIlIl, cK968.K[12] ^ 1055413694, llIllllIIllIlll, cK968.K[9] - 1518186691, llIllllIIllIlIl.length);
                                    llIllllIIllIlIl = llIllllIIllIlll;
                                    int i9 = cK968.K[1];
                                    if (((i9 * (i9 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else if (llIllllIIllIlIl.length < llIllllIIllIIII) {
                                    throw new ClassNotFoundException(llIllllIIlIllIl, new ClassFormatError(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188459, ((cK968.K[0] + 194) ^ 441) - 1240755538, (-570422558) + cK968.K[13])));
                                }
                                int i10 = cK968.K[1];
                                if (((i10 * (i10 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } catch (IOException llIllllIIlllIII) {
                                throw new ClassNotFoundException(llIllllIIlIllIl, llIllllIIlllIII);
                            }
                        }
                    }
                    try {
                        llIllllIIllllIl.close();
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
                    return defineClass(llIllllIIlIllIl, llIllllIIllIlIl, cK968.K[6] ^ 368121812, llIllllIIllIIII);
                } catch (IOException llIllllIIlIIlll) {
                    throw new RuntimeException(llIllllIIlIIlll);
                } catch (Throwable llIllllIIllIIlI) {
                    throw new RuntimeException(llIllllIIllIIlI);
                }
            } catch (Throwable th) {
                try {
                    llIllllIIllllIl.close();
                    int i13 = cK968.K[1];
                    if (((i13 * (i13 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (IOException e3) {
                }
                throw th;
            }
        } catch (PrivilegedActionException llIllllIIllllII) {
            throw new ClassNotFoundException(llIllllIIlIllIl, llIllllIIllllII.getCause());
        }
    }

    public void setDelegatingToParent(boolean llIlllllIIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.delegatingToParent = llIlllllIIllIlI;
        }
    }

    @Override // java.lang.ClassLoader
    public URL getResource(String llIllllIllIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return (URL) AccessController.doPrivileged(new au(this, llIllllIllIlllI), this.e);
        } catch (PrivilegedActionException e) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, int] */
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
    public MIDletClassLoader(ClassLoader llIlllllIllIIll) {
        super(new URL[((cK968.K[11] + 249) ^ 885) - 790947335], llIlllllIllIIll);
        this.delegatingToParent = cK968.K[4] ^ 903688166;
        this.b = ((cK968.K[4] + 520) ^ 94) - 903688624;
        this.c = new InstrumentationConfig();
        this.d = new HashSet();
        this.e = AccessController.getContext();
        this.c.setEnhanceCatchBlock(enhanceCatchBlock);
        this.c.setEnhanceThreadCreation(cK968.K[14] - 586648939);
    }

    @Override // java.net.URLClassLoader, java.lang.ClassLoader
    public InputStream getResourceAsStream(String llIllllIllIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        URL llIllllIllIIIll = getResource(llIllllIllIIlII);
        if (llIllllIllIIIll == null) {
            return null;
        }
        try {
            return (InputStream) AccessController.doPrivileged(new av(this, llIllllIllIIIll), this.e);
        } catch (PrivilegedActionException e) {
            return null;
        }
    }

    @Override // java.net.URLClassLoader
    public void addURL(URL llIlllllIIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.addURL(llIlllllIIIIlIl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    @Override // java.lang.ClassLoader
    public synchronized Class loadClass(String llIllllIllllIll, boolean llIllllIllllIlI) throws ClassNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Class clsFindLoadedClass = findLoadedClass(llIllllIllllIll);
        Class llIllllIllllIIl = clsFindLoadedClass;
        if (clsFindLoadedClass == null) {
            try {
                llIllllIllllIIl = findClass(llIllllIllllIll);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (ClassNotFoundException llIllllIlllllIl) {
                if ((llIllllIlllllIl instanceof LoadClassByParentException) || this.delegatingToParent) {
                    if (traceSystemClassLoading) {
                        Logger.info(mS(((cK968.K[11] + 249) ^ 885) - 790947260, cK968.K[4] ^ 903688183, ((cK968.K[4] + 520) ^ 94) - 903646486), llIllllIllllIll);
                    }
                    Class clsLoadClass = super.loadClass(llIllllIllllIll, cK968.K[14] - 586648940);
                    llIllllIllllIIl = clsLoadClass;
                    if (clsLoadClass == null) {
                        throw new ClassNotFoundException(llIllllIllllIll);
                    }
                }
            }
        }
        if (llIllllIllllIlI) {
            resolveClass(llIllllIllllIIl);
        }
        return llIllllIllllIIl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void configure(MIDletClassLoaderConfig mIDletClassLoaderConfig, boolean z) throws MalformedURLException {
        boolean z2;
        boolean z3;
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
        Iterator it = mIDletClassLoaderConfig.b.iterator();
        while (it.hasNext()) {
            StringTokenizer stringTokenizer = new StringTokenizer((String) it.next(), File.pathSeparator);
            while (stringTokenizer.hasMoreTokens()) {
                addURL(new URL(IOUtils.getCanonicalFileClassLoaderURL(new File(stringTokenizer.nextToken()))));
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
        Iterator it2 = mIDletClassLoaderConfig.a.iterator();
        while (it2.hasNext()) {
            addClassURL((String) it2.next());
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int delegationType = mIDletClassLoaderConfig.getDelegationType(z);
        if (delegationType == ((cK968.K[11] + 249) ^ 885) - 790947333) {
            i2 = cK968.K[4] ^ 903688167;
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                z2 = i2;
                throw null;
            }
        } else {
            z2 = ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        z2 = i2;
        this.delegatingToParent = z2;
        if (delegationType == cK968.K[14] - 586648939) {
            i = cK968.K[5] - 1168746790;
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                z3 = i;
                throw null;
            }
        } else {
            z3 = cK968.K[4] - 903688166;
        }
        z3 = i;
        this.b = z3;
    }

    public static boolean a(MIDletClassLoader llIllllIIlIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIllllIIlIIIlI.delegatingToParent;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void disableClassPreporcessing(String llIllllIlIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.d.add(llIllllIlIIllll);
        }
    }

    static {
        mS_i0(fD);
        debug = false;
        instrumentMIDletClasses = true;
        traceClassLoading = false;
        traceSystemClassLoading = false;
        enhanceCatchBlock = false;
    }

    public boolean isDelegatingToParent() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.delegatingToParent;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void disableClassPreporcessing(Class llIllllIlIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            disableClassPreporcessing(llIllllIlIlIlIl.getName());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [char, int] */
    public static String getClassResourceName(String str) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return str.replace((char) (((cK968.K[11] + 249) ^ 885) - 790947289), (cK968.K[4] ^ 903688137) == true ? (char) 1 : (char) 0).concat(mS(((cK968.K[4] + 520) ^ 94) - 903688532, cK968.K[14] - 586648934, cK968.K[5] - 1168704489));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void addClassURL(String llIlllllIIIllll) throws MalformedURLException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String llIlllllIIIlllI = getClassResourceName(llIlllllIIIllll);
        URL resource = getParent().getResource(llIlllllIIIlllI);
        URL llIlllllIIIllIl = resource;
        if (resource == null) {
            llIlllllIIIllIl = getResource(llIlllllIIIlllI);
        }
        if (llIlllllIIIllIl == null) {
            throw new MalformedURLException(mS(((cK968.K[11] + 249) ^ 885) - 790947237, cK968.K[4] ^ 903688179, ((cK968.K[4] + 520) ^ 94) - 903645815) + llIlllllIIIllll + mS(cK968.K[14] - 586648821, cK968.K[5] - 1168746787, cK968.K[4] - 903640551));
        }
        String llIlllllIIIllll2 = llIlllllIIIllIl.toExternalForm();
        addURL(new URL(llIlllllIIIllll2.substring(cK968.K[7] ^ 249687421, llIlllllIIIllll2.length() - llIlllllIIIlllI.length())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v37, types: [boolean, int] */
    public boolean classLoadByParent(String llIllllIlIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIllllIlIllIll.startsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947212, cK968.K[4] ^ 903688163, ((cK968.K[4] + 520) ^ 94) - 903640842))) {
            return cK968.K[14] - 586648939;
        }
        if (llIllllIlIllIll.startsWith(mS(cK968.K[5] - 1168746663, cK968.K[4] - 903688154, cK968.K[7] ^ 249648793))) {
            return ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
        }
        if (llIllllIlIllIll.startsWith(mS(((cK968.K[6] + 244) ^ 242) - 368121774, ((cK968.K[6] + 388) ^ 247) - 368122268, (-1518138270) + cK968.K[9]))) {
            return cK968.K[3] ^ 954838592;
        }
        if (llIllllIlIllIll.startsWith(mS(cK968.K[13] - 570463616, ((cK968.K[2] + 714) ^ 165) - 1318589265, cK968.K[12] ^ 1055451731))) {
            return cK968.K[9] - 1518186690;
        }
        return (llIllllIlIllIll.startsWith(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188342, ((cK968.K[0] + 194) ^ 441) - 1240755544, (-570418639) + cK968.K[13])) || llIllllIlIllIll.startsWith(mS(cK968.K[6] ^ 368121702, ((cK968.K[15] ^ 262) + 4) ^ 503729715, ((cK968.K[7] ^ 553) + 602) ^ 249643816))) ? ((cK968.K[15] ^ 799) + 720) ^ 503729915 : this.d.contains(llIllllIlIllIll);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -20948;
        sArr[1] = 13411;
        sArr[2] = 17908;
        sArr[3] = 10311;
        sArr[4] = -13213;
        sArr[5] = -24486;
        sArr[6] = 1597;
        sArr[7] = 10904;
        sArr[8] = 11893;
        sArr[9] = -7968;
        sArr[10] = 27608;
        sArr[11] = 2721;
        sArr[12] = 22571;
        sArr[13] = 10794;
        sArr[14] = -15999;
        sArr[15] = -26751;
        sArr[16] = -10690;
        sArr[17] = -27530;
        sArr[18] = -4622;
        sArr[19] = -16357;
        sArr[20] = 5172;
        sArr[21] = 4204;
        sArr[22] = 3597;
        sArr[23] = 12906;
        sArr[24] = 7856;
        sArr[25] = -9997;
        sArr[26] = -23637;
        sArr[27] = 21106;
        sArr[28] = 12286;
        sArr[29] = -30209;
        sArr[30] = 16724;
        sArr[31] = 22356;
        sArr[32] = -29065;
        sArr[33] = 7271;
        sArr[34] = 17922;
        sArr[35] = 28939;
        sArr[36] = 13604;
        sArr[37] = 8444;
        sArr[38] = 7551;
        sArr[39] = -13508;
        sArr[40] = 12032;
        sArr[41] = 18435;
        sArr[42] = 891;
        sArr[43] = -17726;
        sArr[44] = 3915;
        sArr[45] = -32404;
        sArr[46] = 14881;
        sArr[47] = 20545;
        sArr[48] = 22345;
        sArr[49] = -15212;
        sArr[50] = -4847;
        sArr[51] = -20200;
        sArr[52] = -25325;
        sArr[53] = 16655;
        sArr[54] = -21136;
        sArr[55] = 25417;
        sArr[56] = -10711;
        sArr[57] = 26777;
        sArr[58] = 23546;
        sArr[59] = 4689;
        sArr[60] = -28711;
        sArr[61] = 27136;
        sArr[62] = -20045;
        sArr[63] = 8143;
        sArr[64] = 7790;
        sArr[65] = 3094;
        sArr[66] = -10827;
        sArr[67] = -20342;
        sArr[68] = -17245;
        sArr[69] = -26467;
        sArr[70] = 5622;
        sArr[71] = -5415;
        sArr[72] = -29129;
        sArr[73] = -8022;
        sArr[74] = -5110;
        sArr[75] = 31237;
        sArr[76] = 18328;
        sArr[77] = 12719;
        sArr[78] = -1674;
        sArr[79] = 8068;
        sArr[80] = -6517;
        sArr[81] = 13441;
        sArr[82] = 17916;
        sArr[83] = 14429;
        sArr[84] = -27554;
        sArr[85] = -12162;
        sArr[86] = -8777;
        sArr[87] = -32116;
        sArr[88] = -25006;
        sArr[89] = 28933;
        sArr[90] = -15307;
        sArr[91] = 532;
        sArr[92] = 30597;
        sArr[93] = 2470;
        sArr[94] = -7843;
        sArr[95] = 32637;
        sArr[96] = -24958;
        sArr[97] = 3192;
        sArr[98] = 9650;
        sArr[99] = -18344;
        sArr[100] = -31647;
        sArr[101] = -26467;
        sArr[102] = 28084;
        sArr[103] = 25239;
        sArr[104] = 3691;
        sArr[105] = 10528;
        sArr[106] = -3160;
        sArr[107] = 19053;
        sArr[108] = -16377;
        sArr[109] = -15842;
        sArr[110] = 31073;
        sArr[111] = -4227;
        sArr[112] = -29068;
        sArr[113] = 5292;
        sArr[114] = 28099;
        sArr[115] = 16456;
        sArr[116] = -27567;
        sArr[117] = -28627;
        sArr[118] = -29146;
        sArr[119] = 4773;
        sArr[120] = -12546;
        sArr[121] = 24687;
        sArr[122] = -31903;
        sArr[123] = -21771;
        sArr[124] = -10363;
        sArr[125] = 27006;
        sArr[126] = 29143;
        sArr[127] = -12331;
        sArr[128] = 28348;
        sArr[129] = -4858;
        sArr[130] = 9605;
        sArr[131] = 28856;
        sArr[132] = -23341;
        sArr[133] = -5910;
        sArr[134] = 26023;
        sArr[135] = 25320;
        sArr[136] = 24262;
        sArr[137] = -10129;
        sArr[138] = 29467;
        sArr[139] = 29426;
        sArr[140] = -28857;
        sArr[141] = -11930;
        sArr[142] = -13923;
        sArr[143] = -18499;
        sArr[144] = 7874;
        sArr[145] = 11574;
        sArr[146] = -10830;
        sArr[147] = -20231;
        sArr[148] = -15220;
        sArr[149] = 18632;
        sArr[150] = 1385;
        sArr[151] = 4802;
        sArr[152] = 32520;
        sArr[153] = -28495;
        sArr[154] = 7021;
        sArr[155] = 13106;
        sArr[156] = 10070;
        sArr[157] = 10583;
        sArr[158] = -30294;
        sArr[159] = -26747;
        sArr[160] = -17040;
        sArr[161] = -18638;
        sArr[162] = 7855;
        sArr[163] = -31834;
        sArr[164] = 1979;
        sArr[165] = -16184;
        sArr[166] = 19787;
        sArr[167] = -23802;
        sArr[168] = -28978;
        sArr[169] = 4151;
        sArr[170] = 5039;
        sArr[171] = -32010;
        sArr[172] = 12162;
        sArr[173] = -16071;
        sArr[174] = 29168;
        sArr[175] = -2032;
        sArr[176] = 22293;
        sArr[177] = 3273;
        sArr[178] = 23838;
        sArr[179] = 18673;
        sArr[180] = -17148;
        sArr[181] = 20742;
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
