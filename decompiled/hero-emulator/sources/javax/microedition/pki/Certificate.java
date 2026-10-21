package javax.microedition.pki;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/pki/Certificate.class */
public interface Certificate {
    String getIssuer();

    String getSubject();

    String getType();

    String getSerialNumber();

    long getNotAfter();

    String getVersion();

    String getSigAlgName();

    long getNotBefore();
}
