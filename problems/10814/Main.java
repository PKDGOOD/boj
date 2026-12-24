import java.util.*;

public class Main {
    static class User {
        int idx;
        int age;
        String name;

        public User(int idx, int age, String name) {
            this.idx = idx;
            this.age = age;
            this.name = name;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<User> list = new ArrayList<>();
        for(int i=0; i<n; i++) {
            User user = new User(i, sc.nextInt(), sc.next());
            list.add(user);
        }

        list.sort((a,b) -> {
            if(a.age == b.age) return Integer.compare(a.idx, b.idx);
            return Integer.compare(a.age, b.age);
        });

        for(User o : list) {
            System.out.println(o.age + " " + o.name);
        }
    }
}
