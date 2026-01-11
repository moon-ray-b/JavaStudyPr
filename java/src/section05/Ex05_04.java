package section05;

public class Ex05_04 {
  public static void main(String[] args) {
    int sum = 0;

    // 1 ~ 100까지
    for (int i = 1; i <= 100; i++) {

      // 짝수의 누적합계 구하기
      if (i % 2 == 0) {
        sum += i;
        // System.out.println(i);
      }
    }
    System.out.println(sum);
  }
}
