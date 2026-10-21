package org.microemu.app.classloader;

import emu.ChangeCallsMethodVisitor_CatchInformation;
import emu.Label;
import emu.MethodAdapter;
import emu.MethodVisitor;
import emu.Opcodes;
import java.util.HashMap;

public class ChangeCallsMethodVisitor extends MethodAdapter implements Opcodes {
   public static Class class$org$microemu$Injected;
   public static final String INJECTED_CLASS;
   public static String NEW_SYSTEM_OUT_CLASS;
   public static String NEW_SYSTEM_PROPERTIES_CLASS;
   public static String NEW_RESOURCE_LOADER_CLASS;
   public static Class class$org$microemu$app$util$MIDletThread;
   public static Class class$org$microemu$app$util$MIDletTimer;
   public static Class class$org$microemu$app$util$MIDletTimerTask;
   public InstrumentationConfig config;
   public HashMap catchInfo;

   public ChangeCallsMethodVisitor(MethodVisitor methodVisitor, InstrumentationConfig instrumentationConfig) {
      super(methodVisitor);
      this.config = instrumentationConfig;
   }

   public static String codeName(Class klass) {
      return klass.getName().replace('.', '/');
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   @Override
   public void visitMethodInsn(int opcode, String owner, String name, String desc) throws Throwable {
      switch (opcode) {
         case 182:
            if (name.equals("getResourceAsStream") && owner.equals("java/lang/Class")) {
               this.mv.visitMethodInsn(184, NEW_RESOURCE_LOADER_CLASS, name, "(Ljava/lang/Class;Ljava/lang/String;)Ljava/io/InputStream;");
               return;
            }

            if (name.equals("printStackTrace") && owner.equals("java/lang/Throwable")) {
               this.mv.visitMethodInsn(184, INJECTED_CLASS, name, "(Ljava/lang/Throwable;)V");
               return;
            }
            break;
         case 183:
            if (this.config.isEnhanceThreadCreation() && name.equals("<init>")) {
               if (owner.equals("java/util/Timer")) {
                  owner = codeName(
                     class$org$microemu$app$util$MIDletTimer == null
                        ? (class$org$microemu$app$util$MIDletTimer = class$("org.microemu.app.util.MIDletTimer"))
                        : class$org$microemu$app$util$MIDletTimer
                  );
               } else if (owner.equals("java/util/TimerTask")) {
                  owner = codeName(
                     class$org$microemu$app$util$MIDletTimerTask == null
                        ? (class$org$microemu$app$util$MIDletTimerTask = class$("org.microemu.app.util.MIDletTimerTask"))
                        : class$org$microemu$app$util$MIDletTimerTask
                  );
               } else if (owner.equals("java/lang/Thread")) {
                  owner = codeName(
                     class$org$microemu$app$util$MIDletThread == null
                        ? (class$org$microemu$app$util$MIDletThread = class$("org.microemu.app.util.MIDletThread"))
                        : class$org$microemu$app$util$MIDletThread
                  );
               }
            }
            break;
         case 184:
            if (name.equals("getProperty") && owner.equals("java/lang/System")) {
               this.mv.visitMethodInsn(opcode, NEW_SYSTEM_PROPERTIES_CLASS, name, desc);
               return;
            }
      }

      this.mv.visitMethodInsn(opcode, owner, name, desc);
   }

   @Override
   public void visitFieldInsn(int opcode, String owner, String name, String desc) {
      switch (opcode) {
         case 178:
            if (name.equals("out") && owner.equals("java/lang/System")) {
               this.mv.visitFieldInsn(opcode, NEW_SYSTEM_OUT_CLASS, name, desc);
               return;
            } else if (name.equals("err") && owner.equals("java/lang/System")) {
               this.mv.visitFieldInsn(opcode, NEW_SYSTEM_OUT_CLASS, name, desc);
               return;
            }
         default:
            this.mv.visitFieldInsn(opcode, owner, name, desc);
      }
   }

   @Override
   public void visitTryCatchBlock(Label start, Label end, Label handler, String type) {
      if (this.config.isEnhanceCatchBlock() && type != null) {
         if (this.catchInfo == null) {
            this.catchInfo = new HashMap();
         }

         ChangeCallsMethodVisitor_CatchInformation changecallsmethodvisitor_catchinformation;
         if ((changecallsmethodvisitor_catchinformation = (ChangeCallsMethodVisitor_CatchInformation)this.catchInfo.get(handler)) == null) {
            changecallsmethodvisitor_catchinformation = new ChangeCallsMethodVisitor_CatchInformation(type);
            this.catchInfo.put(handler, changecallsmethodvisitor_catchinformation);
         }

         this.mv.visitTryCatchBlock(start, end, changecallsmethodvisitor_catchinformation.label, type);
      } else {
         this.mv.visitTryCatchBlock(start, end, handler, type);
      }
   }

   static {
      try {
         NEW_SYSTEM_OUT_CLASS = INJECTED_CLASS = codeName(
            class$org$microemu$Injected == null ? (class$org$microemu$Injected = class$("org.microemu.Injected")) : class$org$microemu$Injected
         );
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }

      NEW_SYSTEM_PROPERTIES_CLASS = INJECTED_CLASS;
      NEW_RESOURCE_LOADER_CLASS = INJECTED_CLASS;
   }

   @Override
   public void visitTypeInsn(int opcode, String desc) throws Throwable {
      if (opcode == 187 && this.config.isEnhanceThreadCreation()) {
         if ("java/util/Timer".equals(desc)) {
            desc = codeName(
               class$org$microemu$app$util$MIDletTimer == null
                  ? (class$org$microemu$app$util$MIDletTimer = class$("org.microemu.app.util.MIDletTimer"))
                  : class$org$microemu$app$util$MIDletTimer
            );
         } else if ("java/util/TimerTask".equals(desc)) {
            desc = codeName(
               class$org$microemu$app$util$MIDletTimerTask == null
                  ? (class$org$microemu$app$util$MIDletTimerTask = class$("org.microemu.app.util.MIDletTimerTask"))
                  : class$org$microemu$app$util$MIDletTimerTask
            );
         } else if ("java/lang/Thread".equals(desc)) {
            desc = codeName(
               class$org$microemu$app$util$MIDletThread == null
                  ? (class$org$microemu$app$util$MIDletThread = class$("org.microemu.app.util.MIDletThread"))
                  : class$org$microemu$app$util$MIDletThread
            );
         }
      }

      this.mv.visitTypeInsn(opcode, desc);
   }

   @Override
   public void visitLabel(Label label) throws Throwable {
      ChangeCallsMethodVisitor_CatchInformation changecallsmethodvisitor_catchinformation;
      if (this.config.isEnhanceCatchBlock()
         && this.catchInfo != null
         && (changecallsmethodvisitor_catchinformation = (ChangeCallsMethodVisitor_CatchInformation)this.catchInfo.get(label)) != null) {
         this.mv.visitLabel(changecallsmethodvisitor_catchinformation.label);
         this.mv.visitMethodInsn(184, INJECTED_CLASS, "handleCatchThrowable", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;");
         this.mv.visitTypeInsn(192, changecallsmethodvisitor_catchinformation.type);
      }

      this.mv.visitLabel(label);
   }
}
