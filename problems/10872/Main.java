import java.util.Scanner;
/**
 * n! = n * (n-1)!
 */
public class Main {
    public static int result = 1;
    
    public static void main(String[] args) {
        int n  = new Scanner(System.in).nextInt();
        System.out.println(factorial(n));
    }
    public static int factorial(int n) {
        if(n == 0) return result;

        result *= n;
        return factorial(n-1);
    }
}
