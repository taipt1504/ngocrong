package javax.microedition.lcdui.game;

import emu.cK968;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/game/TiledLayer.class */
public class TiledLayer extends Layer {
    public /* synthetic */ int[] animatedTiles;
    public final /* synthetic */ int rows;
    public final /* synthetic */ int cols;
    public /* synthetic */ int tileHeight;
    public /* synthetic */ int numAnimatedTiles;
    public /* synthetic */ Image img;
    public /* synthetic */ int tileWidth;
    public /* synthetic */ int[][] tiles;
    public /* synthetic */ int numStaticTiles;

    public void setAnimatedTile(int lIIlIlIlIIIllII, int lIIlIlIlIIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            int lIIlIlIlIIIllII2 = (-lIIlIlIlIIIllII) - (((cK968.K[11] + 249) ^ 885) - 790947334);
            if (lIIlIlIlIIIllII2 < 0 || lIIlIlIlIIIllII2 >= this.numAnimatedTiles) {
                throw new IndexOutOfBoundsException();
            }
            if (lIIlIlIlIIIlIll < 0 || lIIlIlIlIIIlIll > this.numStaticTiles) {
                throw new IndexOutOfBoundsException();
            }
            this.animatedTiles[lIIlIlIlIIIllII2] = lIIlIlIlIIIlIll;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void fillCells(int lIIlIlIIlIIlIlI, int lIIlIlIIlIIlIIl, int lIIlIlIIlIIlIII, int lIIlIlIIlIIIlll, int lIIlIlIIlIIIllI) {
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
                if (lIIlIlIIlIIlIII < 0 || lIIlIlIIlIIIlll < 0) {
                    throw new IllegalArgumentException();
                }
                if (lIIlIlIIlIIlIIl < 0 || lIIlIlIIlIIlIlI < 0 || lIIlIlIIlIIlIlI + lIIlIlIIlIIlIII > this.cols || lIIlIlIIlIIlIIl + lIIlIlIIlIIIlll > this.rows) {
                    throw new IndexOutOfBoundsException();
                }
                if ((-lIIlIlIIlIIIllI) - (((cK968.K[11] + 249) ^ 885) - 790947334) >= this.numAnimatedTiles || lIIlIlIIlIIIllI > this.numStaticTiles) {
                    throw new IndexOutOfBoundsException();
                }
                int i2 = lIIlIlIIlIIIlll + lIIlIlIIlIIlIIl;
                int i3 = lIIlIlIIlIIlIII + lIIlIlIIlIIlIlI;
                int lIIlIlIIlIIIIll = lIIlIlIIlIIlIIl;
                while (lIIlIlIIlIIIIll < i2) {
                    int lIIlIlIIlIIllII = lIIlIlIIlIIlIlI;
                    while (lIIlIlIIlIIllII < i3) {
                        this.tiles[lIIlIlIIlIIIIll][lIIlIlIIlIIllII] = lIIlIlIIlIIIllI;
                        lIIlIlIIlIIllII++;
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    lIIlIlIIlIIIIll++;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i6 = cK968.K[1];
        if (((i6 * (i6 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.game.Layer
    public final void paint(Graphics lIIlIlIIIIlIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            if (isVisible()) {
                int x = getX();
                int lIIlIlIIIIllIll = getY();
                int lIIlIlIIIIllIlI = getColumns();
                int rows = getRows();
                int cellWidth = getCellWidth();
                int lIIlIlIIIIlIlll = getCellHeight();
                lIIlIlIIIIlIIll.getClipX();
                lIIlIlIIIIlIIll.getClipY();
                lIIlIlIIIIlIIll.getClipWidth();
                lIIlIlIIIIlIIll.getClipHeight();
                int width = this.img.getWidth() / cellWidth;
                this.img.getHeight();
                int lIIlIlIIIIlllIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
                while (lIIlIlIIIIlllIl < rows) {
                    int lIIlIlIIIIlllII = x;
                    int lIIlIlIIIIllllI = cK968.K[4] ^ 903688166;
                    while (lIIlIlIIIIllllI < lIIlIlIIIIllIlI) {
                        int cell = getCell(lIIlIlIIIIllllI, lIIlIlIIIIlllIl);
                        int lIIlIlIIIIlllll = cell;
                        if (cell < 0) {
                            lIIlIlIIIIlllll = getAnimatedTile(lIIlIlIIIIlllll);
                        }
                        if (lIIlIlIIIIlllll != 0) {
                            int lIIlIlIIIIlllll2 = lIIlIlIIIIlllll - 1;
                            int lIIlIlIIIlIIIII = cellWidth * (lIIlIlIIIIlllll2 % width);
                            lIIlIlIIIIlIIll.drawRegion(this.img, lIIlIlIIIlIIIII, (lIIlIlIIIIlllll2 / width) * lIIlIlIIIIlIlll, cellWidth, lIIlIlIIIIlIlll, ((cK968.K[4] + 520) ^ 94) - 903688624, lIIlIlIIIIlllII, lIIlIlIIIIllIll, cK968.K[14] - 586648920);
                        }
                        lIIlIlIIIIllllI++;
                        lIIlIlIIIIlllII += cellWidth;
                        int i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                    lIIlIlIIIIlllIl++;
                    lIIlIlIIIIllIll += lIIlIlIIIIlIlll;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
        }
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public final int getColumns() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.cols;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final int getCellWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.tileWidth;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getCell(int lIIlIlIlIIIIIIl, int lIIlIlIlIIIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.tiles[lIIlIlIlIIIIIII][lIIlIlIlIIIIIIl];
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int createAnimatedTile(int lIIlIlIlIlIIIlI) {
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
            if (lIIlIlIlIlIIIlI >= 0) {
                if (lIIlIlIlIlIIIlI <= this.numStaticTiles) {
                    if (this.numAnimatedTiles == this.animatedTiles.length) {
                        int[] iArr = new int[this.numAnimatedTiles + (((cK968.K[11] + 249) ^ 885) - 790947329)];
                        System.arraycopy(this.animatedTiles, cK968.K[4] ^ 903688166, iArr, ((cK968.K[4] + 520) ^ 94) - 903688624, this.numAnimatedTiles);
                        this.animatedTiles = iArr;
                    }
                    this.animatedTiles[this.numAnimatedTiles] = lIIlIlIlIlIIIlI;
                    this.numAnimatedTiles += cK968.K[14] - 586648939;
                    i = -this.numAnimatedTiles;
                }
            }
            throw new IndexOutOfBoundsException();
        }
        return i;
    }

    public void setCell(int lIIlIlIIlllIlIl, int lIIlIlIIlllIlII, int lIIlIlIIlllIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            if ((-lIIlIlIIlllIIll) - (((cK968.K[11] + 249) ^ 885) - 790947334) >= this.numAnimatedTiles || lIIlIlIIlllIIll > this.numStaticTiles) {
                throw new IndexOutOfBoundsException();
            }
            this.tiles[lIIlIlIIlllIlII][lIIlIlIIlllIlIl] = lIIlIlIIlllIIll;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void setStaticTileSet(Image image, int lIIlIlIIlIlllll, int lIIlIlIIlIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            if (this.img == null) {
                throw new NullPointerException();
            }
            if (lIIlIlIIlIllllI <= 0 || lIIlIlIIlIlllll <= 0) {
                throw new IllegalArgumentException();
            }
            if (this.img.getWidth() % lIIlIlIIlIlllll != 0 || this.img.getHeight() % lIIlIlIIlIllllI != 0) {
                throw new IllegalArgumentException();
            }
            int lIIlIlIIllIIlII = (this.img.getWidth() / getCellWidth()) * (this.img.getHeight() / getCellHeight());
            int i2 = this.cols * lIIlIlIIlIlllll;
            int lIIlIlIIllIIIlI = this.rows * lIIlIlIIlIllllI;
            setSize(i2, lIIlIlIIllIIIlI);
            this.img = this.img;
            this.tileWidth = lIIlIlIIlIlllll;
            this.tileHeight = lIIlIlIIlIllllI;
            if (lIIlIlIIllIIlII >= this.numStaticTiles) {
                this.numStaticTiles = lIIlIlIIllIIlII;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                this.numStaticTiles = lIIlIlIIllIIlII;
                this.animatedTiles = new int[((cK968.K[11] + 249) ^ 885) - 790947330];
                this.numAnimatedTiles = cK968.K[4] ^ 903688166;
                fillCells(((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648940, getColumns(), getRows(), cK968.K[5] - 1168746791);
            }
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int i5 = cK968.K[1];
        if (((i5 * (i5 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public int getAnimatedTile(int lIIlIlIlIIlIlll) {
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
            int lIIlIlIlIIlIlll2 = (-lIIlIlIlIIlIlll) - (((cK968.K[11] + 249) ^ 885) - 790947334);
            if (lIIlIlIlIIlIlll2 < 0 || lIIlIlIlIIlIlll2 >= this.numAnimatedTiles) {
                throw new IndexOutOfBoundsException();
            }
            i = this.animatedTiles[lIIlIlIlIIlIlll2];
        }
        return i;
    }

    public final int getRows() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.rows;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final int getCellHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.tileHeight;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [boolean, int] */
    public TiledLayer(int lIIlIlIlIllIlII, int lIIlIlIlIllIIll, Image lIIlIlIlIllIIlI, int lIIlIlIlIllIIIl, int lIIlIlIlIllIIII) {
        super(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166, lIIlIlIlIllIlII * lIIlIlIlIllIIIl, lIIlIlIlIllIIll * lIIlIlIlIllIIII, ((cK968.K[4] + 520) ^ 94) - 903688623);
        if (lIIlIlIlIllIIlI == null) {
            throw new NullPointerException();
        }
        if (lIIlIlIlIllIlII <= 0 || lIIlIlIlIllIIll <= 0 || lIIlIlIlIllIIII <= 0 || lIIlIlIlIllIIIl <= 0) {
            throw new IllegalArgumentException();
        }
        if (lIIlIlIlIllIIlI.getWidth() % lIIlIlIlIllIIIl != 0 || lIIlIlIlIllIIlI.getHeight() % lIIlIlIlIllIIII != 0) {
            throw new IllegalArgumentException();
        }
        this.img = lIIlIlIlIllIIlI;
        this.cols = lIIlIlIlIllIlII;
        this.rows = lIIlIlIlIllIIll;
        this.tileWidth = lIIlIlIlIllIIIl;
        this.tileHeight = lIIlIlIlIllIIII;
        this.numStaticTiles = (lIIlIlIlIllIIlI.getWidth() / lIIlIlIlIllIIIl) * (lIIlIlIlIllIIlI.getHeight() / lIIlIlIlIllIIII);
        this.tiles = new int[lIIlIlIlIllIIll][lIIlIlIlIllIlII];
        this.animatedTiles = new int[cK968.K[14] - 586648935];
        this.numAnimatedTiles = cK968.K[5] - 1168746791;
    }
}
