package kz.kaznu.nursultan;

import java.util.Scanner;

public class mainApp {
    public static void main(String[] args) {

//      printWheelOfFortune();
//      guessWord();
    }


    public static void printWheelOfFortune() {
        Scanner scanner = new Scanner(System.in);
        String aiWord = "apple";
        char[] aiWordArray = aiWord.toCharArray();
        boolean[] mask = new boolean[aiWordArray.length];
        printWheelOfFortune(aiWordArray, mask);
        while (true) {
            String answer = scanner.next();
            if (answer.length() == 1) {
                for (int i = 0; i < aiWordArray.length; i++) {
                    if (aiWordArray[i] == answer.charAt(0)) {
                        mask[i] = true;
                    }
                }
            } else {
                if (answer.equals(aiWord)) {
                    System.out.println("Правильно! Ответ: " + answer);
                    break;
                } else {
                    System.out.println("Не угадали");
                }
            }
            printWheelOfFortune(aiWordArray, mask);
        }
    }


    public static void printWheelOfFortune(char[] word, boolean[] mask) {
        for (int i = 0; i < word.length; i++) {
            if (mask[i]) {
                System.out.print(word[i]);
            } else {
                System.out.print("*");
            }
        }
        System.out.println();
    }

    public static void guessWord() {
        Scanner scanner = new Scanner(System.in);
        String[] words = {"apple", "pineapple", "orange", "pear", "mango", "banana", "bread", "cheese"};
        String aiWord = words[(int) (Math.random() * words.length)];
        System.out.println("Игра началась, компьютер загадал слово");
        boolean superEasy = true;
        while (true) {
            System.out.println("Введите ваш ответ");
            String answer = scanner.next();
            if (answer.equals(aiWord)) {
                System.out.println("Победа");
                break;
            }
            char[] aiWordArray = aiWord.toCharArray();
            char[] answerArray = answer.toCharArray();
            if (!superEasy) {
                int counter = 0;
                for (int i = 0; i < Math.min(aiWordArray.length, answerArray.length); i++) {
                    if (aiWordArray[i] == answerArray[i]) {
                        counter++;
                    }
                }
                System.out.println("Не угадали. Букв на своих местах: " + counter);
            } else {
                for (int i = 0; i < 20; i++) {
                    if (i < Math.min(aiWordArray.length, answerArray.length) && aiWordArray[i] == answerArray[i]) {
                        System.out.print(answerArray[i]);
                        continue;
                    }
                    System.out.print("*");
                }
                System.out.println();
            }
        }
        System.out.println("Игра завершена");
    }


}
