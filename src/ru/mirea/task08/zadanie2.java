package ru.mirea.task08;

import java.util.Scanner;

public class zadanie2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = sc.nextInt();

        printFrom1ToN(1, n);
        System.out.println();
    }

    static void printFrom1ToN(int current, int n) {
        if (current > n) { // базовый случай: дошли до конца
            return;
        }
        System.out.print(current + " ");
        printFrom1ToN(current + 1, n); // рекурсивный шаг
    }
}