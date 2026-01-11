package section14;

public class Ex14_03 {
  public static void main(String[] args) {
    int[] arr = { 1, 2, 3 };

    // 비체크 예외
    // 실행 중 오류 발생
    System.out.println(arr[3]); // ArrayIndexOutOfBoundsException
  }
}
