package javax.microedition.io.file;

public class IllegalModeException extends RuntimeException {
   public static final long serialVersionUID = 1L;

   public IllegalModeException(String message) {
      super(message);
   }

   public IllegalModeException() {
   }
}
