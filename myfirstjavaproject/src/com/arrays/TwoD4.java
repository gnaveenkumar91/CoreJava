package com.arrays;

public class TwoD4 {

    public static void main(String[] args) {

        int[][] num = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

        // ✅ Step 1: Row operations
        for (int i = 0; i < num.length; i++) {

            // ✅ Even row → reverse
            if (i % 2 == 0) {
                int start = 0, end = num[i].length - 1;
                while (start < end) {
                    int temp = num[i][start];
                    num[i][start] = num[i][end];
                    num[i][end] = temp;
                    start++;
                    end--;
                }
            }

            // ✅ Odd row → double NON-diagonal elements
            if (i % 2 != 0) {
                for (int j = 0; j < num[i].length; j++) {
                    if (j != i) { // NOT diagonal
                        num[i][j] = num[i][j] * 2;
                    }
                }
            }
        }

        // ✅ Step 2: Square diagonals
        for (int i = 0; i < num.length; i++) {
            for (int j = 0; j < num[i].length; j++) {
                if (i == j) {
                    num[i][j] = num[i][j] * num[i][j];
                }
            }
        }

        // ✅ Step 3: Print matrix
        for (int[] row : num) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
