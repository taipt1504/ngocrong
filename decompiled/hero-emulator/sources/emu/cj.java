package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cj.class */
public class cj implements cl {
    public /* synthetic */ cl cv;

    @Override // emu.cl
    public void visitAttribute(ch lllllllIIIlIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.cv.visitAttribute(lllllllIIIlIlII);
        }
    }

    @Override // emu.cl
    public void visitEnd() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.cv.visitEnd();
        }
    }

    @Override // emu.cl
    public co visitField(int llllllIlllIIllI, String llllllIlllIIlII, String llllllIlllIIIll, String llllllIllIllIll, Object llllllIllIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.cv.visitField(llllllIlllIIllI, llllllIlllIIlII, llllllIlllIIIll, llllllIllIllIll, llllllIllIllIlI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // emu.cl
    public void visitSource(String lllllllIIllIIIl, String lllllllIIllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.cv.visitSource(lllllllIIllIIIl, lllllllIIllIIII);
        }
    }

    @Override // emu.cl
    public void visitInnerClass(String lllllllIIIIlIll, String lllllllIIIIlIlI, String llllllIlllllllI, int lllllllIIIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.cv.visitInnerClass(lllllllIIIIlIll, lllllllIIIIlIlI, llllllIlllllllI, lllllllIIIIlIII);
        }
    }

    @Override // emu.cl
    public void visitOuterClass(String lllllllIIlIIlll, String lllllllIIlIIllI, String lllllllIIlIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.cv.visitOuterClass(lllllllIIlIIlll, lllllllIIlIIllI, lllllllIIlIIlIl);
        }
    }

    public cj(cl lllllllIlIIllIl) {
        this.cv = lllllllIlIIllIl;
    }

    @Override // emu.cl
    public void visit(int lllllllIlIIIIlI, int lllllllIlIIIIIl, String lllllllIlIIIIII, String lllllllIIllllll, String lllllllIIllIlll, String[] lllllllIIllllIl) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.cv.visit(lllllllIlIIIIlI, lllllllIlIIIIIl, lllllllIlIIIIII, lllllllIIllllll, lllllllIIllIlll, lllllllIIllllIl);
        }
    }

    @Override // emu.cl
    public AnnotationVisitor visitAnnotation(String lllllllIIIlllII, boolean lllllllIIIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.cv.visitAnnotation(lllllllIIIlllII, lllllllIIIllIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // emu.cl
    public MethodVisitor visitMethod(int llllllIllIIllII, String llllllIllIIlIll, String llllllIllIIlIlI, String llllllIllIIlIIl, String[] llllllIllIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.cv.visitMethod(llllllIllIIllII, llllllIllIIlIll, llllllIllIIlIlI, llllllIllIIlIIl, llllllIllIIlIII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
