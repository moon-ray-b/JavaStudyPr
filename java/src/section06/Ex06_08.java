package section06;

import java.util.Arrays;
import java.util.Comparator;

public class Ex06_08 {
  public static void main(String[] args) {
    int[] arr = { 3, 2, 4, 5, 1 };

    Arrays.sort(arr); // 원본 배열 요소의 순서를 변경(오름차순)
    System.out.println(Arrays.toString(arr));

    Integer[] integerArr = { 3, 2, 4, 5, 1 };
    Arrays.sort(integerArr, Comparator.reverseOrder()); // 내림차순
    System.out.println(Arrays.toString(integerArr));
  }
}
