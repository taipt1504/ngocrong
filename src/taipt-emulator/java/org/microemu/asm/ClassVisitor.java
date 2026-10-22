package org.microemu.asm;

public interface ClassVisitor {
   void visitEnd();

   void visitSource(String source, String debug);

   void visitOuterClass(String owner, String methodName, String desc);

   AnnotationVisitor visitAnnotation(String desc, boolean visible);

   FieldVisitor visitField(int access, String fieldName, String desc, String signature, Object value);

   void visit(int classVersion, int access, String className, String signature, String superClassName, String[] interfaceNames) throws Throwable;

   void visitAttribute(Attribute attr);

   void visitInnerClass(String innerClassName, String outerName, String innerName, int access);

   MethodVisitor visitMethod(int access, String name, String desc, String signature, String[] exceptions);
}
