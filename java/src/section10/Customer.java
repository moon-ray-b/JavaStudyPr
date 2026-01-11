package section10;

public class Customer extends Person {
  int memberId;

  Customer(String name, int age, int memberId) {
    // this.name = name;
    // this.age = age;
    super(name, age); // 부모 클래스 생성자가 정의되어 있다면 반드시 super() 함수를 호출해야 함
    this.memberId = memberId;
  }

  void enter() {
    System.out.println("회원번호 " + name + "(" + age + "세) 님 입장하십니다.");
  }
}
