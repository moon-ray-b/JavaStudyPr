package section06;

public class Ex06_17 {
  public static void main(String[] args) {
    // == 와 .equals() 메서드의 차이
    String str1 = new String("123");
    String str2 = new String("123");

    System.out.println(str1); // 123
    System.out.println(str2); // 123

    System.out.println(str1 == str2); // false : 참조 주소값 비교
    System.out.println(str1.equals(str2)); // true : 실제 값 비교

    System.out.println(System.identityHashCode(str1));
    System.out.println(System.identityHashCode(str2));
  }
}
