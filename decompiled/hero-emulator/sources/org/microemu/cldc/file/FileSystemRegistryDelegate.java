package org.microemu.cldc.file;

import java.util.Enumeration;
import javax.microedition.io.file.FileSystemListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/file/FileSystemRegistryDelegate.class */
public interface FileSystemRegistryDelegate {
    Enumeration listRoots();

    boolean removeFileSystemListener(FileSystemListener fileSystemListener);

    boolean addFileSystemListener(FileSystemListener fileSystemListener);
}
