public class productFunction {
    public static int product(int num1, int num2){
        int c = num1 * num2;
        return c;

    }
    public static void main(String[] args) {
        int a = 3;
        int b = 5;
        System.out.println("product of a and b is: " + product(a, b));
        int prod = product(10, 20);
        System.out.println("new product of a and b is: " + prod);
    }
}
