package learn.springboot.Day_01_Decorator.Coffee;

// Component Interface: defines a common interface for Coffee and all decorators.
interface Coffee {
  public String description();
  public double cost();
}


// Concrete Component: Simple Coffee implementation.
class SimpleCoffee implements Coffee {
   @Override
  public String description() {
    return "Simple Coffee";
  }

  @Override
  public double cost() {
    return 100;
  }
}


// Abstract Decorator: CoffeeDecorator "is-a" Coffee and "has-a" Coffee.
abstract class CoffeeDecorator implements Coffee {
  protected Coffee coffee;

  public CoffeeDecorator(Coffee coffee) {
    this.coffee = coffee;
  }
}


// Concrete Decorator: Milk Addition.
class MilkDecorator extends CoffeeDecorator {
  public MilkDecorator(Coffee coffee) {
   super(coffee);
  }

  @Override
  public String description() {
    return coffee.description() + ", Milk";
  }

  @Override
  public double cost() {
    return coffee.cost() + 20;
  }
}


// Concrete Decorator: Sugar Addition.
class SugerDecorator extends CoffeeDecorator {
  public SugerDecorator(Coffee coffee) {
    super(coffee);
  }

  @Override
  public String description() {
    return coffee.description() + ", Sugar";
  }

  @Override
  public double cost() {
    return coffee.cost() + 10;
  }
}


public class Main {
  public static void main(String[] args) {
    Coffee coffee = new SimpleCoffee();
    coffee = new MilkDecorator(coffee);

    System.out.println("Description: " + coffee.description());
    System.out.println("Cost: " + coffee.cost());

    coffee = new SugerDecorator(coffee);
    System.out.println("Description: " + coffee.description());
    System.out.println("Cost: " + coffee.cost());
  }
}
