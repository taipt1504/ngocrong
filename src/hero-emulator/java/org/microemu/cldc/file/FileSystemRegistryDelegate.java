package org.microemu.cldc.file;

import java.util.Enumeration;
import javax.microedition.io.file.FileSystemListener;

public interface FileSystemRegistryDelegate {
   Enumeration listRoots();

   boolean removeFileSystemListener(FileSystemListener listener);

   boolean addFileSystemListener(FileSystemListener listener);
}
