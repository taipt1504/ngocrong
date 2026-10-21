package netscape.javascript;

import java.applet.Applet;

// Compile-only stub of the browser Java plug-in API (plugin.jar); not packaged. The applet runtime provides the real class.
public abstract class JSObject {
    public static JSObject getWindow(Applet applet) {
        throw new UnsupportedOperationException("netscape.javascript is only available inside a browser");
    }

    public abstract Object getMember(String name);

    public abstract void setMember(String name, Object value);
}
