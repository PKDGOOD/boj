import java.util.*;
/**
 * a^2 + b^2 = c^2 이면 직각삼각형
 * (단, c > a,b)
 */
public class Main {
    public static final int SIZE = 3;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[SIZE];

        do {
            for(int i=0; i<SIZE; i++) {
            arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            int a = arr[0];
            int b = arr[1];
            int c = arr[2];

            if(c != 0) {
                if(c <= b) System.out.println("wrong");
                else if(Math.pow(c,2) == Math.pow(a,2) + Math.pow(b,2)) System.out.println("right");
                else System.out.println("wrong");
            }
        } while(arr[0] != 0 && arr[1] != 0 && arr[2] != 0);

    }
}
