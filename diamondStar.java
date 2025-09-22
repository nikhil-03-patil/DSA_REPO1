public class diamondStar {
    public static void main(String[] args) {
        int  n=5;
        //upper half
        for(int line=1;line<=n;line++){
            //space
            for(int space = 1; space<=n-line;space++){
                System.out.print(" ");
            }
            //star 
            for(int j=1; j<=(2*line)-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }


        //lower half
        for(int line=n;line>=1;line--){
            //space
            for(int space = 1; space<=n-line;space++){
                System.out.print(" ");
            }
            //star 
            for(int j=1; j<=(2*line)-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
