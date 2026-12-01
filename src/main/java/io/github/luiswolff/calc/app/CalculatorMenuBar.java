package io.github.luiswolff.calc.app;

import io.github.luiswolff.calc.commands.CalculatorClientTypes;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

class CalculatorMenuBar extends JMenuBar {

  CalculatorMenuBar(CalculatorFrame frame, CalculatorClientTypes current) {
    JMenu calculatorTypeMenu = new JMenu("Change Calculator Type");
    for (var clientType : CalculatorClientTypes.values()) {
      if (clientType == current) {
        continue;
      }
      JMenuItem calculatorTypeMenuItem = new JMenuItem(clientType.name());
      calculatorTypeMenuItem.addActionListener(_ -> disposeAndRestart(frame, clientType));
      calculatorTypeMenu.add(calculatorTypeMenuItem);
    }
    add(calculatorTypeMenu);
  }

  private static void disposeAndRestart(CalculatorFrame frame, CalculatorClientTypes clientType) {
    frame.dispose();
    SwingUtilities.invokeLater(() -> new CalculatorFrame(clientType).setVisible(true));
  }
}
