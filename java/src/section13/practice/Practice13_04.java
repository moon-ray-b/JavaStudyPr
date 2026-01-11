package section13.practice;

class InnerExam {
  int plus(int value) {
    class Cal {
      int add() {
        return value + 1;
      }
    }
    Cal cal = new Cal();
    return cal.add();
  }

}

public class Practice13_04 {
  public static void main(String[] args) {
    InnerExam ie = new InnerExam();
    System.out.println(ie.plus(10));
  }
}
