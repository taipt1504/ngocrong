package nro.hook.ui;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class LoginMaskTest {
   @Test
   public void theNameShownIsTheMaskWhileOn() {
      boolean was = LoginMask.on();
      try {
         LoginMask.set(true);
         assertEquals("taiptdev", LoginMask.shown("player@example.com"));
         assertEquals("no name: nothing to hide", "", LoginMask.shown(""));
         LoginMask.set(false);
         assertEquals("player@example.com", LoginMask.shown("player@example.com"));
      } finally {
         LoginMask.set(was);
      }
   }
}
