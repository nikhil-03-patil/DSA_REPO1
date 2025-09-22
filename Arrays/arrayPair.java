public class arrayPair {
    public static void ArrPair(int numbers[]){
        int totalPairs=0;   // Variable to count the number of pairs
        for(int i=0;i<numbers.length;i++){  // for loop to iterate through the array
            int curr = numbers[i];  // current number in the array
            for(int j = i+1; j<numbers.length;j++){  // inner loop to compare with the rest of the array
                System.out.print("(" + curr + "," + numbers[j] + ") ");  // print the pair
                totalPairs++; // increment the total pairs counter
            }
                System.out.println();
        }
        System.out.println("total pairs: " + totalPairs);

    }
    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,10};
        ArrPair(numbers);
    }
}
