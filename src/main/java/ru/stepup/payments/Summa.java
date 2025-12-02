package ru.stepup.payments;

public class Summa {

    public static double sumAll(Number[] numbers) {
        double sum = 0.0;
        for (Number num : numbers) {
            sum += num.doubleValue();
        }
        return sum;
    }

    public static void printSum(String expression, Number... numbers) {
        System.out.print(expression + " = ");

        // Выводим слагаемые
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(formatNumber(numbers[i]));
            if (i < numbers.length - 1) {
                System.out.print(" + ");
            }
        }

        double result = sumAll(numbers);
        System.out.printf(" = %.4f%n", result);
    }

    private static String formatNumber(Number num) {
            return num.toString();
    }
}
