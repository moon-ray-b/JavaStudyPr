package section02;

public class Ex02_10 {
  public static void main(String[] args) {
    int myAge = 20;
    int yourAge = 30;
    int temp;

    // Swap
    temp = myAge;
    myAge = yourAge;
    yourAge = temp;

    System.out.println(myAge);
    System.out.println(yourAge);
  }
}
