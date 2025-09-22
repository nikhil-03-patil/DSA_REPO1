public class starRhombus {
    public static void main(String[] args) {
        int n=5;
        for(int line=1;line<=n;line++){
            //space
            for(int space=1; space<=n-line; space++){
                System.out.print(" ");
            }
            //star
            for(int j=1; j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
