public class Methods {

    /////Practice creating methods/////

    // In: a number n
    // Out: a True if n is prime, Fals if not prime
    // Assumes: anything less than 2 returns False

    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // In: parameters are two numbers a and b
    // Out: greatest common factor between the two
    // Assumes: both a and b are positive integers greater than 0. 

    static int gcf(int a, int b) {
        int smaller;
        if (a < b) {
            smaller = a;
        } else if (a > b) { 
            smaller = b;
        } else {
            return a;
        }
        for (int i = smaller; i >= 1; i--) {
            if (a % i == 0 && b % i == 0) {
                return i;
            }
        }
        return 1;
    }   

    // In: parameters are two numbers a and b
    // Out: least common multiple between the two
    // Assumes: both a and b are positive integers

    static int lcm(int a, int b) {
        int common = gcf(a, b);
        return ((a/common) * b);
    }




    public static void main(String[] args) {
        System.out.println(isPrime(9));
        System.out.println(isPrime(121));
        System.out.println(isPrime(13));
        System.out.println(gcf(102,17));
        System.out.println(lcm(100000, 100000));
    }

}
