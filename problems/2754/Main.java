import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String str = new Scanner(System.in).nextLine();

        double result = 0.0;
        if(str.charAt(0) != 'F') {
            switch(str.charAt(0)) {
                case 'A' : 
                    result += 1.0;
                case 'B' : 
                    result += 1.0;
                case 'C' : 
                    result += 1.0;
                case 'D' : 
                    result += 1.0;
            }
            if(str.charAt(1) == '+') {
                result += 0.3;
            } else if(str.charAt(1) == '-'){
                result -= 0.3;
            }
        }

        System.out.println(result);
    }
}
