import java.util.*;
public class MultipleOf10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // do{
        //     System.out.println("enter number");
        //     int num = sc.nextInt();
        //     if(num % 10 == 0){
        //         System.out.println(num + " is a multiple of 10");
        //         break;
        //     }
        // }while(true);


        do{
            System.out.println("enter number");
            int x = sc.nextInt();
            if(x%10 == 0){
                continue;
            }
            System.out.println("number was:" + x);
        }while(true);


        //using while loop
        // while(true){
        //     System.out.println("enter number");
        //     int num = sc.nextInt();
        //     if(num % 10 == 0){
        //         System.out.println(num + " is a multiple of 10");
        //         break;
        //     }
        // }
        // System.out.println("out of the loop");


    }
}
