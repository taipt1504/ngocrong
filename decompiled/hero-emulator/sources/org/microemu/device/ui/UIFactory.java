package org.microemu.device.ui;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.List;
import javax.microedition.lcdui.TextBox;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/ui/UIFactory.class */
public interface UIFactory {
    FormUI createFormUI(Form form);

    TextBoxUI createTextBoxUI(TextBox textBox);

    CanvasUI createCanvasUI(Canvas canvas);

    EventDispatcher createEventDispatcher(Display display);

    CommandUI createCommandUI(Command command);

    AlertUI createAlertUI(Alert alert);

    ListUI createListUI(List list);
}
