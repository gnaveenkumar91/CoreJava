package com.arrays;

public class MaxRowSum {

    public static void main(String[] args) {

        int[][] arr = {
            {1, 2, 3},
            {9, 8, 7},
            {4, 5, 6}
        };

        int maxSum = 0;     // stores highest row sum found
        int maxRowIndex = 0; // stores index of row having highest sum

        for (int i = 0; i < arr.length; i++) {

            int sum = 0; // reset sum for each row
            System.out.print("Row " + (i + 1) + " sum values → ");

            for (int j = 0; j < arr[i].length; j++) {

                sum += arr[i][j]; // add each element
                System.out.print(sum + " "); // print running total
            }

            System.out.println(" | Total = " + sum);

            // update maximum row sum
            if (sum > maxSum) {
                maxSum = sum;
                maxRowIndex = i;
            }
        }

        System.out.println("\nRow with maximum sum = Row " + (maxRowIndex + 1));
    }
}
