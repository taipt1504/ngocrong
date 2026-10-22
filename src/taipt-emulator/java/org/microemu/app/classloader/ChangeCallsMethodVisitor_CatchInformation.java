package org.microemu.app.classloader;

import org.microemu.asm.Label;

public final class ChangeCallsMethodVisitor_CatchInformation {
   public Label label = new Label();
   public String type;

   public ChangeCallsMethodVisitor_CatchInformation(String exceptionType) {
      this.type = exceptionType;
   }
}
