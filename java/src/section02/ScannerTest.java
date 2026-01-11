package section02;
import java.util.Scanner;

public class ScannerTest {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("당신의 나이를 입력하세요: ");
    int age = scanner.nextInt();

    System.out.printf("당신의 나이는 %d입니다.\n", age);

    scanner.close();
  }
}
