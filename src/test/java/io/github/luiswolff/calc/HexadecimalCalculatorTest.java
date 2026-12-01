package io.github.luiswolff.calc;

import io.github.luiswolff.calc.commands.CalculatorClientTypes;
import org.junit.jupiter.api.Test;

public class HexadecimalCalculatorTest extends AbstractCalculatorTest {

  HexadecimalCalculatorTest() {
    super(CalculatorClientTypes.HEXADECIMAL_CALCULATOR);
  }

  @Test
  void testAddition() {
    clickOnComponent(ExpectedUiComponents.BUTTON_F);
    expectDisplayShowsText("f");
    clickOnComponent(ExpectedUiComponents.BUTTON_PLUS);
    expectDisplayShowsText("f");
    clickOnComponent(ExpectedUiComponents.BUTTON_A);
    expectDisplayShowsText("a");
    clickOnComponent(ExpectedUiComponents.BUTTON_EQUALS);
    expectDisplayShowsText("19");
  }

  @Test
  void testSubtraction() {
    clickOnComponent(ExpectedUiComponents.BUTTON_D);
    expectDisplayShowsText("d");
    clickOnComponent(ExpectedUiComponents.BUTTON_ZERO);
    expectDisplayShowsText("d0");
    clickOnComponent(ExpectedUiComponents.BUTTON_MINUS);
    expectDisplayShowsText("d0");
    clickOnComponent(ExpectedUiComponents.BUTTON_B);
    expectDisplayShowsText("b");
    clickOnComponent(ExpectedUiComponents.BUTTON_EQUALS);
    expectDisplayShowsText("c5");
  }

  @Test
  void testMultiplication() {
    clickOnComponent(ExpectedUiComponents.BUTTON_C);
    expectDisplayShowsText("c");
    clickOnComponent(ExpectedUiComponents.BUTTON_MULTIPLY);
    expectDisplayShowsText("c");
    clickOnComponent(ExpectedUiComponents.BUTTON_E);
    expectDisplayShowsText("e");
    clickOnComponent(ExpectedUiComponents.BUTTON_EQUALS);
    expectDisplayShowsText("a8");
  }

  @Test
  void testDivision() {
    clickOnComponent(ExpectedUiComponents.BUTTON_F);
    expectDisplayShowsText("f");
    clickOnComponent(ExpectedUiComponents.BUTTON_ZERO);
    expectDisplayShowsText("f0");
    clickOnComponent(ExpectedUiComponents.BUTTON_DEVIATE);
    expectDisplayShowsText("f0");
    clickOnComponent(ExpectedUiComponents.BUTTON_A);
    expectDisplayShowsText("a");
    clickOnComponent(ExpectedUiComponents.BUTTON_EQUALS);
    expectDisplayShowsText("18");
  }
}
