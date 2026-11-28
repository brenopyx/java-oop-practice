package encapsulation.library_management_system;

public class Main {
    public static void main(String[] args) {
        try {
            Book book1 = new Book(
                    "Clean Code",
                    "Robert C. Martin",
                    2008,
                    "9780132350884"
            );
            book1.showBookInformation();
            book1.borrowBook();
            book1.showBookInformation();
            book1.returnBook();
            book1.showBookInformation();
        }catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }catch (IllegalStateException error) {
            System.out.println(error.getMessage());
        }

        try {
            Book book2 = new Book(
                    "",
                    "Joshua Bloch",
                    2018,
                    "9780134685991"
            );
        }catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }catch (IllegalStateException error) {
            System.out.println(error.getMessage());
        }
    }
}