import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        // n개 바구니 세팅
        int[] arr = new int[n+1];
        for(int i=1; i<=n; i++) {
            arr[i] = i;
        }

        // m회 swap
        for(int x=0; x<m; x++) {
            int i = sc.nextInt();
            int j = sc.nextInt();

            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
        
        // 출력
        for(int i=1; i<=n; i++) {
            System.out.print(arr[i] + " ");
        }

    }
}
