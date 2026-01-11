package section10.access2;

import section10.access1.Public1; // 다른 패키지에 있는 클래스는 불러오기 해야 함

public class Public2 {
  public static void main(String[] args) {
    Public1 p1 = new Public1(10); // Public1() 생성자는 public이기 때문에 다른 패키지에 있어도 접근 가능

    p1.print1();

  }
}
