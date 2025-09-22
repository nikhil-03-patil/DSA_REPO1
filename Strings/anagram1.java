import java.util.Arrays;

public class anagram1 {
    public static boolean isAnagram(String str1, String str2) {
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        if(str1.length() != str2.length()){
            return false;
        }

        //character array
        char[] ch1 = str1.toCharArray();
        char[] ch2 = str2.toCharArray();

        Arrays.sort(ch1); //sort the first string
        Arrays.sort(ch2); //sort the second string
        return Arrays.equals(ch1, ch2); //returns true if both arrays are equal
    }
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "creeps";
        if(isAnagram(str1, str2)){
            System.out.println(str1 + " and " + str2 + " are anagrams");
        }else{
            System.out.println(str1 + " and " + str2 + " are not anagrams");
        }
    }
}
