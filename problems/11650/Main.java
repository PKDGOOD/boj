import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
    
        int[][] arr = new int[n][2];
        for(int i=0; i<n; i++) {
            int[] row = new int[2];
            row[0] = sc.nextInt();
            row[1] = sc.nextInt();
            arr[i] = row;
        }

        Arrays.sort(arr, (a,b) -> {
            if(a[0] == b[0]) return Integer.compare(a[1], b[1]);
            return Integer.compare(a[0], b[0]);
        });

        for(int[] o : arr) {
            System.out.println(o[0] + " " + o[1]);
        }
    }
}
