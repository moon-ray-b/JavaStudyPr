package section07.practice;

class Speaker {
  // static은 프로그램이 실행될 때 메모리에 올라감
  // instance method는 객체가 생성될 때 메모리에 올라감
  // 인스턴스 메스드 안에 정적(static) 변수 사용 불가!
  static int volumn = 50; // 정적 변수

  // 인스턴스 메서드
  void turnOn() {
    // static int volumn = 50; // 불가! 컴파일 오류!
    // int volumn = 50; // 가능
    System.out.println("스피커 ON! 기본 볼륨: " + volumn);
  }
}

// 하나의 소스 코드에 여러 클래스가 존재할 때
// public는 파일명으로 사용하는 클래스에 붙여야 함
public class Practice07_04 {
  public static void main(String[] args) {
    Speaker speaker = new Speaker();
    speaker.turnOn();
  }
}
