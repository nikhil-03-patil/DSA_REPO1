public class butterflyStarPaattern {
    public static void butterfly(int n){
        //1st half
        for(int line=1;line<=n;line++){

            //stars
            for(int j=1;j<=line;j++){
                System.out.print("*");
            }
            //space
            for(int space=1; space<=(2*(n-line)); space++){
                System.out.print(" ");
            }
            //stars
            for(int j=1;j<=line;j++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int line=n;line>=1;line--){

            //stars
            for(int j=1;j<=line;j++){
                System.out.print("*");
            }
            //space
            for(int space=1; space<=(2*(n-line)); space++){
                System.out.print(" ");
            }
            //stars
            for(int j=1;j<=line;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        butterfly(5);
    }
}
