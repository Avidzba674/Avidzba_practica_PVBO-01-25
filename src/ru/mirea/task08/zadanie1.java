package ru.mirea.task08;

import java.util.Scanner;

public class zadanie1 { // числа n повторяются n раз
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = sc.nextInt();

        print(n, 1, 0);
        System.out.println();
    }

    static void print(int n, int num, int printed) {
        print(n, num, printed, 0);
    }

    static void print(int n, int num, int printed, int count) {
        if (count >= n) {
            return;
        }
        System.out.print(num + " ");
        if (printed + 1 == num) {
            print(n, num + 1, 0, count + 1);
        } else {
            print(n, num, printed + 1, count + 1);
        }
    }
}