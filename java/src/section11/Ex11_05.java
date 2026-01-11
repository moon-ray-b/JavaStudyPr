package section11;

class Calendar {
  String color;
  int months;

  Calendar(String color, int months) {
    this.color = color;
    this.months = months;
  }

  void info() {
    System.out.println(color + " 달력은 " + months + "월까지 있습니다.");
  }

  void hanging() {
    System.out.println(color + " 달력을 벽에 걸 수 있습니다.");
  }
}

class DeskCalendar extends Calendar {
  DeskCalendar(String color, int months) {
    super(color, months);
  }

  @Override
  void hanging() {
    System.out.println(color + " 달력을 벽에 걸려면 고리가 추가로 필요합니다.");
  }

  void onTheDesk() {
    System.out.println(color + " 달력을 세울 수 있습니다.");
  }
}

public class Ex11_05 {
  public static void main(String[] args) {
    DeskCalendar dc = new DeskCalendar("보라색", 6);
    dc.info();
    dc.hanging();
    dc.onTheDesk();

    Calendar c = dc; // 자동 형변환
    c.info();
    c.hanging(); // 오버라이딩된 메서드가 호출됨!!!!!
    // c.onTheDesk(); // 자식 클래스에 정의된 메서드 사용 불가!
  }
}
