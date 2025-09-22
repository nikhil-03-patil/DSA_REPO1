import java.util.*;;
public class largestofthree {
    public static void main(String[] args) {
        int a = 10;
        int b = 25;
        int c = 6;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter student marks:");
        int marks = sc.nextInt();
        String result = (marks>33)? "PASS":"FAIL";
        System.out.println("student grade:" + result);

        if(a > b && a > c){
            System.out.println("Largest number is " + a);
        } else if( b > c){
            System.out.println("Largest number is " + b);
        }
        else
        {
            System.out.println("Largest number is " + c);
        }
    }
}
