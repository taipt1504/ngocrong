package javax.microedition.io;

import javax.microedition.pki.Certificate;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/io/SecurityInfo.class */
public interface SecurityInfo {
    Certificate getServerCertificate();

    String getCipherSuite();

    String getProtocolName();

    String getProtocolVersion();
}
