package section06;

public class Ex06_04 {
  public static void main(String[] args) {

    int[] nums = new int[200];
    int sum = 0;

    // System.out.println(nums.length); // 배열의 크기값

    for (int i = 0; i < nums.length; i++) {
      nums[i] = (int) (Math.random() * 30) + 1;
    }

    for (int i = 0; i < nums.length; i++) {
      if (nums[i] % 2 == 0) {
        sum += nums[i];
      }
    }

    for (int i = 0; i < nums.length; i++) {
      System.out.print(nums[i] + " ");
    }
    System.out.println("배열의 짝수의 합: " + sum);

  }
}
