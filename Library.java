import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * The Library class. Handles storage and retrieval of books.
 *
 * @author Dani Valle
 * @email dbvalle@mtu.edu
 * @date 12/11/2026
 */

public class Library {

    private List<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public Library(List<Book> books) {
        this.books = new ArrayList<>(books);
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    public void removeBook(Book removedBook) {
        books.remove(removedBook);
    }

    public void loadBooks(String filename) throws FileNotFoundException {
        File file = new File(filename);
        Scanner scanner = new Scanner(file);

        int size = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < size; i++) {
            int id = Integer.parseInt(scanner.nextLine());
            String title = scanner.nextLine();
            String author = scanner.nextLine();
            String[] words = scanner.nextLine().split(",");

            // convert keywords to list
            List<String> keywords = new ArrayList<>();
            keywords.addAll(Arrays.asList(words));

            // book object from book.java
            Book newBook = new Book(title, author, id, keywords);


            // Add the Book to books
            this.books.add(newBook);
        }
        scanner.close();
    }

    public Book getBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public List<String> getAllKeywords() {
        List<String> newKeywords = new ArrayList<>();

        for (Book book : books) { // for each book in books
            for (String keyword : book.getKeywords()) { // for each keyword the book has
                if (newKeywords.contains(keyword) == false) { // if the keyword isnt in the list
                    newKeywords.add(keyword); // add the keyword to the list
                }
            }
        }
        return newKeywords;
    }

    public List<Book> getAllBooksByAuthor(String author) {
        List<Book> results = new ArrayList<>();

        for (Book book : books) { // for each book in the books list
            if (book.getAuthor().equalsIgnoreCase(author)) { // if the book has the given author
                results.add(book); // add the book object to a list
            }
        }
        return results; // return the list
    }

    public List<Book> getAllBooksWithKeyword(String keyword) {
        List<Book> results = new ArrayList<>(); 

        for (Book book : books) { // for each book in books
            for (String word : book.getKeywords()) { // for each keyword the book has
                if (word.equalsIgnoreCase(keyword)) { // if the keyword matches
                    results.add(book); // add the book to the result
                    break; // stop checking this book
                }
            }
        }
        return results;
    }

    public List<Book> getAllBooksWithTitleLike(String search) {
        List<Book> results = new ArrayList<>();

        for (Book book : books) { // for each book in books
            if (book.getTitle().toLowerCase().contains(search.toLowerCase())) { // if the title matches
                results.add(book); // add the book to the result
            }
        }
        return results;
    }

}