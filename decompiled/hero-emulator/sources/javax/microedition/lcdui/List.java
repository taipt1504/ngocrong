package javax.microedition.lcdui;

import emu.cK968;
import emu.class_w;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.ListUI;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/List.class */
public class List extends Screen implements Choice {
    public /* synthetic */ Command selCommand;
    public /* synthetic */ ChoiceGroup choiceGroup;
    public /* synthetic */ int initialPressedItem;
    public static final /* synthetic */ Command SELECT_COMMAND;
    private static short[] fD = new short[61];

    @Override // javax.microedition.lcdui.Choice
    public void setFont(int lIIllIlIlIIIIl, Font lIIllIlIlIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.choiceGroup.setFont(lIIllIlIlIIIIl, lIIllIlIlIIIII);
        }
    }

    static {
        mS_i0(fD);
        SELECT_COMMAND = new Command("", 1, 0);
    }

    @Override // javax.microedition.lcdui.Choice
    public String getString(int lIIllIllIlIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688138, ((cK968.K[4] + 520) ^ 94) - 903644652))) {
            return this.choiceGroup.getString(lIIllIllIlIIlI);
        }
        String string = ((ListUI) this.ui).getString(lIIllIllIlIIlI);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return string;
    }

    @Override // javax.microedition.lcdui.Choice
    public void setSelectedIndex(int lIIllIlIIIllII, boolean lIIllIlIIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.choiceGroup.setSelectedIndex(lIIllIlIIIllII, lIIllIlIIIlIll);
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
        } else {
            this.choiceGroup.deleteAll();
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public boolean isSelected(int lIIllIllIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.choiceGroup.isSelected(lIIllIllIIIIII);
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
        if (!this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688138, ((cK968.K[4] + 520) ^ 94) - 903644652))) {
            return this.choiceGroup.getSelectedIndex();
        }
        int selectedIndex = ((ListUI) this.ui).getSelectedIndex();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return selectedIndex;
    }

    @Override // javax.microedition.lcdui.Choice
    public int getFitPolicy() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.choiceGroup.getFitPolicy();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v7, types: [boolean, int] */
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
    public List(String lIIlllIIIIlIIl, int lIIlllIIIIlIII, String[] lIIlllIIIIIlll, Image[] lIIlllIIIIIllI) {
        super(lIIlllIIIIlIIl);
        super.setUI(DeviceFactory.getDevice().getUIFactory().createListUI(this));
        if (this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688138, ((cK968.K[4] + 520) ^ 94) - 903644652))) {
            for (int lIIlllIIIIllII = cK968.K[14] - 586648940; lIIlllIIIIllII < lIIlllIIIIIlll.length; lIIlllIIIIllII++) {
                if (lIIlllIIIIIllI == null) {
                    append(lIIlllIIIIIlll[lIIlllIIIIllII], (Image) null);
                } else {
                    append(lIIlllIIIIIlll[lIIlllIIIIllII], lIIlllIIIIIllI[lIIlllIIIIllII]);
                }
            }
            this.choiceGroup = new ChoiceGroup((String) null, lIIlllIIIIlIII, lIIlllIIIIIlll, lIIlllIIIIIllI, cK968.K[5] - 1168746791);
        } else if (lIIlllIIIIlIII == cK968.K[4] - 903688163) {
            this.choiceGroup = new ChoiceGroup((String) null, cK968.K[7] ^ 249687422, lIIlllIIIIIlll, lIIlllIIIIIllI, ((cK968.K[12] ^ 401) + 864) ^ 1055414159);
            for (int lIIlllIIIIlIll = ((cK968.K[6] + 244) ^ 242) - 368121914; lIIlllIIIIlIll < size(); lIIlllIIIIlIll++) {
                set(lIIlllIIIIlIll, getString(lIIlllIIIIlIll), (Image) null);
            }
        } else {
            this.choiceGroup = new ChoiceGroup((String) null, lIIlllIIIIlIII, lIIlllIIIIIlll, lIIlllIIIIIllI);
        }
        this.choiceGroup.setOwner(this);
        this.choiceGroup.setFocus(((cK968.K[6] + 388) ^ 247) - 368122286);
        this.selCommand = SELECT_COMMAND;
        this.initialPressedItem = (-1518186692) + cK968.K[9];
    }

    @Override // javax.microedition.lcdui.Displayable
    public void pointerReleased(int lIIllIIllIIIII, int lIIllIIlIlllll) throws Throwable {
        int lIIllIIllIIIII2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Ticker ticker = getTicker();
        if (ticker != null) {
            lIIllIIlIlllll -= ticker.getHeight();
        }
        int lIIllIIlIlllll2 = (lIIllIIlIlllll - new class_w(getTitle()).b()) - 1;
        if (lIIllIIlIlllll2 < 0 || lIIllIIlIlllll2 >= this.viewPortHeight || this.choiceGroup.choiceType != ((cK968.K[11] + 249) ^ 885) - 790947332 || (lIIllIIllIIIII2 = this.choiceGroup.getItemIndexAt(lIIllIIllIIIII, lIIllIIlIlllll2 + this.viewPortY)) == (cK968.K[4] ^ (-903688167)) || lIIllIIllIIIII2 != this.initialPressedItem || super.getCommandListener() == null || this.choiceGroup.choiceType != ((cK968.K[4] + 520) ^ 94) - 903688621) {
            return;
        }
        super.getCommandListener().commandAction(SELECT_COMMAND, this);
    }

    @Override // javax.microedition.lcdui.Screen
    public int paintContent(Graphics lIIllIIlIlIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.choiceGroup.paint(lIIllIIlIlIlII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean, int] */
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
    public List(String lIIlllIIIlIlll, int lIIlllIIIlIllI) {
        super(lIIlllIIIlIlll);
        super.setUI(DeviceFactory.getDevice().getUIFactory().createListUI(this));
        if (lIIlllIIIlIllI != ((cK968.K[11] + 249) ^ 885) - 790947332 && lIIlllIIIlIllI != (cK968.K[4] ^ 903688164) && lIIlllIIIlIllI != ((cK968.K[4] + 520) ^ 94) - 903688623) {
            throw new IllegalArgumentException(mS(cK968.K[14] - 586648896, cK968.K[5] - 1168746774, cK968.K[4] - 903643335));
        }
        if (lIIlllIIIlIllI == (cK968.K[7] ^ 249687422)) {
            this.choiceGroup = new ChoiceGroup((String) null, ((cK968.K[12] ^ 401) + 864) ^ 1055414156, ((cK968.K[6] + 244) ^ 242) - 368121914);
        } else {
            this.choiceGroup = new ChoiceGroup((String) null, lIIlllIIIlIllI);
        }
        this.choiceGroup.setOwner(this);
        this.choiceGroup.setFocus(((cK968.K[6] + 388) ^ 247) - 368122286);
        this.selCommand = SELECT_COMMAND;
        this.initialPressedItem = (-1518186692) + cK968.K[9];
    }

    @Override // javax.microedition.lcdui.Choice
    public Image getImage(int lIIllIlllIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.choiceGroup.getImage(lIIllIlllIIIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public void delete(int lIIllIllllIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.choiceGroup.delete(lIIllIllllIIll);
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public Font getFont(int lIIllIlllIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.choiceGroup.getFont(lIIllIlllIIlll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public void set(int lIIllIlIlIlllI, String lIIllIlIllIIIl, Image lIIllIlIllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.choiceGroup.set(lIIllIlIlIlllI, lIIllIlIllIIIl, lIIllIlIllIIII);
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void setTicker(Ticker lIIllIlIIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.setTicker(lIIllIlIIIIlII);
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void setTitle(String lIIllIIllllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.setTitle(lIIllIIllllllI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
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
    @Override // javax.microedition.lcdui.Screen
    public int traverse(int lIIllIIIllllIl, int lIIllIIIllllII, int lIIllIIIlllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIllIIIllllIl2 = this.choiceGroup.traverse(lIIllIIIllllIl, lIIllIIIllllII, lIIllIIIlllIll, ((cK968.K[11] + 249) ^ 885) - 790947334);
        if (lIIllIIIllllIl2 != (cK968.K[4] ^ 1243795481)) {
            return lIIllIIIllllIl2;
        }
        int i2 = ((cK968.K[4] + 520) ^ 94) - 903688624;
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return i2;
    }

    @Override // javax.microedition.lcdui.Screen, javax.microedition.lcdui.Displayable
    public void keyPressed(int lIIllIIllllIII) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (Display.getGameAction(lIIllIIllllIII) != ((cK968.K[11] + 249) ^ 885) - 790947327 || !this.choiceGroup.select() || super.getCommandListener() == null || this.choiceGroup.choiceType != (cK968.K[4] ^ 903688165)) {
            super.keyPressed(lIIllIIllllIII);
            return;
        }
        super.getCommandListener().commandAction(this.selCommand, this);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public int append(String lIIllIlllllIll, Image lIIllIlllllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688138, ((cK968.K[4] + 520) ^ 94) - 903644652))) {
            return this.choiceGroup.append(lIIllIlllllIll, lIIllIlllllIlI);
        }
        int iAppend = ((ListUI) this.ui).append(lIIllIlllllIll, lIIllIlllllIlI);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return iAppend;
    }

    @Override // javax.microedition.lcdui.Choice
    public void setFitPolicy(int lIIllIlIlIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.choiceGroup.setFitPolicy(lIIllIlIlIlIII);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Displayable
    public void pointerPressed(int i, int i2) {
        int itemIndexAt;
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
        Ticker ticker = getTicker();
        if (ticker != null) {
            i2 -= ticker.getHeight();
        }
        int iB = (i2 - new class_w(getTitle()).b()) - 1;
        if (iB < 0 || iB >= this.viewPortHeight || (itemIndexAt = this.choiceGroup.getItemIndexAt(i, iB + this.viewPortY)) == ((cK968.K[11] + 249) ^ 885) - 790947336) {
            return;
        }
        if (this.choiceGroup.choiceType == (cK968.K[4] ^ 903688164)) {
            if (isSelected(itemIndexAt)) {
                z = cK968.K[14] - 586648940;
            } else {
                i3 = ((cK968.K[4] + 520) ^ 94) - 903688623;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    z = i3;
                    throw null;
                }
            }
            z = i3;
            setSelectedIndex(itemIndexAt, z);
            int i6 = cK968.K[1];
            if (((i6 * (i6 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            setSelectedIndex(itemIndexAt, cK968.K[5] - 1168746790);
        }
        this.initialPressedItem = itemIndexAt;
    }

    @Override // javax.microedition.lcdui.Displayable
    public void removeCommand(Command lIIllIlIlllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.removeCommand(lIIllIlIlllIlI);
        }
    }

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
        if (this.ui.getClass().getName().equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688138, ((cK968.K[4] + 520) ^ 94) - 903644652))) {
            return;
        }
        int selectedIndex = getSelectedIndex();
        int heightToItem = this.choiceGroup.getHeightToItem(selectedIndex);
        int lIIllIIlIIlIII = heightToItem;
        if (selectedIndex >= 0) {
            lIIllIIlIIlIII = heightToItem + this.choiceGroup.getItemHeight(selectedIndex);
        }
        if (this.viewPortY > heightToItem) {
            this.viewPortY = heightToItem;
        } else if (this.viewPortY + this.viewPortHeight < lIIllIIlIIlIII) {
            this.viewPortY = lIIllIIlIIlIII - this.viewPortHeight;
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public void insert(int lIIllIllIIlIlI, String lIIllIllIIlIIl, Image lIIllIllIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.choiceGroup.insert(lIIllIllIIlIlI, lIIllIllIIlIIl, lIIllIllIIlIII);
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public void setSelectedFlags(boolean[] lIIllIlIIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.choiceGroup.setSelectedFlags(lIIllIlIIlIIll);
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public int size() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.choiceGroup.size();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Choice
    public int getSelectedFlags(boolean[] lIIllIllIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.choiceGroup.getSelectedFlags(lIIllIllIllIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setSelectCommand(Command lIIllIlIIllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.selCommand = lIIllIlIIllIIl;
            ((ListUI) this.ui).setSelectCommand(lIIllIlIIllIIl);
        }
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
        sArr[38] = 13708;
        sArr[39] = 19270;
        sArr[40] = -4444;
        sArr[41] = 24589;
        sArr[42] = 31624;
        sArr[43] = 19149;
        sArr[44] = 18391;
        sArr[45] = 27095;
        sArr[46] = -5844;
        sArr[47] = 26408;
        sArr[48] = 13907;
        sArr[49] = -31579;
        sArr[50] = -4542;
        sArr[51] = -14233;
        sArr[52] = -4868;
        sArr[53] = -16168;
        sArr[54] = -27303;
        sArr[55] = -5358;
        sArr[56] = 3802;
        sArr[57] = 10305;
        sArr[58] = 17341;
        sArr[59] = -13566;
        sArr[60] = -22746;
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
