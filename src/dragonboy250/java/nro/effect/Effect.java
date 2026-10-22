package nro.effect;

import java.io.InputStream;
import nro.gfx.mGraphics;
import nro.mod.auto.ReduceGraphics;
import nro.model.Char;
import nro.net.Service;
import nro.util.MyVector;
import nro.util.Res;
import nro.util.mSystem;

public final class Effect {
   public static MyVector vEffData = new MyVector("vEffData");
   public static MyVector vLastEff = new MyVector("vLastEff");
   public static MyVector vNewEff = new MyVector("vNewEff");
   public static MyVector vDownloadEff = new MyVector("vdowloadEff");
   public boolean isPaint = true;
   public int isStand = 0;
   public int trans = 0;
   public long timeStop = 0L;
   public int[] framesEff42 = new int[]{0, 0, 0, 0, 0, 1, 1, 1, 1, 1};
   public int[] framesEff43 = new int[]{2, 2, 2, 2, 2, 3, 3, 3, 3, 3};
   public int[] framesEff44 = new int[]{4, 4, 4, 4, 4, 5, 5, 5, 5, 5};
   public int[] framesEff45 = new int[]{6, 6, 6, 6, 6, 7, 7, 7, 7, 7};
   public int[] framesEff46 = new int[]{8, 8, 8, 8, 8, 9, 9, 9, 9, 9};
   public boolean isGetTime = false;
   public int indexTo;
   public Char c;
   public int typeEff;
   public int indexFrom;
   public int effId;
   public int t;
   public int y;
   public int layer;
   public boolean isNearPlayer;
   public int tLoopCount;
   public int currFrame;
   public int x;
   public int loop;
   public short[] data;
   public int tLoop;

   public static EffectData getEffDataById(int id) {
      for (int i = 0; i < vEffData.size(); i++) {
         EffectData effectdata;
         if ((effectdata = (EffectData)vEffData.elementAt(i)).ID == id) {
            return effectdata;
         }
      }

      return null;
   }

   public final void paintUnderBackground(mGraphics g, int xLayer, int yLayer) {
      if (this.isPaintz() && getEffDataById(this.effId).img != null) {
         getEffDataById(this.effId).paintFrame(g, this.currFrame, this.x + xLayer, this.y + yLayer, this.trans, this.layer);
      }
   }

   public final void update() {
      try {
         if (this.effId >= 42 && this.effId <= 46) {
            if (this.effId == 42) {
               this.currFrame = this.framesEff42[this.t];
            }

            if (this.effId == 43) {
               this.currFrame = this.framesEff43[this.t];
            }

            if (this.effId == 44) {
               this.currFrame = this.framesEff44[this.t];
            }

            if (this.effId == 45) {
               this.currFrame = this.framesEff45[this.t];
            }

            if (this.effId == 46) {
               this.currFrame = this.framesEff46[this.t];
            }

            this.t++;
            if (this.t > this.framesEff42.length - 1) {
               this.t = 0;
            }

            return;
         }

         if (getEffDataById(this.effId) == null) {
            return;
         }

         if (getEffDataById(this.effId).img == null) {
            return;
         }

         if (this.typeEff == 5) {
            EffectData effectdata = getEffDataById(this.effId);
            int i = this.c.statusMe;
            EffectData effectdata1 = effectdata;
            if (i >= effectdata1.anim_data.length) {
               i = 0;
            }

            this.data = effectdata1.anim_data[i] == null ? new short[1] : effectdata1.anim_data[i];
         } else {
            this.data = getEffDataById(this.effId).arrFrame;
         }

         if (this.data != null) {
            if (!this.isGetTime) {
               this.isGetTime = true;
               int j;
               if ((j = this.data.length - 1) > 0 && this.typeEff != 1) {
                  this.t = Res.random(0, j);
               }

               if (this.typeEff == 0) {
                  this.t = Res.random(this.indexFrom, this.indexTo);
               }
            }

            switch (this.typeEff) {
               case 0:
                  if (Res.inRect(this.x - 50, this.y - 50, 100, 100, Char.myCharz().cx, Char.myCharz().cy) && this.t > this.indexFrom && this.t < this.indexTo) {
                     if (this.t < this.indexTo) {
                        this.t = this.indexTo;
                     }

                     this.isNearPlayer = true;
                  }

                  if (!this.isNearPlayer) {
                     this.t++;
                     if (this.t == this.indexTo) {
                        this.t = this.indexFrom;
                     }
                  } else if (this.t < this.data.length) {
                     this.t++;
                  }
                  break;
               case 1:
               case 3:
                  if (this.t < this.data.length) {
                     this.t++;
                  }
                  break;
               case 2:
                  if (this.t < this.data.length) {
                     this.t++;
                  }

                  this.tLoopCount++;
                  if (this.tLoopCount == this.tLoop) {
                     this.tLoopCount = 0;
                     this.trans = Res.random(0, 2);
                  }
                  break;
               case 4:
                  this.x = this.c.cx;
                  this.y = this.c.cy;
                  if (this.t < this.data.length) {
                     this.t++;
                  }
                  break;
               case 5:
                  this.trans = this.c.cdir == 1 ? 0 : 1;
                  if (this.c.cdir == 1) {
                     this.x = this.c.cx - 15;
                  } else {
                     this.x = this.c.cx + 15;
                  }

                  if (this.c.isMonkey == 0) {
                     this.y = this.c.cy - 25;
                  } else {
                     this.y = this.c.cy - 35;
                  }

                  if (this.t < this.data.length) {
                     this.t++;
                  }
            }

            if (this.t <= this.data.length - 1) {
               this.currFrame = this.data[this.t];
            }
         }

         if (this.t < this.data.length - 1) {
            this.isPaint = true;
            return;
         }

         if (this.typeEff == 0 || this.typeEff == 3) {
            this.isPaint = false;
         }

         if (this.tLoop == -1) {
            EffecMn.vEff.removeElement(this);
         }

         if (this.typeEff == 2) {
            this.t = 0;
            return;
         }

         if (this.typeEff == 1 && this.loop == 1) {
            this.isPaint = false;
         }

         if (this.typeEff == 4 || this.typeEff == 5) {
            if (this.loop == -1) {
               this.t = 0;
               return;
            }

            this.tLoopCount++;
            if (this.tLoopCount == this.tLoop) {
               this.tLoopCount = 0;
               this.loop--;
               this.t = 0;
               if (this.loop == 0) {
                  this.c.removeEffChar(0, this.effId);
               }
            }

            return;
         }

         this.isNearPlayer = false;
         if (this.loop == -1) {
            this.tLoopCount++;
            this.t = 0;
            if (this.tLoopCount == this.tLoop) {
               this.tLoopCount = 0;
               if (this.tLoop > 1) {
                  this.trans = Res.random(0, 2);
                  return;
               }
            }
         } else {
            this.tLoopCount++;
            this.t = 0;
            if (this.tLoopCount == this.tLoop) {
               this.tLoopCount = 0;
               this.loop--;
               if (this.loop == 0) {
                  EffecMn.vEff.removeElement(this);
                  return;
               }
            }
         }
      } catch (Exception exception) {
         System.out.println("err  Effect.update: " + this.effId + "  " + this.typeEff);
         exception.printStackTrace();
         EffecMn.vEff.removeElement(this);
      }
   }

   public Effect() {
   }

   public static void removeEffData(int id) {
      for (int i = 0; i < vEffData.size(); i++) {
         EffectData effectdata;
         if ((effectdata = (EffectData)vEffData.elementAt(i)).ID == id) {
            vEffData.removeElement(effectdata);
            return;
         }
      }
   }

   public static void addEffData(Char eff) {
      for (int i = 0; i < 1799; i++) {
         eff.removeEffChar(0, i + 201);
      }

      if (eff.bag >= 201 && eff.bag < 2000) {
         Effect effect;
         (effect = new Effect(eff.bag, eff, 2, -1, 10, (byte)1)).typeEff = 5;
         eff.addEffChar(effect);
      }
   }

   public final void paint(mGraphics g) {
      if (!ReduceGraphics.enabled) {
         if (this.isPaintz() && getEffDataById(this.effId) != null && getEffDataById(this.effId).img != null) {
            try {
               getEffDataById(this.effId).paintFrame(g, this.currFrame, this.x, this.y, this.trans, this.layer);
               return;
            } catch (Exception exception) {
               Res.outz("Effect " + this.effId + " err at frame " + this.currFrame + " vitri " + this.x + "_" + this.y + "   " + this.layer);
               exception.printStackTrace();
            }
         }
      }
   }

   public boolean isPaintz() {
      return this.isPaint;
   }

   public Effect(int id, int posX, int posY, int layerIndex, int loopCount, int loopDelay) {
      this.x = posX;
      this.y = posY;
      this.effId = id;
      this.layer = layerIndex;
      this.loop = loopCount;
      this.tLoop = loopDelay;
      if (getEffDataById(id) == null) {
         EffectData effectdata;
         (effectdata = new EffectData()).ID = id;
         if (id >= 42 && id <= 46) {
            id = 106;
         }

         String s = "/x" + mGraphics.zoomLevel + "/effectdata/" + id + "/data";
         InputStream inputstream = null;

         try {
            inputstream = FireWorkMn.loadResourceStream(s);
         } catch (Exception exception) {
         }

         if (inputstream == null) {
            Service.gI().getEffData((short)id);
         } else {
            if (id > 100 && id < 200) {
               effectdata.readData2(s);
            } else {
               effectdata.readData(s);
            }

            effectdata.img = mSystem.load("/effectdata/" + id + "/img.png");
         }

         vEffData.addElement(effectdata);
         if (vLastEff.size() > 20) {
            removeEffData(Integer.parseInt((String)vLastEff.elementAt(0)));
            vLastEff.removeElementAt(0);
         }

         vLastEff.addElement(String.valueOf(this.effId));
      }

      this.indexFrom = -1;
      this.indexTo = -1;
      if (id == 78) {
         this.typeEff = 5;
      } else {
         this.typeEff = 1;
      }

      if (!isExistNewEff(String.valueOf(this.effId))) {
         vNewEff.addElement(String.valueOf(this.effId));
      }
   }

   public static boolean isExistNewEff(String id) {
      for (int i = 0; i < vNewEff.size(); i++) {
         if (((String)vNewEff.elementAt(i)).equals(id)) {
            return true;
         }
      }

      return false;
   }

   public Effect(int id, Char owner, int layerIndex, int loopCount, int loopDelay, byte standType) {
      this.c = owner;
      this.effId = id;
      this.layer = layerIndex;
      this.loop = loopCount;
      this.tLoop = loopDelay;
      this.isStand = standType;
      if (getEffDataById(id) == null) {
         EffectData effectdata;
         (effectdata = new EffectData()).ID = id;
         if (id >= 42 && id <= 46) {
            id = 106;
         }

         String s = "/x" + mGraphics.zoomLevel + "/effectdata/" + id + "/data";
         InputStream inputstream = null;

         try {
            inputstream = FireWorkMn.loadResourceStream(s);
         } catch (Exception exception) {
         }

         if (inputstream == null) {
            Service.gI().getEffData((short)id);
         } else {
            if (id > 100 && id < 200) {
               effectdata.readData2(s);
            } else {
               effectdata.readData(s);
            }

            effectdata.img = mSystem.load("/effectdata/" + id + "/img.png");
         }

         vEffData.addElement(effectdata);
      }

      this.indexFrom = -1;
      this.indexTo = -1;
      this.trans = -1;
      this.typeEff = 4;
      if (id == 78) {
         this.typeEff = 5;
      }
   }
}
