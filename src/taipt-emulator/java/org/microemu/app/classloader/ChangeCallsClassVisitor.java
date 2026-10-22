package org.microemu.app.classloader;

import java.util.HashMap;
import java.util.Map;
import org.microemu.asm.ClassAdapter;
import org.microemu.asm.ClassVisitor;
import org.microemu.asm.MethodVisitor;
import org.microemu.log.Logger;

public class ChangeCallsClassVisitor extends ClassAdapter {
   public static Map javaVersion;
   public static Class class$org$microemu$app$util$MIDletTimer;
   public static Class class$org$microemu$app$util$MIDletThread;
   public static Class class$org$microemu$app$util$MIDletTimerTask;
   public InstrumentationConfig config;

   public ChangeCallsClassVisitor(ClassVisitor classVisitor, InstrumentationConfig instrumentationConfig) {
      super(classVisitor);
      this.config = instrumentationConfig;
   }

   static {
      (javaVersion = new HashMap()).put(196653, "1.1");
      javaVersion.put(196654, "1.2");
      javaVersion.put(47, "1.3");
      javaVersion.put(48, "1.4");
      javaVersion.put(49, "1.5");
      javaVersion.put(50, "1.6");
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   @Override
   public MethodVisitor visitMethod(int access, String name, String desc, String signature, String[] exceptions) {
      return new ChangeCallsMethodVisitor(super.visitMethod(access, name, desc, signature, exceptions), this.config);
   }

   @Override
   public void visit(int version, int access, String name, String signature, String superName, String[] interfaces) throws Throwable {
      if ((0xFF & version) >= 49) {
         String s = (String)javaVersion.get(version);
         Logger.warn("Loading MIDlet class " + name + " of version " + version + (s == null ? "" : " " + s));
      }

      if (this.config.isEnhanceThreadCreation()) {
         if (superName.equals("java/lang/Thread")) {
            superName = ChangeCallsMethodVisitor.codeName(
               class$org$microemu$app$util$MIDletThread == null
                  ? (class$org$microemu$app$util$MIDletThread = class$("org.microemu.app.util.MIDletThread"))
                  : class$org$microemu$app$util$MIDletThread
            );
         } else if (superName.equals("java/util/Timer")) {
            superName = ChangeCallsMethodVisitor.codeName(
               class$org$microemu$app$util$MIDletTimer == null
                  ? (class$org$microemu$app$util$MIDletTimer = class$("org.microemu.app.util.MIDletTimer"))
                  : class$org$microemu$app$util$MIDletTimer
            );
         } else if (superName.equals("java/util/TimerTask")) {
            superName = ChangeCallsMethodVisitor.codeName(
               class$org$microemu$app$util$MIDletTimerTask == null
                  ? (class$org$microemu$app$util$MIDletTimerTask = class$("org.microemu.app.util.MIDletTimerTask"))
                  : class$org$microemu$app$util$MIDletTimerTask
            );
         }
      }

      super.visit(version, access, name, signature, superName, interfaces);
   }
}
