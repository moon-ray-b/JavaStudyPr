package section05;

public class Ex05_12 {
  public static void main(String[] args) {
    // break, continue 키워드 아래에 있는 코드는 실행하지 않음!
    // continue는 반복은 계속 유지!
    // break는 반복도 종료!
    int sum = 0;

    for (int i = 1; i <= 100; i++) {

      // 홀수의 누적합계 구하기
      if (i % 2 == 0) {
        continue;
        // break;
      }
      sum += i;
      // System.out.println(i);
    }
    System.out.println(sum);
  }
}
