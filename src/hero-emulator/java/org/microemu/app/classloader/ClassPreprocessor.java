package org.microemu.app.classloader;

import emu.ClassReader;
import emu.ClassWriter;
import java.io.InputStream;

public class ClassPreprocessor {
   public static byte[] instrument(InputStream classInputStream, InstrumentationConfig config) throws Throwable {
      ClassReader classreader = new ClassReader(classInputStream);
      ClassWriter classwriter = new ClassWriter(0);
      ChangeCallsClassVisitor changecallsclassvisitor = new ChangeCallsClassVisitor(classwriter, config);
      classreader.accept(changecallsclassvisitor, 0);
      return classwriter.toByteArray();
   }
}
