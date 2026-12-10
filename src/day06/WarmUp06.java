package day06;

public class WarmUp06 {
    public static void main(String[] args) {
        System.out.println(countEven(new int[]{3, 8, 12, 5, 7, 10}));
        System.out.println(countChar("Заявка на получение", 'а'));
        System.out.println(countChar("ИНН", 'н'));
        System.out.println(fibonacci(10));
    }

    public static int countEven(int[] numbers) {
        int count = 0;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    public static int countChar(String text, char c) {
        String lowerText = text.toLowerCase();
        char lowerChar = Character.toLowerCase(c);
        int count = 0;
        for (int i = 0; i < lowerText.length(); i++) {
            if (lowerText.charAt(i) == lowerChar) {
                count++;
            }
        }
        return count;
    }

    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        int previous = 0;
        int current = 1;
        for (int i = 1; i < n; i++) {
            int nextNumber = previous + current;
            previous = current;
            current = nextNumber;
        }
        return current;
    }
}
