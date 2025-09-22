public class PrimeNumberFunction {
    public static boolean isPrime(int n){

    //corner case
    if(n==2){
        return true;
    }
        for(int i=2;i<=n-1;i++){    // loop from 2 to n-1 . for optimized approach we can loop till math.sqrt(n)
            if(n%i==0){             // if n is divisible by i, it is not a prime number
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println(isPrime(2));
    }
}


