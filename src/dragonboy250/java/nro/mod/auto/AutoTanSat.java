package nro.mod.auto;

import java.util.Vector;
import nro.GameCanvas;
import nro.map.MovePoint;
import nro.mod.TaiptMod;
import nro.mod.xmap.AutoMove;
import nro.model.Char;
import nro.model.Mob;
import nro.model.Skill;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.MyVector;
import nro.util.NinjaUtil;
import nro.util.Res;
import nro.util.Rms;

public class AutoTanSat {
   public static final int UNUSED_CONST_3 = 3;
   public static Vector pendingSkillIds = new Vector();
   public static boolean skillsLoaded = false;
   public static int lastSkillTemplateId = -1;
   public static int lastSkillIndex = -1;
   public static int stuckMobId = -1;
   public static long unusedTime1 = 0L;
   public static int unusedStuckCount = 0;
   public static long stuckCheckTime = 0L;
   public static long unusedTime2 = 0L;
   public static long stuckMobHp = 0L;
   public static int stuckZoneIndex = 0;
   public static Vector autoSkills = new Vector();
   public static MyVector listMobId = new MyVector("mobID");
   public static MyVector listMobName = new MyVector("mobNAME");
   public static int emptyZoneIndex = 0;
   public static long lastNoMobTime = System.currentTimeMillis();
   public static long unusedTime3;
   public static long skillSwitchTime;
   public static long nextActionTime;
   public static boolean isEnabled;

   public static Mob findNearestMobSimple() {
      Mob mob = null;
      int i = 9999;

      for (int j = 0; j < GameScr.vMob.size(); j++) {
         Mob mob1 = (Mob)GameScr.vMob.elementAt(j);
         if (mob1.status != 0
            && mob1.status != 1
            && mob1.hp > 0L
            && !mob1.isMobMe
            && (
               TaiptMod.tanSatMode == 0 && !mob1.checkIsBoss()
                  || TaiptMod.tanSatMode == 1 && mob1.checkIsBoss()
                  || TaiptMod.tanSatMode == 2 && !mob1.checkIsBoss() && listMobId.contains(new Integer(mob1.mobId))
                  || TaiptMod.tanSatMode == 3 && listMobName.contains(mob1.getTemplate().name)
                  || TaiptMod.tanSatMode == 4
            )) {
            int k = Res.distance(mob1.xFirst, mob1.yFirst, Char.myCharz().cx, Char.myCharz().cy);
            if (i > k) {
               i = k;
               mob = mob1;
            }
         }
      }

      return mob;
   }

   public static void changeZoneFromList(String zoneList, boolean isEmptyZone) {
      try {
         String[] astring = NinjaUtil.split(zoneList, ";");
         if (astring == null || astring.length == 0) {
            GameScr.info1.addInfo("Danh sách khu trống!", 0);
            return;
         }

         Vector vector = new Vector();
         boolean flag = false;

         for (int i = 0; i < astring.length; i++) {
            String s = astring[i].trim();
            if (s.equals("-1")) {
               flag = true;
            } else if (s.length() > 0) {
               vector.addElement(s);
            }
         }

         int j = -1;
         if (vector.size() > 0) {
            int k = isEmptyZone ? emptyZoneIndex : stuckZoneIndex;
            if (k >= vector.size()) {
               k = 0;
            }

            j = Integer.parseInt((String)vector.elementAt(k));
            if (++k >= vector.size()) {
               k = 0;
            }

            if (isEmptyZone) {
               emptyZoneIndex = k;
            } else {
               stuckZoneIndex = k;
            }
         } else if (flag) {
            j = Res.random(0, GameScr.gI().zones.length);
         }

         if (j != -1) {
            AutoJoinZone.isActive = false;
            AutoJoinZone.toggle(j);
         }

         unusedStuckCount = 0;
         stuckCheckTime = System.currentTimeMillis();
         nextActionTime = System.currentTimeMillis() + 2500L;
      } catch (Exception exception) {
         GameScr.info1.addInfo("Lỗi định dạng khu!", 0);
         if (isEmptyZone) {
            emptyZoneIndex = 0;
         } else {
            stuckZoneIndex = 0;
         }
      }
   }

   public static int distanceToChar(Char target) {
      return (int)Math.sqrt(
         (Char.myCharz().cx - target.cx) * (Char.myCharz().cx - target.cx) + (Char.myCharz().cy - target.cy) * (Char.myCharz().cy - target.cy)
      );
   }

   public static int distanceToMob(Mob mob) {
      return (int)Math.sqrt(
         (Char.myCharz().cx - mob.xFirst) * (Char.myCharz().cx - mob.xFirst) + (Char.myCharz().cy - mob.yFirst) * (Char.myCharz().cy - mob.yFirst)
      );
   }

   public static Mob findNearestMob() {
      Mob mob = null;
      int i = 9999;

      for (int j = 0; j < GameScr.vMob.size(); j++) {
         Mob mob1 = (Mob)GameScr.vMob.elementAt(j);
         if (mob1.status != 0 && mob1.status != 1 && mob1.hp > 0L && !mob1.isMobMe) {
            boolean flag = false;
            if (TaiptMod.tanSatRange != -1) {
               if (Res.distance(mob1.xFirst, mob1.yFirst, TaiptMod.tanSatCenterX, TaiptMod.tanSatCenterY) <= TaiptMod.tanSatRange) {
                  flag = true;
               }
            } else {
               boolean flag1 = mob1.checkIsBoss();
               switch (TaiptMod.tanSatMode) {
                  case 0:
                     if (!flag1) {
                        flag = true;
                     }
                     break;
                  case 1:
                     if (flag1) {
                        flag = true;
                     }
                     break;
                  case 2:
                     if (listMobId.contains(new Integer(mob1.mobId)) && (!flag1 || TaiptMod.avoidSuperMobMode != 0)) {
                        flag = true;
                     }
                     break;
                  case 3:
                     if (listMobName.contains(mob1.getTemplate().name) && (!flag1 || TaiptMod.avoidSuperMobMode != 0)) {
                        flag = true;
                     }
                     break;
                  case 4:
                     String s = TaiptMod.mobHpRange;
                     if (s != null) {
                        int k = s.indexOf(45);
                        if (k != -1) {
                           String s1 = s.substring(0, k).trim();
                           String s2 = s.substring(k + 1).trim();
                           if (s2.indexOf(45) == -1 && s1.length() > 0 && s2.length() > 0) {
                              try {
                                 long l = Long.parseLong(s1);
                                 long i1 = Long.parseLong(s2);
                                 if (mob1.hp >= l && mob1.hp <= i1 && (!flag1 || TaiptMod.avoidSuperMobMode != 0)) {
                                    flag = true;
                                 }
                              } catch (NumberFormatException numberformatexception) {
                              }
                           }
                        }
                     }
                     break;
                  case 5:
                     flag = true;
               }
            }

            if (flag) {
               int j1 = distanceToMob(mob1);
               if (i > j1) {
                  i = j1;
                  mob = mob1;
               }
            }
         }
      }

      return mob;
   }

   public static void toggleAutoSkill(int skillIndex) {
      if (pendingSkillIds.size() > 0 && Char.myCharz().vSkill.size() <= 0) {
         GameScr.info1.addInfo("Đang tải dữ liệu skill, vui lòng đợi...", 0);
      } else {
         applyPendingSkills();
         Skill[] askill = GameCanvas.isTouch ? GameScr.onScreenSkill : GameScr.keySkill;
         Skill skill = askill[skillIndex];
         int i = -1;

         for (int j = 0; j < autoSkills.size(); j++) {
            Skill skill1 = (Skill)autoSkills.elementAt(j);
            if (skill1 != null && skill1.template.id == skill.template.id) {
               i = j;
               break;
            }
         }

         if (i != -1) {
            autoSkills.setElementAt(null, i);
            GameScr.info1.addInfo("Đã xóa " + skill.template.name + " khỏi danh sách auto skill", 0);
            saveAutoSkills();
         } else {
            int k = -1;

            for (int l = 0; l < autoSkills.size(); l++) {
               if (autoSkills.elementAt(l) == null) {
                  k = l;
                  break;
               }
            }

            if (k != -1) {
               autoSkills.setElementAt(skill, k);
               GameScr.info1.addInfo("Đã thêm " + skill.template.name + " vào danh sách auto skill (Slot " + (k + 1) + ")", 0);
            } else {
               if (autoSkills.size() >= 10) {
                  GameScr.info1.addInfo("Danh sách auto skill đã đầy 10 slot!", 0);
                  return;
               }

               autoSkills.addElement(skill);
               GameScr.info1.addInfo("Đã thêm " + skill.template.name + " vào danh sách auto skill (Slot " + autoSkills.size() + ")", 0);
            }

            saveAutoSkills();
         }
      }
   }

   public static void applyPendingSkills() {
      if (pendingSkillIds.size() > 0 && Char.myCharz().vSkill.size() > 0) {
         autoSkills.removeAllElements();

         for (int i = 0; i < pendingSkillIds.size(); i++) {
            int j = (Integer)pendingSkillIds.elementAt(i);
            if (j == -1) {
               autoSkills.addElement(null);
            } else {
               Skill skill = AutoSkillExecutor.getSkillByTemplateId(j);
               autoSkills.addElement(skill);
            }
         }

         pendingSkillIds.removeAllElements();
      }
   }

   public static void update() {
      try {
         applyPendingSkills();
         boolean flag = false;

         for (int i = 0; i < autoSkills.size(); i++) {
            if (autoSkills.elementAt(i) != null) {
               flag = true;
               break;
            }
         }

         if (!flag) {
            isEnabled = false;
            GameScr.info1.addInfo("Chưa có skill trong danh sách Tàn Sát", 0);
            return;
         }

         if (AutoSkillExecutor.isDelayRunning()
            || Char.myCharz().isStandAndCharge
            || AutoPick.isPicking
            || GameScr.isAutoPlaySuspended
            || Char.myCharz().statusMe == 14
            || Char.myCharz().cHP <= 0L
            || Char.myCharz().isCharge
            || Char.myCharz().isFlyAndCharge
            || Char.myCharz().isUseChargeSkill()
            || Char.myCharz().statusMe == 2
            || Char.myCharz().statusMe == 10
            || Char.myCharz().statusMe == 4) {
            return;
         }

         if (TaiptMod.changeZoneLagMode == 0) {
            Mob mob = Char.myCharz().mobFocus;
            if (mob != null) {
               if (mob.mobId == stuckMobId && mob.hp >= stuckMobHp) {
                  if (System.currentTimeMillis() - stuckCheckTime > 5000L) {
                     changeZoneFromList(TaiptMod.lagZoneList, false);
                     stuckMobId = -1;
                     return;
                  }
               } else {
                  stuckMobId = mob.mobId;
                  stuckMobHp = mob.hp;
                  stuckCheckTime = System.currentTimeMillis();
               }
            } else {
               stuckCheckTime = System.currentTimeMillis();
               stuckMobId = -1;
            }
         }

         if (System.currentTimeMillis() < nextActionTime) {
            return;
         }

         Mob mob1 = findNearestMob();
         if (mob1 == null) {
            Char.myCharz().mobFocus = null;
            if (AutoJoinZone.isActive) {
               return;
            }

            if (TaiptMod.changeZoneNoMobMode == 0 && System.currentTimeMillis() - lastNoMobTime > 1000L) {
               changeZoneFromList(TaiptMod.noMobZoneList, true);
               lastNoMobTime = System.currentTimeMillis();
            }

            return;
         }

         lastNoMobTime = System.currentTimeMillis();
         Char.myCharz().mobFocus = mob1;
         int j = mob1.xFirst;
         int k = mob1.yFirst;
         int l = TaiptMod.findGroundY(j);
         if (TaiptMod.tanSatMoveType == 2) {
            AutoMove.moveToMob(mob1);
            nextActionTime = System.currentTimeMillis() + 200L;
         } else if (mob1.getTemplate().type == 4) {
            int i1 = Math.abs(Char.myCharz().cx - j);
            int j1 = Math.abs(Char.myCharz().cy - k);
            if (i1 > 48) {
               if (TaiptMod.tanSatMoveType == 0) {
                  Char.myCharz().currentMovePoint = new MovePoint(j, l);
               } else if (TaiptMod.tanSatMoveType == 1) {
                  TaiptMod.teleportTo(j, l);
                  nextActionTime = System.currentTimeMillis() + 200L;
               }

               return;
            }

            if (j1 > 40) {
               TaiptMod.teleportTo(j, k);
               Char.myCharz().statusMe = 1;
               nextActionTime = System.currentTimeMillis() + 200L;
               return;
            }
         } else if (TaiptMod.tanSatMoveType == 0) {
            Char.myCharz().currentMovePoint = new MovePoint(j, k);
         } else if (TaiptMod.tanSatMoveType == 1) {
            TaiptMod.teleportTo(j, l);
            nextActionTime = System.currentTimeMillis() + 200L;
         }

         Skill skill2 = null;
         Skill[] askill = GameCanvas.isTouch ? GameScr.onScreenSkill : GameScr.keySkill;
         if (autoSkills.isEmpty() && pendingSkillIds.isEmpty() && skillsLoaded) {
            for (int k1 = 0; k1 < 10; k1++) {
               autoSkills.addElement(null);
            }

            autoSkills.setElementAt(askill[0], 0);
         }

         int k2 = autoSkills.size();

         for (int l1 = 0; l1 < k2; l1++) {
            int i2 = (lastSkillIndex + 1 + l1) % k2;
            Skill skill = (Skill)autoSkills.elementAt(i2);
            if (skill != null) {
               Skill skill1 = null;

               for (int j2 = 0; j2 < askill.length; j2++) {
                  if (askill[j2] != null && askill[j2].template.id == skill.template.id) {
                     skill1 = askill[j2];
                     break;
                  }
               }

               if (skill1 != null && System.currentTimeMillis() - skill1.lastTimeUseThisSkill >= skill1.coolDown + 65) {
                  long l2;
                  if (skill1.template.manaUseType == 2) {
                     l2 = 1L;
                  } else if (skill1.template.manaUseType != 1) {
                     l2 = skill1.manaUse;
                  } else {
                     l2 = skill1.manaUse * Char.myCharz().cMPFull / 100L;
                  }

                  if (Char.myCharz().cMP >= l2
                     && (lastSkillTemplateId == -1 || lastSkillTemplateId == skill1.template.id || System.currentTimeMillis() - skillSwitchTime >= 1000L)) {
                     skill2 = skill1;
                     lastSkillIndex = i2;
                     break;
                  }
               }
            }
         }

         if (skill2 != null) {
            if (lastSkillTemplateId != skill2.template.id) {
               lastSkillTemplateId = skill2.template.id;
               skillSwitchTime = System.currentTimeMillis();
            }

            if (skill2 != Char.myCharz().myskill) {
               GameScr.gI().selectSkill(skill2, true);
            }

            if (skill2.template.id == 7) {
               MyVector myvector = new MyVector("myChar");
               myvector.addElement(Char.myCharz());
               Service.gI().sendPlayerAttack(new MyVector(""), myvector, 2);
               markSkillUsed(skill2);
            } else if (skill2.template.type == 1 && Char.myCharz().mobFocus != null && distanceToMob(Char.myCharz().mobFocus) <= skill2.dx + 48) {
               MyVector myvector1 = new MyVector("vMob");
               myvector1.addElement(Char.myCharz().mobFocus);
               Service.gI().sendPlayerAttack(myvector1, new MyVector((String)null), -1);
               markSkillUsed(skill2);
            } else if (skill2.template.type == 3) {
               GameScr.gI().useSkillNotFocus(skill2);
               markSkillUsed(skill2);
               AutoSkillExecutor.startDelay(1000);
            }
         }
      } catch (Exception exception) {
      }
   }

   public static void toggleMobId(Mob mob) {
      if (listMobId.contains(new Integer(mob.mobId))) {
         listMobId.removeElement(new Integer(mob.mobId));
         GameScr.info1.addInfo("Đã xóa quái ở vị trí " + mob.mobId + " khỏi danh sách tàn sát", 0);
      } else {
         listMobId.addElement(new Integer(mob.mobId));
         GameScr.info1.addInfo("Đã thêm quái ở vị trí " + mob.mobId + " vào danh sách tàn sát", 0);
      }
   }

   public static void loadAutoSkills() {
      try {
         String s = Rms.loadRMSString("listSkillsAuto");
         pendingSkillIds.removeAllElements();
         if (s == null || s.equals("")) {
            for (int k = 0; k < 10; k++) {
               pendingSkillIds.addElement(new Integer(-1));
            }

            skillsLoaded = true;
            return;
         }

         String[] astring = NinjaUtil.split(s, ";");

         for (int i = 0; i < 10; i++) {
            int j = -1;
            if (i < astring.length) {
               try {
                  j = Integer.parseInt(astring[i]);
               } catch (Exception exception) {
               }
            }

            pendingSkillIds.addElement(new Integer(j));
         }

         skillsLoaded = true;
      } catch (Exception exception1) {
      }
   }

   public static void toggleMobName(Mob mob) {
      if (listMobName.contains(mob.getTemplate().name)) {
         listMobName.removeElement(mob.getTemplate().name);
         GameScr.info1.addInfo("Đã xóa " + mob.getTemplate().name + " khỏi danh sách tàn sát", 0);
      } else {
         listMobName.addElement(mob.getTemplate().name);
         GameScr.info1.addInfo("Đã thêm " + mob.getTemplate().name + " vào danh sách tàn sát", 0);
      }
   }

   static {
      stuckMobId = -1;
   }

   public static void saveAutoSkills() {
      if (pendingSkillIds.size() <= 0 || Char.myCharz().vSkill.size() > 0) {
         applyPendingSkills();

         try {
            String s = "";

            for (int i = 0; i < 10; i++) {
               if (i < autoSkills.size()) {
                  Skill skill = (Skill)autoSkills.elementAt(i);
                  s = s + (skill != null ? skill.template.id : -1) + ";";
               } else {
                  s = s + "-1;";
               }
            }

            Rms.saveRMSString("listSkillsAuto", s);
         } catch (Exception exception) {
         }
      }
   }

   public static void markSkillUsed(Skill skill) {
      skill.paintCanNotUseSkill = true;
      skill.lastTimeUseThisSkill = System.currentTimeMillis();
   }
}
