import java.util.*;
public class incomeTaxcalc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your income");
        int income = sc.nextInt();
        int tax = 0;
        if(income < 500000){
            System.out.println("No tax applicable");
        }
        else if(income >= 500000 && income <= 1000000){
             tax = (int)(income * 0.2);
        }
        else{
             tax = (int)(income * 0.3);
        }
        System.out.println("Your tax is:" + tax);
    }
}
