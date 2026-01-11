package section08;

public class Ex08_13 {
  public static void main(String[] args) {
    int[] nums = { 1, 2, 3, 4, 5 };

    Calc calc = new Calc();
    calc.sumArr(nums);

    String[] str = { "I", " ", "love", " ", "you!" };
    calc.strArr(str);
  }
}
