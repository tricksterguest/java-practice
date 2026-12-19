package day07;

public class WarmUp07 {
    public static void main(String[] args) {
        System.out.println(reverseString("Заявка"));
        System.out.println(countDigits(1052));
        System.out.println(isPalindrome("abba"));
    }

    public static String reverseString(String s) {
        String result = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            result = result + s.charAt(i);
        }
        return result;
    }

    public static int countDigits(int number) {
        if (number == 0) {
            return 1;
        }
        int count = 0;
        while (number > 0) {
            number /= 10;
            count++;
        }
        return count;
    }

    public static boolean isPalindrome(String text) {
        String lower = text.toLowerCase();
        for (int i = 0; i < lower.length() / 2; i++) {
            int last = lower.length() - 1 - i;
            if (lower.charAt(i) != lower.charAt(last)) {
                return false;
            }
        }
        return true;
    }
}


//Шалаш
//нужно взять 1 символ затем из длины вычесть индекс данного символа
//0 и 4
//1 и 3
//
//4-0
//4-1
//4-2
//
//сразу разделить длину слова надвое

