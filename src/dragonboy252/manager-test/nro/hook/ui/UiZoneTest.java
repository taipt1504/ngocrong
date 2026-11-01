package nro.hook.ui;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/**
 * Đổi khu sent in doFireZone (docs/design/client-ui.md 3.3.2). Panel cannot be built in a plain JUnit run (its
 * constructor loads images), so the send path is checked on the source: same checks, same packets, one send.
 */
public class UiZoneTest {
   @Test
   public void onlyTheMainPanelNoLongerLockedSendsAtTheTap() {
      assertTrue(UiZone.sendsNow(true, 0));
      assertFalse("still locked open: stock hide() does nothing, the send waits for the close", UiZone.sendsNow(true, 3));
      assertFalse("another panel: moveCamera of the main panel would not send it", UiZone.sendsNow(false, 0));
   }

   @Test
   public void aSecondTapWhileThePanelSlidesClosedSendsNothing() throws IOException {
      assertFalse("open, at rest", UiZone.closing(false, 0));
      assertTrue("hide() called", UiZone.closing(true, 0));
      assertTrue("moveCamera aims it off screen", UiZone.closing(false, 172));
      String zone = read("manager/nro/hook/ui/UiZone.java");
      String fire = zone.substring(zone.indexOf("public static void fire(Panel p) {"));
      assertTrue("checked before anything else", fire.indexOf("closing(p.isClose, p.cmtoX)") < fire.indexOf("sendsNow("));
   }

   @Test
   public void theTapSendsWithMoveCamerasChecksThroughService() throws IOException {
      String zone = read("manager/nro/hook/ui/UiZone.java");
      String fire = zone.substring(zone.indexOf("public static void fire(Panel p) {"), zone.indexOf("static boolean sendsNow("));
      int deferred = fire.indexOf("return;", fire.indexOf("sendsNow("));
      int checks = fire.indexOf("me.cHP > 0L && me.statusMe != 14");
      int wait = fire.indexOf("InfoDlg.showWait();");
      int zoneSend = fire.indexOf("Service.gI().requestChangeZone(p.selected);");
      int mapSend = fire.indexOf("Service.gI().requestMapSelect(p.selected);");
      int flag = fire.indexOf("p.isChangeZone = true;", deferred);
      int hide = fire.indexOf("p.hide();");
      int clear = fire.indexOf("p.isChangeZone = false;");
      assertTrue(deferred > 0 && deferred < checks && checks < wait && wait < zoneSend && zoneSend < mapSend);
      assertTrue("hide() sees the flag and closes, then the flag goes", mapSend < flag && flag < hide && hide < clear);
      assertTrue("type 3 zone, type 14 map", fire.contains("p.type == 3") && fire.contains("p.type == 14"));
      assertFalse("never the session itself", fire.contains("session"));

      String panel = read("java/nro/ui/Panel.java");
      String doFire = panel.substring(panel.indexOf("public void doFireZone() {"), panel.indexOf("\n   }\n", panel.indexOf("public void doFireZone() {")));
      assertTrue(doFire.contains("nro.hook.ui.UiZone.fire(this);"));
      assertFalse(doFire.contains("Service."));
      // the deferred path still sends from moveCamera, with the same checks
      String move = panel.substring(panel.indexOf("public void moveCamera() {"));
      assertTrue(move.contains("if (this.isChangeZone) {\n            this.isChangeZone = false;\n            if (Char.myCharz().cHP > 0L && Char.myCharz().statusMe != 14) {"));
      String service = read("java/nro/net/Service.java");
      String send = service.substring(service.indexOf("public final void requestChangeZone(int zoneId)"));
      assertTrue("the zone gap stamp", send.substring(0, send.indexOf("\n   }\n")).contains("ZoneKeeper.sent("));
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }
}
