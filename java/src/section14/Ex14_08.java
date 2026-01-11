package section14;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ex14_08 {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);

    // 다중 catch
    try {
      int[] cards = { 1, 2, 3 };
      System.out.println("몇 번째 카드를 뽑을까요? ");
      int cardIndex = scan.nextInt();
      System.out.println("뽑은 카드 번호: " + cards[cardIndex]);
    } catch (InputMismatchException e) {
      System.out.println("숫자만 입력 가능!");
    } catch (ArrayIndexOutOfBoundsException e) {
      System.out.println("해당 번호의 카드가 없습니다.");
      // Exception은 가장 아래 쪽에 작성해야 함. 순서가 중요함!
    } catch (Exception e) {
      System.out.println("알 수 없는 예외 발생!");
      // 예외 여부와 상관없이 반드시 실행하는 코드
    } finally {
      scan.close();
      System.out.println("프로그램 종료!");
    }

  }
}
