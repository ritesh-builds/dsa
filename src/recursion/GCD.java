package recursion;

import java.util.Scanner;

public class GCD {
    public static int gcd(int a,int b){
        if(a == 0) return b;
        return gcd(b%a, a);
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number a: ");
            int a = sc.nextInt();

            System.out.print("Enter the number b: ");
            int b = sc.nextInt();

            int factor = 1;
            for (int i = 1; i < Math.min(a,b); i++) {
                if(a %i == 0 && b %i == 0){
                    factor = i;
                }
            }
            System.out.println("HCF of "+a+" and "+b+" is: " +factor+".");

            System.out.println("GCD of "+a+" and "+b+" is: " +gcd(a, b));
        }
    }
}
