import java.util.*;
public class sumOfEvenandOdd {
    public static void main(String[] args) {
        int sumOfEven = 0;
        int sumOfOdd = 0;
        char choice;
        int number;
        System.out.println("--sum of even and sum of odds--");       
        
        do{
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a number");
            number = sc.nextInt();

            if(number % 2 == 0){
                sumOfEven = sumOfEven + number;
            }else{
                sumOfOdd = sumOfOdd + number;
            }
            System.out.println("do you want to continue? (y/n)");
            choice = sc.next().charAt(0);
        }while(choice == 'y' || choice == 'Y');

        System.out.println("Sum of evens is:"+ sumOfEven);
        System.out.println("Sum of odds is:"+ sumOfOdd);
    }
}
