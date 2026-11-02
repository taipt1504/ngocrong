package nro.hook.ui;

import java.util.Hashtable;

import nro.model.Char;
import nro.model.ItemTemplate;
import nro.model.ItemTemplates;
import nro.model.ItemTime;
import nro.model.Mob;
import nro.model.Skill;

/**
 * Đồng hồ hiệu ứng (view7, FEATURES.md 2.8, C18, proposals 1.2): ModStrip's lines for what runs on us and on our
 * target (TDHS, thôi miên, choáng, trói, hoá đá, khiên, khỉ, huýt sáo) with the seconds the stock client counts down
 * itself (Char.freezSeconds, sleepSeconds, stunSeconds, holdSeconds, protectSeconds, monkeySeconds, huytSaoSeconds),
 * every skill still cooling down (Skill.lastTimeUseThisSkill) and every buff icon (Char.vItemTime, named after the
 * item that has that icon). Hoá đá has no timer in the client: its seconds count from when we first saw it. Reads the
 * client's state only: no request, no packet. Game thread only (ModStrip.build, twice a second).
 */
public final class EffectClock {
   /** view7: on or off (ModFlags). */
   public static boolean on;
   /** When our stone (hoá đá) was first seen, -1 none. */
   private static long stoneSince = -1L;
   /** icon id -> item name (or ""), filled as icons show up. */
   private static final Hashtable iconNames = new Hashtable();

   private EffectClock() {
   }

   /** Appends "name Ns" (or the name alone when secs < 0) to b when on, comma separated. Pure. */
   static void part(StringBuffer b, String name, boolean on, int secs) {
      if (!on) {
         return;
      }

      if (b.length() > 0) {
         b.append(", ");
      }

      b.append(name);
      if (secs >= 0) {
         b.append(' ').append(secs).append('s');
      }
   }

   /** ms left of a cooldown as "2,1s" (tenths, rounded up). Pure. */
   static String seconds(long ms) {
      long tenths = (Math.max(0L, ms) + 99L) / 100L;
      return tenths / 10L + "," + tenths % 10L + "s";
   }

   /**
    * The effects on a char as one comma list, "" when none. Pure but for the fields it reads.
    * @param self our own char: our own Trói and hoá đá have their seconds only on ours
    */
   static String effects(Char c, boolean self, long stoneSecs) {
      StringBuffer b = new StringBuffer();
      part(b, "TDHS", c.isFreez, Math.max(0, c.freezSeconds));
      part(b, "Thôi miên", c.sleepEff, c.sleepSeconds);
      part(b, "Choáng", c.blindEff, c.stunSeconds);
      part(b, "Bị trói", c.holdEffID != 0, -1); // the client counts no seconds for the one held
      part(b, "Đang trói", self && c.holdSeconds > 0, c.holdSeconds); // our own Trói: Char.setHoldChar counts it on us
      part(b, "Hoá đá", c.stone, self ? (int)stoneSecs : -1);
      part(b, "Khiên", c.protectEff, c.protectSeconds);
      part(b, "Khỉ", c.isMonkey == 1, c.monkeySeconds);
      part(b, "Huýt sáo", c.huytSaoSeconds > 0, c.huytSaoSeconds);
      return b.toString();
   }

   /** A mob's effects: the client keeps no seconds for them. */
   static String effects(Mob m) {
      StringBuffer b = new StringBuffer();
      part(b, "TDHS", m.isFreez, -1);
      part(b, "Thôi miên", m.sleepEff, -1);
      part(b, "Choáng", m.blindEff, -1);
      part(b, "Trói", m.holdEffID != 0, -1);
      return b.toString();
   }

   /** The skills still cooling down, "Kamejoko 2,1s, Đấm Dragon 0,4s"; "" when none. */
   static String cooldowns(Char me, long now) {
      StringBuffer b = new StringBuffer();
      for (int i = 0; me.vSkillFight != null && i < me.vSkillFight.size(); i++) {
         Skill s = (Skill)me.vSkillFight.elementAt(i);
         if (s == null || s.template == null || s.lastTimeUseThisSkill <= 0L) {
            continue;
         }

         long left = s.coolDown - (now - s.lastTimeUseThisSkill);
         if (left > 0L) {
            if (b.length() > 0) {
               b.append(", ");
            }

            b.append(s.template.name).append(' ').append(seconds(left));
         }
      }

      return b.toString();
   }

   /** The running buffs (Char.vItemTime) as "Bổ huyết 12:30, 4:00"; "" when none. */
   static String buffs() {
      StringBuffer b = new StringBuffer();
      for (int i = 0; i < Char.vItemTime.size(); i++) {
         ItemTime it = (ItemTime)Char.vItemTime.elementAt(i);
         if (it == null) {
            continue;
         }

         if (b.length() > 0) {
            b.append(", ");
         }

         String name = iconName(it.idIcon);
         b.append(name.length() > 0 ? name + " " : "").append(UiFormat.clock(it.minute * 60 + it.second));
      }

      return b.toString();
   }

   /** The name of the item whose icon this is, "" when no template has it; looked up once per icon. */
   private static String iconName(short icon) {
      Short k = new Short(icon);
      String n = (String)iconNames.get(k);
      if (n == null) {
         n = "";
         try {
            for (java.util.Enumeration e = ItemTemplates.itemTemplate.elements(); e.hasMoreElements(); ) {
               ItemTemplate t = (ItemTemplate)e.nextElement();
               if (t != null && t.iconID == icon && t.name != null) {
                  n = t.name;
                  break;
               }
            }
         } catch (Throwable t) {
            // the table is filled by the network thread while it loads: try again next time
            return "";
         }

         iconNames.put(k, n);
      }

      return n;
   }

   /** ModStrip's lines when view7 is on: us, the target, the cooldowns, the buffs; only the lines with something in them. */
   static void lines(Char me, long now, Lines out) {
      if (me.stone) {
         if (stoneSince < 0L) {
            stoneSince = now;
         }
      } else {
         stoneSince = -1L;
      }

      String mine = effects(me, true, stoneSince >= 0L ? (now - stoneSince) / 1000L : 0L);
      if (mine.length() > 0) {
         out.add("Bạn: " + mine, UiTheme.WARN);
      }

      String target = me.charFocus != null ? effects(me.charFocus, false, 0L) : me.mobFocus != null ? effects(me.mobFocus) : "";
      if (target.length() > 0) {
         out.add("Mục tiêu: " + target, UiTheme.TEXT);
      }

      String cd = cooldowns(me, now);
      if (cd.length() > 0) {
         out.add("Hồi chiêu: " + cd, UiTheme.TEXT_DIM);
      }

      String buff = buffs();
      if (buff.length() > 0) {
         out.add("Buff: " + buff, UiTheme.ACCENT);
      }
   }

   /** Where the lines go (ModStrip). */
   interface Lines {
      void add(String s, int color);
   }
}
