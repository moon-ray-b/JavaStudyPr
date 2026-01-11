package section13;

public class LocalClassExam {
  private int speed = 10;

  void getUnit(String unitName) {
    // unitName 매개 변수는 상수(final) 취급, 변경 불가!
    String newUnitName = unitName + "님";

    // 지역 내부 클래스
    class Unit {
      void move() {
        // System.out.println(unitName + "이 " + speed + "속도로 이동합니다.");
        System.out.println(newUnitName + "이 " + speed + "속도로 이동합니다.");
      }
    }
    // Unit unit = new Unit();
    // unit.move();
    new Unit().move();
  }

  public static void main(String[] args) {
    LocalClassExam local = new LocalClassExam();
    local.getUnit("마린");
  }
}
