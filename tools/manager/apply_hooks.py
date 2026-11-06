#!/usr/bin/env python3
"""Re-insert the Control Manager hook calls into regenerated game source.

Run after tools/decompile/regen_dragonboy.sh. ManagerHook.java itself lives in src/dragonboy252/manager/ (not touched
by regen); only these edits to generated files have to be put back. Safe to run twice. An optional argument names
another root holding src/dragonboy252/java (the idempotency test runs on a copy).
"""
import pathlib
import sys

ROOT = pathlib.Path(sys.argv[1]).resolve() if len(sys.argv) > 1 else pathlib.Path(__file__).resolve().parents[2]
NRO = ROOT / 'src/dragonboy252/java/nro'

# The network thread hands server messages to the game thread (nro.hook.core.EventBus, FEATURES.md 4.1, E24): each
# post goes where the stock code has read what it needs and updated its own state, uses only its locals, and never
# reads the message itself.
BUS = 'nro.hook.core.EventBus'
NOTE = ' // Control Manager: event for the game thread'


def post(indent, args):
    return ' ' * indent + BUS + '.post(' + args + ');' + NOTE + '\n'


def after(name, anchor, indent, args):
    """Insert a post right after anchor."""
    return (name, anchor, anchor + post(indent, args))


def before(name, anchor, indent, args):
    """Insert a post right before anchor."""
    return (name, anchor, post(indent, args) + anchor)


C = 'net/Controller.java'
C2 = 'net/Controller2.java'

# Call sites of the new client UI (docs/design/client-ui.md 4.2): inserted lines carry UI_NOTE.
UI_NOTE = ' // Control Manager: UI'


def ui_line(indent, code):
    return ' ' * indent + code + UI_NOTE + '\n'


# A stock line replaced by a call into nro.hook.ui ends with UI_CALL (ApplyHooksTest puts the stock line back).
UI_CALL = ' // Control Manager: UI (client-ui.md)'


def ui_call(indent, code):
    return ' ' * indent + code + UI_CALL + '\n'


PATCHES = [
    # the hook's tick, top of GameCanvas.update
    ('GameCanvas.java',
     '   public final void update() {\n',
     '   public final void update() {\n      ManagerHook.tick();\n'),
    # desktop shortcuts (3.3.4, UiKeys; uikeys): the key is taken on the Swing thread before keyAsciiPress (which
    # GameScr would turn into a chat), its stock handler runs on the game thread right after the hook's tick
    ('GameCanvas.java',
     '      ManagerHook.tick();\n',
     '      ManagerHook.tick();\n' + ui_line(6, 'nro.hook.ui.UiKeys.run();')),
    ('GameCanvas.java',
     '   public final void keyPressed(int keyCode) {\n      lastTimePress = System.currentTimeMillis();\n',
     '   public final void keyPressed(int keyCode) {\n      lastTimePress = System.currentTimeMillis();\n'
     + ui_line(6, 'if (nro.hook.ui.UiKeys.latch(keyCode)) {') + ui_line(9, 'return;') + ui_line(6, '}')),
    # hidden slots paint about once a second (features/display-perf-misc.md (a))
    ('GameCanvas.java',
     '   public final void paint(Graphics gx) {\n',
     '   public final void paint(Graphics gx) {\n      if (!ManagerHook.shouldPaint()) {\n         return;\n      }\n\n'),
    # chat bubbles, so the hook can tell our own pet's call from anyone else's
    ('model/Char.java',
     '   public final void addInfo(String info) {\n',
     '   public final void addInfo(String info) {\n      nro.ManagerHook.onChat(this, info);\n'),
    # the mod's unconditional zone / pet / home-pick polling, replaced by on-demand requests
    ('mod/TaiptMod.java',
     '''      if (GameCanvas.gameTick % 20 == 0) {
         Service.gI().openUIZone();
      }

      if (TileMap.mapID == Char.myCharz().cgender + 21 && GameCanvas.gameTick % 10 == 0) {
         Service.gI().pickItem(-1);
      }

      if (Char.myCharz().havePet && GameCanvas.gameTick % 20 == 0) {
         Service.gI().petInfo();
      }
''',
     '      nro.ManagerHook.periodicRequests();\n'),

    # every attack packet of the client, the stock fire, the pet call and Trị thương included, goes through CombatCore's
    # 500 ms floor (E3, combat audit bug 4): one sent sooner after the previous one is dropped, as the 2.5.2 PC
    # client's sendPlayerAttack does (research/v252.md section 6)
    ('net/Service.java',
     '   public final void sendPlayerAttack(MyVector vMob, MyVector vChar, int type) {\n      try {\n',
     '   public final void sendPlayerAttack(MyVector vMob, MyVector vChar, int type) {\n'
     '      if (!nro.hook.combat.CombatCore.attackPacket(type)) { // Control Manager: E3 floor\n         return;\n      }\n\n'
     '      try {\n'),

    # --- EventBus posts (Controller: the network thread) ---
    # MOB_HP -9: the new HP is set
    after(C, '               mob10.hp = msg.reader().readLong();\n               mob10.updateHp_bar();\n',
          15, 'Cmd.MOB_HP, 0, 0, mob10'),
    # NPC_DIE -12: the mob is dying (its drops follow in the same message)
    after(C, '               mob6.startDie();\n', 15, 'Cmd.NPC_DIE, 0, 0, mob6'),
    # NPC_LIVE -13: back with full HP
    after(C, '               mob7.updateHp_bar();\n', 15, 'Cmd.NPC_LIVE, 0, 0, mob7'),
    # ME_DIE -17, ME_LIVE -16
    before(C, '               Char.myCharz();\n               return;\n            case Cmd.ME_LIVE:\n', 15, 'Cmd.ME_DIE, 0, 0, null'),
    before(C, '               return;\n            case Cmd.NPC_LIVE:\n', 15, 'Cmd.ME_LIVE, 0, 0, null'),
    # ME_LOAD_POINT -42: base points, speed (a = cspeed)
    before(C, '               InfoDlg.hide();\n               break;\n            case Cmd.UPDATE_CAPTION:\n',
           15, 'Cmd.ME_LOAD_POINT, Char.myCharz().cspeed, 0, null'),
    # RESET_POINT 46: the server put us back at a position
    after(C, '               Char.myCharz().setResetPoint(msg.reader().readShort(), msg.reader().readShort());\n',
          15, 'Cmd.RESET_POINT, Char.myCharz().cx, Char.myCharz().cy, null'),
    # UPDATE_COOLDOWN -94: a = skill id, b = ms left; the stock stamp move itself runs on the game thread
    # (CombatCore.onCooldown), so the farm never sees the stamp move before the record of it
    after(C, '                  int k13 = msg.reader().readInt();\n', 18, 'Cmd.UPDATE_COOLDOWN, short29, k13, null'),
    # PET_INFO -107: a = 0 no pet, 1 has a pet, 2 the pet's figures were read
    after(C, '               if (b1 != 2) {\n', 18, 'Cmd.PET_INFO, b1, 0, null'),
    before(C, '               break;\n            case Cmd.ENEMY_LIST:\n', 15, 'Cmd.PET_INFO, 2, 0, null'),
    # BAG -36 (a = its action), MAGIC_TREE -34
    before(C, '               break;\n            case Cmd.BOX:\n', 15, 'Cmd.BAG, b33, 0, null'),
    before(C, '               break;\n            case Cmd.BACKGROUND_TEMPLATE:\n', 15, 'Cmd.MAGIC_TREE, b35, 0, null'),
    # ITEMMAP_ADD 68: a = item map id, b = owner, obj = the ItemMap
    before(C, '               break;\n            case Cmd.DEL_ACC:\n', 15, 'Cmd.ITEMMAP_ADD, itemmap.itemMapID, j6, itemmap'),
    # ITEMMAP_REMOVE -21 (a = item map id), ITEMMAP_PLAYERPICK -19 (a = item map id, obj = the char or null)
    after(C, '            case Cmd.ITEMMAP_REMOVE:\n               short short10 = msg.reader().readShort();\n',
          15, 'Cmd.ITEMMAP_REMOVE, short10, 0, null'),
    after(C, '               Char c3 = GameScr.findCharInMap(msg.reader().readInt());\n',
          15, 'Cmd.ITEMMAP_PLAYERPICK, short12, 0, c3'),
    # OPEN_UI_ZONE 29: the zone list was read
    after(C, '               GameScr.gI().openUIZone(msg);\n', 15, 'Cmd.OPEN_UI_ZONE, 0, 0, null'),
    # PLAYER_UP_EXP -3: a = kind (0 power, 1 potential, 2 both), b = amount
    before(C, '               Char.myCharz().applyCharLevelPercent();\n               if (Char.myCharz().cTypePk == 3) {\n',
           15, 'Cmd.PLAYER_UP_EXP, b59, i21, null'),
    # PLAYER_ATTACK_NPC 54 (server to client): another char (a player or a pet, ours too) hit mobs; a = its char id,
    # obj = the mobs it hit (CombatTrace: who killed a mob our packet was on its way to)
    after(C, '               c6.charFocus = null;\n               c6.mobFocus = c6.attMobs[0];\n',
          15, 'Cmd.PLAYER_ATTACK_NPC, c6.charID, 0, c6.attMobs'),
    # NPC_ATTACK_ME -11: a mob hits us (obj = the mob); the hit itself is painted by the stock code after
    before(C, '               if (mob8.isBusyAttackSomeOne) {\n', 15, 'Cmd.NPC_ATTACK_ME, 0, 0, mob8'),
    # PLAYER_ATTACK_PLAYER -60 with us among the targets: a = the attacker's char id, obj = the attacker (after the
    # stock auto-play's own zone change, which only runs while it plays)
    after(C, '                           Service.gI().requestChangeZone(-1);\n'
             '                           GameScr.isAutoPlaySuspended = true;\n                        }\n',
          24, 'Cmd.PLAYER_ATTACK_PLAYER, i2, 0, c38'),
    # MAP_READY: a map (or zone) finished loading
    after(C, '      Res.err(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> Loadmap thanh cong");\n', 6, BUS + '.MAP_READY, 0, 0, null'),
    # Chẩn đoán màn hình (Diag, act diag): the last map loads and a load that threw, for the manager's log
    (C, '      nro.hook.core.EventBus.post(nro.hook.core.EventBus.MAP_READY, 0, 0, null); // Control Manager: event for the game thread\n',
     '      nro.hook.core.EventBus.post(nro.hook.core.EventBus.MAP_READY, 0, 0, null); // Control Manager: event for the game thread\n'
     '      nro.hook.core.Diag.mapReady(); // Control Manager: Chẩn đoán màn hình\n'),
    (C, '         Res.err(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> Loadmap khong thanh cong");\n',
     '         Res.err(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> Loadmap khong thanh cong");\n'
     '         nro.hook.core.Diag.mapFailed(exception); // Control Manager: Chẩn đoán màn hình\n'
     '         exception.printStackTrace();\n'),
    (C, '                  TileMap.loadMapFromResource(TileMap.mapID);\n'
        '               } catch (Exception exception32) {\n',
     '                  TileMap.loadMapFromResource(TileMap.mapID);\n'
     '                  nro.hook.core.Diag.mapInfo(TileMap.mapID, TileMap.zoneID, true); // Control Manager: Chẩn đoán màn hình\n'
     '               } catch (Exception exception32) {\n'
     '                  nro.hook.core.Diag.mapInfo(TileMap.mapID, TileMap.zoneID, false); // Control Manager: Chẩn đoán màn hình\n'),
    (C, '                  TileMap.types = new int[TileMap.maps.length];\n                  msg = this.messWait;\n',
     '                  TileMap.types = new int[TileMap.maps.length];\n'
     '                  nro.hook.core.Diag.template(this.messWait != null); // Control Manager: Chẩn đoán màn hình\n'
     '                  msg = this.messWait;\n'),
    # server notices in the info line: the text read into a local first, then shown as before
    (C,
     '            case Cmd.SERVER_MESSAGE:\n               GameScr.info1.addInfo(msg.reader().readUTF(), 0);\n',
     '            case Cmd.SERVER_MESSAGE:\n               String hookServerText = msg.reader().readUTF();\n'
     '               GameScr.info1.addInfo(hookServerText, 0);\n'
     + post(15, BUS + '.SERVER_TEXT, Cmd.SERVER_MESSAGE, 0, hookServerText')),
    (C,
     '            case Cmd.SERVER_ALERT:\n               GameScr.info1.addInfo(msg.reader().readUTF(), 0);\n',
     '            case Cmd.SERVER_ALERT:\n               String hookAlertText = msg.reader().readUTF();\n'
     '               GameScr.info1.addInfo(hookAlertText, 0);\n'
     + post(15, BUS + '.SERVER_TEXT, Cmd.SERVER_ALERT, 0, hookAlertText')),

    # a server list from the server (EXTRA_LINK 127, messageNotLogin 2): the hook's login waits for one before it
    # picks the account's server, so a slot's stale addresses are replaced first
    (C,
     '            ServerListScreen.getServerList(ServerListScreen.linkDefault = s = msg.reader().readUTF());\n',
     '            ServerListScreen.getServerList(ServerListScreen.linkDefault = s = msg.reader().readUTF());\n'
     '            nro.ManagerHook.onServerList(); // Control Manager: a server list from the server\n'),
    (C,
     '               ServerListScreen.getServerList(ServerListScreen.linkDefault = msg.reader().readUTF());\n',
     '               ServerListScreen.getServerList(ServerListScreen.linkDefault = msg.reader().readUTF());\n'
     '               nro.ManagerHook.onServerList(); // Control Manager: a server list from the server\n'),

    # --- EventBus posts (Controller2: the network thread) ---
    # AUTOPLAY -116: a = 1 when the stock auto-play (TDLT) may run
    after(C2, '               GameScr.canAutoPlay = msg.reader().readByte() == 1;\n',
          15, 'Cmd.AUTOPLAY, GameScr.canAutoPlay ? 1 : 0, 0, null'),
    # ITEM_TIME -106: a = icon, b = seconds left
    after(C2, '                  ItemTime.getItemById(short2).initTime(short3, false);\n', 18, 'Cmd.ITEM_TIME, short2, short3, null'),
    after(C2, '               Char.vItemTime.addElement(itemtime);\n', 15, 'Cmd.ITEM_TIME, short2, short3, null'),
    # CHAT_VIP 93: obj = the text
    after(C2, '               GameScr.gI().chatVip(s2);\n', 15, 'Cmd.CHAT_VIP, 0, 0, s2'),

    # --- client UI (docs/design/client-ui.md 4.2) ---
    # [perf] hook.paint: GameCanvas.paint of a painted frame, from after the shouldPaint gate to its end
    ('GameCanvas.java',
     '      if (!ManagerHook.shouldPaint()) {\n         return;\n      }\n\n',
     '      if (!ManagerHook.shouldPaint()) {\n         return;\n      }\n\n' + ui_line(6, 'long hookPaintT0 = nro.hook.core.Perf.start();')),
    ('GameCanvas.java',
     '   }\n\n   public final void sizeChanged(int width, int height) {\n',
     ui_line(6, 'nro.hook.core.Perf.end("paint", hookPaintT0);') + '   }\n\n   public final void sizeChanged(int width, int height) {\n'),
    # the FPS counter leaves (0, 0) and shows only in the diagnostic mode (uidebug), bottom right (3.2.6)
    ('GameCanvas.java',
     '      mFont mfont = mFont.tahoma_7_green;\n      if (fps < 20) {\n         mfont = mFont.tahoma_7_red;\n'
     '      } else if (fps < 40) {\n         mfont = mFont.tahoma_7_yellow;\n      }\n\n'
     '      mfont.drawString(this.g, String.valueOf(fps), 0, 0, 0, mFont.tahoma_7);\n',
     ui_call(6, 'nro.hook.ui.Hud.paintDebug(this.g);')),
    # panel width by screen width, w / 3 within 176..260 (3.1.4)
    ('GameCanvas.java',
     '      Panel.WIDTH_PANEL = 176;\n      if (176 > w) {\n         Panel.WIDTH_PANEL = w;\n      }\n',
     ui_call(6, 'Panel.WIDTH_PANEL = nro.hook.ui.UiLayout.panelWidth(w);')),
    # the close button anchored at the panel's right edge, W - 20 (156 in a 176 panel, as stock)
    ('ui/Panel.java',
     '         this.left.x = 156;\n',
     ui_call(9, 'this.left.x = nro.hook.ui.UiLayout.closeX(this.position, this.X, this.W);')),
    # the mod's status block: read-only, top right in the safe area, text built at most twice a second (3.6)
    ('screen/GameScr.java',
     '            ModInfoOverlay.paintModInfo(g);\n',
     ui_call(12, 'nro.hook.ui.ModStrip.paint(g);')),
    # display-only waits cut (3.3.3, UiWaits); the server-pacing ones stay
    ('ui/Menu.java',
     '                  this.waitToPerform = 10;\n',
     ui_call(18, 'this.waitToPerform = nro.hook.ui.UiWaits.MENU_TAP;')),
    ('ui/ChatPopup.java',
     '   public static ChatPopup addChatPopup(String chat, int howLong, Npc npc) {\n      Res.outz("ADD POP");\n      Res.outz(Char.myCharz().npcFocus != null ? "!null" : "null");\n      performDelay = 10;\n',
     '   public static ChatPopup addChatPopup(String chat, int howLong, Npc npc) {\n      Res.outz("ADD POP");\n      Res.outz(Char.myCharz().npcFocus != null ? "!null" : "null");\n'
     + ui_call(6, 'performDelay = nro.hook.ui.UiWaits.CHAT_POPUP;')),
    ('ui/ChatPopup.java',
     '   public static ChatPopup addChatPopupWithIcon(String chat, int howLong, Npc npc, int idIcon) {\n      Res.outz("ADD POP");\n      Res.outz(Char.myCharz().npcFocus != null ? "!null" : "null");\n      performDelay = 10;\n',
     '   public static ChatPopup addChatPopupWithIcon(String chat, int howLong, Npc npc, int idIcon) {\n      Res.outz("ADD POP");\n      Res.outz(Char.myCharz().npcFocus != null ? "!null" : "null");\n'
     + ui_call(6, 'performDelay = nro.hook.ui.UiWaits.CHAT_POPUP;')),
    ('ui/Panel.java',
     '      InfoDlg.hide();\n      this.timeShow = 20;\n',
     '      InfoDlg.hide();\n' + ui_call(6, 'this.timeShow = nro.hook.ui.UiWaits.PANEL_LOCK;')),
    ('ui/Panel.java',
     '         this.cmvx = this.cmtoX - this.cmx << 2;\n',
     ui_call(9, 'this.cmvx = (this.cmtoX - this.cmx) * nro.hook.ui.UiWaits.SLIDE_GAIN;')),
    # Đổi khu sent at the tap with moveCamera's checks, not after the slide (3.3.2, UiZone)
    ('ui/Panel.java',
     '         Res.outz("FIRE ZONE");\n         this.isChangeZone = true;\n         GameCanvas.panel.hide();\n',
     '         Res.outz("FIRE ZONE");\n' + ui_call(9, 'nro.hook.ui.UiZone.fire(this);')),
    # "Đổi khu" first in Chức năng (3.3.1, UiMenus): the list shown moves, the tap maps back to the stock row
    ('ui/Panel.java',
     '      SoundMn.getSoundOption();\n      this.currentListLength = strTool.length;\n',
     '      SoundMn.getSoundOption();\n' + ui_line(6, 'strTool = nro.hook.ui.UiMenus.zoneFirst(strTool, mResources.changeZone);')
     + '      this.currentListLength = strTool.length;\n'),
    ('ui/Panel.java',
     '         } else if (!Char.myCharz().havePet) {\n            switch (this.selected) {\n',
     '         } else if (!Char.myCharz().havePet) {\n' + ui_call(12, 'switch (nro.hook.ui.UiMenus.toolCase(this.selected)) {')),
    ('ui/Panel.java',
     '         } else {\n            switch (this.selected) {\n               case 0:\n                  this.openRadar();\n',
     '         } else {\n' + ui_call(12, 'switch (nro.hook.ui.UiMenus.toolCase(this.selected)) {')
     + '               case 0:\n                  this.openRadar();\n'),
    # double tap on a bag cell uses the item (3.3.2, UiBag): the panel's tap is noted before its wait starts, the item
    # menu picks Dùng as it opens after a second tap (UiBag.opened, in game.patch: its line is the bag grid's),
    # or a second tap on the cell runs Dùng instead of closing the menu
    ('ui/Panel.java',
     '               this.checkOptionSelect();\n               this.pointerDownTime = 0;\n               this.waitToPerform = 10;\n',
     '               this.checkOptionSelect();\n               this.pointerDownTime = 0;\n' + ui_line(15, 'nro.hook.ui.UiBag.tap(this);')
     + '               this.waitToPerform = 10;\n'),
    ('ui/Menu.java',
     '         if (!this.disableClose\n            && GameCanvas.isPointerJustRelease\n',
     ui_call(9, 'if (!nro.hook.ui.UiBag.secondTap(this) && !this.disableClose') + '            && GameCanvas.isPointerJustRelease\n'),
    # the new HUD (3.2, Hud; hud = Mới): the top bar in place of the stock frame of paintInfoBar's own branch (VS and
    # Phụ bản keep theirs), the buffs it moves out of the stock row, the cooldown ring over the stock skill slots;
    # the slot's flag handling (paintCanNotUseSkill) runs as before, only the stock wipe stands back
    ('screen/GameScr.java',
     '         } else {\n            this.paintImageBar(g, true, Char.myCharz());\n',
     ui_call(9, '} else if (!nro.hook.ui.Hud.paintTopBar(g)) {') + '            this.paintImageBar(g, true, Char.myCharz());\n'),
    ('screen/GameScr.java',
     '            for (int j9 = 0; j9 < Char.vItemTime.size(); j9++) {\n',
     ui_call(12, 'for (int j9 = 0; !nro.hook.ui.Hud.ownsBuffs() && j9 < Char.vItemTime.size(); j9++) {')),
    ('screen/GameScr.java',
     '                  if ((l1 = System.currentTimeMillis() - skill.lastTimeUseThisSkill) < skill.coolDown) {\n'
     '                     g.setColor(2721889);\n',
     '                  if ((l1 = System.currentTimeMillis() - skill.lastTimeUseThisSkill) < skill.coolDown) {\n'
     + ui_line(21, 'if (!nro.hook.ui.Hud.on()) {') + '                     g.setColor(2721889);\n'),
    ('screen/GameScr.java',
     '                     mFont.tahoma_7_yellow.drawString(g, skill.strTimeRemain(skill.coolDown - l1), k1, j1 + 1, 2, mFont.tahoma_7);\n',
     '                     mFont.tahoma_7_yellow.drawString(g, skill.strTimeRemain(skill.coolDown - l1), k1, j1 + 1, 2, mFont.tahoma_7);\n'
     + ui_line(21, '}')),
    ('screen/GameScr.java',
     '                  if (l == this.selectedIndexSkill && GameCanvas.gameTick % 10 > 5 || l == this.touchedSkillIndex) {\n',
     ui_line(18, 'nro.hook.ui.Hud.paintSkill(g, skill, k1, j1);')
     + '                  if (l == this.selectedIndexSkill && GameCanvas.gameTick % 10 > 5 || l == this.touchedSkillIndex) {\n'),
    # drag a learned skill from the Kỹ năng tab onto a skill bar slot (3.3.1, UiSkillDrag): the drop runs the stock
    # slot command (11120 / 11121, one changeOnKeyScr); while it holds the pointer the list neither scrolls nor taps
    ('ui/Panel.java',
     '                        if (this.currentTabIndex == 1) {\n                           this.updateKeyInventory();\n                        }\n\n'
     '                        if (this.currentTabIndex == 2) {\n                           this.updateKeyScrollView();\n',
     '                        if (this.currentTabIndex == 1) {\n                           this.updateKeyInventory();\n                        }\n\n'
     + ui_call(24, 'if (this.currentTabIndex == 2 && !nro.hook.ui.UiSkillDrag.update(this)) {')
     + '                           this.updateKeyScrollView();\n'),
    ('GameCanvas.java',
     '         if (panel2 != null && panel2.chatTField != null && panel2.chatTField.isShow) {\n'
     '            panel2.chatTField.paint(this.g);\n         }\n      }\n',
     '         if (panel2 != null && panel2.chatTField != null && panel2.chatTField.isShow) {\n'
     '            panel2.chatTField.paint(this.g);\n         }\n      }\n' + ui_line(6, 'nro.hook.ui.UiSkillDrag.paint(this.g);')),
    # the menu as a vertical list with the new HUD (3.3.2, UiMenuV): the geometry after the stock one, the rows drawn
    # and touched on the vertical axis; each call leaves a horizontal menu to the stock code
    ('ui/Menu.java',
     '            this.w = items.size() * this.menuW - 1;\n            if (this.w > GameCanvas.w - 2) {\n'
     '               this.w = GameCanvas.w - 2;\n            }\n',
     '            this.w = items.size() * this.menuW - 1;\n            if (this.w > GameCanvas.w - 2) {\n'
     '               this.w = GameCanvas.w - 2;\n            }\n' + ui_line(12, 'nro.hook.ui.UiMenuV.layout(this);')),
    ('ui/Menu.java',
     '      while (this.menuY + this.menuH > GameCanvas.h) {\n         this.menuY -= 2;\n      }\n',
     '      while (this.menuY + this.menuH > GameCanvas.h) {\n         this.menuY -= 2;\n      }\n'
     + ui_line(6, 'nro.hook.ui.UiMenuV.fit(this);')),
    ('ui/Menu.java',
     '   public final void paintMenu(mGraphics g) {\n',
     '   public final void paintMenu(mGraphics g) {\n' + ui_line(6, 'if (nro.hook.ui.UiMenuV.paint(this, g)) {')
     + ui_line(9, 'return;') + ui_line(6, '}')),
    ('ui/Menu.java',
     '   public final void updateMenuKey() {\n',
     '   public final void updateMenuKey() {\n' + ui_line(6, 'if (nro.hook.ui.UiMenuV.updateKey(this)) {')
     + ui_line(9, 'return;') + ui_line(6, '}')),
    # the selected row's detail in a column right of the panel with the new HUD (3.3.1, UiDetail): position only
    ('ui/Panel.java',
     '      popup.cy = GameCanvas.menu.menuY - popup.ch;\n',
     ui_call(6, 'popup.cy = nro.hook.ui.UiDetail.top(this, popup, GameCanvas.menu.menuY - popup.ch);')),
    # an NPC's text above the vertical menu stays on the screen: the menu drops rows first (UiMenuV.popupTop)
    ('ui/ChatPopup.java',
     '         this.cy = GameCanvas.menu.menuY - this.ch;\n',
     ui_call(9, 'this.cy = nro.hook.ui.UiMenuV.popupTop(GameCanvas.menu, this.ch);')),
]

for name, old, new in PATCHES:
    path = NRO / name
    s = path.read_text(encoding='utf-8')
    if new in s:
        print(f'{name}: already patched')
        continue
    if s.count(old) != 1:
        sys.exit(f'{name}: expected the original code exactly once, found {s.count(old)}')
    path.write_text(s.replace(old, new), encoding='utf-8')
    print(f'{name}: patched')
