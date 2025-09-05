package com.kodilla.patterns.prototype.library;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

class LibrayTest {

    @Test
    void testGetBooks() {
        Libray libray = new Libray("Set of book number 1");
        IntStream.iterate(1, i -> i + 1)
                .limit(10)
                .forEach(i -> libray.getBooks().add(new Book("Book " + i, "Author " + i, LocalDate.now())));

        System.out.println(libray.getBooks().size());


        Libray shallowLibray = null;
        try {
            shallowLibray = libray.shallowCopy();
            shallowLibray.setName("Set of book number 2");
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }

        Libray deepLibray = null;
        try {
            deepLibray = libray.deeplyClone();
            deepLibray.setName("Set of book number 3");
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        shallowLibray.getBooks().add(new  Book("My Book 1", "Patryk", LocalDate.now()));
        assertEquals(shallowLibray.getBooks().size(), libray.getBooks().size());
        assertEquals(11, shallowLibray.getBooks().size());
    }
}