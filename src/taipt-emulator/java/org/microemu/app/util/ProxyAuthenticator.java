package org.microemu.app.util;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.PasswordAuthentication;
import java.util.ArrayList;
import java.util.List;

/**
 * Gives a proxy's credentials only to that proxy. The JVM-wide default Authenticator is asked for credentials by any
 * server or proxy that sends an authentication challenge, so it must not hand them out unconditionally. One instance
 * serves every proxy in use (use()): with one Authenticator per proxy, two slots on two SOCKS5 proxies connecting at
 * the same moment replaced each other's and one of them failed to authenticate.
 */
public final class ProxyAuthenticator extends Authenticator {
   private static final List<ProxyInfo> PROXIES = new ArrayList<ProxyInfo>();
   private static boolean installed;

   private ProxyAuthenticator() {
   }

   /** Before a connection through this proxy: its credentials are known to the one default Authenticator. */
   public static synchronized void use(ProxyInfo proxy) {
      for (int i = PROXIES.size() - 1; i >= 0; i--) {
         ProxyInfo p = PROXIES.get(i);
         if (p.getHost().equalsIgnoreCase(proxy.getHost()) && p.getPort() == proxy.getPort()) {
            PROXIES.remove(i); // the latest credentials of that address win
         }
      }

      PROXIES.add(proxy);
      if (!installed) {
         Authenticator.setDefault(new ProxyAuthenticator());
         installed = true;
      }
   }

   @Override
   protected PasswordAuthentication getPasswordAuthentication() {
      ProxyInfo p = find(this.getRequestingHost(), this.getRequestingSite(), this.getRequestingPort());
      return p == null ? null : new PasswordAuthentication(p.getUsername(), p.getPassword().toCharArray());
   }

   /** The proxy at this address and port, or null. */
   static synchronized ProxyInfo find(String host, InetAddress site, int port) {
      for (ProxyInfo p : PROXIES) {
         if (p.getPort() != port) {
            continue;
         }

         if (host != null && host.equalsIgnoreCase(p.getHost())) {
            return p;
         }

         try {
            if (site != null && site.equals(InetAddress.getByName(p.getHost()))) {
               return p;
            }
         } catch (Exception exception) {
            // an unresolvable proxy host is not this one
         }
      }

      return null;
   }
}
