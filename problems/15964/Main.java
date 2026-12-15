import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.printf("%.0f",aAtB(sc.nextDouble(), sc.nextDouble()));
    }

    public static double aAtB(double a, double b) {
        return (a+b)*(a-b);
    }
}
