package section07;

public class Family {
  // 인스턴스 멤버
  // - static가 없는 변수, 메서드
  // - 객체가 생성될 때 메모리에 올라감
  String name;
  int age;

  // 정적 멤버
  // - static가 붙은 변수, 메서드
  // - 프로그램이 실행될 때 메모리에 올라감
  static String address = "서울"; // 정적(static) 변수
}
