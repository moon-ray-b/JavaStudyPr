package section06;

public class Ex06_19 {
  public static void main(String[] args) {
    int[] score = { 90, 91, 92 }; // 반복 가능한 객체
    int sum = 0;

    // for (int i = 0; i < score.length; i++) {
    // sum += score[i];
    // }

    // 향상된 for문은 반복 가능한 객체에서 사용 가능
    for (int num : score) {
      sum += num;
    }

    System.out.println("총합: " + sum);
  }
}
