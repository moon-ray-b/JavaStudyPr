package section07;

public class Ex07_11 {
  public static void main(String[] args) {
    Family father = new Family();
    // Family son = new Family();

    // 인스턴스 멤버 name은 객체로 접근 가능
    father.name = "김일남";
    System.out.println(father.name);

    // 정적 멤버 address는 클래스(또는 객체)로 접근 가능
    // father.address = "부산";
    Family.address = "부산";

    // 정적 변수는 객체를 통해 접근하기 보다는 클래스를 통해 접근하는 것을 권장!
    // System.out.println(father.address);
    // System.out.println(son.address);
    System.out.println(Family.address);
    System.out.println(Family.address);
  }
}
