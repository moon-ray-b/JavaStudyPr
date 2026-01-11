package section02;

public class Ex02_15 {
  public static void main(String[] args) {
    char alphaA = 'A';
    System.out.println(alphaA);

    int intA = alphaA; // 'A'의 코드 포인트 65 할당
    System.out.println(intA);

    int intB = 'B';
    System.out.println(intB);

    char alphaB = (char) intB;
    System.out.println(alphaB);
    System.out.println(alphaB+1); // 67
  }
}
