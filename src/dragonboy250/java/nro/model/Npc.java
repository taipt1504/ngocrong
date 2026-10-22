package nro.model;

import nro.GameCanvas;
import nro.effect.EffecMn;
import nro.effect.Effect;
import nro.gfx.Part;
import nro.gfx.SmallImage;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.screen.GameScr;
import nro.ui.ChatPopup;
import nro.util.NinjaUtil;
import nro.util.Res;

public class Npc extends Char {
   public static NpcTemplate[] npcTemplates;
   public static int tMabuEff;
   public static boolean mabuEff;
   public NpcTemplate template;
   public int duaHauIndex;
   public long last;
   public int[] duahau;
   public boolean isHideNpc;
   public int idItem;
   public int dyEff;
   public int seconds;
   public long cur;

   public Npc(int npcId, int status, int x, int y, int templateId, int avatarId) {
      super.isShadown = true;
      super.avatar = avatarId;
      Res.outz("npc avatar= " + super.avatar);
      super.cx = x;
      super.cy = y;
      super.xSd = x;
      super.ySd = y;
      super.statusMe = status;
      if (npcId != -1) {
         this.template = npcTemplates[templateId];
      }

      if (templateId == 23 || templateId == 42) {
         super.ch = 45;
      }

      if (templateId == 51) {
         super.isShadown = false;
         this.duaHauIndex = status;
         Res.outz("duaHau = " + status);
      }

      if (this.template != null) {
         if (this.template.name == null) {
            this.template.name = "";
         }

         this.template.name = Res.changeString(this.template.name);
      }
   }

   public void paint(mGraphics g) {
      if (!Char.isLoadingMap && !this.isHideNpc && this.isPaint() && super.statusMe != 15) {
         if (super.cTypePk != 0) {
            super.paint(g);
         } else if (this.template != null) {
            if (this.template.npcTemplateId != 4 && this.template.npcTemplateId != 51 && this.template.npcTemplateId != 50) {
               g.drawImage(TileMap.bong, super.cx, super.cy, 3);
            }

            if (this.template.npcTemplateId == 3) {
               SmallImage.drawSmallImage(g, 265, super.cx, super.cy, 0, 33);
               if (Char.myCharz().npcFocus != null && Char.myCharz().npcFocus.equals(this) && ChatPopup.currChatPopup == null) {
                  g.drawRegion(Mob.imgHP, 0, 0, 9, 6, 0, super.cx, super.cy - super.ch + 4, 33);
               }

               this.dyEff = 60;
            } else if (this.template.npcTemplateId != 4) {
               if (this.template.npcTemplateId != 50 && this.template.npcTemplateId != 51) {
                  if (this.template.npcTemplateId == 6) {
                     SmallImage.drawSmallImage(g, 545, super.cx, super.cy + 5, 0, 33);
                     if (Char.myCharz().npcFocus != null && Char.myCharz().npcFocus.equals(this) && ChatPopup.currChatPopup == null) {
                        g.drawRegion(Mob.imgHP, 0, 0, 9, 6, 0, super.cx, super.cy - super.ch - 9, 33);
                     }

                     mFont.tahoma_7b_white.drawString(g, String.valueOf(TileMap.zoneID), super.cx, super.cy - super.ch + 19 - mFont.tahoma_7.getWidth(), 2);
                  } else {
                     int l = this.template.headId;
                     int j = this.template.legId;
                     int k = this.template.bodyId;
                     Part part = GameScr.parts[l];
                     Part part1 = GameScr.parts[j];
                     Part part2 = GameScr.parts[k];
                     if (super.cdir == 1) {
                        SmallImage.drawSmallImage(
                           g,
                           part.pi[Char.CharInfo[super.cf][0][0]].id,
                           super.cx + Char.CharInfo[super.cf][0][1] + part.pi[Char.CharInfo[super.cf][0][0]].dx,
                           super.cy - Char.CharInfo[super.cf][0][2] + part.pi[Char.CharInfo[super.cf][0][0]].dy,
                           0,
                           0
                        );
                        SmallImage.drawSmallImage(
                           g,
                           part1.pi[Char.CharInfo[super.cf][1][0]].id,
                           super.cx + Char.CharInfo[super.cf][1][1] + part1.pi[Char.CharInfo[super.cf][1][0]].dx,
                           super.cy - Char.CharInfo[super.cf][1][2] + part1.pi[Char.CharInfo[super.cf][1][0]].dy,
                           0,
                           0
                        );
                        SmallImage.drawSmallImage(
                           g,
                           part2.pi[Char.CharInfo[super.cf][2][0]].id,
                           super.cx + Char.CharInfo[super.cf][2][1] + part2.pi[Char.CharInfo[super.cf][2][0]].dx,
                           super.cy - Char.CharInfo[super.cf][2][2] + part2.pi[Char.CharInfo[super.cf][2][0]].dy,
                           0,
                           0
                        );
                     } else {
                        SmallImage.drawSmallImage(
                           g,
                           part.pi[Char.CharInfo[super.cf][0][0]].id,
                           super.cx - Char.CharInfo[super.cf][0][1] - part.pi[Char.CharInfo[super.cf][0][0]].dx,
                           super.cy - Char.CharInfo[super.cf][0][2] + part.pi[Char.CharInfo[super.cf][0][0]].dy,
                           2,
                           24
                        );
                        SmallImage.drawSmallImage(
                           g,
                           part1.pi[Char.CharInfo[super.cf][1][0]].id,
                           super.cx - Char.CharInfo[super.cf][1][1] - part1.pi[Char.CharInfo[super.cf][1][0]].dx,
                           super.cy - Char.CharInfo[super.cf][1][2] + part1.pi[Char.CharInfo[super.cf][1][0]].dy,
                           2,
                           24
                        );
                        SmallImage.drawSmallImage(
                           g,
                           part2.pi[Char.CharInfo[super.cf][2][0]].id,
                           super.cx - Char.CharInfo[super.cf][2][1] - part2.pi[Char.CharInfo[super.cf][2][0]].dx,
                           super.cy - Char.CharInfo[super.cf][2][2] + part2.pi[Char.CharInfo[super.cf][2][0]].dy,
                           2,
                           24
                        );
                     }

                     if (TileMap.mapID != 51) {
                        byte b0 = 15;
                        if (this.template.npcTemplateId == 47) {
                           b0 = 47;
                        }

                        if (Char.myCharz().npcFocus != null && Char.myCharz().npcFocus.equals(this) && ChatPopup.currChatPopup == null) {
                           byte b1 = 0;
                           byte b2 = 0;
                           if (Char.myCharz().npcFocus.template.npcTemplateId == 28 || Char.myCharz().npcFocus.template.npcTemplateId == 41) {
                              b1 = 3;
                              b2 = -12;
                           }

                           g.drawRegion(Mob.imgHP, 0, 0, 9, 6, 0, super.cx + b1, super.cy - super.ch - (b0 - 8) + b2, 33);
                        }
                     }

                     this.dyEff = 65;
                  }
               } else if (this.duahau != null) {
                  if (this.template.npcTemplateId == 50 && mabuEff) {
                     tMabuEff++;
                     if (GameCanvas.gameTick % 3 == 0) {
                        EffecMn.addEff(new Effect(19, super.cx + Res.random(-50, 50), super.cy, 2, 1, -1));
                     }

                     if (GameCanvas.gameTick % 15 == 0) {
                        EffecMn.addEff(new Effect(18, super.cx + Res.random(-5, 5), super.cy + Res.random(-90, 0), 2, 1, -1));
                     }

                     if (tMabuEff == 100) {
                        GameScr.gI().activeSuperPower(super.cx, super.cy);
                     }

                     if (tMabuEff == 110) {
                        mabuEff = false;
                        this.template.npcTemplateId = 4;
                     }
                  }

                  int i = 0;
                  if (SmallImage.imgNew[this.duahau[this.duaHauIndex]] != null && SmallImage.imgNew[this.duahau[this.duaHauIndex]].img != null) {
                     i = mGraphics.getImageHeight(SmallImage.imgNew[this.duahau[this.duaHauIndex]].img);
                  }

                  SmallImage.drawSmallImage(g, this.duahau[this.duaHauIndex], super.cx + Res.random(-1, 1), super.cy, 0, 33);
                  if (Char.myCharz().npcFocus != null && Char.myCharz().npcFocus.equals(this)) {
                     if (ChatPopup.currChatPopup == null) {
                        g.drawRegion(Mob.imgHP, 0, 0, 9, 6, 0, super.cx, super.cy - super.ch - 9 + 16 - i, 33);
                     }

                     mFont.tahoma_7b_white
                        .drawString(
                           g,
                           NinjaUtil.getTime(this.seconds),
                           super.cx,
                           super.cy - super.ch - 16 - mFont.tahoma_7.getWidth() - 20 - i + 16,
                           2,
                           mFont.tahoma_7b_dark
                        );
                  } else {
                     mFont.tahoma_7b_white
                        .drawString(
                           g,
                           NinjaUtil.getTime(this.seconds),
                           super.cx,
                           super.cy - super.ch - 8 - mFont.tahoma_7.getWidth() - 20 - i + 16,
                           2,
                           mFont.tahoma_7b_dark
                        );
                  }
               }
            }

            if (super.indexEffTask >= 0 && super.effTask != null && super.cTypePk == 0) {
               SmallImage.drawSmallImage(
                  g,
                  super.effTask.arrEfInfo[super.indexEffTask].idImg,
                  super.cx + super.effTask.arrEfInfo[super.indexEffTask].dx,
                  super.cy + super.effTask.arrEfInfo[super.indexEffTask].dy - this.dyEff,
                  0,
                  3
               );
               if (GameCanvas.gameTick % 2 == 0) {
                  super.indexEffTask++;
                  if (super.indexEffTask >= super.effTask.arrEfInfo.length) {
                     super.indexEffTask = 0;
                  }
               }
            }
         }
      }
   }

   public final void paintOverlay(mGraphics g) {
      if (!Char.isLoadingMap && !this.isHideNpc && this.isPaint() && super.statusMe != 15 && this.template != null) {
         if (this.template.npcTemplateId == 3) {
            if (Char.myCharz().npcFocus != null && Char.myCharz().npcFocus.equals(this)) {
               mFont.tahoma_7_yellow.drawString(g, this.template.name, super.cx, super.cy - super.ch - mFont.tahoma_7.getWidth() - 5, 2, mFont.tahoma_7_grey);
            } else {
               mFont.tahoma_7_yellow.drawString(g, this.template.name, super.cx, super.cy - super.ch - 3 - mFont.tahoma_7.getWidth(), 2, mFont.tahoma_7_grey);
            }

            this.dyEff = 60;
         } else if (this.template.npcTemplateId != 4) {
            if (this.template.npcTemplateId != 50 && this.template.npcTemplateId != 51) {
               if (this.template.npcTemplateId == 6) {
                  if (Char.myCharz().npcFocus != null && Char.myCharz().npcFocus.equals(this)) {
                     mFont.tahoma_7_yellow
                        .drawString(g, this.template.name, super.cx, super.cy - super.ch - mFont.tahoma_7.getWidth() - 16, 2, mFont.tahoma_7_grey);
                     return;
                  }

                  mFont.tahoma_7_yellow
                     .drawString(g, this.template.name, super.cx, super.cy - super.ch - 8 - mFont.tahoma_7.getWidth(), 2, mFont.tahoma_7_grey);
                  return;
               }

               if (TileMap.mapID != 51) {
                  byte b2 = 15;
                  if (this.template.npcTemplateId == 47) {
                     b2 = 47;
                  }

                  if (Char.myCharz().npcFocus != null && Char.myCharz().npcFocus.equals(this)) {
                     if (TileMap.mapID != 113) {
                        byte b3 = 0;
                        byte b4 = 0;
                        if (Char.myCharz().npcFocus.template.npcTemplateId == 28 || Char.myCharz().npcFocus.template.npcTemplateId == 41) {
                           b3 = 3;
                           b4 = -12;
                        }

                        mFont.tahoma_7_yellow
                           .drawString(g, this.template.name, super.cx + b3, super.cy - super.ch - mFont.tahoma_7.getWidth() - b2 + b4, 2, mFont.tahoma_7_grey);
                     }
                  } else {
                     b2 = 8;
                     if (this.template.npcTemplateId == 47) {
                        b2 = 40;
                     }

                     if (TileMap.mapID != 113) {
                        byte b0 = 0;
                        byte b1 = 0;
                        if (this.template.npcTemplateId == 28 || this.template.npcTemplateId == 41) {
                           b0 = 3;
                           b1 = -12;
                        }

                        mFont.tahoma_7_yellow
                           .drawString(g, this.template.name, super.cx + b0, super.cy - super.ch - b2 - mFont.tahoma_7.getWidth() + b1, 2, mFont.tahoma_7_grey);
                     }
                  }
               }

               this.dyEff = 65;
            } else if (this.duahau != null) {
               int i = 0;
               if (SmallImage.imgNew[this.duahau[this.duaHauIndex]] != null && SmallImage.imgNew[this.duahau[this.duaHauIndex]].img != null) {
                  i = mGraphics.getImageHeight(SmallImage.imgNew[this.duahau[this.duaHauIndex]].img);
               }

               if (Char.myCharz().npcFocus != null && Char.myCharz().npcFocus.equals(this)) {
                  mFont.tahoma_7_yellow
                     .drawString(g, this.template.name, super.cx, super.cy - super.ch - mFont.tahoma_7.getWidth() - i, 2, mFont.tahoma_7_grey);
                  return;
               }

               mFont.tahoma_7_yellow
                  .drawString(g, this.template.name, super.cx, super.cy - super.ch - 8 - mFont.tahoma_7.getWidth() - i + 16, 2, mFont.tahoma_7_grey);
               return;
            }
         }
      }
   }

   public static void clearEffTask() {
      for (int i = 0; i < GameScr.vNpc.size(); i++) {
         Npc npc;
         (npc = (Npc)GameScr.vNpc.elementAt(i)).effTask = null;
         npc.indexEffTask = -1;
      }
   }

   public void update() {
      if (this.template.npcTemplateId == 51) {
         this.cur = System.currentTimeMillis();
         if (this.cur - this.last >= 1000L) {
            this.seconds--;
            this.last = this.cur;
            if (this.seconds < 0) {
               this.seconds = 0;
            }
         }
      }

      if (super.isShadown) {
         this.createShadow();
      }

      label68:
      if (super.effTask == null) {
         byte[] abyte = new byte[]{-1, 9, 9, 10, 10, 11, 11};
         if (Char.myCharz().ctaskId < 9
            || Char.myCharz().ctaskId > 10
            || Char.myCharz().nClass.classId <= 0
            || abyte[Char.myCharz().nClass.classId] != this.template.npcTemplateId) {
            GameScr.gI();
            byte b0 = GameScr.getTaskNpcId();
            if (Char.myCharz().taskMaint != null || b0 != this.template.npcTemplateId) {
               if (Char.myCharz().taskMaint == null || b0 != this.template.npcTemplateId) {
                  break label68;
               }

               int i = Char.myCharz().taskMaint.index + 1;
               int j = Char.myCharz().taskMaint.subNames.length;
               super.effTask = GameScr.efs[98];
            }
         } else if (Char.myCharz().taskMaint == null) {
            super.effTask = GameScr.efs[57];
         } else {
            if (Char.myCharz().taskMaint == null || Char.myCharz().taskMaint.index + 1 != Char.myCharz().taskMaint.subNames.length) {
               break label68;
            }

            super.effTask = GameScr.efs[62];
         }

         super.indexEffTask = 0;
      }

      super.update();
      if (TileMap.mapID == 51) {
         if (super.cx > Char.myCharz().cx) {
            super.cdir = -1;
         } else {
            super.cdir = 1;
         }

         if (this.template.npcTemplateId % 2 == 0) {
            if (super.cf == 1) {
               super.cf = 0;
               return;
            }

            super.cf = 1;
         }
      }
   }

   static {
      int[] aint = new int[]{1, -1, 1, -1};
      aint = new int[]{1, -1, -1, 1};
   }

   public final void setStatus(byte s, int sc) {
      this.duaHauIndex = s;
      this.last = this.cur = System.currentTimeMillis();
      this.seconds = sc;
      Res.outz("in ra second= " + this.seconds);
   }

   public final void hide() {
      super.statusMe = 15;
      Char.chatPopup = null;
   }
}
