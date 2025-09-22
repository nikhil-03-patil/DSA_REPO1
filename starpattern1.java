public class starpattern1 {
    public static void main(String[] args) {
        for(int line = 1; line<=5; line++){  //for loop to print 4 lines . outer loop
            for(int j = 1; j<=line; j++){  //for loop to print stars. inner loop
                System.out.print("*");
            }
            System.out.println();  // to move to next line
        }
    }
}
