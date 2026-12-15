import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] size = new int[6]; // S, M, L, XL, XXL, XXXL
        for(int i=0; i<6; i++) {
            size[i] = sc.nextInt();
        }
        int t = sc.nextInt();
        int p = sc.nextInt();
        
        // 티셔츠 묶음 수
        int tShirtCount = 0;
        for(int i=0; i<6; i++) {
            tShirtCount += size[i] / t;
            if(size[i] % t > 0) tShirtCount++;
        }
        System.out.println(tShirtCount);

        // 펜 묶음수, 낱개수
        System.out.println(n / p + " " + n % p);
    }
}
