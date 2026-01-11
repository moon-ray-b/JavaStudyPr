package section10.finalmethod;

class Book {
  String title;
  String author;

  Book(String title, String author) {
    this.title = title;
    this.author = author;
  }

  final void infoTitle() {
    System.out.println("책 제목: " + title);
  }

  void infoAuthor() {
    System.out.println("책 저자: " + author);
  }
}
