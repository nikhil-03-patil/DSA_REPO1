public class hollowRhombus {
    public static void main(String[] args) {
        int n=5;
        for(int line=1;line<=n;line++){
            //space
            for(int space=1;space<=n-line;space++){
                System.out.print(" ");
            }
            //hollow rectangle
            for(int j=1; j<=n;j++){  // inner loop for columns
                if(line == 1 || line == n || j == 1 || j == n){  // condition for printing asterisk in form of matrix cells[i,j]
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }
}
