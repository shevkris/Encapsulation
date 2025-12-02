package ru.stepup.payments;

import ru.stepup.payments.Fraction;
import ru.stepup.payments.Summa;

public class Main {
    public static void main(String[] args) {

        System.out.println("1. Первое выражение:");
        Number[] expr1 = {2, new Fraction(3, 5), 2.3};

        Summa.printSum("2 + 3/5 + 2.3", expr1);

        System.out.println("2. Второе выражение:");
        Number[] expr2 = {3.6, new Fraction(49, 12), 3, new Fraction(3, 2)};

        Summa.printSum("3.6 + 49/12 + 3 + 3/2", expr2);

        System.out.println("3. Третье выражение:");
        Number[] expr3 = {new Fraction(1, 3), 1};

        Summa.printSum("1/3 + 1", expr3);

    }
}