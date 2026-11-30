//Adejumo Adebisi
//CIS/CSC/24/020
//COMPUTER SCIENCE
package Laboratory6;

public class Book {

    private String title;
    private String author;
    private String isbn;
    private boolean available;

    // Constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.available = true;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isAvailable() {
        return available;
    }

    // Set availability
    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Display book information
    public String toString() {
        return "Title: " + title +
               "\nAuthor: " + author +
               "\nISBN: " + isbn +
               "\nAvailable: " + available;
    }
}