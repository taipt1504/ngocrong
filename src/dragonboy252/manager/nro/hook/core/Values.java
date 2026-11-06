package nro.hook.core;

import java.util.Vector;

import nro.util.NinjaUtil;

/** Text forms of setting values, as the manager sends and reads them: "1"/"0", numbers, "225,226", "A,B". */
public final class Values {
   private Values() {
   }

   public static String bool(boolean b) {
      return b ? "1" : "0";
   }

   public static boolean on(String v) {
      return "1".equals(v);
   }

   /** A number within [min, max]; an empty or unreadable value is min (CatalogIntegrationTest: "" threw). */
   public static int clamp(String v, int min, int max) {
      int n;
      try {
         n = Integer.parseInt(v.trim());
      } catch (RuntimeException e) {
         n = min;
      }

      return Math.max(min, Math.min(max, n));
   }

   public static String ids(int[] a) {
      StringBuffer sb = new StringBuffer();
      for (int i = 0; i < a.length; i++) {
         sb.append(i > 0 ? "," : "").append(a[i]);
      }

      return sb.toString();
   }

   public static int[] parseIds(String text) {
      String[] parts = NinjaUtil.split(text, ",");
      int n = 0;
      int[] tmp = new int[parts.length];
      for (int i = 0; i < parts.length; i++) {
         try {
            tmp[n] = Integer.parseInt(parts[i].trim());
            n++;
         } catch (NumberFormatException e) {
            // skip
         }
      }

      int[] out = new int[n];
      System.arraycopy(tmp, 0, out, 0, n);
      return out;
   }

   public static String names(Vector v) {
      StringBuffer sb = new StringBuffer();
      for (int i = 0; i < v.size(); i++) {
         sb.append(i > 0 ? "," : "").append(v.elementAt(i));
      }

      return sb.toString();
   }

   public static Vector parseNames(String csv) {
      Vector v = new Vector();
      String[] parts = NinjaUtil.split(csv, ",");
      for (int i = 0; i < parts.length; i++) {
         String n = parts[i].trim();
         if (n.length() > 0) {
            v.addElement(n);
         }
      }

      return v;
   }

   public static boolean contains(String[] keys, String key) {
      for (int i = 0; i < keys.length; i++) {
         if (keys[i].equals(key)) {
            return true;
         }
      }

      return false;
   }
}
