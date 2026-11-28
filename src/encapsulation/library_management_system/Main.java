package encapsulation.library_management_system;

public class Main {
    public static void main(String[] args) {
        Book book1 = new Book(
                "Clean Code",
                "Robert C. Martin",
                2008,
                "9780132350884"
        );

        Book book2 = new Book(
                "Effective Java",
                "Joshua Bloch",
                2018,
                "9780134685991"
        );

        book1.showBookInformation();
        book1.borrowBook();
        book1.showBookInformation();
        book1.returnBook();
        book1.showBookInformation();
    }
}