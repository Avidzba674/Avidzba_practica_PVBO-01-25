package ru.mirea.task08;

import java.util.Scanner;

public class zadanie3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите A и B (каждое с новой строки):");
        int a = sc.nextInt();
        int b = sc.nextInt();

        printRange(a, b);
        System.out.println();
    }

    static void printRange(int current, int target) {
        System.out.print(current + " ");

        if (current == target) {
            return;
        }
        int step = (current < target) ? 1 : -1;
        printRange(current + step, target);
    }
}