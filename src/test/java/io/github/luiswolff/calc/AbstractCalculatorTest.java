package io.github.luiswolff.calc;

import io.github.luiswolff.calc.commands.CalculatorClientTypes;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestInstance.Lifecycle;

@TestInstance(Lifecycle.PER_CLASS)
abstract class AbstractCalculatorTest {

  private final CalculatorClientTypes calculatorClientType;
  private CalculatorInstance calculatorInstance;
  private DummyUser dummyUser;

  public AbstractCalculatorTest(CalculatorClientTypes clientType) {
    calculatorClientType = clientType;
  }

  @BeforeEach
  void setUp() {
    calculatorInstance = new CalculatorInstance(calculatorClientType);
    dummyUser = new DummyUser();
  }

  @AfterEach
  void tearDown() {
    calculatorInstance.close();
  }

  protected void clickOnComponent(ExpectedUiComponents uiComponent) {
    dummyUser.clickAt(calculatorInstance.posOf(uiComponent));
  }

  protected void expectDisplayShowsText(String text) {
    Assertions.assertEquals(text, calculatorInstance.displayText());
  }

}
