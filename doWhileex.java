public class doWhileex {
    public static void main(String[] args) {
        int i=1;
        do{
            if(i == 3){  //example of how break is used
                break;   
            }
            System.out.println(i);
            i++;
        }while(i<=5);

        System.out.println("out of the loop");
    }
}
