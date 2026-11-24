import java.awt.Component;
import java.awt.Container;
import java.awt.Window;
import java.awt.image.BufferedImage;
import java.io.File;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.AbstractButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/** Scripted UI driver for the Control Manager (test tool, not shipped). Steps come from a file, one per line. */
public class Driver {
    static File shots;

    public static void main(String[] a) throws Exception {
        shots = new File(a[1]);
        shots.mkdirs();
        List<String> steps = Files.readAllLines(new File(a[0]).toPath());
        Class.forName("dev.taipt.manager.Launcher").getMethod("main", String[].class).invoke(null, (Object) new String[] {a[2]});
        JFrame w = null;
        while (w == null) {
            Thread.sleep(200);
            w = (JFrame) find("TaiPT.DEV Control Manager");
        }
        Thread.sleep(1500);
        try {
            for (String line : steps) {
                if (line.trim().isEmpty() || line.startsWith("#")) continue;
                String[] s = line.trim().split("\\|");
                System.out.println("[driver] " + s[0] + (s.length > 1 ? " " + s[1] : ""));
                step(w, s);
            }
        } catch (Throwable t) {
            t.printStackTrace(System.out);
        } finally {
            System.exit(0);
        }
    }

    static void step(JFrame w, String[] s) throws Exception {
        if (OWN_DIALOG.contains(s[0])) dismissLingering();
        switch (s[0]) {
            case "wait": Thread.sleep(Long.parseLong(s[1]) * 1000); break;
            case "shot": shot(w, s[1]); break;
            case "shotmain": shot((Window) find("TaiPT.DEV"), s[1]); break;
            case "add": openAdd(w); fill(s[1], s[2], s[3], s[4]); break;
            case "addfile": {
                List<String> c = Files.readAllLines(new File(s[2]).toPath());
                openAdd(w);
                fill(s[1], c.get(0), c.get(1), s[3]);
                break;
            }
            case "select": select(w, s[1]); break;
            case "theme": {
                java.lang.reflect.Method m = Class.forName("dev.taipt.manager.ui.Theme").getDeclaredMethod("setDark", boolean.class);
                m.setAccessible(true);
                onEdt(() -> { try { m.invoke(null, "dark".equals(s[1])); } catch (Exception e) { throw new RuntimeException(e); } });
                break;
            }
            case "edit": select(w, s[1]); click(w, "Sửa", false); relabel(s[2]); break;
            case "delete": select(w, s[1]); click(w, "Xoá", false); okDialog("Xoá tài khoản"); break;
            case "login": select(w, s[1]); click(w, "Đăng nhập", true); break;
            case "logout": select(w, s[1]); click(w, "Thoát", false); okDialog("Thoát"); break;
            case "check": select(w, s[1]); onEdt(() -> { JTable t = table(w); t.setValueAt(true, t.getSelectedRow(), 0); }); break;
            case "loginall": click(w, s.length > 1 ? s[1] : "Đăng nhập tất cả", false); okDialog("Đăng nhập "); break;
            case "assign": assign(w, s[1], s[2], s.length > 3 && s[3].equals("spend")); break; // assign|label|group[|spend]: spend answers the "Tiêu ngọc" sheet OK
            case "dumpmods": onEdt(() -> { JTable t = table(w); javax.swing.table.TableModel m = t.getModel(); for (int r = 0; r < m.getRowCount(); r++) System.out.println("[row] " + m.getValueAt(r, 1) + " | " + str(m.getValueAt(r, 5)) + " | " + str(m.getValueAt(r, 6))); }); break;
            case "goto": {
                Object slots = field(w, "slots");
                java.util.List<?> accs = (java.util.List<?>) field(w, "accounts");
                String id = null;
                for (Object acc : accs) if (s[1].equals(acc.getClass().getField("label").get(acc))) id = (String) acc.getClass().getField("id").get(acc);
                slots.getClass().getMethod("gotoMap", java.util.Collection.class, int.class).invoke(slots, java.util.Collections.singletonList(id), Integer.parseInt(s[2]));
                break;
            }
            case "act": { // act|label|action[|arg]: a one-shot action of the hook (SlotController.act)
                Object slots = field(w, "slots");
                java.util.List<?> accs = (java.util.List<?>) field(w, "accounts");
                String id = null;
                for (Object acc : accs) if (s[1].equals(acc.getClass().getField("label").get(acc))) id = (String) acc.getClass().getField("id").get(acc);
                slots.getClass().getMethod("act", java.util.Collection.class, String.class, String.class, String.class)
                    .invoke(slots, java.util.Collections.singletonList(id), s[2], s.length > 3 ? s[3] : "", "driver " + s[2]);
                break;
            }
            case "dump": { // dump|label: the account's last snapshot as the manager reads it (quick view, statuses)
                Object slots = field(w, "slots");
                java.util.List<?> accs = (java.util.List<?>) field(w, "accounts");
                String id = null;
                for (Object acc : accs) if (s[1].equals(acc.getClass().getField("label").get(acc))) id = (String) acc.getClass().getField("id").get(acc);
                Object info = slots.getClass().getMethod("infoOf", String.class).invoke(slots, id);
                if (info == null) { System.out.println("[dump] not in game"); break; }
                for (String f : new String[] {"map", "zone", "pos", "stats", "mod", "buff", "bag", "bossIcons", "gotoState", "icons", "pickers", "event"}) {
                    Object v = info.getClass().getField(f).get(info);
                    String t = String.valueOf(v).replace('\n', ';');
                    System.out.println("[dump] " + f + " = " + (t.length() > 600 ? t.substring(0, 600) + "…" : t));
                }
                break;
            }
            case "shotemu": { // the emulator window (the game's screen), not the manager's
                for (Window x : Window.getWindows()) {
                    if (x instanceof JFrame && x.isShowing() && x != w) shot(x, s[1]);
                }
                break;
            }
            case "group": onEdt(() -> { javax.swing.JList<?> l = list(w); for (int i = 0; i < l.getModel().getSize(); i++) if (String.valueOf(l.getModel().getElementAt(i)).equals(s[1])) l.setSelectedIndex(i); }); break;
            case "press": click(w, s[1], true); break;
            case "shotwin": shot(find(s[1]), s[2]); break; // shotwin|title prefix|name: a dialog or other window
            case "close": onEdt(() -> find(s[1]).dispose()); break;
            case "quick": { // quick|label: the account's detail drawer (was the quick view dialog; qtab no longer applies)
                java.util.List<?> accs = (java.util.List<?>) field(w, "accounts");
                for (Object acc : accs) {
                    if (!s[1].equals(acc.getClass().getField("label").get(acc))) continue;
                    java.lang.reflect.Method m = w.getClass().getDeclaredMethod("quickView", acc.getClass());
                    m.setAccessible(true);
                    onEdtLater(() -> m.invoke(w, acc));
                }
                Thread.sleep(1500);
                break;
            }
            case "qtab": onEdt(() -> { // qtab|title prefix|index: a tab of a dialog (quick view...)
                tabs((Container) find(s[1])).setSelectedIndex(Integer.parseInt(s[2]));
            }); break;
            case "focus": onEdt(() -> table(w).requestFocusInWindow()); break;
            case "tab": onEdt(() -> { // tab|n: section n of the left rail (0 Tổng quan, 1 Tài khoản, 2 Nhóm mod, ...)
                Object nav = field(w, "nav");
                nav.getClass().getMethod("selectIndex", int.class).invoke(nav, Integer.parseInt(s[1]) + 1);
            }); break;
            case "drop": org.microemu.app.util.ProxyManager.getInstance().triggerSlotReconnect(Integer.parseInt(s[1])); break;
            case "dumplog": System.out.println(text(w)); break;
            case "mapfail": { // mapfail|slot: what Controller.loadInfoMap's catch did when a map load threw (resetToLoginScr while connected)
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                cl.loadClass("nro.GameCanvas").getMethod("resetToLoginScr").invoke(null);
                cl.loadClass("nro.screen.ServerListScreen").getField("waitToLogin").set(null, true);
                cl.loadClass("nro.GameCanvas").getMethod("endDlg").invoke(null);
                cl.loadClass("nro.net.Controller").getMethod("loadCurrMap", byte.class).invoke(null, (byte) 0);
                Object svc = cl.loadClass("nro.net.Service").getMethod("gI").invoke(null);
                svc.getClass().getMethod("finishLoadMap").invoke(svc);
                cl.loadClass("nro.model.Char").getField("isLoadingMap").set(null, false);
                System.out.println("[driver] mapfail done");
                break;
            }
            case "rawzone": { // rawzone|slot|zone: the stock zone request (Service.requestChangeZone), whatever screen is up
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object svc = cl.loadClass("nro.net.Service").getMethod("gI").invoke(null);
                svc.getClass().getMethod("requestChangeZone", int.class).invoke(svc, Integer.parseInt(s[2]));
                System.out.println("[driver] rawzone " + s[2]);
                break;
            }
            case "beans": { // beans|slot: clan, bean requests in the clan list, beans in bag and box
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object me = cl.loadClass("nro.model.Char").getMethod("myCharz").invoke(null);
                Class<?> bk = cl.loadClass("nro.hook.supply.BeanKeeper");
                Class<?> itemArr = Class.forName("[Lnro.model.Item;", false, cl);
                java.lang.reflect.Method beans = bk.getMethod("beans", itemArr);
                Object clan = me.getClass().getField("clan").get(me);
                StringBuilder b = new StringBuilder("[driver] beans: clan " + (clan == null ? "null" : clan.getClass().getField("ID").get(clan))
                    + ", bag " + beans.invoke(null, me.getClass().getField("arrItemBag").get(me))
                    + ", box " + beans.invoke(null, me.getClass().getField("arrItemBox").get(me)) + ", requests:");
                java.util.Vector<?> v = (java.util.Vector<?>) cl.loadClass("nro.model.ClanMessage").getField("vMessage").get(null);
                for (Object cm : v) {
                    if (((Number) cm.getClass().getField("type").get(cm)).intValue() != 1) continue;
                    b.append(" [id ").append(cm.getClass().getField("id").get(cm)).append(" mine ")
                        .append(cm.getClass().getField("playerId").get(cm).equals(me.getClass().getField("charID").get(me)))
                        .append(" ").append(cm.getClass().getField("recieve").get(cm)).append('/').append(cm.getClass().getField("maxCap").get(cm)).append(']');
                }
                b.append(" (messages ").append(v.size()).append(')');
                System.out.println(b);
                break;
            }
            case "beantrip": { // beantrip|slot|keep: StashTrip.beans(keep), Cho đậu's refill of the chest from the bag
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object ok = cl.loadClass("nro.hook.item.StashTrip").getMethod("beans", int.class).invoke(null, Integer.parseInt(s[2]));
                System.out.println("[driver] beantrip started " + ok);
                break;
            }
            case "watchskill": { // watchskill|slot|sec: every change of the selected skill (myskill) and monkey state, sec seconds
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Class<?> ch = cl.loadClass("nro.model.Char");
                Class<?> gs = cl.loadClass("nro.screen.GameScr");
                String last = "";
                long end = System.currentTimeMillis() + Long.parseLong(s[2]) * 1000;
                while (System.currentTimeMillis() < end) {
                    Object me = ch.getMethod("myCharz").invoke(null);
                    Object my = me.getClass().getField("myskill").get(me);
                    Object t = my == null ? null : my.getClass().getField("template").get(my);
                    String now = (t == null ? "-" : t.getClass().getField("id").get(t)) + " monkey " + me.getClass().getField("isMonkey").get(me)
                        + " auto " + gs.getField("isAutoPlay").get(null) + " fused " + me.getClass().getField("isNhapThe").get(me);
                    if (!now.equals(last)) {
                        System.out.println("[driver] watch " + System.currentTimeMillis() + " skill " + now);
                        last = now;
                    }
                    Thread.sleep(100);
                }
                break;
            }
            case "profile": { // profile|slot: what an E2E run can use on this character (no name printed)
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object me = cl.loadClass("nro.model.Char").getMethod("myCharz").invoke(null);
                Class<?> c = me.getClass();
                StringBuilder b = new StringBuilder("[driver] profile gender " + c.getField("cgender").get(me) + " power "
                    + c.getField("cPower").get(me) + " pet " + c.getField("havePet").get(me) + " fused " + c.getField("isNhapThe").get(me)
                    + " clan " + (c.getField("clan").get(me) != null) + " gems " + c.getField("luong").get(me) + "/" + c.getField("luongKhoa").get(me)
                    + " canAutoPlay " + cl.loadClass("nro.screen.GameScr").getField("canAutoPlay").get(null)
                    + " task " + taskOf(me) + " skills");
                for (Object sk : (java.util.Vector<?>) c.getField("vSkill").get(me)) {
                    Object t = sk.getClass().getField("template").get(sk);
                    b.append(' ').append(t.getClass().getField("id").get(t));
                }
                b.append(" bag");
                Object[] bag = (Object[]) c.getField("arrItemBag").get(me);
                for (Object it : bag) {
                    if (it == null) continue;
                    Object t = it.getClass().getField("template").get(it);
                    if (t == null) continue;
                    b.append(' ').append(t.getClass().getField("id").get(t)).append('x').append(it.getClass().getField("quantity").get(it));
                }
                System.out.println(b);
                break;
            }
            case "peek": { // peek|slot|expr[;expr...]: me.field, pet.field or a.b.Class#field (static), printed as [driver] peek expr=value
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Class<?> ch = cl.loadClass("nro.model.Char");
                StringBuilder b = new StringBuilder("[driver] peek");
                for (String e : s[2].split(";")) {
                    Object v;
                    try {
                        if (e.startsWith("me.")) {
                            Object me = ch.getMethod("myCharz").invoke(null);
                            v = me.getClass().getField(e.substring(3)).get(me);
                        } else if (e.startsWith("pet.")) {
                            Object pet = ch.getMethod("myPetz").invoke(null);
                            v = pet == null ? null : pet.getClass().getField(e.substring(4)).get(pet);
                        } else {
                            String[] cf = e.split("#");
                            v = cf[1].endsWith("()") ? cl.loadClass(cf[0]).getMethod(cf[1].substring(0, cf[1].length() - 2)).invoke(null)
                                : cl.loadClass(cf[0]).getField(cf[1]).get(null);
                        }
                        if (v != null && v.getClass().isArray()) {
                            StringBuilder a2 = new StringBuilder();
                            for (int i = 0; i < java.lang.reflect.Array.getLength(v); i++) a2.append(i > 0 ? "," : "").append(java.lang.reflect.Array.get(v, i));
                            v = "[" + a2 + "]";
                        }
                    } catch (ReflectiveOperationException ex) {
                        v = "?" + ex;
                    }
                    b.append(' ').append(e).append('=').append(v);
                }
                System.out.println(b);
                break;
            }
            case "mobs": { // mobs|slot: every mob of the map as "[driver] mob id tpl T at x,y first xf,yf status S hp H"
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                java.util.Vector<?> mobs = (java.util.Vector<?>) cl.loadClass("nro.screen.GameScr").getField("vMob").get(null);
                for (Object m : new java.util.ArrayList<Object>(mobs)) {
                    Class<?> c = m.getClass();
                    System.out.println("[driver] mob " + c.getField("mobId").get(m) + " tpl " + c.getField("templateId").get(m) + " at "
                        + c.getField("x").get(m) + "," + c.getField("y").get(m) + " first " + c.getField("xFirst").get(m) + ","
                        + c.getField("yFirst").get(m) + " status " + c.getField("status").get(m) + " hp " + c.getField("hp").get(m));
                }
                break;
            }
            case "focusmob": { // focusmob|slot: select the nearest live mob, as the player taps it
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object me = cl.loadClass("nro.model.Char").getMethod("myCharz").invoke(null);
                int cx = (Integer) me.getClass().getField("cx").get(me);
                java.util.Vector<?> mobs = (java.util.Vector<?>) cl.loadClass("nro.screen.GameScr").getField("vMob").get(null);
                Object best = null;
                int bestD = Integer.MAX_VALUE;
                for (Object m : new java.util.ArrayList<Object>(mobs)) {
                    Class<?> c = m.getClass();
                    int st = ((Number) c.getField("status").get(m)).intValue();
                    long hp = ((Number) c.getField("hp").get(m)).longValue();
                    int d = Math.abs(((Number) c.getField("x").get(m)).intValue() - cx);
                    if (st != 0 && st != 1 && hp > 0 && d < bestD) { best = m; bestD = d; }
                }
                if (best != null) me.getClass().getField("mobFocus").set(me, best);
                System.out.println("[driver] focusmob " + (best == null ? "none" : best.getClass().getField("mobId").get(best) + " hp " + best.getClass().getField("hp").get(best)));
                break;
            }
            case "tap": { // tap|slot|templateId: the player's tap on that skill (GameScr.doPlayerSelectSkill: Đóng băng skill applies)
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object me = cl.loadClass("nro.model.Char").getMethod("myCharz").invoke(null);
                Object pick = null;
                for (Object sk : (java.util.Vector<?>) me.getClass().getField("vSkill").get(me)) {
                    Object t = sk.getClass().getField("template").get(sk);
                    if (String.valueOf(t.getClass().getField("id").get(t)).equals(s[2])) pick = sk;
                }
                if (pick == null) fail("tap: no skill " + s[2]);
                Object gs = cl.loadClass("nro.screen.GameScr").getMethod("gI").invoke(null);
                java.lang.reflect.Method m = gs.getClass().getDeclaredMethod("doPlayerSelectSkill", pick.getClass());
                m.setAccessible(true);
                m.invoke(gs, pick);
                System.out.println("[driver] tap " + s[2]);
                break;
            }
            case "chatcmd": { // chatcmd|slot|text: the player's chat send (GameScr.onChatFromMe), where DP's chat commands are taken
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object taken = cl.loadClass("nro.hook.control.ChatCommands").getMethod("handle", String.class).invoke(null, s[2]);
                System.out.println("[driver] chatcmd " + s[2] + " -> " + taken);
                break;
            }
            case "gamekey": { // gamekey|slot|char: a key of the game window (UiKeys.latch, then the game thread runs it)
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object taken = cl.loadClass("nro.hook.ui.UiKeys").getMethod("latch", int.class).invoke(null, (int) s[2].charAt(0));
                System.out.println("[driver] gamekey " + s[2] + " -> " + taken);
                break;
            }
            case "gameedit": { // gameedit|slot|key|value: a setting changed in game (hook.control.ModEdits.edit, as the mod menu does)
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object r = cl.loadClass("nro.hook.control.ModEdits").getMethod("edit", String.class, String.class)
                    .invoke(null, s[2], s.length > 3 ? s[3] : "");
                System.out.println("[driver] gameedit " + s[2] + "=" + (s.length > 3 ? s[3] : "") + " -> " + r);
                break;
            }
            case "setflag": { // setflag|slot|n: the flag panel's own request (Service.getFlag(1, n)); 0 takes the flag down
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object svc = cl.loadClass("nro.net.Service").getMethod("gI").invoke(null);
                svc.getClass().getMethod("getFlag", byte.class, byte.class).invoke(svc, (byte) 1, Byte.parseByte(s[2]));
                System.out.println("[driver] setflag " + s[1] + " " + s[2]);
                break;
            }
            case "focuschar": { // focuschar|slot|otherSlot: select the other slot's character in this slot's map, as a tap
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object other = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[2]));
                ClassLoader ocl = (ClassLoader) other.getClass().getField("loader").get(other);
                Object them = ocl.loadClass("nro.model.Char").getMethod("myCharz").invoke(null);
                int id = ((Number) them.getClass().getField("charID").get(them)).intValue();
                Object me = cl.loadClass("nro.model.Char").getMethod("myCharz").invoke(null);
                Object pick = null;
                for (Object c : new java.util.ArrayList<Object>((java.util.Vector<?>) cl.loadClass("nro.screen.GameScr").getField("vCharInMap").get(null))) {
                    if (((Number) c.getClass().getField("charID").get(c)).intValue() == id) pick = c;
                }
                if (pick != null) me.getClass().getField("charFocus").set(me, pick);
                System.out.println("[driver] focuschar " + (pick != null ? "ok" : "not in map"));
                break;
            }
            case "dropstock": { // dropstock|slot|templateId: the bag's stock "Vứt" (Panel action 2003: useItem 1, bag, index)
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object me = cl.loadClass("nro.model.Char").getMethod("myCharz").invoke(null);
                Object[] bag = (Object[]) me.getClass().getField("arrItemBag").get(me);
                int idx = -1;
                for (int i = 0; i < bag.length; i++) {
                    if (bag[i] == null) continue;
                    Object t = bag[i].getClass().getField("template").get(bag[i]);
                    if (t != null && String.valueOf(t.getClass().getField("id").get(t)).equals(s[2])) idx = i;
                }
                Object svc = cl.loadClass("nro.net.Service").getMethod("gI").invoke(null);
                svc.getClass().getMethod("useItem", byte.class, byte.class, byte.class, short.class).invoke(svc, (byte) 1, (byte) 1, (byte) idx, (short) -1);
                System.out.println("[driver] dropstock index " + idx);
                break;
            }
            case "watchpeek": { // watchpeek|slot|expr|sec: like peek, every 100 ms for sec seconds, printed when the value changes
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Class<?> ch = cl.loadClass("nro.model.Char");
                String last = null;
                long end = System.currentTimeMillis() + Long.parseLong(s[3]) * 1000;
                while (System.currentTimeMillis() < end) {
                    Object v;
                    String e = s[2];
                    if (e.startsWith("me.")) { Object me = ch.getMethod("myCharz").invoke(null); v = me.getClass().getField(e.substring(3)).get(me); }
                    else if (e.startsWith("pet.")) { Object pet = ch.getMethod("myPetz").invoke(null); v = pet.getClass().getField(e.substring(4)).get(pet); }
                    else { String[] cf = e.split("#"); v = cl.loadClass(cf[0]).getField(cf[1]).get(null); }
                    String now = String.valueOf(v);
                    if (!now.equals(last)) { System.out.println("[driver] peek " + e + "=" + now); last = now; }
                    Thread.sleep(100);
                }
                break;
            }
            case "files": { // files|text: files under the run's home whose path contains text (the manager's stores)
                java.nio.file.Path home = java.nio.file.Paths.get(System.getProperty("user.home"), ".microemulator", "manager");
                try (java.util.stream.Stream<java.nio.file.Path> st = java.nio.file.Files.walk(home)) {
                    st.filter(p -> p.toString().toLowerCase().contains(s[1].toLowerCase()))
                        .forEach(p -> System.out.println("[driver] file " + home.relativize(p) + " " + p.toFile().length()));
                }
                break;
            }
            case "npcmenu": { // npcmenu|slot|npcTemplateId: walk to the NPC, open its menu as a tap does, print the options
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object me = cl.loadClass("nro.model.Char").getMethod("myCharz").invoke(null);
                Object npc = null;
                for (int wait = 0; wait < 50 && npc == null; wait++) { // the map's NPCs come with its info
                    for (Object n : new java.util.ArrayList<Object>((java.util.Vector<?>) cl.loadClass("nro.screen.GameScr").getField("vNpc").get(null))) {
                        Object t = n.getClass().getField("template").get(n);
                        if (t != null && String.valueOf(t.getClass().getField("npcTemplateId").get(t)).equals(s[2])) npc = n;
                    }
                    if (npc == null) Thread.sleep(200);
                }
                if (npc == null) { System.out.println("[driver] npcmenu no npc " + s[2] + " here"); break; }
                int nx = ((Number) npc.getClass().getField("cx").get(npc)).intValue(), ny = ((Number) npc.getClass().getField("cy").get(npc)).intValue();
                Class<?> mp = cl.loadClass("nro.map.MovePoint");
                for (int i = 0; i < 100 && Math.abs(((Number) me.getClass().getField("cx").get(me)).intValue() - nx) >= 40; i++) {
                    if (me.getClass().getField("currentMovePoint").get(me) == null)
                        me.getClass().getField("currentMovePoint").set(me, mp.getConstructor(int.class, int.class).newInstance(nx - 25, ny));
                    Thread.sleep(200);
                }
                me.getClass().getField("npcFocus").set(me, npc);
                Object svc = cl.loadClass("nro.net.Service").getMethod("gI").invoke(null);
                Object menuObj = cl.loadClass("nro.GameCanvas").getField("menu").get(null);
                for (int tries = 0; tries < 3; tries++) {
                    svc.getClass().getMethod("openMenu", int.class).invoke(svc, Integer.parseInt(s[2]));
                    for (int i = 0; i < 30 && !(Boolean) menuObj.getClass().getField("showMenu").get(menuObj); i++) Thread.sleep(200);
                    if ((Boolean) menuObj.getClass().getField("showMenu").get(menuObj)) break;
                }
                printMenu(cl);
                break;
            }
            case "menupick": { // menupick|slot|text: the menu option whose caption contains text, as a tap
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object menu = cl.loadClass("nro.GameCanvas").getField("menu").get(null);
                java.util.Vector<?> items = (java.util.Vector<?>) menu.getClass().getField("menuItems").get(menu);
                boolean done = false;
                for (int i = 0; items != null && i < items.size() && !done; i++) {
                    Object c = items.elementAt(i);
                    String cap = String.valueOf(c.getClass().getField("caption").get(c)).replace('\n', ' ');
                    if (cap.toLowerCase().contains(s[2].toLowerCase())) {
                        menu.getClass().getField("menuSelectedItem").set(menu, i);
                        c.getClass().getMethod("performAction").invoke(c);
                        System.out.println("[driver] menupick " + cap);
                        done = true;
                    }
                }
                if (!done) System.out.println("[driver] menupick none: " + s[2]);
                Thread.sleep(2500);
                printMenu(cl);
                break;
            }
            case "shopdump": { // shopdump|slot[|templateId]: (and that item's prices) the open shop's tabs and their item template ids
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object me = cl.loadClass("nro.model.Char").getMethod("myCharz").invoke(null);
                Object panel = cl.loadClass("nro.GameCanvas").getField("panel").get(null);
                String[][] tabs = (String[][]) panel.getClass().getField("shopTabName").get(panel);
                Object[][] shop = (Object[][]) me.getClass().getField("arrItemShop").get(me);
                for (int t = 0; shop != null && t < shop.length; t++) {
                    StringBuilder b = new StringBuilder("[driver] shop tab " + t + " " + (tabs != null && tabs[t] != null ? String.join(" ", tabs[t]) : "") + ":");
                    for (Object it : shop[t]) {
                        if (it == null) continue;
                        Object tt = it.getClass().getField("template").get(it);
                        b.append(' ').append(tt == null ? "?" : tt.getClass().getField("id").get(tt));
                        if (s.length > 2 && tt != null && String.valueOf(tt.getClass().getField("id").get(tt)).equals(s[2]))
                            System.out.println("[driver] shop price " + s[2] + " buyGold=" + it.getClass().getField("buyGold").get(it)
                                + " buyCoin=" + it.getClass().getField("buyCoin").get(it) + " buyGoldLock=" + it.getClass().getField("buyGoldLock").get(it)
                                + " buyCoinLock=" + it.getClass().getField("buyCoinLock").get(it) + " buySpec=" + it.getClass().getField("buySpec").get(it));
                    }
                    System.out.println(b);
                }
                break;
            }
            case "buy": { // buy|slot|type|templateId: the shop's own buy request (Panel 3000 type 0, 3001 type 1)
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object svc = cl.loadClass("nro.net.Service").getMethod("gI").invoke(null);
                svc.getClass().getMethod("buyItem", byte.class, int.class, int.class).invoke(svc, Byte.parseByte(s[2]), Integer.parseInt(s[3]), 0);
                System.out.println("[driver] buy " + s[2] + " " + s[3]);
                Thread.sleep(2000);
                break;
            }
            case "npcs": { // npcs|slot: the NPC template ids of this map
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                StringBuilder b = new StringBuilder("[driver] npcs map " + cl.loadClass("nro.map.TileMap").getField("mapID").get(null) + ":");
                for (Object n : new java.util.ArrayList<Object>((java.util.Vector<?>) cl.loadClass("nro.screen.GameScr").getField("vNpc").get(null))) {
                    Object t = n.getClass().getField("template").get(n);
                    if (t != null) b.append(' ').append(t.getClass().getField("npcTemplateId").get(t));
                }
                System.out.println(b);
                break;
            }
            case "input": { // input|slot|value: the server's input box (e.g. how many to buy) filled and OK'd as a player does
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Class<?> ci = cl.loadClass("nro.screen.ClientInput");
                Object in = null;
                for (int i = 0; i < 20 && (in = ci.getField("instance").get(null)) == null; i++) Thread.sleep(250);
                if (in == null) { System.out.println("[driver] input none open"); break; }
                Object[] tf = (Object[]) ci.getField("tf").get(in);
                for (Object t : tf) t.getClass().getMethod("setText", String.class).invoke(t, s[2]);
                Object chat = ci.getField("chatTField").get(in);
                if (chat != null) { Object tc = chat.getClass().getField("tfChat").get(chat); if (tc != null) tc.getClass().getMethod("setText", String.class).invoke(tc, s[2]); }
                System.out.println("[driver] input " + ci.getField("title").get(in) + " = " + s[2]);
                ci.getMethod("perform", int.class, Object.class).invoke(in, 2, null);
                Thread.sleep(2000);
                break;
            }
            case "boxfill": { // boxfill|slot|free: with the chest open, its stacks into the bag (the panel's "Lấy"), worth-keeping ones first, until the bag has that many free slots
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object me = cl.loadClass("nro.model.Char").getMethod("myCharz").invoke(null);
                Class<?> itemC = cl.loadClass("nro.model.Item");
                java.lang.reflect.Method empty = itemC.getMethod("getEmptyBagSlotCount");
                java.lang.reflect.Method valuable = cl.loadClass("nro.hook.item.ItemGuard").getMethod("isValuable", itemC);
                Object svc = cl.loadClass("nro.net.Service").getMethod("gI").invoke(null);
                java.lang.reflect.Method get = svc.getClass().getMethod("getItem", byte.class, byte.class);
                int want = Integer.parseInt(s[2]);
                Object panel = cl.loadClass("nro.GameCanvas").getField("panel").get(null);
                for (int k = 0; k < 40 && !(panel != null && (Boolean) panel.getClass().getField("isShow").get(panel)
                    && ((Number) panel.getClass().getField("type").get(panel)).intValue() == 2); k++) Thread.sleep(150);
                if (panel == null || !(Boolean) panel.getClass().getField("isShow").get(panel) || ((Number) panel.getClass().getField("type").get(panel)).intValue() != 2) {
                    System.out.println("[driver] boxfill chest not open"); // never ask the server for chest items without it (a run was dropped)
                    break;
                }
                boolean stuck = false;
                for (int pass = 0; pass < 2 && !stuck; pass++) { // valuable first, then any
                    Object[] box = (Object[]) me.getClass().getField("arrItemBox").get(me);
                    for (int i = 0; box != null && i < box.length && (Integer) empty.invoke(null) > want; i++) {
                        Object it = box[i];
                        if (it == null || (pass == 0) != (Boolean) valuable.invoke(null, it)) continue;
                        Object tt = itemC.getField("template").get(it);
                        java.lang.reflect.Field boxF = me.getClass().getField("arrItemBox");
                        Object before = ((Object[]) boxF.get(me))[i];
                        get.invoke(svc, (byte) 0, (byte) i); // Panel.BOX_BAG
                        for (int k = 0; k < 20 && ((Object[]) boxF.get(me))[i] == before; k++) Thread.sleep(150);
                        if (((Object[]) boxF.get(me))[i] == before) { stuck = true; System.out.println("[driver] boxfill no change, stop"); break; }
                        System.out.println("[driver] boxfill " + (tt == null ? "?" : tt.getClass().getField("id").get(tt)) + (pass == 0 ? " valuable" : "") + " free " + empty.invoke(null));
                        Thread.sleep(700);
                    }
                }
                int worth = 0;
                Object[] bag = (Object[]) me.getClass().getField("arrItemBag").get(me);
                for (int i = 0; bag != null && i < bag.length; i++) if (bag[i] != null && (Boolean) valuable.invoke(null, bag[i])) worth++;
                System.out.println("[driver] boxfill done free " + empty.invoke(null) + " bag valuable " + worth);
                break;
            }
            case "waypoints": { // waypoints|slot: this map's exits (box, name) and where we stand
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Class<?> tm = cl.loadClass("nro.map.TileMap");
                Object me = cl.loadClass("nro.model.Char").getMethod("myCharz").invoke(null);
                StringBuilder b = new StringBuilder("[driver] waypoints map " + tm.getField("mapID").get(null) + " size " + tm.getField("pxw").get(null) + "x" + tm.getField("pxh").get(null)
                    + " me " + me.getClass().getField("cx").get(me) + "," + me.getClass().getField("cy").get(me) + ":");
                for (Object wp : (java.util.Vector<?>) tm.getField("vGo").get(null)) {
                    Object pop = wp.getClass().getField("popup").get(wp);
                    String name = "";
                    if (pop != null) for (String x : (String[]) pop.getClass().getField("says").get(pop)) name += x + " ";
                    b.append(" [").append(wp.getClass().getField("minX").get(wp)).append('-').append(wp.getClass().getField("maxX").get(wp)).append(',')
                        .append(wp.getClass().getField("minY").get(wp)).append('-').append(wp.getClass().getField("maxY").get(wp)).append(' ').append(name.trim())
                        .append(" enter=").append(wp.getClass().getField("isEnter").get(wp)).append(']');
                }
                System.out.println(b);
                break;
            }
            case "tdltoff": { // tdltoff|slot: TDLT on (stock auto-play allowed) -> the bag's 521 used once by hand, which switches it off
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                java.lang.reflect.Field on = cl.loadClass("nro.screen.GameScr").getField("canAutoPlay");
                if (!on.getBoolean(null)) { System.out.println("[driver] tdltoff already off"); break; }
                int idx = (Integer) cl.loadClass("nro.model.Item").getMethod("findBagIndexByTemplateId", short.class).invoke(null, (short) 521);
                if (idx < 0) { System.out.println("[driver] tdltoff no 521"); break; }
                Object svc = cl.loadClass("nro.net.Service").getMethod("gI").invoke(null);
                svc.getClass().getMethod("useItem", byte.class, byte.class, byte.class, short.class).invoke(svc, (byte) 0, (byte) 1, (byte) idx, (short) -1);
                for (int k = 0; k < 30 && on.getBoolean(null); k++) Thread.sleep(200);
                System.out.println("[driver] tdltoff " + (on.getBoolean(null) ? "still on" : "off"));
                break;
            }
            case "waitmap": { // waitmap|slot|mapId|seconds: until the character stands in that map
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                java.lang.reflect.Field f = cl.loadClass("nro.map.TileMap").getField("mapID");
                long end = System.currentTimeMillis() + Integer.parseInt(s[3]) * 1000L;
                while (System.currentTimeMillis() < end && f.getInt(null) != Integer.parseInt(s[2])) Thread.sleep(500);
                Thread.sleep(2000); // the map's NPCs and mobs come right after
                System.out.println("[driver] waitmap " + s[2] + " " + (f.getInt(null) == Integer.parseInt(s[2]) ? "ok" : "timeout at " + f.getInt(null)));
                break;
            }
            case "printmenu": { // printmenu|slot: the menu open now
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                printMenu((ClassLoader) entry.getClass().getField("loader").get(entry));
                break;
            }
            case "skill": { // skill|slot|templateId: the skill bar's tap on a skill used alone (GameScr.doUseSkillNotFocus), e.g. 14 Tự phát nổ
                Object reg = field(field(w, "slots"), "registry");
                Object entry = reg.getClass().getMethod("get", int.class).invoke(reg, Integer.parseInt(s[1]));
                ClassLoader cl = (ClassLoader) entry.getClass().getField("loader").get(entry);
                Object me = cl.loadClass("nro.model.Char").getMethod("myCharz").invoke(null);
                java.util.Vector<?> skills = (java.util.Vector<?>) me.getClass().getField("vSkill").get(me);
                Object pick = null;
                for (Object sk : skills) {
                    Object t = sk.getClass().getField("template").get(sk);
                    if (String.valueOf(t.getClass().getField("id").get(t)).equals(s[2])) pick = sk;
                }
                if (pick == null) fail("skill: no skill " + s[2]);
                Object gs = cl.loadClass("nro.screen.GameScr").getMethod("gI").invoke(null);
                Class<?> tm = cl.loadClass("nro.map.TileMap");
                Object[] sks = (Object[]) cl.loadClass("nro.screen.GameScr").getField("sks").get(null);
                int sid = ((Number) pick.getClass().getField("skillId").get(pick)).intValue();
                System.out.println("[driver] skill gates: stone " + me.getClass().getField("stone").get(me) + ", dart "
                    + me.getClass().getField("dart").get(me) + ", sleep " + me.getClass().getField("sleepEff").get(me) + ", blind "
                    + me.getClass().getField("blindEff").get(me) + ", map " + tm.getField("mapID").get(null) + ", offline "
                    + tm.getMethod("isOfflineMap").invoke(null) + ", sks[" + sid + "] " + (sid < sks.length ? sks[sid] : "out"));
                // the skill bar's tap on a skill used alone (GameScr.doUseSkill with this skill already selected)
                gs.getClass().getMethod("doUseSkillNotFocus", pick.getClass()).invoke(gs, pick);
                Thread.sleep(200);
                Object my = me.getClass().getField("myskill").get(me);
                Object myT = my == null ? null : my.getClass().getField("template").get(my);
                System.out.println("[driver] skill " + s[2] + " tapped: point " + pick.getClass().getField("point").get(pick)
                    + ", manaUse " + pick.getClass().getField("manaUse").get(pick) + ", KI " + me.getClass().getField("cMP").get(me)
                    + "/" + me.getClass().getField("cMPFull").get(me) + ", now " + (myT == null ? "-" : myT.getClass().getField("id").get(myT))
                    + ", status " + me.getClass().getField("statusMe").get(me) + ", cd " + pick.getClass().getField("coolDown").get(pick)
                    + ", since " + (System.currentTimeMillis() - ((Number) pick.getClass().getField("lastTimeUseThisSkill").get(pick)).longValue()));
                for (int i = 0; i < 6; i++) {
                    Thread.sleep(2000);
                    System.out.println("[driver] skill +" + (i + 1) * 2 + " s: charge " + me.getClass().getField("isStandAndCharge").get(me)
                        + ", status " + me.getClass().getField("statusMe").get(me) + ", HP " + me.getClass().getField("cHP").get(me));
                }
                break;
            }
            case "stash": {
                Object slots = field(w, "slots");
                java.util.List<?> accs = (java.util.List<?>) field(w, "accounts");
                String id = null;
                for (Object acc : accs) if (s[1].equals(acc.getClass().getField("label").get(acc))) id = (String) acc.getClass().getField("id").get(acc);
                slots.getClass().getMethod("stash", java.util.Collection.class, String.class).invoke(slots, java.util.Collections.singletonList(id), s[2]);
                break;
            }
            case "bench": bench(w, Integer.parseInt(s[1]), Integer.parseInt(s[2])); break;
            case "waitgame": {
                java.util.List<?> accs = (java.util.List<?>) field(w, "accounts");
                String id = null;
                for (Object acc : accs) if (s[1].equals(acc.getClass().getField("label").get(acc))) id = (String) acc.getClass().getField("id").get(acc);
                long end = System.currentTimeMillis() + Long.parseLong(s[2]) * 1000L;
                while (true) {
                    Object se = ((java.util.Map<?, ?>) field(w, "sessions")).get(id);
                    String st = se == null ? "" : String.valueOf(se.getClass().getField("state").get(se));
                    if (st.equals("IN_GAME")) { System.out.println("[driver] in game"); break; }
                    if (System.currentTimeMillis() > end) {
                        System.out.println("[driver] not in game after " + s[2] + " s (" + st + "), stopping");
                        try { dismissLingering(); select(w, s[1]); click(w, "Thoát", false); okDialog("Thoát"); Thread.sleep(5000); } finally { System.exit(3); }
                    }
                    Thread.sleep(2000);
                }
                break;
            }
            default: throw new IllegalArgumentException(s[0]);
        }
        Thread.sleep(400);
    }

    static final String[] BENCH = {"sec", "fps", "zone", "zoneChanges", "players", "mobs", "ground", "powerGain",
        "tnGain", "pos", "npcs", "others", "task", "gate", "stash", "capsuleBag", "hp", "deaths", "capsules", "capsuleGain", "detector", "tdlt", "beans",
        "pick.sent", "pick.got", "pkt.54", "pkt.-7", "pkt.21", "pkt.-20", "pkt.-15", "combat.variant", "trip",
        "net.err", "net.drift"};
    static final String[] FARM = {"state", "kills", "kph", "picks", "drops", "dmg", "dmgTotal", "landed", "wasted", "wastedLow", "wastedContested", "expOrphan", "tags", "lastHits", "capDrops", "castMs", "rttMs", "reactMs", "idle", "hops", "hop", "respawnMs", "fires", "clicks", "resets", "cdsync",
        "t.RESPAWN_WAIT", "t.TRAVEL", "t.ATTACK_READY", "t.COOLDOWN_WAIT", "t.PICK", "t.ZONE_HOP", "t.PREEMPTED", "t.STALL", "t.RECOVER"};
    /** The event hunter's (SlotInfo.event, EventHunter.report): kills per creature ("Zombie:3"), last hits, picks. */
    static final String[] EVENT = {"state", "kills", "found", "zones", "lastHits", "drops", "ownSeen", "finalShare", "respawn"};
    static boolean benchHeader;

    /** Prints one CSV row per in-game slot every period seconds, for seconds. */
    static void bench(JFrame w, int seconds, int period) throws Exception {
        if (!benchHeader) {
            benchHeader = true;
            System.out.println("[bench] time,slot,mapId," + String.join(",", BENCH) + ",farm." + String.join(",farm.", FARM)
                + ",tdltOnStock,buffs,gems,stamina,hook.pending,hook.seq,hook.error,hook.modResult,event." + String.join(",event.", EVENT));
        }
        long end = System.currentTimeMillis() + seconds * 1000L;
        while (System.currentTimeMillis() < end) {
            for (Object si : (java.util.List<?>) field(w, "slotInfos")) {
                java.util.Map<?, ?> b = (java.util.Map<?, ?>) si.getClass().getField("bench").get(si);
                if (b.isEmpty()) continue;
                java.util.Map<?, ?> f = (java.util.Map<?, ?>) si.getClass().getField("farm").get(si);
                StringBuilder row = new StringBuilder("[bench] ").append(new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date()))
                    .append(',').append(si.getClass().getField("slotId").get(si)).append(',').append(si.getClass().getField("mapId").get(si));
                for (String k : BENCH) row.append(',').append(String.valueOf(b.get(k)).replace(',', ';'));
                for (String k : FARM) row.append(',').append(String.valueOf(f.get(k)).replace(',', ';'));
                row.append(',').append(si.getClass().getField("tdlt").get(si));
                row.append(',').append(String.valueOf(si.getClass().getField("buff").get(si)).replace(',', ';'));
                row.append(',').append(si.getClass().getField("gems").get(si));
                row.append(',').append(si.getClass().getField("stamina").get(si));
                for (String k : new String[] {"pending", "seq", "error", "modResult"})
                    row.append(',').append(String.valueOf(si.getClass().getField(k).get(si)).replace(',', ';'));
                java.util.Map<?, ?> ev = (java.util.Map<?, ?>) si.getClass().getField("event").get(si);
                for (String k : EVENT) row.append(',').append(String.valueOf(ev.get(k)).replace(',', ';'));
                System.out.println(row);
            }
            Thread.sleep(period * 1000L);
        }
    }

    /** Prints the open NPC menu's options, or the chat popup's text (an NPC that talks first). */
    static void printMenu(ClassLoader cl) throws Exception {
        Object menu = cl.loadClass("nro.GameCanvas").getField("menu").get(null);
        java.util.Vector<?> items = (java.util.Vector<?>) menu.getClass().getField("menuItems").get(menu);
        boolean shown = (Boolean) menu.getClass().getField("showMenu").get(menu);
        StringBuilder b = new StringBuilder("[driver] menu " + (shown ? "shown" : "hidden") + ":");
        for (int i = 0; items != null && i < items.size(); i++) {
            Object c = items.elementAt(i);
            b.append(" | ").append(String.valueOf(c.getClass().getField("caption").get(c)).replace('\n', ' '));
        }
        System.out.println(b);
    }

    static String taskOf(Object me) {
        try {
            Object t = me.getClass().getField("taskMaint").get(me);
            return t == null ? "-" : String.valueOf(t.getClass().getField("taskId").get(t));
        } catch (ReflectiveOperationException e) {
            return "?";
        }
    }

    static Window find(String titlePrefix) {
        for (Window x : Window.getWindows()) {
            String t = x instanceof JFrame ? ((JFrame) x).getTitle() : x instanceof JDialog ? ((JDialog) x).getTitle() : null;
            if (x.isShowing() && t != null && t.startsWith(titlePrefix)) return x;
        }
        return null;
    }

    static JDialog dialog() throws Exception {
        for (int i = 0; i < 50; i++) {
            for (Window x : Window.getWindows()) {
                if (x instanceof JDialog && x.isShowing()) return (JDialog) x;
            }
            Thread.sleep(100);
        }
        throw new IllegalStateException("no dialog");
    }

    static void click(Container root, String text, boolean exact) throws Exception {
        onEdtLater(() -> {
            AbstractButton b = button(root, text);
            if (b == null) throw new IllegalStateException("no button " + text);
            b.doClick();
        });
        Thread.sleep(300);
    }

    /**
     * Opens "Thêm tài khoản" by the Tài khoản page's "Thêm" (tooltip "Thêm tài khoản (⌘N)"). With no account the window
     * opens the first-run steps (FirstRunWizard) and the empty Tổng quan's "Thêm tài khoản" reopens them instead of the
     * dialog: the steps are closed first (their "Bỏ qua") and that button is never the one pressed.
     */
    static void openAdd(JFrame w) throws Exception {
        Object wizard = field(w, "wizard");
        onEdt(() -> wizard.getClass().getMethod("dismiss").invoke(wizard));
        onEdtLater(() -> {
            AbstractButton b = tip(w, "Thêm tài khoản (");
            if (b == null) throw new IllegalStateException("no button Thêm tài khoản");
            b.doClick();
        });
        Thread.sleep(300);
    }

    static AbstractButton tip(Container c, String prefix) {
        for (Component k : c.getComponents()) {
            String t = k instanceof AbstractButton ? ((AbstractButton) k).getToolTipText() : null;
            if (t != null && t.startsWith(prefix)) return (AbstractButton) k;
            if (k instanceof Container) {
                AbstractButton b = tip((Container) k, prefix);
                if (b != null) return b;
            }
        }
        return null;
    }

    static AbstractButton button(Container c, String text) {
        for (Component k : c.getComponents()) {
            if (k instanceof AbstractButton && (text.equals(((AbstractButton) k).getText())
                || ((AbstractButton) k).getToolTipText() != null && ((AbstractButton) k).getToolTipText().startsWith(text + " ("))) {
                return (AbstractButton) k; // or by tooltip "Thêm tài khoản (⌘N)": the text "Thêm" is also the mod group's
            }
            if (k instanceof Container) {
                AbstractButton b = button((Container) k, text);
                if (b != null) return b;
            }
        }
        return null;
    }

    /** The accounts table (ManagerWindow.table). By field: a hidden column (Tài khoản) changes its column count. */
    static JTable table(Container c) {
        return (JTable) field(c, "table");
    }

    static String labels(Container c) {
        StringBuilder b = new StringBuilder();
        for (Component k : c.getComponents()) {
            if (k instanceof javax.swing.JLabel) b.append(((javax.swing.JLabel) k).getText()).append(' ');
            else if (k instanceof Container) b.append(labels((Container) k));
        }
        return b.toString();
    }

    static String text(Container c) {
        StringBuilder b = new StringBuilder();
        for (Component k : c.getComponents()) {
            if (k instanceof javax.swing.JTextArea) b.append(((javax.swing.JTextArea) k).getText());
            else if (k instanceof Container) b.append(text((Container) k));
        }
        return b.toString();
    }

    static void select(JFrame w, String label) throws Exception {
        onEdt(() -> {
            JTable t = table(w);
            for (int r = 0; r < t.getRowCount(); r++) {
                if (label.equals(t.getModel().getValueAt(t.convertRowIndexToModel(r), 1))) { t.setRowSelectionInterval(r, r); return; }
            }
            throw new IllegalStateException("no row " + label);
        });
    }

    static void fill(String label, String user, String pass, String server) throws Exception {
        JDialog d = dialog();
        onEdt(() -> {
            set(d, "label", label);
            set(d, "username", user);
            ((JPasswordField) field(d, "password")).setText(pass);
            ((JComboBox<?>) field(d, "server")).getEditor().setItem(server);
            button(d.getContentPane(), "Lưu").doClick();
        });
    }

    static void relabel(String label) throws Exception {
        JDialog d = dialog();
        onEdt(() -> { set(d, "label", label); button(d.getContentPane(), "Lưu").doClick(); });
    }

    /**
     * Presses OK on the showing dialog whose title starts with the given text. Any other dialog (a spending
     * confirmation, ConfirmSheet, above all) stops the run: the Driver never confirms what it did not expect.
     */
    static void okDialog(String title) throws Exception {
        JDialog d = dialog();
        if (d.getTitle() == null || !d.getTitle().startsWith(title)) unexpected(d, "expected \"" + title + "\"");
        onEdt(() -> {
            AbstractButton ok = button(d.getContentPane(), "OK");
            if (ok == null) ok = button(d.getContentPane(), "Đồng ý");
            if (ok == null) throw new IllegalStateException("no OK in " + d.getTitle());
            ok.doClick();
        });
    }

    /** Steps that open a dialog of their own and answer it: the lingering dialogs safe to close go first. */
    static final java.util.Set<String> OWN_DIALOG = new java.util.HashSet<>(java.util.Arrays.asList(
        "add", "addfile", "edit", "delete", "logout", "loginall", "assign"));

    /**
     * Closes the showing dialogs an earlier step left open that commit to nothing: the "Đi tới map" picker (closed is
     * its Huỷ: no trip) and a plain JOptionPane message (closed, never OK). A logout once failed on the picker still open.
     * Any other dialog (a confirmation, ConfirmSheet above all) stays open, unanswered, for the step to stop on.
     */
    static void dismissLingering() throws Exception {
        for (int round = 0; round < 5; round++) {
            boolean[] closed = {false};
            onEdt(() -> {
                for (Window x : Window.getWindows()) {
                    if (!(x instanceof JDialog) || !x.isShowing()) continue;
                    JDialog d = (JDialog) x;
                    JOptionPane p = message(d);
                    if ("Đi tới map".equals(d.getTitle()) && d.getClass().getSimpleName().equals("MapPickerDialog")) {
                        System.out.println("[driver] close lingering dialog \"" + d.getTitle() + "\"");
                        d.dispose();
                        closed[0] = true;
                    } else if (p != null) {
                        System.out.println("[driver] close lingering message \"" + d.getTitle() + "\": " + labels(d.getContentPane()));
                        p.setValue(JOptionPane.CLOSED_OPTION); // closed, as its window's x: never an OK a caller could read as yes
                        closed[0] = true;
                    }
                }
            });
            if (!closed[0]) return;
            Thread.sleep(300);
        }
    }

    /** The JOptionPane of a plain message dialog (one OK, no input, not a question), or null. */
    static JOptionPane message(Container c) {
        for (Component k : c.getComponents()) {
            if (k instanceof JOptionPane) {
                JOptionPane p = (JOptionPane) k;
                boolean plain = p.getOptionType() == JOptionPane.DEFAULT_OPTION && p.getOptions() == null && !p.getWantsInput()
                    && p.getMessageType() != JOptionPane.QUESTION_MESSAGE;
                return plain ? p : null;
            }
            if (k instanceof Container) { JOptionPane p = message((Container) k); if (p != null) return p; }
        }
        return null;
    }

    /** Prints the dialog and ends the run with exit code 4, leaving the dialog unanswered. */
    static void unexpected(JDialog d, String why) {
        fail(why + ": dialog \"" + d.getTitle() + "\": " + labels(d.getContentPane()));
    }

    static javax.swing.JTabbedPane tabs(Container c) {
        for (Component k : c.getComponents()) {
            if (k instanceof javax.swing.JTabbedPane) return (javax.swing.JTabbedPane) k;
            if (k instanceof Container) { javax.swing.JTabbedPane t = tabs((Container) k); if (t != null) return t; }
        }
        return null;
    }

    static javax.swing.JList<?> list(Container c) {
        for (Component k : c.getComponents()) {
            if (k instanceof javax.swing.JList) return (javax.swing.JList<?>) k;
            if (k instanceof Container) { javax.swing.JList<?> t = list((Container) k); if (t != null) return t; }
        }
        return null;
    }

    static String str(Object v) {
        if (v instanceof Object[]) { Object[] a = (Object[]) v; return a[0] + (a.length > 3 ? " {" + a[3] + "}" : ""); }
        return String.valueOf(v);
    }

    /**
     * Select the account, open "Gán nhóm…" and pick the group. A poll that refreshes the table between the select and
     * the click can leave nothing chosen: the window then shows "Tích hoặc chọn tài khoản trước." instead of the
     * group list. That message is closed and the whole step tried again (at most 5 times). The step ends only when the
     * account's group really is the one asked for; any other dialog on the way (the ConfirmSheet of a group with a
     * spending key on, above all) or a group name that is not in the list ends the run unanswered (exit 4).
     */
    static void assign(JFrame w, String label, String group, boolean spend) throws Exception {
        String target = null;
        for (Object p : (java.util.List<?>) field(w, "profiles")) {
            if (group.equals(String.valueOf(p))) target = (String) p.getClass().getField("id").get(p);
        }
        if (target == null) fail("assign: no group \"" + group + "\"");
        for (int tries = 0; tries < 5; tries++) {
            select(w, label);
            click(w, "Gán nhóm…", false);
            JDialog d = null;
            for (int i = 0; i < 50 && d == null; i++) {
                for (Window x : Window.getWindows()) {
                    if (x instanceof JDialog && x.isShowing()) d = (JDialog) x;
                }
                if (d == null) Thread.sleep(100);
            }
            if (d == null) throw new IllegalStateException("no dialog");
            JDialog dd = d;
            boolean[] picked = {false};
            onEdt(() -> {
                JComboBox<?> c = combo(dd.getContentPane());
                if (c != null && "Gán nhóm mod".equals(dd.getTitle())) {
                    for (int i = 0; i < c.getItemCount(); i++) {
                        if (String.valueOf(c.getItemAt(i)).equals(group)) { c.setSelectedIndex(i); picked[0] = true; }
                    }
                    if (!picked[0]) { dd.dispose(); return; } // closed: no answer, nothing changes
                } else if (!labels(dd.getContentPane()).contains("Tích hoặc chọn tài khoản trước")) {
                    unexpected(dd, "assign " + group);
                }
                button(dd.getContentPane(), "OK").doClick();
            });
            if (!picked[0]) {
                Thread.sleep(1000);
                continue;
            }
            long end = System.currentTimeMillis() + 5000;
            while (true) {
                for (Window x : Window.getWindows()) {
                    if (x instanceof JDialog && x.isShowing() && spend && labels(((JDialog) x).getContentPane()).contains("Tiêu ngọc / tài nguyên")) {
                        JDialog sheet = (JDialog) x;
                        onEdt(() -> button(sheet.getContentPane(), "OK").doClick());
                        spend = false; // one sheet, once
                        Thread.sleep(300);
                        continue;
                    }
                    if (x instanceof JDialog && x.isShowing()) unexpected((JDialog) x, "assign " + group + " asks to confirm");
                }
                if (target.equals(profileOf(w, label))) return;
                if (System.currentTimeMillis() > end) fail("assign: " + label + " is not in " + group + " after 5 s");
                Thread.sleep(100);
            }
        }
        fail("assign " + group + " failed 5 times");
    }

    static String profileOf(JFrame w, String label) throws Exception {
        for (Object acc : (java.util.List<?>) field(w, "accounts")) {
            if (label.equals(acc.getClass().getField("label").get(acc))) return (String) acc.getClass().getField("profileId").get(acc);
        }
        return null;
    }

    /** Ends the run with exit code 4 and a FAIL line (runbench.sh does not retry it). */
    static void fail(String why) {
        System.out.println("[driver] FAIL " + why);
        System.out.flush();
        Runtime.getRuntime().halt(4);
    }

    static void pickCombo(String text) throws Exception {
        JDialog d = dialog();
        onEdt(() -> {
            JComboBox<?> c = combo(d.getContentPane());
            for (int i = 0; i < c.getItemCount(); i++) if (String.valueOf(c.getItemAt(i)).equals(text)) c.setSelectedIndex(i);
            button(d.getContentPane(), "OK").doClick();
        });
    }

    static JComboBox<?> combo(Container c) {
        for (Component k : c.getComponents()) {
            if (k instanceof JComboBox) return (JComboBox<?>) k;
            if (k instanceof Container) { JComboBox<?> x = combo((Container) k); if (x != null) return x; }
        }
        return null;
    }

    static void set(Object o, String f, String v) { ((JTextField) field(o, f)).setText(v); }

    static Object field(Object o, String name) {
        try {
            Field f = o.getClass().getDeclaredField(name);
            f.setAccessible(true);
            return f.get(o);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    static void shot(Window w, String name) throws Exception {
        BufferedImage[] img = {null};
        onEdt(() -> {
            img[0] = new BufferedImage(w.getWidth(), w.getHeight(), BufferedImage.TYPE_INT_RGB);
            w.paint(img[0].getGraphics());
        });
        ImageIO.write(img[0], "png", new File(shots, name + ".png"));
    }

    interface R { void run() throws Exception; }

    static void onEdt(R r) throws Exception {
        SwingUtilities.invokeAndWait(() -> { try { r.run(); } catch (Exception e) { throw new RuntimeException(e); } });
    }

    static void onEdtLater(R r) {
        SwingUtilities.invokeLater(() -> { try { r.run(); } catch (Exception e) { e.printStackTrace(); } });
    }
}
