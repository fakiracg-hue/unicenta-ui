//    uniCenta oPOS  - Touch Friendly Point Of Sale
//    Herramienta de desarrollo: pinta una muestra de componentes con el tema futurista en un PNG.
package com.unicenta.pos.util;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;

/** Uso: ThemePreview dark|light salida.png */
public final class ThemePreview {

  private ThemePreview() {
  }

  public static void main(String[] args) throws Exception {
    boolean dark = args.length == 0 || !"light".equals(args[0]);
    UIManager.setLookAndFeel(dark ? new FuturisticDarkLaf() : new FuturisticLightLaf());
    File out = new File(args.length > 1 ? args[1] : "preview.png");
    javax.swing.SwingUtilities.invokeAndWait(() -> {
      try {
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        top.add(new JLabel("Ticket 1042"));
        JTextField field = new JTextField("Café americano", 16);
        top.add(field);
        top.add(new JComboBox<>(new String[]{"Efectivo", "Tarjeta", "Cheque"}));
        top.add(new JCheckBox("Imprimir", true));
        root.add(top, BorderLayout.NORTH);

        String[] cols = {"Artículo", "Cant.", "Precio", "Total"};
        Object[][] rows = {{"Café americano", "2", "1.50", "3.00"}, {"Croissant", "1", "2.20", "2.20"},
          {"Agua 500 ml", "3", "0.80", "2.40"}, {"Sándwich mixto", "1", "4.90", "4.90"}};
        JTable table = new JTable(rows, cols);
        table.setRowSelectionInterval(1, 1);
        root.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel keys = new JPanel(new GridLayout(2, 4, 8, 8));
        for (String k : new String[]{"7", "8", "9", "Borrar", "4", "5", "6", "Cobrar"}) {
          JButton b = new JButton(k);
          if ("Cobrar".equals(k)) {
            b.putClientProperty("JButton.buttonType", "default");
            ((JButton) b).setDefaultCapable(true);
            root.putClientProperty("cobrar", b);
          }
          b.setPreferredSize(new Dimension(90, 56));
          keys.add(b);
        }
        root.add(keys, BorderLayout.SOUTH);
        javax.swing.JFrame frame = new javax.swing.JFrame();
        frame.getRootPane().setDefaultButton((JButton) root.getClientProperty("cobrar"));
        frame.setContentPane(root);
        frame.pack();
        frame.setSize(Math.max(frame.getWidth(), 720), Math.max(frame.getHeight(), 420));
        frame.getContentPane().doLayout();
        root.setSize(frame.getSize());
        root.doLayout();
        BufferedImage img = new BufferedImage(root.getWidth(), root.getHeight(), BufferedImage.TYPE_INT_RGB);
        java.awt.Graphics2D g = img.createGraphics();
        root.printAll(g);
        g.dispose();
        ImageIO.write(img, "png", out);
      } catch (Exception e) {
        throw new RuntimeException(e);
      }
    });
    System.out.println("Escrito " + out.getAbsolutePath());
  }
}
