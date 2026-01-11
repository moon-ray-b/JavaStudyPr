package section03;

public class Ex03_10 {
  public static void main(String[] args) {
    System.out.println(1 + 0.123); // 1.123 (double 타입으로 자동 형변환)

    // 연산 결과가 쓰레기 값이 나오지 않도록 주의해야 함!
    System.out.println(1000000 * 1000000); // -727379968 (쓰레기 값)
  }
}
