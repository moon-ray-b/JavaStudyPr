package section04;

public class Ex04_12 {
  public static void main(String[] args) {
    
    // switch, case, default, break
    // 주의: 상위에 위치한 case가 선택될 경우 break를 만나기 전까지 하위의 코드가 모두 실행됨
    switch (1) { // 소괄호에는 조건식이 아닌 "값"을 써야함
      case 2:
        System.out.println("2번");
        break; // 아래쪽 코드로 흘러내리지 않음
      case 1:
        System.out.println("1번");
      default: // 일치하는 값이 없을 경우 실행
        System.out.println("없는 숫자");
    }
  }
}
