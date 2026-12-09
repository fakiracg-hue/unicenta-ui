//    uniCenta oPOS  - Touch Friendly Point Of Sale
//    Tema visual futurista (JCell). Solo capa de presentación.

package com.unicenta.pos.util;

import java.awt.Color;
import java.awt.Font;
import javax.swing.UIDefaults;
import javax.swing.UIManager;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.FontUIResource;

/**
 * Tokens de diseño centralizados del tema futurista y su aplicación sobre FlatLaf.
 * Cualquier color, radio o tipografía del tema se cambia aquí, en un único lugar.
 * No contiene lógica de negocio.
 */
public final class FuturisticTheme {

  private FuturisticTheme() {
  }

  /** Paleta de un modo (oscuro o claro). */
  public static final class Palette {
    public final Color background;   // fondo de la ventana
    public final Color surface;      // tarjetas, paneles
    public final Color surfaceAlt;   // campos, cabeceras, hover
    public final Color border;
    public final Color text;
    public final Color textDim;
    public final Color accent;       // cian / azul eléctrico
    public final Color accentText;   // texto sobre el acento
    public final Color accent2;      // morado, selección
    public final Color ok;
    public final Color warn;
    public final Color error;

    Palette(String background, String surface, String surfaceAlt, String border, String text, String textDim,
            String accent, String accentText, String accent2, String ok, String warn, String error) {
      this.background = Color.decode(background);
      this.surface = Color.decode(surface);
      this.surfaceAlt = Color.decode(surfaceAlt);
      this.border = Color.decode(border);
      this.text = Color.decode(text);
      this.textDim = Color.decode(textDim);
      this.accent = Color.decode(accent);
      this.accentText = Color.decode(accentText);
      this.accent2 = Color.decode(accent2);
      this.ok = Color.decode(ok);
      this.warn = Color.decode(warn);
      this.error = Color.decode(error);
    }
  }

  public static final Palette DARK = new Palette(
          "#0B1020", "#121A33", "#1A2447", "#2B3A6B", "#E8EEFF", "#9AA9D6",
          "#22D3EE", "#04121F", "#6D5DF6", "#34D399", "#FBBF24", "#FF5370");

  /** Modo claro de alto contraste: texto casi negro sobre blanco, acento más oscuro para leerse bien. */
  public static final Palette LIGHT = new Palette(
          "#F2F5FC", "#FFFFFF", "#E6ECF8", "#9FB0D4", "#0B1020", "#44527A",
          "#0369A1", "#FFFFFF", "#5B4BDB", "#047857", "#B45309", "#C81E3A");

  // Radios y espaciados
  public static final int ARC_BUTTON = 16;
  public static final int ARC_FIELD = 12;
  public static final int ARC_CARD = 18;
  public static final int ROW_HEIGHT = 32;
  public static final int SCROLLBAR_WIDTH = 12;

  /** Familia tipográfica preferida; si no existe en el equipo se usa la lógica SansSerif. */
  public static final String[] FONT_FAMILIES = {"Segoe UI", "Inter", "Roboto", "Noto Sans", "SansSerif"};

  public static String fontFamily() {
    java.util.Set<String> installed = new java.util.HashSet<>(java.util.Arrays.asList(
            java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames()));
    for (String f : FONT_FAMILIES) {
      if (installed.contains(f)) {
        return f;
      }
    }
    return Font.SANS_SERIF;
  }

  public static Palette palette(boolean dark) {
    return dark ? DARK : LIGHT;
  }

  private static ColorUIResource c(Color color) {
    return new ColorUIResource(color);
  }

  /** Escribe los tokens en la tabla de valores del Look and Feel. */
  public static void apply(UIDefaults d, boolean dark) {
    Palette p = palette(dark);

    d.put("defaultFont", new FontUIResource(fontFamily(), Font.PLAIN, 14));

    // Superficies
    d.put("Panel.background", c(p.background));
    d.put("Viewport.background", c(p.background));
    d.put("ScrollPane.background", c(p.background));
    d.put("SplitPane.background", c(p.background));
    d.put("Label.foreground", c(p.text));
    d.put("Label.disabledForeground", c(p.textDim));
    d.put("Separator.foreground", c(p.border));
    d.put("Component.borderColor", c(p.border));
    d.put("Component.arc", ARC_FIELD);
    d.put("Component.focusWidth", 1);
    d.put("Component.focusColor", c(p.accent));
    d.put("Component.focusedBorderColor", c(p.accent));

    // Botones
    d.put("Button.arc", ARC_BUTTON);
    d.put("Button.background", c(p.surfaceAlt));
    d.put("Button.foreground", c(p.text));
    d.put("Button.borderColor", c(p.border));
    d.put("Button.hoverBackground", c(dark ? p.surface.brighter() : p.surfaceAlt.darker()));
    d.put("Button.pressedBackground", c(p.accent2));
    d.put("Button.default.background", c(p.accent));
    d.put("Button.default.foreground", c(p.accentText));
    d.put("Button.default.focusColor", c(p.accent2));
    d.put("Button.margin", new java.awt.Insets(6, 14, 6, 14));
    d.put("ToggleButton.selectedBackground", c(p.accent));
    d.put("ToggleButton.selectedForeground", c(p.accentText));

    // Campos de texto
    d.put("TextComponent.arc", ARC_FIELD);
    d.put("TextField.background", c(p.surface));
    d.put("TextField.foreground", c(p.text));
    d.put("TextField.caretForeground", c(p.accent));
    d.put("TextField.inactiveBackground", c(p.surfaceAlt));
    d.put("FormattedTextField.background", c(p.surface));
    d.put("PasswordField.background", c(p.surface));
    d.put("TextArea.background", c(p.surface));
    d.put("TextArea.foreground", c(p.text));
    d.put("TextPane.background", c(p.surface));
    d.put("EditorPane.background", c(p.surface));
    d.put("ComboBox.background", c(p.surface));
    d.put("ComboBox.foreground", c(p.text));
    d.put("ComboBox.buttonBackground", c(p.surfaceAlt));
    d.put("Spinner.background", c(p.surface));
    d.put("CheckBox.icon.selectedBackground", c(p.accent));
    d.put("CheckBox.icon.checkmarkColor", c(p.accentText));
    d.put("CheckBox.icon.focusedBorderColor", c(p.accent));
    d.put("RadioButton.icon.centerDiameter", 8);

    // Tablas y listas
    d.put("Table.background", c(p.surface));
    d.put("Table.foreground", c(p.text));
    d.put("Table.gridColor", c(p.border));
    d.put("Table.rowHeight", ROW_HEIGHT);
    d.put("Table.selectionBackground", c(p.accent2));
    d.put("Table.selectionForeground", c(Color.WHITE));
    d.put("Table.selectionInactiveBackground", c(p.accent2));
    d.put("Table.selectionInactiveForeground", c(Color.WHITE));
    d.put("Table.showHorizontalLines", Boolean.TRUE);
    d.put("Table.showVerticalLines", Boolean.FALSE);
    d.put("Table.alternateRowColor", c(dark ? p.background.brighter() : p.surfaceAlt));
    d.put("TableHeader.background", c(p.surfaceAlt));
    d.put("TableHeader.foreground", c(p.accent));
    d.put("TableHeader.bottomSeparatorColor", c(p.accent));
    d.put("List.background", c(p.surface));
    d.put("List.foreground", c(p.text));
    d.put("List.selectionBackground", c(p.accent2));
    d.put("List.selectionForeground", c(Color.WHITE));
    d.put("List.selectionInactiveBackground", c(p.accent2));
    d.put("List.selectionInactiveForeground", c(Color.WHITE));
    d.put("Tree.background", c(p.surface));
    d.put("Tree.selectionBackground", c(p.accent2));
    d.put("Tree.selectionForeground", c(Color.WHITE));

    // Pestañas, menús, barras
    d.put("TabbedPane.background", c(p.background));
    d.put("TabbedPane.selectedBackground", c(p.surface));
    d.put("TabbedPane.underlineColor", c(p.accent));
    d.put("TabbedPane.selectedForeground", c(p.accent));
    d.put("TabbedPane.hoverColor", c(p.surfaceAlt));
    d.put("TabbedPane.tabHeight", 40);
    d.put("MenuBar.background", c(p.surface));
    d.put("PopupMenu.background", c(p.surface));
    d.put("MenuItem.selectionBackground", c(p.accent2));
    d.put("MenuItem.selectionForeground", c(Color.WHITE));
    d.put("ScrollBar.width", SCROLLBAR_WIDTH);
    d.put("ScrollBar.thumbArc", 999);
    d.put("ScrollBar.thumbInsets", new java.awt.Insets(2, 2, 2, 2));
    d.put("ScrollBar.thumb", c(p.border));
    d.put("ScrollBar.hoverThumbColor", c(p.accent));
    d.put("ProgressBar.foreground", c(p.accent));
    d.put("Slider.thumbColor", c(p.accent));
    d.put("Slider.trackColor", c(p.border));
    d.put("ToolTip.background", c(p.surfaceAlt));
    d.put("ToolTip.foreground", c(p.text));
    d.put("TitlePane.background", c(p.surface));
    d.put("TitlePane.foreground", c(p.text));
    d.put("OptionPane.background", c(p.background));
    d.put("Component.error.borderColor", c(p.error));
    d.put("Component.warning.borderColor", c(p.warn));
    d.put("Component.custom.borderColor", c(p.ok));
  }

  /** Para el código que necesite un color del tema vigente (p. ej. indicadores de estado). */
  public static Color stateColor(String state) {
    boolean dark = UIManager.getLookAndFeel() instanceof FuturisticDarkLaf;
    Palette p = palette(dark);
    switch (state == null ? "" : state.toLowerCase()) {
      case "ok":
        return p.ok;
      case "warn":
        return p.warn;
      case "error":
        return p.error;
      default:
        return p.accent;
    }
  }
}
