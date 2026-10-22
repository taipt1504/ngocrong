package org.microemu.app.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Vector;
import java.util.Map.Entry;

public class XMLElement {
   public Reader reader;
   public String contents;
   public char charReadTooMuch;
   public Hashtable attributes;
   public String name;
   public boolean ignoreWhitespace;
   public int parserLineNr;
   public Vector children;
   public boolean ignoreCase;
   public Hashtable entities;

   @Override
   public String toString() {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStreamWriter outputstreamwriter = new OutputStreamWriter(bytearrayoutputstream);
         this.write(outputstreamwriter);
         outputstreamwriter.flush();
         return new String(bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         return super.toString();
      }
   }

   public void scanPCData(StringBuffer data) throws IOException {
      while (true) {
         char c0;
         if ((c0 = this.readChar()) == '<') {
            if ((c0 = this.readChar()) != '!') {
               this.charReadTooMuch = c0;
               return;
            }

            this.checkCDATA(data);
         } else if (c0 == '&') {
            this.resolveEntity(data);
         } else {
            data.append(c0);
         }
      }
   }

   public char scanWhitespace() throws IOException {
      while (true) {
         char c0;
         switch (c0 = this.readChar()) {
            case '\t':
            case '\n':
            case '\r':
            case ' ':
               break;
            default:
               return c0;
         }
      }
   }

   public XMLParseException unexpectedEndOfData() {
      String s = "Unexpected end of data reached";
      return new XMLParseException(this.name, this.parserLineNr, s);
   }

   public final XMLElement getChildWithAttributes(String childName, Map attributeValues) {
      Enumeration enumeration = this.children.elements();

      label37:
      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement;
         if ((xmlelement = (XMLElement)enumeration.nextElement()).name.equals(childName)) {
            for (Entry entry : (Iterable<Entry>) (Object) (attributeValues.entrySet())) {
               String s = (String)entry.getKey();
               String s1 = xmlelement.getStringAttribute(s, (String)null);
               if (entry.getValue() == null ? s1 != null : !entry.getValue().equals(s1)) {
                  continue label37;
               }
            }

            return xmlelement;
         }
      }

      return null;
   }

   public XMLElement(boolean skipLeadingWhitespace, boolean fillBasicConversionTable) {
      this(new Hashtable(), true, true, false);
   }

   public XMLElement() {
      this(new Hashtable(), false, true, true);
   }

   public char scanWhitespace(StringBuffer whitespace) throws IOException {
      while (true) {
         char c0;
         switch (c0 = this.readChar()) {
            case '\t':
            case '\n':
            case ' ':
               whitespace.append(c0);
            case '\r':
               break;
            default:
               return c0;
         }
      }
   }

   public final String getStringAttribute(String attributeName, String defaultValue) {
      return (String)this.getAttribute(attributeName, defaultValue);
   }

   public final void addChild(XMLElement child) {
      this.children.addElement(child);
   }

   public final String getChildString(String childName, String defaultValue) {
      XMLElement xmlelement;
      if ((xmlelement = this.getChild(childName)) == null) {
         return defaultValue;
      }

      childName = xmlelement.contents;
      return xmlelement.contents != null && childName.length() != 0 ? childName : defaultValue;
   }

   public final void write(Writer writer) throws IOException {
      this.writeIdented(writer, 0);
   }

   public void scanElement(XMLElement element) throws IOException {
      StringBuffer stringbuffer = new StringBuffer();
      this.scanIdentifier(stringbuffer);
      String s = stringbuffer.toString();
      element.name = s;

      char c0;
      for (c0 = this.scanWhitespace(); c0 != '>' && c0 != '/'; c0 = this.scanWhitespace()) {
         stringbuffer.setLength(0);
         this.charReadTooMuch = c0;
         this.scanIdentifier(stringbuffer);
         String s1 = stringbuffer.toString();
         if (this.scanWhitespace() != '=') {
            throw this.expectedInput("=");
         }

         char c1 = this.scanWhitespace();
         this.charReadTooMuch = c1;
         stringbuffer.setLength(0);
         this.scanString(stringbuffer);
         element.setAttribute(s1, stringbuffer);
      }

      if (c0 == '/') {
         if (this.readChar() != '>') {
            throw this.expectedInput(">");
         }
      } else {
         stringbuffer.setLength(0);
         if ((c0 = this.scanWhitespace(stringbuffer)) != '<') {
            this.charReadTooMuch = c0;
            this.scanPCData(stringbuffer);
         } else {
            label113: {
               while ((c0 = this.readChar()) == '!') {
                  if (this.checkCDATA(stringbuffer)) {
                     this.scanPCData(stringbuffer);
                     break label113;
                  }

                  if ((c0 = this.scanWhitespace(stringbuffer)) != '<') {
                     this.charReadTooMuch = c0;
                     this.scanPCData(stringbuffer);
                     break label113;
                  }
               }

               stringbuffer.setLength(0);
            }
         }

         if (stringbuffer.length() != 0) {
            if (this.ignoreWhitespace) {
               String s2 = stringbuffer.toString().trim();
               element.contents = s2;
            } else {
               String s3 = stringbuffer.toString();
               element.contents = s3;
            }
         } else {
            while (c0 != '/') {
               if (c0 == '!') {
                  if (this.readChar() != '-') {
                     throw this.expectedInput("Comment or Element");
                  }

                  if (this.readChar() != '-') {
                     throw this.expectedInput("Comment or Element");
                  }

                  this.skipComment();
               } else {
                  this.charReadTooMuch = c0;
                  XMLElement xmlelement = this.createAnotherElement();
                  this.scanElement(xmlelement);
                  element.addChild(xmlelement);
               }

               if (this.scanWhitespace() != '<') {
                  throw this.expectedInput("<");
               }

               c0 = this.readChar();
            }

            this.charReadTooMuch = c0;
         }

         if (this.readChar() != '/') {
            throw this.expectedInput("/");
         }

         char c2 = this.scanWhitespace();
         this.charReadTooMuch = c2;
         if (!this.checkLiteral(s)) {
            throw this.expectedInput(s);
         }

         if (this.scanWhitespace() != '>') {
            throw this.expectedInput(">");
         }
      }
   }

   public boolean checkCDATA(StringBuffer buffer) throws IOException {
      char c0;
      if ((c0 = this.readChar()) != '[') {
         this.charReadTooMuch = c0;
         this.skipSpecialTag(0);
         return false;
      }

      if (!this.checkLiteral("CDATA[")) {
         this.skipSpecialTag(1);
         return false;
      }

      label65:
      while (true) {
         int i = 0;

         while (i < 3) {
            switch (c0 = this.readChar()) {
               case '>':
                  if (i >= 2) {
                     i = 3;
                     break;
                  }

                  for (int k = 0; k < i; k++) {
                     buffer.append(']');
                  }

                  i = 0;
                  buffer.append('>');
                  break;
               case ']':
                  if (i >= 2) {
                     buffer.append(']');
                     buffer.append(']');
                     continue label65;
                  }

                  i++;
                  break;
               default:
                  for (int j = 0; j < i; j++) {
                     buffer.append(']');
                  }

                  buffer.append(c0);
                  continue label65;
            }
         }

         return true;
      }
   }

   public final XMLElement getChild(String childName, String nameAttribute) {
      Enumeration enumeration = this.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement;
         XMLElement xmlelement1 = xmlelement = (XMLElement)enumeration.nextElement();
         String s = "name";
         s = xmlelement1.getStringAttribute(s, (String)null);
         if (xmlelement.name.equals(childName) && (nameAttribute == s || nameAttribute.equals(s))) {
            return xmlelement;
         }
      }

      return null;
   }

   public final int getIntAttribute(String attributeName, int defaultValue) {
      if (this.ignoreCase) {
         attributeName = attributeName.toUpperCase();
      }

      String s;
      if ((s = (String)this.attributes.get(attributeName)) == null) {
         return defaultValue;
      }

      try {
         return Integer.parseInt(s);
      } catch (NumberFormatException numberformatexception) {
         throw this.invalidValue(attributeName, s);
      }
   }

   public final void setAttribute(String attributeName, Object value) {
      if (this.ignoreCase) {
         attributeName = attributeName.toUpperCase();
      }

      this.attributes.put(attributeName, value.toString());
   }

   public void skipComment() throws IOException {
      int i = 2;

      while (i > 0) {
         if (this.readChar() == '-') {
            i--;
         } else {
            i = 2;
         }
      }

      if (this.readChar() != '>') {
         throw this.expectedInput(">");
      }
   }

   public final void parseFromReader(Reader sourceReader, int startingLineNr) throws IOException {
      this.charReadTooMuch = 0;
      this.reader = sourceReader;
      this.parserLineNr = 1;

      while (this.scanWhitespace() == '<') {
         char c0;
         if ((c0 = this.readChar()) != '!' && c0 != '?') {
            this.charReadTooMuch = c0;
            this.scanElement(this);
            return;
         }

         this.skipSpecialTag(0);
      }

      throw this.expectedInput("<");
   }

   public final boolean getBooleanAttribute(String attributeName, boolean defaultValue) {
      boolean flag = defaultValue;
      String s = "false";
      String s1 = "true";
      String s2 = attributeName;
      if (this.ignoreCase) {
         s2 = attributeName.toUpperCase();
      }

      Object object;
      if ((object = this.attributes.get(s2)) == null) {
         return flag;
      } else if (object.equals(s1)) {
         return true;
      } else if (object.equals(s)) {
         return false;
      } else {
         throw this.invalidValue(s2, (String)object);
      }
   }

   public static void writeEncoded(Writer writer, String text) throws IOException {
      for (int i = 0; i < text.length(); i++) {
         char c0;
         switch (c0 = text.charAt(i)) {
            case '"':
               writer.write(38);
               writer.write(113);
               writer.write(117);
               writer.write(111);
               writer.write(116);
               writer.write(59);
               break;
            case '&':
               writer.write(38);
               writer.write(97);
               writer.write(109);
               writer.write(112);
               writer.write(59);
               break;
            case '\'':
               writer.write(38);
               writer.write(97);
               writer.write(112);
               writer.write(111);
               writer.write(115);
               writer.write(59);
               break;
            case '<':
               writer.write(38);
               writer.write(108);
               writer.write(116);
               writer.write(59);
               break;
            case '>':
               writer.write(38);
               writer.write(103);
               writer.write(116);
               writer.write(59);
               break;
            default:
               if (c0 >= ' ' && c0 <= '~') {
                  writer.write(c0);
               } else {
                  writer.write(38);
                  writer.write(35);
                  writer.write(120);
                  writer.write(Integer.toString(c0, 16));
                  writer.write(59);
               }
         }
      }
   }

   public final int getChildInteger(String childName, int defaultValue) {
      XMLElement xmlelement;
      if ((xmlelement = this.getChild(childName)) == null) {
         return defaultValue;
      }

      try {
         return Integer.parseInt(xmlelement.contents);
      } catch (NumberFormatException numberformatexception) {
         return defaultValue;
      }
   }

   public void skipSpecialTag(int bracketLevel) throws IOException {
      int i = 1;
      char c0 = 0;
      if (bracketLevel == 0) {
         char c1;
         if ((c1 = this.readChar()) == '[') {
            bracketLevel++;
         } else if (c1 == '-') {
            if ((c1 = this.readChar()) == '[') {
               bracketLevel++;
            } else if (c1 == ']') {
               bracketLevel--;
            } else if (c1 == '-') {
               this.skipComment();
               return;
            }
         }
      }

      while (i > 0) {
         char c2 = this.readChar();
         if (c0 == 0) {
            if (c2 == '"' || c2 == '\'') {
               c0 = c2;
            } else if (bracketLevel <= 0) {
               if (c2 == '<') {
                  i++;
               } else if (c2 == '>') {
                  i--;
               }
            }

            if (c2 == '[') {
               bracketLevel++;
            } else if (c2 == ']') {
               bracketLevel--;
            }
         } else if (c2 == c0) {
            c0 = 0;
         }
      }
   }

   public XMLParseException invalidValue(String attributeName, String value) {
      attributeName = "Attribute \"" + attributeName + "\" does not contain a valid value (\"" + value + "\")";
      return new XMLParseException(this.name, this.parserLineNr, attributeName);
   }

   public final Object getAttribute(String attributeName, Object defaultValue) {
      if (this.ignoreCase) {
         attributeName = attributeName.toUpperCase();
      }

      Object object;
      if ((object = this.attributes.get(attributeName)) == null) {
         object = defaultValue;
      }

      return object;
   }

   public void scanString(StringBuffer string) throws IOException {
      char c0;
      if ((c0 = this.readChar()) != '\'' && c0 != '"') {
         throw this.expectedInput("' or \"");
      }

      char c1;
      while ((c1 = this.readChar()) != c0) {
         if (c1 == '&') {
            this.resolveEntity(string);
         } else {
            string.append(c1);
         }
      }
   }

   public XMLElement(Hashtable entityTable, boolean skipLeadingWhitespace, boolean fillBasicConversionTable, boolean ignoreCaseFlag) {
      this.ignoreWhitespace = skipLeadingWhitespace;
      this.ignoreCase = ignoreCaseFlag;
      this.name = null;
      this.contents = "";
      this.attributes = new Hashtable();
      this.children = new Vector();
      this.entities = entityTable;
      Enumeration enumeration = this.entities.keys();

      while (enumeration.hasMoreElements()) {
         Object object = enumeration.nextElement();
         Object object1;
         if ((object1 = this.entities.get(object)) instanceof String) {
            char[] achar = ((String)object1).toCharArray();
            this.entities.put(object, achar);
         }
      }

      if (fillBasicConversionTable) {
         this.entities.put("amp", new char[]{'&'});
         this.entities.put("quot", new char[]{'"'});
         this.entities.put("apos", new char[]{'\''});
         this.entities.put("lt", new char[]{'<'});
         this.entities.put("gt", new char[]{'>'});
      }
   }

   public final Map getAttributes(String[] attributeNames) {
      HashMap hashmap = new HashMap();

      for (int i = 0; i < attributeNames.length; i++) {
         String s;
         hashmap.put(s = attributeNames[i], this.getStringAttribute(s, (String)null));
      }

      return hashmap;
   }

   public static void writeIndent(Writer writer, int indent) throws IOException {
      for (int i = 0; i < indent; i++) {
         writer.write(9);
      }
   }

   public final int countChildren(String childName) {
      int i = 0;
      Enumeration enumeration = this.children.elements();

      while (enumeration.hasMoreElements()) {
         if (((XMLElement)enumeration.nextElement()).name.equals(childName)) {
            i++;
         }
      }

      return i;
   }

   public final XMLElement addChild(String childName, String childContents) {
      XMLElement xmlelement;
      (xmlelement = this.addChild(childName)).contents = childContents;
      return xmlelement;
   }

   public char readChar() throws IOException {
      if (this.charReadTooMuch != 0) {
         char c0 = this.charReadTooMuch;
         this.charReadTooMuch = 0;
         return c0;
      } else {
         int i;
         if ((i = this.reader.read()) < 0) {
            throw this.unexpectedEndOfData();
         } else if (i == 10) {
            this.parserLineNr++;
            return '\n';
         } else {
            return (char)i;
         }
      }
   }

   public final void removeAttribute(String attributeName) {
      if (this.ignoreCase) {
         attributeName = attributeName.toUpperCase();
      }

      this.attributes.remove(attributeName);
   }

   public void writeIdented(Writer writer, int indent) throws IOException {
      if (this.name == null) {
         writeEncoded(writer, this.contents);
      } else {
         writeIndent(writer, indent);
         writer.write(60);
         writer.write(this.name);
         if (!this.attributes.isEmpty()) {
            Enumeration enumeration = this.attributes.keys();

            while (enumeration.hasMoreElements()) {
               writer.write(32);
               String s = (String)enumeration.nextElement();
               String s1 = (String)this.attributes.get(s);
               writer.write(s);
               writer.write(61);
               writer.write(34);
               writeEncoded(writer, s1);
               writer.write(34);
            }
         }

         if (this.contents != null && this.contents.length() > 0) {
            writer.write(62);
            writeEncoded(writer, this.contents);
            writer.write(60);
            writer.write(47);
            writer.write(this.name);
            writer.write(62);
            writer.write(10);
         } else if (this.children.isEmpty()) {
            writer.write(47);
            writer.write(62);
            writer.write(10);
         } else {
            writer.write(62);
            writer.write(10);
            Enumeration enumeration1 = this.children.elements();

            while (enumeration1.hasMoreElements()) {
               ((XMLElement)enumeration1.nextElement()).writeIdented(writer, indent + 1);
            }

            writeIndent(writer, indent);
            writer.write(60);
            writer.write(47);
            writer.write(this.name);
            writer.write(62);
            writer.write(10);
         }
      }
   }

   public final XMLElement getChildOrNew(String childName) {
      XMLElement xmlelement;
      if ((xmlelement = this.getChild(childName)) == null) {
         xmlelement = this.addChild(childName);
      }

      return xmlelement;
   }

   public boolean checkLiteral(String literal) throws IOException {
      int i = literal.length();

      for (int j = 0; j < i; j++) {
         if (this.readChar() != literal.charAt(j)) {
            return false;
         }
      }

      return true;
   }

   public XMLElement createAnotherElement() {
      return new XMLElement(this.entities, this.ignoreWhitespace, false, this.ignoreCase);
   }

   public final XMLElement getChild(String childName) {
      Enumeration enumeration = this.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement;
         if ((xmlelement = (XMLElement)enumeration.nextElement()).name.equals(childName)) {
            return xmlelement;
         }
      }

      return null;
   }

   public void resolveEntity(StringBuffer buffer) throws IOException {
      StringBuffer stringbuffer = new StringBuffer();

      char c0;
      while ((c0 = this.readChar()) != ';') {
         stringbuffer.append(c0);
      }

      String s;
      if ((s = stringbuffer.toString()).charAt(0) == '#') {
         try {
            if (s.charAt(1) == 'x') {
               c0 = (char)Integer.parseInt(s.substring(2), 16);
            } else {
               c0 = (char)Integer.parseInt(s.substring(1), 10);
            }
         } catch (NumberFormatException numberformatexception) {
            throw this.unknownEntity(s);
         }

         buffer.append(c0);
      } else {
         char[] achar;
         if ((achar = (char[])this.entities.get(s)) == null) {
            throw this.unknownEntity(s);
         }

         buffer.append(achar);
      }
   }

   public final XMLElement addChild(String childName) {
      XMLElement xmlelement;
      (xmlelement = new XMLElement(true, false)).name = childName;
      this.addChild(xmlelement);
      return xmlelement;
   }

   public void scanIdentifier(StringBuffer identifier) throws IOException {
      char c0;
      while (
         (c0 = this.readChar()) >= 'A' && c0 <= 'Z'
            || c0 >= 'a' && c0 <= 'z'
            || c0 >= '0' && c0 <= '9'
            || c0 == '_'
            || c0 == '.'
            || c0 == ':'
            || c0 == '-'
            || c0 > '~'
      ) {
         identifier.append(c0);
      }

      this.charReadTooMuch = c0;
   }

   public final void removeChild(XMLElement child) {
      this.children.removeElement(child);
   }

   public XMLParseException unknownEntity(String entityName) {
      entityName = "Unknown or invalid entity: &" + entityName + ";";
      return new XMLParseException(this.name, this.parserLineNr, entityName);
   }

   public XMLParseException expectedInput(String expected) {
      expected = "Expected: " + expected;
      return new XMLParseException(this.name, this.parserLineNr, expected);
   }
}
