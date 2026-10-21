package org.microemu.app.capture;

import emu.LZWEncoder;
import emu.cK968;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/capture/AnimatedGifEncoder.class */
public class AnimatedGifEncoder {
    public /* synthetic */ int width;
    public /* synthetic */ int height;
    public /* synthetic */ int colorDepth;
    public /* synthetic */ OutputStream out;
    public /* synthetic */ byte[] pixels;
    public /* synthetic */ int transIndex;
    public /* synthetic */ byte[] colorTab;
    public /* synthetic */ byte[] indexedPixels;
    public /* synthetic */ BufferedImage image;
    private static short[] fD = new short[17];
    public /* synthetic */ Color transparent = null;
    public /* synthetic */ int repeat = ((cK968.K[11] + 249) ^ 885) - 790947336;
    public /* synthetic */ int delay = cK968.K[4] ^ 903688166;
    public /* synthetic */ boolean started = ((cK968.K[4] + 520) ^ 94) - 903688624;
    public /* synthetic */ boolean[] usedEntry = new boolean[cK968.K[14] - 586648684];
    public /* synthetic */ int palSize = cK968.K[5] - 1168746784;
    public /* synthetic */ int dispose = cK968.K[4] - 903688167;
    public /* synthetic */ boolean closeStream = cK968.K[7] ^ 249687421;
    public /* synthetic */ boolean firstFrame = ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
    public /* synthetic */ boolean sizeSet = ((cK968.K[6] + 244) ^ 242) - 368121914;
    public /* synthetic */ int sample = ((cK968.K[6] + 388) ^ 247) - 368122277;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    public boolean addFrame(BufferedImage llIIllIIlIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIllIIlIlIlIl == null || !this.started) {
            return cK968.K[14] - 586648940;
        }
        int i2 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        try {
            if (!this.sizeSet) {
                setSize(llIIllIIlIlIlIl.getWidth(), llIIllIIlIlIlIl.getHeight());
            }
            this.image = llIIllIIlIlIlIl;
            getImagePixels();
            analyzePixels();
            if (this.firstFrame) {
                writeLSD();
                writePalette();
                if (this.repeat >= 0) {
                    writeNetscapeExt();
                }
            }
            writeGraphicCtrlExt();
            writeImageDesc();
            if (!this.firstFrame) {
                writePalette();
            }
            writePixels();
            this.firstFrame = cK968.K[4] ^ 903688166;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (IOException e) {
            i2 = ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        return i2;
    }

    public void writeLSD() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        writeShort(this.width);
        writeShort(this.height);
        this.out.write((((cK968.K[11] + 249) ^ 885) - 790947095) | this.palSize);
        this.out.write(cK968.K[4] ^ 903688166);
        this.out.write(((cK968.K[4] + 520) ^ 94) - 903688624);
    }

    public void writeNetscapeExt() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.out.write(((cK968.K[11] + 249) ^ 885) - 790947302);
        this.out.write(cK968.K[4] ^ 903687961);
        this.out.write(((cK968.K[4] + 520) ^ 94) - 903688613);
        writeString(mS(cK968.K[14] - 586648940, cK968.K[5] - 1168746780, cK968.K[4] - 903645077));
        this.out.write(cK968.K[7] ^ 249687422);
        this.out.write(((cK968.K[12] ^ 401) + 864) ^ 1055414158);
        writeShort(this.repeat);
        this.out.write(((cK968.K[6] + 244) ^ 242) - 368121914);
    }

    public void setDispose(int llIIllIIllIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (llIIllIIllIlIll >= 0) {
            this.dispose = llIIllIIllIlIll;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v43, types: [int] */
    public void analyzePixels() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int length = this.pixels.length;
        int i2 = length / (((cK968.K[11] + 249) ^ 885) - 790947332);
        this.indexedPixels = new byte[i2];
        NeuQuant neuQuant = new NeuQuant(this.pixels, length, this.sample);
        this.colorTab = neuQuant.process();
        int i3 = cK968.K[4] ^ 903688166;
        while (i3 < this.colorTab.length) {
            byte b = this.colorTab[i3];
            byte[] bArr = this.colorTab;
            bArr[i3] = bArr[i3 + (((cK968.K[4] + 520) ^ 94) - 903688622)];
            this.colorTab[i3 + (cK968.K[14] - 586648938)] = b;
            this.usedEntry[i3 / (cK968.K[5] - 1168746788)] = cK968.K[4] - 903688166;
            i3 += 3;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int i5 = cK968.K[7] ^ 249687421;
        int i6 = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
        while (i6 < i2) {
            int i7 = i5;
            int i8 = i5 + 1;
            int i9 = this.pixels[i7] & (((cK968.K[6] + 244) ^ 242) - 368121659);
            int i10 = i8 + 1;
            int i11 = this.pixels[i8] & (((cK968.K[6] + 388) ^ 247) - 368122032);
            i5 = i10 + 1;
            int map = neuQuant.map(i9, i11, this.pixels[i10] & ((-1518186436) + cK968.K[9]));
            this.usedEntry[map] = (cK968.K[3] ^ 954838592) == true ? 1 : 0;
            this.indexedPixels[i6] = (byte) map;
            i6++;
            int i12 = cK968.K[1];
            if (((i12 * (i12 + 1)) & 1) != 0) {
                throw null;
            }
        }
        this.pixels = null;
        this.colorDepth = cK968.K[13] - 570463767;
        this.palSize = ((cK968.K[2] + 714) ^ 165) - 1318589264;
        if (this.transparent != null) {
            this.transIndex = findClosest(this.transparent);
        }
    }

    public int findClosest(Color llIIlIllllIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.colorTab == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        int llIIlIlllllIIlI = llIIlIllllIlIll.getRed();
        int green = llIIlIllllIlIll.getGreen();
        int llIIlIllllIIllI = llIIlIllllIlIll.getBlue();
        int llIIlIllllIllll = cK968.K[4] ^ 903688166;
        int llIIlIllllIlllI = ((cK968.K[4] + 520) ^ 94) - 886911408;
        int llIIlIllllIllIl = this.colorTab.length;
        int llIIlIlllllIIll = cK968.K[14] - 586648940;
        while (llIIlIlllllIIll < llIIlIllllIllIl) {
            int i2 = llIIlIlllllIIll;
            int llIIlIlllllIIll2 = llIIlIlllllIIll + 1;
            int llIIlIlllllIllI = llIIlIlllllIIlI - (this.colorTab[i2] & (cK968.K[5] - 1168746536));
            int llIIlIlllllIIll3 = llIIlIlllllIIll2 + 1;
            int i3 = green - (this.colorTab[llIIlIlllllIIll2] & (cK968.K[4] - 903687911));
            int i4 = llIIlIllllIIllI - (this.colorTab[llIIlIlllllIIll3] & (cK968.K[7] ^ 249687426));
            int llIIlIlllllIllI2 = (llIIlIlllllIllI * llIIlIlllllIllI) + (i3 * i3) + (i4 * i4);
            int i5 = llIIlIlllllIIll3 / (((cK968.K[12] ^ 401) + 864) ^ 1055414156);
            if (this.usedEntry[i5] && llIIlIlllllIllI2 < llIIlIllllIlllI) {
                llIIlIllllIlllI = llIIlIlllllIllI2;
                llIIlIllllIllll = i5;
            }
            llIIlIlllllIIll = llIIlIlllllIIll3 + 1;
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return llIIlIllllIllll;
    }

    public void writeImageDesc() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.out.write(((cK968.K[11] + 249) ^ 885) - 790947291);
        writeShort(cK968.K[4] ^ 903688166);
        writeShort(((cK968.K[4] + 520) ^ 94) - 903688624);
        writeShort(this.width);
        writeShort(this.height);
        if (!this.firstFrame) {
            this.out.write((cK968.K[5] - 1168746663) | this.palSize);
            return;
        }
        this.out.write(cK968.K[14] - 586648940);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void writeGraphicCtrlExt() throws IOException {
        int i;
        int llIIlIllIlIlIIl;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.out.write(((cK968.K[11] + 249) ^ 885) - 790947302);
        this.out.write(cK968.K[4] ^ 903687967);
        this.out.write(((cK968.K[4] + 520) ^ 94) - 903688620);
        if (this.transparent == null) {
            i = cK968.K[14] - 586648940;
            llIIlIllIlIlIIl = cK968.K[5] - 1168746791;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i = cK968.K[4] - 903688165;
            llIIlIllIlIlIIl = cK968.K[7] ^ 249687423;
        }
        if (this.dispose >= 0) {
            llIIlIllIlIlIIl = this.dispose & (((cK968.K[12] ^ 401) + 864) ^ 1055414152);
        }
        this.out.write((((cK968.K[6] + 388) ^ 247) - 368122287) | (llIIlIllIlIlIIl << (((cK968.K[6] + 244) ^ 242) - 368121912)) | i);
        writeShort(this.delay);
        this.out.write(this.transIndex);
        this.out.write((-1518186691) + cK968.K[9]);
    }

    public void setFrameRate(float llIIllIIlIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (llIIllIIlIIIlII != 0.0f) {
            this.delay = Math.round(100.0f / llIIllIIlIIIlII);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    public boolean start(String llIIllIIIIlllll) {
        ?? Start;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            this.out = new BufferedOutputStream(new FileOutputStream(llIIllIIIIlllll));
            Start = start(this.out);
            this.closeStream = ((cK968.K[11] + 249) ^ 885) - 790947334;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (IOException e) {
            Start = cK968.K[4] ^ 903688166;
        }
        ?? r1 = Start;
        this.started = r1;
        return r1;
    }

    public void setTransparent(Color llIIllIIlIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.transparent = llIIllIIlIlllll;
        }
    }

    public void writeString(String llIIlIlIlllIIIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIIlIlIlllIIll = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (llIIlIlIlllIIll < llIIlIlIlllIIIl.length()) {
            this.out.write((byte) llIIlIlIlllIIIl.charAt(llIIlIlIlllIIll));
            llIIlIlIlllIIll++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    public boolean start(OutputStream llIIllIIIlIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIllIIIlIlIll == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        int i2 = cK968.K[4] ^ 903688167;
        this.closeStream = ((cK968.K[4] + 520) ^ 94) - 903688624;
        this.out = llIIllIIIlIlIll;
        try {
            writeString(mS(cK968.K[14] - 586648929, cK968.K[5] - 1168746785, cK968.K[4] - 903644509));
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (IOException e) {
            i2 = cK968.K[7] ^ 249687421;
        }
        boolean z = i2;
        this.started = z;
        return z;
    }

    public void setDelay(int llIIllIIlllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.delay = Math.round(llIIllIIlllIIIl / 10.0f);
        }
    }

    public void writeShort(int llIIlIlIllllIIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.out.write(llIIlIlIllllIIl & (((cK968.K[11] + 249) ^ 885) - 790947080));
            this.out.write((llIIlIlIllllIIl >> (cK968.K[4] ^ 903688174)) & (((cK968.K[4] + 520) ^ 94) - 903688369));
        }
    }

    public void writePalette() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.out.write(this.colorTab, ((cK968.K[11] + 249) ^ 885) - 790947335, this.colorTab.length);
        int length = (cK968.K[4] ^ 903687398) - this.colorTab.length;
        int llIIlIllIIIIlIl = ((cK968.K[4] + 520) ^ 94) - 903688624;
        while (llIIlIllIIIIlIl < length) {
            this.out.write(cK968.K[14] - 586648940);
            llIIlIllIIIIlIl++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public void getImagePixels() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int width = this.image.getWidth();
        int llIIlIlllIIIlIl = this.image.getHeight();
        int llIIlIlllIIlIll = this.image.getType();
        if (width != this.width || llIIlIlllIIIlIl != this.height || llIIlIlllIIlIll != ((cK968.K[11] + 249) ^ 885) - 790947330) {
            BufferedImage llIIlIlllIlIIlI = new BufferedImage(this.width, this.height, cK968.K[4] ^ 903688163);
            llIIlIlllIlIIlI.createGraphics().drawImage(this.image, ((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648940, (ImageObserver) null);
            this.image = llIIlIlllIlIIlI;
        }
        this.pixels = this.image.getRaster().getDataBuffer().getData();
    }

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    public boolean finish() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.started) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        int i2 = cK968.K[4] ^ 903688167;
        this.started = ((cK968.K[4] + 520) ^ 94) - 903688624;
        try {
            this.out.write(cK968.K[14] - 586648881);
            this.out.flush();
            if (this.closeStream) {
                this.out.close();
            }
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (IOException e) {
            i2 = cK968.K[5] - 1168746791;
        }
        this.transIndex = cK968.K[4] - 903688166;
        this.out = null;
        this.image = null;
        this.pixels = null;
        this.indexedPixels = null;
        this.colorTab = null;
        this.closeStream = cK968.K[7] ^ 249687421;
        this.firstFrame = ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
        return i2;
    }

    public void setQuality(int llIIllIIIlllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIllIIIlllllI <= 0) {
            llIIllIIIlllllI = ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        this.sample = llIIllIIIlllllI;
    }

    public void writePixels() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            new LZWEncoder(this.width, this.height, this.indexedPixels, this.colorDepth).b(this.out);
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    public void setSize(int llIIllIIIllIlll, int llIIllIIIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.started || this.firstFrame) {
            this.width = llIIllIIIllIlll;
            this.height = llIIllIIIllIllI;
            if (this.width <= 0) {
                this.width = ((cK968.K[11] + 249) ^ 885) - 790947015;
            }
            if (this.height <= 0) {
                this.height = cK968.K[4] ^ 903687958;
            }
            this.sizeSet = ((cK968.K[4] + 520) ^ 94) - 903688623;
        }
    }

    public void setRepeat(int llIIllIIllIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (llIIllIIllIIlIl >= 0) {
            this.repeat = llIIllIIllIIlIl;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 11808;
        sArr[1] = -2968;
        sArr[2] = -25111;
        sArr[3] = -8100;
        sArr[4] = 17519;
        sArr[5] = 20557;
        sArr[6] = 32322;
        sArr[7] = -28037;
        sArr[8] = 20072;
        sArr[9] = 10457;
        sArr[10] = -17471;
        sArr[11] = -17803;
        sArr[12] = 7;
        sArr[13] = -3586;
        sArr[14] = -28316;
        sArr[15] = 20308;
        sArr[16] = -389;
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
