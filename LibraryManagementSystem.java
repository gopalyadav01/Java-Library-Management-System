import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagementSystem {

    private static final ArrayList<Book> books = FileHandler.loadBooks();
    private static final ArrayList<Member> members = FileHandler.loadMembers();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n======================================");
            System.out.println("       LIBRARY MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Book Management");
            System.out.println("2. Member Management");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Books");
            System.out.println("6. Filter Books");
            System.out.println("7. View All Books");
            System.out.println("8. View All Members");
            System.out.println("9. Exit");
            System.out.println("======================================");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> bookManagement();
                case 2 -> memberManagement();
                case 3 -> issueBook();
                case 4 -> returnBook();
                case 5 -> searchBooks();
                case 6 -> filterBooks();
                case 7 -> viewBooks();
                case 8 -> viewMembers();
                case 9 -> {
                    FileHandler.saveBooks(books);
                    FileHandler.saveMembers(members);

                    System.out.println("Data saved successfully.");
                    System.out.println("Thank you for using the Library Management System.");
                    return;
                }
                default -> System.out.println("Invalid choice. Please select 1-9.");
            }
        }
    }

    // ================= BOOK MANAGEMENT =================

    private static void bookManagement() {

        while (true) {
            System.out.println("\n---------- BOOK MANAGEMENT ----------");
            System.out.println("1. Add Book");
            System.out.println("2. Update Book");
            System.out.println("3. Delete Book");
            System.out.println("4. View Books");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> addBook();
                case 2 -> updateBook();
                case 3 -> deleteBook();
                case 4 -> viewBooks();
                case 5 -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void addBook() {

        System.out.print("Enter book ID: ");
        int id = readPositiveInt();

        if (findBook(id) != null) {
            System.out.println("Book ID already exists.");
            return;
        }

        System.out.print("Enter book title: ");
        String title = readText();

        System.out.print("Enter author name: ");
        String author = readText();

        books.add(new Book(id, title, author));

        FileHandler.saveBooks(books);

        System.out.println("Book added successfully.");
    }

    private static void updateBook() {

        System.out.print("Enter book ID to update: ");
        int id = readPositiveInt();

        Book book = findBook(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        System.out.print("Enter new title: ");
        String title = readText();

        System.out.print("Enter new author: ");
        String author = readText();

        // A Book object doesn't currently have setters for title/author.
        // We therefore replace the existing book while preserving issue status.
        boolean issued = book.isIssued();

        books.remove(book);

        Book updatedBook = new Book(id, title, author);
        updatedBook.setIssued(issued);

        books.add(updatedBook);

        FileHandler.saveBooks(books);

        System.out.println("Book updated successfully.");
    }

    private static void deleteBook() {

        System.out.print("Enter book ID to delete: ");
        int id = readPositiveInt();

        Book book = findBook(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (book.isIssued()) {
            System.out.println("Cannot delete a book that is currently issued.");
            return;
        }

        books.remove(book);

        FileHandler.saveBooks(books);

        System.out.println("Book deleted successfully.");
    }

    private static void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        System.out.println("\n------------- BOOKS -------------");

        for (Book book : books) {
            System.out.println(book);
        }
    }

    // ================= MEMBER MANAGEMENT =================

    private static void memberManagement() {

        while (true) {
            System.out.println("\n--------- MEMBER MANAGEMENT ---------");
            System.out.println("1. Add Member");
            System.out.println("2. Update Member");
            System.out.println("3. Delete Member");
            System.out.println("4. View Members");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> addMember();
                case 2 -> updateMember();
                case 3 -> deleteMember();
                case 4 -> viewMembers();
                case 5 -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void addMember() {

        System.out.print("Enter member ID: ");
        int id = readPositiveInt();

        if (findMember(id) != null) {
            System.out.println("Member ID already exists.");
            return;
        }

        System.out.print("Enter member name: ");
        String name = readText();

        System.out.print("Enter phone number: ");
        String phone = readPhone();

        members.add(new Member(id, name, phone));

        FileHandler.saveMembers(members);

        System.out.println("Member added successfully.");
    }

    private static void updateMember() {

        System.out.print("Enter member ID to update: ");
        int id = readPositiveInt();

        Member member = findMember(id);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        System.out.print("Enter new name: ");
        String name = readText();

        System.out.print("Enter new phone number: ");
        String phone = readPhone();

        members.remove(member);
        members.add(new Member(id, name, phone));

        FileHandler.saveMembers(members);

        System.out.println("Member updated successfully.");
    }

    private static void deleteMember() {

        System.out.print("Enter member ID to delete: ");
        int id = readPositiveInt();

        Member member = findMember(id);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        members.remove(member);

        FileHandler.saveMembers(members);

        System.out.println("Member deleted successfully.");
    }

    private static void viewMembers() {

        if (members.isEmpty()) {
            System.out.println("No members found.");
            return;
        }

        System.out.println("\n------------ MEMBERS ------------");

        for (Member member : members) {
            System.out.println(member);
        }
    }

    // ================= ISSUE / RETURN =================

    private static void issueBook() {

        System.out.print("Enter book ID: ");
        int bookId = readPositiveInt();

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (book.isIssued()) {
            System.out.println("This book is already issued.");
            return;
        }

        System.out.print("Enter member ID: ");
        int memberId = readPositiveInt();

        Member member = findMember(memberId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        book.setIssued(true);

        FileHandler.saveBooks(books);

        System.out.println("Book issued successfully to " + member.getName() + ".");
    }

    private static void returnBook() {

        System.out.print("Enter book ID to return: ");
        int bookId = readPositiveInt();

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (!book.isIssued()) {
            System.out.println("This book is not currently issued.");
            return;
        }

        book.setIssued(false);

        FileHandler.saveBooks(books);

        System.out.println("Book returned successfully.");
    }

    // ================= SEARCH =================

    private static void searchBooks() {

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        System.out.println("\n------------ SEARCH BOOKS ------------");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Title");
        System.out.println("3. Search by Author");
        System.out.print("Enter your choice: ");

        int choice = readInt();

        boolean found = false;

        switch (choice) {

            case 1 -> {
                System.out.print("Enter book ID: ");
                int id = readPositiveInt();

                Book book = findBook(id);

                if (book != null) {
                    System.out.println(book);
                    found = true;
                }
            }

            case 2 -> {
                System.out.print("Enter title keyword: ");
                String keyword = readText().toLowerCase();

                for (Book book : books) {
                    if (book.getTitle().toLowerCase().contains(keyword)) {
                        System.out.println(book);
                        found = true;
                    }
                }
            }

            case 3 -> {
                System.out.print("Enter author keyword: ");
                String keyword = readText().toLowerCase();

                for (Book book : books) {
                    if (book.getAuthor().toLowerCase().contains(keyword)) {
                        System.out.println(book);
                        found = true;
                    }
                }
            }

            default -> System.out.println("Invalid choice.");
        }

        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    // ================= FILTER =================

    private static void filterBooks() {

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        System.out.println("\n------------ FILTER BOOKS ------------");
        System.out.println("1. Show Available Books");
        System.out.println("2. Show Issued Books");
        System.out.println("3. Filter by Author");
        System.out.print("Enter your choice: ");

        int choice = readInt();

        boolean found = false;

        switch (choice) {

            case 1 -> {
                for (Book book : books) {
                    if (!book.isIssued()) {
                        System.out.println(book);
                        found = true;
                    }
                }
            }

            case 2 -> {
                for (Book book : books) {
                    if (book.isIssued()) {
                        System.out.println(book);
                        found = true;
                    }
                }
            }

            case 3 -> {
                System.out.print("Enter author name: ");
                String author = readText().toLowerCase();

                for (Book book : books) {
                    if (book.getAuthor().toLowerCase().contains(author)) {
                        System.out.println(book);
                        found = true;
                    }
                }
            }

            default -> System.out.println("Invalid choice.");
        }

        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    // ================= SEARCH HELPERS =================

    private static Book findBook(int id) {

        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }

    private static Member findMember(int id) {

        for (Member member : members) {
            if (member.getId() == id) {
                return member;
            }
        }

        return null;
    }

    // ================= INPUT VALIDATION =================

    private static int readInt() {

        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    private static int readPositiveInt() {

        while (true) {
            int value = readInt();

            if (value > 0) {
                return value;
            }

            System.out.print("Please enter a positive number: ");
        }
    }

    private static String readText() {

        while (true) {
            String value = scanner.nextLine().trim();

            if (!value.isEmpty() && !value.contains("|")) {
                return value;
            }

            System.out.print("Input cannot be empty or contain '|'. Try again: ");
        }
    }

    private static String readPhone() {

        while (true) {
            String phone = scanner.nextLine().trim();

            if (phone.matches("\\d{10}")) {
                return phone;
            }

            System.out.print("Please enter a valid 10-digit phone number: ");
        }
    }
}