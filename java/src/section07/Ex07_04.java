package section07;

public class Ex07_04 {
  public static void main(String[] args) {
    Car car1 = new Car(); // 클래스는 기본적으로 객체를 생성하는 기능을 가짐
    System.out.println(car1); // section07.Car@372f7a8d
    car1.wheel = 2;
    System.out.println(car1.wheel);

    Car car2 = new Car();
    System.out.println(car2); // section07.Car@2f92e0f4
    System.out.println(car2.wheel);
  }
}
