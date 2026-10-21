package org.microemu.app.util;

import emu.XMLElement;

public interface XMLItem {
   void read(XMLElement xml);

   void save(XMLElement xml);
}
