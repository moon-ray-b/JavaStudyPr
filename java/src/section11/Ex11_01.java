package section11;

class Parent {
}

class Child extends Parent {
}

public class Ex11_01 {
  public static void main(String[] args) {
    // 자식 타입 -> (자동) 부모 타입 -> (강제) 자식 타입 : 가능!
    Parent p1 = new Child(); // Parent 타입으로 자동 형변환
    Child c2 = (Child) p1; // Child 타입으로 강제 형변환
    System.out.println(c2); // section11.Child@2f92e0f4

    Child c1 = new Child();
    Parent p2 = c1; // Parent 타입으로 자동 형변환

    // 부모 타입 -> (강제) 자식 타입 : 불가!
    Parent p3 = new Parent();
    Child c3 = (Child) p3; // 런타임(Runtime)때 java.lang.ClassCastException 발생
  }
}
