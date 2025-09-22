public class javaBasic2 {
    public static void main(String[] args) {
        int x=2,y=5;
        int exp1 = (x*y/x);
        int exp2 = (x* (y/x));  //first parenthesis is evaluated
        System.out.println(exp1);
        System.out.println(exp2);

    //conditional staements part.
        if(x>y){
            System.out.println("x is greater than y");
        }
        else{
            System.out.println("y is greater than x");
        }

    }
}
