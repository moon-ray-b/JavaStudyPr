package section14;

import java.util.Scanner;

// 사용자 정의 예외 클래스
// Exception 클래스 상속하여 정의
class InputErrorExecption extends Exception {
  private String message;

  InputErrorExecption(String message) {
    this.message = message;
  }

  @Override
  public String getMessage() {
    return this.message + " 입력이 잘못되었습니다.";
  }
}

public class Ex14_12 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    try {
      System.out.print("당신의 나이를 입력하세요 >> ");
      int age = scan.nextInt();

      if (age < 0 || age > 200) {
        throw new InputErrorExecption("당신의 나이");
      }

      if (age > 19) {
        System.out.println("성인");
      } else if (age > 13) {
        System.out.println("청소년");
      } else {
        System.out.println("아동");
      }
    } catch (Exception e) {
      System.out.println(e.getMessage());
    } finally {
      scan.close();
    }
  }
}
