package nro.net;

import java.io.IOException;
import nro.GameCanvas;
import nro.TaiptMidlet;
import nro.effect.EffecMn;
import nro.effect.Effect;
import nro.effect.ServerEffect;
import nro.gfx.ImageSource;
import nro.gfx.mGraphics;
import nro.mod.auto.PetFollow;
import nro.model.BachTuoc;
import nro.model.BigBoss;
import nro.model.BigBoss2;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemOption;
import nro.model.ItemTemplates;
import nro.model.ItemTime;
import nro.model.Mabu;
import nro.model.Mob;
import nro.model.NewBoss;
import nro.model.Npc;
import nro.model.PKFlag;
import nro.screen.ClientInput;
import nro.screen.CrackBallScr;
import nro.screen.GameScr;
import nro.screen.Info_RadaScr;
import nro.screen.LoginScr;
import nro.screen.RadarScr;
import nro.screen.RegisterScreen;
import nro.screen.ServerListScreen;
import nro.screen.TransportScr;
import nro.ui.ChatTextField;
import nro.ui.InfoDlg;
import nro.ui.Panel;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.Rms;
import nro.util.mResources;
import nro.util.mSystem;

public class Controller2 {
   public int fireworkTick;
   public int fireworkColor;
   public long fireworkLastTime;
   public long fireworkDelay;
   public boolean fireworkActive;
   public int[] fireworkTrailX;
   public int[] fireworkTrailY;
   public int fireworkY0;
   public int fireworkX0;
   public float fireworkGravity;
   public int fireworkSpeed;
   public int fireworkAngle;
   public int fireworkScreenW;
   public int fireworkScreenH;
   public int fireworkX;
   public int fireworkY;

   public Controller2(int x, int y, int speed, int angle, int color) {
      this.fireworkTick = 0;
      this.fireworkColor = 16711680;
      this.fireworkLastTime = 0L;
      this.fireworkDelay = 150L;
      this.fireworkActive = true;
      this.fireworkTrailX = new int[2];
      this.fireworkTrailY = new int[2];
      this.fireworkY0 = y;
      this.fireworkX0 = x;
      this.fireworkGravity = 1.0F;
      this.fireworkSpeed = speed;
      this.fireworkAngle = angle;
      this.fireworkScreenW = GameCanvas.w;
      this.fireworkScreenH = GameCanvas.h;
      this.fireworkLastTime = System.currentTimeMillis();

      for (int i = 0; i < 2; i++) {
         this.fireworkTrailX[i] = x;
         this.fireworkTrailY[i] = y;
      }

      this.fireworkColor = color;
   }

   public static void readLuckyRound(Message msg) {
      try {
         byte b0;
         if ((b0 = msg.reader().readByte()) == 0) {
            byte b3;
            short[] ashort1 = new short[b3 = msg.reader().readByte()];

            for (byte b4 = 0; b4 < b3; b4++) {
               ashort1[b4] = msg.reader().readShort();
            }

            CrackBallScr.getInstance().SetCrackBallScr(ashort1, msg.reader().readByte(), msg.reader().readInt(), msg.reader().readShort());
            return;
         }

         if (b0 == 1) {
            byte b1;
            short[] ashort = new short[b1 = msg.reader().readByte()];

            for (byte b2 = 0; b2 < b1; b2++) {
               ashort[b2] = msg.reader().readShort();
            }

            CrackBallScr.getInstance().DoneCrackBallScr(ashort);
         }
      } catch (IOException ioexception) {
      }
   }

   public static void readActionBoss(Message msg, int action) {
      try {
         NewBoss newboss;
         if ((newboss = Mob.getNewBoss(msg.reader().readByte())) == null) {
            return;
         }

         if (action == 10) {
            short short1 = msg.reader().readShort();
            short short2 = msg.reader().readShort();
            newboss.move(short1, short2);
         }

         if (action >= 11 && action <= 20) {
            byte b0;
            Char[] achar = new Char[b0 = msg.reader().readByte()];
            long[] along = new long[b0];

            for (int i = 0; i < b0; i++) {
               int j = msg.reader().readInt();
               achar[i] = null;
               if (j != Char.myCharz().charID) {
                  achar[i] = GameScr.findCharInMap(j);
               } else {
                  achar[i] = Char.myCharz();
               }

               along[i] = msg.reader().readLong();
            }

            byte b1 = msg.reader().readByte();
            newboss.setAttackChars(achar, along, (byte)(action - 10), b1);
         }

         if (action == 21) {
            newboss.xTo = msg.reader().readShort();
            newboss.yTo = msg.reader().readShort();
            newboss.setStandFly();
         }

         if (action == 23) {
            newboss.setInHell();
            return;
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public static void paintFireworkPoint(mGraphics g, int x, int y, int color) {
      g.setColor(color);
      g.fillRect(x, y, 1, 2);
   }

   public static void readMessage(Message msg) {
      try {
         switch (msg.command) {
            case -128:
               Message message = msg;

               try {
                  byte b27 = message.reader().readByte();
                  int k2;
                  Char c3;
                  if ((k2 = message.reader().readInt()) == Char.myCharz().charID) {
                     c3 = Char.myCharz();
                  } else {
                     c3 = GameScr.findCharInMap(k2);
                  }

                  if (b27 == 0) {
                     short short27 = message.reader().readShort();
                     byte b29 = message.reader().readByte();
                     byte b30 = message.reader().readByte();
                     short short28 = message.reader().readShort();
                     byte b32 = message.reader().readByte();
                     if (c3 != null) {
                        c3.addEffChar(new Effect(short27, c3, b29, b30, short28, b32));
                     }
                     break;
                  }

                  if (b27 == 1) {
                     short short26 = message.reader().readShort();
                     if (c3 != null) {
                        c3.removeEffChar(0, short26);
                     }
                     break;
                  }

                  if (b27 == 2) {
                     if (c3 != null) {
                        c3.removeEffChar(-1, 0);
                     }
                     break;
                  }
               } catch (Exception exception4) {
                  exception4.printStackTrace();
               }

               return;
            case Cmd.LUCKY_ROUND:
               readLuckyRound(msg);
               return;
            case Cmd.QUAYSO:
               byte b0 = msg.reader().readByte();
               Res.outz("type quay= " + b0);
               if (b0 == 1) {
                  msg.reader().readByte();
                  String s4 = msg.reader().readUTF();
                  String s5 = msg.reader().readUTF();
                  GameScr.gI().startLuckyNumberRoll(s4, s5);
               }

               if (b0 == 0) {
                  GameScr.gI().setLuckyRoundInfo(msg.reader().readUTF());
                  return;
               }
               break;
            case Cmd.CLIENT_INPUT:
               ChatTextField.gI().isShow = false;
               String s = msg.reader().readUTF();
               Res.outz("titile= " + s);
               byte b1 = msg.reader().readByte();
               ClientInput.gI().setInput(b1, s);

               for (int l2 = 0; l2 < b1; l2++) {
                  ClientInput.gI().tf[l2].name = msg.reader().readUTF();
                  byte b28;
                  if ((b28 = msg.reader().readByte()) == 0) {
                     ClientInput.gI().tf[l2].setIputType(1);
                  }

                  if (b28 == 1) {
                     ClientInput.gI().tf[l2].setIputType(0);
                  }

                  if (b28 == 2) {
                     ClientInput.gI().tf[l2].setIputType(2);
                  }
               }

               return;
            case Cmd.HOLD:
               byte b2 = msg.reader().readByte();
               byte b3;
               if ((b3 = msg.reader().readByte()) == 0) {
                  if (b2 == 2) {
                     int i3;
                     if ((i3 = msg.reader().readInt()) == Char.myCharz().charID) {
                        Char.myCharz().removeAllEff();
                     } else if (GameScr.findCharInMap(i3) != null) {
                        GameScr.findCharInMap(i3).removeAllEff();
                     }
                  }

                  int j3 = msg.reader().readUnsignedByte();
                  int l3 = msg.reader().readInt();
                  Res.outz("playerID= " + l3 + " skillID= " + j3);
                  if (j3 == 32) {
                     if (b2 == 1) {
                        int i4 = msg.reader().readInt();
                        if (l3 == Char.myCharz().charID) {
                           Char.myCharz().holdEffID = j3;
                           GameScr.findCharInMap(i4).setHoldChar(Char.myCharz());
                        } else if (GameScr.findCharInMap(l3) != null && i4 != Char.myCharz().charID) {
                           GameScr.findCharInMap(l3).holdEffID = j3;
                           GameScr.findCharInMap(i4).setHoldChar(GameScr.findCharInMap(l3));
                        } else if (GameScr.findCharInMap(l3) != null && i4 == Char.myCharz().charID) {
                           GameScr.findCharInMap(l3).holdEffID = j3;
                           Char.myCharz().setHoldChar(GameScr.findCharInMap(l3));
                        }
                     } else if (l3 == Char.myCharz().charID) {
                        Char.myCharz().removeHoleEff();
                     } else if (GameScr.findCharInMap(l3) != null) {
                        GameScr.findCharInMap(l3).removeHoleEff();
                     }
                  }

                  if (j3 == 33) {
                     if (b2 == 1) {
                        if (l3 == Char.myCharz().charID) {
                           Char.myCharz().protectEff = true;
                        } else if (GameScr.findCharInMap(l3) != null) {
                           GameScr.findCharInMap(l3).protectEff = true;
                        }
                     } else if (l3 == Char.myCharz().charID) {
                        Char.myCharz().removeProtectEff();
                     } else if (GameScr.findCharInMap(l3) != null) {
                        GameScr.findCharInMap(l3).removeProtectEff();
                     }
                  }

                  if (j3 == 39) {
                     if (b2 == 1) {
                        if (l3 == Char.myCharz().charID) {
                           Char.myCharz().huytSao = true;
                        } else if (GameScr.findCharInMap(l3) != null) {
                           GameScr.findCharInMap(l3).huytSao = true;
                        }
                     } else if (l3 == Char.myCharz().charID) {
                        Char.myCharz().removeHuytSao();
                     } else if (GameScr.findCharInMap(l3) != null) {
                        GameScr.findCharInMap(l3).removeHuytSao();
                     }
                  }

                  if (j3 == 40) {
                     if (b2 == 1) {
                        if (l3 == Char.myCharz().charID) {
                           Char.myCharz().blindEff = true;
                        } else if (GameScr.findCharInMap(l3) != null) {
                           GameScr.findCharInMap(l3).blindEff = true;
                        }
                     } else if (l3 == Char.myCharz().charID) {
                        Char.myCharz().removeBlindEff();
                     } else if (GameScr.findCharInMap(l3) != null) {
                        GameScr.findCharInMap(l3).removeBlindEff();
                     }
                  }

                  if (j3 == 41) {
                     if (b2 == 1) {
                        if (l3 == Char.myCharz().charID) {
                           Char.myCharz().sleepEff = true;
                        } else if (GameScr.findCharInMap(l3) != null) {
                           GameScr.findCharInMap(l3).sleepEff = true;
                        }
                     } else if (l3 == Char.myCharz().charID) {
                        Char.myCharz().removeSleepEff();
                     } else if (GameScr.findCharInMap(l3) != null) {
                        GameScr.findCharInMap(l3).removeSleepEff();
                     }
                  }

                  if (j3 == 42) {
                     if (b2 == 1) {
                        if (l3 == Char.myCharz().charID) {
                           Char.myCharz().stone = true;
                        }
                     } else if (l3 == Char.myCharz().charID) {
                        Char.myCharz().stone = false;
                        Res.outz("tra ve huy chieu 2");
                     }
                  }
               }

               if (b3 == 1) {
                  int k3 = msg.reader().readUnsignedByte();
                  byte b31 = msg.reader().readByte();
                  Res.outz("modbHoldID= " + b31 + " skillID= " + k3 + "eff ID= " + b2);
                  if (k3 == 32) {
                     if (b2 == 1) {
                        int j4;
                        if ((j4 = msg.reader().readInt()) == Char.myCharz().charID) {
                           GameScr.findMobInMap(b31).holdEffID = k3;
                           Char.myCharz().setHoldMob(GameScr.findMobInMap(b31));
                        } else if (GameScr.findCharInMap(j4) != null) {
                           GameScr.findMobInMap(b31).holdEffID = k3;
                           GameScr.findCharInMap(j4).setHoldMob(GameScr.findMobInMap(b31));
                        }
                     } else {
                        GameScr.findMobInMap(b31).removeHoldEff();
                     }
                  }

                  if (k3 == 40) {
                     if (b2 == 1) {
                        GameScr.findMobInMap(b31).blindEff = true;
                     } else {
                        GameScr.findMobInMap(b31).removeBlindEff();
                     }
                  }

                  if (k3 == 41) {
                     if (b2 == 1) {
                        GameScr.findMobInMap(b31).sleepEff = true;
                        return;
                     }

                     GameScr.findMobInMap(b31).removeSleepEff();
                     return;
                  }
               }
               break;
            case Cmd.UPDATECHAR_MP:
               int i;
               if (GameScr.findCharInMap(i = msg.reader().readInt()) != null) {
                  GameScr.findCharInMap(i).perCentMp = msg.reader().readByte();
                  return;
               }
               break;
            case Cmd.DUAHAU:
               Npc npc = GameScr.findNPCInMap(msg.reader().readShort());
               byte b4 = msg.reader().readByte();
               npc.duahau = new int[b4];

               for (int k4 = 0; k4 < b4; k4++) {
                  npc.duahau[k4] = msg.reader().readShort();
               }

               npc.setStatus(msg.reader().readByte(), msg.reader().readInt());
               return;
            case Cmd.CHECK_MAP:
               Service.logMap = mSystem.currentTimeMillis() - Service.curCheckMap;
               Service.gI().sendCheckMap();
               return;
            case Cmd.CHECK_CONTROLLER:
               Service.logController = mSystem.currentTimeMillis() - Service.curCheckController;
               Service.gI().sendCheckController();
               return;
            case Cmd.THELUC:
               Char.myCharz().rank = msg.reader().readInt();
               return;
            case Cmd.MABU:
               GameScr.gI().tMabuEff = 0;
               GameScr.gI().percentMabu = msg.reader().readByte();
               if (GameScr.gI().percentMabu == 100) {
                  GameScr.gI().mabuEff = true;
               }

               if (GameScr.gI().percentMabu == 101) {
                  Npc.mabuEff = true;
                  return;
               }
               break;
            case Cmd.AUTOPLAY:
               GameScr.canAutoPlay = msg.reader().readByte() == 1;
               nro.hook.core.EventBus.post(Cmd.AUTOPLAY, GameScr.canAutoPlay ? 1 : 0, 0, null); // Control Manager: event for the game thread
               return;
            case Cmd.POWER_INFO:
               Char.myCharz().setPowerInfo(msg.reader().readUTF(), msg.reader().readShort(), msg.reader().readShort(), msg.reader().readShort());
               return;
            case Cmd.CHANGE_ONSKILL:
               byte[] abyte = new byte[10];

               for (int l4 = 0; l4 < 10; l4++) {
                  abyte[l4] = msg.reader().readByte();
               }

               GameScr.gI().onKSkill(abyte);
               GameScr.gI().onOSkill(abyte);
               GameScr.gI().onCSkill(abyte);
               return;
            case Cmd.GET_IMAGE_SOURCE2:
               short short1 = msg.reader().readShort();
               ImageSource.vSource = new MyVector("");

               for (int i5 = 0; i5 < short1; i5++) {
                  String s6 = msg.reader().readUTF();
                  byte b33 = msg.reader().readByte();
                  ImageSource.vSource.addElement(new ImageSource(s6, b33));
               }

               ImageSource.checkRMS();
               ImageSource.saveRMS();
               return;
            case Cmd.SERVER_DATA:
               byte b5;
               if ((b5 = msg.reader().readByte()) == 1) {
                  int j5 = msg.reader().readInt();
                  byte[] abyte1;
                  if ((abyte1 = Rms.loadRMS(String.valueOf(j5))) == null) {
                     Service.gI().sendServerData((byte)1, -1, (byte[])null);
                  } else {
                     Service.gI().sendServerData((byte)1, j5, abyte1);
                  }
               }

               if (b5 == 0) {
                  int k5 = msg.reader().readInt();
                  short short29;
                  byte[] abyte2 = new byte[short29 = msg.reader().readShort()];
                  msg.reader().read(abyte2, 0, short29);
                  Rms.saveRMS(String.valueOf(k5), abyte2);
                  return;
               }
               break;
            case Cmd.ITEM_TIME:
               short short2 = msg.reader().readShort();
               short short3 = msg.reader().readShort();
               if (ItemTime.isExistItem(short2)) {
                  ItemTime.getItemById(short2).initTime(short3, false);
                  nro.hook.core.EventBus.post(Cmd.ITEM_TIME, short2, short3, null); // Control Manager: event for the game thread
                  return;
               }

               ItemTime itemtime = new ItemTime(short2, short3);
               Char.vItemTime.addElement(itemtime);
               nro.hook.core.EventBus.post(Cmd.ITEM_TIME, short2, short3, null); // Control Manager: event for the game thread
               return;
            case Cmd.TRANSPORT:
               TransportScr.gI().time = 0;
               TransportScr.gI().maxTime = msg.reader().readShort();
               TransportScr.gI().last = TransportScr.gI().curr = System.currentTimeMillis();
               TransportScr.gI().type = msg.reader().readByte();
               TransportScr.gI().switchToMe();
               return;
            case Cmd.CHANGE_FLAG:
               int j = msg.reader().readByte();
               Res.outz("server gui ve actionFlag = " + j);
               if (j == 0) {
                  GameCanvas.panel.vFlag.removeAllElements();
                  j = msg.reader().readByte();

                  for (int l5 = 0; l5 < j; l5++) {
                     Item item1 = new Item();
                     short short31;
                     if ((short31 = msg.reader().readShort()) != -1) {
                        item1.template = ItemTemplates.get(short31);
                        byte b36;
                        if ((b36 = msg.reader().readByte()) != -1) {
                           item1.itemOption = new ItemOption[b36];

                           for (int k6 = 0; k6 < item1.itemOption.length; k6++) {
                              Controller.gI();
                              ItemOption itemoption1;
                              if ((itemoption1 = Controller.readItemOption(msg)) != null) {
                                 item1.itemOption[k6] = itemoption1;
                              }
                           }
                        }
                     }

                     GameCanvas.panel.vFlag.addElement(item1);
                  }

                  GameCanvas.panel.setTypeFlag();
                  GameCanvas.panel.show();
                  return;
               }

               if (j == 1) {
                  j = msg.reader().readInt();
                  byte b35 = msg.reader().readByte();
                  Res.outz("---------------actionFlag1:  " + j + " : " + b35);
                  if (j == Char.myCharz().charID) {
                     Char.myCharz().cFlag = b35;
                  } else if (GameScr.findCharInMap(j) != null) {
                     GameScr.findCharInMap(j).cFlag = b35;
                  }

                  GameScr.gI();
                  GameScr.updateCharFlagImage(j, b35);
                  return;
               }

               if (j == 2) {
                  byte b34 = msg.reader().readByte();
                  short short30 = msg.reader().readShort();
                  PKFlag pkflag;
                  (pkflag = new PKFlag()).cflag = (byte)b34;
                  pkflag.imageId = short30;
                  GameScr.vFlag.addElement(pkflag);

                  for (int i6 = 0; i6 < GameScr.vFlag.size(); i6++) {
                     PKFlag pkflag1 = (PKFlag)GameScr.vFlag.elementAt(i6);
                     Res.outz("i: " + i6 + "  cflag: " + pkflag1.cflag + "   IDimageFlag: " + pkflag1.imageId);
                  }

                  for (int j6 = 0; j6 < GameScr.vCharInMap.size(); j6++) {
                     Char c4;
                     if ((c4 = (Char)GameScr.vCharInMap.elementAt(j6)) != null && c4.cFlag == b34) {
                        c4.flagImage = short30;
                     }
                  }

                  if (Char.myCharz().cFlag == b34) {
                     Char.myCharz().flagImage = short30;
                     return;
                  }
               }
               break;
            case Cmd.LOGINFAIL:
               byte b6;
               if ((b6 = msg.reader().readByte()) != 0 && b6 == 1) {
                  GameCanvas.loginScr.isLogin2 = false;
                  Service.gI().login(Rms.loadRMSString(Rms.rmsAcc), Rms.loadRMSString(Rms.rmsPass), "2.5.2", (byte)0);
                  return;
               }
               break;
            case Cmd.LOGIN2:
               if (GameCanvas.loginScr == null) {
                  GameCanvas.loginScr = new LoginScr();
               }

               GameCanvas.loginScr.isLogin2 = true;
               GameCanvas.connect();
               String s1 = msg.reader().readUTF();
               Rms.saveRMSString(Rms.rmsUserAo + ServerListScreen.ipSelect, s1);
               Service.gI().setClientType();
               Service.gI().login(s1, "", "2.5.2", (byte)1);
               return;
            case Cmd.KIGUI:
               InfoDlg.hide();
               boolean flag = false;
               if (GameCanvas.w > 2 * Panel.WIDTH_PANEL) {
                  flag = true;
               }

               byte b7;
               if ((b7 = msg.reader().readByte()) < 0) {
                  break;
               }

               Res.outz("t Indxe= " + b7);
               GameCanvas.panel.maxPageShop[b7] = msg.reader().readByte();
               GameCanvas.panel.currPageShop[b7] = msg.reader().readByte();
               Res.outz("max page= " + GameCanvas.panel.maxPageShop[b7] + " curr page= " + GameCanvas.panel.currPageShop[b7]);
               int k = msg.reader().readUnsignedByte();
               Char.myCharz().arrItemShop[b7] = new Item[k];
               Panel.strWantToBuy = mResources.whatToBuy;

               for (int l6 = 0; l6 < k; l6++) {
                  short short32;
                  if ((short32 = msg.reader().readShort()) != -1) {
                     Char.myCharz().arrItemShop[b7][l6] = new Item();
                     Char.myCharz().arrItemShop[b7][l6].template = ItemTemplates.get(short32);
                     Char.myCharz().arrItemShop[b7][l6].itemId = msg.reader().readShort();
                     Char.myCharz().arrItemShop[b7][l6].buyCoin = msg.reader().readInt();
                     Char.myCharz().arrItemShop[b7][l6].buyGold = msg.reader().readInt();
                     Char.myCharz().arrItemShop[b7][l6].buyType = msg.reader().readByte();
                     Char.myCharz().arrItemShop[b7][l6].quantity = msg.reader().readInt();
                     Char.myCharz().arrItemShop[b7][l6].isMe = msg.reader().readByte();
                     byte b37;
                     if ((b37 = msg.reader().readByte()) != -1) {
                        Char.myCharz().arrItemShop[b7][l6].itemOption = new ItemOption[b37];

                        for (int i7 = 0; i7 < Char.myCharz().arrItemShop[b7][l6].itemOption.length; i7++) {
                           Controller.gI();
                           ItemOption itemoption2;
                           if ((itemoption2 = Controller.readItemOption(msg)) != null) {
                              Char.myCharz().arrItemShop[b7][l6].itemOption[i7] = itemoption2;
                              Char.myCharz().arrItemShop[b7][l6].compare = GameCanvas.panel.getCompare(Char.myCharz().arrItemShop[b7][l6]);
                           }
                        }
                     }

                     if (msg.reader().readByte() == 1) {
                        short short33 = msg.reader().readShort();
                        short short34 = msg.reader().readShort();
                        short short35 = msg.reader().readShort();
                        short short36 = msg.reader().readShort();
                        Char.myCharz().arrItemShop[b7][l6].setPartTemp(short33, short34, short35, short36);
                     }

                     if (TaiptMidlet.VERSION >= 237) {
                        Char.myCharz().arrItemShop[b7][l6].nameNguoiKyGui = msg.reader().readUTF();
                        Res.err("nguoi ki gui  " + Char.myCharz().arrItemShop[b7][l6].nameNguoiKyGui);
                     }
                  }
               }

               if (flag) {
                  GameCanvas.panel2.setTabKiGui();
               }

               GameCanvas.panel.setTabShop();
               GameCanvas.panel.cmy = GameCanvas.panel.cmtoY = 0;
            default:
               return;
            case Cmd.OPEN3HOUR:
               GameCanvas.isShowImg18 = msg.reader().readByte() == 1;
               return;
            case Cmd.STATUS_PET:
               int l = msg.reader().readInt();
               if (msg.reader().readByte() != 1) {
                  if (l == Char.myCharz().charID) {
                     Char.myCharz().petFollow.remove();
                     Char.myCharz().petFollow = null;
                     return;
                  }

                  Char c5;
                  (c5 = GameScr.findCharInMap(l)).petFollow.remove();
                  c5.petFollow = null;
                  return;
               }

               short short4 = msg.reader().readShort();
               byte b8 = -1;
               int[] aint = null;
               short short5 = 0;
               short short6 = 0;

               try {
                  if ((b8 = msg.reader().readByte()) > 0) {
                     byte b38;
                     aint = new int[b38 = msg.reader().readByte()];

                     for (int j7 = 0; j7 < b38; j7++) {
                        aint[j7] = msg.reader().readByte();
                     }

                     short5 = msg.reader().readShort();
                     short6 = msg.reader().readShort();
                  }
               } catch (Exception exception3) {
               }

               if (l == Char.myCharz().charID) {
                  Char.myCharz().petFollow = new PetFollow();
                  Char.myCharz().petFollow.smallID = short4;
                  if (b8 > 0) {
                     Char.myCharz().petFollow.SetImg(b8, aint, short5, short6);
                     return;
                  }
               } else {
                  Char c6;
                  (c6 = GameScr.findCharInMap(l)).petFollow = new PetFollow();
                  c6.petFollow.smallID = short4;
                  if (b8 > 0) {
                     c6.petFollow.SetImg(b8, aint, short5, short6);
                     return;
                  }
               }
               break;
            case Cmd.USER_INFO:
               GameCanvas.endDlg();
               LoginScr.isContinueToLogin = false;
               Char.isLoadingMap = false;
               byte b9 = msg.reader().readByte();
               if (GameCanvas.registerScr == null) {
                  GameCanvas.registerScr = new RegisterScreen(b9);
               }

               GameCanvas.registerScr.switchToMe();
               return;
            case Cmd.AUTO_SERVER:
               ServerListScreen.setIpSelect(msg.reader().readByte(), false);
               GameCanvas.resetToLoginScr();
               Session_ME.gI().close();
               GameCanvas.endDlg();
               ServerListScreen.waitToLogin = true;
               return;
            case Cmd.BOSS_SKILL:
               Mabu mabu = (Mabu)GameScr.findCharInMap(msg.reader().readInt());
               byte b10 = msg.reader().readByte();
               short short7 = msg.reader().readShort();
               short short8 = msg.reader().readShort();
               byte b11;
               Char[] achar = new Char[b11 = msg.reader().readByte()];
               long[] along = new long[b11];

               for (int k7 = 0; k7 < b11; k7++) {
                  int k8 = msg.reader().readInt();
                  Res.outz("char ID=" + k8);
                  achar[k7] = null;
                  if (k8 != Char.myCharz().charID) {
                     achar[k7] = GameScr.findCharInMap(k8);
                  } else {
                     achar[k7] = Char.myCharz();
                  }

                  along[k7] = msg.reader().readLong();
               }

               mabu.setSkill(b10, short7, short8, achar, along);
               return;
            case Cmd.MABU_HOLD:
               byte b12;
               if ((b12 = msg.reader().readByte()) == 1) {
                  int l7;
                  if ((l7 = msg.reader().readInt()) == Char.myCharz().charID) {
                     Char.myCharz().setHeldByMabu(true);
                     Char.myCharz().cx = msg.reader().readShort();
                     Char.myCharz().cy = msg.reader().readShort();
                  } else {
                     Char c7;
                     if ((c7 = GameScr.findCharInMap(l7)) != null) {
                        c7.setHeldByMabu(true);
                        c7.cx = msg.reader().readShort();
                        c7.cy = msg.reader().readShort();
                     }
                  }
               }

               if (b12 == 0) {
                  int i8;
                  if ((i8 = msg.reader().readInt()) == Char.myCharz().charID) {
                     Char.myCharz().setHeldByMabu(false);
                  } else {
                     Char c8;
                     if ((c8 = GameScr.findCharInMap(i8)) != null) {
                        c8.setHeldByMabu(false);
                     }
                  }
               }

               if (b12 == 2) {
                  int j8 = msg.reader().readInt();
                  int l8 = msg.reader().readInt();
                  ((Mabu)GameScr.findCharInMap(j8)).eat(l8);
               }

               if (b12 == 3) {
                  GameScr.mabuHpBar = msg.reader().readByte();
                  return;
               }
               break;
            case Cmd.CHAT_VIP:
               String s2 = Res.changeString(msg.reader().readUTF());
               GameScr.gI().chatVip(s2);
               nro.hook.core.EventBus.post(Cmd.CHAT_VIP, 0, 0, s2); // Control Manager: event for the game thread
               return;
            case Cmd.REFRESH_ITEM:
               byte b13 = msg.reader().readByte();
               short short9 = msg.reader().readByte();
               Item item = null;
               if (b13 == 0) {
                  item = Char.myCharz().arrItemBody[short9];
               }

               if (b13 == 1) {
                  item = Char.myCharz().arrItemBag[short9];
               }

               if ((short9 = msg.reader().readShort()) != -1) {
                  item.template = ItemTemplates.get(short9);
                  item.quantity = msg.reader().readInt();
                  msg.reader().readUTF();
                  msg.reader().readUTF();
                  if ((short9 = msg.reader().readByte()) != 0) {
                     item.itemOption = new ItemOption[short9];

                     for (int i9 = 0; i9 < item.itemOption.length; i9++) {
                        Controller.gI();
                        ItemOption itemoption3;
                        if ((itemoption3 = Controller.readItemOption(msg)) != null) {
                           item.itemOption[i9] = itemoption3;
                        }
                     }
                  }

                  if (item.quantity <= 0) {
                     return;
                  }
               }
               break;
            case Cmd.BIG_BOSS:
               Res.outz("big boss--------------------------------------------------");
               BigBoss bigboss;
               if ((bigboss = Mob.getBigBoss()) == null) {
                  return;
               }

               byte b14;
               if ((b14 = msg.reader().readByte()) == 0 || b14 == 1 || b14 == 2 || b14 == 4 || b14 == 3) {
                  if (b14 == 3) {
                     bigboss.landX = bigboss.xFirst = msg.reader().readShort();
                     bigboss.yFirst = msg.reader().readShort();
                     bigboss.setFlyUp();
                  } else {
                     byte b39 = msg.reader().readByte();
                     Res.outz("CHUONG nChar= " + b39);
                     Char[] achar1 = new Char[b39];
                     long[] along1 = new long[b39];

                     for (int j9 = 0; j9 < b39; j9++) {
                        int k9 = msg.reader().readInt();
                        Res.outz("char ID=" + k9);
                        achar1[j9] = null;
                        if (k9 != Char.myCharz().charID) {
                           achar1[j9] = GameScr.findCharInMap(k9);
                        } else {
                           achar1[j9] = Char.myCharz();
                        }

                        along1[j9] = msg.reader().readLong();
                     }

                     bigboss.setAttack(achar1, along1, b14);
                  }
               }

               if (b14 == 5) {
                  bigboss.isSecondForm = true;
                  bigboss.status = 2;
               }

               if (b14 == 6) {
                  bigboss.loadSecondFormData();
                  bigboss.x = msg.reader().readShort();
                  bigboss.y = msg.reader().readShort();
               }

               if (b14 == 7) {
                  bigboss.setAttack((Char[])null, (long[])null, b14);
               }

               if (b14 == 8) {
                  bigboss.landX = bigboss.xFirst = msg.reader().readShort();
                  bigboss.yFirst = msg.reader().readShort();
                  bigboss.status = 2;
               }

               if (b14 == 9) {
                  bigboss.x = bigboss.y = bigboss.landX = bigboss.xFirst = bigboss.yFirst = -1000;
                  return;
               }
               break;
            case Cmd.BIG_BOSS_2:
               byte b15;
               if ((b15 = msg.reader().readByte()) == 0 || b15 == 1 || b15 == 2 || b15 == 6) {
                  BigBoss2 bigboss2;
                  if ((bigboss2 = Mob.getBigBoss2()) == null) {
                     return;
                  }

                  if (b15 == 6) {
                     bigboss2.x = bigboss2.y = bigboss2.moveToX = bigboss2.moveToY = bigboss2.xFirst = bigboss2.yFirst = -1000;
                     return;
                  }

                  byte b40;
                  Char[] achar2 = new Char[b40 = msg.reader().readByte()];
                  long[] along2 = new long[b40];

                  for (int l9 = 0; l9 < b40; l9++) {
                     int j10 = msg.reader().readInt();
                     achar2[l9] = null;
                     if (j10 != Char.myCharz().charID) {
                        achar2[l9] = GameScr.findCharInMap(j10);
                     } else {
                        achar2[l9] = Char.myCharz();
                     }

                     along2[l9] = msg.reader().readLong();
                  }

                  bigboss2.setAttack(achar2, along2, b15);
               }

               if (b15 == 3 || b15 == 4 || b15 == 5 || b15 == 7) {
                  BachTuoc bachtuoc;
                  if ((bachtuoc = Mob.getBachTuoc()) == null) {
                     return;
                  }

                  if (b15 == 7) {
                     bachtuoc.x = bachtuoc.y = bachtuoc.xTo = bachtuoc.yTo = bachtuoc.xFirst = bachtuoc.yFirst = -1000;
                     return;
                  }

                  if (b15 == 3 || b15 == 4) {
                     byte b41;
                     Char[] achar3 = new Char[b41 = msg.reader().readByte()];
                     long[] along3 = new long[b41];

                     for (int i10 = 0; i10 < b41; i10++) {
                        int k10 = msg.reader().readInt();
                        achar3[i10] = null;
                        if (k10 != Char.myCharz().charID) {
                           achar3[i10] = GameScr.findCharInMap(k10);
                        } else {
                           achar3[i10] = Char.myCharz();
                        }

                        along3[i10] = msg.reader().readLong();
                     }

                     bachtuoc.setAttack(achar3, along3, b15);
                  }

                  if (b15 == 5) {
                     short short37 = msg.reader().readShort();
                     bachtuoc.move(short37);
                  }
               }

               if (b15 > 9 && b15 < 30) {
                  readActionBoss(msg, b15);
                  return;
               }
               break;
            case Cmd.SERVER_EFFECT:
               byte b16 = 0;
               byte b17 = 0;
               short short10 = 0;
               short short11 = 0;
               short short12 = 0;
               short short13 = -1;

               try {
                  b16 = msg.reader().readByte();
                  b17 = msg.reader().readByte();
                  short10 = msg.reader().readShort();
                  short11 = msg.reader().readShort();
                  short12 = msg.reader().readShort();
                  short13 = msg.reader().readShort();
               } catch (Exception exception1) {
               }

               EffecMn.addEff(new Effect(short10, short11, short12, b17, b16, short13));
               return;
            case Cmd.INAPP:
               try {
                  msg.reader().readUTF();
                  mSystem.curINAPP = msg.reader().readByte();
                  mSystem.maxINAPP = msg.reader().readByte();
                  return;
               } catch (Exception exception) {
                  return;
               }
            case Cmd.SHOW_ADS:
               mSystem.publicID = msg.reader().readUTF();
               msg.reader().readUTF();
               Res.outz("SHOW AD public ID= " + mSystem.publicID);
               return;
            case Cmd.LOGIN_DE:
               short short14 = msg.reader().readShort();
               Res.outz("second login = " + short14);
               LoginScr.timeLogin = short14;
               LoginScr.currTimeLogin = LoginScr.lastTimeLogin = System.currentTimeMillis();
               GameCanvas.endDlg();
               return;
            case Cmd.SET_POS:
               int i1 = msg.reader().readInt();
               short short15 = msg.reader().readShort();
               short short16 = msg.reader().readShort();
               byte b18 = msg.reader().readByte();
               Res.outz(
                  "SET POSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSSss x= " + short15 + " y= " + short16 + "chaPos= " + i1 + "type Pos= " + b18
               );
               Char c0 = null;
               if (i1 == Char.myCharz().charID) {
                  c0 = Char.myCharz();
               } else if (GameScr.findCharInMap(i1) != null) {
                  c0 = GameScr.findCharInMap(i1);
               }

               if (c0 != null) {
                  ServerEffect.addServerEffect(b18 == 0 ? 60 : 173, c0, 1);
                  c0.setPos(short15, short16, b18);
                  return;
               }
               break;
            case Cmd.NPC_CHAT:
               short short17 = msg.reader().readShort();
               String s3 = msg.reader().readUTF();
               Res.outz("noi chuyen = " + s3 + "npc ID= " + short17);
               Npc npc1;
               if ((npc1 = GameScr.findNPCInMap(short17)) != null) {
                  npc1.addInfo(s3);
                  return;
               }
               break;
            case Cmd.FUSION:
               byte b19 = msg.reader().readByte();
               int j1;
               if ((j1 = msg.reader().readInt()) == Char.myCharz().charID) {
                  Char.myCharz().setFusion(b19);
                  return;
               }

               if (GameScr.findCharInMap(j1) != null) {
                  GameScr.findCharInMap(j1).setFusion(b19);
                  return;
               }
               break;
            case 127:
               Message message1 = msg;

               try {
                  byte b20;
                  if ((b20 = message1.reader().readByte()) == 0) {
                     RadarScr.getInstance();
                     MyVector myvector = new MyVector("");
                     short short41 = message1.reader().readShort();
                     int i11 = 0;

                     for (int j11 = 0; j11 < short41; j11++) {
                        Info_RadaScr info_radascr1 = new Info_RadaScr();
                        short short19 = message1.reader().readShort();
                        int i2 = j11 + 1;
                        short short20 = message1.reader().readShort();
                        byte b22 = message1.reader().readByte();
                        byte b23 = message1.reader().readByte();
                        byte b24 = message1.reader().readByte();
                        short short21 = -1;
                        Char c1 = null;
                        byte b25;
                        if ((b25 = message1.reader().readByte()) == 0) {
                           short21 = message1.reader().readShort();
                        } else {
                           short short22 = message1.reader().readShort();
                           short short23 = message1.reader().readShort();
                           short short24 = message1.reader().readShort();
                           short short25 = message1.reader().readShort();
                           Char c2;
                           (c2 = new Char()).head = short22;
                           c2.body = short23;
                           c2.leg = short24;
                           c2.bag = short25;
                           c1 = c2;
                        }

                        String s7 = message1.reader().readUTF();
                        String s8 = message1.reader().readUTF();
                        byte b45 = message1.reader().readByte();
                        byte b46 = message1.reader().readByte();
                        byte b47 = message1.reader().readByte();
                        ItemOption[] aitemoption = null;
                        if (b47 != 0) {
                           aitemoption = new ItemOption[b47];

                           for (int j2 = 0; j2 < aitemoption.length; j2++) {
                              Controller.gI();
                              ItemOption itemoption = Controller.readItemOption(message1);
                              byte b26 = message1.reader().readByte();
                              if (itemoption != null) {
                                 aitemoption[j2] = itemoption;
                                 aitemoption[j2].activeCard = b26;
                              }
                           }
                        }

                        info_radascr1.id = short19;
                        info_radascr1.no = i2;
                        info_radascr1.idIcon = short20;
                        info_radascr1.rank = b22;
                        info_radascr1.type = b25;
                        if (short21 != -1) {
                           info_radascr1.mobInfo = new Mob();
                           info_radascr1.mobInfo.templateId = short21;
                        }

                        info_radascr1.name = s7;
                        info_radascr1.info = s8;
                        info_radascr1.charInfo = c1;
                        info_radascr1.itemOption = aitemoption;
                        info_radascr1.addItemDetail();
                        info_radascr1.setLevel(b45);
                        info_radascr1.setUse(b46);
                        info_radascr1.SetAmount(b23, b24);
                        myvector.addElement(info_radascr1);
                        if (b45 > 0) {
                           i11++;
                        }
                     }

                     RadarScr.getInstance().SetRadarScr(myvector, i11, short41);
                     return;
                  }

                  if (b20 == 1) {
                     short short39 = message1.reader().readShort();
                     byte b43 = message1.reader().readByte();
                     if (Info_RadaScr.GetInfo(RadarScr.list, short39) != null) {
                        Info_RadaScr.GetInfo(RadarScr.list, short39).setUse(b43);
                     }

                     RadarScr.updateListUse();
                     return;
                  }

                  if (b20 == 2) {
                     short short18 = message1.reader().readShort();
                     byte b21 = message1.reader().readByte();
                     int k1 = 0;

                     for (int l1 = 0; l1 < RadarScr.list.size(); l1++) {
                        Info_RadaScr info_radascr;
                        if ((info_radascr = (Info_RadaScr)RadarScr.list.elementAt(l1)) != null) {
                           if (info_radascr.id == short18) {
                              info_radascr.setLevel(b21);
                           }

                           if (info_radascr.level > 0) {
                              k1++;
                           }
                        }
                     }

                     RadarScr.SetNum(k1, RadarScr.list.size());
                     if (Info_RadaScr.GetInfo(RadarScr.listUse, short18) != null) {
                        Info_RadaScr.GetInfo(RadarScr.listUse, short18).setLevel(b21);
                        return;
                     }
                  } else if (b20 == 3) {
                     short short38 = message1.reader().readShort();
                     byte b42 = message1.reader().readByte();
                     byte b44 = message1.reader().readByte();
                     if (Info_RadaScr.GetInfo(RadarScr.list, short38) != null) {
                        Info_RadaScr.GetInfo(RadarScr.list, short38).SetAmount(b42, b44);
                     }

                     if (Info_RadaScr.GetInfo(RadarScr.listUse, short38) != null) {
                        Info_RadaScr.GetInfo(RadarScr.listUse, short38).SetAmount(b42, b44);
                        return;
                     }
                  } else if (b20 == 4) {
                     int l10 = message1.reader().readInt();
                     short short40 = message1.reader().readShort();
                     Char c9;
                     if (l10 == Char.myCharz().charID) {
                        c9 = Char.myCharz();
                     } else {
                        c9 = GameScr.findCharInMap(l10);
                     }

                     if (c9 != null) {
                        c9.idAuraEff = short40;
                        c9.idEff_Set_Item = message1.reader().readByte();
                        return;
                     }
                  }
               } catch (Exception exception2) {
                  exception2.printStackTrace();
               }

               return;
         }
      } catch (Exception exception5) {
         nro.hook.core.NetTrace.failed(msg.command, exception5); // Control Manager: nettrace
      }
   }

   public Controller2() {
   }
}
