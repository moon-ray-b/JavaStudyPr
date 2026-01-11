package section02.practice;

public class Practice02_04 {
  public static void main(String[] args) {
    int numI = 'A';
    System.out.println(numI); // 65 (아스키 코드 포인트 출력됨)
    char numC = 66;
    System.out.println(numC); // B

    // 5번 문제
    long num = 1; // 리트럴 1은 int가 기본 타입
    float pi = 3.14f; // 리트럴 3.14는 double가 기본 타입

    // 6번 문제
    int n1 = 7;
    // double n2 = n1; // 자동 형변환
    double n2 = (double) n1;
    System.out.println(n2);
  }
}
