import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int[] s = new int[21];

        int m = sc.nextInt();
        StringBuilder sb = new StringBuilder();    
        for(int i=0; i<m+1; i++) {
            String line = sc.nextLine();
            String cmd = line.split(" ")[0];
            int x = 0;
            if(line.split(" ").length > 1) {
                x = Integer.parseInt(line.split(" ")[1]);
            }

            switch(cmd) {
                case "add": 
                    s[x] = 1;
                    break;
                case "remove":
                    s[x] = 0;
                    break;
                case "check":
                    if(s[x] == 1) sb.append(1 + "\n");
                    else sb.append(0 + "\n");
                    break;
                case "toggle":
                    if(s[x] == 1) s[x] = 0;
                    else s[x] = 1;
                    break;
                case "all":
                    for(int t=0; t<21; t++) {
                        s[t] = 1;
                    }
                    break;
                case "empty":
                    for(int t=0; t<21; t++) {
                        s[t] = 0;
                    }
                    break;
            }
        }
        System.out.println(sb.toString());
    }
}
