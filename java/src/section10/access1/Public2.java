package section10.access1;

public class Public2 {
  Default1 d1 = new Default1(); // 동일 패키지 내에 있기 때문에 접근 가능

  void method1() {
    d1.defaultVar = 20;
  }
}
