package com.evaluator.util;

import com.evaluator.model.Person;
import com.opencsv.exceptions.CsvException;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CsvParserTest {

    @Test
    void testParsePeopleFromCsv_FileExists() throws IOException, CsvException {
        List<Person> people = CsvParser.parsePeopleFromCsv("foreign_names.csv");

        assertNotNull(people);
        assertFalse(people.isEmpty());
        assertEquals("Aahan", people.get(0).getName());
        assertEquals(4800.0, people.get(0).getSalary());
    }

    @Test
    void testParsePeopleFromCsv_FileNotFound() {
        assertThrows(IOException.class, () ->
                CsvParser.parsePeopleFromCsv("non_existent_file.csv"));
    }
}