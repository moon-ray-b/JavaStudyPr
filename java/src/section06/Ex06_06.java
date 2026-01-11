package section06;

public class Ex06_06 {
  public static void main(String[] args) {
    // 버블 정렬 알고리즘
    // 오름차순 정렬하기!
    int[] arr = { 3, 2, 4, 5, 1 };

    int temp = 0;

    for (int i = arr.length - 1; i > 0; i--) {
      for (int j = 0; j < 4; j++) {
        if (arr[j] > arr[j + 1]) {
          temp = arr[j];
          arr[j] = arr[j + 1];
          arr[j + 1] = temp;
        }
      }
    }

    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }
  }
}
