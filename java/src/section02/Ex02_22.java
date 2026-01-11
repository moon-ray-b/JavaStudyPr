package section02;

public class Ex02_22 {
  public static void main(String[] args) {
    // 정수형 - 정수형 형 변환
    int num1 = 10;
    byte num2 = (byte) num1;

    System.out.println(num2);

    int num3 = 128;
    byte num4 = (byte) num3;

    System.out.println(num4); // -128 오버플로우 발생 주의!
  }
}
