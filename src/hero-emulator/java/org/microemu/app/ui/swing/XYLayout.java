package org.microemu.app.ui.swing;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.LayoutManager2;
import java.awt.Rectangle;
import java.util.Hashtable;

public class XYLayout implements LayoutManager2 {
   public static XYConstraints defaultConstraints = new XYConstraints();
   public Hashtable info = new Hashtable();
   public int width;
   public int height;

   @Override
   public Dimension maximumLayoutSize(Container target) {
      return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
   }

   public Dimension getLayoutSize(Container target, boolean doPreferred) {
      Dimension dimension = new Dimension(0, 0);
      if (this.width <= 0 || this.height <= 0) {
         int i = target.getComponentCount();

         for (int j = 0; j < i; j++) {
            Component component;
            if ((component = target.getComponent(j)).isVisible()) {
               Rectangle rectangle = this.getComponentBounds(component, doPreferred);
               dimension.width = Math.max(dimension.width, rectangle.x + rectangle.width);
               dimension.height = Math.max(dimension.height, rectangle.y + rectangle.height);
            }
         }
      }

      if (this.width > 0) {
         dimension.width = this.width;
      }

      if (this.height > 0) {
         dimension.height = this.height;
      }

      Insets insets = target.getInsets();
      dimension.width = dimension.width + insets.left + insets.right;
      dimension.height = dimension.height + insets.top + insets.bottom;
      return dimension;
   }

   @Override
   public void invalidateLayout(Container target) {
   }

   @Override
   public void removeLayoutComponent(Component component) {
      this.info.remove(component);
   }

   public int getWidth() {
      return this.width;
   }

   public XYLayout(int layoutWidth, int layoutHeight) {
      this.width = layoutWidth;
      this.height = layoutHeight;
   }

   public Rectangle getComponentBounds(Component component, boolean doPreferred) {
      XYConstraints xyconstraints;
      if ((xyconstraints = (XYConstraints)this.info.get(component)) == null) {
         xyconstraints = defaultConstraints;
      }

      Rectangle rectangle;
      if ((rectangle = new Rectangle(xyconstraints.x, xyconstraints.y, xyconstraints.width, xyconstraints.height)).width <= 0 || rectangle.height <= 0) {
         Dimension dimension = doPreferred ? component.getPreferredSize() : component.getMinimumSize();
         if (rectangle.width <= 0) {
            rectangle.width = dimension.width;
         }

         if (rectangle.height <= 0) {
            rectangle.height = dimension.height;
         }
      }

      return rectangle;
   }

   public int getHeight() {
      return this.height;
   }

   @Override
   public void layoutContainer(Container target) {
      Insets insets = target.getInsets();
      int i = target.getComponentCount();

      for (int j = 0; j < i; j++) {
         Component component;
         if ((component = target.getComponent(j)).isVisible()) {
            Rectangle rectangle = this.getComponentBounds(component, true);
            component.setBounds(insets.left + rectangle.x, insets.top + rectangle.y, rectangle.width, rectangle.height);
         }
      }
   }

   @Override
   public void addLayoutComponent(Component component, Object constraints) {
      if (constraints instanceof XYConstraints) {
         this.info.put(component, constraints);
      }
   }

   public void setHeight(int layoutHeight) {
      this.height = layoutHeight;
   }

   @Override
   public Dimension preferredLayoutSize(Container target) {
      return this.getLayoutSize(target, true);
   }

   @Override
   public String toString() {
      return "XYLayout[width=" + this.width + ",height=" + this.height + "]";
   }

   @Override
   public void addLayoutComponent(String name, Component component) {
   }

   @Override
   public float getLayoutAlignmentX(Container target) {
      return 0.5F;
   }

   public XYLayout() {
   }

   @Override
   public Dimension minimumLayoutSize(Container target) {
      return this.getLayoutSize(target, false);
   }

   public void setWidth(int layoutWidth) {
      this.width = layoutWidth;
   }

   @Override
   public float getLayoutAlignmentY(Container target) {
      return 0.5F;
   }
}
