package learn.springboot.calculator;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;

public class LoggingHandler implements InvocationHandler {
  private final Object target;

  public LoggingHandler(Object target) {
    this.target = target;
  }

  @Override
  public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
    System.out.println("Method " + method.getName() + " is called with arguments: " + Arrays.toString(args));
    Object result = method.invoke(target, args);
    System.out.println("Method " + method.getName() + " returned: " + result);
    return result;
  }
}
