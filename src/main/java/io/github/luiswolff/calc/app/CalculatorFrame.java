package io.github.luiswolff.calc.app;

import io.github.luiswolff.calc.commands.CalculatorClientTypes;
import java.awt.BorderLayout;
import java.awt.Container;
import javax.swing.JFrame;

public class CalculatorFrame extends JFrame {

  public CalculatorFrame(CalculatorClientTypes calculatorClientTypes) {
    var calculatorClient = calculatorClientTypes.create();
    DisplayPane displayPane = new DisplayPane();
    NumberFieldPanel numberFieldPanel = new NumberFieldPanel(this);
    numberFieldPanel.changeCommandPanel(calculatorClient.commandPanel(displayPane::updateText));

    setJMenuBar(new CalculatorMenuBar(this, calculatorClientTypes));
    Container contentPane = getContentPane();
    contentPane.add(displayPane, BorderLayout.NORTH);
    contentPane.add(numberFieldPanel, BorderLayout.CENTER);

    setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    setResizable(false);
  }
}
