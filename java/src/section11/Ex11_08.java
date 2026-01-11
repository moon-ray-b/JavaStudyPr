package section11;

class Bike {
  String riderName;
  int wheel = 2;

  Bike(String riderName) {
    this.riderName = riderName;
  }

  void info() {
    System.out.println(riderName + "의 자전거는 " + wheel + "발 자전거입니다.");
  }

  void ride() {
    System.out.println("씽씽");
  }
}

class FourWheelBike extends Bike {
  FourWheelBike(String riderName) {
    super(riderName);
  }

  @Override
  void info() {
    super.info();
    System.out.println("오버라이딩된 info()");
  }

  void addWheel() {
    if (wheel == 2) {
      wheel = 4;
      System.out.println(riderName + "의 자전거에 보조 바퀴를 부착하였습니다.");
    } else {
      System.out.println(riderName + "의 자전거에 이미 보조 바퀴가 부착되어 있습니다.");
    }
  }
}

public class Ex11_08 {
  public static void main(String[] args) {
    Bike bike = new FourWheelBike("윤기");
    bike.info();
    bike.ride();
    // bike.addWheel(); // 부모 클래스에는 없는 메서드라서 부모 타입으로는 호출 불가!

    FourWheelBike fourWheelBike = (FourWheelBike) bike;
    fourWheelBike.addWheel();
    fourWheelBike.info();
    fourWheelBike.ride();
  }
}
