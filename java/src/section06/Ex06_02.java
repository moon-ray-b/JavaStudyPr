package section06;

public class Ex06_02 {
  public static void main(String[] args) {
    // 배열 정의
    int[] arr = new int[3];
    arr[0] = 10;
    arr[1] = 20;
    arr[2] = 30;

    // 배열의 각 요소에 접근은 인덱스를 사용함
    // 인덱스는 0부터 시작하는 정수
    // 배열은 순서를 가짐
    // 배열에 존재하지 않는 인덱스에 접근시 예외 발생
    System.out.println(arr[0]);
    System.out.println(arr[1]);
    System.out.println(arr[2]);
    System.out.println(arr[3]); // 예외 발생(java.lang.ArrayIndexOutOfBoundsException)
  }
}
