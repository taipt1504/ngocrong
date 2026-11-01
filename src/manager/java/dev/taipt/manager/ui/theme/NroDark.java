package dev.taipt.manager.ui.theme;

import com.formdev.flatlaf.FlatDarkLaf;

/** Dark look and feel of the Control Manager: FlatLaf dark with the tokens of NroDark.properties (see NroLight). */
public class NroDark extends FlatDarkLaf {
    public static final String NAME = "NroDark";

    @Override
    public String getName() {
        return NAME;
    }
}
