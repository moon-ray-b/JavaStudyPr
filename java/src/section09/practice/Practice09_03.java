package section09.practice;

public class Practice09_03 {
  public static void main(String[] args) {
    Computer computer1 = new Computer("삼송");
    computer1.logo();
  }
}

class Computer {
  String name;

  Computer(String name) {
    // 필드명과 매개변수 명이 동이할 경우 this 키워드 사용
    this.name = name;
  }

  void logo() {
    System.out.println("사랑해요 " + name);
  }
}