package section14.practice;

import java.util.Scanner;

public class Practice14_02 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    int count = 0;
    int data = 0;
    int sum = 0;

    // 임의로 예외 일으키기(371쪽 참조)
    while (count < 5) {
      try {
        System.out.print("숫자를 입력하세요: ");
        data = scan.nextInt();

        if (data < 0) {
          throw new Exception();
        }

        sum += data;
        count++;
      } catch (Exception e) {
        System.out.println("음수를 입력할 수 없습니다!");
      }
    }
    System.out.println("숫자 합: " + sum);

    scan.close();
  }
}
