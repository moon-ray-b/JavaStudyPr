package section14;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ex14_05 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    // 예외 처리를 하면 프로그램이 비정상적으로 종료되지 않도록 함
    try {
      System.out.println("점수를 입력하세요 : ");
      int score = scan.nextInt();

      if (score >= 60) {
        System.out.println("합격!");
      } else {
        System.out.println("불합격!");
      }
    } catch (InputMismatchException e) {
      System.out.println("숫자만 입력 가능합니다!");
    }

    scan.close();
    System.out.println("프로그램 종료!");
  }
}
