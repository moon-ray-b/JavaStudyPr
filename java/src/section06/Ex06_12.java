package section06;

import java.util.Arrays;

public class Ex06_12 {
  public static void main(String[] args) {
    // 배열의 복사
    // copyOf() 메서드 활용
    int[] arr1 = { 1, 2, 3 };
    int[] arr2 = Arrays.copyOf(arr1, arr1.length);

    arr2[0] = 0;

    System.out.println(arr1);
    System.out.println(arr2);

    System.out.println(Arrays.toString(arr1));
    System.out.println(Arrays.toString(arr2));
  }
}
