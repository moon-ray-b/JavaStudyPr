package section06.practice;

import java.util.Arrays;

public class Practice06_04 {
  public static void main(String[] args) {
    int[][] mabang = new int[5][5];

    int nextRow = 0;
    int nextCol = 2;

    int num = 1;

    mabang[nextRow][nextCol] = num++;

    while (num <= 25) {
      nextRow--;
      nextCol++;

      if (nextRow < 0 && nextCol < 5) {
        nextRow = 4;
      }

      if (nextRow >= 0 && nextCol == 5) {
        nextCol = 0;
      }

      if (nextCol == 5 && nextRow < 0) {
        nextCol -= 1;
        nextRow += 2;
      }

      if (mabang[nextRow][nextCol] != 0) {
        nextCol -= 1;
        nextRow += 2;
      }

      mabang[nextRow][nextCol] = num++;
    }

    for (int[] arr : mabang) {
      for (int n : arr) {
        System.out.print(n + "\t");
      }
      System.out.println();
    }
  }
}
