package section09;

class NewPerson {
  String name;
  int age;
  int id;
  String address;

  NewPerson() {
  }

  // this는 객체 자기 자신을 참조(가리킴)
  NewPerson(String name, int age, int id) {
    this.name = name;
    this.age = age;
    this.id = id;
  }

  NewPerson(String name, int age, int id, String address) {
    this(name, age, id);
    this.address = address;
  }

  void info() {
    System.out.println("이름: " + name);
    System.out.println("나이: " + age);
    System.out.println("ID: " + id);
    System.out.println("주소: " + address);
  }
}

public class Ex09_08 {
  public static void main(String[] args) {
    NewPerson kim3 = new NewPerson("김삼남", 97, 3);
    kim3.info();

    NewPerson kim4 = new NewPerson("김사남", 96, 4, "부산");
    kim4.info();

    // Person kim1 = new Person();
    // kim1.info();
  }
}
