import java.util.*;
public class sumofDigits {
    public static int sumofdig(int num){
        int sum = 0;
        while(num>0){
            int lastdigit = num%10;
            sum = sum + lastdigit;
            num = num / 10;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number: ");
        int n = sc.nextInt();
        int result = sumofdig(n);
        System.out.println("sum of digits in"+n+" is:" + result);
    }
}
