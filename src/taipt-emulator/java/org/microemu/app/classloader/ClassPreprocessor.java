package org.microemu.app.classloader;

import java.io.InputStream;
import org.microemu.asm.ClassReader;
import org.microemu.asm.ClassWriter;

public class ClassPreprocessor {
   public static byte[] instrument(InputStream classInputStream, InstrumentationConfig config) throws Throwable {
      ClassReader classreader = new ClassReader(classInputStream);
      ClassWriter classwriter = new ClassWriter(0);
      ChangeCallsClassVisitor changecallsclassvisitor = new ChangeCallsClassVisitor(classwriter, config);
      classreader.accept(changecallsclassvisitor, 0);
      return classwriter.toByteArray();
   }
}
