package org.microemu.device.impl;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.microedition.lcdui.Image;
import org.microemu.EmulatorContext;
import org.microemu.app.util.IOUtils;
import org.microemu.app.util.XMLElement;
import org.microemu.app.util.XMLParseException;
import org.microemu.device.Device;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;

public abstract class DeviceImpl implements Device {
   public static final String DEFAULT_LOCATION = "org/microemu/device/default/device.xml";
   public static final String RESIZABLE_LOCATION = "org/microemu/device/resizable/device.xml";
   public static InheritableThreadLocal threadContext = new InheritableThreadLocal();
   public static EmulatorContext context;
   public static Map specialInheritanceAttributeSet;
   public Vector buttons = new Vector();
   public Vector softButtons = new Vector();
   public Map systemProperties = new HashMap();
   public boolean hasPointerEvents;
   public Image normalImage;
   public boolean hasRepeatEvents;
   public Image overImage;
   public String name;
   public String descriptorLocation;
   public EmulatorContext emulatorContext;
   public int skinVersion;
   public boolean hasPointerMotionEvents;
   public Image pressedImage;

   @Override
   public boolean hasRepeatEvents() {
      return this.hasRepeatEvents;
   }

   public String getDescriptorLocation() {
      return this.descriptorLocation;
   }

   public void parseInput(XMLElement tmp) {
      DeviceDisplayImpl devicedisplayimpl;
      boolean flag = (devicedisplayimpl = (DeviceDisplayImpl)this.getDeviceDisplay()).isResizable();
      Enumeration enumeration = tmp.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement;
         if ((xmlelement = (XMLElement)enumeration.nextElement()).name.equals("haspointerevents")) {
            this.hasPointerEvents = parseBoolean(xmlelement.contents);
         } else if (xmlelement.name.equals("haspointermotionevents")) {
            this.hasPointerMotionEvents = parseBoolean(xmlelement.contents);
         } else if (xmlelement.name.equals("hasrepeatevents")) {
            this.hasRepeatEvents = parseBoolean(xmlelement.contents);
         } else if (xmlelement.name.equals("button")) {
            Shape shape1 = null;
            Hashtable hashtable = new Hashtable();
            Enumeration enumeration2 = xmlelement.children.elements();

            while (enumeration2.hasMoreElements()) {
               XMLElement xmlelement2;
               if ((xmlelement2 = (XMLElement)enumeration2.nextElement()).name.equals("chars")) {
                  String s7 = xmlelement2.getStringAttribute("input", "common");
                  Vector vector2 = new Vector();
                  Enumeration enumeration3 = xmlelement2.children.elements();

                  while (enumeration3.hasMoreElements()) {
                     XMLElement xmlelement3;
                     if ((xmlelement3 = (XMLElement)enumeration3.nextElement()).name.equals("char")) {
                        vector2.addElement(xmlelement3.contents);
                     }
                  }

                  char[] achar = new char[vector2.size()];

                  for (int i1 = 0; i1 < vector2.size(); i1++) {
                     String s12;
                     if ((s12 = (String)vector2.elementAt(i1)).length() > 0) {
                        achar[i1] = s12.charAt(0);
                     } else {
                        achar[i1] = ' ';
                     }
                  }

                  hashtable.put(s7, achar);
               } else if (xmlelement2.name.equals("rectangle") && !flag) {
                  shape1 = getRectangle(xmlelement2);
               } else if (xmlelement2.name.equals("polygon") && !flag) {
                  shape1 = getPolygon(xmlelement2);
               }
            }

            int i = xmlelement.getIntAttribute("keyCode", Integer.MIN_VALUE);
            Vector vector1 = this.getButtons();
            int k = this.skinVersion;
            String s6 = "name";
            String s8 = xmlelement.getStringAttribute(s6, (String)null);
            s6 = "key";
            String s10 = xmlelement.getStringAttribute(s6, (String)null);
            s6 = "keyboardChars";
            vector1.addElement(
               devicedisplayimpl.createButton(
                  k, s8, shape1, i, s10, xmlelement.getStringAttribute(s6, (String)null), hashtable, xmlelement.getBooleanAttribute("modeChange", false)
               )
            );
         } else if (xmlelement.name.equals("softbutton")) {
            Vector vector = new Vector();
            Shape shape = null;
            Rectangle rectangle = null;
            javax.microedition.lcdui.Font font = null;
            Enumeration enumeration1 = xmlelement.children.elements();

            while (enumeration1.hasMoreElements()) {
               XMLElement xmlelement1;
               if ((xmlelement1 = (XMLElement)enumeration1.nextElement()).name.equals("rectangle") && !flag) {
                  shape = getRectangle(xmlelement1);
               } else if (xmlelement1.name.equals("polygon") && !flag) {
                  shape = getPolygon(xmlelement1);
               } else if (xmlelement1.name.equals("paintable")) {
                  rectangle = getRectangle(xmlelement1);
               } else if (xmlelement1.name.equals("command")) {
                  vector.addElement(xmlelement1.contents);
               } else if (xmlelement1.name.equals("font")) {
                  String s = "face";
                  String s1 = xmlelement1.getStringAttribute(s, (String)null);
                  s = "style";
                  String s2 = xmlelement1.getStringAttribute(s, (String)null);
                  s = "size";
                  s = xmlelement1.getStringAttribute(s, (String)null);
                  String s3 = s2;
                  String s4 = s1;
                  byte b0 = 0;
                  if (s4.equalsIgnoreCase("system")) {
                     b0 = 0;
                  } else if (s4.equalsIgnoreCase("monospace")) {
                     b0 = 32;
                  } else if (s4.equalsIgnoreCase("proportional")) {
                     b0 = 64;
                  }

                  byte b1 = 0;
                  if ((s3 = s3.toLowerCase()).indexOf("plain") != -1) {
                     b1 = 0;
                  }

                  if (s3.indexOf("bold") != -1) {
                     b1 = 1;
                  }

                  if (s3.indexOf("italic") != -1) {
                     b1 |= 2;
                  }

                  if (s3.indexOf("underlined") != -1) {
                     b1 |= 4;
                  }

                  byte b2 = 0;
                  if (s.equalsIgnoreCase("small")) {
                     b2 = 8;
                  } else if (s.equalsIgnoreCase("medium")) {
                     b2 = 0;
                  } else if (s.equalsIgnoreCase("large")) {
                     b2 = 16;
                  }

                  font = javax.microedition.lcdui.Font.getFont(b0, b1, b2);
               }
            }

            int j = xmlelement.getIntAttribute("keyCode", Integer.MIN_VALUE);
            int l = this.skinVersion;
            String s5 = "name";
            String s9 = xmlelement.getStringAttribute(s5, (String)null);
            s5 = "key";
            String s11 = xmlelement.getStringAttribute(s5, (String)null);
            s5 = "alignment";
            SoftButton softbutton = devicedisplayimpl.createSoftButton(
               l, s9, shape, j, s11, rectangle, xmlelement.getStringAttribute(s5, (String)null), vector, font
            );
            this.getButtons().addElement(softbutton);
            this.getSoftButtons().addElement(softbutton);
         }
      }
   }

   public static XMLElement loadXmlDocument(InputStream descriptor) throws IOException {
      XMLElement xmlelement = new XMLElement();

      try {
         InputStream inputstream = descriptor;
         XMLElement xmlelement1 = xmlelement;
         BufferedInputStream bufferedinputstream;
         (bufferedinputstream = new BufferedInputStream(inputstream)).mark(100);
         StringBuffer stringbuffer = new StringBuffer();

         int i;
         while ((i = bufferedinputstream.read()) != -1 && stringbuffer.length() < 100) {
            stringbuffer.append((char)i);
            if (i == 62) {
               break;
            }
         }

         bufferedinputstream.reset();
         String s = null;
         Matcher matcher;
         if ((matcher = Pattern.compile("(encoding=\")([\\p{Alnum}-]+)\"").matcher(stringbuffer.toString())).find()) {
            s = matcher.group(2);
         }

         BufferedReader bufferedreader;
         if (s == null) {
            bufferedreader = new BufferedReader(new InputStreamReader(bufferedinputstream));
         } else {
            bufferedreader = new BufferedReader(new InputStreamReader(bufferedinputstream, s));
         }

         try {
            xmlelement1.parseFromReader(bufferedreader, 1);
         } finally {
            bufferedreader.close();
            bufferedinputstream.close();
         }

         return xmlelement;
      } catch (XMLParseException xmlparseexception) {
         throw new IOException(xmlparseexception.toString());
      } catch (UnsupportedEncodingException unsupportedencodingexception) {
         throw new RuntimeException(unsupportedencodingexception);
      } catch (IOException ioexception) {
         throw new RuntimeException(ioexception);
      }
   }

   public static String expandResourcePath(String base, String src) {
      if (src.startsWith("/")) {
         base = src;
      } else {
         base = base + "/" + src;
      }

      if (base.startsWith("/")) {
         base = base.substring(1);
      }

      return base;
   }

   @Override
   public boolean vibrate(int duration) {
      return false;
   }

   @Override
   public InputMethod getInputMethod() {
      return this.emulatorContext != null ? this.emulatorContext.getDeviceInputMethod() : getEmulatorContext().getDeviceInputMethod();
   }

   public static DeviceImpl create(EmulatorContext emuContext, ClassLoader classLoader, String descriptorPath, Class defaultDeviceClass) throws IOException {
      XMLElement xmlelement = loadDeviceDescriptor(classLoader, descriptorPath);
      DeviceImpl deviceimpl = null;
      Enumeration enumeration = xmlelement.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement1;
         if ((xmlelement1 = (XMLElement)enumeration.nextElement()).name.equals("class-name")) {
            try {
               deviceimpl = (DeviceImpl)Class.forName(xmlelement1.contents, true, classLoader).newInstance();
               break;
            } catch (ClassNotFoundException classnotfoundexception) {
               throw new IOException(classnotfoundexception.getMessage());
            } catch (InstantiationException instantiationexception1) {
               throw new IOException(instantiationexception1.getMessage());
            } catch (IllegalAccessException illegalaccessexception1) {
               throw new IOException(illegalaccessexception1.getMessage());
            }
         }
      }

      if (deviceimpl == null) {
         try {
            deviceimpl = (DeviceImpl)defaultDeviceClass.newInstance();
         } catch (InstantiationException instantiationexception) {
            throw new IOException(instantiationexception.getMessage());
         } catch (IllegalAccessException illegalaccessexception) {
            throw new IOException(illegalaccessexception.getMessage());
         }
      }

      context = emuContext;
      deviceimpl.emulatorContext = emuContext;
      deviceimpl.descriptorLocation = descriptorPath;
      deviceimpl.loadConfig(classLoader, besourceBase(descriptorPath), xmlelement);
      return deviceimpl;
   }

   @Override
   public String getName() {
      return this.name;
   }

   @Override
   public Vector getButtons() {
      return this.buttons;
   }

   public void init(EmulatorContext emuContext, String descriptorPath) throws IOException {
      context = emuContext;
      if (descriptorPath.startsWith("/")) {
         this.descriptorLocation = descriptorPath.substring(1);
      } else {
         this.descriptorLocation = descriptorPath;
      }

      String s = descriptorPath.substring(0, descriptorPath.lastIndexOf("/"));
      XMLElement xmlelement = loadDeviceDescriptor(this.getClass().getClassLoader(), descriptorPath);
      this.loadConfig(this.getClass().getClassLoader(), s, xmlelement);
   }

   public void init(EmulatorContext emuContext) throws IOException {
      this.init(emuContext, "org/microemu/device/default/device.xml");
   }

   public static EmulatorContext getEmulatorContext() {
      EmulatorContext emulatorcontext = (EmulatorContext)threadContext.get();
      return emulatorcontext != null ? emulatorcontext : context;
   }

   @Override
   public boolean hasPointerEvents() {
      return this.hasPointerEvents;
   }

   @Override
   public Vector getSoftButtons() {
      return this.softButtons;
   }

   public static XMLElement inheritXML(XMLElement parent, XMLElement child, String parentName) {
      if (specialInheritanceAttributeSet == null) {
         (specialInheritanceAttributeSet = new Hashtable()).put("//FONTS/FONT", new String[]{"face", "style", "size"});
      }

      if (parent == null) {
         return child;
      }

      String s = child.contents;
      parent.contents = s;
      Enumeration enumeration = child.attributes.keys();

      while (enumeration.hasMoreElements()) {
         String s2 = (String)enumeration.nextElement();
         String s1 = s2;
         parent.setAttribute(s2, child.getAttribute(s1, null));
      }

      enumeration = child.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement1 = (XMLElement)enumeration.nextElement();
         String s3 = (parentName + "/" + xmlelement1.name).toUpperCase(Locale.ENGLISH);
         s = "name";
         XMLElement xmlelement;
         if (xmlelement1.getStringAttribute(s, (String)null) == null
            && child.countChildren(xmlelement1.name) <= 1
            && parent.countChildren(xmlelement1.name) <= 1) {
            xmlelement = parent.getChild(xmlelement1.name);
         } else {
            String[] astring;
            if ((astring = (String[])specialInheritanceAttributeSet.get(s3)) != null) {
               xmlelement = parent.getChildWithAttributes(xmlelement1.name, xmlelement1.getAttributes(astring));
            } else {
               s = "name";
               xmlelement = parent.getChild(xmlelement1.name, xmlelement1.getStringAttribute(s, (String)null));
            }
         }

         if (xmlelement1.getBooleanAttribute("override", false)) {
            xmlelement1.removeAttribute("override");
            if (xmlelement != null) {
               parent.removeChild(xmlelement);
               xmlelement = null;
            }
         }

         if (xmlelement == null) {
            parent.addChild(xmlelement1);
         } else {
            inheritXML(xmlelement, xmlelement1, s3);
         }
      }

      return parent;
   }

   public void loadConfig(ClassLoader classLoader, String base, XMLElement doc) throws IOException {
      String s = "name";
      String s1;
      if ((s1 = doc.getStringAttribute(s, (String)null)) != null) {
         this.name = s1;
      } else {
         this.name = base;
      }

      s = "xmlns";
      String s2;
      if ((s2 = doc.getStringAttribute(s, (String)null)) != null && s2.endsWith("/2.0.2/")) {
         this.skinVersion = 20002;
      } else {
         this.skinVersion = 20000;
      }

      this.hasPointerEvents = false;
      this.hasPointerMotionEvents = false;
      this.hasRepeatEvents = false;
      ((FontManagerImpl)this.getFontManager()).setAntialiasing(false);
      XMLElement xmlelement = doc.getChild("display");
      s2 = base;
      ClassLoader classloader = classLoader;
      DeviceImpl deviceimpl = this;
      DeviceDisplayImpl devicedisplayimpl = (DeviceDisplayImpl)this.getDeviceDisplay();
      if (xmlelement.getStringAttribute("resizable", "false").equalsIgnoreCase("true")) {
         devicedisplayimpl.setResizable(true);
      } else {
         devicedisplayimpl.setResizable(false);
      }

      Enumeration enumeration = xmlelement.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement1;
         if ((xmlelement1 = (XMLElement)enumeration.nextElement()).name.equals("numcolors")) {
            devicedisplayimpl.setNumColors(Integer.parseInt(xmlelement1.contents));
         } else if (xmlelement1.name.equals("iscolor")) {
            devicedisplayimpl.setIsColor(parseBoolean(xmlelement1.contents));
         } else if (xmlelement1.name.equals("numalphalevels")) {
            devicedisplayimpl.setNumAlphaLevels(Integer.parseInt(xmlelement1.contents));
         } else if (xmlelement1.name.equals("background")) {
            devicedisplayimpl.setBackgroundColor(new Color(Integer.parseInt(xmlelement1.contents, 16)));
         } else if (xmlelement1.name.equals("foreground")) {
            devicedisplayimpl.setForegroundColor(new Color(Integer.parseInt(xmlelement1.contents, 16)));
         } else if (xmlelement1.name.equals("rectangle")) {
            Rectangle rectangle = getRectangle(xmlelement1);
            if (devicedisplayimpl.isResizable()) {
               rectangle.x = 0;
               rectangle.y = 0;
            }

            devicedisplayimpl.setDisplayRectangle(rectangle);
         } else if (xmlelement1.name.equals("paintable")) {
            if (devicedisplayimpl.isResizable()) {
               devicedisplayimpl.setDisplayPaintable(new Rectangle(0, 0, devicedisplayimpl.getFullWidth(), devicedisplayimpl.getFullHeight()));
            } else {
               devicedisplayimpl.setDisplayPaintable(getRectangle(xmlelement1));
            }
         }
      }

      enumeration = xmlelement.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement3;
         if ((xmlelement3 = (XMLElement)enumeration.nextElement()).name.equals("img")) {
            s = "name";
            if (!xmlelement3.getStringAttribute(s, (String)null).equals("up")) {
               s = "name";
               if (!xmlelement3.getStringAttribute(s, (String)null).equals("down")) {
                  s = "name";
                  if (xmlelement3.getStringAttribute(s, (String)null).equals("mode")) {
                     s = "type";
                     if (xmlelement3.getStringAttribute(s, (String)null).equals("123")) {
                        s = "src";
                        devicedisplayimpl.setMode123Image(
                           new PositionedImage(
                              deviceimpl.loadImage(classloader, s2, xmlelement3.getStringAttribute(s, (String)null)),
                              getRectangle(xmlelement3.getChild("paintable"))
                           )
                        );
                     } else {
                        s = "type";
                        if (xmlelement3.getStringAttribute(s, (String)null).equals("abc")) {
                           s = "src";
                           devicedisplayimpl.setModeAbcLowerImage(
                              new PositionedImage(
                                 deviceimpl.loadImage(classloader, s2, xmlelement3.getStringAttribute(s, (String)null)),
                                 getRectangle(xmlelement3.getChild("paintable"))
                              )
                           );
                        } else {
                           s = "type";
                           if (xmlelement3.getStringAttribute(s, (String)null).equals("ABC")) {
                              s = "src";
                              devicedisplayimpl.setModeAbcUpperImage(
                                 new PositionedImage(
                                    deviceimpl.loadImage(classloader, s2, xmlelement3.getStringAttribute(s, (String)null)),
                                    getRectangle(xmlelement3.getChild("paintable"))
                                 )
                              );
                           }
                        }
                     }
                  }
                  continue;
               }
            }

            int i = deviceimpl.skinVersion;
            s = "name";
            String s4 = xmlelement3.getStringAttribute(s, (String)null);
            Rectangle rectangle2 = getRectangle(xmlelement3.getChild("paintable"));
            s = "src";
            Image image2 = deviceimpl.loadImage(classloader, s2, xmlelement3.getStringAttribute(s, (String)null));
            s = "src";
            SoftButton softbutton = devicedisplayimpl.createSoftButton(
               i, s4, rectangle2, image2, deviceimpl.loadImage(classloader, s2, xmlelement3.getStringAttribute(s, (String)null))
            );
            deviceimpl.getSoftButtons().addElement(softbutton);
         } else if (!xmlelement3.name.equals("icon")) {
            if (xmlelement3.name.equals("status")) {
               s = "name";
               if (xmlelement3.getStringAttribute(s, (String)null).equals("input")) {
                  Rectangle rectangle1 = getRectangle(xmlelement3.getChild("paintable"));
                  Enumeration enumeration2 = xmlelement3.children.elements();

                  while (enumeration2.hasMoreElements()) {
                     XMLElement xmlelement4;
                     if ((xmlelement4 = (XMLElement)enumeration2.nextElement()).name.equals("img")) {
                        s = "name";
                        if (xmlelement4.getStringAttribute(s, (String)null).equals("123")) {
                           s = "src";
                           devicedisplayimpl.setMode123Image(
                              new PositionedImage(deviceimpl.loadImage(classloader, s2, xmlelement4.getStringAttribute(s, (String)null)), rectangle1)
                           );
                        } else {
                           s = "name";
                           if (xmlelement4.getStringAttribute(s, (String)null).equals("abc")) {
                              s = "src";
                              devicedisplayimpl.setModeAbcLowerImage(
                                 new PositionedImage(deviceimpl.loadImage(classloader, s2, xmlelement4.getStringAttribute(s, (String)null)), rectangle1)
                              );
                           } else {
                              s = "name";
                              if (xmlelement4.getStringAttribute(s, (String)null).equals("ABC")) {
                                 s = "src";
                                 devicedisplayimpl.setModeAbcUpperImage(
                                    new PositionedImage(deviceimpl.loadImage(classloader, s2, xmlelement4.getStringAttribute(s, (String)null)), rectangle1)
                                 );
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            Image image = null;
            Image image1 = null;
            Enumeration enumeration1 = xmlelement3.children.elements();

            while (enumeration1.hasMoreElements()) {
               XMLElement xmlelement2;
               if ((xmlelement2 = (XMLElement)enumeration1.nextElement()).name.equals("img")) {
                  s = "name";
                  if (xmlelement2.getStringAttribute(s, (String)null).equals("normal")) {
                     s = "src";
                     image = deviceimpl.loadImage(classloader, s2, xmlelement2.getStringAttribute(s, (String)null));
                  } else {
                     s = "name";
                     if (xmlelement2.getStringAttribute(s, (String)null).equals("pressed")) {
                        s = "src";
                        image1 = deviceimpl.loadImage(classloader, s2, xmlelement2.getStringAttribute(s, (String)null));
                     }
                  }
               }
            }

            s = "name";
            SoftButton softbutton1 = devicedisplayimpl.createSoftButton(
               deviceimpl.skinVersion, xmlelement3.getStringAttribute(s, (String)null), getRectangle(xmlelement3.getChild("paintable")), image, image1
            );
            deviceimpl.getSoftButtons().addElement(softbutton1);
         }
      }

      Enumeration enumeration3 = doc.children.elements();

      while (enumeration3.hasMoreElements()) {
         XMLElement xmlelement5;
         if ((xmlelement5 = (XMLElement)enumeration3.nextElement()).name.equals("system-properties")) {
            XMLElement xmlelement6 = xmlelement5;
            deviceimpl = this;
            Enumeration enumeration4 = xmlelement6.children.elements();

            while (enumeration4.hasMoreElements()) {
               if ((xmlelement = (XMLElement)enumeration4.nextElement()).name.equals("system-property")) {
                  Map map = deviceimpl.systemProperties;
                  s = "name";
                  String s3 = xmlelement.getStringAttribute(s, (String)null);
                  s = "value";
                  map.put(s3, xmlelement.getStringAttribute(s, (String)null));
               }
            }
         } else if (xmlelement5.name.equals("img") && !((DeviceDisplayImpl)this.getDeviceDisplay()).isResizable()) {
            try {
               s = "name";
               if (xmlelement5.getStringAttribute(s, (String)null).equals("normal")) {
                  s = "src";
                  this.normalImage = this.loadImage(classLoader, base, xmlelement5.getStringAttribute(s, (String)null));
               } else {
                  s = "name";
                  if (xmlelement5.getStringAttribute(s, (String)null).equals("over")) {
                     s = "src";
                     this.overImage = this.loadImage(classLoader, base, xmlelement5.getStringAttribute(s, (String)null));
                  } else {
                     s = "name";
                     if (xmlelement5.getStringAttribute(s, (String)null).equals("pressed")) {
                        s = "src";
                        this.pressedImage = this.loadImage(classLoader, base, xmlelement5.getStringAttribute(s, (String)null));
                     }
                  }
               }
            } catch (IOException ioexception) {
               PrintStream printstream = System.out;
               StringBuffer stringbuffer = new StringBuffer("Cannot load ");
               s = "src";
               printstream.println(stringbuffer.append(xmlelement5.getStringAttribute(s, (String)null)).toString());
               return;
            }
         } else if (xmlelement5.name.equals("fonts")) {
            this.parseFonts(classLoader, base, xmlelement5);
         } else if (xmlelement5.name.equals("input") || xmlelement5.name.equals("keyboard")) {
            this.parseInput(xmlelement5);
         }
      }
   }

   public static String besourceBase(String descriptorPath) {
      return descriptorPath.substring(0, descriptorPath.lastIndexOf("/"));
   }

   public static void setThreadEmulatorContext(EmulatorContext emuContext) {
      threadContext.set(emuContext);
   }

   public void parseFonts(ClassLoader classLoader, String base, XMLElement tmp) throws IOException {
      FontManagerImpl fontmanagerimpl = (FontManagerImpl)this.getFontManager();
      String s = "hint";
      String s1 = tmp.getStringAttribute(s, (String)null);
      boolean flag = false;
      if (s1 != null && s1.equals("antialiasing")) {
         flag = true;
      }

      fontmanagerimpl.setAntialiasing(flag);
      Enumeration enumeration = tmp.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement;
         if ((xmlelement = (XMLElement)enumeration.nextElement()).name.equals("font")) {
            s = "face";
            String s2 = xmlelement.getStringAttribute(s, (String)null).toLowerCase();
            s = "style";
            String s3 = xmlelement.getStringAttribute(s, (String)null).toLowerCase();
            s = "size";
            String s4 = xmlelement.getStringAttribute(s, (String)null).toLowerCase();
            if (s2.startsWith("face_")) {
               s2 = s2.substring(5);
            }

            if (s3.startsWith("style_")) {
               s3 = s3.substring(6);
            }

            if (s4.startsWith("size_")) {
               s4 = s4.substring(5);
            }

            Enumeration enumeration1 = xmlelement.children.elements();

            while (enumeration1.hasMoreElements()) {
               XMLElement xmlelement1;
               if ((xmlelement1 = (XMLElement)enumeration1.nextElement()).name.equals("system")) {
                  s = "name";
                  String s5 = xmlelement1.getStringAttribute(s, (String)null);
                  s = "style";
                  String s6 = xmlelement1.getStringAttribute(s, (String)null);
                  s = "size";
                  int i = Integer.parseInt(xmlelement1.getStringAttribute(s, (String)null));
                  fontmanagerimpl.setFont(s2, s3, s4, fontmanagerimpl.createSystemFont(s5, s6, i, flag));
               } else if (xmlelement1.name.equals("ttf")) {
                  s = "src";
                  String s7 = xmlelement1.getStringAttribute(s, (String)null);
                  s = "style";
                  String s8 = xmlelement1.getStringAttribute(s, (String)null);
                  s = "size";
                  int j = Integer.parseInt(xmlelement1.getStringAttribute(s, (String)null));
                  fontmanagerimpl.setFont(s2, s3, s4, fontmanagerimpl.createTrueTypeFont(getResourceUrl(classLoader, base, s7), s8, j, flag));
               }
            }
         }
      }
   }

   @Override
   public void init() {
   }

   @Override
   public Map getSystemProperties() {
      return this.systemProperties;
   }

   public static XMLElement loadDeviceDescriptor(ClassLoader classLoader, String descriptorPath) throws IOException {
      InputStream inputstream;
      if ((inputstream = classLoader.getResourceAsStream(descriptorPath)) == null) {
         throw new IOException("Cannot find descriptor emu.at: " + descriptorPath);
      }

      XMLElement xmlelement;
      try {
         xmlelement = loadXmlDocument(inputstream);
      } finally {
         IOUtils.closeQuietly(inputstream);
      }

      String s = "extends";
      String s1;
      return (s1 = xmlelement.getStringAttribute(s, (String)null)) != null
         ? inheritXML(loadDeviceDescriptor(classLoader, expandResourcePath(besourceBase(descriptorPath), s1)), xmlelement, "/")
         : xmlelement;
   }

   @Override
   public DeviceDisplay getDeviceDisplay() {
      return this.emulatorContext != null ? this.emulatorContext.getDeviceDisplay() : getEmulatorContext().getDeviceDisplay();
   }

   public static boolean parseBoolean(String value) {
      return value.toLowerCase().equals(new String("true").toLowerCase());
   }

   public static Polygon getPolygon(XMLElement source) {
      Polygon polygon = new Polygon();
      Enumeration enumeration = source.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement;
         if ((xmlelement = (XMLElement)enumeration.nextElement()).name.equals("point")) {
            String s = "x";
            int i = Integer.parseInt(xmlelement.getStringAttribute(s, (String)null));
            s = "y";
            polygon.addPoint(i, Integer.parseInt(xmlelement.getStringAttribute(s, (String)null)));
         }
      }

      return polygon;
   }

   @Override
   public Image getPressedImage() {
      return this.pressedImage;
   }

   public static Rectangle getRectangle(XMLElement source) {
      Rectangle rectangle = new Rectangle();
      Enumeration enumeration = source.children.elements();

      while (enumeration.hasMoreElements()) {
         XMLElement xmlelement;
         if ((xmlelement = (XMLElement)enumeration.nextElement()).name.equals("x")) {
            rectangle.x = Integer.parseInt(xmlelement.contents);
         } else if (xmlelement.name.equals("y")) {
            rectangle.y = Integer.parseInt(xmlelement.contents);
         } else if (xmlelement.name.equals("width")) {
            rectangle.width = Integer.parseInt(xmlelement.contents);
         } else if (xmlelement.name.equals("height")) {
            rectangle.height = Integer.parseInt(xmlelement.contents);
         }
      }

      return rectangle;
   }

   @Override
   public Image getNormalImage() {
      return this.normalImage;
   }

   public Image loadImage(ClassLoader classLoader, String base, String src) throws IOException {
      URL url = getResourceUrl(classLoader, base, src);
      return ((DeviceDisplayImpl)this.getDeviceDisplay()).createSystemImage(url);
   }

   @Override
   public FontManager getFontManager() {
      return this.emulatorContext != null ? this.emulatorContext.getDeviceFontManager() : getEmulatorContext().getDeviceFontManager();
   }

   @Override
   public void destroy() {
   }

   public static URL getResourceUrl(ClassLoader classLoader, String base, String src) throws IOException {
      base = expandResourcePath(base, src);
      URL url;
      if ((url = classLoader.getResource(base)) == null) {
         throw new IOException("Cannot find resource: " + base);
      } else {
         return url;
      }
   }

   @Override
   public Image getOverImage() {
      return this.overImage;
   }

   @Override
   public boolean hasPointerMotionEvents() {
      return this.hasPointerMotionEvents;
   }
}
