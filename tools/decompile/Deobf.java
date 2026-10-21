import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * Fold obfuscated integer constants: Deobf <in.jar> <out.jar>
 *  - static int[] tables filled once with constant expressions (T[i] reads -> constant)
 *  - x ^ k ^ k with the same static int k -> x
 *  - adjacent constant arithmetic (x ^ k ^ k, (a + b) ^ c ...) -> constant
 *  - "str".length() -> constant
 *  - constant conditional branches -> GOTO / removed
 *  - optional XOR string decryptor: Deobf <in.jar> <out.jar> <owner/Class.method> <key>
 *    LDC "s"; INVOKESTATIC owner.method(String)String -> LDC decrypted
 *  - per-class decryptors "static String mS(int,int,int)" over tables fD (filled by mS_i*) and
 *    other folded tables: calls with constant arguments are evaluated by a small interpreter
 *  - local variable tables dropped (obfuscated names on wrong slots mislead the decompiler)
 *  - decryptors left without callers are removed with their tables and <clinit> setup
 *  - folded tables no longer read anywhere are removed with their filler method, and the x ^ k ^ k keys are
 *    removed: static final ints assigned in <clinit>, never read, holding a large value shared by 10+ classes (a real
 *    constant such as Command.BACK is also never read by bytecode, but is read by reflection)
 *  - fields reordered to the order <clinit> / the first constructor assign them: decompilers emit initializers
 *    at the field declaration, so a shuffled field table would change initialization order
 *  - ACC_SYNTHETIC cleared on members without '$' in the name (obfuscator marks real members synthetic,
 *    which makes decompilers hide them); bridges and compiler members (this$0, val$x, access$000) keep it,
 *    except javac 1.4 class-literal caches "class$..." whose uses the decompiler does not resugar
 */
public class Deobf {
    static Map<String, int[]> tables = new HashMap<>();   // owner.name -> values
    static Map<String, ClassNode> classes = new LinkedHashMap<>();
    static Map<String, byte[]> other = new LinkedHashMap<>();

    static String strOwner, strName, strKey;

    public static void main(String[] a) throws Exception {
        if (a.length >= 4) {
            int dot = a[2].lastIndexOf('.');
            strOwner = a[2].substring(0, dot); strName = a[2].substring(dot + 1); strKey = a[3];
        }
        try (ZipInputStream in = new ZipInputStream(new FileInputStream(a[0]))) {
            for (ZipEntry e; (e = in.getNextEntry()) != null; ) {
                byte[] b = in.readAllBytes();
                if (e.getName().endsWith(".class")) {
                    ClassNode cn = new ClassNode();
                    new ClassReader(b).accept(cn, 0);
                    classes.put(e.getName(), cn);
                } else other.put(e.getName(), b);
            }
        }
        // Writers per field: any PUTSTATIC / array store site outside the table initializer disqualifies it.
        for (ClassNode cn : classes.values()) {
            if (cn.name.indexOf('$') < 0) cn.access &= ~Opcodes.ACC_SYNTHETIC;
            for (FieldNode f : cn.fields) if (f.name.indexOf('$') < 0 || f.name.startsWith("class$")) f.access &= ~Opcodes.ACC_SYNTHETIC;
            for (MethodNode mn : cn.methods) {
                mn.localVariables = null; mn.parameters = null;
                if ((mn.name.indexOf('$') < 0 || mn.name.equals("class$")) && (mn.access & Opcodes.ACC_BRIDGE) == 0) mn.access &= ~Opcodes.ACC_SYNTHETIC;
            }
        }
        int folded = 0;
        for (int pass = 0; pass < 10; pass++) {
            int before = folded;
            for (ClassNode cn : classes.values()) findTables(cn);
            for (ClassNode cn : classes.values()) findShortTables(cn);
            for (ClassNode cn : classes.values())
                for (MethodNode mn : cn.methods) folded += fold(mn);
            if (folded == before) break;
        }
        int removed = 0;
        for (ClassNode cn : classes.values()) removed += removeDeadDecryptor(cn);
        Map<Integer, Integer> keyValues = new HashMap<>();
        for (ClassNode cn : classes.values()) {
            MethodNode ci = findMethod(cn.name, "<clinit>", "()V");
            if (ci == null) continue;
            Set<Integer> seen = new HashSet<>();
            for (AbstractInsnNode n : ci.instructions)
                if (n.getOpcode() == Opcodes.PUTSTATIC && ((FieldInsnNode) n).desc.equals("I") && constOf(prev(n)) != null) seen.add(constOf(prev(n)));
            for (Integer v : seen) keyValues.merge(v, 1, Integer::sum);
        }
        for (var e : keyValues.entrySet()) if (e.getValue() >= 10 && Math.abs((long) e.getKey()) > 0xFFFF) markerKeys.add(e.getKey());
        int dead = 0;
        for (ClassNode cn : classes.values()) dead += removeDeadTables(cn);
        System.err.println("dead tables/keys removed=" + dead);
        for (ClassNode cn : classes.values()) orderFields(cn);
        System.err.println("tables=" + tables.size() + " folds=" + folded + " decryptorsRemoved=" + removed);
        try (ZipOutputStream out = new ZipOutputStream(new FileOutputStream(a[1]))) {
            for (Map.Entry<String, ClassNode> e : classes.entrySet()) {
                ClassWriter cw = new ClassWriter(e.getValue().version >= Opcodes.V1_6 ? ClassWriter.COMPUTE_FRAMES : ClassWriter.COMPUTE_MAXS) {
                    @Override protected String getCommonSuperClass(String t1, String t2) { return "java/lang/Object"; }
                };
                e.getValue().accept(cw);
                out.putNextEntry(new ZipEntry(e.getKey()));
                out.write(cw.toByteArray());
            }
            for (Map.Entry<String, byte[]> e : other.entrySet()) {
                out.putNextEntry(new ZipEntry(e.getKey()));
                out.write(e.getValue());
            }
        }
    }

    static Integer constOf(AbstractInsnNode n) {
        if (n == null) return null;
        int op = n.getOpcode();
        if (op >= Opcodes.ICONST_M1 && op <= Opcodes.ICONST_5) return op - Opcodes.ICONST_0;
        if (op == Opcodes.BIPUSH || op == Opcodes.SIPUSH) return ((IntInsnNode) n).operand;
        if (op == Opcodes.LDC && ((LdcInsnNode) n).cst instanceof Integer) return (Integer) ((LdcInsnNode) n).cst;
        return null;
    }

    static AbstractInsnNode push(int v) {
        if (v >= -1 && v <= 5) return new InsnNode(Opcodes.ICONST_0 + v);
        if (v >= Byte.MIN_VALUE && v <= Byte.MAX_VALUE) return new IntInsnNode(Opcodes.BIPUSH, v);
        if (v >= Short.MIN_VALUE && v <= Short.MAX_VALUE) return new IntInsnNode(Opcodes.SIPUSH, v);
        return new LdcInsnNode(v);
    }

    /** Previous real instruction; null if a label (possible jump target) or other structure is crossed. */
    static AbstractInsnNode prev(AbstractInsnNode n) {
        AbstractInsnNode p = n.getPrevious();
        while (p != null && (p.getType() == AbstractInsnNode.LINE || p.getType() == AbstractInsnNode.FRAME)) p = p.getPrevious();
        if (p == null || p.getType() == AbstractInsnNode.LABEL) return null;
        return p;
    }

    static boolean isWriteOf(AbstractInsnNode n, String owner, String name) {
        return n instanceof FieldInsnNode && n.getOpcode() == Opcodes.PUTSTATIC
            && ((FieldInsnNode) n).owner.equals(owner) && ((FieldInsnNode) n).name.equals(name) && ((FieldInsnNode) n).desc.equals("[I");
    }

    /** A table: static int[] field assigned exactly once, in a static void ()V method that only stores constants into it. */
    static void findTables(ClassNode cn) {
        for (FieldNode f : cn.fields) {
            if ((f.access & Opcodes.ACC_STATIC) == 0 || !f.desc.equals("[I")) continue;
            MethodNode init = null;
            int writes = 0;
            for (ClassNode c2 : classes.values())
                for (MethodNode mn : c2.methods)
                    for (AbstractInsnNode n : mn.instructions)
                        if (isWriteOf(n, cn.name, f.name)) { writes++; init = mn; }
            if (writes != 1 || !init.desc.equals("()V")) continue;
            int[] vals = evalTable(cn.name, f.name, init);
            if (vals != null && !escapes(cn.name, f.name, init)) tables.put(cn.name + "." + f.name, vals);
        }
    }

    /** True if the table reference is used other than as "GETSTATIC; <index expr>; IALOAD" outside its initializer. */
    static boolean escapes(String owner, String name, MethodNode init) {
        for (ClassNode c2 : classes.values())
            for (MethodNode mn : c2.methods) {
                if (mn == init) continue;
                for (AbstractInsnNode n : mn.instructions) {
                    if (!(n instanceof FieldInsnNode) || n.getOpcode() != Opcodes.GETSTATIC) continue;
                    FieldInsnNode fn = (FieldInsnNode) n;
                    if (!fn.owner.equals(owner) || !fn.name.equals(name) || !fn.desc.equals("[I")) continue;
                    if (!readOnly(fn)) return true;
                }
            }
        return false;
    }

    static boolean readAnywhere(String owner, String name, String desc) {
        for (ClassNode c2 : classes.values())
            for (MethodNode mn : c2.methods)
                for (AbstractInsnNode n : mn.instructions)
                    if (n.getOpcode() == Opcodes.GETSTATIC && ((FieldInsnNode) n).owner.equals(owner)
                        && ((FieldInsnNode) n).name.equals(name) && ((FieldInsnNode) n).desc.equals(desc)) return true;
        return false;
    }

    static Set<Integer> markerKeys = new HashSet<>();

    static int removeDeadTables(ClassNode cn) {
        int removed = 0;
        MethodNode clinit = findMethod(cn.name, "<clinit>", "()V");
        for (FieldNode f : new ArrayList<>(cn.fields)) {
            if ((f.access & Opcodes.ACC_STATIC) == 0 || clinit == null) continue;
            if (f.desc.equals("[I") && tables.containsKey(cn.name + "." + f.name)) {
                // filler: static ()V method whose only field accesses are to this table; called once from <clinit>
                MethodNode filler = null;
                for (MethodNode mn : cn.methods)
                    for (AbstractInsnNode n : mn.instructions)
                        if (isWriteOf(n, cn.name, f.name)) filler = mn;
                if (filler == null || filler == clinit || filler.name.startsWith("<") || !filler.desc.equals("()V")) continue;
                boolean usedElsewhere = false;
                for (ClassNode c2 : classes.values())
                    for (MethodNode mn : c2.methods) {
                        if (mn == filler) continue;
                        for (AbstractInsnNode n : mn.instructions)
                            if (n instanceof FieldInsnNode fi && fi.owner.equals(cn.name) && fi.name.equals(f.name) && fi.desc.equals("[I")) usedElsewhere = true;
                    }
                for (AbstractInsnNode n : filler.instructions)
                    if (n instanceof FieldInsnNode fi && !(fi.owner.equals(cn.name) && fi.name.equals(f.name))) usedElsewhere = true;
                if (usedElsewhere) continue;
                AbstractInsnNode call = null;
                int calls = 0;
                for (ClassNode c2 : classes.values())
                    for (MethodNode mn : c2.methods)
                        for (AbstractInsnNode n : mn.instructions)
                            if (n instanceof MethodInsnNode m && m.owner.equals(cn.name) && m.name.equals(filler.name) && m.desc.equals("()V")) {
                                calls++;
                                if (mn == clinit) call = n;
                            }
                if (calls != 1 || call == null) continue;
                clinit.instructions.remove(call);
                cn.methods.remove(filler);
                cn.fields.remove(f);
                removed++;
            } else if (f.desc.equals("I") && (f.access & Opcodes.ACC_FINAL) != 0 && !readAnywhere(cn.name, f.name, f.desc)) {
                // never-read final static int assigned once in <clinit> from a constant
                AbstractInsnNode put = null;
                int puts = 0;
                for (AbstractInsnNode n : clinit.instructions)
                    if (n.getOpcode() == Opcodes.PUTSTATIC && ((FieldInsnNode) n).owner.equals(cn.name) && ((FieldInsnNode) n).name.equals(f.name)
                        && ((FieldInsnNode) n).desc.equals("I")) { puts++; put = n; }
                if (puts != 1 || constOf(prev(put)) == null || !markerKeys.contains(constOf(prev(put)))) continue;
                clinit.instructions.remove(prev(put));
                clinit.instructions.remove(put);
                cn.fields.remove(f);
                removed++;
            }
        }
        boolean empty = true;
        for (AbstractInsnNode n : clinit == null ? new InsnList() : clinit.instructions)
            if (n.getOpcode() >= 0 && n.getOpcode() != Opcodes.RETURN) empty = false;
        if (clinit != null && empty && removed > 0) cn.methods.remove(clinit);
        return removed;
    }

    static void orderFields(ClassNode cn) {
        Map<String, Integer> pos = new HashMap<>();
        MethodNode clinit = findMethod(cn.name, "<clinit>", "()V");
        MethodNode init = null;
        for (MethodNode mn : cn.methods) if (mn.name.equals("<init>")) { init = mn; break; }
        for (MethodNode mn : Arrays.asList(clinit, init)) {
            if (mn == null) continue;
            int i = 0;
            for (AbstractInsnNode n : mn.instructions) {
                i++;
                if ((n.getOpcode() == Opcodes.PUTSTATIC || n.getOpcode() == Opcodes.PUTFIELD) && ((FieldInsnNode) n).owner.equals(cn.name))
                    pos.putIfAbsent(((FieldInsnNode) n).name + ((FieldInsnNode) n).desc, i);
            }
        }
        List<FieldNode> statics = new ArrayList<>(), inst = new ArrayList<>();
        for (FieldNode f : cn.fields) ((f.access & Opcodes.ACC_STATIC) != 0 ? statics : inst).add(f);
        Comparator<FieldNode> c = Comparator.comparingInt(f -> pos.getOrDefault(f.name + f.desc, Integer.MAX_VALUE));
        statics.sort(c); inst.sort(c);   // stable: unassigned fields keep their relative order at the end
        cn.fields.clear(); cn.fields.addAll(statics); cn.fields.addAll(inst);
    }

    static boolean called(String owner, String name, String desc) {
        for (ClassNode c2 : classes.values())
            for (MethodNode mn : c2.methods)
                for (AbstractInsnNode n : mn.instructions)
                    if (n instanceof MethodInsnNode && ((MethodInsnNode) n).owner.equals(owner)
                        && ((MethodInsnNode) n).name.equals(name) && ((MethodInsnNode) n).desc.equals(desc)) return true;
        return false;
    }

    /** Drop "String mS(int,int,int)", its short[] table, its ([S)V fillers and their <clinit> setup once no call remains. */
    static int removeDeadDecryptor(ClassNode cn) {
        MethodNode ms = findMethod(cn.name, "mS", "(III)Ljava/lang/String;");
        MethodNode clinit = findMethod(cn.name, "<clinit>", "()V");
        if (ms == null || clinit == null || called(cn.name, "mS", ms.desc)) return 0;
        Set<String> tbl = new HashSet<>();
        for (AbstractInsnNode n : ms.instructions)
            if (n.getOpcode() == Opcodes.GETSTATIC && ((FieldInsnNode) n).owner.equals(cn.name) && ((FieldInsnNode) n).desc.equals("[S"))
                tbl.add(((FieldInsnNode) n).name);
        if (tbl.size() != 1 || !shortTables.containsKey(cn.name + "." + tbl.iterator().next())) return 0;
        String fd = tbl.iterator().next();
        // Every other use of the table must be in <clinit> setup; the setup is "N; NEWARRAY; PUTSTATIC" and "GETSTATIC; INVOKESTATIC filler".
        Set<String> fillers = new HashSet<>();
        List<AbstractInsnNode> kill = new ArrayList<>();
        for (AbstractInsnNode n : clinit.instructions) {
            if (!(n instanceof FieldInsnNode) || !((FieldInsnNode) n).owner.equals(cn.name) || !((FieldInsnNode) n).name.equals(fd)) continue;
            if (n.getOpcode() == Opcodes.PUTSTATIC) { kill.add(prev(prev(n))); kill.add(prev(n)); kill.add(n); }
            else if (n.getNext() instanceof MethodInsnNode && n.getNext().getOpcode() == Opcodes.INVOKESTATIC) {
                kill.add(n); kill.add(n.getNext()); fillers.add(((MethodInsnNode) n.getNext()).name);
            } else return 0;
        }
        for (MethodNode mn : cn.methods)
            if (mn != clinit && mn != ms && !fillers.contains(mn.name))
                for (AbstractInsnNode n : mn.instructions)
                    if (n instanceof FieldInsnNode && ((FieldInsnNode) n).owner.equals(cn.name) && ((FieldInsnNode) n).name.equals(fd)) return 0;
        for (AbstractInsnNode n : kill) clinit.instructions.remove(n);
        cn.methods.remove(ms);
        cn.methods.removeIf(m -> fillers.contains(m.name) && m.desc.equals("([S)V"));
        cn.fields.removeIf(f -> f.name.equals(fd) && f.desc.equals("[S"));
        boolean empty = true;
        for (AbstractInsnNode n : clinit.instructions) if (n.getOpcode() >= 0 && n.getOpcode() != Opcodes.RETURN) empty = false;
        if (empty) cn.methods.remove(clinit);
        return 1;
    }

    static Map<String, short[]> shortTables = new HashMap<>();   // owner.name -> values

    static MethodNode findMethod(String owner, String name, String desc) {
        ClassNode cn = classes.get(owner + ".class");
        if (cn == null) return null;
        for (MethodNode mn : cn.methods) if (mn.name.equals(name) && mn.desc.equals(desc)) return mn;
        return null;
    }

    /** static short[] F created in <clinit> as "new short[N]" and filled only by static ([S)V helpers that store constants. */
    static void findShortTables(ClassNode cn) {
        MethodNode clinit = findMethod(cn.name, "<clinit>", "()V");
        if (clinit == null) return;
        for (FieldNode f : cn.fields) {
            if ((f.access & Opcodes.ACC_STATIC) == 0 || !f.desc.equals("[S") || shortTables.containsKey(cn.name + "." + f.name)) continue;
            short[] vals = null;
            boolean ok = true;
            for (AbstractInsnNode n : clinit.instructions) {
                if (n.getOpcode() == Opcodes.PUTSTATIC && ((FieldInsnNode) n).owner.equals(cn.name) && ((FieldInsnNode) n).name.equals(f.name)) {
                    AbstractInsnNode na = prev(n), sz = na == null ? null : prev(na);
                    if (vals != null || na == null || na.getOpcode() != Opcodes.NEWARRAY || constOf(sz) == null) { ok = false; break; }
                    vals = new short[constOf(sz)];
                } else if (n.getOpcode() == Opcodes.INVOKESTATIC && vals != null && ((MethodInsnNode) n).desc.equals("([S)V")
                        && ((MethodInsnNode) n).owner.equals(cn.name)) {
                    AbstractInsnNode g = prev(n);
                    if (!(g instanceof FieldInsnNode) || !((FieldInsnNode) g).name.equals(f.name)) continue;
                    MethodNode h = findMethod(cn.name, ((MethodInsnNode) n).name, "([S)V");
                    if (h == null || Interp.run(cn.name, h, new Object[] {vals}) != Interp.VOID) { ok = false; break; }
                }
            }
            if (!ok || vals == null) continue;
            // Only clinit writes the field; array elements only stored by the ([S)V helpers (they get the array as a parameter).
            for (ClassNode c2 : classes.values())
                for (MethodNode mn : c2.methods)
                    for (AbstractInsnNode n : mn.instructions)
                        if (n.getOpcode() == Opcodes.PUTSTATIC && mn != clinit && ((FieldInsnNode) n).owner.equals(cn.name)
                            && ((FieldInsnNode) n).name.equals(f.name)) ok = false;
            if (ok) shortTables.put(cn.name + "." + f.name, vals);
        }
    }

    /** Interpreter for pure static methods over int/char/short arrays, folded tables and String construction. */
    static class Interp {
        static final Object VOID = new Object();

        static Object run(String owner, MethodNode mn, Object[] args) {
            try {
                return exec(mn, args);
            } catch (RuntimeException e) {
                return null;
            }
        }

        static int i(Object o) { return (Integer) o; }

        static Object exec(MethodNode mn, Object[] args) {
            Object[] loc = new Object[Math.max(mn.maxLocals, args.length) + 1];
            System.arraycopy(args, 0, loc, 0, args.length);
            Deque<Object> st = new ArrayDeque<>();
            AbstractInsnNode n = mn.instructions.getFirst();
            for (int steps = 0; n != null; steps++) {
                if (steps > 1_000_000) throw new IllegalStateException("too long");
                int op = n.getOpcode();
                AbstractInsnNode next = n.getNext();
                Integer c = constOf(n);
                if (op < 0) { n = next; continue; }
                if (c != null) st.push(c);
                else if (binop(op) != null) { int b = i(st.pop()), a = i(st.pop()); st.push(binop(op).apply(a, b)); }
                else switch (op) {
                    case Opcodes.ILOAD: case Opcodes.ALOAD: st.push(loc[((VarInsnNode) n).var]); break;
                    case Opcodes.ISTORE: case Opcodes.ASTORE: loc[((VarInsnNode) n).var] = st.pop(); break;
                    case Opcodes.IINC: { IincInsnNode x = (IincInsnNode) n; loc[x.var] = i(loc[x.var]) + x.incr; break; }
                    case Opcodes.INEG: st.push(-i(st.pop())); break;
                    case Opcodes.IDIV: { int b = i(st.pop()), a = i(st.pop()); st.push(a / b); break; }
                    case Opcodes.IREM: { int b = i(st.pop()), a = i(st.pop()); st.push(a % b); break; }
                    case Opcodes.I2C: st.push((int) (char) i(st.pop())); break;
                    case Opcodes.I2S: st.push((int) (short) i(st.pop())); break;
                    case Opcodes.I2B: st.push((int) (byte) i(st.pop())); break;
                    case Opcodes.DUP: st.push(st.peek()); break;
                    case Opcodes.POP: st.pop(); break;
                    case Opcodes.NEWARRAY: {
                        int len = i(st.pop()), t = ((IntInsnNode) n).operand;
                        st.push(t == Opcodes.T_CHAR ? new char[len] : t == Opcodes.T_SHORT ? new short[len] : t == Opcodes.T_INT ? new int[len] : null);
                        if (st.peek() == null) throw new IllegalStateException();
                        break;
                    }
                    case Opcodes.ARRAYLENGTH: st.push(java.lang.reflect.Array.getLength(st.pop())); break;
                    case Opcodes.IALOAD: { int x = i(st.pop()); st.push(((int[]) st.pop())[x]); break; }
                    case Opcodes.CALOAD: { int x = i(st.pop()); st.push((int) ((char[]) st.pop())[x]); break; }
                    case Opcodes.SALOAD: { int x = i(st.pop()); st.push((int) ((short[]) st.pop())[x]); break; }
                    case Opcodes.CASTORE: { int v = i(st.pop()), x = i(st.pop()); ((char[]) st.pop())[x] = (char) v; break; }
                    case Opcodes.SASTORE: { int v = i(st.pop()), x = i(st.pop()); ((short[]) st.pop())[x] = (short) v; break; }
                    case Opcodes.IASTORE: { int v = i(st.pop()), x = i(st.pop()); ((int[]) st.pop())[x] = v; break; }
                    case Opcodes.GETSTATIC: {
                        FieldInsnNode f = (FieldInsnNode) n;
                        Object v = f.desc.equals("[I") ? tables.get(f.owner + "." + f.name) : f.desc.equals("[S") ? shortTables.get(f.owner + "." + f.name) : null;
                        if (v == null) throw new IllegalStateException("unknown static " + f.owner + "." + f.name);
                        st.push(v.getClass() == int[].class ? ((int[]) v).clone() : ((short[]) v).clone());
                        break;
                    }
                    case Opcodes.NEW:
                        if (!((TypeInsnNode) n).desc.equals("java/lang/String")) throw new IllegalStateException();
                        st.push(new StringBuilder()); break;
                    case Opcodes.INVOKESPECIAL: {
                        MethodInsnNode m = (MethodInsnNode) n;
                        if (!m.owner.equals("java/lang/String") || !m.name.equals("<init>") || !m.desc.equals("([C)V")) throw new IllegalStateException();
                        char[] cs = (char[]) st.pop(); StringBuilder sb = (StringBuilder) st.pop(); sb.append(cs);
                        // the DUP'd reference left on the stack becomes the String
                        if (st.peek() == sb) { st.pop(); st.push(sb.toString()); }
                        break;
                    }
                    case Opcodes.INVOKEVIRTUAL: {
                        MethodInsnNode m = (MethodInsnNode) n;
                        if (m.owner.equals("java/lang/String") && m.name.equals("intern")) break;
                        throw new IllegalStateException();
                    }
                    case Opcodes.GOTO: n = ((JumpInsnNode) n).label; continue;
                    case Opcodes.ARETURN: return st.pop();
                    case Opcodes.RETURN: return VOID;
                    default:
                        if (op >= Opcodes.IFEQ && op <= Opcodes.IFLE) {
                            int v = i(st.pop());
                            boolean j = op == Opcodes.IFEQ ? v == 0 : op == Opcodes.IFNE ? v != 0 : op == Opcodes.IFLT ? v < 0 : op == Opcodes.IFGE ? v >= 0 : op == Opcodes.IFGT ? v > 0 : v <= 0;
                            if (j) { n = ((JumpInsnNode) n).label; continue; }
                        } else if (op >= Opcodes.IF_ICMPEQ && op <= Opcodes.IF_ICMPLE) {
                            int y = i(st.pop()), x = i(st.pop());
                            boolean j = op == Opcodes.IF_ICMPEQ ? x == y : op == Opcodes.IF_ICMPNE ? x != y : op == Opcodes.IF_ICMPLT ? x < y : op == Opcodes.IF_ICMPGE ? x >= y : op == Opcodes.IF_ICMPGT ? x > y : x <= y;
                            if (j) { n = ((JumpInsnNode) n).label; continue; }
                        } else throw new IllegalStateException("op " + op);
                }
                n = next;
            }
            throw new IllegalStateException("fell off");
        }
    }

    /** The array reference is consumed by IALOAD after a side-effect-free index expression (loads, constants, int arithmetic). */
    static boolean readOnly(AbstractInsnNode get) {
        int depth = 0;
        for (AbstractInsnNode n = get.getNext(); n != null; n = n.getNext()) {
            int op = n.getOpcode();
            if (op < 0) { if (n.getType() == AbstractInsnNode.LABEL) return false; continue; }
            if (op == Opcodes.IALOAD) return depth == 1;
            if (op == Opcodes.POP && depth == 0) return true;
            if (constOf(n) != null || op == Opcodes.ILOAD) depth++;
            else if (binop(op) != null) depth--;
            else if (op != Opcodes.INEG) return false;
        }
        return false;
    }

    /** Interpret the straight-line initializer: T = new int[N]; T[i] = <const expr>; ... */
    static int[] evalTable(String owner, String name, MethodNode init) {
        int[] vals = null;
        Deque<Object> st = new ArrayDeque<>();
        for (AbstractInsnNode n : init.instructions) {
            int op = n.getOpcode();
            if (op < 0) continue;
            Integer c = constOf(n);
            if (c != null) { st.push(c); continue; }
            switch (op) {
                case Opcodes.NEWARRAY: st.push(new int[(Integer) st.pop()]); break;
                case Opcodes.PUTSTATIC:
                    if (!isWriteOf(n, owner, name)) return null;
                    vals = (int[]) st.pop(); break;
                case Opcodes.GETSTATIC:
                    if (!(((FieldInsnNode) n).owner.equals(owner) && ((FieldInsnNode) n).name.equals(name) && ((FieldInsnNode) n).desc.equals("[I")) || vals == null) return null;
                    st.push(vals); break;
                case Opcodes.IASTORE: { int v = (Integer) st.pop(), i = (Integer) st.pop(); ((int[]) st.pop())[i] = v; break; }
                case Opcodes.LDC: st.push(((LdcInsnNode) n).cst); break;
                case Opcodes.INVOKEVIRTUAL: {
                    MethodInsnNode m = (MethodInsnNode) n;
                    if (!m.owner.equals("java/lang/String") || !m.name.equals("length")) return null;
                    st.push(((String) st.pop()).length()); break;
                }
                case Opcodes.RETURN: return st.isEmpty() ? vals : null;
                default:
                    if (st.size() >= 1 && binop(op) != null && st.size() >= 2) {
                        int b = (Integer) st.pop(), x = (Integer) st.pop();
                        st.push(binop(op).apply(x, b));
                    } else if (op == Opcodes.INEG) st.push(-(Integer) st.pop());
                    else return null;
            }
        }
        return null;
    }

    interface Op { int apply(int a, int b); }

    static Op binop(int op) {
        switch (op) {
            case Opcodes.IXOR: return (x, y) -> x ^ y;
            case Opcodes.IAND: return (x, y) -> x & y;
            case Opcodes.IOR: return (x, y) -> x | y;
            case Opcodes.IADD: return (x, y) -> x + y;
            case Opcodes.ISUB: return (x, y) -> x - y;
            case Opcodes.IMUL: return (x, y) -> x * y;
            case Opcodes.ISHL: return (x, y) -> x << y;
            case Opcodes.ISHR: return (x, y) -> x >> y;
            case Opcodes.IUSHR: return (x, y) -> x >>> y;
            default: return null;
        }
    }

    static boolean sameField(AbstractInsnNode a, AbstractInsnNode b) {
        FieldInsnNode x = (FieldInsnNode) a, y = (FieldInsnNode) b;
        return x.owner.equals(y.owner) && x.name.equals(y.name) && x.desc.equals(y.desc);
    }

    static int fold(MethodNode mn) {
        int count = 0;
        InsnList il = mn.instructions;
        boolean changed = true;
        while (changed) {
            changed = false;
            for (AbstractInsnNode n = il.getFirst(); n != null; ) {
                AbstractInsnNode next = n.getNext();
                int op = n.getOpcode();
                AbstractInsnNode p1 = prev(n), p2 = p1 == null ? null : prev(p1);
                AbstractInsnNode rep = null;
                List<AbstractInsnNode> kill = new ArrayList<>();
                if (op == Opcodes.IALOAD && p1 != null && p2 instanceof FieldInsnNode && p2.getOpcode() == Opcodes.GETSTATIC && constOf(p1) != null) {
                    FieldInsnNode f = (FieldInsnNode) p2;
                    int[] t = f.desc.equals("[I") ? tables.get(f.owner + "." + f.name) : null;
                    int i = constOf(p1);
                    if (t != null && i >= 0 && i < t.length) { rep = push(t[i]); kill.add(p1); kill.add(p2); }
                } else if (op == Opcodes.IXOR && p1 != null && p1.getOpcode() == Opcodes.GETSTATIC && p2 != null && p2.getOpcode() == Opcodes.IXOR
                        && prev(p2) != null && prev(p2).getOpcode() == Opcodes.GETSTATIC && sameField(p1, prev(p2))
                        && ((FieldInsnNode) p1).desc.equals("I")) {
                    // x ^ k ^ k == x for any k
                    AbstractInsnNode p3 = prev(p2);
                    il.remove(p3); il.remove(p2); il.remove(p1); il.remove(n);
                    count++; changed = true; n = next; continue;
                } else if (binop(op) != null && constOf(p1) != null && constOf(p2) != null) {
                    rep = push(binop(op).apply(constOf(p2), constOf(p1))); kill.add(p1); kill.add(p2);
                } else if (op == Opcodes.INVOKESTATIC && strOwner != null && p1 instanceof LdcInsnNode && ((LdcInsnNode) p1).cst instanceof String
                        && ((MethodInsnNode) n).owner.equals(strOwner) && ((MethodInsnNode) n).name.equals(strName)
                        && ((MethodInsnNode) n).desc.equals("(Ljava/lang/String;)Ljava/lang/String;")) {
                    String in = (String) ((LdcInsnNode) p1).cst;
                    char[] out = new char[in.length()];
                    for (int i = 0; i < out.length; i++) out[i] = (char) (in.charAt(i) ^ strKey.charAt(i % strKey.length()));
                    rep = new LdcInsnNode(new String(out)); kill.add(p1);
                } else if (op == Opcodes.DUP && constOf(p1) != null) {
                    rep = push(constOf(p1));
                } else if (op == Opcodes.INVOKESTATIC && ((MethodInsnNode) n).desc.equals("(III)Ljava/lang/String;")
                        && constOf(p1) != null && constOf(p2) != null && constOf(prev(p2)) != null) {
                    MethodInsnNode m = (MethodInsnNode) n;
                    MethodNode target = findMethod(m.owner, m.name, m.desc);
                    Object r = target == null ? null : Interp.run(m.owner, target, new Object[] {constOf(prev(p2)), constOf(p2), constOf(p1)});
                    if (r instanceof String) { rep = new LdcInsnNode(r); kill.add(prev(p2)); kill.add(p2); kill.add(p1); }
                } else if (op == Opcodes.INEG && constOf(p1) != null) {
                    rep = push(-constOf(p1)); kill.add(p1);
                } else if (op == Opcodes.INVOKEVIRTUAL && p1 instanceof LdcInsnNode && ((LdcInsnNode) p1).cst instanceof String) {
                    MethodInsnNode m = (MethodInsnNode) n;
                    if (m.owner.equals("java/lang/String") && m.name.equals("length") && m.desc.equals("()I")) {
                        rep = push(((String) ((LdcInsnNode) p1).cst).length()); kill.add(p1);
                    }
                } else if (op >= Opcodes.IFEQ && op <= Opcodes.IFLE && constOf(p1) != null) {
                    int v = constOf(p1);
                    boolean jump = op == Opcodes.IFEQ ? v == 0 : op == Opcodes.IFNE ? v != 0 : op == Opcodes.IFLT ? v < 0
                        : op == Opcodes.IFGE ? v >= 0 : op == Opcodes.IFGT ? v > 0 : v <= 0;
                    rep = jump ? new JumpInsnNode(Opcodes.GOTO, ((JumpInsnNode) n).label) : new InsnNode(Opcodes.NOP);
                    kill.add(p1);
                } else if (op >= Opcodes.IF_ICMPEQ && op <= Opcodes.IF_ICMPLE && constOf(p1) != null && constOf(p2) != null) {
                    int x = constOf(p2), y = constOf(p1);
                    boolean jump = op == Opcodes.IF_ICMPEQ ? x == y : op == Opcodes.IF_ICMPNE ? x != y : op == Opcodes.IF_ICMPLT ? x < y
                        : op == Opcodes.IF_ICMPGE ? x >= y : op == Opcodes.IF_ICMPGT ? x > y : x <= y;
                    rep = jump ? new JumpInsnNode(Opcodes.GOTO, ((JumpInsnNode) n).label) : new InsnNode(Opcodes.NOP);
                    kill.add(p1); kill.add(p2);
                }
                if (rep != null) {
                    for (AbstractInsnNode k : kill) il.remove(k);
                    il.set(n, rep);
                    count++;
                    changed = true;
                }
                n = next;
            }
        }
        return count;
    }
}
