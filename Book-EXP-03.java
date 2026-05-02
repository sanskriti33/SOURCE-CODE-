package Book_Inventory_System;

public class Book {
    private String title;
    private String author;
    private String genre;
    private double price;

    public Book(String title, String author, String genre, double price) throws InvalidPriceException {
        if (price < 0) {
            throw new InvalidPriceException("Book price cannot be negative.");
        }
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.price = price;
    }

    public String getGenre() {
        return genre;
    }

    public double getPrice() {
        return price;
    }

    public String toTableRow() {
        return String.format("%-25s %-25s %-15s Rs.%-10.2f", title, author, genre, price);
    }
}
