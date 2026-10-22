import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
import org.objectweb.asm.tree.*;

/**
 * Apply a name mapping to a jar and give every remaining obfuscated identifier a unique fallback name:
 *
 *   MapApply <in.jar> <out.jar> <mapping.tsv> <library-classpath|-> <package-prefix>...
 *
 * mapping.tsv (tab-separated, names as in <in.jar>; '#' comments):
 *   c  <class>  <NewSimpleName>              class keeps its package
 *   c  <class>  <new/pkg/NewName>            class moves to that package
 *   f  <class>  <field>  <desc>  <newName>
 *   m  <class>  <method> <desc>  <newName>   applied to the whole override family
 *   p  <class>  <method> <desc>  <index>  <name>   name of parameter <index> (0-based), emitted as a local variable table
 * Fallbacks, only inside the given packages: classes with names of at most 2 characters become class_N, fields and
 * methods with names of at most 2 characters (or reserved words) become field_N / method_N. Methods overriding a
 * library method are never renamed. String constants equal to a renamed class name ("pkg.Old") are updated, since
 * javac 1.4 class literals load classes by name. A requested "access$NNN" name (javac outer-class accessor) is turned
 * into a descriptive one from the accessor body: getX / setX / callX. Also writes <out.jar>.names.tsv: every class, field and method with
 * its name in <in.jar> and its final name, in the mapping format (used to translate edits made on the output back).
 */
public class MapApply {
    static Map<String, ClassNode> classes = new LinkedHashMap<>();
    static Map<String, byte[]> other = new LinkedHashMap<>();
    static List<String> prefixes;
    static ClassLoader libs = MapApply.class.getClassLoader();

    static Map<String, String> clsMap = new HashMap<>();          // old internal -> new internal
    static Map<String, String> fldMap = new HashMap<>();          // owner.name:desc -> new name (declaring owner)
    static Map<String, String> famName = new HashMap<>();         // family id -> new name
    static Map<String, String> famOf = new HashMap<>();           // owner.name desc -> family id
    static int famMapped;
    static Map<String, Map<Integer, String>> paramNames = new HashMap<>();   // owner.name desc -> index -> name                                          // families named by the mapping file

    static final Set<String> KW = new HashSet<>(Arrays.asList(("abstract assert boolean break byte case catch char class const continue default do "
        + "double else enum extends final finally float for goto if implements import instanceof int interface long native new package private "
        + "protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false "
        + "null var yield record").split(" ")));

    public static void main(String[] a) throws Exception {
        try (ZipInputStream in = new ZipInputStream(new FileInputStream(a[0]))) {
            for (ZipEntry e; (e = in.getNextEntry()) != null; ) {
                byte[] b = in.readAllBytes();
                if (e.getName().endsWith(".class")) {
                    ClassNode cn = new ClassNode();
                    new ClassReader(b).accept(cn, 0);
                    classes.put(cn.name, cn);
                } else other.put(e.getName(), b);
            }
        }
        if (!a[3].equals("-")) {
            List<java.net.URL> urls = new ArrayList<>();
            for (String p : a[3].split(File.pathSeparator)) urls.add(new File(p).toURI().toURL());
            libs = new java.net.URLClassLoader(urls.toArray(new java.net.URL[0]), ClassLoader.getPlatformClassLoader());
        }
        prefixes = Arrays.asList(a).subList(4, a.length);
        Map<String, String> wantCls = new HashMap<>(), wantFld = new HashMap<>(), wantMth = new HashMap<>();
        for (String l : Files.readAllLines(Paths.get(a[2]))) {
            if (l.isBlank() || l.startsWith("#")) continue;
            String[] t = l.split("\t");
            if (t[0].equals("c")) wantCls.put(t[1], t[2]);
            else if (t[0].equals("f")) wantFld.put(t[1] + "." + t[2] + ":" + t[3], t[4]);
            else if (t[0].equals("m")) wantMth.put(t[1] + "." + t[2] + " " + t[3], t[4]);
            else if (t[0].equals("p")) paramNames.computeIfAbsent(t[1] + "." + t[2] + " " + t[3], k -> new TreeMap<>()).put(Integer.parseInt(t[4]), t[5]);
        }
        planClasses(wantCls);
        planFields(wantFld);
        for (var e : wantMth.entrySet()) if (e.getValue().startsWith("access$")) e.setValue(accessorName(e.getKey(), e.getValue()));
        planMethods(wantMth);
        write(a[1]);
    }

    static boolean inScope(String internal) {
        for (String p : prefixes) if (internal.startsWith(p)) return true;
        return false;
    }

    static String pkg(String internal) {
        int i = internal.lastIndexOf('/');
        return i < 0 ? "" : internal.substring(0, i + 1);
    }

    static String simple(String internal) {
        return internal.substring(internal.lastIndexOf('/') + 1);
    }

    static boolean obfuscated(String name) {
        return name.length() <= 2 || KW.contains(name);
    }

    // ---------------------------------------------------------------- classes

    static void planClasses(Map<String, String> want) {
        Set<String> taken = new HashSet<>();   // lower-case: names must also be unique on case-insensitive file systems
        for (ClassNode cn : classes.values()) if (!want.containsKey(cn.name) && !(inScope(cn.name) && obfuscated(simple(outer(cn.name)))))
            taken.add(cn.name.toLowerCase());
        for (var e : new TreeMap<>(want).entrySet()) {
            if (!classes.containsKey(e.getKey())) { System.err.println("skip class (absent): " + e.getKey()); continue; }
            String n = e.getValue().contains("/") ? e.getValue() : pkg(e.getKey()) + e.getValue();
            if (!taken.add(n.toLowerCase())) { System.err.println("skip class (name taken): " + e.getKey() + " -> " + n); continue; }
            clsMap.put(e.getKey(), n);
        }
        int seq = 0;
        for (ClassNode cn : classes.values()) {
            if (clsMap.containsKey(cn.name) || cn.name.contains("$") || !inScope(cn.name) || !obfuscated(simple(cn.name))) continue;
            String n;
            do n = pkg(cn.name) + "class_" + seq++; while (!taken.add(n.toLowerCase()));
            clsMap.put(cn.name, n);
        }
        // nested classes follow their outer class
        for (ClassNode cn : classes.values()) {
            int d = cn.name.indexOf('$');
            if (d > 0 && clsMap.containsKey(cn.name.substring(0, d)) && !clsMap.containsKey(cn.name))
                clsMap.put(cn.name, clsMap.get(cn.name.substring(0, d)) + cn.name.substring(d));
        }
    }

    static String outer(String n) {
        int d = n.indexOf('$');
        return d < 0 ? n : n.substring(0, d);
    }

    // ---------------------------------------------------------------- hierarchy

    static List<String> supers(String c) {
        ClassNode cn = classes.get(c);
        List<String> s = new ArrayList<>();
        if (cn == null) return s;
        if (cn.superName != null) s.add(cn.superName);
        s.addAll(cn.interfaces);
        return s;
    }

    static MethodNode declared(String c, String name, String desc) {
        ClassNode cn = classes.get(c);
        if (cn == null) return null;
        for (MethodNode m : cn.methods) if (m.name.equals(name) && m.desc.equals(desc)) return m;
        return null;
    }

    /** True if a non-project supertype of c declares name+desc (so the method overrides library code). */
    static boolean overridesLibrary(String c, String name, String desc, Set<String> seen) {
        if (!seen.add(c)) return false;
        for (String s : supers(c)) {
            if (!classes.containsKey(s)) {
                try {
                    Class<?> k = Class.forName(s.replace('/', '.'), false, libs);
                    for (Class<?> x = k; x != null; x = x.getSuperclass())
                        for (var m : x.getDeclaredMethods()) if (m.getName().equals(name) && Type.getMethodDescriptor(m).equals(desc)) return true;
                    for (Class<?> i : allInterfaces(k))
                        for (var m : i.getDeclaredMethods()) if (m.getName().equals(name) && Type.getMethodDescriptor(m).equals(desc)) return true;
                } catch (ClassNotFoundException | LinkageError e) {
                    return true;   // unknown library type: be safe
                }
            } else if (overridesLibrary(s, name, desc, seen)) return true;
        }
        return false;
    }

    static Set<Class<?>> allInterfaces(Class<?> k) {
        Set<Class<?>> r = new HashSet<>();
        Deque<Class<?>> q = new ArrayDeque<>();
        for (Class<?> x = k; x != null; x = x.getSuperclass()) q.add(x);
        while (!q.isEmpty()) for (Class<?> i : q.poll().getInterfaces()) if (r.add(i)) q.add(i);
        return r;
    }

    // ---------------------------------------------------------------- methods

    /** Union-find over virtual method declarations with the same name+desc along project super/sub type edges. */
    static Map<String, String> parent = new HashMap<>();

    static String find(String x) {
        String p = parent.getOrDefault(x, x);
        if (p.equals(x)) return x;
        String r = find(p);
        parent.put(x, r);
        return r;
    }

    static void union(String x, String y) { parent.put(find(x), find(y)); }

    static void planMethods(Map<String, String> want) {
        // families
        for (ClassNode cn : classes.values())
            for (MethodNode m : cn.methods) {
                String k = cn.name + "." + m.name + " " + m.desc;
                famOf.put(k, k);
                if ((m.access & (Opcodes.ACC_STATIC | Opcodes.ACC_PRIVATE)) != 0 || m.name.startsWith("<")) continue;
                Deque<String> q = new ArrayDeque<>(supers(cn.name));
                Set<String> seen = new HashSet<>();
                while (!q.isEmpty()) {
                    String s = q.poll();
                    if (!seen.add(s) || !classes.containsKey(s)) continue;
                    MethodNode sm = declared(s, m.name, m.desc);
                    if (sm != null && (sm.access & (Opcodes.ACC_STATIC | Opcodes.ACC_PRIVATE)) == 0) union(k, s + "." + m.name + " " + m.desc);
                    q.addAll(supers(s));
                }
            }
        Map<String, List<String>> members = new HashMap<>();
        for (String k : famOf.keySet()) members.computeIfAbsent(find(k), x -> new ArrayList<>()).add(k);
        // requested names
        for (var e : new TreeMap<>(want).entrySet()) {
            if (!famOf.containsKey(e.getKey())) { System.err.println("skip method (absent): " + e.getKey()); continue; }
            String f = find(e.getKey());
            String prev = famName.putIfAbsent(f, e.getValue());
            if (prev != null && !prev.equals(e.getValue())) System.err.println("method family keeps " + prev + ", ignoring " + e.getValue() + " for " + e.getKey());
        }
        // a family that overrides a library method keeps its name
        for (var e : members.entrySet()) {
            boolean lib = false;
            for (String k : e.getValue()) {
                String owner = k.substring(0, k.indexOf('.')), name = k.substring(k.indexOf('.') + 1, k.indexOf(' ')), desc = k.substring(k.indexOf(' ') + 1);
                if (!name.startsWith("<") && overridesLibrary(owner, name, desc, new HashSet<>())) lib = true;
            }
            if (lib && famName.remove(e.getKey()) != null) System.err.println("keep library override name: " + e.getKey());
            if (lib) famName.put(e.getKey(), null);
        }
        // fallbacks + collision check: (class, name, argument types) must stay unique in every class of the family
        int seq = 0;
        Map<String, Set<String>> sigs = new HashMap<>();
        List<String> fams = new ArrayList<>(new TreeSet<>(members.keySet()));
        // requested names first, so fallbacks never steal them
        fams.sort(Comparator.comparing(f -> famName.get(f) == null ? 1 : 0));
        for (String f : fams) {
            List<String> ks = members.get(f);
            String k0 = ks.get(0);
            String name = k0.substring(k0.indexOf('.') + 1, k0.indexOf(' ')), desc = k0.substring(k0.indexOf(' ') + 1);
            if (name.startsWith("<")) continue;
            boolean libKeep = famName.containsKey(f) && famName.get(f) == null;
            String want0 = libKeep ? null : famName.get(f);
            boolean scoped = ks.stream().allMatch(k -> inScope(k.substring(0, k.indexOf('.'))));
            String args = desc.substring(0, desc.indexOf(')') + 1);
            String chosen = want0 != null ? want0 : (!libKeep && scoped && obfuscated(name) ? null : name);
            if (chosen != null && !free(ks, chosen, args, sigs)) {
                if (want0 != null) System.err.println("method name collides, fallback: " + k0 + " -> " + want0);
                chosen = (!libKeep && scoped) ? null : name;
            }
            if (chosen == null) {
                do chosen = "method_" + seq++; while (!free(ks, chosen, args, sigs));
            }
            if (want0 != null && chosen.equals(want0)) famMapped++;
            for (String k : ks) sigs.computeIfAbsent(k.substring(0, k.indexOf('.')), x -> new HashSet<>()).add(chosen + args);
            famName.put(f, chosen);
        }
    }

    /** getX / setX / callX for a static accessor "owner.name desc", from the first member it touches. */
    static String accessorName(String key, String fallback) {
        String owner = key.substring(0, key.indexOf('.')), name = key.substring(key.indexOf('.') + 1, key.indexOf(' '));
        MethodNode m = declared(owner, name, key.substring(key.indexOf(' ') + 1));
        if (m == null) return fallback;
        for (AbstractInsnNode n : m.instructions) {
            if (n instanceof FieldInsnNode f) {
                String o = fieldOwner(f.owner, f.name, f.desc);
                String fn = o == null ? f.name : fldMap.get(o + "." + f.name + ":" + f.desc);
                String cap = Character.toUpperCase(fn.charAt(0)) + fn.substring(1);
                return (n.getOpcode() == Opcodes.GETFIELD || n.getOpcode() == Opcodes.GETSTATIC ? "get" : "set") + cap;
            }
            if (n instanceof MethodInsnNode mi && !mi.name.startsWith("<")) {
                return "call" + Character.toUpperCase(mi.name.charAt(0)) + mi.name.substring(1);
            }
        }
        return fallback;
    }

    /** Local variable table covering the whole method for "this" and the named parameters. */
    static int addParameterTable(MethodNode m, Map<Integer, String> names) {
        LabelNode start = new LabelNode(), end = new LabelNode();
        m.instructions.insert(start);
        m.instructions.add(end);
        m.localVariables = new ArrayList<>();
        int slot = 0, count = 0;
        Set<String> used = new HashSet<>();
        if ((m.access & Opcodes.ACC_STATIC) == 0) {
            m.localVariables.add(new LocalVariableNode("this", "L" + currentOwner + ";", null, start, end, slot++));
            used.add("this");
        }
        Type[] args = Type.getArgumentTypes(m.desc);
        for (int i = 0; i < args.length; i++) {
            String n = names.get(i);
            // a parameter must not shadow a field of the class or its supertypes (static fields are referenced unqualified)
            if (n != null && !KW.contains(n) && n.matches("[A-Za-z_$][A-Za-z0-9_$]*") && !fieldNamesOf(currentOwner).contains(n) && used.add(n)) {
                m.localVariables.add(new LocalVariableNode(n, args[i].getDescriptor(), null, start, end, slot));
                count++;
            }
            slot += args[i].getSize();
        }
        return count;
    }

    static String currentOwner;

    static Set<String> fieldNamesOf(String c) {
        Set<String> r = new HashSet<>();
        Deque<String> q = new ArrayDeque<>(List.of(c));
        Set<String> seen = new HashSet<>();
        while (!q.isEmpty()) {
            String x = q.poll();
            if (!seen.add(x) || !classes.containsKey(x)) continue;
            for (FieldNode f : classes.get(x).fields) r.add(fldMap.getOrDefault(x + "." + f.name + ":" + f.desc, f.name));
            q.addAll(supers(x));
        }
        return r;
    }

    static boolean free(List<String> ks, String name, String args, Map<String, Set<String>> sigs) {
        for (String k : ks) {
            String owner = k.substring(0, k.indexOf('.'));
            // the class itself and its project supertypes (inherited overloads would change resolution)
            Deque<String> q = new ArrayDeque<>(List.of(owner));
            Set<String> seen = new HashSet<>();
            while (!q.isEmpty()) {
                String c = q.poll();
                if (!seen.add(c)) continue;
                if (sigs.getOrDefault(c, Set.of()).contains(name + args)) return false;
                if (classes.containsKey(c)) q.addAll(supers(c));
            }
        }
        return true;
    }

    // ---------------------------------------------------------------- fields

    static void planFields(Map<String, String> want) {
        int seq = 0;
        for (ClassNode cn : classes.values()) {
            Set<String> used = new HashSet<>();
            List<FieldNode> pending = new ArrayList<>();
            // requested names first, then names that stay, then fallbacks
            for (FieldNode f : cn.fields) {
                String n = want.get(cn.name + "." + f.name + ":" + f.desc);
                if (n != null && !KW.contains(n) && used.add(n)) fldMap.put(cn.name + "." + f.name + ":" + f.desc, n);
                else pending.add(f);
            }
            List<FieldNode> later = new ArrayList<>();
            for (FieldNode f : pending) {
                if (!(inScope(cn.name) && obfuscated(f.name)) && used.add(f.name)) fldMap.put(cn.name + "." + f.name + ":" + f.desc, f.name);
                else later.add(f);
            }
            for (FieldNode f : later) {
                String n;
                do n = "field_" + seq++; while (!used.add(n));
                fldMap.put(cn.name + "." + f.name + ":" + f.desc, n);
            }
        }
    }

    static String fieldOwner(String owner, String name, String desc) {
        Deque<String> q = new ArrayDeque<>(List.of(owner));
        Set<String> seen = new HashSet<>();
        while (!q.isEmpty()) {
            String c = q.poll();
            if (!seen.add(c)) continue;
            if (fldMap.containsKey(c + "." + name + ":" + desc)) return c;
            if (classes.containsKey(c)) q.addAll(supers(c));
        }
        return null;
    }

    static String methodFamily(String owner, String name, String desc) {
        Deque<String> q = new ArrayDeque<>(List.of(owner));
        Set<String> seen = new HashSet<>();
        while (!q.isEmpty()) {
            String c = q.poll();
            if (!seen.add(c)) continue;
            String k = c + "." + name + " " + desc;
            if (famOf.containsKey(k)) return find(k);
            if (classes.containsKey(c)) q.addAll(supers(c));
        }
        return null;
    }

    // ---------------------------------------------------------------- output

    static void write(String out) throws IOException {
        Remapper r = new Remapper() {
            @Override public String map(String internalName) { return clsMap.getOrDefault(internalName, internalName); }
            @Override public String mapFieldName(String owner, String name, String desc) {
                String o = fieldOwner(owner, name, desc);
                return o == null ? name : fldMap.get(o + "." + name + ":" + desc);
            }
            @Override public String mapMethodName(String owner, String name, String desc) {
                if (name.startsWith("<")) return name;
                String f = methodFamily(owner, name, desc);
                String n = f == null ? null : famName.get(f);
                return n == null ? name : n;
            }
            @Override public Object mapValue(Object value) {
                if (value instanceof String s && s.indexOf('.') > 0 && !s.contains(" ")) {
                    String m = clsMap.get(s.replace('.', '/'));
                    if (m != null) return m.replace('/', '.');
                }
                return super.mapValue(value);
            }
        };
        // members of an override family without parameter names (abstract/interface declarations, other
        // implementations) take them from a member that has them
        Map<String, Map<Integer, String>> famParams = new HashMap<>();
        for (var e : paramNames.entrySet()) if (famOf.containsKey(e.getKey())) famParams.putIfAbsent(find(e.getKey()), e.getValue());
        for (String k : famOf.keySet()) {
            Map<Integer, String> fp = famParams.get(find(k));
            if (fp != null) paramNames.putIfAbsent(k, fp);
        }
        int named = 0;
        for (ClassNode cn : classes.values())
            for (MethodNode m : cn.methods) {
                Map<Integer, String> pn = paramNames.get(cn.name + "." + m.name + " " + m.desc);
                currentOwner = cn.name;
                if (pn == null) continue;
                if (m.instructions.size() > 0) named += addParameterTable(m, pn);
                else {
                    // no code: names go into a MethodParameters attribute
                    Type[] args = Type.getArgumentTypes(m.desc);
                    m.parameters = new ArrayList<>();
                    for (int i = 0; i < args.length; i++) {
                        String n = pn.get(i);
                        m.parameters.add(new ParameterNode(n != null && !KW.contains(n) ? n : "arg" + i, 0));
                    }
                    named += pn.size();
                }
            }
        System.err.println("parameters named=" + named);
        Map<String, Integer> stats = new TreeMap<>();
        try (ZipOutputStream zo = new ZipOutputStream(new FileOutputStream(out))) {
            for (ClassNode cn : classes.values()) {
                ClassWriter cw = new ClassWriter(0);
                cn.accept(new ClassRemapper(cw, r));
                zo.putNextEntry(new ZipEntry(r.map(cn.name) + ".class"));
                zo.write(cw.toByteArray());
            }
            for (var e : other.entrySet()) {
                zo.putNextEntry(new ZipEntry(e.getKey()));
                zo.write(e.getValue());
            }
        }
        List<String> names = new ArrayList<>();
        for (ClassNode cn : classes.values()) {
            names.add("c\t" + cn.name + "\t" + simple(r.map(cn.name)));
            for (FieldNode f : cn.fields) names.add("f\t" + cn.name + "\t" + f.name + "\t" + f.desc + "\t" + r.mapFieldName(cn.name, f.name, f.desc));
            for (MethodNode m : cn.methods) names.add("m\t" + cn.name + "\t" + m.name + "\t" + m.desc + "\t" + r.mapMethodName(cn.name, m.name, m.desc));
        }
        Files.write(Paths.get(out + ".names.tsv"), names);
        long cm = clsMap.values().stream().filter(v -> !simple(v).startsWith("class_")).count();
        long fm = fldMap.entrySet().stream().filter(e -> !e.getValue().startsWith("field_") && !e.getKey().contains("." + e.getValue() + ":")).count();
        long mm = famMapped;
        System.err.println("classes renamed=" + clsMap.size() + " (named " + cm + "), fields named=" + fm + ", method families named by mapping=" + mm);
    }
}
