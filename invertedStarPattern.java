public class invertedStarPattern {
    public static void main(String[] args) {
        for(int line=5; line>=1; line--){ //for loop to print 4 lines inverted manner.
            for(int j=1;j<=line;j++){  // for loop to print stars
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
