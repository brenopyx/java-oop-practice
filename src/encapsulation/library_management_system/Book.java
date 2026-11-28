package encapsulation.library_management_system;

import java.time.LocalDate;

public class Book {
    private String title;
    private String author;
    private int publicationYear;
    private final String isbn;
    private boolean available;

    public Book(String title, String author, int publicationYear, String isbn) {
        this.setTitle(title);
        this.setAuthor(author);
        this.setPublicationYear(publicationYear);
        this.isbn = validateIsbn(isbn);
        this.available = true;
    }

    public String getTitle() {
        return title;
    }

    private void setTitle(String title) {
        if  (title == null || title.isBlank()){
            throw new IllegalArgumentException("The title must be valid");
        }else {
            this.title = title;
        }
    }

    public String getAuthor() {
        return author;
    }

    private void setAuthor(String author) {
        if (author ==  null || author.isBlank()) {
            throw new IllegalArgumentException("The author must be valid");
        }else {
            this.author = author;
        }
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    private void setPublicationYear(int publicationYear) {
        if (publicationYear > LocalDate.now().getYear() || publicationYear <= 0) {
            throw new IllegalArgumentException("The publication year must be valid");
        }else {
            this.publicationYear = publicationYear;
        }
    }

    public String getIsbn() {
        return isbn;
    }

    private String validateIsbn(String isbn) {
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("The isbn must be valid");
        }else {
            return isbn;
        }
    }

    public void borrowBook() {
        if (this.available) {
            System.out.println("The book was successfully borrowed");
            this.available = false;
        }else {
            throw new IllegalStateException("The book isn't available");
        }
    }

    public void returnBook() {
        if (!this.available) {
            System.out.println("The book was successfully returned");
            this.available = true;
        }else {
            throw new IllegalStateException("The book hasn't been borrowed");
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void showBookInformation() {
        System.out.println("----BOOK INFORMATION----");
        System.out.println("Title: " +  getTitle());
        System.out.println("Author: " + getAuthor());
        System.out.println("Publication Year: " + getPublicationYear());
        System.out.println("ISBN: " + getIsbn());
        System.out.println("Available: " + this.available);
        System.out.println("------------------------------");
    }
}
