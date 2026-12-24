import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int cnt = 1;
        while(cnt < n) {
            int tmp = cnt;

            String str = String.valueOf(cnt);
            for(int i=0; i<str.length(); i++) {
                tmp += Integer.parseInt(String.valueOf(str.charAt(i)));
            }

            if(tmp == n) {
                System.out.print(cnt);
                break;
            }
            cnt++;
        }
        
        if(cnt == n) {
            System.out.print(0);
        }
    }
}
