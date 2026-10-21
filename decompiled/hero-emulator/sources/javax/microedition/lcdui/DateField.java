package javax.microedition.lcdui;

import emu.cK968;
import emu.class_i;
import emu.class_j;
import emu.classz;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/DateField.class */
public class DateField extends Item {
    public /* synthetic */ int mode;
    public /* synthetic */ class_i dateCanvas;
    public /* synthetic */ ChoiceGroup dateTime;
    public static /* synthetic */ Command backCommand;
    public /* synthetic */ CommandListener dateTimeListener;
    public static final /* synthetic */ int TIME;
    public /* synthetic */ Date date;
    public static final /* synthetic */ int DATE;
    public /* synthetic */ String label;
    public static /* synthetic */ Command saveCommand;
    public /* synthetic */ classz timeCanvas;
    public /* synthetic */ Date time;
    public static final /* synthetic */ int DATE_TIME;
    private static short[] fD = new short[23];

    public void setDate(Date lIlIlllIIIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.date = lIlIlllIIIIIIll;
            updateDateTimeString();
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int traverse(int lIlIllIllIllIll, int lIlIllIllIllIlI, int lIlIllIllIllIIl, boolean lIlIllIllIllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.dateTime.traverse(lIlIllIllIllIll, lIlIllIllIllIlI, lIlIllIllIllIIl, lIlIllIllIllIII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [boolean, int] */
    public void setInputMode(int lIlIllIlllllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIlIllIlllllIlI <= 0 || lIlIllIlllllIlI > ((cK968.K[11] + 249) ^ 885) - 790947332) {
            throw new IllegalArgumentException();
        }
        this.mode = lIlIllIlllllIlI;
        this.dateTime = new ChoiceGroup(this.label, cK968.K[4] ^ 903688165, ((cK968.K[4] + 520) ^ 94) - 903688624);
        if ((lIlIllIlllllIlI & (cK968.K[14] - 586648939)) != 0) {
            this.dateTime.append(mS(cK968.K[5] - 1168746791, cK968.K[4] - 903688160, cK968.K[7] ^ 249644431), (Image) null);
        }
        if ((lIlIllIlllllIlI & (((cK968.K[12] ^ 401) + 864) ^ 1055414157)) != 0) {
            this.dateTime.append(mS(((cK968.K[6] + 244) ^ 242) - 368121908, ((cK968.K[6] + 388) ^ 247) - 368122281, (-1518143219) + cK968.K[9]), (Image) null);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int paint(Graphics lIlIllIllllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.paintContent(lIlIllIllllIIII);
        lIlIllIllllIIII.translate(((cK968.K[11] + 249) ^ 885) - 790947335, super.getHeight());
        this.dateTime.paint(lIlIllIllllIIII);
        lIlIllIllllIIII.translate(cK968.K[4] ^ 903688166, -super.getHeight());
        return getHeight();
    }

    @Override // javax.microedition.lcdui.Item
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return super.getHeight() + this.dateTime.getHeight();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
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

    public String formatTime() {
        String strMS;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.time == null) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947329, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903645152);
        }
        Calendar lIlIllIlIllllll = Calendar.getInstance();
        lIlIllIlIllllll.setTime(this.time);
        int lIlIllIlIlllllI = lIlIllIlIllllll.get(cK968.K[14] - 586648929);
        int lIlIllIlIllllIl = lIlIllIlIllllll.get(cK968.K[5] - 1168746779);
        StringBuilder sbAppend = new StringBuilder().append(Integer.toString(lIlIllIlIlllllI)).append(mS(cK968.K[4] - 903688154, cK968.K[7] ^ 249687420, ((cK968.K[12] ^ 401) + 864) ^ 1055456960));
        if (lIlIllIlIllllIl < ((cK968.K[6] + 244) ^ 242) - 368121904) {
            strMS = mS(((cK968.K[6] + 388) ^ 247) - 368122274, (-1518186690) + cK968.K[9], cK968.K[3] ^ 954795829);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            strMS = "";
        }
        return sbAppend.append(strMS).append(lIlIllIlIllllIl).toString();
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Item
    public boolean select() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.dateTime.select();
        if (this.dateTime.getSelectedIndex() != 0 || (this.mode & (((cK968.K[11] + 249) ^ 885) - 790947334)) == 0) {
            if (this.time != null) {
                this.timeCanvas.a(this.time);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                Calendar calendar = Calendar.getInstance();
                calendar.set(cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903686654);
                calendar.set(cK968.K[14] - 586648938, cK968.K[5] - 1168746791);
                calendar.set(cK968.K[4] - 903688161, cK968.K[7] ^ 249687420);
                calendar.set(((cK968.K[12] ^ 401) + 864) ^ 1055414148, ((cK968.K[6] + 244) ^ 242) - 368121902);
                calendar.set(((cK968.K[6] + 388) ^ 247) - 368122275, (-1518186691) + cK968.K[9]);
                calendar.set(cK968.K[3] ^ 954838604, cK968.K[13] - 570463775);
                this.timeCanvas.a(calendar.getTime());
            }
            getOwner().currentDisplay.setCurrent(this.timeCanvas);
        } else {
            if (this.date != null) {
                this.dateCanvas.a(this.date);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                this.dateCanvas.a(new Date());
            }
            getOwner().currentDisplay.setCurrent(this.dateCanvas);
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return ((cK968.K[2] + 714) ^ 165) - 1318589270;
    }

    public int getInputMode() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.mode;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String formatDate() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.date == null) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903645374);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this.date);
        int i2 = calendar.get(cK968.K[14] - 586648935);
        int lIlIllIllIIlIll = calendar.get(cK968.K[5] - 1168746789) + (cK968.K[4] - 903688165);
        return Integer.toString(i2) + mS(((cK968.K[12] ^ 401) + 864) ^ 1055414145, ((cK968.K[6] + 244) ^ 242) - 368121913, ((cK968.K[6] + 388) ^ 247) - 368078614) + lIlIllIllIIlIll + mS((-1518186677) + cK968.K[9], cK968.K[3] ^ 954838592, cK968.K[13] - 570420102) + calendar.get(cK968.K[7] ^ 249687420);
    }

    public void updateDateTimeString() {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if ((this.mode & (((cK968.K[11] + 249) ^ 885) - 790947334)) != 0) {
            this.dateTime.set(cK968.K[4] ^ 903688166, formatDate(), (Image) null);
        }
        if ((this.mode & (((cK968.K[4] + 520) ^ 94) - 903688622)) != 0) {
            ChoiceGroup choiceGroup = this.dateTime;
            if ((this.mode & (cK968.K[14] - 586648939)) != 0) {
                i = cK968.K[5] - 1168746790;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i = cK968.K[4] - 903688166;
            }
            choiceGroup.set(i, formatTime(), (Image) null);
        }
    }

    static {
        mS_i0(fD);
        TIME = 2;
        DATE_TIME = 3;
        DATE = 1;
        saveCommand = new Command(mS(15, 4, 43767), 4, 0);
        backCommand = new Command(mS(19, 4, 43915), 2, 0);
    }

    public Date getDate() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.date;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public DateField(String lIlIlllIIIIllll, int lIlIlllIIIIlllI, TimeZone lIlIlllIIIIllIl) {
        super((String) null);
        this.dateTimeListener = new class_j(this);
        this.label = lIlIlllIIIIllll;
        setInputMode(lIlIlllIIIIlllI);
        this.dateCanvas = new class_i();
        this.dateCanvas.addCommand(saveCommand);
        this.dateCanvas.addCommand(backCommand);
        this.dateCanvas.setCommandListener(this.dateTimeListener);
        this.timeCanvas = new classz();
        this.timeCanvas.addCommand(saveCommand);
        this.timeCanvas.addCommand(backCommand);
        this.timeCanvas.setCommandListener(this.dateTimeListener);
    }

    public DateField(String lIlIlllIIIllIII, int lIlIlllIIIlIlll) {
        this(lIlIlllIIIllIII, lIlIlllIIIlIlll, (TimeZone) null);
    }

    @Override // javax.microedition.lcdui.Item
    public void setFocus(boolean lIlIllIlllIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.setFocus(lIlIllIlllIlIlI);
            this.dateTime.setFocus(lIlIllIlllIlIlI);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -25051;
        sArr[1] = -2978;
        sArr[2] = -12835;
        sArr[3] = -12190;
        sArr[4] = 27755;
        sArr[5] = -18360;
        sArr[6] = -526;
        sArr[7] = 12852;
        sArr[8] = -20854;
        sArr[9] = 6395;
        sArr[10] = 19439;
        sArr[11] = 31411;
        sArr[12] = 24550;
        sArr[13] = -9734;
        sArr[14] = -16066;
        sArr[15] = -28884;
        sArr[16] = 28232;
        sArr[17] = 17498;
        sArr[18] = -12809;
        sArr[19] = 16428;
        sArr[20] = 27694;
        sArr[21] = 26670;
        sArr[22] = -16887;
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
