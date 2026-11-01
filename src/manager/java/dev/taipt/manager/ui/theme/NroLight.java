package dev.taipt.manager.ui.theme;

import com.formdev.flatlaf.FlatLightLaf;

/**
 * Light look and feel of the Control Manager (docs/design/control-manager.md 3.5): FlatLaf light with the manager's
 * tokens ("Nro.*") from NroLight.properties next to this class, which FlatLaf loads by the class name.
 */
public class NroLight extends FlatLightLaf {
    public static final String NAME = "NroLight";

    @Override
    public String getName() {
        return NAME;
    }
}
