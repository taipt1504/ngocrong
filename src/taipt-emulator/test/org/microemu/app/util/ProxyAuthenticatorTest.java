package org.microemu.app.util;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Test;

/** One default Authenticator for every proxy in use: two slots on two proxies each get their own credentials. */
public class ProxyAuthenticatorTest {
   @Test
   public void eachProxyAnswersWithItsOwnCredentials() {
      ProxyInfo a = new ProxyInfo("a", "A", ProxyInfo.Type.SOCKS5, "10.0.0.1", 1080);
      a.setUsername("ua");
      a.setPassword("pa");
      ProxyInfo b = new ProxyInfo("b", "B", ProxyInfo.Type.SOCKS5, "10.0.0.2", 1081);
      b.setUsername("ub");
      b.setPassword("pb");
      ProxyAuthenticator.use(a);
      ProxyAuthenticator.use(b);
      assertSame(a, ProxyAuthenticator.find("10.0.0.1", null, 1080));
      assertSame(b, ProxyAuthenticator.find("10.0.0.2", null, 1081));
      assertNull("another server's challenge", ProxyAuthenticator.find("example.org", null, 443));
      assertNull("right host, wrong port", ProxyAuthenticator.find("10.0.0.1", null, 1081));
   }
}
