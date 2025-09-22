public class zero_one_triangle {
        public static void zero_one(int n){
        for(int line = 1; line<=n;line++){
            for(int j=1;j<=line;j++){
                if((line+j)%2 == 0){ //even
                    System.out.print("1");

                    }else{   //odd
                        System.out.print("0");
                    }
        }
        System.out.println();
    }
}

public static void main(String[] args) {
        zero_one(5);
}
}
