package section04;

public class Ex04_03 {
  public static void main(String[] args) {
    // 조건문
    // 3. 여럿 중 하나(if, else if, else)

    int age = 6;

    if (age > 19) {
      System.out.println("성인");
    } else if (age > 13) {
      System.out.println("청소년");
    } else if (age > 6) {
      System.out.println("어린이");
    } else {
      System.out.println("유아");
    }
  }
}
