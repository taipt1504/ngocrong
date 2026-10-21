package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cl.class */
public interface cl {
    void visitEnd();

    void visitSource(String str, String str2);

    void visitOuterClass(String str, String str2, String str3);

    AnnotationVisitor visitAnnotation(String str, boolean z);

    co visitField(int i, String str, String str2, String str3, Object obj);

    void visit(int i, int i2, String str, String str2, String str3, String[] strArr) throws Throwable;

    void visitAttribute(ch chVar);

    void visitInnerClass(String str, String str2, String str3, int i);

    MethodVisitor visitMethod(int i, String str, String str2, String str3, String[] strArr);
}
