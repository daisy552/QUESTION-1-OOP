import java.util.ArrayList;

/**
 * Represents a library member who can borrow books.
 */
public class Member {

    private String memberId;
    private String name;
    private ArrayList<Loan> loans; // list of active loans

    // Constructor
    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.loans = new ArrayList<>();
    }

    // Getters
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public ArrayList<Loan> getLoans() { return loans; }

    // Add a loan
    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    // Remove a loan
    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }

    @Override
    public String toString() {
        return "Member{ID='" + memberId + "', name='" + name +
               "', loans=" + loans.size() + "}";
    }
}
