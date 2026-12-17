import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        // Set에 입력하면서 자연스럽게 중복 제거
        Set<String> set = new HashSet();
        for(int i=0; i<n; i++) {
            set.add(sc.next());
        }

        // Set에는 정렬 기능이 없으므로 List로 변경하면서 조건에 맞게 정렬
        List<String> list = new ArrayList<>(set);
        list.sort((a,b) -> {
            if(a.length() != b.length()) return Integer.compare(a.length(), b.length());
            else return a.compareTo(b);
        });

        for (String item : list) {
            System.out.println(item);
        }
    }
}
