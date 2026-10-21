package emu;

import java.util.Comparator;
import org.microemu.util.RecordEnumerationImpl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cd.class */
public final class cd implements Comparator {
    public final /* synthetic */ RecordEnumerationImpl a;

    public cd(RecordEnumerationImpl lIIlllIllIllIII) {
        this.a = lIIlllIllIllIII;
    }

    @Override // java.util.Comparator
    public final int compare(Object lIIlllIllIlIIII, Object lIIlllIllIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIlllIllIIlllI = RecordEnumerationImpl.a(this.a).compare(((ce) lIIlllIllIlIIII).b, ((ce) lIIlllIllIIllll).b);
        if (lIIlllIllIIlllI == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        if (lIIlllIllIIlllI != (cK968.K[4] ^ 903688167)) {
            return cK968.K[14] - 586648941;
        }
        int i2 = ((cK968.K[4] + 520) ^ 94) - 903688623;
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return i2;
    }
}
