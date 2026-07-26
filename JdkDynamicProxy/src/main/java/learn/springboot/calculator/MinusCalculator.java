package learn.springboot.calculator;

public class MinusCalculator implements Calculator{
  @Override
  public int perform(int a, int b) {
    return a - b;
  }
}
