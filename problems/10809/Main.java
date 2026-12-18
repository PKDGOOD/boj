import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        char target = 'a';
        while (target <= 'z') {
            System.out.print(s.indexOf(target) + " ");
            target += 1;
        }
    }
}
