package section09;

class Person {
  String name;
  int age;
  int id;

  // 생성자를 정의한 후 기본 생성자가 필요한 경우 별도로 정의해야 함
  Person() {
  }

  // 생성자 오버로딩
  // - 다양한 형태의 매개 변수에 여러 방식으로 인수를 전달할 수 있게 함
  Person(String n) {
    name = n;
  }

  Person(String n, int a) {
    name = n;
    age = a;
  }

  Person(String n, int a, int i) {
    name = n;
    age = a;
    id = i;
  }

  // 매개 변수의 수, 매개 변수의 타입 위치가 같으면 같은 생성자이므로 중복 정의할 수 없음
  // Person(String n, int i, int a) {
  // name = n;
  // id = i;
  // age = a;
  // }

  void info() {
    System.out.println("이름: " + name);
    System.out.println("나이: " + age);
    System.out.println("ID: " + id);
  }
}

public class Ex09_06 {
  public static void main(String[] args) {
    Person kim1 = new Person("김일남", 99);
    kim1.info();

    Person kim2 = new Person("김이남");
    kim2.info();

    Person amugae = new Person();
    amugae.info();

    Person kim3 = new Person("김삼남", 97, 3);
    kim3.info();
  }
}
