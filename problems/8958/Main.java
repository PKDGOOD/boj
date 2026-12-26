import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0; i<n; i++) {
            String str = sc.next();
            String[] arr = str.split("X");
            int score = 0;
            for(String v: arr) {
                int tmp = 1;
                for(int x=1; x<=v.length(); x++) {
                    score += tmp;
                    tmp++;
                }
            }
            System.out.println(score);
        }
    }
}
