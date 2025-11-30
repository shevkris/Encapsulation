package ru.stepup.payments;

import java.util.Arrays;

public class Student {
    private String name;
    private int[] grades;
    private int count;

    public Student(String name) {
        this.name = name;
        this.grades = new int[10];
        this.count = 0;
    }

    public Student(String name, int[] initialGrades) {
        this.name = name;
        this.grades = new int[Math.max(initialGrades.length, 10)];
        this.count = 0;
        for (int grade : initialGrades) {
            addGrade(grade);
        }
    }

    public void addGrade(int grade) {
        if (grade < 2 || grade >5){
            throw new IllegalArgumentException("Оценка должна быть в диапазоне от 2 до 5");
        }
        if (count>=grades.length) {
            int[] newGrades = new int[grades.length * 2];
            System.arraycopy(grades, 0, newGrades, 0, grades.length);
            grades = newGrades;
        }
        grades[count++] = grade;
    }

    public String getName() {
        return name;
    }
    public int[] getGrades() {
        int[] result = new int[count];
        System.arraycopy(grades, 0, result, 0, count);
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(":[");
        for (int i = 0; i < count; i++) {
            sb.append(grades[i]);
            if (i < count - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
