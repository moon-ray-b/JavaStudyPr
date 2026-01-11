package section15;

public class Ex15_08 {
  public static void main(String[] args) {
    String word = "1I2LOVE3YOU";

    String text = "";

    for (int i = 0; i < word.length(); i++) {
      char ch = word.charAt(i);
      // System.out.println(ch);
      int num = ch; // 아스키 코드 포인트로 변환
      // System.out.println(num);

      if (num >= 65 && num <= 90) {
        text += ch;
      } else {
        text += " ";
      }
    }
    System.out.println(text);
  }
}
