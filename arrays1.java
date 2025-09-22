import java.util.*;
public class arrays1 {
    public static void update( int marks[]){
        for(int i=0; i<marks.length; i++) {  // for loop to access each element in the array. VERY IMPORTANT.
            marks[i] = marks[i] + 1;  //updates the value of each element in the array by adding 1 to it.
        }
    }
     public static void main(String[] args) {
        int marks[] = {96,97,98}; // array of integers
        update(marks);
        // print marks
        System.out.println("after update: ");
        for(int i=0;i<marks.length;i++){
            System.out.print(marks[i]+" ");
        }
        System.out.println();
    }
}
