import java.util.*;
/**
 * 소수 구하는 수학공식이 있나?
 * 
 * 1과 자신 이외의 수로 나눌 수 없으면 소수인데, 1부터 자신까지 모든 수로 나눠보면서 나머지 있냐없냐 따져보는게 가장 단순한 접근.
 * 1,000 이하의 자연수가 최대 100개까지 주어지니까, 최대 경우의 수인 경우에도 100,000번이라 문제 없을 듯
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int cnt = 0;
        for(int i=0; i<n; i++) {
            int num = sc.nextInt();

            List<Integer> list = new ArrayList<>();
            int idx = 1;
            while(idx <= num) {
                if(num % idx == 0) list.add(idx);    
                idx++;
            }
            if(list.size() == 2) cnt++;
        }
        System.out.print(cnt);
    }
}
