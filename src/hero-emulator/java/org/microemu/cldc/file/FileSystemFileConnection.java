package org.microemu.cldc.file;

import emu.FileSystemFileConnectionBooleanAction;
import emu.FileSystemFileConnectionCanReadAction;
import emu.FileSystemFileConnectionCanWriteAction;
import emu.FileSystemFileConnectionCreateAction;
import emu.FileSystemFileConnectionDeleteAction;
import emu.FileSystemFileConnectionDirectorySizeAction;
import emu.FileSystemFileConnectionExistsAction;
import emu.FileSystemFileConnectionFileSizeAction;
import emu.FileSystemFileConnectionInitAction;
import emu.FileSystemFileConnectionInvokeGetterAction;
import emu.FileSystemFileConnectionInvokeSetterAction;
import emu.FileSystemFileConnectionIsHiddenAction;
import emu.FileSystemFileConnectionLastModifiedAction;
import emu.FileSystemFileConnectionListAction;
import emu.FileSystemFileConnectionMkdirAction;
import emu.FileSystemFileConnectionOpenInputStreamAction;
import emu.FileSystemFileConnectionOpenOutputStreamAction;
import emu.FileSystemFileConnectionRenameAction;
import emu.FileSystemFileConnectionSetReadOnlyAction;
import emu.FileSystemFileConnectionTruncateAction;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.io.file.ConnectionClosedException;
import javax.microedition.io.file.FileConnection;

public class FileSystemFileConnection implements FileConnection {
   public static boolean java15 = false;
   public Throwable locationClosedFrom = null;
   public String fsRootConfig;
   public FileSystemConnectorImpl notifyClosed;
   public String host;
   public String fullPath;
   public boolean isRoot;
   public AccessControlContext acc;
   public OutputStream opendOutputStream;
   public InputStream opendInputStream;
   public boolean isDirectory;
   public File file;
   public File fsRoot;

   @Override
   public String getName() {
      this.throwClosed();
      if (this.isRoot) {
         return "";
      } else {
         return this.isDirectory ? this.file.getName() + '/' : this.file.getName();
      }
   }

   @Override
   public void create() throws IOException {
      this.throwClosed();
      this.doPrivilegedIO(new FileSystemFileConnectionCreateAction(this));
   }

   @Override
   public Enumeration list(String filter, boolean includeHidden) throws IOException {
      this.throwClosed();
      return (Enumeration)this.doPrivilegedIO(new FileSystemFileConnectionListAction(this, filter, includeHidden));
   }

   public static File getRoot(String rootPath) {
      try {
         if (rootPath == null) {
            File file3;
            if (!(file3 = new File(System.getProperty("user.home") + "/.microemulator/filesystem")).exists()) {
               if (!file3.mkdirs()) {
                  throw new RuntimeException("Can't create filesystem root " + file3.getAbsolutePath());
               }

               File file2;
               if (!(file2 = new File(file3, "c")).exists()) {
                  file2.mkdirs();
               }

               if (!(file2 = new File(file3, "e")).exists()) {
                  file2.mkdirs();
               }
            }

            return file3;
         } else {
            File file1;
            if (!(file1 = new File(rootPath)).isDirectory()) {
               throw new RuntimeException("Can't find filesystem root " + file1.getAbsolutePath());
            } else {
               return file1;
            }
         }
      } catch (SecurityException securityexception) {
         System.out.println("Cannot access user.home " + securityexception);
         return null;
      }
   }

   public void throwClosed() {
      if (this.file == null) {
         if (this.locationClosedFrom != null) {
            this.locationClosedFrom.printStackTrace();
         }

         throw new ConnectionClosedException("Connection already closed");
      }
   }

   @Override
   public String getPath() {
      this.throwClosed();
      if (this.isRoot) {
         return "/" + this.fullPath + '/';
      }

      int i;
      return (i = this.fullPath.lastIndexOf(47)) == -1 ? "/" : "/" + this.fullPath.substring(0, i + 1);
   }

   @Override
   public void truncate(long byteOffset) throws IOException {
      this.throwClosed();
      this.doPrivilegedIO(new FileSystemFileConnectionTruncateAction(this, byteOffset));
   }

   public static long callDirectorySize(File dir, boolean includeSubDirs) {
      return directorySize(dir, includeSubDirs);
   }

   @Override
   public void delete() throws IOException {
      this.throwClosed();
      this.doPrivilegedIO(new FileSystemFileConnectionDeleteAction(this));
   }

   @Override
   public boolean canWrite() {
      this.throwClosed();
      return doPrivilegedBoolean(new FileSystemFileConnectionCanWriteAction(this));
   }

   @Override
   public boolean canRead() {
      this.throwClosed();
      return doPrivilegedBoolean(new FileSystemFileConnectionCanReadAction(this));
   }

   @Override
   public OutputStream openOutputStream(long byteOffset) throws IOException {
      this.throwClosed();
      this.throwOpenDirectory();
      if (this.opendOutputStream != null) {
         throw new IOException("OutputStream already opened");
      }

      this.truncate(byteOffset);
      return this.openOutputStream(true);
   }

   public long getFileValueJava6(String getterName) {
      if (java15) {
         throw new SecurityException("Not supported on Java version < 6");
      }

      try {
         Method method = this.file.getClass().getMethod(getterName);
         return (Long)this.doPrivilegedIO(new FileSystemFileConnectionInvokeGetterAction(this, method));
      } catch (NoSuchMethodException nosuchmethodexception) {
         java15 = true;
         throw new SecurityException("Not supported on Java version < 6");
      } catch (IOException ioexception) {
         throw new RuntimeException(ioexception);
      }
   }

   public static File getFsRoot(FileSystemFileConnection connection) {
      return connection.fsRoot;
   }

   @Override
   public OutputStream openOutputStream() throws IOException {
      return this.openOutputStream(false);
   }

   @Override
   public void rename(String newName) throws IOException {
      this.throwClosed();
      if (newName.indexOf(47) != -1) {
         throw new IllegalArgumentException("Name contains path specification " + newName);
      }

      this.doPrivilegedIO(new FileSystemFileConnectionRenameAction(this, newName));
      this.fullPath = this.getPath() + newName;
   }

   public static boolean doPrivilegedBoolean(FileSystemFileConnectionBooleanAction action) {
      return (Boolean) (AccessController.doPrivileged(action));
   }

   @Override
   public void close() {
      if (this.file != null) {
         if (this.notifyClosed != null) {
            this.notifyClosed.openConnection.remove(this);
         }

         this.locationClosedFrom = new Throwable();
         this.locationClosedFrom.fillInStackTrace();
         this.file = null;
      }
   }

   public static File getFile(FileSystemFileConnection connection) {
      return connection.file;
   }

   @Override
   public String getURL() {
      this.throwClosed();
      return "file://" + this.host + '/' + this.fullPath + (this.isDirectory ? "/" : "");
   }

   @Override
   public DataOutputStream openDataOutputStream() throws IOException {
      return new DataOutputStream(this.openOutputStream());
   }

   public static File setFile(FileSystemFileConnection connection, File newFile) {
      return connection.file = newFile;
   }

   public Object doPrivilegedIO(PrivilegedExceptionAction action) throws IOException {
      return FileSystemConnectorImpl.doPrivilegedIO(action, this.acc);
   }

   public static boolean setIsDirectory(FileSystemFileConnection connection, boolean directory) {
      return connection.isDirectory = directory;
   }

   public static long directorySize(File dir, boolean includeSubDirs) {
      long i = 0L;
      File[] afile;
      if ((afile = dir.listFiles()) == null) {
         return 0L;
      }

      for (int j = 0; j < afile.length; j++) {
         File file1 = afile[j];
         if (includeSubDirs && file1.isDirectory()) {
            i += directorySize(file1, true);
         } else {
            i += file1.length();
         }
      }

      return i;
   }

   @Override
   public boolean exists() {
      this.throwClosed();
      return doPrivilegedBoolean(new FileSystemFileConnectionExistsAction(this));
   }

   @Override
   public void mkdir() throws IOException {
      this.throwClosed();
      this.doPrivilegedIO(new FileSystemFileConnectionMkdirAction(this));
   }

   public void throwOpenDirectory() throws IOException {
      if (this.isDirectory) {
         throw new IOException("Unable to open Stream on directory");
      }
   }

   @Override
   public long directorySize(boolean includeSubDirs) throws IOException {
      this.throwClosed();
      return (Long)this.doPrivilegedIO(new FileSystemFileConnectionDirectorySizeAction(this, includeSubDirs));
   }

   @Override
   public long totalSize() {
      this.throwClosed();
      return this.fsRoot == null ? -1L : this.getFileValueJava6("getTotalSpace");
   }

   public static InputStream setOpendInputStream(FileSystemFileConnection connection, InputStream inputStream) {
      return connection.opendInputStream = null;
   }

   public static Enumeration listRoots(String rootConfig, String rootName) {
      File[] afile;
      if (rootName != null) {
         (afile = new File[1])[0] = getRoot(rootConfig + rootName);
      } else if ((afile = getRoot(rootConfig).listFiles()) == null) {
         return new Vector().elements();
      }

      Vector vector = new Vector();

      for (int i = 0; i < afile.length; i++) {
         File file1;
         if (!(file1 = afile[i]).isHidden() && file1.isDirectory()) {
            vector.add(file1.getName() + '/');
         }
      }

      return vector.elements();
   }

   @Override
   public boolean isDirectory() {
      this.throwClosed();
      return this.isDirectory;
   }

   public static OutputStream setOpendOutputStream(FileSystemFileConnection connection, OutputStream outputStream) {
      return connection.opendOutputStream = null;
   }

   public void setFileValueJava6(String setterName, Boolean value) throws IOException {
      if (java15) {
         throw new IOException("Not supported on Java version < 6");
      }

      try {
         Method method = this.file.getClass().getMethod(setterName, boolean.class);
         this.doPrivilegedIO(new FileSystemFileConnectionInvokeSetterAction(this, method, value));
      } catch (NoSuchMethodException nosuchmethodexception) {
         java15 = true;
         throw new IOException("Not supported on Java version < 6");
      }
   }

   @Override
   public DataInputStream openDataInputStream() throws IOException {
      return new DataInputStream(this.openInputStream());
   }

   public static Enumeration listPrivileged(FileSystemFileConnection connection, String filter, boolean includeHidden) throws IOException {
      boolean flag = includeHidden;
      if (!connection.file.isDirectory()) {
         throw new IOException("Not a directory " + connection.file.getAbsolutePath());
      }

      File[] afile;
      if ((afile = connection.file.listFiles((FilenameFilter)null)) == null) {
         return new Vector().elements();
      }

      Vector vector = new Vector();

      for (int i = 0; i < afile.length; i++) {
         File file1 = afile[i];
         if (flag || !file1.isHidden()) {
            if (file1.isDirectory()) {
               vector.add(file1.getName() + '/');
            } else {
               vector.add(file1.getName());
            }
         }
      }

      return vector.elements();
   }

   @Override
   public long fileSize() throws IOException {
      this.throwClosed();
      return (Long)this.doPrivilegedIO(new FileSystemFileConnectionFileSizeAction(this));
   }

   @Override
   public void setFileConnection(String fileName) {
      this.throwClosed();
   }

   public static String getFsRootConfig(FileSystemFileConnection connection) {
      return connection.fsRootConfig;
   }

   @Override
   public InputStream openInputStream() throws IOException {
      this.throwClosed();
      this.throwOpenDirectory();
      if (this.opendInputStream != null) {
         throw new IOException("InputStream already opened");
      }

      this.opendInputStream = (InputStream)this.doPrivilegedIO(new FileSystemFileConnectionOpenInputStreamAction(this));
      return this.opendInputStream;
   }

   @Override
   public long usedSize() throws IOException {
      return this.fileSize();
   }

   public OutputStream openOutputStream(boolean append) throws IOException {
      this.throwClosed();
      this.throwOpenDirectory();
      if (this.opendOutputStream != null) {
         throw new IOException("OutputStream already opened");
      }

      this.opendOutputStream = (OutputStream)this.doPrivilegedIO(new FileSystemFileConnectionOpenOutputStreamAction(this, append));
      return this.opendOutputStream;
   }

   @Override
   public void setWritable(boolean writable) throws IOException {
      this.throwClosed();
      if (!writable) {
         this.doPrivilegedIO(new FileSystemFileConnectionSetReadOnlyAction(this));
      } else {
         this.setFileValueJava6("setWritable", writable);
      }
   }

   @Override
   public void setReadable(boolean readable) throws IOException {
      this.throwClosed();
      this.setFileValueJava6("setReadable", readable);
   }

   @Override
   public void setHidden(boolean hidden) {
      this.throwClosed();
   }

   public static String getFullPath(FileSystemFileConnection connection) {
      return connection.fullPath;
   }

   @Override
   public boolean isHidden() {
      this.throwClosed();
      return doPrivilegedBoolean(new FileSystemFileConnectionIsHiddenAction(this));
   }

   public static File setFsRoot(FileSystemFileConnection connection, File root) {
      return connection.fsRoot = root;
   }

   @Override
   public Enumeration list() throws IOException {
      return this.list((String)null, false);
   }

   public FileSystemFileConnection(String rootConfig, String name, FileSystemConnectorImpl closeNotifier) throws IOException {
      int i;
      if ((i = name.indexOf(47)) == -1) {
         throw new IOException("Invalid path " + name);
      }

      this.fsRootConfig = rootConfig;
      this.notifyClosed = closeNotifier;
      this.host = name.substring(0, i);
      this.fullPath = name.substring(i + 1);
      if (this.fullPath.length() == 0) {
         throw new IOException("Invalid path " + name);
      }

      int j = this.fullPath.indexOf(47);
      this.isRoot = j == -1 || j == this.fullPath.length() - 1;
      if (this.fullPath.charAt(this.fullPath.length() - 1) == '/') {
         this.fullPath = this.fullPath.substring(0, this.fullPath.length() - 1);
      }

      this.acc = AccessController.getContext();
      AccessController.doPrivileged(new FileSystemFileConnectionInitAction(this), this.acc);
   }

   @Override
   public long lastModified() {
      this.throwClosed();
      return (Long) (AccessController.doPrivileged(new FileSystemFileConnectionLastModifiedAction(this), this.acc));
   }

   @Override
   public boolean isOpen() {
      return this.file != null;
   }

   @Override
   public long availableSize() {
      this.throwClosed();
      return this.fsRoot == null ? -1L : this.getFileValueJava6("getFreeSpace");
   }
}
