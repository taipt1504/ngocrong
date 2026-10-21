package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/MethodVisitor.class */
public interface MethodVisitor {
    void visitTypeInsn(int i, String str) throws Throwable;

    void visitFrame(int i, int i2, Object[] objArr, int i3, Object[] objArr2);

    void visitLocalVariable(String str, String str2, String str3, ct ctVar, ct ctVar2, int i);

    void visitAttribute(ch chVar);

    void visitVarInsn(int i, int i2);

    void visitIntInsn(int i, int i2);

    void visitMultiANewArrayInsn(String str, int i);

    void visitInsn(int i);

    AnnotationVisitor visitParameterAnnotation(int i, String str, boolean z);

    void visitLdcInsn(Object obj);

    AnnotationVisitor visitAnnotation(String str, boolean z);

    void visitTableSwitchInsn(int i, int i2, ct ctVar, ct[] ctVarArr);

    void visitFieldInsn(int i, String str, String str2, String str3);

    void visitJumpInsn(int i, ct ctVar);

    void visitLineNumber(int i, ct ctVar);

    void visitLookupSwitchInsn(ct ctVar, int[] iArr, ct[] ctVarArr);

    void visitLabel(ct ctVar) throws Throwable;

    AnnotationVisitor visitAnnotationDefault();

    void visitTryCatchBlock(ct ctVar, ct ctVar2, ct ctVar3, String str);

    void visitEnd();

    void visitIincInsn(int i, int i2);

    void visitMaxs(int i, int i2);

    void visitMethodInsn(int i, String str, String str2, String str3) throws Throwable;

    void visitCode();
}
