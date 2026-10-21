package org.microemu.app.util;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import javax.swing.SwingUtilities;
import org.microemu.app.Config;
import org.microemu.log.Logger;

public class SingleInstanceManager {
   public static SingleInstanceManager.ActivationListener activationListener;
   public static ServerSocket serverSocket;
   public static FileChannel fileChannel;
   public static FileLock fileLock;
   public static RandomAccessFile lockRaf;

   public static boolean checkSingleInstance(String[] args) {
      try {
         File file1 = Config.getConfigPath();
         if (file1 != null && !file1.exists()) {
            file1.mkdirs();
         }

         File file2 = new File(file1 != null ? file1 : new File(System.getProperty("java.io.tmpdir")), "microemulator.lock");
         lockRaf = new RandomAccessFile(file2, "rw");
         fileChannel = lockRaf.getChannel();

         try {
            fileLock = fileChannel.tryLock(0L, 1L, false);
         } catch (Throwable throwable3) {
            fileLock = null;
         }

         if (fileLock == null) {
            try {
               lockRaf.seek(1L);
               int j = lockRaf.readInt();
               if (j > 0 && j <= 65535) {
                  notifyExistingInstance(j, args);
               }
            } catch (Throwable throwable2) {
               Logger.error("Cannot notify existing instance", throwable2);
            } finally {
               try {
                  fileChannel.close();
               } catch (Throwable throwable1) {
               }

               try {
                  lockRaf.close();
               } catch (Throwable throwable) {
               }
            }

            return false;
         } else {
            serverSocket = new ServerSocket(0, 5, InetAddress.getByName("127.0.0.1"));
            int i = serverSocket.getLocalPort();
            lockRaf.seek(1L);
            lockRaf.writeInt(i);
            lockRaf.getFD().sync();
            Thread thread = new Thread(new Runnable() {
               @Override
               public void run() {
                  while (SingleInstanceManager.serverSocket != null && !SingleInstanceManager.serverSocket.isClosed()) {
                     try {
                        Socket socket = SingleInstanceManager.serverSocket.accept();
                        SingleInstanceManager.handleClient(socket);
                     } catch (Throwable throwable5) {
                        break;
                     }
                  }
               }
            }, "SingleInstanceListener");
            thread.setDaemon(true);
            thread.start();
            Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
               @Override
               public void run() {
                  SingleInstanceManager.cleanup();
               }
            }, "SingleInstanceCleanup"));
            return true;
         }
      } catch (Throwable throwable4) {
         Logger.error("SingleInstanceManager error: ", throwable4);
         return true;
      }
   }

   public static void setActivationListener(SingleInstanceManager.ActivationListener listener) {
      activationListener = listener;
   }

   public static void cleanup() {
      try {
         if (serverSocket != null && !serverSocket.isClosed()) {
            serverSocket.close();
         }
      } catch (Throwable throwable3) {
      }

      try {
         if (fileLock != null && fileLock.isValid()) {
            fileLock.release();
         }
      } catch (Throwable throwable2) {
      }

      try {
         if (fileChannel != null && fileChannel.isOpen()) {
            fileChannel.close();
         }
      } catch (Throwable throwable1) {
      }

      try {
         if (lockRaf != null) {
            lockRaf.close();
         }
      } catch (Throwable throwable) {
      }
   }

   public static void notifyExistingInstance(int port, String[] args) {
      Socket socket = null;

      try {
         socket = new Socket(InetAddress.getByName("127.0.0.1"), port);
         socket.setSoTimeout(3000);
         DataOutputStream dataoutputstream = new DataOutputStream(socket.getOutputStream());
         dataoutputstream.writeUTF("ACTIVATE");
         dataoutputstream.writeInt(args != null ? args.length : 0);
         if (args != null) {
            for (String s : args) {
               dataoutputstream.writeUTF(s);
            }
         }

         dataoutputstream.flush();
      } catch (Throwable throwable1) {
         Logger.error("Failed to send activation signal", throwable1);
      } finally {
         if (socket != null) {
            try {
               socket.close();
            } catch (Throwable throwable) {
            }
         }
      }
   }

   public static void handleClient(Socket clientSocket) {
      try {
         DataInputStream datainputstream = new DataInputStream(clientSocket.getInputStream());
         String s = datainputstream.readUTF();
         int i = datainputstream.readInt();
         final String[] astring = new String[i];

         for (int j = 0; j < i; j++) {
            astring[j] = datainputstream.readUTF();
         }

         clientSocket.close();
         if ("ACTIVATE".equals(s) && activationListener != null) {
            SwingUtilities.invokeLater(new Runnable() {
               @Override
               public void run() {
                  if (SingleInstanceManager.activationListener != null) {
                     SingleInstanceManager.activationListener.onActivate(astring);
                  }
               }
            });
         }
      } catch (Throwable throwable) {
      }
   }

   public interface ActivationListener {
      void onActivate(String[] args);
   }
}
