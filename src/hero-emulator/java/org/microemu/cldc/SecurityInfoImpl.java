package org.microemu.cldc;

import javax.microedition.io.SecurityInfo;
import javax.microedition.pki.Certificate;
import org.microemu.log.Logger;

public class SecurityInfoImpl implements SecurityInfo {
   public String cipherSuite;
   public String protocolName;
   public Certificate certificate;

   @Override
   public String getCipherSuite() {
      return this.cipherSuite;
   }

   @Override
   public Certificate getServerCertificate() {
      return this.certificate;
   }

   public SecurityInfoImpl(String suite, String protocol, Certificate cert) {
      this.cipherSuite = suite;
      this.protocolName = protocol;
      this.certificate = cert;
   }

   @Override
   public String getProtocolName() {
      if (this.protocolName.startsWith("TLS")) {
         return "TLS";
      }

      if (this.protocolName.startsWith("SSL")) {
         return "SSL";
      }

      try {
         throw new RuntimeException();
      } catch (RuntimeException runtimeexception) {
         Logger.error(runtimeexception);
         throw runtimeexception;
      }
   }

   @Override
   public String getProtocolVersion() {
      if (this.protocolName.startsWith("TLS")) {
         return "3.1";
      }

      if (this.getProtocolName().equals("SSL")) {
         return "3.0";
      }

      try {
         throw new RuntimeException();
      } catch (RuntimeException runtimeexception) {
         Logger.error(runtimeexception);
         throw runtimeexception;
      }
   }
}
