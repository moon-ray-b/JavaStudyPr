package section04;

public class Ex04_01 {
  public static void main(String[] var0) {
    // 제어문
    // 조건문(분기문)
    // 1. 실행 (할지 말지) 여부
    // 2. 둘 중 하나
    // 3. 여럿 중 하나
    
    // 1. 실행 (할지 말지) 여부(if)
    System.out.println("집에서 출발");

    boolean isRaining = true;

    if (isRaining) {
      System.out.println("우산 챙기기");
    }

    System.out.println("학원에 도착");
  }
}