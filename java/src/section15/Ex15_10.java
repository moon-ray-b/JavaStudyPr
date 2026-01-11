package section15;

public class Ex15_10 {
  public static void main(String[] args) {
    String str = "자바 프로그래밍은 어렵지만 자바를 배울수록 재미있습니다.";
    System.out.println(str);

    str = str.replace("자바", "Java");
    System.out.println(str);

    str = str.replaceAll("Java", "자바");
    System.out.println(str);

    // replaceAll() 메서드는 정규 표현식 사용 가능
    String htmlStr = "<p>안녕하세요?</p><span>김일남님</span>";
    // htmlStr = htmlStr.replace("<p>", "");
    // htmlStr = htmlStr.replace("</p>", "");
    // htmlStr = htmlStr.replace("<span>", "");
    // htmlStr = htmlStr.replace("</span>", "");
    htmlStr = htmlStr.replaceAll("<.*?>", "");
    System.out.println(htmlStr);
  }
}
