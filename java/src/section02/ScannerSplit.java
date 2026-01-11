package section02;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ScannerSplit {
  public static void main(String[] args) {
    
    Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

    String name, address;
    int age;
    double weight;

    System.out.print("이름, 주소, 나이, 몸무게를 빈칸으로 구분하여 순서대로 입력하세요: ");
    name = scanner.next();
    address = scanner.next();
    age = scanner.nextInt();
    weight = scanner.nextDouble();

    System.out.printf("당신의 이름은 %s입니다.\n", name);
    System.out.printf("당신의 주소는 %s입니다.\n", address);
    System.out.printf("당신의 나이는 %d세입니다.\n", age);
    System.out.printf("당신의 몸무게는 %.1f kg입니다.\n", weight); // 소수점 1자리

    scanner.close(); // 메모리에서 scanner 객체 제거
  }
}
