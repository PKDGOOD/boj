import java.util.*;
/**
 * 한칸씩 밖으로 나갈때마다 최대값이 6(N-1) 씩 누적됨
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int tmp = 1;
        int cnt = 0;
        do {
            cnt++;
            tmp += 6 * (cnt-1);
        } while(n > tmp);
        
        System.out.print(cnt);
    }
}
