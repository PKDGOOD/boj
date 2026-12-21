import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StringBuilder sb = new StringBuilder();
        while(sc.hasNext()) {
            String name = sc.next();
            int age = sc.nextInt();
            int weight = sc.nextInt();

            if(name.equals("#")) {
                break;
            }

            sb.append(name + " ");
            if(age > 17 || weight >= 80) {
                sb.append("Senior\n");
            } else {
                sb.append("Junior\n");
            }
        }

        System.out.print(sb.toString());
    }
}
