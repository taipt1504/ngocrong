package org.microemu.app.util;

import java.io.Serializable;

public class ProxyInfo implements Serializable {
   public static final long serialVersionUID = 1L;
   public String id;
   public String name;
   public ProxyInfo.Type type;
   public String host;
   public int port;
   public boolean enabled;
   public String username;
   public String password;

   public void setUsername(String newUsername) {
      this.username = newUsername;
   }

   public String getPassword() {
      return this.password;
   }

   public void setPort(int newPort) {
      this.port = newPort;
   }

   @Override
   public String toString() {
      return this.name + " (" + this.type + "://" + this.host + ":" + this.port + ")";
   }

   public ProxyInfo(String proxyId, String proxyName, ProxyInfo.Type proxyType, String proxyHost, int proxyPort) {
      this.id = proxyId;
      this.name = proxyName;
      this.type = proxyType;
      this.host = proxyHost;
      this.port = proxyPort;
      this.enabled = true;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public ProxyInfo.Type getType() {
      return this.type;
   }

   public void setType(ProxyInfo.Type newType) {
      this.type = newType;
   }

   public void setPassword(String newPassword) {
      this.password = newPassword;
   }

   public int getPort() {
      return this.port;
   }

   public ProxyInfo() {
   }

   public void setId(String newId) {
      this.id = newId;
   }

   public void setEnabled(boolean isEnabled) {
      this.enabled = isEnabled;
   }

   public String getUsername() {
      return this.username;
   }

   public String getHost() {
      return this.host;
   }

   public String getName() {
      return this.name;
   }

   public void setHost(String newHost) {
      this.host = newHost;
   }

   public void setName(String newName) {
      this.name = newName;
   }

   public String getId() {
      return this.id;
   }

   public enum Type {
      HTTP,
      SOCKS5;
   }
}
