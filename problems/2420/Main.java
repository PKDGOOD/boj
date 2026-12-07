import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextInt();
        long m = sc.nextInt();

        long diff = n-m;
        if(diff < 0) diff *= -1;

        System.out.println(diff);
    }
}
