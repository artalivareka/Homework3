import java.util.List;
import java.util.ArrayList;

class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    // Add a book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added " + book);
    }

    // Register a member
    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Registered " + member);
    }

    // Search books by title (partial match)
    public List<Book> searchBookByTitle(String title) {
        List<Book> found = new ArrayList<>();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                found.add(b);
            }
        }
        return found;
    }

    // Show all books
    public void showAllBooks() {
        System.out.println("All books in the library:");
        for (Book b : books) {
            System.out.println("  " + b);
        }
    }

    // Show only available books
    public void showAvailableBooks() {
        System.out.println("Available books:");
        for (Book b : books) {
            if (b.isAvailable()) {
                System.out.println("  " + b);
            }
        }
    }

    @Override
    public String toString() {
        return "Library{" +
                "booksCount=" + books.size() +
                ", membersCount=" + members.size() +
                '}';
    }
}