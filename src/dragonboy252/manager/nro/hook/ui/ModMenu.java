package nro.hook.ui;

import java.util.Vector;

import nro.GameCanvas;
import nro.hook.control.ModControl;
import nro.hook.control.ModEdits;
import nro.screen.GameScr;
import nro.ui.Command;
import nro.ui.IActionListener;
import nro.ui.InputDlg;
import nro.util.MyVector;

/**
 * The in-game mod menu as MOD DP 250 has it (AutoMenu.cme, key x): the groups of the Control Manager's cards, then each
 * group's settings with their value; a switch flips at a tap, a choice opens its options, a number or text asks in the
 * game's input box. Every change goes through ModEdits, so the manager keeps it as this account's own value. The last
 * two rows are DP's "Lưu cho toàn bộ" (this account's own values into its mod group) and "Reload cài đặt (theo
 * nhóm)". Labels and choices come from the manager ("modcat", ModCatalog.menuLines): one source. Game thread only.
 */
public final class ModMenu implements IActionListener {
   static final int GROUP = 1;
   static final int SETTING = 2;
   static final int OPTION = 3;
   static final int INPUT_OK = 4;
   static final int SAVE_GROUP = 5;
   static final int RELOAD = 6;
   static final int WEAR = 7;

   /** {key, category, label, type, min, max, options} per setting, in card order. */
   private static final Vector catalog = new Vector();
   private static final ModMenu LISTENER = new ModMenu();
   private static InputDlg input;
   private static String[] editing;

   private ModMenu() {
   }

   /** The manager's "modcat" command: {"modcat", line, line, ...}. */
   public static void setCatalog(String[] cmd) {
      catalog.removeAllElements();
      for (int i = 1; i < cmd.length; i++) {
         String[] f = split(cmd[i], '\t');
         if (f.length >= 7) {
            catalog.addElement(f);
         }
      }
   }

   static String[] split(String s, char sep) {
      Vector v = new Vector();
      int from = 0;
      while (true) {
         int at = s.indexOf(sep, from);
         v.addElement(at < 0 ? s.substring(from) : s.substring(from, at));
         if (at < 0) break;
         from = at + 1;
      }

      String[] a = new String[v.size()];
      v.copyInto(a);
      return a;
   }

   /** The groups in card order, each once. Pure on the catalog. */
   static Vector groups(Vector cat) {
      Vector g = new Vector();
      for (int i = 0; i < cat.size(); i++) {
         String c = ((String[])cat.elementAt(i))[1];
         if (!g.contains(c)) g.addElement(c);
      }

      return g;
   }

   /** A setting's row: "label: value", a switch as ON/OFF and a choice by its label. Pure. */
   static String caption(String[] f, String value) {
      String v = value;
      if (f[3].equals("BOOL")) {
         v = "1".equals(value) ? "ON" : "OFF";
      } else if (f[6].length() > 0) {
         String[] opts = split(f[6], ';');
         for (int i = 0; i < opts.length; i++) {
            int bar = opts[i].indexOf('|');
            if (bar > 0 && opts[i].substring(0, bar).equals(value)) v = opts[i].substring(bar + 1);
         }
      }

      return f[2] + ": " + (v.length() == 0 ? "(trống)" : v);
   }

   public static boolean ready() {
      return catalog.size() > 0;
   }

   /** Key x or the menu row: the groups. */
   public static void open() {
      if (!ready()) {
         GameScr.info1.addInfo("Menu mod chưa sẵn sàng (chờ Control Manager)", 0);
         return;
      }

      MyVector items = new MyVector();
      Vector g = groups(catalog);
      for (int i = 0; i < g.size(); i++) {
         items.addElement(new Command((String)g.elementAt(i), LISTENER, GROUP, g.elementAt(i)));
      }

      items.addElement(new Command("Sử dụng nhanh: Set 1", LISTENER, WEAR, new Integer(0)));
      items.addElement(new Command("Sử dụng nhanh: Set 2", LISTENER, WEAR, new Integer(1)));
      items.addElement(new Command("Lưu cho toàn bộ (vào nhóm mod)", LISTENER, SAVE_GROUP, null));
      items.addElement(new Command("Reload cài đặt (theo nhóm)", LISTENER, RELOAD, null));
      show(items);
   }

   private static void show(MyVector items) {
      GameCanvas.menu.showMenu = false;
      GameCanvas.menu.startAt(items);
   }

   private static void group(String name) {
      MyVector items = new MyVector();
      for (int i = 0; i < catalog.size(); i++) {
         String[] f = (String[])catalog.elementAt(i);
         if (f[1].equals(name) && ModControl.known(f[0])) {
            items.addElement(new Command(caption(f, ModControl.get(f[0])), LISTENER, SETTING, f));
         }
      }

      show(items);
   }

   private static void setting(String[] f) {
      String now = ModControl.get(f[0]);
      if (f[3].equals("BOOL")) {
         done(f, ModEdits.edit(f[0], "1".equals(now) ? "0" : "1"));
         return;
      }

      if (f[6].length() > 0) {
         MyVector items = new MyVector();
         String[] opts = split(f[6], ';');
         for (int i = 0; i < opts.length; i++) {
            int bar = opts[i].indexOf('|');
            if (bar > 0) {
               items.addElement(new Command(opts[i].substring(bar + 1), LISTENER, OPTION,
                  new String[] {f[0], opts[i].substring(0, bar), f[1], f[2]}));
            }
         }

         show(items);
         return;
      }

      if (input == null) {
         input = new InputDlg();
      }

      editing = f;
      input.show(f[2] + (f[3].equals("INT") ? " (" + f[4] + " - " + f[5] + ")" : ""), new Command("OK", LISTENER,
         INPUT_OK, null), 0);
      input.tfInput.setText(now);
   }

   private static void done(String[] f, String result) {
      if (result.startsWith("err:")) {
         GameScr.info1.addInfo(f[2] + ": " + result.substring(4), 0);
      } else {
         GameScr.info1.addInfo(caption(f, ModControl.get(f[0])) + (result.startsWith("need:") ? " (" + result.substring(5)
            + ")" : ""), 0);
      }

      group(f[1]); // back to the group, its values fresh
   }

   public void perform(int idAction, Object p) {
      try {
         if (idAction == GROUP) {
            group((String)p);
         } else if (idAction == SETTING) {
            setting((String[])p);
         } else if (idAction == OPTION) {
            String[] o = (String[])p;
            String[] f = find(o[0]);
            if (f != null) done(f, ModEdits.edit(o[0], o[1]));
         } else if (idAction == INPUT_OK) {
            String v = input.tfInput.getText().trim();
            GameCanvas.currentDialog = null;
            String[] f = editing;
            editing = null;
            if (f != null) done(f, ModEdits.edit(f[0], v));
         } else if (idAction == SAVE_GROUP) {
            ModEdits.edit(ModEdits.SAVE_TO_GROUP, "");
            GameScr.info1.addInfo("Đã gửi: lưu cài đặt riêng vào nhóm mod", 0);
         } else if (idAction == WEAR) {
            nro.hook.item.EquipSet.wear(((Integer)p).intValue());
         } else if (idAction == RELOAD) {
            ModEdits.edit(ModEdits.RESET, "");
            GameScr.info1.addInfo("Đã gửi: áp lại nhóm mod", 0);
         }
      } catch (Throwable t) {
         GameScr.info1.addInfo("Menu mod lỗi: " + t, 0);
      }
   }

   private static String[] find(String key) {
      for (int i = 0; i < catalog.size(); i++) {
         String[] f = (String[])catalog.elementAt(i);
         if (f[0].equals(key)) return f;
      }

      return null;
   }

   /** Tests: the catalog as the manager sends it. */
   static Vector catalog() {
      return catalog;
   }
}
