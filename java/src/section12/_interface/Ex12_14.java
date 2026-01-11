package section12._interface;

// 인터페이스
// - 구성 요소: 추상 메서드(public abstract), 상수
// - 접근 제한자: public
// - 상수(변하지 않는 수)는 public static final이고, 대문자 스네이크 케이스로 작명
// - public abstract, public static final 생략 가능
interface Phone {
  int MAX_BATTERY_CAPACITY = 100;

  void powerOn();

  void powerOff();

  boolean isOn();

  void watchUtube();

  void charge();
}

class Person {
  Phone p;

  Person(Phone p) {
    this.p = p;
  }

  void turnOnPhone() {
    p.powerOn();
  }

  void turnOffPhone() {
    p.powerOff();
  }

  void watchUtube() {
    if (p.isOn()) {
      p.watchUtube();
    } else {
      System.out.println("폰이 꺼져 있기 때문에 U튜브 시청 불가!");
    }
  }

  void chargePhone() {
    p.charge();
  }
}

public class Ex12_14 {
  public static void main(String[] args) {
    // 인터페이스 타입 사용 가능
    // 다형성 가능
    // Phone applePhone = new ApplePhone();
    // applePhone.powerOn();

    StarPhone sp1 = new StarPhone(); // StarPhone, Phone 두가지 타입 가짐
    Person kim1 = new Person(sp1);

    Person kim2 = new Person(new StarPhone());

    kim1.turnOnPhone();
    kim1.watchUtube();

    // kim2.turnOnPhone();

    Person james = new Person(new ApplePhone()); // // ApplePhone, Phone 두가지 타입 가짐
    james.turnOnPhone();
    james.watchUtube();
    james.watchUtube();
    james.watchUtube();
    james.watchUtube();
    james.watchUtube();
    james.chargePhone();
    james.chargePhone();
    james.chargePhone();
    james.chargePhone();
    james.chargePhone();
    james.turnOnPhone();
    james.watchUtube();
  }
}
