package learn.springboot.calculator;

import java.lang.reflect.Proxy;

public class Main {
  public static void main(String[] args) {
    Calculator sumCalculator = new SumCalculator();
    Calculator minusCalculator = new MinusCalculator();

    Calculator proxy = (Calculator) Proxy.newProxyInstance(
        Calculator.class.getClassLoader(),
        new Class[]{Calculator.class},
        new LoggingHandler(sumCalculator)
    );

    proxy.perform(5, 3);
  }
}
