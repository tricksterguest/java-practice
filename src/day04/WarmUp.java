package day04;

public class WarmUp {
    public static void main(String[] args) {
        System.out.println(sumOfDigits(1234));
        System.out.println(factorial(5));
        System.out.println(fibonacci(5));
        System.out.println(isPalindrome("level"));
        System.out.println(isPrime(1));
    }

    public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }


    public static int sumOfDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    public static long factorial(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        int prev = 0;
        int curr = 1;
        for (int i = 1; i < n; i++) {
            int next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public static boolean isPalindrome(String word) {
        String lower = word.toLowerCase();
        for (int i = 0; i < lower.length() / 2; i++) {
            int j = lower.length() - 1 - i;
            if (lower.charAt(i) != lower.charAt(j)) {
                return false;
            }
        }
        return true;
    }
}