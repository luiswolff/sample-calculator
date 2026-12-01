package io.github.luiswolff.calc.commands;

import java.util.function.Consumer;

class DecimalCalculatorClient implements CalculatorClient {

  @Override
  public CommandPanel commandPanel(Consumer<String> display) {
    return CommandPanelBuilder.decimalCalculatorPanel(display).dimension(5)
        // Top Row
        .clear()
        .divide()
        .multiply()
        .subtract()
        // Upper middle row
        .seven()
        .eight()
        .nine()
        .addition().span(1, 2)
        // Center middle row
        .four()
        .five()
        .six()
        // Under middle row
        .one()
        .two()
        .three()
        .equals().span(1, 2)
        // Bottom row
        .zero().span(2, 1)
        .decimalPoint()
        .build();
  }
}
