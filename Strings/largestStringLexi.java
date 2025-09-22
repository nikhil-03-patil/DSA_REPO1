public class largestStringLexi {
    public static void main(String[] args) {
        String str[] = {"abc","bcd","ace","xyz","aba"};
            String largest = str[0]; // Initialize with the first string
        for(int i=1;i<str.length;i++){
            if(largest.compareTo(str[i]) < 0){ // Compare the current largest string with the current string
                largest = str[i]; // Update the largest string
            }

        }
        System.out.println(largest);
    }
}
//TIME COMPLEXITY: O(x * n) where x is the length of the longest string in the array and n is the number of strings in the array