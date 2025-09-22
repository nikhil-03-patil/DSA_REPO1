import java.util.*;
public class functionExample {
    public static int calcSum(int a, int b){  // formal parameter
        int sum = a + b;
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.println("Enter second number: ");
        int num2 = sc.nextInt();
        int sum = calcSum(num1, num2);   //arguments or actual parameters
        System.out.println("Sum of two numbers is: " + sum);
        sc.close();
    }
}
