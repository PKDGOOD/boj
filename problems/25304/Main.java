import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = sc.nextInt();
        int cnt = sc.nextInt();
        
        int tmp = 0;
        for(int i=0; i<cnt; i++) {
            int amt = sc.nextInt();
            int qnt = sc.nextInt();
            tmp += amt * qnt;
        }
        
        if(total == tmp) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
