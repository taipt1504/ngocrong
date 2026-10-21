package org.microemu.cldc.ssl;

import emu.SslConnectionTrustAllManager;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import javax.microedition.io.SecureConnection;
import javax.microedition.io.SecurityInfo;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import org.microemu.cldc.CertificateImpl;
import org.microemu.cldc.ClosedConnection;
import org.microemu.cldc.SecurityInfoImpl;
import org.microemu.cldc.socket.SocketConnection;

public class Connection extends SocketConnection implements ClosedConnection, SecureConnection {
   public SecurityInfo securityInfo = null;

   @Override
   public SecurityInfo getSecurityInfo() throws IOException {
      if (this.securityInfo == null) {
         SSLSession sslsession;
         Certificate[] acertificate;
         if ((acertificate = (sslsession = ((SSLSocket)this.socket).getSession()).getPeerCertificates()).length == 0) {
            throw new IOException();
         }

         this.securityInfo = new SecurityInfoImpl(sslsession.getCipherSuite(), sslsession.getProtocol(), new CertificateImpl((X509Certificate)acertificate[0]));
      }

      return this.securityInfo;
   }

   @Override
   public void close() throws IOException {
      this.socket.close();
   }

   @Override
   public javax.microedition.io.Connection open(String name) throws IOException {
      if (!org.microemu.cldc.http.Connection.isAllowNetworkConnection()) {
         throw new IOException("No network");
      }

      int i = name.lastIndexOf(58);
      int j = Integer.parseInt(name.substring(i + 1));
      name = name.substring(6, i);
      TrustManager[] atrustmanager = new TrustManager[]{new SslConnectionTrustAllManager(this)};

      try {
         SSLContext sslcontext;
         (sslcontext = SSLContext.getInstance("SSL")).init((KeyManager[])null, atrustmanager, new SecureRandom());
         SSLSocketFactory sslsocketfactory = sslcontext.getSocketFactory();
         this.socket = sslsocketfactory.createSocket(name, j);
         return this;
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new IOException(nosuchalgorithmexception.toString());
      } catch (KeyManagementException keymanagementexception) {
         throw new IOException(keymanagementexception.toString());
      }
   }
}
