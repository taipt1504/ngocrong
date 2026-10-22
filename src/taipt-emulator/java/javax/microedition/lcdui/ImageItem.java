package javax.microedition.lcdui;

public class ImageItem extends Item {
   public static final int LAYOUT_CENTER = 3;
   public static final int LAYOUT_NEWLINE_BEFORE = 256;
   public static final int LAYOUT_NEWLINE_AFTER = 512;
   public static final int LAYOUT_LEFT = 1;
   public static final int LAYOUT_DEFAULT = 0;
   public static final int LAYOUT_RIGHT = 2;
   public int appearanceMode;
   public Image img;
   public String altText;

   public ImageItem(String label, Image image, int imageLayout, String alternateText) {
      this(label, image, imageLayout, alternateText, 0);
   }

   @Override
   public int getHeight() {
      return this.img == null ? super.getHeight() : super.getHeight() + this.img.getHeight();
   }

   @Override
   public int traverse(int gameKeyCode, int top, int bottom, boolean action) {
      Font font = Font.getDefaultFont();
      if (gameKeyCode == 1) {
         if (top > 0) {
            return top % font.getHeight() == 0 ? -font.getHeight() : -(top % font.getHeight());
         } else {
            return Integer.MAX_VALUE;
         }
      } else if (gameKeyCode == 6) {
         if (bottom < this.getHeight()) {
            return this.getHeight() - bottom < font.getHeight() ? this.getHeight() - bottom : font.getHeight();
         } else {
            return Integer.MAX_VALUE;
         }
      } else {
         return 0;
      }
   }

   public Image getImage() {
      return this.img;
   }

   public void setAltText(String text) {
      this.altText = text;
   }

   public ImageItem(String label, Image image, int imageLayout, String alternateText, int appearance) {
      super(label);
      this.setLayout(imageLayout);
      if (appearance != 0 && appearance != 1 && appearance != 2) {
         throw new IllegalArgumentException();
      }

      this.setImage(image);
      this.altText = alternateText;
      this.appearanceMode = appearance;
   }

   public int getAppearanceMode() {
      return this.appearanceMode;
   }

   @Override
   public int paint(Graphics g) {
      super.paintContent(g);
      if (this.img != null) {
         g.translate(0, super.getHeight());
         if (this.layout == 0 || this.layout == 1) {
            g.drawImage(this.img, 0, 0, 20);
         } else if (this.layout == 2) {
            g.drawImage(this.img, this.owner.getWidth(), 0, 24);
         } else if (this.layout == 3) {
            g.drawImage(this.img, this.owner.getWidth() / 2, 0, 17);
         } else {
            g.drawImage(this.img, 0, 0, 20);
         }

         g.translate(0, -super.getHeight());
      }

      return this.getHeight();
   }

   public void setImage(Image image) {
      if (image != null && image.isMutable()) {
         image = Image.createImage(image);
      }

      this.img = image;
      this.repaint();
   }

   @Override
   public void setLayout(int newLayout) {
      super.setLayout(newLayout);
   }

   public String getAltText() {
      return this.altText;
   }

   @Override
   public int getLayout() {
      return super.getLayout();
   }
}
