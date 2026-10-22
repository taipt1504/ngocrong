package javax.microedition.lcdui;

public interface Choice {
   int MULTIPLE = 2;
   int EXCLUSIVE = 1;
   int TEXT_WRAP_ON = 1;
   int IMPLICIT = 3;
   int TEXT_WRAP_DEFAULT = 0;
   int POPUP = 4;
   int TEXT_WRAP_OFF = 2;

   Font getFont(int elementNum);

   void set(int elementNum, String stringPart, Image imagePart);

   String getString(int elementNum);

   void delete(int itemNum);

   void setFitPolicy(int policy);

   int getSelectedFlags(boolean[] selectedArray_return);

   boolean isSelected(int elementNum);

   int getSelectedIndex();

   void deleteAll();

   void insert(int elementNum, String stringPart, Image imagePart);

   int size();

   void setFont(int itemNum, Font font);

   void setSelectedIndex(int elementNum, boolean selected);

   int getFitPolicy();

   void setSelectedFlags(boolean[] selectedArray);

   int append(String stringPart, Image imagePart);

   Image getImage(int elementNum);
}
