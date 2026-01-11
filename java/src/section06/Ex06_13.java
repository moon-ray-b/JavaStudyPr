package section06;

import java.util.Arrays;

public class Ex06_13 {
  public static void main(String[] args) {
    // 배열의 복사
    int[] arr1 = { 1, 2, 3 };
    int[] arr2 = new int[arr1.length];

    System.arraycopy(arr1, 0, arr2, 0, arr1.length);

    arr2[0] = 0;

    System.out.println(arr1);
    System.out.println(arr2);

    System.out.println(Arrays.toString(arr1));
    System.out.println(Arrays.toString(arr2));
  }
}
