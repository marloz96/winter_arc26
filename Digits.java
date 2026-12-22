public class Digits {
    public static void main(String[] args){
        
//program exercise for adding up all values in number n
        
    int n = 157;
    int sum = 0;

    while (n > 0) {
       int lastDigit = n % 10;
        sum = sum + lastDigit;
        n = n / 10;
    }
    System.out.println(sum);
    }
}
