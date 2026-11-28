package day03;

import java.util.Arrays;

public class ArrayReverse {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("Исходный: " + Arrays.toString(numbers));
        System.out.println("Развёрнутый: " + Arrays.toString(reverseCopy(numbers)));
        System.out.println("Исходный: " + Arrays.toString(numbers));
        reverseInPlace(numbers);
        System.out.println("После reverseInPlace: " + Arrays.toString(numbers));
        System.out.println("Исходный развернутый список: " + Arrays.toString(numbers));

        int[] six = {1, 2, 3, 4, 5, 6};
        reverseInPlace(six);
        System.out.println("Шесть элементов: " + Arrays.toString(six));   // [6, 5, 4, 3, 2, 1]
    }


    public static int[] reverseCopy(int[] numbers) {
        int[] reversedNumbers = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            reversedNumbers[numbers.length - 1 - i] = numbers[i];
        }
        return reversedNumbers;
    }

    public static void reverseInPlace(int[] numbers) {
        for (int i = 0; i < numbers.length / 2; i++) {
            int j = numbers.length - 1 - i;
            int temp = numbers[i];
            numbers[i] = numbers[j];
            numbers[j] = temp;
        }
    }
}
