package emu;

import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bI.class */
public final class class_bI extends class_bJ {
    public final /* synthetic */ FileSystemFileConnection a;

    @Override // emu.class_bJ
    public final boolean a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return FileSystemFileConnection.d(this.a).isHidden();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [byte, int] */
    public class_bI(FileSystemFileConnection llIlIlllIIIlIl) {
        super(llIlIlllIIIlIl, ((cK968.K[11] + 249) ^ 885) - 790947335);
        this.a = llIlIlllIIIlIl;
    }
}
