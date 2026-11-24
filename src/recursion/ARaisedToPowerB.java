package recursion;

import java.util.Scanner;

public class ARaisedToPowerB {
    public static int power(int a, int b){
        if(b == 0) return 1;
        else if(b == 1) return a;
        return a * power(a,b-1);
    }

    public static int pow(int a, int b){
        if(b == 0) return 1;
        int call = pow(a,b/2);
        if(b%2 != 0) return call*call*a;
        else return call*call;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the number a: ");
            int a = sc.nextInt();

            System.out.print("Enter the number b: ");
            int b = sc.nextInt();

            System.out.println(a+" raised to power "+b+" is "+ power(a,b)+".");
            System.out.println(a+" raised to power "+b+" is "+ power(a,b)+".");
        }
    }
}
