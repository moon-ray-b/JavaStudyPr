package section02;

public class Ex02_24 {
  public static void main(String[] args) {
    // 실수형 - 정수형 형변환
    double pi = 3.14;
    int intPi = (int) pi;
    System.out.println(intPi); // 3

    // 정수형 - 실수형 형변환
    int num = 1;
    // double doubleNum = (double) num;
    double doubleNum = num;
    System.out.println(doubleNum); // 1.0
    
    float floatNum = num;
    System.out.println(floatNum); // 1.0
  }
}
