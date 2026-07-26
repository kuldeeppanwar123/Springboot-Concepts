package learn.springboot.person;

import java.lang.reflect.Proxy;

public class Main {
  public static void main(String[] args) {
    Man john = new Man("John", "New York", "USA");
    ClassLoader classLoader = john.getClass().getClassLoader();
    Class[]interfaces = john.getClass().getInterfaces();
    Person proxyInstance = (Person) Proxy.newProxyInstance(classLoader, interfaces, new PersonInvocationHandler(john));
    proxyInstance.introduce(john.getName());
//    proxyInstance.location(john.getCity(), john.getCountry());
  }
}