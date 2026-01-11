package section12;

public class Ex12_04 {
  public static void main(String[] args) {
    // Recipe recipe = new Recipe("최연석"); // 추상 클래스는 객체 생성 불가!
    // recipe.info();

    StakeRecipe stakeRecipe = new StakeRecipe("이현복");
    stakeRecipe.info();
    stakeRecipe.grillStake();
  }
}
