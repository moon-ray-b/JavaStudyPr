package section09;

class Snack {
  int price;

  // 생성자의 기능
  // - 객체 생성
  // - 필드 초기화
  Snack(int money) {
    price = money;
  }

  void info() {
    System.out.println("과자의 가격은 " + price + "원입니다.");
  }
}

public class Ex09_02 {
  public static void main(String[] args) {
    Snack chip = new Snack(2000);
    // chip.price = 2000;
    chip.info();

    Snack cookie = new Snack(3000);
    cookie.info();
  }
}
