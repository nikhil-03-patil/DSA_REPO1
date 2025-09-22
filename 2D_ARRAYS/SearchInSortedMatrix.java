public class SearchInSortedMatrix {
    
    // public static boolean staircaseSearch(int matrix[][], int key){
    //     int row = 0; // starting row index
    //     int column = matrix[0].length - 1; // starting column index

    //     while(row < matrix.length && column >= 0){ // loop until we reach the end of the matrix or the column index is out of bounds
    //         if(matrix[row][column] == key){
    //             System.out.println("key is present at (" + row + "," + column + ")");
    //             return true;
    //         }
    //         else if(key < matrix[row][column]){
    //             column--;
    //         }
    //         else{
    //             row++;
    //         }
    //     }
    //     System.out.println("key is not present in the matrix");
    //     return false;
    // }

    public static boolean staircaseSearch(int matrix[][], int key){
        int row = matrix.length - 1;
        int col = 0;
        while(row < matrix.length && col >= 0){
            if(matrix[row][col] == key){
                System.out.println("key is present at (" + row + "," + col + ")");
                return true;
            }
            else if(key < matrix[row][col]){
                row--;  // if moving up then row decrements
            } else{
                col++; // if moving right then column increments
            }
        }
        System.out.println("ey is not present in the matrix");
        return false;
    }
    public static void main(String[] args) {
        int matrix[][] = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {27, 29, 37, 48},
            {32, 33, 39, 50}
        };
        int key = 33;
        System.out.println("search using TOP RIGHT APPROACH");
        staircaseSearch(matrix, key);
    }
}
