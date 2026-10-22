package org.microemu.cldc;

import java.security.cert.X509Certificate;
import javax.microedition.pki.Certificate;

public class CertificateImpl implements Certificate {
   public X509Certificate cert;

   public CertificateImpl(X509Certificate x509Certificate) {
      this.cert = x509Certificate;
   }

   @Override
   public String getSigAlgName() {
      return this.cert.getSigAlgName();
   }

   @Override
   public String getIssuer() {
      return this.cert.getIssuerDN().getName();
   }

   @Override
   public String getVersion() {
      return Integer.toString(this.cert.getVersion());
   }

   @Override
   public long getNotBefore() {
      return this.cert.getNotBefore().getTime();
   }

   @Override
   public String getSerialNumber() {
      return this.cert.getSerialNumber().toString();
   }

   @Override
   public String getType() {
      return this.cert.getType();
   }

   @Override
   public String getSubject() {
      return this.cert.getSubjectDN().getName();
   }

   @Override
   public long getNotAfter() {
      return this.cert.getNotAfter().getTime();
   }
}
