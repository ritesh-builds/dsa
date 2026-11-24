package recursion;

import java.util.Scanner;

public class Recursion {
    public static int fact(int x){
        if(x <= 1) return 1; 
        return x * fact((x-1));
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the the number: ");
            int x = sc.nextInt();
            System.out.println("The factorial of "+x+" is "+fact(x)+".");
        }
    }
}
