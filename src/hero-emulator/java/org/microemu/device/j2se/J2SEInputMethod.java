package org.microemu.device.j2se;

import emu.J2SEInputMethodKeyReleasedDelayTask;
import java.awt.event.KeyEvent;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.Vector;
import javax.microedition.lcdui.Command;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;
import org.microemu.device.InputMethodEvent;
import org.microemu.device.impl.ButtonDetaultDeviceKeyCodes;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.InputMethodImpl;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.impl.ui.CommandManager;
import org.microemu.util.ThreadUtils;

public class J2SEInputMethod extends InputMethodImpl {
   public Timer keyReleasedDelayTimer = ThreadUtils.createTimer("InputKeyReleasedDelayTimer");
   public List repeatModeKeyCodes = new Vector();
   public boolean eventAlreadyConsumed;

   public void clipboardPaste(String str) {
      if (this.inputMethodListener != null
         && this.inputMethodListener.getText() != null
         && this.inputMethodListener.getText().length() + str.length() <= this.maxSize) {
         this.insertText(str);
      }

      this.eventAlreadyConsumed = true;
   }

   public void buttonTyped(J2SEButton button) {
      if (!this.eventAlreadyConsumed) {
      }
   }

   public void buttonPressed(J2SEButton button, char keyChar) throws Throwable {
      int i = keyChar;
      if (button != null && keyChar == 0) {
         i = button.getKeyCode();
      }

      this.eventAlreadyConsumed = false;
      if (DeviceFactory.getDevice().hasRepeatEvents()) {
         if (this.repeatModeKeyCodes.contains(i)) {
            MIDletAccess midletaccess1;
            if ((midletaccess1 = MIDletBridge.getMIDletAccess()) == null) {
               return;
            }

            DisplayAccess displayaccess1;
            if ((displayaccess1 = midletaccess1.getDisplayAccess()) == null) {
               return;
            }

            displayaccess1.keyRepeated(i);
            this.eventAlreadyConsumed = true;
            return;
         }

         this.repeatModeKeyCodes.add(i);
      }

      boolean flag = DeviceFactory.getDevice().getDeviceDisplay().isFullScreenMode();
      Command command;
      if (button instanceof SoftButton && !flag && (command = ((SoftButton)button).getCommand()) != null) {
         MIDletAccess midletaccess;
         DisplayAccess displayaccess;
         if ((midletaccess = MIDletBridge.getMIDletAccess()) != null && (displayaccess = midletaccess.getDisplayAccess()) != null) {
            if (command.equals(CommandManager.CMD_MENU)) {
               CommandManager.getInstance().commandAction(command);
            } else {
               displayaccess.commandAction(command, displayaccess.getCurrent());
            }

            this.eventAlreadyConsumed = true;
         }
      } else if (this.fireInputMethodListener(button, keyChar)) {
         this.eventAlreadyConsumed = true;
      }
   }

   @Override
   public int getGameAction(int keyCode) {
      Iterator iterator = DeviceFactory.getDevice().getButtons().iterator();

      while (iterator.hasNext()) {
         J2SEButton j2sebutton;
         if ((j2sebutton = (J2SEButton)iterator.next()).getKeyCode() == keyCode) {
            return ButtonDetaultDeviceKeyCodes.getGameAction(j2sebutton.getFunctionalName());
         }
      }

      return 0;
   }

   public J2SEButton getButton(KeyEvent ev) throws Throwable {
      J2SEButton j2sebutton;
      if ((j2sebutton = J2SEDeviceButtonsHelper.getButton(ev)) != null) {
         return j2sebutton;
      }

      if (this.getInputMode() != 1) {
         Enumeration enumeration = DeviceFactory.getDevice().getButtons().elements();

         while (enumeration.hasMoreElements()) {
            if ((j2sebutton = (J2SEButton)enumeration.nextElement()).isChar(ev.getKeyChar(), this.getInputMode())) {
               return j2sebutton;
            }
         }
      }

      return null;
   }

   @Override
   public String getKeyName(int keyCode) {
      Iterator iterator = DeviceFactory.getDevice().getButtons().iterator();

      while (iterator.hasNext()) {
         J2SEButton j2sebutton;
         if ((j2sebutton = (J2SEButton)iterator.next()).getKeyCode() == keyCode) {
            return j2sebutton.getName();
         }
      }

      return Character.toString((char)keyCode);
   }

   public void buttonReleased(J2SEButton button, char keyChar) {
      int i = keyChar;
      if (button != null && keyChar == 0) {
         i = button.getKeyCode();
      }

      if (DeviceFactory.getDevice().hasRepeatEvents()) {
         this.repeatModeKeyCodes.remove(Integer.valueOf(i));
         this.keyReleasedDelayTimer.schedule(new J2SEInputMethodKeyReleasedDelayTask(this, i), 50L);
      } else {
         MIDletAccess midletaccess;
         DisplayAccess displayaccess;
         if ((midletaccess = MIDletBridge.getMIDletAccess()) != null && (displayaccess = midletaccess.getDisplayAccess()) != null) {
            displayaccess.keyReleased(i);
            this.eventAlreadyConsumed = false;
         }
      }
   }

   @Override
   public int getKeyCode(int gameAction) throws Throwable {
      return J2SEDeviceButtonsHelper.getButton(ButtonDetaultDeviceKeyCodes.getButtonNameByGameAction(gameAction)).getKeyCode();
   }

   public boolean fireInputMethodListener(J2SEButton button, char keyChar) {
      MIDletAccess midletaccess;
      if ((midletaccess = MIDletBridge.getMIDletAccess()) == null) {
         return false;
      }

      DisplayAccess displayaccess;
      if ((displayaccess = midletaccess.getDisplayAccess()) == null) {
         return false;
      }

      int i = keyChar;
      if (button != null && keyChar == 0) {
         i = button.getKeyCode();
      }

      if (this.inputMethodListener == null) {
         displayaccess.keyPressed(i);
         return true;
      }

      if (button == null) {
         return true;
      }

      ButtonName buttonname;
      if ((buttonname = button.getFunctionalName()) != ButtonName.UP && buttonname != ButtonName.DOWN) {
         int j = this.inputMethodListener.getCaretPosition();
         if (button.isModeChange()) {
            switch (this.inputMethodListener.getConstraints() & 65535) {
               case 0:
               case 1:
               case 4:
                  if (this.getInputMode() == 1) {
                     this.setInputMode(2);
                  } else if (this.getInputMode() == 2) {
                     this.setInputMode(3);
                  } else if (this.getInputMode() == 3) {
                     this.setInputMode(1);
                  }

                  synchronized (this) {
                     if (this.lastButton != null) {
                        j++;
                        this.lastButton = null;
                        this.lastButtonCharIndex = -1;
                     }
                  }

                  InputMethodEvent inputmethodevent2 = new InputMethodEvent(1, j, this.inputMethodListener.getText());
                  this.inputMethodListener.caretPositionChanged(inputmethodevent2);
               case 2:
               case 3:
               default:
                  return true;
            }
         } else if (buttonname == ButtonName.LEFT || buttonname == ButtonName.RIGHT) {
            synchronized (this) {
               if (buttonname == ButtonName.LEFT && j > 0) {
                  j--;
               } else if (buttonname == ButtonName.RIGHT && j < this.inputMethodListener.getText().length()) {
                  j++;
               }

               this.lastButton = null;
               this.lastButtonCharIndex = -1;
            }

            InputMethodEvent inputmethodevent = new InputMethodEvent(1, j, this.inputMethodListener.getText());
            this.inputMethodListener.caretPositionChanged(inputmethodevent);
            return true;
         } else if (buttonname == ButtonName.BACK_SPACE) {
            String s1 = "";
            synchronized (this) {
               if (this.lastButton != null) {
                  j++;
                  this.lastButton = null;
                  this.lastButtonCharIndex = -1;
               }

               if (j > 0) {
                  if (--j > 0) {
                     s1 = s1 + this.inputMethodListener.getText().substring(0, j);
                  }

                  if (j < this.inputMethodListener.getText().length() - 1) {
                     s1 = s1 + this.inputMethodListener.getText().substring(j + 1);
                  }
               }
            }

            if (!validate(s1, this.inputMethodListener.getConstraints())) {
               return true;
            }

            InputMethodEvent inputmethodevent4 = new InputMethodEvent(2, j, s1);
            this.inputMethodListener.inputMethodTextChanged(inputmethodevent4);
            inputmethodevent4 = new InputMethodEvent(1, j, s1);
            this.inputMethodListener.caretPositionChanged(inputmethodevent4);
            return true;
         } else if (buttonname == ButtonName.DELETE) {
            String s = this.inputMethodListener.getText();
            synchronized (this) {
               if (this.lastButton != null) {
                  this.lastButton = null;
                  this.lastButtonCharIndex = -1;
               }

               if (j != this.inputMethodListener.getText().length()) {
                  s = this.inputMethodListener.getText().substring(0, j) + this.inputMethodListener.getText().substring(j + 1);
               }
            }

            if (!validate(s, this.inputMethodListener.getConstraints())) {
               return true;
            }

            InputMethodEvent inputmethodevent3 = new InputMethodEvent(2, j, s);
            this.inputMethodListener.inputMethodTextChanged(inputmethodevent3);
            inputmethodevent3 = new InputMethodEvent(1, j, s);
            this.inputMethodListener.caretPositionChanged(inputmethodevent3);
            return true;
         } else {
            if (this.inputMethodListener.getText().length() < this.maxSize) {
               StringBuffer stringbuffer = new StringBuffer(this.inputMethodListener.getText());
               synchronized (this) {
                  label196: {
                     this.lastButtonCharIndex++;
                     char[] achar = this.filterConstraints(this.filterInputMode(button.getChars(this.getInputMode())));
                     if (keyChar != 0) {
                        stringbuffer.append(keyChar);
                        j++;
                     } else if (achar.length > 0) {
                        if (this.lastButtonCharIndex == achar.length) {
                           if (achar.length == 1) {
                              if (this.lastButton != null) {
                                 j++;
                              }

                              this.lastButton = null;
                           } else {
                              this.lastButtonCharIndex = 0;
                           }
                        }

                        if (this.lastButton != button) {
                           if (this.lastButton != null) {
                              j++;
                           }

                           if (stringbuffer.length() < j) {
                              stringbuffer.append(achar[0]);
                           } else {
                              stringbuffer.insert(j, achar[0]);
                           }

                           this.lastButton = button;
                           this.lastButtonCharIndex = 0;
                        } else {
                           stringbuffer.setCharAt(j, achar[this.lastButtonCharIndex]);
                           this.lastButton = button;
                        }
                        break label196;
                     }

                     this.lastButton = null;
                     this.lastButtonCharIndex = -1;
                  }

                  this.resetKey = false;
                  this.notify();
               }

               if (!validate(stringbuffer.toString(), this.inputMethodListener.getConstraints())) {
                  return false;
               }

               InputMethodEvent inputmethodevent1 = new InputMethodEvent(2, j, stringbuffer.toString());
               this.inputMethodListener.inputMethodTextChanged(inputmethodevent1);
            }

            return false;
         }
      } else {
         displayaccess.keyPressed(button.getKeyCode());
         return true;
      }
   }

   public static boolean setEventAlreadyConsumed(J2SEInputMethod inputMethod, boolean consumed) {
      return inputMethod.eventAlreadyConsumed = false;
   }
}
