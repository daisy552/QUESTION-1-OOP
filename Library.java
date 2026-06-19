import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Represents the library system.
 * Holds books, members, and manages loans.
 */
public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<Loan> loans;

    // Constructor
    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
        loans = new ArrayList<>();
    }

    // Add a book
    public void addBook(Book book) {
        books.add(book);
    }

    // Register a member
    public void registerMember(Member member) {
        members.add(member);
    }

    // Lend a book
    public boolean lendBook(Book book, Member member) {
        if (!book.isAvailable()) {
            System.out.println("Book already on loan: " + book.getTitle());
            return false;
        }
        LocalDate borrowDate = LocalDate.now();
        LocalDate dueDate = borrowDate.plusWeeks(2); // 2-week loan
        Loan loan = new Loan(member, book, borrowDate, dueDate);

        loans.add(loan);
        member.addLoan(loan);
        book.setAvailable(false);

        System.out.println("Loan created: " + loan);
        return true;
    }

    // Return a book
    public void returnBook(Book book, Member member) {
        Loan toRemove = null;
        for (Loan loan : loans) {
            if (loan.getBook() == book && loan.getMember() == member) {
                toRemove = loan;
                break;
            }
        }
        if (toRemove != null) {
            loans.remove(toRemove);
            member.removeLoan(toRemove);
            book.setAvailable(true);
            System.out.println("Book returned: " + book.getTitle());
        } else {
            System.out.println("No active loan found for this book and member.");
        }
    }

    // Search for a book by title
    public Book searchBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Library{books=" + books.size() +
               ", members=" + members.size() +
               ", loans=" + loans.size() + "}";
    }
}
