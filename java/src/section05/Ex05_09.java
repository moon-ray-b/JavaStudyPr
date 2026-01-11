package section05;

public class Ex05_09 {
  public static void main(String[] args) {
    // 제어문
    // 반복문
    // while
    // 반복 횟수를 알 수 없을 때 사용

    // while (true) {
    // System.out.println("무한 루프");
    // }

    int sum = 0;
    int num = 1;

    // 1~10까지 누적 합계
    while (num <= 10) {
      // System.out.println(num);
      sum += num;
      num++;
    }

    System.out.println(sum); // 55
  }
}
