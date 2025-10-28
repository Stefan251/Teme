package org.example;

public class Book {

    public String name;
    public int year;
    public Author author;
    public double price;

    public Book(String name, int year, Author author, double price) {

        this.name = name;
        this.year = year;
        this.author = author;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public Author getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getYear() {
        return year;
    }

    @Override
    public String toString() {
        return "Book " + name + " (" + price + " RON), by " + author.getName() + ", published in " + year;
    }
}
