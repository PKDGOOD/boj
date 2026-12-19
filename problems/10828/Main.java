import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Deque<Integer> stack = new ArrayDeque<>();

        // 최대 10,000개 출력이라 시간 줄이기위해 StringBuilder 사용
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<n; i++) {       
            String cmd = sc.next();

            switch(cmd) {
                case "push" : 
                    stack.push(sc.nextInt());
                    break;
                case "pop" :
                    if(!stack.isEmpty()) {
                        sb.append(stack.pop() + "\n");
                    } else {
                        sb.append(-1 + "\n");
                    }
                    break;
                case "size" : 
                    sb.append(stack.size() + "\n");
                    break;
                case "empty" :
                    sb.append((stack.isEmpty() ? 1 : 0) + "\n");
                    break;
                case "top" :
                    if(!stack.isEmpty()) {
                        sb.append(stack.peek() + "\n");
                    } else {
                        sb.append(-1 + "\n");
                    }
                    break;
            }
        }
        System.out.print(sb.toString());
    }
}
