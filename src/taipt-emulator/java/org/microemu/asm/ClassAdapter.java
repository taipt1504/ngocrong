package org.microemu.asm;

public class ClassAdapter implements ClassVisitor {
   public ClassVisitor cv;

   @Override
   public void visitAttribute(Attribute attr) {
      this.cv.visitAttribute(attr);
   }

   @Override
   public void visitEnd() {
      this.cv.visitEnd();
   }

   @Override
   public FieldVisitor visitField(int access, String name, String desc, String signature, Object value) {
      return this.cv.visitField(access, name, desc, signature, value);
   }

   @Override
   public void visitSource(String source, String debug) {
      this.cv.visitSource(source, debug);
   }

   @Override
   public void visitInnerClass(String name, String outerName, String innerName, int access) {
      this.cv.visitInnerClass(name, outerName, innerName, access);
   }

   @Override
   public void visitOuterClass(String owner, String name, String desc) {
      this.cv.visitOuterClass(owner, name, desc);
   }

   public ClassAdapter(ClassVisitor classVisitor) {
      this.cv = classVisitor;
   }

   @Override
   public void visit(int version, int access, String name, String signature, String superName, String[] interfaces) throws Throwable {
      this.cv.visit(version, access, name, signature, superName, interfaces);
   }

   @Override
   public AnnotationVisitor visitAnnotation(String desc, boolean visible) {
      return this.cv.visitAnnotation(desc, visible);
   }

   @Override
   public MethodVisitor visitMethod(int access, String name, String desc, String signature, String[] exceptions) {
      return this.cv.visitMethod(access, name, desc, signature, exceptions);
   }
}
