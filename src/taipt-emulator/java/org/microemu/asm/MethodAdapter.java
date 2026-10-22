package org.microemu.asm;

public class MethodAdapter implements MethodVisitor {
   public MethodVisitor mv;

   @Override
   public void visitMultiANewArrayInsn(String desc, int dims) {
      this.mv.visitMultiANewArrayInsn(desc, dims);
   }

   @Override
   public void visitFrame(int type, int nLocal, Object[] local, int nStack, Object[] stack) {
      this.mv.visitFrame(type, nLocal, local, nStack, stack);
   }

   @Override
   public void visitVarInsn(int opcode, int varIndex) {
      this.mv.visitVarInsn(opcode, varIndex);
   }

   @Override
   public void visitTypeInsn(int opcode, String type) throws Throwable {
      this.mv.visitTypeInsn(opcode, type);
   }

   @Override
   public void visitLookupSwitchInsn(Label dflt, int[] keys, Label[] labels) {
      this.mv.visitLookupSwitchInsn(dflt, keys, labels);
   }

   @Override
   public AnnotationVisitor visitParameterAnnotation(int parameter, String desc, boolean visible) {
      return this.mv.visitParameterAnnotation(parameter, desc, visible);
   }

   @Override
   public void visitLdcInsn(Object cst) {
      this.mv.visitLdcInsn(cst);
   }

   @Override
   public void visitMethodInsn(int opcode, String owner, String name, String desc) throws Throwable {
      this.mv.visitMethodInsn(opcode, owner, name, desc);
   }

   @Override
   public void visitIincInsn(int varIndex, int increment) {
      this.mv.visitIincInsn(varIndex, increment);
   }

   @Override
   public AnnotationVisitor visitAnnotationDefault() {
      return this.mv.visitAnnotationDefault();
   }

   @Override
   public void visitAttribute(Attribute attr) {
      this.mv.visitAttribute(attr);
   }

   @Override
   public void visitLocalVariable(String name, String desc, String signature, Label start, Label end, int index) {
      this.mv.visitLocalVariable(name, desc, signature, start, end, index);
   }

   @Override
   public void visitEnd() {
      this.mv.visitEnd();
   }

   @Override
   public void visitTableSwitchInsn(int min, int max, Label dflt, Label[] labels) {
      this.mv.visitTableSwitchInsn(min, max, dflt, labels);
   }

   public MethodAdapter(MethodVisitor methodVisitor) {
      this.mv = methodVisitor;
   }

   @Override
   public void visitMaxs(int maxStack, int maxLocals) {
      this.mv.visitMaxs(maxStack, maxLocals);
   }

   @Override
   public void visitFieldInsn(int opcode, String owner, String name, String desc) {
      this.mv.visitFieldInsn(opcode, owner, name, desc);
   }

   @Override
   public AnnotationVisitor visitAnnotation(String desc, boolean visible) {
      return this.mv.visitAnnotation(desc, visible);
   }

   @Override
   public void visitLineNumber(int line, Label start) {
      this.mv.visitLineNumber(line, start);
   }

   @Override
   public void visitInsn(int opcode) {
      this.mv.visitInsn(opcode);
   }

   @Override
   public void visitCode() {
      this.mv.visitCode();
   }

   @Override
   public void visitTryCatchBlock(Label start, Label end, Label handler, String type) {
      this.mv.visitTryCatchBlock(start, end, handler, type);
   }

   @Override
   public void visitIntInsn(int opcode, int operand) {
      this.mv.visitIntInsn(opcode, operand);
   }

   @Override
   public void visitLabel(Label label) throws Throwable {
      this.mv.visitLabel(label);
   }

   @Override
   public void visitJumpInsn(int opcode, Label label) {
      this.mv.visitJumpInsn(opcode, label);
   }
}
