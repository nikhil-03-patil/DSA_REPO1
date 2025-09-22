import java.util.*;
public class leapyear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a year");
        int year = sc.nextInt();
        boolean isleapyear;

        if(year%4==0){
            if(year%100==0){
                if(year%400==0){
                    isleapyear = true;
                }
                else{
                    isleapyear=false; //if divisible by 100, but not by 400
                } 
                
              }else{
                isleapyear=true;  //100
              }
        } else{
                isleapyear=false; //4
             }  

             if(isleapyear){
                System.out.println(year + "is a leap year");
             }else{
                System.out.println(year + " is not a leap year.");
             }
    }
       
    }
