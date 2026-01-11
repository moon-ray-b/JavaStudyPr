package section10.practice.access2;

import section10.practice.access1.Parent;

public class Child extends Parent {
  void accessParentMethod() {
    // 다른 패키지이더라도 protected라면 상속관계에서 접근 가능
    super.parentMethod();
  }
}
