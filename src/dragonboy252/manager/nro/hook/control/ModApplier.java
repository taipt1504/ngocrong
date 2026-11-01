package nro.hook.control;

/**
 * Applies the manager's desired-state register (docs/design/control-manager.md 2.4): every key of the latest version,
 * through ModControl.set, on the game thread in game. Every key is set on every new version, unchanged ones too, as the
 * old "mod" command did: several setters start their tries over when the group is applied again (TDLT's failed uses,
 * the pet state, a given-up item timer; FEATURES.md X21-X23), and a key's result can depend on another key (akb needs
 * bossnames), so a diff against ModControl.get would skip work the user asked for. The design's diff (to save the RMS
 * writes of the display keys) waits for the cost probe to show it is needed.
 */
public final class ModApplier {
   private ModApplier() {
   }

   /** @return "key=result;..." with ModControl.set's result per key ("ok", "need:...", "err:...") */
   public static String apply(String[] kv) {
      StringBuffer sb = new StringBuffer();
      for (int i = 0; i + 1 < kv.length; i += 2) {
         String r;
         try {
            r = ModControl.known(kv[i]) ? ModControl.set(kv[i], kv[i + 1]) : "err:unknown key";
         } catch (Throwable t) {
            r = "err:" + t;
         }

         if (sb.length() > 0) {
            sb.append(';');
         }

         sb.append(kv[i]).append('=').append(r);
      }

      return sb.toString();
   }
}
