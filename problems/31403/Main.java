import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine().trim();
        String b = sc.nextLine().trim();
        String c = sc.nextLine().trim();

        int first = Integer.valueOf(a) + Integer.valueOf(b) - Integer.valueOf(c);
        System.out.println(first);

        int second = Integer.valueOf(a+b) - Integer.valueOf(c);
        System.out.println(second);
    }
}
