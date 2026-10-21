package emu;

public interface FieldVisitor {
   void visitAttribute(Attribute attr);

   AnnotationVisitor visitAnnotation(String desc, boolean visible);
}
