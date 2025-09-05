package com.kodilla.patterns.prototype.library;

import java.util.*;

public class Libray extends Prototype<Libray>{

    private String name;
    private Set<Book> books =  new HashSet<>();

    public Libray(final String name) {
        this.name = name;
    }

    public void setName(String newName) {
        this.name = newName;
    }



    public Libray shallowCopy() throws CloneNotSupportedException {
        return super.clone();
    }


    public Libray deeplyClone() throws CloneNotSupportedException {
        Libray copy = (Libray) super.clone();
        copy.books.addAll(this.books);
        return copy;
    }

    @Override
    public boolean equals(Object o) {
        if  (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Libray libray = (Libray) o;
        return name.equals(libray.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    public String getName() {
        return name;
    }
    public Set<Book> getBooks() {
        return books;
    }
}
