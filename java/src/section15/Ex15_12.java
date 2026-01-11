package section15;

public class Ex15_12 {
  public static void main(String[] args) {
    String str1 = "하나";
    str1 += "둘";
    str1 += "셋";

    System.out.println(str1);

    // StringBuffer, StringBuilder 사용법 동일함
    // 문자열 연결이 잦은 경우에 사용하면 성능에 유리함
    // 스레드 환경에서는 StringBuffer가 StringBuilder 보다 유리함
    StringBuffer str2 = new StringBuffer("하나");
    // StringBuilder str2 = new StringBuilder("하나");
    str2.append("둘");
    str2.append("셋");
    System.out.println(str2);
  }
}
