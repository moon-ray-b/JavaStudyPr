package section03;

public class Ex03_06 {
  public static void main(String[] args) {
    int x = 1;

    // 후위(postfix) 연산자
    // System.out.println(x++); // 1

    // 전위(prefix) 연산자
    System.out.println(++x); // 2

    System.out.println("---");

    // char 타입에서의 증감 연산자
    char y = 'Y';
    System.out.println(y); // Y
    System.out.println(++y); // Z
  }
}
