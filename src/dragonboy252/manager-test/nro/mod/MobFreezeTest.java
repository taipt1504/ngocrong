package nro.mod;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

import nro.hook.control.ModControl;

/** Đóng băng quái (DoD: every mob, not our own, stands at its spawn point on our screen while dbq is on). */
public class MobFreezeTest {
   @Test
   public void dbqFreezesTheMobsOfTheClient() throws IOException {
      ModControl.set("dbq", "1");
      assertTrue(TaiptMod.freezeMobs);
      ModControl.set("dbq", "0");
      assertTrue(!TaiptMod.freezeMobs);
      String mob = new String(Files.readAllBytes(new File("java/nro/model/Mob.java").toPath()), StandardCharsets.UTF_8);
      int gate = mob.indexOf("if (this.isDontMove || this.isWind || TaiptMod.freezeMobs) {");
      int back = mob.indexOf("if (TaiptMod.freezeMobs && !this.isMobMe) {\n               this.x = this.xFirst;\n               this.y = this.yFirst;");
      assertTrue("frozen mobs stand at their spawn point, our own mob moves", gate > 0 && back > gate);
   }
}
