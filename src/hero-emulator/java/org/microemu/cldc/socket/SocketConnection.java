package org.microemu.cldc.socket;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.Socket;
import java.net.Proxy.Type;
import javax.microedition.midlet.MIDlet;
import org.microemu.MIDletBridge;
import org.microemu.app.util.ProxyInfo;
import org.microemu.app.util.ProxyManager;
import org.microemu.util.Base64Coder;

public class SocketConnection implements javax.microedition.io.SocketConnection {
   public String midletId;
   public Socket socket;

   @Override
   public int getLocalPort() throws IOException {
      if (this.socket != null && !this.socket.isClosed()) {
         return this.socket.getLocalPort();
      } else {
         throw new IOException();
      }
   }

   @Override
   public DataOutputStream openDataOutputStream() throws IOException {
      return new DataOutputStream(this.openOutputStream());
   }

   @Override
   public int getPort() throws IOException {
      if (this.socket != null && !this.socket.isClosed()) {
         return this.socket.getPort();
      } else {
         throw new IOException();
      }
   }

   public SocketConnection(String host, int port) throws IOException {
      ProxyManager.getInstance().verifyApplication();
      final ProxyInfo proxyinfo = ProxyManager.getInstance().getProxyForCurrentThread();
      Integer integer = MIDletBridge.getThreadSlotId();
      if (integer != null && integer > 0) {
         this.midletId = "slot_" + integer;
      } else {
         MIDlet midlet = MIDletBridge.getCurrentMIDlet();
         if (midlet != null) {
            this.midletId = midlet.getClass().getName();
         }
      }

      if (proxyinfo != null && proxyinfo.isEnabled()) {
         try {
            if (proxyinfo.getType() == ProxyInfo.Type.SOCKS5) {
               System.out
                  .println(
                     "[Proxy] Socket connecting to "
                        + host
                        + ":"
                        + port
                        + " via SOCKS5: "
                        + proxyinfo.getHost()
                        + ":"
                        + proxyinfo.getPort()
                        + " (Slot: "
                        + integer
                        + ")"
                  );
               Proxy proxy = new Proxy(Type.SOCKS, new InetSocketAddress(proxyinfo.getHost(), proxyinfo.getPort()));
               if (proxyinfo.getUsername() != null && !proxyinfo.getUsername().isEmpty()) {
                  Authenticator.setDefault(new Authenticator() {
                     @Override
                     public PasswordAuthentication getPasswordAuthentication() {
                        System.out.println("[Proxy] Authenticating SOCKS5 for user: " + proxyinfo.getUsername());
                        return new PasswordAuthentication(proxyinfo.getUsername(), proxyinfo.getPassword().toCharArray());
                     }
                  });
               }

               this.socket = new Socket(proxy);
               this.socket.connect(new InetSocketAddress(host, port), 15000);
            } else {
               System.out
                  .println(
                     "[Proxy] Socket connecting to "
                        + host
                        + ":"
                        + port
                        + " via HTTP Tunnel: "
                        + proxyinfo.getHost()
                        + ":"
                        + proxyinfo.getPort()
                        + " (Slot: "
                        + integer
                        + ")"
                  );
               this.socket = this.createTunnelSocket(proxyinfo, host, port);
            }

            System.out.println("[Proxy] Socket connected successfully");
            ProxyManager.getInstance().registerConnection(this.midletId, this);
         } catch (IOException ioexception) {
            System.err.println("[Proxy] Socket connection FAILED: " + ioexception.getMessage());
            throw new IOException("Proxy connection failed: " + ioexception.getMessage());
         }
      } else {
         System.out.println("[Proxy] Socket connecting directly (no proxy) to " + host + ":" + port + " (Slot: " + integer + ")");
         this.socket = new Socket(host, port);
         ProxyManager.getInstance().registerConnection(this.midletId, this);
      }
   }

   @Override
   public String getAddress() throws IOException {
      if (this.socket != null && !this.socket.isClosed()) {
         return this.socket.getInetAddress().toString();
      } else {
         throw new IOException();
      }
   }

   @Override
   public DataInputStream openDataInputStream() throws IOException {
      return new DataInputStream(this.openInputStream());
   }

   @Override
   public void close() throws IOException {
      ProxyManager.getInstance().unregisterConnection(this.midletId, this);
      this.socket.close();
   }

   @Override
   public int getSocketOption(byte option) throws IOException {
      if (this.socket != null && this.socket.isClosed()) {
         throw new IOException();
      }

      switch (option) {
         case 0:
            if (this.socket.getTcpNoDelay()) {
               return 1;
            }

            return 0;
         case 1:
            if ((option = (byte)this.socket.getSoLinger()) == -1) {
               return 0;
            }

            return option;
         case 2:
            if (this.socket.getKeepAlive()) {
               return 1;
            }

            return 0;
         case 3:
            return this.socket.getReceiveBufferSize();
         case 4:
            return this.socket.getSendBufferSize();
         default:
            throw new IllegalArgumentException();
      }
   }

   public SocketConnection() {
   }

   @Override
   public String getLocalAddress() throws IOException {
      if (this.socket != null && !this.socket.isClosed()) {
         return this.socket.getLocalAddress().toString();
      } else {
         throw new IOException();
      }
   }

   @Override
   public void setSocketOption(byte option, int value) throws IOException {
      if (this.socket.isClosed()) {
         throw new IOException();
      }

      switch (option) {
         case 0:
            boolean flag1;
            if (value == 0) {
               flag1 = false;
            } else {
               flag1 = true;
            }

            this.socket.setTcpNoDelay(flag1);
            return;
         case 1:
            if (value < 0) {
               throw new IllegalArgumentException();
            }

            this.socket.setSoLinger(value != 0, value);
            return;
         case 2:
            boolean flag;
            if (value == 0) {
               flag = false;
            } else {
               flag = true;
            }

            this.socket.setKeepAlive(flag);
            return;
         case 3:
            if (value <= 0) {
               throw new IllegalArgumentException();
            }

            this.socket.setReceiveBufferSize(value);
            return;
         case 4:
            if (value <= 0) {
               throw new IllegalArgumentException();
            }

            this.socket.setSendBufferSize(value);
            return;
         default:
            throw new IllegalArgumentException();
      }
   }

   @Override
   public InputStream openInputStream() throws IOException {
      return this.socket.getInputStream();
   }

   public SocketConnection(Socket clientSocket) {
      this.socket = clientSocket;
   }

   public Socket createTunnelSocket(ProxyInfo proxy, String host, int port) throws IOException {
      Socket socketx = new Socket(proxy.getHost(), proxy.getPort());
      socketx.setSoTimeout(15000);
      OutputStream outputstream = socketx.getOutputStream();
      String s = "CONNECT " + host + ":" + port + " HTTP/1.1\r\n";
      outputstream.write(s.getBytes());
      if (proxy.getUsername() != null && !proxy.getUsername().isEmpty()) {
         String s1 = proxy.getUsername() + ":" + proxy.getPassword();
         String s2 = Base64Coder.encode(s1);
         outputstream.write(("Proxy-Authorization: Basic " + s2 + "\r\n").getBytes());
      }

      outputstream.write("\r\n".getBytes());
      outputstream.flush();
      InputStream inputstream = socketx.getInputStream();
      StringBuilder stringbuilder = new StringBuilder();

      int i;
      while ((i = inputstream.read()) != -1) {
         stringbuilder.append((char)i);
         if (stringbuilder.toString().endsWith("\r\n\r\n")) {
            break;
         }
      }

      if (stringbuilder.toString().indexOf("200") == -1) {
         socketx.close();
         throw new IOException("HTTP CONNECT failed: " + stringbuilder.toString().split("\r\n")[0]);
      } else {
         return socketx;
      }
   }

   @Override
   public OutputStream openOutputStream() throws IOException {
      return this.socket.getOutputStream();
   }
}
