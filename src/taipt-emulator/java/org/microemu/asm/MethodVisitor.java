package org.microemu.asm;

public interface MethodVisitor {
   void visitTypeInsn(int opcode, String type) throws Throwable;

   void visitFrame(int type, int nLocal, Object[] local, int nStack, Object[] stack);

   void visitLocalVariable(String name, String desc, String signature, Label start, Label end, int index);

   void visitAttribute(Attribute attr);

   void visitVarInsn(int opcode, int varIndex);

   void visitIntInsn(int opcode, int operand);

   void visitMultiANewArrayInsn(String desc, int dims);

   void visitInsn(int opcode);

   AnnotationVisitor visitParameterAnnotation(int parameter, String desc, boolean visible);

   void visitLdcInsn(Object cst);

   AnnotationVisitor visitAnnotation(String desc, boolean visible);

   void visitTableSwitchInsn(int min, int max, Label dflt, Label[] labels);

   void visitFieldInsn(int opcode, String owner, String name, String desc);

   void visitJumpInsn(int opcode, Label label);

   void visitLineNumber(int line, Label start);

   void visitLookupSwitchInsn(Label dflt, int[] keys, Label[] labels);

   void visitLabel(Label label) throws Throwable;

   AnnotationVisitor visitAnnotationDefault();

   void visitTryCatchBlock(Label start, Label end, Label handler, String type);

   void visitEnd();

   void visitIincInsn(int varIndex, int increment);

   void visitMaxs(int maxStack, int maxLocals);

   void visitMethodInsn(int opcode, String owner, String name, String desc) throws Throwable;

   void visitCode();
}
