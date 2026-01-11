package section06;

import java.util.Arrays;

public class Ex06_10 {
  public static void main(String[] args) {
    int[] arr1 = { 1, 2, 3 };
    int[] arr2 = arr1; // 참조 할당

    arr2[0] = 0;

    System.out.println(arr1);
    System.out.println(arr2);

    System.out.println(Arrays.toString(arr1));
    System.out.println(Arrays.toString(arr2));
  }
}
