package section13;

class Person {
  void mySelf() {
    System.out.println("나는 인간입니다.");
  }
}

class Student extends Person {
  @Override
  void mySelf() {
    System.out.println("나는 학생입니다.");
  }
}

public class SimpleAnonymous {
  public static void main(String[] args) {
    Person p = new Person();
    p.mySelf();

    // Person s = new Student();
    // s.mySelf();

    // 익명 클래스
    // - Student라는 클래스 이름 없이 동일한 결과 얻음
    // - 이름이 없기 때문에 일회성!
    Person s = new Person() {
      @Override
      void mySelf() {
        System.out.println("나는 학생입니다.");
      }
    };

    s.mySelf();
  }
}
