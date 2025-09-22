import java.util.*;
public class switchCaseCalc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number 1: ");
        int num1 = sc.nextInt();
        System.out.println("Enter a number 2: ");
        int num2 = sc.nextInt();
        System.out.println("enter your choice of operation: ");
        String choice = sc.next();
        double result;
        switch (choice){
            case "add": 
            result = num1 + num2;
            System.out.println("addition is:" + result);
            break;

            case "sub": 
            result = num1 - num2;
            System.out.println("subtraction is:" + result);
            break;

            case "multiply":
            result = num1 * num2;
            System.out.println("multiplication is:" + result);
            break;

            case "division":
            result = num1/num2;
            System.out.println("division is:" + result);
            break;

            case "mod":
            result = num1 % num2;
            System.out.println("modulus is:" + result);
            break;

            default:
            System.out.println("wrong choice! select correct");
        }


        if(num1>0){
            System.out.println("num1 is positive");
        } else
        {
            System.out.println("num1 is negative");
        }

    }
}
