package section13;

class Calculator {
  private int val1;
  private int val2;

  Calculator(int val1, int val2) {
    this.val1 = val1;
    this.val2 = val2;
  }

  class Calc {
    int add() {
      return val1 + val2;
    }
  }
}

public class CalculatorExample {
  public static void main(String[] args) {
    // 인스턴스 내부 클래스는 외부 클래스 객체 생성해야 객체 생성 가능
    Calculator cal = new Calculator(1, 2);
    Calculator.Calc c = cal.new Calc();
    System.out.println(c.add());
    System.out.println(c);
    System.out.println(cal);
  }
}
