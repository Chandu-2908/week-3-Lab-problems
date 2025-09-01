public class LibrarySystem {
    public static void main(String[] args) {
        Book[] books = new Book[3];
        books[0] = new Book("The Hungry Tide", "Amitav Ghosh");
        books[1] = new Book("To Kill a Mockingbird", "Harper Lee");
        books[2] = new Book("1984", "George Orwell");

        Member[] members = new Member[2];
        members[0] = new Member("Alice");
        members[1] = new Member("Bob");

        members[0].borrowBook(books[0]);
        members[1].borrowBook(books[0]);
        members[1].borrowBook(books[1]);

        members[0].returnBook("B001", books);
        members[1].borrowBook(books[0]);

        System.out.println("\n--- Book Information ---");
        for (Book b : books) {
            b.displayBookInfo();
        }

        System.out.println("\n--- Member Information ---");
        for (Member m : members) {
            m.displayMemberInfo();
        }

        System.out.println("\nTotal Books: " + Book.getTotalBooks());
        System.out.println("Available Books: " + Book.getAvailableBooks());
    }
}

class Book {
    private String bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    private static int totalBooks = 0;
    private static int availableBooks = 0;
    private static int counter = 0;

    public Book(String title, String author) {
        this.bookId = generateBookId();
        this.title = title;
        this.author = author;
        this.isAvailable = true;
        totalBooks++;
        availableBooks++;
    }

    public boolean issueBook() {
        if (isAvailable) {
            isAvailable = false;
            availableBooks--;
            return true;
        }
        return false;
    }

    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            availableBooks++;
        }
    }

    public void displayBookInfo() {
        System.out.println("------------------------------------");
        System.out.println("Book ID   : " + bookId);
        System.out.println("Title     : " + title);
        System.out.println("Author    : " + author);
        System.out.println("Available : " + (isAvailable ? "Yes" : "No"));
    }

    public String getBookId() {
        return bookId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    private static String generateBookId() {
        counter++;
        return String.format("B%03d", counter);
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    public static int getAvailableBooks() {
        return availableBooks;
    }
}

class Member {
    private String memberId;
    private String memberName;
    private String[] booksIssued;
    private int bookCount;

    private static int counter = 0;

    public Member(String memberName) {
        this.memberId = generateMemberId();
        this.memberName = memberName;
        this.booksIssued = new String[5];
        this.bookCount = 0;
    }

    public void borrowBook(Book book) {
        if (book.isAvailable() && bookCount < booksIssued.length) {
            if (book.issueBook()) {
                booksIssued[bookCount] = book.getBookId();
                bookCount++;
                System.out.println(memberName + " borrowed " + book.getBookId());
            }
        } else {
            System.out.println(memberName + " cannot borrow " + book.getBookId() + " (Not available or limit reached)");
        }
    }

    public void returnBook(String bookId, Book[] books) {
        boolean found = false;
        for (int i = 0; i < bookCount; i++) {
            if (booksIssued[i].equals(bookId)) {
                for (Book b : books) {
                    if (b.getBookId().equals(bookId)) {
                        b.returnBook();
                        System.out.println(memberName + " returned " + bookId);
                        break;
                    }
                }
                for (int j = i; j < bookCount - 1; j++) {
                    booksIssued[j] = booksIssued[j + 1];
                }
                booksIssued[bookCount - 1] = null;
                bookCount--;
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println(memberName + " has not borrowed book " + bookId);
        }
    }

    public void displayMemberInfo() {
        System.out.println("------------------------------------");
        System.out.println("Member ID   : " + memberId);
        System.out.println("Name        : " + memberName);
        System.out.print("Books Issued: ");
        if (bookCount == 0) {
            System.out.println("None");
        } else {
            for (int i = 0; i < bookCount; i++) {
                System.out.print(booksIssued[i] + (i < bookCount - 1 ? ", " : ""));
            }
            System.out.println();
        }
    }

    private static String generateMemberId() {
        counter++;
        return String.format("M%03d", counter);
    }
}
