public class Primes {
    public static void main(String[] args) {
    if (args.length == 0) {
            return;
        }

        int limit = Integer.parseInt(args[0]); 
        int[] result = Prime1(limit); 
        int primeCount = result.length;
        
        
        System.out.println("Prime numbers up to " + limit + ":");
        
        
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }
        
        
        double percentage = (double) primeCount / limit * 100;
        
        long roundedPercentage = Math.round(percentage); 
    System.out.println("There are " + primeCount + 
                       " primes between 2 and " + limit + 
                       " (" + roundedPercentage + "% are primes)");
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