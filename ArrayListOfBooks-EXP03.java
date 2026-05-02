package Book_Inventory_System;

import java.util.ArrayList;

public class ArrayListOfBooks {
    public static void main(String[] args) {
        ArrayList<Book> bookList = new ArrayList<>();

        try {
            Book b1 = new Book("Atomic Habits", "James Clear", "Self-Help", 650);
            Book b2 = new Book("Wings of Fire", "A.P.J. Abdul Kalam", "Biography", 500);
            Book b3 = new Book("Data Structures in Java", "Mark Allen Weiss", "Technical", 900);
            Book b4 = new Book("The Psychology of Money", "Morgan Housel", "Finance", 550);
            bookList.add(b1);
            bookList.add(b2);
            bookList.add(b3);
            bookList.add(b4);

            Book b5 = new Book("Broken Code", "Anonymous", "Technical", -200);
            bookList.add(b5);
        } catch (InvalidPriceException e) {
            System.out.println("Exception Caught: " + e.getMessage());
        }

        System.out.println("\n================ BOOK INVENTORY ================");
        System.out.printf("%-25s %-25s %-15s %-10s%n", "TITLE", "AUTHOR", "GENRE", "PRICE");
        System.out.println("--------------------------------------------------------------------------");
        bookList.forEach(book -> System.out.println(book.toTableRow()));

        double total = 0;
        for (Book b : bookList) {
            total += b.getPrice();
        }
        double average = total / bookList.size();
        System.out.printf("%nAverage Price: Rs.%.2f%n", average);

        System.out.println("\n=========== SELF-HELP BOOKS ===========");
        System.out.printf("%-25s %-25s %-15s %-10s%n", "TITLE", "AUTHOR", "GENRE", "PRICE");
        System.out.println("--------------------------------------------------------------------------");
        bookList.forEach(book -> {
            if (book.getGenre().equalsIgnoreCase("Self-Help")) {
                System.out.println(book.toTableRow());
            }
        });
    }
}
