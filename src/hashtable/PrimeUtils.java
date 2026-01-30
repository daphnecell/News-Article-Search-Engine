package hashtable;

public class PrimeUtils  {

    public static int nextPrime(int x){
        if (x<=2){
            return 2;
        }
        int n = x;
        if (n % 2 == 0) n++;
        while (!isPrime(n)) {
            n += 2;
        }
        return n;
    }

    public static boolean isPrime(int x){
        if (x<= 1){return false;}
        else if  (x==2){return true;}
        else if (x%2==0){return false;}
        else {
            for (int i = 3; i * i <= x; i += 2) {
                if (x % i == 0) return false;
            }
        }
        return true;
    }
}
