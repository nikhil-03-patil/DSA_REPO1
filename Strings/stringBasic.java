import java.util.*;
public class stringBasic {
    public static void printLetters(String fullName){
        for(int i=0;i<fullName.length();i++){
            System.out.print(fullName.charAt(i)+" ");
        }
    }
    public static void main(String[] args) {
        String name = "Nikhil";
        System.out.println("name is:"+name);
        char[] ch = {'a','b','c','d'};  // character array 
        System.out.println(ch[0]);
        for(char s:ch){  // enhanced for loop
            System.out.print(s+" ");
    }

    Scanner sc = new Scanner(System.in);
    // System.out.println("\nEnter your fullname");
    // String Name = sc.nextLine();
    // System.out.println("Your name is: "+Name);
    // System.out.println("length of string is:"+Name.length()); // length of string

    // String str = new String("hello world");
    // System.out.println(str);

    //concatenation
    // String s1 = "hello";
    // String s2 = "world";
    // System.out.println(s1 + " " + s2);

    // //charAt() method
    // String s3 = "java";
    // System.out.println(s3.charAt(2));
    // String firstName = "Nikhil";
    // String lastName = "12345";
    // String fullName = firstName + " " + lastName;
    // printLetters(fullName);
    // System.out.println(firstName.substring(1, 4));


    // String s4 = "java";

    // String s6 = new String("java");
    // if(s4.equals(s6)){
    //     System.out.println("both are equal");
    // }else{
    //     System.out.println("both are not equal");
    // }


    StringBuilder sb = new StringBuilder("java");
    sb.append(" programming");
    System.out.println(sb.length());
    

    String str = "ApnaCollege";
    System.out.println(str.replace('l', 'z'));

    String str1 = "ApnaCollege";
    String str2 = "NikhilPatil";
    String str3 = "ApnaCollege";
    System.out.println(str1.equals(str2) + " " + str1.equals(str3));
}
}
