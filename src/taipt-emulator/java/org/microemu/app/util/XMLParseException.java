package org.microemu.app.util;

public final class XMLParseException extends RuntimeException {
   public XMLParseException(String elementName, int lineNr, String message) {
      super(
         "XML Parse Exception during parsing of "
            + (elementName == null ? "the XML definition" : "a " + elementName + " element")
            + " emu.at line "
            + lineNr
            + ": "
            + message
      );
   }
}
