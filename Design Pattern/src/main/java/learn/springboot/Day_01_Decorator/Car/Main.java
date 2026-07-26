package learn.springboot.Day_01_Decorator.Car;

// Component Interface: defines a common interface for Car and all decorators.
interface Car {
  String features();
  int price();
}


// Concrete Component: Basic Car implementation.
class BasicCar implements Car {

  @Override
  public String features() {
    return "Basic Car";
  }

  @Override
  public int price() {
    return 10000;
  }
}


// Abstract Decorator: CarDecorator "is-a" Car and "has-a" Car.
abstract class CarDecorator implements Car {
  protected Car car;

  public CarDecorator (Car car){
    this.car = car;
  }
}


// Concrete Decorator: Sunroof Addition.
class SunroofDecorator extends CarDecorator {
  public SunroofDecorator (Car car){
    super(car);
  }

  @Override
  public String features() {
    return car.features() + " with Sunroof";
  }

  @Override
  public int price() {
    return car.price() + 2000;
  }
}


// Concrete Decorator: Music System Addition.
class MusicSystemDecorator extends CarDecorator {
  public MusicSystemDecorator (Car car){
    super(car);
  }

  @Override
  public String features() {
    return car.features() + " with Music System";
  }

  @Override
  public int price() {
    return car.price() + 1500;
  }
}


// Concrete Decorator: GPS Addition.
class GPSDecorator extends CarDecorator {
  public GPSDecorator (Car car){
    super(car);
  }

  @Override
  public String features() {
    return car.features() + " with GPS";
  }

  @Override
  public int price() {
    return car.price() + 1000;
  }
}

// Concrete Decorator: SportsPackage Addition.
class SportsPackageDecorator extends CarDecorator {

  public SportsPackageDecorator (Car car){
    super(car);
  }

  @Override
  public String features() {
    return car.features() + " with Sports Package";
  }

  @Override
  public int price() {
    return car.price() + 3000;
  }
}


public class Main {
  public static void main(String[] args) {
    Car car = new BasicCar();
    car = new SunroofDecorator(car);
    car = new MusicSystemDecorator(car);
    car = new GPSDecorator(car);
    car = new SportsPackageDecorator(car);

    System.out.println("Car Features: " + car.features());
    System.out.println("Car Price: $" + car.price());
  }
}
