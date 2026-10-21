package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/MethodAdapter.class */
public class MethodAdapter implements MethodVisitor {
    public /* synthetic */ MethodVisitor mv;

    @Override // emu.MethodVisitor
    public void visitMultiANewArrayInsn(String llllIllIllIlll, int llllIllIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitMultiANewArrayInsn(llllIllIllIlll, llllIllIllIllI);
        }
    }

    @Override // emu.MethodVisitor
    public void visitFrame(int lllllIIIlllllI, int lllllIIIllllIl, Object[] lllllIIIllllII, int lllllIIIlllIll, Object[] lllllIIIlllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitFrame(lllllIIIlllllI, lllllIIIllllIl, lllllIIIllllII, lllllIIIlllIll, lllllIIIlllIlI);
        }
    }

    @Override // emu.MethodVisitor
    public void visitVarInsn(int lllllIIIlIIIII, int lllllIIIIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitVarInsn(lllllIIIlIIIII, lllllIIIIlllll);
        }
    }

    @Override // emu.MethodVisitor
    public void visitTypeInsn(int lllllIIIIlIlll, String lllllIIIIlIllI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitTypeInsn(lllllIIIIlIlll, lllllIIIIlIllI);
        }
    }

    @Override // emu.MethodVisitor
    public void visitLookupSwitchInsn(ct llllIlllIIIIlI, int[] llllIlllIIIIIl, ct[] llllIlllIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitLookupSwitchInsn(llllIlllIIIIlI, llllIlllIIIIIl, llllIlllIIIIII);
        }
    }

    @Override // emu.MethodVisitor
    public AnnotationVisitor visitParameterAnnotation(int lllllIIlIlIlIl, String lllllIIlIlIlII, boolean lllllIIlIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.mv.visitParameterAnnotation(lllllIIlIlIlIl, lllllIIlIlIlII, lllllIIlIlIIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // emu.MethodVisitor
    public void visitLdcInsn(Object llllIllllIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitLdcInsn(llllIllllIIIlI);
        }
    }

    @Override // emu.MethodVisitor
    public void visitMethodInsn(int llllIlllllllIl, String llllIlllllllII, String llllIllllllIll, String llllIllllllIlI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitMethodInsn(llllIlllllllIl, llllIlllllllII, llllIllllllIll, llllIllllllIlI);
        }
    }

    @Override // emu.MethodVisitor
    public void visitIincInsn(int llllIlllIllIll, int llllIlllIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitIincInsn(llllIlllIllIll, llllIlllIllIlI);
        }
    }

    @Override // emu.MethodVisitor
    public AnnotationVisitor visitAnnotationDefault() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.mv.visitAnnotationDefault();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // emu.MethodVisitor
    public void visitAttribute(ch lllllIIlIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitAttribute(lllllIIlIIlIll);
        }
    }

    @Override // emu.MethodVisitor
    public void visitLocalVariable(String llllIllIIllIll, String llllIllIIllIlI, String llllIllIIllIIl, ct llllIllIIllIII, ct llllIllIIlIlll, int llllIllIIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitLocalVariable(llllIllIIllIll, llllIllIIllIlI, llllIllIIllIIl, llllIllIIllIII, llllIllIIlIlll, llllIllIIlIllI);
        }
    }

    @Override // emu.MethodVisitor
    public void visitEnd() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitEnd();
        }
    }

    @Override // emu.MethodVisitor
    public void visitTableSwitchInsn(int llllIlllIlIIII, int llllIlllIIllll, ct llllIlllIIlllI, ct[] llllIlllIIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitTableSwitchInsn(llllIlllIlIIII, llllIlllIIllll, llllIlllIIlllI, llllIlllIIllIl);
        }
    }

    public MethodAdapter(MethodVisitor lllllIIllIlIIl) {
        this.mv = lllllIIllIlIIl;
    }

    @Override // emu.MethodVisitor
    public void visitMaxs(int llllIllIIIIIIl, int llllIllIIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitMaxs(llllIllIIIIIIl, llllIllIIIIIII);
        }
    }

    @Override // emu.MethodVisitor
    public void visitFieldInsn(int lllllIIIIIllII, String lllllIIIIIlIll, String lllllIIIIIlIlI, String lllllIIIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitFieldInsn(lllllIIIIIllII, lllllIIIIIlIll, lllllIIIIIlIlI, lllllIIIIIlIIl);
        }
    }

    @Override // emu.MethodVisitor
    public AnnotationVisitor visitAnnotation(String lllllIIlIlllll, boolean lllllIIlIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.mv.visitAnnotation(lllllIIlIlllll, lllllIIlIllllI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // emu.MethodVisitor
    public void visitLineNumber(int llllIllIIIlIlI, ct llllIllIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitLineNumber(llllIllIIIlIlI, llllIllIIIlIIl);
        }
    }

    @Override // emu.MethodVisitor
    public void visitInsn(int lllllIIIllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitInsn(lllllIIIllIIII);
        }
    }

    @Override // emu.MethodVisitor
    public void visitCode() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitCode();
        }
    }

    @Override // emu.MethodVisitor
    public void visitTryCatchBlock(ct llllIllIlIllII, ct llllIllIlIlIll, ct llllIllIlIlIlI, String llllIllIlIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitTryCatchBlock(llllIllIlIllII, llllIllIlIlIll, llllIllIlIlIlI, llllIllIlIlIIl);
        }
    }

    @Override // emu.MethodVisitor
    public void visitIntInsn(int lllllIIIlIIllI, int lllllIIIlIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitIntInsn(lllllIIIlIIllI, lllllIIIlIlIII);
        }
    }

    @Override // emu.MethodVisitor
    public void visitLabel(ct llllIllllIlIII) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitLabel(llllIllllIlIII);
        }
    }

    @Override // emu.MethodVisitor
    public void visitJumpInsn(int llllIlllllIIII, ct llllIllllIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.mv.visitJumpInsn(llllIlllllIIII, llllIllllIllll);
        }
    }
}
