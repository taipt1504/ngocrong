package javax.microedition.lcdui.game;

import emu.cK968;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/game/Sprite.class */
public class Sprite extends Layer {
    public /* synthetic */ int collWidth;
    public /* synthetic */ int frame;
    public /* synthetic */ Image img;
    public /* synthetic */ int collHeight;
    public /* synthetic */ int collX;
    public /* synthetic */ int collY;
    public /* synthetic */ int refY;
    public /* synthetic */ int[] sequence;
    public /* synthetic */ int[] rgbDataAux;
    public /* synthetic */ int transform;
    public /* synthetic */ int rows;
    public /* synthetic */ int refX;
    public /* synthetic */ int[] rgbData;
    public /* synthetic */ int cols;
    public static final /* synthetic */ int TRANS_ROT90 = 5;
    public static final /* synthetic */ int TRANS_MIRROR = 2;
    public static final /* synthetic */ int TRANS_MIRROR_ROT180 = 1;
    public static final /* synthetic */ int TRANS_ROT180 = 3;
    public static final /* synthetic */ int TRANS_ROT270 = 6;
    public static final /* synthetic */ int TRANS_MIRROR_ROT90 = 7;
    public static final /* synthetic */ int TRANS_NONE = 0;
    public static final /* synthetic */ int TRANS_MIRROR_ROT270 = 4;

    public int getRawFrameCount() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.cols * this.rows;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getFrameSequenceLength() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.sequence != null) {
            return this.sequence.length;
        }
        int i2 = this.rows * this.cols;
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return i2;
    }

    public int getRefPixelY() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getY() + this.refY;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    public final boolean collidesWith(Image lIlIllIIIIllllI, int lIlIllIIIIlllIl, int lIlIllIIIIlllII, boolean lIlIllIIIIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlIllIIIIllllI == null) {
            throw new IllegalArgumentException();
        }
        if (!isVisible()) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        if (!lIlIllIIIIlIllI) {
            return collidesWith(lIlIllIIIIllllI, lIlIllIIIIlllIl, lIlIllIIIIlllII);
        }
        boolean zCollidesWithPixelLevel = collidesWithPixelLevel(lIlIllIIIIllllI, lIlIllIIIIlllIl, lIlIllIIIIlllII);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return zCollidesWithPixelLevel;
    }

    public void setTransform(int lIlIlIlIlIIlIIl) {
        int lIlIlIlIlIIllII;
        int lIlIlIlIlIIlIll;
        int lIlIlIlIlIIllIl;
        int lIlIlIlIlIIllll;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.transform != lIlIlIlIlIIlIIl) {
            int width = getWidth();
            int height = getHeight();
            int lIlIlIlIlIIllIl2 = this.transform;
            switch (lIlIlIlIlIIlIIl) {
                case 0:
                    lIlIlIlIlIIllII = this.refX;
                    lIlIlIlIlIIlIll = this.refY;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 1:
                    lIlIlIlIlIIllII = width - this.refX;
                    lIlIlIlIlIIlIll = height - this.refY;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 2:
                    lIlIlIlIlIIllII = width - this.refX;
                    lIlIlIlIlIIlIll = this.refY;
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 3:
                    lIlIlIlIlIIllII = this.refX;
                    lIlIlIlIlIIlIll = height - this.refY;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 4:
                    lIlIlIlIlIIllII = height - this.refY;
                    lIlIlIlIlIIlIll = this.refX;
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 5:
                    lIlIlIlIlIIllII = height - this.refY;
                    lIlIlIlIlIIlIll = width - this.refX;
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 6:
                    lIlIlIlIlIIllII = this.refY;
                    lIlIlIlIlIIlIll = this.refX;
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 7:
                    lIlIlIlIlIIllII = this.refY;
                    lIlIlIlIlIIlIll = width - this.refX;
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
            switch (lIlIlIlIlIIllIl2) {
                case 0:
                    lIlIlIlIlIIllIl = this.refX;
                    lIlIlIlIlIIllll = this.refY;
                    int i10 = cK968.K[1];
                    if (((i10 * (i10 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 1:
                    lIlIlIlIlIIllIl = width - this.refX;
                    lIlIlIlIlIIllll = height - this.refY;
                    int i11 = cK968.K[1];
                    if (((i11 * (i11 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 2:
                    lIlIlIlIlIIllIl = width - this.refX;
                    lIlIlIlIlIIllll = this.refY;
                    int i12 = cK968.K[1];
                    if (((i12 * (i12 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 3:
                    lIlIlIlIlIIllIl = this.refX;
                    lIlIlIlIlIIllll = height - this.refY;
                    int i13 = cK968.K[1];
                    if (((i13 * (i13 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 4:
                    lIlIlIlIlIIllIl = height - this.refY;
                    lIlIlIlIlIIllll = this.refX;
                    int i14 = cK968.K[1];
                    if (((i14 * (i14 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 5:
                    lIlIlIlIlIIllIl = height - this.refY;
                    lIlIlIlIlIIllll = width - this.refX;
                    int i15 = cK968.K[1];
                    if (((i15 * (i15 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 6:
                    lIlIlIlIlIIllIl = this.refY;
                    lIlIlIlIlIIllll = this.refX;
                    int i16 = cK968.K[1];
                    if (((i16 * (i16 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 7:
                    lIlIlIlIlIIllIl = this.refY;
                    lIlIlIlIlIIllll = width - this.refX;
                    int i17 = cK968.K[1];
                    if (((i17 * (i17 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                default:
                    return;
            }
            move(lIlIlIlIlIIllIl - lIlIlIlIlIIllII, lIlIlIlIlIIllll - lIlIlIlIlIIlIll);
            this.transform = lIlIlIlIlIIlIIl;
        }
    }

    public void defineReferencePixel(int lIlIlIlllllllll, int lIlIlIllllllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.refX = lIlIlIlllllllll;
            this.refY = lIlIlIllllllllI;
        }
    }

    public final int getFrame() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.frame;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setRefPixelPosition(int lIlIlIllllIIlIl, int lIlIlIllllIIlII) {
        int lIlIlIllllIIIIl;
        int lIlIlIllllIIIll;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int width = getWidth();
        int height = getHeight();
        switch (this.transform) {
            case 0:
                lIlIlIllllIIIIl = this.refX;
                lIlIlIllllIIIll = this.refY;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 1:
                lIlIlIllllIIIIl = width - this.refX;
                lIlIlIllllIIIll = height - this.refY;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 2:
                lIlIlIllllIIIIl = width - this.refX;
                lIlIlIllllIIIll = this.refY;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 3:
                lIlIlIllllIIIIl = this.refX;
                lIlIlIllllIIIll = height - this.refY;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 4:
                lIlIlIllllIIIIl = height - this.refY;
                lIlIlIllllIIIll = this.refX;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 5:
                lIlIlIllllIIIIl = height - this.refY;
                lIlIlIllllIIIll = width - this.refX;
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 6:
                lIlIlIllllIIIIl = this.refY;
                lIlIlIllllIIIll = this.refX;
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 7:
                lIlIlIllllIIIIl = this.refY;
                lIlIlIllllIIIll = width - this.refX;
                int i9 = cK968.K[1];
                if (((i9 * (i9 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            default:
                return;
        }
        setPosition(lIlIlIllllIIlIl - lIlIlIllllIIIIl, lIlIlIllllIIlII - lIlIlIllllIIIll);
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    public Sprite(Image lIlIllIIIllIIIl, int lIlIllIIIllIIII, int lIlIllIIIlIllll) {
        super(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166, lIlIllIIIllIIII, lIlIllIIIlIllll, ((cK968.K[4] + 520) ^ 94) - 903688623);
        if (lIlIllIIIllIIIl.getWidth() % lIlIllIIIllIIII != 0 || lIlIllIIIllIIIl.getHeight() % lIlIllIIIlIllll != 0) {
            throw new IllegalArgumentException();
        }
        this.img = lIlIllIIIllIIIl;
        this.cols = lIlIllIIIllIIIl.getWidth() / lIlIllIIIllIIII;
        this.rows = lIlIllIIIllIIIl.getHeight() / lIlIllIIIlIllll;
        int i = cK968.K[14] - 586648940;
        this.collY = i;
        this.collX = i;
        this.collWidth = lIlIllIIIllIIII;
        this.collHeight = lIlIllIIIlIllll;
    }

    public Sprite(Sprite lIlIllIIIlIIlll) {
        super(lIlIllIIIlIIlll.getX(), lIlIllIIIlIIlll.getY(), lIlIllIIIlIIlll.getWidth(), lIlIllIIIlIIlll.getHeight(), lIlIllIIIlIIlll.isVisible());
        this.frame = lIlIllIIIlIIlll.frame;
        this.sequence = lIlIllIIIlIIlll.sequence;
        this.refX = lIlIllIIIlIIlll.refX;
        this.refY = lIlIllIIIlIIlll.refY;
        this.cols = lIlIllIIIlIIlll.cols;
        this.rows = lIlIllIIIlIIlll.rows;
        this.transform = lIlIllIIIlIIlll.transform;
        this.img = lIlIllIIIlIIlll.img;
        this.collX = lIlIllIIIlIIlll.collX;
        this.collY = lIlIllIIIlIIlll.collY;
        this.collWidth = lIlIllIIIlIIlll.collWidth;
        this.collHeight = lIlIllIIIlIIlll.collHeight;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    public final boolean collidesWith(Sprite lIlIllIIIIIlIII, boolean lIlIllIIIIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlIllIIIIIlIII == null) {
            throw new NullPointerException();
        }
        if (!lIlIllIIIIIlIII.isVisible() || !isVisible()) {
            return cK968.K[5] - 1168746791;
        }
        if (!lIlIllIIIIIIlll) {
            return collidesWith(lIlIllIIIIIlIII, ((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648940);
        }
        boolean zCollidesWithPixelLevel = collidesWithPixelLevel(lIlIllIIIIIlIII, ((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return zCollidesWithPixelLevel;
    }

    public void setImage(Image lIlIlIllIIIlIlI, int lIlIlIllIIIlIIl, int lIlIlIllIIIIlII) {
        int lIlIlIllIIlIIIl;
        int lIlIlIllIIIlIIl2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            int lIlIlIllIIIllll = getWidth();
            int height = getHeight();
            int lIlIlIllIIIllIl = lIlIlIllIIIlIlI.getWidth();
            int height2 = lIlIlIllIIIlIlI.getHeight();
            setSize(lIlIlIllIIIlIIl, lIlIlIllIIIIlII);
            if (lIlIlIllIIIlIlI.getWidth() % lIlIlIllIIIlIIl != 0 || lIlIlIllIIIlIlI.getHeight() % lIlIlIllIIIIlII != 0) {
                throw new IllegalArgumentException();
            }
            this.img = lIlIlIllIIIlIlI;
            int lIlIlIllIIlIIII = this.cols * this.rows;
            this.cols = lIlIlIllIIIlIlI.getWidth() / lIlIlIllIIIlIIl;
            this.rows = lIlIlIllIIIlIlI.getHeight() / lIlIlIllIIIIlII;
            if (this.rows * this.cols < lIlIlIllIIlIIII) {
                this.sequence = null;
                this.frame = ((cK968.K[11] + 249) ^ 885) - 790947335;
            }
            if (lIlIlIllIIIlIIl != getWidth() || lIlIlIllIIIIlII != getHeight()) {
                defineCollisionRectangle(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688624, lIlIlIllIIIlIIl, lIlIlIllIIIIlII);
                this.rgbDataAux = null;
                this.rgbData = null;
                if (this.transform != 0) {
                    switch (this.transform) {
                        case 1:
                            lIlIlIllIIlIIIl = lIlIlIllIIIllIl - lIlIlIllIIIllll;
                            lIlIlIllIIIlIIl2 = height2 - height;
                            int i2 = cK968.K[1];
                            if (((i2 * (i2 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 2:
                            lIlIlIllIIlIIIl = lIlIlIllIIIllIl - lIlIlIllIIIllll;
                            lIlIlIllIIIlIIl2 = cK968.K[14] - 586648940;
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 3:
                            lIlIlIllIIlIIIl = cK968.K[5] - 1168746791;
                            lIlIlIllIIIlIIl2 = height2 - height;
                            int i4 = cK968.K[1];
                            if (((i4 * (i4 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 4:
                            lIlIlIllIIlIIIl = height2 - height;
                            lIlIlIllIIIlIIl2 = cK968.K[4] - 903688166;
                            int i5 = cK968.K[1];
                            if (((i5 * (i5 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 5:
                            lIlIlIllIIlIIIl = height2 - height;
                            lIlIlIllIIIlIIl2 = lIlIlIllIIIllIl - lIlIlIllIIIllll;
                            int i6 = cK968.K[1];
                            if (((i6 * (i6 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 6:
                            lIlIlIllIIlIIIl = cK968.K[7] ^ 249687421;
                            lIlIlIllIIIlIIl2 = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
                            int i7 = cK968.K[1];
                            if (((i7 * (i7 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        case 7:
                            lIlIlIllIIlIIIl = ((cK968.K[6] + 244) ^ 242) - 368121914;
                            lIlIlIllIIIlIIl2 = lIlIlIllIIIllIl - lIlIlIllIIIllll;
                            int i8 = cK968.K[1];
                            if (((i8 * (i8 + 1)) & 1) != 0) {
                                throw null;
                            }
                            break;
                        default:
                            return;
                    }
                    move(lIlIlIllIIlIIIl, lIlIlIllIIIlIIl2);
                }
            }
            int i9 = cK968.K[1];
            if (((i9 * (i9 + 1)) & 1) != 0) {
                throw null;
            }
            int i10 = cK968.K[1];
            if (((i10 * (i10 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public void nextFrame() {
        int length;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = this.frame;
        if (this.sequence == null) {
            length = this.rows * this.cols;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            length = this.sequence.length;
        }
        if (i2 != length - (((cK968.K[11] + 249) ^ 885) - 790947334)) {
            this.frame += ((cK968.K[4] + 520) ^ 94) - 903688623;
            return;
        }
        this.frame = cK968.K[4] ^ 903688166;
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void prevFrame() {
        int length;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.frame != 0) {
            this.frame -= cK968.K[4] ^ 903688167;
            return;
        }
        if (this.sequence == null) {
            length = this.rows * this.cols;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            length = this.sequence.length;
        }
        this.frame = length - (((cK968.K[11] + 249) ^ 885) - 790947334);
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void setFrameSequence(int[] lIlIlIlllIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlIlIlllIIIIII == null) {
            this.sequence = null;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        int i3 = (this.rows * this.cols) - (((cK968.K[11] + 249) ^ 885) - 790947334);
        int lIlIlIlllIIIIlI = lIlIlIlllIIIIII.length;
        if (lIlIlIlllIIIIlI == 0) {
            throw new IllegalArgumentException();
        }
        int lIlIlIlllIIIlII = cK968.K[4] ^ 903688166;
        while (lIlIlIlllIIIlII < lIlIlIlllIIIIlI) {
            int lIlIlIlllIIIlIl = lIlIlIlllIIIIII[lIlIlIlllIIIlII];
            if (lIlIlIlllIIIlIl > i3 || lIlIlIlllIIIlIl < 0) {
                throw new ArrayIndexOutOfBoundsException();
            }
            lIlIlIlllIIIlII++;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        this.sequence = lIlIlIlllIIIIII;
        this.frame = ((cK968.K[4] + 520) ^ 94) - 903688624;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [boolean, int] */
    public final boolean collidesWith(TiledLayer lIlIllIIIIlIIIl, boolean lIlIllIIIIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlIllIIIIlIIIl == null) {
            throw new NullPointerException();
        }
        if (!isVisible()) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        if (!lIlIllIIIIlIIIl.isVisible() || !isVisible()) {
            return cK968.K[4] - 903688166;
        }
        if (!lIlIllIIIIlIIII) {
            return collidesWith(lIlIllIIIIlIIIl, cK968.K[14] - 586648940, cK968.K[5] - 1168746791);
        }
        boolean zCollidesWithPixelLevel = collidesWithPixelLevel(lIlIllIIIIlIIIl, cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688624);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return zCollidesWithPixelLevel;
    }

    public void defineCollisionRectangle(int lIlIlIlllIlIlII, int lIlIlIlllIlIIll, int lIlIlIlllIIllIl, int lIlIlIlllIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlIlIlllIIllIl < 0 || lIlIlIlllIlIIIl < 0) {
            throw new IllegalArgumentException();
        }
        this.collX = lIlIlIlllIlIlII;
        this.collY = lIlIlIlllIlIIll;
        this.collWidth = lIlIlIlllIIllIl;
        this.collHeight = lIlIlIlllIlIIIl;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.game.Layer
    public final void paint(Graphics lIlIlIlIlllIIII) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (isVisible()) {
            if (this.sequence == null) {
                i = this.frame;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i = this.sequence[this.frame];
            }
            int lIlIlIlIlllIlIl = i;
            int lIlIlIlIlllIlII = getWidth();
            int lIlIlIlIlllIIll = getHeight();
            int lIlIlIlIlllIIlI = lIlIlIlIlllIlII * (lIlIlIlIlllIlIl % this.cols);
            lIlIlIlIlllIIII.drawRegion(this.img, lIlIlIlIlllIIlI, lIlIlIlIlllIIll * (lIlIlIlIlllIlIl / this.cols), lIlIlIlIlllIlII, lIlIlIlIlllIIll, this.transform, getX(), getY(), ((cK968.K[11] + 249) ^ 885) - 790947315);
        }
    }

    public Sprite(Image lIlIllIIIlllIIl) {
        this(lIlIllIIIlllIIl, lIlIllIIIlllIIl.getWidth(), lIlIllIIIlllIIl.getHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v85, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v98, types: [boolean, int] */
    public synchronized boolean collidesWith(Object lIlIlIlIIIIIlIl, int lIlIlIlIIIIIlII, int lIlIlIlIIIIIIll) {
        int lIlIlIIlllllIlI;
        int i;
        int lIlIlIIlllllIII;
        int lIlIlIIlllllIIl;
        int i2;
        int lIlIlIIllllIlll;
        int i3;
        int i4;
        int lIlIlIlIIIlIIll;
        int lIlIlIlIIIlIIlI;
        int lIlIlIlIIIlIIIl;
        int lIlIlIlIIIlIIII;
        int i5 = cK968.K[0];
        if (((i5 * (i5 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlIlIlIIIIIIlI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int lIlIlIlIIIIIIIl = cK968.K[4] ^ 903688166;
        int lIlIlIlIIIIIIII = ((cK968.K[4] + 520) ^ 94) - 903688624;
        int lIlIlIIllllllll = cK968.K[14] - 586648940;
        int lIlIlIIlllllllI = cK968.K[5] - 1168746791;
        int lIlIlIIllllllIl = cK968.K[4] - 903688166;
        Sprite lIlIlIIllllllII = this;
        int i6 = cK968.K[7] ^ 249687420;
        while (i6 != 0) {
            int lIlIlIlIIIIllll = lIlIlIIllllllII.collX;
            int i7 = lIlIlIIllllllII.collY;
            int lIlIlIlIIIIlllI = lIlIlIIllllllII.collWidth;
            int lIlIlIIlllIIIll = lIlIlIIllllllII.collHeight;
            if (lIlIlIlIIIIlllI == 0 || lIlIlIIlllIIIll == 0) {
                return ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
            }
            switch (lIlIlIIllllllII.transform) {
                case 0:
                    lIlIlIlIIIlIIll = lIlIlIIllllllII.getX() + lIlIlIlIIIIllll;
                    lIlIlIlIIIlIIlI = i7 + lIlIlIIllllllII.getY();
                    lIlIlIlIIIlIIIl = lIlIlIlIIIIlllI;
                    lIlIlIlIIIlIIII = lIlIlIIlllIIIll;
                    int i8 = cK968.K[1];
                    if (((i8 * (i8 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 1:
                    lIlIlIlIIIlIIll = lIlIlIIllllllII.getX() + lIlIlIlIIIIllll;
                    lIlIlIlIIIlIIlI = (lIlIlIIllllllII.getY() + ((lIlIlIIllllllII.getHeight() - i7) - (((cK968.K[6] + 244) ^ 242) - 368121913))) - lIlIlIIlllIIIll;
                    lIlIlIlIIIlIIIl = lIlIlIlIIIIlllI;
                    lIlIlIlIIIlIIII = lIlIlIIlllIIIll;
                    int i9 = cK968.K[1];
                    if (((i9 * (i9 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 2:
                    lIlIlIlIIIlIIll = (lIlIlIIllllllII.getX() + ((lIlIlIIllllllII.getWidth() - lIlIlIlIIIIllll) - (((cK968.K[6] + 388) ^ 247) - 368122286))) - lIlIlIlIIIIlllI;
                    lIlIlIlIIIlIIlI = i7 + lIlIlIIllllllII.getY();
                    lIlIlIlIIIlIIIl = lIlIlIlIIIIlllI;
                    lIlIlIlIIIlIIII = lIlIlIIlllIIIll;
                    int i10 = cK968.K[1];
                    if (((i10 * (i10 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 3:
                    lIlIlIlIIIlIIll = (lIlIlIIllllllII.getX() + ((lIlIlIIllllllII.getWidth() - lIlIlIlIIIIllll) - ((-1518186690) + cK968.K[9]))) - lIlIlIlIIIIlllI;
                    lIlIlIlIIIlIIlI = (lIlIlIIllllllII.getY() + ((lIlIlIIllllllII.getHeight() - i7) - (cK968.K[3] ^ 954838592))) - lIlIlIIlllIIIll;
                    lIlIlIlIIIlIIIl = lIlIlIlIIIIlllI;
                    lIlIlIlIIIlIIII = lIlIlIIlllIIIll;
                    int i11 = cK968.K[1];
                    if (((i11 * (i11 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 4:
                    lIlIlIlIIIlIIll = lIlIlIIllllllII.getX() + i7;
                    lIlIlIlIIIlIIlI = lIlIlIIllllllII.getY() + lIlIlIlIIIIllll;
                    lIlIlIlIIIlIIIl = lIlIlIIlllIIIll;
                    lIlIlIlIIIlIIII = lIlIlIlIIIIlllI;
                    int i12 = cK968.K[1];
                    if (((i12 * (i12 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 5:
                    lIlIlIlIIIlIIll = (lIlIlIIllllllII.getX() + ((lIlIlIIllllllII.getHeight() - i7) - (cK968.K[13] - 570463774))) - lIlIlIIlllIIIll;
                    lIlIlIlIIIlIIlI = lIlIlIIllllllII.getY() + lIlIlIlIIIIllll;
                    lIlIlIlIIIlIIIl = lIlIlIIlllIIIll;
                    lIlIlIlIIIlIIII = lIlIlIlIIIIlllI;
                    int i13 = cK968.K[1];
                    if (((i13 * (i13 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 6:
                    lIlIlIlIIIlIIll = lIlIlIIllllllII.getX() + i7;
                    lIlIlIlIIIlIIlI = (lIlIlIIllllllII.getY() + ((lIlIlIIllllllII.getWidth() - lIlIlIlIIIIllll) - (((cK968.K[2] + 714) ^ 165) - 1318589270))) - lIlIlIlIIIIlllI;
                    lIlIlIlIIIlIIIl = lIlIlIIlllIIIll;
                    lIlIlIlIIIlIIII = lIlIlIlIIIIlllI;
                    int i14 = cK968.K[1];
                    if (((i14 * (i14 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 7:
                    lIlIlIlIIIlIIll = (lIlIlIIllllllII.getX() + ((lIlIlIIllllllII.getHeight() - i7) - (cK968.K[12] ^ 1055413695))) - lIlIlIIlllIIIll;
                    lIlIlIlIIIlIIlI = (lIlIlIIllllllII.getY() + ((lIlIlIIllllllII.getWidth() - lIlIlIlIIIIllll) - (cK968.K[9] - 1518186690))) - lIlIlIlIIIIlllI;
                    lIlIlIlIIIlIIIl = lIlIlIIlllIIIll;
                    lIlIlIlIIIlIIII = lIlIlIlIIIIlllI;
                    int i15 = cK968.K[1];
                    if (((i15 * (i15 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                default:
                    return ((cK968.K[9] ^ 808) + 936) ^ 1518188435;
            }
            if (lIlIlIlIIIIIlIl != lIlIlIIllllllII) {
                lIlIlIlIIIIIIlI = lIlIlIlIIIlIIll;
                lIlIlIlIIIIIIIl = lIlIlIlIIIlIIlI;
                lIlIlIlIIIIIIII = lIlIlIlIIIlIIIl;
                lIlIlIIllllllll = lIlIlIlIIIlIIII;
                if (lIlIlIlIIIIIlIl instanceof Sprite) {
                    lIlIlIIllllllII = (Sprite) lIlIlIlIIIIIlIl;
                    int i16 = cK968.K[1];
                    if (((i16 * (i16 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (lIlIlIlIIIIIlIl instanceof TiledLayer) {
                    i6 = ((cK968.K[0] + 194) ^ 441) - 1240755557;
                    TiledLayer tiledLayer = (TiledLayer) lIlIlIlIIIIIlIl;
                    lIlIlIlIIIIIlII = tiledLayer.getX();
                    lIlIlIlIIIIIIll = tiledLayer.getY();
                    lIlIlIIlllllllI = tiledLayer.getWidth();
                    lIlIlIIllllllIl = tiledLayer.getHeight();
                    int i17 = cK968.K[1];
                    if (((i17 * (i17 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    i6 = (-570463775) + cK968.K[13];
                    Image image = (Image) lIlIlIlIIIIIlIl;
                    lIlIlIIlllllllI = image.getWidth();
                    lIlIlIIllllllIl = image.getHeight();
                    int i18 = cK968.K[1];
                    if (((i18 * (i18 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            } else {
                i6 = cK968.K[6] ^ 368121812;
                lIlIlIlIIIIIlII = lIlIlIlIIIlIIll;
                lIlIlIlIIIIIIll = lIlIlIlIIIlIIlI;
                lIlIlIIlllllllI = lIlIlIlIIIlIIIl;
                lIlIlIIllllllIl = lIlIlIlIIIlIIII;
            }
            int i19 = cK968.K[1];
            if (((i19 * (i19 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (lIlIlIlIIIIIIlI > lIlIlIlIIIIIlII && lIlIlIlIIIIIIlI >= lIlIlIlIIIIIlII + lIlIlIIlllllllI) {
            return ((cK968.K[15] ^ 262) + 4) ^ 503729719;
        }
        if (lIlIlIlIIIIIIlI < lIlIlIlIIIIIlII && lIlIlIlIIIIIIlI + lIlIlIlIIIIIIII <= lIlIlIlIIIIIlII) {
            return ((cK968.K[7] ^ 553) + 602) ^ 249688494;
        }
        if (lIlIlIlIIIIIIIl > lIlIlIlIIIIIIll && lIlIlIlIIIIIIIl >= lIlIlIlIIIIIIll + lIlIlIIllllllIl) {
            return ((cK968.K[15] ^ 799) + 720) ^ 503729914;
        }
        if (lIlIlIlIIIIIIIl < lIlIlIlIIIIIIll && lIlIlIlIIIIIIIl + lIlIlIIllllllll <= lIlIlIlIIIIIIll) {
            return ((cK968.K[10] ^ 391) + 502) ^ 221372093;
        }
        if (!(lIlIlIlIIIIIlIl instanceof TiledLayer)) {
            return ((cK968.K[5] ^ 574) + 734) ^ 1168748022;
        }
        TiledLayer tiledLayer2 = (TiledLayer) lIlIlIlIIIIIlIl;
        if (lIlIlIlIIIIIlII > lIlIlIlIIIIIIlI) {
            lIlIlIIlllllIlI = lIlIlIlIIIIIlII;
            if (lIlIlIlIIIIIlII + lIlIlIIlllllllI < lIlIlIlIIIIIIlI + lIlIlIlIIIIIIII) {
                i4 = lIlIlIlIIIIIlII + lIlIlIIlllllllI;
                int i20 = cK968.K[1];
                if (((i20 * (i20 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i4 = lIlIlIlIIIIIIlI + lIlIlIlIIIIIIII;
            }
            lIlIlIIlllllIII = i4 - lIlIlIlIIIIIlII;
            int i21 = cK968.K[1];
            if (((i21 * (i21 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIlIlIIlllllIlI = lIlIlIlIIIIIIlI;
            if (lIlIlIlIIIIIIlI + lIlIlIlIIIIIIII < lIlIlIlIIIIIlII + lIlIlIIlllllllI) {
                i = lIlIlIlIIIIIIlI + lIlIlIlIIIIIIII;
                int i22 = cK968.K[1];
                if (((i22 * (i22 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i = lIlIlIlIIIIIlII + lIlIlIIlllllllI;
            }
            lIlIlIIlllllIII = i - lIlIlIlIIIIIIlI;
        }
        if (lIlIlIlIIIIIIll > lIlIlIlIIIIIIIl) {
            lIlIlIIlllllIIl = lIlIlIlIIIIIIll;
            if (lIlIlIlIIIIIIll + lIlIlIIllllllIl < lIlIlIlIIIIIIIl + lIlIlIIllllllll) {
                i3 = lIlIlIlIIIIIIll + lIlIlIIllllllIl;
                int i23 = cK968.K[1];
                if (((i23 * (i23 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i3 = lIlIlIlIIIIIIIl + lIlIlIIllllllll;
            }
            lIlIlIIllllIlll = i3 - lIlIlIlIIIIIIll;
            int i24 = cK968.K[1];
            if (((i24 * (i24 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIlIlIIlllllIIl = lIlIlIlIIIIIIIl;
            if (lIlIlIlIIIIIIIl + lIlIlIIllllllll < lIlIlIlIIIIIIll + lIlIlIIllllllIl) {
                i2 = lIlIlIlIIIIIIIl + lIlIlIIllllllll;
                int i25 = cK968.K[1];
                if (((i25 * (i25 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i2 = lIlIlIlIIIIIIll + lIlIlIIllllllIl;
            }
            lIlIlIIllllIlll = i2 - lIlIlIlIIIIIIIl;
        }
        int cellWidth = tiledLayer2.getCellWidth();
        int lIlIlIIllllIlIl = tiledLayer2.getCellHeight();
        int lIlIlIIllllllIl2 = (lIlIlIIlllllIlI - lIlIlIlIIIIIlII) / cellWidth;
        int i26 = (lIlIlIIlllllIIl - lIlIlIlIIIIIIll) / lIlIlIIllllIlIl;
        int lIlIlIlIIIIIlII2 = (((lIlIlIIlllllIlI - lIlIlIlIIIIIlII) + lIlIlIIlllllIII) - (cK968.K[7] ^ 249687420)) / cellWidth;
        int i27 = (((lIlIlIIlllllIIl - lIlIlIlIIIIIIll) + lIlIlIIllllIlll) - (((cK968.K[7] + 201) ^ 595) - 249687060)) / lIlIlIIllllIlIl;
        int lIlIlIlIIIIIlll = i26;
        while (lIlIlIlIIIIIlll <= i27) {
            int lIlIlIlIIIIIIlI2 = lIlIlIIllllllIl2;
            while (lIlIlIlIIIIIIlI2 <= lIlIlIlIIIIIlII2) {
                int cell = tiledLayer2.getCell(lIlIlIlIIIIIIlI2, lIlIlIlIIIIIlll);
                int lIlIlIlIIIIIIIl2 = cell;
                if (cell < 0) {
                    lIlIlIlIIIIIIIl2 = tiledLayer2.getAnimatedTile(lIlIlIlIIIIIIIl2);
                }
                if (lIlIlIlIIIIIIIl2 != 0) {
                    return cK968.K[13] - 570463774;
                }
                lIlIlIlIIIIIIlI2++;
                int i28 = cK968.K[1];
                if (((i28 * (i28 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            lIlIlIlIIIIIlll++;
            int i29 = cK968.K[1];
            if (((i29 * (i29 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return ((cK968.K[2] + 110) ^ 745) - 1318589311;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v112, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v137, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v542, types: [boolean, int] */
    public synchronized boolean collidesWithPixelLevel(Object lIlIlIIIIllllII, int lIlIlIIIIlllIll, int lIlIlIIIIlllIlI) {
        int lIlIlIIIIllIIIl;
        int i;
        int lIlIlIIIIlIllll;
        int lIlIlIIIIllIIII;
        int i2;
        int lIlIlIIIIlIlllI;
        int i3;
        int lIlIlIIIlIIIlIl;
        int lIlIlIIIlIIIlII;
        int lIlIlIIIlIIIIll;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int width;
        int height;
        int lIlIlIIIllllIII;
        int lIlIlIIIlllIlll;
        int lIlIlIIIlllIllI;
        int lIlIlIIIlllIlIl;
        int i15 = cK968.K[0];
        if (((i15 * (i15 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlIlIIIIlIIlIl = ((cK968.K[11] + 249) ^ 885) - 790947334;
        Sprite lIlIlIIIIlllIII = this;
        int lIlIlIIIIllIlll = cK968.K[4] ^ 903688166;
        int lIlIlIIIIllIllI = ((cK968.K[4] + 520) ^ 94) - 903688624;
        int lIlIlIIIIlIIIIl = cK968.K[14] - 586648940;
        int lIlIlIIIIllIlII = cK968.K[5] - 1168746791;
        int lIlIlIIIIllIIll = cK968.K[4] - 903688166;
        int lIlIlIIIIllIIlI = cK968.K[7] ^ 249687421;
        while (lIlIlIIIIlIIlIl != 0) {
            if (lIlIlIIIIlllIII.collX >= lIlIlIIIIlllIII.getWidth() || lIlIlIIIIlllIII.collX + lIlIlIIIIlllIII.collWidth <= 0 || lIlIlIIIIlllIII.collY >= lIlIlIIIIlllIII.getHeight() || lIlIlIIIIlllIII.collY + lIlIlIIIIlllIII.collHeight <= 0) {
                return ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
            }
            if (lIlIlIIIIlllIII.collX >= 0) {
                i13 = lIlIlIIIIlllIII.collX;
                int i16 = cK968.K[1];
                if (((i16 * (i16 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i13 = ((cK968.K[6] + 244) ^ 242) - 368121914;
            }
            int lIlIlIIIlllllII = i13;
            if (lIlIlIIIIlllIII.collY >= 0) {
                i14 = lIlIlIIIIlllIII.collY;
                int i17 = cK968.K[1];
                if (((i17 * (i17 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i14 = ((cK968.K[6] + 388) ^ 247) - 368122287;
            }
            int lIlIlIIIllllIll = i14;
            if (lIlIlIIIIlllIII.collX + lIlIlIIIIlllIII.collWidth < lIlIlIIIIlllIII.getWidth()) {
                width = (lIlIlIIIIlllIII.collX + lIlIlIIIIlllIII.collWidth) - lIlIlIIIlllllII;
                int i18 = cK968.K[1];
                if (((i18 * (i18 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                width = lIlIlIIIIlllIII.getWidth() - lIlIlIIIlllllII;
            }
            int lIlIlIIIllllIlI = width;
            if (lIlIlIIIIlllIII.collY + lIlIlIIIIlllIII.collHeight < lIlIlIIIIlllIII.getHeight()) {
                height = (lIlIlIIIIlllIII.collY + lIlIlIIIIlllIII.collHeight) - lIlIlIIIllllIll;
                int i19 = cK968.K[1];
                if (((i19 * (i19 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                height = lIlIlIIIIlllIII.getHeight() - lIlIlIIIllllIll;
            }
            int lIlIlIIIllllIIl = height;
            switch (lIlIlIIIIlllIII.transform) {
                case 0:
                    lIlIlIIIllllIII = lIlIlIIIIlllIII.getX() + lIlIlIIIlllllII;
                    lIlIlIIIlllIlll = lIlIlIIIIlllIII.getY() + lIlIlIIIllllIll;
                    lIlIlIIIlllIllI = lIlIlIIIllllIlI;
                    lIlIlIIIlllIlIl = lIlIlIIIllllIIl;
                    int i20 = cK968.K[1];
                    if (((i20 * (i20 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 1:
                    lIlIlIIIllllIII = lIlIlIIIIlllIII.getX() + lIlIlIIIlllllII;
                    lIlIlIIIlllIlll = (lIlIlIIIIlllIII.getY() + ((lIlIlIIIIlllIII.getHeight() - lIlIlIIIllllIll) - ((-1518186690) + cK968.K[9]))) - lIlIlIIIllllIIl;
                    lIlIlIIIlllIllI = lIlIlIIIllllIlI;
                    lIlIlIIIlllIlIl = lIlIlIIIllllIIl;
                    int i21 = cK968.K[1];
                    if (((i21 * (i21 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 2:
                    lIlIlIIIllllIII = (lIlIlIIIIlllIII.getX() + ((lIlIlIIIIlllIII.getWidth() - lIlIlIIIlllllII) - (cK968.K[3] ^ 954838592))) - lIlIlIIIllllIlI;
                    lIlIlIIIlllIlll = lIlIlIIIIlllIII.getY() + lIlIlIIIllllIll;
                    lIlIlIIIlllIllI = lIlIlIIIllllIlI;
                    lIlIlIIIlllIlIl = lIlIlIIIllllIIl;
                    int i22 = cK968.K[1];
                    if (((i22 * (i22 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 3:
                    lIlIlIIIllllIII = (lIlIlIIIIlllIII.getX() + ((lIlIlIIIIlllIII.getWidth() - lIlIlIIIlllllII) - (cK968.K[13] - 570463774))) - lIlIlIIIllllIlI;
                    lIlIlIIIlllIlll = (lIlIlIIIIlllIII.getY() + ((lIlIlIIIIlllIII.getHeight() - lIlIlIIIllllIll) - (((cK968.K[2] + 714) ^ 165) - 1318589270))) - lIlIlIIIllllIIl;
                    lIlIlIIIlllIllI = lIlIlIIIllllIlI;
                    lIlIlIIIlllIlIl = lIlIlIIIllllIIl;
                    int i23 = cK968.K[1];
                    if (((i23 * (i23 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 4:
                    lIlIlIIIllllIII = lIlIlIIIIlllIII.getX() + lIlIlIIIllllIll;
                    lIlIlIIIlllIlll = lIlIlIIIIlllIII.getY() + lIlIlIIIlllllII;
                    lIlIlIIIlllIllI = lIlIlIIIllllIIl;
                    lIlIlIIIlllIlIl = lIlIlIIIllllIlI;
                    int i24 = cK968.K[1];
                    if (((i24 * (i24 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 5:
                    lIlIlIIIllllIII = (lIlIlIIIIlllIII.getX() + (lIlIlIIIIlllIII.getHeight() - lIlIlIIIllllIll)) - lIlIlIIIllllIIl;
                    lIlIlIIIlllIlll = lIlIlIIIIlllIII.getY() + lIlIlIIIlllllII;
                    lIlIlIIIlllIllI = lIlIlIIIllllIIl;
                    lIlIlIIIlllIlIl = lIlIlIIIllllIlI;
                    int i25 = cK968.K[1];
                    if (((i25 * (i25 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 6:
                    lIlIlIIIllllIII = lIlIlIIIIlllIII.getX() + lIlIlIIIllllIll;
                    lIlIlIIIlllIlll = (lIlIlIIIIlllIII.getY() + (lIlIlIIIIlllIII.getWidth() - lIlIlIIIlllllII)) - lIlIlIIIllllIlI;
                    lIlIlIIIlllIllI = lIlIlIIIllllIIl;
                    lIlIlIIIlllIlIl = lIlIlIIIllllIlI;
                    int i26 = cK968.K[1];
                    if (((i26 * (i26 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 7:
                    lIlIlIIIllllIII = (lIlIlIIIIlllIII.getX() + (lIlIlIIIIlllIII.getHeight() - lIlIlIIIllllIll)) - lIlIlIIIllllIIl;
                    lIlIlIIIlllIlll = (lIlIlIIIIlllIII.getY() + (lIlIlIIIIlllIII.getWidth() - lIlIlIIIlllllII)) - lIlIlIIIllllIlI;
                    lIlIlIIIlllIllI = lIlIlIIIllllIIl;
                    lIlIlIIIlllIlIl = lIlIlIIIllllIlI;
                    int i27 = cK968.K[1];
                    if (((i27 * (i27 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                default:
                    return cK968.K[12] ^ 1055413694;
            }
            if (lIlIlIIIIllllII != lIlIlIIIIlllIII) {
                lIlIlIIIIllIlll = lIlIlIIIllllIII;
                lIlIlIIIIllIllI = lIlIlIIIlllIlll;
                lIlIlIIIIlIIIIl = lIlIlIIIlllIllI;
                lIlIlIIIIllIlII = lIlIlIIIlllIlIl;
                if (lIlIlIIIIllllII instanceof Sprite) {
                    lIlIlIIIIlllIII = (Sprite) lIlIlIIIIllllII;
                    int i28 = cK968.K[1];
                    if (((i28 * (i28 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (lIlIlIIIIllllII instanceof TiledLayer) {
                    lIlIlIIIIlIIlIl = cK968.K[9] - 1518186691;
                    TiledLayer lIlIlIIIllllllI = (TiledLayer) lIlIlIIIIllllII;
                    lIlIlIIIIlllIll = lIlIlIIIllllllI.getX();
                    lIlIlIIIIlllIlI = lIlIlIIIllllllI.getY();
                    lIlIlIIIIllIIll = lIlIlIIIllllllI.getWidth();
                    lIlIlIIIIllIIlI = lIlIlIIIllllllI.getHeight();
                    int i29 = cK968.K[1];
                    if (((i29 * (i29 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    lIlIlIIIIlIIlIl = ((cK968.K[9] ^ 808) + 936) ^ 1518188435;
                    Image image = (Image) lIlIlIIIIllllII;
                    lIlIlIIIIllIIll = image.getWidth();
                    lIlIlIIIIllIIlI = image.getHeight();
                    int i30 = cK968.K[1];
                    if (((i30 * (i30 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            } else {
                lIlIlIIIIlIIlIl = ((cK968.K[0] + 194) ^ 441) - 1240755557;
                lIlIlIIIIlllIll = lIlIlIIIllllIII;
                lIlIlIIIIlllIlI = lIlIlIIIlllIlll;
                lIlIlIIIIllIIll = lIlIlIIIlllIllI;
                lIlIlIIIIllIIlI = lIlIlIIIlllIlIl;
                int i31 = cK968.K[1];
                if (((i31 * (i31 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (lIlIlIIIIllIlll > lIlIlIIIIlllIll && lIlIlIIIIllIlll >= lIlIlIIIIlllIll + lIlIlIIIIllIIll) {
            return (-570463775) + cK968.K[13];
        }
        if (lIlIlIIIIllIlll < lIlIlIIIIlllIll && lIlIlIIIIllIlll + lIlIlIIIIlIIIIl <= lIlIlIIIIlllIll) {
            return cK968.K[6] ^ 368121812;
        }
        if (lIlIlIIIIllIllI > lIlIlIIIIlllIlI && lIlIlIIIIllIllI >= lIlIlIIIIlllIlI + lIlIlIIIIllIIlI) {
            return ((cK968.K[15] ^ 262) + 4) ^ 503729719;
        }
        if (lIlIlIIIIllIllI < lIlIlIIIIlllIlI && lIlIlIIIIllIllI + lIlIlIIIIllIlII <= lIlIlIIIIlllIlI) {
            return ((cK968.K[7] ^ 553) + 602) ^ 249688494;
        }
        if (lIlIlIIIIlllIll > lIlIlIIIIllIlll) {
            lIlIlIIIIllIIIl = lIlIlIIIIlllIll;
            if (lIlIlIIIIlllIll + lIlIlIIIIllIIll < lIlIlIIIIllIlll + lIlIlIIIIlIIIIl) {
                i12 = lIlIlIIIIlllIll + lIlIlIIIIllIIll;
                int i32 = cK968.K[1];
                if (((i32 * (i32 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i12 = lIlIlIIIIllIlll + lIlIlIIIIlIIIIl;
            }
            lIlIlIIIIlIllll = i12 - lIlIlIIIIlllIll;
            int i33 = cK968.K[1];
            if (((i33 * (i33 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIlIlIIIIllIIIl = lIlIlIIIIllIlll;
            if (lIlIlIIIIllIlll + lIlIlIIIIlIIIIl < lIlIlIIIIlllIll + lIlIlIIIIllIIll) {
                i = lIlIlIIIIllIlll + lIlIlIIIIlIIIIl;
                int i34 = cK968.K[1];
                if (((i34 * (i34 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i = lIlIlIIIIlllIll + lIlIlIIIIllIIll;
            }
            lIlIlIIIIlIllll = i - lIlIlIIIIllIlll;
        }
        if (lIlIlIIIIlllIlI > lIlIlIIIIllIllI) {
            lIlIlIIIIllIIII = lIlIlIIIIlllIlI;
            if (lIlIlIIIIlllIlI + lIlIlIIIIllIIlI < lIlIlIIIIllIllI + lIlIlIIIIllIlII) {
                i11 = lIlIlIIIIlllIlI + lIlIlIIIIllIIlI;
                int i35 = cK968.K[1];
                if (((i35 * (i35 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i11 = lIlIlIIIIllIllI + lIlIlIIIIllIlII;
            }
            lIlIlIIIIlIlllI = i11 - lIlIlIIIIlllIlI;
            int i36 = cK968.K[1];
            if (((i36 * (i36 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIlIlIIIIllIIII = lIlIlIIIIllIllI;
            if (lIlIlIIIIllIllI + lIlIlIIIIllIlII < lIlIlIIIIlllIlI + lIlIlIIIIllIIlI) {
                i2 = lIlIlIIIIllIllI + lIlIlIIIIllIlII;
                int i37 = cK968.K[1];
                if (((i37 * (i37 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i2 = lIlIlIIIIlllIlI + lIlIlIIIIllIIlI;
            }
            lIlIlIIIIlIlllI = i2 - lIlIlIIIIllIllI;
        }
        int lIlIlIIIIlIllIl = ((cK968.K[15] ^ 799) + 720) ^ 503729914;
        int lIlIlIIIIlIllII = ((cK968.K[10] ^ 391) + 502) ^ 221372093;
        int lIlIlIIIIlIlIll = ((cK968.K[5] ^ 574) + 734) ^ 1168748023;
        int lIlIlIIIIlIlIlI = cK968.K[7] ^ 249687421;
        int lIlIlIIIIllIIlI2 = ((cK968.K[7] + 201) ^ 595) - 249687061;
        int lIlIlIIIIllIlll2 = cK968.K[13] - 570463775;
        if (this.sequence == null) {
            i3 = this.frame;
            int i38 = cK968.K[1];
            if (((i38 * (i38 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i3 = this.sequence[this.frame];
        }
        int lIlIlIIIIllIllI2 = i3;
        int lIlIlIIIIllIlIl = getWidth();
        int lIlIlIIIIllIlII2 = getHeight();
        int lIlIlIIIIllIIll2 = lIlIlIIIIllIlIl * (lIlIlIIIIllIllI2 % this.rows);
        int lIlIlIIIIllIllI3 = lIlIlIIIIllIlII2 * (lIlIlIIIIllIllI2 / this.rows);
        if (this.rgbData == null) {
            this.rgbData = new int[lIlIlIIIIllIlIl * lIlIlIIIIllIlII2];
            this.rgbDataAux = new int[lIlIlIIIIllIlIl * lIlIlIIIIllIlII2];
        }
        Sprite lIlIlIIIIlllIII2 = this;
        int lIlIlIIIIlIIlIl2 = ((cK968.K[2] + 110) ^ 745) - 1318589310;
        int[] lIlIlIIIIllllll = this.rgbData;
        while (lIlIlIIIIlIIlIl2 != 0) {
            switch (lIlIlIIIIlllIII2.transform) {
                case 0:
                    lIlIlIIIIlllIII2.img.getRGB(lIlIlIIIIllllll, ((cK968.K[7] ^ 748) + 697) ^ 249688650, lIlIlIIIIlIllll, (lIlIlIIIIllIIll2 + lIlIlIIIIllIIIl) - lIlIlIIIIlllIII2.getX(), (lIlIlIIIIllIllI3 + lIlIlIIIIllIIII) - lIlIlIIIIlllIII2.getY(), lIlIlIIIIlIllll, lIlIlIIIIlIlllI);
                    lIlIlIIIlIIIlIl = cK968.K[3] ^ 954838593;
                    lIlIlIIIlIIIlII = ((cK968.K[2] + 230) ^ 977) - 1318588894;
                    lIlIlIIIlIIIIll = ((cK968.K[7] + 871) ^ 141) - 249688169;
                    int i39 = cK968.K[1];
                    if (((i39 * (i39 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 1:
                    lIlIlIIIIlllIII2.img.getRGB(lIlIlIIIIllllll, ((cK968.K[10] ^ 984) + 912) ^ 221372968, lIlIlIIIIlIllll, (lIlIlIIIIllIIll2 + lIlIlIIIIllIIIl) - lIlIlIIIIlllIII2.getX(), (((lIlIlIIIIllIllI3 + lIlIlIIIIllIlII2) - (lIlIlIIIIllIIII - lIlIlIIIIlllIII2.getY())) - lIlIlIIIIlIlllI) - ((-1168746790) + cK968.K[5]), lIlIlIIIIlIllll, lIlIlIIIIlIlllI);
                    lIlIlIIIlIIIlIl = (lIlIlIIIIlIlllI - (cK968.K[9] - 1518186690)) * lIlIlIIIIlIllll;
                    lIlIlIIIlIIIlII = ((cK968.K[5] ^ 598) + 452) ^ 1168747828;
                    lIlIlIIIlIIIIll = -(lIlIlIIIIlIllll << (cK968.K[12] ^ 1055413695));
                    int i40 = cK968.K[1];
                    if (((i40 * (i40 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 2:
                    lIlIlIIIIlllIII2.img.getRGB(lIlIlIIIIllllll, cK968.K[9] ^ 1518186691, lIlIlIIIIlIllll, (((lIlIlIIIIllIIll2 + lIlIlIIIIllIlIl) - (lIlIlIIIIllIIIl - lIlIlIIIIlllIII2.getX())) - lIlIlIIIIlIllll) - (((cK968.K[5] ^ 247) + 229) ^ 1168747188), (lIlIlIIIIllIllI3 + lIlIlIIIIllIIII) - lIlIlIIIIlllIII2.getY(), lIlIlIIIIlIllll, lIlIlIIIIlIlllI);
                    lIlIlIIIlIIIlIl = lIlIlIIIIlIllll - (((cK968.K[14] + 653) ^ 333) - 586649267);
                    lIlIlIIIlIIIlII = ((cK968.K[12] + 434) ^ 403) - 1055413988;
                    lIlIlIIIlIIIIll = lIlIlIIIIlIllll << (cK968.K[7] - 249687420);
                    int i41 = cK968.K[1];
                    if (((i41 * (i41 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 3:
                    lIlIlIIIIlllIII2.img.getRGB(lIlIlIIIIllllll, cK968.K[4] - 903688166, lIlIlIIIIlIllll, (((lIlIlIIIIllIIll2 + lIlIlIIIIllIlIl) - (lIlIlIIIIllIIIl - lIlIlIIIIlllIII2.getX())) - lIlIlIIIIlIllll) - (((cK968.K[8] + 526) ^ 443) - 406611770), (((lIlIlIIIIllIllI3 + lIlIlIIIIllIlII2) - (lIlIlIIIIllIIII - lIlIlIIIIlllIII2.getY())) - lIlIlIIIIlIlllI) - (((cK968.K[2] + 374) ^ 28) - 1318589057), lIlIlIIIIlIllll, lIlIlIIIIlIlllI);
                    lIlIlIIIlIIIlIl = (lIlIlIIIIlIlllI * lIlIlIIIIlIllll) - (((cK968.K[0] + 905) ^ 804) - 1240755334);
                    lIlIlIIIlIIIlII = ((cK968.K[7] + 448) ^ 742) - 249687516;
                    lIlIlIIIlIIIIll = cK968.K[6] ^ 368121812;
                    int i42 = cK968.K[1];
                    if (((i42 * (i42 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 4:
                    lIlIlIIIIlllIII2.img.getRGB(lIlIlIIIIllllll, cK968.K[15] ^ 503729973, lIlIlIIIIlIlllI, (lIlIlIIIIllIIll2 + lIlIlIIIIllIIII) - lIlIlIIIIlllIII2.getY(), (lIlIlIIIIllIllI3 + lIlIlIIIIllIIIl) - lIlIlIIIIlllIII2.getX(), lIlIlIIIIlIlllI, lIlIlIIIIlIllll);
                    lIlIlIIIlIIIlIl = ((cK968.K[6] ^ 601) + 152) ^ 368121381;
                    lIlIlIIIlIIIlII = lIlIlIIIIlIlllI;
                    lIlIlIIIlIIIIll = (-(lIlIlIIIIlIlllI * lIlIlIIIIlIllll)) + (-1055413693) + cK968.K[12];
                    int i43 = cK968.K[1];
                    if (((i43 * (i43 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 5:
                    lIlIlIIIIlllIII2.img.getRGB(lIlIlIIIIllllll, (-586648940) + cK968.K[14], lIlIlIIIIlIlllI, (lIlIlIIIIllIIll2 + lIlIlIIIIllIIII) - lIlIlIIIIlllIII2.getY(), ((lIlIlIIIIllIllI3 + lIlIlIIIIllIlII2) - (lIlIlIIIIllIIIl - lIlIlIIIIlllIII2.getX())) - lIlIlIIIIlIllll, lIlIlIIIIlIlllI, lIlIlIIIIlIllll);
                    lIlIlIIIlIIIlIl = (lIlIlIIIIlIllll - (cK968.K[9] ^ 1518186690)) * lIlIlIIIIlIlllI;
                    lIlIlIIIlIIIlII = -lIlIlIIIIlIlllI;
                    lIlIlIIIlIIIIll = (lIlIlIIIIlIlllI * lIlIlIIIIlIllll) + (cK968.K[15] ^ 503729972);
                    int i44 = cK968.K[1];
                    if (((i44 * (i44 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 6:
                    lIlIlIIIIlllIII2.img.getRGB(lIlIlIIIIllllll, ((cK968.K[1] ^ 30) + 292) ^ 740172921, lIlIlIIIIlIlllI, ((lIlIlIIIIllIIll2 + lIlIlIIIIllIlIl) - (lIlIlIIIIllIIII - lIlIlIIIIlllIII2.getY())) - lIlIlIIIIlIlllI, (lIlIlIIIIllIllI3 + lIlIlIIIIllIIIl) - lIlIlIIIIlllIII2.getX(), lIlIlIIIIlIlllI, lIlIlIIIIlIllll);
                    lIlIlIIIlIIIlIl = lIlIlIIIIlIlllI - (((cK968.K[4] ^ 742) + 309) ^ 903687732);
                    lIlIlIIIlIIIlII = lIlIlIIIIlIlllI;
                    lIlIlIIIlIIIIll = (-(lIlIlIIIIlIlllI * lIlIlIIIIlIllll)) - ((-1168746790) + cK968.K[5]);
                    int i45 = cK968.K[1];
                    if (((i45 * (i45 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                case 7:
                    lIlIlIIIIlllIII2.img.getRGB(lIlIlIIIIllllll, (-368121812) + cK968.K[6], lIlIlIIIIlIlllI, ((lIlIlIIIIllIIll2 + lIlIlIIIIllIlIl) - (lIlIlIIIIllIIII - lIlIlIIIIlllIII2.getY())) - lIlIlIIIIlIlllI, ((lIlIlIIIIllIllI3 + lIlIlIIIIllIlII2) - (lIlIlIIIIllIIIl - lIlIlIIIIlllIII2.getX())) - lIlIlIIIIlIllll, lIlIlIIIIlIlllI, lIlIlIIIIlIllll);
                    lIlIlIIIlIIIlIl = (lIlIlIIIIlIlllI * lIlIlIIIIlIllll) - (cK968.K[5] - 1168746790);
                    lIlIlIIIlIIIlII = -lIlIlIIIIlIlllI;
                    lIlIlIIIlIIIIll = (lIlIlIIIIlIlllI * lIlIlIIIIlIllll) - (((cK968.K[5] ^ 211) + 1000) ^ 1168747997);
                    int i46 = cK968.K[1];
                    if (((i46 * (i46 + 1)) & 1) != 0) {
                        throw null;
                    }
                    break;
                default:
                    return cK968.K[1] ^ 740172619;
            }
            if (lIlIlIIIIllllII == lIlIlIIIIlllIII2) {
                lIlIlIIIIlIIlIl2 = cK968.K[11] ^ 790946937;
                lIlIlIIIIllIlll2 = lIlIlIIIlIIIlIl;
                lIlIlIIIIllIIlI2 = lIlIlIIIlIIIIll;
                lIlIlIIIIlIlIlI = lIlIlIIIlIIIlII;
                int i47 = cK968.K[1];
                if (((i47 * (i47 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                lIlIlIIIIlIlIll = lIlIlIIIlIIIlIl;
                lIlIlIIIIlIllII = lIlIlIIIlIIIIll;
                lIlIlIIIIlIllIl = lIlIlIIIlIIIlII;
                if (lIlIlIIIIllllII instanceof Sprite) {
                    lIlIlIIIIlllIII2 = (Sprite) lIlIlIIIIllllII;
                    lIlIlIIIIllllll = this.rgbDataAux;
                    if (lIlIlIIIIlllIII2.sequence == null) {
                        i4 = lIlIlIIIIlllIII2.frame;
                        int i48 = cK968.K[1];
                        if (((i48 * (i48 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        i4 = lIlIlIIIIlllIII2.sequence[lIlIlIIIIlllIII2.frame];
                    }
                    int lIlIlIIIIllIllI4 = i4;
                    lIlIlIIIIllIlIl = lIlIlIIIIlllIII2.getWidth();
                    lIlIlIIIIllIlII2 = lIlIlIIIIlllIII2.getHeight();
                    lIlIlIIIIllIIll2 = lIlIlIIIIllIlIl * (lIlIlIIIIllIllI4 % lIlIlIIIIlllIII2.rows);
                    lIlIlIIIIllIllI3 = lIlIlIIIIllIlII2 * (lIlIlIIIIllIllI4 / lIlIlIIIIlllIII2.rows);
                    int i49 = cK968.K[1];
                    if (((i49 * (i49 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (lIlIlIIIIllllII instanceof TiledLayer) {
                    lIlIlIIIIlIIlIl2 = (-1168746791) + cK968.K[5];
                    TiledLayer tiledLayer = (TiledLayer) lIlIlIIIIllllII;
                    Image lIlIlIIIlIIlIlI = tiledLayer.img;
                    lIlIlIIIIllIlll2 = cK968.K[0] ^ 1240755226;
                    lIlIlIIIIlIlIlI = ((cK968.K[12] + 489) ^ 949) - 1055413265;
                    lIlIlIIIIllIIlI2 = cK968.K[13] ^ 570463775;
                    int lIlIlIIIlIIIlII2 = tiledLayer.getCellWidth();
                    int cellHeight = tiledLayer.getCellHeight();
                    int i50 = (lIlIlIIIIllIIIl - lIlIlIIIIlllIll) / lIlIlIIIlIIIlII2;
                    int i51 = (lIlIlIIIIllIIII - lIlIlIIIIlllIlI) / cellHeight;
                    int lIlIlIIIlIIIlll = (((lIlIlIIIIllIIIl - lIlIlIIIIlllIll) + lIlIlIIIIlIllll) - ((-1518186690) + cK968.K[9])) / lIlIlIIIlIIIlII2;
                    int lIlIlIIIlIIIllI = (((lIlIlIIIIllIIII - lIlIlIIIIlllIlI) + lIlIlIIIIlIlllI) - (((cK968.K[11] + 676) ^ 182) - 790947754)) / cellHeight;
                    int lIlIlIIIlIIllII = i51;
                    while (lIlIlIIIlIIllII <= lIlIlIIIlIIIllI) {
                        int lIlIlIIIlIIllIl = i50;
                        while (lIlIlIIIlIIllIl <= lIlIlIIIlIIIlll) {
                            int cell = tiledLayer.getCell(lIlIlIIIlIIllIl, lIlIlIIIlIIllII);
                            int lIlIlIIIlIlIlIl = cell;
                            if (cell < 0) {
                                lIlIlIIIlIlIlIl = tiledLayer.getAnimatedTile(lIlIlIIIlIlIlIl);
                            }
                            if (lIlIlIIIlIIllIl == i50) {
                                i5 = (lIlIlIIIIllIIIl - lIlIlIIIIlllIll) % lIlIlIIIlIIIlII2;
                                int i52 = cK968.K[1];
                                if (((i52 * (i52 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                i5 = ((cK968.K[1] + 674) ^ 554) - 740173767;
                            }
                            int lIlIlIIIlIlIlII = i5;
                            if (lIlIlIIIlIIllII == i51) {
                                i6 = (lIlIlIIIIllIIII - lIlIlIIIIlllIlI) % cellHeight;
                                int i53 = cK968.K[1];
                                if (((i53 * (i53 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                i6 = ((cK968.K[14] + 175) ^ 988) - 586649031;
                            }
                            int lIlIlIIIlIlIIll = i6;
                            if (lIlIlIIIlIIllIl == lIlIlIIIlIIIlll) {
                                i7 = (((lIlIlIIIIllIIIl + lIlIlIIIIlIllll) - lIlIlIIIIlllIll) - (cK968.K[6] - 368121811)) % lIlIlIIIlIIIlII2;
                                int i54 = cK968.K[1];
                                if (((i54 * (i54 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                i7 = lIlIlIIIlIIIlII2 - (cK968.K[14] - 586648939);
                            }
                            int lIlIlIIIlIlIIlI = i7;
                            if (lIlIlIIIlIIllII == lIlIlIIIlIIIllI) {
                                i8 = (((lIlIlIIIIllIIII + lIlIlIIIIlIlllI) - lIlIlIIIIlllIlI) - (((cK968.K[13] ^ 588) + 511) ^ 570463827)) % cellHeight;
                                int i55 = cK968.K[1];
                                if (((i55 * (i55 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                i8 = cellHeight - (cK968.K[15] ^ 503729972);
                            }
                            int lIlIlIIIlIlIIIl = i8;
                            int i56 = ((lIlIlIIIlIIllII - i51) * cellHeight * lIlIlIIIIlIllll) + ((lIlIlIIIlIIllIl - i50) * lIlIlIIIlIIIlII2);
                            if (lIlIlIIIlIIllIl == i50) {
                                i9 = (-368121812) + cK968.K[6];
                                int i57 = cK968.K[1];
                                if (((i57 * (i57 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                i9 = (lIlIlIIIIllIIIl - lIlIlIIIIlllIll) % lIlIlIIIlIIIlII2;
                            }
                            int i58 = i56 - i9;
                            if (lIlIlIIIlIIllII == i51) {
                                i10 = cK968.K[9] ^ 1518186691;
                                int i59 = cK968.K[1];
                                if (((i59 * (i59 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                i10 = (lIlIlIIIIllIIII - lIlIlIIIIlllIlI) % cellHeight;
                            }
                            int lIlIlIIIlIlIIII = i58 - (i10 * lIlIlIIIIlIllll);
                            if (lIlIlIIIlIlIlIl != 0) {
                                int lIlIlIIIlIlIlIl2 = lIlIlIIIlIlIlIl - 1;
                                int width2 = lIlIlIIIlIIlIlI.getWidth() / tiledLayer.getCellWidth();
                                int lIlIlIIIlIlIllI = lIlIlIIIlIIIlII2 * (lIlIlIIIlIlIlIl2 % width2);
                                lIlIlIIIlIIlIlI.getRGB(this.rgbDataAux, lIlIlIIIlIlIIII, lIlIlIIIIlIllll, lIlIlIIIlIlIllI + lIlIlIIIlIlIlII, ((lIlIlIIIlIlIlIl2 / width2) * cellHeight) + lIlIlIIIlIlIIll, (lIlIlIIIlIlIIlI - lIlIlIIIlIlIlII) + (-903688165) + cK968.K[4], (lIlIlIIIlIlIIIl - lIlIlIIIlIlIIll) + (-570463774) + cK968.K[13]);
                                int i60 = cK968.K[1];
                                if (((i60 * (i60 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } else {
                                int lIlIlIIIlIIllll = lIlIlIIIlIlIIll;
                                while (lIlIlIIIlIIllll <= lIlIlIIIlIlIIIl) {
                                    int lIlIlIIIlIIlllI = lIlIlIIIlIlIlII;
                                    while (lIlIlIIIlIIlllI <= lIlIlIIIlIlIIlI) {
                                        this.rgbDataAux[lIlIlIIIlIlIIII] = cK968.K[10] ^ 221371712;
                                        lIlIlIIIlIIlllI++;
                                        lIlIlIIIlIlIIII++;
                                        int i61 = cK968.K[1];
                                        if (((i61 * (i61 + 1)) & 1) != 0) {
                                            throw null;
                                        }
                                    }
                                    lIlIlIIIlIIllll++;
                                    lIlIlIIIlIlIIII += lIlIlIIIIlIllll - ((lIlIlIIIlIlIIlI - lIlIlIIIlIlIlII) + (cK968.K[9] ^ 1518186690));
                                    int i62 = cK968.K[1];
                                    if (((i62 * (i62 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                }
                            }
                            lIlIlIIIlIIllIl++;
                            int i63 = cK968.K[1];
                            if (((i63 * (i63 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                        lIlIlIIIlIIllII++;
                        int i64 = cK968.K[1];
                        if (((i64 * (i64 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    int i65 = cK968.K[1];
                    if (((i65 * (i65 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    lIlIlIIIIlIIlIl2 = (-1318588712) + cK968.K[2];
                    ((Image) lIlIlIIIIllllII).getRGB(this.rgbDataAux, ((cK968.K[12] + 867) ^ 979) - 1055415026, lIlIlIIIIlIllll, lIlIlIIIIllIIIl - lIlIlIIIIlllIll, lIlIlIIIIllIIII - lIlIlIIIIlllIlI, lIlIlIIIIlIllll, lIlIlIIIIlIlllI);
                    lIlIlIIIIllIlll2 = ((cK968.K[1] ^ 190) + 944) ^ 740173733;
                    lIlIlIIIIlIlIlI = ((cK968.K[8] ^ 210) + 669) ^ 406611772;
                    lIlIlIIIIllIIlI2 = ((cK968.K[15] + 270) ^ 378) - 503730489;
                    int i66 = cK968.K[1];
                    if (((i66 * (i66 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
        }
        int lIlIlIIIIlllllI = cK968.K[7] ^ 249687421;
        while (lIlIlIIIIlllllI < lIlIlIIIIlIlllI) {
            int lIlIlIIIlIIIIII = cK968.K[5] ^ 1168746791;
            while (lIlIlIIIlIIIIII < lIlIlIIIIlIllll) {
                if (((this.rgbData[lIlIlIIIIlIlIll] & this.rgbDataAux[lIlIlIIIIllIlll2]) >> (((cK968.K[11] ^ 816) + 132) ^ 790947797)) == (((cK968.K[5] ^ 761) + 817) ^ (-1168748304))) {
                    return cK968.K[11] - 790946936;
                }
                lIlIlIIIlIIIIII++;
                lIlIlIIIIlIlIll += lIlIlIIIIlIllIl;
                lIlIlIIIIllIlll2 += lIlIlIIIIlIlIlI;
                int i67 = cK968.K[1];
                if (((i67 * (i67 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            lIlIlIIIIlllllI++;
            lIlIlIIIIlIlIll += lIlIlIIIIlIllII;
            lIlIlIIIIllIlll2 += lIlIlIIIIllIIlI2;
            int i68 = cK968.K[1];
            if (((i68 * (i68 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return cK968.K[8] - 406611058;
    }

    public int getRefPixelX() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getX() + this.refX;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setFrame(int lIlIlIllIlIllll) {
        int length;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.sequence == null) {
            length = this.rows * this.cols;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            length = this.sequence.length;
        }
        int lIlIlIllIlIlllI = length;
        if (lIlIlIllIlIllll < 0 || lIlIlIllIlIllll >= lIlIlIllIlIlllI) {
            throw new IndexOutOfBoundsException();
        }
        this.frame = lIlIlIllIlIllll;
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }
}
