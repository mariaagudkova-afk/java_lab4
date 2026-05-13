package com.evaluator.service;

import com.evaluator.model.Division;
import com.evaluator.model.Person;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class PersonServiceTest {
    private PersonService service;
    private Division div1;
    private Division div2;
    private Person p1, p2, p3, p4;

    @BeforeEach
    void setUp() {
        div1 = new Division(1L, "IT");
        div2 = new Division(2L, "HR");

        LocalDate date1 = LocalDate.of(1990, 5, 15);
        LocalDate date2 = LocalDate.of(1985, 3, 20);
        LocalDate date3 = LocalDate.of(1995, 10, 10);
        LocalDate date4 = LocalDate.of(1988, 12, 25);

        p1 = new Person(1L, "Alice", "Female", div1, 5000.0, date1);
        p2 = new Person(2L, "Bob", "Male", div1, 7000.0, date2);
        p3 = new Person(3L, "Charlie", "Male", div2, 4000.0, date3);
        p4 = new Person(4L, "Diana", "Female", div2, 9000.0, date4);

        service = new PersonService(Arrays.asList(p1, p2, p3, p4));
    }

    @Test
    void testFindPeopleWithSalaryAbove() {
        List<Person> result = service.findPeopleWithSalaryAbove(4500.0);
        assertEquals(3, result.size());
        assertTrue(result.contains(p2));
        assertTrue(result.contains(p4));
    }

    @Test
    void testGroupByDivision() {
        Map<String, List<Person>> grouped = service.groupByDivision();
        assertEquals(2, grouped.size());
        assertEquals(2, grouped.get("IT").size());
        assertEquals(2, grouped.get("HR").size());
    }

    @Test
    void testCalculateAverageSalary() {
        double avg = service.calculateAverageSalary();
        assertEquals(6250.0, avg, 0.01);
    }

    @Test
    void testFindPersonWithMaxSalary() {
        Optional<Person> max = service.findPersonWithMaxSalary();
        assertTrue(max.isPresent());
        assertEquals(p4, max.get());
    }

    @Test
    void testFilterByGender() {
        List<Person> females = service.filterByGender("Female");
        assertEquals(2, females.size());
        assertTrue(females.contains(p1));
        assertTrue(females.contains(p4));
    }

    @Test
    void testFindByDivision() {
        List<Person> itPeople = service.findByDivision("IT");
        assertEquals(2, itPeople.size());
        assertTrue(itPeople.contains(p1));
        assertTrue(itPeople.contains(p2));
    }

    @Test
    void testSortBySalaryDesc() {
        List<Person> sorted = service.sortBySalaryDesc();
        assertEquals(p4, sorted.get(0));
        assertEquals(p2, sorted.get(1));
        assertEquals(p1, sorted.get(2));
        assertEquals(p3, sorted.get(3));
    }
}