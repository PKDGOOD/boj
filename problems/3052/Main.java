import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[42]; // 42의 나머지계산 결과범위는 0~41

        for(int i=0; i<10; i++) {
            int n = sc.nextInt();
            arr[n%42]++;
        }

        int result = 0;
        for(int i=0; i<42; i++) {
            if(arr[i] > 0) result++;
        }
        System.out.println(result);
    }
}
