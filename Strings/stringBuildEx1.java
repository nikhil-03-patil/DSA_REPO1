public class stringBuildEx1 {
    public static String stringbuild(String str){
        StringBuilder sb = new StringBuilder(""); // empty string builder
        char ch = Character.toUpperCase(str.charAt(0)); // first character to upper case
        sb.append(ch); // append first character to string builder
        for(int i=1;i<str.length();i++){ // loop from second character to end
            if(str.charAt(i) == ' ' && i<str.length()-1){ // if space and not last character
                sb.append(str.charAt(i)); // append space to string builder
                i++; // increment i to skip next character
                sb.append(Character.toUpperCase(str.charAt(i))); // append next character to upper case

            }else{
                sb.append(str.charAt(i)); // append character to string builder
            }
        }

        return sb.toString(); // return string builder as string
    }
    public static void main(String[] args) {
        String str = "hi i am nikhil patil";
        System.out.println(stringbuild(str));
    }
}
