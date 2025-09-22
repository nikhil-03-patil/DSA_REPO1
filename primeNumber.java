import java.util.*;
public class primeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number: ");
        int num = sc.nextInt();
        boolean flag = true; //assuming the number is prime 
        for(int i =2; i<=num-1; i++){
            if(num%i==0){
                flag = false;  //states that the number is not prime if it is divisible by any number between 2 and num-1
            }
        }
        if(flag==true){
            System.out.println(num+" is a prime number");
        }else{
            System.out.println(num+" is not a prime number");
        }
    }
}