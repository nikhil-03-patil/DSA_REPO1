public class invertedHalfPyramNumbers {
    public static void main(String[] args) {
        // for(int line=5;line>=1;line--){
        //     for(int j=1;j<=line;j++){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }
        for(int line=1;line<=5;line++){
            for(int j=1;j<=5-line+1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
