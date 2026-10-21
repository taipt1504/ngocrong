package javax.microedition.io;

import javax.microedition.pki.Certificate;

public interface SecurityInfo {
   Certificate getServerCertificate();

   String getCipherSuite();

   String getProtocolName();

   String getProtocolVersion();
}
