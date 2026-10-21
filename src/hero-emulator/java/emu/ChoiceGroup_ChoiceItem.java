package emu;

import javax.microedition.lcdui.ChoiceGroup;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class ChoiceGroup_ChoiceItem extends ImageStringItem {
   public final ChoiceGroup this$0;
   public Font font;
   public boolean selected;
   public Image box;

   @Override
   public int getHeight() {
      int i = 0;
      if (this.box != null) {
         i = this.box.getHeight();
      }

      if (this.img != null && this.img.getHeight() > i) {
         i = this.img.getHeight();
      }

      if (this.stringComponent.getHeight() > i) {
         i = this.stringComponent.getHeight();
      }

      return i;
   }

   public ChoiceGroup_ChoiceItem(ChoiceGroup choiceGroup, String label, Image image, String text) {
      super((String)null, image, text);
      this.this$0 = choiceGroup;
      this.setSelectedState(false);
      this.font = Font.getDefaultFont();
   }

   @Override
   public final void setImage(Image image) {
      this.img = image;
      int i = 0;
      if (this.box != null) {
         i = 0 + this.box.getWidth();
      }

      if (this.img != null) {
         i += image.getWidth();
      }

      if (i > 0) {
         i += 2;
      }

      this.stringComponent.setWidthDecreaser(i);
   }

   public final void setSelectedState(boolean state) {
      this.selected = state;
      if (this.this$0.choiceType != 3 && this.this$0.choiceType != 4) {
         this.box = 1 == this.this$0.choiceType
            ? (state ? ChoiceGroup.access$000() : ChoiceGroup.access$100())
            : (state ? ChoiceGroup.access$200() : ChoiceGroup.access$300());
      }
   }

   @Override
   public int paint(Graphics g) {
      if (this.stringComponent == null) {
         return 0;
      }

      int i = 0;
      if (this.box != null) {
         g.drawImage(this.box, 0, 0, 20);
         if (this.img != null) {
            i = this.box.getWidth();
            g.translate(this.box.getWidth(), 0);
         } else {
            i = this.box.getWidth() + 2;
            g.translate(this.box.getWidth() + 2, 0);
         }
      }

      if (this.img != null) {
         i += this.img.getWidth() + 2;
         g.drawImage(this.img, 0, 0, 20);
         g.translate(this.img.getWidth() + 2, 0);
      }

      int j = this.stringComponent.paint(g);
      if (i != 0) {
         g.translate(-i, 0);
      }

      return j;
   }
}
