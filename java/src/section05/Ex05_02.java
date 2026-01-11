package section05;

public class Ex05_02 {
  public static void main(String[] args) {
    // 증감식을 변경하여 홀수번만 출력한 경우
    for (int num = 1; num <= 100; num += 2) {
      System.out.print(num + "번, ");
    }

    System.out.println();
    System.out.println("---");

    // 초기화식을 변경하여 짝수번만 출력한 경우
    for (int num = 2; num <= 100; num += 2) {
      System.out.print(num + "번, ");
    }

    // 코드 정렬 단축키(tip): alt + shift + f
  }
}
