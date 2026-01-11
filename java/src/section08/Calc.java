package section08;

import java.util.Arrays;

public class Calc {
  // 매개 변수 2개인 경우
  void sum(int num1, int num2) {
    System.out.println(num1 + num2);
  }

  // 매개 변수가 배열인 경우
  void sumArr(int[] nums) {
    System.out.println(Arrays.toString(nums));

    int sum = 0;
    for (int num : nums) {
      sum += num;
    }

    System.out.println("총합: " + sum);
  }

  void strArr(String[] args) {
    String result = "";

    for (String arg : args) {
      result += arg;
    }

    System.out.println(result);
  }
}
