package section05;

public class Ex05_06 {
  public static void main(String[] args) {

    for (int i = 2; i <= 9; i++) {
      for (int j = 1; j <= 9; j++) {
        // 이모지 단축키: win + .
        // System.out.print("2 × " + j + " = " + (2 * j) + "\t");
        System.out.printf("%d × %d = %d\t", i, j, j * i);
      }
      System.out.println();
    }
  }
}
