package section03.practice;

public class Practice03_05 {
  public static void main(String[] args) {
    String a = 7 > 9 ? "apple" : "banana";
    // a = a + " juice";
    a += " juice";

    System.out.println(a); // banana juice
  }
}
