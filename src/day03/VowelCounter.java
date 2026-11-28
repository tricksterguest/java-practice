package day03;

public class VowelCounter {
    public static void main(String[] args) {
        System.out.println(countVowels("Заявка на получение ИНН"));
        System.out.println(countVowels("Hello World"));
        System.out.println(countVowels("ткн"));
    }

    public static int countVowels(String text) {
        String vowels = "аеёиоуыэюяaeiou";
        String lower = text.toLowerCase();
        int count = 0;
        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);            // символ номер i
            if (vowels.indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }
}