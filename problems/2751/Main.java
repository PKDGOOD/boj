import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Integer> list = new ArrayList<>();
        for(int i=0; i<n; i++) {
            list.add(sc.nextInt());
        }
        list.sort((a,b) -> a.compareTo(b));

        StringBuilder sb = new StringBuilder();
        for(int v : list) {
            sb.append(v).append("\n");
        }
        System.out.print(sb.toString());
    }
}
