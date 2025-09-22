public class characterPattern {
    public static void main(String[] args) {
        int n=4;
        char ch = 'A';  // 'A' is a character
        for( int line=1; line<=n; line++ ) {  //for loop to print the lines
            for(int j=1; j<=line; j++){       //inner for loop to print the pattern
                System.out.print(ch);  
                ch++;  // increment the character by 1
            }
            System.out.println();
    }


    // for(int line=1; line<=n;line++){
    //     char ch = 'A';    // decalared inside innner loop
    //     for(int j = 1; j<=line;j++){
    //         System.out.print(ch);
    //         ch++;
    //     }
    //         System.out.println();
    // }
    }
}

