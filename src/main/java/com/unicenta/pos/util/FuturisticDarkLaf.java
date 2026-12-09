//    uniCenta oPOS  - Touch Friendly Point Of Sale
//    Tema visual futurista (JCell). Solo capa de presentación.

package com.unicenta.pos.util;

import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.UIDefaults;

/** Look and Feel "Futurista Oscuro": FlatLaf con los tokens de {@link FuturisticTheme}. */
public class FuturisticDarkLaf extends FlatDarkLaf {

  public static final String NAME = "Futurista Oscuro";

  @Override
  public String getName() {
    return NAME;
  }

  @Override
  public String getID() {
    return "FuturisticDark";
  }

  @Override
  public UIDefaults getDefaults() {
    UIDefaults defaults = super.getDefaults();
    FuturisticTheme.apply(defaults, true);
    return defaults;
  }
}
