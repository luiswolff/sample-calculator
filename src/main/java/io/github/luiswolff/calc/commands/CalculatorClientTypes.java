package io.github.luiswolff.calc.commands;

import java.util.function.Supplier;

public enum CalculatorClientTypes {
  DECIMAL_CALCULATOR(DecimalCalculatorClient::new),
  OCTAL_CALCULATOR(OctalCalculatorClient::new),
  HEXADECIMAL_CALCULATOR(HexadecimalCalculatorClient::new),
  ;
  private final Supplier<CalculatorClient> calculatorClientSupplier;

  CalculatorClientTypes(Supplier<CalculatorClient> calculatorClientSupplier) {
    this.calculatorClientSupplier = calculatorClientSupplier;
  }

  public CalculatorClient create() {
    return calculatorClientSupplier.get();
  }
}
