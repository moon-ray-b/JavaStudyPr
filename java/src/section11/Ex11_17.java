package section11;

class Animal {
  void cry() {
  }
}

class Pig extends Animal {
  @Override
  void cry() {
    System.out.println("꿀꿀");
  }
}

class Cow extends Animal {
  @Override
  void cry() {
    System.out.println("음머");
  }
}

class Tiger extends Animal {
  @Override
  void cry() {
    System.out.println("어흥");
  }
}

class Farm {
  void sound(Animal animal) {
    // if (animal instanceof Pig) {
    // System.out.println("꿀꿀");
    // }
    // if (animal instanceof Cow) {
    // System.out.println("음머");
    // }
    // if (animal instanceof Tiger) {
    // System.out.println("어흥");
    // }
    animal.cry();
  }
}

public class Ex11_17 {
  public static void main(String[] args) {
    Farm farm = new Farm();
    Pig pig = new Pig();
    Cow cow = new Cow();
    Tiger tiger = new Tiger();

    farm.sound(pig);
    farm.sound(cow);
    farm.sound(tiger);
  }
}
