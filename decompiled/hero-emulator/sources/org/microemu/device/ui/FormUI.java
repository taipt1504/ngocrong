package org.microemu.device.ui;

import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.Item;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/ui/FormUI.class */
public interface FormUI extends DisplayableUI {
    void insert(int i, Item item);

    void deleteAll();

    void delete(int i);

    int append(String str);

    int append(Item item);

    int append(Image image);

    void set(int i, Item item);
}
