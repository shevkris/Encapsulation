package ru.stepup.payments;

public class Main {
    public static void main(String[] args) {

        Fraction f1 = new Fraction(3, 4);
        Fraction f2 = new Fraction(5, 2);
        Fraction f3 = new Fraction(7, 3);

        System.out.println("Созданные дроби:");
        System.out.println("f1 = " + f1);
        System.out.println("f2 = " + f2);
        System.out.println("f3 = " + f3);

        System.out.println("1. intValue():");
        System.out.println("f1.intValue() = " + f1.intValue());
        System.out.println("f2.intValue() = " + f2.intValue());
        System.out.println("f3.intValue() = " + f3.intValue());

        System.out.println("\n2. doubleValue():");
        System.out.println("f1.doubleValue() = " + f1.doubleValue() );
        System.out.println("f2.doubleValue() = " + f2.doubleValue());
        System.out.println("f3.doubleValue() = " + f3.doubleValue());

        System.out.println("\n3. floatValue():");
        System.out.println("f1.floatValue() = " + f1.floatValue());
        System.out.println("f2.floatValue() = " + f2.floatValue());
        System.out.println("f3.floatValue() = " + f3.floatValue());

        System.out.println("\n4. longValue():");
        System.out.println("f1.longValue() = " + f1.longValue());
        System.out.println("f2.longValue() = " + f2.longValue());
        System.out.println("f3.longValue() = " + f3.longValue());

        System.out.println("\n5. byteValue() и shortValue():");
        System.out.println("f1.byteValue() = " + f1.byteValue());
        System.out.println("f2.shortValue() = " + f2.shortValue());
        System.out.println("f3.shortValue() = " + f3.shortValue());
    }
}