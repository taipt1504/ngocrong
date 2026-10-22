package org.microemu.cldc.ssl;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

public final class SslConnectionTrustAllManager implements X509TrustManager {
   @Override
   public final void checkServerTrusted(X509Certificate[] chain, String authType) {
   }

   @Override
   public final void checkClientTrusted(X509Certificate[] chain, String authType) {
   }

   public SslConnectionTrustAllManager(Connection sslConnection) {
   }

   @Override
   public final X509Certificate[] getAcceptedIssuers() {
      return null;
   }
}
