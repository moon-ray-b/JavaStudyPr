package section02;

public class Ex02_08 {
  public static void main(String[] args) {
    String name;
    name = "김사남"; // 값을 재사용, 유지보수성 높아짐

    System.out.println("제 이름은 " + name + "입니다.");
    System.out.println("제 이름은 " + name + "입니다.");
    System.out.println("제 이름은 " + name + "입니다.");
    System.out.println("제 이름은 " + name + "입니다.");
  }
  // System.out.println("제 이름은 " + name + "입니다."); // 오류! 변수는 사용범위(scope)을 가짐
}
