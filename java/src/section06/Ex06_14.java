package section06;

import java.util.Arrays;

public class Ex06_14 {
  public static void main(String[] args) {
    // 배열의 깊은 복사???
    int[][] arr1 = { { 1, 2, 3 }, { 4, 5 } };
    int[][] arr2 = Arrays.copyOf(arr1, arr1.length); // 얕은 복사

    System.out.println(arr1); // [[I@4517d9a3
    System.out.println(arr2); // [[I@372f7a8d

    System.out.println(arr1[0]); // [I@2f92e0f4
    System.out.println(arr2[0]); // [I@2f92e0f4

    arr2[0][0] = 0;

    System.out.println(Arrays.toString(arr1[0]));
    System.out.println(Arrays.toString(arr2[0]));

  }
}
