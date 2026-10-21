package nro;

import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.az, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/az.class */
public final class C0026az {
    public static C0026az a;
    public static String am;
    public static C0026az b;
    public static C0026az c;
    public String X;
    public static C0026az d;
    public static C0026az e;
    public static C0026az f;
    public static C0026az g;
    public static C0026az h;
    public static C0026az i;
    private static int[] by;
    public static C0026az j;
    public static C0026az k;
    public static C0026az l;
    public static final int ev;
    public static C0026az m;
    public static C0026az n;
    public static C0026az o;
    public static C0026az p;
    public static C0026az q;
    public static C0026az r;
    public static C0026az s;
    public static C0026az t;
    public static C0026az u;
    public static C0026az v;
    public static C0026az w;
    public static C0026az x;
    public Image F;
    public static C0026az y;
    public static C0026az z;
    public static C0026az A;
    public static C0026az B;
    public static C0026az C;
    public static C0026az D;
    public static C0026az E;

    /* JADX INFO: renamed from: F, reason: collision with other field name */
    public static C0026az f177F;
    public int ea;
    public static C0026az G;
    public static C0026az H;
    public static C0026az I;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public int[][] f178j;
    public String an;
    public static C0026az J;
    public static C0026az K;
    public static C0026az L;
    public int dW;
    public static C0026az M;
    public static C0026az N;

    private static void ep() {
        by = new int[11];
        by[0] = ((((57 + 86) - 122) + 192) ^ (((22 + 9) - (-80)) + 70)) & (((115 ^ 35) ^ (189 ^ 141)) ^ (-" ".length()));
        by[1] = (30 ^ 126) ^ (57 ^ 93);
        by[2] = " ".length();
        by[3] = "  ".length();
        by[4] = "   ".length();
        by[5] = -" ".length();
        by[6] = (51 ^ 4) ^ (108 ^ 79);
        by[7] = 142 ^ 132;
        by[8] = (((63 + 61) - 91) + 97) ^ (((25 + 91) - 75) + 97);
        by[9] = (((175 + 136) - 187) + 102) ^ (((103 + 42) - 52) + 101);
        by[10] = (-((-29106) & 30709)) & (-9) & 574926539;
    }

    public final void a(aA aAVar, String str, int i2, int i3, int i4, C0026az c0026az) {
        b(aAVar, str, i2, i3, i4, c0026az);
    }

    public final void b(aA aAVar, String str, int i2, int i3, int i4, C0026az c0026az) {
        int length = str.length();
        int iD = i4 == 0 ? i2 : i4 == ((by[2] ^ ev) ^ ev) ? i2 - d(str) : i2 - (d(str) >> ((by[2] ^ ev) ^ ev));
        for (int i5 = (by[0] ^ ev) ^ ev; i5 < length; i5++) {
            int iIndexOf = this.X.indexOf(str.charAt(i5));
            int i6 = iIndexOf;
            if (iIndexOf == ((by[5] ^ ev) ^ ev)) {
                i6 = (by[0] ^ ev) ^ ev;
            }
            if (i6 >= 0) {
                if (!C0073cs.aJ) {
                    aAVar.b(c0026az.F, this.f178j[i6][(by[0] ^ ev) ^ ev], this.f178j[i6][(by[2] ^ ev) ^ ev], this.f178j[i6][(by[3] ^ ev) ^ ev], this.f178j[i6][(by[4] ^ ev) ^ ev], (by[0] ^ ev) ^ ev, iD + ((by[2] ^ ev) ^ ev), i3, (by[6] ^ ev) ^ ev);
                    aAVar.b(c0026az.F, this.f178j[i6][(by[0] ^ ev) ^ ev], this.f178j[i6][(by[2] ^ ev) ^ ev], this.f178j[i6][(by[3] ^ ev) ^ ev], this.f178j[i6][(by[4] ^ ev) ^ ev], (by[0] ^ ev) ^ ev, iD, i3 + ((by[2] ^ ev) ^ ev), (by[6] ^ ev) ^ ev);
                }
                aAVar.b(this.F, this.f178j[i6][(by[0] ^ ev) ^ ev], this.f178j[i6][(by[2] ^ ev) ^ ev], this.f178j[i6][(by[3] ^ ev) ^ ev], this.f178j[i6][(by[4] ^ ev) ^ ev], (by[0] ^ ev) ^ ev, iD, i3, (by[6] ^ ev) ^ ev);
            }
            iD += this.f178j[i6][(by[3] ^ ev) ^ ev] + this.dW;
        }
    }

    public final int k() {
        return this.ea;
    }

    public final String[] a(String str, int i2) {
        cT cTVar = new cT(Y.b("\u001e9\u0007\t\r"));
        String string = "";
        int length = (by[0] ^ ev) ^ ev;
        while (length < str.length()) {
            if (str.charAt(length) == ((by[7] ^ ev) ^ ev) || str.charAt(length) == ((by[8] ^ ev) ^ ev)) {
                cTVar.addElement(string);
                string = "";
            } else {
                string = new StringBuffer().append(String.valueOf(string)).append(str.charAt(length)).toString();
                if (d(string) > i2) {
                    int length2 = string.length() - ((by[2] ^ ev) ^ ev);
                    while (length2 >= 0 && string.charAt(length2) != ((by[9] ^ ev) ^ ev)) {
                        length2--;
                    }
                    if (length2 < 0) {
                        length2 = string.length() - ((by[2] ^ ev) ^ ev);
                    }
                    cTVar.addElement(string.substring((by[0] ^ ev) ^ ev, length2));
                    length = (length - (string.length() - length2)) + ((by[2] ^ ev) ^ ev);
                    string = "";
                }
                if (length == str.length() - ((by[2] ^ ev) ^ ev) && !string.trim().equals("")) {
                    cTVar.addElement(string);
                }
            }
            length++;
        }
        String[] strArr = new String[cTVar.size()];
        for (int i3 = (by[0] ^ ev) ^ ev; i3 < cTVar.size(); i3++) {
            strArr[i3] = cTVar.elementAt(i3).toString();
        }
        return strArr;
    }

    public C0026az(String str, String str2, String str3, int i2) {
        try {
            this.X = str;
            this.dW = i2;
            this.an = str2;
            this.F = bQ.b(this.an);
            try {
                DataInputStream dataInputStream = new DataInputStream(aD.b(str3));
                this.f178j = new int[dataInputStream.readShort()][];
                for (int i3 = (by[0] ^ ev) ^ ev; i3 < this.f178j.length; i3++) {
                    this.f178j[i3] = new int[(by[1] ^ ev) ^ ev];
                    this.f178j[i3][(by[0] ^ ev) ^ ev] = dataInputStream.readShort();
                    this.f178j[i3][(by[2] ^ ev) ^ ev] = dataInputStream.readShort();
                    this.f178j[i3][(by[3] ^ ev) ^ ev] = dataInputStream.readShort();
                    this.f178j[i3][(by[4] ^ ev) ^ ev] = dataInputStream.readShort();
                    this.ea = this.f178j[i3][(by[4] ^ ev) ^ ev];
                }
            } catch (Exception e2) {
                try {
                    ((DataInputStream) null).close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
        } catch (Exception e4) {
            e4.printStackTrace();
            System.out.println(new StringBuffer().append(Y.b("\u0018\u0014\u0006\u0013H\u0001\u0013\u001b\tO")).append(str2).toString());
        }
    }

    public final int d(String str) {
        int i2 = (by[0] ^ ev) ^ ev;
        for (int i3 = (by[0] ^ ev) ^ ev; i3 < str.length(); i3++) {
            int iIndexOf = this.X.indexOf(str.charAt(i3));
            int i4 = iIndexOf;
            if (iIndexOf == ((by[5] ^ ev) ^ ev)) {
                i4 = (by[0] ^ ev) ^ ev;
            }
            i2 += this.f178j[i4][(by[3] ^ ev) ^ ev] + this.dW;
        }
        return i2;
    }

    public final void a(aA aAVar, String str, int i2, int i3, int i4) {
        b(aAVar, str, i2, i3, (by[3] ^ ev) ^ ev);
    }

    public final void b(aA aAVar, String str, int i2, int i3, int i4) {
        int length = str.length();
        int iD = i4 == 0 ? i2 : i4 == ((by[2] ^ ev) ^ ev) ? i2 - d(str) : i2 - (d(str) >> ((by[2] ^ ev) ^ ev));
        for (int i5 = (by[0] ^ ev) ^ ev; i5 < length; i5++) {
            int iIndexOf = this.X.indexOf(str.charAt(i5));
            int i6 = iIndexOf;
            if (iIndexOf == ((by[5] ^ ev) ^ ev)) {
                i6 = (by[0] ^ ev) ^ ev;
            }
            if (i6 >= 0) {
                aAVar.b(this.F, this.f178j[i6][(by[0] ^ ev) ^ ev], this.f178j[i6][(by[2] ^ ev) ^ ev], this.f178j[i6][(by[3] ^ ev) ^ ev], this.f178j[i6][(by[4] ^ ev) ^ ev], (by[0] ^ ev) ^ ev, iD, i3, (by[6] ^ ev) ^ ev);
            }
            iD += this.f178j[i6][(by[3] ^ ev) ^ ev] + this.dW;
        }
    }

    static {
        ep();
        am = Y.b("HE_U[QGY_MWLEOOH7J@KT[]45\u000e\u0013F(FVJ6SDOA_\u0013\u008e\u0088Ỗ\u008dỆ\u008aỀổỆểỘŭỈộỖệỘ\n\u0016\nŶ\r\u008c\u009aỔổỌ\u0084ỘẩẦặẨ\u000e\u0012\u0006\u000e\u0085\u0089ẻņả\u001f\u0005\u000b\u0005\u000b\u001d\u009c\u009aẺ\u009bẪ\u009cẴạẺếẬǏẼẵẺẓẌ\u0018\u0004\u001c\u0014\u001c\u0010\u0088\u0096ẏĜẋǗẁẎẟẀẙ\u0003\u0016\u001e\u0095ẖẅẖẝ\u000f\u0019&©¥Ố¬ỈŷỞỉỚốỄ\u00adỌồỆọỄ'1+Ÿ0§¯ỒộỊ¥ỖẵẬảẮ#5'!¸¢ắŀắ8$$8 (»·ẼºẤ¡ẾẵẼẳẪǏẲẩẰẇẊ5#=;!;½±ẃĚẋǇẝẄẋẆẕ$71¨ẜẑẐẑ(8");
        B = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n*\u001c\u0002\fK\u0002\u0001\u000f"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n"), by[0]);
        E = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n*\f\u000b\u001d\u0000\\\u001f\u0006\u0012"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n"), by[0]);
        u = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n*\u0019\u000f\u0001\u0011\u0017A\u0018\u001b\t"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n"), by[0]);
        b = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n*\u0017\u0002\u0004\t\u001d\u0018F\u0005\u0000\u0000"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n"), by[0]);
        K = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n*\u0017\u0002\u0004\t\u001d\u0018F\u0005\u0000\u0000"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n"), by[0]);
        a = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n*\f\u0015\u0007\u0012\u001cA\u0018\u001b\t"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n"), by[0]);
        t = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n*\t\u0015\r\u0000\u001c]F\u0005\u0000\u0000"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n"), by[0]);
        q = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n*\t\u0015\r\u0000\u001cA\u0018\u001b\t"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n"), by[0]);
        j = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n*\b\b\u000b\u0010\u0001A\u0018\u001b\t"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n"), by[0]);
        M = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n*\u001b\t\u000e\n\u0011\u001a\u001b[\u001e\t\u000f"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X\n"), by[0]);
        f177F = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-XF\u0005\u0000\u0000"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X"), by[0]);
        m = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X7\u0017\u0002\u0012\rT\\\u001f\u0006\u0012"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X"), by[0]);
        J = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X7\u0012\u001c\u0002\r\u000b@A\u0018\u001b\t"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X"), by[0]);
        N = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X7\f\u000b\u000b\u0004\n\u0005A\u0018\u001b\t"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X"), by[0]);
        A = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X7\u0012\u001c\u0002\u0011K\u0002\u0001\u000f"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X"), by[0]);
        e = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X7\u0007\u000b\u0003F\u0015\u001c\b"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X"), by[0]);
        L = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X7\u0017\u0002\u0012\rK\u0002\u0001\u000f"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X"), by[0]);
        l = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X7\u0012\u001c\u0002\r\u000b\\\u001f\u0006\u0012"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X"), by[0]);
        d = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X7\u0002\u0006\u000e\u001c\u0000\\\u001f\u0006\u0012"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-X"), by[0]);
        p = new C0026az(am, Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-W\n[\u001e\t\u000f"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u001c\u0014\u0006\b\u0005\u0004-W\n"), by[5]);
        n = new C0026az(Y.b("HE_U[QGY_MWLE"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u0006\u0000\u0003\u0005\r\u0017-\u0016\r\u0019\u0002\b\u001fK\u0002\u0001\u000f"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u0006\u0000\u0003\u0005\r\u0017"), by[0]);
        f = new C0026az(Y.b("HE_U[QGY_MWLE"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u0006\u0000\u0003\u0005\r\u0017-\u001d\r\u0011@\u0017\u0006\u0002"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u0006\u0000\u0003\u0005\r\u0017"), by[0]);
        w = new C0026az(Y.b("HE_U[QGY_MWLE"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u0006\u0000\u0003\u0005\r\u0017-\b\u001a\u0010\u000b\tF\u0015\u001c\b"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u0006\u0000\u0003\u0005\r\u0017"), by[0]);
        z = new C0026az(Y.b("HE_U[QGY_MWLE"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u0006\u0000\u0003\u0005\r\u0017-\b\u001a\u0014\u0017I\u0018\u000b\u0015"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u0006\u0000\u0003\u0005\r\u0017"), by[0]);
        g = new C0026az(Y.b("HE_U[QGY_MWLE"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u0006\u0000\u0003\u0005\r\u0017-\u0000\u001a\u0014\u0000\u0000\rK\u0002\u0001\u000f"), Y.b("G\u0018\u0017\u0001\u0007\u000b\u0006@\u0006\u0000\u0003\u0005\r\u0017"), by[0]);
        k = f;
        s = u;
        G = n;
        x = w;
        h = g;
        c = m;
        H = e;
        I = N;
        r = l;
        i = A;
        C = N;
        D = t;
        y = d;
        o = q;
        v = m;
        ev = by[10];
    }
}
