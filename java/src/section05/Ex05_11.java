package section05;

public class Ex05_11 {
  public static void main(String[] args) {
    int sum = 0;
    int num = 1;

    do {
      // 최소 1번 이상 실행됨
      sum += num;
      num++;
    } while (num < 0);

    System.out.println(sum);
  }
}
