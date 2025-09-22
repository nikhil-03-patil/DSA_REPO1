public class JavaBasic
{
    public static void main(String[] args) {
        char a = 'A';
        char b = 'B';
        int c = b-a;
        System.out.println(c);
        System.out.println((int)(a));
        System.out.println((int)(b));
        // System.out.println(b-a);


        byte z =5;
        //z = z*2;// leads to lossy conversion from int to byte
        z = (byte)(z*2);  //correct approach to apply TYPE CONVERSION.
        System.out.println(z);



        int w = 5;
        int x = 3;
        int y = 4;
        int z1 = w+x+y;
        int avg = z1/3;
        System.out.println("avg is:" +avg);
        System.out.println("Area of square is:" + (w*w));


       float pencil = 10.5f;
       float pen = 20.5f;
       float eraser = 5.5f;
       float tax = 0.18f;
       float subtotal = pencil+pen+eraser;
       float taxamt = (subtotal*tax);
       System.out.println("pre amount before tax:" + subtotal);
       float totalamtwithtax = taxamt +subtotal;

       System.out.println("Total Bill is:" +totalamtwithtax);

       int $ = 10;
       System.out.println($);
    }
}