package section08.practice;

public class Practice08_04 {
  public static void main(String[] args) {
    Calc c = new Calc();
    int result = c.plus(1, 2);
    System.out.println("반환받은 결과는 " + result + "입니다.");
  }
}

class Calc {
  int plus(int num1, int num2) {
    int res = num1 + num2;
    System.out.println("계산 결과는 " + res + "입니다."); // 명령어는 메서드 안에서 실행 가능
    return res;
    // System.out.println("계산 결과는 " + res + "입니다."); // return 키워드 아래에 작성하면 실행할 수 없음
  }
  // System.out.println("계산 결과는 " + res + "입니다."); // 명령어는 클래스의 구성 요소가 아님
}