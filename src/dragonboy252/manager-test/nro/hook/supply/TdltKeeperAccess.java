package nro.hook.supply;

/** Test access to TdltKeeper's package-private counter from other packages. */
public final class TdltKeeperAccess {
   private TdltKeeperAccess() {
   }

   public static void setMisses(int n) {
      TdltKeeper.useMisses = n;
   }

   public static int misses() {
      return TdltKeeper.useMisses;
   }
}
