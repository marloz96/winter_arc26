public class Recursion {

    static int factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n-1);
    }

    // In: a number n
    // Out: A sum of all the individual digits in n
    // Assumes: All integers greater than 0

    static int sumDigits(int n) {
        if (n < 10) {
            return n;               // base case, needed to prevent stack overflow
        }
        return n % 10 + sumDigits(n/10);
    }

public static void main(String [] args) {
    System.out.println(factorial(12));
    System.out.println(sumDigits(48293));
}



}

