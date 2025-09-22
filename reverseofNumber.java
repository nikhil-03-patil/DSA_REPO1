public class reverseofNumber {
    public static void main(String[] args) {
        int num = 211203;
        while(num > 0){
            int lastDigit = num%10;  //extracts the last digit of the number
            System.out.print(lastDigit); //prints the last digit
            num = num/10; //removes the last digit from the number
        }
        System.out.println();
    }
}
