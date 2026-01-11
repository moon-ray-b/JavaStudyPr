package section10.practice;

class ClassA {
  private int a;

  private ClassA(int a) {
    this.a = a;
  }

  public void methodA() {
    System.out.println("필드 a의 값은 " + a + "입니다.");
  }
}

public class Practice10_04 {
  public static void main(String[] args) {
    // ClassA의 접근 제한자가 private이기 때문에 접근 불가
    // private은 동일 클래스 내에서만 접근 가능
    // ClassA classA = new ClassA(3);
    // classA.methodA();
  }
}
