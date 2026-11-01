package dev.taipt.manager.link;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assume.assumeTrue;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;

import org.junit.Test;

/**
 * Locks the classloader rules behind the beta-2 incident (commit d3b9823, docs/design/control-manager.md 2.3): the
 * manager reaches nro.ManagerHook in a MIDletClassLoader by reflection, with -Dsun.reflect.noInflation=true so the JDK
 * generates its accessor on the first call (the path that threw IllegalAccessError on Java 9-17). Runs here on the
 * Gradle JVM and in a child JVM on each of Java 8, 11 and 17 found under ~/.sdkman/candidates/java (or JAVA_HOME_8,
 * _11, _17); a missing one is reported skipped, never green. On Java 18+ reflection runs on method handles (JEP 416)
 * and the flag does nothing, so the Java 21 run covers the boundary but not the generated-accessor path.
 */
public class ReflectionBoundaryTest {
    private static File jar(String prop) {
        String p = System.getProperty(prop);
        assumeTrue(prop + " not set (run through Gradle)", p != null);
        return new File(p);
    }

    @Test
    public void everyHookMethodWorksThroughTheSlotClassLoaderOnThisJdk() {
        assertEquals("true", System.getProperty("sun.reflect.noInflation"));
        assertNull(ReflectionBoundaryCheck.run(jar("nro.perfstub.jar"), jar("nro.perfstub.api1.jar")));
    }

    @Test
    public void java8() throws Exception {
        child("8");
    }

    @Test
    public void java11() throws Exception {
        child("11");
    }

    @Test
    public void java17() throws Exception {
        child("17");
    }

    private static void child(String version) throws Exception {
        File java = findJava(version);
        assumeTrue("no Java " + version + " on this machine", java != null);
        Process p = new ProcessBuilder(java.getPath(), "-Dsun.reflect.noInflation=true", "-Djava.awt.headless=true",
            "-cp", System.getProperty("java.class.path"), ReflectionBoundaryCheck.class.getName(),
            jar("nro.perfstub.jar").getPath(), jar("nro.perfstub.api1.jar").getPath()).redirectErrorStream(true).start();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (InputStream in = p.getInputStream()) {
            byte[] b = new byte[8192];
            for (int n; (n = in.read(b)) > 0; ) out.write(b, 0, n);
        }
        assertEquals("Java " + version + ":\n" + out, 0, p.waitFor());
    }

    private static File findJava(String version) {
        String env = System.getenv("JAVA_HOME_" + version);
        if (env != null && new File(env, "bin/java").canExecute()) return new File(env, "bin/java");
        File[] jdks = new File(System.getProperty("user.home"), ".sdkman/candidates/java").listFiles();
        if (jdks == null) return null;
        Arrays.sort(jdks);
        for (int i = jdks.length - 1; i >= 0; i--) {
            String n = jdks[i].getName();
            if ((n.startsWith(version + ".") || n.startsWith("1." + version + ".")) && new File(jdks[i], "bin/java").canExecute()) {
                return new File(jdks[i], "bin/java");
            }
        }
        return null;
    }
}
