package nro.net;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.TaiptMidlet;
import nro.effect.BackgroudEffect;
import nro.effect.EffecMn;
import nro.effect.Effect;
import nro.effect.EffectChar;
import nro.effect.EffectData;
import nro.effect.MonsterDart;
import nro.effect.ServerEffect;
import nro.gfx.ClanImage;
import nro.gfx.ImgByName;
import nro.gfx.Point;
import nro.gfx.Small;
import nro.gfx.SmallImage;
import nro.gfx.SoundMn;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.BgItem;
import nro.map.Teleport;
import nro.map.TileMap;
import nro.map.Waypoint;
import nro.mod.auto.HideObjects;
import nro.model.Archivement;
import nro.model.BachTuoc;
import nro.model.BigBoss;
import nro.model.BigBoss2;
import nro.model.Char;
import nro.model.Clan;
import nro.model.ClanMessage;
import nro.model.GameInfo;
import nro.model.InfoItem;
import nro.model.InfoPhuBan;
import nro.model.Item;
import nro.model.ItemMap;
import nro.model.ItemOption;
import nro.model.ItemOptionTemplate;
import nro.model.ItemTemplate;
import nro.model.ItemTemplates;
import nro.model.ItemTime;
import nro.model.Mabu;
import nro.model.MagicTree;
import nro.model.Member;
import nro.model.Mob;
import nro.model.MobCapcha;
import nro.model.MobTemplate;
import nro.model.NClass;
import nro.model.NewBoss;
import nro.model.Npc;
import nro.model.NpcTemplate;
import nro.model.PlayerData;
import nro.model.Skill;
import nro.model.SkillOptionTemplate;
import nro.model.SkillTemplate;
import nro.model.Skills;
import nro.model.TaskOrder;
import nro.model.TopInfo;
import nro.screen.ChooseCharScr;
import nro.screen.CreateCharScr;
import nro.screen.GameScr;
import nro.screen.LoginScr;
import nro.screen.MoneyCharge;
import nro.screen.RadarScr;
import nro.screen.ServerListScreen;
import nro.screen.ServerScr;
import nro.screen.SplashScr;
import nro.ui.ChatPopup;
import nro.ui.Command;
import nro.ui.Hint;
import nro.ui.InfoDlg;
import nro.ui.InputDlg;
import nro.ui.Panel;
import nro.ui.PopUp;
import nro.ui.TField;
import nro.util.MyHashTable;
import nro.util.MyVector;
import nro.util.NinjaUtil;
import nro.util.Res;
import nro.util.Rms;
import nro.util.mResources;
import nro.util.mSystem;

public final class Controller implements IMessageHandler {
   public static boolean isLoadingData = false;
   public static boolean isGetClientInfo = false;
   public static MyHashTable frameNewBoss = new MyHashTable("frame new boss");
   public static boolean isStopReadMessage;
   /** Last UPDATE_COOLDOWN from the server for one of our skills: when, and the cooldown it said was left (ms). */
   public static Controller me;
   public Message messWait;
   public float iconReceivedCount;

   public static ItemOption readItemOption(Message msg) {
      ItemOption itemoption = null;

      try {
         short short1 = msg.reader().readShort();
         int i = msg.reader().readInt();
         if (short1 != -1) {
            itemoption = new ItemOption(short1, i);
         }
      } catch (Exception exception) {
         Res.err(">>>>read.ItemOption  errr:");
      }

      return itemoption;
   }

   public static boolean onMessage(Char c, Message msg) {
      try {
         c.clevel = msg.reader().readByte();
         c.isInvisiblez = msg.reader().readBoolean();
         c.cTypePk = msg.reader().readByte();
         Res.outz("ADD TYPE PK= " + c.cTypePk + " to player " + c.charID);
         c.nClass = GameScr.nClass[msg.reader().readByte()];
         c.cgender = msg.reader().readByte();
         c.head = msg.reader().readShort();
         c.cName = msg.reader().readUTF();
         c.cHP = msg.reader().readLong();
         c.cHPShow = c.cHP;
         if (c.cHP == 0L) {
            c.statusMe = 14;
         }

         c.cHPFull = msg.reader().readLong();
         if (c.cy >= TileMap.pxh - 100) {
            c.isFlyUp = true;
         }

         c.body = msg.reader().readShort();
         c.leg = msg.reader().readShort();
         c.bag = msg.reader().readShort();
         Res.outz(" body= " + c.body + " leg= " + c.leg + " bag=" + c.bag + "BAG ==" + c.bag + "*********************************");
         c.isShadown = true;
         msg.reader().readByte();
         if (c.wp == -1) {
            c.setDefaultWeapon();
         }

         if (c.body == -1) {
            c.setDefaultBody();
         }

         if (c.leg == -1) {
            c.setDefaultLeg();
         }

         Res.outz("1");
         c.cx = msg.reader().readShort();
         c.cy = msg.reader().readShort();
         c.xSd = c.cx;
         c.ySd = c.cy;
         c.eff5BuffHp = msg.reader().readShort();
         c.eff5BuffMp = msg.reader().readShort();
         byte b0 = msg.reader().readByte();

         for (int i = 0; i < b0; i++) {
            EffectChar effectchar = new EffectChar(msg.reader().readByte(), msg.reader().readInt(), msg.reader().readInt(), msg.reader().readShort());
            c.vEffChar.addElement(effectchar);
         }

         Res.outz("Controller readCharInfo body: body|leg|bag " + c.body + c.leg + c.bag);
         return true;
      } catch (Exception exception) {
         exception.printStackTrace();
         return false;
      }
   }

   public void readCmdExtraBig(Message msg) {
      try {
         byte b0 = msg.reader().readByte();
         mSystem.println(">>---read_cmdExtraBig-sub:" + b0 + "  " + msg.reader().available());
         if (b0 == 0) {
            this.loadItemNew(msg.reader(), true);
            return;
         }
      } catch (Exception exception) {
      }
   }

   public static Image createImage(byte[] data) {
      try {
         return Image.createImage(data, 0, data.length);
      } catch (Exception exception) {
         return null;
      }
   }

   public static void readClanMsg(Message msg, int index) {
      try {
         ClanMessage clanmessage = new ClanMessage();
         byte b0 = msg.reader().readByte();
         clanmessage.type = b0;
         clanmessage.id = msg.reader().readInt();
         clanmessage.playerId = msg.reader().readInt();
         clanmessage.playerName = msg.reader().readUTF();
         clanmessage.role = msg.reader().readByte();
         clanmessage.time = msg.reader().readInt() + 1000000000;
         Res.outz("type= " + clanmessage.type + " id= " + clanmessage.id + " playID= " + clanmessage.playerId + " time= " + clanmessage.time);
         boolean flag = false;
         GameScr.isNewClanMessage = false;
         if (b0 == 0) {
            String s = msg.reader().readUTF();
            Res.outz("str chat " + s);
            GameScr.isNewClanMessage = true;
            if (mFont.tahoma_7.getWidth(s) > Panel.WIDTH_PANEL - 60) {
               clanmessage.chat = mFont.tahoma_7.splitFontArray(s, Panel.WIDTH_PANEL - 10);
            } else {
               clanmessage.chat = new String[1];
               clanmessage.chat[0] = s;
            }

            clanmessage.color = msg.reader().readByte();
         } else if (b0 == 1) {
            clanmessage.recieve = msg.reader().readByte();
            clanmessage.maxCap = msg.reader().readByte();
            if (flag = msg.reader().readByte() == 1) {
               GameScr.isNewClanMessage = true;
            }

            if (clanmessage.playerId != Char.myCharz().charID) {
               if (clanmessage.recieve < clanmessage.maxCap) {
                  clanmessage.option = new String[]{mResources.give};
               } else {
                  clanmessage.option = null;
               }
            }

            if (GameCanvas.panel.cp != null) {
               GameCanvas.panel.updateRequest(clanmessage.recieve, clanmessage.maxCap);
            }
         } else if (b0 == 2 && Char.myCharz().role == 0) {
            GameScr.isNewClanMessage = true;
            clanmessage.option = new String[]{mResources.CANCEL, mResources.receive2};
         }

         if (GameCanvas.currentScreen != GameScr.instance) {
            GameScr.isNewClanMessage = false;
         } else if (GameCanvas.panel.isShow && GameCanvas.panel.type == 0 && GameCanvas.panel.currentTabIndex == 3) {
            GameScr.isNewClanMessage = false;
         }

         ClanMessage.addMessage(clanmessage, index, flag);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public void readGetImgByName(Message msg) {
      try {
         String s = msg.reader().readUTF();
         byte b0 = msg.reader().readByte();
         byte[] abyte;
         Image image = createImage(abyte = NinjaUtil.readByteArray(msg));
         ImgByName.SetImage(s, image, b0);
         if (abyte != null) {
            ImgByName.saveRMS(s, b0, abyte);
            return;
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public static void createData(DataInputStream dis, boolean isUpdate) throws IOException {
      GameScr.vcData = dis.readByte();
      Res.outz("vcData= " + GameScr.vcData + " vData=" + GameScr.vsData);
      Rms.saveRMS("NR_dart", NinjaUtil.readByteArray(dis));
      Rms.saveRMS("NR_arrow", NinjaUtil.readByteArray(dis));
      Rms.saveRMS("NR_effect", NinjaUtil.readByteArray(dis));
      Rms.saveRMS("NR_image", NinjaUtil.readByteArray(dis));
      Rms.saveRMS("NR_part", NinjaUtil.readByteArray(dis));
      Rms.saveRMS("NR_skill", NinjaUtil.readByteArray(dis));
      Rms.DeleteStorage("NRdata");
   }

   public static int[][] readArrHead(DataInputStream dis) {
      int[][] aint = new int[][]{{542, 543}};

      try {
         aint = new int[dis.readShort()][];

         for (int i = 0; i < aint.length; i++) {
            byte b0 = dis.readByte();
            aint[i] = new int[b0];

            for (int j = 0; j < b0; j++) {
               aint[i][j] = dis.readShort();
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      return aint;
   }

   public final void onConnectOK(boolean isMain1) {
      if (GameCanvas.currentScreen != GameCanvas.serverScr || !GameCanvas.serverScr.isPaintNewUi) {
         if (isMain1) {
            System.out.println("connect 1 ok");
            ServerListScreen.flagServer = 2;
            Service.gI().setClientType();
            Service service1 = Service.gI();
            return;
         }

         Service service = Service.gI();
         if (Rms.loadRMSInt(Rms.rmsClientType) != -1) {
            mSystem.clientType = Rms.loadRMSInt(Rms.rmsClientType);
         }

         try {
            Res.outz("setType");
            Message message;
            (message = Service.messageNotLogin(Cmd.CLIENT_INFO)).writer().writeByte(mSystem.clientType);
            message.writer().writeByte(mGraphics.zoomLevel);
            message.writer().writeBoolean(false);
            message.writer().writeInt(GameCanvas.w);
            message.writer().writeInt(GameCanvas.h);
            message.writer().writeBoolean(TField.isQwerty);
            message.writer().writeBoolean(GameCanvas.isTouch);
            message.writer().writeUTF(System.getProperty("microedition.platform") + "|2.5.2");
            InputStream inputstream;
            if ((inputstream = service.getClass().getResourceAsStream("res\\info")) != null) {
               inputstream.read((byte[])null);
               message.writer().writeShort(((Object[])null).length);
               message.writer().write((byte[])null);
               Res.err("write " + ((Object[])null).length + "|2.5.2");
            }

            service.session = Session_ME.gI2();
            service.session.sendMessage(message);
            service.session = Session_ME.gI();
            message.cleanup();
         } catch (IOException ioexception) {
            ioexception.printStackTrace();
         }

         service = Service.gI();
      }
   }

   public void messageNotMap(Message msg) {
      try {
         byte b0 = msg.reader().readByte();
         mSystem.println("messageNotMap: cmd:" + b0);
         switch (b0) {
            case Cmd.UPDATE_VERSION:
               GameCanvas.loginScr.saveAccount();
               GameScr.isAutoPlay = false;
               GameScr.canAutoPlay = false;
               LoginScr.isUpdateAll = true;
               LoginScr.isUpdateData = true;
               LoginScr.isUpdateMap = true;
               LoginScr.isUpdateSkill = true;
               LoginScr.isUpdateItem = true;
               GameScr.vsData = msg.reader().readByte();
               GameScr.vsMap = msg.reader().readByte();
               GameScr.vsSkill = msg.reader().readByte();
               GameScr.vsItem = msg.reader().readByte();
               msg.reader().readByte();
               if (GameCanvas.loginScr.isLogin2) {
                  Rms.saveRMSString(Rms.rmsAcc, "");
                  Rms.saveRMSString(Rms.rmsPass, "");
               } else {
                  Rms.saveRMSString(Rms.rmsUserAo + ServerListScreen.ipSelect, "");
               }

               Res.outz("****** DATA VERSION: Server " + GameScr.vsData + " Client " + GameScr.vcData);
               Res.outz("****** MAP VERSION: Server " + GameScr.vsMap + " Client " + GameScr.vcMap);
               Res.outz("****** SKILL VERSION: Server " + GameScr.vsSkill + " Client " + GameScr.vcSkill);
               Res.outz("****** ITEM VERSION: Server " + GameScr.vsItem + " Client " + GameScr.vcItem);
               if (GameScr.vsData != GameScr.vcData) {
                  Res.outz("send update data");
                  GameScr.isLoadAllData = false;
                  Service.gI().updateData();
               } else {
                  try {
                     LoginScr.isUpdateData = false;
                  } catch (Exception exception6) {
                     exception6.printStackTrace();
                     GameScr.vcData = -1;
                     Service.gI().updateData();
                  }
               }

               if (GameScr.vsMap != GameScr.vcMap) {
                  GameScr.isLoadAllData = false;
                  Service.gI().updateMap();
               } else {
                  try {
                     if (!GameScr.isLoadAllData) {
                        createMap(new DataInputStream(new ByteArrayInputStream(Rms.loadRMS("NRmap"))));
                     }

                     LoginScr.isUpdateMap = false;
                  } catch (Exception exception5) {
                     GameScr.vcMap = -1;
                     Service.gI().updateMap();
                  }
               }

               if (GameScr.vsSkill != GameScr.vcSkill) {
                  GameScr.isLoadAllData = false;
                  Service.gI().updateSkill();
               } else {
                  try {
                     if (!GameScr.isLoadAllData) {
                        onMessage(new DataInputStream(new ByteArrayInputStream(Rms.loadRMS("NRskill"))));
                     }

                     LoginScr.isUpdateSkill = false;
                  } catch (Exception exception4) {
                     GameScr.vcSkill = -1;
                     Service.gI().updateSkill();
                  }
               }

               if (GameScr.vsItem != GameScr.vcItem) {
                  GameScr.isLoadAllData = false;
                  Service.gI().updateItem();
               } else {
                  try {
                     DataInputStream datainputstream1 = new DataInputStream(new ByteArrayInputStream(Rms.loadRMS("NRitem0")));
                     this.loadItemNew(datainputstream1, false);
                     datainputstream1 = new DataInputStream(new ByteArrayInputStream(Rms.loadRMS("NRitem1")));
                     this.loadItemNew(datainputstream1, false);
                     datainputstream1 = new DataInputStream(new ByteArrayInputStream(Rms.loadRMS("NRitem100")));
                     this.loadItemNew(datainputstream1, false);
                     LoginScr.isUpdateItem = false;
                  } catch (Exception exception3) {
                     GameScr.vcItem = -1;
                     Service.gI().updateItem();
                  }

                  try {
                     byte[] abyte2;
                     if ((abyte2 = Rms.loadRMS("NRitem101")) != null) {
                        DataInputStream datainputstream2 = new DataInputStream(new ByteArrayInputStream(abyte2));
                        this.loadItemNew(datainputstream2, false);
                     }
                  } catch (Exception exception2) {
                  }
               }

               System.out.println("3>>>readOk:isLoadAllData: " + GameScr.isLoadAllData);
               if (!GameScr.isLoadAllData) {
                  GameScr.gI();
                  GameScr.readOk();
               } else {
                  Service.gI().clientOk();
               }

               b0 = msg.reader().readByte();
               Res.outz("CAPTION LENT= " + b0);
               GameScr.exps = new long[b0];

               for (int i = 0; i < GameScr.exps.length; i++) {
                  GameScr.exps[i] = msg.reader().readLong();
               }
            case 5:
            case Cmd.REQUEST_SKILL:
            case Cmd.REQUEST_NPCTEMPLATE:
            case Cmd.REQUEST_NPCPLAYER:
            case Cmd.CLIENT_OK:
            case Cmd.CLIENT_OK_INMAP:
            case Cmd.UPDATE_VERSION_OK:
            case 19:
            case Cmd.CREATE_CLAN:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case Cmd.CONVERT_UPGRADE:
            case Cmd.INVITE_CLANDUN:
            default:
               break;
            case Cmd.UPDATE_MAP:
               Res.outz("GET UPDATE_MAP " + msg.reader().available() + " bytes");
               msg.reader().mark(100000);
               createMap(msg.reader());
               msg.reader().reset();
               byte[] abyte = new byte[msg.reader().available()];
               msg.reader().readFully(abyte);
               Rms.saveRMS("NRmap", abyte);
               abyte = new byte[]{GameScr.vcMap};
               Rms.saveRMS("NRmapVersion", abyte);
               Res.outz("GET UPDATE_MAP NRmapVersion:" + abyte);
               LoginScr.isUpdateMap = false;
               GameScr.gI();
               GameScr.readOk();
               break;
            case Cmd.UPDATE_SKILL:
               Res.outz("GET UPDATE_SKILL " + msg.reader().available() + " bytes");
               msg.reader().mark(100000);
               onMessage(msg.reader());
               msg.reader().reset();
               byte[] abyte1 = new byte[msg.reader().available()];
               msg.reader().readFully(abyte1);
               Rms.saveRMS("NRskill", abyte1);
               abyte1 = new byte[]{GameScr.vcSkill};
               Rms.saveRMS("NRskillVersion", abyte1);
               LoginScr.isUpdateSkill = false;
               GameScr.gI();
               GameScr.readOk();
               break;
            case Cmd.UPDATE_ITEM:
               Res.outz("GET UPDATE_ITEM " + msg.reader().available() + " bytes");
               DataInputStream datainputstream = msg.reader();
               Controller controller = this;

               try {
                  controller.loadItemNew(datainputstream, true);
               } catch (Exception exception1) {
                  exception1.printStackTrace();
               }
               break;
            case Cmd.REQUEST_MAPTEMPLATE:
               try {
                  Char.isLoadingMap = true;
                  Res.outz("REQUEST MAP TEMPLATE");
                  GameCanvas.isLoading = true;
                  TileMap.maps = null;
                  TileMap.types = null;
                  System.gc();
                  TileMap.tmw = msg.reader().readByte();
                  TileMap.tmh = msg.reader().readByte();
                  TileMap.maps = new int[TileMap.tmw * TileMap.tmh];
                  Res.outz("Cmd.REQUEST_MAPTEMPLATE=10  w|H= " + TileMap.tmw + "|" + TileMap.tmh + "\n Dien Tich = " + TileMap.tmw * TileMap.tmh);

                  for (int j = 0; j < TileMap.maps.length; j++) {
                     int short1;
                     if ((short1 = msg.reader().readByte()) < 0) {
                        short1 += 256;
                     }

                     TileMap.maps[j] = (char)short1;
                  }

                  TileMap.types = new int[TileMap.maps.length];
                  nro.hook.core.Diag.template(this.messWait != null); // Control Manager: Chẩn đoán màn hình
                  msg = this.messWait;
                  this.loadInfoMap(msg);

                  try {
                     TileMap.isMapDouble = msg.reader().readByte() != 0;
                  } catch (Exception exception) {
                  }
               } catch (Exception exception7) {
                  exception7.printStackTrace();
               }

               msg.cleanup();
               this.messWait.cleanup();
               msg = this.messWait = null;
               break;
            case Cmd.INPUT_CARD:
               MoneyCharge.gI().switchToMe();
               break;
            case Cmd.CLEAR_TASK:
               Char.myCharz();
               Char.clearTask();
               break;
            case Cmd.CHANGE_NAME:
               GameCanvas.isLoading = false;
               GameCanvas.endDlg();
               Integer integer = new Integer(msg.reader().readInt());
               ((InputDlg)null).show(mResources.charNeedRename, new Command(mResources.OK, GameCanvas.instance, 88829, integer), 0);
               break;
            case Cmd.UPDATE_PK:
               Char.myCharz().cPk = msg.reader().readByte();
               GameScr.info1.addInfo(mResources.yourPkPointIs + " " + Char.myCharz().cPk, 0);
               break;
            case 35:
               GameCanvas.endDlg();
               GameScr.gI().resetButton();
               GameScr.info1.addInfo(msg.reader().readUTF(), 0);
               break;
            case Cmd.ME_LOAD_ACTIVE:
               GameScr.loadMeActive = msg.reader().readByte();
               Res.outz("load Me Active: " + GameScr.loadMeActive);
         }
      } catch (Exception exception8) {
      } finally {
         if (msg != null) {
            msg.cleanup();
         }
      }
   }

   public final void onConnectionFail(boolean isMain1) {
      if (!isMain1) {
         if (GameCanvas.currentScreen == GameCanvas.serverScreen && ServerListScreen.isGetData && !Service.reciveFromMainSession) {
            ServerListScreen.flagServer = 0;
            GameCanvas.serverScreen.cancel();
         }

         mSystem.onConnectionFail(isMain1);
      } else {
         mSystem.onConnectionFail(isMain1);
      }
   }

   public void loadItemNew(DataInputStream d, boolean isSaveRMS) {
      try {
         d.mark(1000000);
         GameScr.vcItem = d.readByte();
         short short1 = d.readByte();
         mSystem.println(">>loadItemNew:  type:" + short1);
         if (short1 == 0) {
            GameScr.gI().iOptionTemplates = new ItemOptionTemplate[d.readShort()];

            for (int i = 0; i < GameScr.gI().iOptionTemplates.length; i++) {
               GameScr.gI().iOptionTemplates[i] = new ItemOptionTemplate();
               GameScr.gI().iOptionTemplates[i].id = i;
               GameScr.gI().iOptionTemplates[i].name = d.readUTF();
               GameScr.gI();
               d.readByte();
            }

            try {
               short1 = d.readShort();

               for (int j = 0; j < short1; j++) {
                  short short2 = d.readShort();
                  GameScr.gI().iOptionTemplates[short2].type = d.readUnsignedByte();
               }
            } catch (Exception exception1) {
            }

            if (isSaveRMS) {
               d.reset();
               byte[] abyte = new byte[d.available()];
               d.readFully(abyte);
               Rms.saveRMS("NRitem0", abyte);
               return;
            }
         } else if (short1 == 1) {
            ItemTemplates.itemTemplate.clear();
            short1 = d.readShort();

            for (int k = 0; k < short1; k++) {
               ItemTemplates.add(
                  new ItemTemplate(
                     (short)k, d.readByte(), d.readByte(), d.readUTF(), d.readUTF(), d.readByte(), d.readInt(), d.readShort(), d.readShort(), d.readBoolean()
                  )
               );
            }

            if (isSaveRMS) {
               d.reset();
               byte[] abyte1 = new byte[d.available()];
               d.readFully(abyte1);
               Rms.saveRMS("NRitem1", abyte1);
               byte[] abyte4 = new byte[]{GameScr.vcItem};
               Rms.saveRMS("NRitemVersion", abyte4);
               return;
            }
         } else if (short1 != 2) {
            if (short1 == 100) {
               Char.partAnimFrames = readArrHead(d);
               if (isSaveRMS) {
                  d.reset();
                  byte[] abyte2 = new byte[d.available()];
                  d.readFully(abyte2);
                  Rms.saveRMS("NRitem100", abyte2);
                  return;
               }
            } else if (short1 == 101) {
               try {
                  Char.flyAnimHeadIds = new short[short1 = d.readShort()];

                  for (int l = 0; l < short1; l++) {
                     short short3 = d.readShort();
                     Char.flyAnimHeadIds[l] = short3;
                  }

                  if (isSaveRMS) {
                     d.reset();
                     byte[] abyte3 = new byte[d.available()];
                     d.readFully(abyte3);
                     Rms.saveRMS("NRitem101", abyte3);
                     return;
                  }
               } catch (Exception exception) {
                  Char.flyAnimHeadIds = new short[0];
                  return;
               }
            }
         }
      } catch (Exception exception2) {
         exception2.printStackTrace();
      }
   }

   public static void readFrameNewBoss(Message msg, int mobTemplateId) {
      try {
         byte b0;
         int[][] aint = new int[b0 = msg.reader().readByte()][];

         for (int i = 0; i < b0; i++) {
            byte b1 = msg.reader().readByte();
            aint[i] = new int[b1];

            for (int j = 0; j < b1; j++) {
               aint[i][j] = msg.reader().readByte();
            }
         }

         frameNewBoss.put(String.valueOf(mobTemplateId), aint);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public static void loadCurrMap(byte teleportType) {
      Res.outz("is loading map = " + Char.isLoadingMap);
      GameScr.gI().auto = 0;
      GameScr.isAutoPlaySuspended = false;
      CreateCharScr.instance = null;
      GameScr.info1.isUpdate = false;
      GameScr.info2.isUpdate = false;
      GameScr.lockTick = 0;
      GameCanvas.panel.isShow = false;
      SoundMn.gI();
      if (!GameScr.isLoadAllData && !CreateCharScr.isCreateChar) {
         GameScr.gI().readPart();
      }

      GameScr.loadCamera(teleportType == 1 ? Char.myCharz().cx : -1, teleportType == 0 ? -1 : 0);
      TileMap.loadTileImage();
      TileMap.loadMap(TileMap.tileID);
      Res.outz("LOAD GAMESCR 2");
      Char.myCharz().cvx = 0;
      Char.myCharz().statusMe = 4;
      Char.myCharz().currentMovePoint = null;
      Char.myCharz().mobFocus = null;
      Char.myCharz().charFocus = null;
      Char.myCharz().npcFocus = null;
      Char.myCharz().itemFocus = null;
      Char.myCharz().skillPaint = null;
      Char.myCharz().setHeldByMabu(false);
      Char.myCharz().skillPaintRandomPaint = null;
      GameCanvas.clearAllPointerEvent();
      if (Char.myCharz().cy >= TileMap.pxh - 100) {
         Char.myCharz().isFlyUp = true;
         Char c0 = Char.myCharz();
         c0.cx = c0.cx + Res.abs(Res.random(0, 80));
         Service.gI().charMove();
      }

      GameScr.gI().loadGameScr();
      GameCanvas.loadBG(TileMap.bgID);
      Char.isLockKey = false;

      for (int i = 0; i < Char.myCharz().vEffChar.size(); i++) {
         Char.myCharz().vEffChar.elementAt(i);
      }

      GameCanvas.clearKeyHold();
      GameCanvas.clearKeyPressed();
      GameScr.gI().dHP = Char.myCharz().cHP;
      GameScr.gI().dMP = Char.myCharz().cMP;
      Char.ischangingMap = false;
      GameScr.gI().switchToMe();
      if (Char.myCharz().cy <= 10 && teleportType != 0 && teleportType != 2) {
         int j = teleportType == 1 ? Char.myCharz().cgender : teleportType;
         Teleport.addTeleport(new Teleport(Char.myCharz().cx, Char.myCharz().cy, Char.myCharz().head, Char.myCharz().cdir, 1, true, j));
         Char.myCharz().isTeleport = true;
      }

      if (teleportType == 2) {
         Char.myCharz().show();
      }

      if (GameScr.gI().isRongThanXuatHien) {
         if (TileMap.mapID == GameScr.gI().mapRongThan && TileMap.zoneID == GameScr.gI().zoneRongThan) {
            GameScr.gI().callRongThan(GameScr.gI().rongThanX, GameScr.gI().rongThanY);
         }

         if (mGraphics.zoomLevel >= 1) {
            GameScr.gI().doiMauTroi();
         }
      }

      InfoDlg.hide();
      InfoDlg.show(TileMap.mapName, mResources.zone + " " + TileMap.zoneID, 30);
      GameCanvas.endDlg();
      GameCanvas.isLoading = false;
      Hint.clickMob();
      Hint.clickNpc();
      GameCanvas.loadMapStep = 2;
      GameCanvas.loadMapStepTime = mSystem.currentTimeMillis() + 1000L;
   }

   public void readViewCharItemInfo(Message msg) {
      try {
         int i = msg.reader().readUnsignedByte();
         Item item;
         (item = GameScr.currentCharViewInfo.arrItemBody[i]).saleCoinLock = msg.reader().readInt();
         item.sys = msg.reader().readByte();
         item.options = new MyVector("item.options");

         ItemOption itemoption;
         try {
            while ((itemoption = readItemOption(msg)) != null) {
               item.options.addElement(itemoption);
            }
         } catch (Exception exception) {
         }
      } catch (Exception exception1) {
         exception1.printStackTrace();
      }
   }

   public static void readOptExtra(byte type, Message msg) {
      try {
         if (type == 127) {
            GameCanvas.endDlg();
            String s;
            ServerListScreen.getServerList(ServerListScreen.linkDefault = s = msg.reader().readUTF());
            nro.ManagerHook.onServerList(); // Control Manager: a server list from the server
            Res.outz(">>>>read.isEXTRA_LINK " + s);
            byte b0 = msg.reader().readByte();
            Res.outz(">>>>read.isEXTRA_LINK  numSv: " + b0);
            if (b0 > 0) {
               ServerListScreen.typeClass = new byte[b0];
               ServerListScreen.listChar = new Char[b0];

               for (int i = 0; i < b0; i++) {
                  ServerListScreen.typeClass[i] = msg.reader().readByte();
                  Res.outz(ServerListScreen.nameServer[i] + ">>>>read.isEXTRA_LINK  typeClass: " + ServerListScreen.typeClass[i]);
                  if (ServerListScreen.typeClass[i] >= 0) {
                     ServerListScreen.hasExtraChar = true;
                     ServerListScreen.listChar[i] = new Char();
                     ServerListScreen.listChar[i].cgender = ServerListScreen.typeClass[i];
                     ServerListScreen.listChar[i].head = msg.reader().readShort();
                     ServerListScreen.listChar[i].body = msg.reader().readShort();
                     ServerListScreen.listChar[i].leg = msg.reader().readShort();
                     ServerListScreen.listChar[i].bag = msg.reader().readShort();
                     ServerListScreen.listChar[i].cName = msg.reader().readUTF();
                  }
               }
            }

            ServerListScreen.saveExtraLink();
            ServerListScreen.isWait = false;
            Char.isLoadingMap = false;
            LoginScr.isContinueToLogin = false;
            ServerListScreen.waitToLogin = false;
            boolean flag1 = false;
            boolean flag = false;

            try {
               if (!Rms.loadRMSString(Rms.rmsAcc).equals("")) {
                  flag1 = true;
               }

               if (!Rms.loadRMSString(Rms.rmsUserAo + ServerListScreen.ipSelect).equals("")) {
                  flag = true;
               }
            } catch (Exception exception) {
            }

            if (!ServerListScreen.hasExtraChar && !flag1 && !flag) {
               ServerListScreen.loginSelectedServer();
               return;
            }

            if (Rms.loadRMSInt(ServerListScreen.rmsSvSelect) == -1) {
               ServerScr.onlyShowPlayedServers = false;
               GameCanvas.serverScr.switchToMe();
               return;
            }

            ServerListScreen.setIpSelect(Rms.loadRMSInt(ServerListScreen.rmsSvSelect), false);
            if (ServerListScreen.listChar != null && ServerListScreen.listChar[ServerListScreen.ipSelect] != null) {
               GameCanvas.selectCharScr.initSelectChar(ServerListScreen.listChar[ServerListScreen.ipSelect]);
               return;
            }

            ServerListScreen.loginSelectedServer();
            return;
         }
      } catch (Exception exception1) {
         Res.outz(">>>>read.isEXTRA_LINK  errr:");
         GameCanvas.serverScr.switchToMe();
      }
   }

   public static void messageNotLogin(Message msg) {
      try {
         switch (msg.reader().readByte()) {
            case 2:
               ServerListScreen.getServerList(ServerListScreen.linkDefault = msg.reader().readUTF());
               nro.ManagerHook.onServerList(); // Control Manager: a server list from the server

               try {
                  Panel.canNapTien = msg.reader().readByte() == 1;
               } catch (Exception exception) {
               }

               isGetClientInfo = true;
               return;
         }
      } catch (Exception exception1) {
         exception1.printStackTrace();
      } finally {
         if (msg != null) {
            msg.cleanup();
         }
      }
   }

   public void loadInfoMap(Message msg) {
      try {
         Res.outz("123 char= " + Char.myCharz() == null ? "null" : "!null");
         Char c0 = Char.myCharz();
         Char c1 = Char.myCharz();
         Char.myCharz();
         c0.cx = c1.cxSend = msg.reader().readShort();
         c0 = Char.myCharz();
         c1 = Char.myCharz();
         Char.myCharz();
         c0.cy = c1.cySend = msg.reader().readShort();
         Char.myCharz().xSd = Char.myCharz().cx;
         Char.myCharz().ySd = Char.myCharz().cy;
         Res.outz(
            "head= "
               + Char.myCharz().head
               + " body= "
               + Char.myCharz().body
               + " left= "
               + Char.myCharz().leg
               + " x= "
               + Char.myCharz().cx
               + " y= "
               + Char.myCharz().cy
               + " chung toc= "
               + Char.myCharz().cgender
         );
         if (Char.myCharz().cx >= 0 && Char.myCharz().cx <= 100) {
            Char.myCharz().cdir = 1;
         } else if (Char.myCharz().cx >= TileMap.tmw - 100 && Char.myCharz().cx <= TileMap.tmw) {
            Char.myCharz().cdir = -1;
         }

         byte b0 = msg.reader().readByte();
         Res.outz("vGo size= " + b0);
         if (!GameScr.info1.isDone) {
            GameScr.info1.cmx = Char.myCharz().cx - GameScr.cmx;
            GameScr.info1.cmy = Char.myCharz().cy - GameScr.cmy;
         }

         for (int i = 0; i < b0; i++) {
            new Waypoint(
               msg.reader().readShort(),
               msg.reader().readShort(),
               msg.reader().readShort(),
               msg.reader().readShort(),
               msg.reader().readBoolean(),
               msg.reader().readBoolean(),
               msg.reader().readUTF()
            );
         }

         b0 = msg.reader().readByte();
         Mob.newMob.removeAllElements();

         for (byte b1 = 0; b1 < b0; b1++) {
            Mob mob;
            (mob = new Mob(
                  b1,
                  msg.reader().readBoolean(),
                  msg.reader().readBoolean(),
                  msg.reader().readBoolean(),
                  msg.reader().readBoolean(),
                  msg.reader().readBoolean(),
                  msg.reader().readShort(),
                  msg.reader().readByte(),
                  msg.reader().readLong(),
                  msg.reader().readByte(),
                  msg.reader().readLong(),
                  msg.reader().readShort(),
                  msg.reader().readShort(),
                  msg.reader().readByte(),
                  msg.reader().readByte()
               ))
               .xSd = mob.x;
            mob.ySd = mob.y;
            mob.isBoss = msg.reader().readBoolean();
            if (Mob.arrMobTemplate[mob.templateId].type != 0) {
               if (b1 % 3 == 0) {
                  mob.dir = -1;
               } else {
                  mob.dir = 1;
               }

               mob.x += 10 - b1 % 20;
            }

            mob.isMobMe = false;
            BigBoss bigboss = null;
            BachTuoc bachtuoc = null;
            BigBoss2 bigboss2 = null;
            NewBoss newboss = null;
            if (mob.templateId == 70) {
               bigboss = new BigBoss(b1, (short)mob.x, (short)mob.y, 70, mob.hp, mob.maxHp, mob.sys);
            }

            if (mob.templateId == 71) {
               bachtuoc = new BachTuoc(b1, (short)mob.x, (short)mob.y, 71, mob.hp, mob.maxHp);
            }

            if (mob.templateId == 72) {
               bigboss2 = new BigBoss2(b1, (short)mob.x, (short)mob.y, 72, mob.hp, mob.maxHp);
            }

            if (mob.isBoss) {
               newboss = new NewBoss(b1, (short)mob.x, (short)mob.y, mob.templateId, mob.hp, mob.maxHp);
            }

            if (newboss != null) {
               GameScr.vMob.addElement(newboss);
            } else if (bigboss != null) {
               GameScr.vMob.addElement(bigboss);
            } else if (bachtuoc != null) {
               GameScr.vMob.addElement(bachtuoc);
            } else if (bigboss2 != null) {
               GameScr.vMob.addElement(bigboss2);
            } else {
               GameScr.vMob.addElement(mob);
            }
         }

         if (Char.myCharz().mobMe != null && GameScr.findMobInMap(Char.myCharz().mobMe.mobId) == null) {
            Char.myCharz().mobMe.getData();
            Char.myCharz().mobMe.x = Char.myCharz().cx;
            Char.myCharz().mobMe.y = Char.myCharz().cy - 40;
            GameScr.vMob.addElement(Char.myCharz().mobMe);
         }

         msg.reader().readByte();
         b0 = msg.reader().readByte();
         Res.outz("NPC size= " + b0);

         for (int i1 = 0; i1 < b0; i1++) {
            byte b2 = msg.reader().readByte();
            short short5 = msg.reader().readShort();
            short short8 = msg.reader().readShort();
            byte b3 = msg.reader().readByte();
            Res.outz("tempalte = " + b3);
            short short13 = msg.reader().readShort();
            Res.outz("1");
            if (b3 != 6) {
               Res.outz("2");
               if (Char.myCharz().taskMaint.taskId < 7 || Char.myCharz().taskMaint.taskId == 7 && Char.myCharz().taskMaint.index <= 1) {
                  if (b3 == 7 || b3 == 8 || b3 == 9) {
                     continue;
                  }

                  Res.outz("3");
               }

               if (Char.myCharz().taskMaint.taskId >= 6 || b3 != 16) {
                  if (b3 == 4) {
                     GameScr.gI().magicTree = new MagicTree(i1, b2, short5, short8, b3, short13);
                     Service.gI().magicTree((byte)2);
                     GameScr.vNpc.addElement(GameScr.gI().magicTree);
                     Res.outz("5");
                  } else {
                     Npc npc = new Npc(i1, b2, short5, short8 + 3, b3, short13);
                     GameScr.vNpc.addElement(npc);
                     Res.outz("6");
                  }
               }
            }
         }

         b0 = msg.reader().readByte();
         Res.outz("item size = " + b0);

         for (int j1 = 0; j1 < b0; j1++) {
            short short2 = msg.reader().readShort();
            short short6 = msg.reader().readShort();
            short short9 = msg.reader().readShort();
            short short11 = msg.reader().readShort();
            int i3 = msg.reader().readInt();
            short short14 = 0;
            if (i3 == -2) {
               short14 = msg.reader().readShort();
            }

            ItemMap itemmap = new ItemMap(i3, short2, short6, short9, short11, short14);
            boolean flag = false;

            for (int j = 0; j < GameScr.vItemMap.size(); j++) {
               if (((ItemMap)GameScr.vItemMap.elementAt(j)).itemMapID == itemmap.itemMapID) {
                  flag = true;
                  break;
               }
            }

            if (!flag) {
               GameScr.vItemMap.addElement(itemmap);
            }
         }

         TileMap.vCurrItem.removeAllElements();
         if (mGraphics.zoomLevel == 1) {
            BgItem.clearHashTable();
         }

         BgItem.vKeysNew.removeAllElements();
         if (GameCanvas.lowGraphic
            && (!GameCanvas.lowGraphic || !TileMap.isVoDaiMap())
            && TileMap.mapID != 45
            && TileMap.mapID != 46
            && TileMap.mapID != 47
            && TileMap.mapID != 48
            && TileMap.mapID != 120
            && TileMap.mapID != 128
            && TileMap.mapID != 170
            && TileMap.mapID != 49) {
            short short1 = msg.reader().readShort();

            for (int j2 = 0; j2 < short1; j2++) {
               msg.reader().readShort();
               msg.reader().readShort();
               msg.reader().readShort();
            }

            short short4 = msg.reader().readShort();

            for (int l2 = 0; l2 < short4; l2++) {
               msg.reader().readUTF();
               msg.reader().readUTF();
            }
         } else {
            int k1 = msg.reader().readShort();

            for (int l1 = 0; l1 < k1; l1++) {
               short short7 = msg.reader().readShort();
               short short10 = msg.reader().readShort();
               short short12 = msg.reader().readShort();
               if (TileMap.getBIById(short7) != null) {
                  BgItem bgitem = TileMap.getBIById(short7);
                  BgItem bgitem1;
                  (bgitem1 = new BgItem()).id = short7;
                  bgitem1.idImage = bgitem.idImage;
                  bgitem1.dx = bgitem.dx;
                  bgitem1.dy = bgitem.dy;
                  bgitem1.x = short10 * TileMap.size;
                  bgitem1.y = short12 * TileMap.size;
                  bgitem1.layer = bgitem.layer;
                  if (TileMap.isExistMoreOne(bgitem1.id)) {
                     bgitem1.trans = l1 % 2 == 0 ? 0 : 2;
                     if (TileMap.mapID == 45) {
                        bgitem1.trans = 0;
                     }
                  }

                  if (!BgItem.imgNew.containsKey(String.valueOf(bgitem1.idImage))) {
                     if (mGraphics.zoomLevel == 1) {
                        Image image;
                        if ((image = mSystem.loadImage("/mapBackGround/" + bgitem1.idImage + ".png")) == null) {
                           image = Image.createRGBImage(new int[]{-2013265920}, 1, 1, true);
                           Session_ME.gI2().isConnected();
                           Service.gI().getBgTemplate(bgitem1.idImage);
                        }

                        BgItem.imgNew.put(String.valueOf(bgitem1.idImage), image);
                     } else {
                        boolean flag3 = false;
                        byte[] abyte;
                        if ((abyte = Rms.loadRMS(mGraphics.zoomLevel + "bgItem" + bgitem1.idImage)) != null) {
                           if (BgItem.newSmallVersion != null) {
                              Res.outz("Small  last= " + abyte.length % 127 + "new Version= " + BgItem.newSmallVersion[bgitem1.idImage]);
                              if (abyte.length % 127 != BgItem.newSmallVersion[bgitem1.idImage]) {
                                 flag3 = true;
                              }
                           }

                           if (!flag3) {
                              Image image1;
                              if ((image1 = Image.createImage(abyte, 0, abyte.length)) != null) {
                                 BgItem.imgNew.put(String.valueOf(bgitem1.idImage), image1);
                              } else {
                                 boolean flag1 = true;
                              }
                           }
                        } else {
                           boolean flag2 = true;
                        }

                        if (flag3) {
                           Image image2;
                           if ((image2 = mSystem.loadImage("/mapBackGround/" + bgitem1.idImage + ".png")) == null) {
                              image2 = Image.createRGBImage(new int[]{-2013265920}, 1, 1, true);
                              Service.gI().getBgTemplate(bgitem1.idImage);
                           }

                           BgItem.imgNew.put(String.valueOf(bgitem1.idImage), image2);
                        }
                     }

                     BgItem.vKeysLast.addElement(String.valueOf(bgitem1.idImage));
                  }

                  if (!BgItem.isExistKeyNews(String.valueOf(bgitem1.idImage))) {
                     BgItem.vKeysNew.addElement(String.valueOf(bgitem1.idImage));
                  }

                  TileMap.vCurrItem.addElement(bgitem1);
               }
            }

            for (int i2 = 0; i2 < BgItem.vKeysLast.size(); i2++) {
               String s;
               if (!BgItem.isExistKeyNews(s = (String)BgItem.vKeysLast.elementAt(i2))) {
                  BgItem.imgNew.remove(s);
                  if (BgItem.imgNew.containsKey(s + "blend" + 1)) {
                     BgItem.imgNew.remove(s + "blend" + 1);
                  }

                  if (BgItem.imgNew.containsKey(s + "blend" + 3)) {
                     BgItem.imgNew.remove(s + "blend" + 3);
                  }

                  BgItem.vKeysLast.removeElementAt(i2);
                  i2--;
               }
            }

            BackgroudEffect.isFog = false;
            BackgroudEffect.nCloud = 0;
            EffecMn.vEff.removeAllElements();
            BackgroudEffect.vBgEffect.removeAllElements();
            Effect.vNewEff.removeAllElements();
            short short3 = msg.reader().readShort();
            System.out.println("nKey= " + short3);

            for (int k2 = 0; k2 < short3; k2++) {
               String s1 = msg.reader().readUTF();
               String s2 = msg.reader().readUTF();
               System.out.println("key= " + s1 + " value= " + s2 + "--------------------------------------------------------------------");
               String s3 = s1;
               if (s1.equals("eff")) {
                  if (Panel.graphics <= 0) {
                     String[] astring = Res.split(s2, ".", 0);
                     int j3 = Integer.parseInt(astring[0]);
                     int k3 = Integer.parseInt(astring[1]);
                     int l3 = Integer.parseInt(astring[2]);
                     int k = Integer.parseInt(astring[3]);
                     int l;
                     if (astring.length <= 4) {
                        k1 = -1;
                        l = 1;
                     } else {
                        k1 = Integer.parseInt(astring[4]);
                        l = Integer.parseInt(astring[5]);
                     }

                     Effect effect = new Effect(j3, l3, k, k3, k1, l);
                     if (astring.length > 6) {
                        effect.typeEff = Integer.parseInt(astring[6]);
                        if (astring.length > 7) {
                           effect.indexFrom = Integer.parseInt(astring[7]);
                           effect.indexTo = Integer.parseInt(astring[8]);
                        }
                     }

                     EffecMn.addEff(effect);
                  }
               } else if (s3.equals("beff") && Panel.graphics <= 1) {
                  BackgroudEffect.addEffect(Integer.parseInt(s2));
               }
            }
         }

         TileMap.bgType = msg.reader().readByte();
         loadCurrMap(msg.reader().readByte());
      } catch (Exception exception) {
         Res.err(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> Loadmap khong thanh cong");
         nro.hook.core.Diag.mapFailed(exception); // Control Manager: Chẩn đoán màn hình
         exception.printStackTrace();
         GameCanvas.resetToLoginScr();
         ServerListScreen.waitToLogin = true;
         GameCanvas.endDlg();
         loadCurrMap((byte)0);
         Service.gI().finishLoadMap();
         Char.isLoadingMap = false;
      }

      GameCanvas.isLoading = false;
      Res.err(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> Loadmap thanh cong");
      nro.hook.core.EventBus.post(nro.hook.core.EventBus.MAP_READY, 0, 0, null); // Control Manager: event for the game thread
      nro.hook.core.Diag.mapReady(); // Control Manager: Chẩn đoán màn hình
   }

   public final void onDisconnected(boolean isMain1) {
      if (!isMain1) {
         if (GameCanvas.currentScreen == GameCanvas.serverScreen && !Service.reciveFromMainSession) {
            GameCanvas.serverScreen.cancel();
         }

         if (GameCanvas.currentScreen != GameCanvas.loginScr || Service.reciveFromMainSession) {
            return;
         }
      }

      mSystem.onDisconnected(isMain1);
   }

   public void messageSubCommand(Message msg) {
      try {
         int i = msg.reader().readByte();
         Res.outz("sub: " + i);
         switch (i) {
            case Cmd.LOGIN:
               RadarScr.list = new MyVector("");
               Teleport.vTeleport.removeAllElements();
               GameScr.vCharInMap.removeAllElements();
               GameScr.vItemMap.removeAllElements();
               Char.vItemTime.removeAllElements();
               GameScr.loadImg();
               GameScr.currentCharViewInfo = Char.myCharz();
               Char.myCharz().charID = msg.reader().readInt();
               Char.myCharz().ctaskId = msg.reader().readByte();
               Char.myCharz().cgender = msg.reader().readByte();
               Char.myCharz().head = msg.reader().readShort();
               Res.outz("Char head = " + Char.myCharz().head + "+++++++++++++++++++++++++++++++++");
               Char.myCharz().cName = msg.reader().readUTF();
               Char.myCharz().cPk = msg.reader().readByte();
               Char.myCharz().cTypePk = msg.reader().readByte();
               Char.myCharz().cPower = msg.reader().readLong();
               Char.myCharz().applyCharLevelPercent();
               Char.myCharz().eff5BuffHp = msg.reader().readShort();
               Char.myCharz().eff5BuffMp = msg.reader().readShort();
               Char.myCharz().nClass = GameScr.nClass[msg.reader().readByte()];
               Char.myCharz().vSkill.removeAllElements();
               Char.myCharz().vSkillFight.removeAllElements();
               GameScr.gI().dHP = Char.myCharz().cHP;
               GameScr.gI().dMP = Char.myCharz().cMP;
               byte b0 = msg.reader().readByte();

               for (byte b1 = 0; b1 < b0; b1++) {
                  onMessage(Skills.get(msg.reader().readShort()));
               }

               GameScr.gI();
               GameScr.sortSkill();
               GameScr.gI();
               Char.myCharz().xu = msg.reader().readLong();
               Char.myCharz().luongKhoa = msg.reader().readInt();
               Char.myCharz().luong = msg.reader().readInt();
               Char.myCharz().luongStr = mSystem.numberTostring(Char.myCharz().luong);
               Char.myCharz().luongKhoaStr = mSystem.numberTostring(Char.myCharz().luongKhoa);
               Char.myCharz().xuStr = Res.formatNumber2(Char.myCharz().xu);
               Char.myCharz().arrItemBody = new Item[msg.reader().readByte()];

               try {
                  Char.myCharz().setDefaultPart();

                  for (int i1 = 0; i1 < Char.myCharz().arrItemBody.length; i1++) {
                     short short1;
                     if ((short1 = msg.reader().readShort()) != -1) {
                        ItemTemplate itemtemplate;
                        byte b2 = (itemtemplate = ItemTemplates.get(short1)).type;
                        Char.myCharz().arrItemBody[i1] = new Item();
                        Char.myCharz().arrItemBody[i1].template = itemtemplate;
                        Char.myCharz().arrItemBody[i1].quantity = msg.reader().readInt();
                        Char.myCharz();
                        msg.reader().readUTF();
                        Char.myCharz();
                        msg.reader().readUTF();
                        int k2 = msg.reader().readUnsignedByte();
                        Res.outz("option size= " + k2);
                        if (k2 != 0) {
                           Char.myCharz().arrItemBody[i1].itemOption = new ItemOption[k2];

                           for (int l2 = 0; l2 < Char.myCharz().arrItemBody[i1].itemOption.length; l2++) {
                              ItemOption itemoption2;
                              if ((itemoption2 = readItemOption(msg)) != null) {
                                 Char.myCharz().arrItemBody[i1].itemOption[l2] = itemoption2;
                              }
                           }
                        }

                        if (b2 == 0) {
                           Res.outz("toi day =======================================" + Char.myCharz().body);
                           Char.myCharz().body = Char.myCharz().arrItemBody[i1].template.part;
                        } else if (b2 == 1) {
                           Char.myCharz().leg = Char.myCharz().arrItemBody[i1].template.part;
                           Res.outz("toi day =======================================" + Char.myCharz().leg);
                        }
                     }
                  }
               } catch (Exception exception4) {
                  exception4.printStackTrace();
               }

               Char.myCharz().arrItemBag = new Item[msg.reader().readByte()];
               GameScr.hpPotion = 0;
               GameScr.hasCapsuleSpecial = false;
               GameScr.hasCapsuleNormal = false;

               for (int j1 = 0; j1 < Char.myCharz().arrItemBag.length; j1++) {
                  short short6;
                  if ((short6 = msg.reader().readShort()) != -1) {
                     Char.myCharz().arrItemBag[j1] = new Item();
                     Char.myCharz().arrItemBag[j1].template = ItemTemplates.get(short6);
                     Char.myCharz().arrItemBag[j1].quantity = msg.reader().readInt();
                     Char.myCharz();
                     msg.reader().readUTF();
                     Char.myCharz();
                     msg.reader().readUTF();
                     Char.myCharz().arrItemBag[j1].indexUI = j1;
                     byte b4;
                     if ((b4 = msg.reader().readByte()) != 0) {
                        Char.myCharz().arrItemBag[j1].itemOption = new ItemOption[b4];

                        for (int j2 = 0; j2 < Char.myCharz().arrItemBag[j1].itemOption.length; j2++) {
                           ItemOption itemoption1;
                           if ((itemoption1 = readItemOption(msg)) != null) {
                              Char.myCharz().arrItemBag[j1].itemOption[j2] = itemoption1;
                              Char.myCharz().arrItemBag[j1].getCompare();
                           }
                        }
                     }

                     if (Char.myCharz().arrItemBag[j1].template.type == 6) {
                        GameScr.hpPotion = GameScr.hpPotion + Char.myCharz().arrItemBag[j1].quantity;
                     }

                     if (short6 == 194) {
                        GameScr.hasCapsuleSpecial = Char.myCharz().arrItemBag[j1].quantity > 0;
                     } else if (short6 == 193 && !GameScr.hasCapsuleSpecial) {
                        GameScr.hasCapsuleNormal = Char.myCharz().arrItemBag[j1].quantity > 0;
                     }
                  }
               }

               Char.myCharz().arrItemBox = new Item[msg.reader().readByte()];
               GameCanvas.panel.hasUse = 0;

               for (int k1 = 0; k1 < Char.myCharz().arrItemBox.length; k1++) {
                  short short7;
                  if ((short7 = msg.reader().readShort()) != -1) {
                     Char.myCharz().arrItemBox[k1] = new Item();
                     Char.myCharz().arrItemBox[k1].template = ItemTemplates.get(short7);
                     Char.myCharz().arrItemBox[k1].quantity = msg.reader().readInt();
                     Char.myCharz();
                     msg.reader().readUTF();
                     Char.myCharz();
                     msg.reader().readUTF();
                     Char.myCharz().arrItemBox[k1].itemOption = new ItemOption[msg.reader().readByte()];

                     for (int i2 = 0; i2 < Char.myCharz().arrItemBox[k1].itemOption.length; i2++) {
                        ItemOption itemoption;
                        if ((itemoption = readItemOption(msg)) != null) {
                           Char.myCharz().arrItemBox[k1].itemOption[i2] = itemoption;
                           Char.myCharz().arrItemBox[k1].getCompare();
                        }
                     }

                     GameCanvas.panel.hasUse++;
                  }
               }

               Char.myCharz().statusMe = 4;
               Rms.loadRMSInt(Char.myCharz().cName + "vci");
               short short5;
               Char.idHead = new short[short5 = msg.reader().readShort()];
               Char.idAvatar = new short[short5];

               for (int l1 = 0; l1 < short5; l1++) {
                  Char.idHead[l1] = msg.reader().readShort();
                  Char.idAvatar[l1] = msg.reader().readShort();
               }

               GameScr.info1.charId[Char.myCharz().cgender][0] = msg.reader().readShort();
               GameScr.info1.charId[Char.myCharz().cgender][1] = msg.reader().readShort();
               GameScr.info1.charId[Char.myCharz().cgender][2] = msg.reader().readShort();
               Char.myCharz().isNhapThe = msg.reader().readByte() == 1;
               GameScr.deltaTime = mSystem.currentTimeMillis() - msg.reader().readInt() * 1000L;
               GameScr.isNewMember = msg.reader().readByte();
               Res.outz("delta time= " + GameScr.deltaTime);
               Service service = Service.gI();
               b0 = (byte)Char.myCharz().cgender;
               Service service1 = service;
               Message message = null;

               try {
                  (message = new Message(Cmd.UPDATE_CAPTION)).writer().writeByte(b0);
                  service1.session.sendMessage(message);
               } catch (Exception exception3) {
                  exception3.printStackTrace();
               } finally {
                  message.cleanup();
               }

               service1 = Service.gI();

               try {
                  Char.myCharz().idAuraEff = msg.reader().readShort();
                  Char.myCharz().idEff_Set_Item = msg.reader().readByte();
                  Char.myCharz().idHat = msg.reader().readShort();
               } catch (Exception exception2) {
               }
               break;
            case Cmd.REGISTER:
               Char.myCharz().nClass = GameScr.nClass[msg.reader().readByte()];
               Char.myCharz().cTiemNang = msg.reader().readLong();
               Char.myCharz().vSkill.removeAllElements();
               Char.myCharz().vSkillFight.removeAllElements();
               Char.myCharz().myskill = null;
               return;
            case Cmd.CLIENT_INFO:
               if (Char.myCharz().statusMe != 14 && Char.myCharz().statusMe != 5) {
                  Char.myCharz().cHP = Char.myCharz().cHPFull;
                  Char.myCharz().cMP = Char.myCharz().cMPFull;
               }

               Char.myCharz().vSkill.removeAllElements();
               Char.myCharz().vSkillFight.removeAllElements();
               byte b3 = msg.reader().readByte();

               for (byte b5 = 0; b5 < b3; b5++) {
                  short short2 = msg.reader().readShort();
                  Res.outz("skidd id my  char= " + short2);
                  onMessage(Skills.get(short2));
               }

               GameScr.gI();
               GameScr.sortSkill();
               return;
            case Cmd.SEND_SMS:
            case Cmd.POTENTIAL_UP:
            case Cmd.SKILL_UP:
            case 18:
            case 20:
            case Cmd.BOX_COIN_OUT:
            case Cmd.REQUEST_ITEM:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case Cmd.USE_BOOK_SKILL:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case Cmd.SAVE_RMS:
            default:
               return;
            case Cmd.REGISTER_IMAGE:
               Char.myCharz().xu = msg.reader().readLong();
               Char.myCharz().luong = msg.reader().readInt();
               Char.myCharz().cHP = msg.reader().readLong();
               Char.myCharz().cMP = msg.reader().readLong();
               Char.myCharz().luongKhoa = msg.reader().readInt();
               Char.myCharz().luongStr = mSystem.numberTostring(Char.myCharz().luong);
               Char.myCharz().luongKhoaStr = mSystem.numberTostring(Char.myCharz().luongKhoa);
               Char.myCharz().xuStr = Res.formatNumber(Char.myCharz().xu);
               return;
            case Cmd.ME_LOAD_HP:
               long j = Char.myCharz().cHP;
               Char.myCharz().cHP = msg.reader().readLong();
               Res.outz("hpgoc  =" + Char.myCharz().cHPGoc + " hp full= " + Char.myCharz().cHPFull);
               if (Char.myCharz().cHP > j && Char.myCharz().cTypePk != 4) {
                  GameScr.startFlyText(
                     "+" + (Char.myCharz().cHP - j) + " " + mResources.hp, Char.myCharz().cx, Char.myCharz().cy - Char.myCharz().ch - 20, 0, -1, 9
                  );
                  SoundMn.gI();
                  if (Char.myCharz().petFollow != null && Char.myCharz().petFollow.smallID == 5003) {
                     MonsterDart.addMonsterDart(
                        Char.myCharz().petFollow.cmx + (Char.myCharz().petFollow.dir == 1 ? 10 : -10),
                        Char.myCharz().petFollow.cmy + 10,
                        true,
                        -1L,
                        -1L,
                        Char.myCharz(),
                        29
                     );
                  }
               }

               if (Char.myCharz().cHP < j) {
                  GameScr.startFlyText(
                     "-" + (j - Char.myCharz().cHP) + " " + mResources.hp, Char.myCharz().cx, Char.myCharz().cy - Char.myCharz().ch - 20, 0, -1, 9
                  );
               }

               Res.outz("curr HP= " + Char.myCharz().cHP);
               GameScr.gI().dHP = Char.myCharz().cHP;
               return;
            case Cmd.ME_LOAD_MP:
               long k = Char.myCharz().cMP;
               Char.myCharz().cMP = msg.reader().readLong();
               if (Char.myCharz().cMP > k) {
                  GameScr.startFlyText(
                     "+" + (Char.myCharz().cMP - k) + " " + mResources.ki, Char.myCharz().cx, Char.myCharz().cy - Char.myCharz().ch - 23, 0, -2, 10
                  );
                  SoundMn.gI();
                  if (Char.myCharz().petFollow != null && Char.myCharz().petFollow.smallID == 5001) {
                     MonsterDart.addMonsterDart(
                        Char.myCharz().petFollow.cmx + (Char.myCharz().petFollow.dir == 1 ? 10 : -10),
                        Char.myCharz().petFollow.cmy + 10,
                        true,
                        -1L,
                        -1L,
                        Char.myCharz(),
                        29
                     );
                  }
               }

               if (Char.myCharz().cMP < k) {
                  GameScr.startFlyText(
                     "-" + (k - Char.myCharz().cMP) + " " + mResources.ki, Char.myCharz().cx, Char.myCharz().cy - Char.myCharz().ch - 23, 0, -2, 10
                  );
               }

               GameScr.gI().dMP = Char.myCharz().cMP;
               return;
            case Cmd.PLAYER_LOAD_ALL:
               Char c0;
               if ((c0 = GameScr.findCharInMap(msg.reader().readInt())) == null) {
                  return;
               }

               c0.clanID = msg.reader().readInt();
               if (c0.clanID == -2) {
                  c0.isCopy = true;
               }

               onMessage(c0, msg);

               try {
                  c0.idAuraEff = msg.reader().readShort();
                  c0.idEff_Set_Item = msg.reader().readByte();
                  c0.idHat = msg.reader().readShort();
                  Effect.addEffData(c0);
               } catch (Exception exception1) {
               }

               return;
            case Cmd.PLAYER_SPEED:
               Char c1;
               if ((c1 = GameScr.findCharInMap(msg.reader().readInt())) == null) {
                  return;
               }

               c1.cspeed = msg.reader().readByte();
               return;
            case Cmd.PLAYER_LOAD_LEVEL:
               Char c2;
               if ((c2 = GameScr.findCharInMap(msg.reader().readInt())) == null) {
                  return;
               }

               c2.cHP = msg.reader().readLong();
               c2.cHPFull = msg.reader().readLong();
               return;
            case Cmd.PLAYER_LOAD_VUKHI:
               Char c3;
               if ((c3 = GameScr.findCharInMap(msg.reader().readInt())) == null) {
                  return;
               }

               c3.cHP = msg.reader().readLong();
               c3.cHPFull = msg.reader().readLong();
               c3.eff5BuffHp = msg.reader().readShort();
               c3.eff5BuffMp = msg.reader().readShort();
               c3.wp = msg.reader().readShort();
               if (c3.wp == -1) {
                  c3.setDefaultWeapon();
               }

               return;
            case Cmd.PLAYER_LOAD_AO:
               Char c4;
               if ((c4 = GameScr.findCharInMap(msg.reader().readInt())) == null) {
                  return;
               }

               c4.cHP = msg.reader().readLong();
               c4.cHPFull = msg.reader().readLong();
               c4.eff5BuffHp = msg.reader().readShort();
               c4.eff5BuffMp = msg.reader().readShort();
               c4.body = msg.reader().readShort();
               if (c4.body == -1) {
                  c4.setDefaultBody();
               }

               return;
            case Cmd.PLAYER_LOAD_QUAN:
               Char c5;
               if ((c5 = GameScr.findCharInMap(msg.reader().readInt())) == null) {
                  return;
               }

               c5.cHP = msg.reader().readLong();
               c5.cHPFull = msg.reader().readLong();
               c5.eff5BuffHp = msg.reader().readShort();
               c5.eff5BuffMp = msg.reader().readShort();
               c5.leg = msg.reader().readShort();
               if (c5.leg == -1) {
                  c5.setDefaultLeg();
               }

               return;
            case Cmd.PLAYER_LOAD_BODY:
               Char c6;
               if ((i = msg.reader().readInt()) == Char.myCharz().charID) {
                  c6 = Char.myCharz();
               } else {
                  c6 = GameScr.findCharInMap(i);
               }

               if (c6 == null) {
                  return;
               }

               c6.cHP = msg.reader().readLong();
               c6.cHPFull = msg.reader().readLong();
               c6.eff5BuffHp = msg.reader().readShort();
               c6.eff5BuffMp = msg.reader().readShort();
               return;
            case Cmd.PLAYER_LOAD_HP:
               Char c7;
               if ((c7 = GameScr.findCharInMap(msg.reader().readInt())) == null) {
                  return;
               }

               c7.cHP = msg.reader().readLong();
               byte b6;
               if ((b6 = msg.reader().readByte()) == 1) {
                  ServerEffect.addServerEffect(11, c7, 5);
                  ServerEffect.addServerEffect(104, c7, 4);
               }

               if (b6 == 2) {
                  c7.doInjure();
               }

               try {
                  c7.cHPFull = msg.reader().readLong();
               } catch (Exception exception) {
               }

               return;
            case Cmd.PLAYER_LOAD_LIVE:
               Char c8;
               if ((c8 = GameScr.findCharInMap(msg.reader().readInt())) == null) {
                  return;
               }

               c8.cHP = msg.reader().readLong();
               c8.cHPFull = msg.reader().readLong();
               c8.cx = msg.reader().readShort();
               c8.cy = msg.reader().readShort();
               c8.statusMe = 1;
               c8.cp3 = 0;
               ServerEffect.addServerEffect(109, c8, 2);
               return;
            case Cmd.BOX_SORT:
               Char.myCharz().stackBoxItems();
               return;
            case Cmd.ME_ADD_SKILL:
               short short3;
               Skill skill;
               onMessage(skill = Skills.get(short3 = msg.reader().readShort()));
               if (short3 != 0 && short3 != 14 && short3 != 28) {
                  GameScr.info1.addInfo(mResources.youLearned + " " + skill.template.name, 0);
               }

               return;
            case 35:
               i = msg.reader().readInt();
               Res.outz("CID = " + i);
               if (TileMap.mapID == 130) {
                  GameScr.gI().startPvpCountdown();
               }

               if (i == Char.myCharz().charID) {
                  Char.myCharz().cTypePk = msg.reader().readByte();
                  if (GameScr.gI().isVS() && Char.myCharz().cTypePk != 0) {
                     GameScr.gI().startPvpCountdown();
                  }

                  Res.outz("type pk= " + Char.myCharz().cTypePk);
                  Char.myCharz().npcFocus = null;
                  GameScr.gI();
                  if (!GameScr.isMeCanAttackMob(Char.myCharz().mobFocus)) {
                     Char.myCharz().mobFocus = null;
                  }

                  Char.myCharz().itemFocus = null;
               } else {
                  Char c9;
                  if ((c9 = GameScr.findCharInMap(i)) != null) {
                     Res.outz("type pk= " + c9.cTypePk);
                     c9.cTypePk = msg.reader().readByte();
                     if (c9.isAttacPlayerStatus() && !HideObjects.hidden(c9)) {
                        Char.myCharz().charFocus = c9;
                     }
                  }
               }

               for (int i3 = 0; i3 < GameScr.vCharInMap.size(); i3++) {
                  Char c10;
                  if ((c10 = GameScr.findCharInMap(i3)) != null && c10.cTypePk != 0 && c10.cTypePk == Char.myCharz().cTypePk) {
                     if (!Char.myCharz().mobFocus.isMobMe) {
                        Char.myCharz().mobFocus = null;
                     }

                     Char.myCharz().npcFocus = null;
                     Char.myCharz().itemFocus = null;
                     break;
                  }
               }

               Res.outz("update type pk= ");
               return;
            case Cmd.LOAD_RMS:
               String s = msg.reader().readUTF();
               byte[] abyte = new byte[msg.reader().readInt()];
               msg.reader().read(abyte);
               if (abyte.length == 0) {
                  abyte = null;
               }

               if (s.equals("KSkill")) {
                  GameScr.gI().onKSkill(abyte);
                  return;
               }

               if (s.equals("OSkill")) {
                  GameScr.gI().onOSkill(abyte);
                  return;
               }

               if (!s.equals("CSkill")) {
                  return;
               }

               GameScr.gI().onCSkill(abyte);
               return;
            case Cmd.ME_UPDATE_SKILL:
               Res.outz("ME UPDATE SKILL");
               readUpdateSkill(msg);
               return;
            case Cmd.GET_PLAYER_MENU:
               if ((i = msg.reader().readByte()) <= 0) {
                  return;
               }

               GameCanvas.panel.vPlayerMenu_id.removeAllElements();
               InfoDlg.showWait();
               MyVector myvector = GameCanvas.panel.vPlayerMenu;

               for (int l = 0; l < i; l++) {
                  String s1 = msg.reader().readUTF();
                  String s2 = msg.reader().readUTF();
                  short short4 = msg.reader().readShort();
                  GameCanvas.panel.vPlayerMenu_id.addElement(String.valueOf(short4));
                  Char.myCharz().charFocus.menuSelect = short4;
                  Command command;
                  (command = new Command(s1, 11115, Char.myCharz().charFocus)).caption2 = s2;
                  myvector.addElement(command);
               }

               InfoDlg.hide();
               GameCanvas.panel.setTabPlayerMenu();
               return;
         }
      } catch (Exception exception5) {
         exception5.printStackTrace();
         return;
      } finally {
         if (msg != null) {
            msg.cleanup();
         }
      }
   }

   public static void onMessage(Skill skill) {
      if (Char.myCharz().myskill == null) {
         Char.myCharz().myskill = skill;
      } else if (skill.template.equals(Char.myCharz().myskill.template)) {
         Char.myCharz().myskill = skill;
      }

      Char.myCharz().vSkill.addElement(skill);
      if ((skill.template.type == 1 || skill.template.type == 4 || skill.template.type == 2 || skill.template.type == 3)
         && (skill.template.maxPoint == 0 || skill.template.maxPoint > 0 && skill.point > 0)) {
         if (skill.template.id == Char.myCharz().skillTemplateId) {
            Service.gI().selectSkill(Char.myCharz().skillTemplateId);
         }

         Char.myCharz().vSkillFight.addElement(skill);
      }
   }

   public void readInfoPhuBan(Message msg) {
      try {
         byte b0;
         if ((b0 = msg.reader().readByte()) == 0) {
            b0 = b0;
            msg = msg;

            try {
               byte b1;
               if ((b1 = msg.reader().readByte()) == 0) {
                  b1 = (byte)msg.reader().readShort();
                  String s = msg.reader().readUTF();
                  String s1 = msg.reader().readUTF();
                  int j = msg.reader().readInt();
                  short short1 = msg.reader().readShort();
                  byte b2 = msg.reader().readByte();
                  (GameScr.infoPhuBan = new InfoPhuBan(b0, b1, s, s1, j, short1)).maxLife = b2;
                  GameScr.infoPhuBan.updateLife(b0, 0, 0);
                  return;
               }

               if (b1 == 1) {
                  b1 = (byte)msg.reader().readInt();
                  int i = msg.reader().readInt();
                  if (GameScr.infoPhuBan != null) {
                     InfoPhuBan infophuban = GameScr.infoPhuBan;
                     GameScr.infoPhuBan.typePB = b0;
                     infophuban.pointTeam1 = b1;
                     infophuban.pointTeam2 = i;
                     return;
                  }
               } else {
                  if (b1 == 2) {
                     b1 = msg.reader().readByte();
                     byte b4 = 0;
                     if (b1 == 1) {
                        b4 = 1;
                     } else if (b1 == 2) {
                        b4 = 2;
                     }

                     GameScr.infoPhuBan = null;
                     GameScr.addEffectEnd(b4, -1, 0, GameCanvas.hw, GameCanvas.hh, 0, 0, (short)-1, (Point[])null);
                     return;
                  }

                  if (b1 == 5) {
                     b1 = (byte)msg.reader().readShort();
                     if (GameScr.infoPhuBan != null) {
                        InfoPhuBan infophuban1 = GameScr.infoPhuBan;
                        GameScr.infoPhuBan.typePB = b0;
                        infophuban1.maxTime = b1;
                        infophuban1.timeStart = GameCanvas.timeNow;
                        return;
                     }
                  } else if (b1 == 4) {
                     b1 = msg.reader().readByte();
                     byte b3 = msg.reader().readByte();
                     if (GameScr.infoPhuBan != null) {
                        GameScr.infoPhuBan.updateLife(b0, b1, b3);
                        return;
                     }
                  }
               }
            } catch (Exception exception) {
            }

            return;
         }
      } catch (Exception exception1) {
      }
   }

   public static void readCharList(Message msg) throws IOException {
      byte b0;
      ChooseCharScr.playerData = new PlayerData[b0 = msg.reader().readByte()];
      Res.outz("[LEN] sl nguoi choi " + b0);

      for (int i = 0; i < b0; i++) {
         int j = msg.reader().readInt();
         String s = msg.reader().readUTF();
         short short1 = msg.reader().readShort();
         short short2 = msg.reader().readShort();
         short short3 = msg.reader().readShort();
         long k = msg.reader().readLong();
         ChooseCharScr.playerData[i] = new PlayerData(j, s, short1, short2, short3, k);
      }

      ((ChooseCharScr)null).switchToMe();
      ((ChooseCharScr)null).updateChooseCharacter(b0);
   }

   public static void createMap(DataInputStream dis) throws IOException {
      System.out.println(">>>createMap: " + dis.available());
      GameScr.vcMap = dis.readByte();
      TileMap.mapNames = new String[dis.readShort()];

      for (int i = 0; i < TileMap.mapNames.length; i++) {
         TileMap.mapNames[i] = dis.readUTF();
      }

      Npc.npcTemplates = new NpcTemplate[dis.readByte()];

      for (byte b0 = 0; b0 < Npc.npcTemplates.length; b0++) {
         Npc.npcTemplates[b0] = new NpcTemplate();
         Npc.npcTemplates[b0].npcTemplateId = b0;
         Npc.npcTemplates[b0].name = dis.readUTF();
         Npc.npcTemplates[b0].headId = dis.readShort();
         Npc.npcTemplates[b0].bodyId = dis.readShort();
         Npc.npcTemplates[b0].legId = dis.readShort();
         Npc.npcTemplates[b0].menu = new String[dis.readByte()][];

         for (int j = 0; j < Npc.npcTemplates[b0].menu.length; j++) {
            Npc.npcTemplates[b0].menu[j] = new String[dis.readByte()];

            for (int k = 0; k < Npc.npcTemplates[b0].menu[j].length; k++) {
               Npc.npcTemplates[b0].menu[j][k] = dis.readUTF();
            }
         }
      }

      Mob.arrMobTemplate = new MobTemplate[dis.readShort()];

      for (int l = 0; l < Mob.arrMobTemplate.length; l++) {
         Mob.arrMobTemplate[l] = new MobTemplate();
         Mob.arrMobTemplate[l].type = dis.readByte();
         Mob.arrMobTemplate[l].name = dis.readUTF();
         Mob.arrMobTemplate[l].hp = dis.readLong();
         Mob.arrMobTemplate[l].rangeMove = dis.readByte();
         Mob.arrMobTemplate[l].speed = dis.readByte();
         Mob.arrMobTemplate[l].dartType = dis.readByte();
      }
   }

   /** Messages received by command (Control Manager icon research, read by the hook). */
   public static final int[] cmdCount = new int[256];

   public final void onMessage(Message msg) {
      cmdCount[msg.command & 0xFF]++;
      mSystem.waitWhileStopRead();
      GameCanvas.debugSession.removeAllElements();

      try {
         Res.outz("cmd= " + msg.command);
         Controller2.readMessage(msg);
         label4972:
         switch (msg.command) {
            case Cmd.CHAGE_MOD_BODY:
               byte b0;
               if ((b0 = msg.reader().readByte()) == 0) {
                  GameScr.findMobInMap(msg.reader().readByte()).clearBody();
               }

               if (b0 == 1) {
                  GameScr.findMobInMap(msg.reader().readByte()).setBody(msg.reader().readShort());
               }
            case Cmd.GET_IMAGE_SOURCE2:
            case Cmd.SERVER_DATA:
            case -109:
            case Cmd.PET_STATUS:
            case Cmd.ITEM_TIME:
            case Cmd.TRANSPORT:
            case Cmd.LOCK_INVENTORY:
            case Cmd.CHANGE_FLAG:
            case Cmd.LOGINFAIL:
            case Cmd.LOGIN2:
            case Cmd.KIGUI:
            case Cmd.OPEN3HOUR:
            case Cmd.CHECK_MOVE:
            case Cmd.NPC_BOSS:
            case Cmd.NPC_ADD_REMOVE:
            case Cmd.CHAT_PLAYER:
            case Cmd.CHAT_THEGIOI_CLIENT:
            case Cmd.CLAN_PARTY:
            case Cmd.CLAN_REMOTE:
            case Cmd.CLAN_LEAVE:
            case Cmd.CLAN_DONATE:
            case Cmd.CLAN_JOIN:
            case -48:
            case Cmd.GET_ITEM:
            case Cmd.FINISH_LOADMAP:
            case Cmd.FINISH_UPDATE:
            case Cmd.MAP_OFFLINE:
            case Cmd.GET_SESSION_ID:
            case Cmd.MAP_CHANGE:
            case Cmd.ME_DIE:
            case Cmd.ME_LIVE:
            case Cmd.ME_BACK:
            case Cmd.NPC_LIVE:
            case Cmd.NPC_DIE:
            case Cmd.NPC_ATTACK_ME:
            case Cmd.NPC_ATTACK_PLAYER:
            case Cmd.MOB_HP:
            case Cmd.PLAYER_DIE:
            case Cmd.PLAYER_MOVE:
            case Cmd.PLAYER_REMOVE:
            case Cmd.PLAYER_ADD:
            case Cmd.PLAYER_UP_EXP:
            case Cmd.ME_UP_COIN_LOCK:
            case Cmd.ME_CHANGE_COIN:
            case 3:
            case 4:
            case 5:
            case 8:
            case 9:
            case 10:
            case Cmd.UPPEARL_LOCK:
            case Cmd.UPGRADE:
            case 15:
            case Cmd.PLEASE_INPUT_PARTY:
            case Cmd.ACCEPT_PLEASE_PARTY:
            case Cmd.REQUEST_PLAYERS:
            case Cmd.UPDATE_ACHIEVEMENT:
            case Cmd.ZONE_CHANGE:
            case Cmd.MENU:
            case Cmd.OPEN_UI:
            case Cmd.OPEN_UI_PT:
            case Cmd.OPEN_UI_SHOP:
            case Cmd.OPEN_UI_COLLECT:
            case Cmd.OPEN_UI_TRADE:
            case Cmd.STATUS_PET:
            case Cmd.SKILL_SELECT:
            case Cmd.REQUEST_ITEM_INFO:
            case Cmd.TRADE_INVITE:
            case Cmd.TRADE_INVITE_ACCEPT:
            case Cmd.USER_INFO:
            case Cmd.CHAT_MAP:
            case Cmd.NPC_MISS:
            case Cmd.AUTO_SERVER:
            case Cmd.ALERT_SEND_SMS:
            case Cmd.BOSS_SKILL:
            case Cmd.MABU_HOLD:
            case Cmd.FRIEND_INVITE:
            case 55:
            case Cmd.TEST_INVITE:
            case 60:
            case 61:
            case Cmd.PLAYER_ATTACK_P_N:
            case Cmd.USE_SKILL_MY_BUFF:
            case 71:
            case 72:
            case 73:
            case Cmd.NPC_CHANGE:
            case Cmd.PARTY_INVITE:
            case Cmd.PARTY_ACCEPT:
            case Cmd.PARTY_CANCEL:
            case Cmd.PLAYER_IN_PARTY:
            case Cmd.PARTY_OUT:
            case Cmd.FRIEND_ADD:
            case 89:
            case Cmd.CHAT_PRIVATE:
            case Cmd.CHAT_VIP:
            case Cmd.ME_UP_COIN_BAG:
            case Cmd.GET_TASK_ORDER:
            case Cmd.GET_TASK_UPDATE:
            case Cmd.CLEAR_TASK_ORDER:
            case Cmd.ADD_ITEM_MAP:
            case Cmd.REFRESH_ITEM:
            case Cmd.BIG_BOSS:
            case Cmd.BIG_BOSS_2:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
            case 109:
            case 110:
            case 111:
            default:
               break;
            case Cmd.PET_INFO:
               byte b1;
               if ((b1 = msg.reader().readByte()) == 0) {
                  Char.myCharz().havePet = false;
               }

               if (b1 == 1) {
                  Char.myCharz().havePet = true;
               }

               if (b1 != 2) {
                  nro.hook.core.EventBus.post(Cmd.PET_INFO, b1, 0, null); // Control Manager: event for the game thread
                  break;
               }

               InfoDlg.hide();
               Char.myPetz().head = msg.reader().readShort();
               Char.myPetz().setDefaultPart();
               int i7 = msg.reader().readUnsignedByte();
               Char.myPetz().arrItemBody = new Item[i7];
               int i8 = 0;

               for (; i8 < i7; i8++) {
                  short short27 = msg.reader().readShort();
                  Res.outz("template id= " + short27);
                  if (short27 != -1) {
                     Res.outz("1");
                     Char.myPetz().arrItemBody[i8] = new Item();
                     Char.myPetz().arrItemBody[i8].template = ItemTemplates.get(short27);
                     b1 = Char.myPetz().arrItemBody[i8].template.type;
                     Char.myPetz().arrItemBody[i8].quantity = msg.reader().readInt();
                     Res.outz("3");
                     Char.myPetz();
                     msg.reader().readUTF();
                     Char.myPetz();
                     msg.reader().readUTF();
                     int i9 = msg.reader().readUnsignedByte();
                     Res.outz("option size= " + i9);
                     if (i9 != 0) {
                        Char.myPetz().arrItemBody[i8].itemOption = new ItemOption[i9];

                        for (int l9 = 0; l9 < Char.myPetz().arrItemBody[i8].itemOption.length; l9++) {
                           ItemOption itemoption;
                           if ((itemoption = readItemOption(msg)) != null) {
                              Char.myPetz().arrItemBody[i8].itemOption[l9] = itemoption;
                           }
                        }
                     }

                     if (b1 == 0) {
                        Char.myPetz().body = Char.myPetz().arrItemBody[i8].template.part;
                     } else if (b1 == 1) {
                        Char.myPetz().leg = Char.myPetz().arrItemBody[i8].template.part;
                     }
                  }
               }

               Char.myPetz().cHP = msg.reader().readLong();
               Char.myPetz().cHPFull = msg.reader().readLong();
               Char.myPetz().cMP = msg.reader().readLong();
               Char.myPetz().cMPFull = msg.reader().readLong();
               Char.myPetz().cDamFull = msg.reader().readLong();
               Char.myPetz().cName = msg.reader().readUTF();
               Char.myPetz().currStrLevel = msg.reader().readUTF();
               Char.myPetz().cPower = msg.reader().readLong();
               Char.myPetz().cTiemNang = msg.reader().readLong();
               Char.myPetz().petStatus = msg.reader().readByte();
               Char.myPetz().cStamina = msg.reader().readShort();
               Char.myPetz().cMaxStamina = msg.reader().readShort();
               Char.myPetz().cCriticalFull = msg.reader().readByte();
               Char.myPetz().cDefull = msg.reader().readLong();
               Char.myPetz().arrPetSkill = new Skill[msg.reader().readByte()];
               Res.outz("SKILLENT = " + Char.myPetz().arrPetSkill);

               for (int j8 = 0; j8 < Char.myPetz().arrPetSkill.length; j8++) {
                  short short28;
                  if ((short28 = msg.reader().readShort()) != -1) {
                     Char.myPetz().arrPetSkill[j8] = Skills.get(short28);
                  } else {
                     Char.myPetz().arrPetSkill[j8] = new Skill();
                     Char.myPetz().arrPetSkill[j8].template = null;
                     Char.myPetz().arrPetSkill[j8].moreInfo = msg.reader().readUTF();
                  }
               }

               Char.myPetz().cDamReduce = msg.reader().readByte();
               Char.myPetz().cCritDamage = msg.reader().readShort();
               nro.hook.core.EventBus.post(Cmd.PET_INFO, 2, 0, null); // Control Manager: event for the game thread
               break;
            case Cmd.ENEMY_LIST:
               InfoDlg.hide();
               byte b2 = msg.reader().readByte();
               Res.outz("byte size= " + b2);
               if (b2 != 0) {
                  break;
               }

               GameCanvas.panel.vEnemy.removeAllElements();
               int l7 = msg.reader().readUnsignedByte();

               for (int k8 = 0; k8 < l7; k8++) {
                  Char c13;
                  (c13 = new Char()).charID = msg.reader().readInt();
                  c13.head = msg.reader().readShort();
                  c13.headICON = msg.reader().readShort();
                  c13.body = msg.reader().readShort();
                  c13.leg = msg.reader().readShort();
                  c13.bag = msg.reader().readShort();
                  c13.cName = msg.reader().readUTF();
                  Res.outz("head = " + c13.head + " body" + c13.body + " leg=" + c13.leg);
                  InfoItem infoitem = new InfoItem(msg.reader().readUTF());
                  boolean flag3 = msg.reader().readBoolean();
                  infoitem.charInfo = c13;
                  infoitem.isOnline = flag3;
                  Res.outz("isonline = " + flag3);
                  GameCanvas.panel.vEnemy.addElement(infoitem);
               }

               GameCanvas.panel.setTypeEnemy();
               GameCanvas.panel.show();
               break;
            case Cmd.ANDROID_IAP:
               byte b3 = msg.reader().readByte();
               GameCanvas.menu.showMenu = false;
               if (b3 == 0) {
                  GameCanvas.startYesNoDlg(
                     msg.reader().readUTF(),
                     new Command(mResources.YES, GameCanvas.instance, 888397, msg.reader().readUTF()),
                     new Command(mResources.NO, GameCanvas.instance, 888396, null)
                  );
               }
               break;
            case Cmd.UPDATE_ACTIVEPOINT:
               Char.myCharz().cNangdong = msg.reader().readInt();
               break;
            case Cmd.TOP:
               byte b4 = msg.reader().readByte();
               GameCanvas.panel.vTop.removeAllElements();
               String s = msg.reader().readUTF();
               byte b5 = msg.reader().readByte();

               for (int i10 = 0; i10 < b5; i10++) {
                  int l12 = msg.reader().readInt();
                  int k14 = msg.reader().readInt();
                  short short31 = msg.reader().readShort();
                  short short32 = msg.reader().readShort();
                  short short33 = msg.reader().readShort();
                  short short35 = msg.reader().readShort();
                  String s15 = msg.reader().readUTF();
                  String s16 = msg.reader().readUTF();
                  TopInfo topinfo;
                  (topinfo = new TopInfo()).rank = l12;
                  topinfo.headID = short31;
                  topinfo.headICON = short32;
                  topinfo.leg = short33;
                  topinfo.body = short35;
                  topinfo.name = s15;
                  topinfo.info = s16;
                  topinfo.info2 = msg.reader().readUTF();
                  topinfo.pId = k14;
                  GameCanvas.panel.vTop.addElement(topinfo);
               }

               GameCanvas.panel.topName = s;
               GameCanvas.panel.setTypeTop(b4);
               GameCanvas.panel.show();
               break;
            case Cmd.MOB_ME_UPDATE:
               byte b6;
               if ((b6 = msg.reader().readByte()) == 0) {
                  int i11 = msg.reader().readInt();
                  short short30 = msg.reader().readShort();
                  long k15 = msg.reader().readLong();
                  SoundMn.gI();
                  if (i11 == Char.myCharz().charID) {
                     Char.myCharz().mobMe = new Mob(
                        i11,
                        false,
                        false,
                        false,
                        false,
                        false,
                        short30,
                        1,
                        k15,
                        (byte)0,
                        k15,
                        (short)(Char.myCharz().cx + (Char.myCharz().cdir == 1 ? 40 : -40)),
                        (short)Char.myCharz().cy,
                        (byte)4,
                        (byte)0
                     );
                     Char.myCharz().mobMe.isMobMe = true;
                     EffecMn.addEff(new Effect(18, Char.myCharz().mobMe.x, Char.myCharz().mobMe.y, 2, 10, -1));
                     Char.myCharz().tMobMeBorn = 30;
                     GameScr.vMob.addElement(Char.myCharz().mobMe);
                  } else {
                     Char c19;
                     if ((c19 = GameScr.findCharInMap(i11)) != null) {
                        Mob mob12;
                        (mob12 = new Mob(i11, false, false, false, false, false, short30, 1, k15, (byte)0, k15, (short)c19.cx, (short)c19.cy, (byte)4, (byte)0))
                           .isMobMe = true;
                        c19.mobMe = mob12;
                        GameScr.vMob.addElement(c19.mobMe);
                     } else if (GameScr.findMobInMap(i11) == null) {
                        Mob mob13;
                        (mob13 = new Mob(i11, false, false, false, false, false, short30, 1, k15, (byte)0, k15, (short)-100, (short)-100, (byte)4, (byte)0)).isMobMe = true;
                        GameScr.vMob.addElement(mob13);
                     }
                  }
               }

               if (b6 == 1) {
                  int j11 = msg.reader().readInt();
                  byte b51 = msg.reader().readByte();
                  Res.outz("mod attack id= " + j11);
                  if (j11 == Char.myCharz().charID) {
                     if (GameScr.findMobInMap((int)b51) != null) {
                        Char.myCharz().mobMe.attackOtherMob(GameScr.findMobInMap((int)b51));
                     }
                  } else {
                     Char c17;
                     if ((c17 = GameScr.findCharInMap(j11)) != null && GameScr.findMobInMap((int)b51) != null) {
                        c17.mobMe.attackOtherMob(GameScr.findMobInMap((int)b51));
                     }
                  }
               }

               if (b6 == 2) {
                  int k11 = msg.reader().readInt();
                  int l13 = msg.reader().readInt();
                  long l15 = msg.reader().readLong();
                  msg.reader().readLong();
                  if (k11 == Char.myCharz().charID) {
                     Res.outz("mob dame= " + l15);
                     Char c20;
                     if ((c20 = GameScr.findCharInMap(l13)) != null) {
                        if (Char.myCharz().mobMe.isBusyAttackSomeOne) {
                           c20.doInjure(l15, 0L, false, true);
                        } else {
                           Char.myCharz().mobMe.dame = l15;
                           Char.myCharz().mobMe.setAttack(c20);
                        }
                     }
                  } else {
                     Mob mob11;
                     if ((mob11 = GameScr.findMobInMap(k11)) != null) {
                        if (l13 == Char.myCharz().charID) {
                           Char.myCharz();
                           if (mob11.isBusyAttackSomeOne) {
                              Char.myCharz().doInjure(l15, 0L, false, true);
                           } else {
                              mob11.dame = l15;
                              mob11.setAttack(Char.myCharz());
                           }
                        } else {
                           Char c21;
                           if ((c21 = GameScr.findCharInMap(l13)) != null) {
                              if (mob11.isBusyAttackSomeOne) {
                                 c21.doInjure(l15, 0L, false, true);
                              } else {
                                 mob11.dame = l15;
                                 mob11.setAttack(c21);
                              }
                           }
                        }
                     }
                  }
               }

               if (b6 == 3) {
                  int l11 = msg.reader().readInt();
                  int i14 = msg.reader().readInt();
                  long i16 = msg.reader().readLong();
                  long j17 = msg.reader().readLong();
                  Char c23;
                  if (Char.myCharz().charID == l11) {
                     c23 = Char.myCharz();
                  } else {
                     c23 = GameScr.findCharInMap(l11);
                  }

                  if (c23 != null) {
                     Mob mob14 = GameScr.findMobInMap(i14);
                     if (c23.mobMe != null) {
                        c23.mobMe.attackOtherMob(mob14);
                     }

                     if (mob14 != null) {
                        mob14.hp = i16;
                        mob14.updateHp_bar();
                        if (j17 == 0L) {
                           mob14.x = mob14.xFirst;
                           mob14.y = mob14.yFirst;
                           GameScr.startFlyText(mResources.miss, mob14.x, mob14.y - mob14.h, 0, -2, 4);
                        } else {
                           GameScr.startFlyText("-" + j17, mob14.x, mob14.y - mob14.h, 0, -2, 5);
                        }
                     }
                  }
               }

               if (b6 == 5) {
                  int i12 = msg.reader().readInt();
                  byte b52 = msg.reader().readByte();
                  int j16 = msg.reader().readInt();
                  long l16 = msg.reader().readLong();
                  long j18 = msg.reader().readLong();
                  Char c25;
                  if (i12 == Char.myCharz().charID) {
                     c25 = Char.myCharz();
                  } else {
                     c25 = GameScr.findCharInMap(i12);
                  }

                  if (c25 == null) {
                     return;
                  }

                  if ((TileMap.tileTypeAtPixel(c25.cx, c25.cy) & 2) == 2) {
                     c25.setSkillPaint(GameScr.sks[b52], 0);
                  } else {
                     c25.setSkillPaint(GameScr.sks[b52], 1);
                  }

                  Mob mob15 = GameScr.findMobInMap(j16);
                  if (c25.cx <= mob15.x) {
                     c25.cdir = 1;
                  } else {
                     c25.cdir = -1;
                  }

                  c25.mobFocus = mob15;
                  mob15.hp = j18;
                  mob15.updateHp_bar();
                  if (l16 == 0L) {
                     mob15.x = mob15.xFirst;
                     mob15.y = mob15.yFirst;
                     GameScr.startFlyText(mResources.miss, mob15.x, mob15.y - mob15.h, 0, -2, 4);
                  } else {
                     GameScr.startFlyText("-" + l16, mob15.x, mob15.y - mob15.h, 0, -2, 5);
                  }
               }

               if (b6 == 6) {
                  Res.outz("REMOVE QUÁI");
                  int j12;
                  if ((j12 = msg.reader().readInt()) == Char.myCharz().charID) {
                     Char.myCharz().mobMe.startDie();
                  } else {
                     Char c15;
                     if ((c15 = GameScr.findCharInMap(j12)) != null) {
                        c15.mobMe.startDie();
                     }
                  }
               }

               if (b6 != 7) {
                  break;
               }

               int k12;
               if ((k12 = msg.reader().readInt()) == Char.myCharz().charID) {
                  Char.myCharz().mobMe = null;

                  for (int j14 = 0; j14 < GameScr.vMob.size(); j14++) {
                     if (((Mob)GameScr.vMob.elementAt(j14)).mobId == k12) {
                        GameScr.vMob.removeElementAt(j14);
                     }
                  }
               } else {
                  Char c16 = GameScr.findCharInMap(k12);

                  for (int k16 = 0; k16 < GameScr.vMob.size(); k16++) {
                     if (((Mob)GameScr.vMob.elementAt(k16)).mobId == k12) {
                        GameScr.vMob.removeElementAt(k16);
                     }
                  }

                  if (c16 != null) {
                     c16.mobMe = null;
                  }
               }
               break;
            case Cmd.UPDATE_COOLDOWN:
               while (msg.reader().available() > 0) {
                  short short29 = msg.reader().readShort();
                  int k13 = msg.reader().readInt();
                  nro.hook.core.EventBus.post(Cmd.UPDATE_COOLDOWN, short29, k13, null); // Control Manager: event for the game thread
                  // the stamp move (skill short29 has k13 ms left) is applied on the game thread: CombatCore.onCooldown
               }
               break;
            case Cmd.BGITEM_VERSION:
               short short1;
               BgItem.newSmallVersion = new byte[short1 = msg.reader().readShort()];

               for (int j13 = 0; j13 < short1; j13++) {
                  BgItem.newSmallVersion[j13] = msg.reader().readByte();
               }
               break;
            case Cmd.SET_CLIENTTYPE:
               mSystem.clientType = msg.reader().readByte();
               if (Rms.loadRMSString(Rms.rmsResVersion) != null) {
                  Rms.clearAll();
               }

               Rms.saveRMSInt(Rms.rmsClientType, mSystem.clientType);
               Rms.saveRMSInt(Rms.rmsLastZoomLevel, mGraphics.zoomLevel);
               if (Rms.loadRMSString(Rms.rmsResVersion) == null) {
                  GameCanvas.startOK(mResources.plsRestartGame, 8885, null);
               }
               break;
            case Cmd.MAP_TRASPORT:
               byte b7 = msg.reader().readByte();
               Res.outz("nList= " + b7);
               GameCanvas.panel.mapNames = new String[b7];
               GameCanvas.panel.planetNames = new String[b7];

               for (int i15 = 0; i15 < b7; i15++) {
                  GameCanvas.panel.mapNames[i15] = msg.reader().readUTF();
                  GameCanvas.panel.planetNames[i15] = msg.reader().readUTF();
               }

               GameCanvas.panel.setTypeMapTrans();
               GameCanvas.panel.show();
               break;
            case Cmd.UPDATE_BODY:
               byte b8 = msg.reader().readByte();
               int i = msg.reader().readInt();
               Res.outz("===> UPDATE_BODY:    type = " + b8);
               Char c0 = Char.myCharz().charID == i ? Char.myCharz() : GameScr.findCharInMap(i);
               if (b8 != -1) {
                  short short34 = msg.reader().readShort();
                  short short36 = msg.reader().readShort();
                  short short37 = msg.reader().readShort();
                  byte b55 = msg.reader().readByte();
                  Res.err("====> Cmd: -90 UPDATE_BODY   \n  isMonkey= " + b55 + " head=  " + short34 + " body= " + short36 + " legU= " + short37);
                  if (c0 != null) {
                     if (c0.charID == i) {
                        c0.isMask = true;
                        c0.isMonkey = b55;
                        if (c0.isMonkey != 0) {
                           c0.isWaitMonkey = false;
                           c0.isLockMove = false;
                        }
                     } else if (c0 != null) {
                        c0.isMask = true;
                        c0.isMonkey = b55;
                     }

                     if (short34 != -1) {
                        c0.head = short34;
                     }

                     if (short36 != -1) {
                        c0.body = short36;
                     }

                     if (short37 != -1) {
                        c0.leg = short37;
                     }
                  }
               }

               if (b8 == -1 && c0 != null) {
                  c0.isMask = false;
                  c0.isMonkey = 0;
               }

               if (c0 == null) {
                  break;
               }

               Effect.addEffData(c0);
               if (c0.bag == 30 && c0.me) {
                  GameScr.isBag30Usable = true;
               }

               if (!c0.me) {
                  break;
               }

               GameScr.hasCapsuleSpecial = false;
               GameScr.hasCapsuleNormal = false;

               for (int i18 = 0; i18 < Char.myCharz().arrItemBag.length; i18++) {
                  Item item;
                  if ((item = Char.myCharz().arrItemBag[i18]) != null) {
                     if (item.template.id == 194) {
                        if (GameScr.hasCapsuleSpecial = item.quantity > 0) {
                           break label4972;
                        }
                     } else if (item.template.id == 193) {
                        GameScr.hasCapsuleNormal = item.quantity > 0;
                     }
                  }
               }
               break;
            case Cmd.SERVERSCREEN:
               GameCanvas.endDlg();
               GameCanvas.serverScreen.switchToMe();
               break;
            case Cmd.UPDATE_DATA:
               Res.outz("GET UPDATE_DATA " + msg.reader().available() + " bytes");
               msg.reader().mark(100000);
               createData(msg.reader(), true);
               msg.reader().reset();
               byte[] abyte = new byte[msg.reader().available()];
               msg.reader().readFully(abyte);
               byte[] abyte1 = new byte[]{GameScr.vcData};
               Rms.saveRMS("NRdataVersion", abyte1);
               LoginScr.isUpdateData = false;
               GameScr.gI();
               GameScr.readOk();
               break;
            case Cmd.GIAO_DICH:
               byte b9;
               if ((b9 = msg.reader().readByte()) == 0) {
                  int j19 = msg.reader().readInt();
                  GameScr.gI().giaodich(j19);
               }

               if (b9 == 1) {
                  int k19;
                  Char c27;
                  if ((c27 = GameScr.findCharInMap(k19 = msg.reader().readInt())) == null) {
                     return;
                  }

                  GameCanvas.panel.setTypeGiaoDich(c27);
                  GameCanvas.panel.show();
                  Service.gI().getPlayerMenu(k19);
               }

               if (b9 == 2) {
                  byte b54 = msg.reader().readByte();

                  for (int j20 = 0; j20 < GameCanvas.panel.vMyGD.size(); j20++) {
                     Item item1;
                     if ((item1 = (Item)GameCanvas.panel.vMyGD.elementAt(j20)).indexUI == b54) {
                        GameCanvas.panel.vMyGD.removeElement(item1);
                        break;
                     }
                  }
               }

               if (b9 == 6) {
                  GameCanvas.panel.isFriendLock = true;
                  if (GameCanvas.panel2 != null) {
                     GameCanvas.panel2.isFriendLock = true;
                  }

                  GameCanvas.panel.vFriendGD.removeAllElements();
                  if (GameCanvas.panel2 != null) {
                     GameCanvas.panel2.vFriendGD.removeAllElements();
                  }

                  int l19 = msg.reader().readInt();
                  byte b58 = msg.reader().readByte();

                  for (int l20 = 0; l20 < b58; l20++) {
                     Item item2;
                     (item2 = new Item()).template = ItemTemplates.get(msg.reader().readShort());
                     item2.quantity = msg.reader().readInt();
                     int k21;
                     if ((k21 = msg.reader().readUnsignedByte()) != 0) {
                        item2.itemOption = new ItemOption[k21];

                        for (int j22 = 0; j22 < item2.itemOption.length; j22++) {
                           ItemOption itemoption1;
                           if ((itemoption1 = readItemOption(msg)) != null) {
                              item2.itemOption[j22] = itemoption1;
                              item2.compare = GameCanvas.panel.getCompare(item2);
                           }
                        }
                     }

                     if (GameCanvas.panel2 != null) {
                        GameCanvas.panel2.vFriendGD.addElement(item2);
                     } else {
                        GameCanvas.panel.vFriendGD.addElement(item2);
                     }
                  }

                  if (GameCanvas.panel2 != null) {
                     GameCanvas.panel2.setTabGiaoDich(false);
                     GameCanvas.panel2.friendMoneyGD = l19;
                  } else {
                     GameCanvas.panel.friendMoneyGD = l19;
                     if (GameCanvas.panel.currentTabIndex == 2) {
                        GameCanvas.panel.setTabGiaoDich(false);
                     }
                  }
               }

               if (b9 == 7) {
                  InfoDlg.hide();
                  if (GameCanvas.panel.isShow) {
                     GameCanvas.panel.hide();
                  }
               }
               break;
            case Cmd.MOB_CAPCHA:
               byte b10;
               if ((b10 = msg.reader().readByte()) == 0) {
                  int i20;
                  byte[] abyte6 = new byte[i20 = msg.reader().readUnsignedShort()];
                  msg.reader().read(abyte6, 0, i20);
                  GameScr.gI();
                  GameScr.imgCapcha = Image.createImage(abyte6, 0, i20);
                  GameScr.gI().keyInput = "-----";
                  GameScr.gI().capchaKeys = msg.reader().readUTF();
                  GameScr.gI().keyCapcha = new int[GameScr.gI().capchaKeys.length()];
                  GameScr.gI().mobCapcha = new Mob();
                  GameScr.gI().right = null;
               }

               if (b10 == 1) {
                  MobCapcha.isAttack = true;
               }

               if (b10 == 2) {
                  MobCapcha.explode = true;
                  GameScr.gI().right = GameScr.gI().cmdFocus;
               }
               break;
            case Cmd.MOB_MAX_HP:
               int j = msg.reader().readUnsignedByte();
               Mob mob = null;

               try {
                  mob = (Mob)GameScr.vMob.elementAt(j);
               } catch (Exception exception28) {
               }

               if (mob != null) {
                  mob.maxHp = msg.reader().readLong();
               }
               break;
            case Cmd.CALL_DRAGON:
               byte b11;
               if ((b11 = msg.reader().readByte()) == 0) {
                  short short39 = msg.reader().readShort();
                  msg.reader().readShort();
                  int i22 = msg.reader().readUnsignedByte();
                  int l22 = msg.reader().readInt();
                  msg.reader().readUTF();
                  short short47 = msg.reader().readShort();
                  short short49 = msg.reader().readShort();
                  if (msg.reader().readByte() == 1) {
                     GameScr.gI().isRongNamek = true;
                  } else {
                     GameScr.gI().isRongNamek = false;
                  }

                  GameScr.gI().rongThanX = short47;
                  GameScr.gI().rongThanY = short49;
                  Res.outz("xR= " + short47 + " yR= " + short49 + " +++++++++++++++++++++++++++++++++++++++");
                  if (Char.myCharz().charID == l22) {
                     GameCanvas.panel.hideNow();
                     GameScr.gI().activeRongThanEff(true);
                  } else if (TileMap.mapID == short39 && TileMap.zoneID == i22) {
                     GameScr.gI().activeRongThanEff(false);
                  } else if (mGraphics.zoomLevel >= 1) {
                     GameScr.gI().doiMauTroi();
                  }

                  GameScr.gI().mapRongThan = short39;
                  GameScr.gI();
                  GameScr.gI().zoneRongThan = i22;
               }

               if (b11 != 1) {
                  break;
               }

               Res.outz("map RID = " + GameScr.gI().mapRongThan + " zone RID= " + GameScr.gI().zoneRongThan);
               Res.outz("map ID = " + TileMap.mapID + " zone ID= " + TileMap.zoneID);
               if (TileMap.mapID == GameScr.gI().mapRongThan && TileMap.zoneID == GameScr.gI().zoneRongThan) {
                  GameScr.gI().hideRongThanEff();
               } else {
                  GameScr.gI().isRongThanXuatHien = false;
                  if (GameScr.gI().isRongNamek) {
                     GameScr.gI().isRongNamek = false;
                  }
               }
               break;
            case Cmd.TILE_SET:
               byte b12;
               TileMap.tileIndex = new int[b12 = msg.reader().readByte()][][];
               TileMap.tileType = new int[b12][];

               for (int l21 = 0; l21 < b12; l21++) {
                  byte b61 = msg.reader().readByte();
                  TileMap.tileType[l21] = new int[b61];
                  TileMap.tileIndex[l21] = new int[b61][];

                  for (int k23 = 0; k23 < b61; k23++) {
                     TileMap.tileType[l21][k23] = msg.reader().readInt();
                     byte b64 = msg.reader().readByte();
                     TileMap.tileIndex[l21][k23] = new int[b64];

                     for (int k25 = 0; k25 < b64; k25++) {
                        TileMap.tileIndex[l21][k23][k25] = msg.reader().readByte();
                     }
                  }
               }
               break;
            case Cmd.COMBINNE:
               byte b13 = msg.reader().readByte();
               Res.outz("combine action =" + b13);
               if (b13 == 0) {
                  String s1 = msg.reader().readUTF();
                  String s17 = msg.reader().readUTF();
                  GameCanvas.panel.setTypeCombine();
                  GameCanvas.panel.combineInfo = mFont.tahoma_7b_blue.splitFontArray(s1, Panel.WIDTH_PANEL);
                  GameCanvas.panel.combineTopInfo = mFont.tahoma_7.splitFontArray(s17, Panel.WIDTH_PANEL);
                  GameCanvas.panel.show();
               }

               if (b13 == 1) {
                  GameCanvas.panel.vItemCombine.removeAllElements();
                  byte b60 = msg.reader().readByte();

                  for (int i23 = 0; i23 < b60; i23++) {
                     byte b63 = msg.reader().readByte();

                     for (int j25 = 0; j25 < Char.myCharz().arrItemBag.length; j25++) {
                        Item item3;
                        if ((item3 = Char.myCharz().arrItemBag[j25]) != null && item3.indexUI == b63) {
                           item3.isSelect = true;
                           GameCanvas.panel.vItemCombine.addElement(item3);
                        }
                     }
                  }

                  if (GameCanvas.panel.isShow) {
                     GameCanvas.panel.setTabCombine();
                  }
               }

               if (b13 == 2) {
                  GameCanvas.panel.combineSuccess = 0;
                  GameCanvas.panel.setCombineEff(0);
               }

               if (b13 == 3) {
                  GameCanvas.panel.combineSuccess = 1;
                  GameCanvas.panel.setCombineEff(0);
               }

               if (b13 == 4) {
                  short short40 = msg.reader().readShort();
                  GameCanvas.panel.iconID3 = short40;
                  GameCanvas.panel.combineSuccess = 0;
                  GameCanvas.panel.setCombineEff(1);
               }

               if (b13 == 5) {
                  short short41 = msg.reader().readShort();
                  GameCanvas.panel.iconID3 = short41;
                  GameCanvas.panel.combineSuccess = 0;
                  GameCanvas.panel.setCombineEff(2);
               }

               if (b13 == 6) {
                  short short42 = msg.reader().readShort();
                  short short45 = msg.reader().readShort();
                  GameCanvas.panel.combineSuccess = 0;
                  GameCanvas.panel.setCombineEff(3);
                  GameCanvas.panel.iconID1 = short42;
                  GameCanvas.panel.iconID3 = short45;
               }

               if (b13 == 7) {
                  short short43 = msg.reader().readShort();
                  GameCanvas.panel.iconID3 = short43;
                  GameCanvas.panel.combineSuccess = 0;
                  GameCanvas.panel.setCombineEff(4);
               }

               if (b13 == 8) {
                  GameCanvas.panel.iconID3 = -1;
                  GameCanvas.panel.combineSuccess = 1;
                  GameCanvas.panel.setCombineEff(4);
               }

               short short44 = 21;

               try {
                  short44 = msg.reader().readShort();
                  short short46 = msg.reader().readShort();
                  short short48 = msg.reader().readShort();
                  GameCanvas.panel.xS = short46 - GameScr.cmx;
                  GameCanvas.panel.yS = short48 - GameScr.cmy;
               } catch (Exception exception27) {
               }

               for (int j23 = 0; j23 < GameScr.vNpc.size(); j23++) {
                  Npc npc2;
                  if ((npc2 = (Npc)GameScr.vNpc.elementAt(j23)).template.npcTemplateId == short44) {
                     GameCanvas.panel.xS = npc2.cx - GameScr.cmx;
                     GameCanvas.panel.yS = npc2.cy - GameScr.cmy;
                     GameCanvas.panel.idNPC = short44;
                     break label4972;
                  }
               }
               break;
            case Cmd.FRIEND:
               byte b14 = msg.reader().readByte();
               InfoDlg.hide();
               if (b14 == 0) {
                  GameCanvas.panel.vFriend.removeAllElements();
                  int l23 = msg.reader().readUnsignedByte();

                  for (int k24 = 0; k24 < l23; k24++) {
                     Char c33;
                     (c33 = new Char()).charID = msg.reader().readInt();
                     c33.head = msg.reader().readShort();
                     c33.headICON = msg.reader().readShort();
                     c33.body = msg.reader().readShort();
                     c33.leg = msg.reader().readShort();
                     c33.bag = msg.reader().readShort();
                     c33.cName = msg.reader().readUTF();
                     Res.outz("head = " + c33.head + " body" + c33.body + " leg=" + c33.leg);
                     boolean flag5 = msg.reader().readBoolean();
                     InfoItem infoitem3;
                     (infoitem3 = new InfoItem(mResources.power + ": " + msg.reader().readUTF())).charInfo = c33;
                     infoitem3.isOnline = flag5;
                     GameCanvas.panel.vFriend.addElement(infoitem3);
                  }

                  GameCanvas.panel.setTypeFriend();
                  GameCanvas.panel.show();
               }

               if (b14 == 3) {
                  MyVector myvector3 = GameCanvas.panel.vFriend;
                  int l24 = msg.reader().readInt();
                  Res.outz("online offline id=" + l24);

                  for (int j26 = 0; j26 < myvector3.size(); j26++) {
                     InfoItem infoitem1;
                     if ((infoitem1 = (InfoItem)myvector3.elementAt(j26)).charInfo != null && infoitem1.charInfo.charID == l24) {
                        Res.outz("online= " + infoitem1.isOnline);
                        infoitem1.isOnline = msg.reader().readBoolean();
                        break;
                     }
                  }
               }

               if (b14 != 2) {
                  break;
               }

               MyVector myvector4 = GameCanvas.panel.vFriend;
               int i25 = msg.reader().readInt();

               for (int k26 = 0; k26 < myvector4.size(); k26++) {
                  InfoItem infoitem2;
                  if ((infoitem2 = (InfoItem)myvector4.elementAt(k26)).charInfo != null && infoitem2.charInfo.charID == i25) {
                     myvector4.removeElement(infoitem2);
                     break;
                  }
               }

               if (GameCanvas.panel.isShow) {
                  GameCanvas.panel.setTabFriend();
               }
               break;
            case Cmd.PLAYER_MENU:
               InfoDlg.hide();
               msg.reader().readInt();
               Char c1 = GameCanvas.panel.charMenu;
               if (GameCanvas.panel.charMenu == null) {
                  return;
               }

               c1.cPower = msg.reader().readLong();
               c1.currStrLevel = msg.reader().readUTF();
               break;
            case Cmd.SMALLIMAGE_VERSION:
               short short2;
               SmallImage.newSmallVersion = new byte[short2 = msg.reader().readShort()];
               SmallImage.maxSmall = short2;
               SmallImage.imgNew = new Small[short2];

               for (int i26 = 0; i26 < short2; i26++) {
                  SmallImage.newSmallVersion[i26] = msg.reader().readByte();
               }
               break;
            case Cmd.ARCHIVEMENT:
               byte b15;
               if ((b15 = msg.reader().readByte()) != 0) {
                  if (b15 == 1) {
                     int l26 = msg.reader().readUnsignedByte();
                     if (Char.myCharz().arrArchive[l26] != null) {
                        Char.myCharz().arrArchive[l26].isRecieve = true;
                     }
                  }
                  break;
               }

               byte b65;
               if ((b65 = msg.reader().readByte()) <= 0) {
                  return;
               }

               Char.myCharz().arrArchive = new Archivement[b65];

               for (int k27 = 0; k27 < b65; k27++) {
                  Char.myCharz().arrArchive[k27] = new Archivement();
                  Char.myCharz().arrArchive[k27].info1 = k27 + 1 + ". " + msg.reader().readUTF();
                  Char.myCharz().arrArchive[k27].info2 = msg.reader().readUTF();
                  Char.myCharz().arrArchive[k27].money = msg.reader().readShort();
                  Char.myCharz().arrArchive[k27].isFinish = msg.reader().readBoolean();
                  Char.myCharz().arrArchive[k27].isRecieve = msg.reader().readBoolean();
               }

               GameCanvas.panel.setTypeArchivement();
               GameCanvas.panel.show();
               break;
            case Cmd.GET_IMAGE_SOURCE:
               if (ServerListScreen.stopDownload) {
                  return;
               }

               byte b16 = msg.reader().readByte();
               Res.outz("[Controler: cmd-74] action = " + b16);
               if (b16 == 0) {
                  int i27 = msg.reader().readInt();
                  String s19;
                  int l43 = (s19 = Rms.loadRMSString(Rms.rmsResVersion)) != null && s19 != "" ? Integer.parseInt(s19) : -1;
                  int k = l43;
                  if (l43 != -1 && k == i27) {
                     Res.outz("login ngay");
                     SmallImage.loadBigRMS();
                     SplashScr.imgLogo = null;
                     ServerListScreen.loadScreen = true;
                     if (GameCanvas.loginScr == null) {
                        GameCanvas.loginScr = new LoginScr();
                     }

                     if (GameCanvas.currentScreen != GameCanvas.selectCharScr) {
                        if (GameCanvas.currentScreen != GameCanvas.loginScr) {
                           GameCanvas.serverScreen.switchToMe();
                        } else {
                           GameCanvas.loginScr.doLogin();
                        }
                     }
                  } else {
                     GameCanvas.serverScreen.show2();
                  }
               }

               if (b16 == 1) {
                  ServerListScreen.nBig = msg.reader().readShort();
                  Service.gI().getResource((byte)2, (MyVector)null);
               }

               if (b16 == 2) {
                  try {
                     isLoadingData = true;
                     GameCanvas.endDlg();
                     String[] astring3 = Res.split(msg.reader().readUTF(), "/", 0);
                     String s20 = "x" + mGraphics.zoomLevel + astring3[astring3.length - 1];
                     int j28;
                     byte[] abyte7 = new byte[j28 = msg.reader().readInt()];
                     msg.reader().read(abyte7, 0, j28);
                     Res.outz("path save= " + s20 + " data save lent= " + abyte7.length + " === " + ServerListScreen.percent + "% " + ServerListScreen.nBig);
                     Rms.saveRMS(s20, abyte7);
                     ServerListScreen.percent = ++ServerListScreen.demPercent * 100 / ServerListScreen.nBig;
                     if (mSystem.clientType != 5) {
                     }
                  } catch (Exception exception26) {
                     GameCanvas.startOK(mResources.pls_restart_game_error, 8885, null);
                  }
               }

               if (b16 == 3) {
                  isLoadingData = false;
                  int j27 = msg.reader().readInt();
                  Res.outz("last version= " + j27);
                  Rms.saveRMSString(Rms.rmsResVersion, String.valueOf(j27));
                  Service.gI().getResource((byte)3, (MyVector)null);
                  GameCanvas.endDlg();
                  SplashScr.imgLogo = null;
                  SmallImage.loadBigRMS();
                  System.gc();
                  ServerListScreen.bigOk = true;
                  ServerListScreen.loadScreen = true;
                  GameScr.gI().loadGameScr();
                  GameScr.isLoadAllData = false;
                  Service.gI().updateData();
                  if (GameCanvas.currentScreen != GameCanvas.loginScr) {
                     GameCanvas.serverScreen.switchToMe();
                  }
               }
               break;
            case Cmd.BIG_MESSAGE:
               Res.outz("BIG MESSAGE .......................................");
               GameCanvas.endDlg();
               short short3 = msg.reader().readShort();
               String s2 = msg.reader().readUTF();
               (new Npc(-1, 0, 0, 0, 0, 0)).avatar = short3;
               GameScr.info1.addInfo(s2, 0);
               break;
            case Cmd.MAXSTAMINA:
               Char.myCharz().cMaxStamina = msg.reader().readShort();
               break;
            case Cmd.STAMINA:
               Char.myCharz().cStamina = msg.reader().readShort();
               break;
            case Cmd.REQUEST_ICON:
               this.iconReceivedCount++;
               int l = msg.reader().readInt();

               byte[] abyte2;
               try {
                  abyte2 = NinjaUtil.readByteArray(msg);
                  // as client 2.5.2 does: the slot may have been cleared (SmallImage.update) since the request
                  SmallImage.setLoaded(l, createImage(abyte2));
               } catch (Exception exception38) {
                  abyte2 = null;
                  SmallImage.loadFailed++;
                  if (SmallImage.imgNew != null && l >= 0 && l < SmallImage.imgNew.length && SmallImage.imgNew[l] != null) {
                     SmallImage.imgNew[l].img = Image.createRGBImage(new int[]{-2013265920}, 1, 1, true);
                  }
               }

               if (abyte2 != null && mGraphics.zoomLevel >= 1) {
                  Rms.saveRMS(mGraphics.zoomLevel + "Small" + l, abyte2);
                  SmallImage.fresh.addElement(new Object[] {new Integer(l), abyte2}); // for the manager's icon store
               }
               break;
            case Cmd.GET_EFFDATA:
               short short4 = msg.reader().readShort();
               byte[] abyte3 = NinjaUtil.readByteArray(msg);
               EffectData effectdata = Effect.getEffDataById(short4);
               byte b17;
               if ((b17 = msg.reader().readByte()) == 0) {
                  effectdata.readData(abyte3);
               } else {
                  effectdata.readDataNewBoss(abyte3, b17);
               }

               byte[] abyte4 = NinjaUtil.readByteArray(msg);
               effectdata.img = Image.createImage(abyte4, 0, abyte4.length);
               break;
            case Cmd.TELEPORT:
               InfoDlg.hide();
               int i1 = msg.reader().readInt();
               byte b18 = msg.reader().readByte();
               Res.outz("TELEPORT ..................................................." + b18);
               if (b18 == 0) {
                  break;
               }

               if (Char.myCharz().charID == i1) {
                  isStopReadMessage = true;
                  GameScr.lockTick = 500;
                  GameScr.gI().center = null;
                  if (b18 == 0 || b18 == 1 || b18 == 3) {
                     int i44 = b18 == 1 ? Char.myCharz().cgender : b18;
                     Teleport.addTeleport(new Teleport(Char.myCharz().cx, Char.myCharz().cy, Char.myCharz().head, Char.myCharz().cdir, 0, true, i44));
                  }

                  if (b18 == 2) {
                     GameScr.lockTick = 50;
                     Char.myCharz().hide();
                  }
               } else {
                  Char c37 = GameScr.findCharInMap(i1);
                  if ((b18 == 0 || b18 == 1 || b18 == 3) && c37 != null) {
                     c37.isTeleport1 = true;
                     Teleport teleport1;
                     (teleport1 = new Teleport(c37.cx, c37.cy, c37.head, c37.cdir, 0, false, b18 == 1 ? c37.cgender : b18)).id = i1;
                     Teleport.addTeleport(teleport1);
                  }

                  if (b18 == 2) {
                     c37.hide();
                  }
               }
               break;
            case Cmd.UPDATE_BAG:
               int j1 = msg.reader().readInt();
               short short5 = msg.reader().readShort();
               Char c2;
               if (j1 == Char.myCharz().charID) {
                  c2 = Char.myCharz();
               } else {
                  c2 = GameScr.findCharInMap(j1);
               }

               if (c2 == null) {
                  return;
               }

               c2.bag = short5;
               Effect.addEffData(c2);
               Res.outz("cmd:-64 UPDATE BAG PLAER = " + (c2 == null ? "" : c2.cName) + j1 + " BAG ID= " + short5);
               if (short5 == 30 && c2.me) {
                  GameScr.isBag30Usable = true;
               }
               break;
            case Cmd.GET_BAG:
               Res.outz("GET BAG");
               short short6 = msg.reader().readShort();
               byte b19 = msg.reader().readByte();
               ClanImage clanimage;
               (clanimage = new ClanImage()).ID = short6;
               if (b19 <= 0) {
                  break;
               }

               clanimage.idImage = new short[b19];

               for (int l28 = 0; l28 < b19; l28++) {
                  clanimage.idImage[l28] = msg.reader().readShort();
                  Res.outz("ID=  " + short6 + " frame= " + clanimage.idImage[l28]);
               }

               ClanImage.idImages.put(String.valueOf(short6), clanimage);
               break;
            case Cmd.CLAN_IMAGE:
               int k1 = msg.reader().readUnsignedByte();
               byte b20 = msg.reader().readByte();
               Res.outz("cmd: -62 CLAN_IMAGE id= " + k1 + " nImage= " + b20);
               ClanImage clanimage1;
               if (b20 <= 0 || (clanimage1 = ClanImage.getClanImage((short)k1)) == null) {
                  break;
               }

               clanimage1.idImage = new short[b20];

               for (int i29 = 0; i29 < b20; i29++) {
                  clanimage1.idImage[i29] = msg.reader().readShort();
                  if (clanimage1.idImage[i29] > 0) {
                     SmallImage.vKeys.addElement(String.valueOf(clanimage1.idImage[i29]));
                  }
               }
               break;
            case Cmd.UPDATE_CLANID:
               int l1;
               if ((l1 = msg.reader().readInt()) != Char.myCharz().charID) {
                  if (GameScr.findCharInMap(l1) != null) {
                     GameScr.findCharInMap(l1).clanID = msg.reader().readInt();
                     if (GameScr.findCharInMap(l1).clanID == -2) {
                        GameScr.findCharInMap(l1).isCopy = true;
                     }
                  }
               } else if (Char.myCharz().clan != null) {
                  Char.myCharz().clan.ID = msg.reader().readInt();
               }
               break;
            case Cmd.PLAYER_ATTACK_PLAYER:
               int i2 = msg.reader().readInt();
               int j2 = -1;
               if (i2 == Char.myCharz().charID) {
                  msg.reader().readByte();
                  msg.reader().readByte();
                  j2 = msg.reader().readInt();
               } else {
                  Char c38;
                  if ((c38 = GameScr.findCharInMap(i2)) == null) {
                     return;
                  }

                  if (c38.currentMovePoint != null) {
                     c38.setAfterImage(c38.cx, c38.cy, 10);
                     c38.cx = c38.currentMovePoint.xEnd;
                     c38.cy = c38.currentMovePoint.yEnd;
                  }

                  int j29 = msg.reader().readUnsignedByte();
                  if ((TileMap.tileTypeAtPixel(c38.cx, c38.cy) & 2) == 2) {
                     c38.setSkillPaint(GameScr.sks[j29], 0);
                  } else {
                     c38.setSkillPaint(GameScr.sks[j29], 1);
                  }

                  Char[] achar = new Char[msg.reader().readByte()];

                  int i30;
                  for (i30 = 0; i30 < achar.length; i30++) {
                     Char c41;
                     if ((j2 = msg.reader().readInt()) == Char.myCharz().charID) {
                        c41 = Char.myCharz();
                        if (!GameScr.isAutoPlaySuspended && GameScr.isAutoPlay && GameScr.canAutoPlay) {
                           Service.gI().requestChangeZone(-1);
                           GameScr.isAutoPlaySuspended = true;
                        }
                        nro.hook.core.EventBus.post(Cmd.PLAYER_ATTACK_PLAYER, i2, 0, c38); // Control Manager: event for the game thread
                     } else {
                        c41 = GameScr.findCharInMap(j2);
                        if (j2 == -Char.myCharz().charID) {
                           nro.hook.core.EventBus.post(Cmd.PLAYER_ATTACK_PLAYER, i2, 1, c38); // Control Manager: our pet hit (MOD DP 250 flag)
                        }
                     }

                     achar[i30] = c41;
                     if (i30 == 0) {
                        if (c38.cx <= c41.cx) {
                           c38.cdir = 1;
                        } else {
                           c38.cdir = -1;
                        }
                     }
                  }

                  if (i30 > 0) {
                     c38.attChars = new Char[i30];

                     for (int j30 = 0; j30 < c38.attChars.length; j30++) {
                        c38.attChars[j30] = achar[j30];
                     }

                     c38.mobFocus = null;
                     c38.charFocus = c38.attChars[0];
                  }
               }

               try {
                  if (msg.reader().readByte() == 1) {
                     byte b67 = msg.reader().readByte();
                     if (j2 == Char.myCharz().charID) {
                        Char c39 = Char.myCharz();
                        long k29 = msg.reader().readLong();
                        c39.isDie = msg.reader().readBoolean();
                        if (c39.isDie) {
                           Char.isLockKey = true;
                        }

                        boolean flag6 = msg.reader().readBoolean();
                        c39.isCrit = flag6;
                        c39.isMob = false;
                        c39.damHP = k29;
                        if (b67 == 0) {
                           c39.doInjure(k29, 0L, flag6, false);
                        }
                     } else {
                        Char c40;
                        if ((c40 = GameScr.findCharInMap(j2)) == null) {
                           return;
                        }

                        long l29 = msg.reader().readLong();
                        c40.isDie = msg.reader().readBoolean();
                        boolean flag7 = msg.reader().readBoolean();
                        c40.isCrit = flag7;
                        c40.isMob = false;
                        c40.damHP = l29;
                        if (b67 == 0) {
                           c40.doInjure(l29, 0L, flag7, false);
                        }
                     }
                  }
               } catch (Exception exception31) {
               }
               break;
            case Cmd.PLAYER_VS_PLAYER:
               byte b21 = msg.reader().readByte();
               GameScr gamescr = GameScr.gI();
               int k2 = msg.reader().readInt();
               msg.reader().readInt();
               gamescr.showPvpInvite(k2, msg.reader().readUTF(), b21);
               break;
            case Cmd.CLAN_INVITE:
               String s3 = msg.reader().readUTF();
               int l2 = msg.reader().readInt();
               int i3 = msg.reader().readInt();
               GameScr.gI().clanInvite(s3, l2, i3);
               break;
            case Cmd.CLAN_INFO:
               Res.outz("MY CLAN INFO");
               InfoDlg.hide();
               int j3 = msg.reader().readInt();
               Res.outz("clanId= " + j3);
               if (j3 == -1) {
                  Char.myCharz().clan = null;
                  ClanMessage.vMessage.removeAllElements();
                  if (GameCanvas.panel.member != null) {
                     GameCanvas.panel.member.removeAllElements();
                  }

                  if (GameCanvas.panel.myMember != null) {
                     GameCanvas.panel.myMember.removeAllElements();
                  }

                  if (GameCanvas.currentScreen == GameScr.gI()) {
                     GameCanvas.panel.setTabClans();
                  }

                  return;
               }

               GameCanvas.panel.tabIcon = null;
               if (Char.myCharz().clan == null) {
                  Char.myCharz().clan = new Clan();
               }

               Char.myCharz().clan.ID = j3;
               Char.myCharz().clan.name = msg.reader().readUTF();
               Char.myCharz().clan.slogan = msg.reader().readUTF();
               Char.myCharz().clan.imgID = msg.reader().readShort();
               Char.myCharz().clan.powerPoint = msg.reader().readUTF();
               Char.myCharz().clan.leaderName = msg.reader().readUTF();
               Char.myCharz().clan.currMember = msg.reader().readUnsignedByte();
               Char.myCharz().clan.maxMember = msg.reader().readUnsignedByte();
               Char.myCharz().role = msg.reader().readByte();
               Char.myCharz().clan.clanPoint = msg.reader().readInt();
               Char.myCharz().clan.level = msg.reader().readByte();
               GameCanvas.panel.myMember = new MyVector("GameCanvas.panel.myMember ");

               for (int k30 = 0; k30 < Char.myCharz().clan.currMember; k30++) {
                  Member member2;
                  (member2 = new Member()).id = msg.reader().readInt();
                  member2.head = msg.reader().readShort();
                  member2.headIcon = msg.reader().readShort();
                  member2.leg = msg.reader().readShort();
                  member2.body = msg.reader().readShort();
                  member2.name = msg.reader().readUTF();
                  member2.role = msg.reader().readByte();
                  member2.powerPoint = msg.reader().readUTF();
                  member2.donate = msg.reader().readInt();
                  member2.receive_donate = msg.reader().readInt();
                  member2.clanPoint = msg.reader().readInt();
                  member2.curClanPoint = msg.reader().readInt();
                  member2.joinTime = NinjaUtil.getDate(msg.reader().readInt());
                  GameCanvas.panel.myMember.addElement(member2);
               }

               j3 = msg.reader().readUnsignedByte();

               for (int l30 = 0; l30 < j3; l30++) {
                  readClanMsg(msg, -1);
               }

               if (GameCanvas.panel.isSearchClan || GameCanvas.panel.isViewMember || GameCanvas.panel.isMessage) {
                  GameCanvas.panel.setTabClans();
               }
               break;
            case Cmd.CLAN_UPDATE:
               byte b22;
               if ((b22 = msg.reader().readByte()) == 0) {
                  Member member;
                  (member = new Member()).id = msg.reader().readInt();
                  member.head = msg.reader().readShort();
                  member.headIcon = msg.reader().readShort();
                  member.leg = msg.reader().readShort();
                  member.body = msg.reader().readShort();
                  member.name = msg.reader().readUTF();
                  member.role = msg.reader().readByte();
                  member.powerPoint = msg.reader().readUTF();
                  member.donate = msg.reader().readInt();
                  member.receive_donate = msg.reader().readInt();
                  member.clanPoint = msg.reader().readInt();
                  member.joinTime = NinjaUtil.getDate(msg.reader().readInt());
                  if (GameCanvas.panel.myMember == null) {
                     GameCanvas.panel.myMember = new MyVector("ameCanvas.panel.myMember");
                  }

                  GameCanvas.panel.myMember.addElement(member);
                  GameCanvas.panel.initTabClans();
               }

               if (b22 == 1) {
                  GameCanvas.panel.myMember.removeElementAt(msg.reader().readByte());
                  GameCanvas.panel.currentListLength--;
                  GameCanvas.panel.initTabClans();
               }

               if (b22 != 2) {
                  break;
               }

               Member member1;
               (member1 = new Member()).id = msg.reader().readInt();
               member1.head = msg.reader().readShort();
               member1.headIcon = msg.reader().readShort();
               member1.leg = msg.reader().readShort();
               member1.body = msg.reader().readShort();
               member1.name = msg.reader().readUTF();
               member1.role = msg.reader().readByte();
               member1.powerPoint = msg.reader().readUTF();
               member1.donate = msg.reader().readInt();
               member1.receive_donate = msg.reader().readInt();
               member1.clanPoint = msg.reader().readInt();
               member1.joinTime = NinjaUtil.getDate(msg.reader().readInt());

               for (int j31 = 0; j31 < GameCanvas.panel.myMember.size(); j31++) {
                  Member member4;
                  if ((member4 = (Member)GameCanvas.panel.myMember.elementAt(j31)).id == member1.id) {
                     if (Char.myCharz().charID == member1.id) {
                        Char.myCharz().role = member1.role;
                     }

                     GameCanvas.panel.myMember.removeElement(member4);
                     GameCanvas.panel.myMember.insertElementAt(member1, j31);
                     return;
                  }
               }
               break;
            case Cmd.CLAN_MESSAGE:
               InfoDlg.hide();
               readClanMsg(msg, 0);
               if (GameCanvas.panel.isMessage && GameCanvas.panel.type == 5) {
                  GameCanvas.panel.initTabClans();
               }
               break;
            case Cmd.CLAN_MEMBER:
               InfoDlg.hide();
               GameCanvas.panel.member = new MyVector(".panel.member");
               byte b23 = msg.reader().readByte();

               for (int i31 = 0; i31 < b23; i31++) {
                  Member member3;
                  (member3 = new Member()).id = msg.reader().readInt();
                  member3.head = msg.reader().readShort();
                  member3.headIcon = msg.reader().readShort();
                  member3.leg = msg.reader().readShort();
                  member3.body = msg.reader().readShort();
                  member3.name = msg.reader().readUTF();
                  member3.role = msg.reader().readByte();
                  member3.powerPoint = msg.reader().readUTF();
                  member3.donate = msg.reader().readInt();
                  member3.receive_donate = msg.reader().readInt();
                  member3.clanPoint = msg.reader().readInt();
                  member3.joinTime = NinjaUtil.getDate(msg.reader().readInt());
                  GameCanvas.panel.member.addElement(member3);
               }

               GameCanvas.panel.isViewMember = true;
               GameCanvas.panel.isSearchClan = false;
               GameCanvas.panel.isMessage = false;
               GameCanvas.panel.currentListLength = GameCanvas.panel.member.size() + 2;
               GameCanvas.panel.initTabClans();
               break;
            case Cmd.CLAN_SEARCH:
               InfoDlg.hide();
               byte b24 = msg.reader().readByte();
               Res.outz("clan = " + b24);
               if (b24 == 0) {
                  GameCanvas.panel.clanReport = mResources.clanNotFound;
                  GameCanvas.panel.clans = null;
               } else {
                  GameCanvas.panel.clans = new Clan[b24];
                  Res.outz("clan search lent= " + GameCanvas.panel.clans.length);

                  for (int k31 = 0; k31 < GameCanvas.panel.clans.length; k31++) {
                     GameCanvas.panel.clans[k31] = new Clan();
                     GameCanvas.panel.clans[k31].ID = msg.reader().readInt();
                     GameCanvas.panel.clans[k31].name = msg.reader().readUTF();
                     GameCanvas.panel.clans[k31].slogan = msg.reader().readUTF();
                     GameCanvas.panel.clans[k31].imgID = msg.reader().readShort();
                     GameCanvas.panel.clans[k31].powerPoint = msg.reader().readUTF();
                     GameCanvas.panel.clans[k31].leaderName = msg.reader().readUTF();
                     GameCanvas.panel.clans[k31].currMember = msg.reader().readUnsignedByte();
                     GameCanvas.panel.clans[k31].maxMember = msg.reader().readUnsignedByte();
                     GameCanvas.panel.clans[k31].date = msg.reader().readInt();
                  }
               }

               GameCanvas.panel.isSearchClan = true;
               GameCanvas.panel.isViewMember = false;
               GameCanvas.panel.isMessage = false;
               if (GameCanvas.panel.isSearchClan) {
                  GameCanvas.panel.initTabClans();
               }
               break;
            case Cmd.CLAN_CREATE_INFO:
               InfoDlg.hide();
               byte b25 = msg.reader().readByte();
               Res.outz("cAction= " + b25);
               if (b25 == 1 || b25 == 3) {
                  GameCanvas.endDlg();
                  ClanImage.vClanImage.removeAllElements();
                  short short52 = msg.reader().readShort();

                  for (int l31 = 0; l31 < short52; l31++) {
                     ClanImage clanimage2;
                     (clanimage2 = new ClanImage()).ID = msg.reader().readShort();
                     clanimage2.name = msg.reader().readUTF();
                     clanimage2.xu = msg.reader().readInt();
                     clanimage2.luong = msg.reader().readInt();
                     if (!ClanImage.isExistClanImage(clanimage2.ID)) {
                        ClanImage.getClanImage(clanimage2);
                     } else {
                        ClanImage.getClanImage((short)clanimage2.ID).name = clanimage2.name;
                        ClanImage.getClanImage((short)clanimage2.ID).xu = clanimage2.xu;
                        ClanImage.getClanImage((short)clanimage2.ID).luong = clanimage2.luong;
                     }
                  }

                  if (Char.myCharz().clan != null) {
                     GameCanvas.panel.openTabClanIcon();
                  }
               }

               if (b25 == 4) {
                  Char.myCharz().clan.imgID = msg.reader().readShort();
                  Char.myCharz().clan.slogan = msg.reader().readUTF();
                  Res.outz("change slogan " + Char.myCharz().clan.slogan);
               }
               break;
            case Cmd.SKILL_NOT_FOCUS:
               byte b26 = msg.reader().readByte();
               int k3 = msg.reader().readInt();
               short short7 = msg.reader().readShort();
               Res.outz(">.SKILL_NOT_FOCUS  skill type= " + b26 + "   player use= " + k3);
               if (b26 == 20) {
                  byte b68 = msg.reader().readByte();
                  byte b70 = msg.reader().readByte();
                  short short54 = msg.reader().readShort();
                  boolean flag10 = msg.reader().readByte() != 0;
                  byte b75 = msg.reader().readByte();
                  byte b78 = -1;

                  try {
                     b78 = msg.reader().readByte();
                  } catch (Exception exception25) {
                  }

                  Res.outz(">.SKILL_NOT_FOCUS  skill playerDir= " + b70);
                  Char c46;
                  if (Char.myCharz().charID == k3) {
                     c46 = Char.myCharz();
                  } else {
                     c46 = GameScr.findCharInMap(k3);
                  }

                  c46.SetSkillPaint_NEW(short7, flag10, b68, b75, b70, short54, b78);
               }

               if (b26 == 21) {
                  Point point;
                  (point = new Point()).x = msg.reader().readShort();
                  point.y = msg.reader().readShort();
                  short short53 = msg.reader().readShort();
                  short short55 = msg.reader().readShort();
                  byte b73 = 0;
                  byte b76 = -1;
                  Point[] apoint = null;
                  Char c47;
                  if (Char.myCharz().charID == k3) {
                     c47 = Char.myCharz();
                  } else {
                     c47 = GameScr.findCharInMap(k3);
                  }

                  try {
                     b73 = msg.reader().readByte();
                     byte b79;
                     if ((b79 = msg.reader().readByte()) > 0) {
                        apoint = new Point[b79];

                        for (int j34 = 0; j34 < apoint.length; j34++) {
                           apoint[j34] = new Point();
                           apoint[j34].type = msg.reader().readByte();
                           if (apoint[j34].type == 0) {
                              apoint[j34].id = msg.reader().readByte();
                           } else {
                              apoint[j34].id = msg.reader().readInt();
                           }
                        }
                     }
                  } catch (Exception exception37) {
                  }

                  try {
                     b76 = msg.reader().readByte();
                  } catch (Exception exception24) {
                  }

                  Res.outz(">.SKILL_NOT_FOCUS  skill targetDame= " + point.x + ":" + point.y + "    c:" + c47.cx + ":" + c47.cy + "   cdir:" + c47.cdir);
                  c47.SetSkillPaint_STT(1, short7, point, short53, short55, b73, apoint, b76);
               }

               if (b26 == 0) {
                  Res.outz("id use= " + k3);
                  if (Char.myCharz().charID != k3) {
                     Char c42;
                     if ((TileMap.tileTypeAtPixel((c42 = GameScr.findCharInMap(k3)).cx, c42.cy) & 2) == 2) {
                        c42.setSkillPaint(GameScr.sks[short7], 0);
                     } else {
                        c42.setSkillPaint(GameScr.sks[short7], 1);
                        c42.delayFall = 20;
                     }
                  } else {
                     Char.myCharz();
                     Res.outz("LOAD LAST SKILL");
                  }

                  byte b69 = msg.reader().readByte();
                  Res.outz("npc size= " + b69);

                  for (int i32 = 0; i32 < b69; i32++) {
                     byte b72 = msg.reader().readByte();
                     byte b74 = msg.reader().readByte();
                     Res.outz("index= " + b72);
                     if (short7 >= 42 && short7 <= 48) {
                        ((Mob)GameScr.vMob.elementAt(b72)).isFreez = true;
                        ((Mob)GameScr.vMob.elementAt(b72)).seconds = b74;
                        Mob mob19 = (Mob)GameScr.vMob.elementAt(b72);
                        GameScr.vMob.elementAt(b72);
                        mob19.last = System.currentTimeMillis();
                     }
                  }

                  byte b71 = msg.reader().readByte();

                  for (int k32 = 0; k32 < b71; k32++) {
                     int i33 = msg.reader().readInt();
                     byte b77 = msg.reader().readByte();
                     Res.outz("player ID= " + i33 + " my ID= " + Char.myCharz().charID);
                     if (short7 >= 42 && short7 <= 48) {
                        if (i33 == Char.myCharz().charID) {
                           if (!Char.myCharz().isFlyAndCharge && !Char.myCharz().isStandAndCharge) {
                              GameScr.gI().isFreez = true;
                              Char.myCharz().isFreez = true;
                              Char.myCharz().freezSeconds = b77;
                              Char c44 = Char.myCharz();
                              Char.myCharz();
                              c44.freezLastTick = System.currentTimeMillis();
                              Char.myCharz().isLockMove = true;
                           }
                        } else {
                           Char c45;
                           if ((c45 = GameScr.findCharInMap(i33)) != null && !c45.isFlyAndCharge && !c45.isStandAndCharge) {
                              c45.isFreez = true;
                              c45.seconds = b77;
                              c45.freezSeconds = b77;
                              GameScr.findCharInMap(i33);
                              c45.freezLastTick = System.currentTimeMillis();
                           }
                        }
                     }
                  }
               }

               if (b26 == 1 && k3 != Char.myCharz().charID) {
                  try {
                     GameScr.findCharInMap(k3).isCharge = true;
                  } catch (Exception exception23) {
                     exception23.printStackTrace();
                  }
               }

               if (b26 == 3) {
                  if (k3 == Char.myCharz().charID) {
                     Char.myCharz().isCharge = false;
                     SoundMn.gI();
                     Char.myCharz();
                  } else {
                     try {
                        GameScr.findCharInMap(k3).isCharge = false;
                     } catch (Exception exception22) {
                        exception22.printStackTrace();
                     }
                  }
               }

               if (b26 == 4) {
                  if (k3 == Char.myCharz().charID) {
                     Char.myCharz().seconds = msg.reader().readShort() - 1000;
                     Char.myCharz().chargeStartTime = System.currentTimeMillis();
                     Res.outz(" <1> Tra ve thoi gian gong   = " + Char.myCharz().seconds + " last= " + Char.myCharz().chargeStartTime);
                  } else if (GameScr.findCharInMap(k3) != null) {
                     Char c43;
                     int j32;
                     if ((j32 = (c43 = GameScr.findCharInMap(k3)).cgender) == 0) {
                        if (TileMap.mapID != 170) {
                           c43.useChargeSkill(false);
                        } else {
                           if (short7 >= 77 && short7 <= 83) {
                              c43.useChargeSkill(true);
                           }

                           if (short7 >= 70 && short7 <= 76) {
                              c43.useChargeSkill(false);
                           }
                        }
                     } else if (j32 == 1) {
                        if (TileMap.mapID != 170) {
                           c43.useChargeSkill(true);
                        } else {
                           boolean flag8 = true;
                           if (short7 >= 70 && short7 <= 76) {
                              flag8 = false;
                           }

                           if (short7 >= 77 && short7 <= 83) {
                              flag8 = true;
                           }

                           c43.useChargeSkill(flag8);
                        }
                     } else if (TileMap.mapID == 170) {
                        boolean flag9 = true;
                        if (short7 >= 70 && short7 <= 76) {
                           flag9 = false;
                        }

                        if (short7 >= 77 && short7 <= 83) {
                           flag9 = true;
                        }

                        c43.useChargeSkill(flag9);
                     }

                     c43.skillTemplateId = short7;
                     if (short7 >= 70 && short7 <= 76) {
                        c43.isUseSkillAfterCharge = true;
                     }

                     c43.seconds = msg.reader().readShort();
                     c43.chargeStartTime = System.currentTimeMillis();
                  }
               }

               if (b26 == 5) {
                  if (k3 == Char.myCharz().charID) {
                     Char.myCharz().stopUseChargeSkill();
                  } else if (GameScr.findCharInMap(k3) != null) {
                     GameScr.findCharInMap(k3).stopUseChargeSkill();
                  }
               }

               if (b26 == 6) {
                  if (k3 == Char.myCharz().charID) {
                     Char.myCharz().setAutoSkillPaint(GameScr.sks[short7], 0);
                  } else if (GameScr.findCharInMap(k3) != null) {
                     GameScr.findCharInMap(k3).setAutoSkillPaint(GameScr.sks[short7], 0);
                     SoundMn.gI();
                  }
               }

               if (b26 == 7) {
                  if (k3 == Char.myCharz().charID) {
                     Char.myCharz().seconds = msg.reader().readShort();
                     Res.outz("second = " + Char.myCharz().seconds);
                     Char.myCharz().chargeStartTime = System.currentTimeMillis();
                  } else if (GameScr.findCharInMap(k3) != null) {
                     GameScr.findCharInMap(k3).useChargeSkill(true);
                     GameScr.findCharInMap(k3).seconds = msg.reader().readShort();
                     GameScr.findCharInMap(k3).chargeStartTime = System.currentTimeMillis();
                     SoundMn.gI();
                  }
               }

               if (b26 == 8 && k3 != Char.myCharz().charID && GameScr.findCharInMap(k3) != null) {
                  GameScr.findCharInMap(k3).setAutoSkillPaint(GameScr.sks[short7], 0);
               }
               break;
            case Cmd.SHOP:
               boolean flag = false;
               if (GameCanvas.w > 2 * Panel.WIDTH_PANEL) {
                  flag = true;
               }

               byte b27 = msg.reader().readByte();
               int l3 = msg.reader().readUnsignedByte();
               Char.myCharz().arrItemShop = new Item[l3][];
               GameCanvas.panel.shopTabName = new String[l3][2];
               if (b27 == 2) {
                  GameCanvas.panel.maxPageShop = new int[l3];
                  GameCanvas.panel.currPageShop = new int[l3];
               }

               for (int l32 = 0; l32 < l3; l32++) {
                  String[] astring4 = Res.split(msg.reader().readUTF(), "\n", 0);
                  if (b27 == 2) {
                     GameCanvas.panel.maxPageShop[l32] = msg.reader().readUnsignedByte();
                  }

                  if (astring4.length == 2) {
                     GameCanvas.panel.shopTabName[l32] = astring4;
                  }

                  if (astring4.length == 1) {
                     GameCanvas.panel.shopTabName[l32][0] = astring4[0];
                     GameCanvas.panel.shopTabName[l32][1] = "";
                  }

                  int j33 = msg.reader().readUnsignedByte();
                  Char.myCharz().arrItemShop[l32] = new Item[j33];
                  Panel.strWantToBuy = mResources.whatToBuy;
                  if (b27 == 1) {
                     Panel.strWantToBuy = mResources.whatToLearn;
                  }

                  for (int k33 = 0; k33 < j33; k33++) {
                     short short56;
                     if ((short56 = msg.reader().readShort()) != -1) {
                        Char.myCharz().arrItemShop[l32][k33] = new Item();
                        Char.myCharz().arrItemShop[l32][k33].template = ItemTemplates.get(short56);
                        Panel.strWantToBuy = mResources.whatToBuy;
                        if (b27 == 8) {
                           Char.myCharz().arrItemShop[l32][k33].buyCoin = msg.reader().readInt();
                           Char.myCharz().arrItemShop[l32][k33].buyGold = msg.reader().readInt();
                           Char.myCharz().arrItemShop[l32][k33].quantity = msg.reader().readInt();
                        } else if (b27 == 4) {
                           Char.myCharz().arrItemShop[l32][k33].reason = msg.reader().readUTF();
                        } else if (b27 == 0) {
                           Char.myCharz().arrItemShop[l32][k33].buyCoin = msg.reader().readInt();
                           Char.myCharz().arrItemShop[l32][k33].buyGold = msg.reader().readInt();
                        } else if (b27 == 1) {
                           Char.myCharz().arrItemShop[l32][k33].powerRequire = msg.reader().readLong();
                           Panel.strWantToBuy = mResources.whatToLearn;
                        } else if (b27 == 2) {
                           Char.myCharz().arrItemShop[l32][k33].itemId = msg.reader().readShort();
                           Char.myCharz().arrItemShop[l32][k33].buyCoin = msg.reader().readInt();
                           Char.myCharz().arrItemShop[l32][k33].buyGold = msg.reader().readInt();
                           Char.myCharz().arrItemShop[l32][k33].buyType = msg.reader().readByte();
                           Char.myCharz().arrItemShop[l32][k33].quantity = msg.reader().readInt();
                           Char.myCharz().arrItemShop[l32][k33].isMe = msg.reader().readByte();
                        } else if (b27 == 3) {
                           Char.myCharz().arrItemShop[l32][k33].isBuySpec = true;
                           Char.myCharz().arrItemShop[l32][k33].iconSpec = msg.reader().readShort();
                           Char.myCharz().arrItemShop[l32][k33].buySpec = msg.reader().readInt();
                        }

                        int i34;
                        if ((i34 = msg.reader().readUnsignedByte()) != 0) {
                           Char.myCharz().arrItemShop[l32][k33].itemOption = new ItemOption[i34];

                           for (int l34 = 0; l34 < Char.myCharz().arrItemShop[l32][k33].itemOption.length; l34++) {
                              ItemOption itemoption2;
                              if ((itemoption2 = readItemOption(msg)) != null) {
                                 Char.myCharz().arrItemShop[l32][k33].itemOption[l34] = itemoption2;
                                 Char.myCharz().arrItemShop[l32][k33].compare = GameCanvas.panel.getCompare(Char.myCharz().arrItemShop[l32][k33]);
                              }
                           }
                        }

                        byte b80 = msg.reader().readByte();
                        Char.myCharz().arrItemShop[l32][k33].newItem = b80 != 0;
                        if (msg.reader().readByte() == 1) {
                           short short57 = msg.reader().readShort();
                           short short59 = msg.reader().readShort();
                           short short61 = msg.reader().readShort();
                           short short64 = msg.reader().readShort();
                           Char.myCharz().arrItemShop[l32][k33].setPartTemp(short57, short59, short61, short64);
                        }

                        if (b27 == 2 && TaiptMidlet.VERSION >= 237) {
                           Char.myCharz().arrItemShop[l32][k33].nameNguoiKyGui = msg.reader().readUTF();
                           Res.err("nguoi ki gui  " + Char.myCharz().arrItemShop[l32][k33].nameNguoiKyGui);
                        }
                     }
                  }
               }

               if (flag) {
                  if (b27 != 2) {
                     (GameCanvas.panel2 = new Panel()).tabName[7] = new String[][]{{""}};
                     GameCanvas.panel2.setTypeBodyOnly();
                     GameCanvas.panel2.show();
                  } else {
                     GameCanvas.panel2 = null;
                  }
               }

               GameCanvas.panel.tabName[1] = GameCanvas.panel.shopTabName;
               GameCanvas.panel.setTypeShop(b27);
               GameCanvas.panel.show();
               break;
            case Cmd.USE_ITEM:
               byte b28 = msg.reader().readByte();
               byte b29 = msg.reader().readByte();
               byte b30 = msg.reader().readByte();
               String s4 = msg.reader().readUTF();
               if (!nro.hook.item.DropQueue.takePrompt(b28, b29, b30)) { // Control Manager: Item auto bỏ confirms its own drop
                  GameCanvas.panel.itemRequest(b28, s4, b29, b30);
               }
               break;
            case Cmd.ME_LOAD_POINT:
               Char.myCharz().cHPGoc = msg.readInt();
               Char.myCharz().cMPGoc = msg.readInt();
               Char.myCharz().cDamGoc = msg.reader().readInt();
               Char.myCharz().cHPFull = msg.reader().readLong();
               Char.myCharz().cMPFull = msg.reader().readLong();
               Char.myCharz().cHP = msg.reader().readLong();
               Char.myCharz().cMP = msg.reader().readLong();
               Char.myCharz().cspeed = msg.reader().readByte();
               Char.myCharz().hpFrom1000TiemNang = msg.reader().readByte();
               Char.myCharz().mpFrom1000TiemNang = msg.reader().readByte();
               Char.myCharz().damFrom1000TiemNang = msg.reader().readByte();
               Char.myCharz().cDamFull = msg.reader().readLong();
               Char.myCharz().cDefull = msg.reader().readLong();
               Char.myCharz().cCriticalFull = msg.reader().readByte();
               Char.myCharz().cTiemNang = msg.reader().readLong();
               Char.myCharz().expForOneAdd = msg.reader().readShort();
               Char.myCharz().cDefGoc = msg.reader().readInt();
               Char.myCharz().cCriticalGoc = msg.reader().readByte();
               Char.myCharz().cDamReduce = msg.reader().readByte();
               Char.myCharz().cCritDamage = msg.reader().readShort();
               nro.hook.core.EventBus.post(Cmd.ME_LOAD_POINT, Char.myCharz().cspeed, 0, null); // Control Manager: event for the game thread
               InfoDlg.hide();
               break;
            case Cmd.UPDATE_CAPTION:
               byte b31 = msg.reader().readByte();
               Char.myCharz().strLevel = new String[b31];

               for (int l33 = 0; l33 < b31; l33++) {
                  String s21 = msg.reader().readUTF();
                  Char.myCharz().strLevel[l33] = s21;
               }
               break;
            case Cmd.BODY:
               byte b32 = msg.reader().readByte();
               Res.outz("cAction= " + b32);
               if (b32 == 0) {
                  Char.myCharz().head = msg.reader().readShort();
                  Char.myCharz().setDefaultPart();
                  int k34 = msg.reader().readUnsignedByte();
                  Res.outz("num body = " + k34);
                  Char.myCharz().arrItemBody = new Item[k34];

                  for (int j35 = 0; j35 < k34; j35++) {
                     short short58;
                     if ((short58 = msg.reader().readShort()) != -1) {
                        Char.myCharz().arrItemBody[j35] = new Item();
                        Char.myCharz().arrItemBody[j35].template = ItemTemplates.get(short58);
                        byte b83 = Char.myCharz().arrItemBody[j35].template.type;
                        Char.myCharz().arrItemBody[j35].quantity = msg.reader().readInt();
                        Char.myCharz();
                        msg.reader().readUTF();
                        Char.myCharz();
                        msg.reader().readUTF();
                        int j37;
                        if ((j37 = msg.reader().readUnsignedByte()) != 0) {
                           Char.myCharz().arrItemBody[j35].itemOption = new ItemOption[j37];

                           for (int j38 = 0; j38 < Char.myCharz().arrItemBody[j35].itemOption.length; j38++) {
                              ItemOption itemoption4;
                              if ((itemoption4 = readItemOption(msg)) != null) {
                                 Char.myCharz().arrItemBody[j35].itemOption[j38] = itemoption4;
                              }
                           }
                        }

                        if (b83 == 0) {
                           Char.myCharz().body = Char.myCharz().arrItemBody[j35].template.part;
                        } else if (b83 == 1) {
                           Char.myCharz().leg = Char.myCharz().arrItemBody[j35].template.part;
                        }
                     }
                  }
               }

               Res.outz("head= " + Char.myCharz().head + " body= " + Char.myCharz().body + " leg= " + Char.myCharz().leg);
               break;
            case Cmd.BAG:
               byte b33 = msg.reader().readByte();
               Res.outz("cAction= " + b33);
               GameScr.hasCapsuleSpecial = false;
               GameScr.hasCapsuleNormal = false;
               if (b33 == 0) {
                  int i35 = msg.reader().readUnsignedByte();
                  Char.myCharz().arrItemBag = new Item[i35];
                  GameScr.hpPotion = 0;
                  Res.outz("numC=" + i35);

                  for (int l35 = 0; l35 < i35; l35++) {
                     short short60;
                     if ((short60 = msg.reader().readShort()) != -1) {
                        Char.myCharz().arrItemBag[l35] = new Item();
                        Char.myCharz().arrItemBag[l35].template = ItemTemplates.get(short60);
                        Char.myCharz().arrItemBag[l35].quantity = msg.reader().readInt();
                        Char.myCharz();
                        msg.reader().readUTF();
                        Char.myCharz();
                        msg.reader().readUTF();
                        Char.myCharz().arrItemBag[l35].indexUI = l35;
                        int i37;
                        if ((i37 = msg.reader().readUnsignedByte()) != 0) {
                           Char.myCharz().arrItemBag[l35].itemOption = new ItemOption[i37];

                           for (int i38 = 0; i38 < Char.myCharz().arrItemBag[l35].itemOption.length; i38++) {
                              ItemOption itemoption3;
                              if ((itemoption3 = readItemOption(msg)) != null) {
                                 Char.myCharz().arrItemBag[l35].itemOption[i38] = itemoption3;
                              }
                           }

                           Char.myCharz().arrItemBag[l35].compare = GameCanvas.panel.getCompare(Char.myCharz().arrItemBag[l35]);
                        }

                        Char.myCharz();
                        if (Char.myCharz().arrItemBag[l35].template.type == 6) {
                           GameScr.hpPotion = GameScr.hpPotion + Char.myCharz().arrItemBag[l35].quantity;
                        }

                        if (Char.myCharz().arrItemBag[l35].template.id == 194) {
                           GameScr.hasCapsuleSpecial = Char.myCharz().arrItemBag[l35].quantity > 0;
                        } else if (Char.myCharz().arrItemBag[l35].template.id == 193 && !GameScr.hasCapsuleSpecial) {
                           GameScr.hasCapsuleNormal = Char.myCharz().arrItemBag[l35].quantity > 0;
                        }
                     }
                  }
               }

               if (b33 == 2) {
                  byte b81 = msg.reader().readByte();
                  int i36 = msg.reader().readInt();
                  int l36 = Char.myCharz().arrItemBag[b81].quantity;
                  short short63 = Char.myCharz().arrItemBag[b81].template.id;
                  Char.myCharz().arrItemBag[b81].quantity = i36;
                  if (Char.myCharz().arrItemBag[b81].quantity < l36 && Char.myCharz().arrItemBag[b81].template.type == 6) {
                     GameScr.hpPotion = GameScr.hpPotion - (l36 - Char.myCharz().arrItemBag[b81].quantity);
                  }

                  if (Char.myCharz().arrItemBag[b81].quantity == 0) {
                     Char.myCharz().arrItemBag[b81] = null;
                  }

                  if (short63 == 194) {
                     GameScr.hasCapsuleSpecial = i36 > 0;
                  } else if (short63 == 193) {
                     GameScr.hasCapsuleNormal = i36 > 0;
                  }
               }
               nro.hook.core.EventBus.post(Cmd.BAG, b33, 0, null); // Control Manager: event for the game thread
               break;
            case Cmd.BOX:
               byte b34 = msg.reader().readByte();
               Res.outz("cAction= " + b34);
               if (b34 == 0) {
                  int k35 = msg.reader().readUnsignedByte();
                  Char.myCharz().arrItemBox = new Item[k35];
                  GameCanvas.panel.hasUse = 0;

                  for (int j36 = 0; j36 < k35; j36++) {
                     short short62;
                     if ((short62 = msg.reader().readShort()) != -1) {
                        Char.myCharz().arrItemBox[j36] = new Item();
                        Char.myCharz().arrItemBox[j36].template = ItemTemplates.get(short62);
                        Char.myCharz().arrItemBox[j36].quantity = msg.reader().readInt();
                        Char.myCharz();
                        msg.reader().readUTF();
                        Char.myCharz();
                        msg.reader().readUTF();
                        int l37;
                        if ((l37 = msg.reader().readUnsignedByte()) != 0) {
                           Char.myCharz().arrItemBox[j36].itemOption = new ItemOption[l37];

                           for (int k38 = 0; k38 < Char.myCharz().arrItemBox[j36].itemOption.length; k38++) {
                              ItemOption itemoption5;
                              if ((itemoption5 = readItemOption(msg)) != null) {
                                 Char.myCharz().arrItemBox[j36].itemOption[k38] = itemoption5;
                              }
                           }
                        }

                        GameCanvas.panel.hasUse++;
                     }
                  }
               }

               if (b34 == 1) {
                  boolean flag11 = false;

                  try {
                     if (msg.reader().readByte() == 1) {
                        flag11 = true;
                     }
                  } catch (Exception exception21) {
                  }

                  GameCanvas.panel.setTypeBox();
                  GameCanvas.panel.isBoxClan = flag11;
                  GameCanvas.panel.show();
               }

               if (b34 == 2) {
                  byte b82 = msg.reader().readByte();
                  int k36 = msg.reader().readInt();
                  Char.myCharz().arrItemBox[b82].quantity = k36;
                  if (Char.myCharz().arrItemBox[b82].quantity == 0) {
                     Char.myCharz().arrItemBox[b82] = null;
                  }
               }
               break;
            case Cmd.MAGIC_TREE:
               byte b35 = msg.reader().readByte();
               Res.outz("act= " + b35);
               if (b35 == 0 && GameScr.gI().magicTree != null) {
                  Res.outz("toi duoc day");
                  MagicTree magictree;
                  (magictree = GameScr.gI().magicTree).id = msg.reader().readShort();
                  magictree.name = msg.reader().readUTF();
                  magictree.name = Res.changeString(magictree.name);
                  msg.reader().readShort();
                  msg.reader().readShort();
                  msg.reader().readByte();
                  magictree.currPeas = msg.reader().readShort();
                  magictree.maxPeas = msg.reader().readShort();
                  Res.outz("curr Peas= " + magictree.currPeas);
                  msg.reader().readUTF();
                  magictree.seconds = msg.reader().readInt();
                  byte b84 = msg.reader().readByte();
                  magictree.peaPostionX = new int[b84];
                  magictree.peaPostionY = new int[b84];

                  for (int k37 = 0; k37 < b84; k37++) {
                     magictree.peaPostionX[k37] = msg.reader().readByte();
                     magictree.peaPostionY[k37] = msg.reader().readByte();
                  }

                  magictree.isUpdate = msg.reader().readBoolean();
                  magictree.lastSecondTime = magictree.curTime = System.currentTimeMillis();
                  GameScr.gI().magicTree.isUpdateTree = true;
               }

               if (b35 == 1) {
                  MyVector myvector5 = new MyVector("vmenu controle 2");

                  try {
                     while (msg.reader().available() > 0) {
                        String s22 = msg.reader().readUTF();
                        myvector5.addElement(new Command(s22, GameCanvas.instance, 888392, null));
                     }
                  } catch (Exception exception36) {
                  }

                  GameCanvas.menu.startAt(myvector5);
               }

               if (b35 == 2) {
                  GameScr.gI().magicTree.remainPeas = msg.reader().readShort();
                  Res.outz("Curr pea= " + GameScr.gI().magicTree.remainPeas);
                  GameScr.gI().magicTree.seconds = msg.reader().readInt();
                  GameScr.gI().magicTree.lastSecondTime = GameScr.gI().magicTree.curTime = System.currentTimeMillis();
                  GameScr.gI().magicTree.isUpdateTree = true;
                  GameScr.gI().magicTree.isPeasEffect = true;
               }
               nro.hook.core.EventBus.post(Cmd.MAGIC_TREE, b35, 0, null); // Control Manager: event for the game thread
               break;
            case Cmd.BACKGROUND_TEMPLATE:
               short short8 = msg.reader().readShort();
               Res.outz("BACK GROUND template id= " + short8);
               int i4 = msg.reader().readInt();
               Object object = null;

               byte[] abyte5;
               try {
                  abyte5 = new byte[i4];
                  msg.reader().read(abyte5, 0, i4);
                  Image image = Image.createImage(abyte5, 0, i4);
                  BgItem.imgNew.put(String.valueOf(short8), image);
               } catch (Exception exception20) {
                  abyte5 = null;
                  BgItem.imgNew.put(String.valueOf(short8), Image.createRGBImage(new int[]{-2013265920}, 1, 1, true));
               }

               if (abyte5 != null && mGraphics.zoomLevel >= 1) {
                  Rms.saveRMS(mGraphics.zoomLevel + "bgItem" + short8, abyte5);
               }
               break;
            case Cmd.ITEM_BACKGROUND:
               TileMap.vItemBg.removeAllElements();
               short short9 = msg.reader().readShort();
               Res.outz("nItem= " + short9);

               for (int i39 = 0; i39 < short9; i39++) {
                  BgItem bgitem;
                  (bgitem = new BgItem()).id = i39;
                  bgitem.idImage = msg.reader().readShort();
                  bgitem.layer = msg.reader().readByte();
                  bgitem.dx = msg.reader().readShort();
                  bgitem.dy = msg.reader().readShort();
                  byte b85 = msg.reader().readByte();
                  bgitem.tileX = new int[b85];
                  bgitem.tileY = new int[b85];

                  for (int l39 = 0; l39 < b85; l39++) {
                     bgitem.tileX[i39] = msg.reader().readByte();
                     bgitem.tileY[i39] = msg.reader().readByte();
                  }

                  TileMap.vItemBg.addElement(bgitem);
               }
               break;
            case Cmd.SUB_COMMAND:
               this.messageSubCommand(msg);
               break;
            case Cmd.NOT_LOGIN:
               messageNotLogin(msg);
               break;
            case Cmd.NOT_MAP:
               this.messageNotMap(msg);
               break;
            case Cmd.DIALOG_MESSAGE:
               ServerListScreen.flagServer = 2;
               GameCanvas.startOKDlg(msg.reader().readUTF());
               InfoDlg.hide();
               LoginScr.isContinueToLogin = false;
               Char.isLoadingMap = false;
               if (GameCanvas.currentScreen == GameCanvas.loginScr) {
                  GameCanvas.serverScreen.switchToMe();
               }
               break;
            case Cmd.SERVER_MESSAGE:
               String hookServerText = msg.reader().readUTF();
               GameScr.info1.addInfo(hookServerText, 0);
               nro.hook.core.EventBus.post(nro.hook.core.EventBus.SERVER_TEXT, Cmd.SERVER_MESSAGE, 0, hookServerText); // Control Manager: event for the game thread
               break;
            case Cmd.MAP_INFO:
               Res.outz("***************MAP_INFO**************");
               GameScr.isBag30Usable = false;
               Char.isLoadingMap = true;
               Res.outz("GET MAP INFO");
               GameScr.gI().magicTree = null;
               GameCanvas.isLoading = true;
               GameScr.resetAllvector();
               GameCanvas.endDlg();
               TileMap.vGo.removeAllElements();
               PopUp.vPopups.removeAllElements();
               System.gc();
               TileMap.mapID = msg.reader().readUnsignedByte();
               TileMap.planetID = msg.reader().readByte();
               TileMap.tileID = msg.reader().readByte();
               TileMap.bgID = msg.reader().readByte();
               GameScr.isPaintCt = TileMap.mapID != 170;
               msg.reader().readByte();
               TileMap.mapName = msg.reader().readUTF();
               TileMap.zoneID = msg.reader().readByte();

               try {
                  TileMap.loadMapFromResource(TileMap.mapID);
                  nro.hook.core.Diag.mapInfo(TileMap.mapID, TileMap.zoneID, true); // Control Manager: Chẩn đoán màn hình
               } catch (Exception exception32) {
                  nro.hook.core.Diag.mapInfo(TileMap.mapID, TileMap.zoneID, false); // Control Manager: Chẩn đoán màn hình
                  Service.gI().requestMaptemplate(TileMap.mapID);
                  this.messWait = msg;
                  break;
               }

               this.loadInfoMap(msg);

               try {
                  TileMap.isMapDouble = msg.reader().readByte() != 0;
               } catch (Exception exception19) {
               }

               GameScr.cmx = GameScr.cmtoX;
               GameScr.cmy = GameScr.cmtoY;
               GameCanvas.loadMapStep = 2;
               GameCanvas.loadMapStepTime = mSystem.currentTimeMillis() + 1000L;
               break;
            case Cmd.MAP_CLEAR:
               Char.isLockKey = true;
               Char.ischangingMap = true;
               GameScr.gI();
               GameScr.gI();
               Char.myCharz().mobFocus = null;
               Char.myCharz().npcFocus = null;
               Char.myCharz().charFocus = null;
               Char.myCharz().itemFocus = null;
               Char.myCharz().focus.removeAllElements();
               Char.myCharz().testCharId = -9999;
               Char.myCharz().killCharId = -9999;
               GameScr.gI().resetButton();
               GameScr.gI().center = null;
               if (Effect.vEffData.size() > 15) {
                  for (int l38 = 0; l38 < 5; l38++) {
                     Effect.vEffData.removeElementAt(0);
                  }
               }
               break;
            case Cmd.ITEMMAP_REMOVE:
               short short10 = msg.reader().readShort();
               nro.hook.core.EventBus.post(Cmd.ITEMMAP_REMOVE, short10, 0, null); // Control Manager: event for the game thread

               for (int j39 = 0; j39 < GameScr.vItemMap.size(); j39++) {
                  if (((ItemMap)GameScr.vItemMap.elementAt(j39)).itemMapID == short10) {
                     GameScr.vItemMap.removeElementAt(j39);
                     break label4972;
                  }
               }
               break;
            case Cmd.ITEMMAP_MYPICK:
               Char.myCharz().itemFocus = null;
               short short11 = msg.reader().readShort();

               for (int k39 = 0; k39 < GameScr.vItemMap.size(); k39++) {
                  ItemMap itemmap3;
                  if ((itemmap3 = (ItemMap)GameScr.vItemMap.elementAt(k39)).itemMapID == short11) {
                     itemmap3.setPoint(Char.myCharz().cx, Char.myCharz().cy - 10);
                     String s23 = msg.reader().readUTF();
                     short short65 = 0;

                     try {
                        short65 = msg.reader().readShort();
                        if (itemmap3.template.type == 9) {
                           short65 = msg.reader().readShort();
                           Char c48 = Char.myCharz();
                           c48.xu += short65;
                           Char.myCharz().xuStr = Res.formatNumber2(Char.myCharz().xu);
                        } else if (itemmap3.template.type == 10) {
                           short65 = msg.reader().readShort();
                           Char c49 = Char.myCharz();
                           c49.luong += short65;
                           Char.myCharz().luongStr = mSystem.numberTostring(Char.myCharz().luong);
                        } else if (itemmap3.template.type == 34) {
                           short65 = msg.reader().readShort();
                           Char c50 = Char.myCharz();
                           c50.luongKhoa += short65;
                           Char.myCharz().luongKhoaStr = mSystem.numberTostring(Char.myCharz().luongKhoa);
                        }
                     } catch (Exception exception18) {
                     }

                     if (s23.equals("")) {
                        if (itemmap3.template.type == 9) {
                           GameScr.startFlyText((short65 < 0 ? "" : "+") + short65, Char.myCharz().cx, Char.myCharz().cy - Char.myCharz().ch, 0, -2, 1);
                           SoundMn.gI();
                        } else if (itemmap3.template.type == 10) {
                           GameScr.startFlyText((short65 < 0 ? "" : "+") + short65, Char.myCharz().cx, Char.myCharz().cy - Char.myCharz().ch, 0, -2, 2);
                           SoundMn.gI();
                        } else if (itemmap3.template.type == 34) {
                           GameScr.startFlyText((short65 < 0 ? "" : "+") + short65, Char.myCharz().cx, Char.myCharz().cy - Char.myCharz().ch, 0, -2, 0);
                           SoundMn.gI();
                        } else {
                           GameScr.info1.addInfo(mResources.youReceived + " " + (short65 > 0 ? short65 + " " : "") + itemmap3.template.name, 0);
                           SoundMn.gI();
                        }

                        if (short65 > 0 && Char.myCharz().petFollow != null && Char.myCharz().petFollow.smallID == 4683) {
                           ServerEffect.addServerEffect(55, Char.myCharz().petFollow.cmx, Char.myCharz().petFollow.cmy, 1);
                           ServerEffect.addServerEffect(55, Char.myCharz().cx, Char.myCharz().cy, 1);
                        }
                     } else if (s23.length() != 1) {
                        GameScr.info1.addInfo(s23, 0);
                     }

                     if (s23.equals("")) {
                        nro.ManagerHook.onPick(itemmap3.template.id, short65); // Control Manager: Lịch sử nhặt
                     }
                     break label4972;
                  }
               }
               break;
            case Cmd.ITEMMAP_PLAYERPICK:
               short short12 = msg.reader().readShort();
               Char c3 = GameScr.findCharInMap(msg.reader().readInt());
               nro.hook.core.EventBus.post(Cmd.ITEMMAP_PLAYERPICK, short12, 0, c3); // Control Manager: event for the game thread

               for (int i40 = 0; i40 < GameScr.vItemMap.size(); i40++) {
                  ItemMap itemmap4;
                  if ((itemmap4 = (ItemMap)GameScr.vItemMap.elementAt(i40)).itemMapID == short12) {
                     if (c3 == null) {
                        return;
                     }

                     itemmap4.setPoint(c3.cx, c3.cy - 10);
                     if (itemmap4.x < c3.cx) {
                        c3.cdir = -1;
                     } else if (itemmap4.x > c3.cx) {
                        c3.cdir = 1;
                     }
                     break label4972;
                  }
               }
               break;
            case Cmd.ME_THROW:
               byte b36 = msg.reader().readByte();
               GameScr.vItemMap
                  .addElement(
                     new ItemMap(
                        msg.reader().readShort(),
                        Char.myCharz().arrItemBag[b36].template.id,
                        Char.myCharz().cx,
                        Char.myCharz().cy,
                        msg.reader().readShort(),
                        msg.reader().readShort()
                     )
                  );
               Char.myCharz().arrItemBag[b36] = null;
               break;
            case Cmd.PLAYER_THROW:
               Char c4;
               if ((c4 = GameScr.findCharInMap(msg.reader().readInt())) == null) {
                  return;
               }

               GameScr.vItemMap
                  .addElement(new ItemMap(msg.reader().readShort(), msg.reader().readShort(), c4.cx, c4.cy, msg.reader().readShort(), msg.reader().readShort()));
               break;
            case Cmd.PLAYER_ATTACK_N_P:
               Char c5;
               if ((c5 = GameScr.findCharInMap(msg.reader().readInt())) == null) {
                  return;
               }

               if ((TileMap.tileTypeAtPixel(c5.cx, c5.cy) & 2) == 2) {
                  c5.setSkillPaint(GameScr.sks[msg.reader().readUnsignedByte()], 0);
               } else {
                  c5.setSkillPaint(GameScr.sks[msg.reader().readUnsignedByte()], 1);
               }

               c5.attMobs = new Mob[msg.reader().readByte()];

               for (int j4 = 0; j4 < c5.attMobs.length; j4++) {
                  Mob mob1 = (Mob)GameScr.vMob.elementAt(msg.reader().readByte());
                  c5.attMobs[j4] = mob1;
                  if (j4 == 0) {
                     if (c5.cx <= mob1.x) {
                        c5.cdir = 1;
                     } else {
                        c5.cdir = -1;
                     }
                  }
               }

               c5.charFocus = null;
               c5.mobFocus = c5.attMobs[0];
               Char[] achar1 = new Char[10];
               int j40 = 0;

               try {
                  for (j40 = 0; j40 < achar1.length; j40++) {
                     int k40;
                     Char c51;
                     if ((k40 = msg.reader().readInt()) == Char.myCharz().charID) {
                        c51 = Char.myCharz();
                     } else {
                        c51 = GameScr.findCharInMap(k40);
                     }

                     achar1[j40] = c51;
                     if (j40 == 0) {
                        if (c5.cx <= c51.cx) {
                           c5.cdir = 1;
                        } else {
                           c5.cdir = -1;
                        }
                     }
                  }
               } catch (Exception exception35) {
               }

               if (j40 <= 0) {
                  break;
               }

               c5.attChars = new Char[j40];

               for (int l40 = 0; l40 < c5.attChars.length; l40++) {
                  c5.attChars[l40] = achar1[l40];
               }

               c5.charFocus = c5.attChars[0];
               c5.mobFocus = null;
               break;
            case 0:
               readCharList(msg);
               break;
            case 1:
               boolean flag1 = msg.reader().readBoolean();
               Res.outz("isRes= " + flag1);
               if (!flag1) {
                  GameCanvas.startOKDlg(msg.reader().readUTF());
               } else {
                  GameCanvas.loginScr.isLogin2 = false;
                  Rms.saveRMSString(Rms.rmsUserAo + ServerListScreen.ipSelect, "");
                  GameCanvas.endDlg();
                  GameCanvas.loginScr.doLogin();
               }
               break;
            case 2:
               Char.isLoadingMap = true;
               if (!GameScr.isLoadAllData) {
                  GameScr.gI().readPart();
               }

               BgItem.clearHashTable();
               GameCanvas.endDlg();
               CreateCharScr.isCreateChar = true;
               CreateCharScr.gI().switchToMe();
               break;
            case Cmd.ITEM_BUY:
               Char.myCharz().xu = msg.reader().readLong();
               Char.myCharz().luong = msg.reader().readInt();
               Char.myCharz().luongKhoa = msg.reader().readInt();
               Char.myCharz().xuStr = Res.formatNumber2(Char.myCharz().xu);
               Char.myCharz().luongStr = mSystem.numberTostring(Char.myCharz().luong);
               Char.myCharz().luongKhoaStr = mSystem.numberTostring(Char.myCharz().luongKhoa);
               GameCanvas.endDlg();
               break;
            case Cmd.ITEM_SALE:
               byte b37 = msg.reader().readByte();
               short short13 = msg.reader().readShort();
               String s5 = msg.reader().readUTF();
               GameCanvas.panel.saleRequest(b37, s5, short13);
               break;
            case 11:
               short short14 = msg.reader().readShort();
               Res.outz("====> 2 NEW DATA TEMPLATE  = " + short14);
               byte b38;
               if ((b38 = msg.reader().readByte()) != 0) {
                  Mob.arrMobTemplate[short14].data.readDataNewBoss(NinjaUtil.readByteArray(msg), b38);
               } else {
                  Mob.arrMobTemplate[short14].data.readData(NinjaUtil.readByteArray(msg));
               }

               for (int k4 = 0; k4 < GameScr.vMob.size(); k4++) {
                  Mob mob2;
                  if ((mob2 = (Mob)GameScr.vMob.elementAt(k4)).templateId == short14) {
                     mob2.w = Mob.arrMobTemplate[short14].data.width;
                     mob2.h = Mob.arrMobTemplate[short14].data.height;
                  }
               }

               for (int i41 = 0; i41 < GameScr.vCharInMap.size(); i41++) {
                  Char c52;
                  if ((c52 = (Char)GameScr.vCharInMap.elementAt(i41)) != null && c52.mobMe != null && c52.mobMe.templateId == short14) {
                     c52.mobMe.w = Mob.arrMobTemplate[short14].data.width;
                     c52.mobMe.h = Mob.arrMobTemplate[short14].data.height;
                  }
               }

               if (Char.myCharz().mobMe != null && Char.myCharz().mobMe.templateId == short14) {
                  MobTemplate mobtemplate = Mob.arrMobTemplate[short14];
                  Char.myCharz().mobMe.w = mobtemplate.data.width;
                  mobtemplate = Mob.arrMobTemplate[short14];
                  Char.myCharz().mobMe.h = mobtemplate.data.height;
               }

               byte[] abyte8 = NinjaUtil.readByteArray(msg);
               Res.outz("mob image lent= " + abyte8.length);
               Image image1 = Image.createImage(abyte8, 0, abyte8.length);
               Mob.arrMobTemplate[short14].data.img = image1;
               byte b39 = msg.reader().readByte();
               Mob.arrMobTemplate[short14].data.typeData = b39;
               if (b39 == 1 || b39 == 2) {
                  readFrameNewBoss(msg, short14);
               }
               break;
            case 12:
               this.readCmdExtraBig(msg);
               LoginScr.isUpdateItem = false;
               GameScr.gI();
               GameScr.readOk();
               GameCanvas.endDlg();
               break;
            case Cmd.PHUBANG_INFO:
               this.readInfoPhuBan(msg);
               break;
            case Cmd.OPTION_HAT:
               this.readOpt(msg);
               break;
            case Cmd.OPEN_MENU_ID:
               MyVector myvector = new MyVector("menu open ui");
               msg.reader().readUTF();
               byte b40 = msg.reader().readByte();

               for (int j41 = 0; j41 < b40; j41++) {
                  String s24 = msg.reader().readUTF();
                  Short oshort1 = new Short(msg.reader().readShort());
                  myvector.addElement(new Command(s24, GameCanvas.instance, 88819, oshort1));
               }

               GameCanvas.menu.startAt(myvector, 3);
               break;
            case Cmd.OPEN_UI_ZONE:
               GameScr.gI().openUIZone(msg);
               nro.hook.core.EventBus.post(Cmd.OPEN_UI_ZONE, 0, 0, null); // Control Manager: event for the game thread
               break;
            case Cmd.OPEN_UI_CONFIRM:
               short short15 = msg.reader().readShort();
               Res.outz("npc template id= " + short15);

               for (int l4 = 0; l4 < GameScr.vNpc.size(); l4++) {
                  Npc npc;
                  if ((npc = (Npc)GameScr.vNpc.elementAt(l4)).template.npcTemplateId == short15 && npc.equals(Char.myCharz().npcFocus)) {
                     String s6 = msg.reader().readUTF();
                     String[] astring6 = new String[msg.reader().readByte()];

                     for (int l41 = 0; l41 < astring6.length; l41++) {
                        astring6[l41] = msg.reader().readUTF();
                     }

                     GameScr.gI();
                     GameScr.createMenu(astring6, npc);
                     ChatPopup.addChatPopup(s6, 100000, npc);
                     return;
                  }
               }

               Npc npc3 = new Npc(short15, 0, -100, 100, short15, GameScr.info1.charId[Char.myCharz().cgender][2]);
               Res.outz(Char.myCharz().npcFocus != null ? "!null" : "null");
               String s25 = msg.reader().readUTF();
               String[] astring5 = new String[msg.reader().readByte()];

               for (int k41 = 0; k41 < astring5.length; k41++) {
                  astring5[k41] = msg.reader().readUTF();
               }

               try {
                  short short66 = msg.reader().readShort();
                  npc3.avatar = short66;
               } catch (Exception exception17) {
               }

               Res.outz(Char.myCharz().npcFocus != null ? "!null" : "null");
               GameScr.gI();
               GameScr.createMenu(astring5, npc3);
               ChatPopup.addChatPopup(s25, 100000, npc3);
               break;
            case Cmd.OPEN_UI_MENU:
               InfoDlg.hide();
               GameCanvas.clearKeyHold();
               GameCanvas.clearKeyPressed();
               MyVector myvector1 = new MyVector("vt menu");

               int i42;
               try {
                  while (true) {
                     String s26 = msg.reader().readUTF();
                     myvector1.addElement(new Command(s26, GameCanvas.instance, 88822, null));
                  }
               } catch (Exception exception29) {
                  if (Char.myCharz().npcFocus == null) {
                     return;
                  }

                  i42 = 0;
               }

               while (i42 < Char.myCharz().npcFocus.template.menu.length) {
                  String[] astring7 = Char.myCharz().npcFocus.template.menu[i42];
                  myvector1.addElement(new Command(astring7[0], GameCanvas.instance, 88820, astring7));
                  i42++;
               }

               GameCanvas.menu.startAt(myvector1);
               break;
            case 38:
               InfoDlg.hide();
               short short16 = msg.reader().readShort();
               Res.outz("OPEN_UI_SAY ID= " + short16);
               String s7 = Res.changeString(msg.reader().readUTF());

               for (int i5 = 0; i5 < GameScr.vNpc.size(); i5++) {
                  Npc npc5 = (Npc)GameScr.vNpc.elementAt(i5);
                  Res.outz("npc id= " + npc5.template.npcTemplateId);
                  if (npc5.template.npcTemplateId == short16) {
                     ChatPopup.addChatPopupMultiLine(s7, 100000, npc5);
                     GameCanvas.panel.hideNow();
                     return;
                  }
               }

               Npc npc4;
               if ((npc4 = new Npc(short16, 0, 0, 0, short16, GameScr.info1.charId[Char.myCharz().cgender][2])).template.npcTemplateId == 5) {
                  npc4.charID = 5;
               }

               try {
                  npc4.avatar = msg.reader().readShort();
               } catch (Exception exception16) {
               }

               ChatPopup.addChatPopupMultiLine(s7, 100000, npc4);
               GameCanvas.panel.hideNow();
               break;
            case Cmd.TRADE_ACCEPT:
               GameScr.gI().unusedTypeTradeOrder = 2;
               GameScr.gI();
               break;
            case Cmd.TASK_GET:
               GameCanvas.taskTick = 150;
               short short17 = msg.reader().readShort();
               byte b41 = msg.reader().readByte();
               Res.outz("TASK GET index= " + b41);
               String s8 = Res.changeString(msg.reader().readUTF());
               String s9 = Res.changeString(msg.reader().readUTF());
               String[] astring;
               String[] astring1 = new String[(astring = new String[msg.reader().readByte()]).length];
               GameScr.tasks = new int[astring.length];
               GameScr.mapTasks = new int[astring.length];
               short[] ashort = new short[astring.length];
               short short18 = -1;

               for (int j42 = 0; j42 < astring.length; j42++) {
                  String s27 = Res.changeString(msg.reader().readUTF());
                  GameScr.tasks[j42] = msg.reader().readByte();
                  GameScr.mapTasks[j42] = msg.reader().readShort();
                  String s28 = Res.changeString(msg.reader().readUTF());
                  ashort[j42] = -1;
                  astring[j42] = s27;
                  if (!s28.equals("")) {
                     astring1[j42] = s28;
                  }
               }

               try {
                  short18 = msg.reader().readShort();

                  for (int k42 = 0; k42 < astring.length; k42++) {
                     ashort[k42] = msg.reader().readShort();
                  }
               } catch (Exception exception34) {
               }

               Char.myCharz().taskMaint = new NinjaUtil(short17, b41, s8, s9, astring, ashort, short18, astring1);
               if (Char.myCharz().npcFocus != null) {
                  Npc.clearEffTask();
               }

               Char.taskAction(true);
               break;
            case Cmd.TASK_NEXT:
               GameCanvas.taskTick = 100;
               Res.outz("TASK NEXT");
               Char.myCharz().taskMaint.index++;
               Char.myCharz().taskMaint.count = 0;
               Npc.clearEffTask();
               Char.taskAction(true);
               break;
            case Cmd.TASK_UPDATE:
               GameCanvas.taskTick = 50;
               Char.myCharz().taskMaint.count = msg.reader().readShort();
               if (Char.myCharz().npcFocus != null) {
                  Npc.clearEffTask();
               }

               try {
                  short short67 = msg.reader().readShort();
                  short short68 = msg.reader().readShort();
                  Char.myCharz().handPointX = short67;
                  Char.myCharz().handPointY = short68;
               } catch (Exception exception15) {
               }
               break;
            case Cmd.RESET_POINT:
               Char.isLockKey = false;
               Char.myCharz().setResetPoint(msg.reader().readShort(), msg.reader().readShort());
               nro.hook.core.EventBus.post(Cmd.RESET_POINT, Char.myCharz().cx, Char.myCharz().cy, null); // Control Manager: event for the game thread
               break;
            case Cmd.ALERT_MESSAGE:
               GameScr.gI().resetButton();
               break;
            case 50:
               byte b42 = msg.reader().readByte();
               Panel.vGameInfo.removeAllElements();

               for (int l42 = 0; l42 < b42; l42++) {
                  GameInfo gameinfo;
                  (gameinfo = new GameInfo()).id = msg.reader().readShort();
                  gameinfo.main = msg.reader().readUTF();
                  gameinfo.content = msg.reader().readUTF();
                  Panel.vGameInfo.addElement(gameinfo);
                  boolean flag12 = Rms.loadRMSInt(String.valueOf(gameinfo.id)) != -1;
                  gameinfo.hasRead = flag12;
               }
               break;
            case Cmd.PLAYER_ATTACK_NPC:
               Char c6;
               if ((c6 = GameScr.findCharInMap(msg.reader().readInt())) == null) {
                  return;
               }

               int j5 = msg.reader().readUnsignedByte();
               if ((TileMap.tileTypeAtPixel(c6.cx, c6.cy) & 2) == 2) {
                  c6.setSkillPaint(GameScr.sks[j5], 0);
               } else {
                  c6.setSkillPaint(GameScr.sks[j5], 1);
               }

               Mob[] amob = new Mob[10];
               int k5 = 0;

               try {
                  for (k5 = 0; k5 < amob.length; k5++) {
                     new StringBuffer("SA769991v4-num").append(k5).toString();
                     Mob mob20 = (Mob)GameScr.vMob.elementAt(msg.reader().readByte());
                     amob[k5] = mob20;
                     if (k5 == 0) {
                        if (c6.cx <= mob20.x) {
                           c6.cdir = 1;
                        } else {
                           c6.cdir = -1;
                        }
                     }

                     new StringBuffer("SA769991v5-num").append(k5).toString();
                  }
               } catch (Exception exception33) {
               }

               if (k5 <= 0) {
                  break;
               }

               c6.attMobs = new Mob[k5];

               for (int i43 = 0; i43 < c6.attMobs.length; i43++) {
                  c6.attMobs[i43] = amob[i43];
               }

               c6.charFocus = null;
               c6.mobFocus = c6.attMobs[0];
               nro.hook.core.EventBus.post(Cmd.PLAYER_ATTACK_NPC, c6.charID, 0, c6.attMobs); // Control Manager: event for the game thread
               break;
            case Cmd.HAVE_ATTACK_PLAYER:
               int l5;
               if ((l5 = msg.reader().readInt()) == Char.myCharz().charID) {
                  boolean flag13 = false;
                  Char c54;
                  (c54 = Char.myCharz()).cHP = msg.reader().readLong();
                  long j43;
                  if ((j43 = msg.reader().readLong()) != 0L) {
                     c54.doInjure();
                  }

                  try {
                     flag13 = msg.reader().readBoolean();
                     byte b86;
                     if ((b86 = msg.reader().readByte()) != -1) {
                        Res.outz("hit eff= " + b86);
                        EffecMn.addEff(new Effect(b86, c54.cx, c54.cy, 3, 1, -1));
                     }
                  } catch (Exception exception14) {
                  }

                  if (Char.myCharz().cTypePk != 4) {
                     if (j43 == 0L) {
                        GameScr.startFlyText(mResources.miss, c54.cx, c54.cy - c54.ch, 0, -3, 7);
                     } else {
                        GameScr.startFlyText("-" + j43, c54.cx, c54.cy - c54.ch, 0, -3, !flag13 ? 0 : 3);
                     }
                  }
               } else {
                  Char c53;
                  if ((c53 = GameScr.findCharInMap(l5)) == null) {
                     return;
                  }

                  c53.cHP = msg.reader().readLong();
                  boolean flag14 = false;
                  long k43;
                  if ((k43 = msg.reader().readLong()) != 0L) {
                     c53.doInjure();
                  }

                  try {
                     flag14 = msg.reader().readBoolean();
                     byte b87;
                     if ((b87 = msg.reader().readByte()) != -1) {
                        Res.outz("hit eff= " + b87);
                        EffecMn.addEff(new Effect(b87, c53.cx, c53.cy, 3, 1, -1));
                     }
                  } catch (Exception exception13) {
                  }

                  if (c53.cTypePk != 4) {
                     if (k43 == 0L) {
                        GameScr.startFlyText(mResources.miss, c53.cx, c53.cy - c53.ch, 0, -3, 4);
                     } else {
                        GameScr.startFlyText("-" + k43, c53.cx, c53.cy - c53.ch, 0, -3, !flag14 ? 5 : 3);
                     }
                  }
               }
               break;
            case Cmd.OPEN_UI_NEWMENU:
               MyVector myvector2;
               (myvector2 = new MyVector("vmenu UI")).addElement(new Command(msg.reader().readUTF(), GameCanvas.instance, 88817, null));
               GameCanvas.menu.startAt(myvector2);
               break;
            case Cmd.MOVE_FAST:
               Char c7;
               int i6;
               if ((i6 = msg.reader().readInt()) == Char.myCharz().charID) {
                  c7 = Char.myCharz();
               } else {
                  c7 = GameScr.findCharInMap(i6);
               }

               c7.teleportInfo = new short[3];
               c7.teleportInfo[0] = 0;
               short short19 = msg.reader().readShort();
               short short20 = msg.reader().readShort();
               c7.teleportInfo[1] = short19;
               c7.teleportInfo[2] = short20;

               try {
                  Char c55;
                  if ((i6 = msg.reader().readInt()) == Char.myCharz().charID) {
                     c55 = Char.myCharz();
                  } else {
                     c55 = GameScr.findCharInMap(i6);
                  }

                  c55.cx = short19;
                  c55.cy = short20;
               } catch (Exception exception12) {
                  exception12.printStackTrace();
               }
               break;
            case Cmd.ADD_CUU_SAT:
               Char c8;
               if ((c8 = GameScr.findCharInMap(msg.reader().readInt())) != null) {
                  c8.killCharId = Char.myCharz().charID;
                  if (!HideObjects.hidden(c8)) {
                     Char.myCharz().npcFocus = null;
                     Char.myCharz().mobFocus = null;
                     Char.myCharz().itemFocus = null;
                     Char.myCharz().charFocus = c8;
                     Char.isManualFocus = true;
                  }

                  GameScr.info1.addInfo(c8.cName + mResources.startKillingYou, 0);
               }
               break;
            case Cmd.ME_CUU_SAT:
               Char.myCharz().killCharId = msg.reader().readInt();
               Char.myCharz().npcFocus = null;
               Char.myCharz().mobFocus = null;
               Char.myCharz().itemFocus = null;
               Char.myCharz().charFocus = GameScr.findCharInMap(Char.myCharz().killCharId);
               if (Char.myCharz().charFocus != null && HideObjects.hidden(Char.myCharz().charFocus)) {
                  Char.myCharz().charFocus = null;
               }

               Char.isManualFocus = true;
               break;
            case Cmd.CLEAR_CUU_SAT:
               Char c9 = Char.myCharz();

               try {
                  c9 = GameScr.findCharInMap(msg.reader().readInt());
               } catch (Exception exception11) {
               }

               c9.killCharId = -9999;
               break;
            case Cmd.PLAYER_UP_EXPDOWN:
               byte b43 = msg.reader().readByte();
               String s10 = msg.reader().readUTF();
               short short21 = msg.reader().readShort();
               if (ItemTime.isExistMessage(b43)) {
                  if (short21 != 0) {
                     ItemTime.getMessageById(b43).initTimeText(b43, s10, short21);
                  } else {
                     GameScr.textTime.removeElement(ItemTime.getMessageById(b43));
                  }
               } else {
                  ItemTime itemtime;
                  (itemtime = new ItemTime()).initTimeText(b43, s10, short21);
                  GameScr.textTime.addElement(itemtime);
               }

               Res.outz("idMessageTime + messageStr + timeMessage:::  " + b43 + "_" + s10 + "_" + short21);
               break;
            case Cmd.ME_DIE_EXP_DOWN:
               this.readGetImgByName(msg);
               break;
            case Cmd.ITEMMAP_ADD:
               Res.outz("ADD ITEM TO MAP --------------------------------------");
               short short22 = msg.reader().readShort();
               short short23 = msg.reader().readShort();
               short short24 = msg.reader().readShort();
               short short25 = msg.reader().readShort();
               int j6 = msg.reader().readInt();
               short short26 = 0;
               if (j6 == -2) {
                  short26 = msg.reader().readShort();
               }

               ItemMap itemmap = new ItemMap(j6, short22, short23, short24, short25, short26);
               boolean flag2 = false;

               for (int b88 = 0; b88 < GameScr.vItemMap.size(); b88 += 1) {
                  if (((ItemMap)GameScr.vItemMap.elementAt(b88)).itemMapID == itemmap.itemMapID) {
                     flag2 = true;
                     break;
                  }
               }

               if (!flag2) {
                  GameScr.vItemMap.addElement(itemmap);
               }
               nro.hook.core.EventBus.post(Cmd.ITEMMAP_ADD, itemmap.itemMapID, j6, itemmap); // Control Manager: event for the game thread
               break;
            case Cmd.DEL_ACC:
               SoundMn.isShowDeleteAccount = msg.reader().readByte() != 0;
               break;
            case Cmd.NPC_IS_DISABLE:
               GameScr.vMob.elementAt(msg.reader().readUnsignedByte());
               msg.reader().readBoolean();
               break;
            case Cmd.NPC_IS_MOVE:
               ((Mob)GameScr.vMob.elementAt(msg.reader().readUnsignedByte())).isDontMove = msg.reader().readBoolean();
               break;
            case Cmd.SUMON_ATTACK:
               Char c10;
               int k6;
               if ((k6 = msg.reader().readInt()) == Char.myCharz().charID) {
                  c10 = Char.myCharz();
               } else {
                  c10 = GameScr.findCharInMap(k6);
               }

               if (c10 == null) {
                  return;
               }

               Mob mob3 = (Mob)GameScr.vMob.elementAt(msg.reader().readUnsignedByte());
               if (c10.mobMe != null) {
                  c10.mobMe.attackOtherMob(mob3);
               }
               break;
            case Cmd.RETURN_POINT_MAP:
               Char c11;
               int l6;
               if ((l6 = msg.reader().readInt()) == Char.myCharz().charID) {
                  c11 = Char.myCharz();
               } else if ((c11 = GameScr.findCharInMap(l6)) == null) {
                  return;
               }

               c11.cHP = c11.cHPFull;
               c11.cMP = c11.cMPFull;
               c11.cx = msg.reader().readShort();
               c11.cy = msg.reader().readShort();
               c11.liveFromDead();
               break;
            case Cmd.NPC_IS_FIRE:
               GameScr.vMob.elementAt(msg.reader().readUnsignedByte());
               msg.reader().readBoolean();
               break;
            case Cmd.NPC_IS_ICE:
               Mob mob4;
               (mob4 = (Mob)GameScr.vMob.elementAt(msg.reader().readUnsignedByte())).isIce = msg.reader().readBoolean();
               if (!mob4.isIce) {
                  ServerEffect.addServerEffect(77, mob4.x, mob4.y - 9, 1);
               }
               break;
            case Cmd.NPC_IS_WIND:
               ((Mob)GameScr.vMob.elementAt(msg.reader().readUnsignedByte())).isWind = msg.reader().readBoolean();
               break;
            case Cmd.OPEN_TEXT_BOX_ID:
               String s11 = msg.reader().readUTF();
               Short oshort = new Short(msg.reader().readShort());
               ((InputDlg)null).show(s11, new Command(mResources.ACCEPT, GameCanvas.instance, 88818, oshort), 0);
               break;
            case Cmd.REQUEST_ITEM_PLAYER:
               this.readViewCharItemInfo(msg);
               break;
            case Cmd.CHAT_THEGIOI_SERVER:
               if (GameCanvas.currentScreen == GameScr.instance) {
                  GameCanvas.endDlg();
               }

               String s12 = msg.reader().readUTF();
               String s13 = Res.changeString(msg.reader().readUTF());
               Res.outz("chat text= " + s13);
               String s14 = "";
               Char c12 = null;
               byte b44 = 0;
               if (!s12.equals("")) {
                  (c12 = new Char()).charID = msg.reader().readInt();
                  c12.head = msg.reader().readShort();
                  c12.headICON = msg.reader().readShort();
                  c12.body = msg.reader().readShort();
                  c12.bag = msg.reader().readShort();
                  c12.leg = msg.reader().readShort();
                  b44 = msg.reader().readByte();
                  c12.cName = s12;
               }

               s14 = s14 + s13;
               InfoDlg.hide();
               if (s12.equals("")) {
                  GameScr.info1.addInfo(s14, 0);
               } else {
                  GameScr.info2.addInfoWithChar(s14, c12, b44 == 0);
                  if (GameCanvas.panel.isShow && GameCanvas.panel.type == 8) {
                     GameCanvas.panel.setTabMessage();
                  }
               }
               break;
            case Cmd.SERVER_ALERT:
               String hookAlertText = msg.reader().readUTF();
               GameScr.info1.addInfo(hookAlertText, 0);
               nro.hook.core.EventBus.post(nro.hook.core.EventBus.SERVER_TEXT, Cmd.SERVER_ALERT, 0, hookAlertText); // Control Manager: event for the game thread
               break;
            case Cmd.SPEACIAL_SKILL:
               byte b45;
               if ((b45 = msg.reader().readByte()) == 0) {
                  Panel.specialImage = msg.reader().readShort();
                  Panel.specialInfo = msg.reader().readUTF();
               } else if (b45 == 1) {
                  byte b46 = msg.reader().readByte();
                  Char.myCharz().infoSpeacialSkill = new String[b46][];
                  Char.myCharz().imgSpeacialSkill = new short[b46][];
                  GameCanvas.panel.specialTabName = new String[b46][];

                  for (int b47 = 0; b47 < b46; b47 += 1) {
                     GameCanvas.panel.specialTabName[b47] = new String[2];
                     String[] astring2;
                     if ((astring2 = Res.split(msg.reader().readUTF(), "\n", 0)).length == 2) {
                        GameCanvas.panel.specialTabName[b47] = astring2;
                     }

                     if (astring2.length == 1) {
                        GameCanvas.panel.specialTabName[b47][0] = astring2[0];
                        GameCanvas.panel.specialTabName[b47][1] = "";
                     }

                     b45 = msg.reader().readByte();
                     Char.myCharz().infoSpeacialSkill[b47] = new String[b45];
                     Char.myCharz().imgSpeacialSkill[b47] = new short[b45];

                     for (int b48 = 0; b48 < b45; b48 += 1) {
                        Char.myCharz().imgSpeacialSkill[b47][b48] = msg.reader().readShort();
                        Char.myCharz().infoSpeacialSkill[b47][b48] = msg.reader().readUTF();
                     }
                  }

                  GameCanvas.panel.tabName[25] = GameCanvas.panel.specialTabName;
                  GameCanvas.panel.setTypeSpecialSkill();
                  GameCanvas.panel.show();
               }
         }

         switch (msg.command) {
            case Cmd.NPC_BOSS:
               Mob mob5 = null;

               try {
                  mob5 = (Mob)GameScr.vMob.elementAt(msg.reader().readUnsignedByte());
               } catch (Exception exception10) {
               }

               if (mob5 == null) {
                  return;
               }

               mob5.levelBoss = msg.reader().readByte();
               if (mob5.levelBoss <= 0) {
                  return;
               }

               mob5.typeSuperEff = Res.random(0, 3);
               return;
            case Cmd.NPC_ADD_REMOVE:
               byte b49 = msg.reader().readByte();

               for (int k7 = 0; k7 < GameScr.vNpc.size(); k7++) {
                  Npc npc1;
                  if ((npc1 = (Npc)GameScr.vNpc.elementAt(k7)).template.npcTemplateId == b49) {
                     if (msg.reader().readByte() == 0) {
                        npc1.isHideNpc = true;
                     } else {
                        npc1.isHideNpc = false;
                     }

                     return;
                  }
               }

               return;
            case Cmd.ME_DIE:
               Char.myCharz().meDead = true;
               Char.myCharz().cPk = msg.reader().readByte();
               Char.myCharz().startDie(msg.reader().readShort(), msg.reader().readShort());

               try {
                  Char.myCharz().cPower = msg.reader().readLong();
                  Char.myCharz().applyCharLevelPercent();
               } catch (Exception exception9) {
               }

               nro.hook.core.EventBus.post(Cmd.ME_DIE, 0, 0, null); // Control Manager: event for the game thread
               Char.myCharz();
               return;
            case Cmd.ME_LIVE:
               if (Char.myCharz().wdx != 0 || Char.myCharz().wdy != 0) {
                  Char.myCharz().cx = Char.myCharz().wdx;
                  Char.myCharz().cy = Char.myCharz().wdy;
                  Char.myCharz().wdx = Char.myCharz().wdy = 0;
               }

               Char.myCharz().liveFromDead();
               Char.myCharz().isLockMove = false;
               Char.myCharz().meDead = false;
               nro.hook.core.EventBus.post(Cmd.ME_LIVE, 0, 0, null); // Control Manager: event for the game thread
               return;
            case Cmd.NPC_LIVE:
               int j7;
               if ((j7 = msg.reader().readUnsignedByte()) > GameScr.vMob.size() - 1 || j7 < 0) {
                  return;
               }

               Mob mob7;
               (mob7 = (Mob)GameScr.vMob.elementAt(j7)).sys = msg.reader().readByte();
               mob7.levelBoss = msg.reader().readByte();
               if (mob7.levelBoss != 0) {
                  mob7.typeSuperEff = Res.random(0, 3);
               }

               mob7.x = mob7.xFirst;
               mob7.y = mob7.yFirst;
               Res.outz("HOI SINH x= " + mob7.xFirst + " y= " + mob7.yFirst);
               mob7.status = 5;
               mob7.isDisable = false;
               mob7.hp = msg.reader().readLong();
               mob7.maxHp = mob7.hp;
               mob7.updateHp_bar();
               nro.hook.core.EventBus.post(Cmd.NPC_LIVE, 0, 0, mob7); // Control Manager: event for the game thread
               ServerEffect.addServerEffect(60, mob7.x, mob7.y, 1);
               return;
            case Cmd.NPC_DIE:
               Res.outz("SERVER SEND MOB DIE");
               Mob mob6 = null;

               try {
                  mob6 = (Mob)GameScr.vMob.elementAt(msg.reader().readUnsignedByte());
               } catch (Exception exception6) {
               }

               if (mob6 == null || mob6.status == 0 || mob6.status == 0) {
                  return;
               }

               mob6.startDie();
               nro.hook.core.EventBus.post(Cmd.NPC_DIE, 0, 0, mob6); // Control Manager: event for the game thread

               try {
                  long l8 = msg.reader().readLong();
                  if (msg.reader().readBoolean()) {
                     GameScr.startFlyText("-" + l8, mob6.x, mob6.y - mob6.h, 0, -2, 3);
                  } else {
                     GameScr.startFlyText("-" + l8, mob6.x, mob6.y - mob6.h, 0, -2, 5);
                  }

                  byte b50 = msg.reader().readByte();

                  for (int l10 = 0; l10 < b50; l10++) {
                     ItemMap itemmap1 = new ItemMap(
                        msg.reader().readShort(), msg.reader().readShort(), mob6.x, mob6.y, msg.reader().readShort(), msg.reader().readShort()
                     );
                     int l14 = msg.reader().readInt();
                     itemmap1.playerId = l14;
                     Res.outz("playerid= " + l14 + " my id= " + Char.myCharz().charID);
                     GameScr.vItemMap.addElement(itemmap1);
                     if (Res.abs(itemmap1.y - Char.myCharz().cy) < 24 && Res.abs(itemmap1.x - Char.myCharz().cx) < 24) {
                        Char.myCharz().charFocus = null;
                     }
                  }
                  break;
               } catch (Exception exception39) {
                  return;
               }
            case Cmd.NPC_ATTACK_ME:
               Mob mob8 = null;

               try {
                  int j9 = msg.reader().readUnsignedByte();
                  Res.outz("mob index= " + j9);
                  mob8 = (Mob)GameScr.vMob.elementAt(j9);
               } catch (Exception exception5) {
               }

               if (mob8 == null) {
                  return;
               }

               Char.myCharz().isDie = false;
               Char.isLockKey = false;
               long k9 = msg.reader().readLong();

               long k10;
               try {
                  k10 = msg.reader().readLong();
               } catch (Exception exception4) {
                  k10 = 0L;
               }

               nro.hook.core.EventBus.post(Cmd.NPC_ATTACK_ME, 0, 0, mob8); // Control Manager: event for the game thread
               if (mob8.isBusyAttackSomeOne) {
                  Char.myCharz().doInjure(k9, k10, false, true);
               } else {
                  mob8.dame = k9;
                  mob8.dameMp = k10;
                  mob8.setAttack(Char.myCharz());
               }

               return;
            case Cmd.NPC_ATTACK_PLAYER:
               Mob mob9 = null;

               try {
                  mob9 = (Mob)GameScr.vMob.elementAt(msg.reader().readUnsignedByte());
               } catch (Exception exception8) {
               }

               if (mob9 == null) {
                  return;
               }

               Char c14;
               if ((c14 = GameScr.findCharInMap(msg.reader().readInt())) == null) {
                  return;
               }

               long j10 = msg.reader().readLong();
               mob9.dame = c14.cHP - j10;
               if (c14.charID == -Char.myCharz().charID) {
                  nro.hook.core.EventBus.post(Cmd.NPC_ATTACK_PLAYER, 0, 0, mob9); // Control Manager: our pet hit (MOD DP 250 flag)
               }

               try {
                  c14.cMP = msg.reader().readLong();
               } catch (Exception exception3) {
               }

               if (mob9.isBusyAttackSomeOne) {
                  c14.doInjure(mob9.dame, 0L, false, true);
               } else {
                  mob9.setAttack(c14);
               }

               return;
            case Cmd.MOB_HP:
               Mob mob10 = null;

               try {
                  mob10 = (Mob)GameScr.vMob.elementAt(msg.reader().readUnsignedByte());
               } catch (Exception exception7) {
               }

               if (mob10 == null) {
                  return;
               }

               mob10.hp = msg.reader().readLong();
               mob10.updateHp_bar();
               nro.hook.core.EventBus.post(Cmd.MOB_HP, 0, 0, mob10); // Control Manager: event for the game thread
               long i13;
               if ((i13 = msg.reader().readLong()) == 1L) {
                  return;
               }

               if (i13 > 1L && mob10.status != 0 && mob10.status != 1) {
                  mob10.setInjure(); // not on a dead mob: the hurt status made it look alive with 1 HP until it respawned
               }

               boolean flag4 = msg.reader().readBoolean();
               byte b53;
               if ((b53 = msg.reader().readByte()) != -1) {
                  EffecMn.addEff(new Effect(b53, mob10.x, mob10.getY(), 3, 1, -1));
               }

               if (flag4) {
                  GameScr.startFlyText("-" + i13, mob10.x, mob10.getY() - mob10.getH(), 0, -2, 3);
                  return;
               }

               if (i13 == 0L) {
                  mob10.x = mob10.xFirst;
                  mob10.y = mob10.yFirst;
                  GameScr.startFlyText(mResources.miss, mob10.x, mob10.getY() - mob10.getH(), 0, -2, 4);
                  return;
               }

               if (i13 <= 1L) {
                  return;
               }

               GameScr.startFlyText("-" + i13, mob10.x, mob10.getY() - mob10.getH(), 0, -2, 5);
               return;
            case Cmd.PLAYER_DIE:
               Char c18;
               if ((c18 = GameScr.findCharInMap(msg.reader().readInt())) == null) {
                  return;
               }

               c18.cPk = msg.reader().readByte();
               c18.setDieTo(msg.reader().readShort(), msg.reader().readShort());
               return;
            case Cmd.PLAYER_MOVE:
               int i17 = msg.reader().readInt();

               for (int l17 = 0; l17 < GameScr.vCharInMap.size(); l17++) {
                  Char c22;
                  try {
                     c22 = (Char)GameScr.vCharInMap.elementAt(l17);
                  } catch (Exception exception30) {
                     continue;
                  }

                  if (c22 != null && c22.charID == i17) {
                     new StringBuffer("SA8x2y").append(l17).toString();
                     c22.moveTo(msg.reader().readShort(), msg.reader().readShort(), 0);
                     System.currentTimeMillis();
                     return;
                  }
               }

               return;
            case Cmd.PLAYER_REMOVE:
               Res.outz("PLAYER REMOVED!!!!!============");
               int k17 = msg.reader().readInt();

               for (int l18 = 0; l18 < GameScr.vCharInMap.size(); l18++) {
                  Char c24;
                  if ((c24 = (Char)GameScr.vCharInMap.elementAt(l18)) != null && c24.charID == k17) {
                     if (!c24.isInvisiblez && !c24.isTeleport1) {
                        ServerEffect.addServerEffect(60, c24.cx, c24.cy, 1);
                     }

                     if (!c24.isTeleport1) {
                        GameScr.vCharInMap.removeElementAt(l18);
                     }

                     return;
                  }
               }

               return;
            case Cmd.PLAYER_ADD:
               int k18 = msg.reader().readInt();
               int i19;
               Char c26;
               if ((i19 = msg.reader().readInt()) != -100) {
                  (c26 = new Char()).charID = k18;
                  c26.clanID = i19;
               } else {
                  (c26 = new Mabu()).charID = k18;
                  c26.clanID = i19;
               }

               if (c26.clanID == -2) {
                  c26.isCopy = true;
               }

               if (onMessage(c26, msg)) {
                  byte b56 = msg.reader().readByte();
                  if (c26.cy <= 10 && b56 != 0 && b56 != 2) {
                     Teleport teleport;
                     (teleport = new Teleport(c26.cx, c26.cy, c26.head, c26.cdir, 1, false, b56 == 1 ? c26.cgender : b56)).id = c26.charID;
                     c26.isTeleport = true;
                     Teleport.addTeleport(teleport);
                  }

                  if (b56 == 2) {
                     c26.show();
                  }

                  for (int k20 = 0; k20 < GameScr.vMob.size(); k20++) {
                     Mob mob16;
                     if ((mob16 = (Mob)GameScr.vMob.elementAt(k20)) != null && mob16.isMobMe && mob16.mobId == c26.charID) {
                        Res.outz("co 1 con quai");
                        c26.mobMe = mob16;
                        c26.mobMe.x = c26.cx;
                        c26.mobMe.y = c26.cy - 40;
                        break;
                     }
                  }

                  if (GameScr.findCharInMap(c26.charID) == null) {
                     GameScr.vCharInMap.addElement(c26);
                  }

                  c26.isMonkey = msg.reader().readByte();
                  short short38;
                  if ((short38 = msg.reader().readShort()) != -1) {
                     c26.isHaveMount = true;
                     if (short38 == 346 || short38 == 347 || short38 == 348) {
                        c26.isMountVip = false;
                     } else if (short38 == 349 || short38 == 350 || short38 == 351) {
                        c26.isMountVip = true;
                     } else if (short38 == 396) {
                        c26.isEventMount = true;
                     } else if (short38 == 532) {
                        c26.isSpeacialMount = true;
                     } else if (short38 >= Char.idNewMount) {
                        c26.idMount = short38;
                     }
                  } else {
                     c26.isHaveMount = false;
                  }
               }

               byte b57 = msg.reader().readByte();
               c26.cFlag = b57;
               c26.isNhapThe = msg.reader().readByte() == 1;

               try {
                  c26.idAuraEff = msg.reader().readShort();
                  c26.idEff_Set_Item = msg.reader().readByte();
                  c26.idHat = msg.reader().readShort();
               } catch (Exception exception2) {
               }

               GameScr.gI();
               GameScr.updateCharFlagImage(c26.charID, c26.cFlag);
               Effect.addEffData(c26);
               return;
            case Cmd.PLAYER_UP_EXP:
               byte b59 = msg.reader().readByte();
               int i21 = msg.reader().readInt();
               if (b59 == 0) {
                  Char c28 = Char.myCharz();
                  c28.cPower += i21;
               }

               if (b59 == 1) {
                  Char c29 = Char.myCharz();
                  c29.cTiemNang += i21;
               }

               if (b59 == 2) {
                  Char c30 = Char.myCharz();
                  c30.cPower += i21;
                  c30 = Char.myCharz();
                  c30.cTiemNang += i21;
               }

               nro.hook.core.EventBus.post(Cmd.PLAYER_UP_EXP, b59, i21, null); // Control Manager: event for the game thread
               Char.myCharz().applyCharLevelPercent();
               if (Char.myCharz().cTypePk == 3) {
                  return;
               }

               GameScr.startFlyText((i21 > 0 ? "+" : "") + i21, Char.myCharz().cx, Char.myCharz().cy - Char.myCharz().ch, 0, -4, 2);
               if (i21 <= 0 || Char.myCharz().petFollow == null || Char.myCharz().petFollow.smallID != 5002) {
                  return;
               }

               ServerEffect.addServerEffect(55, Char.myCharz().petFollow.cmx, Char.myCharz().petFollow.cmy, 1);
               ServerEffect.addServerEffect(55, Char.myCharz().cx, Char.myCharz().cy, 1);
               return;
            case Cmd.ME_UP_COIN_LOCK:
               int j21 = msg.reader().readInt();
               Char c31 = Char.myCharz();
               c31.pendingGold += j21;
               GameScr.startFlyText(j21 > 0 ? "+" + j21 : "" + j21, Char.myCharz().cx, Char.myCharz().cy - Char.myCharz().ch - 10, 0, -2, 1);
               return;
            case Cmd.ME_CHANGE_COIN:
               int k22 = msg.reader().readInt();
               Char c32 = Char.myCharz();
               c32.xu += k22;
               Char.myCharz().xuStr = Res.formatNumber2(Char.myCharz().xu);
               c32 = Char.myCharz();
               c32.pendingGold -= k22;
               GameScr.startFlyText("+" + k22, Char.myCharz().cx, Char.myCharz().cy - Char.myCharz().ch - 10, 0, -2, 1);
               return;
            case Cmd.REQUEST_PLAYERS:
               byte b62 = msg.reader().readByte();

               for (int j24 = 0; j24 < b62; j24++) {
                  int l25 = msg.reader().readInt();
                  short short50 = msg.reader().readShort();
                  short short51 = msg.reader().readShort();
                  long l27 = msg.reader().readLong();
                  Char c36;
                  if ((c36 = GameScr.findCharInMap(l25)) != null) {
                     c36.cx = short50;
                     c36.cy = short51;
                     c36.cHP = l27;
                     System.currentTimeMillis();
                  }
               }

               return;
            case Cmd.UPDATE_ACHIEVEMENT:
               Char.myCharz();
               msg.reader().readUnsignedShort();
               Char.myCharz();
               msg.reader().readUnsignedShort();
               return;
            case Cmd.CHAT_MAP:
               int i24 = msg.reader().readInt();
               String s18 = msg.reader().readUTF();
               Res.outz("user id= " + i24 + " text= " + s18);
               Char c34;
               if (Char.myCharz().charID == i24) {
                  c34 = Char.myCharz();
               } else {
                  c34 = GameScr.findCharInMap(i24);
               }

               if (c34 == null) {
                  return;
               }

               c34.addInfo(s18);
               return;
            case Cmd.NPC_MISS:
               Mob mob17 = null;

               try {
                  mob17 = (Mob)GameScr.vMob.elementAt(msg.reader().readUnsignedByte());
               } catch (Exception exception1) {
               }

               if (mob17 != null) {
                  mob17.hp = msg.reader().readLong();
                  mob17.updateHp_bar();
                  GameScr.startFlyText(mResources.miss, mob17.x, mob17.y - mob17.h, 0, -2, 4);
               }

               return;
            case Cmd.ME_DIE_EXP_DOWN:
               Res.outz("ME DIE XP DOWN NOT IMPLEMENT YET!!!!!!!!!!!!!!!!!!!!!!!!!!");
               return;
            case Cmd.NPC_CHANGE:
               Mob mob18 = null;

               try {
                  mob18 = (Mob)GameScr.vMob.elementAt(msg.reader().readUnsignedByte());
               } catch (Exception exception) {
               }

               if (mob18 == null || mob18.status == 0 || mob18.status == 0) {
                  return;
               }

               mob18.status = 0;
               ServerEffect.addServerEffect(60, mob18.x, mob18.y, 1);
               ItemMap itemmap2 = new ItemMap(
                  msg.reader().readShort(), msg.reader().readShort(), mob18.x, mob18.y, msg.reader().readShort(), msg.reader().readShort()
               );
               GameScr.vItemMap.addElement(itemmap2);
               if (Res.abs(itemmap2.y - Char.myCharz().cy) >= 24 || Res.abs(itemmap2.x - Char.myCharz().cx) >= 24) {
                  return;
               }

               Char.myCharz().charFocus = null;
               return;
            case Cmd.ME_UP_COIN_BAG:
               int i28 = msg.reader().readInt();
               Char c35 = Char.myCharz();
               c35.xu += i28;
               Char.myCharz().xuStr = Res.formatNumber2(Char.myCharz().xu);
               GameScr.startFlyText(i28 > 0 ? "+" + i28 : "" + i28, Char.myCharz().cx, Char.myCharz().cy - Char.myCharz().ch - 10, 0, -2, 1);
               return;
            case Cmd.GET_TASK_ORDER:
               Char.myCharz()
                  .taskOrders
                  .addElement(
                     new TaskOrder(
                        msg.reader().readByte(),
                        msg.reader().readShort(),
                        msg.reader().readShort(),
                        msg.reader().readUTF(),
                        msg.reader().readUTF(),
                        msg.reader().readByte(),
                        msg.reader().readByte()
                     )
                  );
               return;
            case Cmd.GET_TASK_UPDATE:
               byte b66 = msg.reader().readByte();

               for (int k28 = 0; k28 < Char.myCharz().taskOrders.size(); k28++) {
                  TaskOrder taskorder;
                  if ((taskorder = (TaskOrder)Char.myCharz().taskOrders.elementAt(k28)).taskId == b66) {
                     taskorder.count = msg.reader().readShort();
                     return;
                  }
               }

               return;
            default:
               return;
         }
      } catch (Exception exception40) {
         nro.hook.core.NetTrace.failed(msg.command, exception40); // Control Manager: nettrace
         new StringBuffer(String.valueOf(exception40.getMessage())).append(" ").append(exception40.toString()).toString();
         exception40.printStackTrace();
         return;
      } finally {
         if (msg != null) {
            msg.cleanup();
         }
      }
   }

   public static void readUpdateSkill(Message msg) {
      try {
         short short1 = msg.reader().readShort();
         byte b0 = -1;

         try {
            b0 = msg.reader().readByte();
         } catch (Exception exception) {
         }

         if (b0 == 0) {
            short short2 = msg.reader().readShort();

            for (int k1 = 0; k1 < Char.myCharz().vSkill.size(); k1++) {
               Skill skill2;
               if ((skill2 = (Skill)Char.myCharz().vSkill.elementAt(k1)).skillId == short1) {
                  skill2.curExp = short2;
                  return;
               }
            }

            return;
         }

         if (b0 == 1) {
            byte b1 = msg.reader().readByte();

            for (int j1 = 0; j1 < Char.myCharz().vSkill.size(); j1++) {
               Skill skill1;
               if ((skill1 = (Skill)Char.myCharz().vSkill.elementAt(j1)).skillId == short1) {
                  for (int j = 0; j < 20; j++) {
                     ImgByName.getImagePath("Skills_" + skill1.template.id + "_" + b1 + "_" + j, ImgByName.hashImagePath);
                  }

                  return;
               }
            }

            return;
         }

         if (b0 == -1) {
            Skill skill = Skills.get(short1);

            for (int i = 0; i < Char.myCharz().vSkill.size(); i++) {
               if (((Skill)Char.myCharz().vSkill.elementAt(i)).template.id == skill.template.id) {
                  Char.myCharz().vSkill.setElementAt(skill, i);
                  break;
               }
            }

            for (int k = 0; k < Char.myCharz().vSkillFight.size(); k++) {
               if (((Skill)Char.myCharz().vSkillFight.elementAt(k)).template.id == skill.template.id) {
                  Char.myCharz().vSkillFight.setElementAt(skill, k);
                  break;
               }
            }

            for (int l = 0; l < GameScr.onScreenSkill.length; l++) {
               if (GameScr.onScreenSkill[l] != null && GameScr.onScreenSkill[l].template.id == skill.template.id) {
                  GameScr.onScreenSkill[l] = skill;
                  break;
               }
            }

            for (int i1 = 0; i1 < GameScr.keySkill.length; i1++) {
               if (GameScr.keySkill[i1] != null && GameScr.keySkill[i1].template.id == skill.template.id) {
                  GameScr.keySkill[i1] = skill;
                  break;
               }
            }

            if (Char.myCharz().myskill.template.id == skill.template.id) {
               Char.myCharz().myskill = skill;
            }

            GameScr.info1.addInfo(mResources.youJustUpgraded + skill.template.name + mResources.toLevel + skill.point, 0);
            return;
         }
      } catch (Exception exception1) {
      }
   }

   public static void onMessage(DataInputStream dis) throws IOException {
      GameScr.vcSkill = dis.readByte();
      GameScr.gI().sOptionTemplates = new SkillOptionTemplate[dis.readByte()];

      for (int i = 0; i < GameScr.gI().sOptionTemplates.length; i++) {
         GameScr.gI().sOptionTemplates[i] = new SkillOptionTemplate();
         GameScr.gI();
         GameScr.gI();
         dis.readUTF();
      }

      GameScr.nClass = new NClass[dis.readByte()];

      for (int l = 0; l < GameScr.nClass.length; l++) {
         GameScr.nClass[l] = new NClass();
         GameScr.nClass[l].classId = l;
         dis.readUTF();
         GameScr.nClass[l].skillTemplates = new SkillTemplate[dis.readByte()];

         for (int j = 0; j < GameScr.nClass[l].skillTemplates.length; j++) {
            GameScr.nClass[l].skillTemplates[j] = new SkillTemplate();
            GameScr.nClass[l].skillTemplates[j].id = dis.readByte();
            GameScr.nClass[l].skillTemplates[j].name = dis.readUTF();
            GameScr.nClass[l].skillTemplates[j].maxPoint = dis.readByte();
            GameScr.nClass[l].skillTemplates[j].manaUseType = dis.readByte();
            GameScr.nClass[l].skillTemplates[j].type = dis.readByte();
            GameScr.nClass[l].skillTemplates[j].iconId = dis.readShort();
            GameScr.nClass[l].skillTemplates[j].damInfo = dis.readUTF();
            short short1 = 130;
            if (GameCanvas.w == 128 || GameCanvas.h <= 208) {
               short1 = 100;
            }

            GameScr.nClass[l].skillTemplates[j].description = mFont.tahoma_7_green2.splitFontArray(dis.readUTF(), short1);
            GameScr.nClass[l].skillTemplates[j].skills = new Skill[dis.readByte()];

            for (int k = 0; k < GameScr.nClass[l].skillTemplates[j].skills.length; k++) {
               GameScr.nClass[l].skillTemplates[j].skills[k] = new Skill();
               GameScr.nClass[l].skillTemplates[j].skills[k].skillId = dis.readShort();
               GameScr.nClass[l].skillTemplates[j].skills[k].template = GameScr.nClass[l].skillTemplates[j];
               GameScr.nClass[l].skillTemplates[j].skills[k].point = dis.readByte();
               GameScr.nClass[l].skillTemplates[j].skills[k].powRequire = dis.readLong();
               GameScr.nClass[l].skillTemplates[j].skills[k].manaUse = dis.readShort();
               GameScr.nClass[l].skillTemplates[j].skills[k].coolDown = dis.readInt();
               GameScr.nClass[l].skillTemplates[j].skills[k].dx = dis.readShort();
               GameScr.nClass[l].skillTemplates[j].skills[k].dy = dis.readShort();
               dis.readByte();
               GameScr.nClass[l].skillTemplates[j].skills[k].damage = dis.readShort();
               dis.readShort();
               GameScr.nClass[l].skillTemplates[j].skills[k].moreInfo = dis.readUTF();
               Skills.add(GameScr.nClass[l].skillTemplates[j].skills[k]);
            }
         }
      }
   }

   public static Controller gI() {
      if (me == null) {
         me = new Controller();
      }

      return me;
   }

   public void readOpt(Message msg) {
      try {
         byte b0;
         if ((b0 = msg.reader().readByte()) == 0) {
            short short1 = msg.reader().readShort();
            Char.myCharz().idHat = short1;
            SoundMn.gI();
            SoundMn.getStrOption();
         } else if (b0 == 2) {
            int i = msg.reader().readInt();
            byte b1 = msg.reader().readByte();
            b0 = (byte)msg.reader().readShort();
            String s = b0 + "," + b1;
            ImgByName.getImagePath("banner_" + b0, ImgByName.hashImagePath);
            GameCanvas.hashCharBanner.put(String.valueOf(i), s);
         } else if (b0 == 3) {
            short short2;
            SmallImage.createImage(short2 = msg.reader().readShort());
            BackgroudEffect.waterImageId = short2;
         } else if (b0 == 4) {
            String s2 = msg.reader().readUTF();
            GameCanvas.vRunText.addElement(s2);
         } else if (b0 != 5) {
            readOptExtra(b0, msg);
         } else {
            String s3 = "\n|ChienTruong|Log: ";
            byte b2;
            if ((b2 = msg.reader().readByte()) == 0) {
               GameScr.ctTeamName = msg.reader().readUTF();
               GameScr.ctTeamTotal = (GameScr.nTop = GameScr.ctTeamB = msg.reader().readByte()) << 1;
               GameScr.isPaintCt = false;
               s3 = s3 + "\tsub    0|  nCT_team= " + GameScr.ctTeamName + "|nCT_TeamA =" + GameScr.nTop + "  isPaint_CT=false \n";
            } else if (b2 == 1) {
               b0 = (byte)msg.reader().readInt();
               GameScr.ctFloor = b2 = msg.reader().readByte();
               GameScr.ctTimeEnd = b0 * 1000 + mSystem.currentTimeMillis();
               GameScr.isPaintCt = true;
               s3 = s3 + "\tsub    1 floor= " + b2 + "|timeBallte= " + b0 + "isPaint_CT=true \n";
            } else if (b2 != 2) {
               if (b2 == 3) {
                  Service service = Service.gI();
                  b2 = b2;
                  b0 = b0;
                  Service service1 = service;
                  Message message = null;

                  try {
                     (message = new Message(Cmd.OPTION_HAT)).writer().writeByte(b0);
                     message.writer().writeByte(b2);
                     Res.err(" =====> SEND OPTION_HAT " + b0 + "_" + b2);
                     service1.session.sendMessage(message);
                  } catch (Exception exception) {
                  } finally {
                     message.cleanup();
                  }

                  GameScr.ctFloor = 0;
                  GameScr.ctTimeEnd = 0L;
                  GameScr.isPaintCt = false;
                  s3 = s3 + "\tsub    3|  isPaint_CT=false \n";
               } else if (b2 == 4) {
                  GameScr.waitCount = msg.reader().readByte();
                  GameScr.waitMax = msg.reader().readByte();
               }
            } else {
               GameScr.nTop = msg.reader().readByte();
               GameScr.ctTeamB = msg.reader().readByte();
               GameScr.vCtTop.removeAllElements();
               b0 = msg.reader().readByte();

               for (int j = 0; j < b0; j++) {
                  String s1 = "";
                  s1 = s1 + msg.reader().readByte() + "|";
                  s1 = s1 + msg.reader().readUTF() + "|";
                  s1 = s1 + msg.reader().readShort() + "|";
                  s1 = s1 + msg.reader().readInt();
                  GameScr.vCtTop.addElement(s1);
               }

               s3 = s3 + "\tsub   2|  A= " + GameScr.nTop + "|B =" + GameScr.ctTeamB + "  isPaint_CT=true \n";
            }

            Res.err(s3 + "END LOG CT.");
         }
      } catch (Exception exception1) {
      }
   }
}
