package section13;

class PrintOut {
  static class Out {
    void println(String str) {
      System.out.println(str);
    }
  }
}

public class StaticClassExam {
  public static void main(String[] args) {
    // 정적 내부 클래스는 외부 클래스 객체 생성 없이 객체 생성 가능
    PrintOut.Out out = new PrintOut.Out();
    out.println("정적 내부 클래스 테스트");
  }
}
