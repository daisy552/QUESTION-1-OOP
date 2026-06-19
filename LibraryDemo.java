/**
 * Demonstrates the Library system.
 */
public class LibraryDemo {
    public static void main(String[] args) {
        // Create library
        Library library = new Library();

        // Create books
        Book b1 = new Book("978-1234567890", "Java Basics");
        Book b2 = new Book("978-0987654321", "Advanced Java", "Eleanor");
        Book b3 = new Book("978-1111111111", "OOP Concepts", "David Hope");

        // Add books to library
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        // Create members
        Member m1 = new Member("M001", "Alice");
        Member m2 = new Member("M002", "Bob");

        // Register members
        library.registerMember(m1);
        library.registerMember(m2);

        // Print initial state
        System.out.println("Initial library: " + library);

        // Lend books
        library.lendBook(b1, m1); // success
        library.lendBook(b1, m2); // rejected (already on loan)
        library.lendBook(b2, m2); // success

        // Print state after lending
        System.out.println("After lending: " + library);

        // Return a book
        library.returnBook(b1, m1); // success
        library.returnBook(b1, m2); // rejected (no loan)

        // Print final state
        System.out.println("Final library: " + library);
    }
}
