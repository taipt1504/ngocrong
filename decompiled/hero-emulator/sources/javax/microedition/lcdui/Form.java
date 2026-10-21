package javax.microedition.lcdui;

import emu.cK968;
import emu.class_w;
import java.util.Vector;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.FormUI;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Form.class */
public class Form extends Screen {
    public /* synthetic */ ItemStateListener itemStateListener;
    public /* synthetic */ int focusItemIndex;
    public /* synthetic */ int numOfItems;
    public /* synthetic */ Item[] items;
    private static short[] fD = new short[113];

    public int getTopVisibleIndex(int llIllIIIlllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIllIIIlllIllI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int llIllIIIllllIIl = cK968.K[4] ^ 903688166;
        while (llIllIIIllllIIl < this.numOfItems) {
            int height = llIllIIIlllIllI + this.items[llIllIIIllllIIl].getHeight();
            llIllIIIlllIllI = height;
            if (height >= llIllIIIlllIlll) {
                return llIllIIIllllIIl;
            }
            llIllIIIllllIIl++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return this.numOfItems - (((cK968.K[4] + 520) ^ 94) - 903688623);
    }

    public int append(Item llIllIlIIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        verifyItem(llIllIlIIllIllI);
        if (this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688138, ((cK968.K[4] + 520) ^ 94) - 903644652))) {
            ((FormUI) this.ui).append(llIllIlIIllIllI);
        }
        if (this.numOfItems + (cK968.K[14] - 586648939) >= this.items.length) {
            Item[] llIllIlIIlllIII = new Item[this.numOfItems + (cK968.K[5] - 1168746787)];
            System.arraycopy(this.items, cK968.K[4] - 903688166, llIllIlIIlllIII, cK968.K[7] ^ 249687421, this.numOfItems);
            this.items = llIllIlIIlllIII;
        }
        this.items[this.numOfItems] = llIllIlIIllIllI;
        this.numOfItems += ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
        repaint();
        return this.numOfItems - (((cK968.K[6] + 244) ^ 242) - 368121913);
    }

    public int append(Image llIllIlIIlIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688138, ((cK968.K[4] + 520) ^ 94) - 903644652))) {
            ((FormUI) this.ui).append(new ImageItem((String) null, llIllIlIIlIllll, cK968.K[14] - 586648940, (String) null));
        }
        return append(new ImageItem((String) null, llIllIlIIlIllll, cK968.K[5] - 1168746791, (String) null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.microedition.lcdui.Screen, javax.microedition.lcdui.Displayable
    public void hideNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.hideNotify();
        int llIllIIllIlIlIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (llIllIIllIlIlIl < this.numOfItems) {
            if (this.items[llIllIIllIlIlIl].isFocusable() && this.items[llIllIIllIlIlIl].hasFocus()) {
                this.items[llIllIIllIlIlIl].setFocus(cK968.K[4] ^ 903688166);
                this.focusItemIndex = ((cK968.K[4] + 520) ^ 94) - 903688626;
                return;
            } else {
                llIllIIllIlIlIl++;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }

    public void set(int llIllIIllllllIl, Item llIllIIllllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        verifyItemNum(llIllIIllllllIl);
        verifyItem(llIllIIllllllII);
        if (this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688138, ((cK968.K[4] + 520) ^ 94) - 903644652))) {
            ((FormUI) this.ui).set(llIllIIllllllIl, llIllIIllllllII);
        }
        this.items[llIllIIllllllIl].setOwner((Screen) null);
        this.items[llIllIIllllllIl] = llIllIIllllllII;
        this.items[llIllIIllllllIl].setOwner(this);
        repaint();
    }

    public void fireItemStateListener() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (this.focusItemIndex < 0 || this.focusItemIndex >= this.items.length) {
                return;
            }
            fireItemStateListener(this.items[this.focusItemIndex]);
        }
    }

    public Form(String llIllIlIlIIIIIl, Item[] llIllIlIlIIIIII) {
        this(llIllIlIlIIIIIl);
        if (llIllIlIlIIIIII != null) {
            this.items = new Item[llIllIlIlIIIIII.length];
            System.arraycopy(llIllIlIlIIIIII, ((cK968.K[11] + 249) ^ 885) - 790947335, this.items, cK968.K[4] ^ 903688166, llIllIlIlIIIIII.length);
            this.numOfItems = this.items.length;
            for (int llIllIlIlIIIIll = ((cK968.K[4] + 520) ^ 94) - 903688624; llIllIlIlIIIIll < this.numOfItems; llIllIlIlIIIIll++) {
                verifyItem(this.items[llIllIlIlIIIIll]);
            }
        }
    }

    static {
        mS_i0(fD);
    }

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

    public Form(String llIllIlIlIIlIlI) {
        super(llIllIlIlIIlIlI);
        this.items = new Item[((cK968.K[11] + 249) ^ 885) - 790947331];
        this.numOfItems = cK968.K[4] ^ 903688166;
        this.itemStateListener = null;
        super.setUI(DeviceFactory.getDevice().getUIFactory().createFormUI(this));
        this.focusItemIndex = ((cK968.K[4] + 520) ^ 94) - 903688626;
    }

    @Override // javax.microedition.lcdui.Displayable
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return super.getHeight();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Item get(int llIllIlIIIlIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        verifyItemNum(llIllIlIIIlIlll);
        return this.items[llIllIlIIIlIlll];
    }

    public void fireItemStateListener(Item llIllIIllIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.itemStateListener != null) {
            this.itemStateListener.itemStateChanged(llIllIIllIlllIl);
        }
    }

    public void verifyItemNum(int llIllIIIlIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (llIllIIIlIlIIII < 0 || llIllIIIlIlIIII >= this.numOfItems) {
            throw new IndexOutOfBoundsException(mS(((cK968.K[11] + 249) ^ 885) - 790947291, cK968.K[4] ^ 903688130, ((cK968.K[4] + 520) ^ 94) - 903647272));
        }
    }

    public void verifyItem(Item llIllIIIlIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (llIllIIIlIlIllI == null) {
                throw new NullPointerException(mS(((cK968.K[11] + 249) ^ 885) - 790947255, cK968.K[4] ^ 903688170, ((cK968.K[4] + 520) ^ 94) - 903646396));
            }
            if (llIllIIIlIlIllI.getOwner() != null) {
                throw new IllegalStateException(mS(cK968.K[14] - 586648848, cK968.K[5] - 1168746770, cK968.K[4] - 903645579));
            }
            llIllIIIlIlIllI.setOwner(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v139, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v150, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v169, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v82, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v37, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Screen
    public int traverse(int llIllIIlIIIIlll, int llIllIIlIIIIIlI, int llIllIIlIIIIlIl) {
        int llIllIIlIIIlIlI;
        int llIllIIlIIIllIl;
        int llIllIIlIIIllll;
        int llIllIIlIIlIIlI;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.numOfItems == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        if (llIllIIlIIIIlll == (cK968.K[4] ^ 903688167)) {
            int topVisibleIndex = getTopVisibleIndex(llIllIIlIIIIIlI);
            if (this.focusItemIndex == ((cK968.K[4] + 520) ^ 94) - 903688625) {
                llIllIIlIIIllll = topVisibleIndex;
                int heightToItem = getHeightToItem(topVisibleIndex);
                llIllIIlIIlIIlI = this.items[topVisibleIndex].traverse(llIllIIlIIIIlll, llIllIIlIIIIIlI - heightToItem, llIllIIlIIIIlIl - heightToItem, cK968.K[14] - 586648940);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                llIllIIlIIIllll = this.focusItemIndex;
                int heightToItem2 = getHeightToItem(llIllIIlIIIllll);
                llIllIIlIIlIIlI = this.items[llIllIIlIIIllll].traverse(llIllIIlIIIIlll, llIllIIlIIIIIlI - heightToItem2, llIllIIlIIIIlIl - heightToItem2, cK968.K[5] - 1168746790);
            }
            if (llIllIIlIIlIIlI != cK968.K[4] - (-1243795481)) {
                if (this.focusItemIndex == (cK968.K[7] ^ (-249687422)) && this.items[llIllIIlIIIllll].isFocusable()) {
                    this.items[llIllIIlIIIllll].setFocus(((cK968.K[12] ^ 401) + 864) ^ 1055414158);
                    this.focusItemIndex = llIllIIlIIIllll;
                }
                return llIllIIlIIlIIlI;
            }
            if (llIllIIlIIIllll > 0) {
                int llIllIIlIIIllll2 = llIllIIlIIIllll - 1;
                while (llIllIIlIIIllll2 >= topVisibleIndex) {
                    if (this.items[llIllIIlIIIllll2].isFocusable()) {
                        if (this.focusItemIndex != ((cK968.K[6] + 244) ^ 242) - 368121915) {
                            this.items[this.focusItemIndex].setFocus(((cK968.K[6] + 388) ^ 247) - 368122287);
                        }
                        this.items[llIllIIlIIIllll2].setFocus((-1518186690) + cK968.K[9]);
                        this.focusItemIndex = llIllIIlIIIllll2;
                        int heightToItem3 = getHeightToItem(llIllIIlIIIllll2);
                        int iTraverse = this.items[llIllIIlIIIllll2].traverse(llIllIIlIIIIlll, llIllIIlIIIIIlI - heightToItem3, llIllIIlIIIIlIl - heightToItem3, cK968.K[3] ^ 954838593);
                        return iTraverse == cK968.K[13] - (-1577019872) ? ((cK968.K[2] + 714) ^ 165) - 1318589271 : iTraverse;
                    }
                    llIllIIlIIIllll2--;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int heightToItem4 = getHeightToItem(topVisibleIndex);
                int iTraverse2 = this.items[topVisibleIndex].traverse(llIllIIlIIIIlll, llIllIIlIIIIIlI - heightToItem4, llIllIIlIIIIlIl - heightToItem4, cK968.K[12] ^ 1055413694);
                if (iTraverse2 != cK968.K[9] - (-629296956)) {
                    int topVisibleIndex2 = getTopVisibleIndex(llIllIIlIIIIlIl + iTraverse2);
                    if (this.focusItemIndex != (((cK968.K[9] ^ 808) + 936) ^ (-1518188436)) && this.focusItemIndex > topVisibleIndex2) {
                        this.items[this.focusItemIndex].setFocus(((cK968.K[0] + 194) ^ 441) - 1240755557);
                        this.focusItemIndex = (-570463776) + cK968.K[13];
                    }
                    return iTraverse2;
                }
            }
        }
        if (llIllIIlIIIIlll == (cK968.K[6] ^ 368121810)) {
            int bottomVisibleIndex = getBottomVisibleIndex(llIllIIlIIIIlIl);
            if (this.focusItemIndex == (((cK968.K[15] ^ 262) + 4) ^ (-503729720))) {
                llIllIIlIIIlIlI = bottomVisibleIndex;
                int heightToItem5 = getHeightToItem(bottomVisibleIndex);
                llIllIIlIIIllIl = this.items[bottomVisibleIndex].traverse(llIllIIlIIIIlll, llIllIIlIIIIIlI - heightToItem5, llIllIIlIIIIlIl - heightToItem5, ((cK968.K[7] ^ 553) + 602) ^ 249688494);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                llIllIIlIIIlIlI = this.focusItemIndex;
                int llIllIIlIIIlIll = getHeightToItem(llIllIIlIIIlIlI);
                llIllIIlIIIllIl = this.items[llIllIIlIIIlIlI].traverse(llIllIIlIIIIlll, llIllIIlIIIIIlI - llIllIIlIIIlIll, llIllIIlIIIIlIl - llIllIIlIIIlIll, ((cK968.K[15] ^ 799) + 720) ^ 503729915);
            }
            if (llIllIIlIIIllIl != (((cK968.K[10] ^ 391) + 502) ^ 1926111554)) {
                if (this.focusItemIndex == (((cK968.K[5] ^ 574) + 734) ^ (-1168748024)) && this.items[llIllIIlIIIlIlI].isFocusable()) {
                    this.items[llIllIIlIIIlIlI].setFocus(cK968.K[7] ^ 249687420);
                    this.focusItemIndex = llIllIIlIIIlIlI;
                }
                return llIllIIlIIIllIl;
            }
            if (llIllIIlIIIlIlI < this.numOfItems - (((cK968.K[7] + 201) ^ 595) - 249687060)) {
                int llIllIIlIIIlIlI2 = llIllIIlIIIlIlI + 1;
                while (llIllIIlIIIlIlI2 <= bottomVisibleIndex) {
                    if (this.items[llIllIIlIIIlIlI2].isFocusable()) {
                        if (this.focusItemIndex != cK968.K[13] - 570463776) {
                            this.items[this.focusItemIndex].setFocus(((cK968.K[2] + 110) ^ 745) - 1318589311);
                        }
                        this.items[llIllIIlIIIlIlI2].setFocus(((cK968.K[7] ^ 748) + 697) ^ 249688651);
                        this.focusItemIndex = llIllIIlIIIlIlI2;
                        int llIllIIlIIIlIll2 = getHeightToItem(llIllIIlIIIlIlI2);
                        int llIllIIlIIIlIll3 = this.items[llIllIIlIIIlIlI2].traverse(llIllIIlIIIIlll, llIllIIlIIIIIlI - llIllIIlIIIlIll2, llIllIIlIIIIlIl - llIllIIlIIIlIll2, cK968.K[3] ^ 954838593);
                        return llIllIIlIIIlIll3 == ((cK968.K[2] + 230) ^ 977) - (-828894752) ? ((cK968.K[7] + 871) ^ 141) - 249688169 : llIllIIlIIIlIll3;
                    }
                    llIllIIlIIIlIlI2++;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                int llIllIIlIIIlIll4 = getHeightToItem(bottomVisibleIndex);
                int llIllIIlIIIlIll5 = this.items[bottomVisibleIndex].traverse(llIllIIlIIIIlll, llIllIIlIIIIIlI - llIllIIlIIIlIll4, llIllIIlIIIIlIl - llIllIIlIIIlIll4, ((cK968.K[10] ^ 984) + 912) ^ 221372968);
                if (llIllIIlIIIlIll5 != 978736856 + cK968.K[5]) {
                    int topVisibleIndex3 = getTopVisibleIndex(llIllIIlIIIIIlI + llIllIIlIIIlIll5);
                    if (this.focusItemIndex != cK968.K[9] - 1518186692 && this.focusItemIndex < topVisibleIndex3) {
                        this.items[this.focusItemIndex].setFocus(((cK968.K[5] ^ 598) + 452) ^ 1168747829);
                        this.focusItemIndex = cK968.K[12] ^ (-1055413695);
                    }
                    return llIllIIlIIIlIll5;
                }
            }
        }
        return cK968.K[9] ^ 1518186691;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v40, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Screen, javax.microedition.lcdui.Displayable
    public void showNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.showNotify();
        if (this.focusItemIndex == ((cK968.K[11] + 249) ^ 885) - 790947337) {
            this.focusItemIndex = cK968.K[4] ^ (-903688167);
            int llIllIIlIlIIIII = ((cK968.K[4] + 520) ^ 94) - 903688624;
            while (llIllIIlIlIIIII < this.numOfItems) {
                if (this.items[llIllIIlIlIIIII].isFocusable()) {
                    this.items[llIllIIlIlIIIII].setFocus(cK968.K[14] - 586648939);
                    this.focusItemIndex = llIllIIlIlIIIII;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
                llIllIIlIlIIIII++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        if (this.focusItemIndex >= 0) {
            int llIllIIlIIllllI = getHeightToItem(this.focusItemIndex);
            int height = llIllIIlIIllllI + this.items[this.focusItemIndex].getHeight();
            if (this.viewPortY <= llIllIIlIIllllI) {
                if (this.viewPortY + this.viewPortHeight < height) {
                    this.viewPortY = height - this.viewPortHeight;
                }
            } else {
                this.viewPortY = llIllIIlIIllllI;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }

    public void insert(int llIllIlIIIIlIII, Item llIllIlIIIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIllIlIIIIlIII != this.numOfItems) {
            verifyItemNum(llIllIlIIIIlIII);
        }
        verifyItem(llIllIlIIIIIlll);
        if (this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688138, ((cK968.K[4] + 520) ^ 94) - 903644652))) {
            ((FormUI) this.ui).insert(llIllIlIIIIlIII, llIllIlIIIIIlll);
        }
        if (this.numOfItems + (cK968.K[14] - 586648939) == this.items.length) {
            Item[] llIllIlIIIIlIlI = new Item[this.numOfItems + (cK968.K[5] - 1168746787)];
            System.arraycopy(this.items, cK968.K[4] - 903688166, llIllIlIIIIlIlI, cK968.K[7] ^ 249687421, this.numOfItems);
            this.items = llIllIlIIIIlIlI;
        }
        Item[] llIllIlIIIIIllI = this.items;
        System.arraycopy(llIllIlIIIIIllI, llIllIlIIIIlIII, llIllIlIIIIIllI, llIllIlIIIIlIII + (((cK968.K[12] ^ 401) + 864) ^ 1055414158), this.numOfItems - llIllIlIIIIlIII);
        this.items[llIllIlIIIIlIII] = llIllIlIIIIIlll;
        this.items[llIllIlIIIIlIII].setOwner(this);
        this.numOfItems += ((cK968.K[6] + 244) ^ 242) - 368121913;
        repaint();
    }

    public int getHeightToItem(int llIllIIIlIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIllIIIlIllllI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int llIllIIIllIIIIl = cK968.K[4] ^ 903688166;
        while (llIllIIIllIIIIl < llIllIIIlIlllll) {
            llIllIIIlIllllI += this.items[llIllIIIllIIIIl].getHeight();
            llIllIIIllIIIIl++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return llIllIIIlIllllI;
    }

    public void setItemStateListener(ItemStateListener llIllIIllllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.itemStateListener = llIllIIllllIlIl;
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public int getWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return super.getWidth();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public Vector getCommands() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Vector llIllIIIlIIIIII = super.getCommands();
        if (this.focusItemIndex < 0) {
            return llIllIIIlIIIIII;
        }
        Item item = this.items[this.focusItemIndex];
        Vector llIllIIIlIIIIlI = item.commands;
        if (llIllIIIlIIIIlI.isEmpty()) {
            return llIllIIIlIIIIII;
        }
        Vector llIllIIIlIIIlIl = new Vector();
        int llIllIIIlIIIlII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (llIllIIIlIIIlII < llIllIIIlIIIIII.size()) {
            llIllIIIlIIIlIl.add(llIllIIIlIIIIII.elementAt(llIllIIIlIIIlII));
            llIllIIIlIIIlII++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int llIllIIIlIIIlII2 = cK968.K[4] ^ 903688166;
        while (llIllIIIlIIIlII2 < llIllIIIlIIIIlI.size()) {
            llIllIIIlIIIlIl.add(((Command) llIllIIIlIIIIlI.elementAt(llIllIIIlIIIlII2)).getItemCommand(item));
            llIllIIIlIIIlII2++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return llIllIIIlIIIlIl;
    }

    public void delete(int llIllIlIIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        verifyItemNum(llIllIlIIlIIIll);
        if (this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688138, ((cK968.K[4] + 520) ^ 94) - 903644652))) {
            ((FormUI) this.ui).delete(llIllIlIIlIIIll);
        }
        this.items[llIllIlIIlIIIll].setOwner((Screen) null);
        System.arraycopy(this.items, llIllIlIIlIIIll + (cK968.K[14] - 586648939), this.items, llIllIlIIlIIIll, (this.numOfItems - llIllIlIIlIIIll) - (cK968.K[5] - 1168746790));
        this.numOfItems -= cK968.K[4] - 903688165;
        repaint();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v36, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v44, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Displayable
    public void pointerPressed(int llIllIIlIllIlll, int llIllIIlIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIllIIlIllIlIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if (getTicker() != null) {
            llIllIIlIllIlIl += getTicker().getHeight();
        }
        if (getTitle() != null && !getTitle().isEmpty()) {
            llIllIIlIllIlIl += new class_w(getTitle()).b() + (cK968.K[4] ^ 903688167);
        }
        int llIllIIlIllIlII = (llIllIIlIllIllI - llIllIIlIllIlIl) + this.viewPortY;
        if (llIllIIlIllIlII < 0) {
            return;
        }
        int llIllIIlIllIIll = ((cK968.K[4] + 520) ^ 94) - 903688624;
        int llIllIIlIlllIIl = cK968.K[14] - 586648940;
        while (llIllIIlIlllIIl < this.numOfItems) {
            TextField textField = this.items[llIllIIlIlllIIl];
            int height = textField.getHeight();
            if (llIllIIlIllIlII >= llIllIIlIllIIll && llIllIIlIllIlII < llIllIIlIllIIll + height) {
                if (textField.isFocusable() && this.focusItemIndex != llIllIIlIlllIIl) {
                    if (this.focusItemIndex >= 0 && this.focusItemIndex < this.numOfItems) {
                        this.items[this.focusItemIndex].setFocus(cK968.K[5] - 1168746791);
                    }
                    textField.setFocus(cK968.K[4] - 903688165);
                    this.focusItemIndex = llIllIIlIlllIIl;
                    fireItemStateListener();
                    repaint();
                }
                textField.pointerPressed(llIllIIlIllIlll, llIllIIlIllIlII - llIllIIlIllIIll);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
                return;
            }
            llIllIIlIllIIll += height;
            llIllIIlIlllIIl++;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public int append(String llIllIlIIlIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIllIlIIlIlIIl == null) {
            throw new NullPointerException();
        }
        if (this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688138, ((cK968.K[4] + 520) ^ 94) - 903644652))) {
            ((FormUI) this.ui).append(new StringItem((String) null, llIllIlIIlIlIIl));
        }
        return append(new StringItem((String) null, llIllIlIIlIlIIl));
    }

    @Override // javax.microedition.lcdui.Screen
    public int paintContent(Graphics llIllIIlllIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIllIIlllIIllI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int llIllIIlllIlIIl = cK968.K[4] ^ 903688166;
        while (llIllIIlllIlIIl < this.numOfItems) {
            int llIllIIlllIlIlI = this.items[llIllIIlllIlIIl].paint(llIllIIlllIIlll);
            llIllIIlllIIlll.translate(((cK968.K[4] + 520) ^ 94) - 903688624, llIllIIlllIlIlI);
            llIllIIlllIIllI += llIllIIlllIlIlI;
            llIllIIlllIlIIl++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        llIllIIlllIIlll.translate(cK968.K[14] - 586648940, -llIllIIlllIIllI);
        return llIllIIlllIIllI;
    }

    @Override // javax.microedition.lcdui.Screen, javax.microedition.lcdui.Displayable
    public void keyPressed(int llIllIIlIlIIllI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.focusItemIndex != ((cK968.K[11] + 249) ^ 885) - 790947336) {
            if (Display.getGameAction(llIllIIlIlIIllI) == (cK968.K[4] ^ 903688174)) {
                this.items[this.focusItemIndex].select();
                fireItemStateListener();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                this.items[this.focusItemIndex].keyPressed(llIllIIlIlIIllI);
            }
        }
        super.keyPressed(llIllIIlIlIIllI);
    }

    public int getBottomVisibleIndex(int llIllIIIllIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIllIIIllIlIlI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int llIllIIIllIllIl = cK968.K[4] ^ 903688166;
        while (llIllIIIllIllIl < this.numOfItems) {
            int height = llIllIIIllIlIlI + this.items[llIllIIIllIllIl].getHeight();
            llIllIIIllIlIlI = height;
            if (height > llIllIIIllIlIll) {
                return llIllIIIllIllIl;
            }
            llIllIIIllIllIl++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return this.numOfItems - (((cK968.K[4] + 520) ^ 94) - 903688623);
    }

    public void deleteAll() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688138, ((cK968.K[4] + 520) ^ 94) - 903644652))) {
            ((FormUI) this.ui).deleteAll();
        }
        int llIllIlIIIllllI = cK968.K[14] - 586648940;
        while (llIllIlIIIllllI < this.numOfItems) {
            this.items[llIllIlIIIllllI].setOwner((Screen) null);
            llIllIlIIIllllI++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        this.numOfItems = cK968.K[5] - 1168746791;
        repaint();
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -29123;
        sArr[1] = -11181;
        sArr[2] = 28164;
        sArr[3] = 28729;
        sArr[4] = 23634;
        sArr[5] = -30615;
        sArr[6] = 20012;
        sArr[7] = -28057;
        sArr[8] = 3653;
        sArr[9] = -5904;
        sArr[10] = -17496;
        sArr[11] = -21905;
        sArr[12] = 18425;
        sArr[13] = 18970;
        sArr[14] = -24239;
        sArr[15] = 10097;
        sArr[16] = -6642;
        sArr[17] = -17276;
        sArr[18] = -25089;
        sArr[19] = -24536;
        sArr[20] = -15293;
        sArr[21] = 24697;
        sArr[22] = -484;
        sArr[23] = 12919;
        sArr[24] = -16811;
        sArr[25] = 22784;
        sArr[26] = 31672;
        sArr[27] = -3455;
        sArr[28] = 8203;
        sArr[29] = -30198;
        sArr[30] = 8543;
        sArr[31] = -28830;
        sArr[32] = -31202;
        sArr[33] = 25716;
        sArr[34] = -14833;
        sArr[35] = 31000;
        sArr[36] = 32049;
        sArr[37] = -7924;
        sArr[38] = 25996;
        sArr[39] = 31558;
        sArr[40] = -6492;
        sArr[41] = -22515;
        sArr[42] = 31624;
        sArr[43] = 19149;
        sArr[44] = -94;
        sArr[45] = 25035;
        sArr[46] = 31104;
        sArr[47] = -4196;
        sArr[48] = -2395;
        sArr[49] = 13385;
        sArr[50] = -538;
        sArr[51] = 26813;
        sArr[52] = 9320;
        sArr[53] = -6037;
        sArr[54] = -14910;
        sArr[55] = 675;
        sArr[56] = 15979;
        sArr[57] = 22750;
        sArr[58] = -11200;
        sArr[59] = 31381;
        sArr[60] = -24651;
        sArr[61] = -7748;
        sArr[62] = 18831;
        sArr[63] = 20363;
        sArr[64] = 22192;
        sArr[65] = -4998;
        sArr[66] = -10761;
        sArr[67] = 4270;
        sArr[68] = -17313;
        sArr[69] = 12411;
        sArr[70] = -4686;
        sArr[71] = -21899;
        sArr[72] = -2503;
        sArr[73] = 14574;
        sArr[74] = 25614;
        sArr[75] = -32157;
        sArr[76] = -30844;
        sArr[77] = -18004;
        sArr[78] = -16033;
        sArr[79] = -4229;
        sArr[80] = 15940;
        sArr[81] = 25662;
        sArr[82] = -579;
        sArr[83] = -6014;
        sArr[84] = -19319;
        sArr[85] = 2215;
        sArr[86] = 19934;
        sArr[87] = -32097;
        sArr[88] = -31217;
        sArr[89] = -5950;
        sArr[90] = 13298;
        sArr[91] = -7623;
        sArr[92] = 26524;
        sArr[93] = -30323;
        sArr[94] = -32394;
        sArr[95] = 1910;
        sArr[96] = 28299;
        sArr[97] = -23441;
        sArr[98] = 30208;
        sArr[99] = -22363;
        sArr[100] = -23482;
        sArr[101] = -14210;
        sArr[102] = -16997;
        sArr[103] = 17020;
        sArr[104] = -6574;
        sArr[105] = 18683;
        sArr[106] = -23561;
        sArr[107] = -21826;
        sArr[108] = -10260;
        sArr[109] = 4605;
        sArr[110] = 22854;
        sArr[111] = -14490;
        sArr[112] = -12711;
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
