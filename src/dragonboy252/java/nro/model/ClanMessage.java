package nro.model;

import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.ui.IActionListener;
import nro.util.MyVector;
import nro.util.NinjaUtil;
import nro.util.mResources;

public final class ClanMessage implements IActionListener {
   public static MyVector vMessage = new MyVector("v Message");
   public int timeAgo;
   public long time;
   public String playerName;
   public int maxCap;
   public byte role;
   public int playerId;
   public byte color;
   public int id;
   public int type;
   public String[] chat;
   public String[] option;
   public int recieve;

   public static void addMessage(ClanMessage cm, int index, boolean upToTop) {
      for (int i = 0; i < vMessage.size(); i++) {
         ClanMessage clanmessage;
         if ((clanmessage = (ClanMessage)vMessage.elementAt(i)).id == cm.id) {
            vMessage.removeElement(clanmessage);
            if (!upToTop) {
               vMessage.insertElementAt(cm, i);
               return;
            }

            vMessage.insertElementAt(cm, 0);
            return;
         }

         if (clanmessage.maxCap != 0 && clanmessage.recieve == clanmessage.maxCap) {
            vMessage.removeElement(clanmessage);
         }
      }

      if (index == -1) {
         vMessage.addElement(cm);
      } else {
         vMessage.insertElementAt(cm, 0);
      }

      if (vMessage.size() > 20) {
         vMessage.removeElementAt(vMessage.size() - 1);
      }
   }

   public final void update() {
      if (this.time != 0L) {
         this.timeAgo = (int)(System.currentTimeMillis() / 1000L - this.time);
      }
   }

   public final void paint(mGraphics g, int x, int y) {
      mFont mfont = mFont.tahoma_7b_dark;
      if (this.role == 0) {
         mfont = mFont.tahoma_7b_red;
      } else if (this.role == 1) {
         mfont = mFont.tahoma_7b_green;
      } else if (this.role == 2) {
         mfont = mFont.tahoma_7b_green2;
      }

      if (this.type == 0) {
         mfont.drawString(g, this.playerName, x + 3, y + 1, 0);
         if (this.color == 0) {
            mFont.tahoma_7_grey.drawString(g, this.chat[0] + (this.chat.length > 1 ? "..." : ""), x + 3, y + 11, 0);
         } else {
            mFont.tahoma_7_red.drawString(g, this.chat[0] + (this.chat.length > 1 ? "..." : ""), x + 3, y + 11, 0);
         }

         mFont.tahoma_7_grey.drawString(g, NinjaUtil.getTimeAgo(this.timeAgo) + " " + mResources.before, x + GameCanvas.panel.wScroll - 3, y + 1, 1);
      }

      if (this.type == 1) {
         mfont.drawString(g, this.playerName + " (" + this.recieve + "/" + this.maxCap + ")", x + 3, y + 1, 0);
         mFont.tahoma_7_blue.drawString(g, mResources.request_pea + " " + NinjaUtil.getTimeAgo(this.timeAgo) + " " + mResources.before, x + 3, y + 11, 0);
      }

      if (this.type == 2) {
         mfont.drawString(g, this.playerName, x + 3, y + 1, 0);
         mFont.tahoma_7_blue.drawString(g, mResources.joinClan, x + 3, y + 11, 0);
      }
   }

   public final void perform(int idAction, Object p) {
   }
}
