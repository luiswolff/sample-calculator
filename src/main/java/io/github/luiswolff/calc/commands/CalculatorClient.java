package io.github.luiswolff.calc.commands;

import java.util.function.Consumer;

public class CalculatorClient {

  public static CalculatorTypes CALCULATOR_TYPE = CalculatorTypes.SIMPLE_CALCULATOR;

  private final Consumer<String> display;
  private CommandPanel commandPanel;

  public CalculatorClient(Consumer<String> display) {
    this.display = display;
    CALCULATOR_TYPE.commandsAction.accept(this);
  }

  private void simpleCalculatorCommands() {
    commandPanel = CommandPanelBuilder.decimalCalculatorPanel(display).dimension(5)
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

  private void octalCalculatorCommands() {
    commandPanel = CommandPanelBuilder.intCalculatorPanel(8, display).dimension(5)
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

  private void hexadecimalCalculatorCommands() {
    commandPanel = CommandPanelBuilder.intCalculatorPanel(16, display).dimension(7)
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

  public CommandPanel getCommandPanel() {
    return commandPanel;
  }

  public enum CalculatorTypes {
    SIMPLE_CALCULATOR(CalculatorClient::simpleCalculatorCommands),
    OCTAL_CALCULATOR(CalculatorClient::octalCalculatorCommands),
    HEXADECIMAL_CALCULATOR(CalculatorClient::hexadecimalCalculatorCommands),
    ;

    private final Consumer<CalculatorClient> commandsAction;

    CalculatorTypes(Consumer<CalculatorClient> commandsAction) {
      this.commandsAction = commandsAction;
    }
  }
}
