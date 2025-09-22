import java.util.*;
public class intro {
    
    public static boolean searchElement(int matrix[][], int key){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j] == key){
                    System.out.println("element present at cell:"+i+","+j);
                    return true;
                }
            }
        }
        System.out.println("key not found");
        return false;
    }
    public static void main(String[] args) {
        int matrix[][] = new int[3][3]; // 3x3 matrix declaration
        int n = matrix.length; // number of rows
        int m = matrix[0].length;  // number of columns
        Scanner sc = new Scanner(System.in);
        System.out.println("enter elements to insert into 2d array:");
        for(int i=0;i<n;i++){ // iterating over rows
            for(int j=0;j<m;j++){ // iterating over columns
                matrix[i][j] = sc.nextInt();
            }
        }


        //output
        System.out.println("2d array:");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(matrix[i][j] + " ");
            }
                    System.out.println();
        }

        //System.out.println(matrix[1][2]);  //to print the element at position (1,2)
        System.out.println("enter element to search:");
        int key = sc.nextInt();
        searchElement(matrix, key);
    }
}
