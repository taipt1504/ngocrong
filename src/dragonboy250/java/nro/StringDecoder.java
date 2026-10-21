package nro;

public class StringDecoder {
   public static String decode(String encoded) {
      StringBuffer stringbuffer = new StringBuffer();

      for (int i = 0; i < encoded.length(); i++) {
         int j = (i + i % 7) % 9;
         char c0 = (char)(encoded.charAt(i) - j);
         stringbuffer.append(c0);
      }

      return stringbuffer.toString();
   }
}
