package org.example;


import java.util.HashSet;
import java.util.Scanner;

public class Main {

    static HashSet<String> dataBase = new HashSet<>();            // Создаём два HashSet для хранения улик пользователя и улик с базы данных
    static HashSet<String> evidence = new HashSet<>();

    public static void main(String[] args) {

        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));

        Scanner scanner = new Scanner(System.in);

        dataBase.add("Отпечаток пальца на двери");              // Добавил 3 элемента(улики) в базу данных
        dataBase.add("Отпечаток пальца на кресле");
        dataBase.add("Волос на полу");


        System.out.println("Добро пожаловать в Детективную игру! ");      // Вывожу перед циклом, чтобы каждый раз не выводилось приветствие
        while (true) {


            System.out.println("Выберете действие: ");
            System.out.println("1 - Добавить улику" + "\n" + "2 - Проверить наличие улики" + "\n" + "3 - Удалить улику" + "\n" + "4 - Сравнить с базой данных" + "\n" + "5 - Показать все найденные улики" + "\n" + "6 - Выход" + "\n" );

            if (!scanner.hasNextInt()) {            // Проверка на ввод числа
                System.out.println("Ошибка! Введите число");
                scanner.next();
                continue;
            }

            int input = scanner.nextInt();
            scanner.nextLine();           // Пишем nextLine чтобы дальше пользователь спокойно вводил значения типа String

            if (input == 1) {
                System.out.println("Введите название новой улики: ");
                String newEvidence = scanner.nextLine().trim();        // Добавляем в конец trim(), чтобы убрать лишние пробелы, иначе при удалении может возникнуть проблема
                evidence.add(newEvidence);
                System.out.println("Улика " + newEvidence + " добавлена");
            } else if (input == 2) {
                System.out.println("Введите название улики для проверки: ");
                String checkEvidence = scanner.nextLine();
                if (evidence.contains(checkEvidence)) {
                    System.out.println("Улика найдена");
                } else {
                    System.out.println("Улика не найдена");
                }
            } else if (input == 3) {
                System.out.println("Введите название улики для удаления: ");
                String remEvidence = scanner.nextLine().trim();             // Так же добавляем в конец trim(), чтобы из за лишнего пробела не было проблем со сравнением элементов set
                if (evidence.contains(remEvidence)) {
                    evidence.remove(remEvidence);
                    System.out.println("Улика " + remEvidence + " удалена");
                } else {
                    System.out.println("Такой улики нет");
                }
            } else if (input == 4) {
                HashSet<String> search = new HashSet<>(dataBase);
                search.retainAll(evidence);
                if (!search.isEmpty()) {
                    System.out.println("Совпадение с базой данных :");
                    for (String clue : search) {                  // Удобнее всего выводить через for each
                        System.out.println(" - " + clue);
                    }
                } else {
                    System.out.println("Совпадений с базой данных нет!");
                }
            } else if (input == 5) {
                if (!evidence.isEmpty()) {
                    System.out.println("Найденные улики: ");
                    for (String clue : evidence) {
                        System.out.println(" - " + clue);
                    }
                } else {
                    System.out.println("Нет найденных улик");
                }
            } else if (input == 6) {
                System.out.println("До свидания");
                break;                                           // Завершение программы
            } else {
                System.out.println("Неверный пункт. Введите число от 1 до 6");  // В случае если ввели число <1 || >6
            }

        }


    }
}
