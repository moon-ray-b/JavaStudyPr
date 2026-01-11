package section09.practice;

public class Practice09_05 {
  public static void main(String[] args) {
    Book b1 = new Book("어린왕자", 300);
    Book b2 = new Book(); // 객체 생성시 인수 전달하지 않아도 되도록 Book 클래스 수정요망(생성자 오버로딩)
    Book b3 = new Book("어린왕자");
  }
}

class Book {
  String title;
  int pages;

  // 생성자 오버로딩을 적용하면 객체 생성시 다양한 인수를 전달 가능
  Book() {
  }

  Book(String title) {
    this.title = title;
  }

  Book(String title, int pages) {
    this.title = title;
    this.pages = pages;
  }
}