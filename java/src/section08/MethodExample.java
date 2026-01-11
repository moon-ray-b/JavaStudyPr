package section08;

public class MethodExample {
  public static void main(String[] args) {
    // System.out.println(MethodExample.method1()); // 값이 없기 때문에 출력 불가!
    MethodExample.method1();
    MethodExample.method2("반환값 X, 인수 O"); // 인수(argument) == 메서드 호출 시 매개변수에 전달하는 값
    System.out.println(MethodExample.method3());
    System.out.println(method4("반환값 O, 인수 O"));
  }

  // 1. 반환값 X, 인수 X
  static void method1() {
    System.out.println("반환값 X, 인수 X");
  }

  // 2. 반환값 X, 인수 O
  static void method2(String param) { // parameter == 매개 변수(인자)
    System.out.println(param);
  }

  // 3. 반환값 O, 인수 X
  static String method3() {
    return "반환값 O, 인수 X";
  }

  // 4. 반환값 O, 인수 O
  static String method4(String param) {
    return param;
  }
}
