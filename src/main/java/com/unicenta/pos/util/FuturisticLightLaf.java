//    uniCenta oPOS  - Touch Friendly Point Of Sale
//    Tema visual futurista (JCell). Solo capa de presentación.

package com.unicenta.pos.util;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIDefaults;

/** Look and Feel "Futurista Claro": FlatLaf con los tokens de {@link FuturisticTheme}. */
public class FuturisticLightLaf extends FlatLightLaf {

  public static final String NAME = "Futurista Claro";

  @Override
  public String getName() {
    return NAME;
  }

  @Override
  public String getID() {
    return "FuturisticLight";
  }

  @Override
  public UIDefaults getDefaults() {
    UIDefaults defaults = super.getDefaults();
    FuturisticTheme.apply(defaults, false);
    return defaults;
  }
}
