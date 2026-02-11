public class PrintPrimes {
    public static boolean isPrime(int theNum) {
        for (int divisor = 2; divisor <= theNum - 1; divisor++) {
            if(theNum % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main (String[] args) {
        for (int num = 1; num <= 100; num++) {
            if (isPrime(num)) {
                System.out.print(num + " ");
            }
        }
    }
}