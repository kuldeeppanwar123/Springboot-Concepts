package learn.springboot.calculator;

public class SumCalculator implements Calculator{
  @Override
  public int perform(int a, int b) {
    return a + b;
  }
}
