import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    private static final String BOOK_FILE = "books.txt";
    private static final String MEMBER_FILE = "members.txt";

    public static void saveBooks(ArrayList<Book> books) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOK_FILE))) {

            for (Book book : books) {
                writer.write(book.getId() + "|" +
                             book.getTitle() + "|" +
                             book.getAuthor() + "|" +
                             book.isIssued());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    public static ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();

        File file = new File(BOOK_FILE);

        if (!file.exists()) {
            return books;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String title = parts[1];
                    String author = parts[2];
                    boolean issued = Boolean.parseBoolean(parts[3]);

                    Book book = new Book(id, title, author);
                    book.setIssued(issued);

                    books.add(book);
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading books: " + e.getMessage());
        }

        return books;
    }

    public static void saveMembers(ArrayList<Member> members) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(MEMBER_FILE))) {

            for (Member member : members) {
                writer.write(member.getId() + "|" +
                             member.getName() + "|" +
                             member.getPhone());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving members: " + e.getMessage());
        }
    }

    public static ArrayList<Member> loadMembers() {
        ArrayList<Member> members = new ArrayList<>();

        File file = new File(MEMBER_FILE);

        if (!file.exists()) {
            return members;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                if (parts.length == 3) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String phone = parts[2];

                    members.add(new Member(id, name, phone));
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading members: " + e.getMessage());
        }

        return members;
    }
}