public class functionOverload {
    public static int sum(int a , int b){
        System.out.println("sum of two numbers: ");
        return a + b;
    }

    public static int sum(int a , int b , int c){
        System.out.println("sum of three numbers: ");
        return a + b + c;
    }

    public static float sum(float a , float b){
        System.out.println("sum of 2 float number:");
        return a + b;
    }
    public static void main(String[] args) {
        System.out.println("Addition of two integer numbers: " + sum(5,10));
        System.out.println("addition of three integer numbers: " + sum(10,20,30));
        System.out.println("addition of two float numbers: " + sum(5.5f,3.2f));

    }
}
