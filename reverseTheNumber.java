public class reverseTheNumber{
    public static void main(String[] args) {
        int num = 121;
        int ognum = num;  // to store original number. imp step in palindrome
        int rev = 0;
        while(num>0){
            int lastdigit = num%10; //extracts last digit of the number
            rev = (rev*10) + lastdigit; // stores the last digit in the reverse number
            num = num/10; // removes last digit from the number
        }
        System.out.println("the reversed number is:" +rev);
        if(rev == ognum){  //for palindrome
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
}
}