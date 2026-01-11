package section05.practice;

public class Practice05_03 {
  public static void main(String[] args) {
    // 1부터 100까지의 정수 중에서 짝수의 합
    int sum = 0;

    for (int i = 1; i <= 100; i++) {
      if (i % 2 == 0) {
        sum += i;
      }
    }

    System.out.println("1~100 짝수 합: " + sum);
  }
}
