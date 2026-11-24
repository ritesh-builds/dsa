package recursion;

public class PrintDigitsUsingRecursion {
    static void printDigits(int n){
        if(n == 0) return;

        int digit = n%10;
        n = n/10; 
        
        printDigits(n);
        
        System.out.println(digit);
    }

    public static void main(String[] args) {
        printDigits(12345);
    }
}
