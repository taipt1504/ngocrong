package org.microemu;

public class MIDletEntry {
   public String name;
   public Class midletClass;

   public String getName() {
      return this.name;
   }

   public MIDletEntry(String entryName, Class entryClass) {
      this.name = entryName;
      this.midletClass = entryClass;
   }

   public Class getMIDletClass() {
      return this.midletClass;
   }
}
