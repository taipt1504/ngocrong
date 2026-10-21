package loader;

import java.awt.Component;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.swing.JOptionPane;

/* JADX INFO: loaded from: HERO-Emulator-V2.jar:loader/Bootstrap.class */
public class Bootstrap extends ClassLoader {
    public static byte[] KEY;
    public static byte[] IV;
    public static String MAIN_CLASS;
    private final Map<String, byte[]> classes;
    private final Map<String, byte[]> resources;

    static {
        KEY = new byte[16];
        IV = new byte[16];
        MAIN_CLASS = "";
        KEY = new byte[]{61, -43, 17, 85, -41, 49, 118, 71, 60, 88, -29, -50, -13, -63, 45, 87};
        IV = new byte[]{89, -56, -128, -36, -50, 122, -50, 47, -114, 107, -35, -32, -83, 4, -60, 95};
        MAIN_CLASS = "org.microemu.app.Main";
    }

    public Bootstrap(ClassLoader parent) {
        super(parent);
        this.classes = new HashMap();
        this.resources = new HashMap();
    }

    @Override // java.lang.ClassLoader
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        byte[] b = this.classes.get(name);
        if (b != null) {
            return defineClass(name, b, 0, b.length);
        }
        return super.findClass(name);
    }

    private byte[] getResourceBytes(String name) {
        if (name == null) {
            return null;
        }
        String clean = name.startsWith("/") ? name.substring(1) : name;
        byte[] b = this.resources.get(clean);
        if (b == null) {
            b = this.resources.get(name);
        }
        if (b == null) {
            b = this.resources.get("/" + clean);
        }
        if (b == null && clean.endsWith(".class")) {
            String cn = clean.substring(0, clean.length() - 6).replace('/', '.');
            b = this.classes.get(cn);
        }
        return b;
    }

    @Override // java.lang.ClassLoader
    public InputStream getResourceAsStream(String name) {
        byte[] b = getResourceBytes(name);
        if (b != null) {
            return new ByteArrayInputStream(b);
        }
        return super.getResourceAsStream(name);
    }

    @Override // java.lang.ClassLoader
    protected URL findResource(String name) {
        byte[] b = getResourceBytes(name);
        if (b == null) {
            return null;
        }
        try {
            String clean = name.startsWith("/") ? name.substring(1) : name;
            return new URL("mem", null, -1, "/" + clean, new MemHandler(b, clean));
        } catch (Exception e) {
            return null;
        }
    }

    @Override // java.lang.ClassLoader
    public URL getResource(String name) {
        URL u = findResource(name);
        if (u != null) {
            return u;
        }
        return super.getResource(name);
    }

    @Override // java.lang.ClassLoader
    protected Enumeration<URL> findResources(String name) {
        URL u = findResource(name);
        Vector<URL> list = new Vector<>();
        if (u != null) {
            list.add(u);
        }
        return list.elements();
    }

    @Override // java.lang.ClassLoader
    public Enumeration<URL> getResources(String name) {
        URL u = findResource(name);
        if (u != null) {
            Vector<URL> list = new Vector<>();
            list.add(u);
            return list.elements();
        }
        try {
            return super.getResources(name);
        } catch (Exception e) {
            return Collections.emptyEnumeration();
        }
    }

    public static void main(String[] args) {
        try {
            InputStream is = Bootstrap.class.getResourceAsStream("/data.bin");
            if (is == null) {
                is = Bootstrap.class.getClassLoader().getResourceAsStream("data.bin");
            }
            if (is == null) {
                System.err.println("Error: Missing encrypted payload data.bin");
                return;
            }
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            while (true) {
                int len = is.read(buf);
                if (len == -1) {
                    break;
                } else {
                    bos.write(buf, 0, len);
                }
            }
            is.close();
            byte[] encrypted = bos.toByteArray();
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(KEY, "AES"), new IvParameterSpec(IV));
            byte[] decrypted = cipher.doFinal(encrypted);
            Bootstrap loader2 = new Bootstrap(Bootstrap.class.getClassLoader());
            ZipInputStream zis = new ZipInputStream(new ByteArrayInputStream(decrypted));
            while (true) {
                ZipEntry entry = zis.getNextEntry();
                if (entry != null) {
                    ByteArrayOutputStream entryBos = new ByteArrayOutputStream();
                    while (true) {
                        int len2 = zis.read(buf);
                        if (len2 == -1) {
                            break;
                        } else {
                            entryBos.write(buf, 0, len2);
                        }
                    }
                    byte[] data = entryBos.toByteArray();
                    String name = entry.getName();
                    if (name.endsWith(".class")) {
                        String className = name.substring(0, name.length() - 6).replace('/', '.');
                        loader2.classes.put(className, data);
                    } else {
                        loader2.resources.put(name, data);
                        if (!name.startsWith("/")) {
                            loader2.resources.put("/" + name, data);
                        }
                    }
                    zis.closeEntry();
                } else {
                    zis.close();
                    Thread.currentThread().setContextClassLoader(loader2);
                    Class<?> mainCls = loader2.loadClass(MAIN_CLASS);
                    Method mainMethod = mainCls.getMethod("main", String[].class);
                    mainMethod.setAccessible(true);
                    mainMethod.invoke(null, args);
                    return;
                }
            }
        } catch (Throwable t) {
            t.printStackTrace();
            try {
                JOptionPane.showMessageDialog((Component) null, "Khong the khoi chay ung dung: " + t.getMessage(), "Loi", 0);
            } catch (Throwable th) {
            }
        }
    }
}
