package section15;

public class Ex15_09 {
  public static void main(String[] args) {
    String hello = "Hello World, Java World";

    // 왼쪽 부터 찾고 찾는 문자열과 일치하는 첫번째 인덱스 반환
    System.out.println(hello.indexOf("World")); // 6
    // 두번째 인수로 시작하는 인덱스 지정 가능
    System.out.println(hello.indexOf("World", 7)); // 18
  }
}
