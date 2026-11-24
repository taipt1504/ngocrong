package nro.hook.control;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** MOD DP 250's chat commands: only exact command lines are taken; a chat line goes out as typed. */
public class ChatCommandsTest {
   @Test
   public void commandsAreRecognised() {
      assertArrayEquals(new String[] {"ts", ""}, ChatCommands.parse("TS"));
      assertArrayEquals(new String[] {"tsi", "12"}, ChatCommands.parse("tsi12"));
      assertArrayEquals(new String[] {"k", "3"}, ChatCommands.parse("k3"));
      assertArrayEquals(new String[] {"gm", "92"}, ChatCommands.parse("gm92"));
      assertArrayEquals(new String[] {"s", "8"}, ChatCommands.parse("s8"));
      assertArrayEquals(new String[] {"goto", "100,576"}, ChatCommands.parse("goto_100_576"));
      assertArrayEquals(new String[] {"fake", "Bé Na"}, ChatCommands.parse("fakeBé Na"));
   }

   @Test
   public void chatLinesGoOut() {
      assertNull(ChatCommands.parse("khu 3 có boss"));
      assertNull(ChatCommands.parse("k"));
      assertNull(ChatCommands.parse("sao sư phụ"));
      assertNull(ChatCommands.parse("tsa nhé"));
      assertNull(ChatCommands.parse("goto_a_b"));
      assertNull(ChatCommands.parse("hello"));
   }

   @Test
   public void theSendPathAsksFirstAndAutoChatNever() throws java.io.IOException {
      String scr = new String(java.nio.file.Files.readAllBytes(new java.io.File("java/nro/screen/GameScr.java").toPath()),
         java.nio.charset.StandardCharsets.UTF_8);
      int ask = scr.indexOf("nro.hook.control.ChatCommands.handle(text)");
      int send = scr.indexOf("Service.gI().chat(text);");
      assertTrue(ask > 0 && send > ask);
      String chat = new String(java.nio.file.Files.readAllBytes(new java.io.File("java/nro/mod/auto/AutoChat.java").toPath()),
         java.nio.charset.StandardCharsets.UTF_8);
      assertTrue(chat.indexOf("ChatCommands") < 0);
   }
}
