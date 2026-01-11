package section08;

class Bus {
  void take(int money) {
    if (money < 1500) {
      System.out.println("승차 거부!");
      return; // 메서드 실행 중지!
    }
    money -= 1500;
    System.out.println(money + "원 남았음!");
  }

  void takeMany(int money) {
    while (true) {
      if (money < 1500) {
        System.out.println("승차 거부!");
        // break;
        return; // 메서드 안에서 동작하는 while도 멈추게 함!
      }
      money -= 1500;
      System.out.println(money + "원 남았음!");
    }
  }
}

public class Ex08_19 {
  public static void main(String[] args) {
    Bus bus = new Bus();
    // bus.take(1000);
    bus.takeMany(10000);
  }
}
