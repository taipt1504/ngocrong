package nro.util;

import java.util.Vector;

public class MyVector extends Vector {
   public String name;

   public synchronized void removeAllElements() {
      super.removeAllElements();
   }

   public synchronized boolean removeElement(Object o) {
      return super.removeElement(o);
   }

   public synchronized void addElement(Object o) {
      if (this.size() > 1000) {
         System.out.println("||||||||||||||||||||||||||||||||||||||||||||" + this.name + " num= " + this.size());
      }

      super.addElement(o);
   }

   public MyVector() {
   }

   public synchronized void insertElementAt(Object o, int i) {
      if (this.size() > 1000) {
         System.out.println("||||||||||||||||||||||||||||||||||||||||||||" + this.name + " num= " + this.size());
      }

      super.insertElementAt(o, i);
   }

   public MyVector(String vectorName) {
      this.name = vectorName;
   }

   public synchronized void removeElementAt(int index) {
      super.removeElementAt(index);
   }
}
