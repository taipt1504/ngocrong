package emu;

import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bG.class */
public final class class_bG extends class_bJ {
    public final /* synthetic */ FileSystemFileConnection a;

    @Override // emu.class_bJ
    public final boolean a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return FileSystemFileConnection.d(this.a).exists();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [byte, int] */
    public class_bG(FileSystemFileConnection lIIIlllIIIIIlIl) {
        super(lIIIlllIIIIIlIl, ((cK968.K[11] + 249) ^ 885) - 790947335);
        this.a = lIIIlllIIIIIlIl;
    }
}
