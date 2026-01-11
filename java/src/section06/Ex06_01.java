package section06;

public class Ex06_01 {
  public static void main(String[] args) {
    // 배열(array)
    // - 여러 데이터를 한번에 다루는 자료형(구조)

    // 배열의 정의(선언, 초기화, 재정의)
    // int var = 1;
    // int[] arr = {1, 2, 3}; // 정의, 가능

    int var;
    var = 1;

    System.out.println(var); // 기본 자료형은 값이 출력!

    int[] arr; // 선언
    // arr = {1, 2, 3}; // 불가
    // arr = new int[4]; // 초기화, 가능
    arr = new int[] { 1, 2, 3 }; // 재정의, 가능

    System.out.println(arr); // [I@4517d9a3 참조 자료형은 메모리 주소 출력됨!
  }
}
