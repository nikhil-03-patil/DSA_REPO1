public class halfPyramidPattern {
    public static void main(String[] args) {
        int n=4;
        for(int line=1; line<=n; line++){   //outer loop for number of lines
            for(int num=1; num<=line; num++){  // inner loop for printing numbers
                System.out.print(num);  // print the number itself of the current line
            }
            System.out.println();
        }
    }
}
