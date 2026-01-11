package section15;

class Car {
  private String carName;
  private String company;

  public Car(String carName, String company) {
    this.carName = carName;
    this.company = company;
  }

  // Object 클래스의 toString() 메서드를 오버라이딩하면 객체를 설명하는 메서드 변경 가능
  @Override
  public String toString() {
    return this.carName + "는 " + this.company + "에서 만들었습니다.";
  }
}

public class CarMainClass {
  public static void main(String[] args) {
    Car car = new Car("소나타", "현대");
    System.out.println(car);
  }
}
