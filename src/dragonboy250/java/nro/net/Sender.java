package nro.net;

import java.util.Vector;

public final class Sender implements Runnable {
   public Session_ME session;
   public final Vector sendingMessage;

   public static Vector getSendingMessage(Sender sender) {
      return sender.sendingMessage;
   }

   public final void addMessage(Message msg) {
      this.sendingMessage.addElement(msg);
   }

   public Sender(Session_ME sessionMe) {
      this.session = sessionMe;
      this.sendingMessage = new Vector();
   }

   public final void run() {
      while (this.session.connected) {
         try {
            if (this.session.getKeyComplete) {
               while (this.sendingMessage.size() > 0) {
                  Message message = (Message)this.sendingMessage.elementAt(0);
                  this.sendingMessage.removeElementAt(0);
                  Session_ME.accessDoSendMessage(this.session, message);
               }
            }

            try {
               Thread.sleep(10L);
            } catch (Exception exception) {
            }
         } catch (Exception exception1) {
            exception1.printStackTrace();
         }
      }
   }
}
