import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
    
        int tmp = n;
        int t = 0;
        do {
            tmp = ((tmp % 10) * 10) + ((tmp / 10 + tmp % 10) % 10);
            t++;
        } while(n != tmp);

        System.out.println(t);
    }
}
