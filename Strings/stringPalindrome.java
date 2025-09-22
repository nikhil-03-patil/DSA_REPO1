
public class stringPalindrome {
    public static boolean isPalindrome(String str){
        int n= str.length();
        for(int i=0;i<n/2;i++){ // looping till n/2 because we are comparing from start and end of string. stop at mid
            if(str.charAt(i) != str.charAt(n-1-i)){  // if any pair of characters are not equal then it is not a palindrome
                return false;     
            }
        }
        return true;
    }  
    // the n-1-i is used to start from end of string and compare with start of string
    public static void main(String[] args) {
        String str = "motam";
        System.out.println(isPalindrome(str));
    }
}
