package section03;

public class Ex03_12 {
  public static void main(String[] args) {
    // 대입(할당) 연산자
    int x = 1;

    // 산술 연산자와 함께 사용 가능(복합 대입 연산자)
    int y = 0;
    // y = y + x; // 1
    y += x; // 1
    System.out.println(y);
    // y = y - x; // 0
    y -= x; // 0
    System.out.println(y);
  }
}
