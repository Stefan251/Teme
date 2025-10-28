package org.example;

public class Library {

    public static void main(String[] args) {
        Author author = new Author("Mihai Eminescu", "eminescu@email.com");

        Book book = new Book("Luceafarul", 1883, author, 49.99);

        // System.out.println("Book " + book.getName() + " (" + book.getPrice() + " RON), by " + book.getAuthor().getName() + ", published in " + book.getYear());

        System.out.println(book);
    }
}

