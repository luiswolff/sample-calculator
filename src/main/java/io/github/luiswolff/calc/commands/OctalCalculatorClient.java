package io.github.luiswolff.calc.commands;

import java.util.function.Consumer;

class OctalCalculatorClient implements CalculatorClient {

  @Override
  public CommandPanel commandPanel(Consumer<String> display) {
    return CommandPanelBuilder.intCalculatorPanel(8, display).dimension(5)
        .clear()
        .divide()
        .multiply()
        .subtract()
        // Top Row
        .seven().span(3,1)
        .addition().span(1,2)
        // Upper middle row
        .four()
        .five()
        .six()
        // Under middle row
        .one()
        .two()
        .three()
        .equals().span(1, 2)
        // Bottom row
        .zero().span(3, 1)
        .build();
  }
}
