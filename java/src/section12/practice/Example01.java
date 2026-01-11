package section12.practice;

interface USB {
  void connector();
}

class SPrinter implements USB {
  public void connector() {
    System.out.println("삼성 프린터가 컴퓨터에 연결됨");
  }
}

class LPrinter implements USB {
  public void connector() {
    System.out.println("LG 프린터가 컴퓨터에 연결됨");
  }
}

public class Example01 {

}
