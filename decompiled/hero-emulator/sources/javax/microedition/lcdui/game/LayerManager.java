package javax.microedition.lcdui.game;

import emu.cK968;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/game/LayerManager.class */
public class LayerManager {
    public /* synthetic */ int viewH;
    public /* synthetic */ int viewW;
    public /* synthetic */ int viewX;
    public /* synthetic */ int viewY;
    public /* synthetic */ Vector layers = new Vector();

    public LayerManager() {
        int i = ((cK968.K[11] + 249) ^ 885) - 790947335;
        this.viewY = i;
        this.viewX = i;
        int i2 = cK968.K[4] ^ 1243795481;
        this.viewH = i2;
        this.viewW = i2;
    }

    public void remove(Layer lIIlIllllIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            try {
                if (lIIlIllllIIlII == null) {
                    throw new NullPointerException();
                }
                this.layers.remove(lIIlIllllIIlII);
            } catch (Throwable th) {
                throw th;
            }
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void append(Layer lIIllIIIIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            try {
                if (lIIllIIIIIIlII == null) {
                    throw new NullPointerException();
                }
                this.layers.add(lIIllIIIIIIlII);
            } catch (Throwable th) {
                throw th;
            }
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public Layer getLayerAt(int lIIlIlllllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (Layer) this.layers.get(lIIlIlllllllII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void paint(Graphics lIIlIllIlllIIl, int lIIlIllIlllIII, int lIIlIllIllIlll) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            try {
                if (lIIlIllIlllIIl == null) {
                    throw new NullPointerException();
                }
                int clipX = lIIlIllIlllIIl.getClipX();
                int lIIlIllIlllllI = lIIlIllIlllIIl.getClipY();
                int clipWidth = lIIlIllIlllIIl.getClipWidth();
                int clipHeight = lIIlIllIlllIIl.getClipHeight();
                lIIlIllIlllIIl.translate(lIIlIllIlllIII - this.viewX, lIIlIllIllIlll - this.viewY);
                lIIlIllIlllIIl.clipRect(this.viewX, this.viewY, this.viewW, this.viewH);
                int lIIlIllIlllIll = getSize();
                do {
                    lIIlIllIlllIll--;
                    if (lIIlIllIlllIll < 0) {
                        lIIlIllIlllIIl.translate((-lIIlIllIlllIII) + this.viewX, (-lIIlIllIllIlll) + this.viewY);
                        lIIlIllIlllIIl.setClip(clipX, lIIlIllIlllllI, clipWidth, clipHeight);
                    } else {
                        Layer layerAt = getLayerAt(lIIlIllIlllIll);
                        if (layerAt.isVisible()) {
                            layerAt.paint(lIIlIllIlllIIl);
                        }
                        i = cK968.K[1];
                    }
                } while (((i * (i + 1)) & 1) == 0);
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void insert(Layer lIIlIlllllIIII, int lIIlIllllIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            try {
                if (lIIlIlllllIIII == null) {
                    throw new NullPointerException();
                }
                this.layers.insertElementAt(lIIlIlllllIIII, lIIlIllllIllll);
            } catch (Throwable th) {
                throw th;
            }
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void setViewWindow(int lIIlIlllIlIlll, int lIIlIlllIlIllI, int lIIlIlllIlIlIl, int lIIlIlllIlIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            try {
                if (lIIlIlllIlIlIl < 0 || lIIlIlllIlIlII < 0) {
                    throw new IllegalArgumentException();
                }
                this.viewX = lIIlIlllIlIlll;
                this.viewY = lIIlIlllIlIllI;
                this.viewW = lIIlIlllIlIlIl;
                this.viewH = lIIlIlllIlIlII;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public int getSize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.layers.size();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
