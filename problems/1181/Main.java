import java.util.*;
import java.util.stream.Collectors;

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
        List<String> list = set.stream().sorted(
            Comparator.comparingInt(String::length)
                  .thenComparing(Comparator.naturalOrder())
        ).collect(Collectors.toList());

        for (String item : list) {
            System.out.println(item);
        }
    }
}
