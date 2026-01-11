package section09;

class Person {
  String name;
  int age;
  int id;
  String address;

  Person() {
  }

  // this는 객체 자기 자신을 참조(가리킴)
  Person(String name, int age, int id) {
    this.name = name;
    this.age = age;
    this.id = id;
  }

  Person(String name, int age, int id, String address) {
    this.name = name;
    this.age = age;
    this.id = id;
    this.address = address;
  }

  void info() {
    System.out.println("이름: " + name);
    System.out.println("나이: " + age);
    System.out.println("ID: " + id);
    System.out.println("주소: " + address);
  }
}

public class Ex09_07 {
  public static void main(String[] args) {
    Person kim3 = new Person("김삼남", 97, 3);
    kim3.info();

    Person kim4 = new Person("김사남", 96, 4, "부산");
    kim4.info();
  }
}
