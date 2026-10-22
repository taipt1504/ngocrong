package nro.mod;

import java.util.Vector;
import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.screen.GameScr;

public class ChatCommandMenu {
   public static boolean isShow = false;
   public static int scrollTop = 0;
   public static int maxVisibleLines = 10;
   public static int selectedIndex = 0;
   public static Vector vCommands = new Vector();

   public static void moveSelection(int delta) {
      int i = vCommands.size();
      if (i != 0) {
         selectedIndex += delta;
         if (selectedIndex < 0) {
            selectedIndex = i - 1;
         }

         if (selectedIndex >= i) {
            selectedIndex = 0;
         }

         if (selectedIndex < scrollTop) {
            scrollTop = selectedIndex;
         } else if (selectedIndex >= scrollTop + maxVisibleLines / 2) {
            scrollTop = selectedIndex - maxVisibleLines / 2;
         }

         if (scrollTop < 0) {
            scrollTop = 0;
         }

         if (scrollTop > i - 1) {
            scrollTop = i - 1;
         }
      }
   }

   public static String[] split(String text, String separator) {
      Vector vector = new Vector();

      for (int i = text.indexOf(separator); i >= 0; i = text.indexOf(separator)) {
         vector.addElement(text.substring(0, i));
         text = text.substring(i + separator.length());
      }

      vector.addElement(text);
      String[] astring = new String[vector.size()];

      for (int j = 0; j < vector.size(); j++) {
         astring[j] = (String)vector.elementAt(j);
      }

      return astring;
   }

   public static void sortIgnoreCase(String[] array) {
      for (int i = 0; i < array.length - 1; i++) {
         for (int j = i + 1; j < array.length; j++) {
            if (array[i].toLowerCase().compareTo(array[j].toLowerCase()) > 0) {
               String s = array[i];
               array[i] = array[j];
               array[j] = s;
            }
         }
      }
   }

   public static void paint(mGraphics g) {
      if (isShow) {
         int i = GameCanvas.w;
         byte b0 = 20;
         byte b1 = 70;
         int j = i - 40;
         int k = 0;

         for (int l = scrollTop; l < vCommands.size(); l++) {
            ChatCommandItem chatcommanditem = (ChatCommandItem)vCommands.elementAt(l);
            if (k + chatcommanditem.lines.length > maxVisibleLines) {
               k = maxVisibleLines;
               break;
            }

            k += chatcommanditem.lines.length;
         }

         int i2 = k * 15 + 30;
         g.cachedTextures.setColor(0);
         g.cachedTextures.fillRect(20, 70, j, i2);
         g.cachedTextures.setColor(16777215);
         g.cachedTextures.drawRect(20, 70, j, i2);
         mFont.tahoma_7_red.drawString(g, "Chat Command", 20 + j / 2, 75, 2, mFont.tahoma_7_grey);
         g.cachedTextures.setClip(21, 92, j - 2, i2 - 25);
         byte b2 = 95;
         int i1 = 0;

         for (int j1 = scrollTop; j1 < vCommands.size(); j1++) {
            ChatCommandItem chatcommanditem1 = (ChatCommandItem)vCommands.elementAt(j1);

            for (int k1 = 0; k1 < chatcommanditem1.lines.length && i1 < maxVisibleLines; k1++) {
               int l1 = 95 + i1 * 15;
               if (j1 == selectedIndex) {
                  g.cachedTextures.setColor(16711680);
                  g.cachedTextures.fillRect(22, l1 - 2, j - 4, 15);
               }

               mFont.tahoma_7_yellow.drawString(g, chatcommanditem1.lines[k1], 28, l1, 0, mFont.tahoma_7_grey);
               i1++;
            }

            if (i1 >= maxVisibleLines) {
               break;
            }
         }

         g.cachedTextures.setClip(0, 0, i, GameCanvas.h);
      }
   }

   public static Vector wrapText(String text, int maxWidth) {
      Vector vector = new Vector();
      if (mFont.tahoma_7_yellow.getWidth(text) <= maxWidth) {
         vector.addElement(text);
         return vector;
      }

      String[] astring = split(text, " ");
      String s = "";

      for (int i = 0; i < astring.length; i++) {
         String s1 = s + (s.equals("") ? "" : " ") + astring[i];
         if (mFont.tahoma_7_yellow.getWidth(s1) <= maxWidth) {
            s = s1;
         } else {
            vector.addElement(s);
            s = astring[i];
         }
      }

      vector.addElement(s);
      return vector;
   }

   public static void loadCommands(String content) {
      vCommands.removeAllElements();
      String[] astring = split(content, "\n");
      sortIgnoreCase(astring);
      int i = GameCanvas.w - 60;

      for (int j = 0; j < astring.length; j++) {
         String s = astring[j].replace('\r', ' ').trim();
         if (s.length() > 0) {
            Vector vector = wrapText(s, i);
            String[] astring1 = new String[vector.size()];

            for (int k = 0; k < vector.size(); k++) {
               astring1[k] = (String)vector.elementAt(k);
            }

            vCommands.addElement(new ChatCommandItem(s, astring1));
         }
      }

      resetSelection();
   }

   public static void resetSelection() {
      selectedIndex = 0;
      scrollTop = 0;
   }

   public static boolean keyPress(int keyCode) {
      if (!isShow) {
         return false;
      }

      if (keyCode == 50 || keyCode == -1) {
         moveSelection(-1);
         return true;
      }

      if (keyCode == 56 || keyCode == -2) {
         moveSelection(1);
         return true;
      }

      if (keyCode == 53 || keyCode == 10 || keyCode == -5) {
         if (selectedIndex < vCommands.size()) {
            ChatCommandItem chatcommanditem = (ChatCommandItem)vCommands.elementAt(selectedIndex);
            executeCommand(chatcommanditem.text);
            isShow = false;
         }

         return true;
      } else {
         if (keyCode != 48 && keyCode != -7) {
            return true;
         }

         isShow = false;
         return true;
      }
   }

   public static void executeCommand(String line) {
      try {
         String s = "";
         int i = line.indexOf(":");
         s = i != -1 ? line.substring(0, i).trim() : line.trim();
         if (s.startsWith("-") || hasPlaceholderX(s)) {
            if (hasPlaceholderX(s)) {
               GameScr.info1.addInfo("Lệnh cần số thay X!", 0);
            }

            return;
         }

         if (s.length() > 0) {
            TaiptMod.getInstance().handleChatCommand(s);
         }
      } catch (Exception exception) {
      }
   }

   public static boolean hasPlaceholderX(String command) {
      return command != null && command.indexOf("X") != -1;
   }
}
