package section15;

// 모든 클래스는 Object 클래스를 상속함
// Object 클래스의 필드, 메서드 사용 가능
class Person extends Object {

}

public class Ex15_01 {
  public static void main(String[] args) {

    // Object obj = new Object();
    // System.out.println(obj);

    // Person person = new Person();
    // System.out.println(person);

    String str1 = "hello";
    String str2 = "hello";
    String str3 = new String("hello");

    System.out.println(str1.hashCode()); // 99162322
    System.out.println(str2.hashCode()); // 99162322
    System.out.println(str3.hashCode()); // 99162322

    System.out.println(System.identityHashCode(str1)); // 1995265320
    System.out.println(System.identityHashCode(str2)); // 1995265320
    System.out.println(System.identityHashCode(str3)); // 746292446

    System.out.println(str1 == str2); // true : 객체 비교
    System.out.println(str1.equals(str2)); // true : 값 비교

    System.out.println(str1 == str3); // false : 객체 비교
    System.out.println(str1.equals(str3)); // true : 값 비교

    // 정리
    // Object 클래스의 hashCode() 메서드
    // - 논리적 해시 코드 반환
    // - HashMap, HashSet에서 사용하는 해시 코드를 제공하기 위함
    // - 오버라이딩 가능

    // System.identityHashCode() 메서드
    // - 물리적(실제 메모리) 해시 코드 반환

  }
}
