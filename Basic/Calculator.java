//calculator 
import java.util.Scanner;

public class Calculator {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int ans = 0;
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();

        System.out.println("Enter the operator:");

        while(true) {
            char op = sc.next().trim().charAt(0);

            if(op == 'x' || op == 'X') {
                break;
            }

            if(op == '+') {
                ans = n1 + n2;
            }
            else if(op == '-') {
                ans = n1 - n2;
            }
            else if(op == '*') {
                ans = n1 * n2;
            }
            else if(op == '/') {
                if(n2 != 0) {
                    ans = n1 / n2;
                }
                else {
                    System.out.println("Cannot divide by zero");
                    continue;
                }
            }
            else if(op == '%') {
                if(n2 != 0) {
                    ans = n1 % n2;
                }
                else {
                    System.out.println("Cannot divide by zero");
                    continue;
                }
            }
            else {
                System.out.println("Invalid operator");
                continue;
            }

            System.out.println(ans);
        }
    }
}
