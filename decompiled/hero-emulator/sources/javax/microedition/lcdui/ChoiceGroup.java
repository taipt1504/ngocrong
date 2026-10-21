package javax.microedition.lcdui;

import emu.cK968;
import emu.class_g;
import emu.class_h;
import java.io.IOException;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/ChoiceGroup.class */
public class ChoiceGroup extends Item implements Choice {
    public static final /* synthetic */ Image imgMultiOn;
    public /* synthetic */ int choiceType;
    public static /* synthetic */ byte[] multiOn;
    public static final /* synthetic */ Image imgRadioOn;
    public static final /* synthetic */ Image imgMultiOff;
    public static final /* synthetic */ Image imgRadioOff;
    public /* synthetic */ int highlightedItemIndex;
    public /* synthetic */ int numOfItems;
    public static /* synthetic */ byte[] radioOff;
    public /* synthetic */ List popupList;
    public static /* synthetic */ byte[] multiOff;
    public /* synthetic */ class_g[] items;
    public /* synthetic */ int fitPolicy;
    public static /* synthetic */ byte[] radioOn;
    private static short[] fD = new short[29];

    @Override // javax.microedition.lcdui.Item
    public void repaint() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.choiceType == ((cK968.K[11] + 249) ^ 885) - 790947331) {
            this.popupList.repaint();
        }
        super.repaint();
    }

    static {
        mS_i0(fD);
        multiOff = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82, 0, 0, 0, 10, 0, 0, 0, 11, 2, 3, 0, 0, 0, 59, 0, -12, -117, 0, 0, 0, 6, 80, 76, 84, 69, -1, -1, -1, -69, -69, -69, -57, 75, -33, -8, 0, 0, 0, 30, 73, 68, 65, 84, 120, -38, 99, 96, 96, 96, 96, 12, 101, -8, -51, -32, -64, 32, -64, -60, -64, -64, -128, 11, 51, -122, 50, -4, 6, 0, 63, 116, 3, 1, 53, -108, 39, -26, 0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
        multiOn = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82, 0, 0, 0, 10, 0, 0, 0, 11, 2, 3, 0, 0, 0, 59, 0, -12, -117, 0, 0, 0, 12, 80, 76, 84, 69, -1, -1, -1, -69, -69, -69, 106, 106, 106, 2, 2, 2, 106, -103, 14, -47, 0, 0, 0, 53, 73, 68, 65, 84, 120, -38, 99, 96, 96, 124, -64, -16, -1, -77, 3, -45, 65, -111, 15, 76, 12, 108, 12, 76, 12, -4, 12, 76, 12, 18, 12, 76, -68, 127, 24, -104, 126, 45, 96, 96, -7, -11, -109, -127, -23, -65, 3, 3, -29, 127, -122, -113, 0, 5, 37, 12, -34, 1, -99, -83, 100, 0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
        radioOff = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82, 0, 0, 0, 11, 0, 0, 0, 11, 2, 3, 0, 0, 0, -44, -62, -97, -75, 0, 0, 0, 9, 80, 76, 84, 69, -1, -1, -1, -69, -69, -69, 106, 106, 106, -44, 13, -1, -24, 0, 0, 0, 42, 73, 68, 65, 84, 120, -38, 99, 96, 90, -59, -64, 32, -63, 48, -127, 65, -127, 65, -127, 41, -127, -31, 5, 19, 3, 3, 3, 50, 102, 80, 96, 80, 96, -6, -63, 80, -64, -64, -76, -118, 1, 0, 113, 24, 5, 61, 73, -68, -100, 98, 0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
        radioOn = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82, 0, 0, 0, 11, 0, 0, 0, 11, 2, 3, 0, 0, 0, -44, -62, -97, -75, 0, 0, 0, 12, 80, 76, 84, 69, -1, -1, -1, -69, -69, -69, 106, 106, 106, 2, 2, 2, 106, -103, 14, -47, 0, 0, 0, 50, 73, 68, 65, 84, 120, -38, 5, -63, 65, 13, 0, 32, 12, 4, -63, -19, -11, -117, 1, 18, 68, -100, 10, 52, 19, 94, 72, 64, 17, 101, -122, 44, -44, -29, 98, -52, 89, 77, -102, 40, 2, 85, -95, -73, -63, -104, -63, 37, -117, 15, -40, 119, 10, 41, 78, 26, -79, 59, 0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};
        try {
            imgMultiOff = Image.createImage(multiOff, 0, multiOff.length);
            try {
                imgMultiOn = Image.createImage(multiOn, 0, multiOn.length);
                try {
                    imgRadioOff = Image.createImage(radioOff, 0, radioOff.length);
                    try {
                        imgRadioOn = Image.createImage(radioOn, 0, radioOn.length);
                    } catch (IOException lIlllIlIlIIIIl) {
                        throw new RuntimeException(lIlllIlIlIIIIl);
                    }
                } catch (IOException lIlllIlIlIIIlI) {
                    throw new RuntimeException(lIlllIlIlIIIlI);
                }
            } catch (IOException lIlllIlIlIIIll) {
                throw new RuntimeException(lIlllIlIlIIIll);
            }
        } catch (IOException lIlllIlIlIIlII) {
            throw new RuntimeException(lIlllIlIlIIlII);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Item
    public boolean isFocusable() {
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

    public static Image access$200() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return imgMultiOn;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public void setFont(int lIllllIIllIIIl, Font lIllllIIllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIllllIIllIIIl < 0 || lIllllIIllIIIl >= this.numOfItems) {
            throw new IndexOutOfBoundsException();
        }
        class_g class_gVar = this.items[lIllllIIllIIIl];
        if (lIllllIIllIIII == null) {
            throw new NullPointerException();
        }
        if (lIllllIIllIIII.getHeight() == class_gVar.b.getHeight()) {
            class_gVar.b = lIllllIIllIIII;
        }
        if (this.choiceType == ((cK968.K[11] + 249) ^ 885) - 790947331) {
            this.popupList.setFont(lIllllIIllIIIl, lIllllIIllIIII);
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public int size() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.numOfItems;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getItemIndexAt(int i, int lIlllIlllllllI) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.getHeight();
        int lIlllIllllllll = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int lIllllIIIIIIIl = cK968.K[4] ^ 903688166;
        while (lIllllIIIIIIIl < this.numOfItems) {
            lIlllIllllllll += this.items[lIllllIIIIIIIl].getHeight();
            if (lIlllIlllllllI < lIlllIllllllll) {
                return lIllllIIIIIIIl;
            }
            lIllllIIIIIIIl++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return ((cK968.K[4] + 520) ^ 94) - 903688625;
    }

    public ChoiceGroup(String lIlllllIlIllIl, int lIlllllIlIllII, String[] lIlllllIlIlIll, Image[] lIlllllIlIlIlI, boolean lIlllllIlIlIIl) {
        this(lIlllllIlIllIl, lIlllllIlIllII, lIlllllIlIlIIl);
        for (int lIlllllIlIllll = ((cK968.K[11] + 249) ^ 885) - 790947335; lIlllllIlIllll < lIlllllIlIlIll.length; lIlllllIlIllll++) {
            if (lIlllllIlIlIlI == null) {
                append(lIlllllIlIlIll[lIlllllIlIllll], (Image) null);
            } else {
                append(lIlllllIlIlIll[lIlllllIlIllll], lIlllllIlIlIlI[lIlllllIlIllll]);
            }
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public void set(int lIllllIlIIIlII, String lIllllIlIIIIll, Image lIllllIlIIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIllllIlIIIlII < 0 || lIllllIlIIIlII >= this.numOfItems) {
            throw new IndexOutOfBoundsException();
        }
        if (lIllllIlIIIIlI != null && lIllllIlIIIIlI.isMutable()) {
            throw new IllegalArgumentException();
        }
        if (lIllllIlIIIIll == null) {
            throw new NullPointerException();
        }
        this.items[lIllllIlIIIlII].a(lIllllIlIIIIll);
        this.items[lIllllIlIIIlII].a(lIllllIlIIIIlI);
        if (this.choiceType == ((cK968.K[11] + 249) ^ 885) - 790947331) {
            this.popupList.set(lIllllIlIIIlII, lIllllIlIIIIll, lIllllIlIIIIlI);
        }
        repaint();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public boolean isSelected(int lIllllIlIlIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIllllIlIlIIlI < 0 || lIllllIlIlIIlI >= this.numOfItems) {
            throw new IndexOutOfBoundsException();
        }
        return this.items[lIllllIlIlIIlI].a;
    }

    public int getItemHeight(int lIlllIlllIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.items[lIlllIlllIlIlI].getHeight();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    public ChoiceGroup(String lIllllllIIlIll, int lIllllllIIlIlI, String[] lIllllllIIlIIl, Image[] lIllllllIIlIII) {
        this(lIllllllIIlIll, lIllllllIIlIlI, lIllllllIIlIIl, lIllllllIIlIII, ((cK968.K[11] + 249) ^ 885) - 790947334);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int] */
    public ChoiceGroup(String lIllllllIlIllI, int lIllllllIlIlIl) {
        this(lIllllllIlIllI, lIllllllIlIlIl, ((cK968.K[11] + 249) ^ 885) - 790947334);
    }

    @Override // javax.microedition.lcdui.Choice
    public void setFitPolicy(int lIllllIIlllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIllllIIlllIlI != 0 && lIllllIIlllIlI != ((cK968.K[11] + 249) ^ 885) - 790947334 && lIllllIIlllIlI != (cK968.K[4] ^ 903688164)) {
            throw new IllegalArgumentException(mS(((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648930, cK968.K[5] - 1168703721));
        }
        this.fitPolicy = lIllllIIlllIlI;
        if (this.choiceType == cK968.K[4] - 903688162) {
            this.popupList.setFitPolicy(lIllllIIlllIlI);
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int traverse(int lIlllIlIllIIll, int lIlllIlIllIIlI, int lIlllIlIllIIIl, boolean lIlllIlIllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.choiceType != ((cK968.K[11] + 249) ^ 885) - 790947331) {
            if (lIlllIlIllIIll == (cK968.K[7] ^ 249687420)) {
                if (this.highlightedItemIndex <= 0) {
                    return lIlllIlIllIIlI > 0 ? -lIlllIlIllIIlI : ((cK968.K[12] ^ 401) + 864) ^ 1092069488;
                }
                if (lIlllIlIllIIII) {
                    this.highlightedItemIndex -= ((cK968.K[6] + 244) ^ 242) - 368121913;
                }
                int lIlllIlIlllIII = super.getHeight();
                int lIlllIlIllIlll = ((cK968.K[6] + 388) ^ 247) - 368122287;
                while (lIlllIlIllIlll < this.highlightedItemIndex) {
                    lIlllIlIlllIII += this.items[lIlllIlIllIlll].getHeight();
                    lIlllIlIllIlll++;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                if (lIlllIlIlllIII < lIlllIlIllIIlI) {
                    return lIlllIlIlllIII - lIlllIlIllIIlI;
                }
                repaint();
            }
            if (lIlllIlIllIIll == (-1518186685) + cK968.K[9]) {
                if ((lIlllIlIllIIII || this.highlightedItemIndex >= this.numOfItems) && (!lIlllIlIllIIII || this.highlightedItemIndex >= this.numOfItems - (cK968.K[3] ^ 954838592))) {
                    return cK968.K[13] - (-1577019872);
                }
                if (lIlllIlIllIIII) {
                    this.highlightedItemIndex += ((cK968.K[2] + 714) ^ 165) - 1318589270;
                }
                int lIlllIlIllIllI = super.getHeight();
                int lIlllIlIllIlIl = cK968.K[12] ^ 1055413694;
                while (lIlllIlIllIlIl <= this.highlightedItemIndex) {
                    lIlllIlIllIllI += this.items[lIlllIlIllIlIl].getHeight();
                    lIlllIlIllIlIl++;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                if (lIlllIlIllIllI > lIlllIlIllIIIl) {
                    return lIlllIlIllIllI - lIlllIlIllIIIl;
                }
                repaint();
            }
        } else {
            if (lIlllIlIllIIll == (cK968.K[4] ^ 903688167)) {
                return lIlllIlIllIIlI > 0 ? -lIlllIlIllIIlI : ((cK968.K[4] + 520) ^ 94) - (-1243795023);
            }
            if (lIlllIlIllIIll == cK968.K[14] - 586648934) {
                if (lIlllIlIllIIII) {
                    return cK968.K[5] - (-978736856);
                }
                int lIlllIlIlllIlI = super.getHeight();
                int lIlllIlIlllIIl = getSelectedIndex();
                if (lIlllIlIlllIIl != cK968.K[4] - 903688167) {
                    lIlllIlIlllIlI += this.items[lIlllIlIlllIIl].getHeight();
                }
                if (lIlllIlIlllIlI > lIlllIlIllIIIl) {
                    return lIlllIlIlllIlI - lIlllIlIllIIIl;
                }
                repaint();
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        return cK968.K[9] - 1518186691;
    }

    @Override // javax.microedition.lcdui.Choice
    public int append(String lIlllllIIlllIl, Image lIlllllIIlllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        insert(this.numOfItems, lIlllllIIlllIl, lIlllllIIlllII);
        return this.numOfItems - (((cK968.K[11] + 249) ^ 885) - 790947334);
    }

    public static Image access$000() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return imgRadioOn;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Image access$100() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return imgRadioOff;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public int getSelectedIndex() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        switch (this.choiceType) {
            case 1:
            case 4:
                int lIllllIllIllll = ((cK968.K[11] + 249) ^ 885) - 790947335;
                while (lIllllIllIllll < this.numOfItems) {
                    if (this.items[lIllllIllIllll].a) {
                        return lIllllIllIllll;
                    }
                    lIllllIllIllll++;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                break;
            case 3:
                return this.highlightedItemIndex;
        }
        return cK968.K[4] ^ (-903688167);
    }

    @Override // javax.microedition.lcdui.Choice
    public String getString(int lIllllIllIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIllllIllIlIII < 0 || lIllllIllIlIII >= this.numOfItems) {
            throw new IndexOutOfBoundsException();
        }
        return this.items[lIllllIllIlIII].d.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // javax.microedition.lcdui.Choice
    public void setSelectedIndex(int i, boolean z) {
        boolean z2;
        int i2;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (i < 0 || i >= this.numOfItems) {
            throw new IndexOutOfBoundsException();
        }
        this.highlightedItemIndex = i;
        if ((this.choiceType != ((cK968.K[11] + 249) ^ 885) - 790947334 && this.choiceType != (cK968.K[4] ^ 903688162)) || !z) {
            if (this.choiceType == (((cK968.K[12] ^ 401) + 864) ^ 1055414157)) {
                this.items[i].a(z);
                repaint();
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                return;
            }
            if (this.choiceType == ((cK968.K[6] + 244) ^ 242) - 368121911 && z) {
                this.items[i].a(z);
                repaint();
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
                return;
            }
            return;
        }
        int i6 = ((cK968.K[4] + 520) ^ 94) - 903688624;
        while (i6 < this.numOfItems) {
            class_g class_gVar = this.items[i6];
            if (i == i6) {
                i2 = cK968.K[14] - 586648939;
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    z2 = i2;
                    throw null;
                }
            } else {
                z2 = cK968.K[5] - 1168746791;
            }
            z2 = i2;
            class_gVar.a(z2);
            i6++;
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.choiceType == cK968.K[4] - 903688162) {
            this.popupList.setSelectedIndex(i, cK968.K[7] ^ 249687420);
        }
        repaint();
        int i9 = cK968.K[1];
        if (((i9 * (i9 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public Font getFont(int lIlllllIIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlllllIIIIllI < 0 || lIlllllIIIIllI >= this.numOfItems) {
            throw new IndexOutOfBoundsException();
        }
        return this.items[lIlllllIIIIllI].b;
    }

    @Override // javax.microedition.lcdui.Choice
    public Image getImage(int lIlllllIIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlllllIIIIIII < 0 || lIlllllIIIIIII >= this.numOfItems) {
            throw new IndexOutOfBoundsException();
        }
        return this.items[lIlllllIIIIIII].c;
    }

    @Override // javax.microedition.lcdui.Item
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIllllIIIIlIIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if (this.choiceType != (cK968.K[4] ^ 903688162)) {
            int lIllllIIIIIllI = cK968.K[5] - 1168746791;
            while (lIllllIIIIIllI < this.numOfItems) {
                lIllllIIIIlIIl += this.items[lIllllIIIIIllI].getHeight();
                lIllllIIIIIllI++;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        } else if (this.highlightedItemIndex != ((cK968.K[4] + 520) ^ 94) - 903688625) {
            lIllllIIIIlIIl = (cK968.K[14] - 586648940) + this.items[this.highlightedItemIndex].getHeight();
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return super.getHeight() + lIllllIIIIlIIl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v24, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Item
    public boolean select() {
        boolean z;
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.numOfItems == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        if (this.choiceType == (cK968.K[4] ^ 903688162)) {
            getOwner().currentDisplay.setCurrent(this.popupList);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            int i4 = this.highlightedItemIndex;
            if (this.items[this.highlightedItemIndex].a) {
                z = cK968.K[14] - 586648940;
            } else {
                i = ((cK968.K[4] + 520) ^ 94) - 903688623;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    z = i;
                    throw null;
                }
            }
            z = i;
            setSelectedIndex(i4, z);
        }
        return cK968.K[5] - 1168746790;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Item
    public void pointerPressed(int i, int i2) {
        int iB;
        boolean z;
        int i3;
        int i4 = cK968.K[0];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.labelComponent != null) {
            iB = this.labelComponent.b();
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            iB = ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        int i6 = i2 - iB;
        if (i6 < 0 || this.numOfItems <= 0) {
            return;
        }
        int i7 = cK968.K[4] ^ 903688166;
        int i8 = ((cK968.K[4] + 520) ^ 94) - 903688624;
        while (i8 < this.numOfItems) {
            if (this.items[i8] != null) {
                int height = this.items[i8].getHeight();
                if (i6 >= i7 && i6 < i7 + height) {
                    this.highlightedItemIndex = i8;
                    if (this.choiceType == cK968.K[14] - 586648939 || this.choiceType == cK968.K[5] - 1168746787) {
                        setSelectedIndex(i8, cK968.K[4] - 903688165);
                        int i9 = cK968.K[1];
                        if (((i9 * (i9 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else if (this.choiceType == (cK968.K[7] ^ 249687423)) {
                        int i10 = i8;
                        if (this.items[i8].a) {
                            z = ((cK968.K[6] + 244) ^ 242) - 368121914;
                        } else {
                            i3 = ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
                            int i11 = cK968.K[1];
                            if (((i11 * (i11 + 1)) & 1) != 0) {
                                z = i3;
                                throw null;
                            }
                        }
                        z = i3;
                        setSelectedIndex(i10, z);
                    }
                    if (getOwner() instanceof Form) {
                        ((Form) getOwner()).fireItemStateListener(this);
                    }
                    repaint();
                    int i12 = cK968.K[1];
                    if (((i12 * (i12 + 1)) & 1) != 0) {
                        throw null;
                    }
                    return;
                }
                i7 += height;
            }
            i8++;
            int i13 = cK968.K[1];
            if (((i13 * (i13 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static Image access$300() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return imgMultiOff;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.microedition.lcdui.Choice
    public void insert(int lIllllIlIlllIl, String lIllllIlIlllII, Image lIllllIlIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIllllIlIlllIl < 0 || lIllllIlIlllIl > this.numOfItems) {
            throw new IndexOutOfBoundsException();
        }
        if (lIllllIlIlllII == null) {
            throw new NullPointerException();
        }
        if (this.choiceType == ((cK968.K[11] + 249) ^ 885) - 790947331) {
            this.popupList.insert(lIllllIlIlllIl, lIllllIlIlllII, lIllllIlIllIll);
        }
        if (this.numOfItems == this.items.length) {
            class_g[] lIllllIllIIIII = new class_g[this.numOfItems + (cK968.K[4] ^ 903688162)];
            System.arraycopy(this.items, ((cK968.K[4] + 520) ^ 94) - 903688624, lIllllIllIIIII, cK968.K[14] - 586648940, this.numOfItems);
            this.items = lIllllIllIIIII;
        }
        class_g[] lIllllIlIlllll = this.items;
        System.arraycopy(lIllllIlIlllll, lIllllIlIlllIl, lIllllIlIlllll, lIllllIlIlllIl + (cK968.K[5] - 1168746790), this.numOfItems - lIllllIlIlllIl);
        this.items[lIllllIlIlllIl] = new class_g(this, (String) null, lIllllIlIllIll, lIllllIlIlllII);
        this.numOfItems += cK968.K[4] - 903688165;
        if (this.numOfItems == (cK968.K[7] ^ 249687420)) {
            this.highlightedItemIndex = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
            if (((cK968.K[6] + 244) ^ 242) - 368121913 == this.choiceType || ((cK968.K[6] + 388) ^ 247) - 368122283 == this.choiceType) {
                setSelectedIndex((-1518186691) + cK968.K[9], cK968.K[3] ^ 954838592);
            }
        }
        repaint();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public void deleteAll() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlllllIIlIIII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIlllllIIlIIII < this.numOfItems) {
            this.items[lIlllllIIlIIII] = null;
            lIlllllIIlIIII++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        this.numOfItems = cK968.K[4] ^ 903688166;
        this.highlightedItemIndex = ((cK968.K[4] + 520) ^ 94) - 903688625;
        if (this.choiceType == cK968.K[14] - 586648936) {
            this.popupList.deleteAll();
        }
        repaint();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.microedition.lcdui.Item
    public int paint(Graphics graphics) {
        boolean z;
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.paintContent(graphics);
        graphics.translate(((cK968.K[11] + 249) ^ 885) - 790947335, super.getHeight());
        int height = cK968.K[4] ^ 903688166;
        if (this.choiceType == ((cK968.K[4] + 520) ^ 94) - 903688620) {
            int selectedIndex = getSelectedIndex();
            if (selectedIndex != cK968.K[14] - 586648941) {
                this.items[selectedIndex].b(hasFocus());
                this.items[selectedIndex].paint(graphics);
            }
            graphics.translate(cK968.K[5] - 1168746791, -super.getHeight());
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            int i4 = cK968.K[4] - 903688166;
            while (i4 < this.numOfItems) {
                class_g class_gVar = this.items[i4];
                if (i4 == this.highlightedItemIndex && hasFocus()) {
                    i = cK968.K[7] ^ 249687420;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        z = i;
                        throw null;
                    }
                } else {
                    z = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
                }
                z = i;
                class_gVar.b(z);
                this.items[i4].paint(graphics);
                graphics.translate(((cK968.K[6] + 244) ^ 242) - 368121914, this.items[i4].getHeight());
                height += this.items[i4].getHeight();
                i4++;
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            graphics.translate(((cK968.K[6] + 388) ^ 247) - 368122287, -height);
            graphics.translate((-1518186691) + cK968.K[9], -super.getHeight());
        }
        return getHeight();
    }

    public ChoiceGroup(String lIlllllIllllIl, int lIlllllIllllII, boolean lIlllllIlllIll) {
        super(lIlllllIllllIl);
        this.items = new class_g[((cK968.K[11] + 249) ^ 885) - 790947331];
        this.numOfItems = cK968.K[4] ^ 903688166;
        this.highlightedItemIndex = ((cK968.K[4] + 520) ^ 94) - 903688625;
        if (lIlllllIlllIll && lIlllllIllllII != cK968.K[14] - 586648936 && lIlllllIllllII != cK968.K[5] - 1168746789 && lIlllllIllllII != cK968.K[4] - 903688165) {
            throw new IllegalArgumentException(mS(cK968.K[7] ^ 249687415, ((cK968.K[12] ^ 401) + 864) ^ 1055414172, ((cK968.K[6] + 244) ^ 242) - 368078303));
        }
        this.choiceType = lIlllllIllllII;
        if (lIlllllIllllII == ((cK968.K[6] + 388) ^ 247) - 368122283) {
            this.popupList = new List(lIlllllIllllIl, (-1518186688) + cK968.K[9]);
            this.popupList.setCommandListener(new class_h(this));
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public int getFitPolicy() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.fitPolicy;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v26, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Choice
    public void delete(int lIlllllIIlIlIl) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlllllIIlIlIl < 0 || lIlllllIIlIlIl >= this.numOfItems) {
            throw new IndexOutOfBoundsException();
        }
        if ((((cK968.K[11] + 249) ^ 885) - 790947334 == this.choiceType || (cK968.K[4] ^ 903688162) == this.choiceType) && this.items[lIlllllIIlIlIl].a && this.numOfItems > ((cK968.K[4] + 520) ^ 94) - 903688623) {
            class_g[] class_gVarArr = this.items;
            if (lIlllllIIlIlIl != 0) {
                i = cK968.K[14] - 586648940;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i = cK968.K[5] - 1168746790;
            }
            class_gVarArr[i].a((boolean) (cK968.K[4] - 903688165));
        }
        if (lIlllllIIlIlIl != this.numOfItems - (cK968.K[7] ^ 249687420)) {
            System.arraycopy(this.items, lIlllllIIlIlIl + (((cK968.K[12] ^ 401) + 864) ^ 1055414158), this.items, lIlllllIIlIlIl, (this.numOfItems - lIlllllIIlIlIl) - (((cK968.K[6] + 244) ^ 242) - 368121913));
        }
        this.numOfItems -= ((cK968.K[6] + 388) ^ 247) - 368122286;
        this.items[this.numOfItems] = null;
        if (this.highlightedItemIndex > lIlllllIIlIlIl) {
            this.highlightedItemIndex -= (-1518186690) + cK968.K[9];
        }
        if (this.highlightedItemIndex >= this.numOfItems) {
            this.highlightedItemIndex = this.numOfItems - (cK968.K[3] ^ 954838592);
        }
        if (this.choiceType == cK968.K[13] - 570463771) {
            this.popupList.delete(lIlllllIIlIlIl);
        }
        repaint();
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // javax.microedition.lcdui.Choice
    public int getSelectedFlags(boolean[] zArr) {
        ?? r2;
        boolean z;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (zArr == 0) {
            throw new NullPointerException();
        }
        if (zArr.length < this.numOfItems) {
            throw new IllegalArgumentException();
        }
        int i2 = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int i3 = cK968.K[4] ^ 903688166;
        while (i3 < zArr.length) {
            int i4 = i3;
            if (i3 < this.numOfItems) {
                z = this.items[i3].a;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    r2 = z;
                    throw null;
                }
            } else {
                r2 = ((cK968.K[4] + 520) ^ 94) - 903688624;
            }
            r2 = z;
            zArr[i4] = r2;
            if (zArr[i3]) {
                i2++;
            }
            i3++;
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return i2;
    }

    public int getHeightToItem(int lIlllIllllIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlllIllllIIlI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int lIlllIllllIlIl = cK968.K[4] ^ 903688166;
        while (lIlllIllllIlIl < lIlllIllllIIll) {
            lIlllIllllIIlI += this.items[lIlllIllllIlIl].getHeight();
            lIlllIllllIlIl++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lIlllIllllIIlI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v20, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Choice
    public void setSelectedFlags(boolean[] lIllllIIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIllllIIlIIIll == null) {
            throw new NullPointerException();
        }
        if (lIllllIIlIIIll.length < this.numOfItems) {
            throw new NullPointerException();
        }
        if (this.numOfItems != 0) {
            if (this.choiceType == ((cK968.K[11] + 249) ^ 885) - 790947333) {
                int lIllllIIlIIlll = cK968.K[4] ^ 903688166;
                while (lIllllIIlIIlll < this.numOfItems) {
                    setSelectedIndex(lIllllIIlIIlll, lIllllIIlIIIll[lIllllIIlIIlll]);
                    lIllllIIlIIlll++;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                return;
            }
            int lIllllIIlIIlIl = ((cK968.K[4] + 520) ^ 94) - 903688625;
            int lIllllIIlIIllI = cK968.K[14] - 586648940;
            while (lIllllIIlIIllI < this.numOfItems) {
                if (lIllllIIlIIIll[lIllllIIlIIllI]) {
                    setSelectedIndex(lIllllIIlIIllI, cK968.K[5] - 1168746790);
                    lIllllIIlIIlIl = lIllllIIlIIllI;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
                lIllllIIlIIllI++;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (lIllllIIlIIlIl == cK968.K[4] - 903688167) {
                setSelectedIndex(cK968.K[7] ^ 249687421, ((cK968.K[12] ^ 401) + 864) ^ 1055414158);
            }
            if (this.choiceType == ((cK968.K[6] + 244) ^ 242) - 368121910) {
                this.popupList.setSelectedFlags(lIllllIIlIIIll);
            }
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 13859;
        sArr[1] = -17304;
        sArr[2] = -31261;
        sArr[3] = -12194;
        sArr[4] = 25708;
        sArr[5] = -30643;
        sArr[6] = 1608;
        sArr[7] = 6779;
        sArr[8] = 15977;
        sArr[9] = 30940;
        sArr[10] = -27718;
        sArr[11] = 31360;
        sArr[12] = 24596;
        sArr[13] = 4621;
        sArr[14] = -7822;
        sArr[15] = 5998;
        sArr[16] = 7817;
        sArr[17] = -867;
        sArr[18] = -14896;
        sArr[19] = -10185;
        sArr[20] = -15302;
        sArr[21] = -4034;
        sArr[22] = -14825;
        sArr[23] = -19848;
        sArr[24] = -368;
        sArr[25] = -9921;
        sArr[26] = -27765;
        sArr[27] = 6736;
        sArr[28] = -26652;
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
