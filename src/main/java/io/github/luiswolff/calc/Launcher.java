package io.github.luiswolff.calc;

import io.github.luiswolff.calc.app.CalculatorFrame;
import io.github.luiswolff.calc.commands.CalculatorClientTypes;

public class Launcher {

  static void main() {
    CalculatorFrame app = new CalculatorFrame(CalculatorClientTypes.DECIMAL_CALCULATOR);
    app.setVisible(true);
  }
}
