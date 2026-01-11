package section08;

public class Ex08_17 {
  public static void main(String[] args) {
    int[] stuA = { 97, 53 };
    int[] stuB = { 95, 66 };

    MidTerm midTerm = new MidTerm();
    int sumA = midTerm.score(stuA);
    System.out.println(sumA);

    int sumB = midTerm.score(stuB);
    System.out.println(sumB);

    if (sumA > sumB) {
      System.out.println("A학생이 더 높음");
    } else if (sumA < sumB) {
      System.out.println("B학생이 더 높음");
    } else {
      System.out.println("같음");
    }
  }
}
