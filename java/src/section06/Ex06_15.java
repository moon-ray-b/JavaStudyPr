package section06;

import java.util.Arrays;

public class Ex06_15 {
  public static void main(String[] args) {
    // int[] arr = new int[3];
    // System.out.println(Arrays.toString(arr));

    int[][] multiArr = new int[2][3];

    // {{0, 0, 0},
    // {0, 0, 0}}
    // multiArr[0] = new int[3];
    // multiArr[1] = new int[3];

    // 아래와 같은 요소가 출력되도록 해보세요!
    // {{1, 2, 3},
    // {4, 5, 6}}
    multiArr[0][0] = 1;
    multiArr[0][1] = 2;
    multiArr[0][2] = 3;
    multiArr[1][0] = 4;
    multiArr[1][1] = 5;
    multiArr[1][2] = 6;

    System.out.println(Arrays.toString(multiArr[0]));
    System.out.println(Arrays.toString(multiArr[1]));
  }
}
