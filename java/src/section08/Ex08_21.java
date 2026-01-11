package section08;

class Person {
  // 캡슐화
  private int age; // private 접근 제한자, 해당 class 내에서만 age에 접근 가능!

  // setter 메서드
  void setAge(int num) {
    // 유효성 검사
    if (num <= 0) {
      System.out.println("음수 나이는 입력 불가!");
      return; // 반환값 없이 return 단독으로 사용하면 메서드 실행 중단!
    }

    age = num;
    // System.out.println(age);
  }

  // getter 메서드
  int getAge() {
    return age;
  }

}

public class Ex08_21 {
  public static void main(String[] args) {
    Person person = new Person();

    person.setAge(-100); // 유효하지 않음
    person.setAge(99);
    System.out.println("당신의 나이는 " + person.getAge() + "세입니다!");
  }
}
