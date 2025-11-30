package ru.stepup.payments;
public class Main {
    public static void main(String[] args) {
        // Создание студента только с именем
        Student student1 = new Student("Иван Иванов");
        student1.addGrade(5);
        student1.addGrade(4);
        student1.addGrade(3);
        System.out.println(student1);

        int[] initialGrades = {5, 4, 5};
        Student student2 = new Student("Петр Петров", initialGrades);
        student2.addGrade(3);
        student2.addGrade(5);
        System.out.println(student2.toString());

    }
}