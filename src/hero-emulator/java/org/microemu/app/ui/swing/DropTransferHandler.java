package org.microemu.app.ui.swing;

import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.StringTokenizer;
import javax.swing.JComponent;
import javax.swing.TransferHandler;
import org.microemu.app.Common;
import org.microemu.app.ui.Message;
import org.microemu.app.util.IOUtils;
import org.microemu.log.Logger;

public class DropTransferHandler extends TransferHandler {
   public static DataFlavor uriListFlavor = new DataFlavor("text/uri-list;class=java.lang.String", (String)null);
   public static boolean debugImport = false;
   public static Class class$java$net$URL;

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   @Override
   public boolean importData(JComponent comp, Transferable t) {
      DataFlavor[] adataflavor = t.getTransferDataFlavors();

      for (int i = 0; i < adataflavor.length; i++) {
         if (DataFlavor.javaFileListFlavor.equals(adataflavor[i])) {
            Logger.debug("importing", adataflavor[i]);

            try {
               List list;
               if ((list = (List)t.getTransferData(DataFlavor.javaFileListFlavor)).get(0) instanceof File) {
                  File file1;
                  if (Common.isMIDletUrlExtension((file1 = (File)list.get(0)).getName())) {
                     Common.openMIDletUrlAsync(IOUtils.getCanonicalFileURL(file1));
                  } else {
                     Message.warn("Unable to open " + file1.getAbsolutePath() + ", Only JAD files are acepted");
                  }
               } else {
                  Logger.debug("Unknown object in list ", list.get(0));
               }
            } catch (UnsupportedFlavorException unsupportedflavorexception) {
               Logger.debug(unsupportedflavorexception);
            } catch (IOException ioexception) {
               Logger.debug(ioexception);
            } catch (Throwable throwable) {
               throw new RuntimeException(throwable);
            }

            return true;
         }

         if (DataFlavor.stringFlavor.equals(adataflavor[i])) {
            Object object;
            try {
               object = t.getTransferData(DataFlavor.stringFlavor);
            } catch (UnsupportedFlavorException unsupportedflavorexception3) {
               continue;
            } catch (IOException ioexception2) {
               continue;
            }

            if (object instanceof String) {
               Logger.debug("importing", adataflavor[i]);
               String s1;
               if (Common.isMIDletUrlExtension(s1 = getPathString((String)object))) {
                  Common.openMIDletUrlAsync(s1);
               } else {
                  Message.warn("Unable to open " + s1 + ", Only JAD files are acepted");
               }

               return true;
            }
         }

         if (uriListFlavor.equals(adataflavor[i])) {
            Object object1;
            try {
               object1 = t.getTransferData(uriListFlavor);
            } catch (UnsupportedFlavorException unsupportedflavorexception2) {
               continue;
            } catch (IOException ioexception1) {
               continue;
            }

            if (object1 instanceof String) {
               Logger.debug("importing", adataflavor[i]);
               String s;
               if (Common.isMIDletUrlExtension(s = getPathString((String)object1))) {
                  Common.openMIDletUrlAsync(s);
               } else {
                  Message.warn("Unable to open " + s + ", Only JAD files are acepted");
               }

               return true;
            }
         }
      }

      for (int j = 0; j < adataflavor.length; j++) {
         try {
            Class oclass;
            if ((oclass = adataflavor[j].getRepresentationClass()) != null
               && (class$java$net$URL == null ? (class$java$net$URL = class$("java.net.URL")) : class$java$net$URL).isAssignableFrom(oclass)) {
               Logger.debug("importing", adataflavor[j]);

               try {
                  String s2;
                  if (Common.isMIDletUrlExtension(s2 = ((URL)t.getTransferData(adataflavor[j])).toExternalForm())) {
                     Common.openMIDletUrlAsync(s2);
                  } else {
                     Message.warn("Unable to open " + s2 + ", Only JAD url are acepted");
                  }
               } catch (UnsupportedFlavorException unsupportedflavorexception1) {
                  Logger.debug(unsupportedflavorexception1);
               } catch (Throwable throwable1) {
                  Logger.debug(throwable1);
               }

               return true;
            }
         } catch (Throwable throwable2) {
            throw new RuntimeException(throwable2);
         }
      }

      return false;
   }

   @Override
   public int getSourceActions(JComponent c) {
      return 1;
   }

   @Override
   public boolean canImport(JComponent comp, DataFlavor[] transferFlavors) {
      for (int i = 0; i < transferFlavors.length; i++) {
         try {
            Class oclass;
            if ((oclass = transferFlavors[i].getRepresentationClass()) != null
               && (class$java$net$URL == null ? (class$java$net$URL = class$("java.net.URL")) : class$java$net$URL).isAssignableFrom(oclass)) {
               return true;
            }
         } catch (Throwable throwable) {
            throw new RuntimeException(throwable);
         }

         if (DataFlavor.javaFileListFlavor.equals(transferFlavors[i])) {
            return true;
         }

         if (DataFlavor.stringFlavor.equals(transferFlavors[i])) {
            return true;
         }

         if (uriListFlavor.equals(transferFlavors[i])) {
            return true;
         }
      }

      return false;
   }

   public static String getPathString(String path) {
      if (path == null) {
         return null;
      }

      StringTokenizer stringtokenizer;
      return (stringtokenizer = new StringTokenizer(path.trim(), "\n\r")).hasMoreTokens() ? stringtokenizer.nextToken() : path;
   }
}
