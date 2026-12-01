package io.github.luiswolff.calc.commands;

import java.util.function.Consumer;

public interface CalculatorClient {

  CommandPanel commandPanel(Consumer<String> display);

}
