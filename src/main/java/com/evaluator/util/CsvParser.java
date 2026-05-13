package com.evaluator.util;

import com.evaluator.model.Division;
import com.evaluator.model.Person;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;

/**
 * Утилитарный класс для парсинга CSV файла и создания списка людей.
 */
public class CsvParser {
    private static final char SEPARATOR = ';';

    private CsvParser() {
    }

    /**
     * Парсит CSV файл и возвращает список людей.
     *
     * @param csvFilePath путь к CSV файлу внутри ресурсов
     * @return список объектов Person
     * @throws IOException если файл не найден или ошибка чтения
     */
    public static List<Person> parsePeopleFromCsv(String csvFilePath) throws IOException {
        List<Person> people = new ArrayList<>();
        Map<String, Division> divisionMap = new HashMap<>();
        long nextDivisionId = 1L;

        try (InputStream in = CsvParser.class.getClassLoader().getResourceAsStream(csvFilePath)) {
            if (in == null) {
                throw new IOException("Файл не найден: " + csvFilePath);
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(in))) {
                String line;
                boolean isFirstLine = true;

                while ((line = reader.readLine()) != null) {
                    if (isFirstLine) {
                        isFirstLine = false;
                        continue; // Пропускаем заголовок
                    }

                    String[] row = line.split(String.valueOf(SEPARATOR));
                    if (row.length < 6) {
                        continue;
                    }

                    try {
                        Long personId = Long.parseLong(row[0].trim());
                        String name = row[1].trim();
                        String gender = row[2].trim();
                        String birthDate = row[3].trim();
                        String divisionName = row[4].trim();
                        Double salary = Double.parseDouble(row[5].trim());

                        Division division = divisionMap.get(divisionName);
                        if (division == null) {
                            division = new Division(nextDivisionId++, divisionName);
                            divisionMap.put(divisionName, division);
                        }

                        Person person = new Person(personId, name, gender, division, salary, birthDate);
                        people.add(person);
                    } catch (NumberFormatException e) {
                        System.err.println("Ошибка парсинга строки: " + Arrays.toString(row));
                    }
                }
            }
        }
        return people;
    }
}