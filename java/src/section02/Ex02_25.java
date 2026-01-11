package section02;

public class Ex02_25 {
  public static void main(String[] args) {
    // int num1 = 1L; // 1 literal 값은 long 타입이라 자동 형변환 불가
    int num1 = (int) 1L; // 강제 형변환 적용
    System.out.println(num1);

    int num2 = 1; // 1 literal 값은 int(자바에서 정수는 int가 기본값)
    double num3 = num2; // 자동 형변환
    System.out.println(num3); // 1.0

    long num4 = (long) num3; // 강제 형변환
    System.out.println(num4); // 1
  }
}
