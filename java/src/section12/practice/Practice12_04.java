package section12.practice;

abstract class Bike {
  int wheel;

  Bike(int wheel) {
    this.wheel = wheel;
  }

  void info() {
    System.out.println("이 자전거는 " + wheel + "발 자전거입니다.");
  }

  abstract int getWheel();
}

class ChildBike extends Bike {
  ChildBike(int wheel) {
    super(wheel);
  }

  @Override
  int getWheel() {
    return wheel;
  }
}

public class Practice12_04 {

}
