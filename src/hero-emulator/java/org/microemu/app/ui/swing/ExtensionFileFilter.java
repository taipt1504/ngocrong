package org.microemu.app.ui.swing;

import java.io.File;
import java.util.Hashtable;
import javax.swing.filechooser.FileFilter;

public class ExtensionFileFilter extends FileFilter {
   public Hashtable extensions = new Hashtable();
   public String description;

   public void addExtension(String extension) {
      this.extensions.put(extension.toLowerCase(), this);
   }

   @Override
   public boolean accept(File file) {
      if (file != null) {
         if (file.isDirectory()) {
            return true;
         }

         int i;
         String s;
         String s1 = file != null && (i = (s = file.getName()).lastIndexOf(46)) > 0 && i < s.length() - 1 ? s.substring(i + 1).toLowerCase() : null;
         s = s1;
         if (s1 != null && this.extensions.get(s) != null) {
            return true;
         }
      }

      return false;
   }

   @Override
   public String getDescription() {
      return this.description;
   }

   public ExtensionFileFilter(String filterDescription) {
      this.description = filterDescription;
   }
}
