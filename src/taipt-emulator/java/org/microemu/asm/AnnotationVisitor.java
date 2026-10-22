package org.microemu.asm;

public interface AnnotationVisitor {
   void visitEnum(String name, String desc, String value);

   AnnotationVisitor visitArray(String name);

   void visitEnd();

   void visit(String name, Object value);

   AnnotationVisitor visitAnnotation(String name, String desc);
}
