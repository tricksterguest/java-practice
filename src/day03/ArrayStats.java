package day03;

public class ArrayStats {
    public static void main(String[] args) {
        int[] days = {12, 5, 31, 8, 27, 19, 3, 45, 22};
        System.out.println("Max: " + findMax(days));
        System.out.println("Min: " + findMin(days));
        System.out.println("Sum: " + sumDays(days));
        System.out.printf("Average days: %.2f%n", averageDays(days));
        System.out.println("Overdue > 20: " + countOverdue(days, 20));   // 4
        System.out.println("Overdue (default 30): " + countOverdue(days)); // 2
    }

    public static int findMax(int[] numbers) {
        int max = numbers[0];
        for (int day : numbers) {
            if (day > max) {
                max = day;
            }
        }
        return max;
    }

    public static int findMin(int[] numbers) {
        int min = numbers[0];
        for (int day : numbers) {
            if (day < min) {
                min = day;
            }
        }
        return min;
    }

    public static int sumDays(int[] numbers) {
        int sum = 0;
        for (int i : numbers) {
            sum += i;
        }
        return sum;
    }

    public static double averageDays(int[] numbers) {
        return (double) sumDays(numbers) / numbers.length;
    }

    public static int countOverdue(int[] numbers, int limit) {
        int count = 0;
        for (int i : numbers) {
            if (i > limit) {
                count += 1;
            }
        }
        return count;
    }

    public static int countOverdue(int[] numbers) {
        return countOverdue(numbers, 30);
    }
}
