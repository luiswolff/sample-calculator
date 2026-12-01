package io.github.luiswolff.calc;

import io.github.luiswolff.calc.commands.CalculatorClientTypes;
import org.junit.jupiter.api.Test;

public class OctalCalculatorTest extends AbstractCalculatorTest {

  OctalCalculatorTest() {
    super(CalculatorClientTypes.OCTAL_CALCULATOR);
  }

  @Test
  void testAddition() {
    clickOnComponent(ExpectedUiComponents.BUTTON_SEVEN);
    expectDisplayShowsText("7");
    clickOnComponent(ExpectedUiComponents.BUTTON_PLUS);
    expectDisplayShowsText("7");
    clickOnComponent(ExpectedUiComponents.BUTTON_SIX);
    expectDisplayShowsText("6");
    clickOnComponent(ExpectedUiComponents.BUTTON_EQUALS);
    expectDisplayShowsText("15");
  }

  @Test
  void testSubtraction() {
    clickOnComponent(ExpectedUiComponents.BUTTON_ONE);
    expectDisplayShowsText("1");
    clickOnComponent(ExpectedUiComponents.BUTTON_ZERO);
    expectDisplayShowsText("10");
    clickOnComponent(ExpectedUiComponents.BUTTON_MINUS);
    expectDisplayShowsText("10");
    clickOnComponent(ExpectedUiComponents.BUTTON_THREE);
    expectDisplayShowsText("3");
    clickOnComponent(ExpectedUiComponents.BUTTON_EQUALS);
    expectDisplayShowsText("5");
  }

  @Test
  void testMultiplication() {
    clickOnComponent(ExpectedUiComponents.BUTTON_FIVE);
    expectDisplayShowsText("5");
    clickOnComponent(ExpectedUiComponents.BUTTON_MULTIPLY);
    expectDisplayShowsText("5");
    clickOnComponent(ExpectedUiComponents.BUTTON_TWO);
    expectDisplayShowsText("2");
    clickOnComponent(ExpectedUiComponents.BUTTON_EQUALS);
    expectDisplayShowsText("12");
  }

  @Test
  void testDivision() {
    clickOnComponent(ExpectedUiComponents.BUTTON_SEVEN);
    expectDisplayShowsText("7");
    clickOnComponent(ExpectedUiComponents.BUTTON_FOUR);
    expectDisplayShowsText("74");
    clickOnComponent(ExpectedUiComponents.BUTTON_DEVIATE);
    expectDisplayShowsText("74");
    clickOnComponent(ExpectedUiComponents.BUTTON_SIX);
    expectDisplayShowsText("6");
    clickOnComponent(ExpectedUiComponents.BUTTON_EQUALS);
    expectDisplayShowsText("12");
  }

  @Test
  void testClear() {
    clickOnComponent(ExpectedUiComponents.BUTTON_ONE);
    expectDisplayShowsText("1");
    clickOnComponent(ExpectedUiComponents.BUTTON_TWO);
    expectDisplayShowsText("12");
    clickOnComponent(ExpectedUiComponents.BUTTON_CLEAR);
    expectDisplayShowsText("0");
  }

  @Test
  void testChainCalculation() {
    clickOnComponent(ExpectedUiComponents.BUTTON_ONE);
    expectDisplayShowsText("1");
    clickOnComponent(ExpectedUiComponents.BUTTON_ZERO);
    expectDisplayShowsText("10");
    clickOnComponent(ExpectedUiComponents.BUTTON_PLUS);
    expectDisplayShowsText("10");
    clickOnComponent(ExpectedUiComponents.BUTTON_TWO);
    expectDisplayShowsText("2");
    clickOnComponent(ExpectedUiComponents.BUTTON_MINUS);
    expectDisplayShowsText("12");
    clickOnComponent(ExpectedUiComponents.BUTTON_THREE);
    expectDisplayShowsText("3");
    clickOnComponent(ExpectedUiComponents.BUTTON_EQUALS);
    expectDisplayShowsText("7");
  }

  @Test
  void testConsecutiveCalculations() {
    testAddition();
    testSubtraction();
    testMultiplication();
    testDivision();
    testAddition();
  }
}
