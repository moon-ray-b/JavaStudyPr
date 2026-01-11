package section02;

public class ConsolePrintf {
  public static void main(String[] args) {
    System.out.printf("제 나이는 %d세입니다.", 97);
    System.out.println();
    System.out.printf("제 평균 점수는 %.1f점입니다.\n", 90.1234567);
    System.out.printf("제 평균 점수는 %.2f점입니다.\n", 90.1234567);
    System.out.printf("제 평균 점수는 %.3f점입니다.\n", 90.1234567);
    System.out.printf("제 이름은 %s입니다.\n", "김일남");
    System.out.printf("제 별명은 %s입니다.\n", 1.0);
    System.out.printf("[%05d]\n", 1);
    System.out.printf("[%-5d]\n",10);
    System.out.printf("[%5d]\n",100);
    System.out.printf("[%5d]\n",1000);
  }
}
