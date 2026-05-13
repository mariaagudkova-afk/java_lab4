package com.evaluator;

import com.evaluator.model.Person;
import com.evaluator.service.PersonService;
import com.evaluator.util.CsvParser;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Главный класс приложения для демонстрации работы.
 */
public class App {
    public static void main(String[] args) {
        String csvFilePath = "foreign_names.csv";

        try {
            // 1. Парсим CSV и получаем список людей
            List<Person> people = CsvParser.parsePeopleFromCsv(csvFilePath);
            System.out.println("Загружено " + people.size() + " человек");

            // 2. Создаем сервис для работы с данными
            PersonService service = new PersonService(people);

            // 3. Демонстрация возможностей сервиса
            System.out.println("\n=== Люди с зарплатой выше 8000 ===");
            service.findPeopleWithSalaryAbove(8000)
                    .forEach(p -> System.out.println(p.getName() + " - " + p.getSalary()));

            System.out.println("\n=== Группировка по подразделениям ===");
            Map<String, List<Person>> byDivision = service.groupByDivision();
            byDivision.forEach((divName, persons) ->
                    System.out.println(divName + ": " + persons.size() + " человек"));

            System.out.println("\n=== Средняя зарплата ===");
            System.out.printf("Средняя зарплата: %.2f%n", service.calculateAverageSalary());

            System.out.println("\n=== Человек с максимальной зарплатой ===");
            service.findPersonWithMaxSalary()
                    .ifPresent(p -> System.out.println(p.getName() + " - " + p.getSalary()));

            System.out.println("\n=== Топ-5 по зарплате ===");
            service.sortBySalaryDesc()
                    .stream()
                    .limit(5)
                    .forEach(p -> System.out.println(p.getName() + " - " + p.getSalary()));

            System.out.println("\n=== Женщины (первые 5) ===");
            service.filterByGender("Female")
                    .stream()
                    .limit(5)
                    .forEach(p -> System.out.println(p.getName()));

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
            e.printStackTrace();
        }
    }
}