package nro.mod;

import nro.GameCanvas;
import nro.map.TileMap;
import nro.mod.auto.AutoAttack;
import nro.mod.auto.AutoChat;
import nro.mod.auto.AutoExitOnPetPower;
import nro.mod.auto.AutoFlag;
import nro.mod.auto.AutoHealNamek;
import nro.mod.auto.AutoJoinZone;
import nro.mod.auto.AutoKaioken;
import nro.mod.auto.AutoPean;
import nro.mod.auto.AutoPick;
import nro.mod.auto.AutoReconnect;
import nro.mod.auto.AutoSellItems;
import nro.mod.auto.AutoSkillExecutor;
import nro.mod.auto.AutoSwitchTarget;
import nro.mod.auto.AutoTDLT;
import nro.mod.auto.AutoTanSat;
import nro.mod.auto.AutoUseBuffItems;
import nro.mod.auto.AvoidBoss;
import nro.mod.auto.BossZoneScanner;
import nro.mod.auto.GoBack;
import nro.mod.auto.HideObjects;
import nro.mod.auto.KeepTarget;
import nro.mod.auto.LockPlayer;
import nro.mod.auto.PetHelper;
import nro.mod.auto.ReduceGraphics;
import nro.mod.form.AddServerForm;
import nro.mod.form.AttackBossSetupForm;
import nro.mod.form.AutoChatSetupForm;
import nro.mod.form.AutoKaiokenSetupForm;
import nro.mod.form.AutoOnOffSetupForm;
import nro.mod.form.AutoPickSetupForm;
import nro.mod.form.AutoPorataSetupForm;
import nro.mod.form.AutoSkillSetupForm;
import nro.mod.form.AutoSwitchTargetSetupForm;
import nro.mod.form.AutoTDLTSetupForm;
import nro.mod.form.AutoTanSatSetupForm;
import nro.mod.form.BackgroundSetupForm;
import nro.mod.form.BuffDauSetupForm;
import nro.mod.form.FilterItemSetupForm;
import nro.mod.form.ProxySetupForm;
import nro.mod.form.XmapSetupForm;
import nro.mod.xmap.AutoMove;
import nro.mod.xmap.XMap;
import nro.model.Char;
import nro.model.Item;
import nro.model.Skill;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.NinjaUtil;
import nro.util.Rms;

public class TaiptMod {
   public static AutoTDLTSetupForm tdltSettings = new AutoTDLTSetupForm();
   public static int tanSatRange = -1;
   public static boolean hotkeyEnabled = loadRmsBool("HotKey");
   public static BlackScreenCanvas keyPressHint = new BlackScreenCanvas("Nhấn phím bất kì để trở lại game!");
   public static int backgroundColor = -1;
   public static int charSpeed = 8;
   public static long gameSpeedDelay = 40L;
   /**
    * Đóng băng quái (key dbq): mobs stand on their spawn point on this client. Mob movement is client side only (no
    * mob move message; a miss snaps a mob back to xFirst), so this changes nothing on the server: the mobs still
    * attack. It keeps the screen and the farm's aim on where the server has them.
    */
   public static boolean freezeMobs;
   public static long xmapDelay = 1000L;
   public static XmapSetupForm xmapSettings = new XmapSetupForm();
   public static AddServerForm serverListSettings = new AddServerForm();
   public static AutoChatSetupForm autoChatSettings = new AutoChatSetupForm();
   public static long maintenanceReconnectAt = -1L;
   public static BuffDauSetupForm buffBeanSettings = new BuffDauSetupForm();
   public static AutoTanSatSetupForm tanSatSettings = new AutoTanSatSetupForm();
   public static AutoPickSetupForm autoPickSettings = new AutoPickSetupForm();
   public static AutoPorataSetupForm porataSettings = new AutoPorataSetupForm();
   public static AutoSwitchTargetSetupForm switchTargetSettings = new AutoSwitchTargetSetupForm();
   public static AutoKaiokenSetupForm kaiokenSettings = new AutoKaiokenSetupForm();
   public static AutoSkillSetupForm ttnlSettings = new AutoSkillSetupForm();
   public static FilterItemSetupForm filterItemSettings = new FilterItemSetupForm();
   public static AttackBossSetupForm bossSettings = new AttackBossSetupForm();
   public static AutoOnOffSetupForm autoOnOffSettings = new AutoOnOffSetupForm();
   public static BackgroundSetupForm backgroundSettings = new BackgroundSetupForm();
   public static ProxySetupForm proxySettings = new ProxySetupForm();
   public static int autoPickDistance = 150;
   public static String serverListData;
   public static String noMobZoneList;
   public static long petPowerExitLimit;
   public static int masterBeanDelay;
   public static int namekReviveHpMpPercent;
   public static boolean unusedFlag;
   public static byte kaiokenMoveType;
   public static boolean autoRevive;
   public static String autoChatContent;
   public static String filterItemIds;
   public static int avoidSuperMobMode;
   public static byte tanSatMode;
   public static String backgroundImagePath;
   public static byte quickCapsuleMode;
   public static byte backgroundMode;
   public static byte autoPickMoveType;
   public static int petBeanStamina;
   public static String proxyUser;
   public static TaiptMod instance;
   public static int tanSatCenterY;
   public static boolean autoOpenMysteryCapsule;
   public static byte autoChatType;
   public static byte bossZoneOrder;
   public static byte filterItemAction;
   public static byte proxyType;
   public static int tdltTimes;
   public static int offHour;
   public static byte xmapMoveType;
   public static String lagZoneList;
   public static byte sellItemTrigger;
   public static int tanSatCenterX;
   public static byte autoPickMode;
   public static String mobHpRange;
   public static int onMinute;
   public static byte attackBossMode;
   public static int masterBeanKi;
   public static int autoChatDelay;
   public static int tdltMinutes;
   public static byte switchTargetMode;
   public static String ignoreItemIds;
   public static int onHour;
   public static int petBeanKi;
   public static long lastOpenCapsuleTime;
   public static int petStatusAfterFusion;
   public static byte petBeanMode;
   public static byte autoOnOffMode;
   public static byte tanSatMoveType;
   public static String bossNames;
   public static byte ttnlMode;
   public static int proxyPort;
   public static int offMinute;
   public static String proxyHost;
   public static byte porataMode;
   public static int bossHpLimit;
   public static byte changeZoneNoMobMode;
   public static long switchTargetDelay;
   public static byte changeZoneLagMode;
   public static byte kaiokenTargetMode;
   public static int porataDelay;
   public static byte namekReviveMode;
   public static String pickItemIds;
   public static byte kaiokenMode;
   public static int porataHpMpPercent;
   public static byte filterBossNoticeMode;
   public static int ttnlHpMpPercent;
   public static int petBeanHp;
   public static int sellAtFreeSlots;
   public static boolean filterItemEnabled;
   public static int masterBeanHp;
   public static String proxyPassword;
   public static byte masterBeanMode;
   public static byte offMode;

   public boolean handleChatCommand(String text) {
      if (text.startsWith("skill")) {
         try {
            if (AutoTanSat.pendingSkillIds.size() > 0 && Char.myCharz().vSkill.size() <= 0) {
               GameScr.info1.addInfo("Đang tải dữ liệu skill, vui lòng đợi...", 0);
               return true;
            }

            AutoTanSat.applyPendingSkills();
            String[] astring = NinjaUtil.split(text, " ");
            int i = -1;
            int j = -1;
            if (astring.length >= 1) {
               String s = astring[0];
               if (s.length() > 5) {
                  i = Integer.parseInt(s.substring(5));
                  if (astring.length == 2) {
                     j = Integer.parseInt(astring[1]);
                  }
               } else if (astring.length >= 2) {
                  i = Integer.parseInt(astring[1]);
                  if (astring.length == 3) {
                     j = Integer.parseInt(astring[2]);
                  }
               }
            }

            if (i != -1) {
               Skill[] askill = GameCanvas.isTouch ? GameScr.onScreenSkill : GameScr.keySkill;
               if (i >= 1 && i <= askill.length) {
                  Skill skill = askill[i - 1];
                  if (skill == null) {
                     GameScr.info1.addInfo("Ô skill " + i + " trống", 0);
                     return true;
                  }

                  byte b0 = skill.template.id;
                  if (j != -1) {
                     if (j >= 1 && j <= 10) {
                        if (AutoTanSat.autoSkills.size() < 10) {
                           while (AutoTanSat.autoSkills.size() < 10) {
                              AutoTanSat.autoSkills.addElement(null);
                           }
                        }

                        for (int j1 = 0; j1 < AutoTanSat.autoSkills.size(); j1++) {
                           Skill skill2 = (Skill)AutoTanSat.autoSkills.elementAt(j1);
                           if (skill2 != null && skill2.template.id == b0) {
                              AutoTanSat.autoSkills.setElementAt(null, j1);
                           }
                        }

                        AutoTanSat.autoSkills.setElementAt(skill, j - 1);
                        AutoTanSat.saveAutoSkills();
                        GameScr.info1.addInfo("Đã đặt " + skill.template.name + " vào slot auto " + j, 0);
                     } else {
                        GameScr.info1.addInfo("Slot auto từ 1-10", 0);
                     }
                  } else {
                     boolean flag = false;

                     for (int k = 0; k < AutoTanSat.autoSkills.size(); k++) {
                        Skill skill1 = (Skill)AutoTanSat.autoSkills.elementAt(k);
                        if (skill1 != null && skill1.template.id == b0) {
                           AutoTanSat.autoSkills.setElementAt(null, k);
                           flag = true;
                        }
                     }

                     if (flag) {
                        AutoTanSat.saveAutoSkills();
                        GameScr.info1.addInfo("Đã xóa " + skill.template.name + " khỏi Auto", 0);
                     } else {
                        GameScr.info1.addInfo(skill.template.name + " chưa có trong Auto", 0);
                     }
                  }

                  return true;
               }

               GameScr.info1.addInfo("Ô skill " + i + " không tồn tại", 0);
               return true;
            }
         } catch (Exception exception1) {
         }
      }

      if (text.startsWith("sm") || text.startsWith("mv")) {
         try {
            String s1 = (text.startsWith("sm") ? text.substring(2) : text.substring(2)).trim();
            String[] astring1 = NinjaUtil.split(s1, " ");
            if (astring1.length == 2) {
               int l = Integer.parseInt(astring1[0]);
               int i1 = Integer.parseInt(astring1[1]);
               AutoMove.moveTo(l, i1);
               GameScr.info1.addInfo("SmartMove to: " + l + ", " + i1, 0);
            } else {
               GameScr.info1.addInfo("Sai định dạng! (sm/mv x y)", 0);
            }
         } catch (Exception exception) {
            GameScr.info1.addInfo("Lỗi: sm/mv x y", 0);
         }

         return true;
      } else if (text.equals("tdlt")) {
         if (!GoBack.isEnabled) {
            GameScr.info1.addInfo("Bạn chưa bật goback", 0);
         } else if (AutoTDLT.isEnabled) {
            AutoTDLT.isEnabled = false;
            GameScr.info1.addInfo("Auto TDLT: Tắt", 0);
         } else {
            AutoTDLT.isEnabled = true;
            GameScr.info1.addInfo("Auto TDLT: Bật", 0);
         }

         return true;
      } else {
         if (text.equals("hd")) {
            ChatCommandMenu.resetSelection();
            ChatCommandMenu.isShow = true;
            return true;
         }

         if (text.equals("gsm")) {
            if (!LockPlayer.enabled) {
               LockPlayer.lockFocusedChar();
            } else {
               LockPlayer.enabled = false;
               LockPlayer.lockedCharId = -1;
               GameScr.info1.addInfo("Giảm sức mạnh: Tắt", 0);
            }

            return true;
         } else {
            if (text.equals("sb")) {
               BossZoneScanner.isEnabled = !BossZoneScanner.isEnabled;
               GameScr.info1.addInfo("Săn boss: " + (BossZoneScanner.isEnabled ? "Bật" : "Tắt"), 0);
               return true;
            }

            if (text.equals("xy")) {
               GameScr.info1.addInfo("x: " + Char.myCharz().cx + " -  y: " + Char.myCharz().cy, 0);
               return true;
            }

            if (text.equals("hotkey")) {
               Rms.saveRMSInt("HotKey", (hotkeyEnabled = !hotkeyEnabled) ? 1 : 0);
               GameScr.info1.addInfo("Phím tắt: " + (hotkeyEnabled ? "Bật" : "Tắt"), 0);
               return true;
            }

            if (text.equals("checklag")) {
               LagChecker.enabled = !LagChecker.enabled;
               GameScr.info1.addInfo("Check lag: " + (LagChecker.enabled ? "Bật" : "Tắt"), 0);
               return true;
            }

            if (text.equals("ahs")) {
               if (Char.myCharz().checkLuong() >= 1) {
                  autoRevive = !autoRevive;
                  GameScr.info1.addInfo("Auto hồi sinh: " + (autoRevive ? "Bật" : "Tắt"), 0);
               } else {
                  GameScr.info1.addInfo("Phải có tối thiểu 1 ngọc để hồi sinh", 0);
               }

               return true;
            } else if (text.equals("g")) {
               if (Char.myCharz().npcFocus == null && Char.myCharz().charFocus == null && Char.myCharz().mobFocus == null && Char.myCharz().itemFocus == null) {
                  GameScr.info1.addInfo("Hãy trỏ vào mục tiêu", 0);
               }

               if (Char.myCharz().npcFocus != null) {
                  teleportTo(Char.myCharz().npcFocus.cx, Char.myCharz().cy);
                  GameScr.info1.addInfo("Goto: " + Char.myCharz().npcFocus.template.name, 0);
               }

               if (Char.myCharz().charFocus != null) {
                  teleportTo(Char.myCharz().charFocus.cx, Char.myCharz().charFocus.cy);
                  GameScr.info1.addInfo("Goto: " + Char.myCharz().charFocus.cName, 0);
               }

               if (Char.myCharz().mobFocus != null) {
                  teleportTo(Char.myCharz().mobFocus.x, Char.myCharz().mobFocus.y);
                  GameScr.info1.addInfo("Goto: " + Char.myCharz().mobFocus.getTemplate().name, 0);
               }

               if (Char.myCharz().itemFocus != null) {
                  teleportTo(Char.myCharz().itemFocus.x, Char.myCharz().itemFocus.y);
                  GameScr.info1.addInfo("Goto: " + Char.myCharz().itemFocus.template.name, 0);
               }

               return true;
            } else {
               if (text.equals("akb")) {
                  AutoAttack.autoAttackBoss = !AutoAttack.autoAttackBoss;
                  GameScr.info1.addInfo("Tấn công boss: " + (AutoAttack.autoAttackBoss ? "Bật" : "Tắt"), 0);
                  return true;
               }

               if (text.equals("ahsnm")) {
                  if (Char.myCharz().cgender == 1) {
                     AutoHealNamek.isEnabled = !AutoHealNamek.isEnabled;
                     GameScr.info1.addInfo("Auto HS namek: " + (AutoHealNamek.isEnabled ? "Bật" : "Tắt"), 0);
                  } else {
                     GameScr.info1.addInfo("Bạn không phải Namek", 0);
                  }

                  return true;
               } else {
                  if (text.equals("ats")) {
                     AutoSkillExecutor.isAutoSkill = !AutoSkillExecutor.isAutoSkill;
                     GameScr.info1.addInfo("Auto skill: " + (AutoSkillExecutor.isAutoSkill ? "Bật" : "Tắt"), 0);
                     return true;
                  }

                  if (text.equals("apk")) {
                     if (Char.myCharz().charFocus != null) {
                        AutoSwitchTarget.toggleTarget(Char.myCharz().charFocus);
                     } else {
                        GameScr.info1.addInfo("Hãy trỏ vào người", 0);
                     }

                     return true;
                  } else {
                     if (text.equals("akn")) {
                        AutoSwitchTarget.enabled = !AutoSwitchTarget.enabled;
                        GameScr.info1.addInfo("Đánh chuyển mục tiêu: " + (AutoSwitchTarget.enabled ? "Bật" : "Tắt"), 0);
                        return true;
                     }

                     if (text.equals("ak")) {
                        AutoAttack.autoAttack = !AutoAttack.autoAttack;
                        GameScr.info1.addInfo("Tự đánh: " + (AutoAttack.autoAttack ? "Bật" : "Tắt"), 0);
                        return true;
                     }

                     if (text.equals("move")) {
                        if (Char.myCharz().mobFocus != null) {
                           AutoKaioken.toggleTargetMob(Char.myCharz().mobFocus);
                        } else {
                           GameScr.info1.addInfo("Hãy trỏ vào quái", 0);
                        }

                        return true;
                     } else if (text.equals("anhat")) {
                        if (AutoPick.isAutoPick) {
                           AutoPick.isAutoPick = false;
                           AutoPick.isPicking = false;
                           GameScr.info1.addInfo("Auto nhặt: Tắt", 0);
                        } else {
                           AutoPick.isAutoPick = true;
                           GameScr.info1.addInfo("Auto nhặt: Bật", 0);
                        }

                        return true;
                     } else {
                        if (text.equals("atc")) {
                           AutoChat.isEnabled = !AutoChat.isEnabled;
                           GameScr.info1.addInfo("Auto chat: " + (AutoChat.isEnabled ? "Bật" : "Tắt"), 0);
                           return true;
                        }

                        if (text.equals("locdo")) {
                           filterItemEnabled = !filterItemEnabled;
                           GameScr.info1.addInfo("Lọc đồ: " + (filterItemEnabled ? "Bật" : "Tắt"), 0);
                           return true;
                        }

                        if (text.equals("acn")) {
                           if (Item.findBagItemByTemplateId((short)381) != null) {
                              AutoUseBuffItems.isAutoCuongNo = !AutoUseBuffItems.isAutoCuongNo;
                              GameScr.info1.addInfo("Auto dùng Cuồng nộ: " + (AutoUseBuffItems.isAutoCuongNo ? "Bật" : "Tắt"), 0);
                           } else {
                              GameScr.info1.addInfo("Đã hết Cuồng nộ", 0);
                           }

                           return true;
                        } else if (text.equals("abh")) {
                           if (Item.findBagItemByTemplateId((short)382) != null) {
                              AutoUseBuffItems.isAutoBoHuyet = !AutoUseBuffItems.isAutoBoHuyet;
                              GameScr.info1.addInfo("Auto dùng Bổ huyết: " + (AutoUseBuffItems.isAutoBoHuyet ? "Bật" : "Tắt"), 0);
                           } else {
                              GameScr.info1.addInfo("Đã hết Bổ huyết", 0);
                           }

                           return true;
                        } else if (text.equals("abk")) {
                           if (Item.findBagItemByTemplateId((short)383) != null) {
                              AutoUseBuffItems.isAutoBoKhi = !AutoUseBuffItems.isAutoBoKhi;
                              GameScr.info1.addInfo("Auto dùng Bổ khí: " + (AutoUseBuffItems.isAutoBoKhi ? "Bật" : "Tắt"), 0);
                           } else {
                              GameScr.info1.addInfo("Đã hết Bổ khí", 0);
                           }

                           return true;
                        } else if (text.equals("agx")) {
                           if (Item.findBagItemByTemplateId((short)384) != null) {
                              AutoUseBuffItems.isAutoGiapXen = !AutoUseBuffItems.isAutoGiapXen;
                              GameScr.info1.addInfo("Auto dùng Giáp xên: " + (AutoUseBuffItems.isAutoGiapXen ? "Bật" : "Tắt"), 0);
                           } else {
                              GameScr.info1.addInfo("Đã hết Giáp xên", 0);
                           }

                           return true;
                        } else if (text.equals("aad")) {
                           if (Item.findBagItemByTemplateId((short)385) != null) {
                              AutoUseBuffItems.isAutoAnDanh = !AutoUseBuffItems.isAutoAnDanh;
                              GameScr.info1.addInfo("Auto dùng Ẩn danh: " + (AutoUseBuffItems.isAutoAnDanh ? "Bật" : "Tắt"), 0);
                           } else {
                              GameScr.info1.addInfo("Đã hết Ẩn danh", 0);
                           }

                           return true;
                        } else if (text.equals("akt")) {
                           if (Item.findBagItemByTemplateId((short)764) != null) {
                              AutoUseBuffItems.isAutoKhauTrang = !AutoUseBuffItems.isAutoKhauTrang;
                              GameScr.info1.addInfo("Auto dùng Khẩu trang: " + (AutoUseBuffItems.isAutoKhauTrang ? "Bật" : "Tắt"), 0);
                           } else {
                              GameScr.info1.addInfo("Đã hết Khẩu trang", 0);
                           }

                           return true;
                        } else if (text.equals("amd")) {
                           if (Item.findBagItemByTemplateId((short)379) != null) {
                              AutoUseBuffItems.isAutoMayDo = !AutoUseBuffItems.isAutoMayDo;
                              GameScr.info1.addInfo("Auto dùng Máy dò: " + (AutoUseBuffItems.isAutoMayDo ? "Bật" : "Tắt"), 0);
                           } else {
                              GameScr.info1.addInfo("Đã hết Máy dò", 0);
                           }

                           return true;
                        } else if (text.equals("cskb")) {
                           if (Item.findBagItemByTemplateId((short)380) != null) {
                              autoOpenMysteryCapsule = !autoOpenMysteryCapsule;
                              GameScr.info1.addInfo("Auto mở capsule kì bí: " + (autoOpenMysteryCapsule ? "Bật" : "Tắt"), 0);
                           } else {
                              GameScr.info1.addInfo("Đã hết Capsule kì bí", 0);
                           }

                           return true;
                        } else {
                           if (text.equals("alogin")) {
                              AutoReconnect.isAutoReconnect = !AutoReconnect.isAutoReconnect;
                              GameScr.info1.addInfo("Tự kết nối lại: " + (AutoReconnect.isAutoReconnect ? "Bật" : "Tắt"), 0);
                              return true;
                           }

                           if (text.equals("sz")) {
                              AutoReconnect.isReturnZone = !AutoReconnect.isReturnZone;
                              if (AutoReconnect.isReturnZone) {
                                 AutoReconnect.updateLastZone();
                              }

                              GameScr.info1.addInfo("Về lại khu cũ: " + (AutoReconnect.isReturnZone ? "Bật" : "Tắt"), 0);
                              return true;
                           } else {
                              if (text.equals("xdh")) {
                                 Rms.saveRMSInt("reduceGraphic", (ReduceGraphics.enabled = !ReduceGraphics.enabled) ? 1 : 0);
                                 GameScr.info1.addInfo("Xóa đồ hoạ: " + (ReduceGraphics.enabled ? "Bật" : "Tắt"), 0);
                                 return true;
                              }

                              if (text.equals("ts")) {
                                 AutoTanSat.isEnabled = !AutoTanSat.isEnabled;
                                 GameScr.info1.addInfo("Tàn sát: " + (AutoTanSat.isEnabled ? "Bật" : "Tắt"), 0);
                                 return true;
                              }

                              if (text.equals("add")) {
                                 if (Char.myCharz().mobFocus != null) {
                                    AutoTanSat.toggleMobId(Char.myCharz().mobFocus);
                                 } else {
                                    GameScr.info1.addInfo("Hãy trỏ vào quái", 0);
                                 }

                                 return true;
                              } else if (text.equals("addd")) {
                                 if (Char.myCharz().mobFocus != null) {
                                    AutoTanSat.toggleMobName(Char.myCharz().mobFocus);
                                 } else {
                                    GameScr.info1.addInfo("Hãy trỏ vào quái", 0);
                                 }

                                 return true;
                              } else {
                                 if (text.equals("rsvt")) {
                                    AutoTanSat.listMobId.removeAllElements();
                                    AutoTanSat.listMobName.removeAllElements();
                                    GameScr.info1.addInfo("Xóa tất cả vị trí quái trong danh sách tàn sát", 0);
                                    return true;
                                 }

                                 if (text.equals("xmap")) {
                                    XMap.gI().showPlanetMenu();
                                    return true;
                                 }

                                 if (text.equals("gb")) {
                                    if (GoBack.isEnabled) {
                                       GoBack.isEnabled = false;
                                       GoBack.savedMapId = -1;
                                       GoBack.savedZoneId = -1;
                                       GameScr.info1.addInfo("Goback: Tắt", 0);
                                    } else {
                                       GoBack.isEnabled = true;
                                       GameScr.info1.addInfo("Goback: Bật", 0);
                                    }

                                    return true;
                                 } else {
                                    if (text.equals("annguoi")) {
                                       Rms.saveRMSInt("RemoveChar", (HideObjects.hideChar = !HideObjects.hideChar) ? 1 : 0);
                                       GameScr.info1.addInfo("Ẩn người: " + (HideObjects.hideChar ? "Bật" : "Tắt"), 0);
                                       return true;
                                    }

                                    if (text.equals("anquai")) {
                                       Rms.saveRMSInt("RemoveMob", (HideObjects.hideMob = !HideObjects.hideMob) ? 1 : 0);
                                       GameScr.info1.addInfo("Ẩn quái: " + (HideObjects.hideMob ? "Bật" : "Tắt"), 0);
                                       return true;
                                    }

                                    if (text.equals("anitem")) {
                                       Rms.saveRMSInt("RemoveItem", (HideObjects.hideItem = !HideObjects.hideItem) ? 1 : 0);
                                       GameScr.info1.addInfo("Ẩn item: " + (HideObjects.hideItem ? "Bật" : "Tắt"), 0);
                                       return true;
                                    }

                                    if (text.equals("anho")) {
                                       AutoUseBuffItems.isAutoNho = !AutoUseBuffItems.isAutoNho;
                                       GameScr.info1.addInfo("Auto dùng Nho: " + (AutoUseBuffItems.isAutoNho ? "Bật" : "Tắt"), 0);
                                       return true;
                                    }

                                    if (text.equals("abt")) {
                                       AutoUseBuffItems.isAutoPorata = !AutoUseBuffItems.isAutoPorata;
                                       GameScr.info1.addInfo("Auto dùng Porata: " + (AutoUseBuffItems.isAutoPorata ? "Bật" : "Tắt"), 0);
                                       return true;
                                    }

                                    if (text.equals("xindau")) {
                                       AutoPean.isAutoRequest = !AutoPean.isAutoRequest;
                                       GameScr.info1.addInfo("Auto xin đậu: " + (AutoPean.isAutoRequest ? "Bật" : "Tắt"), 0);
                                       return true;
                                    }

                                    if (text.equals("chodau")) {
                                       AutoPean.isAutoDonate = !AutoPean.isAutoDonate;
                                       GameScr.info1.addInfo("Auto cho đậu: " + (AutoPean.isAutoDonate ? "Bật" : "Tắt"), 0);
                                       return true;
                                    }

                                    if (text.equals("thudau")) {
                                       AutoPean.isAutoHarvest = !AutoPean.isAutoHarvest;
                                       GameScr.info1.addInfo("Auto thu đậu: " + (AutoPean.isAutoHarvest ? "Bật" : "Tắt"), 0);
                                       return true;
                                    }

                                    if (text.equals("cflag")) {
                                       AutoFlag.isEnabled = !AutoFlag.isEnabled;
                                       GameScr.info1.addInfo("Treo cờ chống PK: " + (AutoFlag.isEnabled ? "Bật" : "Tắt"), 0);
                                       return true;
                                    }

                                    if (text.equals("out")) {
                                       AutoExitOnPetPower.isEnabled = !AutoExitOnPetPower.isEnabled;
                                       GameScr.info1
                                          .addInfo(
                                             "Thoát khi sức mạnh đệ đạt "
                                                + NinjaUtil.getMoneys(petPowerExitLimit)
                                                + ": "
                                                + (AutoExitOnPetPower.isEnabled ? "Bật" : "Tắt"),
                                             0
                                          );
                                       return true;
                                    }

                                    if (text.equals("kok")) {
                                       AutoKaioken.autoKaioken = !AutoKaioken.autoKaioken;
                                       GameScr.info1.addInfo("Auto kaioken: " + (AutoKaioken.autoKaioken ? "Bật" : "Tắt"), 0);
                                       return true;
                                    }

                                    if (text.equals("nb")) {
                                       AvoidBoss.isEnabled = !AvoidBoss.isEnabled;
                                       GameScr.info1.addInfo("Chuyển khu tránh boss: " + (AvoidBoss.isEnabled ? "Bật" : "Tắt"), 0);
                                       return true;
                                    }

                                    if (text.equals("kvt")) {
                                       if (!PetHelper.isLockPosition) {
                                          PetHelper.lockMapId = TileMap.mapID;
                                          PetHelper.lockX = Char.myCharz().cx;
                                          PetHelper.lockY = Char.myCharz().cy;
                                          PetHelper.isLockPosition = true;
                                          GameScr.info1
                                             .addInfo("Khoá vị trí:\nMap: " + PetHelper.lockMapId + "\nToạ độ: " + PetHelper.lockX + " - " + PetHelper.lockY, 0);
                                       } else {
                                          PetHelper.isLockPosition = false;
                                          GameScr.info1.addInfo("Khoá vị trí: Tắt", 0);
                                       }

                                       return true;
                                    } else if (text.equals("ttnl")) {
                                       AutoSkillExecutor.isAutoTtnl = !AutoSkillExecutor.isAutoTtnl;
                                       GameScr.info1.addInfo("Auto tái tạo năng lượng: " + (AutoSkillExecutor.isAutoTtnl ? "Bật" : "Tắt"), 0);
                                       return true;
                                    } else if (text.equals("fb")) {
                                       KeepTarget.autoTargetByName = !KeepTarget.autoTargetByName;
                                       GameScr.info1.addInfo("Focus boss: " + (KeepTarget.autoTargetByName ? "Bật" : "Tắt"), 0);
                                       return true;
                                    } else {
                                       return this.handleValueCommand(text);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static int findGroundY(int x) {
      int i = 50;

      for (int j = 0; j < 30; j++) {
         i += 24;
         boolean flag = TileMap.tileTypeAt(x, i, 2);
         if (flag) {
            boolean flag1 = i % 24 != 0;
            if (flag1) {
               i -= i % 24;
            }

            return i;
         }
      }

      return -1;
   }

   public boolean handleValueCommand(String text) {
      int i = 0;
      StringBuffer stringbuffer = new StringBuffer();
      StringBuffer stringbuffer1 = new StringBuffer();

      label204:
      for (int j = 0; j < text.length(); j++) {
         char c0 = text.charAt(j);
         if (c0 >= '0' && c0 <= '9') {
            while (j < text.length()) {
               char c1 = text.charAt(j);
               if (c1 < '0' || c1 > '9') {
                  break label204;
               }

               stringbuffer1.append(c1);
               j++;
            }
            break;
         }

         if (c0 != ' ') {
            stringbuffer.append(c0);
         }
      }

      String s = stringbuffer.toString().toLowerCase();
      if (stringbuffer1.length() > 0) {
         try {
            i = Integer.parseInt(stringbuffer1.toString());
         } catch (Exception exception) {
         }
      }

      if (s.equals("kts")) {
         if (stringbuffer1.length() == 0) {
            tanSatRange = -1;
         } else {
            if (i <= 0) {
               GameScr.info1.addInfo("Không thể đặt giá trị <= 0", 0);
               return true;
            }

            tanSatRange = i;
         }

         tanSatCenterX = Char.myCharz().cx;
         tanSatCenterY = Char.myCharz().cy;
         GameScr.info1.addInfo("Khoảng cách tàn sát: " + String.valueOf(tanSatRange) + " tại (" + tanSatCenterX + "," + tanSatCenterY + ")", 0);
         Rms.saveRMSString("RangeTanSat", String.valueOf(tanSatRange));
         return true;
      } else if (s.equals("x")) {
         if (stringbuffer1.length() == 0) {
            autoPickDistance = -1;
         } else {
            if (i <= 0) {
               GameScr.info1.addInfo("Không thể đặt giá trị <= 0", 0);
               return true;
            }

            autoPickDistance = i;
         }

         GameScr.info1.addInfo("Khoảng cách nhặt: " + String.valueOf(autoPickDistance), 0);
         Rms.saveRMSString("DistanceAutoPick", String.valueOf(autoPickDistance));
         return true;
      } else {
         if (s.equals("s")) {
            charSpeed = i;
            GameScr.info1.addInfo("Tốc độ chạy: " + i, 0);
            Rms.saveRMSString("SpeedChar", String.valueOf(charSpeed));
            return true;
         }

         if (s.equals("mk")) {
            kaiokenMoveType = (byte)i;
            String s1 = "Chạy Bộ";
            if (i == 1) {
               s1 = "Dịch Chuyển";
            }

            if (i == 2) {
               s1 = "A*";
            }

            GameScr.info1.addInfo("Di chuyển Kaioken: " + s1, 0);
            return true;
         } else if (!s.equals("td")) {
            if (s.equals("k")) {
               AutoJoinZone.toggle(i);
               return true;
            }

            if (s.equals("view")) {
               switch (i) {
                  case 1:
                     Rms.saveRMSInt("PaintBoss", (ModInfoOverlay.showBossNotice = !ModInfoOverlay.showBossNotice) ? 1 : 0);
                     GameScr.info1.addInfo("Thông báo boss: " + (ModInfoOverlay.showBossNotice ? "Bật" : "Tắt"), 0);
                     break;
                  case 2:
                     Rms.saveRMSInt("PaintChar", (ModInfoOverlay.showCharsInMap = !ModInfoOverlay.showCharsInMap) ? 1 : 0);
                     GameScr.info1.addInfo("Người và boss trong map: " + (ModInfoOverlay.showCharsInMap ? "Bật" : "Tắt"), 0);
                     break;
                  case 3:
                     Rms.saveRMSInt("InfoChar", (ModInfoOverlay.showMasterInfo = !ModInfoOverlay.showMasterInfo) ? 1 : 0);
                     GameScr.info1.addInfo("Thông tin sư phụ: " + (ModInfoOverlay.showMasterInfo ? "Bật" : "Tắt"), 0);
                     break;
                  case 4:
                     Rms.saveRMSInt("InfoPet", (ModInfoOverlay.showPetInfo = !ModInfoOverlay.showPetInfo) ? 1 : 0);
                     GameScr.info1.addInfo("Thông tin đệ tử: " + (ModInfoOverlay.showPetInfo ? "Bật" : "Tắt"), 0);
                     break;
                  case 5:
                     Rms.saveRMSInt("InfoUp", (ModInfoOverlay.showUpInfo = !ModInfoOverlay.showUpInfo) ? 1 : 0);
                     FarmStats.reset();
                     GameScr.info1.addInfo("Thông tin up: " + (ModInfoOverlay.showUpInfo ? "Bật" : "Tắt"), 0);
                     break;
                  case 6:
                     Rms.saveRMSInt("CheckInfo", (ModInfoOverlay.showCheckInfo = !ModInfoOverlay.showCheckInfo) ? 1 : 0);
                     GameScr.info1.addInfo("Check thông tin: " + (ModInfoOverlay.showCheckInfo ? "Bật" : "Tắt"), 0);
               }

               return true;
            } else {
               return false;
            }
         } else {
            if (i >= 0 && i <= 100) {
               gameSpeedDelay = 100 - i;
               GameScr.info1.addInfo("Tốc độ game: " + i, 0);
               Rms.saveRMSString("SpeedGame", String.valueOf(gameSpeedDelay));
            } else {
               GameScr.info1.addInfo("Tốc độ game từ 0 đến 100", 0);
            }

            return true;
         }
      }
   }

   public static TaiptMod getInstance() {
      if (instance == null) {
         instance = new TaiptMod();
         TaiptMenu.gI().initButtons();
         loadSettings();
         new AutoThread().start();
      }

      return instance;
   }

   public static boolean isMeDead() {
      return Char.myCharz().statusMe == 14 || Char.myCharz().cHP <= 0L;
   }

   public static void loadSettings() {
      try {
         String s = Rms.loadResourceText("ReadMe.txt");
         ChatCommandMenu.loadCommands(s);
         String s1 = Rms.loadRMSString("RangeTanSat");
         if (s1 != null) {
            tanSatRange = Integer.parseInt(s1);
         }

         if (Rms.loadRMSString("DistanceAutoPick") != null) {
            autoPickDistance = Integer.parseInt(Rms.loadRMSString("DistanceAutoPick"));
         }

         if (Rms.loadRMSString("SpeedChar") != null) {
            charSpeed = Integer.parseInt(Rms.loadRMSString("SpeedChar"));
         }

         if (Rms.loadRMSString("SpeedGame") != null) {
            gameSpeedDelay = Long.parseLong(Rms.loadRMSString("SpeedGame"));
         }

         if (Rms.loadRMSString("ColorBG") != null) {
            backgroundColor = Integer.parseInt(Rms.loadRMSString("ColorBG"));
         }

         if (Rms.loadRMSString("PowerPet") != null) {
            petPowerExitLimit = Long.parseLong(Rms.loadRMSString("PowerPet"));
         }

         if (Rms.loadRMSString("DelayXmap") != null) {
            xmapDelay = Long.parseLong(Rms.loadRMSString("DelayXmap"));
         }

         if (Rms.loadRMSString("DelayLogin") != null) {
            AutoReconnect.delayLogin = Integer.parseInt(Rms.loadRMSString("DelayLogin"));
         }

         if (Rms.loadRMSString("ItemConfig") != null) {
            AutoUseBuffItems.itemConfigList = Rms.loadRMSString("ItemConfig");
         }

         AutoTanSat.loadAutoSkills();
      } catch (Exception exception) {
      }
   }

   public static boolean isNullOrEmpty(String str) {
      return str == null || str.length() == 0 || str == "";
   }

   public static boolean loadRmsBool(String key) {
      return Rms.loadRMSInt(key) == 1;
   }

   public static void teleportToX(int x) {
      teleportTo(x, findGroundY(x));
   }

   public void update() {
      AutoMove.update();
      XMap.update();
      AutoJoinZone.update();
      KeepTarget.update();
      AutoUseBuffItems.update();
      if (!AutoMove.isMoving
         && (AutoTanSat.isEnabled || XMap.isRunning || AutoKaioken.autoKaioken)
         && (Char.myCharz().statusMe == 2 || Char.myCharz().statusMe == 4 || Char.myCharz().statusMe == 10)) {
         int i = Char.myCharz().cx + Char.myCharz().cdir * 24;
         if (TileMap.tileTypeAtPixel(Char.myCharz().cx, Char.myCharz().cy - 24) == 0
            && TileMap.tileTypeAtPixel(i, Char.myCharz().cy - 24) > 0
            && TileMap.tileTypeAtPixel(i, Char.myCharz().cy - 24) < 14) {
            int j = 0;

            for (int k = 6; k < TileMap.tmh; k++) {
               if (TileMap.tileTypeAt(i / TileMap.size, k) != 0) {
                  j = k;
                  break;
               }
            }

            Char.myCharz().cx = i;
            Char.myCharz().cy = j * TileMap.size;
            Service.gI().charMove();
         }
      }

      if (!XMap.isRunning && !GoBack.isGoingBack && !AutoSellItems.isActive) {
         if (AutoTanSat.isEnabled && GameCanvas.gameTick % 20 == 0) {
            AutoTanSat.update();
         }

         if (AutoKaioken.autoKaioken && GameCanvas.gameTick % 20 == 0) {
            AutoKaioken.update();
         }

         if (AutoPick.isAutoPick && !isMeDead() && TileMap.mapID != Char.myCharz().cgender + 21 && GameCanvas.gameTick % 10 == 0) {
            AutoPick.update();
         }
      }

      if (GoBack.isEnabled && GameCanvas.gameTick % 30 == 0) {
         GoBack.update();
      }

      if (AutoTDLT.isEnabled && GameCanvas.gameTick % 30 == 0) {
         AutoTDLT.update();
      }

      if (filterItemEnabled && filterItemAction == 0 && GameCanvas.gameTick % 40 == 0) {
         AutoSellItems.update();
      }

      nro.ManagerHook.periodicRequests();

      if (HideObjects.hideChar && GameCanvas.gameTick % 5 == 0) {
         HideObjects.clearOtherChars();
      }

      if (AutoPean.isAutoRequest) {
         AutoPean.autoRequest();
      }

      if (AutoPean.isAutoDonate && GameCanvas.gameTick % 20 == 0) {
         AutoPean.autoDonate();
      }

      if (AutoPean.isAutoHarvest) {
         AutoPean.autoHarvest();
      }

      if (autoRevive && isMeDead() && Char.myCharz().checkLuong() >= 1 && GameCanvas.gameTick % 20 == 0) {
         Service.gI().wakeUpFromDead();
      }

      if (AutoUseBuffItems.isAutoPorata && GameCanvas.gameTick % 10 == 0) {
         switch (petStatusAfterFusion) {
            case 0:
               if (Char.myPetz().petStatus != 0) {
                  Service.gI().petStatus((byte)0);
               }
               break;
            case 1:
               if (Char.myPetz().petStatus != 1) {
                  Service.gI().petStatus((byte)1);
               }
               break;
            case 2:
               if (Char.myPetz().petStatus != 2) {
                  Service.gI().petStatus((byte)2);
               }
               break;
            case 3:
               if (Char.myPetz().petStatus != 3) {
                  Service.gI().petStatus((byte)3);
               }
         }
      }
   }

   public static void teleportTo(int x, int y) {
      Char.myCharz().cx = x;
      Char.myCharz().cy = y;
      Service.gI().charMove();
      Char.myCharz().cx = x;
      Char.myCharz().cy = y + 1;
      Service.gI().charMove();
      Char.myCharz().cx = x;
      Char.myCharz().cy = y;
      Service.gI().charMove();
   }
}
