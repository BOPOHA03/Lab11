package org.example;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    /**
     * Определить множество на основе множества целых чисел.
     * Создать методы для определения пересечения и объединения множеств
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ввод первого множества
        System.out.println("Введите целые числа для первого множества (через пробел):");
        Set<Integer> set1 = readSet(scanner);
        System.out.println("Первое множество: " + set1);

        // Ввод второго множества
        System.out.println("Введите целые числа для второго множества (через пробел):");
        Set<Integer> set2 = readSet(scanner);
        System.out.println("Второе множество: " + set2);

        // Пересечение
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        System.out.println("Пересечение множеств: " + intersection);

        // Объединение
        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        System.out.println("Объединение множеств: " + union);

        System.out.println("\nРазработчик: Парамонов С.В.");
        System.out.println("Дата получения: 18.04.2026");
        System.out.println("Дата сдачи: 03.05.2026");
    }

    private static Set<Integer> readSet(Scanner scanner) {
        Set<Integer> set = new HashSet<>();
        String line = scanner.nextLine();
        // Разбиваем строку по пробелам
        String[] parts = line.split("\\s+");
        for (String part : parts) {
            try {
                set.add(Integer.parseInt(part));
            } catch (NumberFormatException e) {
                System.out.println("Пропущен некорректный ввод: " + part);
            }
        }
        return set;
    }
}