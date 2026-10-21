package javax.microedition.pki;

import emu.cK968;
import java.io.IOException;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/pki/CertificateException.class */
public class CertificateException extends IOException {
    public static final /* synthetic */ long serialVersionUID = 1;
    public /* synthetic */ Certificate certificate;
    public /* synthetic */ byte status;
    public static final /* synthetic */ byte NOT_YET_VALID = 6;
    public static final /* synthetic */ byte BROKEN_CHAIN = 11;
    public static final /* synthetic */ byte UNAUTHORIZED_INTERMEDIATE_CA = 4;
    public static final /* synthetic */ byte BAD_EXTENSIONS = 1;
    public static final /* synthetic */ byte UNRECOGNIZED_ISSUER = 8;
    public static final /* synthetic */ byte INAPPROPRIATE_KEY_USAGE = 10;
    public static final /* synthetic */ byte EXPIRED = 3;
    public static final /* synthetic */ byte UNSUPPORTED_PUBLIC_KEY_TYPE = 13;
    public static final /* synthetic */ byte ROOT_CA_EXPIRED = 12;
    public static final /* synthetic */ byte VERIFICATION_FAILED = 14;
    public static final /* synthetic */ byte UNSUPPORTED_SIGALG = 9;
    public static final /* synthetic */ byte SITENAME_MISMATCH = 7;
    public static final /* synthetic */ byte MISSING_SIGNATURE = 5;
    public static final /* synthetic */ byte CERTIFICATE_CHAIN_TOO_LONG = 2;

    public CertificateException(String lIlllIIIllIIlI, Certificate lIlllIIIllIIIl, byte lIlllIIIllIIII) {
        super(lIlllIIIllIIlI);
        this.certificate = lIlllIIIllIIIl;
        this.status = lIlllIIIllIIII;
    }

    public Certificate getCertificate() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.certificate;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public byte getReason() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.status;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public CertificateException(Certificate lIlllIIIllllII, byte lIlllIIIlllIll) {
        this.certificate = lIlllIIIllllII;
        this.status = lIlllIIIlllIll;
    }
}
