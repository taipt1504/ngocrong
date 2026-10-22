package nro.effect;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.gfx.ImageInfo;
import nro.gfx.mGraphics;
import nro.util.Res;
import nro.util.StaticObj;

public final class EffectData {
   public short[][] anim_data = new short[16][];
   public int typeData = 0;
   public Frame[] frame;
   public short[] arrFrame;
   public ImageInfo[] imgInfo;
   public int ID;
   public int height;
   public int width;
   public Image img;

   public void readhd(DataInputStream dis) {
      short short1 = 0;
      short short2 = 0;
      int i = 0;
      int j = 0;

      try {
         byte b0 = dis.readByte();
         this.imgInfo = new ImageInfo[b0];

         for (int k = 0; k < b0; k++) {
            this.imgInfo[k] = new ImageInfo();
            this.imgInfo[k].ID = dis.readByte();
            this.imgInfo[k].x0 = (short)dis.readUnsignedByte();
            this.imgInfo[k].y0 = (short)dis.readUnsignedByte();
            this.imgInfo[k].w = (short)dis.readUnsignedByte();
            this.imgInfo[k].h = (short)dis.readUnsignedByte();
         }

         short short3 = dis.readShort();
         this.frame = new Frame[short3];

         for (int l = 0; l < this.frame.length; l++) {
            this.frame[l] = new Frame();
            short3 = dis.readByte();
            this.frame[l].dx = new short[short3];
            this.frame[l].dy = new short[short3];
            this.frame[l].idImg = new byte[short3];

            for (int i1 = 0; i1 < short3; i1++) {
               this.frame[l].dx[i1] = dis.readShort();
               this.frame[l].dy[i1] = dis.readShort();
               this.frame[l].idImg[i1] = dis.readByte();
               if (l == 0) {
                  if (short1 > this.frame[l].dx[i1]) {
                     short1 = this.frame[l].dx[i1];
                  }

                  if (short2 > this.frame[l].dy[i1]) {
                     short2 = this.frame[l].dy[i1];
                  }

                  if (i < this.frame[l].dx[i1] + this.imgInfo[this.frame[l].idImg[i1]].w) {
                     i = this.frame[l].dx[i1] + this.imgInfo[this.frame[l].idImg[i1]].w;
                  }

                  if (j < this.frame[l].dy[i1] + this.imgInfo[this.frame[l].idImg[i1]].h) {
                     j = this.frame[l].dy[i1] + this.imgInfo[this.frame[l].idImg[i1]].h;
                  }

                  this.width = i - short1;
                  this.height = j - short2;
               }
            }
         }

         this.arrFrame = new short[dis.readShort()];

         for (int j1 = 0; j1 < this.arrFrame.length; j1++) {
            this.arrFrame[j1] = dis.readShort();
         }
      } catch (Exception exception) {
      }
   }

   public void readData(DataInputStream iss) {
      int i = 0;
      short short1 = 0;
      int j = 0;
      int k = 0;

      try {
         short short2 = iss.readByte();
         Res.outz("small num= " + short2);
         this.imgInfo = new ImageInfo[short2];

         for (int l = 0; l < short2; l++) {
            this.imgInfo[l] = new ImageInfo();
            this.imgInfo[l].ID = iss.readByte();
            this.imgInfo[l].x0 = (short)iss.readUnsignedByte();
            this.imgInfo[l].y0 = (short)iss.readUnsignedByte();
            this.imgInfo[l].w = (short)iss.readUnsignedByte();
            this.imgInfo[l].h = (short)iss.readUnsignedByte();
         }

         short short4 = iss.readShort();
         this.frame = new Frame[short4];

         for (int i1 = 0; i1 < short4; i1++) {
            this.frame[i1] = new Frame();
            byte b0 = iss.readByte();
            this.frame[i1].dx = new short[b0];
            this.frame[i1].dy = new short[b0];
            this.frame[i1].idImg = new byte[b0];

            for (int j1 = 0; j1 < b0; j1++) {
               this.frame[i1].dx[j1] = iss.readShort();
               this.frame[i1].dy[j1] = iss.readShort();
               this.frame[i1].idImg[j1] = iss.readByte();
               if (i1 == 0) {
                  if (i > this.frame[i1].dx[j1]) {
                     i = this.frame[i1].dx[j1];
                  }

                  if (short1 > this.frame[i1].dy[j1]) {
                     short1 = this.frame[i1].dy[j1];
                  }

                  if (j < this.frame[i1].dx[j1] + this.imgInfo[this.frame[i1].idImg[j1]].w) {
                     j = this.frame[i1].dx[j1] + this.imgInfo[this.frame[i1].idImg[j1]].w;
                  }

                  if (k < this.frame[i1].dy[j1] + this.imgInfo[this.frame[i1].idImg[j1]].h) {
                     k = this.frame[i1].dy[j1] + this.imgInfo[this.frame[i1].idImg[j1]].h;
                  }

                  this.width = j - i;
                  this.height = k - short1;
               }
            }
         }

         short2 = iss.readShort();
         this.arrFrame = new short[short2];
         if (this.ID >= 201) {
            short[] ashort = new short[short2];
            i = 0;
            String s = "";
            boolean flag = false;

            for (int k1 = 0; k1 < short2; k1++) {
               short4 = iss.readShort();
               s = s + short4 + ",";
               this.arrFrame[k1] = short4;
               if (short4 + 500 >= 500) {
                  ashort[i++] = short4;
                  flag = true;
               } else {
                  short short3 = (short)Res.abs(short4 + 500);
                  this.anim_data[short3] = new short[i];
                  System.arraycopy(ashort, 0, this.anim_data[short3], 0, i);
                  i = 0;
               }
            }

            if (!flag) {
               this.anim_data[0] = new short[i];
               System.arraycopy(ashort, 0, this.anim_data[0], 0, i);
            } else {
               for (int i2 = 0; i2 < 16; i2++) {
                  if (this.anim_data[i2] == null) {
                     this.anim_data[i2] = this.anim_data[2];
                  }
               }
            }
         } else {
            for (int l1 = 0; l1 < short2; l1++) {
               this.arrFrame[l1] = iss.readShort();
            }
         }
      } catch (Exception exception) {
      }
   }

   public final void readData(byte[] data) {
      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(data);
      DataInputStream datainputstream = new DataInputStream(bytearrayinputstream);
      this.readData(datainputstream);
   }

   public final void readData2(String patch) {
      DataInputStream datainputstream;
      try {
         datainputstream = new DataInputStream(FireWorkMn.loadResourceStream(patch));
      } catch (Exception exception) {
         return;
      }

      this.readhd(datainputstream);
   }

   public void readMobNew(DataInputStream msg, byte typeread) {
      short short1 = 0;
      short short2 = 0;
      int i = 0;
      int j = 0;

      try {
         byte b0 = msg.readByte();
         this.imgInfo = new ImageInfo[b0];

         for (int k = 0; k < b0; k++) {
            this.imgInfo[k] = new ImageInfo();
            this.imgInfo[k].ID = msg.readByte();
            if (typeread == 1) {
               this.imgInfo[k].x0 = (short)msg.readUnsignedByte();
               this.imgInfo[k].y0 = (short)msg.readUnsignedByte();
            } else {
               this.imgInfo[k].x0 = msg.readShort();
               this.imgInfo[k].y0 = msg.readShort();
            }

            this.imgInfo[k].w = (short)msg.readUnsignedByte();
            this.imgInfo[k].h = (short)msg.readUnsignedByte();
         }

         short short3 = msg.readShort();
         this.frame = new Frame[short3];

         for (int l = 0; l < this.frame.length; l++) {
            this.frame[l] = new Frame();
            b0 = msg.readByte();
            this.frame[l].dx = new short[b0];
            this.frame[l].dy = new short[b0];
            this.frame[l].idImg = new byte[b0];

            for (int i1 = 0; i1 < b0; i1++) {
               this.frame[l].dx[i1] = msg.readShort();
               this.frame[l].dy[i1] = msg.readShort();
               this.frame[l].idImg[i1] = msg.readByte();
               if (l == 0) {
                  if (short1 > this.frame[l].dx[i1]) {
                     short1 = this.frame[l].dx[i1];
                  }

                  if (short2 > this.frame[l].dy[i1]) {
                     short2 = this.frame[l].dy[i1];
                  }

                  if (i < this.frame[l].dx[i1] + this.imgInfo[this.frame[l].idImg[i1]].w) {
                     i = this.frame[l].dx[i1] + this.imgInfo[this.frame[l].idImg[i1]].w;
                  }

                  if (j < this.frame[l].dy[i1] + this.imgInfo[this.frame[l].idImg[i1]].h) {
                     j = this.frame[l].dy[i1] + this.imgInfo[this.frame[l].idImg[i1]].h;
                  }

                  this.width = i - short1;
                  this.height = j - short2;
               }
            }
         }

         this.arrFrame = new short[msg.readShort()];

         for (int j1 = 0; j1 < this.arrFrame.length; j1++) {
            this.arrFrame[j1] = msg.readShort();
         }
      } catch (Exception exception) {
      }
   }

   public final void readData(String patch) {
      DataInputStream datainputstream;
      try {
         datainputstream = new DataInputStream(FireWorkMn.loadResourceStream(patch));
      } catch (Exception exception) {
         return;
      }

      this.readData(datainputstream);
   }

   public final void readDataNewBoss(byte[] data, byte typeread) {
      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(data);
      DataInputStream datainputstream = new DataInputStream(bytearrayinputstream);
      this.readMobNew(datainputstream, typeread);
   }

   public final void paintFrame(mGraphics g, int f, int x, int y, int trans, int layer) {
      if (this.frame != null && this.frame.length != 0) {
         Frame framex = this.frame[f];

         for (int i = 0; i < framex.dx.length; i++) {
            byte b0 = framex.idImg[i];
            EffectData effectdata = this;
            int j = 0;

            ImageInfo imageinfo;
            while (true) {
               if (j >= effectdata.imgInfo.length) {
                  imageinfo = null;
                  break;
               }

               if (effectdata.imgInfo[j].ID == b0) {
                  imageinfo = effectdata.imgInfo[j];
                  break;
               }

               j++;
            }

            ImageInfo imageinfo1 = imageinfo;

            try {
               if (trans == -1) {
                  g.drawRegion(this.img, imageinfo1.x0, imageinfo1.y0, imageinfo1.w, imageinfo1.h, 0, x + framex.dx[i], y + framex.dy[i], 0);
               } else if (trans == 0) {
                  g.drawRegion(
                     this.img,
                     imageinfo1.x0,
                     imageinfo1.y0,
                     imageinfo1.w,
                     imageinfo1.h,
                     0,
                     x + framex.dx[i],
                     y + framex.dy[i] - (layer < 4 && layer > 0 ? GameCanvas.transY : 0),
                     0
                  );
               } else if (trans == 1) {
                  g.drawRegion(
                     this.img,
                     imageinfo1.x0,
                     imageinfo1.y0,
                     imageinfo1.w,
                     imageinfo1.h,
                     2,
                     x - framex.dx[i],
                     y + framex.dy[i] - (layer < 4 && layer > 0 ? GameCanvas.transY : 0),
                     StaticObj.TOP_RIGHT
                  );
               } else if (trans == 2) {
                  g.drawRegion(
                     this.img,
                     imageinfo1.x0,
                     imageinfo1.y0,
                     imageinfo1.w,
                     imageinfo1.h,
                     7,
                     x - framex.dx[i],
                     y + framex.dy[i] - (layer < 4 && layer > 0 ? GameCanvas.transY : 0),
                     StaticObj.VCENTER_HCENTER
                  );
               }
            } catch (Exception exception) {
            }
         }
      }
   }
}
