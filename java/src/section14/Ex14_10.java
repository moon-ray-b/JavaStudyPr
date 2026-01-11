package section14;

import java.util.Scanner;

public class Ex14_10 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    System.out.print("1~10 사이의 숫자를 입력하세요: ");
    int val = scan.nextInt();

    try {
      if (val < 1 || val > 10) {
        // throw new 키워드로 예외 객체 생성
        // 코드 작성자가 의도적으로 예외를 발생 시킬 수 있음
        // 유효성 검사에 효과적(로그인, 회원가입, 나이 등)
        throw new Exception("숫자의 허용 범위가 아닙니다.");
      }
      System.out.println("입력한 숫자는 " + val);
    } catch (Exception e) {
      System.out.println(e.getMessage());
    } finally {
      scan.close();
      System.out.println("프로그램 종료!");
    }
  }
}
