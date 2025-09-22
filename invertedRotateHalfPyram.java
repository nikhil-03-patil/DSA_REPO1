public class invertedRotateHalfPyram {
    public static void main(String[] args) {
       for(int line=1; line<=4;line++){ //outer for loop to print 4 lines
        for(int space = 1; space<=5-line;space++){  // inner for loop to print spaces
            System.out.print(" ");
        }
        for(int j=1;j<=line;j++){   // inner for loop to print stars
            System.out.print("*");
        }
        System.out.println(); //to move to next line
       }
}
}
