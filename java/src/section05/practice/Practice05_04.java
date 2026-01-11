package section05.practice;

public class Practice05_04 {
  public static void main(String[] args) {
    // 두 개의 주사위, 같은 값 -> 반복 횟수, 주사위 눈 번호 출력
    int count = 0;

    while (true) {
      count++;
      int dice1 = (int) (Math.random() * 6) + 1;
      int dice2 = (int) (Math.random() * 6) + 1;

      if (dice1 == dice2) {
        System.out.println("반복 횟수: " + count);
        System.out.println("주사위 눈: " + dice1);
        break;
      }
    }

  }
}
