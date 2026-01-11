package section10.finalmethod;

public class Comic extends Book {
  boolean isColor;

  Comic(String title, String author, boolean isColor) {
    super(title, author);
    this.isColor = isColor;
  }

  // final 메서드는 오버라이딩 불가!
  // @Override
  // void infoTitle() {
  // System.out.println("만화책 제목: " + title);
  // }

  @Override
  void infoAuthor() {
    System.out.println("만화책 저자: " + author);
  }

  void infoColor() {
    if (isColor) {
      System.out.println("이 만화책은 컬러입니다.");
    } else {
      System.out.println("이 만화책은 흑백입니다.");
    }
  }
}
