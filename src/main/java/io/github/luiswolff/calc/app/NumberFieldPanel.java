package io.github.luiswolff.calc.app;

import io.github.luiswolff.calc.commands.CalculationCommand;
import io.github.luiswolff.calc.commands.CommandPanel;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JPanel;

class NumberFieldPanel extends JPanel {

  private final CalculatorFrame calculatorFrame;
  private final GridBagConstraints gbc = new GridBagConstraints();

  NumberFieldPanel(CalculatorFrame calculatorFrame) {
    this.calculatorFrame = calculatorFrame;
    GridBagLayout layout = new GridBagLayout();

    layout.setConstraints(this, gbc);
    setLayout(layout);
  }

  void changeCommandPanel(CommandPanel commandPanel) {
    calculatorFrame.setSize(commandPanel.getColumns() * 47, commandPanel.getRows() * 37 + 20);

    for (var panelCell : commandPanel.getCommandPanelCells()) {
      gbc.gridx = panelCell.gridx();
      gbc.gridy = panelCell.gridy();
      gbc.fill = GridBagConstraints.BOTH;
      gbc.anchor = GridBagConstraints.EAST;
      gbc.gridheight = panelCell.height();
      gbc.gridwidth = panelCell.width();

      add(new CommandButton(panelCell.command()), gbc);
    }
  }

  private static class CommandButton extends JButton {

    CommandButton(CalculationCommand action) {
      super(new AbstractAction(action.appearance()) {
        @Override
        public void actionPerformed(ActionEvent e) {
          action.execute();
        }
      });
      setName("button-" + getText());
    }
  }
}
