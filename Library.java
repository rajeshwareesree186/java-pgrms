
class Book {
    private int bookId;
    private String bookName;
    private String author;
    private boolean available;

    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.available = true;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Available: " + available);
    }
}

class Member {
    private int memberId;
    private String memberName;

    Member(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }

    void borrowBook(Book book) {
        if (book.isAvailable()) {
            book.setAvailable(false);
            System.out.println(memberName + " borrowed " + book.getBookName());
        } else {
            System.out.println("Book is already issued!");
        }
    }

    void returnBook(Book book) {
        if (!book.isAvailable()) {
            book.setAvailable(true);
            System.out.println(memberName + " returned " + book.getBookName());
        } else {
            System.out.println("Book was not issued!");
        }
    }
}

class Library {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Programming", "James Gosling");
        Book b2 = new Book(102, "Python Basics", "Guido");

        Member m1 = new Member(1, "Siri");
        Member m2 = new Member(2, "Rahul");

        System.out.println("---- Book Details ----");
        b1.displayBook();
        b2.displayBook();

        System.out.println("\n---- Borrowing Books ----");
        m1.borrowBook(b1);

        // Trying to borrow the same book
        m2.borrowBook(b1);

        System.out.println("\n---- Returning Book ----");
        m1.returnBook(b1);

        System.out.println("\n---- Borrowing Again ----");
        m2.borrowBook(b1);

        System.out.println("\n---- Final Book Status ----");
        b1.displayBook();
    }
}
