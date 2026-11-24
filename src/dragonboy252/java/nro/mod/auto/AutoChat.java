package nro.mod.auto;

import nro.model.Char;
import nro.model.Item;
import nro.net.Service;
import nro.util.NinjaUtil;

/**
 * Auto chat as MOD DP 250 (AutoChat, docs/research/moddp250/04 section 3): the map channel and the world channel run
 * at the same time, each with its own lines and delay. Map chat waits at least MAP_FLOOR_MS (DP's 5 s); world chat
 * waits its own delay (DP: no floor; here at least WORLD_FLOOR_MS so one wrong value cannot flood), through the stock
 * world channel (-71) with 5 ngọc, or by using a "Loa liên server" (1653) instead when worldLoa is on, as DP. Lines
 * go out in turn. DP prefixes "#n dp "; ours sends the line as written. Game thread (ModControl.tick, every 100 ms).
 */
public class AutoChat {
   public static final int MAP_FLOOR_MS = 5000;
   public static final int WORLD_FLOOR_MS = 1000;
   public static final int LOA = 1653;

   /** One channel: on, its lines ("a;b;c"), its delay, the next line, when it is due. */
   public static final class Channel {
      public final int type;
      public boolean isEnabled;
      public String content = "";
      public int delayMs;
      public int chatIndex;
      public long nextAt;

      Channel(int type, int delayMs) {
         this.type = type;
         this.delayMs = delayMs;
      }

      /** Whether the next line is due: on, lines set, its delay since the last line passed. */
      public boolean isDue(long now) {
         return this.isEnabled && this.content.length() > 0 && now >= this.nextAt;
      }

      /** The next line, moving on to the one after. */
      String next() {
         String[] lines = NinjaUtil.split(this.content, ";");
         if (this.chatIndex >= lines.length) {
            this.chatIndex = 0;
         }

         return lines[this.chatIndex++];
      }
   }

   public static final Channel MAP = new Channel(0, 5000);
   public static final Channel WORLD = new Channel(1, 60000);
   /** "Dùng Loa Liên Server Khi Chat Thế Giới". */
   public static boolean worldLoa;

   public static void update(long now) {
      try {
         if (MAP.isDue(now)) {
            Service.gI().chat(MAP.next());
            MAP.nextAt = now + delay(0, MAP.delayMs);
         }

         if (WORLD.isDue(now)) {
            if (worldLoa) {
               int idx = Item.findBagIndexByTemplateId((short)LOA);
               if (idx >= 0) {
                  Service.gI().useItem((byte)0, (byte)1, (byte)idx, (short)-1); // the loa, as DP (no line sent)
               }
            } else if (Char.myCharz().checkLuong() >= 5) {
               Service.gI().chatGlobal(WORLD.next()); // the stock world channel (-71), as Panel sends it
            }

            WORLD.nextAt = now + delay(1, WORLD.delayMs);
         }
      } catch (Exception exception) {
      }
   }

   /** Driver and diagnostics: each channel's switch, lines and next time. */
   public static String state() {
      return "map " + MAP.isEnabled + " '" + MAP.content + "' " + MAP.nextAt + " world " + WORLD.isEnabled + " '"
         + WORLD.content + "' " + WORLD.nextAt;
   }

   /** The gap after a line: the chosen one, never under the channel's floor. */
   public static int delay(int type, int chosenMs) {
      return Math.max(chosenMs, type == 1 ? WORLD_FLOOR_MS : MAP_FLOOR_MS);
   }
}
