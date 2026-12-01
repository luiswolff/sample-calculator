package io.github.luiswolff.calc.commands;

import io.github.luiswolff.calc.engine.Calculator;
import io.github.luiswolff.calc.engine.Digit;
import io.github.luiswolff.calc.engine.IntCalculator;
import io.github.luiswolff.calc.engine.Operation;
import io.github.luiswolff.calc.engine.SimpleCalculator;
import java.util.function.Consumer;

class CommandPanelBuilder {

  private final Calculator calculator;
  private final Consumer<String> display;

  private CommandPanel commandPanel;

  private CommandPanelBuilder(Calculator calculator, Consumer<String> display) {
    this.calculator = calculator;
    this.display = display;
    init();
  }

  private void init() {
    display.accept(calculator.getDisplay());
  }

  static DimensionBuilder decimalCalculatorPanel(Consumer<String> display) {
    return new CommandPanelBuilder(new SimpleCalculator(), display).new DimensionBuilder();
  }

  static DimensionBuilder intCalculatorPanel(int radix, Consumer<String> display) {
    return new CommandPanelBuilder(new IntCalculator(radix), display).new DimensionBuilder();
  }

  class DimensionBuilder {

    CellTypeBuilder dimension(int rows) {
      commandPanel = new CommandPanel(rows, 4);
      return new CellTypeBuilder(null);
    }

  }

  class CellTypeBuilder {
    protected CalculationCommand calculationCommand;

    CellTypeBuilder(CalculationCommand calculationCommand) {
      this.calculationCommand = calculationCommand;
    }

    CellSpanBuilder clear() {
      add();
      return new CellSpanBuilder(new ClearCommand(calculator, display));
    }

    CellSpanBuilder divide() {
      add();
      return new CellSpanBuilder(new OperationCommand(Operation.DIVIDING, calculator, display));
    }

    CellSpanBuilder multiply() {
      add();
      return new CellSpanBuilder(new OperationCommand(Operation.MULTIPLYING, calculator, display));
    }

    CellSpanBuilder subtract() {
      add();
      return new CellSpanBuilder(new OperationCommand(Operation.SUBTRACTING, calculator, display));
    }

    CellSpanBuilder addition() {
      add();
      return new CellSpanBuilder(new OperationCommand(Operation.ADDING, calculator, display));
    }

    CellSpanBuilder equals() {
      add();
      return new CellSpanBuilder(new EqualsCommand(calculator, display));
    }

    CellSpanBuilder f() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.F, calculator, display));
    }

    CellSpanBuilder e() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.E, calculator, display));
    }

    CellSpanBuilder d() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.D, calculator, display));
    }

    CellSpanBuilder c() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.C, calculator, display));
    }

    CellSpanBuilder b() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.B, calculator, display));
    }

    CellSpanBuilder a() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.A, calculator, display));
    }

    CellSpanBuilder nine() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.NINE, calculator, display));
    }

    CellSpanBuilder eight() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.EIGHT, calculator, display));
    }

    CellSpanBuilder seven() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.SEVEN, calculator, display));
    }

    CellSpanBuilder six() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.SIX, calculator, display));
    }

    CellSpanBuilder five() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.FIVE, calculator, display));
    }

    CellSpanBuilder four() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.FOUR, calculator, display));
    }

    CellSpanBuilder three() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.THREE, calculator, display));
    }

    CellSpanBuilder two() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.TWO, calculator, display));
    }

    CellSpanBuilder one() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.ONE, calculator, display));
    }

    CellSpanBuilder zero() {
      add();
      return new CellSpanBuilder(new NumberCommand(Digit.ZERO, calculator, display));
    }

    CellSpanBuilder decimalPoint() {
      add();
      return new CellSpanBuilder(new DecimalPointCommand(calculator, display));
    }

    CommandPanel build() {
      add();
      return commandPanel;
    }

    private void add() {
      if (calculationCommand != null) {
        commandPanel.add(calculationCommand);
      }
    }

  }

  class CellSpanBuilder extends CellTypeBuilder {

    CellTypeBuilder span(int wight, int height) {
      commandPanel.add(wight, height, calculationCommand);
      calculationCommand = null;
      return this;
    }

    private CellSpanBuilder(CalculationCommand calculationCommand) {
      super(calculationCommand);
    }
  }

}
