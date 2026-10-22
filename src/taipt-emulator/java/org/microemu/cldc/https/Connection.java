package org.microemu.cldc.https;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import javax.microedition.io.HttpsConnection;
import javax.microedition.io.SecurityInfo;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import org.microemu.cldc.CertificateImpl;
import org.microemu.cldc.SecurityInfoImpl;
import org.microemu.log.Logger;

public class Connection extends org.microemu.cldc.http.Connection implements HttpsConnection {
   public SSLContext sslContext;
   public SecurityInfo securityInfo;

   @Override
   public SecurityInfo getSecurityInfo() throws IOException {
      if (this.securityInfo == null) {
         if (this.cn == null) {
            throw new IOException();
         }

         if (!this.connected) {
            this.cn.connect();
            this.connected = true;
         }

         HttpsURLConnection httpsurlconnection;
         Certificate[] acertificate;
         if ((acertificate = (httpsurlconnection = (HttpsURLConnection)this.cn).getServerCertificates()).length == 0) {
            throw new IOException();
         }

         this.securityInfo = new SecurityInfoImpl(
            httpsurlconnection.getCipherSuite(), this.sslContext.getProtocol(), new CertificateImpl((X509Certificate)acertificate[0])
         );
      }

      return this.securityInfo;
   }

   public Connection() {
      try {
         this.sslContext = SSLContext.getInstance("SSL");
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         Logger.error(nosuchalgorithmexception);
      }

      this.securityInfo = null;
   }

   @Override
   public String getProtocol() {
      return "https";
   }

   @Override
   public int getPort() {
      if (this.cn == null) {
         return -1;
      }

      int i;
      return (i = this.cn.getURL().getPort()) == -1 ? 443 : i;
   }
}
