package section05;

import java.util.Scanner;

public class Ex05_14 {
  public static void main(String[] args) {

    int num = (int) (Math.random() * 10) + 1;
    boolean isMatched = false;
    // System.out.println(num);

    Scanner scan = new Scanner(System.in);

    for (int i = 0; i < 5; i++) {
      System.out.println("찾는 숫자를 입력 >> ");
      int guess = scan.nextInt();

      if (num == guess) {
        System.out.println("맞췄습니다!");
        isMatched = true;
        break; // 맞췄을 때 반복 중단
      } else if (guess > num) {
        System.out.println("맞춰야할 숫자가 더 작습니다.");
      } else {
        System.out.println("맞춰야할 숫자가 더 큽니다.");
      }
    }

    if (!isMatched) {
      System.out.println("정답을 맞추지 못했습니다.");
    }

    scan.close();
  }
}
