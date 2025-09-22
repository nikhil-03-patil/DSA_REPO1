public class hollowRectAsterisk {
    public static void main(String[] args) {
        int line = 4;
        int cols = 5;
        for(int i=1;i<=line;i++){  //outer loop for rows
            for(int j=1; j<=cols;j++){  // inner loop for columns
                if(i == 1 || i == line || j == 1 || j == cols){  // condition for printing asterisk in form of matrix cells[i,j]
                    System.out.print("# ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
