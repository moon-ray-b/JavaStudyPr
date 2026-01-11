package section02;

public class Ex02_23 {
  public static void main(String[] args) {
    // 실수형 - 실수형 형 변환
    double num1 = 0.123456789;
    float num2 = (float) num1;

    System.out.println(num2); // 0.12345679

    // 어떤 경우에 Infinity 또는 0.0이 평가되는지 잘 기억할 것!
    double num3 = 1.0e100; // 1.0 * (10의 100승)
    System.out.println(num3); // 1.0E100
    float num4 = (float) num3;
    System.out.println(num4); // Infinity

    num3 = 1.0e-100;
    num4 = (float) num3;
    System.out.println(num4); // 0.0
  }
}
