package section10.access2;

import section10.access1.Parent;

public class Child extends Parent {
  void accessTest() {
    Parent p1 = new Parent();
    // p1.accessProtected(); // accessProtected() 메서드가 default라 접근불가
    super.accessProtected(); // 상속 관계에서는 다른 패키지에 있더라도 protected 접근 제한자에 접근 가능
  }
}
