import java.util.*;
public class funcAvgOfNum {
    public static int avg(int num1,int num2, int num3){
        int average = (num1 + num2 + num3) / 3;
        return average;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--Function to Find Average--");
        System.out.println("enter first number:");
        int a = sc.nextInt();
        System.out.println("enter second number:");
        int b = sc.nextInt();
        System.out.println("enter third number:");
        int c = sc.nextInt();

        int result = avg(a, b, c);
        System.out.println("Average of above three numbers is: " + result);

    }
}
