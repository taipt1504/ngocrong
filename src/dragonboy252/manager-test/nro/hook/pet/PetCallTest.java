package nro.hook.pet;

import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/** Đánh quái khi đệ gọi (petcall, FEATURES.md X26): a trip or HomeHeal goes first, the call waits for after it. */
public class PetCallTest {
   @Test
   public void theCallWaitsForATripOrHomeHealAndIsNotAnsweredMeanwhile() throws IOException {
      String s = new String(Files.readAllBytes(new File("manager/nro/hook/pet/PetKeeper.java").toPath()),
         StandardCharsets.UTF_8);
      int step = s.indexOf("private static void callStep(");
      int trip = s.indexOf("if (Body.busyAt(Body.TRIP) || Body.busyAt(Body.HOME)) {", step);
      int hit = s.indexOf("hitStep(me, now);", step);
      int answered = s.indexOf("answeredCall = calledAt;", step);
      assertTrue(step > 0 && trip > step);
      assertTrue("before a hit goes on", trip < hit);
      assertTrue("before the call is marked answered", trip < answered);
   }
}
