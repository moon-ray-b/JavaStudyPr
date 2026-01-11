package section10;

public class Samsong extends Computer {

  // 메서드 오버라이딩(overriding)
  @Override // 어노테이션
  void powerOn() {
    // System.out.println("삑~ 컴퓨터가 켜졌습니다.");
    super.powerOn(); // 부모 클래스 메서드 호출
    System.out.println("사랑해요 삼송");
  }

  // void powerOff() {
  // System.out.println("컴퓨터가 종료됩니다.");
  // }
}
