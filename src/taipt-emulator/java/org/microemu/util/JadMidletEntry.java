package org.microemu.util;

public class JadMidletEntry {
   public String name;
   public String icon;
   public String className;

   public JadMidletEntry(String midletName, String iconPath, String midletClassName) {
      this.name = midletName;
      this.icon = iconPath;
      this.className = midletClassName;
   }

   public String getClassName() {
      return this.className;
   }

   @Override
   public String toString() {
      return this.name + "+" + this.icon + "+" + this.className;
   }

   public String getName() {
      return this.name;
   }
}
