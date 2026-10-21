package org.microemu.app.capture;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/capture/NeuQuant.class */
public class NeuQuant {
    public /* synthetic */ int alphadec;
    public /* synthetic */ int samplefac;
    public /* synthetic */ int lengthcount;
    public /* synthetic */ byte[] thepicture;
    public static final /* synthetic */ int initrad = 32;
    public static final /* synthetic */ int netbiasshift = 4;
    public static final /* synthetic */ int betagamma = 65536;
    public static final /* synthetic */ int maxnetpos = 255;
    public static final /* synthetic */ int radbiasshift = 8;
    public static final /* synthetic */ int prime3 = 487;
    public static final /* synthetic */ int alphabiasshift = 10;
    public static final /* synthetic */ int prime1 = 499;
    public static final /* synthetic */ int netsize = 256;
    public static final /* synthetic */ int intbiasshift = 16;
    public static final /* synthetic */ int radiusbiasshift = 6;
    public static final /* synthetic */ int alpharadbias = 262144;
    public static final /* synthetic */ int gammashift = 10;
    public static final /* synthetic */ int initradius = 2048;
    public static final /* synthetic */ int initalpha = 1024;
    public static final /* synthetic */ int alpharadbshift = 18;
    public static final /* synthetic */ int prime2 = 491;
    public static final /* synthetic */ int radiusdec = 30;
    public static final /* synthetic */ int beta = 64;
    public static final /* synthetic */ int prime4 = 503;
    public static final /* synthetic */ int minpicturebytes = 1509;
    public static final /* synthetic */ int ncycles = 100;
    public static final /* synthetic */ int radbias = 256;
    public static final /* synthetic */ int gamma = 1024;
    public static final /* synthetic */ int radiusbias = 64;
    public static final /* synthetic */ int intbias = 65536;
    public static final /* synthetic */ int betashift = 10;
    public /* synthetic */ int[] netindex = new int[((cK968.K[11] + 249) ^ 885) - 790947079];
    public /* synthetic */ int[] bias = new int[cK968.K[4] ^ 903687910];
    public /* synthetic */ int[] freq = new int[((cK968.K[4] + 520) ^ 94) - 903688368];
    public /* synthetic */ int[] radpower = new int[cK968.K[14] - 586648908];
    public /* synthetic */ int[][] network = new int[cK968.K[5] - 1168746535][];

    public void inxbuild() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llllIlIIIllIIll = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int llllIlIIIllIIlI = cK968.K[4] ^ 903688166;
        int llllIlIIIllIlIl = ((cK968.K[4] + 520) ^ 94) - 903688624;
        while (llllIlIIIllIlIl < cK968.K[14] - 586648684) {
            int[] iArr = this.network[llllIlIIIllIlIl];
            int llllIlIIIlllIIl = llllIlIIIllIlIl;
            int llllIlIIIlllIII = iArr[cK968.K[5] - 1168746790];
            int llllIlIIIllIllI = llllIlIIIllIlIl + (cK968.K[4] - 903688165);
            while (llllIlIIIllIllI < (cK968.K[7] ^ 249687165)) {
                int[] llllIlIIIlllIll = this.network[llllIlIIIllIllI];
                if (llllIlIIIlllIll[((cK968.K[12] ^ 401) + 864) ^ 1055414158] < llllIlIIIlllIII) {
                    llllIlIIIlllIIl = llllIlIIIllIllI;
                    llllIlIIIlllIII = llllIlIIIlllIll[((cK968.K[6] + 244) ^ 242) - 368121913];
                }
                llllIlIIIllIllI++;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            int[] iArr2 = this.network[llllIlIIIlllIIl];
            if (llllIlIIIllIlIl != llllIlIIIlllIIl) {
                int i3 = iArr2[((cK968.K[6] + 388) ^ 247) - 368122287];
                iArr2[(-1518186691) + cK968.K[9]] = iArr[cK968.K[3] ^ 954838593];
                iArr[cK968.K[13] - 570463775] = i3;
                int i4 = iArr2[((cK968.K[2] + 714) ^ 165) - 1318589270];
                iArr2[cK968.K[12] ^ 1055413695] = iArr[cK968.K[9] - 1518186690];
                iArr[((cK968.K[9] ^ 808) + 936) ^ 1518188434] = i4;
                int i5 = iArr2[((cK968.K[0] + 194) ^ 441) - 1240755555];
                iArr2[(-570463773) + cK968.K[13]] = iArr[cK968.K[6] ^ 368121814];
                iArr[((cK968.K[15] ^ 262) + 4) ^ 503729717] = i5;
                int i6 = iArr2[((cK968.K[7] ^ 553) + 602) ^ 249688493];
                iArr2[((cK968.K[15] ^ 799) + 720) ^ 503729913] = iArr[((cK968.K[10] ^ 391) + 502) ^ 221372094];
                iArr[((cK968.K[5] ^ 574) + 734) ^ 1168748020] = i6;
            }
            if (llllIlIIIlllIII != llllIlIIIllIIll) {
                this.netindex[llllIlIIIllIIll] = (llllIlIIIllIIlI + llllIlIIIllIlIl) >> (cK968.K[7] ^ 249687420);
                int llllIlIIIllIllI2 = llllIlIIIllIIll + (((cK968.K[7] + 201) ^ 595) - 249687060);
                while (llllIlIIIllIllI2 < llllIlIIIlllIII) {
                    this.netindex[llllIlIIIllIllI2] = llllIlIIIllIlIl;
                    llllIlIIIllIllI2++;
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                llllIlIIIllIIll = llllIlIIIlllIII;
                llllIlIIIllIIlI = llllIlIIIllIlIl;
            }
            llllIlIIIllIlIl++;
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        }
        this.netindex[llllIlIIIllIIll] = (llllIlIIIllIIlI + (cK968.K[13] - 570463520)) >> (((cK968.K[2] + 110) ^ 745) - 1318589310);
        int llllIlIIIllIIIl = llllIlIIIllIIll + (((cK968.K[7] ^ 748) + 697) ^ 249688651);
        while (llllIlIIIllIIIl < (cK968.K[3] ^ 954838849)) {
            this.netindex[llllIlIIIllIIIl] = ((cK968.K[2] + 230) ^ 977) - 1318588640;
            llllIlIIIllIIIl++;
            int i9 = cK968.K[1];
            if (((i9 * (i9 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public byte[] colorMap() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        byte[] bArr = new byte[((cK968.K[11] + 249) ^ 885) - 790946567];
        int[] iArr = new int[cK968.K[4] ^ 903687910];
        int llllIlIIlIIlIll = ((cK968.K[4] + 520) ^ 94) - 903688624;
        while (llllIlIIlIIlIll < cK968.K[14] - 586648684) {
            int i2 = this.network[llllIlIIlIIlIll][cK968.K[5] - 1168746788];
            int i3 = llllIlIIlIIlIll;
            llllIlIIlIIlIll++;
            iArr[i2] = i3;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int llllIlIIlIIlIll2 = cK968.K[4] - 903688166;
        int llllIlIIlIIIllI = cK968.K[7] ^ 249687421;
        while (llllIlIIlIIIllI < (((cK968.K[12] ^ 401) + 864) ^ 1055413903)) {
            int i5 = iArr[llllIlIIlIIIllI];
            int i6 = llllIlIIlIIlIll2;
            int llllIlIIlIIlIll3 = llllIlIIlIIlIll2 + 1;
            bArr[i6] = (byte) this.network[i5][((cK968.K[6] + 244) ^ 242) - 368121914];
            int llllIlIIlIIlIll4 = llllIlIIlIIlIll3 + 1;
            bArr[llllIlIIlIIlIll3] = (byte) this.network[i5][((cK968.K[6] + 388) ^ 247) - 368122286];
            llllIlIIlIIlIll2 = llllIlIIlIIlIll4 + 1;
            bArr[llllIlIIlIIlIll4] = (byte) this.network[i5][(-1518186689) + cK968.K[9]];
            llllIlIIlIIIllI++;
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return bArr;
    }

    public int map(int llllIIlllIlIIll, int llllIIlllIlIIlI, int llllIIlllIlIIIl) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llllIIlllIlIIII = ((cK968.K[11] + 249) ^ 885) - 790946335;
        int llllIIlllIIllll = cK968.K[4] ^ (-903688167);
        int i3 = this.netindex[llllIIlllIlIIlI];
        int llllIIlllIIlllI = i3;
        int llllIIlllIIllIl = i3 - (((cK968.K[4] + 520) ^ 94) - 903688623);
        do {
            if (llllIIlllIIlllI >= cK968.K[14] - 586648684 && llllIIlllIIllIl < 0) {
                return llllIIlllIIllll;
            }
            if (llllIIlllIIlllI < cK968.K[5] - 1168746535) {
                int[] llllIIlllIllIII = this.network[llllIIlllIIlllI];
                int i4 = llllIIlllIllIII[cK968.K[4] - 903688165] - llllIIlllIlIIlI;
                int llllIIlllIllIlI = i4;
                if (i4 >= llllIIlllIlIIII) {
                    llllIIlllIIlllI = cK968.K[7] ^ 249687165;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    llllIIlllIIlllI++;
                    if (llllIIlllIllIlI < 0) {
                        llllIIlllIllIlI = -llllIIlllIllIlI;
                    }
                    int i6 = llllIIlllIllIII[((cK968.K[12] ^ 401) + 864) ^ 1055414159] - llllIIlllIlIIll;
                    int llllIIlllIllIIl = i6;
                    if (i6 < 0) {
                        llllIIlllIllIIl = -llllIIlllIllIIl;
                    }
                    int llllIIlllIllIlI2 = llllIIlllIllIlI + llllIIlllIllIIl;
                    if (llllIIlllIllIlI2 < llllIIlllIlIIII) {
                        int i7 = llllIIlllIllIII[((cK968.K[6] + 244) ^ 242) - 368121912] - llllIIlllIlIIIl;
                        int llllIIlllIllIIl2 = i7;
                        if (i7 < 0) {
                            llllIIlllIllIIl2 = -llllIIlllIllIIl2;
                        }
                        int llllIIlllIllIlI3 = llllIIlllIllIlI2 + llllIIlllIllIIl2;
                        if (llllIIlllIllIlI3 < llllIIlllIlIIII) {
                            llllIIlllIlIIII = llllIIlllIllIlI3;
                            llllIIlllIIllll = llllIIlllIllIII[((cK968.K[6] + 388) ^ 247) - 368122284];
                        }
                    }
                }
            }
            if (llllIIlllIIllIl >= 0) {
                int[] iArr = this.network[llllIIlllIIllIl];
                int i8 = llllIIlllIlIIlI - iArr[(-1518186690) + cK968.K[9]];
                int llllIIlllIlIlll = i8;
                if (i8 >= llllIIlllIlIIII) {
                    llllIIlllIIllIl = cK968.K[3] ^ (-954838594);
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    llllIIlllIIllIl--;
                    if (llllIIlllIlIlll < 0) {
                        llllIIlllIlIlll = -llllIIlllIlIlll;
                    }
                    int i10 = iArr[cK968.K[13] - 570463775] - llllIIlllIlIIll;
                    int llllIIlllIlIllI = i10;
                    if (i10 < 0) {
                        llllIIlllIlIllI = -llllIIlllIlIllI;
                    }
                    int llllIIlllIlIlll2 = llllIIlllIlIlll + llllIIlllIlIllI;
                    if (llllIIlllIlIlll2 < llllIIlllIlIIII) {
                        int i11 = iArr[((cK968.K[2] + 714) ^ 165) - 1318589269] - llllIIlllIlIIIl;
                        int llllIIlllIlIllI2 = i11;
                        if (i11 < 0) {
                            llllIIlllIlIllI2 = -llllIIlllIlIllI2;
                        }
                        int llllIIlllIlIlll3 = llllIIlllIlIlll2 + llllIIlllIlIllI2;
                        if (llllIIlllIlIlll3 < llllIIlllIlIIII) {
                            llllIIlllIlIIII = llllIIlllIlIlll3;
                            llllIIlllIIllll = iArr[cK968.K[12] ^ 1055413693];
                        }
                    }
                }
            }
            i = cK968.K[1];
        } while (((i * (i + 1)) & 1) == 0);
        throw null;
    }

    public void unbiasnet() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llllIIllIlllIlI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (llllIIllIlllIlI < (cK968.K[4] ^ 903687910)) {
            int[] llllIIllIlllIll = this.network[llllIIllIlllIlI];
            int i2 = ((cK968.K[4] + 520) ^ 94) - 903688624;
            llllIIllIlllIll[i2] = llllIIllIlllIll[i2] >> (cK968.K[14] - 586648936);
            int[] llllIIllIlllIll2 = this.network[llllIIllIlllIlI];
            int i3 = cK968.K[5] - 1168746790;
            llllIIllIlllIll2[i3] = llllIIllIlllIll2[i3] >> (cK968.K[4] - 903688162);
            int[] llllIIllIlllIll3 = this.network[llllIIllIlllIlI];
            int i4 = cK968.K[7] ^ 249687423;
            llllIIllIlllIll3[i4] = llllIIllIlllIll3[i4] >> (((cK968.K[12] ^ 401) + 864) ^ 1055414155);
            int i5 = llllIIllIlllIlI;
            llllIIllIlllIlI++;
            this.network[llllIIllIlllIlI][((cK968.K[6] + 244) ^ 242) - 368121911] = i5;
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public int contest(int llllIIlIllIIllI, int llllIIlIllIIlIl, int llllIIlIllIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llllIIlIllIIIll = ((cK968.K[11] + 249) ^ 885) - (-1356536312);
        int llllIIlIllIIIlI = cK968.K[4] ^ 1243795481;
        int llllIIlIllIIIIl = ((cK968.K[4] + 520) ^ 94) - 903688625;
        int llllIIlIllIIIII = cK968.K[14] - 586648941;
        int llllIIlIllIlIII = cK968.K[5] - 1168746791;
        while (llllIIlIllIlIII < cK968.K[4] - 903687910) {
            int[] llllIIlIllIlIll = this.network[llllIIlIllIlIII];
            int i2 = llllIIlIllIlIll[cK968.K[7] ^ 249687421] - llllIIlIllIIllI;
            int llllIIlIllIllII = i2;
            if (i2 < 0) {
                llllIIlIllIllII = -llllIIlIllIllII;
            }
            int i3 = llllIIlIllIlIll[((cK968.K[12] ^ 401) + 864) ^ 1055414158] - llllIIlIllIIlIl;
            int llllIIlIllIlIlI = i3;
            if (i3 < 0) {
                llllIIlIllIlIlI = -llllIIlIllIlIlI;
            }
            int llllIIlIllIllII2 = llllIIlIllIllII + llllIIlIllIlIlI;
            int i4 = llllIIlIllIlIll[((cK968.K[6] + 244) ^ 242) - 368121912] - llllIIlIllIIlII;
            int llllIIlIllIlIlI2 = i4;
            if (i4 < 0) {
                llllIIlIllIlIlI2 = -llllIIlIllIlIlI2;
            }
            int llllIIlIllIllII3 = llllIIlIllIllII2 + llllIIlIllIlIlI2;
            if (llllIIlIllIllII3 < llllIIlIllIIIll) {
                llllIIlIllIIIll = llllIIlIllIllII3;
                llllIIlIllIIIIl = llllIIlIllIlIII;
            }
            int llllIIlIllIllII4 = llllIIlIllIllII3 - (this.bias[llllIIlIllIlIII] >> (((cK968.K[6] + 388) ^ 247) - 368122275));
            if (llllIIlIllIllII4 < llllIIlIllIIIlI) {
                llllIIlIllIIIlI = llllIIlIllIllII4;
                llllIIlIllIIIII = llllIIlIllIlIII;
            }
            int llllIIlIllIllII5 = this.freq[llllIIlIllIlIII] >> ((-1518186681) + cK968.K[9]);
            int[] llllIIlIllIlIIl = this.freq;
            int i5 = llllIIlIllIlIII;
            llllIIlIllIlIIl[i5] = llllIIlIllIlIIl[i5] - llllIIlIllIllII5;
            int[] llllIIlIllIlIIl2 = this.bias;
            int i6 = llllIIlIllIlIII;
            llllIIlIllIlIIl2[i6] = llllIIlIllIlIIl2[i6] + (llllIIlIllIllII5 << (cK968.K[3] ^ 954838603));
            llllIIlIllIlIII++;
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int[] iArr = this.freq;
        int i8 = llllIIlIllIIIIl;
        iArr[i8] = iArr[i8] + (cK968.K[13] - 570463711);
        int[] iArr2 = this.bias;
        int i9 = llllIIlIllIIIIl;
        iArr2[i9] = iArr2[i9] - (((cK968.K[2] + 714) ^ 165) - 1318523735);
        return llllIIlIllIIIII;
    }

    public byte[] process() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        learn();
        unbiasnet();
        inxbuild();
        return colorMap();
    }

    public NeuQuant(byte[] llllIlIIlIlllll, int llllIlIIlIllllI, int llllIlIIlIlllIl) {
        this.thepicture = llllIlIIlIlllll;
        this.lengthcount = llllIlIIlIllllI;
        this.samplefac = llllIlIIlIlllIl;
        for (int llllIlIIllIIIIl = cK968.K[4] - 903688166; llllIlIIllIIIIl < (cK968.K[7] ^ 249687165); llllIlIIllIIIIl++) {
            this.network[llllIlIIllIIIIl] = new int[((cK968.K[12] ^ 401) + 864) ^ 1055414155];
            int[] iArr = this.network[llllIlIIllIIIIl];
            int i = ((cK968.K[6] + 244) ^ 242) - 368121914;
            int i2 = ((cK968.K[6] + 388) ^ 247) - 368122286;
            int i3 = (-1518186689) + cK968.K[9];
            int i4 = (llllIlIIllIIIIl << (cK968.K[3] ^ 954838605)) / (cK968.K[13] - 570463519);
            iArr[i3] = i4;
            iArr[i2] = i4;
            iArr[i] = i4;
            this.freq[llllIlIIllIIIIl] = ((cK968.K[2] + 714) ^ 165) - 1318589015;
            this.bias[llllIlIIllIIIIl] = cK968.K[12] ^ 1055413694;
        }
    }

    public void alterneigh(int llllIIllIlIIlIl, int llllIIllIlIIlII, int llllIIllIlIIIll, int llllIIllIlIIIlI, int llllIIllIlIIIIl) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i3 = llllIIllIlIIlII - llllIIllIlIIlIl;
        int llllIIllIlIIIII = i3;
        if (i3 < ((cK968.K[11] + 249) ^ 885) - 790947336) {
            llllIIllIlIIIII = cK968.K[4] ^ (-903688167);
        }
        int i4 = llllIIllIlIIlII + llllIIllIlIIlIl;
        int llllIIllIIlllll = i4;
        if (i4 > ((cK968.K[4] + 520) ^ 94) - 903688368) {
            llllIIllIIlllll = cK968.K[14] - 586648684;
        }
        int llllIIllIlIIlIl2 = llllIIllIlIIlII + (cK968.K[5] - 1168746790);
        int llllIIllIlIIlII2 = llllIIllIlIIlII - 1;
        int llllIIllIIllllI = cK968.K[4] - 903688165;
        do {
            if (llllIIllIlIIlIl2 >= llllIIllIIlllll && llllIIllIlIIlII2 <= llllIIllIlIIIII) {
                return;
            }
            int i5 = llllIIllIIllllI;
            llllIIllIIllllI++;
            int i6 = this.radpower[i5];
            if (llllIIllIlIIlIl2 < llllIIllIIlllll) {
                int i7 = llllIIllIlIIlIl2;
                llllIIllIlIIlIl2++;
                int[] iArr = this.network[i7];
                try {
                    int i8 = cK968.K[7] ^ 249687421;
                    iArr[i8] = iArr[i8] - ((i6 * (iArr[((cK968.K[12] ^ 401) + 864) ^ 1055414159] - llllIIllIlIIIll)) / (((cK968.K[6] + 244) ^ 242) - 367859770));
                    int i9 = ((cK968.K[6] + 388) ^ 247) - 368122286;
                    iArr[i9] = iArr[i9] - ((i6 * (iArr[(-1518186690) + cK968.K[9]] - llllIIllIlIIIlI)) / (cK968.K[3] ^ 955100737));
                    int i10 = cK968.K[13] - 570463773;
                    iArr[i10] = iArr[i10] - ((i6 * (iArr[((cK968.K[2] + 714) ^ 165) - 1318589269] - llllIIllIlIIIIl)) / (cK968.K[12] ^ 1055675838));
                    int i11 = cK968.K[1];
                    if (((i11 * (i11 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Exception e) {
                }
            }
            if (llllIIllIlIIlII2 > llllIIllIlIIIII) {
                int i12 = llllIIllIlIIlII2;
                llllIIllIlIIlII2--;
                int[] iArr2 = this.network[i12];
                try {
                    int i13 = cK968.K[9] - 1518186691;
                    iArr2[i13] = iArr2[i13] - ((i6 * (iArr2[((cK968.K[9] ^ 808) + 936) ^ 1518188435] - llllIIllIlIIIll)) / (((cK968.K[0] + 194) ^ 441) - 1240493413));
                    int i14 = (-570463774) + cK968.K[13];
                    iArr2[i14] = iArr2[i14] - ((i6 * (iArr2[cK968.K[6] ^ 368121813] - llllIIllIlIIIlI)) / (((cK968.K[15] ^ 262) + 4) ^ 503467575));
                    int i15 = ((cK968.K[7] ^ 553) + 602) ^ 249688492;
                    iArr2[i15] = iArr2[i15] - ((i6 * (iArr2[((cK968.K[15] ^ 799) + 720) ^ 503729912] - llllIIllIlIIIIl)) / (((cK968.K[10] ^ 391) + 502) ^ 221634237));
                    int i16 = cK968.K[1];
                    if (((i16 * (i16 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Exception e2) {
                }
            }
            i = cK968.K[1];
        } while (((i * (i + 1)) & 1) == 0);
        throw null;
    }

    public void altersingle(int llllIIllIIIlIII, int llllIIllIIIIlll, int llllIIllIIIIllI, int llllIIllIIIIlIl, int llllIIllIIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int[] llllIIllIIIIIlI = this.network[llllIIllIIIIlll];
        int i2 = ((cK968.K[11] + 249) ^ 885) - 790947335;
        llllIIllIIIIIlI[i2] = llllIIllIIIIIlI[i2] - ((llllIIllIIIlIII * (llllIIllIIIIIlI[cK968.K[4] ^ 903688166] - llllIIllIIIIllI)) / (((cK968.K[4] + 520) ^ 94) - 903687600));
        int i3 = cK968.K[14] - 586648939;
        llllIIllIIIIIlI[i3] = llllIIllIIIIIlI[i3] - ((llllIIllIIIlIII * (llllIIllIIIIIlI[cK968.K[5] - 1168746790] - llllIIllIIIIlIl)) / (cK968.K[4] - 903687142));
        int i4 = cK968.K[7] ^ 249687423;
        llllIIllIIIIIlI[i4] = llllIIllIIIIIlI[i4] - ((llllIIllIIIlIII * (llllIIllIIIIIlI[((cK968.K[12] ^ 401) + 864) ^ 1055414157] - llllIIllIIIIlII)) / (((cK968.K[6] + 244) ^ 242) - 368120890));
    }

    public void learn() {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.lengthcount < ((cK968.K[11] + 249) ^ 885) - 790945826) {
            this.samplefac = cK968.K[4] ^ 903688167;
        }
        this.alphadec = (((cK968.K[4] + 520) ^ 94) - 903688594) + ((this.samplefac - (cK968.K[14] - 586648939)) / (cK968.K[5] - 1168746788));
        byte[] llllIlIIIIIlIll = this.thepicture;
        int llllIIllllllIlI = cK968.K[4] - 903688166;
        int i3 = this.lengthcount;
        int llllIlIIIIIIllI = this.lengthcount / ((cK968.K[7] ^ 249687422) * this.samplefac);
        int llllIlIIIIIIlIl = llllIlIIIIIIllI / (((cK968.K[12] ^ 401) + 864) ^ 1055414251);
        int llllIlIIIIIIIll = ((cK968.K[6] + 244) ^ 242) - 368120890;
        int llllIlIIIIIIIIl = ((cK968.K[6] + 388) ^ 247) - 368120239;
        int llllIIlllllllll = (-1518186659) + cK968.K[9];
        int llllIIllllllllI = cK968.K[3] ^ 954838593;
        while (llllIIllllllllI < cK968.K[13] - 570463743) {
            this.radpower[llllIIllllllllI] = (((cK968.K[2] + 714) ^ 165) - 1318588247) * ((((cK968.K[12] ^ 1055412670) - (llllIIllllllllI * llllIIllllllllI)) << (cK968.K[9] - 1518186683)) / (((cK968.K[9] ^ 808) + 936) ^ 1518187411));
            llllIIllllllllI++;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.lengthcount < ((cK968.K[0] + 194) ^ 441) - 1240754048) {
            i = (-570463772) + cK968.K[13];
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (this.lengthcount % (cK968.K[6] ^ 368121383) != 0) {
            i = ((cK968.K[15] ^ 262) + 4) ^ 503729134;
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (this.lengthcount % (((cK968.K[7] ^ 553) + 602) ^ 249688133) != 0) {
            i = ((cK968.K[15] ^ 799) + 720) ^ 503728955;
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (this.lengthcount % (((cK968.K[10] ^ 391) + 502) ^ 221372250) != 0) {
            i = ((cK968.K[5] ^ 574) + 734) ^ 1168746562;
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i = cK968.K[7] ^ 249686168;
        }
        int llllIIllllllllI2 = ((cK968.K[7] + 201) ^ 595) - 249687061;
        while (llllIIllllllllI2 < llllIlIIIIIIllI) {
            int llllIlIIIIlIIlI = (llllIlIIIIIlIll[llllIIllllllIlI] & (cK968.K[13] - 570463520)) << (((cK968.K[2] + 110) ^ 745) - 1318589307);
            int i9 = (llllIlIIIIIlIll[llllIIllllllIlI + (((cK968.K[7] ^ 748) + 697) ^ 249688651)] & (cK968.K[3] ^ 954838718)) << (((cK968.K[2] + 230) ^ 977) - 1318588891);
            int i10 = (llllIlIIIIIlIll[llllIIllllllIlI + (((cK968.K[7] + 871) ^ 141) - 249688167)] & (((cK968.K[10] ^ 984) + 912) ^ 221373143)) << ((-1168746787) + cK968.K[5]);
            int llllIlIIIIIlllI = contest(llllIlIIIIlIIlI, i9, i10);
            altersingle(llllIlIIIIIIIll, llllIlIIIIIlllI, llllIlIIIIlIIlI, i9, i10);
            if (llllIIlllllllll != 0) {
                alterneigh(llllIIlllllllll, llllIlIIIIIlllI, llllIlIIIIlIIlI, i9, i10);
            }
            int i11 = llllIIllllllIlI + i;
            llllIIllllllIlI = i11;
            if (i11 >= i3) {
                llllIIllllllIlI -= this.lengthcount;
            }
            llllIIllllllllI2++;
            if (llllIlIIIIIIlIl == 0) {
                llllIlIIIIIIlIl = cK968.K[9] - 1518186690;
            }
            if (llllIIllllllllI2 % llllIlIIIIIIlIl == 0) {
                llllIlIIIIIIIll -= llllIlIIIIIIIll / this.alphadec;
                int i12 = llllIlIIIIIIIIl - (llllIlIIIIIIIIl / (((cK968.K[5] ^ 598) + 452) ^ 1168747819));
                llllIlIIIIIIIIl = i12;
                int i13 = i12 >> (cK968.K[12] ^ 1055413688);
                llllIIlllllllll = i13;
                if (i13 <= (cK968.K[9] ^ 1518186690)) {
                    llllIIlllllllll = ((cK968.K[5] ^ 247) + 229) ^ 1168747189;
                }
                int llllIlIIIIIlllI2 = ((cK968.K[14] + 653) ^ 333) - 586649268;
                while (llllIlIIIIIlllI2 < llllIIlllllllll) {
                    this.radpower[llllIlIIIIIlllI2] = llllIlIIIIIIIll * ((((llllIIlllllllll * llllIIlllllllll) - (llllIlIIIIIlllI2 * llllIlIIIIIlllI2)) << (((cK968.K[12] + 434) ^ 403) - 1055413979)) / (llllIIlllllllll * llllIIlllllllll));
                    llllIlIIIIIlllI2++;
                    int i14 = cK968.K[1];
                    if (((i14 * (i14 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int i15 = cK968.K[1];
                if (((i15 * (i15 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }
}
