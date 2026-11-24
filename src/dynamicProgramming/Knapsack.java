package dynamicProgramming;

import java.util.Arrays;

public class Knapsack {

    public int knapsack(int capacity, int val[], int wt[]) {

        int n = val.length;
        int[][] dp = new int[n][capacity + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return helper(0, capacity, val, wt, dp);
    }

    static int helper(int i, int capacity, int[] val, int[] wt, int[][] dp) {

        if (i == val.length) return 0;

        if (dp[i][capacity] != -1) {
            return dp[i][capacity];
        }

        int skip = helper(i + 1, capacity, val, wt, dp);

        int pick = 0;

        if (capacity >= wt[i]) {
            pick = val[i] + helper(i + 1,
                    capacity - wt[i], val, wt, dp);
        }

        return dp[i][capacity] = Math.max(pick, skip);
    }
}



/*  
    Question:-
    Given two arrays, val[] and wt[], where each element represents the value and weight of 
    an item respectively, and an integer W representing the maximum capacity of the knapsack 
    (the total weight it can hold).

    Put the items into the knapsack such that the total value obtained is maximum without 
    exceeding the capacity W.

    Note: You can either include an item completely or exclude it entirely — fractional selection
     of items is not allowed. Each item is available only once.
*/