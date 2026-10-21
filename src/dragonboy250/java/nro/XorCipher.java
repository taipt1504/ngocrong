package nro;

public class XorCipher {
   public static String xorHunghero(String text) {
      char[] achar = new char[]{'h', 'u', 'n', 'g', 'h', 'e', 'r', 'o'};
      char[] achar1 = new char[text.length()];

      for (int i = 0; i < text.length(); i++) {
         achar1[i] = (char)(text.charAt(i) ^ achar[i % achar.length]);
      }

      return new String(achar1);
   }
}
