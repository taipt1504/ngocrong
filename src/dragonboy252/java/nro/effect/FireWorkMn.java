package nro.effect;

import java.io.InputStream;
import java.util.Random;
import java.util.Vector;
import nro.net.Controller2;

public class FireWorkMn {
   public Random rd;
   public Vector fw;
   public int[] color;

   public static InputStream loadResourceStream(String path) {
      return "".getClass().getResourceAsStream(path);
   }

   public FireWorkMn(int x, int y, int angleStep, int count) {
      this.rd = new Random();
      this.fw = new Vector();
      this.color = new int[]{16711680, 16776960, 65280, 16777215, 255, 65535, 15790320, 12632256};

      for (int i = 0; i < 72; i++) {
         this.fw.addElement(new Controller2(x, y, Math.abs(this.rd.nextInt() % 8) + 3, i * 5, this.color[Math.abs(this.rd.nextInt() % this.color.length)]));
      }
   }

   public FireWorkMn() {
   }
}
