import java.util.List;
import java.util.ArrayList;

class Member {
    private String name;
    private int memberId;
    private List<Book> borrowedBooks;

    public Member(String name, int memberId) {
        this.name = name;
        this.memberId = memberId;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getMemberId() {
        return memberId;
    }

    // Borrow book
    public void borrowBook(Book book) {
        boolean success = book.borrow();
        if (success) {
            borrowedBooks.add(book);
            System.out.println(name + " (ID: " + memberId + ") borrowed \"" + book.getTitle() + "\".");
        } else {
            System.out.println("Sorry, \"" + book.getTitle() + "\" is not available right now.");
        }
    }

    // Return book
    public void returnBook(Book book) {
        if (borrowedBooks.contains(book)) {
            book.returnBook();
            borrowedBooks.remove(book);
            System.out.println(name + " returned \"" + book.getTitle() + "\".");
        } else {
            System.out.println(name + " does not have \"" + book.getTitle() + "\" to return.");
        }
    }

    // List borrowed books
    public void listBorrowedBooks() {
        if (borrowedBooks.isEmpty()) {
            System.out.println(name + " has no borrowed books.");
        } else {
            System.out.println(name + " has borrowed:");
            for (Book b : borrowedBooks) {
                System.out.println("  - " + b.getTitle());
            }
        }
    }

    @Override
    public String toString() {
        return "Member{" +
                "name='" + name + '\'' +
                ", memberId=" + memberId +
                '}';
    }
}