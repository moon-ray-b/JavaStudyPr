package section05;

public class Ex05_10 {
  public static void main(String[] args) {
    int sum = 0;
    int i = 1;

    while (i <= 100) {

      if (i % 2 == 0) {
        sum += i;
      }
      i++; // 이 코드가 없으면 무한 루프!
    }

    System.out.println(sum);

    // Ex05_04.java 코드를 while 문으로 변경(refactoring)해보세요!
  }
}
