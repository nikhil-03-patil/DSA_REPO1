import java.util.*;
public class whileLoop1 {
    public static void main(String[] args) {
        int i = 1;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a range: ");
        int range = sc.nextInt();

        while(i<=range){
            System.out.println("the number are: "+i);
            i++;
        }
    }
}
