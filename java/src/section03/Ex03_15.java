package section03;

public class Ex03_15 {
  public static void main(String[] args) {
    // 논리 연산자
    // 평가 결과는 boolean 값
    // AND(논리곱)
    // false가 하나라도 있으면 false
    System.out.println(true && true); // true
    System.out.println(true && false); // false
    System.out.println(false && false); // false (단축평가)
    System.out.println(false && true); // false

    System.out.println("---");

    // OR(논리합)
    // true가 하나라도 있으면 true
    System.out.println(true || true); // true
    System.out.println(true || false); // true
    System.out.println(false || false); // false
    System.out.println(false || true); // true

    System.out.println("---");

    // XOR(배타적 논리합) exclusive OR
    // 값이 다르면 true
    System.out.println(true ^ true); // false
    System.out.println(true ^ false); // true
    System.out.println(false ^ false); // false
    System.out.println(false ^ true); // true
  }
}
