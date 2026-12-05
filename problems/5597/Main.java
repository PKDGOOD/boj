import java.util.Scanner;

/**
 * O(1)
 * 작은순 출력이면 정렬도 필요없음 
 * 전체 탐색
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[31];

        for(int i=0; i<28; i++) {
            int n = sc.nextInt();
            arr[n] = 1;
        }

        for(int i=1; i<31; i++) {
            if(arr[i] == 0) System.out.println(i);
        }
    }
}
