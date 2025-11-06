import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("✅ Book added successfully!");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("📚 No books available.");
            return;
        }
        System.out.println("📘 List of Books:");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void addMember(Member member) {
        members.add(member);
        System.out.println("✅ Member added successfully!");
    }

    public void viewMembers() {
        if (members.isEmpty()) {
            System.out.println("👤 No members found.");
            return;
        }
        System.out.println("👥 List of Members:");
        for (Member member : members) {
            System.out.println(member);
        }
    }

    public void borrowBook(int bookId, int memberId) {
        Book selectedBook = null;
        for (Book book : books) {
            if (book.getId() == bookId) {
                selectedBook = book;
                break;
            }
        }

        if (selectedBook == null) {
            System.out.println("❌ Book not found!");
            return;
        }

        if (!selectedBook.isAvailable()) {
            System.out.println("❌ Book already borrowed!");
            return;
        }

        selectedBook.borrowBook();
        System.out.println("📗 " + selectedBook.getTitle() + " borrowed successfully by member ID: " + memberId);
    }

    public void returnBook(int bookId) {
        for (Book book : books) {
            if (book.getId() == bookId) {
                if (book.isAvailable()) {
                    System.out.println("⚠️ Book was not borrowed!");
                } else {
                    book.returnBook();
                    System.out.println("📙 Book returned successfully!");
                }
                return;
            }
        }
        System.out.println("❌ Book not found!");
    }
}
