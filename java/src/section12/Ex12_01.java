package section12;

// 추상 클래스
// - 추상 메서드: 구현부가 없는 메서드
// - 추상 메서드가 1개라도 있으면 반드시 추상 클래스로 정의
// - 상속하는 쪽에서 추상 메서드는 반드시 오버라이딩해야 함
// - 사용목적: 공통적인 필드, 메서드명 사용 강제 -> 표준화
abstract class Animal {
  abstract void cry();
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
    animal.cry();
  }
}

public class Ex12_01 {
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
