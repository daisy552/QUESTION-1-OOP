/**
 * Represents a book in the library system.
 * Each book has a unique ISBN, title, author and an availability status.
 */
public class Book {

    private String isbn;
    private String title;
    private String author;
    private boolean available;

    /**
     * Constructor 1: Creates a book with ISBN and title only.
     * Author defaults to "Unknown". Book starts as available.
     */
    public Book(String isbn, String title) {
        this.isbn      = isbn;
        this.title     = title;
        this.author    = "Unknown";
        this.available = true;
    }

    /**
     * Constructor 2 (overload): Creates a book with ISBN, title and author.
     * Book starts as available.
     */
    public Book(String isbn, String title, String author) {
        this.isbn      = isbn;
        this.title     = title;
        this.author    = author;
        this.available = true;
    }

    // ---------- Getters ----------

    public String getIsbn()    { return isbn; }
    public String getTitle()   { return title; }
    public String getAuthor()  { return author; }
    public boolean isAvailable() { return available; }

    // ---------- Setters ----------

    public void setIsbn(String isbn)       { this.isbn   = isbn; }
    public void setTitle(String title)     { this.title  = title; }
    public void setAuthor(String author)   { this.author = author; }
    public void setAvailable(boolean available) { this.available = available; }

    // ---------- toString ----------

    @Override
    public String toString() {
        return "Book{ISBN='" + isbn + "', title='" + title +
               "', author='" + author + "', available=" + available + "}";
    }
public static void main(String[] args) {
    Book b1 = new Book("978-1234567890", "Java Basics");
    Book b2 = new Book("978-0987654321", "Advanced Java", "Eleanor");

    System.out.println(b1);
    System.out.println(b2);
}
}

