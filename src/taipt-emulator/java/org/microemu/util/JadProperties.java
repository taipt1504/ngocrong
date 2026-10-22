package org.microemu.util;

import java.util.Vector;
import java.util.jar.Attributes;
import java.util.jar.Manifest;

public class JadProperties extends Manifest {
   public static String MIDLET_PREFIX = "MIDlet-";
   public Vector midletEntries = null;
   public String correctedJarURL = null;

   public String getProperty(String key, String defaultValue) {
      Attributes attributes = super.getMainAttributes();
      String s = null;

      try {
         s = attributes.getValue(key);
      } catch (IllegalArgumentException illegalargumentexception) {
      }

      return s != null ? s.trim() : defaultValue;
   }

   public void setCorrectedJarURL(String jarURL) {
      this.correctedJarURL = jarURL;
   }

   public String[] split(String str, char separator) {
      Vector vector = new Vector();
      int i = 0;

      for (int j = str.indexOf(separator); j != -1; j = str.indexOf(separator, i)) {
         vector.addElement(str.substring(i, j));
         i = j + 1;
      }

      vector.addElement(str.substring(i));
      String[] astring = new String[vector.size()];
      vector.copyInto(astring);
      return astring;
   }

   public String getVersion() {
      return this.getProperty("MIDlet-Version");
   }

   public String getProperty(String key) {
      return this.getProperty(key, (String)null);
   }

   public String getSuiteName() {
      return this.getProperty("MIDlet-Name");
   }

   public Vector getMidletEntries() {
      if (this.midletEntries == null || this.midletEntries.isEmpty()) {
         Vector vector = new Vector();
         int i = 1;

         while (true) {
            String s = MIDLET_PREFIX + i;
            String s1 = this.getProperty(s);
            if (s1 == null) {
               this.midletEntries = vector;
               break;
            }

            int j = s1.indexOf(44);
            if (j != -1) {
               String s2 = s1.substring(0, j).trim();
               int k = s1.indexOf(44, j + 1);
               if (k != -1) {
                  String s3 = s1.substring(j + 1, k).trim();
                  String s4 = s1.substring(k + 1).trim();
                  vector.addElement(new JadMidletEntry(s2, s3, s4));
               }
            }

            i++;
         }
      }

      return this.midletEntries;
   }

   public String getJarURL() {
      return this.correctedJarURL != null ? this.correctedJarURL : this.getProperty("MIDlet-Jar-URL");
   }

   public String getMainMidletClassName() {
      Vector vector = this.getMidletEntries();
      return vector.size() > 0 ? ((JadMidletEntry)vector.get(0)).getClassName() : null;
   }

   public String getProfile() {
      return this.getProperty("MicroEdition-Profile");
   }

   @Override
   public void clear() {
      super.clear();
      this.midletEntries = null;
      this.correctedJarURL = null;
   }

   public String getVendor() {
      return this.getProperty("MIDlet-Vendor");
   }

   public String getConfiguration() {
      return this.getProperty("MicroEdition-Configuration");
   }

   public int getJarSize() {
      return Integer.parseInt(this.getProperty("MIDlet-Jar-Size"));
   }

   public Vector getChildrenMidletEntries() {
      Vector vector = new Vector();
      int i = 0;

      while (true) {
         String s = String.valueOf(i);
         String s1 = this.getProperty(s);
         if (s1 == null) {
            return vector;
         }

         String[] astring = this.split(s1, ',');
         if (astring.length >= 3) {
            String s2 = astring[0].trim();
            String s3 = astring[1].trim();
            String s4 = astring[2].trim();
            vector.addElement(new JadMidletEntry(s2, s3, s4));
         }

         i++;
      }
   }
}
