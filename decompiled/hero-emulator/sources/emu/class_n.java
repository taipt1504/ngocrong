package emu;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Item;
import javax.microedition.lcdui.ItemCommandListener;
import javax.microedition.lcdui.game.GameCanvas;
import org.microemu.DisplayAccess;
import org.microemu.GameCanvasKeyAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.device.ui.DisplayableUI;
import org.microemu.device.ui.EventDispatcher;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_n.class */
public class class_n implements DisplayAccess {
    public /* synthetic */ Display b;
    public final /* synthetic */ Display a;

    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    @Override // org.microemu.DisplayAccess
    public boolean isFullScreenMode() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Displayable lllllIlIIIIlII = getCurrent();
        if (!(lllllIlIIIIlII instanceof Canvas)) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        boolean z = ((Canvas) lllllIlIIIIlII).fullScreenMode;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return z;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [int, short] */
    @Override // org.microemu.DisplayAccess
    public void pointerPressed(int lllllIlIlllllI, int lllllIlIllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Displayable.timeClick = System.currentTimeMillis();
        if (Display.access$000(this.a) != null) {
            EventDispatcher eventDispatcherAccess$100 = Display.access$100(this.a);
            EventDispatcher eventDispatcherAccess$101 = Display.access$100(this.a);
            eventDispatcherAccess$101.getClass();
            eventDispatcherAccess$100.put((EventDispatcher.Event) new EventDispatcher.PointerEvent(eventDispatcherAccess$101, new class_o(this, lllllIlIlllllI, lllllIlIllllIl), ((cK968.K[11] + 249) ^ 885) - 790947335, lllllIlIlllllI, lllllIlIllllIl));
        }
    }

    public class_n(Display llllllIIIIIIll, Display llllllIIIIIIlI) {
        this.a = llllllIIIIIIll;
        this.b = llllllIIIIIIlI;
    }

    @Override // org.microemu.DisplayAccess
    public Displayable getCurrent() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getDisplay().getCurrent();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.DisplayAccess
    public Display getDisplay() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.DisplayAccess
    public void commandAction(Command lllllIllllIllI, Displayable lllllIllllIlIl) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!lllllIllllIllI.isRegularCommand()) {
            Item focusedItem = lllllIllllIllI.getFocusedItem();
            ItemCommandListener itemCommandListener = focusedItem.getItemCommandListener();
            if (itemCommandListener != null) {
                itemCommandListener.commandAction(lllllIllllIllI.getOriginalCommand(), focusedItem);
                return;
            }
            return;
        }
        if (lllllIllllIlIl != null) {
            CommandListener lllllIlllllIlI = lllllIllllIlIl.getCommandListener();
            if (lllllIlllllIlI != null) {
                lllllIlllllIlI.commandAction(lllllIllllIllI, lllllIllllIlIl);
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    @Override // org.microemu.DisplayAccess
    public void serviceRepaints() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            getDisplay().serviceRepaints();
        }
    }

    @Override // org.microemu.DisplayAccess
    public void sizeChanged() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (Display.access$000(this.a) != null) {
            if (Display.access$000(this.a) instanceof GameCanvas) {
                Display.access$000(this.a).width = ((cK968.K[11] + 249) ^ 885) - 790947336;
                Display.access$000(this.a).height = cK968.K[4] ^ (-903688167);
                MIDletBridge.getGameCanvasKeyAccess((GameCanvas) Display.access$000(this.a)).initBuffer();
            }
            Display.access$000(this.a).sizeChanged(this.a);
        }
    }

    @Override // org.microemu.DisplayAccess
    public void clean() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (Display.access$000(this.a) != null) {
            Display.access$000(this.a).hideNotify();
        }
        Display.access$100(this.a).cancel();
        Display.access$200(this.a).cancel();
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [int, short] */
    @Override // org.microemu.DisplayAccess
    public void pointerDragged(int lllllIlIlIIIII, int lllllIlIIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (Display.access$000(this.a) != null) {
            EventDispatcher eventDispatcherAccess$100 = Display.access$100(this.a);
            EventDispatcher eventDispatcherAccess$101 = Display.access$100(this.a);
            eventDispatcherAccess$101.getClass();
            eventDispatcherAccess$100.put((EventDispatcher.Event) new EventDispatcher.PointerEvent(eventDispatcherAccess$101, new class_q(this, lllllIlIlIIIII, lllllIlIIlllll), ((cK968.K[11] + 249) ^ 885) - 790947333, lllllIlIlIIIII, lllllIlIIlllll));
        }
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [int, short] */
    @Override // org.microemu.DisplayAccess
    public void pointerReleased(int lllllIlIlIllll, int lllllIlIlIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (Display.access$000(this.a) != null) {
            EventDispatcher lllllIlIllIIlI = Display.access$100(this.a);
            EventDispatcher eventDispatcherAccess$100 = Display.access$100(this.a);
            eventDispatcherAccess$100.getClass();
            lllllIlIllIIlI.put((EventDispatcher.Event) new EventDispatcher.PointerEvent(eventDispatcherAccess$100, new class_p(this, lllllIlIlIllll, lllllIlIlIlllI), ((cK968.K[11] + 249) ^ 885) - 790947334, lllllIlIlIllll, lllllIlIlIlllI));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [int, short] */
    public void a(GameCanvas gameCanvas, int i, boolean z) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        GameCanvasKeyAccess gameCanvasKeyAccess = MIDletBridge.getGameCanvasKeyAccess(gameCanvas);
        int gameAction = gameCanvas.getGameAction(i);
        ?? SuppressedKeyEvents = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if (gameAction != 0) {
            if (z) {
                gameCanvasKeyAccess.recordKeyPressed(gameCanvas, gameAction);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                gameCanvasKeyAccess.recordKeyReleased(gameCanvas, gameAction);
            }
            SuppressedKeyEvents = gameCanvasKeyAccess.suppressedKeyEvents(gameCanvas);
        }
        if (SuppressedKeyEvents == 0) {
            if (z) {
                Display.access$100(this.a).put((EventDispatcher.Event) new class_s(this.a, (cK968.K[4] ^ 903688166) == true ? (short) 1 : (short) 0, i));
            } else {
                Display.access$100(this.a).put((EventDispatcher.Event) new class_s(this.a, ((cK968.K[4] + 520) ^ 94) - 903688623, i));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [int, short] */
    @Override // org.microemu.DisplayAccess
    public void keyRepeated(int lllllIllIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Display.access$100(this.a).put((EventDispatcher.Event) new class_s(this.a, ((cK968.K[11] + 249) ^ 885) - 790947333, lllllIllIIllll));
        }
    }

    @Override // org.microemu.DisplayAccess
    public void repaint() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Displayable current = getCurrent();
        if (current != null) {
            getDisplay().repaint(current, ((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166, current.getWidth(), current.getHeight());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean, int] */
    @Override // org.microemu.DisplayAccess
    public void keyReleased(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (Display.access$000(this.a) == null || !(Display.access$000(this.a) instanceof GameCanvas)) {
            Display.access$100(this.a).put((EventDispatcher.Event) new class_s(this.a, (cK968.K[4] ^ 903688167) == true ? (short) 1 : (short) 0, i));
            return;
        }
        a((GameCanvas) Display.access$000(this.a), i, ((cK968.K[11] + 249) ^ 885) - 790947335);
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // org.microemu.DisplayAccess
    public DisplayableUI getCurrentUI() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Displayable current = getCurrent();
        if (current != null) {
            return current.ui;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [int, short] */
    @Override // org.microemu.DisplayAccess
    public void keyPressed(int lllllIllIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Displayable.timeClick = System.currentTimeMillis();
        if (lllllIllIlIlIl == ((cK968.K[11] + 249) ^ 885) - 790947243) {
            Main.toggleGlobalSleep();
            return;
        }
        if (Display.access$000(this.a) == null || !(Display.access$000(this.a) instanceof GameCanvas)) {
            Display.access$100(this.a).put((EventDispatcher.Event) new class_s(this.a, ((cK968.K[4] + 520) ^ 94) - 903688624, lllllIllIlIlIl));
            return;
        }
        a((GameCanvas) Display.access$000(this.a), lllllIllIlIlIl, cK968.K[4] ^ 903688167);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // org.microemu.DisplayAccess
    public void paint(Graphics lllllIlIIlIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (Display.access$000(this.a) != null) {
            try {
                Display.access$000(this.a).paint(lllllIlIIlIlII);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable lllllIlIIlIllI) {
                lllllIlIIlIllI.printStackTrace();
            }
            lllllIlIIlIlII.translate(-lllllIlIIlIlII.getTranslateX(), -lllllIlIIlIlII.getTranslateY());
        }
    }

    @Override // org.microemu.DisplayAccess
    public void setCurrent(Displayable lllllIIllllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            getDisplay().setCurrent(lllllIIllllIll);
        }
    }
}
