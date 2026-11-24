package dynamicProgramming;

import java.util.Arrays;
import java.util.Scanner;

public class FriendsPairing {
    public static int pairs(int n, int[] dp) {
        if(n <= 2) return n;
        if(dp[n] != -1) return dp[n];
        return dp[n] = pairs(n-1, dp) + (n-1)*pairs(n-2, dp);
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number n: ");
            int n = sc.nextInt();
            int[] dp = new int[n+1];
            Arrays.fill(dp, -1);
            System.out.println(pairs(n, dp));
        }
        catch (Exception exception){
            System.out.println(exception.getMessage());
        }
    }
}