package section06;

public class Ex06_03 {
  public static void main(String[] args) {
    // [주의]
    // 여러 타입의 요소를 하나의 배열에 넣을 수 없음
    // 한번 정해진 배열의 크기는 변경 불가
    int[] intArr = new int[3];
    // intArr[0] = 10; // 동일 타입이므로 가능
    // intArr[1] = 10.5; // 불가
    // intArr[2] = "java"; // 불가

    // 배열의 초기값
    // 정수형: 0
    System.out.print(intArr[0] + "\t");
    System.out.print(intArr[1] + "\t");
    System.out.print(intArr[2] + "\t");

    System.out.println();

    // 실수형: 0.0
    double[] doubleArr = new double[3];
    System.out.print(doubleArr[0] + "\t");
    System.out.print(doubleArr[1] + "\t");
    System.out.print(doubleArr[2] + "\t");

    System.out.println();

    // 객체형: null
    String[] strArr = new String[3];
    System.out.print(strArr[0] + "\t");
    System.out.print(strArr[1] + "\t");
    System.out.print(strArr[2] + "\t");

    System.out.println();
  }
}
