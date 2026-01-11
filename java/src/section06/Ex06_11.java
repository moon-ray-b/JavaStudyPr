package section06;

import java.util.Arrays;

public class Ex06_11 {
  public static void main(String[] args) {
    // 배열의 복사
    int[] arr1 = { 1, 2, 3 };
    // 새로운 배열 객체 생성
    int[] arr2 = new int[arr1.length];

    // 반복문을 이용해 새로운 배열 요소에 기존 배열 요소값 할당
    for (int i = 0; i < arr2.length; i++) {
      arr2[i] = arr1[i];
    }

    arr2[0] = 0;

    System.out.println(arr1);
    System.out.println(arr2);

    System.out.println(Arrays.toString(arr1));
    System.out.println(Arrays.toString(arr2));
  }
}
