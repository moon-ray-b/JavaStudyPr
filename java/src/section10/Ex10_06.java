package section10;

public class Ex10_06 {
  public static void main(String[] args) {
    Person p1 = new Person("김일남", 99);
    System.out.println(p1.name);
    System.out.println(p1.age);

    Customer c1 = new Customer("김일남", 99, 1);
    c1.enter();

    // 회원번호 김이남(98세) 님 입장하십니다. c2 객체 생성해보세요~
    Customer c2 = new Customer("김이남", 98, 1);
    c2.enter();

  }
}
