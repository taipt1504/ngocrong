import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * Match obfuscated classes/members of a target jar against a named reference build and emit a name mapping.
 *
 *   Matcher <target.jar> <reference.jar|dir> <package-prefix> <out.tsv> [seed.tsv]
 * Only classes under package-prefix are matched by content; classes with the same name on both sides are paired
 * directly. Members of every paired class are matched; only pairs whose names differ are written.
 *
 * Classes are seeded by shared string constants, then refined by aligning the field/method/type reference streams
 * of matched methods: every aligned pair of references votes for the owner class, field or method pairing.
 * Output lines (tab-separated, target names on the left):
 *   c  <class>  <refClass>
 *   f  <class>  <field>  <desc>  <refName>
 *   m  <class>  <method> <desc>  <refName>
 * A seed file in the same format pins pairs (e.g. from a hand review) before matching starts.
 */
public class Matcher {
    static class Side {
        Map<String, ClassNode> classes = new TreeMap<>();
        Map<String, Set<String>> strings = new HashMap<>();
    }

    static Side tgt = new Side(), ref = new Side();
    static String prefix;
    // target -> reference
    static Map<String, String> cls = new HashMap<>();
    static Map<String, String> fld = new HashMap<>();   // owner.name:desc -> owner.name:desc
    static Map<String, String> mth = new HashMap<>();   // owner.name desc -> owner.name desc

    public static void main(String[] a) throws Exception {
        load(Paths.get(a[0]), tgt);
        load(Paths.get(a[1]), ref);
        prefix = a[2];
        if (a.length > 4) seed(Paths.get(a[4]));
        seedIdentity();
        seedClassesByStrings();
        for (int round = 0; round < 12; round++) {
            int before = cls.size() + fld.size() + mth.size();
            matchMethodsInMatchedClasses();
            matchUniqueSignatures();
            vote();
            int after = cls.size() + fld.size() + mth.size();
            System.err.printf("round %d: classes=%d fields=%d methods=%d%n", round, cls.size(), fld.size(), mth.size());
            if (after == before) break;
        }
        write(Paths.get(a[3]));
    }

    // ---------------------------------------------------------------- loading

    static void load(Path p, Side s) throws IOException {
        if (Files.isDirectory(p)) {
            try (var w = Files.walk(p)) {
                for (Path f : (Iterable<Path>) w.filter(x -> x.toString().endsWith(".class"))::iterator) add(s, Files.readAllBytes(f));
            }
        } else {
            try (ZipInputStream in = new ZipInputStream(Files.newInputStream(p))) {
                for (ZipEntry e; (e = in.getNextEntry()) != null; ) if (e.getName().endsWith(".class")) add(s, in.readAllBytes());
            }
        }
    }

    static void add(Side s, byte[] b) {
        ClassNode cn = new ClassNode();
        new ClassReader(b).accept(cn, ClassReader.SKIP_FRAMES);
        s.classes.put(cn.name, cn);
        Set<String> str = new HashSet<>();
        for (MethodNode mn : cn.methods)
            for (AbstractInsnNode n : mn.instructions)
                if (n instanceof LdcInsnNode && ((LdcInsnNode) n).cst instanceof String && ((String) ((LdcInsnNode) n).cst).length() > 1)
                    str.add((String) ((LdcInsnNode) n).cst);
        s.strings.put(cn.name, str);
    }

    static void seed(Path p) throws IOException {
        for (String l : Files.readAllLines(p)) {
            String[] t = l.split("\t");
            if (t.length < 3 || l.startsWith("#")) continue;
            if (t[0].equals("c")) cls.put(t[1], t[2]);
        }
    }

    // ---------------------------------------------------------------- class seeding

    /** Classes (and their members) that kept the same name on both sides are matched to themselves. */
    static void seedIdentity() {
        for (ClassNode tc : tgt.classes.values()) {
            ClassNode rc = ref.classes.get(tc.name);
            if (rc == null) continue;
            cls.put(tc.name, rc.name);
            for (MethodNode tm : tc.methods)
                for (MethodNode rm : rc.methods)
                    if (tm.name.equals(rm.name) && tm.desc.equals(rm.desc)) mth.put(key(tc.name, tm), key(rc.name, rm));
            for (FieldNode tf : tc.fields)
                for (FieldNode rf : rc.fields)
                    if (tf.name.equals(rf.name) && tf.desc.equals(rf.desc)) fld.put(tc.name + "." + tf.name + ":" + tf.desc, rc.name + "." + rf.name + ":" + rf.desc);
        }
        System.err.println("identity classes: " + cls.size());
    }

    static boolean project(Side s, String internal) {
        return internal != null && s.classes.containsKey(internal);
    }

    static double jaccard(Set<String> x, Set<String> y) {
        if (x.isEmpty() || y.isEmpty()) return 0;
        int inter = 0;
        for (String v : x) if (y.contains(v)) inter++;
        return inter / (double) (x.size() + y.size() - inter);
    }

    static void seedClassesByStrings() {
        Map<String, String> best = new HashMap<>();
        Map<String, Double> bestScore = new HashMap<>();
        Map<String, String> rbest = new HashMap<>();
        Map<String, Double> rbestScore = new HashMap<>();
        for (String t : tgt.classes.keySet()) {
            if (!t.startsWith(prefix) || cls.containsKey(t)) continue;
            Set<String> ts = tgt.strings.get(t);
            if (ts.size() < 3) continue;
            for (String r : ref.classes.keySet()) {
                double j = jaccard(ts, ref.strings.get(r));
                if (j > bestScore.getOrDefault(t, 0.0)) { bestScore.put(t, j); best.put(t, r); }
                if (j > rbestScore.getOrDefault(r, 0.0)) { rbestScore.put(r, j); rbest.put(r, t); }
            }
        }
        for (var e : best.entrySet())
            if (bestScore.get(e.getKey()) >= 0.4 && e.getKey().equals(rbest.get(e.getValue())) && !cls.containsValue(e.getValue()))
                cls.put(e.getKey(), e.getValue());
        System.err.println("seeded classes by strings: " + cls.size());
    }

    // ---------------------------------------------------------------- method matching inside matched classes

    /** Descriptor compatibility: JDK types equal, matched project types equal, unmatched project types wildcard. */
    static boolean descCompatible(String td, String rd) {
        Type[] ta = Type.getArgumentTypes(td), ra = Type.getArgumentTypes(rd);
        if (ta.length != ra.length) return false;
        for (int i = 0; i < ta.length; i++) if (!typeCompatible(ta[i], ra[i])) return false;
        return typeCompatible(Type.getReturnType(td), Type.getReturnType(rd));
    }

    static boolean typeCompatible(Type t, Type r) {
        if (t.getSort() != r.getSort()) return false;
        if (t.getSort() == Type.ARRAY) return t.getDimensions() == r.getDimensions() && typeCompatible(t.getElementType(), r.getElementType());
        if (t.getSort() != Type.OBJECT) return true;
        boolean tp = project(tgt, t.getInternalName()), rp = project(ref, r.getInternalName());
        if (tp != rp) return false;
        if (!tp) return t.getInternalName().equals(r.getInternalName());
        String m = cls.get(t.getInternalName());
        return m == null ? !cls.containsValue(r.getInternalName()) : m.equals(r.getInternalName());
    }

    static Set<String> methodStrings(MethodNode mn) {
        Set<String> s = new HashSet<>();
        for (AbstractInsnNode n : mn.instructions)
            if (n instanceof LdcInsnNode && ((LdcInsnNode) n).cst instanceof String) s.add((String) ((LdcInsnNode) n).cst);
        return s;
    }

    static int[] histogram(MethodNode mn) {
        int[] h = new int[16];
        for (AbstractInsnNode n : mn.instructions) {
            int t = n.getType();
            if (t >= 0 && t < 16 && n.getOpcode() >= 0) h[t]++;
        }
        return h;
    }

    static double histSim(int[] a, int[] b) {
        double dot = 0, na = 0, nb = 0;
        for (int i = 0; i < a.length; i++) { dot += a[i] * b[i]; na += a[i] * a[i]; nb += b[i] * b[i]; }
        return na == 0 || nb == 0 ? (na == nb ? 1 : 0) : dot / Math.sqrt(na * nb);
    }

    static int size(MethodNode mn) {
        int c = 0;
        for (AbstractInsnNode n : mn.instructions) if (n.getOpcode() >= 0) c++;
        return c;
    }

    static void matchMethodsInMatchedClasses() {
        for (var e : cls.entrySet()) {
            ClassNode tc = tgt.classes.get(e.getKey()), rc = ref.classes.get(e.getValue());
            if (tc == null || rc == null) continue;
            List<double[]> cand = new ArrayList<>();
            List<MethodNode[]> pairs = new ArrayList<>();
            for (MethodNode tm : tc.methods) {
                if (mth.containsKey(key(tc.name, tm))) continue;
                for (MethodNode rm : rc.methods) {
                    if (mth.containsValue(key(rc.name, rm))) continue;
                    if ((tm.access & Opcodes.ACC_STATIC) != (rm.access & Opcodes.ACC_STATIC)) continue;
                    if (tm.name.startsWith("<") != rm.name.startsWith("<")) continue;
                    if (tm.name.startsWith("<") && !tm.name.equals(rm.name)) continue;
                    if (!descCompatible(tm.desc, rm.desc)) continue;
                    int st = size(tm), sr = size(rm);
                    double sizeSim = Math.min(st, sr) / (double) Math.max(1, Math.max(st, sr));
                    Set<String> ts = methodStrings(tm), rs = methodStrings(rm);
                    double strSim = ts.isEmpty() && rs.isEmpty() ? 0.5 : jaccard(ts, rs);
                    double score = 0.45 * sizeSim + 0.25 * histSim(histogram(tm), histogram(rm)) + 0.30 * strSim;
                    cand.add(new double[] {score});
                    pairs.add(new MethodNode[] {tm, rm});
                }
            }
            // greedy by score, each side once; demand a margin over the runner-up for the same target method
            Integer[] idx = new Integer[cand.size()];
            for (int i = 0; i < idx.length; i++) idx[i] = i;
            Arrays.sort(idx, (x, y) -> Double.compare(cand.get(y)[0], cand.get(x)[0]));
            Set<MethodNode> usedT = new HashSet<>(), usedR = new HashSet<>();
            for (int i : idx) {
                MethodNode tm = pairs.get(i)[0], rm = pairs.get(i)[1];
                double s = cand.get(i)[0];
                if (s < 0.80 || usedT.contains(tm) || usedR.contains(rm)) continue;
                double second = 0;
                for (int j = 0; j < pairs.size(); j++)
                    if (j != i && (pairs.get(j)[0] == tm || pairs.get(j)[1] == rm) && !usedT.contains(pairs.get(j)[0]) && !usedR.contains(pairs.get(j)[1]))
                        second = Math.max(second, cand.get(j)[0]);
                if (s - second < 0.05) continue;
                usedT.add(tm); usedR.add(rm);
                mth.put(key(tc.name, tm), key(rc.name, rm));
            }
        }
    }

    /** In a matched class pair, an unmatched method whose descriptor (under the class mapping) and static-ness is
     *  unique among the unmatched methods on both sides is paired. */
    static void matchUniqueSignatures() {
        for (var e : cls.entrySet()) {
            ClassNode tc = tgt.classes.get(e.getKey()), rc = ref.classes.get(e.getValue());
            if (tc == null || rc == null) continue;
            for (MethodNode tm : tc.methods) {
                if (tm.name.startsWith("<") || mth.containsKey(key(tc.name, tm))) continue;
                List<MethodNode> rs = new ArrayList<>();
                for (MethodNode rm : rc.methods)
                    if (!rm.name.startsWith("<") && !mth.containsValue(key(rc.name, rm)) && (tm.access & Opcodes.ACC_STATIC) == (rm.access & Opcodes.ACC_STATIC)
                        && descCompatible(tm.desc, rm.desc)) rs.add(rm);
                if (rs.size() != 1) continue;
                int back = 0;
                for (MethodNode t2 : tc.methods)
                    if (!t2.name.startsWith("<") && !mth.containsKey(key(tc.name, t2)) && (t2.access & Opcodes.ACC_STATIC) == (rs.get(0).access & Opcodes.ACC_STATIC)
                        && descCompatible(t2.desc, rs.get(0).desc)) back++;
                if (back == 1) mth.put(key(tc.name, tm), key(rc.name, rs.get(0)));
            }
        }
    }

    static String key(String owner, MethodNode m) { return owner + "." + m.name + " " + m.desc; }

    // ---------------------------------------------------------------- reference-stream alignment voting

    /** One project-relevant reference in a method body. kind: F field, M method, T type. */
    record Ref(char kind, int op, String owner, String name, String desc) {}

    static List<Ref> stream(Side s, MethodNode mn) {
        List<Ref> out = new ArrayList<>();
        for (AbstractInsnNode n : mn.instructions) {
            if (n instanceof FieldInsnNode f && project(s, f.owner)) out.add(new Ref('F', n.getOpcode(), f.owner, f.name, f.desc));
            else if (n instanceof MethodInsnNode m && project(s, m.owner)) out.add(new Ref('M', n.getOpcode(), m.owner, m.name, m.desc));
            else if (n instanceof TypeInsnNode t && project(s, elem(t.desc))) out.add(new Ref('T', n.getOpcode(), elem(t.desc), "", ""));
        }
        return out;
    }

    static String elem(String d) {
        if (d.startsWith("[")) {
            Type t = Type.getType(d).getElementType();
            return t.getSort() == Type.OBJECT ? t.getInternalName() : "";
        }
        return d;
    }

    static boolean refCompatible(Ref t, Ref r) {
        if (t.kind != r.kind || t.op != r.op) return false;
        String mo = cls.get(t.owner);
        if (mo != null && !mo.equals(r.owner)) return false;
        if (mo == null && cls.containsValue(r.owner)) return false;
        if (t.kind == 'F') return typeCompatible(Type.getType(t.desc), Type.getType(r.desc));
        if (t.kind == 'M') return descCompatible(t.desc, r.desc);
        return true;
    }

    static Map<String, Map<String, Integer>> votesC = new HashMap<>(), votesF = new HashMap<>(), votesM = new HashMap<>();

    static void addVote(Map<String, Map<String, Integer>> v, String a, String b) {
        v.computeIfAbsent(a, k -> new HashMap<>()).merge(b, 1, Integer::sum);
    }

    static void vote() {
        votesC.clear(); votesF.clear(); votesM.clear();
        for (var e : mth.entrySet()) {
            MethodNode tm = method(tgt, e.getKey()), rm = method(ref, e.getValue());
            if (tm == null || rm == null) continue;
            List<Ref> ts = stream(tgt, tm), rs = stream(ref, rm);
            // LCS alignment
            int n = ts.size(), m = rs.size();
            if ((long) n * m > 4_000_000) continue;
            int[][] dp = new int[n + 1][m + 1];
            for (int i = n - 1; i >= 0; i--)
                for (int j = m - 1; j >= 0; j--)
                    dp[i][j] = refCompatible(ts.get(i), rs.get(j)) ? dp[i + 1][j + 1] + 1 : Math.max(dp[i + 1][j], dp[i][j + 1]);
            for (int i = 0, j = 0; i < n && j < m; ) {
                if (refCompatible(ts.get(i), rs.get(j)) && dp[i][j] == dp[i + 1][j + 1] + 1) {
                    Ref t = ts.get(i), r = rs.get(j);
                    addVote(votesC, t.owner, r.owner);
                    if (t.kind == 'F') addVote(votesF, t.owner + "." + t.name + ":" + t.desc, r.owner + "." + r.name + ":" + r.desc);
                    if (t.kind == 'M') addVote(votesM, t.owner + "." + t.name + " " + t.desc, r.owner + "." + r.name + " " + r.desc);
                    i++; j++;
                } else if (dp[i + 1][j] >= dp[i][j + 1]) i++;
                else j++;
            }
        }
        accept(votesC, cls, 3, true);
        accept(votesF, fld, 2, false);
        accept(votesM, mth, 2, false);
    }

    /** Accept a target->ref pair if it has min votes, >= 75% of the target's votes and is the ref's top target too. */
    static void accept(Map<String, Map<String, Integer>> v, Map<String, String> into, int min, boolean classes) {
        Map<String, String> rTop = new HashMap<>();
        Map<String, Integer> rTopN = new HashMap<>();
        for (var e : v.entrySet())
            for (var x : e.getValue().entrySet())
                if (x.getValue() > rTopN.getOrDefault(x.getKey(), 0)) { rTopN.put(x.getKey(), x.getValue()); rTop.put(x.getKey(), e.getKey()); }
        Set<String> taken = new HashSet<>(into.values());
        for (var e : v.entrySet()) {
            if (into.containsKey(e.getKey())) continue;
            int total = 0, best = 0;
            String bestR = null;
            for (var x : e.getValue().entrySet()) { total += x.getValue(); if (x.getValue() > best) { best = x.getValue(); bestR = x.getKey(); } }
            if (best < min || best < 0.75 * total || taken.contains(bestR) || !e.getKey().equals(rTop.get(bestR))) continue;
            if (classes) {
                if (!e.getKey().startsWith(prefix)) continue;
            } else {
                // members: owners must already be matched consistently, and the member must be declared there
                String to = e.getKey().substring(0, e.getKey().indexOf('.')), ro = bestR.substring(0, bestR.indexOf('.'));
                if (!ro.equals(cls.get(to))) continue;
            }
            into.put(e.getKey(), bestR);
            taken.add(bestR);
        }
    }

    static MethodNode method(Side s, String k) {
        int dot = k.indexOf('.'), sp = k.indexOf(' ');
        ClassNode cn = s.classes.get(k.substring(0, dot));
        if (cn == null) return null;
        for (MethodNode mn : cn.methods) if (mn.name.equals(k.substring(dot + 1, sp)) && mn.desc.equals(k.substring(sp + 1))) return mn;
        return null;
    }

    // ---------------------------------------------------------------- output

    static boolean sameName(String t, String r, char end) {
        return t.substring(t.indexOf('.') + 1, t.indexOf(end)).equals(r.substring(r.indexOf('.') + 1, r.indexOf(end)));
    }

    static void write(Path out) throws IOException {
        List<String> lines = new ArrayList<>();
        cls.entrySet().removeIf(e -> !e.getKey().startsWith(prefix) || e.getKey().equals(e.getValue()));
        fld.entrySet().removeIf(e -> sameName(e.getKey(), e.getValue(), ':'));
        mth.entrySet().removeIf(e -> sameName(e.getKey(), e.getValue(), ' '));
        for (var e : new TreeMap<>(cls).entrySet()) lines.add("c\t" + e.getKey() + "\t" + e.getValue());
        for (var e : new TreeMap<>(fld).entrySet()) {
            String t = e.getKey(), r = e.getValue();
            int td = t.indexOf('.'), tc = t.indexOf(':');
            lines.add("f\t" + t.substring(0, td) + "\t" + t.substring(td + 1, tc) + "\t" + t.substring(tc + 1) + "\t" + r.substring(r.indexOf('.') + 1, r.indexOf(':')));
        }
        for (var e : new TreeMap<>(mth).entrySet()) {
            String t = e.getKey(), r = e.getValue();
            int td = t.indexOf('.'), ts = t.indexOf(' ');
            if (t.substring(td + 1, ts).startsWith("<")) continue;
            lines.add("m\t" + t.substring(0, td) + "\t" + t.substring(td + 1, ts) + "\t" + t.substring(ts + 1) + "\t" + r.substring(r.indexOf('.') + 1, r.indexOf(' ')));
        }
        Files.write(out, lines);
    }
}
