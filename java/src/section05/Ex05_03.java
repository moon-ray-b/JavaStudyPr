package section05;

public class Ex05_03 {
  public static void main(String[] args) {
    int sum = 0;

    // 1 ~ 10까지 누적 합계 구하기
    for (int i = 1; i <= 10; i++) {
      // System.out.println(i);
      // sum = sum + i;
      sum += i;
    }

    System.out.println(sum); // 55
  }
}
