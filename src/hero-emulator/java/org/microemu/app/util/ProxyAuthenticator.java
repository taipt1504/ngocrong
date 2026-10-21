package org.microemu.app.util;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.PasswordAuthentication;

/**
 * Gives a proxy's credentials only to that proxy. The JVM-wide default Authenticator is asked for credentials by any
 * server or proxy that sends an authentication challenge, so it must not hand them out unconditionally.
 */
public final class ProxyAuthenticator extends Authenticator {
   private final ProxyInfo proxy;

   public ProxyAuthenticator(ProxyInfo proxy) {
      this.proxy = proxy;
   }

   @Override
   protected PasswordAuthentication getPasswordAuthentication() {
      if (this.getRequestingPort() != this.proxy.getPort() || !this.isProxyHost()) {
         return null;
      }

      return new PasswordAuthentication(this.proxy.getUsername(), this.proxy.getPassword().toCharArray());
   }

   private boolean isProxyHost() {
      String host = this.getRequestingHost();
      if (host != null && host.equalsIgnoreCase(this.proxy.getHost())) {
         return true;
      }

      InetAddress site = this.getRequestingSite();
      try {
         return site != null && site.equals(InetAddress.getByName(this.proxy.getHost()));
      } catch (Exception exception) {
         return false;
      }
   }
}
