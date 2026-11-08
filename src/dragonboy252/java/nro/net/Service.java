package nro.net;

import java.io.IOException;
import java.io.InputStream;
import nro.GameCanvas;
import nro.gfx.ImageSource;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Item;
import nro.model.Mob;
import nro.screen.GameScr;
import nro.ui.TField;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.Rms;
import nro.util.mResources;
import nro.util.mSystem;

public final class Service {
   public static long logController;
   public static Service instance;
   public static boolean reciveFromMainSession;
   public static long curCheckMap;
   public static long curCheckController;
   public static long logMap;
   public ISession session = Session_ME.gI();

   public static Service gI() {
      if (instance == null) {
         instance = new Service();
      }

      return instance;
   }

   public final void skill_not_focus(byte status) {
      Res.outz("Skill not focus so " + status);
      Message message = null;

      try {
         (message = new Message(Cmd.SKILL_NOT_FOCUS)).writer().writeByte(status);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void login(String username, String pass, String version, byte type) {
      Res.outz("Login " + username + " " + pass + " " + version);

      try {
         Message message;
         (message = messageNotLogin(Cmd.LOGIN)).writer().writeUTF(nro.util.LoginCode.get()); // 2.5.2: build code first
         message.writer().writeUTF(username);
         message.writer().writeUTF(pass);
         message.writer().writeUTF(version);
         message.writer().writeByte(type);
         message.writer().writeByte(mResources.language);
         this.session.sendMessage(message);
         message.cleanup();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }
   }

   public final void sendServerData(byte action, int id, byte[] data) {
      Message message = null;

      try {
         Res.outz("SERVER DATA");
         (message = new Message(Cmd.SERVER_DATA)).writer().writeByte(1);
         message.writer().writeInt(id);
         if (data != null) {
            id = data.length;
            message.writer().writeShort(id);
            message.writer().write(data, 0, id);
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void clanInvite(byte action, int playerID, int clanID, int code) {
      Res.outz("invite action = " + action + "layerid= " + playerID + " clanID= " + clanID + " code= " + code);
      Message message = null;

      try {
         (message = new Message(Cmd.CLAN_INVITE)).writer().writeByte(action);
         if (action == 0) {
            message.writer().writeInt(playerID);
         }

         if (action == 1 || action == 2) {
            message.writer().writeInt(clanID);
            message.writer().writeInt(code);
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void giaodich(byte action, int playerID, byte index, int num) {
      Res.outz("giao dich action = " + action);
      Message message = null;

      try {
         (message = new Message(Cmd.GIAO_DICH)).writer().writeByte(action);
         if (action == 0 || action == 1) {
            message.writer().writeInt(playerID);
         }

         if (action == 2) {
            Res.outz("gui len indxe =" + index + " num= " + num);
            message.writer().writeByte(index);
            message.writer().writeInt(num);
         }

         if (action == 4) {
            message.writer().writeByte(index);
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void confirmMenu(short npcID, byte select) {
      Res.outz("confirme menu=" + select + " npc= " + npcID);
      Message message = null;

      try {
         (message = new Message(Cmd.OPEN_UI_CONFIRM)).writer().writeShort(npcID);
         message.writer().writeByte(select);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void requestMaptemplate(int maptemplateId) {
      Message message = null;

      try {
         (message = messageNotMap(Cmd.REQUEST_MAPTEMPLATE)).writer().writeByte(maptemplateId);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void requestModTemplate(int modTemplateId) {
      Message message = null;

      try {
         (message = new Message((byte)11)).writer().writeShort(modTemplateId);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void magicTree(byte type) {
      Message message = new Message(Cmd.MAGIC_TREE);

      try {
         message.writer().writeByte(type);
         this.session.sendMessage(message);
         message.cleanup();
      } catch (Exception exception) {
      }
   }

   public final void getPlayerMenu(int playerID) {
      Message message = null;

      try {
         (message = new Message(Cmd.PLAYER_MENU)).writer().writeInt(playerID);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void updateMap() {
      Message message = null;

      try {
         message = messageNotMap(Cmd.UPDATE_MAP);
         if (Session_ME.gI2().isConnected() && !Session_ME.gI2().connecting) {
            this.session = Session_ME.gI2();
         } else {
            this.session = Session_ME.gI();
         }

         this.session.sendMessage(message);
         this.session = Session_ME.gI();
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void saleItem(byte action, byte type, short id) {
      Message message = null;

      try {
         (message = new Message(Cmd.ITEM_SALE)).writer().writeByte(action);
         message.writer().writeByte(type);
         message.writer().writeShort(id);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void requestPean() {
      Message message = null;

      try {
         message = new Message(Cmd.REQUEST_PEAN);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void addFriend(String name) {
      Message message = null;

      try {
         (message = new Message(Cmd.FRIEND_INVITE)).writer().writeUTF(name);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void setLockInventory(int pass) {
      Message message = null;

      try {
         (message = new Message(Cmd.LOCK_INVENTORY)).writer().writeInt(pass);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   /** Icon requests sent (Control Manager icon research). */
   public static int iconRequests;

   public final void requestIcon(int id) {
      iconRequests++;
      GameCanvas.connect();
      Message message = null;

      try {
         (message = new Message(Cmd.REQUEST_ICON)).writer().writeInt(id);
         if (Session_ME.gI2().isConnected() && !Session_ME.gI2().connecting) {
            this.session = Session_ME.gI2();
         } else {
            this.session = Session_ME.gI();
         }

         this.session.sendMessage(message);
         this.session = Session_ME.gI();
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void SendRada(int i, int id) {
      Message message = new Message((byte)127);

      try {
         message.writer().writeByte(i);
         if (id != -1) {
            message.writer().writeShort(id);
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void addPartyCancel(int charId) {
      Message message = null;

      try {
         (message = new Message(Cmd.PARTY_CANCEL)).writer().writeInt(charId);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void changeName(String name, int id) {
      Message message = null;

      try {
         (message = messageNotMap(Cmd.CHANGE_NAME)).writer().writeInt(id);
         message.writer().writeUTF(name);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void imageSource(MyVector vID) {
      Message message = null;

      try {
         Res.outz("IMAGE SOURCE size= " + vID.size());
         (message = new Message(Cmd.GET_IMAGE_SOURCE2)).writer().writeShort(vID.size());
         if (vID.size() > 0) {
            for (int i = 0; i < vID.size(); i++) {
               Res.outz("gui len str " + ((ImageSource)vID.elementAt(i)).id);
               message.writer().writeUTF(((ImageSource)vID.elementAt(i)).id);
            }
         }

         if (Session_ME.gI2().isConnected() && !Session_ME.gI2().connecting) {
            this.session = Session_ME.gI2();
         } else {
            this.session = Session_ME.gI();
            reciveFromMainSession = true;
         }

         this.session.sendMessage(message);
         this.session = Session_ME.gI();
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void buyItem(byte type, int id, int quantity) {
      Message message = null;

      try {
         (message = new Message(Cmd.ITEM_BUY)).writer().writeByte(type);
         message.writer().writeShort(id);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public static Message messageNotLogin(byte subCmd) throws IOException {
      Message message;
      (message = new Message(Cmd.NOT_LOGIN)).writer().writeByte(subCmd);
      return message;
   }

   public final void openLockAccProtect(int pass) {
      Message message = null;

      try {
         (message = messageNotMap(Cmd.ME_OPEN_LOCK)).writer().writeInt(pass);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void joinClan(int id, byte action) {
      Res.outz("JOIN CLAN " + id);
      Message message = null;

      try {
         (message = new Message(Cmd.CLAN_JOIN)).writer().writeInt(id);
         message.writer().writeByte(action);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void charInfo(String day, String month, String year, String address, String cmnd, String dayCmnd, String noiCapCmnd, String sdt, String name) {
      Message message = null;

      try {
         (message = new Message(Cmd.USER_INFO)).writer().writeUTF(day);
         message.writer().writeUTF(month);
         message.writer().writeUTF(year);
         message.writer().writeUTF(address);
         message.writer().writeUTF(cmnd);
         message.writer().writeUTF(dayCmnd);
         message.writer().writeUTF(noiCapCmnd);
         message.writer().writeUTF(sdt);
         message.writer().writeUTF(name);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void SendCrackBall(byte type, byte soluong) {
      Message message = new Message(Cmd.LUCKY_ROUND);

      try {
         message.writer().writeByte(type);
         if (soluong > 0) {
            message.writer().writeByte(soluong);
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void createChar(String name, int gender, int hair) {
      Message message = new Message(Cmd.NOT_MAP);

      try {
         message.writer().writeByte(2);
         message.writer().writeUTF(name);
         message.writer().writeByte(gender);
         message.writer().writeByte(hair);
         Res.outz("name= " + name + " gender= " + gender + " hair=" + hair);
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      this.session.sendMessage(message);
   }

   public final void friend(byte action, int playerId) {
      Res.outz("add friend");
      Message message = null;

      try {
         (message = new Message(Cmd.FRIEND)).writer().writeByte(action);
         if (playerId != -1) {
            message.writer().writeInt(playerId);
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void requestChangeMap() {
      Message message = new Message(Cmd.MAP_CHANGE);
      this.session.sendMessage(message);
      message.cleanup();
   }

   public final void finishUpdate(int playerID) {
      Message message = null;

      try {
         (message = new Message(Cmd.FINISH_UPDATE)).writer().writeInt(playerID);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
      } finally {
         message.cleanup();
      }
   }

   public final void crystalCollectLock(Item[] items) {
      GameCanvas.msgdlg.pleaseWait();
      Message message = null;

      try {
         message = new Message(Cmd.UPPEARL_LOCK);

         for (int i = 0; i < items.length; i++) {
            if (items[i] != null) {
               message.writer().writeByte(items[i].indexUI);
            }
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void sendCheckController() {
      Message message = null;

      try {
         message = new Message(Cmd.CHECK_CONTROLLER);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
      } finally {
         curCheckController = mSystem.currentTimeMillis();
         message.cleanup();
      }
   }

   public final void kigui(byte action, int itemId, byte moneyType, int money, int quaintly) {
      Message message = null;

      try {
         Res.outz("ki gui action= " + action + " item id= " + itemId);
         (message = new Message(Cmd.KIGUI)).writer().writeByte(action);
         if (action == 0) {
            message.writer().writeShort(itemId);
            message.writer().writeByte(moneyType);
            message.writer().writeInt(money);
            message.writer().writeInt(quaintly);
            Res.outz("ki gui so luong " + quaintly);
         }

         if (action == 1 || action == 2) {
            message.writer().writeShort(itemId);
         }

         if (action == 3) {
            message.writer().writeShort(itemId);
            message.writer().writeByte(moneyType);
            message.writer().writeInt(money);
         }

         if (action == 4) {
            message.writer().writeByte(moneyType);
            message.writer().writeByte(money);
            Res.outz("currTab= " + moneyType + " page= " + money);
         }

         if (action == 5) {
            message.writer().writeShort(itemId);
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void setClientType() {
      if (Rms.loadRMSInt(Rms.rmsClientType) != -1) {
         mSystem.clientType = Rms.loadRMSInt(Rms.rmsClientType);
      }

      try {
         Res.outz("setType");
         Message message;
         (message = messageNotLogin(Cmd.CLIENT_INFO)).writer().writeByte(mSystem.clientType);
         message.writer().writeByte(mGraphics.zoomLevel);
         message.writer().writeBoolean(false);
         message.writer().writeInt(GameCanvas.w);
         message.writer().writeInt(GameCanvas.h);
         message.writer().writeBoolean(TField.isQwerty);
         message.writer().writeBoolean(GameCanvas.isTouch);
         message.writer().writeUTF(System.getProperty("microedition.platform") + "|2.5.2");
         InputStream inputstream;
         if ((inputstream = this.getClass().getResourceAsStream("res\\info")) != null) {
            inputstream.read((byte[])null);
            message.writer().writeShort(((Object[])null).length);
            message.writer().write((byte[])null);
            Res.err("write " + ((Object[])null).length + "|2.5.2");
         }

         this.session.sendMessage(message);
         message.cleanup();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }
   }

   public final void chat(String text) {
      {
         Message message = null;

         try {
            Res.outz("Send chat " + text);
            (message = new Message(Cmd.CHAT_MAP)).writer().writeUTF(text);
            this.session.sendMessage(message);
            return;
         } catch (Exception exception) {
            exception.printStackTrace();
         } finally {
            message.cleanup();
         }
      }
   }

   public final void login2(String user) {
      Res.outz("Login 2");
      Message message = null;

      try {
         (message = new Message(Cmd.LOGIN2)).writer().writeUTF(user);
         message.writer().writeByte(1);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void petInfo() {
      Message message = null;

      try {
         message = new Message(Cmd.PET_INFO);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void enemy(byte b, int charID) {
      Res.outz("add friend");
      Message message = null;

      try {
         (message = new Message(Cmd.ENEMY_LIST)).writer().writeByte(b);
         if (b == 1 || b == 2) {
            message.writer().writeInt(charID);
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void transportNow() {
      Message message = null;

      try {
         message = new Message(Cmd.TRANSPORT);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   /** Pick requests sent, by the caller "Class.method" (Control Manager research: who picks what). */
   public static final java.util.Hashtable pickCallers = new java.util.Hashtable();

   private static final boolean PICK_TRACE = "true".equals(System.getProperty("nro.farmtrace"));

   public final void pickItem(int itemMapId) {
      if (!nro.hook.core.PickCore.packet()) { // Control Manager: one pick a second for the whole client (E18)
         return;
      }

      try {
         StackTraceElement[] st = new Throwable().getStackTrace();
         String k = st.length > 1 ? st[1].getClassName() + "." + st[1].getMethodName() : "?";
         Integer n = (Integer)pickCallers.get(k);
         pickCallers.put(k, new Integer(n == null ? 1 : n.intValue() + 1));
         if (PICK_TRACE) { // -Dnro.farmtrace: who asked for which item (E2E nopick)
            int tpl = -1;
            for (int i = 0; i < nro.screen.GameScr.vItemMap.size(); i++) {
               nro.model.ItemMap it = (nro.model.ItemMap)nro.screen.GameScr.vItemMap.elementAt(i);
               if (it.itemMapID == itemMapId && it.template != null) tpl = it.template.id;
            }

            System.out.println("[pickreq] " + System.currentTimeMillis() + " " + k + " " + tpl);
         }
      } catch (Throwable t) {
      }

      Message message = null;

      try {
         (message = new Message(Cmd.ITEMMAP_MYPICK)).writer().writeShort(itemMapId);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public static Message messageNotMap(byte subCmd) throws IOException {
      Message message;
      (message = new Message(Cmd.NOT_MAP)).writer().writeByte(subCmd);
      return message;
   }

   public final void finishUpdate() {
      Message message = null;

      try {
         message = new Message(Cmd.FINISH_UPDATE);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void charMove() {
      int i = Char.myCharz().cx - Char.myCharz().cxSend;
      int j = Char.myCharz().cy - Char.myCharz().cySend;
      if (!Char.ischangingMap
         && (i != 0 || j != 0)
         && !Controller.isStopReadMessage
         && !Char.myCharz().isTeleport
         && Char.myCharz().cy > 0
         && !Char.myCharz().telePortSkill) {
         try {
            Message message = new Message(Cmd.PLAYER_MOVE);
            Char.myCharz().cxSend = Char.myCharz().cx;
            Char.myCharz().cySend = Char.myCharz().cy;
            Char.myCharz();
            Char.myCharz();
            Char.myCharz();
            Char.myCharz();
            if (TileMap.tileTypeAt(Char.myCharz().cx / TileMap.size, Char.myCharz().cy / TileMap.size) == 0) {
               message.writer().writeByte(1);
            } else {
               message.writer().writeByte(0);
            }

            message.writer().writeShort(Char.myCharz().cx);
            if (j != 0) {
               message.writer().writeShort(Char.myCharz().cy);
            }

            this.session.sendMessage(message);
            GameScr.tickMove++;
            message.cleanup();
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public final void requestBagImage(int bagId) {
      Res.outz("request bag image");
      Message message = null;

      try {
         (message = new Message(Cmd.GET_BAG)).writer().writeShort(bagId);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void selectSkill(int skillTemplateId) {
      Res.outz(Char.myCharz().cName + " SELECT SKILL " + skillTemplateId);
      Message message = null;

      try {
         (message = new Message(Cmd.SKILL_SELECT)).writer().writeShort(skillTemplateId);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void upPotential(int typePotential, int num) {
      Message message = null;

      try {
         boolean flag = true;
         Message message1;
         (message1 = new Message(Cmd.SUB_COMMAND)).writer().writeByte(16);
         message = message1;
         message1.writer().writeByte(typePotential);
         message1.writer().writeShort(num);
         Res.outz("gửi tăng tiềm năng NUM= " + num + " type= " + typePotential);
         this.session.sendMessage(message1);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void wakeUpFromDead() {
      Message message = null;

      try {
         message = new Message(Cmd.ME_LIVE);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void cancelInviteTrade() {
      Message message = null;

      try {
         message = new Message((byte)50);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void clanImage(byte id) {
      Message message = null;

      try {
         (message = new Message(Cmd.CLAN_IMAGE)).writer().writeByte(id);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void useItem(byte type, byte where, byte index, short template) {
      if (Char.myCharz().statusMe != 14) {
         Message message = null;

         try {
            (message = new Message(Cmd.USE_ITEM)).writer().writeByte(type);
            message.writer().writeByte(where);
            message.writer().writeByte(index);
            if (index == -1) {
               message.writer().writeShort(template);
            }

            this.session.sendMessage(message);
            if (type == 0) {
               nro.hook.item.ItemCore.sent(System.currentTimeMillis()); // every item use counts for the 1.5 s gap
            }
         } catch (Exception exception) {
            exception.printStackTrace();
            return;
         } finally {
            message.cleanup();
         }
      }
   }

   public final void speacialSkill(byte index) {
      Message message = null;

      try {
         (message = new Message(Cmd.SPEACIAL_SKILL)).writer().writeByte(0);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void leaveClan() {
      Res.outz("LEAVE CLAN");
      Message message = null;

      try {
         message = new Message(Cmd.CLAN_LEAVE);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void requestMagicTree(byte type) {
      Res.outz("request magic tree");
      Message message = null;

      try {
         (message = new Message(Cmd.MAGIC_TREE)).writer().writeByte(2);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void sendCheckMap() {
      Message message = null;

      try {
         message = new Message(Cmd.CHECK_MAP);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
      } finally {
         curCheckMap = mSystem.currentTimeMillis();
         message.cleanup();
      }
   }

   public final void petStatus(byte status) {
      Message message = null;

      try {
         (message = new Message(Cmd.PET_STATUS)).writer().writeByte(status);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void menuId(short menuId) {
      Message message = null;

      try {
         (message = new Message(Cmd.OPEN_MENU_ID)).writer().writeShort(menuId);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void chatGlobal(String text) {
      Message message = null;

      try {
         (message = new Message(Cmd.CHAT_THEGIOI_CLIENT)).writer().writeUTF(text);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void acceptInviteTrade(int playerMapId) {
      Message message = null;

      try {
         (message = new Message(Cmd.TRADE_INVITE_ACCEPT)).writer().writeInt(playerMapId);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void getEffData(short id) {
      Message message = null;

      try {
         (message = new Message(Cmd.GET_EFFDATA)).writer().writeShort(id);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void sendPlayerAttack(MyVector vMob, MyVector vChar, int type) {
      if (!nro.hook.combat.CombatCore.attackPacket(type)) { // Control Manager: E3 floor
         return;
      }

      try {
         Res.outz("SEND ATTACT vChar=  " + vChar.size());
         Message message = null;
         if (type != 0) {
            if (vMob.size() > 0 && vChar.size() > 0) {
               if (type == 1) {
                  message = new Message(Cmd.PLAYER_ATTACK_N_P);
               } else if (type == 2) {
                  message = new Message(Cmd.PLAYER_ATTACK_P_N);
               }

               message.writer().writeByte(vMob.size());

               for (int k = 0; k < vMob.size(); k++) {
                  Mob mob1 = (Mob)vMob.elementAt(k);
                  message.writer().writeByte(mob1.mobId);
               }

               for (int l = 0; l < vChar.size(); l++) {
                  Char c1;
                  if ((c1 = (Char)vChar.elementAt(l)) != null) {
                     message.writer().writeInt(c1.charID);
                  } else {
                     message.writer().writeInt(-1);
                  }
               }
            } else if (vMob.size() > 0) {
               Res.outz("PLAYER ATTACK NPC");
               message = new Message(Cmd.PLAYER_ATTACK_NPC);

               for (int j = 0; j < vMob.size(); j++) {
                  Mob mob;
                  if (!(mob = (Mob)vMob.elementAt(j)).isMobMe) {
                     message.writer().writeByte(mob.mobId);
                  } else {
                     message.writer().writeByte(-1);
                     message.writer().writeInt(mob.mobId);
                  }
               }
            } else if (vChar.size() > 0) {
               Res.outz("player attack player ");
               message = new Message(Cmd.PLAYER_ATTACK_PLAYER);

               for (int i = 0; i < vChar.size(); i++) {
                  Char c0 = (Char)vChar.elementAt(i);
                  message.writer().writeInt(c0.charID);
               }
            }

            message.writer().writeByte((byte)Char.myCharz().cdir);
            if (message != null) {
               this.session.sendMessage(message);
            }
         }
      } catch (Exception exception) {
      }
   }

   public final void sendDelAcc() {
      Message message = new Message(Cmd.DEL_ACC);

      try {
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
      } finally {
         message.cleanup();
      }
   }

   public final void requestMapSelect(int selected) {
      Res.outz("request magic tree");
      Message message = null;

      try {
         (message = new Message(Cmd.MAP_TRASPORT)).writer().writeByte(selected);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void openMenu(int npcId) {
      Res.outz("npc id" + npcId);
      Message message = null;

      try {
         (message = new Message(Cmd.OPEN_UI_MENU)).writer().writeShort(npcId);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void requestChangeZone(int zoneId) {
      Message message = new Message(Cmd.ZONE_CHANGE);

      try {
         message.writer().writeByte(zoneId);
         this.session.sendMessage(message);
         nro.hook.core.ZoneCore.sent(System.currentTimeMillis()); // every zone change counts for the 5 s gap
         message.cleanup();
      } catch (Exception exception) {
      }
   }

   public final void sendCardInfo(String NAP, String PIN) {
      Message message = null;

      try {
         (message = messageNotMap(Cmd.INPUT_CARD)).writer().writeUTF(NAP);
         message.writer().writeUTF(PIN);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void getImgByName(String nameImg) {
      Message message = null;

      try {
         (message = new Message(Cmd.ME_DIE_EXP_DOWN)).writer().writeUTF(nameImg);
         Res.outz(">>>getGetImgByName = " + nameImg);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void new_skill_not_focus(byte idTemplateSkill, byte dir, short x, short y) {
      Message message = null;

      try {
         (message = new Message(Cmd.SKILL_NOT_FOCUS)).writer().writeByte(20);
         message.writer().writeByte(idTemplateSkill);
         message.writer().writeShort(Char.myCharz().cx);
         message.writer().writeShort(Char.myCharz().cy);
         message.writer().writeByte(dir);
         message.writer().writeShort(x);
         message.writer().writeShort(y);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
      } finally {
         message.cleanup();
      }
   }

   public final void menu(int npcId, int menuId, int optionId) {
      Message message = null;

      try {
         (message = new Message(Cmd.MENU)).writer().writeByte(npcId);
         message.writer().writeByte(menuId);
         message.writer().writeByte(optionId);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void searchClan(String text) {
      Res.outz("send SEARCH CLAN " + text);
      Message message = null;

      try {
         (message = new Message(Cmd.CLAN_SEARCH)).writer().writeUTF(text);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void getClan(byte action, int imgId, String slogan) {
      Message message = null;

      try {
         (message = new Message(Cmd.CLAN_CREATE_INFO)).writer().writeByte(action);
         if (action == 2 || action == 4) {
            message.writer().writeShort((short)imgId);
            message.writer().writeUTF(slogan);
            Res.outz("SEND SLOGAN= " + slogan);
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void getArchivemnt(int index) {
      Res.outz("get ngoc");
      Message message = null;

      try {
         (message = new Message(Cmd.ARCHIVEMENT)).writer().writeByte(index);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void clearAccProtect(int pass2) {
      Message message = null;

      try {
         (message = messageNotMap(Cmd.ME_CLEAR_LOCK)).writer().writeInt(pass2);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void clanDonate(int id) {
      Message message = null;

      try {
         Res.outz("CLAN DONATE");
         (message = new Message(Cmd.CLAN_DONATE)).writer().writeInt(id);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void sendTop(String topName, byte selected) {
      Message message = null;

      try {
         (message = new Message(Cmd.TOP)).writer().writeUTF(topName);
         message.writer().writeByte(selected);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void getItem(byte type, byte id) {
      Message message = null;

      try {
         (message = new Message(Cmd.GET_ITEM)).writer().writeByte(type);
         message.writer().writeByte(id);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void checkMMove(int second) {
      Message message = new Message(Cmd.CHECK_MOVE);

      try {
         message.writer().writeInt(second);
         this.session.sendMessage(message);
         message.cleanup();
      } catch (Exception exception) {
      }
   }

   public final void getMapOffline() {
      Res.outz("send map offline");
      Message message = null;

      try {
         message = new Message(Cmd.MAP_OFFLINE);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void gotoPlayer(int id) {
      Message message = null;

      try {
         (message = new Message(Cmd.REQUEST_PLAYERS)).writer().writeInt(id);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void getFlag(byte action, byte flagType) {
      Message message = null;

      try {
         (message = new Message(Cmd.CHANGE_FLAG)).writer().writeByte(action);
         Res.outz("------------service--  " + action + "   " + flagType);
         if (action != 0) {
            message.writer().writeByte(flagType);
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void playerMenuAction(int charId, short select) {
      Message message = null;

      try {
         (message = new Message(Cmd.SUB_COMMAND)).writer().writeByte(64);
         message.writer().writeInt(charId);
         message.writer().writeShort(select);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void clientOk() {
      Message message = null;

      try {
         message = messageNotMap(Cmd.CLIENT_OK);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void finishLoadMap() {
      Res.outz("finishLoadMap");
      Message message = null;

      try {
         message = new Message(Cmd.FINISH_LOADMAP);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void activeAccProtect(int pass) {
      Message message = null;

      try {
         (message = messageNotMap(Cmd.ME_ACTIVE)).writer().writeInt(pass);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void getBgTemplate(short id) {
      Res.outz("get image id= " + id);
      Message message = null;

      try {
         (message = new Message(Cmd.BACKGROUND_TEMPLATE)).writer().writeShort(id);
         if (Session_ME.gI2().isConnected() && !Session_ME.gI2().connecting) {
            this.session = Session_ME.gI2();
         } else {
            this.session = Session_ME.gI();
         }

         this.session.sendMessage(message);
         this.session = Session_ME.gI();
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void funsion(byte type) {
      Message message = null;

      try {
         Res.outz("FUNSION");
         (message = new Message(Cmd.FUSION)).writer().writeByte(type);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void sendClientInput(TField[] t) {
      Message message = null;

      try {
         (message = new Message(Cmd.CLIENT_INPUT)).writer().writeByte(t.length);

         for (int i = 0; i < t.length; i++) {
            message.writer().writeUTF(t[i].getText());
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void updateSkill() {
      Message message = null;

      try {
         message = messageNotMap(Cmd.UPDATE_SKILL);
         if (Session_ME.gI2().isConnected() && !Session_ME.gI2().connecting) {
            this.session = Session_ME.gI2();
         } else {
            this.session = Session_ME.gI();
         }

         this.session.sendMessage(message);
         this.session = Session_ME.gI();
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void chatPlayer(String text, int id) {
      Message message = null;

      try {
         (message = new Message(Cmd.CHAT_PLAYER)).writer().writeInt(id);
         message.writer().writeUTF(text);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void clanRemote(int id, byte role) {
      Res.outz("REMOTE CLAN id = " + id + " role= " + role);
      Message message = null;

      try {
         (message = new Message(Cmd.CLAN_REMOTE)).writer().writeInt(id);
         message.writer().writeByte(role);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void mobCapcha(char ch) {
      Res.outz("cap char c= " + ch);
      Message message = null;

      try {
         (message = new Message(Cmd.MOB_CAPCHA)).writer().writeChar(ch);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void player_vs_player(byte action, byte type, int playerId) {
      Res.outz("PLAYER VS PLAYER");
      Message message = null;

      try {
         (message = new Message(Cmd.PLAYER_VS_PLAYER)).writer().writeByte(action);
         message.writer().writeByte(type);
         message.writer().writeInt(playerId);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void updateItem() {
      Message message = null;

      try {
         message = messageNotMap(Cmd.UPDATE_ITEM);
         if (Session_ME.gI2().isConnected() && !Session_ME.gI2().connecting) {
            this.session = Session_ME.gI2();
         } else {
            this.session = Session_ME.gI();
         }

         this.session.sendMessage(message);
         this.session = Session_ME.gI();
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void requestRegister(String username, String password, String userAo, String version) {
      Res.outz("Request Register " + username + " " + password + " " + version);

      try {
         Message message;
         (message = messageNotLogin(Cmd.REGISTER)).writer().writeUTF(username);
         message.writer().writeUTF(password);
         if (userAo != null && !userAo.equals("")) {
            message.writer().writeUTF(userAo);
            message.writer().writeUTF("a");
         }

         this.session.sendMessage(message);
         message.cleanup();
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }
   }

   public final void clanMessage(int type, String text, int clanID) {
      Message message = null;

      try {
         Res.outz("CLAN MESSAGE");
         (message = new Message(Cmd.CLAN_MESSAGE)).writer().writeByte(type);
         if (type == 0) {
            message.writer().writeUTF(text);
         }

         if (type == 2) {
            message.writer().writeInt(clanID);
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void requestPlayerInfo(int charId) {
      Message message = null;

      try {
         (message = new Message(Cmd.SUB_COMMAND)).writer().writeByte(63);
         message.writer().writeInt(charId);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void combine(byte action, MyVector id) {
      Res.outz("combine");
      Message message = null;

      try {
         (message = new Message(Cmd.COMBINNE)).writer().writeByte(1);
         message.writer().writeByte(id.size());

         for (int i = 0; i < id.size(); i++) {
            message.writer().writeByte(((Item)id.elementAt(i)).indexUI);
            Res.outz("gui id " + ((Item)id.elementAt(i)).indexUI);
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void sendThachDau(int id) {
      Res.outz("GUI THACH DAUA");
      Message message = null;

      try {
         (message = new Message(Cmd.THACHDAU)).writer().writeInt(id);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void clanMember(int id) {
      Res.outz("MEMBER CLAN " + id);
      Message message = null;

      try {
         (message = new Message(Cmd.CLAN_MEMBER)).writer().writeInt(id);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void changeOnKeyScr(byte[] skill) {
      Message message = null;

      try {
         message = new Message(Cmd.CHANGE_ONSKILL);

         for (int i = 0; i < GameScr.onScreenSkill.length; i++) {
            message.writer().writeByte(skill[i]);
         }

         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void getResource(byte action, MyVector vResourceIndex) {
      Res.outz("request resource action= " + action);
      Message message = null;

      try {
         (message = new Message(Cmd.GET_IMAGE_SOURCE)).writer().writeByte(action);
         if (Session_ME.gI2().isConnected() && !Session_ME.gI2().connecting) {
            this.session = Session_ME.gI2();
         } else {
            reciveFromMainSession = true;
            this.session = Session_ME.gI();
         }

         this.session.sendMessage(message);
         this.session = Session_ME.gI();
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void openUIZone() {
      Message message = null;

      try {
         message = new Message(Cmd.OPEN_UI_ZONE);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void textBoxId(short menuId, String str) {
      Message message = null;

      try {
         (message = new Message(Cmd.OPEN_TEXT_BOX_ID)).writer().writeShort(menuId);
         message.writer().writeUTF(str);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void addPartyAccept(int charId) {
      Message message = null;

      try {
         (message = new Message(Cmd.PARTY_ACCEPT)).writer().writeInt(charId);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void acceptPleaseParty(String str) {
      Message message = null;

      try {
         (message = new Message(Cmd.ACCEPT_PLEASE_PARTY)).writer().writeUTF(str);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void updateData() {
      Message message = null;

      try {
         message = new Message(Cmd.UPDATE_DATA);
         if (Session_ME.gI2().isConnected() && !Session_ME.gI2().connecting) {
            this.session = Session_ME.gI2();
         } else {
            this.session = Session_ME.gI();
         }

         this.session.sendMessage(message);
         this.session = Session_ME.gI();
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }

   public final void returnTownFromDead() {
      Message message = null;

      try {
         message = new Message(Cmd.ME_BACK);
         this.session.sendMessage(message);
         return;
      } catch (Exception exception) {
         exception.printStackTrace();
      } finally {
         message.cleanup();
      }
   }
}
