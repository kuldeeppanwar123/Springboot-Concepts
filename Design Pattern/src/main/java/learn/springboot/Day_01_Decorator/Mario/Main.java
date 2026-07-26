package learn.springboot.Day_01_Decorator.Mario;

// Component Interface: defines a common interface for Mario and all power-up decorators.
interface Character {
  String getAbilities();
}


// Concrete Component: Basic Mario character with no power-ups.
class Mario implements Character {
  public String getAbilities() {
    return "Mario";
  }
}


// Abstract Decorator: CharacterDecorator "is-a" Character and "has-a" Character.
abstract class CharacterDecorator implements Character {
  protected Character character;

  public CharacterDecorator (Character character) {
    this.character = character;
  }
}

// Concrete Decorator: Height-Increasing Power-Up.
class HeightUp extends CharacterDecorator {
  public HeightUp(Character character) {
    super(character);
  }

  @Override
  public String getAbilities() {
    return character.getAbilities() + " with Height Up";
  }
}


// Concrete Decorator: Gun Power-Up.
class GunPower extends CharacterDecorator {
  public GunPower(Character character) {
    super(character);
  }

  @Override
  public String getAbilities() {
    return character.getAbilities() + " with Gun Power";
  }
}


// Concrete Decorator: Star Power-Up.
class StarPower extends CharacterDecorator {
  public StarPower(Character character) {
    super(character);
  }

  @Override
  public String getAbilities() {
    return character.getAbilities() + " with Star Power";
  }
}


public class Main {
  public static void main(String[] args) {
    Character mario = new Mario();
    mario = new HeightUp(mario);
    mario = new GunPower(mario);
    mario = new StarPower(mario);
    System.out.println(mario.getAbilities());
  }
}
