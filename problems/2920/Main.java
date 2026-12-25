import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String answer = "";

        int[] arr = new int[9];
        for(int i=1; i<=8; i++) {
            arr[i] = sc.nextInt();
        }
        if(arr[1] == 1) {
            boolean result = true;
            for(int i=1; i<=8; i++) {
                if(arr[i] != i) {
                    result = false;
                    break;
                }
            }
            if(result) {
                System.out.print("ascending");
                return;
            }        
        }

        if(arr[1] == 8) {
            boolean result = true;
            for(int i=1; i<=8; i++) {
                if(arr[i] != (9-i)) {
                    result = false;
                    break;
                }
            }
            if(result) {
                System.out.print("descending");
                return;
            }        
        }
        

        System.out.print("mixed");
    }
}
