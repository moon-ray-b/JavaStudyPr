package section15;

public class Ex15_11 {
  public static void main(String[] args) {
    String str = "010-1234-5678";
    // 문자열에서 원하는 부분을 잘라오기
    System.out.println(str.substring(0, 3)); // endIndex는 포함되지 않음
    System.out.println(str.substring(4, 8));
    System.out.println(str.substring(9));
    System.out.println(str.substring(str.indexOf("-", 4) + 1));
  }
}
