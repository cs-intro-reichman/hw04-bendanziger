public class Primes {
    public static void main(String[] args) {
    int limit = Integer.parseInt(args[0]); 
        
        int[] result = Prime1(limit); 
        
        System.out.print("Primes up to " + limit + ": [");

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i]);
            
            if (i < result.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
}
    
    public static int[] Prime1(int n){
    boolean[] isPrime = new boolean[n + 1];
    for (int i = 0; i <= n; i++) {
    isPrime[i] = true;
     }
   isPrime[0] = false;
   isPrime[1] = false;
   for(int p = 2; p*p<=n; p++){
    if(isPrime[p] == true){
        for (int j = p * p; j <= n; j = j + p) {
        isPrime[j] = false;
    }
}
   }
    int primeCount = 0;
    for (int i = 2; i <= n; i++) {
    if (isPrime[i]) {
        primeCount++;
    }
    }
    
    int[] primesArray = new int[primeCount];
    int index = 0; 
    for (int i = 2; i <= n; i++) {
    if (isPrime[i]) {
        primesArray[index] = i; 
        
        index++; 
    }
}
   return primesArray;
    }
}