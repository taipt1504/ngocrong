package javax.microedition.io;

public interface CommConnection extends StreamConnection {
   int setBaudRate(int value);

   int getBaudRate();
}
