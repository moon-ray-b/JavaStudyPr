package section05.practice;

public class Practice05_06 {
  public static void main(String[] args) {

    for (int i = 0; i < 4; i++) {
      for (int j = 3 - i; j > 0; j--) {
        System.out.print("--");
      }
      for (int j = 0; j < 1 + i * 2; j++) {
        System.out.print("* ");
      }
      System.out.println();
    }

  }
}

// ------*
// ----* * *
// --* * * * *
// * * * * * * *