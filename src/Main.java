import java.util.Scanner;

import static java.lang.Math.round;

public class Main {
    public static void main(String[] args) {
        start();
    }

    static void start() {
        double result = getResult();
        System.out.println("По текущему курсу сумма составит: " + Math.round(result * 100) / (double)100);
        start();
    }

    static double getResult() {
        System.out.println("Введите вашу сумму: ");
        Scanner scanner = new Scanner(System.in);
        int valueSum = scanner.nextInt();

        System.out.println("Выбериет нужную валюту: ");
        System.out.println("1. USD");
        System.out.println("2. EUR");

        int choiceType =scanner.nextByte();

        double result = convertCurrency(valueSum, choiceType);

        //System.out.println("По текущему курсу сумма составит: " + result);

        return result;
    }

    static double convertCurrency(int valueSum, int choiceType) {
        double rubToUsd = 0.012;
        double rubToEur = 0.011;

        switch (choiceType) {
            case 1:
                double resultUsd = valueSum * rubToUsd;
                return resultUsd;
            case 2:
                double resultEur = valueSum * rubToEur;
                return resultEur;
        }
        return 0;
    }
}
