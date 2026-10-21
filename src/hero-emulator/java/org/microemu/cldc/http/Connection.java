package org.microemu.cldc.http;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.Proxy.Type;
import javax.microedition.io.HttpConnection;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;
import org.microemu.microedition.io.ConnectionImplementation;

public class Connection implements HttpConnection, ConnectionImplementation {
   public static boolean allowNetworkConnection = true;
   public boolean connected = false;
   public URLConnection cn;

   @Override
   public long getHeaderFieldDate(String name, long def) throws IOException {
      if (this.cn == null) {
         throw new IOException();
      }

      if (!this.connected) {
         this.cn.connect();
         this.connected = true;
      }

      return this.cn.getHeaderFieldDate(name, def);
   }

   @Override
   public int getHeaderFieldInt(String name, int def) throws IOException {
      if (this.cn == null) {
         throw new IOException();
      }

      if (!this.connected) {
         this.cn.connect();
         this.connected = true;
      }

      return this.cn.getHeaderFieldInt(name, def);
   }

   @Override
   public long getDate() throws IOException {
      if (this.cn == null) {
         throw new IOException();
      }

      if (!this.connected) {
         this.cn.connect();
         this.connected = true;
      }

      return this.cn.getDate();
   }

   @Override
   public String getRef() {
      return this.cn == null ? null : this.cn.getURL().getRef();
   }

   @Override
   public InputStream openInputStream() throws IOException {
      if (this.cn == null) {
         throw new IOException();
      }

      this.connected = true;
      return this.cn.getInputStream();
   }

   @Override
   public String getRequestProperty(String key) {
      return this.cn == null ? null : this.cn.getRequestProperty(key);
   }

   @Override
   public int getPort() {
      if (this.cn == null) {
         return -1;
      }

      int i;
      return (i = this.cn.getURL().getPort()) == -1 ? 80 : i;
   }

   public static boolean isAllowNetworkConnection() {
      return allowNetworkConnection;
   }

   @Override
   public long getExpiration() throws IOException {
      if (this.cn == null) {
         throw new IOException();
      }

      if (!this.connected) {
         this.cn.connect();
         this.connected = true;
      }

      return this.cn.getExpiration();
   }

   @Override
   public OutputStream openOutputStream() throws IOException {
      if (this.cn == null) {
         throw new IOException();
      }

      this.connected = true;
      return this.cn.getOutputStream();
   }

   @Override
   public void close() {
      if (this.cn != null) {
         if (this.cn instanceof HttpURLConnection) {
            ((HttpURLConnection)this.cn).disconnect();
         }

         this.cn = null;
      }
   }

   public int getImplIndex(int index) {
      if (this.cn.getHeaderFieldKey(0) == null && this.cn.getHeaderField(0) != null) {
         index++;
      }

      return index;
   }

   @Override
   public int getResponseCode() throws IOException {
      if (this.cn == null) {
         throw new IOException();
      }

      if (!this.connected) {
         this.cn.connect();
         this.connected = true;
      }

      return this.cn instanceof HttpURLConnection ? ((HttpURLConnection)this.cn).getResponseCode() : -1;
   }

   @Override
   public void setRequestMethod(String method) throws IOException {
      if (this.cn == null) {
         throw new IOException();
      }

      if (method.equals("POST")) {
         this.cn.setDoOutput(true);
      }

      if (this.cn instanceof HttpURLConnection) {
         ((HttpURLConnection)this.cn).setRequestMethod(method);
      }
   }

   @Override
   public long getLastModified() throws IOException {
      if (this.cn == null) {
         throw new IOException();
      }

      if (!this.connected) {
         this.cn.connect();
         this.connected = true;
      }

      return this.cn.getLastModified();
   }

   @Override
   public String getHeaderFieldKey(int n) throws IOException {
      if (this.cn == null) {
         throw new IOException();
      }

      if (!this.connected) {
         this.cn.connect();
         this.connected = true;
      }

      return this.cn.getHeaderFieldKey(this.getImplIndex(n));
   }

   @Override
   public String getHeaderField(String name) throws IOException {
      if (this.cn == null) {
         throw new IOException();
      }

      if (!this.connected) {
         this.cn.connect();
         this.connected = true;
      }

      return this.cn.getHeaderField(name);
   }

   @Override
   public String getProtocol() {
      return "http";
   }

   @Override
   public String getHeaderField(int n) throws IOException {
      if (this.cn == null) {
         throw new IOException();
      }

      if (!this.connected) {
         this.cn.connect();
         this.connected = true;
      }

      return this.cn.getHeaderField(this.getImplIndex(n));
   }

   @Override
   public String getType() {
      try {
         return this.getHeaderField("content-type");
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public String getEncoding() {
      try {
         return this.getHeaderField("content-encoding");
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public DataOutputStream openDataOutputStream() throws IOException {
      return new DataOutputStream(this.openOutputStream());
   }

   @Override
   public DataInputStream openDataInputStream() throws IOException {
      return new DataInputStream(this.openInputStream());
   }

   @Override
   public void setRequestProperty(String key, String value) throws IOException {
      if (this.cn != null && !this.connected) {
         this.cn.setRequestProperty(key, value);
      } else {
         throw new IOException();
      }
   }

   public static void setAllowNetworkConnection(boolean allow) {
      allowNetworkConnection = allow;
   }

   @Override
   public String getHost() {
      return this.cn == null ? null : this.cn.getURL().getHost();
   }

   @Override
   public String getFile() {
      return this.cn == null ? null : this.cn.getURL().getFile();
   }

   @Override
   public javax.microedition.io.Connection openConnection(String name, int mode, boolean timeouts) throws IOException {
      ProxyManager.getInstance().verifyApplication();
      if (!isAllowNetworkConnection()) {
         throw new IOException("No network");
      }

      URL url;
      try {
         url = new URL(name);
      } catch (MalformedURLException malformedurlexception) {
         throw new IOException(malformedurlexception.toString());
      }

      ProxyInfo proxyinfo = ProxyManager.getInstance().getProxyForCurrentThread();
      if (proxyinfo != null && proxyinfo.isEnabled()) {
         Proxy proxy;
         if (proxyinfo.getType() == ProxyInfo.Type.SOCKS5) {
            System.out.println("[Proxy] HTTP opening " + name + " via SOCKS5: " + proxyinfo.getHost() + ":" + proxyinfo.getPort());
            proxy = new Proxy(Type.SOCKS, new InetSocketAddress(proxyinfo.getHost(), proxyinfo.getPort()));
         } else {
            System.out.println("[Proxy] HTTP opening " + name + " via HTTP Proxy: " + proxyinfo.getHost() + ":" + proxyinfo.getPort());
            proxy = new Proxy(Type.HTTP, new InetSocketAddress(proxyinfo.getHost(), proxyinfo.getPort()));
         }

         this.cn = url.openConnection(proxy);
         this.cn.setConnectTimeout(15000);
         this.cn.setReadTimeout(15000);
      } else {
         System.out.println("[Proxy] HTTP opening directly (no proxy): " + name);
         this.cn = url.openConnection();
      }

      this.cn.setDoOutput(true);
      if (this.cn instanceof HttpURLConnection) {
         ((HttpURLConnection)this.cn).setInstanceFollowRedirects(false);
      }

      return this;
   }

   @Override
   public String getResponseMessage() throws IOException {
      if (this.cn == null) {
         throw new IOException();
      }

      if (!this.connected) {
         this.cn.connect();
         this.connected = true;
      }

      return this.cn instanceof HttpURLConnection ? ((HttpURLConnection)this.cn).getResponseMessage() : null;
   }

   @Override
   public String getQuery() {
      return this.cn == null ? null : null;
   }

   @Override
   public String getRequestMethod() {
      if (this.cn == null) {
         return null;
      } else {
         return this.cn instanceof HttpURLConnection ? ((HttpURLConnection)this.cn).getRequestMethod() : null;
      }
   }

   @Override
   public String getURL() {
      return this.cn == null ? null : this.cn.getURL().toString();
   }

   @Override
   public long getLength() {
      try {
         return this.getHeaderFieldInt("content-length", -1);
      } catch (IOException ioexception) {
         return -1L;
      }
   }
}
