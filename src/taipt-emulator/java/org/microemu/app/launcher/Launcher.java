package org.microemu.app.launcher;

import java.util.Vector;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;
import javax.microedition.midlet.MIDlet;
import org.microemu.MIDletEntry;
import org.microemu.app.CommonInterface;

public class Launcher extends MIDlet implements CommandListener {
   public static final String NOMIDLETS = "[no midlets]";
   public static final Command CMD_LAUNCH = new Command("Start", 8, 0);
   public static String midletSuiteName = null;
   public static Vector midletEntries = new Vector();
   public MIDlet currentMIDlet = null;
   public CommonInterface common;
   public List menuList;

   public static void addMIDletEntry(MIDletEntry entry) {
      midletEntries.addElement(entry);
   }

   public static void setSuiteName(String suiteName) {
      midletSuiteName = suiteName;
   }

   public String getSuiteName() {
      return midletSuiteName;
   }

   public Launcher(CommonInterface commonInterface) {
      this.common = commonInterface;
   }

   public static void removeMIDletEntries() {
      midletEntries.removeAllElements();
   }

   public MIDlet getCurrentMIDlet() {
      return this.currentMIDlet;
   }

   @Override
   public void destroyApp(boolean unconditional) {
   }

   @Override
   public void pauseApp() {
   }

   @Override
   public void startApp() {
      this.menuList = new List("Launcher", 3);
      this.menuList.addCommand(CMD_LAUNCH);
      this.menuList.setCommandListener(this);
      if (midletEntries.size() == 0) {
         this.menuList.append("[no midlets]", (Image)null);
      } else {
         for (int i = 0; i < midletEntries.size(); i++) {
            this.menuList.append(((MIDletEntry)midletEntries.elementAt(i)).getName(), (Image)null);
         }
      }

      Display.getDisplay(this).setCurrent(this.menuList);
   }

   public MIDletEntry getSelectedMidletEntry() {
      if (this.menuList != null) {
         int i = this.menuList.getSelectedIndex();
         if (!this.menuList.getString(i).equals("[no midlets]")) {
            return (MIDletEntry)midletEntries.elementAt(i);
         }
      }

      return null;
   }

   public void setCurrentMIDlet(MIDlet midlet) {
      this.currentMIDlet = midlet;
   }

   @Override
   public void commandAction(Command c, Displayable d) throws Throwable {
      if (d == this.menuList && (c == List.SELECT_COMMAND || c == CMD_LAUNCH) && this.getSelectedMidletEntry() != null) {
         this.common.initMIDlet(true);
      }
   }
}
