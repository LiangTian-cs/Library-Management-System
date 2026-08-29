package bookdb;

import java.util.ArrayList;
import java.util.Scanner;

public class Run {
    static String instructions = "[1] List all books\n"
            + "[2] List all books by given author\n"
            + "[3] Search for books by title\n"
            + "[4] List all books of a given genre\n"
            + "[5] List all the genres\n"
            + "[6] List all physical books\n"
            + "[7] List all digital books\n"
            + "[0] Exit program\n";

    public static void main(String[] args) {
        BookDB bdb = new BookDB();
        for (Book b : Books.myBooks) {
            bdb.add(b);
        }

        char option;

        // Print first set of instructions
        System.out.println("Welcome to BookDB!\nPlease enter one of the options below.\n");
        System.out.println(instructions);
        Scanner input = new Scanner(System.in);
        option = input.nextLine().charAt(0);

        // Program loop
        while (option != '0') {
            System.out.println();
            if (option == '1') {
                ArrayList<Book> books = bdb.getAllBooks();
                if (books.isEmpty()) {
                    System.out.println("No books in DB.");
                } else {
                    bdb.printBooks(books);
                }
            } else if (option == '2') {
                System.out.print("Enter the name of the author: ");
                String author = input.nextLine();
                System.out.println();
                ArrayList<Book> books = bdb.getBooksByAuthor(author);
                if (books.isEmpty()) {
                    System.out.println("No books in DB matching author \"" + author + "\".\n");
                } else {
                    bdb.printBooks(books);
                }
            } else if (option == '3') {
                System.out.print("Enter the title to search for: ");
                String title = input.nextLine();
                System.out.println();
                ArrayList<Book> books = bdb.getBooksByTitle(title);
                if (books.isEmpty()) {
                    System.out.println("No books in DB matching title \"" + title + "\".\n");
                } else {
                    bdb.printBooks(books);
                }
            } else if (option == '4') {
                System.out.print("Enter the genre: ");
                String genre = input.nextLine();
                System.out.println();
                ArrayList<Book> books = bdb.getBooksByGenre(genre);
                if (books.isEmpty()) {
                    System.out.println("No books in DB of genre \"" + genre + "\".\n");
                } else {
                    bdb.printBooks(books);
                }
            } else if (option == '5') {
                ArrayList<String> genres = bdb.getAllGenres();
                if (genres.isEmpty()) {
                    System.out.println("No genres found in DB.\n");
                } else {
                    for (String g : genres) {
                        System.out.print(g + " ");
                    }
                    System.out.println("\n");
                }
            } else if (option == '6') {
                ArrayList<Book> books = bdb.getPhysicalBooks();
                if (books.isEmpty()) {
                    System.out.println("No physical books found in DB.\n");
                } else {
                    for (Book b : books) {
                        System.out.println(b.getTitle());
                    }
                    System.out.println();
                }
            } else if (option == '7') {
                ArrayList<Book> books = bdb.getDigitalBooks();
                if (books.isEmpty()) {
                    System.out.println("No digital books found in DB.\n");
                } else {
                    for (Book b : books) {
                        System.out.println(b.getTitle());
                    }
                    System.out.println();
                }
            } else if (option == '0') {
                break;
            } else {
                System.out.println("\nInvalid option.\n");
            }
            System.out.println(instructions);
            option = input.nextLine().charAt(0);
        }
        System.out.println("See you later!");
    }

}

