package com.evaluator.service;

import com.evaluator.model.Person;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Сервис для выполнения операций со списком людей.
 */
public class PersonService {
    private final List<Person> people;

    /**
     * Конструктор сервиса.
     *
     * @param people список людей для работы
     */
    public PersonService(List<Person> people) {
        this.people = new ArrayList<>(people);
    }

    /**
     * Возвращает неизменяемый список всех людей.
     */
    public List<Person> getAllPeople() {
        return Collections.unmodifiableList(people);
    }

    /**
     * Находит всех людей с зарплатой выше указанной.
     *
     * @param minSalary минимальная зарплата
     * @return список людей
     */
    public List<Person> findPeopleWithSalaryAbove(double minSalary) {
        return people.stream()
                .filter(p -> p.getSalary() > minSalary)
                .collect(Collectors.toList());
    }

    /**
     * Группирует людей по подразделениям.
     *
     * @return Map, где ключ - название подразделения, значение - список людей
     */
    public Map<String, List<Person>> groupByDivision() {
        return people.stream()
                .collect(Collectors.groupingBy(p -> p.getDivision().getName()));
    }

    /**
     * Вычисляет среднюю зарплату по всем людям.
     *
     * @return средняя зарплата или 0.0 если список пуст
     */
    public double calculateAverageSalary() {
        return people.stream()
                .mapToDouble(Person::getSalary)
                .average()
                .orElse(0.0);
    }

    /**
     * Находит человека с максимальной зарплатой.
     *
     * @return Optional с человеком или пустой Optional
     */
    public Optional<Person> findPersonWithMaxSalary() {
        return people.stream()
                .max(Comparator.comparingDouble(Person::getSalary));
    }

    /**
     * Фильтрует людей по полу.
     *
     * @param gender пол (Male/Female)
     * @return список людей указанного пола
     */
    public List<Person> filterByGender(String gender) {
        return people.stream()
                .filter(p -> p.getGender().equalsIgnoreCase(gender))
                .collect(Collectors.toList());
    }

    /**
     * Находит всех людей в указанном подразделении.
     *
     * @param divisionName название подразделения
     * @return список людей
     */
    public List<Person> findByDivision(String divisionName) {
        return people.stream()
                .filter(p -> p.getDivision().getName().equalsIgnoreCase(divisionName))
                .collect(Collectors.toList());
    }

    /**
     * Сортирует людей по зарплате (по убыванию).
     *
     * @return отсортированный список
     */
    public List<Person> sortBySalaryDesc() {
        return people.stream()
                .sorted(Comparator.comparingDouble(Person::getSalary).reversed())
                .collect(Collectors.toList());
    }
}