package nro;

import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aX.class */
public final class aX {
    public int bH = (cf[0] ^ eZ) ^ eZ;
    public static byte[] j;
    public static final int eZ;
    private static int[] cf;

    public static Image a(String str) {
        Image imageCreateImage = null;
        String string = new StringBuffer().append(Y.b("G\r")).append(aA.bH).append(str).toString();
        try {
            DataInputStream dataInputStream = new DataInputStream("".getClass().getResourceAsStream(string));
            int iAvailable = dataInputStream.available();
            byte[] bArr = new byte[iAvailable];
            dataInputStream.read(bArr, (cf[0] ^ eZ) ^ eZ, iAvailable);
            aX aXVar = new aX();
            aXVar.bH = (cf[0] ^ eZ) ^ eZ;
            for (int i = (cf[0] ^ eZ) ^ eZ; i < bArr.length; i++) {
                byte b = bArr[i];
                byte[] bArr2 = j;
                int i2 = aXVar.bH;
                aXVar.bH = i2 + ((cf[1] ^ eZ) ^ eZ);
                byte b2 = (byte) ((bArr2[i2] & ((cf[2] ^ eZ) ^ eZ)) ^ (b & ((cf[2] ^ eZ) ^ eZ)));
                if (aXVar.bH >= j.length) {
                    aXVar.bH %= j.length;
                }
                bArr[i] = b2;
            }
            imageCreateImage = Image.createImage(bArr, (cf[0] ^ eZ) ^ eZ, iAvailable);
        } catch (IOException e) {
        } catch (IllegalArgumentException e2) {
        } catch (NullPointerException e3) {
        }
        if (imageCreateImage == null) {
            try {
                imageCreateImage = Image.createImage(string);
            } catch (IOException e4) {
                return null;
            }
        }
        return imageCreateImage;
    }

    private static void eT() {
        cf = new int[13];
        cf[0] = ((((104 + 116) - 178) + 90) ^ (((145 + 129) - 157) + 50)) & (((((87 + 24) - 70) + 95) ^ (((138 + 77) - 148) + 104)) ^ (-" ".length()));
        cf[1] = " ".length();
        cf[2] = ((58 + 133) - (-43)) + 21;
        cf[3] = 121 ^ 126;
        cf[4] = -(74 ^ 92);
        cf[5] = "  ".length();
        cf[6] = 200 ^ 196;
        cf[7] = "   ".length();
        cf[8] = (((88 + 35) - 56) + 84) ^ (((111 + 97) - 199) + 138);
        cf[9] = 74 ^ 79;
        cf[10] = (169 ^ 163) ^ (27 ^ 23);
        cf[11] = -((93 ^ 39) ^ (99 ^ 19));
        cf[12] = (-5152) & 574930079;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        eT();
        byte[] bArr = new byte[cf[3]];
        bArr[cf[0]] = cf[4];
        bArr[cf[1]] = cf[5];
        bArr[cf[5]] = cf[6];
        bArr[cf[7]] = cf[8];
        bArr[cf[8]] = cf[9];
        bArr[cf[9]] = cf[5];
        bArr[cf[10]] = cf[11];
        j = bArr;
        eZ = cf[12];
    }
}
