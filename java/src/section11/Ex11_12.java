package section11;

class Computer {
  void powerOn() {
    System.out.println("삑~ 컴퓨터가 켜졌습니다.");
  }

  void powerOff() {
    System.out.println("컴퓨터가 종료됩니다.");
  }
}

class Samsong extends Computer {
  @Override
  void powerOn() {
    super.powerOn();
    System.out.println("💫"); // 이모지 단축키: win + .
  }
}

class LZ extends Computer {
  @Override
  void powerOn() {
    super.powerOn();
    System.out.println("사랑해요 LZ"); // 이모지 단축키: win + .
  }
}

class ComputerRoom {
  // Samsong computer1;
  // Samsong computer2;
  Computer computer1;
  Computer computer2;

  void allPowerOn() {
    computer1.powerOn();
    computer2.powerOn();
  }

  void allPowerOff() {
    computer1.powerOff();
    computer2.powerOff();
  }
}

public class Ex11_12 {
  public static void main(String[] args) {
    ComputerRoom computerRoom = new ComputerRoom();
    // computerRoom.computer1 = new Samsong();
    // computerRoom.computer2 = new Samsong();
    // 1. 객체 생성시 자동 형변환
    computerRoom.computer1 = new Samsong();
    computerRoom.computer2 = new LZ();

    // 2. 오버라이딩된 메서드 호출
    computerRoom.allPowerOn();
    computerRoom.allPowerOff();

    // 다형성
    // - 하나의 타입으로 다양한 객체 사용, 다양한 결과
    // - 조건문(if, else, else if) 사용하지 않고 다양한 결과 얻을 수 있음!

  }
}
