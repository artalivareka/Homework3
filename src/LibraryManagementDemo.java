import java.util.List;
import java.util.ArrayList;

public class LibraryManagementDemo {
    public static void main(String[] args) {
        Library library = new Library();

        // Create some books
        Book book1 = new Book("Harry Potter and the Sorcerer's Stone", "J.K. Rowling", "9780747532743");
        Book book2 = new Book("1984", "George Orwell", "9780451524935");
        Book book3 = new Book("The Hobbit", "J.R.R. Tolkien", "9780618968633");

        // Add books to library
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // Register members
        Member member1 = new Member("Alice", 1);
        Member member2 = new Member("Bob", 2);
        library.registerMember(member1);
        library.registerMember(member2);

        System.out.println();

        // Show all books
        library.showAllBooks();
        System.out.println();

        // Alice borrows a book
        member1.borrowBook(book1);

        // Bob tries to borrow the same book (should fail)
        member2.borrowBook(book1);
        System.out.println();

        // Show available books now
        library.showAvailableBooks();
        System.out.println();

        // Alice returns the book
        member1.returnBook(book1);
        System.out.println();

        // Show available books again
        library.showAvailableBooks();
        System.out.println();

        // List Alice's borrowed books
        member1.listBorrowedBooks();
    }
}