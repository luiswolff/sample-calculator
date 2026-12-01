package io.github.luiswolff.calc.commands;

import java.util.function.Consumer;

class HexadecimalCalculatorClient implements CalculatorClient {

  @Override
  public CommandPanel commandPanel(Consumer<String> display) {
    return CommandPanelBuilder.intCalculatorPanel(16, display).dimension(7)
        // Top Row
        .clear()
        .divide()
        .multiply().span(2,1)
        // Top upper middle row
        .d()
        .e()
        .f()
        .subtract().span(1, 2)
        // Bottom upper middle row
        .a()
        .b()
        .c()
        // Middle row
        .seven()
        .eight()
        .nine()
        .addition().span(1,2)
        // Top lower middle row
        .four()
        .five()
        .six()
        // Bottom lower middle row
        .one()
        .two()
        .three()
        .equals().span(1, 2)
        // Bottom row
        .zero().span(3,1)
        .build();
  }
}
