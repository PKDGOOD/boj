import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        for(int i=0; i<t; i++) {
            int h = sc.nextInt();
            int w = sc.nextInt();
            int n = sc.nextInt();

            int floor = 0;
            int room = 1;
            for(int x=0; x<n; x++) {
                if(floor == h) {
                    room ++;
                    floor = 1;
                } else {
                    floor ++;
                }
            }

            String answer = "";
            answer += floor;
            if(room < 10) answer += "0";
            answer += room;

            System.out.println(answer);
        }
    }
}
