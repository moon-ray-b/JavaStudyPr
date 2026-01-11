package section05;

public class Ex05_05 {
  public static void main(String[] args) {
    // 중첩 for문
    for (int i = 0; i < 3; i++) {
      System.out.println((i + 1) + "일차");

      // 초기화식 변수명 작명 방법
      // i는 index
      // j는 i 다음 알파벳 순(i j k m n...)
      for (int j = 0; j < 4; j++) {
        System.out.println("\t" + (j + 1) + "교시");
      }
    }
  }
}
