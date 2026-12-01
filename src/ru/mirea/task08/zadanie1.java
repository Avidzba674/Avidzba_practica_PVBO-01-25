package ru.mirea.task08;

import java.util.Scanner;

public class zadanie1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = sc.nextInt();

        printSequence(1, n, 0);
        System.out.println();
    }

    static void printSequence(int i, int n, int count) {
        if (count >= n) {
            return;
        }

        int repeats = Math.min(i, n - count);
        for (int k = 0; k < repeats; k++) {
            System.out.print(i + " ");
        }

        printSequence(i + 1, n, count + repeats);
    }
}